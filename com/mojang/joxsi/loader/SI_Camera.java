/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Camera
/*    */   extends Template
/*    */ {
/*    */   public float posx;
/*    */   public float posy;
/*    */   public float posz;
/*    */   public float intx;
/*    */   public float inty;
/*    */   public float intz;
/*    */   public float roll;
/*    */   public float fieldOfView;
/*    */   public float nearPlane;
/*    */   public float farPlane;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 21 */     Iterator iterator = rawtemplate.values.iterator();
/* 22 */     this.posx = ((Float)iterator.next()).floatValue();
/* 23 */     this.posy = ((Float)iterator.next()).floatValue();
/* 24 */     this.posz = ((Float)iterator.next()).floatValue();
/* 25 */     this.intx = ((Float)iterator.next()).floatValue();
/* 26 */     this.inty = ((Float)iterator.next()).floatValue();
/* 27 */     this.intz = ((Float)iterator.next()).floatValue();
/* 28 */     this.roll = ((Float)iterator.next()).floatValue();
/* 29 */     this.fieldOfView = ((Float)iterator.next()).floatValue();
/* 30 */     this.nearPlane = ((Float)iterator.next()).floatValue();
/* 31 */     this.farPlane = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Camera.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */