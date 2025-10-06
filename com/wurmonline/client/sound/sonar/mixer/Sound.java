/*     */ package com.wurmonline.client.sound.sonar.mixer;
/*     */ 
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.sound.sonar.SoundProducer;
/*     */ import com.wurmonline.math.WMath;
/*     */ 
/*     */ final class Sound
/*     */   implements Comparable<Sound>
/*     */ {
/*  11 */   private static final double LOG_10 = Math.log(10.0D);
/*     */   
/*     */   private SoundProducer producer;
/*     */   
/*     */   private SoundSource source;
/*     */   private final float volume;
/*     */   private final float priority;
/*     */   private final boolean personal;
/*  19 */   private float score = 0.0F;
/*     */   
/*     */   float pan;
/*     */   
/*     */   float amplitude;
/*     */   
/*     */   Sound(SoundProducer aProducer, SoundSource aSource, float aVolume, float aPriority, boolean isPersonal) {
/*  26 */     this.producer = aProducer;
/*  27 */     this.source = aSource;
/*  28 */     this.volume = aVolume;
/*  29 */     this.priority = aPriority;
/*  30 */     this.personal = isPersonal;
/*     */   }
/*     */ 
/*     */   
/*     */   void update(SoundListener listener, float alpha) {
/*  35 */     if (this.source != null) {
/*     */       
/*  37 */       float x = this.source.getX(alpha) - listener.getX(alpha);
/*  38 */       float y = this.source.getY(alpha) - listener.getY(alpha);
/*  39 */       float h = this.source.getH(alpha) - listener.getH(alpha);
/*     */       
/*  41 */       float distSqr = x * x + y * y + h * h;
/*  42 */       float dist = (float)Math.sqrt(distSqr);
/*  43 */       if (this.personal && this.producer.isLooping() && dist > 10.0F) {
/*     */         
/*  45 */         stop();
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  50 */       float REFERENCE_DISTANCE = 1.0F;
/*  51 */       float ROLLOFF_FACTOR = 2.0F;
/*     */ 
/*     */       
/*  54 */       float dB = (float)(this.volume - 20.0D * Math.log((1.0F + 2.0F * (dist - 1.0F) / 1.0F)) / LOG_10);
/*     */ 
/*     */       
/*  57 */       dB = Math.min(dB, 6.0F);
/*     */ 
/*     */ 
/*     */       
/*  61 */       this.score = dB * this.priority;
/*  62 */       double angle = WMath.atan2(y, x);
/*     */       
/*  64 */       float p = -((float)Math.cos(angle - listener.getYRot(alpha) * Math.PI / 180.0D));
/*  65 */       float dd = distSqr / 16.0F;
/*  66 */       if (dd > 1.0F)
/*  67 */         dd = 1.0F; 
/*  68 */       this.pan = p * dd;
/*  69 */       this.amplitude = (float)Math.pow(2.0D, (dB / 6.0F));
/*  70 */       this.amplitude *= 10.0F * this.producer.getFadeRate();
/*  71 */       if (this.personal)
/*     */       {
/*     */         
/*  74 */         this.amplitude = Math.min(1.0F, this.volume * this.amplitude);
/*     */       }
/*  76 */       if (this.amplitude > 1.0F) {
/*  77 */         this.amplitude = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void read(float[] buf, int readRate) {
/*  84 */     this.producer.read(buf, readRate);
/*     */   }
/*     */ 
/*     */   
/*     */   void stop() {
/*  89 */     if (this.producer != null)
/*  90 */       this.producer.stop(); 
/*  91 */     this.producer = null;
/*  92 */     this.source = null;
/*     */   }
/*     */ 
/*     */   
/*     */   void skip(int samplesToSkip, int readRate) {
/*  97 */     this.producer.skip(samplesToSkip, readRate);
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isLive() {
/* 102 */     if (this.producer == null)
/* 103 */       return false; 
/* 104 */     return this.producer.isLive();
/*     */   }
/*     */ 
/*     */   
/*     */   SoundProducer getProducer() {
/* 109 */     return this.producer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(Sound o) {
/* 115 */     Sound s = o;
/* 116 */     if (s.score > this.score)
/* 117 */       return 1; 
/* 118 */     if (s.score < this.score)
/* 119 */       return -1; 
/* 120 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\mixer\Sound.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */