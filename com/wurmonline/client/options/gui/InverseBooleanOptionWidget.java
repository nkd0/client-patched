/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.BooleanOption;
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import javax.swing.JCheckBox;
/*    */ import javax.swing.JComponent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class InverseBooleanOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JCheckBox checkBox;
/*    */   private final BooleanOption option;
/*    */   
/*    */   public InverseBooleanOptionWidget(BooleanOption aOption, String aDescription) {
/* 23 */     this(aOption, aDescription, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public InverseBooleanOptionWidget(BooleanOption aOption, String aDescription, String aToolTip) {
/* 28 */     super(aDescription, aToolTip);
/* 29 */     this.option = aOption;
/*    */     
/* 31 */     this.checkBox = new JCheckBox();
/* 32 */     forgetChanges();
/*    */   }
/*    */ 
/*    */   
/*    */   public InverseBooleanOptionWidget(BooleanOption aOption, String aDescription, String aToolTip, String aLongDescription) {
/* 37 */     super(aDescription, aToolTip, aLongDescription);
/* 38 */     this.option = aOption;
/*    */     
/* 40 */     this.checkBox = new JCheckBox();
/* 41 */     forgetChanges();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 47 */     return this.checkBox;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 53 */     Options.setOptionValue((Option)this.option, Boolean.toString(!this.checkBox.isSelected()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 59 */     this.option.set(!this.checkBox.isSelected());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 65 */     this.checkBox.setSelected(!this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 71 */     return (this.checkBox.isSelected() != (!this.option.value()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 77 */     this.checkBox.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\InverseBooleanOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */