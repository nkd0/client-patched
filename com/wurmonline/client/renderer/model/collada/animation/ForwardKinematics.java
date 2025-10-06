/*     */ package com.wurmonline.client.renderer.model.collada.animation;
/*     */ 
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix3f;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ForwardKinematics
/*     */ {
/*     */   private static final float BLEND_SPEED = 5.0F;
/*  15 */   private final Quaternion previusQuaternion = new Quaternion();
/*  16 */   private final Quaternion nextQuaternion = new Quaternion();
/*  17 */   private final Quaternion resultQuaternion = new Quaternion();
/*     */   
/*  19 */   private final Vector3f previusTranslation = new Vector3f();
/*  20 */   private final Vector3f nextTranslation = new Vector3f();
/*  21 */   private final Vector3f resultTranslation = new Vector3f();
/*     */   
/*  23 */   private final Vector3f oldScaleXFactor = new Vector3f();
/*  24 */   private final Vector3f oldScaleYFactor = new Vector3f();
/*  25 */   private final Vector3f oldScaleZFactor = new Vector3f();
/*     */   
/*  27 */   private final Vector3f newScaleXFactor = new Vector3f();
/*  28 */   private final Vector3f newScaleYFactor = new Vector3f();
/*  29 */   private final Vector3f newScaleZFactor = new Vector3f();
/*     */   
/*  31 */   private final Vector3f previusScale = new Vector3f();
/*  32 */   private final Vector3f nextScale = new Vector3f();
/*  33 */   private final Vector3f resultScale = new Vector3f();
/*     */   
/*  35 */   private final Matrix3f calculatingMatrix = new Matrix3f();
/*     */   
/*  37 */   private final Quaternion legRotation = new Quaternion();
/*  38 */   private final Matrix4f legRotationMatrix = new Matrix4f();
/*     */   
/*  40 */   private final Quaternion torsoRotation = new Quaternion();
/*  41 */   private final Matrix4f torsoRotationMatrix = new Matrix4f();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int torsoRotateCounter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateForwardKinematics(float time, ColladaAnimation animation, boolean onlyBlendAndHisChildren, boolean allExceptBlendAndHisChildren, boolean animateCamera) {
/*  74 */     float length = animation.getLength();
/*     */     
/*  76 */     while (time > 1.0F)
/*     */     {
/*  78 */       time--;
/*     */     }
/*  80 */     float currentPosition = time * length;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     animation.setLastModificationTime(time);
/*  87 */     animation.clearAnimationMatrixSet();
/*  88 */     ColladaModel model = animation.getModel();
/*  89 */     KeyFrame currentFrame = animation.getCurrentKeyFrame(currentPosition);
/*  90 */     KeyFrame nextFrame = animation.getNextKeyFrame(currentPosition);
/*     */     
/*  92 */     if (currentFrame == null || nextFrame == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  97 */     if (!currentFrame.equals(nextFrame)) {
/*     */ 
/*     */       
/* 100 */       float fraction = (currentPosition - currentFrame.getTime()) / (nextFrame.getTime() - currentFrame.getTime());
/*     */       
/* 102 */       for (int i = 0; i < Math.min(currentFrame.getJointNum(), nextFrame.getJointNum()); i++) {
/*     */         
/* 104 */         Joint joint = model.getJoint(currentFrame.getJointIds()[i]);
/*     */         
/* 106 */         if (joint != null) {
/*     */           
/* 108 */           if (!animateCamera)
/*     */           {
/* 110 */             if (joint.getName().equals("NullCamera0")) {
/*     */               continue;
/*     */             }
/*     */           }
/*     */ 
/*     */           
/* 116 */           if (onlyBlendAndHisChildren) {
/*     */             
/* 118 */             if (!joint.isBlendOrChildOfBlend())
/*     */             {
/*     */               continue;
/*     */             }
/*     */           }
/* 123 */           else if (allExceptBlendAndHisChildren) {
/*     */             
/* 125 */             if (joint.isBlendOrChildOfBlend()) {
/*     */               continue;
/*     */             }
/*     */           } 
/*     */           
/* 130 */           joint.getAnimationMatrix().setIdentity();
/*     */ 
/*     */           
/* 133 */           currentFrame.getTransformation(i).toRotationMatrix(this.calculatingMatrix);
/* 134 */           this.previusQuaternion.fromRotationMatrix(this.calculatingMatrix);
/*     */           
/* 136 */           nextFrame.getTransformation(i).toRotationMatrix(this.calculatingMatrix);
/* 137 */           this.nextQuaternion.fromRotationMatrix(this.calculatingMatrix);
/*     */           
/* 139 */           this.resultQuaternion.set(0.0F, 0.0F, 0.0F, 0.0F);
/*     */           
/* 141 */           if (this.previusQuaternion.equals(this.nextQuaternion)) {
/*     */             
/* 143 */             joint.getAnimationMatrix().setRotationQuaternion(this.nextQuaternion);
/*     */           }
/*     */           else {
/*     */             
/* 147 */             this.resultQuaternion.slerp(this.previusQuaternion, this.nextQuaternion, fraction);
/* 148 */             joint.getAnimationMatrix().setRotationQuaternion(this.resultQuaternion);
/*     */           } 
/*     */ 
/*     */           
/* 152 */           currentFrame.getTransformation(i).toTranslationVector(this.previusTranslation);
/* 153 */           nextFrame.getTransformation(i).toTranslationVector(this.nextTranslation);
/*     */           
/* 155 */           this.resultTranslation.set(0.0F, 0.0F, 0.0F);
/* 156 */           if (this.previusTranslation.equals(this.nextTranslation)) {
/*     */             
/* 158 */             joint.getAnimationMatrix().setTranslation(this.nextTranslation);
/*     */           }
/*     */           else {
/*     */             
/* 162 */             this.previusTranslation.x += fraction * (this.nextTranslation.x - this.previusTranslation.x);
/* 163 */             this.previusTranslation.y += fraction * (this.nextTranslation.y - this.previusTranslation.y);
/* 164 */             this.previusTranslation.z += fraction * (this.nextTranslation.z - this.previusTranslation.z);
/*     */             
/* 166 */             joint.getAnimationMatrix().setTranslation(this.resultTranslation);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 173 */           float rootVector = model.getRootVectorLength();
/* 174 */           float animationRootVector = animation.getRootVectorLength();
/*     */           
/* 176 */           float scale = 1.0F;
/*     */           
/* 178 */           if (animationRootVector == 0.0F && rootVector == 0.0F) {
/*     */             
/* 180 */             scale = 1.0F;
/*     */           }
/* 182 */           else if (animationRootVector == 0.0F) {
/*     */             
/* 184 */             scale = rootVector;
/*     */           }
/* 186 */           else if (rootVector == 0.0F) {
/*     */             
/* 188 */             scale = 1.0F / animationRootVector;
/*     */           }
/*     */           else {
/*     */             
/* 192 */             scale = rootVector / animationRootVector;
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 197 */           if (joint.getName().equalsIgnoreCase("Root")) {
/*     */             
/* 199 */             Matrix4f tMatrix = joint.getAnimationMatrix();
/* 200 */             float tx = tMatrix.m03 * scale;
/* 201 */             float ty = tMatrix.m13 * scale;
/* 202 */             float tz = tMatrix.m23 * scale;
/* 203 */             joint.getAnimationMatrix().setTranslation(tx, ty, tz);
/*     */           }
/*     */           else {
/*     */             
/* 207 */             Matrix4f bindOffset = joint.getBindmatrixOffset();
/* 208 */             if (bindOffset != null) {
/* 209 */               joint.getAnimationMatrix().setTranslation(bindOffset.m03, bindOffset.m13, bindOffset.m23);
/*     */             }
/*     */           } 
/*     */           
/* 213 */           this.oldScaleXFactor.set((currentFrame.getTransformation(i)).m00, 
/* 214 */               (currentFrame.getTransformation(i)).m10, 
/* 215 */               (currentFrame.getTransformation(i)).m20);
/* 216 */           this.oldScaleYFactor.set((currentFrame.getTransformation(i)).m01, 
/* 217 */               (currentFrame.getTransformation(i)).m11, 
/* 218 */               (currentFrame.getTransformation(i)).m21);
/* 219 */           this.oldScaleZFactor.set((currentFrame.getTransformation(i)).m02, 
/* 220 */               (currentFrame.getTransformation(i)).m12, 
/* 221 */               (currentFrame.getTransformation(i)).m22);
/*     */           
/* 223 */           this.newScaleXFactor.set((nextFrame.getTransformation(i)).m00, 
/* 224 */               (nextFrame.getTransformation(i)).m10, 
/* 225 */               (nextFrame.getTransformation(i)).m20);
/* 226 */           this.newScaleYFactor.set((nextFrame.getTransformation(i)).m01, 
/* 227 */               (nextFrame.getTransformation(i)).m11, 
/* 228 */               (nextFrame.getTransformation(i)).m21);
/* 229 */           this.newScaleZFactor.set((nextFrame.getTransformation(i)).m02, 
/* 230 */               (nextFrame.getTransformation(i)).m12, 
/* 231 */               (nextFrame.getTransformation(i)).m22);
/*     */           
/* 233 */           this.previusScale.x = this.oldScaleXFactor.length();
/* 234 */           this.previusScale.y = this.oldScaleYFactor.length();
/* 235 */           this.previusScale.z = this.oldScaleZFactor.length();
/*     */           
/* 237 */           this.nextScale.x = this.newScaleXFactor.length();
/* 238 */           this.nextScale.y = this.newScaleYFactor.length();
/* 239 */           this.nextScale.z = this.newScaleZFactor.length();
/*     */           
/* 241 */           if (!this.previusScale.equals(this.nextScale)) {
/*     */             
/* 243 */             this.previusScale.x += fraction * (this.nextScale.x - this.previusScale.x);
/*     */             
/* 245 */             this.previusScale.y += fraction * (this.nextScale.y - this.previusScale.y);
/*     */             
/* 247 */             this.previusScale.z += fraction * (this.nextScale.z - this.previusScale.z);
/*     */ 
/*     */             
/* 250 */             joint.setBindMatrixScale(this.resultScale);
/*     */             
/* 252 */             (joint.getAnimationMatrix()).m00 *= this.resultScale.x;
/* 253 */             (joint.getAnimationMatrix()).m10 *= this.resultScale.x;
/* 254 */             (joint.getAnimationMatrix()).m20 *= this.resultScale.x;
/*     */             
/* 256 */             (joint.getAnimationMatrix()).m01 *= this.resultScale.y;
/* 257 */             (joint.getAnimationMatrix()).m11 *= this.resultScale.y;
/* 258 */             (joint.getAnimationMatrix()).m21 *= this.resultScale.y;
/*     */             
/* 260 */             (joint.getAnimationMatrix()).m02 *= this.resultScale.z;
/* 261 */             (joint.getAnimationMatrix()).m12 *= this.resultScale.z;
/* 262 */             (joint.getAnimationMatrix()).m22 *= this.resultScale.z;
/*     */           }
/*     */           else {
/*     */             
/* 266 */             joint.setBindMatrixScale(this.nextScale);
/* 267 */             (joint.getAnimationMatrix()).m00 *= this.nextScale.x;
/* 268 */             (joint.getAnimationMatrix()).m10 *= this.nextScale.x;
/* 269 */             (joint.getAnimationMatrix()).m20 *= this.nextScale.x;
/*     */             
/* 271 */             (joint.getAnimationMatrix()).m01 *= this.nextScale.y;
/* 272 */             (joint.getAnimationMatrix()).m11 *= this.nextScale.y;
/* 273 */             (joint.getAnimationMatrix()).m21 *= this.nextScale.y;
/*     */             
/* 275 */             (joint.getAnimationMatrix()).m02 *= this.nextScale.z;
/* 276 */             (joint.getAnimationMatrix()).m12 *= this.nextScale.z;
/* 277 */             (joint.getAnimationMatrix()).m22 *= this.nextScale.z;
/* 278 */             joint.setBindMatrixScale(this.nextScale);
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 283 */           animation.setAnimationMatrix(joint.getBoneIndex(), joint.getAnimationMatrix());
/*     */         } 
/*     */         continue;
/*     */       } 
/* 287 */       model.setUpdateSkinning(true);
/* 288 */       animation.setShouldBlend(true);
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
/*     */   public void blendBetweenAnimation(ColladaAnimation animationToBlendFrom, ColladaAnimation animationToBlendTo, boolean onlyBlendAndHisChildren, boolean allExceptBlendAndHisChildren) {
/*     */     float fraction1;
/* 304 */     if (!animationToBlendTo.getModel().equals(animationToBlendFrom.getModel())) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 310 */     float delta = CellRenderable.getWorld().getFrameDelta();
/*     */ 
/*     */     
/* 313 */     ColladaModel model = animationToBlendTo.getModel();
/*     */     
/* 315 */     if (onlyBlendAndHisChildren) {
/*     */       
/* 317 */       model.setBodyBlendingFraction(model.getBodyBlendingFraction() - delta * 5.0F);
/* 318 */       fraction1 = Math.max(0.0F, model.getBodyBlendingFraction());
/*     */     }
/*     */     else {
/*     */       
/* 322 */       model.setLegsBlendingFraction(model.getLegsBlendingFraction() - delta * 5.0F);
/* 323 */       fraction1 = Math.max(0.0F, model.getLegsBlendingFraction());
/*     */     } 
/*     */     
/* 326 */     if (fraction1 == 0.0F) {
/*     */       
/* 328 */       animationToBlendFrom.resetBlending();
/* 329 */       animationToBlendFrom.setBlendBetweenDone(true);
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
/*     */ 
/*     */ 
/*     */     
/* 346 */     blendAnimation(animationToBlendTo, animationToBlendFrom, model, fraction1, onlyBlendAndHisChildren, allExceptBlendAndHisChildren);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void blendAnimation(ColladaAnimation animation1, ColladaAnimation animation2) {
/* 353 */     if (!animation1.getModel().equals(animation2.getModel())) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 359 */     ColladaModel model = animation1.getModel();
/*     */ 
/*     */ 
/*     */     
/* 363 */     if (animation2.getBlendIn() == -1.0F)
/*     */     {
/* 365 */       animation2.setBlendIn(animation2.getLength() * 0.2F);
/*     */     }
/* 367 */     if (animation2.getBlendOut() == -1.0F)
/*     */     {
/* 369 */       animation2.setBlendOut(animation2.getLength() * 0.8F);
/*     */     }
/*     */ 
/*     */     
/* 373 */     float blendIn = animation2.getBlendIn() / animation2.getLength();
/* 374 */     float blendOut = animation2.getBlendOut() / animation2.getLength();
/*     */     
/* 376 */     float blendInLenght = animation2.getBlendIn();
/* 377 */     float blendOutLenght = animation2.getLength() - animation2.getBlendOut();
/*     */     
/* 379 */     float blendMultiplier = 0.033333335F;
/*     */     
/* 381 */     if (animation2.getCurrentFraction() < blendIn) {
/*     */       
/* 383 */       animation2.setBlendFraction(animation2.getBlendFraction() + 0.033333335F / blendInLenght);
/* 384 */       animation2.setBlendFraction(Math.min(animation2.getBlendFraction(), 1.0F));
/*     */     }
/* 386 */     else if (animation2.getCurrentFraction() > blendOut) {
/*     */       
/* 388 */       animation2.setBlendFraction(animation2.getBlendFraction() - 0.033333335F / blendOutLenght);
/* 389 */       animation2.setBlendFraction(Math.max(animation2.getBlendFraction(), 0.0F));
/*     */     }
/*     */     else {
/*     */       
/* 393 */       animation2.setBlendFraction(1.0F);
/*     */     } 
/*     */     
/* 396 */     blendAnimation(animation1, animation2, model, animation2.getBlendFraction(), false, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void blendAnimation(ColladaAnimation animation1, ColladaAnimation animation2, ColladaModel model, float fraction1, boolean onlyBlendAndHisChildren, boolean allExceptBlendAndHisChildren) {
/* 403 */     if (!animation1.getAnimateCamera() && animation2.getAnimateCamera()) {
/*     */       
/* 405 */       model.setCameraFraction(fraction1);
/*     */     }
/* 407 */     else if (animation1.getAnimateCamera() && !animation2.getAnimateCamera()) {
/*     */       
/* 409 */       model.setCameraFraction(1.0F - fraction1);
/*     */     } 
/*     */     
/* 412 */     for (Joint joint : model.getJointByIndexArr()) {
/*     */       
/* 414 */       if (onlyBlendAndHisChildren)
/*     */       {
/* 416 */         if (!joint.isBlendOrChildOfBlend()) {
/*     */           continue;
/*     */         }
/*     */       }
/* 420 */       if (allExceptBlendAndHisChildren)
/*     */       {
/* 422 */         if (joint.isBlendOrChildOfBlend()) {
/*     */           continue;
/*     */         }
/*     */       }
/*     */       
/* 427 */       Matrix4f transformation1 = animation1.getAnimationMatrix(joint.getBoneIndex());
/* 428 */       Matrix4f transformation2 = animation2.getAnimationMatrix(joint.getBoneIndex());
/*     */ 
/*     */       
/* 431 */       if (transformation1 != null && transformation2 != null) {
/*     */ 
/*     */         
/* 434 */         joint.getAnimationMatrix().setIdentity();
/*     */ 
/*     */         
/* 437 */         transformation1.toRotationMatrix(this.calculatingMatrix);
/* 438 */         this.previusQuaternion.fromRotationMatrix(this.calculatingMatrix);
/*     */         
/* 440 */         transformation2.toRotationMatrix(this.calculatingMatrix);
/* 441 */         this.nextQuaternion.fromRotationMatrix(this.calculatingMatrix);
/*     */         
/* 443 */         this.resultQuaternion.set(0.0F, 0.0F, 0.0F, 0.0F);
/*     */         
/* 445 */         if (this.previusQuaternion.equals(this.nextQuaternion)) {
/*     */           
/* 447 */           joint.getAnimationMatrix().setRotationQuaternion(this.nextQuaternion);
/*     */         }
/*     */         else {
/*     */           
/* 451 */           this.resultQuaternion.slerp(this.previusQuaternion, this.nextQuaternion, fraction1);
/* 452 */           joint.getAnimationMatrix().setRotationQuaternion(this.resultQuaternion);
/*     */         } 
/*     */ 
/*     */         
/* 456 */         transformation1.toTranslationVector(this.previusTranslation);
/* 457 */         transformation2.toTranslationVector(this.nextTranslation);
/*     */         
/* 459 */         this.resultTranslation.set(0.0F, 0.0F, 0.0F);
/*     */         
/* 461 */         if (this.previusTranslation.equals(this.nextTranslation)) {
/*     */           
/* 463 */           joint.getAnimationMatrix().setTranslation(this.nextTranslation);
/*     */         }
/*     */         else {
/*     */           
/* 467 */           this.previusTranslation.x += fraction1 * (this.nextTranslation.x - this.previusTranslation.x);
/* 468 */           this.previusTranslation.y += fraction1 * (this.nextTranslation.y - this.previusTranslation.y);
/* 469 */           this.previusTranslation.z += fraction1 * (this.nextTranslation.z - this.previusTranslation.z);
/*     */           
/* 471 */           joint.getAnimationMatrix().setTranslation(this.resultTranslation);
/*     */         } 
/*     */ 
/*     */         
/* 475 */         this.oldScaleXFactor.set(transformation1.m00, transformation1.m10, transformation1.m20);
/*     */         
/* 477 */         this.oldScaleYFactor.set(transformation1.m01, transformation1.m11, transformation1.m21);
/*     */         
/* 479 */         this.oldScaleZFactor.set(transformation1.m02, transformation1.m12, transformation1.m22);
/*     */ 
/*     */         
/* 482 */         this.newScaleXFactor.set(transformation2.m00, transformation2.m10, transformation2.m20);
/*     */         
/* 484 */         this.newScaleYFactor.set(transformation2.m01, transformation2.m11, transformation2.m21);
/*     */         
/* 486 */         this.newScaleZFactor.set(transformation2.m02, transformation2.m12, transformation2.m22);
/*     */ 
/*     */         
/* 489 */         this.previusScale.x = this.oldScaleXFactor.length();
/* 490 */         this.previusScale.y = this.oldScaleYFactor.length();
/* 491 */         this.previusScale.z = this.oldScaleZFactor.length();
/*     */         
/* 493 */         this.nextScale.x = this.newScaleXFactor.length();
/* 494 */         this.nextScale.y = this.newScaleYFactor.length();
/* 495 */         this.nextScale.z = this.newScaleZFactor.length();
/*     */         
/* 497 */         if (!this.previusScale.equals(this.nextScale)) {
/*     */           
/* 499 */           this.previusScale.x += fraction1 * (this.nextScale.x - this.previusScale.x);
/*     */           
/* 501 */           this.previusScale.y += fraction1 * (this.nextScale.y - this.previusScale.y);
/*     */           
/* 503 */           this.previusScale.z += fraction1 * (this.nextScale.z - this.previusScale.z);
/*     */ 
/*     */           
/* 506 */           (joint.getAnimationMatrix()).m00 *= this.resultScale.x;
/* 507 */           (joint.getAnimationMatrix()).m10 *= this.resultScale.x;
/* 508 */           (joint.getAnimationMatrix()).m20 *= this.resultScale.x;
/*     */           
/* 510 */           (joint.getAnimationMatrix()).m01 *= this.resultScale.y;
/* 511 */           (joint.getAnimationMatrix()).m11 *= this.resultScale.y;
/* 512 */           (joint.getAnimationMatrix()).m21 *= this.resultScale.y;
/*     */           
/* 514 */           (joint.getAnimationMatrix()).m02 *= this.resultScale.z;
/* 515 */           (joint.getAnimationMatrix()).m12 *= this.resultScale.z;
/* 516 */           (joint.getAnimationMatrix()).m22 *= this.resultScale.z;
/*     */         } 
/*     */       } 
/*     */       continue;
/*     */     } 
/*     */   }
/*     */   public void updateBoneTransformations(ColladaModel model, Joint joint, Matrix4f parentMatrix, boolean animateCamera) {
/* 523 */     boolean update = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 532 */     if (update) {
/*     */       
/* 534 */       joint.getForwardKinematicsMatrix().setIdentity();
/* 535 */       joint.getForwardKinematicsMatrixTotal().setIdentity();
/*     */       
/* 537 */       Matrix4f matrix = joint.getForwardKinematicsMatrix();
/* 538 */       Matrix4f matrixTotal = joint.getForwardKinematicsMatrixTotal();
/*     */       
/* 540 */       if (parentMatrix == null) {
/*     */         
/* 542 */         if (!joint.getAnimationMatrix().isIdentity())
/*     */         {
/* 544 */           matrix.set(joint.getAnimationMatrix());
/* 545 */           matrixTotal.set(matrix);
/* 546 */           joint.getBindMatrix().set(matrixTotal);
/*     */         }
/*     */         else
/*     */         {
/* 550 */           matrixTotal.set(joint.getBindMatrix());
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 555 */       else if (!joint.getAnimationMatrix().isIdentity()) {
/*     */         
/* 557 */         matrix.set(joint.getAnimationMatrix());
/* 558 */         parentMatrix.mult(matrix, matrixTotal);
/* 559 */         joint.getBindMatrix().set(matrixTotal);
/*     */ 
/*     */       
/*     */       }
/* 563 */       else if (joint.getBindmatrixOffset() != null) {
/*     */         
/* 565 */         matrix.set(joint.getBindmatrixOffset());
/* 566 */         parentMatrix.mult(matrix, matrixTotal);
/* 567 */         joint.getBindMatrix().set(matrixTotal);
/*     */       }
/*     */       else {
/*     */         
/* 571 */         matrixTotal.set(parentMatrix);
/* 572 */         joint.getBindMatrix().set(matrixTotal);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 577 */       for (int i = 0; i < joint.getChildList().size(); i++) {
/*     */         
/* 579 */         Joint child = joint.getChildList().get(i);
/* 580 */         if (child != null)
/*     */         {
/* 582 */           updateBoneTransformations(model, child, matrixTotal, animateCamera); } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ForwardKinematics() {
/* 588 */     this.torsoRotateCounter = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateBoneTransformations(ColladaModel model, Joint joint, Matrix4f parentMatrix, boolean animateCamera, float rotationForLegs, float rotationForTorso) {
/* 593 */     boolean update = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 601 */     if (update) {
/*     */       
/* 603 */       joint.getForwardKinematicsMatrix().setIdentity();
/* 604 */       joint.getForwardKinematicsMatrixTotal().setIdentity();
/*     */       
/* 606 */       Matrix4f matrix = joint.getForwardKinematicsMatrix();
/* 607 */       Matrix4f matrixTotal = joint.getForwardKinematicsMatrixTotal();
/*     */       
/* 609 */       if (parentMatrix == null) {
/*     */         
/* 611 */         this.torsoRotateCounter = 0;
/* 612 */         this.legRotation.fromAngles(0.0F, (float)Math.toRadians(rotationForLegs), 0.0F);
/*     */         
/* 614 */         if (!joint.getAnimationMatrix().isIdentity())
/*     */         {
/* 616 */           matrix.set(joint.getAnimationMatrix());
/* 617 */           matrixTotal.set(matrix);
/* 618 */           joint.getBindMatrix().set(matrixTotal);
/*     */           
/* 620 */           joint.getBindMatrix().multLocal(this.legRotation);
/*     */         }
/*     */         else
/*     */         {
/* 624 */           matrixTotal.set(joint.getBindMatrix());
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 629 */       else if (!joint.getAnimationMatrix().isIdentity()) {
/*     */         
/* 631 */         matrix.set(joint.getAnimationMatrix());
/* 632 */         parentMatrix.mult(matrix, matrixTotal);
/* 633 */         joint.getBindMatrix().set(matrixTotal);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 638 */       else if (joint.getBindmatrixOffset() != null) {
/*     */         
/* 640 */         matrix.set(joint.getBindmatrixOffset());
/* 641 */         parentMatrix.mult(matrix, matrixTotal);
/* 642 */         joint.getBindMatrix().set(matrixTotal);
/*     */       }
/*     */       else {
/*     */         
/* 646 */         matrixTotal.set(parentMatrix);
/* 647 */         joint.getBindMatrix().set(matrixTotal);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 652 */       float removeRate = 0.5F;
/*     */       
/* 654 */       for (int i = 0; i < joint.getChildList().size(); i++) {
/*     */         
/* 656 */         Joint child = joint.getChildList().get(i);
/* 657 */         if (child != null)
/*     */         {
/* 659 */           if (joint.getName().equalsIgnoreCase("Root")) {
/*     */             
/* 661 */             if (!child.isBlendOrChildOfBlend())
/*     */             {
/* 663 */               this.legRotationMatrix.set(matrixTotal);
/* 664 */               this.legRotationMatrix.multLocal(this.legRotation);
/*     */               
/* 666 */               updateBoneTransformations(model, child, this.legRotationMatrix, animateCamera, rotationForLegs, rotationForTorso);
/*     */             }
/* 668 */             else if (child.isBlendOrChildOfBlend() && this.torsoRotateCounter < 3)
/*     */             {
/* 670 */               this.torsoRotateCounter++;
/* 671 */               this.torsoRotation.fromAngles(0.0F, (float)Math.toRadians((rotationForTorso * 0.5F)), 0.0F);
/* 672 */               this.torsoRotationMatrix.set(matrixTotal);
/* 673 */               this.torsoRotationMatrix.multLocal(this.torsoRotation);
/* 674 */               updateBoneTransformations(model, child, this.torsoRotationMatrix, animateCamera, rotationForLegs, rotationForTorso * 0.5F);
/*     */             
/*     */             }
/*     */             else
/*     */             {
/* 679 */               updateBoneTransformations(model, child, matrixTotal, animateCamera, rotationForLegs, rotationForTorso);
/*     */             }
/*     */           
/* 682 */           } else if (child.isBlendOrChildOfBlend() && this.torsoRotateCounter < 3) {
/*     */             
/* 684 */             this.torsoRotateCounter++;
/* 685 */             this.torsoRotation.fromAngles(0.0F, (float)Math.toRadians((rotationForTorso * 0.5F)), 0.0F);
/* 686 */             this.torsoRotationMatrix.set(matrixTotal);
/* 687 */             this.torsoRotationMatrix.multLocal(this.torsoRotation);
/* 688 */             updateBoneTransformations(model, child, this.torsoRotationMatrix, animateCamera, rotationForLegs, rotationForTorso * 0.5F);
/*     */           }
/*     */           else {
/*     */             
/* 692 */             updateBoneTransformations(model, child, matrixTotal, animateCamera, rotationForLegs, rotationForTorso);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\ForwardKinematics.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */