/*    */ package com.bulletphysics.collision.shapes;
/*    */ 
/*    */ import com.bulletphysics.;
/*    */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*    */ import com.bulletphysics.linearmath.Transform;
/*    */ import javax.vecmath.Tuple3f;
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SphereShape
/*    */   extends ConvexInternalShape
/*    */ {
/*    */   public SphereShape(float radius) {
/* 39 */     this.implicitShapeDimensions.x = radius;
/* 40 */     this.collisionMargin = radius;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec, Vector3f out) {
/* 45 */     out.set(0.0F, 0.0F, 0.0F);
/* 46 */     return out;
/*    */   }
/*    */ 
/*    */   
/*    */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 51 */     for (int i = 0; i < numVectors; i++) {
/* 52 */       supportVerticesOut[i].set(0.0F, 0.0F, 0.0F);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/* 58 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f center = ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin;
/* 59 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 60 */       extent.set(getMargin(), getMargin(), getMargin());
/* 61 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)center, (Tuple3f)extent);
/* 62 */       SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 63 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   }
/*    */   public BroadphaseNativeType getShapeType() {
/* 67 */     return BroadphaseNativeType.SPHERE_SHAPE_PROXYTYPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 72 */     float elem = 0.4F * mass * getMargin() * getMargin();
/* 73 */     inertia.set(elem, elem, elem);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 78 */     return "SPHERE";
/*    */   }
/*    */   
/*    */   public float getRadius() {
/* 82 */     return this.implicitShapeDimensions.x * this.localScaling.x;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setMargin(float margin) {
/* 87 */     super.setMargin(margin);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getMargin() {
/* 94 */     return getRadius();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\SphereShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */