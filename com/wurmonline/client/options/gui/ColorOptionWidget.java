/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.ColorOption;
/*    */ import com.wurmonline.client.options.Option;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.options.gui.colorselector.ColorSelector;
/*    */ import java.awt.Color;
/*    */ import java.util.Arrays;
/*    */ import javax.swing.JComponent;
/*    */ 
/*    */ 
/*    */ public class ColorOptionWidget
/*    */   extends OptionWidget
/*    */ {
/*    */   private final ColorSelector colorSelector;
/*    */   private final ColorOption colorOption;
/*    */   
/*    */   ColorOptionWidget(ColorOption aColorOption, String aDescription, String aToolTip) {
/* 19 */     super(aDescription, aToolTip);
/* 20 */     this.colorOption = aColorOption;
/*    */     
/* 22 */     Color value = new Color(aColorOption.value()[0], aColorOption.value()[1], aColorOption.value()[2]);
/*    */     
/* 24 */     Color defaultColor = new Color(aColorOption.defaultColor()[0], aColorOption.defaultColor()[1], aColorOption.defaultColor()[2]);
/* 25 */     this.colorSelector = new ColorSelector(aDescription, value, defaultColor);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {
/* 32 */     Options.setOptionValue((Option)this.colorOption, 
/* 33 */         colorString(this.colorSelector.getColor()));
/*    */   }
/*    */ 
/*    */   
/*    */   private String colorString(Color color) {
/* 38 */     float[] colorf = colorToFloat(color);
/* 39 */     return colorf[0] + "," + colorf[1] + "," + colorf[2];
/*    */   }
/*    */ 
/*    */   
/*    */   private float[] colorToFloat(Color color) {
/* 44 */     float[] colorFloat = new float[3];
/* 45 */     color.getRGBColorComponents(colorFloat);
/* 46 */     return colorFloat;
/*    */   }
/*    */ 
/*    */   
/*    */   private Color floatToColor(float[] colorf) {
/* 51 */     return new Color(colorf[0], colorf[1], colorf[2]);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {
/* 57 */     this.colorOption.set(colorToFloat(this.colorSelector.getColor()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {
/* 63 */     this.colorSelector.setColor(floatToColor(this.colorOption.value()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 69 */     return !Arrays.equals(this.colorOption.value(), colorToFloat(this.colorSelector.getColor()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void disableIfReadonly() {
/* 75 */     this.colorSelector.setEnabled(false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 81 */     return (JComponent)this.colorSelector;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\ColorOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */