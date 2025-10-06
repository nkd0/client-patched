/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ import com.wurmonline.client.renderer.model.AnimationData;
/*    */ 
/*    */ 
/*    */ public class AnimationTask
/*    */ {
/*    */   private boolean loopAnim = false;
/*    */   private boolean freezeAtEnd = false;
/* 10 */   private float animTime = 0.0F;
/* 11 */   private String name = "unknown animation";
/*    */   
/*    */   private final AnimationData animation;
/*    */ 
/*    */   
/*    */   public AnimationTask(String animName, AnimationData animation, boolean shouldLoop, boolean shouldFreeze, float endTime) {
/* 17 */     this.name = animName;
/* 18 */     this.animation = animation;
/* 19 */     this.loopAnim = shouldLoop;
/* 20 */     this.freezeAtEnd = shouldFreeze;
/* 21 */     this.animTime = endTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean shouldLoop() {
/* 26 */     return this.loopAnim;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean shouldFreezeAtEnd() {
/* 31 */     return this.freezeAtEnd;
/*    */   }
/*    */ 
/*    */   
/*    */   public final String getName() {
/* 36 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float getEndTime() {
/* 41 */     return this.animTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setEndTime(float endTime) {
/* 46 */     this.animTime = endTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public final AnimationData getAnimation() {
/* 51 */     return this.animation;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float addToAnimTime(float timeAdded) {
/* 56 */     return this.animTime += timeAdded;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\AnimationTask.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */