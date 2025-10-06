/*    */ package org.newdawn.slick.opengl;
/*    */ 
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class GLUtils
/*    */ {
/*    */   public static void checkGLContext() {
/*    */     try {
/* 17 */       GL11.glGetError();
/* 18 */     } catch (NullPointerException e) {
/* 19 */       throw new RuntimeException("OpenGL based resources (images, fonts, sprites etc) must be loaded as part of init() or the game loop. They cannot be loaded before initialisation.");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\GLUtils.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */