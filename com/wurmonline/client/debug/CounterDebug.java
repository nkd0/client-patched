/*    */ package com.wurmonline.client.debug;
/*    */ 
/*    */ public final class CounterDebug
/*    */   extends AbstractDebug
/*    */ {
/*    */   CounterDebug(String aDescription) {
/*  7 */     super(aDescription);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String formatValue(long value) {
/* 13 */     return "" + value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\CounterDebug.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */