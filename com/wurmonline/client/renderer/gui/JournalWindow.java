/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.HashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JournalWindow
/*     */   extends WWindow
/*     */ {
/*     */   private final WurmTreeList<JournalTierTreeItem> journalTreeList;
/*     */   private final HashMap<Byte, JournalTierTreeItem> tierMap;
/*     */   private final HashMap<Integer, JournalTierTreeItem> achievementMap;
/*     */   private final HashMap<Byte, JournalTierTreeItem> tutorialMap;
/*     */   private JournalTierTreeItem tutorialParent;
/*     */   
/*     */   public JournalWindow() {
/*  23 */     super("Journal Window");
/*  24 */     setTitle("Journal");
/*     */     
/*  26 */     this.journalTreeList = new WurmTreeList<>("journal treelist", new int[] { 30 }, new String[] { "%" });
/*     */     
/*  28 */     this.tierMap = new HashMap<>();
/*  29 */     this.achievementMap = new HashMap<>();
/*  30 */     this.tutorialMap = new HashMap<>();
/*     */     
/*  32 */     setComponent(this.journalTreeList);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBaseTier(byte tierId, String tierName, String tierHover, boolean tierCompleted) {
/*  37 */     if (this.tierMap.containsKey(Byte.valueOf(tierId))) {
/*     */       return;
/*     */     }
/*  40 */     JournalTierTreeItem tItem = new JournalTierTreeItem(true, tierName, tierHover, tierCompleted);
/*  41 */     this.journalTreeList.addTreeListItem(tItem, null);
/*  42 */     this.tierMap.put(Byte.valueOf(tierId), tItem);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateTier(byte tierId, String tierHover, boolean completed) {
/*  47 */     if (!this.tierMap.containsKey(Byte.valueOf(tierId))) {
/*     */       return;
/*     */     }
/*  50 */     JournalTierTreeItem tierItem = this.tierMap.get(Byte.valueOf(tierId));
/*  51 */     tierItem.setHover(tierHover);
/*  52 */     tierItem.setCompleted(completed);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAchievement(byte tierId, int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/*  58 */     if (!this.tierMap.containsKey(Byte.valueOf(tierId))) {
/*     */       return;
/*     */     }
/*  61 */     JournalTierTreeItem parentTier = this.tierMap.get(Byte.valueOf(tierId));
/*  62 */     JournalTierTreeItem achvItem = new JournalTierTreeItem(false, achievementName, achievementHover, completed);
/*  63 */     achvItem.setCompletionPercent(completionPercent);
/*  64 */     this.journalTreeList.addTreeListItem(achvItem, parentTier);
/*  65 */     this.achievementMap.put(Integer.valueOf(achievementId), achvItem);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAchievement(int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/*  71 */     if (!this.achievementMap.containsKey(Integer.valueOf(achievementId))) {
/*     */       return;
/*     */     }
/*  74 */     JournalTierTreeItem achievement = this.achievementMap.get(Integer.valueOf(achievementId));
/*  75 */     achievement.setName(achievementName);
/*  76 */     achievement.setHover(achievementHover);
/*  77 */     achievement.setCompleted(completed);
/*  78 */     achievement.setCompletionPercent(completionPercent);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addTutorial(byte parentId, byte tutorialId, String name) {
/*  83 */     if (this.tutorialParent == null) {
/*     */       
/*  85 */       this.tutorialParent = new JournalTierTreeItem(true, "Tutorials", "Double click a tutorial to open it", false);
/*  86 */       this.journalTreeList.addTreeListItem(this.tutorialParent, null);
/*     */     } 
/*     */     
/*  89 */     JournalTierTreeItem parentTier = (parentId >= 0) ? this.tutorialMap.get(Byte.valueOf(parentId)) : this.tutorialParent;
/*  90 */     JournalTierTreeItem tutItem = new JournalTierTreeItem(false, name, "Double click to open this tutorial", false);
/*  91 */     if (parentId == -1)
/*  92 */       this.tutorialMap.put(Byte.valueOf(tutorialId), tutItem); 
/*  93 */     tutItem.setParent(parentId);
/*  94 */     tutItem.setTutorial(tutorialId);
/*     */     
/*  96 */     this.journalTreeList.addTreeListItem(tutItem, parentTier);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 101 */     this.achievementMap.clear();
/* 102 */     this.tierMap.clear();
/* 103 */     this.journalTreeList.clear();
/* 104 */     this.tutorialParent = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void closePressed() {
/* 110 */     hud.removeComponent(this);
/*     */   }
/*     */   
/*     */   public class JournalTierTreeItem
/*     */     extends TreeListItem
/*     */   {
/* 116 */     private byte parentId = -1;
/*     */     
/* 118 */     private byte tutorialId = -1;
/*     */     
/*     */     private boolean isTier;
/*     */     
/*     */     private String itemName;
/*     */     
/*     */     private String itemHover;
/*     */     
/*     */     private boolean itemCompleted;
/*     */     
/*     */     private byte completionPercent;
/*     */ 
/*     */     
/*     */     public JournalTierTreeItem(boolean tier, String name, String hover, boolean completed) {
/* 132 */       this.isTier = tier;
/* 133 */       this.itemName = name;
/* 134 */       this.itemHover = hover;
/* 135 */       this.itemCompleted = completed;
/*     */       
/* 137 */       if (completed) {
/* 138 */         setCustomColor(0.1F, 1.0F, 0.1F);
/*     */       }
/*     */     }
/*     */     
/*     */     public void setParent(byte parentId) {
/* 143 */       this.parentId = parentId;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setTutorial(byte tutorialId) {
/* 148 */       this.tutorialId = tutorialId;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isTutorial() {
/* 153 */       return (this.tutorialId >= 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setName(String newName) {
/* 158 */       this.itemName = newName;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String getName() {
/* 164 */       return this.itemName;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setHover(String newHover) {
/* 169 */       this.itemHover = newHover;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/* 175 */       pd.addText(((this.isTier && !this.itemName.startsWith("Tutorial")) ? "Reward: " : "") + this.itemHover);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isCompleted() {
/* 180 */       return this.itemCompleted;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCompleted(boolean isCompleted) {
/* 185 */       this.itemCompleted = isCompleted;
/*     */       
/* 187 */       if (isCompleted) {
/* 188 */         setCustomColor(0.1F, 1.0F, 0.1F);
/*     */       }
/*     */     }
/*     */     
/*     */     public void setCompletionPercent(byte newPercent) {
/* 193 */       this.completionPercent = newPercent;
/*     */     }
/*     */ 
/*     */     
/*     */     public byte getCompletionPercent() {
/* 198 */       return this.completionPercent;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String getParameter(int param) {
/* 204 */       if (param == 0 && getCompletionPercent() > 0) {
/* 205 */         return getCompletionPercent() + "%";
/*     */       }
/* 207 */       return "";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(TreeListItem item, int sortOn) {
/* 213 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     boolean isContainer() {
/* 219 */       return this.isTier;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void doubleClick(int xMouse, int yMouse) {
/* 225 */       if (isTutorial())
/*     */       {
/* 227 */         WurmComponent.hud.getWorld().getServerConnection().sendOpenTutorial(this.parentId, this.tutorialId);
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\JournalWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */