/*    */ package com.bulletphysics.extras.gimpact;
/*    */ 
/*    */ import com.bulletphysics.;
/*    */ import com.bulletphysics.linearmath.VectorUtil;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class Quantization
/*    */ {
/*    */   public static void bt_calc_quantization_parameters(Vector3f outMinBound, Vector3f outMaxBound, Vector3f bvhQuantization, Vector3f srcMinBound, Vector3f srcMaxBound, float quantizationMargin) {
/* 42 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f clampValue = stack.get$javax$vecmath$Vector3f();
/* 43 */       clampValue.set(SYNTHETIC_LOCAL_VARIABLE_5, SYNTHETIC_LOCAL_VARIABLE_5, SYNTHETIC_LOCAL_VARIABLE_5);
/* 44 */       SYNTHETIC_LOCAL_VARIABLE_0.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)clampValue);
/* 45 */       SYNTHETIC_LOCAL_VARIABLE_1.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4, (Tuple3f)clampValue);
/* 46 */       Vector3f aabbSize = stack.get$javax$vecmath$Vector3f();
/* 47 */       aabbSize.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/* 48 */       SYNTHETIC_LOCAL_VARIABLE_2.set(65535.0F, 65535.0F, 65535.0F);
/* 49 */       VectorUtil.div((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, aabbSize); return; }
/* 50 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   } public static void bt_quantize_clamp(short[] out, Vector3f point, Vector3f min_bound, Vector3f max_bound, Vector3f bvhQuantization) {
/* 53 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f clampedPoint = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 54 */       VectorUtil.setMax(clampedPoint, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 55 */       VectorUtil.setMin(clampedPoint, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*    */       
/* 57 */       Vector3f v = stack.get$javax$vecmath$Vector3f();
/* 58 */       v.sub((Tuple3f)clampedPoint, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 59 */       VectorUtil.mul(v, v, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*    */       
/* 61 */       SYNTHETIC_LOCAL_VARIABLE_0[0] = (short)(int)(v.x + 0.5F);
/* 62 */       SYNTHETIC_LOCAL_VARIABLE_0[1] = (short)(int)(v.y + 0.5F);
/* 63 */       SYNTHETIC_LOCAL_VARIABLE_0[2] = (short)(int)(v.z + 0.5F); return; }
/* 64 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   } public static Vector3f bt_unquantize(short[] vecIn, Vector3f offset, Vector3f bvhQuantization, Vector3f out) {
/* 67 */     out.set((vecIn[0] & 0xFFFF) / bvhQuantization.x, (vecIn[1] & 0xFFFF) / bvhQuantization.y, (vecIn[2] & 0xFFFF) / bvhQuantization.z);
/*    */ 
/*    */     
/* 70 */     out.add((Tuple3f)offset);
/* 71 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\Quantization.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */