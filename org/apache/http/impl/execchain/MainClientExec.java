/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InterruptedIOException;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.ConnectionReuseStrategy;
/*     */ import org.apache.http.HttpClientConnection;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpEntityEnclosingRequest;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpRequestInterceptor;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.auth.AuthProtocolState;
/*     */ import org.apache.http.auth.AuthState;
/*     */ import org.apache.http.client.AuthenticationStrategy;
/*     */ import org.apache.http.client.NonRepeatableRequestException;
/*     */ import org.apache.http.client.UserTokenHandler;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpExecutionAware;
/*     */ import org.apache.http.client.methods.HttpRequestWrapper;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.concurrent.Cancellable;
/*     */ import org.apache.http.conn.ConnectionKeepAliveStrategy;
/*     */ import org.apache.http.conn.ConnectionRequest;
/*     */ import org.apache.http.conn.HttpClientConnectionManager;
/*     */ import org.apache.http.conn.routing.BasicRouteDirector;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.conn.routing.HttpRouteDirector;
/*     */ import org.apache.http.conn.routing.RouteInfo;
/*     */ import org.apache.http.conn.routing.RouteTracker;
/*     */ import org.apache.http.entity.BufferedHttpEntity;
/*     */ import org.apache.http.impl.auth.HttpAuthenticator;
/*     */ import org.apache.http.impl.conn.ConnectionShutdownException;
/*     */ import org.apache.http.message.BasicHttpRequest;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.protocol.HttpProcessor;
/*     */ import org.apache.http.protocol.HttpRequestExecutor;
/*     */ import org.apache.http.protocol.ImmutableHttpProcessor;
/*     */ import org.apache.http.protocol.RequestTargetHost;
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
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
/*     */ public class MainClientExec
/*     */   implements ClientExecChain
/*     */ {
/*  91 */   private final Log log = LogFactory.getLog(getClass());
/*     */ 
/*     */   
/*     */   private final HttpRequestExecutor requestExecutor;
/*     */   
/*     */   private final HttpClientConnectionManager connManager;
/*     */   
/*     */   private final ConnectionReuseStrategy reuseStrategy;
/*     */   
/*     */   private final ConnectionKeepAliveStrategy keepAliveStrategy;
/*     */   
/*     */   private final HttpProcessor proxyHttpProcessor;
/*     */   
/*     */   private final AuthenticationStrategy targetAuthStrategy;
/*     */   
/*     */   private final AuthenticationStrategy proxyAuthStrategy;
/*     */   
/*     */   private final HttpAuthenticator authenticator;
/*     */   
/*     */   private final UserTokenHandler userTokenHandler;
/*     */   
/*     */   private final HttpRouteDirector routeDirector;
/*     */ 
/*     */   
/*     */   public MainClientExec(HttpRequestExecutor requestExecutor, HttpClientConnectionManager connManager, ConnectionReuseStrategy reuseStrategy, ConnectionKeepAliveStrategy keepAliveStrategy, HttpProcessor proxyHttpProcessor, AuthenticationStrategy targetAuthStrategy, AuthenticationStrategy proxyAuthStrategy, UserTokenHandler userTokenHandler) {
/* 116 */     Args.notNull(requestExecutor, "HTTP request executor");
/* 117 */     Args.notNull(connManager, "Client connection manager");
/* 118 */     Args.notNull(reuseStrategy, "Connection reuse strategy");
/* 119 */     Args.notNull(keepAliveStrategy, "Connection keep alive strategy");
/* 120 */     Args.notNull(proxyHttpProcessor, "Proxy HTTP processor");
/* 121 */     Args.notNull(targetAuthStrategy, "Target authentication strategy");
/* 122 */     Args.notNull(proxyAuthStrategy, "Proxy authentication strategy");
/* 123 */     Args.notNull(userTokenHandler, "User token handler");
/* 124 */     this.authenticator = new HttpAuthenticator();
/* 125 */     this.routeDirector = (HttpRouteDirector)new BasicRouteDirector();
/* 126 */     this.requestExecutor = requestExecutor;
/* 127 */     this.connManager = connManager;
/* 128 */     this.reuseStrategy = reuseStrategy;
/* 129 */     this.keepAliveStrategy = keepAliveStrategy;
/* 130 */     this.proxyHttpProcessor = proxyHttpProcessor;
/* 131 */     this.targetAuthStrategy = targetAuthStrategy;
/* 132 */     this.proxyAuthStrategy = proxyAuthStrategy;
/* 133 */     this.userTokenHandler = userTokenHandler;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MainClientExec(HttpRequestExecutor requestExecutor, HttpClientConnectionManager connManager, ConnectionReuseStrategy reuseStrategy, ConnectionKeepAliveStrategy keepAliveStrategy, AuthenticationStrategy targetAuthStrategy, AuthenticationStrategy proxyAuthStrategy, UserTokenHandler userTokenHandler) {
/* 144 */     this(requestExecutor, connManager, reuseStrategy, keepAliveStrategy, (HttpProcessor)new ImmutableHttpProcessor(new HttpRequestInterceptor[] { (HttpRequestInterceptor)new RequestTargetHost() }, ), targetAuthStrategy, proxyAuthStrategy, userTokenHandler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CloseableHttpResponse execute(HttpRoute route, HttpRequestWrapper request, HttpClientContext context, HttpExecutionAware execAware) throws IOException, HttpException {
/*     */     HttpClientConnection managedConn;
/* 155 */     Args.notNull(route, "HTTP route");
/* 156 */     Args.notNull(request, "HTTP request");
/* 157 */     Args.notNull(context, "HTTP context");
/*     */     
/* 159 */     AuthState targetAuthState = context.getTargetAuthState();
/* 160 */     if (targetAuthState == null) {
/* 161 */       targetAuthState = new AuthState();
/* 162 */       context.setAttribute("http.auth.target-scope", targetAuthState);
/*     */     } 
/* 164 */     AuthState proxyAuthState = context.getProxyAuthState();
/* 165 */     if (proxyAuthState == null) {
/* 166 */       proxyAuthState = new AuthState();
/* 167 */       context.setAttribute("http.auth.proxy-scope", proxyAuthState);
/*     */     } 
/*     */     
/* 170 */     if (request instanceof HttpEntityEnclosingRequest) {
/* 171 */       RequestEntityProxy.enhance((HttpEntityEnclosingRequest)request);
/*     */     }
/*     */     
/* 174 */     Object userToken = context.getUserToken();
/*     */     
/* 176 */     ConnectionRequest connRequest = this.connManager.requestConnection(route, userToken);
/* 177 */     if (execAware != null) {
/* 178 */       if (execAware.isAborted()) {
/* 179 */         connRequest.cancel();
/* 180 */         throw new RequestAbortedException("Request aborted");
/*     */       } 
/* 182 */       execAware.setCancellable((Cancellable)connRequest);
/*     */     } 
/*     */ 
/*     */     
/* 186 */     RequestConfig config = context.getRequestConfig();
/*     */ 
/*     */     
/*     */     try {
/* 190 */       int timeout = config.getConnectionRequestTimeout();
/* 191 */       managedConn = connRequest.get((timeout > 0) ? timeout : 0L, TimeUnit.MILLISECONDS);
/* 192 */     } catch (InterruptedException interrupted) {
/* 193 */       Thread.currentThread().interrupt();
/* 194 */       throw new RequestAbortedException("Request aborted", interrupted);
/* 195 */     } catch (ExecutionException ex) {
/* 196 */       Throwable cause = ex.getCause();
/* 197 */       if (cause == null) {
/* 198 */         cause = ex;
/*     */       }
/* 200 */       throw new RequestAbortedException("Request execution failed", cause);
/*     */     } 
/*     */     
/* 203 */     context.setAttribute("http.connection", managedConn);
/*     */     
/* 205 */     if (config.isStaleConnectionCheckEnabled())
/*     */     {
/* 207 */       if (managedConn.isOpen()) {
/* 208 */         this.log.debug("Stale connection check");
/* 209 */         if (managedConn.isStale()) {
/* 210 */           this.log.debug("Stale connection detected");
/* 211 */           managedConn.close();
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 216 */     ConnectionHolder connHolder = new ConnectionHolder(this.log, this.connManager, managedConn); try {
/*     */       HttpResponse response;
/* 218 */       if (execAware != null) {
/* 219 */         execAware.setCancellable(connHolder);
/*     */       }
/*     */ 
/*     */       
/* 223 */       int execCount = 1;
/*     */       while (true) {
/* 225 */         if (execCount > 1 && !RequestEntityProxy.isRepeatable((HttpRequest)request)) {
/* 226 */           throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.");
/*     */         }
/*     */ 
/*     */         
/* 230 */         if (execAware != null && execAware.isAborted()) {
/* 231 */           throw new RequestAbortedException("Request aborted");
/*     */         }
/*     */         
/* 234 */         if (!managedConn.isOpen()) {
/* 235 */           this.log.debug("Opening connection " + route);
/*     */           try {
/* 237 */             establishRoute(proxyAuthState, managedConn, route, (HttpRequest)request, context);
/* 238 */           } catch (TunnelRefusedException ex) {
/* 239 */             if (this.log.isDebugEnabled()) {
/* 240 */               this.log.debug(ex.getMessage());
/*     */             }
/* 242 */             HttpResponse httpResponse = ex.getResponse();
/*     */             break;
/*     */           } 
/*     */         } 
/* 246 */         int timeout = config.getSocketTimeout();
/* 247 */         if (timeout >= 0) {
/* 248 */           managedConn.setSocketTimeout(timeout);
/*     */         }
/*     */         
/* 251 */         if (execAware != null && execAware.isAborted()) {
/* 252 */           throw new RequestAbortedException("Request aborted");
/*     */         }
/*     */         
/* 255 */         if (this.log.isDebugEnabled()) {
/* 256 */           this.log.debug("Executing request " + request.getRequestLine());
/*     */         }
/*     */         
/* 259 */         if (!request.containsHeader("Authorization")) {
/* 260 */           if (this.log.isDebugEnabled()) {
/* 261 */             this.log.debug("Target auth state: " + targetAuthState.getState());
/*     */           }
/* 263 */           this.authenticator.generateAuthResponse((HttpRequest)request, targetAuthState, (HttpContext)context);
/*     */         } 
/* 265 */         if (!request.containsHeader("Proxy-Authorization") && !route.isTunnelled()) {
/* 266 */           if (this.log.isDebugEnabled()) {
/* 267 */             this.log.debug("Proxy auth state: " + proxyAuthState.getState());
/*     */           }
/* 269 */           this.authenticator.generateAuthResponse((HttpRequest)request, proxyAuthState, (HttpContext)context);
/*     */         } 
/*     */         
/* 272 */         response = this.requestExecutor.execute((HttpRequest)request, managedConn, (HttpContext)context);
/*     */ 
/*     */         
/* 275 */         if (this.reuseStrategy.keepAlive(response, (HttpContext)context)) {
/*     */           
/* 277 */           long duration = this.keepAliveStrategy.getKeepAliveDuration(response, (HttpContext)context);
/* 278 */           if (this.log.isDebugEnabled()) {
/*     */             String s;
/* 280 */             if (duration > 0L) {
/* 281 */               s = "for " + duration + " " + TimeUnit.MILLISECONDS;
/*     */             } else {
/* 283 */               s = "indefinitely";
/*     */             } 
/* 285 */             this.log.debug("Connection can be kept alive " + s);
/*     */           } 
/* 287 */           connHolder.setValidFor(duration, TimeUnit.MILLISECONDS);
/* 288 */           connHolder.markReusable();
/*     */         } else {
/* 290 */           connHolder.markNonReusable();
/*     */         } 
/*     */         
/* 293 */         if (needAuthentication(targetAuthState, proxyAuthState, route, response, context)) {
/*     */ 
/*     */           
/* 296 */           HttpEntity httpEntity = response.getEntity();
/* 297 */           if (connHolder.isReusable()) {
/* 298 */             EntityUtils.consume(httpEntity);
/*     */           } else {
/* 300 */             managedConn.close();
/* 301 */             if (proxyAuthState.getState() == AuthProtocolState.SUCCESS && proxyAuthState.getAuthScheme() != null && proxyAuthState.getAuthScheme().isConnectionBased()) {
/*     */ 
/*     */               
/* 304 */               this.log.debug("Resetting proxy auth state");
/* 305 */               proxyAuthState.reset();
/*     */             } 
/* 307 */             if (targetAuthState.getState() == AuthProtocolState.SUCCESS && targetAuthState.getAuthScheme() != null && targetAuthState.getAuthScheme().isConnectionBased()) {
/*     */ 
/*     */               
/* 310 */               this.log.debug("Resetting target auth state");
/* 311 */               targetAuthState.reset();
/*     */             } 
/*     */           } 
/*     */           
/* 315 */           HttpRequest original = request.getOriginal();
/* 316 */           if (!original.containsHeader("Authorization")) {
/* 317 */             request.removeHeaders("Authorization");
/*     */           }
/* 319 */           if (!original.containsHeader("Proxy-Authorization")) {
/* 320 */             request.removeHeaders("Proxy-Authorization");
/*     */           }
/*     */           
/*     */           execCount++;
/*     */         } 
/*     */         break;
/*     */       } 
/* 327 */       if (userToken == null) {
/* 328 */         userToken = this.userTokenHandler.getUserToken((HttpContext)context);
/* 329 */         context.setAttribute("http.user-token", userToken);
/*     */       } 
/* 331 */       if (userToken != null) {
/* 332 */         connHolder.setState(userToken);
/*     */       }
/*     */ 
/*     */       
/* 336 */       HttpEntity entity = response.getEntity();
/* 337 */       if (entity == null || !entity.isStreaming()) {
/*     */         
/* 339 */         connHolder.releaseConnection();
/* 340 */         return new HttpResponseProxy(response, null);
/*     */       } 
/* 342 */       return new HttpResponseProxy(response, connHolder);
/*     */     }
/* 344 */     catch (ConnectionShutdownException ex) {
/* 345 */       InterruptedIOException ioex = new InterruptedIOException("Connection has been shut down");
/*     */       
/* 347 */       ioex.initCause((Throwable)ex);
/* 348 */       throw ioex;
/* 349 */     } catch (HttpException ex) {
/* 350 */       connHolder.abortConnection();
/* 351 */       throw ex;
/* 352 */     } catch (IOException ex) {
/* 353 */       connHolder.abortConnection();
/* 354 */       throw ex;
/* 355 */     } catch (RuntimeException ex) {
/* 356 */       connHolder.abortConnection();
/* 357 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void establishRoute(AuthState proxyAuthState, HttpClientConnection managedConn, HttpRoute route, HttpRequest request, HttpClientContext context) throws HttpException, IOException {
/*     */     int step;
/* 370 */     RequestConfig config = context.getRequestConfig();
/* 371 */     int timeout = config.getConnectTimeout();
/* 372 */     RouteTracker tracker = new RouteTracker(route); do {
/*     */       HttpHost proxy; boolean secure; int hop;
/*     */       boolean bool1;
/* 375 */       HttpRoute fact = tracker.toRoute();
/* 376 */       step = this.routeDirector.nextStep((RouteInfo)route, (RouteInfo)fact);
/*     */       
/* 378 */       switch (step) {
/*     */         
/*     */         case 1:
/* 381 */           this.connManager.connect(managedConn, route, (timeout > 0) ? timeout : 0, (HttpContext)context);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 386 */           tracker.connectTarget(route.isSecure());
/*     */           break;
/*     */         case 2:
/* 389 */           this.connManager.connect(managedConn, route, (timeout > 0) ? timeout : 0, (HttpContext)context);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 394 */           proxy = route.getProxyHost();
/* 395 */           tracker.connectProxy(proxy, false);
/*     */           break;
/*     */         case 3:
/* 398 */           secure = createTunnelToTarget(proxyAuthState, managedConn, route, request, context);
/*     */           
/* 400 */           this.log.debug("Tunnel to target created.");
/* 401 */           tracker.tunnelTarget(secure);
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 4:
/* 409 */           hop = fact.getHopCount() - 1;
/* 410 */           bool1 = createTunnelToProxy(route, hop, context);
/* 411 */           this.log.debug("Tunnel to proxy created.");
/* 412 */           tracker.tunnelProxy(route.getHopTarget(hop), bool1);
/*     */           break;
/*     */         
/*     */         case 5:
/* 416 */           this.connManager.upgrade(managedConn, route, (HttpContext)context);
/* 417 */           tracker.layerProtocol(route.isSecure());
/*     */           break;
/*     */         
/*     */         case -1:
/* 421 */           throw new HttpException("Unable to establish route: planned = " + route + "; current = " + fact);
/*     */         
/*     */         case 0:
/* 424 */           this.connManager.routeComplete(managedConn, route, (HttpContext)context);
/*     */           break;
/*     */         default:
/* 427 */           throw new IllegalStateException("Unknown step indicator " + step + " from RouteDirector.");
/*     */       } 
/*     */ 
/*     */     
/* 431 */     } while (step > 0);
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
/*     */   private boolean createTunnelToTarget(AuthState proxyAuthState, HttpClientConnection managedConn, HttpRoute route, HttpRequest request, HttpClientContext context) throws HttpException, IOException {
/* 449 */     RequestConfig config = context.getRequestConfig();
/* 450 */     int timeout = config.getConnectTimeout();
/*     */     
/* 452 */     HttpHost target = route.getTargetHost();
/* 453 */     HttpHost proxy = route.getProxyHost();
/* 454 */     HttpResponse response = null;
/*     */     
/* 456 */     String authority = target.toHostString();
/* 457 */     BasicHttpRequest basicHttpRequest = new BasicHttpRequest("CONNECT", authority, request.getProtocolVersion());
/*     */     
/* 459 */     this.requestExecutor.preProcess((HttpRequest)basicHttpRequest, this.proxyHttpProcessor, (HttpContext)context);
/*     */     
/* 461 */     while (response == null) {
/* 462 */       if (!managedConn.isOpen()) {
/* 463 */         this.connManager.connect(managedConn, route, (timeout > 0) ? timeout : 0, (HttpContext)context);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 470 */       basicHttpRequest.removeHeaders("Proxy-Authorization");
/* 471 */       this.authenticator.generateAuthResponse((HttpRequest)basicHttpRequest, proxyAuthState, (HttpContext)context);
/*     */       
/* 473 */       response = this.requestExecutor.execute((HttpRequest)basicHttpRequest, managedConn, (HttpContext)context);
/*     */       
/* 475 */       int i = response.getStatusLine().getStatusCode();
/* 476 */       if (i < 200) {
/* 477 */         throw new HttpException("Unexpected response to CONNECT request: " + response.getStatusLine());
/*     */       }
/*     */ 
/*     */       
/* 481 */       if (config.isAuthenticationEnabled() && 
/* 482 */         this.authenticator.isAuthenticationRequested(proxy, response, this.proxyAuthStrategy, proxyAuthState, (HttpContext)context))
/*     */       {
/* 484 */         if (this.authenticator.handleAuthChallenge(proxy, response, this.proxyAuthStrategy, proxyAuthState, (HttpContext)context)) {
/*     */ 
/*     */           
/* 487 */           if (this.reuseStrategy.keepAlive(response, (HttpContext)context)) {
/* 488 */             this.log.debug("Connection kept alive");
/*     */             
/* 490 */             HttpEntity entity = response.getEntity();
/* 491 */             EntityUtils.consume(entity);
/*     */           } else {
/* 493 */             managedConn.close();
/*     */           } 
/* 495 */           response = null;
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 501 */     int status = response.getStatusLine().getStatusCode();
/*     */     
/* 503 */     if (status > 299) {
/*     */ 
/*     */       
/* 506 */       HttpEntity entity = response.getEntity();
/* 507 */       if (entity != null) {
/* 508 */         response.setEntity((HttpEntity)new BufferedHttpEntity(entity));
/*     */       }
/*     */       
/* 511 */       managedConn.close();
/* 512 */       throw new TunnelRefusedException("CONNECT refused by proxy: " + response.getStatusLine(), response);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 520 */     return false;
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
/*     */   private boolean createTunnelToProxy(HttpRoute route, int hop, HttpClientContext context) throws HttpException {
/* 542 */     throw new HttpException("Proxy chains are not supported.");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean needAuthentication(AuthState targetAuthState, AuthState proxyAuthState, HttpRoute route, HttpResponse response, HttpClientContext context) {
/* 551 */     RequestConfig config = context.getRequestConfig();
/* 552 */     if (config.isAuthenticationEnabled()) {
/* 553 */       HttpHost target = context.getTargetHost();
/* 554 */       if (target == null) {
/* 555 */         target = route.getTargetHost();
/*     */       }
/* 557 */       if (target.getPort() < 0) {
/* 558 */         target = new HttpHost(target.getHostName(), route.getTargetHost().getPort(), target.getSchemeName());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 563 */       boolean targetAuthRequested = this.authenticator.isAuthenticationRequested(target, response, this.targetAuthStrategy, targetAuthState, (HttpContext)context);
/*     */ 
/*     */       
/* 566 */       HttpHost proxy = route.getProxyHost();
/*     */       
/* 568 */       if (proxy == null) {
/* 569 */         proxy = route.getTargetHost();
/*     */       }
/* 571 */       boolean proxyAuthRequested = this.authenticator.isAuthenticationRequested(proxy, response, this.proxyAuthStrategy, proxyAuthState, (HttpContext)context);
/*     */ 
/*     */       
/* 574 */       if (targetAuthRequested) {
/* 575 */         return this.authenticator.handleAuthChallenge(target, response, this.targetAuthStrategy, targetAuthState, (HttpContext)context);
/*     */       }
/*     */       
/* 578 */       if (proxyAuthRequested) {
/* 579 */         return this.authenticator.handleAuthChallenge(proxy, response, this.proxyAuthStrategy, proxyAuthState, (HttpContext)context);
/*     */       }
/*     */     } 
/*     */     
/* 583 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\MainClientExec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */