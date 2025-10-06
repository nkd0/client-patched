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
/*    */ public class CollisionObject
/*    */ {
/*    */   private long id;
/*    */   private Object data;
/*    */   private Shape shape;
/* 16 */   private final Transform transform = new Transform();
/* 17 */   private final BoundingBox bbox = new BoundingBox();
/*    */ 
/*    */ 
/*    */   
/*    */   public CollisionObject(long id, Object data, Transform transform, Shape shape) {
/* 22 */     this.id = id;
/* 23 */     this.data = data;
/* 24 */     this.transform.set(transform);
/* 25 */     this.shape = shape;
/* 26 */     updateBoundingBox();
/*    */   }
/*    */ 
/*    */   
/*    */   public long getId() {
/* 31 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object getData() {
/* 37 */     return this.data;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape getShape() {
/* 42 */     return this.shape;
/*    */   }
/*    */ 
/*    */   
/*    */   public Transform getTransform(Transform out) {
/* 47 */     out.set(this.transform);
/* 48 */     return out;
/*    */   }
/*    */ 
/*    */   
/*    */   public BoundingBox getBoundingBox(BoundingBox out) {
/* 53 */     out.set(this.bbox);
/* 54 */     return out;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInside(BoundingBox bbox2) {
/* 59 */     return this.bbox.isInside(bbox2);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateBoundingBox() {
/* 64 */     this.shape.getBoundingBox(this.bbox);
/* 65 */     this.bbox.addMargin(0.01F);
/* 66 */     this.bbox.transform(this.transform);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float calcImpact(Shape otherShape, Transform tr, Vector3f velocity, Vector3f normalOut, ContactInfo info) {
/* 72 */     return this.shape.calcImpact(otherShape, this.transform, tr, velocity, normalOut, info);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\CollisionObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */