/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_ImageFX
/*    */   extends Template
/*    */ {
/*    */   public float hue;
/*    */   public float gain;
/*    */   public float saturation;
/*    */   public float brightness;
/*    */   public float radius;
/*    */   public float amount;
/*    */   public int blurAlpha;
/*    */   public int type;
/*    */   public int scaleX;
/*    */   public int scaleY;
/*    */   public int horizontal;
/*    */   public int vertical;
/*    */   public int conversion;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 24 */     Iterator iterator = rawtemplate.values.iterator();
/* 25 */     this.hue = ((Float)iterator.next()).floatValue();
/* 26 */     this.gain = ((Float)iterator.next()).floatValue();
/* 27 */     this.saturation = ((Float)iterator.next()).floatValue();
/* 28 */     this.brightness = ((Float)iterator.next()).floatValue();
/* 29 */     this.radius = ((Float)iterator.next()).floatValue();
/* 30 */     this.amount = ((Float)iterator.next()).floatValue();
/* 31 */     this.blurAlpha = ((Integer)iterator.next()).intValue();
/* 32 */     this.type = ((Integer)iterator.next()).intValue();
/* 33 */     this.scaleX = ((Integer)iterator.next()).intValue();
/* 34 */     this.scaleY = ((Integer)iterator.next()).intValue();
/* 35 */     this.horizontal = ((Integer)iterator.next()).intValue();
/* 36 */     this.vertical = ((Integer)iterator.next()).intValue();
/* 37 */     this.conversion = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_ImageFX.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */