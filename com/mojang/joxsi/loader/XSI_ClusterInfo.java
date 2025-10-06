/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_ClusterInfo
/*    */   extends Template
/*    */ {
/*    */   public String type;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 12 */     Iterator iterator = rawtemplate.values.iterator();
/* 13 */     this.type = iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_ClusterInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */