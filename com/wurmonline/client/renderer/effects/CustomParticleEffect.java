/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.MobileModelRenderable;
/*     */ import com.wurmonline.client.renderer.cell.StaticModelRenderable;
/*     */ import com.wurmonline.client.renderer.particles.BatchParticleRenderer;
/*     */ import com.wurmonline.client.renderer.particles.CustomParticle;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CustomParticleEffect
/*     */   extends Effect
/*     */ {
/*     */   public static boolean batchRender = false;
/*     */   private final String name;
/*     */   private final String nullName;
/*     */   private float timeToAddparticles;
/*     */   private int minNumberOfParticles;
/*     */   private int maxNumberOfParticles;
/*     */   private boolean isLocal;
/*     */   private boolean useLighting = false;
/*     */   private Random random;
/*     */   private CustomParticle[] particleArray;
/*  48 */   private float xOffset = 0.0F;
/*  49 */   private float yOffset = 0.0F;
/*  50 */   private float zOffset = 0.0F;
/*     */   
/*     */   private CellRenderable cellRenderable;
/*     */   
/*     */   private boolean isInitialized = false;
/*     */   
/*     */   private boolean addonce = true;
/*     */   
/*  58 */   private float endTime = -1.0F;
/*     */   
/*     */   private boolean addParticles = true;
/*     */   
/*  62 */   private float cellrenderableXScale = 1.0F;
/*     */   
/*  64 */   private float cellrenderableYScale = 1.0F;
/*     */   
/*  66 */   private float cellrenderableZScale = 1.0F;
/*     */   
/*     */   private boolean sunLight = false;
/*     */   
/*     */   private float offsetRotation;
/*     */   
/*  72 */   private float finalBrightness = 1.0F;
/*     */   
/*     */   private boolean removeEffect = false;
/*     */   
/*     */   private boolean scaleParticleAfterRenderable = false;
/*     */   private final Matrix matrixLocal;
/*     */   private final Matrix matrixOffset;
/*     */   private final Matrix matrixModel;
/*  80 */   Vector nullPos = null;
/*     */   
/*  82 */   private float aliveTime = 0.0F;
/*  83 */   private float timeout = -1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  88 */   private float xEffectPosition = 0.0F;
/*  89 */   private float yEffectPosition = 0.0F;
/*  90 */   private float zEffectPosition = 0.0F; private float time; private float endTimer;
/*     */   private final float[][] textureCoords;
/*     */   private final float[] singleTexture;
/*     */   
/*  94 */   public CustomParticleEffect(World world, String name, String nullname) { super(world);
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
/* 268 */     this.time = 0.0F;
/* 269 */     this.endTimer = 0.0F;
/* 270 */     this.textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 277 */     this.singleTexture = new float[] { 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F }; this.name = name; this.nullName = nullname; this.matrixLocal = Matrix.createIdentity(); this.matrixOffset = Matrix.createIdentity(); this.matrixModel = Matrix.createIdentity(); } public CustomParticleEffect(World world, CustomParticleEffect original) { super(world); this.time = 0.0F; this.endTimer = 0.0F; this.textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } }; this.singleTexture = new float[] { 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F }; this.name = original.name; this.nullName = original.nullName; this.matrixLocal = Matrix.createIdentity(); this.matrixOffset = Matrix.createIdentity(); this.matrixModel = Matrix.createIdentity(); } public void delete() { if (this.particleArray != null)
/*     */       for (int i = 0; i < this.particleArray.length; i++) {
/*     */         if (this.particleArray[i] != null) {
/*     */           if (batchRender)
/*     */             ((BatchParticleRenderer)this.world.getWorldRenderer().getParticleRenderer()).removeCustomParticle(this.particleArray[i]);  this.particleArray[i].delete();
/*     */         } 
/*     */       }   this.particleArray = null; this.isInitialized = false; }
/*     */   public void initialize(World aWorld, CustomParticleEffectInfo effectInfo, CellRenderable cellrenderable1, int layer, float offsetRotation1) { setWorld(aWorld);
/*     */     initialize(effectInfo.isLocal(), effectInfo.getTextureName(), effectInfo.getAnimateTexture(), effectInfo.getTotalParticles(), effectInfo.getTimeToAddparticles(), effectInfo.getEndTime(), effectInfo.getMinNumberOfParticles(), effectInfo.getMaxNumberOfParticles(), effectInfo.getxPosition(), effectInfo.getyPosition(), effectInfo.getzPosition(), effectInfo.getStartRotation(), effectInfo.getMinStartSize(), effectInfo.getMaxStartSize(), effectInfo.getMinEndSize(), effectInfo.getMaxEndSize(), effectInfo.getMinLife(), effectInfo.getMaxLife(), effectInfo.getMinForceX(), effectInfo.getMaxForceX(), effectInfo.getMinForceY(), effectInfo.getMaxForceY(), effectInfo.getMinForceZ(), effectInfo.getMaxForceZ(), effectInfo.getMinForceRotation(), effectInfo.getMaxForceRotation(), effectInfo.getMinGravityX(), effectInfo.getMaxGravityX(), effectInfo.getMinGravityY(), effectInfo.getMaxGravityY(), effectInfo.getMinGravityZ(), effectInfo.getMaxGravityZ(), effectInfo.getStartR(), effectInfo.getStartG(), effectInfo.getStartB(), effectInfo.getStartA(), effectInfo.getEndR(), effectInfo.getEndG(), effectInfo.getEndB(), effectInfo.getEndA(), effectInfo.getBlendMode(), effectInfo.isSunLight(), cellrenderable1, layer, offsetRotation1, effectInfo.getScaleParticleAfterRenderable(), effectInfo.getFullTexture(), effectInfo.getColorChanges(), effectInfo.getSizeChanges()); }
/* 286 */   public boolean gameTick() { if (this.removeEffect || !Options.useAlphaParticles.value())
/*     */     {
/* 288 */       return false;
/*     */     }
/*     */     
/* 291 */     this.aliveTime += 0.041666668F;
/* 292 */     if (this.timeout > 0.0F && this.aliveTime >= this.timeout)
/*     */     {
/*     */       
/* 295 */       return false;
/*     */     }
/*     */     
/* 298 */     if (this.cellRenderable != null && this.cellRenderable.getCell() == null) {
/* 299 */       return false;
/*     */     }
/* 301 */     if (!this.isInitialized) {
/* 302 */       return true;
/*     */     }
/* 304 */     if (this.cellRenderable != null && !this.cellRenderable.getModelWrapper().isLoaded()) {
/* 305 */       return true;
/*     */     }
/* 307 */     int numberOfParticles = 0;
/*     */     
/* 309 */     calculateBrightness();
/*     */     
/* 311 */     if (this.cellRenderable != null) {
/*     */       
/* 313 */       if (this.nullPos == null || this.cellRenderable.getModelWrapper().hasAnimation()) {
/*     */         
/* 315 */         if (this.nullPos == null)
/* 316 */           this.nullPos = new Vector(); 
/* 317 */         this.cellRenderable.getModelWrapper().getModelData()
/* 318 */           .getNullOffset(this.nullName, this.nullPos);
/*     */       } 
/* 320 */       setScaleFromRenderable();
/* 321 */       this.xOffset = this.nullPos.vector[0] * this.cellrenderableXScale;
/* 322 */       this.yOffset = this.nullPos.vector[1] * this.cellrenderableYScale;
/* 323 */       this.zOffset = this.nullPos.vector[2] * this.cellrenderableZScale;
/*     */     } 
/*     */     
/* 326 */     if (this.addParticles) {
/*     */       
/* 328 */       this.time += 0.041666668F;
/*     */ 
/*     */ 
/*     */       
/* 332 */       if (this.timeToAddparticles == -1.0F) {
/*     */         
/* 334 */         if (this.addonce)
/*     */         {
/* 336 */           numberOfParticles = (int)getRandomFloatBetween(this.minNumberOfParticles, this.maxNumberOfParticles);
/*     */           
/* 338 */           this.addonce = false;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 343 */       else if (this.time > this.timeToAddparticles) {
/*     */         
/* 345 */         this.time = 0.0F;
/* 346 */         numberOfParticles = (int)getRandomFloatBetween(this.minNumberOfParticles, this.maxNumberOfParticles);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 351 */     int numberOfParticlesAlive = 0; int i;
/* 352 */     for (i = 0; i < this.particleArray.length; i++) {
/*     */       
/* 354 */       if (this.particleArray[i].isAlive()) {
/*     */         
/* 356 */         this.particleArray[i].setBrightness(this.finalBrightness);
/* 357 */         if (this.cellRenderable != null && !this.cellRenderable.wasVisible()) {
/*     */           
/* 359 */           this.particleArray[i].setIsVisible(false);
/*     */         }
/*     */         else {
/*     */           
/* 363 */           this.particleArray[i].setIsVisible(true);
/*     */         } 
/*     */         
/* 366 */         numberOfParticlesAlive++;
/*     */         
/* 368 */         if (this.cellRenderable != null)
/*     */         {
/* 370 */           if (this.scaleParticleAfterRenderable) {
/*     */             
/* 372 */             this.particleArray[i].setScaleX(this.cellrenderableXScale);
/* 373 */             this.particleArray[i].setScaleY(this.cellrenderableYScale);
/* 374 */             this.particleArray[i].setScaleZ(this.cellrenderableZScale);
/*     */           }
/*     */           else {
/*     */             
/* 378 */             this.particleArray[i].setScaleX(1.0F);
/* 379 */             this.particleArray[i].setScaleY(1.0F);
/* 380 */             this.particleArray[i].setScaleZ(1.0F);
/*     */           } 
/*     */           
/* 383 */           if (this.cellRenderable.getModelWrapper().isLoaded())
/*     */           {
/* 385 */             this.particleArray[i].setRotationY(this.cellRenderable.getRot() - this.offsetRotation);
/*     */           }
/*     */         }
/*     */         else
/*     */         {
/* 390 */           this.particleArray[i].setRotationY(this.offsetRotation);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 395 */       else if (numberOfParticles > 0) {
/*     */         
/* 397 */         this.particleArray[i].setIsAlive(true);
/* 398 */         this.particleArray[i].resetParticle();
/*     */         
/* 400 */         if (!this.isLocal) {
/*     */           
/* 402 */           if (this.cellRenderable != null)
/*     */           {
/*     */             
/* 405 */             this.particleArray[i].setRotationY(this.cellRenderable.getRot());
/* 406 */             float yr = (float)Math.toRadians(-this.particleArray[i].getRotationY());
/* 407 */             double xx = Math.cos(yr) * this.xOffset - Math.sin(yr) * this.zOffset;
/* 408 */             double zz = Math.cos(yr) * this.zOffset + Math.sin(yr) * this.xOffset;
/*     */             
/* 410 */             this.particleArray[i].setPosition(this.cellRenderable
/* 411 */                 .getXPos() + (float)xx, this.cellRenderable
/* 412 */                 .getHPos() + this.yOffset, this.cellRenderable
/* 413 */                 .getYPos() + (float)zz);
/*     */ 
/*     */             
/* 416 */             xx = Math.cos(yr) * this.particleArray[i].getForceX() - Math.sin(yr) * this.particleArray[i].getForceZ();
/* 417 */             zz = Math.cos(yr) * this.particleArray[i].getForceZ() + Math.sin(yr) * this.particleArray[i].getForceX();
/* 418 */             this.particleArray[i].setVelocity((float)xx, this.particleArray[i].getForceY(), (float)zz);
/*     */ 
/*     */             
/* 421 */             xx = Math.cos(yr) * this.particleArray[i].getStartGravityX() - Math.sin(yr) * this.particleArray[i].getStartGravityZ();
/* 422 */             zz = Math.cos(yr) * this.particleArray[i].getStartGravityZ() + Math.sin(yr) * this.particleArray[i].getStartGravityX();
/* 423 */             this.particleArray[i].setGravity((float)xx, this.particleArray[i].getStartGravityY(), (float)zz);
/*     */           }
/*     */           else
/*     */           {
/* 427 */             this.particleArray[i].setPosition(this.particleArray[i]
/* 428 */                 .getStartPositionX() + this.xOffset + this.xEffectPosition, this.particleArray[i]
/* 429 */                 .getStartPositionY() + this.yOffset + this.yEffectPosition, this.particleArray[i]
/* 430 */                 .getStartPositionZ() + this.zOffset + this.zEffectPosition);
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/* 437 */         else if (this.cellRenderable != null) {
/*     */           
/* 439 */           this.particleArray[i].setPosition(0.0F, 0.0F, 0.0F);
/*     */         } 
/*     */         
/* 442 */         numberOfParticles--;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 451 */     if (this.isLocal) {
/*     */       float xpos, ypos, zpos, yaw, pitch, roll;
/*     */ 
/*     */       
/* 455 */       if (this.cellRenderable != null) {
/*     */         
/* 457 */         xpos = this.cellRenderable.getXPos();
/* 458 */         ypos = this.cellRenderable.getHPos();
/* 459 */         zpos = this.cellRenderable.getYPos();
/*     */         
/* 461 */         if (this.cellRenderable instanceof StaticModelRenderable) {
/*     */           
/* 463 */           StaticModelRenderable renderable = (StaticModelRenderable)this.cellRenderable;
/* 464 */           roll = renderable.getRoll();
/* 465 */           pitch = renderable.getPitch();
/*     */         }
/* 467 */         else if (this.cellRenderable instanceof MobileModelRenderable) {
/*     */           
/* 469 */           MobileModelRenderable renderable = (MobileModelRenderable)this.cellRenderable;
/* 470 */           roll = renderable.getRoll();
/* 471 */           pitch = renderable.getPitch();
/*     */         }
/*     */         else {
/*     */           
/* 475 */           pitch = roll = 0.0F;
/*     */         } 
/* 477 */         yaw = this.cellRenderable.getRot();
/*     */       }
/*     */       else {
/*     */         
/* 481 */         xpos = this.xEffectPosition;
/* 482 */         ypos = this.yEffectPosition;
/* 483 */         zpos = this.zEffectPosition;
/* 484 */         pitch = roll = yaw = 0.0F;
/*     */       } 
/*     */ 
/*     */       
/* 488 */       if (yaw != 0.0F) {
/*     */         
/* 490 */         this.matrixLocal.fromTranslationRotation(xpos, ypos, zpos, 0.0F, (float)Math.toRadians(yaw), 0.0F);
/*     */       }
/*     */       else {
/*     */         
/* 494 */         this.matrixLocal.identity().setTranslation(xpos, ypos, zpos);
/*     */       } 
/*     */       
/* 497 */       if (pitch != 0.0F || roll != 0.0F) {
/*     */         
/* 499 */         this.matrixOffset.fromRotation((float)Math.toRadians(pitch), 0.0F, 0.0F);
/* 500 */         Matrix.mult(this.matrixLocal, this.matrixOffset, this.matrixModel);
/*     */         
/* 502 */         this.matrixOffset.fromRotation(0.0F, 0.0F, (float)Math.toRadians(roll));
/* 503 */         Matrix.mult(this.matrixModel, this.matrixOffset, this.matrixLocal);
/*     */       } 
/*     */       
/* 506 */       this.matrixOffset.identity().setTranslation(this.xOffset, this.yOffset, this.zOffset);
/* 507 */       Matrix.mult(this.matrixLocal, this.matrixOffset, this.matrixModel);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 513 */     for (i = 0; i < this.particleArray.length; i++) {
/*     */       
/* 515 */       if (this.particleArray[i].isAlive()) {
/* 516 */         this.particleArray[i].gameTick();
/*     */       }
/*     */     } 
/*     */     
/* 520 */     if (this.endTime != -1.0F) {
/*     */       
/* 522 */       this.endTimer += 0.041666668F;
/* 523 */       if (this.endTimer > this.endTime) {
/*     */         
/* 525 */         this.addParticles = false;
/* 526 */         if (numberOfParticlesAlive == 0) {
/*     */           
/* 528 */           this.endTimer = 0.0F;
/* 529 */           this.addonce = true;
/* 530 */           this.addParticles = true;
/*     */           
/* 532 */           return false;
/*     */         } 
/*     */       } 
/*     */     } 
/* 536 */     return true; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateBrightness() {
/* 541 */     if (this.sunLight)
/*     */     
/*     */     { 
/* 544 */       if (getLayer() >= 0)
/*     */       {
/* 546 */         float dayBr = Math.max(0.2F, 1.0F * getWorld().getSky().getDayFactor());
/* 547 */         float cloudBr = Math.max(0.4F, 1.0F - Weather.getInstance().getCloudiness());
/*     */         
/* 549 */         this.finalBrightness = Math.max(0.2F, dayBr * cloudBr);
/*     */       
/*     */       }
/*     */       else
/*     */       {
/* 554 */         this.finalBrightness = 0.2F;
/*     */       }
/*     */        }
/*     */     else
/*     */     
/* 559 */     { this.finalBrightness = 1.0F; }  }
/*     */   public void initialize(boolean isLocal1, String textureName, boolean animateTexture, int totalParticles, float timeToAddparticles1, float endTime1, int minNumberOfParticles1, int maxNumberOfParticles1, float xPosition, float yPosition, float zPosition, float startRotation, float minStartSize, float maxStartSize, float minEndSize, float maxEndSize, float minLife, float maxLife, float minForceX, float maxForceX, float minForceY, float maxForceY, float minForceZ, float maxForceZ, float minForceRotation, float maxForceRotation, float minGravityX, float maxGravityX, float minGravityY, float maxGravityY, float minGravityZ, float maxGravityZ, float startR, float startG, float startB, float startA, float endR, float endG, float endB, float endA, int blendMode, boolean hasSunLight, CellRenderable cellrenderable1, int layer, float offsetRotation1, boolean scaleAfterRenderable, boolean fullTexture, ArrayList<CustomParticleEffectInfo.TimedColorChange> colorChanges, ArrayList<CustomParticleEffectInfo.TimedSizeChange> sizeChanges) { delete(); this.isInitialized = true; this.timeToAddparticles = timeToAddparticles1; this.endTime = endTime1; this.minNumberOfParticles = minNumberOfParticles1; this.maxNumberOfParticles = maxNumberOfParticles1; this.isLocal = isLocal1; this.cellRenderable = cellrenderable1; this.sunLight = hasSunLight; this.offsetRotation = offsetRotation1; this.scaleParticleAfterRenderable = scaleAfterRenderable; setLayer(layer); if (!Options.useAlphaParticles.value()) { this.removeEffect = true; } else { if (this.cellRenderable != null)
/*     */         if (this.cellRenderable instanceof CreatureCellRenderable) { this.cellrenderableXScale = ((CreatureCellRenderable)this.cellRenderable).getXScale(); this.cellrenderableYScale = ((CreatureCellRenderable)this.cellRenderable).getHScale(); this.cellrenderableZScale = ((CreatureCellRenderable)this.cellRenderable).getYScale(); } else if (this.cellRenderable instanceof MobileModelRenderable) { this.cellrenderableXScale = ((MobileModelRenderable)this.cellRenderable).getXScale(); this.cellrenderableYScale = ((MobileModelRenderable)this.cellRenderable).getHScale(); this.cellrenderableZScale = ((MobileModelRenderable)this.cellRenderable).getYScale(); } else if (this.cellRenderable instanceof StaticModelRenderable) { this.cellrenderableXScale = ((StaticModelRenderable)this.cellRenderable).getScale(); this.cellrenderableYScale = ((StaticModelRenderable)this.cellRenderable).getScale(); this.cellrenderableZScale = ((StaticModelRenderable)this.cellRenderable).getScale(); }   this.random = new Random(); this.particleArray = new CustomParticle[totalParticles]; for (int i = 0; i < this.particleArray.length; i++) { float textureCoordToUse[], startSize = getRandomFloatBetween(minStartSize, maxStartSize); float endSize = getRandomFloatBetween(minEndSize, maxEndSize); float life = getRandomFloatBetween(minLife, maxLife); float forceX = getRandomFloatBetween(minForceX, maxForceX); float forceY = getRandomFloatBetween(minForceY, maxForceY); float forceZ = getRandomFloatBetween(minForceZ, maxForceZ); float gravityX = getRandomFloatBetween(minGravityX, maxGravityX); float gravityY = getRandomFloatBetween(minGravityY, maxGravityY); float gravityZ = getRandomFloatBetween(minGravityZ, maxGravityZ); float forceRotation = getRandomFloatBetween(minForceRotation, maxForceRotation); if (fullTexture) { textureCoordToUse = this.singleTexture; } else { textureCoordToUse = this.textureCoords[this.random.nextInt(4)]; }  this.particleArray[i] = new CustomParticle(getWorld(), this.isLocal, textureName, xPosition, yPosition, zPosition, startRotation, startSize, endSize, life, forceRotation, forceX, forceY, forceZ, gravityX, gravityY, gravityZ, startR, startG, startB, startA, endR, endG, endB, endA, blendMode, this.random, textureCoordToUse, colorChanges, sizeChanges, this.matrixModel); if (batchRender)
/*     */           ((BatchParticleRenderer)this.world.getWorldRenderer().getParticleRenderer()).addCustomParticle(this.particleArray[i]);  if (!fullTexture && animateTexture)
/*     */           this.particleArray[i].initializeUVAnimation(this.textureCoords);  }  }
/*     */      }
/* 565 */   public void attachToRenderable(CellRenderable cellRenderable1) { this.cellRenderable = cellRenderable1; } public void reset() { this.time = 0.0F;
/* 566 */     this.addonce = true; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/* 577 */     if (batchRender) {
/*     */       return;
/*     */     }
/*     */     
/* 581 */     if (this.removeEffect || !Options.useAlphaParticles.value()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 587 */     if (!this.isInitialized) {
/*     */       return;
/*     */     }
/* 590 */     float scaleX = this.scaleParticleAfterRenderable ? this.cellrenderableXScale : 1.0F;
/* 591 */     float scaleY = this.scaleParticleAfterRenderable ? this.cellrenderableYScale : 1.0F;
/* 592 */     float scaleZ = this.scaleParticleAfterRenderable ? this.cellrenderableZScale : 1.0F;
/*     */     
/* 594 */     for (int i = 0; i < this.particleArray.length; i++) {
/*     */       
/* 596 */       if (this.particleArray[i].isAlive())
/*     */       {
/* 598 */         this.particleArray[i].render(queue, this.matrixModel, this.finalBrightness, this.finalBrightness, this.finalBrightness, scaleX, scaleY, scaleZ, this.useLighting);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRandomFloatBetween(float min, float max) {
/* 614 */     return min + this.random.nextFloat() * (max - min);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 619 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNullName() {
/* 624 */     return this.nullName;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setScaleFromRenderable() {
/* 629 */     if (this.cellRenderable != null)
/*     */     {
/* 631 */       if (this.cellRenderable instanceof CreatureCellRenderable) {
/*     */         
/* 633 */         this.cellrenderableXScale = ((CreatureCellRenderable)this.cellRenderable).getXScale();
/* 634 */         this.cellrenderableYScale = ((CreatureCellRenderable)this.cellRenderable).getHScale();
/* 635 */         this.cellrenderableZScale = ((CreatureCellRenderable)this.cellRenderable).getYScale();
/*     */       }
/* 637 */       else if (this.cellRenderable instanceof MobileModelRenderable) {
/*     */         
/* 639 */         this.cellrenderableXScale = ((MobileModelRenderable)this.cellRenderable).getXScale();
/* 640 */         this.cellrenderableYScale = ((MobileModelRenderable)this.cellRenderable).getHScale();
/* 641 */         this.cellrenderableZScale = ((MobileModelRenderable)this.cellRenderable).getYScale();
/*     */       }
/* 643 */       else if (this.cellRenderable instanceof StaticModelRenderable) {
/*     */         
/* 645 */         this.cellrenderableXScale = ((StaticModelRenderable)this.cellRenderable).getScale();
/* 646 */         this.cellrenderableYScale = ((StaticModelRenderable)this.cellRenderable).getScale();
/* 647 */         this.cellrenderableZScale = ((StaticModelRenderable)this.cellRenderable).getScale();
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
/*     */   
/*     */   public void setPosition(float xPosition, float hPosition, float yPosition) {
/* 660 */     this.xEffectPosition = xPosition;
/* 661 */     this.yEffectPosition = hPosition;
/* 662 */     this.zEffectPosition = yPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeEffectInNextGameTick() {
/* 670 */     this.endTime = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean checkIfIgnoreContributionCulling(CellRenderable cellRenderable) {
/* 680 */     if (cellRenderable instanceof FenceData) {
/*     */       
/* 682 */       FenceData fence = (FenceData)cellRenderable;
/*     */ 
/*     */       
/* 685 */       if (fence.getType() == StructureConstantsEnum.FENCE_MAGIC_FIRE)
/*     */       {
/* 687 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 691 */     return false;
/*     */   }
/*     */   
/*     */   public void setTimeout(float timeout) {
/* 695 */     this.timeout = timeout;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\CustomParticleEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */