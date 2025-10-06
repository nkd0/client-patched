/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.TerrainDataBuffer;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.OutlineColors;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*     */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*     */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*     */ import com.wurmonline.client.renderer.effects.Effect;
/*     */ import com.wurmonline.client.renderer.effects.TorchFlame;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public abstract class StaticModelRenderable
/*     */   extends CellRenderable
/*     */   implements ModelLoadListener
/*     */ {
/*     */   public static final int MAX_LOD_LEVELS = 3;
/*     */   protected float x;
/*     */   protected float h;
/*     */   protected float y;
/*     */   protected float yaw;
/*     */   protected float pitch;
/*     */   protected float roll;
/*     */   protected final float scale;
/*     */   private SecureStrings modelName;
/*     */   protected ModelResourceWrapper model;
/*     */   private boolean onGround = false;
/*     */   private int layer;
/*  46 */   private final List<PendingEffect> pendingEffects = new ArrayList<>();
/*     */   
/*     */   final float[] terrainNormal;
/*     */   private RenderVector[] points;
/*     */   private RenderVector s;
/*     */   final RenderVector calcNormal;
/*     */   
/*     */   private static final class PendingEffect
/*     */   {
/*     */     private final byte effectType;
/*  56 */     private final byte[] data = new byte[4];
/*     */ 
/*     */     
/*     */     PendingEffect(byte effectType, byte data0, byte data1, byte data2, byte data3) {
/*  60 */       this.effectType = effectType;
/*  61 */       this.data[0] = data0;
/*  62 */       this.data[1] = data1;
/*  63 */       this.data[2] = data2;
/*  64 */       this.data[3] = data3;
/*     */     }
/*     */ 
/*     */     
/*     */     byte getEffectType() {
/*  69 */       return this.effectType;
/*     */     }
/*     */ 
/*     */     
/*     */     byte[] getData() {
/*  74 */       return this.data;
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
/*     */   public void initialize() {
/* 111 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPos(float x, float h, float y, boolean update) {
/* 116 */     setPos(x, h, y);
/* 117 */     if (update) {
/*     */       
/* 119 */       this.x = x;
/* 120 */       this.h = h;
/* 121 */       this.y = y;
/* 122 */       this.onGround = (h == -3000.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   final void changeModel(SecureStrings newModelName) {
/* 128 */     this.modelName = newModelName;
/* 129 */     this.model.removeLoadListener(this);
/*     */     
/* 131 */     if (this.model.isLoaded()) {
/*     */       
/* 133 */       if (this.model.getModelData().hasAnimation())
/*     */       {
/* 135 */         ColladaAnimationHandler.getInstance().addToRemoveSynchQue(this);
/*     */       }
/*     */       
/* 138 */       removeCustomEffects();
/*     */     } 
/*     */     
/* 141 */     this.model = ModelResourceLoader.getModel(this.modelName.toString());
/* 142 */     this.model.addLoadListener(this);
/*     */   }
/*     */ 
/*     */   
/*     */   private final SecureStrings getModelName() {
/* 147 */     return this.modelName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void touch() {
/* 153 */     super.touch();
/* 154 */     updatePos();
/*     */   }
/*     */   
/* 157 */   StaticModelRenderable(SecureStrings modelName, float x, float h, float y, float rot, int layer, float scale) { this.terrainNormal = new float[3];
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
/* 457 */     this.s = new RenderVector(1.0F, 1.0F, 1.0F);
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
/* 583 */     this.calcNormal = new RenderVector(); this.modelName = modelName; this.x = x; this.h = h; this.y = y; this.yaw = rot; this.layer = layer; this.scale = scale; this.approximateDiameter = 0.0F; this.approximateUnmodifiedDiameter = 0.0F; this.hasLod = false; this.currentLod = TriangleMesh.LODLevel.NONE; this.maxLod = TriangleMesh.LODLevel.NONE; updatePos(); this.onGround = (h == -3000.0F); setPos(x, h, y); getVolume().set(x - 2.0F, h - 2.0F, y - 2.0F, x + 2.0F, h + 2.0F, y + 2.0F); this.model = ModelResourceLoader.getModel(modelName.toString()); }
/*     */   private void updatePos() { if (!this.onGround || !world.getNearTerrainBuffer().isValid(this.x, this.y) || getParent() != null) return;  float heightSize = 0.0F; if (this.model.isLoaded()) { getTerrainNormal(this.x, this.y, this.terrainNormal); setPitchRoll(this.terrainNormal); heightSize = getVolume().getSizeH(); }  float oldH = this.h; if (getApproximateUnmodifiedDiameter() == 0.0F) setVolumeFromModel();  if (this.layer >= 0) { if (getApproximateUnmodifiedDiameter() < 0.7F) { this.h = world.getNearTerrainBuffer().getInterpolatedHeight(this.x, this.y); float displacement = TerrainLod.getDisplacement(world, (TerrainDataBuffer)world.getNearTerrainBuffer(), (int)(this.x * 4.0F), (int)(this.y * 4.0F)); this.h += TerrainLod.getRealDisplacement(this.h, displacement); if (heightSize < 0.2F) { float h1 = world.getNearTerrainBuffer().getInterpolatedHeight(this.x, this.y); float result = this.h - h1 - getVolume().getSizeH(); if (result < 0.0F) this.h = h1;  }  } else { this.h = world.getNearTerrainBuffer().getInterpolatedHeight(this.x, this.y); }  } else { this.h = world.getCaveBuffer().getInterpolatedFloor(this.x, this.y); }  if (this.h != oldH) { setPos(this.x, this.h, this.y); setVolumeFromModel(); updated(); }  }
/*     */   public GroundItemCellRenderable getParent() { return null; }
/*     */   public boolean isOnGround() { return this.onGround; }
/*     */   public void setOnGround(boolean onGround) { this.onGround = onGround; }
/*     */   public void setLayer(int layer) { this.layer = layer; }
/*     */   public ModelResourceWrapper getModelWrapper() { return this.model; }
/*     */   public boolean wantNewModelCopy() { return true; }
/*     */   public final void modelLoaded(ModelResourceWrapper loadedModel) { this.model = loadedModel; updatePos(); setVolumeFromModel(); processPendingEffects(); if (this.cell != null) this.cell.renderableUpdated(this);  setIdleAnimation(loadedModel.getAnimation("idle")); setIdleSwimAnimation(loadedModel.getAnimation("idleSwim")); if (loadedModel.isCollada()) { if (loadedModel.hasAnimation()) { ColladaAnimationHandler.getInstance().addToSynchQue(this); ColladaModelData modelData = (ColladaModelData)loadedModel.getModelData(); if (Options.colladaAnimations.value() == 0) modelData.initializeModel(world);  if (modelData.getModel() != null) { if (getIdleAnimationList() == null) if (modelData.getModel().getNumberOfExtraIdleAnimations() != 0) { setIdleAnimationList(new String[modelData.getModel().getNumberOfExtraIdleAnimations()]); for (int i = 0; i < (getIdleAnimationList()).length; i++) getIdleAnimationList()[i] = "idle" + i;  }   initializeAnimationEffects(modelData.getModel()); }  }  if (loadedModel.getModelData() instanceof ColladaModelData) { ColladaModelData modelData = (ColladaModelData)loadedModel.getModelData(); if (modelData.getModel() != null) if (!(modelData.getModel()).customParticleEffectList.isEmpty()) for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) { CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i); CustomParticleEffectInfo effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(ce.getName()); if (effectInfo != null) { ce.initialize(world, effectInfo, this, getLayer(), 0.0F); world.getWorldRenderer().getEffectRenderer().addEffect((Effect)ce); }  }    }  }  if (loadedModel.getModelData() != null) if (loadedModel.getModelData() instanceof AbstractColladaModelData) { AbstractColladaModelData modelData = (AbstractColladaModelData)loadedModel.getModelData(); if (modelData.getModel() != null)
/*     */           setOffsetScale(modelData.getModel().getOffsetScale());  }   checkForMaxLod(loadedModel); this.initializeAnimationOffset = true; }
/*     */   public void addEffect(byte effectType, byte data0, byte data1, byte data2, byte data3) { switch (effectType) { case 4: changeModel(new SecureStrings(getModelName().toString().concat(".lit"))); this.pendingEffects.add(new PendingEffect(effectType, data0, data1, data2, data3)); if (this.model.isLoaded())
/* 594 */           processPendingEffects();  return; }  super.addEffect(effectType, data0, data1, data2, data3); } private final void setPitchRoll(float[] normal) { if (!this.onGround) {
/*     */       
/* 596 */       resetPitchRoll();
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 601 */     ModelDataBounds modelDataBounds = getModelWrapper().getBounds();
/* 602 */     float height = Math.abs(((Volume)modelDataBounds).h1 - ((Volume)modelDataBounds).h0);
/* 603 */     float width = Math.abs(((Volume)modelDataBounds).x1 - ((Volume)modelDataBounds).x0);
/* 604 */     float length = Math.abs(((Volume)modelDataBounds).y1 - ((Volume)modelDataBounds).y0);
/*     */     
/* 606 */     RenderVector zv = new RenderVector(0.0F, 0.0F, 1.0F);
/*     */     
/* 608 */     float cosangleX = RenderVector.dotProduct(this.calcNormal.set(normal[0], 0.0F, normal[2]).normalize(), zv);
/*     */     
/* 610 */     float angleX = (float)Math.toDegrees(Math.acos(cosangleX));
/*     */ 
/*     */     
/* 613 */     float cosangleY = RenderVector.dotProduct(this.calcNormal.set(0.0F, normal[1], normal[2]).normalize(), zv);
/*     */     
/* 615 */     float angleY = (float)Math.toDegrees(Math.acos(cosangleY));
/*     */ 
/*     */ 
/*     */     
/* 619 */     float xModelRotAmount = (float)Math.cos(Math.toRadians((this.yaw - 270.0F)));
/* 620 */     float yModelRotAmount = (float)Math.cos(Math.toRadians((this.yaw - 180.0F)));
/*     */ 
/*     */     
/* 623 */     float newPitch = -Math.signum(normal[0]) * angleX * xModelRotAmount - Math.signum(normal[1]) * angleY * yModelRotAmount;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 632 */     if (1.5D * length > height && 
/* 633 */       Math.abs(newPitch) < 90.0F && (0.5F * height) * 
/* 634 */       Math.tan(Math.toRadians(newPitch)) < (0.5F * length)) {
/*     */       
/* 636 */       this.pitch = newPitch;
/* 637 */       this.pitchOriginal = newPitch;
/*     */     }
/*     */     else {
/*     */       
/* 641 */       this.pitch = 0.0F;
/* 642 */       this.pitchOriginal = 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 646 */     float newRoll = Math.signum(normal[0]) * angleX * yModelRotAmount - Math.signum(normal[1]) * angleY * xModelRotAmount;
/*     */     
/* 648 */     if (1.5D * width > height && 
/* 649 */       Math.abs(newRoll) < 90.0F && (0.5F * height) * 
/* 650 */       Math.tan(Math.toRadians(newRoll)) < (0.5F * width))
/*     */     
/* 652 */     { this.roll = newRoll;
/* 653 */       this.rollOriginal = newRoll; }
/*     */     
/*     */     else
/*     */     
/* 657 */     { this.roll = 0.0F;
/* 658 */       this.rollOriginal = 0.0F; }  }
/*     */   private void processPendingEffects() { for (PendingEffect effect : this.pendingEffects) { byte[] data; boolean flameVisible; String nullName; Vector nullOffset; TorchFlame torchFlame; byte effectType = effect.getEffectType(); switch (effectType) { case 4:
/*     */           data = effect.getData(); flameVisible = true; nullName = "flame"; nullOffset = this.model.getModelData().getNullOffset(nullName, new Vector()); if (nullOffset.vector[1] == 0.0F && nullOffset.vector[0] == 0.0F && nullOffset.vector[2] == 0.0F) { nullName = "lightsource"; nullOffset = this.model.getModelData().getNullOffset(nullName, nullOffset); flameVisible = false; if (nullOffset.vector[1] == 0.0F && nullOffset.vector[0] == 0.0F && nullOffset.vector[2] == 0.0F)
/*     */               nullOffset.vector[1] = this.model.getModelData().getBounds().getSizeH() / 2.0F;  } else { int count = 1; while (count < 11) { String nullNames = "flame" + count; Vector nullOffsets = this.model.getModelData().getNullOffset(nullNames, new Vector()); if (nullOffsets.vector[1] != 0.0F || nullOffsets.vector[0] != 0.0F || nullOffsets.vector[2] != 0.0F) { TorchFlame torchFlame1 = new TorchFlame(world, this, nullOffsets.vector[0], nullOffsets.vector[2], nullOffsets.vector[1], (data[0] & 0xFF) / 255.0F, (data[1] & 0xFF) / 255.0F, (data[2] & 0xFF) / 255.0F, flameVisible, nullNames); torchFlame1.setLayer(this.layer); this.torchFlames.add(torchFlame1); world.getWorldRenderer().getEffectRenderer().addEffect((Effect)torchFlame1); count++; }  }  }  torchFlame = new TorchFlame(world, this, nullOffset.vector[0], nullOffset.vector[2], nullOffset.vector[1], (data[0] & 0xFF) / 255.0F, (data[1] & 0xFF) / 255.0F, (data[2] & 0xFF) / 255.0F, flameVisible, nullName); torchFlame.setLayer(this.layer); torchFlame.setModifier(data[3]); this.torchFlames.add(torchFlame); world.getWorldRenderer().getEffectRenderer().addEffect((Effect)torchFlame); world.getLightManager(getLayer()).addLight((LightSource)torchFlame); }
/*     */        }
/*     */      this.pendingEffects.clear(); }
/* 664 */   public final Color getOutlineColor() { return OutlineColors.NEUTRAL; } public final void resetPitchRoll() { this.pitch = 0.0F;
/* 665 */     this.roll = 0.0F;
/* 666 */     this.pitchOriginal = 0.0F;
/* 667 */     this.rollOriginal = 0.0F; } public final boolean isLoaded() { return this.model.isLoaded(); }
/*     */   public final TriangleMesh.LODLevel getCurrentLodLevel() { return this.currentLod; }
/*     */   protected final void setVolumeFromModel() { if (isLoaded()) { ModelDataBounds modelDataBounds = this.model.getPickingBounds(); if (this.points == null) { this.points = new RenderVector[8]; this.points[0] = new RenderVector(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y0); this.points[1] = new RenderVector(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y0); this.points[2] = new RenderVector(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y0); this.points[3] = new RenderVector(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y0); this.points[4] = new RenderVector(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y1); this.points[5] = new RenderVector(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y1); this.points[6] = new RenderVector(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y1); this.points[7] = new RenderVector(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y1); } else { this.points[0].set(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y0); this.points[1].set(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y0); this.points[2].set(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y0); this.points[3].set(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y0); this.points[4].set(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y1); this.points[5].set(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h1, ((Volume)modelDataBounds).y1); this.points[6].set(((Volume)modelDataBounds).x1, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y1); this.points[7].set(((Volume)modelDataBounds).x0, ((Volume)modelDataBounds).h0, ((Volume)modelDataBounds).y1); }  this.s.set(this.scale + getOffsetScale(), this.scale + getOffsetScale(), this.scale + getOffsetScale()); float rX = this.x; float rH = this.h; float rY = this.y; float offYaw = 0.0F; float offPitch = 0.0F; float offRoll = 0.0F; if (this instanceof GroundItemCellRenderable) { GroundItemCellRenderable rend = (GroundItemCellRenderable)this; GroundItemCellRenderable parent = rend.getParent(); if (parent != null) { Vector3f realPos = new Vector3f(this.x, this.h, this.y); parent.getWorldModelMatrix().transformInPlace(realPos); rX = realPos.x; rH = realPos.y; rY = realPos.z; offYaw = parent.getRot(); offPitch = parent.getPitch(); offRoll = parent.getRoll(); }  }  double yawRadian = -Math.toRadians((this.yaw + offYaw)); double pitchRadian = -Math.toRadians((this.pitch - offPitch)); double rollRadian = -Math.toRadians((this.roll + offRoll)); for (int i = 0; i < 8; i++) { this.points[i].scale(this.s); this.points[i].rotateY(yawRadian); if (rollRadian != 0.0D)
/*     */           this.points[i].rotateXsmallangle(rollRadian);  if (pitchRadian != 0.0D)
/*     */           this.points[i].rotateZsmallangle(pitchRadian);  this.points[i].add(rX, rH, rY); }  float minX = this.points[0].getX(); float minY = this.points[0].getY(); float minZ = this.points[0].getZ(); float maxX = this.points[0].getX(); float maxY = this.points[0].getY(); float maxZ = this.points[0].getZ(); for (int j = 0; j < 8; j++) { minX = Math.min(this.points[j].getX(), minX); minY = Math.min(this.points[j].getY(), minY); minZ = Math.min(this.points[j].getZ(), minZ); maxX = Math.max(this.points[j].getX(), maxX); maxY = Math.max(this.points[j].getY(), maxY); maxZ = Math.max(this.points[j].getZ(), maxZ); }  getVolume().set(minX, minY, minZ, maxX, maxY, maxZ); this.approximateDiameter = (getVolume().getSizeX() + getVolume().getSizeY() + getVolume().getSizeH()) / 3.0F; this.approximateUnmodifiedDiameter = (modelDataBounds.getSizeX() + modelDataBounds.getSizeY() + modelDataBounds.getSizeH()) / 3.0F; }  }
/*     */   private final void getTerrainNormal(float xPos, float yPos, float[] norm) { if (this.layer >= 0) { world.getNearTerrainBuffer().getRealNormal(xPos, yPos, norm); }
/*     */     else { world.getCaveBuffer().getNormal(xPos, yPos, norm); }
/*     */      }
/* 675 */   public boolean isVisible(Frustum frustum) { boolean visible = getVolume().isVisible(frustum);
/* 676 */     if (frustum.controlVisible)
/* 677 */       setWasVisible(visible); 
/* 678 */     return visible; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getRot() {
/* 687 */     return this.yaw;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isStatic() {
/* 693 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updated() {
/* 699 */     super.updated();
/* 700 */     if (this.cell != null) {
/* 701 */       this.cell.renderableUpdated(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public float getScale() {
/* 706 */     return this.scale + getOffsetScale();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleWithoutOffset() {
/* 711 */     return this.scale;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPitch() {
/* 717 */     return this.pitch;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRoll() {
/* 722 */     return this.roll;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\StaticModelRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */