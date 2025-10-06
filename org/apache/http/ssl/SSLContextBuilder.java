/*     */ package org.apache.http.ssl;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.Socket;
/*     */ import java.net.URL;
/*     */ import java.security.KeyManagementException;
/*     */ import java.security.KeyStore;
/*     */ import java.security.KeyStoreException;
/*     */ import java.security.NoSuchAlgorithmException;
/*     */ import java.security.Principal;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.SecureRandom;
/*     */ import java.security.UnrecoverableKeyException;
/*     */ import java.security.cert.CertificateException;
/*     */ import java.security.cert.X509Certificate;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import javax.net.ssl.KeyManager;
/*     */ import javax.net.ssl.KeyManagerFactory;
/*     */ import javax.net.ssl.SSLContext;
/*     */ import javax.net.ssl.SSLEngine;
/*     */ import javax.net.ssl.TrustManager;
/*     */ import javax.net.ssl.TrustManagerFactory;
/*     */ import javax.net.ssl.X509ExtendedKeyManager;
/*     */ import javax.net.ssl.X509TrustManager;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SSLContextBuilder
/*     */ {
/*     */   static final String TLS = "TLS";
/*     */   private String protocol;
/*     */   private final Set<KeyManager> keymanagers;
/*     */   private final Set<TrustManager> trustmanagers;
/*     */   private SecureRandom secureRandom;
/*     */   
/*     */   public static SSLContextBuilder create() {
/*  85 */     return new SSLContextBuilder();
/*     */   }
/*     */ 
/*     */   
/*     */   public SSLContextBuilder() {
/*  90 */     this.keymanagers = new LinkedHashSet<KeyManager>();
/*  91 */     this.trustmanagers = new LinkedHashSet<TrustManager>();
/*     */   }
/*     */   
/*     */   public SSLContextBuilder useProtocol(String protocol) {
/*  95 */     this.protocol = protocol;
/*  96 */     return this;
/*     */   }
/*     */   
/*     */   public SSLContextBuilder setSecureRandom(SecureRandom secureRandom) {
/* 100 */     this.secureRandom = secureRandom;
/* 101 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(KeyStore truststore, TrustStrategy trustStrategy) throws NoSuchAlgorithmException, KeyStoreException {
/* 107 */     TrustManagerFactory tmfactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
/*     */     
/* 109 */     tmfactory.init(truststore);
/* 110 */     TrustManager[] tms = tmfactory.getTrustManagers();
/* 111 */     if (tms != null) {
/* 112 */       if (trustStrategy != null) {
/* 113 */         for (int i = 0; i < tms.length; i++) {
/* 114 */           TrustManager tm = tms[i];
/* 115 */           if (tm instanceof X509TrustManager) {
/* 116 */             tms[i] = new TrustManagerDelegate((X509TrustManager)tm, trustStrategy);
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 121 */       for (TrustManager tm : tms) {
/* 122 */         this.trustmanagers.add(tm);
/*     */       }
/*     */     } 
/* 125 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(TrustStrategy trustStrategy) throws NoSuchAlgorithmException, KeyStoreException {
/* 130 */     return loadTrustMaterial((KeyStore)null, trustStrategy);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(File file, char[] storePassword, TrustStrategy trustStrategy) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
/* 137 */     Args.notNull(file, "Truststore file");
/* 138 */     KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
/* 139 */     FileInputStream instream = new FileInputStream(file);
/*     */     try {
/* 141 */       trustStore.load(instream, storePassword);
/*     */     } finally {
/* 143 */       instream.close();
/*     */     } 
/* 145 */     return loadTrustMaterial(trustStore, trustStrategy);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(File file, char[] storePassword) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
/* 151 */     return loadTrustMaterial(file, storePassword, (TrustStrategy)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(File file) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
/* 156 */     return loadTrustMaterial(file, (char[])null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(URL url, char[] storePassword, TrustStrategy trustStrategy) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
/* 163 */     Args.notNull(url, "Truststore URL");
/* 164 */     KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
/* 165 */     InputStream instream = url.openStream();
/*     */     try {
/* 167 */       trustStore.load(instream, storePassword);
/*     */     } finally {
/* 169 */       instream.close();
/*     */     } 
/* 171 */     return loadTrustMaterial(trustStore, trustStrategy);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadTrustMaterial(URL url, char[] storePassword) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
/* 177 */     return loadTrustMaterial(url, storePassword, (TrustStrategy)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(KeyStore keystore, char[] keyPassword, PrivateKeyStrategy aliasStrategy) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
/* 185 */     KeyManagerFactory kmfactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
/*     */     
/* 187 */     kmfactory.init(keystore, keyPassword);
/* 188 */     KeyManager[] kms = kmfactory.getKeyManagers();
/* 189 */     if (kms != null) {
/* 190 */       if (aliasStrategy != null) {
/* 191 */         for (int i = 0; i < kms.length; i++) {
/* 192 */           KeyManager km = kms[i];
/* 193 */           if (km instanceof X509ExtendedKeyManager) {
/* 194 */             kms[i] = new KeyManagerDelegate((X509ExtendedKeyManager)km, aliasStrategy);
/*     */           }
/*     */         } 
/*     */       }
/* 198 */       for (KeyManager km : kms) {
/* 199 */         this.keymanagers.add(km);
/*     */       }
/*     */     } 
/* 202 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(KeyStore keystore, char[] keyPassword) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
/* 208 */     return loadKeyMaterial(keystore, keyPassword, (PrivateKeyStrategy)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(File file, char[] storePassword, char[] keyPassword, PrivateKeyStrategy aliasStrategy) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
/* 216 */     Args.notNull(file, "Keystore file");
/* 217 */     KeyStore identityStore = KeyStore.getInstance(KeyStore.getDefaultType());
/* 218 */     FileInputStream instream = new FileInputStream(file);
/*     */     try {
/* 220 */       identityStore.load(instream, storePassword);
/*     */     } finally {
/* 222 */       instream.close();
/*     */     } 
/* 224 */     return loadKeyMaterial(identityStore, keyPassword, aliasStrategy);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(File file, char[] storePassword, char[] keyPassword) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
/* 231 */     return loadKeyMaterial(file, storePassword, keyPassword, (PrivateKeyStrategy)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(URL url, char[] storePassword, char[] keyPassword, PrivateKeyStrategy aliasStrategy) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
/* 239 */     Args.notNull(url, "Keystore URL");
/* 240 */     KeyStore identityStore = KeyStore.getInstance(KeyStore.getDefaultType());
/* 241 */     InputStream instream = url.openStream();
/*     */     try {
/* 243 */       identityStore.load(instream, storePassword);
/*     */     } finally {
/* 245 */       instream.close();
/*     */     } 
/* 247 */     return loadKeyMaterial(identityStore, keyPassword, aliasStrategy);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContextBuilder loadKeyMaterial(URL url, char[] storePassword, char[] keyPassword) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
/* 254 */     return loadKeyMaterial(url, storePassword, keyPassword, (PrivateKeyStrategy)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initSSLContext(SSLContext sslcontext, Collection<KeyManager> keyManagers, Collection<TrustManager> trustManagers, SecureRandom secureRandom) throws KeyManagementException {
/* 262 */     sslcontext.init(!keyManagers.isEmpty() ? keyManagers.<KeyManager>toArray(new KeyManager[keyManagers.size()]) : null, !trustManagers.isEmpty() ? trustManagers.<TrustManager>toArray(new TrustManager[trustManagers.size()]) : null, secureRandom);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLContext build() throws NoSuchAlgorithmException, KeyManagementException {
/* 269 */     SSLContext sslcontext = SSLContext.getInstance((this.protocol != null) ? this.protocol : "TLS");
/*     */     
/* 271 */     initSSLContext(sslcontext, this.keymanagers, this.trustmanagers, this.secureRandom);
/* 272 */     return sslcontext;
/*     */   }
/*     */   
/*     */   static class TrustManagerDelegate
/*     */     implements X509TrustManager
/*     */   {
/*     */     private final X509TrustManager trustManager;
/*     */     private final TrustStrategy trustStrategy;
/*     */     
/*     */     TrustManagerDelegate(X509TrustManager trustManager, TrustStrategy trustStrategy) {
/* 282 */       this.trustManager = trustManager;
/* 283 */       this.trustStrategy = trustStrategy;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
/* 289 */       this.trustManager.checkClientTrusted(chain, authType);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
/* 295 */       if (!this.trustStrategy.isTrusted(chain, authType)) {
/* 296 */         this.trustManager.checkServerTrusted(chain, authType);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public X509Certificate[] getAcceptedIssuers() {
/* 302 */       return this.trustManager.getAcceptedIssuers();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class KeyManagerDelegate
/*     */     extends X509ExtendedKeyManager
/*     */   {
/*     */     private final X509ExtendedKeyManager keyManager;
/*     */     private final PrivateKeyStrategy aliasStrategy;
/*     */     
/*     */     KeyManagerDelegate(X509ExtendedKeyManager keyManager, PrivateKeyStrategy aliasStrategy) {
/* 314 */       this.keyManager = keyManager;
/* 315 */       this.aliasStrategy = aliasStrategy;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String[] getClientAliases(String keyType, Principal[] issuers) {
/* 321 */       return this.keyManager.getClientAliases(keyType, issuers);
/*     */     }
/*     */ 
/*     */     
/*     */     public Map<String, PrivateKeyDetails> getClientAliasMap(String[] keyTypes, Principal[] issuers) {
/* 326 */       Map<String, PrivateKeyDetails> validAliases = new HashMap<String, PrivateKeyDetails>();
/* 327 */       for (String keyType : keyTypes) {
/* 328 */         String[] aliases = this.keyManager.getClientAliases(keyType, issuers);
/* 329 */         if (aliases != null) {
/* 330 */           for (String alias : aliases) {
/* 331 */             validAliases.put(alias, new PrivateKeyDetails(keyType, this.keyManager.getCertificateChain(alias)));
/*     */           }
/*     */         }
/*     */       } 
/*     */       
/* 336 */       return validAliases;
/*     */     }
/*     */ 
/*     */     
/*     */     public Map<String, PrivateKeyDetails> getServerAliasMap(String keyType, Principal[] issuers) {
/* 341 */       Map<String, PrivateKeyDetails> validAliases = new HashMap<String, PrivateKeyDetails>();
/* 342 */       String[] aliases = this.keyManager.getServerAliases(keyType, issuers);
/* 343 */       if (aliases != null) {
/* 344 */         for (String alias : aliases) {
/* 345 */           validAliases.put(alias, new PrivateKeyDetails(keyType, this.keyManager.getCertificateChain(alias)));
/*     */         }
/*     */       }
/*     */       
/* 349 */       return validAliases;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String chooseClientAlias(String[] keyTypes, Principal[] issuers, Socket socket) {
/* 355 */       Map<String, PrivateKeyDetails> validAliases = getClientAliasMap(keyTypes, issuers);
/* 356 */       return this.aliasStrategy.chooseAlias(validAliases, socket);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String[] getServerAliases(String keyType, Principal[] issuers) {
/* 362 */       return this.keyManager.getServerAliases(keyType, issuers);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
/* 368 */       Map<String, PrivateKeyDetails> validAliases = getServerAliasMap(keyType, issuers);
/* 369 */       return this.aliasStrategy.chooseAlias(validAliases, socket);
/*     */     }
/*     */ 
/*     */     
/*     */     public X509Certificate[] getCertificateChain(String alias) {
/* 374 */       return this.keyManager.getCertificateChain(alias);
/*     */     }
/*     */ 
/*     */     
/*     */     public PrivateKey getPrivateKey(String alias) {
/* 379 */       return this.keyManager.getPrivateKey(alias);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String chooseEngineClientAlias(String[] keyTypes, Principal[] issuers, SSLEngine sslEngine) {
/* 385 */       Map<String, PrivateKeyDetails> validAliases = getClientAliasMap(keyTypes, issuers);
/* 386 */       return this.aliasStrategy.chooseAlias(validAliases, null);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String chooseEngineServerAlias(String keyType, Principal[] issuers, SSLEngine sslEngine) {
/* 392 */       Map<String, PrivateKeyDetails> validAliases = getServerAliasMap(keyType, issuers);
/* 393 */       return this.aliasStrategy.chooseAlias(validAliases, null);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\ssl\SSLContextBuilder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */