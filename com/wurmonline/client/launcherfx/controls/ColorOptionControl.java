/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*    */ import com.wurmonline.client.options.ColorOption;
/*    */ import javafx.event.ActionEvent;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.ColorPicker;
/*    */ import javafx.scene.paint.Color;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorOptionControl
/*    */   extends OptionControl<ColorOption>
/*    */ {
/*    */   private final ColorPicker picker;
/*    */   private boolean changed = false;
/*    */   
/*    */   public ColorOptionControl(ColorOption option, String description, String toolTip, boolean runtimeEditable) {
/* 20 */     super(option, description, toolTip, runtimeEditable);
/*    */     
/* 22 */     this.picker = new ColorPicker();
/* 23 */     this.picker.setPrefWidth(Double.MAX_VALUE);
/* 24 */     this.picker.setOnAction(this::onColorPickerAction);
/*    */     
/* 26 */     setToDefault();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Node getControl() {
/* 32 */     return (Node)this.picker;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 38 */     Color pickerColor = (Color)this.picker.getValue();
/* 39 */     float[] newColor = { (float)pickerColor.getRed(), (float)pickerColor.getGreen(), (float)pickerColor.getBlue(), (float)pickerColor.getOpacity() };
/*    */     
/* 41 */     this.option.set(newColor);
/* 42 */     this.changed = false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setToDefault() {
/* 48 */     float[] color = this.option.value();
/*    */     
/* 50 */     this.picker.setValue(Color.color(color[0], color[1], color[2], color[3]));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isChanged() {
/* 56 */     return this.changed;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean state) {
/* 62 */     this.picker.setDisable(!state);
/*    */   }
/*    */   
/*    */   private void onColorPickerAction(ActionEvent evt) {
/* 66 */     this.changed = true;
/*    */ 
/*    */     
/* 69 */     WurmSettingsFX.getInstance(false).toFront();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\ColorOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */