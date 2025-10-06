/*      */ package com.wurmonline.client.renderer;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.console.ActionClass;
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.TerrainChangeListener;
/*      */ import com.wurmonline.client.game.TerrainDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.job.JobCompletionCallback;
/*      */ import com.wurmonline.client.job.JobManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.backend.BackBuffer;
/*      */ import com.wurmonline.client.renderer.backend.FBO;
/*      */ import com.wurmonline.client.renderer.backend.GLPooler;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.Pipeline;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.SkyQueue;
/*      */ import com.wurmonline.client.renderer.backend.Target;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.cave.CaveRender;
/*      */ import com.wurmonline.client.renderer.cave.CaveWallPicker;
/*      */ import com.wurmonline.client.renderer.cell.Cell;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderer;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.EffectRender;
/*      */ import com.wurmonline.client.renderer.light.DebugMouseLight;
/*      */ import com.wurmonline.client.renderer.mesh.MeshInstanceManager;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelRender;
/*      */ import com.wurmonline.client.renderer.particles.AlphaParticle;
/*      */ import com.wurmonline.client.renderer.particles.BatchParticleRenderer;
/*      */ import com.wurmonline.client.renderer.particles.Bird;
/*      */ import com.wurmonline.client.renderer.particles.Fish;
/*      */ import com.wurmonline.client.renderer.particles.Particle;
/*      */ import com.wurmonline.client.renderer.particles.ParticleRenderer;
/*      */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*      */ import com.wurmonline.client.renderer.shadow.VarianceShadowMap;
/*      */ import com.wurmonline.client.renderer.terrain.AdvancedWaterRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.BasicWaterRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainTexture;
/*      */ import com.wurmonline.client.renderer.terrain.WaterRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.decorator.DecorationRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.decorator.decorators.TileDecorator;
/*      */ import com.wurmonline.client.renderer.terrain.sky.SkyRenderer;
/*      */ import com.wurmonline.client.renderer.terrain.weather.SkyOcclusion;
/*      */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*      */ import com.wurmonline.client.renderer.terrain.weather.WeatherControls;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.timing.IFloat;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.math.Quaternion;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.math.Vector;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.atomic.AtomicInteger;
/*      */ import java.util.logging.Logger;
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
/*      */ 
/*      */ public final class WorldRender
/*      */   implements JobCompletionCallback
/*      */ {
/*   89 */   private static final Logger logger = Logger.getLogger(WorldRender.class.getName());
/*      */   
/*      */   private static final int TILE_TICKS = 8;
/*      */   
/*      */   private static final int TILE_TICK_RADUS = 24;
/*      */   
/*      */   private static final int MAX_PICK_DISTANCE = 150;
/*      */   
/*      */   private static final int ZOOM_PICK_DISTANCE = 1024;
/*      */   
/*      */   private static final int ZOOMED_FOV = 20;
/*      */   private static final double DEGREES_TO_RADIANS = 0.017453292519943295D;
/*      */   private static final int RENDER_CHUNK_SIZE = 500;
/*      */   private final World world;
/*      */   private final SkyRenderer skyRenderer;
/*  104 */   private int nearNormalTextureId = -1;
/*      */   
/*  106 */   private int distantNormalTextureId = -1;
/*      */   
/*      */   private final DecorationRenderer grassRenderer;
/*      */   
/*      */   private DeferredRenderer deferredRenderer;
/*      */   
/*      */   private FramePostProcessing framePostProcessor;
/*      */   
/*      */   private final MeshInstanceManager meshInstanceManager;
/*      */   
/*      */   private final WaterRenderer waterRenderer;
/*      */   
/*      */   private final PostProcessRenderer postprocessRenderer;
/*      */   
/*      */   private final ParticleRenderer particleRenderer;
/*      */   
/*      */   private final EffectRender effectRenderer;
/*      */   
/*      */   private final CellRenderer cellRenderer;
/*      */   
/*      */   private final CaveRender caveRenderer;
/*      */   
/*      */   private final TerrainRenderer terrainRenderer;
/*      */   
/*      */   private final PickRenderer pickRenderer;
/*      */   
/*      */   private final VarianceShadowMap shadowMapRenderer;
/*      */   private boolean nearNormalTextureDirty;
/*      */   private boolean distantNormalTextureDirty;
/*      */   private boolean waterVisible;
/*      */   private float xPlayer;
/*      */   private float yPlayer;
/*      */   private float hPlayer;
/*      */   private float hPlayerBase;
/*      */   private float cameraX;
/*      */   private float cameraY;
/*      */   private float cameraZ;
/*      */   private float cameraRotX;
/*      */   private float cameraRotY;
/*      */   private boolean freeCamera = false;
/*  146 */   private final IFloat pickFade = new IFloat();
/*      */ 
/*      */   
/*      */   private PickableUnit pickedItem;
/*      */ 
/*      */   
/*      */   private PickableUnit lastPickedItem;
/*      */   
/*  154 */   private final RenderVector cameraOffset = new RenderVector();
/*      */   
/*      */   private long createTime;
/*      */   
/*      */   private boolean hasPickPending;
/*  159 */   private volatile int pickJob = -1;
/*      */   
/*      */   private volatile boolean pickDone = false;
/*      */   
/*      */   Target targetRender;
/*      */   
/*      */   Target targetScreen;
/*      */   
/*      */   final Pipeline pipelineWorldDeferred;
/*      */   
/*      */   final Pipeline pipelineWorldForward;
/*      */   
/*      */   final Pipeline pipelineScreen;
/*      */   
/*      */   final Matrix projectionMatrixWorld;
/*      */   
/*      */   final Matrix viewMatrixWorld;
/*      */   
/*      */   final Matrix viewMatrixWorldRender;
/*      */   
/*      */   final Matrix viewMatrixSkyRender;
/*      */   
/*      */   final Queue queueSkyWorld;
/*      */   
/*      */   final Queue queueTerrain;
/*      */   
/*      */   final Queue queueCave;
/*      */   
/*      */   final Queue queueCaveObjects;
/*      */   final Queue queueCaveObjectsTransparent;
/*      */   final Queue queueCellObjects;
/*      */   final Queue queueCellObjectsTransparent;
/*      */   final Queue queueCellStructures;
/*      */   final Queue queueCellVegetation;
/*      */   final Queue queueCellDecoration;
/*      */   final Queue queueGrass;
/*      */   final Queue queueWater;
/*      */   final Queue queueParticles;
/*      */   final Queue queueParticlesSolid;
/*      */   final Queue queueParticlesSolidWater;
/*      */   final Queue queueEffect;
/*      */   final Queue queueWeather;
/*      */   final Queue queuePlayer;
/*      */   final Queue queuePostProcess;
/*      */   final Queue queuePick;
/*      */   final Queue queueOcclusion;
/*      */   final Queue queueItemPlacer;
/*      */   final Queue queueActivity;
/*      */   final Queue queueDebug;
/*      */   final Queue queuePostFrame;
/*      */   final Matrix projectionMatrixReflection;
/*      */   final Matrix viewMatrixReflection;
/*      */   final Matrix viewMatrixReflectionRender;
/*      */   final Matrix playerModelMatrix;
/*      */   final Matrix projectionMatrixPick;
/*      */   final Matrix viewMatrixPick;
/*      */   final Matrix viewMatrixPickRender;
/*      */   final Matrix projectionMatrixPostProcess;
/*      */   final Transform viewTransformWorld;
/*      */   final Transform viewTransformWorldRender;
/*      */   final Transform viewTransformReflect;
/*      */   final Transform viewTransformReflectRender;
/*      */   final Transform viewTransformPick;
/*      */   final Transform viewTransformPickRender;
/*      */   final Transform playerTransform;
/*      */   final Quaternion playerModelViewRotate;
/*  225 */   final AtomicInteger numJobs = new AtomicInteger(0);
/*      */   
/*      */   private final PickRenderer.CustomPickFillRender customPickFill;
/*      */   
/*      */   private final PickRenderer.CustomPickFillDepthRender customPickFillDepth;
/*      */   
/*      */   private final PickRenderer.CustomPickOutlineRender customPickOutline;
/*      */   final Color skyShadowColor;
/*  233 */   static final boolean cullingCompatible = (GLContext.getCapabilities()).OpenGL20;
/*      */   
/*  235 */   float renderOriginX = 0.0F;
/*  236 */   float renderOriginY = 0.0F;
/*      */   
/*  238 */   int xMouse = 0;
/*  239 */   int yMouse = 0;
/*      */   
/*      */   private final ItemPlacer itemPlacer;
/*      */   
/*      */   private final FishingSystem fishingSystem;
/*      */   
/*      */   private DebugMouseLight debugLight;
/*      */   
/*      */   private final boolean useDeferredShading;
/*      */   
/*      */   public WorldRender(World world, WurmClientBase progressListener) {
/*  250 */     this.world = world;
/*      */     
/*  252 */     if (useAdvancedWater()) {
/*  253 */       this.waterRenderer = (WaterRenderer)new AdvancedWaterRenderer(this);
/*      */     } else {
/*  255 */       this.waterRenderer = (WaterRenderer)new BasicWaterRenderer(this);
/*      */     } 
/*  257 */     this.world.setWorldRenderer(this);
/*      */     
/*  259 */     this.useDeferredShading = GLHelper.useDeferredShading();
/*      */     
/*  261 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE, Debugs.RENDER_WORLD_TERRAIN_TEXTURE);
/*  262 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_QUEUE, Debugs.RENDER_WORLD_TERRAIN_TEXTURE_QUEUE);
/*  263 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_FLUSH, Debugs.RENDER_WORLD_TERRAIN_TEXTURE_FLUSH);
/*      */     
/*  265 */     world.getNearTerrainBuffer().setWorldRenderer(this);
/*  266 */     world.getDistantTerrainBuffer().setWorldRenderer(this);
/*      */     
/*  268 */     Weather.getInstance().setSky(world.getSky());
/*  269 */     Weather.getInstance().setWeather(0.5F, 0.0F, 0.0F, 0.3F, 0.8F, 20.0F);
/*  270 */     this.skyRenderer = new SkyRenderer(world);
/*  271 */     this.skyRenderer.init();
/*      */     
/*  273 */     ColorPicker.init();
/*      */     
/*  275 */     this.meshInstanceManager = new MeshInstanceManager();
/*      */     
/*  277 */     this.particleRenderer = (ParticleRenderer)new BatchParticleRenderer(world);
/*  278 */     AlphaParticle.batchRender = this.particleRenderer instanceof BatchParticleRenderer;
/*  279 */     CustomParticleEffect.batchRender = this.particleRenderer instanceof BatchParticleRenderer;
/*      */     
/*  281 */     this.effectRenderer = new EffectRender(world);
/*  282 */     this.caveRenderer = new CaveRender(world);
/*  283 */     this.terrainRenderer = new TerrainRenderer(world, this, progressListener);
/*  284 */     this.pickRenderer = new PickRenderer(world, ColorPicker.getPipeline(), this, this.caveRenderer, this.skyRenderer);
/*      */     
/*  286 */     this.grassRenderer = new DecorationRenderer(world);
/*  287 */     world.getNearTerrainBuffer().addListener((TerrainChangeListener)this.grassRenderer);
/*      */     
/*  289 */     this.cellRenderer = new CellRenderer(world);
/*  290 */     world.setCellRenderer(this.cellRenderer);
/*      */     
/*  292 */     this.postprocessRenderer = new PostProcessRenderer(world);
/*      */ 
/*      */     
/*  295 */     this.targetScreen = (Target)new BackBuffer();
/*      */     
/*  297 */     if (this.useDeferredShading) {
/*      */       
/*  299 */       this.deferredRenderer = new DeferredRenderer(world);
/*  300 */       this.targetRender = (Target)this.deferredRenderer.createRenderTarget();
/*  301 */       this.framePostProcessor = new FramePostProcessing(world, this.deferredRenderer);
/*      */     } else {
/*      */       
/*  304 */       this.targetRender = this.targetScreen;
/*      */     } 
/*  306 */     this.pipelineWorldForward = new Pipeline(this.targetRender);
/*      */     
/*  308 */     if (this.useDeferredShading) {
/*      */       
/*  310 */       this.pipelineWorldDeferred = new Pipeline(this.targetRender);
/*  311 */       this.pipelineWorldDeferred.setIsDeferred(true);
/*  312 */       this.pipelineWorldDeferred.setUseModern(true);
/*  313 */       this.pipelineWorldForward.setUseModern(true);
/*      */     }
/*      */     else {
/*      */       
/*  317 */       this.pipelineWorldDeferred = this.pipelineWorldForward;
/*      */     } 
/*  319 */     this.pipelineScreen = new Pipeline(this.targetScreen);
/*      */     
/*  321 */     this.projectionMatrixWorld = new Matrix();
/*  322 */     this.viewMatrixWorld = new Matrix();
/*  323 */     this.viewMatrixWorldRender = new Matrix();
/*      */     
/*  325 */     this.viewMatrixSkyRender = new Matrix();
/*      */     
/*  327 */     this.projectionMatrixReflection = new Matrix();
/*  328 */     this.viewMatrixReflection = new Matrix();
/*  329 */     this.viewMatrixReflectionRender = new Matrix();
/*      */     
/*  331 */     this.projectionMatrixPick = new Matrix();
/*  332 */     this.viewMatrixPick = new Matrix();
/*  333 */     this.viewMatrixPickRender = new Matrix();
/*      */     
/*  335 */     this.projectionMatrixPostProcess = new Matrix();
/*      */     
/*  337 */     this.viewTransformWorld = new Transform();
/*  338 */     this.viewTransformWorldRender = new Transform();
/*  339 */     this.viewTransformReflect = new Transform();
/*  340 */     this.viewTransformReflectRender = new Transform();
/*  341 */     this.viewTransformPick = new Transform();
/*  342 */     this.viewTransformPickRender = new Transform();
/*  343 */     this.playerTransform = new Transform();
/*      */     
/*  345 */     this.playerModelViewRotate = new Quaternion();
/*  346 */     this.playerModelViewRotate.fromAngles((float)Math.toRadians(-4.0D), 0.0F, 0.0F);
/*      */     
/*  348 */     this.queueSkyWorld = (Queue)new SkyQueue(2048);
/*  349 */     this.pipelineWorldForward.addQueue(20, this.queueSkyWorld);
/*      */     
/*  351 */     this.queueTerrain = new Queue(512, false);
/*  352 */     this.pipelineWorldDeferred.addQueue(10, this.queueTerrain);
/*      */     
/*  354 */     this.queueCave = new Queue(2048, false);
/*  355 */     this.pipelineWorldDeferred.addQueue(15, this.queueCave);
/*      */     
/*  357 */     this.queueCaveObjects = new Queue(256, false);
/*  358 */     this.pipelineWorldDeferred.addQueue(25, this.queueCaveObjects);
/*      */     
/*  360 */     this.queueCaveObjectsTransparent = new Queue(256, false);
/*  361 */     this.pipelineWorldForward.addQueue(44, this.queueCaveObjectsTransparent);
/*      */     
/*  363 */     this.queueCellObjects = new Queue(2048, true);
/*  364 */     this.pipelineWorldDeferred.addQueue(31, this.queueCellObjects);
/*      */     
/*  366 */     this.queueCellObjectsTransparent = new Queue(2048, true);
/*  367 */     this.pipelineWorldForward.addQueue(45, this.queueCellObjectsTransparent);
/*      */     
/*  369 */     this.queueCellStructures = new Queue(8192, true);
/*  370 */     this.pipelineWorldDeferred.addQueue(30, this.queueCellStructures);
/*      */     
/*  372 */     this.queueCellVegetation = new Queue(2048, true);
/*  373 */     this.pipelineWorldDeferred.addQueue(32, this.queueCellVegetation);
/*      */     
/*  375 */     this.queueCellDecoration = new Queue(2048, true);
/*  376 */     this.pipelineWorldDeferred.addQueue(33, this.queueCellDecoration);
/*      */     
/*  378 */     this.queueGrass = new Queue(1024, true);
/*  379 */     this.pipelineWorldDeferred.addQueue(35, this.queueGrass);
/*      */     
/*  381 */     this.queueWater = new Queue(32, false);
/*  382 */     this.pipelineWorldForward.addQueue(40, this.queueWater);
/*      */     
/*  384 */     this.queueParticles = new Queue(8192, false);
/*  385 */     this.pipelineWorldForward.addQueue(65, this.queueParticles);
/*      */     
/*  387 */     this.queueParticlesSolid = new Queue(8192, false);
/*  388 */     this.pipelineWorldForward.addQueue(37, this.queueParticlesSolid);
/*      */     
/*  390 */     this.queueParticlesSolidWater = new Queue(1024, false);
/*  391 */     this.pipelineWorldDeferred.addQueue(38, this.queueParticlesSolidWater);
/*      */     
/*  393 */     this.queueWeather = new Queue(16, false);
/*  394 */     this.pipelineWorldForward.addQueue(55, this.queueWeather);
/*      */     
/*  396 */     this.queueEffect = new Queue(2048, false);
/*  397 */     this.pipelineWorldForward.addQueue(60, this.queueEffect);
/*      */     
/*  399 */     this.queuePlayer = new Queue(32, false);
/*  400 */     this.pipelineWorldDeferred.addQueue(5, this.queuePlayer);
/*      */     
/*  402 */     this.queueDebug = new Queue(1024, true);
/*  403 */     this.pipelineWorldForward.addQueue(36, this.queueDebug);
/*      */     
/*  405 */     this.queuePick = new Queue(16, false);
/*  406 */     this.pipelineWorldForward.addQueue(70, this.queuePick);
/*      */     
/*  408 */     this.queueOcclusion = new Queue(256, false);
/*  409 */     this.pipelineWorldForward.addQueue(50, this.queueOcclusion);
/*      */     
/*  411 */     this.queuePostProcess = new Queue(32, false);
/*  412 */     this.pipelineWorldForward.addQueue(75, this.queuePostProcess);
/*      */     
/*  414 */     this.queueItemPlacer = new Queue(32, false);
/*  415 */     this.pipelineWorldForward.addQueue(45, this.queueItemPlacer);
/*      */     
/*  417 */     this.queueActivity = new Queue(32, true);
/*  418 */     this.pipelineWorldDeferred.addQueue(34, this.queueActivity);
/*      */     
/*  420 */     this.pipelineWorldForward.timeDebugMergeAndSort = Debugs.RENDER_WORLD_MERGEANDSORT;
/*  421 */     this.pipelineWorldForward.timeDebugFlush = Debugs.RENDER_WORLD_FLUSH;
/*      */     
/*  423 */     this.pipelineWorldForward.timeDebugMergeAndSort = Debugs.RENDER_WORLD_MERGEANDSORT;
/*  424 */     this.pipelineWorldForward.timeDebugFlush = Debugs.RENDER_WORLD_FLUSH;
/*      */     
/*  426 */     this.pipelineWorldDeferred.timeDebugMergeAndSort = Debugs.RENDER_WORLD_MERGEANDSORT;
/*  427 */     this.pipelineWorldDeferred.timeDebugFlush = Debugs.RENDER_WORLD_FLUSH;
/*      */     
/*  429 */     this.queuePostFrame = new Queue(8, false);
/*  430 */     this.pipelineScreen.addQueue(75, this.queuePostFrame);
/*      */     
/*  432 */     this.createTime = System.currentTimeMillis();
/*      */     
/*  434 */     this.playerModelMatrix = new Matrix();
/*  435 */     this.skyShadowColor = new Color();
/*  436 */     this.hasPickPending = false;
/*  437 */     this.pickJob = -1;
/*      */     
/*  439 */     this.pickRenderer.getClass(); this.customPickFill = new PickRenderer.CustomPickFillRender(this.pickRenderer);
/*  440 */     this.pickRenderer.getClass(); this.customPickFillDepth = new PickRenderer.CustomPickFillDepthRender(this.pickRenderer);
/*  441 */     this.pickRenderer.getClass(); this.customPickOutline = new PickRenderer.CustomPickOutlineRender(this.pickRenderer);
/*      */     
/*  443 */     VarianceShadowMap shadowRenderer = (!Options.useGLSL.disabled() && !Options.useVBO.disabled() && Options.shadowLevel.value() > 0) ? new VarianceShadowMap(this) : null;
/*  444 */     if (shadowRenderer == null || !shadowRenderer.isSupported()) {
/*      */       
/*  446 */       this.shadowMapRenderer = null;
/*  447 */       Options.shadowLevel.set(0);
/*      */     }
/*      */     else {
/*      */       
/*  451 */       this.shadowMapRenderer = shadowRenderer;
/*      */     } 
/*      */     
/*  454 */     if (GLHelper.useDeferredShading() || (SkyOcclusion.isAvailable() && Options.prettyWeather.value()))
/*      */     {
/*  456 */       SkyOcclusion.initialize(world);
/*      */     }
/*      */     
/*  459 */     this.itemPlacer = new ItemPlacer(world);
/*      */     
/*  461 */     this.fishingSystem = new FishingSystem(world);
/*      */ 
/*      */     
/*  464 */     preloadAssets(false);
/*      */     
/*  466 */     TilePicker.loadResources();
/*  467 */     ColladaModelRender.init();
/*      */     
/*  469 */     if (Options.USE_DEV_DEBUG) {
/*      */       
/*  471 */       world.getWeather().setIgnoreWeather(true);
/*  472 */       (new WeatherControls(world)).start();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean useAdvancedWater() {
/*  478 */     return GLHelper.useDeferredShading();
/*      */   }
/*      */ 
/*      */   
/*      */   public void clear() {
/*  483 */     this.effectRenderer.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  488 */     int x = this.world.getPlayerCurrentTileX();
/*  489 */     int y = this.world.getPlayerCurrentTileY();
/*      */     
/*  491 */     Debugs.startAccumulator(Debugs.ACC_TICK_RENDERER_GRASS);
/*  492 */     this.grassRenderer.gameTick();
/*  493 */     Debugs.stopAccumulator(Debugs.ACC_TICK_RENDERER_GRASS);
/*      */     
/*  495 */     Debugs.startAccumulator(Debugs.ACC_TICK_RENDERER_DECORATOR);
/*  496 */     for (int i = 0; i < 8; i++) {
/*      */       
/*  498 */       int xTile = x + (int)(Math.random() * 24.0D * 2.0D - 24.0D);
/*  499 */       int yTile = y + (int)(Math.random() * 24.0D * 2.0D - 24.0D);
/*      */       
/*  501 */       TileDecorator decorator = TileDecorator.getTileDecorators(this.world, xTile, yTile);
/*  502 */       if (decorator != null)
/*  503 */         decorator.gameTick(); 
/*      */     } 
/*  505 */     Debugs.stopAccumulator(Debugs.ACC_TICK_RENDERER_DECORATOR);
/*      */     
/*  507 */     if (Math.random() < ((Weather.getInstance()).sky.getDayFactor() * 0.005F * this.world.getSeasonManager().getSeasonProperties().getBirdRate())) {
/*      */       
/*  509 */       int birdDistanceRange = 1024;
/*  510 */       int birdHeightRange = 200;
/*      */       
/*  512 */       float xB = (x * 4) + (float)(Math.random() - 0.5D) * 1024.0F;
/*  513 */       float yB = (y * 4) + (float)(Math.random() - 0.5D) * 1024.0F;
/*      */       
/*  515 */       float hB = this.world.getNearTerrainBuffer().getInterpolatedHeight(xB, yB) + (float)(Math.random() + Math.random() + 0.25D) * 200.0F;
/*  516 */       addParticle((Particle)new Bird(this.world, this.world.getLightManager(0), xB, yB, hB));
/*      */     } 
/*      */     
/*  519 */     if (Math.random() < 0.05999999865889549D) {
/*      */       
/*  521 */       int fishDistanceRange = 64;
/*  522 */       int fishHeightRange = 4;
/*      */       
/*  524 */       float xB = (x * 4) + (float)(Math.random() - 0.5D) * 64.0F;
/*  525 */       float yB = (y * 4) + (float)(Math.random() - 0.5D) * 64.0F;
/*  526 */       float hB = -((float)(Math.random() + Math.random())) * 4.0F;
/*  527 */       addParticle((Particle)new Fish(this.world, this.world.getLightManager(0), xB, yB, hB));
/*      */     } 
/*      */     
/*  530 */     this.waterRenderer.tick();
/*  531 */     this.skyRenderer.tick();
/*  532 */     this.particleRenderer.tick();
/*  533 */     this.effectRenderer.tick();
/*  534 */     this.world.getWeather().tick();
/*      */     
/*  536 */     if (this.debugLight != null) {
/*  537 */       this.debugLight.gameTick();
/*      */     }
/*  539 */     this.pickFade.setValue(this.pickFade.getValue() * 0.8F);
/*      */ 
/*      */     
/*  542 */     StateUniformManager.get().setWind((this.world.getWeather()).xWind, 0.0F, (this.world.getWeather()).yWind, (this.world.getWeather()).windForce);
/*      */     
/*  544 */     StateUniformManager.get().setPlayerPos(getCameraX() - this.world.getRenderOriginX(), getCameraY(), getCameraZ() - this.world.getRenderOriginY(), 1.0F);
/*      */     
/*  546 */     tickRenderOrigin((x * 4), (y * 4));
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
/*      */   private void updateNearNormalTexture() {
/*  574 */     this.nearNormalTextureDirty = false;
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
/*      */   private void updateDistantNormalTexture() {
/*  602 */     this.distantNormalTextureDirty = false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void calculateCameraOffset() {
/*  607 */     if (this.world.getPlayer().getPlayerBody().getModelWrapper() != null && this.world
/*  608 */       .getPlayer().getPlayerBody().getModelWrapper().getModelData() != null && this.world
/*  609 */       .getPlayer().getPlayerBody().getModelWrapper().getModelData() instanceof AbstractColladaModelData) {
/*      */ 
/*      */ 
/*      */       
/*  613 */       Vector nullOffset = this.world.getPlayer().getPlayerBody().getModelWrapper().getModelData().getNullOffset("NullCamera0", new Vector());
/*      */       
/*  615 */       AbstractColladaModelData mData = (AbstractColladaModelData)this.world.getPlayer().getPlayerBody().getModelWrapper().getModelData();
/*      */       
/*  617 */       Vector originalOffset = mData.getOriginalNullOffset("NullCamera0", new Vector());
/*      */ 
/*      */       
/*  620 */       float fraction = mData.getModel().getCameraFraction();
/*      */       
/*  622 */       Vector usedVector = new Vector((1.0F - fraction) * originalOffset.vector[0] + fraction * nullOffset.vector[0], (1.0F - fraction) * originalOffset.vector[1] + fraction * nullOffset.vector[1], (1.0F - fraction) * originalOffset.vector[2] + fraction * nullOffset.vector[2]);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  627 */       if (usedVector.vector[0] != 0.0F || usedVector.vector[1] != 0.0F || usedVector.vector[2] != 0.0F) {
/*      */         
/*  629 */         this.cameraOffset.set(usedVector.vector[0], usedVector.vector[1], usedVector.vector[2]);
/*  630 */         this.cameraOffset.rotateY(-((float)Math.toRadians(this.world.getPlayer().getPlayerBody().getRot())));
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  635 */         this.cameraOffset.setY(this.cameraOffset.getY() - this.world.getPlayer().getCameraHeightOffSet());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void getReflectionViewTransform(Transform tform) {
/*  642 */     tform.rotation.fromAngles(this.cameraRotY, -this.cameraRotX, 0.0F);
/*  643 */     tform.rotation.conjugate();
/*      */     
/*  645 */     tform.translation.x = -getCameraX();
/*  646 */     tform.translation.y = Math.max(getCameraY(), 0.5F);
/*  647 */     tform.translation.z = -getCameraZ();
/*      */     
/*  649 */     this.world.getPlayer().getPlayerBody().getMountOffset().addRotatedMountOffset(tform, this.world.getPlayer().getCarrierCreature(), true, true);
/*      */     
/*  651 */     tform.rotation.rotate(tform.translation, tform.translation);
/*      */   }
/*      */ 
/*      */   
/*      */   private void getReflectionViewTransformRender(Transform tform) {
/*  656 */     tform.rotation.fromAngles(this.cameraRotY, -this.cameraRotX, 0.0F);
/*  657 */     tform.rotation.conjugate();
/*      */     
/*  659 */     tform.translation.x = -getCameraX() + getRenderOriginX();
/*  660 */     tform.translation.y = Math.max(getCameraY(), 0.5F);
/*  661 */     tform.translation.z = -getCameraZ() + getRenderOriginY();
/*      */     
/*  663 */     this.world.getPlayer().getPlayerBody().getMountOffset().addRotatedMountOffset(tform, this.world.getPlayer().getCarrierCreature(), true, true);
/*      */     
/*  665 */     tform.rotation.rotate(tform.translation, tform.translation);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void getWorldViewTransform(Transform tform) {
/*  671 */     tform.rotation.fromAngles(-this.cameraRotY, -this.cameraRotX, 0.0F);
/*  672 */     tform.rotation.conjugate();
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
/*  714 */     tform.translation.x = -getCameraX();
/*  715 */     tform.translation.y = -getCameraY();
/*  716 */     tform.translation.z = -getCameraZ();
/*      */     
/*  718 */     this.world.getPlayer().getPlayerBody().getMountOffset().addRotatedMountOffset(tform, this.world
/*  719 */         .getPlayer().getCarrierCreature(), true, false);
/*      */     
/*  721 */     tform.rotation.rotate(tform.translation, tform.translation);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void getWorldViewTransformRender(Transform tform) {
/*  727 */     tform.rotation.fromAngles(-this.cameraRotY, -this.cameraRotX, 0.0F);
/*  728 */     tform.rotation.conjugate();
/*      */     
/*  730 */     tform.translation.x = -getCameraX() + getRenderOriginX();
/*  731 */     tform.translation.y = -getCameraY();
/*  732 */     tform.translation.z = -getCameraZ() + getRenderOriginY();
/*      */     
/*  734 */     this.world.getPlayer().getPlayerBody().getMountOffset().addRotatedMountOffset(tform, this.world
/*  735 */         .getPlayer().getCarrierCreature(), true, false);
/*      */     
/*  737 */     tform.rotation.rotate(tform.translation, tform.translation);
/*      */   }
/*      */ 
/*      */   
/*      */   private float getHorizontalFov() {
/*  742 */     if (this.world.getPlayer().isUsingBinoculars())
/*  743 */       return 20.0F; 
/*  744 */     float fov = Options.fovHorizontal.value();
/*  745 */     return fov;
/*      */   }
/*      */ 
/*      */   
/*      */   private float getVerticalFov(float width, float height) {
/*  750 */     float fov = getHorizontalFov();
/*      */     
/*  752 */     double vFovRad = 2.0D * Math.atan(Math.tan(Math.toRadians(fov) / 2.0D) * (height / width));
/*  753 */     float vFov = (float)Math.ceil(Math.toDegrees(vFovRad));
/*      */     
/*  755 */     return vFov;
/*      */   }
/*      */ 
/*      */   
/*      */   private float getPickDistance(int xMouse, int yMouse, int width, int height) {
/*      */     int wantedDistance;
/*  761 */     if (this.world.getPlayer().isUsingBinoculars()) {
/*      */       
/*  763 */       wantedDistance = 1024;
/*      */     }
/*      */     else {
/*      */       
/*  767 */       wantedDistance = 150;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  777 */     int dxNear = Math.abs(width / 2 - xMouse);
/*  778 */     int dyNear = Math.abs(height / 2 - yMouse);
/*      */     
/*  780 */     float xFov = getHorizontalFov();
/*  781 */     float yFov = getVerticalFov(width, height);
/*      */ 
/*      */     
/*  784 */     float dxDegrees = xFov * dxNear / width;
/*  785 */     float dyDegrees = yFov * dyNear / height;
/*      */ 
/*      */     
/*  788 */     int dxFar = (int)(Math.sin(dxDegrees * 0.017453292519943295D) * wantedDistance);
/*  789 */     int dyFar = (int)(Math.sin(dyDegrees * 0.017453292519943295D) * wantedDistance);
/*      */ 
/*      */     
/*  792 */     int squareFar = dxFar * dxFar + dyFar * dyFar;
/*  793 */     int squareWantedDist = wantedDistance * wantedDistance;
/*  794 */     int squareNeededDist = squareWantedDist - squareFar;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  802 */     float neededDist = (float)Math.sqrt(squareNeededDist);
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
/*  813 */     return neededDist;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean useReflections() {
/*  818 */     return (GLHelper.useDeferredShading() || (Options.useFBO.inCore() && Options.reflections.value() > 0 && !Options.useGLSL.disabled() && Options.waterDetail.value() != 0));
/*      */   }
/*      */ 
/*      */   
/*      */   public void prepareRender(int width, int height) {
/*  823 */     if (this.world.isRefreshWanted()) {
/*      */       
/*  825 */       refresh();
/*  826 */       this.world.setWantsRefresh(false);
/*      */     } 
/*      */     
/*  829 */     this.xPlayer = this.world.getPlayerPosX();
/*  830 */     this.yPlayer = this.world.getPlayerPosY();
/*  831 */     this.hPlayerBase = this.world.getPlayerPosH();
/*      */ 
/*      */     
/*  834 */     if (this.world.getPlayer().getCarrierCreature() != null) {
/*      */       
/*  836 */       float tickFraction = this.world.getTickFraction();
/*  837 */       this.xPlayer += this.world.getPlayer().getCarrierXPosOffset(tickFraction);
/*  838 */       this.yPlayer += this.world.getPlayer().getCarrierYPosOffset(tickFraction);
/*      */ 
/*      */       
/*  841 */       if (this.hPlayerBase < this.world.getPlayer().getCarrierCreature().getSwimHeightModified())
/*      */       {
/*  843 */         this.hPlayerBase = this.world.getPlayer().getCarrierCreature().getSwimHeightModified();
/*      */       }
/*      */       
/*  846 */       this.hPlayerBase += this.world.getPlayer().getCarrierHPosOffset(tickFraction);
/*      */     } 
/*  848 */     this.hPlayer = this.hPlayerBase + this.world.getPlayer().getCameraHeightOffSet();
/*      */ 
/*      */     
/*  851 */     ModelResourceLoader.unload();
/*  852 */     ResourceTextureLoader.unload();
/*      */     
/*  854 */     calculateCameraOffset();
/*      */     
/*  856 */     calculateCamera();
/*      */ 
/*      */ 
/*      */     
/*  860 */     float h = this.world.getPlayerPosH() + this.world.getPlayer().getCameraHeightOffSet();
/*      */     
/*  862 */     float maxAngle = (float)Math.toDegrees(Math.atan2(-h, 8000.0D));
/*      */ 
/*      */     
/*  865 */     float downFov = getVerticalFov(width, height) / 2.0F;
/*      */     
/*  867 */     float upAngle = -this.world.getPlayerRotY();
/*      */     
/*  869 */     boolean vis = (upAngle - downFov < maxAngle);
/*      */     
/*  871 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/*  873 */       if (vis != this.waterVisible);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  879 */     this.waterVisible = vis;
/*      */ 
/*      */     
/*  882 */     this.world.getSky().setTime();
/*      */     
/*  884 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_PREPARE);
/*      */ 
/*      */ 
/*      */     
/*  888 */     float aspect = width / height;
/*      */     
/*  890 */     this.projectionMatrixWorld.perspectiveProjection(aspect, getVerticalFov(width, height), 0.09F, 8000.0F);
/*      */     
/*  892 */     getWorldViewTransform(this.viewTransformWorld);
/*  893 */     this.viewMatrixWorld.fromTransform(this.viewTransformWorld);
/*      */     
/*  895 */     getWorldViewTransformRender(this.viewTransformWorldRender);
/*  896 */     this.viewMatrixWorldRender.fromTransform(this.viewTransformWorldRender);
/*      */     
/*  898 */     Frustum.mainFrustum.updateFrustum(this.projectionMatrixWorld, this.viewMatrixWorld);
/*  899 */     computeLayerVisibility(Frustum.mainFrustum);
/*      */ 
/*      */ 
/*      */     
/*  903 */     if (useAdvancedWater()) {
/*      */       
/*  905 */       int size = AdvancedWaterRenderer.getReflectionTextureSize();
/*  906 */       this.projectionMatrixReflection.perspectiveProjection(aspect, getVerticalFov(size, size), 0.09F, 8000.0F);
/*      */     }
/*      */     else {
/*      */       
/*  910 */       this.projectionMatrixReflection.perspectiveProjection(1.0F, 90.0F, 0.2F, 8000.0F);
/*      */     } 
/*      */     
/*  913 */     getReflectionViewTransform(this.viewTransformReflect);
/*  914 */     this.viewMatrixReflection.fromTransform(this.viewTransformReflect);
/*      */     
/*  916 */     getReflectionViewTransformRender(this.viewTransformReflectRender);
/*  917 */     this.viewMatrixReflectionRender.fromTransform(this.viewTransformReflectRender);
/*      */     
/*  919 */     Frustum.reflectionFrustum.updateFrustum(this.projectionMatrixReflection, this.viewMatrixReflection);
/*  920 */     computeLayerVisibility(Frustum.reflectionFrustum);
/*      */ 
/*      */     
/*  923 */     this.projectionMatrixPostProcess.orthoProjection(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
/*  924 */     this.queuePostProcess.setProjectionMatrix(this.projectionMatrixPostProcess);
/*  925 */     this.queuePostProcess.setViewMatrix(null);
/*      */     
/*  927 */     this.queuePostFrame.setProjectionMatrix(this.projectionMatrixPostProcess);
/*  928 */     this.queuePostFrame.setViewMatrix(null);
/*      */ 
/*      */     
/*  931 */     this.world.prepareLightCaches(Frustum.mainFrustum, Frustum.mainFrustum);
/*      */ 
/*      */     
/*  934 */     this.cellRenderer.prepareRender();
/*  935 */     this.caveRenderer.prepareRender();
/*      */ 
/*      */     
/*  938 */     if (this.shadowMapRenderer != null) {
/*      */ 
/*      */       
/*  941 */       Vector lightDir = (new Vector()).set(this.world.getLightManager(0).getLightDirection());
/*  942 */       Quaternion playerRot = (new Quaternion()).fromAngles(-((float)Math.toRadians(this.world.getPlayerRotY())), -((float)Math.toRadians(this.world.getPlayerRotX())), 0.0F);
/*  943 */       Vector viewDir = new Vector(0.0F, 0.0F, -1.0F);
/*  944 */       playerRot.rotate(viewDir);
/*      */       
/*  946 */       this.shadowMapRenderer.setDirectionalLight(lightDir.x(), lightDir.y(), lightDir.z());
/*  947 */       this.shadowMapRenderer.setCameraPosition(getCameraX() - getRenderOriginX(), getCameraY(), getCameraZ() - getRenderOriginY());
/*  948 */       this.shadowMapRenderer.setCameraViewDirection(viewDir.x(), viewDir.y(), viewDir.z());
/*      */ 
/*      */ 
/*      */       
/*  952 */       StateUniformManager.get().setShadowMap(this.shadowMapRenderer.getShadowMap());
/*      */     } 
/*      */     
/*  955 */     TerrainTexture.swapBuffers();
/*      */     
/*  957 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_PREPARE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void computeLayerVisibility(Frustum frustum) {
/*  963 */     frustum.cavesVisible = false;
/*  964 */     frustum.surfaceVisible = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  971 */     if (this.world.getPlayerLayer() < 0) {
/*      */       
/*  973 */       frustum.cavesVisible = true;
/*  974 */       frustum.surfaceVisible = false;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  979 */       if (playerOnCaveEntrance() || this.caveRenderer.isTerrainVisible(frustum))
/*      */       {
/*  981 */         frustum.surfaceVisible = true;
/*      */       }
/*      */       
/*  984 */       if (frustum.surfaceVisible)
/*      */       {
/*  986 */         frustum.surfaceVisible = (playerOnCaveEntrance() || this.caveRenderer.isTerrainReallyVisible(frustum));
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  993 */       frustum.surfaceVisible = true;
/*  994 */       frustum.cavesVisible = false;
/*      */       
/*  996 */       if (playerOnCaveEntrance() || this.terrainRenderer.isCavesVisible())
/*      */       {
/*  998 */         frustum.cavesVisible = true;
/*      */       }
/*      */       
/* 1001 */       if (frustum.cavesVisible)
/*      */       {
/* 1003 */         frustum.cavesVisible = this.caveRenderer.isCaveReallyVisible(frustum);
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
/*      */   public boolean playerOnCaveEntrance() {
/* 1018 */     int xTile = (int)(this.xPlayer / 4.0F);
/* 1019 */     int yTile = (int)(this.yPlayer / 4.0F);
/*      */     
/* 1021 */     return (this.world.getCaveBuffer().getTileType(xTile, yTile) == Tiles.Tile.TILE_CAVE_EXIT);
/*      */   }
/*      */ 
/*      */   
/*      */   private void refresh() {
/* 1026 */     this.terrainRenderer.refresh();
/*      */     
/* 1028 */     this.cellRenderer.setAllDirty();
/* 1029 */     this.caveRenderer.setAllDirty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(int xMouse, int yMouse, int width, int height) {
/* 1037 */     this.xMouse = xMouse;
/* 1038 */     this.yMouse = yMouse;
/*      */     
/* 1040 */     if (this.world.getPlayer().isDead()) {
/*      */       return;
/*      */     }
/* 1043 */     if (this.world.getHud().pick(xMouse, yMouse, null)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1050 */     ColorPicker.getPipeline().setViewport(0, 0, 4, 4);
/* 1051 */     this.projectionMatrixPick.perspectiveProjectionPick(xMouse, (height - yMouse), 4.0F, 4.0F, 0.0F, 0.0F, width, height, getVerticalFov(width, height), 0.1F, getPickDistance(xMouse, yMouse, width, height));
/*      */     
/* 1053 */     ColorPicker.getPipeline().clear(true, true, new Color(0.0F, 0.0F, 0.0F, 1.0F), 1.0F);
/*      */     
/* 1055 */     getWorldViewTransform(this.viewTransformPick);
/* 1056 */     getWorldViewTransformRender(this.viewTransformPickRender);
/*      */     
/* 1058 */     this.viewMatrixPick.fromTransform(this.viewTransformPick);
/* 1059 */     this.viewMatrixPickRender.fromTransform(this.viewTransformPickRender);
/*      */     
/* 1061 */     Frustum.pickFrustum.updateFrustum(this.projectionMatrixPick, this.viewMatrixPick);
/* 1062 */     computeLayerVisibility(Frustum.pickFrustum);
/*      */     
/* 1064 */     Queue queue = ColorPicker.getQueue();
/* 1065 */     queue.setFrustum(Frustum.pickFrustum);
/* 1066 */     queue.setProjectionMatrix(this.projectionMatrixPick);
/* 1067 */     queue.setViewMatrix(this.viewMatrixPickRender);
/* 1068 */     queue.clear();
/*      */     
/* 1070 */     this.pickDone = false;
/* 1071 */     this.pickJob = JobManager.getInstance().nextToken();
/* 1072 */     JobManager.getInstance().schedule(this.pickJob, this.pickRenderer, queue, this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void finalizePick() {
/* 1077 */     if (this.pickJob < 0) {
/*      */       return;
/*      */     }
/* 1080 */     Object debugstoken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_PICK);
/* 1081 */     Debugs.beginDebugTimer(Debugs.PICK_WORLD_SYNC);
/* 1082 */     while (!this.pickDone)
/* 1083 */       JobManager.getInstance().yield(); 
/* 1084 */     this.pickJob = -1;
/* 1085 */     Debugs.endDebugTimer(Debugs.PICK_WORLD_SYNC);
/*      */     
/* 1087 */     Pipeline pipeline = ColorPicker.getPipeline();
/* 1088 */     Queue queue = ColorPicker.getQueue();
/*      */     
/* 1090 */     if (queue.getQueueCount() > 0 || this.pickRenderer.getSkyQueue().getQueueCount() > 0) {
/*      */       
/* 1092 */       pipeline.flush();
/* 1093 */       this.hasPickPending = true;
/*      */     } 
/*      */     
/* 1096 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_PICK, debugstoken);
/*      */   }
/*      */ 
/*      */   
/*      */   public void analyzePick() {
/* 1101 */     this.lastPickedItem = this.pickedItem;
/* 1102 */     this.pickedItem = null;
/* 1103 */     this.world.clearCurrentHoveredObject();
/*      */ 
/*      */ 
/*      */     
/* 1107 */     if (!this.hasPickPending)
/*      */       return; 
/* 1109 */     this.hasPickPending = false;
/*      */     
/* 1111 */     int hits = ColorPicker.colorAnalyze();
/*      */     
/* 1113 */     if (hits > 0) {
/*      */       
/* 1115 */       HitNamesData hitNames = new HitNamesData(ColorPicker.getSelectBuffer(), hits);
/*      */       
/* 1117 */       List<PickableUnit> potentialPicks = new ArrayList<>();
/*      */       
/* 1119 */       while (hitNames.hasNextChunk()) {
/*      */         
/* 1121 */         hitNames.nextChunk();
/* 1122 */         PickableUnit possiblePick = null;
/* 1123 */         int type = hitNames.next();
/* 1124 */         if (type != 4)
/*      */         {
/*      */           
/* 1127 */           if (type == 0) {
/*      */             
/* 1129 */             possiblePick = this.cellRenderer.getPickedObject(hitNames);
/*      */           }
/* 1131 */           else if (type == 1) {
/*      */             
/* 1133 */             int x = hitNames.next();
/* 1134 */             int y = hitNames.next();
/* 1135 */             int dir = hitNames.next();
/* 1136 */             possiblePick = new TilePicker(this.world, x, y, dir);
/* 1137 */             if (this.lastPickedItem instanceof TilePicker)
/*      */             {
/* 1139 */               if (((TilePicker)this.lastPickedItem).isSame((TilePicker)possiblePick))
/*      */               {
/* 1141 */                 possiblePick = this.lastPickedItem;
/*      */               }
/*      */             }
/*      */           }
/* 1145 */           else if (type == 2) {
/*      */             
/* 1147 */             possiblePick = this.caveRenderer.getPickedWall(hitNames);
/* 1148 */             if (this.lastPickedItem instanceof CaveWallPicker)
/*      */             {
/* 1150 */               if (((CaveWallPicker)this.lastPickedItem).isSame((CaveWallPicker)possiblePick))
/*      */               {
/* 1152 */                 possiblePick = this.lastPickedItem;
/*      */               }
/*      */             }
/*      */           }
/* 1156 */           else if (type == 3) {
/*      */             
/* 1158 */             int id = hitNames.next();
/* 1159 */             possiblePick = this.skyRenderer.getPickedItem(id);
/*      */           }
/* 1161 */           else if (type == 5) {
/*      */             
/* 1163 */             int id = hitNames.next();
/* 1164 */             if (id == 0) {
/* 1165 */               possiblePick = this.lastPickedItem;
/*      */             } else {
/* 1167 */               possiblePick = this.lastPickedItem.getSubPickableUnitList().get(id - 1);
/*      */             } 
/*      */           }  } 
/* 1170 */         if (possiblePick != null)
/*      */         {
/* 1172 */           potentialPicks.add(possiblePick);
/*      */         }
/*      */       } 
/*      */       
/* 1176 */       if (potentialPicks.size() > 0) {
/*      */         
/* 1178 */         int id = 0;
/* 1179 */         this.pickedItem = potentialPicks.get(id);
/*      */       } 
/*      */       
/* 1182 */       this.world.setCurrentHoveredObject(this.pickedItem);
/*      */     } 
/*      */     
/* 1185 */     this.itemPlacer.setPickedItem(this.pickedItem);
/*      */     
/* 1187 */     if (this.pickedItem != this.lastPickedItem)
/*      */     {
/* 1189 */       this.pickFade.setValue(1.0F);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final void render(int width, int height) {
/* 1195 */     this.terrainRenderer.tesselate();
/*      */     
/* 1197 */     long currentMs = System.currentTimeMillis();
/* 1198 */     float normCurrentTime = (float)(currentMs % 1000L) / 1000.0F;
/* 1199 */     float bounceTime = Math.abs((float)(currentMs % 2000L) / 1000.0F - 1.0F);
/* 1200 */     float timeSinceStartup = (float)(currentMs - this.createTime) / 1000.0F;
/* 1201 */     float sinBounceTime = (float)Math.sin(timeSinceStartup);
/* 1202 */     StateUniformManager.get().setTime(normCurrentTime, bounceTime, timeSinceStartup, sinBounceTime);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1207 */     if (this.shadowMapRenderer != null) {
/*      */       
/* 1209 */       this.shadowMapRenderer.renderShadowMap();
/* 1210 */       this.terrainRenderer.setShadowMap(this.shadowMapRenderer.getShadowMap());
/*      */     } 
/* 1212 */     this.terrainRenderer.finalizeTesselation();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1217 */     renderTerrainTextures(width, height);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1222 */     renderReflection(width, height);
/*      */ 
/*      */     
/* 1225 */     renderWorld(width, height);
/*      */ 
/*      */     
/* 1228 */     postRender();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void renderWorld(int width, int height) {
/* 1233 */     boolean doClear = (this.world.getPlayer().isDead() || this.world.getPlayerLayer() < 0 || Queue.doLines);
/*      */     
/* 1235 */     this.pipelineWorldForward.setViewport(0, 0, this.targetRender.getWidth(), this.targetRender.getHeight());
/* 1236 */     this.pipelineWorldDeferred.setViewport(0, 0, this.targetRender.getWidth(), this.targetRender.getHeight());
/* 1237 */     this.pipelineScreen.setViewport(0, 0, width, height);
/* 1238 */     this.pipelineWorldForward.clear(false, false, Color.BLACK, 1.0F);
/* 1239 */     this.pipelineWorldDeferred.clear(false, true, Color.BLACK, 1.0F);
/*      */     
/* 1241 */     if (this.world.getPlayer().isDead()) {
/*      */       
/* 1243 */       this.postprocessRenderer.renderDeadEffect(this.queuePostFrame, 1.0F);
/* 1244 */       this.pipelineWorldForward.flush();
/* 1245 */       this.pipelineScreen.flush();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1266 */     this.world.getLightManager(-1).updateDominantLight();
/* 1267 */     this.world.getLightManager(0).updateDominantLight();
/*      */ 
/*      */     
/* 1270 */     this.queueSkyWorld.setProjectionMatrix(this.projectionMatrixWorld);
/* 1271 */     this.queueSkyWorld.setPrimaryLightManager(null);
/* 1272 */     this.viewMatrixSkyRender.set(this.viewMatrixWorldRender).clearTranslation();
/* 1273 */     this.queueSkyWorld.setViewMatrix(this.viewMatrixSkyRender);
/* 1274 */     this.queueSkyWorld.setFrustum(Frustum.mainFrustum);
/* 1275 */     this.queueSkyWorld.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1276 */     this.queueSkyWorld.timeDebug = Debugs.RENDER_WORLD_SKY;
/* 1277 */     this.numJobs.incrementAndGet();
/* 1278 */     JobManager.getInstance().schedule((Job)this.skyRenderer, this.queueSkyWorld, this);
/*      */ 
/*      */ 
/*      */     
/* 1282 */     if (Frustum.mainFrustum.cavesVisible) {
/*      */       
/* 1284 */       this.queueCave.setProjectionMatrix(this.projectionMatrixWorld);
/* 1285 */       this.queueCave.setViewMatrix(this.viewMatrixWorldRender);
/* 1286 */       this.queueCave.setFrustum(Frustum.mainFrustum);
/* 1287 */       this.queueCave.setPrimaryLightManager(this.world.getLightManager(-1));
/* 1288 */       this.queueCave.setNoFog();
/* 1289 */       this.queueCave.timeDebug = Debugs.RENDER_WORLD_CAVE;
/* 1290 */       this.numJobs.incrementAndGet();
/* 1291 */       JobManager.getInstance().schedule((Job)this.caveRenderer, this.queueCave, this);
/*      */     } 
/*      */     
/* 1294 */     finalizeTerrainTextures(false);
/* 1295 */     finalizeReflectionTexture(false);
/*      */ 
/*      */     
/* 1298 */     if (Frustum.mainFrustum.surfaceVisible) {
/*      */       
/* 1300 */       this.queueGrass.setProjectionMatrix(this.projectionMatrixWorld);
/* 1301 */       this.queueGrass.setViewMatrix(this.viewMatrixWorldRender);
/* 1302 */       this.queueGrass.setFrustum(Frustum.mainFrustum);
/* 1303 */       this.queueGrass.setPrimaryLightManager(this.world.getLightManager(0));
/* 1304 */       this.queueGrass.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1305 */       this.queueGrass.timeDebug = Debugs.RENDER_WORLD_GRASS;
/* 1306 */       this.numJobs.incrementAndGet();
/* 1307 */       JobManager.getInstance().schedule((Job)this.grassRenderer, this.queueGrass, this);
/*      */     } 
/*      */ 
/*      */     
/* 1311 */     this.queueParticles.setProjectionMatrix(this.projectionMatrixWorld);
/* 1312 */     this.queueParticles.setViewMatrix(this.viewMatrixWorldRender);
/* 1313 */     this.queueParticles.setFrustum(Frustum.mainFrustum);
/* 1314 */     this.queueParticles.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1315 */     this.queueParticles.timeDebug = Debugs.RENDER_WORLD_PARTICLES;
/*      */     
/* 1317 */     this.queueParticlesSolidWater.setProjectionMatrix(this.projectionMatrixWorld);
/* 1318 */     this.queueParticlesSolidWater.setViewMatrix(this.viewMatrixWorldRender);
/* 1319 */     this.queueParticlesSolidWater.setFrustum(Frustum.mainFrustum);
/* 1320 */     this.queueParticlesSolidWater.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1321 */     this.queueParticlesSolidWater.timeDebug = Debugs.RENDER_WORLD_PARTICLES;
/*      */     
/* 1323 */     this.queueParticlesSolid.setProjectionMatrix(this.projectionMatrixWorld);
/* 1324 */     this.queueParticlesSolid.setViewMatrix(this.viewMatrixWorldRender);
/* 1325 */     this.queueParticlesSolid.setFrustum(Frustum.mainFrustum);
/* 1326 */     this.queueParticlesSolid.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1327 */     this.queueParticlesSolid.timeDebug = Debugs.RENDER_WORLD_PARTICLES;
/* 1328 */     this.numJobs.incrementAndGet();
/* 1329 */     JobManager.getInstance().schedule((Job)this.particleRenderer, new Queue[] { this.queueParticlesSolid, this.queueParticlesSolidWater, this.queueParticles }, this);
/*      */ 
/*      */     
/* 1332 */     ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */ 
/*      */     
/* 1335 */     if (Frustum.mainFrustum.surfaceVisible) {
/*      */       
/* 1337 */       if (cullingCompatible) {
/*      */         
/* 1339 */         this.queueOcclusion.setProjectionMatrix(this.projectionMatrixWorld);
/* 1340 */         this.queueOcclusion.setViewMatrix(this.viewMatrixWorldRender);
/* 1341 */         this.queueOcclusion.setFrustum(Frustum.mainFrustum);
/* 1342 */         this.numJobs.incrementAndGet();
/* 1343 */         JobManager.getInstance().schedule((Job)this.cellRenderer.rendererOcclusion, this.queueOcclusion, this);
/*      */       } 
/*      */       
/* 1346 */       this.queueCellObjects.setProjectionMatrix(this.projectionMatrixWorld);
/* 1347 */       this.queueCellObjects.setViewMatrix(this.viewMatrixWorldRender);
/* 1348 */       this.queueCellObjects.setFrustum(Frustum.mainFrustum);
/* 1349 */       this.queueCellObjects.setPrimaryLightManager(this.world.getLightManager(0));
/* 1350 */       this.queueCellObjects.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1351 */       this.queueCellObjects.timeDebug = Debugs.RENDER_WORLD_OBJECTS;
/* 1352 */       this.numJobs.incrementAndGet();
/* 1353 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererObjects, this.queueCellObjects, this);
/*      */       
/* 1355 */       this.queueCellObjectsTransparent.setProjectionMatrix(this.projectionMatrixWorld);
/* 1356 */       this.queueCellObjectsTransparent.setViewMatrix(this.viewMatrixWorldRender);
/* 1357 */       this.queueCellObjectsTransparent.setFrustum(Frustum.mainFrustum);
/* 1358 */       this.queueCellObjectsTransparent.setPrimaryLightManager(this.world.getLightManager(0));
/* 1359 */       this.queueCellObjectsTransparent.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1360 */       this.queueCellObjectsTransparent.timeDebug = Debugs.RENDER_WORLD_OBJECTS_TRANSPARENT;
/* 1361 */       this.numJobs.incrementAndGet();
/* 1362 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererObjectsTransparent, this.queueCellObjectsTransparent, this);
/*      */       
/* 1364 */       this.queueCellStructures.setProjectionMatrix(this.projectionMatrixWorld);
/* 1365 */       this.queueCellStructures.setViewMatrix(this.viewMatrixWorldRender);
/* 1366 */       this.queueCellStructures.setFrustum(Frustum.mainFrustum);
/* 1367 */       this.queueCellStructures.setPrimaryLightManager(this.world.getLightManager(0));
/* 1368 */       this.queueCellStructures.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1369 */       this.queueCellStructures.timeDebug = Debugs.RENDER_WORLD_STRUCTURES;
/* 1370 */       this.numJobs.incrementAndGet();
/* 1371 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererStructures, this.queueCellStructures, this);
/*      */       
/* 1373 */       this.queueCellVegetation.setProjectionMatrix(this.projectionMatrixWorld);
/* 1374 */       this.queueCellVegetation.setViewMatrix(this.viewMatrixWorldRender);
/* 1375 */       this.queueCellVegetation.setFrustum(Frustum.mainFrustum);
/* 1376 */       this.queueCellVegetation.setPrimaryLightManager(this.world.getLightManager(0));
/* 1377 */       this.queueCellVegetation.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1378 */       this.queueCellVegetation.timeDebug = Debugs.RENDER_WORLD_VEGETATION;
/* 1379 */       this.numJobs.incrementAndGet();
/* 1380 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererVegetation, this.queueCellVegetation, this);
/*      */       
/* 1382 */       this.queueCellDecoration.setProjectionMatrix(this.projectionMatrixWorld);
/* 1383 */       this.queueCellDecoration.setViewMatrix(this.viewMatrixWorldRender);
/* 1384 */       this.queueCellDecoration.setFrustum(Frustum.mainFrustum);
/* 1385 */       this.queueCellDecoration.setPrimaryLightManager(this.world.getLightManager(0));
/* 1386 */       this.queueCellDecoration.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1387 */       this.queueCellDecoration.timeDebug = Debugs.RENDER_WORLD_DECORATION;
/*      */       
/* 1389 */       this.numJobs.incrementAndGet();
/* 1390 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererDecoration, this.queueCellDecoration, this);
/*      */     } 
/*      */ 
/*      */     
/* 1394 */     if (Frustum.mainFrustum.cavesVisible) {
/*      */       
/* 1396 */       this.queueCaveObjects.setProjectionMatrix(this.projectionMatrixWorld);
/* 1397 */       this.queueCaveObjects.setViewMatrix(this.viewMatrixWorldRender);
/* 1398 */       this.queueCaveObjects.setFrustum(Frustum.mainFrustum);
/* 1399 */       this.queueCaveObjects.setNoFog();
/* 1400 */       this.queueCaveObjects.setPrimaryLightManager(this.world.getLightManager(-1));
/* 1401 */       this.queueCaveObjects.timeDebug = Debugs.RENDER_WORLD_CAVE_OBJECTS;
/* 1402 */       this.numJobs.incrementAndGet();
/* 1403 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererCave, this.queueCaveObjects, this);
/*      */       
/* 1405 */       this.queueCaveObjectsTransparent.setProjectionMatrix(this.projectionMatrixWorld);
/* 1406 */       this.queueCaveObjectsTransparent.setViewMatrix(this.viewMatrixWorldRender);
/* 1407 */       this.queueCaveObjectsTransparent.setFrustum(Frustum.mainFrustum);
/* 1408 */       this.queueCaveObjectsTransparent.setNoFog();
/* 1409 */       this.queueCaveObjectsTransparent.setPrimaryLightManager(this.world.getLightManager(-1));
/* 1410 */       this.queueCaveObjectsTransparent.timeDebug = Debugs.RENDER_WORLD_CAVE_OBJECTS_TRANSPARENT;
/* 1411 */       this.numJobs.incrementAndGet();
/* 1412 */       JobManager.getInstance().schedule((Job)this.cellRenderer.rendererCaveTransparent, this.queueCaveObjectsTransparent, this);
/*      */     } 
/*      */     
/* 1415 */     finalizeTerrainTextures(false);
/* 1416 */     finalizeReflectionTexture(false);
/*      */ 
/*      */     
/* 1419 */     this.queueEffect.setProjectionMatrix(this.projectionMatrixWorld);
/* 1420 */     this.queueEffect.setViewMatrix(this.viewMatrixWorldRender);
/* 1421 */     this.queueEffect.setFrustum(Frustum.mainFrustum);
/* 1422 */     this.queueEffect.setPrimaryLightManager(this.world.getLightManager(0));
/* 1423 */     this.queueEffect.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1424 */     this.queueEffect.timeDebug = Debugs.RENDER_WORLD_EFFECTS;
/* 1425 */     this.numJobs.incrementAndGet();
/* 1426 */     JobManager.getInstance().schedule((Job)this.effectRenderer, this.queueEffect, this);
/*      */ 
/*      */ 
/*      */     
/* 1430 */     this.queueWeather.setProjectionMatrix(this.projectionMatrixWorld);
/* 1431 */     this.queueWeather.setViewMatrix(this.viewMatrixWorldRender);
/* 1432 */     this.queueWeather.setFrustum(Frustum.mainFrustum);
/* 1433 */     this.queueWeather.setPrimaryLightManager(this.world.getLightManager(0));
/* 1434 */     this.queueWeather.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1435 */     this.queueWeather.timeDebug = Debugs.RENDER_WORLD_EFFECTS;
/* 1436 */     this.numJobs.incrementAndGet();
/* 1437 */     JobManager.getInstance().schedule((Job)getWorld().getWeather(), this.queueWeather, this);
/*      */ 
/*      */     
/* 1440 */     this.queueDebug.clear();
/* 1441 */     this.queueDebug.setProjectionMatrix(this.projectionMatrixWorld);
/* 1442 */     this.queueDebug.setViewMatrix(this.viewMatrixWorldRender);
/* 1443 */     this.queueDebug.setFrustum(Frustum.mainFrustum);
/* 1444 */     if (Options.SHOW_COLLISION_DATA)
/*      */     {
/* 1446 */       this.world.getCollisionManager().renderDebug(this.queueDebug, width, height);
/*      */     }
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
/* 1474 */     if (Frustum.mainFrustum.surfaceVisible) {
/*      */       
/* 1476 */       this.queueTerrain.clear();
/* 1477 */       this.queueTerrain.setProjectionMatrix(this.projectionMatrixWorld);
/* 1478 */       this.queueTerrain.setViewMatrix(this.viewMatrixWorldRender);
/* 1479 */       this.queueTerrain.setFrustum(Frustum.mainFrustum);
/* 1480 */       this.queueTerrain.setPrimaryLightManager(this.world.getLightManager(0));
/* 1481 */       this.queueTerrain.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1482 */       this.queueTerrain.timeDebug = Debugs.RENDER_WORLD_TERRAIN;
/* 1483 */       this.numJobs.incrementAndGet();
/* 1484 */       JobManager.getInstance().schedule((Job)this.terrainRenderer, this.queueTerrain, this);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1490 */     this.waterRenderer.preRender();
/* 1491 */     this.queueWater.setProjectionMatrix(this.projectionMatrixWorld);
/* 1492 */     this.queueWater.setViewMatrix(this.viewMatrixWorldRender);
/* 1493 */     this.queueWater.setFrustum(Frustum.mainFrustum);
/* 1494 */     this.queueWater.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1495 */     this.queueWater.timeDebug = Debugs.RENDER_WORLD_WATER;
/* 1496 */     this.numJobs.incrementAndGet();
/* 1497 */     JobManager.getInstance().schedule((Job)this.waterRenderer, this.queueWater, this);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1502 */     this.skyRenderer.generateSkydome();
/*      */     
/* 1504 */     this.queuePlayer.setProjectionMatrix(this.projectionMatrixWorld);
/* 1505 */     this.queuePlayer.setViewMatrix(this.viewMatrixWorldRender);
/* 1506 */     this.queuePlayer.setFrustum(Frustum.mainFrustum);
/* 1507 */     this.queuePlayer.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1508 */     renderPlayer(this.queuePlayer, true);
/*      */     
/* 1510 */     this.queuePick.setProjectionMatrix(this.projectionMatrixWorld);
/* 1511 */     this.queuePick.setViewMatrix(this.viewMatrixWorldRender);
/* 1512 */     this.queuePick.setFrustum(Frustum.mainFrustum);
/* 1513 */     this.queuePick.setNoFog();
/*      */     
/* 1515 */     this.queueItemPlacer.setProjectionMatrix(this.projectionMatrixWorld);
/* 1516 */     this.queueItemPlacer.setViewMatrix(this.viewMatrixWorldRender);
/* 1517 */     this.queueItemPlacer.setFrustum(Frustum.mainFrustum);
/* 1518 */     this.queueItemPlacer.setNoFog();
/* 1519 */     renderPickedItem(this.queuePick);
/*      */     
/* 1521 */     this.fishingSystem.tick();
/*      */     
/* 1523 */     this.queueActivity.setProjectionMatrix(this.projectionMatrixWorld);
/* 1524 */     this.queueActivity.setViewMatrix(this.viewMatrixWorldRender);
/* 1525 */     this.queueActivity.setFrustum(Frustum.mainFrustum);
/* 1526 */     this.queueActivity.setPrimaryLightManager(this.world.getLightManager(0));
/* 1527 */     this.queueActivity.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 1528 */     this.fishingSystem.render(this.queueActivity);
/*      */ 
/*      */     
/* 1531 */     if (this.shadowMapRenderer != null) {
/* 1532 */       this.shadowMapRenderer.finalizeShadowMap();
/*      */     }
/* 1534 */     if (SkyOcclusion.getInstance() != null) {
/* 1535 */       SkyOcclusion.getInstance().render();
/*      */     }
/* 1537 */     if (this.itemPlacer.isActive()) {
/* 1538 */       this.itemPlacer.renderOffscreen(width, height);
/*      */     }
/* 1540 */     VertexBuffer.deleteDeferred();
/* 1541 */     IndexBuffer.deleteDeferred();
/* 1542 */     FBO.deleteDeferred();
/*      */ 
/*      */     
/* 1545 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_WAIT);
/* 1546 */     while (this.numJobs.get() > 0)
/* 1547 */       JobManager.getInstance().yield(); 
/* 1548 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_WAIT);
/*      */ 
/*      */     
/* 1551 */     if (this.shadowMapRenderer != null) {
/* 1552 */       this.shadowMapRenderer.blurShadowMap();
/*      */     }
/*      */     
/* 1555 */     if (Frustum.mainFrustum.surfaceVisible) {
/*      */       
/* 1557 */       finalizeTerrainTextures(true);
/* 1558 */       finalizeReflectionTexture(true);
/*      */       
/* 1560 */       this.terrainRenderer.patchTerrainPrimitiveTextures(this.queueTerrain);
/*      */     } 
/*      */     
/* 1563 */     preparePostProcess(width, height);
/*      */ 
/*      */     
/* 1566 */     if (this.useDeferredShading) {
/*      */       
/* 1568 */       this.pipelineWorldDeferred.setTarget(this.targetRender);
/* 1569 */       this.pipelineWorldDeferred.clear(true, true, Color.BLACK, 1.0F);
/* 1570 */       this.pipelineWorldDeferred.flush();
/*      */       
/* 1572 */       this.deferredRenderer.performLightingPass();
/* 1573 */       this.pipelineWorldForward.setTarget((Target)this.deferredRenderer.getPostLightTarget());
/* 1574 */       this.pipelineWorldForward.clear(false, false, Color.BLACK, 0.0F);
/* 1575 */       this.pipelineWorldForward.flush();
/*      */ 
/*      */       
/* 1578 */       this.pipelineScreen.setTarget(this.targetScreen);
/* 1579 */       renderPostProcess(width, height);
/* 1580 */       this.pipelineScreen.flush();
/*      */     }
/*      */     else {
/*      */       
/* 1584 */       this.pipelineWorldDeferred.setTarget(this.targetRender);
/* 1585 */       this.pipelineWorldDeferred.flush();
/*      */ 
/*      */       
/* 1588 */       this.pipelineScreen.setTarget(this.targetScreen);
/* 1589 */       renderPostProcess(width, height);
/* 1590 */       this.pipelineScreen.flush();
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
/*      */   public void postRender() {
/* 1608 */     finalizeTerrainTextures(true);
/* 1609 */     finalizeReflectionTexture(true);
/*      */     
/* 1611 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_CLEANUP);
/* 1612 */     this.queueSkyWorld.clear();
/* 1613 */     this.queueCave.clear();
/* 1614 */     this.queueCaveObjects.clear();
/* 1615 */     this.queueCaveObjectsTransparent.clear();
/* 1616 */     this.queueTerrain.clear();
/* 1617 */     this.queueWater.clear();
/* 1618 */     this.queueCellObjects.clear();
/* 1619 */     this.queueCellObjectsTransparent.clear();
/* 1620 */     this.queueCellStructures.clear();
/* 1621 */     this.queueCellVegetation.clear();
/* 1622 */     this.queueCellDecoration.clear();
/* 1623 */     this.queueGrass.clear();
/* 1624 */     this.queueParticles.clear();
/* 1625 */     this.queueParticlesSolid.clear();
/* 1626 */     this.queueParticlesSolidWater.clear();
/* 1627 */     this.queueWeather.clear();
/* 1628 */     this.queueEffect.clear();
/* 1629 */     this.queuePlayer.clear();
/* 1630 */     this.queuePick.clear();
/* 1631 */     this.queueItemPlacer.clear();
/* 1632 */     this.queueActivity.clear();
/* 1633 */     this.queueOcclusion.clear();
/* 1634 */     this.queuePostProcess.clear();
/* 1635 */     this.queuePostFrame.clear();
/*      */     
/* 1637 */     for (TileDecorator decorator : TileDecorator.getAllDecorators())
/*      */     {
/* 1639 */       decorator.frameTick();
/*      */     }
/*      */     
/* 1642 */     GLPooler.clear();
/* 1643 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_CLEANUP);
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearBackBuffer(int width, int height) {
/* 1648 */     this.pipelineWorldForward.setViewport(0, 0, width, height);
/* 1649 */     this.pipelineWorldForward.clear(true, true, Color.BLACK, 1.0F);
/* 1650 */     this.pipelineWorldForward.flush();
/*      */     
/* 1652 */     if (this.useDeferredShading) {
/*      */       
/* 1654 */       this.pipelineWorldDeferred.setViewport(0, 0, width, height);
/* 1655 */       this.pipelineWorldDeferred.clear(true, true, Color.BLACK, 1.0F);
/* 1656 */       this.pipelineWorldDeferred.flush();
/*      */     } 
/*      */     
/* 1659 */     this.pipelineScreen.setViewport(0, 0, width, height);
/* 1660 */     this.pipelineScreen.clear(true, true, Color.BLACK, 1.0F);
/* 1661 */     this.pipelineScreen.flush();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void renderTerrainTextures(int width, int height) {
/* 1667 */     if (!Frustum.mainFrustum.surfaceVisible && !Frustum.reflectionFrustum.surfaceVisible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1672 */     int offscreenSize = Options.getTextureSize(Options.offscreenTextureSize);
/*      */     
/* 1674 */     if (Options.useFBO.disabled()) {
/*      */       
/* 1676 */       int size = offscreenSize;
/* 1677 */       while (size > width || size > height)
/*      */       {
/* 1679 */         size /= 2;
/*      */       }
/*      */       
/* 1682 */       if (size == 0)
/*      */       {
/* 1684 */         throw GameCrashedException.forFailure("Invalid texture size for " + width + " x " + height);
/*      */       }
/*      */       
/* 1687 */       offscreenSize = size;
/*      */     } 
/*      */     
/* 1690 */     this.terrainRenderer.renderTerrainTextures(offscreenSize);
/*      */   }
/*      */ 
/*      */   
/*      */   private final void finalizeTerrainTextures(boolean force) {
/* 1695 */     this.terrainRenderer.finalizeTerrainTextures(force);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderReflection(int width, int height) {
/* 1701 */     if (!useReflections()) {
/*      */       return;
/*      */     }
/*      */     
/* 1705 */     if (this.world.getPlayer().isDead() || !this.waterVisible || this.waterRenderer.isReflectionOccluded()) {
/*      */       return;
/*      */     }
/* 1708 */     int offscreenSize = Options.getTextureSize(Options.offscreenTextureSize);
/*      */     
/* 1710 */     if (Options.useFBO.disabled()) {
/*      */       
/* 1712 */       int size = offscreenSize;
/* 1713 */       while (size > width || size > height)
/*      */       {
/* 1715 */         size /= 2;
/*      */       }
/*      */       
/* 1718 */       if (size == 0)
/*      */       {
/* 1720 */         throw GameCrashedException.forFailure("Invalid texture size for " + width + " x " + height);
/*      */       }
/*      */       
/* 1723 */       offscreenSize = size;
/*      */     } 
/*      */     
/* 1726 */     if (useAdvancedWater()) {
/* 1727 */       offscreenSize = AdvancedWaterRenderer.getReflectionTextureSize();
/*      */     }
/* 1729 */     this.waterRenderer.renderReflectionTexture(offscreenSize, Frustum.mainFrustum, Frustum.reflectionFrustum, this.projectionMatrixReflection, this.viewMatrixReflectionRender);
/*      */   }
/*      */ 
/*      */   
/*      */   private final void finalizeReflectionTexture(boolean force) {
/* 1734 */     this.waterRenderer.finalizeReflectionTexture(force);
/*      */   }
/*      */ 
/*      */   
/*      */   private void preparePostProcess(int width, int height) {
/* 1739 */     if (this.itemPlacer.isActive())
/*      */     {
/* 1741 */       this.itemPlacer.analyzeOffscreen(this.xMouse, this.yMouse);
/*      */     }
/*      */     
/* 1744 */     if (!this.useDeferredShading) {
/*      */       
/* 1746 */       this.targetRender = this.targetScreen;
/*      */       
/*      */       return;
/*      */     } 
/* 1750 */     float ssModifier = Options.getResolutionModifier();
/* 1751 */     if (this.framePostProcessor.setSize((int)(width * ssModifier), (int)(height * ssModifier))) {
/*      */       
/* 1753 */       this.deferredRenderer.setSize((int)(width * ssModifier), (int)(height * ssModifier));
/* 1754 */       this.targetRender = (Target)this.deferredRenderer.getRenderTarget();
/* 1755 */       this.pipelineScreen.setTarget(this.targetRender);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderPostProcess(int width, int height) {
/* 1762 */     if (this.world.getPlayer().isUsingBinoculars()) {
/*      */       
/* 1764 */       this.targetRender.activate();
/* 1765 */       updatePickDistance(width, height);
/* 1766 */       this.targetRender.deactivate();
/*      */     } 
/*      */     
/* 1769 */     if (this.debugLight != null) {
/*      */       
/* 1771 */       this.targetRender.activate();
/* 1772 */       this.debugLight.setPosFromMouse(width, height, this.xMouse, this.yMouse);
/* 1773 */       this.targetRender.deactivate();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1778 */     if (this.useDeferredShading)
/*      */     {
/* 1780 */       this.framePostProcessor.finishPostprocess(this.queuePostFrame);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1787 */     float damage = (this.world.getPlayer().getDamage() - 0.5F) * 2.0F;
/* 1788 */     if (damage > 0.0F) {
/*      */       
/* 1790 */       if (damage > 1.0F)
/* 1791 */         damage = 1.0F; 
/* 1792 */       float time = this.world.getSecondsPlayed();
/*      */       
/* 1794 */       this.postprocessRenderer.renderDeadEffect(this.queuePostFrame, (float)(Math.sin((time / 4.0F)) * 0.25D + 0.75D) * damage * damage);
/*      */     } 
/*      */     
/* 1797 */     DrumrollEffectUtils.getInstance().renderDrumrollEffect(this.queuePostFrame, this.world, width, height);
/*      */     
/* 1799 */     if (this.world.getPlayer().isUsingBinoculars())
/*      */     {
/* 1801 */       this.postprocessRenderer.renderBinocularsEffect(this.queuePostFrame, width, height);
/*      */     }
/*      */     
/* 1804 */     this.postprocessRenderer.renderBrightness(this.queuePostFrame);
/*      */   }
/*      */ 
/*      */   
/*      */   private void updatePickDistance(int width, int height) {
/* 1809 */     float[] pickPos = GLHelper.screenPosToWorld(width, height, width / 2, height / 2);
/* 1810 */     float xd = pickPos[0] - this.xPlayer;
/* 1811 */     float yd = pickPos[1] - this.hPlayer;
/* 1812 */     float zd = pickPos[2] - this.yPlayer;
/* 1813 */     this.world.getHud().setPickDistance((float)Math.sqrt((xd * xd + yd * yd + zd * zd)));
/*      */   }
/*      */ 
/*      */   
/*      */   private void updatePlacePosition(int width, int height) {
/* 1818 */     float[] pos = GLHelper.screenPosToWorld(width, height, this.xMouse, this.yMouse);
/* 1819 */     this.itemPlacer.setPosition(pos[0], pos[1], pos[2]);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderPickedItem(Queue queue) {
/* 1824 */     if (this.itemPlacer.isActive()) {
/*      */       
/* 1826 */       renderPlacingItem(this.queueItemPlacer);
/*      */       
/*      */       return;
/*      */     } 
/* 1830 */     if (this.pickedItem == null || !Options.renderPicked.value()) {
/*      */       return;
/*      */     }
/* 1833 */     float br = (this.pickFade.getValue(this.world.getTickFraction()) * 4.5F + 3.5F) * (this.pickedItem.getOutlineColor()).a;
/* 1834 */     br = Math.max(br, 3.5F);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1843 */     RenderState renderStateFill = new RenderState();
/* 1844 */     RenderState renderStateFillDepth = new RenderState();
/* 1845 */     RenderState renderStateOutline = new RenderState();
/* 1846 */     Color color = new Color(this.pickedItem.getOutlineColor());
/*      */     
/* 1848 */     color.a = br;
/*      */     
/* 1850 */     renderStateFill.alphaval = color.a;
/* 1851 */     color.a *= (this.pickedItem.getOutlineColor()).a;
/*      */     
/* 1853 */     renderStateFill.twosided = false;
/* 1854 */     renderStateFill.depthtest = Primitive.TestFunc.ALWAYS;
/* 1855 */     renderStateFill.depthwrite = true;
/* 1856 */     renderStateFill.customstate = this.customPickFill;
/* 1857 */     renderStateFill.nolight = true;
/*      */     
/* 1859 */     this.pickedItem.renderPicked(queue, renderStateFill, color);
/*      */     
/* 1861 */     color.a = br * 0.25F;
/* 1862 */     renderStateOutline.alphaval = color.a;
/* 1863 */     color.a *= (this.pickedItem.getOutlineColor()).a;
/*      */     
/* 1865 */     renderStateOutline.twosided = false;
/* 1866 */     renderStateOutline.depthtest = Primitive.TestFunc.LESS;
/* 1867 */     renderStateOutline.depthwrite = false;
/* 1868 */     renderStateOutline.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 1869 */     renderStateOutline.customstate = this.customPickOutline;
/* 1870 */     renderStateOutline.nolight = true;
/*      */     
/* 1872 */     this.pickedItem.renderPicked(queue, renderStateOutline, color);
/*      */     
/* 1874 */     renderStateFillDepth.customstate = this.customPickFillDepth;
/* 1875 */     renderStateFillDepth.depthtest = Primitive.TestFunc.ALWAYS;
/* 1876 */     renderStateFillDepth.nolight = true;
/* 1877 */     this.pickedItem.renderPicked(queue, renderStateFillDepth, color);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderPlacingItem(Queue queue) {
/* 1882 */     this.itemPlacer.render(queue);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderPlayerModel(Queue queue, float h, Color color, ModelRenderMode mode) {
/* 1887 */     Transform tform = new Transform();
/* 1888 */     tform.translation.set(this.xPlayer - this.world.getRenderOriginX(), h, this.yPlayer - this.world.getRenderOriginY());
/* 1889 */     tform.rotation.fromAngles((float)Math.toRadians(-4.0D), (float)Math.toRadians((-this.world.getPlayerRotX() + 180.0F)), 0.0F);
/* 1890 */     tform.rotation.mult(this.playerModelViewRotate);
/*      */     
/* 1892 */     this.world.getPlayer().getPlayerBody().getMountOffset().addRotatedMountOffset(tform, this.world
/* 1893 */         .getPlayer().getCarrierCreature(), false, false);
/*      */     
/* 1895 */     Matrix modelMatrix = Matrix.createIdentity();
/* 1896 */     modelMatrix.fromTransform(tform);
/*      */     
/* 1898 */     this.world.getPlayer().getPlayerBody().renderEquipment(queue, modelMatrix, color, mode);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderPlayer(Queue queue, boolean secondaryLights) {
/* 1903 */     int playerLayer = this.world.getPlayerLayer();
/*      */     
/* 1905 */     queue.setPrimaryLightManager(this.world.getLightManager(playerLayer));
/*      */     
/* 1907 */     if (secondaryLights)
/*      */     {
/* 1909 */       Cell cell = this.cellRenderer.findCell(this.xPlayer, this.yPlayer, playerLayer);
/*      */     }
/*      */     
/* 1912 */     renderPlayerModel(queue, this.hPlayerBase, null, ModelRenderMode.RENDER_NORMAL);
/*      */     
/* 1914 */     if (secondaryLights) {
/* 1915 */       queue.setSecondaryLightManager(null);
/*      */     }
/*      */   }
/*      */   
/*      */   public void renderPlayerShadow(Queue queue) {
/* 1920 */     this.world.getSky().getShadowColor(this.skyShadowColor);
/* 1921 */     renderPlayerModel(queue, this.hPlayerBase, this.skyShadowColor, ModelRenderMode.RENDER_SHADOW);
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
/*      */   public void terrainNormalsUpdated(TerrainDataBuffer terrainBuffer) {
/* 1992 */     if (terrainBuffer == this.world.getNearTerrainBuffer()) {
/* 1993 */       this.nearNormalTextureDirty = true;
/*      */     } else {
/* 1995 */       this.distantNormalTextureDirty = true;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addParticle(Particle particle) {
/* 2000 */     this.particleRenderer.addParticle(particle);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getNearNormalTexture() {
/* 2010 */     if (this.nearNormalTextureDirty)
/*      */     {
/* 2012 */       updateNearNormalTexture();
/*      */     }
/* 2014 */     return this.nearNormalTextureId;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getDistantNormalTexture() {
/* 2019 */     if (this.distantNormalTextureDirty)
/*      */     {
/* 2021 */       updateDistantNormalTexture();
/*      */     }
/* 2023 */     return this.distantNormalTextureId;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void preloadAssets(boolean serverTimeReceived) {
/* 2034 */     if (serverTimeReceived)
/*      */     {
/*      */       
/* 2037 */       for (Tiles.Tile tile : Tiles.Tile.getTiles()) {
/*      */         
/* 2039 */         if (tile != null) {
/*      */           
/* 2041 */           TerrainTexture.getTileTexture(this.world, tile);
/* 2042 */           if (GLHelper.useNormalMaps()) {
/* 2043 */             TerrainTexture.getTileNormalMap(tile);
/*      */           }
/*      */         } 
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
/*      */   public final World getWorld() {
/* 2061 */     return this.world;
/*      */   }
/*      */ 
/*      */   
/*      */   public final SkyRenderer getSkyRenderer() {
/* 2066 */     return this.skyRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final TerrainRenderer getTerrainRenderer() {
/* 2071 */     return this.terrainRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final CaveRender getCaveRenderer() {
/* 2076 */     return this.caveRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final WaterRenderer getWaterRenderer() {
/* 2081 */     return this.waterRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final CellRenderer getCellRenderer() {
/* 2086 */     return this.cellRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final EffectRender getEffectRenderer() {
/* 2091 */     return this.effectRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final ParticleRenderer getParticleRenderer() {
/* 2096 */     return this.particleRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getPlayerX() {
/* 2101 */     return this.xPlayer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getPlayerY() {
/* 2106 */     return this.yPlayer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getPlayerH() {
/* 2111 */     return this.hPlayer;
/*      */   }
/*      */ 
/*      */   
/*      */   private final void calculateCamera() {
/* 2116 */     if (isFreeCamera()) {
/*      */ 
/*      */ 
/*      */       
/* 2120 */       float speedModifier = this.world.getHud().isControlDown() ? 0.0F : (this.world.getHud().isShiftDown() ? 1.0F : (this.world.getHud().isAltDown() ? 0.01F : 0.1F));
/* 2121 */       float cameraSpeed = speedModifier * 200.0F * this.world.getFrameDelta();
/*      */       
/* 2123 */       Set<ActionClass> activeKeys = getWorld().getPlayer().getActiveKeys();
/* 2124 */       if (activeKeys.contains(ActionClass.MOVE_FORWARD)) {
/*      */         
/* 2126 */         this.cameraX = (float)(this.cameraX + Math.sin(this.cameraRotX) * Math.cos(this.cameraRotY) * cameraSpeed);
/* 2127 */         this.cameraY = (float)(this.cameraY + -Math.sin(this.cameraRotY) * cameraSpeed);
/* 2128 */         this.cameraZ = (float)(this.cameraZ + -Math.cos(this.cameraRotX) * Math.cos(this.cameraRotY) * cameraSpeed);
/*      */       } 
/* 2130 */       if (activeKeys.contains(ActionClass.MOVE_BACK)) {
/*      */         
/* 2132 */         this.cameraX = (float)(this.cameraX + -Math.sin(this.cameraRotX) * Math.cos(this.cameraRotY) * cameraSpeed);
/* 2133 */         this.cameraY = (float)(this.cameraY + Math.sin(this.cameraRotY) * cameraSpeed);
/* 2134 */         this.cameraZ = (float)(this.cameraZ + Math.cos(this.cameraRotX) * Math.cos(this.cameraRotY) * cameraSpeed);
/*      */       } 
/* 2136 */       if (activeKeys.contains(ActionClass.MOVE_LEFT)) {
/*      */         
/* 2138 */         this.cameraX = (float)(this.cameraX + -Math.cos(this.cameraRotX) * cameraSpeed);
/* 2139 */         this.cameraZ = (float)(this.cameraZ + -Math.sin(this.cameraRotX) * cameraSpeed);
/*      */       } 
/* 2141 */       if (activeKeys.contains(ActionClass.MOVE_RIGHT))
/*      */       {
/* 2143 */         this.cameraX = (float)(this.cameraX + Math.cos(this.cameraRotX) * cameraSpeed);
/* 2144 */         this.cameraZ = (float)(this.cameraZ + Math.sin(this.cameraRotX) * cameraSpeed);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 2149 */       this.cameraX = this.xPlayer + this.cameraOffset.getX();
/* 2150 */       this.cameraY = this.hPlayer + this.cameraOffset.getY();
/* 2151 */       this.cameraZ = this.yPlayer + this.cameraOffset.getZ();
/* 2152 */       this.cameraRotX = (float)Math.toRadians(this.world.getPlayerRotX());
/* 2153 */       this.cameraRotY = (float)Math.toRadians(this.world.getPlayerRotY());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void turnCamera(int dx, int dy) {
/* 2159 */     float sens = 0.1F;
/* 2160 */     this.cameraRotX += dx / 2.0F * 0.1F / 10.0F % 360.0F;
/* 2161 */     if (this.cameraRotX < 0.0F) {
/* 2162 */       this.cameraRotX = (float)(this.cameraRotX + 6.283185307179586D);
/*      */     }
/* 2164 */     this.cameraRotY += dy / 2.0F * 0.1F / 10.0F;
/* 2165 */     if (this.cameraRotY < -1.5707963267948966D)
/* 2166 */       this.cameraRotY = -1.5707964F; 
/* 2167 */     if (this.cameraRotY > 1.5707963267948966D) {
/* 2168 */       this.cameraRotY = 1.5707964F;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleFreeCamera() {
/* 2174 */     this.freeCamera = !this.freeCamera;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isFreeCamera() {
/* 2179 */     return this.freeCamera;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getCameraX() {
/* 2184 */     return this.cameraX;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getCameraY() {
/* 2189 */     return this.cameraY;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getCameraZ() {
/* 2194 */     return this.cameraZ;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isWaterVisible() {
/* 2199 */     return this.waterVisible;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MeshInstanceManager getMeshInstanceManager() {
/* 2204 */     return this.meshInstanceManager;
/*      */   }
/*      */ 
/*      */   
/*      */   public final PickableUnit getPickedItem() {
/* 2209 */     return this.pickedItem;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Pipeline getPipeline() {
/* 2214 */     return this.pipelineWorldForward;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Texture getWorldShadowMap() {
/* 2219 */     return (this.shadowMapRenderer != null) ? this.shadowMapRenderer.getShadowMap() : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void updateRenderOrigin() {
/* 2224 */     this.terrainRenderer.refresh();
/* 2225 */     this.caveRenderer.setAllDirty();
/* 2226 */     this.cellRenderer.refresh();
/*      */     
/* 2228 */     this.grassRenderer.setAllDirty();
/* 2229 */     this.grassRenderer.gameTick();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setRenderOrigin(float x, float y) {
/* 2234 */     if (x == this.renderOriginX && y == this.renderOriginY)
/*      */       return; 
/* 2236 */     this.renderOriginX = x;
/* 2237 */     this.renderOriginY = y;
/* 2238 */     updateRenderOrigin();
/*      */   }
/*      */ 
/*      */   
/*      */   private final void tickRenderOrigin(float x, float y) {
/* 2243 */     if (Math.abs(x - this.renderOriginX) > 500.0F || Math.abs(y - this.renderOriginY) > 500.0F) {
/* 2244 */       setRenderOrigin(x, y);
/*      */     }
/*      */   }
/*      */   
/*      */   public final float getRenderOriginX() {
/* 2249 */     return this.renderOriginX;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getRenderOriginY() {
/* 2254 */     return this.renderOriginY;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onJobComplete(int token) {
/* 2259 */     if (token == this.pickJob) {
/* 2260 */       this.pickDone = true;
/*      */     } else {
/* 2262 */       this.numJobs.decrementAndGet();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void startPlacingItem(long id, String name, String model, byte material, float scale, byte rarity) {
/* 2267 */     this.itemPlacer.startPlacingItem(id, name, model, material, scale, rarity);
/*      */   }
/*      */ 
/*      */   
/*      */   public void cancelPlacingItem() {
/* 2272 */     this.itemPlacer.cancelPlacing(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public ItemPlacer getItemPlacer() {
/* 2277 */     return this.itemPlacer;
/*      */   }
/*      */ 
/*      */   
/*      */   public FishingSystem getFishing() {
/* 2282 */     return this.fishingSystem;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getScreenWidth() {
/* 2287 */     return this.targetScreen.getWidth();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getScreenHeight() {
/* 2292 */     return this.targetScreen.getHeight();
/*      */   }
/*      */ 
/*      */   
/*      */   public DebugMouseLight getDebugLight() {
/* 2297 */     return this.debugLight;
/*      */   }
/*      */ 
/*      */   
/*      */   public DeferredRenderer getDeferredRenderer() {
/* 2302 */     return this.deferredRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleDebugLight() {
/* 2307 */     if (this.debugLight == null) {
/*      */       
/* 2309 */       this.debugLight = new DebugMouseLight(this.world);
/*      */     }
/*      */     else {
/*      */       
/* 2313 */       this.debugLight.setAlive(false);
/* 2314 */       this.debugLight = null;
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\WorldRender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */