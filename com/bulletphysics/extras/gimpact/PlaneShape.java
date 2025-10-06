/*    */ package com.bulletphysics.extras.gimpact;
/*    */ 
/*    */ import com.bulletphysics.;
/*    */ import com.bulletphysics.collision.shapes.StaticPlaneShape;
/*    */ import com.bulletphysics.linearmath.Transform;
/*    */ import com.bulletphysics.linearmath.VectorUtil;
/*    */ import javax.vecmath.Tuple3f;
/*    */ import javax.vecmath.Vector3f;
/*    */ import javax.vecmath.Vector4f;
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
/*    */ class PlaneShape
/*    */ {
/*    */   public static void get_plane_equation(StaticPlaneShape shape, Vector4f equation) {
/* 44 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 45 */       SYNTHETIC_LOCAL_VARIABLE_1.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0.getPlaneNormal(tmp));
/* 46 */       ((Vector4f)SYNTHETIC_LOCAL_VARIABLE_1).w = SYNTHETIC_LOCAL_VARIABLE_0.getPlaneConstant(); return; }
/* 47 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   } public static void get_plane_equation_transformed(StaticPlaneShape shape, Transform trans, Vector4f equation) {
/* 50 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); get_plane_equation((StaticPlaneShape)SYNTHETIC_LOCAL_VARIABLE_0, (Vector4f)SYNTHETIC_LOCAL_VARIABLE_2);
/*    */       
/* 52 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*    */       
/* 54 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.getRow(0, tmp);
/* 55 */       float x = VectorUtil.dot3(tmp, (Vector4f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 56 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.getRow(1, tmp);
/* 57 */       float y = VectorUtil.dot3(tmp, (Vector4f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 58 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.getRow(2, tmp);
/* 59 */       float z = VectorUtil.dot3(tmp, (Vector4f)SYNTHETIC_LOCAL_VARIABLE_2);
/*    */       
/* 61 */       float w = VectorUtil.dot3(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin, (Vector4f)SYNTHETIC_LOCAL_VARIABLE_2) + ((Vector4f)SYNTHETIC_LOCAL_VARIABLE_2).w;
/*    */       
/* 63 */       SYNTHETIC_LOCAL_VARIABLE_2.set(x, y, z, w); return; }
/* 64 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\PlaneShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */