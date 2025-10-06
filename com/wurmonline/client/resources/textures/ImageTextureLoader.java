/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.renderer.backend.Backend;
/*    */ import java.awt.image.BufferedImage;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ImageTextureLoader
/*    */ {
/*    */   public static void deleteTexture(ImageTexture texture) {
/* 26 */     if (Options.SHOW_MODEL_LOADING)
/*    */     {
/* 28 */       System.out.println("Unloading " + texture);
/*    */     }
/*    */     
/* 31 */     GL11.glDeleteTextures(texture.getId());
/*    */   }
/*    */ 
/*    */   
/*    */   public static ImageTexture loadNowrapNearestTexture(BufferedImage targetImage, boolean anisotropicFiltering) {
/* 36 */     return loadTexture(targetImage, TextureLoader.Filter.NEAREST, false, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ImageTexture loadNowrapMipmapTexture(BufferedImage targetImage, boolean anisotropicFiltering) {
/* 41 */     return loadTexture(targetImage, TextureLoader.Filter.MIPMAP, false, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ImageTexture loadMipmapMegaTexture(BufferedImage targetImage, boolean anisotropicFiltering) {
/* 46 */     return loadTexture(targetImage, TextureLoader.Filter.MIPMAP, false, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ImageTexture loadLinearMegaTexture(BufferedImage targetImage, boolean anisotropicFiltering) {
/* 51 */     return loadTexture(targetImage, TextureLoader.Filter.LINEAR, false, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static ImageTexture loadTexture(BufferedImage targetImage, TextureLoader.Filter filter, boolean useWrap, boolean anisotropicFiltering) {
/* 58 */     PreProcessedTextureData data = TextureLoader.preprocessImage(targetImage, true);
/* 59 */     boolean isGLThread = Backend.isGLThread();
/*    */     
/* 61 */     int textureId = isGLThread ? GL11.glGenTextures() : -1;
/* 62 */     ImageTexture texture = new ImageTexture(textureId, data);
/*    */     
/* 64 */     if (Options.SHOW_MODEL_LOADING)
/*    */     {
/* 66 */       System.out.println("Loading " + texture);
/*    */     }
/*    */     
/* 69 */     if (isGLThread) {
/* 70 */       TextureLoader.initTexture(texture, data, filter, false, useWrap, anisotropicFiltering);
/*    */     } else {
/* 72 */       texture.deferInit(data, filter, false, useWrap, anisotropicFiltering);
/*    */     } 
/* 74 */     return texture;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ImageTextureLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */