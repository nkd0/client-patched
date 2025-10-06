/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import com.wurmonline.client.settings.Profile;
/*    */ import java.text.DecimalFormat;
/*    */ 
/*    */ 
/*    */ public final class DistanceStat
/*    */   extends Stat
/*    */ {
/* 10 */   private static final DecimalFormat DISTANCE_DECIMAL_FORMAT = new DecimalFormat("##0.00");
/*    */   
/*    */   private final String key;
/*    */   
/*    */   private int current;
/*    */   private int total;
/*    */   
/*    */   DistanceStat(String aKey, String aDescription) {
/* 18 */     super(aDescription);
/* 19 */     this.key = aKey;
/* 20 */     this.current = 0;
/* 21 */     this.total = Integer.parseInt(Profile.statistics.getProperty(aKey, "0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void add(int val) {
/* 26 */     this.current += val;
/* 27 */     this.total += val;
/* 28 */     Profile.statistics.setProperty(this.key, Integer.toString(this.total));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCurrent() {
/* 34 */     return metersToString(this.current);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTotal() {
/* 40 */     return metersToString(this.total);
/*    */   }
/*    */ 
/*    */   
/*    */   private String metersToString(int meters) {
/* 45 */     return DISTANCE_DECIMAL_FORMAT.format((meters / 1000.0F)) + " km";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\DistanceStat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */