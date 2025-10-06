/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.sql.Timestamp;
/*     */ import java.text.DateFormat;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class AchievementWindow
/*     */   extends WWindow
/*     */ {
/*     */   private final Map<String, AchievementTreeListItem> achievementMap;
/*     */   private final WurmTreeList<AchievementTreeListItem> achievementList;
/*     */   
/*     */   private static final class AchievementTreeListItem
/*     */     extends TreeListItem
/*     */   {
/*     */     private static final int COUNTER = 0;
/*     */     private static final int TIME_ACHIVED = 1;
/*     */     private static final int RARITY = 2;
/*     */     final String achievementName;
/*     */     int counter;
/*     */     private final String description;
/*     */     private final byte type;
/*     */     private final String timeAchieved;
/*     */     private long timeAchievedForSorting;
/*     */     private final short iconId;
/*     */     
/*     */     AchievementTreeListItem(String name, String description, byte type, long timeAchieved, int counter) {
/*  37 */       this.achievementName = name;
/*  38 */       this.description = description;
/*  39 */       this.type = type;
/*  40 */       this.timeAchieved = DateFormat.getDateTimeInstance(3, 3).format(new Timestamp(timeAchieved));
/*     */       
/*  42 */       this.timeAchievedForSorting = timeAchieved;
/*  43 */       this.counter = counter;
/*  44 */       this.iconId = getIconId(type);
/*     */     }
/*     */ 
/*     */     
/*     */     private short getIconId(byte typeId) {
/*  49 */       switch (typeId) {
/*     */         
/*     */         case 5:
/*  52 */           return 542;
/*     */         case 4:
/*  54 */           return 570;
/*     */         case 3:
/*  56 */           return 571;
/*     */         case 2:
/*  58 */           return 672;
/*     */       } 
/*  60 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  67 */       return this.achievementName;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     final Texture getImpIcon() {
/*  73 */       return InventoryListComponent.getIcon(Short.valueOf(this.iconId));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  79 */       switch (param) {
/*     */         
/*     */         case 0:
/*  82 */           return String.valueOf(this.counter);
/*     */         case 1:
/*  84 */           return this.timeAchieved;
/*     */       } 
/*  86 */       return "";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/*  93 */       pd.addText(this.description);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/*  99 */       if (!(item instanceof AchievementTreeListItem)) {
/*     */         
/* 101 */         GameCrashedException.warn("Incompatible ITLI comparison");
/* 102 */         return 0;
/*     */       } 
/*     */       
/* 105 */       AchievementTreeListItem other = (AchievementTreeListItem)item;
/*     */       
/* 107 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/* 110 */           return this.achievementName.compareToIgnoreCase(other.achievementName);
/*     */ 
/*     */         
/*     */         case 0:
/* 114 */           return (this.counter < other.counter) ? -1 : ((this.counter == other.counter) ? 0 : 1);
/*     */         case 1:
/* 116 */           return (this.timeAchievedForSorting < other.timeAchievedForSorting) ? -1 : 1;
/*     */         case 2:
/* 118 */           return this.type - other.type;
/*     */       } 
/* 120 */       return 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AchievementWindow() {
/* 127 */     super("Achievement Window");
/* 128 */     setTitle("Achievements");
/*     */     
/* 130 */     int dateWidth = TextFont.getText().getWidth("2012-05-25 09:44") + 2 * Options.fontSizeDefault.value();
/* 131 */     int counterWidth = TextFont.getText().getWidth("100 000 000");
/* 132 */     int rarityWidth = TextFont.getText().getWidth("Rarity");
/* 133 */     int[] colWidths = { counterWidth, dateWidth, rarityWidth };
/*     */     
/* 135 */     String[] colNames = { "Counter", "Date", "Rarity" };
/*     */ 
/*     */     
/* 138 */     this.achievementMap = new HashMap<>();
/* 139 */     this.achievementList = new WurmTreeList<>("Achievement treelist", colWidths, colNames);
/*     */     
/* 141 */     this.achievementList.hasImpColumn = true;
/*     */     
/* 143 */     setComponent(this.achievementList);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAchievementToList(String achievementName, String description, byte type, long timeAchieved, int counter) {
/* 150 */     AchievementTreeListItem achievementTreeListItem = new AchievementTreeListItem(achievementName, description, type, timeAchieved, counter);
/*     */ 
/*     */     
/* 153 */     this.achievementMap.put(achievementTreeListItem.achievementName, achievementTreeListItem);
/* 154 */     this.achievementList.addTreeListItem(achievementTreeListItem, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAchievementToList(String achievementName, int counter) {
/* 159 */     if (this.achievementMap.get(achievementName) != null)
/*     */     {
/* 161 */       ((AchievementTreeListItem)this.achievementMap.get(achievementName)).counter = counter;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void closePressed() {
/* 168 */     hud.toggleAchievementWindowVisible();
/*     */   }
/*     */ 
/*     */   
/*     */   void reset() {
/* 173 */     this.achievementMap.clear();
/* 174 */     this.achievementList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AchievementWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */