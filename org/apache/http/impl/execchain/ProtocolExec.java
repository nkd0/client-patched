/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.ProtocolException;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.auth.AuthScope;
/*     */ import org.apache.http.auth.Credentials;
/*     */ import org.apache.http.auth.UsernamePasswordCredentials;
/*     */ import org.apache.http.client.CredentialsProvider;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpExecutionAware;
/*     */ import org.apache.http.client.methods.HttpRequestWrapper;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.client.utils.URIUtils;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.conn.routing.RouteInfo;
/*     */ import org.apache.http.impl.client.BasicCredentialsProvider;
/*     */ import org.apache.http.params.HttpParams;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.protocol.HttpProcessor;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
/*     */ public class ProtocolExec
/*     */   implements ClientExecChain
/*     */ {
/*  77 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final ClientExecChain requestExecutor;
/*     */   private final HttpProcessor httpProcessor;
/*     */   
/*     */   public ProtocolExec(ClientExecChain requestExecutor, HttpProcessor httpProcessor) {
/*  83 */     Args.notNull(requestExecutor, "HTTP client request executor");
/*  84 */     Args.notNull(httpProcessor, "HTTP protocol processor");
/*  85 */     this.requestExecutor = requestExecutor;
/*  86 */     this.httpProcessor = httpProcessor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void rewriteRequestURI(HttpRequestWrapper request, HttpRoute route) throws ProtocolException {
/*  92 */     URI uri = request.getURI();
/*  93 */     if (uri != null) {
/*     */       try {
/*  95 */         request.setURI(URIUtils.rewriteURIForRoute(uri, (RouteInfo)route));
/*  96 */       } catch (URISyntaxException ex) {
/*  97 */         throw new ProtocolException("Invalid URI: " + uri, ex);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CloseableHttpResponse execute(HttpRoute route, HttpRequestWrapper request, HttpClientContext context, HttpExecutionAware execAware) throws IOException, HttpException {
/* 109 */     Args.notNull(route, "HTTP route");
/* 110 */     Args.notNull(request, "HTTP request");
/* 111 */     Args.notNull(context, "HTTP context");
/*     */     
/* 113 */     HttpRequest original = request.getOriginal();
/* 114 */     URI uri = null;
/* 115 */     if (original instanceof HttpUriRequest) {
/* 116 */       uri = ((HttpUriRequest)original).getURI();
/*     */     } else {
/* 118 */       String uriString = original.getRequestLine().getUri();
/*     */       try {
/* 120 */         uri = URI.create(uriString);
/* 121 */       } catch (IllegalArgumentException ex) {
/* 122 */         if (this.log.isDebugEnabled()) {
/* 123 */           this.log.debug("Unable to parse '" + uriString + "' as a valid URI; " + "request URI and Host header may be inconsistent", ex);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 129 */     request.setURI(uri);
/*     */ 
/*     */     
/* 132 */     rewriteRequestURI(request, route);
/*     */     
/* 134 */     HttpParams params = request.getParams();
/* 135 */     HttpHost virtualHost = (HttpHost)params.getParameter("http.virtual-host");
/*     */     
/* 137 */     if (virtualHost != null && virtualHost.getPort() == -1) {
/* 138 */       int port = route.getTargetHost().getPort();
/* 139 */       if (port != -1) {
/* 140 */         virtualHost = new HttpHost(virtualHost.getHostName(), port, virtualHost.getSchemeName());
/*     */       }
/*     */       
/* 143 */       if (this.log.isDebugEnabled()) {
/* 144 */         this.log.debug("Using virtual host" + virtualHost);
/*     */       }
/*     */     } 
/*     */     
/* 148 */     HttpHost target = null;
/* 149 */     if (virtualHost != null) {
/* 150 */       target = virtualHost;
/*     */     }
/* 152 */     else if (uri != null && uri.isAbsolute() && uri.getHost() != null) {
/* 153 */       target = new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
/*     */     } 
/*     */     
/* 156 */     if (target == null) {
/* 157 */       target = request.getTarget();
/*     */     }
/* 159 */     if (target == null) {
/* 160 */       target = route.getTargetHost();
/*     */     }
/*     */ 
/*     */     
/* 164 */     if (uri != null) {
/* 165 */       String userinfo = uri.getUserInfo();
/* 166 */       if (userinfo != null) {
/* 167 */         BasicCredentialsProvider basicCredentialsProvider; CredentialsProvider credsProvider = context.getCredentialsProvider();
/* 168 */         if (credsProvider == null) {
/* 169 */           basicCredentialsProvider = new BasicCredentialsProvider();
/* 170 */           context.setCredentialsProvider((CredentialsProvider)basicCredentialsProvider);
/*     */         } 
/* 172 */         basicCredentialsProvider.setCredentials(new AuthScope(target), (Credentials)new UsernamePasswordCredentials(userinfo));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 179 */     context.setAttribute("http.target_host", target);
/* 180 */     context.setAttribute("http.route", route);
/* 181 */     context.setAttribute("http.request", request);
/*     */     
/* 183 */     this.httpProcessor.process((HttpRequest)request, (HttpContext)context);
/*     */     
/* 185 */     CloseableHttpResponse response = this.requestExecutor.execute(route, request, context, execAware);
/*     */ 
/*     */     
/*     */     try {
/* 189 */       context.setAttribute("http.response", response);
/* 190 */       this.httpProcessor.process((HttpResponse)response, (HttpContext)context);
/* 191 */       return response;
/* 192 */     } catch (RuntimeException ex) {
/* 193 */       response.close();
/* 194 */       throw ex;
/* 195 */     } catch (IOException ex) {
/* 196 */       response.close();
/* 197 */       throw ex;
/* 198 */     } catch (HttpException ex) {
/* 199 */       response.close();
/* 200 */       throw ex;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\ProtocolExec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */