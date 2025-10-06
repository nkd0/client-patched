/*    */ package com.bulletphysics.collision.shapes;
/*    */ 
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
/*    */ public abstract class ConcaveShape
/*    */   extends CollisionShape
/*    */ {
/* 35 */   protected float collisionMargin = 0.0F;
/*    */   
/*    */   public abstract void processAllTriangles(TriangleCallback paramTriangleCallback, Vector3f paramVector3f1, Vector3f paramVector3f2);
/*    */   
/*    */   public float getMargin() {
/* 40 */     return this.collisionMargin;
/*    */   }
/*    */   
/*    */   public void setMargin(float margin) {
/* 44 */     this.collisionMargin = margin;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\ConcaveShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */