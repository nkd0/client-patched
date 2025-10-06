/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ 
/*    */ 
/*    */ public abstract class ContainerComponent
/*    */   extends FlexComponent
/*    */ {
/*    */   volatile boolean inLayout;
/*    */   
/*    */   ContainerComponent(String _name) {
/* 12 */     super(_name);
/*    */   }
/*    */ 
/*    */   
/*    */   ContainerComponent(String _name, int x, int y, int width, int height) {
/* 17 */     super(_name, x, y, width, height);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void componentResized() {
/* 26 */     layout();
/*    */   }
/*    */ 
/*    */   
/*    */   final void layout() {
/* 31 */     if (this.inLayout) {
/*    */       return;
/*    */     }
/*    */ 
/*    */     
/* 36 */     this.inLayout = true;
/*    */     
/* 38 */     performLayout();
/*    */     
/* 40 */     this.inLayout = false;
/*    */   }
/*    */   
/*    */   abstract void childResized(FlexComponent paramFlexComponent);
/*    */   
/*    */   abstract void performLayout();
/*    */   
/*    */   public abstract void gameTick();
/*    */   
/*    */   public abstract FlexComponent getComponentAt(int paramInt1, int paramInt2);
/*    */   
/*    */   protected abstract void renderComponent(Queue paramQueue, float paramFloat);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ContainerComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */