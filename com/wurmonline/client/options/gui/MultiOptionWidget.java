/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.MultiOption;
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import javax.swing.JComboBox;
/*    */ import javax.swing.JComponent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MultiOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JComboBox<String> comboBox;
/*    */   private final MultiOption option;
/*    */   
/*    */   public MultiOptionWidget(MultiOption aOption, String aDescription) {
/* 33 */     this(aOption, aDescription, null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MultiOptionWidget(MultiOption aOption, String aDescription, String aToolTip) {
/* 48 */     super(aDescription, aToolTip);
/* 49 */     this.option = aOption;
/*    */     
/* 51 */     this.comboBox = new JComboBox<>(this.option.options);
/* 52 */     this.comboBox.setEditable(false);
/* 53 */     forgetChanges();
/*    */   }
/*    */ 
/*    */   
/*    */   public MultiOptionWidget(MultiOption aOption, String aDescription, String aToolTip, String aLongDescription) {
/* 58 */     super(aDescription, aToolTip, aLongDescription);
/* 59 */     this.option = aOption;
/*    */     
/* 61 */     this.comboBox = new JComboBox<>(this.option.options);
/* 62 */     this.comboBox.setEditable(false);
/* 63 */     forgetChanges();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final JComponent getComponent() {
/* 69 */     return this.comboBox;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 75 */     Options.setOptionValue((Option)this.option, Integer.toString(this.comboBox.getSelectedIndex()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void saveChanges() {
/* 81 */     this.option.set(this.comboBox.getSelectedIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void forgetChanges() {
/* 87 */     this.comboBox.setSelectedIndex(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean hasChanges() {
/* 93 */     return (this.comboBox.getSelectedIndex() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 99 */     this.comboBox.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\MultiOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */