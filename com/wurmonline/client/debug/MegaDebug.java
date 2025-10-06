/*    */ package com.wurmonline.client.debug;
/*    */ 
/*    */ public final class MegaDebug
/*    */   extends AbstractDebug
/*    */ {
/*    */   MegaDebug(String aDescription) {
/*  7 */     super(aDescription);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   String formatValue(long value) {
/* 13 */     if (value <= 0L)
/*    */     {
/* 15 */       return "---";
/*    */     }
/*    */     
/* 18 */     if (value < 1500L)
/*    */     {
/* 20 */       return "" + value;
/*    */     }
/*    */     
/* 23 */     long kilo = value >> 10L;
/* 24 */     if (kilo < 1500L)
/*    */     {
/* 26 */       return kilo + "k";
/*    */     }
/*    */     
/* 29 */     long mega = kilo >> 10L;
/* 30 */     if (mega < 1500L)
/*    */     {
/* 32 */       return mega + "M";
/*    */     }
/*    */     
/* 35 */     long giga = mega >> 10L;
/* 36 */     return giga + "G";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\MegaDebug.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */