/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.shared.constants.StructureConstants;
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
/*     */ public class FloorData
/*     */   extends StructureData
/*     */   implements ModelLoadListener
/*     */ {
/*     */   private StructureConstants.FloorType type;
/*     */   private StructureConstants.FloorState state;
/*     */   private StructureConstants.FloorMaterial material;
/*     */   private String modelName;
/*     */   private ModelResourceWrapper model;
/*     */   private float groundHeight;
/*     */   private final byte dir;
/*     */   private final float rotation;
/*  56 */   final float half = 2.0F;
/*     */   
/*  58 */   private List<SubPickableUnit> subPickableUnitList = new ArrayList<>();
/*     */   
/*     */   private final Transform renderTransform;
/*     */   
/*     */   private final Matrix renderModelMatrix;
/*     */   private final Matrix renderModelTemp;
/*     */   private final Matrix renderModelFinal;
/*     */   private final RenderState renderState;
/*  66 */   private VertexBuffer billboardVertex = null;
/*  67 */   private Texture billboardTexture = null;
/*     */ 
/*     */   
/*     */   private RenderVector[] points;
/*     */ 
/*     */ 
/*     */   
/*     */   FloorData(long id, int x, int y, int offsetHeight, StructureConstants.FloorType floorType, StructureConstants.FloorMaterial floorMaterial, StructureConstants.FloorState floorState, byte layer, byte dir) {
/*  75 */     super(id, x, y, offsetHeight, layer);
/*  76 */     this.type = floorType;
/*  77 */     this.state = floorState;
/*  78 */     this.material = floorMaterial;
/*  79 */     this.dir = dir;
/*  80 */     this.rotation = (dir * 45);
/*  81 */     setupModel();
/*     */     
/*  83 */     this.renderTransform = new Transform();
/*  84 */     this.renderModelMatrix = new Matrix();
/*  85 */     this.renderModelTemp = new Matrix();
/*  86 */     this.renderModelFinal = new Matrix();
/*     */     
/*  88 */     this.renderState = new RenderState();
/*  89 */     this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/*  90 */     this.renderState.alphaval = 0.7F;
/*  91 */     this.renderState.depthwrite = true;
/*  92 */     this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/*  93 */     this.renderState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     
/*  95 */     touch();
/*     */   }
/*     */ 
/*     */   
/*     */   private void setupModel() {
/* 100 */     this.modelName = StructureConstants.FloorType.getModelName(this.type, this.material, this.state) + ((this.damageState >= 60.0F) ? ".decayed" : "");
/*     */     
/* 102 */     this.model = ModelResourceLoader.getModel(this.modelName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void initialize() {
/* 107 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateModel() {
/* 113 */     this.model.removeLoadListener(this);
/* 114 */     setupModel();
/* 115 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 122 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 128 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 134 */     this.model = loadedModel;
/*     */     
/* 136 */     if (this.cell != null)
/*     */     {
/* 138 */       this.cell.structureUpdated(this);
/*     */     }
/* 140 */     if (loadedModel.getModelData() != null && loadedModel.getModelData() instanceof AbstractColladaModelData) {
/*     */       
/* 142 */       if (loadedModel.hasAnimation()) {
/* 143 */         ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*     */       }
/* 145 */       AbstractColladaModelData colladaModelData = (AbstractColladaModelData)loadedModel.getModelData();
/*     */       
/* 147 */       if ((colladaModelData.getModel()).subSelectionProperties != null)
/*     */       {
/* 149 */         for (Map.Entry<String, Integer> subSelection : (Iterable<Map.Entry<String, Integer>>)(colladaModelData.getModel()).subSelectionProperties.entrySet()) {
/*     */           
/* 151 */           String name = subSelection.getKey();
/* 152 */           Integer direction = subSelection.getValue();
/*     */           
/* 154 */           this.subPickableUnitList.add(new SubPickableUnit(world, this, this.model, name, direction.intValue(), this.heightOffset));
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 159 */     setVolumeFromModel();
/* 160 */     updateTransform();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {
/* 166 */     if (this.billboardVertex != null) {
/* 167 */       this.billboardVertex.delete();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isStatic() {
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 179 */     if (this.state == StructureConstants.FloorState.PLANNING) {
/* 180 */       return "planned " + this.type.getName();
/*     */     }
/* 182 */     return this.type.getName();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String animationName) {
/* 188 */     if (getModelWrapper() != null)
/* 189 */       return getModelWrapper().getAnimation(animationName); 
/* 190 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 197 */     return this.model;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) {
/* 204 */     models.add(this.model);
/* 205 */     matrix.add(this.renderModelMatrix);
/* 206 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 212 */     if (!this.isClose) {
/*     */       
/* 214 */       renderDistant(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_NORMAL);
/*     */     }
/*     */     else {
/*     */       
/* 218 */       renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_NORMAL);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderDistant(Queue queue, RenderState state, Color color, ModelRenderMode mode) {
/* 224 */     if (this.billboardVertex == null) {
/*     */       return;
/*     */     }
/* 227 */     if (mode == ModelRenderMode.RENDER_NORMAL && this.billboardTexture == null) {
/*     */       
/*     */       try {
/*     */         
/* 231 */         this.billboardTexture = (Texture)ResourceTextureLoader.getTexture((this.state == StructureConstants.FloorState.COMPLETED) ? StructureConstants.FloorMaterial.getTextureName(this.type, this.material) : "img.texture.floor.planning");
/*     */       }
/* 233 */       catch (Exception e) {
/*     */         return;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 239 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 241 */     p.copyStateFrom(state);
/* 242 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 243 */     p.num = 8;
/*     */     
/* 245 */     p.texture[0] = (mode != ModelRenderMode.RENDER_NORMAL) ? null : this.billboardTexture;
/* 246 */     if (color != null) {
/*     */       
/* 248 */       p.r = color.r;
/* 249 */       p.g = color.g;
/* 250 */       p.b = color.b;
/* 251 */       p.a = color.a;
/*     */     } 
/* 253 */     p.vertex = this.billboardVertex;
/* 254 */     p.index = null;
/*     */     
/* 256 */     queue.queue(p, null);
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
/*     */   private void renderClose(Queue queue, RenderState rstate, Color color, ModelRenderMode mode) {
/* 352 */     if (!this.model.isLoaded()) {
/*     */       return;
/*     */     }
/* 355 */     this.model.render(queue, this.renderModelMatrix, color, null, null, null, rstate, mode, 0, 0.0F, this.currentLod);
/*     */   }
/*     */ 
/*     */   
/*     */   private void rebuildBillboard() {
/* 360 */     if (this.billboardVertex == null) {
/* 361 */       this.billboardVertex = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, 10, true, false, true, false, false, 2, 0, false, true);
/*     */     }
/* 363 */     float hoffset = getHeightOffset() / 10.0F;
/*     */     
/* 365 */     FloatBuffer vertex = this.billboardVertex.lock();
/*     */     
/* 367 */     float ox = world.getRenderOriginX(), oy = world.getRenderOriginY();
/*     */     
/* 369 */     vertex.put((this.xTile * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put(((this.yTile + 1) * 4) - oy);
/* 370 */     vertex.put(0.0F); vertex.put(-1.0F); vertex.put(0.0F);
/* 371 */     vertex.put(0.0F); vertex.put(1.0F);
/*     */     
/* 373 */     vertex.put((this.xTile * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put((this.yTile * 4) - oy);
/* 374 */     vertex.put(0.0F); vertex.put(-1.0F); vertex.put(0.0F);
/* 375 */     vertex.put(0.0F); vertex.put(0.0F);
/*     */     
/* 377 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put(((this.yTile + 1) * 4) - oy);
/* 378 */     vertex.put(0.0F); vertex.put(-1.0F); vertex.put(0.0F);
/* 379 */     vertex.put(1.0F); vertex.put(1.0F);
/*     */     
/* 381 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put((this.yTile * 4) - oy);
/* 382 */     vertex.put(0.0F); vertex.put(-1.0F); vertex.put(0.0F);
/* 383 */     vertex.put(1.0F); vertex.put(0.0F);
/*     */ 
/*     */     
/* 386 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put((this.yTile * 4) - oy);
/* 387 */     vertex.put(0.0F); vertex.put(-1.0F); vertex.put(0.0F);
/* 388 */     vertex.put(1.0F); vertex.put(0.0F);
/*     */ 
/*     */     
/* 391 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put(((this.yTile + 1) * 4) - oy);
/* 392 */     vertex.put(0.0F); vertex.put(1.0F); vertex.put(0.0F);
/* 393 */     vertex.put(1.0F); vertex.put(1.0F);
/*     */     
/* 395 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put(((this.yTile + 1) * 4) - oy);
/* 396 */     vertex.put(0.0F); vertex.put(1.0F); vertex.put(0.0F);
/* 397 */     vertex.put(1.0F); vertex.put(1.0F);
/*     */     
/* 399 */     vertex.put(((this.xTile + 1) * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put((this.yTile * 4) - oy);
/* 400 */     vertex.put(0.0F); vertex.put(1.0F); vertex.put(0.0F);
/* 401 */     vertex.put(1.0F); vertex.put(0.0F);
/*     */     
/* 403 */     vertex.put((this.xTile * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put(((this.yTile + 1) * 4) - oy);
/* 404 */     vertex.put(0.0F); vertex.put(1.0F); vertex.put(0.0F);
/* 405 */     vertex.put(0.0F); vertex.put(1.0F);
/*     */     
/* 407 */     vertex.put((this.xTile * 4) - ox); vertex.put(this.groundHeight + hoffset + 0.1F); vertex.put((this.yTile * 4) - oy);
/* 408 */     vertex.put(0.0F); vertex.put(1.0F); vertex.put(0.0F);
/* 409 */     vertex.put(0.0F); vertex.put(0.0F);
/*     */     
/* 411 */     this.billboardVertex.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getSlopeMatrix() {
/* 416 */     Matrix4f mat = new Matrix4f();
/* 417 */     mat.setIdentity();
/* 418 */     return mat;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getStaircaseMatrix() {
/* 423 */     float dist = 4.0F;
/* 424 */     float slope = 3.0F;
/*     */     
/* 426 */     Matrix4f mat = getSlopeMatrix();
/*     */     
/* 428 */     if (this.rotation == 0.0F) {
/*     */       
/* 430 */       mat.m12 = 0.75F;
/* 431 */       mat.m13 = -3.0F;
/*     */     }
/* 433 */     else if (this.rotation == 90.0F) {
/* 434 */       mat.m10 = -0.75F;
/* 435 */     } else if (this.rotation == 180.0F) {
/* 436 */       mat.m12 = -0.75F;
/*     */     }
/*     */     else {
/*     */       
/* 440 */       mat.m10 = 0.75F;
/* 441 */       mat.m13 = -3.0F;
/*     */     } 
/* 443 */     return mat;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getSpiralPlatformMatrix(int part) {
/* 448 */     float slope = 0.75F;
/* 449 */     Matrix4f mat = new Matrix4f();
/* 450 */     mat.setIdentity();
/* 451 */     mat.m13 = -0.75F * (3 - part);
/* 452 */     return mat;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getSpiralRampMatrix(boolean anti, int part) {
/* 462 */     float slope = 0.75F;
/* 463 */     float lrot = (this.rotation + (part * 90)) % 360.0F;
/* 464 */     Matrix4f mat = getSlopeMatrix();
/*     */ 
/*     */ 
/*     */     
/* 468 */     if (lrot == 0.0F) {
/*     */       
/* 470 */       if (anti && (part == 1 || part == 3))
/*     */       {
/*     */         
/* 473 */         mat.m12 = -0.75F;
/* 474 */         mat.m13 = -0.75F * (1 - part) - 0.375F;
/*     */       }
/*     */       else
/*     */       {
/* 478 */         mat.m12 = 0.75F;
/* 479 */         mat.m13 = -0.75F * (5 - part) - 0.375F;
/*     */       }
/*     */     
/* 482 */     } else if (lrot == 90.0F) {
/*     */       
/* 484 */       if (anti && (part == 1 || part == 3))
/*     */       {
/*     */         
/* 487 */         mat.m10 = 0.75F;
/* 488 */         mat.m13 = -0.75F * (5 - part) - 0.375F;
/*     */       }
/*     */       else
/*     */       {
/* 492 */         mat.m10 = -0.75F;
/* 493 */         mat.m13 = -0.75F * (1 - part) - 0.375F;
/*     */       }
/*     */     
/* 496 */     } else if (lrot == 180.0F) {
/*     */       
/* 498 */       if (anti && (part == 1 || part == 3))
/*     */       {
/*     */         
/* 501 */         mat.m12 = 0.75F;
/* 502 */         mat.m13 = -0.75F * (5 - part) - 0.375F;
/*     */       }
/*     */       else
/*     */       {
/* 506 */         mat.m12 = -0.75F;
/* 507 */         mat.m13 = -0.75F * (1 - part) - 0.375F;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 512 */     else if (anti && (part == 1 || part == 3)) {
/*     */ 
/*     */       
/* 515 */       mat.m10 = -0.75F;
/* 516 */       mat.m13 = -0.75F * (1 - part) - 0.375F;
/*     */     }
/*     */     else {
/*     */       
/* 520 */       mat.m10 = 0.75F;
/* 521 */       mat.m13 = -0.75F * (5 - part) - 0.375F;
/*     */     } 
/*     */     
/* 524 */     return mat;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureConstants.FloorType getType() {
/* 529 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureConstants.FloorMaterial getMaterial() {
/* 534 */     return this.material;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDir() {
/* 539 */     return this.dir;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touch() {
/* 549 */     float oldGroundHeight = this.groundHeight;
/* 550 */     this.groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4));
/* 551 */     setPos((this.xTile * 4), this.groundHeight + this.heightOffset / 10.0F, (this.yTile * 4));
/*     */     
/* 553 */     setVolumeFromModel();
/* 554 */     updateTransform();
/*     */     
/* 556 */     rebuildBillboard();
/*     */     
/* 558 */     if (oldGroundHeight != this.groundHeight)
/*     */     {
/*     */ 
/*     */       
/* 562 */       if (world.getCollisionManager().removeStructure(this)) {
/* 563 */         world.getCollisionManager().addStructure(this);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 570 */     preparePick();
/* 571 */     if (rough) {
/*     */       
/* 573 */       renderDistant(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */     }
/*     */     else {
/*     */       
/* 577 */       renderClose(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */     } 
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
/*     */   public void renderShadow(Queue queue) {
/* 590 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState rstate, Color color) {
/* 597 */     renderClose(queue, rstate, color, ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {
/* 603 */     for (SubPickableUnit subunit : this.subPickableUnitList) {
/* 604 */       subunit.preparePick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 610 */     pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev());
/* 611 */     pd.addDevText((this.model.getResourceUrl().toString().equalsIgnoreCase("internal:res/missingmodel/bag.xsi") ? "Missing: " : "Model: ") + this.modelName, world
/* 612 */         .getServerConnection().isDev());
/* 613 */     pd.addDevText(" dam: " + this.damageState);
/* 614 */     pd.addDevText("x,y = [" + this.xTile + ", " + this.yTile + "] distant=" + (!this.isClose ? 1 : 0));
/* 615 */     pd.addDevText("id: " + getId() + "  layer: " + getLayer());
/* 616 */     String sdir = "north";
/* 617 */     if (this.dir == 2) {
/* 618 */       sdir = "east";
/* 619 */     } else if (this.dir == 4) {
/* 620 */       sdir = "south";
/* 621 */     } else if (this.dir == 6) {
/* 622 */       sdir = "west";
/* 623 */     }  pd.addDevText("dir: " + this.dir + " (" + sdir + ") rot: " + this.rotation);
/*     */     
/* 625 */     if (Options.SHOW_GRAPHICS_DEBUG) {
/*     */       String distanceTexture;
/* 627 */       addTexturepathToDevText(pd);
/*     */ 
/*     */       
/* 630 */       if (this.state == StructureConstants.FloorState.COMPLETED) {
/*     */         
/* 632 */         distanceTexture = StructureConstants.FloorMaterial.getTextureName(this.type, this.material);
/*     */       }
/*     */       else {
/*     */         
/* 636 */         distanceTexture = "img.texture.floor.planning";
/*     */       } 
/*     */       
/* 639 */       pd.addDevText("Distance texture mapping: " + distanceTexture, world.getServerConnection().isDev());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 646 */     return this.subPickableUnitList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeightOffset() {
/* 652 */     return this.heightOffset;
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
/* 663 */     return isOnTile(tileX, tileY, 0);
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
/* 675 */     return (getLayer() == layer && this.xTile == tileX && this.yTile == tileY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setVolumeFromModel() {
/* 681 */     if (this.model.isLoaded()) {
/*     */       
/* 683 */       ModelDataBounds modelDataBounds = this.model.getPickingBounds();
/*     */ 
/*     */       
/* 686 */       if (this.points == null) {
/*     */         
/* 688 */         this.points = new RenderVector[8];
/* 689 */         this.points[0] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY0());
/* 690 */         this.points[1] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 691 */         this.points[2] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 692 */         this.points[3] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY0());
/*     */         
/* 694 */         this.points[4] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 695 */         this.points[5] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 696 */         this.points[6] = new RenderVector(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY1());
/* 697 */         this.points[7] = new RenderVector(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY1());
/*     */       }
/*     */       else {
/*     */         
/* 701 */         this.points[0].set(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY0());
/* 702 */         this.points[1].set(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 703 */         this.points[2].set(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY0());
/* 704 */         this.points[3].set(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY0());
/*     */         
/* 706 */         this.points[4].set(modelDataBounds.getX1(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 707 */         this.points[5].set(modelDataBounds.getX0(), modelDataBounds.getH1(), modelDataBounds.getY1());
/* 708 */         this.points[6].set(modelDataBounds.getX1(), modelDataBounds.getH0(), modelDataBounds.getY1());
/* 709 */         this.points[7].set(modelDataBounds.getX0(), modelDataBounds.getH0(), modelDataBounds.getY1());
/*     */       } 
/* 711 */       float directionAngle = -180.0F;
/*     */       
/* 713 */       double yawRadian = -Math.toRadians(-180.0D);
/* 714 */       for (int i = 0; i < 8; i++) {
/*     */         
/* 716 */         this.points[i].rotateY(yawRadian);
/* 717 */         this.points[i].add((this.xTile * 4), (this.groundHeight + this.heightOffset / 10.0F), (this.yTile * 4));
/*     */       } 
/*     */ 
/*     */       
/* 721 */       float minX = this.points[0].getX();
/* 722 */       float minY = this.points[0].getY();
/* 723 */       float minZ = this.points[0].getZ();
/*     */       
/* 725 */       float maxX = this.points[0].getX();
/* 726 */       float maxY = this.points[0].getY();
/* 727 */       float maxZ = this.points[0].getZ();
/*     */       
/* 729 */       for (int j = 0; j < 8; j++) {
/*     */         
/* 731 */         minX = Math.min(this.points[j].getX(), minX);
/* 732 */         minY = Math.min(this.points[j].getY(), minY);
/* 733 */         minZ = Math.min(this.points[j].getZ(), minZ);
/*     */         
/* 735 */         maxX = Math.max(this.points[j].getX(), maxX);
/* 736 */         maxY = Math.max(this.points[j].getY(), maxY);
/* 737 */         maxZ = Math.max(this.points[j].getZ(), maxZ);
/*     */       } 
/*     */       
/* 740 */       getVolume().set(minX, minY, minZ, maxX, maxY, maxZ);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final void updateTransform() {
/* 746 */     float directionAngle = -180.0F;
/*     */     
/* 748 */     this.renderTransform.translation.set(getXPos() - world.getRenderOriginX(), getHPos(), getYPos() - world.getRenderOriginY());
/* 749 */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(-180.0D), 0.0F);
/* 750 */     this.renderModelMatrix.fromTransform(this.renderTransform);
/*     */     
/* 752 */     this.renderModelTemp.identity();
/* 753 */     this.renderModelTemp.setTranslation(-2.0F, 0.0F, -2.0F);
/*     */     
/* 755 */     Matrix.mult(this.renderModelMatrix, this.renderModelTemp, this.renderModelFinal);
/*     */     
/* 757 */     this.renderModelMatrix.identity();
/* 758 */     this.renderModelMatrix.fromRotation(0.0F, (float)Math.toRadians(-this.rotation), 0.0F);
/* 759 */     Matrix.mult(this.renderModelFinal, this.renderModelMatrix, this.renderModelTemp);
/*     */     
/* 761 */     this.renderModelFinal.identity();
/* 762 */     this.renderModelFinal.setTranslation(2.0F, 0.0F, 2.0F);
/* 763 */     Matrix.mult(this.renderModelTemp, this.renderModelFinal, this.renderModelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCompleted() {
/* 768 */     return (this.state == StructureConstants.FloorState.COMPLETED);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 774 */     return (Texture)IconLoader.getIcon(Short.valueOf((short)StructureConstants.FloorType.getIconId(this.type, this.material, this.state)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 780 */     return (short)StructureConstants.FloorType.getIconId(this.type, this.material, this.state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModel() {
/* 786 */     return this.model;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\FloorData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */