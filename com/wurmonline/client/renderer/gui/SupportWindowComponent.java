/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.PlayerObj;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.shared.constants.ProtoConstants;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
/*     */ 
/*     */ public final class SupportWindowComponent
/*     */   extends WWindow implements InputFieldListener, ButtonListener, ProtoConstants {
/*     */   private final WurmInputField input;
/*     */   private final WButton button;
/*  12 */   private final RadioButtonGroup radGroup = new RadioButtonGroup();
/*  13 */   private final WurmTextPanel helpPanel = new WurmTextPanel();
/*  14 */   private final WurmTextPanel headerText = new WurmTextPanel(true);
/*  15 */   private byte selectedCategory = 0;
/*  16 */   private String lastText = "";
/*  17 */   private final float[] colourGreen = ColorDefinitions.COLOR_GREEN;
/*  18 */   private final float[] colourOrange = ColorDefinitions.COLOR_ORANGE;
/*     */   
/*  20 */   private final float[] colourCyan = ColorDefinitions.COLOR_CYAN;
/*  21 */   private final float[] colourYellow = ColorDefinitions.COLOR_YELLOW;
/*  22 */   private final float[] colourError = ColorDefinitions.COLOR_ERROR;
/*     */ 
/*     */   
/*     */   public SupportWindowComponent(PlayerObj player) {
/*  26 */     super("Support window");
/*     */     
/*  28 */     WurmArrayPanel<FlexComponent> infoPanel = new WurmArrayPanel<>(0);
/*  29 */     WurmTextPanel textPanel = new WurmTextPanel(true);
/*  30 */     WurmArrayPanel<FlexComponent> textTable = new WurmArrayPanel<>(1);
/*  31 */     WurmTextPanel text2Panel = new WurmTextPanel(true);
/*  32 */     WurmArrayPanel<FlexComponent> radioTable = new WurmArrayPanel<>(1);
/*  33 */     WurmTextPanel text3Panel = new WurmTextPanel(true);
/*     */ 
/*     */ 
/*     */     
/*  37 */     setTitle("Wurm Support Ticketing System");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  46 */     textPanel.addLine("Welcome to Wurm's Support Ticketing System.");
/*  47 */     textPanel.text = TextFont.getBoldText();
/*  48 */     infoPanel.addComponent(textPanel);
/*     */     
/*  50 */     WurmArrayPanel<FlexComponent> col1 = new WurmArrayPanel<>(0);
/*  51 */     col1.addComponent(textGreenHeader("What this is for:"));
/*  52 */     col1.addComponent(textGreenCell("  - Reporting exploits and sensitive bugs."));
/*  53 */     col1.addComponent(textGreenCell("  - Reporting theft."));
/*  54 */     col1.addComponent(textGreenCell("  - Reporting harassment."));
/*  55 */     col1.addComponent(textGreenCell("  - Asking for help if you are stuck."));
/*  56 */     col1.addComponent(textGreenCell("  - Reporting other rule violations."));
/*  57 */     col1.addComponent(textGreenCell(" "));
/*  58 */     textTable.addComponent(col1);
/*     */     
/*  60 */     WurmArrayPanel<FlexComponent> col2 = new WurmArrayPanel<>(0);
/*  61 */     col2.addComponent(textOrangeHeader("What this is NOT for:"));
/*  62 */     col2.addComponent(textOrangeCell("  - Asking for help destroying houses / fences."));
/*  63 */     col2.addComponent(textOrangeCell("  - Asking for money."));
/*  64 */     col2.addComponent(textOrangeCell("  - Asking for help finding a corpse."));
/*  65 */     col2.addComponent(textOrangeCell("  - Asking for help if you are lost (use the wiki maps section)."));
/*  66 */     col2.addComponent(textOrangeCell("  - Asking for general help (use kingdom chat or the CA chat for that)."));
/*  67 */     col2.addComponent(textOrangeCell("  - Begging for cookies."));
/*  68 */     textTable.addComponent(col2);
/*  69 */     infoPanel.addComponent(textTable);
/*     */ 
/*     */     
/*  72 */     text2Panel.addLine("Please select a category:", this.colourCyan[0], this.colourCyan[1], this.colourCyan[2]);
/*  73 */     text2Panel.text = TextFont.getBoldItalicText();
/*  74 */     infoPanel.addComponent(text2Panel);
/*     */ 
/*     */     
/*  77 */     WurmArrayPanel<FlexComponent> rcol1 = new WurmArrayPanel<>(0);
/*  78 */     rcol1.addComponent(radioCell((byte)1, "Account security problems", "* What is the account name?", "", "", "* Don't tell us what your password is!"));
/*  79 */     rcol1.addComponent(radioCell((byte)5, "Griefing/harassment", "* What is the name of person doing griefing?", "* How are they griefing?", "", ""));
/*  80 */     rcol1.addComponent(radioCell((byte)9, "Stuck", "* Have you tried /stuck or logging out for at least the /lotime?", "* If you are stuck in a fence next to a slope, have you tried turning on climb and relogging?", "", ""));
/*  81 */     radioTable.addComponent(rcol1);
/*     */     
/*  83 */     WurmArrayPanel<FlexComponent> rcol2 = new WurmArrayPanel<>(0);
/*  84 */     rcol2.addComponent(radioCell((byte)2, "Boat stuck", "* What is the name of the boat?", "* Are you the owner?", "* Are you in same village as owner?", "* If so, which village?"));
/*  85 */     rcol2.addComponent(radioCell((byte)6, "Lost horse", "* Only use this following a crash!", "* What is the name of the horse?", "* Is it branded, if so what is the village name?", "* Is it cared for, if so by whom?"));
/*  86 */     rcol2.addComponent(radioCell((byte)10, "Other", "* Only use this if your problem does not fit into any other category!", "", "", ""));
/*  87 */     radioTable.addComponent(rcol2);
/*     */     
/*  89 */     WurmArrayPanel<FlexComponent> rcol3 = new WurmArrayPanel<>(0);
/*  90 */     rcol3.addComponent(radioCell((byte)3, "Exploits / Sensitive Bugs", "* For non-critical bugs please use the Maintenance building forums", "* Describe the bug.", "* Is it reproducible?", "* If so, how?"));
/*  91 */     rcol3.addComponent(radioCell((byte)7, "Password resets", "* You may use /password <oldpassword> <newpassword> in game to change your password", "* What is the account name?", "", "* Don't tell us what your password is.!"));
/*  92 */     radioTable.addComponent(rcol3);
/*     */     
/*  94 */     WurmArrayPanel<FlexComponent> rcol4 = new WurmArrayPanel<>(0);
/*  95 */     rcol4.addComponent(radioCell((byte)4, "Forum access", "* This should only be used on the server that corresponds to the forum you are asking for access to?", "* E.g. from chaos for the chaos forum.", "* What is your username on forum?", ""));
/*  96 */     rcol4.addComponent(radioCell((byte)8, "Payment issues", "* Do check http://forum.wurmonline.com/index.php?/topic/1029-failed-payments/", "* Please email payment@wurmonline.com", "", ""));
/*  97 */     radioTable.addComponent(rcol4);
/*  98 */     infoPanel.addComponent(radioTable);
/*     */ 
/*     */     
/* 101 */     text3Panel.addLine("Information that would be useful:", this.colourYellow[0], this.colourYellow[1], this.colourYellow[2]);
/* 102 */     text3Panel.text = TextFont.getBoldItalicText();
/* 103 */     infoPanel.addComponent(text3Panel);
/* 104 */     infoPanel.addComponent(this.helpPanel);
/*     */     
/* 106 */     WurmScrollPanel textScrollPanel = new WurmScrollPanel(infoPanel, true, true);
/*     */ 
/*     */     
/* 109 */     WurmBorderPanel inputPanel = new WurmBorderPanel("Support window input panel");
/*     */     
/* 111 */     inputHeader("");
/* 112 */     inputPanel.setComponent(this.headerText, 0);
/*     */     
/* 114 */     this.input = new WurmInputField("Support window input", this, -1, 200);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     WurmScrollPanel inputScrollPanel = new WurmScrollPanel(this.input, false, true);
/* 120 */     inputPanel.setComponent(inputScrollPanel, 4);
/*     */     
/* 122 */     WurmArrayPanel<FlexComponent> onEast = new WurmArrayPanel<>(0);
/*     */     
/* 124 */     WurmTextPanel dummyPanel = new WurmTextPanel();
/* 125 */     dummyPanel.addLine("");
/* 126 */     onEast.addComponent(dummyPanel);
/*     */     
/* 128 */     this.button = new WButton("Send", this);
/* 129 */     onEast.addComponent(this.button);
/* 130 */     inputPanel.setComponent(onEast, 1);
/*     */     
/* 132 */     WurmBorderPanel panel = new WurmBorderPanel("Support window main panel");
/* 133 */     panel.setComponent(textScrollPanel, 4);
/* 134 */     panel.setComponent(inputPanel, 2);
/*     */     
/* 136 */     this.resizable = true;
/* 137 */     setComponent(panel);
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
/* 148 */     super.gameTick();
/* 149 */     String newText = this.input.getText();
/*     */     
/* 151 */     if (this.lastText != newText) {
/*     */       
/* 153 */       this.lastText = newText;
/* 154 */       inputHeader("");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String string) {
/* 164 */     sendReport(string);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String changedInput) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {
/* 179 */     closePressed();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton aButton) {
/* 185 */     sendReport(this.input.getText());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton aButton) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void setText(String string) {
/* 196 */     this.input.setTextMoveToEnd(string);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String string) {
/* 201 */     defaultHelpPanel();
/* 202 */     inputHeader("");
/* 203 */     setText(string);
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
/* 214 */     hud.hideSupportWindow();
/* 215 */     setText("");
/*     */   }
/*     */ 
/*     */   
/*     */   private void sendReport(String message) {
/* 220 */     if (this.selectedCategory == 0) {
/*     */       
/* 222 */       inputHeader("You need to select a Category before you Send in a request!");
/* 223 */       this.input.setTextMoveToEnd(message);
/*     */     }
/* 225 */     else if (message.length() < 20) {
/*     */       
/* 227 */       inputHeader("Please give more information, as this will help us solve your problem.");
/* 228 */       this.input.setText(message);
/*     */     }
/*     */     else {
/*     */       
/* 232 */       hud.textMessage(":Event", 0.4F, 0.7F, 0.4F, "Your request for assistance has been submitted to online chat moderators, game masters and developers. Please wait patiently!");
/* 233 */       hud.sendNewTicket(this.selectedCategory, message);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasInputField() {
/* 240 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmInputField getInputField() {
/* 246 */     return this.input;
/*     */   }
/*     */ 
/*     */   
/*     */   private void inputHeader(String message) {
/* 251 */     this.headerText.removeAllLines();
/* 252 */     if (message.length() > 0) {
/* 253 */       this.headerText.addLine(message, this.colourError[0], this.colourError[1], this.colourError[2]);
/*     */     } else {
/* 255 */       this.headerText.addLine("Please enter your issue/problem to contact staff in game:", this.colourCyan[0], this.colourCyan[1], this.colourCyan[2]);
/*     */     } 
/*     */   }
/*     */   
/*     */   private FlexComponent textGreenCell(String text1) {
/* 260 */     WurmTextPanel label1 = new WurmTextPanel();
/* 261 */     label1.addLine(text1, this.colourGreen[0], this.colourGreen[1], this.colourGreen[2]);
/* 262 */     return label1;
/*     */   }
/*     */ 
/*     */   
/*     */   private FlexComponent textOrangeCell(String text1) {
/* 267 */     WurmTextPanel label1 = new WurmTextPanel();
/* 268 */     label1.addLine(text1, this.colourError[0], this.colourError[1], this.colourError[2]);
/* 269 */     return label1;
/*     */   }
/*     */ 
/*     */   
/*     */   private FlexComponent textGreenHeader(String text1) {
/* 274 */     WurmTextPanel label1 = new WurmTextPanel();
/* 275 */     label1.text = TextFont.getBoldItalicText();
/* 276 */     label1.addLine(text1, this.colourGreen[0], this.colourGreen[1], this.colourGreen[2]);
/* 277 */     return label1;
/*     */   }
/*     */ 
/*     */   
/*     */   private FlexComponent textOrangeHeader(String text1) {
/* 282 */     WurmTextPanel label1 = new WurmTextPanel();
/* 283 */     label1.text = TextFont.getBoldItalicText();
/* 284 */     label1.addLine(text1, this.colourError[0], this.colourError[1], this.colourError[2]);
/* 285 */     return label1;
/*     */   }
/*     */ 
/*     */   
/*     */   private void defaultHelpPanel() {
/* 290 */     (this.radGroup.getCheckedRadioButton()).checked = false;
/* 291 */     this.selectedCategory = 0;
/* 292 */     this.helpPanel.removeAllLines();
/* 293 */     this.helpPanel.addLine("* Add plenty of information (at least 20 characters)", this.colourYellow[0], this.colourYellow[1], this.colourYellow[2]);
/* 294 */     this.helpPanel.addLine("* Only send the message once - you will get a reply", this.colourYellow[0], this.colourYellow[1], this.colourYellow[2]);
/* 295 */     this.helpPanel.addLine("");
/* 296 */     this.helpPanel.addLine("");
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmRadioButton radioCell(final byte code, String label, final String help1, final String help2, final String help3, final String help4) {
/* 301 */     WurmRadioButton radioButton = new WurmRadioButton(label + "  ", this.radGroup, this.colourCyan[0], this.colourCyan[1], this.colourCyan[2])
/*     */       {
/*     */ 
/*     */         
/*     */         protected void leftPressed(int xMouse, int yMouse, int clickCount)
/*     */         {
/* 307 */           super.leftPressed(xMouse, yMouse, clickCount);
/*     */           
/* 309 */           if (this.checked) {
/*     */             
/* 311 */             SupportWindowComponent.this.helpPanel.removeAllLines();
/* 312 */             SupportWindowComponent.this.helpPanel.addLine(help1, SupportWindowComponent.this.colourYellow[0], SupportWindowComponent.this.colourYellow[1], SupportWindowComponent.this.colourYellow[2]);
/* 313 */             SupportWindowComponent.this.helpPanel.addLine(help2, SupportWindowComponent.this.colourYellow[0], SupportWindowComponent.this.colourYellow[1], SupportWindowComponent.this.colourYellow[2]);
/* 314 */             SupportWindowComponent.this.helpPanel.addLine(help3, SupportWindowComponent.this.colourYellow[0], SupportWindowComponent.this.colourYellow[1], SupportWindowComponent.this.colourYellow[2]);
/* 315 */             SupportWindowComponent.this.helpPanel.addLine(help4, SupportWindowComponent.this.colourYellow[0], SupportWindowComponent.this.colourYellow[1], SupportWindowComponent.this.colourYellow[2]);
/* 316 */             SupportWindowComponent.this.selectedCategory = code;
/* 317 */             SupportWindowComponent.this.inputHeader("");
/*     */           } 
/*     */         }
/*     */       };
/* 321 */     this.radGroup.add(radioButton);
/* 322 */     return radioButton;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SupportWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */