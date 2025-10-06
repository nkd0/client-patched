/*     */ package com.bulletphysics.collision.narrowphase;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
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
/*     */ public abstract class TriangleRaycastCallback
/*     */   extends TriangleCallback
/*     */ {
/*  39 */   public final Vector3f from = new Vector3f();
/*  40 */   public final Vector3f to = new Vector3f();
/*     */   
/*     */   public float hitFraction;
/*     */   
/*     */   public TriangleRaycastCallback(Vector3f from, Vector3f to) {
/*  45 */     this.from.set((Tuple3f)from);
/*  46 */     this.to.set((Tuple3f)to);
/*  47 */     this.hitFraction = 1.0F;
/*     */   }
/*     */   
/*     */   public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/*  51 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object1 = SYNTHETIC_LOCAL_VARIABLE_1[0];
/*  52 */       Object object2 = SYNTHETIC_LOCAL_VARIABLE_1[1];
/*  53 */       Object object3 = SYNTHETIC_LOCAL_VARIABLE_1[2];
/*     */       
/*  55 */       Vector3f v10 = stack.get$javax$vecmath$Vector3f();
/*  56 */       v10.sub((Tuple3f)object2, (Tuple3f)object1);
/*     */       
/*  58 */       Vector3f v20 = stack.get$javax$vecmath$Vector3f();
/*  59 */       v20.sub((Tuple3f)object3, (Tuple3f)object1);
/*     */       
/*  61 */       Vector3f triangleNormal = stack.get$javax$vecmath$Vector3f();
/*  62 */       triangleNormal.cross(v10, v20);
/*     */       
/*  64 */       float dist = object1.dot(triangleNormal);
/*  65 */       float dist_a = triangleNormal.dot(this.from);
/*  66 */       dist_a -= dist;
/*  67 */       float dist_b = triangleNormal.dot(this.to);
/*  68 */       dist_b -= dist;
/*     */       
/*  70 */       if (dist_a * dist_b >= 0.0F) {
/*     */         return;
/*     */       }
/*     */       
/*  74 */       float proj_length = dist_a - dist_b;
/*  75 */       float distance = dist_a / proj_length;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  81 */       if (distance < this.hitFraction) {
/*  82 */         float edge_tolerance = triangleNormal.lengthSquared();
/*  83 */         edge_tolerance *= -1.0E-4F;
/*  84 */         Vector3f point = new Vector3f();
/*  85 */         VectorUtil.setInterpolate3(point, this.from, this.to, distance);
/*     */         
/*  87 */         Vector3f v0p = stack.get$javax$vecmath$Vector3f();
/*  88 */         v0p.sub((Tuple3f)object1, (Tuple3f)point);
/*  89 */         Vector3f v1p = stack.get$javax$vecmath$Vector3f();
/*  90 */         v1p.sub((Tuple3f)object2, (Tuple3f)point);
/*  91 */         Vector3f cp0 = stack.get$javax$vecmath$Vector3f();
/*  92 */         cp0.cross(v0p, v1p);
/*     */         
/*  94 */         if (cp0.dot(triangleNormal) >= edge_tolerance) {
/*  95 */           Vector3f v2p = stack.get$javax$vecmath$Vector3f();
/*  96 */           v2p.sub((Tuple3f)object3, (Tuple3f)point);
/*  97 */           Vector3f cp1 = stack.get$javax$vecmath$Vector3f();
/*  98 */           cp1.cross(v1p, v2p);
/*  99 */           if (cp1.dot(triangleNormal) >= edge_tolerance) {
/* 100 */             Vector3f cp2 = stack.get$javax$vecmath$Vector3f();
/* 101 */             cp2.cross(v2p, v0p);
/*     */             
/* 103 */             if (cp2.dot(triangleNormal) >= edge_tolerance)
/*     */             {
/* 105 */               if (dist_a > 0.0F) {
/* 106 */                 this.hitFraction = reportHit(triangleNormal, distance, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3);
/*     */               } else {
/*     */                 
/* 109 */                 Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 110 */                 tmp.negate((Tuple3f)triangleNormal);
/* 111 */                 this.hitFraction = reportHit(tmp, distance, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3);
/*     */               }  } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       return; }
/*     */     finally
/* 118 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public abstract float reportHit(Vector3f paramVector3f, float paramFloat, int paramInt1, int paramInt2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\TriangleRaycastCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */