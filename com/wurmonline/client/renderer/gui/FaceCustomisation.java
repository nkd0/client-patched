/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.PlayerFace;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.util.Random;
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
/*     */ public class FaceCustomisation
/*     */   extends WWindow
/*     */   implements ButtonListener
/*     */ {
/*     */   private final int[] types;
/*     */   private final String[] typeNames;
/*     */   private PlayerBodyRenderable playerBody;
/*     */   private final Random random;
/*     */   private final WButton[] backButtons;
/*     */   private final WButton[] forwardButtons;
/*     */   private final WurmTextPanel[] textPanels;
/*  31 */   private PlayerFace playerface = new PlayerFace();
/*     */   private final WurmBorderPanel mainPanel;
/*     */   private WurmDecorator southDecorator;
/*     */   private boolean update = true;
/*  35 */   private float rotation = 0.0F;
/*  36 */   private int lastMX = 0;
/*  37 */   private int lastMY = 0;
/*     */ 
/*     */   
/*     */   private boolean isMale = false;
/*     */   
/*  42 */   private long oldFaceId = 0L;
/*     */   
/*  44 */   private long mirrorItemId = 0L;
/*     */   
/*     */   private final WurmDecorator okCancel;
/*     */   
/*     */   private final WurmDecorator verifyPopup;
/*     */   private boolean isChangeButtonsClickable = true;
/*     */   
/*     */   public FaceCustomisation(PlayerBodyRenderable playerBody) {
/*  52 */     super("FaceCustomisation");
/*     */     
/*  54 */     setTitle("Face Customization");
/*  55 */     this.resizable = false;
/*  56 */     this.closeable = false;
/*  57 */     this.minimized = false;
/*  58 */     setPosition(0, 0);
/*     */     
/*  60 */     int textScalar = Options.fontSizeDefault.value() - 10;
/*     */ 
/*     */ 
/*     */     
/*  64 */     int initialSizeX = 510 + 6 * textScalar;
/*  65 */     int initialSizeY = 558;
/*     */     
/*  67 */     setInitialSize(initialSizeX, 558, false);
/*  68 */     this.playerBody = playerBody;
/*     */     
/*  70 */     this.mainPanel = new WurmBorderPanel("faceCustomisation");
/*  71 */     this.random = new Random();
/*     */     
/*  73 */     int size = 10;
/*  74 */     this.textPanels = new WurmTextPanel[10];
/*  75 */     this.backButtons = new WButton[10];
/*  76 */     this.forwardButtons = new WButton[10];
/*  77 */     this.types = new int[10];
/*  78 */     this.typeNames = new String[10];
/*     */     
/*  80 */     for (int i = 0; i < this.types.length; i++)
/*     */     {
/*  82 */       this.types[i] = 0;
/*     */     }
/*     */     
/*  85 */     this.isMale = this.playerBody.isMale();
/*  86 */     rebuildTypeNames();
/*     */     
/*  88 */     this.okCancel = initializeOkeyButtons();
/*  89 */     this.verifyPopup = createverifyPopup();
/*     */     
/*  91 */     switchToDecorator(this.okCancel, 1);
/*     */     
/*  93 */     initialize();
/*  94 */     setComponent(this.mainPanel);
/*  95 */     playerBody.getEquippedArmor().setIsChanged(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTypeFromOldFace(long oldFaceId) {
/* 100 */     this.oldFaceId = oldFaceId;
/* 101 */     this.playerface.loadFace(oldFaceId, this.isMale, this.playerBody.getBloodKingdomId());
/*     */     
/* 103 */     this.types[0] = this.playerface.getHeadType();
/* 104 */     this.types[1] = this.playerface.getEyeType();
/* 105 */     this.types[2] = this.playerface.getNoseType();
/* 106 */     this.types[3] = this.playerface.getMouthType();
/* 107 */     this.types[4] = this.playerface.getComplexionType();
/* 108 */     this.types[5] = this.playerface.getSkinColor();
/* 109 */     this.types[6] = this.playerface.getEyeColor();
/* 110 */     this.types[7] = this.playerface.getHairType();
/* 111 */     this.types[8] = this.playerface.getFacialHairOrEyeBrow();
/* 112 */     this.types[9] = this.playerface.getHairColorValue();
/*     */     
/* 114 */     this.playerBody.setIsPaperDollOnlyFace(true);
/*     */   }
/*     */ 
/*     */   
/*     */   private void rebuildTypeNames() {
/* 119 */     if (this.isMale) {
/*     */       
/* 121 */       this.typeNames[0] = "Head";
/* 122 */       this.typeNames[1] = "Eyes";
/* 123 */       this.typeNames[2] = "Nose";
/* 124 */       this.typeNames[3] = "Chin";
/* 125 */       this.typeNames[4] = "Complexion";
/* 126 */       this.typeNames[5] = "Skin Color";
/* 127 */       this.typeNames[6] = "Eye Color";
/* 128 */       this.typeNames[7] = "Hair";
/* 129 */       this.typeNames[8] = "Facial Hair";
/* 130 */       this.typeNames[9] = "Hair Color";
/*     */     }
/*     */     else {
/*     */       
/* 134 */       this.typeNames[0] = "Head";
/* 135 */       this.typeNames[1] = "Eyes";
/* 136 */       this.typeNames[2] = "Nose";
/* 137 */       this.typeNames[3] = "Chin";
/* 138 */       this.typeNames[4] = "Complexion";
/* 139 */       this.typeNames[5] = "Skin Color";
/* 140 */       this.typeNames[6] = "Eye Color";
/* 141 */       this.typeNames[7] = "Hair";
/* 142 */       this.typeNames[8] = "Eye Brow";
/* 143 */       this.typeNames[9] = "Hair Color";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 150 */     super.renderComponent(queue, alpha);
/*     */     
/* 152 */     WindowPosition windowPosition = createPositionHints();
/*     */     
/* 154 */     hud.getPaperDollRendererFaceCustomization().requestRender(this.playerBody, this.rotation, windowPosition.width - 150, windowPosition.height - 90, true);
/* 155 */     Renderer.texturedQuadAlphaBlend(queue, hud.getPaperDollRendererFaceCustomization().getTexture(), 1.0F, 1.0F, 1.0F, 1.0F, (this.x + 10), (this.y + 60), (windowPosition.width - 150), (windowPosition.height - 90), 0.0F, 1.0F, 1.0F, -1.0F);
/*     */ 
/*     */     
/* 158 */     if (this.southDecorator != null) {
/* 159 */       this.southDecorator.renderComponent(queue, alpha);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 165 */     super.leftPressed(xMouse, yMouse, clickCount);
/*     */     
/* 167 */     this.lastMX = xMouse;
/* 168 */     this.lastMY = yMouse;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 174 */     super.leftPressed(xMouse, yMouse, clickCount);
/*     */     
/* 176 */     this.lastMX = xMouse;
/* 177 */     this.lastMY = yMouse;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 183 */     super.mouseDragged(xMouse, yMouse);
/*     */     
/* 185 */     if (xMouse >= this.x + 20 && xMouse <= this.x + this.width - 136) {
/* 186 */       this.rotation += (xMouse - this.lastMX);
/*     */     }
/* 188 */     this.lastMX = xMouse;
/* 189 */     this.lastMY = yMouse;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 202 */     if (this.isMale != this.playerBody.isMale()) {
/*     */       
/* 204 */       this.isMale = this.playerBody.isMale();
/* 205 */       rebuildTypeNames();
/* 206 */       initialize();
/*     */     } 
/*     */     
/* 209 */     if (this.update) {
/*     */       
/* 211 */       layout();
/* 212 */       this.update = false;
/* 213 */       for (int i = 0; i < this.textPanels.length; i++) {
/*     */         
/* 215 */         this.textPanels[i].removeAllLines();
/* 216 */         this.textPanels[i].addLine(String.valueOf(this.types[i]));
/*     */       } 
/*     */       
/* 219 */       this.playerface.save(this.types[0], this.types[1], this.types[2], this.types[3], this.types[4], this.types[5], this.types[6], this.types[7], this.types[8], this.types[9], this.playerBody
/* 220 */           .getBloodKingdomId());
/* 221 */       this.playerBody.setFace(this.playerface);
/*     */     } 
/*     */     
/* 224 */     super.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 230 */     this.update = true;
/*     */ 
/*     */     
/* 233 */     if (this.isChangeButtonsClickable)
/*     */     {
/* 235 */       for (int i = 0; i < this.backButtons.length; i++) {
/*     */         
/* 237 */         if (this.backButtons[i].equals(button)) {
/*     */           
/* 239 */           this.types[i] = this.types[i] - 1;
/*     */           
/* 241 */           if (this.types[i] < 0)
/*     */           {
/* 243 */             this.types[i] = 7;
/*     */           }
/*     */         }
/* 246 */         else if (this.forwardButtons[i].equals(button)) {
/*     */           
/* 248 */           this.types[i] = this.types[i] + 1;
/*     */           
/* 250 */           if (this.types[i] > 7)
/*     */           {
/* 252 */             this.types[i] = 0;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 258 */     if (button.label.equals("Cancel")) {
/*     */       
/* 260 */       hud.removeDynamicComponent(this);
/*     */       
/* 262 */       this.playerBody.setIsPaperDollOnlyFace(false);
/* 263 */       this.playerface.save(this.oldFaceId, this.playerBody.getBloodKingdomId());
/* 264 */       this.playerBody.setFace(this.playerface);
/* 265 */       this.isChangeButtonsClickable = true;
/*     */     }
/* 267 */     else if (button.label.equals("Random")) {
/*     */ 
/*     */       
/* 270 */       if (this.isChangeButtonsClickable)
/*     */       {
/* 272 */         this.types[0] = this.random.nextInt(8);
/* 273 */         this.types[1] = this.random.nextInt(8);
/* 274 */         this.types[2] = this.random.nextInt(8);
/* 275 */         this.types[3] = this.random.nextInt(8);
/* 276 */         this.types[4] = this.random.nextInt(8);
/* 277 */         this.types[5] = this.random.nextInt(8);
/* 278 */         this.types[6] = this.random.nextInt(8);
/* 279 */         this.types[7] = this.random.nextInt(8);
/* 280 */         this.types[8] = this.random.nextInt(8);
/* 281 */         this.types[9] = this.random.nextInt(8);
/*     */       }
/*     */     
/* 284 */     } else if (button.label.equals("Ok")) {
/*     */       
/* 286 */       switchToDecorator(this.verifyPopup, 3);
/* 287 */       this.isChangeButtonsClickable = false;
/*     */     }
/* 289 */     else if (button.label.equals("Yes")) {
/*     */       
/* 291 */       hud.removeDynamicComponent(this);
/* 292 */       this.playerBody.setIsPaperDollOnlyFace(false);
/*     */       
/* 294 */       long face = this.playerface.save(this.types[0], this.types[1], this.types[2], this.types[3], this.types[4], this.types[5], this.types[6], this.types[7], this.types[8], this.types[9], this.playerBody
/* 295 */           .getBloodKingdomId());
/*     */ 
/*     */       
/* 298 */       hud.world.getServerConnection().sendNewFace(face, this.mirrorItemId);
/*     */       
/* 300 */       switchToDecorator(this.okCancel, 1);
/* 301 */       this.isChangeButtonsClickable = true;
/*     */     }
/* 303 */     else if (button.label.equals("No")) {
/*     */       
/* 305 */       switchToDecorator(this.okCancel, 1);
/* 306 */       this.isChangeButtonsClickable = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 313 */     hud.removeComponent(this);
/*     */   }
/*     */ 
/*     */   
/*     */   private void initialize() {
/* 318 */     WurmDecorator[] buttonPanels = new WurmDecorator[10];
/* 319 */     for (int i = 0; i < buttonPanels.length; i++) {
/*     */       
/* 321 */       buttonPanels[i] = initialOptionButtons(i);
/* 322 */       (buttonPanels[i]).align = 2;
/* 323 */       buttonPanels[i].pack();
/*     */     } 
/*     */     
/* 326 */     WurmDecorator randomButtonDecorator = initializeRandomButton();
/* 327 */     randomButtonDecorator.align = 2;
/* 328 */     randomButtonDecorator.pack();
/*     */     
/* 330 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(0, 300, 600);
/* 331 */     WurmPanel StartSpacer = new WurmPanel(10, 10, false);
/* 332 */     WurmPanel spacer = new WurmPanel(10, 3, false);
/*     */     
/* 334 */     array.addComponent(StartSpacer);
/* 335 */     array.addComponent(buttonPanels[0]);
/* 336 */     array.addComponent(spacer);
/* 337 */     array.addComponent(buttonPanels[1]);
/* 338 */     array.addComponent(spacer);
/* 339 */     array.addComponent(buttonPanels[2]);
/* 340 */     array.addComponent(spacer);
/* 341 */     array.addComponent(buttonPanels[3]);
/* 342 */     array.addComponent(spacer);
/* 343 */     array.addComponent(buttonPanels[4]);
/* 344 */     array.addComponent(spacer);
/* 345 */     array.addComponent(buttonPanels[5]);
/* 346 */     array.addComponent(spacer);
/* 347 */     array.addComponent(buttonPanels[6]);
/* 348 */     array.addComponent(spacer);
/* 349 */     array.addComponent(buttonPanels[7]);
/* 350 */     array.addComponent(spacer);
/* 351 */     array.addComponent(buttonPanels[8]);
/* 352 */     array.addComponent(spacer);
/* 353 */     array.addComponent(buttonPanels[9]);
/* 354 */     array.addComponent(spacer);
/* 355 */     array.addComponent(randomButtonDecorator);
/*     */     
/* 357 */     WurmDecorator wurmDecorator = new WurmDecorator(array);
/* 358 */     wurmDecorator.align = 2;
/* 359 */     wurmDecorator.pack();
/*     */     
/* 361 */     this.mainPanel.setComponent(wurmDecorator, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeOkeyButtons() {
/* 366 */     WButton cancelButton = new WButton("Cancel", this);
/* 367 */     cancelButton.setSize(TextFont.getText().getWidth("Cancel") + Options.fontSizeDefault.value(), 10);
/* 368 */     cancelButton.sizeFlags = 3;
/*     */     
/* 370 */     WButton okButton = new WButton("Ok", this);
/* 371 */     okButton.setSize(TextFont.getText().getWidth("Ok") + Options.fontSizeDefault.value(), 10);
/* 372 */     okButton.sizeFlags = 3;
/*     */     
/* 374 */     WurmPanel startSpacer = new WurmPanel(200, 0, false);
/* 375 */     WurmPanel spacer = new WurmPanel(16, cancelButton.height + 8, false);
/* 376 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, okButton.width + spacer.width + cancelButton.width, spacer.height);
/*     */ 
/*     */     
/* 379 */     array.addComponent(startSpacer);
/* 380 */     array.addComponent(okButton);
/* 381 */     array.addComponent(spacer);
/* 382 */     array.addComponent(cancelButton);
/*     */     
/* 384 */     return new WurmDecorator(array);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initialOptionButtons(int index) {
/* 389 */     WurmTextPanel namePanel = new WurmTextPanel();
/* 390 */     namePanel.addLine(this.typeNames[index]);
/* 391 */     namePanel.setSize(TextFont.getText().getWidth("Complexion") + Options.fontSizeDefault.value() - 10, 30);
/* 392 */     namePanel.sizeFlags = 3;
/*     */     
/* 394 */     this.backButtons[index] = new WButton("<-", this);
/* 395 */     this.backButtons[index].setSize(30, 10);
/* 396 */     (this.backButtons[index]).sizeFlags = 3;
/*     */     
/* 398 */     this.textPanels[index] = new WurmTextPanel();
/* 399 */     this.textPanels[index].addLine(String.valueOf(this.types[index]));
/* 400 */     this.textPanels[index].setSize(20, 30);
/* 401 */     (this.textPanels[index]).sizeFlags = 3;
/*     */     
/* 403 */     this.forwardButtons[index] = new WButton("->", this);
/* 404 */     this.forwardButtons[index].setSize(30, 10);
/* 405 */     (this.forwardButtons[index]).sizeFlags = 3;
/*     */     
/* 407 */     WurmPanel spacer = new WurmPanel(10, (this.backButtons[index]).height + 8, false);
/* 408 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, namePanel.width + (this.backButtons[index]).width + spacer.width + (this.textPanels[index]).width + (this.forwardButtons[index]).width + spacer.width, spacer.height);
/*     */ 
/*     */     
/* 411 */     array.addComponent(namePanel);
/* 412 */     array.addComponent(this.backButtons[index]);
/* 413 */     array.addComponent(spacer);
/* 414 */     array.addComponent(this.textPanels[index]);
/* 415 */     array.addComponent(this.forwardButtons[index]);
/* 416 */     array.addComponent(spacer);
/*     */     
/* 418 */     return new WurmDecorator(array);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeRandomButton() {
/* 423 */     WButton randomButton = new WButton("Random", this);
/* 424 */     randomButton.setSize(TextFont.getText().getWidth("Random") + Options.fontSizeDefault.value(), 30);
/* 425 */     randomButton.sizeFlags = 3;
/*     */     
/* 427 */     WurmPanel spacer = new WurmPanel(10, randomButton.height + 8, false);
/* 428 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, randomButton.width + spacer.width, spacer.height);
/*     */ 
/*     */     
/* 431 */     array.addComponent(randomButton);
/* 432 */     array.addComponent(spacer);
/*     */     
/* 434 */     return new WurmDecorator(array);
/*     */   }
/*     */ 
/*     */   
/*     */   public WurmDecorator createverifyPopup() {
/* 439 */     WurmTextPanel namePanel = new WurmTextPanel();
/* 440 */     namePanel.addLine("Are you sure?");
/* 441 */     namePanel.setSize(TextFont.getText().getWidth("Are you sure?   ") + Options.fontSizeDefault.value() - 10, 30);
/* 442 */     namePanel.sizeFlags = 3;
/*     */     
/* 444 */     WButton yesButton = new WButton("Yes", this);
/* 445 */     yesButton.setSize(TextFont.getText().getWidth("Yes") + Options.fontSizeDefault.value(), 10);
/* 446 */     yesButton.sizeFlags = 3;
/*     */     
/* 448 */     WButton noButton = new WButton("No", this);
/* 449 */     noButton.setSize(TextFont.getText().getWidth("No") + Options.fontSizeDefault.value(), 10);
/* 450 */     noButton.sizeFlags = 3;
/*     */ 
/*     */     
/* 453 */     WurmPanel spacer = new WurmPanel(7, 5, false);
/* 454 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, yesButton.width + spacer.width + noButton.width, 40);
/*     */ 
/*     */ 
/*     */     
/* 458 */     array.addComponent(spacer);
/* 459 */     array.addComponent(yesButton);
/* 460 */     array.addComponent(spacer);
/* 461 */     array.addComponent(noButton);
/*     */     
/* 463 */     WurmArrayPanel<FlexComponent> resultArray = new WurmArrayPanel<>(0, namePanel.width, spacer.height);
/*     */ 
/*     */ 
/*     */     
/* 467 */     resultArray.addComponent(namePanel);
/* 468 */     resultArray.addComponent(spacer);
/* 469 */     resultArray.addComponent(array);
/*     */     
/* 471 */     return new WurmDecorator(resultArray);
/*     */   }
/*     */ 
/*     */   
/*     */   private void switchToDecorator(WurmDecorator decorator, int alignement) {
/* 476 */     decorator.align = alignement;
/* 477 */     decorator.pack();
/* 478 */     this.mainPanel.setComponent(decorator, 2);
/* 479 */     this.southDecorator = decorator;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMirrorItemId(long mirrorItemId) {
/* 484 */     this.mirrorItemId = mirrorItemId;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\FaceCustomisation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */