/*    */ package org.newdawn.slick.util;
/*    */ 
/*    */ import java.io.BufferedInputStream;
/*    */ import java.io.File;
/*    */ import java.io.InputStream;
/*    */ import java.net.URL;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ResourceLoader
/*    */ {
/* 17 */   private static ArrayList locations = new ArrayList();
/*    */   
/*    */   static {
/* 20 */     locations.add(new ClasspathLocation());
/* 21 */     locations.add(new FileSystemLocation(new File(".")));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void addResourceLocation(ResourceLocation location) {
/* 30 */     locations.add(location);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void removeResourceLocation(ResourceLocation location) {
/* 39 */     locations.remove(location);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void removeAllResourceLocations() {
/* 47 */     locations.clear();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static InputStream getResourceAsStream(String ref) {
/* 57 */     InputStream in = null;
/*    */     
/* 59 */     for (int i = 0; i < locations.size(); i++) {
/* 60 */       ResourceLocation location = locations.get(i);
/* 61 */       in = location.getResourceAsStream(ref);
/* 62 */       if (in != null) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 67 */     if (in == null)
/*    */     {
/* 69 */       throw new RuntimeException("Resource not found: " + ref);
/*    */     }
/*    */     
/* 72 */     return new BufferedInputStream(in);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static URL getResource(String ref) {
/* 83 */     URL url = null;
/*    */     
/* 85 */     for (int i = 0; i < locations.size(); i++) {
/* 86 */       ResourceLocation location = locations.get(i);
/* 87 */       url = location.getResource(ref);
/* 88 */       if (url != null) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 93 */     if (url == null)
/*    */     {
/* 95 */       throw new RuntimeException("Resource not found: " + ref);
/*    */     }
/*    */     
/* 98 */     return url;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slic\\util\ResourceLoader.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */