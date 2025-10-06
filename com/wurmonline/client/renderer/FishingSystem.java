/*     */ package com.wurmonline.client.renderer;
/*     */ import com.wurmonline.client.WurmEventListener;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.cell.AttachedCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.PlayerCellRenderable;
/*     */ import com.wurmonline.client.renderer.effects.RopeEffect;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import com.wurmonline.shared.constants.FishingEnums;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class FishingSystem implements WurmEventListener, ModelLoadListener {
/*     */   private static final long CLICK_TIME = 150L;
/*     */   private static final float MAX_CASTING_HEIGHT = -0.1F;
/*     */   private ModelResourceWrapper targetModel;
/*     */   private String modelMapping;
/*     */   
/*     */   public enum Mode {
/*  31 */     FISHING,
/*  32 */     SPEAR_FISHING;
/*     */   }
/*     */   
/*     */   public enum Stage
/*     */   {
/*  37 */     FISHING_START,
/*  38 */     FISHING_CAST,
/*  39 */     FISHING_HOOKED,
/*  40 */     SPEAR_FISHING;
/*     */   }
/*     */ 
/*     */   
/*     */   private class FishingPlayer
/*     */     implements ModelLoadListener
/*     */   {
/*     */     private long playerId;
/*     */     
/*     */     private PlayerCellRenderable player;
/*     */     private FishingSystem.Mode mode;
/*     */     private FishingSystem.Stage stage;
/*     */     private boolean fishBiting;
/*     */     private long fishId;
/*     */     private long fishBiteTime;
/*     */     private byte floatType;
/*     */     private float castX;
/*     */     private float castY;
/*     */     private RopeEffect line;
/*     */     private ModelResourceWrapper floatModel;
/*     */     private String modelMapping;
/*  61 */     private final Matrix floatMatrix = new Matrix();
/*     */ 
/*     */     
/*     */     private FishingPlayer() {
/*  65 */       this.line = new RopeEffect(FishingSystem.this.world, true);
/*     */     }
/*     */ 
/*     */     
/*     */     private void prepareRender() {
/*  70 */       if (this.player == null)
/*     */       {
/*  72 */         this.player = (PlayerCellRenderable)FishingSystem.this.world.getServerConnection().getServerConnectionListener().getCreatures().get(Long.valueOf(this.playerId));
/*     */       }
/*     */       
/*  75 */       if (this.player == null) {
/*     */         return;
/*     */       }
/*  78 */       AttachedCellRenderable rod = this.player.getEquippedTool();
/*     */       
/*  80 */       if (rod == null || rod.getModelWrapper() == null || !rod.getModelWrapper().isLoaded()) {
/*     */         return;
/*     */       }
/*  83 */       Vector pos = rod.getModelWrapper().getModelData().getNullOffset("nullLine", new Vector());
/*     */       
/*  85 */       Vector3f posV = new Vector3f(pos.x(), pos.y(), pos.z());
/*  86 */       rod.getModelMatrix().transformInPlace(posV);
/*     */       
/*  88 */       posV.x += FishingSystem.this.world.getRenderOriginX();
/*  89 */       posV.z += FishingSystem.this.world.getRenderOriginY();
/*     */       
/*  91 */       this.line.setStart(posV.x, posV.y, posV.z);
/*     */       
/*  93 */       if (this.stage == FishingSystem.Stage.FISHING_HOOKED) {
/*     */         
/*  95 */         CreatureCellRenderable fish = FishingSystem.this.world.getServerConnection().getServerConnectionListener().findCreature(this.fishId);
/*     */         
/*  97 */         if (fish == null) {
/*     */           return;
/*     */         }
/* 100 */         float targetX = fish.getXPos();
/* 101 */         float targetY = fish.getHPos();
/* 102 */         float targetZ = fish.getYPos();
/* 103 */         this.line.setEnd(targetX, targetY, targetZ);
/*     */       } else {
/*     */         
/* 106 */         this.line.setEnd(this.castX, 0.0F, this.castY);
/* 107 */       }  this.line.prepareRender();
/*     */     }
/*     */ 
/*     */     
/*     */     private void render(Queue queue) {
/* 112 */       this.line.render(queue);
/*     */       
/* 114 */       if (this.stage == FishingSystem.Stage.FISHING_CAST && this.floatModel != null) {
/*     */         
/* 116 */         this.floatMatrix.fromTranslationAndNonUniformScale(this.castX - FishingSystem.this.world.getRenderOriginX(), FishingSystem.this.floatHeight, this.castY - FishingSystem.this.world.getRenderOriginY(), 1.0F, 1.0F, 1.0F);
/*     */         
/* 118 */         FishingSystem.this.targetState.blendmode = Primitive.BlendMode.OPAQUE;
/* 119 */         if (this.floatModel.isLoaded()) {
/* 120 */           this.floatModel.render(queue, this.floatMatrix, null, null, null, null, (this.stage == FishingSystem.Stage.FISHING_CAST) ? RenderState.RENDERSTATE_DEFAULT : RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean wantNewModelCopy() {
/* 128 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 134 */       this.floatModel = loadedModel;
/*     */     }
/*     */ 
/*     */     
/*     */     public void delete() {
/* 139 */       this.line.delete();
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
/*     */   
/* 151 */   private final Matrix targetMatrix = new Matrix();
/*     */   
/*     */   private RenderState targetState;
/*     */   
/*     */   private final World world;
/*     */   
/*     */   private boolean active;
/*     */   
/*     */   private Mode mode;
/*     */   
/*     */   private Stage stage;
/*     */   private float minRadius;
/*     */   private float maxRadius;
/*     */   private byte rodType;
/*     */   private byte rodMaterial;
/*     */   private byte reelType;
/*     */   private byte reelMaterial;
/*     */   private byte floatType;
/*     */   private byte baitType;
/*     */   private boolean auto;
/*     */   private boolean fishBiting = false;
/* 172 */   private long fishBiteTime = 0L;
/*     */   
/* 174 */   private long fishId = 0L;
/*     */   
/*     */   private float targetX;
/*     */   private float targetY;
/* 178 */   private float floatHeight = 0.0F;
/*     */   
/*     */   private boolean canCast = false;
/*     */   
/* 182 */   private long timeLMBClicked = 0L;
/*     */ 
/*     */   
/*     */   private final RopeEffect line;
/*     */   
/* 187 */   private Map<Long, FishingPlayer> players = new HashMap<>();
/* 188 */   private ArrayList<Long> playersToRemove = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public FishingSystem(World world) {
/* 192 */     this.world = world;
/*     */     
/* 194 */     this.line = new RopeEffect(world, true);
/*     */     
/* 196 */     this.targetState = new RenderState();
/* 197 */     this.targetState.nolight = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 203 */     for (FishingPlayer player : this.players.values()) {
/*     */       
/* 205 */       CreatureCellRenderable creatureCellRenderable = this.world.getServerConnection().getServerConnectionListener().findCreature(player.playerId);
/* 206 */       if (creatureCellRenderable == null) {
/* 207 */         this.playersToRemove.add(Long.valueOf(player.playerId));
/*     */       }
/*     */     } 
/* 210 */     for (Long playerId : this.playersToRemove) {
/*     */       
/* 212 */       FishingPlayer player = this.players.get(playerId);
/* 213 */       if (player != null) {
/* 214 */         player.delete();
/*     */       }
/* 216 */       this.players.remove(playerId);
/*     */     } 
/* 218 */     this.playersToRemove.clear();
/*     */     
/* 220 */     if (this.stage == Stage.FISHING_START || this.stage == Stage.SPEAR_FISHING) {
/*     */       
/* 222 */       float[] pos = GLHelper.screenPosOnPlane(this.world.getWorldRenderer().getScreenWidth(), this.world.getWorldRenderer().getScreenHeight(), (this.world.getWorldRenderer()).xMouse, (this.world.getWorldRenderer()).yMouse, 0);
/* 223 */       this.targetX = pos[0];
/* 224 */       this.targetY = pos[1];
/*     */       
/* 226 */       updateCanCast();
/*     */     } 
/*     */     
/* 229 */     this.floatHeight = 0.0F;
/* 230 */     if (this.stage == Stage.FISHING_CAST || this.stage == Stage.FISHING_HOOKED) {
/*     */       
/* 232 */       AttachedCellRenderable rod = this.world.getPlayer().getPlayerBody().getEquippedTool();
/*     */       
/* 234 */       if (rod == null || rod.getModelWrapper() == null || !rod.getModelWrapper().isLoaded()) {
/*     */         return;
/*     */       }
/* 237 */       Vector pos = rod.getModelWrapper().getModelData().getNullOffset("nullLine", new Vector());
/*     */       
/* 239 */       Vector3f posV = new Vector3f(pos.x(), pos.y(), pos.z());
/* 240 */       rod.getModelMatrix().transformInPlace(posV);
/*     */       
/* 242 */       posV.x += this.world.getRenderOriginX();
/* 243 */       posV.z += this.world.getRenderOriginY();
/*     */       
/* 245 */       if (this.stage == Stage.FISHING_CAST) {
/*     */ 
/*     */         
/* 248 */         this.floatHeight = (float)Math.sin((this.world.getSecondsPlayed() * 1.5F)) / 8.0F;
/* 249 */         this.floatHeight *= this.floatHeight;
/* 250 */         this.floatHeight -= 0.09F;
/*     */         
/* 252 */         if (this.fishBiting) {
/*     */           
/* 254 */           long deltime = (System.currentTimeMillis() - this.fishBiteTime) % 2000L;
/* 255 */           float frac = (float)deltime / 140.0F;
/* 256 */           frac = (float)Math.min(3.1405926535897932D, frac);
/* 257 */           float r = (float)Math.sin(frac);
/* 258 */           r = (float)Math.sqrt(r);
/* 259 */           r /= 10.0F;
/* 260 */           this.floatHeight -= r;
/*     */         } 
/*     */       } 
/* 263 */       this.line.setStart(posV.x, posV.y, posV.z);
/*     */       
/* 265 */       if (this.stage == Stage.FISHING_HOOKED) {
/*     */         
/* 267 */         CreatureCellRenderable fish = this.world.getServerConnection().getServerConnectionListener().findCreature(this.fishId);
/*     */         
/* 269 */         if (fish == null) {
/*     */           return;
/*     */         }
/* 272 */         float targetX = fish.getXPos();
/* 273 */         float targetY = fish.getHPos();
/* 274 */         float targetZ = fish.getYPos();
/* 275 */         this.line.setEnd(targetX, targetY, targetZ);
/*     */       } else {
/*     */         
/* 278 */         this.line.setEnd(this.targetX, this.floatHeight, this.targetY);
/* 279 */       }  this.line.prepareRender();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderLine(Queue queue) {
/* 285 */     this.line.render(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 290 */     for (FishingPlayer player : this.players.values()) {
/*     */       
/* 292 */       player.prepareRender();
/* 293 */       player.render(queue);
/*     */     } 
/*     */     
/* 296 */     if (isActive()) {
/*     */       
/* 298 */       if (this.stage == Stage.FISHING_CAST || this.stage == Stage.FISHING_HOOKED) {
/* 299 */         renderLine(queue);
/*     */       }
/* 301 */       if (this.stage == Stage.FISHING_HOOKED) {
/*     */         return;
/*     */       }
/* 304 */       String mapping = "model.fishing.target";
/*     */       
/* 306 */       if (this.stage == Stage.FISHING_CAST) {
/* 307 */         mapping = FishingEnums.FloatType.fromInt(this.floatType).getModelName();
/*     */       }
/* 309 */       if (mapping != this.modelMapping) {
/* 310 */         this.targetModel = ModelResourceLoader.getModel(mapping);
/*     */       }
/*     */       
/* 313 */       this.targetMatrix.fromTranslationAndNonUniformScale(this.targetX - this.world.getRenderOriginX(), this.floatHeight, this.targetY - this.world.getRenderOriginY(), 1.0F, 1.0F, 1.0F);
/*     */       
/* 315 */       Color color = this.canCast ? Color.ONE : Color.RED;
/* 316 */       color = (this.mode == Mode.SPEAR_FISHING) ? Color.ONE : color;
/*     */       
/* 318 */       this.targetState.blendmode = Primitive.BlendMode.OPAQUE;
/* 319 */       if (this.targetModel.isLoaded()) {
/* 320 */         this.targetModel.render(queue, this.targetMatrix, color, null, null, null, (this.stage == Stage.FISHING_CAST) ? RenderState.RENDERSTATE_DEFAULT : RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void startFishing(Mode mode, float minRadius, float maxRadius, byte rodType, byte rodMaterial, byte reelType, byte reelMaterial, byte floatType, byte baitType, boolean auto) {
/* 328 */     this.mode = mode;
/* 329 */     this.minRadius = minRadius;
/* 330 */     this.maxRadius = maxRadius;
/* 331 */     this.rodType = rodType;
/* 332 */     this.rodMaterial = rodMaterial;
/* 333 */     this.reelType = reelType;
/* 334 */     this.reelMaterial = reelMaterial;
/* 335 */     this.floatType = floatType;
/* 336 */     this.baitType = baitType;
/* 337 */     this.auto = auto;
/*     */     
/* 339 */     this.fishBiting = false;
/* 340 */     this.canCast = false;
/* 341 */     this.stage = Stage.FISHING_START;
/* 342 */     setActive(true);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateCanCast() {
/* 347 */     this.canCast = false;
/*     */     
/* 349 */     if (this.world.getPlayerLayer() == 0) {
/*     */       
/* 351 */       if (this.world.getNearTerrainBuffer().getInterpolatedHeight(this.targetX, this.targetY) > -0.1F)
/*     */       {
/*     */         return;
/*     */       }
/*     */     }
/* 356 */     else if (this.world.getCaveBuffer().getInterpolatedFloor(this.targetX, this.targetY) > -0.1F) {
/*     */       return;
/*     */     } 
/* 359 */     float dx = this.world.getPlayerPosX() - this.targetX;
/* 360 */     float dy = this.world.getPlayerPosY() - this.targetY;
/*     */     
/* 362 */     float radius = (float)Math.sqrt((dx * dx + dy * dy));
/*     */     
/* 364 */     if (radius >= this.minRadius && radius <= this.maxRadius) {
/* 365 */       this.canCast = true;
/*     */     }
/*     */   }
/*     */   
/*     */   private void castRod() {
/* 370 */     this.world.getServerConnection().sendCastFishing(this.targetX, this.targetY);
/* 371 */     this.stage = Stage.FISHING_CAST;
/* 372 */     playAnimation(-1L, "fish_cast", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void strikeSpear(long playerId, float x, float y, boolean send) {
/* 377 */     playAnimation(playerId, "spearfish_thrust", false);
/* 378 */     if (playerId == -1L)
/*     */     {
/* 380 */       if (send) {
/* 381 */         this.world.getServerConnection().sendStrikeFishingSpear(this.targetX, this.targetY);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private void playAnimation(long playerId, String animation, boolean looping) {
/* 387 */     if (playerId == -1L) {
/* 388 */       this.world.getPlayer().getPlayerBody().playAnimation(animation, looping, false);
/*     */     } else {
/*     */       
/* 391 */       FishingPlayer player = getPlayer(playerId);
/* 392 */       if (player != null && player.player != null) {
/* 393 */         player.player.playAnimation(animation, looping, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void strikeRod(boolean send) {
/* 399 */     if (send) {
/* 400 */       this.world.getServerConnection().sendStrikeFishing();
/*     */     }
/*     */   }
/*     */   
/*     */   public void fishBite(long playerId, byte fishType, long fishId) {
/* 405 */     if (playerId == -1L) {
/*     */       
/* 407 */       this.fishBiting = true;
/* 408 */       this.fishBiteTime = System.currentTimeMillis();
/* 409 */       this.fishId = fishId;
/* 410 */       playAnimation(playerId, "fish_hook", false);
/*     */     }
/*     */     else {
/*     */       
/* 414 */       FishingPlayer player = getPlayer(playerId);
/* 415 */       player.stage = Stage.FISHING_HOOKED;
/* 416 */       player.mode = Mode.FISHING;
/* 417 */       player.fishId = fishId;
/* 418 */       player.fishBiteTime = System.currentTimeMillis();
/* 419 */       playAnimation(playerId, "fish_reel", false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void fishMovedAway(long playerId) {
/* 425 */     if (playerId == -1L) {
/* 426 */       this.fishBiting = false;
/*     */     
/*     */     }
/* 429 */     else if (isActivePlayer(playerId)) {
/* 430 */       (getPlayer(playerId)).fishBiting = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rodCasted(long playerId, byte floatType, float castX, float castY) {
/* 436 */     FishingPlayer player = getPlayer(playerId);
/* 437 */     player.castX = castX;
/* 438 */     player.castY = castY;
/* 439 */     player.floatType = floatType;
/* 440 */     player.stage = Stage.FISHING_CAST;
/* 441 */     player.mode = Mode.FISHING;
/* 442 */     String mapping = FishingEnums.FloatType.fromInt(floatType).getModelName();
/* 443 */     player.floatModel = ModelResourceLoader.getModel(mapping);
/* 444 */     playAnimation(playerId, "fish_cast", false);
/*     */   }
/*     */ 
/*     */   
/*     */   private FishingPlayer getPlayer(long playerId) {
/* 449 */     if (this.players.containsKey(Long.valueOf(playerId))) {
/* 450 */       return this.players.get(Long.valueOf(playerId));
/*     */     }
/* 452 */     FishingPlayer player = new FishingPlayer();
/* 453 */     player.playerId = playerId;
/* 454 */     player.player = (PlayerCellRenderable)this.world.getServerConnection().getServerConnectionListener().findCreature(playerId);
/* 455 */     this.players.put(Long.valueOf(playerId), player);
/* 456 */     return player;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isActivePlayer(long playerId) {
/* 461 */     return this.players.containsKey(Long.valueOf(playerId));
/*     */   }
/*     */ 
/*     */   
/*     */   public void fishHooked(long playerId) {
/* 466 */     if (playerId == -1L) {
/*     */       
/* 468 */       this.stage = Stage.FISHING_HOOKED;
/* 469 */       playAnimation(playerId, "fish_hook", false);
/*     */     }
/*     */     else {
/*     */       
/* 473 */       (getPlayer(playerId)).stage = Stage.FISHING_HOOKED;
/* 474 */       (getPlayer(playerId)).mode = Mode.FISHING;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void stopFishing(long playerId, boolean send) {
/* 480 */     if (playerId == -1L) {
/*     */       
/* 482 */       if (send)
/* 483 */         this.world.getServerConnection().sendCancelFishing(this.mode); 
/* 484 */       setActive(false);
/*     */     }
/*     */     else {
/*     */       
/* 488 */       this.playersToRemove.add(Long.valueOf(playerId));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isActive() {
/* 494 */     return this.active;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setActive(boolean active) {
/* 499 */     this.active = active;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keyPressed(int keyCode, char keyChar) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keyTyped(char keyChar) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keyReleased(int keyCode, char keyChar) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mousePressed(int xMouse, int yMouse, int button, int clickCount) {
/* 526 */     if (!isActive()) {
/* 527 */       return false;
/*     */     }
/* 529 */     if (button == 0) {
/*     */       
/* 531 */       this.timeLMBClicked = System.currentTimeMillis();
/* 532 */       return false;
/*     */     } 
/* 534 */     if (button == 1)
/*     */     {
/* 536 */       if (this.stage == Stage.FISHING_START) {
/*     */         
/* 538 */         stopFishing(-1L, true);
/* 539 */         return true;
/*     */       } 
/*     */     }
/* 542 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseReleased(int xMouse, int yMouse, int button) {
/* 548 */     if (button == 0)
/*     */     {
/* 550 */       if (System.currentTimeMillis() - this.timeLMBClicked < 150L)
/*     */       {
/* 552 */         mouseClicked();
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void mouseClicked() {
/* 559 */     if (this.mode == Mode.SPEAR_FISHING) {
/*     */       
/* 561 */       strikeSpear(-1L, 0.0F, 0.0F, true);
/*     */     }
/* 563 */     else if (this.stage == Stage.FISHING_START) {
/*     */       
/* 565 */       if (this.canCast) {
/* 566 */         castRod();
/*     */       }
/* 568 */     } else if (this.stage == Stage.FISHING_CAST) {
/*     */       
/* 570 */       strikeRod(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseDragged(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseMoved(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseExited() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 600 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 605 */     this.targetModel = loadedModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean wantsFishingAnimation(CellRenderable cellRenderable) {
/* 610 */     Stage stage = null;
/* 611 */     if (cellRenderable instanceof PlayerBodyRenderable) {
/*     */       
/* 613 */       if (!isActive())
/* 614 */         return false; 
/* 615 */       stage = this.stage;
/*     */     }
/* 617 */     else if (cellRenderable instanceof PlayerCellRenderable) {
/*     */ 
/*     */       
/* 620 */       FishingPlayer player = this.players.get(Long.valueOf(cellRenderable.getId()));
/* 621 */       if (player != null)
/*     */       {
/* 623 */         stage = player.stage;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 628 */       return false;
/*     */     } 
/*     */     
/* 631 */     if (this.mode == Mode.FISHING || this.mode == Mode.SPEAR_FISHING)
/*     */     {
/*     */       
/* 634 */       return true;
/*     */     }
/*     */     
/* 637 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFishingAnimation(CellRenderable cellRenderable) {
/* 642 */     Stage stage = null;
/* 643 */     if (cellRenderable instanceof PlayerBodyRenderable && isActive()) {
/*     */       
/* 645 */       stage = this.stage;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 650 */       FishingPlayer player = this.players.get(Long.valueOf(cellRenderable.getId()));
/* 651 */       if (player != null)
/*     */       {
/* 653 */         stage = player.stage;
/*     */       }
/*     */     } 
/*     */     
/* 657 */     if (this.mode == Mode.SPEAR_FISHING)
/* 658 */       return "spearfish"; 
/* 659 */     if (this.mode == Mode.FISHING) {
/* 660 */       return "fish";
/*     */     }
/* 662 */     return "";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\FishingSystem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */