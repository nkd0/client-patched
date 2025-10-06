/*     */ package org.apache.http.conn.ssl;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.Socket;
/*     */ import java.security.cert.Certificate;
/*     */ import java.security.cert.X509Certificate;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import javax.net.SocketFactory;
/*     */ import javax.net.ssl.HostnameVerifier;
/*     */ import javax.net.ssl.SSLContext;
/*     */ import javax.net.ssl.SSLHandshakeException;
/*     */ import javax.net.ssl.SSLPeerUnverifiedException;
/*     */ import javax.net.ssl.SSLSession;
/*     */ import javax.net.ssl.SSLSocket;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ import javax.security.auth.x500.X500Principal;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
/*     */ import org.apache.http.conn.util.PublicSuffixMatcherLoader;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.ssl.SSLContexts;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.TextUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class SSLConnectionSocketFactory
/*     */   implements LayeredConnectionSocketFactory
/*     */ {
/*     */   public static final String TLS = "TLS";
/*     */   public static final String SSL = "SSL";
/*     */   public static final String SSLV2 = "SSLv2";
/*     */   @Deprecated
/* 146 */   public static final X509HostnameVerifier ALLOW_ALL_HOSTNAME_VERIFIER = AllowAllHostnameVerifier.INSTANCE;
/*     */ 
/*     */   
/*     */   @Deprecated
/* 150 */   public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = BrowserCompatHostnameVerifier.INSTANCE;
/*     */ 
/*     */   
/*     */   @Deprecated
/* 154 */   public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = StrictHostnameVerifier.INSTANCE;
/*     */ 
/*     */   
/* 157 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final SSLSocketFactory socketfactory;
/*     */   private final HostnameVerifier hostnameVerifier;
/*     */   
/*     */   public static HostnameVerifier getDefaultHostnameVerifier() {
/* 163 */     return new DefaultHostnameVerifier(PublicSuffixMatcherLoader.getDefault());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final String[] supportedProtocols;
/*     */   
/*     */   private final String[] supportedCipherSuites;
/*     */ 
/*     */   
/*     */   public static SSLConnectionSocketFactory getSocketFactory() throws SSLInitializationException {
/* 174 */     return new SSLConnectionSocketFactory(SSLContexts.createDefault(), getDefaultHostnameVerifier());
/*     */   }
/*     */   
/*     */   private static String[] split(String s) {
/* 178 */     if (TextUtils.isBlank(s)) {
/* 179 */       return null;
/*     */     }
/* 181 */     return s.split(" *, *");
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
/*     */   public static SSLConnectionSocketFactory getSystemSocketFactory() throws SSLInitializationException {
/* 193 */     return new SSLConnectionSocketFactory((SSLSocketFactory)SSLSocketFactory.getDefault(), split(System.getProperty("https.protocols")), split(System.getProperty("https.cipherSuites")), getDefaultHostnameVerifier());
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
/*     */   public SSLConnectionSocketFactory(SSLContext sslContext) {
/* 206 */     this(sslContext, getDefaultHostnameVerifier());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public SSLConnectionSocketFactory(SSLContext sslContext, X509HostnameVerifier hostnameVerifier) {
/* 216 */     this(((SSLContext)Args.notNull(sslContext, "SSL context")).getSocketFactory(), (String[])null, (String[])null, hostnameVerifier);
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
/*     */   @Deprecated
/*     */   public SSLConnectionSocketFactory(SSLContext sslContext, String[] supportedProtocols, String[] supportedCipherSuites, X509HostnameVerifier hostnameVerifier) {
/* 230 */     this(((SSLContext)Args.notNull(sslContext, "SSL context")).getSocketFactory(), supportedProtocols, supportedCipherSuites, hostnameVerifier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public SSLConnectionSocketFactory(SSLSocketFactory socketfactory, X509HostnameVerifier hostnameVerifier) {
/* 242 */     this(socketfactory, (String[])null, (String[])null, hostnameVerifier);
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
/*     */   @Deprecated
/*     */   public SSLConnectionSocketFactory(SSLSocketFactory socketfactory, String[] supportedProtocols, String[] supportedCipherSuites, X509HostnameVerifier hostnameVerifier) {
/* 255 */     this(socketfactory, supportedProtocols, supportedCipherSuites, hostnameVerifier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLConnectionSocketFactory(SSLContext sslContext, HostnameVerifier hostnameVerifier) {
/* 263 */     this(((SSLContext)Args.notNull(sslContext, "SSL context")).getSocketFactory(), (String[])null, (String[])null, hostnameVerifier);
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
/*     */   public SSLConnectionSocketFactory(SSLContext sslContext, String[] supportedProtocols, String[] supportedCipherSuites, HostnameVerifier hostnameVerifier) {
/* 275 */     this(((SSLContext)Args.notNull(sslContext, "SSL context")).getSocketFactory(), supportedProtocols, supportedCipherSuites, hostnameVerifier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLConnectionSocketFactory(SSLSocketFactory socketfactory, HostnameVerifier hostnameVerifier) {
/* 285 */     this(socketfactory, (String[])null, (String[])null, hostnameVerifier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLConnectionSocketFactory(SSLSocketFactory socketfactory, String[] supportedProtocols, String[] supportedCipherSuites, HostnameVerifier hostnameVerifier) {
/* 296 */     this.socketfactory = (SSLSocketFactory)Args.notNull(socketfactory, "SSL socket factory");
/* 297 */     this.supportedProtocols = supportedProtocols;
/* 298 */     this.supportedCipherSuites = supportedCipherSuites;
/* 299 */     this.hostnameVerifier = (hostnameVerifier != null) ? hostnameVerifier : getDefaultHostnameVerifier();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepareSocket(SSLSocket socket) throws IOException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket createSocket(HttpContext context) throws IOException {
/* 315 */     return SocketFactory.getDefault().createSocket();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket connectSocket(int connectTimeout, Socket socket, HttpHost host, InetSocketAddress remoteAddress, InetSocketAddress localAddress, HttpContext context) throws IOException {
/* 326 */     Args.notNull(host, "HTTP host");
/* 327 */     Args.notNull(remoteAddress, "Remote address");
/* 328 */     Socket sock = (socket != null) ? socket : createSocket(context);
/* 329 */     if (localAddress != null) {
/* 330 */       sock.bind(localAddress);
/*     */     }
/*     */     try {
/* 333 */       if (connectTimeout > 0 && sock.getSoTimeout() == 0) {
/* 334 */         sock.setSoTimeout(connectTimeout);
/*     */       }
/* 336 */       if (this.log.isDebugEnabled()) {
/* 337 */         this.log.debug("Connecting socket to " + remoteAddress + " with timeout " + connectTimeout);
/*     */       }
/* 339 */       sock.connect(remoteAddress, connectTimeout);
/* 340 */     } catch (IOException ex) {
/*     */       try {
/* 342 */         sock.close();
/* 343 */       } catch (IOException ignore) {}
/*     */       
/* 345 */       throw ex;
/*     */     } 
/*     */     
/* 348 */     if (sock instanceof SSLSocket) {
/* 349 */       SSLSocket sslsock = (SSLSocket)sock;
/* 350 */       this.log.debug("Starting handshake");
/* 351 */       sslsock.startHandshake();
/* 352 */       verifyHostname(sslsock, host.getHostName());
/* 353 */       return sock;
/*     */     } 
/* 355 */     return createLayeredSocket(sock, host.getHostName(), remoteAddress.getPort(), context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket createLayeredSocket(Socket socket, String target, int port, HttpContext context) throws IOException {
/* 365 */     SSLSocket sslsock = (SSLSocket)this.socketfactory.createSocket(socket, target, port, true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 370 */     if (this.supportedProtocols != null) {
/* 371 */       sslsock.setEnabledProtocols(this.supportedProtocols);
/*     */     } else {
/*     */       
/* 374 */       String[] allProtocols = sslsock.getEnabledProtocols();
/* 375 */       List<String> enabledProtocols = new ArrayList<String>(allProtocols.length);
/* 376 */       for (String protocol : allProtocols) {
/* 377 */         if (!protocol.startsWith("SSL")) {
/* 378 */           enabledProtocols.add(protocol);
/*     */         }
/*     */       } 
/* 381 */       if (!enabledProtocols.isEmpty()) {
/* 382 */         sslsock.setEnabledProtocols(enabledProtocols.<String>toArray(new String[enabledProtocols.size()]));
/*     */       }
/*     */     } 
/* 385 */     if (this.supportedCipherSuites != null) {
/* 386 */       sslsock.setEnabledCipherSuites(this.supportedCipherSuites);
/*     */     }
/*     */     
/* 389 */     if (this.log.isDebugEnabled()) {
/* 390 */       this.log.debug("Enabled protocols: " + Arrays.<String>asList(sslsock.getEnabledProtocols()));
/* 391 */       this.log.debug("Enabled cipher suites:" + Arrays.<String>asList(sslsock.getEnabledCipherSuites()));
/*     */     } 
/*     */     
/* 394 */     prepareSocket(sslsock);
/* 395 */     this.log.debug("Starting handshake");
/* 396 */     sslsock.startHandshake();
/* 397 */     verifyHostname(sslsock, target);
/* 398 */     return sslsock;
/*     */   }
/*     */   
/*     */   private void verifyHostname(SSLSocket sslsock, String hostname) throws IOException {
/*     */     try {
/* 403 */       SSLSession session = sslsock.getSession();
/* 404 */       if (session == null) {
/*     */ 
/*     */ 
/*     */         
/* 408 */         InputStream in = sslsock.getInputStream();
/* 409 */         in.available();
/*     */ 
/*     */         
/* 412 */         session = sslsock.getSession();
/* 413 */         if (session == null) {
/*     */ 
/*     */           
/* 416 */           sslsock.startHandshake();
/* 417 */           session = sslsock.getSession();
/*     */         } 
/*     */       } 
/* 420 */       if (session == null) {
/* 421 */         throw new SSLHandshakeException("SSL session not available");
/*     */       }
/*     */       
/* 424 */       if (this.log.isDebugEnabled()) {
/* 425 */         this.log.debug("Secure session established");
/* 426 */         this.log.debug(" negotiated protocol: " + session.getProtocol());
/* 427 */         this.log.debug(" negotiated cipher suite: " + session.getCipherSuite());
/*     */ 
/*     */         
/*     */         try {
/* 431 */           Certificate[] certs = session.getPeerCertificates();
/* 432 */           X509Certificate x509 = (X509Certificate)certs[0];
/* 433 */           X500Principal peer = x509.getSubjectX500Principal();
/*     */           
/* 435 */           this.log.debug(" peer principal: " + peer.toString());
/* 436 */           Collection<List<?>> altNames1 = x509.getSubjectAlternativeNames();
/* 437 */           if (altNames1 != null) {
/* 438 */             List<String> altNames = new ArrayList<String>();
/* 439 */             for (List<?> aC : altNames1) {
/* 440 */               if (!aC.isEmpty()) {
/* 441 */                 altNames.add((String)aC.get(1));
/*     */               }
/*     */             } 
/* 444 */             this.log.debug(" peer alternative names: " + altNames);
/*     */           } 
/*     */           
/* 447 */           X500Principal issuer = x509.getIssuerX500Principal();
/* 448 */           this.log.debug(" issuer principal: " + issuer.toString());
/* 449 */           Collection<List<?>> altNames2 = x509.getIssuerAlternativeNames();
/* 450 */           if (altNames2 != null) {
/* 451 */             List<String> altNames = new ArrayList<String>();
/* 452 */             for (List<?> aC : altNames2) {
/* 453 */               if (!aC.isEmpty()) {
/* 454 */                 altNames.add((String)aC.get(1));
/*     */               }
/*     */             } 
/* 457 */             this.log.debug(" issuer alternative names: " + altNames);
/*     */           } 
/* 459 */         } catch (Exception ignore) {}
/*     */       } 
/*     */ 
/*     */       
/* 463 */       if (!this.hostnameVerifier.verify(hostname, session)) {
/* 464 */         Certificate[] certs = session.getPeerCertificates();
/* 465 */         X509Certificate x509 = (X509Certificate)certs[0];
/* 466 */         List<SubjectName> subjectAlts = DefaultHostnameVerifier.getSubjectAltNames(x509);
/* 467 */         throw new SSLPeerUnverifiedException("Certificate for <" + hostname + "> doesn't match any " + "of the subject alternative names: " + subjectAlts);
/*     */       }
/*     */     
/*     */     }
/* 471 */     catch (IOException iox) {
/*     */       
/* 473 */       try { sslsock.close(); } catch (Exception x) {}
/* 474 */       throw iox;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\conn\ssl\SSLConnectionSocketFactory.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */