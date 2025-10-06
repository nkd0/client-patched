/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.net.Authenticator;
/*     */ import java.net.PasswordAuthentication;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.auth.AuthScope;
/*     */ import org.apache.http.auth.Credentials;
/*     */ import org.apache.http.auth.NTCredentials;
/*     */ import org.apache.http.auth.UsernamePasswordCredentials;
/*     */ import org.apache.http.client.CredentialsProvider;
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
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class SystemDefaultCredentialsProvider
/*     */   implements CredentialsProvider
/*     */ {
/*  58 */   private static final Map<String, String> SCHEME_MAP = new ConcurrentHashMap<String, String>(); static {
/*  59 */     SCHEME_MAP.put("Basic".toUpperCase(Locale.ROOT), "Basic");
/*  60 */     SCHEME_MAP.put("Digest".toUpperCase(Locale.ROOT), "Digest");
/*  61 */     SCHEME_MAP.put("NTLM".toUpperCase(Locale.ROOT), "NTLM");
/*  62 */     SCHEME_MAP.put("Negotiate".toUpperCase(Locale.ROOT), "SPNEGO");
/*  63 */     SCHEME_MAP.put("Kerberos".toUpperCase(Locale.ROOT), "Kerberos");
/*     */   }
/*     */   private final BasicCredentialsProvider internal;
/*     */   private static String translateScheme(String key) {
/*  67 */     if (key == null) {
/*  68 */       return null;
/*     */     }
/*  70 */     String s = SCHEME_MAP.get(key);
/*  71 */     return (s != null) ? s : key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SystemDefaultCredentialsProvider() {
/*  81 */     this.internal = new BasicCredentialsProvider();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCredentials(AuthScope authscope, Credentials credentials) {
/*  86 */     this.internal.setCredentials(authscope, credentials);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static PasswordAuthentication getSystemCreds(AuthScope authscope, Authenticator.RequestorType requestorType) {
/*  92 */     String hostname = authscope.getHost();
/*  93 */     int port = authscope.getPort();
/*  94 */     HttpHost origin = authscope.getOrigin();
/*  95 */     String protocol = (origin != null) ? origin.getSchemeName() : ((port == 443) ? "https" : "http");
/*     */     
/*  97 */     return Authenticator.requestPasswordAuthentication(hostname, null, port, protocol, null, translateScheme(authscope.getScheme()), null, requestorType);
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
/*     */   public Credentials getCredentials(AuthScope authscope) {
/* 110 */     Args.notNull(authscope, "Auth scope");
/* 111 */     Credentials localcreds = this.internal.getCredentials(authscope);
/* 112 */     if (localcreds != null) {
/* 113 */       return localcreds;
/*     */     }
/* 115 */     String host = authscope.getHost();
/* 116 */     if (host != null) {
/* 117 */       PasswordAuthentication systemcreds = getSystemCreds(authscope, Authenticator.RequestorType.SERVER);
/* 118 */       if (systemcreds == null) {
/* 119 */         systemcreds = getSystemCreds(authscope, Authenticator.RequestorType.PROXY);
/*     */       }
/* 121 */       if (systemcreds == null) {
/* 122 */         String proxyHost = System.getProperty("http.proxyHost");
/* 123 */         if (proxyHost != null) {
/* 124 */           String proxyPort = System.getProperty("http.proxyPort");
/* 125 */           if (proxyPort != null) {
/*     */             try {
/* 127 */               AuthScope systemScope = new AuthScope(proxyHost, Integer.parseInt(proxyPort));
/* 128 */               if (authscope.match(systemScope) >= 0) {
/* 129 */                 String proxyUser = System.getProperty("http.proxyUser");
/* 130 */                 if (proxyUser != null) {
/* 131 */                   String proxyPassword = System.getProperty("http.proxyPassword");
/* 132 */                   systemcreds = new PasswordAuthentication(proxyUser, (proxyPassword != null) ? proxyPassword.toCharArray() : new char[0]);
/*     */                 } 
/*     */               } 
/* 135 */             } catch (NumberFormatException ex) {}
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 140 */       if (systemcreds != null) {
/* 141 */         String domain = System.getProperty("http.auth.ntlm.domain");
/* 142 */         if (domain != null) {
/* 143 */           return (Credentials)new NTCredentials(systemcreds.getUserName(), new String(systemcreds.getPassword()), null, domain);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 148 */         if ("NTLM".equalsIgnoreCase(authscope.getScheme()))
/*     */         {
/* 150 */           return (Credentials)new NTCredentials(systemcreds.getUserName(), new String(systemcreds.getPassword()), null, null);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 155 */         return (Credentials)new UsernamePasswordCredentials(systemcreds.getUserName(), new String(systemcreds.getPassword()));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 162 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 167 */     this.internal.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\SystemDefaultCredentialsProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */