/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ public final class MeterStat
/*    */   extends Stat {
/*  5 */   private int current = 0;
/*    */ 
/*    */   
/*    */   MeterStat(String aDescription) {
/*  9 */     super(aDescription);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(int value) {
/* 14 */     this.current = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get() {
/* 19 */     return this.current;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCurrent() {
/* 25 */     return Integer.toString(this.current);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTotal() {
/* 31 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\MeterStat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */