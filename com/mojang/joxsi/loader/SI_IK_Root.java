/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_IK_Root
/*    */   extends Template
/*    */ {
/*    */   public int nbJoints;
/*    */   public String[] jointNames;
/*    */   public String effectorName;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 14 */     Iterator iterator = rawtemplate.values.iterator();
/* 15 */     this.nbJoints = ((Integer)iterator.next()).intValue();
/* 16 */     this.jointNames = new String[this.nbJoints];
/* 17 */     for (int i = 0; i < this.nbJoints; i++)
/* 18 */       this.jointNames[i] = (String)iterator.next(); 
/* 19 */     this.effectorName = (String)iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_IK_Root.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */