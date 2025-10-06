/*    */ package com.wurmonline.client.timing;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DebugTimer
/*    */ {
/*    */   private long startTime;
/*    */   private long endTime;
/*    */   private String name;
/*    */   
/*    */   public DebugTimer(String timerName) {
/* 12 */     this.name = timerName;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 17 */     this.startTime = System.nanoTime();
/*    */   }
/*    */ 
/*    */   
/*    */   public void end() {
/* 22 */     this.endTime = System.nanoTime();
/*    */   }
/*    */ 
/*    */   
/*    */   public long getStartTime() {
/* 27 */     return this.startTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getEndTime() {
/* 32 */     return this.endTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getTimeDifference() {
/* 37 */     return (this.endTime - this.startTime) / 1000000L;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 42 */     return this.name;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 48 */     return "[DebugTimer] " + this.name + ": " + getTimeDifference(getTimeDifference());
/*    */   }
/*    */ 
/*    */   
/*    */   private String getTimeDifference(long difference) {
/* 53 */     long hours = 0L;
/* 54 */     long minutes = 0L;
/* 55 */     long seconds = 0L;
/* 56 */     long ms = 0L;
/*    */     
/* 58 */     seconds = difference / 1000L;
/* 59 */     minutes = seconds / 60L;
/* 60 */     hours = minutes / 60L;
/*    */     
/* 62 */     ms = difference - seconds * 1000L;
/* 63 */     seconds -= minutes * 60L;
/* 64 */     minutes -= hours * 60L;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 69 */     String timeDiff = ((hours < 10L) ? ("0" + hours) : (String)Long.valueOf(hours)) + ":" + ((minutes < 10L) ? ("0" + minutes) : (String)Long.valueOf(minutes)) + ":" + ((seconds < 10L) ? ("0" + seconds) : (String)Long.valueOf(seconds)) + ":" + ((ms < 100L) ? ("0" + ((ms < 10L) ? ("0" + ms) : (String)Long.valueOf(ms))) : (String)Long.valueOf(ms));
/*    */     
/* 71 */     return timeDiff;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\timing\DebugTimer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */