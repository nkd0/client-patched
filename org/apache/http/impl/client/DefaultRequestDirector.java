/*      */ package org.apache.http.impl.client;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.InterruptedIOException;
/*      */ import java.net.URI;
/*      */ import java.net.URISyntaxException;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import org.apache.commons.logging.Log;
/*      */ import org.apache.commons.logging.LogFactory;
/*      */ import org.apache.http.ConnectionReuseStrategy;
/*      */ import org.apache.http.HttpClientConnection;
/*      */ import org.apache.http.HttpEntity;
/*      */ import org.apache.http.HttpEntityEnclosingRequest;
/*      */ import org.apache.http.HttpException;
/*      */ import org.apache.http.HttpHost;
/*      */ import org.apache.http.HttpRequest;
/*      */ import org.apache.http.HttpResponse;
/*      */ import org.apache.http.NoHttpResponseException;
/*      */ import org.apache.http.ProtocolException;
/*      */ import org.apache.http.ProtocolVersion;
/*      */ import org.apache.http.auth.AuthProtocolState;
/*      */ import org.apache.http.auth.AuthScheme;
/*      */ import org.apache.http.auth.AuthState;
/*      */ import org.apache.http.auth.Credentials;
/*      */ import org.apache.http.auth.UsernamePasswordCredentials;
/*      */ import org.apache.http.client.AuthenticationHandler;
/*      */ import org.apache.http.client.AuthenticationStrategy;
/*      */ import org.apache.http.client.HttpRequestRetryHandler;
/*      */ import org.apache.http.client.NonRepeatableRequestException;
/*      */ import org.apache.http.client.RedirectException;
/*      */ import org.apache.http.client.RedirectHandler;
/*      */ import org.apache.http.client.RedirectStrategy;
/*      */ import org.apache.http.client.RequestDirector;
/*      */ import org.apache.http.client.UserTokenHandler;
/*      */ import org.apache.http.client.methods.AbortableHttpRequest;
/*      */ import org.apache.http.client.methods.HttpUriRequest;
/*      */ import org.apache.http.client.params.HttpClientParams;
/*      */ import org.apache.http.client.utils.URIUtils;
/*      */ import org.apache.http.conn.BasicManagedEntity;
/*      */ import org.apache.http.conn.ClientConnectionManager;
/*      */ import org.apache.http.conn.ClientConnectionRequest;
/*      */ import org.apache.http.conn.ConnectionKeepAliveStrategy;
/*      */ import org.apache.http.conn.ConnectionReleaseTrigger;
/*      */ import org.apache.http.conn.ManagedClientConnection;
/*      */ import org.apache.http.conn.routing.BasicRouteDirector;
/*      */ import org.apache.http.conn.routing.HttpRoute;
/*      */ import org.apache.http.conn.routing.HttpRoutePlanner;
/*      */ import org.apache.http.conn.routing.RouteInfo;
/*      */ import org.apache.http.conn.scheme.Scheme;
/*      */ import org.apache.http.entity.BufferedHttpEntity;
/*      */ import org.apache.http.impl.auth.BasicScheme;
/*      */ import org.apache.http.impl.conn.ConnectionShutdownException;
/*      */ import org.apache.http.message.BasicHttpRequest;
/*      */ import org.apache.http.params.HttpConnectionParams;
/*      */ import org.apache.http.params.HttpParams;
/*      */ import org.apache.http.params.HttpProtocolParams;
/*      */ import org.apache.http.protocol.HttpContext;
/*      */ import org.apache.http.protocol.HttpProcessor;
/*      */ import org.apache.http.protocol.HttpRequestExecutor;
/*      */ import org.apache.http.util.Args;
/*      */ import org.apache.http.util.EntityUtils;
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
/*      */ @Deprecated
/*      */ public class DefaultRequestDirector
/*      */   implements RequestDirector
/*      */ {
/*      */   private final Log log;
/*      */   protected final ClientConnectionManager connManager;
/*      */   protected final HttpRoutePlanner routePlanner;
/*      */   protected final ConnectionReuseStrategy reuseStrategy;
/*      */   protected final ConnectionKeepAliveStrategy keepAliveStrategy;
/*      */   protected final HttpRequestExecutor requestExec;
/*      */   protected final HttpProcessor httpProcessor;
/*      */   protected final HttpRequestRetryHandler retryHandler;
/*      */   @Deprecated
/*      */   protected final RedirectHandler redirectHandler;
/*      */   protected final RedirectStrategy redirectStrategy;
/*      */   @Deprecated
/*      */   protected final AuthenticationHandler targetAuthHandler;
/*      */   protected final AuthenticationStrategy targetAuthStrategy;
/*      */   @Deprecated
/*      */   protected final AuthenticationHandler proxyAuthHandler;
/*      */   protected final AuthenticationStrategy proxyAuthStrategy;
/*      */   protected final UserTokenHandler userTokenHandler;
/*      */   protected final HttpParams params;
/*      */   protected ManagedClientConnection managedConn;
/*      */   protected final AuthState targetAuthState;
/*      */   protected final AuthState proxyAuthState;
/*      */   private final HttpAuthenticator authenticator;
/*      */   private int execCount;
/*      */   private int redirectCount;
/*      */   private final int maxRedirects;
/*      */   private HttpHost virtualHost;
/*      */   
/*      */   @Deprecated
/*      */   public DefaultRequestDirector(HttpRequestExecutor requestExec, ClientConnectionManager conman, ConnectionReuseStrategy reustrat, ConnectionKeepAliveStrategy kastrat, HttpRoutePlanner rouplan, HttpProcessor httpProcessor, HttpRequestRetryHandler retryHandler, RedirectHandler redirectHandler, AuthenticationHandler targetAuthHandler, AuthenticationHandler proxyAuthHandler, UserTokenHandler userTokenHandler, HttpParams params) {
/*  217 */     this(LogFactory.getLog(DefaultRequestDirector.class), requestExec, conman, reustrat, kastrat, rouplan, httpProcessor, retryHandler, new DefaultRedirectStrategyAdaptor(redirectHandler), new AuthenticationStrategyAdaptor(targetAuthHandler), new AuthenticationStrategyAdaptor(proxyAuthHandler), userTokenHandler, params);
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
/*      */   @Deprecated
/*      */   public DefaultRequestDirector(Log log, HttpRequestExecutor requestExec, ClientConnectionManager conman, ConnectionReuseStrategy reustrat, ConnectionKeepAliveStrategy kastrat, HttpRoutePlanner rouplan, HttpProcessor httpProcessor, HttpRequestRetryHandler retryHandler, RedirectStrategy redirectStrategy, AuthenticationHandler targetAuthHandler, AuthenticationHandler proxyAuthHandler, UserTokenHandler userTokenHandler, HttpParams params) {
/*  242 */     this(LogFactory.getLog(DefaultRequestDirector.class), requestExec, conman, reustrat, kastrat, rouplan, httpProcessor, retryHandler, redirectStrategy, new AuthenticationStrategyAdaptor(targetAuthHandler), new AuthenticationStrategyAdaptor(proxyAuthHandler), userTokenHandler, params);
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
/*      */   public DefaultRequestDirector(Log log, HttpRequestExecutor requestExec, ClientConnectionManager conman, ConnectionReuseStrategy reustrat, ConnectionKeepAliveStrategy kastrat, HttpRoutePlanner rouplan, HttpProcessor httpProcessor, HttpRequestRetryHandler retryHandler, RedirectStrategy redirectStrategy, AuthenticationStrategy targetAuthStrategy, AuthenticationStrategy proxyAuthStrategy, UserTokenHandler userTokenHandler, HttpParams params) {
/*  269 */     Args.notNull(log, "Log");
/*  270 */     Args.notNull(requestExec, "Request executor");
/*  271 */     Args.notNull(conman, "Client connection manager");
/*  272 */     Args.notNull(reustrat, "Connection reuse strategy");
/*  273 */     Args.notNull(kastrat, "Connection keep alive strategy");
/*  274 */     Args.notNull(rouplan, "Route planner");
/*  275 */     Args.notNull(httpProcessor, "HTTP protocol processor");
/*  276 */     Args.notNull(retryHandler, "HTTP request retry handler");
/*  277 */     Args.notNull(redirectStrategy, "Redirect strategy");
/*  278 */     Args.notNull(targetAuthStrategy, "Target authentication strategy");
/*  279 */     Args.notNull(proxyAuthStrategy, "Proxy authentication strategy");
/*  280 */     Args.notNull(userTokenHandler, "User token handler");
/*  281 */     Args.notNull(params, "HTTP parameters");
/*  282 */     this.log = log;
/*  283 */     this.authenticator = new HttpAuthenticator(log);
/*  284 */     this.requestExec = requestExec;
/*  285 */     this.connManager = conman;
/*  286 */     this.reuseStrategy = reustrat;
/*  287 */     this.keepAliveStrategy = kastrat;
/*  288 */     this.routePlanner = rouplan;
/*  289 */     this.httpProcessor = httpProcessor;
/*  290 */     this.retryHandler = retryHandler;
/*  291 */     this.redirectStrategy = redirectStrategy;
/*  292 */     this.targetAuthStrategy = targetAuthStrategy;
/*  293 */     this.proxyAuthStrategy = proxyAuthStrategy;
/*  294 */     this.userTokenHandler = userTokenHandler;
/*  295 */     this.params = params;
/*      */     
/*  297 */     if (redirectStrategy instanceof DefaultRedirectStrategyAdaptor) {
/*  298 */       this.redirectHandler = ((DefaultRedirectStrategyAdaptor)redirectStrategy).getHandler();
/*      */     } else {
/*  300 */       this.redirectHandler = null;
/*      */     } 
/*  302 */     if (targetAuthStrategy instanceof AuthenticationStrategyAdaptor) {
/*  303 */       this.targetAuthHandler = ((AuthenticationStrategyAdaptor)targetAuthStrategy).getHandler();
/*      */     } else {
/*  305 */       this.targetAuthHandler = null;
/*      */     } 
/*  307 */     if (proxyAuthStrategy instanceof AuthenticationStrategyAdaptor) {
/*  308 */       this.proxyAuthHandler = ((AuthenticationStrategyAdaptor)proxyAuthStrategy).getHandler();
/*      */     } else {
/*  310 */       this.proxyAuthHandler = null;
/*      */     } 
/*      */     
/*  313 */     this.managedConn = null;
/*      */     
/*  315 */     this.execCount = 0;
/*  316 */     this.redirectCount = 0;
/*  317 */     this.targetAuthState = new AuthState();
/*  318 */     this.proxyAuthState = new AuthState();
/*  319 */     this.maxRedirects = this.params.getIntParameter("http.protocol.max-redirects", 100);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private RequestWrapper wrapRequest(HttpRequest request) throws ProtocolException {
/*  325 */     if (request instanceof HttpEntityEnclosingRequest) {
/*  326 */       return new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest)request);
/*      */     }
/*      */     
/*  329 */     return new RequestWrapper(request);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rewriteRequestURI(RequestWrapper request, HttpRoute route) throws ProtocolException {
/*      */     try {
/*  340 */       URI uri = request.getURI();
/*  341 */       if (route.getProxyHost() != null && !route.isTunnelled()) {
/*      */         
/*  343 */         if (!uri.isAbsolute()) {
/*  344 */           HttpHost target = route.getTargetHost();
/*  345 */           uri = URIUtils.rewriteURI(uri, target, true);
/*      */         } else {
/*  347 */           uri = URIUtils.rewriteURI(uri);
/*      */         }
/*      */       
/*      */       }
/*  351 */       else if (uri.isAbsolute()) {
/*  352 */         uri = URIUtils.rewriteURI(uri, null, true);
/*      */       } else {
/*  354 */         uri = URIUtils.rewriteURI(uri);
/*      */       } 
/*      */       
/*  357 */       request.setURI(uri);
/*      */     }
/*  359 */     catch (URISyntaxException ex) {
/*  360 */       throw new ProtocolException("Invalid URI: " + request.getRequestLine().getUri(), ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public HttpResponse execute(HttpHost targetHost, HttpRequest request, HttpContext context) throws HttpException, IOException {
/*  372 */     context.setAttribute("http.auth.target-scope", this.targetAuthState);
/*  373 */     context.setAttribute("http.auth.proxy-scope", this.proxyAuthState);
/*      */     
/*  375 */     HttpHost target = targetHost;
/*      */     
/*  377 */     HttpRequest orig = request;
/*  378 */     RequestWrapper origWrapper = wrapRequest(orig);
/*  379 */     origWrapper.setParams(this.params);
/*  380 */     HttpRoute origRoute = determineRoute(target, (HttpRequest)origWrapper, context);
/*      */     
/*  382 */     this.virtualHost = (HttpHost)origWrapper.getParams().getParameter("http.virtual-host");
/*      */ 
/*      */     
/*  385 */     if (this.virtualHost != null && this.virtualHost.getPort() == -1) {
/*  386 */       HttpHost host = (target != null) ? target : origRoute.getTargetHost();
/*  387 */       int port = host.getPort();
/*  388 */       if (port != -1) {
/*  389 */         this.virtualHost = new HttpHost(this.virtualHost.getHostName(), port, this.virtualHost.getSchemeName());
/*      */       }
/*      */     } 
/*      */     
/*  393 */     RoutedRequest roureq = new RoutedRequest(origWrapper, origRoute);
/*      */     
/*  395 */     boolean reuse = false;
/*  396 */     boolean done = false;
/*      */     try {
/*  398 */       HttpResponse response = null;
/*  399 */       while (!done) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  405 */         RequestWrapper wrapper = roureq.getRequest();
/*  406 */         HttpRoute route = roureq.getRoute();
/*  407 */         response = null;
/*      */ 
/*      */         
/*  410 */         Object userToken = context.getAttribute("http.user-token");
/*      */ 
/*      */         
/*  413 */         if (this.managedConn == null) {
/*  414 */           ClientConnectionRequest connRequest = this.connManager.requestConnection(route, userToken);
/*      */           
/*  416 */           if (orig instanceof AbortableHttpRequest) {
/*  417 */             ((AbortableHttpRequest)orig).setConnectionRequest(connRequest);
/*      */           }
/*      */           
/*  420 */           long timeout = HttpClientParams.getConnectionManagerTimeout(this.params);
/*      */           try {
/*  422 */             this.managedConn = connRequest.getConnection(timeout, TimeUnit.MILLISECONDS);
/*  423 */           } catch (InterruptedException interrupted) {
/*  424 */             Thread.currentThread().interrupt();
/*  425 */             throw new InterruptedIOException();
/*      */           } 
/*      */           
/*  428 */           if (HttpConnectionParams.isStaleCheckingEnabled(this.params))
/*      */           {
/*  430 */             if (this.managedConn.isOpen()) {
/*  431 */               this.log.debug("Stale connection check");
/*  432 */               if (this.managedConn.isStale()) {
/*  433 */                 this.log.debug("Stale connection detected");
/*  434 */                 this.managedConn.close();
/*      */               } 
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/*  440 */         if (orig instanceof AbortableHttpRequest) {
/*  441 */           ((AbortableHttpRequest)orig).setReleaseTrigger((ConnectionReleaseTrigger)this.managedConn);
/*      */         }
/*      */         
/*      */         try {
/*  445 */           tryConnect(roureq, context);
/*  446 */         } catch (TunnelRefusedException ex) {
/*  447 */           if (this.log.isDebugEnabled()) {
/*  448 */             this.log.debug(ex.getMessage());
/*      */           }
/*  450 */           response = ex.getResponse();
/*      */           
/*      */           break;
/*      */         } 
/*  454 */         String userinfo = wrapper.getURI().getUserInfo();
/*  455 */         if (userinfo != null) {
/*  456 */           this.targetAuthState.update((AuthScheme)new BasicScheme(), (Credentials)new UsernamePasswordCredentials(userinfo));
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*  461 */         if (this.virtualHost != null) {
/*  462 */           target = this.virtualHost;
/*      */         } else {
/*  464 */           URI requestURI = wrapper.getURI();
/*  465 */           if (requestURI.isAbsolute()) {
/*  466 */             target = URIUtils.extractHost(requestURI);
/*      */           }
/*      */         } 
/*  469 */         if (target == null) {
/*  470 */           target = route.getTargetHost();
/*      */         }
/*      */ 
/*      */         
/*  474 */         wrapper.resetHeaders();
/*      */         
/*  476 */         rewriteRequestURI(wrapper, route);
/*      */ 
/*      */         
/*  479 */         context.setAttribute("http.target_host", target);
/*  480 */         context.setAttribute("http.route", route);
/*  481 */         context.setAttribute("http.connection", this.managedConn);
/*      */ 
/*      */         
/*  484 */         this.requestExec.preProcess((HttpRequest)wrapper, this.httpProcessor, context);
/*      */         
/*  486 */         response = tryExecute(roureq, context);
/*  487 */         if (response == null) {
/*      */           continue;
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*  493 */         response.setParams(this.params);
/*  494 */         this.requestExec.postProcess(response, this.httpProcessor, context);
/*      */ 
/*      */ 
/*      */         
/*  498 */         reuse = this.reuseStrategy.keepAlive(response, context);
/*  499 */         if (reuse) {
/*      */           
/*  501 */           long duration = this.keepAliveStrategy.getKeepAliveDuration(response, context);
/*  502 */           if (this.log.isDebugEnabled()) {
/*      */             String s;
/*  504 */             if (duration > 0L) {
/*  505 */               s = "for " + duration + " " + TimeUnit.MILLISECONDS;
/*      */             } else {
/*  507 */               s = "indefinitely";
/*      */             } 
/*  509 */             this.log.debug("Connection can be kept alive " + s);
/*      */           } 
/*  511 */           this.managedConn.setIdleDuration(duration, TimeUnit.MILLISECONDS);
/*      */         } 
/*      */         
/*  514 */         RoutedRequest followup = handleResponse(roureq, response, context);
/*  515 */         if (followup == null) {
/*  516 */           done = true;
/*      */         } else {
/*  518 */           if (reuse) {
/*      */             
/*  520 */             HttpEntity entity = response.getEntity();
/*  521 */             EntityUtils.consume(entity);
/*      */ 
/*      */             
/*  524 */             this.managedConn.markReusable();
/*      */           } else {
/*  526 */             this.managedConn.close();
/*  527 */             if (this.proxyAuthState.getState().compareTo((Enum)AuthProtocolState.CHALLENGED) > 0 && this.proxyAuthState.getAuthScheme() != null && this.proxyAuthState.getAuthScheme().isConnectionBased()) {
/*      */ 
/*      */               
/*  530 */               this.log.debug("Resetting proxy auth state");
/*  531 */               this.proxyAuthState.reset();
/*      */             } 
/*  533 */             if (this.targetAuthState.getState().compareTo((Enum)AuthProtocolState.CHALLENGED) > 0 && this.targetAuthState.getAuthScheme() != null && this.targetAuthState.getAuthScheme().isConnectionBased()) {
/*      */ 
/*      */               
/*  536 */               this.log.debug("Resetting target auth state");
/*  537 */               this.targetAuthState.reset();
/*      */             } 
/*      */           } 
/*      */           
/*  541 */           if (!followup.getRoute().equals(roureq.getRoute())) {
/*  542 */             releaseConnection();
/*      */           }
/*  544 */           roureq = followup;
/*      */         } 
/*      */         
/*  547 */         if (this.managedConn != null) {
/*  548 */           if (userToken == null) {
/*  549 */             userToken = this.userTokenHandler.getUserToken(context);
/*  550 */             context.setAttribute("http.user-token", userToken);
/*      */           } 
/*  552 */           if (userToken != null) {
/*  553 */             this.managedConn.setState(userToken);
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  561 */       if (response == null || response.getEntity() == null || !response.getEntity().isStreaming()) {
/*      */ 
/*      */         
/*  564 */         if (reuse) {
/*  565 */           this.managedConn.markReusable();
/*      */         }
/*  567 */         releaseConnection();
/*      */       } else {
/*      */         
/*  570 */         HttpEntity entity = response.getEntity();
/*  571 */         BasicManagedEntity basicManagedEntity = new BasicManagedEntity(entity, this.managedConn, reuse);
/*  572 */         response.setEntity((HttpEntity)basicManagedEntity);
/*      */       } 
/*      */       
/*  575 */       return response;
/*      */     }
/*  577 */     catch (ConnectionShutdownException ex) {
/*  578 */       InterruptedIOException ioex = new InterruptedIOException("Connection has been shut down");
/*      */       
/*  580 */       ioex.initCause((Throwable)ex);
/*  581 */       throw ioex;
/*  582 */     } catch (HttpException ex) {
/*  583 */       abortConnection();
/*  584 */       throw ex;
/*  585 */     } catch (IOException ex) {
/*  586 */       abortConnection();
/*  587 */       throw ex;
/*  588 */     } catch (RuntimeException ex) {
/*  589 */       abortConnection();
/*  590 */       throw ex;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void tryConnect(RoutedRequest req, HttpContext context) throws HttpException, IOException {
/*  600 */     HttpRoute route = req.getRoute();
/*  601 */     RequestWrapper requestWrapper = req.getRequest();
/*      */     
/*  603 */     int connectCount = 0;
/*      */     while (true) {
/*  605 */       context.setAttribute("http.request", requestWrapper);
/*      */       
/*  607 */       connectCount++;
/*      */       try {
/*  609 */         if (!this.managedConn.isOpen()) {
/*  610 */           this.managedConn.open(route, context, this.params);
/*      */         } else {
/*  612 */           this.managedConn.setSocketTimeout(HttpConnectionParams.getSoTimeout(this.params));
/*      */         } 
/*  614 */         establishRoute(route, context);
/*      */       }
/*  616 */       catch (IOException ex) {
/*      */         try {
/*  618 */           this.managedConn.close();
/*  619 */         } catch (IOException ignore) {}
/*      */         
/*  621 */         if (this.retryHandler.retryRequest(ex, connectCount, context)) {
/*  622 */           if (this.log.isInfoEnabled()) {
/*  623 */             this.log.info("I/O exception (" + ex.getClass().getName() + ") caught when connecting to " + route + ": " + ex.getMessage());
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  628 */             if (this.log.isDebugEnabled()) {
/*  629 */               this.log.debug(ex.getMessage(), ex);
/*      */             }
/*  631 */             this.log.info("Retrying connect to " + route);
/*      */           }  continue;
/*      */         } 
/*  634 */         throw ex;
/*      */       } 
/*      */       break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private HttpResponse tryExecute(RoutedRequest req, HttpContext context) throws HttpException, IOException {
/*  645 */     RequestWrapper wrapper = req.getRequest();
/*  646 */     HttpRoute route = req.getRoute();
/*  647 */     HttpResponse response = null;
/*      */     
/*  649 */     Exception retryReason = null;
/*      */     
/*      */     while (true) {
/*  652 */       this.execCount++;
/*      */       
/*  654 */       wrapper.incrementExecCount();
/*  655 */       if (!wrapper.isRepeatable()) {
/*  656 */         this.log.debug("Cannot retry non-repeatable request");
/*  657 */         if (retryReason != null) {
/*  658 */           throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.  The cause lists the reason the original request failed.", retryReason);
/*      */         }
/*      */ 
/*      */         
/*  662 */         throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.");
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/*  668 */         if (!this.managedConn.isOpen())
/*      */         {
/*      */           
/*  671 */           if (!route.isTunnelled()) {
/*  672 */             this.log.debug("Reopening the direct connection.");
/*  673 */             this.managedConn.open(route, context, this.params);
/*      */           } else {
/*      */             
/*  676 */             this.log.debug("Proxied connection. Need to start over.");
/*      */             
/*      */             break;
/*      */           } 
/*      */         }
/*  681 */         if (this.log.isDebugEnabled()) {
/*  682 */           this.log.debug("Attempt " + this.execCount + " to execute request");
/*      */         }
/*  684 */         response = this.requestExec.execute((HttpRequest)wrapper, (HttpClientConnection)this.managedConn, context);
/*      */       
/*      */       }
/*  687 */       catch (IOException ex) {
/*  688 */         this.log.debug("Closing the connection.");
/*      */         try {
/*  690 */           this.managedConn.close();
/*  691 */         } catch (IOException ignore) {}
/*      */         
/*  693 */         if (this.retryHandler.retryRequest(ex, wrapper.getExecCount(), context)) {
/*  694 */           if (this.log.isInfoEnabled()) {
/*  695 */             this.log.info("I/O exception (" + ex.getClass().getName() + ") caught when processing request to " + route + ": " + ex.getMessage());
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  701 */           if (this.log.isDebugEnabled()) {
/*  702 */             this.log.debug(ex.getMessage(), ex);
/*      */           }
/*  704 */           if (this.log.isInfoEnabled()) {
/*  705 */             this.log.info("Retrying request to " + route);
/*      */           }
/*  707 */           retryReason = ex; continue;
/*      */         } 
/*  709 */         if (ex instanceof NoHttpResponseException) {
/*  710 */           NoHttpResponseException updatedex = new NoHttpResponseException(route.getTargetHost().toHostString() + " failed to respond");
/*      */           
/*  712 */           updatedex.setStackTrace(ex.getStackTrace());
/*  713 */           throw updatedex;
/*      */         } 
/*  715 */         throw ex;
/*      */       } 
/*      */       
/*      */       break;
/*      */     } 
/*  720 */     return response;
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
/*      */   protected void releaseConnection() {
/*      */     try {
/*  733 */       this.managedConn.releaseConnection();
/*  734 */     } catch (IOException ignored) {
/*  735 */       this.log.debug("IOException releasing connection", ignored);
/*      */     } 
/*  737 */     this.managedConn = null;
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
/*      */   protected HttpRoute determineRoute(HttpHost targetHost, HttpRequest request, HttpContext context) throws HttpException {
/*  761 */     return this.routePlanner.determineRoute((targetHost != null) ? targetHost : (HttpHost)request.getParams().getParameter("http.default-host"), request, context);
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
/*      */   protected void establishRoute(HttpRoute route, HttpContext context) throws HttpException, IOException {
/*      */     int step;
/*  780 */     BasicRouteDirector basicRouteDirector = new BasicRouteDirector(); do {
/*      */       boolean secure; int hop;
/*      */       boolean bool1;
/*  783 */       HttpRoute fact = this.managedConn.getRoute();
/*  784 */       step = basicRouteDirector.nextStep((RouteInfo)route, (RouteInfo)fact);
/*      */       
/*  786 */       switch (step) {
/*      */         
/*      */         case 1:
/*      */         case 2:
/*  790 */           this.managedConn.open(route, context, this.params);
/*      */           break;
/*      */         
/*      */         case 3:
/*  794 */           secure = createTunnelToTarget(route, context);
/*  795 */           this.log.debug("Tunnel to target created.");
/*  796 */           this.managedConn.tunnelTarget(secure, this.params);
/*      */           break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         case 4:
/*  804 */           hop = fact.getHopCount() - 1;
/*  805 */           bool1 = createTunnelToProxy(route, hop, context);
/*  806 */           this.log.debug("Tunnel to proxy created.");
/*  807 */           this.managedConn.tunnelProxy(route.getHopTarget(hop), bool1, this.params);
/*      */           break;
/*      */ 
/*      */ 
/*      */         
/*      */         case 5:
/*  813 */           this.managedConn.layerProtocol(context, this.params);
/*      */           break;
/*      */         
/*      */         case -1:
/*  817 */           throw new HttpException("Unable to establish route: planned = " + route + "; current = " + fact);
/*      */         
/*      */         case 0:
/*      */           break;
/*      */         
/*      */         default:
/*  823 */           throw new IllegalStateException("Unknown step indicator " + step + " from RouteDirector.");
/*      */       } 
/*      */ 
/*      */     
/*  827 */     } while (step > 0);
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
/*      */   protected boolean createTunnelToTarget(HttpRoute route, HttpContext context) throws HttpException, IOException {
/*  855 */     HttpHost proxy = route.getProxyHost();
/*  856 */     HttpHost target = route.getTargetHost();
/*  857 */     HttpResponse response = null;
/*      */     
/*      */     while (true) {
/*  860 */       if (!this.managedConn.isOpen()) {
/*  861 */         this.managedConn.open(route, context, this.params);
/*      */       }
/*      */       
/*  864 */       HttpRequest connect = createConnectRequest(route, context);
/*  865 */       connect.setParams(this.params);
/*      */ 
/*      */       
/*  868 */       context.setAttribute("http.target_host", target);
/*  869 */       context.setAttribute("http.route", route);
/*  870 */       context.setAttribute("http.proxy_host", proxy);
/*  871 */       context.setAttribute("http.connection", this.managedConn);
/*  872 */       context.setAttribute("http.request", connect);
/*      */       
/*  874 */       this.requestExec.preProcess(connect, this.httpProcessor, context);
/*      */       
/*  876 */       response = this.requestExec.execute(connect, (HttpClientConnection)this.managedConn, context);
/*      */       
/*  878 */       response.setParams(this.params);
/*  879 */       this.requestExec.postProcess(response, this.httpProcessor, context);
/*      */       
/*  881 */       int i = response.getStatusLine().getStatusCode();
/*  882 */       if (i < 200) {
/*  883 */         throw new HttpException("Unexpected response to CONNECT request: " + response.getStatusLine());
/*      */       }
/*      */ 
/*      */       
/*  887 */       if (HttpClientParams.isAuthenticating(this.params)) {
/*  888 */         if (this.authenticator.isAuthenticationRequested(proxy, response, this.proxyAuthStrategy, this.proxyAuthState, context))
/*      */         {
/*  890 */           if (this.authenticator.authenticate(proxy, response, this.proxyAuthStrategy, this.proxyAuthState, context)) {
/*      */ 
/*      */             
/*  893 */             if (this.reuseStrategy.keepAlive(response, context)) {
/*  894 */               this.log.debug("Connection kept alive");
/*      */               
/*  896 */               HttpEntity entity = response.getEntity();
/*  897 */               EntityUtils.consume(entity); continue;
/*      */             } 
/*  899 */             this.managedConn.close();
/*      */ 
/*      */             
/*      */             continue;
/*      */           } 
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  910 */     int status = response.getStatusLine().getStatusCode();
/*      */     
/*  912 */     if (status > 299) {
/*      */ 
/*      */       
/*  915 */       HttpEntity entity = response.getEntity();
/*  916 */       if (entity != null) {
/*  917 */         response.setEntity((HttpEntity)new BufferedHttpEntity(entity));
/*      */       }
/*      */       
/*  920 */       this.managedConn.close();
/*  921 */       throw new TunnelRefusedException("CONNECT refused by proxy: " + response.getStatusLine(), response);
/*      */     } 
/*      */ 
/*      */     
/*  925 */     this.managedConn.markReusable();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  931 */     return false;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean createTunnelToProxy(HttpRoute route, int hop, HttpContext context) throws HttpException, IOException {
/*  967 */     throw new HttpException("Proxy chains are not supported.");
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
/*      */   protected HttpRequest createConnectRequest(HttpRoute route, HttpContext context) {
/*  987 */     HttpHost target = route.getTargetHost();
/*      */     
/*  989 */     String host = target.getHostName();
/*  990 */     int port = target.getPort();
/*  991 */     if (port < 0) {
/*  992 */       Scheme scheme = this.connManager.getSchemeRegistry().getScheme(target.getSchemeName());
/*      */       
/*  994 */       port = scheme.getDefaultPort();
/*      */     } 
/*      */     
/*  997 */     StringBuilder buffer = new StringBuilder(host.length() + 6);
/*  998 */     buffer.append(host);
/*  999 */     buffer.append(':');
/* 1000 */     buffer.append(Integer.toString(port));
/*      */     
/* 1002 */     String authority = buffer.toString();
/* 1003 */     ProtocolVersion ver = HttpProtocolParams.getVersion(this.params);
/* 1004 */     return (HttpRequest)new BasicHttpRequest("CONNECT", authority, ver);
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
/*      */   protected RoutedRequest handleResponse(RoutedRequest roureq, HttpResponse response, HttpContext context) throws HttpException, IOException {
/* 1029 */     HttpRoute route = roureq.getRoute();
/* 1030 */     RequestWrapper request = roureq.getRequest();
/*      */     
/* 1032 */     HttpParams params = request.getParams();
/*      */     
/* 1034 */     if (HttpClientParams.isAuthenticating(params)) {
/* 1035 */       HttpHost target = (HttpHost)context.getAttribute("http.target_host");
/* 1036 */       if (target == null) {
/* 1037 */         target = route.getTargetHost();
/*      */       }
/* 1039 */       if (target.getPort() < 0) {
/* 1040 */         Scheme scheme = this.connManager.getSchemeRegistry().getScheme(target);
/* 1041 */         target = new HttpHost(target.getHostName(), scheme.getDefaultPort(), target.getSchemeName());
/*      */       } 
/*      */       
/* 1044 */       boolean targetAuthRequested = this.authenticator.isAuthenticationRequested(target, response, this.targetAuthStrategy, this.targetAuthState, context);
/*      */ 
/*      */       
/* 1047 */       HttpHost proxy = route.getProxyHost();
/*      */       
/* 1049 */       if (proxy == null) {
/* 1050 */         proxy = route.getTargetHost();
/*      */       }
/* 1052 */       boolean proxyAuthRequested = this.authenticator.isAuthenticationRequested(proxy, response, this.proxyAuthStrategy, this.proxyAuthState, context);
/*      */ 
/*      */       
/* 1055 */       if (targetAuthRequested && 
/* 1056 */         this.authenticator.authenticate(target, response, this.targetAuthStrategy, this.targetAuthState, context))
/*      */       {
/*      */         
/* 1059 */         return roureq;
/*      */       }
/*      */       
/* 1062 */       if (proxyAuthRequested && 
/* 1063 */         this.authenticator.authenticate(proxy, response, this.proxyAuthStrategy, this.proxyAuthState, context))
/*      */       {
/*      */         
/* 1066 */         return roureq;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1071 */     if (HttpClientParams.isRedirecting(params) && this.redirectStrategy.isRedirected((HttpRequest)request, response, context)) {
/*      */ 
/*      */       
/* 1074 */       if (this.redirectCount >= this.maxRedirects) {
/* 1075 */         throw new RedirectException("Maximum redirects (" + this.maxRedirects + ") exceeded");
/*      */       }
/*      */       
/* 1078 */       this.redirectCount++;
/*      */ 
/*      */       
/* 1081 */       this.virtualHost = null;
/*      */       
/* 1083 */       HttpUriRequest redirect = this.redirectStrategy.getRedirect((HttpRequest)request, response, context);
/* 1084 */       HttpRequest orig = request.getOriginal();
/* 1085 */       redirect.setHeaders(orig.getAllHeaders());
/*      */       
/* 1087 */       URI uri = redirect.getURI();
/* 1088 */       HttpHost newTarget = URIUtils.extractHost(uri);
/* 1089 */       if (newTarget == null) {
/* 1090 */         throw new ProtocolException("Redirect URI does not specify a valid host name: " + uri);
/*      */       }
/*      */ 
/*      */       
/* 1094 */       if (!route.getTargetHost().equals(newTarget)) {
/* 1095 */         this.log.debug("Resetting target auth state");
/* 1096 */         this.targetAuthState.reset();
/* 1097 */         AuthScheme authScheme = this.proxyAuthState.getAuthScheme();
/* 1098 */         if (authScheme != null && authScheme.isConnectionBased()) {
/* 1099 */           this.log.debug("Resetting proxy auth state");
/* 1100 */           this.proxyAuthState.reset();
/*      */         } 
/*      */       } 
/*      */       
/* 1104 */       RequestWrapper wrapper = wrapRequest((HttpRequest)redirect);
/* 1105 */       wrapper.setParams(params);
/*      */       
/* 1107 */       HttpRoute newRoute = determineRoute(newTarget, (HttpRequest)wrapper, context);
/* 1108 */       RoutedRequest newRequest = new RoutedRequest(wrapper, newRoute);
/*      */       
/* 1110 */       if (this.log.isDebugEnabled()) {
/* 1111 */         this.log.debug("Redirecting to '" + uri + "' via " + newRoute);
/*      */       }
/*      */       
/* 1114 */       return newRequest;
/*      */     } 
/*      */     
/* 1117 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void abortConnection() {
/* 1127 */     ManagedClientConnection mcc = this.managedConn;
/* 1128 */     if (mcc != null) {
/*      */ 
/*      */       
/* 1131 */       this.managedConn = null;
/*      */       try {
/* 1133 */         mcc.abortConnection();
/* 1134 */       } catch (IOException ex) {
/* 1135 */         if (this.log.isDebugEnabled()) {
/* 1136 */           this.log.debug(ex.getMessage(), ex);
/*      */         }
/*      */       } 
/*      */       
/*      */       try {
/* 1141 */         mcc.releaseConnection();
/* 1142 */       } catch (IOException ignored) {
/* 1143 */         this.log.debug("Error releasing connection", ignored);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\DefaultRequestDirector.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */