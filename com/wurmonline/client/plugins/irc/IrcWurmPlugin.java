/*     */ package com.wurmonline.client.plugins.irc;
/*     */ 
/*     */ import com.wurmonline.client.settings.ColorDefinitions;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.io.IOException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Random;
/*     */ import org.schwering.irc.lib.IRCConnection;
/*     */ import org.schwering.irc.lib.IRCEventListener;
/*     */ import org.schwering.irc.lib.IRCModeParser;
/*     */ import org.schwering.irc.lib.IRCUser;
/*     */ import org.schwering.irc.lib.IRCUtil;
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
/*     */ public class IrcWurmPlugin
/*     */   implements IRCEventListener
/*     */ {
/*     */   public static final String ACTIVE_CHANNEL = "::";
/*     */   public static final String STATUS_CHANNEL = ":Server";
/*     */   private final IRCConnection conn;
/*  37 */   private final Map<String, IrcChannel> channels = new HashMap<>();
/*     */   
/*  39 */   private final List<IrcEvent> events = new ArrayList<>();
/*     */   
/*     */   private final String desiredNick;
/*     */   
/*     */   private boolean registered = false;
/*     */   
/*  45 */   private final List<String> toPerform = new ArrayList<>();
/*     */   
/*     */   private boolean ignoreJoin = false;
/*     */ 
/*     */   
/*     */   public IrcWurmPlugin(String nick, String username, String server, int port, String password) {
/*  51 */     this.desiredNick = nick;
/*     */ 
/*     */ 
/*     */     
/*  55 */     this.conn = new IRCConnection(server, port, port, password, this.desiredNick, username, "wurmonline");
/*  56 */     this.conn.addIRCEventListener(this);
/*  57 */     this.conn.setDaemon(true);
/*  58 */     this.conn.setColors(true);
/*  59 */     this.conn.setTimeout(0);
/*  60 */     this.conn.setEncoding("UTF-8");
/*     */     
/*  62 */     addSystemMessageInStatus("Connection scheduled for " + server + ":" + port + "...");
/*     */   }
/*     */ 
/*     */   
/*     */   public void connect() {
/*  67 */     final IRCConnection c = this.conn;
/*     */     
/*  69 */     (new Thread(new Runnable()
/*     */         {
/*     */ 
/*     */           
/*     */           public void run()
/*     */           {
/*     */             try {
/*  76 */               c.connect();
/*     */             }
/*  78 */             catch (IOException ioexc) {
/*     */               
/*  80 */               IrcWurmPlugin.this.onError("Failed to connect: " + ioexc.toString());
/*  81 */               ioexc.printStackTrace();
/*     */             } 
/*     */           }
/*  84 */         },  "IRC starter")).start();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCurrentNick() {
/*  89 */     return this.conn.getNick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onDisconnected() {
/*  95 */     addErrorMessage("Disconnected");
/*  96 */     for (Iterator<IrcChannel> it = this.channels.values().iterator(); it.hasNext(); ) {
/*     */       
/*  98 */       IrcChannel channel = it.next();
/*  99 */       channel.removeAll();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onError(String error) {
/* 106 */     addErrorMessage("Error " + error);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onError(int num, String error) {
/* 112 */     if (num == 433)
/*     */     {
/* 114 */       if (!this.registered)
/*     */       {
/* 116 */         this.conn.doNick(this.desiredNick + (new Random()).nextInt(1000));
/*     */       }
/*     */     }
/* 119 */     addErrorMessage("Error " + num + " " + error);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onInvite(String chan, IRCUser user, String passiveNick) {
/* 125 */     if (isSelf(passiveNick)) {
/*     */       
/* 127 */       addSystemMessageInActive(user.getNick() + " has invited you to " + chan);
/*     */     }
/*     */     else {
/*     */       
/* 131 */       addSystemMessageInActive(user.getNick() + " has invited " + passiveNick + " to " + chan);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJoin(String chan, IRCUser user) {
/* 138 */     if (isSelf(user)) {
/*     */       
/* 140 */       addSystemMessage(chan, "You have joined " + chan);
/* 141 */       getChannel(chan).addUser(this.conn.getNick());
/*     */     }
/*     */     else {
/*     */       
/* 145 */       if (!this.ignoreJoin) addSystemMessage(chan, user.getNick() + " has joined " + chan); 
/* 146 */       getChannel(chan).addUser(user.getNick());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onKick(String chan, IRCUser user, String passiveNick, String msg) {
/* 153 */     if (isSelf(passiveNick)) {
/*     */       
/* 155 */       if (msg.length() > 0) {
/*     */         
/* 157 */         addSystemMessage(chan, "You were kicked by " + user.getNick() + " (" + msg + ")");
/*     */       }
/*     */       else {
/*     */         
/* 161 */         addSystemMessage(chan, "You were was kicked by " + user.getNick());
/*     */       } 
/* 163 */       getChannel(chan).removeAll();
/*     */     }
/*     */     else {
/*     */       
/* 167 */       getChannel(chan).removeUser(passiveNick);
/* 168 */       if (msg.length() > 0) {
/*     */         
/* 170 */         addSystemMessage(chan, passiveNick + " was kicked by " + user.getNick() + " (" + msg + ")");
/*     */       }
/*     */       else {
/*     */         
/* 174 */         addSystemMessage(chan, passiveNick + " was kicked by " + user.getNick());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onMode(String chan, IRCUser user, IRCModeParser modeParser) {
/* 182 */     int count = modeParser.getCount();
/* 183 */     for (int i = 0; i < count; i++) {
/*     */       
/* 185 */       char op = modeParser.getOperatorAt(i + 1);
/* 186 */       char mode = modeParser.getModeAt(i + 1);
/* 187 */       String arg = modeParser.getArgAt(i + 1);
/* 188 */       if (arg.length() > 0) {
/*     */         
/* 190 */         IrcUser user2 = getChannel(chan).getUser(arg);
/* 191 */         if (user2 != null) {
/*     */           
/* 193 */           addEvent(new IrcUserEvent(chan, user2, false));
/*     */           
/* 195 */           if (op == '+') {
/* 196 */             user2.addMode(mode);
/*     */           } else {
/* 198 */             user2.removeMode(mode);
/*     */           } 
/* 200 */           addEvent(new IrcUserEvent(chan, user2, true));
/*     */         } 
/*     */       } 
/*     */     } 
/* 204 */     addSystemMessage(chan, user.getNick() + " sets mode " + modeParser.getLine());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onMode(IRCUser user, String passiveNick, String mode) {
/* 210 */     addSystemMessageInStatus(user.getNick() + " sets mode " + mode + " " + passiveNick);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onNick(IRCUser user, String newNick) {
/* 216 */     for (Iterator<IrcChannel> it = this.channels.values().iterator(); it.hasNext(); ) {
/*     */       
/* 218 */       IrcChannel channel = it.next();
/* 219 */       if (channel.containsUser(user.getNick())) {
/*     */         
/* 221 */         if (isSelf(user.getNick()) || isSelf(newNick)) {
/*     */           
/* 223 */           addSystemMessage(channel, "You are now known as " + newNick);
/*     */         }
/*     */         else {
/*     */           
/* 227 */           addSystemMessage(channel, user.getNick() + " is now known as " + newNick);
/*     */         } 
/* 229 */         channel.rename(user.getNick(), newNick);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onNotice(String target, IRCUser user, String msg) {
/* 237 */     if (msg.charAt(0) == '\001') {
/*     */       
/* 239 */       parseCtcp(target, user, msg, false);
/*     */ 
/*     */     
/*     */     }
/* 243 */     else if (isSelf(target)) {
/*     */       
/* 245 */       addSoftChatMessage(user.getNick(), "-" + user.getNick() + "- " + msg);
/*     */     }
/*     */     else {
/*     */       
/* 249 */       addSoftChatMessage(target, "-" + user.getNick() + "- " + msg);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPart(String chan, IRCUser user, String msg) {
/* 257 */     if (isSelf(user)) {
/*     */       return;
/*     */     }
/* 260 */     getChannel(chan).removeUser(user.getNick());
/* 261 */     if (this.ignoreJoin)
/* 262 */       return;  if (msg.length() > 0) {
/*     */       
/* 264 */       addSystemMessage(chan, user.getNick() + " has left " + chan + " (" + msg + ")");
/*     */     }
/*     */     else {
/*     */       
/* 268 */       addSystemMessage(chan, user.getNick() + " has left " + chan);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPing(String ping) {
/* 275 */     this.conn.doPong(ping);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPrivmsg(String target, IRCUser user, String msg) {
/* 281 */     if (msg.charAt(0) == '\001') {
/*     */       
/* 283 */       parseCtcp(target, user, msg, true);
/*     */ 
/*     */     
/*     */     }
/* 287 */     else if (isSelf(target)) {
/*     */       
/* 289 */       addChatMessage(user.getNick(), "<" + user.getNick() + "> " + msg, true);
/*     */     }
/*     */     else {
/*     */       
/* 293 */       addChatMessage(target, "<" + user.getNick() + "> " + msg, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void parseCtcp(String target, IRCUser user, String msg, boolean request) {
/* 300 */     msg = msg.substring(1);
/* 301 */     if (msg.charAt(msg.length() - 1) == '\001') msg = msg.substring(0, msg.length() - 1);
/*     */     
/* 303 */     int t = msg.indexOf(' ');
/* 304 */     String cmd = "";
/* 305 */     String payload = "";
/* 306 */     if (t >= 0) {
/*     */       
/* 308 */       cmd = msg.substring(0, t);
/* 309 */       payload = msg.substring(t + 1);
/*     */     }
/*     */     else {
/*     */       
/* 313 */       cmd = msg;
/*     */     } 
/*     */     
/* 316 */     cmd = cmd.toUpperCase();
/*     */     
/* 318 */     if (cmd.equals("ACTION")) {
/*     */       
/* 320 */       if (isSelf(target))
/*     */       {
/* 322 */         addChatMessage(user.getNick(), "* " + user.getNick() + " " + payload, false);
/*     */       }
/*     */       else
/*     */       {
/* 326 */         addChatMessage(target, "* " + user.getNick() + " " + payload, false);
/*     */       }
/*     */     
/* 329 */     } else if (request) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 336 */       if (cmd.equals("VERSION")) {
/*     */         
/* 338 */         this.conn.doNotice(user.getNick(), '\001' + cmd + " Wurm Online " + "" + " (using irclib) " + '\001');
/*     */       
/*     */       }
/* 341 */       else if (cmd.equals("SOURCE")) {
/*     */         
/* 343 */         this.conn.doNotice(user.getNick(), '\001' + cmd + " http://www.wurmonline.com/" + '\001');
/*     */       
/*     */       }
/* 346 */       else if (cmd.equals("CLIENTINFO")) {
/*     */         
/* 348 */         this.conn.doNotice(user.getNick(), '\001' + cmd + " CLIENTINFO SOURCE VERSION PING TIME" + '\001');
/*     */       
/*     */       }
/* 351 */       else if (cmd.equals("PING")) {
/*     */         
/* 353 */         this.conn.doNotice(user.getNick(), '\001' + cmd + " " + payload + '\001');
/*     */       
/*     */       }
/* 356 */       else if (cmd.equals("TIME")) {
/*     */         
/* 358 */         this.conn.doNotice(user.getNick(), '\001' + cmd + " " + (new SimpleDateFormat())
/* 359 */             .format(new Date()) + '\001');
/*     */       } 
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
/*     */   public void onQuit(IRCUser user, String msg) {
/* 378 */     for (Iterator<IrcChannel> it = this.channels.values().iterator(); it.hasNext(); ) {
/*     */       
/* 380 */       IrcChannel channel = it.next();
/* 381 */       if (channel.containsUser(user.getNick())) {
/*     */         
/* 383 */         if (!this.ignoreJoin)
/*     */         {
/* 385 */           if (msg.length() > 0) {
/*     */             
/* 387 */             addSystemMessage(channel, user.getNick() + " has quit (" + msg + ")");
/*     */           }
/*     */           else {
/*     */             
/* 391 */             addSystemMessage(channel, user.getNick() + " has quit");
/*     */           } 
/*     */         }
/* 394 */         channel.removeUser(user.getNick());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onRegistered() {
/* 402 */     synchronized (this.toPerform) {
/*     */       
/* 404 */       this.registered = true;
/* 405 */       for (int i = 0; i < this.toPerform.size(); ) {
/*     */         
/* 407 */         String channel = this.toPerform.get(i++);
/* 408 */         String input = this.toPerform.get(i++);
/* 409 */         processUserInput(channel, input);
/*     */       } 
/*     */     } 
/*     */   } public void onReply(int num, String value, String msg) {
/*     */     String channel;
/*     */     String[] users;
/*     */     String topic;
/*     */     int i;
/* 417 */     switch (num) {
/*     */ 
/*     */       
/*     */       case 353:
/* 421 */         channel = value.split(" ")[2];
/* 422 */         users = msg.split(" ");
/* 423 */         for (i = 0; i < users.length; i++) {
/*     */           
/* 425 */           String nick = users[i];
/* 426 */           IrcUser user = new IrcUser(nick);
/* 427 */           getChannel(channel).addUser(user);
/*     */         } 
/*     */         break;
/*     */ 
/*     */       
/*     */       case 332:
/* 433 */         channel = value.split(" ")[1];
/* 434 */         topic = msg;
/* 435 */         getChannel(channel).setTopic(topic);
/*     */         break;
/*     */ 
/*     */       
/*     */       case 372:
/* 440 */         addSystemMessageInStatus(msg);
/*     */         break;
/*     */ 
/*     */       
/*     */       case 307:
/*     */       case 311:
/*     */       case 312:
/*     */       case 313:
/*     */       case 317:
/*     */       case 318:
/*     */       case 319:
/* 451 */         handleWhoisResponse(num, value, msg);
/*     */         break;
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
/*     */   public void onTopic(String chan, IRCUser user, String topic) {
/* 465 */     addSystemMessage(chan, user.getNick() + " has changed the topic to: " + topic);
/* 466 */     getChannel(chan).setTopic(topic);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void unknown(String arg0, String arg1, String arg2, String arg3) {
/* 472 */     if (arg1 != null && arg1.equals("PONG"))
/* 473 */       return;  addErrorMessage(arg0 + " " + arg1 + " " + arg2 + " " + arg3);
/*     */   }
/*     */   private void handleWhoisResponse(int num, String value, String msg) {
/*     */     String username, servername, idleString, hostname, servercomment, logonString, magic;
/*     */     long logon;
/* 478 */     String realname, data[] = value.split(" ");
/* 479 */     if (!isSelf(data[0])) {
/*     */       
/* 481 */       System.out.println("Info: Whois response " + num + " for other user.");
/*     */       
/*     */       return;
/*     */     } 
/* 485 */     String nickname = data[1];
/*     */     
/* 487 */     switch (num) {
/*     */ 
/*     */       
/*     */       case 307:
/* 491 */         addSystemMessageInStatus(String.format("%s %s", new Object[] { nickname, msg }));
/*     */         return;
/*     */ 
/*     */       
/*     */       case 311:
/* 496 */         username = data[2];
/* 497 */         hostname = data[3];
/* 498 */         magic = data[4];
/* 499 */         realname = msg;
/*     */         
/* 501 */         addSystemMessageInStatus(String.format("%s is %s@%s %s %s", new Object[] { nickname, username, hostname, magic, realname }));
/*     */         return;
/*     */ 
/*     */       
/*     */       case 312:
/* 506 */         servername = data[2];
/* 507 */         servercomment = msg;
/*     */         
/* 509 */         addSystemMessageInStatus(String.format("%s using %s %s", new Object[] { nickname, servername, servercomment }));
/*     */         return;
/*     */ 
/*     */ 
/*     */       
/*     */       case 317:
/* 515 */         idleString = data[2];
/* 516 */         logonString = data[3];
/*     */         
/* 518 */         logon = Long.parseLong(logonString);
/*     */         
/* 520 */         addSystemMessageInStatus(String.format("%s has been idle %ssecs, signed on %s", new Object[] { nickname, idleString, new Date(logon * 1000L) }));
/*     */         return;
/*     */ 
/*     */ 
/*     */       
/*     */       case 318:
/* 526 */         addSystemMessageInStatus(String.format("%s %s", new Object[] { nickname, msg }));
/*     */         return;
/*     */ 
/*     */       
/*     */       case 319:
/* 531 */         addSystemMessageInStatus(String.format("%s on %s", new Object[] { nickname, msg }));
/*     */         return;
/*     */     } 
/*     */ 
/*     */     
/* 536 */     addErrorMessage("Unknown whois reply " + num + " <" + value + "> [" + msg + "]");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isSelf(IRCUser user) {
/* 544 */     return isSelf(user.getNick());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isSelf(String nick) {
/* 549 */     return nick.equalsIgnoreCase(this.conn.getNick());
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSoftChatMessage(String chan, String string) {
/* 554 */     if (this.channels.containsKey(chan)) {
/* 555 */       addChatMessage(chan, string, false);
/*     */     } else {
/* 557 */       addChatMessage("::", string, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addChatMessage(String chan, String string, boolean isQuery) {
/* 565 */     String parsedString = "";
/*     */ 
/*     */     
/* 568 */     if (string.indexOf('\003') != -1) {
/*     */ 
/*     */       
/* 571 */       List<MulticolorLineSegment> segments = new ArrayList<>();
/* 572 */       byte currentColor = 0;
/*     */       
/* 574 */       int currentChar = 0;
/* 575 */       int curColStart = 0;
/*     */       
/* 577 */       while (currentChar < string.length() - 2) {
/*     */         
/* 579 */         if (string.charAt(currentChar) == '\003') {
/*     */           
/* 581 */           String num = "" + string.charAt(currentChar + 1);
/* 582 */           int charTo = currentChar;
/* 583 */           if (string.charAt(currentChar + 2) >= '0' && string.charAt(currentChar + 2) <= '9') {
/*     */             
/* 585 */             num = num + string.charAt(currentChar + 2);
/* 586 */             currentChar += 3;
/*     */           }
/*     */           else {
/*     */             
/* 590 */             currentChar += 2;
/*     */           } 
/*     */           
/* 593 */           segments.add(new MulticolorLineSegment(string.substring(curColStart, charTo), currentColor));
/* 594 */           curColStart = currentChar;
/*     */ 
/*     */           
/*     */           try {
/* 598 */             currentColor = (byte)Integer.parseInt(num);
/*     */           }
/* 600 */           catch (Exception ex) {
/*     */             
/* 602 */             currentColor = 0;
/* 603 */             currentChar--;
/* 604 */             curColStart--;
/*     */           } 
/*     */         } 
/*     */         
/* 608 */         currentChar++;
/*     */       } 
/*     */       
/* 611 */       segments.add(new MulticolorLineSegment(string.substring(curColStart), currentColor));
/*     */       
/* 613 */       getChannel(chan).addMessage(segments, true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 618 */       float[] fontColor = ColorDefinitions.getColor((byte)0);
/* 619 */       getChannel(chan).addMessage(fontColor, string, true, isQuery);
/* 620 */       parsedString = string;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSystemMessage(String chan, String string) {
/* 626 */     addSystemMessage(getChannel(chan), string);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSystemMessage(IrcChannel channel, String string) {
/* 631 */     channel.addMessage(ColorDefinitions.getColor((byte)100), "*** " + string, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addErrorMessage(String string) {
/* 636 */     addErrorMessage(getChannel(":Server"), string);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addErrorMessage(IrcChannel channel, String string) {
/* 641 */     channel.addMessage(ColorDefinitions.getColor((byte)101), ">>> " + string + " <<<", false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSystemMessageInStatus(String string) {
/* 646 */     addSystemMessage(":Server", string);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSystemMessageInActive(String string) {
/* 651 */     addSystemMessage("::", string);
/*     */   }
/*     */ 
/*     */   
/*     */   private IrcChannel getChannel(String channelName) {
/* 656 */     if (!this.channels.containsKey(channelName))
/*     */     {
/* 658 */       this.channels.put(channelName, new IrcChannel(this, channelName));
/*     */     }
/*     */     
/* 661 */     return this.channels.get(channelName);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<IrcEvent> getEvents() {
/* 666 */     synchronized (this.events) {
/*     */       
/* 668 */       List<IrcEvent> eventsCopy = new ArrayList<>(this.events);
/* 669 */       this.events.clear();
/* 670 */       return eventsCopy;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addEvent(IrcEvent event) {
/* 676 */     synchronized (this.events) {
/*     */       
/* 678 */       this.events.add(event);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processUserInput(String channel, String input) {
/* 705 */     synchronized (this.toPerform) {
/*     */       
/* 707 */       if (!this.registered) {
/*     */         
/* 709 */         this.toPerform.add(channel);
/* 710 */         this.toPerform.add(input);
/*     */       } 
/*     */     } 
/*     */     
/* 714 */     if (!this.conn.isConnected()) {
/*     */       
/* 716 */       if (getChannel(channel) != null) {
/* 717 */         addErrorMessage(getChannel(channel), "Disconnected");
/*     */       } else {
/* 719 */         addErrorMessage("Disconnected");
/*     */       } 
/*     */       return;
/*     */     } 
/* 723 */     if (input.charAt(0) == '/') {
/*     */       
/* 725 */       String[] params = input.split(" ");
/* 726 */       String command = params[0].substring(1).toLowerCase();
/*     */ 
/*     */       
/*     */       try {
/* 730 */         if (command.equals("away")) {
/*     */           
/* 732 */           if (params.length < 2) {
/* 733 */             this.conn.doAway();
/*     */           } else {
/* 735 */             this.conn.doAway(join(params, 1));
/*     */           } 
/* 737 */         } else if (command.equals("ignorejoin")) {
/*     */           
/* 739 */           processInputIgnoreJoin();
/*     */         }
/* 741 */         else if (command.equals("join")) {
/*     */           
/* 743 */           if (params.length < 2) {
/* 744 */             addErrorMessage("Usage: /join #channel [key]");
/* 745 */           } else if (params.length == 2) {
/* 746 */             this.conn.doJoin(params[1]);
/*     */           } else {
/* 748 */             this.conn.doJoin(params[1], params[2]);
/*     */           } 
/* 750 */         } else if (command.equals("kick")) {
/*     */           
/* 752 */           if (params.length < 2) {
/* 753 */             addErrorMessage("Usage: /kick nickname [reason...]");
/* 754 */           } else if (params.length == 2) {
/* 755 */             this.conn.doKick(channel, params[1]);
/*     */           } else {
/* 757 */             this.conn.doKick(channel, params[1], join(params, 2));
/*     */           } 
/* 759 */         } else if (command.equals("me")) {
/*     */           
/* 761 */           if (params.length < 2) {
/* 762 */             addErrorMessage("Usage: /me message...");
/*     */           } else {
/*     */             
/* 765 */             String message = join(params, 1);
/* 766 */             this.conn.doPrivmsg(channel, "\001ACTION " + message + '\001');
/*     */             
/* 768 */             addChatMessage(channel, "* " + this.conn.getNick() + " " + message, false);
/*     */           }
/*     */         
/* 771 */         } else if (command.equals("msg") || command.equals("tell")) {
/*     */           
/* 773 */           if (params.length < 3) {
/* 774 */             addErrorMessage("Usage: /msg target message...");
/*     */           } else {
/* 776 */             privMsg(params[1], join(params, 2));
/*     */           } 
/* 778 */         } else if (command.equals("nick")) {
/*     */           
/* 780 */           if (params.length < 2) {
/* 781 */             addErrorMessage("Usage: /nick newnick");
/*     */           } else {
/* 783 */             this.conn.doNick(params[1]);
/*     */           } 
/* 785 */         } else if (command.equals("notice")) {
/*     */           
/* 787 */           if (params.length < 3) {
/* 788 */             addErrorMessage("Usage: /notice target message...");
/*     */           } else {
/* 790 */             notice(params[1], join(params, 2));
/*     */           } 
/* 792 */         } else if (command.equals("raw")) {
/*     */           
/* 794 */           if (params.length < 2) {
/* 795 */             addErrorMessage("Usage: /raw command...");
/*     */           } else {
/* 797 */             this.conn.send(join(params, 1));
/*     */           } 
/* 799 */         } else if (command.equals("say")) {
/*     */           
/* 801 */           if (params.length < 2) {
/* 802 */             addErrorMessage("Usage: /say message...");
/*     */           } else {
/* 804 */             privMsg(channel, join(params, 1));
/*     */           } 
/* 806 */         } else if (command.equals("tell")) {
/*     */           
/* 808 */           addErrorMessage("Use /msg instead of /tell on IRC");
/*     */         }
/* 810 */         else if (command.equals("whois")) {
/*     */           
/* 812 */           if (params.length < 2) {
/* 813 */             addErrorMessage("Usage: /whois nickname");
/*     */           } else {
/* 815 */             this.conn.doWhois(params[1]);
/*     */           } 
/* 817 */         } else if (command.equals("whowas")) {
/*     */           
/* 819 */           if (params.length < 2) {
/* 820 */             addErrorMessage("Usage: /whowas nickname");
/*     */           } else {
/* 822 */             this.conn.doWhowas(params[1]);
/*     */           } 
/*     */         } else {
/*     */           
/* 826 */           addErrorMessage("Unknown command <" + command + ">");
/*     */         }
/*     */       
/* 829 */       } catch (Exception e) {
/*     */         
/* 831 */         addErrorMessage("Parse error (" + e.toString() + ")");
/* 832 */         e.printStackTrace();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 837 */       privMsg(channel, input);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String join(String[] params, int fromIndex) {
/* 843 */     String first = params[fromIndex];
/* 844 */     if (fromIndex + 1 == params.length)
/*     */     {
/* 846 */       return first;
/*     */     }
/*     */     
/* 849 */     StringBuilder sb = new StringBuilder();
/* 850 */     sb.append(first);
/* 851 */     for (int i = fromIndex + 1; i < params.length; i++) {
/*     */       
/* 853 */       sb.append(' ');
/* 854 */       sb.append(params[i]);
/*     */     } 
/* 856 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void processInputIgnoreJoin() {
/* 864 */     this.ignoreJoin = !this.ignoreJoin;
/* 865 */     if (this.ignoreJoin) {
/*     */       
/* 867 */       addSystemMessageInActive("Hiding join/part/quit messages");
/*     */     }
/*     */     else {
/*     */       
/* 871 */       addSystemMessageInActive("Showing join/part/quit messages");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void privMsg(String channel, String input) {
/* 877 */     if (!IRCUtil.isChan(channel) || (getChannel(channel)).users.size() > 0) {
/*     */       
/* 879 */       addChatMessage(channel, "<" + this.conn.getNick() + "> " + input, true);
/* 880 */       this.conn.doPrivmsg(channel, input);
/*     */     }
/*     */     else {
/*     */       
/* 884 */       addErrorMessage("Can't chat here");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void notice(String channel, String input) {
/* 891 */     if (!IRCUtil.isChan(channel) || (getChannel(channel)).users.size() > 0) {
/*     */       
/* 893 */       addChatMessage(channel, "-" + this.conn.getNick() + "- " + input, false);
/* 894 */       this.conn.doNotice(channel, input);
/*     */     }
/*     */     else {
/*     */       
/* 898 */       addErrorMessage("Can't chat here");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tabClosed(String name) {
/* 904 */     if (IRCUtil.isChan(name))
/*     */     {
/* 906 */       this.conn.doPart(name);
/*     */     }
/* 908 */     getChannel(name).removeAll();
/* 909 */     this.channels.remove(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void disconnect() {
/*     */     try {
/* 916 */       this.conn.doQuit();
/*     */     
/*     */     }
/* 919 */     catch (Exception e) {
/*     */       
/* 921 */       System.out.println("Unable to disconnect");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendPing() {
/* 927 */     if (this.conn.isConnected()) this.conn.send("PING keepalive"); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcWurmPlugin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */