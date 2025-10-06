/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class HelpButtonComponent
/*     */   extends StaticComponent
/*     */   implements WindowSerializer
/*     */ {
/*     */   private final DragController dragger;
/*     */   
/*     */   HelpButtonComponent() {
/*  21 */     super("Help button", 170, 16, 90, 50);
/*  22 */     this.dragger = new DragController(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  58 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/*  64 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/*  70 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*  76 */     WurmPopup popup = new WurmPopup("helpButtonMenu", "Options", xMouse, yMouse);
/*     */     
/*  78 */     popup.addSeparator();
/*     */     
/*  80 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/*  82 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  88 */     pickData.addText("This component is supposed to help you, somehow.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/*  94 */     int flags = 0;
/*  95 */     if (this.dragger.isDisabled()) flags |= 0x1; 
/*  96 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 102 */     this.dragger.setDisabled(((pos.flags & 0x1) > 0));
/* 103 */     setPosition(pos.x, pos.y);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HelpButtonComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */