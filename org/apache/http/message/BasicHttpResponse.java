/*     */ package org.apache.http.message;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.HttpVersion;
/*     */ import org.apache.http.ProtocolVersion;
/*     */ import org.apache.http.ReasonPhraseCatalog;
/*     */ import org.apache.http.StatusLine;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BasicHttpResponse
/*     */   extends AbstractHttpMessage
/*     */   implements HttpResponse
/*     */ {
/*     */   private StatusLine statusline;
/*     */   private ProtocolVersion ver;
/*     */   private int code;
/*     */   private String reasonPhrase;
/*     */   private HttpEntity entity;
/*     */   private final ReasonPhraseCatalog reasonCatalog;
/*     */   private Locale locale;
/*     */   
/*     */   public BasicHttpResponse(StatusLine statusline, ReasonPhraseCatalog catalog, Locale locale) {
/*  72 */     this.statusline = (StatusLine)Args.notNull(statusline, "Status line");
/*  73 */     this.ver = statusline.getProtocolVersion();
/*  74 */     this.code = statusline.getStatusCode();
/*  75 */     this.reasonPhrase = statusline.getReasonPhrase();
/*  76 */     this.reasonCatalog = catalog;
/*  77 */     this.locale = locale;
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
/*     */   public BasicHttpResponse(StatusLine statusline) {
/*  89 */     this.statusline = (StatusLine)Args.notNull(statusline, "Status line");
/*  90 */     this.ver = statusline.getProtocolVersion();
/*  91 */     this.code = statusline.getStatusCode();
/*  92 */     this.reasonPhrase = statusline.getReasonPhrase();
/*  93 */     this.reasonCatalog = null;
/*  94 */     this.locale = null;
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
/*     */   public BasicHttpResponse(ProtocolVersion ver, int code, String reason) {
/* 111 */     Args.notNegative(code, "Status code");
/* 112 */     this.statusline = null;
/* 113 */     this.ver = ver;
/* 114 */     this.code = code;
/* 115 */     this.reasonPhrase = reason;
/* 116 */     this.reasonCatalog = null;
/* 117 */     this.locale = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ProtocolVersion getProtocolVersion() {
/* 124 */     return this.ver;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusLine getStatusLine() {
/* 130 */     if (this.statusline == null) {
/* 131 */       this.statusline = new BasicStatusLine((this.ver != null) ? this.ver : (ProtocolVersion)HttpVersion.HTTP_1_1, this.code, (this.reasonPhrase != null) ? this.reasonPhrase : getReason(this.code));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 136 */     return this.statusline;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpEntity getEntity() {
/* 142 */     return this.entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public Locale getLocale() {
/* 147 */     return this.locale;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusLine(StatusLine statusline) {
/* 153 */     this.statusline = (StatusLine)Args.notNull(statusline, "Status line");
/* 154 */     this.ver = statusline.getProtocolVersion();
/* 155 */     this.code = statusline.getStatusCode();
/* 156 */     this.reasonPhrase = statusline.getReasonPhrase();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusLine(ProtocolVersion ver, int code) {
/* 162 */     Args.notNegative(code, "Status code");
/* 163 */     this.statusline = null;
/* 164 */     this.ver = ver;
/* 165 */     this.code = code;
/* 166 */     this.reasonPhrase = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusLine(ProtocolVersion ver, int code, String reason) {
/* 173 */     Args.notNegative(code, "Status code");
/* 174 */     this.statusline = null;
/* 175 */     this.ver = ver;
/* 176 */     this.code = code;
/* 177 */     this.reasonPhrase = reason;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStatusCode(int code) {
/* 183 */     Args.notNegative(code, "Status code");
/* 184 */     this.statusline = null;
/* 185 */     this.code = code;
/* 186 */     this.reasonPhrase = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReasonPhrase(String reason) {
/* 192 */     this.statusline = null;
/* 193 */     this.reasonPhrase = reason;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEntity(HttpEntity entity) {
/* 199 */     this.entity = entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocale(Locale locale) {
/* 204 */     this.locale = (Locale)Args.notNull(locale, "Locale");
/* 205 */     this.statusline = null;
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
/*     */   protected String getReason(int code) {
/* 218 */     return (this.reasonCatalog != null) ? this.reasonCatalog.getReason(code, (this.locale != null) ? this.locale : Locale.getDefault()) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 224 */     StringBuilder sb = new StringBuilder();
/* 225 */     sb.append(getStatusLine());
/* 226 */     sb.append(' ');
/* 227 */     sb.append(this.headergroup);
/* 228 */     if (this.entity != null) {
/* 229 */       sb.append(' ');
/* 230 */       sb.append(this.entity);
/*     */     } 
/* 232 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\message\BasicHttpResponse.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */