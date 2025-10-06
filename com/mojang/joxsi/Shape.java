/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_Shape;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Shape
/*    */ {
/*    */   public float[] vertexBuffer;
/*    */   public float[] normalBuffer;
/*    */   public float[] colorBuffer;
/* 12 */   public float[][] texCoordBuffer = new float[64][];
/*    */   
/*    */   public Shape(SI_Shape si_shape) {
/* 15 */     for (int i = 0; i < si_shape.nbShapeArrays; i++) {
/* 16 */       SI_Shape.ShapeArray shapearray = si_shape.shapeArrays[i];
/* 17 */       if (shapearray.elements.equals("POSITION")) {
/* 18 */         this.vertexBuffer = shapearray.values;
/* 19 */       } else if (shapearray.elements.equals("NORMAL")) {
/* 20 */         this.normalBuffer = shapearray.values;
/* 21 */       } else if (shapearray.elements.equals("COLOR")) {
/* 22 */         this.colorBuffer = shapearray.values;
/* 23 */       } else if (shapearray.elements.startsWith("TEX_COORD_UV")) {
/* 24 */         int i_0_ = 0;
/* 25 */         if (shapearray.elements.length() > "TEX_COORD_UV".length())
/* 26 */           i_0_ = Integer.parseInt(shapearray.elements.substring(
/* 27 */                 "TEX_COORD_UV".length())); 
/* 28 */         if (i_0_ >= 64)
/* 29 */           i_0_ = 0; 
/* 30 */         this.texCoordBuffer[i_0_] = shapearray.values;
/*    */       } else {
/* 32 */         System.out.println("Unknown shape element type: " + 
/* 33 */             shapearray.elements);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Shape.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */