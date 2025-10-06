/*    */ package com.bulletphysics.collision.broadphase;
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
/*    */ public class DbvtProxy
/*    */   extends BroadphaseProxy
/*    */ {
/* 34 */   public final DbvtAabbMm aabb = new DbvtAabbMm();
/*    */   public Dbvt.Node leaf;
/* 36 */   public final DbvtProxy[] links = new DbvtProxy[2];
/*    */   public int stage;
/*    */   
/*    */   public DbvtProxy(Object userPtr, short collisionFilterGroup, short collisionFilterMask) {
/* 40 */     super(userPtr, collisionFilterGroup, collisionFilterMask);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\DbvtProxy.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */