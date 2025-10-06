/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.Friend;
/*     */ import com.wurmonline.client.game.FriendsListener;
/*     */ import com.wurmonline.client.game.FriendsManager;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.settings.LiveLog;
/*     */ import com.wurmonline.shared.constants.PlayerOnlineStatus;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
/*     */ import java.util.Map;
/*     */ import java.util.TreeMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class FriendsTab
/*     */   extends AbstractTab
/*     */   implements FriendsListener
/*     */ {
/*     */   private final WurmTreeList<FriendTreeListItem> listComponent;
/*     */   private final Map<String, FriendTreeListItem> listMap;
/*     */   private final WurmTextPanel textPanel;
/*     */   private boolean hasNewMessages;
/*  29 */   private int blinkTicks = 0;
/*     */ 
/*     */   
/*     */   protected FriendsTab(ChatManager owner, String name, boolean closeable) {
/*  33 */     this.owner = owner;
/*  34 */     this.name = name;
/*  35 */     this.closeable = closeable;
/*  36 */     this.closed = true;
/*  37 */     this.floatable = true;
/*     */     
/*  39 */     this.tabButton = new TabButton(this, name);
/*  40 */     this.tabButton.setNormalColor();
/*  41 */     this.tabButton.setButtonListener(this);
/*     */     
/*  43 */     int colWidth = TextFont.getText().getWidth(PlayerOnlineStatus.OTHER_SERVER.getName());
/*  44 */     int[] colWidths = { colWidth };
/*  45 */     String[] colNames = { "Status" };
/*     */     
/*  47 */     this.listComponent = new WurmTreeList<>("Friends treelist", colWidths, colNames);
/*  48 */     this.listComponent.hasImpColumn = false;
/*  49 */     this.listComponent.setKeepAutoSorted(true);
/*  50 */     this.listComponent.setSortOn(0);
/*     */     
/*  52 */     this.textPanel = new WurmTextPanel();
/*     */     
/*  54 */     WurmScrollPanel textPanelScroll = new WurmScrollPanel(this.textPanel, false, true);
/*  55 */     textPanelScroll.stickyBottom = true;
/*     */     
/*  57 */     this.panel = new WurmBorderPanel(name + " tab's wrapper");
/*  58 */     this.panel.setComponent(this.listComponent, 1);
/*  59 */     this.listComponent.setSize(200, 0);
/*  60 */     this.panel.setComponent(textPanelScroll, 4);
/*     */     
/*  62 */     this.listMap = new TreeMap<>();
/*     */     
/*  64 */     reloadFriends();
/*  65 */     FriendsManager.getInstance().registerListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void select() {
/*  71 */     if (this.owner.getActiveTab() == this) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  77 */     if (this.closed)
/*     */     {
/*  79 */       open();
/*     */     }
/*     */     
/*  82 */     this.owner.setActiveTab(this, this.closeable);
/*     */     
/*  84 */     this.tabButton.setDown(true);
/*     */     
/*  86 */     if (this.hasNewMessages && !this.owner.isMinimized())
/*     */     {
/*  88 */       this.hasNewMessages = false;
/*     */     }
/*     */     
/*  91 */     if (!this.hasNewMessages)
/*     */     {
/*  93 */       this.tabButton.setNormalColor();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void unselect() {
/* 100 */     if (this.owner.getActiveTab() != this) {
/*     */       
/* 102 */       GameCrashedException.warn("Tab " + this.name + " unselected while inactive.");
/*     */       
/*     */       return;
/*     */     } 
/* 106 */     this.tabButton.setDown(false);
/*     */     
/* 108 */     if (!this.hasNewMessages)
/*     */     {
/* 110 */       this.tabButton.setNormalColor();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void open() {
/* 117 */     this.owner.openTab(this);
/* 118 */     this.closed = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 124 */     this.closed = true;
/* 125 */     this.hasNewMessages = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 131 */     if (this.hasNewMessages && this.tabButton.isDown && !this.owner.isMinimized()) {
/*     */       
/* 133 */       this.hasNewMessages = false;
/* 134 */       this.tabButton.setNormalColor();
/*     */     } 
/*     */     
/* 137 */     if (this.hasNewMessages && this.blinkTicks > 0) {
/*     */       
/* 139 */       this.blinkTicks--;
/*     */       
/* 141 */       if ((this.blinkTicks / 8 & 0x1) == 0) {
/*     */         
/* 143 */         this.tabButton.setAttentionColor();
/*     */       }
/*     */       else {
/*     */         
/* 147 */         this.tabButton.setNormalColor();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCloseable() {
/* 156 */     return this.closeable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeading(String text) {
/* 162 */     this.panel.setComponent(new WurmLabel(text), 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buttonPressed(WButton button) {
/* 168 */     select();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOpened() {
/* 180 */     return !this.closed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearTab() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void toggleFloat() {
/* 192 */     this.owner.getHud().toggleFloatFriends();
/* 193 */     this.floating = !this.floating;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeOwner(ChatManager cm, boolean aClosable) {
/* 199 */     this.owner = cm;
/* 200 */     this.owner.setActiveTab(this, aClosable);
/* 201 */     this.tabButton.setDown(true);
/* 202 */     this.tabButton.setNormalColor();
/*     */   }
/*     */ 
/*     */   
/*     */   private void reloadFriends() {
/* 207 */     this.listComponent.clear();
/*     */     
/* 209 */     for (Friend f : FriendsManager.getInstance().getFriends()) {
/*     */       
/* 211 */       FriendTreeListItem item = new FriendTreeListItem(this.owner.getHud(), f);
/* 212 */       this.listMap.put(f.getName(), item);
/* 213 */       this.listComponent.addTreeListItem(item, (FriendTreeListItem)null);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void friendUpdated(Friend friend) {
/* 220 */     reloadFriends();
/* 221 */     this.hasNewMessages = true;
/* 222 */     this.blinkTicks = 80;
/*     */     
/* 224 */     String line = getStatusChangeText(friend, "has");
/* 225 */     String outLine = ChatManagerManager.getTimePrefix() + friend.getName() + line;
/* 226 */     this.textPanel.addLine(outLine);
/* 227 */     sendEventMessage(friend.getName() + line);
/* 228 */     LiveLog.getEventLogger(":Friends").println(outLine);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void friendRemoved(Friend friend) {
/* 234 */     reloadFriends();
/* 235 */     this.hasNewMessages = true;
/* 236 */     this.blinkTicks = 80;
/*     */     
/* 238 */     String line = " is no longer your friend.";
/* 239 */     String outLine = ChatManagerManager.getTimePrefix() + friend.getName() + " is no longer your friend.";
/* 240 */     this.textPanel.addLine(outLine);
/* 241 */     sendEventMessage(friend.getName() + " is no longer your friend.");
/* 242 */     LiveLog.getEventLogger(":Friends").println(outLine);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void friendAdded(Friend friend) {
/* 248 */     reloadFriends();
/* 249 */     this.hasNewMessages = true;
/* 250 */     this.blinkTicks = 80;
/*     */     
/* 252 */     if (friend.getStatus() == PlayerOnlineStatus.OFFLINE) {
/*     */       return;
/*     */     }
/* 255 */     String line = getStatusChangeText(friend, "is");
/* 256 */     String outLine = ChatManagerManager.getTimePrefix() + friend.getName() + line;
/* 257 */     this.textPanel.addLine(outLine);
/* 258 */     sendEventMessage(friend.getName() + line);
/* 259 */     LiveLog.getEventLogger(":Friends").println(outLine);
/*     */   }
/*     */ 
/*     */   
/*     */   private void sendEventMessage(String message) {
/* 264 */     this.owner.getHud().textMessage(":Event", 0.4F, 0.72F, 0.47F, message);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearFriendsList() {
/* 270 */     reloadFriends();
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getStatusChangeText(Friend friend, String has) {
/* 275 */     switch (friend.getStatus()) {
/*     */       
/*     */       case DELETE_ME:
/* 278 */         return null;
/*     */       case LOST_LINK:
/* 280 */         return " lost link.";
/*     */       case OFFLINE:
/* 282 */         return " left the world.";
/*     */       case ONLINE:
/* 284 */         return " " + has + " logged in on " + friend.getServerName() + ".";
/*     */       case OTHER_SERVER:
/* 286 */         return null;
/*     */     } 
/*     */     
/* 289 */     return " is now stuck in the limbo.";
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class FriendTreeListItem
/*     */     extends TreeListItem
/*     */   {
/*     */     private static final int STATUS = 0;
/*     */     final Friend friend;
/* 298 */     private final float[] color = new float[] { 1.0F, 1.0F, 1.0F };
/*     */     
/*     */     private final HeadsUpDisplay hud;
/*     */     
/*     */     public FriendTreeListItem(HeadsUpDisplay hud, Friend friend) {
/* 303 */       this.friend = friend;
/* 304 */       this.hud = hud;
/* 305 */       update();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String getName() {
/* 311 */       return this.friend.getName();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/* 317 */       switch (param) {
/*     */         
/*     */         case 0:
/* 320 */           return this.friend.getStatus().getName();
/*     */       } 
/* 322 */       return "";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(TreeListItem item, int sortOn) {
/* 329 */       if (!(item instanceof FriendTreeListItem)) {
/*     */         
/* 331 */         GameCrashedException.warn("Incompatible ITLI comparison");
/* 332 */         return 0;
/*     */       } 
/*     */       
/* 335 */       FriendTreeListItem other = (FriendTreeListItem)item;
/*     */       
/* 337 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/* 340 */           return getName().compareToIgnoreCase(other.getName());
/*     */         case 0:
/* 342 */           return this.friend.getStatus().compareTo((Enum)other.friend.getStatus());
/*     */       } 
/* 344 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getSecondaryR(int column) {
/* 351 */       return this.color[0];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float getSecondaryG(int column) {
/* 357 */       return this.color[1];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float getSecondaryB(int column) {
/* 363 */       return this.color[2];
/*     */     }
/*     */ 
/*     */     
/*     */     public void setColor(float[] color) {
/* 368 */       this.color[0] = color[0];
/* 369 */       this.color[1] = color[1];
/* 370 */       this.color[2] = color[2];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void update() {
/*     */       float[] c;
/* 377 */       switch (this.friend.getStatus()) {
/*     */ 
/*     */         
/*     */         case LOST_LINK:
/* 381 */           c = ColorDefinitions.COLOR_ORANGE;
/*     */           break;
/*     */         case OFFLINE:
/* 384 */           c = ColorDefinitions.COLOR_RED;
/*     */           break;
/*     */         case ONLINE:
/* 387 */           c = ColorDefinitions.COLOR_GREEN;
/*     */           break;
/*     */         case OTHER_SERVER:
/* 390 */           c = ColorDefinitions.COLOR_CYAN;
/*     */           break;
/*     */ 
/*     */         
/*     */         default:
/* 395 */           c = ColorDefinitions.COLOR_ERROR;
/*     */           break;
/*     */       } 
/*     */       
/* 399 */       setColor(c);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pickData) {
/* 405 */       if (this.friend.getStatus() == PlayerOnlineStatus.OFFLINE)
/* 406 */         pickData.addText("Last seen: " + this.friend.getLastLoginAsText()); 
/* 407 */       pickData.addText("Current server: " + this.friend.getServerName());
/* 408 */       if (this.friend.getNote().length() > 0) {
/* 409 */         pickData.addText("[" + this.friend.getNote() + "]");
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void rightClick(int x, int y) {
/* 415 */       WurmPopup popup = new WurmPopup("friend_menu", this.friend.getName(), x, y);
/* 416 */       popup.addSeparator();
/*     */       
/* 418 */       if (this.friend.getStatus() == PlayerOnlineStatus.ONLINE || this.friend.getStatus() == PlayerOnlineStatus.OTHER_SERVER) {
/*     */         
/* 420 */         popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Open chat", null)
/*     */             {
/*     */               
/*     */               protected void handleLeftClick()
/*     */               {
/* 425 */                 hud.openChat(FriendsTab.FriendTreeListItem.this.friend.getName());
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 430 */       WurmPopup popup_opt = new WurmPopup("friend_submenu");
/* 431 */       popup_opt.getClass(); popup_opt.addButton(new WurmPopup.WPopupLiveButton(popup_opt, "Remove", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 436 */               hud.getWorld().getServerConnection().sendmessage5(":Local", "/remove " + FriendsTab.FriendTreeListItem.this.friend.getName());
/*     */             }
/*     */           });
/*     */       
/* 440 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupDeadButton(popup, "Options", popup_opt));
/*     */       
/* 442 */       this.hud.showPopupComponent(popup);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\FriendsTab.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */