/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.console.ActionClass;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.shared.constants.PlayerAction;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.lwjgl.input.Keyboard;
/*     */ 
/*     */ final class WurmPopup
/*     */   extends ContainerComponent
/*     */ {
/*     */   public abstract class WPopupAbstractButton
/*     */     extends WButton
/*     */   {
/*     */     private final WurmPopup submenu;
/*     */     private final VertexBuffer subvertex;
/*     */     private final Matrix submatrix;
/*     */     
/*     */     public WPopupAbstractButton(String buttonText, WurmPopup submenu) {
/*  29 */       super(buttonText);
/*     */       
/*  31 */       this.submenu = submenu;
/*  32 */       this.hoverMode = true;
/*     */       
/*  34 */       setTextColor(1.0F, 1.0F, 1.0F);
/*     */       
/*  36 */       if (submenu != null) {
/*     */         
/*  38 */         setSize(this.width + fontSize + 5, this.height);
/*     */         
/*  40 */         this.submatrix = Matrix.createIdentity();
/*  41 */         this.subvertex = VertexBuffer.create(VertexBuffer.Usage.GUI, 4, true, false, false, false, false, 0, 0, false, true);
/*  42 */         FloatBuffer vertex = this.subvertex.lock();
/*  43 */         vertex.put(-7.0F); vertex.put(0.0F); vertex.put(0.0F);
/*  44 */         vertex.put(-2.0F); vertex.put(5.0F); vertex.put(0.0F);
/*  45 */         vertex.put(-2.0F); vertex.put(4.0F); vertex.put(0.0F);
/*  46 */         vertex.put(-7.0F); vertex.put(9.0F); vertex.put(0.0F);
/*  47 */         this.subvertex.unlock();
/*     */       }
/*     */       else {
/*     */         
/*  51 */         this.subvertex = null;
/*  52 */         this.submatrix = null;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/*  59 */       if (!this.hoverMode || this.hovered) {
/*  60 */         drawTexture(queue, (Texture)panelTexture, 1.0F, 1.0F, 1.0F, 1.0F, this.x, this.y, this.width, this.height, 32, 0, 1, 16);
/*     */       }
/*  62 */       this.text.moveTo(this.x + 4, this.y + this.text.getHeight());
/*  63 */       this.text.paint(queue, this.label, this.rText, this.gText, this.bText, 1.0F);
/*     */       
/*  65 */       if (this.submenu != null) {
/*     */         
/*  67 */         Primitive p = queue.reservePrimitive();
/*     */         
/*  69 */         p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/*  70 */         p.clearTextures();
/*  71 */         p.clearProgram();
/*  72 */         p.setColor(null);
/*  73 */         p.depthtest = Primitive.TestFunc.ALWAYS;
/*  74 */         p.depthwrite = false;
/*  75 */         p.vertex = this.subvertex;
/*  76 */         p.index = null;
/*  77 */         p.type = Primitive.Type.LINES;
/*  78 */         p.num = 2;
/*  79 */         p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */         
/*  81 */         queue.queue(p, this.submatrix.setTranslation((this.x + this.width), (this.y + this.text.getHeight() / 2 - 4), 0.0F));
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void mouseMoved(int xMouse, int yMouse) {
/*  88 */       super.mouseMoved(xMouse, yMouse);
/*     */       
/*  90 */       if (this.hovered) {
/*     */         
/*  92 */         if (this.submenu != null) {
/*     */           
/*  94 */           int subX = this.x + this.width;
/*  95 */           int subY = this.y - 13;
/*     */           
/*  97 */           if (subX + this.submenu.width > SCREEN_WIDTH)
/*     */           {
/*  99 */             subX = this.x - this.submenu.width;
/*     */           }
/* 101 */           if (subY + this.submenu.height > SCREEN_HEIGHT)
/*     */           {
/* 103 */             subY = SCREEN_HEIGHT - this.submenu.height;
/*     */           }
/*     */           
/* 106 */           this.submenu.setPosition(subX, subY);
/*     */         } 
/* 108 */         hud.showNewPopupSubmenu(WurmPopup.this, this.submenu);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 118 */       leftPressed(xMouse, yMouse, clickCount);
/*     */     }
/*     */ 
/*     */     
/*     */     protected WurmPopup getSubmenu() {
/* 123 */       return this.submenu;
/*     */     }
/*     */     
/*     */     protected abstract void leftPressed(int param1Int1, int param1Int2, int param1Int3);
/*     */   }
/*     */   
/*     */   public final class WPopupDeadButton extends WPopupAbstractButton {
/*     */     public WPopupDeadButton(String buttonText, WurmPopup submenu) {
/* 131 */       super(buttonText, submenu);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void leftPressed(int xMouse, int yMouse, int clickCount) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract class WPopupLiveButton
/*     */     extends WPopupAbstractButton
/*     */   {
/*     */     public WPopupLiveButton(String buttonText) {
/* 149 */       super(buttonText, (WurmPopup)null);
/*     */     }
/*     */ 
/*     */     
/*     */     public WPopupLiveButton(String buttonText, WurmPopup submenu) {
/* 154 */       super(buttonText, submenu);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected final void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 160 */       hud.clearAllPopups();
/* 161 */       handleLeftClick();
/*     */     }
/*     */     
/*     */     protected abstract void handleLeftClick();
/*     */   }
/*     */   
/*     */   public final class WPopupActionButton
/*     */     extends WPopupLiveButton
/*     */   {
/*     */     public final PlayerAction action;
/*     */     public String keybindString;
/*     */     public String temporaryKeybindString;
/*     */     public float temporaryKeybindOpacity;
/*     */     public ActionClass actionClass;
/*     */     
/*     */     WPopupActionButton(PlayerAction action, WurmPopup submenu) {
/* 177 */       super(action.getName(), submenu);
/* 178 */       this.action = action;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void handleLeftClick() {
/* 184 */       hud.sendPopupAction(this.action);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 190 */       super.renderComponent(queue, alpha);
/* 191 */       if (this.temporaryKeybindString != null) {
/*     */         
/* 193 */         this.textBold.moveTo(this.x + this.width - this.textBold.getWidth(this.temporaryKeybindString), this.y + this.textBold.getHeight());
/* 194 */         this.textBold.paint(queue, this.temporaryKeybindString, this.rText, this.gText, this.bText, this.temporaryKeybindOpacity * 0.6F);
/*     */       }
/* 196 */       else if (this.keybindString != null) {
/*     */         
/* 198 */         this.textBold.moveTo(this.x + this.width - this.textBold.getWidth(this.keybindString), this.y + this.textBold.getHeight());
/* 199 */         this.textBold.paint(queue, this.keybindString, this.rText, this.gText, this.bText, 0.6F);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private final class WPopupHelpButton
/*     */     extends WPopupLiveButton
/*     */   {
/*     */     private final String requestString;
/*     */     
/*     */     WPopupHelpButton(String title, String requestString) {
/* 210 */       super(title, (WurmPopup)null);
/* 211 */       this.requestString = requestString;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void handleLeftClick() {
/* 217 */       hud.showHelpFor(this.requestString);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class Timer
/*     */     extends FlexComponent
/*     */   {
/*     */     Timer(String name) {
/* 225 */       super("Timer on " + name, 0, 0, 16, 16);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void renderComponent(Queue queue, float alpha) {
/* 231 */       int xx = (int)((Math.sin((hud.world.getSecondsPlayed() * 10.0F)) * 0.5D + 0.5D) * (this.width - 8));
/* 232 */       fillRect(queue, this.r, this.g, this.b, 0.2F, this.x + xx, this.y, 8, this.height);
/*     */       
/* 234 */       this.text.moveTo(this.x + 4, this.y + this.text.getHeight());
/* 235 */       this.text.paint(queue, "Refreshing..", 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/* 239 */   private final List<FlexComponent> components = new ArrayList<>();
/*     */ 
/*     */   
/*     */   String title;
/*     */   
/*     */   final String id;
/*     */   
/*     */   static final int L_BORDER = 12;
/*     */   
/*     */   static final int T_BORDER = 13;
/*     */   
/*     */   static final int B_BORDER = 16;
/*     */   
/*     */   static final int R_BORDER = 16;
/*     */   
/*     */   private static final long QUICK_BIND_TIME = 500L;
/*     */   
/*     */   private String quickBindText;
/*     */   
/* 258 */   private long quickBindStart = 0L;
/* 259 */   private int quickBindKey = 0;
/*     */   
/*     */   private boolean altDown = false;
/*     */   
/*     */   private boolean ctrlDown = false;
/*     */   
/*     */   private boolean shiftDown = false;
/*     */   private WPopupActionButton quickBindButton;
/*     */   private static final int BUTTON_CODE_OFFSET = 4096;
/*     */   
/*     */   WurmPopup(String id) {
/* 270 */     super("Popup " + id);
/* 271 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   WurmPopup(String id, String title, int x, int y) {
/* 276 */     this(id, title, x, y, true);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmPopup(String id, String title, int x, int y, boolean offset) {
/* 281 */     this(id);
/* 282 */     this.title = title;
/*     */     
/* 284 */     WurmLabel titleLabel = new WurmLabel(title, null, false);
/* 285 */     addComponent(titleLabel);
/*     */     
/* 287 */     if (offset) {
/*     */       
/* 289 */       int dx = (int)(Math.random() * 16.0D) - 16;
/* 290 */       int dy = (int)(Math.random() * 16.0D) - 16;
/* 291 */       setPosition(x + dx, y + dy);
/*     */     }
/*     */     else {
/*     */       
/* 295 */       setPosition(x, y);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void addHelpButton(String aTitle, String aHelpSubject) {
/* 301 */     WPopupHelpButton button = new WPopupHelpButton(aTitle, aHelpSubject);
/* 302 */     addComponent(button);
/*     */   }
/*     */ 
/*     */   
/*     */   void addButton(PlayerAction action, WurmPopup submenu, boolean grayedOut) {
/*     */     WPopupAbstractButton button;
/* 308 */     if (action.getId() >= 0) {
/* 309 */       button = new WPopupActionButton(action, submenu);
/*     */     } else {
/* 311 */       button = new WPopupDeadButton(action.getName(), submenu);
/*     */     } 
/* 313 */     if (grayedOut) {
/* 314 */       button.setTextColor(0.8F, 0.8F, 0.8F);
/*     */     }
/* 316 */     addComponent(button);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<FlexComponent> getComponents() {
/* 321 */     return this.components;
/*     */   }
/*     */ 
/*     */   
/*     */   void addButton(WPopupAbstractButton button) {
/* 326 */     addComponent(button);
/*     */   }
/*     */ 
/*     */   
/*     */   void addSeparator() {
/* 331 */     addComponent(new WurmPanel());
/*     */   }
/*     */ 
/*     */   
/*     */   void addTimer(String waitingFor) {
/* 336 */     addComponent(new Timer(waitingFor));
/*     */   }
/*     */ 
/*     */   
/*     */   private void addComponent(FlexComponent component) {
/* 341 */     this.components.add(component);
/* 342 */     if (component.width + 2 + 12 + 16 > this.width)
/* 343 */       this.width = component.width + 2 + 12 + 16; 
/* 344 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public void recalculateWidth() {
/* 349 */     int newWidth = this.width;
/* 350 */     for (FlexComponent component : this.components) {
/*     */       
/* 352 */       if (!(component instanceof WPopupActionButton))
/*     */         continue; 
/* 354 */       WPopupActionButton button = (WPopupActionButton)component;
/* 355 */       String keybindStr = button.keybindString + "aa";
/*     */       
/* 357 */       if (button.keybindString == null || button.keybindString.length() == 0)
/* 358 */         keybindStr = ""; 
/* 359 */       button.setLabelOnlySize(button.label + keybindStr);
/*     */       
/* 361 */       if (component.width + 2 + 12 + 16 > newWidth)
/* 362 */         newWidth = component.width + 2 + 12 + 16; 
/*     */     } 
/* 364 */     setLocation(this.x, this.y, newWidth, this.height);
/* 365 */     layout();
/*     */     
/* 367 */     for (FlexComponent component : this.components)
/*     */     {
/* 369 */       component.setSize(this.width - 12 - 16, component.height);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/* 376 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void performLayout() {
/* 382 */     int yy = 0; int i;
/* 383 */     for (i = 0; i < this.components.size(); i++) {
/*     */       
/* 385 */       FlexComponent component = this.components.get(i);
/* 386 */       yy += component.height;
/*     */     } 
/* 388 */     setSize(this.width, yy + 2 + 13 + 16);
/* 389 */     yy = 13;
/* 390 */     for (i = 0; i < this.components.size(); i++) {
/*     */       
/* 392 */       FlexComponent component = this.components.get(i);
/* 393 */       component.setLocation(this.x + 1 + 12, this.y + yy + 1, this.width - 2 - 12 - 16, component.height);
/* 394 */       yy += component.height;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 402 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y, this.width - 12 - 16, 13, 128, 13);
/* 403 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y + this.height - 16, this.width - 12 - 16, 16, 141, 16);
/*     */ 
/*     */     
/* 406 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y + 13, 12, this.height - 13 - 16, 32, 12);
/* 407 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + 13, 16, this.height - 13 - 16, 44, 16);
/*     */ 
/*     */     
/* 410 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 12, 13, 4, 19, 12, 13);
/* 411 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 13, 16, 19, 16, 13);
/*     */     
/* 413 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 16, 12, 16, 4, 32, 12, 16);
/* 414 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 16, 32, 16, 16);
/*     */ 
/*     */     
/* 417 */     int wBg = this.width - 12 - 16;
/* 418 */     int hBg = this.height - 13 - 16;
/* 419 */     float u = wBg / 64.0F;
/* 420 */     float v = hBg / 64.0F;
/*     */     
/* 422 */     drawTexture(queue, (Texture)backgroundTexture2, this.r, this.g, this.b, 1.0F, this.x + 12, this.y + 13, wBg, hBg, 0, 0, (int)(u * 256.0F), (int)(v * 256.0F));
/*     */     
/* 424 */     for (int i = 0; i < this.components.size(); i++) {
/*     */       
/* 426 */       FlexComponent component = this.components.get(i);
/* 427 */       component.renderComponent(queue, alpha);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 434 */     for (int i = 0; i < this.components.size(); i++) {
/*     */       
/* 436 */       FlexComponent component = this.components.get(i);
/* 437 */       component.gameTick();
/*     */     } 
/*     */     
/* 440 */     if (this.quickBindButton != null) {
/*     */       
/* 442 */       if (this.altDown != hud.world.getPlayer().isAltDown() || this.ctrlDown != hud.world.getPlayer().isControlDown() || this.shiftDown != hud.world
/* 443 */         .getPlayer().isShiftDown()) {
/*     */         
/* 445 */         interruptQuickKeybind();
/*     */         return;
/*     */       } 
/* 448 */       this
/*     */ 
/*     */         
/* 451 */         .quickBindText = (hud.getWorld().getPlayer().isControlDown() ? "Ctrl+" : "") + (hud.getWorld().getPlayer().isShiftDown() ? "Shift+" : "") + (hud.getWorld().getPlayer().isAltDown() ? "Alt+" : "") + ((this.quickBindKey > 4096) ? ("Mouse" + (this.quickBindKey - 4096)) : Keyboard.getKeyName(this.quickBindKey));
/*     */       
/* 453 */       float d = (float)(System.currentTimeMillis() - this.quickBindStart) / 500.0F;
/* 454 */       this.quickBindButton.temporaryKeybindString = this.quickBindText;
/* 455 */       this.quickBindButton.temporaryKeybindOpacity = Math.min(d * 0.6F, 0.6F);
/*     */       
/* 457 */       if (d >= 1.0D) {
/*     */         
/* 459 */         rebindPrimary();
/* 460 */         interruptQuickKeybind();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void rebindPrimary() {
/* 468 */     if (this.quickBindButton == null) {
/*     */       return;
/*     */     }
/* 471 */     if (this.quickBindButton.actionClass != null) {
/*     */       
/* 473 */       hud.console.deleteAllBindings(this.quickBindButton.actionClass);
/*     */       
/* 475 */       this
/*     */ 
/*     */         
/* 478 */         .quickBindText = (hud.getWorld().getPlayer().isControlDown() ? "Ctrl+" : "") + (hud.getWorld().getPlayer().isShiftDown() ? "Shift+" : "") + (hud.getWorld().getPlayer().isAltDown() ? "Alt+" : "") + ((this.quickBindKey > 4096) ? ("Mouse" + (this.quickBindKey - 4096)) : Keyboard.getKeyName(this.quickBindKey));
/*     */ 
/*     */       
/* 481 */       String bindingText = "bind " + this.quickBindText.toLowerCase().replace('+', '-') + " " + this.quickBindButton.actionClass.name();
/* 482 */       hud.console.handleInput(bindingText, true);
/*     */     }
/* 484 */     else if (hud.world.getServerConnection().isDev()) {
/*     */       
/* 486 */       hud.console.temporaryBind(this.quickBindText.toLowerCase().replace('+', '-'), this.quickBindButton.action.getId());
/*     */     } 
/* 488 */     hud.console.saveKeyBindings();
/*     */     
/* 490 */     hud.updateBinds(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateWithKeybinds() {
/* 495 */     for (FlexComponent button : getComponents()) {
/*     */       
/* 497 */       if (button instanceof WPopupActionButton) {
/*     */         
/* 499 */         WPopupActionButton actionButton = (WPopupActionButton)button;
/*     */         
/* 501 */         ActionClass ac = null;
/* 502 */         PlayerAction action = PlayerAction.getByActionId(actionButton.action.getId());
/* 503 */         String binding = null;
/*     */         
/* 505 */         if (action != null) {
/*     */ 
/*     */           
/*     */           try {
/* 509 */             ac = ActionClass.valueOf(action.getBind());
/* 510 */             actionButton.actionClass = ac;
/*     */           }
/* 512 */           catch (IllegalArgumentException illegalArgumentException) {}
/*     */           
/* 514 */           binding = hud.console.getFirstBinding(ac);
/*     */         } 
/*     */         
/* 517 */         if (action == null || ac == null) {
/*     */           
/* 519 */           if (!hud.world.getServerConnection().isDev())
/*     */             continue; 
/* 521 */           binding = hud.console.getFirstTemporaryBind(actionButton.action.getId());
/*     */         } 
/*     */ 
/*     */         
/* 525 */         actionButton.keybindString = binding; continue;
/*     */       } 
/* 527 */       if (button instanceof WPopupAbstractButton) {
/*     */         
/* 529 */         WPopupAbstractButton aButton = (WPopupAbstractButton)button;
/*     */         
/* 531 */         if (aButton.submenu != null) {
/*     */           
/* 533 */           aButton.submenu.updateWithKeybinds();
/* 534 */           aButton.submenu.recalculateWidth();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 543 */     if (!contains(xMouse, yMouse))
/*     */     {
/* 545 */       return null;
/*     */     }
/*     */     
/* 548 */     for (FlexComponent component : this.components) {
/*     */       
/* 550 */       FlexComponent res = component.getComponentAt(xMouse, yMouse);
/* 551 */       if (res != null) {
/* 552 */         return res;
/*     */       }
/*     */     } 
/* 555 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isPopup() {
/* 561 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 567 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 569 */       return "Popup " + this.title + " [" + this.id + "]";
/*     */     }
/* 571 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void startQuickKeybind(int keyCode, WPopupActionButton button) {
/* 576 */     if (button.actionClass == null && (button.action.getId() == -1 || !hud.world.getServerConnection().isDev())) {
/* 577 */       interruptQuickKeybind();
/* 578 */     } else if (keyCode != this.quickBindKey && button != this.quickBindButton) {
/*     */       
/* 580 */       this.altDown = hud.world.getPlayer().isAltDown();
/* 581 */       this.ctrlDown = hud.world.getPlayer().isControlDown();
/* 582 */       this.shiftDown = hud.world.getPlayer().isShiftDown();
/* 583 */       this.quickBindStart = System.currentTimeMillis();
/* 584 */       this.quickBindKey = keyCode;
/* 585 */       this.quickBindButton = button;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void startQuickMousebind(int buttonId, WPopupActionButton button) {
/* 591 */     if (button.actionClass == null && (button.action.getId() == -1 || !hud.world.getServerConnection().isDev())) {
/* 592 */       interruptQuickKeybind();
/* 593 */     } else if (buttonId != this.quickBindKey && button != this.quickBindButton) {
/*     */       
/* 595 */       this.altDown = hud.world.getPlayer().isAltDown();
/* 596 */       this.ctrlDown = hud.world.getPlayer().isControlDown();
/* 597 */       this.shiftDown = hud.world.getPlayer().isShiftDown();
/* 598 */       this.quickBindStart = System.currentTimeMillis();
/* 599 */       this.quickBindKey = 4096 + buttonId;
/* 600 */       this.quickBindButton = button;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void interruptQuickKeybind() {
/* 606 */     if (this.quickBindButton != null)
/* 607 */       this.quickBindButton.temporaryKeybindString = null; 
/* 608 */     this.quickBindButton = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetQuickBind() {
/* 613 */     interruptQuickKeybind();
/* 614 */     this.quickBindKey = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmPopup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */