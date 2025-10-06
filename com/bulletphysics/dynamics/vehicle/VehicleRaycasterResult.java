/*    */ package com.bulletphysics.dynamics.vehicle;
/*    */ 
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
/*    */ public class VehicleRaycasterResult
/*    */ {
/* 35 */   public final Vector3f hitPointInWorld = new Vector3f();
/* 36 */   public final Vector3f hitNormalInWorld = new Vector3f();
/* 37 */   public float distFraction = -1.0F;
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\vehicle\VehicleRaycasterResult.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */