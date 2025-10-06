/*    */ package com.wurmonline.client.renderer.gui.maps.portal;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.TextureButton;
/*    */ 
/*    */ 
/*    */ public class PortalServerMapButton
/*    */ {
/*    */   private int serverId;
/*    */   private TextureButton textureButtons;
/*    */   private TextureButton glowButtons;
/*    */   
/*    */   public PortalServerMapButton(int serverId, TextureButton textureButtons, TextureButton glowButtons) {
/* 15 */     this.serverId = serverId;
/* 16 */     this.textureButtons = textureButtons;
/* 17 */     this.glowButtons = glowButtons;
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadTexture() {
/* 22 */     this.textureButtons.loadTexture();
/* 23 */     this.glowButtons.loadTexture();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean checkIfHovered(int xMouse, int yMouse) {
/* 28 */     return this.textureButtons.checkIfHovered(xMouse, yMouse);
/*    */   }
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 33 */     if (this.textureButtons.checkIfHovered(xMouse, yMouse))
/*    */     {
/* 35 */       this.textureButtons.pick(pickData, xMouse, yMouse);
/*    */     }
/*    */     
/* 38 */     if (this.glowButtons.checkIfHovered(xMouse, yMouse)) {
/*    */       
/* 40 */       this.glowButtons.setIsToggled(true);
/*    */     }
/*    */     else {
/*    */       
/* 44 */       this.glowButtons.setIsToggled(false);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void gameTick(int windowX, int windowY) {
/* 50 */     this.textureButtons.gameTick(windowX, windowY);
/* 51 */     this.glowButtons.gameTick(windowX, windowY);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsToggled() {
/* 56 */     return this.glowButtons.getIsToggled();
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(Queue queue) {
/* 61 */     this.glowButtons.render(queue, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getId() {
/* 66 */     return this.serverId;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\portal\PortalServerMapButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */