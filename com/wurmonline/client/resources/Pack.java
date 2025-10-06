/*     */ package com.wurmonline.client.resources;
/*     */ 
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class Pack
/*     */ {
/*     */   private static final String MAPPING_FILE_URL = "mappings.txt";
/*  24 */   private final Map<String, ResourceUrl> resourceUrls = new HashMap<>(500);
/*     */ 
/*     */   
/*     */   private String name;
/*     */ 
/*     */   
/*     */   Pack(String aName) {
/*  31 */     this.name = aName;
/*     */   }
/*     */   
/*     */   void init(Resources owner) {
/*     */     BufferedReader br;
/*  36 */     ResourceUrl mappingFileUrl = new PackResourceUrl(this, "mappings.txt");
/*  37 */     if (!mappingFileUrl.exists()) {
/*     */       
/*  39 */       owner.logPackMessage(this, "Mappings file not found.");
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/*  46 */       br = new BufferedReader(new InputStreamReader(mappingFileUrl.openStream()));
/*     */     }
/*  48 */     catch (IOException e) {
/*     */       
/*  50 */       owner.logPackMessage(this, "Error while accessing mappings file, see earlier log entry.");
/*  51 */       System.out.println("Error while accessing mappings file in " + getName());
/*  52 */       e.printStackTrace();
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/*  58 */       String line = "";
/*  59 */       while ((line = br.readLine()) != null)
/*     */       {
/*     */         
/*  62 */         line = line.trim();
/*     */ 
/*     */         
/*  65 */         if (line.length() == 0 || line.startsWith("#") || line.startsWith("//")) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*  71 */         int eqPos = line.indexOf('=');
/*  72 */         if (eqPos == -1) {
/*     */           
/*  74 */           owner.logPackMessage(this, "Malformed entry <" + line + ">");
/*     */           
/*     */           continue;
/*     */         } 
/*  78 */         String resourceName = line.substring(0, eqPos).trim();
/*  79 */         String resourceFilePath = line.substring(eqPos + 1).trim();
/*     */         
/*  81 */         ResourceUrl url = new PackResourceUrl(this, resourceFilePath);
/*     */         
/*  83 */         if (!url.exists()) {
/*     */           
/*  85 */           owner.logPackMessage(this, "Mapping <" + resourceName + "> references missing resource <" + url + ">.");
/*     */           
/*     */           continue;
/*     */         } 
/*  89 */         if (resourceName.endsWith("."))
/*     */         {
/*  91 */           owner.logPackMessage(this, "Mapping <" + resourceName + "> is malformed.");
/*     */         }
/*     */         
/*  94 */         ResourceUrl oldUrl = this.resourceUrls.put(resourceName, url);
/*     */         
/*  96 */         if (oldUrl != null)
/*     */         {
/*  98 */           owner.logPackMessage(this, "Mapping <" + resourceName + "> is duplicated, <" + url + "> overrides <" + oldUrl + ">.");
/*     */         }
/*     */       }
/*     */     
/* 102 */     } catch (IOException e) {
/*     */       
/* 104 */       owner.logPackMessage(this, "Error while reading mappings, see earlier log entry.");
/* 105 */       System.out.println("Error while reading mappings in " + getName());
/* 106 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 111 */       br.close();
/*     */     }
/* 113 */     catch (IOException e) {
/*     */       
/* 115 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   ResourceUrl getResource(String resourceName) {
/* 121 */     return this.resourceUrls.get(resourceName);
/*     */   }
/*     */ 
/*     */   
/*     */   String getName() {
/* 126 */     return this.name;
/*     */   }
/*     */   
/*     */   abstract void close();
/*     */   
/*     */   abstract InputStream openStream(String paramString) throws IOException;
/*     */   
/*     */   abstract long getSize(String paramString);
/*     */   
/*     */   abstract boolean contains(String paramString);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\Pack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */