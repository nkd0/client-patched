/*     */ package com.wurmonline.client.sound.sonar.mixer;
/*     */ 
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.sound.sonar.SoundProducer;
/*     */ import com.wurmonline.client.sound.sonar.StereoSoundProducer;
/*     */ import com.wurmonline.client.sound.sonar.sample.SonarSample;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ListenerMixer
/*     */   implements StereoSoundProducer
/*     */ {
/*     */   private final List<Sound> sounds;
/*  18 */   private float[] buf = new float[0];
/*     */   
/*     */   private int maxChannels;
/*     */   private SoundListener soundListener;
/*     */   
/*     */   public ListenerMixer(int aMaxChannels) {
/*  24 */     setMaxChannels(aMaxChannels);
/*  25 */     this.sounds = new ArrayList<>(getMaxChannels());
/*  26 */     for (int x = 0; x < getMaxChannels(); x++) {
/*  27 */       this.sounds.add(x, null);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setSoundListener(SoundListener aSoundListener) {
/*  32 */     this.soundListener = aSoundListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundListener getSoundListener() {
/*  37 */     return this.soundListener;
/*     */   }
/*     */ 
/*     */   
/*     */   private Sound getSound(int channel) {
/*  42 */     if (channel >= 0)
/*  43 */       return this.sounds.get(channel); 
/*  44 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private SoundProducer getSoundProducer(int channel) {
/*  49 */     Sound s = getSound(channel);
/*  50 */     if (s != null)
/*  51 */       return s.getProducer(); 
/*  52 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SonarSample getSample(int channel) {
/*  58 */     SoundProducer s = getSoundProducer(channel);
/*  59 */     if (s != null)
/*  60 */       return s.getSample(); 
/*  61 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSoundProducer(SoundProducer producer, SoundSource soundSource, float volume, float priority, int channel, boolean isPersonal) {
/*  67 */     if (channel < getMaxChannels())
/*     */     {
/*  69 */       if (channel >= 0) {
/*     */         
/*  71 */         if (this.sounds.get(channel) != null)
/*     */         {
/*  73 */           ((Sound)this.sounds.get(channel)).stop();
/*     */         }
/*     */         
/*  76 */         this.sounds.set(channel, new Sound(producer, soundSource, volume, priority, isPersonal));
/*     */       }
/*     */       else {
/*     */         
/*  80 */         for (int x = 12; x < getMaxChannels(); x++) {
/*     */           
/*  82 */           if (this.sounds.get(x) == null) {
/*     */ 
/*     */             
/*  85 */             this.sounds.set(x, new Sound(producer, soundSource, volume, priority, isPersonal));
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop(int channel) {
/*  96 */     Sound s = this.sounds.get(channel);
/*  97 */     if (s != null) {
/*  98 */       s.stop();
/*     */     }
/*     */   }
/*     */   
/*     */   public void update(float alpha) {
/* 103 */     for (int x = 0; x < this.sounds.size(); x++) {
/*     */       
/* 105 */       if (this.sounds.get(x) != null) {
/*     */         
/* 107 */         ((Sound)this.sounds.get(x)).update(this.soundListener, alpha);
/* 108 */         if (!((Sound)this.sounds.get(x)).isLive()) {
/*     */           
/* 110 */           ((Sound)this.sounds.get(x)).stop();
/* 111 */           this.sounds.set(x, null);
/*     */         } 
/*     */       } 
/*     */     } 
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
/*     */   public void read(float[] leftBuf, float[] rightBuf, int readRate) {
/* 126 */     if (this.buf.length != leftBuf.length)
/* 127 */       this.buf = new float[leftBuf.length]; 
/* 128 */     List<Sound> tempList = new ArrayList<>();
/* 129 */     tempList.addAll(this.sounds);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     Arrays.fill(leftBuf, 0.0F);
/* 136 */     Arrays.fill(rightBuf, 0.0F);
/*     */     
/* 138 */     for (int i = 0; i < tempList.size(); i++) {
/*     */       
/* 140 */       Sound sound = tempList.get(i);
/* 141 */       if (sound != null)
/*     */       {
/* 143 */         if (i < getMaxChannels()) {
/*     */           
/* 145 */           sound.read(this.buf, readRate);
/* 146 */           float rp = ((sound.pan < 0.0F) ? 1.0F : (1.0F - sound.pan)) * sound.amplitude;
/* 147 */           float lp = ((sound.pan > 0.0F) ? 1.0F : (1.0F + sound.pan)) * sound.amplitude;
/* 148 */           for (int j = 0; j < leftBuf.length; j++)
/*     */           {
/* 150 */             leftBuf[j] = leftBuf[j] + this.buf[j] * lp;
/* 151 */             rightBuf[j] = rightBuf[j] + this.buf[j] * rp;
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 159 */           sound.skip(leftBuf.length, readRate);
/*     */         } 
/*     */       }
/*     */     } 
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
/*     */   
/*     */   public void skip(int samplesToSkip, int readRate) {
/* 175 */     for (int i = 0; i < this.sounds.size(); i++) {
/*     */       
/* 177 */       Sound sound = this.sounds.get(i);
/* 178 */       sound.skip(samplesToSkip, readRate);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void setMaxChannels(int maxChannels) {
/* 184 */     this.maxChannels = maxChannels;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxChannels() {
/* 189 */     return this.maxChannels;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\mixer\ListenerMixer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */