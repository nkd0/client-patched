/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Matrix4f;
/*     */ import javax.vecmath.Point3f;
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
/*     */ public class Plane
/*     */ {
/*     */   private static final float EPSILON = 0.001F;
/*     */   private static final float C = 1000.0F;
/*     */   public float nx;
/*     */   public float ny;
/*     */   public float nz;
/*     */   public float dist;
/*     */   
/*     */   public Plane() {}
/*     */   
/*     */   public Plane(float nx, float ny, float nz, float dist) {
/*  28 */     this.nx = nx;
/*  29 */     this.ny = ny;
/*  30 */     this.nz = nz;
/*  31 */     this.dist = dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public Plane(Vector3f normal, float dist) {
/*  36 */     this.nx = normal.x;
/*  37 */     this.ny = normal.y;
/*  38 */     this.nz = normal.z;
/*  39 */     this.dist = dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public Plane(Plane p) {
/*  44 */     set(p);
/*     */   }
/*     */ 
/*     */   
/*     */   public void normalize() {
/*  49 */     float ilen = 1.0F / (float)Math.sqrt((this.nx * this.nx + this.ny * this.ny + this.nz * this.nz));
/*  50 */     this.nx *= ilen;
/*  51 */     this.ny *= ilen;
/*  52 */     this.nz *= ilen;
/*  53 */     this.dist *= ilen;
/*     */   }
/*     */ 
/*     */   
/*     */   public float distanceTo(float x, float y, float z) {
/*  58 */     return this.nx * x + this.ny * y + this.nz * z + this.dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public float distanceTo(Tuple3f v) {
/*  63 */     return this.nx * v.x + this.ny * v.y + this.nz * v.z + this.dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public float dot(float x, float y, float z) {
/*  68 */     return this.nx * x + this.ny * y + this.nz * z;
/*     */   }
/*     */ 
/*     */   
/*     */   public float dot(Vector3f vec) {
/*  73 */     return this.nx * vec.x + this.ny * vec.y + this.nz * vec.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Plane p) {
/*  78 */     this.nx = p.nx;
/*  79 */     this.ny = p.ny;
/*  80 */     this.nz = p.nz;
/*  81 */     this.dist = p.dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Matrix4f mat) {
/*  86 */     Vector3f n = new Vector3f();
/*  87 */     Point3f p1 = new Point3f();
/*  88 */     Point3f p2 = new Point3f();
/*  89 */     Point3f p3 = new Point3f();
/*  90 */     Vector3f edge1 = new Vector3f();
/*  91 */     Vector3f edge2 = new Vector3f();
/*     */     
/*  93 */     getNormal(n);
/*  94 */     p1.scale(-this.dist, (Tuple3f)n);
/*     */     
/*  96 */     if (Math.abs(n.y) > 0.9F) {
/*  97 */       edge2.set(1.0F, 0.0F, 0.0F);
/*     */     } else {
/*  99 */       edge2.set(0.0F, 1.0F, 0.0F);
/*     */     } 
/* 101 */     edge1.cross(n, edge2);
/* 102 */     edge2.cross(edge1, n);
/* 103 */     edge1.cross(n, edge2);
/*     */     
/* 105 */     p2.add((Tuple3f)p1, (Tuple3f)edge1);
/* 106 */     p3.add((Tuple3f)p1, (Tuple3f)edge2);
/*     */     
/* 108 */     mat.transform(p1);
/* 109 */     mat.transform(p2);
/* 110 */     mat.transform(p3);
/*     */     
/* 112 */     edge1.sub((Tuple3f)p2, (Tuple3f)p1);
/* 113 */     edge2.sub((Tuple3f)p3, (Tuple3f)p1);
/* 114 */     n.cross(edge2, edge1);
/* 115 */     n.normalize();
/*     */     
/* 117 */     this.nx = n.x;
/* 118 */     this.ny = n.y;
/* 119 */     this.nz = n.z;
/* 120 */     this.dist = -p1.x * this.nx - p1.y * this.ny - p1.z * this.nz;
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Transform tr) {
/* 125 */     Point3f p = new Point3f();
/* 126 */     Vector3f n = new Vector3f();
/* 127 */     getNormal(n);
/* 128 */     p.scale(-this.dist, (Tuple3f)n);
/* 129 */     tr.transform(n);
/* 130 */     tr.transform(p);
/* 131 */     setFromPoint(n, (Tuple3f)p);
/*     */   }
/*     */ 
/*     */   
/*     */   public Classification classify(Tuple3f v) {
/* 136 */     float distance = distanceTo(v);
/*     */     
/* 138 */     if (distance < -0.001F)
/* 139 */       return Classification.BEHIND; 
/* 140 */     if (distance > 0.001F) {
/* 141 */       return Classification.IN_FRONT_OF;
/*     */     }
/* 143 */     return Classification.COINCIDENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOutside(BoundingBox bbox) {
/* 148 */     float px = (this.nx > 0.0F) ? bbox.maxX : bbox.minX;
/* 149 */     float py = (this.ny > 0.0F) ? bbox.maxY : bbox.minY;
/* 150 */     float pz = (this.nz > 0.0F) ? bbox.maxZ : bbox.minZ;
/* 151 */     return (distanceTo(px, py, pz) < 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void invert() {
/* 156 */     this.nx = -this.nx;
/* 157 */     this.ny = -this.ny;
/* 158 */     this.nz = -this.nz;
/* 159 */     this.dist = -this.dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invert(Plane p) {
/* 164 */     this.nx = -p.nx;
/* 165 */     this.ny = -p.ny;
/* 166 */     this.nz = -p.nz;
/* 167 */     this.dist = -p.dist;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 173 */     return String.format("plane(n=(%.4f, %.4f, %.4f),d=%.4f)", new Object[] { Float.valueOf(this.nx), Float.valueOf(this.ny), Float.valueOf(this.nz), Float.valueOf(this.dist) });
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(float nx, float ny, float nz, float dist) {
/* 178 */     this.nx = nx;
/* 179 */     this.ny = ny;
/* 180 */     this.nz = nz;
/* 181 */     this.dist = dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Vector3f normal, float dist) {
/* 186 */     this.nx = normal.x;
/* 187 */     this.ny = normal.y;
/* 188 */     this.nz = normal.z;
/* 189 */     this.dist = dist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFromPoint(Vector3f normal, Tuple3f p) {
/* 194 */     this.nx = normal.x;
/* 195 */     this.ny = normal.y;
/* 196 */     this.nz = normal.z;
/* 197 */     this.dist = -p.x * this.nx - p.y * this.ny - p.z * this.nz;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNormal(Vector3f normal) {
/* 202 */     this.nx = normal.x;
/* 203 */     this.ny = normal.y;
/* 204 */     this.nz = normal.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getNormal(Vector3f out) {
/* 209 */     out.x = this.nx;
/* 210 */     out.y = this.ny;
/* 211 */     out.z = this.nz;
/* 212 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 218 */     if (obj == null || !(obj instanceof Plane)) {
/* 219 */       return false;
/*     */     }
/* 221 */     Plane p = (Plane)obj;
/* 222 */     return (Math.round(p.nx * 1000.0F) == Math.round(this.nx * 1000.0F) && 
/* 223 */       Math.round(p.ny * 1000.0F) == Math.round(this.ny * 1000.0F) && 
/* 224 */       Math.round(p.nz * 1000.0F) == Math.round(this.nz * 1000.0F) && 
/* 225 */       Math.round(p.dist * 1000.0F) == Math.round(this.dist * 1000.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 231 */     long hash = Math.round(this.nx * 1000.0F);
/* 232 */     hash = hash * 31L + Math.round(this.ny * 1000.0F);
/* 233 */     hash = hash * 31L + Math.round(this.nz * 1000.0F);
/* 234 */     hash = hash * 31L + Math.round(this.dist * 1000.0F);
/* 235 */     return (int)(hash ^ hash >>> 32L);
/*     */   }
/*     */   
/*     */   public enum Classification
/*     */   {
/* 240 */     BEHIND,
/* 241 */     IN_FRONT_OF,
/* 242 */     COINCIDENT;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\Plane.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */