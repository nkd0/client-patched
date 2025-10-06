/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class DefaultTab
/*     */   extends AbstractTab
/*     */ {
/*     */   private final WurmTextPanel textList;
/*     */   private final WurmScrollPanel textListScrollPanel;
/*     */   private final WurmTextPanel memberList;
/*     */   private final WurmScrollPanel memberListScrollPanel;
/*     */   private boolean hasNewMessages;
/*  27 */   private int blinkTicks = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   protected DefaultTab(ChatManager owner, String name, boolean closeable, float r, float g, float b) {
/*  32 */     this.owner = owner;
/*  33 */     this.name = name;
/*  34 */     this.closeable = closeable;
/*  35 */     this.closed = true;
/*     */     
/*  37 */     this.tabButton = new TabButton(this, name);
/*  38 */     this.tabButton.setColor(r, g, b);
/*  39 */     this.tabButton.setButtonListener(this);
/*     */     
/*  41 */     this.textList = new WurmTextPanel(name + " tab's text panel", true);
/*  42 */     this.textList.maxLines = 500;
/*  43 */     this.textListScrollPanel = new WurmScrollPanel(name + " tab's text scroller", this.textList, false, true);
/*  44 */     this.textListScrollPanel.setColor(r, g, b);
/*  45 */     this.textListScrollPanel.stickyBottom = true;
/*     */     
/*  47 */     this.memberList = new UserListPanel();
/*  48 */     this.memberListScrollPanel = new WurmScrollPanel(name + " tab's user scroller", this.memberList);
/*  49 */     this.memberListScrollPanel.setColor(r, g, b);
/*  50 */     this.memberListScrollPanel.setSize(100, 160);
/*     */     
/*  52 */     this.panel = new WurmBorderPanel(name + " tab's wrapper");
/*  53 */     this.panel.setColor(r, g, b);
/*  54 */     this.panel.setComponent(this.textListScrollPanel, 4);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void select() {
/*  60 */     if (this.owner.getActiveTab() == this) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  66 */     if (this.closed)
/*     */     {
/*  68 */       open();
/*     */     }
/*     */     
/*  71 */     this.owner.setActiveTab(this, this.closeable);
/*     */     
/*  73 */     this.tabButton.setDown(true);
/*  74 */     this.textListScrollPanel.scrollDownToBottom();
/*     */ 
/*     */     
/*  77 */     if (this.hasNewMessages && !this.owner.isMinimized())
/*     */     {
/*  79 */       this.hasNewMessages = false;
/*     */     }
/*     */     
/*  82 */     if (!this.hasNewMessages)
/*     */     {
/*  84 */       this.tabButton.setNormalColor();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void unselect() {
/*  91 */     if (this.owner.getActiveTab() != this) {
/*     */       
/*  93 */       GameCrashedException.warn("Tab " + this.name + " unselected while inactive.");
/*     */       
/*     */       return;
/*     */     } 
/*  97 */     this.tabButton.setDown(false);
/*     */     
/*  99 */     if (!this.hasNewMessages)
/*     */     {
/* 101 */       this.tabButton.setNormalColor();
/*     */     }
/* 103 */     if (Options.markTextRead.value())
/*     */     {
/* 105 */       this.textList.markRead();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void open() {
/* 112 */     this.owner.openTab(this);
/* 113 */     this.closed = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 119 */     this.hasNewMessages = false;
/* 120 */     this.closed = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 127 */     if (this.hasNewMessages && this.tabButton.isDown && !this.owner.isMinimized()) {
/*     */       
/* 129 */       this.hasNewMessages = false;
/* 130 */       this.tabButton.setNormalColor();
/*     */     } 
/*     */     
/* 133 */     if (this.hasNewMessages && this.blinkTicks > 0) {
/*     */       
/* 135 */       this.blinkTicks--;
/*     */       
/* 137 */       if ((this.blinkTicks / 8 & 0x1) == 0) {
/*     */         
/* 139 */         this.tabButton.setAttentionColor();
/*     */       }
/*     */       else {
/*     */         
/* 143 */         this.tabButton.setNormalColor();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCloseable() {
/* 152 */     return this.closeable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeading(String text) {
/* 158 */     this.panel.setComponent(new WurmLabel(text), 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void addLine(String aText, float r, float g, float b, boolean silent) {
/* 164 */     this.textList.addLine(aText, r, g, b);
/*     */     
/* 166 */     if (this.closed && !silent)
/*     */     {
/* 168 */       open();
/*     */     }
/*     */     
/* 171 */     if ((!this.tabButton.isDown() || this.owner.isMinimized()) && !this.hasNewMessages && !silent) {
/*     */       
/* 173 */       if (Options.playPMAlert.value() && this.name.contains("PM:")) {
/*     */         
/* 175 */         String sender = "";
/*     */ 
/*     */         
/* 178 */         Pattern pattern = Pattern.compile("<([A-Za-z].+)>");
/* 179 */         Matcher matcher = pattern.matcher(aText);
/* 180 */         if (matcher.find())
/* 181 */           sender = matcher.group(1); 
/* 182 */         String playerName = (this.owner.getHud()).world.getPlayer().getPlayerName();
/*     */         
/* 184 */         if (!sender.isEmpty() && !sender.equalsIgnoreCase(playerName))
/* 185 */           (this.owner.getHud()).world.getSoundEngine().play("sound.notification", (SoundSource)(this.owner.getHud()).world.getPlayer().getPos(), 1.0F, 1.0F, 1.0F, true, false); 
/*     */       } 
/* 187 */       this.hasNewMessages = true;
/* 188 */       this.blinkTicks = 80;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addLine(String aText, float r, float g, float b, boolean silent, boolean openTabEvenIfSilent) {
/* 197 */     this.textList.addLine(aText, r, g, b);
/*     */     
/* 199 */     if (this.closed && (!silent || openTabEvenIfSilent))
/*     */     {
/* 201 */       open();
/*     */     }
/*     */     
/* 204 */     if ((!this.tabButton.isDown() || this.owner.isMinimized()) && !this.hasNewMessages && !silent) {
/*     */       
/* 206 */       this.hasNewMessages = true;
/* 207 */       this.blinkTicks = 80;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void addLine(List<MulticolorLineSegment> segments, boolean silent) {
/* 213 */     this.textList.addLine(segments);
/*     */     
/* 215 */     if (this.closed && !silent)
/*     */     {
/* 217 */       open();
/*     */     }
/*     */     
/* 220 */     if ((!this.tabButton.isDown() || this.owner.isMinimized()) && !this.hasNewMessages && !silent) {
/*     */       
/* 222 */       this.hasNewMessages = true;
/* 223 */       this.blinkTicks = 80;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addLine(List<MulticolorLineSegment> segments, boolean silent, boolean openTabEvenIfSilent) {
/* 232 */     this.textList.addLine(segments);
/*     */     
/* 234 */     if (this.closed && (!silent || openTabEvenIfSilent))
/*     */     {
/* 236 */       open();
/*     */     }
/*     */     
/* 239 */     if ((!this.tabButton.isDown() || this.owner.isMinimized()) && !this.hasNewMessages && !silent) {
/*     */       
/* 241 */       this.hasNewMessages = true;
/* 242 */       this.blinkTicks = 80;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addMember(String uname) {
/* 253 */     if (this.memberList.contains(uname)) {
/*     */       
/* 255 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 257 */         System.out.println("Warning: " + uname + " added to " + this.name + ", but was already listed.");
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 262 */       this.memberList.addLine(uname);
/*     */       
/* 264 */       updateMemberList();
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
/*     */   void setMemberNameColor(String userName, float nr, float ng, float nb) {
/* 281 */     if (this.memberList.contains(userName)) {
/*     */       
/* 283 */       this.memberList.removeLine(userName);
/* 284 */       this.memberList.addLine(userName, nr, ng, nb);
/* 285 */       this.memberList.sort();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void removeMember(String aName) {
/* 291 */     if (!this.memberList.contains(aName)) {
/*     */       
/* 293 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 295 */         System.out.println("Warning: " + aName + " removed from " + this.name + ", but wasn't listed.");
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 300 */       this.memberList.removeLine(aName);
/*     */       
/* 302 */       if (this.memberList.isEmpty()) updateMemberList();
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   void removeAllMembers() {
/* 308 */     this.memberList.removeAllLines();
/* 309 */     updateMemberList();
/*     */   }
/*     */ 
/*     */   
/*     */   void removeAllLines() {
/* 314 */     this.textList.removeAllLines();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateMemberList() {
/* 323 */     if (this.memberList.isEmpty()) {
/*     */       
/* 325 */       this.panel.setComponent((FlexComponent)null, 1);
/*     */     }
/*     */     else {
/*     */       
/* 329 */       this.memberList.sort();
/* 330 */       this.panel.setComponent(this.memberListScrollPanel, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buttonPressed(WButton button) {
/* 337 */     select();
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
/* 349 */     return !this.closed;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIsMuteable(boolean isMuteable) {
/* 355 */     this.textList.setIsMutable(isMuteable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearTab() {
/* 361 */     this.textList.removeAllLines();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\DefaultTab.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */