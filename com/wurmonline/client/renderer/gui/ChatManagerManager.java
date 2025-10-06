/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.settings.LiveLog;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.text.DateFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChatManagerManager
/*     */ {
/*     */   private static final String supportTabName = ":Support";
/*     */   private static final String friendTabName = ":Friends";
/*  23 */   private static final String[] eventTabNames = new String[] { ":Combat", ":Event", ":Friends", ":Help", ":Skills", ":System", ":Support", ":Logs" };
/*  24 */   private static final String[] nonDefaultTabs = new String[] { ":Friends", ":Support" };
/*  25 */   private static final String[] nonMuteTabs = new String[] { "MGMT", "Warn", "GM" };
/*  26 */   private static final String[] streamerHideTabs = new String[] { ":Friends", ":Support", "Debug", "MGMT", "GM", "Warn", "Roads", ":System" };
/*  27 */   public static final List<String> nonClearableTabs = Arrays.asList(new String[] { ":Friends", ":Support" });
/*  28 */   protected static final List<String> eventTabList = Arrays.asList(eventTabNames);
/*  29 */   protected static final List<String> nonDefaultTabsList = Arrays.asList(nonDefaultTabs);
/*  30 */   protected static final List<String> nonMuteTabsList = Arrays.asList(nonMuteTabs);
/*  31 */   protected static final List<String> streamerHideTabsList = Arrays.asList(streamerHideTabs);
/*     */   
/*     */   private final HeadsUpDisplay hud;
/*     */   
/*     */   private final WurmTabbedWindow chatWindow;
/*     */   
/*     */   private final WurmTabbedWindow eventWindow;
/*     */   
/*     */   private final WurmTabbedWindow friendWindow;
/*     */   private final WurmTabbedWindow ticketWindow;
/*     */   private AbstractTab friendsTab;
/*     */   private AbstractTab supportTab;
/*     */   private final ChatPanelComponent eventChatPanel;
/*     */   private final ChatPanelComponent chatChatPanel;
/*     */   private final ChatPanelComponent friendChatPanel;
/*     */   private final ChatPanelComponent ticketChatPanel;
/*     */   private final List<IrcWindowComponent> ircChatPanels;
/*     */   private final ChatFilter chatFilter;
/*  49 */   private static final DateFormat df = new SimpleDateFormat("HH:mm:ss");
/*     */ 
/*     */   
/*  52 */   private final Map<Long, Integer> attitudes = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public ChatManagerManager(HeadsUpDisplay hud, WurmTabbedWindow chatWindow, WurmTabbedWindow eventWindow, WurmTabbedWindow friendWindow, WurmTabbedWindow ticketWindow) {
/*  57 */     this.hud = hud;
/*  58 */     this.chatWindow = chatWindow;
/*  59 */     this.eventWindow = eventWindow;
/*  60 */     this.friendWindow = friendWindow;
/*  61 */     this.ticketWindow = ticketWindow;
/*  62 */     this.ircChatPanels = new ArrayList<>();
/*     */     
/*  64 */     this.chatFilter = new ChatFilter();
/*     */     
/*  66 */     this.chatChatPanel = new ChatPanelComponent(chatWindow, ":Local", false);
/*  67 */     this.eventChatPanel = new ChatPanelComponent(eventWindow, ":Event", false);
/*  68 */     this.friendChatPanel = new ChatPanelComponent(friendWindow);
/*  69 */     this.ticketChatPanel = new ChatPanelComponent(ticketWindow);
/*     */ 
/*     */     
/*  72 */     this.supportTab = this.eventChatPanel.getTab(":Support");
/*  73 */     this.friendsTab = this.eventChatPanel.getTab(":Friends");
/*     */     
/*  75 */     openFriends();
/*  76 */     openSupportTab();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearWindow(String window) {
/*  81 */     if (eventTabList.contains(window)) {
/*     */ 
/*     */       
/*  84 */       this.eventChatPanel.getTab(window).clearTab();
/*     */     }
/*     */     else {
/*     */       
/*  88 */       this.chatChatPanel.getTab(window).clearTab();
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
/*     */   public void textMessage(String context, float r, float g, float b, String message, boolean silent) {
/* 103 */     if (nonDefaultTabsList.contains(context)) {
/*     */       
/* 105 */       GameCrashedException.warn("Tried to add text message to nondefault tab");
/*     */       
/*     */       return;
/*     */     } 
/* 109 */     if (eventTabList.contains(context)) {
/*     */       
/* 111 */       if (Options.timestamps.value())
/*     */       {
/* 113 */         message = getTimePrefix() + message;
/*     */       }
/*     */       
/* 116 */       LiveLog.getEventLogger(context).println(message);
/* 117 */       this.eventChatPanel.addText(context, message, r, g, b, silent);
/*     */     }
/*     */     else {
/*     */       
/* 121 */       if (context.equalsIgnoreCase("MGMT"))
/*     */       {
/* 123 */         this.hud.setCanSeeMgmt(true);
/*     */       }
/* 125 */       Stats.messagesReceived.add(1);
/*     */       
/* 127 */       message = maybeCensor(message);
/*     */       
/* 129 */       if (Options.timestamps.value())
/*     */       {
/* 131 */         message = getTimePrefix() + message;
/*     */       }
/*     */       
/* 134 */       LiveLog.getOtherLogger(context).println(message);
/* 135 */       this.chatChatPanel.addText(context, message, r, g, b, silent);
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
/*     */   public void textMessage(String context, List<MulticolorLineSegment> segments, boolean silent) {
/* 147 */     if (nonDefaultTabsList.contains(context)) {
/*     */       return;
/*     */     }
/* 150 */     if (eventTabList.contains(context)) {
/*     */       
/* 152 */       if (Options.timestamps.value()) {
/*     */         
/* 154 */         List<MulticolorLineSegment> seg = new ArrayList<>();
/* 155 */         seg.add(new MulticolorLineSegment(getTimePrefix(), (byte)0));
/* 156 */         seg.addAll(segments);
/* 157 */         segments = seg;
/*     */       } 
/*     */       
/* 160 */       String text = "";
/* 161 */       for (MulticolorLineSegment s : segments) {
/* 162 */         text = text + s.getText();
/*     */       }
/* 164 */       LiveLog.getEventLogger(context).println(text);
/*     */       
/* 166 */       if ((context.equals(":Event") && (Options.multiColorUsage.value() == 0 || Options.multiColorUsage.value() == 1)) || (context
/* 167 */         .equals(":Combat") && (Options.multiColorUsage.value() == 0 || Options.multiColorUsage.value() == 2)))
/*     */       {
/* 169 */         for (MulticolorLineSegment s : segments) {
/* 170 */           s.setColor((byte)0);
/*     */         }
/*     */       }
/* 173 */       this.eventChatPanel.addText(context, segments, silent);
/*     */     }
/*     */     else {
/*     */       
/* 177 */       Stats.messagesReceived.add(1);
/*     */       
/* 179 */       if (Options.timestamps.value()) {
/*     */         
/* 181 */         List<MulticolorLineSegment> seg = new ArrayList<>();
/* 182 */         seg.add(new MulticolorLineSegment(getTimePrefix(), (byte)0));
/* 183 */         seg.addAll(segments);
/* 184 */         segments = seg;
/*     */       } 
/*     */       
/* 187 */       String text = "";
/* 188 */       for (MulticolorLineSegment s : segments) {
/* 189 */         text = text + s.getText();
/*     */       }
/* 191 */       LiveLog.getOtherLogger(context).println(text);
/* 192 */       this.chatChatPanel.addText(context, segments, silent);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String maybeCensor(String msg) {
/* 198 */     if (Options.chatCensor.value())
/*     */     {
/* 200 */       return this.chatFilter.filter(msg);
/*     */     }
/* 202 */     return msg;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final String getTimePrefix() {
/* 207 */     return "[" + df.format(new Date(System.currentTimeMillis())) + "] ";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCreature(String context, String name, long id) {
/* 213 */     if (Options.localInEvent.value() && context.equals(":Local")) {
/*     */       
/* 215 */       addCreature(":Event", name, id);
/* 216 */       addCreature(":Combat", name, id);
/* 217 */       addCreature(":Skills", name, id);
/*     */       
/*     */       return;
/*     */     } 
/* 221 */     Integer attitude = this.attitudes.get(Long.valueOf(id));
/*     */     
/* 223 */     if (eventTabList.contains(context)) {
/*     */       
/* 225 */       this.eventChatPanel.addMember(context, name, id);
/* 226 */       if (attitude != null) {
/* 227 */         this.eventChatPanel.setCreatureAttitude(id, attitude.intValue());
/*     */       }
/*     */     } else {
/*     */       
/* 231 */       this.chatChatPanel.addMember(context, name, id);
/* 232 */       if (attitude != null) {
/* 233 */         this.chatChatPanel.setCreatureAttitude(id, attitude.intValue());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeCreature(String context, String name) {
/*     */     long playerId;
/* 240 */     if (Options.localInEvent.value() && context.equals(":Local")) {
/*     */       
/* 242 */       removeCreature(":Event", name);
/* 243 */       removeCreature(":Combat", name);
/* 244 */       removeCreature(":Skills", name);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 249 */     if (eventTabList.contains(context)) {
/*     */       
/* 251 */       playerId = this.eventChatPanel.removeMember(context, name);
/*     */     }
/*     */     else {
/*     */       
/* 255 */       playerId = this.chatChatPanel.removeMember(context, name);
/*     */     } 
/*     */     
/* 258 */     this.attitudes.remove(Long.valueOf(playerId));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCreatureAttitude(long id, int attitude) {
/* 263 */     boolean creatureIsPlayer = this.chatChatPanel.setCreatureAttitude(id, attitude);
/* 264 */     creatureIsPlayer |= this.eventChatPanel.setCreatureAttitude(id, attitude);
/*     */ 
/*     */     
/* 267 */     if (creatureIsPlayer)
/*     */     {
/* 269 */       this.attitudes.put(Long.valueOf(id), Integer.valueOf(attitude));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void reconnected() {
/* 278 */     this.chatChatPanel.removeAllMembers();
/* 279 */     this.eventChatPanel.removeAllMembers();
/* 280 */     this.attitudes.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String message) {
/* 286 */     Stats.messagesSent.add(1);
/*     */     
/* 288 */     String input = message.trim();
/*     */     
/* 290 */     if (input.startsWith("/clear")) {
/*     */       
/* 292 */       String[] parts = input.split("\\s+");
/*     */       
/* 294 */       if (parts.length == 1) {
/*     */         
/* 296 */         this.chatWindow.getActiveManager().clearCurrentWindow();
/*     */       }
/* 298 */       else if (parts[1].equals("all")) {
/*     */         
/* 300 */         this.chatChatPanel.clearAllWindows();
/* 301 */         this.eventChatPanel.clearAllWindows();
/* 302 */         for (IrcWindowComponent irc : this.ircChatPanels)
/*     */         {
/* 304 */           irc.clearAllWindows();
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 309 */         String tabName = ":" + parts[1].substring(0, 1).toUpperCase() + parts[1].substring(1).toLowerCase();
/* 310 */         if (eventTabList.contains(tabName)) {
/*     */           
/* 312 */           this.eventChatPanel.getTab(tabName).clearTab();
/*     */         }
/*     */         else {
/*     */           
/* 316 */           textMessage(":Event", 1.0F, 0.5F, 0.03F, "No such event tab.", false);
/*     */         } 
/*     */       } 
/*     */       
/* 320 */       if (input.equalsIgnoreCase("/clear"))
/*     */       {
/* 322 */         this.chatWindow.getActiveManager().clearCurrentWindow();
/*     */       }
/* 324 */       else if (input.equalsIgnoreCase("/clear event"))
/*     */       {
/* 326 */         this.eventChatPanel.getTab(":Event").clearTab();
/*     */       }
/* 328 */       else if (input.equalsIgnoreCase("/clear combat"))
/*     */       {
/* 330 */         this.eventChatPanel.getTab(":Combat").clearTab();
/*     */       }
/* 332 */       else if (input.equalsIgnoreCase("/clear all"))
/*     */       {
/* 334 */         this.chatChatPanel.clearAllWindows();
/* 335 */         this.eventChatPanel.clearAllWindows();
/* 336 */         for (IrcWindowComponent irc : this.ircChatPanels)
/*     */         {
/* 338 */           irc.clearAllWindows();
/*     */         }
/*     */       }
/*     */     
/* 342 */     } else if (input.startsWith("/support") && !this.hud.world.getServerConnection().isDev()) {
/*     */       
/* 344 */       if (input.length() > 9)
/*     */       {
/* 346 */         this.hud.showSupportWindow(input.substring(9));
/*     */       }
/*     */       else
/*     */       {
/* 350 */         this.hud.showSupportWindow("");
/*     */       }
/*     */     
/* 353 */     } else if (input.length() > 0) {
/*     */       
/* 355 */       input = maybeCensor(input);
/* 356 */       this.chatWindow.getActiveManager().handleInput(input);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void addIrcWindow(String nick, String username, String server, int port, String password) {
/* 362 */     IrcWindowComponent ircWindow = new IrcWindowComponent(this, this.chatWindow, nick, username, server, port, password);
/* 363 */     this.ircChatPanels.add(ircWindow);
/*     */   }
/*     */ 
/*     */   
/*     */   void closeIrcWindow(IrcWindowComponent irc) {
/* 368 */     this.ircChatPanels.remove(irc);
/*     */   }
/*     */ 
/*     */   
/*     */   public void ircsay(String message) {
/* 373 */     if (this.ircChatPanels.isEmpty()) {
/*     */       
/* 375 */       System.out.println("No IRC window to use!");
/*     */       
/*     */       return;
/*     */     } 
/* 379 */     ((IrcWindowComponent)this.ircChatPanels.get(this.ircChatPanels.size() - 1)).handleInput(message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void paintPersonTalkingDifferentColorInChat(String name, float level) {
/* 390 */     if (level < 120.0F) {
/*     */       
/* 392 */       this.chatChatPanel.changeMemberColor(name, ":Local", level / 120.0F, 1.0F, 0.0F);
/*     */     }
/*     */     else {
/*     */       
/* 396 */       this.chatChatPanel.changeMemberColor(name, ":Local", 1.0F, 1.0F, 0.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void openFriends() {
/* 402 */     if (!this.friendsTab.isFloating() && !this.eventChatPanel.containsTab(this.friendsTab)) {
/*     */       
/* 404 */       this.eventChatPanel.addTab(":Friends", this.friendsTab);
/* 405 */       this.friendsTab.open();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleFloatFriends() {
/* 411 */     if (this.friendsTab.isFloating()) {
/*     */ 
/*     */       
/* 414 */       this.hud.hideFriendWindow();
/* 415 */       this.friendWindow.removeTab(this.friendsTab.tabButton, this.friendChatPanel);
/* 416 */       this.friendChatPanel.removeTab(":Friends");
/*     */       
/* 418 */       this.friendsTab.changeOwner(this.eventChatPanel, true);
/*     */       
/* 420 */       this.eventChatPanel.addTab(":Friends", this.friendsTab);
/* 421 */       this.eventWindow.addTab(this.friendsTab.tabButton, this.eventChatPanel);
/* 422 */       this.hud.setActiveWindow(this.eventWindow);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 427 */       this.eventWindow.removeTab(this.friendsTab.tabButton, this.eventChatPanel);
/* 428 */       this.eventChatPanel.removeTab(":Friends");
/*     */       
/* 430 */       this.friendChatPanel.addDefaultTab(":Friends", this.friendsTab);
/* 431 */       this.friendWindow.addTab(this.friendsTab.tabButton, this.friendChatPanel);
/*     */       
/* 433 */       this.friendsTab.changeOwner(this.friendChatPanel, false);
/*     */       
/* 435 */       this.hud.showFriendWindow();
/* 436 */       this.eventWindow.gotoNextTab();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void openSupportTab() {
/* 442 */     if (!this.supportTab.isFloating() && !this.eventChatPanel.containsTab(this.supportTab)) {
/*     */       
/* 444 */       this.eventChatPanel.addTab(":Support", this.supportTab);
/* 445 */       this.supportTab.open();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyTicket() {
/* 451 */     this.supportTab.copyTicket();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleFloatSupport() {
/* 456 */     if (this.supportTab.isFloating()) {
/*     */ 
/*     */       
/* 459 */       this.hud.hideTicketWindow();
/* 460 */       this.ticketWindow.removeTab(this.supportTab.tabButton, this.ticketChatPanel);
/* 461 */       this.ticketChatPanel.removeTab(":Support");
/*     */       
/* 463 */       this.supportTab.changeOwner(this.eventChatPanel, true);
/*     */       
/* 465 */       this.eventChatPanel.addTab(":Support", this.supportTab);
/* 466 */       this.eventWindow.addTab(this.supportTab.tabButton, this.eventChatPanel);
/* 467 */       this.hud.setActiveWindow(this.eventWindow);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 472 */       this.eventWindow.removeTab(this.supportTab.tabButton, this.eventChatPanel);
/* 473 */       this.eventChatPanel.removeTab(":Support");
/*     */       
/* 475 */       this.ticketChatPanel.addDefaultTab(":Support", this.supportTab);
/* 476 */       this.ticketWindow.addTab(this.supportTab.tabButton, this.ticketChatPanel);
/*     */       
/* 478 */       this.supportTab.changeOwner(this.ticketChatPanel, false);
/*     */       
/* 480 */       this.hud.showTicketWindow();
/* 481 */       this.eventWindow.gotoNextTab();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public HeadsUpDisplay getHud() {
/* 487 */     return this.hud;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStreamerMode(boolean mode) {
/* 492 */     for (String str : streamerHideTabs) {
/*     */       
/* 494 */       if (this.eventChatPanel.getTabNoCreate(str) != null)
/* 495 */         this.eventChatPanel.getTabNoCreate(str).setHidden(mode); 
/* 496 */       if (this.chatChatPanel.getTabNoCreate(str) != null)
/* 497 */         this.chatChatPanel.getTabNoCreate(str).setHidden(mode); 
/* 498 */       if (this.friendChatPanel.getTabNoCreate(str) != null)
/* 499 */         this.friendChatPanel.getTabNoCreate(str).setHidden(mode); 
/* 500 */       if (this.ticketChatPanel.getTabNoCreate(str) != null)
/* 501 */         this.ticketChatPanel.getTabNoCreate(str).setHidden(mode); 
/*     */     } 
/* 503 */     this.eventWindow.layoutChildren();
/* 504 */     this.chatWindow.layoutChildren();
/* 505 */     this.friendWindow.layoutChildren();
/* 506 */     this.ticketWindow.layoutChildren();
/*     */     
/* 508 */     this.chatWindow.layout();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ChatManagerManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */