/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorOption
/*    */   extends Option
/*    */ {
/* 12 */   private float[] value = new float[4];
/*    */   
/*    */   private final float[] defaultValue;
/*    */   
/*    */   ColorOption(String aKey, Set<Option> aSet, float[] defaultValue) {
/* 17 */     super(aKey, aSet);
/* 18 */     this.defaultValue = defaultValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String valueString() {
/* 24 */     return this.value[0] + "," + this.value[1] + "," + this.value[2] + "," + this.value[3];
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/*    */     try {
/* 33 */       String[] colors = newValue.split(",");
/* 34 */       this.value[0] = Float.parseFloat(colors[0]);
/* 35 */       this.value[1] = Float.parseFloat(colors[1]);
/* 36 */       this.value[2] = Float.parseFloat(colors[2]);
/* 37 */       this.value[3] = (colors.length > 3) ? Float.parseFloat(colors[3]) : 1.0F;
/*    */     }
/* 39 */     catch (Exception ex) {
/*    */       
/* 41 */       set(this.defaultValue);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(float[] newValue) {
/* 47 */     this.value[0] = newValue[0];
/* 48 */     this.value[1] = newValue[1];
/* 49 */     this.value[2] = newValue[2];
/* 50 */     this.value[3] = (newValue.length > 3) ? newValue[3] : 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float[] value() {
/* 55 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public float[] defaultColor() {
/* 60 */     return this.defaultValue;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\ColorOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */