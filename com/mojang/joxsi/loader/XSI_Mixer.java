/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_Mixer
/*    */   extends Template
/*    */ {
/*    */   public boolean autoTransition;
/*    */   public boolean active;
/*    */   public boolean normalize;
/*    */   public boolean quaternionMixing;
/*    */   public boolean removeSpins;
/*    */   public boolean maintainContinuity;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 17 */     Iterator iterator = rawtemplate.values.iterator();
/* 18 */     this.autoTransition = (((Integer)iterator.next()).intValue() != 0);
/* 19 */     this.active = (((Integer)iterator.next()).intValue() != 0);
/* 20 */     this.normalize = (((Integer)iterator.next()).intValue() != 0);
/* 21 */     this.quaternionMixing = (((Integer)iterator.next()).intValue() != 0);
/* 22 */     this.removeSpins = (((Integer)iterator.next()).intValue() != 0);
/* 23 */     this.maintainContinuity = (((Integer)iterator.next()).intValue() != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_Mixer.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */