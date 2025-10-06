/*     */ package com.wurmonline.client.sound.al;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.sound.SoundEngine;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import org.lwjgl.openal.AL10;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AlSoundChannel
/*     */ {
/*  15 */   private static final Logger logger = Logger.getLogger(AlSoundChannel.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  20 */   private float maxDistance = 150.0F;
/*     */   
/*  22 */   private float refDistance = 12.0F;
/*     */   
/*  24 */   private float rolloff = 1.0F;
/*     */   
/*     */   private final int id;
/*     */   
/*     */   private boolean playing;
/*     */   
/*     */   static final float DEGS_TO_RADS = 0.017453292F;
/*     */   
/*     */   private SoundSource soundSource;
/*     */   private AlSample sample;
/*  34 */   private float priority = 0.0F;
/*  35 */   private float vol = 1.0F;
/*     */   
/*     */   private final int counter;
/*     */   
/*     */   private boolean personal = false;
/*     */ 
/*     */   
/*     */   AlSoundChannel(int aId, int _counter) {
/*  43 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*  44 */       logger.entering(getClass().getName(), "AlSoundChannel", Integer.valueOf(aId));
/*     */     }
/*  46 */     this.id = aId;
/*  47 */     this.counter = _counter;
/*  48 */     this.playing = false;
/*  49 */     AL10.alSourcef(aId, 4099, 1.0F);
/*  50 */     AL10.alSourcef(aId, 4106, 1.0F);
/*  51 */     AL10.alSourcei(aId, 4103, 0);
/*     */     
/*  53 */     AL10.alDistanceModel(53250);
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
/*     */   final int getCounter() {
/*  66 */     return this.counter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getId() {
/*  74 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getPriority() {
/*  82 */     return this.priority;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setPriority(float aPriority) {
/*  91 */     this.priority = aPriority;
/*     */   }
/*     */ 
/*     */   
/*     */   final AlSample getSample() {
/*  96 */     return this.sample;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setSample(AlSample aSample) {
/* 104 */     this.sample = aSample;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setSoundSource(SoundSource aSoundSource) {
/* 112 */     this.soundSource = aSoundSource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setReferenceDistance(float distance) {
/* 122 */     this.refDistance = distance;
/* 123 */     AL10.alSourcef(this.id, 4128, this.refDistance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setPlaying(boolean aPlaying) {
/* 131 */     this.playing = aPlaying;
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isPlaying() {
/* 136 */     return this.playing;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setPersonal(boolean isPersonal) {
/* 144 */     this.personal = isPersonal;
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isPersonal() {
/* 149 */     return this.personal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getVol() {
/* 157 */     return this.vol;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setVol(float aVol) {
/* 166 */     this.vol = aVol;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   synchronized void play(AlSample aSample, SoundSource aSoundSource, float volume, float aPriority, boolean isPersonal) {
/* 172 */     stop();
/* 173 */     if (aSample == null)
/*     */       return; 
/* 175 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.INFO))
/* 176 */       logger.entering(getClass().getName(), "play", aSample.toString() + " personal=" + isPersonal); 
/* 177 */     if (isPersonal) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 182 */       AL10.alSourcei(this.id, 514, 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 188 */       AL10.alSourcef(this.id, 4131, 0.0F);
/* 189 */       AL10.alSource3f(this.id, 4100, 0.0F, 0.0F, 0.0F);
/* 190 */       AL10.alSourcef(this.id, 4129, 1.0F);
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 196 */       AL10.alSourcef(this.id, 4128, this.refDistance);
/* 197 */       AL10.alSourcei(this.id, 514, 0);
/* 198 */       AL10.alSourcef(this.id, 4131, this.maxDistance);
/* 199 */       AL10.alSourcef(this.id, 4129, this.rolloff);
/*     */     } 
/* 201 */     this.soundSource = aSoundSource;
/* 202 */     this.priority = aPriority;
/* 203 */     this.playing = true;
/* 204 */     this.personal = isPersonal;
/* 205 */     this.sample = aSample;
/* 206 */     AL10.alSourcei(this.id, 4105, aSample.getId());
/* 207 */     this.vol = volume;
/*     */ 
/*     */     
/* 210 */     AL10.alSourcef(this.id, 4106, this.vol);
/*     */     
/* 212 */     if (!isPersonal)
/*     */     {
/* 214 */       updatePosAndVel(0.0F);
/*     */     }
/*     */     
/* 217 */     AL10.alSourcePlay(this.id);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final synchronized void stop() {
/* 234 */     AL10.alSourceStop(this.id);
/* 235 */     AL10.alSourcei(this.id, 4105, 0);
/* 236 */     AL10.alSourcei(this.id, 4103, 0);
/* 237 */     if (this.sample != null)
/* 238 */       this.sample.cleanup(); 
/* 239 */     this.playing = false;
/* 240 */     this.soundSource = null;
/* 241 */     this.sample = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLooping(boolean loop) {
/* 246 */     if (loop) {
/* 247 */       AL10.alSourcei(this.id, 4103, 1);
/*     */     } else {
/* 249 */       AL10.alSourcei(this.id, 4103, 0);
/*     */     } 
/*     */   }
/*     */   
/*     */   synchronized void clientTick(float alpha) {
/* 254 */     if (this.playing) {
/*     */       
/* 256 */       int state = AL10.alGetSourcei(this.id, 4112);
/* 257 */       if (state != 4114) {
/*     */         
/* 259 */         stop();
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 264 */         float fr = this.sample.getFadeRate();
/* 265 */         if (!this.personal) {
/*     */           
/* 267 */           updatePosAndVel(alpha);
/*     */ 
/*     */           
/* 270 */           if (AL10.alGetSourcei(this.id, 4103) == 1 && this.sample.getStartedFading() == 0L) {
/*     */             
/* 272 */             float sourcePosX = SoundEngine.getPlayerPosition().getX(alpha);
/* 273 */             float sourcePosY = SoundEngine.getPlayerPosition().getY(alpha);
/* 274 */             if (Math.abs(this.soundSource.getX(alpha) - sourcePosX) > 10.0F || Math.abs(this.soundSource.getY(alpha) - sourcePosY) > 10.0F)
/*     */             {
/*     */               
/* 277 */               this.sample.startFadeOut(2000L);
/*     */             }
/*     */           } 
/*     */         } 
/* 281 */         if (fr <= 0.0F) {
/*     */           
/* 283 */           stop();
/*     */         }
/* 285 */         else if (fr * this.vol > 0.0F) {
/*     */           
/* 287 */           AL10.alSourcef(this.id, 4106, fr * this.vol);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   final void updatePosAndVel(float alpha) {
/* 295 */     float[] pos = new float[3];
/* 296 */     float[] vel = new float[3];
/*     */     
/* 298 */     pos[0] = this.soundSource.getX(alpha);
/* 299 */     pos[1] = this.soundSource.getH(alpha);
/* 300 */     pos[2] = this.soundSource.getY(alpha);
/*     */     
/* 302 */     AL10.alSource3f(this.id, 4100, pos[0], pos[1], pos[2]);
/* 303 */     if (this.sample != null && Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINEST)) {
/* 304 */       logger.finest("Updating source position for " + this.sample.toString() + " to " + pos[0] + " " + pos[1] + " " + pos[2]);
/*     */     }
/*     */     
/* 307 */     vel[0] = this.soundSource.getXDelta(alpha);
/* 308 */     vel[1] = this.soundSource.getHDelta(alpha);
/* 309 */     vel[2] = this.soundSource.getYDelta(alpha);
/* 310 */     AL10.alSource3f(this.id, 4102, vel[0], vel[1], vel[2]);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlSoundChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */