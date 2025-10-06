/*    */ package com.bulletphysics.collision.narrowphase;
/*    */ 
/*    */ import com.bulletphysics.linearmath.IDebugDraw;
/*    */ import com.bulletphysics.linearmath.Transform;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class DiscreteCollisionDetectorInterface
/*    */ {
/*    */   public static abstract class Result
/*    */   {
/*    */     public abstract void setShapeIdentifiers(int param1Int1, int param1Int2, int param1Int3, int param1Int4);
/*    */     
/*    */     public abstract void addContactPoint(Vector3f param1Vector3f1, Vector3f param1Vector3f2, float param1Float);
/*    */   }
/*    */   
/*    */   public static class ClosestPointInput
/*    */   {
/* 50 */     public final Transform transformA = new Transform();
/* 51 */     public final Transform transformB = new Transform();
/*    */     
/*    */     public float maximumDistanceSquared;
/*    */     
/*    */     public ClosestPointInput() {
/* 56 */       init();
/*    */     }
/*    */     
/*    */     public void init() {
/* 60 */       this.maximumDistanceSquared = Float.MAX_VALUE;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void getClosestPoints(ClosestPointInput input, Result output, IDebugDraw debugDraw) {
/* 69 */     getClosestPoints(input, output, debugDraw, false);
/*    */   }
/*    */   
/*    */   public abstract void getClosestPoints(ClosestPointInput paramClosestPointInput, Result paramResult, IDebugDraw paramIDebugDraw, boolean paramBoolean);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\DiscreteCollisionDetectorInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */