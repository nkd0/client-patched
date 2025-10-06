/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_IK_Effector
/*    */   extends Template
/*    */ {
/*    */   public boolean rotation_flag;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 12 */     Iterator iterator = rawtemplate.values.iterator();
/* 13 */     this.rotation_flag = (((Integer)iterator.next()).intValue() != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_IK_Effector.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */