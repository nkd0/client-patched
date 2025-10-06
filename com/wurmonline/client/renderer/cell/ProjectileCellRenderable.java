/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProjectileCellRenderable
/*     */   extends MobileModelRenderable
/*     */ {
/*     */   private String name;
/*     */   private boolean attachedToPlayer;
/*     */   private float offsetToPlayerX;
/*     */   private float offsetToPlayerY;
/*     */   private float offsetToPlayerH;
/*     */   private float oldRotation;
/*     */   private float rotate;
/*     */   
/*     */   public ProjectileCellRenderable(String name, SecureStrings modelName, float x, float h, float y, float rot, int layer) {
/*  27 */     super(modelName, x, h, y, rot, layer);
/*  28 */     this.name = name;
/*  29 */     this.attachedToPlayer = false;
/*  30 */     this.rotate = rot;
/*  31 */     this.oldRotation = rot;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/*  43 */     if (this.attachedToPlayer) {
/*     */       
/*  45 */       float newRotation = world.getPlayerRotX() - this.oldRotation;
/*  46 */       this.rotate += -newRotation;
/*  47 */       setYawRotation(this.rotate);
/*     */       
/*  49 */       setPosition(world.getPlayerPosX() + this.offsetToPlayerX, world.getPlayerPosY() + this.offsetToPlayerY, world.getPlayerPosH() + this.offsetToPlayerH);
/*     */     } 
/*     */ 
/*     */     
/*  53 */     super.render(queue);
/*     */     
/*  55 */     if (this.attachedToPlayer)
/*     */     {
/*  57 */       this.oldRotation = world.getPlayerRotX();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/*  65 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/*  71 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float xPosition, float yPosition, float hPosition) {
/*  76 */     setPos(xPosition, hPosition, yPosition);
/*  77 */     setX(xPosition);
/*  78 */     setH(hPosition);
/*  79 */     setY(yPosition);
/*  80 */     updatePos();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setYawRotation(float rotation) {
/*  85 */     setRot(rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPitchRotation(float rotation) {
/*  90 */     setPitch(rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRollRotation(float rotation) {
/*  95 */     setRoll(rotation);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttachedToPlayer(boolean attachedToPlayer, float offsetToPlayerX, float offsetToPlayerY, float offsetToPlayerH, float rotate) {
/* 101 */     this.attachedToPlayer = attachedToPlayer;
/* 102 */     this.offsetToPlayerX = offsetToPlayerX;
/* 103 */     this.offsetToPlayerY = offsetToPlayerY;
/* 104 */     this.offsetToPlayerH = offsetToPlayerH;
/* 105 */     this.rotate = rotate;
/* 106 */     this.oldRotation = world.getPlayerRotX();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String animationName) {
/* 121 */     if (getModelWrapper() != null)
/* 122 */       return getModelWrapper().getAnimation(animationName); 
/* 123 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getFinalHPos() {
/* 129 */     return getHPos();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderAttachedNulls(Queue queue) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 142 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 149 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 155 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\ProjectileCellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */