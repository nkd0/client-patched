/*     */ package com.wurmonline.client;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.light.DebugMouseLight;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.charset.Charset;
/*     */ import java.util.ArrayList;
/*     */ import org.lwjgl.input.Keyboard;
/*     */ import org.lwjgl.input.Mouse;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WurmEventHandler
/*     */ {
/*     */   public static final int NO_BUTTON = -1;
/*     */   public static final int LEFT_BUTTON = 0;
/*     */   public static final int RIGHT_BUTTON = 1;
/*     */   private static final int CLICK_TIME_LIMIT = 500;
/*  27 */   private ArrayList<WurmEventListener> listeners = new ArrayList<>();
/*     */   
/*     */   private final LwjglClient client;
/*     */   
/*     */   private final World world;
/*     */   
/*     */   private final boolean[] buttonState;
/*     */   
/*     */   private int xMouse;
/*     */   
/*     */   private int yMouse;
/*     */   
/*     */   private boolean isMouseLooking;
/*     */   
/*     */   private boolean isMouseLookingToggled = false;
/*     */   
/*     */   private boolean wasValidPick = false;
/*     */   private boolean hasBeenDraggedInMouseLooking = false;
/*  45 */   private PickableUnit oldCurrentpickable = null;
/*     */   
/*     */   private boolean isFreeLookMode = false;
/*     */   
/*     */   private int clickCount;
/*     */   
/*     */   private int lastClickButton;
/*     */   private long lastClickTime;
/*     */   public static final String CODEPAGE_CYRILLIC = "CP1251";
/*     */   public static final String CODEPAGE_GREEK = "CP1253";
/*  55 */   private String currentKeyboardLayout = "CP1252";
/*     */   
/*  57 */   private int lastUIXClick = -1;
/*  58 */   private int lastUIYClick = -1;
/*  59 */   private int mouseMoveEvent = -1;
/*  60 */   private long lastUIClickTime = 0L;
/*  61 */   private long nextSendTime = System.currentTimeMillis() + (long)(60000.0D * (Math.random() * 7.0D + 3.0D));
/*  62 */   private int avgTriggeredFps = -1;
/*  63 */   private int triggerCount = 0;
/*     */ 
/*     */   
/*     */   WurmEventHandler(World world, LwjglClient client) {
/*  67 */     Keyboard.enableRepeatEvents(true);
/*     */     
/*  69 */     this.world = world;
/*  70 */     this.client = client;
/*     */     
/*  72 */     int buttons = Mouse.getButtonCount();
/*  73 */     this.buttonState = new boolean[Math.max(3, buttons)];
/*  74 */     System.out.println("Initialized mouse with " + buttons + " buttons.");
/*  75 */     if (buttons < 2)
/*     */     {
/*  77 */       throw GameCrashedException.forCrash("Only " + buttons + " mouse buttons detected, at least two required.");
/*     */     }
/*     */     
/*  80 */     String osName = System.getProperty("os.name").toLowerCase();
/*  81 */     if (osName.contains("windows"))
/*     */     {
/*  83 */       updateKeyboardLayout();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   final void addListener(WurmEventListener listener) {
/*  89 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   final void addListener(int index, WurmEventListener listener) {
/*  94 */     this.listeners.add(index, listener);
/*     */   }
/*     */ 
/*     */   
/*     */   final void removeListener(WurmEventListener listener) {
/*  99 */     this.listeners.remove(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   void updateKeyboardLayout() {
/* 104 */     if (Options.keyboardLayout.value() != 0)
/*     */     {
/* 106 */       if (Options.keyboardLayout.value() == 1) {
/*     */         
/* 108 */         this.currentKeyboardLayout = "CP1251";
/*     */       }
/* 110 */       else if (Options.keyboardLayout.value() == 2) {
/*     */         
/* 112 */         this.currentKeyboardLayout = "CP1253";
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final boolean handleMetaKeys(int keyCode, boolean isPress) {
/* 119 */     switch (keyCode) {
/*     */       
/*     */       case 42:
/*     */       case 54:
/* 123 */         this.world.getPlayer().setShiftDown(isPress);
/* 124 */         return true;
/*     */       case 56:
/*     */       case 184:
/* 127 */         this.world.getPlayer().setAltDown(isPress);
/* 128 */         return true;
/*     */       case 29:
/*     */       case 157:
/* 131 */         this.world.getPlayer().setControlDown(isPress);
/* 132 */         return true;
/*     */       case 219:
/*     */       case 220:
/* 135 */         if (Computer.isMac())
/* 136 */           this.world.getPlayer().setControlDown(isPress); 
/* 137 */         return true;
/*     */     } 
/* 139 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void keyPressed(int keyCode, char keyChar) {
/* 145 */     if (handleMetaKeys(keyCode, true)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 150 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 152 */       listener.keyPressed(keyCode, keyChar);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void keyTyped(char keyChar) {
/* 158 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 160 */       listener.keyTyped(keyChar);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void keyReleased(int keyCode, char keyChar) {
/* 166 */     if (handleMetaKeys(keyCode, false)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 171 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 173 */       listener.keyReleased(keyCode, keyChar);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void mousePressed(int x, int y, int button, int aClickCount) {
/* 179 */     for (WurmEventListener listener : this.listeners) {
/*     */       
/* 181 */       if (this.lastUIXClick == -1 && this.lastUIYClick == -1) {
/*     */         
/* 183 */         this.lastUIXClick = x;
/* 184 */         this.lastUIYClick = y;
/* 185 */         this.lastUIClickTime = System.currentTimeMillis();
/* 186 */         this.mouseMoveEvent = 0;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 191 */         long framesSinceLastClick = (System.currentTimeMillis() - this.lastUIClickTime) / Math.max(1L, 1000L / Math.max(1, Stats.fps.get()));
/* 192 */         int mouseAvgDelta = (Math.abs(x - this.lastUIXClick) + Math.abs(y - this.lastUIYClick)) / 2;
/*     */         
/* 194 */         if (this.mouseMoveEvent <= 5 && mouseAvgDelta > 16 && framesSinceLastClick > 1L) {
/*     */           
/* 196 */           if (this.avgTriggeredFps == -1) {
/* 197 */             this.avgTriggeredFps = Stats.fps.get();
/*     */           } else {
/* 199 */             this.avgTriggeredFps = (this.avgTriggeredFps + Stats.fps.get()) / 2;
/*     */           } 
/* 201 */           this.triggerCount++;
/*     */         } 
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
/* 213 */         this.lastUIXClick = x;
/* 214 */         this.lastUIYClick = y;
/* 215 */         this.lastUIClickTime = System.currentTimeMillis();
/* 216 */         this.mouseMoveEvent = 0;
/*     */       } 
/*     */       
/* 219 */       boolean handled = listener.mousePressed(x, y, button, aClickCount);
/* 220 */       if (handled) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 227 */     if (button == 1 && !this.isFreeLookMode) {
/*     */       
/* 229 */       PickableUnit pickable = this.world.getCurrentHoveredObject();
/* 230 */       if (pickable != null)
/*     */       {
/*     */         
/* 233 */         if (isAbleToGetPopupMenu(pickable))
/*     */         {
/*     */           
/* 236 */           String pickableName = pickable.getHoverName();
/* 237 */           String title = pickableName.split("\n")[0];
/* 238 */           this.world.getHud().popupRequested(x, y, title, pickable.getId());
/*     */         }
/*     */       
/*     */       }
/* 242 */     } else if (button == 0) {
/*     */ 
/*     */       
/* 245 */       PickableUnit pickable = this.world.getCurrentHoveredObject();
/* 246 */       if (pickable != null) {
/*     */ 
/*     */ 
/*     */         
/* 250 */         if (aClickCount == 2)
/*     */         {
/* 252 */           this.world.getHud().sendDefaultAction(pickable.getId());
/*     */         }
/*     */ 
/*     */         
/* 256 */         this.wasValidPick = true;
/* 257 */         this.oldCurrentpickable = pickable;
/*     */       } 
/*     */       
/* 260 */       this.lastUIXClick = -1;
/* 261 */       this.lastUIYClick = -1;
/* 262 */       this.mouseMoveEvent = -1;
/*     */       
/* 264 */       if (!this.isMouseLooking)
/*     */       {
/* 266 */         beginDrag(x, y);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isAbleToGetPopupMenu(PickableUnit pickable) {
/* 273 */     if (pickable instanceof CreatureCellRenderable) {
/*     */       
/* 275 */       CreatureCellRenderable creature = (CreatureCellRenderable)pickable;
/*     */ 
/*     */       
/* 278 */       if (creature.getRemoveWhenDeadAnimIsDone())
/*     */       {
/* 280 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 284 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void mouseReleased(int x, int y, int button) {
/* 289 */     if (button == 0)
/*     */     {
/* 291 */       if (!this.hasBeenDraggedInMouseLooking || this.isFreeLookMode)
/*     */       {
/* 293 */         if (this.wasValidPick)
/*     */         {
/* 295 */           if (this.oldCurrentpickable != null) {
/*     */             
/* 297 */             this.world.getHud().setSelected(this.oldCurrentpickable);
/*     */ 
/*     */             
/* 300 */             this.wasValidPick = false;
/*     */           } 
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 306 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 308 */       listener.mouseReleased(x, y, button);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void mouseDragged(int x, int y) {
/* 314 */     if (this.isMouseLooking) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 319 */     this.xMouse = x;
/* 320 */     this.yMouse = y;
/*     */     
/* 322 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 324 */       listener.mouseDragged(x, y);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void mouseMoved(int x, int y) {
/* 331 */     if (this.isFreeLookMode) {
/*     */       
/* 333 */       this.xMouse = this.client.getWidth() / 2;
/* 334 */       this.yMouse = this.client.getHeight() / 2;
/*     */     } 
/*     */     
/* 337 */     if (this.isMouseLooking) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 342 */     this.xMouse = x;
/* 343 */     this.yMouse = y;
/*     */     
/* 345 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 347 */       listener.mouseMoved(x, y);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void mouseExited() {
/* 353 */     if (this.isMouseLooking) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 359 */     this.xMouse = -1;
/* 360 */     this.yMouse = -1;
/*     */     
/* 362 */     for (WurmEventListener listener : this.listeners) {
/*     */       
/* 364 */       if (this.mouseMoveEvent >= 0) {
/* 365 */         this.mouseMoveEvent++;
/*     */       }
/* 367 */       listener.mouseExited();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final void mouseWheeled(int x, int y, int wheelDelta) {
/* 373 */     for (WurmEventListener listener : this.listeners)
/*     */     {
/* 375 */       listener.mouseWheeled(x, y, wheelDelta);
/*     */     }
/*     */     
/* 378 */     if (this.world == null || this.world.getWorldRenderer() == null) {
/*     */       return;
/*     */     }
/* 381 */     DebugMouseLight light = this.world.getWorldRenderer().getDebugLight();
/* 382 */     if (light != null)
/*     */     {
/* 384 */       light.scrollDistance(wheelDelta);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isMouseUnavailable() {
/* 390 */     if (this.isFreeLookMode)
/*     */     {
/* 392 */       return false;
/*     */     }
/*     */     
/* 395 */     return (this.isMouseLooking || this.xMouse < 0 || this.yMouse < 0);
/*     */   }
/*     */ 
/*     */   
/*     */   final int getXMouse() {
/* 400 */     return this.xMouse;
/*     */   }
/*     */ 
/*     */   
/*     */   final int getYMouse() {
/* 405 */     return this.yMouse;
/*     */   }
/*     */ 
/*     */   
/*     */   void handleEvents() {
/* 410 */     handleKeyEvents();
/* 411 */     handleMouseEvents();
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleKeyEvents() {
/* 416 */     Keyboard.poll();
/*     */     
/* 418 */     while (Keyboard.next()) {
/*     */       
/* 420 */       int mappedCode = Keyboard.getEventKey();
/* 421 */       char chr = Keyboard.getEventCharacter();
/*     */       
/* 423 */       if (Options.keyboardLayout.value() != 0) {
/*     */         
/* 425 */         String osName = System.getProperty("os.name").toLowerCase();
/* 426 */         if (osName.contains("windows")) {
/*     */           
/* 428 */           updateKeyboardLayout();
/* 429 */           chr = decodeWithCharSet(chr, this.currentKeyboardLayout);
/*     */         } 
/*     */       } 
/*     */       
/* 433 */       if (Keyboard.getEventKeyState()) {
/*     */         
/* 435 */         keyPressed(mappedCode, chr);
/* 436 */         if (chr != '\000')
/*     */         {
/* 438 */           keyTyped(chr);
/*     */         }
/*     */         
/*     */         continue;
/*     */       } 
/* 443 */       keyReleased(mappedCode, chr);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private char decodeWithCharSet(char decodeChar, String charsetName) {
/* 450 */     byte[] byteArray = { (byte)decodeChar };
/*     */     
/* 452 */     CharBuffer charBuffer = Charset.forName(charsetName).decode(ByteBuffer.wrap(byteArray));
/*     */     
/* 454 */     return charBuffer.get();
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
/*     */   private void handleMouseEvents() {
/* 468 */     Mouse.poll();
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
/* 486 */     while (Mouse.next()) {
/*     */       
/* 488 */       int button = Mouse.getEventButton();
/*     */       
/* 490 */       if (button != -1)
/*     */       {
/* 492 */         if (button < this.buttonState.length) {
/* 493 */           this.buttonState[button] = Mouse.getEventButtonState();
/*     */         }
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 501 */       if (this.isMouseLooking && !Mouse.isButtonDown(0) && !this.isMouseLookingToggled && !this.isFreeLookMode) {
/*     */         
/* 503 */         this.buttonState[0] = false;
/* 504 */         endDrag();
/*     */       } 
/*     */       
/* 507 */       if (this.isFreeLookMode) {
/*     */         
/* 509 */         handleMouseEventsInFreeLookMode(button); continue;
/*     */       } 
/* 511 */       if (this.isMouseLooking || this.isMouseLookingToggled) {
/*     */         
/* 513 */         int i = Mouse.getEventDX();
/* 514 */         int j = -Mouse.getEventDY();
/*     */         
/* 516 */         this.hasBeenDraggedInMouseLooking = true;
/*     */         
/* 518 */         if (i != 0 || j != 0)
/*     */         {
/* 520 */           if (this.world.getWorldRenderer().isFreeCamera()) {
/*     */             
/* 522 */             this.world.getWorldRenderer().turnCamera(i, j);
/*     */           }
/*     */           else {
/*     */             
/* 526 */             this.world.getPlayer().turn(i, j, this.isFreeLookMode);
/*     */           } 
/*     */         }
/* 529 */         if (button > this.buttonState.length) {
/*     */           
/* 531 */           if (button == 0 && !Mouse.getEventButtonState()) {
/* 532 */             endDrag();
/*     */           }
/*     */           continue;
/*     */         } 
/* 536 */         if (button == 0 && !this.buttonState[button])
/*     */         {
/* 538 */           endDrag();
/*     */         }
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 544 */       int x = Mouse.getEventX();
/* 545 */       int y = this.client.getHeight() - Mouse.getEventY();
/*     */       
/* 547 */       if (button != -1 && button < this.buttonState.length)
/*     */       {
/* 549 */         if (this.buttonState[button]) {
/*     */           
/* 551 */           long newClickTime = System.currentTimeMillis();
/*     */           
/* 553 */           if (button != this.lastClickButton || newClickTime - this.lastClickTime > 500L)
/*     */           {
/* 555 */             this.clickCount = 0;
/*     */           }
/*     */           
/* 558 */           this.lastClickTime = newClickTime;
/* 559 */           this.lastClickButton = button;
/*     */           
/* 561 */           this.clickCount++;
/*     */           
/* 563 */           mousePressed(x, y, button, this.clickCount);
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 568 */           mouseReleased(x, y, button);
/*     */         } 
/*     */       }
/*     */       
/* 572 */       int dx = Mouse.getEventDX();
/* 573 */       int dy = Mouse.getEventDY();
/* 574 */       if (dx != 0 || dy != 0) {
/*     */ 
/*     */         
/* 577 */         this.lastClickButton = -1;
/*     */         
/* 579 */         boolean isDrag = false;
/* 580 */         for (boolean state : this.buttonState) {
/*     */           
/* 582 */           if (state) {
/*     */             
/* 584 */             isDrag = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 589 */         if (isDrag) {
/*     */           
/* 591 */           mouseDragged(x, y);
/*     */         }
/*     */         else {
/*     */           
/* 595 */           mouseMoved(x, y);
/*     */         } 
/*     */       } 
/*     */       
/* 599 */       int dWheel = Mouse.getEventDWheel();
/* 600 */       if (dWheel != 0)
/*     */       {
/* 602 */         mouseWheeled(x, y, -dWheel / 32);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 614 */     if (!Mouse.isInsideWindow())
/*     */     {
/* 616 */       mouseExited();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleMouseEventsInFreeLookMode(int button) {
/* 622 */     int dx = Mouse.getEventDX();
/* 623 */     int dy = -Mouse.getEventDY();
/*     */     
/* 625 */     this.hasBeenDraggedInMouseLooking = true;
/*     */     
/* 627 */     if (dx != 0 || dy != 0)
/*     */     {
/* 629 */       this.world.getPlayer().turn(dx, dy, this.isFreeLookMode);
/*     */     }
/*     */     
/* 632 */     int x = Mouse.getEventX();
/* 633 */     int y = this.client.getHeight() - Mouse.getEventY();
/*     */     
/* 635 */     if (button != -1 && button < this.buttonState.length)
/*     */     {
/* 637 */       if (this.buttonState[button]) {
/*     */         
/* 639 */         long newClickTime = System.currentTimeMillis();
/*     */         
/* 641 */         if (button != this.lastClickButton || newClickTime - this.lastClickTime > 500L)
/*     */         {
/* 643 */           this.clickCount = 0;
/*     */         }
/*     */         
/* 646 */         this.lastClickTime = newClickTime;
/* 647 */         this.lastClickButton = button;
/*     */         
/* 649 */         this.clickCount++;
/*     */         
/* 651 */         mousePressed(x, y, button, this.clickCount);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 656 */         mouseReleased(x, y, button);
/*     */       } 
/*     */     }
/*     */     
/* 660 */     dx = Mouse.getEventDX();
/* 661 */     dy = Mouse.getEventDY();
/* 662 */     if (dx != 0 || dy != 0) {
/*     */ 
/*     */       
/* 665 */       this.lastClickButton = -1;
/*     */       
/* 667 */       mouseMoved(x, y);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void debugMouseEvents() {
/* 673 */     System.out.println("=== START ===");
/* 674 */     int nxMouse = Mouse.getX();
/* 675 */     int nyMouse = Mouse.getY();
/* 676 */     int dxMouse = Mouse.getDX();
/* 677 */     int dyMouse = Mouse.getDY();
/*     */     
/* 679 */     System.out.println("Global at " + this.xMouse + ", " + this.yMouse);
/* 680 */     System.out.println("New pos @ " + nxMouse + ", " + nyMouse);
/* 681 */     System.out.println("Calculated delta: " + (nxMouse - this.xMouse) + " and " + (nyMouse - this.yMouse));
/* 682 */     System.out.println("Reported delta: " + dxMouse + " and " + dyMouse);
/* 683 */     System.out.println("Buttons are " + Mouse.isButtonDown(0) + " " + Mouse.isButtonDown(1) + " " + Mouse.isButtonDown(2));
/*     */     
/* 685 */     boolean hasEvents = false;
/* 686 */     int xCur = this.xMouse;
/* 687 */     int yCur = this.yMouse;
/*     */     
/* 689 */     while (Mouse.next()) {
/*     */       
/* 691 */       System.out.println("*** EVENT ***");
/* 692 */       int nxCur = Mouse.getEventX();
/* 693 */       int nyCur = Mouse.getEventY();
/* 694 */       int dxCur = Mouse.getEventDX();
/* 695 */       int dyCur = Mouse.getEventDY();
/*     */       
/* 697 */       System.out.println("Global at " + xCur + ", " + yCur);
/* 698 */       System.out.println("New pos @ " + nxCur + ", " + nyCur);
/* 699 */       System.out.println("Calculated delta: " + (nxCur - xCur) + " and " + (nyCur - yCur));
/* 700 */       System.out.println("Reported delta: " + dxCur + " and " + dyCur);
/* 701 */       System.out.println("Button is " + Mouse.getEventButton() + " (" + Mouse.getEventButtonState() + ")");
/*     */       
/* 703 */       hasEvents = true;
/* 704 */       xCur = nxCur;
/* 705 */       yCur = nyCur;
/*     */     } 
/*     */     
/* 708 */     if (hasEvents) {
/*     */       
/* 710 */       System.out.println("*** SUMMARY ***");
/* 711 */       System.out.println("New global at " + nxMouse + ", " + nyMouse);
/* 712 */       System.out.println("Cum. event at " + xCur + ", " + yCur);
/*     */     } 
/*     */     
/* 715 */     this.xMouse = nxMouse;
/* 716 */     this.yMouse = nyMouse;
/* 717 */     System.out.println("=== END ===");
/* 718 */     System.out.println();
/*     */ 
/*     */     
/*     */     try {
/* 722 */       Thread.sleep(1000L);
/*     */     }
/* 724 */     catch (InterruptedException e) {
/*     */ 
/*     */       
/* 727 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void releaseAll() {
/* 733 */     this.world.getPlayer().releaseAllKeys();
/*     */     
/* 735 */     for (int i = 0; i < this.buttonState.length; i++)
/*     */     {
/* 737 */       this.buttonState[i] = false;
/*     */     }
/*     */     
/* 740 */     if (this.isMouseLooking)
/*     */     {
/* 742 */       endDrag();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void beginDrag(int x, int y) {
/* 748 */     Mouse.setGrabbed(true);
/*     */ 
/*     */     
/* 751 */     this.xMouse = x;
/* 752 */     this.yMouse = y;
/*     */     
/* 754 */     this.isMouseLooking = true;
/* 755 */     this.hasBeenDraggedInMouseLooking = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void endDrag() {
/* 760 */     Mouse.setGrabbed(false);
/*     */ 
/*     */ 
/*     */     
/* 764 */     if (Computer.isMac()) {
/*     */       
/* 766 */       Mouse.setCursorPosition(this.xMouse, this.yMouse);
/*     */     }
/*     */     else {
/*     */       
/* 770 */       Mouse.setCursorPosition(this.xMouse, this.client.getHeight() - this.yMouse);
/*     */     } 
/*     */     
/* 773 */     this.isMouseLooking = false;
/* 774 */     this.isMouseLookingToggled = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleMouseLook() {
/* 779 */     this.isMouseLookingToggled = !this.isMouseLookingToggled;
/*     */     
/* 781 */     if (this.isMouseLookingToggled) {
/*     */       
/* 783 */       beginDrag(Mouse.getX(), this.client.getHeight() - Mouse.getY());
/*     */     }
/*     */     else {
/*     */       
/* 787 */       endDrag();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleFreeLookMode() {
/* 793 */     this.isFreeLookMode = !this.isFreeLookMode;
/*     */     
/* 795 */     if (this.isFreeLookMode) {
/*     */       
/* 797 */       int x = Mouse.getX();
/* 798 */       int y = this.client.getHeight() - Mouse.getY();
/*     */ 
/*     */       
/* 801 */       this.world.getHud().clearAllPopups();
/*     */       
/* 803 */       beginDrag(x, y);
/* 804 */       mouseMoved(x, y);
/*     */     }
/*     */     else {
/*     */       
/* 808 */       endDrag();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableFreeLookMode() {
/* 817 */     if (this.isFreeLookMode) {
/*     */       
/* 819 */       this.isFreeLookMode = false;
/* 820 */       endDrag();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsFreeLookMode() {
/* 826 */     return this.isFreeLookMode;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\WurmEventHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */