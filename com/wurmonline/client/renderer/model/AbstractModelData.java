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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractModelData
/*     */ {
/*     */   private final ResourceUrl url;
/*     */   
/*     */   public AbstractModelData(ResourceUrl url) {
/*  28 */     this.url = url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void unload();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void init();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void render(Queue paramQueue, Matrix paramMatrix, Color paramColor1, Color paramColor2, Color paramColor3, Color paramColor4, RenderState paramRenderState, ModelRenderMode paramModelRenderMode, int paramInt, float paramFloat, TriangleMesh.LODLevel paramLODLevel);
/*     */ 
/*     */ 
/*     */   
/*     */   public final ResourceUrl getUrl() {
/*  49 */     return this.url;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getScene() {
/*  54 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollada() {
/*  59 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isXSI() {
/*  64 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShareable() {
/*  69 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract AbstractModelData getCopy();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasAnimation() {
/*  84 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract AnimationData getAnimation(String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract ModelDataBounds getBounds();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract ModelDataBounds getPickingBounds();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean hasNull(String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void addNull(String paramString, AbstractModelData paramAbstractModelData);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void removeNull(String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract Vector getNullOffset(String paramString, Vector paramVector);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract Vector getOriginalNullOffset(String paramString, Vector paramVector);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract Vector getNullScale(String paramString);
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getCantBeBaked() {
/* 135 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean useWindAsRotation() {
/* 140 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\AbstractModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */