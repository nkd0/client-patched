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
/*    */ public class WheelInfoConstructionInfo
/*    */ {
/* 34 */   public final Vector3f chassisConnectionCS = new Vector3f();
/* 35 */   public final Vector3f wheelDirectionCS = new Vector3f();
/* 36 */   public final Vector3f wheelAxleCS = new Vector3f();
/*    */   public float suspensionRestLength;
/*    */   public float maxSuspensionTravelCm;
/*    */   public float wheelRadius;
/*    */   public float suspensionStiffness;
/*    */   public float wheelsDampingCompression;
/*    */   public float wheelsDampingRelaxation;
/*    */   public float frictionSlip;
/*    */   public boolean bIsFrontWheel;
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\vehicle\WheelInfoConstructionInfo.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */