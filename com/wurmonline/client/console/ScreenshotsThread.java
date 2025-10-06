/*    */ package com.wurmonline.client.console;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class ScreenshotsThread
/*    */   extends Thread
/*    */ {
/*    */   World world;
/*    */   volatile boolean isRunning = false;
/* 14 */   long delay = 20L;
/* 15 */   long screenshotsTaken = 0L;
/* 16 */   long seriesID = 0L;
/*    */   
/* 18 */   private static ScreenshotsRunnable runnable = new ScreenshotsRunnable();
/* 19 */   private static ScreenshotsThread instance = new ScreenshotsThread(runnable);
/*    */ 
/*    */   
/*    */   public static ScreenshotsThread getInstance() {
/* 23 */     return instance;
/*    */   }
/*    */ 
/*    */   
/*    */   private ScreenshotsThread(Runnable r) {
/* 28 */     super(r);
/* 29 */     runnable.thread = this;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void startTimelapse() {
/* 35 */     this.screenshotsTaken = 0L;
/* 36 */     this.seriesID = this.world.getWurmTime();
/* 37 */     this.isRunning = true;
/* 38 */     instance.start();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stopTimelapse() {
/* 43 */     this.isRunning = false;
/* 44 */     instance = new ScreenshotsThread(runnable);
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean isRunning() {
/* 49 */     return this.isRunning;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setRunning(boolean isRunning) {
/* 54 */     this.isRunning = isRunning;
/*    */   }
/*    */ 
/*    */   
/*    */   public final World getWorld() {
/* 59 */     return this.world;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setWorld(World world) {
/* 64 */     this.world = world;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void setDelay(long delay) {
/* 69 */     this.delay = delay;
/*    */   }
/*    */ 
/*    */   
/*    */   static class ScreenshotsRunnable
/*    */     implements Runnable
/*    */   {
/*    */     ScreenshotsThread thread;
/*    */     
/*    */     public void run() {
/* 79 */       if (this.thread == null) {
/*    */         return;
/*    */       }
/* 82 */       while (this.thread.isRunning) {
/*    */         
/* 84 */         this.thread.world.setScreenShotRequired(true, this.thread.seriesID, this.thread.screenshotsTaken);
/* 85 */         this.thread.screenshotsTaken++;
/*    */ 
/*    */         
/*    */         try {
/* 89 */           Thread.sleep(this.thread.delay);
/*    */         }
/* 91 */         catch (Exception e) {
/*    */           
/* 93 */           this.thread.isRunning = false;
/*    */         } 
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\console\ScreenshotsThread.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */