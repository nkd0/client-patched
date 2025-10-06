/*    */ package com.wurmonline.client.timing;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ import org.lwjgl.Sys;
/*    */ 
/*    */ 
/*    */ 
/*    */ abstract class TickTimer
/*    */ {
/*    */   static final TickTimer createTimer() {
/* 11 */     if (Options.useNanoTimer.value()) {
/*    */       
/* 13 */       System.out.println("Using nano timer.");
/* 14 */       return new NanoTimer();
/*    */     } 
/* 16 */     if (Sys.getTimerResolution() == 0L) {
/*    */       
/* 18 */       System.out.println("LWJGL timer not available, using nano timer.");
/* 19 */       return new NanoTimer();
/*    */     } 
/* 21 */     if (Sys.getTimerResolution() != 1000L) {
/*    */       
/* 23 */       System.out.println("LWJGL timer had unexpected res " + 
/* 24 */           Sys.getTimerResolution() + ", using nano timer.");
/* 25 */       return new NanoTimer();
/*    */     } 
/* 27 */     System.out.println("Using LWJGL timer.");
/* 28 */     return new MilliTimer();
/*    */   }
/*    */   
/*    */   abstract long getMillis();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\timing\TickTimer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */