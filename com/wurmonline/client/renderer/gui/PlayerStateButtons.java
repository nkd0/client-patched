/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerStateButtons
/*     */   extends StaticComponent
/*     */   implements WindowSerializer
/*     */ {
/*     */   private static final int ICON_SIZE = 32;
/*     */   private static final float ICON_SHEET_SIZE = 512.0F;
/*     */   private int backgroundLength;
/*     */   private VertexBuffer vboBackground;
/*     */   private int buttonsLenght;
/*     */   private VertexBuffer vboButtons;
/*     */   private ResourceTexture buttonTextureSheet;
/*     */   private ResourceTexture backgroundTextureSheet;
/*     */   private Matrix matrix;
/*     */   private final DragController dragger;
/*     */   private List<StateButtonsProperties> stateButtonList;
/*     */   protected int componentWidth;
/*     */   private boolean isDirty;
/*     */   private final int numberOfSlots;
/*     */   private final int middleslots;
/*     */   private boolean isbig = true;
/*     */   private StateButtonsProperties lastPressedButton;
/*     */   
/*     */   private enum BackgroundProperties
/*     */   {
/*  47 */     LARGE(0, 405, 512, 512, 126, 82, 46, 80, 13, 12, 2);
/*     */ 
/*     */     
/*     */     private final int slotMarginMiddle;
/*     */ 
/*     */     
/*     */     private final int slotMarginTop;
/*     */     
/*     */     private final int slotMarginLeft;
/*     */     
/*     */     private final int xCoordEndSlot;
/*     */     
/*     */     private final int xCoordMiddleSlot;
/*     */     
/*     */     private final int textureSheetHeight;
/*     */     
/*     */     private final int textureSheetWidth;
/*     */     
/*     */     private final int textureHeight;
/*     */     
/*     */     private final int textureWidth;
/*     */     
/*     */     private final int y;
/*     */     
/*     */     private final int x;
/*     */ 
/*     */     
/*     */     BackgroundProperties(int x, int y, int textureSheetWidth, int textureSheetHeight, int textureWidth, int textureHeight, int xCoordMiddleSlot, int xCoordEndSlot, int slotMarginLeft, int slotMarginTop, int slotMarginMiddle) {
/*  75 */       this.x = x;
/*  76 */       this.y = y;
/*  77 */       this.textureSheetWidth = textureSheetWidth;
/*  78 */       this.textureSheetHeight = textureSheetHeight;
/*  79 */       this.textureWidth = textureWidth;
/*  80 */       this.textureHeight = textureHeight;
/*  81 */       this.xCoordMiddleSlot = xCoordMiddleSlot;
/*  82 */       this.xCoordEndSlot = xCoordEndSlot;
/*  83 */       this.slotMarginLeft = slotMarginLeft;
/*  84 */       this.slotMarginTop = slotMarginTop;
/*  85 */       this.slotMarginMiddle = slotMarginMiddle;
/*     */     }
/*     */     public int getTextureHeight() {
/*  88 */       return this.textureHeight;
/*     */     } public int getTextureWidth() {
/*  90 */       return this.textureWidth;
/*     */     }
/*  92 */     public int getTextureSheetHeight() { return this.textureSheetHeight; } public int getTextureSheetWidth() {
/*  93 */       return this.textureSheetWidth;
/*     */     }
/*  95 */     public int getIconMarginLeft() { return this.slotMarginLeft; }
/*  96 */     public int getIconMarginTop() { return this.slotMarginTop; } public int getIconMarginMiddle() {
/*  97 */       return this.slotMarginMiddle;
/*     */     }
/*     */     
/* 100 */     public int getStartXLeft() { return 0; }
/* 101 */     public int getStartXRight() { return this.xCoordMiddleSlot; } public int getStartWidth() {
/* 102 */       return this.xCoordMiddleSlot;
/*     */     }
/* 104 */     public int getMiddleXLeft() { return this.xCoordMiddleSlot; }
/* 105 */     public int getMiddleXRight() { return this.xCoordEndSlot; } public int getMiddleWidth() {
/* 106 */       return this.xCoordEndSlot - this.xCoordMiddleSlot;
/*     */     }
/* 108 */     public int getEndXLeft() { return this.xCoordEndSlot; }
/* 109 */     public int getEndXRight() { return this.textureWidth; } public int getEndWidth() {
/* 110 */       return this.textureWidth - this.xCoordEndSlot;
/*     */     }
/*     */     
/* 113 */     public float getStartTCoordLeft() { return (this.x + getStartXLeft()) / getTextureSheetWidth(); } public float getStartTCoordRight() {
/* 114 */       return (this.x + getStartXRight()) / getTextureSheetWidth();
/*     */     }
/* 116 */     public float getMiddleTCoordLeft() { return (this.x + getMiddleXLeft()) / getTextureSheetWidth(); } public float getMiddleTCoordRight() {
/* 117 */       return (this.x + getMiddleXRight()) / getTextureSheetWidth();
/*     */     }
/* 119 */     public float getEndTCoordLeft() { return (this.x + getEndXLeft()) / getTextureSheetWidth(); } public float getEndTCoordRight() {
/* 120 */       return (this.x + getEndXRight()) / getTextureSheetWidth();
/*     */     }
/* 122 */     public float getTCoordTop() { return this.y / getTextureSheetHeight(); } public float getTCoordBottom() {
/* 123 */       return (this.y + getTextureHeight()) / getTextureSheetHeight();
/*     */     }
/*     */   }
/*     */   
/*     */   public enum StateButtonsProperties {
/* 128 */     CLIMB(0, "Climbing: Toggle climbing mode.", "Climbing: You are climbing and move slower. You do not regain stamina.", 0, 0, 0, true, 0),
/*     */     
/* 130 */     FAITHFUL(1, "Unfaithful: You ignore religious limitations. Beware of faith loss.", "Faithful: You will not go against your deitys will.", 1, 2, 0, true, 0),
/*     */     
/* 132 */     LAWFUL(2, "Unlawful: You ignore local laws. Guards may attack you if you break the law.", "Lawful: You will not break local laws.", 2, 3, 0, true, 0),
/*     */     
/* 134 */     STEALTH(3, "Stealth: Attempt to be invisible.", "Stealth: You are invisible.", 3, 1, 0, true, 0),
/*     */     
/* 136 */     AUTOFIGHT(4, "Autofight: You make the fighting moves manually.", "Autofight: Perform essential fighting moves automatically.", 4, 4, 0, true, 0),
/*     */     
/* 138 */     SLEEP(6, "Sleep Bonus: Toggle sleep bonus.", "Sleep Bonus:  Toggle sleep bonus.", 5, 0, 2, true, 0),
/*     */     
/* 140 */     QUIVER(-1, "Quiver slot", "Quiver slot", 6, 6, 0, false, 0),
/* 141 */     BACKPACK(-1, "Backpack slot", "Backpack slot", 7, 5, 0, false, 0),
/* 142 */     INVENTORY(-1, "Inventory", "Inventory", 0, 1, 2, true, 1),
/* 143 */     SKILLS(-1, "Skills", "Skills", 1, 2, 2, true, 1),
/* 144 */     CHARACTER(-1, "Character", "Character", 2, 3, 2, true, 1),
/* 145 */     JOURNAL(-1, "Journal", "Journal", 3, 5, 2, true, 1),
/* 146 */     CRAFTING(-1, "Crafting", "Crafting", 4, 12, 0, true, 1),
/* 147 */     COOKING(-1, "Cooking", "Cooking", 5, 13, 0, true, 1),
/* 148 */     MAP(-1, "Map", "Map", 6, 10, 0, true, 1),
/* 149 */     MAINMENU(-1, "Main Menu", "Main Menu", 7, 4, 2, true, 1),
/* 150 */     INVALID_BUTTON(-1, "", "", -1, 0, 0, false, 0);
/*     */     
/*     */     private boolean enabled = false;
/*     */     
/*     */     private final int id;
/*     */     
/*     */     private final String disabledDescription;
/*     */     
/*     */     private final String enabledDescription;
/*     */     
/*     */     private final int xPosition;
/*     */     
/*     */     private final int yPosition;
/*     */     
/*     */     private final int numberOnTextureSheetX;
/*     */     
/*     */     private final int numberOnTextureSheetY;
/*     */     
/*     */     private boolean isActive;
/*     */     private int columnNumber;
/*     */     private int rowNumber;
/*     */     
/*     */     StateButtonsProperties(int id, String disabledDescription, String enabledDescription, int columnNumber, int numberOnTextureSheetX, int numberOnTextureSheetY, boolean isActive, int row) {
/* 173 */       this.id = id;
/* 174 */       this.disabledDescription = disabledDescription;
/* 175 */       this.enabledDescription = enabledDescription;
/* 176 */       this.numberOnTextureSheetX = numberOnTextureSheetX;
/* 177 */       this.numberOnTextureSheetY = numberOnTextureSheetY;
/* 178 */       this.columnNumber = columnNumber;
/* 179 */       this.rowNumber = row;
/* 180 */       this
/* 181 */         .xPosition = columnNumber * 32 + PlayerStateButtons.BackgroundProperties.LARGE.getIconMarginLeft() + PlayerStateButtons.BackgroundProperties.LARGE.getIconMarginMiddle() * columnNumber;
/* 182 */       this.yPosition = PlayerStateButtons.BackgroundProperties.LARGE.getIconMarginTop() + 33 * row;
/* 183 */       this.isActive = isActive;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getId() {
/* 191 */       return this.id;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getDescription() {
/* 196 */       if (this.enabled)
/*     */       {
/* 198 */         return this.enabledDescription;
/*     */       }
/*     */       
/* 201 */       return this.disabledDescription;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getXPosition() {
/* 206 */       return this.xPosition;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getYPosition() {
/* 211 */       return this.yPosition;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setEnabled(boolean enabled) {
/* 216 */       this.enabled = enabled;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean getEnabled() {
/* 221 */       return this.enabled;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getNumberOnTextureSheetX() {
/* 226 */       return this.numberOnTextureSheetX;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getNumberOnTextureSheetY() {
/* 231 */       return this.numberOnTextureSheetY;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setIsActive(boolean isActive) {
/* 236 */       this.isActive = isActive;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean getIsActive() {
/* 241 */       return this.isActive;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getColumnNumber() {
/* 246 */       return this.columnNumber;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getRowNumber() {
/* 251 */       return this.rowNumber;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public PlayerStateButtons() {
/* 257 */     super("playerStateButtons");
/*     */     
/* 259 */     this.dragger = new DragController(this);
/* 260 */     this.stateButtonList = Arrays.asList(StateButtonsProperties.values());
/* 261 */     this.matrix = Matrix.createIdentity();
/* 262 */     this.numberOfSlots = this.stateButtonList.size() - 1;
/*     */     
/* 264 */     setPosition(20, 20);
/*     */     
/* 266 */     BackgroundProperties p = BackgroundProperties.LARGE;
/*     */ 
/*     */     
/* 269 */     this.middleslots = this.numberOfSlots / 2 - 2;
/* 270 */     this.componentWidth = p.getStartWidth() + this.middleslots * p.getMiddleWidth() + p.getEndWidth();
/*     */     
/* 272 */     setInitialSize(this.componentWidth, p.getTextureHeight(), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init() {
/* 277 */     initializeBackgroundBuffers();
/* 278 */     initializeButtonBuffers();
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadTextures() {
/* 283 */     this.buttonTextureSheet = ResourceTextureLoader.getNearestTexture("img.iconsheet.buttons0");
/* 284 */     this.backgroundTextureSheet = ResourceTextureLoader.getNearestTexture("img.texture.gui.unitframes");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 294 */     loadTextures();
/*     */     
/* 296 */     if (this.isDirty) {
/*     */       
/* 298 */       initializeButtonBuffers();
/* 299 */       this.isDirty = false;
/*     */     } 
/*     */     
/* 302 */     renderBackground(queue);
/* 303 */     renderButtons(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/* 308 */     Primitive p = queue.reservePrimitive();
/* 309 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 310 */     p.num = this.isbig ? (this.backgroundLength / 4) : 1;
/* 311 */     p.type = Primitive.Type.QUADS;
/* 312 */     p.texture[0] = (Texture)this.backgroundTextureSheet;
/* 313 */     p.vertex = this.vboBackground;
/* 314 */     p.index = null;
/* 315 */     p.offset = 0;
/* 316 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/* 317 */     this.matrix.setTranslation(this.x, this.y, 0.0F);
/* 318 */     queue.queue(p, this.matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderButtons(Queue queue) {
/* 323 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 325 */       if (button.getColumnNumber() < 0)
/*     */         continue; 
/* 327 */       if (!this.isbig && button.getColumnNumber() > 0) {
/*     */         continue;
/*     */       }
/* 330 */       Primitive p = queue.reservePrimitive();
/* 331 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 332 */       p.num = 1;
/* 333 */       p.type = Primitive.Type.QUADS;
/* 334 */       p.texture[0] = (Texture)this.buttonTextureSheet;
/* 335 */       p.vertex = this.vboButtons;
/* 336 */       p.index = null;
/* 337 */       p.offset = button.getColumnNumber() * 4 + button.getRowNumber() * 32;
/* 338 */       if (!button.getIsActive())
/* 339 */         p.r = p.g = p.b = 0.5F; 
/* 340 */       p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/* 341 */       this.matrix.setTranslation(this.x, this.y, 0.0F);
/* 342 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initializeBackgroundBuffers() {
/* 349 */     this.backgroundLength = (this.middleslots + 2) * 4;
/* 350 */     this.vboBackground = VertexBuffer.create(VertexBuffer.Usage.GUI, this.backgroundLength, true, false, false, false, false, 2, 0, false, true);
/* 351 */     FloatBuffer vertex = this.vboBackground.lock();
/*     */     
/* 353 */     BackgroundProperties d = BackgroundProperties.LARGE;
/* 354 */     float h = d.getTextureHeight();
/*     */ 
/*     */     
/* 357 */     vertex.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 358 */     vertex.put(new float[] { d.getStartTCoordLeft(), d.getTCoordTop() });
/*     */     
/* 360 */     vertex.put(new float[] { 0.0F, h, 0.0F });
/* 361 */     vertex.put(new float[] { d.getStartTCoordLeft(), d.getTCoordBottom() });
/*     */     
/* 363 */     vertex.put(new float[] { d.getStartWidth(), h, 0.0F });
/* 364 */     vertex.put(new float[] { d.getStartTCoordRight(), d.getTCoordBottom() });
/*     */     
/* 366 */     vertex.put(new float[] { d.getStartWidth(), 0.0F, 0.0F });
/* 367 */     vertex.put(new float[] { d.getStartTCoordRight(), d.getTCoordTop() });
/*     */ 
/*     */     
/* 370 */     for (int i = 0; i < this.middleslots; i++) {
/*     */       
/* 372 */       vertex.put(new float[] { (i * d.getMiddleWidth() + d.getStartWidth()), 0.0F, 0.0F });
/* 373 */       vertex.put(new float[] { d.getMiddleTCoordLeft(), d.getTCoordTop() });
/*     */       
/* 375 */       vertex.put(new float[] { (i * d.getMiddleWidth() + d.getStartWidth()), h, 0.0F });
/* 376 */       vertex.put(new float[] { d.getMiddleTCoordLeft(), d.getTCoordBottom() });
/*     */       
/* 378 */       vertex.put(new float[] { ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), h, 0.0F });
/* 379 */       vertex.put(new float[] { d.getMiddleTCoordRight(), d.getTCoordBottom() });
/*     */       
/* 381 */       vertex.put(new float[] { ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, 0.0F });
/* 382 */       vertex.put(new float[] { d.getMiddleTCoordRight(), d.getTCoordTop() });
/*     */     } 
/*     */     
/* 385 */     float xoff = (d.getStartWidth() + this.middleslots * d.getMiddleWidth());
/* 386 */     float end_width = d.getEndWidth();
/*     */ 
/*     */     
/* 389 */     vertex.put(new float[] { xoff, 0.0F, 0.0F });
/* 390 */     vertex.put(new float[] { d.getEndTCoordLeft(), d.getTCoordTop() });
/*     */     
/* 392 */     vertex.put(new float[] { xoff, h, 0.0F });
/* 393 */     vertex.put(new float[] { d.getEndTCoordLeft(), d.getTCoordBottom() });
/*     */     
/* 395 */     vertex.put(new float[] { xoff + end_width, h, 0.0F });
/* 396 */     vertex.put(new float[] { d.getEndTCoordRight(), d.getTCoordBottom() });
/*     */     
/* 398 */     vertex.put(new float[] { xoff + end_width, 0.0F, 0.0F });
/* 399 */     vertex.put(new float[] { d.getEndTCoordRight(), d.getTCoordTop() });
/*     */     
/* 401 */     this.vboBackground.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initializeButtonBuffers() {
/* 407 */     this.buttonsLenght = this.numberOfSlots * 4;
/*     */     
/* 409 */     if (this.vboButtons == null)
/* 410 */       this.vboButtons = VertexBuffer.create(VertexBuffer.Usage.GUI, this.buttonsLenght, true, false, false, false, false, 2, 0, true, true); 
/* 411 */     FloatBuffer vertex = this.vboButtons.lock();
/*     */     
/* 413 */     float[] vertexArray = new float[3];
/* 414 */     float[] texArray = new float[2];
/*     */     
/* 416 */     BackgroundProperties d = BackgroundProperties.LARGE;
/*     */     
/* 418 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 420 */       if (button != StateButtonsProperties.INVALID_BUTTON) {
/*     */         int yOffset;
/*     */         
/* 423 */         if (button.getEnabled()) {
/*     */           
/* 425 */           yOffset = 1;
/*     */         }
/*     */         else {
/*     */           
/* 429 */           yOffset = 0;
/*     */         } 
/*     */         
/* 432 */         vertexArray[0] = button.getXPosition();
/* 433 */         vertexArray[1] = button.getYPosition();
/* 434 */         vertexArray[2] = 0.0F;
/*     */         
/* 436 */         texArray[0] = (button.getNumberOnTextureSheetX() * 32) / 512.0F;
/* 437 */         texArray[1] = ((button.getNumberOnTextureSheetY() + yOffset) * 32) / 512.0F;
/*     */         
/* 439 */         vertex.put(vertexArray);
/* 440 */         vertex.put(texArray);
/*     */         
/* 442 */         vertexArray[0] = button.getXPosition();
/* 443 */         vertexArray[1] = (button.getYPosition() + 32);
/* 444 */         vertexArray[2] = 0.0F;
/*     */         
/* 446 */         texArray[0] = (button.getNumberOnTextureSheetX() * 32) / 512.0F;
/* 447 */         texArray[1] = ((button.getNumberOnTextureSheetY() + yOffset + 1) * 32) / 512.0F;
/*     */         
/* 449 */         vertex.put(vertexArray);
/* 450 */         vertex.put(texArray);
/*     */         
/* 452 */         vertexArray[0] = (button.getXPosition() + 32);
/* 453 */         vertexArray[1] = (button.getYPosition() + 32);
/* 454 */         vertexArray[2] = 0.0F;
/*     */         
/* 456 */         texArray[0] = ((button.getNumberOnTextureSheetX() + 1) * 32) / 512.0F;
/* 457 */         texArray[1] = ((button.getNumberOnTextureSheetY() + yOffset + 1) * 32) / 512.0F;
/*     */         
/* 459 */         vertex.put(vertexArray);
/* 460 */         vertex.put(texArray);
/*     */         
/* 462 */         vertexArray[0] = (button.getXPosition() + 32);
/* 463 */         vertexArray[1] = button.getYPosition();
/* 464 */         vertexArray[2] = 0.0F;
/*     */         
/* 466 */         texArray[0] = ((button.getNumberOnTextureSheetX() + 1) * 32) / 512.0F;
/* 467 */         texArray[1] = ((button.getNumberOnTextureSheetY() + yOffset) * 32) / 512.0F;
/*     */         
/* 469 */         vertex.put(vertexArray);
/* 470 */         vertex.put(texArray);
/*     */       } 
/*     */     } 
/*     */     
/* 474 */     this.vboButtons.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 482 */     WurmPopup popup = new WurmPopup("Quickbar Options", "Options", xMouse, yMouse);
/*     */     
/* 484 */     popup.addSeparator();
/*     */     
/* 486 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 488 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 493 */             hud.togglePlayerStateButtonsVisible();
/*     */           }
/*     */         });
/*     */     
/* 497 */     String partiallyName = this.isbig ? "Partially hide window" : "Show full window";
/* 498 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, partiallyName, null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 503 */             PlayerStateButtons.this.toggleSize();
/*     */           }
/*     */         });
/*     */     
/* 507 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void toggleSize() {
/* 512 */     BackgroundProperties p = BackgroundProperties.LARGE;
/* 513 */     if (this.isbig) {
/*     */ 
/*     */       
/* 516 */       this.isbig = !this.isbig;
/* 517 */       this.x = this.x + this.componentWidth - p.getStartWidth();
/* 518 */       this.componentWidth = p.getStartWidth();
/* 519 */       setSize(this.componentWidth, p.getTextureHeight() - 32 - 6);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 524 */       this.isbig = !this.isbig;
/* 525 */       this.componentWidth = p.getStartWidth() + this.middleslots * p.getMiddleWidth() + p.getEndWidth();
/* 526 */       this.x = this.x - this.componentWidth + p.getStartWidth();
/* 527 */       setSize(this.componentWidth, p.getTextureHeight());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resize() {
/* 533 */     BackgroundProperties p = BackgroundProperties.LARGE;
/* 534 */     if (this.isbig) {
/*     */ 
/*     */       
/* 537 */       this.componentWidth = p.getStartWidth() + this.middleslots * p.getMiddleWidth() + p.getEndWidth();
/* 538 */       setSize(this.componentWidth, p.getTextureHeight());
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 543 */       this.componentWidth = p.getStartWidth();
/* 544 */       setSize(this.componentWidth, p.getTextureHeight() - 32 - 6);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 551 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 558 */     StateButtonsProperties button = getHoveredStateButton(xMouse, yMouse);
/* 559 */     this.lastPressedButton = button;
/*     */ 
/*     */     
/* 562 */     if (button == StateButtonsProperties.INVALID_BUTTON) {
/*     */       
/* 564 */       if (clickCount == 2)
/*     */       {
/* 566 */         toggleSize();
/*     */       }
/*     */       
/* 569 */       this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 576 */     StateButtonsProperties button = getHoveredStateButton(xMouse, yMouse);
/*     */     
/* 578 */     if (button == this.lastPressedButton)
/*     */     {
/* 580 */       pressedButton(button);
/*     */     }
/*     */     
/* 583 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 589 */     StateButtonsProperties button = getHoveredStateButton(xMouse, yMouse);
/* 590 */     if (button != StateButtonsProperties.INVALID_BUTTON)
/*     */     {
/* 592 */       pickData.addText(button.getDescription());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private StateButtonsProperties getHoveredStateButton(int xMouse, int yMouse) {
/* 598 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 600 */       if (xMouse >= this.x + button.getXPosition() && xMouse < this.x + button.getXPosition() + 32)
/*     */       {
/* 602 */         if (yMouse >= this.y + button.getYPosition() && yMouse < this.y + button.getYPosition() + 32)
/*     */         {
/* 604 */           return button;
/*     */         }
/*     */       }
/*     */     } 
/* 608 */     return StateButtonsProperties.INVALID_BUTTON;
/*     */   }
/*     */ 
/*     */   
/*     */   private void pressedButton(StateButtonsProperties stateButton) {
/* 613 */     if (stateButton.getIsActive())
/*     */     {
/* 615 */       if (stateButton.getId() != -1) {
/*     */         
/* 617 */         hud.world.getServerConnection().sendToggleSwitchD(stateButton.getId(), stateButton.getEnabled() ? 0 : 1);
/*     */       }
/*     */       else {
/*     */         
/* 621 */         boolean isOpen = false;
/* 622 */         if (stateButton.equals(StateButtonsProperties.BACKPACK)) {
/*     */           
/* 624 */           isOpen = hud.getPaperDollInventory().toggleContainer((byte)20);
/*     */         }
/* 626 */         else if (stateButton.equals(StateButtonsProperties.QUIVER)) {
/*     */           
/* 628 */           isOpen = hud.getPaperDollInventory().toggleContainer((byte)23);
/*     */         }
/* 630 */         else if (stateButton.equals(StateButtonsProperties.MAP)) {
/*     */           
/* 632 */           isOpen = hud.toggleWorldMapVisible();
/*     */         }
/* 634 */         else if (stateButton.equals(StateButtonsProperties.CRAFTING)) {
/*     */           
/* 636 */           isOpen = hud.toggleCreationWindowVisible();
/*     */         }
/* 638 */         else if (stateButton.equals(StateButtonsProperties.COOKING)) {
/*     */           
/* 640 */           isOpen = hud.toggleRecipeListWindowVisible();
/*     */         }
/* 642 */         else if (stateButton.equals(StateButtonsProperties.INVENTORY)) {
/*     */           
/* 644 */           isOpen = hud.toggleInventoryVisible();
/*     */         }
/* 646 */         else if (stateButton.equals(StateButtonsProperties.CHARACTER)) {
/*     */           
/* 648 */           isOpen = hud.togglePaperdollInventoryVisible();
/*     */         }
/* 650 */         else if (stateButton.equals(StateButtonsProperties.SKILLS)) {
/*     */           
/* 652 */           isOpen = hud.toggleSkillsVisible();
/*     */         }
/* 654 */         else if (stateButton.equals(StateButtonsProperties.MAINMENU)) {
/*     */           
/* 656 */           isOpen = hud.toggleMainMenu();
/*     */         }
/* 658 */         else if (stateButton.equals(StateButtonsProperties.JOURNAL)) {
/*     */           
/* 660 */           isOpen = hud.toggleJournalVisible();
/*     */         } 
/*     */         
/* 663 */         stateButton.setEnabled(isOpen);
/* 664 */         this.isDirty = true;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setState(int id, int value) {
/* 672 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 674 */       if (button.getId() == id) {
/*     */         
/* 676 */         boolean enabled = (value != 0);
/* 677 */         button.setEnabled(enabled);
/* 678 */         this.isDirty = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 686 */     this.isbig = ((pos.flags & 0x1) > 0);
/* 687 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/* 688 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/* 689 */     this.x = pos.x;
/* 690 */     this.y = pos.y;
/*     */     
/* 692 */     resize();
/*     */     
/* 694 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 700 */     int flags = 0;
/* 701 */     if (this.isbig) flags |= 0x1; 
/* 702 */     if (!hud.isComponentEnabled(this)) flags |= 0x2; 
/* 703 */     if (this.dragger.isDisabled()) flags |= 0x4; 
/* 704 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setActiveOnButton(StateButtonsProperties buttonType, boolean isActive) {
/* 709 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 711 */       if (button == buttonType) {
/*     */         
/* 713 */         button.setIsActive(isActive);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEnabledOnButton(StateButtonsProperties buttonType, boolean isEnabled) {
/* 721 */     for (StateButtonsProperties button : this.stateButtonList) {
/*     */       
/* 723 */       if (button == buttonType) {
/*     */         
/* 725 */         button.setEnabled(isEnabled);
/* 726 */         this.isDirty = true;
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEnabled(WurmComponent comp, boolean b) {
/* 734 */     if (comp instanceof InventoryWindow) {
/* 735 */       setEnabledOnButton(StateButtonsProperties.INVENTORY, b);
/* 736 */     } else if (comp instanceof SkillWindowComponent) {
/* 737 */       setEnabledOnButton(StateButtonsProperties.SKILLS, b);
/* 738 */     } else if (comp instanceof CreationWindow) {
/* 739 */       setEnabledOnButton(StateButtonsProperties.CRAFTING, b);
/* 740 */     } else if (comp instanceof RecipeListWindow) {
/* 741 */       setEnabledOnButton(StateButtonsProperties.COOKING, b);
/* 742 */     } else if (comp instanceof WorldMap) {
/* 743 */       setEnabledOnButton(StateButtonsProperties.MAP, b);
/* 744 */     } else if (comp instanceof JournalWindow) {
/* 745 */       setEnabledOnButton(StateButtonsProperties.JOURNAL, b);
/* 746 */     } else if (comp instanceof PaperDollInventory) {
/* 747 */       setEnabledOnButton(StateButtonsProperties.CHARACTER, b);
/* 748 */     } else if (comp instanceof MainMenu) {
/* 749 */       setEnabledOnButton(StateButtonsProperties.MAINMENU, b);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlayerStateButtons.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */