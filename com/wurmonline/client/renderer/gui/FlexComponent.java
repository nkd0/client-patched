/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class FlexComponent
/*    */   extends WurmComponent
/*    */ {
/*    */   static final boolean DEBUG_LAYOUT = false;
/*    */   static final int FIXED_WIDTH = 1;
/*    */   static final int FIXED_HEIGHT = 2;
/*    */   int sizeFlags;
/*    */   
/*    */   FlexComponent(String _name) {
/* 17 */     super(_name);
/*    */   }
/*    */ 
/*    */   
/*    */   FlexComponent(String _name, int x, int y, int width, int height) {
/* 22 */     super((short)0, _name, x, y, width, height);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void setLocation(int newX, int newY, int newWidth, int newHeight) {
/* 29 */     Integer xx = Integer.valueOf(newX);
/* 30 */     Integer yy = Integer.valueOf(newY);
/* 31 */     Integer ww = Integer.valueOf(newWidth);
/* 32 */     Integer hh = Integer.valueOf(newHeight);
/* 33 */     Integer aa = Integer.valueOf(this.x);
/* 34 */     Integer bb = Integer.valueOf(this.y);
/* 35 */     Integer cc = Integer.valueOf(this.width);
/* 36 */     Integer dd = Integer.valueOf(this.height);
/*    */     
/* 38 */     if ((this.sizeFlags & 0x1) > 0)
/* 39 */       newWidth = this.width; 
/* 40 */     if ((this.sizeFlags & 0x2) > 0) {
/* 41 */       newHeight = this.height;
/*    */     }
/* 43 */     if (setLocation2(newX, newY, newWidth, newHeight))
/*    */     
/* 45 */     { if (DEBUG_LAYOUT) System.out.println(String.format("CHANGE %s resized with (%d, %d, %d, %d) converted to (%d, %d, %d, %d)", new Object[] {
/* 46 */                 toString(), xx, yy, ww, hh, Integer.valueOf(newX), Integer.valueOf(newY), Integer.valueOf(newWidth), Integer.valueOf(newHeight) })); 
/* 47 */       if (DEBUG_LAYOUT) System.out.println(String.format("   --- %s changed from (%d %d %d %d) to (%d %d %d %d)", new Object[] {
/* 48 */                 toString(), aa, bb, cc, dd, Integer.valueOf(this.x), Integer.valueOf(this.y), Integer.valueOf(this.width), Integer.valueOf(this.height)
/*    */               })); 
/* 50 */       if (this.parent != null) {
/* 51 */         this.parent.childResized(this);
/*    */       }
/* 53 */       componentResized(); }
/*    */     
/* 55 */     else if (DEBUG_LAYOUT) { System.out.println(String.format("NOP    %s unchanged after (%d, %d, %d, %d) converted to (%d, %d, %d, %d)", new Object[] {
/* 56 */               toString(), xx, yy, ww, hh, Integer.valueOf(newX), Integer.valueOf(newY), Integer.valueOf(newWidth), Integer.valueOf(newHeight)
/*    */             })); }
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void componentResized() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 71 */     return contains(xMouse, yMouse) ? this : null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   boolean isCenterable() {
/* 79 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void itemDropped(int xMouse, int yMouse, DraggableComponent draggedItem) {
/* 85 */     super.itemDropped(xMouse, yMouse, draggedItem);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\FlexComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */