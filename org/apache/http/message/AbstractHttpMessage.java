/*     */ package org.apache.http.message;
/*     */ 
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderIterator;
/*     */ import org.apache.http.HttpMessage;
/*     */ import org.apache.http.params.BasicHttpParams;
/*     */ import org.apache.http.params.HttpParams;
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
/*     */ public abstract class AbstractHttpMessage
/*     */   implements HttpMessage
/*     */ {
/*     */   protected HeaderGroup headergroup;
/*     */   @Deprecated
/*     */   protected HttpParams params;
/*     */   
/*     */   @Deprecated
/*     */   protected AbstractHttpMessage(HttpParams params) {
/*  56 */     this.headergroup = new HeaderGroup();
/*  57 */     this.params = params;
/*     */   }
/*     */   
/*     */   protected AbstractHttpMessage() {
/*  61 */     this(null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsHeader(String name) {
/*  67 */     return this.headergroup.containsHeader(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Header[] getHeaders(String name) {
/*  73 */     return this.headergroup.getHeaders(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Header getFirstHeader(String name) {
/*  79 */     return this.headergroup.getFirstHeader(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Header getLastHeader(String name) {
/*  85 */     return this.headergroup.getLastHeader(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Header[] getAllHeaders() {
/*  91 */     return this.headergroup.getAllHeaders();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addHeader(Header header) {
/*  97 */     this.headergroup.addHeader(header);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addHeader(String name, String value) {
/* 103 */     Args.notNull(name, "Header name");
/* 104 */     this.headergroup.addHeader(new BasicHeader(name, value));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeader(Header header) {
/* 110 */     this.headergroup.updateHeader(header);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeader(String name, String value) {
/* 116 */     Args.notNull(name, "Header name");
/* 117 */     this.headergroup.updateHeader(new BasicHeader(name, value));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeaders(Header[] headers) {
/* 123 */     this.headergroup.setHeaders(headers);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeHeader(Header header) {
/* 129 */     this.headergroup.removeHeader(header);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeHeaders(String name) {
/* 135 */     if (name == null) {
/*     */       return;
/*     */     }
/* 138 */     for (HeaderIterator i = this.headergroup.iterator(); i.hasNext(); ) {
/* 139 */       Header header = i.nextHeader();
/* 140 */       if (name.equalsIgnoreCase(header.getName())) {
/* 141 */         i.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HeaderIterator headerIterator() {
/* 149 */     return this.headergroup.iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HeaderIterator headerIterator(String name) {
/* 155 */     return this.headergroup.iterator(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public HttpParams getParams() {
/* 164 */     if (this.params == null) {
/* 165 */       this.params = (HttpParams)new BasicHttpParams();
/*     */     }
/* 167 */     return this.params;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void setParams(HttpParams params) {
/* 176 */     this.params = (HttpParams)Args.notNull(params, "HTTP parameters");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\message\AbstractHttpMessage.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */