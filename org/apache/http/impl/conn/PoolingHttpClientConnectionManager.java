/*     */ package org.apache.http.impl.conn;
/*     */ 
/*     */ import java.io.Closeable;
/*     */ import java.io.IOException;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.Future;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.TimeoutException;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.HttpClientConnection;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.config.ConnectionConfig;
/*     */ import org.apache.http.config.Lookup;
/*     */ import org.apache.http.config.Registry;
/*     */ import org.apache.http.config.RegistryBuilder;
/*     */ import org.apache.http.config.SocketConfig;
/*     */ import org.apache.http.conn.ConnectionPoolTimeoutException;
/*     */ import org.apache.http.conn.ConnectionRequest;
/*     */ import org.apache.http.conn.DnsResolver;
/*     */ import org.apache.http.conn.HttpClientConnectionManager;
/*     */ import org.apache.http.conn.HttpClientConnectionOperator;
/*     */ import org.apache.http.conn.HttpConnectionFactory;
/*     */ import org.apache.http.conn.ManagedHttpClientConnection;
/*     */ import org.apache.http.conn.SchemePortResolver;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.conn.socket.ConnectionSocketFactory;
/*     */ import org.apache.http.conn.socket.PlainConnectionSocketFactory;
/*     */ import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
/*     */ import org.apache.http.pool.ConnFactory;
/*     */ import org.apache.http.pool.ConnPoolControl;
/*     */ import org.apache.http.pool.PoolEntryCallback;
/*     */ import org.apache.http.pool.PoolStats;
/*     */ import org.apache.http.protocol.HttpContext;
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
/*     */ public class PoolingHttpClientConnectionManager
/*     */   implements HttpClientConnectionManager, ConnPoolControl<HttpRoute>, Closeable
/*     */ {
/* 107 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final ConfigData configData;
/*     */   private final CPool pool;
/*     */   private final HttpClientConnectionOperator connectionOperator;
/*     */   private final AtomicBoolean isShutDown;
/*     */   
/*     */   private static Registry<ConnectionSocketFactory> getDefaultRegistry() {
/* 115 */     return RegistryBuilder.create().register("http", PlainConnectionSocketFactory.getSocketFactory()).register("https", SSLConnectionSocketFactory.getSocketFactory()).build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager() {
/* 122 */     this(getDefaultRegistry());
/*     */   }
/*     */   
/*     */   public PoolingHttpClientConnectionManager(long timeToLive, TimeUnit tunit) {
/* 126 */     this(getDefaultRegistry(), null, null, null, timeToLive, tunit);
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> socketFactoryRegistry) {
/* 131 */     this(socketFactoryRegistry, null, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> socketFactoryRegistry, DnsResolver dnsResolver) {
/* 137 */     this(socketFactoryRegistry, null, dnsResolver);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> socketFactoryRegistry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory) {
/* 143 */     this(socketFactoryRegistry, connFactory, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory) {
/* 148 */     this(getDefaultRegistry(), connFactory, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> socketFactoryRegistry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory, DnsResolver dnsResolver) {
/* 155 */     this(socketFactoryRegistry, connFactory, null, dnsResolver, -1L, TimeUnit.MILLISECONDS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> socketFactoryRegistry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory, SchemePortResolver schemePortResolver, DnsResolver dnsResolver, long timeToLive, TimeUnit tunit) {
/* 164 */     this(new DefaultHttpClientConnectionOperator((Lookup<ConnectionSocketFactory>)socketFactoryRegistry, schemePortResolver, dnsResolver), connFactory, timeToLive, tunit);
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
/*     */   public PoolingHttpClientConnectionManager(HttpClientConnectionOperator httpClientConnectionOperator, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory, long timeToLive, TimeUnit tunit) {
/* 179 */     this.configData = new ConfigData();
/* 180 */     this.pool = new CPool(new InternalConnectionFactory(this.configData, connFactory), 2, 20, timeToLive, tunit);
/*     */     
/* 182 */     this.pool.setValidateAfterInactivity(2000);
/* 183 */     this.connectionOperator = (HttpClientConnectionOperator)Args.notNull(httpClientConnectionOperator, "HttpClientConnectionOperator");
/* 184 */     this.isShutDown = new AtomicBoolean(false);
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
/*     */   PoolingHttpClientConnectionManager(CPool pool, Lookup<ConnectionSocketFactory> socketFactoryRegistry, SchemePortResolver schemePortResolver, DnsResolver dnsResolver) {
/* 196 */     this.configData = new ConfigData();
/* 197 */     this.pool = pool;
/* 198 */     this.connectionOperator = new DefaultHttpClientConnectionOperator(socketFactoryRegistry, schemePortResolver, dnsResolver);
/*     */     
/* 200 */     this.isShutDown = new AtomicBoolean(false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/*     */     try {
/* 206 */       shutdown();
/*     */     } finally {
/* 208 */       super.finalize();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 214 */     shutdown();
/*     */   }
/*     */   
/*     */   private String format(HttpRoute route, Object state) {
/* 218 */     StringBuilder buf = new StringBuilder();
/* 219 */     buf.append("[route: ").append(route).append("]");
/* 220 */     if (state != null) {
/* 221 */       buf.append("[state: ").append(state).append("]");
/*     */     }
/* 223 */     return buf.toString();
/*     */   }
/*     */   
/*     */   private String formatStats(HttpRoute route) {
/* 227 */     StringBuilder buf = new StringBuilder();
/* 228 */     PoolStats totals = this.pool.getTotalStats();
/* 229 */     PoolStats stats = this.pool.getStats(route);
/* 230 */     buf.append("[total kept alive: ").append(totals.getAvailable()).append("; ");
/* 231 */     buf.append("route allocated: ").append(stats.getLeased() + stats.getAvailable());
/* 232 */     buf.append(" of ").append(stats.getMax()).append("; ");
/* 233 */     buf.append("total allocated: ").append(totals.getLeased() + totals.getAvailable());
/* 234 */     buf.append(" of ").append(totals.getMax()).append("]");
/* 235 */     return buf.toString();
/*     */   }
/*     */   
/*     */   private String format(CPoolEntry entry) {
/* 239 */     StringBuilder buf = new StringBuilder();
/* 240 */     buf.append("[id: ").append(entry.getId()).append("]");
/* 241 */     buf.append("[route: ").append(entry.getRoute()).append("]");
/* 242 */     Object state = entry.getState();
/* 243 */     if (state != null) {
/* 244 */       buf.append("[state: ").append(state).append("]");
/*     */     }
/* 246 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConnectionRequest requestConnection(HttpRoute route, Object state) {
/* 253 */     Args.notNull(route, "HTTP route");
/* 254 */     if (this.log.isDebugEnabled()) {
/* 255 */       this.log.debug("Connection request: " + format(route, state) + formatStats(route));
/*     */     }
/* 257 */     final Future<CPoolEntry> future = this.pool.lease(route, state, null);
/* 258 */     return new ConnectionRequest()
/*     */       {
/*     */         public boolean cancel()
/*     */         {
/* 262 */           return future.cancel(true);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public HttpClientConnection get(long timeout, TimeUnit tunit) throws InterruptedException, ExecutionException, ConnectionPoolTimeoutException {
/* 269 */           return PoolingHttpClientConnectionManager.this.leaseConnection(future, timeout, tunit);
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
/*     */   protected HttpClientConnection leaseConnection(Future<CPoolEntry> future, long timeout, TimeUnit tunit) throws InterruptedException, ExecutionException, ConnectionPoolTimeoutException {
/*     */     try {
/* 282 */       CPoolEntry entry = future.get(timeout, tunit);
/* 283 */       if (entry == null || future.isCancelled()) {
/* 284 */         throw new InterruptedException();
/*     */       }
/* 286 */       Asserts.check((entry.getConnection() != null), "Pool entry with no connection");
/* 287 */       if (this.log.isDebugEnabled()) {
/* 288 */         this.log.debug("Connection leased: " + format(entry) + formatStats((HttpRoute)entry.getRoute()));
/*     */       }
/* 290 */       return CPoolProxy.newProxy(entry);
/* 291 */     } catch (TimeoutException ex) {
/* 292 */       throw new ConnectionPoolTimeoutException("Timeout waiting for connection from pool");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void releaseConnection(HttpClientConnection managedConn, Object state, long keepalive, TimeUnit tunit) {
/* 301 */     Args.notNull(managedConn, "Managed connection");
/* 302 */     synchronized (managedConn) {
/* 303 */       CPoolEntry entry = CPoolProxy.detach(managedConn);
/* 304 */       if (entry == null) {
/*     */         return;
/*     */       }
/* 307 */       ManagedHttpClientConnection conn = (ManagedHttpClientConnection)entry.getConnection();
/*     */       try {
/* 309 */         if (conn.isOpen()) {
/* 310 */           TimeUnit effectiveUnit = (tunit != null) ? tunit : TimeUnit.MILLISECONDS;
/* 311 */           entry.setState(state);
/* 312 */           entry.updateExpiry(keepalive, effectiveUnit);
/* 313 */           if (this.log.isDebugEnabled()) {
/*     */             String s;
/* 315 */             if (keepalive > 0L) {
/* 316 */               s = "for " + (effectiveUnit.toMillis(keepalive) / 1000.0D) + " seconds";
/*     */             } else {
/* 318 */               s = "indefinitely";
/*     */             } 
/* 320 */             this.log.debug("Connection " + format(entry) + " can be kept alive " + s);
/*     */           } 
/*     */         } 
/*     */       } finally {
/* 324 */         this.pool.release(entry, (conn.isOpen() && entry.isRouteComplete()));
/* 325 */         if (this.log.isDebugEnabled()) {
/* 326 */           this.log.debug("Connection released: " + format(entry) + formatStats((HttpRoute)entry.getRoute()));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void connect(HttpClientConnection managedConn, HttpRoute route, int connectTimeout, HttpContext context) throws IOException {
/*     */     ManagedHttpClientConnection conn;
/*     */     HttpHost host;
/* 338 */     Args.notNull(managedConn, "Managed Connection");
/* 339 */     Args.notNull(route, "HTTP route");
/*     */     
/* 341 */     synchronized (managedConn) {
/* 342 */       CPoolEntry entry = CPoolProxy.getPoolEntry(managedConn);
/* 343 */       conn = (ManagedHttpClientConnection)entry.getConnection();
/*     */     } 
/*     */     
/* 346 */     if (route.getProxyHost() != null) {
/* 347 */       host = route.getProxyHost();
/*     */     } else {
/* 349 */       host = route.getTargetHost();
/*     */     } 
/* 351 */     InetSocketAddress localAddress = route.getLocalSocketAddress();
/* 352 */     SocketConfig socketConfig = this.configData.getSocketConfig(host);
/* 353 */     if (socketConfig == null) {
/* 354 */       socketConfig = this.configData.getDefaultSocketConfig();
/*     */     }
/* 356 */     if (socketConfig == null) {
/* 357 */       socketConfig = SocketConfig.DEFAULT;
/*     */     }
/* 359 */     this.connectionOperator.connect(conn, host, localAddress, connectTimeout, socketConfig, context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void upgrade(HttpClientConnection managedConn, HttpRoute route, HttpContext context) throws IOException {
/*     */     ManagedHttpClientConnection conn;
/* 368 */     Args.notNull(managedConn, "Managed Connection");
/* 369 */     Args.notNull(route, "HTTP route");
/*     */     
/* 371 */     synchronized (managedConn) {
/* 372 */       CPoolEntry entry = CPoolProxy.getPoolEntry(managedConn);
/* 373 */       conn = (ManagedHttpClientConnection)entry.getConnection();
/*     */     } 
/* 375 */     this.connectionOperator.upgrade(conn, route.getTargetHost(), context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void routeComplete(HttpClientConnection managedConn, HttpRoute route, HttpContext context) throws IOException {
/* 383 */     Args.notNull(managedConn, "Managed Connection");
/* 384 */     Args.notNull(route, "HTTP route");
/* 385 */     synchronized (managedConn) {
/* 386 */       CPoolEntry entry = CPoolProxy.getPoolEntry(managedConn);
/* 387 */       entry.markRouteComplete();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/* 393 */     if (this.isShutDown.compareAndSet(false, true)) {
/* 394 */       this.log.debug("Connection manager is shutting down");
/*     */       try {
/* 396 */         this.pool.shutdown();
/* 397 */       } catch (IOException ex) {
/* 398 */         this.log.debug("I/O exception shutting down connection manager", ex);
/*     */       } 
/* 400 */       this.log.debug("Connection manager shut down");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void closeIdleConnections(long idleTimeout, TimeUnit tunit) {
/* 406 */     if (this.log.isDebugEnabled()) {
/* 407 */       this.log.debug("Closing connections idle longer than " + idleTimeout + " " + tunit);
/*     */     }
/* 409 */     this.pool.closeIdle(idleTimeout, tunit);
/*     */   }
/*     */ 
/*     */   
/*     */   public void closeExpiredConnections() {
/* 414 */     this.log.debug("Closing expired connections");
/* 415 */     this.pool.closeExpired();
/*     */   }
/*     */   
/*     */   protected void enumAvailable(PoolEntryCallback<HttpRoute, ManagedHttpClientConnection> callback) {
/* 419 */     this.pool.enumAvailable(callback);
/*     */   }
/*     */   
/*     */   protected void enumLeased(PoolEntryCallback<HttpRoute, ManagedHttpClientConnection> callback) {
/* 423 */     this.pool.enumLeased(callback);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxTotal() {
/* 428 */     return this.pool.getMaxTotal();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaxTotal(int max) {
/* 433 */     this.pool.setMaxTotal(max);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefaultMaxPerRoute() {
/* 438 */     return this.pool.getDefaultMaxPerRoute();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDefaultMaxPerRoute(int max) {
/* 443 */     this.pool.setDefaultMaxPerRoute(max);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxPerRoute(HttpRoute route) {
/* 448 */     return this.pool.getMaxPerRoute(route);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaxPerRoute(HttpRoute route, int max) {
/* 453 */     this.pool.setMaxPerRoute(route, max);
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolStats getTotalStats() {
/* 458 */     return this.pool.getTotalStats();
/*     */   }
/*     */ 
/*     */   
/*     */   public PoolStats getStats(HttpRoute route) {
/* 463 */     return this.pool.getStats(route);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<HttpRoute> getRoutes() {
/* 470 */     return this.pool.getRoutes();
/*     */   }
/*     */   
/*     */   public SocketConfig getDefaultSocketConfig() {
/* 474 */     return this.configData.getDefaultSocketConfig();
/*     */   }
/*     */   
/*     */   public void setDefaultSocketConfig(SocketConfig defaultSocketConfig) {
/* 478 */     this.configData.setDefaultSocketConfig(defaultSocketConfig);
/*     */   }
/*     */   
/*     */   public ConnectionConfig getDefaultConnectionConfig() {
/* 482 */     return this.configData.getDefaultConnectionConfig();
/*     */   }
/*     */   
/*     */   public void setDefaultConnectionConfig(ConnectionConfig defaultConnectionConfig) {
/* 486 */     this.configData.setDefaultConnectionConfig(defaultConnectionConfig);
/*     */   }
/*     */   
/*     */   public SocketConfig getSocketConfig(HttpHost host) {
/* 490 */     return this.configData.getSocketConfig(host);
/*     */   }
/*     */   
/*     */   public void setSocketConfig(HttpHost host, SocketConfig socketConfig) {
/* 494 */     this.configData.setSocketConfig(host, socketConfig);
/*     */   }
/*     */   
/*     */   public ConnectionConfig getConnectionConfig(HttpHost host) {
/* 498 */     return this.configData.getConnectionConfig(host);
/*     */   }
/*     */   
/*     */   public void setConnectionConfig(HttpHost host, ConnectionConfig connectionConfig) {
/* 502 */     this.configData.setConnectionConfig(host, connectionConfig);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getValidateAfterInactivity() {
/* 511 */     return this.pool.getValidateAfterInactivity();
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
/*     */   public void setValidateAfterInactivity(int ms) {
/* 526 */     this.pool.setValidateAfterInactivity(ms);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static class ConfigData
/*     */   {
/* 538 */     private final Map<HttpHost, SocketConfig> socketConfigMap = new ConcurrentHashMap<HttpHost, SocketConfig>();
/* 539 */     private final Map<HttpHost, ConnectionConfig> connectionConfigMap = new ConcurrentHashMap<HttpHost, ConnectionConfig>();
/*     */     private volatile SocketConfig defaultSocketConfig;
/*     */     
/*     */     public SocketConfig getDefaultSocketConfig() {
/* 543 */       return this.defaultSocketConfig;
/*     */     }
/*     */     private volatile ConnectionConfig defaultConnectionConfig;
/*     */     public void setDefaultSocketConfig(SocketConfig defaultSocketConfig) {
/* 547 */       this.defaultSocketConfig = defaultSocketConfig;
/*     */     }
/*     */     
/*     */     public ConnectionConfig getDefaultConnectionConfig() {
/* 551 */       return this.defaultConnectionConfig;
/*     */     }
/*     */     
/*     */     public void setDefaultConnectionConfig(ConnectionConfig defaultConnectionConfig) {
/* 555 */       this.defaultConnectionConfig = defaultConnectionConfig;
/*     */     }
/*     */     
/*     */     public SocketConfig getSocketConfig(HttpHost host) {
/* 559 */       return this.socketConfigMap.get(host);
/*     */     }
/*     */     
/*     */     public void setSocketConfig(HttpHost host, SocketConfig socketConfig) {
/* 563 */       this.socketConfigMap.put(host, socketConfig);
/*     */     }
/*     */     
/*     */     public ConnectionConfig getConnectionConfig(HttpHost host) {
/* 567 */       return this.connectionConfigMap.get(host);
/*     */     }
/*     */     
/*     */     public void setConnectionConfig(HttpHost host, ConnectionConfig connectionConfig) {
/* 571 */       this.connectionConfigMap.put(host, connectionConfig);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class InternalConnectionFactory
/*     */     implements ConnFactory<HttpRoute, ManagedHttpClientConnection>
/*     */   {
/*     */     private final PoolingHttpClientConnectionManager.ConfigData configData;
/*     */     
/*     */     private final HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory;
/*     */ 
/*     */     
/*     */     InternalConnectionFactory(PoolingHttpClientConnectionManager.ConfigData configData, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory) {
/* 585 */       this.configData = (configData != null) ? configData : new PoolingHttpClientConnectionManager.ConfigData();
/* 586 */       this.connFactory = (connFactory != null) ? connFactory : ManagedHttpClientConnectionFactory.INSTANCE;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public ManagedHttpClientConnection create(HttpRoute route) throws IOException {
/* 592 */       ConnectionConfig config = null;
/* 593 */       if (route.getProxyHost() != null) {
/* 594 */         config = this.configData.getConnectionConfig(route.getProxyHost());
/*     */       }
/* 596 */       if (config == null) {
/* 597 */         config = this.configData.getConnectionConfig(route.getTargetHost());
/*     */       }
/* 599 */       if (config == null) {
/* 600 */         config = this.configData.getDefaultConnectionConfig();
/*     */       }
/* 602 */       if (config == null) {
/* 603 */         config = ConnectionConfig.DEFAULT;
/*     */       }
/* 605 */       return (ManagedHttpClientConnection)this.connFactory.create(route, config);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\conn\PoolingHttpClientConnectionManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */