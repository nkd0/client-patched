/*     */ package com.bulletphysics.linearmath;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import javax.vecmath.Matrix3f;
/*     */ import javax.vecmath.Quat4f;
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
/*     */ public class TransformUtil
/*     */ {
/*     */   public static final float SIMDSQRT12 = 0.70710677F;
/*     */   public static final float ANGULAR_MOTION_THRESHOLD = 0.7853982F;
/*     */   
/*     */   public static float recipSqrt(float x) {
/*  44 */     return 1.0F / (float)Math.sqrt(x);
/*     */   }
/*     */   
/*     */   public static void planeSpace1(Vector3f n, Vector3f p, Vector3f q) {
/*  48 */     if (Math.abs(n.z) > 0.70710677F) {
/*     */       
/*  50 */       float a = n.y * n.y + n.z * n.z;
/*  51 */       float k = recipSqrt(a);
/*  52 */       p.set(0.0F, -n.z * k, n.y * k);
/*     */       
/*  54 */       q.set(a * k, -n.x * p.z, n.x * p.y);
/*     */     }
/*     */     else {
/*     */       
/*  58 */       float a = n.x * n.x + n.y * n.y;
/*  59 */       float k = recipSqrt(a);
/*  60 */       p.set(-n.y * k, n.x * k, 0.0F);
/*     */       
/*  62 */       q.set(-n.z * p.y, n.z * p.x, a * k);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void integrateTransform(Transform curTrans, Vector3f linvel, Vector3f angvel, float timeStep, Transform predictedTransform) {
/*  68 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Quat4f(); ((Transform)SYNTHETIC_LOCAL_VARIABLE_4).origin.scaleAdd(SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_0).origin);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       Vector3f axis = stack.get$javax$vecmath$Vector3f();
/*  79 */       float fAngle = SYNTHETIC_LOCAL_VARIABLE_2.length();
/*     */ 
/*     */       
/*  82 */       if (fAngle * SYNTHETIC_LOCAL_VARIABLE_3 > 0.7853982F) {
/*  83 */         fAngle = 0.7853982F / SYNTHETIC_LOCAL_VARIABLE_3;
/*     */       }
/*     */       
/*  86 */       if (fAngle < 0.001F) {
/*     */         
/*  88 */         axis.scale(0.5F * SYNTHETIC_LOCAL_VARIABLE_3 - SYNTHETIC_LOCAL_VARIABLE_3 * SYNTHETIC_LOCAL_VARIABLE_3 * SYNTHETIC_LOCAL_VARIABLE_3 * 0.020833334F * fAngle * fAngle, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       }
/*     */       else {
/*     */         
/*  92 */         axis.scale((float)Math.sin((0.5F * fAngle * SYNTHETIC_LOCAL_VARIABLE_3)) / fAngle, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       } 
/*  94 */       Quat4f dorn = stack.get$javax$vecmath$Quat4f();
/*  95 */       dorn.set(axis.x, axis.y, axis.z, (float)Math.cos((fAngle * SYNTHETIC_LOCAL_VARIABLE_3 * 0.5F)));
/*  96 */       Quat4f orn0 = SYNTHETIC_LOCAL_VARIABLE_0.getRotation(stack.get$javax$vecmath$Quat4f());
/*     */       
/*  98 */       Quat4f predictedOrn = stack.get$javax$vecmath$Quat4f();
/*  99 */       predictedOrn.mul(dorn, orn0);
/* 100 */       predictedOrn.normalize();
/*     */       
/* 102 */       SYNTHETIC_LOCAL_VARIABLE_4.setRotation(predictedOrn); return; }
/* 103 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Quat4f(); }
/*     */   
/*     */   } public static void calculateVelocity(Transform transform0, Transform transform1, float timeStep, Vector3f linVel, Vector3f angVel) {
/* 106 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); SYNTHETIC_LOCAL_VARIABLE_3.sub((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_0).origin);
/* 107 */       SYNTHETIC_LOCAL_VARIABLE_3.scale(1.0F / SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 109 */       Vector3f axis = stack.get$javax$vecmath$Vector3f();
/* 110 */       float[] angle = new float[1];
/* 111 */       calculateDiffAxisAngle((Transform)SYNTHETIC_LOCAL_VARIABLE_0, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, axis, angle);
/* 112 */       SYNTHETIC_LOCAL_VARIABLE_4.scale(angle[0] / SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)axis); return; }
/* 113 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculateDiffAxisAngle(Transform transform0, Transform transform1, Vector3f axis, float[] angle) {
/* 122 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Quat4f(); stack.push$javax$vecmath$Matrix3f(); Matrix3f tmp = stack.get$javax$vecmath$Matrix3f();
/* 123 */       tmp.set(((Transform)SYNTHETIC_LOCAL_VARIABLE_0).basis);
/* 124 */       MatrixUtil.invert(tmp);
/*     */       
/* 126 */       Matrix3f dmat = stack.get$javax$vecmath$Matrix3f();
/* 127 */       dmat.mul(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis, tmp);
/*     */       
/* 129 */       Quat4f dorn = stack.get$javax$vecmath$Quat4f();
/* 130 */       MatrixUtil.getRotation(dmat, dorn);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 135 */       dorn.normalize();
/*     */       
/* 137 */       SYNTHETIC_LOCAL_VARIABLE_3[0] = QuaternionUtil.getAngle(dorn);
/* 138 */       SYNTHETIC_LOCAL_VARIABLE_2.set(dorn.x, dorn.y, dorn.z);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 143 */       float len = SYNTHETIC_LOCAL_VARIABLE_2.lengthSquared();
/* 144 */       if (len < 1.4210855E-14F) {
/* 145 */         SYNTHETIC_LOCAL_VARIABLE_2.set(1.0F, 0.0F, 0.0F);
/*     */       } else {
/*     */         
/* 148 */         SYNTHETIC_LOCAL_VARIABLE_2.scale(1.0F / (float)Math.sqrt(len));
/*     */       }  return; }
/* 150 */     finally { stack.pop$javax$vecmath$Quat4f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\TransformUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */