/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseProxy;
/*     */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.linearmath.AabbUtil2;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.TransformUtil;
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
/*     */ public class GhostObject
/*     */   extends CollisionObject
/*     */ {
/*  46 */   protected ObjectArrayList<CollisionObject> overlappingObjects = new ObjectArrayList();
/*     */   
/*     */   public GhostObject() {
/*  49 */     this.internalType = CollisionObjectType.GHOST_OBJECT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addOverlappingObjectInternal(BroadphaseProxy otherProxy, BroadphaseProxy thisProxy) {
/*  56 */     CollisionObject otherObject = (CollisionObject)otherProxy.clientObject;
/*  57 */     assert otherObject != null;
/*     */ 
/*     */     
/*  60 */     int index = this.overlappingObjects.indexOf(otherObject);
/*  61 */     if (index == -1)
/*     */     {
/*  63 */       this.overlappingObjects.add(otherObject);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeOverlappingObjectInternal(BroadphaseProxy otherProxy, Dispatcher dispatcher, BroadphaseProxy thisProxy) {
/*  71 */     CollisionObject otherObject = (CollisionObject)otherProxy.clientObject;
/*  72 */     assert otherObject != null;
/*     */     
/*  74 */     int index = this.overlappingObjects.indexOf(otherObject);
/*  75 */     if (index != -1) {
/*  76 */       this.overlappingObjects.set(index, this.overlappingObjects.getQuick(this.overlappingObjects.size() - 1));
/*  77 */       this.overlappingObjects.removeQuick(this.overlappingObjects.size() - 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void convexSweepTest(ConvexShape castShape, Transform convexFromWorld, Transform convexToWorld, CollisionWorld.ConvexResultCallback resultCallback, float allowedCcdPenetration) {
/*  82 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Quat4f(); Transform convexFromTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  83 */       Transform convexToTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/*  85 */       convexFromTrans.set((Transform)SYNTHETIC_LOCAL_VARIABLE_2);
/*  86 */       convexToTrans.set((Transform)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/*  88 */       Vector3f castShapeAabbMin = stack.get$javax$vecmath$Vector3f();
/*  89 */       Vector3f castShapeAabbMax = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */ 
/*     */       
/*  93 */       Vector3f linVel = stack.get$javax$vecmath$Vector3f();
/*  94 */       Vector3f angVel = stack.get$javax$vecmath$Vector3f();
/*  95 */       TransformUtil.calculateVelocity(convexFromTrans, convexToTrans, 1.0F, linVel, angVel);
/*  96 */       Transform R = stack.get$com$bulletphysics$linearmath$Transform();
/*  97 */       R.setIdentity();
/*  98 */       R.setRotation(convexFromTrans.getRotation(stack.get$javax$vecmath$Quat4f()));
/*  99 */       SYNTHETIC_LOCAL_VARIABLE_1.calculateTemporalAabb(R, linVel, angVel, 1.0F, castShapeAabbMin, castShapeAabbMax);
/*     */ 
/*     */       
/* 102 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */ 
/*     */ 
/*     */       
/* 106 */       for (int i = 0; i < this.overlappingObjects.size(); i++) {
/* 107 */         CollisionObject collisionObject = (CollisionObject)this.overlappingObjects.getQuick(i);
/*     */ 
/*     */         
/* 110 */         if (SYNTHETIC_LOCAL_VARIABLE_4.needsCollision(collisionObject.getBroadphaseHandle())) {
/*     */           
/* 112 */           Vector3f collisionObjectAabbMin = stack.get$javax$vecmath$Vector3f();
/* 113 */           Vector3f collisionObjectAabbMax = stack.get$javax$vecmath$Vector3f();
/* 114 */           collisionObject.getCollisionShape().getAabb(collisionObject.getWorldTransform(tmpTrans), collisionObjectAabbMin, collisionObjectAabbMax);
/* 115 */           AabbUtil2.aabbExpand(collisionObjectAabbMin, collisionObjectAabbMax, castShapeAabbMin, castShapeAabbMax);
/* 116 */           float[] hitLambda = { 1.0F };
/* 117 */           Vector3f hitNormal = stack.get$javax$vecmath$Vector3f();
/* 118 */           if (AabbUtil2.rayAabb(((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_3).origin, collisionObjectAabbMin, collisionObjectAabbMax, hitLambda, hitNormal)) {
/* 119 */             CollisionWorld.objectQuerySingle((ConvexShape)SYNTHETIC_LOCAL_VARIABLE_1, convexFromTrans, convexToTrans, collisionObject, collisionObject.getCollisionShape(), collisionObject.getWorldTransform(tmpTrans), (CollisionWorld.ConvexResultCallback)SYNTHETIC_LOCAL_VARIABLE_4, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 128 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Quat4f(); }
/*     */   
/*     */   } public void rayTest(Vector3f rayFromWorld, Vector3f rayToWorld, CollisionWorld.RayResultCallback resultCallback) {
/* 131 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); Transform rayFromTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 132 */       rayFromTrans.setIdentity();
/* 133 */       rayFromTrans.origin.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 134 */       Transform rayToTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 135 */       rayToTrans.setIdentity();
/* 136 */       rayToTrans.origin.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 138 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 140 */       for (int i = 0; i < this.overlappingObjects.size(); i++) {
/* 141 */         CollisionObject collisionObject = (CollisionObject)this.overlappingObjects.getQuick(i);
/*     */ 
/*     */         
/* 144 */         if (SYNTHETIC_LOCAL_VARIABLE_3.needsCollision(collisionObject.getBroadphaseHandle())) {
/* 145 */           CollisionWorld.rayTestSingle(rayFromTrans, rayToTrans, collisionObject, collisionObject.getCollisionShape(), collisionObject.getWorldTransform(tmpTrans), (CollisionWorld.RayResultCallback)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 152 */     { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   } public int getNumOverlappingObjects() {
/* 155 */     return this.overlappingObjects.size();
/*     */   }
/*     */   
/*     */   public CollisionObject getOverlappingObject(int index) {
/* 159 */     return (CollisionObject)this.overlappingObjects.getQuick(index);
/*     */   }
/*     */   
/*     */   public ObjectArrayList<CollisionObject> getOverlappingPairs() {
/* 163 */     return this.overlappingObjects;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GhostObject upcast(CollisionObject colObj) {
/* 171 */     if (colObj.getInternalType() == CollisionObjectType.GHOST_OBJECT) {
/* 172 */       return (GhostObject)colObj;
/*     */     }
/*     */     
/* 175 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\GhostObject.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */