/*     */ package org.apache.http.impl.io;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.CharsetDecoder;
/*     */ import java.nio.charset.CoderResult;
/*     */ import org.apache.http.MessageConstraintException;
/*     */ import org.apache.http.config.MessageConstraints;
/*     */ import org.apache.http.io.BufferInfo;
/*     */ import org.apache.http.io.HttpTransportMetrics;
/*     */ import org.apache.http.io.SessionInputBuffer;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.Asserts;
/*     */ import org.apache.http.util.ByteArrayBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SessionInputBufferImpl
/*     */   implements SessionInputBuffer, BufferInfo
/*     */ {
/*     */   private final HttpTransportMetricsImpl metrics;
/*     */   private final byte[] buffer;
/*     */   private final ByteArrayBuffer linebuffer;
/*     */   private final int minChunkLimit;
/*     */   private final MessageConstraints constraints;
/*     */   private final CharsetDecoder decoder;
/*     */   private InputStream instream;
/*     */   private int bufferpos;
/*     */   private int bufferlen;
/*     */   private CharBuffer cbuf;
/*     */   
/*     */   public SessionInputBufferImpl(HttpTransportMetricsImpl metrics, int buffersize, int minChunkLimit, MessageConstraints constraints, CharsetDecoder chardecoder) {
/*  94 */     Args.notNull(metrics, "HTTP transport metrcis");
/*  95 */     Args.positive(buffersize, "Buffer size");
/*  96 */     this.metrics = metrics;
/*  97 */     this.buffer = new byte[buffersize];
/*  98 */     this.bufferpos = 0;
/*  99 */     this.bufferlen = 0;
/* 100 */     this.minChunkLimit = (minChunkLimit >= 0) ? minChunkLimit : 512;
/* 101 */     this.constraints = (constraints != null) ? constraints : MessageConstraints.DEFAULT;
/* 102 */     this.linebuffer = new ByteArrayBuffer(buffersize);
/* 103 */     this.decoder = chardecoder;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SessionInputBufferImpl(HttpTransportMetricsImpl metrics, int buffersize) {
/* 109 */     this(metrics, buffersize, buffersize, null, null);
/*     */   }
/*     */   
/*     */   public void bind(InputStream instream) {
/* 113 */     this.instream = instream;
/*     */   }
/*     */   
/*     */   public boolean isBound() {
/* 117 */     return (this.instream != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public int capacity() {
/* 122 */     return this.buffer.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public int length() {
/* 127 */     return this.bufferlen - this.bufferpos;
/*     */   }
/*     */ 
/*     */   
/*     */   public int available() {
/* 132 */     return capacity() - length();
/*     */   }
/*     */   
/*     */   private int streamRead(byte[] b, int off, int len) throws IOException {
/* 136 */     Asserts.notNull(this.instream, "Input stream");
/* 137 */     return this.instream.read(b, off, len);
/*     */   }
/*     */ 
/*     */   
/*     */   public int fillBuffer() throws IOException {
/* 142 */     if (this.bufferpos > 0) {
/* 143 */       int i = this.bufferlen - this.bufferpos;
/* 144 */       if (i > 0) {
/* 145 */         System.arraycopy(this.buffer, this.bufferpos, this.buffer, 0, i);
/*     */       }
/* 147 */       this.bufferpos = 0;
/* 148 */       this.bufferlen = i;
/*     */     } 
/*     */     
/* 151 */     int off = this.bufferlen;
/* 152 */     int len = this.buffer.length - off;
/* 153 */     int l = streamRead(this.buffer, off, len);
/* 154 */     if (l == -1) {
/* 155 */       return -1;
/*     */     }
/* 157 */     this.bufferlen = off + l;
/* 158 */     this.metrics.incrementBytesTransferred(l);
/* 159 */     return l;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasBufferedData() {
/* 164 */     return (this.bufferpos < this.bufferlen);
/*     */   }
/*     */   
/*     */   public void clear() {
/* 168 */     this.bufferpos = 0;
/* 169 */     this.bufferlen = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 175 */     while (!hasBufferedData()) {
/* 176 */       int noRead = fillBuffer();
/* 177 */       if (noRead == -1) {
/* 178 */         return -1;
/*     */       }
/*     */     } 
/* 181 */     return this.buffer[this.bufferpos++] & 0xFF;
/*     */   }
/*     */ 
/*     */   
/*     */   public int read(byte[] b, int off, int len) throws IOException {
/* 186 */     if (b == null) {
/* 187 */       return 0;
/*     */     }
/* 189 */     if (hasBufferedData()) {
/* 190 */       int i = Math.min(len, this.bufferlen - this.bufferpos);
/* 191 */       System.arraycopy(this.buffer, this.bufferpos, b, off, i);
/* 192 */       this.bufferpos += i;
/* 193 */       return i;
/*     */     } 
/*     */ 
/*     */     
/* 197 */     if (len > this.minChunkLimit) {
/* 198 */       int read = streamRead(b, off, len);
/* 199 */       if (read > 0) {
/* 200 */         this.metrics.incrementBytesTransferred(read);
/*     */       }
/* 202 */       return read;
/*     */     } 
/*     */     
/* 205 */     while (!hasBufferedData()) {
/* 206 */       int noRead = fillBuffer();
/* 207 */       if (noRead == -1) {
/* 208 */         return -1;
/*     */       }
/*     */     } 
/* 211 */     int chunk = Math.min(len, this.bufferlen - this.bufferpos);
/* 212 */     System.arraycopy(this.buffer, this.bufferpos, b, off, chunk);
/* 213 */     this.bufferpos += chunk;
/* 214 */     return chunk;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b) throws IOException {
/* 220 */     if (b == null) {
/* 221 */       return 0;
/*     */     }
/* 223 */     return read(b, 0, b.length);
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
/*     */   public int readLine(CharArrayBuffer charbuffer) throws IOException {
/* 243 */     Args.notNull(charbuffer, "Char array buffer");
/* 244 */     int maxLineLen = this.constraints.getMaxLineLength();
/* 245 */     int noRead = 0;
/* 246 */     boolean retry = true;
/* 247 */     while (retry) {
/*     */       
/* 249 */       int pos = -1;
/* 250 */       for (int i = this.bufferpos; i < this.bufferlen; i++) {
/* 251 */         if (this.buffer[i] == 10) {
/* 252 */           pos = i;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 257 */       if (maxLineLen > 0) {
/* 258 */         int currentLen = this.linebuffer.length() + ((pos > 0) ? pos : this.bufferlen) - this.bufferpos;
/*     */         
/* 260 */         if (currentLen >= maxLineLen) {
/* 261 */           throw new MessageConstraintException("Maximum line length limit exceeded");
/*     */         }
/*     */       } 
/*     */       
/* 265 */       if (pos != -1) {
/*     */         
/* 267 */         if (this.linebuffer.isEmpty())
/*     */         {
/* 269 */           return lineFromReadBuffer(charbuffer, pos);
/*     */         }
/* 271 */         retry = false;
/* 272 */         int len = pos + 1 - this.bufferpos;
/* 273 */         this.linebuffer.append(this.buffer, this.bufferpos, len);
/* 274 */         this.bufferpos = pos + 1;
/*     */         continue;
/*     */       } 
/* 277 */       if (hasBufferedData()) {
/* 278 */         int len = this.bufferlen - this.bufferpos;
/* 279 */         this.linebuffer.append(this.buffer, this.bufferpos, len);
/* 280 */         this.bufferpos = this.bufferlen;
/*     */       } 
/* 282 */       noRead = fillBuffer();
/* 283 */       if (noRead == -1) {
/* 284 */         retry = false;
/*     */       }
/*     */     } 
/*     */     
/* 288 */     if (noRead == -1 && this.linebuffer.isEmpty())
/*     */     {
/* 290 */       return -1;
/*     */     }
/* 292 */     return lineFromLineBuffer(charbuffer);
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
/*     */   private int lineFromLineBuffer(CharArrayBuffer charbuffer) throws IOException {
/* 311 */     int len = this.linebuffer.length();
/* 312 */     if (len > 0) {
/* 313 */       if (this.linebuffer.byteAt(len - 1) == 10) {
/* 314 */         len--;
/*     */       }
/*     */       
/* 317 */       if (len > 0 && 
/* 318 */         this.linebuffer.byteAt(len - 1) == 13) {
/* 319 */         len--;
/*     */       }
/*     */     } 
/*     */     
/* 323 */     if (this.decoder == null) {
/* 324 */       charbuffer.append(this.linebuffer, 0, len);
/*     */     } else {
/* 326 */       ByteBuffer bbuf = ByteBuffer.wrap(this.linebuffer.buffer(), 0, len);
/* 327 */       len = appendDecoded(charbuffer, bbuf);
/*     */     } 
/* 329 */     this.linebuffer.clear();
/* 330 */     return len;
/*     */   }
/*     */ 
/*     */   
/*     */   private int lineFromReadBuffer(CharArrayBuffer charbuffer, int position) throws IOException {
/* 335 */     int pos = position;
/* 336 */     int off = this.bufferpos;
/*     */     
/* 338 */     this.bufferpos = pos + 1;
/* 339 */     if (pos > off && this.buffer[pos - 1] == 13)
/*     */     {
/* 341 */       pos--;
/*     */     }
/* 343 */     int len = pos - off;
/* 344 */     if (this.decoder == null) {
/* 345 */       charbuffer.append(this.buffer, off, len);
/*     */     } else {
/* 347 */       ByteBuffer bbuf = ByteBuffer.wrap(this.buffer, off, len);
/* 348 */       len = appendDecoded(charbuffer, bbuf);
/*     */     } 
/* 350 */     return len;
/*     */   }
/*     */ 
/*     */   
/*     */   private int appendDecoded(CharArrayBuffer charbuffer, ByteBuffer bbuf) throws IOException {
/* 355 */     if (!bbuf.hasRemaining()) {
/* 356 */       return 0;
/*     */     }
/* 358 */     if (this.cbuf == null) {
/* 359 */       this.cbuf = CharBuffer.allocate(1024);
/*     */     }
/* 361 */     this.decoder.reset();
/* 362 */     int len = 0;
/* 363 */     while (bbuf.hasRemaining()) {
/* 364 */       CoderResult coderResult = this.decoder.decode(bbuf, this.cbuf, true);
/* 365 */       len += handleDecodingResult(coderResult, charbuffer, bbuf);
/*     */     } 
/* 367 */     CoderResult result = this.decoder.flush(this.cbuf);
/* 368 */     len += handleDecodingResult(result, charbuffer, bbuf);
/* 369 */     this.cbuf.clear();
/* 370 */     return len;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int handleDecodingResult(CoderResult result, CharArrayBuffer charbuffer, ByteBuffer bbuf) throws IOException {
/* 377 */     if (result.isError()) {
/* 378 */       result.throwException();
/*     */     }
/* 380 */     this.cbuf.flip();
/* 381 */     int len = this.cbuf.remaining();
/* 382 */     while (this.cbuf.hasRemaining()) {
/* 383 */       charbuffer.append(this.cbuf.get());
/*     */     }
/* 385 */     this.cbuf.compact();
/* 386 */     return len;
/*     */   }
/*     */ 
/*     */   
/*     */   public String readLine() throws IOException {
/* 391 */     CharArrayBuffer charbuffer = new CharArrayBuffer(64);
/* 392 */     int l = readLine(charbuffer);
/* 393 */     if (l != -1) {
/* 394 */       return charbuffer.toString();
/*     */     }
/* 396 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDataAvailable(int timeout) throws IOException {
/* 402 */     return hasBufferedData();
/*     */   }
/*     */ 
/*     */   
/*     */   public HttpTransportMetrics getMetrics() {
/* 407 */     return this.metrics;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\io\SessionInputBufferImpl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */