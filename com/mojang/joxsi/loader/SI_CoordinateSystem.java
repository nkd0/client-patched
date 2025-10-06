/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_CoordinateSystem
/*    */   extends Template
/*    */ {
/*    */   public static final int RIGHT = 0;
/*    */   public static final int LEFT = 1;
/*    */   public static final int UP = 2;
/*    */   public static final int DOWN = 3;
/*    */   public static final int IN = 4;
/*    */   public static final int OUT = 5;
/*    */   public static final int U_RIGHT = 0;
/*    */   public static final int U_LEFT = 1;
/*    */   public static final int V_DOWN = 0;
/*    */   public static final int V_UP = 1;
/*    */   public int handRotation;
/*    */   public int uAxis;
/*    */   public int vAxis;
/*    */   public int xAxis;
/*    */   public int yAxis;
/*    */   public int zAxis;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 27 */     Iterator iterator = rawtemplate.values.iterator();
/* 28 */     this.handRotation = ((Integer)iterator.next()).intValue();
/* 29 */     this.uAxis = ((Integer)iterator.next()).intValue();
/* 30 */     this.vAxis = ((Integer)iterator.next()).intValue();
/* 31 */     this.xAxis = ((Integer)iterator.next()).intValue();
/* 32 */     this.yAxis = ((Integer)iterator.next()).intValue();
/* 33 */     this.zAxis = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */   
/*    */   public void convertPos(float f, int i, float[] fs) {
/* 37 */     switch (i) {
/*    */       case 0:
/* 39 */         fs[0] = f;
/*    */         break;
/*    */       case 1:
/* 42 */         fs[0] = -f;
/*    */         break;
/*    */       case 2:
/* 45 */         fs[1] = f;
/*    */         break;
/*    */       case 3:
/* 48 */         fs[1] = -f;
/*    */         break;
/*    */       case 4:
/* 51 */         fs[2] = f;
/*    */         break;
/*    */       case 5:
/* 54 */         fs[2] = -f;
/*    */         break;
/*    */     } 
/*    */   }
/*    */   
/*    */   public float[] convertPos(float[] fs) {
/* 60 */     return fs;
/*    */   }
/*    */   
/*    */   public float[] convertAndNormalizePos(float[] fs) {
/* 64 */     float f = fs[0] * fs[0] + fs[1] * fs[1] + fs[2] * fs[2];
/* 65 */     if (f > 1.01D || f < 0.99D) {
/* 66 */       System.out.println("Normalizing normal with length " + f);
/* 67 */       f = 1.0F / (float)Math.sqrt(f);
/* 68 */       fs[0] = fs[0] * f;
/* 69 */       fs[1] = fs[1] * f;
/* 70 */       fs[2] = fs[2] * f;
/*    */     } 
/* 72 */     return fs;
/*    */   }
/*    */   
/*    */   public float[] convertTex(float[] fs) {
/* 76 */     if (this.uAxis == 1)
/* 77 */       fs[0] = -fs[0]; 
/* 78 */     if (this.vAxis == 1)
/* 79 */       fs[1] = -fs[1]; 
/* 80 */     return fs;
/*    */   }
/*    */   
/*    */   public void convert(SI_Transform si_transform) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_CoordinateSystem.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */