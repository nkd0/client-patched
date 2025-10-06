/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class WurmScrollPanel
/*     */   extends WurmBorderPanel
/*     */ {
/*     */   private static final int SLIDER_MINIMUM_SIZE = 16;
/*     */   private static final int ARROW_TEXTURE_SIZE = 12;
/*     */   private static final int ARROW_BUTTON_SIZE = 12;
/*     */   final FlexComponent content;
/*     */   final Offsetter offs;
/*  29 */   int xo = 0;
/*     */   
/*  31 */   int yo = 0;
/*     */   final AbstractScrollBar horizontalScrollBar;
/*     */   final AbstractScrollBar verticalScrollBar;
/*     */   boolean stickyBottom = false;
/*     */   boolean isAtBottom = false;
/*     */   
/*     */   private enum ScrollBarPosition
/*     */   {
/*  39 */     OUTSIDE, ARROW_LESS, ARROW_MORE, BAR_LESS, BAR_MORE, SLIDER;
/*     */   }
/*     */ 
/*     */   
/*     */   private abstract class AbstractScrollBar
/*     */     extends FlexComponent
/*     */   {
/*     */     static final int ARROW_UP_X = 96;
/*     */     
/*     */     static final int ARROW_RIGHT_X = 128;
/*     */     
/*     */     static final int ARROW_DOWN_X = 160;
/*     */     
/*     */     static final int ARROW_LEFT_X = 192;
/*     */     
/*     */     static final int SCROLL_VER_X = 80;
/*     */     
/*     */     static final int SCROLL_VER_SLIDER_Y = 0;
/*     */     
/*     */     static final int SCROLL_HOR_Y = 0;
/*     */     
/*     */     static final int SCROLL_HOR_SLIDER_X = 64;
/*     */     
/*     */     private int dragStartMouse;
/*     */     
/*     */     private int dragStartOffset;
/*     */     
/*     */     private boolean dragging = false;
/*     */     
/*     */     private boolean holding = false;
/*     */     
/*     */     private long holdStart;
/*     */     private int holdVal;
/*     */     
/*     */     AbstractScrollBar(String name) {
/*  74 */       super(name, 0, 0, 12, 12);
/*     */     }
/*     */ 
/*     */     
/*     */     abstract int getContentSize();
/*     */ 
/*     */     
/*     */     abstract int getOffsetterSize();
/*     */     
/*     */     abstract int getOwnSize();
/*     */     
/*     */     final int getAvailableScrollBarSize() {
/*  86 */       return getOwnSize() - 24;
/*     */     }
/*     */     
/*     */     final int getFreeScrollBarSize() {
/*  90 */       return getAvailableScrollBarSize() - getSliderSize();
/*     */     }
/*     */     
/*     */     final int getHiddenContentSize() {
/*  94 */       return Math.max(0, getContentSize() - getOffsetterSize());
/*     */     }
/*     */ 
/*     */     
/*     */     final int getSliderOffset() {
/*  99 */       int hiddenSize = getHiddenContentSize();
/*     */       
/* 101 */       if (hiddenSize == 0)
/*     */       {
/* 103 */         return 0;
/*     */       }
/*     */       
/* 106 */       int zo = getOffset();
/* 107 */       int remainingScrollbar = getFreeScrollBarSize();
/*     */       
/* 109 */       return zo * remainingScrollbar / hiddenSize;
/*     */     }
/*     */ 
/*     */     
/*     */     abstract int getScrollStep();
/*     */ 
/*     */     
/*     */     abstract int getScrollPage();
/*     */ 
/*     */     
/*     */     abstract int getOffset();
/*     */ 
/*     */     
/*     */     abstract int getOwnCoordinate();
/*     */     
/*     */     abstract int getMouseCoordinate(int param1Int1, int param1Int2);
/*     */     
/*     */     abstract void scrollTo(int param1Int);
/*     */     
/*     */     final void scrollDistance(int distance) {
/* 129 */       scrollTo(getOffset() + distance);
/*     */     }
/*     */ 
/*     */     
/*     */     final WurmScrollPanel.ScrollBarPosition getPosition(int xMouse, int yMouse) {
/* 134 */       if (xMouse < this.x || xMouse >= this.x + this.width || yMouse < this.y || yMouse >= this.y + this.height)
/*     */       {
/* 136 */         return WurmScrollPanel.ScrollBarPosition.OUTSIDE;
/*     */       }
/*     */       
/* 139 */       int zMouse = getMouseCoordinate(xMouse, yMouse);
/* 140 */       int z = getOwnCoordinate();
/* 141 */       int zSize = getOwnSize();
/*     */       
/* 143 */       if (zMouse < z + 12)
/*     */       {
/* 145 */         return WurmScrollPanel.ScrollBarPosition.ARROW_LESS;
/*     */       }
/* 147 */       if (zMouse > z + zSize - 12)
/*     */       {
/* 149 */         return WurmScrollPanel.ScrollBarPosition.ARROW_MORE;
/*     */       }
/*     */       
/* 152 */       int hiddenSize = getHiddenContentSize();
/*     */ 
/*     */       
/* 155 */       if (hiddenSize == 0)
/*     */       {
/* 157 */         return WurmScrollPanel.ScrollBarPosition.SLIDER;
/*     */       }
/*     */       
/* 160 */       int sliderOffset = getSliderOffset();
/*     */       
/* 162 */       int zSliderMin = z + 12 + sliderOffset;
/* 163 */       int zSliderMax = zSliderMin + getSliderSize();
/*     */       
/* 165 */       if (zMouse <= zSliderMin)
/*     */       {
/* 167 */         return WurmScrollPanel.ScrollBarPosition.BAR_LESS;
/*     */       }
/* 169 */       if (zMouse >= zSliderMax)
/*     */       {
/* 171 */         return WurmScrollPanel.ScrollBarPosition.BAR_MORE;
/*     */       }
/*     */ 
/*     */       
/* 175 */       return WurmScrollPanel.ScrollBarPosition.SLIDER;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected final int getSliderSize() {
/* 183 */       int sliderSize, availableScrollBarSize = getAvailableScrollBarSize();
/* 184 */       int hiddenContent = getHiddenContentSize();
/*     */       
/* 186 */       if (hiddenContent == 0)
/*     */       {
/* 188 */         return availableScrollBarSize;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 194 */       int offsetSize = getOffsetterSize();
/* 195 */       int contentSize = getContentSize();
/*     */ 
/*     */       
/* 198 */       if (contentSize > offsetSize) {
/*     */         
/* 200 */         sliderSize = availableScrollBarSize * offsetSize / contentSize;
/*     */       }
/*     */       else {
/*     */         
/* 204 */         sliderSize = availableScrollBarSize;
/*     */       } 
/*     */ 
/*     */       
/* 208 */       if (sliderSize < 16)
/*     */       {
/* 210 */         return 16;
/*     */       }
/*     */       
/* 213 */       return sliderSize;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public final void gameTick() {
/* 219 */       if (this.holding)
/*     */       {
/* 221 */         if (System.currentTimeMillis() > this.holdStart + 250L)
/*     */         {
/* 223 */           scrollDistance(this.holdVal);
/*     */         }
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void mouseDragged(int xMouse, int yMouse) {
/* 231 */       if (!this.dragging) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 236 */       int hiddenSize = getHiddenContentSize();
/*     */       
/* 238 */       if (hiddenSize == 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       int remainingScrollbar = getFreeScrollBarSize();
/* 250 */       int mousePixelsMoved = getMouseCoordinate(xMouse, yMouse) - this.dragStartMouse;
/*     */       
/* 252 */       int newPos = this.dragStartOffset + mousePixelsMoved * hiddenSize / remainingScrollbar;
/* 253 */       scrollTo(newPos);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 259 */       this.dragging = false;
/* 260 */       this.holding = false;
/*     */       
/* 262 */       WurmScrollPanel.ScrollBarPosition pos = getPosition(xMouse, yMouse);
/*     */       
/* 264 */       switch (pos) {
/*     */         case OUTSIDE:
/*     */           return;
/*     */ 
/*     */         
/*     */         case ARROW_LESS:
/* 270 */           this.holding = true;
/* 271 */           this.holdStart = System.currentTimeMillis();
/* 272 */           this.holdVal = -1 * getScrollStep();
/* 273 */           scrollDistance(this.holdVal);
/*     */           break;
/*     */         case ARROW_MORE:
/* 276 */           this.holding = true;
/* 277 */           this.holdStart = System.currentTimeMillis();
/* 278 */           this.holdVal = getScrollStep();
/* 279 */           scrollDistance(this.holdVal);
/*     */           break;
/*     */         case BAR_LESS:
/* 282 */           scrollDistance(-1 * getScrollPage());
/*     */           break;
/*     */         case BAR_MORE:
/* 285 */           scrollDistance(getScrollPage());
/*     */           break;
/*     */         case SLIDER:
/* 288 */           this.dragging = true;
/* 289 */           this.dragStartMouse = getMouseCoordinate(xMouse, yMouse);
/* 290 */           this.dragStartOffset = getOffset();
/*     */           break;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void leftReleased(int xMouse, int yMouse) {
/* 300 */       this.dragging = false;
/* 301 */       this.holding = false;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final class VScrollBar
/*     */     extends AbstractScrollBar
/*     */   {
/*     */     private static final int TPOS_SCROLL_X = 6;
/*     */     
/*     */     private static final int TPOS_HANDLE_X = 18;
/*     */ 
/*     */     
/*     */     VScrollBar(String name) {
/* 315 */       super(name);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 321 */       int sliderSize = getSliderSize();
/* 322 */       int sliderOffset = getSliderOffset();
/*     */       
/* 324 */       int padTop = 8;
/* 325 */       int padBottom = 8;
/*     */ 
/*     */       
/* 328 */       drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y + 12, 12, this.height - 24, 6, 12);
/*     */ 
/*     */ 
/*     */       
/* 332 */       drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y + 12 + sliderOffset + 8, 12, sliderSize - 8 - 8, 18, 12);
/*     */ 
/*     */ 
/*     */       
/* 336 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 12, 12, 96, 0, 12, 12);
/*     */ 
/*     */ 
/*     */       
/* 340 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 12, 12, 12, 160, 0, 12, 12);
/*     */ 
/*     */ 
/*     */       
/* 344 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + 12 + sliderOffset, 12, 8, 80, 0, 12, 8);
/*     */ 
/*     */ 
/*     */       
/* 348 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + 12 + sliderOffset + sliderSize - 8, 12, 8, 80, 8, 12, 8);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int getContentSize() {
/* 355 */       return WurmScrollPanel.this.content.height;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getMouseCoordinate(int xMouse, int yMouse) {
/* 361 */       return yMouse;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOffsetterSize() {
/* 367 */       return WurmScrollPanel.this.offs.height;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOwnSize() {
/* 373 */       return this.height;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOwnCoordinate() {
/* 379 */       return this.y;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOffset() {
/* 385 */       return WurmScrollPanel.this.yo;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getScrollPage() {
/* 391 */       return this.height;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getScrollStep() {
/* 397 */       return this.text.getHeight();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void scrollTo(int newPos) {
/* 403 */       int hiddenSize = getHiddenContentSize();
/*     */       
/* 405 */       WurmScrollPanel.this.isAtBottom = false;
/*     */       
/* 407 */       if (newPos >= hiddenSize) {
/*     */         
/* 409 */         newPos = hiddenSize;
/* 410 */         WurmScrollPanel.this.isAtBottom = true;
/*     */       } 
/* 412 */       if (newPos < 0)
/*     */       {
/* 414 */         newPos = 0;
/*     */       }
/*     */       
/* 417 */       if (WurmScrollPanel.this.yo != newPos) {
/*     */         
/* 419 */         WurmScrollPanel.this.yo = newPos;
/* 420 */         WurmScrollPanel.this.offs.layout();
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final class HScrollBar
/*     */     extends AbstractScrollBar
/*     */   {
/*     */     private static final int TPOS_SCROLL_Y = 37;
/*     */     
/*     */     private static final int TPOS_HANDLE_Y = 49;
/*     */     
/*     */     HScrollBar(String name) {
/* 434 */       super(name);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 440 */       int sliderSize = getSliderSize();
/* 441 */       int sliderOffset = getSliderOffset();
/*     */       
/* 443 */       int padLeft = 8;
/* 444 */       int padRight = 8;
/*     */ 
/*     */       
/* 447 */       drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y, this.width - 24, 12, 37, 12);
/*     */ 
/*     */       
/* 450 */       drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12 + sliderOffset + 8, this.y, sliderSize - 8 - 8, 12, 49, 12);
/*     */ 
/*     */ 
/*     */       
/* 454 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 12, 12, 192, 0, 12, 12);
/*     */ 
/*     */       
/* 457 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 12, this.y, 12, 12, 128, 0, 12, 12);
/*     */ 
/*     */ 
/*     */       
/* 461 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 12 + sliderOffset, this.y, 8, 12, 64, 0, 8, 12);
/*     */ 
/*     */       
/* 464 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 12 + sliderOffset + sliderSize - 8, this.y, 8, 12, 72, 0, 8, 12);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int getContentSize() {
/* 471 */       return WurmScrollPanel.this.content.width;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getMouseCoordinate(int xMouse, int yMouse) {
/* 477 */       return xMouse;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOffset() {
/* 483 */       return WurmScrollPanel.this.xo;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOffsetterSize() {
/* 489 */       return WurmScrollPanel.this.offs.width;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOwnSize() {
/* 495 */       return this.width;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getOwnCoordinate() {
/* 501 */       return this.x;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getScrollPage() {
/* 507 */       return this.width;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int getScrollStep() {
/* 513 */       return 16;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void scrollTo(int newPos) {
/* 519 */       int hiddenSize = getHiddenContentSize();
/*     */       
/* 521 */       if (newPos < 0) {
/*     */         
/* 523 */         newPos = 0;
/*     */       }
/* 525 */       else if (newPos >= hiddenSize) {
/*     */         
/* 527 */         newPos = hiddenSize;
/*     */       } 
/*     */       
/* 530 */       if (newPos != WurmScrollPanel.this.xo) {
/*     */         
/* 532 */         WurmScrollPanel.this.xo = newPos;
/* 533 */         WurmScrollPanel.this.offs.layout();
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private final class Offsetter
/*     */     extends WurmDecorator
/*     */   {
/*     */     Offsetter() {
/* 542 */       super(WurmScrollPanel.this.content);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void performLayout() {
/* 551 */       int w = (WurmScrollPanel.this.horizontalScrollBar != null) ? WurmScrollPanel.this.content.width : this.width;
/* 552 */       int h = (WurmScrollPanel.this.verticalScrollBar != null) ? WurmScrollPanel.this.content.height : this.height;
/*     */       
/* 554 */       validate();
/*     */       
/* 556 */       WurmScrollPanel.this.content.setLocation(this.x - WurmScrollPanel.this.xo, this.y - WurmScrollPanel.this.yo, w, h);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void childResized(FlexComponent child) {
/* 562 */       if (validate())
/*     */       {
/* 564 */         layout();
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     void scrollToBottom() {
/* 570 */       WurmScrollPanel.this.yo = WurmScrollPanel.this.verticalScrollBar.getHiddenContentSize();
/* 571 */       WurmScrollPanel.this.isAtBottom = true;
/* 572 */       layout();
/*     */     }
/*     */ 
/*     */     
/*     */     boolean validate() {
/* 577 */       boolean changed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 582 */       if (WurmScrollPanel.this.verticalScrollBar != null) {
/*     */         
/* 584 */         int vHidden = WurmScrollPanel.this.verticalScrollBar.getHiddenContentSize();
/* 585 */         if ((WurmScrollPanel.this.stickyBottom && WurmScrollPanel.this.isAtBottom && WurmScrollPanel.this.yo < vHidden) || WurmScrollPanel.this.yo > vHidden) {
/*     */           
/* 587 */           WurmScrollPanel.this.yo = vHidden;
/* 588 */           WurmScrollPanel.this.isAtBottom = true;
/* 589 */           changed = true;
/*     */         } 
/*     */       } 
/*     */       
/* 593 */       if (WurmScrollPanel.this.horizontalScrollBar != null) {
/*     */         
/* 595 */         int hHidden = WurmScrollPanel.this.horizontalScrollBar.getHiddenContentSize();
/* 596 */         if (WurmScrollPanel.this.xo > hHidden) {
/*     */           
/* 598 */           WurmScrollPanel.this.xo = hHidden;
/* 599 */           changed = true;
/*     */         } 
/*     */       } 
/*     */       
/* 603 */       return changed;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   WurmScrollPanel(FlexComponent component) {
/* 609 */     this((String)null, component);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmScrollPanel(String name, FlexComponent component) {
/* 614 */     this(name, component, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmScrollPanel(FlexComponent component, boolean hasHorizontalScrollBar, boolean hasVerticalScrollBar) {
/* 619 */     this((String)null, component, hasHorizontalScrollBar, hasVerticalScrollBar);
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
/*     */   WurmScrollPanel(String name, FlexComponent component, boolean hasHorizontalScrollBar, boolean hasVerticalScrollBar) {
/* 631 */     super(name);
/*     */     
/* 633 */     this.content = component;
/* 634 */     this.horizontalScrollBar = hasHorizontalScrollBar ? new HScrollBar(name + "'s hscroll") : null;
/* 635 */     this.verticalScrollBar = hasVerticalScrollBar ? new VScrollBar(name + "'s vscroll") : null;
/* 636 */     this.offs = new Offsetter();
/* 637 */     this.overlapOrder = 1;
/*     */     
/* 639 */     if (this.verticalScrollBar != null)
/* 640 */       setComponent(this.verticalScrollBar, 1); 
/* 641 */     if (this.horizontalScrollBar != null) {
/* 642 */       setComponent(this.horizontalScrollBar, 2);
/*     */     }
/* 644 */     WurmBorderPanel bp = new WurmBorderPanel("Scroll pane main panel");
/* 645 */     bp.setComponent(this.offs, 4);
/* 646 */     setComponent(bp, 4);
/*     */     
/* 648 */     if (this.verticalScrollBar != null)
/*     */     {
/* 650 */       this.isAtBottom = (this.verticalScrollBar.getHiddenContentSize() == 0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {
/* 657 */     if (this.verticalScrollBar != null)
/*     */     {
/* 659 */       this.verticalScrollBar.scrollDistance(wheelDelta * 8);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void scrollDownTo(int distance) {
/* 665 */     if (this.verticalScrollBar != null)
/*     */     {
/* 667 */       this.verticalScrollBar.scrollTo(distance);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void scrollDownToBottom() {
/* 673 */     if (this.verticalScrollBar != null)
/*     */     {
/* 675 */       this.offs.scrollToBottom();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmScrollPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */