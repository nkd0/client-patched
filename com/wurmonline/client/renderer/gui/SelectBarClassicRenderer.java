/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.shared.constants.PlayerAction;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SelectBarClassicRenderer
/*     */   extends SelectBarRenderer
/*     */ {
/*     */   private static final int FIXED_WIDTH = 260;
/*  14 */   private static float rGuiColor = 0.13239437F;
/*  15 */   private static float gGuiColor = 0.15774648F;
/*  16 */   private static float bGuiColor = 0.22253521F;
/*     */ 
/*     */   
/*     */   public SelectBarClassicRenderer(SelectBar selectBar) {
/*  20 */     super(selectBar);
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
/*  32 */     int x = this.selectBar.x;
/*  33 */     int y = this.selectBar.y;
/*  34 */     int TEXT_HEIGHT = this.selectBar.text.getHeight();
/*  35 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*     */     
/*  37 */     int yPos = y + LINE_HEIGHT;
/*     */     
/*  39 */     drawPortrait(queue, x, y, 260, TEXT_HEIGHT, "Select Bar");
/*     */     
/*  41 */     String targetText = "Target: " + this.selectBar.selectedUnitName;
/*  42 */     drawPortrait(queue, x, yPos, 260, TEXT_HEIGHT, targetText);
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
/*  59 */     int x = this.selectBar.x;
/*  60 */     int TEXT_HEIGHT = this.selectBar.text.getHeight();
/*     */ 
/*     */     
/*  63 */     fillRect(queue, xPos, yPos, _width, _height, 0.0F, 0.0F, 0.0F, 1.0F);
/*  64 */     fillRect(queue, xPos + 1, yPos + 1, _width - 2, _height - 2, rGuiColor, gGuiColor, bGuiColor, 0.5F);
/*     */     
/*  66 */     yPos += TEXT_HEIGHT;
/*     */     
/*  68 */     this.selectBar.text.moveTo(x + 4, yPos);
/*  69 */     this.selectBar.text.paint(queue, value);
/*     */   }
/*     */ 
/*     */   
/*     */   void fillRect(Queue queue, int x, int y, int w, int h, float r, float g, float b, float a) {
/*  74 */     Renderer.texturedQuadAlphaBlend(queue, null, r, g, b, a, x, y, w, h, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/*  80 */     int TEXT_HEIGHT = this.selectBar.text.getHeight();
/*  81 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*  82 */     this.selectBar.setSize(260, LINE_HEIGHT + TEXT_HEIGHT);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*  88 */     int y = this.selectBar.y;
/*  89 */     int TEXT_HEIGHT = this.selectBar.text.getHeight();
/*  90 */     int LINE_HEIGHT = TEXT_HEIGHT + 2;
/*     */ 
/*     */     
/*  93 */     if (yMouse >= y + LINE_HEIGHT && yMouse <= y + TEXT_HEIGHT + LINE_HEIGHT) {
/*     */       
/*  95 */       if (this.selectBar.selectedUnit != null)
/*     */       {
/*  97 */         WurmComponent.hud.popupRequested(xMouse, yMouse, this.selectBar.selectedUnit.getHoverName(), this.selectBar.selectedUnit.getId());
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 102 */       WurmPopup popup = new WurmPopup("selectedBar", "Options", xMouse, yMouse);
/*     */       
/* 104 */       popup.addSeparator();
/*     */       
/* 106 */       this.selectBar.dragger.addContextMenuEntry(popup);
/*     */       
/* 108 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 113 */               hud.toggleSelectedBarVisible();
/*     */             }
/*     */           });
/*     */       
/* 117 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean leftPressed(int xMouse, int yMouse, int clickCount) {
/* 131 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void pick(PickData pickData, int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActions(List<PlayerAction> actionList) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pressButton(int buttonIndex) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateButtons() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearActions() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProgress(float progress, String actionMessage, boolean changeColor) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getButtonsEnabled() {
/* 183 */     return false;
/*     */   }
/*     */   
/*     */   public void toggleButtonBar() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarClassicRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */