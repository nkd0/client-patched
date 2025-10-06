/*     */ package org.apache.http.impl.conn;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.Socket;
/*     */ import javax.net.ssl.SSLSession;
/*     */ import org.apache.http.HttpClientConnection;
/*     */ import org.apache.http.HttpConnectionMetrics;
/*     */ import org.apache.http.HttpEntityEnclosingRequest;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.conn.ManagedHttpClientConnection;
/*     */ import org.apache.http.protocol.HttpContext;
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
/*     */ class CPoolProxy
/*     */   implements ManagedHttpClientConnection, HttpContext
/*     */ {
/*     */   private volatile CPoolEntry poolEntry;
/*     */   
/*     */   CPoolProxy(CPoolEntry entry) {
/*  53 */     this.poolEntry = entry;
/*     */   }
/*     */   
/*     */   CPoolEntry getPoolEntry() {
/*  57 */     return this.poolEntry;
/*     */   }
/*     */   
/*     */   CPoolEntry detach() {
/*  61 */     CPoolEntry local = this.poolEntry;
/*  62 */     this.poolEntry = null;
/*  63 */     return local;
/*     */   }
/*     */   
/*     */   ManagedHttpClientConnection getConnection() {
/*  67 */     CPoolEntry local = this.poolEntry;
/*  68 */     if (local == null) {
/*  69 */       return null;
/*     */     }
/*  71 */     return (ManagedHttpClientConnection)local.getConnection();
/*     */   }
/*     */   
/*     */   ManagedHttpClientConnection getValidConnection() {
/*  75 */     ManagedHttpClientConnection conn = getConnection();
/*  76 */     if (conn == null) {
/*  77 */       throw new ConnectionShutdownException();
/*     */     }
/*  79 */     return conn;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/*  84 */     CPoolEntry local = this.poolEntry;
/*  85 */     if (local != null) {
/*  86 */       local.closeConnection();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() throws IOException {
/*  92 */     CPoolEntry local = this.poolEntry;
/*  93 */     if (local != null) {
/*  94 */       local.shutdownConnection();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOpen() {
/* 100 */     CPoolEntry local = this.poolEntry;
/* 101 */     if (local != null) {
/* 102 */       return !local.isClosed();
/*     */     }
/* 104 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStale() {
/* 110 */     ManagedHttpClientConnection managedHttpClientConnection = getConnection();
/* 111 */     if (managedHttpClientConnection != null) {
/* 112 */       return managedHttpClientConnection.isStale();
/*     */     }
/* 114 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSocketTimeout(int timeout) {
/* 120 */     getValidConnection().setSocketTimeout(timeout);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSocketTimeout() {
/* 125 */     return getValidConnection().getSocketTimeout();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/* 130 */     return getValidConnection().getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(Socket socket) throws IOException {
/* 135 */     getValidConnection().bind(socket);
/*     */   }
/*     */ 
/*     */   
/*     */   public Socket getSocket() {
/* 140 */     return getValidConnection().getSocket();
/*     */   }
/*     */ 
/*     */   
/*     */   public SSLSession getSSLSession() {
/* 145 */     return getValidConnection().getSSLSession();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isResponseAvailable(int timeout) throws IOException {
/* 150 */     return getValidConnection().isResponseAvailable(timeout);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendRequestHeader(HttpRequest request) throws HttpException, IOException {
/* 155 */     getValidConnection().sendRequestHeader(request);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendRequestEntity(HttpEntityEnclosingRequest request) throws HttpException, IOException {
/* 160 */     getValidConnection().sendRequestEntity(request);
/*     */   }
/*     */ 
/*     */   
/*     */   public HttpResponse receiveResponseHeader() throws HttpException, IOException {
/* 165 */     return getValidConnection().receiveResponseHeader();
/*     */   }
/*     */ 
/*     */   
/*     */   public void receiveResponseEntity(HttpResponse response) throws HttpException, IOException {
/* 170 */     getValidConnection().receiveResponseEntity(response);
/*     */   }
/*     */ 
/*     */   
/*     */   public void flush() throws IOException {
/* 175 */     getValidConnection().flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public HttpConnectionMetrics getMetrics() {
/* 180 */     return getValidConnection().getMetrics();
/*     */   }
/*     */ 
/*     */   
/*     */   public InetAddress getLocalAddress() {
/* 185 */     return getValidConnection().getLocalAddress();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLocalPort() {
/* 190 */     return getValidConnection().getLocalPort();
/*     */   }
/*     */ 
/*     */   
/*     */   public InetAddress getRemoteAddress() {
/* 195 */     return getValidConnection().getRemoteAddress();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRemotePort() {
/* 200 */     return getValidConnection().getRemotePort();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getAttribute(String id) {
/* 205 */     ManagedHttpClientConnection conn = getValidConnection();
/* 206 */     if (conn instanceof HttpContext) {
/* 207 */       return ((HttpContext)conn).getAttribute(id);
/*     */     }
/* 209 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttribute(String id, Object obj) {
/* 215 */     ManagedHttpClientConnection conn = getValidConnection();
/* 216 */     if (conn instanceof HttpContext) {
/* 217 */       ((HttpContext)conn).setAttribute(id, obj);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Object removeAttribute(String id) {
/* 223 */     ManagedHttpClientConnection conn = getValidConnection();
/* 224 */     if (conn instanceof HttpContext) {
/* 225 */       return ((HttpContext)conn).removeAttribute(id);
/*     */     }
/* 227 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 233 */     StringBuilder sb = new StringBuilder("CPoolProxy{");
/* 234 */     ManagedHttpClientConnection conn = getConnection();
/* 235 */     if (conn != null) {
/* 236 */       sb.append(conn);
/*     */     } else {
/* 238 */       sb.append("detached");
/*     */     } 
/* 240 */     sb.append('}');
/* 241 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public static HttpClientConnection newProxy(CPoolEntry poolEntry) {
/* 245 */     return (HttpClientConnection)new CPoolProxy(poolEntry);
/*     */   }
/*     */   
/*     */   private static CPoolProxy getProxy(HttpClientConnection conn) {
/* 249 */     if (!CPoolProxy.class.isInstance(conn)) {
/* 250 */       throw new IllegalStateException("Unexpected connection proxy class: " + conn.getClass());
/*     */     }
/* 252 */     return CPoolProxy.class.cast(conn);
/*     */   }
/*     */   
/*     */   public static CPoolEntry getPoolEntry(HttpClientConnection proxy) {
/* 256 */     CPoolEntry entry = getProxy(proxy).getPoolEntry();
/* 257 */     if (entry == null) {
/* 258 */       throw new ConnectionShutdownException();
/*     */     }
/* 260 */     return entry;
/*     */   }
/*     */   
/*     */   public static CPoolEntry detach(HttpClientConnection conn) {
/* 264 */     return getProxy(conn).detach();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\conn\CPoolProxy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */