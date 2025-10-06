/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.util.Locale;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.ProtocolException;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.CircularRedirectException;
/*     */ import org.apache.http.client.RedirectStrategy;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.client.methods.HttpGet;
/*     */ import org.apache.http.client.methods.HttpHead;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.client.methods.RequestBuilder;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.client.utils.URIBuilder;
/*     */ import org.apache.http.client.utils.URIUtils;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.Asserts;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public class DefaultRedirectStrategy
/*     */   implements RedirectStrategy
/*     */ {
/*  77 */   private final Log log = LogFactory.getLog(getClass());
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static final String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
/*     */ 
/*     */   
/*  85 */   public static final DefaultRedirectStrategy INSTANCE = new DefaultRedirectStrategy();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  90 */   private static final String[] REDIRECT_METHODS = new String[] { "GET", "HEAD" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRedirected(HttpRequest request, HttpResponse response, HttpContext context) throws ProtocolException {
/* 104 */     Args.notNull(request, "HTTP request");
/* 105 */     Args.notNull(response, "HTTP response");
/*     */     
/* 107 */     int statusCode = response.getStatusLine().getStatusCode();
/* 108 */     String method = request.getRequestLine().getMethod();
/* 109 */     Header locationHeader = response.getFirstHeader("location");
/* 110 */     switch (statusCode) {
/*     */       case 302:
/* 112 */         return (isRedirectable(method) && locationHeader != null);
/*     */       case 301:
/*     */       case 307:
/* 115 */         return isRedirectable(method);
/*     */       case 303:
/* 117 */         return true;
/*     */     } 
/* 119 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URI getLocationURI(HttpRequest request, HttpResponse response, HttpContext context) throws ProtocolException {
/* 127 */     Args.notNull(request, "HTTP request");
/* 128 */     Args.notNull(response, "HTTP response");
/* 129 */     Args.notNull(context, "HTTP context");
/*     */     
/* 131 */     HttpClientContext clientContext = HttpClientContext.adapt(context);
/*     */ 
/*     */     
/* 134 */     Header locationHeader = response.getFirstHeader("location");
/* 135 */     if (locationHeader == null)
/*     */     {
/* 137 */       throw new ProtocolException("Received redirect response " + response.getStatusLine() + " but no location header");
/*     */     }
/*     */ 
/*     */     
/* 141 */     String location = locationHeader.getValue();
/* 142 */     if (this.log.isDebugEnabled()) {
/* 143 */       this.log.debug("Redirect requested to location '" + location + "'");
/*     */     }
/*     */     
/* 146 */     RequestConfig config = clientContext.getRequestConfig();
/*     */     
/* 148 */     URI uri = createLocationURI(location);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 153 */       if (!uri.isAbsolute()) {
/* 154 */         if (!config.isRelativeRedirectsAllowed()) {
/* 155 */           throw new ProtocolException("Relative redirect location '" + uri + "' not allowed");
/*     */         }
/*     */ 
/*     */         
/* 159 */         HttpHost target = clientContext.getTargetHost();
/* 160 */         Asserts.notNull(target, "Target host");
/* 161 */         URI requestURI = new URI(request.getRequestLine().getUri());
/* 162 */         URI absoluteRequestURI = URIUtils.rewriteURI(requestURI, target, false);
/* 163 */         uri = URIUtils.resolve(absoluteRequestURI, uri);
/*     */       } 
/* 165 */     } catch (URISyntaxException ex) {
/* 166 */       throw new ProtocolException(ex.getMessage(), ex);
/*     */     } 
/*     */     
/* 169 */     RedirectLocations redirectLocations = (RedirectLocations)clientContext.getAttribute("http.protocol.redirect-locations");
/*     */     
/* 171 */     if (redirectLocations == null) {
/* 172 */       redirectLocations = new RedirectLocations();
/* 173 */       context.setAttribute("http.protocol.redirect-locations", redirectLocations);
/*     */     } 
/* 175 */     if (!config.isCircularRedirectsAllowed() && 
/* 176 */       redirectLocations.contains(uri)) {
/* 177 */       throw new CircularRedirectException("Circular redirect to '" + uri + "'");
/*     */     }
/*     */     
/* 180 */     redirectLocations.add(uri);
/* 181 */     return uri;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected URI createLocationURI(String location) throws ProtocolException {
/*     */     try {
/* 189 */       URIBuilder b = new URIBuilder((new URI(location)).normalize());
/* 190 */       String host = b.getHost();
/* 191 */       if (host != null) {
/* 192 */         b.setHost(host.toLowerCase(Locale.ROOT));
/*     */       }
/* 194 */       String path = b.getPath();
/* 195 */       if (TextUtils.isEmpty(path)) {
/* 196 */         b.setPath("/");
/*     */       }
/* 198 */       return b.build();
/* 199 */     } catch (URISyntaxException ex) {
/* 200 */       throw new ProtocolException("Invalid redirect URI: " + location, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isRedirectable(String method) {
/* 208 */     for (String m : REDIRECT_METHODS) {
/* 209 */       if (m.equalsIgnoreCase(method)) {
/* 210 */         return true;
/*     */       }
/*     */     } 
/* 213 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpUriRequest getRedirect(HttpRequest request, HttpResponse response, HttpContext context) throws ProtocolException {
/* 221 */     URI uri = getLocationURI(request, response, context);
/* 222 */     String method = request.getRequestLine().getMethod();
/* 223 */     if (method.equalsIgnoreCase("HEAD"))
/* 224 */       return (HttpUriRequest)new HttpHead(uri); 
/* 225 */     if (method.equalsIgnoreCase("GET")) {
/* 226 */       return (HttpUriRequest)new HttpGet(uri);
/*     */     }
/* 228 */     int status = response.getStatusLine().getStatusCode();
/* 229 */     if (status == 307) {
/* 230 */       return RequestBuilder.copy(request).setUri(uri).build();
/*     */     }
/* 232 */     return (HttpUriRequest)new HttpGet(uri);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\DefaultRedirectStrategy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */