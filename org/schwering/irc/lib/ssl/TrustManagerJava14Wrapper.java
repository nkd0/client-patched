/*    */ package org.schwering.irc.lib.ssl;
/*    */ 
/*    */ import java.security.cert.CertificateException;
/*    */ import java.security.cert.X509Certificate;
/*    */ import javax.net.ssl.X509TrustManager;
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
/*    */ class TrustManagerJava14Wrapper
/*    */   implements X509TrustManager
/*    */ {
/*    */   private SSLTrustManager trustManager;
/*    */   
/*    */   public static TrustManagerJava14Wrapper[] wrap(SSLTrustManager[] tm) {
/* 37 */     TrustManagerJava14Wrapper[] w = new TrustManagerJava14Wrapper[tm.length];
/* 38 */     for (int i = 0; i < tm.length; i++) {
/* 39 */       w[i] = new TrustManagerJava14Wrapper(tm[i]);
/*    */     }
/* 41 */     return w;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TrustManagerJava14Wrapper(SSLTrustManager trustManager) {
/* 52 */     if (trustManager == null) {
/* 53 */       throw new IllegalArgumentException("trustManager == null");
/*    */     }
/* 55 */     this.trustManager = trustManager;
/*    */   }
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
/*    */   public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
/* 68 */     throw new CertificateException("This trust manager _is_ for clients. What other client should be trusted?");
/*    */   }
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
/*    */   public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
/* 82 */     if (!this.trustManager.isTrusted(chain)) {
/* 83 */       throw new CertificateException("The certificate chain is not trusted!");
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public X509Certificate[] getAcceptedIssuers() {
/* 96 */     return this.trustManager.getAcceptedIssuers();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\ssl\TrustManagerJava14Wrapper.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */