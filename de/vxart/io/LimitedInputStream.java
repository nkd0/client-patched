/*     */ package de.vxart.io;
/*     */ 
/*     */ import java.io.FilterInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LimitedInputStream
/*     */   extends FilterInputStream
/*     */ {
/*     */   private long bytesRead;
/*     */   private long limit;
/*     */   
/*     */   public LimitedInputStream(InputStream in, long limit) {
/*  43 */     super(in);
/*  44 */     this.limit = limit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getBytesRead() {
/*  54 */     return this.bytesRead;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getBytesRemaining() {
/*  65 */     long rem = this.limit - this.bytesRead;
/*  66 */     return rem;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() throws IOException {
/*  72 */     int available = this.in.available();
/*  73 */     long rem = getBytesRemaining();
/*     */     
/*  75 */     return (available > rem) ? (int)rem : available;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/*  81 */     if (this.bytesRead >= this.limit) {
/*  82 */       return -1;
/*     */     }
/*  84 */     int b = this.in.read();
/*     */     
/*  86 */     if (b != -1) {
/*  87 */       this.bytesRead++;
/*     */     }
/*  89 */     return b;
/*     */   }
/*     */ 
/*     */   
/*     */   public int read(byte[] b, int off, int len) throws IOException {
/*  94 */     if (this.bytesRead >= this.limit) {
/*  95 */       return -1;
/*     */     }
/*  97 */     long rem = getBytesRemaining();
/*     */     
/*  99 */     if (len > rem) {
/* 100 */       len = (int)rem;
/*     */     }
/* 102 */     int read = this.in.read(b, off, len);
/* 103 */     this.bytesRead += read;
/*     */     
/* 105 */     return read;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b) throws IOException {
/* 111 */     return read(b, 0, b.length);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long skip(long n) throws IOException {
/* 117 */     if (this.bytesRead >= this.limit) {
/* 118 */       return -1L;
/*     */     }
/* 120 */     long rem = getBytesRemaining();
/*     */     
/* 122 */     if (n > rem) {
/* 123 */       n = rem;
/*     */     }
/* 125 */     long skipped = this.in.skip(n);
/* 126 */     this.bytesRead += skipped;
/*     */     
/* 128 */     return skipped;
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
/*     */   public long skipAll() throws IOException {
/* 141 */     return skip(getBytesRemaining());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 150 */     skipAll();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\io\LimitedInputStream.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */