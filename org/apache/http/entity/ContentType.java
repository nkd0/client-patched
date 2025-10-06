/*     */ package org.apache.http.entity;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.charset.UnsupportedCharsetException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.ParseException;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.message.BasicHeaderValueFormatter;
/*     */ import org.apache.http.message.BasicHeaderValueParser;
/*     */ import org.apache.http.message.BasicNameValuePair;
/*     */ import org.apache.http.message.ParserCursor;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
/*     */ import org.apache.http.util.TextUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public final class ContentType
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -7768694718232371896L;
/*  72 */   public static final ContentType APPLICATION_ATOM_XML = create("application/atom+xml", Consts.ISO_8859_1);
/*     */   
/*  74 */   public static final ContentType APPLICATION_FORM_URLENCODED = create("application/x-www-form-urlencoded", Consts.ISO_8859_1);
/*     */   
/*  76 */   public static final ContentType APPLICATION_JSON = create("application/json", Consts.UTF_8);
/*     */   
/*  78 */   public static final ContentType APPLICATION_OCTET_STREAM = create("application/octet-stream", (Charset)null);
/*     */   
/*  80 */   public static final ContentType APPLICATION_SVG_XML = create("application/svg+xml", Consts.ISO_8859_1);
/*     */   
/*  82 */   public static final ContentType APPLICATION_XHTML_XML = create("application/xhtml+xml", Consts.ISO_8859_1);
/*     */   
/*  84 */   public static final ContentType APPLICATION_XML = create("application/xml", Consts.ISO_8859_1);
/*     */   
/*  86 */   public static final ContentType MULTIPART_FORM_DATA = create("multipart/form-data", Consts.ISO_8859_1);
/*     */   
/*  88 */   public static final ContentType TEXT_HTML = create("text/html", Consts.ISO_8859_1);
/*     */   
/*  90 */   public static final ContentType TEXT_PLAIN = create("text/plain", Consts.ISO_8859_1);
/*     */   
/*  92 */   public static final ContentType TEXT_XML = create("text/xml", Consts.ISO_8859_1);
/*     */   
/*  94 */   public static final ContentType WILDCARD = create("*/*", (Charset)null);
/*     */ 
/*     */   
/*     */   private static final Map<String, ContentType> CONTENT_TYPE_MAP;
/*     */ 
/*     */   
/*     */   static {
/* 101 */     ContentType[] contentTypes = { APPLICATION_ATOM_XML, APPLICATION_FORM_URLENCODED, APPLICATION_JSON, APPLICATION_SVG_XML, APPLICATION_XHTML_XML, APPLICATION_XML, MULTIPART_FORM_DATA, TEXT_HTML, TEXT_PLAIN, TEXT_XML };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     HashMap<String, ContentType> map = new HashMap<String, ContentType>();
/* 113 */     for (ContentType contentType : contentTypes) {
/* 114 */       map.put(contentType.getMimeType(), contentType);
/*     */     }
/* 116 */     CONTENT_TYPE_MAP = Collections.unmodifiableMap(map);
/*     */   }
/*     */ 
/*     */   
/* 120 */   public static final ContentType DEFAULT_TEXT = TEXT_PLAIN;
/* 121 */   public static final ContentType DEFAULT_BINARY = APPLICATION_OCTET_STREAM;
/*     */   
/*     */   private final String mimeType;
/*     */   
/*     */   private final Charset charset;
/*     */   
/*     */   private final NameValuePair[] params;
/*     */   
/*     */   ContentType(String mimeType, Charset charset) {
/* 130 */     this.mimeType = mimeType;
/* 131 */     this.charset = charset;
/* 132 */     this.params = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ContentType(String mimeType, Charset charset, NameValuePair[] params) {
/* 139 */     this.mimeType = mimeType;
/* 140 */     this.charset = charset;
/* 141 */     this.params = params;
/*     */   }
/*     */   
/*     */   public String getMimeType() {
/* 145 */     return this.mimeType;
/*     */   }
/*     */   
/*     */   public Charset getCharset() {
/* 149 */     return this.charset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameter(String name) {
/* 156 */     Args.notEmpty(name, "Parameter name");
/* 157 */     if (this.params == null) {
/* 158 */       return null;
/*     */     }
/* 160 */     for (NameValuePair param : this.params) {
/* 161 */       if (param.getName().equalsIgnoreCase(name)) {
/* 162 */         return param.getValue();
/*     */       }
/*     */     } 
/* 165 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 174 */     CharArrayBuffer buf = new CharArrayBuffer(64);
/* 175 */     buf.append(this.mimeType);
/* 176 */     if (this.params != null) {
/* 177 */       buf.append("; ");
/* 178 */       BasicHeaderValueFormatter.INSTANCE.formatParameters(buf, this.params, false);
/* 179 */     } else if (this.charset != null) {
/* 180 */       buf.append("; charset=");
/* 181 */       buf.append(this.charset.name());
/*     */     } 
/* 183 */     return buf.toString();
/*     */   }
/*     */   
/*     */   private static boolean valid(String s) {
/* 187 */     for (int i = 0; i < s.length(); i++) {
/* 188 */       char ch = s.charAt(i);
/* 189 */       if (ch == '"' || ch == ',' || ch == ';') {
/* 190 */         return false;
/*     */       }
/*     */     } 
/* 193 */     return true;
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
/*     */   public static ContentType create(String mimeType, Charset charset) {
/* 205 */     String normalizedMimeType = ((String)Args.notBlank(mimeType, "MIME type")).toLowerCase(Locale.ROOT);
/* 206 */     Args.check(valid(normalizedMimeType), "MIME type may not contain reserved characters");
/* 207 */     return new ContentType(normalizedMimeType, charset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ContentType create(String mimeType) {
/* 218 */     return create(mimeType, (Charset)null);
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
/*     */   public static ContentType create(String mimeType, String charset) throws UnsupportedCharsetException {
/* 234 */     return create(mimeType, !TextUtils.isBlank(charset) ? Charset.forName(charset) : null);
/*     */   }
/*     */   
/*     */   private static ContentType create(HeaderElement helem, boolean strict) {
/* 238 */     return create(helem.getName(), helem.getParameters(), strict);
/*     */   }
/*     */   
/*     */   private static ContentType create(String mimeType, NameValuePair[] params, boolean strict) {
/* 242 */     Charset charset = null;
/* 243 */     for (NameValuePair param : params) {
/* 244 */       if (param.getName().equalsIgnoreCase("charset")) {
/* 245 */         String s = param.getValue();
/* 246 */         if (!TextUtils.isBlank(s)) {
/*     */           try {
/* 248 */             charset = Charset.forName(s);
/* 249 */           } catch (UnsupportedCharsetException ex) {
/* 250 */             if (strict) {
/* 251 */               throw ex;
/*     */             }
/*     */           } 
/*     */         }
/*     */         break;
/*     */       } 
/*     */     } 
/* 258 */     return new ContentType(mimeType, charset, (params != null && params.length > 0) ? params : null);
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
/*     */   public static ContentType create(String mimeType, NameValuePair... params) throws UnsupportedCharsetException {
/* 273 */     String type = ((String)Args.notBlank(mimeType, "MIME type")).toLowerCase(Locale.ROOT);
/* 274 */     Args.check(valid(type), "MIME type may not contain reserved characters");
/* 275 */     return create(mimeType, params, true);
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
/*     */   public static ContentType parse(String s) throws ParseException, UnsupportedCharsetException {
/* 290 */     Args.notNull(s, "Content type");
/* 291 */     CharArrayBuffer buf = new CharArrayBuffer(s.length());
/* 292 */     buf.append(s);
/* 293 */     ParserCursor cursor = new ParserCursor(0, s.length());
/* 294 */     HeaderElement[] elements = BasicHeaderValueParser.INSTANCE.parseElements(buf, cursor);
/* 295 */     if (elements.length > 0) {
/* 296 */       return create(elements[0], true);
/*     */     }
/* 298 */     throw new ParseException("Invalid content type: " + s);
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
/*     */   public static ContentType get(HttpEntity entity) throws ParseException, UnsupportedCharsetException {
/* 316 */     if (entity == null) {
/* 317 */       return null;
/*     */     }
/* 319 */     Header header = entity.getContentType();
/* 320 */     if (header != null) {
/* 321 */       HeaderElement[] elements = header.getElements();
/* 322 */       if (elements.length > 0) {
/* 323 */         return create(elements[0], true);
/*     */       }
/*     */     } 
/* 326 */     return null;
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
/*     */   public static ContentType getLenient(HttpEntity entity) {
/* 340 */     if (entity == null) {
/* 341 */       return null;
/*     */     }
/* 343 */     Header header = entity.getContentType();
/* 344 */     if (header != null) {
/*     */       try {
/* 346 */         HeaderElement[] elements = header.getElements();
/* 347 */         if (elements.length > 0) {
/* 348 */           return create(elements[0], false);
/*     */         }
/* 350 */       } catch (ParseException ex) {
/* 351 */         return null;
/*     */       } 
/*     */     }
/* 354 */     return null;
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
/*     */   public static ContentType getOrDefault(HttpEntity entity) throws ParseException, UnsupportedCharsetException {
/* 370 */     ContentType contentType = get(entity);
/* 371 */     return (contentType != null) ? contentType : DEFAULT_TEXT;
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
/*     */   public static ContentType getLenientOrDefault(HttpEntity entity) throws ParseException, UnsupportedCharsetException {
/* 385 */     ContentType contentType = get(entity);
/* 386 */     return (contentType != null) ? contentType : DEFAULT_TEXT;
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
/*     */   public static ContentType getByMimeType(String mimeType) {
/* 399 */     if (mimeType == null) {
/* 400 */       return null;
/*     */     }
/* 402 */     return CONTENT_TYPE_MAP.get(mimeType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ContentType withCharset(Charset charset) {
/* 413 */     return create(getMimeType(), charset);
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
/*     */   public ContentType withCharset(String charset) {
/* 426 */     return create(getMimeType(), charset);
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
/*     */   public ContentType withParameters(NameValuePair... params) throws UnsupportedCharsetException {
/* 438 */     if (params.length == 0) {
/* 439 */       return this;
/*     */     }
/* 441 */     Map<String, String> paramMap = new LinkedHashMap<String, String>();
/* 442 */     if (this.params != null) {
/* 443 */       for (NameValuePair param : this.params) {
/* 444 */         paramMap.put(param.getName(), param.getValue());
/*     */       }
/*     */     }
/* 447 */     for (NameValuePair param : params) {
/* 448 */       paramMap.put(param.getName(), param.getValue());
/*     */     }
/* 450 */     List<NameValuePair> newParams = new ArrayList<NameValuePair>(paramMap.size() + 1);
/* 451 */     if (this.charset != null && !paramMap.containsKey("charset")) {
/* 452 */       newParams.add(new BasicNameValuePair("charset", this.charset.name()));
/*     */     }
/* 454 */     for (Map.Entry<String, String> entry : paramMap.entrySet()) {
/* 455 */       newParams.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
/*     */     }
/* 457 */     return create(getMimeType(), newParams.<NameValuePair>toArray(new NameValuePair[newParams.size()]), true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\entity\ContentType.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */