/*     */ package org.apache.http.impl.io;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import org.apache.http.ConnectionClosedException;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.MalformedChunkCodingException;
/*     */ import org.apache.http.TruncatedChunkException;
/*     */ import org.apache.http.config.MessageConstraints;
/*     */ import org.apache.http.io.BufferInfo;
/*     */ import org.apache.http.io.SessionInputBuffer;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkedInputStream
/*     */   extends InputStream
/*     */ {
/*     */   private static final int CHUNK_LEN = 1;
/*     */   private static final int CHUNK_DATA = 2;
/*     */   private static final int CHUNK_CRLF = 3;
/*     */   private static final int CHUNK_INVALID = 2147483647;
/*     */   private static final int BUFFER_SIZE = 2048;
/*     */   private final SessionInputBuffer in;
/*     */   private final CharArrayBuffer buffer;
/*     */   private final MessageConstraints constraints;
/*     */   private int state;
/*     */   private long chunkSize;
/*     */   private long pos;
/*     */   private boolean eof = false;
/*     */   private boolean closed = false;
/*  88 */   private Header[] footers = new Header[0];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ChunkedInputStream(SessionInputBuffer in, MessageConstraints constraints) {
/* 101 */     this.in = (SessionInputBuffer)Args.notNull(in, "Session input buffer");
/* 102 */     this.pos = 0L;
/* 103 */     this.buffer = new CharArrayBuffer(16);
/* 104 */     this.constraints = (constraints != null) ? constraints : MessageConstraints.DEFAULT;
/* 105 */     this.state = 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ChunkedInputStream(SessionInputBuffer in) {
/* 114 */     this(in, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public int available() throws IOException {
/* 119 */     if (this.in instanceof BufferInfo) {
/* 120 */       int len = ((BufferInfo)this.in).length();
/* 121 */       return (int)Math.min(len, this.chunkSize - this.pos);
/*     */     } 
/* 123 */     return 0;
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
/*     */   public int read() throws IOException {
/* 141 */     if (this.closed) {
/* 142 */       throw new IOException("Attempted read from closed stream.");
/*     */     }
/* 144 */     if (this.eof) {
/* 145 */       return -1;
/*     */     }
/* 147 */     if (this.state != 2) {
/* 148 */       nextChunk();
/* 149 */       if (this.eof) {
/* 150 */         return -1;
/*     */       }
/*     */     } 
/* 153 */     int b = this.in.read();
/* 154 */     if (b != -1) {
/* 155 */       this.pos++;
/* 156 */       if (this.pos >= this.chunkSize) {
/* 157 */         this.state = 3;
/*     */       }
/*     */     } 
/* 160 */     return b;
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
/*     */   public int read(byte[] b, int off, int len) throws IOException {
/* 176 */     if (this.closed) {
/* 177 */       throw new IOException("Attempted read from closed stream.");
/*     */     }
/*     */     
/* 180 */     if (this.eof) {
/* 181 */       return -1;
/*     */     }
/* 183 */     if (this.state != 2) {
/* 184 */       nextChunk();
/* 185 */       if (this.eof) {
/* 186 */         return -1;
/*     */       }
/*     */     } 
/* 189 */     int bytesRead = this.in.read(b, off, (int)Math.min(len, this.chunkSize - this.pos));
/* 190 */     if (bytesRead != -1) {
/* 191 */       this.pos += bytesRead;
/* 192 */       if (this.pos >= this.chunkSize) {
/* 193 */         this.state = 3;
/*     */       }
/* 195 */       return bytesRead;
/*     */     } 
/* 197 */     this.eof = true;
/* 198 */     throw new TruncatedChunkException("Truncated chunk ( expected size: " + this.chunkSize + "; actual size: " + this.pos + ")");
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
/*     */   public int read(byte[] b) throws IOException {
/* 213 */     return read(b, 0, b.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void nextChunk() throws IOException {
/* 221 */     if (this.state == Integer.MAX_VALUE) {
/* 222 */       throw new MalformedChunkCodingException("Corrupt data stream");
/*     */     }
/*     */     try {
/* 225 */       this.chunkSize = getChunkSize();
/* 226 */       if (this.chunkSize < 0L) {
/* 227 */         throw new MalformedChunkCodingException("Negative chunk size");
/*     */       }
/* 229 */       this.state = 2;
/* 230 */       this.pos = 0L;
/* 231 */       if (this.chunkSize == 0L) {
/* 232 */         this.eof = true;
/* 233 */         parseTrailerHeaders();
/*     */       } 
/* 235 */     } catch (MalformedChunkCodingException ex) {
/* 236 */       this.state = Integer.MAX_VALUE;
/* 237 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private long getChunkSize() throws IOException {
/*     */     int bytesRead1, bytesRead2, separator;
/*     */     String s;
/* 247 */     int st = this.state;
/* 248 */     switch (st) {
/*     */       case 3:
/* 250 */         this.buffer.clear();
/* 251 */         bytesRead1 = this.in.readLine(this.buffer);
/* 252 */         if (bytesRead1 == -1) {
/* 253 */           throw new MalformedChunkCodingException("CRLF expected at end of chunk");
/*     */         }
/*     */         
/* 256 */         if (!this.buffer.isEmpty()) {
/* 257 */           throw new MalformedChunkCodingException("Unexpected content at the end of chunk");
/*     */         }
/*     */         
/* 260 */         this.state = 1;
/*     */       
/*     */       case 1:
/* 263 */         this.buffer.clear();
/* 264 */         bytesRead2 = this.in.readLine(this.buffer);
/* 265 */         if (bytesRead2 == -1) {
/* 266 */           throw new ConnectionClosedException("Premature end of chunk coded message body: closing chunk expected");
/*     */         }
/*     */         
/* 269 */         separator = this.buffer.indexOf(59);
/* 270 */         if (separator < 0) {
/* 271 */           separator = this.buffer.length();
/*     */         }
/* 273 */         s = this.buffer.substringTrimmed(0, separator);
/*     */         try {
/* 275 */           return Long.parseLong(s, 16);
/* 276 */         } catch (NumberFormatException e) {
/* 277 */           throw new MalformedChunkCodingException("Bad chunk header: " + s);
/*     */         } 
/*     */     } 
/* 280 */     throw new IllegalStateException("Inconsistent codec state");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void parseTrailerHeaders() throws IOException {
/*     */     try {
/* 290 */       this.footers = AbstractMessageParser.parseHeaders(this.in, this.constraints.getMaxHeaderCount(), this.constraints.getMaxLineLength(), null);
/*     */ 
/*     */     
/*     */     }
/* 294 */     catch (HttpException ex) {
/* 295 */       MalformedChunkCodingException malformedChunkCodingException = new MalformedChunkCodingException("Invalid footer: " + ex.getMessage());
/*     */       
/* 297 */       malformedChunkCodingException.initCause((Throwable)ex);
/* 298 */       throw malformedChunkCodingException;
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
/*     */   public void close() throws IOException {
/* 310 */     if (!this.closed) {
/*     */       try {
/* 312 */         if (!this.eof && this.state != Integer.MAX_VALUE) {
/*     */           
/* 314 */           byte[] buff = new byte[2048];
/* 315 */           while (read(buff) >= 0);
/*     */         } 
/*     */       } finally {
/*     */         
/* 319 */         this.eof = true;
/* 320 */         this.closed = true;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public Header[] getFooters() {
/* 326 */     return (Header[])this.footers.clone();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\io\ChunkedInputStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */