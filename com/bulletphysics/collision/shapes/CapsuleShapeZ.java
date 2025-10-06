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
/*    */ public class CapsuleShapeZ
/*    */   extends CapsuleShape
/*    */ {
/*    */   public CapsuleShapeZ(float radius, float height) {
/* 37 */     this.upAxis = 2;
/* 38 */     this.implicitShapeDimensions.set(radius, radius, 0.5F * height);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 43 */     return "CapsuleZ";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CapsuleShapeZ.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */