/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScaledBvhTriangleMeshShape
/*     */   extends ConcaveShape
/*     */ {
/*  45 */   protected final Vector3f localScaling = new Vector3f();
/*     */   protected BvhTriangleMeshShape bvhTriMeshShape;
/*     */   
/*     */   public ScaledBvhTriangleMeshShape(BvhTriangleMeshShape childShape, Vector3f localScaling) {
/*  49 */     this.localScaling.set((Tuple3f)localScaling);
/*  50 */     this.bvhTriMeshShape = childShape;
/*     */   }
/*     */   
/*     */   public BvhTriangleMeshShape getChildShape() {
/*  54 */     return this.bvhTriMeshShape;
/*     */   }
/*     */ 
/*     */   
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/*  59 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); ScaledTriangleCallback scaledCallback = new ScaledTriangleCallback((TriangleCallback)SYNTHETIC_LOCAL_VARIABLE_1, this.localScaling);
/*     */       
/*  61 */       Vector3f invLocalScaling = stack.get$javax$vecmath$Vector3f();
/*  62 */       invLocalScaling.set(1.0F / this.localScaling.x, 1.0F / this.localScaling.y, 1.0F / this.localScaling.z);
/*     */       
/*  64 */       Vector3f scaledAabbMin = stack.get$javax$vecmath$Vector3f();
/*  65 */       Vector3f scaledAabbMax = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  68 */       scaledAabbMin.x = (this.localScaling.x >= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).x * invLocalScaling.x) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).x * invLocalScaling.x);
/*  69 */       scaledAabbMin.y = (this.localScaling.y >= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).y * invLocalScaling.y) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).y * invLocalScaling.y);
/*  70 */       scaledAabbMin.z = (this.localScaling.z >= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).z * invLocalScaling.z) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).z * invLocalScaling.z);
/*     */       
/*  72 */       scaledAabbMax.x = (this.localScaling.x <= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).x * invLocalScaling.x) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).x * invLocalScaling.x);
/*  73 */       scaledAabbMax.y = (this.localScaling.y <= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).y * invLocalScaling.y) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).y * invLocalScaling.y);
/*  74 */       scaledAabbMax.z = (this.localScaling.z <= 0.0F) ? (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).z * invLocalScaling.z) : (((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3).z * invLocalScaling.z);
/*     */       
/*  76 */       this.bvhTriMeshShape.processAllTriangles(scaledCallback, scaledAabbMin, scaledAabbMax); return; }
/*  77 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void getAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax) {
/*  81 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); Vector3f localAabbMin = this.bvhTriMeshShape.getLocalAabbMin(stack.get$javax$vecmath$Vector3f());
/*  82 */       Vector3f localAabbMax = this.bvhTriMeshShape.getLocalAabbMax(stack.get$javax$vecmath$Vector3f());
/*     */       
/*  84 */       Vector3f tmpLocalAabbMin = stack.get$javax$vecmath$Vector3f();
/*  85 */       Vector3f tmpLocalAabbMax = stack.get$javax$vecmath$Vector3f();
/*  86 */       VectorUtil.mul(tmpLocalAabbMin, localAabbMin, this.localScaling);
/*  87 */       VectorUtil.mul(tmpLocalAabbMax, localAabbMax, this.localScaling);
/*     */       
/*  89 */       localAabbMin.x = (this.localScaling.x >= 0.0F) ? tmpLocalAabbMin.x : tmpLocalAabbMax.x;
/*  90 */       localAabbMin.y = (this.localScaling.y >= 0.0F) ? tmpLocalAabbMin.y : tmpLocalAabbMax.y;
/*  91 */       localAabbMin.z = (this.localScaling.z >= 0.0F) ? tmpLocalAabbMin.z : tmpLocalAabbMax.z;
/*  92 */       localAabbMax.x = (this.localScaling.x <= 0.0F) ? tmpLocalAabbMin.x : tmpLocalAabbMax.x;
/*  93 */       localAabbMax.y = (this.localScaling.y <= 0.0F) ? tmpLocalAabbMin.y : tmpLocalAabbMax.y;
/*  94 */       localAabbMax.z = (this.localScaling.z <= 0.0F) ? tmpLocalAabbMin.z : tmpLocalAabbMax.z;
/*     */       
/*  96 */       Vector3f localHalfExtents = stack.get$javax$vecmath$Vector3f();
/*  97 */       localHalfExtents.sub((Tuple3f)localAabbMax, (Tuple3f)localAabbMin);
/*  98 */       localHalfExtents.scale(0.5F);
/*     */       
/* 100 */       float margin = this.bvhTriMeshShape.getMargin();
/* 101 */       localHalfExtents.x += margin;
/* 102 */       localHalfExtents.y += margin;
/* 103 */       localHalfExtents.z += margin;
/*     */       
/* 105 */       Vector3f localCenter = stack.get$javax$vecmath$Vector3f();
/* 106 */       localCenter.add((Tuple3f)localAabbMax, (Tuple3f)localAabbMin);
/* 107 */       localCenter.scale(0.5F);
/*     */       
/* 109 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/* 110 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 112 */       Vector3f center = stack.get$javax$vecmath$Vector3f(localCenter);
/* 113 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(center);
/*     */       
/* 115 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 116 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 117 */       abs_b.getRow(0, tmp);
/* 118 */       extent.x = tmp.dot(localHalfExtents);
/* 119 */       abs_b.getRow(1, tmp);
/* 120 */       extent.y = tmp.dot(localHalfExtents);
/* 121 */       abs_b.getRow(2, tmp);
/* 122 */       extent.z = tmp.dot(localHalfExtents);
/*     */       
/* 124 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)center, (Tuple3f)extent);
/* 125 */       SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 126 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */   public BroadphaseNativeType getShapeType() {
/* 130 */     return BroadphaseNativeType.SCALED_TRIANGLE_MESH_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 135 */     this.localScaling.set((Tuple3f)scaling);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 140 */     out.set((Tuple3f)this.localScaling);
/* 141 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {}
/*     */ 
/*     */   
/*     */   public String getName() {
/* 150 */     return "SCALEDBVHTRIANGLEMESH";
/*     */   }
/*     */   
/*     */   private static class ScaledTriangleCallback
/*     */     extends TriangleCallback
/*     */   {
/*     */     private TriangleCallback originalCallback;
/*     */     private Vector3f localScaling;
/* 158 */     private Vector3f[] newTriangle = new Vector3f[3];
/*     */     
/*     */     public ScaledTriangleCallback(TriangleCallback originalCallback, Vector3f localScaling) {
/* 161 */       this.originalCallback = originalCallback;
/* 162 */       this.localScaling = localScaling;
/*     */       
/* 164 */       for (int i = 0; i < this.newTriangle.length; i++) {
/* 165 */         this.newTriangle[i] = new Vector3f();
/*     */       }
/*     */     }
/*     */     
/*     */     public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/* 170 */       VectorUtil.mul(this.newTriangle[0], triangle[0], this.localScaling);
/* 171 */       VectorUtil.mul(this.newTriangle[1], triangle[1], this.localScaling);
/* 172 */       VectorUtil.mul(this.newTriangle[2], triangle[2], this.localScaling);
/* 173 */       this.originalCallback.processTriangle(this.newTriangle, partId, triangleIndex);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\ScaledBvhTriangleMeshShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */