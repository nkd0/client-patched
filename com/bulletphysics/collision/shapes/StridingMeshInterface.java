/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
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
/*     */ public abstract class StridingMeshInterface
/*     */ {
/*  39 */   protected final Vector3f scaling = new Vector3f(1.0F, 1.0F, 1.0F);
/*     */   
/*     */   public void internalProcessAllTriangles(InternalTriangleIndexCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/*  42 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); int graphicssubparts = getNumSubParts();
/*  43 */       Vector3f[] triangle = { stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f() };
/*     */       
/*  45 */       Vector3f meshScaling = getScaling(stack.get$javax$vecmath$Vector3f());
/*     */       
/*  47 */       for (int part = 0; part < graphicssubparts; part++) {
/*  48 */         VertexData data = getLockedReadOnlyVertexIndexBase(part);
/*     */         
/*  50 */         for (int i = 0, cnt = data.getIndexCount() / 3; i < cnt; i++) {
/*  51 */           data.getTriangle(i * 3, meshScaling, triangle);
/*  52 */           SYNTHETIC_LOCAL_VARIABLE_1.internalProcessTriangleIndex(triangle, part, i);
/*     */         } 
/*     */         
/*  55 */         unLockReadOnlyVertexBase(part);
/*     */       }  return; }
/*  57 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*  60 */   private static class AabbCalculationCallback extends InternalTriangleIndexCallback { public final Vector3f aabbMin = new Vector3f(1.0E30F, 1.0E30F, 1.0E30F);
/*  61 */     public final Vector3f aabbMax = new Vector3f(-1.0E30F, -1.0E30F, -1.0E30F);
/*     */     
/*     */     public void internalProcessTriangleIndex(Vector3f[] triangle, int partId, int triangleIndex) {
/*  64 */       VectorUtil.setMin(this.aabbMin, triangle[0]);
/*  65 */       VectorUtil.setMax(this.aabbMax, triangle[0]);
/*  66 */       VectorUtil.setMin(this.aabbMin, triangle[1]);
/*  67 */       VectorUtil.setMax(this.aabbMax, triangle[1]);
/*  68 */       VectorUtil.setMin(this.aabbMin, triangle[2]);
/*  69 */       VectorUtil.setMax(this.aabbMax, triangle[2]);
/*     */     }
/*     */     
/*     */     private AabbCalculationCallback() {} }
/*     */   
/*     */   public void calculateAabbBruteForce(Vector3f aabbMin, Vector3f aabbMax) {
/*  75 */     AabbCalculationCallback aabbCallback = new AabbCalculationCallback();
/*  76 */     aabbMin.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*  77 */     aabbMax.set(1.0E30F, 1.0E30F, 1.0E30F);
/*  78 */     internalProcessAllTriangles(aabbCallback, aabbMin, aabbMax);
/*     */     
/*  80 */     aabbMin.set((Tuple3f)aabbCallback.aabbMin);
/*  81 */     aabbMax.set((Tuple3f)aabbCallback.aabbMax);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract VertexData getLockedVertexIndexBase(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract VertexData getLockedReadOnlyVertexIndexBase(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void unLockVertexBase(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void unLockReadOnlyVertexBase(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract int getNumSubParts();
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void preallocateVertices(int paramInt);
/*     */ 
/*     */   
/*     */   public abstract void preallocateIndices(int paramInt);
/*     */ 
/*     */   
/*     */   public Vector3f getScaling(Vector3f out) {
/* 113 */     out.set((Tuple3f)this.scaling);
/* 114 */     return out;
/*     */   }
/*     */   
/*     */   public void setScaling(Vector3f scaling) {
/* 118 */     this.scaling.set((Tuple3f)scaling);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\StridingMeshInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */