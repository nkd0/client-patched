/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.BooleanOption;
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import java.awt.BorderLayout;
/*    */ import javax.swing.JCheckBox;
/*    */ import javax.swing.JComponent;
/*    */ import javax.swing.JPanel;
/*    */ 
/*    */ 
/*    */ public final class BooleanOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JCheckBox checkBox;
/*    */   private final JPanel checkBoxPanel;
/*    */   private final BooleanOption option;
/*    */   
/*    */   public BooleanOptionWidget(BooleanOption aOption, String aDescription) {
/* 20 */     this(aOption, aDescription, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public BooleanOptionWidget(BooleanOption aOption, String aDescription, String aToolTip) {
/* 25 */     super(aDescription, aToolTip);
/* 26 */     this.option = aOption;
/* 27 */     this.checkBox = new JCheckBox();
/* 28 */     this.checkBoxPanel = new JPanel(new BorderLayout());
/* 29 */     this.checkBoxPanel.add(this.checkBox, "Before");
/* 30 */     forgetChanges();
/*    */   }
/*    */ 
/*    */   
/*    */   public BooleanOptionWidget(BooleanOption aOption, String aDescription, String aToolTip, String aLongDescription) {
/* 35 */     super(aDescription, aToolTip, aLongDescription);
/* 36 */     this.option = aOption;
/*    */     
/* 38 */     this.checkBox = new JCheckBox();
/* 39 */     this.checkBoxPanel = new JPanel(new BorderLayout());
/* 40 */     this.checkBoxPanel.add(this.checkBox, "Before");
/* 41 */     forgetChanges();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 47 */     return this.checkBoxPanel;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 53 */     Options.setOptionValue((Option)this.option, Boolean.toString(this.checkBox.isSelected()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 59 */     this.option.set(this.checkBox.isSelected());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 65 */     this.checkBox.setSelected(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 71 */     return (this.checkBox.isSelected() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 77 */     this.checkBox.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\BooleanOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */