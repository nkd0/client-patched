/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.game.KingdomInfo;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.CreatureData;
/*      */ import com.wurmonline.client.renderer.FishingSystem;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.OutlineColors;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.RenderVector;
/*      */ import com.wurmonline.client.renderer.SubPickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.sound.MovableSoundSource;
/*      */ import com.wurmonline.client.sound.MovementSound;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.util.MaterialUtilities;
/*      */ import com.wurmonline.shared.util.MovementChecker;
/*      */ import java.util.List;
/*      */ import java.util.Random;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CreatureCellRenderable
/*      */   extends MobileModelRenderable
/*      */ {
/*      */   private final CreatureData creature;
/*   55 */   private boolean[] posUpdateLastTick = new boolean[6];
/*      */ 
/*      */   
/*      */   private boolean pitchModel = false;
/*      */ 
/*      */   
/*      */   private boolean rollModel = false;
/*      */ 
/*      */   
/*      */   private int attitude;
/*      */ 
/*      */   
/*      */   private AnimationData readyAnim;
/*      */   
/*   69 */   private float percentHealth = 0.0F;
/*      */ 
/*      */   
/*      */   private final boolean isFloating;
/*      */ 
/*      */   
/*      */   private boolean isItem = false;
/*      */ 
/*      */   
/*      */   private static final float TARGET_THRESHOLD_TRANS = 0.005F;
/*      */ 
/*      */   
/*      */   private static final float TARGET_THRESHOLD_ROT = 0.01F;
/*      */ 
/*      */   
/*      */   private boolean positionUpdated = false;
/*      */ 
/*      */   
/*      */   private boolean targetChanged = true;
/*      */ 
/*      */   
/*      */   private boolean isLoading = true;
/*      */   
/*      */   private boolean isControlled = false;
/*      */   
/*      */   private static final float APPROACH_FACTOR_COMMANDED = 3.0F;
/*      */   
/*      */   private static final float APPROACH_FACTOR_FREE = 10.0F;
/*      */   
/*   98 */   private PlayerArmorEquipement equippedArmor = new PlayerArmorEquipement();
/*      */   
/*      */   private boolean hasTarget = false;
/*      */   
/*      */   public boolean blendReadyStance = false;
/*      */   
/*  104 */   private int currentFightStance = 0;
/*      */   
/*  106 */   private float maxMovementAnimationSpeed = -1.0F;
/*      */ 
/*      */   
/*      */   private boolean hasHPosBeenUpdated = false;
/*      */ 
/*      */   
/*      */   private boolean isStillOnBridge = false;
/*      */   
/*  114 */   private long isStillOnBridgeBridgeID = -10L;
/*      */ 
/*      */ 
/*      */   
/*      */   boolean hasHPosBeenMoved = false;
/*      */ 
/*      */   
/*  121 */   private final float[] terrainNormal = new float[3];
/*      */   private float targetMovementDiffX;
/*      */   private float targetMovementDiffY;
/*      */   boolean calcHpos;
/*      */   private final RenderVector heading;
/*      */   private final RenderVector vel;
/*      */   private final float acceleration = 0.002F;
/*      */   public CreatureData getCreatureData() { return this.creature; }
/*      */   public final float getFinalHPos() { if (!isOnGround()) return getH();  if (world == null) return getH();  float hh = getH(); if (getBridgeId() > 0L) { float bridgeHeight = getBridgeHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue(), getLayer()); if (bridgeHeight != 0.0F) { hh = bridgeHeight; } else { hh = getTerrainHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()); }  } else { hh = getTerrainHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()); }  if (this.isFloating && hh < 0.0F) { hh = 0.0F; } else if (hh < getSwimHeightModified()) { hh = getSwimHeightModified(); }  return hh; }
/*      */   private final void getTerrainNormal(float xPos, float yPos, float[] norm) { getTerrainNormal(xPos, yPos, norm, -10L); }
/*      */   private final void getTerrainNormal(float xPos, float yPos, float[] norm, long OverrideIsOnBridgeId) { if (getBridgeId() > 0L || isStillOnBridge() || OverrideIsOnBridgeId > 0L) if (this.cell != null) { BridgePartData bridgePart = this.cell.getBridgeAtSurfaceAt((int)(xPos / 4.0F), (int)(yPos / 4.0F)); if (bridgePart != null) if (bridgePart.getBridgeId() == getBridgeId() || bridgePart.getBridgeId() == getIsStillOnBridgeBridgeID() || bridgePart.getBridgeId() == OverrideIsOnBridgeId) { bridgePart.getNormal(xPos, yPos, norm); return; }   }   if (this.layer >= 0) { world.getNearTerrainBuffer().getRealNormal(xPos, yPos, norm); } else { world.getCaveBuffer().getNormal(xPos, yPos, norm); }  }
/*  132 */   private final float getTerrainHeight(float xPos, float yPos) { if (this.layer >= 0) return world.getNearTerrainBuffer().getInterpolatedHeight(xPos, yPos);  return world.getCaveBuffer().getInterpolatedFloor(xPos, yPos); } protected final void updatePos() { posUpdated(); setVolumeFromModel(); if (this.cell != null) this.cell.mobileMoved(this);  } public void touch() { if (isOnGround()) if (heightValid()) this.positionSet = true;   } public String getHoverName() { String desc = this.creature.getName().toString(); if (!this.isItem && this.percentHealth < 100.0F) desc = desc + " (" + getHurtingDesc(this.percentHealth) + ")";  return desc; } public final void getHoverDescription(PickData pd) { if (!this.creature.getHoverText().isEmpty()) pd.addText(this.creature.getHoverText());  if (this.creature.getKingdomId() != 0 && this.creature.getKingdomId() != -1) { KingdomInfo kingdomInfo = (KingdomInfo)world.getKingdomList().get(Byte.valueOf(this.creature.getKingdomId())); if (kingdomInfo != null) { pd.addText(kingdomInfo.getName()); } else { pd.addText(getKingdomDesc(this.creature.getKingdomId())); }  }  pd.addDevText("model:" + this.creature.getModelName().toString(), world.getServerConnection().isDev()); pd.addDevText("url: " + getModelWrapper().getResourceUrl().toString(), world.getServerConnection().isDev()); addTexturepathToDevText(pd); byte materialId = this.creature.getMaterialId(); pd.addDevText("material (id):  " + MaterialUtilities.getMaterialString(materialId) + " (" + materialId + ")"); pd.addDevText("layer:        " + this.creature.getLayer()); pd.addDevText("LOD: " + this.currentLod); } private static final String getHurtingDesc(float phealth) { String toRet = "Healthy"; if (phealth < 85.0F) toRet = "Hurt";  if (phealth < 65.0F) toRet = "Wounded";  if (phealth < 35.0F) toRet = "Bleeding";  if (phealth < 15.0F) toRet = "Dying";  return toRet; } private static final String getKingdomDesc(byte kingdomId) { String toRet = ""; switch (kingdomId) { case 4: toRet = toRet + "Freedom"; return toRet;case 3: toRet = toRet + "Hots"; return toRet;case 1: toRet = toRet + "Jenn Kellon"; return toRet;case 2: toRet = toRet + "Mol Rehan"; return toRet;case 0: toRet = toRet + "No kingdom"; return toRet;case -1: toRet = toRet + "Unknown"; return toRet; }  toRet = toRet + "Unknown"; return toRet; } public final void move(float x1, float y1, float h1, float rot1) { this.posTargets[3] = rot1; if (world.getPlayer().isCarrierController() && world.getPlayer().getCarrierCreature() == this) return;  setOnGround((h1 == -3000.0F)); float oldHPos = this.posTargets[2]; if (!isOnGround()) { this.posTargets[2] = h1; } else { this.posTargets[2] = 0.0F; }  if (oldHPos != this.posTargets[2]) this.hasHPosBeenMoved = true;  this.posTargets[0] = x1; this.posTargets[1] = y1; float dofOld = this.interTickPos[0].getValue(); float targetDiff = this.posTargets[0] - dofOld; this.targetMovementDiffX = targetDiff * 0.041666668F; dofOld = this.interTickPos[1].getValue(); targetDiff = this.posTargets[1] - dofOld; this.targetMovementDiffY = targetDiff * 0.041666668F; this.targetChanged = true; } public CreatureCellRenderable(World theworld, CreatureData creature1) { super(creature1.getModelName(), creature1.getX(), creature1.getH(), creature1.getY(), creature1.getRot(), creature1
/*  133 */         .getLayer());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  465 */     this.targetMovementDiffX = 0.0F;
/*  466 */     this.targetMovementDiffY = 0.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  560 */     this.calcHpos = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1436 */     this.heading = new RenderVector(0.0F, 1.0F, 0.0F);
/* 1437 */     this.vel = new RenderVector(0.0F, 0.0F, 0.0F);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1483 */     this.acceleration = 0.002F; creature1.setRenderable(this); this.creature = creature1; this.isFloating = this.creature.isFloating(); this.posTargets[0] = creature1.getX(); this.posTargets[1] = creature1.getY(); this.posTargets[3] = creature1.getRot(); this.interTickPos[0].reallySetValue(this.posTargets[0]); this.interTickPos[1].reallySetValue(this.posTargets[1]); this.interTickPos[3].reallySetValue(this.posTargets[3]); this.interTickOffset[0].reallySetValue(0.0F); this.interTickOffset[1].reallySetValue(0.0F); this.interTickOffset[2].reallySetValue(0.0F); if (!isOnGround()) { this.posTargets[2] = creature1.getH(); this.interTickPos[2].reallySetValue(this.posTargets[2]); }  if (getModelWrapper() != null && getModelWrapper().isLoaded()) { determineCreatureRotType(); if (this.pitchModel || this.rollModel) { float[] terrainNormal = new float[3]; getTerrainNormal(creature1.getX(), creature1.getY(), terrainNormal); setCreaturePitchRollTarget(terrainNormal); this.interTickPos[4].reallySetValue(this.posTargets[4]); this.interTickPos[5].reallySetValue(this.posTargets[5]); }  }  if (this.movementData == null) this.movementData = new MovementData(null, 0.0F, MovementSound.MovementType.WALK);  loadMaterialColor(); this.isCreature = ((getId() & 0xFFL) == 1L); }
/*      */   private final boolean moveDOFtoTarget(int dof, boolean isRotation, float factor) { boolean updated = false; float threshold = isRotation ? 0.01F : 0.005F; float dofOld = this.interTickPos[dof].getValue(); float targetDiff = this.posTargets[dof] - dofOld; if (isRotation) { while (targetDiff < -180.0F) targetDiff += 360.0F;  while (targetDiff >= 180.0F) targetDiff -= 360.0F;  }  if (Math.abs(targetDiff) > threshold) { updated = true; if (dof == 0) { this.interTickPos[dof].setValue(dofOld + this.targetMovementDiffX); } else if (dof == 1) { this.interTickPos[dof].setValue(dofOld + this.targetMovementDiffY); } else { this.interTickPos[dof].setValue(dofOld + targetDiff / factor); }  } else if (targetDiff != 0.0F) { updated = true; this.interTickPos[dof].reallySetValue(this.posTargets[dof]); } else if (this.posUpdateLastTick[dof]) { this.interTickPos[dof].reallySetValue(dofOld); }  if (dof == 0 || dof == 1) if (this.posTargets[dof] == this.oldPosTargets[dof]) if (Math.abs(targetDiff) > Math.abs(this.oldTargetDiff[dof])) { updated = true; this.interTickPos[dof].reallySetValue(this.posTargets[dof]); this.targetMovementDiffX = 0.0F; this.targetMovementDiffY = 0.0F; }    this.oldTargetDiff[dof] = targetDiff; this.oldPosTargets[dof] = this.posTargets[dof]; this.posUpdateLastTick[dof] = updated; return updated; }
/*      */   public void setCalcHPos() { this.calcHpos = true; }
/*      */   public void gameTick() { super.gameTick(); if (getMountItems() != null) getMountItems().updateItems();  this.positionUpdated = false; if (this.isLoading) { if (!isLoaded() || (this.layer >= 0 && !world.getNearTerrainBuffer().isValid(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()))) return;  if (this.layer < 0 && !this.hitched && !world.getCaveBuffer().isValid(this.interTickPos[0].getValue(), this.interTickPos[1].getValue())) if (!world.getServerConnection().isDev()) return;   this.isLoading = false; this.positionUpdated = true; }  if (this.layer < 0 && world.getServerConnection().isDev()) this.positionUpdated = true;  if (this.carrierCreature != null) if (this.carrierCreature.interTickPos[2].getValue() != 0.0F || this.carrierCreature.isFloating || this.carrierCreature.hasHPosBeenUpdated()) { tickCarried(); return; }   if (!this.posUpdateLastTick[0] && !this.posUpdateLastTick[1] && !this.posUpdateLastTick[2] && !this.posUpdateLastTick[3] && !this.posUpdateLastTick[4] && !this.posUpdateLastTick[5] && !this.targetChanged && !this.positionUpdated && !this.positionSet && !this.isFloating && !this.calcHpos) return;  float rateChangeFactor = isControlled() ? 3.0F : 10.0F; this.positionUpdated |= moveDOFtoTarget(0, false, rateChangeFactor); this.positionUpdated |= moveDOFtoTarget(1, false, rateChangeFactor); this.positionUpdated |= moveDOFtoTarget(3, true, rateChangeFactor * 2.4F); if (getBridgeId() > 0L || isStillOnBridge()) { float xOld = this.interTickPos[0].getValue(0.0F); float yOld = this.interTickPos[1].getValue(0.0F); float bridgeHeight = getBridgeHeight(xOld, yOld, getLayer()); if (isControlled()) { this.positionUpdated |= moveDOFtoTarget(2, false, rateChangeFactor); if (bridgeHeight == 0.0F) { setStillOnBridge(false); setIsStillOnBridgeBridgeID(-10L); }  } else if (bridgeHeight != 0.0F) { this.interTickPos[2].setValue(bridgeHeight); } else { setStillOnBridge(false); setIsStillOnBridgeBridgeID(-10L); if (!isOnGround()) { this.positionUpdated |= moveDOFtoTarget(2, false, rateChangeFactor); } else { float hNew = getTerrainHeight(xOld, yOld); this.interTickPos[2].setValue(hNew); this.positionUpdated = true; }  }  getTerrainNormal(xOld, yOld, this.terrainNormal); setCreaturePitchRollTarget(this.terrainNormal); } else if (!isOnGround()) { this.positionUpdated |= moveDOFtoTarget(2, false, rateChangeFactor); setCreaturePitchRollTarget(upNormal); } else if ((this.positionUpdated || this.positionSet) && !isControlled()) { float hOld = this.interTickPos[2].getValue(); float xOld = this.interTickPos[0].getValue(0.0F); float yOld = this.interTickPos[1].getValue(0.0F); float hNew = getTerrainHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()); this.interTickPos[2].setValue(getTerrainHeight(xOld, yOld)); this.interTickPos[2].setValue(hNew); this.hasHPosBeenUpdated = true; if (this.isFloating && hNew < 0.0F) { this.interTickPos[2].reallySetValue(0.0F); this.posTargets[4] = 0.0F; this.posTargets[5] = 0.0F; } else if (hNew < getSwimHeightModified()) { this.interTickPos[2].reallySetValue(getSwimHeightModified()); this.posTargets[4] = 0.0F; this.posTargets[5] = 0.0F; } else if (this.pitchModel || this.rollModel) { getTerrainNormal(xOld, yOld, this.terrainNormal); setCreaturePitchRollTarget(this.terrainNormal); }  if (this.interTickPos[2].getValue() != hOld) this.positionUpdated = true;  } else if (this.hasHPosBeenMoved) { float xOld = this.interTickPos[0].getValue(0.0F); float yOld = this.interTickPos[1].getValue(0.0F); float hOld = this.interTickPos[2].getValue(); float hNew = getTerrainHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()); this.interTickPos[2].setValue(getTerrainHeight(xOld, yOld)); this.interTickPos[2].setValue(hNew); if (this.interTickPos[2].getValue() != hOld)
/*      */         this.positionUpdated = true;  }  this.hasHPosBeenMoved = false; if (this.isFloating && this.layer >= 0) { float depth = getTerrainHeight(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()); if (depth < 0.0F) { float depthFactor = depth - 1.0F; if (depthFactor < -10.0F)
/*      */           depthFactor = -10.0F;  float windFactor = Math.abs((world.getWeather()).windForce); float delta = (world.getWeather()).windDir - 180.0F - getYawValue(1.0F); float angleDiff = Math.abs(Math.min(360.0F - delta, delta)); float rotFactor = 1.0F - Math.abs(90.0F - angleDiff) / 90.0F; int randomShift = (int)(getId() % 234L); float speedFactor = 1.0F; if (getModelWrapper().isLoaded())
/*      */           speedFactor = 1.0F / (0.5F + getModelWrapper().getBounds().getSizeX() / 7.0F);  this.posTargets[5] = (0.1F + windFactor * depthFactor * rotFactor) * (float)Math.sin((world.getSecondsPlayed() * speedFactor + randomShift)); this.posTargets[4] = 0.0F; }  }  this.positionUpdated |= moveDOFtoTarget(4, true, 3.0F); this.positionUpdated |= moveDOFtoTarget(5, true, 3.0F); if (this.positionUpdated || this.positionSet || this.calcHpos) { this.calcHpos = false; setRenderPos(0.0F); updatePos(); if (!isControlled())
/*      */         calcWalkSpeed();  this.positionUpdated = true; this.positionSet = false; this.targetChanged = false; } else { this.movementData.setWalkSpeed(0.0F); }  if (getModelWrapper().isLoaded() && this.carrierCreature != null && !this.hitched)
/*      */       getMountOffset().calculateMountOffsetCreatureCell(this, this.carrierCreature);  }
/* 1492 */   private float getBridgeHeight(float xPos, float yPos, int layer) { return getBridgeHeight(xPos, yPos, getBridgeId(), getIsStillOnBridgeBridgeID(), layer); } private void calculateVelocity(float targetSpeed) { float velocity = this.movementData.getVelocity();
/* 1493 */     if (velocity < Math.abs(targetSpeed)) {
/*      */       
/* 1495 */       if (velocity + 0.002F >= Math.abs(targetSpeed))
/*      */       {
/* 1497 */         velocity = targetSpeed;
/*      */       }
/*      */       else
/*      */       {
/* 1501 */         velocity += 0.002F;
/*      */       }
/*      */     
/* 1504 */     } else if (velocity > Math.abs(targetSpeed)) {
/*      */       
/* 1506 */       if (velocity - 0.002F <= Math.abs(targetSpeed)) {
/*      */         
/* 1508 */         velocity = targetSpeed;
/*      */       }
/*      */       else {
/*      */         
/* 1512 */         velocity -= 0.002F;
/*      */       } 
/*      */     } 
/* 1515 */     if (velocity < 0.0F)
/*      */     {
/* 1517 */       velocity = 0.0F;
/*      */     }
/*      */     
/* 1520 */     this.movementData.setVelocvity(velocity); } private float getBridgeHeight(float xPos, float yPos, long bridgeId, long isStillOnBridgeBridgeIDToUse, int layer) { int tileX = (int)(xPos / 4.0F); int tileY = (int)(yPos / 4.0F); float bridgeHeight = 0.0F; Cell newCell = world.getCellRenderer().findCellFromTile(tileX, tileY, layer); if (newCell != null) { BridgePartData bridgePart = newCell.getBridgeAtSurfaceAt(tileX, tileY); if (bridgePart != null) if (bridgePart.getBridgeId() == bridgeId || bridgePart.getBridgeId() == isStillOnBridgeBridgeIDToUse) bridgeHeight = bridgePart.getBridgeInterpolatedHeight(xPos, yPos);   }  return bridgeHeight; } protected BridgeConstants.BridgeMaterial getBridgeMaterial(float xPos, float yPos) { int tileX = (int)(xPos / 4.0F); int tileY = (int)(yPos / 4.0F); Cell newCell = world.getCellRenderer().findCellFromTile(tileX, tileY, 0); if (newCell != null) { BridgePartData bridgePart = newCell.getBridgeAtSurfaceAt(tileX, tileY); if (bridgePart != null) return bridgePart.getMaterial();  }  return null; }
/*      */   private void tickCarried() { float xOld = this.interTickPos[0].getValue(); float yOld = this.interTickPos[1].getValue(); float hOld = this.interTickPos[2].getValue(); float rateChangeFactor = this.hitched ? 3.0F : 10.0F; if (this.hitched) this.posTargets[3] = this.carrierCreature.getYawValue(1.0F);  this.positionUpdated |= moveDOFtoTarget(3, true, rateChangeFactor); float phi = (float)Math.toRadians(this.carrierCreature.interTickPos[3].getValue()); float carrierX = this.carrierCreature.interTickPos[0].getValue(); float carrierY = this.carrierCreature.interTickPos[1].getValue(); float carrierH = this.carrierCreature.getFinalHPos(); if (this.carrierCreature != null) if (getModelWrapper().isCollada()) { getMountOffset().calculateMountOffsetCreatureCell(this, this.carrierCreature); setVolumeFromModel(); }   RenderVector hitchOffset = new RenderVector(this.offsets[0], this.offsets[1], this.offsets[2]); RenderVector hitchedPos = new RenderVector(carrierX, carrierY, carrierH); hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.roll)); hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.pitch)); hitchOffset.rotateZ((phi + 1.5707964F)); hitchedPos.add(hitchOffset); if (this.hitched) if (this.layer < 0 && !world.getCaveBuffer().isValid(hitchedPos.getX(), hitchedPos.getY())) { hitchedPos.setZ(carrierH + this.offsets[2]); } else if (getBridgeId() > 0L || isStillOnBridge()) { if (this.carrierCreature != null) if (this.carrierCreature.getBridgeId() > 0L || this.carrierCreature.isStillOnBridge()) { float carrierBridgeheight = getBridgeHeight(this.carrierCreature.getX(), this.carrierCreature.getY(), this.carrierCreature.getBridgeId(), this.carrierCreature.getIsStillOnBridgeBridgeID(), this.carrierCreature.getLayer()); if (carrierBridgeheight != 0.0F) carrierH = carrierBridgeheight;  }   float bridgeHeight = getBridgeHeight(hitchedPos.getX(), hitchedPos.getY(), getLayer()); if (bridgeHeight != 0.0F) { hitchedPos.setZ(bridgeHeight + this.offsets[2]); } else { if (isOnGround()) { hitchedPos.setZ(getTerrainHeight(hitchedPos.getX(), hitchedPos.getY()) + this.offsets[2]); } else { hitchedPos.setZ(hOld + this.offsets[2]); }  setStillOnBridge(false); setIsStillOnBridgeBridgeID(-10L); }  } else { float hitchedHOnBridge = 0.0F; if (this.carrierCreature != null) if (this.carrierCreature.getBridgeId() > 0L || this.carrierCreature.isStillOnBridge()) { float carrierBridgeheight = getBridgeHeight(this.carrierCreature.getX(), this.carrierCreature.getY(), this.carrierCreature.getBridgeId(), this.carrierCreature.getIsStillOnBridgeBridgeID(), this.carrierCreature.getLayer()); if (carrierBridgeheight != 0.0F) carrierH = carrierBridgeheight;  hitchedHOnBridge = getBridgeHeight(hitchedPos.getX(), hitchedPos.getY(), this.carrierCreature.getBridgeId(), this.carrierCreature.getIsStillOnBridgeBridgeID(), this.carrierCreature.getLayer()); }   if (hitchedHOnBridge != 0.0F) { hitchedPos.setZ(hitchedHOnBridge + this.offsets[2]); } else if (isOnGround()) { hitchedPos.setZ(getTerrainHeight(hitchedPos.getX(), hitchedPos.getY()) + this.offsets[2]); } else { hitchedPos.setZ(hOld + this.offsets[2]); }  }   float xNew = hitchedPos.getX(); float yNew = hitchedPos.getY(); float hNew = hitchedPos.getZ(); this.positionUpdated = true; if (this.hitched && (this.pitchModel || this.rollModel)) { long carrierBridgeId = -10L; if (this.carrierCreature != null && this.carrierCreature.getBridgeId() > 0L) carrierBridgeId = this.carrierCreature.getBridgeId();  getTerrainNormal(hitchedPos.getX(), hitchedPos.getY(), this.terrainNormal, carrierBridgeId); setCreaturePitchRollTarget(this.terrainNormal); }  if (this.hitched) { if (this.pitchModel) this.positionUpdated |= moveDOFtoTarget(4, true, 3.0F);  if (this.rollModel) this.positionUpdated |= moveDOFtoTarget(5, true, 3.0F);  }  if (this.positionUpdated || this.positionSet) { this.positionSet = false; this.positionUpdated = true; this.interTickPos[0].setValue(xNew); this.interTickPos[1].setValue(yNew); this.interTickPos[2].setValue(hNew); if (this.hitched) calcWalkSpeed();  hitchedPos.subtract(carrierX, carrierY, carrierH); this.interTickOffset[0].setValue(hitchedPos.getX()); this.interTickOffset[1].setValue(hitchedPos.getY()); this.interTickOffset[2].setValue(hitchedPos.getZ()); setRenderPos(0.0F); updatePos(); }  }
/*      */   protected void prepareRender() { if ((this.positionUpdated || this.positionSet) && !this.isLoading) { float tickFraction = world.getTickFraction(); setRenderPos(tickFraction); }  super.prepareRender(); }
/*      */   public void preparePick() {}
/*      */   private final boolean heightValid() { if (this.layer >= 0 && world.getNearTerrainBuffer().isValid(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()))
/*      */       return true;  if (this.layer < 0 && world.getCaveBuffer().isValid(this.interTickPos[0].getValue(), this.interTickPos[1].getValue()))
/*      */       return true;  return false; }
/*      */   public final void setHPosImmediately(float newH) { setOnGround((newH == -3000.0F)); if (!isOnGround()) { this.posTargets[2] = newH; this.interTickPos[2].reallySetValue(newH); this.positionSet = true; } else if (heightValid()) { this.interTickPos[2].reallySetValue(getFinalHPos()); this.positionSet = true; }  }
/*      */   public final void setRotImmediately(float newrot) { this.posTargets[3] = newrot; this.interTickPos[3].reallySetValue(newrot); this.positionSet = true; }
/* 1529 */   public final void setHoverText(String hoverText) { this.creature.setHoverText(hoverText); } public final void setPosImmediately(float newX, float newY, float newH, boolean smooth, boolean setOnGround) { if (!setOnGround) { float terrainHeight = 0.0F; if (getLayer() < 0) { terrainHeight = world.getCaveBuffer().getInterpolatedFloor(newX, newY); } else { terrainHeight = world.getNearTerrainBuffer().getInterpolatedHeight(newX, newY); }  if (newH == -3000.0F) { setOnGround(true); } else if (newH == terrainHeight) { setOnGround(true); } else { setOnGround(false); }  } else { setOnGround(true); }  this.posTargets[0] = newX; this.posTargets[1] = newY; if (smooth) { this.interTickPos[0].setValue(newX); this.interTickPos[1].setValue(newY); if (!isOnGround() || setOnGround) { if (newH <= getSwimHeightModified()) { this.interTickPos[2].setValue(getSwimHeightModified()); } else { this.interTickPos[2].setValue(newH); }  } else if (heightValid()) { this.interTickPos[2].setValue(getFinalHPos()); }  this.posUpdateLastTick[0] = true; this.posUpdateLastTick[1] = true; this.posUpdateLastTick[2] = true; calcWalkSpeed(); } else { this.interTickPos[0].reallySetValue(newX); this.interTickPos[1].reallySetValue(newY); if (!isOnGround() || setOnGround) { this.interTickPos[2].reallySetValue(newH); } else if (heightValid()) { this.interTickPos[2].reallySetValue(getFinalHPos()); }  }  this.posTargets[2] = this.interTickPos[2].getValue(); if (isOnGround() && !this.isFloating && (this.pitchModel || this.rollModel)) { getTerrainNormal(this.interTickPos[0].getValue(0.0F), this.interTickPos[1].getValue(0.0F), this.terrainNormal); setCreaturePitchRollTarget(this.terrainNormal); }  this.positionSet = true; }
/*      */   protected final void setRenderPos(float alpha) { if (this.carrierCreature != null) { setX(this.carrierCreature.interTickPos[0].getValue(alpha) + this.interTickOffset[0].getValue(alpha)); setY(this.carrierCreature.interTickPos[1].getValue(alpha) + this.interTickOffset[1].getValue(alpha)); if (this.hitched) { setH(this.interTickPos[2].getValue(alpha)); } else { setH(this.carrierCreature.interTickPos[2].getValue(alpha) + this.interTickOffset[2].getValue(alpha)); }  } else { setX(this.interTickPos[0].getValue(alpha)); setY(this.interTickPos[1].getValue(alpha)); setH(this.interTickPos[2].getValue(alpha)); }  setRot(this.interTickPos[3].getValue(alpha)); setPitch(this.interTickPos[4].getValue(alpha)); setRoll(this.interTickPos[5].getValue(alpha)); }
/*      */   private final void setCreaturePitchRollTarget(float[] normal) { if (!shouldRotatePlayerBodyMounted()) { this.posTargets[4] = 0.0F; this.posTargets[5] = 0.0F; return; }  float startRot = this.interTickPos[3].getValue(0.0F); RenderVector calcNormal = new RenderVector(); float cosangleX = RenderVector.dotProduct(calcNormal.set(normal[0], 0.0F, normal[2]).normalize(), new RenderVector(0.0F, 0.0F, 1.0F)); float angleX = (float)Math.toDegrees(Math.acos(cosangleX)); float cosangleY = RenderVector.dotProduct(calcNormal.set(0.0F, normal[1], normal[2]).normalize(), new RenderVector(0.0F, 0.0F, 1.0F)); float angleY = (float)Math.toDegrees(Math.acos(cosangleY)); float xModelRotAmount = (float)Math.cos(Math.toRadians((startRot - 270.0F))); float yModelRotAmount = (float)Math.cos(Math.toRadians((startRot - 180.0F))); if (this.pitchModel) { float pitchTarget = -Math.signum(normal[0]) * angleX * xModelRotAmount - Math.signum(normal[1]) * angleY * yModelRotAmount; if (Math.abs(pitchTarget) < 90.0F) { this.posTargets[4] = pitchTarget; this.pitchOriginal = pitchTarget; } else { this.posTargets[4] = 0.0F; this.pitchOriginal = 0.0F; }  }  if (this.rollModel) { float rollTarget = Math.signum(normal[0]) * angleX * yModelRotAmount - Math.signum(normal[1]) * angleY * xModelRotAmount; if (Math.abs(rollTarget) < 90.0F) { this.posTargets[5] = rollTarget; this.rollOriginal = rollTarget; } else { this.posTargets[5] = 0.0F; this.pitchOriginal = rollTarget; }  }  }
/*      */   public boolean wantNewModelCopy() { return false; }
/*      */   public final void modelLoaded(ModelResourceWrapper loadedModel) { super.modelLoaded(loadedModel); this.positionSet = true; this.movementData.setWalkAnim(getModelWrapper().getAnimation("walk")); this.movementData.setRunAnim(getModelWrapper().getAnimation("run")); this.movementData.setRidingAnim(getModelWrapper().getAnimation("ride")); this.movementData.setSwimAnim(getModelWrapper().getAnimation("swim")); this.movementData.setSwimBackwardsAnim(getModelWrapper().getAnimation("swimBackwards")); this.movementData.setFootstepType(MovementSound.MovementType.WALK); if (this.movementData.getWalkAnim() == null) { this.movementData.setWalkAnim(getModelWrapper().getAnimation("wheel")); this.movementData.setFootstepType(MovementSound.MovementType.ROLL); if (this.movementData.getWalkAnim() == null) { this.movementData.setWalkAnim(getModelWrapper().getAnimation("sail")); this.movementData.setFootstepType(MovementSound.MovementType.FLOAT); }  }  setIdleAnimation(getModelWrapper().getAnimation("idle")); setIdleSwimAnimation(getModelWrapper().getAnimation("idleSwim")); this.readyAnim = getModelWrapper().getAnimation("ready"); if (this.posTargets != null) determineCreatureRotType();  if (loadedModel.isCollada()) { ColladaModelData modelData = (ColladaModelData)loadedModel.getModelData(); if (getIdleAnimationList() == null) if (modelData.getModel().getNumberOfExtraIdleAnimations() != 0) { setIdleAnimationList(new String[modelData.getModel().getNumberOfExtraIdleAnimations()]); for (int i = 0; i < (getIdleAnimationList()).length; i++) getIdleAnimationList()[i] = "idle" + i;  }   if (loadedModel.hasAnimation()) { ColladaAnimationHandler.getInstance().addToSynchQue(this); initializeAnimationEffects(modelData.getModel()); }  if (modelData.getModel() != null) { setSwimHeight(modelData.getModel().getSwimHeight()); this.maxMovementAnimationSpeed = modelData.getModel().getMaxMovementAnimationSpeed(); setOffsetScale(modelData.getModel().getOffsetScale()); }  }  this.initializeAnimationOffset = true; checkForMaxLod(loadedModel); }
/*      */   private final void determineCreatureRotType() { ModelDataBounds modelDataBounds = getModelWrapper().getBounds(); float height = Math.abs(((Volume)modelDataBounds).h1 - ((Volume)modelDataBounds).h0); float width = Math.abs(((Volume)modelDataBounds).x1 - ((Volume)modelDataBounds).x0); float length = Math.abs(((Volume)modelDataBounds).y1 - ((Volume)modelDataBounds).y0); this.pitchModel = false; this.rollModel = false; if (length > height) this.pitchModel = true;  if (width > height) this.rollModel = true;  if (height > 35.0F) { this.pitchModel = false; this.rollModel = false; }  if (!this.rollModel) this.posTargets[5] = 0.0F;  if (!this.pitchModel) this.posTargets[4] = 0.0F;  }
/*      */   private final void calcWalkSpeed() { this.vel.set(this.interTickPos[0].getDelta(), this.interTickPos[1].getDelta(), 0.0F); this.heading.set(0.0F, 1.0F, 0.0F); this.heading.rotateZ(Math.toRadians(this.interTickPos[3].getValue())); float targetSpeed = RenderVector.dotProduct(this.vel, this.heading); this.heading.set(1.0F, 0.0F, 0.0F); this.heading.rotateZ(Math.toRadians(this.interTickPos[3].getValue())); float strafeSpeed = RenderVector.dotProduct(this.vel, this.heading); float maxSpeed = targetSpeed; if (Math.abs(strafeSpeed) > Math.abs(targetSpeed)) maxSpeed = Math.abs(strafeSpeed);  this.movementData.setWalkSpeed(maxSpeed); float walkTime = getCappedWalkTime(this.movementData.getWalkSpeed()); this.movementData.getWalkTime().add(walkTime); calculateVelocity(targetSpeed); }
/*      */   private float getCappedWalkTime(float walkSpeed) { if (this.maxMovementAnimationSpeed != -1.0F)
/*      */       if (walkSpeed >= this.maxMovementAnimationSpeed)
/*      */         return this.maxMovementAnimationSpeed * 0.5F;   return walkSpeed * 0.5F; }
/* 1539 */   public final void rename(String name) { this.creature.renameNameOnly(name); }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void rename(String name, String modelName, byte materialId) {
/* 1544 */     this.creature.rename(name, modelName, materialId);
/* 1545 */     changeModel(this.creature.getModelName());
/*      */   }
/*      */ 
/*      */   
/*      */   public final void changeModelName(String modelName) {
/* 1550 */     this.creature.setModelName(modelName);
/* 1551 */     changeModel(this.creature.getModelName());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setAttitude(int newAttitude) {
/* 1562 */     this.attitude = newAttitude;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Color getOutlineColor() {
/* 1571 */     if (world.getPlayer().getSpelleffectSet().containsSpellEffectType((byte)43)) {
/*      */ 
/*      */       
/* 1574 */       Random r = new Random(System.currentTimeMillis() / 3000L + getId());
/* 1575 */       r.nextInt();
/* 1576 */       switch (this.attitude) {
/*      */         
/*      */         case 0:
/*      */         case 1:
/*      */         case 2:
/*      */         case 4:
/*      */         case 5:
/*      */         case 7:
/* 1584 */           switch (r.nextInt(4)) {
/*      */             
/*      */             case 0:
/* 1587 */               return OutlineColors.ALLY;
/*      */             case 1:
/* 1589 */               return OutlineColors.FRIEND;
/*      */             case 2:
/* 1591 */               return OutlineColors.HOSTILE;
/*      */             case 3:
/* 1593 */               return OutlineColors.NEUTRAL;
/*      */           } 
/*      */           break;
/*      */       } 
/*      */     } 
/* 1598 */     switch (this.attitude) {
/*      */       
/*      */       case 1:
/* 1601 */         return OutlineColors.ALLY;
/*      */       case 7:
/* 1603 */         return OutlineColors.FRIEND;
/*      */       case 2:
/* 1605 */         return OutlineColors.HOSTILE;
/*      */       case 5:
/* 1607 */         return OutlineColors.ALLY;
/*      */       case 4:
/* 1609 */         return OutlineColors.HOSTILE;
/*      */       case 3:
/* 1611 */         return OutlineColors.GM;
/*      */       case 6:
/* 1613 */         return OutlineColors.DEV;
/*      */     } 
/* 1615 */     return OutlineColors.NEUTRAL;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final long getId() {
/* 1627 */     return this.creature.getId();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setItem(boolean aIsItem) {
/* 1637 */     this.isItem = aIsItem;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getLayer() {
/* 1646 */     return this.creature.getLayer();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setLayer(int newLayer) {
/* 1658 */     this.layer = newLayer;
/* 1659 */     if (this.creature.getLayer() != this.layer) {
/*      */       
/* 1661 */       this.creature.setLayer(this.layer);
/* 1662 */       world.getCellRenderer().layerChanged(this);
/* 1663 */       updatePos();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setPercentHealth(float aPercentHealth) {
/* 1673 */     this.percentHealth = aPercentHealth;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getXPosValue(float interpolation) {
/* 1682 */     if (this.carrierCreature != null) {
/* 1683 */       return this.carrierCreature.interTickPos[0].getValue(interpolation) + this.interTickOffset[0].getValue(interpolation);
/*      */     }
/* 1685 */     return this.interTickPos[0].getValue(interpolation);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getYPosValue(float interpolation) {
/* 1694 */     if (this.carrierCreature != null) {
/* 1695 */       return this.carrierCreature.interTickPos[1].getValue(interpolation) + this.interTickOffset[1].getValue(interpolation);
/*      */     }
/* 1697 */     return this.interTickPos[1].getValue(interpolation);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getHPosValue(float interpolation) {
/* 1706 */     if (this.carrierCreature != null) {
/* 1707 */       return this.carrierCreature.interTickPos[2].getValue(interpolation) + this.interTickOffset[2].getValue(interpolation);
/*      */     }
/* 1709 */     return this.interTickPos[2].getValue(interpolation);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getYawValue(float interpolation) {
/* 1717 */     return this.interTickPos[3].getValue(interpolation);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float normalizeAngle(float angle) {
/* 1725 */     return MovementChecker.normalizeAngle(angle);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean targetMatches(int targetMask) {
/* 1731 */     if (this.isItem)
/* 1732 */       return ((targetMask & 0x200) != 0); 
/* 1733 */     return ((targetMask & 0x1000) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final String toString() {
/* 1744 */     return this.creature.getName().toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isFriend() {
/* 1752 */     if (this.attitude == 1 || this.attitude == 7 || this.attitude == 6 || this.attitude == 3 || this.attitude == 5 || this.attitude == 0)
/*      */     {
/*      */ 
/*      */       
/* 1756 */       return true;
/*      */     }
/* 1758 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public PlayerArmorEquipement getEquippedArmor() {
/* 1763 */     return this.equippedArmor;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public AnimationData getAnimation(String name) {
/* 1769 */     if (getModelWrapper() != null)
/* 1770 */       return getModelWrapper().getAnimation(name); 
/* 1771 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean setReadyAnimation() {
/* 1777 */     String readyAnimationName = getStanceAnimationMapping(getCurrentFightStance());
/*      */     
/* 1779 */     if (this instanceof PlayerCellRenderable)
/*      */     {
/* 1781 */       readyAnimationName = readyAnimationName + ((PlayerCellRenderable)this).getWeaponSuffix();
/*      */     }
/*      */     
/* 1784 */     FishingSystem fishing = world.getWorldRenderer().getFishing();
/* 1785 */     readyAnimationName = fishing.wantsFishingAnimation(this) ? fishing.getFishingAnimation(this) : readyAnimationName;
/* 1786 */     AnimationData currentReadyAnimation = getAnimation(readyAnimationName);
/*      */     
/* 1788 */     if (currentReadyAnimation != null && currentReadyAnimation instanceof ColladaAnimation) {
/*      */       
/* 1790 */       if (this.blendReadyStance)
/*      */       {
/* 1792 */         this.blendReadyStance = false;
/*      */       }
/*      */ 
/*      */       
/* 1796 */       if (this.hasTarget == true || fishing.wantsFishingAnimation(this)) {
/*      */         
/* 1798 */         currentReadyAnimation.addToModel();
/*      */         
/* 1800 */         if (!getRemoveWhenDeadAnimIsDone()) {
/*      */           
/* 1802 */           ColladaAnimation readyAnimation = (ColladaAnimation)currentReadyAnimation;
/*      */ 
/*      */           
/* 1805 */           if (getCurrentReadyOrIdleAnimation() != null && getCurrentReadyOrIdleAnimation() != readyAnimation)
/*      */           {
/* 1807 */             getCurrentReadyOrIdleAnimation().setBlending(readyAnimation.getName());
/*      */           }
/*      */           
/* 1810 */           setCurrentReadyOrIdleAnimation(readyAnimation);
/*      */           
/* 1812 */           if (this.soundSource == null) {
/*      */             
/* 1814 */             this.soundSource = new MovableSoundSource(getXPos(), getYPos(), getHPos());
/*      */           }
/*      */           else {
/*      */             
/* 1818 */             this.soundSource.setPosition(getXPos(), getYPos(), getHPos());
/*      */           } 
/*      */           
/* 1821 */           if (!this.haveUpdatedPlayerLenght) {
/*      */             
/* 1823 */             this.distanceFromPlayer = getFastLengthFromPlayer();
/* 1824 */             this.haveUpdatedPlayerLenght = true;
/*      */           } 
/*      */           
/* 1827 */           readyAnimation.applyLoopingWithAnimationSound(getWorld(), this.soundSource, 0.0F, this.distanceFromPlayer);
/* 1828 */           return true;
/*      */         } 
/*      */         
/* 1831 */         resetIdleAnimationSwitch();
/* 1832 */         return false;
/*      */       } 
/* 1834 */       if (getCurrentReadyOrIdleAnimation() != getIdleAnimation())
/*      */       {
/* 1836 */         resetIdleAnimationSwitch();
/*      */       }
/* 1838 */       return false;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1843 */     if (this.readyAnim != null && this.hasTarget == true && this.readyAnim instanceof ColladaAnimation) {
/*      */       
/* 1845 */       resetIdleAnimationSwitch();
/* 1846 */       if (!getRemoveWhenDeadAnimIsDone()) {
/*      */         
/* 1848 */         ColladaAnimation readyAnimation = (ColladaAnimation)this.readyAnim;
/* 1849 */         readyAnimation.applyLooping(0.0F);
/* 1850 */         return true;
/*      */       } 
/*      */       
/* 1853 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 1857 */     if (this.readyAnim != null && this.hasTarget == true) {
/*      */       
/* 1859 */       this.readyAnim.apply(world.getSecondsPlayed() - (int)world.getSecondsPlayed());
/* 1860 */       return true;
/*      */     } 
/* 1862 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setHasTarget(boolean hasTarget) {
/* 1867 */     this.hasTarget = hasTarget;
/* 1868 */     this.blendReadyStance = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasTarget() {
/* 1873 */     return this.hasTarget;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setKingdomId(byte newKingdomId) {
/* 1878 */     this.creature.setKingdom(newKingdomId);
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getKingdomId() {
/* 1883 */     return this.creature.getKingdomId();
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getBloodKingdomId() {
/* 1888 */     return this.creature.getBloodKingdom();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getRarity() {
/* 1894 */     return this.creature.getRarity();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRarity(byte newRarity) {
/* 1900 */     this.creature.setRarity(newRarity);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCurrentFightStance(int currentFightStance) {
/* 1905 */     this.currentFightStance = currentFightStance;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getCurrentFightStance() {
/* 1910 */     return this.currentFightStance;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderAttachedNulls(Queue queue) {
/* 1916 */     renderNullAttachedModels(queue, this.renderModel, null, ModelRenderMode.RENDER_NORMAL);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 1923 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPercentHealth() {
/* 1933 */     return this.percentHealth;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isItem() {
/* 1943 */     return this.isItem;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasHPosBeenUpdated() {
/* 1948 */     return this.hasHPosBeenUpdated;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getSwimHeightModified() {
/* 1954 */     float scale = getHScale();
/*      */     
/* 1956 */     return getSwimHeight() * scale;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getBridgeId() {
/* 1964 */     return this.creature.getBridgeId();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBridgeId(long bridgeId) {
/* 1974 */     if (this.creature.getBridgeId() > 0L)
/*      */     {
/* 1976 */       if (bridgeId <= 0L) {
/*      */ 
/*      */         
/* 1979 */         setStillOnBridge(true);
/* 1980 */         setIsStillOnBridgeBridgeID(this.creature.getBridgeId());
/*      */       } 
/*      */     }
/* 1983 */     this.creature.setBridgeId(bridgeId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Texture getIconTexture() {
/* 1990 */     return (Texture)ResourceTextureLoader.getNearestTexture("icon." + this.creature.getModelName().toString());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getIconId() {
/* 1996 */     return -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isStillOnBridge() {
/* 2001 */     return this.isStillOnBridge;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStillOnBridge(boolean isStillOnBridge) {
/* 2006 */     this.isStillOnBridge = isStillOnBridge;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isControlled() {
/* 2011 */     return this.isControlled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setControlled(boolean isControlled) {
/* 2016 */     this.isControlled = isControlled;
/*      */   }
/*      */ 
/*      */   
/*      */   public long getIsStillOnBridgeBridgeID() {
/* 2021 */     return this.isStillOnBridgeBridgeID;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setIsStillOnBridgeBridgeID(long isStillOnBridgeBridgeID) {
/* 2026 */     this.isStillOnBridgeBridgeID = isStillOnBridgeBridgeID;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\CreatureCellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */