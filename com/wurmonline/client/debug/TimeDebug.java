/*    */ package com.wurmonline.client.debug;
/*    */ 
/*    */ public final class TimeDebug
/*    */   extends AbstractDebug
/*    */ {
/*    */   TimeDebug(String aDescription) {
/*  7 */     super(aDescription);
/*    */   }
/*    */ 
/*    */   
/*    */   String formatValue(long value) {
/*    */     String retVal;
/* 13 */     long nanoseconds = value;
/* 14 */     long microseconds = nanoseconds / 1000L;
/*    */ 
/*    */     
/* 17 */     if (nanoseconds == 0L) {
/*    */       
/* 19 */       retVal = "---";
/*    */     }
/* 21 */     else if (microseconds < 100L) {
/*    */       
/* 23 */       retVal = "tiny";
/*    */     }
/*    */     else {
/*    */       
/* 27 */       retVal = String.format("%.1f ms", new Object[] { Float.valueOf((float)microseconds / 1000.0F) });
/*    */     } 
/* 29 */     return retVal;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\TimeDebug.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */