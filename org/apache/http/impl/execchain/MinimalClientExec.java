/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InterruptedIOException;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.ConnectionReuseStrategy;
/*     */ import org.apache.http.HttpClientConnection;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpRequestInterceptor;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.ProtocolException;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpExecutionAware;
/*     */ import org.apache.http.client.methods.HttpRequestWrapper;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.client.protocol.RequestClientConnControl;
/*     */ import org.apache.http.client.utils.URIUtils;
/*     */ import org.apache.http.concurrent.Cancellable;
/*     */ import org.apache.http.conn.ConnectionKeepAliveStrategy;
/*     */ import org.apache.http.conn.ConnectionRequest;
/*     */ import org.apache.http.conn.HttpClientConnectionManager;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.impl.conn.ConnectionShutdownException;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.protocol.HttpProcessor;
/*     */ import org.apache.http.protocol.HttpRequestExecutor;
/*     */ import org.apache.http.protocol.ImmutableHttpProcessor;
/*     */ import org.apache.http.protocol.RequestContent;
/*     */ import org.apache.http.protocol.RequestTargetHost;
/*     */ import org.apache.http.protocol.RequestUserAgent;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.VersionInfo;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */ public class MinimalClientExec
/*     */   implements ClientExecChain
/*     */ {
/*  84 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final HttpRequestExecutor requestExecutor;
/*     */   
/*     */   private final HttpClientConnectionManager connManager;
/*     */   
/*     */   private final ConnectionReuseStrategy reuseStrategy;
/*     */   
/*     */   private final ConnectionKeepAliveStrategy keepAliveStrategy;
/*     */   
/*     */   private final HttpProcessor httpProcessor;
/*     */   
/*     */   public MinimalClientExec(HttpRequestExecutor requestExecutor, HttpClientConnectionManager connManager, ConnectionReuseStrategy reuseStrategy, ConnectionKeepAliveStrategy keepAliveStrategy) {
/*  97 */     Args.notNull(requestExecutor, "HTTP request executor");
/*  98 */     Args.notNull(connManager, "Client connection manager");
/*  99 */     Args.notNull(reuseStrategy, "Connection reuse strategy");
/* 100 */     Args.notNull(keepAliveStrategy, "Connection keep alive strategy");
/* 101 */     this.httpProcessor = (HttpProcessor)new ImmutableHttpProcessor(new HttpRequestInterceptor[] { (HttpRequestInterceptor)new RequestContent(), (HttpRequestInterceptor)new RequestTargetHost(), (HttpRequestInterceptor)new RequestClientConnControl(), (HttpRequestInterceptor)new RequestUserAgent(VersionInfo.getUserAgent("Apache-HttpClient", "org.apache.http.client", getClass())) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     this.requestExecutor = requestExecutor;
/* 108 */     this.connManager = connManager;
/* 109 */     this.reuseStrategy = reuseStrategy;
/* 110 */     this.keepAliveStrategy = keepAliveStrategy;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static void rewriteRequestURI(HttpRequestWrapper request, HttpRoute route) throws ProtocolException {
/*     */     try {
/* 117 */       URI uri = request.getURI();
/* 118 */       if (uri != null) {
/*     */         
/* 120 */         if (uri.isAbsolute()) {
/* 121 */           uri = URIUtils.rewriteURI(uri, null, true);
/*     */         } else {
/* 123 */           uri = URIUtils.rewriteURI(uri);
/*     */         } 
/* 125 */         request.setURI(uri);
/*     */       } 
/* 127 */     } catch (URISyntaxException ex) {
/* 128 */       throw new ProtocolException("Invalid URI: " + request.getRequestLine().getUri(), ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CloseableHttpResponse execute(HttpRoute route, HttpRequestWrapper request, HttpClientContext context, HttpExecutionAware execAware) throws IOException, HttpException {
/*     */     HttpClientConnection managedConn;
/* 138 */     Args.notNull(route, "HTTP route");
/* 139 */     Args.notNull(request, "HTTP request");
/* 140 */     Args.notNull(context, "HTTP context");
/*     */     
/* 142 */     rewriteRequestURI(request, route);
/*     */     
/* 144 */     ConnectionRequest connRequest = this.connManager.requestConnection(route, null);
/* 145 */     if (execAware != null) {
/* 146 */       if (execAware.isAborted()) {
/* 147 */         connRequest.cancel();
/* 148 */         throw new RequestAbortedException("Request aborted");
/*     */       } 
/* 150 */       execAware.setCancellable((Cancellable)connRequest);
/*     */     } 
/*     */ 
/*     */     
/* 154 */     RequestConfig config = context.getRequestConfig();
/*     */ 
/*     */     
/*     */     try {
/* 158 */       int timeout = config.getConnectionRequestTimeout();
/* 159 */       managedConn = connRequest.get((timeout > 0) ? timeout : 0L, TimeUnit.MILLISECONDS);
/* 160 */     } catch (InterruptedException interrupted) {
/* 161 */       Thread.currentThread().interrupt();
/* 162 */       throw new RequestAbortedException("Request aborted", interrupted);
/* 163 */     } catch (ExecutionException ex) {
/* 164 */       Throwable cause = ex.getCause();
/* 165 */       if (cause == null) {
/* 166 */         cause = ex;
/*     */       }
/* 168 */       throw new RequestAbortedException("Request execution failed", cause);
/*     */     } 
/*     */     
/* 171 */     ConnectionHolder releaseTrigger = new ConnectionHolder(this.log, this.connManager, managedConn);
/*     */     try {
/* 173 */       if (execAware != null) {
/* 174 */         if (execAware.isAborted()) {
/* 175 */           releaseTrigger.close();
/* 176 */           throw new RequestAbortedException("Request aborted");
/*     */         } 
/* 178 */         execAware.setCancellable(releaseTrigger);
/*     */       } 
/*     */ 
/*     */       
/* 182 */       if (!managedConn.isOpen()) {
/* 183 */         int i = config.getConnectTimeout();
/* 184 */         this.connManager.connect(managedConn, route, (i > 0) ? i : 0, (HttpContext)context);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 189 */         this.connManager.routeComplete(managedConn, route, (HttpContext)context);
/*     */       } 
/* 191 */       int timeout = config.getSocketTimeout();
/* 192 */       if (timeout >= 0) {
/* 193 */         managedConn.setSocketTimeout(timeout);
/*     */       }
/*     */       
/* 196 */       HttpHost target = null;
/* 197 */       HttpRequest original = request.getOriginal();
/* 198 */       if (original instanceof HttpUriRequest) {
/* 199 */         URI uri = ((HttpUriRequest)original).getURI();
/* 200 */         if (uri.isAbsolute()) {
/* 201 */           target = new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
/*     */         }
/*     */       } 
/* 204 */       if (target == null) {
/* 205 */         target = route.getTargetHost();
/*     */       }
/*     */       
/* 208 */       context.setAttribute("http.target_host", target);
/* 209 */       context.setAttribute("http.request", request);
/* 210 */       context.setAttribute("http.connection", managedConn);
/* 211 */       context.setAttribute("http.route", route);
/*     */       
/* 213 */       this.httpProcessor.process((HttpRequest)request, (HttpContext)context);
/* 214 */       HttpResponse response = this.requestExecutor.execute((HttpRequest)request, managedConn, (HttpContext)context);
/* 215 */       this.httpProcessor.process(response, (HttpContext)context);
/*     */ 
/*     */       
/* 218 */       if (this.reuseStrategy.keepAlive(response, (HttpContext)context)) {
/*     */         
/* 220 */         long duration = this.keepAliveStrategy.getKeepAliveDuration(response, (HttpContext)context);
/* 221 */         releaseTrigger.setValidFor(duration, TimeUnit.MILLISECONDS);
/* 222 */         releaseTrigger.markReusable();
/*     */       } else {
/* 224 */         releaseTrigger.markNonReusable();
/*     */       } 
/*     */ 
/*     */       
/* 228 */       HttpEntity entity = response.getEntity();
/* 229 */       if (entity == null || !entity.isStreaming()) {
/*     */         
/* 231 */         releaseTrigger.releaseConnection();
/* 232 */         return new HttpResponseProxy(response, null);
/*     */       } 
/* 234 */       return new HttpResponseProxy(response, releaseTrigger);
/*     */     }
/* 236 */     catch (ConnectionShutdownException ex) {
/* 237 */       InterruptedIOException ioex = new InterruptedIOException("Connection has been shut down");
/*     */       
/* 239 */       ioex.initCause((Throwable)ex);
/* 240 */       throw ioex;
/* 241 */     } catch (HttpException ex) {
/* 242 */       releaseTrigger.abortConnection();
/* 243 */       throw ex;
/* 244 */     } catch (IOException ex) {
/* 245 */       releaseTrigger.abortConnection();
/* 246 */       throw ex;
/* 247 */     } catch (RuntimeException ex) {
/* 248 */       releaseTrigger.abortConnection();
/* 249 */       throw ex;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\MinimalClientExec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */