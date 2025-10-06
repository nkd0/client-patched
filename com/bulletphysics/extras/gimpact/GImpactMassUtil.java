/*    */ package com.bulletphysics.extras.gimpact;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ class GImpactMassUtil
/*    */ {
/*    */   public static Vector3f get_point_inertia(Vector3f point, float mass, Vector3f out) {
/* 39 */     float x2 = point.x * point.x;
/* 40 */     float y2 = point.y * point.y;
/* 41 */     float z2 = point.z * point.z;
/* 42 */     out.set(mass * (y2 + z2), mass * (x2 + z2), mass * (x2 + y2));
/* 43 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactMassUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */