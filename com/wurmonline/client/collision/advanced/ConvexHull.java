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
/*     */ public final class ConvexHull
/*     */   extends Shape
/*     */ {
/*     */   private Point3f[] points;
/*     */   private Plane[] planes;
/*     */   private Plane[] testPlanes;
/*     */   private Vector3f[] testEdges;
/*     */   private int[] pointEdgesIndicies;
/*     */   Point3f[] pointEdges;
/*  22 */   private final BoundingBox bbox = new BoundingBox();
/*     */ 
/*     */   
/*     */   private ConvexHull(int layer) {
/*  26 */     super(0, layer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ConvexHull createBox(Point3f min, Point3f max, int layer) {
/*  34 */     ConvexHull ch = new ConvexHull(layer);
/*     */     
/*  36 */     ch.bbox.set(min, max);
/*     */     
/*  38 */     ch.points = new Point3f[] { new Point3f(min.x, min.y, min.z), new Point3f(min.x, min.y, max.z), new Point3f(min.x, max.y, min.z), new Point3f(min.x, max.y, max.z), new Point3f(max.x, min.y, min.z), new Point3f(max.x, min.y, max.z), new Point3f(max.x, max.y, min.z), new Point3f(max.x, max.y, max.z) };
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
/*  49 */     ch.planes = new Plane[] { new Plane(-1.0F, 0.0F, 0.0F, min.x), new Plane(0.0F, -1.0F, 0.0F, min.y), new Plane(0.0F, 0.0F, -1.0F, min.z), new Plane(1.0F, 0.0F, 0.0F, -max.x), new Plane(0.0F, 1.0F, 0.0F, -max.y), new Plane(0.0F, 0.0F, 1.0F, -max.z) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     ch.testPlanes = new Plane[] { ch.planes[0], ch.planes[1], ch.planes[2] };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     ch.testEdges = new Vector3f[] { new Vector3f(0.0F, 0.0F, 1.0F), new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f(1.0F, 0.0F, 0.0F) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     ch.pointEdgesIndicies = new int[8];
/*  71 */     for (int i = 0; i < 8; i++)
/*     */     {
/*  73 */       ch.pointEdgesIndicies[i] = i * 3 << 16 | 0x3;
/*     */     }
/*     */     
/*  76 */     ch.pointEdges = new Point3f[] { ch.points[1], ch.points[0], ch.points[0], ch.points[2], ch.points[4], ch.points[0], ch.points[3], ch.points[1], ch.points[1], ch.points[0], ch.points[1], ch.points[5], ch.points[6], ch.points[2], ch.points[2], ch.points[3], ch.points[0], ch.points[2], ch.points[3], ch.points[1], ch.points[2], ch.points[3], ch.points[7], ch.points[3], ch.points[4], ch.points[6], ch.points[5], ch.points[4], ch.points[4], ch.points[0], ch.points[5], ch.points[7], ch.points[5], ch.points[4], ch.points[1], ch.points[5], ch.points[4], ch.points[6], ch.points[6], ch.points[2], ch.points[7], ch.points[6], ch.points[5], ch.points[7], ch.points[7], ch.points[3], ch.points[7], ch.points[6] };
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
/*  87 */     return ch;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox getBoundingBox(BoundingBox out) {
/*  93 */     out.set(this.bbox);
/*  94 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float calcImpact(Sphere sphere, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 100 */     float epsilon = 1.0E-4F;
/*     */     
/* 102 */     Transform tr = new Transform();
/* 103 */     Transform invTr = new Transform();
/*     */     
/* 105 */     tr.invert(tr1);
/* 106 */     tr.mul(tr2);
/*     */     
/* 108 */     Point3f otherPoint = new Point3f(tr.origin);
/*     */     
/* 110 */     Vector3f transVelocity = new Vector3f();
/* 111 */     invTr.invert(tr1);
/* 112 */     invTr.transform(velocity, transVelocity);
/*     */     
/* 114 */     Vector3f vec = new Vector3f();
/* 115 */     Vector3f vec2 = new Vector3f();
/*     */     
/* 117 */     Plane tmpPlane = new Plane();
/*     */     
/* 119 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/* 121 */     Plane[] lPlanes = this.testPlanes;
/*     */     
/* 123 */     for (int i = 0; i < lPlanes.length; i++) {
/*     */       
/* 125 */       Plane plane = lPlanes[i];
/*     */       
/* 127 */       float min1 = Float.MAX_VALUE;
/* 128 */       float min2 = Float.MAX_VALUE;
/* 129 */       float max1 = -3.4028235E38F;
/* 130 */       float max2 = -3.4028235E38F;
/*     */       
/* 132 */       for (int j = 0; j < this.points.length; j++) {
/*     */         
/* 134 */         Point3f point3f = this.points[j];
/* 135 */         float f = plane.dot(point3f.x, point3f.y, point3f.z);
/* 136 */         if (f < min1)
/* 137 */           min1 = f; 
/* 138 */         if (f > max1) {
/* 139 */           max1 = f;
/*     */         }
/*     */       } 
/* 142 */       Point3f p = otherPoint;
/* 143 */       float d = plane.dot(p.x, p.y, p.z);
/* 144 */       min2 = d - sphere.radius;
/* 145 */       max2 = d + sphere.radius;
/*     */       
/* 147 */       if (!sat.update(plane.getNormal(new Vector3f()), min1, max1, min2, max2)) {
/* 148 */         return 1.0F;
/*     */       }
/*     */     } 
/* 151 */     Point3f op = new Point3f(otherPoint);
/* 152 */     float lastDist = 1.0F;
/*     */     
/* 154 */     for (int iter = 0; iter < 10; iter++) {
/*     */       
/* 156 */       float minDist = Float.MAX_VALUE;
/* 157 */       int minIdx = -1;
/*     */       
/* 159 */       for (int j = 0; j < this.points.length; j++) {
/*     */         
/* 161 */         Point3f p = this.points[j];
/* 162 */         vec.sub((Tuple3f)op, (Tuple3f)p);
/* 163 */         float d = vec.lengthSquared();
/* 164 */         if (d < minDist) {
/*     */           
/* 166 */           minDist = d;
/* 167 */           minIdx = j;
/*     */         } 
/*     */       } 
/*     */       
/* 171 */       int indicies = this.pointEdgesIndicies[minIdx];
/* 172 */       int start = indicies >>> 16;
/* 173 */       int count = indicies & 0xFFFF;
/*     */       
/* 175 */       Vector3f[] sepEdges = new Vector3f[count + 1];
/*     */       
/* 177 */       for (int k = 0; k < count; k++) {
/*     */         
/* 179 */         Point3f p1 = this.pointEdges[(start + k) * 2 + 0];
/* 180 */         Point3f p2 = this.pointEdges[(start + k) * 2 + 1];
/*     */         
/* 182 */         vec.sub((Tuple3f)p2, (Tuple3f)p1);
/* 183 */         vec2.sub((Tuple3f)op, (Tuple3f)p1);
/* 184 */         vec2.cross(vec, vec2);
/* 185 */         vec2.cross(vec2, vec);
/* 186 */         vec2.normalize();
/* 187 */         sepEdges[k] = new Vector3f(vec2);
/*     */       } 
/*     */       
/* 190 */       Vector3f pvec = new Vector3f();
/* 191 */       pvec.sub((Tuple3f)op, (Tuple3f)this.points[minIdx]);
/* 192 */       pvec.normalize();
/* 193 */       sepEdges[count] = pvec;
/*     */       
/* 195 */       for (int m = 0; m < sepEdges.length; m++) {
/*     */         
/* 197 */         Vector3f sepEdge = sepEdges[m];
/*     */         
/* 199 */         float min1 = Float.MAX_VALUE;
/* 200 */         float min2 = Float.MAX_VALUE;
/* 201 */         float max1 = -3.4028235E38F;
/* 202 */         float max2 = -3.4028235E38F;
/*     */         
/* 204 */         for (int n = 0; n < this.points.length; n++) {
/*     */           
/* 206 */           Point3f point3f = this.points[n];
/* 207 */           float f = dot(sepEdge, point3f);
/* 208 */           if (f < min1)
/* 209 */             min1 = f; 
/* 210 */           if (f > max1) {
/* 211 */             max1 = f;
/*     */           }
/*     */         } 
/* 214 */         Point3f p = otherPoint;
/* 215 */         float d = dot(sepEdge, p);
/* 216 */         min2 = d - sphere.radius;
/* 217 */         max2 = d + sphere.radius;
/*     */         
/* 219 */         if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 220 */           return 1.0F;
/*     */         }
/*     */       } 
/* 223 */       float dist = sat.getCurrentDist();
/* 224 */       if (dist > 1.0F || Math.abs(dist - lastDist) < 1.0E-5F)
/*     */         break; 
/* 226 */       op.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint);
/* 227 */       lastDist = dist;
/*     */     } 
/*     */     
/* 230 */     return sat.finish(this, sphere, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float calcImpact(Capsule capsule, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 236 */     float epsilon = 1.0E-4F;
/*     */     
/* 238 */     Transform tr = new Transform();
/* 239 */     Transform invTr = new Transform();
/*     */     
/* 241 */     tr.invert(tr1);
/* 242 */     tr.mul(tr2);
/*     */     
/* 244 */     Point3f otherPoint1 = new Point3f(capsule.point1);
/* 245 */     Point3f otherPoint2 = new Point3f(capsule.point2);
/* 246 */     tr.transform(otherPoint1);
/* 247 */     tr.transform(otherPoint2);
/*     */     
/* 249 */     Vector3f transVelocity = new Vector3f();
/* 250 */     invTr.invert(tr1);
/* 251 */     invTr.transform(velocity, transVelocity);
/*     */     
/* 253 */     Vector3f vec = new Vector3f();
/* 254 */     Vector3f vec2 = new Vector3f();
/*     */     
/* 256 */     Plane tmpPlane = new Plane();
/*     */     
/* 258 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/* 260 */     Plane[] lPlanes = this.testPlanes;
/*     */     
/* 262 */     for (int i = 0; i < lPlanes.length; i++) {
/*     */       
/* 264 */       Plane plane = lPlanes[i];
/*     */       
/* 266 */       float min1 = Float.MAX_VALUE;
/* 267 */       float min2 = Float.MAX_VALUE;
/* 268 */       float max1 = -3.4028235E38F;
/* 269 */       float max2 = -3.4028235E38F;
/*     */       
/* 271 */       for (int k = 0; k < this.points.length; k++) {
/*     */         
/* 273 */         Point3f p = this.points[k];
/* 274 */         float d = plane.dot(p.x, p.y, p.z);
/* 275 */         if (d < min1)
/* 276 */           min1 = d; 
/* 277 */         if (d > max1) {
/* 278 */           max1 = d;
/*     */         }
/*     */       } 
/* 281 */       Point3f p1 = otherPoint1;
/* 282 */       Point3f p2 = otherPoint2;
/* 283 */       float d1 = plane.dot(p1.x, p1.y, p1.z);
/* 284 */       float d2 = plane.dot(p2.x, p2.y, p2.z);
/* 285 */       min2 = Math.min(d1, d2) - capsule.radius;
/* 286 */       max2 = Math.max(d1, d2) + capsule.radius;
/*     */       
/* 288 */       if (!sat.update(plane.getNormal(new Vector3f()), min1, max1, min2, max2)) {
/* 289 */         return 1.0F;
/*     */       }
/*     */     } 
/* 292 */     Vector3f edge = new Vector3f();
/* 293 */     Vector3f edge2 = new Vector3f();
/* 294 */     edge2.sub((Tuple3f)otherPoint2, (Tuple3f)otherPoint1);
/*     */     
/* 296 */     for (int j = 0; j < this.testEdges.length; j++) {
/*     */       
/* 298 */       Vector3f edge1 = this.testEdges[j];
/* 299 */       edge.cross(edge1, edge2);
/* 300 */       if (!isEmptyVector(edge)) {
/*     */         
/* 302 */         edge.normalize();
/*     */         
/* 304 */         float min1 = Float.MAX_VALUE;
/* 305 */         float min2 = Float.MAX_VALUE;
/* 306 */         float max1 = -3.4028235E38F;
/* 307 */         float max2 = -3.4028235E38F;
/*     */         
/* 309 */         for (int k = 0; k < this.points.length; k++) {
/*     */           
/* 311 */           Point3f p = this.points[k];
/* 312 */           float d = dot(edge, p);
/* 313 */           if (d < min1)
/* 314 */             min1 = d; 
/* 315 */           if (d > max1) {
/* 316 */             max1 = d;
/*     */           }
/*     */         } 
/* 319 */         Point3f p1 = otherPoint1;
/* 320 */         Point3f p2 = otherPoint2;
/* 321 */         float d1 = dot(edge, p1);
/* 322 */         float d2 = dot(edge, p2);
/* 323 */         min2 = Math.min(d1, d2) - capsule.radius;
/* 324 */         max2 = Math.max(d1, d2) + capsule.radius;
/*     */         
/* 326 */         if (!sat.update(edge, min1, max1, min2, max2))
/* 327 */           return 1.0F; 
/*     */       } 
/*     */     } 
/* 330 */     Point3f op1 = new Point3f(otherPoint1);
/* 331 */     Point3f op2 = new Point3f(otherPoint2);
/* 332 */     float lastDist = 1.0F;
/* 333 */     Vector3f minEdgeVec = new Vector3f();
/*     */     
/* 335 */     for (int iter = 0; iter < 10; iter++) {
/*     */       
/* 337 */       float minDist1 = Float.MAX_VALUE;
/* 338 */       float minDist2 = Float.MAX_VALUE;
/* 339 */       float minEdgeDist = Float.MAX_VALUE;
/* 340 */       int minIdx1 = -1;
/* 341 */       int minIdx2 = -1;
/*     */       
/* 343 */       for (int k = 0; k < this.points.length; k++) {
/*     */         
/* 345 */         Point3f p = this.points[k];
/*     */         
/* 347 */         vec.sub((Tuple3f)op1, (Tuple3f)p);
/* 348 */         float d1 = vec.lengthSquared();
/*     */         
/* 350 */         vec.sub((Tuple3f)op2, (Tuple3f)p);
/* 351 */         float d2 = vec.lengthSquared();
/*     */         
/* 353 */         if (d1 < minDist1) {
/*     */           
/* 355 */           minDist1 = d1;
/* 356 */           minIdx1 = k;
/*     */         } 
/* 358 */         if (d2 < minDist2) {
/*     */           
/* 360 */           minDist2 = d2;
/* 361 */           minIdx2 = k;
/*     */         } 
/*     */         
/* 364 */         vec.sub((Tuple3f)p, (Tuple3f)op1);
/* 365 */         vec2.sub((Tuple3f)op2, (Tuple3f)op1);
/* 366 */         float t = vec.dot(vec2) / vec2.dot(vec2);
/* 367 */         vec.scaleAdd(t, (Tuple3f)vec2, (Tuple3f)op1);
/* 368 */         vec2.sub((Tuple3f)p, (Tuple3f)vec);
/* 369 */         float d = vec2.lengthSquared();
/* 370 */         if (d < minEdgeDist) {
/*     */           
/* 372 */           minEdgeDist = d;
/* 373 */           minEdgeVec.set((Tuple3f)vec2);
/*     */         } 
/*     */       } 
/*     */       
/* 377 */       int indicies1 = this.pointEdgesIndicies[minIdx1];
/* 378 */       int start1 = indicies1 >>> 16;
/* 379 */       int count1 = indicies1 & 0xFFFF;
/*     */       
/* 381 */       int indicies2 = this.pointEdgesIndicies[minIdx2];
/* 382 */       int start2 = indicies2 >>> 16;
/* 383 */       int count2 = indicies2 & 0xFFFF;
/*     */       
/* 385 */       Vector3f[] sepEdges = new Vector3f[count1 + count2 + 3];
/*     */       int m;
/* 387 */       for (m = 0; m < count1; m++) {
/*     */         
/* 389 */         Point3f p1 = this.pointEdges[(start1 + m) * 2 + 0];
/* 390 */         Point3f p2 = this.pointEdges[(start1 + m) * 2 + 1];
/*     */         
/* 392 */         vec.sub((Tuple3f)p2, (Tuple3f)p1);
/* 393 */         vec2.sub((Tuple3f)op1, (Tuple3f)p1);
/* 394 */         vec2.cross(vec, vec2);
/* 395 */         vec2.cross(vec2, vec);
/* 396 */         vec2.normalize();
/* 397 */         sepEdges[m] = new Vector3f(vec2);
/*     */       } 
/*     */       
/* 400 */       for (m = 0; m < count2; m++) {
/*     */         
/* 402 */         Point3f p1 = this.pointEdges[(start2 + m) * 2 + 0];
/* 403 */         Point3f p2 = this.pointEdges[(start2 + m) * 2 + 1];
/*     */         
/* 405 */         vec.sub((Tuple3f)p2, (Tuple3f)p1);
/* 406 */         vec2.sub((Tuple3f)op2, (Tuple3f)p1);
/* 407 */         vec2.cross(vec, vec2);
/* 408 */         vec2.cross(vec2, vec);
/* 409 */         vec2.normalize();
/* 410 */         sepEdges[count1 + m] = new Vector3f(vec2);
/*     */       } 
/*     */       
/* 413 */       Vector3f pvec = new Vector3f();
/* 414 */       pvec.sub((Tuple3f)op1, (Tuple3f)this.points[minIdx1]);
/* 415 */       pvec.normalize();
/* 416 */       sepEdges[count1 + count2 + 0] = pvec;
/*     */       
/* 418 */       pvec = new Vector3f();
/* 419 */       pvec.sub((Tuple3f)op2, (Tuple3f)this.points[minIdx2]);
/* 420 */       pvec.normalize();
/* 421 */       sepEdges[count1 + count2 + 1] = pvec;
/*     */       
/* 423 */       pvec = new Vector3f();
/* 424 */       pvec.normalize(minEdgeVec);
/* 425 */       sepEdges[count1 + count2 + 2] = pvec;
/*     */       
/* 427 */       for (int n = 0; n < sepEdges.length; n++) {
/*     */         
/* 429 */         Vector3f sepEdge = sepEdges[n];
/*     */         
/* 431 */         float min1 = Float.MAX_VALUE;
/* 432 */         float min2 = Float.MAX_VALUE;
/* 433 */         float max1 = -3.4028235E38F;
/* 434 */         float max2 = -3.4028235E38F;
/*     */         
/* 436 */         for (int i1 = 0; i1 < this.points.length; i1++) {
/*     */           
/* 438 */           Point3f p = this.points[i1];
/* 439 */           float d = dot(sepEdge, p);
/* 440 */           if (d < min1)
/* 441 */             min1 = d; 
/* 442 */           if (d > max1) {
/* 443 */             max1 = d;
/*     */           }
/*     */         } 
/* 446 */         Point3f p1 = otherPoint1;
/* 447 */         Point3f p2 = otherPoint2;
/* 448 */         float d1 = dot(sepEdge, p1);
/* 449 */         float d2 = dot(sepEdge, p2);
/* 450 */         min2 = Math.min(d1, d2) - capsule.radius;
/* 451 */         max2 = Math.max(d1, d2) + capsule.radius;
/*     */         
/* 453 */         if (!sat.update(sepEdge, min1, max1, min2, max2)) {
/* 454 */           return 1.0F;
/*     */         }
/*     */       } 
/* 457 */       float dist = sat.getCurrentDist();
/* 458 */       if (dist > 1.0F || Math.abs(dist - lastDist) < 1.0E-5F)
/*     */         break; 
/* 460 */       op1.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint1);
/* 461 */       op2.scaleAdd(dist, (Tuple3f)transVelocity, (Tuple3f)otherPoint2);
/* 462 */       lastDist = dist;
/*     */     } 
/*     */     
/* 465 */     return sat.finish(this, capsule, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */ 
/*     */   
/*     */   float calcImpact(ConvexHull ch, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 470 */     Transform tr = new Transform();
/* 471 */     Transform invTr = new Transform();
/*     */     
/* 473 */     tr.invert(tr1);
/* 474 */     tr.mul(tr2);
/*     */     
/* 476 */     Point3f[] otherPoints = new Point3f[ch.points.length];
/* 477 */     for (int i = 0; i < otherPoints.length; i++) {
/*     */       
/* 479 */       Point3f p = new Point3f(ch.points[i]);
/* 480 */       tr.transform(p);
/* 481 */       otherPoints[i] = p;
/*     */     } 
/*     */     
/* 484 */     Vector3f transVelocity = new Vector3f();
/* 485 */     invTr.invert(tr1);
/* 486 */     invTr.transform(velocity, transVelocity);
/*     */     
/* 488 */     Vector3f vec = new Vector3f();
/* 489 */     Plane tmpPlane = new Plane();
/*     */     
/* 491 */     SAT sat = new SAT(transVelocity, (info != null));
/*     */     
/* 493 */     Plane[] lPlanes = this.testPlanes;
/* 494 */     boolean transform = false;
/*     */     
/* 496 */     for (int testNum = 0; testNum < 2; testNum++) {
/*     */       
/* 498 */       for (int k = 0; k < lPlanes.length; k++) {
/*     */         
/* 500 */         Plane plane = lPlanes[k];
/*     */         
/* 502 */         if (transform) {
/*     */           
/* 504 */           plane.getNormal(vec);
/* 505 */           tr.transform(vec);
/* 506 */           tmpPlane.set(vec, 0.0F);
/* 507 */           plane = tmpPlane;
/*     */         } 
/*     */         
/* 510 */         float min1 = Float.MAX_VALUE;
/* 511 */         float min2 = Float.MAX_VALUE;
/* 512 */         float max1 = -3.4028235E38F;
/* 513 */         float max2 = -3.4028235E38F;
/*     */         int m;
/* 515 */         for (m = 0; m < this.points.length; m++) {
/*     */           
/* 517 */           Point3f p = this.points[m];
/* 518 */           float d = plane.dot(p.x, p.y, p.z);
/* 519 */           if (d < min1)
/* 520 */             min1 = d; 
/* 521 */           if (d > max1) {
/* 522 */             max1 = d;
/*     */           }
/*     */         } 
/* 525 */         for (m = 0; m < otherPoints.length; m++) {
/*     */           
/* 527 */           Point3f p = otherPoints[m];
/* 528 */           float d = plane.dot(p.x, p.y, p.z);
/* 529 */           if (d < min2)
/* 530 */             min2 = d; 
/* 531 */           if (d > max2) {
/* 532 */             max2 = d;
/*     */           }
/*     */         } 
/* 535 */         if (!sat.update(plane.getNormal(new Vector3f()), min1, max1, min2, max2)) {
/* 536 */           return 1.0F;
/*     */         }
/*     */       } 
/* 539 */       lPlanes = ch.testPlanes;
/* 540 */       transform = true;
/*     */     } 
/*     */     
/* 543 */     Vector3f edge2 = new Vector3f();
/* 544 */     Vector3f sepEdge = new Vector3f();
/*     */     
/* 546 */     Vector3f edgeNormal = new Vector3f();
/*     */     
/* 548 */     for (int j = 0; j < ch.testEdges.length; j++) {
/*     */       
/* 550 */       edge2.set((Tuple3f)ch.testEdges[j]);
/* 551 */       tr.transform(edge2);
/*     */       
/* 553 */       for (int k = 0; k < this.testEdges.length; k++) {
/*     */         
/* 555 */         Vector3f edge1 = this.testEdges[k];
/* 556 */         sepEdge.cross(edge1, edge2);
/* 557 */         if (!isEmptyVector(sepEdge)) {
/*     */           
/* 559 */           sepEdge.normalize();
/*     */           
/* 561 */           float min1 = Float.MAX_VALUE;
/* 562 */           float min2 = Float.MAX_VALUE;
/* 563 */           float max1 = -3.4028235E38F;
/* 564 */           float max2 = -3.4028235E38F;
/*     */           int m;
/* 566 */           for (m = 0; m < this.points.length; m++) {
/*     */             
/* 568 */             Point3f p = this.points[m];
/* 569 */             float d = dot(sepEdge, p);
/* 570 */             if (d < min1)
/* 571 */               min1 = d; 
/* 572 */             if (d > max1) {
/* 573 */               max1 = d;
/*     */             }
/*     */           } 
/* 576 */           for (m = 0; m < otherPoints.length; m++) {
/*     */             
/* 578 */             Point3f p = otherPoints[m];
/* 579 */             float d = dot(sepEdge, p);
/* 580 */             if (d < min2)
/* 581 */               min2 = d; 
/* 582 */             if (d > max2) {
/* 583 */               max2 = d;
/*     */             }
/*     */           } 
/* 586 */           if (!sat.update(sepEdge, min1, max1, min2, max2))
/* 587 */             return 1.0F; 
/*     */         } 
/*     */       } 
/*     */     } 
/* 591 */     return sat.finish(this, ch, tr1, tr2, tr, normalOut, info);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean isEmptyVector(Vector3f vec) {
/* 596 */     return (Math.abs(vec.x) < 1.0E-4F && Math.abs(vec.y) < 1.0E-4F && Math.abs(vec.z) < 1.0E-4F);
/*     */   }
/*     */ 
/*     */   
/*     */   static float dot(Vector3f v1, Point3f v2) {
/* 601 */     return v1.x * v2.x + v1.y * v2.y + v1.z * v2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float calcImpact(Shape shape, Transform tr1, Transform tr2, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 608 */     switch (shape.type) {
/*     */       
/*     */       case 0:
/* 611 */         return calcImpact((ConvexHull)shape, tr1, tr2, velocity, normalOut, info);
/*     */       case 1:
/* 613 */         return calcImpact((Sphere)shape, tr1, tr2, velocity, normalOut, info);
/*     */       case 2:
/* 615 */         return calcImpact((Capsule)shape, tr1, tr2, velocity, normalOut, info);
/*     */     } 
/* 617 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void transform(Matrix4f mat) {
/* 626 */     this.bbox.clear();
/* 627 */     for (Point3f p : this.points) {
/*     */       
/* 629 */       mat.transform(p);
/* 630 */       this.bbox.add((Tuple3f)p);
/*     */     } 
/*     */     
/* 633 */     for (Plane plane : this.planes)
/*     */     {
/* 635 */       plane.transform(mat);
/*     */     }
/*     */     
/* 638 */     for (Vector3f vec : this.testEdges) {
/*     */       
/* 640 */       mat.transform(vec);
/* 641 */       vec.normalize();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\ConvexHull.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */