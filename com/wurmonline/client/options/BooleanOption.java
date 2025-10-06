/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ public final class BooleanOption
/*    */   extends Option
/*    */ {
/*    */   private boolean value;
/*    */   private final boolean defaultValue;
/*    */   
/*    */   BooleanOption(String aKey, Set<Option> aSet, boolean aDefaultValue) {
/* 12 */     super(aKey, aSet);
/* 13 */     this.defaultValue = aDefaultValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/* 19 */     boolean parsedValue = this.defaultValue;
/* 20 */     if (newValue != null)
/*    */     {
/* 22 */       parsedValue = Boolean.parseBoolean(newValue);
/*    */     }
/* 24 */     set(parsedValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(boolean newValue) {
/* 29 */     this.value = newValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String valueString() {
/* 35 */     return Boolean.toString(value());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean value() {
/* 40 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\BooleanOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */