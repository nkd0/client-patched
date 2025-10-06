/*     */ package com.bulletphysics.collision.narrowphase;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ 
/*     */ 
/*     */ public class GjkConvexCast
/*     */   extends ConvexCast
/*     */ {
/*  42 */   protected final ObjectPool<DiscreteCollisionDetectorInterface.ClosestPointInput> pointInputsPool = ObjectPool.get(DiscreteCollisionDetectorInterface.ClosestPointInput.class);
/*     */ 
/*     */   
/*     */   private static final int MAX_ITERATIONS = 32;
/*     */ 
/*     */   
/*     */   private SimplexSolverInterface simplexSolver;
/*     */   
/*     */   private ConvexShape convexA;
/*     */   
/*     */   private ConvexShape convexB;
/*     */   
/*  54 */   private GjkPairDetector gjk = new GjkPairDetector();
/*     */   
/*     */   public GjkConvexCast(ConvexShape convexA, ConvexShape convexB, SimplexSolverInterface simplexSolver) {
/*  57 */     this.simplexSolver = simplexSolver;
/*  58 */     this.convexA = convexA;
/*  59 */     this.convexB = convexB;
/*     */   }
/*     */   
/*     */   public boolean calcTimeOfImpact(Transform fromA, Transform toA, Transform fromB, Transform toB, ConvexCast.CastResult result) {
/*  63 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); this.simplexSolver.reset();
/*     */ 
/*     */ 
/*     */       
/*  67 */       Vector3f linVelA = stack.get$javax$vecmath$Vector3f();
/*  68 */       Vector3f linVelB = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  70 */       linVelA.sub((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/*  71 */       linVelB.sub((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_4).origin, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_3).origin);
/*     */       
/*  73 */       float radius = 0.001F;
/*  74 */       float lambda = 0.0F;
/*  75 */       Vector3f v = stack.get$javax$vecmath$Vector3f();
/*  76 */       v.set(1.0F, 0.0F, 0.0F);
/*     */       
/*  78 */       int maxIter = 32;
/*     */       
/*  80 */       Vector3f n = stack.get$javax$vecmath$Vector3f();
/*  81 */       n.set(0.0F, 0.0F, 0.0F);
/*  82 */       boolean hasResult = false;
/*  83 */       Vector3f c = stack.get$javax$vecmath$Vector3f();
/*  84 */       Vector3f r = stack.get$javax$vecmath$Vector3f();
/*  85 */       r.sub((Tuple3f)linVelA, (Tuple3f)linVelB);
/*     */       
/*  87 */       float lastLambda = lambda;
/*     */ 
/*     */       
/*  90 */       int numIter = 0;
/*     */ 
/*     */       
/*  93 */       Transform identityTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  94 */       identityTrans.setIdentity();
/*     */ 
/*     */ 
/*     */       
/*  98 */       PointCollector pointCollector = new PointCollector();
/*     */       
/* 100 */       this.gjk.init(this.convexA, this.convexB, this.simplexSolver, (ConvexPenetrationDepthSolver)null);
/* 101 */       DiscreteCollisionDetectorInterface.ClosestPointInput input = (DiscreteCollisionDetectorInterface.ClosestPointInput)this.pointInputsPool.get();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     finally
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 186 */       stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\GjkConvexCast.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */