/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Light
/*    */   extends Template
/*    */ {
/*    */   public int type;
/*    */   public float red;
/*    */   public float green;
/*    */   public float blue;
/*    */   public float posx;
/*    */   public float posy;
/*    */   public float posz;
/*    */   public float orix;
/*    */   public float oriy;
/*    */   public float oriz;
/*    */   public float intx;
/*    */   public float inty;
/*    */   public float intz;
/*    */   public float coneAngle;
/*    */   public float spreadAngle;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 26 */     Iterator iterator = rawtemplate.values.iterator();
/* 27 */     this.type = ((Integer)iterator.next()).intValue();
/* 28 */     this.red = ((Float)iterator.next()).floatValue();
/* 29 */     this.green = ((Float)iterator.next()).floatValue();
/* 30 */     this.blue = ((Float)iterator.next()).floatValue();
/* 31 */     if (this.type == 0 || this.type == 1 || this.type == 2) {
/* 32 */       this.posx = ((Float)iterator.next()).floatValue();
/* 33 */       this.posy = ((Float)iterator.next()).floatValue();
/* 34 */       this.posz = ((Float)iterator.next()).floatValue();
/*    */     } 
/* 36 */     if (this.type == 3) {
/* 37 */       this.orix = ((Float)iterator.next()).floatValue();
/* 38 */       this.oriy = ((Float)iterator.next()).floatValue();
/* 39 */       this.oriz = ((Float)iterator.next()).floatValue();
/*    */     } 
/* 41 */     if (this.type == 2) {
/* 42 */       this.intx = ((Float)iterator.next()).floatValue();
/* 43 */       this.inty = ((Float)iterator.next()).floatValue();
/* 44 */       this.intz = ((Float)iterator.next()).floatValue();
/* 45 */       this.coneAngle = ((Float)iterator.next()).floatValue();
/* 46 */       this.spreadAngle = ((Float)iterator.next()).floatValue();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Light.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */