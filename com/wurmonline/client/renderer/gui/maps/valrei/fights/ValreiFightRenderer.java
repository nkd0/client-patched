/*     */ package com.wurmonline.client.renderer.gui.maps.valrei.fights;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.CreatureData;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.cell.CaveCell;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.renderer.gui.valreifight.FightActions;
/*     */ import com.wurmonline.client.renderer.light.MasterLightManager;
/*     */ import com.wurmonline.client.renderer.light.ValreiFightLightManager;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.sound.FixedSoundSource;
/*     */ import com.wurmonline.client.sound.SoundEngine;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.Random;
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
/*     */ public class ValreiFightRenderer
/*     */ {
/*     */   static final byte ENTITY_FO = 1;
/*     */   static final byte ENTITY_MAGRANON = 2;
/*     */   static final byte ENTITY_VYNORA = 3;
/*     */   static final byte ENTITY_LIBILA = 4;
/*     */   static final byte ENTITY_WURM = 5;
/*     */   static final byte ENTITY_NOGUMP = 6;
/*     */   static final byte ENTITY_WALNUT = 7;
/*     */   static final byte ENTITY_PHARMAKOS = 8;
/*     */   static final byte ENTITY_JACKAL = 9;
/*     */   static final byte ENTITY_DEATHCRAWLER = 10;
/*     */   static final byte ENTITY_SCAVENGER = 11;
/*     */   static final byte ENTITY_DIRTMAWGIANT = 12;
/*  58 */   private final int MAP_SIZE = 7; private final World world; private final Pipeline pipeline;
/*     */   private final Queue fightQueue;
/*     */   private final Queue backgroundQueue;
/*     */   private final Offscreen offscreen;
/*     */   private CaveCell cell;
/*     */   private ValreiFightLightManager lightManager;
/*     */   private ValreiProjectile projectile;
/*     */   
/*     */   private class ValreiEntity { private final CreatureCellRenderable renderable;
/*     */     private final long id;
/*     */     private final IFloat x;
/*     */     private final IFloat y;
/*     */     private final IFloat rotation;
/*  71 */     private float scale = 1.0F;
/*     */     
/*     */     private String name;
/*     */ 
/*     */     
/*     */     private ValreiEntity(CreatureCellRenderable renderable, long id, String name) {
/*  77 */       this.renderable = renderable;
/*  78 */       this.x = new IFloat(0.0F);
/*  79 */       this.y = new IFloat(0.0F);
/*  80 */       this.rotation = new IFloat(0.0F);
/*     */       
/*  82 */       this.id = id;
/*  83 */       this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     private void reallySetPos(float x, float y) {
/*  88 */       this.x.reallySetValue(x);
/*  89 */       this.y.reallySetValue(y);
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean setPos(float x, float y) {
/*  94 */       if (this.x.getValue() == x && this.y.getValue() == y) {
/*     */         
/*  96 */         this.x.setValue(x);
/*  97 */         this.y.setValue(y);
/*  98 */         return false;
/*     */       } 
/* 100 */       this.x.setValue(x);
/* 101 */       this.y.setValue(y);
/* 102 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     private void reallySetRotation(float rot) {
/* 107 */       this.rotation.reallySetValue(rot);
/*     */     }
/*     */ 
/*     */     
/*     */     private void setRotation(float rot) {
/* 112 */       this.rotation.setValue(rot);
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
/*     */ 
/*     */ 
/*     */     
/*     */     private void playAnim(String anim) {
/* 127 */       this.renderable.playAnimation(anim, false, false);
/*     */     }
/*     */ 
/*     */     
/*     */     private void die() {
/* 132 */       this.renderable.playAnimation("die", false, false);
/*     */     }
/*     */ 
/*     */     
/*     */     public void faceEntity(ValreiEntity entity) {
/* 137 */       float x = ValreiFightRenderer.xHexToWorld(this.x.getValue(), this.y.getValue());
/* 138 */       float y = ValreiFightRenderer.yHexToWorld(this.x.getValue(), this.y.getValue());
/*     */       
/* 140 */       float eX = ValreiFightRenderer.xHexToWorld(entity.x.getValue(), entity.y.getValue());
/* 141 */       float eY = ValreiFightRenderer.yHexToWorld(entity.x.getValue(), entity.y.getValue());
/*     */       
/* 143 */       setRotation((float)Math.toDegrees(Math.atan2((eX - x), (eY - y))));
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   private class ValreiProjectile
/*     */   {
/*     */     private long time;
/*     */     
/*     */     private long duration;
/*     */     private IFloat x;
/*     */     private IFloat y;
/*     */     private float rot;
/*     */     private float fraction;
/*     */     private ProjectileCellRenderable renderable;
/*     */     private float scaleX;
/*     */     private float scaleY;
/*     */     private float scaleZ;
/*     */     
/*     */     private ValreiProjectile(String model, long time, long duration, float x, float y) {
/* 163 */       this.time = time;
/* 164 */       this.duration = duration;
/* 165 */       this.x = new IFloat(x);
/* 166 */       this.y = new IFloat(y);
/*     */       
/* 168 */       this.renderable = new ProjectileCellRenderable("projectile", new SecureStrings(model), 0.0F, 0.0F, 0.0F, 0.0F, 0);
/*     */     }
/*     */   }
/*     */   
/*     */   private class ValreiTask
/*     */   {
/*     */     private long time;
/*     */     private Runnable task;
/*     */     
/*     */     private ValreiTask(long time, Runnable task) {
/* 178 */       this.time = time;
/* 179 */       this.task = task;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 196 */   private final int windowSizeWidth = 520;
/* 197 */   private final int windowSizeHeight = 320;
/*     */   
/*     */   private final Random random;
/*     */   
/* 201 */   private final Matrix[][] hexModel = new Matrix[7][7];
/*     */   
/* 203 */   private ArrayList<ValreiEntity> entities = new ArrayList<>();
/*     */   
/* 205 */   private ArrayList<FightActions.FightAction> actions = new ArrayList<>();
/*     */   
/* 207 */   private ArrayList<ValreiTask> tasks = new ArrayList<>();
/*     */   
/*     */   private final long startTime;
/* 210 */   private long actionStartTime = 0L;
/*     */   
/* 212 */   private int currentAction = 0;
/*     */   
/* 214 */   private float actionFraction = 0.0F;
/*     */   
/* 216 */   private String actionText = "";
/*     */ 
/*     */   
/*     */   public ValreiFightRenderer(World world) {
/* 220 */     this.world = world;
/*     */     
/* 222 */     this.startTime = System.currentTimeMillis();
/*     */     
/* 224 */     this.cell = new CaveCell(world);
/* 225 */     this.lightManager = new ValreiFightLightManager(world);
/*     */     
/* 227 */     this.offscreen = new Offscreen();
/* 228 */     this.offscreen.init(520, 320, true, false, false, true, false);
/* 229 */     this.pipeline = new Pipeline((Target)this.offscreen);
/* 230 */     this.fightQueue = new Queue(128, false);
/* 231 */     this.pipeline.addQueue(80, this.fightQueue);
/* 232 */     this.backgroundQueue = new Queue(128, false);
/* 233 */     this.pipeline.addQueue(81, this.backgroundQueue);
/*     */     
/* 235 */     this.random = new Random(this.startTime);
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
/*     */ 
/*     */   
/*     */   private void tickTasks(long timeNow) {
/* 256 */     for (Iterator<ValreiTask> iterator = this.tasks.iterator(); iterator.hasNext(); ) {
/*     */       
/* 258 */       ValreiTask task = iterator.next();
/* 259 */       if (task.time < timeNow) {
/*     */         
/* 261 */         task.task.run();
/* 262 */         iterator.remove();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void tickParticles(long timeNow) {
/* 269 */     if (this.projectile != null) {
/*     */       
/* 271 */       this.projectile.fraction = (float)(timeNow - this.projectile.time) / (float)this.projectile.duration;
/* 272 */       if (this.projectile.fraction > 1.0F)
/*     */       {
/* 274 */         this.projectile = null;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 281 */     int START_TIME = 3000;
/*     */     
/* 283 */     long timeNow = System.currentTimeMillis();
/*     */     
/* 285 */     tickTasks(timeNow);
/* 286 */     tickParticles(timeNow);
/*     */     
/* 288 */     if (System.currentTimeMillis() - this.startTime < 3000L) {
/*     */       
/* 290 */       this.actionText = "Fight starts: " + (this.entities.get(0)).name + " vs " + (this.entities.get(1)).name;
/*     */       
/*     */       return;
/*     */     } 
/* 294 */     if (this.currentAction >= this.actions.size()) {
/*     */       return;
/*     */     }
/*     */     
/* 298 */     FightActions.FightAction action = this.actions.get(this.currentAction);
/*     */     
/* 300 */     this.actionFraction = (float)(timeNow - this.actionStartTime) / (float)action.duration;
/*     */     
/* 302 */     if (this.actionStartTime + action.duration < timeNow) {
/*     */       
/* 304 */       this.actionFraction = 0.0F;
/* 305 */       this.actionStartTime = timeNow;
/* 306 */       this.currentAction++;
/*     */       
/* 308 */       for (ValreiEntity entity : this.entities) {
/*     */         
/* 310 */         entity.x.reallySetValue(entity.x.getValue());
/* 311 */         entity.y.reallySetValue(entity.y.getValue());
/* 312 */         entity.reallySetRotation(entity.rotation.getValue());
/*     */       } 
/*     */       
/* 315 */       if (this.currentAction >= this.actions.size()) {
/*     */         
/* 317 */         this.actionFraction = 1.0F;
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 322 */       action = this.actions.get(this.currentAction);
/*     */       
/* 324 */       if (action instanceof FightActions.MoveAction) {
/*     */         
/* 326 */         FightActions.MoveAction ma = (FightActions.MoveAction)action;
/* 327 */         ValreiEntity entity = getEntity(ma.fighterId);
/*     */         
/* 329 */         if (entity.setPos(ma.xPos, ma.yPos)) {
/*     */           
/* 331 */           this.actionText = entity.name + " moves over!";
/* 332 */           entity.playAnim("walk");
/*     */         } else {
/*     */           
/* 335 */           this.actionStartTime -= ma.duration;
/*     */         } 
/* 337 */       } else if (action instanceof FightActions.MeleeAction) {
/*     */         
/* 339 */         FightActions.MeleeAction ma = (FightActions.MeleeAction)action;
/* 340 */         ValreiEntity attacker = getEntity(ma.fighterId);
/* 341 */         ValreiEntity defender = getEntity(ma.defenderId);
/* 342 */         switch (ma.success) {
/*     */           
/*     */           case 0:
/* 345 */             this.actionText = attacker.name + " misses when trying to hit " + defender.name + "!";
/* 346 */             playDelayedParry(timeNow + 500L, defender);
/*     */             break;
/*     */           case 1:
/* 349 */             this.actionText = defender.name + " blocks the attack of " + attacker.name + "!";
/* 350 */             playDelayedParry(timeNow + 500L, defender);
/*     */             break;
/*     */           case 2:
/* 353 */             this.actionText = attacker.name + " hits " + defender.name + " for " + (int)ma.damage + " damage!";
/* 354 */             playDelayedHit(timeNow + 500L, defender);
/*     */             break;
/*     */         } 
/*     */         
/* 358 */         attacker.faceEntity(defender);
/* 359 */         attacker.playAnim("fight_strike");
/*     */       }
/* 361 */       else if (action instanceof FightActions.RangedAction) {
/*     */         
/* 363 */         FightActions.RangedAction ra = (FightActions.RangedAction)action;
/* 364 */         ValreiEntity attacker = getEntity(ra.fighterId);
/* 365 */         ValreiEntity defender = getEntity(ra.defenderId);
/*     */ 
/*     */         
/* 368 */         long duration = shootArrow(attacker, defender, timeNow);
/* 369 */         switch (ra.success) {
/*     */           
/*     */           case 0:
/* 372 */             this.actionText = attacker.name + " misses when trying to shoot " + defender.name + "!";
/* 373 */             playDelayedParry(timeNow + duration, defender);
/*     */             break;
/*     */           case 1:
/* 376 */             this.actionText = defender.name + " evades the ranged attack of " + attacker.name + "!";
/* 377 */             playDelayedParry(timeNow + duration, defender);
/*     */             break;
/*     */           case 2:
/* 380 */             this.actionText = attacker.name + " shoots " + defender.name + " for " + (int)ra.damage + " damage!";
/* 381 */             playDelayedHit(timeNow + duration, defender);
/*     */             break;
/*     */         } 
/* 384 */         attacker.playAnim("fight_strike");
/* 385 */         attacker.faceEntity(defender);
/*     */       }
/* 387 */       else if (action instanceof FightActions.SpellAction) {
/*     */         
/* 389 */         FightActions.SpellAction sa = (FightActions.SpellAction)action;
/* 390 */         ValreiEntity attacker = getEntity(sa.fighterId);
/* 391 */         ValreiEntity defender = getEntity(sa.defenderId);
/*     */         
/* 393 */         if (sa.spellType == 0) {
/*     */           
/* 395 */           if (sa.damage > 0.0F) {
/* 396 */             this.actionText = attacker.name + " heals themselves for " + sa.damage + " hitpoints!";
/*     */           } else {
/* 398 */             this.actionText = attacker.name + " fails to heal themselves.";
/*     */           } 
/* 400 */         } else if (sa.spellType == 4) {
/*     */           
/* 402 */           this.actionText = attacker.name + " focuses on the fight better!";
/*     */         }
/* 404 */         else if (sa.spellType == 2) {
/*     */           
/* 406 */           if (sa.damage > 0.0F) {
/* 407 */             this.actionText = attacker.name + " casts a spell to enhance their armor!";
/*     */           } else {
/* 409 */             this.actionText = attacker.name + " fails to enhance their armor!";
/*     */           } 
/* 411 */         } else if (sa.spellType == 3) {
/*     */           
/* 413 */           if (sa.damage > 0.0F) {
/* 414 */             this.actionText = attacker.name + " focuses on defending against spells!";
/*     */           } else {
/* 416 */             this.actionText = attacker.name + " fails to focus on defending against spells!";
/*     */           } 
/* 418 */         } else if (sa.spellType == 1) {
/*     */ 
/*     */           
/* 421 */           long duration = shootSpell(attacker, defender);
/* 422 */           switch (sa.success) {
/*     */             
/*     */             case 0:
/* 425 */               this.actionText = attacker.name + " misses when trying to hit " + defender.name + " with a spell!";
/* 426 */               playDelayedParry(timeNow + duration, defender);
/*     */               break;
/*     */             case 1:
/* 429 */               this.actionText = defender.name + " blocks the spell of " + attacker.name + "!";
/* 430 */               playDelayedAnimation(timeNow + duration, defender, "fight_strike");
/*     */               break;
/*     */             case 2:
/* 433 */               this.actionText = attacker.name + " hits " + defender.name + " with a spell for " + (int)sa.damage + " damage!";
/* 434 */               playDelayedHit(timeNow + duration, defender);
/*     */               break;
/*     */           } 
/* 437 */           attacker.faceEntity(defender);
/*     */         } 
/* 439 */         attacker.playAnim("fight_strike");
/*     */       }
/* 441 */       else if (action instanceof FightActions.EndFightAction) {
/*     */         
/* 443 */         FightActions.EndFightAction efa = (FightActions.EndFightAction)action;
/* 444 */         ValreiEntity winner = getEntity(efa.winnerId);
/* 445 */         this.actionText = winner.name + " wins the fight!";
/* 446 */         winner.setPos(3.0F, 3.0F);
/* 447 */         winner.setRotation(0.0F);
/* 448 */         winner.playAnim("walk");
/* 449 */         for (Iterator<ValreiEntity> iterator = this.entities.iterator(); iterator.hasNext(); ) {
/*     */           
/* 451 */           ValreiEntity entity = iterator.next();
/* 452 */           if (entity.id != efa.winnerId) {
/*     */             
/* 454 */             entity.die();
/*     */             
/* 456 */             ValreiTask task = new ValreiTask(timeNow + 1000L, () -> this.entities.remove(entity));
/*     */ 
/*     */             
/* 459 */             this.tasks.add(task);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void playDelayedParry(long time, ValreiEntity entity) {
/* 468 */     ValreiTask task = new ValreiTask(time, () -> {
/*     */           entity.playAnim("dodge");
/*     */           
/*     */           playSound("sound.combat.parry" + (this.random.nextInt(3) + 1));
/*     */         });
/* 473 */     this.tasks.add(task);
/*     */   }
/*     */ 
/*     */   
/*     */   private void playDelayedHit(long time, ValreiEntity entity) {
/* 478 */     ValreiTask task = new ValreiTask(time, () -> {
/*     */           entity.playAnim("wounded");
/*     */           
/*     */           playSound("sound.combat.fleshhit" + (this.random.nextInt(3) + 1));
/*     */         });
/*     */     
/* 484 */     this.tasks.add(task);
/*     */   }
/*     */ 
/*     */   
/*     */   private void playDelayedAnimation(long time, ValreiEntity entity, String anim) {
/* 489 */     ValreiTask task = new ValreiTask(time, () -> entity.playAnim(anim));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 494 */     this.tasks.add(task);
/*     */   }
/*     */ 
/*     */   
/*     */   private long shootArrow(ValreiEntity attacker, ValreiEntity defender, long timeNow) {
/* 499 */     if (this.projectile != null)
/* 500 */       this.projectile = null; 
/* 501 */     float startX = xHexToWorld(attacker.x.getValue(this.actionFraction), attacker.y.getValue(this.actionFraction));
/* 502 */     float startY = yHexToWorld(attacker.x.getValue(this.actionFraction), attacker.y.getValue(this.actionFraction));
/* 503 */     float endX = xHexToWorld(defender.x.getValue(this.actionFraction), defender.y.getValue(this.actionFraction));
/* 504 */     float endY = yHexToWorld(defender.x.getValue(this.actionFraction), defender.y.getValue(this.actionFraction));
/*     */     
/* 506 */     long duration = (long)Math.sqrt(((endX - startX) * (endX - startX) + (endY - startY) * (endY - startY))) * 4L;
/* 507 */     this.projectile = new ValreiProjectile("model.arrow.shaft", System.currentTimeMillis(), duration, startX, startY);
/* 508 */     this.projectile.x.setValue(endX);
/* 509 */     this.projectile.y.setValue(endY);
/*     */     
/* 511 */     this.projectile.rot = (float)Math.toDegrees(Math.atan2((endX - startX), (endY - startY)));
/*     */     
/* 513 */     this.projectile.scaleX = 14.0F;
/* 514 */     this.projectile.scaleY = 40.0F;
/* 515 */     this.projectile.scaleZ = 40.0F;
/*     */     
/* 517 */     playSound("sound.arrow.shot");
/* 518 */     return duration;
/*     */   }
/*     */ 
/*     */   
/*     */   private long shootSpell(ValreiEntity attacker, ValreiEntity defender) {
/* 523 */     if (this.projectile != null)
/* 524 */       this.projectile = null; 
/* 525 */     float startX = xHexToWorld(attacker.x.getValue(this.actionFraction), attacker.y.getValue(this.actionFraction));
/* 526 */     float startY = yHexToWorld(attacker.x.getValue(this.actionFraction), attacker.y.getValue(this.actionFraction));
/* 527 */     float endX = xHexToWorld(defender.x.getValue(this.actionFraction), defender.y.getValue(this.actionFraction));
/* 528 */     float endY = yHexToWorld(defender.x.getValue(this.actionFraction), defender.y.getValue(this.actionFraction));
/*     */     
/* 530 */     long duration = (long)Math.sqrt(((endX - startX) * (endX - startX) + (endY - startY) * (endY - startY))) * 4L;
/* 531 */     this.projectile = new ValreiProjectile("model.spell.iceshard", System.currentTimeMillis(), duration, startX, startY);
/* 532 */     this.projectile.x.setValue(endX);
/* 533 */     this.projectile.y.setValue(endY);
/*     */     
/* 535 */     this.projectile.rot = (float)Math.toDegrees(Math.atan2((endX - startX), (endY - startY))) + 90.0F;
/*     */     
/* 537 */     this.projectile.scaleX = this.projectile.scaleY = this.projectile.scaleZ = 20.0F;
/*     */     
/* 539 */     playSound("sound.arrow.shot");
/* 540 */     return duration;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getActionText() {
/* 545 */     return this.actionText;
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiEntity getEntity(long id) {
/* 550 */     for (ValreiEntity e : this.entities) {
/*     */       
/* 552 */       if (e.id == id)
/* 553 */         return e; 
/*     */     } 
/* 555 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiEntity addEntity(long entityId, String entityName) {
/* 560 */     float scale = getEntityScale(entityId);
/* 561 */     String modelName = getEntityModelName(entityId);
/*     */     
/* 563 */     CreatureData cd = new CreatureData(entityId, modelName, entityName, (byte)0, 0.0F, 0.0F, 0.0F, 90.0F, 1, true, (byte)0, -10L, (byte)0);
/* 564 */     CreatureCellRenderable renderable = new CreatureCellRenderable(this.world, cd);
/*     */     
/* 566 */     this.cell.addRenderable((CellRenderable)renderable);
/* 567 */     renderable.initialize();
/*     */ 
/*     */     
/* 570 */     renderable.getVolume().set(-99999.0F, -99999.0F, -99999.0F, 99999.0F, 99999.0F, 99999.0F);
/*     */     
/* 572 */     ValreiEntity entity = new ValreiEntity(renderable, entityId, entityName);
/* 573 */     this.entities.add(entity);
/* 574 */     entity.scale = scale;
/* 575 */     if (this.entities.size() == 1) {
/*     */       
/* 577 */       entity.reallySetPos(1.0F, 1.0F);
/* 578 */       entity.reallySetRotation(-90.0F);
/*     */     }
/* 580 */     else if (this.entities.size() == 2) {
/*     */       
/* 582 */       entity.reallySetPos(5.0F, 5.0F);
/* 583 */       entity.reallySetRotation(90.0F);
/*     */     } 
/*     */     
/* 586 */     return entity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getEntityModelName(long entityId) {
/* 591 */     int id = (int)entityId;
/* 592 */     switch (id) {
/*     */       
/*     */       case 1:
/* 595 */         return "model.creature.humanoid.giant.manifestation";
/*     */       case 2:
/* 597 */         return "model.creature.humanoid.giant.juggernaut";
/*     */       case 3:
/* 599 */         return "model.creature.humanoid.giant.epiphany";
/*     */       case 4:
/* 601 */         return "model.creature.humanoid.giant.incarnation";
/*     */       case 5:
/* 603 */         return "model.creature.dragon.red";
/*     */       case 6:
/* 605 */         return "model.creature.humanoid.nogump.son";
/*     */       case 7:
/* 607 */         return "model.creature.humanoid.giant.forest";
/*     */       case 8:
/* 609 */         return "model.creature.humanoid.troll.standard";
/*     */       case 9:
/* 611 */         return "model.creature.humanoid.jackal.rift";
/*     */       case 10:
/* 613 */         return "model.creature.deathcrawler";
/*     */       case 11:
/* 615 */         return "model.creature.humanoid.human.spirit.wraith";
/*     */       case 12:
/* 617 */         return "model.creature.humanoid.nogump.son";
/*     */     } 
/* 619 */     return "model.creature.humanoid.avenger.light";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getEntityScale(long entityId) {
/* 625 */     int id = (int)entityId;
/* 626 */     switch (id) {
/*     */       
/*     */       case 1:
/* 629 */         return 1.0F;
/*     */       case 2:
/* 631 */         return 1.0F;
/*     */       case 3:
/* 633 */         return 2.0F;
/*     */       case 4:
/* 635 */         return 3.5F;
/*     */       case 5:
/* 637 */         return 6.0F;
/*     */       case 6:
/* 639 */         return 10.0F;
/*     */       case 7:
/* 641 */         return 5.0F;
/*     */       case 8:
/* 643 */         return 16.0F;
/*     */       case 9:
/* 645 */         return 13.0F;
/*     */       case 10:
/* 647 */         return 8.0F;
/*     */       case 11:
/* 649 */         return 15.0F;
/*     */       case 12:
/* 651 */         return 10.0F;
/*     */     } 
/* 653 */     return 2.5F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderFight() {
/* 660 */     for (ValreiEntity entity : this.entities) {
/*     */       
/* 662 */       if (!entity.renderable.getModelWrapper().isLoaded()) {
/*     */         return;
/*     */       }
/* 665 */       entity.renderable.getVolume().set(-99999.0F, -99999.0F, -99999.0F, 99999.0F, 99999.0F, 99999.0F);
/*     */       
/* 667 */       if (!(entity.renderable.getModelWrapper().getModelData() instanceof ColladaModelData)) {
/*     */         continue;
/*     */       }
/* 670 */       ColladaModelData cmd = (ColladaModelData)entity.renderable.getModelWrapper().getModelData();
/* 671 */       if (cmd != null) {
/* 672 */         cmd.setShouldBeRendered(true);
/*     */       }
/* 674 */       entity.renderable.applyAnim();
/*     */     } 
/*     */ 
/*     */     
/* 678 */     this.pipeline.clear(true, true, Color.ZERO, 1.0F);
/* 679 */     this.pipeline.setViewport(0, 0, this.offscreen.getWidth(), this.offscreen.getHeight());
/*     */     
/* 681 */     float aspect = this.offscreen.getWidth() / this.offscreen.getHeight();
/* 682 */     float fov = 90.0F;
/* 683 */     double maxSize = Math.max(this.offscreen.getHeight(), this.offscreen.getWidth()) / Math.min(this.offscreen.getHeight(), this.offscreen.getWidth());
/* 684 */     double vFovRad = 2.0D * Math.atan(Math.tan(Math.toRadians(fov) / 2.0D) * maxSize);
/* 685 */     fov = (float)Math.ceil(Math.toDegrees(vFovRad));
/*     */     
/* 687 */     this.fightQueue.getProjectionMatrix().perspectiveProjection(aspect, 90.0F, 0.01F, 10000.0F);
/*     */     
/* 689 */     Matrix view = new Matrix();
/*     */ 
/*     */     
/* 692 */     if (this.currentAction >= this.actions.size() - 1) {
/* 693 */       view.fromTranslationRotation(-95.0F, -20.0F + this.actionFraction * 40.0F, -100.8F + this.actionFraction * 50.0F, (float)Math.toRadians((60.0F - this.actionFraction * 20.0F)), (float)Math.toRadians(0.0D), (float)Math.toRadians(180.0D));
/*     */     } else {
/* 695 */       view.fromTranslationRotation(-95.0F, -20.0F, -100.8F, (float)Math.toRadians(60.0D), (float)Math.toRadians(0.0D), (float)Math.toRadians(180.0D));
/*     */     } 
/* 697 */     this.fightQueue.setViewMatrix(view);
/*     */     
/* 699 */     this.fightQueue.setPrimaryLightManager((MasterLightManager)this.lightManager);
/*     */     
/* 701 */     this.backgroundQueue.getProjectionMatrix().orthoProjection(0.0F, 1.0F, 1.0F, 0.0F, -1.0F, 1.0F);
/* 702 */     this.backgroundQueue.setViewMatrix(null);
/*     */     
/* 704 */     renderHexMap();
/*     */     
/* 706 */     for (ValreiEntity entity : this.entities) {
/*     */       
/* 708 */       entity.scale = getEntityScale(entity.id);
/* 709 */       Matrix mm = new Matrix(); mm.identity();
/*     */       
/* 711 */       float frac = Math.min(1.0F, Math.max(0.0F, this.actionFraction));
/*     */       
/* 713 */       float x = entity.x.getValue(frac);
/* 714 */       float y = entity.y.getValue(frac);
/* 715 */       mm.fromTranslationRotationAndNonUniformScale(xHexToWorld(x, y), 7.0F, yHexToWorld(x, y), 0.0F, (float)Math.toRadians(entity.rotation.getValue(frac)), 0.0F, entity.scale, entity.scale, entity.scale);
/*     */       
/* 717 */       entity.renderable.getModelWrapper()
/* 718 */         .render(this.fightQueue, mm, null, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */     } 
/*     */     
/* 721 */     if (this.projectile != null && this.projectile.renderable.isLoaded()) {
/*     */       
/* 723 */       Matrix model = new Matrix();
/* 724 */       float frac = this.projectile.fraction;
/* 725 */       model.fromTranslationRotationAndNonUniformScale(this.projectile.x.getValue(frac), 30.0F, this.projectile.y.getValue(frac), 0.0F, (float)Math.toRadians((this.projectile.rot + 90.0F)), 0.0F, this.projectile.scaleX, this.projectile.scaleY, this.projectile.scaleZ);
/* 726 */       this.projectile.renderable.getModelWrapper().render(this.fightQueue, model, null, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */     } 
/* 728 */     this.pipeline.flush();
/* 729 */     this.fightQueue.clear();
/* 730 */     this.backgroundQueue.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderHexMap() {
/* 735 */     for (int x = 0; x < 7; x++) {
/*     */       
/* 737 */       for (int y = 0; y < 7; y++) {
/*     */         
/* 739 */         if (x - y < 4)
/*     */         {
/* 741 */           if (x - y > -4) {
/*     */ 
/*     */             
/* 744 */             Primitive p = this.fightQueue.reservePrimitive();
/* 745 */             p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 746 */             p.vertex = Primitive.staticVertexSquareCentered2D;
/* 747 */             p.type = Primitive.Type.TRIANGLESTRIP;
/* 748 */             p.num = 2;
/* 749 */             p.texture[0] = (Texture)ResourceTextureLoader.getTexture("hex");
/* 750 */             p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 751 */             p.depthtest = Primitive.TestFunc.ALWAYS;
/* 752 */             p.twosided = true;
/* 753 */             p.nolight = true;
/* 754 */             p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 755 */             p.setColor(1.0F, 0.7F, 0.0F, 1.0F);
/*     */             
/* 757 */             Matrix m = this.hexModel[x][y];
/* 758 */             if (m == null) {
/*     */               
/* 760 */               this.hexModel[x][y] = m = new Matrix();
/* 761 */               m.fromTranslationRotationAndNonUniformScale((-15 * x + -16 * y), 5.0F, (-22 * x + y * 22), 0.0F, (float)Math.toRadians(90.0D), (float)Math.toRadians(90.0D), 15.0F, 15.0F, 15.0F);
/*     */             } 
/* 763 */             this.fightQueue.queue(p, m);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void loadActions(short[] actionIds, ByteBuffer[] actions) {
/* 771 */     for (int i = 0; i < actionIds.length; i++) {
/*     */       FightActions.MoveAction moveAction; FightActions.MeleeAction meleeAction; FightActions.RangedAction rangedAction; FightActions.SpellAction spellAction; FightActions.EndFightAction endFightAction;
/* 773 */       FightActions.FightAction action = null;
/* 774 */       ByteBuffer buffer = actions[i];
/* 775 */       switch (actionIds[i]) {
/*     */         
/*     */         case 2:
/* 778 */           moveAction = new FightActions.MoveAction(buffer.getLong(), buffer.getInt(), buffer.getInt());
/*     */           break;
/*     */         case 4:
/* 781 */           meleeAction = new FightActions.MeleeAction(buffer.getLong(), buffer.getLong(), buffer.get(), buffer.getFloat());
/*     */           break;
/*     */         case 5:
/* 784 */           rangedAction = new FightActions.RangedAction(buffer.getLong(), buffer.getLong(), buffer.get(), buffer.getFloat());
/*     */           break;
/*     */         case 6:
/*     */         case 7:
/* 788 */           spellAction = new FightActions.SpellAction(buffer.getLong(), buffer.getLong(), buffer.get(), buffer.get(), buffer.getFloat());
/*     */           break;
/*     */         case 8:
/* 791 */           endFightAction = new FightActions.EndFightAction(buffer.getLong());
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 797 */       if (endFightAction != null)
/*     */       {
/* 799 */         this.actions.add(endFightAction);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void playDelayedSound(String sound, long time) {
/* 806 */     ValreiTask task = new ValreiTask(time, () -> playSound(sound));
/*     */ 
/*     */ 
/*     */     
/* 810 */     this.tasks.add(task);
/*     */   }
/*     */ 
/*     */   
/*     */   private void playSound(String sound) {
/* 815 */     this.world.getSoundEngine().play(sound, (SoundSource)new FixedSoundSource(
/* 816 */           SoundEngine.getPlayerPosition().getX(0.0F), SoundEngine.getPlayerPosition().getY(0.0F), 0.0F), 1.0F, 5.0F, 1.0F, false, false);
/*     */   }
/*     */   
/*     */   public Texture getTexture() {
/* 820 */     return this.offscreen.getTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public static float xHexToWorld(float x, float y) {
/* 825 */     return -15.0F * x + -16.0F * y;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float yHexToWorld(float x, float y) {
/* 830 */     return -22.0F * x + y * 22.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSize(int width, int height) {
/* 835 */     this.offscreen.init(width, height, true, false, false, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 840 */     return this.offscreen.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 845 */     return this.offscreen.getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\fights\ValreiFightRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */