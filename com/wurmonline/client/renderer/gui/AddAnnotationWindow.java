/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ public class AddAnnotationWindow
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener
/*     */ {
/*     */   public static final byte ANNOTATION_TYPE_PRIVATE = 0;
/*     */   public static final byte ANNOTATION_TYPE_VILLAGE = 1;
/*     */   public static final byte ANNOTATION_TYPE_ALLIANCE = 2;
/*     */   private WurmInputField inputField;
/*     */   private WurmTextPanel textPanel;
/*     */   private WurmTextPanel textwarningPanel;
/*     */   private final WurmBorderPanel mainPanel;
/*  20 */   private final RadioButtonGroup iconGroup = new RadioButtonGroup();
/*     */   
/*     */   private WurmDecorator okCancel;
/*     */   
/*     */   private WurmDecorator textAndInputDecorator;
/*     */   
/*  26 */   private String serverName = "";
/*     */   
/*     */   private int annotationX;
/*     */   
/*     */   private int annotationY;
/*     */   
/*     */   private byte annotationType;
/*     */   private String annotationName;
/*     */   private Byte iconId;
/*  35 */   private final Logger logger = Logger.getLogger(AddAnnotationWindow.class.getName());
/*     */ 
/*     */   
/*     */   public AddAnnotationWindow() {
/*  39 */     super("AddAnnotationWindow");
/*  40 */     setTitle("Add Annotation");
/*  41 */     this.resizable = false;
/*     */     
/*  43 */     this.mainPanel = new WurmBorderPanel("AddAnnotationWindow");
/*     */     
/*  45 */     int textScale = Options.fontSizeDefault.value() - 10;
/*  46 */     setSize(400, 300 + textScale * 8);
/*  47 */     setComponent(this.mainPanel);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load() {
/*  52 */     this.textAndInputDecorator = initializeTextAndInputDecorator();
/*  53 */     this.textAndInputDecorator.align = 1;
/*  54 */     this.textAndInputDecorator.pack();
/*  55 */     this.mainPanel.setComponent(this.textAndInputDecorator, 4);
/*     */     
/*  57 */     this.okCancel = initializeOkeyButtons();
/*  58 */     this.okCancel.align = 2;
/*  59 */     this.okCancel.pack();
/*  60 */     this.mainPanel.setComponent(this.okCancel, 2);
/*  61 */     setPosition(hud.getWidth() / 2 - this.width / 2, hud.getHeight() / 2 - this.height / 2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  67 */     super.renderComponent(queue, alpha);
/*     */     
/*  69 */     this.inputField.width = this.width - 10;
/*  70 */     this.textPanel.width = this.width - 10;
/*     */     
/*  72 */     this.iconGroup.getCheckedRadioButton();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/*  78 */     closeWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/*  84 */     this.inputField.setText(input);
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
/* 101 */     hud.removeDynamicComponent(this);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeOkeyButtons() {
/* 106 */     WButton cancelButton = new WButton("Cancel", this);
/* 107 */     cancelButton.setSize(TextFont.getText().getWidth("Cancel") + Options.fontSizeDefault.value(), 10);
/* 108 */     cancelButton.sizeFlags = 3;
/*     */     
/* 110 */     WButton okButton = new WButton("Ok", this);
/* 111 */     okButton.setSize(TextFont.getText().getWidth("Ok") + Options.fontSizeDefault.value(), 10);
/* 112 */     okButton.sizeFlags = 3;
/*     */     
/* 114 */     WurmPanel startSpacer = new WurmPanel(20, 0, false);
/* 115 */     WurmPanel spacer = new WurmPanel(16, cancelButton.height + 8, false);
/* 116 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, okButton.width + spacer.width + cancelButton.width, spacer.height);
/*     */ 
/*     */     
/* 119 */     array.addComponent(startSpacer);
/* 120 */     array.addComponent(okButton);
/* 121 */     array.addComponent(spacer);
/* 122 */     array.addComponent(cancelButton);
/* 123 */     array.addComponent(spacer);
/*     */     
/* 125 */     return new WurmDecorator(array);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmDecorator initializeTextAndInputDecorator() {
/* 130 */     this.inputField = new WurmInputField("description", this, 1, 255);
/* 131 */     this.inputField.sizeFlags = 3;
/* 132 */     this.inputField.setSize(200, 20);
/* 133 */     this.textPanel = new WurmTextPanel(true);
/* 134 */     this.textPanel.addLine("Add name of the annotation");
/* 135 */     this.textPanel.setSize(200, 35);
/* 136 */     this.textwarningPanel = new WurmTextPanel(true);
/* 137 */     this.textwarningPanel.addLine("");
/* 138 */     this.textwarningPanel.setSize(200, 35);
/*     */     
/* 140 */     this.textPanel.sizeFlags = 3;
/*     */     
/* 142 */     WurmPanel startSpacer = new WurmPanel(40, 5, false);
/* 143 */     WurmPanel spacer = new WurmPanel(16, this.inputField.height + 8, false);
/* 144 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(0, 400, spacer.height);
/*     */ 
/*     */     
/* 147 */     array.addComponent(startSpacer);
/* 148 */     array.addComponent(this.textPanel);
/* 149 */     array.addComponent(this.inputField);
/* 150 */     array.addComponent(this.textwarningPanel);
/*     */     
/* 152 */     WurmPanel radioButtonSpacer = new WurmPanel(10, 10, false);
/* 153 */     WurmArrayPanel<FlexComponent> array2 = new WurmArrayPanel<>(1, 400, 300);
/*     */     
/* 155 */     int count = 0;
/* 156 */     for (int j = 0; j < 5; j++) {
/*     */       
/* 158 */       WurmArrayPanel<FlexComponent> array1 = new WurmArrayPanel<>(0, 60, 300);
/*     */       
/* 160 */       for (int i = 0; i < 6; i++) {
/*     */         
/* 162 */         WurmArrayPanel<FlexComponent> radioArray = new WurmArrayPanel<>(1, 30, spacer.height);
/*     */ 
/*     */         
/* 165 */         WurmImage image = new WurmImage("AnnotationIcon" + (count + 1), "");
/* 166 */         image.width = 12;
/* 167 */         image.height = 12;
/* 168 */         radioArray.addComponent(image);
/* 169 */         array1.addComponent(radioArray);
/*     */ 
/*     */         
/* 172 */         WurmRadioButton icon = new WurmRadioButton("" + (count + 1), this.iconGroup);
/* 173 */         icon.id = String.valueOf(count + 1);
/* 174 */         this.iconGroup.add(icon);
/* 175 */         radioArray.addComponent(icon);
/* 176 */         radioArray.addComponent(radioButtonSpacer);
/*     */ 
/*     */         
/* 179 */         if (count == 0)
/*     */         {
/* 181 */           this.iconGroup.click(icon);
/*     */         }
/*     */         
/* 184 */         count++;
/*     */       } 
/*     */       
/* 187 */       array2.addComponent(array1);
/* 188 */       array2.addComponent(radioButtonSpacer);
/*     */     } 
/*     */     
/* 191 */     array.addComponent(array2);
/*     */     
/* 193 */     return new WurmDecorator(array);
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
/*     */   protected void SetAnnotationProperies(String serverName1, int annotationX1, int annotationY1, byte annotationType1) {
/* 205 */     this.serverName = serverName1;
/* 206 */     this.annotationX = annotationX1;
/* 207 */     this.annotationY = annotationY1;
/* 208 */     this.annotationType = annotationType1;
/* 209 */     this.inputField.setText("");
/* 210 */     this.textwarningPanel.removeAllLines();
/* 211 */     this.textwarningPanel.addLine("");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 217 */     if (button.label.equals("Cancel")) {
/*     */       
/* 219 */       closeWindow();
/*     */     }
/* 221 */     else if (button.label.equals("Ok")) {
/*     */       
/* 223 */       String input = this.inputField.getText();
/*     */       
/* 225 */       if (input.length() == 0) {
/*     */         
/* 227 */         this.textwarningPanel.removeAllLines();
/* 228 */         this.textwarningPanel.addLine("The annotation must have a name", 1.0F, 0.0F, 0.0F);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 233 */       if (this.serverName.length() == 0) {
/*     */         
/* 235 */         this.logger.log(Level.WARNING, "Server name is 0");
/*     */         
/*     */         return;
/*     */       } 
/* 239 */       this.annotationName = input;
/*     */       
/*     */       try {
/* 242 */         String result = (this.iconGroup.getCheckedRadioButton()).id;
/* 243 */         this.iconId = Byte.valueOf(result);
/*     */       }
/* 245 */       catch (Exception e) {
/*     */         
/* 247 */         this.logger.log(Level.WARNING, "Can't parse radio group");
/*     */         
/*     */         return;
/*     */       } 
/* 251 */       hud.getWorld().getServerConnection()
/* 252 */         .sendAddAnnotation(this.annotationType, this.annotationName, this.serverName, this.annotationX, this.annotationY, this.iconId.byteValue());
/*     */       
/* 254 */       closeWindow();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasInputField() {
/* 261 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmInputField getInputField() {
/* 267 */     return this.inputField;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AddAnnotationWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */