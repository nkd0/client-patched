/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DragController
/*    */ {
/*    */   private final WurmComponent draggable;
/*    */   private int xDrag;
/*    */   private int yDrag;
/*    */   private boolean isDisabled;
/*    */   private boolean isDragging;
/*    */   
/*    */   public DragController(WurmComponent comp) {
/* 16 */     this.draggable = comp;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 22 */     if (!this.isDisabled) {
/*    */       
/* 24 */       this.xDrag = xMouse - this.draggable.x;
/* 25 */       this.yDrag = yMouse - this.draggable.y;
/* 26 */       this.isDragging = true;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   void mouseDragged(int xMouse, int yMouse) {
/* 32 */     if (this.isDragging)
/*    */     {
/* 34 */       this.draggable.setPosition(xMouse - this.xDrag, yMouse - this.yDrag);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void leftReleased(int xMouse, int yMouse) {
/* 41 */     this.isDragging = false;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isDisabled() {
/* 46 */     return this.isDisabled;
/*    */   }
/*    */ 
/*    */   
/*    */   void setDisabled(boolean disabled) {
/* 51 */     this.isDisabled = disabled;
/*    */   }
/*    */ 
/*    */   
/*    */   void addContextMenuEntry(WurmPopup popup) {
/* 56 */     final boolean wasDisabled = this.isDisabled;
/* 57 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, wasDisabled ? "Unlock window" : "Lock window", null)
/*    */         {
/*    */           
/*    */           protected void handleLeftClick()
/*    */           {
/* 62 */             DragController.this.setDisabled(!wasDisabled);
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\DragController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */