/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ public class BuiltinTexture
/*    */ {
/*  8 */   private static RawTexture whiteTexture = null;
/*  9 */   private static RawTexture flatNormalMap = null;
/* 10 */   private static RawTexture fullColorMask = null;
/*    */ 
/*    */   
/*    */   public static Texture getWhite() {
/* 14 */     if (whiteTexture == null) {
/*    */       
/* 16 */       PreProcessedTextureData data = new PreProcessedTextureData(new byte[] { -1, -1, -1, -1 }, 1, 1, true);
/*    */       
/* 18 */       int textureId = GL11.glGenTextures();
/* 19 */       RawTexture texture = new RawTexture(textureId, data);
/*    */       
/* 21 */       if (!TextureLoader.initTexture(texture, data, TextureLoader.Filter.NEAREST, false, false, false)) {
/*    */         
/* 23 */         System.out.println("Failed initializing builtin white texture");
/* 24 */         GL11.glDeleteTextures(textureId);
/* 25 */         return null;
/*    */       } 
/*    */       
/* 28 */       whiteTexture = texture;
/*    */     } 
/* 30 */     return whiteTexture;
/*    */   }
/*    */ 
/*    */   
/*    */   public static Texture getFlatNormalMap() {
/* 35 */     if (flatNormalMap == null) {
/*    */       
/* 37 */       PreProcessedTextureData data = new PreProcessedTextureData(new byte[] { Byte.MIN_VALUE, Byte.MIN_VALUE, -1, -1 }, 1, 1, true);
/*    */       
/* 39 */       int textureId = GL11.glGenTextures();
/* 40 */       RawTexture texture = new RawTexture(textureId, data);
/*    */       
/* 42 */       if (!TextureLoader.initTexture(texture, data, TextureLoader.Filter.NEAREST, false, false, false)) {
/*    */         
/* 44 */         System.out.println("Failed initializing builtin white texture");
/* 45 */         GL11.glDeleteTextures(textureId);
/* 46 */         return null;
/*    */       } 
/*    */       
/* 49 */       flatNormalMap = texture;
/*    */     } 
/* 51 */     return flatNormalMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public static Texture getFullColorMask() {
/* 56 */     if (fullColorMask == null) {
/*    */       
/* 58 */       PreProcessedTextureData data = new PreProcessedTextureData(new byte[] { -1, 0, 0, 0 }, 1, 1, true);
/*    */       
/* 60 */       int textureId = GL11.glGenTextures();
/* 61 */       RawTexture texture = new RawTexture(textureId, data);
/*    */       
/* 63 */       if (!TextureLoader.initTexture(texture, data, TextureLoader.Filter.NEAREST, false, false, false)) {
/*    */         
/* 65 */         System.out.println("Failed initializing builtin white texture");
/* 66 */         GL11.glDeleteTextures(textureId);
/* 67 */         return null;
/*    */       } 
/*    */       
/* 70 */       fullColorMask = texture;
/*    */     } 
/* 72 */     return fullColorMask;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\BuiltinTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */