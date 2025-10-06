/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.renderer.terrain.TerrainTexture;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.vecmath.Matrix4f;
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
/*     */ public class BridgePartData
/*     */   extends StructureData
/*     */   implements ModelLoadListener
/*     */ {
/*     */   private final BridgeData bridge;
/*     */   private final BridgeConstants.BridgeType type;
/*     */   private final long bridgeId;
/*     */   private final BridgeConstants.BridgeMaterial material;
/*     */   private final BridgeConstants.BridgeState state;
/*     */   private final int dir;
/*     */   private final float rotation;
/*     */   private final float angle;
/*     */   private final float slope;
/*     */   private String modelName;
/*     */   private final boolean isSupport;
/*     */   private String modelExtensionName;
/*     */   private float lowestCorner;
/*     */   private float extensionTop;
/*     */   private final float extensionOffset;
/*     */   private final byte roadType;
/*     */   private ModelResourceWrapper model;
/*  74 */   private ModelResourceWrapper modelExtension = null;
/*     */   
/*     */   float groundHeight;
/*     */   
/*     */   private final Transform renderTransform;
/*     */   
/*     */   private final Matrix renderModelMatrix;
/*     */   private Matrix[] renderModelMatrixSupport;
/*     */   private final Matrix shearMatrix;
/*     */   private final Matrix rotateMatrix;
/*     */   private final Matrix tempMatrix;
/*     */   private final RenderState renderState;
/*     */   private static VertexBuffer pavingVbo;
/*     */   private Matrix pavingMatrix;
/*  88 */   private List<SubPickableUnit> subPickableUnitList = new ArrayList<>();
/*     */   
/*  90 */   private final float HALF_TILE_WIDTH = 2.0F;
/*     */ 
/*     */   
/*     */   private MaterialInstance pavingMaterial;
/*     */ 
/*     */   
/*     */   private MaterialInstance pavingMaterialDeferred;
/*     */ 
/*     */   
/*     */   private boolean dirty = true;
/*     */   
/*     */   private RenderVector[] points;
/*     */ 
/*     */   
/*     */   BridgePartData(long id, BridgeData bridgeData, int x, int y, int realHeight, BridgeConstants.BridgeType bridgeType, BridgeConstants.BridgeMaterial bridgeMaterial, BridgeConstants.BridgeState bridgeState, byte dir, byte slope, byte roadType, byte layer) {
/* 105 */     super(id, x, y, realHeight, layer, true);
/* 106 */     this.bridge = bridgeData;
/* 107 */     this.type = bridgeType;
/* 108 */     this.material = bridgeMaterial;
/* 109 */     this.state = bridgeState;
/* 110 */     this.dir = dir;
/* 111 */     this.rotation = (dir * 45);
/* 112 */     this.slope = slope / 10.0F;
/* 113 */     this.extensionOffset = bridgeMaterial.getExtensionOffset();
/* 114 */     this.angle = (float)Math.toDegrees(Math.atan((slope / 40.0F)));
/* 115 */     this.bridgeId = bridgeData.getId();
/* 116 */     this.isSupport = this.type.isSupportType();
/* 117 */     this.roadType = roadType;
/* 118 */     this.modelExtensionName = "";
/* 119 */     this.modelExtension = null;
/* 120 */     this.extensionTop = 0.0F;
/* 121 */     this.renderTransform = new Transform();
/* 122 */     this.renderModelMatrix = new Matrix();
/* 123 */     this.shearMatrix = new Matrix();
/* 124 */     this.rotateMatrix = new Matrix();
/* 125 */     this.tempMatrix = new Matrix();
/* 126 */     this.renderState = new RenderState();
/*     */     
/* 128 */     if (pavingVbo == null) {
/* 129 */       createPavingVbo();
/*     */     }
/* 131 */     if (!Options.useGLSL.disabled() && !Options.useVBO.disabled()) {
/*     */       
/* 133 */       this.pavingMaterial = Material.load("material.mesh.static").instance();
/* 134 */       if (GLHelper.useDeferredShading())
/* 135 */         this.pavingMaterialDeferred = Material.load("material.gbuffer.static").instance(); 
/*     */     } 
/* 137 */     setupModel();
/*     */   }
/*     */ 
/*     */   
/*     */   private void setupModel() {
/* 142 */     this.modelName = BridgeConstants.BridgeType.getModelName(this.type, this.material, this.state) + ((this.damageState >= 60.0F) ? ".decayed" : "");
/*     */     
/* 144 */     this.model = ModelResourceLoader.getModel(this.modelName);
/*     */     
/* 146 */     if (this.isSupport) {
/*     */       
/* 148 */       this.modelExtensionName = BridgeConstants.BridgeType.getExtensionModelName(this.type, this.material, this.state) + ((this.damageState >= 60.0F) ? ".decayed" : "");
/*     */       
/* 150 */       this.modelExtension = ModelResourceLoader.getModel(this.modelExtensionName);
/*     */     }
/*     */     else {
/*     */       
/* 154 */       this.modelExtensionName = "";
/* 155 */       this.modelExtension = null;
/* 156 */       this.extensionTop = 0.0F;
/*     */     } 
/* 158 */     touch();
/*     */   }
/*     */ 
/*     */   
/*     */   public void initialize() {
/* 163 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 169 */     if (this.dirty) {
/* 170 */       updateTransform();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void preparePick() {
/* 176 */     for (SubPickableUnit subunit : this.subPickableUnitList) {
/* 177 */       subunit.preparePick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateModel() {
/* 183 */     this.model.removeLoadListener(this);
/* 184 */     setupModel();
/* 185 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 192 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 198 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldPickCorner(int direction) {
/* 208 */     if (direction == 0)
/*     */     {
/* 210 */       if (world.getCellRenderer().getBridgePartAt(this.xTile - 1, this.yTile - 1, getLayer()) == null)
/* 211 */         return false; 
/*     */     }
/* 213 */     if (direction == 1)
/*     */     {
/* 215 */       if (world.getCellRenderer().getBridgePartAt(this.xTile + 1, this.yTile - 1, getLayer()) == null)
/* 216 */         return false; 
/*     */     }
/* 218 */     if (direction == 2)
/*     */     {
/* 220 */       if (world.getCellRenderer().getBridgePartAt(this.xTile + 1, this.yTile + 1, getLayer()) == null)
/* 221 */         return false; 
/*     */     }
/* 223 */     if (direction == 3)
/*     */     {
/* 225 */       if (world.getCellRenderer().getBridgePartAt(this.xTile - 1, this.yTile + 1, getLayer()) == null) {
/* 226 */         return false;
/*     */       }
/*     */     }
/* 229 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 235 */     this.model = loadedModel;
/*     */     
/* 237 */     if (this.cell != null)
/*     */     {
/* 239 */       this.cell.structureUpdated(this);
/*     */     }
/* 241 */     if (loadedModel.getModelData() != null && loadedModel.getModelData() instanceof AbstractColladaModelData) {
/*     */       
/* 243 */       if (loadedModel.hasAnimation()) {
/* 244 */         ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*     */       }
/* 246 */       AbstractColladaModelData colladaModelData = (AbstractColladaModelData)loadedModel.getModelData();
/*     */       
/* 248 */       if ((colladaModelData.getModel()).subSelectionProperties != null)
/*     */       {
/* 250 */         for (Map.Entry<String, Integer> subSelection : (Iterable<Map.Entry<String, Integer>>)(colladaModelData.getModel()).subSelectionProperties.entrySet()) {
/*     */           
/* 252 */           String name = subSelection.getKey();
/* 253 */           Integer direction = subSelection.getValue();
/*     */ 
/*     */ 
/*     */           
/* 257 */           int hOffset = this.realHeight - (int)(this.groundHeight * 10.0F);
/*     */           
/* 259 */           direction = Integer.valueOf((direction.intValue() - this.dir / 2 + 4) % 4);
/* 260 */           this.subPickableUnitList.add(new SubPickableUnit(world, this, this.model, name, direction.intValue(), hOffset));
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 265 */     checkForMaxLod(this.model);
/*     */     
/* 267 */     setVolumeFromModel();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStatic() {
/* 279 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 285 */     String roughName = "";
/* 286 */     if (this.state == BridgeConstants.BridgeState.PLANNED) {
/* 287 */       roughName = "planned " + this.type.getName();
/* 288 */     } else if (this.state.isBeingBuilt()) {
/* 289 */       roughName = this.type.getName() + " being built";
/*     */     } else {
/* 291 */       roughName = this.type.getName();
/* 292 */     }  return this.bridge.getName() + " (" + roughName.toLowerCase() + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String animationName) {
/* 298 */     if (getModelWrapper() != null)
/* 299 */       return getModelWrapper().getAnimation(animationName); 
/* 300 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 307 */     return this.model;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) {
/* 313 */     int num = 0;
/* 314 */     if (this.isSupport && this.renderModelMatrixSupport != null) {
/*     */       
/* 316 */       int i = 0;
/* 317 */       for (float ht = this.extensionTop; ht > this.lowestCorner; ht -= 3.0F, num++, i++) {
/*     */         
/* 319 */         models.add(this.modelExtension);
/* 320 */         matrix.add(this.renderModelMatrixSupport[i]);
/*     */       } 
/*     */     } 
/* 323 */     models.add(this.model);
/* 324 */     matrix.add(this.renderModelMatrix);
/* 325 */     num++;
/* 326 */     return num;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 332 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_NORMAL);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderClose(Queue queue, RenderState state, Color color, ModelRenderMode mode) {
/* 337 */     calculateCurrentLOD(this.model);
/*     */     
/* 339 */     if (this.isSupport && this.renderModelMatrixSupport != null)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 344 */       for (int i = 0; i < this.renderModelMatrixSupport.length; i++)
/*     */       {
/* 346 */         renderModel(queue, this.modelExtension, this.renderModelMatrixSupport[i], state, color, TriangleMesh.LODLevel.NONE, mode);
/*     */       }
/*     */     }
/* 349 */     renderModel(queue, this.model, this.renderModelMatrix, state, color, this.currentLod, mode);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderModel(Queue queue, ModelResourceWrapper mrw, Matrix renderMatrix, RenderState state, Color color, TriangleMesh.LODLevel lodLevelToUse, ModelRenderMode mode) {
/* 354 */     calculateCurrentLOD(mrw);
/*     */     
/* 356 */     if (!mrw.isLoaded()) {
/*     */       return;
/*     */     }
/* 359 */     mrw.render(queue, renderMatrix, color, null, null, null, state, mode, 0, 0.0F, lodLevelToUse);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderPaving(Queue queue) {
/* 364 */     if (this.roadType == 0)
/*     */       return; 
/* 366 */     Tiles.Tile roadTileType = Tiles.getTile(this.roadType);
/* 367 */     Primitive p = queue.reservePrimitive();
/* 368 */     p.vertex = pavingVbo;
/* 369 */     p.index = null;
/* 370 */     p.texture[0] = TerrainTexture.getTileTexture(world, roadTileType);
/* 371 */     p.type = Primitive.Type.QUADS;
/* 372 */     p.num = 1;
/* 373 */     p.depthOffset = -5.0F;
/* 374 */     p.lightManager = queue.isDeferred() ? null : (LightManager)queue.getPrimaryLightManager();
/* 375 */     p.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 376 */     p.alphatest = Primitive.TestFunc.ALWAYS;
/* 377 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/*     */ 
/*     */     
/* 380 */     MaterialInstance material = queue.isDeferred() ? this.pavingMaterialDeferred : this.pavingMaterial;
/* 381 */     if (material != null) {
/*     */       
/* 383 */       p.texture[1] = StateUniformManager.get().getShadowMap();
/* 384 */       p.program = material.getProgram();
/* 385 */       p.bindings = material.getProgramBindings(p.program);
/* 386 */       p.materialInstance = material;
/* 387 */       if (GLHelper.useNormalMaps())
/*     */       {
/* 389 */         p.texture[3] = TerrainTexture.getTileNormalMap(roadTileType);
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 394 */       p.texture[1] = null;
/* 395 */       p.program = null;
/* 396 */       p.bindings = null;
/*     */     } 
/*     */     
/* 399 */     if (p.lightManager != null)
/*     */     {
/* 401 */       p.numSecondaryLights = LightManager.getMaxSecondaryLights(p.lightManager, 0, p.program);
/*     */     }
/*     */     
/* 404 */     queue.queue(p, this.pavingMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getSlopeMatrix() {
/* 409 */     float dist = 4.0F;
/*     */     
/* 411 */     Matrix4f mat = new Matrix4f();
/* 412 */     mat.setIdentity();
/*     */     
/* 414 */     if (this.rotation == 0.0F || this.rotation == 180.0F) {
/* 415 */       mat.m12 = this.slope / 4.0F;
/*     */     } else {
/* 417 */       mat.m10 = this.slope / 4.0F;
/*     */     } 
/* 419 */     return mat;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotation() {
/* 424 */     return this.rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDir() {
/* 429 */     return this.dir;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touch() {
/* 440 */     this.groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4));
/* 441 */     if (this.isSupport) {
/*     */ 
/*     */       
/* 444 */       this.lowestCorner = this.groundHeight;
/* 445 */       float cHeight = this.terrainBuffer.getInterpolatedHeight(((this.xTile + 1) * 4), (this.yTile * 4));
/* 446 */       if (cHeight < this.lowestCorner)
/* 447 */         this.lowestCorner = cHeight; 
/* 448 */       cHeight = this.terrainBuffer.getInterpolatedHeight(((this.xTile + 1) * 4), ((this.yTile + 1) * 4));
/* 449 */       if (cHeight < this.lowestCorner)
/* 450 */         this.lowestCorner = cHeight; 
/* 451 */       cHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), ((this.yTile + 1) * 4));
/* 452 */       if (cHeight < this.lowestCorner) {
/* 453 */         this.lowestCorner = cHeight;
/*     */       }
/*     */       
/* 456 */       this.extensionTop = getHPos() - this.extensionOffset;
/*     */       
/* 458 */       this.lowestCorner -= Math.abs(this.slope);
/*     */     } 
/*     */     
/* 461 */     setPos((this.xTile * 4), this.realHeight / 10.0F, (this.yTile * 4));
/* 462 */     setVolumeFromModel();
/*     */     
/* 464 */     updateTransform();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void updateTransform() {
/* 469 */     this.dirty = false;
/*     */     
/* 471 */     updateTransformWithHeight(this.renderModelMatrix, getHPos());
/*     */     
/* 473 */     if (this.isSupport) {
/*     */       
/* 475 */       int l = 0;
/* 476 */       for (float ht = this.extensionTop; ht > this.lowestCorner; ht -= 3.0F) {
/* 477 */         l++;
/*     */       }
/* 479 */       this.renderModelMatrixSupport = new Matrix[l];
/* 480 */       for (int i = 0; i < l; i++) {
/*     */         
/* 482 */         float f = this.extensionTop - i * 3.0F;
/* 483 */         this.renderModelMatrixSupport[i] = new Matrix();
/* 484 */         updateTransformWithHeight(this.renderModelMatrixSupport[i], f);
/*     */       } 
/*     */     } 
/*     */     
/* 488 */     if (this.roadType != 0) {
/* 489 */       this.pavingMatrix = createPavingMatrix();
/*     */     }
/*     */   }
/*     */   
/*     */   private final void updateTransformWithHeight(Matrix mat, float h) {
/* 494 */     float directionAngle = -180.0F;
/* 495 */     float dist = 4.0F;
/* 496 */     float half = 2.0F;
/*     */ 
/*     */     
/* 499 */     this.shearMatrix.identity();
/* 500 */     this.shearMatrix.m01(-this.slope / 4.0F);
/*     */     
/* 502 */     this.renderTransform.translation.set(getXPos() - world.getRenderOriginX(), h, getYPos() - world.getRenderOriginY());
/* 503 */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(180.0D), 0.0F);
/*     */     
/* 505 */     this.tempMatrix.fromTransform(this.renderTransform);
/*     */     
/* 507 */     if (this.rotation == 0.0F || this.rotation == 180.0F) {
/*     */       
/* 509 */       this.rotateMatrix.identity();
/* 510 */       this.rotateMatrix.setTranslation(-2.0F, 0.0F, -2.0F);
/* 511 */       Matrix.mult(this.tempMatrix, this.rotateMatrix, mat);
/*     */       
/* 513 */       this.rotateMatrix.fromTranslationRotation(0.0F, 0.0F, 0.0F, 0.0F, (float)Math.toRadians(-90.0D), 0.0F);
/* 514 */       Matrix.mult(mat, this.rotateMatrix, this.tempMatrix);
/*     */       
/* 516 */       this.rotateMatrix.identity();
/* 517 */       this.rotateMatrix.setTranslation(2.0F, 0.0F, 2.0F);
/* 518 */       Matrix.mult(this.tempMatrix, this.rotateMatrix, mat);
/*     */       
/* 520 */       this.tempMatrix.set(mat);
/*     */     } 
/*     */     
/* 523 */     Matrix.mult(this.tempMatrix, this.shearMatrix, mat);
/*     */     
/* 525 */     this.rotateMatrix.identity();
/* 526 */     this.rotateMatrix.setTranslation(-2.0F, 0.0F, -2.0F);
/* 527 */     Matrix.mult(mat, this.rotateMatrix, this.tempMatrix);
/*     */     
/* 529 */     if (this.rotation == 0.0F || this.rotation == 180.0F) {
/* 530 */       this.rotateMatrix.fromTranslationRotation(0.0F, 0.0F, 0.0F, 0.0F, (float)Math.toRadians((90.0F + this.rotation)), 0.0F);
/*     */     } else {
/* 532 */       this.rotateMatrix.fromTranslationRotation(0.0F, 0.0F, 0.0F, 0.0F, (float)Math.toRadians(this.rotation), 0.0F);
/* 533 */     }  Matrix.mult(this.tempMatrix, this.rotateMatrix, mat);
/*     */     
/* 535 */     this.rotateMatrix.identity();
/* 536 */     this.rotateMatrix.setTranslation(2.0F, 0.0F, 2.0F);
/* 537 */     Matrix.mult(mat, this.rotateMatrix, this.tempMatrix);
/*     */     
/* 539 */     mat.set(this.tempMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean wantsGameTicks() {
/* 545 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 551 */     renderClose(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderShadow(Queue queue) {
/* 557 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 563 */     renderClose(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 569 */     pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev());
/* 570 */     pd.addDevText((this.model.getResourceUrl().toString().equalsIgnoreCase("internal:res/missingmodel/bag.xsi") ? "Missing: " : "Model: ") + this.modelName, world
/* 571 */         .getServerConnection().isDev());
/* 572 */     pd.addDevText("Type: " + getType().toString().toLowerCase() + " Material: " + getMaterial().toString().toLowerCase() + " Dam: " + this.damageState);
/* 573 */     pd.addDevText("X,Y = [" + this.xTile + ", " + this.yTile + "] Distant=" + (!this.isClose ? 1 : 0) + " Height:" + (this.realHeight / 10));
/* 574 */     pd.addDevText("Id: " + getId() + "  Layer: " + getLayer());
/* 575 */     pd.addDevText("Rotation: " + this.rotation + " Angle: " + this.angle + " Slope: " + this.slope);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 581 */     return this.subPickableUnitList;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSlope() {
/* 586 */     return this.slope;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLowestCorner() {
/* 591 */     return this.lowestCorner;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMaxCollisionHeight() {
/* 597 */     float h = getHPos() - 0.2F;
/*     */     
/* 599 */     if (this.slope < 0.0F)
/* 600 */       h += this.slope; 
/* 601 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getTypeCode() {
/* 606 */     return this.type.getCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public BridgeConstants.BridgeType getType() {
/* 611 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public BridgeConstants.BridgeMaterial getMaterial() {
/* 616 */     return this.material;
/*     */   }
/*     */ 
/*     */   
/*     */   public BridgeConstants.BridgeState getState() {
/* 621 */     return this.state;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getBridgeId() {
/* 626 */     return this.bridgeId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnTileSurface(int tileX, int tileY) {
/* 637 */     return isOnTile(tileX, tileY, 0);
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
/*     */   public boolean isOnTile(int tileX, int tileY, int layer) {
/* 649 */     return (getLayer() == layer && this.xTile == tileX && this.yTile == tileY);
/*     */   }
/*     */ 
/*     */   
/*     */   private Matrix createPavingMatrix() {
/* 654 */     Matrix rotated = new Matrix();
/* 655 */     Matrix center = new Matrix();
/*     */     
/* 657 */     center.fromTranslationRotation(-2.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F);
/*     */ 
/*     */     
/* 660 */     center.scale(1.001F);
/* 661 */     Matrix rot = new Matrix();
/* 662 */     float pavingRotation = this.rotation + ((this.dir == 2 || this.dir == 6) ? '´' : false);
/* 663 */     rot.fromRotation(0.0F, (float)Math.toRadians(pavingRotation), 0.0F);
/* 664 */     Matrix.mult(center, rot, rotated);
/* 665 */     Matrix offset = new Matrix();
/* 666 */     offset.fromTranslationRotation(2.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
/* 667 */     Matrix.mult(rotated, offset, center);
/* 668 */     Matrix.mult(this.renderModelMatrix, center, rotated);
/* 669 */     return rotated;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void createPavingVbo() {
/* 674 */     pavingVbo = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, 4, true, false, true, false, false, 2, 0, false, true);
/* 675 */     FloatBuffer fb = pavingVbo.lock();
/* 676 */     fb.put(0.0F); fb.put(0.0F); fb.put(0.0F);
/* 677 */     fb.put(0.0F); fb.put(1.0F); fb.put(0.0F);
/* 678 */     fb.put(0.0F); fb.put(0.0F);
/* 679 */     fb.put(0.0F); fb.put(0.0F); fb.put(-4.0F);
/* 680 */     fb.put(0.0F); fb.put(1.0F); fb.put(0.0F);
/* 681 */     fb.put(0.0F); fb.put(1.0F);
/* 682 */     fb.put(-4.0F); fb.put(0.0F); fb.put(-4.0F);
/* 683 */     fb.put(0.0F); fb.put(1.0F); fb.put(0.0F);
/* 684 */     fb.put(1.0F); fb.put(1.0F);
/* 685 */     fb.put(-4.0F); fb.put(0.0F); fb.put(0.0F);
/* 686 */     fb.put(0.0F); fb.put(1.0F); fb.put(0.0F);
/* 687 */     fb.put(1.0F); fb.put(0.0F);
/* 688 */     pavingVbo.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setVolumeFromModel() {
/* 694 */     if (this.model.isLoaded()) {
/*     */       
/* 696 */       ModelDataBounds modelDataBounds = this.model.getPickingBounds();
/*     */ 
/*     */       
/* 699 */       if (this.points == null) {
/*     */         
/* 701 */         this.points = new RenderVector[8];
/* 702 */         this.points[0] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY0());
/* 703 */         this.points[1] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 704 */         this.points[2] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 705 */         this.points[3] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY0());
/*     */         
/* 707 */         this.points[4] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 708 */         this.points[5] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 709 */         this.points[6] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY1());
/* 710 */         this.points[7] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY1());
/*     */       }
/*     */       else {
/*     */         
/* 714 */         this.points[0].set(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY0());
/* 715 */         this.points[1].set(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 716 */         this.points[2].set(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 717 */         this.points[3].set(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY0());
/*     */         
/* 719 */         this.points[4].set(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 720 */         this.points[5].set(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 721 */         this.points[6].set(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY1());
/* 722 */         this.points[7].set(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY1());
/*     */       } 
/* 724 */       float directionAngle = -180.0F;
/*     */       
/* 726 */       double yawRadian = -Math.toRadians(-180.0D);
/* 727 */       for (int i = 0; i < 8; i++) {
/*     */         
/* 729 */         this.points[i].rotateY(yawRadian);
/* 730 */         this.points[i].add((this.xTile * 4), (this.realHeight / 10.0F), (this.yTile * 4));
/*     */       } 
/*     */ 
/*     */       
/* 734 */       float minX = this.points[0].getX();
/* 735 */       float minY = this.points[0].getY();
/* 736 */       float minZ = this.points[0].getZ();
/*     */       
/* 738 */       float maxX = this.points[0].getX();
/* 739 */       float maxY = this.points[0].getY();
/* 740 */       float maxZ = this.points[0].getZ();
/*     */       
/* 742 */       for (int j = 0; j < 8; j++) {
/*     */         
/* 744 */         minX = Math.min(this.points[j].getX(), minX);
/* 745 */         minY = Math.min(this.points[j].getY(), minY);
/* 746 */         minZ = Math.min(this.points[j].getZ(), minZ);
/*     */         
/* 748 */         maxX = Math.max(this.points[j].getX(), maxX);
/* 749 */         maxY = Math.max(this.points[j].getY(), maxY);
/* 750 */         maxZ = Math.max(this.points[j].getZ(), maxZ);
/*     */       } 
/*     */       
/* 753 */       if (this.type.isSupportType()) {
/* 754 */         minY = Math.min(this.lowestCorner, minY);
/*     */       }
/* 756 */       maxY += Math.abs(this.slope);
/*     */       
/* 758 */       getVolume().set(minX, minY, minZ, maxX, maxY, maxZ);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCompleted() {
/* 764 */     return (this.state == BridgeConstants.BridgeState.COMPLETED);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isLoaded() {
/* 770 */     if (this.model != null) {
/* 771 */       return this.model.isLoaded();
/*     */     }
/* 773 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void getNormal(float worldX, float worldY, float[] norm) {
/* 778 */     float c0x, c0y, c0z, c1x, c1y, c1z, preciseTileX = worldX / 4.0F;
/* 779 */     float preciseTileY = worldY / 4.0F;
/*     */     
/* 781 */     int tileX = (int)Math.floor(preciseTileX);
/* 782 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 784 */     float dx = preciseTileX - tileX;
/* 785 */     float dy = preciseTileY - tileY;
/*     */     
/* 787 */     float h0 = 0.0F;
/* 788 */     float h1 = 0.0F;
/* 789 */     float h2 = 0.0F;
/* 790 */     float h3 = 0.0F;
/*     */     
/* 792 */     if (getDir() == 0 || getDir() == 4) {
/*     */       
/* 794 */       h0 = this.heightOffset;
/* 795 */       h1 = this.heightOffset;
/* 796 */       h2 = this.heightOffset + this.slope;
/* 797 */       h3 = this.heightOffset + this.slope;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 802 */       h0 = this.heightOffset;
/* 803 */       h1 = this.heightOffset + this.slope;
/* 804 */       h2 = this.heightOffset;
/* 805 */       h3 = this.heightOffset + this.slope;
/*     */     } 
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
/* 817 */     float hM = 0.25F * (h0 + h1 + h2 + h3);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 822 */     if (dx < 0.5D) {
/*     */       
/* 824 */       if (2.0D * (0.5D - dx) - dy > 0.0D)
/*     */       {
/* 826 */         c0x = -2.0F; c0y = 2.0F; c0z = h2 - hM;
/* 827 */         c1x = -2.0F; c1y = -2.0F; c1z = h0 - hM;
/*     */ 
/*     */       
/*     */       }
/* 831 */       else if (dy < 0.5D)
/*     */       {
/* 833 */         c0x = -2.0F; c0y = -2.0F; c0z = h0 - hM;
/* 834 */         c1x = 2.0F; c1y = -2.0F; c1z = h1 - hM;
/*     */       }
/*     */       else
/*     */       {
/* 838 */         c0x = 2.0F; c0y = 2.0F; c0z = h3 - hM;
/* 839 */         c1x = -2.0F; c1y = 2.0F; c1z = h2 - hM;
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 845 */     else if (2.0D * (dx - 0.5D) - dy > 0.0D) {
/*     */       
/* 847 */       c0x = 2.0F; c0y = -2.0F; c0z = h1 - hM;
/* 848 */       c1x = 2.0F; c1y = 2.0F; c1z = h3 - hM;
/*     */ 
/*     */     
/*     */     }
/* 852 */     else if (dy < 0.5D) {
/*     */       
/* 854 */       c0x = -2.0F; c0y = -2.0F; c0z = h0 - hM;
/* 855 */       c1x = 2.0F; c1y = -2.0F; c1z = h1 - hM;
/*     */     }
/*     */     else {
/*     */       
/* 859 */       c0x = 2.0F; c0y = 2.0F; c0z = h3 - hM;
/* 860 */       c1x = -2.0F; c1y = 2.0F; c1z = h2 - hM;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 865 */     norm[0] = c0y * c1z - c0z * c1y;
/* 866 */     norm[1] = c0z * c1x - c0x * c1z;
/* 867 */     norm[2] = c0x * c1y - c0y * c1x;
/*     */     
/* 869 */     float sqrlength = norm[0] * norm[0] + norm[1] * norm[1] + norm[2] * norm[2];
/* 870 */     if (Math.abs(sqrlength - 1.0F) > 0.001F) {
/*     */       
/* 872 */       float invlength = 1.0F / (float)Math.sqrt(sqrlength);
/* 873 */       norm[0] = norm[0] * invlength;
/* 874 */       norm[1] = norm[1] * invlength;
/* 875 */       norm[2] = norm[2] * invlength;
/*     */     }
/*     */     else {
/*     */       
/* 879 */       norm[0] = 0.0F;
/* 880 */       norm[1] = 0.0F;
/* 881 */       norm[2] = 1.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBridgeInterpolatedHeight(float worldX, float worldY) {
/* 887 */     float preciseTileX = worldX / 4.0F;
/* 888 */     float preciseTileY = worldY / 4.0F;
/*     */     
/* 890 */     int tileX = (int)Math.floor(preciseTileX);
/* 891 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 893 */     float xa = preciseTileX - tileX;
/* 894 */     float ya = preciseTileY - tileY;
/*     */     
/* 896 */     float NW = 0.0F;
/* 897 */     float NE = 0.0F;
/* 898 */     float SW = 0.0F;
/* 899 */     float SE = 0.0F;
/*     */     
/* 901 */     NW = getRealHeight() / 10.0F;
/* 902 */     SE = NW + getSlope();
/* 903 */     if (getDir() == 0 || getDir() == 4) {
/*     */       
/* 905 */       NE = NW;
/* 906 */       SW = SE;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 911 */       NE = SE;
/* 912 */       SW = NW;
/*     */     } 
/*     */     
/* 915 */     float height = NW * (1.0F - xa) * (1.0F - ya) + NE * xa * (1.0F - ya) + SW * (1.0F - xa) * ya + SE * xa * ya;
/*     */ 
/*     */     
/* 918 */     return height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 924 */     return (Texture)IconLoader.getIcon(Short.valueOf(getIconId()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 930 */     return (short)BridgeConstants.BridgeType.getIconId(this.type, this.material, this.state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModel() {
/* 936 */     return this.model;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getRenderMatrix() {
/* 941 */     return this.renderModelMatrix;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\BridgePartData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */