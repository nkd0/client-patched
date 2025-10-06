/*      */ package com.wurmonline.client.sound;
/*      */ 
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.game.TerrainChangeListener;
/*      */ import com.wurmonline.client.game.TerrainDataInformationProvider;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.cave.CaveBufferChangeListener;
/*      */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.sound.al.AlSoundEngine;
/*      */ import com.wurmonline.client.sound.silent.SilentSample;
/*      */ import com.wurmonline.client.sound.silent.SilentSoundEngine;
/*      */ import com.wurmonline.client.sound.sonar.SonarSoundEngine;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.constants.SoundNames;
/*      */ import java.util.HashSet;
/*      */ import java.util.Random;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.ConcurrentLinkedQueue;
/*      */ import java.util.concurrent.ExecutorService;
/*      */ import java.util.concurrent.Executors;
/*      */ import java.util.concurrent.ThreadFactory;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class SoundEngine<E extends Sample>
/*      */   implements SoundNames, TerrainChangeListener, CaveBufferChangeListener
/*      */ {
/*   48 */   private static final Logger logger = Logger.getLogger(SoundEngine.class.getName());
/*      */   
/*      */   protected static class SoundThreadFactory
/*      */     implements ThreadFactory {
/*   52 */     private static int count = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Thread newThread(Runnable r) {
/*   62 */       Thread t = new Thread(r);
/*   63 */       t.setPriority(3);
/*   64 */       t.setName("Sound Loader " + count++);
/*   65 */       t.setDaemon(true);
/*   66 */       return t;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*   71 */   private final ExecutorService soundLoader = Executors.newFixedThreadPool(2, new SoundThreadFactory());
/*      */ 
/*      */   
/*   74 */   private final ExecutorService largeSoundLoader = Executors.newFixedThreadPool(1, new SoundThreadFactory());
/*      */ 
/*      */   
/*      */   protected enum ExpectedSoundSize
/*      */   {
/*   79 */     SMALL, NORMAL, LARGE;
/*      */   }
/*      */   
/*      */   protected boolean isShutDown = false;
/*      */   
/*   84 */   private final ConcurrentLinkedQueue<SoundPlayerInstruction<E>> samplesToUse = new ConcurrentLinkedQueue<>();
/*      */ 
/*      */   
/*   87 */   private final SoundCache soundCache = new SoundCache();
/*      */   
/*      */   protected static final float DEGS_TO_RADS = 0.017453292F;
/*      */   
/*      */   public static final float BUZZDISTANCE = 100.0F;
/*      */   
/*      */   public static final float WEATHERDISTANCE = 15.0F;
/*      */   
/*      */   public static final float PERSONALDISTANCE = 200.0F;
/*      */   
/*      */   public static final int CHANNEL_OFF = -1;
/*      */   
/*   99 */   public static int CHANNEL_MUSIC = 0;
/*      */   
/*  101 */   public static int CHANNEL_BUZZ_LEFT = 1;
/*      */   
/*  103 */   public static int CHANNEL_BUZZ_RIGHT = 2;
/*      */   
/*  105 */   public static int CHANNEL_AMBIENT_1 = 3;
/*      */   
/*  107 */   public static int CHANNEL_AMBIENT_2 = 4;
/*      */   
/*  109 */   public static int CHANNEL_AMBIENT_3 = 5;
/*      */   
/*  111 */   public static int CHANNEL_AMBIENT_4 = 6;
/*      */   
/*  113 */   public static int CHANNEL_WEATHER_LEFT = 7;
/*      */   
/*  115 */   public static int CHANNEL_WEATHER_RIGHT = 8;
/*      */ 
/*      */   
/*      */   public static final int CHANNEL_PERSONAL_LEFT = 9;
/*      */ 
/*      */   
/*      */   public static final int CHANNEL_PERSONAL_RIGHT = 10;
/*      */ 
/*      */   
/*      */   public static final int CHANNEL_FOOTSTEPS = 11;
/*      */ 
/*      */   
/*      */   public static final int FIRST_RANDOM_CHANNEL = 12;
/*      */   
/*  129 */   protected String lastMoveName = "";
/*      */   
/*  131 */   public int secondsSinceLastMove = 0;
/*      */ 
/*      */   
/*      */   public static boolean playFootsteps = true;
/*      */   
/*  136 */   public static float buzzLevel = 1.0F;
/*      */   
/*  138 */   public static float footstepsLevel = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  143 */   public static float musicLevel = 1.0F;
/*      */ 
/*      */   
/*      */   protected static final String playerModelIdent = "human.player";
/*      */ 
/*      */   
/*      */   public static boolean playerIsInside = false;
/*      */ 
/*      */   
/*      */   protected boolean ambientSounds = true;
/*      */ 
/*      */   
/*      */   public boolean night = true;
/*      */   
/*      */   protected boolean isSwimming = false;
/*      */   
/*      */   public boolean embarked = false;
/*      */   
/*      */   public boolean movingVehicle = false;
/*      */   
/*      */   private boolean terrainChanged = false;
/*      */   
/*      */   private boolean layerChanged = false;
/*      */   
/*  167 */   static int currentLayer = 0;
/*      */   
/*  169 */   protected final Random rand = new Random();
/*      */   
/*      */   private static final int wsizemax = 8192;
/*      */   
/*      */   static final int tilesBetweenAmbients = 16;
/*      */   
/*      */   private static final int numsAmbients = 512;
/*      */   
/*  177 */   private static final AmbientSound[][] ambientsArray = new AmbientSound[512][512];
/*      */ 
/*      */   
/*      */   protected static SoundSource playerPosition;
/*      */   
/*  182 */   public double sunAngle = 0.0D;
/*      */   
/*      */   private static boolean isAmbientsInitialized = false;
/*      */   
/*  186 */   private double lastRain = 0.0D;
/*      */   
/*  188 */   private double lastWind = 0.0D;
/*      */ 
/*      */   
/*      */   private boolean toggleWeather = true;
/*      */ 
/*      */   
/*      */   private boolean toggleNight = false;
/*      */ 
/*      */   
/*      */   private static Set<AmbientSound> latestCloseAmbients;
/*      */   
/*      */   public static final int LOOPSPOT_FADE_DIST = 10;
/*      */ 
/*      */   
/*      */   public abstract void setListener(SoundListener paramSoundListener);
/*      */ 
/*      */   
/*      */   protected abstract void setReferenceDistance(float paramFloat);
/*      */ 
/*      */   
/*      */   public abstract void shutDown();
/*      */ 
/*      */   
/*      */   public abstract E createSample(ResourceUrl paramResourceUrl);
/*      */ 
/*      */   
/*      */   protected final void stopThreads() {
/*  215 */     this.soundLoader.shutdownNow();
/*  216 */     this.largeSoundLoader.shutdownNow();
/*  217 */     this.soundCache.stopThreads();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean toggleMusic() {
/*  222 */     if (CHANNEL_MUSIC == -1) {
/*  223 */       CHANNEL_MUSIC = 0;
/*      */     } else {
/*  225 */       CHANNEL_MUSIC = -1;
/*  226 */     }  return (CHANNEL_MUSIC > -1);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean toggleBuzz() {
/*  231 */     if (CHANNEL_BUZZ_LEFT == -1) {
/*      */       
/*  233 */       CHANNEL_BUZZ_LEFT = 1;
/*  234 */       CHANNEL_BUZZ_RIGHT = 2;
/*      */     }
/*      */     else {
/*      */       
/*  238 */       CHANNEL_BUZZ_LEFT = -1;
/*  239 */       CHANNEL_BUZZ_RIGHT = -1;
/*      */     } 
/*  241 */     return (CHANNEL_BUZZ_LEFT > -1);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean toggleTimeOfDay() {
/*  246 */     if (CHANNEL_AMBIENT_1 == -1) {
/*      */       
/*  248 */       CHANNEL_AMBIENT_1 = 3;
/*  249 */       CHANNEL_AMBIENT_2 = 4;
/*  250 */       CHANNEL_AMBIENT_3 = 5;
/*  251 */       CHANNEL_AMBIENT_4 = 6;
/*  252 */       this.ambientSounds = true;
/*      */     }
/*      */     else {
/*      */       
/*  256 */       CHANNEL_AMBIENT_1 = -1;
/*  257 */       CHANNEL_AMBIENT_2 = -1;
/*  258 */       CHANNEL_AMBIENT_3 = -1;
/*  259 */       CHANNEL_AMBIENT_4 = -1;
/*  260 */       this.ambientSounds = false;
/*      */     } 
/*  262 */     return (CHANNEL_AMBIENT_1 > -1);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean toggleWeather() {
/*  267 */     if (CHANNEL_WEATHER_LEFT == -1) {
/*      */       
/*  269 */       CHANNEL_WEATHER_LEFT = 7;
/*  270 */       CHANNEL_WEATHER_RIGHT = 8;
/*      */     }
/*      */     else {
/*      */       
/*  274 */       CHANNEL_WEATHER_LEFT = -1;
/*  275 */       CHANNEL_WEATHER_RIGHT = -1;
/*      */     } 
/*  277 */     return (CHANNEL_WEATHER_RIGHT > -1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void play(String resourceName, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal, boolean looping) {
/*  283 */     if (!Options.playCombat.value() && (resourceName.startsWith("sound.combat") || resourceName.startsWith("sound.arrow"))) {
/*      */       return;
/*      */     }
/*  286 */     if (!Options.playEmotes.value() && resourceName.startsWith("sound.emote")) {
/*      */       return;
/*      */     }
/*  289 */     if (!Options.playWork.value() && (resourceName.startsWith("sound.work") || resourceName.startsWith("sound.liquid"))) {
/*      */       return;
/*      */     }
/*  292 */     if (!Options.playDoor.value() && resourceName.startsWith("sound.door")) {
/*      */       return;
/*      */     }
/*  295 */     play(WurmClientBase.getResourceManager().getResource(resourceName), soundSource, volume, priority, rate, isPersonal, looping);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void play(final ResourceUrl resourceUrl, final SoundSource soundSource, final float volume, final float priority, final float rate, final boolean isPersonal, final boolean looping) {
/*  303 */     Runnable playSound = new Runnable()
/*      */       {
/*      */         
/*      */         public void run()
/*      */         {
/*  308 */           E sample = SoundEngine.this.createSample(resourceUrl);
/*  309 */           SoundPlayerInstruction<E> spi = new SoundPlayerInstruction<>(sample, volume, priority, rate, SoundPlayerInstruction.SoundType.EVENT, soundSource, looping, isPersonal);
/*      */           
/*  311 */           SoundEngine.this.addSoundPlayerInstruction(spi);
/*      */         }
/*      */       };
/*      */     
/*  315 */     prepareInstruction(playSound, ExpectedSoundSize.NORMAL);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setPersonalSoundSource(SoundSource _playerPosition) {
/*  320 */     playerPosition = _playerPosition;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void playMusic(final String resourceName, final SoundSource soundSource, final float volume, final float priority, final float rate) {
/*  336 */     if (!Options.playMusic.value()) {
/*      */       return;
/*      */     }
/*  339 */     Runnable playSound = new Runnable()
/*      */       {
/*      */         
/*      */         public void run()
/*      */         {
/*  344 */           E sample = SoundEngine.this.createSample(WurmClientBase.getResourceManager().getResource(resourceName));
/*  345 */           SoundPlayerInstruction<E> spi = new SoundPlayerInstruction<>(sample, volume * SoundEngine.musicLevel, priority, rate, SoundPlayerInstruction.SoundType.MUSIC, soundSource, false, false);
/*      */           
/*  347 */           SoundEngine.this.addSoundPlayerInstruction(spi);
/*      */         }
/*      */       };
/*      */     
/*  351 */     prepareInstruction(playSound, ExpectedSoundSize.LARGE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   final void playAmbient(final String resourceName, final float volume, final float priority, final float rate, final AmbientSound as) {
/*  357 */     if (!Options.playAmbients.value()) {
/*      */       return;
/*      */     }
/*  360 */     Runnable playSound = new Runnable()
/*      */       {
/*      */         
/*      */         public void run()
/*      */         {
/*  365 */           E sample = SoundEngine.this.createSample(WurmClientBase.getResourceManager().getResource(resourceName));
/*      */           
/*  367 */           SoundPlayerInstruction<E> spi = new SoundPlayerInstruction<>(sample, volume, priority, rate, SoundPlayerInstruction.SoundType.AMBIENT, as.getSoundSource(), as.getSoundChannelNum(), true, false);
/*  368 */           SoundEngine.this.addSoundPlayerInstruction(spi);
/*      */         }
/*      */       };
/*      */     
/*  372 */     prepareInstruction(playSound, ExpectedSoundSize.LARGE);
/*      */   }
/*      */ 
/*      */   
/*      */   private void playBuzz(final String resourceName, final boolean left) {
/*  377 */     if (!Options.playBuzz.value()) {
/*      */       return;
/*      */     }
/*  380 */     Runnable playSound = new Runnable()
/*      */       {
/*      */         
/*      */         public void run()
/*      */         {
/*  385 */           E sample = SoundEngine.this.createSample(WurmClientBase.getResourceManager().getResource(resourceName));
/*  386 */           SoundPlayerInstruction<E> spi = new SoundPlayerInstruction<>(sample, SoundPlayerInstruction.SoundType.BUZZ);
/*  387 */           spi.setBuzzLeft(left);
/*  388 */           SoundEngine.this.addSoundPlayerInstruction(spi);
/*      */         }
/*      */       };
/*      */     
/*  392 */     prepareInstruction(playSound, ExpectedSoundSize.NORMAL);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void startBuzz() {
/*  397 */     if (CHANNEL_BUZZ_LEFT > -1) {
/*      */       
/*  399 */       playBuzz("sound.1.3.001.0001.001", true);
/*  400 */       playBuzz("sound.1.4.001.0001.001", false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void playPersonal(final String resourceName, final boolean left) {
/*  406 */     Runnable playSound = new Runnable()
/*      */       {
/*      */         
/*      */         public void run()
/*      */         {
/*  411 */           E sample = SoundEngine.this.createSample(WurmClientBase.getResourceManager().getResource(resourceName));
/*  412 */           SoundPlayerInstruction<E> spi = new SoundPlayerInstruction<>(sample, SoundPlayerInstruction.SoundType.PERSONAL);
/*  413 */           spi.setPersonalLeft(left);
/*  414 */           SoundEngine.this.addSoundPlayerInstruction(spi);
/*      */         }
/*      */       };
/*      */     
/*  418 */     prepareInstruction(playSound, ExpectedSoundSize.NORMAL);
/*      */   }
/*      */ 
/*      */   
/*      */   public abstract void play(E paramE, SoundSource paramSoundSource, float paramFloat1, float paramFloat2, float paramFloat3, boolean paramBoolean1, boolean paramBoolean2);
/*      */ 
/*      */   
/*      */   protected abstract void playMusic(E paramE, SoundSource paramSoundSource, float paramFloat1, float paramFloat2, float paramFloat3, boolean paramBoolean);
/*      */ 
/*      */   
/*      */   protected abstract void playBuzzLeft(E paramE);
/*      */ 
/*      */   
/*      */   protected abstract void playBuzzRight(E paramE);
/*      */ 
/*      */   
/*      */   protected abstract void playWeatherLeft(E paramE, float paramFloat);
/*      */ 
/*      */   
/*      */   protected abstract void playWeatherRight(E paramE, float paramFloat);
/*      */   
/*      */   protected abstract void playPersonalLeft(E paramE, float paramFloat);
/*      */   
/*      */   protected abstract void playPersonalRight(E paramE, float paramFloat);
/*      */   
/*      */   protected abstract void playTimeOfDay(E paramE, SoundSource paramSoundSource, int paramInt, float paramFloat);
/*      */   
/*      */   protected abstract void playFootstep(E paramE, SoundSource paramSoundSource, float paramFloat1, float paramFloat2, float paramFloat3, boolean paramBoolean1, boolean paramBoolean2, int paramInt);
/*      */   
/*      */   private void fadeOutSample(E sample, long milliseconds) {
/*  448 */     sample.startFadeOut(milliseconds);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void fadeInSample(E sample, long milliseconds) {
/*  455 */     sample.startFadeIn(milliseconds);
/*      */   }
/*      */ 
/*      */   
/*      */   protected abstract E getSample(int paramInt);
/*      */   
/*      */   protected final SoundCache getSoundCache() {
/*  462 */     return this.soundCache;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public abstract void clientTick(float paramFloat);
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void checkPlayLoadedSamples() {
/*      */     SoundPlayerInstruction<E> spi;
/*  473 */     while ((spi = (SoundPlayerInstruction<E>)this.samplesToUse.poll()) != null) {
/*      */       
/*  475 */       SoundPlayerInstruction.SoundType type = spi.getSoundType();
/*  476 */       switch (type) {
/*      */         
/*      */         case SMALL:
/*  479 */           play(spi.getSample(), spi.getSoundSource(), spi.getVolume(), spi.getPriority(), spi.getRate(), spi
/*  480 */               .getPersonal(), spi.isLooping());
/*      */         
/*      */         case NORMAL:
/*  483 */           playTimeOfDay(spi.getSample(), spi.getSoundSource(), spi.getChannel(), spi.getVolume());
/*      */         
/*      */         case LARGE:
/*  486 */           if (spi.isPersonalLeft()) {
/*  487 */             playPersonalLeft(spi.getSample(), 1.0F); continue;
/*      */           } 
/*  489 */           playPersonalRight(spi.getSample(), 1.0F);
/*      */         
/*      */         case null:
/*  492 */           playMusic(spi.getSample(), spi.getSoundSource(), spi.getVolume(), spi.getPriority(), spi.getRate(), spi
/*  493 */               .getPersonal());
/*      */         
/*      */         case null:
/*  496 */           playFootstep(spi.getSample(), spi.getSoundSource(), spi.getVolume(), spi.getPriority(), spi.getRate(), spi
/*  497 */               .getPersonal(), spi.isLooping(), spi.getChannel());
/*      */         
/*      */         case null:
/*  500 */           if (spi.isBuzzLeft()) {
/*  501 */             playBuzzLeft(spi.getSample()); continue;
/*      */           } 
/*  503 */           playBuzzRight(spi.getSample());
/*      */         
/*      */         case null:
/*  506 */           playWeatherLeft(spi.getSample(), spi.getVolume());
/*  507 */           fadeInSample(spi.getSample(), 500L);
/*      */         
/*      */         case null:
/*  510 */           playWeatherRight(spi.getSample(), spi.getVolume());
/*  511 */           fadeInSample(spi.getSample(), 500L);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addSoundPlayerInstruction(SoundPlayerInstruction<E> spi) {
/*  528 */     this.samplesToUse.add(spi);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void prepareInstruction(Runnable command, ExpectedSoundSize expectedSize) {
/*  544 */     switch (expectedSize) {
/*      */       
/*      */       case SMALL:
/*      */       case NORMAL:
/*  548 */         this.soundLoader.execute(command);
/*      */         return;
/*      */       case LARGE:
/*  551 */         this.largeSoundLoader.execute(command);
/*      */         return;
/*      */     } 
/*  554 */     this.soundLoader.execute(command);
/*      */   }
/*      */ 
/*      */   
/*      */   public abstract void playCreatureMoved(float paramFloat1, String paramString, float paramFloat2, float paramFloat3, float paramFloat4, boolean paramBoolean, float paramFloat5, int paramInt1, int paramInt2, MovementSound.MovementType paramMovementType, BridgeConstants.BridgeMaterial paramBridgeMaterial, MovementSound.MovementSwim paramMovementSwim);
/*      */ 
/*      */   
/*      */   public static final SoundEngine<?> createSoundEngine() {
/*      */     SilentSoundEngine silentSoundEngine;
/*  563 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*  564 */       logger.entering(logger.getName(), "getSoundEngine");
/*      */     }
/*      */ 
/*      */     
/*      */     try {
/*  569 */       int soundEngineId = Options.soundEngine.value();
/*  570 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.CONFIG))
/*      */       {
/*  572 */         logger.config("Using sound engine: " + soundEngineId);
/*      */       }
/*  574 */       if (soundEngineId == 1) {
/*  575 */         SonarSoundEngine sonarSoundEngine = new SonarSoundEngine(16);
/*  576 */       } else if (soundEngineId == 2) {
/*  577 */         AlSoundEngine alSoundEngine = new AlSoundEngine(16, 24);
/*      */       } else {
/*      */         
/*  580 */         silentSoundEngine = new SilentSoundEngine();
/*      */       } 
/*  582 */     } catch (Exception e) {
/*      */       
/*  584 */       e.printStackTrace();
/*  585 */       System.out.println("Failed to start sound engine, using silent");
/*      */       
/*  587 */       silentSoundEngine = new SilentSoundEngine();
/*      */     } 
/*      */     
/*  590 */     return (SoundEngine<?>)silentSoundEngine;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void createAmbientsArray(TerrainDataInformationProvider surfaceTerrainProvider, TerrainDataInformationProvider caveTerrainProvider) {
/*  596 */     AmbientSound.setSurfaceTerrainProvider(surfaceTerrainProvider);
/*  597 */     AmbientSound.setCaveTerrainProvider(caveTerrainProvider);
/*  598 */     AmbientSound.setSoundEngine(this);
/*  599 */     boolean twoOneRow = true;
/*  600 */     int oddCounter = 1;
/*  601 */     for (int y = 0; y < 512; y++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  607 */       int channel = CHANNEL_AMBIENT_1;
/*  608 */       if (oddCounter == 3)
/*  609 */         channel = CHANNEL_AMBIENT_2; 
/*  610 */       if (!twoOneRow) {
/*      */         
/*  612 */         channel = CHANNEL_AMBIENT_3;
/*  613 */         if (oddCounter == 4) {
/*      */           
/*  615 */           channel = CHANNEL_AMBIENT_4;
/*  616 */           oddCounter = 0;
/*      */         } 
/*      */       } 
/*      */       
/*  620 */       int mod = 0;
/*      */ 
/*      */       
/*  623 */       if (y > 0)
/*      */       {
/*  625 */         mod = (y % 2 == 1) ? 8 : 0;
/*      */       }
/*  627 */       for (int x = 0; x < 512; x++) {
/*      */ 
/*      */ 
/*      */         
/*  631 */         ambientsArray[x][y] = new AmbientSound((mod + x * 16 * 4), (4 * y * 16));
/*  632 */         ambientsArray[x][y].setSoundChannelNum(channel);
/*      */         
/*  634 */         if (channel == CHANNEL_AMBIENT_3) {
/*  635 */           channel = CHANNEL_AMBIENT_4;
/*  636 */         } else if (channel == CHANNEL_AMBIENT_4) {
/*  637 */           channel = CHANNEL_AMBIENT_3;
/*  638 */         } else if (channel == CHANNEL_AMBIENT_1) {
/*  639 */           channel = CHANNEL_AMBIENT_2;
/*  640 */         } else if (channel == CHANNEL_AMBIENT_2) {
/*  641 */           channel = CHANNEL_AMBIENT_1;
/*      */         } 
/*      */       } 
/*  644 */       twoOneRow = !twoOneRow;
/*  645 */       oddCounter++;
/*      */     } 
/*  647 */     isAmbientsInitialized = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged, boolean rowsReceived) {
/*  654 */     this.terrainChanged = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void caveChanged(int x0, int y0, int x1, int y1, boolean heightsChanged) {
/*  660 */     this.terrainChanged = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void signalLayerChange(int newLayer) {
/*  665 */     this.layerChanged = true;
/*  666 */     currentLayer = newLayer;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final SoundEngine<SilentSample> getSilentSound() {
/*  671 */     return (SoundEngine<SilentSample>)new SilentSoundEngine();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean mayStartTerrainSample() {
/*  721 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean mayPlayWeather() {
/*  726 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public abstract void stopPersonalSounds();
/*      */   
/*      */   private Set<AmbientSound> getClosestAmbientSpots(float x, float y) {
/*  733 */     Set<AmbientSound> toReturn = new HashSet<>();
/*  734 */     if (isAmbientsInitialized)
/*      */     {
/*  736 */       if (x > 0.0F && y > 0.0F) {
/*      */         
/*  738 */         int ax = (int)x / 64;
/*  739 */         int ay = (int)y / 64;
/*      */         
/*  741 */         if (ax < 512 && ay < 512) {
/*      */           
/*  743 */           toReturn.add(ambientsArray[ax][ay]);
/*  744 */           if (ax + 1 < 512)
/*  745 */             toReturn.add(ambientsArray[ax + 1][ay]); 
/*  746 */           if (ay + 1 < 512)
/*  747 */             toReturn.add(ambientsArray[ax][ay + 1]); 
/*  748 */           if (ax + 1 < 512 && ay + 1 < 512)
/*  749 */             toReturn.add(ambientsArray[ax + 1][ay + 1]); 
/*      */         } 
/*      */       } 
/*      */     }
/*  753 */     return toReturn;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public abstract boolean fadeOutMusic();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAmbients(float posx, float posy) {
/*  765 */     if (this.ambientSounds) {
/*      */       
/*  767 */       Set<AmbientSound> amblist = getClosestAmbientSpots(posx, posy);
/*  768 */       if (latestCloseAmbients != null)
/*      */       {
/*  770 */         for (AmbientSound ambient : latestCloseAmbients) {
/*      */           
/*  772 */           if (!amblist.contains(ambient))
/*  773 */             ambient.shutDown(); 
/*      */         } 
/*      */       }
/*  776 */       for (AmbientSound ambient : amblist)
/*      */       {
/*  778 */         ambient.update(this.terrainChanged, this.layerChanged, playerPosition, this.toggleNight);
/*      */       }
/*  780 */       this.toggleNight = false;
/*  781 */       latestCloseAmbients = amblist;
/*      */     } 
/*  783 */     this.terrainChanged = false;
/*  784 */     this.layerChanged = false;
/*  785 */     if (this.toggleWeather) {
/*      */       
/*  787 */       E samp = getSample(CHANNEL_WEATHER_RIGHT);
/*  788 */       if (samp != null) {
/*      */         
/*  790 */         if (samp.getStartedFading() > 0L)
/*      */         {
/*  792 */           if (samp.getFadeRate() <= 0.0F)
/*      */           {
/*  794 */             checkWeather(false);
/*      */           }
/*      */         }
/*      */       } else {
/*      */         
/*  799 */         checkWeather(false);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void signalNightChange(boolean _night, double _sunAngle) {
/*  808 */     this.night = _night;
/*  809 */     this.sunAngle = _sunAngle;
/*  810 */     this.toggleNight = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void checkVehicleSound(boolean boat, float size, boolean moving) {
/*  823 */     String resourceNameLeft = "";
/*  824 */     String resourceNameRight = "";
/*      */     
/*  826 */     if (boat)
/*      */     {
/*  828 */       if (size > 20.0F) {
/*      */         
/*  830 */         if (moving)
/*      */         {
/*  832 */           resourceNameLeft = "sound.7.3.007.0004.001";
/*  833 */           resourceNameRight = "sound.7.4.007.0004.001";
/*      */         }
/*      */         else
/*      */         {
/*  837 */           resourceNameLeft = "sound.7.3.007.0003.001";
/*  838 */           resourceNameRight = "sound.7.4.007.0003.001";
/*      */         }
/*      */       
/*  841 */       } else if (size > 10.0F) {
/*      */         
/*  843 */         if (moving)
/*      */         {
/*  845 */           resourceNameLeft = "sound.7.3.007.0001.001";
/*  846 */           resourceNameRight = "sound.7.4.007.0001.001";
/*      */         }
/*      */         else
/*      */         {
/*  850 */           resourceNameLeft = "sound.7.3.007.0002.001";
/*  851 */           resourceNameRight = "sound.7.4.007.0002.001";
/*      */         
/*      */         }
/*      */       
/*      */       }
/*  856 */       else if (moving) {
/*      */         
/*  858 */         resourceNameLeft = "sound.7.3.007.0005.001";
/*  859 */         resourceNameRight = "sound.7.4.007.0005.001";
/*      */       }
/*      */       else {
/*      */         
/*  863 */         resourceNameLeft = "sound.7.3.007.0006.001";
/*  864 */         resourceNameRight = "sound.7.4.007.0006.001";
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  872 */     if (resourceNameLeft.length() != 0)
/*      */     {
/*  874 */       if (!this.embarked || moving != this.movingVehicle)
/*  875 */         playPersonal(resourceNameLeft, true); 
/*      */     }
/*  877 */     if (resourceNameRight.length() != 0) {
/*      */       
/*  879 */       if (!this.embarked || moving != this.movingVehicle)
/*  880 */         playPersonal(resourceNameRight, false); 
/*  881 */       this.movingVehicle = moving;
/*  882 */       this.embarked = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void signalWeatherChange(double rain, double wind) {
/*  888 */     if (CHANNEL_WEATHER_LEFT != -1) {
/*      */ 
/*      */       
/*  891 */       if ((rain < 0.10000000149011612D && this.lastRain >= 0.10000000149011612D) || (wind < 0.10000000149011612D && this.lastWind > 0.10000000149011612D)) {
/*      */         
/*  893 */         E current = getSample(CHANNEL_WEATHER_LEFT);
/*  894 */         if (current != null)
/*  895 */           fadeOutSample(current, 2000L); 
/*  896 */         current = getSample(CHANNEL_WEATHER_RIGHT);
/*  897 */         if (current != null)
/*  898 */           fadeOutSample(current, 2000L); 
/*  899 */         this.toggleWeather = true;
/*  900 */         if (Options.USE_DEV_DEBUG)
/*      */         {
/*  902 */           System.out.println("Weather change. Rain=" + rain + ", wind=" + wind);
/*      */         
/*      */         }
/*      */       }
/*  906 */       else if ((rain >= 0.10000000149011612D && this.lastRain < 0.10000000149011612D) || (wind >= 0.10000000149011612D && this.lastWind < 0.10000000149011612D)) {
/*      */         
/*  908 */         E current = getSample(CHANNEL_WEATHER_LEFT);
/*  909 */         if (current != null)
/*  910 */           fadeOutSample(current, 2000L); 
/*  911 */         current = getSample(CHANNEL_WEATHER_RIGHT);
/*  912 */         if (current != null)
/*  913 */           fadeOutSample(current, 2000L); 
/*  914 */         if (Options.USE_DEV_DEBUG)
/*      */         {
/*  916 */           System.out.println("Weather change. Rain=" + rain + ", wind=" + wind);
/*      */         }
/*  918 */         this.toggleWeather = true;
/*      */       } 
/*  920 */       this.lastRain = rain;
/*  921 */       this.lastWind = wind;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkWeather(boolean removeRain) {
/*  927 */     if (mayPlayWeather() || removeRain) {
/*      */       
/*  929 */       this.toggleWeather = false;
/*  930 */       float vol = 1.0F;
/*  931 */       if ((Weather.getInstance()).rain > 0.1F) {
/*      */         
/*  933 */         if ((Weather.getInstance()).windForce > (Weather.getInstance()).rain) {
/*  934 */           vol = ((Weather.getInstance()).rain + (Weather.getInstance()).windForce) / 2.0F;
/*      */         } else {
/*  936 */           vol = (Weather.getInstance()).rain;
/*      */         } 
/*  938 */       } else if ((Weather.getInstance()).windForce > 0.1F) {
/*  939 */         vol = (Weather.getInstance()).windForce;
/*  940 */       }  String leftResourceName = "";
/*  941 */       String rightResourceName = "";
/*      */       
/*  943 */       AmbientSound closest = null;
/*  944 */       if (latestCloseAmbients != null)
/*      */       {
/*  946 */         for (AmbientSound ambient : latestCloseAmbients) {
/*      */           
/*  948 */           if (ambient.isClosestSoundSource(playerPosition)) {
/*      */             
/*  950 */             closest = ambient;
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       }
/*  955 */       if (closest != null && closest.getCurrentTerrain() != null) {
/*      */         
/*  957 */         int terrainType = closest.getCurrentTerrain().getTileType();
/*  958 */         boolean closeToWater = closest.getCurrentTerrain().isNearWater();
/*  959 */         if (terrainType == Tiles.Tile.TILE_CAVE_WALL.id || terrainType == Tiles.Tile.TILE_CAVE.id) {
/*      */           
/*  961 */           leftResourceName = "";
/*  962 */           rightResourceName = "";
/*      */         }
/*      */         else {
/*      */           
/*  966 */           if ((Weather.getInstance()).windForce > 0.1F) {
/*      */             
/*  968 */             leftResourceName = "sound.3.3.002.0002.001";
/*  969 */             rightResourceName = "sound.3.4.002.0002.001";
/*      */           } 
/*  971 */           if ((Weather.getInstance()).rain > 0.7D) {
/*      */             
/*  973 */             leftResourceName = "sound.3.3.002.0005.001";
/*  974 */             rightResourceName = "sound.3.4.002.0005.001";
/*      */           }
/*  976 */           else if ((Weather.getInstance()).rain > 0.5D) {
/*      */             
/*  978 */             leftResourceName = "sound.3.3.002.0001.001";
/*  979 */             rightResourceName = "sound.3.4.002.0001.001";
/*      */           }
/*  981 */           else if ((Weather.getInstance()).rain > 0.3D) {
/*      */             
/*  983 */             leftResourceName = "sound.3.3.002.0001.002";
/*  984 */             rightResourceName = "sound.3.4.002.0001.002";
/*      */           }
/*  986 */           else if ((Weather.getInstance()).rain > 0.1D) {
/*      */             
/*  988 */             leftResourceName = "sound.3.3.013.0004.001";
/*  989 */             rightResourceName = "sound.3.4.013.0004.001";
/*      */           } 
/*      */ 
/*      */           
/*  993 */           if (!(Weather.getInstance()).isChallengeDestruction && this.rand.nextInt(4) > 0)
/*      */           {
/*  995 */             if (closeToWater) {
/*      */               
/*  997 */               if ((Weather.getInstance()).rain > 0.1F)
/*      */               {
/*  999 */                 leftResourceName = "sound.3.3.014.0005.001";
/* 1000 */                 rightResourceName = "sound.3.4.014.0005.001";
/*      */               }
/* 1002 */               else if ((Weather.getInstance()).windForce > 0.1F)
/*      */               {
/* 1004 */                 leftResourceName = "sound.3.3.014.0004.001";
/* 1005 */                 rightResourceName = "sound.3.4.014.0004.001";
/*      */               }
/*      */             
/* 1008 */             } else if (Tiles.getTile(terrainType).isTree()) {
/*      */               
/* 1010 */               if ((Weather.getInstance()).rain > 0.3F) {
/*      */                 
/* 1012 */                 if (this.rand.nextInt(2) == 0)
/*      */                 {
/* 1014 */                   leftResourceName = "sound.3.3.013.0004.001";
/* 1015 */                   rightResourceName = "sound.3.4.013.0004.001";
/*      */                 }
/*      */                 else
/*      */                 {
/* 1019 */                   leftResourceName = "sound.3.3.013.0006.001";
/* 1020 */                   rightResourceName = "sound.3.4.013.0006.001";
/*      */                 }
/*      */               
/* 1023 */               } else if ((Weather.getInstance()).rain > 0.1F) {
/*      */                 
/* 1025 */                 if (this.rand.nextInt(3) == 0)
/*      */                 {
/* 1027 */                   leftResourceName = "sound.3.3.013.0006.001";
/* 1028 */                   rightResourceName = "sound.3.4.013.0006.001";
/*      */                 }
/*      */                 else
/*      */                 {
/* 1032 */                   leftResourceName = "sound.3.3.013.0004.001";
/* 1033 */                   rightResourceName = "sound.3.4.013.0004.001";
/*      */                 }
/*      */               
/* 1036 */               } else if ((Weather.getInstance()).windForce > 0.1F) {
/*      */                 
/* 1038 */                 if (this.rand.nextInt(3) == 0) {
/*      */                   
/* 1040 */                   leftResourceName = "sound.3.3.002.0002.001";
/* 1041 */                   rightResourceName = "sound.3.4.002.0002.001";
/*      */                 }
/*      */                 else {
/*      */                   
/* 1045 */                   leftResourceName = "sound.3.3.013.0007.001";
/* 1046 */                   rightResourceName = "sound.3.4.013.0007.001";
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } 
/* 1053 */       if (!leftResourceName.isEmpty()) {
/*      */         
/* 1055 */         final ResourceUrl leftResource = WurmClientBase.getResourceManager().getResource(leftResourceName);
/* 1056 */         final ResourceUrl rightResource = WurmClientBase.getResourceManager().getResource(rightResourceName);
/* 1057 */         final float volume = vol;
/*      */         
/* 1059 */         Runnable playWeather = new Runnable()
/*      */           {
/*      */             
/*      */             public void run()
/*      */             {
/* 1064 */               E sampleLeft = SoundEngine.this.createSample(leftResource);
/* 1065 */               SoundPlayerInstruction<E> spiLeft = new SoundPlayerInstruction<>(sampleLeft, volume, SoundPlayerInstruction.SoundType.WEATHER_LEFT);
/*      */               
/* 1067 */               SoundEngine.this.addSoundPlayerInstruction(spiLeft);
/*      */               
/* 1069 */               E sampleRight = SoundEngine.this.createSample(rightResource);
/* 1070 */               SoundPlayerInstruction<E> spiRight = new SoundPlayerInstruction<>(sampleRight, volume, SoundPlayerInstruction.SoundType.WEATHER_RIGHT);
/*      */               
/* 1072 */               SoundEngine.this.addSoundPlayerInstruction(spiRight);
/*      */             }
/*      */           };
/* 1075 */         prepareInstruction(playWeather, ExpectedSoundSize.LARGE);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final SoundSource getPlayerPosition() {
/* 1082 */     return playerPosition;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\SoundEngine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */