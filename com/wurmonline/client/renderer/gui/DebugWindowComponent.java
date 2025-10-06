/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.debug.DInfo;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class DebugWindowComponent
/*     */   extends WWindow
/*     */ {
/*     */   private final WurmTreeList<DebugTreeListItem> debugList;
/*     */   
/*     */   private static final class DebugTreeListItem
/*     */     extends TreeListItem
/*     */   {
/*     */     private static final int CURRENT = 0;
/*     */     private static final int AVERAGE = 1;
/*     */     private static final int MAXIMUM = 2;
/*     */     private DInfo info;
/*     */     
/*     */     DebugTreeListItem(DInfo ninfo) {
/*  26 */       this.info = ninfo;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  32 */       return this.info.getDescription();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  38 */       switch (param) {
/*     */         
/*     */         case 0:
/*  41 */           return this.info.getCurrent();
/*     */         case 1:
/*  43 */           return this.info.getAverage();
/*     */         case 2:
/*  45 */           return this.info.getMaximum();
/*     */       } 
/*  47 */       GameCrashedException.warn("Unexpected DTLI parameter " + param);
/*  48 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/*  55 */       if (!(item instanceof DebugTreeListItem)) {
/*     */         
/*  57 */         GameCrashedException.warn("Incompatible DTLI comparison");
/*  58 */         return 0;
/*     */       } 
/*     */       
/*  61 */       DebugTreeListItem other = (DebugTreeListItem)item;
/*     */       
/*  63 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/*  66 */           return this.info.getDescription().compareTo(other.info.getDescription());
/*     */         case 0:
/*  68 */           return this.info.compareToByCurrent(other.info);
/*     */         case 1:
/*  70 */           return this.info.compareToByAverage(other.info);
/*     */         case 2:
/*  72 */           return this.info.compareToByMaximum(other.info);
/*     */       } 
/*  74 */       GameCrashedException.warn("Unexpected DTLI sort " + sortOn);
/*  75 */       return 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   DebugWindowComponent() {
/*  84 */     super("Debug window");
/*  85 */     setTitle("Debug Info");
/*     */     
/*  87 */     int colWidth = this.text.getWidth("999ms 999ns") + 5;
/*  88 */     int[] cols = { colWidth, colWidth, colWidth };
/*  89 */     String[] colNames = { "Elapsed time", "Average time", "Maximum time" };
/*  90 */     this.debugList = new WurmTreeList<>("Debug treelist", cols, colNames);
/*  91 */     setComponent(this.debugList);
/*     */     
/*  93 */     addAll(Debugs.getDebugs(), (DebugTreeListItem)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/*  99 */     hud.toggleDebug();
/*     */   }
/*     */ 
/*     */   
/*     */   private void addAll(List<DInfo> list, DebugTreeListItem targetItem) {
/* 104 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 106 */       DInfo info = list.get(i);
/* 107 */       DebugTreeListItem listItem = new DebugTreeListItem(info);
/* 108 */       this.debugList.addTreeListItem(listItem, targetItem);
/* 109 */       addAll(info.getChildren(), listItem);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\DebugWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */