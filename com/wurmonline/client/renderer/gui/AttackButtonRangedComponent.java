/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class AttackButtonRangedComponent
/*    */   extends AttackButtonComponent
/*    */ {
/*    */   private static final int RANGED_ENABLED = 4845387;
/*    */   private int toggleValue;
/*    */   
/*    */   public AttackButtonRangedComponent(String resourceName, String commandName, short command) {
/* 15 */     super(resourceName, commandName, command);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setRangedValue(int newValue) {
/* 20 */     this.toggleValue = newValue;
/* 21 */     this.colorMode = (this.toggleValue > 0) ? 4845387 : 16777215;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void sendCommand() {
/* 27 */     hud.world.getServerConnection().sendToggleSwitchD(100, (this.toggleValue > 0) ? 0 : 1);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AttackButtonRangedComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */