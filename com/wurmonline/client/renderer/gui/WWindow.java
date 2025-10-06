/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class WWindow
/*     */   extends WurmBorderPanel
/*     */   implements WindowSerializer
/*     */ {
/*     */   private static final int SOUTH_BAR_HEIGHT = 16;
/*     */   private static final int SOUTH_BAR_HEIGHT_MIN = 4;
/*     */   private static final int TOP_BAR_HEIGHT = 21;
/*     */   private static final int SIDE_BAR_WIDTH = 3;
/*     */   private static final int MINIMIZED_HEIGHT = 25;
/*     */   final DragController dragger;
/*     */   boolean resizable;
/*     */   boolean minimized;
/*     */   boolean closeable;
/*     */   boolean isClosing;
/*     */   boolean isCloseHovered;
/*     */   int storedHeight;
/*  35 */   private String title = "WARNING: Nameless window";
/*     */   
/*     */   private SouthBar southBar;
/*     */   
/*     */   private FlexComponent mainComponent;
/*     */   
/*     */   private boolean rememberOpenStatus = false;
/*     */   
/*     */   private boolean useLocalTextures = false;
/*     */   
/*     */   private ResourceTexture localTexture;
/*     */   
/*     */   private ResourceTexture localTextureTilingH;
/*     */   
/*     */   private ResourceTexture localTextureTilingV;
/*     */   
/*     */   private ResourceTexture localBackgroundTexture;
/*     */   
/*     */   private ResourceTexture localBackgroundTexture2;
/*     */ 
/*     */   
/*     */   private final class TopBar
/*     */     extends FlexComponent
/*     */   {
/*     */     private static final int START_W = 28;
/*     */     
/*     */     private static final int END_W = 68;
/*     */     
/*     */     private static final int END_W_SMALL = 19;
/*     */     
/*     */     private static final int END_OVERLAP = 3;
/*     */     private static final int PADDING = 8;
/*     */     private static final int TPOS_START_X = 0;
/*     */     private static final int TPOS_START_Y = 112;
/*     */     private static final int TPOS_END_X = 28;
/*     */     private static final int TPOS_END_Y = 112;
/*     */     private static final int CLOSEBTN_W = 20;
/*     */     private static final int CLOSEBTN_H = 21;
/*     */     private static final int TPOS_TOPBAR_Y = 0;
/*     */     private static final int TOPBORDER_H = 21;
/*     */     
/*     */     TopBar(String name) {
/*  77 */       super(name);
/*  78 */       this.text = TextFont.getFixedSizeText();
/*  79 */       setSize(this.width, 21);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/*  86 */       int titleWidth, endWidth = (this.width < 220) ? 19 : 68;
/*  87 */       int fullTextWidth = this.text.getWidth(WWindow.this.title) + 16;
/*  88 */       int maxTextWidth = this.width - 28 - endWidth - 3 - 20 + 7;
/*  89 */       int leftPadding = 8;
/*  90 */       String shortTitle = WWindow.this.title;
/*     */ 
/*     */       
/*  93 */       if (fullTextWidth < maxTextWidth) {
/*     */         
/*  95 */         titleWidth = fullTextWidth;
/*     */       }
/*     */       else {
/*     */         
/*  99 */         int textOnlyWidth = fullTextWidth - 16;
/* 100 */         if (textOnlyWidth < maxTextWidth) {
/*     */ 
/*     */           
/* 103 */           leftPadding = (maxTextWidth - textOnlyWidth) / 2;
/* 104 */           titleWidth = textOnlyWidth + leftPadding * 2;
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 109 */           leftPadding = -2;
/* 110 */           titleWidth = maxTextWidth;
/*     */ 
/*     */           
/* 113 */           int len = WWindow.this.title.length();
/* 114 */           int chars = Math.min(Math.round(maxTextWidth / textOnlyWidth * len), len);
/* 115 */           chars = (chars > 2) ? chars : 2;
/* 116 */           shortTitle = WWindow.this.title.substring(0, chars);
/* 117 */           if (chars > 2 && chars < len)
/*     */           {
/* 119 */             shortTitle = shortTitle.concat("...");
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 125 */       drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 28, this.y, titleWidth, 21, 0, 21);
/*     */ 
/*     */       
/* 128 */       drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 28 + titleWidth - 3 + endWidth, this.y + 21 - 21, this.width - 28 + titleWidth - 3 + endWidth + 20, 21, 157, 21);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 134 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 28, 21, 0, 112, 28, 21);
/*     */ 
/*     */ 
/*     */       
/* 138 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 28 + titleWidth - 3, this.y, endWidth, 21, 28, 112, endWidth, 21);
/*     */ 
/*     */       
/* 141 */       if (WWindow.this.closeable) {
/*     */         
/* 143 */         if (WWindow.this.isCloseHovered) {
/* 144 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 20, this.y, 20, 21, 0, 133, 20, 21);
/*     */         } else {
/* 146 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 20, this.y, 20, 21, 21, 133, 20, 21);
/*     */         } 
/*     */       } else {
/*     */         
/* 150 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 20, this.y, 20, 21, 42, 133, 20, 21);
/*     */       } 
/*     */       
/* 153 */       this.text.moveTo(this.x + leftPadding + 28, this.y + (21 + this.text.getHeight()) / 2);
/* 154 */       this.text.paint(queue, shortTitle);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 160 */       if (xMouse < this.x + this.width - (WWindow.this.closeable ? 16 : 0)) {
/*     */         
/* 162 */         if (clickCount % 2 == 0)
/*     */         {
/* 164 */           WWindow.this.toggleSize();
/*     */         }
/*     */         else
/*     */         {
/* 168 */           WWindow.this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */         }
/*     */       
/* 171 */       } else if (WWindow.this.closeable) {
/*     */         
/* 173 */         WWindow.this.isClosing = true;
/* 174 */         WWindow.this.isCloseHovered = true;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void mouseDragged(int xMouse, int yMouse) {
/* 181 */       if (!WWindow.this.isClosing) {
/*     */         
/* 183 */         WWindow.this.dragger.mouseDragged(xMouse, yMouse);
/*     */       }
/* 185 */       else if (WWindow.this.closeable) {
/*     */         
/* 187 */         if (yMouse >= this.y && yMouse < this.y + 16 && xMouse >= this.x + this.width - (WWindow.this.closeable ? 16 : 0) && xMouse < this.x + this.width) {
/* 188 */           WWindow.this.isCloseHovered = true;
/*     */         } else {
/* 190 */           WWindow.this.isCloseHovered = false;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected void leftReleased(int xMouse, int yMouse) {
/* 197 */       if (!WWindow.this.isClosing) {
/*     */         
/* 199 */         WWindow.this.dragger.leftReleased(xMouse, yMouse);
/*     */       }
/* 201 */       else if (WWindow.this.closeable) {
/*     */         
/* 203 */         WWindow.this.isClosing = false;
/* 204 */         if (WWindow.this.isCloseHovered) {
/*     */           
/* 206 */           WWindow.this.closePressed();
/* 207 */           WWindow.this.isCloseHovered = false;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 215 */       WurmPopup popup = new WurmPopup("windowMenu", "Options", xMouse, yMouse);
/*     */       
/* 217 */       popup.addSeparator();
/*     */       
/* 219 */       WWindow.this.dragger.addContextMenuEntry(popup);
/*     */       
/* 221 */       hud.showPopupComponent(popup);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class SideBar
/*     */     extends FlexComponent
/*     */   {
/*     */     private static final int SIDE_WEST = 0;
/*     */     private static final int SIDE_EAST = 1;
/*     */     private final int side;
/*     */     
/*     */     SideBar(String name, int side) {
/* 233 */       super(name);
/* 234 */       this.side = side;
/* 235 */       setSize(3, this.height);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 242 */       if (this.side == 0) {
/* 243 */         drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y, 3, this.height, 0, 3);
/*     */       } else {
/* 245 */         drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y, 3, this.height, 3, 3);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final class SouthBar
/*     */     extends FlexComponent
/*     */   {
/*     */     private boolean resizing;
/*     */     
/*     */     private int xDragStartM;
/*     */     
/*     */     private int yDragStartM;
/*     */     
/*     */     private int xDragStartC;
/*     */     
/*     */     private int yDragStartC;
/*     */     
/*     */     private static final int TPOS_SOUTHBAR_Y = 21;
/*     */     
/*     */     private static final int START_W = 16;
/*     */     private static final int END_W = 16;
/*     */     private static final int TPOS_START_X = 0;
/*     */     private static final int TPOS_START_Y = 64;
/*     */     private static final int TPOS_END_X = 16;
/*     */     private static final int TPOS_END_Y = 64;
/*     */     private static final int RESZ_XOFFS = 32;
/*     */     
/*     */     SouthBar(String name) {
/* 275 */       super(name);
/* 276 */       if (WWindow.this.resizable) {
/* 277 */         setSize(this.width, 16);
/*     */       } else {
/* 279 */         setSize(this.width, 4);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 286 */       if (!WWindow.this.minimized) {
/*     */ 
/*     */         
/* 289 */         drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 16, this.y, this.width - 16 - 16, 16, 21, 16);
/*     */ 
/*     */ 
/*     */         
/* 293 */         if (WWindow.this.resizable)
/*     */         {
/* 295 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 16, 16, 32, 64, 16, 16);
/*     */           
/* 297 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 16, 48, 64, 16, 16);
/*     */         
/*     */         }
/*     */         else
/*     */         {
/* 302 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 16, 16, 0, 64, 16, 16);
/*     */           
/* 304 */           drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 16, 16, 64, 16, 16);
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 311 */         drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 16, this.y, this.width - 32, 4, 33, 4);
/*     */ 
/*     */         
/* 314 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 16, 4, 0, 76, 16, 4);
/* 315 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 4, 16, 76, 16, 4);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 322 */       if (!WWindow.this.dragger.isDisabled())
/*     */       {
/* 324 */         if (!WWindow.this.minimized && xMouse > this.x + this.width - (WWindow.this.resizable ? 16 : 0)) {
/*     */           
/* 326 */           this.xDragStartM = xMouse;
/* 327 */           this.yDragStartM = yMouse;
/* 328 */           this.xDragStartC = WWindow.this.width;
/* 329 */           this.yDragStartC = WWindow.this.height;
/* 330 */           this.resizing = true;
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void mouseDragged(int xMouse, int yMouse) {
/* 338 */       if (this.resizing) {
/*     */         
/* 340 */         int xd = xMouse - this.xDragStartM;
/* 341 */         int yd = yMouse - this.yDragStartM;
/* 342 */         int w = this.xDragStartC + xd;
/* 343 */         int h = this.yDragStartC + yd;
/* 344 */         if (w < 64)
/* 345 */           w = 64; 
/* 346 */         if (h < 32)
/* 347 */           h = 32; 
/* 348 */         if (WWindow.this.x + w > SCREEN_WIDTH)
/*     */         {
/* 350 */           w = SCREEN_WIDTH - WWindow.this.x;
/*     */         }
/* 352 */         if (WWindow.this.y + h > SCREEN_HEIGHT)
/*     */         {
/* 354 */           h = SCREEN_HEIGHT - WWindow.this.y;
/*     */         }
/* 356 */         WWindow.this.setSize(w, h);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void leftReleased(int xMouse, int yMouse) {
/* 363 */       if (this.resizing)
/*     */       {
/* 365 */         this.resizing = false;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setMinimized(boolean minimized) {
/* 371 */       if (WWindow.this.resizable && !minimized) {
/* 372 */         setSize(this.width, 16);
/*     */       } else {
/* 374 */         setSize(this.width, 4);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public int getMouseCursor(int xMouse, int yMouse) {
/* 380 */       if (!WWindow.this.minimized && xMouse > this.x + this.width - (WWindow.this.resizable ? 16 : 0))
/*     */       {
/* 382 */         return 2;
/*     */       }
/* 384 */       return 0;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class Middle
/*     */     extends WurmDecorator
/*     */   {
/*     */     Middle(String name, FlexComponent comp) {
/* 392 */       super(name, comp);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 398 */       float bgAlpha = Options.guiTransparancy.value() * 0.25F;
/*     */       
/* 400 */       drawTexture(queue, (Texture)backgroundTexture, this.r, this.g, this.b, bgAlpha, this.x, this.y, this.width, this.height, 0, 0, 2 * this.width, 2 * this.height);
/*     */       
/* 402 */       super.renderComponent(queue, alpha);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WWindow() {
/* 409 */     this((String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   WWindow(String _name) {
/* 415 */     this(_name, false);
/*     */   }
/*     */ 
/*     */   
/*     */   WWindow(String _name, boolean rememberOpenStatus) {
/* 420 */     super(_name);
/* 421 */     this.dragger = new DragController(this);
/* 422 */     this.resizable = true;
/* 423 */     this.closeable = true;
/* 424 */     this.rememberOpenStatus = rememberOpenStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setComponent(FlexComponent component, int dir) {
/* 430 */     if (dir == 2)
/*     */     {
/* 432 */       if (component instanceof SouthBar) {
/*     */         
/* 434 */         this.southBar = (SouthBar)component;
/*     */       }
/*     */       else {
/*     */         
/* 438 */         GameCrashedException.warn("Attempted to set " + component + " as incompatible south child of " + this);
/*     */         
/*     */         return;
/*     */       } 
/*     */     }
/* 443 */     super.setComponent(component, dir);
/*     */   }
/*     */ 
/*     */   
/*     */   void setComponent(FlexComponent newComponent) {
/* 448 */     this.mainComponent = newComponent;
/*     */     
/* 450 */     setComponent(new TopBar(this.name + "'s top"), 0);
/* 451 */     setComponent(new Middle(this.name + "'s middle", this.mainComponent), 4);
/* 452 */     setComponent(new SideBar(this.name + "'s left", 0), 3);
/* 453 */     setComponent(new SideBar(this.name + "'s right", 1), 1);
/* 454 */     setComponent(new SouthBar(this.name + "'s bottom"), 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final FlexComponent getComponent() {
/* 463 */     return this.mainComponent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void closePressed() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void toggleSize() {
/*     */     int newHeight;
/* 477 */     this.inLayout = true;
/*     */     
/* 479 */     this.minimized = !this.minimized;
/* 480 */     this.southBar.setMinimized(this.minimized);
/*     */ 
/*     */     
/* 483 */     if (this.minimized) {
/*     */       
/* 485 */       newHeight = 25;
/*     */       
/* 487 */       this.storedHeight = this.height;
/*     */     }
/*     */     else {
/*     */       
/* 491 */       newHeight = this.storedHeight;
/*     */     } 
/*     */     
/* 494 */     int newY = this.y;
/* 495 */     if (this.y + this.height == SCREEN_HEIGHT)
/*     */     {
/* 497 */       newY = SCREEN_HEIGHT - newHeight;
/*     */     }
/*     */     
/* 500 */     this.inLayout = false;
/*     */     
/* 502 */     setLocation(this.x, newY, this.width, newHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   final void setTitle(String title) {
/* 507 */     this.title = title;
/*     */   }
/*     */ 
/*     */   
/*     */   final String getTitle() {
/* 512 */     return this.title;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final WindowPosition createPositionHints() {
/* 518 */     int fullHeight = this.minimized ? this.storedHeight : this.height;
/*     */     
/* 520 */     int flags = 0;
/* 521 */     if (this.minimized)
/* 522 */       flags |= 0x1; 
/* 523 */     if (this.dragger.isDisabled())
/* 524 */       flags |= 0x2; 
/* 525 */     if (this.rememberOpenStatus && hud.isComponentEnabled(this)) {
/* 526 */       flags |= 0x4;
/*     */     }
/* 528 */     return new WindowPosition(this.x, this.y, this.width, fullHeight, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void restorePositionHints(WindowPosition pos) {
/* 537 */     int activeHeight, fullHeight = Math.max(50, pos.height);
/*     */     
/* 539 */     this.minimized = ((pos.flags & 0x1) > 0);
/* 540 */     this.dragger.setDisabled(((pos.flags & 0x2) > 0));
/*     */     
/* 542 */     if (this.rememberOpenStatus && (pos.flags & 0x4) > 0) {
/* 543 */       hud.toggleComponent(this);
/*     */     }
/*     */     
/* 546 */     if (this.minimized) {
/*     */       
/* 548 */       activeHeight = 25;
/* 549 */       this.southBar.setMinimized(this.minimized);
/* 550 */       this.storedHeight = fullHeight;
/*     */     }
/*     */     else {
/*     */       
/* 554 */       activeHeight = fullHeight;
/*     */     } 
/*     */     
/* 557 */     if (this.resizable) {
/* 558 */       setLocation(pos.x, pos.y, Math.max(50, pos.width), activeHeight);
/*     */     } else {
/* 560 */       setLocation(pos.x, pos.y, this.width, this.height);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setBackgroundTexture(String themeName) {
/* 565 */     this.localTexture = ResourceTextureLoader.getNearestTexture("img.gui.panel.".concat(themeName));
/* 566 */     this.localTextureTilingV = ResourceTextureLoader.getNearestTexture("img.gui.tilingvertical.".concat(themeName));
/* 567 */     this.localTextureTilingH = ResourceTextureLoader.getNearestTexture("img.gui.tilinghorizontal.".concat(themeName));
/* 568 */     this.localBackgroundTexture = ResourceTextureLoader.getNearestTexture("img.gui.background.".concat(themeName));
/* 569 */     this.localBackgroundTexture2 = ResourceTextureLoader.getNearestTexture("img.gui.background2.".concat(themeName));
/* 570 */     this.useLocalTextures = (this.localTexture != null && this.localTextureTilingV != null && this.localTextureTilingH != null && this.localBackgroundTexture != null && this.localBackgroundTexture2 != null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */