/*     */ package com.wurmonline.client.settings;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PlayerData
/*     */ {
/*  28 */   public static long[] toolSlots = new long[10];
/*     */   
/*  30 */   public static long[][] toolBelts = new long[10][10];
/*     */ 
/*     */ 
/*     */   
/*  34 */   public static int lastToolBelt = 1;
/*     */ 
/*     */   
/*  37 */   public static String[] customTimers = new String[5];
/*     */ 
/*     */   
/*  40 */   public static String[][] skillTrackerData = new String[10][10];
/*     */   public static String skillTrackerShowProgressToLevel;
/*  42 */   public static int lastSkillTrackerArrangement = 0;
/*  43 */   public static String[] skillTrackerNames = new String[10];
/*     */ 
/*     */   
/*     */   public static String skillTrackerAnchorBottomLeft;
/*     */ 
/*     */   
/*     */   private static final String KEY_TOOLBELT = "toolBelt";
/*     */   
/*     */   private static final String SEPARATOR = "Slot";
/*     */ 
/*     */   
/*     */   private static long getLong(String key, long defaultValue) {
/*     */     long value;
/*     */     try {
/*  57 */       value = Long.parseLong((String)Profile.playerData.get(key));
/*     */     }
/*  59 */     catch (NumberFormatException ex) {
/*     */       
/*  61 */       value = defaultValue;
/*     */     } 
/*  63 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getInt(String key, int defaultValue) {
/*     */     int value;
/*     */     try {
/*  71 */       value = Integer.parseInt((String)Profile.playerData.get(key));
/*     */     }
/*  73 */     catch (NumberFormatException ex) {
/*     */       
/*  75 */       value = defaultValue;
/*     */     } 
/*  77 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void loadData() {
/*     */     int i;
/*  83 */     for (i = 0; i < 10; i++)
/*     */     {
/*  85 */       toolSlots[i] = getLong("toolSlot" + (i + 1), -1L);
/*     */     }
/*  87 */     lastToolBelt = getInt("toolBelt", 1);
/*     */     
/*  89 */     for (i = 0; i < 10; i++) {
/*     */       
/*  91 */       for (int k = 0; k < 10; k++)
/*     */       {
/*  93 */         toolBelts[i][k] = getLong("toolBelt" + (i + 1) + "Slot" + (k + 1), -1L);
/*     */       }
/*     */     } 
/*     */     
/*  97 */     if (Options.customTimerSource.value() == 1) {
/*     */ 
/*     */       
/* 100 */       for (i = 0; i < 5; i++)
/*     */       {
/* 102 */         String customTimerStr = (String)Profile.playerData.get("customTimer" + (i + 1));
/* 103 */         if (customTimerStr == null)
/*     */         {
/* 105 */           customTimerStr = "-1|-1";
/*     */         }
/* 107 */         customTimers[i] = customTimerStr;
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 113 */       customTimers[0] = Options.customTimer1.value();
/* 114 */       customTimers[1] = Options.customTimer2.value();
/* 115 */       customTimers[2] = Options.customTimer3.value();
/* 116 */       customTimers[3] = Options.customTimer4.value();
/* 117 */       customTimers[4] = Options.customTimer5.value();
/*     */     } 
/*     */ 
/*     */     
/* 121 */     for (i = 0; i < 10; i++) {
/*     */       
/* 123 */       for (int k = 0; k < 10; k++) {
/*     */         
/* 125 */         String skill = (String)Profile.playerData.get("skillProgression" + (i + 1) + "arrangement" + (k + 1));
/*     */         
/* 127 */         if (skill == null)
/*     */         {
/* 129 */           skill = getDefaultSkillTrackerData(k);
/*     */         }
/*     */         
/* 132 */         skillTrackerData[i][k] = skill;
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 137 */       lastSkillTrackerArrangement = Integer.parseInt(Profile.playerData.getProperty("lastSkillTrackerArrangement"));
/*     */     }
/* 139 */     catch (Exception e) {
/*     */       
/* 141 */       lastSkillTrackerArrangement = 0;
/*     */     } 
/* 143 */     String showProgress = (String)Profile.playerData.get("skillProgressToLevel");
/* 144 */     if (showProgress == null) {
/* 145 */       showProgress = "false";
/*     */     }
/* 147 */     skillTrackerShowProgressToLevel = showProgress;
/*     */     
/* 149 */     String anchoredBottomLeft = (String)Profile.playerData.get("skillAnchorBottomLeft");
/* 150 */     if (anchoredBottomLeft == null) {
/* 151 */       anchoredBottomLeft = "false";
/*     */     }
/* 153 */     skillTrackerAnchorBottomLeft = anchoredBottomLeft;
/*     */ 
/*     */     
/* 156 */     for (int j = 0; j < 10; j++) {
/*     */       
/* 158 */       String name = (String)Profile.playerData.get("Skilltracker" + j + "name");
/* 159 */       if (name == null) {
/* 160 */         skillTrackerNames[j] = defaultSkillTrackerNames[j];
/*     */       } else {
/*     */         
/* 163 */         if (name.length() > 24)
/* 164 */           name = name.substring(0, 24); 
/* 165 */         skillTrackerNames[j] = name;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void saveData() {
/*     */     int i;
/* 174 */     for (i = 0; i < 10; i++)
/*     */     {
/* 176 */       Profile.playerData.setProperty("toolSlot" + (i + 1), Long.toString(toolSlots[i]));
/*     */     }
/* 178 */     for (i = 0; i < 10; i++) {
/*     */       
/* 180 */       for (int j = 0; j < 10; j++)
/*     */       {
/* 182 */         Profile.playerData.setProperty("toolBelt" + (i + 1) + "Slot" + (j + 1), Long.toString(toolBelts[i][j]));
/*     */       }
/*     */     } 
/* 185 */     Profile.playerData.setProperty("toolBelt", Integer.toString(lastToolBelt));
/*     */     
/* 187 */     if (Options.customTimerSource.value() == 1) {
/*     */ 
/*     */       
/* 190 */       for (i = 0; i < 5; i++)
/*     */       {
/* 192 */         Profile.playerData.setProperty("customTimer" + (i + 1), customTimers[i]);
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 198 */       Options.customTimer1.set(customTimers[0]);
/* 199 */       Options.customTimer2.set(customTimers[1]);
/* 200 */       Options.customTimer3.set(customTimers[2]);
/* 201 */       Options.customTimer4.set(customTimers[3]);
/* 202 */       Options.customTimer5.set(customTimers[4]);
/*     */     } 
/*     */ 
/*     */     
/* 206 */     for (i = 0; i < 10; i++) {
/*     */       
/* 208 */       for (int j = 0; j < 10; j++) {
/*     */         
/* 210 */         if (skillTrackerData[i][j] == null)
/*     */         {
/* 212 */           skillTrackerData[i][j] = getDefaultSkillTrackerData(j);
/*     */         }
/* 214 */         Profile.playerData.setProperty("skillProgression" + (i + 1) + "arrangement" + (j + 1), skillTrackerData[i][j]);
/*     */       } 
/*     */     } 
/* 217 */     Profile.playerData.setProperty("lastSkillTrackerArrangement", Integer.toString(lastSkillTrackerArrangement));
/* 218 */     Profile.playerData.setProperty("skillProgressToLevel", skillTrackerShowProgressToLevel);
/* 219 */     Profile.playerData.setProperty("skillAnchorBottomLeft", skillTrackerAnchorBottomLeft);
/*     */ 
/*     */     
/* 222 */     for (i = 0; i < 10; i++)
/*     */     {
/* 224 */       Profile.playerData.setProperty("Skilltracker" + i + "name", skillTrackerNames[i]);
/*     */     }
/*     */   }
/*     */   
/* 228 */   private static String[] defaultSkillTrackerData = new String[] { "Fighting|true|3", "Foraging|true|3", "Woodcutting|true|3", "Body control|true|3", "Carpentry|true|3", "Archery|false|3", "Fishing|false|3", "Tracking|false|3", "Climbing|false|3", "Farming|false|3" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 242 */   private static String[] defaultSkillTrackerNames = new String[] { "Skill tracker 1", "Skill tracker 2", "Skill tracker 3", "Skill tracker 4", "Skill tracker 5", "Skill tracker 6", "Skill tracker 7", "Skill tracker 8", "Skill tracker 9", "Skill tracker 10" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String getDefaultSkillTrackerData(int id) {
/* 258 */     if (id > defaultSkillTrackerData.length)
/*     */     {
/* 260 */       return "unknown|false|0";
/*     */     }
/*     */     
/* 263 */     return defaultSkillTrackerData[id];
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\PlayerData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */