/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.net.ProxySelector;
/*     */ import org.apache.http.ConnectionReuseStrategy;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.conn.ClientConnectionManager;
/*     */ import org.apache.http.conn.routing.HttpRoutePlanner;
/*     */ import org.apache.http.impl.DefaultConnectionReuseStrategy;
/*     */ import org.apache.http.impl.NoConnectionReuseStrategy;
/*     */ import org.apache.http.impl.conn.PoolingClientConnectionManager;
/*     */ import org.apache.http.impl.conn.ProxySelectorRoutePlanner;
/*     */ import org.apache.http.impl.conn.SchemeRegistryFactory;
/*     */ import org.apache.http.params.HttpParams;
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
/*     */ @Deprecated
/*     */ @Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
/*     */ public class SystemDefaultHttpClient
/*     */   extends DefaultHttpClient
/*     */ {
/*     */   public SystemDefaultHttpClient(HttpParams params) {
/* 113 */     super((ClientConnectionManager)null, params);
/*     */   }
/*     */   
/*     */   public SystemDefaultHttpClient() {
/* 117 */     super((ClientConnectionManager)null, (HttpParams)null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ClientConnectionManager createClientConnectionManager() {
/* 122 */     PoolingClientConnectionManager connmgr = new PoolingClientConnectionManager(SchemeRegistryFactory.createSystemDefault());
/*     */     
/* 124 */     String s = System.getProperty("http.keepAlive", "true");
/* 125 */     if ("true".equalsIgnoreCase(s)) {
/* 126 */       s = System.getProperty("http.maxConnections", "5");
/* 127 */       int max = Integer.parseInt(s);
/* 128 */       connmgr.setDefaultMaxPerRoute(max);
/* 129 */       connmgr.setMaxTotal(2 * max);
/*     */     } 
/* 131 */     return (ClientConnectionManager)connmgr;
/*     */   }
/*     */ 
/*     */   
/*     */   protected HttpRoutePlanner createHttpRoutePlanner() {
/* 136 */     return (HttpRoutePlanner)new ProxySelectorRoutePlanner(getConnectionManager().getSchemeRegistry(), ProxySelector.getDefault());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ConnectionReuseStrategy createConnectionReuseStrategy() {
/* 142 */     String s = System.getProperty("http.keepAlive", "true");
/* 143 */     if ("true".equalsIgnoreCase(s)) {
/* 144 */       return (ConnectionReuseStrategy)new DefaultConnectionReuseStrategy();
/*     */     }
/* 146 */     return (ConnectionReuseStrategy)new NoConnectionReuseStrategy();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\SystemDefaultHttpClient.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */