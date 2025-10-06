/*     */ package org.apache.http.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.charset.UnsupportedCharsetException;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.ParseException;
/*     */ import org.apache.http.entity.ContentType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class EntityUtils
/*     */ {
/*     */   public static void consumeQuietly(HttpEntity entity) {
/*     */     try {
/*  67 */       consume(entity);
/*  68 */     } catch (IOException ignore) {}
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
/*     */   public static void consume(HttpEntity entity) throws IOException {
/*  82 */     if (entity == null) {
/*     */       return;
/*     */     }
/*  85 */     if (entity.isStreaming()) {
/*  86 */       InputStream instream = entity.getContent();
/*  87 */       if (instream != null) {
/*  88 */         instream.close();
/*     */       }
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
/*     */   public static void updateEntity(HttpResponse response, HttpEntity entity) throws IOException {
/* 106 */     Args.notNull(response, "Response");
/* 107 */     consume(response.getEntity());
/* 108 */     response.setEntity(entity);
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
/*     */   public static byte[] toByteArray(HttpEntity entity) throws IOException {
/* 121 */     Args.notNull(entity, "Entity");
/* 122 */     InputStream instream = entity.getContent();
/* 123 */     if (instream == null) {
/* 124 */       return null;
/*     */     }
/*     */     try {
/* 127 */       Args.check((entity.getContentLength() <= 2147483647L), "HTTP entity too large to be buffered in memory");
/*     */       
/* 129 */       int i = (int)entity.getContentLength();
/* 130 */       if (i < 0) {
/* 131 */         i = 4096;
/*     */       }
/* 133 */       ByteArrayBuffer buffer = new ByteArrayBuffer(i);
/* 134 */       byte[] tmp = new byte[4096];
/*     */       int l;
/* 136 */       while ((l = instream.read(tmp)) != -1) {
/* 137 */         buffer.append(tmp, 0, l);
/*     */       }
/* 139 */       return buffer.toByteArray();
/*     */     } finally {
/* 141 */       instream.close();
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
/*     */   @Deprecated
/*     */   public static String getContentCharSet(HttpEntity entity) throws ParseException {
/* 157 */     Args.notNull(entity, "Entity");
/* 158 */     String charset = null;
/* 159 */     if (entity.getContentType() != null) {
/* 160 */       HeaderElement[] values = entity.getContentType().getElements();
/* 161 */       if (values.length > 0) {
/* 162 */         NameValuePair param = values[0].getParameterByName("charset");
/* 163 */         if (param != null) {
/* 164 */           charset = param.getValue();
/*     */         }
/*     */       } 
/*     */     } 
/* 168 */     return charset;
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
/*     */   @Deprecated
/*     */   public static String getContentMimeType(HttpEntity entity) throws ParseException {
/* 185 */     Args.notNull(entity, "Entity");
/* 186 */     String mimeType = null;
/* 187 */     if (entity.getContentType() != null) {
/* 188 */       HeaderElement[] values = entity.getContentType().getElements();
/* 189 */       if (values.length > 0) {
/* 190 */         mimeType = values[0].getName();
/*     */       }
/*     */     } 
/* 193 */     return mimeType;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static String toString(HttpEntity entity, ContentType contentType) throws IOException {
/* 199 */     InputStream instream = entity.getContent();
/* 200 */     if (instream == null) {
/* 201 */       return null;
/*     */     }
/*     */     try {
/* 204 */       Args.check((entity.getContentLength() <= 2147483647L), "HTTP entity too large to be buffered in memory");
/*     */       
/* 206 */       int i = (int)entity.getContentLength();
/* 207 */       if (i < 0) {
/* 208 */         i = 4096;
/*     */       }
/* 210 */       Charset charset = null;
/* 211 */       if (contentType != null) {
/* 212 */         charset = contentType.getCharset();
/* 213 */         if (charset == null) {
/* 214 */           ContentType defaultContentType = ContentType.getByMimeType(contentType.getMimeType());
/* 215 */           charset = (defaultContentType != null) ? defaultContentType.getCharset() : null;
/*     */         } 
/*     */       } 
/* 218 */       if (charset == null) {
/* 219 */         charset = HTTP.DEF_CONTENT_CHARSET;
/*     */       }
/* 221 */       Reader reader = new InputStreamReader(instream, charset);
/* 222 */       CharArrayBuffer buffer = new CharArrayBuffer(i);
/* 223 */       char[] tmp = new char[1024];
/*     */       int l;
/* 225 */       while ((l = reader.read(tmp)) != -1) {
/* 226 */         buffer.append(tmp, 0, l);
/*     */       }
/* 228 */       return buffer.toString();
/*     */     } finally {
/* 230 */       instream.close();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String toString(HttpEntity entity, Charset defaultCharset) throws IOException, ParseException {
/* 252 */     Args.notNull(entity, "Entity");
/* 253 */     ContentType contentType = null;
/*     */     try {
/* 255 */       contentType = ContentType.get(entity);
/* 256 */     } catch (UnsupportedCharsetException ex) {
/* 257 */       if (defaultCharset == null) {
/* 258 */         throw new UnsupportedEncodingException(ex.getMessage());
/*     */       }
/*     */     } 
/* 261 */     if (contentType != null) {
/* 262 */       if (contentType.getCharset() == null) {
/* 263 */         contentType = contentType.withCharset(defaultCharset);
/*     */       }
/*     */     } else {
/* 266 */       contentType = ContentType.DEFAULT_TEXT.withCharset(defaultCharset);
/*     */     } 
/* 268 */     return toString(entity, contentType);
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
/*     */   public static String toString(HttpEntity entity, String defaultCharset) throws IOException, ParseException {
/* 288 */     return toString(entity, (defaultCharset != null) ? Charset.forName(defaultCharset) : null);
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
/*     */   public static String toString(HttpEntity entity) throws IOException, ParseException {
/* 305 */     Args.notNull(entity, "Entity");
/* 306 */     return toString(entity, ContentType.get(entity));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\htt\\util\EntityUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */