/*    */ package org.newdawn.slick.util;
/*    */ 
/*    */ import java.io.InputStream;
/*    */ import java.net.URL;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClasspathLocation
/*    */   implements ResourceLocation
/*    */ {
/*    */   public URL getResource(String ref) {
/* 14 */     String cpRef = ref.replace('\\', '/');
/* 15 */     return ResourceLoader.class.getClassLoader().getResource(cpRef);
/*    */   }
/*    */   
/*    */   public InputStream getResourceAsStream(String ref) {
/* 19 */     String cpRef = ref.replace('\\', '/');
/* 20 */     return ResourceLoader.class.getClassLoader().getResourceAsStream(cpRef);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slic\\util\ClasspathLocation.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */