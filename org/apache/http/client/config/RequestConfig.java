/*     */ package org.apache.http.client.config;
/*     */ 
/*     */ import java.net.InetAddress;
/*     */ import java.util.Collection;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public class RequestConfig
/*     */   implements Cloneable
/*     */ {
/*  45 */   public static final RequestConfig DEFAULT = (new Builder()).build();
/*     */   
/*     */   private final boolean expectContinueEnabled;
/*     */   
/*     */   private final HttpHost proxy;
/*     */   
/*     */   private final InetAddress localAddress;
/*     */   
/*     */   private final boolean staleConnectionCheckEnabled;
/*     */   private final String cookieSpec;
/*     */   private final boolean redirectsEnabled;
/*     */   private final boolean relativeRedirectsAllowed;
/*     */   private final boolean circularRedirectsAllowed;
/*     */   private final int maxRedirects;
/*     */   private final boolean authenticationEnabled;
/*     */   private final Collection<String> targetPreferredAuthSchemes;
/*     */   private final Collection<String> proxyPreferredAuthSchemes;
/*     */   private final int connectionRequestTimeout;
/*     */   private final int connectTimeout;
/*     */   private final int socketTimeout;
/*     */   private final boolean contentCompressionEnabled;
/*     */   
/*     */   protected RequestConfig() {
/*  68 */     this(false, null, null, false, null, false, false, false, 0, false, null, null, 0, 0, 0, true);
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
/*     */   RequestConfig(boolean expectContinueEnabled, HttpHost proxy, InetAddress localAddress, boolean staleConnectionCheckEnabled, String cookieSpec, boolean redirectsEnabled, boolean relativeRedirectsAllowed, boolean circularRedirectsAllowed, int maxRedirects, boolean authenticationEnabled, Collection<String> targetPreferredAuthSchemes, Collection<String> proxyPreferredAuthSchemes, int connectionRequestTimeout, int connectTimeout, int socketTimeout, boolean contentCompressionEnabled) {
/*  89 */     this.expectContinueEnabled = expectContinueEnabled;
/*  90 */     this.proxy = proxy;
/*  91 */     this.localAddress = localAddress;
/*  92 */     this.staleConnectionCheckEnabled = staleConnectionCheckEnabled;
/*  93 */     this.cookieSpec = cookieSpec;
/*  94 */     this.redirectsEnabled = redirectsEnabled;
/*  95 */     this.relativeRedirectsAllowed = relativeRedirectsAllowed;
/*  96 */     this.circularRedirectsAllowed = circularRedirectsAllowed;
/*  97 */     this.maxRedirects = maxRedirects;
/*  98 */     this.authenticationEnabled = authenticationEnabled;
/*  99 */     this.targetPreferredAuthSchemes = targetPreferredAuthSchemes;
/* 100 */     this.proxyPreferredAuthSchemes = proxyPreferredAuthSchemes;
/* 101 */     this.connectionRequestTimeout = connectionRequestTimeout;
/* 102 */     this.connectTimeout = connectTimeout;
/* 103 */     this.socketTimeout = socketTimeout;
/* 104 */     this.contentCompressionEnabled = contentCompressionEnabled;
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
/*     */   public boolean isExpectContinueEnabled() {
/* 130 */     return this.expectContinueEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpHost getProxy() {
/* 140 */     return this.proxy;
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
/*     */   public InetAddress getLocalAddress() {
/* 155 */     return this.localAddress;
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
/*     */   @Deprecated
/*     */   public boolean isStaleConnectionCheckEnabled() {
/* 172 */     return this.staleConnectionCheckEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCookieSpec() {
/* 183 */     return this.cookieSpec;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRedirectsEnabled() {
/* 193 */     return this.redirectsEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRelativeRedirectsAllowed() {
/* 204 */     return this.relativeRedirectsAllowed;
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
/*     */   public boolean isCircularRedirectsAllowed() {
/* 216 */     return this.circularRedirectsAllowed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxRedirects() {
/* 227 */     return this.maxRedirects;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAuthenticationEnabled() {
/* 237 */     return this.authenticationEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getTargetPreferredAuthSchemes() {
/* 248 */     return this.targetPreferredAuthSchemes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getProxyPreferredAuthSchemes() {
/* 259 */     return this.proxyPreferredAuthSchemes;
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
/*     */   public int getConnectionRequestTimeout() {
/* 275 */     return this.connectionRequestTimeout;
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
/*     */   public int getConnectTimeout() {
/* 290 */     return this.connectTimeout;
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
/*     */   public int getSocketTimeout() {
/* 306 */     return this.socketTimeout;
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
/*     */   public boolean isDecompressionEnabled() {
/* 320 */     return this.contentCompressionEnabled;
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
/*     */   public boolean isContentCompressionEnabled() {
/* 332 */     return this.contentCompressionEnabled;
/*     */   }
/*     */ 
/*     */   
/*     */   protected RequestConfig clone() throws CloneNotSupportedException {
/* 337 */     return (RequestConfig)super.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 342 */     StringBuilder builder = new StringBuilder();
/* 343 */     builder.append("[");
/* 344 */     builder.append("expectContinueEnabled=").append(this.expectContinueEnabled);
/* 345 */     builder.append(", proxy=").append(this.proxy);
/* 346 */     builder.append(", localAddress=").append(this.localAddress);
/* 347 */     builder.append(", cookieSpec=").append(this.cookieSpec);
/* 348 */     builder.append(", redirectsEnabled=").append(this.redirectsEnabled);
/* 349 */     builder.append(", relativeRedirectsAllowed=").append(this.relativeRedirectsAllowed);
/* 350 */     builder.append(", maxRedirects=").append(this.maxRedirects);
/* 351 */     builder.append(", circularRedirectsAllowed=").append(this.circularRedirectsAllowed);
/* 352 */     builder.append(", authenticationEnabled=").append(this.authenticationEnabled);
/* 353 */     builder.append(", targetPreferredAuthSchemes=").append(this.targetPreferredAuthSchemes);
/* 354 */     builder.append(", proxyPreferredAuthSchemes=").append(this.proxyPreferredAuthSchemes);
/* 355 */     builder.append(", connectionRequestTimeout=").append(this.connectionRequestTimeout);
/* 356 */     builder.append(", connectTimeout=").append(this.connectTimeout);
/* 357 */     builder.append(", socketTimeout=").append(this.socketTimeout);
/* 358 */     builder.append(", contentCompressionEnabled=").append(this.contentCompressionEnabled);
/* 359 */     builder.append("]");
/* 360 */     return builder.toString();
/*     */   }
/*     */   
/*     */   public static Builder custom() {
/* 364 */     return new Builder();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Builder copy(RequestConfig config) {
/* 369 */     return (new Builder()).setExpectContinueEnabled(config.isExpectContinueEnabled()).setProxy(config.getProxy()).setLocalAddress(config.getLocalAddress()).setStaleConnectionCheckEnabled(config.isStaleConnectionCheckEnabled()).setCookieSpec(config.getCookieSpec()).setRedirectsEnabled(config.isRedirectsEnabled()).setRelativeRedirectsAllowed(config.isRelativeRedirectsAllowed()).setCircularRedirectsAllowed(config.isCircularRedirectsAllowed()).setMaxRedirects(config.getMaxRedirects()).setAuthenticationEnabled(config.isAuthenticationEnabled()).setTargetPreferredAuthSchemes(config.getTargetPreferredAuthSchemes()).setProxyPreferredAuthSchemes(config.getProxyPreferredAuthSchemes()).setConnectionRequestTimeout(config.getConnectionRequestTimeout()).setConnectTimeout(config.getConnectTimeout()).setSocketTimeout(config.getSocketTimeout()).setDecompressionEnabled(config.isDecompressionEnabled()).setContentCompressionEnabled(config.isContentCompressionEnabled());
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
/*     */   public static class Builder
/*     */   {
/*     */     private boolean staleConnectionCheckEnabled = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean redirectsEnabled = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 412 */     private int maxRedirects = 50;
/*     */     private boolean relativeRedirectsAllowed = true;
/*     */     private boolean authenticationEnabled = true;
/* 415 */     private int connectionRequestTimeout = -1;
/* 416 */     private int connectTimeout = -1;
/* 417 */     private int socketTimeout = -1; private boolean contentCompressionEnabled = true; private boolean expectContinueEnabled;
/*     */     private HttpHost proxy;
/*     */     private InetAddress localAddress;
/*     */     
/*     */     public Builder setExpectContinueEnabled(boolean expectContinueEnabled) {
/* 422 */       this.expectContinueEnabled = expectContinueEnabled;
/* 423 */       return this;
/*     */     }
/*     */     private String cookieSpec; private boolean circularRedirectsAllowed; private Collection<String> targetPreferredAuthSchemes; private Collection<String> proxyPreferredAuthSchemes;
/*     */     public Builder setProxy(HttpHost proxy) {
/* 427 */       this.proxy = proxy;
/* 428 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setLocalAddress(InetAddress localAddress) {
/* 432 */       this.localAddress = localAddress;
/* 433 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @Deprecated
/*     */     public Builder setStaleConnectionCheckEnabled(boolean staleConnectionCheckEnabled) {
/* 442 */       this.staleConnectionCheckEnabled = staleConnectionCheckEnabled;
/* 443 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setCookieSpec(String cookieSpec) {
/* 447 */       this.cookieSpec = cookieSpec;
/* 448 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setRedirectsEnabled(boolean redirectsEnabled) {
/* 452 */       this.redirectsEnabled = redirectsEnabled;
/* 453 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setRelativeRedirectsAllowed(boolean relativeRedirectsAllowed) {
/* 457 */       this.relativeRedirectsAllowed = relativeRedirectsAllowed;
/* 458 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setCircularRedirectsAllowed(boolean circularRedirectsAllowed) {
/* 462 */       this.circularRedirectsAllowed = circularRedirectsAllowed;
/* 463 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setMaxRedirects(int maxRedirects) {
/* 467 */       this.maxRedirects = maxRedirects;
/* 468 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setAuthenticationEnabled(boolean authenticationEnabled) {
/* 472 */       this.authenticationEnabled = authenticationEnabled;
/* 473 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setTargetPreferredAuthSchemes(Collection<String> targetPreferredAuthSchemes) {
/* 477 */       this.targetPreferredAuthSchemes = targetPreferredAuthSchemes;
/* 478 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setProxyPreferredAuthSchemes(Collection<String> proxyPreferredAuthSchemes) {
/* 482 */       this.proxyPreferredAuthSchemes = proxyPreferredAuthSchemes;
/* 483 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setConnectionRequestTimeout(int connectionRequestTimeout) {
/* 487 */       this.connectionRequestTimeout = connectionRequestTimeout;
/* 488 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setConnectTimeout(int connectTimeout) {
/* 492 */       this.connectTimeout = connectTimeout;
/* 493 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setSocketTimeout(int socketTimeout) {
/* 497 */       this.socketTimeout = socketTimeout;
/* 498 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @Deprecated
/*     */     public Builder setDecompressionEnabled(boolean decompressionEnabled) {
/* 507 */       this.contentCompressionEnabled = decompressionEnabled;
/* 508 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setContentCompressionEnabled(boolean contentCompressionEnabled) {
/* 512 */       this.contentCompressionEnabled = contentCompressionEnabled;
/* 513 */       return this;
/*     */     }
/*     */     
/*     */     public RequestConfig build() {
/* 517 */       return new RequestConfig(this.expectContinueEnabled, this.proxy, this.localAddress, this.staleConnectionCheckEnabled, this.cookieSpec, this.redirectsEnabled, this.relativeRedirectsAllowed, this.circularRedirectsAllowed, this.maxRedirects, this.authenticationEnabled, this.targetPreferredAuthSchemes, this.proxyPreferredAuthSchemes, this.connectionRequestTimeout, this.connectTimeout, this.socketTimeout, this.contentCompressionEnabled);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\client\config\RequestConfig.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */