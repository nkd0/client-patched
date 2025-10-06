/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.util.List;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.HttpEntityEnclosingRequest;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.ProtocolException;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.auth.AuthScheme;
/*     */ import org.apache.http.auth.AuthState;
/*     */ import org.apache.http.client.RedirectException;
/*     */ import org.apache.http.client.RedirectStrategy;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpExecutionAware;
/*     */ import org.apache.http.client.methods.HttpRequestWrapper;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.client.utils.URIUtils;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.conn.routing.HttpRoutePlanner;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.EntityUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
/*     */ public class RedirectExec
/*     */   implements ClientExecChain
/*     */ {
/*  72 */   private final Log log = LogFactory.getLog(getClass());
/*     */ 
/*     */   
/*     */   private final ClientExecChain requestExecutor;
/*     */   
/*     */   private final RedirectStrategy redirectStrategy;
/*     */   
/*     */   private final HttpRoutePlanner routePlanner;
/*     */ 
/*     */   
/*     */   public RedirectExec(ClientExecChain requestExecutor, HttpRoutePlanner routePlanner, RedirectStrategy redirectStrategy) {
/*  83 */     Args.notNull(requestExecutor, "HTTP client request executor");
/*  84 */     Args.notNull(routePlanner, "HTTP route planner");
/*  85 */     Args.notNull(redirectStrategy, "HTTP redirect strategy");
/*  86 */     this.requestExecutor = requestExecutor;
/*  87 */     this.routePlanner = routePlanner;
/*  88 */     this.redirectStrategy = redirectStrategy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CloseableHttpResponse execute(HttpRoute route, HttpRequestWrapper request, HttpClientContext context, HttpExecutionAware execAware) throws IOException, HttpException {
/*     */     CloseableHttpResponse response;
/*  97 */     Args.notNull(route, "HTTP route");
/*  98 */     Args.notNull(request, "HTTP request");
/*  99 */     Args.notNull(context, "HTTP context");
/*     */     
/* 101 */     List<URI> redirectLocations = context.getRedirectLocations();
/* 102 */     if (redirectLocations != null) {
/* 103 */       redirectLocations.clear();
/*     */     }
/*     */     
/* 106 */     RequestConfig config = context.getRequestConfig();
/* 107 */     int maxRedirects = (config.getMaxRedirects() > 0) ? config.getMaxRedirects() : 50;
/* 108 */     HttpRoute currentRoute = route;
/* 109 */     HttpRequestWrapper currentRequest = request;
/* 110 */     int redirectCount = 0; while (true) {
/* 111 */       response = this.requestExecutor.execute(currentRoute, currentRequest, context, execAware);
/*     */       
/*     */       try {
/* 114 */         if (config.isRedirectsEnabled() && this.redirectStrategy.isRedirected(currentRequest.getOriginal(), (HttpResponse)response, (HttpContext)context)) {
/*     */ 
/*     */           
/* 117 */           if (redirectCount >= maxRedirects) {
/* 118 */             throw new RedirectException("Maximum redirects (" + maxRedirects + ") exceeded");
/*     */           }
/* 120 */           redirectCount++;
/*     */           
/* 122 */           HttpUriRequest httpUriRequest = this.redirectStrategy.getRedirect(currentRequest.getOriginal(), (HttpResponse)response, (HttpContext)context);
/*     */           
/* 124 */           if (!httpUriRequest.headerIterator().hasNext()) {
/* 125 */             HttpRequest original = request.getOriginal();
/* 126 */             httpUriRequest.setHeaders(original.getAllHeaders());
/*     */           } 
/* 128 */           currentRequest = HttpRequestWrapper.wrap((HttpRequest)httpUriRequest);
/*     */           
/* 130 */           if (currentRequest instanceof HttpEntityEnclosingRequest) {
/* 131 */             RequestEntityProxy.enhance((HttpEntityEnclosingRequest)currentRequest);
/*     */           }
/*     */           
/* 134 */           URI uri = currentRequest.getURI();
/* 135 */           HttpHost newTarget = URIUtils.extractHost(uri);
/* 136 */           if (newTarget == null) {
/* 137 */             throw new ProtocolException("Redirect URI does not specify a valid host name: " + uri);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 142 */           if (!currentRoute.getTargetHost().equals(newTarget)) {
/* 143 */             AuthState targetAuthState = context.getTargetAuthState();
/* 144 */             if (targetAuthState != null) {
/* 145 */               this.log.debug("Resetting target auth state");
/* 146 */               targetAuthState.reset();
/*     */             } 
/* 148 */             AuthState proxyAuthState = context.getProxyAuthState();
/* 149 */             if (proxyAuthState != null) {
/* 150 */               AuthScheme authScheme = proxyAuthState.getAuthScheme();
/* 151 */               if (authScheme != null && authScheme.isConnectionBased()) {
/* 152 */                 this.log.debug("Resetting proxy auth state");
/* 153 */                 proxyAuthState.reset();
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/* 158 */           currentRoute = this.routePlanner.determineRoute(newTarget, (HttpRequest)currentRequest, (HttpContext)context);
/* 159 */           if (this.log.isDebugEnabled()) {
/* 160 */             this.log.debug("Redirecting to '" + uri + "' via " + currentRoute);
/*     */           }
/* 162 */           EntityUtils.consume(response.getEntity());
/* 163 */           response.close(); continue;
/*     */         } 
/* 165 */         return response;
/*     */       }
/* 167 */       catch (RuntimeException runtimeException) {
/* 168 */         response.close();
/* 169 */         throw runtimeException;
/* 170 */       } catch (IOException iOException) {
/* 171 */         response.close();
/* 172 */         throw iOException;
/* 173 */       } catch (HttpException ex) {
/*     */         break;
/*     */       } 
/*     */     }  try {
/* 177 */       EntityUtils.consume(response.getEntity());
/* 178 */     } catch (IOException ioex) {
/* 179 */       this.log.debug("I/O error while releasing connection", ioex);
/*     */     } finally {
/* 181 */       response.close();
/*     */     } 
/* 183 */     throw ex;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\RedirectExec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */