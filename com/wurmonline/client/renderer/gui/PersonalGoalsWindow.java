/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class PersonalGoalsWindow
/*     */   extends WWindow
/*     */ {
/*     */   private final Map<Integer, PersonalGoalTreeListItem> personalGoalsMap;
/*     */   private final WurmTreeList<PersonalGoalTreeListItem> personalGoalsList;
/*     */   
/*     */   private static final class PersonalGoalTreeListItem
/*     */     extends TreeListItem
/*     */   {
/*     */     private static final int ISDONE = 0;
/*     */     private static final int RARITY = 1;
/*     */     private final String personalGoalName;
/*     */     private final String description;
/*     */     private final byte type;
/*     */     private boolean isDone;
/*     */     private final short iconId;
/*     */     
/*     */     PersonalGoalTreeListItem(String name, String description, byte type, boolean isDone) {
/*  28 */       this.personalGoalName = name;
/*  29 */       this.description = description;
/*  30 */       this.type = type;
/*  31 */       this.isDone = isDone;
/*  32 */       this.iconId = getIconId(type);
/*     */     }
/*     */ 
/*     */     
/*     */     private short getIconId(byte typeId) {
/*  37 */       switch (typeId) {
/*     */         
/*     */         case 5:
/*  40 */           return 542;
/*     */         case 4:
/*  42 */           return 570;
/*     */         case 3:
/*  44 */           return 571;
/*     */         case 2:
/*  46 */           return 672;
/*     */       } 
/*  48 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  55 */       return this.description;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/*  61 */       pd.addText(this.personalGoalName);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     final Texture getImpIcon() {
/*  67 */       return InventoryListComponent.getIcon(Short.valueOf(this.iconId));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  73 */       switch (param) {
/*     */         
/*     */         case 0:
/*  76 */           return this.isDone ? " Yes" : " No";
/*     */       } 
/*  78 */       return "";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/*  85 */       if (!(item instanceof PersonalGoalTreeListItem)) {
/*     */         
/*  87 */         GameCrashedException.warn("Incompatible ITLI comparison");
/*  88 */         return 0;
/*     */       } 
/*     */       
/*  91 */       PersonalGoalTreeListItem other = (PersonalGoalTreeListItem)item;
/*     */       
/*  93 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/*  96 */           return this.description.compareToIgnoreCase(other.description);
/*     */         case 0:
/*  98 */           return (this.isDone == other.isDone) ? 0 : (this.isDone ? 1 : -1);
/*     */         case 1:
/* 100 */           return this.type - other.type;
/*     */       } 
/* 102 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setIsDone(boolean isDone) {
/* 108 */       this.isDone = isDone;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float getR() {
/* 114 */       return this.isDone ? 0.6F : 1.0F;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getG() {
/* 119 */       return 1.0F;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getB() {
/* 124 */       return this.isDone ? 0.6F : 1.0F;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonalGoalsWindow() {
/* 133 */     super("Personal Goals Window");
/* 134 */     setTitle("Personal goals");
/*     */     
/* 136 */     int isDoneWidth = TextFont.getText().getWidth("Done") + 10;
/* 137 */     int rarityWidth = TextFont.getText().getWidth("Rarity") + 10;
/* 138 */     int[] colWidths = { isDoneWidth, rarityWidth };
/*     */     
/* 140 */     String[] colNames = { "Done", "Rarity" };
/*     */ 
/*     */     
/* 143 */     this.personalGoalsMap = new HashMap<>();
/* 144 */     this.personalGoalsList = new WurmTreeList<>("personal goals treelist", colWidths, colNames);
/*     */     
/* 146 */     this.personalGoalsList.hasImpColumn = true;
/*     */     
/* 148 */     setComponent(this.personalGoalsList);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addToPersonalGoalList(int id, String goalName, String description, byte type, boolean isDone) {
/* 154 */     Integer goalId = Integer.valueOf(id);
/*     */     
/* 156 */     if (!this.personalGoalsMap.containsKey(goalId)) {
/*     */       
/* 158 */       PersonalGoalTreeListItem goal = new PersonalGoalTreeListItem(goalName, description, type, isDone);
/*     */       
/* 160 */       this.personalGoalsMap.put(goalId, goal);
/* 161 */       this.personalGoalsList.addTreeListItem(goal, null);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void UpdatePersonalGoal(int id, boolean isDone) {
/* 167 */     PersonalGoalTreeListItem goal = this.personalGoalsMap.get(Integer.valueOf(id));
/*     */     
/* 169 */     if (goal != null)
/*     */     {
/* 171 */       goal.setIsDone(isDone);
/*     */     }
/*     */   }
/*     */   
/*     */   void closePressed() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PersonalGoalsWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */