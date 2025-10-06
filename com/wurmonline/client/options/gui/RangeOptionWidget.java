/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.options.RangeOption;
/*    */ import javax.swing.JComponent;
/*    */ import javax.swing.JSlider;
/*    */ 
/*    */ public final class RangeOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JSlider slider;
/*    */   private final RangeOption option;
/*    */   
/*    */   public RangeOptionWidget(RangeOption aOption, String aDescription, int majorTick, int minorTick) {
/* 16 */     this(aOption, aDescription, (String)null, majorTick, minorTick);
/*    */   }
/*    */ 
/*    */   
/*    */   public RangeOptionWidget(RangeOption aOption, String aDescription, int majorTick, int minorTick, String aLongDescription) {
/* 21 */     this(aOption, aDescription, null, majorTick, minorTick, aLongDescription);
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
/*    */   public RangeOptionWidget(RangeOption aOption, String aDescription, String aToolTip, int majorTick, int minorTick) {
/* 34 */     super(aDescription, aToolTip);
/* 35 */     this.option = aOption;
/*    */     
/* 37 */     this.slider = new JSlider(this.option.low, this.option.high);
/* 38 */     this.slider.setPaintLabels(true);
/* 39 */     this.slider.setMajorTickSpacing(majorTick);
/* 40 */     this.slider.setMinorTickSpacing(minorTick);
/* 41 */     this.slider.setPaintTicks(true);
/* 42 */     this.slider.setSnapToTicks(true);
/* 43 */     forgetChanges();
/*    */   }
/*    */ 
/*    */   
/*    */   public RangeOptionWidget(RangeOption aOption, String aDescription, String aToolTip, int majorTick, int minorTick, String aLongDescription) {
/* 48 */     super(aDescription, aToolTip, aLongDescription);
/* 49 */     this.option = aOption;
/*    */     
/* 51 */     this.slider = new JSlider(this.option.low, this.option.high);
/* 52 */     this.slider.setPaintLabels(true);
/* 53 */     this.slider.setMajorTickSpacing(majorTick);
/* 54 */     this.slider.setMinorTickSpacing(minorTick);
/* 55 */     this.slider.setPaintTicks(true);
/* 56 */     this.slider.setSnapToTicks(true);
/* 57 */     forgetChanges();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 63 */     return this.slider;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 69 */     Options.setOptionValue((Option)this.option, Integer.toString(this.slider.getValue()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 75 */     this.option.set(this.slider.getValue());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 81 */     this.slider.setValue(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 87 */     return (this.slider.getValue() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 93 */     this.slider.setEnabled(this.option.isDynamic());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\RangeOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */