/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import com.wurmonline.client.settings.Profile;
/*    */ 
/*    */ 
/*    */ public final class CounterStat
/*    */   extends Stat
/*    */ {
/*    */   private final String key;
/*    */   private int current;
/*    */   private int total;
/*    */   
/*    */   CounterStat(String aKey, String aDescription) {
/* 14 */     super(aDescription);
/* 15 */     this.key = aKey;
/* 16 */     this.current = 0;
/* 17 */     this.total = Integer.parseInt(Profile.statistics.getProperty(aKey, "0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void add(int val) {
/* 22 */     this.current += val;
/* 23 */     this.total += val;
/* 24 */     Profile.statistics.setProperty(this.key, Integer.toString(this.total));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCurrent() {
/* 30 */     return Integer.toString(this.current);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTotal() {
/* 36 */     return Integer.toString(this.total);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\CounterStat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */