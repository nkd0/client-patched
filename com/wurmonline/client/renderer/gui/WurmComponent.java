/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.Locale;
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
/*     */ public abstract class WurmComponent
/*     */ {
/*     */   static final int SMALL_ICON_SIZE = 16;
/*     */   static final int LARGE_ICON_SIZE = 32;
/*     */   static final int DEFAULT_ICON_SIZE = 16;
/*     */   static int SCREEN_WIDTH;
/*     */   static int SCREEN_HEIGHT;
/*     */   static HeadsUpDisplay hud;
/*     */   public static final int MOUSE_CURSOR_NORMAL = 0;
/*     */   public static final int MOUSE_CURSOR_HAND = 1;
/*     */   public static final int MOUSE_CURSOR_RESIZE = 2;
/*     */   public static final int MOUSE_CURSOR_DRAGGING = 3;
/*  38 */   static final int fontSize = Options.fontSizeDefault.value();
/*  39 */   TextFont text = TextFont.getText();
/*  40 */   TextFont textBold = TextFont.getBoldText();
/*     */   
/*     */   int x;
/*     */   
/*     */   int y;
/*     */   
/*     */   int width;
/*     */   
/*     */   int height;
/*     */   
/*  50 */   float r = 1.0F;
/*     */   
/*  52 */   float g = 1.0F;
/*     */   
/*  54 */   float b = 1.0F;
/*     */   
/*     */   WurmComponent parent;
/*     */   
/*     */   public final String name;
/*     */   
/*     */   static ResourceTexture panelTexture;
/*     */   static ResourceTexture panelTextureTilingH;
/*     */   static ResourceTexture panelTextureTilingV;
/*     */   static ResourceTexture backgroundTexture;
/*     */   static ResourceTexture backgroundTexture2;
/*     */   protected static final float TEX_SIZE_PANEL = 256.0F;
/*     */   protected static final float TEX_SIZE_TILING_H = 256.0F;
/*     */   protected static final float TEX_SIZE_TILING_V = 64.0F;
/*     */   public static final float TEX_SIZE_BACKGROUND2 = 64.0F;
/*  69 */   private short id = 0;
/*     */   
/*  71 */   private static final Matrix modelMatrix = new Matrix();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WurmComponent() {
/*  79 */     this(null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   WurmComponent(String _name) {
/*  85 */     this((short)0, _name, 0, 0, 64, 64);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WurmComponent(int x, int y, int width, int height) {
/*  95 */     this((short)0, null, x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WurmComponent(String _name, int x, int y, int width, int height) {
/* 101 */     this((short)0, _name, x, y, width, height);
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
/*     */   WurmComponent(short id, String _name, int x, int y, int width, int height) {
/* 114 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/* 116 */       this.name = _name;
/*     */     }
/*     */     else {
/*     */       
/* 120 */       this.name = null;
/*     */     } 
/* 122 */     this.x = x;
/* 123 */     this.y = y;
/* 124 */     this.width = width;
/* 125 */     this.height = height;
/*     */   }
/*     */ 
/*     */   
/*     */   static final void preInit(HeadsUpDisplay theHud) {
/* 130 */     SCREEN_WIDTH = Options.screenSettings.width;
/* 131 */     SCREEN_HEIGHT = Options.screenSettings.height;
/* 132 */     if (SCREEN_WIDTH == 0)
/* 133 */       SCREEN_WIDTH = 640; 
/* 134 */     if (SCREEN_HEIGHT == 0)
/* 135 */       SCREEN_HEIGHT = 480; 
/* 136 */     hud = theHud;
/*     */     
/* 138 */     IconLoader.initIcons();
/*     */   }
/*     */ 
/*     */   
/*     */   static final void init(int width, int height) {
/* 143 */     SCREEN_WIDTH = width;
/* 144 */     SCREEN_HEIGHT = height;
/*     */     
/* 146 */     String themeName = Options.guiSkins.options[Options.guiSkins.value()].toLowerCase(Locale.ENGLISH).replace(" ", "");
/* 147 */     panelTexture = ResourceTextureLoader.getNearestTexture("img.gui.panel.".concat(themeName));
/* 148 */     panelTextureTilingV = ResourceTextureLoader.getNearestTexture("img.gui.tilingvertical.".concat(themeName));
/* 149 */     panelTextureTilingH = ResourceTextureLoader.getNearestTexture("img.gui.tilinghorizontal.".concat(themeName));
/* 150 */     backgroundTexture = ResourceTextureLoader.getNearestTexture("img.gui.background.".concat(themeName));
/* 151 */     backgroundTexture2 = ResourceTextureLoader.getNearestTexture("img.gui.background2.".concat(themeName));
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
/*     */   protected void renderComponent(Queue queue, float alpha) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void render(Queue queue, float alpha) {
/*     */     try {
/* 173 */       if (HeadsUpDisplay.scissor.pushClip(this.x, this.y, this.width, this.height)) {
/* 174 */         renderComponent(queue, alpha);
/*     */       }
/*     */     } finally {
/*     */       
/* 178 */       HeadsUpDisplay.scissor.popClip();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(int newX, int newY) {
/* 189 */     if (this.x == newX && this.y == newY)
/*     */       return; 
/* 191 */     setLocation(newX, newY, this.width, this.height);
/*     */   }
/*     */ 
/*     */   
/*     */   void setSize(int newWidth, int newHeight) {
/* 196 */     if (this.width == newWidth && this.height == newHeight)
/*     */       return; 
/* 198 */     setLocation(this.x, this.y, newWidth, newHeight);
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
/*     */   public void setInitialSize(int rawWidth, int rawHeight, boolean fontScale) {
/* 211 */     setInitialSize(rawWidth, rawHeight, fontScale, 0.5F);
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
/*     */   public void setInitialSize(int rawWidth, int rawHeight, boolean fontScale, float xAlignment) {
/* 225 */     setInitialSize(rawWidth, rawHeight, fontScale, xAlignment, 0.5F);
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
/*     */   public void setInitialSize(int rawWidth, int rawHeight, boolean fontScale, float xAlignment, float yAlignment) {
/* 240 */     setInitialSize(rawWidth, rawHeight, fontScale, false, xAlignment, yAlignment);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialSize(int rawWidth, int rawHeight, boolean fontScaleW, boolean fontScaleH, float xAlignment, float yAlignment) {
/*     */     int initialWidth, initialHeight;
/* 248 */     if (fontScaleW) {
/* 249 */       initialWidth = rawWidth * Options.fontSizeDefault.value() / Options.fontSizeDefault.defaultValue;
/*     */     } else {
/* 251 */       initialWidth = rawWidth;
/*     */     } 
/* 253 */     if (fontScaleH) {
/*     */       
/* 255 */       if (Options.fontSizeDefault.value() > Options.fontSizeDefault.defaultValue) {
/* 256 */         initialHeight = rawHeight * Options.fontSizeDefault.value() / Options.fontSizeDefault.defaultValue;
/*     */       } else {
/* 258 */         initialHeight = rawHeight;
/*     */       } 
/*     */     } else {
/* 261 */       initialHeight = rawHeight;
/*     */     } 
/* 263 */     int initialX = Math.round((SCREEN_WIDTH - initialWidth) * xAlignment);
/* 264 */     int initialY = Math.round((SCREEN_HEIGHT - initialHeight) * yAlignment);
/*     */     
/* 266 */     setLocation(initialX, initialY, initialWidth, initialHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract void setLocation(int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*     */   
/*     */   public final boolean setLocation2(int newX, int newY, int newWidth, int newHeight) {
/* 273 */     if (this.x == newX && this.y == newY && this.width == newWidth && this.height == newHeight)
/*     */     {
/* 275 */       return false;
/*     */     }
/*     */     
/* 278 */     if (this.parent == null) {
/*     */       
/* 280 */       if (newWidth > SCREEN_WIDTH)
/* 281 */         newWidth = SCREEN_WIDTH; 
/* 282 */       if (newHeight > SCREEN_HEIGHT) {
/* 283 */         newHeight = SCREEN_HEIGHT;
/*     */       }
/* 285 */       if (newX < 0)
/* 286 */         newX = 0; 
/* 287 */       if (newY < 0)
/* 288 */         newY = 0; 
/* 289 */       if (newX + newWidth > SCREEN_WIDTH)
/* 290 */         newX = SCREEN_WIDTH - newWidth; 
/* 291 */       if (newY + newHeight > SCREEN_HEIGHT) {
/* 292 */         newY = SCREEN_HEIGHT - newHeight;
/*     */       }
/* 294 */       if (this.x == newX && this.y == newY && this.width == newWidth && this.height == newHeight)
/*     */       {
/* 296 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 300 */     if (newWidth < 0)
/* 301 */       newWidth = 0; 
/* 302 */     if (newHeight < 0) {
/* 303 */       newHeight = 0;
/*     */     }
/* 305 */     this.x = newX;
/* 306 */     this.y = newY;
/* 307 */     this.width = newWidth;
/* 308 */     this.height = newHeight;
/*     */     
/* 310 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent component) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean contains(int xp, int yp) {
/* 324 */     return (xp > this.x && yp > this.y && xp <= this.x + this.width && yp <= this.y + this.height);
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
/*     */ 
/*     */   
/*     */   void drawTexture(Queue queue, Texture texture, float cr, float cg, float cb, float ca, int xx, int yy, int w, int h, int u, int v, int uw, int vh) {
/* 343 */     Renderer.texturedQuadAlphaBlend(queue, texture, cr, cg, cb, ca, xx, yy, w, h, u / 256.0F, v / 256.0F, uw / 256.0F, vh / 256.0F);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawTexTilingH(Queue queue, Texture texture, float cr, float cg, float cb, float ca, int xx, int yy, int w, int h, int v, int vh) {
/* 363 */     Renderer.texturedQuadAlphaBlend(queue, texture, cr, cg, cb, ca, xx, yy, w, h, 0.0F, v / 256.0F, w / 256.0F, vh / 256.0F);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawTexTilingV(Queue queue, Texture texture, float cr, float cg, float cb, float ca, int xx, int yy, int w, int h, int u, int uw) {
/* 383 */     Renderer.texturedQuadAlphaBlend(queue, texture, cr, cg, cb, ca, xx, yy, w, h, u / 64.0F, 0.0F, uw / 64.0F, h / 64.0F);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillRect(Queue queue, float cr, float cg, float cb, float ca, int xx, int yy, int w, int h) {
/* 403 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 405 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/*     */     
/* 407 */     p.setColor(cr, cg, cb, ca);
/* 408 */     p.program = null;
/* 409 */     p.vertex = Primitive.staticVertexSquare2D;
/* 410 */     p.index = null;
/* 411 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 412 */     p.num = 2;
/* 413 */     p.lightManager = null;
/* 414 */     p.texture[0] = null;
/* 415 */     p.texture[1] = null;
/* 416 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 417 */     p.offset = 0;
/* 418 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 420 */     modelMatrix.fromTranslationAndNonUniformScale(xx, yy, 0.0F, w, h, 0.0F);
/* 421 */     queue.queue(p, modelMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillInvertRect(Queue queue, float cr, float cg, float cb, float ca, int xx, int yy, int w, int h) {
/* 429 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 431 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/*     */     
/* 433 */     p.setColor(cr, cg, cb, ca);
/* 434 */     p.blendmode = Primitive.BlendMode.DSTINVERT;
/* 435 */     p.program = null;
/* 436 */     p.vertex = Primitive.staticVertexSquare2D;
/* 437 */     p.index = null;
/* 438 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 439 */     p.num = 2;
/* 440 */     p.lightManager = null;
/* 441 */     p.texture[0] = null;
/* 442 */     p.texture[1] = null;
/* 443 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 444 */     p.offset = 0;
/* 445 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 447 */     modelMatrix.fromTranslationAndNonUniformScale(xx, yy, 0.0F, w, h, 0.0F);
/* 448 */     queue.queue(p, modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   void setColor(float r, float g, float b) {
/* 453 */     this.r = r;
/* 454 */     this.g = g;
/* 455 */     this.b = b;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract WurmComponent getComponentAt(int paramInt1, int paramInt2);
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 462 */     if (this.parent != null) {
/* 463 */       this.parent.pick(pickData, xMouse, yMouse);
/*     */     }
/*     */   }
/*     */   
/*     */   int getMouseCursor(int xMouse, int yMouse) {
/* 468 */     if (this.parent != null)
/* 469 */       return this.parent.getMouseCursor(xMouse, yMouse); 
/* 470 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void ensureVisible() {
/* 480 */     int newX = this.x;
/* 481 */     int newY = this.y;
/* 482 */     int newWidth = this.width;
/* 483 */     int newHeight = this.height;
/*     */     
/* 485 */     if (newWidth > SCREEN_WIDTH)
/* 486 */       newWidth = SCREEN_WIDTH; 
/* 487 */     if (newHeight > SCREEN_HEIGHT) {
/* 488 */       newHeight = SCREEN_HEIGHT;
/*     */     }
/* 490 */     if (newX < 0)
/* 491 */       newX = 0; 
/* 492 */     if (newY < 0)
/* 493 */       newY = 0; 
/* 494 */     if (newX + newWidth > SCREEN_WIDTH)
/* 495 */       newX = SCREEN_WIDTH - newWidth; 
/* 496 */     if (newY + newHeight > SCREEN_HEIGHT) {
/* 497 */       newY = SCREEN_HEIGHT - newHeight;
/*     */     }
/* 499 */     setLocation(newX, newY, newWidth, newHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   void itemDropped(int xMouse, int yMouse, DraggableComponent draggedItem) {
/* 504 */     if (this.parent != null) {
/* 505 */       this.parent.itemDropped(xMouse, yMouse, draggedItem);
/*     */     }
/*     */   }
/*     */   
/*     */   void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 510 */     if (this.parent != null) {
/* 511 */       this.parent.leftPressed(xMouse, yMouse, clickCount);
/*     */     }
/*     */   }
/*     */   
/*     */   void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 516 */     if (this.parent != null) {
/* 517 */       this.parent.rightPressed(xMouse, yMouse, clickCount);
/*     */     }
/*     */   }
/*     */   
/*     */   void leftReleased(int xMouse, int yMouse) {
/* 522 */     if (this.parent != null) {
/* 523 */       this.parent.leftReleased(xMouse, yMouse);
/*     */     }
/*     */   }
/*     */   
/*     */   void rightReleased(int xMouse, int yMouse) {
/* 528 */     if (this.parent != null) {
/* 529 */       this.parent.rightReleased(xMouse, yMouse);
/*     */     }
/*     */   }
/*     */   
/*     */   void mouseDragged(int xMouse, int yMouse) {
/* 534 */     if (this.parent != null) {
/* 535 */       this.parent.mouseDragged(xMouse, yMouse);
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
/*     */   void mouseDraggedOver(int xMouse, int yMouse) {
/* 547 */     if (this.parent != null) {
/* 548 */       this.parent.mouseDraggedOver(xMouse, yMouse);
/*     */     }
/*     */   }
/*     */   
/*     */   void mouseMoved(int xMouse, int yMouse) {
/* 553 */     if (this.parent != null) {
/* 554 */       this.parent.mouseMoved(xMouse, yMouse);
/*     */     }
/*     */   }
/*     */   
/*     */   void mouseExited() {
/* 559 */     if (this.parent != null) {
/* 560 */       this.parent.mouseExited();
/*     */     }
/*     */   }
/*     */   
/*     */   void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {
/* 565 */     if (this.parent != null) {
/* 566 */       this.parent.mouseWheeled(xMouse, yMouse, wheelDelta);
/*     */     }
/*     */   }
/*     */   
/*     */   boolean isPopup() {
/* 571 */     if (this.parent != null)
/* 572 */       return this.parent.isPopup(); 
/* 573 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 578 */     if (this.parent != null)
/* 579 */       return this.parent.getCommandTargetsFrom(xMouse, yMouse); 
/* 580 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean hasInputField() {
/* 588 */     return (this.parent != null) ? this.parent.hasInputField() : false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isAvailable() {
/* 598 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getId() {
/* 607 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(short newId) {
/* 617 */     this.id = newId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   WurmInputField getInputField() {
/* 623 */     return (this.parent != null) ? this.parent.getInputField() : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 629 */     if (Options.USE_DEV_DEBUG) {
/*     */ 
/*     */ 
/*     */       
/* 633 */       String pName, sup = getClass().getName();
/* 634 */       String cName = sup.substring(sup.lastIndexOf('.') + 1) + "@" + Integer.toHexString(hashCode());
/*     */ 
/*     */ 
/*     */       
/* 638 */       if (this.parent != null) {
/*     */         
/* 640 */         String str = this.parent.getClass().getName();
/* 641 */         pName = str.substring(str.lastIndexOf('.') + 1) + "@" + Integer.toHexString(this.parent.hashCode());
/*     */       } else {
/* 643 */         pName = "null";
/*     */       } 
/* 645 */       String res = "[" + cName + "] {" + pName + "} (" + this.x + "," + this.y + ") (" + this.width + "," + this.height + ")";
/* 646 */       if (this.name != null)
/*     */       {
/* 648 */         res = this.name + " " + res;
/*     */       }
/* 650 */       return res;
/*     */     } 
/* 652 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */