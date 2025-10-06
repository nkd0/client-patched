/*     */ package com.mojang.joxsi;
/*     */ 
/*     */ import com.mojang.joxsi.loader.SI_FCurve;
/*     */ import com.mojang.joxsi.loader.SI_Transform;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Interpolator
/*     */ {
/*     */   public static final int INTERPOLATION_CONSTANT = 0;
/*     */   public static final int INTERPOLATION_LINEAR = 1;
/*     */   public static final int INTERPOLATION_HERMITE = 2;
/*     */   public static final int INTERPOLATION_CUBIC = 3;
/*     */   private static final int SCALING_X = 0;
/*     */   private static final int SCALING_Y = 1;
/*     */   private static final int SCALING_Z = 2;
/*     */   private static final int TRANSLATION_X = 3;
/*     */   private static final int TRANSLATION_Y = 4;
/*     */   private static final int TRANSLATION_Z = 5;
/*     */   private static final int ROTATION_X = 6;
/*     */   private static final int ROTATION_Y = 7;
/*     */   private static final int ROTATION_Z = 8;
/*  23 */   private int interpolation = 1;
/*     */   private int target;
/*     */   private Model model;
/*     */   private SI_FCurve curve;
/*     */   private boolean loop;
/*     */   
/*     */   public Interpolator(SI_FCurve si_fcurve, Model model, boolean bool) {
/*  30 */     this(si_fcurve.fcurve, si_fcurve, model, bool);
/*     */   }
/*     */ 
/*     */   
/*     */   public Interpolator(String string, SI_FCurve si_fcurve, Model model, boolean bool) {
/*  35 */     this.loop = bool;
/*  36 */     this.curve = si_fcurve;
/*  37 */     this.model = model;
/*  38 */     if (string.equals("SCALING-X")) {
/*  39 */       this.target = 0;
/*  40 */     } else if (string.equals("SCALING-Y")) {
/*  41 */       this.target = 1;
/*  42 */     } else if (string.equals("SCALING-Z")) {
/*  43 */       this.target = 2;
/*  44 */     } else if (string.equals("TRANSLATION-X")) {
/*  45 */       this.target = 3;
/*  46 */     } else if (string.equals("TRANSLATION-Y")) {
/*  47 */       this.target = 4;
/*  48 */     } else if (string.equals("TRANSLATION-Z")) {
/*  49 */       this.target = 5;
/*  50 */     } else if (string.equals("ROTATION-X")) {
/*  51 */       this.target = 6;
/*  52 */     } else if (string.equals("ROTATION-Y")) {
/*  53 */       this.target = 7;
/*  54 */     } else if (string.equals("ROTATION-Z")) {
/*  55 */       this.target = 8;
/*  56 */     } else if (string.equals("sclx")) {
/*  57 */       this.target = 0;
/*  58 */     } else if (string.equals("scly")) {
/*  59 */       this.target = 1;
/*  60 */     } else if (string.equals("sclz")) {
/*  61 */       this.target = 2;
/*  62 */     } else if (string.equals("posx")) {
/*  63 */       this.target = 3;
/*  64 */     } else if (string.equals("posy")) {
/*  65 */       this.target = 4;
/*  66 */     } else if (string.equals("posz")) {
/*  67 */       this.target = 5;
/*  68 */     } else if (string.equals("rotx")) {
/*  69 */       this.target = 6;
/*  70 */     } else if (string.equals("roty")) {
/*  71 */       this.target = 7;
/*  72 */     } else if (string.equals("rotz")) {
/*  73 */       this.target = 8;
/*     */     } else {
/*  75 */       throw new IllegalArgumentException("I have no idea how to animate " + 
/*  76 */           si_fcurve.fcurve + "!");
/*  77 */     }  if (si_fcurve.interpolation.equals("CONSTANT")) {
/*  78 */       this.interpolation = 0;
/*  79 */     } else if (si_fcurve.interpolation.equals("HERMITE")) {
/*  80 */       this.interpolation = 2;
/*  81 */     } else if (si_fcurve.interpolation.equals("CUBIC")) {
/*  82 */       this.interpolation = 3;
/*     */     } else {
/*  84 */       this.interpolation = 1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private float cubic(float f, float f_0_, float f_1_, float f_2_, float f_3_, float f_4_, float f_5_, float f_6_, float f_7_) {
/*  90 */     float f_8_ = f_0_ + (f_2_ - f_0_) * f_7_;
/*  91 */     float f_9_ = f_2_ + (f_4_ - f_2_) * f_7_;
/*  92 */     float f_10_ = f_4_ + (f_6_ - f_4_) * f_7_;
/*  93 */     float f_11_ = f_8_ + (f_9_ - f_8_) * f_7_;
/*  94 */     float f_12_ = f_9_ + (f_10_ - f_9_) * f_7_;
/*  95 */     float f_13_ = f_11_ + (f_12_ - f_11_) * f_7_;
/*  96 */     return f_13_;
/*     */   }
/*     */ 
/*     */   
/*     */   private float hermite(float f, float f_14_, float f_15_, float f_16_, float f_17_) {
/* 101 */     float f_18_ = 
/* 102 */       2.0F * f_17_ * f_17_ * f_17_ - 3.0F * f_17_ * f_17_ + 1.0F;
/* 103 */     float f_19_ = f_17_ * f_17_ * f_17_ - 2.0F * f_17_ * f_17_ + f_17_;
/* 104 */     float f_20_ = -2.0F * f_17_ * f_17_ * f_17_ + 3.0F * f_17_ * f_17_;
/* 105 */     float f_21_ = f_17_ * f_17_ * f_17_ - f_17_ * f_17_;
/* 106 */     return f_18_ * f + f_19_ * f_15_ + f_20_ * f_14_ + f_21_ * f_16_;
/*     */   }
/*     */   
/*     */   public void setInterpolation(int i) {
/* 110 */     if (i < 0 || i > 3)
/* 111 */       throw new IllegalArgumentException("Bad interpolation type"); 
/* 112 */     this.interpolation = i;
/*     */   }
/*     */   
/*     */   public void apply(float f) {
/* 116 */     SI_Transform si_transform = this.model.animated;
/* 117 */     SI_FCurve.FCurve fcurve = this.curve.fcurves[0];
/* 118 */     if (fcurve.frames.length != 0) {
/*     */       float f_22_;
/* 120 */       if (f <= fcurve.frames[0]) {
/* 121 */         f_22_ = fcurve.keyValues[0][0];
/*     */       } else {
/*     */         float f_28_, f_29_; int i;
/* 124 */         for (i = 0; i < fcurve.frames.length && f > fcurve.frames[i];) {
/* 125 */           i++;
/*     */         }
/*     */         
/* 128 */         float f_23_ = fcurve.keyValues[i - 1][0];
/* 129 */         float f_24_ = 0.0F;
/* 130 */         float f_25_ = fcurve.frames[i - 1];
/* 131 */         float f_26_ = 0.0F;
/* 132 */         if (i < fcurve.frames.length && i < fcurve.keyValues.length) {
/* 133 */           f_24_ = fcurve.keyValues[i][0];
/* 134 */           f_26_ = fcurve.frames[i];
/* 135 */         } else if (this.loop) {
/* 136 */           f_24_ = fcurve.keyValues[0][0];
/* 137 */           f_26_ = fcurve.frames[0];
/* 138 */           i = 1;
/*     */         } 
/* 140 */         float f_27_ = (f - f_25_) / (f_26_ - f_25_);
/* 141 */         switch (this.interpolation) {
/*     */           case 0:
/* 143 */             f_22_ = f_23_;
/*     */             break;
/*     */           case 2:
/* 146 */             f_28_ = fcurve.keyValues[i - 1][1];
/* 147 */             f_29_ = fcurve.keyValues[i - 1][2];
/* 148 */             f_22_ = hermite(f_23_, f_24_, f_28_, f_29_, f_27_);
/*     */             break;
/*     */           
/*     */           case 1:
/*     */           case 3:
/* 153 */             f_22_ = f_23_ + (f_24_ - f_23_) * f_27_;
/*     */             break;
/*     */           default:
/* 156 */             f_22_ = f_23_; break;
/*     */         } 
/*     */       } 
/* 159 */       switch (this.target) {
/*     */         case 0:
/* 161 */           si_transform.scalX = f_22_;
/*     */           return;
/*     */         case 1:
/* 164 */           si_transform.scalY = f_22_;
/*     */           return;
/*     */         case 2:
/* 167 */           si_transform.scalZ = f_22_;
/*     */           return;
/*     */         case 3:
/* 170 */           si_transform.transX = f_22_;
/*     */           return;
/*     */         case 4:
/* 173 */           si_transform.transY = f_22_;
/*     */           return;
/*     */         case 5:
/* 176 */           si_transform.transZ = f_22_;
/*     */           return;
/*     */         case 6:
/* 179 */           si_transform.rotX = f_22_;
/*     */           return;
/*     */         case 7:
/* 182 */           si_transform.rotY = f_22_;
/*     */           return;
/*     */         case 8:
/* 185 */           si_transform.rotZ = f_22_;
/*     */           return;
/*     */       } 
/* 188 */       System.out.println("Huh?");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Interpolator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */