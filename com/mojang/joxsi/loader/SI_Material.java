/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ public class SI_Material
/*    */   extends Template
/*    */   implements Material
/*    */ {
/*    */   public ColorRGBA faceColor;
/*    */   public float power;
/*    */   public ColorRGB specularColor;
/*    */   public ColorRGB emissiveColor;
/*    */   public int shadingModel;
/*    */   public ColorRGB ambientColor;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 17 */     Iterator iterator = rawtemplate.values.iterator();
/* 18 */     this.faceColor = new ColorRGBA(iterator);
/* 19 */     this.power = ((Float)iterator.next()).floatValue();
/* 20 */     this.specularColor = new ColorRGB(iterator);
/* 21 */     this.emissiveColor = new ColorRGB(iterator);
/* 22 */     this.shadingModel = ((Integer)iterator.next()).intValue();
/* 23 */     this.ambientColor = new ColorRGB(iterator);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Material.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */