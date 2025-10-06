/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Matrix3f;
/*     */ import javax.vecmath.Matrix4f;
/*     */ import javax.vecmath.Point3f;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Transform
/*     */ {
/*  14 */   final Point3f origin = new Point3f();
/*  15 */   final Matrix3f basis = new Matrix3f();
/*     */ 
/*     */ 
/*     */   
/*     */   public Transform() {}
/*     */ 
/*     */   
/*     */   public Transform(Matrix3f mat) {
/*  23 */     this.origin.set(0.0F, 0.0F, 0.0F);
/*  24 */     this.basis.set(mat);
/*     */   }
/*     */ 
/*     */   
/*     */   public Transform(Matrix4f mat) {
/*  29 */     set(mat);
/*     */   }
/*     */ 
/*     */   
/*     */   public Transform(Transform tr) {
/*  34 */     set(tr);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Transform tr) {
/*  39 */     this.origin.set((Tuple3f)tr.origin);
/*  40 */     this.basis.set(tr.basis);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Matrix3f mat) {
/*  45 */     this.origin.set(0.0F, 0.0F, 0.0F);
/*  46 */     this.basis.set(mat);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Matrix4f mat) {
/*  51 */     this.origin.set(mat.m03, mat.m13, mat.m23);
/*  52 */     mat.getRotationScale(this.basis);
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Point3f p) {
/*  57 */     transform(p, p);
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Point3f p, Point3f out) {
/*  62 */     this.basis.transform((Tuple3f)p, (Tuple3f)out);
/*  63 */     out.add((Tuple3f)this.origin);
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Vector3f v) {
/*  68 */     transform(v, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Vector3f v, Vector3f out) {
/*  73 */     this.basis.transform((Tuple3f)v, (Tuple3f)out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIdentity() {
/*  78 */     this.origin.set(0.0F, 0.0F, 0.0F);
/*  79 */     this.basis.setIdentity();
/*     */   }
/*     */ 
/*     */   
/*     */   public void invert() {
/*  84 */     this.basis.transpose();
/*  85 */     this.origin.negate();
/*  86 */     this.basis.transform((Tuple3f)this.origin);
/*     */   }
/*     */ 
/*     */   
/*     */   public void invert(Transform tr) {
/*  91 */     set(tr);
/*  92 */     invert();
/*     */   }
/*     */ 
/*     */   
/*     */   public void mul(Transform tr) {
/*  97 */     Point3f p = new Point3f(tr.origin);
/*  98 */     transform(p, p);
/*  99 */     this.origin.set((Tuple3f)p);
/* 100 */     this.basis.mul(tr.basis);
/*     */   }
/*     */ 
/*     */   
/*     */   public void mul(Transform tr1, Transform tr2) {
/* 105 */     Point3f p = new Point3f(tr2.origin);
/* 106 */     tr1.transform(p, p);
/* 107 */     this.origin.set((Tuple3f)p);
/* 108 */     this.basis.mul(tr1.basis, tr2.basis);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getMatrix(Matrix4f out) {
/* 113 */     out.set(this.basis);
/* 114 */     out.m03 = this.origin.x;
/* 115 */     out.m13 = this.origin.y;
/* 116 */     out.m23 = this.origin.z;
/* 117 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotX(float angle) {
/* 122 */     this.origin.set(0.0F, 0.0F, 0.0F);
/* 123 */     this.basis.rotX(angle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotY(float angle) {
/* 128 */     this.origin.set(0.0F, 0.0F, 0.0F);
/* 129 */     this.basis.rotY(angle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotZ(float angle) {
/* 134 */     this.origin.set(0.0F, 0.0F, 0.0F);
/* 135 */     this.basis.rotZ(angle);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 141 */     if (obj == null || !(obj instanceof Transform)) {
/* 142 */       return false;
/*     */     }
/* 144 */     Transform tr = (Transform)obj;
/* 145 */     return (this.basis.equals(tr.basis) && this.origin.equals((Tuple3f)tr.origin));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 151 */     int hash = 3;
/* 152 */     hash = 41 * hash + this.basis.hashCode();
/* 153 */     hash = 41 * hash + this.origin.hashCode();
/* 154 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 160 */     return String.format("transform(origin=(%.4f, %.4f, %.4f),basis=(%s))", new Object[] { Float.valueOf(this.origin.x), Float.valueOf(this.origin.y), Float.valueOf(this.origin.z), this.basis.toString() });
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\Transform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */