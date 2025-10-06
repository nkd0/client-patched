/*    */ package org.apache.http.impl.conn;
/*    */ 
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import java.util.concurrent.atomic.AtomicLong;
/*    */ import org.apache.commons.logging.Log;
/*    */ import org.apache.commons.logging.LogFactory;
/*    */ import org.apache.http.annotation.Contract;
/*    */ import org.apache.http.annotation.ThreadingBehavior;
/*    */ import org.apache.http.conn.ManagedHttpClientConnection;
/*    */ import org.apache.http.conn.routing.HttpRoute;
/*    */ import org.apache.http.pool.AbstractConnPool;
/*    */ import org.apache.http.pool.ConnFactory;
/*    */ import org.apache.http.pool.PoolEntry;
/*    */ import org.apache.http.pool.PoolEntryCallback;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Contract(threading = ThreadingBehavior.SAFE)
/*    */ class CPool
/*    */   extends AbstractConnPool<HttpRoute, ManagedHttpClientConnection, CPoolEntry>
/*    */ {
/* 48 */   private static final AtomicLong COUNTER = new AtomicLong();
/*    */   
/* 50 */   private final Log log = LogFactory.getLog(CPool.class);
/*    */   
/*    */   private final long timeToLive;
/*    */   
/*    */   private final TimeUnit tunit;
/*    */ 
/*    */   
/*    */   public CPool(ConnFactory<HttpRoute, ManagedHttpClientConnection> connFactory, int defaultMaxPerRoute, int maxTotal, long timeToLive, TimeUnit tunit) {
/* 58 */     super(connFactory, defaultMaxPerRoute, maxTotal);
/* 59 */     this.timeToLive = timeToLive;
/* 60 */     this.tunit = tunit;
/*    */   }
/*    */ 
/*    */   
/*    */   protected CPoolEntry createEntry(HttpRoute route, ManagedHttpClientConnection conn) {
/* 65 */     String id = Long.toString(COUNTER.getAndIncrement());
/* 66 */     return new CPoolEntry(this.log, id, route, conn, this.timeToLive, this.tunit);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean validate(CPoolEntry entry) {
/* 71 */     return !((ManagedHttpClientConnection)entry.getConnection()).isStale();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void enumAvailable(PoolEntryCallback<HttpRoute, ManagedHttpClientConnection> callback) {
/* 76 */     super.enumAvailable(callback);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void enumLeased(PoolEntryCallback<HttpRoute, ManagedHttpClientConnection> callback) {
/* 81 */     super.enumLeased(callback);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\conn\CPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */