/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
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
/*     */ public class SphereSphereCollisionAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*     */   private boolean ownManifold;
/*     */   private PersistentManifold manifoldPtr;
/*     */   
/*     */   public void init(PersistentManifold mf, CollisionAlgorithmConstructionInfo ci, CollisionObject col0, CollisionObject col1) {
/*  49 */     super.init(ci);
/*  50 */     this.manifoldPtr = mf;
/*     */     
/*  52 */     if (this.manifoldPtr == null) {
/*  53 */       this.manifoldPtr = this.dispatcher.getNewManifold(col0, col1);
/*  54 */       this.ownManifold = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(CollisionAlgorithmConstructionInfo ci) {
/*  60 */     super.init(ci);
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  65 */     if (this.ownManifold) {
/*  66 */       if (this.manifoldPtr != null) {
/*  67 */         this.dispatcher.releaseManifold(this.manifoldPtr);
/*     */       }
/*  69 */       this.manifoldPtr = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject col0, CollisionObject col1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  75 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); if (this.manifoldPtr == null) {
/*     */         return;
/*     */       }
/*     */       
/*  79 */       Transform tmpTrans1 = stack.get$com$bulletphysics$linearmath$Transform();
/*  80 */       Transform tmpTrans2 = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/*  82 */       SYNTHETIC_LOCAL_VARIABLE_4.setPersistentManifold(this.manifoldPtr);
/*     */       
/*  84 */       SphereShape sphere0 = (SphereShape)SYNTHETIC_LOCAL_VARIABLE_1.getCollisionShape();
/*  85 */       SphereShape sphere1 = (SphereShape)SYNTHETIC_LOCAL_VARIABLE_2.getCollisionShape();
/*     */       
/*  87 */       Vector3f diff = stack.get$javax$vecmath$Vector3f();
/*  88 */       diff.sub((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans1)).origin, (Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(tmpTrans2)).origin);
/*     */       
/*  90 */       float len = diff.length();
/*  91 */       float radius0 = sphere0.getRadius();
/*  92 */       float radius1 = sphere1.getRadius();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  99 */       if (len > radius0 + radius1) {
/*     */         
/* 101 */         SYNTHETIC_LOCAL_VARIABLE_4.refreshContactPoints();
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 106 */       float dist = len - radius0 + radius1;
/*     */       
/* 108 */       Vector3f normalOnSurfaceB = stack.get$javax$vecmath$Vector3f();
/* 109 */       normalOnSurfaceB.set(1.0F, 0.0F, 0.0F);
/* 110 */       if (len > 1.1920929E-7F) {
/* 111 */         normalOnSurfaceB.scale(1.0F / len, (Tuple3f)diff);
/*     */       }
/*     */       
/* 114 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/* 117 */       Vector3f pos0 = stack.get$javax$vecmath$Vector3f();
/* 118 */       tmp.scale(radius0, (Tuple3f)normalOnSurfaceB);
/* 119 */       pos0.sub((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(tmpTrans1)).origin, (Tuple3f)tmp);
/*     */ 
/*     */       
/* 122 */       Vector3f pos1 = stack.get$javax$vecmath$Vector3f();
/* 123 */       tmp.scale(radius1, (Tuple3f)normalOnSurfaceB);
/* 124 */       pos1.add((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(tmpTrans2)).origin, (Tuple3f)tmp);
/*     */ 
/*     */       
/* 127 */       SYNTHETIC_LOCAL_VARIABLE_4.addContactPoint(normalOnSurfaceB, pos1, dist);
/*     */ 
/*     */       
/* 130 */       SYNTHETIC_LOCAL_VARIABLE_4.refreshContactPoints(); return; }
/*     */     finally
/* 132 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 136 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 141 */     if (this.manifoldPtr != null && this.ownManifold) {
/* 142 */       manifoldArray.add(this.manifoldPtr);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc
/*     */   {
/* 149 */     private final ObjectPool<SphereSphereCollisionAlgorithm> pool = ObjectPool.get(SphereSphereCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 153 */       SphereSphereCollisionAlgorithm algo = (SphereSphereCollisionAlgorithm)this.pool.get();
/* 154 */       algo.init(null, ci, body0, body1);
/* 155 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 160 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\SphereSphereCollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */