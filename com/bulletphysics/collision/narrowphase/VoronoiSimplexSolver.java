/*     */ package com.bulletphysics.collision.narrowphase;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.ObjectPool;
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
/*     */ public class VoronoiSimplexSolver
/*     */   extends SimplexSolverInterface
/*     */ {
/*  42 */   protected final ObjectPool<SubSimplexClosestResult> subsimplexResultsPool = ObjectPool.get(SubSimplexClosestResult.class);
/*     */   
/*     */   private static final int VORONOI_SIMPLEX_MAX_VERTS = 5;
/*     */   
/*     */   private static final int VERTA = 0;
/*     */   
/*     */   private static final int VERTB = 1;
/*     */   
/*     */   private static final int VERTC = 2;
/*     */   private static final int VERTD = 3;
/*     */   public int numVertices;
/*  53 */   public final Vector3f[] simplexVectorW = new Vector3f[5];
/*  54 */   public final Vector3f[] simplexPointsP = new Vector3f[5];
/*  55 */   public final Vector3f[] simplexPointsQ = new Vector3f[5];
/*     */   
/*  57 */   public final Vector3f cachedP1 = new Vector3f();
/*  58 */   public final Vector3f cachedP2 = new Vector3f();
/*  59 */   public final Vector3f cachedV = new Vector3f();
/*  60 */   public final Vector3f lastW = new Vector3f();
/*     */   
/*     */   public boolean cachedValidClosest;
/*  63 */   public final SubSimplexClosestResult cachedBC = new SubSimplexClosestResult();
/*     */   
/*     */   public boolean needsUpdate;
/*     */   
/*     */   public VoronoiSimplexSolver() {
/*  68 */     for (int i = 0; i < 5; i++) {
/*  69 */       this.simplexVectorW[i] = new Vector3f();
/*  70 */       this.simplexPointsP[i] = new Vector3f();
/*  71 */       this.simplexPointsQ[i] = new Vector3f();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeVertex(int index) {
/*  76 */     assert this.numVertices > 0;
/*  77 */     this.numVertices--;
/*  78 */     this.simplexVectorW[index].set((Tuple3f)this.simplexVectorW[this.numVertices]);
/*  79 */     this.simplexPointsP[index].set((Tuple3f)this.simplexPointsP[this.numVertices]);
/*  80 */     this.simplexPointsQ[index].set((Tuple3f)this.simplexPointsQ[this.numVertices]);
/*     */   }
/*     */   
/*     */   public void reduceVertices(UsageBitfield usedVerts) {
/*  84 */     if (numVertices() >= 4 && !usedVerts.usedVertexD) {
/*  85 */       removeVertex(3);
/*     */     }
/*  87 */     if (numVertices() >= 3 && !usedVerts.usedVertexC) {
/*  88 */       removeVertex(2);
/*     */     }
/*  90 */     if (numVertices() >= 2 && !usedVerts.usedVertexB) {
/*  91 */       removeVertex(1);
/*     */     }
/*  93 */     if (numVertices() >= 1 && !usedVerts.usedVertexA) {
/*  94 */       removeVertex(0);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean updateClosestVectorAndPoints() {
/*  99 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); if (this.needsUpdate)
/*     */       { Vector3f tmp, tmp1, from, tmp2, to, tmp3, nearest, p, tmp4, vector3f2, a, vector3f1, diff, b, vector3f3, v, c, vector3f4; float t; Vector3f vector3f5, d; boolean hasSeperation;
/* 101 */         this.cachedBC.reset();
/*     */         
/* 103 */         this.needsUpdate = false;
/*     */         
/* 105 */         switch (numVertices())
/*     */         
/*     */         { case 0:
/* 108 */             this.cachedValidClosest = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 273 */             return this.cachedValidClosest;case 1: this.cachedP1.set((Tuple3f)this.simplexPointsP[0]); this.cachedP2.set((Tuple3f)this.simplexPointsQ[0]); this.cachedV.sub((Tuple3f)this.cachedP1, (Tuple3f)this.cachedP2); this.cachedBC.reset(); this.cachedBC.setBarycentricCoordinates(1.0F, 0.0F, 0.0F, 0.0F); this.cachedValidClosest = this.cachedBC.isValid(); return this.cachedValidClosest;case 2: tmp = stack.get$javax$vecmath$Vector3f(); from = this.simplexVectorW[0]; to = this.simplexVectorW[1]; nearest = stack.get$javax$vecmath$Vector3f(); vector3f2 = stack.get$javax$vecmath$Vector3f(); vector3f2.set(0.0F, 0.0F, 0.0F); diff = stack.get$javax$vecmath$Vector3f(); diff.sub((Tuple3f)vector3f2, (Tuple3f)from); v = stack.get$javax$vecmath$Vector3f(); v.sub((Tuple3f)to, (Tuple3f)from); t = v.dot(diff); if (t > 0.0F) { float dotVV = v.dot(v); if (t < dotVV) { t /= dotVV; tmp.scale(t, (Tuple3f)v); diff.sub((Tuple3f)tmp); this.cachedBC.usedVertices.usedVertexA = true; this.cachedBC.usedVertices.usedVertexB = true; } else { t = 1.0F; diff.sub((Tuple3f)v); this.cachedBC.usedVertices.usedVertexB = true; }  } else { t = 0.0F; this.cachedBC.usedVertices.usedVertexA = true; }  this.cachedBC.setBarycentricCoordinates(1.0F - t, t, 0.0F, 0.0F); tmp.scale(t, (Tuple3f)v); nearest.add((Tuple3f)from, (Tuple3f)tmp); tmp.sub((Tuple3f)this.simplexPointsP[1], (Tuple3f)this.simplexPointsP[0]); tmp.scale(t); this.cachedP1.add((Tuple3f)this.simplexPointsP[0], (Tuple3f)tmp); tmp.sub((Tuple3f)this.simplexPointsQ[1], (Tuple3f)this.simplexPointsQ[0]); tmp.scale(t); this.cachedP2.add((Tuple3f)this.simplexPointsQ[0], (Tuple3f)tmp); this.cachedV.sub((Tuple3f)this.cachedP1, (Tuple3f)this.cachedP2); reduceVertices(this.cachedBC.usedVertices); this.cachedValidClosest = this.cachedBC.isValid(); return this.cachedValidClosest;case 3: tmp1 = stack.get$javax$vecmath$Vector3f(); tmp2 = stack.get$javax$vecmath$Vector3f(); tmp3 = stack.get$javax$vecmath$Vector3f(); p = stack.get$javax$vecmath$Vector3f(); p.set(0.0F, 0.0F, 0.0F); a = this.simplexVectorW[0]; b = this.simplexVectorW[1]; c = this.simplexVectorW[2]; closestPtPointTriangle(p, a, b, c, this.cachedBC); tmp1.scale(this.cachedBC.barycentricCoords[0], (Tuple3f)this.simplexPointsP[0]); tmp2.scale(this.cachedBC.barycentricCoords[1], (Tuple3f)this.simplexPointsP[1]); tmp3.scale(this.cachedBC.barycentricCoords[2], (Tuple3f)this.simplexPointsP[2]); VectorUtil.add(this.cachedP1, tmp1, tmp2, tmp3); tmp1.scale(this.cachedBC.barycentricCoords[0], (Tuple3f)this.simplexPointsQ[0]); tmp2.scale(this.cachedBC.barycentricCoords[1], (Tuple3f)this.simplexPointsQ[1]); tmp3.scale(this.cachedBC.barycentricCoords[2], (Tuple3f)this.simplexPointsQ[2]); VectorUtil.add(this.cachedP2, tmp1, tmp2, tmp3); this.cachedV.sub((Tuple3f)this.cachedP1, (Tuple3f)this.cachedP2); reduceVertices(this.cachedBC.usedVertices); this.cachedValidClosest = this.cachedBC.isValid(); return this.cachedValidClosest;case 4: tmp1 = stack.get$javax$vecmath$Vector3f(); tmp2 = stack.get$javax$vecmath$Vector3f(); tmp3 = stack.get$javax$vecmath$Vector3f(); tmp4 = stack.get$javax$vecmath$Vector3f(); vector3f1 = stack.get$javax$vecmath$Vector3f(); vector3f1.set(0.0F, 0.0F, 0.0F); vector3f3 = this.simplexVectorW[0]; vector3f4 = this.simplexVectorW[1]; vector3f5 = this.simplexVectorW[2]; d = this.simplexVectorW[3]; hasSeperation = closestPtPointTetrahedron(vector3f1, vector3f3, vector3f4, vector3f5, d, this.cachedBC); if (hasSeperation) { tmp1.scale(this.cachedBC.barycentricCoords[0], (Tuple3f)this.simplexPointsP[0]); tmp2.scale(this.cachedBC.barycentricCoords[1], (Tuple3f)this.simplexPointsP[1]); tmp3.scale(this.cachedBC.barycentricCoords[2], (Tuple3f)this.simplexPointsP[2]); tmp4.scale(this.cachedBC.barycentricCoords[3], (Tuple3f)this.simplexPointsP[3]); VectorUtil.add(this.cachedP1, tmp1, tmp2, tmp3, tmp4); tmp1.scale(this.cachedBC.barycentricCoords[0], (Tuple3f)this.simplexPointsQ[0]); tmp2.scale(this.cachedBC.barycentricCoords[1], (Tuple3f)this.simplexPointsQ[1]); tmp3.scale(this.cachedBC.barycentricCoords[2], (Tuple3f)this.simplexPointsQ[2]); tmp4.scale(this.cachedBC.barycentricCoords[3], (Tuple3f)this.simplexPointsQ[3]); VectorUtil.add(this.cachedP2, tmp1, tmp2, tmp3, tmp4); this.cachedV.sub((Tuple3f)this.cachedP1, (Tuple3f)this.cachedP2); reduceVertices(this.cachedBC.usedVertices); } else { if (this.cachedBC.degenerate) { this.cachedValidClosest = false; } else { this.cachedValidClosest = true; this.cachedV.set(0.0F, 0.0F, 0.0F); }  return this.cachedValidClosest; }  this.cachedValidClosest = this.cachedBC.isValid(); return this.cachedValidClosest; }  this.cachedValidClosest = false; }  return this.cachedValidClosest; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean closestPtPointTriangle(Vector3f p, Vector3f a, Vector3f b, Vector3f c, SubSimplexClosestResult result) {
/* 278 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.reset();
/*     */ 
/*     */       
/* 281 */       Vector3f ab = stack.get$javax$vecmath$Vector3f();
/* 282 */       ab.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 284 */       Vector3f ac = stack.get$javax$vecmath$Vector3f();
/* 285 */       ac.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 287 */       Vector3f ap = stack.get$javax$vecmath$Vector3f();
/* 288 */       ap.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 290 */       float d1 = ab.dot(ap);
/* 291 */       float d2 = ac.dot(ap);
/*     */       
/* 293 */       if (d1 <= 0.0F && d2 <= 0.0F) {
/*     */         
/* 295 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 296 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexA = true;
/* 297 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(1.0F, 0.0F, 0.0F, 0.0F);
/* 298 */         return true;
/*     */       } 
/*     */ 
/*     */       
/* 302 */       Vector3f bp = stack.get$javax$vecmath$Vector3f();
/* 303 */       bp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 305 */       float d3 = ab.dot(bp);
/* 306 */       float d4 = ac.dot(bp);
/*     */       
/* 308 */       if (d3 >= 0.0F && d4 <= d3) {
/*     */         
/* 310 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 311 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexB = true;
/* 312 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(0.0F, 1.0F, 0.0F, 0.0F);
/*     */         
/* 314 */         return true;
/*     */       } 
/*     */ 
/*     */       
/* 318 */       float vc = d1 * d4 - d3 * d2;
/* 319 */       if (vc <= 0.0F && d1 >= 0.0F && d3 <= 0.0F) {
/* 320 */         float f = d1 / (d1 - d3);
/* 321 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.scaleAdd(f, (Tuple3f)ab, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 322 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexA = true;
/* 323 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexB = true;
/* 324 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(1.0F - f, f, 0.0F, 0.0F);
/* 325 */         return true;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 330 */       Vector3f cp = stack.get$javax$vecmath$Vector3f();
/* 331 */       cp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */       
/* 333 */       float d5 = ab.dot(cp);
/* 334 */       float d6 = ac.dot(cp);
/*     */       
/* 336 */       if (d6 >= 0.0F && d5 <= d6) {
/*     */         
/* 338 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/* 339 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexC = true;
/* 340 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(0.0F, 0.0F, 1.0F, 0.0F);
/* 341 */         return true;
/*     */       } 
/*     */ 
/*     */       
/* 345 */       float vb = d5 * d2 - d1 * d6;
/* 346 */       if (vb <= 0.0F && d2 >= 0.0F && d6 <= 0.0F) {
/* 347 */         float f = d2 / (d2 - d6);
/* 348 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.scaleAdd(f, (Tuple3f)ac, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 349 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexA = true;
/* 350 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexC = true;
/* 351 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(1.0F - f, 0.0F, f, 0.0F);
/* 352 */         return true;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 357 */       float va = d3 * d6 - d5 * d4;
/* 358 */       if (va <= 0.0F && d4 - d3 >= 0.0F && d5 - d6 >= 0.0F) {
/* 359 */         float f = (d4 - d3) / (d4 - d3 + d5 - d6);
/*     */         
/* 361 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 362 */         tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 363 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex.scaleAdd(f, (Tuple3f)tmp, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         
/* 365 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexB = true;
/* 366 */         ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexC = true;
/* 367 */         SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(0.0F, 1.0F - f, f, 0.0F);
/* 368 */         return true;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 373 */       float denom = 1.0F / (va + vb + vc);
/* 374 */       float v = vb * denom;
/* 375 */       float w = vc * denom;
/*     */       
/* 377 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 378 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 380 */       tmp1.scale(v, (Tuple3f)ab);
/* 381 */       tmp2.scale(w, (Tuple3f)ac);
/* 382 */       VectorUtil.add(((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).closestPointOnSimplex, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, tmp1, tmp2);
/* 383 */       ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexA = true;
/* 384 */       ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexB = true;
/* 385 */       ((SubSimplexClosestResult)SYNTHETIC_LOCAL_VARIABLE_5).usedVertices.usedVertexC = true;
/* 386 */       SYNTHETIC_LOCAL_VARIABLE_5.setBarycentricCoordinates(1.0F - v - w, v, w, 0.0F);
/*     */       
/* 388 */       return true; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int pointOutsideOfPlane(Vector3f p, Vector3f a, Vector3f b, Vector3f c, Vector3f d) {
/* 396 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 398 */       Vector3f normal = stack.get$javax$vecmath$Vector3f();
/* 399 */       normal.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 400 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 401 */       normal.cross(normal, tmp);
/*     */       
/* 403 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 404 */       float signp = tmp.dot(normal);
/*     */       
/* 406 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 407 */       float signd = tmp.dot(normal);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 416 */       if (signd * signd < 9.999999E-9F)
/*     */       {
/*     */         
/* 419 */         return -1;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 425 */       return (signp * signd < 0.0F) ? 1 : 0; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean closestPtPointTetrahedron(Vector3f p, Vector3f a, Vector3f b, Vector3f c, Vector3f d, SubSimplexClosestResult finalResult) {
/* 430 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); SubSimplexClosestResult tempResult = (SubSimplexClosestResult)this.subsimplexResultsPool.get();
/* 431 */       tempResult.reset();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     finally
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 589 */       stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 597 */     this.cachedValidClosest = false;
/* 598 */     this.numVertices = 0;
/* 599 */     this.needsUpdate = true;
/* 600 */     this.lastW.set(1.0E30F, 1.0E30F, 1.0E30F);
/* 601 */     this.cachedBC.reset();
/*     */   }
/*     */   
/*     */   public void addVertex(Vector3f w, Vector3f p, Vector3f q) {
/* 605 */     this.lastW.set((Tuple3f)w);
/* 606 */     this.needsUpdate = true;
/*     */     
/* 608 */     this.simplexVectorW[this.numVertices].set((Tuple3f)w);
/* 609 */     this.simplexPointsP[this.numVertices].set((Tuple3f)p);
/* 610 */     this.simplexPointsQ[this.numVertices].set((Tuple3f)q);
/*     */     
/* 612 */     this.numVertices++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean closest(Vector3f v) {
/* 619 */     boolean succes = updateClosestVectorAndPoints();
/* 620 */     v.set((Tuple3f)this.cachedV);
/* 621 */     return succes;
/*     */   }
/*     */   
/*     */   public float maxVertex() {
/* 625 */     int numverts = numVertices();
/* 626 */     float maxV = 0.0F;
/* 627 */     for (int i = 0; i < numverts; i++) {
/* 628 */       float curLen2 = this.simplexVectorW[i].lengthSquared();
/* 629 */       if (maxV < curLen2) {
/* 630 */         maxV = curLen2;
/*     */       }
/*     */     } 
/* 633 */     return maxV;
/*     */   }
/*     */   
/*     */   public boolean fullSimplex() {
/* 637 */     return (this.numVertices == 4);
/*     */   }
/*     */   
/*     */   public int getSimplex(Vector3f[] pBuf, Vector3f[] qBuf, Vector3f[] yBuf) {
/* 641 */     for (int i = 0; i < numVertices(); i++) {
/* 642 */       yBuf[i].set((Tuple3f)this.simplexVectorW[i]);
/* 643 */       pBuf[i].set((Tuple3f)this.simplexPointsP[i]);
/* 644 */       qBuf[i].set((Tuple3f)this.simplexPointsQ[i]);
/*     */     } 
/* 646 */     return numVertices();
/*     */   }
/*     */   
/*     */   public boolean inSimplex(Vector3f w) {
/* 650 */     boolean found = false;
/* 651 */     int numverts = numVertices();
/*     */ 
/*     */ 
/*     */     
/* 655 */     for (int i = 0; i < numverts; i++) {
/* 656 */       if (this.simplexVectorW[i].equals((Tuple3f)w)) {
/* 657 */         found = true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 662 */     if (w.equals((Tuple3f)this.lastW)) {
/* 663 */       return true;
/*     */     }
/*     */     
/* 666 */     return found;
/*     */   }
/*     */   
/*     */   public void backup_closest(Vector3f v) {
/* 670 */     v.set((Tuple3f)this.cachedV);
/*     */   }
/*     */   
/*     */   public boolean emptySimplex() {
/* 674 */     return (numVertices() == 0);
/*     */   }
/*     */   
/*     */   public void compute_points(Vector3f p1, Vector3f p2) {
/* 678 */     updateClosestVectorAndPoints();
/* 679 */     p1.set((Tuple3f)this.cachedP1);
/* 680 */     p2.set((Tuple3f)this.cachedP2);
/*     */   }
/*     */   
/*     */   public int numVertices() {
/* 684 */     return this.numVertices;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class UsageBitfield
/*     */   {
/*     */     public boolean usedVertexA;
/*     */     public boolean usedVertexB;
/*     */     public boolean usedVertexC;
/*     */     public boolean usedVertexD;
/*     */     
/*     */     public void reset() {
/* 696 */       this.usedVertexA = false;
/* 697 */       this.usedVertexB = false;
/* 698 */       this.usedVertexC = false;
/* 699 */       this.usedVertexD = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SubSimplexClosestResult {
/* 704 */     public final Vector3f closestPointOnSimplex = new Vector3f();
/*     */ 
/*     */ 
/*     */     
/* 708 */     public final VoronoiSimplexSolver.UsageBitfield usedVertices = new VoronoiSimplexSolver.UsageBitfield();
/* 709 */     public final float[] barycentricCoords = new float[4];
/*     */     public boolean degenerate;
/*     */     
/*     */     public void reset() {
/* 713 */       this.degenerate = false;
/* 714 */       setBarycentricCoordinates(0.0F, 0.0F, 0.0F, 0.0F);
/* 715 */       this.usedVertices.reset();
/*     */     }
/*     */     
/*     */     public boolean isValid() {
/* 719 */       boolean valid = (this.barycentricCoords[0] >= 0.0F && this.barycentricCoords[1] >= 0.0F && this.barycentricCoords[2] >= 0.0F && this.barycentricCoords[3] >= 0.0F);
/*     */ 
/*     */ 
/*     */       
/* 723 */       return valid;
/*     */     }
/*     */     
/*     */     public void setBarycentricCoordinates(float a, float b, float c, float d) {
/* 727 */       this.barycentricCoords[0] = a;
/* 728 */       this.barycentricCoords[1] = b;
/* 729 */       this.barycentricCoords[2] = c;
/* 730 */       this.barycentricCoords[3] = d;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\VoronoiSimplexSolver.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */