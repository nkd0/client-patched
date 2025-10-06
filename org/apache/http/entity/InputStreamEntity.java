/*     */ package org.apache.http.entity;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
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
/*     */ public class InputStreamEntity
/*     */   extends AbstractHttpEntity
/*     */ {
/*     */   private final InputStream content;
/*     */   private final long length;
/*     */   
/*     */   public InputStreamEntity(InputStream instream) {
/*  56 */     this(instream, -1L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStreamEntity(InputStream instream, long length) {
/*  67 */     this(instream, length, null);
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
/*     */   public InputStreamEntity(InputStream instream, ContentType contentType) {
/*  80 */     this(instream, -1L, contentType);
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
/*     */   public InputStreamEntity(InputStream instream, long length, ContentType contentType) {
/*  92 */     this.content = (InputStream)Args.notNull(instream, "Source input stream");
/*  93 */     this.length = length;
/*  94 */     if (contentType != null) {
/*  95 */       setContentType(contentType.toString());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRepeatable() {
/* 101 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getContentLength() {
/* 109 */     return this.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getContent() throws IOException {
/* 114 */     return this.content;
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
/*     */   public void writeTo(OutputStream outstream) throws IOException {
/* 126 */     Args.notNull(outstream, "Output stream");
/* 127 */     InputStream instream = this.content;
/*     */     try {
/* 129 */       byte[] buffer = new byte[4096];
/*     */       
/* 131 */       if (this.length < 0L) {
/*     */         int l;
/* 133 */         while ((l = instream.read(buffer)) != -1) {
/* 134 */           outstream.write(buffer, 0, l);
/*     */         }
/*     */       } else {
/*     */         
/* 138 */         long remaining = this.length;
/* 139 */         while (remaining > 0L) {
/* 140 */           int l = instream.read(buffer, 0, (int)Math.min(4096L, remaining));
/* 141 */           if (l == -1) {
/*     */             break;
/*     */           }
/* 144 */           outstream.write(buffer, 0, l);
/* 145 */           remaining -= l;
/*     */         } 
/*     */       } 
/*     */     } finally {
/* 149 */       instream.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isStreaming() {
/* 155 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\entity\InputStreamEntity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */