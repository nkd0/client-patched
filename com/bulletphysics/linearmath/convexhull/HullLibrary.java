/*     */ package com.bulletphysics.linearmath.convexhull;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.MiscUtil;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.IntArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HullLibrary
/*     */ {
/*  46 */   public final IntArrayList vertexIndexMapping = new IntArrayList();
/*     */   
/*  48 */   private ObjectArrayList<Tri> tris = new ObjectArrayList();
/*     */ 
/*     */ 
/*     */   
/*     */   private static final float EPSILON = 1.0E-6F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean createConvexHull(HullDesc desc, HullResult result) {
/*  58 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); boolean ret = false;
/*     */       
/*  60 */       PHullResult hr = new PHullResult();
/*     */       
/*  62 */       int vcount = ((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).vcount;
/*  63 */       if (vcount < 8) vcount = 8;
/*     */       
/*  65 */       ObjectArrayList<Vector3f> vertexSource = new ObjectArrayList();
/*  66 */       MiscUtil.resize(vertexSource, vcount, Vector3f.class);
/*     */       
/*  68 */       Vector3f scale = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  70 */       int[] ovcount = new int[1];
/*     */       
/*  72 */       boolean ok = cleanupVertices(((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).vcount, ((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).vertices, ((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).vertexStride, ovcount, vertexSource, ((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).normalEpsilon, scale);
/*     */       
/*  74 */       if (ok) {
/*     */ 
/*     */         
/*  77 */         for (int i = 0; i < ovcount[0]; i++) {
/*  78 */           Vector3f v = (Vector3f)vertexSource.getQuick(i);
/*  79 */           VectorUtil.mul(v, v, scale);
/*     */         } 
/*     */ 
/*     */         
/*  83 */         ok = computeHull(ovcount[0], vertexSource, hr, ((HullDesc)SYNTHETIC_LOCAL_VARIABLE_1).maxVertices);
/*     */         
/*  85 */         if (ok) {
/*     */           
/*  87 */           ObjectArrayList<Vector3f> vertexScratch = new ObjectArrayList();
/*  88 */           MiscUtil.resize(vertexScratch, hr.vcount, Vector3f.class);
/*     */           
/*  90 */           bringOutYourDead(hr.vertices, hr.vcount, vertexScratch, ovcount, hr.indices, hr.indexCount);
/*     */           
/*  92 */           ret = true;
/*     */           
/*  94 */           if (SYNTHETIC_LOCAL_VARIABLE_1.hasHullFlag(HullFlags.TRIANGLES)) {
/*  95 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).polygons = false;
/*  96 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numOutputVertices = ovcount[0];
/*  97 */             MiscUtil.resize(((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).outputVertices, ovcount[0], Vector3f.class);
/*  98 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numFaces = hr.faceCount;
/*  99 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numIndices = hr.indexCount;
/*     */             
/* 101 */             MiscUtil.resize(((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).indices, hr.indexCount, 0);
/*     */             int j;
/* 103 */             for (j = 0; j < ovcount[0]; j++) {
/* 104 */               ((Vector3f)((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).outputVertices.getQuick(j)).set((Tuple3f)vertexScratch.getQuick(j));
/*     */             }
/*     */             
/* 107 */             if (SYNTHETIC_LOCAL_VARIABLE_1.hasHullFlag(HullFlags.REVERSE_ORDER)) {
/* 108 */               IntArrayList source_ptr = hr.indices;
/* 109 */               int source_idx = 0;
/*     */               
/* 111 */               IntArrayList dest_ptr = ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).indices;
/* 112 */               int dest_idx = 0;
/*     */               
/* 114 */               for (int k = 0; k < hr.faceCount; k++) {
/* 115 */                 dest_ptr.set(dest_idx + 0, source_ptr.get(source_idx + 2));
/* 116 */                 dest_ptr.set(dest_idx + 1, source_ptr.get(source_idx + 1));
/* 117 */                 dest_ptr.set(dest_idx + 2, source_ptr.get(source_idx + 0));
/* 118 */                 dest_idx += 3;
/* 119 */                 source_idx += 3;
/*     */               } 
/*     */             } else {
/*     */               
/* 123 */               for (j = 0; j < hr.indexCount; j++) {
/* 124 */                 ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).indices.set(j, hr.indices.get(j));
/*     */               }
/*     */             } 
/*     */           } else {
/*     */             
/* 129 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).polygons = true;
/* 130 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numOutputVertices = ovcount[0];
/* 131 */             MiscUtil.resize(((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).outputVertices, ovcount[0], Vector3f.class);
/* 132 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numFaces = hr.faceCount;
/* 133 */             ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numIndices = hr.indexCount + hr.faceCount;
/* 134 */             MiscUtil.resize(((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).indices, ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).numIndices, 0);
/* 135 */             for (int j = 0; j < ovcount[0]; j++) {
/* 136 */               ((Vector3f)((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).outputVertices.getQuick(j)).set((Tuple3f)vertexScratch.getQuick(j));
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 141 */             IntArrayList source_ptr = hr.indices;
/* 142 */             int source_idx = 0;
/*     */             
/* 144 */             IntArrayList dest_ptr = ((HullResult)SYNTHETIC_LOCAL_VARIABLE_2).indices;
/* 145 */             int dest_idx = 0;
/*     */             
/* 147 */             for (int k = 0; k < hr.faceCount; k++) {
/* 148 */               dest_ptr.set(dest_idx + 0, 3);
/* 149 */               if (SYNTHETIC_LOCAL_VARIABLE_1.hasHullFlag(HullFlags.REVERSE_ORDER)) {
/* 150 */                 dest_ptr.set(dest_idx + 1, source_ptr.get(source_idx + 2));
/* 151 */                 dest_ptr.set(dest_idx + 2, source_ptr.get(source_idx + 1));
/* 152 */                 dest_ptr.set(dest_idx + 3, source_ptr.get(source_idx + 0));
/*     */               } else {
/*     */                 
/* 155 */                 dest_ptr.set(dest_idx + 1, source_ptr.get(source_idx + 0));
/* 156 */                 dest_ptr.set(dest_idx + 2, source_ptr.get(source_idx + 1));
/* 157 */                 dest_ptr.set(dest_idx + 3, source_ptr.get(source_idx + 2));
/*     */               } 
/*     */               
/* 160 */               dest_idx += 4;
/* 161 */               source_idx += 3;
/*     */             } 
/*     */           } 
/*     */           
/* 165 */           releaseHull(hr);
/*     */         } 
/*     */       } 
/*     */       
/* 169 */       return ret; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean releaseResult(HullResult result) {
/* 176 */     if (result.outputVertices.size() != 0) {
/* 177 */       result.numOutputVertices = 0;
/* 178 */       result.outputVertices.clear();
/*     */     } 
/* 180 */     if (result.indices.size() != 0) {
/* 181 */       result.numIndices = 0;
/* 182 */       result.indices.clear();
/*     */     } 
/* 184 */     return true;
/*     */   }
/*     */   
/*     */   private boolean computeHull(int vcount, ObjectArrayList<Vector3f> vertices, PHullResult result, int vlimit) {
/* 188 */     int[] tris_count = new int[1];
/* 189 */     int ret = calchull(vertices, vcount, result.indices, tris_count, vlimit);
/* 190 */     if (ret == 0) return false; 
/* 191 */     result.indexCount = tris_count[0] * 3;
/* 192 */     result.faceCount = tris_count[0];
/* 193 */     result.vertices = vertices;
/* 194 */     result.vcount = vcount;
/* 195 */     return true;
/*     */   }
/*     */   
/*     */   private Tri allocateTriangle(int a, int b, int c) {
/* 199 */     Tri tr = new Tri(a, b, c);
/* 200 */     tr.id = this.tris.size();
/* 201 */     this.tris.add(tr);
/*     */     
/* 203 */     return tr;
/*     */   }
/*     */   
/*     */   private void deAllocateTriangle(Tri tri) {
/* 207 */     assert this.tris.getQuick(tri.id) == tri;
/* 208 */     this.tris.setQuick(tri.id, null);
/*     */   }
/*     */   
/*     */   private void b2bfix(Tri s, Tri t) {
/* 212 */     for (int i = 0; i < 3; i++) {
/* 213 */       int i1 = (i + 1) % 3;
/* 214 */       int i2 = (i + 2) % 3;
/* 215 */       int a = s.getCoord(i1);
/* 216 */       int b = s.getCoord(i2);
/* 217 */       assert ((Tri)this.tris.getQuick(s.neib(a, b).get())).neib(b, a).get() == s.id;
/* 218 */       assert ((Tri)this.tris.getQuick(t.neib(a, b).get())).neib(b, a).get() == t.id;
/* 219 */       ((Tri)this.tris.getQuick(s.neib(a, b).get())).neib(b, a).set(t.neib(b, a).get());
/* 220 */       ((Tri)this.tris.getQuick(t.neib(b, a).get())).neib(a, b).set(s.neib(a, b).get());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void removeb2b(Tri s, Tri t) {
/* 225 */     b2bfix(s, t);
/* 226 */     deAllocateTriangle(s);
/*     */     
/* 228 */     deAllocateTriangle(t);
/*     */   }
/*     */   
/*     */   private void checkit(Tri t) {
/* 232 */     assert this.tris.getQuick(t.id) == t;
/* 233 */     for (int i = 0; i < 3; i++) {
/* 234 */       int i1 = (i + 1) % 3;
/* 235 */       int i2 = (i + 2) % 3;
/* 236 */       int a = t.getCoord(i1);
/* 237 */       int b = t.getCoord(i2);
/*     */       
/* 239 */       assert a != b;
/* 240 */       assert ((Tri)this.tris.getQuick(t.n.getCoord(i))).neib(b, a).get() == t.id;
/*     */     } 
/*     */   }
/*     */   
/*     */   private Tri extrudable(float epsilon) {
/* 245 */     Tri t = null;
/* 246 */     for (int i = 0; i < this.tris.size(); i++) {
/* 247 */       if (t == null || (this.tris.getQuick(i) != null && t.rise < ((Tri)this.tris.getQuick(i)).rise)) {
/* 248 */         t = (Tri)this.tris.getQuick(i);
/*     */       }
/*     */     } 
/* 251 */     return (t.rise > epsilon) ? t : null;
/*     */   }
/*     */   
/*     */   private int calchull(ObjectArrayList<Vector3f> verts, int verts_count, IntArrayList tris_out, int[] tris_count, int vlimit) {
/* 255 */     int rc = calchullgen(verts, verts_count, vlimit);
/* 256 */     if (rc == 0) return 0;
/*     */     
/* 258 */     IntArrayList ts = new IntArrayList();
/*     */     int i;
/* 260 */     for (i = 0; i < this.tris.size(); i++) {
/* 261 */       if (this.tris.getQuick(i) != null) {
/* 262 */         for (int j = 0; j < 3; j++) {
/* 263 */           ts.add(((Tri)this.tris.getQuick(i)).getCoord(j));
/*     */         }
/* 265 */         deAllocateTriangle((Tri)this.tris.getQuick(i));
/*     */       } 
/*     */     } 
/* 268 */     tris_count[0] = ts.size() / 3;
/* 269 */     MiscUtil.resize(tris_out, ts.size(), 0);
/*     */     
/* 271 */     for (i = 0; i < ts.size(); i++) {
/* 272 */       tris_out.set(i, ts.get(i));
/*     */     }
/* 274 */     MiscUtil.resize(this.tris, 0, Tri.class);
/*     */     
/* 276 */     return 1;
/*     */   }
/*     */   
/*     */   private int calchullgen(ObjectArrayList<Vector3f> verts, int verts_count, int vlimit) {
/* 280 */     .Stack stack = .Stack.get(); try { int vlimit; stack.push$javax$vecmath$Vector3f(); if (SYNTHETIC_LOCAL_VARIABLE_2 < 4) return 0;
/*     */       
/* 282 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 283 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 284 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 286 */       if (SYNTHETIC_LOCAL_VARIABLE_3 == null) {
/* 287 */         vlimit = 1000000000;
/*     */       }
/*     */       
/* 290 */       Vector3f bmin = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(0));
/* 291 */       Vector3f bmax = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(0));
/* 292 */       IntArrayList isextreme = new IntArrayList();
/*     */       
/* 294 */       IntArrayList allow = new IntArrayList();
/*     */ 
/*     */       
/* 297 */       for (int j = 0; j < SYNTHETIC_LOCAL_VARIABLE_2; j++) {
/* 298 */         allow.add(1);
/* 299 */         isextreme.add(0);
/* 300 */         VectorUtil.setMin(bmin, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(j));
/* 301 */         VectorUtil.setMax(bmax, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(j));
/*     */       } 
/* 303 */       tmp.sub((Tuple3f)bmax, (Tuple3f)bmin);
/* 304 */       float epsilon = tmp.length() * 0.001F;
/* 305 */       assert epsilon != 0.0F;
/*     */       
/* 307 */       Int4 p = findSimplex((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, allow, new Int4());
/* 308 */       if (p.x == -1) {
/* 309 */         return 0;
/*     */       }
/*     */ 
/*     */       
/* 313 */       Vector3f center = stack.get$javax$vecmath$Vector3f();
/* 314 */       VectorUtil.add(center, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p.getCoord(0)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p.getCoord(1)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p.getCoord(2)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p.getCoord(3)));
/* 315 */       center.scale(0.25F);
/*     */       
/* 317 */       Tri t0 = allocateTriangle(p.getCoord(2), p.getCoord(3), p.getCoord(1));
/* 318 */       t0.n.set(2, 3, 1);
/* 319 */       Tri t1 = allocateTriangle(p.getCoord(3), p.getCoord(2), p.getCoord(0));
/* 320 */       t1.n.set(3, 2, 0);
/* 321 */       Tri t2 = allocateTriangle(p.getCoord(0), p.getCoord(1), p.getCoord(3));
/* 322 */       t2.n.set(0, 1, 3);
/* 323 */       Tri t3 = allocateTriangle(p.getCoord(1), p.getCoord(0), p.getCoord(2));
/* 324 */       t3.n.set(1, 0, 2);
/* 325 */       isextreme.set(p.getCoord(0), 1);
/* 326 */       isextreme.set(p.getCoord(1), 1);
/* 327 */       isextreme.set(p.getCoord(2), 1);
/* 328 */       isextreme.set(p.getCoord(3), 1);
/* 329 */       checkit(t0);
/* 330 */       checkit(t1);
/* 331 */       checkit(t2);
/* 332 */       checkit(t3);
/*     */       
/* 334 */       Vector3f n = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 336 */       for (int i = 0; i < this.tris.size(); i++) {
/* 337 */         Tri t = (Tri)this.tris.getQuick(i);
/* 338 */         assert t != null;
/* 339 */         assert t.vmax < 0;
/* 340 */         triNormal((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(0)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(1)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(2)), n);
/* 341 */         t.vmax = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, n, allow);
/* 342 */         tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.vmax), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(0)));
/* 343 */         t.rise = n.dot(tmp);
/*     */       } 
/*     */       
/* 346 */       vlimit -= 4; Tri te;
/* 347 */       while (vlimit > 0 && (te = extrudable(epsilon)) != null) {
/* 348 */         Int3 ti = te;
/* 349 */         int v = te.vmax;
/* 350 */         assert v != -1;
/* 351 */         assert isextreme.get(v) == 0;
/* 352 */         isextreme.set(v, 1);
/*     */         
/* 354 */         int k = this.tris.size();
/* 355 */         while (k-- != 0) {
/* 356 */           if (this.tris.getQuick(k) == null) {
/*     */             continue;
/*     */           }
/* 359 */           Int3 t = (Int3)this.tris.getQuick(k);
/* 360 */           if (above((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, t, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(v), 0.01F * epsilon)) {
/* 361 */             extrude((Tri)this.tris.getQuick(k), v);
/*     */           }
/*     */         } 
/*     */         
/* 365 */         k = this.tris.size();
/* 366 */         while (k-- != 0) {
/* 367 */           if (this.tris.getQuick(k) == null) {
/*     */             continue;
/*     */           }
/* 370 */           if (!hasvert((Int3)this.tris.getQuick(k), v)) {
/*     */             break;
/*     */           }
/* 373 */           Int3 nt = (Int3)this.tris.getQuick(k);
/* 374 */           tmp1.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(nt.getCoord(1)), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(nt.getCoord(0)));
/* 375 */           tmp2.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(nt.getCoord(2)), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(nt.getCoord(1)));
/* 376 */           tmp.cross(tmp1, tmp2);
/* 377 */           if (above((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, nt, center, 0.01F * epsilon) || tmp.length() < epsilon * epsilon * 0.1F) {
/* 378 */             Tri nb = (Tri)this.tris.getQuick(((Tri)this.tris.getQuick(k)).n.getCoord(0));
/* 379 */             assert nb != null;
/* 380 */             assert !hasvert(nb, v);
/* 381 */             assert nb.id < k;
/* 382 */             extrude(nb, v);
/* 383 */             k = this.tris.size();
/*     */           } 
/*     */         } 
/* 386 */         k = this.tris.size();
/* 387 */         while (k-- != 0) {
/* 388 */           Tri t = (Tri)this.tris.getQuick(k);
/* 389 */           if (t == null) {
/*     */             continue;
/*     */           }
/* 392 */           if (t.vmax >= 0) {
/*     */             break;
/*     */           }
/* 395 */           triNormal((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(0)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(1)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(2)), n);
/* 396 */           t.vmax = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, n, allow);
/* 397 */           if (isextreme.get(t.vmax) != 0) {
/* 398 */             t.vmax = -1;
/*     */             continue;
/*     */           } 
/* 401 */           tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.vmax), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(t.getCoord(0)));
/* 402 */           t.rise = n.dot(tmp);
/*     */         } 
/*     */         
/* 405 */         vlimit--;
/*     */       } 
/* 407 */       return 1; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private Int4 findSimplex(ObjectArrayList<Vector3f> verts, int verts_count, IntArrayList allow, Int4 out) {
/* 411 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 412 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 413 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 415 */       Vector3f[] basis = { stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f() };
/* 416 */       basis[0].set(0.01F, 0.02F, 1.0F);
/* 417 */       int p0 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, basis[0], (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 418 */       tmp.negate((Tuple3f)basis[0]);
/* 419 */       int p1 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, tmp, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 420 */       basis[0].sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p0), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p1));
/* 421 */       if (p0 == p1 || ((basis[0]).x == 0.0F && (basis[0]).y == 0.0F && (basis[0]).z == 0.0F)) {
/* 422 */         SYNTHETIC_LOCAL_VARIABLE_4.set(-1, -1, -1, -1);
/* 423 */         return (Int4)SYNTHETIC_LOCAL_VARIABLE_4;
/*     */       } 
/* 425 */       tmp.set(1.0F, 0.02F, 0.0F);
/* 426 */       basis[1].cross(tmp, basis[0]);
/* 427 */       tmp.set(-0.02F, 1.0F, 0.0F);
/* 428 */       basis[2].cross(tmp, basis[0]);
/* 429 */       if (basis[1].length() > basis[2].length()) {
/* 430 */         basis[1].normalize();
/*     */       } else {
/*     */         
/* 433 */         basis[1].set((Tuple3f)basis[2]);
/* 434 */         basis[1].normalize();
/*     */       } 
/* 436 */       int p2 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, basis[1], (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 437 */       if (p2 == p0 || p2 == p1) {
/* 438 */         tmp.negate((Tuple3f)basis[1]);
/* 439 */         p2 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, tmp, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       } 
/* 441 */       if (p2 == p0 || p2 == p1) {
/* 442 */         SYNTHETIC_LOCAL_VARIABLE_4.set(-1, -1, -1, -1);
/* 443 */         return (Int4)SYNTHETIC_LOCAL_VARIABLE_4;
/*     */       } 
/* 445 */       basis[1].sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p2), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p0));
/* 446 */       basis[2].cross(basis[1], basis[0]);
/* 447 */       basis[2].normalize();
/* 448 */       int p3 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, basis[2], (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 449 */       if (p3 == p0 || p3 == p1 || p3 == p2) {
/* 450 */         tmp.negate((Tuple3f)basis[2]);
/* 451 */         p3 = maxdirsterid((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, tmp, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       } 
/* 453 */       if (p3 == p0 || p3 == p1 || p3 == p2) {
/* 454 */         SYNTHETIC_LOCAL_VARIABLE_4.set(-1, -1, -1, -1);
/* 455 */         return (Int4)SYNTHETIC_LOCAL_VARIABLE_4;
/*     */       } 
/* 457 */       assert p0 != p1 && p0 != p2 && p0 != p3 && p1 != p2 && p1 != p3 && p2 != p3;
/*     */       
/* 459 */       tmp1.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p1), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p0));
/* 460 */       tmp2.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p2), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p0));
/* 461 */       tmp2.cross(tmp1, tmp2);
/* 462 */       tmp1.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p3), (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1.getQuick(p0));
/* 463 */       if (tmp1.dot(tmp2) < 0.0F) {
/* 464 */         int swap_tmp = p2;
/* 465 */         p2 = p3;
/* 466 */         p3 = swap_tmp;
/*     */       } 
/* 468 */       SYNTHETIC_LOCAL_VARIABLE_4.set(p0, p1, p2, p3);
/* 469 */       return (Int4)SYNTHETIC_LOCAL_VARIABLE_4; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private void extrude(Tri t0, int v) {
/* 475 */     Int3 t = new Int3(t0);
/* 476 */     int n = this.tris.size();
/* 477 */     Tri ta = allocateTriangle(v, t.getCoord(1), t.getCoord(2));
/* 478 */     ta.n.set(t0.n.getCoord(0), n + 1, n + 2);
/* 479 */     ((Tri)this.tris.getQuick(t0.n.getCoord(0))).neib(t.getCoord(1), t.getCoord(2)).set(n + 0);
/* 480 */     Tri tb = allocateTriangle(v, t.getCoord(2), t.getCoord(0));
/* 481 */     tb.n.set(t0.n.getCoord(1), n + 2, n + 0);
/* 482 */     ((Tri)this.tris.getQuick(t0.n.getCoord(1))).neib(t.getCoord(2), t.getCoord(0)).set(n + 1);
/* 483 */     Tri tc = allocateTriangle(v, t.getCoord(0), t.getCoord(1));
/* 484 */     tc.n.set(t0.n.getCoord(2), n + 0, n + 1);
/* 485 */     ((Tri)this.tris.getQuick(t0.n.getCoord(2))).neib(t.getCoord(0), t.getCoord(1)).set(n + 2);
/* 486 */     checkit(ta);
/* 487 */     checkit(tb);
/* 488 */     checkit(tc);
/* 489 */     if (hasvert((Int3)this.tris.getQuick(ta.n.getCoord(0)), v)) {
/* 490 */       removeb2b(ta, (Tri)this.tris.getQuick(ta.n.getCoord(0)));
/*     */     }
/* 492 */     if (hasvert((Int3)this.tris.getQuick(tb.n.getCoord(0)), v)) {
/* 493 */       removeb2b(tb, (Tri)this.tris.getQuick(tb.n.getCoord(0)));
/*     */     }
/* 495 */     if (hasvert((Int3)this.tris.getQuick(tc.n.getCoord(0)), v)) {
/* 496 */       removeb2b(tc, (Tri)this.tris.getQuick(tc.n.getCoord(0)));
/*     */     }
/* 498 */     deAllocateTriangle(t0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void bringOutYourDead(ObjectArrayList<Vector3f> verts, int vcount, ObjectArrayList<Vector3f> overts, int[] ocount, IntArrayList indices, int indexcount) {
/* 508 */     IntArrayList tmpIndices = new IntArrayList();
/* 509 */     for (int i = 0; i < this.vertexIndexMapping.size(); i++) {
/* 510 */       tmpIndices.add(this.vertexIndexMapping.size());
/*     */     }
/*     */     
/* 513 */     IntArrayList usedIndices = new IntArrayList();
/* 514 */     MiscUtil.resize(usedIndices, vcount, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 522 */     ocount[0] = 0;
/*     */     
/* 524 */     for (int j = 0; j < indexcount; j++) {
/* 525 */       int v = indices.get(j);
/*     */       
/* 527 */       assert v >= 0 && v < vcount;
/*     */       
/* 529 */       if (usedIndices.get(v) != 0) {
/* 530 */         indices.set(j, usedIndices.get(v) - 1);
/*     */       } else {
/*     */         
/* 533 */         indices.set(j, ocount[0]);
/*     */         
/* 535 */         ((Vector3f)overts.getQuick(ocount[0])).set((Tuple3f)verts.getQuick(v));
/*     */         
/* 537 */         for (int k = 0; k < this.vertexIndexMapping.size(); k++) {
/* 538 */           if (tmpIndices.get(k) == v) {
/* 539 */             this.vertexIndexMapping.set(k, ocount[0]);
/*     */           }
/*     */         } 
/*     */         
/* 543 */         ocount[0] = ocount[0] + 1;
/*     */         
/* 545 */         assert ocount[0] >= 0 && ocount[0] <= vcount;
/*     */         
/* 547 */         usedIndices.set(v, ocount[0]);
/*     */       } 
/*     */     } 
/*     */   }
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
/*     */   private boolean cleanupVertices(int svcount, ObjectArrayList<Vector3f> svertices, int stride, int[] vcount, ObjectArrayList<Vector3f> vertices, float normalepsilon, Vector3f scale) {
/*     */     // Byte code:
/*     */     //   0: invokestatic get : ()Lcom/bulletphysics/$Stack;
/*     */     //   3: astore #29
/*     */     //   5: aload #29
/*     */     //   7: invokevirtual push$javax$vecmath$Vector3f : ()V
/*     */     //   10: iload_1
/*     */     //   11: ifne -> 21
/*     */     //   14: iconst_0
/*     */     //   15: aload #29
/*     */     //   17: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*     */     //   20: ireturn
/*     */     //   21: aload_0
/*     */     //   22: getfield vertexIndexMapping : Lcom/bulletphysics/util/IntArrayList;
/*     */     //   25: invokevirtual clear : ()V
/*     */     //   28: aload #4
/*     */     //   30: iconst_0
/*     */     //   31: iconst_0
/*     */     //   32: iastore
/*     */     //   33: iconst_3
/*     */     //   34: newarray float
/*     */     //   36: astore #8
/*     */     //   38: aload #7
/*     */     //   40: ifnull -> 51
/*     */     //   43: aload #7
/*     */     //   45: fconst_1
/*     */     //   46: fconst_1
/*     */     //   47: fconst_1
/*     */     //   48: invokevirtual set : (FFF)V
/*     */     //   51: iconst_3
/*     */     //   52: newarray float
/*     */     //   54: dup
/*     */     //   55: iconst_0
/*     */     //   56: ldc_w 3.4028235E38
/*     */     //   59: fastore
/*     */     //   60: dup
/*     */     //   61: iconst_1
/*     */     //   62: ldc_w 3.4028235E38
/*     */     //   65: fastore
/*     */     //   66: dup
/*     */     //   67: iconst_2
/*     */     //   68: ldc_w 3.4028235E38
/*     */     //   71: fastore
/*     */     //   72: astore #9
/*     */     //   74: iconst_3
/*     */     //   75: newarray float
/*     */     //   77: dup
/*     */     //   78: iconst_0
/*     */     //   79: ldc_w -3.4028235E38
/*     */     //   82: fastore
/*     */     //   83: dup
/*     */     //   84: iconst_1
/*     */     //   85: ldc_w -3.4028235E38
/*     */     //   88: fastore
/*     */     //   89: dup
/*     */     //   90: iconst_2
/*     */     //   91: ldc_w -3.4028235E38
/*     */     //   94: fastore
/*     */     //   95: astore #10
/*     */     //   97: aload_2
/*     */     //   98: astore #11
/*     */     //   100: iconst_0
/*     */     //   101: istore #12
/*     */     //   103: iconst_0
/*     */     //   104: istore #13
/*     */     //   106: iload #13
/*     */     //   108: iload_1
/*     */     //   109: if_icmpge -> 204
/*     */     //   112: aload #11
/*     */     //   114: iload #12
/*     */     //   116: invokevirtual getQuick : (I)Ljava/lang/Object;
/*     */     //   119: checkcast javax/vecmath/Vector3f
/*     */     //   122: astore #14
/*     */     //   124: iinc #12, 1
/*     */     //   127: iconst_0
/*     */     //   128: istore #15
/*     */     //   130: iload #15
/*     */     //   132: iconst_3
/*     */     //   133: if_icmpge -> 198
/*     */     //   136: aload #14
/*     */     //   138: iload #15
/*     */     //   140: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   143: aload #9
/*     */     //   145: iload #15
/*     */     //   147: faload
/*     */     //   148: fcmpg
/*     */     //   149: ifge -> 164
/*     */     //   152: aload #9
/*     */     //   154: iload #15
/*     */     //   156: aload #14
/*     */     //   158: iload #15
/*     */     //   160: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   163: fastore
/*     */     //   164: aload #14
/*     */     //   166: iload #15
/*     */     //   168: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   171: aload #10
/*     */     //   173: iload #15
/*     */     //   175: faload
/*     */     //   176: fcmpl
/*     */     //   177: ifle -> 192
/*     */     //   180: aload #10
/*     */     //   182: iload #15
/*     */     //   184: aload #14
/*     */     //   186: iload #15
/*     */     //   188: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   191: fastore
/*     */     //   192: iinc #15, 1
/*     */     //   195: goto -> 130
/*     */     //   198: iinc #13, 1
/*     */     //   201: goto -> 106
/*     */     //   204: aload #10
/*     */     //   206: iconst_0
/*     */     //   207: faload
/*     */     //   208: aload #9
/*     */     //   210: iconst_0
/*     */     //   211: faload
/*     */     //   212: fsub
/*     */     //   213: fstore #13
/*     */     //   215: aload #10
/*     */     //   217: iconst_1
/*     */     //   218: faload
/*     */     //   219: aload #9
/*     */     //   221: iconst_1
/*     */     //   222: faload
/*     */     //   223: fsub
/*     */     //   224: fstore #14
/*     */     //   226: aload #10
/*     */     //   228: iconst_2
/*     */     //   229: faload
/*     */     //   230: aload #9
/*     */     //   232: iconst_2
/*     */     //   233: faload
/*     */     //   234: fsub
/*     */     //   235: fstore #15
/*     */     //   237: aload #29
/*     */     //   239: invokevirtual get$javax$vecmath$Vector3f : ()Ljavax/vecmath/Vector3f;
/*     */     //   242: astore #16
/*     */     //   244: aload #16
/*     */     //   246: fload #13
/*     */     //   248: ldc_w 0.5
/*     */     //   251: fmul
/*     */     //   252: aload #9
/*     */     //   254: iconst_0
/*     */     //   255: faload
/*     */     //   256: fadd
/*     */     //   257: putfield x : F
/*     */     //   260: aload #16
/*     */     //   262: fload #14
/*     */     //   264: ldc_w 0.5
/*     */     //   267: fmul
/*     */     //   268: aload #9
/*     */     //   270: iconst_1
/*     */     //   271: faload
/*     */     //   272: fadd
/*     */     //   273: putfield y : F
/*     */     //   276: aload #16
/*     */     //   278: fload #15
/*     */     //   280: ldc_w 0.5
/*     */     //   283: fmul
/*     */     //   284: aload #9
/*     */     //   286: iconst_2
/*     */     //   287: faload
/*     */     //   288: fadd
/*     */     //   289: putfield z : F
/*     */     //   292: fload #13
/*     */     //   294: ldc 1.0E-6
/*     */     //   296: fcmpg
/*     */     //   297: iflt -> 321
/*     */     //   300: fload #14
/*     */     //   302: ldc 1.0E-6
/*     */     //   304: fcmpg
/*     */     //   305: iflt -> 321
/*     */     //   308: fload #15
/*     */     //   310: ldc 1.0E-6
/*     */     //   312: fcmpg
/*     */     //   313: iflt -> 321
/*     */     //   316: iload_1
/*     */     //   317: iconst_3
/*     */     //   318: if_icmpge -> 628
/*     */     //   321: ldc_w 3.4028235E38
/*     */     //   324: fstore #17
/*     */     //   326: fload #13
/*     */     //   328: ldc 1.0E-6
/*     */     //   330: fcmpl
/*     */     //   331: ifle -> 346
/*     */     //   334: fload #13
/*     */     //   336: fload #17
/*     */     //   338: fcmpg
/*     */     //   339: ifge -> 346
/*     */     //   342: fload #13
/*     */     //   344: fstore #17
/*     */     //   346: fload #14
/*     */     //   348: ldc 1.0E-6
/*     */     //   350: fcmpl
/*     */     //   351: ifle -> 366
/*     */     //   354: fload #14
/*     */     //   356: fload #17
/*     */     //   358: fcmpg
/*     */     //   359: ifge -> 366
/*     */     //   362: fload #14
/*     */     //   364: fstore #17
/*     */     //   366: fload #15
/*     */     //   368: ldc 1.0E-6
/*     */     //   370: fcmpl
/*     */     //   371: ifle -> 386
/*     */     //   374: fload #15
/*     */     //   376: fload #17
/*     */     //   378: fcmpg
/*     */     //   379: ifge -> 386
/*     */     //   382: fload #15
/*     */     //   384: fstore #17
/*     */     //   386: fload #17
/*     */     //   388: ldc_w 3.4028235E38
/*     */     //   391: fcmpl
/*     */     //   392: ifne -> 409
/*     */     //   395: ldc_w 0.01
/*     */     //   398: dup
/*     */     //   399: fstore #15
/*     */     //   401: dup
/*     */     //   402: fstore #14
/*     */     //   404: fstore #13
/*     */     //   406: goto -> 457
/*     */     //   409: fload #13
/*     */     //   411: ldc 1.0E-6
/*     */     //   413: fcmpg
/*     */     //   414: ifge -> 425
/*     */     //   417: fload #17
/*     */     //   419: ldc_w 0.05
/*     */     //   422: fmul
/*     */     //   423: fstore #13
/*     */     //   425: fload #14
/*     */     //   427: ldc 1.0E-6
/*     */     //   429: fcmpg
/*     */     //   430: ifge -> 441
/*     */     //   433: fload #17
/*     */     //   435: ldc_w 0.05
/*     */     //   438: fmul
/*     */     //   439: fstore #14
/*     */     //   441: fload #15
/*     */     //   443: ldc 1.0E-6
/*     */     //   445: fcmpg
/*     */     //   446: ifge -> 457
/*     */     //   449: fload #17
/*     */     //   451: ldc_w 0.05
/*     */     //   454: fmul
/*     */     //   455: fstore #15
/*     */     //   457: aload #16
/*     */     //   459: getfield x : F
/*     */     //   462: fload #13
/*     */     //   464: fsub
/*     */     //   465: fstore #18
/*     */     //   467: aload #16
/*     */     //   469: getfield x : F
/*     */     //   472: fload #13
/*     */     //   474: fadd
/*     */     //   475: fstore #19
/*     */     //   477: aload #16
/*     */     //   479: getfield y : F
/*     */     //   482: fload #14
/*     */     //   484: fsub
/*     */     //   485: fstore #20
/*     */     //   487: aload #16
/*     */     //   489: getfield y : F
/*     */     //   492: fload #14
/*     */     //   494: fadd
/*     */     //   495: fstore #21
/*     */     //   497: aload #16
/*     */     //   499: getfield z : F
/*     */     //   502: fload #15
/*     */     //   504: fsub
/*     */     //   505: fstore #22
/*     */     //   507: aload #16
/*     */     //   509: getfield z : F
/*     */     //   512: fload #15
/*     */     //   514: fadd
/*     */     //   515: fstore #23
/*     */     //   517: aload #4
/*     */     //   519: aload #5
/*     */     //   521: fload #18
/*     */     //   523: fload #20
/*     */     //   525: fload #22
/*     */     //   527: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   530: aload #4
/*     */     //   532: aload #5
/*     */     //   534: fload #19
/*     */     //   536: fload #20
/*     */     //   538: fload #22
/*     */     //   540: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   543: aload #4
/*     */     //   545: aload #5
/*     */     //   547: fload #19
/*     */     //   549: fload #21
/*     */     //   551: fload #22
/*     */     //   553: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   556: aload #4
/*     */     //   558: aload #5
/*     */     //   560: fload #18
/*     */     //   562: fload #21
/*     */     //   564: fload #22
/*     */     //   566: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   569: aload #4
/*     */     //   571: aload #5
/*     */     //   573: fload #18
/*     */     //   575: fload #20
/*     */     //   577: fload #23
/*     */     //   579: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   582: aload #4
/*     */     //   584: aload #5
/*     */     //   586: fload #19
/*     */     //   588: fload #20
/*     */     //   590: fload #23
/*     */     //   592: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   595: aload #4
/*     */     //   597: aload #5
/*     */     //   599: fload #19
/*     */     //   601: fload #21
/*     */     //   603: fload #23
/*     */     //   605: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   608: aload #4
/*     */     //   610: aload #5
/*     */     //   612: fload #18
/*     */     //   614: fload #21
/*     */     //   616: fload #23
/*     */     //   618: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   621: iconst_1
/*     */     //   622: aload #29
/*     */     //   624: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*     */     //   627: ireturn
/*     */     //   628: aload #7
/*     */     //   630: ifnull -> 720
/*     */     //   633: aload #7
/*     */     //   635: fload #13
/*     */     //   637: putfield x : F
/*     */     //   640: aload #7
/*     */     //   642: fload #14
/*     */     //   644: putfield y : F
/*     */     //   647: aload #7
/*     */     //   649: fload #15
/*     */     //   651: putfield z : F
/*     */     //   654: aload #8
/*     */     //   656: iconst_0
/*     */     //   657: fconst_1
/*     */     //   658: fload #13
/*     */     //   660: fdiv
/*     */     //   661: fastore
/*     */     //   662: aload #8
/*     */     //   664: iconst_1
/*     */     //   665: fconst_1
/*     */     //   666: fload #14
/*     */     //   668: fdiv
/*     */     //   669: fastore
/*     */     //   670: aload #8
/*     */     //   672: iconst_2
/*     */     //   673: fconst_1
/*     */     //   674: fload #15
/*     */     //   676: fdiv
/*     */     //   677: fastore
/*     */     //   678: aload #16
/*     */     //   680: dup
/*     */     //   681: getfield x : F
/*     */     //   684: aload #8
/*     */     //   686: iconst_0
/*     */     //   687: faload
/*     */     //   688: fmul
/*     */     //   689: putfield x : F
/*     */     //   692: aload #16
/*     */     //   694: dup
/*     */     //   695: getfield y : F
/*     */     //   698: aload #8
/*     */     //   700: iconst_1
/*     */     //   701: faload
/*     */     //   702: fmul
/*     */     //   703: putfield y : F
/*     */     //   706: aload #16
/*     */     //   708: dup
/*     */     //   709: getfield z : F
/*     */     //   712: aload #8
/*     */     //   714: iconst_2
/*     */     //   715: faload
/*     */     //   716: fmul
/*     */     //   717: putfield z : F
/*     */     //   720: aload_2
/*     */     //   721: astore #11
/*     */     //   723: iconst_0
/*     */     //   724: istore #12
/*     */     //   726: iconst_0
/*     */     //   727: istore #17
/*     */     //   729: iload #17
/*     */     //   731: iload_1
/*     */     //   732: if_icmpge -> 1042
/*     */     //   735: aload #11
/*     */     //   737: iload #12
/*     */     //   739: invokevirtual getQuick : (I)Ljava/lang/Object;
/*     */     //   742: checkcast javax/vecmath/Vector3f
/*     */     //   745: astore #18
/*     */     //   747: iinc #12, 1
/*     */     //   750: aload #18
/*     */     //   752: getfield x : F
/*     */     //   755: fstore #19
/*     */     //   757: aload #18
/*     */     //   759: getfield y : F
/*     */     //   762: fstore #20
/*     */     //   764: aload #18
/*     */     //   766: getfield z : F
/*     */     //   769: fstore #21
/*     */     //   771: aload #7
/*     */     //   773: ifnull -> 803
/*     */     //   776: fload #19
/*     */     //   778: aload #8
/*     */     //   780: iconst_0
/*     */     //   781: faload
/*     */     //   782: fmul
/*     */     //   783: fstore #19
/*     */     //   785: fload #20
/*     */     //   787: aload #8
/*     */     //   789: iconst_1
/*     */     //   790: faload
/*     */     //   791: fmul
/*     */     //   792: fstore #20
/*     */     //   794: fload #21
/*     */     //   796: aload #8
/*     */     //   798: iconst_2
/*     */     //   799: faload
/*     */     //   800: fmul
/*     */     //   801: fstore #21
/*     */     //   803: iconst_0
/*     */     //   804: istore #22
/*     */     //   806: iload #22
/*     */     //   808: aload #4
/*     */     //   810: iconst_0
/*     */     //   811: iaload
/*     */     //   812: if_icmpge -> 975
/*     */     //   815: aload #5
/*     */     //   817: iload #22
/*     */     //   819: invokevirtual getQuick : (I)Ljava/lang/Object;
/*     */     //   822: checkcast javax/vecmath/Vector3f
/*     */     //   825: astore #23
/*     */     //   827: aload #23
/*     */     //   829: getfield x : F
/*     */     //   832: fstore #24
/*     */     //   834: aload #23
/*     */     //   836: getfield y : F
/*     */     //   839: fstore #25
/*     */     //   841: aload #23
/*     */     //   843: getfield z : F
/*     */     //   846: fstore #26
/*     */     //   848: fload #24
/*     */     //   850: fload #19
/*     */     //   852: fsub
/*     */     //   853: invokestatic abs : (F)F
/*     */     //   856: fstore #13
/*     */     //   858: fload #25
/*     */     //   860: fload #20
/*     */     //   862: fsub
/*     */     //   863: invokestatic abs : (F)F
/*     */     //   866: fstore #14
/*     */     //   868: fload #26
/*     */     //   870: fload #21
/*     */     //   872: fsub
/*     */     //   873: invokestatic abs : (F)F
/*     */     //   876: fstore #15
/*     */     //   878: fload #13
/*     */     //   880: fload #6
/*     */     //   882: fcmpg
/*     */     //   883: ifge -> 969
/*     */     //   886: fload #14
/*     */     //   888: fload #6
/*     */     //   890: fcmpg
/*     */     //   891: ifge -> 969
/*     */     //   894: fload #15
/*     */     //   896: fload #6
/*     */     //   898: fcmpg
/*     */     //   899: ifge -> 969
/*     */     //   902: fload #19
/*     */     //   904: fload #20
/*     */     //   906: fload #21
/*     */     //   908: aload #16
/*     */     //   910: invokestatic getDist : (FFFLjavax/vecmath/Vector3f;)F
/*     */     //   913: fstore #27
/*     */     //   915: aload #23
/*     */     //   917: getfield x : F
/*     */     //   920: aload #23
/*     */     //   922: getfield y : F
/*     */     //   925: aload #23
/*     */     //   927: getfield z : F
/*     */     //   930: aload #16
/*     */     //   932: invokestatic getDist : (FFFLjavax/vecmath/Vector3f;)F
/*     */     //   935: fstore #28
/*     */     //   937: fload #27
/*     */     //   939: fload #28
/*     */     //   941: fcmpl
/*     */     //   942: ifle -> 975
/*     */     //   945: aload #23
/*     */     //   947: fload #19
/*     */     //   949: putfield x : F
/*     */     //   952: aload #23
/*     */     //   954: fload #20
/*     */     //   956: putfield y : F
/*     */     //   959: aload #23
/*     */     //   961: fload #21
/*     */     //   963: putfield z : F
/*     */     //   966: goto -> 975
/*     */     //   969: iinc #22, 1
/*     */     //   972: goto -> 806
/*     */     //   975: iload #22
/*     */     //   977: aload #4
/*     */     //   979: iconst_0
/*     */     //   980: iaload
/*     */     //   981: if_icmpne -> 1027
/*     */     //   984: aload #5
/*     */     //   986: aload #4
/*     */     //   988: iconst_0
/*     */     //   989: iaload
/*     */     //   990: invokevirtual getQuick : (I)Ljava/lang/Object;
/*     */     //   993: checkcast javax/vecmath/Vector3f
/*     */     //   996: astore #23
/*     */     //   998: aload #23
/*     */     //   1000: fload #19
/*     */     //   1002: putfield x : F
/*     */     //   1005: aload #23
/*     */     //   1007: fload #20
/*     */     //   1009: putfield y : F
/*     */     //   1012: aload #23
/*     */     //   1014: fload #21
/*     */     //   1016: putfield z : F
/*     */     //   1019: aload #4
/*     */     //   1021: iconst_0
/*     */     //   1022: dup2
/*     */     //   1023: iaload
/*     */     //   1024: iconst_1
/*     */     //   1025: iadd
/*     */     //   1026: iastore
/*     */     //   1027: aload_0
/*     */     //   1028: getfield vertexIndexMapping : Lcom/bulletphysics/util/IntArrayList;
/*     */     //   1031: iload #22
/*     */     //   1033: invokevirtual add : (I)V
/*     */     //   1036: iinc #17, 1
/*     */     //   1039: goto -> 729
/*     */     //   1042: iconst_3
/*     */     //   1043: newarray float
/*     */     //   1045: dup
/*     */     //   1046: iconst_0
/*     */     //   1047: ldc_w 3.4028235E38
/*     */     //   1050: fastore
/*     */     //   1051: dup
/*     */     //   1052: iconst_1
/*     */     //   1053: ldc_w 3.4028235E38
/*     */     //   1056: fastore
/*     */     //   1057: dup
/*     */     //   1058: iconst_2
/*     */     //   1059: ldc_w 3.4028235E38
/*     */     //   1062: fastore
/*     */     //   1063: astore #9
/*     */     //   1065: iconst_3
/*     */     //   1066: newarray float
/*     */     //   1068: dup
/*     */     //   1069: iconst_0
/*     */     //   1070: ldc_w -3.4028235E38
/*     */     //   1073: fastore
/*     */     //   1074: dup
/*     */     //   1075: iconst_1
/*     */     //   1076: ldc_w -3.4028235E38
/*     */     //   1079: fastore
/*     */     //   1080: dup
/*     */     //   1081: iconst_2
/*     */     //   1082: ldc_w -3.4028235E38
/*     */     //   1085: fastore
/*     */     //   1086: astore #10
/*     */     //   1088: iconst_0
/*     */     //   1089: istore #17
/*     */     //   1091: iload #17
/*     */     //   1093: aload #4
/*     */     //   1095: iconst_0
/*     */     //   1096: iaload
/*     */     //   1097: if_icmpge -> 1189
/*     */     //   1100: aload #5
/*     */     //   1102: iload #17
/*     */     //   1104: invokevirtual getQuick : (I)Ljava/lang/Object;
/*     */     //   1107: checkcast javax/vecmath/Vector3f
/*     */     //   1110: astore #18
/*     */     //   1112: iconst_0
/*     */     //   1113: istore #19
/*     */     //   1115: iload #19
/*     */     //   1117: iconst_3
/*     */     //   1118: if_icmpge -> 1183
/*     */     //   1121: aload #18
/*     */     //   1123: iload #19
/*     */     //   1125: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   1128: aload #9
/*     */     //   1130: iload #19
/*     */     //   1132: faload
/*     */     //   1133: fcmpg
/*     */     //   1134: ifge -> 1149
/*     */     //   1137: aload #9
/*     */     //   1139: iload #19
/*     */     //   1141: aload #18
/*     */     //   1143: iload #19
/*     */     //   1145: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   1148: fastore
/*     */     //   1149: aload #18
/*     */     //   1151: iload #19
/*     */     //   1153: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   1156: aload #10
/*     */     //   1158: iload #19
/*     */     //   1160: faload
/*     */     //   1161: fcmpl
/*     */     //   1162: ifle -> 1177
/*     */     //   1165: aload #10
/*     */     //   1167: iload #19
/*     */     //   1169: aload #18
/*     */     //   1171: iload #19
/*     */     //   1173: invokestatic getCoord : (Ljavax/vecmath/Vector3f;I)F
/*     */     //   1176: fastore
/*     */     //   1177: iinc #19, 1
/*     */     //   1180: goto -> 1115
/*     */     //   1183: iinc #17, 1
/*     */     //   1186: goto -> 1091
/*     */     //   1189: aload #10
/*     */     //   1191: iconst_0
/*     */     //   1192: faload
/*     */     //   1193: aload #9
/*     */     //   1195: iconst_0
/*     */     //   1196: faload
/*     */     //   1197: fsub
/*     */     //   1198: fstore #13
/*     */     //   1200: aload #10
/*     */     //   1202: iconst_1
/*     */     //   1203: faload
/*     */     //   1204: aload #9
/*     */     //   1206: iconst_1
/*     */     //   1207: faload
/*     */     //   1208: fsub
/*     */     //   1209: fstore #14
/*     */     //   1211: aload #10
/*     */     //   1213: iconst_2
/*     */     //   1214: faload
/*     */     //   1215: aload #9
/*     */     //   1217: iconst_2
/*     */     //   1218: faload
/*     */     //   1219: fsub
/*     */     //   1220: fstore #15
/*     */     //   1222: fload #13
/*     */     //   1224: ldc 1.0E-6
/*     */     //   1226: fcmpg
/*     */     //   1227: iflt -> 1254
/*     */     //   1230: fload #14
/*     */     //   1232: ldc 1.0E-6
/*     */     //   1234: fcmpg
/*     */     //   1235: iflt -> 1254
/*     */     //   1238: fload #15
/*     */     //   1240: ldc 1.0E-6
/*     */     //   1242: fcmpg
/*     */     //   1243: iflt -> 1254
/*     */     //   1246: aload #4
/*     */     //   1248: iconst_0
/*     */     //   1249: iaload
/*     */     //   1250: iconst_3
/*     */     //   1251: if_icmpge -> 1587
/*     */     //   1254: fload #13
/*     */     //   1256: ldc_w 0.5
/*     */     //   1259: fmul
/*     */     //   1260: aload #9
/*     */     //   1262: iconst_0
/*     */     //   1263: faload
/*     */     //   1264: fadd
/*     */     //   1265: fstore #17
/*     */     //   1267: fload #14
/*     */     //   1269: ldc_w 0.5
/*     */     //   1272: fmul
/*     */     //   1273: aload #9
/*     */     //   1275: iconst_1
/*     */     //   1276: faload
/*     */     //   1277: fadd
/*     */     //   1278: fstore #18
/*     */     //   1280: fload #15
/*     */     //   1282: ldc_w 0.5
/*     */     //   1285: fmul
/*     */     //   1286: aload #9
/*     */     //   1288: iconst_2
/*     */     //   1289: faload
/*     */     //   1290: fadd
/*     */     //   1291: fstore #19
/*     */     //   1293: ldc_w 3.4028235E38
/*     */     //   1296: fstore #20
/*     */     //   1298: fload #13
/*     */     //   1300: ldc 1.0E-6
/*     */     //   1302: fcmpl
/*     */     //   1303: iflt -> 1318
/*     */     //   1306: fload #13
/*     */     //   1308: fload #20
/*     */     //   1310: fcmpg
/*     */     //   1311: ifge -> 1318
/*     */     //   1314: fload #13
/*     */     //   1316: fstore #20
/*     */     //   1318: fload #14
/*     */     //   1320: ldc 1.0E-6
/*     */     //   1322: fcmpl
/*     */     //   1323: iflt -> 1338
/*     */     //   1326: fload #14
/*     */     //   1328: fload #20
/*     */     //   1330: fcmpg
/*     */     //   1331: ifge -> 1338
/*     */     //   1334: fload #14
/*     */     //   1336: fstore #20
/*     */     //   1338: fload #15
/*     */     //   1340: ldc 1.0E-6
/*     */     //   1342: fcmpl
/*     */     //   1343: iflt -> 1358
/*     */     //   1346: fload #15
/*     */     //   1348: fload #20
/*     */     //   1350: fcmpg
/*     */     //   1351: ifge -> 1358
/*     */     //   1354: fload #15
/*     */     //   1356: fstore #20
/*     */     //   1358: fload #20
/*     */     //   1360: ldc_w 3.4028235E38
/*     */     //   1363: fcmpl
/*     */     //   1364: ifne -> 1381
/*     */     //   1367: ldc_w 0.01
/*     */     //   1370: dup
/*     */     //   1371: fstore #15
/*     */     //   1373: dup
/*     */     //   1374: fstore #14
/*     */     //   1376: fstore #13
/*     */     //   1378: goto -> 1429
/*     */     //   1381: fload #13
/*     */     //   1383: ldc 1.0E-6
/*     */     //   1385: fcmpg
/*     */     //   1386: ifge -> 1397
/*     */     //   1389: fload #20
/*     */     //   1391: ldc_w 0.05
/*     */     //   1394: fmul
/*     */     //   1395: fstore #13
/*     */     //   1397: fload #14
/*     */     //   1399: ldc 1.0E-6
/*     */     //   1401: fcmpg
/*     */     //   1402: ifge -> 1413
/*     */     //   1405: fload #20
/*     */     //   1407: ldc_w 0.05
/*     */     //   1410: fmul
/*     */     //   1411: fstore #14
/*     */     //   1413: fload #15
/*     */     //   1415: ldc 1.0E-6
/*     */     //   1417: fcmpg
/*     */     //   1418: ifge -> 1429
/*     */     //   1421: fload #20
/*     */     //   1423: ldc_w 0.05
/*     */     //   1426: fmul
/*     */     //   1427: fstore #15
/*     */     //   1429: fload #17
/*     */     //   1431: fload #13
/*     */     //   1433: fsub
/*     */     //   1434: fstore #21
/*     */     //   1436: fload #17
/*     */     //   1438: fload #13
/*     */     //   1440: fadd
/*     */     //   1441: fstore #22
/*     */     //   1443: fload #18
/*     */     //   1445: fload #14
/*     */     //   1447: fsub
/*     */     //   1448: fstore #23
/*     */     //   1450: fload #18
/*     */     //   1452: fload #14
/*     */     //   1454: fadd
/*     */     //   1455: fstore #24
/*     */     //   1457: fload #19
/*     */     //   1459: fload #15
/*     */     //   1461: fsub
/*     */     //   1462: fstore #25
/*     */     //   1464: fload #19
/*     */     //   1466: fload #15
/*     */     //   1468: fadd
/*     */     //   1469: fstore #26
/*     */     //   1471: aload #4
/*     */     //   1473: iconst_0
/*     */     //   1474: iconst_0
/*     */     //   1475: iastore
/*     */     //   1476: aload #4
/*     */     //   1478: aload #5
/*     */     //   1480: fload #21
/*     */     //   1482: fload #23
/*     */     //   1484: fload #25
/*     */     //   1486: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1489: aload #4
/*     */     //   1491: aload #5
/*     */     //   1493: fload #22
/*     */     //   1495: fload #23
/*     */     //   1497: fload #25
/*     */     //   1499: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1502: aload #4
/*     */     //   1504: aload #5
/*     */     //   1506: fload #22
/*     */     //   1508: fload #24
/*     */     //   1510: fload #25
/*     */     //   1512: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1515: aload #4
/*     */     //   1517: aload #5
/*     */     //   1519: fload #21
/*     */     //   1521: fload #24
/*     */     //   1523: fload #25
/*     */     //   1525: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1528: aload #4
/*     */     //   1530: aload #5
/*     */     //   1532: fload #21
/*     */     //   1534: fload #23
/*     */     //   1536: fload #26
/*     */     //   1538: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1541: aload #4
/*     */     //   1543: aload #5
/*     */     //   1545: fload #22
/*     */     //   1547: fload #23
/*     */     //   1549: fload #26
/*     */     //   1551: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1554: aload #4
/*     */     //   1556: aload #5
/*     */     //   1558: fload #22
/*     */     //   1560: fload #24
/*     */     //   1562: fload #26
/*     */     //   1564: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1567: aload #4
/*     */     //   1569: aload #5
/*     */     //   1571: fload #21
/*     */     //   1573: fload #24
/*     */     //   1575: fload #26
/*     */     //   1577: invokestatic addPoint : ([ILcom/bulletphysics/util/ObjectArrayList;FFF)V
/*     */     //   1580: iconst_1
/*     */     //   1581: aload #29
/*     */     //   1583: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*     */     //   1586: ireturn
/*     */     //   1587: iconst_1
/*     */     //   1588: aload #29
/*     */     //   1590: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*     */     //   1593: ireturn
/*     */     //   1594: aload #29
/*     */     //   1596: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*     */     //   1599: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #562	-> 10
/*     */     //   #563	-> 14
/*     */     //   #566	-> 21
/*     */     //   #568	-> 28
/*     */     //   #570	-> 33
/*     */     //   #572	-> 38
/*     */     //   #573	-> 43
/*     */     //   #576	-> 51
/*     */     //   #577	-> 74
/*     */     //   #579	-> 97
/*     */     //   #580	-> 100
/*     */     //   #584	-> 103
/*     */     //   #585	-> 112
/*     */     //   #587	-> 124
/*     */     //   #589	-> 127
/*     */     //   #590	-> 136
/*     */     //   #591	-> 152
/*     */     //   #593	-> 164
/*     */     //   #594	-> 180
/*     */     //   #589	-> 192
/*     */     //   #584	-> 198
/*     */     //   #600	-> 204
/*     */     //   #601	-> 215
/*     */     //   #602	-> 226
/*     */     //   #604	-> 237
/*     */     //   #606	-> 244
/*     */     //   #607	-> 260
/*     */     //   #608	-> 276
/*     */     //   #610	-> 292
/*     */     //   #612	-> 321
/*     */     //   #614	-> 326
/*     */     //   #615	-> 346
/*     */     //   #616	-> 366
/*     */     //   #618	-> 386
/*     */     //   #619	-> 395
/*     */     //   #622	-> 409
/*     */     //   #623	-> 425
/*     */     //   #624	-> 441
/*     */     //   #627	-> 457
/*     */     //   #628	-> 467
/*     */     //   #630	-> 477
/*     */     //   #631	-> 487
/*     */     //   #633	-> 497
/*     */     //   #634	-> 507
/*     */     //   #636	-> 517
/*     */     //   #637	-> 530
/*     */     //   #638	-> 543
/*     */     //   #639	-> 556
/*     */     //   #640	-> 569
/*     */     //   #641	-> 582
/*     */     //   #642	-> 595
/*     */     //   #643	-> 608
/*     */     //   #645	-> 621
/*     */     //   #648	-> 628
/*     */     //   #649	-> 633
/*     */     //   #650	-> 640
/*     */     //   #651	-> 647
/*     */     //   #653	-> 654
/*     */     //   #654	-> 662
/*     */     //   #655	-> 670
/*     */     //   #657	-> 678
/*     */     //   #658	-> 692
/*     */     //   #659	-> 706
/*     */     //   #663	-> 720
/*     */     //   #664	-> 723
/*     */     //   #666	-> 726
/*     */     //   #667	-> 735
/*     */     //   #668	-> 747
/*     */     //   #670	-> 750
/*     */     //   #671	-> 757
/*     */     //   #672	-> 764
/*     */     //   #674	-> 771
/*     */     //   #675	-> 776
/*     */     //   #676	-> 785
/*     */     //   #677	-> 794
/*     */     //   #684	-> 803
/*     */     //   #686	-> 815
/*     */     //   #688	-> 827
/*     */     //   #689	-> 834
/*     */     //   #690	-> 841
/*     */     //   #692	-> 848
/*     */     //   #693	-> 858
/*     */     //   #694	-> 868
/*     */     //   #696	-> 878
/*     */     //   #701	-> 902
/*     */     //   #702	-> 915
/*     */     //   #704	-> 937
/*     */     //   #705	-> 945
/*     */     //   #706	-> 952
/*     */     //   #707	-> 959
/*     */     //   #684	-> 969
/*     */     //   #714	-> 975
/*     */     //   #715	-> 984
/*     */     //   #716	-> 998
/*     */     //   #717	-> 1005
/*     */     //   #718	-> 1012
/*     */     //   #719	-> 1019
/*     */     //   #722	-> 1027
/*     */     //   #666	-> 1036
/*     */     //   #729	-> 1042
/*     */     //   #730	-> 1065
/*     */     //   #732	-> 1088
/*     */     //   #733	-> 1100
/*     */     //   #734	-> 1112
/*     */     //   #735	-> 1121
/*     */     //   #736	-> 1137
/*     */     //   #738	-> 1149
/*     */     //   #739	-> 1165
/*     */     //   #734	-> 1177
/*     */     //   #732	-> 1183
/*     */     //   #744	-> 1189
/*     */     //   #745	-> 1200
/*     */     //   #746	-> 1211
/*     */     //   #748	-> 1222
/*     */     //   #749	-> 1254
/*     */     //   #750	-> 1267
/*     */     //   #751	-> 1280
/*     */     //   #753	-> 1293
/*     */     //   #755	-> 1298
/*     */     //   #756	-> 1318
/*     */     //   #757	-> 1338
/*     */     //   #759	-> 1358
/*     */     //   #760	-> 1367
/*     */     //   #763	-> 1381
/*     */     //   #764	-> 1397
/*     */     //   #765	-> 1413
/*     */     //   #768	-> 1429
/*     */     //   #769	-> 1436
/*     */     //   #771	-> 1443
/*     */     //   #772	-> 1450
/*     */     //   #774	-> 1457
/*     */     //   #775	-> 1464
/*     */     //   #777	-> 1471
/*     */     //   #779	-> 1476
/*     */     //   #780	-> 1489
/*     */     //   #781	-> 1502
/*     */     //   #782	-> 1515
/*     */     //   #783	-> 1528
/*     */     //   #784	-> 1541
/*     */     //   #785	-> 1554
/*     */     //   #786	-> 1567
/*     */     //   #788	-> 1580
/*     */     //   #792	-> 1587
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   130	68	15	j	I
/*     */     //   124	74	14	p	Ljavax/vecmath/Vector3f;
/*     */     //   106	98	13	i	I
/*     */     //   326	302	17	len	F
/*     */     //   467	161	18	x1	F
/*     */     //   477	151	19	x2	F
/*     */     //   487	141	20	y1	F
/*     */     //   497	131	21	y2	F
/*     */     //   507	121	22	z1	F
/*     */     //   517	111	23	z2	F
/*     */     //   915	54	27	dist1	F
/*     */     //   937	32	28	dist2	F
/*     */     //   827	142	23	v	Ljavax/vecmath/Vector3f;
/*     */     //   834	135	24	x	F
/*     */     //   841	128	25	y	F
/*     */     //   848	121	26	z	F
/*     */     //   998	29	23	dest	Ljavax/vecmath/Vector3f;
/*     */     //   806	230	22	j	I
/*     */     //   747	289	18	p	Ljavax/vecmath/Vector3f;
/*     */     //   757	279	19	px	F
/*     */     //   764	272	20	py	F
/*     */     //   771	265	21	pz	F
/*     */     //   729	313	17	i	I
/*     */     //   1115	68	19	j	I
/*     */     //   1112	71	18	p	Ljavax/vecmath/Vector3f;
/*     */     //   1091	98	17	i	I
/*     */     //   1267	320	17	cx	F
/*     */     //   1280	307	18	cy	F
/*     */     //   1293	294	19	cz	F
/*     */     //   1298	289	20	len	F
/*     */     //   1436	151	21	x1	F
/*     */     //   1443	144	22	x2	F
/*     */     //   1450	137	23	y1	F
/*     */     //   1457	130	24	y2	F
/*     */     //   1464	123	25	z1	F
/*     */     //   1471	116	26	z2	F
/*     */     //   10	1584	0	this	Lcom/bulletphysics/linearmath/convexhull/HullLibrary;
/*     */     //   10	1584	1	svcount	I
/*     */     //   10	1584	2	svertices	Lcom/bulletphysics/util/ObjectArrayList;
/*     */     //   10	1584	3	stride	I
/*     */     //   10	1584	4	vcount	[I
/*     */     //   10	1584	5	vertices	Lcom/bulletphysics/util/ObjectArrayList;
/*     */     //   10	1584	6	normalepsilon	F
/*     */     //   10	1584	7	scale	Ljavax/vecmath/Vector3f;
/*     */     //   38	1556	8	recip	[F
/*     */     //   74	1520	9	bmin	[F
/*     */     //   97	1497	10	bmax	[F
/*     */     //   100	1494	11	vtx_ptr	Lcom/bulletphysics/util/ObjectArrayList;
/*     */     //   103	1491	12	vtx_idx	I
/*     */     //   215	1379	13	dx	F
/*     */     //   226	1368	14	dy	F
/*     */     //   237	1357	15	dz	F
/*     */     //   244	1350	16	center	Ljavax/vecmath/Vector3f;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   10	1584	2	svertices	Lcom/bulletphysics/util/ObjectArrayList<Ljavax/vecmath/Vector3f;>;
/*     */     //   10	1584	5	vertices	Lcom/bulletphysics/util/ObjectArrayList<Ljavax/vecmath/Vector3f;>;
/*     */     //   100	1494	11	vtx_ptr	Lcom/bulletphysics/util/ObjectArrayList<Ljavax/vecmath/Vector3f;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   5	1594	1594	finally
/*     */   }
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
/*     */   private static boolean hasvert(Int3 t, int v) {
/* 798 */     return (t.getCoord(0) == v || t.getCoord(1) == v || t.getCoord(2) == v);
/*     */   }
/*     */   
/*     */   private static Vector3f orth(Vector3f v, Vector3f out) {
/* 802 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f a = stack.get$javax$vecmath$Vector3f();
/* 803 */       a.set(0.0F, 0.0F, 1.0F);
/* 804 */       a.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0, a);
/*     */       
/* 806 */       Vector3f b = stack.get$javax$vecmath$Vector3f();
/* 807 */       b.set(0.0F, 1.0F, 0.0F);
/* 808 */       b.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0, b);
/*     */       
/* 810 */       if (a.length() > b.length()) {
/* 811 */         SYNTHETIC_LOCAL_VARIABLE_1.normalize(a);
/* 812 */         return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1;
/*     */       } 
/*     */       
/* 815 */       SYNTHETIC_LOCAL_VARIABLE_1.normalize(b);
/* 816 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   private static int maxdirfiltered(ObjectArrayList<Vector3f> p, int count, Vector3f dir, IntArrayList allow) {
/* 821 */     assert count != 0;
/* 822 */     int m = -1;
/* 823 */     for (int i = 0; i < count; i++) {
/* 824 */       if (allow.get(i) != 0 && (
/* 825 */         m == -1 || ((Vector3f)p.getQuick(i)).dot(dir) > ((Vector3f)p.getQuick(m)).dot(dir))) {
/* 826 */         m = i;
/*     */       }
/*     */     } 
/*     */     
/* 830 */     assert m != -1;
/* 831 */     return m;
/*     */   }
/*     */   
/*     */   private static int maxdirsterid(ObjectArrayList<Vector3f> p, int count, Vector3f dir, IntArrayList allow) {
/* 835 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 836 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 837 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 838 */       Vector3f u = stack.get$javax$vecmath$Vector3f();
/* 839 */       Vector3f v = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 841 */       int m = -1;
/* 842 */       while (m == -1) {
/* 843 */         m = maxdirfiltered((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_0, SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 844 */         if (SYNTHETIC_LOCAL_VARIABLE_3.get(m) == 3) {
/* 845 */           return m;
/*     */         }
/* 847 */         orth((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, u);
/* 848 */         v.cross(u, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 849 */         int ma = -1; float x;
/* 850 */         for (x = 0.0F; x <= 360.0F; x += 45.0F) {
/* 851 */           float s = (float)Math.sin((0.017453292F * x));
/* 852 */           float c = (float)Math.cos((0.017453292F * x));
/*     */           
/* 854 */           tmp1.scale(s, (Tuple3f)u);
/* 855 */           tmp2.scale(c, (Tuple3f)v);
/* 856 */           tmp.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 857 */           tmp.scale(0.025F);
/* 858 */           tmp.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 859 */           int mb = maxdirfiltered((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_0, SYNTHETIC_LOCAL_VARIABLE_1, tmp, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 860 */           if (ma == m && mb == m) {
/* 861 */             SYNTHETIC_LOCAL_VARIABLE_3.set(m, 3);
/* 862 */             return m;
/*     */           } 
/* 864 */           if (ma != -1 && ma != mb) {
/* 865 */             int mc = ma; float xx;
/* 866 */             for (xx = x - 40.0F; xx <= x; xx += 5.0F) {
/* 867 */               s = (float)Math.sin((0.017453292F * xx));
/* 868 */               c = (float)Math.cos((0.017453292F * xx));
/*     */               
/* 870 */               tmp1.scale(s, (Tuple3f)u);
/* 871 */               tmp2.scale(c, (Tuple3f)v);
/* 872 */               tmp.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 873 */               tmp.scale(0.025F);
/* 874 */               tmp.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */               
/* 876 */               int md = maxdirfiltered((ObjectArrayList<Vector3f>)SYNTHETIC_LOCAL_VARIABLE_0, SYNTHETIC_LOCAL_VARIABLE_1, tmp, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_3);
/* 877 */               if (mc == m && md == m) {
/* 878 */                 SYNTHETIC_LOCAL_VARIABLE_3.set(m, 3);
/* 879 */                 return m;
/*     */               } 
/* 881 */               mc = md;
/*     */             } 
/*     */           } 
/* 884 */           ma = mb;
/*     */         } 
/* 886 */         SYNTHETIC_LOCAL_VARIABLE_3.set(m, 0);
/* 887 */         m = -1;
/*     */       } 
/*     */       assert false;
/* 890 */       return m; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private static Vector3f triNormal(Vector3f v0, Vector3f v1, Vector3f v2, Vector3f out) {
/* 894 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 895 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */ 
/*     */       
/* 899 */       tmp1.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/* 900 */       tmp2.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 901 */       Vector3f cp = stack.get$javax$vecmath$Vector3f();
/* 902 */       cp.cross(tmp1, tmp2);
/* 903 */       float m = cp.length();
/* 904 */       if (m == 0.0F) {
/* 905 */         SYNTHETIC_LOCAL_VARIABLE_3.set(1.0F, 0.0F, 0.0F);
/* 906 */         return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3;
/*     */       } 
/* 908 */       SYNTHETIC_LOCAL_VARIABLE_3.scale(1.0F / m, (Tuple3f)cp);
/* 909 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private static boolean above(ObjectArrayList<Vector3f> vertices, Int3 t, Vector3f p, float epsilon) {
/* 913 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f n = triNormal((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0.getQuick(SYNTHETIC_LOCAL_VARIABLE_1.getCoord(0)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_0.getQuick(SYNTHETIC_LOCAL_VARIABLE_1.getCoord(1)), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_0.getQuick(SYNTHETIC_LOCAL_VARIABLE_1.getCoord(2)), stack.get$javax$vecmath$Vector3f());
/* 914 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 915 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0.getQuick(SYNTHETIC_LOCAL_VARIABLE_1.getCoord(0)));
/* 916 */       return (n.dot(tmp) > SYNTHETIC_LOCAL_VARIABLE_3); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private static void releaseHull(PHullResult result) {
/* 920 */     if (result.indices.size() != 0) {
/* 921 */       result.indices.clear();
/*     */     }
/*     */     
/* 924 */     result.vcount = 0;
/* 925 */     result.indexCount = 0;
/* 926 */     result.vertices = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addPoint(int[] vcount, ObjectArrayList<Vector3f> p, float x, float y, float z) {
/* 931 */     Vector3f dest = (Vector3f)p.getQuick(vcount[0]);
/* 932 */     dest.x = x;
/* 933 */     dest.y = y;
/* 934 */     dest.z = z;
/* 935 */     vcount[0] = vcount[0] + 1;
/*     */   }
/*     */   
/*     */   private static float getDist(float px, float py, float pz, Vector3f p2) {
/* 939 */     float dx = px - p2.x;
/* 940 */     float dy = py - p2.y;
/* 941 */     float dz = pz - p2.z;
/*     */     
/* 943 */     return dx * dx + dy * dy + dz * dz;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\convexhull\HullLibrary.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */