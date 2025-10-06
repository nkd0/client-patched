/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_LightInfo
/*    */   extends Template
/*    */ {
/*    */   public boolean falloff_active;
/*    */   public int mode;
/*    */   public float start;
/*    */   public float end;
/*    */   public boolean shadows_active;
/*    */   public float umbra;
/*    */   public boolean useLight_as_energy;
/*    */   public float photon_factor;
/*    */   public float intensity;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 20 */     Iterator iterator = rawtemplate.values.iterator();
/* 21 */     this.falloff_active = (((Integer)iterator.next()).intValue() != 0);
/* 22 */     this.mode = ((Integer)iterator.next()).intValue();
/* 23 */     this.start = ((Float)iterator.next()).floatValue();
/* 24 */     this.end = ((Float)iterator.next()).floatValue();
/* 25 */     this.shadows_active = (((Integer)iterator.next()).intValue() != 0);
/* 26 */     this.umbra = ((Float)iterator.next()).floatValue();
/* 27 */     this.useLight_as_energy = (((Integer)iterator.next()).intValue() != 0);
/* 28 */     this.photon_factor = ((Float)iterator.next()).floatValue();
/* 29 */     this.intensity = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_LightInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */