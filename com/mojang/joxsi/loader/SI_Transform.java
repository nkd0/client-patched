/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SI_Transform
/*    */   extends Template
/*    */ {
/*    */   public float scalX;
/*    */   public float scalY;
/*    */   public float scalZ;
/*    */   public float rotX;
/*    */   public float rotY;
/*    */   public float rotZ;
/*    */   public float transX;
/*    */   public float transY;
/*    */   public float transZ;
/*    */   
/*    */   public SI_Transform() {}
/*    */   
/*    */   public SI_Transform(SI_Transform si_transform_0_) {
/* 24 */     set(si_transform_0_);
/*    */   }
/*    */   
/*    */   public void set(SI_Transform si_transform_1_) {
/* 28 */     this.scalX = si_transform_1_.scalX;
/* 29 */     this.scalY = si_transform_1_.scalY;
/* 30 */     this.scalZ = si_transform_1_.scalZ;
/* 31 */     this.rotX = si_transform_1_.rotX;
/* 32 */     this.rotY = si_transform_1_.rotY;
/* 33 */     this.rotZ = si_transform_1_.rotZ;
/* 34 */     this.transX = si_transform_1_.transX;
/* 35 */     this.transY = si_transform_1_.transY;
/* 36 */     this.transZ = si_transform_1_.transZ;
/*    */   }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 40 */     Iterator iterator = rawtemplate.values.iterator();
/* 41 */     this.scalX = ((Float)iterator.next()).floatValue();
/* 42 */     this.scalY = ((Float)iterator.next()).floatValue();
/* 43 */     this.scalZ = ((Float)iterator.next()).floatValue();
/* 44 */     this.rotX = ((Float)iterator.next()).floatValue();
/* 45 */     this.rotY = ((Float)iterator.next()).floatValue();
/* 46 */     this.rotZ = ((Float)iterator.next()).floatValue();
/* 47 */     this.transX = ((Float)iterator.next()).floatValue();
/* 48 */     this.transY = ((Float)iterator.next()).floatValue();
/* 49 */     this.transZ = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Transform.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */