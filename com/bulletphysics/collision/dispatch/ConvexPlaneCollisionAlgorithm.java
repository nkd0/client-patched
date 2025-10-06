/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.collision.shapes.StaticPlaneShape;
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
/*     */ public class ConvexPlaneCollisionAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*     */   private boolean ownManifold;
/*     */   private PersistentManifold manifoldPtr;
/*     */   private boolean isSwapped;
/*     */   
/*     */   public void init(PersistentManifold mf, CollisionAlgorithmConstructionInfo ci, CollisionObject col0, CollisionObject col1, boolean isSwapped) {
/*  50 */     init(ci);
/*  51 */     this.ownManifold = false;
/*  52 */     this.manifoldPtr = mf;
/*  53 */     this.isSwapped = isSwapped;
/*     */     
/*  55 */     CollisionObject convexObj = isSwapped ? col1 : col0;
/*  56 */     CollisionObject planeObj = isSwapped ? col0 : col1;
/*     */     
/*  58 */     if (this.manifoldPtr == null && this.dispatcher.needsCollision(convexObj, planeObj)) {
/*  59 */       this.manifoldPtr = this.dispatcher.getNewManifold(convexObj, planeObj);
/*  60 */       this.ownManifold = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  66 */     if (this.ownManifold) {
/*  67 */       if (this.manifoldPtr != null) {
/*  68 */         this.dispatcher.releaseManifold(this.manifoldPtr);
/*     */       }
/*  70 */       this.manifoldPtr = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  76 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); if (this.manifoldPtr == null) {
/*     */         return;
/*     */       }
/*     */       
/*  80 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/*  82 */       Object object1 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_1;
/*  83 */       Object object2 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_1 : SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/*  85 */       ConvexShape convexShape = (ConvexShape)object1.getCollisionShape();
/*  86 */       StaticPlaneShape planeShape = (StaticPlaneShape)object2.getCollisionShape();
/*     */       
/*  88 */       boolean hasCollision = false;
/*  89 */       Vector3f planeNormal = planeShape.getPlaneNormal(stack.get$javax$vecmath$Vector3f());
/*  90 */       float planeConstant = planeShape.getPlaneConstant();
/*     */       
/*  92 */       Transform planeInConvex = stack.get$com$bulletphysics$linearmath$Transform();
/*  93 */       object1.getWorldTransform(planeInConvex);
/*  94 */       planeInConvex.inverse();
/*  95 */       planeInConvex.mul(object2.getWorldTransform(tmpTrans));
/*     */       
/*  97 */       Transform convexInPlaneTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  98 */       convexInPlaneTrans.inverse(object2.getWorldTransform(tmpTrans));
/*  99 */       convexInPlaneTrans.mul(object1.getWorldTransform(tmpTrans));
/*     */       
/* 101 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 102 */       tmp.negate((Tuple3f)planeNormal);
/* 103 */       planeInConvex.basis.transform((Tuple3f)tmp);
/*     */       
/* 105 */       Vector3f vtx = convexShape.localGetSupportingVertex(tmp, stack.get$javax$vecmath$Vector3f());
/* 106 */       Vector3f vtxInPlane = stack.get$javax$vecmath$Vector3f(vtx);
/* 107 */       convexInPlaneTrans.transform(vtxInPlane);
/*     */       
/* 109 */       float distance = planeNormal.dot(vtxInPlane) - planeConstant;
/*     */       
/* 111 */       Vector3f vtxInPlaneProjected = stack.get$javax$vecmath$Vector3f();
/* 112 */       tmp.scale(distance, (Tuple3f)planeNormal);
/* 113 */       vtxInPlaneProjected.sub((Tuple3f)vtxInPlane, (Tuple3f)tmp);
/*     */       
/* 115 */       Vector3f vtxInPlaneWorld = stack.get$javax$vecmath$Vector3f(vtxInPlaneProjected);
/* 116 */       object2.getWorldTransform(tmpTrans).transform(vtxInPlaneWorld);
/*     */       
/* 118 */       hasCollision = (distance < this.manifoldPtr.getContactBreakingThreshold());
/* 119 */       SYNTHETIC_LOCAL_VARIABLE_4.setPersistentManifold(this.manifoldPtr);
/* 120 */       if (hasCollision) {
/*     */         
/* 122 */         Vector3f normalOnSurfaceB = stack.get$javax$vecmath$Vector3f(planeNormal);
/* 123 */         (object2.getWorldTransform(tmpTrans)).basis.transform((Tuple3f)normalOnSurfaceB);
/*     */         
/* 125 */         Vector3f pOnB = stack.get$javax$vecmath$Vector3f(vtxInPlaneWorld);
/* 126 */         SYNTHETIC_LOCAL_VARIABLE_4.addContactPoint(normalOnSurfaceB, pOnB, distance);
/*     */       } 
/* 128 */       if (this.ownManifold && 
/* 129 */         this.manifoldPtr.getNumContacts() != 0)
/* 130 */         SYNTHETIC_LOCAL_VARIABLE_4.refreshContactPoints(); 
/*     */       return; }
/*     */     finally
/* 133 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 138 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 143 */     if (this.manifoldPtr != null && this.ownManifold) {
/* 144 */       manifoldArray.add(this.manifoldPtr);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc
/*     */   {
/* 151 */     private final ObjectPool<ConvexPlaneCollisionAlgorithm> pool = ObjectPool.get(ConvexPlaneCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 155 */       ConvexPlaneCollisionAlgorithm algo = (ConvexPlaneCollisionAlgorithm)this.pool.get();
/* 156 */       if (!this.swapped) {
/* 157 */         algo.init(null, ci, body0, body1, false);
/*     */       } else {
/*     */         
/* 160 */         algo.init(null, ci, body0, body1, true);
/*     */       } 
/* 162 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 167 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\ConvexPlaneCollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */