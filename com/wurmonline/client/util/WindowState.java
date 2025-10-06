/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.WindowSerializer;
/*    */ import com.wurmonline.client.settings.WindowPosition;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WindowState
/*    */   implements WindowSerializer
/*    */ {
/*    */   private int x;
/*    */   private int y;
/*    */   private int width;
/*    */   private int height;
/*    */   private boolean minimized;
/*    */   private boolean dragDisabled;
/*    */   
/*    */   public WindowState() {}
/*    */   
/*    */   public WindowState(int x, int y, int width, int height, boolean minimized, boolean dragDisabled) {
/* 27 */     this.x = x;
/* 28 */     this.y = y;
/* 29 */     this.width = width;
/* 30 */     this.height = height;
/* 31 */     this.minimized = minimized;
/* 32 */     this.dragDisabled = dragDisabled;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getX() {
/* 37 */     return this.x;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getY() {
/* 42 */     return this.y;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 47 */     return this.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 52 */     return this.height;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isMinimized() {
/* 57 */     return this.minimized;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isDragDisabled() {
/* 62 */     return this.dragDisabled;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void restorePositionHints(WindowPosition pos) {
/* 68 */     this.x = pos.x;
/* 69 */     this.y = pos.y;
/* 70 */     this.width = pos.width;
/* 71 */     this.height = pos.height;
/* 72 */     this.minimized = ((pos.flags & 0x1) > 0);
/* 73 */     this.dragDisabled = ((pos.flags & 0x2) > 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public WindowPosition createPositionHints() {
/* 79 */     int flags = 0;
/* 80 */     if (this.minimized)
/* 81 */       flags |= 0x1; 
/* 82 */     if (this.dragDisabled) {
/* 83 */       flags |= 0x2;
/*    */     }
/* 85 */     return new WindowPosition(this.x, this.y, this.width, this.height, flags);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\WindowState.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */