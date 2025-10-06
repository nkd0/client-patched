/*    */ package com.bulletphysics.collision.broadphase;
/*    */ 
/*    */ import javax.vecmath.Tuple3f;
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
/*    */ class SimpleBroadphaseProxy
/*    */   extends BroadphaseProxy
/*    */ {
/* 34 */   protected final Vector3f min = new Vector3f();
/* 35 */   protected final Vector3f max = new Vector3f();
/*    */ 
/*    */   
/*    */   public SimpleBroadphaseProxy() {}
/*    */   
/*    */   public SimpleBroadphaseProxy(Vector3f minpt, Vector3f maxpt, BroadphaseNativeType shapeType, Object userPtr, short collisionFilterGroup, short collisionFilterMask, Object multiSapProxy) {
/* 41 */     super(userPtr, collisionFilterGroup, collisionFilterMask, multiSapProxy);
/* 42 */     this.min.set((Tuple3f)minpt);
/* 43 */     this.max.set((Tuple3f)maxpt);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\SimpleBroadphaseProxy.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */