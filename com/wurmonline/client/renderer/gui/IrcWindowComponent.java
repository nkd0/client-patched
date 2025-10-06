/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.plugins.irc.IrcEvent;
/*     */ import com.wurmonline.client.plugins.irc.IrcUser;
/*     */ import com.wurmonline.client.plugins.irc.IrcWurmPlugin;
/*     */ import com.wurmonline.client.settings.LiveLog;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class IrcWindowComponent
/*     */   extends ChatPanelComponent
/*     */ {
/*     */   private final String server;
/*     */   private final ChatManagerManager manager;
/*     */   private AbstractTab lastActiveTab;
/*     */   private final IrcWurmPlugin plugin;
/*     */   private static final int TICKS_BETWEEN_PINGS = 1440;
/*  24 */   private int ticksUntilPing = 1440;
/*     */ 
/*     */ 
/*     */   
/*     */   IrcWindowComponent(ChatManagerManager manager, WurmTabbedWindow owner, String nick, String username, String server, int port, String password) {
/*  29 */     super(owner, ":Server", true);
/*     */     
/*  31 */     this.manager = manager;
/*  32 */     this.server = server;
/*     */     
/*  34 */     this.plugin = new IrcWurmPlugin(nick, username, server, port, password);
/*  35 */     this.plugin.connect();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setActiveTab(AbstractTab tab, boolean closeable) {
/*  41 */     super.setActiveTab(tab, closeable);
/*  42 */     this.lastActiveTab = tab;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeTab(AbstractTab tab) {
/*  48 */     super.closeTab(tab);
/*     */     
/*  50 */     if (tab == this.defaultTab) {
/*     */       
/*  52 */       this.plugin.disconnect();
/*  53 */       this.parent.removeManager(this);
/*  54 */       this.manager.closeIrcWindow(this);
/*     */ 
/*     */     
/*     */     }
/*  58 */     else if (tab.name.charAt(0) == '#') {
/*     */       
/*  60 */       this.plugin.tabClosed(tab.name);
/*     */     }  } public void addMessage(float[] color, String channel, String message, boolean isChatMessage, boolean isQuery) {
/*     */     boolean bool2;
/*     */     int j;
/*     */     boolean bool1;
/*     */     int i;
/*     */     boolean silent;
/*  67 */     float r = color[0];
/*  68 */     float g = color[1];
/*  69 */     float b = color[2];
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
/*  89 */     switch (Options.ircNotifications.value()) {
/*     */       
/*     */       case 0:
/*  92 */         bool2 = false;
/*     */         break;
/*     */       case 1:
/*  95 */         bool2 = !isChatMessage;
/*  96 */         j = bool2 & (!isQuery ? 1 : 0);
/*     */         break;
/*     */       case 2:
/*  99 */         bool1 = (!isChatMessage || message.indexOf(this.plugin.getCurrentNick()) == -1);
/* 100 */         i = bool1 & (!isQuery ? 1 : 0);
/*     */         break;
/*     */       default:
/* 103 */         silent = false;
/*     */         break;
/*     */     } 
/* 106 */     if (channel.equals(":Server"))
/*     */     {
/* 108 */       channel = this.defaultTab.name;
/*     */     }
/*     */     
/* 111 */     if (channel.equals("::"))
/*     */     {
/* 113 */       channel = this.lastActiveTab.name;
/*     */     }
/*     */     
/* 116 */     if (Options.timestamps.value())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       LiveLog.getIrcLogger(this.server + "." + channel).println(message);
/*     */     }
/*     */     
/* 125 */     if (!getTab(channel).isOpened()) {
/* 126 */       getTab(channel).open();
/*     */     }
/* 128 */     if (getTab(channel) instanceof DefaultTab) {
/*     */       
/* 130 */       ((DefaultTab)getTab(channel)).addLine(message, r, g, b, silent);
/*     */     }
/*     */     else {
/*     */       
/* 134 */       GameCrashedException.warn("Tried to add irc message to nondefault tab.");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addMessage(String channel, List<MulticolorLineSegment> segments, boolean isChatMessage) {
/*     */     boolean silent;
/* 140 */     String plainText = "";
/* 141 */     for (MulticolorLineSegment seg : segments)
/*     */     {
/* 143 */       plainText = plainText + seg.getText();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 148 */     switch (Options.ircNotifications.value()) {
/*     */       
/*     */       case 0:
/* 151 */         silent = false;
/*     */         break;
/*     */       case 1:
/* 154 */         silent = !isChatMessage;
/*     */         break;
/*     */       case 2:
/* 157 */         silent = (!isChatMessage || plainText.indexOf(this.plugin.getCurrentNick()) == -1);
/*     */         break;
/*     */       default:
/* 160 */         silent = false;
/*     */         break;
/*     */     } 
/* 163 */     if (channel.equals(":Server"))
/*     */     {
/* 165 */       channel = this.defaultTab.name;
/*     */     }
/*     */     
/* 168 */     if (channel.equals("::"))
/*     */     {
/* 170 */       channel = this.lastActiveTab.name;
/*     */     }
/*     */     
/* 173 */     if (Options.timestamps.value())
/*     */     {
/* 175 */       LiveLog.getIrcLogger(this.server + "." + channel).println(plainText);
/*     */     }
/*     */     
/* 178 */     if (!getTab(channel).isOpened()) {
/* 179 */       getTab(channel).open();
/*     */     }
/* 181 */     if (getTab(channel) instanceof DefaultTab) {
/*     */       
/* 183 */       ((DefaultTab)getTab(channel)).addLine(segments, silent);
/*     */     }
/*     */     else {
/*     */       
/* 187 */       GameCrashedException.warn("Tried to add irc message to nondefault tab.");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addUser(String channel, IrcUser user) {
/* 193 */     if (getTab(channel) instanceof DefaultTab) {
/*     */       
/* 195 */       DefaultTab tab = (DefaultTab)getTab(channel);
/* 196 */       float[] color = user.getColor();
/* 197 */       tab.addMember(user.getName());
/* 198 */       tab.setMemberNameColor(user.getName(), color[0], color[1], color[2]);
/*     */     } else {
/*     */       
/* 201 */       GameCrashedException.warn("Tried to add irc member to nondefault tab.");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeUser(String channel, IrcUser user) {
/* 206 */     if (getTab(channel) instanceof DefaultTab) {
/* 207 */       ((DefaultTab)getTab(channel)).removeMember(user.getName());
/*     */     } else {
/* 209 */       GameCrashedException.warn("Tried to remove irc member to nondefault tab.");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 215 */     super.gameTick();
/*     */     
/* 217 */     this.ticksUntilPing--;
/* 218 */     if (this.ticksUntilPing <= 0) {
/*     */       
/* 220 */       this.plugin.sendPing();
/* 221 */       this.ticksUntilPing = 1440;
/*     */     } 
/*     */     
/* 224 */     List<IrcEvent> events = this.plugin.getEvents();
/* 225 */     for (int i = 0; i < events.size(); i++) {
/*     */       
/* 227 */       IrcEvent ircEvent = events.get(i);
/* 228 */       ircEvent.process(this);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 235 */     Stats.messagesSent.add(1);
/* 236 */     input = input.trim();
/* 237 */     if (input.length() > 0) {
/*     */       
/* 239 */       String channel = this.lastActiveTab.name;
/* 240 */       this.plugin.processUserInput(channel, input);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTopic(String channel, String topic) {
/* 246 */     getTab(channel).setHeading(topic);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\IrcWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */