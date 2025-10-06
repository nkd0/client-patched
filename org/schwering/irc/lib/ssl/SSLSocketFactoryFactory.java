/*     */ package org.schwering.irc.lib.ssl;
/*     */ 
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.lang.reflect.Method;
/*     */ import javax.net.ssl.SSLException;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SSLSocketFactoryFactory
/*     */ {
/*     */   public static SSLSocketFactory createSSLSocketFactory(SSLTrustManager[] tm) throws SSLException, SSLNotSupportedException {
/*  56 */     boolean sslNotSupported = false;
/*  57 */     Exception exception = null;
/*     */     
/*     */     try {
/*  60 */       return createJava14SSLSocketFactory(tm);
/*  61 */     } catch (ClassNotFoundException classNotFoundException) {
/*     */     
/*  63 */     } catch (NoSuchMethodException noSuchMethodException) {
/*     */     
/*  65 */     } catch (InvocationTargetException invocationTargetException) {
/*     */     
/*  67 */     } catch (IllegalAccessException illegalAccessException) {
/*     */     
/*  69 */     } catch (Exception exception1) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  74 */       return createJsseSSLSocketFactory(tm);
/*  75 */     } catch (ClassNotFoundException cnfe) {
/*  76 */       exception = cnfe;
/*  77 */       sslNotSupported = true;
/*  78 */     } catch (NoSuchMethodException nsme) {
/*  79 */       exception = nsme;
/*  80 */       sslNotSupported = true;
/*  81 */     } catch (InstantiationException ie) {
/*  82 */       exception = ie;
/*  83 */       sslNotSupported = true;
/*  84 */     } catch (InvocationTargetException ite) {
/*  85 */       exception = ite;
/*  86 */       sslNotSupported = true;
/*  87 */     } catch (IllegalAccessException eae) {
/*  88 */       exception = eae;
/*  89 */       sslNotSupported = true;
/*  90 */     } catch (Exception exc) {
/*  91 */       exception = exc;
/*     */     } 
/*     */     
/*  94 */     StringWriter sw = new StringWriter();
/*  95 */     PrintWriter pw = new PrintWriter(sw);
/*  96 */     exception.printStackTrace(pw);
/*  97 */     pw.close();
/*     */     
/*  99 */     if (sslNotSupported) {
/* 100 */       throw new SSLNotSupportedException("Neither JSSE nor J2SE >= 1.4 installed:\n---\n" + 
/*     */           
/* 102 */           sw.toString() + "---");
/*     */     }
/* 104 */     throw new SSLException("Exception while creating the SSLSocketFactory with JSSE:\n---\n" + 
/*     */         
/* 106 */         sw.toString() + "---");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static SSLSocketFactory createJava14SSLSocketFactory(SSLTrustManager[] tm) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
/* 137 */     if (class$0 == null) try {  } catch (ClassNotFoundException classNotFoundException) { throw new NoClassDefFoundError(null.getMessage()); }   Class stringClass = class$0 = Class.forName("java.lang.String");
/* 138 */     Class contextClass = Class.forName("javax.net.ssl.SSLContext");
/* 139 */     Class keyManagerClass = Class.forName("javax.net.ssl.KeyManager");
/* 140 */     Class keyManagerArrayClass = Array.newInstance(keyManagerClass, 0).getClass();
/* 141 */     Class trustManagerClass = Class.forName("javax.net.ssl.TrustManager");
/* 142 */     Class trustManagerArrayClass = Array.newInstance(trustManagerClass, 0).getClass();
/* 143 */     if (class$1 == null) try {  } catch (ClassNotFoundException classNotFoundException) { throw new NoClassDefFoundError(null.getMessage()); }   Class secureRandomClass = class$1 = Class.forName("java.security.SecureRandom");
/*     */     
/* 145 */     Method getInstanceMethod = contextClass.getMethod("getInstance", new Class[] { stringClass });
/* 146 */     Method initMethod = contextClass.getMethod("init", new Class[] { keyManagerArrayClass, trustManagerArrayClass, secureRandomClass });
/* 147 */     Method getSocketFactoryMethod = contextClass.getMethod("getSocketFactory", null);
/*     */     
/* 149 */     Class.forName("javax.net.ssl.X509TrustManager");
/* 150 */     TrustManagerJava14Wrapper[] tmWrappers = TrustManagerJava14Wrapper.wrap(tm);
/*     */     
/* 152 */     String protocol = SSLIRCConnection.protocol;
/* 153 */     Object context = getInstanceMethod.invoke(null, new Object[] { protocol });
/* 154 */     initMethod.invoke(context, new Object[] { null, tmWrappers });
/* 155 */     Object socketFactory = getSocketFactoryMethod.invoke(context, null);
/*     */     
/* 157 */     return (SSLSocketFactory)socketFactory;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static SSLSocketFactory createJsseSSLSocketFactory(SSLTrustManager[] tm) throws ClassNotFoundException, NoSuchMethodException, InstantiationException, InvocationTargetException, IllegalAccessException {
/* 189 */     Class securityClass = Class.forName("java.security.Security");
/* 190 */     Class providerClass = Class.forName("java.security.Provider");
/* 191 */     Class sslProviderClass = Class.forName("com.sun.net.ssl.internal.ssl.Provider");
/*     */     
/* 193 */     Method addProvider = securityClass.getMethod("addProvider", new Class[] { providerClass });
/*     */     
/* 195 */     Object provider = sslProviderClass.newInstance();
/* 196 */     addProvider.invoke(null, new Object[] { provider });
/*     */ 
/*     */     
/* 199 */     if (class$0 == null) try {  } catch (ClassNotFoundException classNotFoundException) { throw new NoClassDefFoundError(null.getMessage()); }   Class stringClass = class$0 = Class.forName("java.lang.String");
/* 200 */     Class contextClass = Class.forName("com.sun.net.ssl.SSLContext");
/* 201 */     Class keyManagerClass = Class.forName("com.sun.net.ssl.KeyManager");
/* 202 */     Class keyManagerArrayClass = Array.newInstance(keyManagerClass, 0).getClass();
/* 203 */     Class trustManagerClass = Class.forName("com.sun.net.ssl.TrustManager");
/* 204 */     Class trustManagerArrayClass = Array.newInstance(trustManagerClass, 0).getClass();
/* 205 */     if (class$1 == null) try {  } catch (ClassNotFoundException classNotFoundException) { throw new NoClassDefFoundError(null.getMessage()); }   Class secureRandomClass = class$1 = Class.forName("java.security.SecureRandom");
/*     */     
/* 207 */     Method getInstanceMethod = contextClass.getMethod("getInstance", new Class[] { stringClass });
/* 208 */     Method initMethod = contextClass.getMethod("init", new Class[] { keyManagerArrayClass, trustManagerArrayClass, secureRandomClass });
/* 209 */     Method getSocketFactoryMethod = contextClass.getMethod("getSocketFactory", null);
/*     */     
/* 211 */     Class.forName("com.sun.net.ssl.X509TrustManager");
/* 212 */     TrustManagerJsseWrapper[] tmWrappers = TrustManagerJsseWrapper.wrap(tm);
/*     */     
/* 214 */     String protocol = SSLIRCConnection.protocol;
/* 215 */     Object context = getInstanceMethod.invoke(null, new Object[] { protocol });
/* 216 */     initMethod.invoke(context, new Object[] { null, tmWrappers });
/* 217 */     Object socketFactory = getSocketFactoryMethod.invoke(context, null);
/*     */     
/* 219 */     return (SSLSocketFactory)socketFactory;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\ssl\SSLSocketFactoryFactory.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */