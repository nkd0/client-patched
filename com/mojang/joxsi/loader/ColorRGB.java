/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorRGB
/*    */ {
/*    */   public float r;
/*    */   public float g;
/*    */   public float b;
/*    */   
/*    */   public ColorRGB(float f, float f_0_, float f_1_) {
/* 14 */     this.r = f;
/* 15 */     this.g = f_0_;
/* 16 */     this.b = f_1_;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ColorRGB(Iterator iterator) {
/* 22 */     this(((Float)iterator.next()).floatValue(), ((Float)iterator.next()).floatValue(), ((Float)iterator.next()).floatValue());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\ColorRGB.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */