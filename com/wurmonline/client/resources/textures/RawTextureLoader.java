/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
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
/*    */ public final class RawTextureLoader
/*    */ {
/*    */   public static void deleteTexture(RawTexture texture) {
/* 24 */     if (Options.SHOW_MODEL_LOADING)
/*    */     {
/* 26 */       System.out.println("Unloading " + texture);
/*    */     }
/*    */     
/* 29 */     GL11.glDeleteTextures(texture.getId());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newLinearTexture(int size, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 37 */     return newLinearTexture(size, size, hasAlpha, useWrap, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newNearestTexture(int size, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 43 */     return newNearestTexture(size, size, hasAlpha, useWrap, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newMipmapTexture(int size, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 49 */     return newMipmapTexture(size, size, hasAlpha, useWrap, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newLinearTexture(int width, int height, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 55 */     return newTexture(width, height, hasAlpha, useWrap, TextureLoader.Filter.LINEAR, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newNearestTexture(int width, int height, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 61 */     return newTexture(width, height, hasAlpha, useWrap, TextureLoader.Filter.NEAREST, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static RawTexture newMipmapTexture(int width, int height, boolean hasAlpha, boolean useWrap, boolean anisotropicFiltering) {
/* 67 */     return newTexture(width, height, hasAlpha, useWrap, TextureLoader.Filter.MIPMAP, anisotropicFiltering);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static RawTexture newTexture(int width, int height, boolean hasAlpha, boolean useWrap, TextureLoader.Filter filter, boolean anisotropicFiltering) {
/* 73 */     int byteCount = width * height * (hasAlpha ? 4 : 3);
/*    */     
/* 75 */     PreProcessedTextureData data = new PreProcessedTextureData(new byte[byteCount], width, height, hasAlpha);
/*    */     
/* 77 */     int textureId = GL11.glGenTextures();
/* 78 */     RawTexture texture = new RawTexture(textureId, data);
/*    */     
/* 80 */     if (Options.SHOW_MODEL_LOADING)
/*    */     {
/* 82 */       System.out.println("Loading texture " + texture);
/*    */     }
/*    */     
/* 85 */     if (!TextureLoader.initTexture(texture, data, filter, false, useWrap, anisotropicFiltering)) {
/*    */       
/* 87 */       if (Options.SHOW_MODEL_LOADING)
/*    */       {
/* 89 */         System.out.println("Failed initializing texture " + texture);
/*    */       }
/* 91 */       deleteTexture(texture);
/* 92 */       return null;
/*    */     } 
/*    */     
/* 95 */     return texture;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\RawTextureLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */