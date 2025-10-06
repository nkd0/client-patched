/*    */ package com.wurmonline.client.resources.textures;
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
/*    */ 
/*    */ public final class ImageTexture
/*    */   extends Texture
/*    */ {
/*    */   private PreProcessedTextureData deferData;
/*    */   private TextureLoader.Filter deferFilter;
/*    */   private boolean deferCompress;
/*    */   private boolean deferWrap;
/*    */   private boolean deferAnisotropicFiltering;
/*    */   
/*    */   public ImageTexture(int id, PreProcessedTextureData data) {
/* 24 */     super(id, data);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void deferInit(PreProcessedTextureData data, TextureLoader.Filter filter, boolean mayCompress, boolean useWrap, boolean anisotropicFiltering) {
/* 30 */     this.deferData = data;
/* 31 */     this.deferFilter = filter;
/* 32 */     this.deferCompress = mayCompress;
/* 33 */     this.deferWrap = useWrap;
/* 34 */     this.deferAnisotropicFiltering = anisotropicFiltering;
/* 35 */     setNeedReinit(true);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void reinit() {
/* 41 */     if (!needReinit()) {
/*    */       return;
/*    */     }
/* 44 */     if (this.id == -1) {
/* 45 */       this.id = GL11.glGenTextures();
/*    */     }
/* 47 */     TextureLoader.initTexture(this, this.deferData, this.deferFilter, this.deferCompress, this.deferWrap, this.deferAnisotropicFiltering);
/*    */     
/* 49 */     super.reinit();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ImageTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */