/*     */ package com.wurmonline.client.resources;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ final class PackResourceUrl
/*     */   extends ResourceUrl
/*     */ {
/*     */   private Pack pack;
/*     */   private String filePath;
/*     */   private String rawFilePath;
/*     */   private Map<String, String> overrides;
/*     */   
/*     */   PackResourceUrl(Pack aPack, String aFilePath) {
/*  19 */     super(aPack.getName() + ":" + aFilePath);
/*     */     
/*  21 */     this.pack = aPack;
/*  22 */     this.overrides = new HashMap<>();
/*  23 */     this.rawFilePath = aFilePath;
/*     */     
/*  25 */     int qPos = aFilePath.indexOf('?');
/*  26 */     if (qPos == -1) {
/*     */       
/*  28 */       this.filePath = aFilePath;
/*     */     }
/*     */     else {
/*     */       
/*  32 */       this.filePath = aFilePath.substring(0, qPos);
/*     */       
/*  34 */       while (qPos != -1) {
/*     */         
/*  36 */         int qNext = aFilePath.indexOf('&', qPos + 1);
/*  37 */         int qTo = (qNext != -1) ? qNext : aFilePath.length();
/*  38 */         int eq = aFilePath.indexOf('=', qPos + 1);
/*     */         
/*  40 */         if (eq < qTo && eq != -1) {
/*     */           
/*  42 */           String key = aFilePath.substring(qPos + 1, eq);
/*  43 */           String val = aFilePath.substring(eq + 1, qTo);
/*  44 */           this.overrides.put(key, val);
/*     */         }
/*     */         else {
/*     */           
/*  48 */           String key = aFilePath.substring(qPos + 1, qTo);
/*  49 */           this.overrides.put(key, key);
/*     */         } 
/*     */         
/*  52 */         qPos = qNext;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PackResourceUrl derive(String newFilename) {
/*  61 */     int pathEnd = this.filePath.lastIndexOf('/');
/*  62 */     String newPath = this.filePath.substring(0, pathEnd + 1) + newFilename;
/*  63 */     PackResourceUrl newUrl = new PackResourceUrl(this.pack, newPath);
/*     */     
/*  65 */     if (!newUrl.exists())
/*     */     {
/*  67 */       throw GameCrashedException.forFailure("Derived resource " + newUrl + " does not exist (source " + this + ")");
/*     */     }
/*     */     
/*  70 */     return newUrl;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PackResourceUrl changeFilePath(String newFilename) {
/*  76 */     PackResourceUrl newUrl = new PackResourceUrl(this.pack, newFilename);
/*     */     
/*  78 */     if (!newUrl.exists())
/*     */     {
/*  80 */       throw GameCrashedException.forFailure("Changed filepath resource " + newUrl + " does not exist (source " + this + ")");
/*     */     }
/*     */     
/*  83 */     return newUrl;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream openStream() throws IOException {
/*  89 */     return this.pack.openStream(this.filePath);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean exists() {
/*  95 */     return this.pack.contains(this.filePath);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, String> getOverrides() {
/* 101 */     return this.overrides;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFilePath() {
/* 107 */     return this.filePath;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getSize() {
/* 113 */     return this.pack.getSize(this.filePath);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 119 */     if (o instanceof PackResourceUrl) {
/*     */       
/* 121 */       PackResourceUrl other = (PackResourceUrl)o;
/* 122 */       return (this.pack.equals(other.pack) && this.rawFilePath.equals(other.rawFilePath));
/*     */     } 
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 130 */     return this.pack.getName() + ":" + this.rawFilePath;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\PackResourceUrl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */