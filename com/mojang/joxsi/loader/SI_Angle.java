/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Angle
/*    */   extends Template
/*    */ {
/*    */   public int type;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 12 */     Iterator iterator = rawtemplate.values.iterator();
/* 13 */     this.type = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Angle.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */