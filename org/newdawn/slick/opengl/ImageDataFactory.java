/*    */ package org.newdawn.slick.opengl;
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
/*    */ 
/*    */ 
/*    */ public class ImageDataFactory
/*    */ {
/*    */   public static LoadableImageData getImageDataFor(String ref) {
/*    */     LoadableImageData imageData;
/* 18 */     ref = ref.toLowerCase();
/*    */     
/* 20 */     if (ref.endsWith(".tga")) {
/* 21 */       imageData = new TGAImageData();
/*    */     } else {
/* 23 */       imageData = new ImageIOImageData();
/*    */     } 
/*    */     
/* 26 */     return imageData;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\ImageDataFactory.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */