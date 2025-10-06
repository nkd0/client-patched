/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.shared.constants.StructureConstants;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RoofData
/*     */   extends StructureData
/*     */   implements ModelLoadListener
/*     */ {
/*     */   private ModelResourceWrapper model;
/*     */   private float groundHeight;
/*  36 */   private float rotation = 0.0F;
/*     */   
/*     */   private String baseModelName;
/*     */   private String modelName;
/*  40 */   private byte specialRoofId = -1;
/*     */   
/*     */   public StructureConstants.FloorType roofType;
/*     */   
/*     */   public StructureConstants.FloorMaterial roofMaterial;
/*     */   
/*     */   public StructureConstants.FloorState roofState;
/*     */   
/*  48 */   float xOffset = 0.0F;
/*  49 */   float yOffset = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  55 */   private float internalHOffset = 0.0F;
/*     */   
/*  57 */   private List<SubPickableUnit> subPickableUnitList = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private final Transform renderTransform;
/*     */ 
/*     */   
/*     */   private final Matrix renderModelMatrix;
/*     */ 
/*     */   
/*     */   private final RenderState renderState;
/*     */ 
/*     */   
/*     */   public RoofData(long id, int x, int y, int heightOffset, byte layer, StructureConstants.FloorType roofType, StructureConstants.FloorMaterial roofMaterial, StructureConstants.FloorState roofState, float rotation, byte specialRoofId) {
/*  70 */     super(id, x, y, heightOffset, layer);
/*  71 */     this.heightOffset = heightOffset;
/*  72 */     this.roofType = roofType;
/*  73 */     this.roofMaterial = roofMaterial;
/*  74 */     this.roofState = roofState;
/*  75 */     this.rotation = rotation;
/*  76 */     this.specialRoofId = specialRoofId;
/*     */     
/*  78 */     if (roofState == StructureConstants.FloorState.PLANNING || roofState == StructureConstants.FloorState.BUILDING) {
/*     */       
/*  80 */       this.xOffset = 0.0F;
/*  81 */       this.yOffset = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/*  85 */       this.xOffset = 2.0F;
/*  86 */       this.yOffset = 2.0F;
/*     */     } 
/*     */     
/*  89 */     this.baseModelName = "model.structure.floor.plan";
/*  90 */     setupModel();
/*     */     
/*  92 */     this.renderTransform = new Transform();
/*     */     
/*  94 */     this.renderModelMatrix = new Matrix();
/*     */     
/*  96 */     this.renderState = new RenderState();
/*  97 */     this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/*  98 */     this.renderState.alphaval = 0.7F;
/*  99 */     this.renderState.depthwrite = true;
/* 100 */     this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 101 */     this.renderState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     
/* 103 */     touch();
/*     */   }
/*     */ 
/*     */   
/*     */   private void setupModel() {
/* 108 */     this.modelName = this.baseModelName + ((this.damageState >= 60.0F) ? ".decayed" : "");
/* 109 */     this.model = ModelResourceLoader.getModel(this.modelName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void initialize() {
/* 114 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateModel() {
/* 120 */     this.model.removeLoadListener(this);
/* 121 */     setupModel();
/* 122 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 128 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 134 */     return this.subPickableUnitList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 140 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 146 */     this.model = loadedModel;
/*     */     
/* 148 */     if (this.cell != null)
/*     */     {
/* 150 */       this.cell.structureUpdated(this);
/*     */     }
/*     */     
/* 153 */     if (loadedModel.isCollada()) {
/*     */       
/* 155 */       if (loadedModel.hasAnimation()) {
/* 156 */         ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*     */       }
/* 158 */       if (loadedModel.getModelData() instanceof ColladaModelData) {
/*     */         
/* 160 */         ColladaModelData colladaModelData = (ColladaModelData)loadedModel.getModelData();
/*     */         
/* 162 */         if ((colladaModelData.getModel()).subSelectionProperties != null)
/*     */         {
/* 164 */           for (Map.Entry<String, Integer> subSelection : (Iterable<Map.Entry<String, Integer>>)(colladaModelData.getModel()).subSelectionProperties.entrySet()) {
/*     */             
/* 166 */             String name = subSelection.getKey();
/* 167 */             Integer direction = subSelection.getValue();
/*     */             
/* 169 */             this.subPickableUnitList.add(new SubPickableUnit(world, this, this.model, name, direction.intValue(), this.heightOffset));
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touch() {
/* 186 */     float oldGroundHeight = this.groundHeight;
/* 187 */     this.groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4));
/*     */     
/* 189 */     setPos((this.xTile * 4), this.groundHeight + this.heightOffset / 10.0F + this.internalHOffset, (this.yTile * 4));
/*     */ 
/*     */     
/* 192 */     float modelHeight = 1.0F;
/* 193 */     if (this.model.isLoaded())
/*     */     {
/* 195 */       modelHeight = this.model.getBounds().getSizeH();
/*     */     }
/* 197 */     getVolume().growToFit((this.xTile * 4), this.groundHeight + this.heightOffset / 10.0F + this.internalHOffset, (this.yTile * 4), ((this.xTile + 1) * 4), this.groundHeight + this.heightOffset / 10.0F + this.internalHOffset + modelHeight, ((this.yTile + 1) * 4));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     if (oldGroundHeight != this.groundHeight)
/*     */     {
/*     */ 
/*     */       
/* 208 */       if (world.getCollisionManager().removeStructure(this)) {
/* 209 */         world.getCollisionManager().addStructure(this);
/*     */       }
/*     */     }
/* 212 */     updateTransform();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {
/* 218 */     for (SubPickableUnit subunit : this.subPickableUnitList) {
/* 219 */       subunit.preparePick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void updateTransform() {
/* 225 */     float directionAngle = -180.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     this.renderTransform.translation.set(getXPos() + this.xOffset - world.getRenderOriginX(), getHPos(), getYPos() + this.yOffset - world.getRenderOriginY());
/* 233 */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians((-180.0F + this.rotation)), 0.0F);
/*     */     
/* 235 */     this.renderModelMatrix.fromTransform(this.renderTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStatic() {
/* 241 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 247 */     if (this.roofState == StructureConstants.FloorState.PLANNING) {
/* 248 */       return "planned " + this.roofType.toString().toLowerCase();
/*     */     }
/* 250 */     return this.roofType.toString().toLowerCase();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 256 */     pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev());
/* 257 */     pd.addDevText((this.model.getResourceUrl().toString().equalsIgnoreCase("internal:res/missingmodel/bag.xsi") ? "Missing: " : "Model: ") + this.modelName, world
/* 258 */         .getServerConnection().isDev());
/* 259 */     pd.addDevText(" dam: " + this.damageState);
/* 260 */     pd.addDevText("x,y = [" + this.xTile + ", " + this.yTile + "] distant=" + (!this.isClose ? 1 : 0));
/* 261 */     pd.addDevText("id: " + getId() + "  layer: " + getLayer());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 267 */     if (getModelWrapper() != null)
/* 268 */       return getModelWrapper().getAnimation(name); 
/* 269 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 275 */     return this.model;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeightOffset() {
/* 281 */     return this.heightOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) {
/* 287 */     models.add(this.model);
/* 288 */     matrix.add(this.renderModelMatrix);
/* 289 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 295 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_NORMAL);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderShadow(Queue queue) {
/* 301 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 307 */     renderClose(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 313 */     renderClose(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderClose(Queue queue, RenderState state, Color color, ModelRenderMode mode) {
/* 318 */     if (!this.model.isLoaded()) {
/*     */       return;
/*     */     }
/* 321 */     this.model.render(queue, this.renderModelMatrix, color, null, null, null, state, mode, 0, 0.0F, this.currentLod);
/*     */   }
/*     */ 
/*     */   
/*     */   final void changeModel(String newModelName) {
/* 326 */     this.baseModelName = newModelName;
/* 327 */     updateModel();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotation(float rotation) {
/* 332 */     this.rotation = rotation;
/* 333 */     touch();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotation() {
/* 338 */     return this.rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getSpecialRoofId() {
/* 343 */     return this.specialRoofId;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureConstants.FloorMaterial getMaterial() {
/* 348 */     return this.roofMaterial;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setInternalHOffset(float internalHOffset) {
/* 353 */     this.internalHOffset = internalHOffset;
/* 354 */     touch();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 360 */     return (Texture)IconLoader.getIcon(Short.valueOf((short)StructureConstants.FloorType.getIconId(this.roofType, this.roofMaterial, this.roofState)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 366 */     return (short)StructureConstants.FloorType.getIconId(this.roofType, this.roofMaterial, this.roofState);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModel() {
/* 372 */     return this.model;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\RoofData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */