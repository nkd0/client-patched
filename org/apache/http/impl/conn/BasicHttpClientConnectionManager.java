/*     */ package org.apache.http.impl.conn;
/*     */ 
/*     */ import java.io.Closeable;
/*     */ import java.io.IOException;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.util.Date;
/*     */ import java.util.concurrent.TimeUnit;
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
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.Asserts;
/*     */ import org.apache.http.util.LangUtils;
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
/*     */ public class BasicHttpClientConnectionManager
/*     */   implements HttpClientConnectionManager, Closeable
/*     */ {
/*  85 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final HttpClientConnectionOperator connectionOperator;
/*     */   
/*     */   private final HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory;
/*     */   
/*     */   private ManagedHttpClientConnection conn;
/*     */   private HttpRoute route;
/*     */   private Object state;
/*     */   private long updated;
/*     */   private long expiry;
/*     */   private boolean leased;
/*     */   private SocketConfig socketConfig;
/*     */   private ConnectionConfig connConfig;
/*     */   private final AtomicBoolean isShutdown;
/*     */   
/*     */   private static Registry<ConnectionSocketFactory> getDefaultRegistry() {
/* 102 */     return RegistryBuilder.create().register("http", PlainConnectionSocketFactory.getSocketFactory()).register("https", SSLConnectionSocketFactory.getSocketFactory()).build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BasicHttpClientConnectionManager(Lookup<ConnectionSocketFactory> socketFactoryRegistry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory, SchemePortResolver schemePortResolver, DnsResolver dnsResolver) {
/* 113 */     this(new DefaultHttpClientConnectionOperator(socketFactoryRegistry, schemePortResolver, dnsResolver), connFactory);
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
/*     */   public BasicHttpClientConnectionManager(HttpClientConnectionOperator httpClientConnectionOperator, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory) {
/* 126 */     this.connectionOperator = (HttpClientConnectionOperator)Args.notNull(httpClientConnectionOperator, "Connection operator");
/* 127 */     this.connFactory = (connFactory != null) ? connFactory : ManagedHttpClientConnectionFactory.INSTANCE;
/* 128 */     this.expiry = Long.MAX_VALUE;
/* 129 */     this.socketConfig = SocketConfig.DEFAULT;
/* 130 */     this.connConfig = ConnectionConfig.DEFAULT;
/* 131 */     this.isShutdown = new AtomicBoolean(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BasicHttpClientConnectionManager(Lookup<ConnectionSocketFactory> socketFactoryRegistry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connFactory) {
/* 137 */     this(socketFactoryRegistry, connFactory, null, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicHttpClientConnectionManager(Lookup<ConnectionSocketFactory> socketFactoryRegistry) {
/* 142 */     this(socketFactoryRegistry, null, null, null);
/*     */   }
/*     */   
/*     */   public BasicHttpClientConnectionManager() {
/* 146 */     this((Lookup<ConnectionSocketFactory>)getDefaultRegistry(), null, null, null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/*     */     try {
/* 152 */       shutdown();
/*     */     } finally {
/* 154 */       super.finalize();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 160 */     shutdown();
/*     */   }
/*     */   
/*     */   HttpRoute getRoute() {
/* 164 */     return this.route;
/*     */   }
/*     */   
/*     */   Object getState() {
/* 168 */     return this.state;
/*     */   }
/*     */   
/*     */   public synchronized SocketConfig getSocketConfig() {
/* 172 */     return this.socketConfig;
/*     */   }
/*     */   
/*     */   public synchronized void setSocketConfig(SocketConfig socketConfig) {
/* 176 */     this.socketConfig = (socketConfig != null) ? socketConfig : SocketConfig.DEFAULT;
/*     */   }
/*     */   
/*     */   public synchronized ConnectionConfig getConnectionConfig() {
/* 180 */     return this.connConfig;
/*     */   }
/*     */   
/*     */   public synchronized void setConnectionConfig(ConnectionConfig connConfig) {
/* 184 */     this.connConfig = (connConfig != null) ? connConfig : ConnectionConfig.DEFAULT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ConnectionRequest requestConnection(final HttpRoute route, final Object state) {
/* 191 */     Args.notNull(route, "Route");
/* 192 */     return new ConnectionRequest()
/*     */       {
/*     */         
/*     */         public boolean cancel()
/*     */         {
/* 197 */           return false;
/*     */         }
/*     */ 
/*     */         
/*     */         public HttpClientConnection get(long timeout, TimeUnit tunit) {
/* 202 */           return BasicHttpClientConnectionManager.this.getConnection(route, state);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void closeConnection() {
/* 210 */     if (this.conn != null) {
/* 211 */       this.log.debug("Closing connection");
/*     */       try {
/* 213 */         this.conn.close();
/* 214 */       } catch (IOException iox) {
/* 215 */         if (this.log.isDebugEnabled()) {
/* 216 */           this.log.debug("I/O exception closing connection", iox);
/*     */         }
/*     */       } 
/* 219 */       this.conn = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void shutdownConnection() {
/* 224 */     if (this.conn != null) {
/* 225 */       this.log.debug("Shutting down connection");
/*     */       try {
/* 227 */         this.conn.shutdown();
/* 228 */       } catch (IOException iox) {
/* 229 */         if (this.log.isDebugEnabled()) {
/* 230 */           this.log.debug("I/O exception shutting down connection", iox);
/*     */         }
/*     */       } 
/* 233 */       this.conn = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void checkExpiry() {
/* 238 */     if (this.conn != null && System.currentTimeMillis() >= this.expiry) {
/* 239 */       if (this.log.isDebugEnabled()) {
/* 240 */         this.log.debug("Connection expired @ " + new Date(this.expiry));
/*     */       }
/* 242 */       closeConnection();
/*     */     } 
/*     */   }
/*     */   
/*     */   synchronized HttpClientConnection getConnection(HttpRoute route, Object state) {
/* 247 */     Asserts.check(!this.isShutdown.get(), "Connection manager has been shut down");
/* 248 */     if (this.log.isDebugEnabled()) {
/* 249 */       this.log.debug("Get connection for route " + route);
/*     */     }
/* 251 */     Asserts.check(!this.leased, "Connection is still allocated");
/* 252 */     if (!LangUtils.equals(this.route, route) || !LangUtils.equals(this.state, state)) {
/* 253 */       closeConnection();
/*     */     }
/* 255 */     this.route = route;
/* 256 */     this.state = state;
/* 257 */     checkExpiry();
/* 258 */     if (this.conn == null) {
/* 259 */       this.conn = (ManagedHttpClientConnection)this.connFactory.create(route, this.connConfig);
/*     */     }
/* 261 */     this.leased = true;
/* 262 */     return (HttpClientConnection)this.conn;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void releaseConnection(HttpClientConnection conn, Object state, long keepalive, TimeUnit tunit) {
/* 270 */     Args.notNull(conn, "Connection");
/* 271 */     Asserts.check((conn == this.conn), "Connection not obtained from this manager");
/* 272 */     if (this.log.isDebugEnabled()) {
/* 273 */       this.log.debug("Releasing connection " + conn);
/*     */     }
/* 275 */     if (this.isShutdown.get()) {
/*     */       return;
/*     */     }
/*     */     try {
/* 279 */       this.updated = System.currentTimeMillis();
/* 280 */       if (!this.conn.isOpen()) {
/* 281 */         this.conn = null;
/* 282 */         this.route = null;
/* 283 */         this.conn = null;
/* 284 */         this.expiry = Long.MAX_VALUE;
/*     */       } else {
/* 286 */         this.state = state;
/* 287 */         if (this.log.isDebugEnabled()) {
/*     */           String s;
/* 289 */           if (keepalive > 0L) {
/* 290 */             s = "for " + keepalive + " " + tunit;
/*     */           } else {
/* 292 */             s = "indefinitely";
/*     */           } 
/* 294 */           this.log.debug("Connection can be kept alive " + s);
/*     */         } 
/* 296 */         if (keepalive > 0L) {
/* 297 */           this.expiry = this.updated + tunit.toMillis(keepalive);
/*     */         } else {
/* 299 */           this.expiry = Long.MAX_VALUE;
/*     */         } 
/*     */       } 
/*     */     } finally {
/* 303 */       this.leased = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void connect(HttpClientConnection conn, HttpRoute route, int connectTimeout, HttpContext context) throws IOException {
/*     */     HttpHost host;
/* 313 */     Args.notNull(conn, "Connection");
/* 314 */     Args.notNull(route, "HTTP route");
/* 315 */     Asserts.check((conn == this.conn), "Connection not obtained from this manager");
/*     */     
/* 317 */     if (route.getProxyHost() != null) {
/* 318 */       host = route.getProxyHost();
/*     */     } else {
/* 320 */       host = route.getTargetHost();
/*     */     } 
/* 322 */     InetSocketAddress localAddress = route.getLocalSocketAddress();
/* 323 */     this.connectionOperator.connect(this.conn, host, localAddress, connectTimeout, this.socketConfig, context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void upgrade(HttpClientConnection conn, HttpRoute route, HttpContext context) throws IOException {
/* 332 */     Args.notNull(conn, "Connection");
/* 333 */     Args.notNull(route, "HTTP route");
/* 334 */     Asserts.check((conn == this.conn), "Connection not obtained from this manager");
/* 335 */     this.connectionOperator.upgrade(this.conn, route.getTargetHost(), context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void routeComplete(HttpClientConnection conn, HttpRoute route, HttpContext context) throws IOException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void closeExpiredConnections() {
/* 347 */     if (this.isShutdown.get()) {
/*     */       return;
/*     */     }
/* 350 */     if (!this.leased) {
/* 351 */       checkExpiry();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void closeIdleConnections(long idletime, TimeUnit tunit) {
/* 357 */     Args.notNull(tunit, "Time unit");
/* 358 */     if (this.isShutdown.get()) {
/*     */       return;
/*     */     }
/* 361 */     if (!this.leased) {
/* 362 */       long time = tunit.toMillis(idletime);
/* 363 */       if (time < 0L) {
/* 364 */         time = 0L;
/*     */       }
/* 366 */       long deadline = System.currentTimeMillis() - time;
/* 367 */       if (this.updated <= deadline) {
/* 368 */         closeConnection();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void shutdown() {
/* 375 */     if (this.isShutdown.compareAndSet(false, true))
/* 376 */       shutdownConnection(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\conn\BasicHttpClientConnectionManager.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */