/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_ShapeAnimation
/*    */   extends Template
/*    */ {
/*    */   public int nbShapes;
/*    */   public SI_Shape[] shapes;
/*    */   public SI_FCurve fcurve;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 14 */     Iterator iterator = rawtemplate.values.iterator();
/* 15 */     String string = iterator.next();
/* 16 */     this.nbShapes = ((Number)iterator.next()).intValue();
/* 17 */     this.shapes = new SI_Shape[this.nbShapes];
/* 18 */     for (int i = 0; i < this.nbShapes; i++)
/* 19 */       this.shapes[i] = (SI_Shape)iterator.next(); 
/* 20 */     this.fcurve = (SI_FCurve)iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_ShapeAnimation.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */