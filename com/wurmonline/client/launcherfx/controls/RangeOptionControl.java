/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.options.RangeOption;
/*    */ import javafx.beans.Observable;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.Label;
/*    */ import javafx.scene.control.Slider;
/*    */ import javafx.scene.layout.HBox;
/*    */ 
/*    */ 
/*    */ public class RangeOptionControl
/*    */   extends OptionControl<RangeOption>
/*    */ {
/*    */   private final HBox box;
/*    */   private final Slider slider;
/*    */   
/*    */   public RangeOptionControl(RangeOption option, String description, String toolTip, boolean runtimeEditable) {
/* 18 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 20 */     int tickSize = Math.max((option.high - option.low) / 10, 1);
/*    */     
/* 22 */     this.slider = new Slider();
/* 23 */     this.slider.setMin(option.low);
/* 24 */     this.slider.setMax(option.high);
/* 25 */     this.slider.setMajorTickUnit(tickSize);
/* 26 */     this.slider.setMinorTickCount(tickSize);
/* 27 */     this.slider.setSnapToTicks(true);
/* 28 */     this.slider.setShowTickLabels(true);
/* 29 */     this.slider.setPrefWidth(240.0D);
/*    */     
/* 31 */     Label label = new Label();
/* 32 */     label.setPrefWidth(30.0D);
/* 33 */     this.slider.valueProperty().addListener(property -> label.setText("" + (int)this.slider.getValue()));
/*    */     
/* 35 */     this.box = new HBox();
/* 36 */     this.box.setPrefWidth(Double.MAX_VALUE);
/* 37 */     this.box.getChildren().addAll((Object[])new Node[] { (Node)label, (Node)this.slider });
/*    */     
/* 39 */     setToDefault();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 45 */     return (Node)this.box;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 51 */     this.option.set((int)this.slider.getValue());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setToDefault() {
/* 57 */     this.slider.setValue(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 63 */     return (this.slider.getValue() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 69 */     this.slider.setDisable(!state);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\RangeOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */