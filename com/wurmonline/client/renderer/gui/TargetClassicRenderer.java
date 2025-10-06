/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ public class TargetClassicRenderer
/*     */   extends TargetWindowRenderer
/*     */ {
/*     */   private static final int FIXED_WIDTH = 260;
/*     */   private static final String windowCaption = "Target window";
/*  10 */   private static float rGuiColor = 0.13239437F;
/*  11 */   private static float gGuiColor = 0.15774648F;
/*  12 */   private static float bGuiColor = 0.22253521F;
/*     */ 
/*     */   
/*     */   public TargetClassicRenderer(TargetWindow targetWindow) {
/*  16 */     super(targetWindow);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  28 */     int x = this.targetWindow.x;
/*  29 */     int y = this.targetWindow.y;
/*  30 */     int TEXT_HEIGHT = this.targetWindow.text.getHeight();
/*  31 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*     */     
/*  33 */     int yPos = y + LINE_HEIGHT;
/*     */     
/*  35 */     drawPortrait(queue, x, y, 260, TEXT_HEIGHT, "Target window");
/*     */ 
/*     */     
/*  38 */     if (this.targetWindow.targetId != -1L) {
/*     */       
/*  40 */       String targetText = "Target: " + this.targetWindow.creature.getHoverName();
/*  41 */       drawPortrait(queue, x, yPos, 260, TEXT_HEIGHT, targetText);
/*     */     } 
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
/*     */   private void drawPortrait(Queue queue, int xPos, int yPos, int _width, int _height, String value) {
/*  59 */     int x = this.targetWindow.x;
/*  60 */     int TEXT_HEIGHT = this.targetWindow.text.getHeight();
/*     */     
/*  62 */     fillRect(queue, xPos, yPos, _width, _height, 0.0F, 0.0F, 0.0F, 1.0F);
/*  63 */     fillRect(queue, xPos + 1, yPos + 1, _width - 2, _height - 2, rGuiColor, gGuiColor, bGuiColor, 0.5F);
/*     */     
/*  65 */     yPos += TEXT_HEIGHT;
/*     */     
/*  67 */     this.targetWindow.text.moveTo(x + 4, yPos);
/*  68 */     this.targetWindow.text.paint(queue, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void fillRect(Queue queue, int x, int y, int w, int h, float r, float g, float b, float a) {
/*  73 */     Renderer.texturedQuadAlphaBlend(queue, null, r, g, b, a, x, y, w, h, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private int getHeight() {
/*  78 */     int TEXT_HEIGHT = this.targetWindow.text.getHeight();
/*  79 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*     */     
/*  81 */     return (this.targetWindow.targetId != -1L) ? (LINE_HEIGHT + TEXT_HEIGHT) : LINE_HEIGHT;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/*  87 */     this.targetWindow.setSize(260, getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*  93 */     int y = this.targetWindow.y;
/*  94 */     int TEXT_HEIGHT = this.targetWindow.text.getHeight();
/*  95 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*     */ 
/*     */     
/*  98 */     if (yMouse >= y + LINE_HEIGHT && yMouse <= y + TEXT_HEIGHT + LINE_HEIGHT) {
/*     */       
/* 100 */       if (this.targetWindow.targetId != -1L)
/*     */       {
/* 102 */         WurmComponent.hud.popupRequested(xMouse, yMouse, this.targetWindow.targetName, this.targetWindow.targetId);
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 107 */       WurmPopup popup = new WurmPopup("targetMenu", "Options", xMouse, yMouse);
/*     */       
/* 109 */       popup.addSeparator();
/*     */       
/* 111 */       this.targetWindow.dragger.addContextMenuEntry(popup);
/*     */       
/* 113 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 118 */               hud.toggleTargetWindowVisible();
/*     */             }
/*     */           });
/*     */       
/* 122 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void gameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TargetClassicRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */