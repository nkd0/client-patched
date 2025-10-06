/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ public final class StringOption
/*    */   extends Option
/*    */ {
/*    */   private String value;
/*    */   private final String defaultValue;
/*    */   
/*    */   StringOption(String aKey, Set<Option> aSet, String aDefaultValue) {
/* 12 */     super(aKey, aSet);
/* 13 */     this.defaultValue = aDefaultValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void setString(String newValue) {
/* 19 */     if (newValue != null) {
/* 20 */       set(newValue);
/*    */     } else {
/* 22 */       set(this.defaultValue);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void set(String newValue) {
/* 27 */     this.value = newValue;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String valueString() {
/* 33 */     return value();
/*    */   }
/*    */ 
/*    */   
/*    */   public String value() {
/* 38 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\StringOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */