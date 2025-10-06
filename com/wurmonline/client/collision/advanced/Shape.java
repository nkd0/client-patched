/*    */ package com.wurmonline.client.collision.advanced;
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
/*    */ public abstract class Shape
/*    */ {
/*    */   public static final int TYPE_CONVEX_HULL = 0;
/*    */   public static final int TYPE_SPHERE = 1;
/*    */   public static final int TYPE_CAPSULE = 2;
/*    */   final int type;
/*    */   private int layer;
/*    */   
/*    */   Shape(int type, int layer) {
/* 21 */     this.type = type;
/* 22 */     this.layer = layer;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getType() {
/* 27 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLayer() {
/* 32 */     return this.layer;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setLayer(int layer) {
/* 37 */     this.layer = layer;
/*    */   }
/*    */   
/*    */   public abstract BoundingBox getBoundingBox(BoundingBox paramBoundingBox);
/*    */   
/*    */   public abstract float calcImpact(Shape paramShape, Transform paramTransform1, Transform paramTransform2, Vector3f paramVector3f1, Vector3f paramVector3f2, ContactInfo paramContactInfo);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\Shape.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */