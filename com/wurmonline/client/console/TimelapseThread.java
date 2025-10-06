/*    */ package com.wurmonline.client.console;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TimelapseThread
/*    */   extends Thread
/*    */ {
/*    */   World world;
/*    */   volatile boolean isRunning = false;
/* 14 */   long delay = 20L;
/*    */   
/* 16 */   private static TimelapseRunnable runnable = new TimelapseRunnable();
/* 17 */   private static TimelapseThread instance = new TimelapseThread(runnable);
/*    */ 
/*    */   
/*    */   public static TimelapseThread getInstance() {
/* 21 */     return instance;
/*    */   }
/*    */ 
/*    */   
/*    */   private TimelapseThread(Runnable r) {
/* 26 */     super(r);
/* 27 */     runnable.thread = this;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void startTimelapse() {
/* 33 */     this.isRunning = true;
/* 34 */     instance.start();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stopTimelapse() {
/* 39 */     this.isRunning = false;
/*    */     
/*    */     try {
/* 42 */       instance.join();
/*    */     }
/* 44 */     catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 48 */     instance = new TimelapseThread(runnable);
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean isRunning() {
/* 53 */     return this.isRunning;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setRunning(boolean isRunning) {
/* 58 */     this.isRunning = isRunning;
/*    */   }
/*    */ 
/*    */   
/*    */   public final World getWorld() {
/* 63 */     return this.world;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setWorld(World world) {
/* 68 */     this.world = world;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setDelay(long delay) {
/* 73 */     this.delay = delay;
/*    */   }
/*    */ 
/*    */   
/*    */   static class TimelapseRunnable
/*    */     implements Runnable
/*    */   {
/*    */     TimelapseThread thread;
/*    */     
/*    */     public void run() {
/* 83 */       if (this.thread == null) {
/*    */         return;
/*    */       }
/* 86 */       while (this.thread.isRunning) {
/*    */         
/* 88 */         this.thread.world.setWurmTimeOffset(this.thread.world.getWurmTimeOffset() + 16L);
/*    */ 
/*    */         
/*    */         try {
/* 92 */           Thread.sleep(this.thread.delay);
/*    */         }
/* 94 */         catch (Exception e) {
/*    */           
/* 96 */           this.thread.isRunning = false;
/*    */         } 
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\console\TimelapseThread.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */