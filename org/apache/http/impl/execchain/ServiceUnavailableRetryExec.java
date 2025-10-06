/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InterruptedIOException;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.ServiceUnavailableRetryStrategy;
/*     */ import org.apache.http.client.methods.CloseableHttpResponse;
/*     */ import org.apache.http.client.methods.HttpExecutionAware;
/*     */ import org.apache.http.client.methods.HttpRequestWrapper;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.protocol.HttpContext;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
/*     */ public class ServiceUnavailableRetryExec
/*     */   implements ClientExecChain
/*     */ {
/*  62 */   private final Log log = LogFactory.getLog(getClass());
/*     */ 
/*     */   
/*     */   private final ClientExecChain requestExecutor;
/*     */   
/*     */   private final ServiceUnavailableRetryStrategy retryStrategy;
/*     */ 
/*     */   
/*     */   public ServiceUnavailableRetryExec(ClientExecChain requestExecutor, ServiceUnavailableRetryStrategy retryStrategy) {
/*  71 */     Args.notNull(requestExecutor, "HTTP request executor");
/*  72 */     Args.notNull(retryStrategy, "Retry strategy");
/*  73 */     this.requestExecutor = requestExecutor;
/*  74 */     this.retryStrategy = retryStrategy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CloseableHttpResponse execute(HttpRoute route, HttpRequestWrapper request, HttpClientContext context, HttpExecutionAware execAware) throws IOException, HttpException {
/*  83 */     Header[] origheaders = request.getAllHeaders();
/*  84 */     for (int c = 1;; c++) {
/*  85 */       CloseableHttpResponse response = this.requestExecutor.execute(route, request, context, execAware);
/*     */       
/*     */       try {
/*  88 */         if (this.retryStrategy.retryRequest((HttpResponse)response, c, (HttpContext)context)) {
/*  89 */           response.close();
/*  90 */           long nextInterval = this.retryStrategy.getRetryInterval();
/*  91 */           if (nextInterval > 0L) {
/*     */             try {
/*  93 */               this.log.trace("Wait for " + nextInterval);
/*  94 */               Thread.sleep(nextInterval);
/*  95 */             } catch (InterruptedException e) {
/*  96 */               Thread.currentThread().interrupt();
/*  97 */               throw new InterruptedIOException();
/*     */             } 
/*     */           }
/* 100 */           request.setHeaders(origheaders);
/*     */         } else {
/* 102 */           return response;
/*     */         } 
/* 104 */       } catch (RuntimeException ex) {
/* 105 */         response.close();
/* 106 */         throw ex;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\ServiceUnavailableRetryExec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */