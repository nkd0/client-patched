/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.shared.constants.ProtoConstants;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MuteWindowComponent
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener, ProtoConstants
/*     */ {
/*     */   private final WurmInputField input;
/*     */   private final WurmInputField iphours;
/*     */   private final WButton button;
/*  34 */   private final RadioButtonGroup radGroup = new RadioButtonGroup();
/*  35 */   private byte selectedMuteType = 0;
/*  36 */   private final WurmTextPanel headerText = new WurmTextPanel(true);
/*  37 */   private final WurmTextPanel reasonText = new WurmTextPanel(true);
/*  38 */   private String reason = "";
/*  39 */   private String lastText = "";
/*  40 */   private final float[] colourCyan = ColorDefinitions.COLOR_CYAN;
/*  41 */   private final float[] colourError = ColorDefinitions.COLOR_ERROR;
/*  42 */   private final float[] colourOrange = ColorDefinitions.COLOR_ORANGE;
/*     */   
/*     */   private String playerName;
/*     */   
/*     */   public MuteWindowComponent() {
/*  47 */     super("Mute window");
/*  48 */     WurmArrayPanel<FlexComponent> infoPanel = new WurmArrayPanel<>(0);
/*  49 */     WurmTextPanel textPanel = new WurmTextPanel(true);
/*  50 */     WurmTextPanel text2Panel = new WurmTextPanel(true);
/*  51 */     WurmArrayPanel<FlexComponent> radioTable = new WurmArrayPanel<>(1);
/*     */     
/*  53 */     setTitle("Chat moderation");
/*  54 */     textPanel.addLine("Chat moderation.");
/*  55 */     textPanel.text = TextFont.getBoldText();
/*  56 */     infoPanel.addComponent(textPanel);
/*     */     
/*  58 */     this.input = new WurmInputField("Mute window input", this, 1, 50);
/*     */ 
/*     */     
/*  61 */     text2Panel.addLine("Please select a mute type:", this.colourCyan[0], this.colourCyan[1], this.colourCyan[2]);
/*  62 */     text2Panel.text = TextFont.getBoldItalicText();
/*  63 */     infoPanel.addComponent(text2Panel);
/*     */ 
/*     */     
/*  66 */     WurmArrayPanel<FlexComponent> rcol1 = new WurmArrayPanel<>(0);
/*  67 */     rcol1.addComponent(radioCell((byte)1, "Mutewarn"));
/*  68 */     rcol1.addComponent(radioCell((byte)2, "Mute"));
/*  69 */     radioTable.addComponent(rcol1);
/*     */     
/*  71 */     WurmArrayPanel<FlexComponent> rcol2 = new WurmArrayPanel<>(0);
/*  72 */     rcol2.addComponent(textCell(""));
/*  73 */     WurmArrayPanel<FlexComponent> cell22 = new WurmArrayPanel<>(1);
/*  74 */     cell22.addComponent(textCell(" Mute for "));
/*  75 */     this.iphours = new WurmInputField("Mute time input", this, 1, 3);
/*  76 */     this.iphours.prompt = "";
/*  77 */     this.iphours.setText("1");
/*  78 */     cell22.addComponent(this.iphours);
/*  79 */     cell22.addComponent(textCell(" hours."));
/*  80 */     rcol2.addComponent(cell22);
/*  81 */     radioTable.addComponent(rcol2);
/*     */     
/*  83 */     infoPanel.addComponent(radioTable);
/*  84 */     inputHeader("");
/*  85 */     infoPanel.addComponent(this.headerText);
/*  86 */     infoPanel.addComponent(this.input);
/*  87 */     reasonHeader("what they said");
/*  88 */     infoPanel.addComponent(this.reasonText);
/*     */ 
/*     */     
/*  91 */     this.button = new WButton("None!", this);
/*  92 */     infoPanel.addComponent(this.button);
/*  93 */     WurmBorderPanel panel = new WurmBorderPanel("Support window main panel");
/*  94 */     panel.setComponent(infoPanel, 4);
/*     */     
/*  96 */     this.resizable = true;
/*  97 */     setComponent(panel);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 103 */     super.gameTick();
/* 104 */     String newText = this.input.getText();
/*     */     
/* 106 */     if (this.lastText != newText) {
/*     */       
/* 108 */       this.lastText = newText;
/*     */       
/* 110 */       inputHeader("");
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
/*     */   public void buttonPressed(WButton aButton) {
/* 122 */     sendReport(this.input.getText());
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
/*     */   public void buttonClicked(WButton aButton) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String aInput) {
/* 144 */     sendReport(aInput);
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
/*     */   public void handleInputChanged(WurmInputField field, String aInput) {}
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
/* 166 */     closePressed();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 172 */     hud.hideMuteWindow();
/*     */   }
/*     */ 
/*     */   
/*     */   private void sendReport(String message) {
/* 177 */     String hours, toSend = message + " " + this.reason;
/* 178 */     toSend = toSend.trim();
/* 179 */     if (toSend.length() > 200) {
/* 180 */       toSend = toSend.substring(0, 199);
/*     */     }
/* 182 */     switch (this.selectedMuteType) {
/*     */       
/*     */       case 1:
/* 185 */         hud.sendMutewarnMessage(this.playerName, toSend);
/*     */         return;
/*     */       
/*     */       case 2:
/* 189 */         hours = this.iphours.getText().trim();
/*     */         
/*     */         try {
/* 192 */           int hour = Integer.parseInt(hours);
/* 193 */           if (hour > 0) {
/* 194 */             hud.sendMuteMessage(this.playerName, hours, toSend);
/*     */           } else {
/* 196 */             inputHeader("invalid Hours.");
/*     */           } 
/* 198 */         } catch (NumberFormatException nfe) {
/*     */           
/* 200 */           inputHeader("invalid Hours.");
/*     */         } 
/*     */         return;
/*     */     } 
/*     */     
/* 205 */     inputHeader("need to select Mute type.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(String thePlayerName, String theReason) {
/* 211 */     setTitle("Mutewarn or Mute " + thePlayerName);
/* 212 */     this.playerName = thePlayerName;
/* 213 */     (this.radGroup.getCheckedRadioButton()).checked = false;
/* 214 */     setMuteType((byte)0);
/* 215 */     inputHeader("");
/* 216 */     reasonHeader(theReason);
/* 217 */     this.input.setText("");
/*     */   }
/*     */ 
/*     */   
/*     */   private void setMuteType(byte code) {
/* 222 */     this.selectedMuteType = code;
/* 223 */     switch (code) {
/*     */       
/*     */       case 1:
/* 226 */         this.button.label = "Mutewarn";
/* 227 */         this.button.setEnabled(true);
/*     */         return;
/*     */       
/*     */       case 2:
/* 231 */         this.button.label = "Mute";
/* 232 */         this.button.setEnabled(true);
/*     */         return;
/*     */     } 
/*     */     
/* 236 */     this.button.label = "First select mute or mutewarn.";
/* 237 */     this.button.setEnabled(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void reasonHeader(String theReason) {
/* 243 */     this.reasonText.removeAllLines();
/* 244 */     this.reasonText.addLine(theReason, this.colourOrange[0], this.colourOrange[1], this.colourOrange[2]);
/* 245 */     this.reason = theReason;
/*     */   }
/*     */ 
/*     */   
/*     */   private void inputHeader(String errorMessage) {
/* 250 */     this.headerText.removeAllLines();
/* 251 */     this.headerText.addLine(errorMessage, this.colourError[0], this.colourError[1], this.colourError[2]);
/* 252 */     this.headerText.addLine("Add any thing extra, it will preceed the line they said.", this.colourCyan[0], this.colourCyan[1], this.colourCyan[2]);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmTextPanel textCell(String label) {
/* 257 */     WurmTextPanel textPanel = new WurmTextPanel(false);
/* 258 */     textPanel.addLine(label);
/* 259 */     return textPanel;
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmRadioButton radioCell(final byte code, String label) {
/* 264 */     WurmRadioButton radioButton = new WurmRadioButton(label + "  ", this.radGroup, this.colourCyan[0], this.colourCyan[1], this.colourCyan[2])
/*     */       {
/*     */ 
/*     */         
/*     */         protected void leftPressed(int xMouse, int yMouse, int clickCount)
/*     */         {
/* 270 */           super.leftPressed(xMouse, yMouse, clickCount);
/*     */           
/* 272 */           if (this.checked) {
/*     */             
/* 274 */             MuteWindowComponent.this.setMuteType(code);
/* 275 */             MuteWindowComponent.this.inputHeader("");
/*     */           } 
/*     */         }
/*     */       };
/* 279 */     this.radGroup.add(radioButton);
/* 280 */     return radioButton;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MuteWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */