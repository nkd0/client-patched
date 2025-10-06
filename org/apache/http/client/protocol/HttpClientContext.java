/*     */ package org.apache.http.client.protocol;
/*     */ 
/*     */ import java.net.URI;
/*     */ import java.util.List;
/*     */ import org.apache.http.auth.AuthSchemeProvider;
/*     */ import org.apache.http.auth.AuthState;
/*     */ import org.apache.http.client.AuthCache;
/*     */ import org.apache.http.client.CookieStore;
/*     */ import org.apache.http.client.CredentialsProvider;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.config.Lookup;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.conn.routing.RouteInfo;
/*     */ import org.apache.http.cookie.CookieOrigin;
/*     */ import org.apache.http.cookie.CookieSpec;
/*     */ import org.apache.http.cookie.CookieSpecProvider;
/*     */ import org.apache.http.protocol.BasicHttpContext;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.protocol.HttpCoreContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HttpClientContext
/*     */   extends HttpCoreContext
/*     */ {
/*     */   public static final String HTTP_ROUTE = "http.route";
/*     */   public static final String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
/*     */   public static final String COOKIESPEC_REGISTRY = "http.cookiespec-registry";
/*     */   public static final String COOKIE_SPEC = "http.cookie-spec";
/*     */   public static final String COOKIE_ORIGIN = "http.cookie-origin";
/*     */   public static final String COOKIE_STORE = "http.cookie-store";
/*     */   public static final String CREDS_PROVIDER = "http.auth.credentials-provider";
/*     */   public static final String AUTH_CACHE = "http.auth.auth-cache";
/*     */   public static final String TARGET_AUTH_STATE = "http.auth.target-scope";
/*     */   public static final String PROXY_AUTH_STATE = "http.auth.proxy-scope";
/*     */   public static final String USER_TOKEN = "http.user-token";
/*     */   public static final String AUTHSCHEME_REGISTRY = "http.authscheme-registry";
/*     */   public static final String REQUEST_CONFIG = "http.request-config";
/*     */   
/*     */   public static HttpClientContext adapt(HttpContext context) {
/* 137 */     if (context instanceof HttpClientContext) {
/* 138 */       return (HttpClientContext)context;
/*     */     }
/* 140 */     return new HttpClientContext(context);
/*     */   }
/*     */ 
/*     */   
/*     */   public static HttpClientContext create() {
/* 145 */     return new HttpClientContext((HttpContext)new BasicHttpContext());
/*     */   }
/*     */   
/*     */   public HttpClientContext(HttpContext context) {
/* 149 */     super(context);
/*     */   }
/*     */ 
/*     */   
/*     */   public HttpClientContext() {}
/*     */ 
/*     */   
/*     */   public RouteInfo getHttpRoute() {
/* 157 */     return (RouteInfo)getAttribute("http.route", HttpRoute.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<URI> getRedirectLocations() {
/* 162 */     return (List<URI>)getAttribute("http.protocol.redirect-locations", List.class);
/*     */   }
/*     */   
/*     */   public CookieStore getCookieStore() {
/* 166 */     return (CookieStore)getAttribute("http.cookie-store", CookieStore.class);
/*     */   }
/*     */   
/*     */   public void setCookieStore(CookieStore cookieStore) {
/* 170 */     setAttribute("http.cookie-store", cookieStore);
/*     */   }
/*     */   
/*     */   public CookieSpec getCookieSpec() {
/* 174 */     return (CookieSpec)getAttribute("http.cookie-spec", CookieSpec.class);
/*     */   }
/*     */   
/*     */   public CookieOrigin getCookieOrigin() {
/* 178 */     return (CookieOrigin)getAttribute("http.cookie-origin", CookieOrigin.class);
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> Lookup<T> getLookup(String name, Class<T> clazz) {
/* 183 */     return (Lookup<T>)getAttribute(name, Lookup.class);
/*     */   }
/*     */   
/*     */   public Lookup<CookieSpecProvider> getCookieSpecRegistry() {
/* 187 */     return getLookup("http.cookiespec-registry", CookieSpecProvider.class);
/*     */   }
/*     */   
/*     */   public void setCookieSpecRegistry(Lookup<CookieSpecProvider> lookup) {
/* 191 */     setAttribute("http.cookiespec-registry", lookup);
/*     */   }
/*     */   
/*     */   public Lookup<AuthSchemeProvider> getAuthSchemeRegistry() {
/* 195 */     return getLookup("http.authscheme-registry", AuthSchemeProvider.class);
/*     */   }
/*     */   
/*     */   public void setAuthSchemeRegistry(Lookup<AuthSchemeProvider> lookup) {
/* 199 */     setAttribute("http.authscheme-registry", lookup);
/*     */   }
/*     */   
/*     */   public CredentialsProvider getCredentialsProvider() {
/* 203 */     return (CredentialsProvider)getAttribute("http.auth.credentials-provider", CredentialsProvider.class);
/*     */   }
/*     */   
/*     */   public void setCredentialsProvider(CredentialsProvider credentialsProvider) {
/* 207 */     setAttribute("http.auth.credentials-provider", credentialsProvider);
/*     */   }
/*     */   
/*     */   public AuthCache getAuthCache() {
/* 211 */     return (AuthCache)getAttribute("http.auth.auth-cache", AuthCache.class);
/*     */   }
/*     */   
/*     */   public void setAuthCache(AuthCache authCache) {
/* 215 */     setAttribute("http.auth.auth-cache", authCache);
/*     */   }
/*     */   
/*     */   public AuthState getTargetAuthState() {
/* 219 */     return (AuthState)getAttribute("http.auth.target-scope", AuthState.class);
/*     */   }
/*     */   
/*     */   public AuthState getProxyAuthState() {
/* 223 */     return (AuthState)getAttribute("http.auth.proxy-scope", AuthState.class);
/*     */   }
/*     */   
/*     */   public <T> T getUserToken(Class<T> clazz) {
/* 227 */     return (T)getAttribute("http.user-token", clazz);
/*     */   }
/*     */   
/*     */   public Object getUserToken() {
/* 231 */     return getAttribute("http.user-token");
/*     */   }
/*     */   
/*     */   public void setUserToken(Object obj) {
/* 235 */     setAttribute("http.user-token", obj);
/*     */   }
/*     */   
/*     */   public RequestConfig getRequestConfig() {
/* 239 */     RequestConfig config = (RequestConfig)getAttribute("http.request-config", RequestConfig.class);
/* 240 */     return (config != null) ? config : RequestConfig.DEFAULT;
/*     */   }
/*     */   
/*     */   public void setRequestConfig(RequestConfig config) {
/* 244 */     setAttribute("http.request-config", config);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\client\protocol\HttpClientContext.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */