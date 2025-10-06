/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class Matrix4x4
/*    */   implements Serializable
/*    */ {
/* 10 */   public float[][] matrix = new float[4][4];
/*    */   
/*    */   public Matrix4x4(Iterator iterator) {
/* 13 */     for (int i = 0; i < 4; i++) {
/* 14 */       for (int i_0_ = 0; i_0_ < 4; i_0_++)
/* 15 */         this.matrix[i_0_][i] = ((Float)iterator.next()).floatValue(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\Matrix4x4.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */