/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.sound.MovementSound;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MovementData
/*     */ {
/*     */   private float walkSpeed;
/*  12 */   private final IFloat walkTime = new IFloat();
/*  13 */   private int numsteps = 0;
/*     */   
/*  15 */   private int stepCounter = 0;
/*  16 */   private int lastStepCount = 0;
/*     */ 
/*     */   
/*  19 */   private float lastWalkTimeUsed = 0.0F;
/*     */ 
/*     */   
/*  22 */   private float lastWheelSoundTime = 0.0F;
/*     */   
/*     */   private MovementSound.MovementType footstepType;
/*     */   
/*     */   private AnimationData walkAnim;
/*     */   
/*     */   private AnimationData runAnim;
/*     */   
/*     */   private AnimationData ridingAnim;
/*     */   private AnimationData swimAnim;
/*     */   private AnimationData swimBackwardsAnim;
/*     */   private AnimationData swimRightAnim;
/*     */   private AnimationData swimLeftAnim;
/*  35 */   private float velocity = 0.0F;
/*     */   
/*     */   private boolean lastStrafeLeft = false;
/*     */   
/*     */   private boolean lastStrafeRight = false;
/*     */   
/*     */   public MovementData(AnimationData walkAnimation, float myWalkSpeed, MovementSound.MovementType stepType) {
/*  42 */     this.walkAnim = walkAnimation;
/*  43 */     this.walkSpeed = myWalkSpeed;
/*  44 */     this.footstepType = stepType;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getWalkSpeed() {
/*  49 */     return this.walkSpeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setWalkSpeed(float newSpeed) {
/*  54 */     this.walkSpeed = newSpeed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getWalkTime() {
/*  62 */     return this.walkTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setNumsteps(int numsteps) {
/*  71 */     this.numsteps = numsteps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumsteps() {
/*  79 */     return this.numsteps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setLastStepCount(int lastStepCount) {
/*  88 */     this.lastStepCount = lastStepCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getLastStepCount() {
/*  96 */     return this.lastStepCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setLastWalkTimeUsed(float lastWalkTimeUsed) {
/* 105 */     this.lastWalkTimeUsed = lastWalkTimeUsed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getLastWalkTimeUsed() {
/* 113 */     return this.lastWalkTimeUsed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setLastWheelSoundTime(float lastWheelSoundTime) {
/* 122 */     this.lastWheelSoundTime = lastWheelSoundTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getLastWheelSoundTime() {
/* 130 */     return this.lastWheelSoundTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setFootstepType(MovementSound.MovementType footstepType) {
/* 139 */     this.footstepType = footstepType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final MovementSound.MovementType getFootstepType() {
/* 147 */     return this.footstepType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setWalkAnim(AnimationData walkAnim) {
/* 156 */     this.walkAnim = walkAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final AnimationData getWalkAnim() {
/* 164 */     return this.walkAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setRunAnim(AnimationData runAnim) {
/* 173 */     this.runAnim = runAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final AnimationData getRunAnim() {
/* 181 */     return this.runAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSwimAnim(AnimationData swimAnim) {
/* 190 */     this.swimAnim = swimAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final AnimationData getSwimAnim() {
/* 198 */     return this.swimAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSwimBackwardsAnim(AnimationData swimBackwardsAnim) {
/* 207 */     this.swimBackwardsAnim = swimBackwardsAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSwimRightAnim(AnimationData swimRightAnim) {
/* 216 */     this.swimRightAnim = swimRightAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSwimLeftAnim(AnimationData swimLeftAnim) {
/* 225 */     this.swimLeftAnim = swimLeftAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final AnimationData getCurrentSwimAnim(boolean isStrafing, boolean isStrafingRight) {
/* 235 */     if (getWalkSpeed() < 0.0F) {
/*     */       
/* 237 */       if (this.swimBackwardsAnim != null)
/*     */       {
/* 239 */         return this.swimBackwardsAnim;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 244 */     else if (isStrafing) {
/*     */       
/* 246 */       if (isStrafingRight) {
/*     */         
/* 248 */         if (this.swimRightAnim != null)
/*     */         {
/* 250 */           return this.swimRightAnim;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 255 */       else if (this.swimLeftAnim != null) {
/*     */         
/* 257 */         return this.swimLeftAnim;
/*     */       } 
/*     */     } else {
/*     */       
/* 261 */       if (getLastStrafeLeft())
/*     */       {
/* 263 */         return this.swimLeftAnim;
/*     */       }
/* 265 */       if (getLastStrafeRight())
/*     */       {
/* 267 */         return this.swimRightAnim;
/*     */       }
/*     */     } 
/*     */     
/* 271 */     return this.swimAnim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setRidingAnim(AnimationData ridingAnim) {
/* 281 */     this.ridingAnim = ridingAnim;
/*     */   }
/*     */ 
/*     */   
/*     */   public final AnimationData getRidingAnim() {
/* 286 */     return this.ridingAnim;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void increaseNumSteps() {
/* 291 */     this.numsteps++;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void increaseStepcounter() {
/* 296 */     this.stepCounter++;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void resetStepcounter() {
/* 301 */     this.stepCounter = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getStepCounter() {
/* 306 */     return this.stepCounter;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVelocvity(float velocity) {
/* 311 */     this.velocity = velocity;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getVelocity() {
/* 316 */     return this.velocity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLastStrafeLeft(boolean strafe) {
/* 321 */     this.lastStrafeLeft = strafe;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getLastStrafeLeft() {
/* 326 */     return this.lastStrafeLeft;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLastStrafeRight(boolean strafe) {
/* 331 */     this.lastStrafeRight = strafe;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getLastStrafeRight() {
/* 336 */     return this.lastStrafeRight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\MovementData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */