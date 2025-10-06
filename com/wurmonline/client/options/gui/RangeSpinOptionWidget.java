/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.options.RangeOption;
/*    */ import javax.swing.JComponent;
/*    */ import javax.swing.JSpinner;
/*    */ import javax.swing.SpinnerModel;
/*    */ import javax.swing.SpinnerNumberModel;
/*    */ 
/*    */ 
/*    */ public class RangeSpinOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JSpinner spinner;
/*    */   private final RangeOption option;
/*    */   
/*    */   public RangeSpinOptionWidget(RangeOption aOption, String aDescription, int min, int max, String aToolTip) {
/* 19 */     super(aDescription, aToolTip);
/* 20 */     this.option = aOption;
/*    */ 
/*    */     
/* 23 */     SpinnerModel model = new SpinnerNumberModel(this.option.value(), min, max, 1);
/*    */     
/* 25 */     this.spinner = new JSpinner(model);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 31 */     Options.setOptionValue((Option)this.option, ((Integer)this.spinner.getValue()).toString());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 37 */     this.option.set(((Integer)this.spinner.getValue()).intValue());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 43 */     this.spinner.setValue(Integer.valueOf(this.option.value()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 49 */     return (((Integer)this.spinner.getValue()).intValue() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 55 */     this.spinner.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 61 */     return this.spinner;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\RangeSpinOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */