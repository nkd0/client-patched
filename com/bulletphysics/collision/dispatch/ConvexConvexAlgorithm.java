/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.ConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.ConvexPenetrationDepthSolver;
/*     */ import com.bulletphysics.collision.narrowphase.DiscreteCollisionDetectorInterface;
/*     */ import com.bulletphysics.collision.narrowphase.GjkConvexCast;
/*     */ import com.bulletphysics.collision.narrowphase.GjkPairDetector;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.narrowphase.SimplexSolverInterface;
/*     */ import com.bulletphysics.collision.narrowphase.VoronoiSimplexSolver;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.collision.shapes.SphereShape;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ 
/*     */ 
/*     */ public class ConvexConvexAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*  53 */   protected final ObjectPool<DiscreteCollisionDetectorInterface.ClosestPointInput> pointInputsPool = ObjectPool.get(DiscreteCollisionDetectorInterface.ClosestPointInput.class);
/*     */   
/*  55 */   private GjkPairDetector gjkPairDetector = new GjkPairDetector();
/*     */   
/*     */   public boolean ownManifold;
/*     */   public PersistentManifold manifoldPtr;
/*     */   public boolean lowLevelOfDetail;
/*     */   
/*     */   public void init(PersistentManifold mf, CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1, SimplexSolverInterface simplexSolver, ConvexPenetrationDepthSolver pdSolver) {
/*  62 */     init(ci);
/*  63 */     this.gjkPairDetector.init(null, null, simplexSolver, pdSolver);
/*  64 */     this.manifoldPtr = mf;
/*  65 */     this.ownManifold = false;
/*  66 */     this.lowLevelOfDetail = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  71 */     if (this.ownManifold) {
/*  72 */       if (this.manifoldPtr != null) {
/*  73 */         this.dispatcher.releaseManifold(this.manifoldPtr);
/*     */       }
/*  75 */       this.manifoldPtr = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setLowLevelOfDetail(boolean useLowLevel) {
/*  80 */     this.lowLevelOfDetail = useLowLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  88 */     if (this.manifoldPtr == null) {
/*     */       
/*  90 */       this.manifoldPtr = this.dispatcher.getNewManifold(body0, body1);
/*  91 */       this.ownManifold = true;
/*     */     } 
/*  93 */     resultOut.setPersistentManifold(this.manifoldPtr);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     ConvexShape min0 = (ConvexShape)body0.getCollisionShape();
/* 110 */     ConvexShape min1 = (ConvexShape)body1.getCollisionShape();
/*     */     
/* 112 */     DiscreteCollisionDetectorInterface.ClosestPointInput input = (DiscreteCollisionDetectorInterface.ClosestPointInput)this.pointInputsPool.get();
/* 113 */     input.init();
/*     */ 
/*     */     
/* 116 */     this.gjkPairDetector.setMinkowskiA(min0);
/* 117 */     this.gjkPairDetector.setMinkowskiB(min1);
/* 118 */     input.maximumDistanceSquared = min0.getMargin() + min1.getMargin() + this.manifoldPtr.getContactBreakingThreshold();
/* 119 */     input.maximumDistanceSquared *= input.maximumDistanceSquared;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     body0.getWorldTransform(input.transformA);
/* 125 */     body1.getWorldTransform(input.transformB);
/*     */     
/* 127 */     this.gjkPairDetector.getClosestPoints(input, resultOut, dispatchInfo.debugDraw);
/*     */     
/* 129 */     this.pointInputsPool.release(input);
/*     */ 
/*     */     
/* 132 */     if (this.ownManifold) {
/* 133 */       resultOut.refreshContactPoints();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean disableCcd = false;
/*     */   
/*     */   public float calculateTimeOfImpact(CollisionObject col0, CollisionObject col1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 141 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 143 */       Transform tmpTrans1 = stack.get$com$bulletphysics$linearmath$Transform();
/* 144 */       Transform tmpTrans2 = stack.get$com$bulletphysics$linearmath$Transform();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 150 */       float resultFraction = 1.0F;
/*     */       
/* 152 */       tmp.sub((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_1.getInterpolationWorldTransform(tmpTrans1)).origin, (Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans2)).origin);
/* 153 */       float squareMot0 = tmp.lengthSquared();
/*     */       
/* 155 */       tmp.sub((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getInterpolationWorldTransform(tmpTrans1)).origin, (Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(tmpTrans2)).origin);
/* 156 */       float squareMot1 = tmp.lengthSquared();
/*     */       
/* 158 */       if (squareMot0 < SYNTHETIC_LOCAL_VARIABLE_1.getCcdSquareMotionThreshold() && squareMot1 < SYNTHETIC_LOCAL_VARIABLE_2.getCcdSquareMotionThreshold())
/*     */       {
/* 160 */         return resultFraction;
/*     */       }
/*     */       
/* 163 */       if (disableCcd) {
/* 164 */         return 1.0F;
/*     */       }
/*     */       
/* 167 */       Transform tmpTrans3 = stack.get$com$bulletphysics$linearmath$Transform();
/* 168 */       Transform tmpTrans4 = stack.get$com$bulletphysics$linearmath$Transform();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 178 */       ConvexShape convex0 = (ConvexShape)SYNTHETIC_LOCAL_VARIABLE_1.getCollisionShape();
/*     */       
/* 180 */       SphereShape sphere1 = new SphereShape(SYNTHETIC_LOCAL_VARIABLE_2.getCcdSweptSphereRadius());
/* 181 */       ConvexCast.CastResult result = new ConvexCast.CastResult();
/* 182 */       VoronoiSimplexSolver voronoiSimplex = new VoronoiSimplexSolver();
/*     */ 
/*     */       
/* 185 */       GjkConvexCast ccd1 = new GjkConvexCast(convex0, (ConvexShape)sphere1, (SimplexSolverInterface)voronoiSimplex);
/*     */       
/* 187 */       if (ccd1.calcTimeOfImpact(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans1), SYNTHETIC_LOCAL_VARIABLE_1.getInterpolationWorldTransform(tmpTrans2), SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(tmpTrans3), SYNTHETIC_LOCAL_VARIABLE_2.getInterpolationWorldTransform(tmpTrans4), result)) {
/*     */ 
/*     */ 
/*     */         
/* 191 */         if (SYNTHETIC_LOCAL_VARIABLE_1.getHitFraction() > result.fraction) {
/* 192 */           SYNTHETIC_LOCAL_VARIABLE_1.setHitFraction(result.fraction);
/*     */         }
/*     */         
/* 195 */         if (SYNTHETIC_LOCAL_VARIABLE_2.getHitFraction() > result.fraction) {
/* 196 */           SYNTHETIC_LOCAL_VARIABLE_2.setHitFraction(result.fraction);
/*     */         }
/*     */         
/* 199 */         if (resultFraction > result.fraction) {
/* 200 */           resultFraction = result.fraction;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       ConvexShape convex1 = (ConvexShape)SYNTHETIC_LOCAL_VARIABLE_2.getCollisionShape();
/*     */       
/* 209 */       SphereShape sphere0 = new SphereShape(SYNTHETIC_LOCAL_VARIABLE_1.getCcdSweptSphereRadius());
/* 210 */       result = new ConvexCast.CastResult();
/* 211 */       voronoiSimplex = new VoronoiSimplexSolver();
/*     */ 
/*     */       
/* 214 */       ccd1 = new GjkConvexCast((ConvexShape)sphere0, convex1, (SimplexSolverInterface)voronoiSimplex);
/*     */       
/* 216 */       if (ccd1.calcTimeOfImpact(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans1), SYNTHETIC_LOCAL_VARIABLE_1.getInterpolationWorldTransform(tmpTrans2), SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(tmpTrans3), SYNTHETIC_LOCAL_VARIABLE_2.getInterpolationWorldTransform(tmpTrans4), result)) {
/*     */ 
/*     */ 
/*     */         
/* 220 */         if (SYNTHETIC_LOCAL_VARIABLE_1.getHitFraction() > result.fraction) {
/* 221 */           SYNTHETIC_LOCAL_VARIABLE_1.setHitFraction(result.fraction);
/*     */         }
/*     */         
/* 224 */         if (SYNTHETIC_LOCAL_VARIABLE_2.getHitFraction() > result.fraction) {
/* 225 */           SYNTHETIC_LOCAL_VARIABLE_2.setHitFraction(result.fraction);
/*     */         }
/*     */         
/* 228 */         if (resultFraction > result.fraction) {
/* 229 */           resultFraction = result.fraction;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 235 */       return resultFraction; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 241 */     if (this.manifoldPtr != null && this.ownManifold) {
/* 242 */       manifoldArray.add(this.manifoldPtr);
/*     */     }
/*     */   }
/*     */   
/*     */   public PersistentManifold getManifold() {
/* 247 */     return this.manifoldPtr;
/*     */   }
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc
/*     */   {
/* 253 */     private final ObjectPool<ConvexConvexAlgorithm> pool = ObjectPool.get(ConvexConvexAlgorithm.class);
/*     */     
/*     */     public ConvexPenetrationDepthSolver pdSolver;
/*     */     public SimplexSolverInterface simplexSolver;
/*     */     
/*     */     public CreateFunc(SimplexSolverInterface simplexSolver, ConvexPenetrationDepthSolver pdSolver) {
/* 259 */       this.simplexSolver = simplexSolver;
/* 260 */       this.pdSolver = pdSolver;
/*     */     }
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 265 */       ConvexConvexAlgorithm algo = (ConvexConvexAlgorithm)this.pool.get();
/* 266 */       algo.init(ci.manifold, ci, body0, body1, this.simplexSolver, this.pdSolver);
/* 267 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 272 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\ConvexConvexAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */