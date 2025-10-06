/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_FileInfo
/*    */   extends Template
/*    */ {
/*    */   public String projectName;
/*    */   public String userName;
/*    */   public String savedDateTime;
/*    */   public String originator;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 15 */     Iterator iterator = rawtemplate.values.iterator();
/* 16 */     this.projectName = iterator.next();
/* 17 */     this.userName = iterator.next();
/* 18 */     this.savedDateTime = iterator.next();
/* 19 */     this.originator = iterator.next();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_FileInfo.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */