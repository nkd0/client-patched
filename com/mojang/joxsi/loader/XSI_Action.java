/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_Action
/*    */   extends Template
/*    */ {
/*    */   public float start;
/*    */   public float end;
/*    */   public int type;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 14 */     Iterator iterator = rawtemplate.values.iterator();
/* 15 */     this.start = ((Float)iterator.next()).floatValue();
/* 16 */     this.end = ((Float)iterator.next()).floatValue();
/* 17 */     this.type = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_Action.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */