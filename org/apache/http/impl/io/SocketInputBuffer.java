/*     */ package org.apache.http.impl.io;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.Socket;
/*     */ import org.apache.http.io.EofSensor;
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
/*     */ 
/*     */ 
/*     */ 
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
/*     */ public class SocketInputBuffer
/*     */   extends AbstractSessionInputBuffer
/*     */   implements EofSensor
/*     */ {
/*     */   private final Socket socket;
/*     */   private boolean eof;
/*     */   
/*     */   public SocketInputBuffer(Socket socket, int buffersize, HttpParams params) throws IOException {
/*  67 */     Args.notNull(socket, "Socket");
/*  68 */     this.socket = socket;
/*  69 */     this.eof = false;
/*  70 */     int n = buffersize;
/*  71 */     if (n < 0) {
/*  72 */       n = socket.getReceiveBufferSize();
/*     */     }
/*  74 */     if (n < 1024) {
/*  75 */       n = 1024;
/*     */     }
/*  77 */     init(socket.getInputStream(), n, params);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int fillBuffer() throws IOException {
/*  82 */     int i = super.fillBuffer();
/*  83 */     this.eof = (i == -1);
/*  84 */     return i;
/*     */   }
/*     */   
/*     */   public boolean isDataAvailable(int timeout) throws IOException {
/*  88 */     boolean result = hasBufferedData();
/*  89 */     if (!result) {
/*  90 */       int oldtimeout = this.socket.getSoTimeout();
/*     */       try {
/*  92 */         this.socket.setSoTimeout(timeout);
/*  93 */         fillBuffer();
/*  94 */         result = hasBufferedData();
/*     */       } finally {
/*  96 */         this.socket.setSoTimeout(oldtimeout);
/*     */       } 
/*     */     } 
/*  99 */     return result;
/*     */   }
/*     */   
/*     */   public boolean isEof() {
/* 103 */     return this.eof;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\io\SocketInputBuffer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */