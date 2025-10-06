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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ConvexCast
/*    */ {
/*    */   public abstract boolean calcTimeOfImpact(Transform paramTransform1, Transform paramTransform2, Transform paramTransform3, Transform paramTransform4, CastResult paramCastResult);
/*    */   
/*    */   public static class CastResult
/*    */   {
/* 49 */     public final Transform hitTransformA = new Transform();
/* 50 */     public final Transform hitTransformB = new Transform();
/*    */     
/* 52 */     public final Vector3f normal = new Vector3f();
/* 53 */     public final Vector3f hitPoint = new Vector3f();
/* 54 */     public float fraction = 1.0E30F;
/* 55 */     public float allowedPenetration = 0.0F;
/*    */     public IDebugDraw debugDrawer;
/*    */     
/*    */     public void debugDraw(float fraction) {}
/*    */     
/*    */     public void drawCoordSystem(Transform trans) {}
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\ConvexCast.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */