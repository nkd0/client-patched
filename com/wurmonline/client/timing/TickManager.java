/*     */ package com.wurmonline.client.timing;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class TickManager
/*     */ {
/*  56 */   private final TickTimer timer = TickTimer.createTimer();
/*     */ 
/*     */   
/*     */   private final int serverTicksPerSecond;
/*     */   
/*     */   private final double unscaledMillisPerServerTick;
/*     */   
/*     */   private double millisPerServerTick;
/*     */   
/*  65 */   private long lastTime = this.timer.getMillis();
/*     */ 
/*     */ 
/*     */   
/*     */   private double millisToProcess;
/*     */ 
/*     */   
/*     */   private int secondFractionCounter;
/*     */ 
/*     */   
/*     */   private int fpsAccumulator;
/*     */ 
/*     */   
/*  78 */   private int measuredServerTicks = 0;
/*     */ 
/*     */   
/*     */   private int currentFps;
/*     */ 
/*     */   
/*     */   private int toProcess;
/*     */ 
/*     */   
/*     */   private float alpha;
/*     */ 
/*     */ 
/*     */   
/*     */   public TickManager(int aGameticksPerSecond) {
/*  92 */     this.serverTicksPerSecond = aGameticksPerSecond;
/*  93 */     this.unscaledMillisPerServerTick = 1000.0D / aGameticksPerSecond;
/*  94 */     this.millisPerServerTick = this.unscaledMillisPerServerTick;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean tick(boolean isConnected, boolean hasFocus) {
/* 103 */     long time = this.timer.getMillis();
/* 104 */     long delta = time - this.lastTime;
/*     */     
/* 106 */     if (delta < 0L) {
/*     */       
/* 108 */       System.out.println("WARNING: Unstable clock (from " + this.lastTime + " to " + time + ")");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 114 */       if (this.currentFps > 0) {
/* 115 */         delta = (1000 / this.currentFps);
/*     */       } else {
/* 117 */         delta = 0L;
/*     */       }
/*     */     
/* 120 */     } else if (Options.fpsLimitEnabled.value()) {
/*     */ 
/*     */       
/* 123 */       int fpsLimit = hasFocus ? Options.fpsLimit.value() : Options.fpsLimitBackground.value();
/* 124 */       int millisPerFrame = 1000 / fpsLimit;
/* 125 */       if (delta < millisPerFrame) {
/*     */ 
/*     */         
/*     */         try {
/*     */           
/* 130 */           Thread.sleep(millisPerFrame - delta);
/*     */         }
/* 132 */         catch (InterruptedException e) {
/*     */           
/* 134 */           System.out.println("Frame limiter interrupted!");
/*     */         } 
/* 136 */         time = this.timer.getMillis();
/* 137 */         delta = time - this.lastTime;
/*     */       } 
/*     */     } 
/*     */     
/* 141 */     if (delta > 1000L) {
/* 142 */       delta = 1000L;
/*     */     }
/* 144 */     this.millisToProcess += delta;
/* 145 */     this.lastTime = time;
/*     */     
/* 147 */     this.toProcess = 0;
/* 148 */     this.fpsAccumulator++;
/*     */     
/* 150 */     while (this.millisToProcess >= this.millisPerServerTick) {
/*     */       
/* 152 */       this.millisToProcess -= this.millisPerServerTick;
/*     */       
/* 154 */       if (isConnected)
/*     */       {
/* 156 */         this.measuredServerTicks++;
/*     */       }
/*     */       
/* 159 */       this.toProcess++;
/* 160 */       this.secondFractionCounter++;
/*     */       
/* 162 */       if (this.secondFractionCounter % this.serverTicksPerSecond == 0) {
/*     */         
/* 164 */         this.currentFps = this.fpsAccumulator;
/* 165 */         this.fpsAccumulator = 0;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 170 */     this.alpha = (float)(this.millisToProcess / this.millisPerServerTick);
/*     */ 
/*     */     
/* 173 */     return (this.fpsAccumulator == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasFullSecondElapsed() {
/* 181 */     return (this.fpsAccumulator == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearExpectedTicks() {
/* 186 */     this.measuredServerTicks = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setExpectedTicks(int expectedTicks) {
/* 191 */     double timeScale = this.measuredServerTicks / expectedTicks;
/* 192 */     if (timeScale < 0.001D) {
/*     */       
/* 194 */       System.out.println("Got weird expected ticks: " + expectedTicks + " (measured ticks " + this.measuredServerTicks);
/* 195 */       this.measuredServerTicks = expectedTicks;
/* 196 */       timeScale = 1.0D;
/*     */     } 
/* 198 */     this.millisPerServerTick = this.unscaledMillisPerServerTick * timeScale;
/* 199 */     if (this.millisPerServerTick < 1.0D) {
/* 200 */       this.millisPerServerTick = 1.0D;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCurrentFps() {
/* 210 */     return this.currentFps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getToProcess() {
/* 220 */     return this.toProcess;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAlpha() {
/* 232 */     return this.alpha;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\timing\TickManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */