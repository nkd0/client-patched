/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import com.wurmonline.client.resources.ResourceUrl;
/*    */ 
/*    */ 
/*    */ public final class ResourceTextureGif
/*    */   extends ResourceTexture
/*    */ {
/*  9 */   private int frames = 1;
/* 10 */   private long frameStartTime = 0L;
/* 11 */   private int currentFrame = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceTextureGif(PreProcessedTextureData data, ResourceUrl url, TextureLoader.Filter filter, boolean mayCompress, boolean useWrap, boolean anisotropicFiltering) {
/* 16 */     super(data, url, filter, mayCompress, useWrap, anisotropicFiltering);
/*    */     
/* 18 */     this.frames = data.getFrames();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void tick() {
/* 25 */     if (this.frames == 1) {
/*    */       return;
/*    */     }
/* 28 */     boolean update = false;
/* 29 */     if (this.currentFrame == -1) {
/*    */       
/* 31 */       this.frameStartTime = System.currentTimeMillis();
/* 32 */       this.currentFrame = 0;
/* 33 */       update = true;
/*    */     } 
/*    */     
/* 36 */     int timing = this.data.getDelay(this.currentFrame) * 10;
/* 37 */     if (System.currentTimeMillis() > this.frameStartTime + timing) {
/*    */       
/* 39 */       this.currentFrame++;
/* 40 */       this.currentFrame %= this.data.getFrames();
/* 41 */       this.frameStartTime = System.currentTimeMillis();
/* 42 */       update = true;
/*    */     } 
/*    */     
/* 45 */     if (update) {
/* 46 */       TextureLoader.updateGifTexture(this, this.data, this.currentFrame);
/*    */     }
/* 48 */     super.tick();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ResourceTextureGif.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */