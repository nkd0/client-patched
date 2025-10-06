/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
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
/*     */ public class ModelDecorator
/*     */   extends TileDecorator
/*     */ {
/*     */   private final ModelResourceWrapper[] models;
/*     */   private final boolean rotatedByTerrain;
/*     */   private int maxNumberOfModel;
/*     */   private String modelName;
/*     */   private boolean shouldLoadModel = true;
/*     */   private boolean forceModelOnTile = false;
/*     */   private final RenderState renderState;
/*     */   private final Matrix modelMatrix;
/*     */   private float roll;
/*     */   private float pitch;
/*     */   final RenderVector calcNormal;
/*     */   
/*     */   public ModelDecorator(int numberOfModels, String modelName, boolean rotatedByTerrain, int maxNumberOfModelSparse, int maxNumberOfModelMedium, int maxNumberOfModelDense, int maxNumberOfModelExtreme, boolean forceModelOnTile) {
/*  67 */     this.roll = 0.0F;
/*  68 */     this.pitch = 0.0F;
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
/* 142 */     this.calcNormal = new RenderVector(); this.models = new ModelResourceWrapper[numberOfModels]; this.modelName = modelName; this.rotatedByTerrain = rotatedByTerrain; this.forceModelOnTile = forceModelOnTile; if (Options.tileDecorations.value() == 1) { this.maxNumberOfModel = maxNumberOfModelSparse; } else if (Options.tileDecorations.value() == 2) { this.maxNumberOfModel = maxNumberOfModelMedium; }
/*     */     else if (Options.tileDecorations.value() == 3) { this.maxNumberOfModel = maxNumberOfModelDense; }
/*     */     else if (Options.tileDecorations.value() == 4) { this.maxNumberOfModel = maxNumberOfModelExtreme; }
/*     */     else { this.maxNumberOfModel = 0; }
/* 146 */      this.renderState = new RenderState(); this.renderState.alphatest = Primitive.TestFunc.GREATER; this.renderState.alphaval = 0.5F; this.modelMatrix = new Matrix(); } private final void setPitchRoll(float[] normal, float yaw) { this.calcNormal.set(normal[0], 0.0F, normal[2]);
/*     */     
/* 148 */     float cosangleX = RenderVector.dotProduct(this.calcNormal.normalize(), RenderVector.AXIS_Z);
/* 149 */     float angleX = (float)Math.toDegrees(Math.acos(cosangleX));
/*     */     
/* 151 */     this.calcNormal.set(0.0F, normal[1], normal[2]);
/*     */     
/* 153 */     float cosangleY = RenderVector.dotProduct(this.calcNormal.normalize(), RenderVector.AXIS_Z);
/* 154 */     float angleY = (float)Math.toDegrees(Math.acos(cosangleY));
/*     */ 
/*     */ 
/*     */     
/* 158 */     float xModelRotAmount = (float)Math.cos(Math.toRadians((yaw - 270.0F)));
/* 159 */     float yModelRotAmount = (float)Math.cos(Math.toRadians((yaw - 180.0F)));
/*     */ 
/*     */     
/* 162 */     float newPitch = -Math.signum(normal[0]) * angleX * xModelRotAmount - Math.signum(normal[1]) * angleY * yModelRotAmount;
/*     */     
/* 164 */     this.pitch = newPitch;
/* 165 */     float newRoll = Math.signum(normal[0]) * angleX * yModelRotAmount - Math.signum(normal[1]) * angleY * xModelRotAmount;
/*     */     
/* 167 */     this.roll = newRoll; }
/*     */    private void loadModels() {
/*     */     if (this.models.length > 1) {
/*     */       for (int i = 0; i < this.models.length; i++)
/*     */         this.models[i] = ModelResourceLoader.getModel(this.modelName + (i + 1) + this.world.getSeasonManager().getSeasonAppendix()); 
/*     */     } else if (this.models.length == 1) {
/*     */       this.models[0] = ModelResourceLoader.getModel(this.modelName + this.world.getSeasonManager().getSeasonAppendix());
/*     */     } 
/*     */   } public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/* 176 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpriteTextureName() {
/* 188 */     return null;
/*     */   }
/*     */   
/*     */   public final void render(Queue queue) {
/*     */     if (this.shouldLoadModel) {
/*     */       this.shouldLoadModel = false;
/*     */       loadModels();
/*     */     } 
/*     */     if (this.maxNumberOfModel <= 0)
/*     */       return; 
/*     */     int numberOfModels = random.nextInt(this.maxNumberOfModel) + 1;
/*     */     float[] terrainNormal = this.rotatedByTerrain ? new float[3] : null;
/*     */     for (int i = 0; i < numberOfModels; i++) {
/*     */       float x, y;
/*     */       int modelNumber = random.nextInt(this.models.length);
/*     */       ModelResourceWrapper currentModel = this.models[modelNumber];
/*     */       if (this.forceModelOnTile) {
/*     */         x = (0.1F + this.xTile + random.nextFloat() * 0.8F) * 4.0F;
/*     */         y = (0.1F + this.yTile + random.nextFloat() * 0.8F) * 4.0F;
/*     */       } else {
/*     */         x = (this.xTile + random.nextFloat()) * 4.0F;
/*     */         y = (this.yTile + random.nextFloat()) * 4.0F;
/*     */       } 
/*     */       float h = this.nearTerrainBuffer.getInterpolatedHeight(x, y);
/*     */       float s = 1.5F + random.nextFloat() * 2.0F;
/*     */       float rot = random.nextFloat() * 360.0F;
/*     */       if (this.rotatedByTerrain) {
/*     */         this.world.getNearTerrainBuffer().getRealNormal(x, y, terrainNormal);
/*     */         setPitchRoll(terrainNormal, rot);
/*     */       } 
/*     */       if (currentModel != null && currentModel.isLoaded()) {
/*     */         Matrix tmpMatrix = Matrix.createIdentity();
/*     */         tmpMatrix.fromTranslationRotationAndNonUniformScale(x - this.world.getRenderOriginX(), h, y - this.world.getRenderOriginY(), (float)Math.toRadians(this.pitch), (float)Math.toRadians(rot), (float)Math.toRadians(this.roll), s, s, s);
/*     */         currentModel.render(queue, tmpMatrix, null, null, null, null, this.renderState, ModelRenderMode.RENDER_NORMAL, 0, 1.0F, TriangleMesh.LODLevel.NONE);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void gameTick() {}
/*     */   
/*     */   public void frameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\ModelDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */