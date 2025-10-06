/*    */ package com.wurmonline.client.renderer.terrain;
/*    */ 
/*    */ import com.wurmonline.client.job.Job;
/*    */ import com.wurmonline.client.renderer.Frustum;
/*    */ import com.wurmonline.client.renderer.Matrix;
/*    */ import com.wurmonline.client.renderer.WorldRender;
/*    */ 
/*    */ public abstract class WaterRenderer
/*    */   implements Job {
/*    */   protected final WorldRender worldRenderer;
/*    */   
/*    */   public WaterRenderer(WorldRender worldRenderer) {
/* 13 */     this.worldRenderer = worldRenderer;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void tick() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void renderReflectionTexture(int offscreenSize, Frustum mainfrustum, Frustum reflectionfrustum, Matrix projectionMatrixReflection, Matrix viewMatrixReflectionRender) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void finalizeReflectionTexture(boolean force) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isReflectionOccluded() {
/* 43 */     return false;
/*    */   }
/*    */   
/*    */   public abstract float getWaterLevel(float paramFloat1, float paramFloat2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\WaterRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */