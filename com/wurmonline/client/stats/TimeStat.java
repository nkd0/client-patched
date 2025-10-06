/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import com.wurmonline.client.settings.Profile;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TimeStat
/*    */   extends Stat
/*    */ {
/*    */   private final String key;
/*    */   private int current;
/*    */   private int total;
/*    */   
/*    */   TimeStat(String aKey, String aDescription) {
/* 15 */     super(aDescription);
/* 16 */     this.key = aKey;
/* 17 */     this.current = 0;
/* 18 */     this.total = Integer.parseInt(Profile.statistics.getProperty(aKey, "0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void add(int val) {
/* 23 */     this.current += val;
/* 24 */     this.total += val;
/* 25 */     Profile.statistics.setProperty(this.key, Integer.toString(this.total));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrentAsInt() {
/* 30 */     return this.current;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCurrent() {
/* 36 */     return ticksToString(this.current);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTotal() {
/* 42 */     return ticksToString(this.total);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private String ticksToString(int ticks) {
/* 54 */     String retVal = "";
/* 55 */     int seconds = ticks / 24;
/* 56 */     int minutes = seconds / 60;
/* 57 */     int hours = minutes / 60;
/* 58 */     int days = hours / 24;
/* 59 */     if (days > 0)
/*    */     {
/* 61 */       retVal = days + "d";
/*    */     }
/* 63 */     if (hours > 0)
/*    */     {
/* 65 */       retVal = retVal + " " + (hours % 24) + "h";
/*    */     }
/* 67 */     if (minutes > 0)
/*    */     {
/* 69 */       retVal = retVal + " " + (minutes % 60) + "m";
/*    */     }
/*    */     
/* 72 */     if (retVal.length() == 0)
/*    */     {
/* 74 */       retVal = (seconds % 60) + "s";
/*    */     }
/* 76 */     return retVal;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\TimeStat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */