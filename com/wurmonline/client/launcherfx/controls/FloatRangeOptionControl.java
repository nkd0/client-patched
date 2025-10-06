/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.options.FloatRangeOption;
/*    */ import javafx.beans.Observable;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.Label;
/*    */ import javafx.scene.control.Slider;
/*    */ import javafx.scene.layout.HBox;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FloatRangeOptionControl
/*    */   extends OptionControl<FloatRangeOption>
/*    */ {
/*    */   private final HBox box;
/*    */   private final Slider slider;
/*    */   
/*    */   public FloatRangeOptionControl(FloatRangeOption option, String description, String toolTip, boolean runtimeEditable) {
/* 19 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 21 */     float tickSize = Math.max((option.high - option.low) / 10.0F, 1.0F);
/*    */     
/* 23 */     this.slider = new Slider();
/* 24 */     this.slider.setMin(option.low);
/* 25 */     this.slider.setMax(option.high);
/* 26 */     this.slider.setMajorTickUnit(tickSize);
/* 27 */     this.slider.setMinorTickCount((int)tickSize);
/* 28 */     this.slider.setSnapToTicks(false);
/* 29 */     this.slider.setShowTickLabels(true);
/* 30 */     this.slider.setPrefWidth(240.0D);
/*    */     
/* 32 */     Label label = new Label();
/* 33 */     label.setPrefWidth(50.0D);
/* 34 */     this.slider.valueProperty().addListener(property -> label.setText(String.format("%.2f", new Object[] { Double.valueOf(this.slider.getValue()) })));
/*    */     
/* 36 */     this.box = new HBox();
/* 37 */     this.box.setPrefWidth(Double.MAX_VALUE);
/* 38 */     this.box.getChildren().addAll((Object[])new Node[] { (Node)label, (Node)this.slider });
/*    */     
/* 40 */     setToDefault();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 46 */     return (Node)this.box;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 52 */     this.option.set((float)this.slider.getValue());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setToDefault() {
/* 58 */     this.slider.setValue(this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 64 */     return (this.slider.getValue() != this.option.value());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 70 */     this.slider.setDisable(!state);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\FloatRangeOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */