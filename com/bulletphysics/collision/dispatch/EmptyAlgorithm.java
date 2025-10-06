/*    */ package com.bulletphysics.collision.dispatch;
/*    */ 
/*    */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*    */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*    */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*    */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*    */ import com.bulletphysics.util.ObjectArrayList;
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
/*    */ public class EmptyAlgorithm
/*    */   extends CollisionAlgorithm
/*    */ {
/* 40 */   private static final EmptyAlgorithm INSTANCE = new EmptyAlgorithm();
/*    */ 
/*    */ 
/*    */   
/*    */   public void destroy() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {}
/*    */ 
/*    */   
/*    */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 52 */     return 1.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {}
/*    */ 
/*    */   
/*    */   public static class CreateFunc
/*    */     extends CollisionAlgorithmCreateFunc
/*    */   {
/*    */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 64 */       return EmptyAlgorithm.INSTANCE;
/*    */     }
/*    */     
/*    */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {}
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\EmptyAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */