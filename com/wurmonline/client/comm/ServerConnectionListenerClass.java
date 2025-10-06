/*      */ package com.wurmonline.client.comm;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.game.Friend;
/*      */ import com.wurmonline.client.game.FriendsManager;
/*      */ import com.wurmonline.client.game.KingdomInfo;
/*      */ import com.wurmonline.client.game.SkillLogic;
/*      */ import com.wurmonline.client.game.SpellEffect;
/*      */ import com.wurmonline.client.game.Ticket;
/*      */ import com.wurmonline.client.game.TicketData;
/*      */ import com.wurmonline.client.game.TicketsManager;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.CreatureData;
/*      */ import com.wurmonline.client.renderer.FishingSystem;
/*      */ import com.wurmonline.client.renderer.GroundItemData;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.LinkProtection;
/*      */ import com.wurmonline.client.renderer.cell.MobileModelRenderable;
/*      */ import com.wurmonline.client.renderer.cell.MountItems;
/*      */ import com.wurmonline.client.renderer.cell.PlayerArmorEquipement;
/*      */ import com.wurmonline.client.renderer.cell.PlayerCellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.PlayerFace;
/*      */ import com.wurmonline.client.renderer.cell.WaystoneData;
/*      */ import com.wurmonline.client.renderer.effects.ArrowProjectile;
/*      */ import com.wurmonline.client.renderer.effects.CaptureTowers;
/*      */ import com.wurmonline.client.renderer.effects.CatapultProjectile;
/*      */ import com.wurmonline.client.renderer.effects.ChallangeDestructionEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*      */ import com.wurmonline.client.renderer.effects.DoomEffect;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.effects.FireEffect;
/*      */ import com.wurmonline.client.renderer.effects.FirePillarEffect;
/*      */ import com.wurmonline.client.renderer.effects.FireworksEffect;
/*      */ import com.wurmonline.client.renderer.effects.FungusTrap;
/*      */ import com.wurmonline.client.renderer.effects.GlobalWarningEffect;
/*      */ import com.wurmonline.client.renderer.effects.IcePillar;
/*      */ import com.wurmonline.client.renderer.effects.IndentationEffect;
/*      */ import com.wurmonline.client.renderer.effects.IslandEffect;
/*      */ import com.wurmonline.client.renderer.effects.ItemSpawnEffect;
/*      */ import com.wurmonline.client.renderer.effects.LavaBoulderProjectile;
/*      */ import com.wurmonline.client.renderer.effects.LightBeamEffect;
/*      */ import com.wurmonline.client.renderer.effects.LightningBoltEffect;
/*      */ import com.wurmonline.client.renderer.effects.MeteorEffect;
/*      */ import com.wurmonline.client.renderer.effects.ParticleProjectileEffect;
/*      */ import com.wurmonline.client.renderer.effects.PlateauEffect;
/*      */ import com.wurmonline.client.renderer.effects.ProjectileLandEffect;
/*      */ import com.wurmonline.client.renderer.effects.RavineEffect;
/*      */ import com.wurmonline.client.renderer.effects.RiftSpawnEffect;
/*      */ import com.wurmonline.client.renderer.effects.ShardOfIce;
/*      */ import com.wurmonline.client.renderer.effects.Tentacles;
/*      */ import com.wurmonline.client.renderer.effects.TextureGroundEffect;
/*      */ import com.wurmonline.client.renderer.effects.VolcanoEruptEffect;
/*      */ import com.wurmonline.client.renderer.effects.XmasLightsEffect;
/*      */ import com.wurmonline.client.renderer.gui.BmlWindowComponent;
/*      */ import com.wurmonline.client.renderer.gui.CreationFrame;
/*      */ import com.wurmonline.client.renderer.gui.CreationListItem;
/*      */ import com.wurmonline.client.renderer.gui.PlayerStateButtons;
/*      */ import com.wurmonline.client.renderer.gui.Recipe;
/*      */ import com.wurmonline.client.renderer.gui.RecipeListItem;
/*      */ import com.wurmonline.client.renderer.light.LightSource;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.structures.BridgeData;
/*      */ import com.wurmonline.client.renderer.structures.FenceData;
/*      */ import com.wurmonline.client.renderer.structures.HouseData;
/*      */ import com.wurmonline.client.renderer.structures.MineDoorData;
/*      */ import com.wurmonline.client.renderer.structures.StructureData;
/*      */ import com.wurmonline.client.renderer.structures.StructureTiles;
/*      */ import com.wurmonline.client.renderer.structures.WallData;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.sound.FixedSoundSource;
/*      */ import com.wurmonline.client.sound.SoundSource;
/*      */ import com.wurmonline.client.util.SecureStrings;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.constants.CommonConstantsUtility;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.constants.PlayerOnlineStatus;
/*      */ import com.wurmonline.shared.constants.StructureConstants;
/*      */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*      */ import com.wurmonline.shared.constants.StructureTypeEnum;
/*      */ import com.wurmonline.shared.constants.TicketGroup;
/*      */ import com.wurmonline.shared.util.MaterialUtilities;
/*      */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ServerConnectionListenerClass
/*      */ {
/*  112 */   private static final Logger logger = Logger.getLogger(ServerConnectionListenerClass.class.getName());
/*      */ 
/*      */   
/*  115 */   private static final String CLASS_NAME = ServerConnectionListenerClass.class.getName();
/*      */   
/*      */   private final WurmClientBase wurmClient;
/*      */   
/*      */   private final World world;
/*      */   
/*      */   private final InventoryMetaWindowManager inventoryManager;
/*      */   
/*  123 */   private final Map<Long, GroundItemCellRenderable> groundItems = new HashMap<>();
/*      */   
/*  125 */   private final Map<Long, CreatureCellRenderable> creatures = new HashMap<>();
/*      */   
/*  127 */   private final Map<Long, StructureData> structures = new HashMap<>();
/*      */   
/*  129 */   private final Map<Long, Effect> effects = new HashMap<>();
/*      */   
/*      */   private CarrierControllerPending pendingCarrierControl;
/*      */   
/*  133 */   private final ConcurrentHashMap<Long, CreatureAttachmentPending> pendingAttachments = new ConcurrentHashMap<>();
/*      */   
/*  135 */   private List<String> phobiaList = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long serverTimeAtLogin;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  150 */   private long oldProjectileId = -1L;
/*      */ 
/*      */   
/*      */   public ServerConnectionListenerClass(WurmClientBase aWurmClient, World aWorld) {
/*  154 */     this.world = aWorld;
/*  155 */     this.inventoryManager = this.world.getInventoryManager();
/*  156 */     this.wurmClient = aWurmClient;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loginResult(String message, String model, float x, float y, float h, float yRot, int layer, long wurmTimeSeconds, long serverTimeMillis, byte commandType, byte kingdomId, int counter, byte bloodKingdom, long bridgeId, float groundOffset, int worldSize) {
/*  166 */     this.world.getHud().textMessage(":Event", 1.0F, 1.0F, 1.0F, message);
/*  167 */     this.world.getPlayer().getPlayerBody().setPos(x, h, y);
/*  168 */     this.world.getPlayer().getPlayerBody().setLayer(layer);
/*  169 */     this.world.getPlayer().teleportTo(x, h, y, yRot, false, layer, true, commandType, true, counter);
/*  170 */     this.world.getCellRenderer().updatePos();
/*  171 */     this.world.getPlayer().getPlayerBody().setBodyModel(model);
/*  172 */     this.world.getPlayer().getPlayerBody().setKindgomId(kingdomId);
/*  173 */     this.world.getPlayer().getPlayerBody().setBloodKindgomId(bloodKingdom);
/*  174 */     this.world.getPlayer().setBridgeId(bridgeId);
/*  175 */     this.world.getPlayer().setGroundOffset((int)groundOffset, true, false);
/*  176 */     this.world.setWorldSize(worldSize);
/*  177 */     this.serverTimeAtLogin = serverTimeMillis;
/*  178 */     this.wurmClient.clearExpectedTicks();
/*      */     
/*  180 */     this.world.setInitialWurmTime(wurmTimeSeconds);
/*  181 */     this.pendingCarrierControl = null;
/*  182 */     this.pendingAttachments.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   void serverTime(long wurmTimeSeconds, long serverTimeMillis) {
/*  187 */     int expectedTicks = (int)((serverTimeMillis - this.serverTimeAtLogin) * 24L / 1000L);
/*  188 */     if (expectedTicks > 2880)
/*      */     {
/*  190 */       this.wurmClient.setExpectedTicks(expectedTicks);
/*      */     }
/*  192 */     this.world.setWurmTime(wurmTimeSeconds);
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearTextWindow(String window) {
/*  197 */     this.world.getHud().clearWindow(window);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openCloseWindow(byte openClose, short windowId, boolean blink) {
/*  202 */     if (openClose == 0) {
/*      */       
/*  204 */       this.world.getHud().setComponentVisible(windowId, true);
/*  205 */       if (blink) {
/*  206 */         this.world.getHud().addBlinkingWindow(windowId, 6);
/*      */       }
/*  208 */     } else if (openClose == 1) {
/*      */       
/*  210 */       this.world.getHud().setComponentVisible(windowId, false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void modifyQuickbarButton(byte openClose, ByteBuffer bb) {
/*  216 */     if (openClose == 6) {
/*      */       
/*  218 */       for (short i = 2001; i <= 2014; i = (short)(i + 1)) {
/*  219 */         this.world.getHud().toggleQuickbarBtn(i, true);
/*      */       }
/*  221 */     } else if (openClose == 5) {
/*      */       
/*  223 */       for (short i = 2001; i <= 2014; i = (short)(i + 1)) {
/*  224 */         this.world.getHud().toggleQuickbarBtn(i, false);
/*      */       }
/*      */     } else {
/*      */       
/*  228 */       short buttonId = bb.getShort();
/*  229 */       this.world.getHud().toggleQuickbarBtn(buttonId, (openClose == 4));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void textMessage(String title, float r, float g, float b, String message, byte onScreenType) {
/*  235 */     this.world.getHud().textMessage(title, r, g, b, message);
/*      */ 
/*      */     
/*  238 */     if (onScreenType != 0)
/*      */     {
/*  240 */       this.world.getHud().addOnscreenMessage(message, r, g, b, onScreenType);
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
/*      */   void textMessage(String title, List<MulticolorLineSegment> segments, byte onScreenType) {
/*  252 */     this.world.getHud().textMessage(title, segments);
/*      */ 
/*      */     
/*  255 */     if (onScreenType != 0) {
/*      */       
/*  257 */       StringBuilder message = new StringBuilder();
/*  258 */       for (MulticolorLineSegment segment : segments)
/*      */       {
/*  260 */         message.append(segment.getText());
/*      */       }
/*      */       
/*  263 */       this.world.getHud().addOnscreenMessage(message.toString(), 255.0F, 255.0F, 255.0F, onScreenType);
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
/*      */   
/*      */   void teleport(boolean local, float x, float y, float h, float yRot, int layer, int count, boolean disembark, byte commandType, int teleportCounter) {
/*  282 */     this.world.getPlayer().teleportTo(x, h, y, yRot, local, layer, disembark, commandType, false, teleportCounter);
/*  283 */     this.world.getCellRenderer().requestCleanup();
/*      */   }
/*      */ 
/*      */   
/*      */   void setSpeedModifier(float speed) {
/*  288 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */     {
/*  290 */       logger.entering(CLASS_NAME, "setSpeedModifier", new Object[] {
/*  291 */             Float.valueOf(speed)
/*      */           }); } 
/*  293 */     this.world.getPlayer().setSpeedModifier(speed);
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
/*      */   public void addTheCreature(long id, String modelName, String lName, String hoverText, byte materialId, float x, float y, float h, float rot, byte layer, boolean floating, byte type, boolean solid, int soundSourceID, byte kingdomId, byte bloodKingdom, byte rarity, long bridgeId, byte modtype) {
/*  328 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*  329 */       logger.entering(getClass().getName(), "addCreature");
/*      */     }
/*      */ 
/*      */     
/*  333 */     String modelnameToUse = checkForPhobiaModel(modelName);
/*      */     
/*  335 */     if (this.creatures.containsKey(Long.valueOf(id))) {
/*      */       
/*  337 */       CreatureCellRenderable creatureRenderable = this.creatures.get(Long.valueOf(id));
/*      */ 
/*      */       
/*  340 */       creatureRenderable.rename(lName, modelnameToUse, materialId);
/*  341 */       creatureRenderable.setHoverText(hoverText);
/*  342 */       creatureRenderable.setKingdomId(kingdomId);
/*  343 */       creatureRenderable.setBridgeId(bridgeId);
/*  344 */       if (creatureRenderable.getXPos() != x || creatureRenderable.getYPos() != y || creatureRenderable.getHPos() != h)
/*  345 */         creatureRenderable.setPosImmediately(x, y, h, false, false); 
/*  346 */       if (creatureRenderable.getLayer() != layer)
/*  347 */         creatureRenderable.setLayer(layer); 
/*  348 */       if (creatureRenderable.getRot() != -rot + 180.0F) {
/*  349 */         creatureRenderable.setRotImmediately(-rot + 180.0F);
/*      */       }
/*      */     } else {
/*      */       CreatureCellRenderable creatureRenderable;
/*  353 */       CreatureData creature = new CreatureData(id, modelnameToUse, lName, materialId, x, y, h, -rot + 180.0F, layer, floating, kingdomId, rarity, bloodKingdom, bridgeId, modtype);
/*      */ 
/*      */ 
/*      */       
/*  357 */       if (type == 1) {
/*      */         
/*  359 */         PlayerCellRenderable playerCellRenderable = new PlayerCellRenderable(this.world, creature, soundSourceID);
/*  360 */         playerCellRenderable.initialize();
/*      */       }
/*      */       else {
/*      */         
/*  364 */         creatureRenderable = new CreatureCellRenderable(this.world, creature);
/*  365 */         creatureRenderable.initialize();
/*  366 */         if (type == 2)
/*      */         {
/*  368 */           creatureRenderable.setItem(true);
/*      */         }
/*  370 */         creatureRenderable.setSolid(solid);
/*      */       } 
/*  372 */       creatureRenderable.setHoverText(hoverText);
/*  373 */       if (this.world.getPlayer().getCarrierCreature() != null && id == this.world.getPlayer().getCarrierCreature().getId())
/*      */       {
/*  375 */         this.world.getPlayer().replaceCarrierCreature(creatureRenderable);
/*      */       }
/*  377 */       this.world.getHud().getSelectBar().setNewSelectedIfKeepId((PickableUnit)creatureRenderable);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  388 */       this.creatures.put(Long.valueOf(creature.getId()), creatureRenderable);
/*  389 */       this.world.getCellRenderer().addRenderable((CellRenderable)creatureRenderable);
/*      */     } 
/*      */     
/*  392 */     if (this.pendingCarrierControl != null)
/*      */     {
/*  394 */       if (this.pendingCarrierControl.getCarrier() == id) {
/*      */         
/*  396 */         setVehicleController(this.pendingCarrierControl.getController(), this.pendingCarrierControl.getCarrier(), this.pendingCarrierControl
/*  397 */             .getxOffset(), this.pendingCarrierControl.getyOffset(), this.pendingCarrierControl.gethOffset(), this.pendingCarrierControl
/*  398 */             .getMaxDepth(), this.pendingCarrierControl.getMaxHeight(), this.pendingCarrierControl
/*  399 */             .getMaxHeightDiff(), this.pendingCarrierControl.getVehicleRotation(), this.pendingCarrierControl
/*  400 */             .getPlaceId());
/*  401 */         this.pendingCarrierControl = null;
/*      */       } 
/*      */     }
/*      */     
/*  405 */     if (this.pendingAttachments.size() > 0) {
/*  406 */       this.pendingAttachments.forEach((passenger, pending) -> {
/*      */             if (this.creatures.containsKey(Long.valueOf(pending.getCarrierId()))) {
/*      */               attachCreature(pending.getPassengerId(), pending.getCarrierId(), pending.getOffx(), pending.getOffy(), pending.getOffz(), pending.getPlaceId());
/*      */               this.pendingAttachments.remove(passenger);
/*      */             } 
/*      */           });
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveTheCreature(long id, float x, float y, byte rot) {
/*  438 */     moveCreature(id, x, y, -3000.0F, rot);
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
/*      */   void moveCreature(long id, float x, float y, float h, byte rot) {
/*  457 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/*  458 */     if (creature != null) {
/*      */ 
/*      */       
/*  461 */       float rotA = -(rot * 360.0F / 256.0F) + 180.0F;
/*  462 */       if (this.world.getPlayer().isCarrierController() && this.world.getPlayer().getCarrierCreature() == creature)
/*      */       {
/*  464 */         creature.move(0.0F, 0.0F, h, rotA);
/*      */       }
/*      */       else
/*      */       {
/*  468 */         creature.move(x, y, h, rotA);
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/*  474 */     else if (Options.logExtraErrors.value()) {
/*      */       
/*  476 */       System.out.println("Can't move creature " + id + " because it doesn't exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void deleteCreature(long id) {
/*  483 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/*  484 */     if (creature != null) {
/*      */       
/*  486 */       boolean didUpdateItem = this.world.getHud().getSelectBar().removeItem(creature.getId());
/*      */       
/*  488 */       if (!didUpdateItem)
/*      */       {
/*  490 */         if (creature.getCarrierCreature() != null)
/*      */         {
/*  492 */           this.world.getHud().getSelectBar().updateItem(creature.getCarrierCreature().getId());
/*      */         }
/*      */       }
/*      */       
/*  496 */       if ((creature.getCurrentAnimation() != null && creature.getCurrentAnimation().getName().equals("die")) || creature
/*  497 */         .hasDeathAnimationQueued()) {
/*  498 */         creature.setRemoveWhenDeadAnimIsDone(true);
/*      */       } else {
/*  500 */         this.world.getCellRenderer().removeRenderable((CellRenderable)creature, true);
/*  501 */       }  this.creatures.remove(Long.valueOf(id));
/*      */       
/*  503 */       if (creature instanceof PlayerCellRenderable)
/*      */       {
/*  505 */         ((PlayerCellRenderable)creature).clearTexture();
/*      */ 
/*      */       
/*      */       }
/*      */     
/*      */     }
/*  511 */     else if (Options.logExtraErrors.value()) {
/*      */       
/*  513 */       System.out.println("Can't delete creature " + id + " because it doesn't exist");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void playDeadThenReplaceWithCorpse(long creatureId, long corpseId, String modelName, String lName, String hoverText, byte materialId, float x, float y, float h, float rot, byte layer, String description, short iconId, float size, int cMod) {
/*  554 */     boolean addCorpseNow = false;
/*      */     
/*  556 */     float creatureRot = 0.0F;
/*  557 */     float creatureSize = size;
/*      */     
/*  559 */     String modelnameToUse = checkForPhobiaModel(modelName);
/*      */ 
/*      */     
/*  562 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(creatureId));
/*  563 */     long bridgeId = -10L;
/*  564 */     if (creature != null) {
/*      */ 
/*      */       
/*  567 */       boolean didUpdateItem = this.world.getHud().getSelectBar().removeItem(creature.getId());
/*      */ 
/*      */       
/*  570 */       if (!didUpdateItem)
/*      */       {
/*      */         
/*  573 */         if (creature.getCarrierCreature() != null)
/*      */         {
/*  575 */           this.world.getHud().getSelectBar().updateItem(creature.getCarrierCreature().getId());
/*      */         }
/*      */       }
/*      */       
/*  579 */       creatureRot = creature.getRot();
/*      */ 
/*      */       
/*  582 */       creatureSize = creature.getXScaleWithoutOffset();
/*      */       
/*  584 */       if (creature.getAnimation("die") != null) {
/*      */         
/*  586 */         creature.playAnimation("die", false, true);
/*  587 */         creature.setRemoveWhenDeadAnimIsDone(true);
/*      */       }
/*      */       else {
/*      */         
/*  591 */         this.world.getCellRenderer().removeRenderable((CellRenderable)creature, true);
/*  592 */         addCorpseNow = true;
/*      */       } 
/*  594 */       bridgeId = creature.getBridgeId();
/*  595 */       this.creatures.remove(Long.valueOf(creatureId));
/*      */     } 
/*      */ 
/*      */     
/*  599 */     GroundItemData item = new GroundItemData(corpseId, modelnameToUse, lName, hoverText, materialId, x, y, h, creatureRot, 1.0F, 1.0F, 1.0F, 0.0F, layer, description, iconId, creatureSize, (byte)0, bridgeId, (byte)0, -10L, cMod);
/*      */ 
/*      */     
/*  602 */     GroundItemCellRenderable groundItemRenderable = new GroundItemCellRenderable(item);
/*  603 */     groundItemRenderable.initialize();
/*      */     
/*  605 */     groundItemRenderable.touch();
/*      */     
/*  607 */     if (this.groundItems.containsKey(Long.valueOf(item.getId())))
/*      */     {
/*  609 */       removeItem(item.getId());
/*      */     }
/*  611 */     this.groundItems.put(Long.valueOf(item.getId()), groundItemRenderable);
/*      */     
/*  613 */     if (addCorpseNow) {
/*      */       
/*  615 */       this.world.getCellRenderer().addRenderable((CellRenderable)groundItemRenderable);
/*      */ 
/*      */     
/*      */     }
/*  619 */     else if (creature != null) {
/*      */       
/*  621 */       this.world.getCorpsesToAddLaterList().put(Long.valueOf(creature.getId()), groundItemRenderable);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void startMoving() {
/*  631 */     this.world.getPlayer().startMoving();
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
/*      */   void tileSomeStripFar(short width, short height, short[][] tileData, short xStart, short yStart, byte[][] types) {
/*  645 */     this.world.getDistantTerrainBuffer().tileStrip(xStart, yStart, width, height, tileData, types);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tileSomeStrip(short width, short height, int[][] tileData, short[][] waterHeights, short xStart, short yStart, byte[][] extra) {
/*  652 */     this.world.getNearTerrainBuffer().tileStrip(xStart, yStart, width, height, tileData, waterHeights, extra);
/*      */   }
/*      */ 
/*      */   
/*      */   void addAvailableActions(byte requestId, List<PlayerAction> actionList, String helpTopic) {
/*  657 */     this.world.getHud().popupReceived(requestId, actionList, helpTopic);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addAvailableSelectionBarActions(byte requestId, List<PlayerAction> actionList) {
/*  662 */     this.world.getHud().getSelectBar().addActions(requestId, actionList);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateSelectionbarActions(long id) {
/*  667 */     this.world.getHud().getSelectBar().updateItem(id);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSelectedItemForKeeping(long id) {
/*  672 */     this.world.getHud().getSelectBar().keepSelectedItem(id);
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
/*      */   void addItem(long id, String modelName, String lName, String hoverText, byte materialId, float x, float y, float h, float rot, byte layer, String description, short iconId, float scale, long bridgeId, byte rarity, byte placeable, long parent, int cMod) {
/*  709 */     String modelnameToUse = checkForPhobiaModel(modelName);
/*      */ 
/*      */     
/*  712 */     modelnameToUse = checkForSeasonMapping(modelnameToUse);
/*      */     
/*  714 */     modelnameToUse = checkIfShouldRemoveAnimatingFalling(modelnameToUse);
/*      */ 
/*      */ 
/*      */     
/*  718 */     GroundItemData item = new GroundItemData(id, modelnameToUse, lName, hoverText, materialId, x, y, h, -rot, 1.0F, 1.0F, 1.0F, 0.0F, layer, description, iconId, scale, rarity, bridgeId, placeable, parent, cMod);
/*      */ 
/*      */     
/*  721 */     GroundItemCellRenderable groundItemRenderable = new GroundItemCellRenderable(item);
/*  722 */     groundItemRenderable.initialize();
/*      */     
/*  724 */     groundItemRenderable.updateParent();
/*      */     
/*  726 */     if (this.groundItems.containsKey(Long.valueOf(item.getId())))
/*      */     {
/*  728 */       removeItem(item.getId());
/*      */     }
/*      */     
/*  731 */     this.world.getHud().getSelectBar().setNewSelectedIfKeepId((PickableUnit)groundItemRenderable);
/*  732 */     this.groundItems.put(Long.valueOf(item.getId()), groundItemRenderable);
/*  733 */     this.world.getCellRenderer().addRenderable((CellRenderable)groundItemRenderable);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addNewProjectile(long id, byte type, String modelName, String lName, byte materialId, Vector3f startingPosition, Vector3f startingVelocity, Vector3f endingPosition, float rotation, byte layer) {
/*  739 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/*  741 */       logger.log(Level.INFO, "New projectile type added: " + id + ", starting at: " + startingPosition.toString() + ", velocity of: " + startingVelocity
/*  742 */           .toString() + ", ending at: " + endingPosition.toString());
/*      */     }
/*      */     
/*  745 */     if (type == 2) {
/*      */       
/*  747 */       CatapultProjectile catapultProjectile = new CatapultProjectile(this.world, new SecureStrings(modelName), startingPosition, startingVelocity, endingPosition, rotation, layer);
/*      */       
/*  749 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)catapultProjectile);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addProjectile(long id, byte type, String modelName, String lName, byte materialId, float startX, float startY, float startH, float rot, byte layer, float endX, float endY, float endH, long sourceId, long targetId, float secondsInAir, float realSecondsInAir) {
/*  759 */     if (this.oldProjectileId == id) {
/*      */       
/*  761 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/*  763 */         logger.log(Level.WARNING, "Should not add same projectile twice.");
/*      */       }
/*      */       
/*  766 */       this.oldProjectileId = -1L;
/*      */       return;
/*      */     } 
/*  769 */     this.oldProjectileId = id;
/*      */     
/*  771 */     CellRenderable sourceCreature = null;
/*      */     
/*  773 */     if (sourceId == -1L) {
/*      */       
/*  775 */       PlayerBodyRenderable playerBodyRenderable = this.world.getPlayer().getPlayerBody();
/*      */ 
/*      */     
/*      */     }
/*  779 */     else if (this.creatures.containsKey(Long.valueOf(sourceId))) {
/*      */       
/*  781 */       sourceCreature = (CellRenderable)this.creatures.get(Long.valueOf(sourceId));
/*      */     }
/*  783 */     else if (this.groundItems.containsKey(Long.valueOf(sourceId))) {
/*      */       
/*  785 */       sourceCreature = (CellRenderable)this.groundItems.get(Long.valueOf(sourceId));
/*      */     } 
/*      */ 
/*      */     
/*  789 */     CellRenderable targetCreature = null;
/*  790 */     boolean isCreatuer = false;
/*  791 */     if (targetId == -1L) {
/*      */       
/*  793 */       PlayerBodyRenderable playerBodyRenderable = this.world.getPlayer().getPlayerBody();
/*  794 */       isCreatuer = true;
/*      */ 
/*      */     
/*      */     }
/*  798 */     else if (this.creatures.containsKey(Long.valueOf(targetId))) {
/*      */       
/*  800 */       targetCreature = (CellRenderable)this.creatures.get(Long.valueOf(targetId));
/*  801 */       isCreatuer = true;
/*      */     }
/*  803 */     else if (this.groundItems.containsKey(Long.valueOf(targetId))) {
/*      */       
/*  805 */       targetCreature = (CellRenderable)this.groundItems.get(Long.valueOf(targetId));
/*  806 */       isCreatuer = false;
/*      */     } 
/*      */ 
/*      */     
/*  810 */     if (type == 4) {
/*      */       
/*  812 */       if (targetCreature != null)
/*      */       {
/*  814 */         ShardOfIce shardOfIce = new ShardOfIce(this.world, new SecureStrings("model.spell.iceshard"), startX, startH, startY, rot, targetCreature, layer);
/*      */         
/*  816 */         this.world.getLightManager(layer).addLight((LightSource)shardOfIce);
/*  817 */         this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)shardOfIce);
/*      */ 
/*      */       
/*      */       }
/*  821 */       else if (Options.USE_DEV_DEBUG)
/*      */       {
/*  823 */         logger.warning("Can't find target creature " + targetId + " because it doesn't exist");
/*      */       }
/*      */     
/*      */     }
/*  827 */     else if (type == 1) {
/*      */       
/*  829 */       ArrowProjectile arrowProjectile = new ArrowProjectile(this.world, new SecureStrings(modelName), startX, startH, startY, rot, endX, endY, endH, targetCreature, targetId, layer, secondsInAir, isCreatuer, sourceCreature);
/*      */       
/*  831 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)arrowProjectile);
/*      */     }
/*  833 */     else if (type == 3) {
/*      */       
/*  835 */       LavaBoulderProjectile lavaBoulderProjectile = new LavaBoulderProjectile(this.world, new SecureStrings(modelName), startX, startY, startH, endX, endY, endH, secondsInAir, rot, layer);
/*      */       
/*  837 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)lavaBoulderProjectile);
/*      */     }
/*  839 */     else if (type == 2) {
/*      */       
/*  841 */       CatapultProjectile catapultProjectile = new CatapultProjectile(this.world, new SecureStrings(modelName), startX, startY, startH, endX, endY, endH, secondsInAir, realSecondsInAir, rot, layer, true, sourceCreature);
/*      */       
/*  843 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)catapultProjectile);
/*      */     }
/*  845 */     else if (type == 9) {
/*      */       
/*  847 */       CatapultProjectile catapultProjectile = new CatapultProjectile(this.world, new SecureStrings(modelName), startX, startY, startH, endX, endY, endH, secondsInAir, realSecondsInAir, rot, layer, false, sourceCreature);
/*      */       
/*  849 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)catapultProjectile);
/*      */     }
/*  851 */     else if (type == 6) {
/*      */       
/*  853 */       addPewProjectile(sourceCreature, targetCreature, startX, startY, startH, endX, endY, endH, layer, secondsInAir, new String[] { "acidBolt1", "acidTail1" });
/*      */     
/*      */     }
/*  856 */     else if (type == 7) {
/*      */       
/*  858 */       addPewProjectile(sourceCreature, targetCreature, startX, startY, startH, endX, endY, endH, layer, secondsInAir, new String[] { "fireBolt1", "fireTail1", "fireTail2" });
/*      */     
/*      */     }
/*  861 */     else if (type == 5) {
/*      */       
/*  863 */       addPewProjectile(sourceCreature, targetCreature, startX, startY, startH, endX, endY, endH, layer, secondsInAir, new String[] { "iceBolt1", "iceTail1" });
/*      */     
/*      */     }
/*  866 */     else if (type == 8) {
/*      */       
/*  868 */       addPewProjectile(sourceCreature, targetCreature, startX, startY, startH, endX, endY, endH, layer, secondsInAir, new String[] { "lightningBolt1", "lightningTail1" });
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  873 */       GroundItemData item = new GroundItemData(id, modelName, lName, "", materialId, startX, startY, startH, -rot, 1.0F, 1.0F, 1.0F, 0.0F, layer, "", (short)0, 1.0F, (byte)0, -10L, (byte)0, -10L, 0);
/*      */ 
/*      */       
/*  876 */       GroundItemCellRenderable groundItemRenderable = new GroundItemCellRenderable(item);
/*  877 */       groundItemRenderable.initialize();
/*      */       
/*  879 */       if (this.groundItems.containsKey(Long.valueOf(item.getId())))
/*      */       {
/*  881 */         removeItem(item.getId());
/*      */       }
/*  883 */       this.groundItems.put(Long.valueOf(item.getId()), groundItemRenderable);
/*  884 */       this.world.getCellRenderer().addRenderable((CellRenderable)groundItemRenderable);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addPewProjectile(CellRenderable sourceCreature, CellRenderable targetCreature, float startX, float startY, float startH, float endX, float endY, float endH, byte layer, float secondsInAir, String... customParticleNames) {
/*  892 */     ParticleProjectileEffect effect = new ParticleProjectileEffect(this.world, startX, startH, startY, endX, endY, endH, sourceCreature, targetCreature, layer, secondsInAir, customParticleNames);
/*      */     
/*  894 */     this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)effect);
/*      */     
/*  896 */     if (sourceCreature != null)
/*      */     {
/*  898 */       sourceCreature.playAnimation("shoot", false, false);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public CustomParticleEffect addGenericParticle(String effectName, float xPos, float yPos, float zPos, byte layer) {
/*  904 */     CustomParticleEffect particleEffect = new CustomParticleEffect(this.world, effectName, "");
/*  905 */     CustomParticleEffectInfo effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(effectName);
/*      */     
/*  907 */     if (effectInfo != null) {
/*      */       
/*  909 */       particleEffect.initialize(this.world, effectInfo, null, layer, 0.0F);
/*  910 */       particleEffect.setPosition(xPos, zPos, yPos);
/*      */       
/*  912 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)particleEffect);
/*      */       
/*  914 */       return particleEffect;
/*      */     } 
/*      */     
/*  917 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   void removeItem(long id) {
/*  922 */     GroundItemCellRenderable item = this.groundItems.get(Long.valueOf(id));
/*  923 */     if (item != null) {
/*      */       
/*  925 */       this.world.getCellRenderer().removeRenderable((CellRenderable)item, true);
/*  926 */       this.groundItems.remove(Long.valueOf(id));
/*      */       
/*  928 */       removeFromCorpsesToAddLaterListWithId(id);
/*      */ 
/*      */       
/*  931 */       this.world.getHud().getSelectBar().removeItem(id);
/*      */ 
/*      */     
/*      */     }
/*  935 */     else if (Options.logExtraErrors.value()) {
/*      */       
/*  937 */       System.out.println("Can't remove item " + id + " because it doesn't exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void removeFromCorpsesToAddLaterListWithId(long id) {
/*  944 */     Long itemToRemoveId = null;
/*      */     
/*  946 */     for (Map.Entry<Long, CellRenderable> it : (Iterable<Map.Entry<Long, CellRenderable>>)this.world.getCorpsesToAddLaterList().entrySet()) {
/*      */       
/*  948 */       CellRenderable corpse = it.getValue();
/*  949 */       if (corpse != null)
/*      */       {
/*  951 */         if (corpse.getId() == id) {
/*      */           
/*  953 */           itemToRemoveId = it.getKey();
/*      */           
/*      */           break;
/*      */         } 
/*      */       }
/*      */     } 
/*  959 */     if (itemToRemoveId != null)
/*      */     {
/*  961 */       this.world.getCorpsesToAddLaterList().remove(itemToRemoveId);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void tileSomeStripCave(short xStart, short yStart, short width, int[][] tiles, short height, short[][] waterHeights, byte[][] extra) {
/*  969 */     this.world.getCaveBuffer().tileStrip(xStart, yStart, width, height, tiles, waterHeights, extra);
/*      */   }
/*      */ 
/*      */   
/*      */   void setActionString(long creatureID, String actionString, short timeleft) {
/*  974 */     if (creatureID == -1L) {
/*      */       
/*  976 */       this.world.getHud().setAction(actionString, timeleft / 10.0F);
/*      */     }
/*      */     else {
/*      */       
/*  980 */       CreatureCellRenderable creature = this.creatures.get(Long.valueOf(creatureID));
/*  981 */       if (creature != null) {
/*      */         
/*  983 */         creature.setCalculateAnimationLoop(timeleft / 10.0F);
/*      */ 
/*      */         
/*  986 */         if (timeleft / 10.0F == 0.0F) {
/*      */           
/*  988 */           if (creature.getAnimationTarget() != null)
/*      */           {
/*  990 */             creature.getAnimationTarget().setCalculateAnimationLoop(0.0F);
/*      */           }
/*      */ 
/*      */           
/*  994 */           creature.setAnimationTarget(null);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void setUpdatePlayerKingdom(byte kingdomId) {
/* 1002 */     this.world.getPlayer().getPlayerBody().setKindgomId(kingdomId);
/*      */   }
/*      */ 
/*      */   
/*      */   void setTargetCreature(long creatureID) {
/* 1007 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(creatureID));
/* 1008 */     this.world.getHud().setTargetCreature(creatureID, creature);
/*      */     
/* 1010 */     if (creature != null) {
/*      */       
/* 1012 */       this.world.getPlayer().setHasTarget(true);
/*      */     }
/*      */     else {
/*      */       
/* 1016 */       this.world.getPlayer().setHasTarget(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setHasTarget(long creatureID, boolean hasTarget) {
/* 1022 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(creatureID));
/*      */     
/* 1024 */     if (creature != null)
/*      */     {
/* 1026 */       creature.setHasTarget(hasTarget);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void setCreatureDamage(long creatureID, float damage) {
/* 1032 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(creatureID));
/* 1033 */     if (creature != null) {
/*      */       
/* 1035 */       creature.setPercentHealth(damage);
/*      */ 
/*      */     
/*      */     }
/* 1039 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 1041 */       logger.warning("Can't set damage of creature " + creatureID + " because it doesn't exist");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setItemState(long itemId, short newStateId) {
/* 1065 */     GroundItemCellRenderable item = this.groundItems.get(Long.valueOf(itemId));
/* 1066 */     if (item != null) {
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
/* 1077 */     StructureData structure = this.structures.get(Long.valueOf(itemId));
/* 1078 */     if (structure != null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1086 */     if (Options.logExtraErrors.value())
/*      */     {
/* 1088 */       System.out.println("Can't update item state of item " + itemId + " to " + newStateId + " because it doesn't exist");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void resetMovement() {
/* 1097 */     this.world.getPlayer().resetMovement();
/*      */   }
/*      */ 
/*      */   
/*      */   void stopSoundEngine() {
/* 1102 */     this.world.getSoundEngine().stopPersonalSounds();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void checkIfStartSoundEngine() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addEffect(long id, short type, float x, float y, float h, int layer, String effectName, float timeout, float rotationOffset) {
/*      */     String name;
/*      */     CustomParticleEffect particleEffect;
/*      */     CustomParticleEffectInfo effectInfo;
/* 1118 */     if (this.groundItems.containsKey(Long.valueOf(id))) {
/*      */       
/* 1120 */       name = ((GroundItemCellRenderable)this.groundItems.get(Long.valueOf(id))).getHoverName();
/*      */     }
/*      */     else {
/*      */       
/* 1124 */       name = "";
/*      */     } 
/*      */     
/* 1127 */     switch (type) {
/*      */       
/*      */       case 0:
/* 1130 */         addEffect(id, (Effect)new FireEffect(this.world, name, x, y, h), layer);
/*      */         break;
/*      */       case 26:
/* 1133 */         addEffect(id, (Effect)new ProjectileLandEffect(this.world, x, y, h), layer);
/*      */         break;
/*      */       case 1:
/* 1136 */         addEffect(id, (Effect)new LightningBoltEffect(this.world, x, y, h), layer);
/*      */         break;
/*      */       case 2:
/* 1139 */         addEffect(id, (Effect)new LightBeamEffect(this.world, x, y, h, true), layer);
/*      */         break;
/*      */       case 3:
/* 1142 */         addEffect(id, (Effect)new LightBeamEffect(this.world, x, y, h, false), layer);
/*      */         break;
/*      */       case 4:
/* 1145 */         addEffect(id, (Effect)new XmasLightsEffect(this.world, x, y, h, true), layer);
/*      */         break;
/*      */       case 19:
/* 1148 */         addEffect(id, (Effect)new ItemSpawnEffect(this.world, x, y, h), layer);
/*      */         break;
/*      */       case 5:
/* 1151 */         addEffect(id, (Effect)new FireworksEffect(this.world, x, y, h, (short)5), layer);
/*      */         break;
/*      */       case 6:
/* 1154 */         addEffect(id, (Effect)new FireworksEffect(this.world, x, y, h, (short)6), layer);
/*      */         break;
/*      */       case 7:
/* 1157 */         addEffect(id, (Effect)new FireworksEffect(this.world, x, y, h, (short)7), layer);
/*      */         break;
/*      */       case 8:
/* 1160 */         addEffect(id, (Effect)new FireworksEffect(this.world, x, y, h, (short)8), layer);
/*      */         break;
/*      */       case 9:
/* 1163 */         addEffect(id, (Effect)new FireworksEffect(this.world, x, y, h, (short)9), layer);
/*      */         break;
/*      */       case 16:
/* 1166 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, 0, false, true, false), layer);
/*      */         break;
/*      */       case 17:
/* 1169 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, 0, false, true, false), layer);
/*      */         break;
/*      */       case 20:
/* 1172 */         addEffect(id, (Effect)new ChallangeDestructionEffect(this.world, 1), layer);
/*      */         break;
/*      */       case 21:
/* 1175 */         addEffect(id, (Effect)new ChallangeDestructionEffect(this.world, 2), layer);
/*      */         break;
/*      */       case 22:
/* 1178 */         addEffect(id, (Effect)new ChallangeDestructionEffect(this.world, 3), layer);
/*      */         break;
/*      */       case 23:
/* 1181 */         addEffect(id, (Effect)new ChallangeDestructionEffect(this.world, 4), layer);
/*      */         break;
/*      */       case 24:
/* 1184 */         addEffect(id, (Effect)new CaptureTowers(this.world, h, this.groundItems.get(Long.valueOf(id)), layer), layer);
/*      */         break;
/*      */       case 25:
/* 1187 */         addEffect(id, (Effect)new RiftSpawnEffect(this.world, x, y, h), layer);
/*      */         break;
/*      */       case 27:
/* 1190 */         particleEffect = new CustomParticleEffect(this.world, effectName, "genericEffect");
/* 1191 */         effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(effectName);
/*      */         
/* 1193 */         if (effectInfo != null) {
/*      */           
/* 1195 */           particleEffect.initialize(this.world, effectInfo, null, layer, rotationOffset);
/* 1196 */           particleEffect.setPosition(x, h, y);
/* 1197 */           particleEffect.setTimeout(timeout);
/* 1198 */           if (id > 0L && this.creatures.get(Long.valueOf(id)) != null) {
/* 1199 */             particleEffect.attachToRenderable((CellRenderable)this.creatures.get(Long.valueOf(id)));
/*      */           }
/* 1201 */           if (id > 0L) {
/* 1202 */             addEffect(id, (Effect)particleEffect, layer); break;
/*      */           } 
/* 1204 */           this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)particleEffect);
/*      */         } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addComplexEffect(long id, long target, short type, float x, float y, float h, int layer, float radiusMeters, float lengthMeters, int direction, byte kingdom, byte entityId) {
/* 1232 */     switch (type) {
/*      */       
/*      */       case 13:
/* 1235 */         addEffect(id, (Effect)new IndentationEffect(this.world, x, y, h, radiusMeters, entityId), layer);
/* 1236 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, entityId, true, true, true), layer);
/*      */         break;
/*      */       case 15:
/* 1239 */         addEffect(id, (Effect)new IslandEffect(this.world, x, y, radiusMeters, lengthMeters), layer);
/* 1240 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, entityId, true, false, true), layer);
/*      */         break;
/*      */       case 10:
/* 1243 */         addEffect(id, (Effect)new MeteorEffect(this.world, x, y, 1000.0F, x, y, h, layer, (int)lengthMeters, entityId), layer);
/*      */         break;
/*      */       case 12:
/* 1246 */         addEffect(id, (Effect)new VolcanoEruptEffect(this.world, x, y, (int)radiusMeters), layer);
/* 1247 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, entityId, true, true, true), layer);
/*      */         break;
/*      */       case 11:
/* 1250 */         addEffect(id, (Effect)new PlateauEffect(this.world, x, y, h, radiusMeters), layer);
/* 1251 */         addEffect(id, (Effect)new GlobalWarningEffect(this.world, x, y, h, entityId, true, false, true), layer);
/*      */         break;
/*      */       case 14:
/* 1254 */         addEffect(id, (Effect)new RavineEffect(this.world, x, y, direction, lengthMeters, entityId), layer);
/*      */         break;
/*      */       case 18:
/* 1257 */         addEffect(id, (Effect)new DoomEffect(this.world), layer);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addEffect(long id, Effect effect, int layer) {
/* 1273 */     effect.setLayer(layer);
/* 1274 */     this.world.getWorldRenderer().getEffectRenderer().addEffect(effect);
/* 1275 */     if (effect instanceof LightSource)
/*      */     {
/* 1277 */       this.world.getLightManager(effect.getLayer()).addLight((LightSource)effect);
/*      */     }
/*      */     
/* 1280 */     this.effects.put(Long.valueOf(id), effect);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeEffect(long id) {
/* 1285 */     Effect effect = this.effects.remove(Long.valueOf(id));
/*      */     
/* 1287 */     if (effect != null)
/*      */     {
/* 1289 */       effect.removed();
/*      */     }
/*      */     
/* 1292 */     this.world.getWorldRenderer().getEffectRenderer().removeEffect(effect);
/* 1293 */     if (effect instanceof LightSource)
/*      */     {
/* 1295 */       this.world.getLightManager(effect.getLayer()).removeLight((LightSource)effect);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void setStamina(float stamina, float damage) {
/* 1301 */     this.world.getPlayer().setStamina(stamina);
/* 1302 */     this.world.getPlayer().setDamage(damage);
/*      */   }
/*      */ 
/*      */   
/*      */   void setHunger(float hunger, byte nutrition) {
/* 1307 */     this.world.getPlayer().setHunger(hunger, nutrition);
/*      */   }
/*      */ 
/*      */   
/*      */   void setHunger(float hunger, byte nutrition, byte calories, byte carbs, byte fats, byte protein) {
/* 1312 */     this.world.getPlayer().setHunger(hunger, nutrition, calories, carbs, fats, protein);
/*      */   }
/*      */ 
/*      */   
/*      */   void setThirst(float thirst) {
/* 1317 */     this.world.getPlayer().setThirst(thirst);
/*      */   }
/*      */ 
/*      */   
/*      */   void setWeight(float weight) {
/* 1322 */     this.world.getPlayer().setWeight(weight);
/*      */   }
/*      */ 
/*      */   
/*      */   void setTimeleft(short timeleft) {
/* 1327 */     this.world.getHud().setTimeLeft(timeleft / 10.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addHouse(long id, String name, short xCenter, short yCenter, byte layer) {
/* 1332 */     HouseData houseData = new HouseData(id, name, xCenter, yCenter, layer);
/* 1333 */     addStructure(id, (StructureData)houseData);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addBridge(long id, String name, short xCenter, short yCenter, byte layer) {
/* 1340 */     BridgeData bridgeData = new BridgeData(id, name, xCenter, yCenter, layer);
/* 1341 */     addStructure(id, (StructureData)bridgeData);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addStructure(long id, StructureData structure) {
/* 1351 */     StructureData oldStructure = this.structures.get(Long.valueOf(id));
/* 1352 */     if (oldStructure != null) {
/*      */       
/* 1354 */       this.world.getCellRenderer().removeStructure(oldStructure);
/* 1355 */       if (Options.logExtraErrors.value())
/*      */       {
/* 1357 */         System.out.println("WARNING: StructureData " + id + " already existed.");
/*      */       }
/*      */     } 
/* 1360 */     this.structures.put(Long.valueOf(id), structure);
/* 1361 */     this.world.getCellRenderer().addStructure(structure);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeHouse(long id) {
/* 1366 */     removeStructure(id);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeStructure(long id) {
/* 1371 */     StructureData oldStructure = this.structures.remove(Long.valueOf(id));
/* 1372 */     if (oldStructure != null) {
/*      */       
/* 1374 */       oldStructure.remove();
/* 1375 */       this.world.getCellRenderer().removeStructure(oldStructure);
/* 1376 */       this.world.getCollisionManager().removeStructure(oldStructure);
/*      */       
/* 1378 */       StructureTiles.StructureTile[] structureTiles = this.world.getStructureTiles().removeStructure(id, (byte)oldStructure.getLayer());
/* 1379 */       if (oldStructure.getLayer() != 0)
/*      */       {
/* 1381 */         for (StructureTiles.StructureTile st : structureTiles)
/*      */         {
/* 1383 */           this.world.getCollisionManager().removeCaveCeiling(this.world.getCaveBuffer(), st.getX(), st.getY());
/*      */         
/*      */         }
/*      */       
/*      */       }
/*      */     }
/* 1389 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 1391 */       System.out.println("Failed to remove structure " + id + ", as it doesn't exist!");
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
/*      */   void buildMark(long id, short x, short y, byte layer) {
/* 1408 */     StructureData structure = this.structures.get(Long.valueOf(id));
/* 1409 */     if (structure != null) {
/*      */       
/* 1411 */       if (structure instanceof HouseData) {
/*      */ 
/*      */         
/* 1414 */         if (((HouseData)structure).toggleTile(x, y, layer)) {
/*      */ 
/*      */           
/* 1417 */           this.world.getStructureTiles().add(id, x, y, layer);
/* 1418 */           if (layer != 0) {
/* 1419 */             this.world.getCollisionManager().addCaveCeiling(this.world.getCaveBuffer(), x, y);
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/* 1424 */           this.world.getStructureTiles().remove(id, x, y, layer);
/* 1425 */           if (layer != 0) {
/* 1426 */             this.world.getCollisionManager().removeCaveCeiling(this.world.getCaveBuffer(), x, y);
/*      */           }
/*      */         } 
/* 1429 */       } else if (Options.logExtraErrors.value()) {
/*      */         
/* 1431 */         System.out.println("House " + id + " isnt a house. Can't mark tile");
/*      */       }
/*      */     
/* 1434 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 1436 */       System.out.println("House " + id + " doesn't exist! Can't mark tile");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addWall(long houseId, int x, int y, int heightOffset, byte dir, StructureTypeEnum type, String material, float r, float g, float b, float a, byte layer, String doorName, boolean overrideReverse) {
/* 1444 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 1445 */     if (structure != null) {
/*      */       
/* 1447 */       if (structure instanceof HouseData)
/*      */       {
/* 1449 */         ((HouseData)structure).addWall(x, y, heightOffset, dir, type, material, r, g, b, a, layer, doorName, overrideReverse);
/*      */       
/*      */       }
/* 1452 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 1454 */         System.out.println("House " + houseId + " isnt a house. Can't add wall");
/*      */       }
/*      */     
/* 1457 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 1459 */       System.out.println("House " + houseId + " doesn't exist! Can't add wall");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setWallOpen(long houseId, int x, int y, int heightOffset, byte dir, boolean open, byte layer, boolean canPass) {
/* 1466 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 1467 */     if (structure != null) {
/*      */       
/* 1469 */       if (structure instanceof HouseData)
/*      */       {
/* 1471 */         ((HouseData)structure).setWallOpen(x, y, heightOffset, layer, dir, open, canPass);
/*      */       }
/* 1473 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 1475 */         System.out.println("House " + houseId + " isn't a house!");
/*      */       }
/*      */     
/* 1478 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 1480 */       System.out.println("House " + houseId + " doesn't exist!");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setWallPassable(long houseId, int x, int y, int heightOffset, byte dir, boolean passable, byte layer) {
/* 1491 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 1492 */     if (structure != null) {
/*      */       
/* 1494 */       if (structure instanceof HouseData)
/*      */       {
/* 1496 */         ((HouseData)structure).setWallPassable(x, y, heightOffset, layer, dir, passable);
/*      */       }
/* 1498 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 1500 */         System.out.println("House " + houseId + " isn't a house!");
/*      */       }
/*      */     
/* 1503 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 1505 */       System.out.println("House " + houseId + " doesn't exist!");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void showHtml(String title, String content) {
/* 1512 */     GameCrashedException.warn("HTML display not supported.");
/*      */   }
/*      */ 
/*      */   
/*      */   void rename(int type, long id, String name) {
/* 1517 */     if (type == 0) {
/*      */       
/* 1519 */       StructureData structure = this.structures.get(Long.valueOf(id));
/* 1520 */       if (structure != null)
/*      */       {
/* 1522 */         if (structure instanceof HouseData)
/*      */         {
/* 1524 */           ((HouseData)structure).setName(name);
/*      */         }
/* 1526 */         else if (structure instanceof BridgeData)
/*      */         {
/* 1528 */           ((BridgeData)structure).setName(name);
/*      */ 
/*      */         
/*      */         }
/* 1532 */         else if (Options.logExtraErrors.value())
/*      */         {
/* 1534 */           logger.warning("Can't rename structure " + id + " because it isn't a house");
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/* 1540 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 1542 */         logger.warning("Can't rename structure " + id + " because it doesn't exist");
/*      */       }
/*      */     
/*      */     }
/* 1546 */     else if (type == 2) {
/*      */       
/* 1548 */       CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 1549 */       if (creature != null)
/*      */       {
/* 1551 */         creature.rename(name);
/*      */ 
/*      */       
/*      */       }
/* 1555 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 1557 */         logger.warning("Can't rename creature " + id + " because it doesn't exist");
/*      */       }
/*      */     
/*      */     }
/* 1561 */     else if (type == 1) {
/*      */       
/* 1563 */       GroundItemCellRenderable groundItem = this.groundItems.get(Long.valueOf(id));
/* 1564 */       if (groundItem != null)
/*      */       {
/* 1566 */         throw GameCrashedException.forFailure("Object rename on invalid item.");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1574 */       if (Options.logExtraErrors.value())
/*      */       {
/* 1576 */         System.out.println("Could not rename item " + id + " because it doesn't exist.");
/*      */       }
/*      */     }
/* 1579 */     else if (type == 3) {
/*      */       
/* 1581 */       this.world.getPlayer().getPlayerBody().setBodyModel(name);
/*      */     } 
/*      */     
/* 1584 */     this.world.getHud().getSelectBar().updateItem(id);
/*      */   }
/*      */ 
/*      */   
/*      */   void openTradeWindow(String opponent, boolean playerInitiated) {
/* 1589 */     this.world.getHud().openTradeWindow(opponent, playerInitiated);
/*      */   }
/*      */ 
/*      */   
/*      */   void closeTradeWindow() {
/* 1594 */     this.world.getHud().closeTradeWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   void setTradeAgree(boolean isAgree) {
/* 1599 */     this.world.getHud().setTradeAgree(isAgree);
/*      */   }
/*      */ 
/*      */   
/*      */   void tradeChanged(int changeId) {
/* 1604 */     this.world.getHud().tradeChanged(changeId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void renameItem(long id, String name, String modelName, byte materialId, String lDesc, short iconId, byte rarity) {
/* 1610 */     GroundItemCellRenderable groundItem = this.groundItems.get(Long.valueOf(id));
/*      */ 
/*      */ 
/*      */     
/* 1614 */     String modelnameToUse = checkForPhobiaModel(modelName);
/*      */ 
/*      */     
/* 1617 */     modelnameToUse = checkForSeasonMapping(modelnameToUse);
/*      */     
/* 1619 */     if (groundItem != null) {
/*      */       
/* 1621 */       groundItem.rename(name, modelnameToUse, materialId, lDesc, iconId, rarity);
/*      */       
/* 1623 */       this.world.getHud().getSelectBar().updateItem(id);
/*      */     }
/*      */     else {
/*      */       
/* 1627 */       CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 1628 */       if (creature != null) {
/*      */         
/* 1630 */         creature.rename(name, modelnameToUse, materialId);
/*      */ 
/*      */       
/*      */       }
/* 1634 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 1636 */         System.out.println("Cannot rename item " + id + " because it doesn't exist.");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void changeModelName(long id, String modelName) {
/* 1644 */     GroundItemCellRenderable groundItem = this.groundItems.get(Long.valueOf(id));
/*      */ 
/*      */ 
/*      */     
/* 1648 */     String modelnameToUse = checkForPhobiaModel(modelName);
/*      */ 
/*      */     
/* 1651 */     modelnameToUse = checkForSeasonMapping(modelnameToUse);
/*      */     
/* 1653 */     if (groundItem != null) {
/*      */       
/* 1655 */       groundItem.changeModelName(modelnameToUse);
/*      */     }
/*      */     else {
/*      */       
/* 1659 */       CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 1660 */       if (creature != null) {
/*      */         
/* 1662 */         creature.changeModelName(modelnameToUse);
/*      */ 
/*      */       
/*      */       }
/* 1666 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 1668 */         System.out.println("Cannot change model name on " + id + " because it doesn't exist.");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addFence(int x, int y, int heightOffset, byte dir, StructureConstantsEnum type, float r, float g, float b, float a, byte layer, String name) {
/* 1677 */     long id = Tiles.getFenceId(x, y, heightOffset, layer, dir);
/* 1678 */     FenceData fence = new FenceData(id, x, y, heightOffset, dir, type, false, layer, name);
/*      */     
/* 1680 */     fence.initialize();
/* 1681 */     fence.setColor(r, g, b, a);
/* 1682 */     addStructure(id, (StructureData)fence);
/* 1683 */     this.world.getCollisionManager().addStructure(fence);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void removeFence(int x, int y, int heightOffset, byte dir, byte layer) {
/* 1689 */     long id = Tiles.getFenceId(x, y, heightOffset, layer, dir);
/* 1690 */     removeStructure(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void openWall(int x, int y, int heightOffset, byte dir, boolean open, boolean mayPass, byte layer) {
/* 1699 */     long id = Tiles.getFenceId(x, y, heightOffset, layer, dir);
/*      */     
/* 1701 */     StructureData structure = this.structures.get(Long.valueOf(id));
/* 1702 */     if (structure == null) {
/*      */       
/* 1704 */       if (Options.logExtraErrors.value())
/*      */       {
/* 1706 */         System.out.println("Failed to open fence " + id + " because it doesn't exist.");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/* 1711 */     WallData fence = (WallData)structure;
/* 1712 */     fence.setOpen(open);
/* 1713 */     fence.setMayPass(open);
/* 1714 */     this.world.getCollisionManager().setMayPass(fence, open);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void openFence(int x, int y, int heightOffset, byte dir, boolean open, boolean changePassable, boolean mayPass, byte layer) {
/* 1720 */     long id = Tiles.getFenceId(x, y, heightOffset, layer, dir);
/*      */     
/* 1722 */     StructureData structure = this.structures.get(Long.valueOf(id));
/* 1723 */     if (structure == null) {
/*      */       
/* 1725 */       if (Options.logExtraErrors.value())
/*      */       {
/* 1727 */         System.out.println("Failed to open fence " + id + " because it doesn't exist.");
/*      */       }
/*      */       return;
/*      */     } 
/* 1731 */     FenceData fence = (FenceData)structure;
/*      */     
/* 1733 */     fence.setOpen(open);
/* 1734 */     if (changePassable) {
/*      */       
/* 1736 */       fence.setMayPass(mayPass);
/* 1737 */       this.world.getCollisionManager().setMayPass(fence, mayPass);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addMineDoor(int x, int y, byte doorType) {
/* 1759 */     long id = Tiles.getTileId(x, y, 0);
/*      */     
/* 1761 */     MineDoorData door = new MineDoorData(id, x, y, doorType);
/* 1762 */     addStructure(id, (StructureData)door);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeMineDoor(int x, int y) {
/* 1767 */     long id = Tiles.getTileId(x, y, 0);
/*      */     
/* 1769 */     removeStructure(id);
/*      */   }
/*      */ 
/*      */   
/*      */   void openMineDoor(int x, int y) {
/* 1774 */     long id = Tiles.getTileId(x, y, 0);
/*      */     
/* 1776 */     StructureData data = this.structures.get(Long.valueOf(id));
/* 1777 */     if (data instanceof MineDoorData) {
/*      */       
/* 1779 */       MineDoorData door = (MineDoorData)data;
/* 1780 */       door.setOpen(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void closeMineDoor(int x, int y) {
/* 1786 */     long id = Tiles.getTileId(x, y, 0);
/*      */     
/* 1788 */     StructureData data = this.structures.get(Long.valueOf(id));
/* 1789 */     if (data instanceof MineDoorData) {
/*      */       
/* 1791 */       MineDoorData door = (MineDoorData)data;
/* 1792 */       door.setOpen(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void playSound(String soundName, float x, float y, float h, float pitch, float volume, float prio, boolean isPersonal) {
/* 1799 */     if (this.world.getPlaySoundFromServer())
/*      */     {
/* 1801 */       this.world.getSoundEngine().play(soundName, (SoundSource)new FixedSoundSource(x, y, h), volume, prio, pitch, isPersonal, false);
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
/*      */   
/*      */   void playMusic(String soundName, float x, float y, float h, float pitch, float volume, float prio) {
/* 1820 */     this.world.getSoundEngine().playMusic(soundName, (SoundSource)this.world.getPlayer().getPos(), volume, prio, pitch);
/*      */   }
/*      */ 
/*      */   
/*      */   void setStatusString(String status) {
/* 1825 */     this.world.getHud().setStatusString(status);
/*      */   }
/*      */ 
/*      */   
/*      */   void joinGroup(String group, String name, long id) {
/* 1830 */     this.world.getHud().addCreature(group, name, id);
/*      */   }
/*      */ 
/*      */   
/*      */   void partGroup(String group, String name) {
/* 1835 */     this.world.getHud().removeCreature(group, name);
/*      */   }
/*      */ 
/*      */   
/*      */   void setCreatureAttitude(long id, int attitude) {
/* 1840 */     this.world.getHud().setCreatureAttitude(id, attitude);
/* 1841 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 1842 */     if (creature != null) {
/*      */       
/* 1844 */       creature.setAttitude(attitude);
/*      */ 
/*      */     
/*      */     }
/* 1848 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 1850 */       logger.warning("Can't set attitude of creature " + id + " because it doesn't exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void addToAchievementList(int achievement, String name, String description, byte type, long timeAchieved, int counter) {
/* 1858 */     this.world.getHud().addAchievementToList(name, description, type, timeAchieved, counter);
/*      */     
/* 1860 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 1862 */       System.out.println("Adding achievement to list " + name + "(" + achievement + ") " + description + " type:" + type + " counter=" + counter);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void addAchievement(boolean isNew, boolean isPlaySoundOnUpdate, int achievement, String name, String description, byte type, long timeAchieved, int counter) {
/* 1871 */     if (isNew) {
/*      */       
/* 1873 */       this.world.getHud().addNewAchievement(name, type);
/* 1874 */       addToAchievementList(achievement, name, description, type, timeAchieved, counter);
/* 1875 */       this.world.getSoundEngine().playMusic("sound.achievement", (SoundSource)this.world.getPlayer().getPos(), 1.0F, 1.0F, 1.0F);
/*      */     }
/*      */     else {
/*      */       
/* 1879 */       if (isPlaySoundOnUpdate) {
/*      */         
/* 1881 */         this.world.getHud().addNewAchievement(name, type);
/* 1882 */         this.world.getSoundEngine().playMusic("sound.achievement.update", (SoundSource)this.world.getPlayer().getPos(), 1.0F, 1.0F, 1.0F);
/*      */       } 
/*      */       
/* 1885 */       this.world.getHud().updateAchievementToList(name, counter);
/*      */     } 
/*      */     
/* 1888 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 1890 */       System.out.println("Achievement " + name + "(" + achievement + ") " + description + " type:" + type + " counter=" + counter);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   final void addJournalTier(byte tierId, String tierName, String tierHover, boolean completed) {
/* 1897 */     this.world.getHud().addJournalTier(tierId, tierName, tierHover, completed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   final void addJournalAchievement(byte tierId, int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/* 1903 */     this.world.getHud().addJournalAchievement(tierId, achievementId, achievementName, achievementHover, completed, completionPercent);
/*      */   }
/*      */ 
/*      */   
/*      */   final void updateJournalTier(byte tierId, String tierHover, boolean completed) {
/* 1908 */     this.world.getHud().updateJournalTier(tierId, tierHover, completed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   final void updateJournalAchievement(int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/* 1914 */     this.world.getHud().updateJournalAchievement(achievementId, achievementName, achievementHover, completed, completionPercent);
/*      */   }
/*      */ 
/*      */   
/*      */   final void addJournalTutorial(byte parentId, byte tutorialId, String name) {
/* 1919 */     this.world.getHud().addJournalTutorial(parentId, tutorialId, name);
/*      */   }
/*      */ 
/*      */   
/*      */   final void addToKingdomList(byte id, String name, String suffix) {
/* 1924 */     String resultSuffix = suffix;
/*      */ 
/*      */     
/* 1927 */     if (suffix.indexOf('.') != -1)
/*      */     {
/* 1929 */       resultSuffix = suffix.substring(0, suffix.indexOf('.'));
/*      */     }
/*      */     
/* 1932 */     KingdomInfo kingdomInfo = new KingdomInfo(id, name, resultSuffix);
/* 1933 */     this.world.getKingdomList().put(Byte.valueOf(id), kingdomInfo);
/*      */     
/* 1935 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 1937 */       System.out.println("Adding kingdom to list Id: " + id + " Name: " + name + " Suffix: " + resultSuffix);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setWeather(float cloudiness, float fog, float rain, float windRot, float windPower, float temp) {
/* 1944 */     this.world.getWeather().setWeather(cloudiness, fog, rain, windRot, windPower, temp);
/* 1945 */     this.world.getPlayer().setWindSpeed(windRot, windPower);
/*      */     
/* 1947 */     this.world.getSoundEngine().signalWeatherChange(rain, windPower);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void reconnect() {
/* 1955 */     this.world.clear();
/* 1956 */     this.groundItems.clear();
/* 1957 */     this.creatures.clear();
/* 1958 */     this.structures.clear();
/*      */     
/* 1960 */     ColladaAnimationHandler.getInstance().clearToUpdateQueue();
/*      */     
/* 1962 */     this.world.getHud().reconnected();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1967 */     this.world.initializeGlobalPickingModels();
/*      */   }
/*      */ 
/*      */   
/*      */   void setClimbing(boolean climbing) {
/* 1972 */     this.world.getPlayer().setClimbing(climbing);
/*      */   }
/*      */ 
/*      */   
/*      */   void setStunned(boolean stunned) {
/* 1977 */     (this.world.getHud()).fightWindow.toggleStunned(stunned);
/*      */   }
/*      */ 
/*      */   
/*      */   void setToggle(int toggle, int value) {
/* 1982 */     this.world.getHud().setToggle(toggle, value);
/*      */   }
/*      */ 
/*      */   
/*      */   void toggleArcheryMode(int value) {
/* 1987 */     (this.world.getHud()).fightWindow.toggleRanged.setRangedValue(value);
/*      */   }
/*      */ 
/*      */   
/*      */   void setDead(boolean isDead) {
/* 1992 */     this.world.getPlayer().setDead(isDead);
/*      */   }
/*      */ 
/*      */   
/*      */   void setCreatureLayer(long id, int layer) {
/* 1997 */     if (id == -1L) {
/*      */       
/* 1999 */       this.world.getPlayer().changeLayer(layer);
/*      */     }
/*      */     else {
/*      */       
/* 2003 */       CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 2004 */       if (creature != null) {
/*      */         
/* 2006 */         creature.setLayer(layer);
/* 2007 */         for (CreatureCellRenderable cr : this.creatures.values())
/*      */         {
/* 2009 */           if (cr.getCarrierCreature() == creature) {
/* 2010 */             cr.setLayer(layer);
/*      */           }
/*      */         }
/*      */       
/*      */       }
/* 2015 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 2017 */         logger.warning("Can't set layer of creature " + id + " because it doesn't exist");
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void toggleClientFeature(int type, int value) {
/* 2038 */     switch (type) {
/*      */       
/*      */       case 0:
/* 2041 */         this.world.getHud().setCompassQl(value);
/*      */         return;
/*      */       case 1:
/* 2044 */         if (value != 0) {
/*      */           
/* 2046 */           this.world.getPlayer().setUsingBinoculars(true);
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 2051 */           this.world.getPlayer().setUsingBinoculars(false);
/*      */         } 
/*      */         return;
/*      */       case 2:
/* 2055 */         this.world.getHud().setToolbeltQl(value);
/*      */         return;
/*      */     } 
/* 2058 */     System.out.println("Don't know how to toggle " + type + ".. Ignoring");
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
/*      */   public void attachEffect(long wurmId, byte effectType, byte data0, byte data1, byte data2, byte data3) {
/*      */     CellRenderable renderable;
/* 2096 */     if (wurmId == -1L) {
/*      */       
/* 2098 */       PlayerBodyRenderable playerBodyRenderable = this.world.getPlayer().getPlayerBody();
/*      */     }
/*      */     else {
/*      */       
/* 2102 */       renderable = (CellRenderable)this.creatures.get(Long.valueOf(wurmId));
/* 2103 */       if (renderable == null) {
/* 2104 */         renderable = (CellRenderable)this.groundItems.get(Long.valueOf(wurmId));
/*      */       }
/*      */     } 
/* 2107 */     if (renderable == null) {
/*      */       
/* 2109 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */       {
/* 2111 */         logger.warning("Can't find renderable " + wurmId + ", so I can't attach effect " + 
/* 2112 */             CommonConstantsUtility.getEffectDescription((short)effectType) + " to it.");
/*      */       }
/* 2114 */       if (Options.logExtraErrors.value())
/*      */       {
/* 2116 */         System.out.println("Can't add effect to " + wurmId + " because it doesn't exist.");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/* 2121 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*      */       String dataFieldsDescription;
/*      */       
/* 2124 */       switch (effectType) {
/*      */         
/*      */         case 0:
/* 2127 */           dataFieldsDescription = " Colour RGB " + (data0 & 0xFF) + '.' + (data1 & 0xFF) + '.' + (data2 & 0xFF);
/*      */           break;
/*      */         case 1:
/* 2130 */           dataFieldsDescription = " Radius is " + (data0 & 0xFF);
/*      */           break;
/*      */         case 2:
/* 2133 */           dataFieldsDescription = " Alpha = " + (data0 & 0xFF) + ", type: " + (data1 & 0xFF);
/*      */           break;
/*      */         case 3:
/* 2136 */           dataFieldsDescription = " Colour RGB " + (data0 & 0xFF) + '.' + (data1 & 0xFF) + '.' + (data2 & 0xFF);
/*      */           break;
/*      */         case 4:
/* 2139 */           dataFieldsDescription = " Radius is " + (data0 & 0xFF);
/*      */           break;
/*      */         default:
/* 2142 */           dataFieldsDescription = "";
/*      */           break;
/*      */       } 
/*      */       
/* 2146 */       if (renderable instanceof PlayerBodyRenderable) {
/*      */         
/* 2148 */         logger.finer("Attaching " + CommonConstantsUtility.getAttachEffectDescription((short)effectType) + dataFieldsDescription + " to PlayerBodyRenderable: " + renderable
/* 2149 */             .getHoverName());
/*      */       }
/* 2151 */       else if (renderable instanceof GroundItemCellRenderable) {
/*      */         
/* 2153 */         logger.finer("Attaching " + CommonConstantsUtility.getAttachEffectDescription((short)effectType) + dataFieldsDescription + " to GroundItemCellRenderable: " + renderable
/* 2154 */             .getHoverName());
/*      */       }
/* 2156 */       else if (renderable instanceof CreatureCellRenderable) {
/*      */         
/* 2158 */         logger.finer("Attaching " + CommonConstantsUtility.getAttachEffectDescription((short)effectType) + dataFieldsDescription + " to CreatureCellRenderable: " + renderable
/* 2159 */             .getHoverName());
/*      */       } 
/*      */     } 
/*      */     
/* 2163 */     renderable.addEffect(effectType, data0, data1, data2, data3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unattachEffect(long wurmId, byte effectType) {
/* 2172 */     CellRenderable renderable = null;
/* 2173 */     if (wurmId == -1L) {
/*      */       
/* 2175 */       PlayerBodyRenderable playerBodyRenderable = this.world.getPlayer().getPlayerBody();
/*      */     }
/*      */     else {
/*      */       
/* 2179 */       renderable = (CellRenderable)this.creatures.get(Long.valueOf(wurmId));
/* 2180 */       if (renderable == null) {
/* 2181 */         renderable = (CellRenderable)this.groundItems.get(Long.valueOf(wurmId));
/*      */       }
/*      */     } 
/* 2184 */     if (renderable == null) {
/*      */       
/* 2186 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */       {
/* 2188 */         logger.warning("Can't find renderable " + wurmId + ", so I can't remove effect " + 
/* 2189 */             CommonConstantsUtility.getAttachEffectDescription((short)effectType) + " from it.");
/*      */       }
/* 2191 */       if (Options.logExtraErrors.value())
/*      */       {
/* 2193 */         System.out.println("Can't remove effect from " + wurmId + " because it doesn't exist.");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/* 2198 */     renderable.removeEffect(effectType);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setEquipment(long wurmId, int slot, String model, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/* 2205 */     String modelNameToUse = model;
/*      */     
/* 2207 */     if (modelNameToUse != null)
/*      */     {
/* 2209 */       modelNameToUse = checkForPhobiaModel(modelNameToUse);
/*      */     }
/*      */     
/* 2212 */     if (wurmId == -1L) {
/*      */       
/* 2214 */       this.world.getPlayer().getPlayerBody().setEquipment(slot, modelNameToUse, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 2219 */       PlayerCellRenderable renderable = (PlayerCellRenderable)this.creatures.get(Long.valueOf(wurmId));
/* 2220 */       if (renderable != null) {
/*      */         
/* 2222 */         renderable.setEquipmentSlot(slot, modelNameToUse, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 2227 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 2229 */         logger.warning("Can't set equipment of creature " + wurmId + " because it doesn't exist");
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
/*      */   void setDamageState(long wurmId, byte damage) {
/* 2241 */     if (this.structures.containsKey(Long.valueOf(wurmId))) {
/*      */       
/* 2243 */       StructureData sd = this.structures.get(Long.valueOf(wurmId));
/* 2244 */       sd.setDamageState(damage);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setDamageState(long houseId, long wallId, byte damage) {
/* 2253 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 2254 */     if (structure != null) {
/*      */       
/* 2256 */       if (structure instanceof HouseData)
/*      */       {
/* 2258 */         ((HouseData)structure).setDamageState(wallId, damage);
/*      */       }
/* 2260 */       else if (structure instanceof BridgeData)
/*      */       {
/* 2262 */         ((BridgeData)structure).setDamageState(wallId, damage);
/*      */       }
/* 2264 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 2266 */         logger.warning("Can't set damage to wall as it's structure " + houseId + " isn't a house");
/*      */       }
/*      */     
/* 2269 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 2271 */       logger.warning("Can't set damage to wall as it's structure " + houseId + " doesn't exist");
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
/*      */   void useItem(long wurmId, String model, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/* 2283 */     useItem(wurmId, model, (byte)0, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void useItem(long wurmId, String model, byte rarity, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/* 2289 */     if (wurmId == -1L) {
/*      */       
/* 2291 */       this.world.getPlayer().getPlayerBody().setEquippedTool(model, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 2296 */       PlayerCellRenderable renderable = (PlayerCellRenderable)this.creatures.get(Long.valueOf(wurmId));
/*      */ 
/*      */       
/* 2299 */       if (renderable != null) {
/*      */         
/* 2301 */         renderable.setEquippedTool(model, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 2306 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 2308 */         logger.warning("Can't use item with creature " + wurmId + " because it doesn't exist");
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
/*      */   void repaint(long id, float r, float g, float b, float a, int paintType) {
/* 2321 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 2322 */     GroundItemCellRenderable groundItem = this.groundItems.get(Long.valueOf(id));
/* 2323 */     if (creature != null) {
/*      */       
/* 2325 */       creature.setPaint(r, g, b, a, paintType);
/*      */     }
/* 2327 */     else if (groundItem != null) {
/*      */       
/* 2329 */       groundItem.setPaint(r, g, b, a, paintType);
/*      */ 
/*      */     
/*      */     }
/* 2333 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2335 */       logger.warning("Can't (re)paint creature " + id + " because it doesn't exist");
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
/*      */   void resize(long id, float xScale, float hScale, float yScale) {
/* 2348 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 2349 */     if (creature != null) {
/*      */       
/* 2351 */       creature.setScale(xScale, hScale, yScale);
/*      */ 
/*      */     
/*      */     }
/* 2355 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2357 */       logger.warning("Can't resize creature " + id + " because it doesn't exist");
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
/*      */   void setRarity(long id, byte rarity) {
/* 2369 */     if (id == -10L)
/*      */     {
/* 2371 */       this.world.getPlayer().getPlayerBody().setRarity(rarity);
/*      */     }
/* 2373 */     CreatureCellRenderable creature = this.creatures.get(Long.valueOf(id));
/* 2374 */     if (creature != null) {
/*      */       
/* 2376 */       creature.setRarity(rarity);
/*      */ 
/*      */     
/*      */     }
/* 2380 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2382 */       logger.warning("Can't resize creature " + id + " because it doesn't exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBridgeId(long wurmId, long bridgeId) {
/* 2388 */     if (wurmId != -1L) {
/*      */       
/* 2390 */       CreatureCellRenderable movingObject = this.creatures.get(Long.valueOf(wurmId));
/* 2391 */       if (movingObject != null)
/*      */       {
/* 2393 */         movingObject.setBridgeId(bridgeId);
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/* 2398 */       this.world.getPlayer().setBridgeId(bridgeId, false);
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
/*      */   public void attachCreature(long passenger, long carrier, float xOffset, float yOffset, float hOffset, byte placeId) {
/* 2410 */     CreatureCellRenderable carrierCreature = this.creatures.get(Long.valueOf(carrier));
/* 2411 */     if (carrier > 0L && carrierCreature == null) {
/*      */ 
/*      */       
/* 2414 */       if (!this.pendingAttachments.containsKey(Long.valueOf(passenger))) {
/* 2415 */         this.pendingAttachments.put(Long.valueOf(passenger), new CreatureAttachmentPending(passenger, carrier, xOffset, yOffset, hOffset, placeId));
/*      */       }
/*      */       
/* 2418 */       if (passenger == -1L)
/*      */       {
/* 2420 */         this.world.getPlayer().setAwaitingAttachment(true);
/*      */       }
/*      */       return;
/*      */     } 
/* 2424 */     if (passenger == -1L && carrierCreature != null) {
/*      */       
/* 2426 */       this.world.getPlayer().attachTo(carrierCreature, xOffset, yOffset, hOffset, placeId);
/*      */     }
/* 2428 */     else if (carrierCreature != null || carrier < 0L) {
/*      */       
/* 2430 */       CreatureCellRenderable passengerCreature = this.creatures.get(Long.valueOf(passenger));
/* 2431 */       if (passengerCreature != null) {
/*      */         
/* 2433 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 2435 */           logger.finer("Attaching " + passengerCreature + " [" + passenger + "] to " + carrierCreature + " [" + carrier + "]+!");
/*      */         }
/*      */         
/* 2438 */         passengerCreature.attachTo(carrierCreature, xOffset, yOffset, hOffset, placeId);
/*      */       }
/*      */       else {
/*      */         
/* 2442 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */         {
/* 2444 */           logger.warning("can't attach unknown passenger " + passenger + " to carrier " + carrierCreature + " [" + carrier + "]");
/*      */         }
/*      */         
/* 2447 */         if (Options.logExtraErrors.value())
/*      */         {
/* 2449 */           if (passenger != -1L) {
/* 2450 */             System.out.println("Cannot add passenger " + passenger + " because it doesn't exist.");
/*      */           }
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/* 2456 */       CreatureCellRenderable passengerCreature = this.creatures.get(Long.valueOf(passenger));
/* 2457 */       if (passengerCreature != null)
/* 2458 */         passengerCreature.attachTo(null, xOffset, yOffset, hOffset, placeId); 
/* 2459 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */       {
/* 2461 */         logger.warning("Can't attach passenger to unknown carrier " + carrier);
/*      */       }
/* 2463 */       if (Options.logExtraErrors.value())
/*      */       {
/* 2465 */         System.out.println("Cannot set passenger on " + carrier + " because it doesn't exist.");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setVehicleController(long controller, long carrier, float xOffset, float yOffset, float hOffset, float maxDepth, float maxHeight, float maxHeightDiff, float vehicleRotation, byte placeId) {
/* 2498 */     CreatureCellRenderable carrierCreature = this.creatures.get(Long.valueOf(carrier));
/* 2499 */     if (controller == -1L) {
/*      */       
/* 2501 */       if (carrierCreature != null)
/*      */       {
/* 2503 */         this.world.getPlayer().setController(carrierCreature, xOffset, yOffset, hOffset, maxDepth, maxHeight, maxHeightDiff, vehicleRotation, placeId);
/*      */         
/* 2505 */         this.world.getPlayer().startMoving();
/*      */       }
/* 2507 */       else if (carrier == -1L)
/*      */       {
/* 2509 */         this.world.getPlayer().unsetController(xOffset, yOffset, hOffset);
/*      */       }
/*      */       else
/*      */       {
/* 2513 */         this.pendingCarrierControl = new CarrierControllerPending(controller, carrier, xOffset, yOffset, hOffset, maxDepth, maxHeight, maxHeightDiff, vehicleRotation, placeId);
/*      */         
/* 2515 */         this.world.getPlayer().setAwaitingControllerCreature(true);
/*      */       }
/*      */     
/* 2518 */     } else if (carrierCreature != null) {
/*      */       
/* 2520 */       CreatureCellRenderable controllerCreature = this.creatures.get(Long.valueOf(controller));
/* 2521 */       if (controllerCreature != null)
/*      */       {
/* 2523 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 2525 */           logger.finer("Attaching " + controllerCreature + " [" + controller + "] to " + carrierCreature + " [" + carrier + "]+!");
/*      */         }
/*      */         
/* 2528 */         controllerCreature.attachTo(carrierCreature, xOffset, yOffset, hOffset, placeId);
/*      */       }
/*      */       else
/*      */       {
/* 2532 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*      */         {
/* 2534 */           logger.warning("can't attach unknown controller " + controller + " to carrier " + carrierCreature + " [" + carrier + "]");
/*      */         }
/*      */         
/* 2537 */         if (Options.logExtraErrors.value())
/*      */         {
/* 2539 */           System.out.println("Cannot add controller " + controller + " because it doesn't exist.");
/*      */         }
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 2545 */       this.pendingCarrierControl = new CarrierControllerPending(controller, carrier, xOffset, yOffset, hOffset, maxDepth, maxHeight, maxHeightDiff, vehicleRotation, placeId);
/*      */       
/* 2547 */       this.world.getPlayer().setAwaitingControllerCreature(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void setWater(int tilex, int tiley, int layer, int waterHeight) {
/* 2553 */     this.world.getNearTerrainBuffer().putWaterHeight(tilex, tiley, (short)waterHeight);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playAnimation(long id, String animationName, boolean looping, boolean freeze) {
/* 2564 */     if (id == -1L) {
/*      */       
/* 2566 */       this.world.getPlayer().getPlayerBody().playAnimation(animationName, looping, freeze);
/*      */     }
/*      */     else {
/*      */       
/* 2570 */       CellRenderable animationTarget = (CellRenderable)this.creatures.get(Long.valueOf(id));
/*      */       
/* 2572 */       if (animationTarget == null)
/*      */       {
/* 2574 */         animationTarget = (CellRenderable)this.groundItems.get(Long.valueOf(id));
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 2579 */       if (animationTarget != null) {
/*      */         
/* 2581 */         animationTarget.playAnimation(animationName, looping, freeze);
/*      */ 
/*      */       
/*      */       }
/* 2585 */       else if (Options.logExtraErrors.value()) {
/*      */         
/* 2587 */         logger.warning("Cannot play animation for " + id + " because it doesn't exist.");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void playAnimationWithTargetItem(long id, String animationName, boolean looping, boolean freeze, long targetItemId) {
/* 2596 */     float actionTimerLength = 0.0F;
/*      */ 
/*      */     
/* 2599 */     playAnimation(id, animationName, looping, freeze);
/*      */ 
/*      */     
/* 2602 */     CellRenderable animationTarget = (CellRenderable)this.groundItems.get(Long.valueOf(targetItemId));
/*      */ 
/*      */     
/* 2605 */     if (animationTarget == null)
/*      */     {
/* 2607 */       animationTarget = (CellRenderable)this.creatures.get(Long.valueOf(targetItemId));
/*      */     }
/*      */ 
/*      */     
/* 2611 */     if (animationTarget != null) {
/*      */ 
/*      */       
/* 2614 */       if (animationTarget instanceof PlayerCellRenderable) {
/*      */         return;
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 2620 */       if (id == -1L) {
/*      */         
/* 2622 */         this.world.getPlayer().getPlayerBody().setAnimationTarget(animationTarget);
/* 2623 */         actionTimerLength = this.world.getPlayer().getPlayerBody().getActionTimerLength();
/*      */       }
/*      */       else {
/*      */         
/* 2627 */         CellRenderable creature = (CellRenderable)this.creatures.get(Long.valueOf(id));
/* 2628 */         if (creature != null) {
/*      */           
/* 2630 */           creature.setAnimationTarget(animationTarget);
/* 2631 */           actionTimerLength = creature.getActionTimerLength();
/*      */         } 
/*      */       } 
/*      */       
/* 2635 */       animationTarget.playAnimation(animationName, looping, freeze);
/* 2636 */       animationTarget.setCalculateAnimationLoop(actionTimerLength);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStance(long creature, byte stance) {
/* 2642 */     if (creature == -1L) {
/*      */       
/* 2644 */       this.world.getPlayer().setCurrentFightStance(stance);
/*      */     }
/*      */     else {
/*      */       
/* 2648 */       CreatureCellRenderable targetCreature = this.creatures.get(Long.valueOf(creature));
/* 2649 */       if (targetCreature != null)
/*      */       {
/* 2651 */         targetCreature.setCurrentFightStance(stance);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void setGroundOffset(int offset, boolean immediately) {
/* 2658 */     this.world.getPlayer().setGroundOffset(offset, immediately, true);
/*      */   }
/*      */ 
/*      */   
/*      */   void setWindImpact(byte windImpact) {
/* 2663 */     this.world.getPlayer().setWindImpact(windImpact);
/*      */   }
/*      */ 
/*      */   
/*      */   void setMountSpeed(short mountSpeed) {
/* 2668 */     this.world.getPlayer().setMountSpeed(mountSpeed);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNewFace(long target, long newFace) {
/* 2673 */     if (target < 0L) {
/*      */       
/* 2675 */       PlayerFace playerFace = new PlayerFace();
/* 2676 */       playerFace.loadFace(newFace, this.world.getPlayer().getPlayerBody().isMale(), this.world.getPlayer().getPlayerBody()
/* 2677 */           .getBloodKingdomId());
/* 2678 */       this.world.getPlayer().getPlayerBody().setFace(playerFace);
/*      */     }
/*      */     else {
/*      */       
/* 2682 */       CreatureCellRenderable targetCreature = this.creatures.get(Long.valueOf(target));
/*      */       
/* 2684 */       if (targetCreature != null)
/*      */       {
/* 2686 */         if (targetCreature instanceof PlayerCellRenderable) {
/*      */           PlayerFace playerFace;
/* 2688 */           PlayerCellRenderable playerCell = (PlayerCellRenderable)targetCreature;
/*      */ 
/*      */           
/* 2691 */           if (playerCell.getFace() != null) {
/*      */             
/* 2693 */             playerFace = playerCell.getFace();
/*      */           }
/*      */           else {
/*      */             
/* 2697 */             playerFace = new PlayerFace();
/*      */           } 
/*      */           
/* 2700 */           playerFace.loadFace(newFace, playerCell.isMale(), playerCell.getBloodKingdomId());
/* 2701 */           playerCell.setFace(playerFace);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void openPortalMap() {
/* 2711 */     this.world.getHud().addPortalWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   void setCurrentServerInformation(boolean isEpic, int cluster, String serverName) {
/* 2716 */     this.world.setServerInformation(cluster, isEpic, serverName);
/* 2717 */     this.world.getHud().getWorldMap().setStartingArea(cluster, serverName);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addMapAnnotations(long id, byte type, String serverName, int positionX, int positionY, String annotationName, byte iconId) {
/* 2723 */     this.world.getHud().getWorldMap().addAnnotation(id, type, serverName, positionX, positionY, annotationName, iconId);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeMapAnnotations(long id, byte type, String serverName) {
/* 2728 */     this.world.getHud().getWorldMap().removeAnnotation(id, type, serverName);
/*      */   }
/*      */ 
/*      */   
/*      */   void clearMapAnnotationsByType(byte type) {
/* 2733 */     this.world.getHud().getWorldMap().clearAnnotationByType(type);
/*      */   }
/*      */ 
/*      */   
/*      */   boolean hasValreiMapCreatureWithId(long id) {
/* 2738 */     return this.world.getHud().getValreiMap().hasCreatureWithId(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addValreiMapCreatureEntity(long id, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 2745 */     this.world.getHud().getValreiMap().addCreatureEntity(id, hexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleName, numberOfCollectibles, numberOfSourceTokens, timeToNextMove, targetHexId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addValreiMapDemiGodEntity(long id, String demiGodName, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 2754 */     this.world.getHud().getValreiMap().addDemiGodEntity(id, demiGodName, hexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleName, numberOfCollectibles, numberOfSourceTokens, timeToNextMove, targetHexId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addValreiMapCustomDeityEntity(long id, String demiGodName, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 2762 */     this.world.getHud().getValreiMap().addCustomDeityEntity(id, demiGodName, hexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleName, numberOfCollectibles, numberOfSourceTokens, timeToNextMove, targetHexId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addValreiCollectibleEntityToHex(int hexId, String collectibleName, String locationDescription) {
/* 2768 */     this.world.getHud().getValreiMap().addCollectibleEntityToHex(hexId, collectibleName, locationDescription);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addValreiSourceTokenEntityToHex(int hexId, String collectibleName, String locationDescription) {
/* 2773 */     this.world.getHud().getValreiMap().addSourceTokenEntityToHex(hexId, locationDescription);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateValreiMapCreatureEntity(long id, int moveToHexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 2781 */     this.world.getHud().getValreiMap().updateCreatureEntity(id, moveToHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulDep, soulStr, collectibleName, numberOfCollectibles, numberOfSourceTokens, timeToNextMove, targetHexId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void updateValreMapCreatureTimeToMove(long id, long timeToNextMove) {
/* 2787 */     this.world.getHud().getValreiMap().updateCreatureTimeToMove(id, timeToNextMove);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateValreiFightList(long[] fightIds, String[] fightTitles) {
/* 2792 */     this.world.getHud().getValreiFightListWindow().updateFights(fightIds, fightTitles);
/*      */   }
/*      */ 
/*      */   
/*      */   void openValreiFightWindow(long fighter1, String fighterName1, long fighter2, String fighterName2, short[] actionIds, ByteBuffer[] actions) {
/* 2797 */     this.world.getHud().openValreiFight(fighter1, fighterName1, fighter2, fighterName2, actionIds, actions);
/*      */   }
/*      */ 
/*      */   
/*      */   void cancelPlacingItem() {
/* 2802 */     this.world.getWorldRenderer().cancelPlacingItem();
/*      */   }
/*      */ 
/*      */   
/*      */   public void startPlacingItem(long id, String name, String model, byte material, float scale, byte rarity) {
/* 2807 */     this.world.getWorldRenderer().startPlacingItem(id, name, model, material, scale, rarity);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void startFishing(FishingSystem.Mode type, float minRadius, float maxRadius, byte rodType, byte rodMaterial, byte reelType, byte reelMaterial, byte floatType, byte baitType, boolean auto) {
/* 2813 */     this.world.getWorldRenderer().getFishing().startFishing(type, minRadius, maxRadius, rodType, rodMaterial, reelType, reelMaterial, floatType, baitType, auto);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFishBiting(long playerId, boolean hooked, byte fishType, long fishId) {
/* 2819 */     if (hooked) {
/* 2820 */       this.world.getWorldRenderer().getFishing().fishBite(playerId, fishType, fishId);
/*      */     } else {
/* 2822 */       this.world.getWorldRenderer().getFishing().fishMovedAway(playerId);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFishCasted(long playerId, byte floatType, float posX, float posY) {
/* 2828 */     this.world.getWorldRenderer().getFishing().rodCasted(playerId, floatType, posX, posY);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFishHooked(long playerId) {
/* 2833 */     this.world.getWorldRenderer().getFishing().fishHooked(playerId);
/*      */   }
/*      */ 
/*      */   
/*      */   public void cancelFishing(long playerId) {
/* 2838 */     this.world.getWorldRenderer().getFishing().stopFishing(playerId, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showFishStrike() {
/* 2843 */     this.world.getWorldRenderer().getFishing().strikeRod(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showSpearStrike(long playerId, float posX, float posY) {
/* 2848 */     this.world.getWorldRenderer().getFishing().strikeSpear(playerId, posX, posY, false);
/*      */   }
/*      */ 
/*      */   
/*      */   void setIsUnfinishedViewForCreationWindow(boolean isUnfinishedView) {
/* 2853 */     this.world.getHud().getCreationWindow().setIsUnfinishedView(isUnfinishedView);
/*      */   }
/*      */ 
/*      */   
/*      */   void clearItemListsForCreationWindow() {
/* 2858 */     this.world.getHud().getCreationWindow().clearItemLists();
/*      */   }
/*      */ 
/*      */   
/*      */   void setCurrentCategoryForCreationWindow(String categoryName) {
/* 2863 */     this.world.getHud().getCreationWindow().setCurrentCategory(categoryName);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addCreationGroundItem(String name, long id, float quality, float damage, float weight, short iconId, CreationFrame.ItemType itemType) {
/* 2869 */     this.world.getHud().getCreationWindow().addCreationGroundItem(name, id, quality, damage, weight, iconId, itemType);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void replaceCreationGroundItem(long replaceWithId, String name, long id, float quality, float damage, float weight, short iconId, CreationFrame.ItemType itemType) {
/* 2875 */     this.world.getHud().getCreationWindow()
/* 2876 */       .replaceCreationGroundItem(replaceWithId, name, id, quality, damage, weight, iconId, itemType);
/*      */   }
/*      */ 
/*      */   
/*      */   void setActionResult(boolean isFail) {
/* 2881 */     this.world.getHud().getCreationWindow().setActionResult(isFail);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateCreationGroundItem(long id, float ql, float weight, float damage) {
/* 2886 */     this.world.getHud().getCreationWindow().updateCreationGroundItem(id, ql, weight, damage);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeCreationGroundItem(long id) {
/* 2891 */     this.world.getHud().getCreationWindow().removeCreationGroundItem(id);
/*      */   }
/*      */ 
/*      */   
/*      */   void addCreationCategoryLists(Map<Short, CreationListItem> categoryList, short numberofItems) {
/* 2896 */     this.world.getHud().getCreationListWindow().addCategoryCreationLists(categoryList, numberofItems);
/*      */   }
/*      */ 
/*      */   
/*      */   void addItemToCreationList(CreationListItem item) {
/* 2901 */     this.world.getHud().getCreationListWindow().addItemToCreationList(item);
/*      */   }
/*      */ 
/*      */   
/*      */   void addCreationItem(String itemName, short procent, short actionId, short iconId) {
/* 2906 */     this.world.getHud().getCreationWindow().AddCreationItem(itemName, procent, actionId, iconId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void sortCreationItemList() {
/* 2917 */     this.world.getHud().getCreationWindow().sortCreationItemList();
/*      */   }
/*      */ 
/*      */   
/*      */   void requestStructureCreationList(long fenceId) {
/* 2922 */     this.world.getHud().getCreationWindow().requestStructureCreationList(fenceId);
/*      */   }
/*      */ 
/*      */   
/*      */   void addPlonk(short id) {
/* 2927 */     this.world.getHud().addPlonk(id);
/*      */   }
/*      */ 
/*      */   
/*      */   void setMapPermissionsAnnotations(boolean haveVillagePermission, boolean haveAlliancePermission) {
/* 2932 */     this.world.getHud().getWorldMap().setPermissions(haveVillagePermission, haveAlliancePermission);
/* 2933 */     this.world.getHud().getWorldMap().openContextMenu();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addLookingForVillageItem(int id, String villageName, String description, String creator, boolean isOnline) {
/* 2939 */     this.world.getHud().getLookingForVillageWindow().addItem(id, villageName, description, creator, isOnline);
/*      */   }
/*      */ 
/*      */   
/*      */   void setRotation(long itemId, float rotation) {
/* 2944 */     GroundItemCellRenderable groundItem = this.groundItems.get(Long.valueOf(itemId));
/* 2945 */     if (groundItem != null) {
/*      */       
/* 2947 */       groundItem.setRotation(rotation);
/*      */ 
/*      */     
/*      */     }
/* 2951 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2953 */       logger.warning("Can't rotate " + itemId + " because it doesn't exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setAvailableServer(byte direction, boolean avail) {
/* 2960 */     if (direction == 0) {
/* 2961 */       this.world.getPlayer().setNorthServerAvailable(avail);
/* 2962 */     } else if (direction == 4) {
/* 2963 */       this.world.getPlayer().setSouthServerAvailable(avail);
/* 2964 */     } else if (direction == 6) {
/* 2965 */       this.world.getPlayer().setWestServerAvailable(avail);
/* 2966 */     } else if (direction == 2) {
/* 2967 */       this.world.getPlayer().setEastServerAvailable(avail);
/*      */     } 
/*      */   }
/*      */   
/*      */   void addFightMove(short move, String moveName) {
/* 2972 */     (this.world.getHud()).fightWindow.addMove(move, moveName);
/*      */   }
/*      */ 
/*      */   
/*      */   void toggleShield(boolean on) {
/* 2977 */     (this.world.getHud()).fightWindow.toggleShield(on);
/*      */   }
/*      */ 
/*      */   
/*      */   void setFightStyle(byte style) {
/* 2982 */     (this.world.getHud()).fightWindow.setHitMode(style);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addSpellEffect(long id, String lName, byte type, byte effectType, byte influence, int duration, float power) {
/* 2988 */     if (this.world.getPlayer().getSpelleffectSet().containsSpellEffect(id)) {
/*      */       
/* 2990 */       SpellEffect spellEffect = this.world.getPlayer().getSpelleffectSet().getSpellEffect(id);
/* 2991 */       spellEffect.updateEffect(id, lName, type, effectType, influence, duration, power);
/*      */     }
/*      */     else {
/*      */       
/* 2995 */       SpellEffect spelleffect = new SpellEffect(id, lName, type, effectType, influence, duration, power);
/* 2996 */       this.world.getPlayer().getSpelleffectSet().addSpellEffect(spelleffect);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void addStatusEffect(long id, int typeId, int duration, String name) {
/* 3002 */     this.world.getHud().getStatusEffectComponent().addStatusEffect(id, typeId, duration, name);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeStatusEffect(long id) {
/* 3007 */     this.world.getHud().getStatusEffectComponent().removeStatusEffect(id);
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
/*      */   void addTileEffect(int tilex, int tiley, int layer, byte type, boolean loop, int floorLevel, int heightOffset) {
/*      */     Tentacles tentacles;
/* 3021 */     if (this.world.getCellRenderer().findCell((tilex * 4), (tiley * 4), layer).getEffect(tilex, tiley) != null)
/*      */     {
/* 3023 */       removeTileEffect(tilex, tiley, layer);
/*      */     }
/*      */     
/* 3026 */     Effect eff = null;
/* 3027 */     if (type == 35) {
/*      */       
/* 3029 */       FirePillarEffect firePillarEffect = new FirePillarEffect(this.world, tilex, tiley, layer, 100, loop, heightOffset);
/*      */     }
/* 3031 */     else if (type == 36) {
/*      */       
/* 3033 */       IcePillar icePillar = new IcePillar(this.world, tilex, tiley, layer);
/*      */     }
/* 3035 */     else if (type == 37) {
/*      */       
/* 3037 */       FungusTrap fungusTrap = new FungusTrap(this.world, tilex, tiley, layer, heightOffset);
/*      */     }
/* 3039 */     else if (type == 51) {
/*      */       
/* 3041 */       TextureGroundEffect textureGroundEffect = new TextureGroundEffect(this.world, tilex, tiley, layer, Tiles.Tile.TILE_LAVA.id);
/*      */     }
/* 3043 */     else if (type == 53) {
/*      */       
/* 3045 */       TextureGroundEffect textureGroundEffect = new TextureGroundEffect(this.world, tilex, tiley, layer, Tiles.Tile.TILE_SNOW.id);
/*      */     }
/* 3047 */     else if (type == 34) {
/*      */       
/* 3049 */       tentacles = new Tentacles(this.world, tilex, tiley, layer);
/*      */     } 
/*      */     
/* 3052 */     if (tentacles != null) {
/*      */       
/* 3054 */       if (tentacles instanceof LightSource)
/*      */       {
/* 3056 */         this.world.getLightManager(layer).addLight((LightSource)tentacles);
/*      */       }
/*      */       
/* 3059 */       this.world.getCellRenderer().findCell((tilex * 4), (tiley * 4), layer)
/* 3060 */         .setEffect(tilex, tiley, (Effect)tentacles);
/* 3061 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)tentacles);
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
/*      */   void removeTileEffect(int tilex, int tiley, int layer) {
/* 3075 */     Effect effect = this.world.getCellRenderer().findCell((tilex * 4), (tiley * 4), layer).getEffect(tilex, tiley);
/*      */     
/* 3077 */     if (effect instanceof FirePillarEffect) {
/*      */       
/* 3079 */       FirePillarEffect firePillarEffect = (FirePillarEffect)effect;
/* 3080 */       firePillarEffect.setLooping(false);
/*      */     }
/* 3082 */     else if (effect instanceof TextureGroundEffect) {
/*      */       
/* 3084 */       TextureGroundEffect textureGroundEffect = (TextureGroundEffect)effect;
/* 3085 */       textureGroundEffect.stopEffect();
/*      */     }
/* 3087 */     else if (effect instanceof IcePillar) {
/*      */       
/* 3089 */       IcePillar icepillar = (IcePillar)effect;
/* 3090 */       icepillar.removeIcePillar();
/*      */     }
/* 3092 */     else if (effect instanceof FungusTrap) {
/*      */       
/* 3094 */       FungusTrap fungusTrap = (FungusTrap)effect;
/* 3095 */       fungusTrap.remove();
/*      */     }
/* 3097 */     else if (effect instanceof Tentacles) {
/*      */       
/* 3099 */       Tentacles tentacles = (Tentacles)effect;
/* 3100 */       tentacles.remove();
/*      */     } 
/*      */     
/* 3103 */     if (effect != null)
/*      */     {
/* 3105 */       if (effect instanceof LightSource)
/*      */       {
/* 3107 */         this.world.getLightManager(layer).removeLight((LightSource)effect);
/*      */       }
/*      */     }
/*      */     
/* 3111 */     this.world.getCellRenderer().findCell((tilex * 4), (tiley * 4), layer).removeEffect(tilex, tiley);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeSpellEffect(long id) {
/* 3116 */     this.world.getPlayer().getSpelleffectSet().removeSpellEffect(id);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setSkill(long id, long parentId, String lName, float value, float maxValue, byte affinities) {
/* 3122 */     SkillLogic skill = new SkillLogic(this.world, id, parentId, lName, value, maxValue, affinities);
/* 3123 */     this.world.getPlayer().getSkillSet().addSkill(skill);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateSkill(long id, float newValue, byte affinities) {
/* 3128 */     this.world.getPlayer().getSkillSet().updateSkill(id, newValue, affinities);
/*      */   }
/*      */ 
/*      */   
/*      */   void openInventoryWindow(long inventoryWindowId, String title) {
/* 3133 */     this.inventoryManager.addWindow(inventoryWindowId, title);
/*      */   }
/*      */ 
/*      */   
/*      */   void openInventoryContainerWindow(long containerId) {
/* 3138 */     this.world.getHud().addInventoryContainerWindow(containerId);
/*      */   }
/*      */ 
/*      */   
/*      */   void openaManageRecruitmentAdWindow(String inputString) {
/* 3143 */     this.world.getHud().addManageRecruitmentAdWindow(inputString);
/*      */   }
/*      */ 
/*      */   
/*      */   void openWindofOfType(byte windowType) {
/* 3148 */     switch (windowType) {
/*      */ 
/*      */       
/*      */       case 0:
/* 3152 */         this.world.getHud().addManageRecruitmentAdWindow("");
/*      */         break;
/*      */ 
/*      */       
/*      */       case 1:
/* 3157 */         this.world.getHud().openLookingForVillageVisible();
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void closeInventoryWindow(long inventoryWindowId) {
/* 3166 */     this.inventoryManager.removeWindow(inventoryWindowId);
/*      */   }
/*      */ 
/*      */   
/*      */   void addFakeInventoryItem(long inventoryWindowId, long parentId) {
/* 3171 */     this.inventoryManager.getWindow(inventoryWindowId).addFakeItem(parentId);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeFakeInventoryItem(long inventoryWindowId, long parentId) {
/* 3176 */     this.inventoryManager.getWindow(inventoryWindowId).removeFakeItem(parentId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addInventoryItem(long inventoryWindowId, long id, long parentId, short iconId, String baseName, String hoverText, String customName, byte materialId, float quality, float damage, float weight, float r, float g, float b, int price, short impIconId, short typeBits, byte temperature, byte rarity, byte auxData) {
/* 3184 */     this.inventoryManager.getWindow(inventoryWindowId).addItem(id, parentId, iconId, baseName, hoverText, customName, materialId, quality, damage, weight, price, impIconId, r, g, b, typeBits, temperature, rarity, auxData);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void removeInventoryItem(long inventoryWindowId, long id) {
/* 3190 */     this.inventoryManager.getWindow(inventoryWindowId).removeItem(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateInventoryItem(long inventoryWindowId, long id, long parentId, String baseName, String customName, float quality, float damage, float weight, float r, float g, float b, int price, short impIconId, byte temperature, byte rarity, byte material, short newIconId) {
/* 3197 */     this.inventoryManager.getWindow(inventoryWindowId).updateItem(id, parentId, baseName, customName, quality, damage, weight, price, impIconId, r, g, b, temperature, rarity, material, newIconId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateInventoryItemData(long inventoryWindowId, long id, float ql, float damage, float weight, short impIcon) {
/* 3204 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemData(id, ql, damage, weight, impIcon);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateInventoryItemParent(long inventoryWindowId, long id, long parentId) {
/* 3209 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemParent(id, parentId);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateInventoryItemName(long inventoryWindowId, long id, String name) {
/* 3214 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemName(id, name);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateInventoryItemCustomName(long inventoryWindowId, long id, String customName) {
/* 3219 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemCustomName(id, customName);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateInventoryItemColor(long inventoryWindowId, long id, float r, float g, float b) {
/* 3224 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemColor(id, r, g, b, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateInventoryItemPrice(long inventoryWindowId, long newPrice) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateInventoryItemTemperature(long inventoryWindowId, long id, byte temps) {
/* 3240 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemTemperature(id, temps);
/*      */   }
/*      */ 
/*      */   
/*      */   void updateInventoryItemType(long inventoryWindowId, long id, short type, String desc) {
/* 3245 */     this.inventoryManager.getWindow(inventoryWindowId).updateItemType(id, type, desc);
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
/*      */   void showBMLForm(short id, String title, int width, int height, float x, float y, boolean closeable, boolean resizeable, float r, float g, float b, String bml) {
/* 3276 */     if (id != -10.0F && this.world.getHud().findBml(id)) {
/*      */       
/* 3278 */       BmlWindowComponent c = this.world.getHud().getBmlWindow(id);
/* 3279 */       if (c != null) {
/* 3280 */         c.parseBMLUpdate(bml);
/*      */       } else {
/* 3282 */         this.world.getHud().showBml(id, title, width, height, x, y, closeable, resizeable, r, g, b, bml);
/*      */       } 
/*      */     } else {
/*      */       
/* 3286 */       this.world.getHud().showBml(id, title, width, height, x, y, closeable, resizeable, r, g, b, bml);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setFightMoveOptions(byte[] fightOptions, short tenthsOfSeconds) {
/* 3294 */     (this.world.getHud()).fightWindow.setOptions(fightOptions);
/* 3295 */     if (tenthsOfSeconds < 0) {
/*      */       
/* 3297 */       this.world.getHud().showFightWindow(false);
/*      */     }
/*      */     else {
/*      */       
/* 3301 */       this.world.getHud().showFightWindow(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void setFightPosition(float distance, float footing, byte playerStance) {
/* 3307 */     (this.world.getHud()).fightWindow.updatePosition(distance, footing, playerStance);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addMissionState(long wurmid, String name, String creator, String description, long startDate, long endDate, long expireDate, float state, boolean restartable, byte difficulty, String rewards) {
/* 3314 */     this.world.getPlayer().getMissions()
/* 3315 */       .addMission(wurmid, name, creator, description, startDate, endDate, expireDate, state, restartable, difficulty, rewards);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeMissionState(long wurmid) {
/* 3320 */     this.world.getPlayer().getMissions().removeMission(wurmid);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addTemplateItem(int itemId, String modelName) {
/* 3325 */     this.world.getTemplateItemModelNameList().put(Integer.valueOf(itemId), modelName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addClothing(long wurmId, int itemId, byte bodyPart, boolean hasColour, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue, byte material, byte rarity) {
/* 3332 */     String modelName = (String)this.world.getTemplateItemModelNameList().get(Integer.valueOf(itemId));
/*      */     
/* 3334 */     if (modelName == null) {
/*      */       
/* 3336 */       logger.log(Level.WARNING, "Could not add clothing id : " + itemId);
/*      */       
/*      */       return;
/*      */     } 
/* 3340 */     String materialName = MaterialUtilities.getMaterialString(material);
/* 3341 */     if (!materialName.equals("unknown")) {
/*      */       
/* 3343 */       modelName = modelName + materialName;
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 3348 */       int indexOfLastDot = modelName.lastIndexOf('.') + 1;
/* 3349 */       if (indexOfLastDot == modelName.length())
/*      */       {
/* 3351 */         modelName = modelName.substring(0, modelName.length() - 1);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 3356 */     if (modelName.contains("dragon.leather") || modelName.contains("dragon.scale.leather"))
/*      */     {
/* 3358 */       modelName = modelName + MaterialUtilities.getDragonLeatherMaterialNameFromColour(red, green, blue);
/*      */     }
/*      */     
/* 3361 */     if (wurmId == -1L) {
/*      */       
/* 3363 */       this.world.getPlayer().getPlayerBody().getEquippedArmor()
/* 3364 */         .addEquipement(bodyPart, modelName, hasColour, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F, rarity);
/*      */       
/* 3366 */       this.world.getPlayer().getPlayerBody().setEquipment(bodyPart, modelName, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 3371 */       CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/* 3372 */       if (sourceCreature == null) {
/*      */         
/* 3374 */         if (Options.USE_DEV_DEBUG)
/*      */         {
/* 3376 */           logger.log(Level.WARNING, "addClothing: Could not find creature " + wurmId);
/*      */         }
/*      */         
/*      */         return;
/*      */       } 
/* 3381 */       PlayerArmorEquipement playerArmorEquipment = sourceCreature.getEquippedArmor();
/* 3382 */       if (playerArmorEquipment == null) {
/*      */         
/* 3384 */         if (Options.USE_DEV_DEBUG)
/*      */         {
/* 3386 */           logger.log(Level.WARNING, "addClothing: Could not find creature equipment for " + wurmId + ".");
/*      */         }
/*      */         
/*      */         return;
/*      */       } 
/* 3391 */       if (sourceCreature instanceof PlayerCellRenderable) {
/*      */         
/* 3393 */         PlayerCellRenderable playerCell = (PlayerCellRenderable)sourceCreature;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3410 */         playerCell.setEquipmentSlot(bodyPart, modelName, rarity, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F);
/*      */         
/* 3412 */         playerArmorEquipment.addEquipement(bodyPart, modelName, hasColour, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F, rarity);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/* 3417 */         playerArmorEquipment.addEquipement(bodyPart, modelName, hasColour, red / 255.0F, green / 255.0F, blue / 255.0F, secondaryRed / 255.0F, secondaryGreen / 255.0F, secondaryBlue / 255.0F, rarity);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeClothing(long wurmId, byte bodyPart) {
/* 3425 */     if (wurmId == -1L) {
/*      */       
/* 3427 */       this.world.getPlayer().getPlayerBody().getEquippedArmor().removeEquipement(bodyPart);
/* 3428 */       this.world.getPlayer().getPlayerBody().setEquipment(bodyPart, null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
/*      */     }
/*      */     else {
/*      */       
/* 3432 */       CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/* 3433 */       if (sourceCreature != null)
/*      */       {
/* 3435 */         if (sourceCreature instanceof PlayerCellRenderable) {
/*      */           
/* 3437 */           PlayerCellRenderable playerCell = (PlayerCellRenderable)sourceCreature;
/* 3438 */           playerCell.setEquipmentSlot(bodyPart, null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
/* 3439 */           playerCell.getEquippedArmor().removeEquipement(bodyPart);
/*      */         }
/*      */         else {
/*      */           
/* 3443 */           sourceCreature.getEquippedArmor().removeEquipement(bodyPart);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void addMountItem(long wurmId, int itemId, byte material, byte slot, byte aux_data) {
/* 3451 */     String itemModelName = (String)this.world.getTemplateItemModelNameList().get(Integer.valueOf(itemId));
/*      */ 
/*      */ 
/*      */     
/* 3455 */     if (itemModelName != null) {
/*      */       
/* 3457 */       if (itemModelName.contains("barding")) {
/*      */         
/* 3459 */         addBarding(wurmId, material);
/*      */       }
/* 3461 */       else if (itemModelName.contains("saddle")) {
/*      */         
/* 3463 */         addMountSaddle(wurmId);
/* 3464 */         if (aux_data > 0) {
/* 3465 */           addMountBags(wurmId, aux_data);
/*      */         } else {
/* 3467 */           removeMountBags(wurmId);
/*      */         } 
/* 3469 */       } else if (itemModelName.contains("shoe")) {
/*      */         
/* 3471 */         changeMountShoe(wurmId, slot, true, material);
/*      */       }
/* 3473 */       else if (itemModelName.contains("bridle")) {
/*      */         
/* 3475 */         addBridle(wurmId);
/*      */       }
/* 3477 */       else if (itemModelName.contains("keep")) {
/*      */         
/* 3479 */         addKeepNet(wurmId);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 3484 */       logger.log(Level.WARNING, "Couldn't add item to mount with id: " + itemId);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void removeMountItem(long wurmId, int itemId, byte slot) {
/* 3490 */     String itemModelName = (String)this.world.getTemplateItemModelNameList().get(Integer.valueOf(itemId));
/*      */ 
/*      */ 
/*      */     
/* 3494 */     if (itemModelName != null) {
/*      */       
/* 3496 */       if (itemModelName.contains("barding"))
/*      */       {
/* 3498 */         removeBarding(wurmId);
/*      */       }
/* 3500 */       else if (itemModelName.contains("saddle"))
/*      */       {
/* 3502 */         removeMountSaddle(wurmId);
/* 3503 */         removeMountBags(wurmId);
/*      */       }
/* 3505 */       else if (itemModelName.contains("shoe"))
/*      */       {
/* 3507 */         changeMountShoe(wurmId, slot, false, (byte)-1);
/*      */       }
/* 3509 */       else if (itemModelName.contains("bridle"))
/*      */       {
/* 3511 */         removeBridle(wurmId);
/*      */       }
/* 3513 */       else if (itemModelName.contains("keep"))
/*      */       {
/* 3515 */         removeKeepNet(wurmId);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 3520 */       logger.log(Level.WARNING, "Couldn't remove item from mount with id: " + itemId);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void addMountSaddle(long wurmId) {
/* 3526 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3528 */     if (sourceCreature != null)
/*      */     {
/* 3530 */       if (sourceCreature.getMountItems() == null) {
/*      */         
/* 3532 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature));
/* 3533 */         sourceCreature.getMountItems().changeSaddle(true);
/*      */       }
/*      */       else {
/*      */         
/* 3537 */         sourceCreature.getMountItems().changeSaddle(true);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removeMountSaddle(long wurmId) {
/* 3544 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3546 */     if (sourceCreature != null)
/*      */     {
/* 3548 */       sourceCreature.getMountItems().changeSaddle(false);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void addMountBags(long wurmId, byte auxData) {
/* 3554 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3556 */     if (sourceCreature != null)
/*      */     {
/* 3558 */       if (sourceCreature.getMountItems() == null) {
/*      */         
/* 3560 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature));
/* 3561 */         sourceCreature.getMountItems().changeBags(true, auxData);
/*      */       } else {
/*      */         
/* 3564 */         sourceCreature.getMountItems().changeBags(true, auxData);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   void removeMountBags(long wurmId) {
/* 3570 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3572 */     if (sourceCreature != null) {
/* 3573 */       sourceCreature.getMountItems().changeBags(false, (byte)0);
/*      */     }
/*      */   }
/*      */   
/*      */   void addBarding(long wurmId, byte material) {
/* 3578 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3580 */     if (sourceCreature != null)
/*      */     {
/* 3582 */       if (sourceCreature.getMountItems() == null) {
/*      */         
/* 3584 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature));
/* 3585 */         sourceCreature.getMountItems().changeBarding(true, material);
/*      */       }
/*      */       else {
/*      */         
/* 3589 */         sourceCreature.getMountItems().changeBarding(true, material);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removeBarding(long wurmId) {
/* 3596 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3598 */     if (sourceCreature != null)
/*      */     {
/* 3600 */       if (sourceCreature.getMountItems() != null)
/*      */       {
/* 3602 */         sourceCreature.getMountItems().changeBarding(false, (byte)-1);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void changeMountShoe(long wurmId, byte position, boolean add, byte material) {
/* 3609 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3611 */     if (sourceCreature != null) {
/*      */       
/* 3613 */       if (sourceCreature.getMountItems() == null)
/* 3614 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature)); 
/* 3615 */       sourceCreature.getMountItems().changeShoes(MountItems.getFootMap(position), add, material);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void addBridle(long wurmId) {
/* 3621 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3623 */     if (sourceCreature != null)
/*      */     {
/* 3625 */       if (sourceCreature.getMountItems() == null) {
/*      */         
/* 3627 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature));
/* 3628 */         sourceCreature.getMountItems().changeBridle(true);
/*      */       }
/*      */       else {
/*      */         
/* 3632 */         sourceCreature.getMountItems().changeBridle(true);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removeBridle(long wurmId) {
/* 3639 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3641 */     if (sourceCreature != null)
/*      */     {
/* 3643 */       sourceCreature.getMountItems().changeBridle(false);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addKeepNet(long wurmId) {
/* 3651 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3653 */     if (sourceCreature != null)
/*      */     {
/* 3655 */       if (sourceCreature.getMountItems() == null) {
/*      */         
/* 3657 */         sourceCreature.setMountItems(new MountItems((MobileModelRenderable)sourceCreature));
/* 3658 */         sourceCreature.getMountItems().changeKeepNet(true);
/*      */       }
/*      */       else {
/*      */         
/* 3662 */         sourceCreature.getMountItems().changeKeepNet(true);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removeKeepNet(long wurmId) {
/* 3669 */     CreatureCellRenderable sourceCreature = this.creatures.get(Long.valueOf(wurmId));
/*      */     
/* 3671 */     if (sourceCreature != null)
/*      */     {
/* 3673 */       sourceCreature.getMountItems().changeKeepNet(false);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setWaystoneData(long wurmId, byte[] dirs, byte[] glows, String[] villages, int[] distances) {
/* 3680 */     GroundItemCellRenderable waystone = this.groundItems.get(Long.valueOf(wurmId));
/*      */     
/* 3682 */     if (waystone != null) {
/*      */       
/* 3684 */       if (waystone.getWaystoneData() == null)
/*      */       {
/* 3686 */         waystone.setWaystoneData(new WaystoneData(waystone));
/*      */       }
/* 3688 */       waystone.getWaystoneData().setData(dirs, glows, villages, distances);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setLinksProtection(byte protectedCount, int[] xs, int[] ys, boolean[] onSurfaces, long[] bridgeIds, byte[] floorLevels) {
/* 3695 */     LinkProtection protection = LinkProtection.create(this.world, (xs[0] * 4), 0.0F, (ys[0] * 4));
/* 3696 */     for (int i = 0; i < protectedCount; i++) {
/*      */       
/* 3698 */       byte layer = onSurfaces[i] ? 0 : -1;
/* 3699 */       protection.addTile(xs[i], ys[i], layer, bridgeIds[i], floorLevels[i]);
/*      */     } 
/* 3701 */     this.world.getCellRenderer().addRenderable((CellRenderable)protection);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setLinks(byte count, int[] xs, int[] ys, boolean[] onSurfaces, long[] bridgeIds, byte[] floorLevels, byte[] glow) {
/* 3707 */     LinkProtection protection = LinkProtection.create(this.world, (xs[0] * 4), 0.0F, (ys[0] * 4));
/* 3708 */     for (int i = 0; i < count; i++) {
/*      */       
/* 3710 */       byte layer = onSurfaces[i] ? 0 : -1;
/* 3711 */       protection.addLinkTile(xs[i], ys[i], layer, bridgeIds[i], floorLevels[i]);
/*      */     } 
/* 3713 */     protection.setGlows(glow);
/* 3714 */     this.world.getCellRenderer().addRenderable((CellRenderable)protection);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void hideLinks() {
/* 3720 */     if (LinkProtection.getActive() != null) {
/*      */       
/* 3722 */       this.world.getCellRenderer().removeRenderable((CellRenderable)LinkProtection.getActive(), true);
/* 3723 */       LinkProtection.getActive().delete();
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
/*      */   void focusLevelChanged(byte fl, long targetId, String msg) {
/* 3736 */     (this.world.getHud()).fightWindow.setFocusLevel(fl, msg);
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
/*      */   void removeWall(long houseId, int x, int y, int heightOffset, byte dir, byte layer) {
/* 3753 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 3754 */     if (structure != null) {
/*      */       
/* 3756 */       if (structure instanceof HouseData)
/*      */       {
/* 3758 */         ((HouseData)structure).RemoveIndoorWall(x, y, heightOffset, dir, layer);
/*      */       }
/* 3760 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3762 */         System.out.println("House " + houseId + " isnt a house. Can't remove wall");
/*      */       }
/*      */     
/* 3765 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3767 */       System.out.println("House " + houseId + " doesn't exist! Can't remove wall");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addRoof(long houseId, int x, int y, short heightOffset, StructureConstants.FloorType roofType, StructureConstants.FloorMaterial roofMaterial, StructureConstants.FloorState roofState, byte layer, float dir, byte specialRoofId) {
/* 3775 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 3776 */     if (structure != null) {
/*      */       
/* 3778 */       if (structure instanceof HouseData)
/*      */       {
/* 3780 */         ((HouseData)structure).addRoof(x, y, heightOffset, roofType, roofMaterial, roofState, layer, dir, specialRoofId);
/*      */       
/*      */       }
/* 3783 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3785 */         System.out.println("House " + houseId + " isnt a house. Can't add roof");
/*      */       }
/*      */     
/* 3788 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3790 */       System.out.println("House " + houseId + " doesn't exist! Can't add roof");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void removeRoof(long houseId, int x, int y, short heightOffset, byte layer) {
/* 3797 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 3798 */     if (structure != null) {
/*      */       
/* 3800 */       if (structure instanceof HouseData)
/*      */       {
/* 3802 */         ((HouseData)structure).removeRoof(x, y, heightOffset, layer);
/*      */       }
/* 3804 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3806 */         System.out.println("House " + houseId + " isnt a house. Can't remove roof");
/*      */       }
/*      */     
/* 3809 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3811 */       System.out.println("House " + houseId + " doesn't exist! Can't remove roof");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addFloor(long houseId, int x, int y, short heightOffset, StructureConstants.FloorType floorType, StructureConstants.FloorMaterial floorMaterial, StructureConstants.FloorState floorState, byte layer, byte dir) {
/* 3818 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 3819 */     if (structure != null) {
/*      */       
/* 3821 */       if (structure instanceof HouseData)
/*      */       {
/* 3823 */         ((HouseData)structure).addFloor(x, y, heightOffset, floorType, floorMaterial, floorState, layer, dir);
/*      */       }
/* 3825 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3827 */         System.out.println("House " + houseId + " isnt a house. Can't add floor");
/*      */       }
/*      */     
/* 3830 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3832 */       System.out.println("House " + houseId + " doesn't exist! Can't add floor");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void removeFloor(long houseId, int x, int y, short heightOffset, byte layer) {
/* 3839 */     StructureData structure = this.structures.get(Long.valueOf(houseId));
/* 3840 */     if (structure != null) {
/*      */       
/* 3842 */       if (structure instanceof HouseData)
/*      */       {
/* 3844 */         ((HouseData)structure).removeFloor(x, y, heightOffset, layer);
/*      */       }
/* 3846 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3848 */         System.out.println("House " + houseId + " isnt a house. Can't remove floor");
/*      */       }
/*      */     
/* 3851 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3853 */       System.out.println("House " + houseId + " doesn't exist! Can't remove floor");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addBridgePart(long structureId, int x, int y, short heightOffset, BridgeConstants.BridgeType bridgeType, BridgeConstants.BridgeMaterial bridgeMaterial, BridgeConstants.BridgeState bridgeState, byte dir, byte slope, byte roadType, byte layer) {
/* 3861 */     StructureData structure = this.structures.get(Long.valueOf(structureId));
/* 3862 */     if (structure != null) {
/*      */       
/* 3864 */       if (structure instanceof BridgeData)
/*      */       {
/* 3866 */         ((BridgeData)structure).addBridgePart(x, y, heightOffset, bridgeType, bridgeMaterial, bridgeState, dir, slope, roadType, layer);
/*      */       
/*      */       }
/* 3869 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3871 */         System.out.println("Bridge " + structureId + " isnt a bridge. Can't add Bridge Part");
/*      */       }
/*      */     
/* 3874 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3876 */       System.out.println("Bridge " + structureId + " doesn't exist! Can't add Bridge Part");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void removeBridgePart(long structureId, int x, int y, short heightOffset, byte layer) {
/* 3882 */     StructureData structure = this.structures.get(Long.valueOf(structureId));
/* 3883 */     if (structure != null) {
/*      */       
/* 3885 */       if (structure instanceof BridgeData)
/*      */       {
/* 3887 */         ((BridgeData)structure).removeBridgePart(x, y, heightOffset, layer);
/*      */       }
/* 3889 */       else if (Options.logExtraErrors.value())
/*      */       {
/* 3891 */         System.out.println("Bridge " + structureId + " isnt a bridge. Can't remove Bridge Part");
/*      */       }
/*      */     
/* 3894 */     } else if (Options.logExtraErrors.value()) {
/*      */       
/* 3896 */       System.out.println("Bridge " + structureId + " doesn't exist! Can't remove Bridge Part");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private String checkForSeasonMapping(String modelName) {
/* 3902 */     if (modelName != null)
/*      */     {
/* 3904 */       if (modelName.contains(".seasoncycle"))
/*      */       {
/* 3906 */         return modelName.replace(".seasoncycle", this.world.getSeasonManager().getSeasonAppendix());
/*      */       }
/*      */     }
/*      */     
/* 3910 */     return modelName;
/*      */   }
/*      */ 
/*      */   
/*      */   private String checkIfShouldRemoveAnimatingFalling(String modelName) {
/* 3915 */     if (modelName != null)
/*      */     {
/* 3917 */       if (Options.colladaAnimations.value() == 0)
/*      */       {
/* 3919 */         return modelName.replace(".animatedfalling", "");
/*      */       }
/*      */     }
/*      */     
/* 3923 */     return modelName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String checkForPhobiaModel(String modelName) {
/* 3934 */     if (Options.phobiaModels.value()) {
/*      */       
/* 3936 */       if (this.phobiaList == null)
/*      */       {
/* 3938 */         this.phobiaList = loadPhobiaList();
/*      */       }
/*      */       
/* 3941 */       for (int i = 0; i < this.phobiaList.size(); i++) {
/*      */         
/* 3943 */         if (modelName.contains(this.phobiaList.get(i))) {
/*      */           
/* 3945 */           if (modelName.contains("butchered"))
/*      */           {
/* 3947 */             return "model.blob.corpse.butchered";
/*      */           }
/*      */           
/* 3950 */           if (modelName.contains("corpse"))
/*      */           {
/* 3952 */             return "model.blob.corpse";
/*      */           }
/*      */           
/* 3955 */           return "model.blob";
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 3960 */     return modelName;
/*      */   }
/*      */ 
/*      */   
/*      */   private List<String> loadPhobiaList() {
/* 3965 */     ResourceUrl phobiaUrl = WurmClientBase.getResourceManager().getResource("phobia");
/* 3966 */     List<String> returnPhobiaList = new ArrayList<>();
/*      */     
/* 3968 */     if (phobiaUrl != null) {
/*      */       
/*      */       try {
/*      */         
/* 3972 */         BufferedReader br = new BufferedReader(new InputStreamReader(phobiaUrl.openStream()));
/* 3973 */         String line = "";
/* 3974 */         while ((line = br.readLine()) != null) {
/*      */           
/* 3976 */           if (!line.isEmpty()) {
/* 3977 */             returnPhobiaList.add(line);
/*      */           }
/*      */         } 
/* 3980 */         br.close();
/* 3981 */         return returnPhobiaList;
/*      */       
/*      */       }
/* 3984 */       catch (IOException iOException) {}
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3990 */     logger.log(Level.WARNING, "Could not parse Phobia list");
/* 3991 */     return returnPhobiaList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updatePlayerTitles(String normalTitle, String medTitle) {
/* 4002 */     this.world.getPlayer().setPlayerTitleNormal(normalTitle);
/* 4003 */     this.world.getPlayer().setPlayerTitleMeditation(medTitle);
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
/*      */   void updateSleepBonusInfo(byte status, int secondsLeft) {
/* 4016 */     this.world.getPlayer().setSleepBonusActive((status > 0));
/* 4017 */     this.world.getPlayer().setSleepBonusSecondsLeft(secondsLeft);
/*      */     
/* 4019 */     this.world.getHud().getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.SLEEP, (status > 0));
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
/*      */   void updateTargetStatus(long targetId, byte type, float status) {
/* 4035 */     Effect effect = this.effects.get(Long.valueOf(targetId));
/* 4036 */     if (effect != null)
/*      */     {
/* 4038 */       effect.updateTargetStatus(type, status);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void openFaceCustomization(long oldFaceId, long mirrorItemId) {
/* 4044 */     this.world.getHud().openFaceCustomization(oldFaceId, mirrorItemId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void drumrollStarted() {
/* 4052 */     this.world.setDrumrollEffectRequested(true);
/*      */   }
/*      */ 
/*      */   
/*      */   void clearFriendsList() {
/* 4057 */     FriendsManager.getInstance().clearFriendsList();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void updateFriendList(String playername, int playerstatus, long lastseen, String playerserver, boolean hasNote, String note) {
/* 4063 */     Friend friend = new Friend(playername);
/* 4064 */     friend.set(PlayerOnlineStatus.playerOnlineStatusFromId((byte)playerstatus), lastseen, playerserver, note);
/*      */     
/* 4066 */     FriendsManager.getInstance().updateFriend(friend, hasNote);
/*      */   }
/*      */ 
/*      */   
/*      */   void clearSupportTickets() {
/* 4071 */     TicketsManager.getInstance().removeAllTickets();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void updateSupportTicket(long ticketNo, TicketGroup ticketGroup, String description, String message, byte colourCode) {
/* 4077 */     Ticket ticket = new Ticket(ticketNo, ticketGroup, description, message, colourCode);
/* 4078 */     TicketsManager.getInstance().updateTicket(ticket);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void updateSupportTicketData(long ticketNo, int actionNo, String message, String description) {
/* 4084 */     TicketData ticketData = new TicketData(ticketNo, actionNo, message, description);
/* 4085 */     TicketsManager.getInstance().addTicketData(ticketData);
/*      */   }
/*      */ 
/*      */   
/*      */   void removeSupportTicket(long ticketNo) {
/* 4090 */     TicketsManager.getInstance().removeTicket(ticketNo);
/*      */   }
/*      */ 
/*      */   
/*      */   public void closePlanWindow() {
/* 4095 */     this.world.getHud().closeBridgePlanWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void openPlanWindow(String planName, byte planDirection, byte planLength, byte planWidth, int startX, int startY, int startH, int endX, int endY, int endH, byte planMaterial, String planCustom) {
/* 4102 */     this.world.getHud().openBridgePlanWindow(planName, planDirection, planLength, planWidth, startX, startY, startH, endX, endY, endH, planMaterial, planCustom);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<Long, StructureData> getStructures() {
/* 4111 */     return this.structures;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<Long, CreatureCellRenderable> getCreatures() {
/* 4119 */     return this.creatures;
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
/*      */   void setupPermissionsManagement(int qId, String objectType, String objectName, String ownerName, boolean canGoBack, boolean isOwner, boolean canChangeOwner, boolean isManaged, boolean managedEnabled, String mayManageText, String mayManageHover, String warningText, String messageOnTick, String questionOnTick, String messageUnTick, String questionUnTick, String allowAlliesText, String allowCitizensText, String allowKingdomText, String allowEveryoneText, String allowRolePermissionText, String[] header1, String[] header2, String[] hover, String[] trusted, long[] tIds, String[] friends, long[] fIds, String mySettlement, String[] citizens, long[] cIds, String[] permitted, long[] pIds, boolean[][] allowed) {
/* 4133 */     this.world
/* 4134 */       .getHud()
/* 4135 */       .getPermissionManagementWindow()
/* 4136 */       .setup(qId, objectType, objectName, ownerName, canGoBack, isOwner, canChangeOwner, isManaged, managedEnabled, mayManageText, mayManageHover, warningText, messageOnTick, questionOnTick, messageUnTick, questionUnTick, allowAlliesText, allowCitizensText, allowKingdomText, allowEveryoneText, allowRolePermissionText, header1, header2, hover, trusted, tIds, friends, fIds, mySettlement, citizens, cIds, permitted, pIds, allowed);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4141 */     this.world.getHud().showPermissionManagementWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   void permissionsManuallyAddReply(String name, long id) {
/* 4146 */     this.world.getHud().getPermissionManagementWindow().manuallyAddReply(name, id);
/*      */   }
/*      */ 
/*      */   
/*      */   void permissionsApplyChangeFail(int qId, String errorMessage) {
/* 4151 */     this.world.getHud().getPermissionManagementWindow().applyChangeFail(qId, errorMessage);
/*      */   }
/*      */ 
/*      */   
/*      */   void permissionsHide() {
/* 4156 */     this.world.getHud().getPermissionManagementWindow().hide();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void showDeedPlan(int qId, String deedName, int tokenX, int tokenY, int startX, int startY, int endX, int endY, int perimSize) {
/* 4162 */     this.world.getHud().getDeedWindow().setup(qId, deedName, tokenX, tokenY, startX, startY, endX, endY, perimSize);
/* 4163 */     this.world.getHud().showShowDeedWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   void showList() {
/* 4168 */     this.world.getHud().getRecipeListWindow().showList();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void addRecipe(short recipeId, String recipeName, boolean isKnown, byte colourCode, short imageNumber, boolean isLootable, boolean isFavourite, String notes) {
/* 4174 */     RecipeListItem rli = new RecipeListItem(recipeId, recipeName, isKnown, colourCode, imageNumber, isLootable, isFavourite, notes, null);
/*      */     
/* 4176 */     this.world.getHud().getRecipeListWindow().addItemToRecipeList(rli);
/*      */   }
/*      */ 
/*      */   
/*      */   void addRecipe(Recipe recipe) {
/* 4181 */     this.world.getHud().getRecipeListWindow().addRecipe(recipe);
/*      */   }
/*      */ 
/*      */   
/*      */   void changeRecipeFavourite(short recipeId, boolean isFavourite) {
/* 4186 */     this.world.getHud().getRecipeListWindow().setFavourite(recipeId, isFavourite);
/*      */   }
/*      */ 
/*      */   
/*      */   void changeRecipeNotes(short recipeId, String notes) {
/* 4191 */     this.world.getHud().getRecipeListWindow().setNotes(recipeId, notes);
/*      */   }
/*      */ 
/*      */   
/*      */   public GroundItemCellRenderable findGroundItem(long id) {
/* 4196 */     return this.groundItems.get(Long.valueOf(id));
/*      */   }
/*      */ 
/*      */   
/*      */   public CreatureCellRenderable findCreature(long id) {
/* 4201 */     return this.creatures.get(Long.valueOf(id));
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\comm\ServerConnectionListenerClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */