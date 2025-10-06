/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_GlobalMaterial
/*    */   extends Template
/*    */ {
/*    */   public String referencedMaterial;
/*    */   public String propagation;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 13 */     Iterator iterator = rawtemplate.values.iterator();
/* 14 */     this.referencedMaterial = iterator.next();
/* 15 */     this.propagation = iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_GlobalMaterial.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */