/*     */ package com.wurmonline.client.sound.sonar;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.sound.AmbientSound;
/*     */ import com.wurmonline.client.sound.FixedSoundSource;
/*     */ import com.wurmonline.client.sound.MovementSound;
/*     */ import com.wurmonline.client.sound.OffsetSoundSource;
/*     */ import com.wurmonline.client.sound.Sample;
/*     */ import com.wurmonline.client.sound.SoundEngine;
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.sound.sonar.mixer.ListenerMixer;
/*     */ import com.wurmonline.client.sound.sonar.sample.SampleLoader;
/*     */ import com.wurmonline.client.sound.sonar.sample.SamplePlayer;
/*     */ import com.wurmonline.client.sound.sonar.sample.SonarSample;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import javax.sound.sampled.AudioFormat;
/*     */ import javax.sound.sampled.AudioSystem;
/*     */ import javax.sound.sampled.Line;
/*     */ import javax.sound.sampled.LineUnavailableException;
/*     */ import javax.sound.sampled.Mixer;
/*     */ import javax.sound.sampled.SourceDataLine;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SonarSoundEngine
/*     */   extends SoundEngine<SonarSample>
/*     */   implements Runnable
/*     */ {
/*     */   private final SonarSample silentSample;
/*     */   private final SourceDataLine sdl;
/*     */   private static final int rate = 44100;
/*     */   private final ListenerMixer listenerMixer;
/*  38 */   private final int bufferSize = 441;
/*  39 */   private final ByteBuffer soundBuffer = ByteBuffer.allocate(1764);
/*     */   
/*     */   private final float[] leftBuf;
/*     */   
/*     */   private final float[] rightBuf;
/*     */   
/*     */   private volatile boolean alive = true;
/*  46 */   private int swimspeed = -1;
/*     */ 
/*     */   
/*     */   public SonarSoundEngine(int maxChannels) throws LineUnavailableException {
/*  50 */     this.silentSample = new SonarSample(new float[] { 0.0F }, 44100.0F, false);
/*  51 */     Mixer mixer = AudioSystem.getMixer(null);
/*     */     
/*  53 */     this.sdl = (SourceDataLine)mixer.getLine(new Line.Info(SourceDataLine.class));
/*  54 */     this.sdl.open(new AudioFormat(44100.0F, 16, 2, true, false), 14112);
/*  55 */     this.soundBuffer.order(ByteOrder.LITTLE_ENDIAN);
/*  56 */     this.sdl.start();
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
/*  68 */     this.listenerMixer = new ListenerMixer(maxChannels);
/*     */     
/*  70 */     this.leftBuf = new float[441];
/*  71 */     this.rightBuf = new float[441];
/*     */ 
/*     */     
/*  74 */     System.out.println("Setting up Sonar Sound Engine");
/*     */     
/*  76 */     Thread thread = new Thread(this, "Wurm SonarSoundEngine Thread");
/*  77 */     thread.setDaemon(true);
/*  78 */     thread.setPriority(10);
/*  79 */     thread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setListener(SoundListener soundListener) {
/*  85 */     this.listenerMixer.setSoundListener(soundListener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReferenceDistance(float distance) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void shutDown() {
/*  97 */     stopThreads();
/*  98 */     this.alive = false;
/*  99 */     this.sdl.stop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SonarSample createSample(ResourceUrl url) {
/*     */     try {
/* 107 */       return SampleLoader.loadSample(url, getSoundCache());
/*     */     }
/* 109 */     catch (Exception e) {
/*     */       
/* 111 */       System.out.println("Failed to load sample " + url + ". Using silent sample");
/* 112 */       e.printStackTrace();
/* 113 */       return this.silentSample;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void play(SonarSample sample, SoundSource soundSource, float volume, float priority, float aRate, boolean isPersonal, boolean isLooping) {
/* 121 */     synchronized (this.listenerMixer) {
/*     */ 
/*     */       
/* 124 */       this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, aRate, isLooping), soundSource, volume, priority, -1, isPersonal);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playMusic(SonarSample sample, SoundSource soundSource, float volume, float priority, float aRate, boolean isPersonal) {
/* 132 */     synchronized (this.listenerMixer) {
/*     */ 
/*     */       
/* 135 */       this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, aRate, false), soundSource, volume, priority, CHANNEL_MUSIC, isPersonal);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFootstep(SonarSample sample, SoundSource soundSource, float volume, float priority, float aRate, boolean isPersonal, boolean looping, int channel) {
/* 143 */     synchronized (this.listenerMixer) {
/*     */ 
/*     */       
/* 146 */       this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, aRate, looping), soundSource, volume, priority, channel, isPersonal);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzLeft(SonarSample sample) {
/* 153 */     synchronized (this.listenerMixer) {
/*     */       
/* 155 */       if (CHANNEL_BUZZ_LEFT > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 160 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, -100.0F, 1.0F, 0.0F);
/* 161 */         this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, buzzLevel, 1.0F, CHANNEL_BUZZ_LEFT, true);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzRight(SonarSample sample) {
/* 169 */     synchronized (this.listenerMixer) {
/*     */       
/* 171 */       if (CHANNEL_BUZZ_RIGHT > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 176 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, 100.0F, 1.0F, 0.0F);
/* 177 */         this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, buzzLevel, 1.0F, CHANNEL_BUZZ_RIGHT, true);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mayPlayWeather() {
/* 185 */     return (CHANNEL_WEATHER_LEFT > 0 && this.listenerMixer.getMaxChannels() > CHANNEL_WEATHER_LEFT);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalRight(SonarSample sample, float volume) {
/* 191 */     synchronized (this.listenerMixer) {
/*     */ 
/*     */ 
/*     */       
/* 195 */       float xRot = playerPosition.getX(1.0F);
/* 196 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 200.0F;
/* 197 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 198 */       OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 1.0F);
/* 199 */       this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, volume, 1.0F, 10, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalLeft(SonarSample sample, float volume) {
/* 207 */     synchronized (this.listenerMixer) {
/*     */ 
/*     */ 
/*     */       
/* 211 */       float xRot = playerPosition.getX(1.0F);
/* 212 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -200.0F;
/* 213 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 214 */       OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 1.0F);
/* 215 */       this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, volume, 1.0F, 9, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopPersonalSounds() {
/* 223 */     this.listenerMixer.stop(9);
/* 224 */     this.listenerMixer.stop(10);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherLeft(SonarSample sample, float volume) {
/* 230 */     synchronized (this.listenerMixer) {
/*     */       
/* 232 */       if (CHANNEL_WEATHER_LEFT > 0) {
/*     */         
/* 234 */         float xRot = playerPosition.getX(1.0F);
/* 235 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -15.0F;
/* 236 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 237 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 5.0F);
/* 238 */         this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, volume, 1.0F, CHANNEL_WEATHER_LEFT, false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherRight(SonarSample sample, float volume) {
/* 246 */     synchronized (this.listenerMixer) {
/*     */       
/* 248 */       if (CHANNEL_WEATHER_RIGHT > 0) {
/*     */         
/* 250 */         float xRot = playerPosition.getX(1.0F);
/* 251 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 15.0F;
/* 252 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 253 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 5.0F);
/* 254 */         this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), (SoundSource)soso, volume, 1.0F, CHANNEL_WEATHER_RIGHT, false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playTimeOfDay(SonarSample sample, SoundSource soundSource, int channel, float volume) {
/* 262 */     synchronized (this.listenerMixer) {
/*     */       
/* 264 */       if (this.ambientSounds) {
/* 265 */         this.listenerMixer.addSoundProducer((SoundProducer)new SamplePlayer(sample, 1.0F, true), soundSource, volume, 1.0F, channel, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clientTick(float alpha) {
/* 272 */     synchronized (this.listenerMixer) {
/*     */       
/* 274 */       this.listenerMixer.update(alpha);
/* 275 */       checkPlayLoadedSamples();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void tick() {
/* 281 */     this.soundBuffer.clear();
/*     */     
/* 283 */     synchronized (this.listenerMixer) {
/*     */       
/* 285 */       this.listenerMixer.read(this.leftBuf, this.rightBuf, 44100);
/*     */     } 
/*     */     
/* 288 */     this.soundBuffer.clear();
/* 289 */     float gain = 32000.0F;
/* 290 */     for (int i = 0; i < 441; i++) {
/*     */       
/* 292 */       int l = (int)(this.leftBuf[i] * 32000.0F);
/* 293 */       int r = (int)(this.rightBuf[i] * 32000.0F);
/* 294 */       if (l > 32767)
/* 295 */         l = 32767; 
/* 296 */       if (r > 32767)
/* 297 */         r = 32767; 
/* 298 */       if (l < -32767)
/* 299 */         l = -32767; 
/* 300 */       if (r < -32767) {
/* 301 */         r = -32767;
/*     */       }
/* 303 */       this.soundBuffer.putShort((short)l);
/* 304 */       this.soundBuffer.putShort((short)r);
/*     */     } 
/* 306 */     this.sdl.write(this.soundBuffer.array(), 0, 1764);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playCreatureMoved(float modelHeight, String creatureName, float posx, float posy, float posh, boolean self, float walkSpeed, int layer, int counter, MovementSound.MovementType movementType, BridgeConstants.BridgeMaterial bridgeMaterial, MovementSound.MovementSwim swim) {
/* 312 */     if (playFootsteps && (self || !creatureName.contains("human.player"))) {
/*     */       
/* 314 */       this.secondsSinceLastMove = 1;
/* 315 */       Tiles.Tile type = Tiles.Tile.TILE_CAVE;
/* 316 */       if (layer == 0)
/* 317 */         type = AmbientSound.getSurfaceTerrainProvider().getTileType((int)posx >> 2, (int)posy >> 2); 
/* 318 */       if (type != null) {
/*     */         
/* 320 */         String moveName = MovementSound.getMovementSound(counter, posh, modelHeight, walkSpeed, type.id, movementType, bridgeMaterial, swim);
/* 321 */         if (moveName.length() > 0)
/*     */         {
/* 323 */           if (Math.abs(this.listenerMixer.getSoundListener().getX(1.0F) - posx) < 12.0F && Math.abs(this.listenerMixer.getSoundListener().getY(1.0F) - posy) < 12.0F) {
/*     */             
/* 325 */             boolean play = true;
/* 326 */             boolean startSwimming = false;
/*     */             
/* 328 */             if (moveName.equals("sound.7.1.006.0020.001")) {
/*     */               
/* 330 */               if (self && !this.isSwimming) {
/* 331 */                 startSwimming = true;
/* 332 */               } else if (self && this.swimspeed != 2) {
/* 333 */                 startSwimming = true;
/*     */               } else {
/* 335 */                 play = false;
/* 336 */               }  this.swimspeed = 2;
/*     */             }
/* 338 */             else if (moveName.equals("sound.7.1.006.0021.001")) {
/*     */               
/* 340 */               if (self && !this.isSwimming) {
/* 341 */                 startSwimming = true;
/* 342 */               } else if (self && this.swimspeed != 1) {
/* 343 */                 startSwimming = true;
/*     */               } else {
/* 345 */                 play = false;
/* 346 */               }  this.swimspeed = 1;
/*     */             }
/* 348 */             else if (moveName.equals("sound.7.1.006.0022.001")) {
/*     */               
/* 350 */               if (self && !this.isSwimming) {
/* 351 */                 startSwimming = true;
/* 352 */               } else if (self && this.swimspeed != 0) {
/* 353 */                 startSwimming = true;
/*     */               } else {
/* 355 */                 play = false;
/* 356 */               }  this.swimspeed = 0;
/*     */             }
/*     */             else {
/*     */               
/* 360 */               this.swimspeed = -1;
/* 361 */               this.isSwimming = false;
/*     */             } 
/* 363 */             if (play) {
/*     */               
/* 365 */               this.lastMoveName = moveName;
/* 366 */               if (self && startSwimming)
/* 367 */                 this.isSwimming = true; 
/* 368 */               SonarSample sample = createSample(WurmClientBase.getResourceManager().getResource(moveName));
/* 369 */               if (self) {
/*     */                 
/* 371 */                 playFootstep(sample, (SoundSource)new FixedSoundSource(posx, posy, Math.max(0.0F, posh - 1.6F)), 0.01F * footstepsLevel, 5.0F, 1.0F, true, startSwimming, 11);
/*     */               }
/*     */               else {
/*     */                 
/* 375 */                 playFootstep(sample, (SoundSource)new FixedSoundSource(posx, posy, Math.max(0.0F, posh - 1.6F)), 0.01F * footstepsLevel, 5.0F, 1.0F, self, false, -1);
/*     */               } 
/*     */             } 
/*     */           } 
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
/*     */   public SonarSample getSample(int channel) {
/* 390 */     return this.listenerMixer.getSample(channel);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean fadeOutMusic() {
/* 396 */     boolean foundMusic = false;
/*     */     
/* 398 */     if (CHANNEL_MUSIC > -1) {
/*     */       
/* 400 */       SonarSample sonarSample = this.listenerMixer.getSample(CHANNEL_MUSIC);
/* 401 */       if (sonarSample != null) {
/*     */         
/* 403 */         sonarSample.startFadeOut(10000L);
/* 404 */         foundMusic = true;
/*     */       } 
/*     */     } 
/*     */     
/* 408 */     return foundMusic;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 414 */     while (this.alive)
/*     */     {
/* 416 */       tick();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\SonarSoundEngine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */