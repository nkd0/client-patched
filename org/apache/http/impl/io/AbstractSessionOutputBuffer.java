/*     */ package org.apache.http.impl.io;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.charset.CharsetEncoder;
/*     */ import java.nio.charset.CoderResult;
/*     */ import java.nio.charset.CodingErrorAction;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.io.BufferInfo;
/*     */ import org.apache.http.io.HttpTransportMetrics;
/*     */ import org.apache.http.io.SessionOutputBuffer;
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
/*     */ @Deprecated
/*     */ public abstract class AbstractSessionOutputBuffer
/*     */   implements SessionOutputBuffer, BufferInfo
/*     */ {
/*  66 */   private static final byte[] CRLF = new byte[] { 13, 10 };
/*     */   
/*     */   private OutputStream outstream;
/*     */   
/*     */   private ByteArrayBuffer buffer;
/*     */   
/*     */   private Charset charset;
/*     */   
/*     */   private boolean ascii;
/*     */   
/*     */   private int minChunkLimit;
/*     */   
/*     */   private HttpTransportMetricsImpl metrics;
/*     */   
/*     */   private CodingErrorAction onMalformedCharAction;
/*     */   
/*     */   private CodingErrorAction onUnmappableCharAction;
/*     */   
/*     */   private CharsetEncoder encoder;
/*     */   private ByteBuffer bbuf;
/*     */   
/*     */   protected AbstractSessionOutputBuffer(OutputStream outstream, int buffersize, Charset charset, int minChunkLimit, CodingErrorAction malformedCharAction, CodingErrorAction unmappableCharAction) {
/*  88 */     Args.notNull(outstream, "Input stream");
/*  89 */     Args.notNegative(buffersize, "Buffer size");
/*  90 */     this.outstream = outstream;
/*  91 */     this.buffer = new ByteArrayBuffer(buffersize);
/*  92 */     this.charset = (charset != null) ? charset : Consts.ASCII;
/*  93 */     this.ascii = this.charset.equals(Consts.ASCII);
/*  94 */     this.encoder = null;
/*  95 */     this.minChunkLimit = (minChunkLimit >= 0) ? minChunkLimit : 512;
/*  96 */     this.metrics = createTransportMetrics();
/*  97 */     this.onMalformedCharAction = (malformedCharAction != null) ? malformedCharAction : CodingErrorAction.REPORT;
/*     */     
/*  99 */     this.onUnmappableCharAction = (unmappableCharAction != null) ? unmappableCharAction : CodingErrorAction.REPORT;
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractSessionOutputBuffer() {}
/*     */ 
/*     */   
/*     */   protected void init(OutputStream outstream, int buffersize, HttpParams params) {
/* 107 */     Args.notNull(outstream, "Input stream");
/* 108 */     Args.notNegative(buffersize, "Buffer size");
/* 109 */     Args.notNull(params, "HTTP parameters");
/* 110 */     this.outstream = outstream;
/* 111 */     this.buffer = new ByteArrayBuffer(buffersize);
/* 112 */     String charset = (String)params.getParameter("http.protocol.element-charset");
/* 113 */     this.charset = (charset != null) ? Charset.forName(charset) : Consts.ASCII;
/* 114 */     this.ascii = this.charset.equals(Consts.ASCII);
/* 115 */     this.encoder = null;
/* 116 */     this.minChunkLimit = params.getIntParameter("http.connection.min-chunk-limit", 512);
/* 117 */     this.metrics = createTransportMetrics();
/* 118 */     CodingErrorAction a1 = (CodingErrorAction)params.getParameter("http.malformed.input.action");
/*     */     
/* 120 */     this.onMalformedCharAction = (a1 != null) ? a1 : CodingErrorAction.REPORT;
/* 121 */     CodingErrorAction a2 = (CodingErrorAction)params.getParameter("http.unmappable.input.action");
/*     */     
/* 123 */     this.onUnmappableCharAction = (a2 != null) ? a2 : CodingErrorAction.REPORT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected HttpTransportMetricsImpl createTransportMetrics() {
/* 130 */     return new HttpTransportMetricsImpl();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int capacity() {
/* 137 */     return this.buffer.capacity();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int length() {
/* 144 */     return this.buffer.length();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() {
/* 151 */     return capacity() - length();
/*     */   }
/*     */   
/*     */   protected void flushBuffer() throws IOException {
/* 155 */     int len = this.buffer.length();
/* 156 */     if (len > 0) {
/* 157 */       this.outstream.write(this.buffer.buffer(), 0, len);
/* 158 */       this.buffer.clear();
/* 159 */       this.metrics.incrementBytesTransferred(len);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void flush() throws IOException {
/* 164 */     flushBuffer();
/* 165 */     this.outstream.flush();
/*     */   }
/*     */   
/*     */   public void write(byte[] b, int off, int len) throws IOException {
/* 169 */     if (b == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 175 */     if (len > this.minChunkLimit || len > this.buffer.capacity()) {
/*     */       
/* 177 */       flushBuffer();
/*     */       
/* 179 */       this.outstream.write(b, off, len);
/* 180 */       this.metrics.incrementBytesTransferred(len);
/*     */     } else {
/*     */       
/* 183 */       int freecapacity = this.buffer.capacity() - this.buffer.length();
/* 184 */       if (len > freecapacity)
/*     */       {
/* 186 */         flushBuffer();
/*     */       }
/*     */       
/* 189 */       this.buffer.append(b, off, len);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void write(byte[] b) throws IOException {
/* 194 */     if (b == null) {
/*     */       return;
/*     */     }
/* 197 */     write(b, 0, b.length);
/*     */   }
/*     */   
/*     */   public void write(int b) throws IOException {
/* 201 */     if (this.buffer.isFull()) {
/* 202 */       flushBuffer();
/*     */     }
/* 204 */     this.buffer.append(b);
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
/*     */   public void writeLine(String s) throws IOException {
/* 217 */     if (s == null) {
/*     */       return;
/*     */     }
/* 220 */     if (s.length() > 0) {
/* 221 */       if (this.ascii) {
/* 222 */         for (int i = 0; i < s.length(); i++) {
/* 223 */           write(s.charAt(i));
/*     */         }
/*     */       } else {
/* 226 */         CharBuffer cbuf = CharBuffer.wrap(s);
/* 227 */         writeEncoded(cbuf);
/*     */       } 
/*     */     }
/* 230 */     write(CRLF);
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
/*     */   public void writeLine(CharArrayBuffer charbuffer) throws IOException {
/* 243 */     if (charbuffer == null) {
/*     */       return;
/*     */     }
/* 246 */     if (this.ascii) {
/* 247 */       int off = 0;
/* 248 */       int remaining = charbuffer.length();
/* 249 */       while (remaining > 0) {
/* 250 */         int chunk = this.buffer.capacity() - this.buffer.length();
/* 251 */         chunk = Math.min(chunk, remaining);
/* 252 */         if (chunk > 0) {
/* 253 */           this.buffer.append(charbuffer, off, chunk);
/*     */         }
/* 255 */         if (this.buffer.isFull()) {
/* 256 */           flushBuffer();
/*     */         }
/* 258 */         off += chunk;
/* 259 */         remaining -= chunk;
/*     */       } 
/*     */     } else {
/* 262 */       CharBuffer cbuf = CharBuffer.wrap(charbuffer.buffer(), 0, charbuffer.length());
/* 263 */       writeEncoded(cbuf);
/*     */     } 
/* 265 */     write(CRLF);
/*     */   }
/*     */   
/*     */   private void writeEncoded(CharBuffer cbuf) throws IOException {
/* 269 */     if (!cbuf.hasRemaining()) {
/*     */       return;
/*     */     }
/* 272 */     if (this.encoder == null) {
/* 273 */       this.encoder = this.charset.newEncoder();
/* 274 */       this.encoder.onMalformedInput(this.onMalformedCharAction);
/* 275 */       this.encoder.onUnmappableCharacter(this.onUnmappableCharAction);
/*     */     } 
/* 277 */     if (this.bbuf == null) {
/* 278 */       this.bbuf = ByteBuffer.allocate(1024);
/*     */     }
/* 280 */     this.encoder.reset();
/* 281 */     while (cbuf.hasRemaining()) {
/* 282 */       CoderResult coderResult = this.encoder.encode(cbuf, this.bbuf, true);
/* 283 */       handleEncodingResult(coderResult);
/*     */     } 
/* 285 */     CoderResult result = this.encoder.flush(this.bbuf);
/* 286 */     handleEncodingResult(result);
/* 287 */     this.bbuf.clear();
/*     */   }
/*     */   
/*     */   private void handleEncodingResult(CoderResult result) throws IOException {
/* 291 */     if (result.isError()) {
/* 292 */       result.throwException();
/*     */     }
/* 294 */     this.bbuf.flip();
/* 295 */     while (this.bbuf.hasRemaining()) {
/* 296 */       write(this.bbuf.get());
/*     */     }
/* 298 */     this.bbuf.compact();
/*     */   }
/*     */   
/*     */   public HttpTransportMetrics getMetrics() {
/* 302 */     return this.metrics;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\io\AbstractSessionOutputBuffer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */