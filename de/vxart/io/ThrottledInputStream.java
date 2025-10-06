/*    */ package de.vxart.io;
/*    */ 
/*    */ import java.io.FilterInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ThrottledInputStream
/*    */   extends FilterInputStream
/*    */ {
/*    */   private long kiloBytesPerSecond;
/*    */   
/*    */   public ThrottledInputStream(InputStream in, long kiloBytesPerSecond) {
/* 45 */     super(in);
/* 46 */     this.kiloBytesPerSecond = kiloBytesPerSecond;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void throttle(long bytes) throws IOException {
/*    */     try {
/* 54 */       long sleep = 1024L * bytes / 1000L * this.kiloBytesPerSecond;
/*    */       
/* 56 */       Thread.sleep(sleep);
/*    */     }
/* 58 */     catch (InterruptedException iex) {
/*    */       
/* 60 */       throw new IOException("Interrupted: " + iex.getMessage());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int read() throws IOException {
/* 67 */     throttle(4L);
/*    */     
/* 69 */     return this.in.read();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int read(byte[] b, int off, int len) throws IOException {
/* 75 */     throttle((len - off));
/*    */     
/* 77 */     return this.in.read(b, off, len);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int read(byte[] b) throws IOException {
/* 83 */     throttle(b.length);
/*    */     
/* 85 */     return this.in.read(b);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public long skip(long n) throws IOException {
/* 91 */     throttle(n);
/*    */     
/* 93 */     return this.in.skip(n);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\io\ThrottledInputStream.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */