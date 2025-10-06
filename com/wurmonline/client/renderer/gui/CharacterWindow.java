/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.settings.WindowPosition;
/*    */ 
/*    */ public class CharacterWindow
/*    */   extends WWindow
/*    */   implements ButtonListener {
/*    */   private final PlayerBodyRenderable playerBody;
/*    */   private final WurmBorderPanel mainPanel;
/*    */   private float rotation;
/* 13 */   private int lastMX = 0;
/*    */ 
/*    */   
/*    */   public CharacterWindow(PlayerBodyRenderable playerBody) {
/* 17 */     super("Character Window");
/* 18 */     setTitle("Character Window");
/* 19 */     this.resizable = true;
/* 20 */     setInitialSize(371, 395, false);
/* 21 */     this.playerBody = playerBody;
/* 22 */     this.mainPanel = new WurmBorderPanel("faceCustomisation");
/*    */     
/* 24 */     setComponent(this.mainPanel);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 30 */     super.renderComponent(queue, alpha);
/*    */     
/* 32 */     if (this.height > 45 && this.width > 10) {
/*    */       
/* 34 */       WindowPosition windowPosition = createPositionHints();
/*    */       
/* 36 */       int renderwidth = windowPosition.width - 20;
/* 37 */       int renderheight = windowPosition.height - 35;
/*    */       
/* 39 */       hud.getPaperDollRendererCharacterWindow().requestRender(this.playerBody, this.rotation, renderwidth, renderheight, false, 45.0F);
/*    */       
/* 41 */       Renderer.texturedQuadAlphaBlend(queue, hud.getPaperDollRendererCharacterWindow().getTexture(), 1.0F, 1.0F, 1.0F, 1.0F, (windowPosition.x + 10), (windowPosition.y + 20), renderwidth, renderheight, 0.0F, 1.0F, 1.0F, -1.0F);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void gameTick() {
/* 48 */     super.gameTick();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 54 */     hud.removeComponent(this);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 60 */     super.leftPressed(xMouse, yMouse, clickCount);
/*    */     
/* 62 */     this.lastMX = xMouse;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 68 */     super.leftPressed(xMouse, yMouse, clickCount);
/*    */     
/* 70 */     this.lastMX = xMouse;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void mouseDragged(int xMouse, int yMouse) {
/* 76 */     super.mouseDragged(xMouse, yMouse);
/*    */     
/* 78 */     if (xMouse >= this.x + 20 && xMouse <= this.x + this.width - 20) {
/* 79 */       this.rotation += (xMouse - this.lastMX);
/*    */     }
/* 81 */     this.lastMX = xMouse;
/*    */   }
/*    */   
/*    */   public void buttonPressed(WButton button) {}
/*    */   
/*    */   public void buttonClicked(WButton button) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CharacterWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */