/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_CustomParamInfo
/*    */   extends Template
/*    */ {
/*    */   public float min;
/*    */   public float max;
/*    */   public int capabilities;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 14 */     Iterator iterator = rawtemplate.values.iterator();
/* 15 */     this.min = ((Number)iterator.next()).floatValue();
/* 16 */     this.max = ((Number)iterator.next()).floatValue();
/* 17 */     this.capabilities = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_CustomParamInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */