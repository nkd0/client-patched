/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.util.Random;
/*     */ import javax.vecmath.Vector2f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ public class ArrowProjectile extends Effect {
/*     */   private float xPosition;
/*     */   private float yPosition;
/*     */   private float hPosition;
/*     */   private final float endPosX;
/*     */   private final float endPosY;
/*     */   private final float endPosH;
/*     */   private final Vector3f velocity;
/*     */   private final float hitOffset;
/*     */   private final ProjectileCellRenderable model;
/*     */   private final long targetId;
/*     */   private final CellRenderable target;
/*     */   private float speed;
/*     */   private float rotate;
/*     */   private float pitchRotation;
/*     */   private Vector3f oldTargetPosition;
/*     */   private float oldTargetRotation;
/*     */   private float targetPositionXOffset;
/*     */   private float targetPositionYOffset;
/*     */   private float targetPositionHOffset;
/*     */   private boolean done;
/*     */   private float alpha;
/*     */   private float alphaTime;
/*     */   private float alphaTotalTime;
/*     */   private boolean once;
/*     */   private final boolean isCreature;
/*     */   private final float gravity = 0.04F;
/*     */   private float hVelocity;
/*     */   private boolean flyingInArc;
/*     */   private String nullString;
/*     */   private boolean attachToColladaModel;
/*     */   
/*     */   public boolean gameTick() {
/*     */     Vector3f currentTarget;
/*     */     if (this.target != null) {
/*     */       currentTarget = new Vector3f(this.target.getXPos() + this.targetPositionXOffset, this.target.getYPos() + this.targetPositionYOffset, this.target.getHPos() + this.targetPositionHOffset);
/*     */     } else {
/*     */       currentTarget = new Vector3f(this.endPosX, this.endPosY, this.endPosH + this.targetPositionHOffset);
/*     */     } 
/*     */     Vector3f metersLeft = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */     currentTarget.x -= this.xPosition;
/*     */     currentTarget.y -= this.yPosition;
/*     */     float metersLeftLength = metersLeft.length();
/*     */     if (metersLeftLength > this.hitOffset && !this.done) {
/*     */       calculatePosition(currentTarget);
/*     */     } else if (this.target != null) {
/*     */       this.done = true;
/*     */     } else {
/*     */       getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/*     */       return false;
/*     */     } 
/*     */     if (this.flyingInArc)
/*     */       calculatePitchRotation(); 
/*     */     if (!this.done) {
/*     */       updateArrowInAir(currentTarget);
/*     */     } else if (!updateArrowOnTarget()) {
/*     */       return false;
/*     */     } 
/*     */     if (this.target != null)
/*     */       if (this.targetId == -1L) {
/*     */         this.oldTargetRotation = getWorld().getPlayerRotX();
/*     */       } else {
/*     */         this.oldTargetRotation = this.target.getRot();
/*     */       }  
/*     */     return true;
/*     */   }
/*     */   
/*  78 */   public ArrowProjectile(World world, SecureStrings modelName, float startX, float startH, float startY, float rot, float endPosX, float endPosY, float endPosH, CellRenderable target, long targetId, int layer, float totalTimeInAir, boolean isCreature, CellRenderable source) { super(world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Vector3f vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     this.done = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     this.once = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     this.gravity = 0.04F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     this.flyingInArc = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     this.nullString = "Root";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 455 */     this.attachToColladaModel = true; this.xPosition = startX; this.yPosition = startY; this.hPosition = startH + 1.3F; this.endPosX = endPosX; this.endPosY = endPosY; this.endPosH = world.getNearTerrainBuffer().getInterpolatedHeight(endPosX, endPosY); this.hitOffset = 1.0F; this.target = target; this.targetId = targetId; this.speed = 1.0F; this.targetPositionXOffset = 0.0F; this.targetPositionYOffset = 0.0F; this.targetPositionHOffset = 0.0F; this.done = false; this.alpha = 0.0F; this.alphaTime = 0.0F; this.oldTargetRotation = 0.0F; this.rotate = -rot; this.isCreature = isCreature; this.velocity = new Vector3f(); if (source != null) { if (source instanceof com.wurmonline.client.renderer.cell.GroundItemCellRenderable) this.rotate = -rot + 180.0F;  Vector offsetNonRotated = getOffset(source); Vector3f offset = rotate(source.getRot(), new Vector2f(0.0F, 0.0F), new Vector2f(offsetNonRotated.vector[0], offsetNonRotated.vector[2])); offset.z = offsetNonRotated.vector[1]; this.xPosition = startX + offset.x; this.yPosition = startY + offset.y; this.hPosition = startH + offset.z; }  float length = 0.0F; if (target != null && target.getModelWrapper() != null) { if (target.getModelWrapper().isCollada()) { Random random = new Random(); int pos = random.nextInt(8); if (pos == 0) { this.nullString = "Head"; } else if (pos == 1) { this.nullString = "Spine"; } else if (pos == 2) { this.nullString = "LeftArm"; } else if (pos == 3) { this.nullString = "RightUpLeg"; } else if (pos == 4) { this.nullString = "LeftUpLeg"; } else if (pos == 5) { this.nullString = "LeftShoulder"; } else if (pos == 6) { this.nullString = "RightShoulder"; } else { this.nullString = "Root"; }  if (!target.getModelWrapper().getModelData().hasNull(this.nullString))
/*     */           this.nullString = "Root";  Vector t = target.getModelWrapper().getModelData().getNullOffset(this.nullString, new Vector()); float xScale = 1.0F; float hScale = 1.0F; float yScale = 1.0F; if (target instanceof MobileModelRenderable) { xScale = ((MobileModelRenderable)target).getXScale(); hScale = ((MobileModelRenderable)target).getHScale(); yScale = ((MobileModelRenderable)target).getYScale(); }  this.targetPositionHOffset = t.vector[1] * xScale; this.targetPositionXOffset = t.vector[0] * hScale; this.targetPositionYOffset = t.vector[2] * yScale; } else { this.targetPositionHOffset = 1.3F; this.targetPositionXOffset = 0.0F; this.targetPositionYOffset = 0.0F; }  float r = 0.0F; if (targetId == -1L) { r = (float)Math.toRadians(world.getPlayerRotX()); } else { r = (float)Math.toRadians(-target.getRot()); }  double cos = Math.cos(r); double sin = Math.sin(r); double xx = cos * this.targetPositionXOffset - sin * this.targetPositionYOffset; double zz = cos * this.targetPositionYOffset + sin * this.targetPositionXOffset; this.targetPositionXOffset = (float)xx; this.targetPositionYOffset = (float)zz; if (!isCreature) { Vector2f direction = new Vector2f(target.getXPos() - this.xPosition, target.getYPos() - this.yPosition); direction.normalize(); float x = direction.x; float y = direction.y; if (modelName.toString().contains("model.arrow.shaft")) { x *= 0.5F; y *= 0.5F; } else { x *= 1.0E-4F; y *= 1.0E-4F; }  this.targetPositionXOffset -= x; this.targetPositionYOffset -= y; }  this.oldTargetPosition = new Vector3f(target.getXPos() + this.targetPositionXOffset, target.getYPos() + this.targetPositionYOffset, target.getHPos() + this.targetPositionHOffset); vector = new Vector3f(target.getXPos() - startX, target.getYPos() - startY, target.getHPos() - startH + this.targetPositionHOffset); length = vector.length(); } else { this.oldTargetPosition = new Vector3f(this.endPosX, this.endPosY, this.endPosH + this.targetPositionHOffset); vector = new Vector3f(this.endPosX - startX, this.endPosY - startY, this.endPosH - startH + this.targetPositionHOffset); length = vector.length(); }  if (length > 20.0F) { this.flyingInArc = true; totalTimeInAir *= 0.93F; } else { this.flyingInArc = false; }  float speedPerMillisecond = length / totalTimeInAir; float speedperSecond = speedPerMillisecond * 1000.0F; this.speed = speedperSecond / 24.0F; this.hVelocity = totalTimeInAir / 1000.0F * 24.0F * 0.02F; vector.normalize(); this.hVelocity += vector.z * this.speed; if (modelName.toString().contains("model.arrow.shaft"))
/*     */       this.rotate -= 90.0F;  if (modelName.toString().contains("model.arrow.hunting")) { this.pitchRotation = 90.0F; } else { this.pitchRotation = 80.0F; }  if (!this.flyingInArc)
/* 458 */       this.pitchRotation += calculatePitchRotation(this.oldTargetPosition);  this.model = new ProjectileCellRenderable("Arrow", modelName, this.xPosition, this.hPosition, this.yPosition, this.rotate, layer); this.model.initialize(); this.model.setTransparency(true, 0, this.alpha); this.model.setPitchRotation(this.pitchRotation); world.getCellRenderer().addRenderable((CellRenderable)this.model); if (isCreature) { this.alphaTotalTime = 1000.0F; } else { this.alphaTotalTime = 400.0F; }  } private boolean updateArrowOnTarget() { if (this.target != null && this.target.getModelWrapper() != null)
/*     */     {
/* 460 */       if (this.target.getModelWrapper().isCollada()) {
/*     */         
/* 462 */         if (this.attachToColladaModel)
/*     */         {
/* 464 */           this.attachToColladaModel = false;
/*     */           
/* 466 */           this.target.attachModelToPlayer(this.nullString, (CellRenderable)this.model);
/* 467 */           this.model.setNullRotationOffsetY(this.target.getRot());
/*     */           
/* 469 */           getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 475 */       else if (this.targetId == -1L) {
/*     */         
/* 477 */         this.model.setPosition(getWorld().getPlayerPosX() + this.targetPositionXOffset, 
/* 478 */             getWorld().getPlayerPosY() + this.targetPositionYOffset, 
/* 479 */             getWorld().getPlayerPosH() + this.targetPositionHOffset);
/*     */         
/* 481 */         if (this.once)
/*     */         {
/* 483 */           this.model.setAttachedToPlayer(true, this.targetPositionXOffset, this.targetPositionYOffset, this.targetPositionHOffset, this.rotate);
/*     */ 
/*     */           
/* 486 */           this.once = false;
/*     */         }
/*     */       
/* 489 */       } else if (this.isCreature) {
/*     */         
/* 491 */         this.model.setPosition(this.target.getXPos() + this.targetPositionXOffset, this.target
/* 492 */             .getYPos() + this.targetPositionYOffset, this.target
/* 493 */             .getHPos() + this.targetPositionHOffset);
/*     */         
/* 495 */         float newRotation = this.target.getRot() - this.oldTargetRotation;
/* 496 */         this.rotate += newRotation;
/* 497 */         this.model.setYawRotation(this.rotate);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 502 */         this.model.setPosition(this.target.getXPos() + this.targetPositionXOffset, this.target
/* 503 */             .getYPos() + this.targetPositionYOffset, this.target
/* 504 */             .getHPos() + this.targetPositionHOffset);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 510 */     if (this.alphaTime > this.alphaTotalTime) {
/*     */       
/* 512 */       this.model.setTransparency(true, 0, this.alpha);
/* 513 */       this.alpha += 0.05F;
/*     */       
/* 515 */       if (this.alpha > 1.0F)
/*     */       {
/* 517 */         if (!this.attachToColladaModel) {
/*     */           
/* 519 */           if (this.target != null)
/*     */           {
/* 521 */             this.target.detachModelToPlayer(this.nullString);
/*     */           }
/*     */         }
/*     */         else {
/*     */           
/* 526 */           getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/*     */         } 
/*     */         
/* 529 */         return false;
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 534 */       this.alphaTime++;
/*     */     } 
/*     */     
/* 537 */     return true; } private void calculatePosition(Vector3f currentTarget) { Vector3f force = new Vector3f(0.0F, 0.0F, 0.0F); Vector3f desired = new Vector3f(0.0F, 0.0F, 0.0F); Vector3f targetToProjectilePositionLenght = new Vector3f(0.0F, 0.0F, 0.0F); currentTarget.x -= this.xPosition; currentTarget.y -= this.yPosition; currentTarget.z -= this.hPosition; float targetPositionLenght = targetToProjectilePositionLenght.length(); desired.x = targetToProjectilePositionLenght.x / targetPositionLenght * this.speed; desired.y = targetToProjectilePositionLenght.y / targetPositionLenght * this.speed; desired.x -= this.velocity.x; desired.y -= this.velocity.y; this.velocity.x += force.x; this.velocity.y += force.y; this.xPosition += this.velocity.x; this.yPosition += this.velocity.y; if (this.flyingInArc) { this.hVelocity -= 0.04F; this.hPosition += this.hVelocity; } else { desired.z = targetToProjectilePositionLenght.z / targetPositionLenght * this.speed; desired.z -= this.velocity.z; this.velocity.z += force.z; this.hPosition += this.velocity.z; }
/*     */      }
/*     */   private void updateArrowInAir(Vector3f currentTarget) { this.rotate = calculateRotation(currentTarget.x, currentTarget.y, currentTarget.z); this.model.setYawRotation(this.rotate); if (this.target != null) { this.oldTargetPosition.x = this.target.getXPos() + this.targetPositionXOffset; this.oldTargetPosition.y = this.target.getYPos() + this.targetPositionYOffset; this.oldTargetPosition.z = this.target.getHPos() + this.targetPositionHOffset; this.model.setPosition(this.xPosition, this.yPosition, this.hPosition); }
/*     */     else { this.oldTargetPosition.x = currentTarget.x; this.oldTargetPosition.y = currentTarget.y; this.oldTargetPosition.z = currentTarget.z; this.model.setPosition(this.xPosition, this.yPosition, this.hPosition); }
/*     */      }
/* 542 */   private float calculateRotation(float targetPositionX, float targetPositionY, float targetPositionH) { Vector3f A = new Vector3f(targetPositionX - this.xPosition, targetPositionY - this.yPosition, targetPositionH - this.hPosition);
/* 543 */     Vector3f B = new Vector3f(this.oldTargetPosition.x - this.xPosition, this.oldTargetPosition.y - this.yPosition, this.oldTargetPosition.z - this.hPosition);
/*     */ 
/*     */     
/* 546 */     A.normalize();
/* 547 */     B.normalize();
/*     */     
/* 549 */     Vector3f axis = new Vector3f();
/* 550 */     axis.cross(A, B);
/*     */     
/* 552 */     float angle = Math.min(A.dot(B), 1.0F);
/* 553 */     angle = (float)Math.acos(angle);
/*     */     
/* 555 */     if (axis.z < 0.0F)
/*     */     {
/* 557 */       angle = -angle;
/*     */     }
/*     */     
/* 560 */     return this.rotate + (float)Math.toDegrees(angle); }
/*     */ 
/*     */ 
/*     */   
/*     */   private void calculatePitchRotation() {
/* 565 */     float angle = 0.0F;
/*     */     
/* 567 */     angle = (float)Math.atan((this.hVelocity * this.speed));
/* 568 */     angle = (float)Math.toDegrees(angle);
/*     */     
/* 570 */     this.model.setPitchRotation(this.pitchRotation + angle);
/*     */   }
/*     */ 
/*     */   
/*     */   private float calculatePitchRotation(Vector3f currentTarget) {
/* 575 */     Vector3f A = new Vector3f();
/* 576 */     Vector3f B = new Vector3f();
/*     */     
/* 578 */     currentTarget.x -= this.xPosition;
/* 579 */     currentTarget.y -= this.yPosition;
/* 580 */     A.z = 0.0F;
/*     */     
/* 582 */     currentTarget.x -= this.xPosition;
/* 583 */     currentTarget.y -= this.yPosition;
/* 584 */     currentTarget.z -= this.hPosition;
/*     */     
/* 586 */     A.normalize();
/* 587 */     B.normalize();
/*     */     
/* 589 */     Vector3f axis = new Vector3f();
/* 590 */     axis.cross(A, B);
/*     */     
/* 592 */     float angle = Math.min(A.dot(B), 1.0F);
/* 593 */     angle = (float)Math.acos(angle);
/* 594 */     angle = (float)Math.toDegrees(angle);
/*     */     
/* 596 */     if (this.oldTargetPosition.z < this.hPosition)
/*     */     {
/* 598 */       angle = -angle;
/*     */     }
/*     */     
/* 601 */     return angle;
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
/*     */   private Vector getOffset(CellRenderable source) {
/* 617 */     if (source != null)
/*     */     {
/* 619 */       if (source.getModelWrapper() != null)
/*     */       {
/* 621 */         if (source.getModelWrapper().isLoaded())
/*     */         {
/* 623 */           if (source.getModelWrapper().getModelData().hasNull("shoot")) {
/*     */             
/* 625 */             Vector pos = source.getModelWrapper().getModelData().getNullOffset("shoot", new Vector());
/*     */             
/* 627 */             if (pos != null)
/*     */             {
/* 629 */               return pos;
/*     */             }
/*     */           } 
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 636 */     return new Vector();
/*     */   }
/*     */ 
/*     */   
/*     */   private Vector3f rotate(float angle, Vector2f center, Vector2f point) {
/* 641 */     double rads = angle * Math.PI / 180.0D;
/* 642 */     Vector3f nPoint = new Vector3f();
/* 643 */     nPoint.x = (float)(center.x + (point.x - center.x) * Math.cos(rads) + (point.y - center.y) * Math.sin(rads));
/* 644 */     nPoint.y = (float)(center.y - (point.x - center.x) * Math.sin(rads) + (point.y - center.y) * Math.cos(rads));
/* 645 */     return nPoint;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ArrowProjectile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */