/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_MaterialInfo
/*    */   extends Template
/*    */ {
/*    */   public int uWrap;
/*    */   public int vWrap;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 13 */     Iterator iterator = rawtemplate.values.iterator();
/* 14 */     this.uWrap = ((Integer)iterator.next()).intValue();
/* 15 */     this.vWrap = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_MaterialInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */