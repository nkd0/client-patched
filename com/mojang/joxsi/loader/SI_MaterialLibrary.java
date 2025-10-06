/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_MaterialLibrary
/*    */   extends Template
/*    */ {
/*    */   public int nbMaterials;
/*    */   public Material[] materials;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 13 */     Iterator iterator = rawtemplate.values.iterator();
/* 14 */     this.nbMaterials = ((Integer)iterator.next()).intValue();
/* 15 */     this.materials = new Material[this.nbMaterials];
/* 16 */     for (int i = 0; i < this.nbMaterials; i++)
/* 17 */       this.materials[i] = (Material)iterator.next(); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_MaterialLibrary.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */