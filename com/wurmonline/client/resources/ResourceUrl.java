/*    */ package com.wurmonline.client.resources;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ResourceUrl
/*    */ {
/*    */   private final int hash;
/*    */   private boolean isDDSfile;
/*    */   private boolean isGIFfile;
/*    */   
/*    */   ResourceUrl(String name) {
/* 24 */     this.hash = name.hashCode();
/* 25 */     String temp = name;
/* 26 */     this.isDDSfile = temp.toLowerCase(Locale.ROOT).endsWith(".dds");
/* 27 */     this.isGIFfile = temp.toLowerCase(Locale.ROOT).endsWith(".gif");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract ResourceUrl derive(String paramString);
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract ResourceUrl changeFilePath(String paramString);
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract InputStream openStream() throws IOException;
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean exists();
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract String getFilePath();
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract Map<String, String> getOverrides();
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean isDDS() {
/* 57 */     return this.isDDSfile;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean isGIF() {
/* 62 */     return this.isGIFfile;
/*    */   }
/*    */ 
/*    */   
/*    */   abstract long getSize();
/*    */ 
/*    */   
/*    */   public final int hashCode() {
/* 70 */     return this.hash;
/*    */   }
/*    */   
/*    */   public abstract boolean equals(Object paramObject);
/*    */   
/*    */   public abstract String toString();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\ResourceUrl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */