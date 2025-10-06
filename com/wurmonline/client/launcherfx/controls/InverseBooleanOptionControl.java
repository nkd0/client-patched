/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.options.BooleanOption;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.CheckBox;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InverseBooleanOptionControl
/*    */   extends OptionControl<BooleanOption>
/*    */ {
/*    */   private final CheckBox checkbox;
/*    */   
/*    */   public InverseBooleanOptionControl(BooleanOption option, String description, String toolTip, boolean runtimeEditable) {
/* 15 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 17 */     this.checkbox = new CheckBox();
/* 18 */     setToDefault();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 24 */     return (Node)this.checkbox;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 30 */     this.option.set(!this.checkbox.isSelected());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setToDefault() {
/* 36 */     this.checkbox.setSelected(!this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 42 */     return (this.checkbox.isSelected() == this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 48 */     this.checkbox.setDisable(!state);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\InverseBooleanOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */