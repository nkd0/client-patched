/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Point3f;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Sphere
/*     */   extends Shape
/*     */ {
/*     */   float radius;
/*     */   
/*     */   public Sphere(float radius, int layer) {
/*  17 */     super(1, layer);
/*  18 */     this.radius = radius;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  23 */     return this.radius;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox getBoundingBox(BoundingBox out) {
/*  29 */     out.set(-this.radius, -this.radius, -this.radius, this.radius, this.radius, this.radius);
/*  30 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float calcImpact(Sphere sphere, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/*  36 */     float epsilon = 1.0E-4F;
/*     */     
/*  38 */     Transform tr = new Transform();
/*  39 */     Transform invTr = new Transform();
/*     */     
/*  41 */     tr.invert(tr1);
/*  42 */     tr.mul(tr2);
/*     */     
/*  44 */     Point3f otherPoint = new Point3f(tr.origin);
/*     */     
/*  46 */     Vector3f transVelocity = new Vector3f();
/*  47 */     invTr.invert(tr1);
/*  48 */     invTr.transform(velocity, transVelocity);
/*     */     
/*  50 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/*  52 */     Point3f op = new Point3f(otherPoint);
/*  53 */     float lastDist = 1.0F;
/*     */     
/*  55 */     Vector3f sepEdge = new Vector3f();
/*     */     
/*  57 */     for (int iter = 0; iter < 10; iter++) {
/*     */       
/*  59 */       sepEdge.set((Tuple3f)op);
/*  60 */       sepEdge.normalize();
/*     */       
/*  62 */       float min1 = -this.radius;
/*  63 */       float max1 = this.radius;
/*     */       
/*  65 */       float d = ConvexHull.dot(sepEdge, otherPoint);
/*  66 */       float min2 = d - sphere.radius;
/*  67 */       float max2 = d + sphere.radius;
/*     */       
/*  69 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/*  70 */         return 1.0F;
/*     */       }
/*  72 */       float dist = sat.getCurrentDist();
/*  73 */       if (dist > 1.0F)
/*     */         break; 
/*  75 */       if (Math.abs(dist - lastDist) < 1.0E-5F)
/*     */         break; 
/*  77 */       if (dist == -3.4028235E38F) {
/*  78 */         op.set((Tuple3f)transVelocity);
/*     */       } else {
/*  80 */         op.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint);
/*  81 */       }  lastDist = dist;
/*     */     } 
/*     */     
/*  84 */     return sat.finish(this, sphere, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */ 
/*     */   
/*     */   public float calcImpact(Shape shape, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/*     */     Vector3f vec;
/*     */     float dist;
/*  91 */     switch (shape.type) {
/*     */ 
/*     */       
/*     */       case 0:
/*  95 */         vec = new Vector3f();
/*  96 */         vec.negate((Tuple3f)velocity);
/*  97 */         dist = ((ConvexHull)shape).calcImpact(this, tr2, tr1, vec, normalOut, info);
/*  98 */         if (dist < 1.0F) {
/*     */           
/* 100 */           if (normalOut != null)
/* 101 */             normalOut.negate(); 
/* 102 */           if (info != null)
/* 103 */             info.reverse(); 
/*     */         } 
/* 105 */         return dist;
/*     */       
/*     */       case 1:
/* 108 */         return calcImpact((Sphere)shape, tr1, tr2, velocity, normalOut, info);
/*     */       
/*     */       case 2:
/* 111 */         vec = new Vector3f();
/* 112 */         vec.negate((Tuple3f)velocity);
/* 113 */         dist = ((Capsule)shape).calcImpact(this, tr2, tr1, vec, normalOut, info);
/* 114 */         if (dist < 1.0F) {
/*     */           
/* 116 */           if (normalOut != null)
/* 117 */             normalOut.negate(); 
/* 118 */           if (info != null)
/* 119 */             info.reverse(); 
/*     */         } 
/* 121 */         return dist;
/*     */     } 
/*     */     
/* 124 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\Sphere.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */