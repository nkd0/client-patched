/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MountOffsets
/*     */ {
/*     */   private Vector creatureMountJointPosition;
/*     */   private boolean hasCarrierCreatureMountJoint = false;
/*     */   private String mountPlace;
/*     */   private float mountOffsetX;
/*     */   private float mountOffsetH;
/*     */   private float mountOffsetY;
/*     */   private float mountOffsetXOriginal;
/*     */   private float mountOffsetHOriginal;
/*     */   private float mountOffsetYOriginal;
/*     */   private float mountRotX;
/*     */   private float mountRotY;
/*     */   private float mountRotZ;
/*     */   private boolean tryReattachModel = false;
/*     */   private final RenderVector hitchOffset;
/*     */   private float mountJointRotationOffset;
/*     */   private boolean isStanding;
/*     */   private boolean checkMountProperties = true;
/*     */   private boolean useOnlyHeight = false;
/*     */   private float heightOffsetFromServer;
/*     */   private AbstractColladaModelData lastData;
/*     */   
/*     */   public MountOffsets() {
/*  48 */     this.mountPlace = "";
/*  49 */     this.creatureMountJointPosition = new Vector(0.0F, 0.0F, 0.0F);
/*     */     
/*  51 */     this.mountOffsetX = 0.0F;
/*  52 */     this.mountOffsetH = 0.0F;
/*  53 */     this.mountOffsetY = 0.0F;
/*     */     
/*  55 */     this.mountRotX = 0.0F;
/*  56 */     this.mountRotY = 0.0F;
/*  57 */     this.mountRotZ = 0.0F;
/*  58 */     this.mountJointRotationOffset = 0.0F;
/*     */     
/*  60 */     this.hitchOffset = new RenderVector();
/*     */     
/*  62 */     this.isStanding = false;
/*  63 */     this.checkMountProperties = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateMountOffsetCreatureCell(CreatureCellRenderable p, CreatureCellRenderable carrierCreature) {
/*  73 */     if (!shouldCalculateOffset(p, carrierCreature)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  78 */     calculateAllMountOffset(carrierCreature, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateMountOffsetCreatureBody(CreatureCellRenderable carrierCreature) {
/*  87 */     if (this.useOnlyHeight) {
/*     */       
/*  89 */       calculateHeightMountOffset(carrierCreature, false);
/*     */     }
/*     */     else {
/*     */       
/*  93 */       calculateAllMountOffset(carrierCreature, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void calculateAllMountOffset(CreatureCellRenderable carrierCreature, boolean isPlayerCell) {
/* 103 */     if (carrierCreature == null) {
/*     */       return;
/*     */     }
/* 106 */     if (!(carrierCreature.getModelWrapper().getModelData() instanceof AbstractColladaModelData)) {
/*     */       return;
/*     */     }
/* 109 */     AbstractColladaModelData c = (AbstractColladaModelData)carrierCreature.getModelWrapper().getModelData();
/*     */ 
/*     */     
/* 112 */     Vector translation = c.getNullOffset(getMountPlace(), new Vector());
/* 113 */     setMountOffsetX(translation.vector[0]);
/* 114 */     setMountOffsetH(translation.vector[1]);
/* 115 */     setMountOffsetY(translation.vector[2]);
/*     */     
/* 117 */     this.mountOffsetXOriginal = translation.vector[0] * carrierCreature.getXScale();
/* 118 */     this.mountOffsetHOriginal = translation.vector[1] * carrierCreature.getHScale();
/* 119 */     this.mountOffsetYOriginal = translation.vector[2] * carrierCreature.getYScale();
/*     */     
/* 121 */     this.hitchOffset.set(getMountOffsetX() * carrierCreature.getXScale(), 
/* 122 */         getMountOffsetH() * carrierCreature.getHScale(), getMountOffsetY() * carrierCreature.getYScale());
/*     */ 
/*     */     
/* 125 */     setMountOffsetX(this.hitchOffset.getX());
/* 126 */     setMountOffsetH(this.hitchOffset.getY());
/* 127 */     setMountOffsetY(this.hitchOffset.getZ());
/* 128 */     if (this.checkMountProperties || this.lastData != c) {
/*     */       
/* 130 */       this.checkMountProperties = false;
/* 131 */       this.lastData = c;
/*     */ 
/*     */       
/* 134 */       Joint joint = c.getModel().getJoint(this.mountPlace);
/* 135 */       if (joint != null) {
/*     */         
/* 137 */         this.isStanding = joint.isStanding();
/* 138 */         this.mountJointRotationOffset = joint.getMountRotationOffset();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 143 */     if (!this.isStanding) {
/*     */       
/* 145 */       setMountOffsetX(getMountOffsetX() - (getCreatureMountJointPosition()).vector[0]);
/* 146 */       setMountOffsetH(getMountOffsetH() - (getCreatureMountJointPosition()).vector[1]);
/* 147 */       setMountOffsetY(getMountOffsetY() - (getCreatureMountJointPosition()).vector[2]);
/*     */       
/* 149 */       this.mountOffsetXOriginal = translation.vector[0] * carrierCreature.getXScale();
/* 150 */       this.mountOffsetHOriginal = translation.vector[1] * carrierCreature.getHScale();
/* 151 */       this.mountOffsetYOriginal = translation.vector[2] * carrierCreature.getYScale();
/*     */     } 
/*     */ 
/*     */     
/* 155 */     Vector rot = c.getNullRotation(getMountPlace());
/* 156 */     setMountRotationX(rot.vector[0]);
/* 157 */     setMountRotationY(rot.vector[1]);
/* 158 */     setMountRotationZ(rot.vector[2]);
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateHeightMountOffset(CreatureCellRenderable carrierCreature, boolean isPlayerCell) {
/* 163 */     if (carrierCreature == null) {
/*     */       return;
/*     */     }
/* 166 */     if (!(carrierCreature.getModelWrapper().getModelData() instanceof AbstractColladaModelData)) {
/*     */       return;
/*     */     }
/* 169 */     AbstractColladaModelData c = (AbstractColladaModelData)carrierCreature.getModelWrapper().getModelData();
/*     */ 
/*     */     
/* 172 */     Vector translation = c.getNullOffset(getMountPlace(), new Vector());
/* 173 */     setMountOffsetX(0.0F);
/* 174 */     setMountOffsetH(translation.vector[1]);
/* 175 */     setMountOffsetY(0.0F);
/*     */     
/* 177 */     this.mountOffsetXOriginal = 0.0F;
/* 178 */     this.mountOffsetHOriginal = translation.vector[1] * carrierCreature.getHScale();
/* 179 */     this.mountOffsetYOriginal = 0.0F;
/*     */     
/* 181 */     this.hitchOffset.set(0.0F, getMountOffsetH() * carrierCreature.getHScale(), 0.0F);
/*     */ 
/*     */     
/* 184 */     setMountOffsetX(0.0F);
/* 185 */     setMountOffsetH(this.hitchOffset.getY());
/* 186 */     setMountOffsetY(0.0F);
/*     */     
/* 188 */     if (this.checkMountProperties) {
/*     */       
/* 190 */       this.checkMountProperties = false;
/*     */       
/* 192 */       Joint joint = c.getModel().getJoint(this.mountPlace);
/* 193 */       if (joint != null) {
/*     */         
/* 195 */         this.isStanding = joint.isStanding();
/* 196 */         this.mountJointRotationOffset = joint.getMountRotationOffset();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 201 */     if (!this.isStanding) {
/*     */       
/* 203 */       setMountOffsetX(0.0F);
/* 204 */       setMountOffsetH(getMountOffsetH() - (getCreatureMountJointPosition()).vector[1] - this.heightOffsetFromServer);
/* 205 */       setMountOffsetY(0.0F);
/*     */       
/* 207 */       this.mountOffsetXOriginal = 0.0F;
/* 208 */       this.mountOffsetHOriginal = translation.vector[1] * carrierCreature.getHScale();
/* 209 */       this.mountOffsetYOriginal = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/* 213 */       setMountOffsetH(getMountOffsetH() - this.heightOffsetFromServer);
/*     */     } 
/*     */ 
/*     */     
/* 217 */     Vector rot = c.getNullRotation(getMountPlace());
/* 218 */     setMountRotationX(rot.vector[0]);
/* 219 */     setMountRotationY(rot.vector[1]);
/* 220 */     setMountRotationZ(rot.vector[2]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addRotatedMountOffset(Transform tform, CreatureCellRenderable carrierCreature, boolean negate, boolean invertHeight) {
/* 229 */     if (!hasCarrierCreatureMountJoint()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 234 */     if (carrierCreature != null) {
/*     */       
/* 236 */       Quaternion rot = new Quaternion();
/* 237 */       Vector3f trn = new Vector3f();
/*     */       
/* 239 */       rot.fromAngles(0.0F, (float)Math.toRadians(carrierCreature.getRot()), 0.0F);
/* 240 */       if (negate) {
/* 241 */         trn.set(-getMountOffsetX(), invertHeight ? getMountOffsetH() : -getMountOffsetH(), -getMountOffsetY());
/*     */       } else {
/* 243 */         trn.set(getMountOffsetX(), invertHeight ? -getMountOffsetH() : getMountOffsetH(), getMountOffsetY());
/* 244 */       }  rot.rotate(trn, trn);
/*     */       
/* 246 */       tform.translation.addLocal(trn);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean shouldCalculateOffset(CreatureCellRenderable renderable, CreatureCellRenderable carrierCreature) {
/* 253 */     if (!hasCarrierCreatureMountJoint()) {
/*     */       
/* 255 */       boolean resetMount = tryReAttachModelToMount(renderable, carrierCreature);
/* 256 */       if (!resetMount) {
/*     */         
/* 258 */         setMountOffsetX(0.0F);
/* 259 */         setMountOffsetH(0.0F);
/* 260 */         setMountOffsetY(0.0F);
/*     */         
/* 262 */         setMountRotationX(0.0F);
/* 263 */         setMountRotationY(0.0F);
/* 264 */         setMountRotationZ(0.0F);
/* 265 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 269 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean tryReAttachModelToMount(CreatureCellRenderable creatureCell, CreatureCellRenderable carrierCreature) {
/* 275 */     if (getTryReattachModel() && carrierCreature != null)
/*     */     {
/* 277 */       if (carrierCreature.getModelWrapper() != null && carrierCreature.getModelWrapper().isLoaded()) {
/*     */         
/* 279 */         if (carrierCreature.getModelWrapper().getModelData() instanceof AbstractColladaModelData)
/*     */         {
/* 281 */           if (carrierCreature.getModelWrapper().getModelData().hasNull(getMountPlace())) {
/*     */             
/* 283 */             creatureCell.offsets[0] = 0.0F;
/* 284 */             creatureCell.offsets[1] = 0.0F;
/* 285 */             creatureCell.offsets[2] = 0.0F;
/* 286 */             setHasCarrierCreatureMountJoint(true);
/* 287 */             setTryReattachModel(false);
/* 288 */             creatureCell.positionSet = true;
/*     */             
/* 290 */             creatureCell.interTickPos[0].setValue(carrierCreature.getX());
/* 291 */             creatureCell.interTickPos[1].setValue(carrierCreature.getY());
/* 292 */             creatureCell.interTickPos[2].setValue(carrierCreature.getH());
/* 293 */             creatureCell.interTickOffset[0].setValue(0.0F);
/* 294 */             creatureCell.interTickOffset[1].setValue(0.0F);
/* 295 */             creatureCell.interTickOffset[2].setValue(0.0F);
/* 296 */             creatureCell.setRenderPos(0.0F);
/*     */             
/* 298 */             return true;
/*     */           } 
/*     */         }
/* 301 */         setTryReattachModel(false);
/*     */       } 
/*     */     }
/*     */     
/* 305 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean tryReAttachModelToMount(World world, PlayerBodyRenderable playerBody, CreatureCellRenderable carrierCreature) {
/* 315 */     if (getTryReattachModel())
/*     */     {
/* 317 */       if (carrierCreature.getModelWrapper().isLoaded()) {
/*     */         
/* 319 */         if (carrierCreature.getModelWrapper().getModelData() instanceof AbstractColladaModelData)
/*     */         {
/* 321 */           if (carrierCreature.getModelWrapper().getModelData().hasNull(getMountPlace())) {
/*     */             
/* 323 */             if (!this.useOnlyHeight)
/*     */             {
/* 325 */               world.getPlayer().resetOffset();
/*     */             }
/*     */             
/* 328 */             setHasCarrierCreatureMountJoint(true);
/* 329 */             setTryReattachModel(false);
/*     */             
/* 331 */             return true;
/*     */           } 
/*     */         }
/* 334 */         setTryReattachModel(false);
/*     */       } 
/*     */     }
/*     */     
/* 338 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHasCarrierCreatureMountJoint(boolean hasCarrierCreatureMountJoint) {
/* 343 */     this.hasCarrierCreatureMountJoint = hasCarrierCreatureMountJoint;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasCarrierCreatureMountJoint() {
/* 348 */     return this.hasCarrierCreatureMountJoint;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector getCreatureMountJointPosition() {
/* 353 */     return this.creatureMountJointPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountPlace(String mountPlace) {
/* 358 */     this.mountPlace = mountPlace;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMountPlace() {
/* 363 */     return this.mountPlace;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountOffsetX(float mountOffsetX) {
/* 368 */     this.mountOffsetX = mountOffsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetX() {
/* 373 */     return this.mountOffsetX;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountOffsetH(float mountOffsetH) {
/* 378 */     this.mountOffsetH = mountOffsetH;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetH() {
/* 383 */     return this.mountOffsetH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountOffsetY(float mountOffsetY) {
/* 388 */     this.mountOffsetY = mountOffsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetY() {
/* 393 */     return this.mountOffsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetXOriginal() {
/* 398 */     return this.mountOffsetXOriginal;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetHOriginal() {
/* 403 */     return this.mountOffsetHOriginal;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountOffsetYOriginal() {
/* 408 */     return this.mountOffsetYOriginal;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountRotationX(float mountRotX) {
/* 413 */     this.mountRotX = mountRotX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountRotationX() {
/* 418 */     return this.mountRotX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountJointRotationOffset() {
/* 423 */     return this.mountJointRotationOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountRotationY(float mountRotY) {
/* 428 */     this.mountRotY = mountRotY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountRotationY() {
/* 433 */     return this.mountRotY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountRotationZ(float mountRotZ) {
/* 438 */     this.mountRotZ = mountRotZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMountRotationZ() {
/* 443 */     return this.mountRotZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTryReattachModel(boolean tryReattachModel) {
/* 448 */     this.tryReattachModel = tryReattachModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getTryReattachModel() {
/* 453 */     return this.tryReattachModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isStanding() {
/* 458 */     return this.isStanding;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUseOnlyHeight(boolean useOnlyHeight) {
/* 463 */     this.useOnlyHeight = useOnlyHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeightOffsetFromServer(float heightOffsetFromServer) {
/* 468 */     this.heightOffsetFromServer = heightOffsetFromServer;
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 473 */     this.mountPlace = "";
/* 474 */     this.mountOffsetX = 0.0F;
/* 475 */     this.mountOffsetH = 0.0F;
/* 476 */     this.mountOffsetY = 0.0F;
/*     */     
/* 478 */     this.mountRotX = 0.0F;
/* 479 */     this.mountRotY = 0.0F;
/* 480 */     this.mountRotZ = 0.0F;
/* 481 */     this.mountJointRotationOffset = 0.0F;
/*     */     
/* 483 */     this.hitchOffset.set(0.0F, 0.0F, 0.0F);
/* 484 */     this.hasCarrierCreatureMountJoint = false;
/* 485 */     this.isStanding = false;
/* 486 */     this.checkMountProperties = true;
/*     */     
/* 488 */     this.useOnlyHeight = false;
/* 489 */     this.heightOffsetFromServer = 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\MountOffsets.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */