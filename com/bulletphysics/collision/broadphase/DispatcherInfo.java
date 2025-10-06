/*    */ package com.bulletphysics.collision.broadphase;
/*    */ 
/*    */ import com.bulletphysics.linearmath.IDebugDraw;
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
/*    */ public class DispatcherInfo
/*    */ {
/*    */   public float timeStep;
/*    */   public int stepCount;
/*    */   public DispatchFunc dispatchFunc;
/*    */   public float timeOfImpact;
/*    */   public boolean useContinuous;
/*    */   public IDebugDraw debugDraw;
/*    */   public boolean enableSatConvex;
/*    */   public boolean enableSPU = true;
/*    */   public boolean useEpa = true;
/* 44 */   public float allowedCcdPenetration = 0.04F;
/*    */ 
/*    */   
/*    */   public DispatcherInfo() {
/* 48 */     this.dispatchFunc = DispatchFunc.DISPATCH_DISCRETE;
/* 49 */     this.timeOfImpact = 1.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\DispatcherInfo.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */