/*     */ package com.wurmonline.client.sound;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.sound.formats.OggData;
/*     */ import com.wurmonline.client.sound.formats.SoundData;
/*     */ import com.wurmonline.client.sound.formats.WavData;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ScheduledExecutorService;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.concurrent.TimeUnit;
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
/*     */ public class SoundCache
/*     */ {
/*     */   private static final int UNLOAD_EARLY_THRESHOLD = 100000;
/*     */   private static final int CACHED_THRESHOLD = 1000000;
/*     */   private static final int UNLOAD_TIME_SMALLSOUND = 300;
/*     */   private static final int UNLOAD_TIME_LARGESOUND = 120;
/*     */   private static final int SOUND_PURGE_INTERVAL = 30;
/*     */   private static final int STARTUP_DELAY = 30;
/*  48 */   private ScheduledExecutorService schedulerService = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final class SoundThreadFactory
/*     */     implements ThreadFactory
/*     */   {
/*     */     public Thread newThread(Runnable r) {
/*  60 */       Thread t = new Thread(r);
/*  61 */       t.setPriority(1);
/*  62 */       t.setName("Sound Unloader");
/*  63 */       t.setDaemon(true);
/*  64 */       return t;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*  69 */   private Map<ResourceUrl, SoundData> loadedSounds = new ConcurrentHashMap<>();
/*     */ 
/*     */   
/*  72 */   private Map<ResourceUrl, Long> usedSounds = new ConcurrentHashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public SoundCache() {
/*  77 */     purgeOldSamples();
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
/*     */   public final SoundData getSoundData(ResourceUrl url) throws IOException {
/*  91 */     SoundData soundData = this.loadedSounds.get(url);
/*     */     
/*  93 */     if (soundData == null) {
/*     */       WavData wavData;
/*  95 */       InputStream in = url.openStream();
/*  96 */       if (in == null) {
/*     */         
/*  98 */         GameCrashedException.warn("No stream found for " + url);
/*  99 */         throw new IOException("No stream found for " + url);
/*     */       } 
/*     */       
/* 102 */       boolean isOgg = url.getFilePath().endsWith(".ogg");
/* 103 */       if (isOgg) {
/*     */         
/* 105 */         OggData oggData = OggData.create(in, url.getFilePath());
/*     */       }
/*     */       else {
/*     */         
/* 109 */         wavData = WavData.create(in);
/*     */       } 
/*     */       
/* 112 */       if (wavData != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 117 */         if (Options.cacheSounds.value() && wavData.getData().capacity() < 1000000)
/*     */         {
/*     */           
/* 120 */           this.loadedSounds.put(url, wavData);
/*     */           
/* 122 */           this.usedSounds.put(url, Long.valueOf(System.currentTimeMillis()));
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */         
/* 135 */         System.out.println("Error decoding sound " + url.toString());
/*     */         
/* 137 */         soundData = getSoundData(WurmClientBase.getResourceManager().getResource("sound"));
/*     */       } 
/*     */       
/* 140 */       in.close();
/* 141 */       in = null;
/*     */     }
/* 143 */     else if (Options.cacheSounds.value()) {
/*     */ 
/*     */       
/* 146 */       this.usedSounds.put(url, Long.valueOf(System.currentTimeMillis()));
/*     */     } 
/*     */     
/* 149 */     return soundData;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Map<ResourceUrl, SoundData> getLoadedSounds() {
/* 160 */     return this.loadedSounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Map<ResourceUrl, Long> getUsedSounds() {
/* 171 */     return this.usedSounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void purgeOldSamples() {
/* 180 */     this.schedulerService = Executors.newScheduledThreadPool(1, new SoundThreadFactory());
/* 181 */     this.schedulerService.scheduleAtFixedRate(new Runnable()
/*     */         {
/*     */ 
/*     */           
/*     */           public void run()
/*     */           {
/* 187 */             long now = System.currentTimeMillis();
/* 188 */             List<ResourceUrl> unusedSoundResourceUrls = new ArrayList<>();
/*     */ 
/*     */ 
/*     */             
/* 192 */             for (Map.Entry<ResourceUrl, Long> sound : SoundCache.this.getUsedSounds().entrySet()) {
/*     */               
/* 194 */               int elapsedTime = (int)(now - ((Long)sound.getValue()).longValue());
/* 195 */               if (elapsedTime > 120000) {
/*     */                 
/* 197 */                 SoundData unusedSound = SoundCache.this.getLoadedSounds().get(sound.getKey());
/* 198 */                 int size = unusedSound.getData().capacity();
/*     */ 
/*     */ 
/*     */                 
/* 202 */                 if (size > 100000 || elapsedTime > 300000) {
/*     */                   
/* 204 */                   ResourceUrl key = sound.getKey();
/*     */                   
/* 206 */                   SoundCache.this.getLoadedSounds().remove(key);
/* 207 */                   unusedSoundResourceUrls.add(key);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 216 */                   unusedSound.clear();
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 222 */             for (ResourceUrl unusedSoundResUrl : unusedSoundResourceUrls)
/*     */             {
/* 224 */               SoundCache.this.getUsedSounds().remove(unusedSoundResUrl);
/*     */             }
/*     */           }
/*     */         },  30L, 30L, TimeUnit.SECONDS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void stopThreads() {
/* 236 */     this.schedulerService.shutdown();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\SoundCache.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */