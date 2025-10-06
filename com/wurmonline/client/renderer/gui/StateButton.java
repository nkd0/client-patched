/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class StateButton
/*    */   extends WButton
/*    */   implements ButtonListener
/*    */ {
/*    */   private final int id;
/*    */   boolean enabled;
/*    */   
/*    */   StateButton(int aId, String aLabel) {
/* 17 */     super(aLabel);
/* 18 */     this.id = aId;
/* 19 */     setButtonListener(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonPressed(WButton button) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonClicked(WButton button) {
/* 39 */     setDown(true);
/* 40 */     hud.world.getServerConnection().sendToggleSwitchD(this.id, this.enabled ? 0 : 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void setState(int state) {
/* 49 */     this.enabled = (state != 0);
/* 50 */     setDown(false);
/* 51 */     if (this.enabled) {
/*    */       
/* 53 */       setTextColor(1.0F, 1.0F, 1.0F);
/*    */     }
/*    */     else {
/*    */       
/* 57 */       setTextColor(0.7F, 0.7F, 0.7F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StateButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */