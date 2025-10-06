/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorRGBA
/*    */ {
/*    */   public float r;
/*    */   public float g;
/*    */   public float b;
/*    */   public float a;
/*    */   
/*    */   public ColorRGBA(float f, float f_0_, float f_1_, float f_2_) {
/* 15 */     this.r = f;
/* 16 */     this.g = f_0_;
/* 17 */     this.b = f_1_;
/* 18 */     this.a = f_2_;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ColorRGBA(Iterator iterator) {
/* 25 */     this(((Float)iterator.next()).floatValue(), ((Float)iterator.next()).floatValue(), ((Float)iterator.next()).floatValue(), ((Float)iterator.next()).floatValue());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\ColorRGBA.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */