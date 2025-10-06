/*     */ package org.newdawn.slick.openal;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.security.AccessController;
/*     */ import java.security.PrivilegedAction;
/*     */ import java.util.HashMap;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.Sys;
/*     */ import org.lwjgl.openal.AL;
/*     */ import org.lwjgl.openal.AL10;
/*     */ import org.lwjgl.openal.OpenALException;
/*     */ import org.newdawn.slick.util.Log;
/*     */ import org.newdawn.slick.util.ResourceLoader;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SoundStore
/*     */ {
/*  29 */   private static SoundStore store = new SoundStore();
/*     */ 
/*     */   
/*     */   private boolean sounds;
/*     */   
/*     */   private boolean music;
/*     */   
/*     */   private boolean soundWorks;
/*     */   
/*     */   private int sourceCount;
/*     */   
/*  40 */   private HashMap loaded = new HashMap();
/*     */   
/*  42 */   private int currentMusic = -1;
/*     */ 
/*     */   
/*     */   private IntBuffer sources;
/*     */   
/*     */   private int nextSource;
/*     */   
/*     */   private boolean inited = false;
/*     */   
/*     */   private MODSound mod;
/*     */   
/*     */   private OpenALStreamPlayer stream;
/*     */   
/*  55 */   private float musicVolume = 1.0F;
/*     */   
/*  57 */   private float soundVolume = 1.0F;
/*     */   
/*  59 */   private float lastMusicGain = 1.0F;
/*     */ 
/*     */   
/*     */   private boolean paused;
/*     */ 
/*     */   
/*     */   private boolean deferred;
/*     */   
/*  67 */   private FloatBuffer sourceVel = BufferUtils.createFloatBuffer(3).put(new float[] { 0.0F, 0.0F, 0.0F });
/*     */   
/*  69 */   private FloatBuffer sourcePos = BufferUtils.createFloatBuffer(3);
/*     */ 
/*     */   
/*  72 */   private int maxSources = 64;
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
/*     */   public void clear() {
/*  84 */     store = new SoundStore();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDeferredLoading(boolean deferred) {
/*  94 */     this.deferred = deferred;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDeferredLoading() {
/* 103 */     return this.deferred;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMusicOn(boolean music) {
/* 112 */     if (this.soundWorks) {
/* 113 */       this.music = music;
/* 114 */       if (music) {
/* 115 */         restartLoop();
/* 116 */         setMusicVolume(this.musicVolume);
/*     */       } else {
/* 118 */         pauseLoop();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMusicOn() {
/* 129 */     return this.music;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMusicVolume(float volume) {
/* 138 */     if (volume < 0.0F) {
/* 139 */       volume = 0.0F;
/*     */     }
/* 141 */     this.musicVolume = volume;
/*     */     
/* 143 */     if (this.soundWorks) {
/* 144 */       if (volume == 0.0F) {
/* 145 */         volume = 0.001F;
/*     */       }
/* 147 */       AL10.alSourcef(this.sources.get(0), 4106, this.lastMusicGain * volume);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCurrentMusicVolume(float volume) {
/* 157 */     if (volume < 0.0F) {
/* 158 */       volume = 0.0F;
/*     */     }
/* 160 */     if (volume > 1.0F)
/* 161 */       volume = 1.0F; 
/* 162 */     this.lastMusicGain = volume;
/* 163 */     if (this.soundWorks) {
/* 164 */       if (volume == 0.0F) {
/* 165 */         volume = 0.001F;
/*     */       }
/* 167 */       AL10.alSourcef(this.sources.get(0), 4106, this.lastMusicGain * this.musicVolume);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSoundVolume(float volume) {
/* 177 */     if (volume < 0.0F) {
/* 178 */       volume = 0.0F;
/*     */     }
/* 180 */     this.soundVolume = volume;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean soundWorks() {
/* 189 */     return this.soundWorks;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean musicOn() {
/* 198 */     return this.music;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getSoundVolume() {
/* 207 */     return this.soundVolume;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMusicVolume() {
/* 216 */     return this.musicVolume;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSource(int index) {
/* 226 */     if (index < 0) {
/* 227 */       return -1;
/*     */     }
/* 229 */     return this.sources.get(index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSoundsOn(boolean sounds) {
/* 238 */     if (this.soundWorks) {
/* 239 */       this.sounds = sounds;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean soundsOn() {
/* 249 */     return this.sounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxSources(int max) {
/* 259 */     this.maxSources = max;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/* 267 */     if (this.inited) {
/*     */       return;
/*     */     }
/* 270 */     Log.info("Initialising sounds..");
/* 271 */     this.inited = true;
/*     */     
/* 273 */     AccessController.doPrivileged(new PrivilegedAction() {
/*     */           public Object run() {
/*     */             try {
/* 276 */               AL.create();
/* 277 */               SoundStore.this.soundWorks = true;
/* 278 */               SoundStore.this.sounds = true;
/* 279 */               SoundStore.this.music = true;
/* 280 */               Log.info("- Sound works");
/* 281 */             } catch (Exception e) {
/* 282 */               Log.error("Sound initialisation failure.");
/* 283 */               Log.error(e);
/* 284 */               SoundStore.this.soundWorks = false;
/* 285 */               SoundStore.this.sounds = false;
/* 286 */               SoundStore.this.music = false;
/*     */             } 
/*     */             
/* 289 */             return null;
/*     */           } private final SoundStore this$0;
/*     */         });
/* 292 */     if (this.soundWorks) {
/* 293 */       this.sourceCount = 0;
/* 294 */       this.sources = BufferUtils.createIntBuffer(this.maxSources);
/* 295 */       while (AL10.alGetError() == 0) {
/* 296 */         IntBuffer temp = BufferUtils.createIntBuffer(1);
/*     */         
/*     */         try {
/* 299 */           AL10.alGenSources(temp);
/*     */           
/* 301 */           if (AL10.alGetError() == 0) {
/* 302 */             this.sourceCount++;
/* 303 */             this.sources.put(temp.get(0));
/* 304 */             if (this.sourceCount > this.maxSources - 1) {
/*     */               break;
/*     */             }
/*     */           } 
/* 308 */         } catch (OpenALException e) {
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/* 313 */       Log.info("- " + this.sourceCount + " OpenAL source available");
/*     */       
/* 315 */       if (AL10.alGetError() != 0) {
/* 316 */         this.sounds = false;
/* 317 */         this.music = false;
/* 318 */         this.soundWorks = false;
/* 319 */         Log.error("- AL init failed");
/*     */       } else {
/* 321 */         FloatBuffer listenerOri = BufferUtils.createFloatBuffer(6).put(new float[] { 0.0F, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F });
/*     */         
/* 323 */         FloatBuffer listenerVel = BufferUtils.createFloatBuffer(3).put(new float[] { 0.0F, 0.0F, 0.0F });
/*     */         
/* 325 */         FloatBuffer listenerPos = BufferUtils.createFloatBuffer(3).put(new float[] { 0.0F, 0.0F, 0.0F });
/*     */         
/* 327 */         listenerPos.flip();
/* 328 */         listenerVel.flip();
/* 329 */         listenerOri.flip();
/* 330 */         AL10.alListener(4100, listenerPos);
/* 331 */         AL10.alListener(4102, listenerVel);
/* 332 */         AL10.alListener(4111, listenerOri);
/*     */         
/* 334 */         Log.info("- Sounds source generated");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void stopSource(int index) {
/* 345 */     AL10.alSourceStop(this.sources.get(index));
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
/*     */   int playAsSound(int buffer, float pitch, float gain, boolean loop) {
/* 359 */     return playAsSoundAt(buffer, pitch, gain, loop, 0.0F, 0.0F, 0.0F);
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
/*     */   int playAsSoundAt(int buffer, float pitch, float gain, boolean loop, float x, float y, float z) {
/* 376 */     gain *= this.soundVolume;
/* 377 */     if (gain == 0.0F) {
/* 378 */       gain = 0.001F;
/*     */     }
/* 380 */     if (this.soundWorks && 
/* 381 */       this.sounds) {
/* 382 */       int nextSource = findFreeSource();
/* 383 */       if (nextSource == -1) {
/* 384 */         return -1;
/*     */       }
/*     */       
/* 387 */       AL10.alSourceStop(this.sources.get(nextSource));
/*     */       
/* 389 */       AL10.alSourcei(this.sources.get(nextSource), 4105, buffer);
/* 390 */       AL10.alSourcef(this.sources.get(nextSource), 4099, pitch);
/* 391 */       AL10.alSourcef(this.sources.get(nextSource), 4106, gain);
/* 392 */       AL10.alSourcei(this.sources.get(nextSource), 4103, loop ? 1 : 0);
/*     */       
/* 394 */       this.sourcePos.clear();
/* 395 */       this.sourceVel.clear();
/* 396 */       this.sourceVel.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 397 */       this.sourcePos.put(new float[] { x, y, z });
/* 398 */       this.sourcePos.flip();
/* 399 */       this.sourceVel.flip();
/* 400 */       AL10.alSource(this.sources.get(nextSource), 4100, this.sourcePos);
/* 401 */       AL10.alSource(this.sources.get(nextSource), 4102, this.sourceVel);
/*     */       
/* 403 */       AL10.alSourcePlay(this.sources.get(nextSource));
/*     */       
/* 405 */       return nextSource;
/*     */     } 
/*     */ 
/*     */     
/* 409 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isPlaying(int index) {
/* 418 */     int state = AL10.alGetSourcei(this.sources.get(index), 4112);
/*     */     
/* 420 */     return (state == 4114);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int findFreeSource() {
/* 429 */     for (int i = 1; i < this.sourceCount - 1; i++) {
/* 430 */       int state = AL10.alGetSourcei(this.sources.get(i), 4112);
/*     */       
/* 432 */       if (state != 4114) {
/* 433 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 437 */     return -1;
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
/*     */   void playAsMusic(int buffer, float pitch, float gain, boolean loop) {
/* 449 */     this.lastMusicGain = gain;
/* 450 */     this.paused = false;
/*     */     
/* 452 */     gain *= this.musicVolume;
/* 453 */     if (gain == 0.0F) {
/* 454 */       gain = 0.001F;
/*     */     }
/* 456 */     setMOD(null);
/*     */     
/* 458 */     if (this.soundWorks) {
/* 459 */       if (this.currentMusic != -1) {
/* 460 */         AL10.alSourceStop(this.sources.get(0));
/*     */       }
/*     */       
/* 463 */       getMusicSource();
/*     */       
/* 465 */       AL10.alSourcei(this.sources.get(0), 4105, buffer);
/* 466 */       AL10.alSourcef(this.sources.get(0), 4099, pitch);
/* 467 */       AL10.alSourcef(this.sources.get(0), 4106, gain);
/* 468 */       AL10.alSourcei(this.sources.get(0), 4103, loop ? 1 : 0);
/*     */       
/* 470 */       this.currentMusic = this.sources.get(0);
/*     */       
/* 472 */       if (!this.music) {
/* 473 */         pauseLoop();
/*     */       } else {
/* 475 */         AL10.alSourcePlay(this.sources.get(0));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int getMusicSource() {
/* 486 */     if (AL10.alIsSource(this.sources.get(0))) {
/* 487 */       AL10.alSourceStop(this.sources.get(0));
/* 488 */       IntBuffer deleteMe = BufferUtils.createIntBuffer(1);
/* 489 */       deleteMe.put(this.sources.get(0));
/* 490 */       deleteMe.flip();
/* 491 */       AL10.alDeleteSources(deleteMe);
/*     */     } 
/*     */     
/* 494 */     IntBuffer musicChannel = BufferUtils.createIntBuffer(1);
/* 495 */     AL10.alGenSources(musicChannel);
/* 496 */     this.sources.put(0, musicChannel.get(0));
/*     */     
/* 498 */     return this.sources.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMusicPitch(float pitch) {
/* 507 */     if (this.soundWorks) {
/* 508 */       AL10.alSourcef(this.sources.get(0), 4099, pitch);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pauseLoop() {
/* 516 */     if (this.soundWorks && this.currentMusic != -1) {
/* 517 */       this.paused = true;
/* 518 */       AL10.alSourcePause(this.currentMusic);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void restartLoop() {
/* 526 */     if (this.music && this.soundWorks && this.currentMusic != -1) {
/* 527 */       this.paused = false;
/* 528 */       AL10.alSourcePlay(this.currentMusic);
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
/*     */   boolean isPlaying(OpenALStreamPlayer player) {
/* 540 */     return (this.stream == player);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getMOD(String ref) throws IOException {
/* 551 */     return getMOD(ref, ResourceLoader.getResourceAsStream(ref));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getMOD(InputStream in) throws IOException {
/* 562 */     return getMOD(in.toString(), in);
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
/*     */   public Audio getMOD(String ref, InputStream in) throws IOException {
/* 574 */     if (!this.soundWorks) {
/* 575 */       return new AudioImpl(this, 0);
/*     */     }
/* 577 */     if (!this.inited) {
/* 578 */       throw new RuntimeException("Can't load sounds until SoundStore is init(). Use the container init() method.");
/*     */     }
/* 580 */     if (this.deferred) {
/* 581 */       return new DeferredSound(ref, in, 3);
/*     */     }
/*     */     
/* 584 */     return new MODSound(this, in);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getAIF(String ref) throws IOException {
/* 595 */     return getAIF(ref, ResourceLoader.getResourceAsStream(ref));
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
/*     */   public Audio getAIF(InputStream in) throws IOException {
/* 607 */     return getAIF(in.toString(), in);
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
/*     */   public Audio getAIF(String ref, InputStream in) throws IOException {
/* 619 */     in = new BufferedInputStream(in);
/*     */     
/* 621 */     if (!this.soundWorks) {
/* 622 */       return new AudioImpl(this, 0);
/*     */     }
/* 624 */     if (!this.inited) {
/* 625 */       throw new RuntimeException("Can't load sounds until SoundStore is init(). Use the container init() method.");
/*     */     }
/* 627 */     if (this.deferred) {
/* 628 */       return new DeferredSound(ref, in, 4);
/*     */     }
/*     */     
/* 631 */     int buffer = -1;
/*     */     
/* 633 */     if (this.loaded.get(ref) != null) {
/* 634 */       buffer = ((Integer)this.loaded.get(ref)).intValue();
/*     */     } else {
/*     */       try {
/* 637 */         IntBuffer buf = BufferUtils.createIntBuffer(1);
/*     */         
/* 639 */         AiffData data = AiffData.create(in);
/* 640 */         AL10.alGenBuffers(buf);
/* 641 */         AL10.alBufferData(buf.get(0), data.format, data.data, data.samplerate);
/*     */         
/* 643 */         this.loaded.put(ref, new Integer(buf.get(0)));
/* 644 */         buffer = buf.get(0);
/* 645 */       } catch (Exception e) {
/* 646 */         Log.error(e);
/* 647 */         IOException x = new IOException("Failed to load: " + ref);
/* 648 */         x.initCause(e);
/*     */         
/* 650 */         throw x;
/*     */       } 
/*     */     } 
/*     */     
/* 654 */     if (buffer == -1) {
/* 655 */       throw new IOException("Unable to load: " + ref);
/*     */     }
/*     */     
/* 658 */     return new AudioImpl(this, buffer);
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
/*     */   public Audio getWAV(String ref) throws IOException {
/* 671 */     return getWAV(ref, ResourceLoader.getResourceAsStream(ref));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getWAV(InputStream in) throws IOException {
/* 682 */     return getWAV(in.toString(), in);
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
/*     */   public Audio getWAV(String ref, InputStream in) throws IOException {
/* 694 */     if (!this.soundWorks) {
/* 695 */       return new AudioImpl(this, 0);
/*     */     }
/* 697 */     if (!this.inited) {
/* 698 */       throw new RuntimeException("Can't load sounds until SoundStore is init(). Use the container init() method.");
/*     */     }
/* 700 */     if (this.deferred) {
/* 701 */       return new DeferredSound(ref, in, 2);
/*     */     }
/*     */     
/* 704 */     int buffer = -1;
/*     */     
/* 706 */     if (this.loaded.get(ref) != null) {
/* 707 */       buffer = ((Integer)this.loaded.get(ref)).intValue();
/*     */     } else {
/*     */       try {
/* 710 */         IntBuffer buf = BufferUtils.createIntBuffer(1);
/*     */         
/* 712 */         WaveData data = WaveData.create(in);
/* 713 */         AL10.alGenBuffers(buf);
/* 714 */         AL10.alBufferData(buf.get(0), data.format, data.data, data.samplerate);
/*     */         
/* 716 */         this.loaded.put(ref, new Integer(buf.get(0)));
/* 717 */         buffer = buf.get(0);
/* 718 */       } catch (Exception e) {
/* 719 */         Log.error(e);
/* 720 */         IOException x = new IOException("Failed to load: " + ref);
/* 721 */         x.initCause(e);
/*     */         
/* 723 */         throw x;
/*     */       } 
/*     */     } 
/*     */     
/* 727 */     if (buffer == -1) {
/* 728 */       throw new IOException("Unable to load: " + ref);
/*     */     }
/*     */     
/* 731 */     return new AudioImpl(this, buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StreamSound getOggStream(String ref) throws IOException {
/* 742 */     setMOD(null);
/* 743 */     setStream(null);
/*     */     
/* 745 */     if (this.soundWorks) {
/* 746 */       if (this.currentMusic != -1) {
/* 747 */         AL10.alSourceStop(this.sources.get(0));
/*     */       }
/*     */       
/* 750 */       getMusicSource();
/* 751 */       this.currentMusic = this.sources.get(0);
/*     */       
/* 753 */       return new StreamSound(new OpenALStreamPlayer(this.currentMusic, ref));
/*     */     } 
/*     */     
/* 756 */     return new StreamSound(new OpenALStreamPlayer(0, ref));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StreamSound getOggStream(URL ref) throws IOException {
/* 767 */     setMOD(null);
/* 768 */     setStream(null);
/*     */     
/* 770 */     if (this.soundWorks) {
/* 771 */       if (this.currentMusic != -1) {
/* 772 */         AL10.alSourceStop(this.sources.get(0));
/*     */       }
/*     */       
/* 775 */       getMusicSource();
/* 776 */       this.currentMusic = this.sources.get(0);
/*     */       
/* 778 */       return new StreamSound(new OpenALStreamPlayer(this.currentMusic, ref));
/*     */     } 
/*     */     
/* 781 */     return new StreamSound(new OpenALStreamPlayer(0, ref));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getOgg(String ref) throws IOException {
/* 792 */     return getOgg(ref, ResourceLoader.getResourceAsStream(ref));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Audio getOgg(InputStream in) throws IOException {
/* 803 */     return getOgg(in.toString(), in);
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
/*     */   public Audio getOgg(String ref, InputStream in) throws IOException {
/* 815 */     if (!this.soundWorks) {
/* 816 */       return new AudioImpl(this, 0);
/*     */     }
/* 818 */     if (!this.inited) {
/* 819 */       throw new RuntimeException("Can't load sounds until SoundStore is init(). Use the container init() method.");
/*     */     }
/* 821 */     if (this.deferred) {
/* 822 */       return new DeferredSound(ref, in, 1);
/*     */     }
/*     */     
/* 825 */     int buffer = -1;
/*     */     
/* 827 */     if (this.loaded.get(ref) != null) {
/* 828 */       buffer = ((Integer)this.loaded.get(ref)).intValue();
/*     */     } else {
/*     */       try {
/* 831 */         IntBuffer buf = BufferUtils.createIntBuffer(1);
/*     */         
/* 833 */         OggDecoder decoder = new OggDecoder();
/* 834 */         OggData ogg = decoder.getData(in);
/*     */         
/* 836 */         AL10.alGenBuffers(buf);
/* 837 */         AL10.alBufferData(buf.get(0), (ogg.channels > 1) ? 4355 : 4353, ogg.data, ogg.rate);
/*     */         
/* 839 */         this.loaded.put(ref, new Integer(buf.get(0)));
/*     */         
/* 841 */         buffer = buf.get(0);
/* 842 */       } catch (Exception e) {
/* 843 */         Log.error(e);
/* 844 */         Sys.alert("Error", "Failed to load: " + ref + " - " + e.getMessage());
/* 845 */         throw new IOException("Unable to load: " + ref);
/*     */       } 
/*     */     } 
/*     */     
/* 849 */     if (buffer == -1) {
/* 850 */       throw new IOException("Unable to load: " + ref);
/*     */     }
/*     */     
/* 853 */     return new AudioImpl(this, buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setMOD(MODSound sound) {
/* 862 */     if (!this.soundWorks) {
/*     */       return;
/*     */     }
/*     */     
/* 866 */     this.currentMusic = this.sources.get(0);
/* 867 */     stopSource(0);
/*     */     
/* 869 */     this.mod = sound;
/* 870 */     if (sound != null) {
/* 871 */       this.stream = null;
/*     */     }
/* 873 */     this.paused = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setStream(OpenALStreamPlayer stream) {
/* 882 */     if (!this.soundWorks) {
/*     */       return;
/*     */     }
/*     */     
/* 886 */     this.currentMusic = this.sources.get(0);
/* 887 */     this.stream = stream;
/* 888 */     if (stream != null) {
/* 889 */       this.mod = null;
/*     */     }
/* 891 */     this.paused = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void poll(int delta) {
/* 900 */     if (!this.soundWorks) {
/*     */       return;
/*     */     }
/* 903 */     if (this.paused) {
/*     */       return;
/*     */     }
/*     */     
/* 907 */     if (this.music) {
/* 908 */       if (this.mod != null) {
/*     */         try {
/* 910 */           this.mod.poll();
/* 911 */         } catch (OpenALException e) {
/* 912 */           Log.error("Error with OpenGL MOD Player on this this platform");
/* 913 */           Log.error((Throwable)e);
/* 914 */           this.mod = null;
/*     */         } 
/*     */       }
/* 917 */       if (this.stream != null) {
/*     */         try {
/* 919 */           this.stream.update();
/* 920 */         } catch (OpenALException e) {
/* 921 */           Log.error("Error with OpenGL Streaming Player on this this platform");
/* 922 */           Log.error((Throwable)e);
/* 923 */           this.mod = null;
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
/*     */   public boolean isMusicPlaying() {
/* 936 */     if (!this.soundWorks) {
/* 937 */       return false;
/*     */     }
/*     */     
/* 940 */     int state = AL10.alGetSourcei(this.sources.get(0), 4112);
/* 941 */     return (state == 4114 || state == 4115);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SoundStore get() {
/* 950 */     return store;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\SoundStore.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */