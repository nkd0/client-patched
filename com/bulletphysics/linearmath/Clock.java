/*    */ package com.bulletphysics.linearmath;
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
/*    */ public class Clock
/*    */ {
/*    */   private long startTime;
/*    */   
/*    */   public Clock() {
/* 39 */     reset();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void reset() {
/* 46 */     this.startTime = System.nanoTime();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public long getTimeMilliseconds() {
/* 53 */     return (System.nanoTime() - this.startTime) / 1000000L;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public long getTimeMicroseconds() {
/* 60 */     return (System.nanoTime() - this.startTime) / 1000L;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\Clock.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */