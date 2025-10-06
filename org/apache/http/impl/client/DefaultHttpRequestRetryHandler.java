/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InterruptedIOException;
/*     */ import java.net.ConnectException;
/*     */ import java.net.UnknownHostException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import javax.net.ssl.SSLException;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.HttpRequestRetryHandler;
/*     */ import org.apache.http.client.methods.HttpUriRequest;
/*     */ import org.apache.http.client.protocol.HttpClientContext;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public class DefaultHttpRequestRetryHandler
/*     */   implements HttpRequestRetryHandler
/*     */ {
/*  59 */   public static final DefaultHttpRequestRetryHandler INSTANCE = new DefaultHttpRequestRetryHandler();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final int retryCount;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final boolean requestSentRetryEnabled;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Set<Class<? extends IOException>> nonRetriableClasses;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefaultHttpRequestRetryHandler(int retryCount, boolean requestSentRetryEnabled, Collection<Class<? extends IOException>> clazzes) {
/*  82 */     this.retryCount = retryCount;
/*  83 */     this.requestSentRetryEnabled = requestSentRetryEnabled;
/*  84 */     this.nonRetriableClasses = new HashSet<Class<? extends IOException>>();
/*  85 */     for (Class<? extends IOException> clazz : clazzes) {
/*  86 */       this.nonRetriableClasses.add(clazz);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DefaultHttpRequestRetryHandler(int retryCount, boolean requestSentRetryEnabled) {
/* 104 */     this(retryCount, requestSentRetryEnabled, Arrays.asList((Class<? extends IOException>[])new Class[] { InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class }));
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
/*     */   public DefaultHttpRequestRetryHandler() {
/* 122 */     this(3, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean retryRequest(IOException exception, int executionCount, HttpContext context) {
/* 133 */     Args.notNull(exception, "Exception parameter");
/* 134 */     Args.notNull(context, "HTTP context");
/* 135 */     if (executionCount > this.retryCount)
/*     */     {
/* 137 */       return false;
/*     */     }
/* 139 */     if (this.nonRetriableClasses.contains(exception.getClass())) {
/* 140 */       return false;
/*     */     }
/* 142 */     for (Class<? extends IOException> rejectException : this.nonRetriableClasses) {
/* 143 */       if (rejectException.isInstance(exception)) {
/* 144 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 148 */     HttpClientContext clientContext = HttpClientContext.adapt(context);
/* 149 */     HttpRequest request = clientContext.getRequest();
/*     */     
/* 151 */     if (requestIsAborted(request)) {
/* 152 */       return false;
/*     */     }
/*     */     
/* 155 */     if (handleAsIdempotent(request))
/*     */     {
/* 157 */       return true;
/*     */     }
/*     */     
/* 160 */     if (!clientContext.isRequestSent() || this.requestSentRetryEnabled)
/*     */     {
/*     */       
/* 163 */       return true;
/*     */     }
/*     */     
/* 166 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRequestSentRetryEnabled() {
/* 174 */     return this.requestSentRetryEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRetryCount() {
/* 181 */     return this.retryCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean handleAsIdempotent(HttpRequest request) {
/* 188 */     return !(request instanceof org.apache.http.HttpEntityEnclosingRequest);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected boolean requestIsAborted(HttpRequest request) {
/* 198 */     HttpRequest req = request;
/* 199 */     if (request instanceof RequestWrapper) {
/* 200 */       req = ((RequestWrapper)request).getOriginal();
/*     */     }
/* 202 */     return (req instanceof HttpUriRequest && ((HttpUriRequest)req).isAborted());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\DefaultHttpRequestRetryHandler.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */