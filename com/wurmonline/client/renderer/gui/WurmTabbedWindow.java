/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ class WurmTabbedWindow
/*     */   extends WWindow
/*     */ {
/*     */   private final WurmBorderPanel contentWrapper;
/*     */   private final WurmArrayPanel<TabbedTopBar> tabPanels;
/*     */   private final Map<ChatManager, TabbedTopBar> ownerMap;
/*     */   boolean isActiveWindow = false;
/*     */   private ChatManager activeManager;
/*     */   
/*     */   public WurmTabbedWindow(String _name, FlexComponent footer) {
/*  36 */     super(_name);
/*     */     
/*  38 */     this.tabPanels = new WurmArrayPanel<>(this.name + "'s vertical array", 0, 16, 16);
/*     */     
/*  40 */     this.ownerMap = new HashMap<>();
/*  41 */     this.text = TextFont.getFixedSizeText();
/*     */     
/*  43 */     this.contentWrapper = new WurmBorderPanel("Tabbed window main panel");
/*  44 */     if (footer != null)
/*  45 */       this.contentWrapper.setComponent(footer, 2); 
/*  46 */     setComponent(this.contentWrapper);
/*  47 */     setComponent(this.tabPanels, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   final void setActiveWindow(boolean isActive) {
/*  52 */     this.isActiveWindow = isActive;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/*  58 */     this.tabPanels.layout();
/*  59 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setActiveManager(ChatManager manager) {
/*  70 */     ChatManager oldManager = this.activeManager;
/*  71 */     this.activeManager = manager;
/*     */     
/*  73 */     if (oldManager != null)
/*     */     {
/*  75 */       oldManager.unselectManager();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final ChatManager getActiveManager() {
/*  88 */     return this.activeManager;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setActiveComponent(FlexComponent c) {
/*  93 */     this.contentWrapper.setComponent(c, 4);
/*     */   }
/*     */ 
/*     */   
/*     */   final AbstractTab getSelectedTab() {
/*  98 */     if (this.activeManager == null)
/*     */     {
/* 100 */       return null;
/*     */     }
/* 102 */     return this.activeManager.getActiveTab();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addManager(ChatManager owner) {
/* 107 */     if (this.ownerMap.containsKey(owner)) {
/*     */       
/* 109 */       GameCrashedException.warn("addManager on known owner");
/*     */       
/*     */       return;
/*     */     } 
/* 113 */     TabbedTopBar tabBar = new TabbedTopBar(owner.getName() + "'s bar", this);
/* 114 */     this.tabPanels.addComponent(tabBar);
/* 115 */     this.ownerMap.put(owner, tabBar);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeManager(ChatManager owner) {
/* 120 */     if (!this.ownerMap.containsKey(owner)) {
/*     */       
/* 122 */       GameCrashedException.warn("removeManager on unknown owner");
/*     */       
/*     */       return;
/*     */     } 
/* 126 */     TabbedTopBar tabBar = this.ownerMap.get(owner);
/* 127 */     this.tabPanels.removeComponent(tabBar);
/* 128 */     this.ownerMap.remove(owner);
/*     */     
/* 130 */     if (this.activeManager == owner)
/*     */     {
/*     */       
/* 133 */       ((ChatManager)this.ownerMap.keySet().iterator().next()).selectDefault();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 140 */     for (ChatManager manager : this.ownerMap.keySet())
/*     */     {
/* 142 */       manager.gameTick();
/*     */     }
/* 144 */     super.gameTick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void layoutChildren() {
/* 149 */     this.tabPanels.layout();
/* 150 */     for (TabbedTopBar bar : this.tabPanels.components)
/*     */     {
/* 152 */       bar.getTabPanel().layout();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addTab(TabButton tab, ChatManager owner) {
/* 158 */     if (!this.ownerMap.containsKey(owner)) {
/*     */       
/* 160 */       GameCrashedException.warn("addTab on unknown owner");
/*     */       
/*     */       return;
/*     */     } 
/* 164 */     TabbedTopBar tabBar = this.ownerMap.get(owner);
/* 165 */     tabBar.addTab(tab);
/*     */     
/* 167 */     this.tabPanels.layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean contains(TabButton tab, ChatManager owner) {
/* 172 */     TabbedTopBar tabBar = this.ownerMap.get(owner);
/* 173 */     return tabBar.containsTab(tab);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeTab(TabButton tab, ChatManager owner) {
/* 178 */     if (!this.ownerMap.containsKey(owner)) {
/*     */       
/* 180 */       GameCrashedException.warn("removeTab on unknown owner");
/*     */       
/*     */       return;
/*     */     } 
/* 184 */     if (tab.tab == this.activeManager.getActiveTab())
/*     */     {
/* 186 */       gotoNextTab();
/*     */     }
/*     */     
/* 189 */     TabbedTopBar tabBar = this.ownerMap.get(owner);
/* 190 */     tabBar.removeTab(tab);
/*     */     
/* 192 */     this.tabPanels.layout();
/*     */   }
/*     */ 
/*     */   
/*     */   void gotoNextTab() {
/* 197 */     AbstractTab target = getSelectedTab();
/* 198 */     ChatManager owner = this.activeManager;
/* 199 */     TabbedTopBar targetPanel = this.ownerMap.get(owner);
/*     */ 
/*     */     
/* 202 */     TabButton next = targetPanel.getTabAfter(target.tabButton);
/* 203 */     if (next == null || next.tab.isHidden()) {
/*     */ 
/*     */       
/* 206 */       TabbedTopBar nextPanel = this.tabPanels.getComponentAfter(targetPanel);
/*     */ 
/*     */       
/* 209 */       if (nextPanel == null)
/*     */       {
/* 211 */         nextPanel = this.tabPanels.getFirstComponent();
/*     */       }
/*     */       
/* 214 */       next = nextPanel.getFirstTab();
/*     */     } 
/*     */     
/* 217 */     if (next != null)
/*     */     {
/* 219 */       next.tab.select();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   final void gotoPreviousTab() {
/* 225 */     AbstractTab target = getSelectedTab();
/* 226 */     ChatManager owner = this.activeManager;
/* 227 */     TabbedTopBar targetPanel = this.ownerMap.get(owner);
/*     */ 
/*     */     
/* 230 */     TabButton previous = targetPanel.getTabBefore(target.tabButton);
/* 231 */     if (previous == null || previous.tab.isHidden()) {
/*     */ 
/*     */       
/* 234 */       TabbedTopBar previousPanel = this.tabPanels.getComponentBefore(targetPanel);
/*     */ 
/*     */       
/* 237 */       if (previousPanel == null)
/*     */       {
/* 239 */         previousPanel = this.tabPanels.getLastComponent();
/*     */       }
/*     */       
/* 242 */       previous = previousPanel.getLastTab();
/*     */     } 
/*     */     
/* 245 */     if (previous != null)
/*     */     {
/* 247 */       previous.tab.select();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void closePressed() {
/* 254 */     if (!this.closeable) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 259 */     AbstractTab tab = getSelectedTab();
/*     */     
/* 261 */     if (tab != null)
/*     */     {
/* 263 */       tab.owner.closeTab(tab);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setCloseable(boolean closeable) {
/* 269 */     this.closeable = closeable;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isActiveTabBar(TabbedTopBar tabBar) {
/* 274 */     return (this.ownerMap.get(this.activeManager) == tabBar);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmTabbedWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */