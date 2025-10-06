/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import com.wurmonline.client.stats.Stat;
/*    */ import com.wurmonline.client.stats.Stats;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class StatisticsWindow
/*    */   extends WWindow
/*    */ {
/*    */   private final WurmTreeList<StatTreeListItem> statisticsList;
/*    */   
/*    */   private static final class StatTreeListItem
/*    */     extends TreeListItem
/*    */   {
/*    */     private static final int CURRENT = 0;
/*    */     private static final int TOTAL = 1;
/*    */     private final Stat stat;
/*    */     
/*    */     StatTreeListItem(Stat stat) {
/* 26 */       this.stat = stat;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     String getName() {
/* 32 */       return this.stat.getDescription();
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     String getParameter(int param) {
/* 38 */       switch (param) {
/*    */         
/*    */         case 0:
/* 41 */           return this.stat.getCurrent();
/*    */         case 1:
/* 43 */           return this.stat.getTotal();
/*    */       } 
/* 45 */       GameCrashedException.warn("Unexpected StTLI parameter " + param);
/* 46 */       return null;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     int compareTo(TreeListItem item, int sortOn) {
/* 56 */       return 0;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   StatisticsWindow() {
/* 64 */     super("Stats window");
/* 65 */     setTitle("Client Statistics");
/*    */     
/* 67 */     int colWidth = this.text.getWidth("999d 24h 59m") + 5;
/* 68 */     int[] cols = { colWidth, colWidth };
/* 69 */     String[] colNames = { "Current", "Total" };
/* 70 */     this.statisticsList = new WurmTreeList<>("Stats treelist", cols, colNames);
/* 71 */     setComponent(this.statisticsList);
/*    */     
/* 73 */     addAll(Stats.stats, (StatTreeListItem)null);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 79 */     hud.toggleStats();
/*    */   }
/*    */ 
/*    */   
/*    */   private void addAll(List<Stat> list, StatTreeListItem targetItem) {
/* 84 */     for (int i = 0; i < list.size(); i++) {
/*    */       
/* 86 */       Stat stat = list.get(i);
/* 87 */       StatTreeListItem listItem = new StatTreeListItem(stat);
/* 88 */       this.statisticsList.addTreeListItem(listItem, targetItem);
/* 89 */       addAll(stat.getChildren(), listItem);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StatisticsWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */