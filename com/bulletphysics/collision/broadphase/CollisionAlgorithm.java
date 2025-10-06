/*    */ package com.bulletphysics.collision.broadphase;
/*    */ 
/*    */ import com.bulletphysics.collision.dispatch.CollisionAlgorithmCreateFunc;
/*    */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*    */ import com.bulletphysics.collision.dispatch.ManifoldResult;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class CollisionAlgorithm
/*    */ {
/*    */   private CollisionAlgorithmCreateFunc createFunc;
/*    */   protected Dispatcher dispatcher;
/*    */   
/*    */   public void init() {}
/*    */   
/*    */   public void init(CollisionAlgorithmConstructionInfo ci) {
/* 51 */     this.dispatcher = ci.dispatcher1;
/*    */   }
/*    */   
/*    */   public abstract void destroy();
/*    */   
/*    */   public abstract void processCollision(CollisionObject paramCollisionObject1, CollisionObject paramCollisionObject2, DispatcherInfo paramDispatcherInfo, ManifoldResult paramManifoldResult);
/*    */   
/*    */   public abstract float calculateTimeOfImpact(CollisionObject paramCollisionObject1, CollisionObject paramCollisionObject2, DispatcherInfo paramDispatcherInfo, ManifoldResult paramManifoldResult);
/*    */   
/*    */   public abstract void getAllContactManifolds(ObjectArrayList<PersistentManifold> paramObjectArrayList);
/*    */   
/*    */   public final void internalSetCreateFunc(CollisionAlgorithmCreateFunc func) {
/* 63 */     this.createFunc = func;
/*    */   }
/*    */   
/*    */   public final CollisionAlgorithmCreateFunc internalGetCreateFunc() {
/* 67 */     return this.createFunc;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\CollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */