/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.CreatureConditionsXml;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.GroundItemData;
/*     */ import com.wurmonline.client.renderer.ItemColorsXml;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.renderer.gui.text.TextQuad;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector2f;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import com.wurmonline.shared.util.MaterialUtilities;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GroundItemCellRenderable
/*     */   extends StaticModelRenderable
/*     */ {
/*     */   private final GroundItemData item;
/*  86 */   private short itemStateId = -1;
/*     */ 
/*     */   
/*     */   private List<TextQuad> attachedTextQuads;
/*     */   
/*  91 */   private WaystoneData markerData = null;
/*     */   
/*     */   private boolean wantsGameTicks = false;
/*  94 */   List<SubPickableUnit> subPickableUnitList = null;
/*     */   
/*     */   private boolean doAnimTick = true;
/*     */   
/*  98 */   private float lastYaw = Float.MAX_VALUE;
/*  99 */   private float lastPitch = Float.MAX_VALUE;
/* 100 */   private float lastRoll = Float.MAX_VALUE;
/*     */   
/* 102 */   private final Transform renderTransform = new Transform();
/* 103 */   private final Quaternion rotQuat = new Quaternion();
/* 104 */   private final Matrix renderModel = new Matrix();
/* 105 */   private final Matrix worldModel = new Matrix();
/* 106 */   private final Matrix tempModel = new Matrix();
/* 107 */   private final RenderState renderState = new RenderState();
/* 108 */   private final RenderState renderStateShadow = new RenderState();
/* 109 */   private final RenderState renderStatePick = new RenderState();
/* 110 */   private final Color renderColor = new Color();
/*     */   
/*     */   private Color secondaryColor;
/*     */   
/*     */   private Color materialColor;
/*     */   private GroundItemCellRenderable parentRenderable;
/* 116 */   private List<GroundItemCellRenderable> children = new ArrayList<>();
/* 117 */   private Vector3f actualPos = new Vector3f();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GroundItemCellRenderable(GroundItemData item) {
/* 123 */     super(item.getModelName(), item.getX(), item.getH(), item.getY(), item.getRot(), item.getLayer(), item.getScale());
/* 124 */     this.item = item;
/*     */ 
/*     */ 
/*     */     
/* 128 */     createAttachedTexts();
/* 129 */     if (item.getModelName().toString().contains("model.road.waystone")) {
/*     */       
/* 131 */       this.markerData = new WaystoneData(this);
/* 132 */       this.wantsGameTicks = true;
/*     */     } 
/*     */     
/* 135 */     if (item.getModelName().toString().contains("sign.large") || item
/* 136 */       .getModelName().toString().contains("sign.small") || 
/* 137 */       getModelWrapper().hasAnimation() || getModelWrapper().useWindAsRotation())
/*     */     {
/* 139 */       this.wantsGameTicks = true;
/*     */     }
/*     */     
/* 142 */     String name = item.getModelName().toString();
/*     */     
/* 144 */     if (item.getCMod() == 0) {
/* 145 */       this.materialColor = ItemColorsXml.findItemColor(name);
/*     */     } else {
/* 147 */       this.materialColor = CreatureConditionsXml.findConditionColor((byte)item.getCMod());
/*     */     } 
/* 149 */     updateModelMatrix();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWantsGameTicks(boolean ticks) {
/* 154 */     this.wantsGameTicks = ticks;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean wantsGameTicks() {
/* 160 */     return this.wantsGameTicks;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void animTick() {
/* 166 */     if (this.doAnimTick) {
/*     */       
/* 168 */       if (this.model.isCollada())
/*     */       {
/* 170 */         applyAnim();
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 178 */       this.doAnimTick = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 186 */     if (this.markerData != null) {
/* 187 */       this.markerData.update();
/*     */     }
/* 189 */     updateAttachedTexts();
/*     */ 
/*     */ 
/*     */     
/* 193 */     if (this.model.hasAnimation()) {
/* 194 */       setVolumeFromModel();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/* 200 */     super.prepareRender();
/* 201 */     if (this.model != null && this.model.getModelData() != null)
/*     */     {
/* 203 */       if (this.model.getModelData().useWindAsRotation()) {
/* 204 */         setRotationAfterWind();
/*     */       }
/*     */     }
/* 207 */     if (isTransparent()) {
/*     */       
/* 209 */       this.renderColor.set(1.0F, 1.0F, 1.0F, 1.0F - getTransparencyAlpha());
/* 210 */       if (getTransparencyType() == 1) {
/* 211 */         this.renderState.blendmode = Primitive.BlendMode.ALPHAADD;
/*     */       } else {
/* 213 */         this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 214 */       }  this.renderState.depthwrite = false;
/*     */     }
/*     */     else {
/*     */       
/* 218 */       this.renderColor.set(1.0F, 1.0F, 1.0F, 1.0F);
/* 219 */       this.renderState.blendmode = Primitive.BlendMode.OPAQUE;
/* 220 */       this.renderState.depthwrite = true;
/*     */     } 
/*     */     
/* 223 */     if (this.lastYaw != this.yaw || this.lastPitch != this.pitch || this.lastRoll != this.roll) {
/*     */       
/* 225 */       updateModelMatrix();
/* 226 */       this.lastYaw = this.yaw; this.lastPitch = this.pitch; this.lastRoll = this.roll;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateModelMatrix() {
/* 232 */     if (this.parentRenderable != null) {
/*     */       
/* 234 */       this.pitch = 0.0F;
/* 235 */       this.roll = 0.0F;
/*     */     } 
/*     */     
/* 238 */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(this.yaw), 0.0F);
/* 239 */     if (this.pitch != 0.0F) {
/*     */       
/* 241 */       this.rotQuat.fromAngles((float)Math.toRadians(this.pitch), 0.0F, 0.0F);
/* 242 */       this.renderTransform.rotation.mult(this.rotQuat);
/*     */     } 
/* 244 */     if (this.roll != 0.0F) {
/*     */       
/* 246 */       this.rotQuat.fromAngles(0.0F, 0.0F, (float)Math.toRadians(this.roll));
/* 247 */       this.renderTransform.rotation.mult(this.rotQuat);
/*     */     } 
/*     */     
/* 250 */     if (this.parentRenderable != null) {
/* 251 */       this.renderTransform.translation.set(this.x, this.h, this.y);
/*     */     } else {
/* 253 */       this.renderTransform.translation.set(this.x - world.getRenderOriginX(), this.h, this.y - world.getRenderOriginY());
/*     */     } 
/* 255 */     this.renderModel.fromTransformAndScale(this.renderTransform, this.scale + getOffsetScale());
/*     */     
/* 257 */     this.renderTransform.translation.set(this.x, this.h, this.y);
/* 258 */     this.worldModel.fromTransformAndScale(this.renderTransform, this.scale + getOffsetScale());
/*     */     
/* 260 */     if (this.parentRenderable != null) {
/*     */       
/* 262 */       Matrix.mult(this.parentRenderable.getModelMatrix(), this.renderModel, this.tempModel);
/* 263 */       this.renderModel.set(this.tempModel);
/* 264 */       Matrix.mult(this.parentRenderable.getWorldModelMatrix(), this.renderModel, this.tempModel);
/* 265 */       this.worldModel.set(this.tempModel);
/*     */       
/* 267 */       setVolumeFromModel();
/*     */       
/* 269 */       this.actualPos.set(this.x, this.h, this.y);
/* 270 */       this.parentRenderable.getWorldModelMatrix().transformInPlace(this.actualPos);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isVisible(Frustum frustum) {
/* 277 */     return super.isVisible(frustum);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getModelMatrix() {
/* 282 */     return this.renderModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getWorldModelMatrix() {
/* 287 */     return this.worldModel;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {
/* 293 */     if (this.subPickableUnitList != null)
/*     */     {
/* 295 */       for (SubPickableUnit subunit : this.subPickableUnitList) {
/* 296 */         subunit.preparePick();
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   public void createAttachedTexts() {
/* 302 */     this.attachedTextQuads = new ArrayList<>();
/* 303 */     if (!TextQuad.isSupported()) {
/*     */       return;
/*     */     }
/* 306 */     if (this.item.getModelName().toString().contains("sign.large")) {
/*     */       
/* 308 */       TextQuad textQuad = new TextQuad(this.item.getDescription(), TextFont.getSignText(), new Vector2f(1.0F, 0.6F), new Vector3f(0.02F, 1.65F, 0.042F));
/* 309 */       this.attachedTextQuads.add(textQuad);
/*     */     }
/* 311 */     else if (this.item.getModelName().toString().contains("sign.small")) {
/*     */       
/* 313 */       TextQuad textQuad = new TextQuad(this.item.getDescription(), TextFont.getSignText(), new Vector2f(0.8F, 0.35F), new Vector3f(0.02F, 1.1F, 0.042F));
/* 314 */       this.attachedTextQuads.add(textQuad);
/*     */     }
/* 316 */     else if (this.item.getModelName().toString().contains("model.road.waystone")) {
/*     */       
/* 318 */       for (int i = 0; i < 8; i++) {
/*     */         
/* 320 */         float angle = (i * 45);
/* 321 */         TextQuad textFront = new TextQuad("", TextFont.getSignText(), new Vector2f(0.5F, 0.2F), new Vector3f(0.28F, 1.85F, 0.015F), new Vector3f(0.0F, 90.0F - angle, 0.0F));
/* 322 */         TextQuad textBack = new TextQuad("", TextFont.getSignText(), new Vector2f(0.5F, 0.2F), new Vector3f(-0.28F, 1.85F, 0.015F), new Vector3f(0.0F, 270.0F - angle, 0.0F));
/* 323 */         this.attachedTextQuads.add(textFront);
/* 324 */         this.attachedTextQuads.add(textBack);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAttachedTexts() {
/* 331 */     if (!TextQuad.isSupported() || this.attachedTextQuads.size() == 0) {
/*     */       return;
/*     */     }
/* 334 */     if (this.item.getModelName().toString().contains("sign.large")) {
/*     */       
/* 336 */       ((TextQuad)this.attachedTextQuads.get(0)).setText(this.item.getDescription());
/*     */     }
/* 338 */     else if (this.item.getModelName().toString().contains("sign.small")) {
/*     */       
/* 340 */       ((TextQuad)this.attachedTextQuads.get(0)).setText(this.item.getDescription());
/*     */     }
/* 342 */     else if (this.item.getModelName().toString().contains("model.road.waystone")) {
/*     */       
/* 344 */       for (int i = 0; i < 8; i++) {
/*     */         
/* 346 */         String pointerText = "";
/* 347 */         if (this.markerData.getRedGem(i)) {
/*     */ 
/*     */           
/* 350 */           pointerText = "Under Construction";
/*     */         }
/* 352 */         else if (this.markerData.getGreenGem(i)) {
/*     */           
/* 354 */           String villageName = this.markerData.getVillage(i);
/* 355 */           int distance = this.markerData.getDistance(i);
/* 356 */           if (!villageName.equals("")) {
/* 357 */             pointerText = villageName + " (" + distance + ")";
/*     */           } else {
/* 359 */             pointerText = "Unknown";
/*     */           } 
/* 361 */         }  ((TextQuad)this.attachedTextQuads.get(i * 2)).setText(pointerText);
/* 362 */         ((TextQuad)this.attachedTextQuads.get(i * 2 + 1)).setText(pointerText);
/*     */       } 
/*     */     } 
/*     */     
/* 366 */     for (TextQuad textQuad : this.attachedTextQuads) {
/*     */       
/* 368 */       textQuad.setOrigin(this.x - world.getRenderOriginX(), this.h, this.y - world.getRenderOriginY(), this.roll, this.yaw, this.pitch);
/* 369 */       textQuad.tick();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPaint(float r, float g, float b, float a, int paintType) {
/* 375 */     if (paintType == 1) {
/* 376 */       this.secondaryColor = new Color(r, g, b, a);
/*     */     } else {
/* 378 */       this.item.setPaint(r, g, b, a);
/* 379 */     }  updated();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final AnimationData getAnimation(String name) {
/* 385 */     if (getModelWrapper() != null)
/* 386 */       return getModelWrapper().getAnimation(name); 
/* 387 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 393 */     calculateCurrentLOD(this.model);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 401 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 403 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 404 */       if (getApproximateDiameter() / getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 413 */     if (this.model.isLoaded()) {
/*     */       
/* 415 */       this.doAnimTick = true;
/*     */ 
/*     */       
/* 418 */       Color actualMaterialColor = hasColor() ? Color.ONE : this.materialColor;
/* 419 */       this.model.render(queue, this.renderModel, getRenderColor(), getGlowColor(), this.secondaryColor, actualMaterialColor, this.renderState, ModelRenderMode.RENDER_NORMAL, getRarity(), 0.0F, this.currentLod);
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
/*     */   public void renderTransparent(Queue queue) {
/* 431 */     for (int i = 0; i < this.attachedTextQuads.size(); i++)
/*     */     {
/* 433 */       ((TextQuad)this.attachedTextQuads.get(i)).render(queue);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPlacing(Queue queue) {
/* 440 */     calculateCurrentLOD(this.model);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 448 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 450 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 451 */       if (getApproximateDiameter() / getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 460 */     if (this.model.isLoaded()) {
/*     */       
/* 462 */       this.doAnimTick = true;
/* 463 */       this.model.render(queue, this.renderModel, null, null, null, null, this.renderState, ModelRenderMode.RENDER_WORLD_NORMALS, getRarity(), 0.0F, this.currentLod);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void pick(Queue queue, boolean rough) {
/* 474 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 476 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 477 */       if (getApproximateDiameter() / getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 483 */     if (world.getWorldRenderer().getItemPlacer().isActive() && getParent() != null) {
/*     */       return;
/*     */     }
/* 486 */     if (this.model.isLoaded())
/*     */     {
/* 488 */       if (rough) {
/* 489 */         this.model.renderPickingBounds(queue, this.renderModel, true);
/*     */       } else {
/* 491 */         this.model.render(queue, this.renderModel, ColorPicker.colorCurrent(), null, null, null, this.renderStatePick, ModelRenderMode.RENDER_SOLID, 0, 0.0F, this.currentLod);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 502 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 504 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 505 */       if (getApproximateDiameter() / getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 511 */     if (this.model.isLoaded()) {
/* 512 */       this.model.render(queue, this.renderModel, color, null, null, null, state, ModelRenderMode.RENDER_SOLID, 0, 0.0F, this.currentLod);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void renderShadow(Queue queue) {
/* 522 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 524 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 525 */       if (getApproximateDiameter() / getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 531 */     if (this.model.isLoaded())
/*     */     {
/* 533 */       this.model.render(queue, this.renderModel, null, null, null, null, this.renderStateShadow, ModelRenderMode.RENDER_SHADOW, 0, 0.0F, this.currentLod);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasColor() {
/* 539 */     return (this.item.getColor() != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getRarity() {
/* 545 */     return this.item.getRarity();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 552 */     int offset = this.item.getName().startsWith("\"") ? 1 : 0;
/*     */ 
/*     */     
/* 555 */     if (this.item.getRarity() > 0) {
/* 556 */       offset += this.item.getName().split(" ")[0].length() + 2;
/*     */     }
/* 558 */     if (this.item.getModelName().toString().contains("model.planter.")) {
/*     */ 
/*     */       
/* 561 */       int io = this.item.getModelName().toString().indexOf('.', 14);
/* 562 */       if (io > -1) {
/*     */         
/* 564 */         String type = this.item.getModelName().toString().substring(14, io);
/* 565 */         float skill = world.getPlayer().getSkillSet().getSkillValue("gardening");
/* 566 */         float dist = getDistance() / 4.0F;
/* 567 */         String show = "";
/* 568 */         if ((dist + 1.0F) * 15.0F < skill)
/*     */         {
/* 570 */           show = " [" + type + "]";
/*     */         }
/* 572 */         String desc = this.item.getDescription();
/* 573 */         if (desc.length() > 0)
/* 574 */           return this.item.getName() + show + " (" + desc + ")"; 
/* 575 */         return this.item.getName() + show;
/*     */       } 
/*     */     } 
/* 578 */     if (this.item.getModelName().toString().contains("model.decoration.trellis.")) {
/*     */       
/* 580 */       float skill = world.getPlayer().getSkillSet().getSkillValue("forestry");
/* 581 */       float dist = getDistance() / 4.0F;
/* 582 */       String show = "";
/* 583 */       if (this.item.getModelName().toString().contains(".harvestable.") && (dist + 1.0F) * 15.0F < skill)
/*     */       {
/* 585 */         show = " [harvestable]";
/*     */       }
/* 587 */       if (this.item.getDescription().length() > 0)
/* 588 */         return this.item.getName() + show + " (" + this.item.getDescription() + ")"; 
/* 589 */       return this.item.getName() + show;
/*     */     } 
/*     */     
/* 592 */     if (this.item.getDescription().length() > 0 && 
/* 593 */       !this.item.getName().regionMatches(offset, this.item.getDescription(), 0, this.item.getDescription().length()))
/*     */     {
/* 595 */       return this.item.getName() + " (" + this.item.getDescription() + ")";
/*     */     }
/* 597 */     return this.item.getName();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 603 */     if (!this.item.getHoverText().isEmpty())
/*     */     {
/* 605 */       pd.addText(this.item.getHoverText());
/*     */     }
/* 607 */     pd.addDevText(this.item.getModelName().toString(), world.getServerConnection().isDev());
/* 608 */     pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev());
/* 609 */     addTexturepathToDevText(pd);
/* 610 */     byte materialId = this.item.getMaterialId();
/* 611 */     pd.addDevText(MaterialUtilities.getMaterialString(materialId) + " (" + materialId + ")");
/* 612 */     pd.addDevText("LOD: " + this.currentLod);
/* 613 */     pd.addDevText("Yaw(Rot):" + getRot() + " pitch:" + getPitch() + " roll:" + getRoll(), world.getServerConnection().isDev());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private float getDistance() {
/* 619 */     float distX = Math.abs(world.getPlayerPosX() - this.item.getX());
/* 620 */     float distY = Math.abs(world.getPlayerPosY() - this.item.getY());
/*     */     
/* 622 */     return Math.max(distX, distY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rename(String name, String modelName, byte materialId, String lDesc, short iconId, byte rarity) {
/* 628 */     this.item.rename(name, modelName, materialId);
/* 629 */     this.item.setIconId(iconId);
/* 630 */     this.item.setDescription(lDesc);
/* 631 */     this.item.setRarity(rarity);
/* 632 */     changeModel(this.item.getModelName());
/*     */     
/* 634 */     updateAttachedTexts();
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeModelName(String modelName) {
/* 639 */     this.item.setModelName(modelName);
/* 640 */     changeModel(this.item.getModelName());
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getRenderColor() {
/* 645 */     if (this.item.getColor() == null) {
/* 646 */       return Color.ONE;
/*     */     }
/* 648 */     Color col = this.item.getColor();
/* 649 */     float r = col.r;
/* 650 */     float g = col.g;
/* 651 */     float b = col.b;
/* 652 */     float a = col.a;
/*     */     
/* 654 */     if (r == g && r == b) {
/*     */       
/* 656 */       float aa = a * 0.7F;
/* 657 */       return new Color(r * aa + (1.0F - aa) * 0.5F, g * aa + (1.0F - aa) * 0.5F, b * aa + (1.0F - aa) * 0.5F, 1.0F);
/*     */     } 
/*     */ 
/*     */     
/* 661 */     float aFactor = ((1.0F - a) * 0.39F + 0.11F) * 2.0F;
/* 662 */     return new Color(r + aFactor, g + aFactor, b + aFactor, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 669 */     return this.item.getId();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLayer() {
/* 675 */     return this.item.getLayer();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getXPos() {
/* 681 */     return (this.parentRenderable == null) ? this.x : this.actualPos.x;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getYPos() {
/* 687 */     return (this.parentRenderable == null) ? this.y : this.actualPos.z;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHPos() {
/* 693 */     return (this.parentRenderable == null) ? this.h : this.actualPos.y;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotation(float rotation) {
/* 699 */     if (this.yaw != rotation && this.item.getRot() != rotation) {
/*     */       
/* 701 */       this.item.setRot(rotation);
/* 702 */       this.yaw = rotation;
/* 703 */       updated();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationAfterWind() {
/* 710 */     this.yaw = -(world.getWeather()).windDir;
/* 711 */     updated();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setState(short newStateId) {
/* 722 */     this.itemStateId = newStateId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 728 */     return ((targetMask & 0x200) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 734 */     return this.subPickableUnitList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updated() {
/* 740 */     super.updated();
/*     */     
/* 742 */     updateModelMatrix();
/*     */     
/* 744 */     updateAttachedTexts();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removed(boolean removeEffects) {
/* 750 */     super.removed(removeEffects);
/*     */     
/* 752 */     for (int i = 0; i < this.attachedTextQuads.size(); i++)
/*     */     {
/* 754 */       ((TextQuad)this.attachedTextQuads.get(i)).unload();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 761 */     return (Texture)IconLoader.getIcon(Short.valueOf(this.item.getIconId()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 767 */     return this.item.getIconId();
/*     */   }
/*     */ 
/*     */   
/*     */   public void animationFinished() {
/* 772 */     if (this.item.getModelName().toString().contains(".animatedfalling"))
/*     */     {
/* 774 */       changeModelName(this.item.getModelName().toString().replace(".animatedfalling", ""));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public WaystoneData getWaystoneData() {
/* 780 */     return this.markerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWaystoneData(WaystoneData data) {
/* 785 */     this.markerData = data;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCell(Cell cell) {
/* 791 */     super.setCell(cell);
/*     */     
/* 793 */     if (cell == null) {
/*     */       return;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlaceOn() {
/* 800 */     return (this.item.getPlaceable() == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateParent() {
/* 805 */     if (this.item.getParent() != -10L && this.parentRenderable == null) {
/*     */       
/* 807 */       this.parentRenderable = world.getServerConnection().getServerConnectionListener().findGroundItem(this.item.getParent());
/*     */       
/* 809 */       if (this.parentRenderable == null) {
/*     */         return;
/*     */       }
/* 812 */       this.actualPos.set(this.parentRenderable.getXPos(), this.parentRenderable.getHPos(), this.parentRenderable.getYPos());
/*     */       
/* 814 */       if (!this.parentRenderable.children.contains(this)) {
/* 815 */         this.parentRenderable.children.add(this);
/*     */       }
/*     */     } 
/* 818 */     setVolumeFromModel();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GroundItemCellRenderable getParent() {
/* 824 */     return this.parentRenderable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getParentId() {
/* 829 */     return this.item.getParent();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setParent(GroundItemCellRenderable rend) {
/* 834 */     this.parentRenderable = rend;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\GroundItemCellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */