/*     */ package com.wurmonline.client.sound.sonar.sample;
/*     */ 
/*     */ import com.wurmonline.client.sound.sonar.SoundProducer;
/*     */ 
/*     */ public final class SamplePlayer
/*     */   implements SoundProducer {
/*     */   private SonarSample sample;
/*   8 */   private float pos = 0.0F;
/*     */   
/*     */   private boolean alive = true;
/*     */   private final float rate;
/*     */   private boolean looping = false;
/*     */   
/*     */   public SamplePlayer(SonarSample aSample, float aRate, boolean bLooping) {
/*  15 */     this.rate = aRate;
/*  16 */     this.sample = aSample;
/*  17 */     this.looping = bLooping;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMusic() {
/*  23 */     return this.sample.isMusic();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() {
/*  29 */     this.looping = false;
/*  30 */     this.alive = false;
/*  31 */     if (this.sample != null)
/*  32 */       this.sample.cleanup(); 
/*  33 */     this.sample = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float read(float[] buf, int readRate) {
/*  39 */     float step = this.sample.getRate() * this.rate / readRate;
/*     */     
/*  41 */     for (int i = 0; i < buf.length; i++) {
/*     */       
/*  43 */       if (this.pos >= (this.sample.getBuf()).length) {
/*     */         
/*  45 */         if (this.looping)
/*     */         {
/*  47 */           this.pos -= (this.sample.getBuf()).length;
/*  48 */           buf[i] = this.sample.getBuf()[(int)this.pos];
/*     */         }
/*     */         else
/*     */         {
/*  52 */           buf[i] = 0.0F;
/*  53 */           this.alive = false;
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/*  58 */         buf[i] = this.sample.getBuf()[(int)this.pos];
/*     */       } 
/*  60 */       this.pos += step;
/*     */     } 
/*  62 */     return 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void skip(int samplesToSkip, int readRate) {
/*  68 */     float step = this.sample.getRate() / readRate;
/*  69 */     this.pos += step * samplesToSkip;
/*     */     
/*  71 */     if (this.pos >= (this.sample.getBuf()).length)
/*     */     {
/*  73 */       this.alive = false;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getFadeRate() {
/*  80 */     return this.sample.getFadeRate();
/*     */   }
/*     */ 
/*     */   
/*     */   void startFadeIn(long millis) {
/*  85 */     this.sample.startFadeIn(millis);
/*     */   }
/*     */ 
/*     */   
/*     */   void startFadeOut(long millis) {
/*  90 */     this.sample.startFadeOut(millis);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SonarSample getSample() {
/*  96 */     return this.sample;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLive() {
/* 102 */     return this.alive;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLooping() {
/* 108 */     return this.looping;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\sample\SamplePlayer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */