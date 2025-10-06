/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ public class FloatRangeOption
/*    */   extends Option
/*    */ {
/*    */   private float value;
/*    */   public final float defaultValue;
/*    */   public final float high;
/*    */   public final float low;
/*    */   
/*    */   FloatRangeOption(String aKey, Set<Option> aSet, float aDefaultValue, float aLow, float aHigh) {
/* 15 */     super(aKey, aSet);
/* 16 */     this.defaultValue = aDefaultValue;
/* 17 */     this.low = aLow;
/* 18 */     this.high = aHigh;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/* 24 */     float parsedValue = this.defaultValue;
/* 25 */     if (newValue != null) {
/*    */       
/*    */       try {
/*    */         
/* 29 */         parsedValue = Float.parseFloat(newValue);
/*    */       }
/* 31 */       catch (NumberFormatException e) {
/*    */         
/* 33 */         System.out.println("Invalid value for " + this.key + ": " + newValue);
/*    */       } 
/*    */     }
/* 36 */     set(parsedValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(float newValue) {
/* 41 */     this.value = Math.max(this.low, Math.min(this.high, newValue));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String valueString() {
/* 47 */     return Float.toString(value());
/*    */   }
/*    */ 
/*    */   
/*    */   public float value() {
/* 52 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\FloatRangeOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */