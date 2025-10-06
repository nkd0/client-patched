/*    */ package com.wurmonline.client.collision.simple;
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
/*    */ public abstract class Collideable
/*    */ {
/*    */   protected static final int MAX_OFFSET = 15;
/*    */   private long belongsToWurmId;
/*    */   private int heightOffset;
/*    */   private boolean wasStuck = false;
/*    */   
/*    */   public Collideable(long wurmId, int heightOffset) {
/* 24 */     this.belongsToWurmId = wurmId;
/* 25 */     this.heightOffset = heightOffset;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   abstract float getCollisionTime(BoundingSphere paramBoundingSphere, Vec paramVec1, Vec paramVec2);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   abstract void collide(BoundingSphere paramBoundingSphere);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean isInside(BoundingSphere paramBoundingSphere);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final boolean wasStuck() {
/* 55 */     return this.wasStuck;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final void setWasStuck(boolean aWasStuck) {
/* 63 */     this.wasStuck = aWasStuck;
/*    */   }
/*    */ 
/*    */   
/*    */   final void setBelongsTo(long wurmId) {
/* 68 */     this.belongsToWurmId = wurmId;
/*    */   }
/*    */ 
/*    */   
/*    */   final long getWurmId() {
/* 73 */     return this.belongsToWurmId;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getHeightOffset() {
/* 83 */     return this.heightOffset;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setHeightOffset(int newHeightOffset) {
/* 88 */     this.heightOffset = newHeightOffset;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\Collideable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */