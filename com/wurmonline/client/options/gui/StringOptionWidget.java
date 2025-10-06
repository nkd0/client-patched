/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.options.StringOption;
/*    */ import javax.swing.JComponent;
/*    */ import javax.swing.JTextField;
/*    */ 
/*    */ public final class StringOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JTextField textField;
/*    */   private final StringOption option;
/*    */   
/*    */   public StringOptionWidget(StringOption aOption, String aDescription) {
/* 16 */     this(aOption, aDescription, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public StringOptionWidget(StringOption aOption, String aDescription, String aToolTip) {
/* 21 */     super(aDescription, aToolTip);
/* 22 */     this.option = aOption;
/*    */     
/* 24 */     this.textField = new JTextField();
/* 25 */     forgetChanges();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 31 */     return this.textField;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 37 */     Options.setOptionValue((Option)this.option, this.textField.getText());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 43 */     this.option.set(this.textField.getText());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 49 */     this.textField.setText(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 55 */     return !this.textField.getText().equals(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 61 */     this.textField.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\StringOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */