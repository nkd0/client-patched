/*     */ package com.wurmonline.client.plugins.irc;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.text.DateFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IrcChannel
/*     */ {
/*  19 */   final Map<String, IrcUser> users = new HashMap<>();
/*     */   
/*     */   private final String name;
/*     */   private final IrcWurmPlugin ircPlugin;
/*  23 */   private final DateFormat df = new SimpleDateFormat("HH:mm:ss");
/*     */ 
/*     */   
/*     */   IrcChannel(IrcWurmPlugin ircPlugin, String name) {
/*  27 */     this.ircPlugin = ircPlugin;
/*  28 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   void addUser(String nick) {
/*  33 */     if (!this.users.containsKey(nick)) {
/*     */       
/*  35 */       IrcUser user = new IrcUser(nick);
/*  36 */       this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, true));
/*  37 */       this.users.put(nick, user);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void addUser(IrcUser user) {
/*  43 */     String nick = user.getNick();
/*  44 */     if (this.users.containsKey(nick))
/*     */     {
/*  46 */       removeUser(nick);
/*     */     }
/*  48 */     this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, true));
/*  49 */     this.users.put(nick, user);
/*     */   }
/*     */ 
/*     */   
/*     */   void removeUser(String nick) {
/*  54 */     if (this.users.containsKey(nick)) {
/*     */       
/*  56 */       IrcUser user = this.users.remove(nick);
/*  57 */       this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, false));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void removeAll() {
/*  63 */     for (Iterator<String> it = this.users.keySet().iterator(); it.hasNext(); ) {
/*     */       
/*  65 */       String nick = it.next();
/*  66 */       IrcUser user = this.users.get(nick);
/*  67 */       this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, false));
/*     */     } 
/*  69 */     this.users.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   void rename(String oldNick, String newNick) {
/*  74 */     IrcUser user = this.users.remove(oldNick);
/*  75 */     this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, false));
/*  76 */     user.setNick(newNick);
/*  77 */     this.ircPlugin.addEvent(new IrcUserEvent(this.name, user, true));
/*  78 */     this.users.put(newNick, user);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMessage(float[] color, String string, boolean isChatMessage, boolean isQuery) {
/*  83 */     this.ircPlugin.addEvent(new IrcMessageEvent(this.name, color, Options.timestamps.value() ? (getTimePrefix() + string) : string, isChatMessage, isQuery));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMessage(List<MulticolorLineSegment> segments, boolean isChatMessage) {
/*  89 */     if (Options.timestamps.value()) {
/*     */       
/*  91 */       List<MulticolorLineSegment> segs = new ArrayList<>();
/*  92 */       segs.add(new MulticolorLineSegment(getTimePrefix(), (byte)0));
/*  93 */       for (MulticolorLineSegment s : segments)
/*  94 */         segs.add(s); 
/*  95 */       segments = segs;
/*     */     } 
/*     */     
/*  98 */     this.ircPlugin.addEvent(new IrcColoredMessageEvent(this.name, segments, isChatMessage));
/*     */   }
/*     */ 
/*     */   
/*     */   boolean containsUser(String nick) {
/* 103 */     return this.users.containsKey(nick);
/*     */   }
/*     */ 
/*     */   
/*     */   IrcUser getUser(String nick) {
/* 108 */     return this.users.get(nick);
/*     */   }
/*     */ 
/*     */   
/*     */   void setTopic(String topic) {
/* 113 */     this.ircPlugin.addEvent(new IrcTopicEvent(this.name, topic));
/*     */   }
/*     */ 
/*     */   
/*     */   String getTimePrefix() {
/* 118 */     return "[" + this.df.format(new Date(System.currentTimeMillis())) + "] ";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */