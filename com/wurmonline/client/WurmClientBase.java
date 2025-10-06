/*      */ package com.wurmonline.client;
/*      */ 
/*      */ import com.wurmonline.client.comm.ServerConnectionListenerClass;
/*      */ import com.wurmonline.client.comm.SimpleServerConnectionClass;
/*      */ import com.wurmonline.client.console.ConsoleListenerClass;
/*      */ import com.wurmonline.client.console.WurmConsole;
/*      */ import com.wurmonline.client.debug.AbstractDebug;
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.JobManager;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.options.GLOption;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.WorldRender;
/*      */ import com.wurmonline.client.renderer.backend.Backend;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*      */ import com.wurmonline.client.renderer.gui.HeadsUpDisplay;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaDataLoader;
/*      */ import com.wurmonline.client.renderer.model.wom.WOMDataLoader;
/*      */ import com.wurmonline.client.renderer.shaders.Shader;
/*      */ import com.wurmonline.client.resources.Resources;
/*      */ import com.wurmonline.client.resources.textures.ComputedTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.TextureLoader;
/*      */ import com.wurmonline.client.settings.GlobalData;
/*      */ import com.wurmonline.client.settings.Profile;
/*      */ import com.wurmonline.client.sound.FixedSoundSource;
/*      */ import com.wurmonline.client.sound.SoundEngine;
/*      */ import com.wurmonline.client.sound.SoundSource;
/*      */ import com.wurmonline.client.startup.splash.StartupRenderer;
/*      */ import com.wurmonline.client.stats.Stats;
/*      */ import com.wurmonline.client.steam.SteamHandler;
/*      */ import com.wurmonline.client.timing.TickManager;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import java.awt.image.BufferedImage;
/*      */ import java.io.File;
/*      */ import java.io.IOException;
/*      */ import java.net.URL;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashSet;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import java.util.StringTokenizer;
/*      */ import java.util.concurrent.atomic.AtomicBoolean;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ import javax.imageio.IIOImage;
/*      */ import javax.imageio.ImageIO;
/*      */ import javax.imageio.ImageTypeSpecifier;
/*      */ import javax.imageio.ImageWriter;
/*      */ import javax.imageio.metadata.IIOMetadata;
/*      */ import javax.imageio.metadata.IIOMetadataNode;
/*      */ import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
/*      */ import javax.imageio.stream.FileImageOutputStream;
/*      */ import org.lwjgl.Sys;
/*      */ import org.lwjgl.openal.OpenALException;
/*      */ import org.lwjgl.opengl.ContextCapabilities;
/*      */ import org.lwjgl.opengl.Display;
/*      */ import org.lwjgl.opengl.GL11;
/*      */ import org.lwjgl.opengl.GLContext;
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
/*      */ public final class WurmClientBase
/*      */   implements Runnable
/*      */ {
/*      */   private static Thread gameThread;
/*      */   private static WurmClientBase clientObject;
/*   89 */   private static final Logger logger = Logger.getLogger(WurmClientBase.class.getName());
/*      */ 
/*      */   
/*      */   public static final int TICKS_PER_SECOND = 24;
/*      */ 
/*      */   
/*      */   private static final float vehicleMovementLimit = 0.1F;
/*      */ 
/*      */   
/*      */   private static Profile.PlayerProfile profileManager;
/*      */ 
/*      */   
/*      */   private static Resources resourceManager;
/*      */ 
/*      */   
/*  104 */   private static ComputedTextureLoader textureLoader = new ComputedTextureLoader();
/*      */   
/*  106 */   private static String passwrd = "frefre";
/*      */   
/*  108 */   private static String serverpasswrd = "frefre";
/*      */   
/*  110 */   private static String uname = "frefre";
/*      */   
/*      */   private static boolean isExtraTileData;
/*      */   
/*  114 */   private static final Set<String> extensions = new HashSet<>();
/*      */   
/*      */   private final LwjglClient gameWindow;
/*      */   
/*      */   private TickManager tickManager;
/*      */   
/*      */   private static SoundEngine<?> soundEngine;
/*      */   
/*      */   private StartupRenderer startupRenderer;
/*      */   
/*      */   private WorldRender renderer;
/*      */   
/*      */   private WurmEventHandler eventHandler;
/*      */   
/*      */   private final World world;
/*      */   
/*      */   private final HeadsUpDisplay hud;
/*      */   
/*      */   private final WurmConsole console;
/*      */   
/*      */   private SimpleServerConnectionClass serverConnection;
/*      */   
/*      */   private ServerConnectionListenerClass connectionListener;
/*      */   
/*      */   private int connectionCount;
/*      */   
/*      */   private int iterationCount;
/*      */   
/*      */   private boolean hasFocus;
/*      */   
/*      */   private static Thread fastClockWorkaround;
/*      */   
/*      */   private static boolean runFastClockWorkaroundThread = true;
/*      */   
/*  148 */   private static JobManager jobManager = null;
/*      */   
/*  150 */   private static AtomicBoolean windowDirty = new AtomicBoolean(false);
/*      */   
/*      */   public static SteamHandler steamHandler;
/*      */ 
/*      */   
/*      */   WurmClientBase() {
/*  156 */     this.gameWindow = new LwjglClient();
/*  157 */     this.world = new World(this);
/*  158 */     this.console = new WurmConsole(this.world);
/*  159 */     this.hud = new HeadsUpDisplay(this.world, this.console);
/*  160 */     jobManager = JobManager.getInstance();
/*      */     
/*  162 */     this.world.setHud(this.hud);
/*      */     
/*  164 */     WurmMain.getConsoleOutputStream().addCopy((ConsoleListenerClass)this.hud);
/*      */     
/*  166 */     if (steamHandler == null) {
/*  167 */       steamHandler = new SteamHandler();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private final void startupMessage(String message) {
/*  173 */     this.startupRenderer.setMessage(message);
/*  174 */     renderStartup();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void nextStartupPhase(String message) {
/*  179 */     System.out.println("Startup Phase - " + message);
/*  180 */     this.startupRenderer.nextPhase(message);
/*  181 */     renderStartup();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void updateStartupProgress(float progress) {
/*  186 */     this.startupRenderer.setProgress(progress);
/*  187 */     renderStartup();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean fadeOutStartMusic() {
/*  198 */     return (!Options.playMusic.value() || soundEngine.fadeOutMusic());
/*      */   }
/*      */ 
/*      */   
/*      */   private final void renderStartup() {
/*  203 */     tick(false);
/*  204 */     checkStartupEvents();
/*      */     
/*  206 */     int width = this.gameWindow.getWidth();
/*  207 */     int height = this.gameWindow.getHeight();
/*  208 */     this.startupRenderer.render(width, height);
/*  209 */     this.gameWindow.update();
/*  210 */     this.startupRenderer.render(width, height);
/*  211 */     this.gameWindow.update();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void checkStartupEvents() {
/*  216 */     getEventHandler().handleEvents();
/*      */ 
/*      */     
/*  219 */     if (this.gameWindow.wantsQuit()) {
/*  220 */       performShutdown();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final void runGame() {
/*  226 */     Options.debugsEnabledThisFrame = Options.debugsEnabled.value();
/*      */     
/*  228 */     Debugs.bindAccumulator(Debugs.ACC_TICK_WORLD, Debugs.WORLD_TICK);
/*  229 */     Debugs.bindAccumulator(Debugs.ACC_TICK_RENDERER, Debugs.RENDERER_TICK);
/*  230 */     Debugs.bindAccumulator(Debugs.ACC_TICK_RENDERER_GRASS, Debugs.RENDERER_TICK_GRASS);
/*  231 */     Debugs.bindAccumulator(Debugs.ACC_TICK_RENDERER_DECORATOR, Debugs.RENDERER_TICK_DECORATOR);
/*      */     
/*  233 */     soundEngine = SoundEngine.createSoundEngine();
/*  234 */     initSoundEngine();
/*  235 */     this.world.setSoundEngine(soundEngine);
/*      */     
/*  237 */     Stats.gameLaunches.add(1);
/*      */     
/*  239 */     this.gameWindow.makeContextCurrent();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  247 */     firstRender();
/*      */ 
/*      */     
/*  250 */     if (Options.useFastClockWorkAround.value())
/*      */     {
/*  252 */       fastClockWorkAround();
/*      */     }
/*      */     
/*  255 */     this.tickManager = new TickManager(24);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  264 */     this.eventHandler = this.gameWindow.createEventHandler(this.world);
/*      */     
/*  266 */     playLoadingMusic();
/*      */     
/*  268 */     this.startupRenderer = new StartupRenderer(this.gameWindow.getWidth(), this.gameWindow.getHeight());
/*  269 */     nextStartupPhase("Initializing..");
/*      */     
/*  271 */     Material.preload();
/*      */     
/*  273 */     ColladaDataLoader.getInstance().start();
/*  274 */     WOMDataLoader.getInstance().start();
/*      */     
/*  276 */     nextStartupPhase("Setting up..");
/*  277 */     updateStartupProgress(0.0F);
/*      */     
/*  279 */     this.hud.init(this.gameWindow.getWidth(), this.gameWindow.getHeight());
/*      */     
/*  281 */     nextStartupPhase("Preparing terrain...");
/*  282 */     this.renderer = new WorldRender(this.world, this);
/*      */     
/*  284 */     this.eventHandler.addListener((WurmEventListener)this.renderer.getItemPlacer());
/*  285 */     this.eventHandler.addListener((WurmEventListener)this.renderer.getFishing());
/*      */     
/*  287 */     performFirstConnection();
/*      */ 
/*      */     
/*  290 */     this.console.executeAutorun();
/*      */     
/*  292 */     soundEngine.setListener(this.world.getPlayer().getSoundListener());
/*      */     
/*  294 */     updateStartupProgress(1.0F);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  300 */     this.startupRenderer.freeResources();
/*  301 */     this.startupRenderer = null;
/*  302 */     soundEngine.startBuzz();
/*      */     
/*  304 */     runConnectionLoop();
/*      */     
/*  306 */     lastRender();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void runConnectionLoop() {
/*      */     while (true) {
/*      */       try {
/*  316 */         tick(true);
/*      */         
/*  318 */         this.connectionCount++;
/*  319 */         this.iterationCount = 0;
/*  320 */         getEventHandler().removeListener((WurmEventListener)this.hud);
/*  321 */         getEventHandler().addListener(0, (WurmEventListener)this.hud);
/*      */ 
/*      */         
/*      */         while (true) {
/*  325 */           runGameLoop();
/*  326 */           this.iterationCount++;
/*      */         } 
/*      */         break;
/*  329 */       } catch (IOException e) {
/*      */         
/*  331 */         System.out.println("Game loop broken due to exception");
/*  332 */         e.printStackTrace();
/*      */         
/*  334 */         this.connectionListener.reconnect();
/*  335 */         releaseAll();
/*  336 */         clear();
/*  337 */         playLoadingMusic();
/*      */         
/*  339 */         this.startupRenderer = new StartupRenderer(this.gameWindow.getWidth(), this.gameWindow.getHeight());
/*  340 */         nextStartupPhase("Disconnected, trying to reconnect...");
/*  341 */         performConnection();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void preUpdate() throws IOException {
/*  350 */     steamHandler.update();
/*  351 */     Debugs.beginDebugTimer(Debugs.SERVER_UPDATE_TIME);
/*      */     
/*  353 */     serverUpdate();
/*      */     
/*  355 */     Debugs.endDebugTimer(Debugs.SERVER_UPDATE_TIME);
/*      */     
/*  357 */     Debugs.beginDebugTimer(Debugs.LOADER_SYNC);
/*      */     
/*  359 */     ColladaDataLoader.getInstance().synch(5);
/*  360 */     WOMDataLoader.getInstance().synch();
/*  361 */     textureLoader.sync();
/*      */     
/*  363 */     Debugs.endDebugTimer(Debugs.LOADER_SYNC);
/*      */   }
/*      */ 
/*      */   
/*      */   private void handleEvents() {
/*  368 */     Debugs.beginDebugTimer(Debugs.HANDLE_EVENTS);
/*      */     
/*  370 */     if (this.gameWindow.wantsQuit())
/*      */     {
/*  372 */       this.hud.showQuitConfirmationWindow();
/*      */     }
/*      */     
/*  375 */     getEventHandler().handleEvents();
/*      */     
/*  377 */     this.hud.checkForOptionUpdates();
/*      */     
/*  379 */     this.hud.processBlinkingWindows();
/*      */     
/*  381 */     if (isWindowDirty()) {
/*      */       
/*  383 */       getGameWindow().updateWindow();
/*  384 */       setWindowDirty(false);
/*      */     } 
/*      */     
/*  387 */     Debugs.endDebugTimer(Debugs.HANDLE_EVENTS);
/*      */   }
/*      */ 
/*      */   
/*      */   private int clampTicks(int ticks) {
/*  392 */     return ticks;
/*      */   }
/*      */ 
/*      */   
/*      */   private void tickFrame() {
/*  397 */     Debugs.beginDebugTimer(Debugs.CLIENT_TICK);
/*      */     
/*  399 */     tick(true);
/*  400 */     float alpha = this.tickManager.getAlpha();
/*      */     
/*  402 */     Stats.playTime.add(this.tickManager.getToProcess());
/*  403 */     Stats.fps.set(this.tickManager.getCurrentFps());
/*  404 */     Debugs.endDebugTimer(Debugs.CLIENT_TICK);
/*      */     
/*  406 */     int ticksToProcess = clampTicks(this.tickManager.getToProcess());
/*  407 */     for (int i = 0; i < ticksToProcess; i++) {
/*      */       
/*  409 */       Debugs.startAccumulator(Debugs.ACC_TICK_WORLD);
/*  410 */       this.world.tick();
/*  411 */       Debugs.stopAccumulator(Debugs.ACC_TICK_WORLD);
/*      */       
/*  413 */       Debugs.startAccumulator(Debugs.ACC_TICK_RENDERER);
/*  414 */       this.renderer.tick();
/*  415 */       Debugs.stopAccumulator(Debugs.ACC_TICK_RENDERER);
/*      */     } 
/*  417 */     Debugs.setDebugValue((AbstractDebug)Debugs.TICKS_PROCESSED, ticksToProcess);
/*      */ 
/*      */     
/*  420 */     Debugs.beginDebugTimer(Debugs.WORLD_TICK);
/*  421 */     this.world.setSecondsPlayed(alpha);
/*  422 */     Debugs.endDebugTimer(Debugs.WORLD_TICK);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  430 */     Debugs.beginDebugTimer(Debugs.ANIMATION_TIME);
/*  431 */     this.world.getCellRenderer().tickAnimations();
/*  432 */     ColladaAnimationHandler.getInstance().tickAnimations();
/*  433 */     Debugs.endDebugTimer(Debugs.ANIMATION_TIME);
/*      */   }
/*      */ 
/*      */   
/*      */   private void postFrame() {
/*  438 */     ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */   }
/*      */ 
/*      */   
/*      */   private void handleSound() {
/*  443 */     Debugs.beginDebugTimer(Debugs.HANDLE_SOUND);
/*      */     
/*  445 */     if (this.tickManager.hasFullSecondElapsed())
/*      */     {
/*  447 */       handleSoundUpdate();
/*      */     }
/*      */ 
/*      */     
/*      */     try {
/*  452 */       soundEngine.clientTick(this.world.getTickFraction());
/*      */     }
/*  454 */     catch (OpenALException e) {
/*      */       
/*  456 */       System.out.println("ERROR: Exception during sound tick.");
/*  457 */       e.printStackTrace();
/*      */     } 
/*      */     
/*  460 */     Debugs.endDebugTimer(Debugs.HANDLE_SOUND);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderFrame() {
/*  465 */     int width = this.gameWindow.getWidth();
/*  466 */     int height = this.gameWindow.getHeight();
/*      */     
/*  468 */     int xMouse = getXMouse();
/*  469 */     int yMouse = getYMouse();
/*  470 */     boolean mouseAvailable = !isMouseUnavailable();
/*      */     
/*  472 */     Backend.beginFrame();
/*      */     
/*  474 */     if (!Options.noWorldRender.value()) {
/*      */       
/*  476 */       Debugs.beginDebugTimer(Debugs.RENDER_PREPARE);
/*  477 */       this.renderer.prepareRender(width, height);
/*  478 */       Debugs.endDebugTimer(Debugs.RENDER_PREPARE);
/*      */     } 
/*      */ 
/*      */     
/*  482 */     Object debugstoken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_PICK);
/*  483 */     Debugs.beginDebugTimer(Debugs.PICK_WORLD_ANALYZE);
/*  484 */     this.renderer.analyzePick();
/*  485 */     Debugs.endDebugTimer(Debugs.PICK_WORLD_ANALYZE);
/*  486 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_PICK, debugstoken);
/*      */ 
/*      */     
/*  489 */     this.hud.setSize(width, height);
/*  490 */     this.hud.beginRender(this.world.getTickFraction(), mouseAvailable, xMouse, yMouse);
/*      */     
/*  492 */     if (mouseAvailable)
/*      */     {
/*  494 */       if (!Options.noWorldRender.value()) {
/*  495 */         this.renderer.pick(xMouse, yMouse, width, height);
/*      */       }
/*      */     }
/*  498 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD);
/*  499 */     if (!Options.noWorldRender.value()) {
/*  500 */       this.renderer.render(width, height);
/*      */     } else {
/*  502 */       this.renderer.clearBackBuffer(width, height);
/*  503 */     }  Debugs.endDebugTimer(Debugs.RENDER_WORLD);
/*      */     
/*  505 */     this.hud.endRender();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  511 */     Backend.endFrame();
/*      */     
/*  513 */     this.gameWindow.update();
/*      */     
/*  515 */     this.renderer.finalizePick();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void runGameLoop() throws IOException {
/*  524 */     Options.debugsEnabledThisFrame = Options.debugsEnabled.value();
/*  525 */     Debugs.startCycle();
/*      */     
/*  527 */     Debugs.beginDebugTimer(Debugs.FRAME_TIME);
/*      */     
/*  529 */     preUpdate();
/*      */     
/*  531 */     handleEvents();
/*      */     
/*  533 */     tickFrame();
/*      */     
/*  535 */     handleSound();
/*      */     
/*  537 */     if (this.gameWindow.isMinimized() || this.gameWindow.getWidth() <= 0 || this.gameWindow.getHeight() <= 0) {
/*      */ 
/*      */       
/*  540 */       this.gameWindow.update();
/*      */     }
/*      */     else {
/*      */       
/*  544 */       Debugs.beginDebugTimer(Debugs.RENDER_TIME);
/*  545 */       renderFrame();
/*  546 */       Debugs.endDebugTimer(Debugs.RENDER_TIME);
/*      */       
/*  548 */       if (this.world.isScreenShotRequired()) {
/*      */         
/*  550 */         screenshot((this.world.getScreenshotSeries() > 0L), this.world.getScreenshotSeries(), this.world.getScreenshotID());
/*  551 */         this.world.setScreenShotRequired(false, -1L, -1L);
/*      */       } 
/*      */     } 
/*      */     
/*  555 */     if (!this.world.getRemoveDeadCreatureCellRenderableList().isEmpty()) {
/*      */       
/*  557 */       for (CellRenderable renderable : this.world.getRemoveDeadCreatureCellRenderableList())
/*      */       {
/*  559 */         this.world.getCellRenderer().removeRenderable(renderable, true);
/*      */       }
/*  561 */       this.world.getRemoveDeadCreatureCellRenderableList().clear();
/*      */     } 
/*      */     
/*  564 */     if (Options.debugsEnabledThisFrame) {
/*      */       
/*  566 */       Runtime runtime = Runtime.getRuntime();
/*  567 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_ALLOCATED, runtime.totalMemory());
/*  568 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_FREE, runtime.freeMemory());
/*  569 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_USED, runtime.totalMemory() - runtime.freeMemory());
/*  570 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_MAXIMUM, runtime.maxMemory());
/*      */ 
/*      */ 
/*      */       
/*  574 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_BUFFER_CURRENT, BufferUtil.memoryAllocated);
/*  575 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_BUFFER_PEAK, BufferUtil.memoryPeak);
/*  576 */       Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_BUFFER_RUNNING, BufferUtil.memoryRunning);
/*      */       
/*  578 */       if (VertexBuffer.useMemoryStat) {
/*      */         
/*  580 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT, VertexBuffer.memoryAllocatedGPU);
/*      */         
/*  582 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_CORE, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.CORE.ordinal()]);
/*  583 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_DEBUG, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.DEBUG.ordinal()]);
/*  584 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_TERRAIN, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.TERRAIN.ordinal()]);
/*  585 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_CAVE, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.CAVE.ordinal()]);
/*  586 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_SKY, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.SKY.ordinal()]);
/*  587 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_WATER, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.WATER.ordinal()]);
/*  588 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_VEGETATION, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.VEGETATION.ordinal()]);
/*  589 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_DECORATION, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.DECORATION.ordinal()]);
/*  590 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_MODEL, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.MODEL.ordinal()]);
/*  591 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_STRUCTURE, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.STRUCTURE.ordinal()]);
/*  592 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_EFFECT, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.EFFECT.ordinal()]);
/*  593 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_GUI, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.GUI.ordinal()]);
/*  594 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_CURRENT_PICK, VertexBuffer.memoryAllocatedGPUUsage[VertexBuffer.Usage.PICK.ordinal()]);
/*      */         
/*  596 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_PEAK, VertexBuffer.memoryPeakGPU);
/*  597 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_CURRENT, VertexBuffer.memoryAllocatedSystem);
/*  598 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_PEAK, VertexBuffer.memoryPeakSystem);
/*  599 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED, VertexBuffer.memorySysModified.get());
/*      */         
/*  601 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_CORE, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.CORE.ordinal()].get());
/*  602 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_DEBUG, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.DEBUG.ordinal()].get());
/*  603 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_TERRAIN, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.TERRAIN.ordinal()].get());
/*  604 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_CAVE, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.CAVE.ordinal()].get());
/*  605 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_SKY, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.SKY.ordinal()].get());
/*  606 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_WATER, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.WATER.ordinal()].get());
/*  607 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_VEGETATION, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.VEGETATION.ordinal()].get());
/*  608 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_DECORATION, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.DECORATION.ordinal()].get());
/*  609 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_MODEL, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.MODEL.ordinal()].get());
/*  610 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_STRUCTURE, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.STRUCTURE.ordinal()].get());
/*  611 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_EFFECT, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.EFFECT.ordinal()].get());
/*  612 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_GUI, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.GUI.ordinal()].get());
/*  613 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_SYS_MODIFIED_PICK, VertexBuffer.memorySysModifiedUsage[VertexBuffer.Usage.PICK.ordinal()].get());
/*      */         
/*  615 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED, VertexBuffer.memoryGPUModified.get());
/*      */         
/*  617 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_CORE, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.CORE.ordinal()].get());
/*  618 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_DEBUG, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.DEBUG.ordinal()].get());
/*  619 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_TERRAIN, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.TERRAIN.ordinal()].get());
/*  620 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_CAVE, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.CAVE.ordinal()].get());
/*  621 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_SKY, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.SKY.ordinal()].get());
/*  622 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_WATER, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.WATER.ordinal()].get());
/*  623 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_VEGETATION, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.VEGETATION.ordinal()].get());
/*  624 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_DECORATION, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.DECORATION.ordinal()].get());
/*  625 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_MODEL, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.MODEL.ordinal()].get());
/*  626 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_STRUCTURE, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.STRUCTURE.ordinal()].get());
/*  627 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_EFFECT, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.EFFECT.ordinal()].get());
/*  628 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_GUI, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.GUI.ordinal()].get());
/*  629 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_VBO_GPU_MODIFIED_PICK, VertexBuffer.memoryGPUModifiedUsage[VertexBuffer.Usage.PICK.ordinal()].get());
/*      */         
/*  631 */         VertexBuffer.resetRunningCounters();
/*      */       } 
/*  633 */       if (IndexBuffer.useMemoryStat) {
/*      */         
/*  635 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_IBO_GPU_CURRENT, IndexBuffer.memoryAllocatedGPU);
/*  636 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_IBO_GPU_PEAK, IndexBuffer.memoryPeakGPU);
/*  637 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_IBO_SYS_CURRENT, IndexBuffer.memoryAllocatedSystem);
/*  638 */         Debugs.setDebugValue((AbstractDebug)Debugs.MEMORY_IBO_SYS_PEAK, IndexBuffer.memoryPeakSystem);
/*      */       } 
/*      */       
/*  641 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT, Backend.primitiveCount);
/*      */       
/*  643 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_PLAYER, Backend.primitiveCountQueue[5]);
/*  644 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_TERRAIN, Backend.primitiveCountQueue[10]);
/*  645 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_CAVE, Backend.primitiveCountQueue[15]);
/*  646 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_SKY, Backend.primitiveCountQueue[20]);
/*  647 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_CAVE_OBJECTS, Backend.primitiveCountQueue[25]);
/*  648 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_STRUCTURES, Backend.primitiveCountQueue[30]);
/*  649 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_OBJECTS, Backend.primitiveCountQueue[31]);
/*  650 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_VEGETATION, Backend.primitiveCountQueue[32]);
/*  651 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_DECORATION, Backend.primitiveCountQueue[33]);
/*  652 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_GRASS, Backend.primitiveCountQueue[35]);
/*  653 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_WATER, Backend.primitiveCountQueue[40]);
/*  654 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_CAVE_TRANSPARENT, Backend.primitiveCountQueue[44]);
/*  655 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_TRANSPARENT, Backend.primitiveCountQueue[45]);
/*  656 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_WEATHER, Backend.primitiveCountQueue[55]);
/*  657 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_EFFECT, Backend.primitiveCountQueue[60]);
/*  658 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_PARTICLES, Backend.primitiveCountQueue[65]);
/*  659 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_PICK, Backend.primitiveCountQueue[70]);
/*  660 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_POSTPROCESS, Backend.primitiveCountQueue[75]);
/*  661 */       Debugs.setDebugValue((AbstractDebug)Debugs.PRIMITIVE_COUNT_HUD, Backend.primitiveCountQueue[80]);
/*      */       
/*  663 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT, Backend.triangleCount);
/*      */       
/*  665 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_PLAYER, Backend.triangleCountQueue[5]);
/*  666 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_TERRAIN, Backend.triangleCountQueue[10]);
/*  667 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_CAVE, Backend.triangleCountQueue[15]);
/*  668 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_SKY, Backend.triangleCountQueue[20]);
/*  669 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_CAVE_OBJECTS, Backend.triangleCountQueue[25]);
/*  670 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_STRUCTURES, Backend.triangleCountQueue[30]);
/*  671 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_OBJECTS, Backend.triangleCountQueue[31]);
/*  672 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_VEGETATION, Backend.triangleCountQueue[32]);
/*  673 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_DECORATION, Backend.triangleCountQueue[33]);
/*  674 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_GRASS, Backend.triangleCountQueue[35]);
/*  675 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_WATER, Backend.triangleCountQueue[40]);
/*  676 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_CAVE_TRANSPARENT, Backend.triangleCountQueue[44]);
/*  677 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_TRANSPARENT, Backend.triangleCountQueue[45]);
/*  678 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_WEATHER, Backend.triangleCountQueue[55]);
/*  679 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_EFFECT, Backend.triangleCountQueue[60]);
/*  680 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_PARTICLES, Backend.triangleCountQueue[65]);
/*  681 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_PICK, Backend.triangleCountQueue[70]);
/*  682 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_POSTPROCESS, Backend.triangleCountQueue[75]);
/*  683 */       Debugs.setDebugValue((AbstractDebug)Debugs.TRIANGLE_COUNT_HUD, Backend.triangleCountQueue[80]);
/*      */     } 
/*      */ 
/*      */     
/*  687 */     postFrame();
/*      */     
/*  689 */     Debugs.endDebugTimer(Debugs.FRAME_TIME);
/*      */     
/*  691 */     Debugs.endCycle(this.tickManager.getToProcess());
/*      */   }
/*      */ 
/*      */   
/*      */   private final void playLoadingMusic() {
/*      */     String startMusic;
/*  697 */     long x = System.currentTimeMillis() % 4L;
/*  698 */     if (x == 0L) {
/*  699 */       startMusic = "sound.music.song.longsummer";
/*  700 */     } else if (x == 1L) {
/*  701 */       startMusic = "sound.music.song.ridge";
/*  702 */     } else if (x == 2L) {
/*  703 */       startMusic = "sound.music.song.shores";
/*      */     } else {
/*  705 */       startMusic = "sound.music.song.inyoureyes";
/*  706 */     }  soundEngine.playMusic(startMusic, (SoundSource)new FixedSoundSource(1.0F, 1.0F, 1.0F), 0.5F, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean tick(boolean isConnected) {
/*  711 */     boolean hadFocus = this.hasFocus;
/*  712 */     this.hasFocus = this.gameWindow.hasFocus();
/*      */     
/*  714 */     if (hadFocus && !this.hasFocus)
/*      */     {
/*  716 */       releaseAll();
/*      */     }
/*      */     
/*  719 */     return this.tickManager.tick(isConnected, this.hasFocus);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void clear() {
/*  724 */     this.world.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   public final ServerConnectionListenerClass getConnectionListener() {
/*  729 */     return this.connectionListener;
/*      */   }
/*      */ 
/*      */   
/*      */   private final void performFirstConnection() {
/*  734 */     nextStartupPhase("Connecting ..");
/*      */     
/*  736 */     this.connectionListener = new ServerConnectionListenerClass(this, this.world);
/*      */     
/*  738 */     this.serverConnection = new SimpleServerConnectionClass(this.connectionListener);
/*  739 */     this.serverConnection.setLoginInfo(uname, passwrd, serverpasswrd, isExtraTileData);
/*      */     
/*  741 */     performConnection();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void performConnection() {
/*  746 */     int NUM_TRIES = 10;
/*  747 */     float TRY_SIZE = 0.1F;
/*      */     
/*  749 */     String connectionMessage = null;
/*      */ 
/*      */ 
/*      */     
/*  753 */     WurmEventListener startupListener = new WurmEventListener()
/*      */       {
/*      */         public void keyPressed(int keyCode, char keyChar) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void keyReleased(int keyCode, char keyChar) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void keyTyped(char keyChar) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void mouseDragged(int xMouse, int yMouse) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void mouseExited() {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void mouseMoved(int xMouse, int yMouse) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public boolean mousePressed(int xMouse, int yMouse, int button, int clickCount) {
/*  789 */           if (button == 0)
/*      */           {
/*  791 */             WurmClientBase.this.startupRenderer.checkMouseClick(xMouse, yMouse);
/*      */           }
/*  793 */           return true;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void mouseReleased(int xMouse, int yMouse, int button) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {}
/*      */       };
/*  806 */     getEventHandler().addListener(startupListener);
/*  807 */     this.hud.setVisible(false);
/*      */     
/*      */     try {
/*  810 */       for (int i = 0; i < 10; i++) {
/*      */         long retryTime;
/*  812 */         updateStartupProgress(0.1F * i);
/*      */ 
/*      */         
/*      */         try {
/*  816 */           this.serverConnection.disconnectAndConnectTo(WurmMain.getServerIp(), WurmMain.getServerPort());
/*      */ 
/*      */           
/*  819 */           this.serverConnection.sendSteamAuthTicket(false);
/*  820 */           int j = 0;
/*  821 */           long time = System.currentTimeMillis();
/*  822 */           String str = "Waiting for Steam authentication...";
/*  823 */           while (this.serverConnection.isConnecting()) {
/*      */             
/*  825 */             if (System.currentTimeMillis() - time > 10000L) {
/*      */               
/*  827 */               time = System.currentTimeMillis();
/*  828 */               steamHandler.cancelAuthTicket();
/*  829 */               this.serverConnection.sendSteamAuthTicket(false);
/*      */               
/*  831 */               str = "Retrying Steam authentication...";
/*      */             } 
/*  833 */             int len = str.length() - 2;
/*  834 */             j = (j + 1) % 30;
/*  835 */             startupMessage(str.substring(0, len + j / 10));
/*      */             
/*      */             try {
/*  838 */               Thread.sleep(100L);
/*      */             }
/*  840 */             catch (InterruptedException interruptedException) {}
/*      */ 
/*      */             
/*  843 */             serverUpdate();
/*      */           } 
/*      */ 
/*      */           
/*  847 */           if (!this.serverConnection.GetSteamAuthenticateSucces())
/*      */           {
/*  849 */             throw GameCrashedException.forConnectDenied(this.serverConnection.getSteamAuthenticateFailedMessage());
/*      */           }
/*      */ 
/*      */           
/*  853 */           this.serverConnection.login(steamHandler.getSteamIdAsString());
/*      */           
/*  855 */           j = 0;
/*      */           
/*  857 */           str = "Connecting to server...";
/*  858 */           while (this.serverConnection.isConnecting()) {
/*      */             
/*  860 */             int len = str.length() - 2;
/*  861 */             j = (j + 1) % 30;
/*  862 */             startupMessage(str.substring(0, len + j / 10));
/*      */             
/*      */             try {
/*  865 */               Thread.sleep(100L);
/*      */             }
/*  867 */             catch (InterruptedException interruptedException) {}
/*      */ 
/*      */             
/*  870 */             serverUpdate();
/*      */           } 
/*      */ 
/*      */           
/*  874 */           if (this.serverConnection.isLoggedIn()) {
/*      */ 
/*      */             
/*  877 */             startupMessage(this.serverConnection.getLoginStatus());
/*  878 */             getResourceManager().setDevMode(this.serverConnection.isDev());
/*  879 */             System.out.println("Login successful");
/*  880 */             updateStartupProgress(1.0F);
/*      */             
/*      */             return;
/*      */           } 
/*      */           
/*  885 */           retryTime = this.serverConnection.getRetryIn();
/*      */           
/*  887 */           if (retryTime == -1L)
/*      */           {
/*  889 */             throw GameCrashedException.forConnectDenied(this.serverConnection.getLoginStatus());
/*      */           }
/*  891 */           if (retryTime == -2L)
/*      */           {
/*  893 */             throw GameCrashedException.forConnectDenied(this.serverConnection.getLoginStatus());
/*      */           }
/*      */           
/*  896 */           connectionMessage = "Connection denied: <" + this.serverConnection.getLoginStatus() + ">";
/*      */         }
/*  898 */         catch (IOException e) {
/*      */ 
/*      */           
/*  901 */           retryTime = 180L;
/*  902 */           connectionMessage = "Network error: <" + e.getMessage() + ">";
/*  903 */           e.printStackTrace();
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  908 */         if (retryTime <= 0L)
/*      */         {
/*  910 */           retryTime = 300L;
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*  915 */         if (retryTime <= 0L) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  920 */         long nextRetry = System.currentTimeMillis() + retryTime * 1000L;
/*      */         
/*  922 */         this.startupRenderer.setIsReconnect(true);
/*  923 */         while (System.currentTimeMillis() < nextRetry && !this.startupRenderer.isRetryRequested()) {
/*      */           
/*  925 */           startupMessage(connectionMessage + " Trying again in " + ((nextRetry - System.currentTimeMillis()) / 1000L) + " seconds...");
/*      */ 
/*      */           
/*      */           try {
/*  929 */             Thread.sleep(100L);
/*      */           }
/*  931 */           catch (InterruptedException interruptedException) {}
/*      */         } 
/*      */ 
/*      */         
/*  935 */         this.startupRenderer.setIsReconnect(false);
/*      */       }
/*      */     
/*      */     } finally {
/*      */       
/*  940 */       this.hud.setVisible(true);
/*  941 */       getEventHandler().removeListener(startupListener);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  946 */     throw GameCrashedException.forDisconnect(connectionMessage);
/*      */   }
/*      */ 
/*      */   
/*      */   private final void initSoundEngine() {
/*  951 */     if (!Options.playAmbients.value())
/*      */     {
/*  953 */       soundEngine.toggleTimeOfDay();
/*      */     }
/*  955 */     if (!Options.playMusic.value())
/*      */     {
/*  957 */       soundEngine.toggleMusic();
/*      */     }
/*  959 */     if (!Options.playBuzz.value())
/*      */     {
/*  961 */       soundEngine.toggleBuzz();
/*      */     }
/*  963 */     if (!Options.playWeather.value())
/*      */     {
/*  965 */       soundEngine.toggleWeather();
/*      */     }
/*  967 */     SoundEngine.playFootsteps = Options.playFootsteps.value();
/*  968 */     SoundEngine.buzzLevel = Options.buzzLevel.value() / 100.0F;
/*  969 */     SoundEngine.footstepsLevel = Options.footStepsLevel.value() / 10.0F;
/*  970 */     SoundEngine.musicLevel = Options.musicsLevel.value() / 10.0F;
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
/*      */   private void fastClockWorkAround() {
/*  987 */     System.out.println("Starting workaround for fast running clocks");
/*  988 */     fastClockWorkaround = new Thread()
/*      */       {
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
/*      */         public void run()
/*      */         {
/*      */           try {
/* 1006 */             while (WurmClientBase.runFastClockWorkaroundThread)
/*      */             {
/*      */               
/*      */               try {
/* 1010 */                 Thread.sleep(2147483647L);
/*      */               }
/* 1012 */               catch (InterruptedException interruptedException) {}
/*      */             
/*      */             }
/*      */           
/*      */           }
/* 1017 */           catch (RuntimeException e) {
/*      */             
/* 1019 */             System.err.println("There was an error in the Fast Clock Workaround Thread " + e);
/* 1020 */             e.printStackTrace();
/*      */           } 
/* 1022 */           System.err.println("Fast Clock Workaround Thread exited.");
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   final void releaseAll() {
/* 1030 */     getEventHandler().releaseAll();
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
/*      */   public final int getXMouse() {
/* 1043 */     return getEventHandler().getXMouse();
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
/*      */   public final int getYMouse() {
/* 1056 */     return getEventHandler().getYMouse();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isMouseUnavailable() {
/* 1061 */     return getEventHandler().isMouseUnavailable();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void firstRender() {
/* 1066 */     String extensionString = GL11.glGetString(7939);
/* 1067 */     StringTokenizer st = new StringTokenizer(extensionString);
/*      */     
/* 1069 */     System.out.println("");
/* 1070 */     System.out.println("=== OpenGL information ===");
/*      */ 
/*      */     
/*      */     try {
/* 1074 */       System.out.println("LWJGL version: " + Sys.getVersion());
/*      */     }
/* 1076 */     catch (Throwable ex) {
/*      */       
/* 1078 */       System.out.println("LWJGL version: UNKNOWN (Error getting version number)");
/* 1079 */       ex.printStackTrace();
/*      */     } 
/*      */     
/* 1082 */     System.out.println("Adapter info: " + Display.getAdapter() + " (" + Display.getVersion() + ")");
/* 1083 */     System.out.println("OpenGL vendor: " + GL11.glGetString(7936));
/* 1084 */     System.out.println("OpenGL renderer: " + GL11.glGetString(7937));
/* 1085 */     System.out.println("OpenGL version: " + GL11.glGetString(7938));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1091 */     if (GL11.glGetString(7937).equals("GDI Generic"))
/*      */     {
/*      */       
/* 1094 */       throw GameCrashedException.forCrash("You have to install proper graphics drivers for your graphics card. Wurm requires support for OpenGL 1.3 or better.");
/*      */     }
/*      */     
/* 1097 */     System.out.println("OpenGL extensions:");
/* 1098 */     while (st.hasMoreTokens()) {
/*      */       
/* 1100 */       String ext = st.nextToken();
/* 1101 */       System.out.println("    " + ext);
/* 1102 */       extensions.add(ext);
/*      */     } 
/* 1104 */     int rbits = GL11.glGetInteger(3410);
/* 1105 */     int gbits = GL11.glGetInteger(3411);
/* 1106 */     int bbits = GL11.glGetInteger(3412);
/* 1107 */     int abits = GL11.glGetInteger(3413);
/* 1108 */     int dbits = GL11.glGetInteger(3414);
/* 1109 */     int sbits = GL11.glGetInteger(3415);
/* 1110 */     System.out.println("OpenGL pixel format: " + rbits + ":" + gbits + ":" + bbits + ":" + abits);
/* 1111 */     System.out.println("OpenGL depth format: " + dbits + ":" + sbits);
/* 1112 */     System.out.println("");
/*      */     
/* 1114 */     GLHelper.initialize();
/*      */     
/* 1116 */     checkSupportLevels();
/*      */     
/* 1118 */     Backend.initialize();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void lastRender() {
/* 1123 */     Backend.shutdown();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkSupportLevels() {
/* 1130 */     if (Options.useAutoMipMaps.disabled()) {
/*      */       
/* 1132 */       System.out.println("Automatic mipmaps disabled, enabling to allow capability test.");
/* 1133 */       Options.useAutoMipMaps.setInCore();
/*      */     } 
/* 1135 */     if (Options.useDepthClamping.disabled()) {
/*      */       
/* 1137 */       System.out.println("Depth clamping disabled, enabling to allow capability test.");
/* 1138 */       Options.useDepthClamping.setInCore();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1147 */     if (Options.megaTextureSize.value() == 0) {
/*      */       
/* 1149 */       System.out.println("Megatextures too small, increasing size.");
/* 1150 */       Options.megaTextureSize.set(2);
/*      */     } 
/*      */     
/* 1153 */     ContextCapabilities caps = GLContext.getCapabilities();
/* 1154 */     checkSupportGeneric(Options.useMultiDraw, "multidraw", caps.OpenGL14, caps.GL_EXT_multi_draw_arrays);
/* 1155 */     checkSupportGeneric(Options.useGLSL, "GLSL", caps.OpenGL20, caps.GL_ARB_shading_language_100);
/* 1156 */     checkSupportGeneric(Options.useFBO, "FBO", caps.OpenGL30, caps.GL_EXT_framebuffer_object);
/* 1157 */     checkSupportGeneric(Options.useVBO, "VBO", caps.OpenGL15, caps.GL_ARB_vertex_buffer_object);
/* 1158 */     checkSupportGeneric(Options.useOcclusionQueries, "occlusion query", caps.OpenGL15, caps.GL_ARB_occlusion_query);
/* 1159 */     checkSupportGeneric(Options.useAutoMipMaps, "automipmaps", caps.OpenGL14, caps.GL_SGIS_generate_mipmap);
/* 1160 */     checkSupportGeneric(Options.useNonPowerOfTwo, "NPOT textures", caps.OpenGL20, caps.GL_ARB_texture_non_power_of_two);
/* 1161 */     checkSupportGeneric(Options.useDepthClamping, "Depth clamping", caps.OpenGL32, caps.GL_ARB_depth_clamp);
/*      */     
/* 1163 */     checkSupportCompression(caps);
/*      */     
/* 1165 */     boolean crash = false;
/*      */ 
/*      */     
/* 1168 */     if (!Options.useGLSL.disabled())
/*      */ 
/*      */       
/*      */       try { 
/* 1172 */         String glslVersion = GL11.glGetString(35724);
/* 1173 */         if (glslVersion != null)
/*      */         
/* 1175 */         { System.out.println("GLSL version: " + glslVersion); }
/*      */         
/*      */         else
/*      */         
/* 1179 */         { System.out.println("Null GLSL version, disabling...");
/* 1180 */           Options.useGLSL.setDisabled();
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
/* 1248 */           int vboRamSize = 0; }  String glVendor = GL11.glGetString(7936); String glRenderer = GL11.glGetString(7937); boolean isATI = (glRenderer.contains("ATI") || glVendor.contains("ATI")); int maxUniformsReported = GL11.glGetInteger(35658); int maxUniforms = maxUniformsReported; if (isATI) maxUniforms /= 4;  System.out.println("GLSL max vertex uniforms: " + maxUniforms + " (" + maxUniformsReported + ")"); if (maxUniforms < 256) { System.out.println("  -> need at least 256 vectors, disabling GLSL support"); Options.useGLSL.setDisabled(); }  maxUniformsReported = GL11.glGetInteger(35657); maxUniforms = maxUniformsReported; if (isATI) maxUniforms /= 4;  System.out.println("GLSL max fragment uniforms: " + maxUniforms + " (" + maxUniformsReported + ")"); if (maxUniforms < 256) { System.out.println("  -> need at least 256 vectors, disabling GLSL support"); Options.useGLSL.setDisabled(); } else { int maxVaryingsReported = GL11.glGetInteger(35659); int maxVaryings = maxVaryingsReported; System.out.println("GLSL max varyings: " + maxVaryings + " (" + maxVaryingsReported + ")"); if (maxVaryings < 60) { System.out.println("  -> need at least 60 vectors, disabling GLSL support"); Options.useGLSL.setDisabled(); } else { int maxLights = (maxVaryings - 32) / 4; if (maxLights > 8) maxLights = 8;  if (maxLights > Options.maxShaderLights.value()) maxLights = Options.maxShaderLights.value();  System.out.println("GLSL max lights: " + maxLights + " (" + Options.maxShaderLights.value() + ")"); Shader.initializeDefines(maxLights); }  }  } catch (IllegalStateException e) { System.out.println("Error fetching GLSL version, disabling..."); Options.useGLSL.setDisabled(); }   boolean bool = false;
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
/*      */ 
/*      */   
/*      */   private void checkSupportGeneric(GLOption option, String name, boolean coreSupported, boolean extSupported) {
/* 1300 */     if (option.inCore() && !coreSupported) {
/*      */       
/* 1302 */       System.out.println("Core " + name + " not available.");
/* 1303 */       option.setInExtension();
/*      */     } 
/* 1305 */     if (option.inExtension() && !extSupported) {
/*      */       
/* 1307 */       System.out.println("Extension " + name + " not available.");
/* 1308 */       option.setDisabled();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private final void checkSupportCompression(ContextCapabilities caps) {
/* 1314 */     if (Options.useCompressedTexture.value() && !caps.GL_ARB_texture_compression) {
/*      */       
/* 1316 */       Options.useCompressedTexture.set(false);
/* 1317 */       System.out.println("Disabling compressed textures due to missing extension.");
/*      */     } 
/*      */     
/* 1320 */     if (Options.useCompressedTextureS3TC.value() && !caps.GL_EXT_texture_compression_s3tc) {
/*      */       
/* 1322 */       Options.useCompressedTextureS3TC.set(false);
/* 1323 */       System.out.println("Disabling S3TC compression due to missing extension.");
/*      */     } 
/*      */     
/* 1326 */     int maxSize = GL11.glGetInteger(3379);
/*      */     
/* 1328 */     while (Options.megaTextureSize.value() > 0) {
/*      */       
/* 1330 */       int size = Options.getTextureSize(Options.megaTextureSize);
/*      */       
/* 1332 */       if (size <= maxSize && TextureLoader.initProxyTexture(size)) {
/*      */         break;
/*      */       }
/*      */ 
/*      */       
/* 1337 */       System.out.println(size + "x" + size + " textures not supported, downscaling.");
/* 1338 */       Options.megaTextureSize.set(Options.megaTextureSize.value() - 1);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private final void handleSoundUpdate() {
/* 1344 */     CreatureCellRenderable carrier = this.world.getPlayer().getCarrierCreature();
/*      */     
/* 1346 */     if (carrier != null && this.world.getPlayer().isCommandingBoat()) {
/*      */       
/* 1348 */       if (!soundEngine.embarked)
/*      */       {
/* 1350 */         boolean inWater = false;
/* 1351 */         if (this.world.getPlayer().getPlayerBody().getLayer() >= 0) {
/*      */           
/* 1353 */           inWater = this.world.getNearTerrainBuffer().isInWater();
/*      */         }
/*      */         else {
/*      */           
/* 1357 */           inWater = this.world.getCaveBuffer().isInWater();
/*      */         } 
/* 1359 */         if (carrier.isLoaded())
/*      */         {
/* 1361 */           if (carrier.getModelWrapper().getBounds() != null)
/*      */           {
/* 1363 */             soundEngine.checkVehicleSound(inWater, carrier.getModelWrapper().getBounds().getSizeY(), 
/* 1364 */                 (this.world.getPlayer().getSpeed() > 0.1F));
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */       }
/* 1370 */       else if (carrier.getModelWrapper() != null)
/*      */       {
/* 1372 */         if (carrier.isLoaded())
/*      */         {
/* 1374 */           if (((this.world.getPlayer().getSpeed() > 0.1F)) != soundEngine.movingVehicle)
/*      */           {
/* 1376 */             boolean inWater = false;
/* 1377 */             if (this.world.getPlayer().getPlayerBody().getLayer() >= 0) {
/*      */               
/* 1379 */               inWater = this.world.getNearTerrainBuffer().isInWater();
/*      */             }
/*      */             else {
/*      */               
/* 1383 */               inWater = this.world.getCaveBuffer().isInWater();
/*      */             } 
/*      */ 
/*      */             
/* 1387 */             soundEngine.checkVehicleSound(inWater, carrier.getModelWrapper().getBounds().getSizeY(), 
/* 1388 */                 (this.world.getPlayer().getSpeed() > 0.1F));
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */       }
/*      */     
/*      */     }
/* 1396 */     else if (soundEngine.embarked) {
/*      */       
/* 1398 */       soundEngine.stopPersonalSounds();
/* 1399 */       soundEngine.embarked = false;
/* 1400 */       soundEngine.movingVehicle = false;
/*      */     } 
/*      */ 
/*      */     
/* 1404 */     if (this.world.isOwnBodyAdded())
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1412 */       soundEngine.updateAmbients(this.world.getPlayer().getPlayerBody().getCell().getXCenter(), this.world.getPlayer()
/* 1413 */           .getPlayerBody().getCell().getYCenter());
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
/*      */ 
/*      */   
/*      */   public final void screenshot(boolean isScreenhotTimelapse, long series, long id) {
/* 1431 */     int width = this.gameWindow.getWidth();
/* 1432 */     int height = this.gameWindow.getHeight();
/*      */     
/*      */     try {
/* 1435 */       GL11.glFlush();
/* 1436 */       GL11.glFinish();
/* 1437 */       GL11.glFlush();
/* 1438 */       GL11.glFinish();
/*      */       
/* 1440 */       float[] lData = new float[width * height * 3];
/* 1441 */       GL11.glReadBuffer(1029);
/* 1442 */       GL11.glPixelStorei(3333, 1);
/*      */       
/* 1444 */       GL11.glRasterPos2f(0.0F, 0.0F);
/* 1445 */       FloatBuffer lScreenshotBuffer = BufferUtil.newFloatBuffer(width * height * 3);
/* 1446 */       lScreenshotBuffer.rewind();
/* 1447 */       GL11.glReadPixels(0, 0, width, height, 6407, 5126, lScreenshotBuffer);
/* 1448 */       lScreenshotBuffer.rewind();
/* 1449 */       lScreenshotBuffer.limit(width * height * 3);
/* 1450 */       lScreenshotBuffer.get(lData);
/* 1451 */       BufferUtil.deallocate(lScreenshotBuffer);
/*      */       
/* 1453 */       BufferedImage bi = new BufferedImage(width, height, 1);
/* 1454 */       float[] flippedPixels = new float[width * height * 3];
/* 1455 */       for (int y = 0; y < height; y++) {
/* 1456 */         for (int x = 0; x < width; x++) {
/*      */           
/* 1458 */           int i = 0;
/* 1459 */           flippedPixels[(x + (height - y - 1) * width) * 3 + i] = lData[(x + y * width) * 3 + i++] * 255.0F;
/* 1460 */           flippedPixels[(x + (height - y - 1) * width) * 3 + i] = lData[(x + y * width) * 3 + i++] * 255.0F;
/* 1461 */           flippedPixels[(x + (height - y - 1) * width) * 3 + i] = lData[(x + y * width) * 3 + i++] * 255.0F;
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1466 */       bi.getRaster().setPixels(0, 0, width, height, flippedPixels);
/*      */ 
/*      */       
/* 1469 */       String fileFormat = Options.getScreenshotFileFomat();
/* 1470 */       Iterator<ImageWriter> it = ImageIO.getImageWritersByFormatName(fileFormat);
/* 1471 */       if (it.hasNext())
/*      */       {
/* 1473 */         File screenshotFile = null;
/*      */         
/* 1475 */         if (isScreenhotTimelapse) {
/*      */           
/* 1477 */           screenshotFile = profileManager.getScreenshotFileIncremental(series, id);
/*      */         }
/*      */         else {
/*      */           
/* 1481 */           screenshotFile = profileManager.getScreenshotFile();
/*      */         } 
/*      */         
/* 1484 */         ImageWriter writer = it.next();
/* 1485 */         FileImageOutputStream ios = new FileImageOutputStream(screenshotFile);
/* 1486 */         writer.setOutput(ios);
/*      */         
/* 1488 */         if ("jpg".equals(fileFormat)) {
/*      */           
/* 1490 */           JPEGImageWriteParam wp = (JPEGImageWriteParam)writer.getDefaultWriteParam();
/* 1491 */           wp.setCompressionMode(2);
/* 1492 */           wp.setCompressionQuality(0.89F);
/* 1493 */           wp.setOptimizeHuffmanTables(true);
/*      */           
/* 1495 */           IIOMetadata meta = writer.getDefaultImageMetadata(new ImageTypeSpecifier(bi), wp);
/*      */ 
/*      */           
/* 1498 */           IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree(meta.getNativeMetadataFormatName());
/* 1499 */           IIOMetadataNode sof = (IIOMetadataNode)root.getElementsByTagName("sof").item(0);
/* 1500 */           IIOMetadataNode spec = (IIOMetadataNode)sof.getElementsByTagName("componentSpec").item(0);
/* 1501 */           spec.setAttribute("HsamplingFactor", "1");
/* 1502 */           spec.setAttribute("VsamplingFactor", "1");
/*      */           
/* 1504 */           meta.setFromTree(meta.getNativeMetadataFormatName(), root);
/*      */           
/* 1506 */           IIOImage image = new IIOImage(bi, null, meta);
/* 1507 */           writer.write(null, image, wp);
/*      */         }
/*      */         else {
/*      */           
/* 1511 */           IIOImage image = new IIOImage(bi, null, null);
/* 1512 */           writer.write(null, image, null);
/*      */         } 
/*      */         
/* 1515 */         writer.dispose();
/* 1516 */         ios.close();
/* 1517 */         System.out.println("Saved screenshot to " + Computer.filterUsername(screenshotFile.toString()) + ".");
/*      */       }
/*      */     
/* 1520 */     } catch (Exception e) {
/*      */       
/* 1522 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void serverUpdate() throws IOException {
/* 1533 */     long startTime = 0L;
/* 1534 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/* 1536 */       startTime = System.nanoTime();
/*      */     }
/*      */     
/* 1539 */     this.serverConnection.update();
/*      */     
/* 1541 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*      */       
/* 1543 */       long lElapsedTime = (System.nanoTime() - startTime) / 1000L;
/*      */ 
/*      */       
/* 1546 */       if (lElapsedTime > 5000L)
/*      */       {
/* 1548 */         logger.finer("Using " + Thread.currentThread().getName() + " to call serverConnection.update() took " + lElapsedTime + " usecs");
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public WurmConsole getConsole() {
/* 1559 */     return this.console;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getLogContents() {
/* 1564 */     return WurmMain.getLogContents();
/*      */   }
/*      */ 
/*      */   
/*      */   public static void launch(Profile.PlayerProfile playerProfile, Resources resources, boolean shouldSubmitData) {
/* 1569 */     if (gameThread != null)
/*      */     {
/* 1571 */       throw GameCrashedException.forFailure("Game thread already running");
/*      */     }
/*      */     
/* 1574 */     profileManager = playerProfile;
/* 1575 */     resourceManager = resources;
/*      */     
/* 1577 */     WurmMain.logToFile(profileManager.getConsoleLog());
/*      */     
/* 1579 */     System.out.println();
/* 1580 */     System.out.println("=== Wurm options ===");
/* 1581 */     Options.dumpOptionValues();
/* 1582 */     System.out.println();
/*      */     
/* 1584 */     String threadName = "Wurm  main thread";
/* 1585 */     clientObject = new WurmClientBase();
/* 1586 */     gameThread = new Thread(clientObject, "Wurm  main thread");
/*      */     
/* 1588 */     if (logger.isLoggable(Level.CONFIG))
/*      */     {
/* 1590 */       logger.config("Going to run Wurm Game Client Thread at Priority: " + gameThread.getPriority());
/*      */     }
/* 1592 */     gameThread.start();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void run() {
/*      */     try {
/* 1600 */       this.gameWindow.initWindow();
/* 1601 */       runGame();
/* 1602 */       System.out.println("Quitting wurm cleanly");
/* 1603 */       performShutdown();
/*      */     }
/* 1605 */     catch (Throwable e) {
/*      */       
/* 1607 */       System.out.println("Execution aborted at connection " + this.connectionCount + ", iteration " + this.iterationCount);
/* 1608 */       System.out.println("Run time " + Stats.playTime.getCurrent() + ", local time " + new Date());
/* 1609 */       this.gameWindow.destroyWindow();
/*      */       
/* 1611 */       steamHandler.shutdownSteam();
/*      */       
/* 1613 */       processError(e, "while playing", this.serverConnection);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setExpectedTicks(int expectedTicks) {
/* 1619 */     this.tickManager.setExpectedTicks(expectedTicks);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void clearExpectedTicks() {
/* 1624 */     this.tickManager.clearExpectedTicks();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean isExtensionAvailable(String aExtensionToFind) {
/* 1634 */     return extensions.contains(aExtensionToFind);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void setExtraTileData(boolean extraTileData) {
/* 1645 */     isExtraTileData = extraTileData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getPassword() {
/* 1655 */     return passwrd;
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
/*      */   public static final void setPassword(String aPassword) {
/* 1668 */     passwrd = aPassword;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void setServerPassword(String serverPassword) {
/* 1679 */     serverpasswrd = serverPassword;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Profile.PlayerProfile getProfileManager() {
/* 1689 */     return profileManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Resources getResourceManager() {
/* 1697 */     if (resourceManager == null) {
/*      */ 
/*      */       
/* 1700 */       List<String> checkedPackNames = new ArrayList<>();
/* 1701 */       checkedPackNames.add("sound.jar");
/* 1702 */       checkedPackNames.add("pmk.jar");
/* 1703 */       checkedPackNames.add("graphics.jar");
/* 1704 */       resourceManager = new Resources(GlobalData.getPackDirectory(), checkedPackNames);
/*      */     } 
/* 1706 */     return resourceManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ComputedTextureLoader getTextureLoader() {
/* 1714 */     return textureLoader;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getUsername() {
/* 1724 */     return uname;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void setUsername(String aUsername) {
/* 1735 */     uname = aUsername;
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleServerConnectionClass getServerConnection() {
/* 1740 */     return this.serverConnection;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final LwjglClient getGameWindow() {
/* 1745 */     return clientObject.gameWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void setWindowDirty(boolean dirty) {
/* 1750 */     windowDirty.set(dirty);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean isWindowDirty() {
/* 1755 */     return windowDirty.get();
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void processError(Throwable e, String where) {
/* 1760 */     processError(e, where, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void processError(Throwable e, String where, SimpleServerConnectionClass serverConnection) {
/* 1766 */     if (e instanceof GameCrashedException) {
/*      */       
/* 1768 */       switch (((GameCrashedException)e).getMode()) {
/*      */         
/*      */         case GAME_CRASH:
/* 1771 */           Stats.crashes.add(1);
/* 1772 */           if (e.getCause() != null) {
/*      */             
/* 1774 */             ErrorReporterPanel.crashed(e.getCause(), e.getMessage());
/*      */             
/*      */             break;
/*      */           } 
/* 1778 */           ErrorReporterPanel.crashed(e, null);
/*      */           break;
/*      */         
/*      */         case DISCONNECTED:
/* 1782 */           Stats.disconnects.add(1);
/* 1783 */           ErrorReporterPanel.disconnected(e);
/*      */           break;
/*      */         case CONNECT_DENIED:
/* 1786 */           Stats.failedLogins.add(1);
/* 1787 */           if (serverConnection != null)
/*      */           {
/* 1789 */             serverConnection.disconnect("Could not login to server");
/*      */           }
/* 1791 */           ErrorReporterPanel.connectDenied(e.getMessage());
/*      */           break;
/*      */         case FAILED_ASSERT:
/* 1794 */           ErrorReporterPanel.failed(e);
/*      */           break;
/*      */         case WRONG_VERSION:
/* 1797 */           ErrorReporterPanel.wrongVersion(e);
/*      */           break;
/*      */       } 
/*      */ 
/*      */ 
/*      */     
/* 1803 */     } else if (e instanceof org.lwjgl.LWJGLException) {
/*      */       
/* 1805 */       Stats.crashes.add(1);
/* 1806 */       ErrorReporterPanel.crashed(e, "Unexpected GL error " + where);
/*      */     }
/*      */     else {
/*      */       
/* 1810 */       Stats.crashes.add(1);
/* 1811 */       ErrorReporterPanel.crashed(e, "Unexpected crash " + where);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void performShutdown() {
/* 1817 */     System.out.println("Time is " + (new Date()).toString());
/* 1818 */     System.out.println("Performing final cleanup after playing " + Stats.playTime.getCurrent());
/*      */     
/* 1820 */     if (profileManager != null)
/*      */     {
/* 1822 */       profileManager.handleGameQuit();
/*      */     }
/* 1824 */     if (clientObject != null && clientObject.serverConnection != null)
/*      */     {
/* 1826 */       clientObject.serverConnection.disconnect("Closing client");
/*      */     }
/* 1828 */     if (clientObject != null && clientObject.gameWindow != null)
/*      */     {
/* 1830 */       clientObject.gameWindow.destroyWindow();
/*      */     }
/* 1832 */     if (soundEngine != null)
/*      */     {
/* 1834 */       soundEngine.shutDown();
/*      */     }
/* 1836 */     ColladaDataLoader.getInstance().shutdown();
/* 1837 */     WOMDataLoader.getInstance().shutdown();
/*      */     
/* 1839 */     ColladaAnimationHandler.getInstance().shutdown();
/*      */     
/* 1841 */     if (jobManager != null)
/* 1842 */       jobManager.shutdown(); 
/* 1843 */     jobManager = null;
/*      */     
/* 1845 */     runFastClockWorkaroundThread = false;
/* 1846 */     if (fastClockWorkaround != null)
/*      */     {
/* 1848 */       fastClockWorkaround.interrupt();
/*      */     }
/*      */     
/* 1851 */     System.out.println("Running garbage collector...");
/* 1852 */     System.gc();
/*      */     
/* 1854 */     System.out.println("Running finalization...");
/* 1855 */     System.runFinalization();
/*      */     
/* 1857 */     System.out.println("Goodbye.");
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
/* 1879 */     if (steamHandler != null)
/*      */     {
/* 1881 */       steamHandler.shutdownSteam();
/*      */     }
/*      */     
/* 1884 */     System.out.println("Exit.");
/*      */     
/* 1886 */     System.exit(0);
/*      */     
/* 1888 */     System.out.println("I'm dead!");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void preloadAssets() {
/* 1896 */     this.renderer.preloadAssets(true);
/*      */   }
/*      */ 
/*      */   
/*      */   public WurmEventHandler getEventHandler() {
/* 1901 */     return this.eventHandler;
/*      */   }
/*      */ 
/*      */   
/*      */   public static URL getResource(String s) {
/* 1906 */     if (s.startsWith("/")) s = s.substring(1); 
/* 1907 */     return WurmClientBase.class.getResource(s);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\WurmClientBase.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */