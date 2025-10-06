/*     */ package org.apache.http.client.entity;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.InputStream;
/*     */ import java.io.Serializable;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.entity.BasicHttpEntity;
/*     */ import org.apache.http.entity.ByteArrayEntity;
/*     */ import org.apache.http.entity.ContentType;
/*     */ import org.apache.http.entity.FileEntity;
/*     */ import org.apache.http.entity.InputStreamEntity;
/*     */ import org.apache.http.entity.SerializableEntity;
/*     */ import org.apache.http.entity.StringEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityBuilder
/*     */ {
/*     */   private String text;
/*     */   private byte[] binary;
/*     */   private InputStream stream;
/*     */   private List<NameValuePair> parameters;
/*     */   private Serializable serializable;
/*     */   private File file;
/*     */   private ContentType contentType;
/*     */   private String contentEncoding;
/*     */   private boolean chunked;
/*     */   private boolean gzipCompress;
/*     */   
/*     */   public static EntityBuilder create() {
/*  83 */     return new EntityBuilder();
/*     */   }
/*     */   
/*     */   private void clearContent() {
/*  87 */     this.text = null;
/*  88 */     this.binary = null;
/*  89 */     this.stream = null;
/*  90 */     this.parameters = null;
/*  91 */     this.serializable = null;
/*  92 */     this.file = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getText() {
/*  99 */     return this.text;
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
/*     */   public EntityBuilder setText(String text) {
/* 112 */     clearContent();
/* 113 */     this.text = text;
/* 114 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBinary() {
/* 122 */     return this.binary;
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
/*     */   public EntityBuilder setBinary(byte[] binary) {
/* 135 */     clearContent();
/* 136 */     this.binary = binary;
/* 137 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream getStream() {
/* 145 */     return this.stream;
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
/*     */   public EntityBuilder setStream(InputStream stream) {
/* 158 */     clearContent();
/* 159 */     this.stream = stream;
/* 160 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NameValuePair> getParameters() {
/* 169 */     return this.parameters;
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
/*     */   public EntityBuilder setParameters(List<NameValuePair> parameters) {
/* 181 */     clearContent();
/* 182 */     this.parameters = parameters;
/* 183 */     return this;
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
/*     */   public EntityBuilder setParameters(NameValuePair... parameters) {
/* 195 */     return setParameters(Arrays.asList(parameters));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Serializable getSerializable() {
/* 203 */     return this.serializable;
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
/*     */   public EntityBuilder setSerializable(Serializable serializable) {
/* 216 */     clearContent();
/* 217 */     this.serializable = serializable;
/* 218 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public File getFile() {
/* 226 */     return this.file;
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
/*     */   public EntityBuilder setFile(File file) {
/* 239 */     clearContent();
/* 240 */     this.file = file;
/* 241 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ContentType getContentType() {
/* 248 */     return this.contentType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityBuilder setContentType(ContentType contentType) {
/* 255 */     this.contentType = contentType;
/* 256 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getContentEncoding() {
/* 263 */     return this.contentEncoding;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityBuilder setContentEncoding(String contentEncoding) {
/* 270 */     this.contentEncoding = contentEncoding;
/* 271 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isChunked() {
/* 278 */     return this.chunked;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityBuilder chunked() {
/* 285 */     this.chunked = true;
/* 286 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isGzipCompress() {
/* 293 */     return this.gzipCompress;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityBuilder gzipCompress() {
/* 300 */     this.gzipCompress = true;
/* 301 */     return this;
/*     */   }
/*     */   
/*     */   private ContentType getContentOrDefault(ContentType def) {
/* 305 */     return (this.contentType != null) ? this.contentType : def;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpEntity build() {
/*     */     BasicHttpEntity basicHttpEntity;
/* 313 */     if (this.text != null) {
/* 314 */       StringEntity stringEntity = new StringEntity(this.text, getContentOrDefault(ContentType.DEFAULT_TEXT));
/* 315 */     } else if (this.binary != null) {
/* 316 */       ByteArrayEntity byteArrayEntity = new ByteArrayEntity(this.binary, getContentOrDefault(ContentType.DEFAULT_BINARY));
/* 317 */     } else if (this.stream != null) {
/* 318 */       InputStreamEntity inputStreamEntity = new InputStreamEntity(this.stream, -1L, getContentOrDefault(ContentType.DEFAULT_BINARY));
/* 319 */     } else if (this.parameters != null) {
/* 320 */       UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(this.parameters, (this.contentType != null) ? this.contentType.getCharset() : null);
/*     */     }
/* 322 */     else if (this.serializable != null) {
/* 323 */       SerializableEntity serializableEntity = new SerializableEntity(this.serializable);
/* 324 */       serializableEntity.setContentType(ContentType.DEFAULT_BINARY.toString());
/* 325 */     } else if (this.file != null) {
/* 326 */       FileEntity fileEntity = new FileEntity(this.file, getContentOrDefault(ContentType.DEFAULT_BINARY));
/*     */     } else {
/* 328 */       basicHttpEntity = new BasicHttpEntity();
/*     */     } 
/* 330 */     if (basicHttpEntity.getContentType() != null && this.contentType != null) {
/* 331 */       basicHttpEntity.setContentType(this.contentType.toString());
/*     */     }
/* 333 */     basicHttpEntity.setContentEncoding(this.contentEncoding);
/* 334 */     basicHttpEntity.setChunked(this.chunked);
/* 335 */     if (this.gzipCompress) {
/* 336 */       return (HttpEntity)new GzipCompressingEntity((HttpEntity)basicHttpEntity);
/*     */     }
/* 338 */     return (HttpEntity)basicHttpEntity;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\client\entity\EntityBuilder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */