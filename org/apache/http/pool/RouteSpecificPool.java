/*     */ package org.apache.http.pool;
/*     */ 
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.Future;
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
/*     */ abstract class RouteSpecificPool<T, C, E extends PoolEntry<T, C>>
/*     */ {
/*     */   private final T route;
/*     */   private final Set<E> leased;
/*     */   private final LinkedList<E> available;
/*     */   private final LinkedList<Future<E>> pending;
/*     */   
/*     */   RouteSpecificPool(T route) {
/*  47 */     this.route = route;
/*  48 */     this.leased = new HashSet<E>();
/*  49 */     this.available = new LinkedList<E>();
/*  50 */     this.pending = new LinkedList<Future<E>>();
/*     */   }
/*     */   
/*     */   protected abstract E createEntry(C paramC);
/*     */   
/*     */   public final T getRoute() {
/*  56 */     return this.route;
/*     */   }
/*     */   
/*     */   public int getLeasedCount() {
/*  60 */     return this.leased.size();
/*     */   }
/*     */   
/*     */   public int getPendingCount() {
/*  64 */     return this.pending.size();
/*     */   }
/*     */   
/*     */   public int getAvailableCount() {
/*  68 */     return this.available.size();
/*     */   }
/*     */   
/*     */   public int getAllocatedCount() {
/*  72 */     return this.available.size() + this.leased.size();
/*     */   }
/*     */   
/*     */   public E getFree(Object state) {
/*  76 */     if (!this.available.isEmpty()) {
/*  77 */       if (state != null) {
/*  78 */         Iterator<E> iterator = this.available.iterator();
/*  79 */         while (iterator.hasNext()) {
/*  80 */           PoolEntry poolEntry = (PoolEntry)iterator.next();
/*  81 */           if (state.equals(poolEntry.getState())) {
/*  82 */             iterator.remove();
/*  83 */             this.leased.add((E)poolEntry);
/*  84 */             return (E)poolEntry;
/*     */           } 
/*     */         } 
/*     */       } 
/*  88 */       Iterator<E> it = this.available.iterator();
/*  89 */       while (it.hasNext()) {
/*  90 */         PoolEntry poolEntry = (PoolEntry)it.next();
/*  91 */         if (poolEntry.getState() == null) {
/*  92 */           it.remove();
/*  93 */           this.leased.add((E)poolEntry);
/*  94 */           return (E)poolEntry;
/*     */         } 
/*     */       } 
/*     */     } 
/*  98 */     return null;
/*     */   }
/*     */   
/*     */   public E getLastUsed() {
/* 102 */     if (!this.available.isEmpty()) {
/* 103 */       return this.available.getLast();
/*     */     }
/* 105 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(E entry) {
/* 110 */     Args.notNull(entry, "Pool entry");
/* 111 */     if (!this.available.remove(entry) && 
/* 112 */       !this.leased.remove(entry)) {
/* 113 */       return false;
/*     */     }
/*     */     
/* 116 */     return true;
/*     */   }
/*     */   
/*     */   public void free(E entry, boolean reusable) {
/* 120 */     Args.notNull(entry, "Pool entry");
/* 121 */     boolean found = this.leased.remove(entry);
/* 122 */     Asserts.check(found, "Entry %s has not been leased from this pool", entry);
/* 123 */     if (reusable) {
/* 124 */       this.available.addFirst(entry);
/*     */     }
/*     */   }
/*     */   
/*     */   public E add(C conn) {
/* 129 */     E entry = createEntry(conn);
/* 130 */     this.leased.add(entry);
/* 131 */     return entry;
/*     */   }
/*     */   
/*     */   public void queue(Future<E> future) {
/* 135 */     if (future == null) {
/*     */       return;
/*     */     }
/* 138 */     this.pending.add(future);
/*     */   }
/*     */   
/*     */   public Future<E> nextPending() {
/* 142 */     return this.pending.poll();
/*     */   }
/*     */   
/*     */   public void unqueue(Future<E> future) {
/* 146 */     if (future == null) {
/*     */       return;
/*     */     }
/*     */     
/* 150 */     this.pending.remove(future);
/*     */   }
/*     */   
/*     */   public void shutdown() {
/* 154 */     for (Future<E> future : this.pending) {
/* 155 */       future.cancel(true);
/*     */     }
/* 157 */     this.pending.clear();
/* 158 */     for (PoolEntry poolEntry : this.available) {
/* 159 */       poolEntry.close();
/*     */     }
/* 161 */     this.available.clear();
/* 162 */     for (PoolEntry poolEntry : this.leased) {
/* 163 */       poolEntry.close();
/*     */     }
/* 165 */     this.leased.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 170 */     StringBuilder buffer = new StringBuilder();
/* 171 */     buffer.append("[route: ");
/* 172 */     buffer.append(this.route);
/* 173 */     buffer.append("][leased: ");
/* 174 */     buffer.append(this.leased.size());
/* 175 */     buffer.append("][available: ");
/* 176 */     buffer.append(this.available.size());
/* 177 */     buffer.append("][pending: ");
/* 178 */     buffer.append(this.pending.size());
/* 179 */     buffer.append("]");
/* 180 */     return buffer.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\pool\RouteSpecificPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */