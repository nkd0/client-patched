/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MultiOption
/*    */   extends RangeOption
/*    */ {
/*    */   public final String[] options;
/*    */   
/*    */   MultiOption(String aKey, Set<Option> aSet, int aDefaultValue, String[] aOptions) {
/* 31 */     super(aKey, aSet, aDefaultValue, 0, aOptions.length - 1);
/* 32 */     this.options = aOptions;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\MultiOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */