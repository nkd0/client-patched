/*     */ package org.apache.http.client.utils;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.net.URI;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.Charset;
/*     */ import java.util.ArrayList;
/*     */ import java.util.BitSet;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Scanner;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.entity.ContentType;
/*     */ import org.apache.http.message.BasicNameValuePair;
/*     */ import org.apache.http.message.ParserCursor;
/*     */ import org.apache.http.message.TokenParser;
/*     */ import org.apache.http.protocol.HTTP;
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
/*     */ public class URLEncodedUtils
/*     */ {
/*     */   public static final String CONTENT_TYPE = "application/x-www-form-urlencoded";
/*     */   private static final char QP_SEP_A = '&';
/*     */   private static final char QP_SEP_S = ';';
/*     */   private static final String NAME_VALUE_SEPARATOR = "=";
/*     */   
/*     */   public static List<NameValuePair> parse(URI uri, String charsetName) {
/*  77 */     return parse(uri, (charsetName != null) ? Charset.forName(charsetName) : null);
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
/*     */   public static List<NameValuePair> parse(URI uri, Charset charset) {
/*  98 */     Args.notNull(uri, "URI");
/*  99 */     String query = uri.getRawQuery();
/* 100 */     if (query != null && !query.isEmpty()) {
/* 101 */       return parse(query, charset);
/*     */     }
/* 103 */     return Collections.emptyList();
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
/*     */   public static List<NameValuePair> parse(HttpEntity entity) throws IOException {
/*     */     CharArrayBuffer buf;
/* 120 */     Args.notNull(entity, "HTTP entity");
/* 121 */     ContentType contentType = ContentType.get(entity);
/* 122 */     if (contentType == null || !contentType.getMimeType().equalsIgnoreCase("application/x-www-form-urlencoded")) {
/* 123 */       return Collections.emptyList();
/*     */     }
/* 125 */     long len = entity.getContentLength();
/* 126 */     Args.check((len <= 2147483647L), "HTTP entity is too large");
/* 127 */     Charset charset = (contentType.getCharset() != null) ? contentType.getCharset() : HTTP.DEF_CONTENT_CHARSET;
/* 128 */     InputStream instream = entity.getContent();
/* 129 */     if (instream == null) {
/* 130 */       return Collections.emptyList();
/*     */     }
/*     */     
/*     */     try {
/* 134 */       buf = new CharArrayBuffer((len > 0L) ? (int)len : 1024);
/* 135 */       Reader reader = new InputStreamReader(instream, charset);
/* 136 */       char[] tmp = new char[1024];
/*     */       int l;
/* 138 */       while ((l = reader.read(tmp)) != -1) {
/* 139 */         buf.append(tmp, 0, l);
/*     */       }
/*     */     } finally {
/*     */       
/* 143 */       instream.close();
/*     */     } 
/* 145 */     if (buf.length() == 0) {
/* 146 */       return Collections.emptyList();
/*     */     }
/* 148 */     return parse(buf, charset, new char[] { '&' });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEncoded(HttpEntity entity) {
/* 156 */     Args.notNull(entity, "HTTP entity");
/* 157 */     Header h = entity.getContentType();
/* 158 */     if (h != null) {
/* 159 */       HeaderElement[] elems = h.getElements();
/* 160 */       if (elems.length > 0) {
/* 161 */         String contentType = elems[0].getName();
/* 162 */         return contentType.equalsIgnoreCase("application/x-www-form-urlencoded");
/*     */       } 
/*     */     } 
/* 165 */     return false;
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
/*     */   @Deprecated
/*     */   public static void parse(List<NameValuePair> parameters, Scanner scanner, String charset) {
/* 188 */     parse(parameters, scanner, "[&;]", charset);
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
/*     */   
/*     */   @Deprecated
/*     */   public static void parse(List<NameValuePair> parameters, Scanner scanner, String parameterSepartorPattern, String charset) {
/* 215 */     scanner.useDelimiter(parameterSepartorPattern);
/* 216 */     while (scanner.hasNext()) {
/*     */ 
/*     */       
/* 219 */       String name, value, token = scanner.next();
/* 220 */       int i = token.indexOf("=");
/* 221 */       if (i != -1) {
/* 222 */         name = decodeFormFields(token.substring(0, i).trim(), charset);
/* 223 */         value = decodeFormFields(token.substring(i + 1).trim(), charset);
/*     */       } else {
/* 225 */         name = decodeFormFields(token.trim(), charset);
/* 226 */         value = null;
/*     */       } 
/* 228 */       parameters.add(new BasicNameValuePair(name, value));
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
/*     */ 
/*     */   
/*     */   public static List<NameValuePair> parse(String s, Charset charset) {
/* 245 */     if (s == null) {
/* 246 */       return Collections.emptyList();
/*     */     }
/* 248 */     CharArrayBuffer buffer = new CharArrayBuffer(s.length());
/* 249 */     buffer.append(s);
/* 250 */     return parse(buffer, charset, new char[] { '&', ';' });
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
/*     */   public static List<NameValuePair> parse(String s, Charset charset, char... separators) {
/* 268 */     if (s == null) {
/* 269 */       return Collections.emptyList();
/*     */     }
/* 271 */     CharArrayBuffer buffer = new CharArrayBuffer(s.length());
/* 272 */     buffer.append(s);
/* 273 */     return parse(buffer, charset, separators);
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
/*     */   public static List<NameValuePair> parse(CharArrayBuffer buf, Charset charset, char... separators) {
/* 292 */     Args.notNull(buf, "Char array buffer");
/* 293 */     TokenParser tokenParser = TokenParser.INSTANCE;
/* 294 */     BitSet delimSet = new BitSet();
/* 295 */     for (char separator : separators) {
/* 296 */       delimSet.set(separator);
/*     */     }
/* 298 */     ParserCursor cursor = new ParserCursor(0, buf.length());
/* 299 */     List<NameValuePair> list = new ArrayList<NameValuePair>();
/* 300 */     while (!cursor.atEnd()) {
/* 301 */       delimSet.set(61);
/* 302 */       String name = tokenParser.parseToken(buf, cursor, delimSet);
/* 303 */       String value = null;
/* 304 */       if (!cursor.atEnd()) {
/* 305 */         int delim = buf.charAt(cursor.getPos());
/* 306 */         cursor.updatePos(cursor.getPos() + 1);
/* 307 */         if (delim == 61) {
/* 308 */           delimSet.clear(61);
/* 309 */           value = tokenParser.parseValue(buf, cursor, delimSet);
/* 310 */           if (!cursor.atEnd()) {
/* 311 */             cursor.updatePos(cursor.getPos() + 1);
/*     */           }
/*     */         } 
/*     */       } 
/* 315 */       if (!name.isEmpty()) {
/* 316 */         list.add(new BasicNameValuePair(decodeFormFields(name, charset), decodeFormFields(value, charset)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 321 */     return list;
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
/*     */   public static String format(List<? extends NameValuePair> parameters, String charset) {
/* 335 */     return format(parameters, '&', charset);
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
/*     */   public static String format(List<? extends NameValuePair> parameters, char parameterSeparator, String charset) {
/* 353 */     StringBuilder result = new StringBuilder();
/* 354 */     for (NameValuePair parameter : parameters) {
/* 355 */       String encodedName = encodeFormFields(parameter.getName(), charset);
/* 356 */       String encodedValue = encodeFormFields(parameter.getValue(), charset);
/* 357 */       if (result.length() > 0) {
/* 358 */         result.append(parameterSeparator);
/*     */       }
/* 360 */       result.append(encodedName);
/* 361 */       if (encodedValue != null) {
/* 362 */         result.append("=");
/* 363 */         result.append(encodedValue);
/*     */       } 
/*     */     } 
/* 366 */     return result.toString();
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
/*     */   public static String format(Iterable<? extends NameValuePair> parameters, Charset charset) {
/* 382 */     return format(parameters, '&', charset);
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
/*     */   public static String format(Iterable<? extends NameValuePair> parameters, char parameterSeparator, Charset charset) {
/* 400 */     Args.notNull(parameters, "Parameters");
/* 401 */     StringBuilder result = new StringBuilder();
/* 402 */     for (NameValuePair parameter : parameters) {
/* 403 */       String encodedName = encodeFormFields(parameter.getName(), charset);
/* 404 */       String encodedValue = encodeFormFields(parameter.getValue(), charset);
/* 405 */       if (result.length() > 0) {
/* 406 */         result.append(parameterSeparator);
/*     */       }
/* 408 */       result.append(encodedName);
/* 409 */       if (encodedValue != null) {
/* 410 */         result.append("=");
/* 411 */         result.append(encodedValue);
/*     */       } 
/*     */     } 
/* 414 */     return result.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 423 */   private static final BitSet UNRESERVED = new BitSet(256);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 429 */   private static final BitSet PUNCT = new BitSet(256);
/*     */ 
/*     */   
/* 432 */   private static final BitSet USERINFO = new BitSet(256);
/*     */ 
/*     */   
/* 435 */   private static final BitSet PATHSAFE = new BitSet(256);
/*     */ 
/*     */   
/* 438 */   private static final BitSet URIC = new BitSet(256);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 448 */   private static final BitSet RESERVED = new BitSet(256);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 455 */   private static final BitSet URLENCODER = new BitSet(256);
/*     */   private static final int RADIX = 16;
/*     */   
/*     */   static {
/*     */     int i;
/* 460 */     for (i = 97; i <= 122; i++) {
/* 461 */       UNRESERVED.set(i);
/*     */     }
/* 463 */     for (i = 65; i <= 90; i++) {
/* 464 */       UNRESERVED.set(i);
/*     */     }
/*     */     
/* 467 */     for (i = 48; i <= 57; i++) {
/* 468 */       UNRESERVED.set(i);
/*     */     }
/* 470 */     UNRESERVED.set(95);
/* 471 */     UNRESERVED.set(45);
/* 472 */     UNRESERVED.set(46);
/* 473 */     UNRESERVED.set(42);
/* 474 */     URLENCODER.or(UNRESERVED);
/* 475 */     UNRESERVED.set(33);
/* 476 */     UNRESERVED.set(126);
/* 477 */     UNRESERVED.set(39);
/* 478 */     UNRESERVED.set(40);
/* 479 */     UNRESERVED.set(41);
/*     */     
/* 481 */     PUNCT.set(44);
/* 482 */     PUNCT.set(59);
/* 483 */     PUNCT.set(58);
/* 484 */     PUNCT.set(36);
/* 485 */     PUNCT.set(38);
/* 486 */     PUNCT.set(43);
/* 487 */     PUNCT.set(61);
/*     */     
/* 489 */     USERINFO.or(UNRESERVED);
/* 490 */     USERINFO.or(PUNCT);
/*     */ 
/*     */     
/* 493 */     PATHSAFE.or(UNRESERVED);
/* 494 */     PATHSAFE.set(47);
/* 495 */     PATHSAFE.set(59);
/* 496 */     PATHSAFE.set(58);
/* 497 */     PATHSAFE.set(64);
/* 498 */     PATHSAFE.set(38);
/* 499 */     PATHSAFE.set(61);
/* 500 */     PATHSAFE.set(43);
/* 501 */     PATHSAFE.set(36);
/* 502 */     PATHSAFE.set(44);
/*     */     
/* 504 */     RESERVED.set(59);
/* 505 */     RESERVED.set(47);
/* 506 */     RESERVED.set(63);
/* 507 */     RESERVED.set(58);
/* 508 */     RESERVED.set(64);
/* 509 */     RESERVED.set(38);
/* 510 */     RESERVED.set(61);
/* 511 */     RESERVED.set(43);
/* 512 */     RESERVED.set(36);
/* 513 */     RESERVED.set(44);
/* 514 */     RESERVED.set(91);
/* 515 */     RESERVED.set(93);
/*     */     
/* 517 */     URIC.or(RESERVED);
/* 518 */     URIC.or(UNRESERVED);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String urlEncode(String content, Charset charset, BitSet safechars, boolean blankAsPlus) {
/* 528 */     if (content == null) {
/* 529 */       return null;
/*     */     }
/* 531 */     StringBuilder buf = new StringBuilder();
/* 532 */     ByteBuffer bb = charset.encode(content);
/* 533 */     while (bb.hasRemaining()) {
/* 534 */       int b = bb.get() & 0xFF;
/* 535 */       if (safechars.get(b)) {
/* 536 */         buf.append((char)b); continue;
/* 537 */       }  if (blankAsPlus && b == 32) {
/* 538 */         buf.append('+'); continue;
/*     */       } 
/* 540 */       buf.append("%");
/* 541 */       char hex1 = Character.toUpperCase(Character.forDigit(b >> 4 & 0xF, 16));
/* 542 */       char hex2 = Character.toUpperCase(Character.forDigit(b & 0xF, 16));
/* 543 */       buf.append(hex1);
/* 544 */       buf.append(hex2);
/*     */     } 
/*     */     
/* 547 */     return buf.toString();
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
/*     */   private static String urlDecode(String content, Charset charset, boolean plusAsBlank) {
/* 562 */     if (content == null) {
/* 563 */       return null;
/*     */     }
/* 565 */     ByteBuffer bb = ByteBuffer.allocate(content.length());
/* 566 */     CharBuffer cb = CharBuffer.wrap(content);
/* 567 */     while (cb.hasRemaining()) {
/* 568 */       char c = cb.get();
/* 569 */       if (c == '%' && cb.remaining() >= 2) {
/* 570 */         char uc = cb.get();
/* 571 */         char lc = cb.get();
/* 572 */         int u = Character.digit(uc, 16);
/* 573 */         int l = Character.digit(lc, 16);
/* 574 */         if (u != -1 && l != -1) {
/* 575 */           bb.put((byte)((u << 4) + l)); continue;
/*     */         } 
/* 577 */         bb.put((byte)37);
/* 578 */         bb.put((byte)uc);
/* 579 */         bb.put((byte)lc); continue;
/*     */       } 
/* 581 */       if (plusAsBlank && c == '+') {
/* 582 */         bb.put((byte)32); continue;
/*     */       } 
/* 584 */       bb.put((byte)c);
/*     */     } 
/*     */     
/* 587 */     bb.flip();
/* 588 */     return charset.decode(bb).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String decodeFormFields(String content, String charset) {
/* 599 */     if (content == null) {
/* 600 */       return null;
/*     */     }
/* 602 */     return urlDecode(content, (charset != null) ? Charset.forName(charset) : Consts.UTF_8, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String decodeFormFields(String content, Charset charset) {
/* 613 */     if (content == null) {
/* 614 */       return null;
/*     */     }
/* 616 */     return urlDecode(content, (charset != null) ? charset : Consts.UTF_8, true);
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
/*     */   private static String encodeFormFields(String content, String charset) {
/* 631 */     if (content == null) {
/* 632 */       return null;
/*     */     }
/* 634 */     return urlEncode(content, (charset != null) ? Charset.forName(charset) : Consts.UTF_8, URLENCODER, true);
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
/*     */   private static String encodeFormFields(String content, Charset charset) {
/* 649 */     if (content == null) {
/* 650 */       return null;
/*     */     }
/* 652 */     return urlEncode(content, (charset != null) ? charset : Consts.UTF_8, URLENCODER, true);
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
/*     */   static String encUserInfo(String content, Charset charset) {
/* 665 */     return urlEncode(content, charset, USERINFO, false);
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
/*     */   static String encUric(String content, Charset charset) {
/* 678 */     return urlEncode(content, charset, URIC, false);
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
/*     */   static String encPath(String content, Charset charset) {
/* 691 */     return urlEncode(content, charset, PATHSAFE, false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\clien\\utils\URLEncodedUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */