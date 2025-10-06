/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ final class TabbedTopBar
/*     */   extends WurmDecorator
/*     */ {
/*     */   private final WurmTabbedWindow wurmTabbedWindow;
/*     */   private final WurmTabPanel tabPanel;
/*     */   
/*     */   public TabbedTopBar(String _name, WurmTabbedWindow wurmTabbedWindow) {
/*  15 */     super(_name, (FlexComponent)null);
/*     */     
/*  17 */     this.tabPanel = new WurmTabPanel(this.name + "'s panel", this);
/*     */     
/*  19 */     this.wurmTabbedWindow = wurmTabbedWindow;
/*  20 */     this.text = TextFont.getFixedSizeText();
/*     */     
/*  22 */     this.component = this.tabPanel;
/*     */     
/*  24 */     setSize(16, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*     */     int yo;
/*  30 */     boolean isActive = this.wurmTabbedWindow.isActiveTabBar(this);
/*     */ 
/*     */ 
/*     */     
/*  34 */     if (isActive && this.wurmTabbedWindow.isActiveWindow) {
/*     */ 
/*     */ 
/*     */       
/*  38 */       yo = 0;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  43 */       yo = 16;
/*     */     } 
/*     */     
/*  46 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 16, 16, 16, 0, 80 + yo, 16, 16);
/*  47 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 16, this.y + this.height - 16, this.width - 32, 16, 16, 80 + yo, 32, 16);
/*     */     
/*  49 */     if (isActive && this.wurmTabbedWindow.closeable) {
/*     */       
/*  51 */       if (this.wurmTabbedWindow.isCloseHovered) {
/*  52 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 80, 96, 16, 16);
/*     */       } else {
/*  54 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 64, 96, 16, 16);
/*     */       } 
/*     */     } else {
/*     */       
/*  58 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 48, 80 + yo, 16, 16);
/*     */     } 
/*     */     
/*  61 */     if (!hasTabs()) {
/*     */       
/*  63 */       this.text.moveTo(this.x + 4, this.y + this.text.getHeight() + 1);
/*  64 */       this.text.paint(queue, this.wurmTabbedWindow.getTitle());
/*     */     } 
/*     */     
/*  67 */     super.renderComponent(queue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void performLayout() {
/*  73 */     setSize(this.wurmTabbedWindow.width, this.height);
/*  74 */     this.tabPanel.performLayout();
/*  75 */     setSize(this.width, this.tabPanel.height);
/*  76 */     this.component.setLocation(this.x, this.y, this.width, this.height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  82 */     if (xMouse < this.x + this.width - (this.wurmTabbedWindow.closeable ? 16 : 0)) {
/*     */       
/*  84 */       if (clickCount % 2 == 0)
/*     */       {
/*  86 */         this.wurmTabbedWindow.toggleSize();
/*     */       }
/*     */       else
/*     */       {
/*  90 */         this.wurmTabbedWindow.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */       }
/*     */     
/*  93 */     } else if (this.wurmTabbedWindow.closeable) {
/*     */       
/*  95 */       this.wurmTabbedWindow.isClosing = true;
/*  96 */       this.wurmTabbedWindow.isCloseHovered = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 103 */     if (!this.wurmTabbedWindow.isClosing) {
/*     */       
/* 105 */       this.wurmTabbedWindow.dragger.mouseDragged(xMouse, yMouse);
/*     */     }
/* 107 */     else if (this.wurmTabbedWindow.closeable) {
/*     */       
/* 109 */       if (yMouse >= this.y && yMouse < this.y + 16 && xMouse >= this.x + this.width - (this.wurmTabbedWindow.closeable ? 16 : 0) && xMouse < this.x + this.width) {
/* 110 */         this.wurmTabbedWindow.isCloseHovered = true;
/*     */       } else {
/* 112 */         this.wurmTabbedWindow.isCloseHovered = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 119 */     if (!this.wurmTabbedWindow.isClosing) {
/*     */       
/* 121 */       this.wurmTabbedWindow.dragger.leftReleased(xMouse, yMouse);
/*     */     }
/* 123 */     else if (this.wurmTabbedWindow.closeable) {
/*     */       
/* 125 */       this.wurmTabbedWindow.isClosing = false;
/* 126 */       if (this.wurmTabbedWindow.isCloseHovered) {
/*     */         
/* 128 */         this.wurmTabbedWindow.closePressed();
/* 129 */         this.wurmTabbedWindow.isCloseHovered = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 137 */     WurmPopup popup = new WurmPopup("tabBarMenu", "Options", xMouse, yMouse);
/*     */     
/* 139 */     popup.addSeparator();
/*     */     
/* 141 */     this.wurmTabbedWindow.dragger.addContextMenuEntry(popup);
/*     */     
/* 143 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addTab(TabButton tab) {
/* 148 */     this.tabPanel.addTab(tab);
/* 149 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeTab(TabButton tab) {
/* 154 */     this.tabPanel.removeTab(tab);
/* 155 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsTab(TabButton tab) {
/* 160 */     return this.tabPanel.containsTab(tab);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasTabs() {
/* 165 */     return this.tabPanel.hasTabs();
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getTabAfter(TabButton target) {
/* 170 */     return this.tabPanel.getTabAfter(target);
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getTabBefore(TabButton target) {
/* 175 */     return this.tabPanel.getTabBefore(target);
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getFirstTab() {
/* 180 */     return this.tabPanel.getFirstComponent();
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getLastTab() {
/* 185 */     return this.tabPanel.getLastComponent();
/*     */   }
/*     */ 
/*     */   
/*     */   public WurmTabPanel getTabPanel() {
/* 190 */     return this.tabPanel;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TabbedTopBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */