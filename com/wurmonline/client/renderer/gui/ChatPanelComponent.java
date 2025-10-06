/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.OutlineColors;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ class ChatPanelComponent
/*     */   implements ChatManager
/*     */ {
/*  15 */   private static final Color NEUTRAL_COLOR = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*  17 */   private final Map<String, AbstractTab> tabs = new HashMap<>();
/*     */   
/*  19 */   private final Map<Long, String> chatters = new HashMap<>();
/*     */ 
/*     */   
/*     */   WurmTabbedWindow parent;
/*     */ 
/*     */   
/*     */   private AbstractTab activeTab;
/*     */   
/*     */   AbstractTab defaultTab;
/*     */ 
/*     */   
/*     */   ChatPanelComponent(WurmTabbedWindow parent, String defaultName, boolean temporary) {
/*  31 */     this.parent = parent;
/*     */     
/*  33 */     parent.addManager(this);
/*  34 */     this.defaultTab = getTab(defaultName, temporary);
/*  35 */     this.defaultTab.select();
/*     */   }
/*     */ 
/*     */   
/*     */   ChatPanelComponent(WurmTabbedWindow parent) {
/*  40 */     this.parent = parent;
/*  41 */     parent.addManager(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void unselectManager() {
/*  47 */     if (this.activeTab != null) {
/*     */       
/*  49 */       this.activeTab.unselect();
/*  50 */       this.activeTab = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setActiveTab(AbstractTab tab, boolean closeable) {
/*  60 */     if (this.parent.getActiveManager() != this)
/*     */     {
/*  62 */       this.parent.setActiveManager(this);
/*     */     }
/*     */     
/*  65 */     if (this.activeTab != null)
/*     */     {
/*  67 */       this.activeTab.unselect();
/*     */     }
/*     */     
/*  70 */     this.activeTab = tab;
/*  71 */     this.parent.setCloseable(closeable);
/*  72 */     this.parent.setActiveComponent(tab.panel);
/*     */     
/*  74 */     if (tab.name.equalsIgnoreCase(":Support")) {
/*  75 */       WurmComponent.hud.world.getServerConnection().sendTabSelected(tab.name);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractTab getActiveTab() {
/*  81 */     return this.activeTab;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addTab(String tabName, AbstractTab tab) {
/*  86 */     this.tabs.put(tabName, tab);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addDefaultTab(String defaultName, AbstractTab tab) {
/*  91 */     this.tabs.put(defaultName, tab);
/*  92 */     this.defaultTab = tab;
/*  93 */     this.defaultTab.select();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeTab(String tabName) {
/*  98 */     this.tabs.remove(tabName);
/*     */   }
/*     */ 
/*     */   
/*     */   public final AbstractTab getTabNoCreate(String tabName) {
/* 103 */     return this.tabs.get(tabName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final AbstractTab getTab(String tabName) {
/* 109 */     return getTab(tabName, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public final AbstractTab getTab(String tabName, boolean closeable) {
/* 114 */     AbstractTab tab = this.tabs.get(tabName);
/*     */     
/* 116 */     if (tab == null) {
/*     */       
/* 118 */       tab = createTab(tabName, closeable);
/* 119 */       this.tabs.put(tabName, tab);
/*     */     } 
/* 121 */     return tab;
/*     */   }
/*     */ 
/*     */   
/*     */   private AbstractTab createTab(String tabName, boolean closeable) {
/* 126 */     AbstractTab tab = null;
/* 127 */     if (ChatManagerManager.nonDefaultTabsList.contains(tabName)) {
/*     */       
/* 129 */       if (tabName.equals(":Friends"))
/*     */       {
/* 131 */         tab = new FriendsTab(this, tabName, closeable);
/*     */       }
/* 133 */       else if (tabName.equals(":Support"))
/*     */       {
/* 135 */         tab = new SupportTab(this, tabName, closeable);
/*     */       }
/*     */       else
/*     */       {
/* 139 */         GameCrashedException.warn("Unknown nonstandard tab + " + tabName);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 144 */       tab = new DefaultTab(this, tabName, closeable, 1.0F, 0.5F, 0.0F);
/* 145 */       if (!ChatManagerManager.eventTabList.contains(tabName) && 
/* 146 */         !ChatManagerManager.nonMuteTabsList.contains(tabName) && 
/* 147 */         !tabName.startsWith("PM:"))
/*     */       {
/* 149 */         tab.setIsMuteable(true);
/*     */       }
/* 151 */       tab.tabButton.setNormalColor();
/*     */     } 
/* 153 */     return tab;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void openTab(AbstractTab tab) {
/* 159 */     this.parent.addTab(tab.tabButton, this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeTab(AbstractTab tab) {
/* 165 */     if (!tab.closeable) {
/*     */       return;
/*     */     }
/* 168 */     tabClosing(tab);
/* 169 */     this.parent.removeTab(tab.tabButton, this);
/* 170 */     tab.close();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsTab(AbstractTab tab) {
/* 175 */     return this.parent.contains(tab.tabButton, this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tabClosing(AbstractTab tab) {
/* 181 */     if (tab.name.startsWith("PM:")) {
/* 182 */       WurmComponent.hud.world.getServerConnection().sendTabClose(tab.name);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isMinimized() {
/* 188 */     return this.parent.minimized;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void selectDefault() {
/* 194 */     this.defaultTab.select();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   final void addText(String context, String message, float aRed, float aGreen, float aBlue, boolean silent) {
/* 200 */     AbstractTab tab = getTab(context);
/*     */     
/* 202 */     if (tab instanceof DefaultTab) {
/*     */       
/* 204 */       ((DefaultTab)tab).addLine(message, aRed, aGreen, aBlue, silent);
/*     */     }
/*     */     else {
/*     */       
/* 208 */       GameCrashedException.warn("Tried to add text into nondefault tab.");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   final void addText(String context, List<MulticolorLineSegment> segments, boolean silent) {
/* 215 */     AbstractTab tab = getTab(context);
/*     */     
/* 217 */     if (tab instanceof DefaultTab) {
/*     */       
/* 219 */       ((DefaultTab)tab).addLine(segments, silent);
/*     */     }
/*     */     else {
/*     */       
/* 223 */       GameCrashedException.warn("Tried to add colored text into nondefault tab.");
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
/*     */ 
/*     */   
/*     */   final void addMember(String group, String name, long id) {
/* 238 */     AbstractTab tab = getTab(group);
/*     */     
/* 240 */     if (tab instanceof DefaultTab) {
/*     */       
/* 242 */       ((DefaultTab)tab).addMember(name);
/* 243 */       this.chatters.put(Long.valueOf(id), name);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final long removeMember(String group, String name) {
/* 262 */     AbstractTab tab = getTab(group);
/*     */     
/* 264 */     if (tab instanceof DefaultTab) {
/*     */       
/* 266 */       ((DefaultTab)tab).removeMember(name);
/* 267 */       Long key = null;
/* 268 */       for (Map.Entry<Long, String> chatter : this.chatters.entrySet()) {
/*     */         
/* 270 */         if (((String)chatter.getValue()).equalsIgnoreCase(name)) {
/*     */           
/* 272 */           key = chatter.getKey();
/*     */           break;
/*     */         } 
/*     */       } 
/* 276 */       if (key != null) {
/*     */         
/* 278 */         this.chatters.remove(key);
/* 279 */         return key.longValue();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 294 */     for (AbstractTab tab : this.tabs.values())
/*     */     {
/* 296 */       tab.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   final void setTabbable(WurmTabbedWindow tabbable) {
/* 302 */     this.parent = tabbable;
/*     */   }
/*     */ 
/*     */   
/*     */   final void removeAllMembers() {
/* 307 */     for (AbstractTab tab : this.tabs.values()) {
/*     */       
/* 309 */       if (tab instanceof DefaultTab)
/*     */       {
/* 311 */         ((DefaultTab)tab).removeAllMembers();
/*     */       }
/*     */     } 
/* 314 */     this.chatters.clear();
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
/*     */ 
/*     */   
/*     */   public final boolean setCreatureAttitude(long id, int attitude) {
/* 328 */     String name = this.chatters.get(Long.valueOf(id));
/* 329 */     if (name != null) {
/*     */       
/* 331 */       Color colors = getAttitudeColor(attitude);
/*     */       
/* 333 */       for (AbstractTab tab : this.tabs.values()) {
/*     */         
/* 335 */         if (tab instanceof DefaultTab)
/*     */         {
/* 337 */           ((DefaultTab)tab).setMemberNameColor(name, colors.r, colors.g, colors.b);
/*     */         }
/*     */       } 
/*     */       
/* 341 */       return true;
/*     */     } 
/* 343 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private final Color getAttitudeColor(int attitude) {
/* 348 */     switch (attitude) {
/*     */       
/*     */       case 1:
/* 351 */         return OutlineColors.ALLY;
/*     */       case 7:
/* 353 */         return OutlineColors.FRIEND;
/*     */ 
/*     */ 
/*     */       
/*     */       case 5:
/* 358 */         return OutlineColors.ALLY;
/*     */       case 4:
/* 360 */         return OutlineColors.HOSTILE;
/*     */       case 3:
/* 362 */         return OutlineColors.GM;
/*     */       case 6:
/* 364 */         return OutlineColors.DEV;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 369 */     return NEUTRAL_COLOR;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 375 */     WurmComponent.hud.world.getServerConnection().sendmessage5(this.activeTab.name, input);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearAllWindows() {
/* 381 */     for (AbstractTab tab : this.tabs.values())
/*     */     {
/* 383 */       tab.clearTab();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearCurrentWindow() {
/* 390 */     if (this.activeTab == null) {
/*     */       
/* 392 */       System.out.println("Invalid clear, " + getName() + " has no active tab");
/*     */       
/*     */       return;
/*     */     } 
/* 396 */     this.activeTab.clearTab();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 402 */     return this.parent.name + "'s manager";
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean changeMemberColor(String name, String group, float r, float g, float b) {
/* 423 */     if (name != null) {
/*     */       
/* 425 */       if (name.length() > 1) {
/*     */         
/* 427 */         name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
/*     */       }
/*     */       else {
/*     */         
/* 431 */         name = name.toUpperCase();
/*     */       } 
/*     */       
/* 434 */       AbstractTab tab = getTab(group);
/* 435 */       if (tab instanceof DefaultTab) {
/*     */         
/* 437 */         ((DefaultTab)tab).setMemberNameColor(name, r, g, b);
/* 438 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 442 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HeadsUpDisplay getHud() {
/* 448 */     return WurmComponent.hud;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ChatPanelComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */