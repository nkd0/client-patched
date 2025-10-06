/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ public class RangeOption
/*    */   extends Option
/*    */ {
/*    */   private int value;
/*    */   public final int defaultValue;
/*    */   public final int high;
/*    */   public final int low;
/*    */   
/*    */   RangeOption(String aKey, Set<Option> aSet, int aDefaultValue, int aLow, int aHigh) {
/* 15 */     super(aKey, aSet);
/* 16 */     this.defaultValue = aDefaultValue;
/* 17 */     this.low = aLow;
/* 18 */     this.high = aHigh;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/* 24 */     int parsedValue = this.defaultValue;
/* 25 */     if (newValue != null) {
/*    */       
/*    */       try {
/*    */         
/* 29 */         parsedValue = Integer.parseInt(newValue);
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
/*    */   public void set(int newValue) {
/* 41 */     this.value = Math.max(this.low, Math.min(this.high, newValue));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String valueString() {
/* 47 */     return Integer.toString(value());
/*    */   }
/*    */ 
/*    */   
/*    */   public int value() {
/* 52 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\RangeOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */