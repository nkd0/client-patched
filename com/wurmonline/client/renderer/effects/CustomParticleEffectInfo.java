/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ public class CustomParticleEffectInfo
/*     */ {
/*     */   private final boolean isLocal;
/*     */   private final String textureName;
/*     */   private final boolean animateTexture;
/*     */   private final int totalParticles;
/*     */   private final float timeToAddparticles;
/*     */   private final float endTime;
/*     */   private final int minNumberOfParticles;
/*     */   private final int maxNumberOfParticles;
/*     */   private final float xPosition;
/*     */   private final float yPosition;
/*     */   private final float zPosition;
/*     */   private final float startRotation;
/*     */   private final float minStartSize;
/*     */   private final float maxStartSize;
/*     */   private final float minEndSize;
/*     */   private final float maxEndSize;
/*     */   private final float minLife;
/*     */   private final float maxLife;
/*     */   private final float minForceX;
/*     */   private final float maxForceX;
/*     */   private final float minForceY;
/*     */   private final float maxForceY;
/*     */   private final float minForceZ;
/*     */   private final float maxForceZ;
/*     */   private final float minForceRotation;
/*     */   private final float maxForceRotation;
/*     */   private final float minGravityX;
/*     */   private final float maxGravityX;
/*     */   private final float minGravityY;
/*     */   private final float maxGravityY;
/*     */   private final float minGravityZ;
/*     */   private final float maxGravityZ;
/*     */   private final float startR;
/*     */   private final float startG;
/*     */   private final float startB;
/*     */   private final float startA;
/*     */   private final float endR;
/*     */   private final float endG;
/*     */   private final float endB;
/*     */   private final float endA;
/*     */   private final int blendMode;
/*     */   private final boolean sunLight;
/*     */   private final boolean scaleParticleAfterRenderable;
/*     */   private final boolean fullTexture;
/*     */   private final ArrayList<TimedColorChange> colorChanges;
/*     */   private final ArrayList<TimedSizeChange> sizeChanges;
/*  55 */   private static final Random random = new Random();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   CustomParticleEffectInfo(boolean isLocal, String textureName, boolean animateTexture, int totalParticles, float timeToAddparticles, float endTime, int minNumberOfParticles, int maxNumberOfParticles, float xPosition, float yPosition, float zPosition, float startRotation, float minStartSize, float maxStartSize, float minEndSize, float maxEndSize, float minLife, float maxLife, float minForceX, float maxForceX, float minForceY, float maxForceY, float minForceZ, float maxForceZ, float minForceRotation, float maxForceRotation, float minGravityX, float maxGravityX, float minGravityY, float maxGravityY, float minGravityZ, float maxGravityZ, float startR, float startG, float startB, float startA, float endR, float endG, float endB, float endA, int blendMode, boolean sunLight, boolean scaleParticleAfterRenderable, boolean fullTexture, ArrayList<TimedColorChange> colorChanges, ArrayList<TimedSizeChange> sizeChanges) {
/*  69 */     this.isLocal = isLocal;
/*  70 */     this.textureName = textureName;
/*  71 */     this.animateTexture = animateTexture;
/*  72 */     this.totalParticles = totalParticles;
/*  73 */     this.timeToAddparticles = timeToAddparticles;
/*  74 */     this.endTime = endTime;
/*  75 */     this.minNumberOfParticles = minNumberOfParticles;
/*  76 */     this.maxNumberOfParticles = maxNumberOfParticles;
/*  77 */     this.xPosition = xPosition;
/*  78 */     this.yPosition = yPosition;
/*  79 */     this.zPosition = zPosition;
/*  80 */     this.startRotation = startRotation;
/*  81 */     this.minStartSize = minStartSize;
/*  82 */     this.maxStartSize = maxStartSize;
/*  83 */     this.minEndSize = minEndSize;
/*  84 */     this.maxEndSize = maxEndSize;
/*  85 */     this.minLife = minLife;
/*  86 */     this.maxLife = maxLife;
/*  87 */     this.minForceX = minForceX;
/*  88 */     this.maxForceX = maxForceX;
/*  89 */     this.minForceY = minForceY;
/*  90 */     this.maxForceY = maxForceY;
/*  91 */     this.minForceZ = minForceZ;
/*  92 */     this.maxForceZ = maxForceZ;
/*  93 */     this.minForceRotation = minForceRotation;
/*  94 */     this.maxForceRotation = maxForceRotation;
/*  95 */     this.minGravityX = minGravityX;
/*  96 */     this.maxGravityX = maxGravityX;
/*  97 */     this.minGravityY = minGravityY;
/*  98 */     this.maxGravityY = maxGravityY;
/*  99 */     this.minGravityZ = minGravityZ;
/* 100 */     this.maxGravityZ = maxGravityZ;
/* 101 */     this.startR = startR;
/* 102 */     this.startG = startG;
/* 103 */     this.startB = startB;
/* 104 */     this.startA = startA;
/* 105 */     this.endR = endR;
/* 106 */     this.endG = endG;
/* 107 */     this.endB = endB;
/* 108 */     this.endA = endA;
/* 109 */     this.blendMode = blendMode;
/* 110 */     this.sunLight = sunLight;
/* 111 */     this.scaleParticleAfterRenderable = scaleParticleAfterRenderable;
/* 112 */     this.fullTexture = fullTexture;
/* 113 */     this.colorChanges = colorChanges;
/* 114 */     this.sizeChanges = sizeChanges;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isLocal() {
/* 119 */     return this.isLocal;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getTextureName() {
/* 124 */     return this.textureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean getAnimateTexture() {
/* 129 */     return this.animateTexture;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getTotalParticles() {
/* 134 */     return this.totalParticles;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getTimeToAddparticles() {
/* 139 */     return this.timeToAddparticles;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getEndTime() {
/* 144 */     return this.endTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getMinNumberOfParticles() {
/* 149 */     return this.minNumberOfParticles;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getMaxNumberOfParticles() {
/* 154 */     return this.maxNumberOfParticles;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getxPosition() {
/* 159 */     return this.xPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getyPosition() {
/* 164 */     return this.yPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getzPosition() {
/* 169 */     return this.zPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getStartRotation() {
/* 174 */     return this.startRotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinStartSize() {
/* 179 */     return this.minStartSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxStartSize() {
/* 184 */     return this.maxStartSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinEndSize() {
/* 189 */     return this.minEndSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxEndSize() {
/* 194 */     return this.maxEndSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinLife() {
/* 199 */     return this.minLife;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxLife() {
/* 204 */     return this.maxLife;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinForceX() {
/* 209 */     return this.minForceX;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxForceX() {
/* 214 */     return this.maxForceX;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinForceY() {
/* 219 */     return this.minForceY;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxForceY() {
/* 224 */     return this.maxForceY;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinForceZ() {
/* 229 */     return this.minForceZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxForceZ() {
/* 234 */     return this.maxForceZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinForceRotation() {
/* 239 */     return this.minForceRotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxForceRotation() {
/* 244 */     return this.maxForceRotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinGravityX() {
/* 249 */     return this.minGravityX;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxGravityX() {
/* 254 */     return this.maxGravityX;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinGravityY() {
/* 259 */     return this.minGravityY;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxGravityY() {
/* 264 */     return this.maxGravityY;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMinGravityZ() {
/* 269 */     return this.minGravityZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getMaxGravityZ() {
/* 274 */     return this.maxGravityZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getStartR() {
/* 279 */     return this.startR;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getStartG() {
/* 284 */     return this.startG;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getStartB() {
/* 289 */     return this.startB;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getStartA() {
/* 294 */     return this.startA;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getEndR() {
/* 299 */     return this.endR;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getEndG() {
/* 304 */     return this.endG;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getEndB() {
/* 309 */     return this.endB;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getEndA() {
/* 314 */     return this.endA;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getBlendMode() {
/* 319 */     return this.blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isSunLight() {
/* 324 */     return this.sunLight;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getScaleParticleAfterRenderable() {
/* 329 */     return this.scaleParticleAfterRenderable;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getFullTexture() {
/* 334 */     return this.fullTexture;
/*     */   }
/*     */ 
/*     */   
/*     */   public ArrayList<TimedColorChange> getColorChanges() {
/* 339 */     return this.colorChanges;
/*     */   }
/*     */ 
/*     */   
/*     */   public ArrayList<TimedSizeChange> getSizeChanges() {
/* 344 */     return this.sizeChanges;
/*     */   }
/*     */   
/*     */   public static class TimedColorChange
/*     */     implements Comparable<TimedColorChange>
/*     */   {
/*     */     float r;
/*     */     float g;
/*     */     
/*     */     public TimedColorChange(float time, float r, float g, float b, float a) {
/* 354 */       this.r = r;
/* 355 */       this.g = g;
/* 356 */       this.b = b;
/* 357 */       this.a = a;
/* 358 */       this.time = time;
/*     */     }
/*     */     float b; float a; float time;
/*     */     public float getR() {
/* 362 */       return this.r;
/*     */     }
/*     */     
/*     */     public float getG() {
/* 366 */       return this.g;
/*     */     }
/*     */     
/*     */     public float getB() {
/* 370 */       return this.b;
/*     */     }
/*     */     
/*     */     public float getA() {
/* 374 */       return this.a;
/*     */     }
/*     */     
/*     */     public float getTime() {
/* 378 */       return this.time;
/*     */     }
/*     */ 
/*     */     
/*     */     public int compareTo(TimedColorChange o) {
/* 383 */       if (this.time < o.time) return -1; 
/* 384 */       if (this.time > o.time) return 1; 
/* 385 */       return 0;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class TimedSizeChange
/*     */     implements Comparable<TimedSizeChange> {
/*     */     float minSize;
/*     */     float maxSize;
/*     */     float time;
/*     */     
/*     */     public TimedSizeChange(float time, float minSize, float maxSize) {
/* 396 */       this.minSize = minSize;
/* 397 */       this.maxSize = maxSize;
/* 398 */       this.time = time;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getMinSize() {
/* 403 */       return this.minSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getMaxSize() {
/* 408 */       return this.maxSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getTime() {
/* 413 */       return this.time;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getSizeForSeed(long seed) {
/* 418 */       float diff = this.maxSize - this.minSize;
/* 419 */       CustomParticleEffectInfo.random.setSeed(seed);
/* 420 */       return this.minSize + CustomParticleEffectInfo.random.nextFloat() * diff;
/*     */     }
/*     */ 
/*     */     
/*     */     public int compareTo(TimedSizeChange o) {
/* 425 */       if (this.time < o.time) return -1; 
/* 426 */       if (this.time > o.time) return 1; 
/* 427 */       return 0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\CustomParticleEffectInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */