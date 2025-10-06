/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ public final class LongOption
/*    */   extends Option
/*    */ {
/*    */   private final long defaultValue;
/*    */   private long value;
/*    */   
/*    */   LongOption(String aKey, Set<Option> aSet, long aDefaultValue) {
/* 12 */     super(aKey, aSet);
/* 13 */     this.defaultValue = aDefaultValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/* 19 */     long parsedValue = this.defaultValue;
/* 20 */     if (newValue != null) {
/*    */       
/*    */       try {
/*    */         
/* 24 */         parsedValue = Long.parseLong(newValue);
/*    */       }
/* 26 */       catch (NumberFormatException e) {
/*    */         
/* 28 */         System.out.println("Invalid value for " + this.key + ": " + newValue);
/*    */       } 
/*    */     }
/* 31 */     set(parsedValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(long newValue) {
/* 36 */     this.value = newValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String valueString() {
/* 42 */     return Long.toString(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public long value() {
/* 47 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\LongOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */