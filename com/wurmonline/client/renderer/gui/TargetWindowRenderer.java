/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ 
/*    */ public abstract class TargetWindowRenderer
/*    */ {
/*    */   protected TargetWindow targetWindow;
/*    */   
/*    */   public TargetWindowRenderer(TargetWindow targetWindow) {
/* 10 */     this.targetWindow = targetWindow;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract void init();
/*    */ 
/*    */   
/*    */   protected abstract void renderComponent(Queue paramQueue, float paramFloat);
/*    */ 
/*    */   
/*    */   public TargetWindow getTargetWindow() {
/* 21 */     return this.targetWindow;
/*    */   }
/*    */   
/*    */   protected abstract void updatePosition();
/*    */   
/*    */   protected abstract void rightPressed(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   public abstract void gameTick();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TargetWindowRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */