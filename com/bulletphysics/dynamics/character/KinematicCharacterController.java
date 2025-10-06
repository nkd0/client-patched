/*     */ package com.bulletphysics.dynamics.character;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphasePair;
/*     */ import com.bulletphysics.collision.broadphase.OverlappingPairCache;
/*     */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*     */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*     */ import com.bulletphysics.collision.dispatch.PairCachingGhostObject;
/*     */ import com.bulletphysics.collision.narrowphase.ManifoldPoint;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.dynamics.ActionInterface;
/*     */ import com.bulletphysics.linearmath.IDebugDraw;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.util.ObjectArrayList;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KinematicCharacterController
/*     */   extends ActionInterface
/*     */ {
/*  55 */   private static Vector3f[] upAxisDirection = new Vector3f[] { new Vector3f(1.0F, 0.0F, 0.0F), new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f(0.0F, 0.0F, 1.0F) };
/*     */ 
/*     */   
/*     */   protected float halfHeight;
/*     */ 
/*     */   
/*     */   protected PairCachingGhostObject ghostObject;
/*     */ 
/*     */   
/*     */   protected ConvexShape convexShape;
/*     */   
/*     */   protected float verticalVelocity;
/*     */   
/*     */   protected float verticalOffset;
/*     */   
/*     */   protected float fallSpeed;
/*     */   
/*     */   protected float jumpSpeed;
/*     */   
/*     */   protected float maxJumpHeight;
/*     */   
/*     */   protected float maxSlopeRadians;
/*     */   
/*     */   protected float maxSlopeCosine;
/*     */   
/*     */   protected float gravity;
/*     */   
/*     */   protected float turnAngle;
/*     */   
/*     */   protected float stepHeight;
/*     */   
/*     */   protected float addedMargin;
/*     */   
/*  88 */   protected Vector3f walkDirection = new Vector3f();
/*  89 */   protected Vector3f normalizedDirection = new Vector3f();
/*     */ 
/*     */   
/*  92 */   protected Vector3f currentPosition = new Vector3f();
/*     */   protected float currentStepOffset;
/*  94 */   protected Vector3f targetPosition = new Vector3f();
/*     */ 
/*     */   
/*  97 */   ObjectArrayList<PersistentManifold> manifoldArray = new ObjectArrayList();
/*     */   
/*     */   protected boolean touchingContact;
/* 100 */   protected Vector3f touchingNormal = new Vector3f();
/*     */   
/*     */   protected boolean wasOnGround;
/*     */   
/*     */   protected boolean useGhostObjectSweepTest;
/*     */   
/*     */   protected boolean useWalkDirection;
/*     */   protected float velocityTimeInterval;
/*     */   protected int upAxis;
/*     */   protected CollisionObject me;
/*     */   
/*     */   public KinematicCharacterController(PairCachingGhostObject ghostObject, ConvexShape convexShape, float stepHeight) {
/* 112 */     this(ghostObject, convexShape, stepHeight, 1);
/*     */   }
/*     */   
/*     */   public KinematicCharacterController(PairCachingGhostObject ghostObject, ConvexShape convexShape, float stepHeight, int upAxis) {
/* 116 */     this.upAxis = upAxis;
/* 117 */     this.addedMargin = 0.02F;
/* 118 */     this.walkDirection.set(0.0F, 0.0F, 0.0F);
/* 119 */     this.useGhostObjectSweepTest = true;
/* 120 */     this.ghostObject = ghostObject;
/* 121 */     this.stepHeight = stepHeight;
/* 122 */     this.turnAngle = 0.0F;
/* 123 */     this.convexShape = convexShape;
/* 124 */     this.useWalkDirection = true;
/* 125 */     this.velocityTimeInterval = 0.0F;
/* 126 */     this.verticalVelocity = 0.0F;
/* 127 */     this.verticalOffset = 0.0F;
/* 128 */     this.gravity = 9.8F;
/* 129 */     this.fallSpeed = 55.0F;
/* 130 */     this.jumpSpeed = 10.0F;
/* 131 */     this.wasOnGround = false;
/* 132 */     setMaxSlope(0.8726647F);
/*     */   }
/*     */   
/*     */   private PairCachingGhostObject getGhostObject() {
/* 136 */     return this.ghostObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAction(CollisionWorld collisionWorld, float deltaTime) {
/* 141 */     preStep(collisionWorld);
/* 142 */     playerStep(collisionWorld, deltaTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void debugDraw(IDebugDraw debugDrawer) {}
/*     */ 
/*     */   
/*     */   public void setUpAxis(int axis) {
/* 150 */     if (axis < 0) {
/* 151 */       axis = 0;
/*     */     }
/* 153 */     if (axis > 2) {
/* 154 */       axis = 2;
/*     */     }
/* 156 */     this.upAxis = axis;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWalkDirection(Vector3f walkDirection) {
/* 167 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); this.useWalkDirection = true;
/* 168 */       this.walkDirection.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 169 */       this.normalizedDirection.set((Tuple3f)getNormalizedVector((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, stack.get$javax$vecmath$Vector3f())); return; }
/* 170 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVelocityForTimeInterval(Vector3f velocity, float timeInterval) {
/* 179 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); this.useWalkDirection = false;
/* 180 */       this.walkDirection.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 181 */       this.normalizedDirection.set((Tuple3f)getNormalizedVector(this.walkDirection, stack.get$javax$vecmath$Vector3f()));
/* 182 */       this.velocityTimeInterval = SYNTHETIC_LOCAL_VARIABLE_2; return; }
/* 183 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void reset() {}
/*     */   
/*     */   public void warp(Vector3f origin) {
/* 189 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); Transform xform = stack.get$com$bulletphysics$linearmath$Transform();
/* 190 */       xform.setIdentity();
/* 191 */       xform.origin.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 192 */       this.ghostObject.setWorldTransform(xform); return; }
/* 193 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   } public void preStep(CollisionWorld collisionWorld) {
/* 196 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); int numPenetrationLoops = 0;
/* 197 */       this.touchingContact = false;
/* 198 */       while (recoverFromPenetration((CollisionWorld)SYNTHETIC_LOCAL_VARIABLE_1)) {
/* 199 */         numPenetrationLoops++;
/* 200 */         this.touchingContact = true;
/* 201 */         if (numPenetrationLoops > 4) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 207 */       this.currentPosition.set((Tuple3f)(this.ghostObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin);
/* 208 */       this.targetPosition.set((Tuple3f)this.currentPosition); return; }
/*     */     finally
/* 210 */     { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playerStep(CollisionWorld collisionWorld, float dt) {
/* 217 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); if (!this.useWalkDirection && this.velocityTimeInterval <= 0.0F) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 222 */       this.wasOnGround = onGround();
/*     */ 
/*     */       
/* 225 */       this.verticalVelocity -= this.gravity * SYNTHETIC_LOCAL_VARIABLE_2;
/* 226 */       if (this.verticalVelocity > 0.0D && this.verticalVelocity > this.jumpSpeed)
/*     */       {
/* 228 */         this.verticalVelocity = this.jumpSpeed;
/*     */       }
/* 230 */       if (this.verticalVelocity < 0.0D && Math.abs(this.verticalVelocity) > Math.abs(this.fallSpeed))
/*     */       {
/* 232 */         this.verticalVelocity = -Math.abs(this.fallSpeed);
/*     */       }
/* 234 */       this.verticalOffset = this.verticalVelocity * SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/* 236 */       Transform xform = this.ghostObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 241 */       stepUp((CollisionWorld)SYNTHETIC_LOCAL_VARIABLE_1);
/* 242 */       if (this.useWalkDirection) {
/*     */         
/* 244 */         stepForwardAndStrafe((CollisionWorld)SYNTHETIC_LOCAL_VARIABLE_1, this.walkDirection);
/*     */       } else {
/*     */         
/* 247 */         System.out.println("playerStep 4");
/*     */ 
/*     */ 
/*     */         
/* 251 */         float dtMoving = (SYNTHETIC_LOCAL_VARIABLE_2 < this.velocityTimeInterval) ? SYNTHETIC_LOCAL_VARIABLE_2 : this.velocityTimeInterval;
/* 252 */         this.velocityTimeInterval -= SYNTHETIC_LOCAL_VARIABLE_2;
/*     */ 
/*     */         
/* 255 */         Vector3f move = stack.get$javax$vecmath$Vector3f();
/* 256 */         move.scale(dtMoving, (Tuple3f)this.walkDirection);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 261 */         stepForwardAndStrafe((CollisionWorld)SYNTHETIC_LOCAL_VARIABLE_1, move);
/*     */       } 
/* 263 */       stepDown((CollisionWorld)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2);
/*     */ 
/*     */ 
/*     */       
/* 267 */       xform.origin.set((Tuple3f)this.currentPosition);
/* 268 */       this.ghostObject.setWorldTransform(xform); return; }
/* 269 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void setFallSpeed(float fallSpeed) {
/* 272 */     this.fallSpeed = fallSpeed;
/*     */   }
/*     */   
/*     */   public void setJumpSpeed(float jumpSpeed) {
/* 276 */     this.jumpSpeed = jumpSpeed;
/*     */   }
/*     */   
/*     */   public void setMaxJumpHeight(float maxJumpHeight) {
/* 280 */     this.maxJumpHeight = maxJumpHeight;
/*     */   }
/*     */   
/*     */   public boolean canJump() {
/* 284 */     return onGround();
/*     */   }
/*     */   
/*     */   public void jump() {
/* 288 */     if (!canJump())
/*     */       return; 
/* 290 */     this.verticalVelocity = this.jumpSpeed;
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
/*     */   public void setGravity(float gravity) {
/* 304 */     this.gravity = gravity;
/*     */   }
/*     */   
/*     */   public float getGravity() {
/* 308 */     return this.gravity;
/*     */   }
/*     */   
/*     */   public void setMaxSlope(float slopeRadians) {
/* 312 */     this.maxSlopeRadians = slopeRadians;
/* 313 */     this.maxSlopeCosine = (float)Math.cos(slopeRadians);
/*     */   }
/*     */   
/*     */   public float getMaxSlope() {
/* 317 */     return this.maxSlopeRadians;
/*     */   }
/*     */   
/*     */   public boolean onGround() {
/* 321 */     return (this.verticalVelocity == 0.0F && this.verticalOffset == 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vector3f getNormalizedVector(Vector3f v, Vector3f out) {
/* 326 */     out.set((Tuple3f)v);
/* 327 */     out.normalize();
/* 328 */     if (out.length() < 1.1920929E-7F) {
/* 329 */       out.set(0.0F, 0.0F, 0.0F);
/*     */     }
/* 331 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Vector3f computeReflectionDirection(Vector3f direction, Vector3f normal, Vector3f out) {
/* 342 */     out.set((Tuple3f)normal);
/* 343 */     out.scale(-2.0F * direction.dot(normal));
/* 344 */     out.add((Tuple3f)direction);
/* 345 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Vector3f parallelComponent(Vector3f direction, Vector3f normal, Vector3f out) {
/* 354 */     out.set((Tuple3f)normal);
/* 355 */     out.scale(direction.dot(normal));
/* 356 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Vector3f perpindicularComponent(Vector3f direction, Vector3f normal, Vector3f out) {
/* 364 */     Vector3f perpendicular = parallelComponent(direction, normal, out);
/* 365 */     perpendicular.scale(-1.0F);
/* 366 */     perpendicular.add((Tuple3f)direction);
/* 367 */     return perpendicular;
/*     */   }
/*     */   
/*     */   protected boolean recoverFromPenetration(CollisionWorld collisionWorld) {
/* 371 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); boolean penetration = false;
/*     */       
/* 373 */       SYNTHETIC_LOCAL_VARIABLE_1.getDispatcher().dispatchAllCollisionPairs((OverlappingPairCache)this.ghostObject.getOverlappingPairCache(), SYNTHETIC_LOCAL_VARIABLE_1.getDispatchInfo(), SYNTHETIC_LOCAL_VARIABLE_1.getDispatcher());
/*     */ 
/*     */       
/* 376 */       this.currentPosition.set((Tuple3f)(this.ghostObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin);
/*     */       
/* 378 */       float maxPen = 0.0F;
/* 379 */       for (int i = 0; i < this.ghostObject.getOverlappingPairCache().getNumOverlappingPairs(); i++) {
/* 380 */         this.manifoldArray.clear();
/*     */         
/* 382 */         BroadphasePair collisionPair = (BroadphasePair)this.ghostObject.getOverlappingPairCache().getOverlappingPairArray().getQuick(i);
/*     */         
/* 384 */         if (collisionPair.algorithm != null) {
/* 385 */           collisionPair.algorithm.getAllContactManifolds(this.manifoldArray);
/*     */         }
/*     */         
/* 388 */         for (int j = 0; j < this.manifoldArray.size(); j++) {
/* 389 */           PersistentManifold manifold = (PersistentManifold)this.manifoldArray.getQuick(j);
/* 390 */           float directionSign = (manifold.getBody0() == this.ghostObject) ? -1.0F : 1.0F;
/* 391 */           for (int p = 0; p < manifold.getNumContacts(); p++) {
/* 392 */             ManifoldPoint pt = manifold.getContactPoint(p);
/*     */             
/* 394 */             float dist = pt.getDistance();
/* 395 */             if (dist < 0.0F) {
/* 396 */               if (dist < maxPen) {
/* 397 */                 maxPen = dist;
/* 398 */                 this.touchingNormal.set((Tuple3f)pt.normalWorldOnB);
/* 399 */                 this.touchingNormal.scale(directionSign);
/*     */               } 
/*     */               
/* 402 */               this.currentPosition.scaleAdd(directionSign * dist * 0.2F, (Tuple3f)pt.normalWorldOnB, (Tuple3f)this.currentPosition);
/*     */               
/* 404 */               penetration = true;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 415 */       Transform newTrans = this.ghostObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 416 */       newTrans.origin.set((Tuple3f)this.currentPosition);
/* 417 */       this.ghostObject.setWorldTransform(newTrans);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 422 */       return penetration; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   }
/*     */   
/*     */   protected void stepUp(CollisionWorld world) {
/* 427 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform start = stack.get$com$bulletphysics$linearmath$Transform();
/* 428 */       Transform end = stack.get$com$bulletphysics$linearmath$Transform();
/* 429 */       this.targetPosition.scaleAdd(this.stepHeight + ((this.verticalOffset > 0.0D) ? this.verticalOffset : 0.0F), (Tuple3f)upAxisDirection[this.upAxis], (Tuple3f)this.currentPosition);
/*     */       
/* 431 */       start.setIdentity();
/* 432 */       end.setIdentity();
/*     */ 
/*     */       
/* 435 */       start.origin.scaleAdd(this.convexShape.getMargin() + this.addedMargin, (Tuple3f)upAxisDirection[this.upAxis], (Tuple3f)this.currentPosition);
/* 436 */       end.origin.set((Tuple3f)this.targetPosition);
/*     */ 
/*     */       
/* 439 */       Vector3f up = stack.get$javax$vecmath$Vector3f();
/* 440 */       up.scale(-1.0F, (Tuple3f)upAxisDirection[this.upAxis]);
/* 441 */       KinematicClosestNotMeConvexResultCallback callback = new KinematicClosestNotMeConvexResultCallback((CollisionObject)this.ghostObject, up, 0.0F);
/* 442 */       callback.collisionFilterGroup = (getGhostObject().getBroadphaseHandle()).collisionFilterGroup;
/* 443 */       callback.collisionFilterMask = (getGhostObject().getBroadphaseHandle()).collisionFilterMask;
/*     */       
/* 445 */       if (this.useGhostObjectSweepTest) {
/* 446 */         this.ghostObject.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback, (SYNTHETIC_LOCAL_VARIABLE_1.getDispatchInfo()).allowedCcdPenetration);
/*     */       } else {
/*     */         
/* 449 */         SYNTHETIC_LOCAL_VARIABLE_1.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback);
/*     */       } 
/*     */       
/* 452 */       if (callback.hasHit()) {
/*     */         
/* 454 */         this.currentStepOffset = this.stepHeight * callback.closestHitFraction;
/* 455 */         this.currentPosition.interpolate((Tuple3f)this.currentPosition, (Tuple3f)this.targetPosition, callback.closestHitFraction);
/* 456 */         this.verticalVelocity = 0.0F;
/* 457 */         this.verticalOffset = 0.0F;
/*     */       } else {
/*     */         
/* 460 */         this.currentStepOffset = this.stepHeight;
/* 461 */         this.currentPosition.set((Tuple3f)this.targetPosition);
/*     */       }  return; }
/* 463 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } protected void updateTargetPositionBasedOnCollision(Vector3f hitNormal) {
/* 466 */     updateTargetPositionBasedOnCollision(hitNormal, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   protected void updateTargetPositionBasedOnCollision(Vector3f hitNormal, float tangentMag, float normalMag) {
/* 470 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f movementDirection = stack.get$javax$vecmath$Vector3f();
/* 471 */       movementDirection.sub((Tuple3f)this.targetPosition, (Tuple3f)this.currentPosition);
/* 472 */       float movementLength = movementDirection.length();
/* 473 */       if (movementLength > 1.1920929E-7F) {
/* 474 */         movementDirection.normalize();
/*     */         
/* 476 */         Vector3f reflectDir = computeReflectionDirection(movementDirection, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, stack.get$javax$vecmath$Vector3f());
/* 477 */         reflectDir.normalize();
/*     */         
/* 479 */         Vector3f parallelDir = parallelComponent(reflectDir, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, stack.get$javax$vecmath$Vector3f());
/* 480 */         Vector3f perpindicularDir = perpindicularComponent(reflectDir, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, stack.get$javax$vecmath$Vector3f());
/*     */         
/* 482 */         this.targetPosition.set((Tuple3f)this.currentPosition);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 491 */         if (SYNTHETIC_LOCAL_VARIABLE_3 != 0.0F) {
/* 492 */           Vector3f perpComponent = stack.get$javax$vecmath$Vector3f();
/* 493 */           perpComponent.scale(SYNTHETIC_LOCAL_VARIABLE_3 * movementLength, (Tuple3f)perpindicularDir);
/*     */           
/* 495 */           this.targetPosition.add((Tuple3f)perpComponent);
/*     */         } 
/*     */       } 
/*     */       
/*     */       return; }
/*     */     finally
/* 501 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void stepForwardAndStrafe(CollisionWorld collisionWorld, Vector3f walkMove) {
/* 507 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform start = stack.get$com$bulletphysics$linearmath$Transform();
/* 508 */       Transform end = stack.get$com$bulletphysics$linearmath$Transform();
/* 509 */       this.targetPosition.add((Tuple3f)this.currentPosition, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 510 */       start.setIdentity();
/* 511 */       end.setIdentity();
/*     */       
/* 513 */       float fraction = 1.0F;
/* 514 */       Vector3f distance2Vec = stack.get$javax$vecmath$Vector3f();
/* 515 */       distance2Vec.sub((Tuple3f)this.currentPosition, (Tuple3f)this.targetPosition);
/* 516 */       float distance2 = distance2Vec.lengthSquared();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 525 */       int maxIter = 10;
/*     */       
/* 527 */       while (fraction > 0.01F && maxIter-- > 0) {
/* 528 */         start.origin.set((Tuple3f)this.currentPosition);
/* 529 */         end.origin.set((Tuple3f)this.targetPosition);
/*     */         
/* 531 */         KinematicClosestNotMeConvexResultCallback callback = new KinematicClosestNotMeConvexResultCallback((CollisionObject)this.ghostObject, upAxisDirection[this.upAxis], -1.0F);
/* 532 */         callback.collisionFilterGroup = (getGhostObject().getBroadphaseHandle()).collisionFilterGroup;
/* 533 */         callback.collisionFilterMask = (getGhostObject().getBroadphaseHandle()).collisionFilterMask;
/*     */         
/* 535 */         float margin = this.convexShape.getMargin();
/* 536 */         this.convexShape.setMargin(margin + this.addedMargin);
/*     */         
/* 538 */         if (this.useGhostObjectSweepTest) {
/* 539 */           this.ghostObject.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback, (SYNTHETIC_LOCAL_VARIABLE_1.getDispatchInfo()).allowedCcdPenetration);
/*     */         } else {
/*     */           
/* 542 */           SYNTHETIC_LOCAL_VARIABLE_1.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback);
/*     */         } 
/*     */         
/* 545 */         this.convexShape.setMargin(margin);
/*     */         
/* 547 */         fraction -= callback.closestHitFraction;
/*     */         
/* 549 */         if (callback.hasHit()) {
/*     */           
/* 551 */           Vector3f hitDistanceVec = stack.get$javax$vecmath$Vector3f();
/* 552 */           hitDistanceVec.sub((Tuple3f)callback.hitPointWorld, (Tuple3f)this.currentPosition);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 561 */           updateTargetPositionBasedOnCollision(callback.hitNormalWorld);
/*     */           
/* 563 */           Vector3f currentDir = stack.get$javax$vecmath$Vector3f();
/* 564 */           currentDir.sub((Tuple3f)this.targetPosition, (Tuple3f)this.currentPosition);
/* 565 */           distance2 = currentDir.lengthSquared();
/* 566 */           if (distance2 > 1.1920929E-7F) {
/* 567 */             currentDir.normalize();
/*     */             
/* 569 */             if (currentDir.dot(this.normalizedDirection) <= 0.0F) {
/*     */               break;
/*     */             }
/*     */ 
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 580 */         this.currentPosition.set((Tuple3f)this.targetPosition);
/*     */       } 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 586 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } protected void stepDown(CollisionWorld collisionWorld, float dt) {
/* 589 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform start = stack.get$com$bulletphysics$linearmath$Transform();
/* 590 */       Transform end = stack.get$com$bulletphysics$linearmath$Transform();
/*     */ 
/*     */       
/* 593 */       float additionalDownStep = this.wasOnGround ? this.stepHeight : 0.0F;
/* 594 */       Vector3f step_drop = stack.get$javax$vecmath$Vector3f();
/* 595 */       step_drop.scale(this.currentStepOffset + additionalDownStep, (Tuple3f)upAxisDirection[this.upAxis]);
/* 596 */       float downVelocity = ((additionalDownStep == 0.0F && this.verticalVelocity < 0.0F) ? -this.verticalVelocity : 0.0F) * SYNTHETIC_LOCAL_VARIABLE_2;
/* 597 */       Vector3f gravity_drop = stack.get$javax$vecmath$Vector3f();
/* 598 */       gravity_drop.scale(downVelocity, (Tuple3f)upAxisDirection[this.upAxis]);
/* 599 */       this.targetPosition.sub((Tuple3f)step_drop);
/* 600 */       this.targetPosition.sub((Tuple3f)gravity_drop);
/*     */       
/* 602 */       start.setIdentity();
/* 603 */       end.setIdentity();
/*     */       
/* 605 */       start.origin.set((Tuple3f)this.currentPosition);
/* 606 */       end.origin.set((Tuple3f)this.targetPosition);
/*     */       
/* 608 */       KinematicClosestNotMeConvexResultCallback callback = new KinematicClosestNotMeConvexResultCallback((CollisionObject)this.ghostObject, upAxisDirection[this.upAxis], this.maxSlopeCosine);
/* 609 */       callback.collisionFilterGroup = (getGhostObject().getBroadphaseHandle()).collisionFilterGroup;
/* 610 */       callback.collisionFilterMask = (getGhostObject().getBroadphaseHandle()).collisionFilterMask;
/*     */       
/* 612 */       if (this.useGhostObjectSweepTest) {
/* 613 */         this.ghostObject.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback, (SYNTHETIC_LOCAL_VARIABLE_1.getDispatchInfo()).allowedCcdPenetration);
/*     */       } else {
/*     */         
/* 616 */         SYNTHETIC_LOCAL_VARIABLE_1.convexSweepTest(this.convexShape, start, end, (CollisionWorld.ConvexResultCallback)callback);
/*     */       } 
/*     */       
/* 619 */       if (callback.hasHit()) {
/*     */         
/* 621 */         this.currentPosition.interpolate((Tuple3f)this.currentPosition, (Tuple3f)this.targetPosition, callback.closestHitFraction);
/* 622 */         this.verticalVelocity = 0.0F;
/* 623 */         this.verticalOffset = 0.0F;
/*     */       }
/*     */       else {
/*     */         
/* 627 */         this.currentPosition.set((Tuple3f)this.targetPosition);
/*     */       }  return; }
/* 629 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   private static class KinematicClosestNotMeRayResultCallback extends CollisionWorld.ClosestRayResultCallback {
/*     */     protected CollisionObject me;
/*     */     
/*     */     public KinematicClosestNotMeRayResultCallback(CollisionObject me) {
/* 637 */       super(new Vector3f(), new Vector3f());
/* 638 */       this.me = me;
/*     */     }
/*     */ 
/*     */     
/*     */     public float addSingleResult(CollisionWorld.LocalRayResult rayResult, boolean normalInWorldSpace) {
/* 643 */       if (rayResult.collisionObject == this.me) {
/* 644 */         return 1.0F;
/*     */       }
/*     */       
/* 647 */       return super.addSingleResult(rayResult, normalInWorldSpace);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class KinematicClosestNotMeConvexResultCallback
/*     */     extends CollisionWorld.ClosestConvexResultCallback
/*     */   {
/*     */     protected CollisionObject me;
/*     */     protected final Vector3f up;
/*     */     protected float minSlopeDot;
/*     */     
/*     */     public KinematicClosestNotMeConvexResultCallback(CollisionObject me, Vector3f up, float minSlopeDot) {
/* 659 */       super(new Vector3f(), new Vector3f());
/* 660 */       this.me = me;
/* 661 */       this.up = up;
/* 662 */       this.minSlopeDot = minSlopeDot;
/*     */     }
/*     */ 
/*     */     
/*     */     public float addSingleResult(CollisionWorld.LocalConvexResult convexResult, boolean normalInWorldSpace) {
/* 667 */       .Stack stack = .Stack.get(); try { Vector3f hitNormalWorld; stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); if (((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitCollisionObject == this.me) {
/* 668 */           return 1.0F;
/*     */         }
/*     */ 
/*     */         
/* 672 */         if (SYNTHETIC_LOCAL_VARIABLE_2 != null) {
/* 673 */           hitNormalWorld = ((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal;
/*     */         } else {
/*     */           
/* 676 */           hitNormalWorld = stack.get$javax$vecmath$Vector3f();
/* 677 */           (this.hitCollisionObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).basis.transform((Tuple3f)((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal, (Tuple3f)hitNormalWorld);
/*     */         } 
/*     */         
/* 680 */         float dotUp = this.up.dot(hitNormalWorld);
/* 681 */         if (dotUp < this.minSlopeDot) {
/* 682 */           return 1.0F;
/*     */         }
/*     */         
/* 685 */         return super.addSingleResult((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2); } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\character\KinematicCharacterController.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */