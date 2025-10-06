/*    */ package com.bulletphysics.extras.gimpact;
/*    */ 
/*    */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*    */ import com.bulletphysics.collision.shapes.CollisionShape;
/*    */ import com.bulletphysics.collision.shapes.TriangleCallback;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ class GImpactTriangleCallback
/*    */   extends TriangleCallback
/*    */ {
/*    */   public GImpactCollisionAlgorithm algorithm;
/*    */   public CollisionObject body0;
/*    */   public CollisionObject body1;
/*    */   public GImpactShapeInterface gimpactshape0;
/*    */   public boolean swapped;
/*    */   public float margin;
/*    */   
/*    */   public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/* 48 */     TriangleShapeEx tri1 = new TriangleShapeEx(triangle[0], triangle[1], triangle[2]);
/* 49 */     tri1.setMargin(this.margin);
/* 50 */     if (this.swapped) {
/* 51 */       this.algorithm.setPart0(partId);
/* 52 */       this.algorithm.setFace0(triangleIndex);
/*    */     } else {
/*    */       
/* 55 */       this.algorithm.setPart1(partId);
/* 56 */       this.algorithm.setFace1(triangleIndex);
/*    */     } 
/* 58 */     this.algorithm.gimpact_vs_shape(this.body0, this.body1, this.gimpactshape0, (CollisionShape)tri1, this.swapped);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactTriangleCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */