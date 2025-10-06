/*      */ package com.wurmonline.client.game;
/*      */ 
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.console.ActionClass;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*      */ import com.wurmonline.client.renderer.RenderVector;
/*      */ import com.wurmonline.client.renderer.cell.Cell;
/*      */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*      */ import com.wurmonline.client.renderer.gui.PlayerStateButtons;
/*      */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*      */ import com.wurmonline.client.sound.SoundListener;
/*      */ import com.wurmonline.client.stats.Stats;
/*      */ import com.wurmonline.client.timing.IFloat;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.constants.WeatherConstants;
/*      */ import com.wurmonline.shared.util.MovementChecker;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import javax.vecmath.Tuple3f;
/*      */ import javax.vecmath.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class PlayerObj
/*      */   implements SoundListener
/*      */ {
/*      */   private static final float DEFAULT_CAMERA_OFFSET = 1.5F;
/*      */   public static final long NO_BRIDGE_CHANGE = -11L;
/*      */   public static final float MINIMUM_CAMERA_HEIGHT = 0.15F;
/*   59 */   private float cameraHeightOffSet = 1.5F;
/*      */   
/*   61 */   private final Set<ActionClass> keys = new HashSet<>();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   66 */   private final Set<ActionClass> tempKeys = new HashSet<>();
/*      */   
/*      */   private boolean autoRun = false;
/*      */   
/*      */   private boolean isShiftDown;
/*      */   
/*      */   private boolean isAltDown;
/*      */   
/*      */   private boolean isControlDown;
/*      */   
/*      */   private boolean isFlying;
/*      */   
/*      */   private boolean awaitingControllerCreature = false;
/*      */   
/*      */   private boolean awaitingTeleport = true;
/*      */   
/*      */   private boolean awaitingAttachment = false;
/*      */   
/*   84 */   private final PlayerPosition pos = new PlayerPosition();
/*      */ 
/*      */   
/*      */   private float xRotUsed;
/*      */ 
/*      */   
/*      */   private float yRotUsed;
/*      */ 
/*      */   
/*      */   private float xCarrierRotUsed;
/*      */ 
/*      */   
/*      */   private float endGlanceRot;
/*      */ 
/*      */   
/*      */   private float currentGlanceRot;
/*      */   
/*      */   private float xPosUsed;
/*      */   
/*      */   private float yPosUsed;
/*      */   
/*      */   private float hPosUsed;
/*      */   
/*  107 */   private IFloat xPosOffset = new IFloat(0.0F);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  112 */   private IFloat yPosOffset = new IFloat(0.0F);
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  117 */   private IFloat hPosOffset = new IFloat(0.0F);
/*      */   
/*      */   private final World worldused;
/*      */   
/*      */   private int layer;
/*      */   
/*  123 */   private float mouseSensitivity = 10.0F;
/*      */ 
/*      */   
/*  126 */   private float movementspeed = 0.0F;
/*      */ 
/*      */   
/*      */   private final PlayerMovementCheck movementChecker;
/*      */ 
/*      */   
/*      */   private float stamina;
/*      */ 
/*      */   
/*      */   private float damage;
/*      */   
/*      */   private float thirst;
/*      */   
/*      */   private float hunger;
/*      */   
/*      */   private float nutrition;
/*      */   
/*      */   private boolean usingCCFP = false;
/*      */   
/*      */   private float calories;
/*      */   
/*      */   private float carbs;
/*      */   
/*      */   private float fats;
/*      */   
/*      */   private float proteins;
/*      */   
/*      */   private float weight;
/*      */   
/*  155 */   private final SkillLogicSet skillSet = new SkillLogicSet();
/*      */ 
/*      */   
/*  158 */   private final SpellEffectSet spelleffectSet = new SpellEffectSet();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  166 */   private final MissionManager missions = new MissionManager();
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean shouldStart = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean forceNoMovement = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean started = false;
/*      */ 
/*      */   
/*      */   private boolean onStartTile = true;
/*      */ 
/*      */   
/*      */   private boolean climbing;
/*      */ 
/*      */   
/*      */   private boolean climbingChanged;
/*      */ 
/*      */   
/*      */   private boolean movementSpeedChanged;
/*      */ 
/*      */   
/*      */   private float movementSpeed;
/*      */ 
/*      */   
/*      */   private int groundOffset;
/*      */ 
/*      */   
/*      */   private boolean groundOffsetChanged = false;
/*      */ 
/*      */   
/*      */   private boolean setImmediateGroundOffset;
/*      */ 
/*      */   
/*      */   private double distanceMoved;
/*      */ 
/*      */   
/*      */   private boolean dead;
/*      */ 
/*      */   
/*  211 */   private float maxDepth = -2500.0F;
/*      */   
/*  213 */   private float maxHeight = 2500.0F;
/*      */   
/*  215 */   private float maxHeightDiff = 2000.0F;
/*      */   
/*  217 */   private float newWindRot = 0.0F;
/*      */   
/*  219 */   private float newWindPower = 0.0F;
/*      */   
/*      */   private boolean windChanged = false;
/*      */   
/*  223 */   private byte newWindimpact = 0;
/*      */   
/*      */   private boolean windImpactChanged = false;
/*      */   
/*  227 */   private short newMountSpeed = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean mountSpeedChanged = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean isUsingBinoculars = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final PlayerBodyRenderable playerBody;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  256 */   private byte movementFlags = 0;
/*      */   
/*  258 */   private int offsetMovementDatas = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  265 */   private int tickCount = 0;
/*      */   
/*      */   private CreatureCellRenderable carrierCreature;
/*      */   
/*      */   private float xOffset;
/*      */   
/*      */   private float yOffset;
/*      */   
/*      */   private float hOffset;
/*      */   
/*      */   private boolean isCarrierController;
/*      */   
/*      */   private boolean hasTarget = false;
/*      */   
/*      */   private boolean newBridgeId = false;
/*      */   
/*      */   private boolean useModMove = false;
/*      */ 
/*      */   
/*      */   private enum Religion
/*      */   {
/*  286 */     FO, LIBIA, MAGRANON, VYNORA, ATHEIST;
/*      */   }
/*      */   
/*      */   private enum ReligiousDedication
/*      */   {
/*  291 */     ATHEIST, FOLLOWER, PRIEST;
/*      */   }
/*      */   
/*      */   private enum Kingdom
/*      */   {
/*  296 */     MolRehan, JennKelon, HordeOfTheSummoned;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean awaitingTiles = true;
/*      */ 
/*      */ 
/*      */   
/*  305 */   private int teleportCounters = 0;
/*      */   
/*  307 */   private Religion playerReligion = Religion.ATHEIST;
/*      */   
/*  309 */   private ReligiousDedication playerDedication = ReligiousDedication.ATHEIST;
/*      */ 
/*      */   
/*  312 */   private Kingdom playerKingdom = Kingdom.JennKelon;
/*      */ 
/*      */ 
/*      */   
/*      */   private final boolean isChampion = false;
/*      */ 
/*      */ 
/*      */   
/*  320 */   private int currentFightStance = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  325 */   private List<PlayerTitleChangeListener> playerTitleListeners = new ArrayList<>();
/*      */   
/*  327 */   private String playerTitleNormal = "";
/*      */   
/*  329 */   private String playerTitleMeditation = "";
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean sleepBonusActive = false;
/*      */ 
/*      */   
/*  336 */   private int sleepBonusSecondsLeft = 0;
/*      */   
/*  338 */   private long sleepBonusLastUpdateTime = System.currentTimeMillis();
/*      */   
/*      */   private boolean isStrafing;
/*      */   
/*      */   private boolean isStrafingToRight;
/*      */   private float strafeRotating;
/*      */   private float target;
/*      */   private final float maxStrafeRotatingValue = 55.0F;
/*      */   private boolean lastMoveIsBack;
/*      */   private boolean lastMoveIsStrafeLeft;
/*      */   private boolean lastMoveIsStrafeRight;
/*      */   
/*      */   void clear() {
/*  351 */     this.skillSet.clear();
/*  352 */     this.spelleffectSet.clear();
/*  353 */     this.missions.clear();
/*      */     
/*  355 */     this.xPosUsed = 0.0F;
/*  356 */     this.yPosUsed = 0.0F;
/*  357 */     this.hPosUsed = 0.0F;
/*  358 */     this.pos.setX(this.xPosUsed);
/*  359 */     this.pos.setY(this.yPosUsed);
/*  360 */     this.pos.setH(this.hPosUsed);
/*  361 */     if (this.pos.move())
/*  362 */       this.worldused.signalTileChange(this.pos.getTileX(), this.pos.getTileY()); 
/*  363 */     if (this.pos.move()) {
/*  364 */       this.worldused.signalTileChange(this.pos.getTileX(), this.pos.getTileY());
/*      */     }
/*  366 */     this.climbing = false;
/*  367 */     this.climbingChanged = false;
/*  368 */     this.movementSpeed = 0.0F;
/*  369 */     this.movementSpeedChanged = false;
/*  370 */     this.windChanged = false;
/*  371 */     this.windImpactChanged = false;
/*  372 */     this.mountSpeedChanged = false;
/*  373 */     this.movementChecker.reset();
/*  374 */     this.maxDepth = -2500.0F;
/*  375 */     this.maxHeight = 2500.0F;
/*  376 */     this.groundOffsetChanged = false;
/*      */     
/*  378 */     this.setImmediateGroundOffset = false;
/*      */     
/*  380 */     this.carrierCreature = null;
/*  381 */     setIsCarrierController(false);
/*  382 */     this.maxHeightDiff = 2000.0F;
/*  383 */     setAwaitingAttachment(false);
/*  384 */     setAwaitingControllerCreature(false);
/*  385 */     this.xPosOffset.reallySetValue(0.0F);
/*  386 */     this.yPosOffset.reallySetValue(0.0F);
/*  387 */     this.hPosOffset.reallySetValue(0.0F);
/*      */     
/*  389 */     this.playerBody.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void setIsCarrierController(boolean controller) {
/*  395 */     this.isCarrierController = controller;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isCommandingBoat() {
/*  400 */     return this.movementChecker.commandingBoat;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAwaitingControllerCreature(boolean awaiting) {
/*  405 */     this.awaitingControllerCreature = awaiting;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAwaitingControllerCreature() {
/*  414 */     return this.awaitingControllerCreature;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAwaitingTeleport() {
/*  419 */     return this.awaitingTeleport;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAwaitingTeleport(boolean awaiting) {
/*  425 */     this.awaitingTeleport = awaiting;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAwaitingAttachment(boolean awaiting) {
/*  433 */     this.awaitingAttachment = awaiting;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAwaitingAttachment() {
/*  443 */     return this.awaitingAttachment;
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
/*      */   public void turn(int xd, int yd, boolean isFreeLookMode) {
/*  457 */     if (Options.inverseMouse.value()) {
/*  458 */       yd = -yd;
/*      */     }
/*  460 */     float sens = this.mouseSensitivity;
/*      */     
/*  462 */     if (isFreeLookMode)
/*      */     {
/*  464 */       sens = Options.freeLookModeSensitivity.value();
/*      */     }
/*      */     
/*  467 */     if (this.isUsingBinoculars) {
/*  468 */       sens = (float)(sens * 0.2D);
/*      */     }
/*  470 */     this.xRotUsed += xd / 2.0F * sens / 10.0F % 360.0F;
/*  471 */     if (this.xRotUsed < 0.0F) {
/*  472 */       this.xRotUsed += 360.0F;
/*      */     }
/*  474 */     this.yRotUsed += yd / 2.0F * sens / 10.0F;
/*  475 */     if (this.yRotUsed < -90.0F)
/*  476 */       this.yRotUsed = -90.0F; 
/*  477 */     if (this.yRotUsed > 90.0F) {
/*  478 */       this.yRotUsed = 90.0F;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNorthServerAvailable(boolean avail) {
/*  489 */     this.movementChecker.serverNorthAvailable = avail;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWestServerAvailable(boolean avail) {
/*  494 */     this.movementChecker.serverWestAvailable = avail;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSouthServerAvailable(boolean avail) {
/*  499 */     this.movementChecker.serverSouthAvailable = avail;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setEastServerAvailable(boolean avail) {
/*  504 */     this.movementChecker.serverEastAvailable = avail;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean mayMove() {
/*  509 */     return (!isAwaitingAttachment() && !isAwaitingControllerCreature() && !isAwaitingTiles() && 
/*  510 */       !isAwaitingTeleport() && !this.forceNoMovement); }
/*      */   private void applyStrafing() { if (getPlayerBody().getModelWrapper() != null) if (getPlayerBody().getModelWrapper().isCollada()) { if (this.isStrafing) { if (this.strafeRotating > this.target) { this.strafeRotating -= 10.0F; if (this.strafeRotating < this.target) this.strafeRotating = this.target;  } else if (this.strafeRotating < this.target) { this.strafeRotating += 10.0F; if (this.strafeRotating > this.target) this.strafeRotating = this.target;  }  } else { this.strafeRotating *= 0.8F; }  ColladaModelData modelData = (ColladaModelData)getPlayerBody().getModelWrapper().getModelData(); modelData.getModel().setLegRotation(-this.strafeRotating); }   }
/*      */   public boolean getIsStrafing() { return this.isStrafing; }
/*  513 */   public boolean getIsStrafingRight() { return this.isStrafingToRight; } PlayerObj(World _world) { this.isStrafing = false;
/*      */     
/*  515 */     this.isStrafingToRight = false;
/*      */     
/*  517 */     this.strafeRotating = 0.0F;
/*      */     
/*  519 */     this.target = 0.0F;
/*      */     
/*  521 */     this.maxStrafeRotatingValue = 55.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1162 */     this.lastMoveIsBack = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1184 */     this.lastMoveIsStrafeLeft = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1201 */     this.lastMoveIsStrafeRight = false; this.worldused = _world; this.movementChecker = new PlayerMovementCheck(_world); this.playerBody = new PlayerBodyRenderable(this); clear(); }
/*      */   private void calculateStrafeRotation(boolean isStrafingLeft, boolean isStrafingRight, boolean walkingForward, boolean walkingBackwards) { if (this.carrierCreature != null) { this.target = 0.0F; this.isStrafing = false; } else if (isStrafingLeft && isStrafingRight) { this.target = 0.0F; this.isStrafing = false; } else if (isStrafingLeft) { if (walkingBackwards) { this.target = 27.5F; } else if (walkingForward) { this.target = -27.5F; } else { this.target = -55.0F; }  this.isStrafing = true; this.isStrafingToRight = false; } else if (isStrafingRight) { if (walkingBackwards) { this.target = -27.5F; } else if (walkingForward) { this.target = 27.5F; } else { this.target = 55.0F; }  this.isStrafing = true; this.isStrafingToRight = true; } else { this.target = 0.0F; this.isStrafing = false; }  }
/*      */   public float gametick() { Vector3f newPlayerPosition = new Vector3f(); applyStrafing(); if (this.carrierCreature != null) { if (Options.mountRotation.value()) this.xRotUsed += this.xCarrierRotUsed - this.carrierCreature.getRot();  this.xCarrierRotUsed = this.carrierCreature.getRot(); }  if (mayMove()) { if (this.shouldStart) { this.started = true; setShouldStart(false); this.worldused.getCellRenderer().touchLimboCell(); }  if (this.keys.contains(ActionClass.MOVE_FORWARD) || this.keys.contains(ActionClass.MOVE_BACK)) this.autoRun = false;  boolean f = (this.keys.contains(ActionClass.MOVE_FORWARD) || this.autoRun); boolean b = this.keys.contains(ActionClass.MOVE_BACK); boolean l = (this.keys.contains(ActionClass.MOVE_LEFT) || (this.keys.contains(ActionClass.STRAFE) && this.keys.contains(ActionClass.TURN_LEFT))); boolean r = (this.keys.contains(ActionClass.MOVE_RIGHT) || (this.keys.contains(ActionClass.STRAFE) && this.keys.contains(ActionClass.TURN_RIGHT))); byte bitMask = MovementChecker.buildBitmap(f, b, l, r); calculateStrafeRotation(l, r, f, b); if (this.movementChecker.isOnFloor()) { this.movementFlags = (byte)(this.movementFlags | 0x1); this.useModMove = true; } else { this.movementFlags = (byte)(this.movementFlags & 0xFFFFFFFE); }  if (this.groundOffsetChanged) { this.movementFlags = (byte)(this.movementFlags | 0x8); if (!this.setImmediateGroundOffset) this.movementFlags = (byte)(this.movementFlags | 0x10);  this.offsetMovementDatas = this.groundOffset; this.useModMove = true; this.groundOffsetChanged = false; this.setImmediateGroundOffset = false; } else { this.movementFlags = (byte)(this.movementFlags & 0xFFFFFFF7); this.movementFlags = (byte)(this.movementFlags & 0xFFFFFFEF); }  if (this.windChanged) { this.movementChecker.diffWindX = WeatherConstants.getWindX(this.newWindRot, this.newWindPower); this.movementChecker.diffWindY = WeatherConstants.getWindY(this.newWindRot, this.newWindPower); this.movementChecker.setWindRotation(this.newWindRot); this.movementChecker.setWindStrength(this.newWindPower); }  if (this.windImpactChanged) if (this.newWindimpact != 0) { this.movementChecker.setWindImpact(this.newWindimpact / 200.0F); } else { this.movementChecker.setWindImpact(0.0F); }   if (this.movementSpeedChanged) this.movementChecker.setSpeedModifier(this.movementSpeed);  if (this.climbingChanged) this.movementChecker.setClimbing(this.climbing);  if (this.mountSpeedChanged) if (this.newMountSpeed != 0) { if (this.movementChecker.commandingBoat) { this.movementChecker.setMountSpeed(this.newMountSpeed / 1000.0F); } else { this.movementChecker.setMountSpeed(this.newMountSpeed / 200.0F); }  } else { this.movementChecker.setMountSpeed(0.0F); }   if (isFlying()) { int xTile = (int)(this.xPosUsed / 4.0F); int yTile = (int)(this.yPosUsed / 4.0F); byte tile = this.movementChecker.getTextureForTile(xTile, yTile, this.layer, -10L); if (tile == Tiles.Tile.TILE_CAVE_EXIT.id || tile == Tiles.Tile.TILE_HOLE.id) if (this.hPosUsed - this.movementChecker.getHeightForNode(xTile, yTile, 0) < 5.0F) toggleFlying();   }  boolean speedChange = (this.windChanged || this.windImpactChanged || this.movementSpeedChanged || this.climbingChanged || this.mountSpeedChanged); if (speedChange); if (isFlying()) { this.movementChecker.fly(this.xPosUsed, this.yPosUsed, this.hPosUsed, this.xRotUsed, this.yRotUsed, bitMask, this.layer); } else { this.movementChecker.movestep(this.maxHeightDiff, this.xPosUsed, this.hPosUsed, this.yPosUsed, this.maxDepth, this.maxHeight, this.xRotUsed, bitMask, this.layer); }  Vector3f newPosition = new Vector3f(this.movementChecker.getX(), this.movementChecker.getY(), this.movementChecker.getZ()); this.worldused.getCollisionManager().rigCollidables(this.xPosUsed, this.yPosUsed, getLayer(), this.onStartTile, isFlying(), this.groundOffset, newPosition); this.worldused.getCollisionManager().moveObject(-1L, newPosition); float terrainHeight = 0.0F; if (getLayer() < 0) { terrainHeight = this.worldused.getCaveBuffer().getInterpolatedFloor(this.xPosUsed, this.yPosUsed); } else { terrainHeight = this.worldused.getNearTerrainBuffer().getInterpolatedHeight(this.xPosUsed, this.yPosUsed); }  this.worldused.getCollisionManager().stepSimulation((this.movementChecker.isAdjustingGroundOffset() || isFlying()), terrainHeight); newPlayerPosition.set((Tuple3f)this.worldused.getCollisionManager().getObjectPosition(-1L)); if (this.newBridgeId && this.worldused.getServerConnection() != null) { this.worldused.getServerConnection().sendNewBridgeId(this.movementChecker.getBridgeId()); this.newBridgeId = false; }  this.movementChecker.started = true; if (this.useModMove) { this.worldused.getServerConnection().moveToMod(this.xPosUsed, this.yPosUsed, this.hPosUsed, this.xRotUsed, bitMask, this.movementFlags, this.layer, this.movementChecker.getBridgeId(), this.offsetMovementDatas, speedChange); } else { this.worldused.getServerConnection().moveTo(this.xPosUsed, this.yPosUsed, this.hPosUsed, this.xRotUsed, bitMask, this.layer, speedChange, this.movementChecker.getMoveMod(), this.movementChecker.getFallMod()); }  if (speedChange) { if (this.worldused.getServerConnection() != null) this.worldused.getServerConnection().sendMovechanges(this.mountSpeedChanged, this.newMountSpeed, this.windImpactChanged, this.newWindimpact, this.movementSpeedChanged, this.movementSpeed, this.windChanged, this.climbingChanged, this.climbing);  this.windChanged = false; this.windImpactChanged = false; this.movementSpeedChanged = false; this.climbingChanged = false; this.mountSpeedChanged = false; }  this.useModMove = false; this.offsetMovementDatas = -10; this.movementFlags = 0; }  if (!mayMove()) return 0.4F;  float lastX = this.xPosUsed; float lastY = this.yPosUsed; float lastH = this.hPosUsed; if ((this.carrierCreature == null || this.isCarrierController) && !isAwaitingAttachment()) { if (!isAwaitingControllerCreature()) { this.xPosUsed = newPlayerPosition.x; this.yPosUsed = newPlayerPosition.y; this.hPosUsed = newPlayerPosition.z; }  if (!handlePlayerbeingCarrierController()) this.hPosUsed = newPlayerPosition.z;  } else if (!isAwaitingAttachment()) { double _r = this.carrierCreature.getYawValue(1.0F) * Math.PI / 180.0D; float _s = (float)Math.sin(_r); float _c = (float)Math.cos(_r); float xo = _s * -this.xOffset - _c * -this.yOffset; float yo = _c * -this.xOffset + _s * -this.yOffset; this.xPosUsed = this.carrierCreature.getXPosValue(1.0F) + xo; this.yPosUsed = this.carrierCreature.getYPosValue(1.0F) + yo; this.hPosUsed = this.carrierCreature.getFinalHPos() + this.hOffset; RenderVector hitchOffset = new RenderVector(this.xOffset, this.yOffset, this.hOffset); hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.getRoll())); hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.getPitch())); hitchOffset.rotateZ(_r + 1.5707963705062866D); this.xPosOffset.setValue(hitchOffset.getX() - xo); this.yPosOffset.setValue(hitchOffset.getY() - yo); this.hPosOffset.setValue(hitchOffset.getZ() - this.hOffset); if (this.layer != this.carrierCreature.getLayer()) { this.layer = this.carrierCreature.getLayer(); this.movementChecker.changeLayer(this.carrierCreature.getLayer()); }  }  handlePlayerOnStartFlag(lastX, lastY, lastH); handlePotentialLayerSwitch(); setNewPlayerPosition(lastX, lastY, lastH); this.cameraHeightOffSet = 1.5F; return 0.4F; }
/*      */   boolean handlePlayerbeingCarrierController() { float hPosUsedLocal; if (!this.isCarrierController) return false;  if (this.carrierCreature == null) return false;  float phi = (float)Math.toRadians(this.carrierCreature.getYawValue(1.0F)); RenderVector hitchOffset = new RenderVector(this.xOffset, this.yOffset, this.hOffset); hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.getRoll())); hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.getPitch())); hitchOffset.rotateZ((phi + 1.5707964F)); this.hPosOffset.setValue(hitchOffset.getZ() - this.hOffset); if (this.movementChecker.commandingBoat) { float finalHPos = Math.max(0.0F, this.carrierCreature.getFinalHPos()); this.hPosUsed = finalHPos + this.hOffset; hPosUsedLocal = finalHPos + hitchOffset.getZ(); } else { this.hPosUsed = this.movementChecker.getZ(); hPosUsedLocal = this.hPosUsed; }  float diffX = this.xPosUsed - this.carrierCreature.getXPosValue(1.0F) - hitchOffset.getX(); float diffY = this.yPosUsed - this.carrierCreature.getYPosValue(1.0F) - hitchOffset.getY(); if (Math.abs(diffX) > 0.001F || Math.abs(diffY) > 0.001F) { this.carrierCreature.setPosImmediately(this.xPosUsed - hitchOffset.getX(), this.yPosUsed - hitchOffset.getY(), hPosUsedLocal - hitchOffset.getZ(), true, false); boolean setToSurface = false; if (this.carrierCreature.getLayer() >= 0) { this.carrierCreature.setOnGround(true); Tiles.Tile t = this.worldused.getNearTerrainBuffer().getTileType((int)this.xPosUsed / 4, (int)this.yPosUsed / 4); if (t == Tiles.Tile.TILE_HOLE || TerrainLod.hasMineDoor(t, (int)this.xPosUsed / 4, (int)this.yPosUsed / 4))
/* 1205 */           this.carrierCreature.setLayer(-1);  }  float f = Math.max(0.0F, this.carrierCreature.getFinalHPos()); }  return true; } private boolean isLastWalkStrafeRight() { if (this.keys.contains(ActionClass.MOVE_RIGHT)) {
/*      */       
/* 1207 */       this.lastMoveIsStrafeRight = true;
/*      */     }
/* 1209 */     else if (this.keys.contains(ActionClass.MOVE_FORWARD) || this.keys.contains(ActionClass.MOVE_BACK) || this.keys
/* 1210 */       .contains(ActionClass.MOVE_LEFT)) {
/*      */       
/* 1212 */       this.lastMoveIsStrafeRight = false;
/*      */     } 
/*      */     
/* 1215 */     return this.lastMoveIsStrafeRight; } void handlePlayerOnStartFlag(float lastX, float lastY, float lastH) { int escapePadding = 6; if (this.onStartTile) if (Math.floor((lastX / 4.0F + 6.0F)) != Math.floor((this.xPosUsed / 4.0F + 6.0F)) || Math.floor((lastY / 4.0F + 6.0F)) != Math.floor((this.yPosUsed / 4.0F + 6.0F))) this.onStartTile = false;   }
/*      */   void handlePotentialLayerSwitch() { this.layer = this.movementChecker.getLayer(); if (this.playerBody.getLayer() != this.layer) { this.playerBody.setLayer(this.layer); this.playerBody.layerChanged(); this.worldused.getSoundEngine().signalLayerChange(this.layer); }  }
/*      */   static float handleCameraInWater(float playerPositionH) { float minimumOffset = 0.15F - playerPositionH; return minimumOffset; }
/*      */   void setNewPlayerPosition(float lastX, float lastY, float lastH) { if (this.keys.contains(ActionClass.TURN_LEFT) && !this.keys.contains(ActionClass.STRAFE)) this.xRotUsed -= 5.0F;  if (this.keys.contains(ActionClass.TURN_RIGHT) && !this.keys.contains(ActionClass.STRAFE)) this.xRotUsed += 5.0F;  if (this.keys.contains(ActionClass.TURN_UP)) this.yRotUsed -= 5.0F;  if (this.keys.contains(ActionClass.TURN_DOWN)) this.yRotUsed += 5.0F;  if (this.keys.contains(ActionClass.CENTER_VIEW)) this.yRotUsed *= 0.4F;  float angleDifference = this.endGlanceRot - this.currentGlanceRot; float rotationNeeded = Math.abs(angleDifference); if (rotationNeeded < 5.0F) { this.currentGlanceRot = this.endGlanceRot; } else { rotationNeeded *= 0.2F; if (rotationNeeded < 5.0F) rotationNeeded = 5.0F;  this.currentGlanceRot += rotationNeeded * Math.signum(angleDifference); }  this.xRotUsed %= 360.0F; if (this.xRotUsed < 0.0F) this.xRotUsed += 360.0F;  if (this.yRotUsed < -90.0F)
/*      */       this.yRotUsed = -90.0F;  if (this.yRotUsed > 90.0F)
/*      */       this.yRotUsed = 90.0F;  this.pos.setX(this.xPosUsed); this.pos.setY(this.yPosUsed); if (this.hPosUsed <= -1.45F) { this.pos.setH(this.hPosUsed + this.movementChecker.getWaterLevel(this.xPosUsed, this.yPosUsed)); } else { this.pos.setH(this.hPosUsed); }  this.playerBody.setPos(this.xPosUsed, this.hPosUsed, this.yPosUsed); this.pos.xRot.setValue(this.xRotUsed + this.currentGlanceRot); this.pos.yRot.setValue(this.yRotUsed); if (this.pos.move())
/*      */       this.worldused.signalTileChange(this.pos.getTileX(), this.pos.getTileY());  this.pos.setLayer(this.layer); float xd = this.xPosUsed - lastX; float yd = this.yPosUsed - lastY; float hd = this.hPosUsed - lastH; this.movementspeed = (float)Math.sqrt((xd * xd + yd * yd)); boolean isWalkingBackwards = isLastWalkBack(); boolean isWalkingStrafeLeft = isLastWalkStrafeLeft(); boolean isWalkingStrafeRight = isLastWalkStrafeRight(); this.playerBody.setSpeed(this.movementspeed, isWalkingBackwards, isWalkingStrafeLeft, isWalkingStrafeRight); int meters_per_hour = (int)(this.movementspeed * 24.0F * 60.0F * 60.0F); Stats.speed.set(meters_per_hour); this.distanceMoved += this.movementspeed; if (this.distanceMoved > 0.0D) { int metersMoved = (int)Math.floor(this.distanceMoved); this.distanceMoved -= metersMoved; Stats.distanceMoved.add(metersMoved); }  }
/*      */   private boolean isLastWalkBack() { if (this.keys.contains(ActionClass.MOVE_BACK)) { this.lastMoveIsBack = true; } else if (this.keys.contains(ActionClass.MOVE_FORWARD) || this.keys.contains(ActionClass.MOVE_LEFT) || this.keys.contains(ActionClass.MOVE_RIGHT) || this.autoRun) { this.lastMoveIsBack = false; }  return this.lastMoveIsBack; }
/*      */   private boolean isLastWalkStrafeLeft() { if (this.keys.contains(ActionClass.MOVE_LEFT)) { this.lastMoveIsStrafeLeft = true; } else if (this.keys.contains(ActionClass.MOVE_FORWARD) || this.keys.contains(ActionClass.MOVE_BACK) || this.keys.contains(ActionClass.MOVE_RIGHT)) { this.lastMoveIsStrafeLeft = false; }  return this.lastMoveIsStrafeLeft; }
/* 1224 */   public float getSpeed() { return this.movementspeed; }
/*      */ 
/*      */   
/*      */   public void toggleKey(ActionClass key, boolean b) {
/*      */     boolean activeBackpack;
/*      */     boolean activeQuiver;
/* 1230 */     if (!b) {
/*      */       
/* 1232 */       switch (key) {
/*      */         
/*      */         case GLANCE_LEFT:
/* 1235 */           if (this.keys.contains(ActionClass.GLANCE_RIGHT)) {
/* 1236 */             this.endGlanceRot = 90.0F; break;
/*      */           } 
/* 1238 */           this.endGlanceRot = 0.0F;
/*      */           break;
/*      */         case GLANCE_RIGHT:
/* 1241 */           if (this.keys.contains(ActionClass.GLANCE_LEFT)) {
/* 1242 */             this.endGlanceRot = -90.0F; break;
/*      */           } 
/* 1244 */           this.endGlanceRot = 0.0F;
/*      */           break;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1250 */       this.keys.remove(key);
/* 1251 */       this.tempKeys.remove(key);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1256 */     switch (key) {
/*      */       
/*      */       case TOGGLE_CHAT:
/* 1259 */         this.worldused.getHud().startTyping();
/*      */         break;
/*      */       case NEXT_TAB:
/* 1262 */         this.worldused.getHud().nextTab();
/*      */         break;
/*      */       case PREVIOUS_TAB:
/* 1265 */         this.worldused.getHud().previousTab();
/*      */         break;
/*      */       case NEXT_WINDOW:
/* 1268 */         this.worldused.getHud().nextWindow();
/*      */         break;
/*      */       case PREVIOUS_WINDOW:
/* 1271 */         this.worldused.getHud().previousWindow();
/*      */         break;
/*      */       case AUTORUN:
/* 1274 */         this.autoRun = !this.autoRun;
/*      */         break;
/*      */       case TOGGLE_CLIMB:
/* 1277 */         this.worldused.getHud().toggleStateButton(0);
/*      */         break;
/*      */       case TOGGLE_FAITHFUL:
/* 1280 */         this.worldused.getHud().toggleStateButton(1);
/*      */         break;
/*      */       case TOGGLE_LAWFUL:
/* 1283 */         this.worldused.getHud().toggleStateButton(2);
/*      */         break;
/*      */       case TOGGLE_CHARACTER_WINDOW:
/* 1286 */         this.worldused.getHud().toggleCharacterWindowVisible();
/*      */         break;
/*      */       case TOGGLE_CHARACTER:
/* 1289 */         this.worldused.getHud().togglePaperdollInventoryVisible();
/*      */         break;
/*      */       case ADD_TO_CRAFTING_WINDOW:
/* 1292 */         this.worldused.getHud().AddToCraftingKeybind();
/*      */         break;
/*      */       case TOGGLE_MAP:
/* 1295 */         this.worldused.getHud().toggleWorldMapVisible();
/*      */         break;
/*      */       case TOGGLE_VALREI_MAP:
/* 1298 */         this.worldused.getHud().toggleValreiMapVisible();
/*      */         break;
/*      */       case TOGGLE_HUD_SETTINGS:
/* 1301 */         this.worldused.getHud().toggleHudSettings();
/*      */         break;
/*      */       case TOGGLE_BACKPACK:
/* 1304 */         activeBackpack = this.worldused.getHud().getPaperDollInventory().toggleContainer((byte)20);
/* 1305 */         this.worldused.getHud().getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.BACKPACK, activeBackpack);
/*      */         break;
/*      */       case TOGGLE_QUIVER:
/* 1308 */         activeQuiver = this.worldused.getHud().getPaperDollInventory().toggleContainer((byte)23);
/* 1309 */         this.worldused.getHud().getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.QUIVER, activeQuiver);
/*      */         break;
/*      */       case TOGGLE_CRAFTING:
/* 1312 */         this.worldused.getHud().toggleCreationWindowVisible();
/*      */         break;
/*      */       case TOGGLE_CRAFTING_RECIPES:
/* 1315 */         this.worldused.getHud().toggleCreationListWindowVisible();
/*      */         break;
/*      */       case TOGGLE_COOKBOOK:
/* 1318 */         this.worldused.getHud().toggleRecipeListWindowVisible();
/*      */         break;
/*      */       case GLANCE_LEFT:
/* 1321 */         if (this.endGlanceRot == 0.0F)
/* 1322 */           this.endGlanceRot = -90.0F; 
/* 1323 */         this.keys.add(key);
/*      */         break;
/*      */       case GLANCE_RIGHT:
/* 1326 */         if (this.endGlanceRot == 0.0F)
/* 1327 */           this.endGlanceRot = 90.0F; 
/* 1328 */         this.keys.add(key);
/*      */         break;
/*      */ 
/*      */       
/*      */       case ACTIVATE:
/* 1333 */         this.worldused.activateHoveredItem();
/*      */         break;
/*      */       case EXAMINE:
/* 1336 */         this.worldused.sendHoveredAction(PlayerAction.EXAMINE);
/*      */         break;
/*      */       case TRADE:
/* 1339 */         this.worldused.sendHoveredAction(PlayerAction.TRADE);
/*      */         break;
/*      */       
/*      */       case OPEN:
/* 1343 */         this.worldused.sendHoveredAction(PlayerAction.OPEN);
/*      */         break;
/*      */       
/*      */       case CLOSE:
/* 1347 */         this.worldused.sendHoveredAction(PlayerAction.CLOSE);
/*      */         break;
/*      */       case EQUIP:
/* 1350 */         this.worldused.sendHoveredAction(PlayerAction.EQUIP_ITEM);
/*      */         break;
/*      */       case EQUIP_LEFT:
/* 1353 */         this.worldused.sendHoveredAction(PlayerAction.EQUIP_ITEM_LEFT);
/*      */         break;
/*      */       case EQUIP_RIGHT:
/* 1356 */         this.worldused.sendHoveredAction(PlayerAction.EQUIP_ITEM_RIGHT);
/*      */         break;
/*      */       case UNEQUIP:
/* 1359 */         this.worldused.sendHoveredAction(PlayerAction.UNEQUIP_ITEM);
/*      */         break;
/*      */       case SELL:
/* 1362 */         this.worldused.sendHoveredAction(PlayerAction.SELL);
/*      */         break;
/*      */       case TAKE:
/* 1365 */         this.worldused.sendHoveredAction(PlayerAction.TAKE);
/*      */         break;
/*      */       case DROP:
/* 1368 */         this.worldused.sendHoveredAction(PlayerAction.DROP);
/*      */         break;
/*      */       case COMBINE:
/* 1371 */         this.worldused.sendHoveredAction(PlayerAction.COMBINE);
/*      */         break;
/*      */       case DROP_AS_PILE:
/* 1374 */         this.worldused.sendHoveredAction(PlayerAction.DROP_AS_PILE);
/*      */         break;
/*      */       case WINCH:
/* 1377 */         this.worldused.sendHoveredAction(PlayerAction.WINCH);
/*      */         break;
/*      */       case WINCH5:
/* 1380 */         this.worldused.sendHoveredAction(PlayerAction.WINCH5);
/*      */         break;
/*      */       case WINCH10:
/* 1383 */         this.worldused.sendHoveredAction(PlayerAction.WINCH10);
/*      */         break;
/*      */       case UNWIND:
/* 1386 */         this.worldused.sendHoveredAction(PlayerAction.UNWIND);
/*      */         break;
/*      */       case LOAD:
/* 1389 */         this.worldused.sendHoveredAction(PlayerAction.LOAD);
/*      */         break;
/*      */       case UNLOAD:
/* 1392 */         this.worldused.sendHoveredAction(PlayerAction.UNLOAD);
/*      */         break;
/*      */       case FIRE:
/* 1395 */         this.worldused.sendHoveredAction(PlayerAction.FIRE);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case DRAG:
/* 1408 */         this.worldused.sendHoveredAction(PlayerAction.DRAG);
/*      */         break;
/*      */       case STOP_DRAGGING:
/* 1411 */         this.worldused.sendHoveredAction(PlayerAction.STOP_DRAGGING);
/*      */         break;
/*      */       case PUSH:
/* 1414 */         this.worldused.sendHoveredAction(PlayerAction.PUSH);
/*      */         break;
/*      */       case PUSH_GENTLY:
/* 1417 */         this.worldused.sendHoveredAction(PlayerAction.PUSH_GENTLY);
/*      */         break;
/*      */       case MOVE_CENTER:
/* 1420 */         this.worldused.sendHoveredAction(PlayerAction.MOVE_CENTER);
/*      */         break;
/*      */       case SELECT_BUTTON_1:
/* 1423 */         this.worldused.getHud().getSelectBar().pressButton(0);
/*      */         break;
/*      */       case SELECT_BUTTON_2:
/* 1426 */         this.worldused.getHud().getSelectBar().pressButton(1);
/*      */         break;
/*      */       case SELECT_BUTTON_3:
/* 1429 */         this.worldused.getHud().getSelectBar().pressButton(2);
/*      */         break;
/*      */       case SELECT_BUTTON_4:
/* 1432 */         this.worldused.getHud().getSelectBar().pressButton(3);
/*      */         break;
/*      */       case SELECT_BUTTON_5:
/* 1435 */         this.worldused.getHud().getSelectBar().pressButton(4);
/*      */         break;
/*      */       case SELECT_BUTTON_6:
/* 1438 */         this.worldused.getHud().getSelectBar().pressButton(5);
/*      */         break;
/*      */       case SELECT_BUTTON_7:
/* 1441 */         this.worldused.getHud().getSelectBar().pressButton(6);
/*      */         break;
/*      */       case SELECT_BUTTON_8:
/* 1444 */         this.worldused.getHud().getSelectBar().pressButton(7);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case MAIN_MENU:
/* 1450 */         this.worldused.getHud().toggleMainMenu();
/*      */         break;
/*      */       case STOP_OR_MAIN_MENU:
/* 1453 */         if (!this.worldused.getHud().progressDone()) {
/*      */           
/* 1455 */           this.worldused.sendLocalAction(PlayerAction.STOP);
/*      */           
/*      */           break;
/*      */         } 
/* 1459 */         this.worldused.getHud().toggleMainMenu();
/*      */         break;
/*      */       
/*      */       case STOP:
/* 1463 */         this.worldused.sendLocalAction(PlayerAction.STOP);
/*      */         break;
/*      */       case FISH:
/* 1466 */         this.worldused.sendHoveredAction(PlayerAction.FISH);
/*      */         break;
/*      */       case REPAIR:
/* 1469 */         this.worldused.sendHoveredAction(PlayerAction.REPAIR);
/*      */         break;
/*      */       case CONTINUE:
/* 1472 */         this.worldused.sendHoveredAction(PlayerAction.CONTINUE);
/*      */         break;
/*      */       case TURN_CLOCKWISE:
/* 1475 */         this.worldused.sendHoveredAction(PlayerAction.TURN_CLOCKWISE);
/*      */         break;
/*      */       case TURN_COUNTERCLOCKWISE:
/* 1478 */         this.worldused.sendHoveredAction(PlayerAction.TURN_COUNTERCLOCKWISE);
/*      */         break;
/*      */       case PULL:
/* 1481 */         this.worldused.sendHoveredAction(PlayerAction.PULL);
/*      */         break;
/*      */       case PULL_GENTLY:
/* 1484 */         this.worldused.sendHoveredAction(PlayerAction.PULL_GENTLY);
/*      */         break;
/*      */       case TOGGLE_FIGHT_SPAM:
/* 1487 */         this.worldused.sendLocalAction(PlayerAction.SPAM_MODE);
/*      */         break;
/*      */       case IMPROVE:
/* 1490 */         this.worldused.sendHoveredAction(PlayerAction.IMPROVE);
/*      */         break;
/*      */       case FINISH:
/* 1493 */         this.worldused.sendHoveredAction(PlayerAction.FINISH);
/*      */         break;
/*      */       case ABSORB:
/* 1496 */         this.worldused.sendHoveredAction(PlayerAction.ABSORB);
/*      */         break;
/*      */       case NO_TARGET:
/* 1499 */         this.worldused.sendLocalAction(PlayerAction.NO_TARGET);
/*      */         break;
/*      */       case GROOM:
/* 1502 */         this.worldused.sendHoveredAction(PlayerAction.GROOM);
/*      */         break;
/*      */ 
/*      */       
/*      */       case DIG:
/* 1507 */         this.worldused.sendLocalAction(PlayerAction.DIG);
/*      */         break;
/*      */       case DIG_TO_PILE:
/* 1510 */         this.worldused.sendLocalAction(PlayerAction.DIG_TO_PILE);
/*      */         break;
/*      */       case FLATTEN:
/* 1513 */         this.worldused.sendHoveredAction(PlayerAction.FLATTEN);
/*      */         break;
/*      */       case PACK:
/* 1516 */         this.worldused.sendHoveredAction(PlayerAction.PACK);
/*      */         break;
/*      */       case PAVE:
/* 1519 */         this.worldused.sendHoveredAction(PlayerAction.PAVE);
/*      */         break;
/*      */       case PAVE_CORNER:
/* 1522 */         this.worldused.sendHoveredAction(PlayerAction.PAVE_CORNER);
/*      */         break;
/*      */       case DREDGE:
/* 1525 */         this.worldused.sendHoveredAction(PlayerAction.DREDGE);
/*      */         break;
/*      */       case LEVEL:
/* 1528 */         this.worldused.sendHoveredAction(PlayerAction.LEVEL);
/*      */         break;
/*      */       case FLATTEN_BORDER:
/* 1531 */         this.worldused.sendHoveredAction(PlayerAction.FLATTEN_BORDER);
/*      */         break;
/*      */       case ANALYSE:
/* 1534 */         this.worldused.sendHoveredAction(PlayerAction.ANALYSE);
/*      */         break;
/*      */       
/*      */       case HARVEST:
/* 1538 */         this.worldused.sendHoveredAction(PlayerAction.HARVEST);
/*      */         break;
/*      */       case FARM:
/* 1541 */         this.worldused.sendHoveredAction(PlayerAction.FARM);
/*      */         break;
/*      */       case SOW:
/* 1544 */         this.worldused.sendHoveredAction(PlayerAction.SOW);
/*      */         break;
/*      */       case CULTIVATE:
/* 1547 */         this.worldused.sendHoveredAction(PlayerAction.CULTIVATE);
/*      */         break;
/*      */       
/*      */       case MINE_FORWARD:
/*      */       case MINE_SURFACE:
/* 1552 */         this.worldused.sendHoveredAction(PlayerAction.MINE_FORWARD);
/*      */         break;
/*      */       case MINE_DOWN:
/* 1555 */         this.worldused.sendHoveredAction(PlayerAction.MINE_DOWN);
/*      */         break;
/*      */       case MINE_UP:
/* 1558 */         this.worldused.sendHoveredAction(PlayerAction.MINE_UP);
/*      */         break;
/*      */       case PROSPECT:
/* 1561 */         this.worldused.sendHoveredAction(PlayerAction.PROSPECT);
/*      */         break;
/*      */       case MINE_TUNNEL:
/* 1564 */         this.worldused.sendHoveredAction(PlayerAction.MINE_TUNNEL);
/*      */         break;
/*      */       
/*      */       case PICK_SPROUT:
/*      */       case PICK_FLOWERS:
/* 1569 */         this.worldused.sendHoveredAction(PlayerAction.PICK_SPROUT);
/*      */         break;
/*      */       case PRUNE:
/* 1572 */         this.worldused.sendHoveredAction(PlayerAction.PRUNE);
/*      */         break;
/*      */       case CUT_DOWN:
/* 1575 */         this.worldused.sendHoveredAction(PlayerAction.CUT_DOWN);
/*      */         break;
/*      */       case CHOP_UP:
/* 1578 */         this.worldused.sendHoveredAction(PlayerAction.CHOP_UP);
/*      */         break;
/*      */       
/*      */       case BOTANIZE:
/* 1582 */         this.worldused.sendHoveredAction(PlayerAction.BOTANIZE);
/*      */         break;
/*      */       case BOTANIZE_HERBS:
/* 1585 */         this.worldused.sendHoveredAction(PlayerAction.BOTANIZE_HERBS);
/*      */         break;
/*      */       case BOTANIZE_RESOURCE:
/* 1588 */         this.worldused.sendHoveredAction(PlayerAction.BOTANIZE_RESOURCE);
/*      */         break;
/*      */       case BOTANIZE_SEEDS:
/* 1591 */         this.worldused.sendHoveredAction(PlayerAction.BOTANIZE_SEEDS);
/*      */         break;
/*      */       case BOTANIZE_SPICES:
/* 1594 */         this.worldused.sendHoveredAction(PlayerAction.BOTANIZE_SPICES);
/*      */         break;
/*      */       case BREED:
/* 1597 */         this.worldused.sendHoveredAction(PlayerAction.BREED);
/*      */         break;
/*      */       case BUTCHER:
/* 1600 */         this.worldused.sendHoveredAction(PlayerAction.BUTCHER);
/*      */         break;
/*      */       case FILET:
/* 1603 */         this.worldused.sendHoveredAction(PlayerAction.FILET);
/*      */         break;
/*      */       case BURY:
/* 1606 */         this.worldused.sendHoveredAction(PlayerAction.BURY);
/*      */         break;
/*      */       case BURY_ALL:
/* 1609 */         this.worldused.sendHoveredAction(PlayerAction.BURY_ALL);
/*      */         break;
/*      */       case FEED:
/* 1612 */         this.worldused.sendHoveredAction(PlayerAction.FEED);
/*      */         break;
/*      */       case FORAGE:
/* 1615 */         this.worldused.sendHoveredAction(PlayerAction.FORAGE);
/*      */         break;
/*      */       case FORAGE_BERRIES:
/* 1618 */         this.worldused.sendHoveredAction(PlayerAction.FORAGE_BERRIES);
/*      */         break;
/*      */       case FORAGE_RESOURCE:
/* 1621 */         this.worldused.sendHoveredAction(PlayerAction.FORAGE_RESOURCE);
/*      */         break;
/*      */       case FORAGE_VEG:
/* 1624 */         this.worldused.sendHoveredAction(PlayerAction.FORAGE_VEG);
/*      */         break;
/*      */       case LEAD:
/* 1627 */         this.worldused.sendHoveredAction(PlayerAction.LEAD);
/*      */         break;
/*      */       case STOP_LEADING:
/* 1630 */         this.worldused.sendHoveredAction(PlayerAction.STOP_LEADING);
/*      */         break;
/*      */       case TAME:
/* 1633 */         this.worldused.sendHoveredAction(PlayerAction.TAME);
/*      */         break;
/*      */       case TARGET:
/* 1636 */         this.worldused.sendHoveredAction(PlayerAction.TARGET);
/*      */         break;
/*      */       case TARGET_HOSTILE:
/* 1639 */         this.worldused.sendHoveredAction(PlayerAction.TARGET_HOSTILE);
/*      */         break;
/*      */       case TRACK:
/* 1642 */         this.worldused.sendHoveredAction(PlayerAction.TRACK);
/*      */         break;
/*      */       case PRAY:
/* 1645 */         this.worldused.sendHoveredAction(PlayerAction.PRAY);
/*      */         break;
/*      */       case PREACH:
/* 1648 */         this.worldused.sendHoveredAction(PlayerAction.PREACH);
/*      */         break;
/*      */       case LISTEN:
/* 1651 */         this.worldused.sendHoveredAction(PlayerAction.LISTEN);
/*      */         break;
/*      */       case LINK:
/* 1654 */         this.worldused.sendHoveredAction(PlayerAction.LINK);
/*      */         break;
/*      */       case FIRSTAID:
/* 1657 */         this.worldused.sendHoveredAction(PlayerAction.FIRSTAID);
/*      */         break;
/*      */       case TREAT:
/* 1660 */         this.worldused.sendHoveredAction(PlayerAction.TREAT);
/*      */         break;
/*      */       case SACRIFICE:
/* 1663 */         this.worldused.sendHoveredAction(PlayerAction.SACRIFICE);
/*      */         break;
/*      */       case MEDITATE:
/* 1666 */         this.worldused.sendHoveredAction(PlayerAction.MEDITATE);
/*      */         break;
/*      */       case LOAD_CARGO:
/* 1669 */         this.worldused.sendHoveredAction(PlayerAction.LOAD_CARGO);
/*      */         break;
/*      */       case UNLOAD_CARGO:
/* 1672 */         this.worldused.sendHoveredAction(PlayerAction.UNLOAD_CARGO);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case DESTROY_WALL:
/* 1702 */         if (WurmMain.USES_TEST_SERVER)
/* 1703 */           this.worldused.sendHoveredAction(PlayerAction.DESTROY_WALL); 
/*      */         break;
/*      */       case DESTROY_ITEM:
/* 1706 */         if (WurmMain.USES_TEST_SERVER)
/* 1707 */           this.worldused.sendHoveredAction(PlayerAction.DESTROY_ITEM); 
/*      */         break;
/*      */       case DESTROY_PAVEMENT:
/* 1710 */         if (WurmMain.USES_TEST_SERVER)
/* 1711 */           this.worldused.sendHoveredAction(PlayerAction.DESTROY_PAVEMENT); 
/*      */         break;
/*      */       case EMBARK_DRIVER:
/* 1714 */         if (WurmMain.USES_TEST_SERVER)
/* 1715 */           this.worldused.sendHoveredAction(PlayerAction.EMBARK_DRIVER); 
/*      */         break;
/*      */       case EMBARK_PASSENGER:
/* 1718 */         if (WurmMain.USES_TEST_SERVER)
/* 1719 */           this.worldused.sendHoveredAction(PlayerAction.EMBARK_PASSENGER); 
/*      */         break;
/*      */       case DISEMBARK:
/* 1722 */         if (WurmMain.USES_TEST_SERVER) {
/* 1723 */           this.worldused.sendHoveredAction(PlayerAction.DISEMBARK);
/*      */         }
/*      */         break;
/*      */       case CLIMB_UP:
/* 1727 */         this.worldused.sendHoveredAction(PlayerAction.CLIMB_UP);
/*      */         break;
/*      */       case CLIMB_DOWN:
/* 1730 */         this.worldused.sendHoveredAction(PlayerAction.CLIMB_DOWN);
/*      */         break;
/*      */       
/*      */       case TRIM:
/* 1734 */         this.worldused.sendHoveredAction(PlayerAction.TRIM);
/*      */         break;
/*      */       case GATHER:
/* 1737 */         this.worldused.sendHoveredAction(PlayerAction.GATHER);
/*      */         break;
/*      */       case SIT:
/* 1740 */         this.worldused.sendHoveredAction(PlayerAction.SIT_ANY);
/*      */         break;
/*      */       case STAND_UP:
/* 1743 */         this.worldused.sendHoveredAction(PlayerAction.STAND_UP);
/*      */         break;
/*      */       case SHEAR:
/* 1746 */         this.worldused.sendHoveredAction(PlayerAction.SHEAR);
/*      */         break;
/*      */       case MILK:
/* 1749 */         this.worldused.sendHoveredAction(PlayerAction.MILK);
/*      */         break;
/*      */       case PLANT:
/* 1752 */         this.worldused.sendHoveredAction(PlayerAction.PLANT);
/*      */         break;
/*      */       case PLANT_CENTER:
/* 1755 */         this.worldused.sendHoveredAction(PlayerAction.PLANT_CENTER);
/*      */         break;
/*      */       case PICK:
/* 1758 */         this.worldused.sendHoveredAction(PlayerAction.PICK);
/*      */         break;
/*      */       case COLLECT:
/* 1761 */         this.worldused.sendHoveredAction(PlayerAction.COLLECT);
/*      */         break;
/*      */       case SECURE:
/* 1764 */         this.worldused.sendHoveredAction(PlayerAction.PLANT_SIGN);
/*      */         break;
/*      */       case PLANT_LEFT:
/* 1767 */         this.worldused.sendHoveredAction(PlayerAction.PLANT_LEFT);
/*      */         break;
/*      */       case PLANT_RIGHT:
/* 1770 */         this.worldused.sendHoveredAction(PlayerAction.PLANT_RIGHT);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case INVESTIGATE:
/* 1784 */         this.worldused.sendHoveredAction(PlayerAction.INVESTIGATE);
/*      */         break;
/*      */       case IDENTIFY:
/* 1787 */         this.worldused.sendHoveredAction(PlayerAction.IDENTIFY);
/*      */         break;
/*      */       case COMBINE_FRAGMENT:
/* 1790 */         this.worldused.sendHoveredAction(PlayerAction.COMBINE_FRAGMENT);
/*      */         break;
/*      */ 
/*      */       
/*      */       case PROTECT:
/* 1795 */         if (this.worldused.getServerConnection().isDev())
/*      */         {
/* 1797 */           this.worldused.sendHoveredAction(PlayerAction.PROTECT);
/*      */         }
/*      */         break;
/*      */       
/*      */       case MUTETOOL:
/* 1802 */         this.worldused.getHud().sendAction(PlayerAction.MUTETOOL, -1L);
/*      */         break;
/*      */       case GMTOOL:
/* 1805 */         if (this.worldused.getServerConnection().isDev())
/* 1806 */           this.worldused.sendHoveredAction(PlayerAction.GMTOOL); 
/*      */         break;
/*      */       case PAINT_TERRAIN:
/* 1809 */         if (this.worldused.getServerConnection().isDev()) {
/* 1810 */           this.worldused.sendHoveredAction(PlayerAction.PAINT_TERRAIN);
/*      */         }
/*      */         break;
/*      */       
/*      */       case ACTIVATE_TOOL1:
/* 1815 */         this.worldused.getHud().setActiveTool(0);
/*      */         break;
/*      */       case ACTIVATE_TOOL2:
/* 1818 */         this.worldused.getHud().setActiveTool(1);
/*      */         break;
/*      */       case ACTIVATE_TOOL3:
/* 1821 */         this.worldused.getHud().setActiveTool(2);
/*      */         break;
/*      */       case ACTIVATE_TOOL4:
/* 1824 */         this.worldused.getHud().setActiveTool(3);
/*      */         break;
/*      */       case ACTIVATE_TOOL5:
/* 1827 */         this.worldused.getHud().setActiveTool(4);
/*      */         break;
/*      */       case ACTIVATE_TOOL6:
/* 1830 */         this.worldused.getHud().setActiveTool(5);
/*      */         break;
/*      */       case ACTIVATE_TOOL7:
/* 1833 */         this.worldused.getHud().setActiveTool(6);
/*      */         break;
/*      */       case ACTIVATE_TOOL8:
/* 1836 */         this.worldused.getHud().setActiveTool(7);
/*      */         break;
/*      */       case ACTIVATE_TOOL9:
/* 1839 */         this.worldused.getHud().setActiveTool(8);
/*      */         break;
/*      */       case ACTIVATE_TOOL10:
/* 1842 */         this.worldused.getHud().setActiveTool(9);
/*      */         break;
/*      */       case LOAD_TOOLBELT1:
/* 1845 */         this.worldused.getHud().getToolBelt().loadArrangement(1);
/*      */         break;
/*      */       case LOAD_TOOLBELT2:
/* 1848 */         this.worldused.getHud().getToolBelt().loadArrangement(2);
/*      */         break;
/*      */       case LOAD_TOOLBELT3:
/* 1851 */         this.worldused.getHud().getToolBelt().loadArrangement(3);
/*      */         break;
/*      */       case LOAD_TOOLBELT4:
/* 1854 */         this.worldused.getHud().getToolBelt().loadArrangement(4);
/*      */         break;
/*      */       case LOAD_TOOLBELT5:
/* 1857 */         this.worldused.getHud().getToolBelt().loadArrangement(5);
/*      */         break;
/*      */       case LOAD_TOOLBELT6:
/* 1860 */         this.worldused.getHud().getToolBelt().loadArrangement(6);
/*      */         break;
/*      */       case LOAD_TOOLBELT7:
/* 1863 */         this.worldused.getHud().getToolBelt().loadArrangement(7);
/*      */         break;
/*      */       case LOAD_TOOLBELT8:
/* 1866 */         this.worldused.getHud().getToolBelt().loadArrangement(8);
/*      */         break;
/*      */       case LOAD_TOOLBELT9:
/* 1869 */         this.worldused.getHud().getToolBelt().loadArrangement(9);
/*      */         break;
/*      */       case LOAD_TOOLBELT0:
/* 1872 */         this.worldused.getHud().getToolBelt().loadArrangement(0);
/*      */         break;
/*      */       case SAVE_TOOLBELT:
/* 1875 */         this.worldused.getHud().getToolBelt().saveArrangement();
/*      */         break;
/*      */       case SAVE_TOOLBELT1:
/* 1878 */         this.worldused.getHud().getToolBelt().saveArrangement(1);
/*      */         break;
/*      */       case SAVE_TOOLBELT2:
/* 1881 */         this.worldused.getHud().getToolBelt().saveArrangement(2);
/*      */         break;
/*      */       case SAVE_TOOLBELT3:
/* 1884 */         this.worldused.getHud().getToolBelt().saveArrangement(3);
/*      */         break;
/*      */       case SAVE_TOOLBELT4:
/* 1887 */         this.worldused.getHud().getToolBelt().saveArrangement(4);
/*      */         break;
/*      */       case SAVE_TOOLBELT5:
/* 1890 */         this.worldused.getHud().getToolBelt().saveArrangement(5);
/*      */         break;
/*      */       case SAVE_TOOLBELT6:
/* 1893 */         this.worldused.getHud().getToolBelt().saveArrangement(6);
/*      */         break;
/*      */       case SAVE_TOOLBELT7:
/* 1896 */         this.worldused.getHud().getToolBelt().saveArrangement(7);
/*      */         break;
/*      */       case SAVE_TOOLBELT8:
/* 1899 */         this.worldused.getHud().getToolBelt().saveArrangement(8);
/*      */         break;
/*      */       case SAVE_TOOLBELT9:
/* 1902 */         this.worldused.getHud().getToolBelt().saveArrangement(9);
/*      */         break;
/*      */       case SAVE_TOOLBELT0:
/* 1905 */         this.worldused.getHud().getToolBelt().saveArrangement(0);
/*      */         break;
/*      */       case NEXT_TOOLBELT:
/* 1908 */         this.worldused.getHud().getToolBelt().nextArrangement();
/*      */         break;
/*      */       case PREV_TOOLBELT:
/* 1911 */         this.worldused.getHud().getToolBelt().prevArrangement();
/*      */         break;
/*      */ 
/*      */       
/*      */       case SAVE_SKILL_TRACKER:
/* 1916 */         this.worldused.getHud().getSkillTracker().saveArrangement();
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER0:
/* 1919 */         this.worldused.getHud().getSkillTracker().saveArrangement(0);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER1:
/* 1922 */         this.worldused.getHud().getSkillTracker().saveArrangement(1);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER2:
/* 1925 */         this.worldused.getHud().getSkillTracker().saveArrangement(2);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER3:
/* 1928 */         this.worldused.getHud().getSkillTracker().saveArrangement(3);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER4:
/* 1931 */         this.worldused.getHud().getSkillTracker().saveArrangement(4);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER5:
/* 1934 */         this.worldused.getHud().getSkillTracker().saveArrangement(5);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER6:
/* 1937 */         this.worldused.getHud().getSkillTracker().saveArrangement(6);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER7:
/* 1940 */         this.worldused.getHud().getSkillTracker().saveArrangement(7);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER8:
/* 1943 */         this.worldused.getHud().getSkillTracker().saveArrangement(8);
/*      */         break;
/*      */       case SAVE_SKILL_TRACKER9:
/* 1946 */         this.worldused.getHud().getSkillTracker().saveArrangement(9);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER0:
/* 1949 */         this.worldused.getHud().getSkillTracker().loadArrangement(0);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER1:
/* 1952 */         this.worldused.getHud().getSkillTracker().loadArrangement(1);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER2:
/* 1955 */         this.worldused.getHud().getSkillTracker().loadArrangement(2);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER3:
/* 1958 */         this.worldused.getHud().getSkillTracker().loadArrangement(3);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER4:
/* 1961 */         this.worldused.getHud().getSkillTracker().loadArrangement(4);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER5:
/* 1964 */         this.worldused.getHud().getSkillTracker().loadArrangement(5);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER6:
/* 1967 */         this.worldused.getHud().getSkillTracker().loadArrangement(6);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER7:
/* 1970 */         this.worldused.getHud().getSkillTracker().loadArrangement(7);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER8:
/* 1973 */         this.worldused.getHud().getSkillTracker().loadArrangement(8);
/*      */         break;
/*      */       case LOAD_SKILL_TRACKER9:
/* 1976 */         this.worldused.getHud().getSkillTracker().loadArrangement(9);
/*      */         break;
/*      */       case NEXT_SKILL_TRACKER:
/* 1979 */         this.worldused.getHud().getSkillTracker().nextArrangement();
/*      */         break;
/*      */       case PREV_SKILL_TRACKER:
/* 1982 */         this.worldused.getHud().getSkillTracker().prevArrangement();
/*      */         break;
/*      */ 
/*      */       
/*      */       case FIGHT_DEFENSIVE:
/* 1987 */         this.worldused.getHud().sendCombatAction((short)159);
/*      */         break;
/*      */       case FIGHT_NORMAL:
/* 1990 */         this.worldused.getHud().sendCombatAction((short)158);
/*      */         break;
/*      */       case FIGHT_AGGRESSIVELY:
/* 1993 */         this.worldused.getHud().sendCombatAction((short)157);
/*      */         break;
/*      */       case AIM_LEFT:
/* 1996 */         this.worldused.getHud().sendCombatAction((short)291);
/*      */         break;
/*      */       case AIM_LOWER_LEFT:
/* 1999 */         this.worldused.getHud().sendCombatAction((short)294);
/*      */         break;
/*      */       case AIM_LOWER_MIDDLE:
/* 2002 */         this.worldused.getHud().sendCombatAction((short)297);
/*      */         break;
/*      */       case AIM_LOWER_RIGHT:
/* 2005 */         this.worldused.getHud().sendCombatAction((short)312);
/*      */         break;
/*      */       case AIM_MIDDLE:
/* 2008 */         this.worldused.getHud().sendCombatAction((short)303);
/*      */         break;
/*      */       case AIM_RIGHT:
/* 2011 */         this.worldused.getHud().sendCombatAction((short)309);
/*      */         break;
/*      */       case AIM_UPPER_LEFT:
/* 2014 */         this.worldused.getHud().sendCombatAction((short)288);
/*      */         break;
/*      */       case AIM_UPPER_MIDDLE:
/* 2017 */         this.worldused.getHud().sendCombatAction((short)300);
/*      */         break;
/*      */       case AIM_UPPER_RIGHT:
/* 2020 */         this.worldused.getHud().sendCombatAction((short)306);
/*      */         break;
/*      */       case SHOOT:
/* 2023 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT);
/*      */         break;
/*      */       case QUICK_SHOT:
/* 2026 */         this.worldused.sendHoveredAction(PlayerAction.QUICK_SHOT);
/*      */         break;
/*      */       case SHOOT_FACE:
/* 2029 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_FACE);
/*      */         break;
/*      */       case SHOOT_TORSO:
/* 2032 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_TORSO);
/*      */         break;
/*      */       case SHOOT_LEFTARM:
/* 2035 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_LEFTARM);
/*      */         break;
/*      */       case SHOOT_RIGHTARM:
/* 2038 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_RIGHTARM);
/*      */         break;
/*      */       case SHOOT_LEGS:
/* 2041 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_LEGS);
/*      */         break;
/*      */       case SHOOT_HEAD:
/* 2044 */         this.worldused.sendHoveredAction(PlayerAction.SHOOT_HEAD);
/*      */         break;
/*      */       case DEFEND_LEFT:
/* 2047 */         this.worldused.getHud().sendCombatAction((short)315);
/*      */         break;
/*      */       case DEFEND_LOWER:
/* 2050 */         this.worldused.getHud().sendCombatAction((short)316);
/*      */         break;
/*      */       case DEFEND_RIGHT:
/* 2053 */         this.worldused.getHud().sendCombatAction((short)317);
/*      */         break;
/*      */       case DEFEND_UPPER:
/* 2056 */         this.worldused.getHud().sendCombatAction((short)314);
/*      */         break;
/*      */       case FOCUS:
/* 2059 */         this.worldused.getHud().sendCombatAction((short)340);
/*      */         break;
/*      */       case SHIELD_BASH:
/* 2062 */         this.worldused.getHud().sendCombatAction((short)105);
/*      */         break;
/*      */       case SPECIAL_MOVE1:
/* 2065 */         (this.worldused.getHud()).fightWindow.triggerMove(1);
/*      */         break;
/*      */       case SPECIAL_MOVE2:
/* 2068 */         (this.worldused.getHud()).fightWindow.triggerMove(2);
/*      */         break;
/*      */       case SPECIAL_MOVE3:
/* 2071 */         (this.worldused.getHud()).fightWindow.triggerMove(3);
/*      */         break;
/*      */       case SPECIAL_MOVE4:
/* 2074 */         (this.worldused.getHud()).fightWindow.triggerMove(4);
/*      */         break;
/*      */       case SPECIAL_MOVE5:
/* 2077 */         (this.worldused.getHud()).fightWindow.triggerMove(5);
/*      */         break;
/*      */ 
/*      */       
/*      */       case BLESS:
/* 2082 */         this.worldused.sendHoveredAction(PlayerAction.BLESS);
/*      */         break;
/*      */       case HUMID_DRIZZLE:
/* 2085 */         this.worldused.sendHoveredAction(PlayerAction.HUMID_DRIZZLE);
/*      */         break;
/*      */       case DISPEL:
/* 2088 */         this.worldused.sendHoveredAction(PlayerAction.DISPEL);
/*      */         break;
/*      */       case WARD:
/* 2091 */         this.worldused.sendHoveredAction(PlayerAction.WARD);
/*      */         break;
/*      */       case WILD_GROWTH:
/* 2094 */         this.worldused.sendHoveredAction(PlayerAction.WILD_GROWTH);
/*      */         break;
/*      */       case LIGHT_OF_FO:
/* 2097 */         this.worldused.sendHoveredAction(PlayerAction.LIGHT_OF_FO);
/*      */         break;
/*      */       case DIRT_SPELL:
/* 2100 */         this.worldused.sendHoveredAction(PlayerAction.DIRT_SPELL);
/*      */         break;
/*      */       case LOCATE_SOUL:
/* 2103 */         this.worldused.sendHoveredAction(PlayerAction.LOCATE_SOUL);
/*      */         break;
/*      */       case WRATH_OF_MAGRANON:
/* 2106 */         this.worldused.sendHoveredAction(PlayerAction.WRATH_OF_MAGRANON);
/*      */         break;
/*      */       case DISINTEGRATE:
/* 2109 */         this.worldused.sendHoveredAction(PlayerAction.DISINTEGRATE);
/*      */         break;
/*      */       case MASS_STAMINA:
/* 2112 */         this.worldused.sendHoveredAction(PlayerAction.MASS_STAMINA);
/*      */         break;
/*      */       case FIRE_PILLAR:
/* 2115 */         this.worldused.sendHoveredAction(PlayerAction.FIRE_PILLAR);
/*      */         break;
/*      */       case MOLE_SENSES:
/* 2118 */         this.worldused.sendHoveredAction(PlayerAction.MOLE_SENSES);
/*      */         break;
/*      */       case STRONGWALL:
/* 2121 */         this.worldused.sendHoveredAction(PlayerAction.STRONGWALL);
/*      */         break;
/*      */       case LIGHT_TOKEN:
/* 2124 */         this.worldused.sendHoveredAction(PlayerAction.LIGHT_TOKEN);
/*      */         break;
/*      */       case LOCATE_ARTIFACT:
/* 2127 */         this.worldused.sendHoveredAction(PlayerAction.LOCATE_ARTIFACT);
/*      */         break;
/*      */       case TORNADO:
/* 2130 */         this.worldused.sendHoveredAction(PlayerAction.TORNADO);
/*      */         break;
/*      */       case TENTACLES:
/* 2133 */         this.worldused.sendHoveredAction(PlayerAction.TENTACLES);
/*      */         break;
/*      */       case REVEAL_CREATURES:
/* 2136 */         this.worldused.sendHoveredAction(PlayerAction.REVEAL_CREATURES);
/*      */         break;
/*      */       case ICE_PILLAR:
/* 2139 */         this.worldused.sendHoveredAction(PlayerAction.ICE_PILLAR);
/*      */         break;
/*      */       case REVEAL_SETTLEMENTS:
/* 2142 */         this.worldused.sendHoveredAction(PlayerAction.REVEAL_SETTLEMENTS);
/*      */         break;
/*      */       case NOLOCATE:
/* 2145 */         this.worldused.sendHoveredAction(PlayerAction.NOLOCATE);
/*      */         break;
/*      */       case BEARPAWS:
/* 2148 */         this.worldused.sendHoveredAction(PlayerAction.BEARPAWS);
/*      */         break;
/*      */       case WILLOWSPINE:
/* 2151 */         this.worldused.sendHoveredAction(PlayerAction.WILLOWSPINE);
/*      */         break;
/*      */       case SIXTH_SENSE:
/* 2154 */         this.worldused.sendHoveredAction(PlayerAction.SIXTH_SENSE);
/*      */         break;
/*      */       case MORNING_FOG:
/* 2157 */         this.worldused.sendHoveredAction(PlayerAction.MORNING_FOG);
/*      */         break;
/*      */       case CHARM:
/* 2160 */         this.worldused.sendHoveredAction(PlayerAction.CHARM);
/*      */         break;
/*      */       case REFRESH_SPELL:
/* 2163 */         this.worldused.sendHoveredAction(PlayerAction.REFRESH_SPELL);
/*      */         break;
/*      */       case OAKSHELL:
/* 2166 */         this.worldused.sendHoveredAction(PlayerAction.OAKSHELL);
/*      */         break;
/*      */       case FOREST_GIANT_STRENGTH:
/* 2169 */         this.worldused.sendHoveredAction(PlayerAction.FOREST_GIANT_STRENGTH);
/*      */         break;
/*      */       case TANGLEWEAVE:
/* 2172 */         this.worldused.sendHoveredAction(PlayerAction.TANGLEWEAVE);
/*      */         break;
/*      */       case GENESIS:
/* 2175 */         this.worldused.sendHoveredAction(PlayerAction.GENESIS);
/*      */         break;
/*      */       case HEAL_SPELL:
/* 2178 */         this.worldused.sendHoveredAction(PlayerAction.HEAL_SPELL);
/*      */         break;
/*      */       case FRANTIC_CHARGE:
/* 2181 */         this.worldused.sendHoveredAction(PlayerAction.FRANTIC_CHARGE);
/*      */         break;
/*      */       case FIRE_HEART:
/* 2184 */         this.worldused.sendHoveredAction(PlayerAction.FIRE_HEART);
/*      */         break;
/*      */       case DOMINATE:
/* 2187 */         this.worldused.sendHoveredAction(PlayerAction.DOMINATE);
/*      */         break;
/*      */       case SMITE:
/* 2190 */         this.worldused.sendHoveredAction(PlayerAction.SMITE);
/*      */         break;
/*      */       case GOAT_SHAPE:
/* 2193 */         this.worldused.sendHoveredAction(PlayerAction.GOAT_SHAPE);
/*      */         break;
/*      */       case SHARD_OF_ICE:
/* 2196 */         this.worldused.sendHoveredAction(PlayerAction.SHARD_OF_ICE);
/*      */         break;
/*      */       case EXCEL:
/* 2199 */         this.worldused.sendHoveredAction(PlayerAction.EXCEL);
/*      */         break;
/*      */       case WISDOM_OF_VYNORA:
/* 2202 */         this.worldused.sendHoveredAction(PlayerAction.WISDOM_OF_VYNORA);
/*      */         break;
/*      */       case DRAIN_HEALTH:
/* 2205 */         this.worldused.sendHoveredAction(PlayerAction.DRAIN_HEALTH);
/*      */         break;
/*      */       case PHANTASMS:
/* 2208 */         this.worldused.sendHoveredAction(PlayerAction.PHANTASMS);
/*      */         break;
/*      */       case ROTTING_GUT:
/* 2211 */         this.worldused.sendHoveredAction(PlayerAction.ROTTING_GUT);
/*      */         break;
/*      */       case WEAKNESS:
/* 2214 */         this.worldused.sendHoveredAction(PlayerAction.WEAKNESS);
/*      */         break;
/*      */       case TRUEHIT:
/* 2217 */         this.worldused.sendHoveredAction(PlayerAction.TRUEHIT);
/*      */         break;
/*      */       case HELL_STRENGTH:
/* 2220 */         this.worldused.sendHoveredAction(PlayerAction.HELL_STRENGTH);
/*      */         break;
/*      */       case DRAIN_STAMINA:
/* 2223 */         this.worldused.sendHoveredAction(PlayerAction.DRAIN_STAMINA);
/*      */         break;
/*      */       case WORM_BRAINS:
/* 2226 */         this.worldused.sendHoveredAction(PlayerAction.WORM_BRAINS);
/*      */         break;
/*      */       case LIBILAS_DEMISE:
/* 2229 */         this.worldused.sendHoveredAction(PlayerAction.LIBILAS_DEMISE);
/*      */         break;
/*      */       case LURKER_IN_THE_WOODS:
/* 2232 */         this.worldused.sendHoveredAction(PlayerAction.LURKER_IN_THE_WOODS);
/*      */         break;
/*      */       case LIFETRANSFER:
/* 2235 */         this.worldused.sendHoveredAction(PlayerAction.LIFETRANSFER);
/*      */         break;
/*      */       case VESSEL:
/* 2238 */         this.worldused.sendHoveredAction(PlayerAction.VESSEL);
/*      */         break;
/*      */       case COURIER:
/* 2241 */         this.worldused.sendHoveredAction(PlayerAction.COURIER);
/*      */         break;
/*      */       case VENOM:
/* 2244 */         this.worldused.sendHoveredAction(PlayerAction.VENOM);
/*      */         break;
/*      */       case BREAK_ALTAR:
/* 2247 */         this.worldused.sendHoveredAction(PlayerAction.BREAK_ALTAR);
/*      */         break;
/*      */       case FOS_TOUCH:
/* 2250 */         this.worldused.sendHoveredAction(PlayerAction.FOS_TOUCH);
/*      */         break;
/*      */       case FOS_DEMISE:
/* 2253 */         this.worldused.sendHoveredAction(PlayerAction.FOS_DEMISE);
/*      */         break;
/*      */       case DRAGONS_DEMISE:
/* 2256 */         this.worldused.sendHoveredAction(PlayerAction.DRAGONS_DEMISE);
/*      */         break;
/*      */       case VYNORAS_DEMISE:
/* 2259 */         this.worldused.sendHoveredAction(PlayerAction.VYNORAS_DEMISE);
/*      */         break;
/*      */       case MAGRANONS_SHIELD:
/* 2262 */         this.worldused.sendHoveredAction(PlayerAction.MAGRANONS_SHIELD);
/*      */         break;
/*      */       case FLAMING_AURA:
/* 2265 */         this.worldused.sendHoveredAction(PlayerAction.FLAMING_AURA);
/*      */         break;
/*      */       case LURKER_IN_THE_DARK:
/* 2268 */         this.worldused.sendHoveredAction(PlayerAction.LURKER_IN_THE_DARK);
/*      */         break;
/*      */       case SELFHEALERS_DEMISE:
/* 2271 */         this.worldused.sendHoveredAction(PlayerAction.SELFHEALERS_DEMISE);
/*      */         break;
/*      */       case AURA_OF_SHARED_PAIN:
/* 2274 */         this.worldused.sendHoveredAction(PlayerAction.AURA_OF_SHARED_PAIN);
/*      */         break;
/*      */       case SUNDER:
/* 2277 */         this.worldused.sendHoveredAction(PlayerAction.SUNDER);
/*      */         break;
/*      */       case ANIMALS_DEMISE:
/* 2280 */         this.worldused.sendHoveredAction(PlayerAction.ANIMALS_DEMISE);
/*      */         break;
/*      */       case CIRCLE_OF_CUNNING:
/* 2283 */         this.worldused.sendHoveredAction(PlayerAction.CIRCLE_OF_CUNNING);
/*      */         break;
/*      */       case OPULENCE:
/* 2286 */         this.worldused.sendHoveredAction(PlayerAction.OPULENCE);
/*      */         break;
/*      */       case FROSTBRAND:
/* 2289 */         this.worldused.sendHoveredAction(PlayerAction.FROSTBRAND);
/*      */         break;
/*      */       case MIND_STEALER:
/* 2292 */         this.worldused.sendHoveredAction(PlayerAction.MIND_STEALER);
/*      */         break;
/*      */       case LURKER_IN_THE_DEEP:
/* 2295 */         this.worldused.sendHoveredAction(PlayerAction.LURKER_IN_THE_DEEP);
/*      */         break;
/*      */       case VYNORAS_HAND:
/* 2298 */         this.worldused.sendHoveredAction(PlayerAction.VYNORAS_HAND);
/*      */         break;
/*      */       case MEND:
/* 2301 */         this.worldused.sendHoveredAction(PlayerAction.MEND);
/*      */         break;
/*      */       case WIND_OF_AGES:
/* 2304 */         this.worldused.sendHoveredAction(PlayerAction.WIND_OF_AGES);
/*      */         break;
/*      */       case NIMBLENESS:
/* 2307 */         this.worldused.sendHoveredAction(PlayerAction.NIMBLENESS);
/*      */         break;
/*      */       case HUMANS_DEMISE:
/* 2310 */         this.worldused.sendHoveredAction(PlayerAction.HUMANS_DEMISE);
/*      */         break;
/*      */       case ROTTING_TOUCH:
/* 2313 */         this.worldused.sendHoveredAction(PlayerAction.ROTTING_TOUCH);
/*      */         break;
/*      */       case MAGRANONS_DEMISE:
/* 2316 */         this.worldused.sendHoveredAction(PlayerAction.MAGRANONS_DEMISE);
/*      */         break;
/*      */       case BLOODTHIRST:
/* 2319 */         this.worldused.sendHoveredAction(PlayerAction.BLOODTHIRST);
/*      */         break;
/*      */       case WEB_ARMOUR:
/* 2322 */         this.worldused.sendHoveredAction(PlayerAction.WEB_ARMOUR);
/*      */         break;
/*      */       case BLESSINGS_OF_THE_DARK:
/* 2325 */         this.worldused.sendHoveredAction(PlayerAction.BLESSINGS_OF_THE_DARK);
/*      */         break;
/*      */       case LIBILAS_SHIELDING:
/* 2328 */         this.worldused.sendHoveredAction(PlayerAction.LIBILAS_SHIELDING);
/*      */         break;
/*      */       case DARK_MESSENGER:
/* 2331 */         this.worldused.sendHoveredAction(PlayerAction.DARK_MESSENGER);
/*      */         break;
/*      */       case REBIRTH:
/* 2334 */         this.worldused.sendHoveredAction(PlayerAction.REBIRTH);
/*      */         break;
/*      */       case CURE_LIGHT:
/* 2337 */         this.worldused.sendHoveredAction(PlayerAction.CURE_LIGHT);
/*      */         break;
/*      */       case CURE_MEDIUM:
/* 2340 */         this.worldused.sendHoveredAction(PlayerAction.CURE_MEDIUM);
/*      */         break;
/*      */       case CURE_SERIOUS:
/* 2343 */         this.worldused.sendHoveredAction(PlayerAction.CURE_SERIOUS);
/*      */         break;
/*      */       case FUNGUS_TRAP:
/* 2346 */         this.worldused.sendHoveredAction(PlayerAction.FUNGUS_TRAP);
/*      */         break;
/*      */       case FUNGUS_SPELL:
/* 2349 */         this.worldused.sendHoveredAction(PlayerAction.FUNGUS);
/*      */         break;
/*      */       case PAINRAIN:
/* 2352 */         this.worldused.sendHoveredAction(PlayerAction.PAINRAIN);
/*      */         break;
/*      */       case SCORN_OF_LIBILA:
/* 2355 */         this.worldused.sendHoveredAction(PlayerAction.SCORN_OF_LIBILA);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case CENTER_VIEW:
/*      */       case MOVE_BACK:
/*      */       case MOVE_FORWARD:
/*      */       case MOVE_LEFT:
/*      */       case MOVE_RIGHT:
/*      */       case STRAFE:
/*      */       case TURN_DOWN:
/*      */       case TURN_LEFT:
/*      */       case TURN_RIGHT:
/*      */       case TURN_UP:
/*      */       case UNSUPPORTED_ACTION:
/* 2374 */         if (this.worldused.getWorldRenderer().isFreeCamera() && !isControlDown()) {
/* 2375 */           this.tempKeys.add(key); break;
/*      */         } 
/* 2377 */         this.keys.add(key);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void releaseAllKeys() {
/* 2389 */     setAltDown(false);
/* 2390 */     setControlDown(false);
/* 2391 */     setShiftDown(false);
/*      */     
/* 2393 */     this.keys.clear();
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
/*      */   private void resetMovementDatas() {
/* 2408 */     this.movementFlags = 0;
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
/*      */   public void teleportTo(float x, float h, float y, float rot, boolean local, int newLayer, boolean disembark, byte commandType, boolean loginTeleport, int teleportCounter) {
/* 2457 */     long oldCarrierId = -1L;
/*      */ 
/*      */     
/* 2460 */     if (this.carrierCreature != null)
/*      */     {
/* 2462 */       oldCarrierId = this.carrierCreature.getId();
/*      */     }
/*      */     
/* 2465 */     if (disembark) {
/*      */       
/* 2467 */       getPlayerBody().getMountOffset().reset();
/* 2468 */       if (this.carrierCreature != null) {
/*      */         
/* 2470 */         this.carrierCreature.setHasPlayerBodyAttached(false);
/* 2471 */         this.carrierCreature.setControlled(false);
/*      */       } 
/* 2473 */       this.carrierCreature = null;
/* 2474 */       this.xPosOffset.reallySetValue(0.0F);
/* 2475 */       this.yPosOffset.reallySetValue(0.0F);
/* 2476 */       this.hPosOffset.reallySetValue(0.0F);
/* 2477 */       this.movementChecker.offZ = 0.0F;
/* 2478 */       this.xOffset = 0.0F;
/* 2479 */       this.yOffset = 0.0F;
/* 2480 */       this.hOffset = 0.0F;
/*      */     }
/* 2482 */     else if (commandType == 1) {
/*      */       
/* 2484 */       this.movementChecker.commandingBoat = true;
/* 2485 */       if (this.carrierCreature != null) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2493 */         float phi = (float)Math.toRadians(this.carrierCreature.getYawValue(1.0F));
/* 2494 */         RenderVector hitchOffset = new RenderVector(this.xOffset, this.yOffset, this.hOffset);
/*      */         
/* 2496 */         hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.getRoll()));
/* 2497 */         hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.getPitch()));
/* 2498 */         hitchOffset.rotateZ((phi + 1.5707964F));
/* 2499 */         this.hPosOffset.setValue(hitchOffset.getZ() - this.hOffset);
/*      */         
/* 2501 */         float finalHPos = Math.max(0.0F, this.carrierCreature.getFinalHPos());
/* 2502 */         this.hPosUsed = finalHPos + this.hOffset;
/*      */ 
/*      */         
/* 2505 */         this.carrierCreature.setPosImmediately(x - hitchOffset.getX(), y - hitchOffset.getY(), finalHPos, false, false);
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */       else {
/*      */ 
/*      */ 
/*      */         
/* 2514 */         setAwaitingControllerCreature(true);
/*      */       } 
/* 2516 */     } else if (this.carrierCreature != null) {
/*      */       
/* 2518 */       float phi = (float)Math.toRadians(this.carrierCreature.getYawValue(1.0F));
/* 2519 */       RenderVector hitchOffset = new RenderVector(this.xOffset, this.yOffset, this.hOffset);
/*      */       
/* 2521 */       hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.getRoll()));
/* 2522 */       hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.getPitch()));
/* 2523 */       hitchOffset.rotateZ((phi + 1.5707964F));
/* 2524 */       this.hPosOffset.setValue(hitchOffset.getZ() - this.hOffset);
/*      */       
/* 2526 */       float finalHPos = Math.max(0.0F, this.carrierCreature.getFinalHPos());
/* 2527 */       this.hPosUsed = finalHPos + this.hOffset;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2536 */     this.movementChecker.setPosition(x, y, h, rot, newLayer);
/* 2537 */     this.movementChecker.ignoreErrors = false;
/*      */ 
/*      */     
/* 2540 */     float deltaX = Math.abs(this.xPosUsed - x);
/* 2541 */     float deltaY = Math.abs(this.yPosUsed - y);
/* 2542 */     this.xPosUsed = x;
/* 2543 */     this.yPosUsed = y;
/* 2544 */     this.hPosUsed = h;
/* 2545 */     if (!local)
/* 2546 */       this.xRotUsed = rot; 
/* 2547 */     this.layer = newLayer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2554 */     this.pos.setX(this.xPosUsed);
/* 2555 */     this.pos.setY(this.yPosUsed);
/* 2556 */     this.pos.setH(this.hPosUsed);
/* 2557 */     if (this.pos.moveFast()) {
/*      */       
/* 2559 */       this.worldused.signalTileChange(this.pos.getTileX(), this.pos.getTileY());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2569 */       if ((deltaX > 12.0F || deltaY > 12.0F) && !local && !loginTeleport) {
/* 2570 */         this.worldused.getNearTerrainBuffer().clear();
/*      */       }
/*      */     } 
/*      */     
/* 2574 */     if (!local) {
/*      */       
/* 2576 */       this.worldused.getNearTerrainBuffer().resetRowsReceived();
/*      */ 
/*      */       
/* 2579 */       setNoMovement(true);
/*      */     } 
/*      */     
/* 2582 */     resetMovementDatas();
/* 2583 */     this.teleportCounters = teleportCounter;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2588 */     this.worldused.getServerConnection().sendTeleportOkNew(this.teleportCounters);
/*      */ 
/*      */ 
/*      */     
/* 2592 */     this.onStartTile = true;
/*      */     
/* 2594 */     if (loginTeleport) {
/*      */       
/* 2596 */       this.started = false;
/* 2597 */       this.movementChecker.started = false;
/*      */     }
/*      */     else {
/*      */       
/* 2601 */       startMoving();
/* 2602 */     }  setAwaitingTeleport(false);
/*      */     
/* 2604 */     this.autoRun = false;
/*      */ 
/*      */     
/* 2607 */     if (oldCarrierId != -1L)
/*      */     {
/* 2609 */       this.worldused.getHud().getSelectBar().updateItem(oldCarrierId);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getOffZ() {
/* 2615 */     return this.movementChecker.offZ;
/*      */   }
/*      */ 
/*      */   
/*      */   public void changeLayer(int newLayer) {
/* 2620 */     this.movementChecker.changeLayer(newLayer);
/* 2621 */     this.layer = newLayer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSpeedModifier(float speed) {
/* 2626 */     this.movementSpeedChanged = true;
/* 2627 */     this.movementSpeed = speed;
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
/*      */   public void setGroundOffset(int newOffset, boolean immediate, boolean updateServer) {
/* 2651 */     if (newOffset != this.movementChecker.getGroundOffset()) {
/*      */ 
/*      */ 
/*      */       
/* 2655 */       if (updateServer) {
/*      */         
/* 2657 */         this.groundOffsetChanged = true;
/*      */         
/* 2659 */         this.setImmediateGroundOffset = immediate;
/*      */       } 
/*      */       
/* 2662 */       this.movementChecker.setGroundOffset(newOffset, immediate);
/* 2663 */       this.groundOffset = newOffset;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFalling(boolean falling) {
/* 2669 */     this.useModMove = true;
/* 2670 */     if (falling) {
/* 2671 */       this.movementFlags = (byte)(this.movementFlags | 0x4);
/*      */     }
/*      */   }
/*      */   
/*      */   public final int getGroundOffset() {
/* 2676 */     return this.groundOffset;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setClimbing(boolean climbing) {
/* 2681 */     this.climbingChanged = true;
/* 2682 */     this.climbing = climbing;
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
/*      */   public void setDead(boolean isDead) {
/* 2698 */     this.dead = isDead;
/*      */     
/* 2700 */     if (this.dead)
/*      */     {
/* 2702 */       this.worldused.getClient().getEventHandler().disableFreeLookMode();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWindSpeed(float windRot, float windPower) {
/* 2708 */     this.newWindRot = windRot;
/* 2709 */     this.newWindPower = windPower;
/* 2710 */     this.windChanged = true;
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
/*      */   public void setWindImpact(byte impact) {
/* 2731 */     this.newWindimpact = impact;
/* 2732 */     this.windImpactChanged = true;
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
/*      */   public void setMountSpeed(short newSpeed) {
/* 2755 */     this.newMountSpeed = newSpeed;
/* 2756 */     this.mountSpeedChanged = true;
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
/*      */   public boolean isDead() {
/* 2781 */     return this.dead;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMouseSensitivity(float i) {
/* 2786 */     this.mouseSensitivity = i;
/*      */   }
/*      */ 
/*      */   
/*      */   public SoundListener getSoundListener() {
/* 2791 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getXRot(float alpha) {
/* 2797 */     return this.pos.yRot.getValue(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getYRot(float alpha) {
/* 2803 */     return this.pos.xRot.getValue(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getX(float alpha) {
/* 2809 */     return this.pos.xPos.getValue(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getY(float alpha) {
/* 2815 */     return this.pos.yPos.getValue(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getH(float alpha) {
/* 2821 */     return this.pos.hPos.getValue(alpha) + this.cameraHeightOffSet;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getXDelta(float alpha) {
/* 2827 */     return this.pos.getXDelta(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getYDelta(float alpha) {
/* 2833 */     return this.pos.getYDelta(alpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getHDelta(float alpha) {
/* 2839 */     return this.pos.getHDelta(alpha);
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
/*      */   public void attachTo(CreatureCellRenderable carrierCreature1, float xOffset1, float yOffset1, float hOffset1, byte placeId) {
/* 2857 */     if (this.carrierCreature != carrierCreature1) {
/*      */       
/* 2859 */       this.carrierCreature = carrierCreature1;
/* 2860 */       setIsCarrierController(false);
/* 2861 */       this.movementChecker.ignoreErrors = true;
/* 2862 */       this.xOffset = xOffset1;
/* 2863 */       this.yOffset = yOffset1;
/* 2864 */       this.hOffset = hOffset1;
/*      */       
/* 2866 */       this.xCarrierRotUsed = this.carrierCreature.getRot();
/*      */ 
/*      */       
/* 2869 */       String mountName = "NullMount" + placeId;
/* 2870 */       if (this.carrierCreature != null) {
/*      */         
/* 2872 */         this.carrierCreature.setHasPlayerBodyAttached(true);
/* 2873 */         if (this.carrierCreature.getModelWrapper().isLoaded()) {
/*      */           
/* 2875 */           if (this.carrierCreature.getModelWrapper().getModelData() instanceof com.wurmonline.client.renderer.model.collada.AbstractColladaModelData) {
/*      */             
/* 2877 */             this.playerBody.getMountOffset().setMountPlace(mountName);
/*      */             
/* 2879 */             if (this.carrierCreature.getModelWrapper().getModelData()
/* 2880 */               .hasNull(this.playerBody.getMountOffset().getMountPlace()))
/*      */             {
/* 2882 */               this.xOffset = 0.0F;
/* 2883 */               this.yOffset = 0.0F;
/* 2884 */               this.hOffset = 0.0F;
/* 2885 */               this.playerBody.getMountOffset().setHasCarrierCreatureMountJoint(true);
/* 2886 */               this.playerBody.getMountOffset().setUseOnlyHeight(false);
/* 2887 */               this.playerBody.getMountOffset().calculateMountOffsetCreatureBody(this.carrierCreature);
/*      */             }
/*      */           
/*      */           } 
/*      */         } else {
/*      */           
/* 2893 */           this.playerBody.getMountOffset().setTryReattachModel(true);
/* 2894 */           this.playerBody.getMountOffset().setMountPlace(mountName);
/*      */         } 
/*      */       } 
/* 2897 */       this.movementChecker.offZ = hOffset1;
/*      */     } 
/* 2899 */     setAwaitingAttachment(false);
/* 2900 */     startMoving();
/*      */   }
/*      */ 
/*      */   
/*      */   public void startMoving() {
/* 2905 */     setShouldStart(true);
/* 2906 */     setNoMovement(false);
/*      */     
/* 2908 */     if (isAwaitingAttachment() || isAwaitingControllerCreature() || isAwaitingTeleport()) {
/*      */       return;
/*      */     }
/*      */     
/* 2912 */     this.worldused.getCollisionManager().moveObject(-1L, new Vector3f(this.xPosUsed, this.yPosUsed, this.hPosUsed));
/* 2913 */     this.tickCount = 0;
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
/*      */   private final boolean isAwaitingTiles() {
/* 2928 */     return this.awaitingTiles;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setAwaitingTiles(boolean receivedAllTiles) {
/* 2933 */     this.awaitingTiles = !receivedAllTiles;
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
/*      */   public void setController(CreatureCellRenderable carrierCreature1, float xOffset1, float yOffset1, float hOffset1, float _maxDepth, float _maxHeight, float _maxHeightDiff, float vehicleRotation, byte placeId) {
/* 2959 */     this.carrierCreature = carrierCreature1;
/* 2960 */     setIsCarrierController(true);
/*      */     
/* 2962 */     this.maxDepth = _maxDepth;
/* 2963 */     this.maxHeight = _maxHeight;
/* 2964 */     this.maxHeightDiff = _maxHeightDiff;
/*      */     
/* 2966 */     this.movementChecker.setVehicleRotation(vehicleRotation);
/*      */ 
/*      */     
/* 2969 */     if (!isAwaitingControllerCreature())
/* 2970 */       setAwaitingTeleport(true); 
/* 2971 */     setAwaitingControllerCreature(false);
/*      */     
/* 2973 */     String mountName = "NullMount" + placeId;
/* 2974 */     if (this.carrierCreature != null) {
/*      */       
/* 2976 */       this.carrierCreature.setHasPlayerBodyAttached(true);
/* 2977 */       this.carrierCreature.setControlled(true);
/* 2978 */       if (this.carrierCreature.getModelWrapper().isLoaded()) {
/*      */         
/* 2980 */         if (this.carrierCreature.getModelWrapper().getModelData() instanceof com.wurmonline.client.renderer.model.collada.AbstractColladaModelData)
/*      */         {
/* 2982 */           this.playerBody.getMountOffset().setMountPlace(mountName);
/*      */           
/* 2984 */           if (this.carrierCreature.getModelWrapper().getModelData().hasNull(this.playerBody.getMountOffset().getMountPlace()))
/*      */           {
/*      */             
/* 2987 */             this.playerBody.getMountOffset().setHasCarrierCreatureMountJoint(true);
/* 2988 */             this.playerBody.getMountOffset().setHeightOffsetFromServer(hOffset1);
/* 2989 */             this.playerBody.getMountOffset().setUseOnlyHeight(true);
/* 2990 */             this.playerBody.getMountOffset().calculateMountOffsetCreatureBody(this.carrierCreature);
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 2997 */         this.playerBody.getMountOffset().setTryReattachModel(true);
/* 2998 */         this.playerBody.getMountOffset().setMountPlace(mountName);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3006 */     this.carrierCreature = carrierCreature1;
/*      */     
/* 3008 */     setIsCarrierController(true);
/*      */ 
/*      */     
/* 3011 */     this.xOffset = xOffset1;
/* 3012 */     this.yOffset = yOffset1;
/* 3013 */     this.hOffset = hOffset1;
/* 3014 */     this.maxDepth = _maxDepth;
/* 3015 */     this.maxHeight = _maxHeight;
/* 3016 */     this.maxHeightDiff = _maxHeightDiff;
/*      */     
/* 3018 */     this.movementChecker.setVehicleRotation(vehicleRotation);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3024 */     setAwaitingControllerCreature(false);
/* 3025 */     this.movementChecker.offZ = hOffset1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3031 */     if (carrierCreature1.isLoaded()) {
/*      */       
/* 3033 */       ModelDataBounds bounds = carrierCreature1.getModelWrapper().getBounds();
/* 3034 */       if (bounds != null)
/*      */       {
/* 3036 */         this.worldused.getCollisionManager().setPlayerSize(bounds.getSizeX() / 3.0F);
/*      */       }
/*      */     } 
/*      */     
/* 3040 */     this.carrierCreature.setPosImmediately(this.carrierCreature.getXPos(), this.carrierCreature.getYPos(), this.carrierCreature.getHPos(), false, false);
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
/*      */   public final void replaceCarrierCreature(CreatureCellRenderable newRenderable) {
/* 3063 */     this.carrierCreature = newRenderable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setOnFloorOverride(boolean onFloor) {
/* 3072 */     this.movementChecker.setOnFloorOverride(onFloor);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setBridgeId(long bridgeId, boolean sendToServer) {
/* 3077 */     if (this.movementChecker.getBridgeId() != bridgeId) {
/*      */ 
/*      */ 
/*      */       
/* 3081 */       this.useModMove = true;
/*      */       
/* 3083 */       this.movementFlags = (byte)(this.movementFlags | 0x2);
/* 3084 */       this.movementChecker.setBridgeId(bridgeId);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3094 */       if (sendToServer) {
/* 3095 */         this.newBridgeId = true;
/*      */       } else {
/* 3097 */         this.newBridgeId = false;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setBridgeId(long bridgeId) {
/* 3103 */     setBridgeId(bridgeId, true);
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
/*      */   public void unsetController(float xOffset1, float yOffset1, float hOffset1) {
/* 3118 */     this.movementChecker.commandingBoat = false;
/*      */     
/* 3120 */     this.movementChecker.offZ = 0.0F;
/* 3121 */     setIsCarrierController(false);
/* 3122 */     this.movementChecker.setVehicleRotation(0.0F);
/*      */ 
/*      */     
/* 3125 */     this.xOffset = xOffset1;
/* 3126 */     this.yOffset = yOffset1;
/* 3127 */     this.hOffset = hOffset1;
/* 3128 */     this.maxDepth = -2500.0F;
/* 3129 */     this.maxHeight = 2500.0F;
/* 3130 */     this.maxHeightDiff = 2000.0F;
/* 3131 */     this.worldused.getCollisionManager().setPlayerSize(0.3F);
/* 3132 */     this.xPosOffset.reallySetValue(0.0F);
/* 3133 */     this.yPosOffset.reallySetValue(0.0F);
/* 3134 */     this.hPosOffset.reallySetValue(0.0F);
/*      */ 
/*      */     
/* 3137 */     if (this.carrierCreature != null)
/*      */     {
/* 3139 */       this.carrierCreature.setHasPlayerBodyAttached(false);
/*      */     }
/*      */     
/* 3142 */     this.playerBody.getMountOffset().reset();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void resetMovement() {
/* 3150 */     this.movementSpeedChanged = false;
/* 3151 */     this.windChanged = false;
/* 3152 */     this.windImpactChanged = false;
/* 3153 */     this.mountSpeedChanged = false;
/* 3154 */     setAwaitingTeleport(true);
/* 3155 */     unsetController(0.0F, 0.0F, 0.0F);
/* 3156 */     this.movementChecker.reset();
/* 3157 */     setAwaitingControllerCreature(false);
/* 3158 */     setAwaitingAttachment(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPlayerName() {
/* 3169 */     return WurmClientBase.getUsername();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Religion getReligion() {
/* 3179 */     return this.playerReligion;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ReligiousDedication getReligiousDedication() {
/* 3189 */     return this.playerDedication;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReligion(Religion religion) {
/* 3199 */     this.playerReligion = religion;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReligiousDedication(ReligiousDedication dedication) {
/* 3209 */     this.playerDedication = dedication;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Kingdom getKingdom() {
/* 3214 */     return this.playerKingdom;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLayer() {
/* 3225 */     return this.layer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setShouldStart(boolean aShouldStart) {
/* 3234 */     this.shouldStart = aShouldStart;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNoMovement(boolean forceNoMovement) {
/* 3239 */     this.forceNoMovement = forceNoMovement;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SpellEffectSet getSpelleffectSet() {
/* 3247 */     return this.spelleffectSet;
/*      */   }
/*      */ 
/*      */   
/*      */   public MissionManager getMissions() {
/* 3252 */     return this.missions;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCameraHeightOffSet() {
/* 3260 */     return this.cameraHeightOffSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCarrierXPosOffset(float tickFraction) {
/* 3268 */     if (this.carrierCreature != null)
/* 3269 */       return this.xPosOffset.getValue(tickFraction); 
/* 3270 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCarrierYPosOffset(float tickFraction) {
/* 3278 */     if (this.carrierCreature != null)
/* 3279 */       return this.yPosOffset.getValue(tickFraction); 
/* 3280 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCarrierHPosOffset(float tickFraction) {
/* 3288 */     if (this.carrierCreature != null)
/* 3289 */       return this.hPosOffset.getValue(tickFraction); 
/* 3290 */     return 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isFlying() {
/* 3295 */     if (!this.worldused.getServerConnection().canFly())
/*      */     {
/* 3297 */       return false;
/*      */     }
/* 3299 */     return this.isFlying;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleFlying() {
/* 3305 */     if (!Options.USE_DEV_DEBUG && !this.worldused.getServerConnection().canFly()) {
/*      */       
/* 3307 */       this.isFlying = false;
/*      */       return;
/*      */     } 
/* 3310 */     this.isFlying = !this.isFlying;
/* 3311 */     if (this.isFlying)
/* 3312 */       setBridgeId(-10L); 
/* 3313 */     if (WurmMain.IS_RELEASE) {
/* 3314 */       this.worldused.getServerConnection().sendFlying(this.isFlying);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean isShiftDown() {
/* 3319 */     return this.isShiftDown;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setShiftDown(boolean isShiftDown) {
/* 3324 */     if (this.isShiftDown != isShiftDown) {
/*      */       
/* 3326 */       this.isShiftDown = isShiftDown;
/* 3327 */       this.worldused.getHud().updateBinds(isShiftDown);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAltDown() {
/* 3333 */     return this.isAltDown;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAltDown(boolean isAltDown) {
/* 3338 */     if (this.isAltDown != isAltDown) {
/*      */       
/* 3340 */       this.isAltDown = isAltDown;
/* 3341 */       this.worldused.getHud().updateBinds(isAltDown);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isControlDown() {
/* 3347 */     return this.isControlDown;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setControlDown(boolean isControlDown) {
/* 3352 */     if (this.isControlDown != isControlDown) {
/*      */       
/* 3354 */       this.isControlDown = isControlDown;
/* 3355 */       this.worldused.getHud().updateBinds(isControlDown);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PlayerPosition getPos() {
/* 3364 */     return this.pos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getStamina() {
/* 3372 */     return this.stamina;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setStamina(float aStamina) {
/* 3381 */     this.stamina = aStamina;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getDamage() {
/* 3389 */     return this.damage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDamage(float aDamage) {
/* 3398 */     this.damage = aDamage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getThirst() {
/* 3406 */     return this.thirst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setThirst(float aThirst) {
/* 3415 */     this.thirst = aThirst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getHunger() {
/* 3423 */     return this.hunger;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getNutritionLevel() {
/* 3428 */     return this.nutrition;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean usingCCFP() {
/* 3433 */     return this.usingCCFP;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCalories() {
/* 3441 */     return this.calories;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getCarbs() {
/* 3449 */     return this.carbs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFats() {
/* 3457 */     return this.fats;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getProteins() {
/* 3465 */     return this.proteins;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getXOffset() {
/* 3473 */     return this.xOffset;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getYOffset() {
/* 3481 */     return this.yOffset;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getHOffset() {
/* 3486 */     return this.hOffset;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHunger(float aHunger, byte aNutrition) {
/* 3496 */     this.hunger = aHunger;
/* 3497 */     this.nutrition = aNutrition / 100.0F;
/* 3498 */     this.usingCCFP = false;
/* 3499 */     this.worldused.getHud().getHealthBar().refreshPosition();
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
/*      */   public void setHunger(float aHunger, byte aNutrition, byte aCalories, byte aCarbs, byte aFats, byte aProteins) {
/* 3514 */     this.hunger = aHunger;
/* 3515 */     this.nutrition = aNutrition / 100.0F;
/* 3516 */     this.usingCCFP = true;
/* 3517 */     this.calories = aCalories / 100.0F;
/* 3518 */     this.carbs = aCarbs / 100.0F;
/* 3519 */     this.fats = aFats / 100.0F;
/* 3520 */     this.proteins = aProteins / 100.0F;
/* 3521 */     this.worldused.getHud().getHealthBar().refreshPosition();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWeight(float aWeight) {
/* 3530 */     this.weight = aWeight;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SkillLogicSet getSkillSet() {
/* 3538 */     return this.skillSet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isUsingBinoculars() {
/* 3546 */     return this.isUsingBinoculars;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setUsingBinoculars(boolean aIsUsingBinoculars) {
/* 3555 */     this.isUsingBinoculars = aIsUsingBinoculars;
/* 3556 */     if (Options.highResBinoculars.value())
/*      */     {
/* 3558 */       this.worldused.getCellRenderer().binocularsToggled(this.isUsingBinoculars);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CreatureCellRenderable getCarrierCreature() {
/* 3567 */     return this.carrierCreature;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCarrierController() {
/* 3575 */     return this.isCarrierController;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PlayerBodyRenderable getPlayerBody() {
/* 3583 */     return this.playerBody;
/*      */   }
/*      */ 
/*      */   
/*      */   public void resetOffset() {
/* 3588 */     this.xOffset = 0.0F;
/* 3589 */     this.hOffset = 0.0F;
/* 3590 */     this.yOffset = 0.0F;
/* 3591 */     this.movementChecker.offZ = 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setHasTarget(boolean hasTarget) {
/* 3596 */     this.hasTarget = hasTarget;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasTarget() {
/* 3601 */     return this.hasTarget;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCurrentFightStance(int currentFightStance) {
/* 3606 */     this.currentFightStance = currentFightStance;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getCurrentFightStance() {
/* 3611 */     return this.currentFightStance;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getPlayerTitleMeditation() {
/* 3616 */     return this.playerTitleMeditation;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPlayerTitleMeditation(String playerTitleMeditation) {
/* 3621 */     String oldTitle = this.playerTitleMeditation;
/* 3622 */     if (!oldTitle.equals(playerTitleMeditation)) {
/*      */       
/* 3624 */       this.playerTitleMeditation = playerTitleMeditation;
/* 3625 */       for (PlayerTitleChangeListener listener : this.playerTitleListeners) {
/* 3626 */         listener.playerMeditationTitleChanged(playerTitleMeditation);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getPlayerTitleNormal() {
/* 3632 */     return this.playerTitleNormal;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPlayerTitleNormal(String playerTitleNormal) {
/* 3637 */     String oldTitle = this.playerTitleNormal;
/* 3638 */     if (!oldTitle.equals(playerTitleNormal)) {
/*      */       
/* 3640 */       this.playerTitleNormal = playerTitleNormal;
/* 3641 */       for (PlayerTitleChangeListener listener : this.playerTitleListeners) {
/* 3642 */         listener.playerNormalTitleChanged(playerTitleNormal);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void registerPlayerTitleListener(PlayerTitleChangeListener object) {
/* 3648 */     this.playerTitleListeners.add(object);
/*      */   }
/*      */ 
/*      */   
/*      */   public void unregisterPlayerTitleListener(PlayerTitleChangeListener object) {
/* 3653 */     if (this.playerTitleListeners.contains(object)) {
/* 3654 */       this.playerTitleListeners.remove(object);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean isSleepBonusActive() {
/* 3659 */     return this.sleepBonusActive;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSleepBonusActive(boolean sleepBonusActive) {
/* 3664 */     this.sleepBonusActive = sleepBonusActive;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getSleepBonusSecondsLeft() {
/* 3669 */     if (isSleepBonusActive()) {
/*      */       
/* 3671 */       int secLeft = (int)(this.sleepBonusSecondsLeft - (System.currentTimeMillis() - this.sleepBonusLastUpdateTime) / 1000L);
/* 3672 */       return (secLeft > 0) ? secLeft : 0;
/*      */     } 
/*      */     
/* 3675 */     return this.sleepBonusSecondsLeft;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSleepBonusSecondsLeft(int sleepBonusSecondsLeft) {
/* 3680 */     this.sleepBonusLastUpdateTime = System.currentTimeMillis();
/* 3681 */     this.sleepBonusSecondsLeft = sleepBonusSecondsLeft;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BridgeConstants.BridgeMaterial getBridgeMaterial() {
/* 3691 */     long bridgeId = this.movementChecker.getBridgeId();
/*      */     
/* 3693 */     if (bridgeId > 0L) {
/*      */       
/* 3695 */       int tileX = this.worldused.getPlayerCurrentTileX();
/* 3696 */       int tileY = this.worldused.getPlayerCurrentTileY();
/*      */       
/* 3698 */       Cell newCell = this.worldused.getCellRenderer().findCellFromTile(tileX, tileY, 0);
/* 3699 */       if (newCell != null) {
/*      */         
/* 3701 */         BridgePartData bridgePart = newCell.getBridgeAtSurfaceAt(tileX, tileY);
/* 3702 */         if (bridgePart != null)
/*      */         {
/* 3704 */           return bridgePart.getMaterial();
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 3709 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Set<ActionClass> getActiveKeys() {
/* 3714 */     return this.tempKeys;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\PlayerObj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */