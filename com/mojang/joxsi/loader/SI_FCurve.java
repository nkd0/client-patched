/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ public class SI_FCurve
/*    */   extends Template {
/*    */   public String objectName;
/*    */   public String fcurve;
/*    */   public String interpolation;
/*    */   public int nbFcurves;
/*    */   public int nbKeyValues;
/*    */   public int nbKeys;
/*    */   public FCurve[] fcurves;
/*    */   
/*    */   public class FCurve implements Serializable {
/*    */     public FCurve(SI_FCurve this$0) {
/* 18 */       this.this$0 = this$0;
/*    */     }
/*    */     public float[] frames;
/*    */     public float[][] keyValues;
/*    */     final SI_FCurve this$0; }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 25 */     Iterator iterator = rawtemplate.values.iterator();
/* 26 */     this.objectName = iterator.next();
/* 27 */     this.fcurve = ((String)iterator.next()).intern();
/* 28 */     this.interpolation = iterator.next();
/* 29 */     this.nbFcurves = ((Integer)iterator.next()).intValue();
/* 30 */     this.nbKeyValues = ((Integer)iterator.next()).intValue();
/* 31 */     this.nbKeys = ((Integer)iterator.next()).intValue();
/* 32 */     this.fcurves = new FCurve[this.nbFcurves];
/* 33 */     for (int i = 0; i < this.nbFcurves; i++) {
/* 34 */       this.fcurves[i] = new FCurve(this);
/* 35 */       (this.fcurves[i]).frames = new float[this.nbKeys];
/* 36 */       (this.fcurves[i]).keyValues = new float[this.nbKeys][this.nbKeyValues];
/* 37 */       for (int i_0_ = 0; i_0_ < this.nbKeys; i_0_++) {
/* 38 */         (this.fcurves[i]).frames[i_0_] = (
/* 39 */           (Float)iterator.next()).floatValue();
/* 40 */         for (int i_1_ = 0; i_1_ < this.nbKeyValues; i_1_++)
/* 41 */           (this.fcurves[i]).keyValues[i_0_][i_1_] = (
/* 42 */             (Float)iterator.next()).floatValue(); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_FCurve.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */