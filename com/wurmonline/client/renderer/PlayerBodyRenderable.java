/*      */ package com.wurmonline.client.renderer;
/*      */ 
/*      */ import com.wurmonline.client.game.PlayerObj;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.cell.ArmorMeshData;
/*      */ import com.wurmonline.client.renderer.cell.ArmorXmlParser;
/*      */ import com.wurmonline.client.renderer.cell.AttachedCellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.MountOffsets;
/*      */ import com.wurmonline.client.renderer.cell.MovementData;
/*      */ import com.wurmonline.client.renderer.cell.PlayerArmorBuilder;
/*      */ import com.wurmonline.client.renderer.cell.PlayerArmorBuilderComponent;
/*      */ import com.wurmonline.client.renderer.cell.PlayerArmorEquipement;
/*      */ import com.wurmonline.client.renderer.cell.PlayerFace;
/*      */ import com.wurmonline.client.renderer.cell.PlayerTexture;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix3f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.sound.MovementSound;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.math.Vector;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class PlayerBodyRenderable
/*      */   extends CellRenderable
/*      */   implements ModelLoadListener
/*      */ {
/*      */   public static final int NULL_ATTACHMENT = 0;
/*      */   public static final int NOT_ATTACHED = 1;
/*      */   public static final int ATTACHED = 2;
/*      */   private AnimationData readyAnim;
/*      */   private int layer;
/*      */   public static final float PLAYER_HEIGHT = 1.65F;
/*   78 */   private AttachedCellRenderable[] equipment = new AttachedCellRenderable[28];
/*      */   
/*      */   private AttachedCellRenderable equippedTool;
/*      */   
/*      */   private String modelName;
/*      */   
/*      */   private ModelResourceWrapper playerModel;
/*      */   
/*      */   private final PlayerObj player;
/*      */   
/*   88 */   private final PlayerTexture playersTexture = new PlayerTexture();
/*      */   
/*   90 */   private int rarity = 0;
/*      */   
/*      */   private static final class PaperDoll implements ModelLoadListener {
/*   93 */     private ModelResourceWrapper paperDollModel = ModelResourceLoader.getBrokenModel();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean wantNewModelCopy() {
/*  102 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void modelLoaded(ModelResourceWrapper model) {
/*  108 */       this.paperDollModel = model;
/*      */     }
/*      */ 
/*      */     
/*      */     public void setModel(String modelName) {
/*  113 */       this.paperDollModel.removeLoadListener(this);
/*  114 */       this.paperDollModel = ModelResourceLoader.getModel(modelName);
/*  115 */       this.paperDollModel.addLoadListener(this);
/*      */     }
/*      */ 
/*      */     
/*      */     public ModelResourceWrapper getModel() {
/*  120 */       return this.paperDollModel;
/*      */     }
/*      */   }
/*      */   
/*  124 */   private final PaperDoll paperDoll = new PaperDoll();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  129 */   private Map<String, String> armorDrawing = new HashMap<>();
/*      */ 
/*      */ 
/*      */   
/*  133 */   private final Map<String, PlayerArmorBuilderComponent> armorTextureList = new LinkedHashMap<>();
/*  134 */   private String baseTexture = null;
/*  135 */   private String baseClothTexture = null;
/*  136 */   private PlayerArmorEquipement equippedArmor = new PlayerArmorEquipement();
/*      */ 
/*      */ 
/*      */   
/*      */   private MovementData movementData;
/*      */ 
/*      */   
/*  143 */   private Vector3f axis = new Vector3f();
/*      */   
/*  145 */   private byte kingdomId = -1;
/*  146 */   private byte bloodKingdom = 0;
/*      */   
/*      */   private boolean isMale = true;
/*      */   
/*      */   private boolean addArmorDrawingToModel = true;
/*      */   private boolean hasSkirt = false;
/*      */   private AttachedCellRenderable hairModel;
/*      */   private boolean miscSlotIsBelt = false;
/*      */   private boolean showhairAndHemlet = false;
/*      */   private boolean removeHead = false;
/*      */   private boolean showMask = true;
/*      */   private boolean isPaperDollOnlyFace = false;
/*  158 */   private PlayerFace playerFace = null;
/*      */   
/*      */   private MountOffsets mountOffset;
/*  161 */   private float acceleration = 0.01F; private boolean textureDirty; private final RenderState renderState; private final Transform nullTransform; private final Matrix nullMatrix; private final Matrix tempMatrix; private final Matrix finalMatrix; private String animSuffix; private int blendTimer; private boolean blendToStop; private boolean blendToStart; private boolean oldIsSwimming; private AnimationData lastMoveAnim; private final Quaternion rotationQuaternion; private Matrix4f transform; private final Matrix3f rotationMatrix; private final Vector3f axisOffset; public boolean wantNewModelCopy() { return false; }
/*      */   public void modelLoaded(ModelResourceWrapper loadedModel) { if (GLHelper.useDeferredShading()) { this.renderState.blendmode = Primitive.BlendMode.OPAQUE; } else { this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND; }
/*      */      world.removeOwnBody(); this.playerModel = loadedModel; this.animSuffix = ""; if (loadedModel.isCollada()) { this.animSuffix = ".p1"; if (WurmMain.USES_TEST_SERVER && WurmMain.IS_TEST_CLIENT)
/*      */         if (Options.thirdPersonCamera.value())
/*      */           this.animSuffix = "";   }
/*      */      this.movementData.setWalkAnim(this.playerModel.getAnimation("walk" + this.animSuffix)); this.movementData.setRunAnim(this.playerModel.getAnimation("run" + this.animSuffix)); this.movementData.setRidingAnim(this.playerModel.getAnimation("ride" + this.animSuffix)); this.movementData.setSwimAnim(this.playerModel.getAnimation("swim" + this.animSuffix)); this.movementData.setSwimBackwardsAnim(getModelWrapper().getAnimation("swimBackwards" + this.animSuffix)); this.movementData.setSwimRightAnim(getModelWrapper().getAnimation("swimRight" + this.animSuffix)); this.movementData.setSwimLeftAnim(getModelWrapper().getAnimation("swimLeft" + this.animSuffix)); setIdleAnimation(this.playerModel.getAnimation("idle" + this.animSuffix)); setIdleSwimAnimation(getModelWrapper().getAnimation("idleSwim" + this.animSuffix)); if (loadedModel.isCollada()) { this.readyAnim = this.playerModel.getAnimation("ready" + this.animSuffix); if (loadedModel.hasAnimation())
/*      */         ColladaAnimationHandler.getInstance().addToSynchQue(this);  if (this.mountOffset == null)
/*      */         this.mountOffset = new MountOffsets();  Vector playermount = loadedModel.getModelData().getNullOffset("NullMount", new Vector()); (this.mountOffset.getCreatureMountJointPosition()).vector[0] = playermount.vector[0]; (this.mountOffset.getCreatureMountJointPosition()).vector[1] = playermount.vector[1]; (this.mountOffset.getCreatureMountJointPosition()).vector[2] = playermount.vector[2]; ColladaModelData colladaModelData = (ColladaModelData)loadedModel.getModelData(); if (colladaModelData.getModel() != null) { setSwimHeight(colladaModelData.getModel().getSwimHeight()); initializeAnimationEffects(colladaModelData.getModel()); if (getIdleAnimationList() == null)
/*      */           if (colladaModelData.getModel().getNumberOfExtraIdleAnimations() != 0) { setIdleAnimationList(new String[colladaModelData.getModel().getNumberOfExtraIdleAnimations()]); for (int i = 0; i < (getIdleAnimationList()).length; i++)
/*      */               getIdleAnimationList()[i] = "idle" + i + ".p1";  }
/*      */             }
/*      */        }
/*      */      this.initializeAnimationOffset = true; world.addOwnBody(); }
/*      */   public void clear() { getEquippedArmor().setIsChanged(true); this.addArmorDrawingToModel = true; }
/*      */   public void prepareRender() { if (!this.playerModel.isLoaded())
/*      */       return;  }
/*      */   protected boolean wantsGameTicks() { return true; }
/*      */   public void animTick() { applyAnim(); }
/*      */   public void gameTick() { super.gameTick(); if (!this.playerModel.isLoaded())
/*      */       return;  if (!this.playerModel.getModelData().getCantBeBaked()) { if (this.textureDirty) { buildPlayerTextureAndMeshLists(); buildPlayerTexture(); this.textureDirty = false; }
/*      */        if (this.playersTexture.getUpdateMesh())
/*      */         updatePlayerModelMesh();  }
/*      */      this.playersTexture.tick(); }
/*      */   public final void setRarity(byte newRarity) { this.rarity = newRarity; }
/*      */   protected int getRarity() { return this.rarity; }
/*      */   public void renderEquipment(Queue queue, Matrix modelMatrix, Color color, ModelRenderMode mode) { if (!this.playerModel.isLoaded())
/*      */       return;  if (this.player.getCarrierCreature() != null)
/*      */       if (this.mountOffset.getTryReattachModel()) { if (this.player.isCarrierController()) { getMountOffset().setHeightOffsetFromServer(this.player.getHOffset()); getMountOffset().setUseOnlyHeight(true); }
/*      */          if (this.mountOffset.tryReAttachModelToMount(world, this, this.player.getCarrierCreature()))
/*      */           this.mountOffset.calculateMountOffsetCreatureBody(this.player.getCarrierCreature());  }
/*      */         AttachedCellRenderable leftHandModel = this.equipment[0]; AttachedCellRenderable rightHandModel = this.equipment[1]; AttachedCellRenderable shieldModel = this.equipment[11]; AttachedCellRenderable quiverModel = this.equipment[23]; AttachedCellRenderable leftRingModel = this.equipment[17]; AttachedCellRenderable rightRingModel = this.equipment[16]; AttachedCellRenderable faceMaskModel = this.equipment[25]; AttachedCellRenderable rightShoulderModel = this.equipment[19]; AttachedCellRenderable leftShoulderModel = this.equipment[18]; byte rarity = 0; if (this.equippedTool != null) { shieldModel = null; leftHandModel = null; rightHandModel = this.equippedTool; }
/*      */      this.playerModel.render(queue, modelMatrix, color, null, null, null, this.renderState, mode, rarity, 0.0F, this.currentLod); if (this.playerModel.getModelData().getCantBeBaked())
/*      */       return;  if (getModelWrapper().isCollada()) { renderNullAttachedModels(queue, modelMatrix, color, mode); AttachedCellRenderable helmetModel = this.equipment[2]; if (helmetModel != null) { renderNullEquipment(queue, modelMatrix, this.playerModel, helmetModel, "NullHelmet", mode, this.renderState, color); if (this.showhairAndHemlet)
/*      */           renderHair(queue, modelMatrix, this.playerModel, mode, this.renderState, color);  }
/*      */       else { renderHair(queue, modelMatrix, this.playerModel, mode, this.renderState, color); }
/*      */        if (this.showMask)
/*      */         if (faceMaskModel != null)
/*      */           renderNullEquipment(queue, modelMatrix, this.playerModel, faceMaskModel, "NullHelmet", mode, this.renderState, color);   if (quiverModel != null)
/*      */         renderNullEquipment(queue, modelMatrix, this.playerModel, quiverModel, "NullLegQuiver", mode, this.renderState, color);  if (leftRingModel != null)
/*      */         renderNullEquipment(queue, modelMatrix, this.playerModel, leftRingModel, "LeftHandMiddle1", mode, this.renderState, color);  if (rightRingModel != null)
/*      */         renderNullEquipment(queue, modelMatrix, this.playerModel, rightRingModel, "RightHandMiddle1", mode, this.renderState, color);  if (leftShoulderModel != null)
/*      */         renderNullEquipment(queue, modelMatrix, this.playerModel, leftShoulderModel, "LeftShoulder", mode, this.renderState, color);  if (rightShoulderModel != null)
/*      */         renderNullEquipment(queue, modelMatrix, this.playerModel, rightShoulderModel, "RightShoulder", mode, this.renderState, color);  if (isShowEquipmentInHands() && (!isSwimming() || (isSwimming() && isAnimatingAction()))) { if (shieldModel != null)
/*      */           renderNullEquipment(queue, modelMatrix, this.playerModel, shieldModel, "NullShield", mode, this.renderState, color);  if (leftHandModel != null)
/*      */           renderNullEquipment(queue, modelMatrix, this.playerModel, leftHandModel, "NullLeftHand", mode, this.renderState, color);  if (rightHandModel != null)
/*      */           renderNullEquipment(queue, modelMatrix, this.playerModel, rightHandModel, "NullRightHand", mode, this.renderState, color);  }
/*      */        }
/*      */      }
/*      */   private void renderHair(Queue queue, Matrix modelMatrix, ModelResourceWrapper model, ModelRenderMode mode, RenderState state, Color color) { if (this.hairModel == null || this.playerFace.getChangeHair()) { String sex = isMale() ? "" : ".female"; this.hairModel = new AttachedCellRenderable(this.playerFace.getHairTypeModelName() + sex, model, 0, this.isMale, null, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F); this.playerFace.setChangeHair(false); }
/*      */      if (this.hairModel != null)
/*      */       renderNullEquipment(queue, modelMatrix, model, this.hairModel, "NullHelmet", mode, state, (color != null) ? color : this.playerFace.getHairColor());  }
/*  212 */   public PlayerBodyRenderable(PlayerObj _player) { this.animSuffix = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  737 */     this.blendTimer = 0;
/*  738 */     this.blendToStop = false;
/*  739 */     this.blendToStart = false;
/*  740 */     this.oldIsSwimming = false;
/*  741 */     this.lastMoveAnim = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1308 */     this.rotationQuaternion = new Quaternion();
/* 1309 */     this.transform = new Matrix4f();
/* 1310 */     this.rotationMatrix = new Matrix3f();
/* 1311 */     this.axisOffset = new Vector3f(); this.player = _player; this.playerFace = new PlayerFace(); this.movementData = new MovementData(null, 0.0F, MovementSound.MovementType.WALK); if (this.mountOffset == null) this.mountOffset = new MountOffsets();  this.hasLod = false; this.currentLod = TriangleMesh.LODLevel.NONE; this.maxLod = TriangleMesh.LODLevel.NONE; this.renderState = new RenderState(); this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL; this.renderState.depthwrite = true; this.renderState.alphatest = Primitive.TestFunc.GREATER; this.renderState.alphaval = 0.5F; this.nullTransform = new Transform(); this.nullMatrix = new Matrix(); this.tempMatrix = new Matrix(); this.finalMatrix = new Matrix(); this.playersTexture.setCompression(false); }
/*      */   public float getXPosValue(float interpolation) { return world.getPlayerPosX(); }
/*      */   public float getYPosValue(float interpolation) { return world.getPlayerPosY(); }
/*      */   public float getHPosValue(float interpolation) { return world.getPlayerPosH(); }
/*      */   public float getRot() { return 180.0F - world.getPlayerRotX(); }
/*      */   public boolean isVisible(Frustum frustum) { return false; }
/*      */   public void setEquippedTool(String aEquippedTool, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) { if (aEquippedTool == null) { this.equippedTool = null; } else { this.equippedTool = new AttachedCellRenderable(aEquippedTool, this.playerModel, rarity, this.isMale, aEquippedTool, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue); }  }
/*      */   public final void setEquipment(int aSlot, String aItem, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) { setEquipment(aSlot, aItem, (byte)0, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue); }
/*      */   public final void setEquipment(int aSlot, String aItem, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) { if (aSlot < 0 || aSlot >= this.equipment.length) { if (Options.logExtraErrors.value()) System.out.println("Unsupported p-slot: " + aSlot);  } else { checkSetTextureDirty(aSlot, aItem); String resultModelName = aItem + ".equipped"; resultModelName = resultModelName + (this.isMale ? ".male" : ".female"); if (aItem != null) { this.equipment[aSlot] = new AttachedCellRenderable(resultModelName, this.playerModel, rarity, this.isMale, aItem, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue); } else { this.equipment[aSlot] = null; }  if (aSlot == 2) { if (this.equipment[aSlot] != null) { this.showhairAndHemlet = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, aItem, this.kingdomId, this.isMale); this.removeHead = PlayerArmorBuilder.getArmorMeshDataBoolean2(world, aItem, this.kingdomId, this.isMale); this.showMask = PlayerArmorBuilder.getArmorMeshDataBoolean3(world, aItem, this.kingdomId, this.isMale); } else { this.showhairAndHemlet = false; this.removeHead = false; this.showMask = true; }  } else if (aSlot == 13) { if (this.equipment[aSlot] != null) { this.miscSlotIsBelt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, aItem, this.kingdomId, this.isMale); } else { this.miscSlotIsBelt = false; }  }  }  }
/*      */   public final AttachedCellRenderable getEquipment(int slot) { return this.equipment[slot]; }
/*      */   public final AttachedCellRenderable getEquippedTool() { return this.equippedTool; }
/*      */   private void checkSetTextureDirty(int aSlot, String aItem) { if (aItem == null) { if (this.equipment[aSlot] != null) { ArmorMeshData data = PlayerArmorBuilder.getArmorMeshData(world, this.equipment[aSlot].getItemName(), getKingdomId(), this.isMale); if (data != null) this.textureDirty = true;  }  } else { ArmorMeshData data = PlayerArmorBuilder.getArmorMeshData(world, aItem, getKingdomId(), this.isMale); if (data != null) if ((data.getMeshPlaces()).length != 0 || (data.getTexturePlaces()).length != 0) this.textureDirty = true;   }  if (aSlot == 2) this.textureDirty = true;  }
/*      */   public void setFace(PlayerFace playerFace) { this.playerFace = playerFace; this.textureDirty = true; }
/* 1324 */   public int getLayer() { return this.layer; } public void setLayer(int aLayer) { this.layer = aLayer; } public final boolean isAnimationsActive() { return (Options.selfAnimationplayback.value() <= 0); } public boolean isSwimming() { if (getHPos() <= getSwimHeightModified()) if (Math.abs(this.movementData.getWalkSpeed()) > 0.002D) return true;   return false; } public boolean wasSwimming() { return this.oldIsSwimming; } private void renderNullEquipment(Queue queue, Matrix modelMatrix, ModelResourceWrapper modelResourceWrapper, AttachedCellRenderable renderable, String nullName, ModelRenderMode mode, RenderState state, Color color) { synchronized (renderable)
/*      */     
/* 1326 */     { renderable.setNullName(nullName);
/* 1327 */       renderable.setParentMatrix(modelMatrix);
/* 1328 */       renderable.setParentModel(modelResourceWrapper);
/* 1329 */       renderable.prepareRender();
/* 1330 */       renderable.render(queue, mode, state, color); }  }
/*      */   public float getSwimHeightModified() { return getSwimHeight() + world.getWorldRenderer().getWaterRenderer().getWaterLevel(getXPos(), getYPos()); }
/*      */   public boolean applyMoveAnimation() { if (this.player.getCarrierCreature() == null && Math.abs(this.movementData.getWalkSpeed()) > 0.002D && this.movementData.getFootstepType() == MovementSound.MovementType.WALK) { if (!this.player.isFlying() && !this.player.isCarrierController() && this.player.getCarrierCreature() == null && this.movementData.getWalkAnim() != null) { boolean isSwimming = false; if (getHPos() <= getSwimHeightModified()) isSwimming = true;  float t = this.movementData.getWalkTime().getValue(world.getTickFraction()); t -= (int)t; if (t < 0.0F) t = 1.0F + t;  if (t < 0.49F && this.movementData.getNumsteps() == 2) this.movementData.setNumsteps(0);  float timeToUse = t; AnimationData anim = this.movementData.getWalkAnim(); AnimationData blendAnim = this.movementData.getWalkAnim(); if (this.lastMoveAnim != null) if (this.lastMoveAnim instanceof ColladaAnimation) blendAnim = this.lastMoveAnim;   if (anim instanceof ColladaAnimation) { float currentWalkSpeed = Math.abs(this.movementData.getWalkSpeed()); if (isSwimming) { anim = this.movementData.getCurrentSwimAnim(this.player.getIsStrafing(), this.player.getIsStrafingRight()); if (anim == null) anim = getGroundMovementAnim(currentWalkSpeed);  } else { anim = getGroundMovementAnim(currentWalkSpeed); }  if (anim != null) if (blendAnim != anim) { if (blendAnim instanceof ColladaAnimation && anim instanceof ColladaAnimation) { blendMovementAnims((ColladaAnimation)blendAnim, (ColladaAnimation)anim, timeToUse); } else { anim.apply(timeToUse); this.lastMoveAnim = anim; this.blendTimer = 0; }  } else { anim.apply(timeToUse); this.lastMoveAnim = anim; this.blendTimer = 0; }   } else { anim.apply(timeToUse); }  this.oldIsSwimming = isSwimming; this.blendToStop = true; setIsWalking(true); resetIdleAnimationSwitch(); if (this.movementData.getNumsteps() == 0 || (this.movementData.getNumsteps() == 1 && t > 0.49F)) { this.movementData.increaseNumSteps(); this.movementData.increaseStepcounter(); world.getSoundEngine().playCreatureMoved(1.65F, this.modelName, this.player.getX(1.0F), this.player.getY(1.0F), this.player.getPos().getH(), (this.player == world.getPlayer()), Math.abs(this.movementData.getWalkSpeed()), this.player.getLayer(), this.movementData.getStepCounter(), MovementSound.MovementType.WALK, this.player.getBridgeMaterial(), isSwimming ? MovementSound.MovementSwim.SWIM : MovementSound.MovementSwim.NOSWIM); if (this.movementData.getStepCounter() == 6) this.movementData.resetStepcounter();  }  if (!blendBetweenIdleToWalk(anim, isSwimming)) return false;  if (this.movementData.getWalkAnim() instanceof ColladaAnimation) if (this.player.hasTarget()) return false;   return true; }  } else if (this.movementData.getWalkAnim() instanceof ColladaAnimation && this.blendToStop && this.movementData.getFootstepType() != MovementSound.MovementType.ROLL) { ColladaAnimation anim = null; if (this.lastMoveAnim instanceof ColladaAnimation) anim = (ColladaAnimation)this.lastMoveAnim;  ColladaAnimation readyOrIdle = getCurrentReadyOrIdleAnimation(); if (readyOrIdle == getIdleAnimation() || readyOrIdle == getIdleSwimAnimation()) if (getIdleAnimation() != null && getIdleAnimation() instanceof ColladaAnimation) { readyOrIdle = (ColladaAnimation)getIdleAnimation(); setCurrentReadyOrIdleAnimation(readyOrIdle); }   if (getHPos() <= getSwimHeightModified()) if (readyOrIdle == getIdleAnimation() || readyOrIdle == getIdleSwimAnimation()) if (getIdleSwimAnimation() != null && getIdleSwimAnimation() instanceof ColladaAnimation) { readyOrIdle = (ColladaAnimation)getIdleSwimAnimation(); setCurrentReadyOrIdleAnimation(readyOrIdle); }    if (anim != null && readyOrIdle != null) { anim.setBlending(readyOrIdle.getName()); this.lastMoveAnim = (AnimationData)anim; this.blendToStop = false; resetIdleAnimationSwitch(); return false; }  } else if (this.player.getCarrierCreature() != null) { if (this.mountOffset != null) { if (Math.abs(this.movementData.getWalkSpeed()) > 0.002D && (world.getSoundEngine()).secondsSinceLastMove == 1) { this.movementData.resetStepcounter(); world.getSoundEngine().playCreatureMoved(1.65F, this.modelName, this.player.getX(1.0F), this.player.getY(1.0F), this.player.getPos().getH(), (this.player == world.getPlayer()), 0.0F, 0, 0, MovementSound.MovementType.FLOAT, null, MovementSound.MovementSwim.HEIGHT); }  if (!this.mountOffset.hasCarrierCreatureMountJoint()) return false;  if (this.mountOffset.isStanding()) return false;  }  String rideAnimName = "ride." + this.player.getCarrierCreature().getCreatureData().getModelName().toString(); AnimationData anim = getAnimation(rideAnimName); if (anim != null && anim instanceof ColladaAnimation) { anim.addToModel(); ((ColladaAnimation)anim).applyLooping(0.0F); setIsWalking(true); if (hasTarget()) return false;  return true; }  } else { this.movementData.getWalkTime().setValue(0.0F); }  this.blendToStart = true; setIsWalking(false); if (Math.abs(this.movementData.getWalkSpeed()) > 0.002D && (world.getSoundEngine()).secondsSinceLastMove == 1) { world.getSoundEngine().playCreatureMoved(1.65F, this.modelName, this.player.getX(1.0F), this.player.getY(1.0F), this.player.getH(1.0F), (this.player == world.getPlayer()), 0.0F, this.player.getLayer(), this.movementData.getStepCounter(), MovementSound.MovementType.WALK, null, isSwimming() ? MovementSound.MovementSwim.SWIM : MovementSound.MovementSwim.NOSWIM); (world.getSoundEngine()).secondsSinceLastMove = 0; }  return false; }
/*      */   private AnimationData getGroundMovementAnim(float currentWalkSpeed) { if (currentWalkSpeed < 0.1F) return this.movementData.getWalkAnim();  if (this.movementData.getRunAnim() != null && currentWalkSpeed > 0.16F) return this.movementData.getRunAnim();  if (this.oldIsSwimming) return this.movementData.getWalkAnim();  if (this.lastMoveAnim == null) return this.movementData.getWalkAnim();  return this.lastMoveAnim; }
/*      */   private void blendMovementAnims(ColladaAnimation fromAnim, ColladaAnimation toAnim, float timeToUse) { if (this.blendTimer <= 10 || !fromAnim.isBlendBetweenDone()) { toAnim.apply(timeToUse); fromAnim.apply(timeToUse); if (!fromAnim.getBlendBetween() && this.blendTimer == 0) { fromAnim.setBlending(toAnim.getName()); toAnim.setBlendBetweenDone(true); }  this.blendTimer++; this.lastMoveAnim = (AnimationData)toAnim; } else { this.blendTimer = 0; fromAnim.apply(timeToUse); this.lastMoveAnim = (AnimationData)toAnim; }  }
/*      */   private boolean blendBetweenIdleToWalk(AnimationData animationData, boolean isSwimming) { if (animationData instanceof ColladaAnimation && getIdleAnimation() instanceof ColladaAnimation)
/* 1336 */       if (getCurrentAnimation() != null) { ColladaAnimation current = (ColladaAnimation)getCurrentAnimation(); if (current != null) { if (this.blendToStart) { AnimationData swimAnimData = this.movementData.getCurrentSwimAnim(this.player.getIsStrafing(), this.player.getIsStrafingRight()); if (isSwimming && swimAnimData != null) { current.setBlending(swimAnimData.getName()); } else { current.setBlending(animationData.getName()); }  this.blendToStart = false; }  if (current.getBlendBetween()) { setIsWalking(false); return false; }  }  } else if (getCurrentReadyOrIdleAnimation() != null) { if (this.blendToStart) { AnimationData swimAnimData = this.movementData.getCurrentSwimAnim(this.player.getIsStrafing(), this.player.getIsStrafingRight()); if (isSwimming && swimAnimData != null) { getCurrentReadyOrIdleAnimation().setBlending(swimAnimData.getName()); } else { getCurrentReadyOrIdleAnimation().setBlending(animationData.getName()); }  this.blendToStart = false; }  if (getCurrentReadyOrIdleAnimation().getBlendBetween()) { setIsWalking(false); return false; }  }   return true; } public void setKindgomId(byte kingdomId) { this.kingdomId = kingdomId;
/* 1337 */     this.textureDirty = true; } public void setSpeed(float speed, boolean backwards, boolean strafeLeft, boolean strafeRight) { if (backwards) { this.movementData.setWalkSpeed(-speed); this.movementData.getWalkTime().add(-speed * 0.5F); calculateVelocity(-speed); } else { this.movementData.setWalkSpeed(speed); this.movementData.getWalkTime().add(speed * 0.5F); calculateVelocity(speed); }  this.movementData.setLastStrafeLeft(strafeLeft); this.movementData.setLastStrafeRight(strafeRight); } private void calculateVelocity(float targetSpeed) { float velocity = this.movementData.getVelocity(); if (velocity < Math.abs(targetSpeed)) { if (velocity + this.acceleration >= Math.abs(targetSpeed)) { velocity = targetSpeed; } else { velocity += this.acceleration; }  } else if (velocity > Math.abs(targetSpeed)) { if (velocity - this.acceleration <= Math.abs(targetSpeed)) { velocity = targetSpeed; } else { velocity -= this.acceleration; }  }  if (velocity < 0.0F) velocity = 0.0F;  this.movementData.setVelocvity(velocity); } public String getHoverName() { return "Selecting your own body, now that's a trick."; } public void setBodyModel(String aBodyModel) { this.modelName = aBodyModel; if (this.playerModel != null) { this.playerModel.removeLoadListener(null); if (this.playerModel.isLoaded()) if (this.playerModel.getModelData().hasAnimation()) ColladaAnimationHandler.getInstance().addToRemoveSynchQue(this);   }  this.playerModel = ModelResourceLoader.getModel(this.modelName); this.playerModel.addLoadListener(this); this.paperDoll.setModel(this.modelName); if (this.modelName.contains("female")) { this.isMale = false; } else { this.isMale = true; }  this.textureDirty = true; getEquippedArmor().setIsChanged(true); this.addArmorDrawingToModel = true; } public boolean targetMatches(int targetMask) { return false; } public PlayerArmorEquipement getEquippedArmor() { return this.equippedArmor; } public AnimationData getAnimation(String animationName) { if (getModelWrapper() != null) return getModelWrapper().getAnimation(animationName);  return null; }
/*      */   public ModelResourceWrapper getModelWrapper() { return this.playerModel; }
/*      */   public ModelResourceWrapper getPaperDollModel() { return this.paperDoll.getModel(); }
/*      */   public MountOffsets getMountOffset() { return this.mountOffset; }
/*      */   public boolean setReadyAnimation() { String readyStanceName = getStanceAnimationMapping(this.player.getCurrentFightStance()) + ".p1" + getWeaponSuffix(); FishingSystem fishing = world.getWorldRenderer().getFishing(); readyStanceName = fishing.wantsFishingAnimation(this) ? (fishing.getFishingAnimation(this) + ".p1") : readyStanceName; AnimationData currentReadyAnimation = getAnimation(readyStanceName); if (currentReadyAnimation != null && currentReadyAnimation instanceof ColladaAnimation) { if (this.player.hasTarget() == true || fishing.wantsFishingAnimation(this)) { currentReadyAnimation.addToModel(); if (!getRemoveWhenDeadAnimIsDone()) { ColladaAnimation readyAnimation = (ColladaAnimation)currentReadyAnimation; if (getCurrentReadyOrIdleAnimation() != null && getCurrentReadyOrIdleAnimation() != readyAnimation) getCurrentReadyOrIdleAnimation().setBlending(readyAnimation.getName());  setCurrentReadyOrIdleAnimation(readyAnimation); readyAnimation.applyLooping(0.0F); return true; }  resetIdleAnimationSwitch(); return false; }  return false; }  if (this.readyAnim != null && this.player.hasTarget() == true && this.readyAnim instanceof ColladaAnimation) { if (!getRemoveWhenDeadAnimIsDone()) { ColladaAnimation readyAnimation = (ColladaAnimation)this.readyAnim; readyAnimation.applyLooping(0.0F); return true; }  resetIdleAnimationSwitch(); return false; }  if (this.readyAnim != null && this.player.hasTarget() == true) { this.readyAnim.apply(world.getSecondsPlayed() - (int)world.getSecondsPlayed()); return true; }  return false; }
/* 1342 */   public void setBloodKindgomId(byte bloodKingdom) { this.bloodKingdom = bloodKingdom; }
/*      */ 
/*      */ 
/*      */   
/*      */   public byte getBloodKingdomId() {
/* 1347 */     return this.bloodKingdom;
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getKingdomId() {
/* 1352 */     return this.kingdomId;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void changeArmorMeshes() {
/* 1361 */     resetArmorDrawing();
/*      */     
/* 1363 */     this.hasSkirt = false;
/*      */ 
/*      */     
/* 1366 */     String armorName = getEquippedArmor().getEquipementModelName(14);
/* 1367 */     if (armorName != null)
/*      */     {
/* 1369 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1372 */     armorName = getEquippedArmor().getEquipementModelName(4);
/* 1373 */     if (armorName != null) {
/*      */       
/* 1375 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, this.kingdomId, this.isMale, this.armorDrawing);
/*      */       
/* 1377 */       if (!this.hasSkirt)
/*      */       {
/* 1379 */         this.hasSkirt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, armorName, this.kingdomId, this.isMale);
/*      */       }
/*      */     } 
/*      */     
/* 1383 */     armorName = getEquippedArmor().getEquipementModelName(9);
/* 1384 */     if (armorName != null)
/*      */     {
/* 1386 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1389 */     armorName = getEquippedArmor().getEquipementModelName(10);
/* 1390 */     if (armorName != null)
/*      */     {
/* 1392 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1395 */     armorName = getEquippedArmor().getEquipementModelName(3);
/* 1396 */     if (armorName != null) {
/*      */ 
/*      */       
/* 1399 */       this.armorDrawing.remove("tasset");
/*      */       
/* 1401 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, this.kingdomId, this.isMale, this.armorDrawing);
/*      */       
/* 1403 */       if (!this.hasSkirt)
/*      */       {
/* 1405 */         this.hasSkirt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, armorName, this.kingdomId, this.isMale);
/*      */       }
/*      */     } 
/*      */     
/* 1409 */     armorName = getEquippedArmor().getEquipementModelName(5);
/* 1410 */     if (armorName != null)
/*      */     {
/* 1412 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1415 */     armorName = getEquippedArmor().getEquipementModelName(6);
/* 1416 */     if (armorName != null)
/*      */     {
/* 1418 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1421 */     armorName = getEquippedArmor().getEquipementModelName(7);
/* 1422 */     if (armorName != null)
/*      */     {
/* 1424 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1427 */     armorName = getEquippedArmor().getEquipementModelName(8);
/* 1428 */     if (armorName != null)
/*      */     {
/* 1430 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1433 */     armorName = getEquippedArmor().getEquipementModelName(15);
/* 1434 */     if (armorName != null)
/*      */     {
/* 1436 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1439 */     armorName = getEquippedArmor().getEquipementModelName(2);
/* 1440 */     if (armorName != null)
/*      */     {
/* 1442 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, this.kingdomId, this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/* 1445 */     if (this.miscSlotIsBelt) {
/*      */       
/* 1447 */       armorName = getEquippedArmor().getEquipementModelName(13);
/* 1448 */       if (armorName != null)
/*      */       {
/* 1450 */         PlayerArmorBuilder.setArmorMeshes(world, armorName, this.kingdomId, this.isMale, this.armorDrawing);
/*      */       }
/*      */     } 
/*      */     
/* 1454 */     if (this.hasSkirt) {
/*      */ 
/*      */       
/* 1457 */       this.armorDrawing.remove("LLL");
/* 1458 */       this.armorDrawing.remove("LLR");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void resetArmorDrawing() {
/* 1464 */     this.armorDrawing.clear();
/* 1465 */     this.armorDrawing.put("legs", "legs00");
/* 1466 */     this.armorDrawing.put("LLL", "LL00L");
/* 1467 */     this.armorDrawing.put("LLR", "LL00R");
/* 1468 */     this.armorDrawing.put("torso", "torso00");
/* 1469 */     this.armorDrawing.put("UAL", "UA00L");
/* 1470 */     this.armorDrawing.put("UAR", "UA00R");
/* 1471 */     this.armorDrawing.put("LAL", "LA00L");
/* 1472 */     this.armorDrawing.put("LAR", "LA00R");
/* 1473 */     this.armorDrawing.put("handL", "hand00L");
/* 1474 */     this.armorDrawing.put("handR", "hand00R");
/* 1475 */     this.armorDrawing.put("footL", "foot00L");
/* 1476 */     this.armorDrawing.put("footR", "foot00R");
/* 1477 */     this.armorDrawing.put("tasset", "tasset00");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updatePlayerModelMesh() {
/* 1485 */     if (getModelWrapper().isLoaded() && this.playersTexture.getUpdateMesh()) {
/*      */       
/* 1487 */       this.playersTexture.setUpdateMesh(false);
/*      */       
/* 1489 */       if (this.playerModel.isCollada())
/*      */       {
/* 1491 */         buildPlayerMesh();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void buildPlayerMesh() {
/* 1501 */     ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData();
/*      */     
/* 1503 */     if (this.addArmorDrawingToModel) {
/*      */       
/* 1505 */       modelData.setSpecificMeshesToDraw(this.armorDrawing);
/* 1506 */       this.addArmorDrawingToModel = false;
/*      */     } 
/*      */     
/* 1509 */     modelData.destroyBakedMeshes();
/*      */     
/* 1511 */     Texture bodyTexture = this.playersTexture.getBodyTexture();
/* 1512 */     if (bodyTexture == null) {
/*      */       
/* 1514 */       String defaultTexture = this.isMale ? "player.texture.default.male" : "player.texture.default.female";
/* 1515 */       ResourceTexture resourceTexture = ResourceTextureLoader.getTexture(defaultTexture);
/*      */     } 
/* 1517 */     TriangleMesh bakedMesh = modelData.bakeDefaultMesh(null);
/* 1518 */     modelData.addBakedMeshToList(bakedMesh, this.playersTexture.getBodyTexture());
/*      */     
/* 1520 */     bakedMesh.calculateSkin();
/*      */ 
/*      */     
/* 1523 */     TriangleMesh faceMesh = this.removeHead ? null : buildFaceMesh(modelData);
/* 1524 */     if (faceMesh != null) {
/*      */       
/* 1526 */       if (this.playersTexture.getFaceTexture() != null) {
/*      */         
/* 1528 */         modelData.addBakedMeshToList(faceMesh, this.playersTexture.getFaceTexture());
/*      */       }
/*      */       else {
/*      */         
/* 1532 */         String defaultTexture = this.isMale ? "player.texture.default.head.male" : "player.texture.default.head.female";
/* 1533 */         modelData.addBakedMeshToList(faceMesh, (Texture)ResourceTextureLoader.getTexture(defaultTexture));
/*      */       } 
/* 1535 */       faceMesh.calculateSkin();
/*      */     } 
/*      */ 
/*      */     
/* 1539 */     ColladaModelData paperdDollModelData = (ColladaModelData)this.paperDoll.getModel().getModelData();
/*      */     
/* 1541 */     paperdDollModelData.setSpecificMeshesToDraw(this.armorDrawing);
/* 1542 */     this.addArmorDrawingToModel = false;
/*      */     
/* 1544 */     paperdDollModelData.destroyBakedMeshes();
/*      */     
/* 1546 */     TriangleMesh paperDollBakedMesh = paperdDollModelData.bakeDefaultMesh(null);
/* 1547 */     paperdDollModelData.addBakedMeshToList(paperDollBakedMesh, this.playersTexture.getBodyTexture());
/*      */ 
/*      */     
/* 1550 */     if (!this.removeHead || this.isPaperDollOnlyFace) {
/*      */       
/* 1552 */       TriangleMesh paperDollFace = paperdDollModelData.bakeFaceMesh(this.playerFace);
/* 1553 */       paperdDollModelData.addBakedMeshToList(paperDollFace, this.playersTexture.getFaceTexture());
/* 1554 */       paperDollFace.calculateSkin();
/*      */     } 
/*      */     
/* 1557 */     paperDollBakedMesh.calculateSkin();
/*      */   }
/*      */ 
/*      */   
/*      */   private TriangleMesh buildFaceMesh(ColladaModelData modelData) {
/* 1562 */     if (this.playerFace != null) {
/*      */       
/* 1564 */       this.playerFace.loadOwnface(this.isMale, getBloodKingdomId());
/* 1565 */       return modelData.bakeFaceMesh(this.playerFace);
/*      */     } 
/* 1567 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private void buildPlayerTextureAndMeshLists() {
/* 1572 */     changeArmorMeshes();
/* 1573 */     changePlayerTexture();
/*      */   }
/*      */ 
/*      */   
/*      */   private void buildPlayerTexture() {
/* 1578 */     this.playerFace.loadOwnface(this.isMale, getBloodKingdomId());
/* 1579 */     this.playersTexture.loadPlayerFace(this.playerFace, getBloodKingdomId(), this.isMale, false);
/* 1580 */     this.playersTexture.loadPlayerBody(getModelWrapper().getResourceUrl(), this.baseTexture, this.baseClothTexture, this.playerFace
/* 1581 */         .getSkinColorTextureName(), this.armorTextureList, getBloodKingdomId(), false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void changePlayerTexture() {
/* 1590 */     if (world.getArmorMeshDataList() == null)
/*      */     {
/* 1592 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*      */     }
/*      */ 
/*      */     
/* 1596 */     for (Iterator<PlayerArmorBuilderComponent> it = this.armorTextureList.values().iterator(); it.hasNext(); ) {
/*      */       
/* 1598 */       PlayerArmorBuilderComponent component = it.next();
/*      */       
/* 1600 */       if (component != null)
/*      */       {
/* 1602 */         component.getTextureList().clear();
/*      */       }
/*      */       
/* 1605 */       it.remove();
/*      */     } 
/*      */ 
/*      */     
/* 1609 */     String armorName = getEquippedArmor().getEquipementModelName(14);
/* 1610 */     byte rarity = getEquippedArmor().getEquipementRarity(14);
/* 1611 */     Color color = getEquippedArmor().getColor(14);
/* 1612 */     Color secondaryColor = getEquippedArmor().getSecondaryColor(14);
/* 1613 */     if (armorName != null)
/*      */     {
/* 1615 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1618 */     armorName = getEquippedArmor().getEquipementModelName(4);
/* 1619 */     rarity = getEquippedArmor().getEquipementRarity(4);
/* 1620 */     color = getEquippedArmor().getColor(4);
/* 1621 */     secondaryColor = getEquippedArmor().getSecondaryColor(4);
/* 1622 */     if (armorName != null)
/*      */     {
/* 1624 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1627 */     armorName = getEquippedArmor().getEquipementModelName(9);
/* 1628 */     rarity = getEquippedArmor().getEquipementRarity(9);
/* 1629 */     color = getEquippedArmor().getColor(9);
/* 1630 */     secondaryColor = getEquippedArmor().getSecondaryColor(9);
/* 1631 */     if (armorName != null)
/*      */     {
/* 1633 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1636 */     armorName = getEquippedArmor().getEquipementModelName(10);
/* 1637 */     rarity = getEquippedArmor().getEquipementRarity(10);
/* 1638 */     color = getEquippedArmor().getColor(10);
/* 1639 */     secondaryColor = getEquippedArmor().getSecondaryColor(10);
/* 1640 */     if (armorName != null)
/*      */     {
/* 1642 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1645 */     armorName = getEquippedArmor().getEquipementModelName(3);
/* 1646 */     rarity = getEquippedArmor().getEquipementRarity(3);
/* 1647 */     color = getEquippedArmor().getColor(3);
/* 1648 */     secondaryColor = getEquippedArmor().getSecondaryColor(3);
/* 1649 */     if (armorName != null)
/*      */     {
/* 1651 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1654 */     armorName = getEquippedArmor().getEquipementModelName(5);
/* 1655 */     rarity = getEquippedArmor().getEquipementRarity(5);
/* 1656 */     color = getEquippedArmor().getColor(5);
/* 1657 */     secondaryColor = getEquippedArmor().getSecondaryColor(5);
/* 1658 */     if (armorName != null)
/*      */     {
/* 1660 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1663 */     armorName = getEquippedArmor().getEquipementModelName(6);
/* 1664 */     rarity = getEquippedArmor().getEquipementRarity(6);
/* 1665 */     color = getEquippedArmor().getColor(6);
/* 1666 */     secondaryColor = getEquippedArmor().getSecondaryColor(6);
/* 1667 */     if (armorName != null)
/*      */     {
/* 1669 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1672 */     armorName = getEquippedArmor().getEquipementModelName(7);
/* 1673 */     rarity = getEquippedArmor().getEquipementRarity(7);
/* 1674 */     color = getEquippedArmor().getColor(7);
/* 1675 */     secondaryColor = getEquippedArmor().getSecondaryColor(7);
/* 1676 */     if (armorName != null)
/*      */     {
/* 1678 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1681 */     armorName = getEquippedArmor().getEquipementModelName(8);
/* 1682 */     rarity = getEquippedArmor().getEquipementRarity(8);
/* 1683 */     color = getEquippedArmor().getColor(8);
/* 1684 */     secondaryColor = getEquippedArmor().getSecondaryColor(8);
/* 1685 */     if (armorName != null)
/*      */     {
/* 1687 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1690 */     armorName = getEquippedArmor().getEquipementModelName(15);
/* 1691 */     rarity = getEquippedArmor().getEquipementRarity(15);
/* 1692 */     color = getEquippedArmor().getColor(15);
/* 1693 */     secondaryColor = getEquippedArmor().getSecondaryColor(15);
/* 1694 */     if (armorName != null)
/*      */     {
/* 1696 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1699 */     armorName = getEquippedArmor().getEquipementModelName(21);
/* 1700 */     rarity = getEquippedArmor().getEquipementRarity(21);
/* 1701 */     color = getEquippedArmor().getColor(21);
/* 1702 */     secondaryColor = getEquippedArmor().getSecondaryColor(21);
/* 1703 */     if (armorName != null)
/*      */     {
/* 1705 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1708 */     armorName = getEquippedArmor().getEquipementModelName(2);
/* 1709 */     rarity = getEquippedArmor().getEquipementRarity(2);
/* 1710 */     color = getEquippedArmor().getColor(2);
/* 1711 */     secondaryColor = getEquippedArmor().getSecondaryColor(2);
/* 1712 */     if (armorName != null)
/*      */     {
/* 1714 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/* 1717 */     if (this.miscSlotIsBelt) {
/*      */       
/* 1719 */       armorName = getEquippedArmor().getEquipementModelName(13);
/* 1720 */       rarity = getEquippedArmor().getEquipementRarity(13);
/* 1721 */       color = getEquippedArmor().getColor(13);
/* 1722 */       secondaryColor = getEquippedArmor().getSecondaryColor(13);
/* 1723 */       if (armorName != null)
/*      */       {
/* 1725 */         PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */       }
/*      */     } 
/*      */     
/* 1729 */     if (this.hasSkirt) {
/*      */ 
/*      */       
/* 1732 */       this.armorTextureList.remove("LLL");
/* 1733 */       this.armorTextureList.remove("LLR");
/*      */     } 
/*      */     
/* 1736 */     this.baseTexture = PlayerArmorBuilder.getBaseSkinTextureName(world, this.kingdomId, this.isMale);
/* 1737 */     this.baseClothTexture = PlayerArmorBuilder.getBaseClothTextureName(world, this.kingdomId, this.isMale);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderPaperDoll(Queue queue, boolean showOnlyHead, float rotation, float xTranslationOffset, float yTranslationOffset, float zTranslationOffset) {
/* 1743 */     ModelResourceWrapper paperDollModel = this.paperDoll.getModel();
/* 1744 */     if (!paperDollModel.isLoaded()) {
/*      */       return;
/*      */     }
/* 1747 */     Matrix modelMatrix = Matrix.createIdentity();
/*      */     
/* 1749 */     if (showOnlyHead) {
/*      */       
/* 1751 */       modelMatrix.fromTranslationRotation(0.0F + xTranslationOffset, -1.5F + yTranslationOffset, -0.5F + zTranslationOffset, 0.0F, rotation, 0.0F);
/*      */     }
/*      */     else {
/*      */       
/* 1755 */       modelMatrix.fromTranslationRotation(0.0F + xTranslationOffset, -0.8F + yTranslationOffset, -2.3F + zTranslationOffset, 0.0F, rotation, 0.0F);
/*      */     } 
/*      */     
/* 1758 */     AttachedCellRenderable leftHandModel = this.equipment[0];
/* 1759 */     AttachedCellRenderable rightHandModel = this.equipment[1];
/*      */     
/* 1761 */     if (paperDollModel.isCollada()) {
/*      */       
/* 1763 */       ColladaModelData paperDollModelData = (ColladaModelData)paperDollModel.getModelData();
/*      */ 
/*      */       
/* 1766 */       if (paperDollModelData.getAnimation("idle") != null) {
/*      */         
/* 1768 */         paperDollModelData.getAnimation("idle").addToModel();
/* 1769 */         ((ColladaAnimation)paperDollModelData.getAnimation("idle")).applyLooping(0.0F);
/*      */       } 
/*      */       
/* 1772 */       paperDollModelData.setShouldBeRendered(true);
/* 1773 */       paperDollModel.render(queue, modelMatrix, null, null, null, null, this.renderState, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*      */       
/* 1775 */       if (!this.playerModel.getModelData().getCantBeBaked()) {
/*      */         
/* 1777 */         AttachedCellRenderable shieldModel = this.equipment[11];
/* 1778 */         AttachedCellRenderable quiverModel = this.equipment[23];
/* 1779 */         AttachedCellRenderable backModel = this.equipment[20];
/* 1780 */         AttachedCellRenderable helmetModel = this.equipment[2];
/* 1781 */         AttachedCellRenderable leftRingModel = this.equipment[17];
/* 1782 */         AttachedCellRenderable rightRingModel = this.equipment[16];
/* 1783 */         AttachedCellRenderable faceMaskModel = this.equipment[25];
/* 1784 */         AttachedCellRenderable rightShoulderModel = this.equipment[19];
/* 1785 */         AttachedCellRenderable leftShoulderModel = this.equipment[18];
/*      */         
/* 1787 */         if (helmetModel != null && !showOnlyHead) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1792 */           if (helmetModel != null && !showOnlyHead)
/*      */           {
/* 1794 */             renderNullEquipment(queue, modelMatrix, paperDollModel, helmetModel, "NullHelmet", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */             
/* 1796 */             if (this.showhairAndHemlet)
/*      */             {
/* 1798 */               renderHair(queue, modelMatrix, paperDollModel, ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */             }
/*      */           }
/*      */           else
/*      */           {
/* 1803 */             renderHair(queue, modelMatrix, paperDollModel, ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/* 1808 */           renderHair(queue, modelMatrix, paperDollModel, ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         } 
/*      */         
/* 1811 */         if (this.showMask)
/*      */         {
/*      */           
/* 1814 */           if (faceMaskModel != null)
/*      */           {
/* 1816 */             renderNullEquipment(queue, modelMatrix, paperDollModel, faceMaskModel, "NullHelmet", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */           }
/*      */         }
/*      */ 
/*      */         
/* 1821 */         if (quiverModel != null) {
/* 1822 */           renderNullEquipment(queue, modelMatrix, paperDollModel, quiverModel, "NullLegQuiver", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1825 */         if (backModel != null) {
/* 1826 */           renderNullEquipment(queue, modelMatrix, paperDollModel, backModel, "NullBackPack", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1829 */         if (leftRingModel != null) {
/* 1830 */           renderNullEquipment(queue, modelMatrix, paperDollModel, leftRingModel, "LeftHandMiddle1", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1833 */         if (rightRingModel != null) {
/* 1834 */           renderNullEquipment(queue, modelMatrix, paperDollModel, rightRingModel, "RightHandMiddle1", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1837 */         if (shieldModel != null) {
/* 1838 */           renderNullEquipment(queue, modelMatrix, paperDollModel, shieldModel, "NullShield", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1841 */         if (leftHandModel != null) {
/* 1842 */           renderNullEquipment(queue, modelMatrix, paperDollModel, leftHandModel, "NullLeftHand", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1845 */         if (rightHandModel != null) {
/* 1846 */           renderNullEquipment(queue, modelMatrix, paperDollModel, rightHandModel, "NullRightHand", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1849 */         if (leftHandModel != null) {
/* 1850 */           renderNullEquipment(queue, modelMatrix, paperDollModel, leftHandModel, "NullLeftHand", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1853 */         if (rightHandModel != null) {
/* 1854 */           renderNullEquipment(queue, modelMatrix, paperDollModel, rightHandModel, "NullRightHand", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1857 */         if (leftShoulderModel != null) {
/* 1858 */           renderNullEquipment(queue, modelMatrix, paperDollModel, leftShoulderModel, "LeftShoulder", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */         
/* 1861 */         if (rightShoulderModel != null) {
/* 1862 */           renderNullEquipment(queue, modelMatrix, paperDollModel, rightShoulderModel, "RightShoulder", ModelRenderMode.RENDER_NORMAL, this.renderState, (Color)null);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean hasTarget() {
/* 1869 */     return this.player.hasTarget();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 1876 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getAnimationNameWithSuffix(String animName) {
/* 1882 */     String resultName = animName + this.animSuffix;
/*      */ 
/*      */     
/* 1885 */     if (animName.contains("fight")) {
/*      */       
/* 1887 */       resultName = resultName + addFightingSuffix();
/*      */     }
/* 1889 */     else if (animName.equals("taunt")) {
/*      */       
/* 1891 */       resultName = resultName + getWeaponSuffix();
/*      */     } 
/*      */     
/* 1894 */     return resultName;
/*      */   }
/*      */ 
/*      */   
/*      */   private String addFightingSuffix() {
/* 1899 */     String result = "";
/*      */     
/* 1901 */     result = result + "." + this.player.getCurrentFightStance();
/* 1902 */     result = result + getWeaponSuffix();
/*      */     
/* 1904 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   private String getWeaponSuffix() {
/* 1909 */     if (world.getArmorMeshDataList() == null)
/*      */     {
/* 1911 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*      */     }
/*      */     
/* 1914 */     String rightHandName = getEquippedArmor().getEquipementModelName(1);
/* 1915 */     String leftHandName = getEquippedArmor().getEquipementModelName(0);
/* 1916 */     String shieldName = getEquippedArmor().getEquipementModelName(11);
/*      */     
/* 1918 */     if (rightHandName != null) {
/*      */       
/* 1920 */       ArmorMeshData meshRight = PlayerArmorBuilder.getArmorMeshData(world, rightHandName, this.kingdomId, this.isMale);
/*      */       
/* 1922 */       if (meshRight != null)
/*      */       {
/*      */         
/* 1925 */         if (meshRight.getBoolean1()) {
/*      */ 
/*      */           
/* 1928 */           if (meshRight.getBoolean2())
/*      */           {
/* 1930 */             return ".twohander";
/*      */           }
/*      */ 
/*      */           
/* 1934 */           if (leftHandName != null) {
/*      */             
/* 1936 */             ArmorMeshData meshLeft = PlayerArmorBuilder.getArmorMeshData(world, leftHandName, this.kingdomId, this.isMale);
/*      */ 
/*      */             
/* 1939 */             if (meshLeft != null)
/*      */             {
/*      */ 
/*      */               
/* 1943 */               if (meshLeft.getBoolean1())
/*      */               {
/* 1945 */                 return ".dualwield";
/*      */               }
/*      */             }
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1955 */     if (leftHandName != null) {
/*      */       
/* 1957 */       ArmorMeshData armorMesh = PlayerArmorBuilder.getArmorMeshData(world, leftHandName, this.kingdomId, this.isMale);
/*      */       
/* 1959 */       if (armorMesh != null)
/*      */       {
/*      */         
/* 1962 */         if (armorMesh.getBoolean1()) {
/*      */ 
/*      */           
/* 1965 */           if (armorMesh.getBoolean2())
/*      */           {
/* 1967 */             return ".twohander";
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1973 */           return ".dualwield";
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1979 */     if (shieldName != null)
/*      */     {
/* 1981 */       return ".shield";
/*      */     }
/*      */     
/* 1984 */     return "";
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isMale() {
/* 1989 */     return this.isMale;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setIsPaperDollOnlyFace(boolean isPaperDollOnlyFace) {
/* 1994 */     this.isPaperDollOnlyFace = isPaperDollOnlyFace;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getLightAttachHeightOffset() {
/* 2000 */     return this.player.getCameraHeightOffSet();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Texture getIconTexture() {
/* 2007 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getIconId() {
/* 2013 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparePick() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public MovementData getMovementData() {
/* 2024 */     return this.movementData;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\PlayerBodyRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */