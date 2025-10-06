/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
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
/*     */ public class CustomParticle
/*     */ {
/*     */   private final World world;
/*     */   private String textureName;
/*     */   private ResourceTexture texture;
/*     */   private float size;
/*     */   private float life;
/*     */   private float velocityX;
/*     */   private float velocityY;
/*     */   private float velocityZ;
/*     */   private float velocityRotation;
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private float a;
/*     */   private float xPosition;
/*     */   private float yPosition;
/*     */   private float zPosition;
/*     */   private float rotation;
/*     */   private float animationTime;
/*     */   private float gravityX;
/*     */   private float gravityY;
/*     */   private float gravityZ;
/*     */   private boolean isAlive = false;
/*     */   private boolean isVisible = false;
/*     */   private boolean animateTexture = false;
/*     */   private final boolean isLocal;
/*     */   private float startPositionX;
/*     */   private float startPositionY;
/*     */   private float startPositionZ;
/*     */   private float startRotaion;
/*     */   private float startSize;
/*     */   private float endSize;
/*     */   private float maxLife;
/*     */   private float forceX;
/*     */   private float forceY;
/*     */   private float forceZ;
/*     */   private float forceRotation;
/*     */   private float startGravityX;
/*     */   private float startGravityY;
/*     */   private float startGravityZ;
/*     */   private float startR;
/*     */   private float startG;
/*     */   private float startB;
/*     */   private float startA;
/*     */   private float endR;
/*     */   private float endG;
/*     */   private float endB;
/*     */   private float endA;
/*     */   private float startAnimationTime;
/*     */   private final int blendMode;
/* 108 */   private float rotationY = 0.0F;
/*     */   
/* 110 */   private float scaleX = 1.0F;
/* 111 */   private float scaleY = 1.0F;
/* 112 */   private float scaleZ = 1.0F;
/*     */   
/*     */   private float brightness;
/*     */   
/*     */   private final Matrix matrix;
/*     */   private final Matrix matrixLocal;
/*     */   private final Matrix matrixParent;
/*     */   private VertexBuffer vbo;
/*     */   private float[][] textureCoords;
/* 121 */   private float[] textureCoord = null;
/*     */   
/* 123 */   private ArrayList<CustomParticleEffectInfo.TimedColorChange> colorChanges = null;
/* 124 */   private int currentColor = 0;
/*     */   
/* 126 */   private ArrayList<CustomParticleEffectInfo.TimedSizeChange> sizeChanges = null;
/* 127 */   private int currentSize = 0;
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
/*     */   private static VertexBuffer vboFan;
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
/*     */   private static VertexBuffer vboStrip;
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
/*     */   private static boolean initBuffers = true;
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
/*     */   private int animationCounter;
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
/*     */   public void delete() {
/* 232 */     this.matrix.delete();
/* 233 */     this.matrixLocal.delete();
/*     */   }
/*     */ 
/*     */   
/*     */   public void initializeUVAnimation(float[][] textureCoords1) {
/* 238 */     this.animateTexture = true;
/* 239 */     this.textureCoords = textureCoords1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 244 */     this.velocityX += this.gravityX;
/* 245 */     this.velocityY += this.gravityY;
/* 246 */     this.velocityZ += this.gravityZ;
/*     */     
/* 248 */     this.xPosition += this.velocityX;
/* 249 */     this.yPosition += this.velocityY;
/* 250 */     this.zPosition += this.velocityZ;
/*     */     
/* 252 */     this.rotation += this.velocityRotation;
/*     */     
/* 254 */     if (this.animateTexture)
/*     */     {
/* 256 */       animateTexture();
/*     */     }
/*     */     
/* 259 */     int nextColor = Math.min(this.currentColor + 1, this.colorChanges.size() - 1);
/* 260 */     float nextTime = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getTime();
/* 261 */     if (this.life >= nextTime) {
/*     */       
/* 263 */       this.currentColor++;
/* 264 */       nextColor = Math.min(this.currentColor + 1, this.colorChanges.size() - 1);
/*     */     } 
/* 266 */     float thisTime = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(this.currentColor)).getTime();
/* 267 */     nextTime = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getTime();
/* 268 */     float totalDiff = nextTime - thisTime;
/* 269 */     float currentTimeColors = this.life - thisTime;
/*     */     
/* 271 */     float interpValueColors = currentTimeColors / totalDiff;
/*     */     
/* 273 */     this.r = interp(((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(this.currentColor)).getR(), ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getR(), interpValueColors);
/* 274 */     this.g = interp(((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(this.currentColor)).getG(), ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getG(), interpValueColors);
/* 275 */     this.b = interp(((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(this.currentColor)).getB(), ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getB(), interpValueColors);
/* 276 */     this.a = interp(((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(this.currentColor)).getA(), ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(nextColor)).getA(), interpValueColors);
/*     */     
/* 278 */     int nextSize = Math.min(this.currentSize + 1, this.sizeChanges.size() - 1);
/* 279 */     float nextSizeTime = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(nextSize)).getTime();
/* 280 */     if (this.life >= nextSizeTime) {
/*     */       
/* 282 */       this.currentSize++;
/* 283 */       nextSize = Math.min(this.currentSize + 1, this.sizeChanges.size() - 1);
/*     */     } 
/* 285 */     float thisSizeTime = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(this.currentSize)).getTime();
/* 286 */     nextSizeTime = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(nextSize)).getTime();
/* 287 */     float totalSizeDiff = nextSizeTime - thisSizeTime;
/* 288 */     float currentTimeSize = this.life - thisSizeTime;
/*     */     
/* 290 */     float interpValueSize = currentTimeSize / totalSizeDiff;
/* 291 */     this.size = interp(((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(this.currentSize)).getSizeForSeed(this.currentSize), ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(nextSize)).getSizeForSeed(nextSize), interpValueSize);
/*     */     
/* 293 */     this.life += 0.041666668F;
/* 294 */     if (this.life >= this.maxLife)
/*     */     {
/* 296 */       this.isAlive = false;
/*     */     }
/*     */     
/* 299 */     float scl = this.size * 1.5F;
/* 300 */     this.matrixLocal.fromTranslationRotationAndNonUniformScale(this.xPosition, this.yPosition, this.zPosition, 
/*     */         
/* 302 */         (float)Math.toRadians(-this.world.getPlayerRotY()), (float)Math.toRadians((-this.world.getPlayerRotX() - (this.isLocal ? this.rotationY : 0.0F))), (float)Math.toRadians(this.rotation), scl * this.scaleX, scl * this.scaleY, scl * this.scaleZ);
/*     */ 
/*     */     
/* 305 */     if (this.matrixParent != null) {
/* 306 */       Matrix.mult(this.matrixParent, this.matrixLocal, this.matrix);
/*     */     } else {
/* 308 */       this.matrix.set(this.matrixParent);
/*     */     } 
/*     */   }
/* 311 */   public CustomParticle(World world, boolean isLocal, String textureName, float startPositionX, float startPositionY, float startPositionZ, float startRotation, float startSize, float endSize, float maxLife, float forceRotation, float forceX, float forceY, float forceZ, float gravityX, float gravityY, float gravityZ, float startR, float startG, float startB, float startA, float endR, float endG, float endB, float endA, int blendMode, Random random, float[] textureCoord, ArrayList<CustomParticleEffectInfo.TimedColorChange> colorChanges, ArrayList<CustomParticleEffectInfo.TimedSizeChange> sizeChanges, Matrix matrixParent) { this.animationCounter = 0; this.world = world; this.isLocal = isLocal; this.textureName = textureName; this.matrix = Matrix.createIdentity(); this.matrixLocal = Matrix.createIdentity(); this.matrixParent = matrixParent; this.startPositionX = startPositionX; this.startPositionY = startPositionY; this.startPositionZ = startPositionZ; this.startRotaion = startRotation; this.startSize = startSize; this.endSize = endSize; this.maxLife = maxLife; this.forceRotation = forceRotation; this.forceX = forceX; this.forceY = forceY; this.forceZ = forceZ; this.startGravityX = gravityX; this.startGravityY = gravityY; this.startGravityZ = gravityZ; this.startR = startR; this.startG = startG; this.startB = startB; this.startA = startA; this.endR = endR; this.endG = endG; this.endB = endB; this.endA = endA; this.blendMode = blendMode; this.textureCoord = textureCoord; this.colorChanges = colorChanges; if (this.colorChanges != null) { Collections.sort(this.colorChanges); this.currentColor = 0; }
/*     */      this.sizeChanges = sizeChanges; if (this.sizeChanges != null) {
/*     */       Collections.sort(this.sizeChanges); this.currentSize = 0;
/* 314 */     }  this.size = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(0)).getSizeForSeed(0L); this.life = 0.0F; this.gravityX = this.startGravityX; this.gravityY = this.startGravityY; this.gravityZ = this.startGravityZ; this.velocityX = forceX; this.velocityY = forceY; this.velocityZ = forceZ; this.velocityRotation = forceRotation; this.r = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getR(); this.g = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getG(); this.b = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getB(); this.a = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getA(); this.xPosition = startPositionX; this.yPosition = startPositionY; this.zPosition = startPositionZ; this.rotation = startRotation; setTexture(textureName); this.startAnimationTime = random.nextFloat(); this.animationTime = this.startAnimationTime; } private void animateTexture() { if (this.textureCoords != null) {
/*     */       
/* 316 */       this.animationTime += 0.041666668F;
/* 317 */       if (this.animationTime > 0.06F) {
/*     */ 
/*     */         
/* 320 */         this.animationTime = 0.0F;
/* 321 */         this.animationCounter++;
/*     */         
/* 323 */         if (this.animationCounter >= this.textureCoords.length)
/*     */         {
/* 325 */           this.animationCounter = 0;
/*     */         }
/*     */         
/* 328 */         this.textureCoord = this.textureCoords[this.animationCounter];
/*     */       } 
/*     */     }  }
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
/*     */   @Deprecated
/*     */   public final void render(Queue queue, Matrix modelMatrix, float sunR, float sunG, float sunB, float xScaleOffset, float yScaleOffset, float zScaleOffset, boolean useLighting) {
/* 343 */     Primitive p = queue.reservePrimitive();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 348 */     p.twosided = true;
/* 349 */     p.depthwrite = false;
/* 350 */     p.depthtest = Primitive.TestFunc.LESSEQUAL;
/*     */     
/* 352 */     p.lightManager = null;
/* 353 */     p.nolight = !useLighting;
/*     */     
/* 355 */     if (this.blendMode == 1) {
/*     */       
/* 357 */       p.blendmode = Primitive.BlendMode.ALPHAADD;
/* 358 */       p.lightManager = null;
/* 359 */       p.nofog = true;
/*     */     }
/* 361 */     else if (this.blendMode == 2) {
/*     */       
/* 363 */       p.blendmode = Primitive.BlendMode.INVERT;
/*     */     }
/*     */     else {
/*     */       
/* 367 */       p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 368 */       p.nofog = true;
/*     */     } 
/*     */     
/* 371 */     p.r = this.r * sunR;
/* 372 */     p.g = this.g * sunG;
/* 373 */     p.b = this.b * sunB;
/* 374 */     p.a = this.a;
/* 375 */     p.texture[0] = (Texture)this.texture;
/*     */     
/* 377 */     if (this.vbo != null) {
/*     */       
/* 379 */       p.type = Primitive.Type.QUADS;
/* 380 */       p.num = 1;
/* 381 */       p.vertex = this.vbo;
/* 382 */       p.index = null;
/* 383 */       p.program = null;
/* 384 */       queue.queue(p, this.matrix);
/*     */     }
/*     */     else {
/*     */       
/* 388 */       Primitive pfan = queue.reservePrimitive();
/* 389 */       pfan.copyFromExceptBuffers(p);
/* 390 */       pfan.type = Primitive.Type.TRIANGLEFAN;
/* 391 */       pfan.num = 10;
/* 392 */       pfan.vertex = vboFan;
/* 393 */       pfan.index = null;
/* 394 */       pfan.program = null;
/* 395 */       queue.queue(pfan, this.matrix);
/*     */       
/* 397 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 398 */       p.num = 20;
/* 399 */       p.vertex = vboStrip;
/* 400 */       p.index = null;
/* 401 */       p.program = null;
/* 402 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsAlive(boolean isAlive) {
/* 408 */     this.isAlive = isAlive;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 413 */     return this.isAlive;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsVisible(boolean isVisible) {
/* 418 */     this.isVisible = isVisible;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isVisible() {
/* 423 */     return this.isVisible;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetParticle() {
/* 428 */     this.size = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(0)).getSizeForSeed(0L);
/* 429 */     this.currentSize = 0;
/* 430 */     this.life = 0.0F;
/* 431 */     this.velocityX = this.forceX;
/* 432 */     this.velocityY = this.forceY;
/* 433 */     this.velocityZ = this.forceZ;
/*     */     
/* 435 */     this.r = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getR();
/* 436 */     this.g = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getG();
/* 437 */     this.b = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getB();
/* 438 */     this.a = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getA();
/* 439 */     this.currentColor = 0;
/* 440 */     this.xPosition = this.startPositionX;
/* 441 */     this.yPosition = this.startPositionY;
/* 442 */     this.zPosition = this.startPositionZ;
/*     */     
/* 444 */     this.gravityX = this.startGravityX;
/* 445 */     this.gravityY = this.startGravityY;
/* 446 */     this.gravityZ = this.startGravityZ;
/*     */     
/* 448 */     this.rotation = this.startRotaion;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float xPosition, float yPosition, float zPosition) {
/* 453 */     this.xPosition = xPosition;
/* 454 */     this.yPosition = yPosition;
/* 455 */     this.zPosition = zPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVelocity(float xVelocity, float yVelocity, float zVelocity) {
/* 460 */     this.velocityX = xVelocity;
/* 461 */     this.velocityY = yVelocity;
/* 462 */     this.velocityZ = zVelocity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setGravity(float xGravity, float yGravity, float zGravity) {
/* 467 */     this.gravityX = xGravity;
/* 468 */     this.gravityY = yGravity;
/* 469 */     this.gravityZ = zGravity;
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
/*     */   public void resetParticle(String textureName, float startPositionX, float startPositionY, float startPositionZ, float startSize, float endSize, float maxLife, float forceRotation, float forceX, float forceY, float forceZ, float gravityX, float gravityY, float gravityZ, float startR, float startG, float startB, float startA, float endR, float endG, float endB, float endA) {
/* 484 */     this.startPositionX = startPositionX;
/* 485 */     this.startPositionY = startPositionY;
/* 486 */     this.startPositionZ = startPositionZ;
/*     */     
/* 488 */     this.startSize = startSize;
/* 489 */     this.endSize = endSize;
/*     */     
/* 491 */     this.maxLife = maxLife;
/*     */     
/* 493 */     this.forceRotation = forceRotation;
/* 494 */     this.forceX = forceX;
/* 495 */     this.forceY = forceY;
/* 496 */     this.forceZ = forceZ;
/*     */     
/* 498 */     this.gravityX = gravityX;
/* 499 */     this.gravityY = gravityY;
/* 500 */     this.gravityZ = gravityZ;
/*     */     
/* 502 */     this.startR = startR;
/* 503 */     this.startG = startG;
/* 504 */     this.startB = startB;
/* 505 */     this.startA = startA;
/*     */     
/* 507 */     this.endR = endR;
/* 508 */     this.endB = endG;
/* 509 */     this.endG = endB;
/* 510 */     this.endA = endA;
/*     */ 
/*     */     
/* 513 */     this.size = ((CustomParticleEffectInfo.TimedSizeChange)this.sizeChanges.get(0)).getSizeForSeed(0L);
/* 514 */     this.currentSize = 0;
/* 515 */     this.life = 0.0F;
/* 516 */     this.velocityX = forceX;
/* 517 */     this.velocityY = forceY;
/* 518 */     this.velocityZ = forceZ;
/* 519 */     this.velocityRotation = forceRotation;
/* 520 */     this.r = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getR();
/* 521 */     this.g = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getG();
/* 522 */     this.b = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getB();
/* 523 */     this.a = ((CustomParticleEffectInfo.TimedColorChange)this.colorChanges.get(0)).getA();
/* 524 */     this.currentColor = 0;
/* 525 */     this.xPosition = startPositionX;
/* 526 */     this.yPosition = startPositionY;
/* 527 */     this.zPosition = startPositionZ;
/* 528 */     this.gravityX = this.startGravityX;
/* 529 */     this.gravityY = this.startGravityY;
/* 530 */     this.gravityZ = this.startGravityZ;
/*     */     
/* 532 */     this.rotation = 0.0F;
/* 533 */     if (this.textureName != null && textureName != null && !this.textureName.equals(textureName))
/*     */     {
/* 535 */       setTexture(textureName);
/*     */     }
/*     */     
/* 538 */     this.textureName = textureName;
/* 539 */     this.animationTime = this.startAnimationTime;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void setTexture(String texture) {
/* 544 */     this.texture = ResourceTextureLoader.getTexture(texture);
/*     */   }
/*     */ 
/*     */   
/*     */   public final ResourceTexture getTexture() {
/* 549 */     return this.texture;
/*     */   }
/*     */ 
/*     */   
/*     */   private final float interp(float x, float y, float t) {
/* 554 */     return (y - x) * t + x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getTexCoords() {
/* 559 */     return this.textureCoord;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getMatrix() {
/* 564 */     return this.matrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getBlendMode() {
/* 569 */     return this.blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSize() {
/* 574 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/* 579 */     return this.xPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/* 584 */     return this.yPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getZ() {
/* 589 */     return this.zPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getR() {
/* 594 */     return this.r;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getG() {
/* 599 */     return this.g;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getB() {
/* 604 */     return this.b;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getA() {
/* 609 */     return this.a;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartPositionX() {
/* 614 */     return this.startPositionX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartPositionY() {
/* 619 */     return this.startPositionY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartPositionZ() {
/* 624 */     return this.startPositionZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getForceX() {
/* 629 */     return this.forceX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getForceY() {
/* 634 */     return this.forceY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getForceZ() {
/* 639 */     return this.forceZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartGravityX() {
/* 644 */     return this.startGravityX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartGravityY() {
/* 649 */     return this.startGravityY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getStartGravityZ() {
/* 654 */     return this.startGravityZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotationY() {
/* 659 */     return this.rotationY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotationY(float rotationY) {
/* 664 */     this.rotationY = rotationY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScaleX(float scaleX) {
/* 669 */     this.scaleX = scaleX;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScaleY(float scaleY) {
/* 674 */     this.scaleY = scaleY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScaleZ(float scaleZ) {
/* 679 */     this.scaleZ = scaleZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBrightness(float brightness) {
/* 684 */     this.brightness = brightness;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightness() {
/* 689 */     return this.brightness;
/*     */   }
/*     */ 
/*     */   
/*     */   private synchronized void buildBuffers() {
/* 694 */     if (!initBuffers)
/*     */       return; 
/* 696 */     initBuffers = false;
/*     */     
/* 698 */     vboFan = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 12, true, false, true, false, false, 2, 0, false, true);
/* 699 */     vboStrip = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 22, true, false, true, false, false, 2, 0, false, true);
/*     */     
/* 701 */     FloatBuffer vfan = vboFan.lock();
/* 702 */     vfan.put(0.0F); vfan.put(0.0F); vfan.put(0.0F);
/* 703 */     vfan.put(0.0F); vfan.put(0.0F); vfan.put(1.0F);
/* 704 */     vfan.put(0.5F); vfan.put(0.5F);
/*     */     
/* 706 */     for (int dir = 0; dir <= 10; dir++) {
/*     */       
/* 708 */       float x = (float)Math.sin((dir / 10.0F) * Math.PI * 2.0D);
/* 709 */       float y = (float)Math.cos((dir / 10.0F) * Math.PI * 2.0D);
/* 710 */       vfan.put(x * 0.5F); vfan.put(y * 0.5F); vfan.put(0.0F);
/* 711 */       vfan.put(x * 0.72F); vfan.put(y * 0.72F); vfan.put(0.72F);
/* 712 */       vfan.put(0.5F + x / 4.0F); vfan.put(0.5F - y / 4.0F);
/*     */     } 
/* 714 */     vboFan.unlock();
/*     */     
/* 716 */     FloatBuffer vstrip = vboStrip.lock();
/*     */     
/* 718 */     for (int i = 0; i <= 10; i++) {
/*     */       
/* 720 */       float x = (float)Math.sin((i / 10.0F) * Math.PI * 2.0D);
/* 721 */       float y = (float)Math.cos((i / 10.0F) * Math.PI * 2.0D);
/* 722 */       vstrip.put(x * 0.5F); vstrip.put(y * 0.5F); vstrip.put(0.0F);
/* 723 */       vstrip.put(x * 0.72F); vstrip.put(y * 0.72F); vstrip.put(0.72F);
/* 724 */       vstrip.put(0.5F + x / 4.0F); vstrip.put(0.5F - y / 4.0F);
/*     */       
/* 726 */       float nx = x;
/* 727 */       float ny = y;
/* 728 */       x *= 2.0F;
/* 729 */       y *= 2.0F;
/* 730 */       if (x > 1.0F) {
/*     */         
/* 732 */         y /= x;
/* 733 */         x /= x;
/*     */       } 
/* 735 */       if (y > 1.0F) {
/*     */         
/* 737 */         x /= y;
/* 738 */         y /= y;
/*     */       } 
/* 740 */       if (x < -1.0F) {
/*     */         
/* 742 */         y /= -x;
/* 743 */         x /= -x;
/*     */       } 
/* 745 */       if (y < -1.0F) {
/*     */         
/* 747 */         x /= -y;
/* 748 */         y /= -y;
/*     */       } 
/* 750 */       vstrip.put(x); vstrip.put(y); vstrip.put(0.0F);
/* 751 */       vstrip.put(nx); vstrip.put(ny); vstrip.put(0.0F);
/* 752 */       vstrip.put(0.5F + x / 2.0F); vstrip.put(0.5F - y / 2.0F);
/*     */     } 
/* 754 */     vboStrip.unlock();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\CustomParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */