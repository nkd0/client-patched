/*    */ package com.bulletphysics.collision.shapes;
/*    */ 
/*    */ import com.bulletphysics.;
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
/*    */ public class CylinderShapeX
/*    */   extends CylinderShape
/*    */ {
/*    */   public CylinderShapeX(Vector3f halfExtents) {
/* 37 */     super(halfExtents, false);
/* 38 */     this.upAxis = 0;
/* 39 */     recalcLocalAabb();
/*    */   }
/*    */ 
/*    */   
/*    */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec, Vector3f out) {
/* 44 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); return cylinderLocalSupportX(getHalfExtentsWithoutMargin(stack.get$javax$vecmath$Vector3f()), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   }
/*    */   
/*    */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 49 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); for (int i = 0; i < SYNTHETIC_LOCAL_VARIABLE_3; i++)
/* 50 */         cylinderLocalSupportX(getHalfExtentsWithoutMargin(stack.get$javax$vecmath$Vector3f()), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1[i], (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2[i]);  return; }
/*    */     finally
/* 52 */     { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   }
/*    */   public float getRadius() {
/* 56 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); return (getHalfExtentsWithMargin(stack.get$javax$vecmath$Vector3f())).y; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   }
/*    */   
/*    */   public String getName() {
/* 61 */     return "CylinderX";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CylinderShapeX.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */