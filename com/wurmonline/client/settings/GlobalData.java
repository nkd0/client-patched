/*    */ package com.wurmonline.client.settings;
/*    */ 
/*    */ import com.wurmonline.client.PreferencesNodeKey;
/*    */ import java.io.File;
/*    */ import java.util.prefs.Preferences;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class GlobalData
/*    */ {
/* 17 */   private static final Preferences prefs = Preferences.userNodeForPackage(PreferencesNodeKey.class);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isWurmInstalled() {
/* 33 */     return prefs.getBoolean("wurmunlimited_installed", false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setWurmInstalled(boolean installed) {
/* 42 */     prefs.putBoolean("wurmunlimited_installed", installed);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getWurmPlayer() {
/* 51 */     return prefs.get("wurmunlimited_user", null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setWurmPlayer(String player) {
/* 60 */     prefs.put("wurmunlimited_user", player);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getPackTypes() {
/* 69 */     return prefs.get("optional_packs2", "graphics, sound");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setPackTypes(String packTypes) {
/* 78 */     prefs.put("optional_packs2", packTypes);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static File getPackDirectory() {
/* 87 */     return new File("./packs");
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\GlobalData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */