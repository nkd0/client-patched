/*      */ package org.apache.http.impl.client;
/*      */ 
/*      */ import java.io.Closeable;
/*      */ import java.io.IOException;
/*      */ import java.net.ProxySelector;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import javax.net.ssl.HostnameVerifier;
/*      */ import javax.net.ssl.SSLContext;
/*      */ import javax.net.ssl.SSLSocketFactory;
/*      */ import org.apache.http.ConnectionReuseStrategy;
/*      */ import org.apache.http.Header;
/*      */ import org.apache.http.HttpHost;
/*      */ import org.apache.http.HttpRequestInterceptor;
/*      */ import org.apache.http.HttpResponseInterceptor;
/*      */ import org.apache.http.auth.AuthSchemeProvider;
/*      */ import org.apache.http.client.AuthenticationStrategy;
/*      */ import org.apache.http.client.BackoffManager;
/*      */ import org.apache.http.client.ConnectionBackoffStrategy;
/*      */ import org.apache.http.client.CookieStore;
/*      */ import org.apache.http.client.CredentialsProvider;
/*      */ import org.apache.http.client.HttpRequestRetryHandler;
/*      */ import org.apache.http.client.RedirectStrategy;
/*      */ import org.apache.http.client.ServiceUnavailableRetryStrategy;
/*      */ import org.apache.http.client.UserTokenHandler;
/*      */ import org.apache.http.client.config.RequestConfig;
/*      */ import org.apache.http.client.entity.InputStreamFactory;
/*      */ import org.apache.http.client.protocol.RequestAcceptEncoding;
/*      */ import org.apache.http.client.protocol.RequestAddCookies;
/*      */ import org.apache.http.client.protocol.RequestAuthCache;
/*      */ import org.apache.http.client.protocol.RequestClientConnControl;
/*      */ import org.apache.http.client.protocol.RequestDefaultHeaders;
/*      */ import org.apache.http.client.protocol.RequestExpectContinue;
/*      */ import org.apache.http.client.protocol.ResponseContentEncoding;
/*      */ import org.apache.http.client.protocol.ResponseProcessCookies;
/*      */ import org.apache.http.config.ConnectionConfig;
/*      */ import org.apache.http.config.Lookup;
/*      */ import org.apache.http.config.Registry;
/*      */ import org.apache.http.config.RegistryBuilder;
/*      */ import org.apache.http.config.SocketConfig;
/*      */ import org.apache.http.conn.ConnectionKeepAliveStrategy;
/*      */ import org.apache.http.conn.DnsResolver;
/*      */ import org.apache.http.conn.HttpClientConnectionManager;
/*      */ import org.apache.http.conn.SchemePortResolver;
/*      */ import org.apache.http.conn.routing.HttpRoutePlanner;
/*      */ import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
/*      */ import org.apache.http.conn.socket.PlainConnectionSocketFactory;
/*      */ import org.apache.http.conn.ssl.DefaultHostnameVerifier;
/*      */ import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
/*      */ import org.apache.http.conn.ssl.X509HostnameVerifier;
/*      */ import org.apache.http.conn.util.PublicSuffixMatcher;
/*      */ import org.apache.http.conn.util.PublicSuffixMatcherLoader;
/*      */ import org.apache.http.cookie.CookieSpecProvider;
/*      */ import org.apache.http.impl.NoConnectionReuseStrategy;
/*      */ import org.apache.http.impl.auth.BasicSchemeFactory;
/*      */ import org.apache.http.impl.auth.DigestSchemeFactory;
/*      */ import org.apache.http.impl.auth.KerberosSchemeFactory;
/*      */ import org.apache.http.impl.auth.NTLMSchemeFactory;
/*      */ import org.apache.http.impl.auth.SPNegoSchemeFactory;
/*      */ import org.apache.http.impl.conn.DefaultProxyRoutePlanner;
/*      */ import org.apache.http.impl.conn.DefaultRoutePlanner;
/*      */ import org.apache.http.impl.conn.DefaultSchemePortResolver;
/*      */ import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
/*      */ import org.apache.http.impl.conn.SystemDefaultRoutePlanner;
/*      */ import org.apache.http.impl.execchain.BackoffStrategyExec;
/*      */ import org.apache.http.impl.execchain.ClientExecChain;
/*      */ import org.apache.http.impl.execchain.MainClientExec;
/*      */ import org.apache.http.impl.execchain.ProtocolExec;
/*      */ import org.apache.http.impl.execchain.RedirectExec;
/*      */ import org.apache.http.impl.execchain.RetryExec;
/*      */ import org.apache.http.impl.execchain.ServiceUnavailableRetryExec;
/*      */ import org.apache.http.protocol.HttpProcessor;
/*      */ import org.apache.http.protocol.HttpProcessorBuilder;
/*      */ import org.apache.http.protocol.HttpRequestExecutor;
/*      */ import org.apache.http.protocol.ImmutableHttpProcessor;
/*      */ import org.apache.http.protocol.RequestContent;
/*      */ import org.apache.http.protocol.RequestTargetHost;
/*      */ import org.apache.http.protocol.RequestUserAgent;
/*      */ import org.apache.http.ssl.SSLContexts;
/*      */ import org.apache.http.util.TextUtils;
/*      */ import org.apache.http.util.VersionInfo;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class HttpClientBuilder
/*      */ {
/*      */   private HttpRequestExecutor requestExec;
/*      */   private HostnameVerifier hostnameVerifier;
/*      */   private LayeredConnectionSocketFactory sslSocketFactory;
/*      */   private SSLContext sslContext;
/*      */   private HttpClientConnectionManager connManager;
/*      */   private boolean connManagerShared;
/*      */   private SchemePortResolver schemePortResolver;
/*      */   private ConnectionReuseStrategy reuseStrategy;
/*      */   private ConnectionKeepAliveStrategy keepAliveStrategy;
/*      */   private AuthenticationStrategy targetAuthStrategy;
/*      */   private AuthenticationStrategy proxyAuthStrategy;
/*      */   private UserTokenHandler userTokenHandler;
/*      */   private HttpProcessor httpprocessor;
/*      */   private DnsResolver dnsResolver;
/*      */   private LinkedList<HttpRequestInterceptor> requestFirst;
/*      */   private LinkedList<HttpRequestInterceptor> requestLast;
/*      */   private LinkedList<HttpResponseInterceptor> responseFirst;
/*      */   private LinkedList<HttpResponseInterceptor> responseLast;
/*      */   private HttpRequestRetryHandler retryHandler;
/*      */   private HttpRoutePlanner routePlanner;
/*      */   private RedirectStrategy redirectStrategy;
/*      */   private ConnectionBackoffStrategy connectionBackoffStrategy;
/*      */   private BackoffManager backoffManager;
/*      */   private ServiceUnavailableRetryStrategy serviceUnavailStrategy;
/*      */   private Lookup<AuthSchemeProvider> authSchemeRegistry;
/*      */   private Lookup<CookieSpecProvider> cookieSpecRegistry;
/*      */   private Map<String, InputStreamFactory> contentDecoderMap;
/*      */   private CookieStore cookieStore;
/*      */   private CredentialsProvider credentialsProvider;
/*      */   private String userAgent;
/*      */   private HttpHost proxy;
/*      */   private Collection<? extends Header> defaultHeaders;
/*      */   private SocketConfig defaultSocketConfig;
/*      */   private ConnectionConfig defaultConnectionConfig;
/*      */   private RequestConfig defaultRequestConfig;
/*      */   private boolean evictExpiredConnections;
/*      */   private boolean evictIdleConnections;
/*      */   private long maxIdleTime;
/*      */   private TimeUnit maxIdleTimeUnit;
/*      */   private boolean systemProperties;
/*      */   private boolean redirectHandlingDisabled;
/*      */   private boolean automaticRetriesDisabled;
/*      */   private boolean contentCompressionDisabled;
/*      */   private boolean cookieManagementDisabled;
/*      */   private boolean authCachingDisabled;
/*      */   private boolean connectionStateDisabled;
/*  207 */   private int maxConnTotal = 0;
/*  208 */   private int maxConnPerRoute = 0;
/*      */   
/*  210 */   private long connTimeToLive = -1L;
/*  211 */   private TimeUnit connTimeToLiveTimeUnit = TimeUnit.MILLISECONDS;
/*      */   
/*      */   private List<Closeable> closeables;
/*      */   
/*      */   private PublicSuffixMatcher publicSuffixMatcher;
/*      */   
/*      */   public static HttpClientBuilder create() {
/*  218 */     return new HttpClientBuilder();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setRequestExecutor(HttpRequestExecutor requestExec) {
/*  229 */     this.requestExec = requestExec;
/*  230 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public final HttpClientBuilder setHostnameVerifier(X509HostnameVerifier hostnameVerifier) {
/*  245 */     this.hostnameVerifier = (HostnameVerifier)hostnameVerifier;
/*  246 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setSSLHostnameVerifier(HostnameVerifier hostnameVerifier) {
/*  260 */     this.hostnameVerifier = hostnameVerifier;
/*  261 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setPublicSuffixMatcher(PublicSuffixMatcher publicSuffixMatcher) {
/*  274 */     this.publicSuffixMatcher = publicSuffixMatcher;
/*  275 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public final HttpClientBuilder setSslcontext(SSLContext sslcontext) {
/*  290 */     return setSSLContext(sslcontext);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setSSLContext(SSLContext sslContext) {
/*  302 */     this.sslContext = sslContext;
/*  303 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setSSLSocketFactory(LayeredConnectionSocketFactory sslSocketFactory) {
/*  315 */     this.sslSocketFactory = sslSocketFactory;
/*  316 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setMaxConnTotal(int maxConnTotal) {
/*  327 */     this.maxConnTotal = maxConnTotal;
/*  328 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setMaxConnPerRoute(int maxConnPerRoute) {
/*  339 */     this.maxConnPerRoute = maxConnPerRoute;
/*  340 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultSocketConfig(SocketConfig config) {
/*  351 */     this.defaultSocketConfig = config;
/*  352 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultConnectionConfig(ConnectionConfig config) {
/*  363 */     this.defaultConnectionConfig = config;
/*  364 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setConnectionTimeToLive(long connTimeToLive, TimeUnit connTimeToLiveTimeUnit) {
/*  377 */     this.connTimeToLive = connTimeToLive;
/*  378 */     this.connTimeToLiveTimeUnit = connTimeToLiveTimeUnit;
/*  379 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setConnectionManager(HttpClientConnectionManager connManager) {
/*  387 */     this.connManager = connManager;
/*  388 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setConnectionManagerShared(boolean shared) {
/*  407 */     this.connManagerShared = shared;
/*  408 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setConnectionReuseStrategy(ConnectionReuseStrategy reuseStrategy) {
/*  416 */     this.reuseStrategy = reuseStrategy;
/*  417 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setKeepAliveStrategy(ConnectionKeepAliveStrategy keepAliveStrategy) {
/*  425 */     this.keepAliveStrategy = keepAliveStrategy;
/*  426 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setTargetAuthenticationStrategy(AuthenticationStrategy targetAuthStrategy) {
/*  435 */     this.targetAuthStrategy = targetAuthStrategy;
/*  436 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setProxyAuthenticationStrategy(AuthenticationStrategy proxyAuthStrategy) {
/*  445 */     this.proxyAuthStrategy = proxyAuthStrategy;
/*  446 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setUserTokenHandler(UserTokenHandler userTokenHandler) {
/*  457 */     this.userTokenHandler = userTokenHandler;
/*  458 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableConnectionState() {
/*  465 */     this.connectionStateDisabled = true;
/*  466 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setSchemePortResolver(SchemePortResolver schemePortResolver) {
/*  474 */     this.schemePortResolver = schemePortResolver;
/*  475 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setUserAgent(String userAgent) {
/*  486 */     this.userAgent = userAgent;
/*  487 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultHeaders(Collection<? extends Header> defaultHeaders) {
/*  498 */     this.defaultHeaders = defaultHeaders;
/*  499 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder addInterceptorFirst(HttpResponseInterceptor itcp) {
/*  510 */     if (itcp == null) {
/*  511 */       return this;
/*      */     }
/*  513 */     if (this.responseFirst == null) {
/*  514 */       this.responseFirst = new LinkedList<HttpResponseInterceptor>();
/*      */     }
/*  516 */     this.responseFirst.addFirst(itcp);
/*  517 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder addInterceptorLast(HttpResponseInterceptor itcp) {
/*  528 */     if (itcp == null) {
/*  529 */       return this;
/*      */     }
/*  531 */     if (this.responseLast == null) {
/*  532 */       this.responseLast = new LinkedList<HttpResponseInterceptor>();
/*      */     }
/*  534 */     this.responseLast.addLast(itcp);
/*  535 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder addInterceptorFirst(HttpRequestInterceptor itcp) {
/*  545 */     if (itcp == null) {
/*  546 */       return this;
/*      */     }
/*  548 */     if (this.requestFirst == null) {
/*  549 */       this.requestFirst = new LinkedList<HttpRequestInterceptor>();
/*      */     }
/*  551 */     this.requestFirst.addFirst(itcp);
/*  552 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder addInterceptorLast(HttpRequestInterceptor itcp) {
/*  562 */     if (itcp == null) {
/*  563 */       return this;
/*      */     }
/*  565 */     if (this.requestLast == null) {
/*  566 */       this.requestLast = new LinkedList<HttpRequestInterceptor>();
/*      */     }
/*  568 */     this.requestLast.addLast(itcp);
/*  569 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableCookieManagement() {
/*  579 */     this.cookieManagementDisabled = true;
/*  580 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableContentCompression() {
/*  590 */     this.contentCompressionDisabled = true;
/*  591 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableAuthCaching() {
/*  601 */     this.authCachingDisabled = true;
/*  602 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setHttpProcessor(HttpProcessor httpprocessor) {
/*  609 */     this.httpprocessor = httpprocessor;
/*  610 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDnsResolver(DnsResolver dnsResolver) {
/*  619 */     this.dnsResolver = dnsResolver;
/*  620 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setRetryHandler(HttpRequestRetryHandler retryHandler) {
/*  630 */     this.retryHandler = retryHandler;
/*  631 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableAutomaticRetries() {
/*  638 */     this.automaticRetriesDisabled = true;
/*  639 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setProxy(HttpHost proxy) {
/*  649 */     this.proxy = proxy;
/*  650 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setRoutePlanner(HttpRoutePlanner routePlanner) {
/*  657 */     this.routePlanner = routePlanner;
/*  658 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setRedirectStrategy(RedirectStrategy redirectStrategy) {
/*  669 */     this.redirectStrategy = redirectStrategy;
/*  670 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder disableRedirectHandling() {
/*  677 */     this.redirectHandlingDisabled = true;
/*  678 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setConnectionBackoffStrategy(ConnectionBackoffStrategy connectionBackoffStrategy) {
/*  686 */     this.connectionBackoffStrategy = connectionBackoffStrategy;
/*  687 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setBackoffManager(BackoffManager backoffManager) {
/*  694 */     this.backoffManager = backoffManager;
/*  695 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setServiceUnavailableRetryStrategy(ServiceUnavailableRetryStrategy serviceUnavailStrategy) {
/*  703 */     this.serviceUnavailStrategy = serviceUnavailStrategy;
/*  704 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultCookieStore(CookieStore cookieStore) {
/*  712 */     this.cookieStore = cookieStore;
/*  713 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultCredentialsProvider(CredentialsProvider credentialsProvider) {
/*  723 */     this.credentialsProvider = credentialsProvider;
/*  724 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultAuthSchemeRegistry(Lookup<AuthSchemeProvider> authSchemeRegistry) {
/*  734 */     this.authSchemeRegistry = authSchemeRegistry;
/*  735 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultCookieSpecRegistry(Lookup<CookieSpecProvider> cookieSpecRegistry) {
/*  748 */     this.cookieSpecRegistry = cookieSpecRegistry;
/*  749 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setContentDecoderRegistry(Map<String, InputStreamFactory> contentDecoderMap) {
/*  759 */     this.contentDecoderMap = contentDecoderMap;
/*  760 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder setDefaultRequestConfig(RequestConfig config) {
/*  769 */     this.defaultRequestConfig = config;
/*  770 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder useSystemProperties() {
/*  778 */     this.systemProperties = true;
/*  779 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder evictExpiredConnections() {
/*  801 */     this.evictExpiredConnections = true;
/*  802 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public final HttpClientBuilder evictIdleConnections(Long maxIdleTime, TimeUnit maxIdleTimeUnit) {
/*  832 */     return evictIdleConnections(maxIdleTime.longValue(), maxIdleTimeUnit);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final HttpClientBuilder evictIdleConnections(long maxIdleTime, TimeUnit maxIdleTimeUnit) {
/*  859 */     this.evictIdleConnections = true;
/*  860 */     this.maxIdleTime = maxIdleTime;
/*  861 */     this.maxIdleTimeUnit = maxIdleTimeUnit;
/*  862 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ClientExecChain createMainExec(HttpRequestExecutor requestExec, HttpClientConnectionManager connManager, ConnectionReuseStrategy reuseStrategy, ConnectionKeepAliveStrategy keepAliveStrategy, HttpProcessor proxyHttpProcessor, AuthenticationStrategy targetAuthStrategy, AuthenticationStrategy proxyAuthStrategy, UserTokenHandler userTokenHandler) {
/*  886 */     return (ClientExecChain)new MainClientExec(requestExec, connManager, reuseStrategy, keepAliveStrategy, proxyHttpProcessor, targetAuthStrategy, proxyAuthStrategy, userTokenHandler);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ClientExecChain decorateMainExec(ClientExecChain mainExec) {
/*  901 */     return mainExec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected ClientExecChain decorateProtocolExec(ClientExecChain protocolExec) {
/*  908 */     return protocolExec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void addCloseable(Closeable closeable) {
/*  915 */     if (closeable == null) {
/*      */       return;
/*      */     }
/*  918 */     if (this.closeables == null) {
/*  919 */       this.closeables = new ArrayList<Closeable>();
/*      */     }
/*  921 */     this.closeables.add(closeable);
/*      */   }
/*      */   
/*      */   private static String[] split(String s) {
/*  925 */     if (TextUtils.isBlank(s)) {
/*  926 */       return null;
/*      */     }
/*  928 */     return s.split(" *, *"); } public CloseableHttpClient build() { PoolingHttpClientConnectionManager poolingHttpClientConnectionManager; DefaultClientConnectionReuseStrategy defaultClientConnectionReuseStrategy; RetryExec retryExec;
/*      */     ServiceUnavailableRetryExec serviceUnavailableRetryExec;
/*      */     RedirectExec redirectExec;
/*      */     BackoffStrategyExec backoffStrategyExec;
/*      */     DefaultRoutePlanner defaultRoutePlanner;
/*      */     Registry registry;
/*  934 */     PublicSuffixMatcher publicSuffixMatcherCopy = this.publicSuffixMatcher;
/*  935 */     if (publicSuffixMatcherCopy == null) {
/*  936 */       publicSuffixMatcherCopy = PublicSuffixMatcherLoader.getDefault();
/*      */     }
/*      */     
/*  939 */     HttpRequestExecutor requestExecCopy = this.requestExec;
/*  940 */     if (requestExecCopy == null) {
/*  941 */       requestExecCopy = new HttpRequestExecutor();
/*      */     }
/*  943 */     HttpClientConnectionManager connManagerCopy = this.connManager;
/*  944 */     if (connManagerCopy == null) {
/*  945 */       SSLConnectionSocketFactory sSLConnectionSocketFactory; LayeredConnectionSocketFactory sslSocketFactoryCopy = this.sslSocketFactory;
/*  946 */       if (sslSocketFactoryCopy == null) {
/*  947 */         DefaultHostnameVerifier defaultHostnameVerifier; String[] supportedProtocols = this.systemProperties ? split(System.getProperty("https.protocols")) : null;
/*      */         
/*  949 */         String[] supportedCipherSuites = this.systemProperties ? split(System.getProperty("https.cipherSuites")) : null;
/*      */         
/*  951 */         HostnameVerifier hostnameVerifierCopy = this.hostnameVerifier;
/*  952 */         if (hostnameVerifierCopy == null) {
/*  953 */           defaultHostnameVerifier = new DefaultHostnameVerifier(publicSuffixMatcherCopy);
/*      */         }
/*  955 */         if (this.sslContext != null) {
/*  956 */           sSLConnectionSocketFactory = new SSLConnectionSocketFactory(this.sslContext, supportedProtocols, supportedCipherSuites, (HostnameVerifier)defaultHostnameVerifier);
/*      */         
/*      */         }
/*  959 */         else if (this.systemProperties) {
/*  960 */           sSLConnectionSocketFactory = new SSLConnectionSocketFactory((SSLSocketFactory)SSLSocketFactory.getDefault(), supportedProtocols, supportedCipherSuites, (HostnameVerifier)defaultHostnameVerifier);
/*      */         }
/*      */         else {
/*      */           
/*  964 */           sSLConnectionSocketFactory = new SSLConnectionSocketFactory(SSLContexts.createDefault(), (HostnameVerifier)defaultHostnameVerifier);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  971 */       PoolingHttpClientConnectionManager poolingmgr = new PoolingHttpClientConnectionManager(RegistryBuilder.create().register("http", PlainConnectionSocketFactory.getSocketFactory()).register("https", sSLConnectionSocketFactory).build(), null, null, this.dnsResolver, this.connTimeToLive, (this.connTimeToLiveTimeUnit != null) ? this.connTimeToLiveTimeUnit : TimeUnit.MILLISECONDS);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  981 */       if (this.defaultSocketConfig != null) {
/*  982 */         poolingmgr.setDefaultSocketConfig(this.defaultSocketConfig);
/*      */       }
/*  984 */       if (this.defaultConnectionConfig != null) {
/*  985 */         poolingmgr.setDefaultConnectionConfig(this.defaultConnectionConfig);
/*      */       }
/*  987 */       if (this.systemProperties) {
/*  988 */         String s = System.getProperty("http.keepAlive", "true");
/*  989 */         if ("true".equalsIgnoreCase(s)) {
/*  990 */           s = System.getProperty("http.maxConnections", "5");
/*  991 */           int max = Integer.parseInt(s);
/*  992 */           poolingmgr.setDefaultMaxPerRoute(max);
/*  993 */           poolingmgr.setMaxTotal(2 * max);
/*      */         } 
/*      */       } 
/*  996 */       if (this.maxConnTotal > 0) {
/*  997 */         poolingmgr.setMaxTotal(this.maxConnTotal);
/*      */       }
/*  999 */       if (this.maxConnPerRoute > 0) {
/* 1000 */         poolingmgr.setDefaultMaxPerRoute(this.maxConnPerRoute);
/*      */       }
/* 1002 */       poolingHttpClientConnectionManager = poolingmgr;
/*      */     } 
/* 1004 */     ConnectionReuseStrategy reuseStrategyCopy = this.reuseStrategy;
/* 1005 */     if (reuseStrategyCopy == null) {
/* 1006 */       if (this.systemProperties) {
/* 1007 */         String s = System.getProperty("http.keepAlive", "true");
/* 1008 */         if ("true".equalsIgnoreCase(s)) {
/* 1009 */           defaultClientConnectionReuseStrategy = DefaultClientConnectionReuseStrategy.INSTANCE;
/*      */         } else {
/* 1011 */           NoConnectionReuseStrategy noConnectionReuseStrategy = NoConnectionReuseStrategy.INSTANCE;
/*      */         } 
/*      */       } else {
/* 1014 */         defaultClientConnectionReuseStrategy = DefaultClientConnectionReuseStrategy.INSTANCE;
/*      */       } 
/*      */     }
/* 1017 */     ConnectionKeepAliveStrategy keepAliveStrategyCopy = this.keepAliveStrategy;
/* 1018 */     if (keepAliveStrategyCopy == null) {
/* 1019 */       keepAliveStrategyCopy = DefaultConnectionKeepAliveStrategy.INSTANCE;
/*      */     }
/* 1021 */     AuthenticationStrategy targetAuthStrategyCopy = this.targetAuthStrategy;
/* 1022 */     if (targetAuthStrategyCopy == null) {
/* 1023 */       targetAuthStrategyCopy = TargetAuthenticationStrategy.INSTANCE;
/*      */     }
/* 1025 */     AuthenticationStrategy proxyAuthStrategyCopy = this.proxyAuthStrategy;
/* 1026 */     if (proxyAuthStrategyCopy == null) {
/* 1027 */       proxyAuthStrategyCopy = ProxyAuthenticationStrategy.INSTANCE;
/*      */     }
/* 1029 */     UserTokenHandler userTokenHandlerCopy = this.userTokenHandler;
/* 1030 */     if (userTokenHandlerCopy == null) {
/* 1031 */       if (!this.connectionStateDisabled) {
/* 1032 */         userTokenHandlerCopy = DefaultUserTokenHandler.INSTANCE;
/*      */       } else {
/* 1034 */         userTokenHandlerCopy = NoopUserTokenHandler.INSTANCE;
/*      */       } 
/*      */     }
/*      */     
/* 1038 */     String userAgentCopy = this.userAgent;
/* 1039 */     if (userAgentCopy == null) {
/* 1040 */       if (this.systemProperties) {
/* 1041 */         userAgentCopy = System.getProperty("http.agent");
/*      */       }
/* 1043 */       if (userAgentCopy == null) {
/* 1044 */         userAgentCopy = VersionInfo.getUserAgent("Apache-HttpClient", "org.apache.http.client", getClass());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1049 */     ClientExecChain execChain = createMainExec(requestExecCopy, (HttpClientConnectionManager)poolingHttpClientConnectionManager, (ConnectionReuseStrategy)defaultClientConnectionReuseStrategy, keepAliveStrategyCopy, (HttpProcessor)new ImmutableHttpProcessor(new HttpRequestInterceptor[] { (HttpRequestInterceptor)new RequestTargetHost(), (HttpRequestInterceptor)new RequestUserAgent(userAgentCopy) }, ), targetAuthStrategyCopy, proxyAuthStrategyCopy, userTokenHandlerCopy);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1059 */     execChain = decorateMainExec(execChain);
/*      */     
/* 1061 */     HttpProcessor httpprocessorCopy = this.httpprocessor;
/* 1062 */     if (httpprocessorCopy == null) {
/*      */       
/* 1064 */       HttpProcessorBuilder b = HttpProcessorBuilder.create();
/* 1065 */       if (this.requestFirst != null) {
/* 1066 */         for (HttpRequestInterceptor i : this.requestFirst) {
/* 1067 */           b.addFirst(i);
/*      */         }
/*      */       }
/* 1070 */       if (this.responseFirst != null) {
/* 1071 */         for (HttpResponseInterceptor i : this.responseFirst) {
/* 1072 */           b.addFirst(i);
/*      */         }
/*      */       }
/* 1075 */       b.addAll(new HttpRequestInterceptor[] { (HttpRequestInterceptor)new RequestDefaultHeaders(this.defaultHeaders), (HttpRequestInterceptor)new RequestContent(), (HttpRequestInterceptor)new RequestTargetHost(), (HttpRequestInterceptor)new RequestClientConnControl(), (HttpRequestInterceptor)new RequestUserAgent(userAgentCopy), (HttpRequestInterceptor)new RequestExpectContinue() });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1082 */       if (!this.cookieManagementDisabled) {
/* 1083 */         b.add((HttpRequestInterceptor)new RequestAddCookies());
/*      */       }
/* 1085 */       if (!this.contentCompressionDisabled) {
/* 1086 */         if (this.contentDecoderMap != null) {
/* 1087 */           List<String> encodings = new ArrayList<String>(this.contentDecoderMap.keySet());
/* 1088 */           Collections.sort(encodings);
/* 1089 */           b.add((HttpRequestInterceptor)new RequestAcceptEncoding(encodings));
/*      */         } else {
/* 1091 */           b.add((HttpRequestInterceptor)new RequestAcceptEncoding());
/*      */         } 
/*      */       }
/* 1094 */       if (!this.authCachingDisabled) {
/* 1095 */         b.add((HttpRequestInterceptor)new RequestAuthCache());
/*      */       }
/* 1097 */       if (!this.cookieManagementDisabled) {
/* 1098 */         b.add((HttpResponseInterceptor)new ResponseProcessCookies());
/*      */       }
/* 1100 */       if (!this.contentCompressionDisabled) {
/* 1101 */         if (this.contentDecoderMap != null) {
/* 1102 */           RegistryBuilder<InputStreamFactory> b2 = RegistryBuilder.create();
/* 1103 */           for (Map.Entry<String, InputStreamFactory> entry : this.contentDecoderMap.entrySet()) {
/* 1104 */             b2.register(entry.getKey(), entry.getValue());
/*      */           }
/* 1106 */           b.add((HttpResponseInterceptor)new ResponseContentEncoding((Lookup)b2.build()));
/*      */         } else {
/* 1108 */           b.add((HttpResponseInterceptor)new ResponseContentEncoding());
/*      */         } 
/*      */       }
/* 1111 */       if (this.requestLast != null) {
/* 1112 */         for (HttpRequestInterceptor i : this.requestLast) {
/* 1113 */           b.addLast(i);
/*      */         }
/*      */       }
/* 1116 */       if (this.responseLast != null) {
/* 1117 */         for (HttpResponseInterceptor i : this.responseLast) {
/* 1118 */           b.addLast(i);
/*      */         }
/*      */       }
/* 1121 */       httpprocessorCopy = b.build();
/*      */     } 
/* 1123 */     ProtocolExec protocolExec = new ProtocolExec(execChain, httpprocessorCopy);
/*      */     
/* 1125 */     ClientExecChain clientExecChain1 = decorateProtocolExec((ClientExecChain)protocolExec);
/*      */ 
/*      */     
/* 1128 */     if (!this.automaticRetriesDisabled) {
/* 1129 */       HttpRequestRetryHandler retryHandlerCopy = this.retryHandler;
/* 1130 */       if (retryHandlerCopy == null) {
/* 1131 */         retryHandlerCopy = DefaultHttpRequestRetryHandler.INSTANCE;
/*      */       }
/* 1133 */       retryExec = new RetryExec(clientExecChain1, retryHandlerCopy);
/*      */     } 
/*      */     
/* 1136 */     HttpRoutePlanner routePlannerCopy = this.routePlanner;
/* 1137 */     if (routePlannerCopy == null) {
/* 1138 */       DefaultSchemePortResolver defaultSchemePortResolver; SchemePortResolver schemePortResolverCopy = this.schemePortResolver;
/* 1139 */       if (schemePortResolverCopy == null) {
/* 1140 */         defaultSchemePortResolver = DefaultSchemePortResolver.INSTANCE;
/*      */       }
/* 1142 */       if (this.proxy != null) {
/* 1143 */         DefaultProxyRoutePlanner defaultProxyRoutePlanner = new DefaultProxyRoutePlanner(this.proxy, (SchemePortResolver)defaultSchemePortResolver);
/* 1144 */       } else if (this.systemProperties) {
/* 1145 */         SystemDefaultRoutePlanner systemDefaultRoutePlanner = new SystemDefaultRoutePlanner((SchemePortResolver)defaultSchemePortResolver, ProxySelector.getDefault());
/*      */       } else {
/*      */         
/* 1148 */         defaultRoutePlanner = new DefaultRoutePlanner((SchemePortResolver)defaultSchemePortResolver);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1153 */     ServiceUnavailableRetryStrategy serviceUnavailStrategyCopy = this.serviceUnavailStrategy;
/* 1154 */     if (serviceUnavailStrategyCopy != null) {
/* 1155 */       serviceUnavailableRetryExec = new ServiceUnavailableRetryExec((ClientExecChain)retryExec, serviceUnavailStrategyCopy);
/*      */     }
/*      */ 
/*      */     
/* 1159 */     if (!this.redirectHandlingDisabled) {
/* 1160 */       RedirectStrategy redirectStrategyCopy = this.redirectStrategy;
/* 1161 */       if (redirectStrategyCopy == null) {
/* 1162 */         redirectStrategyCopy = DefaultRedirectStrategy.INSTANCE;
/*      */       }
/* 1164 */       redirectExec = new RedirectExec((ClientExecChain)serviceUnavailableRetryExec, (HttpRoutePlanner)defaultRoutePlanner, redirectStrategyCopy);
/*      */     } 
/*      */ 
/*      */     
/* 1168 */     if (this.backoffManager != null && this.connectionBackoffStrategy != null) {
/* 1169 */       backoffStrategyExec = new BackoffStrategyExec((ClientExecChain)redirectExec, this.connectionBackoffStrategy, this.backoffManager);
/*      */     }
/*      */     
/* 1172 */     Lookup<AuthSchemeProvider> authSchemeRegistryCopy = this.authSchemeRegistry;
/* 1173 */     if (authSchemeRegistryCopy == null) {
/* 1174 */       registry = RegistryBuilder.create().register("Basic", new BasicSchemeFactory()).register("Digest", new DigestSchemeFactory()).register("NTLM", new NTLMSchemeFactory()).register("Negotiate", new SPNegoSchemeFactory()).register("Kerberos", new KerberosSchemeFactory()).build();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1182 */     Lookup<CookieSpecProvider> cookieSpecRegistryCopy = this.cookieSpecRegistry;
/* 1183 */     if (cookieSpecRegistryCopy == null) {
/* 1184 */       cookieSpecRegistryCopy = CookieSpecRegistries.createDefault(publicSuffixMatcherCopy);
/*      */     }
/*      */     
/* 1187 */     CookieStore defaultCookieStore = this.cookieStore;
/* 1188 */     if (defaultCookieStore == null) {
/* 1189 */       defaultCookieStore = new BasicCookieStore();
/*      */     }
/*      */     
/* 1192 */     CredentialsProvider defaultCredentialsProvider = this.credentialsProvider;
/* 1193 */     if (defaultCredentialsProvider == null) {
/* 1194 */       if (this.systemProperties) {
/* 1195 */         defaultCredentialsProvider = new SystemDefaultCredentialsProvider();
/*      */       } else {
/* 1197 */         defaultCredentialsProvider = new BasicCredentialsProvider();
/*      */       } 
/*      */     }
/*      */     
/* 1201 */     List<Closeable> closeablesCopy = (this.closeables != null) ? new ArrayList<Closeable>(this.closeables) : null;
/* 1202 */     if (!this.connManagerShared) {
/* 1203 */       if (closeablesCopy == null) {
/* 1204 */         closeablesCopy = new ArrayList<Closeable>(1);
/*      */       }
/* 1206 */       final PoolingHttpClientConnectionManager cm = poolingHttpClientConnectionManager;
/*      */       
/* 1208 */       if (this.evictExpiredConnections || this.evictIdleConnections) {
/* 1209 */         final IdleConnectionEvictor connectionEvictor = new IdleConnectionEvictor((HttpClientConnectionManager)poolingHttpClientConnectionManager1, (this.maxIdleTime > 0L) ? this.maxIdleTime : 10L, (this.maxIdleTimeUnit != null) ? this.maxIdleTimeUnit : TimeUnit.SECONDS);
/*      */         
/* 1211 */         closeablesCopy.add(new Closeable()
/*      */             {
/*      */               public void close() throws IOException
/*      */               {
/* 1215 */                 connectionEvictor.shutdown();
/*      */               }
/*      */             });
/*      */         
/* 1219 */         connectionEvictor.start();
/*      */       } 
/* 1221 */       closeablesCopy.add(new Closeable()
/*      */           {
/*      */             public void close() throws IOException
/*      */             {
/* 1225 */               cm.shutdown();
/*      */             }
/*      */           });
/*      */     } 
/*      */ 
/*      */     
/* 1231 */     return new InternalHttpClient((ClientExecChain)backoffStrategyExec, (HttpClientConnectionManager)poolingHttpClientConnectionManager, (HttpRoutePlanner)defaultRoutePlanner, cookieSpecRegistryCopy, (Lookup<AuthSchemeProvider>)registry, defaultCookieStore, defaultCredentialsProvider, (this.defaultRequestConfig != null) ? this.defaultRequestConfig : RequestConfig.DEFAULT, closeablesCopy); }
/*      */ 
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\HttpClientBuilder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */