/*     */ package com.wurmonline.client.renderer.model.collada.animation;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.cell.AnimationTask;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationEffect;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationSound;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.sound.MovableSoundSource;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ 
/*     */ public final class ColladaAnimation
/*     */   implements AnimationData
/*     */ {
/*     */   public static final int LINEAR = 0;
/*     */   public static final int BEZIER = 1;
/*     */   private final String name;
/*     */   private KeyFrame[] keyFrames;
/*     */   private int[] interpolationTypes;
/*  23 */   private float lastFraction = 0.0F;
/*     */   
/*     */   private final ColladaModel model;
/*  26 */   private float lastModificationTime = 0.0F;
/*  27 */   private float animationTime = 0.0F;
/*     */ 
/*     */   
/*     */   private boolean updated = false;
/*     */ 
/*     */   
/*     */   private boolean blend = false;
/*     */ 
/*     */   
/*     */   private boolean shouldBlend = false;
/*     */   
/*  38 */   private float currentfraction = 0.0F;
/*  39 */   private float length = 0.0F;
/*     */ 
/*     */   
/*  42 */   private String blendAnimationName = "";
/*     */   private boolean blendBetween;
/*  44 */   private float blendingFraction = 1.0F;
/*     */   private boolean blendBetweenDone = true;
/*  46 */   private long lastFrame = System.nanoTime() / 1000000L;
/*     */   private boolean firstAnim = true;
/*  48 */   private Matrix4f[] animationMatrix = new Matrix4f[128];
/*  49 */   private boolean[] animationMatrixSet = new boolean[128];
/*     */ 
/*     */   
/*     */   private ColladaAnimationSound[] animSounds;
/*     */ 
/*     */   
/*     */   private ColladaAnimationEffect[] effect;
/*     */ 
/*     */   
/*     */   private final boolean animateCamera;
/*     */   
/*     */   private final boolean staticCamera;
/*     */   
/*     */   private float rootVectorLength;
/*     */   
/*     */   private Matrix4f rootBindMatrix;
/*     */   
/*     */   private int idleRandomNumber;
/*     */   
/*     */   boolean addThisToModel = false;
/*     */   
/*     */   private boolean animatePitchRoll;
/*     */   
/*     */   private boolean shouldLoop = false;
/*     */   
/*  74 */   private float loopStartTime = 0.0F;
/*  75 */   private float loopEndTime = 0.0F;
/*  76 */   private int loopCount = 0;
/*     */   
/*  78 */   private float blendFraction = 0.0F;
/*     */   
/*  80 */   private float blendIn = -1.0F;
/*  81 */   private float blendOut = -1.0F;
/*     */   
/*     */   private boolean showEquipmentInHands;
/*     */   
/*     */   private float animationSoundLength;
/*     */   private int whenToPlayAnimationSound;
/*     */   private boolean isPeriodic = false;
/*     */   
/*     */   public ColladaAnimation(String name, ColladaModel myModel, boolean animateCamera, boolean staticCamera) {
/*  90 */     this.name = name;
/*  91 */     this.model = myModel;
/*     */     
/*  93 */     this.blendBetween = false;
/*  94 */     this.animateCamera = animateCamera;
/*  95 */     this.staticCamera = staticCamera;
/*  96 */     this.rootVectorLength = 1.0F;
/*  97 */     this.rootBindMatrix = new Matrix4f();
/*     */     
/*  99 */     this.idleRandomNumber = 0;
/* 100 */     this.loopCount = 0;
/* 101 */     this.animatePitchRoll = false;
/*     */ 
/*     */ 
/*     */     
/* 105 */     if (name.equalsIgnoreCase("idle"))
/*     */     {
/* 107 */       addToModel();
/*     */     }
/*     */     
/* 110 */     this.showEquipmentInHands = true;
/* 111 */     this.animationSoundLength = 150.0F;
/* 112 */     setWhenToPlayAnimationSound(0);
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
/*     */   public ColladaAnimation(ColladaAnimation orig, ColladaModel myModel) {
/* 124 */     this.name = orig.name;
/* 125 */     this.model = myModel;
/*     */     
/* 127 */     if (orig.addThisToModel) {
/*     */       
/* 129 */       addToModel();
/*     */ 
/*     */     
/*     */     }
/* 133 */     else if (this.name.equalsIgnoreCase("idle")) {
/*     */       
/* 135 */       addToModel();
/*     */     } 
/*     */     
/* 138 */     this.keyFrames = orig.keyFrames;
/* 139 */     this.interpolationTypes = orig.interpolationTypes;
/* 140 */     this.blendBetween = false;
/*     */     
/* 142 */     if (orig.animSounds != null) {
/*     */       
/* 144 */       this.animSounds = new ColladaAnimationSound[orig.animSounds.length];
/* 145 */       for (int i = 0; i < this.animSounds.length; i++)
/*     */       {
/* 147 */         this.animSounds[i] = new ColladaAnimationSound(orig.animSounds[i]);
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (orig.effect != null) {
/*     */       
/* 153 */       this.effect = new ColladaAnimationEffect[orig.effect.length];
/* 154 */       for (int i = 0; i < this.effect.length; i++)
/*     */       {
/* 156 */         this.effect[i] = new ColladaAnimationEffect(orig.effect[i]);
/*     */       }
/*     */     } 
/*     */     
/* 160 */     this.animateCamera = orig.animateCamera;
/* 161 */     this.staticCamera = orig.staticCamera;
/* 162 */     this.rootVectorLength = orig.rootVectorLength;
/* 163 */     this.rootBindMatrix = orig.rootBindMatrix;
/*     */     
/* 165 */     this.idleRandomNumber = orig.idleRandomNumber;
/*     */     
/* 167 */     this.shouldLoop = orig.shouldLoop;
/* 168 */     this.loopStartTime = orig.loopStartTime;
/* 169 */     this.loopEndTime = orig.loopEndTime;
/* 170 */     this.loopCount = 0;
/*     */     
/* 172 */     this.blendIn = orig.blendIn;
/* 173 */     this.blendOut = orig.blendOut;
/* 174 */     this.animatePitchRoll = orig.animatePitchRoll;
/* 175 */     this.showEquipmentInHands = orig.showEquipmentInHands;
/* 176 */     this.animationSoundLength = orig.animationSoundLength;
/* 177 */     setWhenToPlayAnimationSound(orig.getWhenToPlayAnimationSound());
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setKeyFrames(KeyFrame[] newKeyFrames) {
/* 182 */     this.keyFrames = newKeyFrames;
/*     */   }
/*     */ 
/*     */   
/*     */   public final KeyFrame[] getKeyFrames() {
/* 187 */     return this.keyFrames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setInterpolationTypes(int[] types) {
/* 197 */     this.interpolationTypes = types;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int[] getInterpoletionTypes() {
/* 202 */     return this.interpolationTypes;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getLength() {
/* 208 */     if (this.length <= 0.0F) {
/*     */       
/* 210 */       if (this.keyFrames == null || this.keyFrames.length == 0)
/*     */       {
/* 212 */         return 0.0F;
/*     */       }
/*     */       
/* 215 */       if (shouldLoop() || this.isPeriodic) {
/* 216 */         this.length = this.keyFrames[this.keyFrames.length - 1].getTime();
/*     */       } else {
/* 218 */         this.length = this.keyFrames[this.keyFrames.length - 2].getTime();
/*     */       } 
/*     */     } 
/*     */     
/* 222 */     return this.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getStartTime() {
/* 228 */     if (this.keyFrames == null)
/* 229 */       return 0.0F; 
/* 230 */     return this.keyFrames[0].getTime();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getName() {
/* 236 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void apply(float time) {
/* 242 */     this.animationTime = time;
/* 243 */     setUpdated(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public float applyLoopingAction(World world, float t, AnimationTask task, int loopMax) {
/* 248 */     float timeToUse = 0.0F;
/* 249 */     float time = t;
/*     */ 
/*     */     
/* 252 */     float test = getLength() - time;
/*     */ 
/*     */     
/* 255 */     if (this.loopCount < loopMax) {
/*     */       
/* 257 */       if (test >= this.loopEndTime)
/*     */       {
/* 259 */         this.loopCount++;
/*     */         
/* 261 */         timeToUse = this.loopStartTime / getLength();
/*     */ 
/*     */         
/* 264 */         task.setEndTime(world.getSecondsPlayed() + getLength() - this.loopStartTime);
/*     */         
/* 266 */         resetInsideLoopSounds();
/* 267 */         resetAnimationEffect();
/*     */       }
/*     */       else
/*     */       {
/* 271 */         timeToUse = 1.0F - time / getLength();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 276 */       timeToUse = 1.0F - time / getLength();
/*     */     } 
/*     */     
/* 279 */     return timeToUse;
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 284 */     this.loopCount = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void applyLooping(float animOffset) {
/* 293 */     float animationLenght = getLength();
/* 294 */     float timeToUse = getAnimationTime();
/* 295 */     timeToUse *= animationLenght;
/*     */     
/* 297 */     if (this.firstAnim) {
/*     */       
/* 299 */       this.firstAnim = false;
/* 300 */       if (animOffset > 0.0F)
/*     */       {
/* 302 */         timeToUse = animationLenght / animOffset;
/*     */       }
/*     */     } 
/*     */     
/* 306 */     float delta = getDeltaTime();
/*     */     
/* 308 */     timeToUse += delta / 1000.0F;
/*     */     
/* 310 */     if (timeToUse >= animationLenght) {
/*     */       
/* 312 */       timeToUse -= animationLenght;
/*     */ 
/*     */       
/* 315 */       if (timeToUse >= animationLenght)
/*     */       {
/* 317 */         timeToUse = animOffset * animationLenght;
/*     */       }
/*     */     } 
/*     */     
/* 321 */     timeToUse /= animationLenght;
/*     */     
/* 323 */     setUpdated(true);
/* 324 */     this.animationTime = timeToUse;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void applyLoopingWithAnimationSound(World world, MovableSoundSource soundSource, float animOffset, float distanceFromPlayer) {
/* 329 */     float animationLenght = getLength();
/* 330 */     float timeToUse = getAnimationTime();
/* 331 */     timeToUse *= animationLenght;
/*     */     
/* 333 */     if (this.firstAnim) {
/*     */       
/* 335 */       this.firstAnim = false;
/* 336 */       if (animOffset > 0.0F)
/*     */       {
/* 338 */         timeToUse = animationLenght / animOffset;
/*     */       }
/*     */     } 
/*     */     
/* 342 */     float delta = getDeltaTime();
/*     */     
/* 344 */     timeToUse += delta / 1000.0F;
/*     */     
/* 346 */     if (timeToUse >= animationLenght) {
/*     */       
/* 348 */       timeToUse -= animationLenght;
/*     */ 
/*     */       
/* 351 */       if (timeToUse >= animationLenght)
/*     */       {
/* 353 */         timeToUse = animOffset * animationLenght;
/*     */       }
/*     */ 
/*     */       
/* 357 */       resetAnimationSounds();
/*     */     } 
/*     */     
/* 360 */     timeToUse /= animationLenght;
/*     */     
/* 362 */     setUpdated(true);
/* 363 */     this.animationTime = timeToUse;
/*     */ 
/*     */     
/* 366 */     if (distanceFromPlayer < getAnimationSoundLength())
/*     */     {
/* 368 */       playAnimationSound(world, soundSource, this.animationTime);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAnimationProperties(CellRenderable cellRenderable, float timeInSeconds) {
/* 374 */     if (this.animatePitchRoll)
/*     */     {
/* 376 */       if (getLength() > 0.0F) {
/*     */         
/* 378 */         float t = timeInSeconds / getLength();
/* 379 */         cellRenderable.animatePitchRoll(t);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAnimationEffect(World world, float timeInSeconds) {
/* 386 */     if (this.effect != null)
/*     */     {
/* 388 */       for (int i = 0; i < this.effect.length; i++)
/*     */       {
/* 390 */         this.effect[i].updateAnimationEffect(world, timeInSeconds);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetAnimationEffect() {
/* 397 */     if (this.effect != null)
/*     */     {
/* 399 */       for (int i = 0; i < this.effect.length; i++)
/*     */       {
/* 401 */         this.effect[i].reset();
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playAnimationSound(World world, MovableSoundSource fixedSoundSource, float timeInSeconds) {
/* 409 */     if (this.animSounds != null)
/*     */     {
/* 411 */       for (int i = 0; i < this.animSounds.length; i++)
/*     */       {
/* 413 */         this.animSounds[i].playSound(world, fixedSoundSource, timeInSeconds, this.whenToPlayAnimationSound);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void resetInsideLoopSounds() {
/* 420 */     if (this.animSounds != null)
/*     */     {
/* 422 */       for (int i = 0; i < this.animSounds.length; i++)
/*     */       {
/* 424 */         this.animSounds[i].resetIfInsideLoop(this.loopStartTime);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetAnimationSounds() {
/* 431 */     if (this.animSounds != null)
/*     */     {
/* 433 */       for (int i = 0; i < this.animSounds.length; i++)
/*     */       {
/* 435 */         this.animSounds[i].reset();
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
/*     */   private final float getDeltaTime() {
/* 447 */     long time = System.nanoTime() / 1000000L;
/* 448 */     long delta = time - this.lastFrame;
/* 449 */     this.lastFrame = time;
/*     */     
/* 451 */     return (float)delta;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addToModel() {
/* 457 */     this.addThisToModel = true;
/* 458 */     this.model.addToCurrentAnimations(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFromModel() {
/* 464 */     this.model.removeFromCurrentAnimations(this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final KeyFrame getCurrentKeyFrame(float time) {
/* 469 */     if (this.keyFrames == null) {
/* 470 */       return null;
/*     */     }
/* 472 */     int l = this.keyFrames.length;
/* 473 */     if (!shouldLoop() && !this.isPeriodic)
/* 474 */       l--; 
/* 475 */     for (int f = 0; f < l; f++) {
/*     */       
/* 477 */       if (this.keyFrames[f].getTime() > time) {
/*     */         
/* 479 */         if (f > 0)
/* 480 */           return this.keyFrames[f - 1]; 
/* 481 */         return this.keyFrames[0];
/*     */       } 
/*     */     } 
/* 484 */     if (time > this.keyFrames[l - 1].getTime())
/* 485 */       return this.keyFrames[l - 1]; 
/* 486 */     return this.keyFrames[0];
/*     */   }
/*     */ 
/*     */   
/*     */   protected final KeyFrame getNextKeyFrame(float time) {
/* 491 */     if (this.keyFrames == null) {
/* 492 */       return null;
/*     */     }
/* 494 */     int l = this.keyFrames.length;
/* 495 */     if (!shouldLoop() && !this.isPeriodic)
/* 496 */       l--; 
/* 497 */     for (int f = 0; f < l; f++) {
/*     */       
/* 499 */       if (this.keyFrames[f].getTime() > time) {
/*     */         
/* 501 */         if (f > 0)
/* 502 */           return this.keyFrames[f]; 
/* 503 */         return this.keyFrames[0];
/*     */       } 
/*     */     } 
/* 506 */     return this.keyFrames[0];
/*     */   }
/*     */ 
/*     */   
/*     */   final void setLastModificationTime(float time) {
/* 511 */     this.lastModificationTime = time;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getLastModificationTime() {
/* 516 */     return this.lastModificationTime;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setLastFraction(float newFraction) {
/* 521 */     this.lastFraction = newFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   final float getLastFraction() {
/* 526 */     return this.lastFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public final ColladaModel getModel() {
/* 531 */     return this.model;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getAnimationTime() {
/* 536 */     return this.animationTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getCurrentFraction() {
/* 541 */     return this.currentfraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrentFraction(float currentFraction) {
/* 546 */     this.currentfraction = currentFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShouldBlend(boolean shouldBlend) {
/* 551 */     this.shouldBlend = shouldBlend;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getShouldBlend() {
/* 556 */     return this.shouldBlend;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getBlendAnimationName() {
/* 561 */     return this.blendAnimationName;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean getBlendBetween() {
/* 566 */     return this.blendBetween;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBlendingFraction() {
/* 571 */     return this.blendingFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendingFraction(float blendingFraction) {
/* 576 */     this.blendingFraction = blendingFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlending(String blendAnimationName) {
/* 581 */     this.blendAnimationName = blendAnimationName;
/* 582 */     this.blendBetween = true;
/* 583 */     this.blendingFraction = 1.0F;
/* 584 */     this.blendBetweenDone = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetBlending() {
/* 589 */     this.blendAnimationName = "";
/* 590 */     this.blendBetween = false;
/* 591 */     this.blendingFraction = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBlendBetweenDone() {
/* 596 */     return this.blendBetweenDone;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendBetweenDone(boolean blendBetweenDone) {
/* 601 */     this.blendBetweenDone = blendBetweenDone;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlend(boolean blend) {
/* 610 */     this.blend = blend;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getBlend() {
/* 620 */     return this.blend;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnimSound(ColladaAnimationSound[] animSound) {
/* 625 */     this.animSounds = animSound;
/*     */   }
/*     */ 
/*     */   
/*     */   public ColladaAnimationSound[] getAnimSound() {
/* 630 */     return this.animSounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAnimateCamera() {
/* 636 */     return (Options.cameraBob.value() && !this.staticCamera && !Options.useGLSL.disabled());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateRootVectorLength() {
/* 644 */     Vector3f rootTranslation = this.rootBindMatrix.toTranslationVector();
/* 645 */     this.rootVectorLength = Math.abs(rootTranslation.y);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRootVectorLength() {
/* 650 */     return this.rootVectorLength;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRootBindMatrix(Matrix4f rootBindMatrix) {
/* 655 */     this.rootBindMatrix = rootBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getIdleRandomNumber() {
/* 660 */     return this.idleRandomNumber;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIdleRandomNumber(int idleRandomNumber) {
/* 665 */     this.idleRandomNumber = idleRandomNumber;
/*     */   }
/*     */ 
/*     */   
/*     */   public ColladaAnimationEffect[] getEffect() {
/* 670 */     return this.effect;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEffect(ColladaAnimationEffect[] effect) {
/* 675 */     this.effect = effect;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldLoop() {
/* 681 */     return this.shouldLoop;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLoopingProperties(boolean shouldLoop, float loopStartTime, float loopEndTime) {
/* 686 */     this.shouldLoop = shouldLoop;
/* 687 */     this.loopStartTime = loopStartTime;
/* 688 */     this.loopEndTime = loopEndTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendIn(float blendIn) {
/* 693 */     this.blendIn = blendIn;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendOut(float blendOut) {
/* 698 */     this.blendOut = blendOut;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBlendIn() {
/* 703 */     return this.blendIn;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBlendOut() {
/* 708 */     return this.blendOut;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBlendFraction() {
/* 713 */     return this.blendFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlendFraction(float blendFraction) {
/* 718 */     this.blendFraction = blendFraction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnimatePitchRoll(boolean animatePitchRoll) {
/* 723 */     this.animatePitchRoll = animatePitchRoll;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLoopStartTime() {
/* 728 */     return this.loopStartTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLoopEndTime() {
/* 733 */     return this.loopEndTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearAnimationMatrixSet() {
/* 738 */     for (int i = 0; i < this.animationMatrixSet.length; i++) {
/* 739 */       this.animationMatrixSet[i] = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public void setAnimationMatrix(int index, Matrix4f matrix) {
/* 744 */     if (index >= this.animationMatrix.length) {
/*     */       
/* 746 */       Matrix4f[] newMatrix = new Matrix4f[index + 32];
/* 747 */       boolean[] newSet = new boolean[index + 32];
/* 748 */       for (int i = 0; i < this.animationMatrix.length; i++) {
/*     */         
/* 750 */         newMatrix[i] = this.animationMatrix[i];
/* 751 */         newSet[i] = this.animationMatrixSet[i];
/*     */       } 
/* 753 */       this.animationMatrix = newMatrix;
/* 754 */       this.animationMatrixSet = newSet;
/*     */     } 
/* 756 */     if (this.animationMatrix[index] == null) {
/* 757 */       this.animationMatrix[index] = new Matrix4f(matrix);
/*     */     } else {
/* 759 */       this.animationMatrix[index].set(matrix);
/* 760 */     }  this.animationMatrixSet[index] = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getAnimationMatrix(int index) {
/* 765 */     if (index >= this.animationMatrix.length)
/* 766 */       return null; 
/* 767 */     return this.animationMatrixSet[index] ? this.animationMatrix[index] : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShowEquipmentInHands(boolean showEquipmentInHands) {
/* 772 */     this.showEquipmentInHands = showEquipmentInHands;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getShowEquipmentInHands() {
/* 777 */     return this.showEquipmentInHands;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAnimationSoundLength() {
/* 782 */     return this.animationSoundLength;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnimationSoundLength(float animationSoundLength) {
/* 787 */     this.animationSoundLength = animationSoundLength;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWhenToPlayAnimationSound() {
/* 792 */     return this.whenToPlayAnimationSound;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWhenToPlayAnimationSound(int whenToPlayAnimationSound) {
/* 797 */     this.whenToPlayAnimationSound = whenToPlayAnimationSound;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPeriodic(boolean periodic) {
/* 802 */     this.isPeriodic = periodic;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPeriodic() {
/* 807 */     return this.isPeriodic;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUpdated(boolean updated) {
/* 812 */     this.updated = updated;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUpdated() {
/* 817 */     return this.updated;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\ColladaAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */