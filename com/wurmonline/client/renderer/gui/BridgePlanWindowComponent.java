/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import com.wurmonline.shared.constants.ProtoConstants;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
/*     */ 
/*     */ public final class BridgePlanWindowComponent
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener, ProtoConstants {
/*  11 */   private final WurmArrayPanel<FlexComponent> mainPanel = new WurmArrayPanel<>(0);
/*     */   
/*  13 */   private final WurmTextPanel blankLine = new WurmTextPanel();
/*  14 */   private final WurmTextPanel headerTextPanel = new WurmTextPanel(false);
/*  15 */   private final WurmTextPanel nameText = new WurmTextPanel(false);
/*  16 */   private final WurmInputField nameInput = new WurmInputField("Bridge plan name input", this, 1, 40);
/*     */   
/*     */   private boolean needingValidation = true;
/*  19 */   private final WurmArrayPanel<FlexComponent> infoRow = new WurmArrayPanel<>(1);
/*  20 */   private final WurmTextPanel finaliseText1 = new WurmTextPanel(false);
/*  21 */   private final WButton finaliseButton = new WButton("Finalise", this);
/*  22 */   private final WurmTextPanel finaliseText2 = new WurmTextPanel(false);
/*     */   
/*  24 */   private final WurmArrayPanel<FlexComponent> planHeader = new WurmArrayPanel<>(1);
/*  25 */   private final WurmArrayPanel<FlexComponent> planTable = new WurmArrayPanel<>(1);
/*     */   
/*  27 */   private final WurmTextPanel whatsThis = new WurmTextPanel(false);
/*  28 */   private final WurmTextPanel optHelpText = new WurmTextPanel(false);
/*  29 */   final WurmArrayPanel<FlexComponent> optionsTable = new WurmArrayPanel<>(1);
/*  30 */   private final WurmTextPanel errorHeader = new WurmTextPanel(false);
/*  31 */   private final WurmTextPanel errorText = new WurmTextPanel(false);
/*  32 */   final WurmArrayPanel<FlexComponent> errorTable = new WurmArrayPanel<>(0);
/*     */   
/*  34 */   private final float[] colourOrange = ColorDefinitions.COLOR_ORANGE;
/*  35 */   private final float[] colourError = ColorDefinitions.COLOR_ERROR;
/*     */   
/*  37 */   private String planName = "test name!";
/*  38 */   private byte planDirection = 0;
/*  39 */   private byte planLength = 5;
/*  40 */   private byte planWidth = 1;
/*     */   private int startX;
/*     */   private int startY;
/*     */   private int startH;
/*     */   private int endX;
/*     */   private int endY;
/*     */   private int endH;
/*  47 */   private BridgeConstants.BridgeMaterial planMaterial = BridgeConstants.BridgeMaterial.BRICK;
/*  48 */   private String planCustom = "abCBA";
/*  49 */   private char[] planChars = this.planCustom.toCharArray();
/*     */   private boolean hasError = false;
/*  51 */   private char leftEnd = (this.planDirection == 0) ? 'n' : 'w';
/*  52 */   private char rightEnd = (this.planDirection == 0) ? 's' : 'e';
/*     */ 
/*     */   
/*     */   public BridgePlanWindowComponent() {
/*  56 */     super("Custom Bridge Plan Window");
/*  57 */     this.whatsThis.addLine("Schematic of your bridge plan");
/*  58 */     this.whatsThis.text = TextFont.getBoldItalicText();
/*  59 */     this.optHelpText.addLine("Drag Bridge Part below to a slot above.");
/*  60 */     this.nameText.addLine("Change bridge name here:");
/*  61 */     this.finaliseText1.addLine("Looking good, press ");
/*  62 */     this.finaliseText2.addLine(" to finish planning.");
/*  63 */     this.errorHeader.addLine("Errors:", this.colourError[0], this.colourError[1], this.colourError[2]);
/*  64 */     this.blankLine.addLine("");
/*  65 */     clrErrorMessages();
/*  66 */     this.errorTable.addComponent(this.errorHeader);
/*  67 */     this.errorTable.addComponent(this.errorText);
/*  68 */     this.mainPanel.addComponent(this.blankLine);
/*     */     
/*  70 */     this.nameText.text = TextFont.getBoldText();
/*  71 */     this.mainPanel.addComponent(this.headerTextPanel);
/*  72 */     this.mainPanel.addComponent(this.nameText);
/*  73 */     this.mainPanel.addComponent(this.nameInput);
/*     */ 
/*     */     
/*  76 */     this.mainPanel.addComponent(this.whatsThis);
/*  77 */     this.mainPanel.addComponent(this.planHeader);
/*  78 */     this.mainPanel.addComponent(this.planTable);
/*     */     
/*  80 */     this.mainPanel.addComponent(this.optHelpText);
/*  81 */     this.mainPanel.addComponent(this.optionsTable);
/*  82 */     this.mainPanel.addComponent(this.blankLine);
/*     */     
/*  84 */     setInfoRow(false);
/*  85 */     this.mainPanel.addComponent(this.infoRow);
/*     */ 
/*     */     
/*  88 */     WurmScrollPanel textScrollPanel = new WurmScrollPanel(this.mainPanel, true, true);
/*  89 */     WurmScrollPanel errorScrollPanel = new WurmScrollPanel(this.errorTable, false, true);
/*  90 */     WurmBorderPanel panel = new WurmBorderPanel("Bridge Plan main panel");
/*  91 */     panel.setComponent(textScrollPanel, 4);
/*  92 */     panel.setComponent(errorScrollPanel, 2);
/*     */     
/*  94 */     this.resizable = true;
/*  95 */     setComponent(panel);
/*     */   }
/*     */ 
/*     */   
/*     */   private void clrErrorMessages() {
/* 100 */     this.errorText.removeAllLines();
/* 101 */     this.errorText.addLine("None.");
/* 102 */     this.hasError = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setErrorMessage(String msg) {
/* 107 */     if (msg.length() == 0) {
/* 108 */       clrErrorMessages();
/*     */     } else {
/*     */       
/* 111 */       this.errorText.addLine(msg, this.colourOrange[0], this.colourOrange[1], this.colourOrange[2]);
/* 112 */       this.hasError = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(String aPlanName, byte aPlanDirection, byte aPlanLength, byte aPlanWidth, int aStartX, int aStartY, int aStartH, int aEndX, int aEndY, int aEndH, byte aPlanMaterial, String aPlanCustom) {
/* 122 */     this.planName = aPlanName;
/* 123 */     this.planDirection = aPlanDirection;
/* 124 */     this.planLength = aPlanLength;
/* 125 */     this.planWidth = aPlanWidth;
/* 126 */     this.startX = aStartX;
/* 127 */     this.startY = aStartY;
/* 128 */     this.startH = aStartH;
/* 129 */     this.endX = aEndX;
/* 130 */     this.endY = aEndY;
/* 131 */     this.endH = aEndH;
/* 132 */     this.planMaterial = BridgeConstants.BridgeMaterial.fromByte(aPlanMaterial);
/* 133 */     this.planCustom = aPlanCustom;
/* 134 */     this.planChars = this.planCustom.toCharArray();
/*     */     
/* 136 */     if (this.planMaterial == BridgeConstants.BridgeMaterial.WOOD) {
/* 137 */       setTitle("Plan Wood Bridge");
/* 138 */     } else if (this.planMaterial == BridgeConstants.BridgeMaterial.BRICK) {
/* 139 */       setTitle("Plan Stone Bridge");
/*     */     } else {
/* 141 */       setTitle("Plan Marble Bridge");
/*     */     } 
/* 143 */     this.leftEnd = (this.planDirection == 0) ? 'n' : 'w';
/* 144 */     this.rightEnd = (this.planDirection == 0) ? 's' : 'e';
/*     */     
/* 146 */     this.headerTextPanel.removeAllLines();
/*     */     
/* 148 */     this.headerTextPanel.addLine("Planned bridge area is " + this.planLength + " tiles long and " + this.planWidth + " tile" + ((this.planWidth == 1) ? "" : "s") + " wide.");
/*     */     
/* 150 */     this.nameInput.setText(this.planName);
/* 151 */     int newWidth = 420;
/*     */     
/* 153 */     int tableWidth = addPlanTable();
/*     */ 
/*     */     
/* 156 */     int optWidth = 0;
/* 157 */     if (this.planMaterial == BridgeConstants.BridgeMaterial.WOOD) {
/* 158 */       optWidth = addOptions(" a A C S ");
/*     */     } else {
/* 160 */       optWidth = addOptions(" aAbBDECS ");
/*     */     } 
/* 162 */     this.finaliseButton.setEnabled(true);
/* 163 */     newWidth = Math.max(newWidth, tableWidth);
/* 164 */     newWidth = Math.max(newWidth, optWidth);
/* 165 */     int newHeight = 450;
/* 166 */     setSize(newWidth, 450);
/*     */     
/* 168 */     int initialX = Math.round((SCREEN_WIDTH - newWidth) * 0.5F);
/* 169 */     int initialY = Math.round((SCREEN_HEIGHT - 450) * 0.5F);
/*     */     
/* 171 */     setLocation(initialX, initialY, newWidth, 450);
/*     */   }
/*     */ 
/*     */   
/*     */   private int addOptions(String opts) {
/* 176 */     this.optionsTable.removeAllComponents();
/* 177 */     int thewidth = 0;
/* 178 */     for (char c : opts.toCharArray()) {
/*     */       
/* 180 */       WurmArrayPanel<FlexComponent> optColumn = new WurmArrayPanel<>(0);
/* 181 */       optColumn.addComponent(imageOption(c, getType(c), getAltText(c)));
/* 182 */       WurmTextPanel wtp = new WurmTextPanel(true);
/* 183 */       wtp.setLineIndent("");
/* 184 */       wtp.addLine(getAltText(c));
/* 185 */       optColumn.addComponent(wtp);
/* 186 */       thewidth += optColumn.width;
/* 187 */       this.optionsTable.addComponent(optColumn);
/*     */     } 
/* 189 */     return 10 + thewidth;
/*     */   }
/*     */ 
/*     */   
/*     */   private int addPlanTable() {
/* 194 */     this.planHeader.removeAllComponents();
/* 195 */     this.planTable.removeAllComponents();
/*     */     
/* 197 */     int thewidth = 0;
/* 198 */     this.planHeader.addComponent(headerLabel(-1));
/* 199 */     this.planTable.addComponent(imageOption(this.leftEnd, getType(this.leftEnd), getAltText(this.leftEnd)));
/*     */ 
/*     */     
/* 202 */     int offset = 0;
/* 203 */     for (char c : this.planChars) {
/*     */       
/* 205 */       this.planHeader.addComponent(headerLabel(offset));
/* 206 */       this.planTable.addComponent(imageCell(offset++, getType(c), getAltText(c)));
/* 207 */       thewidth += 34;
/*     */     } 
/*     */     
/* 210 */     this.planHeader.addComponent(headerLabel(-2));
/* 211 */     this.planTable.addComponent(imageOption(this.rightEnd, getType(this.rightEnd), getAltText(this.rightEnd)));
/* 212 */     return thewidth;
/*     */   }
/*     */ 
/*     */   
/*     */   private FlexComponent headerLabel(int number) {
/* 217 */     WurmArrayPanel<FlexComponent> headerCol = new WurmArrayPanel<>(0);
/* 218 */     WurmTextPanel wtp = new WurmTextPanel(false);
/* 219 */     if (number >= 0) {
/* 220 */       if (number < 9)
/* 221 */       { wtp.addLine("  " + (number + 1)); }
/*     */       else
/* 223 */       { wtp.addLine(" " + (number + 1)); } 
/* 224 */     } else if (number == -1) {
/* 225 */       wtp.addLine(" No:");
/*     */     } else {
/* 227 */       wtp.addLine(" ");
/* 228 */     }  headerCol.addComponent(wtp);
/* 229 */     headerCol.addComponent(new WurmImage("img.gui.bridge.blank", "", 34, 2));
/* 230 */     return headerCol;
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmImage imageCell(final int offset, String img, String altText) {
/* 235 */     WurmImage wurmImage = new WurmImage(img, altText, 34, 34)
/*     */       {
/*     */ 
/*     */ 
/*     */         
/*     */         protected void itemDropped(int xMouse, int yMouse, DraggableComponent draggedItem)
/*     */         {
/* 242 */           if (draggedItem instanceof BridgePart) {
/*     */             
/* 244 */             BridgePart bp = (BridgePart)draggedItem;
/* 245 */             if (!getResourceName().equals(bp.getImage().getResourceName())) {
/*     */               
/* 247 */               setImage(bp.getImage());
/* 248 */               BridgePlanWindowComponent.this.planChars[offset] = bp.getBridgePart();
/* 249 */               BridgePlanWindowComponent.this.planCustom = String.valueOf(BridgePlanWindowComponent.this.planChars);
/* 250 */               BridgePlanWindowComponent.this.checkWholePlan();
/*     */             } 
/*     */           } 
/*     */         }
/*     */       };
/* 255 */     return wurmImage;
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmImage imageOption(final char bPart, String img, String altText) {
/* 260 */     WurmImage wurmImage = new WurmImage(img, altText, 34, 34)
/*     */       {
/*     */ 
/*     */ 
/*     */         
/*     */         protected void mouseDragged(int xMouse, int yMouse)
/*     */         {
/* 267 */           BridgePlanWindowComponent.this.dragger.mouseDragged(xMouse, yMouse);
/* 268 */           hud.startDrag(new BridgePart(bPart, this));
/*     */         }
/*     */       };
/* 271 */     return wurmImage;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getType(char c) {
/* 276 */     String img = "img.gui.bridge.";
/* 277 */     String mat = this.planMaterial.getTextureName() + ".";
/* 278 */     switch (c) {
/*     */       
/*     */       case 'A':
/* 281 */         return "img.gui.bridge." + mat + "abutment.right";
/*     */       case 'a':
/* 283 */         return "img.gui.bridge." + mat + "abutment.left";
/*     */       case 'B':
/* 285 */         return "img.gui.bridge." + mat + "bracing.right";
/*     */       case 'b':
/* 287 */         return "img.gui.bridge." + mat + "bracing.left";
/*     */       case 'C':
/* 289 */         return "img.gui.bridge." + mat + "crown";
/*     */       case 'D':
/* 291 */         return "img.gui.bridge." + mat + "double";
/*     */       case 'E':
/* 293 */         return "img.gui.bridge." + mat + "end";
/*     */       case 'F':
/* 295 */         return "img.gui.bridge." + mat + "floating";
/*     */       case 'S':
/* 297 */         return "img.gui.bridge." + mat + "support";
/*     */       case 'n':
/* 299 */         return "img.gui.bridge.north";
/*     */       case 'e':
/* 301 */         return "img.gui.bridge.east";
/*     */       case 's':
/* 303 */         return "img.gui.bridge.south";
/*     */       case 'w':
/* 305 */         return "img.gui.bridge.west";
/*     */       case ' ':
/* 307 */         return "img.gui.bridge.blank";
/*     */     } 
/* 309 */     return "img.gui.bridge.unknown";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getAltText(char c) {
/* 315 */     switch (c) {
/*     */       
/*     */       case 'A':
/* 318 */         return "abutment (narrow on left)";
/*     */       case 'a':
/* 320 */         return "abutment (narrow on right)";
/*     */       case 'B':
/* 322 */         return "bracing (narrow on left)";
/*     */       case 'b':
/* 324 */         return "bracing (narrow on right)";
/*     */       case 'C':
/* 326 */         return "crown";
/*     */       case 'D':
/* 328 */         return "double bracing";
/*     */       case 'E':
/* 330 */         return "double abutment";
/*     */       case 'F':
/* 332 */         return "floating";
/*     */       case 'S':
/* 334 */         return "support";
/*     */       case 'n':
/* 336 */         return "north end";
/*     */       case 'e':
/* 338 */         return "east end";
/*     */       case 's':
/* 340 */         return "south end";
/*     */       case 'w':
/* 342 */         return "west end";
/*     */       case ' ':
/* 344 */         return "";
/*     */     } 
/* 346 */     return "unknown";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void setInfoRow(boolean needsValidation) {
/* 352 */     if (this.needingValidation != needsValidation) {
/*     */       
/* 354 */       this.infoRow.removeAllComponents();
/* 355 */       if (!needsValidation) {
/*     */         
/* 357 */         this.infoRow.addComponent(this.finaliseText1);
/* 358 */         this.finaliseButton.setEnabled(true);
/* 359 */         this.infoRow.addComponent(this.finaliseButton);
/* 360 */         this.infoRow.addComponent(this.finaliseText2);
/*     */       } 
/* 362 */       this.needingValidation = needsValidation;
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
/*     */   public void gameTick() {
/* 374 */     super.gameTick();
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
/*     */   public void buttonPressed(WButton button) {
/* 386 */     hud.sendBuildingPlan(this.startX, this.startY, this.startH, this.endX, this.endY, this.endH, this.planName, this.planDirection, this.planMaterial.getCode(), this.planCustom);
/* 387 */     this.finaliseButton.setEnabled(false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void checkWholePlan() {
/* 392 */     this.errorText.removeAllLines();
/* 393 */     this.hasError = false;
/* 394 */     if (!checkCombo('n', this.planChars[0]))
/* 395 */       setErrorMessage("First slot cannot have " + getAltText(this.planChars[0]) + " next to " + getAltText(this.leftEnd) + "."); 
/* 396 */     checkPlan();
/* 397 */     if (!checkCombo(this.planChars[this.planChars.length - 1], 's'))
/* 398 */       setErrorMessage("Last slot cannot have (" + getAltText(this.planChars[this.planChars.length - 1]) + " next to " + getAltText(this.rightEnd) + "."); 
/* 399 */     setInfoRow(this.hasError);
/* 400 */     if (!this.hasError) {
/* 401 */       clrErrorMessages();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean checkPlan() {
/* 408 */     if (this.planMaterial == BridgeConstants.BridgeMaterial.WOOD)
/*     */     {
/* 410 */       if (this.planCustom.contains("CCCC"))
/* 411 */         setErrorMessage("Cannot have more than three crowns next to each other."); 
/*     */     }
/* 413 */     for (int i = 0; i < this.planChars.length - 1; i++) {
/*     */       
/* 415 */       if (!checkCombo(this.planChars[i], this.planChars[i + 1]))
/*     */       {
/* 417 */         setErrorMessage("Slot " + (i + 1) + "-" + (i + 2) + " cannot have " + getAltText(this.planChars[i + 1]) + " next to " + getAltText(this.planChars[i]) + ".");
/*     */       }
/*     */     } 
/* 420 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean checkCombo(char left, char right) {
/* 427 */     String combo = String.valueOf(left) + String.valueOf(right);
/* 428 */     if (this.planMaterial == BridgeConstants.BridgeMaterial.WOOD)
/*     */     {
/*     */ 
/*     */       
/* 432 */       return "na nC nA CC aA aC AS As as CA CS Cs Sa SC".contains(combo);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 437 */     return "na nE aA ab aD AS As bB bC BA CB DA ES Es Sa SE".contains(combo);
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
/*     */   public void buttonClicked(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {
/* 470 */     closePressed();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 481 */     hud.closeBridgePlanWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {
/* 488 */     this.planName = input;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\BridgePlanWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */