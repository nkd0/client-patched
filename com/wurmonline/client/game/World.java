/*      */ package com.wurmonline.client.game;
/*      */ 
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.collision.CollisionManager;
/*      */ import com.wurmonline.client.collision.advanced.CollisionManagerAdvanced;
/*      */ import com.wurmonline.client.comm.SimpleServerConnectionClass;
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowManager;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.WorldRender;
/*      */ import com.wurmonline.client.renderer.cave.CaveBufferChangeListener;
/*      */ import com.wurmonline.client.renderer.cell.ArmorMeshData;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderer;
/*      */ import com.wurmonline.client.renderer.gui.HeadsUpDisplay;
/*      */ import com.wurmonline.client.renderer.light.CaveLightManager;
/*      */ import com.wurmonline.client.renderer.light.MasterLightManager;
/*      */ import com.wurmonline.client.renderer.light.SurfaceLightManager;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ForwardKinematics;
/*      */ import com.wurmonline.client.renderer.structures.StructureTiles;
/*      */ import com.wurmonline.client.renderer.terrain.decorator.DecorationLeanBuffer;
/*      */ import com.wurmonline.client.renderer.terrain.sky.Sky;
/*      */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*      */ import com.wurmonline.client.sound.SoundEngine;
/*      */ import com.wurmonline.client.sound.SoundSource;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class World
/*      */ {
/*      */   private final NearTerrainDataBuffer nearTerrainBuffer;
/*      */   private final TerrainDataInformationProvider surfaceTerrainProvider;
/*      */   private final TerrainDataInformationProvider caveTerrainProvider;
/*      */   private final DistantTerrainDataBuffer distantTerrainBuffer;
/*      */   private CollisionManager collisionManager;
/*      */   private final PlayerObj player;
/*      */   private boolean ownBodyAdded;
/*      */   private boolean insideStructure = false;
/*   55 */   private float secondsPlayed = 0.0F;
/*   56 */   private float secondsPlayedNextSendState = 10.0F + (float)(Math.random() * 5.0D);
/*   57 */   private float secondsPlayedDelta = 0.0F;
/*      */ 
/*      */   
/*      */   private long rawWurmTimeSeconds;
/*      */ 
/*      */   
/*      */   private long wurmTimeOffset;
/*      */ 
/*      */   
/*      */   private float tickFraction;
/*      */ 
/*      */   
/*      */   private final Sky sky;
/*      */ 
/*      */   
/*      */   private final SeasonManager seasonManager;
/*      */   
/*      */   private HeadsUpDisplay hud;
/*      */   
/*      */   private final DecorationLeanBuffer grassLeanBuffer;
/*      */   
/*   78 */   private final Weather weather = new Weather(this);
/*      */ 
/*      */   
/*      */   private final CaveDataBuffer caveBuffer;
/*      */ 
/*      */   
/*      */   private CellRenderer cellRenderer;
/*      */   
/*   86 */   private PickableUnit currentHoveredObject = null;
/*      */   
/*   88 */   private MasterLightManager lightManagerSurface = (MasterLightManager)new SurfaceLightManager(this);
/*   89 */   private MasterLightManager lightManagerCave = (MasterLightManager)new CaveLightManager(this);
/*      */   
/*      */   private final InventoryMetaWindowManager inventoryManager;
/*      */   
/*      */   private int timeTicks;
/*      */   
/*   95 */   private String stra = "";
/*      */   
/*      */   private boolean takeScreenShot = false;
/*   98 */   private long nextScreenshotSeries = -1L;
/*   99 */   private long nextScreenshotID = -1L;
/*      */ 
/*      */   
/*      */   private SoundEngine<?> soundEngine;
/*      */ 
/*      */   
/*      */   private boolean wantsRefresh = false;
/*      */ 
/*      */   
/*      */   private final WurmClientBase client;
/*      */ 
/*      */   
/*  111 */   private final Map<Integer, String> templateItemModelNameList = new HashMap<>();
/*      */   
/*  113 */   private final Map<Byte, KingdomInfo> kingdomList = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  119 */   private Map<String, ArmorMeshData> armorData = null;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  124 */   private final Map<Long, CellRenderable> corpsesToAddLaterList = new HashMap<>();
/*      */   
/*  126 */   private final List<CellRenderable> removeDeadCreatureCellRenderable = new ArrayList<>();
/*      */   
/*  128 */   private final ForwardKinematics forwardKinematics = new ForwardKinematics();
/*      */   
/*  130 */   private StructureTiles structureTiles = new StructureTiles();
/*      */ 
/*      */   
/*      */   private boolean fadedMusic = false;
/*      */   
/*  135 */   private static int jarFileSize = 0;
/*      */ 
/*      */   
/*  138 */   private static int jarFileHash = 0;
/*      */   
/*      */   private ModelResourceWrapper floorPicking;
/*      */   
/*      */   private ModelResourceWrapper bridgePicking;
/*      */   
/*      */   private boolean drumrollEffectRequested = false;
/*      */   
/*      */   private boolean isEpic;
/*      */   
/*      */   private int cluster;
/*      */   
/*      */   private String serverName;
/*      */   private boolean playSoundFromServer = true;
/*  152 */   private WorldRender worldRenderer = null;
/*      */   
/*  154 */   private int worldSize = 0;
/*      */ 
/*      */   
/*      */   public World(WurmClientBase client) {
/*  158 */     this.client = client;
/*  159 */     this.grassLeanBuffer = new DecorationLeanBuffer(this);
/*  160 */     this.nearTerrainBuffer = new NearTerrainDataBuffer();
/*  161 */     this.surfaceTerrainProvider = this.nearTerrainBuffer;
/*  162 */     this.distantTerrainBuffer = new DistantTerrainDataBuffer();
/*  163 */     this.caveBuffer = new CaveDataBuffer(this);
/*  164 */     this.caveTerrainProvider = this.caveBuffer;
/*  165 */     this.player = new PlayerObj(this);
/*  166 */     this.inventoryManager = new InventoryMetaWindowManager();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  171 */     this.collisionManager = (CollisionManager)new CollisionManagerAdvanced(this);
/*  172 */     this.sky = new Sky(this);
/*  173 */     this.seasonManager = new SeasonManager(this);
/*  174 */     getWeather().setSky(this.sky);
/*      */     
/*  176 */     CellRenderable.init(this);
/*      */     
/*  178 */     initializeGlobalPickingModels();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSoundEngine(SoundEngine<?> newSoundEngine) {
/*  184 */     this.soundEngine = newSoundEngine;
/*      */     
/*  186 */     if (this.soundEngine != null) {
/*      */       
/*  188 */       this.soundEngine.createAmbientsArray(this.surfaceTerrainProvider, this.caveTerrainProvider);
/*  189 */       this.nearTerrainBuffer.addListener((TerrainChangeListener)this.soundEngine);
/*  190 */       this.caveBuffer.addCaveBufferListener((CaveBufferChangeListener)this.soundEngine);
/*  191 */       this.soundEngine.setPersonalSoundSource((SoundSource)this.player.getPos());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  197 */     this.timeTicks++;
/*      */     
/*  199 */     if (this.timeTicks % 3 == 0) {
/*  200 */       this.rawWurmTimeSeconds++;
/*      */     }
/*  202 */     setSecondsPlayed(0.0F);
/*      */     
/*  204 */     Debugs.beginDebugTimer(Debugs.WORLD_TICK_CELL);
/*  205 */     this.cellRenderer.tick();
/*  206 */     Debugs.endDebugTimer(Debugs.WORLD_TICK_CELL);
/*      */     
/*  208 */     Debugs.beginDebugTimer(Debugs.WORLD_TICK_PLAYER);
/*  209 */     this.player.gametick();
/*  210 */     Debugs.endDebugTimer(Debugs.WORLD_TICK_PLAYER);
/*      */     
/*  212 */     Debugs.beginDebugTimer(Debugs.WORLD_TICK_HUD);
/*  213 */     this.hud.gameTick();
/*  214 */     Debugs.endDebugTimer(Debugs.WORLD_TICK_HUD);
/*      */     
/*  216 */     Debugs.beginDebugTimer(Debugs.WORLD_TICK_GRASS);
/*  217 */     this.grassLeanBuffer.tick();
/*  218 */     Debugs.endDebugTimer(Debugs.WORLD_TICK_GRASS);
/*      */ 
/*      */     
/*  221 */     int gcTickInterval = 14400;
/*  222 */     if (this.timeTicks % 14400 == 0)
/*      */     {
/*  224 */       System.gc();
/*      */     }
/*      */     
/*  227 */     if (this.timeTicks % 1440 == 0)
/*      */     {
/*  229 */       this.seasonManager.tick(getWurmTime());
/*      */     }
/*      */     
/*  232 */     if (!this.fadedMusic && this.secondsPlayed > 15.0F)
/*      */     {
/*  234 */       this.fadedMusic = getClient().fadeOutStartMusic();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSecondsPlayed(float newTickFraction) {
/*  240 */     float lastSecondsPlayed = this.secondsPlayed;
/*      */     
/*  242 */     this.tickFraction = newTickFraction;
/*  243 */     this.secondsPlayed = (this.timeTicks + newTickFraction) / 24.0F;
/*      */     
/*  245 */     this.secondsPlayedDelta = this.secondsPlayed - lastSecondsPlayed;
/*      */     
/*  247 */     this.hud.setSecondsPlayed(this.secondsPlayed);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStra(String str) {
/*  252 */     this.stra = str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getSecondsPlayed() {
/*  263 */     return this.secondsPlayed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void clear() {
/*  268 */     this.nearTerrainBuffer.clear();
/*  269 */     this.distantTerrainBuffer.clear();
/*  270 */     this.caveBuffer.clear();
/*  271 */     this.player.clear();
/*  272 */     this.cellRenderer.clear();
/*  273 */     this.inventoryManager.clear();
/*  274 */     getCollisionManager().clear();
/*      */ 
/*      */     
/*  277 */     this.lightManagerSurface.clear();
/*  278 */     this.lightManagerCave.clear();
/*  279 */     this.worldRenderer.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  285 */     if (this.ownBodyAdded)
/*      */     {
/*  287 */       addOwnBody();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeOwnBody() {
/*  293 */     if (this.ownBodyAdded) {
/*      */       
/*  295 */       this.cellRenderer.removeRenderable((CellRenderable)this.player.getPlayerBody(), false);
/*  296 */       this.ownBodyAdded = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void addOwnBody() {
/*  302 */     this.cellRenderer.addRenderable((CellRenderable)this.player.getPlayerBody());
/*  303 */     this.ownBodyAdded = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOwnBodyAdded() {
/*  313 */     return this.ownBodyAdded;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWurmTimeOffsetFromTime(int hour, int minute, int second) {
/*  318 */     long rawTime = getWurmTime() - getWurmTimeOffset();
/*  319 */     int seconds = (int)rawTime % 60;
/*  320 */     int minutes = (int)(rawTime / 60L) % 60;
/*  321 */     int hours = (int)(rawTime / 60L / 60L) % 24;
/*      */     
/*  323 */     long newOffset = (hour * 60 * 60 + minute * 60 + second - seconds - minutes * 60 - hours * 60 * 60);
/*  324 */     setWurmTimeOffset(newOffset);
/*  325 */     if (getSky().isTimeFrozen()) {
/*      */       
/*  327 */       getSky().setTimeFrozen(false);
/*  328 */       getSky().setTime();
/*  329 */       getSky().setTimeFrozen(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWurmTimeOffset(long newTimeOffset) {
/*  335 */     this.wurmTimeOffset = newTimeOffset;
/*      */   }
/*      */ 
/*      */   
/*      */   public long getWurmTimeOffset() {
/*  340 */     return this.wurmTimeOffset;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setInitialWurmTime(long wurmTimeSeconds) {
/*  345 */     this.timeTicks = 0;
/*  346 */     this.rawWurmTimeSeconds = wurmTimeSeconds;
/*  347 */     this.seasonManager.initialize(wurmTimeSeconds, getPlayerPosH());
/*      */     
/*  349 */     getClient().preloadAssets();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setJarFileStuff(int size, int hash) {
/*  357 */     jarFileSize = size;
/*  358 */     jarFileHash = hash;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWurmTime(long wurmTimeSeconds) {
/*  363 */     this.rawWurmTimeSeconds = wurmTimeSeconds;
/*      */   }
/*      */ 
/*      */   
/*      */   public long getWurmTime() {
/*  368 */     return this.rawWurmTimeSeconds + this.wurmTimeOffset;
/*      */   }
/*      */ 
/*      */   
/*      */   public void activateHoveredItem() {
/*  373 */     if (getClient().isMouseUnavailable()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  378 */     this.hud.setActiveToolAt(getClient().getXMouse(), getClient().getYMouse());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendHoveredAction(PlayerAction action) {
/*  389 */     if (getClient().isMouseUnavailable()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  394 */     long[] oids = null;
/*      */     
/*  396 */     if ((action.getTargetMask() & 0x100) != 0) {
/*      */ 
/*      */       
/*  399 */       int x = getClient().getXMouse();
/*  400 */       int y = getClient().getYMouse();
/*  401 */       oids = this.hud.getCommandTargetsFrom(x, y);
/*      */     } 
/*      */     
/*  404 */     if (oids == null)
/*      */     {
/*      */       
/*  407 */       if (this.currentHoveredObject != null)
/*      */       {
/*  409 */         if (this.currentHoveredObject.targetMatches(action.getTargetMask())) {
/*  410 */           oids = new long[] { this.currentHoveredObject.getId() };
/*      */         }
/*      */       }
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
/*  439 */     if (oids != null && oids.length != 0)
/*      */     {
/*  441 */       this.hud.sendAction(action, oids);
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
/*      */   public void sendLocalAction(PlayerAction action) {
/*  454 */     if ((action.getTargetMask() & 0x1) == 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  459 */     int x = getPlayerCurrentTileX();
/*  460 */     int y = getPlayerCurrentTileY();
/*  461 */     long targetId = Tiles.getTileId(x, y, 0);
/*      */     
/*  463 */     this.hud.sendAction(action, targetId);
/*      */   }
/*      */ 
/*      */   
/*      */   public void signalTileChange(int newtilex, int newtiley) {
/*  468 */     setIsInsideStructure(this.cellRenderer.isHouseAt(newtilex, newtiley));
/*  469 */     this.cellRenderer.playerMoved();
/*  470 */     this.seasonManager.playerMoved(getPlayerPosH());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CaveDataBuffer getCaveBuffer() {
/*  478 */     return this.caveBuffer;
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
/*      */   public CellRenderer getCellRenderer() {
/*  497 */     return this.cellRenderer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCellRenderer(CellRenderer aCellRenderer) {
/*  506 */     this.cellRenderer = aCellRenderer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PickableUnit getCurrentHoveredObject() {
/*  514 */     return this.currentHoveredObject;
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearCurrentHoveredObject() {
/*  519 */     this.currentHoveredObject = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCurrentHoveredObject(PickableUnit aCurrentHoveredObject) {
/*  528 */     this.currentHoveredObject = aCurrentHoveredObject;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public DistantTerrainDataBuffer getDistantTerrainBuffer() {
/*  536 */     return this.distantTerrainBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public DecorationLeanBuffer getGrassLeanBuffer() {
/*  544 */     return this.grassLeanBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public HeadsUpDisplay getHud() {
/*  552 */     return this.hud;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHud(HeadsUpDisplay aHud) {
/*  561 */     this.hud = aHud;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InventoryMetaWindowManager getInventoryManager() {
/*  569 */     return this.inventoryManager;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInsideStructure() {
/*  574 */     return this.insideStructure;
/*      */   }
/*      */ 
/*      */   
/*      */   private void setIsInsideStructure(boolean isInsideStructure) {
/*  579 */     this.insideStructure = isInsideStructure;
/*  580 */     SoundEngine.playerIsInside = isInsideStructure;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PlayerObj getPlayer() {
/*  588 */     return this.player;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SimpleServerConnectionClass getServerConnection() {
/*  596 */     return getClient().getServerConnection();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Sky getSky() {
/*  604 */     return this.sky;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SeasonManager getSeasonManager() {
/*  612 */     return this.seasonManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SoundEngine<?> getSoundEngine() {
/*  620 */     return this.soundEngine;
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
/*      */   public boolean isScreenShotRequired() {
/*  637 */     return this.takeScreenShot;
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
/*      */   public void setScreenShotRequired(boolean aTakeScreenShot, long seriesID, long screenshotID) {
/*  650 */     this.takeScreenShot = aTakeScreenShot;
/*  651 */     this.nextScreenshotID = screenshotID;
/*  652 */     this.nextScreenshotSeries = seriesID;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getScreenshotSeries() {
/*  662 */     return this.nextScreenshotSeries;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getScreenshotID() {
/*  672 */     return this.nextScreenshotID;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public NearTerrainDataBuffer getNearTerrainBuffer() {
/*  680 */     return this.nearTerrainBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getTickFraction() {
/*  688 */     return this.tickFraction;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getFrameDelta() {
/*  693 */     return this.secondsPlayedDelta;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUsername() {
/*  701 */     return getServerConnection().getName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRefreshWanted() {
/*  710 */     return this.wantsRefresh;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWantsRefresh(boolean aWantsRefresh) {
/*  719 */     this.wantsRefresh = aWantsRefresh;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Weather getWeather() {
/*  727 */     return this.weather;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPlayerCurrentTileX() {
/*  737 */     return (int)(getPlayerPosX() / 4.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPlayerCurrentTileY() {
/*  747 */     return (int)(getPlayerPosY() / 4.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPlayerPosX() {
/*  755 */     return (getPlayer().getPos()).xPos.getValue(this.tickFraction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPlayerPosY() {
/*  763 */     return (getPlayer().getPos()).yPos.getValue(this.tickFraction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPlayerPosH() {
/*  771 */     return (getPlayer().getPos()).hPos.getValue(this.tickFraction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPlayerRotX() {
/*  779 */     return (getPlayer().getPos()).xRot.getValue(this.tickFraction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPlayerRotY() {
/*  787 */     return (getPlayer().getPos()).yRot.getValue(this.tickFraction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPlayerLayer() {
/*  795 */     return getPlayer().getPos().getLayer();
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRenderOriginX() {
/*  800 */     return this.worldRenderer.getRenderOriginX();
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRenderOriginY() {
/*  805 */     return this.worldRenderer.getRenderOriginY();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<Integer, String> getTemplateItemModelNameList() {
/*  813 */     return this.templateItemModelNameList;
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<Byte, KingdomInfo> getKingdomList() {
/*  818 */     return this.kingdomList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setArmorMeshDataList(Map<String, ArmorMeshData> armorData) {
/*  823 */     this.armorData = armorData;
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<String, ArmorMeshData> getArmorMeshDataList() {
/*  828 */     return this.armorData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getDayFraction() {
/*  838 */     long secondsTotal = getWurmTime();
/*  839 */     long secondsRemainder = secondsTotal % 86400L;
/*  840 */     return secondsRemainder / 86400.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isNight() {
/*  850 */     double hours = getDayFraction() * 24.0D;
/*      */     
/*  852 */     return (hours < 4.0D || hours > 20.0D);
/*      */   }
/*      */ 
/*      */   
/*  856 */   private static final String[] WURM_DAYS = new String[] { "day of the Ant", "Luck day", "day of the Wurm", "Wrath day", "day of Tears", "day of Sleep", "day of Awakening" };
/*      */ 
/*      */ 
/*      */   
/*  860 */   private static final String[] WURM_STARFALLS = new String[] { "starfall of Diamonds", "starfall of the Saw", "starfall of the Digging", "starfall of the Leaf", "Bears starfall", "Snakes starfall", "White Shark starfall", "starfall of Fires", "Raven's starfall", "starfall of Dancers", "starfall of Omens", "starfall of Silence" };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getWurmDate(long wurmSeconds) {
/*  873 */     long t = wurmSeconds;
/*  874 */     int seconds = (int)(t % 60L);
/*  875 */     t /= 60L;
/*  876 */     int minutes = (int)(t % 60L);
/*  877 */     t /= 60L;
/*  878 */     int hours = (int)(t % 24L);
/*  879 */     t /= 24L;
/*  880 */     int day = (int)(t % 7L);
/*  881 */     t /= 7L;
/*  882 */     int week = (int)(t % 4L) + 1;
/*  883 */     t /= 4L;
/*  884 */     int starfall = (int)(t % 12L);
/*  885 */     t /= 12L;
/*  886 */     int year = (int)t + 980;
/*      */     
/*  888 */     return String.format("It is %02d:%02d:%02d on %s in week %d of the %s in the year of %d", new Object[] { Integer.valueOf(hours), 
/*  889 */           Integer.valueOf(minutes), Integer.valueOf(seconds), WURM_DAYS[day], Integer.valueOf(week), WURM_STARFALLS[starfall], 
/*  890 */           Integer.valueOf(year) });
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<Long, CellRenderable> getCorpsesToAddLaterList() {
/*  895 */     return this.corpsesToAddLaterList;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<CellRenderable> getRemoveDeadCreatureCellRenderableList() {
/*  900 */     return this.removeDeadCreatureCellRenderable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ForwardKinematics getForwardKinematics() {
/*  910 */     return this.forwardKinematics;
/*      */   }
/*      */ 
/*      */   
/*      */   public CollisionManager getCollisionManager() {
/*  915 */     return this.collisionManager;
/*      */   }
/*      */ 
/*      */   
/*      */   public StructureTiles getStructureTiles() {
/*  920 */     return this.structureTiles;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getPickingForFloor() {
/*  929 */     return this.floorPicking;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getPickingForBridge() {
/*  938 */     return this.bridgePicking;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void initializeGlobalPickingModels() {
/*  945 */     this.floorPicking = ModelResourceLoader.getModel("model.picking.floor");
/*  946 */     this.bridgePicking = ModelResourceLoader.getModel("model.picking.bridges");
/*      */   }
/*      */ 
/*      */   
/*      */   public WurmClientBase getClient() {
/*  951 */     return this.client;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isDrumrollEffectRequested() {
/*  956 */     return this.drumrollEffectRequested;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDrumrollEffectRequested(boolean value) {
/*  961 */     this.drumrollEffectRequested = value;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MasterLightManager getLightManager(int layer) {
/*  966 */     if (layer < 0)
/*  967 */       return this.lightManagerCave; 
/*  968 */     return this.lightManagerSurface;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void prepareLightCaches(Frustum surfaceFrustum, Frustum caveFrustum) {
/*  973 */     this.lightManagerSurface.prepareRender(surfaceFrustum);
/*  974 */     this.lightManagerCave.prepareRender(caveFrustum);
/*      */   }
/*      */ 
/*      */   
/*      */   public WorldRender getWorldRenderer() {
/*  979 */     return this.worldRenderer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWorldRenderer(WorldRender worldRenderer) {
/*  984 */     this.worldRenderer = worldRenderer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setServerInformation(int cluster, boolean isEpic, String serverName) {
/*  995 */     this.cluster = cluster;
/*  996 */     this.isEpic = isEpic;
/*  997 */     this.serverName = serverName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isServerEpic() {
/* 1007 */     return this.isEpic;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getServerName() {
/* 1017 */     return this.serverName;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleServerSound() {
/* 1022 */     this.playSoundFromServer = !this.playSoundFromServer;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getPlaySoundFromServer() {
/* 1027 */     return this.playSoundFromServer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWorldSize(int worldSize) {
/* 1032 */     this.worldSize = worldSize;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getWorldSize() {
/* 1037 */     return this.worldSize;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\World.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */