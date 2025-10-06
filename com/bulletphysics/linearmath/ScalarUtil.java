/*    */ package com.bulletphysics.linearmath;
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
/*    */ public class ScalarUtil
/*    */ {
/*    */   public static float fsel(float a, float b, float c) {
/* 36 */     return (a >= 0.0F) ? b : c;
/*    */   }
/*    */   
/*    */   public static boolean fuzzyZero(float x) {
/* 40 */     return (Math.abs(x) < 1.1920929E-7F);
/*    */   }
/*    */   
/*    */   public static float atan2Fast(float y, float x) {
/* 44 */     float angle, coeff_1 = 0.7853982F;
/* 45 */     float coeff_2 = 3.0F * coeff_1;
/* 46 */     float abs_y = Math.abs(y);
/*    */     
/* 48 */     if (x >= 0.0F) {
/* 49 */       float r = (x - abs_y) / (x + abs_y);
/* 50 */       angle = coeff_1 - coeff_1 * r;
/*    */     } else {
/*    */       
/* 53 */       float r = (x + abs_y) / (abs_y - x);
/* 54 */       angle = coeff_2 - coeff_1 * r;
/*    */     } 
/* 56 */     return (y < 0.0F) ? -angle : angle;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\ScalarUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */