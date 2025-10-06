/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Constraint
/*    */   extends Template
/*    */ {
/*    */   private String objectName;
/*    */   private String constraintType;
/*    */   private int nbConstrainingObjects;
/*    */   private String constrainingObjectName;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 15 */     Iterator iterator = rawtemplate.values.iterator();
/* 16 */     this.objectName = iterator.next();
/* 17 */     this.constraintType = iterator.next();
/* 18 */     this.nbConstrainingObjects = ((Integer)iterator.next()).intValue();
/* 19 */     this.constrainingObjectName = iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Constraint.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */