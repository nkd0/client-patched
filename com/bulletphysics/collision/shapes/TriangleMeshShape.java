/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.AabbUtil2;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Matrix3f;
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
/*     */ public abstract class TriangleMeshShape
/*     */   extends ConcaveShape
/*     */ {
/*  42 */   protected final Vector3f localAabbMin = new Vector3f();
/*  43 */   protected final Vector3f localAabbMax = new Vector3f();
/*     */ 
/*     */   
/*     */   protected StridingMeshInterface meshInterface;
/*     */ 
/*     */ 
/*     */   
/*     */   protected TriangleMeshShape(StridingMeshInterface meshInterface) {
/*  51 */     this.meshInterface = meshInterface;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertex(Vector3f vec, Vector3f out) {
/*  58 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  60 */       Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/*  62 */       Transform ident = stack.get$com$bulletphysics$linearmath$Transform();
/*  63 */       ident.setIdentity();
/*     */       
/*  65 */       SupportVertexCallback supportCallback = new SupportVertexCallback((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, ident);
/*     */       
/*  67 */       Vector3f aabbMax = stack.get$javax$vecmath$Vector3f();
/*  68 */       aabbMax.set(1.0E30F, 1.0E30F, 1.0E30F);
/*  69 */       tmp.negate((Tuple3f)aabbMax);
/*     */       
/*  71 */       processAllTriangles(supportCallback, tmp, aabbMax);
/*     */       
/*  73 */       supportCallback.getSupportVertexLocal((Vector3f)object);
/*     */       
/*  75 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec, Vector3f out) {
/*     */     assert false;
/*  80 */     return localGetSupportingVertex(vec, out);
/*     */   }
/*     */   
/*     */   public void recalcLocalAabb() {
/*  84 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); for (int i = 0; i < 3; i++) {
/*  85 */         Vector3f vec = stack.get$javax$vecmath$Vector3f();
/*  86 */         vec.set(0.0F, 0.0F, 0.0F);
/*  87 */         VectorUtil.setCoord(vec, i, 1.0F);
/*  88 */         Vector3f tmp = localGetSupportingVertex(vec, stack.get$javax$vecmath$Vector3f());
/*  89 */         VectorUtil.setCoord(this.localAabbMax, i, VectorUtil.getCoord(tmp, i) + this.collisionMargin);
/*  90 */         VectorUtil.setCoord(vec, i, -1.0F);
/*  91 */         localGetSupportingVertex(vec, tmp);
/*  92 */         VectorUtil.setCoord(this.localAabbMin, i, VectorUtil.getCoord(tmp, i) - this.collisionMargin);
/*     */       }  return; }
/*  94 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void getAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax) {
/*  98 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 100 */       Vector3f localHalfExtents = stack.get$javax$vecmath$Vector3f();
/* 101 */       localHalfExtents.sub((Tuple3f)this.localAabbMax, (Tuple3f)this.localAabbMin);
/* 102 */       localHalfExtents.scale(0.5F);
/*     */       
/* 104 */       Vector3f localCenter = stack.get$javax$vecmath$Vector3f();
/* 105 */       localCenter.add((Tuple3f)this.localAabbMax, (Tuple3f)this.localAabbMin);
/* 106 */       localCenter.scale(0.5F);
/*     */       
/* 108 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/* 109 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 111 */       Vector3f center = stack.get$javax$vecmath$Vector3f(localCenter);
/* 112 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(center);
/*     */       
/* 114 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 115 */       abs_b.getRow(0, tmp);
/* 116 */       extent.x = tmp.dot(localHalfExtents);
/* 117 */       abs_b.getRow(1, tmp);
/* 118 */       extent.y = tmp.dot(localHalfExtents);
/* 119 */       abs_b.getRow(2, tmp);
/* 120 */       extent.z = tmp.dot(localHalfExtents);
/*     */       
/* 122 */       Vector3f margin = stack.get$javax$vecmath$Vector3f();
/* 123 */       margin.set(getMargin(), getMargin(), getMargin());
/* 124 */       extent.add((Tuple3f)margin);
/*     */       
/* 126 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)center, (Tuple3f)extent);
/* 127 */       SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 128 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/* 132 */     FilteredCallback filterCallback = new FilteredCallback(callback, aabbMin, aabbMax);
/*     */     
/* 134 */     this.meshInterface.internalProcessAllTriangles(filterCallback, aabbMin, aabbMax);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/*     */     assert false;
/* 141 */     inertia.set(0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 147 */     this.meshInterface.setScaling(scaling);
/* 148 */     recalcLocalAabb();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 153 */     return this.meshInterface.getScaling(out);
/*     */   }
/*     */   
/*     */   public StridingMeshInterface getMeshInterface() {
/* 157 */     return this.meshInterface;
/*     */   }
/*     */   
/*     */   public Vector3f getLocalAabbMin(Vector3f out) {
/* 161 */     out.set((Tuple3f)this.localAabbMin);
/* 162 */     return out;
/*     */   }
/*     */   
/*     */   public Vector3f getLocalAabbMax(Vector3f out) {
/* 166 */     out.set((Tuple3f)this.localAabbMax);
/* 167 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 172 */     return "TRIANGLEMESH";
/*     */   }
/*     */   
/*     */   private class SupportVertexCallback
/*     */     extends TriangleCallback
/*     */   {
/* 178 */     private final Vector3f supportVertexLocal = new Vector3f(0.0F, 0.0F, 0.0F);
/* 179 */     public final Transform worldTrans = new Transform();
/* 180 */     public float maxDot = -1.0E30F;
/* 181 */     public final Vector3f supportVecLocal = new Vector3f();
/*     */     
/*     */     public SupportVertexCallback(Vector3f supportVecWorld, Transform trans) {
/* 184 */       this.worldTrans.set(trans);
/* 185 */       MatrixUtil.transposeTransform(this.supportVecLocal, supportVecWorld, this.worldTrans.basis);
/*     */     }
/*     */     
/*     */     public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/* 189 */       for (int i = 0; i < 3; i++) {
/* 190 */         float dot = this.supportVecLocal.dot(triangle[i]);
/* 191 */         if (dot > this.maxDot) {
/* 192 */           this.maxDot = dot;
/* 193 */           this.supportVertexLocal.set((Tuple3f)triangle[i]);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public Vector3f getSupportVertexWorldSpace(Vector3f out) {
/* 199 */       out.set((Tuple3f)this.supportVertexLocal);
/* 200 */       this.worldTrans.transform(out);
/* 201 */       return out;
/*     */     }
/*     */     
/*     */     public Vector3f getSupportVertexLocal(Vector3f out) {
/* 205 */       out.set((Tuple3f)this.supportVertexLocal);
/* 206 */       return out;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FilteredCallback extends InternalTriangleIndexCallback {
/*     */     public TriangleCallback callback;
/* 212 */     public final Vector3f aabbMin = new Vector3f();
/* 213 */     public final Vector3f aabbMax = new Vector3f();
/*     */     
/*     */     public FilteredCallback(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/* 216 */       this.callback = callback;
/* 217 */       this.aabbMin.set((Tuple3f)aabbMin);
/* 218 */       this.aabbMax.set((Tuple3f)aabbMax);
/*     */     }
/*     */     
/*     */     public void internalProcessTriangleIndex(Vector3f[] triangle, int partId, int triangleIndex) {
/* 222 */       if (AabbUtil2.testTriangleAgainstAabb2(triangle, this.aabbMin, this.aabbMax))
/*     */       {
/* 224 */         this.callback.processTriangle(triangle, partId, triangleIndex);
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\TriangleMeshShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */