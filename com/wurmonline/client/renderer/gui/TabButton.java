/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class TabButton
/*     */   extends WButton
/*     */ {
/*     */   final AbstractTab tab;
/*     */   private boolean highlight;
/*  16 */   private int bottomOverflowHeight = 0;
/*     */ 
/*     */   
/*     */   TabButton(AbstractTab tab, String label) {
/*  20 */     super(label);
/*  21 */     this.tab = tab;
/*  22 */     this.text = TextFont.getFixedSizeText();
/*  23 */     setSize(this.text.getWidth(this.label) + 8 + 13, (this.text.getHeight() < 16) ? 16 : (this.text.getHeight() + 2));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setLabel(String aLabel) {
/*  29 */     this.label = aLabel;
/*  30 */     setSize(this.text.getWidth(this.label) + 8 + 13, (this.text.getHeight() < 16) ? 16 : (this.text.getHeight() + 2));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void renderComponent(Queue queue, float alpha) {
/*  36 */     int xo = this.highlight ? 40 : 0;
/*  37 */     int yo = ((this.isCloseHovered || this.isDown) ? 0 : 16) + 48;
/*     */     
/*  39 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, this.height, 64 + xo, 16 + yo, 8, 16);
/*  40 */     if (this.width > 16) {
/*     */       
/*  42 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16 - 8, this.height, 72 + xo, 16 + yo, 8, 16);
/*     */       
/*  44 */       if (this.bottomOverflowHeight > 0) {
/*  45 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 2, this.width - 5, this.bottomOverflowHeight, 98, 34, 33, 13);
/*     */       }
/*     */     } 
/*  48 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, this.height, 88 + xo, 16 + yo, 16, 16);
/*  49 */     if (this.bottomOverflowHeight > 0) {
/*  50 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 5, this.y + this.height - 2, 5, this.bottomOverflowHeight, 131, 34, 4, 13);
/*     */     }
/*  52 */     yo = this.isDown ? 0 : 1;
/*     */     
/*  54 */     this.text.moveTo(this.x + 4, this.y + this.text.getHeight() + yo);
/*  55 */     this.text.paint(queue, this.label, this.rText, this.gText, this.bText, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*     */     WurmPopup.WPopupAbstractButton button;
/*  61 */     WurmPopup popup = new WurmPopup("tabMenu", "Options", xMouse, yMouse);
/*     */     
/*  63 */     popup.addSeparator();
/*     */ 
/*     */ 
/*     */     
/*  67 */     if (!ChatManagerManager.nonClearableTabs.contains(this.tab.name)) {
/*     */       
/*  69 */       popup.getClass(); WurmPopup.WPopupAbstractButton clearButton = new WurmPopup.WPopupLiveButton(popup, "Clear tab", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/*  74 */             TabButton.this.tab.clearTab();
/*     */           }
/*     */         };
/*  77 */       popup.addButton(clearButton);
/*     */     } 
/*     */     
/*  80 */     if (this.tab.isCloseable() && !this.tab.isFloating()) {
/*     */       
/*  82 */       popup.getClass(); button = new WurmPopup.WPopupLiveButton(popup, "Close tab", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/*  87 */             TabButton.this.tab.owner.closeTab(TabButton.this.tab);
/*     */           }
/*     */         };
/*     */     }
/*     */     else {
/*     */       
/*  93 */       popup.getClass(); button = new WurmPopup.WPopupDeadButton(popup, "Close tab", null);
/*  94 */       button.setTextColor(0.7F, 0.7F, 0.7F);
/*     */     } 
/*  96 */     popup.addButton(button);
/*     */     
/*  98 */     if (this.tab.isFloatable()) {
/*     */       
/* 100 */       String lname = this.tab.isFloating() ? "Dock" : "Float";
/* 101 */       popup.getClass(); WurmPopup.WPopupAbstractButton btnFloat = new WurmPopup.WPopupLiveButton(popup, lname, null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 106 */             TabButton.this.tab.toggleFloat();
/*     */           }
/*     */         };
/*     */       
/* 110 */       popup.addButton(btnFloat);
/*     */     } 
/*     */ 
/*     */     
/* 114 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   void setAttentionColor() {
/* 119 */     setTextColor(0.2F, 0.0F, 0.0F);
/* 120 */     this.highlight = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void setNormalColor() {
/* 125 */     this.highlight = false;
/*     */     
/* 127 */     if (this.isDown) {
/* 128 */       setTextColor(1.0F, 1.0F, 1.0F);
/*     */     } else {
/* 130 */       setTextColor(0.0F, 0.0F, 0.0F);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getBottomOverflow() {
/* 135 */     return this.bottomOverflowHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBottomOverflow(int bottomOverflow) {
/* 140 */     this.bottomOverflowHeight = bottomOverflow;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TabButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */