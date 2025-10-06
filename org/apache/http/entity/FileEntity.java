/*     */ package org.apache.http.entity;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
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
/*     */ public class FileEntity
/*     */   extends AbstractHttpEntity
/*     */   implements Cloneable
/*     */ {
/*     */   protected final File file;
/*     */   
/*     */   @Deprecated
/*     */   public FileEntity(File file, String contentType) {
/*  53 */     this.file = (File)Args.notNull(file, "File");
/*  54 */     setContentType(contentType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileEntity(File file, ContentType contentType) {
/*  62 */     this.file = (File)Args.notNull(file, "File");
/*  63 */     if (contentType != null) {
/*  64 */       setContentType(contentType.toString());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileEntity(File file) {
/*  73 */     this.file = (File)Args.notNull(file, "File");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRepeatable() {
/*  78 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getContentLength() {
/*  83 */     return this.file.length();
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getContent() throws IOException {
/*  88 */     return new FileInputStream(this.file);
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeTo(OutputStream outstream) throws IOException {
/*  93 */     Args.notNull(outstream, "Output stream");
/*  94 */     InputStream instream = new FileInputStream(this.file);
/*     */     try {
/*  96 */       byte[] tmp = new byte[4096];
/*     */       int l;
/*  98 */       while ((l = instream.read(tmp)) != -1) {
/*  99 */         outstream.write(tmp, 0, l);
/*     */       }
/* 101 */       outstream.flush();
/*     */     } finally {
/* 103 */       instream.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStreaming() {
/* 114 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() throws CloneNotSupportedException {
/* 121 */     return super.clone();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\entity\FileEntity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */