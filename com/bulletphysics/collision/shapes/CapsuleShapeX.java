/*    */ package com.bulletphysics.collision.shapes;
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
/*    */ 
/*    */ public class CapsuleShapeX
/*    */   extends CapsuleShape
/*    */ {
/*    */   public CapsuleShapeX(float radius, float height) {
/* 37 */     this.upAxis = 0;
/* 38 */     this.implicitShapeDimensions.set(0.5F * height, radius, radius);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 43 */     return "CapsuleX";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CapsuleShapeX.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */