/*     */ package org.apache.http.util;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.nio.CharBuffer;
/*     */ import org.apache.http.protocol.HTTP;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CharArrayBuffer
/*     */   implements CharSequence, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -6208952725094867135L;
/*     */   private char[] buffer;
/*     */   private int len;
/*     */   
/*     */   public CharArrayBuffer(int capacity) {
/*  55 */     Args.notNegative(capacity, "Buffer capacity");
/*  56 */     this.buffer = new char[capacity];
/*     */   }
/*     */   
/*     */   private void expand(int newlen) {
/*  60 */     char[] newbuffer = new char[Math.max(this.buffer.length << 1, newlen)];
/*  61 */     System.arraycopy(this.buffer, 0, newbuffer, 0, this.len);
/*  62 */     this.buffer = newbuffer;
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
/*     */   public void append(char[] b, int off, int len) {
/*  78 */     if (b == null) {
/*     */       return;
/*     */     }
/*  81 */     if (off < 0 || off > b.length || len < 0 || off + len < 0 || off + len > b.length)
/*     */     {
/*  83 */       throw new IndexOutOfBoundsException("off: " + off + " len: " + len + " b.length: " + b.length);
/*     */     }
/*  85 */     if (len == 0) {
/*     */       return;
/*     */     }
/*  88 */     int newlen = this.len + len;
/*  89 */     if (newlen > this.buffer.length) {
/*  90 */       expand(newlen);
/*     */     }
/*  92 */     System.arraycopy(b, off, this.buffer, this.len, len);
/*  93 */     this.len = newlen;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(String str) {
/* 103 */     String s = (str != null) ? str : "null";
/* 104 */     int strlen = s.length();
/* 105 */     int newlen = this.len + strlen;
/* 106 */     if (newlen > this.buffer.length) {
/* 107 */       expand(newlen);
/*     */     }
/* 109 */     s.getChars(0, strlen, this.buffer, this.len);
/* 110 */     this.len = newlen;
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
/*     */   public void append(CharArrayBuffer b, int off, int len) {
/* 127 */     if (b == null) {
/*     */       return;
/*     */     }
/* 130 */     append(b.buffer, off, len);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(CharArrayBuffer b) {
/* 141 */     if (b == null) {
/*     */       return;
/*     */     }
/* 144 */     append(b.buffer, 0, b.len);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(char ch) {
/* 154 */     int newlen = this.len + 1;
/* 155 */     if (newlen > this.buffer.length) {
/* 156 */       expand(newlen);
/*     */     }
/* 158 */     this.buffer[this.len] = ch;
/* 159 */     this.len = newlen;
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
/*     */   public void append(byte[] b, int off, int len) {
/* 177 */     if (b == null) {
/*     */       return;
/*     */     }
/* 180 */     if (off < 0 || off > b.length || len < 0 || off + len < 0 || off + len > b.length)
/*     */     {
/* 182 */       throw new IndexOutOfBoundsException("off: " + off + " len: " + len + " b.length: " + b.length);
/*     */     }
/* 184 */     if (len == 0) {
/*     */       return;
/*     */     }
/* 187 */     int oldlen = this.len;
/* 188 */     int newlen = oldlen + len;
/* 189 */     if (newlen > this.buffer.length) {
/* 190 */       expand(newlen);
/*     */     }
/* 192 */     for (int i1 = off, i2 = oldlen; i2 < newlen; i1++, i2++) {
/* 193 */       this.buffer[i2] = (char)(b[i1] & 0xFF);
/*     */     }
/* 195 */     this.len = newlen;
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
/*     */   public void append(ByteArrayBuffer b, int off, int len) {
/* 213 */     if (b == null) {
/*     */       return;
/*     */     }
/* 216 */     append(b.buffer(), off, len);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void append(Object obj) {
/* 227 */     append(String.valueOf(obj));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 234 */     this.len = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char[] toCharArray() {
/* 243 */     char[] b = new char[this.len];
/* 244 */     if (this.len > 0) {
/* 245 */       System.arraycopy(this.buffer, 0, b, 0, this.len);
/*     */     }
/* 247 */     return b;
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
/*     */   public char charAt(int i) {
/* 261 */     return this.buffer[i];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char[] buffer() {
/* 270 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int capacity() {
/* 281 */     return this.buffer.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int length() {
/* 290 */     return this.len;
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
/*     */   public void ensureCapacity(int required) {
/* 302 */     if (required <= 0) {
/*     */       return;
/*     */     }
/* 305 */     int available = this.buffer.length - this.len;
/* 306 */     if (required > available) {
/* 307 */       expand(this.len + required);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLength(int len) {
/* 322 */     if (len < 0 || len > this.buffer.length) {
/* 323 */       throw new IndexOutOfBoundsException("len: " + len + " < 0 or > buffer len: " + this.buffer.length);
/*     */     }
/* 325 */     this.len = len;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 335 */     return (this.len == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFull() {
/* 345 */     return (this.len == this.buffer.length);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int indexOf(int ch, int from, int to) {
/* 370 */     int beginIndex = from;
/* 371 */     if (beginIndex < 0) {
/* 372 */       beginIndex = 0;
/*     */     }
/* 374 */     int endIndex = to;
/* 375 */     if (endIndex > this.len) {
/* 376 */       endIndex = this.len;
/*     */     }
/* 378 */     if (beginIndex > endIndex) {
/* 379 */       return -1;
/*     */     }
/* 381 */     for (int i = beginIndex; i < endIndex; i++) {
/* 382 */       if (this.buffer[i] == ch) {
/* 383 */         return i;
/*     */       }
/*     */     } 
/* 386 */     return -1;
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
/*     */   public int indexOf(int ch) {
/* 400 */     return indexOf(ch, 0, this.len);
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
/*     */   public String substring(int beginIndex, int endIndex) {
/* 418 */     if (beginIndex < 0) {
/* 419 */       throw new IndexOutOfBoundsException("Negative beginIndex: " + beginIndex);
/*     */     }
/* 421 */     if (endIndex > this.len) {
/* 422 */       throw new IndexOutOfBoundsException("endIndex: " + endIndex + " > length: " + this.len);
/*     */     }
/* 424 */     if (beginIndex > endIndex) {
/* 425 */       throw new IndexOutOfBoundsException("beginIndex: " + beginIndex + " > endIndex: " + endIndex);
/*     */     }
/* 427 */     return new String(this.buffer, beginIndex, endIndex - beginIndex);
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
/*     */   public String substringTrimmed(int beginIndex, int endIndex) {
/* 447 */     if (beginIndex < 0) {
/* 448 */       throw new IndexOutOfBoundsException("Negative beginIndex: " + beginIndex);
/*     */     }
/* 450 */     if (endIndex > this.len) {
/* 451 */       throw new IndexOutOfBoundsException("endIndex: " + endIndex + " > length: " + this.len);
/*     */     }
/* 453 */     if (beginIndex > endIndex) {
/* 454 */       throw new IndexOutOfBoundsException("beginIndex: " + beginIndex + " > endIndex: " + endIndex);
/*     */     }
/* 456 */     int beginIndex0 = beginIndex;
/* 457 */     int endIndex0 = endIndex;
/* 458 */     while (beginIndex0 < endIndex && HTTP.isWhitespace(this.buffer[beginIndex0])) {
/* 459 */       beginIndex0++;
/*     */     }
/* 461 */     while (endIndex0 > beginIndex0 && HTTP.isWhitespace(this.buffer[endIndex0 - 1])) {
/* 462 */       endIndex0--;
/*     */     }
/* 464 */     return new String(this.buffer, beginIndex0, endIndex0 - beginIndex0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CharSequence subSequence(int beginIndex, int endIndex) {
/* 473 */     if (beginIndex < 0) {
/* 474 */       throw new IndexOutOfBoundsException("Negative beginIndex: " + beginIndex);
/*     */     }
/* 476 */     if (endIndex > this.len) {
/* 477 */       throw new IndexOutOfBoundsException("endIndex: " + endIndex + " > length: " + this.len);
/*     */     }
/* 479 */     if (beginIndex > endIndex) {
/* 480 */       throw new IndexOutOfBoundsException("beginIndex: " + beginIndex + " > endIndex: " + endIndex);
/*     */     }
/* 482 */     return CharBuffer.wrap(this.buffer, beginIndex, endIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 487 */     return new String(this.buffer, 0, this.len);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\htt\\util\CharArrayBuffer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */