/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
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
/*     */ public abstract class ConvexInternalShape
/*     */   extends ConvexShape
/*     */ {
/*  41 */   protected final Vector3f localScaling = new Vector3f(1.0F, 1.0F, 1.0F);
/*  42 */   protected final Vector3f implicitShapeDimensions = new Vector3f();
/*  43 */   protected float collisionMargin = 0.04F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  50 */     getAabbSlow(t, aabbMin, aabbMax);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabbSlow(Transform trans, Vector3f minAabb, Vector3f maxAabb) {
/*  55 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); float margin = getMargin();
/*  56 */       Vector3f vec = stack.get$javax$vecmath$Vector3f();
/*  57 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  58 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  60 */       for (int i = 0; i < 3; i++) {
/*     */         
/*  62 */         vec.set(0.0F, 0.0F, 0.0F);
/*  63 */         VectorUtil.setCoord(vec, i, 1.0F);
/*     */         
/*  65 */         MatrixUtil.transposeTransform(tmp1, vec, ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/*  66 */         localGetSupportingVertex(tmp1, tmp2);
/*     */         
/*  68 */         SYNTHETIC_LOCAL_VARIABLE_1.transform(tmp2);
/*     */         
/*  70 */         VectorUtil.setCoord((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, i, VectorUtil.getCoord(tmp2, i) + margin);
/*     */         
/*  72 */         VectorUtil.setCoord(vec, i, -1.0F);
/*     */         
/*  74 */         MatrixUtil.transposeTransform(tmp1, vec, ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/*  75 */         localGetSupportingVertex(tmp1, tmp2);
/*  76 */         SYNTHETIC_LOCAL_VARIABLE_1.transform(tmp2);
/*     */         
/*  78 */         VectorUtil.setCoord((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, i, VectorUtil.getCoord(tmp2, i) - margin);
/*     */       }  return; }
/*  80 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public Vector3f localGetSupportingVertex(Vector3f vec, Vector3f out) {
/*  84 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f supVertex = localGetSupportingVertexWithoutMargin((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/*  86 */       if (getMargin() != 0.0F) {
/*  87 */         Vector3f vecnorm = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  88 */         if (vecnorm.lengthSquared() < 1.4210855E-14F) {
/*  89 */           vecnorm.set(-1.0F, -1.0F, -1.0F);
/*     */         }
/*  91 */         vecnorm.normalize();
/*  92 */         supVertex.scaleAdd(getMargin(), (Tuple3f)vecnorm, (Tuple3f)supVertex);
/*     */       } 
/*  94 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void setLocalScaling(Vector3f scaling) {
/*  98 */     this.localScaling.absolute((Tuple3f)scaling);
/*     */   }
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 102 */     out.set((Tuple3f)this.localScaling);
/* 103 */     return out;
/*     */   }
/*     */   
/*     */   public float getMargin() {
/* 107 */     return this.collisionMargin;
/*     */   }
/*     */   
/*     */   public void setMargin(float margin) {
/* 111 */     this.collisionMargin = margin;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumPreferredPenetrationDirections() {
/* 116 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getPreferredPenetrationDirection(int index, Vector3f penetrationVector) {
/* 121 */     throw new InternalError();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\ConvexInternalShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */