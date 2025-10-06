/*    */ package com.wurmonline.client.renderer.model.dotxsi;
/*    */ 
/*    */ import com.mojang.joxsi.Action;
/*    */ import com.wurmonline.client.renderer.model.AnimationData;
/*    */ 
/*    */ final class DotXSIDataAnimation
/*    */   implements AnimationData
/*    */ {
/*    */   private final Action action;
/*    */   
/*    */   DotXSIDataAnimation(Action action) {
/* 12 */     this.action = action;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 23 */     return this.action.getName();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getLength() {
/* 34 */     return this.action.getLength();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void apply(float time) {
/* 45 */     this.action.apply(time * getLength());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void addToModel() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeFromModel() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldLoop() {
/* 66 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\dotxsi\DotXSIDataAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */