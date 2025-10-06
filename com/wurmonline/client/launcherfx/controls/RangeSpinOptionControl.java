/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.options.RangeOption;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.Spinner;
/*    */ import javafx.scene.control.SpinnerValueFactory;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RangeSpinOptionControl
/*    */   extends OptionControl<RangeOption>
/*    */ {
/*    */   private final Spinner<Integer> spinner;
/*    */   private final SpinnerValueFactory.IntegerSpinnerValueFactory valueFactory;
/*    */   
/*    */   public RangeSpinOptionControl(RangeOption option, String description, String toolTip, boolean runtimeEditable) {
/* 18 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 20 */     this.valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(option.low, option.high);
/* 21 */     this.spinner = new Spinner();
/* 22 */     this.spinner.setPrefWidth(Double.MAX_VALUE);
/* 23 */     this.spinner.setValueFactory((SpinnerValueFactory)this.valueFactory);
/*    */     
/* 25 */     setToDefault();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 31 */     return (Node)this.spinner;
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
/*    */   public void setToDefault() {
/* 43 */     this.valueFactory.setValue(Integer.valueOf(this.option.value()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 49 */     return (((Integer)this.spinner.getValue()).intValue() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 55 */     this.spinner.setDisable(!state);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\RangeSpinOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */