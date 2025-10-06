/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ public class MinkowskiSumShape
/*     */   extends ConvexInternalShape
/*     */ {
/*  40 */   private final Transform transA = new Transform();
/*  41 */   private final Transform transB = new Transform();
/*     */   private ConvexShape shapeA;
/*     */   private ConvexShape shapeB;
/*     */   
/*     */   public MinkowskiSumShape(ConvexShape shapeA, ConvexShape shapeB) {
/*  46 */     this.shapeA = shapeA;
/*  47 */     this.shapeB = shapeB;
/*  48 */     this.transA.setIdentity();
/*  49 */     this.transB.setIdentity();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec, Vector3f out) {
/*  54 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  55 */       Vector3f supVertexA = stack.get$javax$vecmath$Vector3f();
/*  56 */       Vector3f supVertexB = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  59 */       tmp.negate((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  60 */       MatrixUtil.transposeTransform(tmp, tmp, this.transA.basis);
/*  61 */       this.shapeA.localGetSupportingVertexWithoutMargin(tmp, supVertexA);
/*  62 */       this.transA.transform(supVertexA);
/*     */ 
/*     */       
/*  65 */       MatrixUtil.transposeTransform(tmp, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, this.transB.basis);
/*  66 */       this.shapeB.localGetSupportingVertexWithoutMargin(tmp, supVertexB);
/*  67 */       this.transB.transform(supVertexB);
/*     */ 
/*     */       
/*  70 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)supVertexA, (Tuple3f)supVertexB);
/*  71 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/*  77 */     for (int i = 0; i < numVectors; i++) {
/*  78 */       localGetSupportingVertexWithoutMargin(vectors[i], supportVerticesOut[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  84 */     throw new UnsupportedOperationException("Not supported yet.");
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/*  89 */     return BroadphaseNativeType.MINKOWSKI_SUM_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/*     */     assert false;
/*  95 */     inertia.set(0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 100 */     return "MinkowskiSum";
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMargin() {
/* 105 */     return this.shapeA.getMargin() + this.shapeB.getMargin();
/*     */   }
/*     */   
/*     */   public void setTransformA(Transform transA) {
/* 109 */     this.transA.set(transA);
/*     */   }
/*     */   
/*     */   public void setTransformB(Transform transB) {
/* 113 */     this.transB.set(transB);
/*     */   }
/*     */   
/*     */   public void getTransformA(Transform dest) {
/* 117 */     dest.set(this.transA);
/*     */   }
/*     */   
/*     */   public void getTransformB(Transform dest) {
/* 121 */     dest.set(this.transB);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\MinkowskiSumShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */