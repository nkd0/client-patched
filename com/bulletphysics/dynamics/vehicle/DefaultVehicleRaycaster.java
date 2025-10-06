/*    */ package com.bulletphysics.dynamics.vehicle;
/*    */ 
/*    */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*    */ import com.bulletphysics.dynamics.DynamicsWorld;
/*    */ import com.bulletphysics.dynamics.RigidBody;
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
/*    */ 
/*    */ public class DefaultVehicleRaycaster
/*    */   extends VehicleRaycaster
/*    */ {
/*    */   protected DynamicsWorld dynamicsWorld;
/*    */   
/*    */   public DefaultVehicleRaycaster(DynamicsWorld world) {
/* 41 */     this.dynamicsWorld = world;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object castRay(Vector3f from, Vector3f to, VehicleRaycasterResult result) {
/* 47 */     CollisionWorld.ClosestRayResultCallback rayCallback = new CollisionWorld.ClosestRayResultCallback(from, to);
/*    */     
/* 49 */     this.dynamicsWorld.rayTest(from, to, (CollisionWorld.RayResultCallback)rayCallback);
/*    */     
/* 51 */     if (rayCallback.hasHit()) {
/* 52 */       RigidBody body = RigidBody.upcast(rayCallback.collisionObject);
/* 53 */       if (body != null && body.hasContactResponse()) {
/* 54 */         result.hitPointInWorld.set((Tuple3f)rayCallback.hitPointWorld);
/* 55 */         result.hitNormalInWorld.set((Tuple3f)rayCallback.hitNormalWorld);
/* 56 */         result.hitNormalInWorld.normalize();
/* 57 */         result.distFraction = rayCallback.closestHitFraction;
/* 58 */         return body;
/*    */       } 
/*    */     } 
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\vehicle\DefaultVehicleRaycaster.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */