/*     */ package org.apache.http.pool;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.Future;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.TimeoutException;
/*     */ import java.util.concurrent.locks.Condition;
/*     */ import java.util.concurrent.locks.Lock;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.concurrent.FutureCallback;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.Asserts;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
/*     */ public abstract class AbstractConnPool<T, C, E extends PoolEntry<T, C>>
/*     */   implements ConnPool<T, E>, ConnPoolControl<T>
/*     */ {
/*     */   private final Lock lock;
/*     */   private final Condition condition;
/*     */   private final ConnFactory<T, C> connFactory;
/*     */   private final Map<T, RouteSpecificPool<T, C, E>> routeToPool;
/*     */   private final Set<E> leased;
/*     */   private final LinkedList<E> available;
/*     */   private final LinkedList<Future<E>> pending;
/*     */   private final Map<T, Integer> maxPerRoute;
/*     */   private volatile boolean isShutDown;
/*     */   private volatile int defaultMaxPerRoute;
/*     */   private volatile int maxTotal;
/*     */   private volatile int validateAfterInactivity;
/*     */   
/*     */   public AbstractConnPool(ConnFactory<T, C> connFactory, int defaultMaxPerRoute, int maxTotal) {
/*  89 */     this.connFactory = (ConnFactory<T, C>)Args.notNull(connFactory, "Connection factory");
/*  90 */     this.defaultMaxPerRoute = Args.positive(defaultMaxPerRoute, "Max per route value");
/*  91 */     this.maxTotal = Args.positive(maxTotal, "Max total value");
/*  92 */     this.lock = new ReentrantLock();
/*  93 */     this.condition = this.lock.newCondition();
/*  94 */     this.routeToPool = new HashMap<T, RouteSpecificPool<T, C, E>>();
/*  95 */     this.leased = new HashSet<E>();
/*  96 */     this.available = new LinkedList<E>();
/*  97 */     this.pending = new LinkedList<Future<E>>();
/*  98 */     this.maxPerRoute = new HashMap<T, Integer>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onLease(E entry) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onRelease(E entry) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onReuse(E entry) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean validate(E entry) {
/* 128 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isShutdown() {
/* 132 */     return this.isShutDown;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shutdown() throws IOException {
/* 139 */     if (this.isShutDown) {
/*     */       return;
/*     */     }
/* 142 */     this.isShutDown = true;
/* 143 */     this.lock.lock();
/*     */     try {
/* 145 */       for (PoolEntry poolEntry : this.available) {
/* 146 */         poolEntry.close();
/*     */       }
/* 148 */       for (PoolEntry poolEntry : this.leased) {
/* 149 */         poolEntry.close();
/*     */       }
/* 151 */       for (RouteSpecificPool<T, C, E> pool : this.routeToPool.values()) {
/* 152 */         pool.shutdown();
/*     */       }
/* 154 */       this.routeToPool.clear();
/* 155 */       this.leased.clear();
/* 156 */       this.available.clear();
/*     */     } finally {
/* 158 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private RouteSpecificPool<T, C, E> getPool(final T route) {
/* 163 */     RouteSpecificPool<T, C, E> pool = this.routeToPool.get(route);
/* 164 */     if (pool == null) {
/* 165 */       pool = new RouteSpecificPool<T, C, E>(route)
/*     */         {
/*     */           protected E createEntry(C conn)
/*     */           {
/* 169 */             return AbstractConnPool.this.createEntry(route, conn);
/*     */           }
/*     */         };
/*     */       
/* 173 */       this.routeToPool.put(route, pool);
/*     */     } 
/* 175 */     return pool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Future<E> lease(final T route, final Object state, final FutureCallback<E> callback) {
/* 188 */     Args.notNull(route, "Route");
/* 189 */     Asserts.check(!this.isShutDown, "Connection pool shut down");
/*     */     
/* 191 */     return new Future<E>()
/*     */       {
/*     */         private volatile boolean cancelled;
/*     */         
/*     */         private volatile boolean done;
/*     */         private volatile E entry;
/*     */         
/*     */         public boolean cancel(boolean mayInterruptIfRunning) {
/* 199 */           this.cancelled = true;
/* 200 */           AbstractConnPool.this.lock.lock();
/*     */           try {
/* 202 */             AbstractConnPool.this.condition.signalAll();
/*     */           } finally {
/* 204 */             AbstractConnPool.this.lock.unlock();
/*     */           } 
/* 206 */           synchronized (this) {
/* 207 */             boolean result = !this.done;
/* 208 */             this.done = true;
/* 209 */             if (callback != null) {
/* 210 */               callback.cancelled();
/*     */             }
/* 212 */             return result;
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean isCancelled() {
/* 218 */           return this.cancelled;
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean isDone() {
/* 223 */           return this.done;
/*     */         }
/*     */ 
/*     */         
/*     */         public E get() throws InterruptedException, ExecutionException {
/*     */           try {
/* 229 */             return get(0L, TimeUnit.MILLISECONDS);
/* 230 */           } catch (TimeoutException ex) {
/* 231 */             throw new ExecutionException(ex);
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/*     */         public E get(long timeout, TimeUnit tunit) throws InterruptedException, ExecutionException, TimeoutException {
/* 237 */           if (this.entry != null) {
/* 238 */             return this.entry;
/*     */           }
/* 240 */           synchronized (this) {
/*     */             while (true) {
/*     */               try {
/* 243 */                 PoolEntry poolEntry = (PoolEntry)AbstractConnPool.this.getPoolEntryBlocking((T)route, state, timeout, tunit, this);
/* 244 */                 if (AbstractConnPool.this.validateAfterInactivity > 0 && 
/* 245 */                   poolEntry.getUpdated() + AbstractConnPool.this.validateAfterInactivity <= System.currentTimeMillis() && 
/* 246 */                   !AbstractConnPool.this.validate(poolEntry)) {
/* 247 */                   poolEntry.close();
/* 248 */                   AbstractConnPool.this.release(poolEntry, false);
/*     */                   
/*     */                   continue;
/*     */                 } 
/*     */                 
/* 253 */                 this.entry = (E)poolEntry;
/* 254 */                 this.done = true;
/* 255 */                 AbstractConnPool.this.onLease(this.entry);
/* 256 */                 if (callback != null) {
/* 257 */                   callback.completed(this.entry);
/*     */                 }
/* 259 */                 return this.entry;
/*     */               }
/* 261 */               catch (IOException ex) {
/* 262 */                 this.done = true;
/* 263 */                 if (callback != null) {
/* 264 */                   callback.failed(ex);
/*     */                 }
/* 266 */                 throw new ExecutionException(ex);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Future<E> lease(T route, Object state) {
/* 291 */     return lease(route, state, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private E getPoolEntryBlocking(T route, Object state, long timeout, TimeUnit tunit, Future<E> future) throws IOException, InterruptedException, TimeoutException {
/* 299 */     Date deadline = null;
/* 300 */     if (timeout > 0L) {
/* 301 */       deadline = new Date(System.currentTimeMillis() + tunit.toMillis(timeout));
/*     */     }
/* 303 */     this.lock.lock(); try {
/*     */       boolean success;
/* 305 */       RouteSpecificPool<T, C, E> pool = getPool(route);
/*     */       do {
/*     */         E entry;
/* 308 */         Asserts.check(!this.isShutDown, "Connection pool shut down");
/*     */         while (true) {
/* 310 */           entry = pool.getFree(state);
/* 311 */           if (entry == null) {
/*     */             break;
/*     */           }
/* 314 */           if (entry.isExpired(System.currentTimeMillis())) {
/* 315 */             entry.close();
/*     */           }
/* 317 */           if (entry.isClosed()) {
/* 318 */             this.available.remove(entry);
/* 319 */             pool.free(entry, false);
/*     */             continue;
/*     */           } 
/*     */           break;
/*     */         } 
/* 324 */         if (entry != null) {
/* 325 */           this.available.remove(entry);
/* 326 */           this.leased.add(entry);
/* 327 */           onReuse(entry);
/* 328 */           return entry;
/*     */         } 
/*     */ 
/*     */         
/* 332 */         int maxPerRoute = getMax(route);
/*     */         
/* 334 */         int excess = Math.max(0, pool.getAllocatedCount() + 1 - maxPerRoute);
/* 335 */         if (excess > 0) {
/* 336 */           for (int i = 0; i < excess; i++) {
/* 337 */             E lastUsed = pool.getLastUsed();
/* 338 */             if (lastUsed == null) {
/*     */               break;
/*     */             }
/* 341 */             lastUsed.close();
/* 342 */             this.available.remove(lastUsed);
/* 343 */             pool.remove(lastUsed);
/*     */           } 
/*     */         }
/*     */         
/* 347 */         if (pool.getAllocatedCount() < maxPerRoute) {
/* 348 */           int totalUsed = this.leased.size();
/* 349 */           int freeCapacity = Math.max(this.maxTotal - totalUsed, 0);
/* 350 */           if (freeCapacity > 0) {
/* 351 */             int totalAvailable = this.available.size();
/* 352 */             if (totalAvailable > freeCapacity - 1 && 
/* 353 */               !this.available.isEmpty()) {
/* 354 */               PoolEntry poolEntry = (PoolEntry)this.available.removeLast();
/* 355 */               poolEntry.close();
/* 356 */               RouteSpecificPool<T, C, E> otherpool = getPool((T)poolEntry.getRoute());
/* 357 */               otherpool.remove((E)poolEntry);
/*     */             } 
/*     */             
/* 360 */             C conn = this.connFactory.create(route);
/* 361 */             entry = pool.add(conn);
/* 362 */             this.leased.add(entry);
/* 363 */             return entry;
/*     */           } 
/*     */         } 
/*     */         
/* 367 */         success = false;
/*     */         try {
/* 369 */           if (future.isCancelled()) {
/* 370 */             throw new InterruptedException("Operation interrupted");
/*     */           }
/* 372 */           pool.queue(future);
/* 373 */           this.pending.add(future);
/* 374 */           if (deadline != null) {
/* 375 */             success = this.condition.awaitUntil(deadline);
/*     */           } else {
/* 377 */             this.condition.await();
/* 378 */             success = true;
/*     */           } 
/* 380 */           if (future.isCancelled()) {
/* 381 */             throw new InterruptedException("Operation interrupted");
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */         finally {
/*     */           
/* 388 */           pool.unqueue(future);
/* 389 */           this.pending.remove(future);
/*     */         }
/*     */       
/* 392 */       } while (success || deadline == null || deadline.getTime() > System.currentTimeMillis());
/*     */ 
/*     */ 
/*     */       
/* 396 */       throw new TimeoutException("Timeout waiting for connection");
/*     */     } finally {
/* 398 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void release(E entry, boolean reusable) {
/* 404 */     this.lock.lock();
/*     */     try {
/* 406 */       if (this.leased.remove(entry)) {
/* 407 */         RouteSpecificPool<T, C, E> pool = getPool((T)entry.getRoute());
/* 408 */         pool.free(entry, reusable);
/* 409 */         if (reusable && !this.isShutDown) {
/* 410 */           this.available.addFirst(entry);
/*     */         } else {
/* 412 */           entry.close();
/*     */         } 
/* 414 */         onRelease(entry);
/* 415 */         Future<E> future = pool.nextPending();
/* 416 */         if (future != null) {
/* 417 */           this.pending.remove(future);
/*     */         } else {
/* 419 */           future = this.pending.poll();
/*     */         } 
/* 421 */         if (future != null) {
/* 422 */           this.condition.signalAll();
/*     */         }
/*     */       } 
/*     */     } finally {
/* 426 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getMax(T route) {
/* 431 */     Integer v = this.maxPerRoute.get(route);
/* 432 */     if (v != null) {
/* 433 */       return v.intValue();
/*     */     }
/* 435 */     return this.defaultMaxPerRoute;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxTotal(int max) {
/* 441 */     Args.positive(max, "Max value");
/* 442 */     this.lock.lock();
/*     */     try {
/* 444 */       this.maxTotal = max;
/*     */     } finally {
/* 446 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxTotal() {
/* 452 */     this.lock.lock();
/*     */     try {
/* 454 */       return this.maxTotal;
/*     */     } finally {
/* 456 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDefaultMaxPerRoute(int max) {
/* 462 */     Args.positive(max, "Max per route value");
/* 463 */     this.lock.lock();
/*     */     try {
/* 465 */       this.defaultMaxPerRoute = max;
/*     */     } finally {
/* 467 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefaultMaxPerRoute() {
/* 473 */     this.lock.lock();
/*     */     try {
/* 475 */       return this.defaultMaxPerRoute;
/*     */     } finally {
/* 477 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaxPerRoute(T route, int max) {
/* 483 */     Args.notNull(route, "Route");
/* 484 */     Args.positive(max, "Max per route value");
/* 485 */     this.lock.lock();
/*     */     try {
/* 487 */       this.maxPerRoute.put(route, Integer.valueOf(max));
/*     */     } finally {
/* 489 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxPerRoute(T route) {
/* 495 */     Args.notNull(route, "Route");
/* 496 */     this.lock.lock();
/*     */     try {
/* 498 */       return getMax(route);
/*     */     } finally {
/* 500 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolStats getTotalStats() {
/* 506 */     this.lock.lock();
/*     */     try {
/* 508 */       return new PoolStats(this.leased.size(), this.pending.size(), this.available.size(), this.maxTotal);
/*     */     
/*     */     }
/*     */     finally {
/*     */ 
/*     */       
/* 514 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolStats getStats(T route) {
/* 520 */     Args.notNull(route, "Route");
/* 521 */     this.lock.lock();
/*     */     try {
/* 523 */       RouteSpecificPool<T, C, E> pool = getPool(route);
/* 524 */       return new PoolStats(pool.getLeasedCount(), pool.getPendingCount(), pool.getAvailableCount(), getMax(route));
/*     */     
/*     */     }
/*     */     finally {
/*     */ 
/*     */       
/* 530 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<T> getRoutes() {
/* 541 */     this.lock.lock();
/*     */     try {
/* 543 */       return new HashSet(this.routeToPool.keySet());
/*     */     } finally {
/* 545 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void enumAvailable(PoolEntryCallback<T, C> callback) {
/* 555 */     this.lock.lock();
/*     */     try {
/* 557 */       Iterator<E> it = this.available.iterator();
/* 558 */       while (it.hasNext()) {
/* 559 */         PoolEntry<T, C> poolEntry = (PoolEntry)it.next();
/* 560 */         callback.process(poolEntry);
/* 561 */         if (poolEntry.isClosed()) {
/* 562 */           RouteSpecificPool<T, C, E> pool = getPool(poolEntry.getRoute());
/* 563 */           pool.remove((E)poolEntry);
/* 564 */           it.remove();
/*     */         } 
/*     */       } 
/* 567 */       purgePoolMap();
/*     */     } finally {
/* 569 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void enumLeased(PoolEntryCallback<T, C> callback) {
/* 579 */     this.lock.lock();
/*     */     try {
/* 581 */       Iterator<E> it = this.leased.iterator();
/* 582 */       while (it.hasNext()) {
/* 583 */         PoolEntry<T, C> poolEntry = (PoolEntry)it.next();
/* 584 */         callback.process(poolEntry);
/*     */       } 
/*     */     } finally {
/* 587 */       this.lock.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void purgePoolMap() {
/* 592 */     Iterator<Map.Entry<T, RouteSpecificPool<T, C, E>>> it = this.routeToPool.entrySet().iterator();
/* 593 */     while (it.hasNext()) {
/* 594 */       Map.Entry<T, RouteSpecificPool<T, C, E>> entry = it.next();
/* 595 */       RouteSpecificPool<T, C, E> pool = entry.getValue();
/* 596 */       if (pool.getPendingCount() + pool.getAllocatedCount() == 0) {
/* 597 */         it.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeIdle(long idletime, TimeUnit tunit) {
/* 610 */     Args.notNull(tunit, "Time unit");
/* 611 */     long time = tunit.toMillis(idletime);
/* 612 */     if (time < 0L) {
/* 613 */       time = 0L;
/*     */     }
/* 615 */     final long deadline = System.currentTimeMillis() - time;
/* 616 */     enumAvailable(new PoolEntryCallback<T, C>()
/*     */         {
/*     */           public void process(PoolEntry<T, C> entry)
/*     */           {
/* 620 */             if (entry.getUpdated() <= deadline) {
/* 621 */               entry.close();
/*     */             }
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeExpired() {
/* 632 */     final long now = System.currentTimeMillis();
/* 633 */     enumAvailable(new PoolEntryCallback<T, C>()
/*     */         {
/*     */           public void process(PoolEntry<T, C> entry)
/*     */           {
/* 637 */             if (entry.isExpired(now)) {
/* 638 */               entry.close();
/*     */             }
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getValidateAfterInactivity() {
/* 650 */     return this.validateAfterInactivity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValidateAfterInactivity(int ms) {
/* 658 */     this.validateAfterInactivity = ms;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 663 */     StringBuilder buffer = new StringBuilder();
/* 664 */     buffer.append("[leased: ");
/* 665 */     buffer.append(this.leased);
/* 666 */     buffer.append("][available: ");
/* 667 */     buffer.append(this.available);
/* 668 */     buffer.append("][pending: ");
/* 669 */     buffer.append(this.pending);
/* 670 */     buffer.append("]");
/* 671 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   protected abstract E createEntry(T paramT, C paramC);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\pool\AbstractConnPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */