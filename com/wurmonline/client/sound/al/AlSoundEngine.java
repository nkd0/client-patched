/*     */ package com.wurmonline.client.sound.al;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.sound.AmbientSound;
/*     */ import com.wurmonline.client.sound.FixedSoundSource;
/*     */ import com.wurmonline.client.sound.MovementSound;
/*     */ import com.wurmonline.client.sound.OffsetSoundSource;
/*     */ import com.wurmonline.client.sound.Sample;
/*     */ import com.wurmonline.client.sound.SoundEngine;
/*     */ import com.wurmonline.client.sound.SoundException;
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.sound.SoundPlayerInstruction;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import java.io.IOException;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import org.lwjgl.openal.AL;
/*     */ import org.lwjgl.openal.AL10;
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
/*     */ public class AlSoundEngine
/*     */   extends SoundEngine<AlSample>
/*     */ {
/*  39 */   private static final String CLASS_NAME = AlSoundEngine.class.getName();
/*     */   
/*  41 */   private static final Logger logger = Logger.getLogger(CLASS_NAME);
/*     */   
/*     */   private int sourceCount;
/*     */   private IntBuffer sources;
/*     */   private AlSoundChannel[] channels;
/*  46 */   private SoundListener soundListener = null;
/*     */   
/*     */   private float xOffs;
/*     */   
/*     */   private float yOffs;
/*     */   private float hOffs;
/*     */   private float masterGain;
/*     */   private boolean dopplerEnabled;
/*  54 */   private float[] pos = new float[3];
/*     */   
/*  56 */   private float[] vel = new float[3];
/*     */   
/*     */   private float yRot;
/*     */   
/*  60 */   private float[] orient = new float[6];
/*  61 */   private final FloatBuffer orientBuffer = BufferUtil.newFloatBuffer(6);
/*     */   
/*     */   private final String openALVersion;
/*  64 */   private int swimspeed = -1;
/*     */ 
/*     */   
/*     */   public AlSoundEngine(int aSourceCount, int ticksPerSecond) throws SoundException {
/*  68 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/*  70 */       logger.entering(CLASS_NAME, "Constructor", new Object[] {
/*  71 */             Integer.valueOf(aSourceCount), Integer.valueOf(ticksPerSecond)
/*     */           });
/*     */     }
/*     */     
/*  75 */     System.out.println("Setting up OpenAL Sound Engine");
/*     */     
/*  77 */     if (!AL.isCreated()) {
/*     */       
/*     */       try {
/*  80 */         AL.create();
/*  81 */         AL10.alGetError();
/*     */       }
/*  83 */       catch (Throwable e) {
/*     */         
/*  85 */         e.printStackTrace();
/*  86 */         throw new SoundException("Failed to initialize sound: " + e);
/*     */       } 
/*     */     }
/*  89 */     this.openALVersion = AL10.alGetString(45058);
/*  90 */     System.out.println("OpenAL version: " + this.openALVersion);
/*  91 */     System.out.println("OpenAL renderer: " + AL10.alGetString(45059));
/*  92 */     System.out.println("OpenAL vendor: " + AL10.alGetString(45057));
/*  93 */     System.out.println("OpenAL extensions: " + AL10.alGetString(45060));
/*     */     
/*  95 */     for (int x = 128; x > 0; x -= 16) {
/*     */       
/*  97 */       this.sourceCount = x;
/*     */ 
/*     */       
/*     */       try {
/* 101 */         this.channels = new AlSoundChannel[this.sourceCount];
/* 102 */         this.sources = BufferUtil.newIntBuffer(this.sourceCount);
/* 103 */         AL10.alGenSources(this.sources);
/* 104 */         int j = AL10.alGetError();
/* 105 */         if (j == 0) {
/*     */           
/* 107 */           System.out.println("Generating: " + this.sourceCount + " source channels.");
/*     */           
/*     */           break;
/*     */         } 
/* 111 */       } catch (Exception exception) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     int alErrorCode = AL10.alGetError();
/* 118 */     if (alErrorCode != 0) {
/* 119 */       throw new IllegalStateException("Failed to start sounds at alGenSources - error code: " + alErrorCode + " - " + 
/* 120 */           AL10.alGetString(alErrorCode));
/*     */     }
/* 122 */     for (int i = 0; i < this.sourceCount; i++) {
/*     */       
/* 124 */       int source = this.sources.get(i);
/* 125 */       if (i == CHANNEL_MUSIC) {
/* 126 */         this.channels[i] = new AlMusicSoundChannel(source, i);
/* 127 */       } else if (i == CHANNEL_BUZZ_LEFT) {
/* 128 */         this.channels[i] = new AlBuzzChannel(source, i);
/* 129 */       } else if (i == CHANNEL_BUZZ_RIGHT) {
/* 130 */         this.channels[i] = new AlBuzzChannel(source, i);
/* 131 */       } else if (i <= CHANNEL_AMBIENT_4) {
/* 132 */         this.channels[i] = new AlAmbientSoundChannel(source, i);
/* 133 */       } else if (i == CHANNEL_WEATHER_LEFT) {
/* 134 */         this.channels[i] = new AlWeatherSoundChannel(source, i);
/* 135 */       } else if (i == CHANNEL_WEATHER_RIGHT) {
/* 136 */         this.channels[i] = new AlWeatherSoundChannel(source, i);
/* 137 */       } else if (i == 9) {
/* 138 */         this.channels[i] = new AlPersonalSoundChannel(source, i);
/* 139 */       } else if (i == 10) {
/* 140 */         this.channels[i] = new AlPersonalSoundChannel(source, i);
/*     */       } else {
/* 142 */         this.channels[i] = new AlSoundChannel(source, i);
/*     */       } 
/*     */     } 
/* 145 */     alErrorCode = AL10.alGetError();
/* 146 */     if (alErrorCode != 0)
/* 147 */       throw new IllegalStateException("Failed to start sounds at create AlSoundChannel - error code: " + alErrorCode + " - " + 
/* 148 */           AL10.alGetString(alErrorCode)); 
/* 149 */     this.isShutDown = false;
/*     */     
/* 151 */     this.dopplerEnabled = Options.soundDoppler.value();
/* 152 */     AL10.alDopplerFactor(this.dopplerEnabled ? 1.0F : 0.0F);
/*     */     
/* 154 */     Runtime.getRuntime().addShutdownHook(new Thread("Wurm AlSoundEngine Shutdown Thread")
/*     */         {
/*     */ 
/*     */           
/*     */           public void run()
/*     */           {
/* 160 */             if (Options.USE_DEV_DEBUG && AlSoundEngine.logger.isLoggable(Level.FINER))
/* 161 */               AlSoundEngine.logger.entering(AlSoundEngine.CLASS_NAME, "run"); 
/* 162 */             AlSoundEngine.this.shutDown();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setListener(SoundListener newSoundListener) {
/* 170 */     this.soundListener = newSoundListener;
/*     */     
/* 172 */     this.masterGain = Options.soundAlGain.value() / 10.0F;
/*     */     
/* 174 */     if (!this.openALVersion.equals("0.0.8")) {
/* 175 */       AL10.alListenerf(4106, this.masterGain);
/*     */     } else {
/* 177 */       System.out.println("Volume control unsupported on listeners in OpenAL" + this.openALVersion);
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
/*     */   public void setReferenceDistance(float distance) {
/* 189 */     for (int i = 0; i < this.sourceCount; i++)
/*     */     {
/* 191 */       this.channels[i].setReferenceDistance(distance);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void shutDown() {
/* 198 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 199 */       logger.entering(CLASS_NAME, "shutDown");
/*     */     }
/* 201 */     if (this.isShutDown) {
/*     */       
/* 203 */       System.out.println("WARNING: OpenAL was already stopped.");
/*     */       
/*     */       return;
/*     */     } 
/* 207 */     stopThreads();
/*     */     
/* 209 */     System.out.println("Shutting down OpenAL subsystem.");
/*     */     
/* 211 */     for (int i = 0; i < this.sourceCount; i++)
/*     */     {
/* 213 */       this.channels[i].stop();
/*     */     }
/*     */     
/* 216 */     AL10.alDeleteSources(this.sources);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     AL.destroy();
/* 224 */     this.isShutDown = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AlSample createSample(ResourceUrl url) {
/* 230 */     if (url == null)
/* 231 */       throw new IllegalStateException("Null url"); 
/* 232 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 233 */       logger.entering(CLASS_NAME, "loadSample", url);
/*     */     }
/* 235 */     if (this.isShutDown) {
/* 236 */       throw new IllegalStateException("Cannot load sample. Sound System is shut down.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 248 */       AlSample sample = new AlSample(url, getSoundCache());
/*     */       
/* 250 */       return sample;
/*     */     }
/* 252 */     catch (IOException e) {
/*     */       
/* 254 */       System.err.println("OpenAL has a problem, " + e + ", loading sample from " + url);
/* 255 */       e.printStackTrace();
/*     */       
/* 257 */       throw new IllegalStateException("Unable to handle exception for failing to load sample");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private AlSoundChannel findFreeChannel(float priority) {
/* 263 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINEST)) {
/* 264 */       logger.entering(CLASS_NAME, "findFreeChannel", Float.valueOf(priority));
/*     */     }
/* 266 */     AlSoundChannel lowestPriorityChannel = null;
/* 267 */     float lowestPriority = priority;
/*     */     
/* 269 */     for (int i = 12; i < this.channels.length; i++) {
/*     */       
/* 271 */       if (!this.channels[i].isPlaying()) {
/* 272 */         return this.channels[i];
/*     */       }
/* 274 */       if (this.channels[i].getPriority() < lowestPriority) {
/*     */ 
/*     */ 
/*     */         
/* 278 */         lowestPriority = this.channels[i].getPriority();
/* 279 */         lowestPriorityChannel = this.channels[i];
/*     */       } 
/*     */     } 
/*     */     
/* 283 */     return lowestPriorityChannel;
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
/*     */ 
/*     */   
/*     */   public void play(AlSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal, boolean looping) {
/* 302 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 303 */       logger.entering(CLASS_NAME, "play", sample.toString() + " Vol=" + volume + "; prio=" + priority + "; rate=" + rate);
/*     */     }
/* 305 */     if (this.isShutDown) {
/* 306 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down.");
/*     */     }
/* 308 */     AlSoundChannel channel = findFreeChannel(priority);
/*     */     
/* 310 */     if (channel != null) {
/*     */       
/* 312 */       channel.play(sample, soundSource, volume, priority, isPersonal);
/* 313 */       if (looping) {
/* 314 */         channel.setLooping(true);
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 324 */       sample.cleanup();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playMusic(AlSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal) {
/* 332 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 333 */       logger.entering(CLASS_NAME, "play", sample.toString() + " Vol=" + volume + "; prio=" + priority + "; rate=" + rate);
/*     */     }
/* 335 */     if (this.isShutDown) {
/* 336 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down.");
/*     */     }
/* 338 */     if (CHANNEL_MUSIC != -1) {
/*     */       
/* 340 */       AlSoundChannel channel = this.channels[CHANNEL_MUSIC];
/* 341 */       channel.play(sample, soundSource, volume, priority, isPersonal);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFootstep(AlSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal, boolean loop, int channel) {
/* 349 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 350 */       logger.entering(CLASS_NAME, "play", sample.toString() + " Vol=" + volume + "; prio=" + priority + "; rate=" + rate);
/*     */     }
/* 352 */     if (this.isShutDown) {
/* 353 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down.");
/*     */     }
/*     */ 
/*     */     
/* 357 */     if (this.channels[11] != null) {
/*     */       
/* 359 */       this.channels[11].play(sample, soundSource, volume, priority, isPersonal);
/* 360 */       this.channels[11].setLooping(loop);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzLeft(AlSample sample) {
/* 368 */     if (this.isShutDown)
/* 369 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down."); 
/* 370 */     if (CHANNEL_BUZZ_LEFT > -1)
/*     */     {
/* 372 */       if (this.channels[CHANNEL_BUZZ_LEFT] != null) {
/*     */         
/* 374 */         float xRot = playerPosition.getX(1.0F);
/* 375 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -100.0F;
/* 376 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 377 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 0.0F);
/*     */ 
/*     */         
/* 380 */         this.channels[CHANNEL_BUZZ_LEFT].play(sample, (SoundSource)soso, buzzLevel, 1.0F, true);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzRight(AlSample sample) {
/* 388 */     if (this.isShutDown)
/* 389 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down."); 
/* 390 */     if (CHANNEL_BUZZ_RIGHT > -1)
/*     */     {
/* 392 */       if (this.channels[CHANNEL_BUZZ_RIGHT] != null) {
/*     */         
/* 394 */         float xRot = playerPosition.getX(1.0F);
/* 395 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 100.0F;
/* 396 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 397 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 0.0F);
/*     */         
/* 399 */         this.channels[CHANNEL_BUZZ_RIGHT].play(sample, (SoundSource)soso, buzzLevel, 1.0F, true);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalLeft(AlSample sample, float volume) {
/* 407 */     if (this.isShutDown) {
/* 408 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down.");
/*     */     }
/*     */     
/* 411 */     if (this.channels[9] != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 418 */       this.channels[9].play(sample, playerPosition, volume, 1.0F, true);
/* 419 */       this.channels[9].setLooping(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalRight(AlSample sample, float volume) {
/* 427 */     if (this.isShutDown) {
/* 428 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down.");
/*     */     }
/*     */     
/* 431 */     if (this.channels[10] != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 437 */       this.channels[10].play(sample, playerPosition, volume, 1.0F, true);
/* 438 */       this.channels[10].setLooping(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopPersonalSounds() {
/* 447 */     this.channels[10].stop();
/*     */     
/* 449 */     this.channels[9].stop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherLeft(AlSample sample, float volume) {
/* 455 */     if (this.isShutDown)
/* 456 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down."); 
/* 457 */     if (CHANNEL_WEATHER_LEFT > 0)
/*     */     {
/* 459 */       if (this.channels[CHANNEL_WEATHER_LEFT] != null && !this.channels[CHANNEL_WEATHER_LEFT].isPlaying()) {
/*     */         
/* 461 */         float xRot = playerPosition.getX(1.0F);
/* 462 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -15.0F;
/* 463 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 464 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 0.0F);
/*     */         
/* 466 */         sample.startFadeIn(2000L);
/* 467 */         this.channels[CHANNEL_WEATHER_LEFT].play(sample, (SoundSource)soso, volume, 1.0F, true);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherRight(AlSample sample, float volume) {
/* 475 */     if (this.isShutDown)
/* 476 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down."); 
/* 477 */     if (CHANNEL_WEATHER_RIGHT > 0)
/*     */     {
/* 479 */       if (this.channels[CHANNEL_WEATHER_RIGHT] != null && !this.channels[CHANNEL_WEATHER_RIGHT].isPlaying()) {
/*     */         
/* 481 */         float xRot = playerPosition.getX(1.0F);
/* 482 */         float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 15.0F;
/* 483 */         float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/* 484 */         OffsetSoundSource soso = new OffsetSoundSource(playerPosition, xPosMod, yPosMod, 0.0F);
/* 485 */         sample.startFadeIn(2000L);
/* 486 */         this.channels[CHANNEL_WEATHER_RIGHT].play(sample, (SoundSource)soso, volume, 1.0F, false);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playTimeOfDay(AlSample sample, SoundSource soundSource, int channelNum, float volume) {
/* 494 */     if (this.isShutDown)
/* 495 */       throw new IllegalStateException("Cannot play sound. Sound System is shut down."); 
/* 496 */     if (this.ambientSounds && channelNum > 0) {
/*     */       
/* 498 */       AlAmbientSoundChannel channel = (AlAmbientSoundChannel)this.channels[channelNum];
/* 499 */       if (channel != null) {
/*     */         
/* 501 */         channel.play(sample, soundSource, volume, 1.0F, false);
/* 502 */         sample.startFadeIn(2000L);
/* 503 */         channel.setLooping(true);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clientTick(float alpha) {
/* 511 */     if (this.isShutDown) {
/* 512 */       throw new IllegalStateException("Cannot clientTick. Sound System is shut down.");
/*     */     }
/* 514 */     if (this.soundListener != null) {
/*     */       
/* 516 */       float gain = Options.soundAlGain.value() / 10.0F;
/*     */       
/* 518 */       if (gain != this.masterGain && !this.openALVersion.equals("0.0.8")) {
/*     */         
/* 520 */         this.masterGain = gain;
/* 521 */         AL10.alListenerf(4106, this.masterGain);
/*     */       } 
/*     */       
/* 524 */       if (Options.soundDoppler.value() != this.dopplerEnabled) {
/*     */         
/* 526 */         this.dopplerEnabled = Options.soundDoppler.value();
/* 527 */         AL10.alDopplerFactor(this.dopplerEnabled ? 1.0F : 0.0F);
/*     */       } 
/*     */       
/* 530 */       updateListenerPosAndVel(alpha);
/*     */     } 
/*     */     
/* 533 */     for (int i = 0; i < this.channels.length; i++)
/*     */     {
/* 535 */       this.channels[i].clientTick(alpha);
/*     */     }
/* 537 */     checkPlayLoadedSamples();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playCreatureMoved(float modelHeight, String creatureName, final float posx, final float posy, final float posh, final boolean self, float walkSpeed, int layer, int counter, MovementSound.MovementType movementType, BridgeConstants.BridgeMaterial bridgeMaterial, MovementSound.MovementSwim swim) {
/* 544 */     if (playFootsteps) {
/*     */       
/* 546 */       this.secondsSinceLastMove = 1;
/* 547 */       Tiles.Tile type = Tiles.Tile.TILE_CAVE;
/* 548 */       if (layer == 0) {
/* 549 */         type = AmbientSound.getSurfaceTerrainProvider().getTileType((int)posx >> 2, (int)posy >> 2);
/*     */       }
/* 551 */       if (type != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 556 */         final String moveName = MovementSound.getMovementSound(counter, posh, modelHeight, walkSpeed, type.id, movementType, bridgeMaterial, swim);
/*     */         
/* 558 */         if (moveName.length() > 0)
/*     */         {
/* 560 */           if (Math.abs(this.soundListener.getX(1.0F) - posx) < 18.0F && Math.abs(this.soundListener.getY(1.0F) - posy) < 18.0F) {
/*     */             
/* 562 */             boolean play = true;
/* 563 */             boolean startSwimming = false;
/*     */             
/* 565 */             if (moveName.equals("sound.7.1.006.0020.001")) {
/*     */               
/* 567 */               if (self && !this.isSwimming) {
/* 568 */                 startSwimming = true;
/* 569 */               } else if (self && this.swimspeed != 2) {
/* 570 */                 startSwimming = true;
/*     */               } else {
/* 572 */                 play = false;
/* 573 */               }  this.swimspeed = 2;
/*     */             }
/* 575 */             else if (moveName.equals("sound.7.1.006.0021.001")) {
/*     */               
/* 577 */               if (self && !this.isSwimming) {
/* 578 */                 startSwimming = true;
/* 579 */               } else if (self && this.swimspeed != 1) {
/* 580 */                 startSwimming = true;
/*     */               } else {
/* 582 */                 play = false;
/* 583 */               }  this.swimspeed = 1;
/*     */             }
/* 585 */             else if (moveName.equals("sound.7.1.006.0022.001")) {
/*     */               
/* 587 */               if (self && !this.isSwimming) {
/* 588 */                 startSwimming = true;
/* 589 */               } else if (self && this.swimspeed != 0) {
/* 590 */                 startSwimming = true;
/*     */               } else {
/* 592 */                 play = false;
/* 593 */               }  this.swimspeed = 0;
/*     */             }
/*     */             else {
/*     */               
/* 597 */               this.swimspeed = -1;
/* 598 */               this.isSwimming = false;
/*     */             } 
/*     */             
/* 601 */             if (play) {
/*     */               
/* 603 */               this.lastMoveName = moveName;
/* 604 */               if (self && startSwimming) {
/* 605 */                 this.isSwimming = true;
/*     */               }
/* 607 */               final boolean startSwim = startSwimming;
/*     */               
/* 609 */               Runnable playSound = new Runnable()
/*     */                 {
/*     */                   public void run()
/*     */                   {
/*     */                     SoundPlayerInstruction<AlSample> spi;
/* 614 */                     AlSample sample = AlSoundEngine.this.createSample(
/* 615 */                         WurmClientBase.getResourceManager().getResource(moveName));
/* 616 */                     FixedSoundSource fixedSoundSource = new FixedSoundSource(posx, posy, Math.max(0.0F, posh - 1.6F));
/*     */ 
/*     */                     
/* 619 */                     if (self) {
/*     */                       
/* 621 */                       spi = new SoundPlayerInstruction(sample, 0.1F * SoundEngine.footstepsLevel, 5.0F, 1.0F, SoundPlayerInstruction.SoundType.FOOTSTEP, (SoundSource)fixedSoundSource, 11, startSwim, true);
/*     */                     
/*     */                     }
/*     */                     else {
/*     */ 
/*     */                       
/* 627 */                       spi = new SoundPlayerInstruction(sample, 0.1F * SoundEngine.footstepsLevel, 5.0F, 1.0F, SoundPlayerInstruction.SoundType.EVENT, (SoundSource)fixedSoundSource, 0, startSwim, self);
/*     */                     } 
/*     */ 
/*     */ 
/*     */                     
/* 632 */                     AlSoundEngine.this.addSoundPlayerInstruction(spi);
/*     */                   }
/*     */                 };
/* 635 */               prepareInstruction(playSound, SoundEngine.ExpectedSoundSize.SMALL);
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
/*     */   private void updateListenerPosAndVel(float alpha) {
/* 647 */     float[] newPos = new float[3];
/* 648 */     newPos[0] = this.soundListener.getX(alpha) - this.xOffs;
/* 649 */     newPos[1] = this.soundListener.getH(alpha) - this.hOffs;
/* 650 */     newPos[2] = this.soundListener.getY(alpha) - this.yOffs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 658 */     if (this.pos[0] != newPos[0] || this.pos[1] != newPos[1] || this.pos[2] != newPos[2]) {
/*     */       
/* 660 */       this.pos[0] = newPos[0];
/* 661 */       this.pos[1] = newPos[1];
/* 662 */       this.pos[2] = newPos[2];
/* 663 */       AL10.alListener3f(4100, this.pos[0], this.pos[1], this.pos[2]);
/*     */     } 
/*     */ 
/*     */     
/* 667 */     float[] newVel = new float[3];
/* 668 */     newVel[0] = this.soundListener.getXDelta(alpha);
/* 669 */     newVel[1] = this.soundListener.getHDelta(alpha);
/* 670 */     newVel[2] = this.soundListener.getYDelta(alpha);
/*     */     
/* 672 */     if (this.vel[0] != newVel[0] || this.vel[1] != newVel[1] || this.vel[2] != newVel[2]) {
/*     */       
/* 674 */       this.vel[0] = newVel[0];
/* 675 */       this.vel[1] = newVel[1];
/* 676 */       this.vel[2] = newVel[2];
/* 677 */       AL10.alListener3f(4102, this.vel[0] * 24.0F, this.vel[1] * 24.0F, this.vel[2] * 24.0F);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 683 */     float newYRot = this.soundListener.getYRot(alpha);
/*     */     
/* 685 */     if (this.yRot != newYRot) {
/*     */ 
/*     */ 
/*     */       
/* 689 */       this.yRot = newYRot;
/* 690 */       float xPosMod = (float)Math.sin((this.yRot * 0.017453292F));
/* 691 */       float yPosMod = -((float)Math.cos((this.yRot * 0.017453292F)));
/*     */       
/* 693 */       this.orient[0] = xPosMod;
/* 694 */       this.orient[1] = 0.0F;
/* 695 */       this.orient[2] = yPosMod;
/*     */       
/* 697 */       this.orient[3] = 0.0F;
/* 698 */       this.orient[4] = 1.0F;
/* 699 */       this.orient[5] = 0.0F;
/*     */       
/* 701 */       this.orientBuffer.clear();
/* 702 */       this.orientBuffer.put(this.orient);
/* 703 */       this.orientBuffer.rewind().limit(6);
/*     */       
/* 705 */       AL10.alListener(4111, this.orientBuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/* 712 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 714 */       logger.entering(CLASS_NAME, "finalize");
/*     */     }
/* 716 */     shutDown();
/* 717 */     super.finalize();
/*     */   }
/*     */ 
/*     */   
/*     */   void setxOffs(float aXOffs) {
/* 722 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 723 */       logger.entering(CLASS_NAME, "setxOffs", Float.valueOf(aXOffs));
/*     */     }
/* 725 */     this.xOffs = aXOffs;
/*     */   }
/*     */ 
/*     */   
/*     */   void setyOffs(float aYOffs) {
/* 730 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/* 731 */       logger.entering(CLASS_NAME, "setyOffs", Float.valueOf(aYOffs)); 
/* 732 */     this.yOffs = aYOffs;
/*     */   }
/*     */ 
/*     */   
/*     */   void sethOffs(float aHOffs) {
/* 737 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/* 738 */       logger.entering(CLASS_NAME, "sethOffs", Float.valueOf(aHOffs)); 
/* 739 */     this.hOffs = aHOffs;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AlSample getSample(int channel) {
/* 745 */     if (channel >= 0)
/*     */     {
/* 747 */       if (this.channels[channel] != null)
/* 748 */         return this.channels[channel].getSample(); 
/*     */     }
/* 750 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mayPlayWeather() {
/* 756 */     return (CHANNEL_WEATHER_LEFT > 0 && this.channels[CHANNEL_WEATHER_LEFT] != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mayStartTerrainSample() {
/* 767 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean fadeOutMusic() {
/* 773 */     boolean foundMusic = false;
/*     */     
/* 775 */     for (AlSoundChannel channel : this.channels) {
/*     */       
/* 777 */       if (channel != null && channel.isPlaying()) {
/*     */         
/* 779 */         AlSample sample = channel.getSample();
/* 780 */         if (sample != null && sample.isMusic()) {
/*     */           
/* 782 */           sample.startFadeOut(15000L);
/* 783 */           foundMusic = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 788 */     return foundMusic;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlSoundEngine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */