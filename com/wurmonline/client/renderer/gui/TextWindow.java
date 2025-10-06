/*     */ package com.wurmonline.client.renderer.gui;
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
/*     */ 
/*     */ public class TextWindow
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener
/*     */ {
/*  28 */   final WurmBorderPanel borderPanel = new WurmBorderPanel("Text window main panel");
/*     */   
/*     */   private TextWindowListener callee;
/*     */   
/*     */   private final WButton okButton;
/*     */   
/*     */   private final WButton cancelButton;
/*     */   private final WurmInputField input;
/*     */   
/*     */   TextWindow(TextWindowListener from, String title, String message, String oldText, int maxLength) {
/*  38 */     this(from, title, message, oldText, maxLength, 0, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   TextWindow(TextWindowListener from, String title, String message, String oldText, int maxLength, int x, int y) {
/*  44 */     super("Confirm window");
/*  45 */     this.callee = from;
/*  46 */     setTitle(title);
/*     */     
/*  48 */     this.resizable = false;
/*  49 */     this.closeable = false;
/*     */     
/*  51 */     int twidth = this.text.getWidth("12345678901234567890123456789012345678901234567890") + 16;
/*  52 */     WurmArrayPanel<FlexComponent> infoPanel = new WurmArrayPanel<>(0);
/*  53 */     this.input = new WurmInputField("text input", this, 6, maxLength);
/*  54 */     this.input.setSize(twidth, this.input.height);
/*  55 */     this.input.setText(oldText);
/*  56 */     infoPanel.addComponent(this.input);
/*     */ 
/*     */     
/*  59 */     WurmTextPanel msgPanel = new WurmTextPanel(false);
/*  60 */     msgPanel.addLine(message);
/*  61 */     msgPanel.newLineInset = "";
/*     */     
/*  63 */     this.okButton = new WButton("Ok", this);
/*  64 */     this.cancelButton = new WButton("Cancel", this);
/*  65 */     WurmPanel spacer = new WurmPanel(16, this.okButton.height + 16, false);
/*     */     
/*  67 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, this.okButton.width + spacer.width + this.cancelButton.width, spacer.height);
/*     */     
/*  69 */     array.addComponent(this.okButton);
/*  70 */     array.addComponent(spacer);
/*  71 */     array.addComponent(this.cancelButton);
/*     */     
/*  73 */     WurmDecorator buttonPanel = new WurmDecorator(array);
/*  74 */     buttonPanel.align = 3;
/*  75 */     buttonPanel.pack();
/*  76 */     buttonPanel.setSize(buttonPanel.width, 20);
/*     */     
/*  78 */     if (message.length() > 0)
/*  79 */       this.borderPanel.setComponent(msgPanel, 0); 
/*  80 */     this.borderPanel.setComponent(infoPanel, 4);
/*  81 */     this.borderPanel.setComponent(buttonPanel, 2);
/*     */     
/*  83 */     setComponent(this.borderPanel);
/*  84 */     setColor(0.5F, 0.5F, 0.5F);
/*     */     
/*  86 */     int gap = 32;
/*  87 */     if (message.length() > 0) {
/*  88 */       gap += 16;
/*     */     }
/*     */     
/*  91 */     setSize(twidth + 8, 3 * this.okButton.height + gap + 50);
/*     */     
/*  93 */     hud.addDynamicComponent(this);
/*     */     
/*  95 */     int newX = x;
/*  96 */     int newY = y;
/*  97 */     if (x == 0 && y == 0) {
/*     */ 
/*     */       
/* 100 */       newX = ((WurmComponent)from).x + ((WurmComponent)from).width / 2 - this.width / 2;
/* 101 */       newY = ((WurmComponent)from).y + ((WurmComponent)from).height / 2 - this.height / 2;
/*     */     } 
/* 103 */     setPosition(newX, newY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 115 */     if (button == this.okButton) {
/* 116 */       this.callee.textConfirmed(this.input.getText());
/*     */     } else {
/* 118 */       this.callee.textCancelled();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 124 */     this.callee.textCancelled();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 129 */     this.callee = null;
/* 130 */     hud.removeDynamicComponent(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasInputField() {
/* 136 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmInputField getInputField() {
/* 142 */     return this.input;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 149 */     this.callee.textConfirmed(input);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField inputField, String input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField inputField) {
/* 161 */     this.callee.textCancelled();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TextWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */