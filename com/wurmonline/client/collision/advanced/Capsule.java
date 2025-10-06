/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Point3f;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Capsule
/*     */   extends Shape
/*     */ {
/*  13 */   final Point3f point1 = new Point3f();
/*  14 */   final Point3f point2 = new Point3f();
/*     */   
/*     */   float radius;
/*     */   
/*     */   private Capsule(int layer) {
/*  19 */     super(2, layer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Capsule createX(float length, float radius, int layer) {
/*  27 */     Capsule cap = new Capsule(layer);
/*  28 */     cap.point1.set(-length * 0.5F, 0.0F, 0.0F);
/*  29 */     cap.point2.set(length * 0.5F, 0.0F, 0.0F);
/*  30 */     cap.radius = radius;
/*  31 */     return cap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Capsule createY(float length, float radius, int layer) {
/*  39 */     Capsule cap = new Capsule(layer);
/*  40 */     cap.point1.set(0.0F, -length * 0.5F, 0.0F);
/*  41 */     cap.point2.set(0.0F, length * 0.5F, 0.0F);
/*  42 */     cap.radius = radius;
/*  43 */     return cap;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Capsule createY2(float length, float radius, int layer) {
/*  48 */     Capsule cap = new Capsule(layer);
/*  49 */     cap.point1.set(0.0F, 0.0F, 0.0F);
/*  50 */     cap.point2.set(0.0F, length, 0.0F);
/*  51 */     cap.radius = radius;
/*  52 */     return cap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Capsule createZ(float length, float radius, int layer) {
/*  60 */     Capsule cap = new Capsule(layer);
/*  61 */     cap.point1.set(0.0F, 0.0F, -length * 0.5F);
/*  62 */     cap.point2.set(0.0F, 0.0F, length * 0.5F);
/*  63 */     cap.radius = radius;
/*  64 */     return cap;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  69 */     return this.radius;
/*     */   }
/*     */ 
/*     */   
/*     */   public Point3f getPoint1(Point3f out) {
/*  74 */     out.set((Tuple3f)this.point1);
/*  75 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public Point3f getPoint2(Point3f out) {
/*  80 */     out.set((Tuple3f)this.point2);
/*  81 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox getBoundingBox(BoundingBox out) {
/*  87 */     out.set(this.point1.x - this.radius, this.point1.y - this.radius, this.point1.z - this.radius, this.point2.x + this.radius, this.point2.y + this.radius, this.point2.z + this.radius);
/*  88 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float calcImpact(Capsule capsule, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/*  94 */     float epsilon = 1.0E-4F;
/*     */     
/*  96 */     Transform tr = new Transform();
/*  97 */     Transform invTr = new Transform();
/*     */     
/*  99 */     tr.invert(tr1);
/* 100 */     tr.mul(tr2);
/*     */     
/* 102 */     Point3f otherPoint1 = new Point3f(capsule.point1);
/* 103 */     Point3f otherPoint2 = new Point3f(capsule.point2);
/* 104 */     tr.transform(otherPoint1);
/* 105 */     tr.transform(otherPoint2);
/*     */     
/* 107 */     Vector3f transVelocity = new Vector3f();
/* 108 */     invTr.invert(tr1);
/* 109 */     invTr.transform(velocity, transVelocity);
/*     */     
/* 111 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/* 113 */     Vector3f sepEdge = new Vector3f();
/*     */     
/* 115 */     Vector3f edge1 = new Vector3f();
/* 116 */     Vector3f edge2 = new Vector3f();
/* 117 */     edge1.sub((Tuple3f)this.point2, (Tuple3f)this.point1);
/* 118 */     edge2.sub((Tuple3f)otherPoint2, (Tuple3f)otherPoint1);
/* 119 */     sepEdge.cross(edge1, edge2);
/* 120 */     if (!ConvexHull.isEmptyVector(sepEdge)) {
/*     */       
/* 122 */       sepEdge.normalize();
/*     */       
/* 124 */       float d1 = ConvexHull.dot(sepEdge, this.point1);
/* 125 */       float d2 = ConvexHull.dot(sepEdge, this.point2);
/* 126 */       float min1 = Math.min(d1, d2) - this.radius;
/* 127 */       float max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 129 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 130 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 131 */       float min2 = Math.min(d1, d2) - capsule.radius;
/* 132 */       float max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 134 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 135 */         return 1.0F;
/*     */       }
/*     */     } 
/* 138 */     Point3f op1 = new Point3f(otherPoint1);
/* 139 */     Point3f op2 = new Point3f(otherPoint2);
/* 140 */     float lastDist = 1.0F;
/*     */     
/* 142 */     Vector3f vec = new Vector3f();
/* 143 */     Vector3f vec2 = new Vector3f();
/*     */     
/* 145 */     for (int iter = 0; iter < 10; iter++) {
/*     */       
/* 147 */       vec.sub((Tuple3f)this.point1, (Tuple3f)op1);
/* 148 */       vec2.sub((Tuple3f)op2, (Tuple3f)op1);
/* 149 */       float t = vec.dot(vec2) / vec2.dot(vec2);
/* 150 */       vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)op1);
/* 151 */       vec2.sub((Tuple3f)this.point1, (Tuple3f)vec);
/*     */       
/* 153 */       sepEdge.set((Tuple3f)vec2);
/* 154 */       sepEdge.normalize();
/*     */       
/* 156 */       float d1 = ConvexHull.dot(sepEdge, this.point1);
/* 157 */       float d2 = ConvexHull.dot(sepEdge, this.point2);
/* 158 */       float min1 = Math.min(d1, d2) - this.radius;
/* 159 */       float max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 161 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 162 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 163 */       float min2 = Math.min(d1, d2) - capsule.radius;
/* 164 */       float max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 166 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 167 */         return 1.0F;
/*     */       }
/* 169 */       vec.sub((Tuple3f)this.point2, (Tuple3f)op1);
/* 170 */       vec2.sub((Tuple3f)op2, (Tuple3f)op1);
/* 171 */       t = vec.dot(vec2) / vec2.dot(vec2);
/* 172 */       vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)op1);
/* 173 */       vec2.sub((Tuple3f)this.point2, (Tuple3f)vec);
/*     */       
/* 175 */       sepEdge.set((Tuple3f)vec2);
/* 176 */       sepEdge.normalize();
/*     */       
/* 178 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 179 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 180 */       min1 = Math.min(d1, d2) - this.radius;
/* 181 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 183 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 184 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 185 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 186 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 188 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 189 */         return 1.0F;
/*     */       }
/* 191 */       vec.sub((Tuple3f)op1, (Tuple3f)this.point1);
/* 192 */       vec2.sub((Tuple3f)this.point2, (Tuple3f)this.point1);
/* 193 */       t = vec.dot(vec2) / vec2.dot(vec2);
/* 194 */       vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)this.point1);
/* 195 */       vec2.sub((Tuple3f)op1, (Tuple3f)vec);
/*     */       
/* 197 */       sepEdge.set((Tuple3f)vec2);
/* 198 */       sepEdge.normalize();
/*     */       
/* 200 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 201 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 202 */       min1 = Math.min(d1, d2) - this.radius;
/* 203 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 205 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 206 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 207 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 208 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 210 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 211 */         return 1.0F;
/*     */       }
/* 213 */       vec.sub((Tuple3f)op2, (Tuple3f)this.point1);
/* 214 */       vec2.sub((Tuple3f)this.point2, (Tuple3f)this.point1);
/* 215 */       t = vec.dot(vec2) / vec2.dot(vec2);
/* 216 */       vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)this.point1);
/* 217 */       vec2.sub((Tuple3f)op2, (Tuple3f)vec);
/*     */       
/* 219 */       sepEdge.set((Tuple3f)vec2);
/* 220 */       sepEdge.normalize();
/*     */       
/* 222 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 223 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 224 */       min1 = Math.min(d1, d2) - this.radius;
/* 225 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 227 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 228 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 229 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 230 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 232 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 233 */         return 1.0F;
/*     */       }
/* 235 */       vec.sub((Tuple3f)op1, (Tuple3f)this.point1);
/* 236 */       d1 = vec.lengthSquared();
/* 237 */       vec.sub((Tuple3f)op2, (Tuple3f)this.point1);
/* 238 */       d2 = vec.lengthSquared();
/* 239 */       if (d1 < d2) {
/* 240 */         sepEdge.sub((Tuple3f)op1, (Tuple3f)this.point1);
/*     */       } else {
/* 242 */         sepEdge.sub((Tuple3f)op2, (Tuple3f)this.point1);
/* 243 */       }  sepEdge.normalize();
/*     */       
/* 245 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 246 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 247 */       min1 = Math.min(d1, d2) - this.radius;
/* 248 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 250 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 251 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 252 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 253 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 255 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 256 */         return 1.0F;
/*     */       }
/* 258 */       vec.sub((Tuple3f)op1, (Tuple3f)this.point2);
/* 259 */       d1 = vec.lengthSquared();
/* 260 */       vec.sub((Tuple3f)op2, (Tuple3f)this.point2);
/* 261 */       d2 = vec.lengthSquared();
/* 262 */       if (d1 < d2) {
/* 263 */         sepEdge.sub((Tuple3f)op1, (Tuple3f)this.point2);
/*     */       } else {
/* 265 */         sepEdge.sub((Tuple3f)op2, (Tuple3f)this.point2);
/* 266 */       }  sepEdge.normalize();
/*     */       
/* 268 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 269 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 270 */       min1 = Math.min(d1, d2) - this.radius;
/* 271 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 273 */       d1 = ConvexHull.dot(sepEdge, otherPoint1);
/* 274 */       d2 = ConvexHull.dot(sepEdge, otherPoint2);
/* 275 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 276 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 278 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 279 */         return 1.0F;
/*     */       }
/* 281 */       float dist = sat.getCurrentDist();
/* 282 */       if (dist > 1.0F)
/*     */         break; 
/* 284 */       if (Math.abs(dist - lastDist) < 1.0E-5F)
/*     */         break; 
/* 286 */       op1.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint1);
/* 287 */       op2.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint2);
/* 288 */       lastDist = dist;
/*     */     } 
/*     */     
/* 291 */     return sat.finish(this, capsule, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float calcImpact(Sphere sphere, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 297 */     float epsilon = 1.0E-4F;
/*     */     
/* 299 */     Transform tr = new Transform();
/* 300 */     Transform invTr = new Transform();
/*     */     
/* 302 */     tr.invert(tr1);
/* 303 */     tr.mul(tr2);
/*     */     
/* 305 */     Point3f otherPoint = new Point3f(tr.origin);
/*     */     
/* 307 */     Vector3f transVelocity = new Vector3f();
/* 308 */     invTr.invert(tr1);
/* 309 */     invTr.transform(velocity, transVelocity);
/*     */     
/* 311 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/* 313 */     Vector3f sepEdge = new Vector3f();
/*     */     
/* 315 */     Point3f op = new Point3f(otherPoint);
/* 316 */     float lastDist = 1.0F;
/*     */     
/* 318 */     Vector3f vec = new Vector3f();
/* 319 */     Vector3f vec2 = new Vector3f();
/*     */     
/* 321 */     for (int iter = 0; iter < 10; iter++) {
/*     */       
/* 323 */       vec.sub((Tuple3f)op, (Tuple3f)this.point1);
/* 324 */       vec2.sub((Tuple3f)this.point2, (Tuple3f)this.point1);
/* 325 */       float t = vec.dot(vec2) / vec2.dot(vec2);
/* 326 */       vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)this.point1);
/* 327 */       vec2.sub((Tuple3f)op, (Tuple3f)vec);
/*     */       
/* 329 */       sepEdge.set((Tuple3f)vec2);
/* 330 */       sepEdge.normalize();
/*     */       
/* 332 */       float d1 = ConvexHull.dot(sepEdge, this.point1);
/* 333 */       float d2 = ConvexHull.dot(sepEdge, this.point2);
/* 334 */       float min1 = Math.min(d1, d2) - this.radius;
/* 335 */       float max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 337 */       float d = ConvexHull.dot(sepEdge, otherPoint);
/* 338 */       float min2 = d - sphere.radius;
/* 339 */       float max2 = d + sphere.radius;
/*     */       
/* 341 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 342 */         return 1.0F;
/*     */       }
/* 344 */       sepEdge.sub((Tuple3f)op, (Tuple3f)this.point1);
/* 345 */       sepEdge.normalize();
/*     */       
/* 347 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 348 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 349 */       min1 = Math.min(d1, d2) - this.radius;
/* 350 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 352 */       d = ConvexHull.dot(sepEdge, otherPoint);
/* 353 */       min2 = d - sphere.radius;
/* 354 */       max2 = d + sphere.radius;
/*     */       
/* 356 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 357 */         return 1.0F;
/*     */       }
/* 359 */       sepEdge.sub((Tuple3f)op, (Tuple3f)this.point2);
/* 360 */       sepEdge.normalize();
/*     */       
/* 362 */       d1 = ConvexHull.dot(sepEdge, this.point1);
/* 363 */       d2 = ConvexHull.dot(sepEdge, this.point2);
/* 364 */       min1 = Math.min(d1, d2) - this.radius;
/* 365 */       max1 = Math.max(d1, d2) + this.radius;
/*     */       
/* 367 */       d = ConvexHull.dot(sepEdge, otherPoint);
/* 368 */       min2 = d - sphere.radius;
/* 369 */       max2 = d + sphere.radius;
/*     */       
/* 371 */       if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 372 */         return 1.0F;
/*     */       }
/* 374 */       float dist = sat.getCurrentDist();
/* 375 */       if (dist > 1.0F)
/*     */         break; 
/* 377 */       if (Math.abs(dist - lastDist) < 1.0E-5F)
/*     */         break; 
/* 379 */       op.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint);
/* 380 */       lastDist = dist;
/*     */     } 
/*     */     
/* 383 */     return sat.finish(this, sphere, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */   
/*     */   public float calcImpact(Shape shape, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/*     */     Vector3f vec;
/*     */     float dist;
/* 389 */     switch (shape.type) {
/*     */ 
/*     */       
/*     */       case 0:
/* 393 */         vec = new Vector3f();
/* 394 */         vec.negate((Tuple3f)velocity);
/* 395 */         dist = ((ConvexHull)shape).calcImpact(this, tr2, tr1, vec, normalOut, info);
/* 396 */         if (dist < 1.0F) {
/*     */           
/* 398 */           if (normalOut != null)
/* 399 */             normalOut.negate(); 
/* 400 */           if (info != null)
/* 401 */             info.reverse(); 
/*     */         } 
/* 403 */         return dist;
/*     */ 
/*     */       
/*     */       case 1:
/* 407 */         return calcImpact((Sphere)shape, tr1, tr2, velocity, normalOut, info);
/*     */       
/*     */       case 2:
/* 410 */         return calcImpact((Capsule)shape, tr1, tr2, velocity, normalOut, info);
/*     */     } 
/*     */     
/* 413 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\Capsule.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */