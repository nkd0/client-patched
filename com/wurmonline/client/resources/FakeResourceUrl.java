/*     */ package com.wurmonline.client.resources;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class FakeResourceUrl
/*     */   extends ResourceUrl
/*     */ {
/*  16 */   private static final Map<String, String> emptyMap = new HashMap<>();
/*     */   
/*     */   private final URL url;
/*     */ 
/*     */   
/*     */   public FakeResourceUrl(URL aUrl) {
/*  22 */     super("null:" + aUrl.getPath());
/*  23 */     this.url = aUrl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourceUrl derive(String newFilename) {
/*     */     try {
/*  31 */       return new FakeResourceUrl(new URL(this.url, newFilename));
/*     */     }
/*  33 */     catch (MalformedURLException e) {
/*     */       
/*  35 */       e.printStackTrace();
/*  36 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourceUrl changeFilePath(String newFilename) {
/*     */     try {
/*  45 */       return new FakeResourceUrl(new URL(this.url, newFilename));
/*     */     }
/*  47 */     catch (MalformedURLException e) {
/*     */       
/*  49 */       e.printStackTrace();
/*  50 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream openStream() throws IOException {
/*  57 */     return this.url.openStream();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean exists() {
/*  63 */     return (getFilePath().length() > 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, String> getOverrides() {
/*  69 */     return emptyMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFilePath() {
/*  75 */     return this.url.getFile();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getSize() {
/*     */     try {
/*  83 */       return this.url.openConnection().getContentLength();
/*     */     }
/*  85 */     catch (IOException e) {
/*     */       
/*  87 */       e.printStackTrace();
/*  88 */       return -1L;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  95 */     if (o instanceof FakeResourceUrl) {
/*     */       
/*  97 */       FakeResourceUrl other = (FakeResourceUrl)o;
/*  98 */       return this.url.equals(other.url);
/*     */     } 
/* 100 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 106 */     return "null:" + this.url;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\FakeResourceUrl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */