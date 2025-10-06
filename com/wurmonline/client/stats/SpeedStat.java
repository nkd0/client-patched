/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import java.text.DecimalFormat;
/*    */ 
/*    */ public final class SpeedStat
/*    */   extends Stat
/*    */ {
/*  8 */   private static final DecimalFormat SPEED_DECIMAL_FORMAT = new DecimalFormat("##0.00");
/*    */   
/*    */   private int current;
/*    */ 
/*    */   
/*    */   SpeedStat(String aDescription) {
/* 14 */     super(aDescription);
/* 15 */     this.current = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void set(int val) {
/* 24 */     this.current = val;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCurrent() {
/* 30 */     return metersToString(this.current);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTotal() {
/* 36 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   private String metersToString(int meters) {
/* 41 */     return SPEED_DECIMAL_FORMAT.format((meters / 1000.0F)) + " km/h";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\SpeedStat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */