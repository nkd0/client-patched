/*     */ package com.bulletphysics.collision.narrowphase;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SubsimplexConvexCast
/*     */   extends ConvexCast
/*     */ {
/*     */   private static final int MAX_ITERATIONS = 32;
/*     */   private SimplexSolverInterface simplexSolver;
/*     */   private ConvexShape convexA;
/*     */   private ConvexShape convexB;
/*     */   
/*     */   public SubsimplexConvexCast(ConvexShape shapeA, ConvexShape shapeB, SimplexSolverInterface simplexSolver) {
/*  61 */     this.convexA = shapeA;
/*  62 */     this.convexB = shapeB;
/*  63 */     this.simplexSolver = simplexSolver;
/*     */   }
/*     */   
/*     */   public boolean calcTimeOfImpact(Transform fromA, Transform toA, Transform fromB, Transform toB, ConvexCast.CastResult result) {
/*  67 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  69 */       this.simplexSolver.reset();
/*     */       
/*  71 */       Vector3f linVelA = stack.get$javax$vecmath$Vector3f();
/*  72 */       Vector3f linVelB = stack.get$javax$vecmath$Vector3f();
/*  73 */       linVelA.sub((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/*  74 */       linVelB.sub((Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_4).origin, (Tuple3f)((Transform)SYNTHETIC_LOCAL_VARIABLE_3).origin);
/*     */       
/*  76 */       float lambda = 0.0F;
/*     */       
/*  78 */       Transform interpolatedTransA = stack.get$com$bulletphysics$linearmath$Transform((Transform)SYNTHETIC_LOCAL_VARIABLE_1);
/*  79 */       Transform interpolatedTransB = stack.get$com$bulletphysics$linearmath$Transform((Transform)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */ 
/*     */       
/*  82 */       Vector3f r = stack.get$javax$vecmath$Vector3f();
/*  83 */       r.sub((Tuple3f)linVelA, (Tuple3f)linVelB);
/*     */       
/*  85 */       Vector3f v = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  87 */       tmp.negate((Tuple3f)r);
/*  88 */       MatrixUtil.transposeTransform(tmp, tmp, ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/*  89 */       Vector3f supVertexA = this.convexA.localGetSupportingVertex(tmp, stack.get$javax$vecmath$Vector3f());
/*  90 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(supVertexA);
/*     */       
/*  92 */       MatrixUtil.transposeTransform(tmp, r, ((Transform)SYNTHETIC_LOCAL_VARIABLE_3).basis);
/*  93 */       Vector3f supVertexB = this.convexB.localGetSupportingVertex(tmp, stack.get$javax$vecmath$Vector3f());
/*  94 */       SYNTHETIC_LOCAL_VARIABLE_3.transform(supVertexB);
/*     */       
/*  96 */       v.sub((Tuple3f)supVertexA, (Tuple3f)supVertexB);
/*     */       
/*  98 */       int maxIter = 32;
/*     */       
/* 100 */       Vector3f n = stack.get$javax$vecmath$Vector3f();
/* 101 */       n.set(0.0F, 0.0F, 0.0F);
/* 102 */       boolean hasResult = false;
/* 103 */       Vector3f c = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 105 */       float lastLambda = lambda;
/*     */       
/* 107 */       float dist2 = v.lengthSquared();
/*     */ 
/*     */ 
/*     */       
/* 111 */       float epsilon = 1.0E-4F;
/*     */       
/* 113 */       Vector3f w = stack.get$javax$vecmath$Vector3f(), p = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/* 116 */       while (dist2 > epsilon && maxIter-- != 0) {
/* 117 */         tmp.negate((Tuple3f)v);
/* 118 */         MatrixUtil.transposeTransform(tmp, tmp, interpolatedTransA.basis);
/* 119 */         this.convexA.localGetSupportingVertex(tmp, supVertexA);
/* 120 */         interpolatedTransA.transform(supVertexA);
/*     */         
/* 122 */         MatrixUtil.transposeTransform(tmp, v, interpolatedTransB.basis);
/* 123 */         this.convexB.localGetSupportingVertex(tmp, supVertexB);
/* 124 */         interpolatedTransB.transform(supVertexB);
/*     */         
/* 126 */         w.sub((Tuple3f)supVertexA, (Tuple3f)supVertexB);
/*     */         
/* 128 */         float VdotW = v.dot(w);
/*     */         
/* 130 */         if (lambda > 1.0F) {
/* 131 */           return false;
/*     */         }
/*     */         
/* 134 */         if (VdotW > 0.0F) {
/* 135 */           float VdotR = v.dot(r);
/*     */           
/* 137 */           if (VdotR >= -1.4210855E-14F) {
/* 138 */             return false;
/*     */           }
/*     */           
/* 141 */           lambda -= VdotW / VdotR;
/*     */ 
/*     */ 
/*     */           
/* 145 */           VectorUtil.setInterpolate3(interpolatedTransA.origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin, lambda);
/* 146 */           VectorUtil.setInterpolate3(interpolatedTransB.origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_3).origin, ((Transform)SYNTHETIC_LOCAL_VARIABLE_4).origin, lambda);
/*     */ 
/*     */           
/* 149 */           w.sub((Tuple3f)supVertexA, (Tuple3f)supVertexB);
/* 150 */           lastLambda = lambda;
/* 151 */           n.set((Tuple3f)v);
/* 152 */           hasResult = true;
/*     */         } 
/*     */         
/* 155 */         this.simplexSolver.addVertex(w, supVertexA, supVertexB);
/* 156 */         if (this.simplexSolver.closest(v)) {
/* 157 */           dist2 = v.lengthSquared();
/* 158 */           hasResult = true;
/*     */ 
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */ 
/*     */         
/* 166 */         dist2 = 0.0F;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 175 */       ((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).fraction = lambda;
/* 176 */       if (n.lengthSquared() >= 1.4210855E-14F) {
/* 177 */         ((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).normal.normalize(n);
/*     */       } else {
/*     */         
/* 180 */         ((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).normal.set(0.0F, 0.0F, 0.0F);
/*     */       } 
/*     */ 
/*     */       
/* 184 */       if (((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).normal.dot(r) >= -((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).allowedPenetration) {
/* 185 */         return false;
/*     */       }
/* 187 */       Vector3f hitA = stack.get$javax$vecmath$Vector3f();
/* 188 */       Vector3f hitB = stack.get$javax$vecmath$Vector3f();
/* 189 */       this.simplexSolver.compute_points(hitA, hitB);
/* 190 */       ((ConvexCast.CastResult)SYNTHETIC_LOCAL_VARIABLE_5).hitPoint.set((Tuple3f)hitB);
/* 191 */       return true; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\SubsimplexConvexCast.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */