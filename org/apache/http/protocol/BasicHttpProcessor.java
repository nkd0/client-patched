/*     */ package org.apache.http.protocol;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpRequestInterceptor;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.HttpResponseInterceptor;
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
/*     */ @Deprecated
/*     */ public final class BasicHttpProcessor
/*     */   implements HttpProcessor, HttpRequestInterceptorList, HttpResponseInterceptorList, Cloneable
/*     */ {
/*  57 */   protected final List<HttpRequestInterceptor> requestInterceptors = new ArrayList<HttpRequestInterceptor>();
/*  58 */   protected final List<HttpResponseInterceptor> responseInterceptors = new ArrayList<HttpResponseInterceptor>();
/*     */   
/*     */   public void addRequestInterceptor(HttpRequestInterceptor itcp) {
/*  61 */     if (itcp == null) {
/*     */       return;
/*     */     }
/*  64 */     this.requestInterceptors.add(itcp);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addRequestInterceptor(HttpRequestInterceptor itcp, int index) {
/*  69 */     if (itcp == null) {
/*     */       return;
/*     */     }
/*  72 */     this.requestInterceptors.add(index, itcp);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addResponseInterceptor(HttpResponseInterceptor itcp, int index) {
/*  77 */     if (itcp == null) {
/*     */       return;
/*     */     }
/*  80 */     this.responseInterceptors.add(index, itcp);
/*     */   }
/*     */   
/*     */   public void removeRequestInterceptorByClass(Class<? extends HttpRequestInterceptor> clazz) {
/*  84 */     Iterator<HttpRequestInterceptor> it = this.requestInterceptors.iterator();
/*  85 */     while (it.hasNext()) {
/*  86 */       Object request = it.next();
/*  87 */       if (request.getClass().equals(clazz)) {
/*  88 */         it.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeResponseInterceptorByClass(Class<? extends HttpResponseInterceptor> clazz) {
/*  94 */     Iterator<HttpResponseInterceptor> it = this.responseInterceptors.iterator();
/*  95 */     while (it.hasNext()) {
/*  96 */       Object request = it.next();
/*  97 */       if (request.getClass().equals(clazz)) {
/*  98 */         it.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void addInterceptor(HttpRequestInterceptor interceptor) {
/* 104 */     addRequestInterceptor(interceptor);
/*     */   }
/*     */   
/*     */   public final void addInterceptor(HttpRequestInterceptor interceptor, int index) {
/* 108 */     addRequestInterceptor(interceptor, index);
/*     */   }
/*     */   
/*     */   public int getRequestInterceptorCount() {
/* 112 */     return this.requestInterceptors.size();
/*     */   }
/*     */   
/*     */   public HttpRequestInterceptor getRequestInterceptor(int index) {
/* 116 */     if (index < 0 || index >= this.requestInterceptors.size()) {
/* 117 */       return null;
/*     */     }
/* 119 */     return this.requestInterceptors.get(index);
/*     */   }
/*     */   
/*     */   public void clearRequestInterceptors() {
/* 123 */     this.requestInterceptors.clear();
/*     */   }
/*     */   
/*     */   public void addResponseInterceptor(HttpResponseInterceptor itcp) {
/* 127 */     if (itcp == null) {
/*     */       return;
/*     */     }
/* 130 */     this.responseInterceptors.add(itcp);
/*     */   }
/*     */   
/*     */   public final void addInterceptor(HttpResponseInterceptor interceptor) {
/* 134 */     addResponseInterceptor(interceptor);
/*     */   }
/*     */   
/*     */   public final void addInterceptor(HttpResponseInterceptor interceptor, int index) {
/* 138 */     addResponseInterceptor(interceptor, index);
/*     */   }
/*     */   
/*     */   public int getResponseInterceptorCount() {
/* 142 */     return this.responseInterceptors.size();
/*     */   }
/*     */   
/*     */   public HttpResponseInterceptor getResponseInterceptor(int index) {
/* 146 */     if (index < 0 || index >= this.responseInterceptors.size()) {
/* 147 */       return null;
/*     */     }
/* 149 */     return this.responseInterceptors.get(index);
/*     */   }
/*     */   
/*     */   public void clearResponseInterceptors() {
/* 153 */     this.responseInterceptors.clear();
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
/*     */   public void setInterceptors(List<?> list) {
/* 174 */     Args.notNull(list, "Inteceptor list");
/* 175 */     this.requestInterceptors.clear();
/* 176 */     this.responseInterceptors.clear();
/* 177 */     for (Object obj : list) {
/* 178 */       if (obj instanceof HttpRequestInterceptor) {
/* 179 */         addInterceptor((HttpRequestInterceptor)obj);
/*     */       }
/* 181 */       if (obj instanceof HttpResponseInterceptor) {
/* 182 */         addInterceptor((HttpResponseInterceptor)obj);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearInterceptors() {
/* 191 */     clearRequestInterceptors();
/* 192 */     clearResponseInterceptors();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process(HttpRequest request, HttpContext context) throws IOException, HttpException {
/* 199 */     for (HttpRequestInterceptor interceptor : this.requestInterceptors) {
/* 200 */       interceptor.process(request, context);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process(HttpResponse response, HttpContext context) throws IOException, HttpException {
/* 208 */     for (HttpResponseInterceptor interceptor : this.responseInterceptors) {
/* 209 */       interceptor.process(response, context);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void copyInterceptors(BasicHttpProcessor target) {
/* 220 */     target.requestInterceptors.clear();
/* 221 */     target.requestInterceptors.addAll(this.requestInterceptors);
/* 222 */     target.responseInterceptors.clear();
/* 223 */     target.responseInterceptors.addAll(this.responseInterceptors);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BasicHttpProcessor copy() {
/* 232 */     BasicHttpProcessor clone = new BasicHttpProcessor();
/* 233 */     copyInterceptors(clone);
/* 234 */     return clone;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() throws CloneNotSupportedException {
/* 239 */     BasicHttpProcessor clone = (BasicHttpProcessor)super.clone();
/* 240 */     copyInterceptors(clone);
/* 241 */     return clone;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\protocol\BasicHttpProcessor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */