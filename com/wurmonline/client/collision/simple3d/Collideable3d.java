/*    */ package com.wurmonline.client.collision.simple3d;
/*    */ 
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Collideable3d
/*    */ {
/*    */   private long belongsToWurmId;
/*    */   
/*    */   public enum Type
/*    */   {
/* 14 */     Line, Sphere, AABB, OBB, Capsule;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean wasStuck = false;
/*    */ 
/*    */ 
/*    */   
/*    */   public Collideable3d(long wurmId) {
/* 24 */     this.belongsToWurmId = wurmId;
/*    */   }
/*    */ 
/*    */   
/*    */   abstract Vector3f collide(BoundingSphere3d paramBoundingSphere3d, Vector3f paramVector3f1, Vector3f paramVector3f2);
/*    */   
/*    */   public abstract CollisionResult intersects(BoundingSphere3d paramBoundingSphere3d);
/*    */   
/*    */   public abstract Type getType();
/*    */   
/*    */   public enum CollisionResult
/*    */   {
/* 36 */     NONE, INSIDE, INTERSECTS;
/*    */   }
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
/*    */   final boolean wasStuck() {
/* 53 */     return this.wasStuck;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final void setWasStuck(boolean aWasStuck) {
/* 61 */     this.wasStuck = aWasStuck;
/*    */   }
/*    */ 
/*    */   
/*    */   final void setBelongsTo(long wurmId) {
/* 66 */     this.belongsToWurmId = wurmId;
/*    */   }
/*    */ 
/*    */   
/*    */   final long getWurmId() {
/* 71 */     return this.belongsToWurmId;
/*    */   }
/*    */   
/*    */   public abstract Vector3f getCollisionVector();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\Collideable3d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */