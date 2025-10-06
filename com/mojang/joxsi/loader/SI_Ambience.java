/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Ambience
/*    */   extends Template
/*    */ {
/*    */   public float red;
/*    */   public float green;
/*    */   public float blue;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 14 */     Iterator iterator = rawtemplate.values.iterator();
/* 15 */     this.red = ((Float)iterator.next()).floatValue();
/* 16 */     this.green = ((Float)iterator.next()).floatValue();
/* 17 */     this.blue = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Ambience.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */