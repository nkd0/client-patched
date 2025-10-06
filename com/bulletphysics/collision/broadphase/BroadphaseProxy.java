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
/*    */ public class BroadphaseProxy
/*    */ {
/*    */   public Object clientObject;
/*    */   public short collisionFilterGroup;
/*    */   public short collisionFilterMask;
/*    */   public Object multiSapParentProxy;
/*    */   public int uniqueId;
/*    */   
/*    */   public BroadphaseProxy() {}
/*    */   
/*    */   public BroadphaseProxy(Object userPtr, short collisionFilterGroup, short collisionFilterMask) {
/* 53 */     this(userPtr, collisionFilterGroup, collisionFilterMask, null);
/*    */   }
/*    */   
/*    */   public BroadphaseProxy(Object userPtr, short collisionFilterGroup, short collisionFilterMask, Object multiSapParentProxy) {
/* 57 */     this.clientObject = userPtr;
/* 58 */     this.collisionFilterGroup = collisionFilterGroup;
/* 59 */     this.collisionFilterMask = collisionFilterMask;
/* 60 */     this.multiSapParentProxy = multiSapParentProxy;
/*    */   }
/*    */   
/*    */   public int getUid() {
/* 64 */     return this.uniqueId;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\BroadphaseProxy.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */