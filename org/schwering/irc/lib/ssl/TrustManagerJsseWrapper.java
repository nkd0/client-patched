/*    */ package org.schwering.irc.lib.ssl;
/*    */ 
/*    */ import com.sun.net.ssl.X509TrustManager;
/*    */ import java.security.cert.X509Certificate;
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
/*    */ class TrustManagerJsseWrapper
/*    */   implements X509TrustManager
/*    */ {
/*    */   private SSLTrustManager trustManager;
/*    */   
/*    */   public static TrustManagerJsseWrapper[] wrap(SSLTrustManager[] tm) {
/* 36 */     TrustManagerJsseWrapper[] w = new TrustManagerJsseWrapper[tm.length];
/* 37 */     for (int i = 0; i < tm.length; i++) {
/* 38 */       w[i] = new TrustManagerJsseWrapper(tm[i]);
/*    */     }
/* 40 */     return w;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TrustManagerJsseWrapper(SSLTrustManager trustManager) {
/* 51 */     if (trustManager == null) {
/* 52 */       throw new IllegalArgumentException("trustManager == null");
/*    */     }
/* 54 */     this.trustManager = trustManager;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isClientTrusted(X509Certificate[] chain) {
/* 65 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isServerTrusted(X509Certificate[] chain) {
/* 76 */     return this.trustManager.isTrusted(chain);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public X509Certificate[] getAcceptedIssuers() {
/* 87 */     return this.trustManager.getAcceptedIssuers();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\ssl\TrustManagerJsseWrapper.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */