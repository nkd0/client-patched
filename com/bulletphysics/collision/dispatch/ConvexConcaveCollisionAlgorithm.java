/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.ConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.narrowphase.SimplexSolverInterface;
/*     */ import com.bulletphysics.collision.narrowphase.SubsimplexConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.VoronoiSimplexSolver;
/*     */ import com.bulletphysics.collision.shapes.ConcaveShape;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.collision.shapes.SphereShape;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.collision.shapes.TriangleShape;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.ObjectArrayList;
/*     */ import com.bulletphysics.util.ObjectPool;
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
/*     */ public class ConvexConcaveCollisionAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*     */   private boolean isSwapped;
/*     */   private ConvexTriangleCallback btConvexTriangleCallback;
/*     */   
/*     */   public void init(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1, boolean isSwapped) {
/*  56 */     init(ci);
/*  57 */     this.isSwapped = isSwapped;
/*  58 */     this.btConvexTriangleCallback = new ConvexTriangleCallback(this.dispatcher, body0, body1, isSwapped);
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  63 */     this.btConvexTriangleCallback.destroy();
/*     */   }
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  68 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object1 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_1;
/*  69 */       Object object2 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_1 : SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/*  71 */       if (object2.getCollisionShape().isConcave()) {
/*  72 */         Object object = object2;
/*  73 */         ConcaveShape concaveShape = (ConcaveShape)object.getCollisionShape();
/*     */         
/*  75 */         if (object1.getCollisionShape().isConvex()) {
/*  76 */           float collisionMarginTriangle = concaveShape.getMargin();
/*     */           
/*  78 */           SYNTHETIC_LOCAL_VARIABLE_4.setPersistentManifold(this.btConvexTriangleCallback.manifoldPtr);
/*  79 */           this.btConvexTriangleCallback.setTimeStepAndCounters(collisionMarginTriangle, (DispatcherInfo)SYNTHETIC_LOCAL_VARIABLE_3, (ManifoldResult)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  84 */           this.btConvexTriangleCallback.manifoldPtr.setBodies(object1, object2);
/*     */           
/*  86 */           concaveShape.processAllTriangles(this.btConvexTriangleCallback, this.btConvexTriangleCallback.getAabbMin(stack.get$javax$vecmath$Vector3f()), this.btConvexTriangleCallback.getAabbMax(stack.get$javax$vecmath$Vector3f()));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  91 */           SYNTHETIC_LOCAL_VARIABLE_4.refreshContactPoints();
/*     */         } 
/*     */       }  return; }
/*  94 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  98 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 100 */       Object object1 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_1;
/* 101 */       Object object2 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_1 : SYNTHETIC_LOCAL_VARIABLE_2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       tmp.sub((Tuple3f)(object1.getInterpolationWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin, (Tuple3f)(object1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin);
/* 108 */       float squareMot0 = tmp.lengthSquared();
/* 109 */       if (squareMot0 < object1.getCcdSquareMotionThreshold()) {
/* 110 */         return 1.0F;
/*     */       }
/*     */       
/* 113 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 119 */       Transform triInv = object2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 120 */       triInv.inverse();
/*     */       
/* 122 */       Transform convexFromLocal = stack.get$com$bulletphysics$linearmath$Transform();
/* 123 */       convexFromLocal.mul(triInv, object1.getWorldTransform(tmpTrans));
/*     */       
/* 125 */       Transform convexToLocal = stack.get$com$bulletphysics$linearmath$Transform();
/* 126 */       convexToLocal.mul(triInv, object1.getInterpolationWorldTransform(tmpTrans));
/*     */       
/* 128 */       if (object2.getCollisionShape().isConcave()) {
/* 129 */         Vector3f rayAabbMin = stack.get$javax$vecmath$Vector3f(convexFromLocal.origin);
/* 130 */         VectorUtil.setMin(rayAabbMin, convexToLocal.origin);
/*     */         
/* 132 */         Vector3f rayAabbMax = stack.get$javax$vecmath$Vector3f(convexFromLocal.origin);
/* 133 */         VectorUtil.setMax(rayAabbMax, convexToLocal.origin);
/*     */         
/* 135 */         float ccdRadius0 = object1.getCcdSweptSphereRadius();
/*     */         
/* 137 */         tmp.set(ccdRadius0, ccdRadius0, ccdRadius0);
/* 138 */         rayAabbMin.sub((Tuple3f)tmp);
/* 139 */         rayAabbMax.add((Tuple3f)tmp);
/*     */         
/* 141 */         float curHitFraction = 1.0F;
/* 142 */         LocalTriangleSphereCastCallback raycastCallback = new LocalTriangleSphereCastCallback(convexFromLocal, convexToLocal, object1.getCcdSweptSphereRadius(), curHitFraction);
/*     */         
/* 144 */         raycastCallback.hitFraction = object1.getHitFraction();
/*     */         
/* 146 */         Object object = object2;
/*     */         
/* 148 */         ConcaveShape triangleMesh = (ConcaveShape)object.getCollisionShape();
/*     */         
/* 150 */         if (triangleMesh != null) {
/* 151 */           triangleMesh.processAllTriangles(raycastCallback, rayAabbMin, rayAabbMax);
/*     */         }
/*     */         
/* 154 */         if (raycastCallback.hitFraction < object1.getHitFraction()) {
/* 155 */           object1.setHitFraction(raycastCallback.hitFraction);
/* 156 */           return raycastCallback.hitFraction;
/*     */         } 
/*     */       } 
/*     */       
/* 160 */       return 1.0F; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 165 */     if (this.btConvexTriangleCallback.manifoldPtr != null) {
/* 166 */       manifoldArray.add(this.btConvexTriangleCallback.manifoldPtr);
/*     */     }
/*     */   }
/*     */   
/*     */   public void clearCache() {
/* 171 */     this.btConvexTriangleCallback.clearCache();
/*     */   }
/*     */   
/*     */   private static class LocalTriangleSphereCastCallback
/*     */     extends TriangleCallback
/*     */   {
/* 177 */     public final Transform ccdSphereFromTrans = new Transform();
/* 178 */     public final Transform ccdSphereToTrans = new Transform();
/* 179 */     public final Transform meshTransform = new Transform();
/*     */     
/*     */     public float ccdSphereRadius;
/*     */     
/*     */     public float hitFraction;
/* 184 */     private final Transform ident = new Transform();
/*     */     
/*     */     public LocalTriangleSphereCastCallback(Transform from, Transform to, float ccdSphereRadius, float hitFraction) {
/* 187 */       this.ccdSphereFromTrans.set(from);
/* 188 */       this.ccdSphereToTrans.set(to);
/* 189 */       this.ccdSphereRadius = ccdSphereRadius;
/* 190 */       this.hitFraction = hitFraction;
/*     */ 
/*     */       
/* 193 */       this.ident.setIdentity();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/* 202 */       ConvexCast.CastResult castResult = new ConvexCast.CastResult();
/* 203 */       castResult.fraction = this.hitFraction;
/* 204 */       SphereShape pointShape = new SphereShape(this.ccdSphereRadius);
/* 205 */       TriangleShape triShape = new TriangleShape(triangle[0], triangle[1], triangle[2]);
/* 206 */       VoronoiSimplexSolver simplexSolver = new VoronoiSimplexSolver();
/* 207 */       SubsimplexConvexCast convexCaster = new SubsimplexConvexCast((ConvexShape)pointShape, (ConvexShape)triShape, (SimplexSolverInterface)simplexSolver);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 212 */       if (convexCaster.calcTimeOfImpact(this.ccdSphereFromTrans, this.ccdSphereToTrans, this.ident, this.ident, castResult) && 
/* 213 */         this.hitFraction > castResult.fraction) {
/* 214 */         this.hitFraction = castResult.fraction;
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc
/*     */   {
/* 223 */     private final ObjectPool<ConvexConcaveCollisionAlgorithm> pool = ObjectPool.get(ConvexConcaveCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 227 */       ConvexConcaveCollisionAlgorithm algo = (ConvexConcaveCollisionAlgorithm)this.pool.get();
/* 228 */       algo.init(ci, body0, body1, false);
/* 229 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 234 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SwappedCreateFunc extends CollisionAlgorithmCreateFunc {
/* 239 */     private final ObjectPool<ConvexConcaveCollisionAlgorithm> pool = ObjectPool.get(ConvexConcaveCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 243 */       ConvexConcaveCollisionAlgorithm algo = (ConvexConcaveCollisionAlgorithm)this.pool.get();
/* 244 */       algo.init(ci, body0, body1, true);
/* 245 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 250 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\ConvexConcaveCollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */