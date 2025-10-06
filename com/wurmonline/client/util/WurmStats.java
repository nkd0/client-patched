/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ import com.wurmonline.client.launcherfx.WurmMain;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum WurmStats
/*    */ {
/* 12 */   INSTANCE;
/*    */   
/*    */   private final WurmXMLStats stats;
/*    */ 
/*    */   
/*    */   WurmStats() {
/* 18 */     this.stats = new WurmXMLStats(WurmMain.USES_TEST_SERVER ? "http://bridges.wurmonline.com/battles/stats.xml" : "http://jenn001.game.wurmonline.com/battles/stats.xml");
/*    */   }
/*    */ 
/*    */   
/*    */   public static WurmStats getInstance() {
/* 23 */     return INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean refresh() {
/* 28 */     return this.stats.fetch();
/*    */   }
/*    */ 
/*    */   
/*    */   public WurmXMLStats getStats() {
/* 33 */     return this.stats;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\WurmStats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */