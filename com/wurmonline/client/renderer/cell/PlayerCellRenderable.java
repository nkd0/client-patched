/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.CreatureData;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.math.Transform;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class PlayerCellRenderable
/*      */   extends CreatureCellRenderable
/*      */ {
/*      */   public static final int NULL_ATTACHMENT = 0;
/*      */   public static final int NOT_ATTACHED = 1;
/*      */   public static final int ATTACHED = 2;
/*   58 */   private final AttachedCellRenderable[] equipment = new AttachedCellRenderable[28];
/*      */ 
/*      */ 
/*      */   
/*      */   private AttachedCellRenderable equippedTool;
/*      */ 
/*      */ 
/*      */   
/*      */   private final int soundSourceID;
/*      */ 
/*      */   
/*   69 */   private Map<String, String> armorDrawing = new HashMap<>();
/*      */ 
/*      */   
/*   72 */   private final Map<String, PlayerArmorBuilderComponent> armorTextureList = new LinkedHashMap<>();
/*      */   
/*      */   private boolean addArmorDrawingToModel = true;
/*      */   
/*      */   private final boolean isMale;
/*      */   
/*      */   private AttachedCellRenderable hairModel;
/*      */   
/*      */   private boolean showhairAndHemlet = false;
/*      */   
/*      */   private boolean removeHead = false;
/*      */   
/*      */   private boolean showMask = true;
/*      */   
/*      */   private boolean miscSlotIsBelt = false;
/*      */   
/*   88 */   private String baseTexture = null;
/*      */   
/*   90 */   private String baseClothTexture = null;
/*      */   
/*      */   private boolean hasSkirt = false;
/*      */   
/*   94 */   private PlayerFace playerFace = new PlayerFace();
/*      */ 
/*      */ 
/*      */   
/*   98 */   private final PlayerTexture playersTexture = new PlayerTexture(); private boolean textureDirty = true; private final Transform nullTransform; private final Transform localTransform; private final Matrix nullMatrix; private final Matrix localMatrix; private final Matrix finalMatrix; private final Matrix hairMatrix; private float bodyRotate;
/*      */   private boolean isfarFromPlayer;
/*      */   
/*      */   public boolean targetMatches(int targetMask) {
/*      */     return ((targetMask & 0x2000) != 0);
/*      */   }
/*      */   
/*      */   protected void prepareRender() {
/*      */     super.prepareRender();
/*      */     if (this.hairModel == null || this.playerFace.getChangeHair()) {
/*      */       String sex = isMale() ? "" : ".female";
/*      */       this.hairModel = new AttachedCellRenderable(this.playerFace.getHairTypeModelName() + sex, getModelWrapper(), 0, this.isMale, null, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*      */       this.playerFace.setChangeHair(false);
/*      */     } 
/*      */     updateHorseTurning();
/*      */     addMountTransforms();
/*      */     calculateNullTransforms();
/*      */   }
/*      */   
/*  117 */   public PlayerCellRenderable(World _world, CreatureData creature, int ssrc) { super(_world, creature);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  196 */     this.bodyRotate = 0.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  329 */     this.isfarFromPlayer = false; this.soundSourceID = ssrc; if (creature.getModelName().toString().contains("female")) { this.isMale = false; } else { this.isMale = true; }  this.nullTransform = new Transform(); this.localTransform = new Transform(); this.nullMatrix = new Matrix(); this.localMatrix = new Matrix(); this.finalMatrix = new Matrix(); this.hairMatrix = new Matrix(); } public final void gameTick() { super.gameTick(); if (this.textureDirty) if (getModelWrapper().isLoaded()) { if (!getModelWrapper().getModelData().getCantBeBaked()) { buildPlayerTextureAndMeshLists(); buildPlayerTexture(); }  this.textureDirty = false; }   this.playersTexture.tick(); if (getModelWrapper().isLoaded())
/*      */       if (!getModelWrapper().getModelData().getCantBeBaked())
/*      */         if (this.playersTexture.getUpdateMesh())
/*      */           updatePlayerModelMesh();    }
/*  333 */   private final void renderModels(Queue queue, RenderState state, ModelRenderMode mode, Color color) { if (!getModelWrapper().isCollada() || 
/*  334 */       getModelWrapper().getModelData().getCantBeBaked()) {
/*      */       return;
/*      */     }
/*  337 */     renderAllEquipment(queue, state, color, mode); } public void updateHorseTurning() { if (this.carrierCreature != null) { float a1 = getRot() - getMountOffset().getMountJointRotationOffset(); float a2 = this.carrierCreature.getRot(); float dif = a1 - a2; if (dif > 180.0F) { dif -= 360.0F; } else if (dif < -180.0F) { dif += 360.0F; }  if (this.bodyRotate < dif) { this.bodyRotate += 10.0F; if (this.bodyRotate >= dif)
/*      */           this.bodyRotate = dif;  if (this.bodyRotate >= 120.0F)
/*      */           this.bodyRotate = 120.0F;  } else if (this.bodyRotate > dif) { this.bodyRotate -= 10.0F; if (this.bodyRotate <= dif)
/*      */           this.bodyRotate = dif;  if (this.bodyRotate <= -120.0F)
/*      */           this.bodyRotate = -120.0F;  }
/*      */        if (getModelWrapper().isLoaded())
/*      */         if (getModelWrapper().getModelData() instanceof ColladaModelData) { ColladaModel cmodel = ((ColladaModelData)getModelWrapper().getModelData()).getModel(); if (cmodel != null)
/*      */             cmodel.setTorsoRotation(this.bodyRotate);  }
/*      */           }
/*      */      }
/*  347 */   public void render(Queue queue) { super.render(queue);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  359 */     renderModels(queue, this.renderState, ModelRenderMode.RENDER_NORMAL, (Color)null); }
/*      */    private void calculateNullEquipmentTransform(AttachedCellRenderable model, String nullName) {
/*      */     if (model == null)
/*      */       return; 
/*      */     model.setParentMatrix(this.renderModel);
/*      */     model.setNullName(nullName);
/*      */     model.setParentModel(getModelWrapper());
/*      */     model.prepareRender();
/*      */   }
/*  368 */   private void renderHair(Queue queue, ModelRenderMode mode, RenderState state, Color color) { if (this.hairModel != null) {
/*  369 */       renderNullEquipment(queue, this.hairModel, mode, state, (color != null) ? color : this.playerFace.getHairColor());
/*      */     } }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderEquipmentForPicking(Queue queue, RenderState state, Color color) {
/*  377 */     if (!getModelWrapper().isCollada() || 
/*  378 */       getModelWrapper().getModelData().getCantBeBaked()) {
/*      */       return;
/*      */     }
/*  381 */     renderAllEquipment(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*      */   } private void calculateNullTransforms() { if (!getModelWrapper().isCollada() || getModelWrapper().getModelData().getCantBeBaked()) return;  AttachedCellRenderable leftHandModel = (this.equippedTool != null) ? null : this.equipment[0]; AttachedCellRenderable rightHandModel = (this.equippedTool != null) ? this.equippedTool : this.equipment[1]; AttachedCellRenderable helmetModel = this.equipment[2]; AttachedCellRenderable shieldModel = this.equipment[11]; AttachedCellRenderable quiverModel = this.equipment[23]; AttachedCellRenderable backModel = this.equipment[20]; AttachedCellRenderable leftRingModel = this.equipment[17]; AttachedCellRenderable rightRingModel = this.equipment[16]; AttachedCellRenderable faceMaskModel = this.equipment[25]; AttachedCellRenderable leftShoulderModel = this.equipment[18]; AttachedCellRenderable rightShoulderModel = this.equipment[19]; if (helmetModel != null) calculateNullEquipmentTransform(helmetModel, "NullHelmet");  if (this.hairModel != null) calculateNullEquipmentTransform(this.hairModel, "NullHelmet");  if (faceMaskModel != null) calculateNullEquipmentTransform(faceMaskModel, "NullHelmet");  if (quiverModel != null) calculateNullEquipmentTransform(quiverModel, "NullLegQuiver");  if (backModel != null) calculateNullEquipmentTransform(backModel, "NullBackPack");  if (leftRingModel != null) calculateNullEquipmentTransform(leftRingModel, "LeftHandMiddle1");  if (rightRingModel != null) calculateNullEquipmentTransform(rightRingModel, "RightHandMiddle1");  if (leftShoulderModel != null) calculateNullEquipmentTransform(leftShoulderModel, "LeftShoulder");  if (rightShoulderModel != null)
/*      */       calculateNullEquipmentTransform(rightShoulderModel, "RightShoulder");  if (isShowEquipmentInHands() && (!isSwimming() || isAnimatingAction())) { if (shieldModel != null)
/*      */         calculateNullEquipmentTransform(shieldModel, "NullShield");  if (leftHandModel != null)
/*      */         calculateNullEquipmentTransform(leftHandModel, "NullLeftHand");  if (rightHandModel != null)
/*  386 */         calculateNullEquipmentTransform(rightHandModel, "NullRightHand");  }  } public void renderAllEquipment(Queue queue, RenderState state, Color color, ModelRenderMode mode) { AttachedCellRenderable leftHandModel = (this.equippedTool != null) ? null : this.equipment[0];
/*  387 */     AttachedCellRenderable rightHandModel = (this.equippedTool != null) ? this.equippedTool : this.equipment[1];
/*  388 */     AttachedCellRenderable helmetModel = this.equipment[2];
/*  389 */     AttachedCellRenderable shieldModel = this.equipment[11];
/*  390 */     AttachedCellRenderable quiverModel = this.equipment[23];
/*  391 */     AttachedCellRenderable backModel = this.equipment[20];
/*  392 */     AttachedCellRenderable leftRingModel = this.equipment[17];
/*  393 */     AttachedCellRenderable rightRingModel = this.equipment[16];
/*  394 */     AttachedCellRenderable faceMaskModel = this.equipment[25];
/*  395 */     AttachedCellRenderable rightShoulderModel = this.equipment[19];
/*  396 */     AttachedCellRenderable leftShoulderModel = this.equipment[18];
/*      */     
/*  398 */     boolean renderHair = true;
/*  399 */     if (helmetModel != null) {
/*      */       
/*  401 */       renderNullEquipment(queue, helmetModel, mode, state, color);
/*  402 */       renderHair = this.showhairAndHemlet;
/*      */     } 
/*      */     
/*  405 */     if (renderHair) {
/*  406 */       renderHair(queue, mode, state, color);
/*      */     }
/*  408 */     if (this.showMask && faceMaskModel != null) {
/*  409 */       renderNullEquipment(queue, faceMaskModel, mode, state, color);
/*      */     }
/*      */     
/*  412 */     if (quiverModel != null && !this.miscSlotIsBelt) {
/*  413 */       renderNullEquipment(queue, quiverModel, mode, state, color);
/*      */     }
/*      */     
/*  416 */     if (backModel != null) {
/*  417 */       renderNullEquipment(queue, backModel, mode, state, color);
/*      */     }
/*      */     
/*  420 */     if (leftRingModel != null) {
/*  421 */       renderNullEquipment(queue, leftRingModel, mode, state, color);
/*      */     }
/*      */     
/*  424 */     if (rightRingModel != null) {
/*  425 */       renderNullEquipment(queue, rightRingModel, mode, state, color);
/*      */     }
/*      */     
/*  428 */     if (leftShoulderModel != null) {
/*  429 */       renderNullEquipment(queue, leftShoulderModel, mode, state, color);
/*      */     }
/*      */     
/*  432 */     if (rightShoulderModel != null) {
/*  433 */       renderNullEquipment(queue, rightShoulderModel, mode, state, color);
/*      */     }
/*      */ 
/*      */     
/*  437 */     if (isShowEquipmentInHands() && (!isSwimming() || isAnimatingAction())) {
/*      */ 
/*      */       
/*  440 */       if (shieldModel != null) {
/*  441 */         renderNullEquipment(queue, shieldModel, mode, state, color);
/*      */       }
/*      */       
/*  444 */       if (leftHandModel != null) {
/*  445 */         renderNullEquipment(queue, leftHandModel, mode, state, color);
/*      */       }
/*      */       
/*  448 */       if (rightHandModel != null) {
/*  449 */         renderNullEquipment(queue, rightHandModel, mode, state, color);
/*      */       }
/*      */     }  }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int addAttachment(String attachmentName, ModelResourceWrapper attachmentModel) {
/*  463 */     if (attachmentModel == null || !attachmentModel.isLoaded())
/*      */     {
/*  465 */       return 0;
/*      */     }
/*      */     
/*  468 */     AbstractModelData rawAttachmentModel = attachmentModel.getModelData();
/*  469 */     if (rawAttachmentModel instanceof com.wurmonline.client.renderer.model.dotxsi.DotXSIModelData) {
/*      */       
/*  471 */       AbstractModelData rawPlayerModel = getModelWrapper().getModelData();
/*      */       
/*  473 */       if (rawPlayerModel.hasNull(attachmentName)) {
/*      */         
/*  475 */         rawPlayerModel.addNull(attachmentName, rawAttachmentModel);
/*  476 */         return 2;
/*      */       } 
/*      */     } 
/*  479 */     return 1;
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
/*      */   public void setEquippedTool(String aEquippedTool, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/*  491 */     if (aEquippedTool != null) {
/*  492 */       this.equippedTool = new AttachedCellRenderable(aEquippedTool, getModelWrapper(), rarity, this.isMale, aEquippedTool, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */     } else {
/*      */       
/*  495 */       this.equippedTool = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEquipmentSlot(int aSlot, String aModel, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/*  504 */     setEquipmentSlot(aSlot, aModel, (byte)0, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEquipmentSlot(int aSlot, String aModel, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/*  510 */     if (aSlot < 0 || aSlot >= this.equipment.length) {
/*      */       
/*  512 */       if (Options.logExtraErrors.value())
/*      */       {
/*  514 */         System.out.println("Unsupported o-slot: " + aSlot);
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/*  519 */       checkSetTextureDirty(aSlot, aModel);
/*      */       
/*  521 */       String resultModelName = aModel + ".equipped";
/*  522 */       resultModelName = resultModelName + (this.isMale ? ".male" : ".female");
/*      */       
/*  524 */       if (aModel != null) {
/*  525 */         this.equipment[aSlot] = new AttachedCellRenderable(resultModelName, getModelWrapper(), rarity, this.isMale, aModel, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */       } else {
/*  527 */         this.equipment[aSlot] = null;
/*      */       } 
/*  529 */       if (aSlot == 2) {
/*      */         
/*  531 */         if (this.equipment[aSlot] != null)
/*      */         {
/*      */           
/*  534 */           this.showhairAndHemlet = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, aModel, getKingdomId(), this.isMale);
/*  535 */           this.removeHead = PlayerArmorBuilder.getArmorMeshDataBoolean2(world, aModel, getKingdomId(), this.isMale);
/*  536 */           this.showMask = PlayerArmorBuilder.getArmorMeshDataBoolean3(world, aModel, getKingdomId(), this.isMale);
/*      */         }
/*      */         else
/*      */         {
/*  540 */           this.removeHead = false;
/*  541 */           this.showMask = true;
/*      */         }
/*      */       
/*  544 */       } else if (aSlot == 13) {
/*      */         
/*  546 */         if (this.equipment[aSlot] != null) {
/*      */           
/*  548 */           this.miscSlotIsBelt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, aModel, getKingdomId(), this.isMale);
/*      */         }
/*      */         else {
/*      */           
/*  552 */           this.miscSlotIsBelt = false;
/*      */         } 
/*      */       } 
/*      */     } 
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
/*      */ 
/*      */   
/*      */   private void checkSetTextureDirty(int aSlot, String aItem) {
/*  569 */     if (aItem == null) {
/*      */       
/*  571 */       if (this.equipment[aSlot] != null)
/*      */       {
/*  573 */         ArmorMeshData data = PlayerArmorBuilder.getArmorMeshData(world, this.equipment[aSlot].getItemName(), getKingdomId(), this.isMale);
/*  574 */         if (data != null)
/*      */         {
/*  576 */           this.textureDirty = true;
/*      */         }
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  582 */       ArmorMeshData data = PlayerArmorBuilder.getArmorMeshData(world, aItem, getKingdomId(), this.isMale);
/*  583 */       if (data != null)
/*      */       {
/*      */         
/*  586 */         if ((data.getMeshPlaces()).length != 0 || (data.getTexturePlaces()).length != 0)
/*      */         {
/*  588 */           this.textureDirty = true;
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  594 */     if (aSlot == 2)
/*      */     {
/*  596 */       this.textureDirty = true;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getSoundSourceID() {
/*  607 */     return this.soundSourceID;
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
/*      */   private void renderNullEquipment(Queue queue, AttachedCellRenderable equipment, ModelRenderMode mode, RenderState state, Color color) {
/*  619 */     equipment.render(queue, mode, state, color);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void changeArmorMeshes() {
/*  628 */     resetArmorDrawing();
/*      */     
/*  630 */     this.hasSkirt = false;
/*      */ 
/*      */     
/*  633 */     String armorName = getEquippedArmor().getEquipementModelName(14);
/*  634 */     if (armorName != null)
/*      */     {
/*  636 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  639 */     armorName = getEquippedArmor().getEquipementModelName(4);
/*  640 */     if (armorName != null) {
/*      */       
/*  642 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */       
/*  644 */       if (!this.hasSkirt)
/*      */       {
/*  646 */         this.hasSkirt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, armorName, getKingdomId(), this.isMale);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  651 */     armorName = getEquippedArmor().getEquipementModelName(9);
/*  652 */     if (armorName != null)
/*      */     {
/*  654 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  657 */     armorName = getEquippedArmor().getEquipementModelName(10);
/*  658 */     if (armorName != null)
/*      */     {
/*  660 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */ 
/*      */     
/*  664 */     armorName = getEquippedArmor().getEquipementModelName(3);
/*  665 */     if (armorName != null) {
/*      */ 
/*      */       
/*  668 */       this.armorDrawing.remove("tasset");
/*      */       
/*  670 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */       
/*  672 */       if (!this.hasSkirt)
/*      */       {
/*  674 */         this.hasSkirt = PlayerArmorBuilder.getArmorMeshDataBoolean1(world, armorName, getKingdomId(), this.isMale);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  679 */     armorName = getEquippedArmor().getEquipementModelName(5);
/*  680 */     if (armorName != null)
/*      */     {
/*  682 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  685 */     armorName = getEquippedArmor().getEquipementModelName(6);
/*  686 */     if (armorName != null)
/*      */     {
/*  688 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */ 
/*      */     
/*  692 */     armorName = getEquippedArmor().getEquipementModelName(7);
/*  693 */     if (armorName != null)
/*      */     {
/*  695 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "L", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  698 */     armorName = getEquippedArmor().getEquipementModelName(8);
/*  699 */     if (armorName != null)
/*      */     {
/*  701 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, "R", getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  704 */     armorName = getEquippedArmor().getEquipementModelName(15);
/*  705 */     if (armorName != null)
/*      */     {
/*  707 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  710 */     armorName = getEquippedArmor().getEquipementModelName(2);
/*  711 */     if (armorName != null)
/*      */     {
/*  713 */       PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */     }
/*      */     
/*  716 */     if (this.miscSlotIsBelt) {
/*      */       
/*  718 */       armorName = getEquippedArmor().getEquipementModelName(13);
/*  719 */       if (armorName != null)
/*      */       {
/*  721 */         PlayerArmorBuilder.setArmorMeshes(world, armorName, getKingdomId(), this.isMale, this.armorDrawing);
/*      */       }
/*      */     } 
/*      */     
/*  725 */     if (this.hasSkirt) {
/*      */ 
/*      */       
/*  728 */       this.armorDrawing.remove("LLL");
/*  729 */       this.armorDrawing.remove("LLR");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updatePlayerModelMesh() {
/*  738 */     if (getModelWrapper().isLoaded()) {
/*      */       
/*  740 */       this.playersTexture.setUpdateMesh(false);
/*      */       
/*  742 */       if (getModelWrapper().isCollada())
/*      */       {
/*  744 */         buildPlayerMesh();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void buildPlayerMesh() {
/*      */     TriangleMesh bakedMesh;
/*  754 */     ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData();
/*      */     
/*  756 */     if (this.addArmorDrawingToModel) {
/*      */       
/*  758 */       modelData.setSpecificMeshesToDraw(this.armorDrawing);
/*  759 */       this.addArmorDrawingToModel = false;
/*      */     } 
/*      */     
/*  762 */     modelData.destroyBakedMeshes();
/*      */ 
/*      */     
/*  765 */     if (this.playersTexture.getBodyTexture() != null) {
/*      */       
/*  767 */       bakedMesh = modelData.bakeDefaultMesh(null);
/*  768 */       modelData.addBakedMeshToList(bakedMesh, this.playersTexture.getBodyTexture());
/*      */     }
/*      */     else {
/*      */       
/*  772 */       bakedMesh = modelData.bakeDefaultMesh(null);
/*  773 */       String defaultTexture = this.isMale ? "player.texture.default.male" : "player.texture.default.female";
/*  774 */       modelData.addBakedMeshToList(bakedMesh, (Texture)ResourceTextureLoader.getTexture(defaultTexture));
/*      */     } 
/*      */ 
/*      */     
/*  778 */     TriangleMesh faceMesh = this.removeHead ? null : buildFaceMesh(modelData);
/*  779 */     if (faceMesh != null)
/*      */     {
/*  781 */       if (this.playersTexture.getFaceTexture() != null) {
/*      */         
/*  783 */         modelData.addBakedMeshToList(faceMesh, this.playersTexture.getFaceTexture());
/*      */       }
/*      */       else {
/*      */         
/*  787 */         String defaultTexture = this.isMale ? "player.texture.default.head.male" : "player.texture.default.head.female";
/*      */         
/*  789 */         modelData.addBakedMeshToList(faceMesh, (Texture)ResourceTextureLoader.getTexture(defaultTexture));
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  794 */     if (bakedMesh != null)
/*  795 */       bakedMesh.calculateSkin(); 
/*  796 */     if (faceMesh != null) {
/*  797 */       faceMesh.calculateSkin();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private TriangleMesh buildFaceMesh(ColladaModelData modelData) {
/*  807 */     if (this.playerFace != null) {
/*      */       
/*  809 */       this.playerFace.loadOwnface(this.isMale, getBloodKingdomId());
/*  810 */       return modelData.bakeFaceMesh(this.playerFace);
/*      */     } 
/*  812 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private void resetArmorDrawing() {
/*  817 */     this.armorDrawing.clear();
/*  818 */     this.armorDrawing.put("legs", "legs00");
/*  819 */     this.armorDrawing.put("LLL", "LL00L");
/*  820 */     this.armorDrawing.put("LLR", "LL00R");
/*  821 */     this.armorDrawing.put("torso", "torso00");
/*  822 */     this.armorDrawing.put("UAL", "UA00L");
/*  823 */     this.armorDrawing.put("UAR", "UA00R");
/*  824 */     this.armorDrawing.put("LAL", "LA00L");
/*  825 */     this.armorDrawing.put("LAR", "LA00R");
/*  826 */     this.armorDrawing.put("handL", "hand00L");
/*  827 */     this.armorDrawing.put("handR", "hand00R");
/*  828 */     this.armorDrawing.put("footL", "foot00L");
/*  829 */     this.armorDrawing.put("footR", "foot00R");
/*  830 */     this.armorDrawing.put("tasset", "tasset00");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void changePlayerTexture() {
/*  839 */     if (world.getArmorMeshDataList() == null)
/*      */     {
/*  841 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*      */     }
/*      */ 
/*      */     
/*  845 */     for (Iterator<PlayerArmorBuilderComponent> it = this.armorTextureList.values().iterator(); it.hasNext(); ) {
/*      */       
/*  847 */       PlayerArmorBuilderComponent component = it.next();
/*      */       
/*  849 */       if (component != null)
/*      */       {
/*  851 */         component.getTextureList().clear();
/*      */       }
/*      */       
/*  854 */       it.remove();
/*      */     } 
/*      */ 
/*      */     
/*  858 */     String armorName = getEquippedArmor().getEquipementModelName(14);
/*  859 */     byte rarity = getEquippedArmor().getEquipementRarity(14);
/*  860 */     Color color = getEquippedArmor().getColor(14);
/*  861 */     Color secondaryColor = getEquippedArmor().getSecondaryColor(14);
/*  862 */     if (armorName != null)
/*      */     {
/*  864 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  867 */     armorName = getEquippedArmor().getEquipementModelName(4);
/*  868 */     rarity = getEquippedArmor().getEquipementRarity(4);
/*  869 */     color = getEquippedArmor().getColor(4);
/*  870 */     secondaryColor = getEquippedArmor().getSecondaryColor(4);
/*  871 */     if (armorName != null)
/*      */     {
/*  873 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  876 */     armorName = getEquippedArmor().getEquipementModelName(9);
/*  877 */     rarity = getEquippedArmor().getEquipementRarity(9);
/*  878 */     color = getEquippedArmor().getColor(9);
/*  879 */     secondaryColor = getEquippedArmor().getSecondaryColor(9);
/*  880 */     if (armorName != null)
/*      */     {
/*  882 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  885 */     armorName = getEquippedArmor().getEquipementModelName(10);
/*  886 */     rarity = getEquippedArmor().getEquipementRarity(10);
/*  887 */     color = getEquippedArmor().getColor(10);
/*  888 */     secondaryColor = getEquippedArmor().getSecondaryColor(10);
/*  889 */     if (armorName != null)
/*      */     {
/*  891 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  894 */     armorName = getEquippedArmor().getEquipementModelName(3);
/*  895 */     rarity = getEquippedArmor().getEquipementRarity(3);
/*  896 */     color = getEquippedArmor().getColor(3);
/*  897 */     secondaryColor = getEquippedArmor().getSecondaryColor(3);
/*  898 */     if (armorName != null)
/*      */     {
/*  900 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  903 */     armorName = getEquippedArmor().getEquipementModelName(5);
/*  904 */     rarity = getEquippedArmor().getEquipementRarity(5);
/*  905 */     color = getEquippedArmor().getColor(5);
/*  906 */     secondaryColor = getEquippedArmor().getSecondaryColor(5);
/*  907 */     if (armorName != null)
/*      */     {
/*  909 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  912 */     armorName = getEquippedArmor().getEquipementModelName(6);
/*  913 */     rarity = getEquippedArmor().getEquipementRarity(6);
/*  914 */     color = getEquippedArmor().getColor(6);
/*  915 */     secondaryColor = getEquippedArmor().getSecondaryColor(6);
/*  916 */     if (armorName != null)
/*      */     {
/*  918 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  921 */     armorName = getEquippedArmor().getEquipementModelName(7);
/*  922 */     rarity = getEquippedArmor().getEquipementRarity(7);
/*  923 */     color = getEquippedArmor().getColor(7);
/*  924 */     secondaryColor = getEquippedArmor().getSecondaryColor(7);
/*  925 */     if (armorName != null)
/*      */     {
/*  927 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "L", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  930 */     armorName = getEquippedArmor().getEquipementModelName(8);
/*  931 */     rarity = getEquippedArmor().getEquipementRarity(8);
/*  932 */     color = getEquippedArmor().getColor(8);
/*  933 */     secondaryColor = getEquippedArmor().getSecondaryColor(8);
/*  934 */     if (armorName != null)
/*      */     {
/*  936 */       PlayerArmorBuilder.setArmorTexturesWithSufix(world, armorName, "R", getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  939 */     armorName = getEquippedArmor().getEquipementModelName(15);
/*  940 */     rarity = getEquippedArmor().getEquipementRarity(15);
/*  941 */     color = getEquippedArmor().getColor(15);
/*  942 */     secondaryColor = getEquippedArmor().getSecondaryColor(15);
/*  943 */     if (armorName != null)
/*      */     {
/*  945 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  948 */     armorName = getEquippedArmor().getEquipementModelName(21);
/*  949 */     rarity = getEquippedArmor().getEquipementRarity(21);
/*  950 */     color = getEquippedArmor().getColor(21);
/*  951 */     secondaryColor = getEquippedArmor().getSecondaryColor(21);
/*  952 */     if (armorName != null)
/*      */     {
/*  954 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  957 */     armorName = getEquippedArmor().getEquipementModelName(2);
/*  958 */     rarity = getEquippedArmor().getEquipementRarity(2);
/*  959 */     color = getEquippedArmor().getColor(2);
/*  960 */     secondaryColor = getEquippedArmor().getSecondaryColor(2);
/*  961 */     if (armorName != null)
/*      */     {
/*  963 */       PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */     }
/*      */     
/*  966 */     if (this.miscSlotIsBelt) {
/*      */       
/*  968 */       armorName = getEquippedArmor().getEquipementModelName(13);
/*  969 */       rarity = getEquippedArmor().getEquipementRarity(13);
/*  970 */       color = getEquippedArmor().getColor(13);
/*  971 */       secondaryColor = getEquippedArmor().getSecondaryColor(13);
/*  972 */       if (armorName != null)
/*      */       {
/*  974 */         PlayerArmorBuilder.setArmorTextures(world, armorName, getKingdomId(), this.isMale, this.armorTextureList, rarity, color, secondaryColor);
/*      */       }
/*      */     } 
/*      */     
/*  978 */     if (this.hasSkirt) {
/*      */ 
/*      */       
/*  981 */       this.armorTextureList.remove("LLL");
/*  982 */       this.armorTextureList.remove("LLR");
/*      */     } 
/*      */     
/*  985 */     if (this.baseTexture == null)
/*      */     {
/*  987 */       this.baseTexture = PlayerArmorBuilder.getBaseSkinTextureName(world, getKingdomId(), this.isMale);
/*      */     }
/*      */     
/*  990 */     if (this.baseClothTexture == null)
/*      */     {
/*  992 */       this.baseClothTexture = PlayerArmorBuilder.getBaseClothTextureName(world, getKingdomId(), this.isMale);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void buildPlayerTextureAndMeshLists() {
/*  998 */     changeArmorMeshes();
/*  999 */     changePlayerTexture();
/*      */   }
/*      */ 
/*      */   
/*      */   private void buildPlayerTexture() {
/* 1004 */     this.playerFace.loadOwnface(this.isMale, getBloodKingdomId());
/*      */     
/* 1006 */     this.playersTexture.loadPlayerFace(this.playerFace, getBloodKingdomId(), this.isMale, false);
/* 1007 */     this.playersTexture.loadPlayerBody(getModelWrapper().getResourceUrl(), this.baseTexture, this.baseClothTexture, this.playerFace
/* 1008 */         .getSkinColorTextureName(), this.armorTextureList, getBloodKingdomId(), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFace(PlayerFace playerFace) {
/* 1014 */     this.playerFace = playerFace;
/* 1015 */     this.textureDirty = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public PlayerFace getFace() {
/* 1020 */     return this.playerFace;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderShadow(Queue queue) {
/* 1039 */     if (getModelWrapper().isLoaded()) {
/* 1040 */       renderModels(queue, this.renderState, ModelRenderMode.RENDER_SHADOW, (Color)null);
/*      */     }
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 1059 */     if (getModelWrapper().isLoaded()) {
/*      */       
/* 1061 */       getModelWrapper().render(queue, this.renderModel, color, null, null, null, state, ModelRenderMode.RENDER_SOLID, 0, 1.0F, this.currentLod);
/*      */       
/* 1063 */       renderEquipmentForPicking(queue, state, color);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(Queue queue, boolean rough) {
/* 1073 */     if (getModelWrapper().isLoaded()) {
/*      */       
/* 1075 */       if (!rough) {
/*      */         
/* 1077 */         getModelWrapper().render(queue, this.renderModel, ColorPicker.colorCurrent(), null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_SOLID, 0, 1.0F, this.currentLod);
/*      */       }
/*      */       else {
/*      */         
/* 1081 */         getModelWrapper().renderPickingBounds(queue, this.renderModel, true);
/*      */       } 
/*      */       
/* 1084 */       renderEquipmentForPicking(queue, RenderState.RENDERSTATE_DEFAULT, ColorPicker.colorCurrent());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void clearTexture() {
/* 1090 */     this.playersTexture.delete();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isMale() {
/* 1095 */     return this.isMale;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected String getAnimationNameWithSuffix(String animName) {
/* 1101 */     String resultName = animName;
/*      */ 
/*      */     
/* 1104 */     if (animName.contains("fight")) {
/*      */       
/* 1106 */       resultName = resultName + addFightingSuffix();
/*      */     }
/* 1108 */     else if (animName.equals("taunt")) {
/*      */       
/* 1110 */       resultName = resultName + getWeaponSuffix();
/*      */     } 
/*      */     
/* 1113 */     return resultName;
/*      */   }
/*      */ 
/*      */   
/*      */   private String addFightingSuffix() {
/* 1118 */     String result = "";
/*      */     
/* 1120 */     result = result + "." + getCurrentFightStance();
/* 1121 */     result = result + getWeaponSuffix();
/*      */     
/* 1123 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   protected String getWeaponSuffix() {
/* 1128 */     if (world.getArmorMeshDataList() == null)
/*      */     {
/* 1130 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*      */     }
/*      */     
/* 1133 */     String rightHandName = getEquippedArmor().getEquipementModelName(1);
/* 1134 */     String leftHandName = getEquippedArmor().getEquipementModelName(0);
/* 1135 */     String shieldName = getEquippedArmor().getEquipementModelName(11);
/*      */     
/* 1137 */     if (rightHandName != null) {
/*      */       
/* 1139 */       ArmorMeshData meshRight = PlayerArmorBuilder.getArmorMeshData(world, rightHandName, getKingdomId(), this.isMale);
/*      */       
/* 1141 */       if (meshRight != null)
/*      */       {
/*      */         
/* 1144 */         if (meshRight.getBoolean1()) {
/*      */ 
/*      */           
/* 1147 */           if (meshRight.getBoolean2())
/*      */           {
/* 1149 */             return ".twohander";
/*      */           }
/*      */           
/* 1152 */           if (leftHandName != null) {
/*      */ 
/*      */             
/* 1155 */             ArmorMeshData meshLeft = PlayerArmorBuilder.getArmorMeshData(world, leftHandName, getKingdomId(), this.isMale);
/*      */ 
/*      */             
/* 1158 */             if (meshLeft != null)
/*      */             {
/*      */ 
/*      */               
/* 1162 */               if (meshLeft.getBoolean1())
/*      */               {
/* 1164 */                 return ".dualwield";
/*      */               }
/*      */             }
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1173 */     if (leftHandName != null) {
/*      */       
/* 1175 */       ArmorMeshData armorMesh = PlayerArmorBuilder.getArmorMeshData(world, leftHandName, getKingdomId(), this.isMale);
/*      */       
/* 1177 */       if (armorMesh != null)
/*      */       {
/*      */         
/* 1180 */         if (armorMesh.getBoolean1()) {
/*      */ 
/*      */           
/* 1183 */           if (armorMesh.getBoolean2())
/*      */           {
/* 1185 */             return ".twohander";
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 1190 */           return ".dualwield";
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1196 */     if (shieldName != null)
/*      */     {
/* 1198 */       return ".shield";
/*      */     }
/*      */     
/* 1201 */     return "";
/*      */   }
/*      */ 
/*      */   
/*      */   public AttachedCellRenderable getEquippedTool() {
/* 1206 */     return this.equippedTool;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerCellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */