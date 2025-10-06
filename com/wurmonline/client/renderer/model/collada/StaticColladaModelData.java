/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StaticColladaModelData
/*     */   extends AbstractColladaModelData
/*     */ {
/*     */   private boolean disableSharing = false;
/*     */   
/*     */   public StaticColladaModelData(ResourceUrl url, ColladaModel model) {
/*  41 */     super(url, model);
/*     */   }
/*     */ 
/*     */   
/*     */   public StaticColladaModelData(ResourceUrl url, StaticColladaModelData modelData) {
/*  46 */     super(url, new ColladaModel(modelData.getModel()));
/*     */     
/*  48 */     this.disableSharing = modelData.disableSharing;
/*  49 */     this.bounds = modelData.bounds;
/*  50 */     this.pickingBound = modelData.pickingBound;
/*  51 */     this.canRenderSubMeshes = modelData.canRenderSubMeshes;
/*     */ 
/*     */     
/*  54 */     preloadTextures(false);
/*     */     
/*  56 */     loadTexture(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StaticColladaModelData getCopy() {
/*  63 */     return new StaticColladaModelData(getUrl(), this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/*  69 */     super.init();
/*     */ 
/*     */     
/*  72 */     boolean isVegetation = false;
/*  73 */     boolean isMasked = this.model.isMasked();
/*     */     
/*  75 */     this.canRenderSubMeshes = false;
/*     */     
/*  77 */     for (ColladaGeometry geometry : getModel().getGeometryArray()) {
/*     */       
/*  79 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/*  81 */         if (mesh.getName().contains("Fruit"))
/*     */         {
/*  83 */           this.disableSharing = true;
/*     */         }
/*     */         
/*  86 */         if (mesh.getMeshType() == TriangleMesh.MeshType.Normal || mesh.getMeshType() == TriangleMesh.MeshType.SubMesh) {
/*     */           
/*  88 */           mesh.optimize();
/*  89 */           mesh.setAllowSlim(true);
/*     */ 
/*     */           
/*  92 */           if (isMasked) {
/*  93 */             mesh.setMaskedMaterial();
/*     */           } else {
/*  95 */             mesh.setDefaultMaterial();
/*     */           } 
/*     */         } 
/*  98 */         if (mesh.getMeshType() == TriangleMesh.MeshType.SubMesh)
/*     */         {
/* 100 */           this.canRenderSubMeshes = true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unload() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, float time, TriangleMesh.LODLevel currentLodLevel) {
/* 115 */     COLLADA_MODEL_RENDER.renderModel(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, mode, currentLodLevel, rarity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 121 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNull(String nullName, AbstractModelData attachment) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeNull(String nullName) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCollada() {
/* 140 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isShareable() {
/* 146 */     return (!this.disableSharing && !this.model.getCanHaveMountItems());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getCantBeBaked() {
/* 152 */     return this.model.getCantBeBaked();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\StaticColladaModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */