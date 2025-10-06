/*     */ package org.apache.http.impl.io;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.charset.CharsetDecoder;
/*     */ import java.nio.charset.CoderResult;
/*     */ import java.nio.charset.CodingErrorAction;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.io.BufferInfo;
/*     */ import org.apache.http.io.HttpTransportMetrics;
/*     */ import org.apache.http.io.SessionInputBuffer;
/*     */ import org.apache.http.params.HttpParams;
/*     */ import org.apache.http.util.Args;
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
/*     */ @Deprecated
/*     */ public abstract class AbstractSessionInputBuffer
/*     */   implements SessionInputBuffer, BufferInfo
/*     */ {
/*     */   private InputStream instream;
/*     */   private byte[] buffer;
/*     */   private ByteArrayBuffer linebuffer;
/*     */   private Charset charset;
/*     */   private boolean ascii;
/*     */   private int maxLineLen;
/*     */   private int minChunkLimit;
/*     */   private HttpTransportMetricsImpl metrics;
/*     */   private CodingErrorAction onMalformedCharAction;
/*     */   private CodingErrorAction onUnmappableCharAction;
/*     */   private int bufferpos;
/*     */   private int bufferlen;
/*     */   private CharsetDecoder decoder;
/*     */   private CharBuffer cbuf;
/*     */   
/*     */   protected void init(InputStream instream, int buffersize, HttpParams params) {
/*  94 */     Args.notNull(instream, "Input stream");
/*  95 */     Args.notNegative(buffersize, "Buffer size");
/*  96 */     Args.notNull(params, "HTTP parameters");
/*  97 */     this.instream = instream;
/*  98 */     this.buffer = new byte[buffersize];
/*  99 */     this.bufferpos = 0;
/* 100 */     this.bufferlen = 0;
/* 101 */     this.linebuffer = new ByteArrayBuffer(buffersize);
/* 102 */     String charset = (String)params.getParameter("http.protocol.element-charset");
/* 103 */     this.charset = (charset != null) ? Charset.forName(charset) : Consts.ASCII;
/* 104 */     this.ascii = this.charset.equals(Consts.ASCII);
/* 105 */     this.decoder = null;
/* 106 */     this.maxLineLen = params.getIntParameter("http.connection.max-line-length", -1);
/* 107 */     this.minChunkLimit = params.getIntParameter("http.connection.min-chunk-limit", 512);
/* 108 */     this.metrics = createTransportMetrics();
/* 109 */     CodingErrorAction a1 = (CodingErrorAction)params.getParameter("http.malformed.input.action");
/*     */     
/* 111 */     this.onMalformedCharAction = (a1 != null) ? a1 : CodingErrorAction.REPORT;
/* 112 */     CodingErrorAction a2 = (CodingErrorAction)params.getParameter("http.unmappable.input.action");
/*     */     
/* 114 */     this.onUnmappableCharAction = (a2 != null) ? a2 : CodingErrorAction.REPORT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected HttpTransportMetricsImpl createTransportMetrics() {
/* 121 */     return new HttpTransportMetricsImpl();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int capacity() {
/* 128 */     return this.buffer.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int length() {
/* 135 */     return this.bufferlen - this.bufferpos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() {
/* 142 */     return capacity() - length();
/*     */   }
/*     */ 
/*     */   
/*     */   protected int fillBuffer() throws IOException {
/* 147 */     if (this.bufferpos > 0) {
/* 148 */       int i = this.bufferlen - this.bufferpos;
/* 149 */       if (i > 0) {
/* 150 */         System.arraycopy(this.buffer, this.bufferpos, this.buffer, 0, i);
/*     */       }
/* 152 */       this.bufferpos = 0;
/* 153 */       this.bufferlen = i;
/*     */     } 
/*     */     
/* 156 */     int off = this.bufferlen;
/* 157 */     int len = this.buffer.length - off;
/* 158 */     int l = this.instream.read(this.buffer, off, len);
/* 159 */     if (l == -1) {
/* 160 */       return -1;
/*     */     }
/* 162 */     this.bufferlen = off + l;
/* 163 */     this.metrics.incrementBytesTransferred(l);
/* 164 */     return l;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasBufferedData() {
/* 169 */     return (this.bufferpos < this.bufferlen);
/*     */   }
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 174 */     while (!hasBufferedData()) {
/* 175 */       int noRead = fillBuffer();
/* 176 */       if (noRead == -1) {
/* 177 */         return -1;
/*     */       }
/*     */     } 
/* 180 */     return this.buffer[this.bufferpos++] & 0xFF;
/*     */   }
/*     */   
/*     */   public int read(byte[] b, int off, int len) throws IOException {
/* 184 */     if (b == null) {
/* 185 */       return 0;
/*     */     }
/* 187 */     if (hasBufferedData()) {
/* 188 */       int i = Math.min(len, this.bufferlen - this.bufferpos);
/* 189 */       System.arraycopy(this.buffer, this.bufferpos, b, off, i);
/* 190 */       this.bufferpos += i;
/* 191 */       return i;
/*     */     } 
/*     */ 
/*     */     
/* 195 */     if (len > this.minChunkLimit) {
/* 196 */       int read = this.instream.read(b, off, len);
/* 197 */       if (read > 0) {
/* 198 */         this.metrics.incrementBytesTransferred(read);
/*     */       }
/* 200 */       return read;
/*     */     } 
/*     */     
/* 203 */     while (!hasBufferedData()) {
/* 204 */       int noRead = fillBuffer();
/* 205 */       if (noRead == -1) {
/* 206 */         return -1;
/*     */       }
/*     */     } 
/* 209 */     int chunk = Math.min(len, this.bufferlen - this.bufferpos);
/* 210 */     System.arraycopy(this.buffer, this.bufferpos, b, off, chunk);
/* 211 */     this.bufferpos += chunk;
/* 212 */     return chunk;
/*     */   }
/*     */ 
/*     */   
/*     */   public int read(byte[] b) throws IOException {
/* 217 */     if (b == null) {
/* 218 */       return 0;
/*     */     }
/* 220 */     return read(b, 0, b.length);
/*     */   }
/*     */   
/*     */   private int locateLF() {
/* 224 */     for (int i = this.bufferpos; i < this.bufferlen; i++) {
/* 225 */       if (this.buffer[i] == 10) {
/* 226 */         return i;
/*     */       }
/*     */     } 
/* 229 */     return -1;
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
/*     */   public int readLine(CharArrayBuffer charbuffer) throws IOException {
/* 248 */     Args.notNull(charbuffer, "Char array buffer");
/* 249 */     int noRead = 0;
/* 250 */     boolean retry = true;
/* 251 */     while (retry) {
/*     */       
/* 253 */       int i = locateLF();
/* 254 */       if (i != -1) {
/*     */         
/* 256 */         if (this.linebuffer.isEmpty())
/*     */         {
/* 258 */           return lineFromReadBuffer(charbuffer, i);
/*     */         }
/* 260 */         retry = false;
/* 261 */         int len = i + 1 - this.bufferpos;
/* 262 */         this.linebuffer.append(this.buffer, this.bufferpos, len);
/* 263 */         this.bufferpos = i + 1;
/*     */       } else {
/*     */         
/* 266 */         if (hasBufferedData()) {
/* 267 */           int len = this.bufferlen - this.bufferpos;
/* 268 */           this.linebuffer.append(this.buffer, this.bufferpos, len);
/* 269 */           this.bufferpos = this.bufferlen;
/*     */         } 
/* 271 */         noRead = fillBuffer();
/* 272 */         if (noRead == -1) {
/* 273 */           retry = false;
/*     */         }
/*     */       } 
/* 276 */       if (this.maxLineLen > 0 && this.linebuffer.length() >= this.maxLineLen) {
/* 277 */         throw new IOException("Maximum line length limit exceeded");
/*     */       }
/*     */     } 
/* 280 */     if (noRead == -1 && this.linebuffer.isEmpty())
/*     */     {
/* 282 */       return -1;
/*     */     }
/* 284 */     return lineFromLineBuffer(charbuffer);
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
/* 303 */     int len = this.linebuffer.length();
/* 304 */     if (len > 0) {
/* 305 */       if (this.linebuffer.byteAt(len - 1) == 10) {
/* 306 */         len--;
/*     */       }
/*     */       
/* 309 */       if (len > 0 && 
/* 310 */         this.linebuffer.byteAt(len - 1) == 13) {
/* 311 */         len--;
/*     */       }
/*     */     } 
/*     */     
/* 315 */     if (this.ascii) {
/* 316 */       charbuffer.append(this.linebuffer, 0, len);
/*     */     } else {
/* 318 */       ByteBuffer bbuf = ByteBuffer.wrap(this.linebuffer.buffer(), 0, len);
/* 319 */       len = appendDecoded(charbuffer, bbuf);
/*     */     } 
/* 321 */     this.linebuffer.clear();
/* 322 */     return len;
/*     */   }
/*     */ 
/*     */   
/*     */   private int lineFromReadBuffer(CharArrayBuffer charbuffer, int position) throws IOException {
/* 327 */     int off = this.bufferpos;
/* 328 */     int i = position;
/* 329 */     this.bufferpos = i + 1;
/* 330 */     if (i > off && this.buffer[i - 1] == 13)
/*     */     {
/* 332 */       i--;
/*     */     }
/* 334 */     int len = i - off;
/* 335 */     if (this.ascii) {
/* 336 */       charbuffer.append(this.buffer, off, len);
/*     */     } else {
/* 338 */       ByteBuffer bbuf = ByteBuffer.wrap(this.buffer, off, len);
/* 339 */       len = appendDecoded(charbuffer, bbuf);
/*     */     } 
/* 341 */     return len;
/*     */   }
/*     */ 
/*     */   
/*     */   private int appendDecoded(CharArrayBuffer charbuffer, ByteBuffer bbuf) throws IOException {
/* 346 */     if (!bbuf.hasRemaining()) {
/* 347 */       return 0;
/*     */     }
/* 349 */     if (this.decoder == null) {
/* 350 */       this.decoder = this.charset.newDecoder();
/* 351 */       this.decoder.onMalformedInput(this.onMalformedCharAction);
/* 352 */       this.decoder.onUnmappableCharacter(this.onUnmappableCharAction);
/*     */     } 
/* 354 */     if (this.cbuf == null) {
/* 355 */       this.cbuf = CharBuffer.allocate(1024);
/*     */     }
/* 357 */     this.decoder.reset();
/* 358 */     int len = 0;
/* 359 */     while (bbuf.hasRemaining()) {
/* 360 */       CoderResult coderResult = this.decoder.decode(bbuf, this.cbuf, true);
/* 361 */       len += handleDecodingResult(coderResult, charbuffer, bbuf);
/*     */     } 
/* 363 */     CoderResult result = this.decoder.flush(this.cbuf);
/* 364 */     len += handleDecodingResult(result, charbuffer, bbuf);
/* 365 */     this.cbuf.clear();
/* 366 */     return len;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int handleDecodingResult(CoderResult result, CharArrayBuffer charbuffer, ByteBuffer bbuf) throws IOException {
/* 373 */     if (result.isError()) {
/* 374 */       result.throwException();
/*     */     }
/* 376 */     this.cbuf.flip();
/* 377 */     int len = this.cbuf.remaining();
/* 378 */     while (this.cbuf.hasRemaining()) {
/* 379 */       charbuffer.append(this.cbuf.get());
/*     */     }
/* 381 */     this.cbuf.compact();
/* 382 */     return len;
/*     */   }
/*     */   
/*     */   public String readLine() throws IOException {
/* 386 */     CharArrayBuffer charbuffer = new CharArrayBuffer(64);
/* 387 */     int l = readLine(charbuffer);
/* 388 */     if (l != -1) {
/* 389 */       return charbuffer.toString();
/*     */     }
/* 391 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public HttpTransportMetrics getMetrics() {
/* 396 */     return this.metrics;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\io\AbstractSessionInputBuffer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */