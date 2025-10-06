/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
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
/*     */ public class PlonkLibraryItem
/*     */   extends FlexComponent
/*     */ {
/*     */   private static final int L_BORDER = 12;
/*     */   private static final int T_BORDER = 13;
/*     */   private static final int B_BORDER = 16;
/*     */   private static final int R_BORDER = 16;
/*     */   private static final short NO_ID = -1;
/*  26 */   private final WurmArrayPanel<FlexComponent> verticalArrayPanel = new WurmArrayPanel<>(0);
/*     */   private final short plonkId; private final String title; private final String mappings; private final String buttonIcon; private final boolean isShowNow; private final int windowWidth; private final int windowHeight; boolean isDown; public PlonkLibraryItem(String title, String mappings, String icon1, String icon2, String buttonIcon, boolean isShowNow, int windowWidth, int windowHeight) {
/*     */     this((short)-1, title, mappings, icon1, icon2, buttonIcon, isShowNow, windowWidth, windowHeight);
/*     */   }
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*     */     if (this.isDown) {
/*     */       renderBackground(queue, 0.5F, 0.5F, 0.5F, 1.0F);
/*     */     } else {
/*     */       renderBackground(queue, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */     this.verticalArrayPanel.setPosition(this.x + 10, this.y + 18);
/*     */     this.verticalArrayPanel.render(queue, alpha);
/*     */   }
/*  39 */   public PlonkLibraryItem(short plonkId, String title, String mappings, String icon1, String icon2, String buttonIcon, boolean isShowNow, int windowWidth, int windowHeight) { super(title);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     this.isDown = false; this.plonkId = plonkId; this.title = title; this.mappings = mappings; this.buttonIcon = buttonIcon; this.isShowNow = isShowNow; this.windowWidth = windowWidth; this.windowHeight = windowHeight; setSize(310, 71); WurmImage image = new WurmImage(icon1, ""); image.width = 32; image.height = 32; WurmTextPanel titlePanel = new WurmTextPanel("title", false); titlePanel.addLine(title); titlePanel.text = TextFont.getStaticSizeText(); titlePanel.height = 17; titlePanel.gameTick(); titlePanel.width = this.width - 32; WurmImage image1 = new WurmImage(icon2, ""); image1.width = 32; image1.height = 32; WurmArrayPanel<FlexComponent> horizontalArraypanel = new WurmArrayPanel<>(1); horizontalArraypanel.addComponent(new WurmPanel(3, 0, false));
/*     */     horizontalArraypanel.addComponent(image);
/*     */     horizontalArraypanel.addComponent(titlePanel);
/*     */     horizontalArraypanel.addComponent(new WurmPanel(this.width - titlePanel.width - image.width - image1.width - 16 - 7, 0, false));
/*     */     horizontalArraypanel.addComponent(image1);
/* 132 */     this.verticalArrayPanel.addComponent(horizontalArraypanel); } void leftPressed(int xMouse, int yMouse, int clickCount) { if (contains(xMouse, yMouse))
/*     */     {
/* 134 */       this.isDown = true; }  } private void renderBackground(Queue queue, float r, float g, float b, float a) { drawTexTilingH(queue, (Texture)panelTextureTilingH, r, g, b, a, this.x + 12, this.y, this.width - 12 - 16, 13, 128, 13); drawTexTilingH(queue, (Texture)panelTextureTilingH, r, g, b, a, this.x + 12, this.y + this.height - 16, this.width - 12 - 16, 16, 141, 16); drawTexTilingV(queue, (Texture)panelTextureTilingV, r, g, b, a, this.x, this.y + 13, 12, this.height - 13 - 16, 32, 12); drawTexTilingV(queue, (Texture)panelTextureTilingV, r, g, b, a, this.x + this.width - 16, this.y + 13, 16, this.height - 13 - 16, 44, 16); drawTexture(queue, (Texture)panelTexture, r, g, b, a, this.x, this.y, 12, 13, 4, 19, 12, 13); drawTexture(queue, (Texture)panelTexture, r, g, b, a, this.x + this.width - 16, this.y, 16, 13, 16, 19, 16, 13); drawTexture(queue, (Texture)panelTexture, r, g, b, a, this.x, this.y + this.height - 16, 12, 16, 4, 32, 12, 16); drawTexture(queue, (Texture)panelTexture, r, g, b, a, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 16, 32, 16, 16); int wBg = this.width - 12 - 16;
/*     */     int hBg = this.height - 13 - 16;
/*     */     float u = wBg / 64.0F;
/*     */     float v = hBg / 64.0F;
/*     */     Renderer.texturedQuadAlphaBlend(queue, (Texture)backgroundTexture2, r, g, b, a, (this.x + 12), (this.y + 13), wBg, hBg, 0.0F, 0.0F, u, v); }
/*     */   protected void showPlonk() { String bmlString = WurmClientBase.getResourceManager().getResourceAsString(this.mappings);
/*     */     hud.getPlonkViewer().showPlonk(this.title, bmlString, this.windowWidth, this.windowHeight); }
/* 141 */   void leftReleased(int xMouse, int yMouse) { if (this.isDown)
/*     */     {
/* 143 */       if (contains(xMouse, yMouse))
/*     */       {
/* 145 */         showPlonk();
/*     */       }
/*     */     }
/*     */     
/* 149 */     this.isDown = false; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 155 */     if (contains(xMouse, yMouse))
/*     */     {
/* 157 */       return this;
/*     */     }
/*     */     
/* 160 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasPlonkId() {
/* 165 */     return (this.plonkId != -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public short getPlonkId() {
/* 170 */     return this.plonkId;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTitle() {
/* 175 */     return this.title;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMappings() {
/* 180 */     return this.mappings;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getButtonIcon() {
/* 185 */     return this.buttonIcon;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getShowNow() {
/* 190 */     return this.isShowNow;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWindowWidth() {
/* 195 */     return this.windowWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWindowHeight() {
/* 200 */     return this.windowHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlonkLibraryItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */