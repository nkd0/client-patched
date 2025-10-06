/*     */ package org.apache.http.pool;
/*     */ 
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.util.Args;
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
/*     */ public abstract class PoolEntry<T, C>
/*     */ {
/*     */   private final String id;
/*     */   private final T route;
/*     */   private final C conn;
/*     */   private final long created;
/*     */   private final long validityDeadline;
/*     */   private long updated;
/*     */   private long expiry;
/*     */   private volatile Object state;
/*     */   
/*     */   public PoolEntry(String id, T route, C conn, long timeToLive, TimeUnit tunit) {
/*  79 */     Args.notNull(route, "Route");
/*  80 */     Args.notNull(conn, "Connection");
/*  81 */     Args.notNull(tunit, "Time unit");
/*  82 */     this.id = id;
/*  83 */     this.route = route;
/*  84 */     this.conn = conn;
/*  85 */     this.created = System.currentTimeMillis();
/*  86 */     this.updated = this.created;
/*  87 */     if (timeToLive > 0L) {
/*  88 */       this.validityDeadline = this.created + tunit.toMillis(timeToLive);
/*     */     } else {
/*  90 */       this.validityDeadline = Long.MAX_VALUE;
/*     */     } 
/*  92 */     this.expiry = this.validityDeadline;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolEntry(String id, T route, C conn) {
/* 103 */     this(id, route, conn, 0L, TimeUnit.MILLISECONDS);
/*     */   }
/*     */   
/*     */   public String getId() {
/* 107 */     return this.id;
/*     */   }
/*     */   
/*     */   public T getRoute() {
/* 111 */     return this.route;
/*     */   }
/*     */   
/*     */   public C getConnection() {
/* 115 */     return this.conn;
/*     */   }
/*     */   
/*     */   public long getCreated() {
/* 119 */     return this.created;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getValidityDeadline() {
/* 126 */     return this.validityDeadline;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public long getValidUnit() {
/* 134 */     return this.validityDeadline;
/*     */   }
/*     */   
/*     */   public Object getState() {
/* 138 */     return this.state;
/*     */   }
/*     */   
/*     */   public void setState(Object state) {
/* 142 */     this.state = state;
/*     */   }
/*     */   
/*     */   public synchronized long getUpdated() {
/* 146 */     return this.updated;
/*     */   }
/*     */   
/*     */   public synchronized long getExpiry() {
/* 150 */     return this.expiry;
/*     */   }
/*     */   public synchronized void updateExpiry(long time, TimeUnit tunit) {
/*     */     long newExpiry;
/* 154 */     Args.notNull(tunit, "Time unit");
/* 155 */     this.updated = System.currentTimeMillis();
/*     */     
/* 157 */     if (time > 0L) {
/* 158 */       newExpiry = this.updated + tunit.toMillis(time);
/*     */     } else {
/* 160 */       newExpiry = Long.MAX_VALUE;
/*     */     } 
/* 162 */     this.expiry = Math.min(newExpiry, this.validityDeadline);
/*     */   }
/*     */   
/*     */   public synchronized boolean isExpired(long now) {
/* 166 */     return (now >= this.expiry);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void close();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean isClosed();
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 182 */     StringBuilder buffer = new StringBuilder();
/* 183 */     buffer.append("[id:");
/* 184 */     buffer.append(this.id);
/* 185 */     buffer.append("][route:");
/* 186 */     buffer.append(this.route);
/* 187 */     buffer.append("][state:");
/* 188 */     buffer.append(this.state);
/* 189 */     buffer.append("]");
/* 190 */     return buffer.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\pool\PoolEntry.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */