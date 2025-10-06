/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*    */ import com.wurmonline.shared.constants.PlayerAction;
/*    */ 
/*    */ public class SelectBarButton
/*    */   extends TextureButton {
/*    */   private PlayerAction action;
/*    */   private TextFont text;
/* 11 */   private String hotkey = "";
/* 12 */   private String shortHotkey = "";
/* 13 */   private final int maxCharacterToRender = 4;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SelectBarButton(PlayerAction action, String textureName, int width, int height, int xPosition, int yPosition, String pickDataText, int windowXoffset, int windowYoffset, int xSheetPosition, int ySheetPosition, int textureSheetWidth, int textureSheetHeight, boolean isToggled) {
/* 19 */     super(textureName, width, height, xPosition, yPosition, pickDataText, windowXoffset, windowYoffset, xSheetPosition, ySheetPosition, textureSheetWidth, textureSheetHeight, isToggled);
/*    */ 
/*    */     
/* 22 */     setUseIsToggledToOffsetTexture(false);
/*    */     
/* 24 */     this.text = TextFont.getStaticSizeText();
/*    */     
/* 26 */     this.action = action;
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderText(Queue queue) {
/* 31 */     if (!this.shortHotkey.isEmpty()) {
/*    */       
/* 33 */       this.text.moveTo(getX() + getWidth() - this.text.getWidth(this.shortHotkey) - 2, getY() + this.text.getHeight());
/* 34 */       this.text.paint(queue, this.shortHotkey);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void render(Queue queue, boolean isNotAvailable) {
/* 41 */     super.render(queue, isNotAvailable);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlayerAction getAction() {
/* 46 */     return this.action;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setHotkeyText(String hotkey) {
/* 51 */     this.hotkey = hotkey;
/*    */ 
/*    */     
/* 54 */     this.shortHotkey = hotkey;
/* 55 */     if (this.shortHotkey.length() > 4) {
/*    */       
/* 57 */       this.shortHotkey = this.shortHotkey.replace("Ctrl", "C");
/* 58 */       this.shortHotkey = this.shortHotkey.replace("Alt", "A");
/* 59 */       this.shortHotkey = this.shortHotkey.replace("Shift", "S");
/* 60 */       this.shortHotkey = this.shortHotkey.substring(0, Math.min(this.shortHotkey.length(), 4));
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getHotkey() {
/* 66 */     return this.hotkey;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */