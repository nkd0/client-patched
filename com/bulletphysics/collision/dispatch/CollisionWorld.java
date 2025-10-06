/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.BulletGlobals;
/*     */ import com.bulletphysics.BulletStats;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseInterface;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseProxy;
/*     */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.broadphase.OverlappingPairCache;
/*     */ import com.bulletphysics.collision.narrowphase.ConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.GjkConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.GjkEpaPenetrationDepthSolver;
/*     */ import com.bulletphysics.collision.narrowphase.SimplexSolverInterface;
/*     */ import com.bulletphysics.collision.narrowphase.SubsimplexConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.TriangleConvexcastCallback;
/*     */ import com.bulletphysics.collision.narrowphase.TriangleRaycastCallback;
/*     */ import com.bulletphysics.collision.narrowphase.VoronoiSimplexSolver;
/*     */ import com.bulletphysics.collision.shapes.BvhTriangleMeshShape;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.CompoundShape;
/*     */ import com.bulletphysics.collision.shapes.ConcaveShape;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.collision.shapes.SphereShape;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.collision.shapes.TriangleMeshShape;
/*     */ import com.bulletphysics.linearmath.AabbUtil2;
/*     */ import com.bulletphysics.linearmath.IDebugDraw;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.TransformUtil;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.ObjectArrayList;
/*     */ import javax.vecmath.Matrix3f;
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
/*     */ public class CollisionWorld
/*     */ {
/*  70 */   protected ObjectArrayList<CollisionObject> collisionObjects = new ObjectArrayList();
/*     */   protected Dispatcher dispatcher1;
/*  72 */   protected DispatcherInfo dispatchInfo = new DispatcherInfo();
/*     */ 
/*     */   
/*     */   protected BroadphaseInterface broadphasePairCache;
/*     */   
/*     */   protected IDebugDraw debugDrawer;
/*     */ 
/*     */   
/*     */   public CollisionWorld(Dispatcher dispatcher, BroadphaseInterface broadphasePairCache, CollisionConfiguration collisionConfiguration) {
/*  81 */     this.dispatcher1 = dispatcher;
/*  82 */     this.broadphasePairCache = broadphasePairCache;
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  87 */     for (int i = 0; i < this.collisionObjects.size(); i++) {
/*  88 */       CollisionObject collisionObject = (CollisionObject)this.collisionObjects.getQuick(i);
/*     */       
/*  90 */       BroadphaseProxy bp = collisionObject.getBroadphaseHandle();
/*  91 */       if (bp != null) {
/*     */ 
/*     */ 
/*     */         
/*  95 */         getBroadphase().getOverlappingPairCache().cleanProxyFromPairs(bp, this.dispatcher1);
/*  96 */         getBroadphase().destroyProxy(bp, this.dispatcher1);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addCollisionObject(CollisionObject collisionObject) {
/* 102 */     addCollisionObject(collisionObject, (short)1, (short)-1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addCollisionObject(CollisionObject collisionObject, short collisionFilterGroup, short collisionFilterMask) {
/* 107 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); assert !this.collisionObjects.contains(SYNTHETIC_LOCAL_VARIABLE_1);
/*     */       
/* 109 */       this.collisionObjects.add(SYNTHETIC_LOCAL_VARIABLE_1);
/*     */ 
/*     */ 
/*     */       
/* 113 */       Transform trans = SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 115 */       Vector3f minAabb = stack.get$javax$vecmath$Vector3f();
/* 116 */       Vector3f maxAabb = stack.get$javax$vecmath$Vector3f();
/* 117 */       SYNTHETIC_LOCAL_VARIABLE_1.getCollisionShape().getAabb(trans, minAabb, maxAabb);
/*     */       
/* 119 */       BroadphaseNativeType type = SYNTHETIC_LOCAL_VARIABLE_1.getCollisionShape().getShapeType();
/* 120 */       SYNTHETIC_LOCAL_VARIABLE_1.setBroadphaseHandle(getBroadphase().createProxy(minAabb, maxAabb, type, SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3, this.dispatcher1, null));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 128 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void performDiscreteCollisionDetection() {
/* 131 */     BulletStats.pushProfile("performDiscreteCollisionDetection");
/*     */ 
/*     */     
/*     */     try {
/* 135 */       updateAabbs();
/*     */       
/* 137 */       BulletStats.pushProfile("calculateOverlappingPairs");
/*     */       try {
/* 139 */         this.broadphasePairCache.calculateOverlappingPairs(this.dispatcher1);
/*     */       } finally {
/*     */         
/* 142 */         BulletStats.popProfile();
/*     */       } 
/*     */       
/* 145 */       Dispatcher dispatcher = getDispatcher();
/*     */       
/* 147 */       BulletStats.pushProfile("dispatchAllCollisionPairs");
/*     */       try {
/* 149 */         if (dispatcher != null) {
/* 150 */           dispatcher.dispatchAllCollisionPairs(this.broadphasePairCache.getOverlappingPairCache(), this.dispatchInfo, this.dispatcher1);
/*     */         }
/*     */       } finally {
/*     */         
/* 154 */         BulletStats.popProfile();
/*     */       }
/*     */     
/*     */     } finally {
/*     */       
/* 159 */       BulletStats.popProfile();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCollisionObject(CollisionObject collisionObject) {
/* 167 */     BroadphaseProxy bp = collisionObject.getBroadphaseHandle();
/* 168 */     if (bp != null) {
/*     */ 
/*     */ 
/*     */       
/* 172 */       getBroadphase().getOverlappingPairCache().cleanProxyFromPairs(bp, this.dispatcher1);
/* 173 */       getBroadphase().destroyProxy(bp, this.dispatcher1);
/* 174 */       collisionObject.setBroadphaseHandle(null);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 179 */     this.collisionObjects.remove(collisionObject);
/*     */   }
/*     */   
/*     */   public void setBroadphase(BroadphaseInterface pairCache) {
/* 183 */     this.broadphasePairCache = pairCache;
/*     */   }
/*     */   
/*     */   public BroadphaseInterface getBroadphase() {
/* 187 */     return this.broadphasePairCache;
/*     */   }
/*     */   
/*     */   public OverlappingPairCache getPairCache() {
/* 191 */     return this.broadphasePairCache.getOverlappingPairCache();
/*     */   }
/*     */   
/*     */   public Dispatcher getDispatcher() {
/* 195 */     return this.dispatcher1;
/*     */   }
/*     */   
/*     */   public DispatcherInfo getDispatchInfo() {
/* 199 */     return this.dispatchInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean updateAabbs_reportMe = true;
/*     */   
/*     */   public void updateSingleAabb(CollisionObject colObj) {
/* 206 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f minAabb = stack.get$javax$vecmath$Vector3f(), maxAabb = stack.get$javax$vecmath$Vector3f();
/* 207 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 208 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 210 */       SYNTHETIC_LOCAL_VARIABLE_1.getCollisionShape().getAabb(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans), minAabb, maxAabb);
/*     */       
/* 212 */       Vector3f contactThreshold = stack.get$javax$vecmath$Vector3f();
/* 213 */       contactThreshold.set(BulletGlobals.getContactBreakingThreshold(), BulletGlobals.getContactBreakingThreshold(), BulletGlobals.getContactBreakingThreshold());
/* 214 */       minAabb.sub((Tuple3f)contactThreshold);
/* 215 */       maxAabb.add((Tuple3f)contactThreshold);
/*     */       
/* 217 */       BroadphaseInterface bp = this.broadphasePairCache;
/*     */ 
/*     */       
/* 220 */       tmp.sub((Tuple3f)maxAabb, (Tuple3f)minAabb);
/* 221 */       if (SYNTHETIC_LOCAL_VARIABLE_1.isStaticObject() || tmp.lengthSquared() < 1.0E12F) {
/* 222 */         bp.setAabb(SYNTHETIC_LOCAL_VARIABLE_1.getBroadphaseHandle(), minAabb, maxAabb, this.dispatcher1);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 227 */         SYNTHETIC_LOCAL_VARIABLE_1.setActivationState(5);
/*     */         
/* 229 */         if (updateAabbs_reportMe && this.debugDrawer != null) {
/* 230 */           updateAabbs_reportMe = false;
/* 231 */           this.debugDrawer.reportErrorWarning("Overflow in AABB, object removed from simulation");
/* 232 */           this.debugDrawer.reportErrorWarning("If you can reproduce this, please email bugs@continuousphysics.com\n");
/* 233 */           this.debugDrawer.reportErrorWarning("Please include above information, your Platform, version of OS.\n");
/* 234 */           this.debugDrawer.reportErrorWarning("Thanks.\n");
/*     */         } 
/*     */       }  return; }
/* 237 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void updateAabbs() {
/* 240 */     BulletStats.pushProfile("updateAabbs");
/*     */     try {
/* 242 */       for (int i = 0; i < this.collisionObjects.size(); i++) {
/* 243 */         CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i);
/*     */ 
/*     */         
/* 246 */         if (colObj.isActive()) {
/* 247 */           updateSingleAabb(colObj);
/*     */         }
/*     */       } 
/*     */     } finally {
/*     */       
/* 252 */       BulletStats.popProfile();
/*     */     } 
/*     */   }
/*     */   
/*     */   public IDebugDraw getDebugDrawer() {
/* 257 */     return this.debugDrawer;
/*     */   }
/*     */   
/*     */   public void setDebugDrawer(IDebugDraw debugDrawer) {
/* 261 */     this.debugDrawer = debugDrawer;
/*     */   }
/*     */   
/*     */   public int getNumCollisionObjects() {
/* 265 */     return this.collisionObjects.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rayTestSingle(Transform rayFromTrans, Transform rayToTrans, CollisionObject collisionObject, CollisionShape collisionShape, Transform colObjWorldTransform, RayResultCallback resultCallback) {
/* 274 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); SphereShape pointShape = new SphereShape(0.0F);
/* 275 */       pointShape.setMargin(0.0F);
/* 276 */       SphereShape sphereShape1 = pointShape;
/*     */       
/* 278 */       if (SYNTHETIC_LOCAL_VARIABLE_3.isConvex()) {
/* 279 */         ConvexCast.CastResult castResult = new ConvexCast.CastResult();
/* 280 */         castResult.fraction = ((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5).closestHitFraction;
/*     */         
/* 282 */         ConvexShape convexShape = (ConvexShape)SYNTHETIC_LOCAL_VARIABLE_3;
/* 283 */         VoronoiSimplexSolver simplexSolver = new VoronoiSimplexSolver();
/*     */ 
/*     */ 
/*     */         
/* 287 */         SubsimplexConvexCast convexCaster = new SubsimplexConvexCast((ConvexShape)sphereShape1, convexShape, (SimplexSolverInterface)simplexSolver);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 293 */         if (convexCaster.calcTimeOfImpact((Transform)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Transform)SYNTHETIC_LOCAL_VARIABLE_4, (Transform)SYNTHETIC_LOCAL_VARIABLE_4, castResult))
/*     */         {
/* 295 */           if (castResult.normal.lengthSquared() > 1.0E-4F && 
/* 296 */             castResult.fraction < ((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5).closestHitFraction)
/*     */           {
/*     */             
/* 299 */             ((Transform)SYNTHETIC_LOCAL_VARIABLE_0).basis.transform((Tuple3f)castResult.normal);
/*     */ 
/*     */             
/* 302 */             castResult.normal.normalize();
/* 303 */             LocalRayResult localRayResult = new LocalRayResult((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, null, castResult.normal, castResult.fraction);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 309 */             boolean normalInWorldSpace = true;
/* 310 */             SYNTHETIC_LOCAL_VARIABLE_5.addSingleResult(localRayResult, normalInWorldSpace);
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       }
/* 316 */       else if (SYNTHETIC_LOCAL_VARIABLE_3.isConcave()) {
/* 317 */         if (SYNTHETIC_LOCAL_VARIABLE_3.getShapeType() == BroadphaseNativeType.TRIANGLE_MESH_SHAPE_PROXYTYPE) {
/*     */           
/* 319 */           BvhTriangleMeshShape triangleMesh = (BvhTriangleMeshShape)SYNTHETIC_LOCAL_VARIABLE_3;
/* 320 */           Transform worldTocollisionObject = stack.get$com$bulletphysics$linearmath$Transform();
/* 321 */           worldTocollisionObject.inverse((Transform)SYNTHETIC_LOCAL_VARIABLE_4);
/* 322 */           Vector3f rayFromLocal = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_0).origin);
/* 323 */           worldTocollisionObject.transform(rayFromLocal);
/* 324 */           Vector3f rayToLocal = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/* 325 */           worldTocollisionObject.transform(rayToLocal);
/*     */           
/* 327 */           BridgeTriangleRaycastCallback rcb = new BridgeTriangleRaycastCallback(rayFromLocal, rayToLocal, (RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (ConcaveShape)triangleMesh);
/* 328 */           rcb.hitFraction = ((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5).closestHitFraction;
/* 329 */           triangleMesh.performRaycast((TriangleCallback)rcb, rayFromLocal, rayToLocal);
/*     */         } else {
/*     */           
/* 332 */           ConcaveShape triangleMesh = (ConcaveShape)SYNTHETIC_LOCAL_VARIABLE_3;
/*     */           
/* 334 */           Transform worldTocollisionObject = stack.get$com$bulletphysics$linearmath$Transform();
/* 335 */           worldTocollisionObject.inverse((Transform)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */           
/* 337 */           Vector3f rayFromLocal = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_0).origin);
/* 338 */           worldTocollisionObject.transform(rayFromLocal);
/* 339 */           Vector3f rayToLocal = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/* 340 */           worldTocollisionObject.transform(rayToLocal);
/*     */           
/* 342 */           BridgeTriangleRaycastCallback rcb = new BridgeTriangleRaycastCallback(rayFromLocal, rayToLocal, (RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, triangleMesh);
/* 343 */           rcb.hitFraction = ((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5).closestHitFraction;
/*     */           
/* 345 */           Vector3f rayAabbMinLocal = stack.get$javax$vecmath$Vector3f(rayFromLocal);
/* 346 */           VectorUtil.setMin(rayAabbMinLocal, rayToLocal);
/* 347 */           Vector3f rayAabbMaxLocal = stack.get$javax$vecmath$Vector3f(rayFromLocal);
/* 348 */           VectorUtil.setMax(rayAabbMaxLocal, rayToLocal);
/*     */           
/* 350 */           triangleMesh.processAllTriangles((TriangleCallback)rcb, rayAabbMinLocal, rayAabbMaxLocal);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 355 */       else if (SYNTHETIC_LOCAL_VARIABLE_3.isCompound()) {
/* 356 */         CompoundShape compoundShape = (CompoundShape)SYNTHETIC_LOCAL_VARIABLE_3;
/* 357 */         int i = 0;
/* 358 */         Transform childTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 359 */         for (i = 0; i < compoundShape.getNumChildShapes(); i++) {
/* 360 */           compoundShape.getChildTransform(i, childTrans);
/* 361 */           CollisionShape childCollisionShape = compoundShape.getChildShape(i);
/* 362 */           Transform childWorldTrans = stack.get$com$bulletphysics$linearmath$Transform((Transform)SYNTHETIC_LOCAL_VARIABLE_4);
/* 363 */           childWorldTrans.mul(childTrans);
/*     */           
/* 365 */           CollisionShape saveCollisionShape = SYNTHETIC_LOCAL_VARIABLE_2.getCollisionShape();
/* 366 */           SYNTHETIC_LOCAL_VARIABLE_2.internalSetTemporaryCollisionShape(childCollisionShape);
/* 367 */           rayTestSingle((Transform)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, childCollisionShape, childWorldTrans, (RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_5);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 373 */           SYNTHETIC_LOCAL_VARIABLE_2.internalSetTemporaryCollisionShape(saveCollisionShape);
/*     */         } 
/*     */       } 
/*     */       return; }
/*     */     finally
/* 378 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private static class BridgeTriangleConvexcastCallback extends TriangleConvexcastCallback { public CollisionWorld.ConvexResultCallback resultCallback;
/*     */     public CollisionObject collisionObject;
/*     */     public TriangleMeshShape triangleMesh;
/*     */     public boolean normalInWorldSpace;
/*     */     
/*     */     public BridgeTriangleConvexcastCallback(ConvexShape castShape, Transform from, Transform to, CollisionWorld.ConvexResultCallback resultCallback, CollisionObject collisionObject, TriangleMeshShape triangleMesh, Transform triangleToWorld) {
/* 387 */       super(castShape, from, to, triangleToWorld, triangleMesh.getMargin());
/* 388 */       this.resultCallback = resultCallback;
/* 389 */       this.collisionObject = collisionObject;
/* 390 */       this.triangleMesh = triangleMesh;
/*     */     }
/*     */ 
/*     */     
/*     */     public float reportHit(Vector3f hitNormalLocal, Vector3f hitPointLocal, float hitFraction, int partId, int triangleIndex) {
/* 395 */       CollisionWorld.LocalShapeInfo shapeInfo = new CollisionWorld.LocalShapeInfo();
/* 396 */       shapeInfo.shapePart = partId;
/* 397 */       shapeInfo.triangleIndex = triangleIndex;
/* 398 */       if (hitFraction <= this.resultCallback.closestHitFraction) {
/* 399 */         CollisionWorld.LocalConvexResult convexResult = new CollisionWorld.LocalConvexResult(this.collisionObject, shapeInfo, hitNormalLocal, hitPointLocal, hitFraction);
/* 400 */         return this.resultCallback.addSingleResult(convexResult, this.normalInWorldSpace);
/*     */       } 
/* 402 */       return hitFraction;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void objectQuerySingle(ConvexShape castShape, Transform convexFromTrans, Transform convexToTrans, CollisionObject collisionObject, CollisionShape collisionShape, Transform colObjWorldTransform, ConvexResultCallback resultCallback, float allowedPenetration) {
/* 410 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); if (SYNTHETIC_LOCAL_VARIABLE_4.isConvex()) {
/* 411 */         ConvexCast.CastResult castResult = new ConvexCast.CastResult();
/* 412 */         castResult.allowedPenetration = SYNTHETIC_LOCAL_VARIABLE_7;
/* 413 */         castResult.fraction = 1.0F;
/*     */         
/* 415 */         ConvexShape convexShape = (ConvexShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 416 */         VoronoiSimplexSolver simplexSolver = new VoronoiSimplexSolver();
/* 417 */         GjkEpaPenetrationDepthSolver gjkEpaPenetrationSolver = new GjkEpaPenetrationDepthSolver();
/*     */ 
/*     */ 
/*     */         
/* 421 */         GjkConvexCast convexCaster2 = new GjkConvexCast((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_0, convexShape, (SimplexSolverInterface)simplexSolver);
/*     */ 
/*     */         
/* 424 */         GjkConvexCast gjkConvexCast1 = convexCaster2;
/*     */         
/* 426 */         if (gjkConvexCast1.calcTimeOfImpact((Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Transform)SYNTHETIC_LOCAL_VARIABLE_2, (Transform)SYNTHETIC_LOCAL_VARIABLE_5, (Transform)SYNTHETIC_LOCAL_VARIABLE_5, castResult))
/*     */         {
/* 428 */           if (castResult.normal.lengthSquared() > 1.0E-4F && 
/* 429 */             castResult.fraction < ((ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6).closestHitFraction) {
/* 430 */             castResult.normal.normalize();
/* 431 */             LocalConvexResult localConvexResult = new LocalConvexResult((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_3, null, castResult.normal, castResult.hitPoint, castResult.fraction);
/*     */             
/* 433 */             boolean normalInWorldSpace = true;
/* 434 */             SYNTHETIC_LOCAL_VARIABLE_6.addSingleResult(localConvexResult, normalInWorldSpace);
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       }
/* 440 */       else if (SYNTHETIC_LOCAL_VARIABLE_4.isConcave()) {
/* 441 */         if (SYNTHETIC_LOCAL_VARIABLE_4.getShapeType() == BroadphaseNativeType.TRIANGLE_MESH_SHAPE_PROXYTYPE) {
/* 442 */           BvhTriangleMeshShape triangleMesh = (BvhTriangleMeshShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 443 */           Transform worldTocollisionObject = stack.get$com$bulletphysics$linearmath$Transform();
/* 444 */           worldTocollisionObject.inverse((Transform)SYNTHETIC_LOCAL_VARIABLE_5);
/*     */           
/* 446 */           Vector3f convexFromLocal = stack.get$javax$vecmath$Vector3f();
/* 447 */           convexFromLocal.set((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/* 448 */           worldTocollisionObject.transform(convexFromLocal);
/*     */           
/* 450 */           Vector3f convexToLocal = stack.get$javax$vecmath$Vector3f();
/* 451 */           convexToLocal.set((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin);
/* 452 */           worldTocollisionObject.transform(convexToLocal);
/*     */ 
/*     */           
/* 455 */           Transform rotationXform = stack.get$com$bulletphysics$linearmath$Transform();
/* 456 */           Matrix3f tmpMat = stack.get$javax$vecmath$Matrix3f();
/* 457 */           tmpMat.mul(worldTocollisionObject.basis, ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis);
/* 458 */           rotationXform.set(tmpMat);
/*     */           
/* 460 */           BridgeTriangleConvexcastCallback tccb = new BridgeTriangleConvexcastCallback((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Transform)SYNTHETIC_LOCAL_VARIABLE_2, (ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_3, (TriangleMeshShape)triangleMesh, (Transform)SYNTHETIC_LOCAL_VARIABLE_5);
/* 461 */           tccb.hitFraction = ((ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6).closestHitFraction;
/* 462 */           tccb.normalInWorldSpace = true;
/*     */           
/* 464 */           Vector3f boxMinLocal = stack.get$javax$vecmath$Vector3f();
/* 465 */           Vector3f boxMaxLocal = stack.get$javax$vecmath$Vector3f();
/* 466 */           SYNTHETIC_LOCAL_VARIABLE_0.getAabb(rotationXform, boxMinLocal, boxMaxLocal);
/* 467 */           triangleMesh.performConvexcast((TriangleCallback)tccb, convexFromLocal, convexToLocal, boxMinLocal, boxMaxLocal);
/*     */         } else {
/*     */           
/* 470 */           BvhTriangleMeshShape triangleMesh = (BvhTriangleMeshShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 471 */           Transform worldTocollisionObject = stack.get$com$bulletphysics$linearmath$Transform();
/* 472 */           worldTocollisionObject.inverse((Transform)SYNTHETIC_LOCAL_VARIABLE_5);
/*     */           
/* 474 */           Vector3f convexFromLocal = stack.get$javax$vecmath$Vector3f();
/* 475 */           convexFromLocal.set((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/* 476 */           worldTocollisionObject.transform(convexFromLocal);
/*     */           
/* 478 */           Vector3f convexToLocal = stack.get$javax$vecmath$Vector3f();
/* 479 */           convexToLocal.set((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin);
/* 480 */           worldTocollisionObject.transform(convexToLocal);
/*     */ 
/*     */           
/* 483 */           Transform rotationXform = stack.get$com$bulletphysics$linearmath$Transform();
/* 484 */           Matrix3f tmpMat = stack.get$javax$vecmath$Matrix3f();
/* 485 */           tmpMat.mul(worldTocollisionObject.basis, ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis);
/* 486 */           rotationXform.set(tmpMat);
/*     */           
/* 488 */           BridgeTriangleConvexcastCallback tccb = new BridgeTriangleConvexcastCallback((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Transform)SYNTHETIC_LOCAL_VARIABLE_2, (ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_3, (TriangleMeshShape)triangleMesh, (Transform)SYNTHETIC_LOCAL_VARIABLE_5);
/* 489 */           tccb.hitFraction = ((ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6).closestHitFraction;
/* 490 */           tccb.normalInWorldSpace = false;
/* 491 */           Vector3f boxMinLocal = stack.get$javax$vecmath$Vector3f();
/* 492 */           Vector3f boxMaxLocal = stack.get$javax$vecmath$Vector3f();
/* 493 */           SYNTHETIC_LOCAL_VARIABLE_0.getAabb(rotationXform, boxMinLocal, boxMaxLocal);
/*     */           
/* 495 */           Vector3f rayAabbMinLocal = stack.get$javax$vecmath$Vector3f(convexFromLocal);
/* 496 */           VectorUtil.setMin(rayAabbMinLocal, convexToLocal);
/* 497 */           Vector3f rayAabbMaxLocal = stack.get$javax$vecmath$Vector3f(convexFromLocal);
/* 498 */           VectorUtil.setMax(rayAabbMaxLocal, convexToLocal);
/* 499 */           rayAabbMinLocal.add((Tuple3f)boxMinLocal);
/* 500 */           rayAabbMaxLocal.add((Tuple3f)boxMaxLocal);
/* 501 */           triangleMesh.processAllTriangles((TriangleCallback)tccb, rayAabbMinLocal, rayAabbMaxLocal);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 506 */       else if (SYNTHETIC_LOCAL_VARIABLE_4.isCompound()) {
/* 507 */         CompoundShape compoundShape = (CompoundShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 508 */         for (int i = 0; i < compoundShape.getNumChildShapes(); i++) {
/* 509 */           Transform childTrans = compoundShape.getChildTransform(i, stack.get$com$bulletphysics$linearmath$Transform());
/* 510 */           CollisionShape childCollisionShape = compoundShape.getChildShape(i);
/* 511 */           Transform childWorldTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 512 */           childWorldTrans.mul((Transform)SYNTHETIC_LOCAL_VARIABLE_5, childTrans);
/*     */           
/* 514 */           CollisionShape saveCollisionShape = SYNTHETIC_LOCAL_VARIABLE_3.getCollisionShape();
/* 515 */           SYNTHETIC_LOCAL_VARIABLE_3.internalSetTemporaryCollisionShape(childCollisionShape);
/* 516 */           objectQuerySingle((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Transform)SYNTHETIC_LOCAL_VARIABLE_2, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_3, childCollisionShape, childWorldTrans, (ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_6, SYNTHETIC_LOCAL_VARIABLE_7);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 522 */           SYNTHETIC_LOCAL_VARIABLE_3.internalSetTemporaryCollisionShape(saveCollisionShape);
/*     */         } 
/*     */       } 
/*     */       return; }
/*     */     finally
/* 527 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rayTest(Vector3f rayFromWorld, Vector3f rayToWorld, RayResultCallback resultCallback) {
/* 534 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform rayFromTrans = stack.get$com$bulletphysics$linearmath$Transform(), rayToTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 535 */       rayFromTrans.setIdentity();
/* 536 */       rayFromTrans.origin.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 537 */       rayToTrans.setIdentity();
/*     */       
/* 539 */       rayToTrans.origin.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */ 
/*     */       
/* 542 */       Vector3f collisionObjectAabbMin = stack.get$javax$vecmath$Vector3f(), collisionObjectAabbMax = stack.get$javax$vecmath$Vector3f();
/* 543 */       float[] hitLambda = new float[1];
/*     */       
/* 545 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 547 */       for (int i = 0; i < this.collisionObjects.size(); i++) {
/*     */         
/* 549 */         if (((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_3).closestHitFraction == 0.0F) {
/*     */           break;
/*     */         }
/*     */         
/* 553 */         CollisionObject collisionObject = (CollisionObject)this.collisionObjects.getQuick(i);
/*     */         
/* 555 */         if (SYNTHETIC_LOCAL_VARIABLE_3.needsCollision(collisionObject.getBroadphaseHandle())) {
/*     */           
/* 557 */           collisionObject.getCollisionShape().getAabb(collisionObject.getWorldTransform(tmpTrans), collisionObjectAabbMin, collisionObjectAabbMax);
/*     */           
/* 559 */           hitLambda[0] = ((RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_3).closestHitFraction;
/* 560 */           Vector3f hitNormal = stack.get$javax$vecmath$Vector3f();
/* 561 */           if (AabbUtil2.rayAabb((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, collisionObjectAabbMin, collisionObjectAabbMax, hitLambda, hitNormal)) {
/* 562 */             rayTestSingle(rayFromTrans, rayToTrans, collisionObject, collisionObject.getCollisionShape(), collisionObject.getWorldTransform(tmpTrans), (RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 571 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void convexSweepTest(ConvexShape castShape, Transform convexFromWorld, Transform convexToWorld, ConvexResultCallback resultCallback) {
/* 578 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Quat4f(); Transform convexFromTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 579 */       Transform convexToTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 581 */       convexFromTrans.set((Transform)SYNTHETIC_LOCAL_VARIABLE_2);
/* 582 */       convexToTrans.set((Transform)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 584 */       Vector3f castShapeAabbMin = stack.get$javax$vecmath$Vector3f();
/* 585 */       Vector3f castShapeAabbMax = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */ 
/*     */       
/* 589 */       Vector3f linVel = stack.get$javax$vecmath$Vector3f();
/* 590 */       Vector3f angVel = stack.get$javax$vecmath$Vector3f();
/* 591 */       TransformUtil.calculateVelocity(convexFromTrans, convexToTrans, 1.0F, linVel, angVel);
/* 592 */       Transform R = stack.get$com$bulletphysics$linearmath$Transform();
/* 593 */       R.setIdentity();
/* 594 */       R.setRotation(convexFromTrans.getRotation(stack.get$javax$vecmath$Quat4f()));
/* 595 */       SYNTHETIC_LOCAL_VARIABLE_1.calculateTemporalAabb(R, linVel, angVel, 1.0F, castShapeAabbMin, castShapeAabbMax);
/*     */ 
/*     */       
/* 598 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 599 */       Vector3f collisionObjectAabbMin = stack.get$javax$vecmath$Vector3f();
/* 600 */       Vector3f collisionObjectAabbMax = stack.get$javax$vecmath$Vector3f();
/* 601 */       float[] hitLambda = new float[1];
/*     */ 
/*     */ 
/*     */       
/* 605 */       for (int i = 0; i < this.collisionObjects.size(); i++) {
/* 606 */         CollisionObject collisionObject = (CollisionObject)this.collisionObjects.getQuick(i);
/*     */ 
/*     */         
/* 609 */         if (SYNTHETIC_LOCAL_VARIABLE_4.needsCollision(collisionObject.getBroadphaseHandle())) {
/*     */           
/* 611 */           collisionObject.getWorldTransform(tmpTrans);
/* 612 */           collisionObject.getCollisionShape().getAabb(tmpTrans, collisionObjectAabbMin, collisionObjectAabbMax);
/* 613 */           AabbUtil2.aabbExpand(collisionObjectAabbMin, collisionObjectAabbMax, castShapeAabbMin, castShapeAabbMax);
/* 614 */           hitLambda[0] = 1.0F;
/* 615 */           Vector3f hitNormal = stack.get$javax$vecmath$Vector3f();
/* 616 */           if (AabbUtil2.rayAabb(((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_3).origin, collisionObjectAabbMin, collisionObjectAabbMax, hitLambda, hitNormal)) {
/* 617 */             objectQuerySingle((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_1, convexFromTrans, convexToTrans, collisionObject, collisionObject.getCollisionShape(), tmpTrans, (ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_4, (getDispatchInfo()).allowedCcdPenetration);
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 626 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Quat4f(); }
/*     */   
/*     */   } public ObjectArrayList<CollisionObject> getCollisionObjectArray() {
/* 629 */     return this.collisionObjects;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class LocalShapeInfo
/*     */   {
/*     */     public int shapePart;
/*     */     
/*     */     public int triangleIndex;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class LocalRayResult
/*     */   {
/*     */     public CollisionObject collisionObject;
/*     */     
/*     */     public CollisionWorld.LocalShapeInfo localShapeInfo;
/*     */     
/* 648 */     public final Vector3f hitNormalLocal = new Vector3f();
/*     */     public float hitFraction;
/*     */     
/*     */     public LocalRayResult(CollisionObject collisionObject, CollisionWorld.LocalShapeInfo localShapeInfo, Vector3f hitNormalLocal, float hitFraction) {
/* 652 */       this.collisionObject = collisionObject;
/* 653 */       this.localShapeInfo = localShapeInfo;
/* 654 */       this.hitNormalLocal.set((Tuple3f)hitNormalLocal);
/* 655 */       this.hitFraction = hitFraction;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class RayResultCallback
/*     */   {
/* 663 */     public float closestHitFraction = 1.0F;
/*     */     public CollisionObject collisionObject;
/* 665 */     public short collisionFilterGroup = 1;
/* 666 */     public short collisionFilterMask = -1;
/*     */     
/*     */     public boolean hasHit() {
/* 669 */       return (this.collisionObject != null);
/*     */     }
/*     */     
/*     */     public boolean needsCollision(BroadphaseProxy proxy0) {
/* 673 */       boolean collides = ((proxy0.collisionFilterGroup & this.collisionFilterMask & 0xFFFF) != 0);
/* 674 */       collides = (collides && (this.collisionFilterGroup & proxy0.collisionFilterMask & 0xFFFF) != 0);
/* 675 */       return collides;
/*     */     }
/*     */     
/*     */     public abstract float addSingleResult(CollisionWorld.LocalRayResult param1LocalRayResult, boolean param1Boolean);
/*     */   }
/*     */   
/*     */   public static class ClosestRayResultCallback extends RayResultCallback {
/* 682 */     public final Vector3f rayFromWorld = new Vector3f();
/* 683 */     public final Vector3f rayToWorld = new Vector3f();
/*     */     
/* 685 */     public final Vector3f hitNormalWorld = new Vector3f();
/* 686 */     public final Vector3f hitPointWorld = new Vector3f();
/*     */     
/*     */     public ClosestRayResultCallback(Vector3f rayFromWorld, Vector3f rayToWorld) {
/* 689 */       this.rayFromWorld.set((Tuple3f)rayFromWorld);
/* 690 */       this.rayToWorld.set((Tuple3f)rayToWorld);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float addSingleResult(CollisionWorld.LocalRayResult rayResult, boolean normalInWorldSpace) {
/* 696 */       .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); assert ((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction <= this.closestHitFraction;
/*     */         
/* 698 */         this.closestHitFraction = ((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction;
/* 699 */         this.collisionObject = ((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).collisionObject;
/* 700 */         if (SYNTHETIC_LOCAL_VARIABLE_2 != null) {
/* 701 */           this.hitNormalWorld.set((Tuple3f)((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal);
/*     */         }
/*     */         else {
/*     */           
/* 705 */           this.hitNormalWorld.set((Tuple3f)((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal);
/* 706 */           (this.collisionObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).basis.transform((Tuple3f)this.hitNormalWorld);
/*     */         } 
/*     */         
/* 709 */         VectorUtil.setInterpolate3(this.hitPointWorld, this.rayFromWorld, this.rayToWorld, ((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction);
/* 710 */         return ((CollisionWorld.LocalRayResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */     
/*     */     } }
/*     */   
/*     */   public static class LocalConvexResult {
/*     */     public CollisionObject hitCollisionObject;
/*     */     public CollisionWorld.LocalShapeInfo localShapeInfo;
/* 717 */     public final Vector3f hitNormalLocal = new Vector3f();
/* 718 */     public final Vector3f hitPointLocal = new Vector3f();
/*     */     public float hitFraction;
/*     */     
/*     */     public LocalConvexResult(CollisionObject hitCollisionObject, CollisionWorld.LocalShapeInfo localShapeInfo, Vector3f hitNormalLocal, Vector3f hitPointLocal, float hitFraction) {
/* 722 */       this.hitCollisionObject = hitCollisionObject;
/* 723 */       this.localShapeInfo = localShapeInfo;
/* 724 */       this.hitNormalLocal.set((Tuple3f)hitNormalLocal);
/* 725 */       this.hitPointLocal.set((Tuple3f)hitPointLocal);
/* 726 */       this.hitFraction = hitFraction;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class ConvexResultCallback {
/* 731 */     public float closestHitFraction = 1.0F;
/* 732 */     public short collisionFilterGroup = 1;
/* 733 */     public short collisionFilterMask = -1;
/*     */     
/*     */     public boolean hasHit() {
/* 736 */       return (this.closestHitFraction < 1.0F);
/*     */     }
/*     */     
/*     */     public boolean needsCollision(BroadphaseProxy proxy0) {
/* 740 */       boolean collides = ((proxy0.collisionFilterGroup & this.collisionFilterMask & 0xFFFF) != 0);
/* 741 */       collides = (collides && (this.collisionFilterGroup & proxy0.collisionFilterMask & 0xFFFF) != 0);
/* 742 */       return collides;
/*     */     }
/*     */     
/*     */     public abstract float addSingleResult(CollisionWorld.LocalConvexResult param1LocalConvexResult, boolean param1Boolean);
/*     */   }
/*     */   
/*     */   public static class ClosestConvexResultCallback extends ConvexResultCallback {
/* 749 */     public final Vector3f convexFromWorld = new Vector3f();
/* 750 */     public final Vector3f convexToWorld = new Vector3f();
/* 751 */     public final Vector3f hitNormalWorld = new Vector3f();
/* 752 */     public final Vector3f hitPointWorld = new Vector3f();
/*     */     public CollisionObject hitCollisionObject;
/*     */     
/*     */     public ClosestConvexResultCallback(Vector3f convexFromWorld, Vector3f convexToWorld) {
/* 756 */       this.convexFromWorld.set((Tuple3f)convexFromWorld);
/* 757 */       this.convexToWorld.set((Tuple3f)convexToWorld);
/* 758 */       this.hitCollisionObject = null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float addSingleResult(CollisionWorld.LocalConvexResult convexResult, boolean normalInWorldSpace) {
/* 764 */       .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); assert ((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction <= this.closestHitFraction;
/*     */         
/* 766 */         this.closestHitFraction = ((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction;
/* 767 */         this.hitCollisionObject = ((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitCollisionObject;
/* 768 */         if (SYNTHETIC_LOCAL_VARIABLE_2 != null) {
/* 769 */           this.hitNormalWorld.set((Tuple3f)((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal);
/* 770 */           if (this.hitNormalWorld.length() > 2.0F) {
/* 771 */             System.out.println("CollisionWorld.addSingleResult world " + this.hitNormalWorld);
/*     */           }
/*     */         }
/*     */         else {
/*     */           
/* 776 */           this.hitNormalWorld.set((Tuple3f)((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal);
/* 777 */           (this.hitCollisionObject.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).basis.transform((Tuple3f)this.hitNormalWorld);
/* 778 */           if (this.hitNormalWorld.length() > 2.0F) {
/* 779 */             System.out.println("CollisionWorld.addSingleResult world " + this.hitNormalWorld);
/*     */           }
/*     */         } 
/*     */         
/* 783 */         this.hitPointWorld.set((Tuple3f)((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitPointLocal);
/* 784 */         return ((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitFraction; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */     
/*     */     } }
/*     */   
/*     */   private static class BridgeTriangleRaycastCallback extends TriangleRaycastCallback {
/*     */     public CollisionWorld.RayResultCallback resultCallback;
/*     */     public CollisionObject collisionObject;
/*     */     public ConcaveShape triangleMesh;
/*     */     
/*     */     public BridgeTriangleRaycastCallback(Vector3f from, Vector3f to, CollisionWorld.RayResultCallback resultCallback, CollisionObject collisionObject, ConcaveShape triangleMesh) {
/* 794 */       super(from, to);
/* 795 */       this.resultCallback = resultCallback;
/* 796 */       this.collisionObject = collisionObject;
/* 797 */       this.triangleMesh = triangleMesh;
/*     */     }
/*     */     
/*     */     public float reportHit(Vector3f hitNormalLocal, float hitFraction, int partId, int triangleIndex) {
/* 801 */       CollisionWorld.LocalShapeInfo shapeInfo = new CollisionWorld.LocalShapeInfo();
/* 802 */       shapeInfo.shapePart = partId;
/* 803 */       shapeInfo.triangleIndex = triangleIndex;
/*     */       
/* 805 */       CollisionWorld.LocalRayResult rayResult = new CollisionWorld.LocalRayResult(this.collisionObject, shapeInfo, hitNormalLocal, hitFraction);
/*     */       
/* 807 */       boolean normalInWorldSpace = false;
/* 808 */       return this.resultCallback.addSingleResult(rayResult, normalInWorldSpace);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\CollisionWorld.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */