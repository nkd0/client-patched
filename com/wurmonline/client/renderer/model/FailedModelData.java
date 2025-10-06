/*     */ package com.wurmonline.client.renderer.model;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.math.Vector;
/*     */ 
/*     */ public final class FailedModelData
/*     */   extends AbstractModelData
/*     */ {
/*     */   private final Throwable cause;
/*     */   
/*     */   public FailedModelData(ResourceUrl url, Throwable cause) {
/*  18 */     super(url);
/*  19 */     this.cause = cause;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FailedModelData getCopy() {
/*  25 */     return new FailedModelData(getUrl(), this.cause);
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isLoaded() {
/*  30 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init() {
/*  36 */     System.out.println("Error while loading " + getUrl());
/*  37 */     this.cause.printStackTrace();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void unload() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, Matrix model, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, float time, TriangleMesh.LODLevel currentLodLevel) {
/*  48 */     ModelResourceLoader.getBrokenModel().render(queue, model, color, emissive, null, null, state, mode, rarity, time, currentLodLevel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyAnimation(AnimationData openAnimation, float value) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/*  67 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getBounds() {
/*  76 */     return new ModelDataBounds(-1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getPickingBounds() {
/*  85 */     return new ModelDataBounds(-1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasNull(String nullName) {
/*  91 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNull(String nullName, AbstractModelData attachment) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeNull(String nullName) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullOffset(String nullName, Vector result) {
/* 108 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getOriginalNullOffset(String nullName, Vector result) {
/* 115 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullScale(String nullName) {
/* 125 */     return new Vector(1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\FailedModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */