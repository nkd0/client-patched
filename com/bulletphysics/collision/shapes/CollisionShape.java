/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ public abstract class CollisionShape
/*     */ {
/*     */   protected Object userPointer;
/*     */   
/*     */   public abstract void getAabb(Transform paramTransform, Vector3f paramVector3f1, Vector3f paramVector3f2);
/*     */   
/*     */   public void getBoundingSphere(Vector3f center, float[] radius) {
/*  48 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  50 */       Transform tr = stack.get$com$bulletphysics$linearmath$Transform();
/*  51 */       tr.setIdentity();
/*  52 */       Vector3f aabbMin = stack.get$javax$vecmath$Vector3f(), aabbMax = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  54 */       getAabb(tr, aabbMin, aabbMax);
/*     */       
/*  56 */       tmp.sub((Tuple3f)aabbMax, (Tuple3f)aabbMin);
/*  57 */       SYNTHETIC_LOCAL_VARIABLE_2[0] = tmp.length() * 0.5F;
/*     */       
/*  59 */       tmp.add((Tuple3f)aabbMin, (Tuple3f)aabbMax);
/*  60 */       SYNTHETIC_LOCAL_VARIABLE_1.scale(0.5F, (Tuple3f)tmp); return; }
/*  61 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public float getAngularMotionDisc() {
/*  65 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f center = stack.get$javax$vecmath$Vector3f();
/*  66 */       float[] disc = new float[1];
/*  67 */       getBoundingSphere(center, disc);
/*  68 */       disc[0] = disc[0] + center.length();
/*  69 */       return disc[0]; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateTemporalAabb(Transform curTrans, Vector3f linvel, Vector3f angvel, float timeStep, Vector3f temporalAabbMin, Vector3f temporalAabbMax) {
/*  76 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); getAabb((Transform)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_5, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_6);
/*     */       
/*  78 */       float temporalAabbMaxx = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_6).x;
/*  79 */       float temporalAabbMaxy = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_6).y;
/*  80 */       float temporalAabbMaxz = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_6).z;
/*  81 */       float temporalAabbMinx = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_5).x;
/*  82 */       float temporalAabbMiny = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_5).y;
/*  83 */       float temporalAabbMinz = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_5).z;
/*     */ 
/*     */       
/*  86 */       Vector3f linMotion = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  87 */       linMotion.scale(SYNTHETIC_LOCAL_VARIABLE_4);
/*     */ 
/*     */       
/*  90 */       if (linMotion.x > 0.0F) {
/*  91 */         temporalAabbMaxx += linMotion.x;
/*     */       } else {
/*     */         
/*  94 */         temporalAabbMinx += linMotion.x;
/*     */       } 
/*  96 */       if (linMotion.y > 0.0F) {
/*  97 */         temporalAabbMaxy += linMotion.y;
/*     */       } else {
/*     */         
/* 100 */         temporalAabbMiny += linMotion.y;
/*     */       } 
/* 102 */       if (linMotion.z > 0.0F) {
/* 103 */         temporalAabbMaxz += linMotion.z;
/*     */       } else {
/*     */         
/* 106 */         temporalAabbMinz += linMotion.z;
/*     */       } 
/*     */ 
/*     */       
/* 110 */       float angularMotion = SYNTHETIC_LOCAL_VARIABLE_3.length() * getAngularMotionDisc() * SYNTHETIC_LOCAL_VARIABLE_4;
/* 111 */       Vector3f angularMotion3d = stack.get$javax$vecmath$Vector3f();
/* 112 */       angularMotion3d.set(angularMotion, angularMotion, angularMotion);
/* 113 */       SYNTHETIC_LOCAL_VARIABLE_5.set(temporalAabbMinx, temporalAabbMiny, temporalAabbMinz);
/* 114 */       SYNTHETIC_LOCAL_VARIABLE_6.set(temporalAabbMaxx, temporalAabbMaxy, temporalAabbMaxz);
/*     */       
/* 116 */       SYNTHETIC_LOCAL_VARIABLE_5.sub((Tuple3f)angularMotion3d);
/* 117 */       SYNTHETIC_LOCAL_VARIABLE_6.add((Tuple3f)angularMotion3d); return; }
/* 118 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public boolean isPolyhedral() {
/* 122 */     return getShapeType().isPolyhedral();
/*     */   }
/*     */   
/*     */   public boolean isConvex() {
/* 126 */     return getShapeType().isConvex();
/*     */   }
/*     */   
/*     */   public boolean isConcave() {
/* 130 */     return getShapeType().isConcave();
/*     */   }
/*     */   
/*     */   public boolean isCompound() {
/* 134 */     return getShapeType().isCompound();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInfinite() {
/* 139 */     return getShapeType().isInfinite();
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract BroadphaseNativeType getShapeType();
/*     */ 
/*     */   
/*     */   public abstract void setLocalScaling(Vector3f paramVector3f);
/*     */ 
/*     */   
/*     */   public abstract Vector3f getLocalScaling(Vector3f paramVector3f);
/*     */ 
/*     */   
/*     */   public abstract void calculateLocalInertia(float paramFloat, Vector3f paramVector3f);
/*     */   
/*     */   public abstract String getName();
/*     */   
/*     */   public abstract void setMargin(float paramFloat);
/*     */   
/*     */   public abstract float getMargin();
/*     */   
/*     */   public void setUserPointer(Object userPtr) {
/* 161 */     this.userPointer = userPtr;
/*     */   }
/*     */   
/*     */   public Object getUserPointer() {
/* 165 */     return this.userPointer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CollisionShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */