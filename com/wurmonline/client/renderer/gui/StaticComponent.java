/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class StaticComponent
/*    */   extends WurmComponent
/*    */ {
/*    */   @Deprecated
/*    */   StaticComponent() {}
/*    */   
/*    */   StaticComponent(String _name) {
/* 18 */     super(_name);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   protected StaticComponent(int x, int y, int width, int height) {
/* 27 */     super(x, y, width, height);
/*    */   }
/*    */ 
/*    */   
/*    */   protected StaticComponent(String _name, int x, int y, int width, int height) {
/* 32 */     super((short)0, _name, x, y, width, height);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setLocation(int newX, int newY, int newWidth, int newHeight) {
/* 38 */     setLocation2(newX, newY, newWidth, newHeight);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public StaticComponent getComponentAt(int xMouse, int yMouse) {
/* 44 */     return contains(xMouse, yMouse) ? this : null;
/*    */   }
/*    */   
/*    */   public void setSize(boolean small) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StaticComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */