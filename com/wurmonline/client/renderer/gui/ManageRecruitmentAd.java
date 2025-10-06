/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ 
/*     */ public class ManageRecruitmentAd
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener
/*     */ {
/*     */   private WurmInputField inputField;
/*     */   private WurmTextPanel textPanel;
/*     */   private final WurmBorderPanel mainPanel;
/*     */   private final WurmDecorator okCancel;
/*     */   private final WurmDecorator textAndInputDecorator;
/*     */   public static boolean isOpen = false;
/*     */   
/*     */   public ManageRecruitmentAd(String inputString) {
/*  19 */     super("ManageRecruitmentAd");
/*  20 */     setTitle("Manage recruitment ad");
/*  21 */     this.resizable = true;
/*     */     
/*  23 */     this.mainPanel = new WurmBorderPanel("ManageRecruitmentAd");
/*     */     
/*  25 */     this.textAndInputDecorator = initializeTextAndInputDecorator(inputString);
/*  26 */     this.textAndInputDecorator.align = 1;
/*  27 */     this.textAndInputDecorator.pack();
/*  28 */     this.mainPanel.setComponent(this.textAndInputDecorator, 4);
/*     */     
/*  30 */     this.okCancel = initializeOkeyButtons();
/*  31 */     this.okCancel.align = 2;
/*  32 */     this.okCancel.pack();
/*  33 */     this.mainPanel.setComponent(this.okCancel, 2);
/*  34 */     setSize(400, 250);
/*  35 */     setPosition(hud.getWidth() / 2 - this.width / 2, hud.getHeight() / 2 - this.height / 2);
/*  36 */     setComponent(this.mainPanel);
/*     */     
/*  38 */     isOpen = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  44 */     super.renderComponent(queue, alpha);
/*     */     
/*  46 */     this.inputField.width = this.width - 10;
/*  47 */     this.textPanel.width = this.width - 10;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/*  53 */     closeWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/*  59 */     this.inputField.setText(input);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void closeWindow() {
/*  76 */     hud.removeDynamicComponent(this);
/*  77 */     isOpen = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeOkeyButtons() {
/*  82 */     WButton cancelButton = new WButton("Cancel", this);
/*  83 */     cancelButton.setSize(TextFont.getText().getWidth("Cancel") + Options.fontSizeDefault.value(), 10);
/*  84 */     cancelButton.sizeFlags = 3;
/*     */     
/*  86 */     WButton okButton = new WButton("Ok", this);
/*  87 */     okButton.setSize(TextFont.getText().getWidth("Ok") + Options.fontSizeDefault.value(), 10);
/*  88 */     okButton.sizeFlags = 3;
/*     */     
/*  90 */     WurmPanel startSpacer = new WurmPanel(20, 0, false);
/*  91 */     WurmPanel spacer = new WurmPanel(16, cancelButton.height + 8, false);
/*  92 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, okButton.width + spacer.width + cancelButton.width, spacer.height);
/*     */ 
/*     */     
/*  95 */     array.addComponent(startSpacer);
/*  96 */     array.addComponent(okButton);
/*  97 */     array.addComponent(spacer);
/*  98 */     array.addComponent(cancelButton);
/*  99 */     array.addComponent(spacer);
/*     */     
/* 101 */     return new WurmDecorator(array);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeTextAndInputDecorator(String description) {
/* 106 */     this.inputField = new WurmInputField("description", this, 6, 200);
/* 107 */     this.inputField.sizeFlags = 3;
/* 108 */     this.inputField.setBackgroundColor(255.0F, 255.0F, 255.0F);
/* 109 */     this.inputField.setPenColor(0.0F, 0.0F, 0.0F);
/* 110 */     this.inputField.setText(description);
/* 111 */     this.textPanel = new WurmTextPanel(true);
/* 112 */     this.textPanel.addLine("The recruitment post will be removed after 60 days.");
/* 113 */     this.textPanel.setSize(200, 200);
/*     */     
/* 115 */     this.textPanel.sizeFlags = 3;
/*     */     
/* 117 */     WurmPanel startSpacer = new WurmPanel(40, 20, false);
/* 118 */     WurmPanel spacer = new WurmPanel(16, 16, false);
/* 119 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(0, this.inputField.width + spacer.width + this.textPanel.width, spacer.height);
/*     */ 
/*     */     
/* 122 */     array.addComponent(startSpacer);
/* 123 */     array.addComponent(this.inputField);
/* 124 */     array.addComponent(spacer);
/* 125 */     array.addComponent(this.textPanel);
/*     */     
/* 127 */     return new WurmDecorator(array);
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
/*     */   public void buttonClicked(WButton button) {
/* 140 */     if (button.label.equals("Cancel")) {
/*     */       
/* 142 */       closeWindow();
/*     */     }
/* 144 */     else if (button.label.equals("Ok")) {
/*     */       
/* 146 */       String input = this.inputField.getText();
/* 147 */       if (input.length() > 200) {
/*     */         return;
/*     */       }
/*     */       
/* 151 */       if (input.length() == 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 157 */       hud.getWorld().getServerConnection().sendRecruitmentAdMessage(input);
/* 158 */       closeWindow();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ManageRecruitmentAd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */