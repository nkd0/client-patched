/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.options.MultiOption;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.ComboBox;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MultiOptionControl
/*    */   extends OptionControl<MultiOption>
/*    */ {
/*    */   private final ComboBox<String> combo;
/*    */   
/*    */   public MultiOptionControl(MultiOption option, String description, String toolTip, boolean runtimeEditable) {
/* 15 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 17 */     this.combo = new ComboBox();
/* 18 */     this.combo.getItems().addAll((Object[])option.options);
/* 19 */     setToDefault();
/* 20 */     this.combo.setPrefWidth(Double.MAX_VALUE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 26 */     return (Node)this.combo;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 32 */     this.option.set(this.combo.getSelectionModel().getSelectedIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setToDefault() {
/* 38 */     this.combo.getSelectionModel().select(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 44 */     return (this.combo.getSelectionModel().getSelectedIndex() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 50 */     this.combo.setDisable(!state);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\MultiOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */