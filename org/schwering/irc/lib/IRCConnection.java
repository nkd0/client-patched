/*      */ package org.schwering.irc.lib;
/*      */ 
/*      */ import java.io.BufferedReader;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.OutputStreamWriter;
/*      */ import java.io.PrintWriter;
/*      */ import java.net.Socket;
/*      */ import java.net.SocketException;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class IRCConnection
/*      */   extends Thread
/*      */ {
/*      */   private Socket socket;
/*   93 */   protected byte level = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String host;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected int[] ports;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private volatile BufferedReader in;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private PrintWriter out;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  121 */   protected String encoding = "ISO-8859-1";
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  126 */   private IRCEventListener[] listeners = new IRCEventListener[0];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  133 */   private int timeout = 900000;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean colorsEnabled = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean pongAutomatic = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String pass;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String nick;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String realname;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String username;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IRCConnection(String host, int[] ports, String pass, String nick, String username, String realname) {
/*  201 */     if (host == null || ports == null || ports.length == 0)
/*  202 */       throw new IllegalArgumentException("Host and ports may not be null."); 
/*  203 */     this.host = host;
/*  204 */     this.ports = ports;
/*  205 */     this.pass = (pass != null && pass.length() == 0) ? null : pass;
/*  206 */     this.nick = nick;
/*  207 */     this.username = username;
/*  208 */     this.realname = realname;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IRCConnection(String host, int portMin, int portMax, String pass, String nick, String username, String realname) {
/*  243 */     this(host, portRangeToArray(portMin, portMax), pass, nick, username, 
/*  244 */         realname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static int[] portRangeToArray(int portMin, int portMax) {
/*  260 */     if (portMin > portMax) {
/*  261 */       int tmp = portMin;
/*  262 */       portMin = portMax;
/*  263 */       portMax = tmp;
/*      */     } 
/*  265 */     int[] ports = new int[portMax - portMin + 1];
/*  266 */     for (int i = 0; i < ports.length; i++)
/*  267 */       ports[i] = portMin + i; 
/*  268 */     return ports;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void connect() throws IOException {
/*  289 */     if (this.level != 0)
/*  290 */       throw new SocketException("Socket closed or already open (" + this.level + ")"); 
/*  291 */     IOException exception = null;
/*  292 */     Socket s = null;
/*  293 */     for (int i = 0; i < this.ports.length && s == null; i++) {
/*      */       try {
/*  295 */         s = new Socket(this.host, this.ports[i]);
/*  296 */         exception = null;
/*  297 */       } catch (IOException exc) {
/*  298 */         if (s != null)
/*  299 */           s.close(); 
/*  300 */         s = null;
/*  301 */         exception = exc;
/*      */       } 
/*      */     } 
/*  304 */     if (exception != null) {
/*  305 */       throw exception;
/*      */     }
/*  307 */     prepare(s);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void prepare(Socket s) throws IOException {
/*  327 */     if (s == null)
/*  328 */       throw new SocketException("Socket s is null, not connected"); 
/*  329 */     this.socket = s;
/*  330 */     this.level = 1;
/*  331 */     s.setSoTimeout(this.timeout);
/*  332 */     this
/*  333 */       .in = new BufferedReader(new InputStreamReader(s.getInputStream(), this.encoding));
/*  334 */     this
/*  335 */       .out = new PrintWriter(new OutputStreamWriter(s.getOutputStream(), this.encoding));
/*  336 */     start();
/*  337 */     register();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void register() {
/*  353 */     if (this.pass != null)
/*  354 */       send("PASS " + this.pass); 
/*  355 */     send("NICK " + this.nick);
/*      */     
/*  357 */     send("USER " + this.username + " " + this.socket.getLocalAddress() + " " + this.host + " :" + this.realname);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void run() {
/*      */     try {
/*  370 */       while (!isInterrupted()) {
/*  371 */         String line = this.in.readLine();
/*  372 */         if (line != null) {
/*  373 */           get(line); continue;
/*      */         } 
/*  375 */         close();
/*      */       } 
/*  377 */     } catch (IOException exc) {
/*  378 */       close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void send(String line) {
/*      */     try {
/*  394 */       this.out.write(String.valueOf(line) + "\r\n");
/*  395 */       this.out.flush();
/*  396 */       if (this.level == 1) {
/*  397 */         IRCParser p = new IRCParser(line);
/*  398 */         if (p.getCommand().equalsIgnoreCase("NICK"))
/*  399 */           this.nick = p.getParameter(1).trim(); 
/*      */       } 
/*  401 */     } catch (Exception exc) {
/*  402 */       exc.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private synchronized void get(String line) {
/*      */     IRCParser p;
/*      */     try {
/*  417 */       p = new IRCParser(line, this.colorsEnabled);
/*  418 */     } catch (Exception exc) {
/*      */       return;
/*      */     } 
/*  421 */     String command = p.getCommand();
/*      */ 
/*      */     
/*  424 */     if (command.equalsIgnoreCase("PRIVMSG")) {
/*      */       
/*  426 */       IRCUser user = p.getUser();
/*  427 */       String middle = p.getMiddle();
/*  428 */       String trailing = p.getTrailing();
/*  429 */       for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  430 */         this.listeners[i].onPrivmsg(middle, user, trailing);
/*      */       }
/*  432 */     } else if (command.equalsIgnoreCase("MODE")) {
/*      */       
/*  434 */       String chan = p.getParameter(1);
/*  435 */       if (IRCUtil.isChan(chan)) {
/*  436 */         IRCUser user = p.getUser();
/*  437 */         String param2 = p.getParameter(2);
/*  438 */         String paramsFrom3 = p.getParametersFrom(3);
/*  439 */         for (int i = this.listeners.length - 1; i >= 0; i--)
/*  440 */           this.listeners[i].onMode(chan, user, 
/*  441 */               new IRCModeParser(param2, paramsFrom3)); 
/*      */       } else {
/*  443 */         IRCUser user = p.getUser();
/*  444 */         String paramsFrom2 = p.getParametersFrom(2);
/*  445 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  446 */           this.listeners[i].onMode(user, chan, paramsFrom2);
/*      */         }
/*      */       } 
/*  449 */     } else if (command.equalsIgnoreCase("PING")) {
/*      */       
/*  451 */       String ping = p.getTrailing();
/*  452 */       if (this.pongAutomatic) {
/*  453 */         doPong(ping);
/*      */       } else {
/*  455 */         for (int i = this.listeners.length - 1; i >= 0; i--)
/*  456 */           this.listeners[i].onPing(ping); 
/*      */       } 
/*  458 */       if (this.level == 1) {
/*  459 */         this.level = 2;
/*  460 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  461 */           this.listeners[i].onRegistered();
/*      */         }
/*      */       } 
/*  464 */     } else if (command.equalsIgnoreCase("JOIN")) {
/*      */       
/*  466 */       IRCUser user = p.getUser();
/*  467 */       String trailing = p.getTrailing();
/*  468 */       for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  469 */         this.listeners[i].onJoin(trailing, user);
/*      */       }
/*  471 */     } else if (command.equalsIgnoreCase("NICK")) {
/*      */       
/*  473 */       IRCUser user = p.getUser();
/*  474 */       String changingNick = p.getNick();
/*  475 */       String newNick = p.getTrailing();
/*  476 */       if (changingNick.equalsIgnoreCase(this.nick))
/*  477 */         this.nick = newNick; 
/*  478 */       for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  479 */         this.listeners[i].onNick(user, newNick);
/*      */       }
/*  481 */     } else if (command.equalsIgnoreCase("QUIT")) {
/*      */       
/*  483 */       IRCUser user = p.getUser();
/*  484 */       String trailing = p.getTrailing();
/*  485 */       for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  486 */         this.listeners[i].onQuit(user, trailing);
/*      */       }
/*  488 */     } else if (command.equalsIgnoreCase("PART")) {
/*      */       
/*  490 */       IRCUser user = p.getUser();
/*  491 */       String chan = p.getParameter(1);
/*  492 */       String msg = (p.getParameterCount() > 1) ? p.getTrailing() : "";
/*      */ 
/*      */       
/*  495 */       for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  496 */         this.listeners[i].onPart(chan, user, msg);
/*      */       }
/*  498 */     } else if (command.equalsIgnoreCase("NOTICE")) {
/*      */       
/*  500 */       IRCUser user = p.getUser();
/*  501 */       String middle = p.getMiddle();
/*  502 */       String trailing = p.getTrailing();
/*  503 */       for (int i = this.listeners.length - 1; i >= 0; i--)
/*  504 */         this.listeners[i].onNotice(middle, user, trailing); 
/*      */     } else {
/*  506 */       int reply; if ((reply = IRCUtil.parseInt(command)) >= 1 && reply < 400) {
/*      */         
/*  508 */         String potNick = p.getParameter(1);
/*  509 */         if ((this.level == 1 || this.level == 2) && this.nick.length() > potNick.length() && 
/*  510 */           this.nick.substring(0, potNick.length()).equalsIgnoreCase(potNick)) {
/*  511 */           this.nick = potNick;
/*  512 */           if (this.level == 2) {
/*  513 */             this.level = 3;
/*      */           }
/*      */         } 
/*  516 */         if (this.level == 1) {
/*  517 */           this.level = 2;
/*  518 */           for (int j = this.listeners.length - 1; j >= 0; j--) {
/*  519 */             this.listeners[j].onRegistered();
/*      */           }
/*      */         } 
/*  522 */         String middle = p.getMiddle();
/*  523 */         String trailing = p.getTrailing();
/*  524 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  525 */           this.listeners[i].onReply(reply, middle, trailing);
/*      */         }
/*  527 */       } else if (reply >= 400 && reply < 600) {
/*      */         
/*  529 */         String trailing = p.getTrailing();
/*  530 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  531 */           this.listeners[i].onError(reply, trailing);
/*      */         }
/*  533 */       } else if (command.equalsIgnoreCase("KICK")) {
/*      */         
/*  535 */         IRCUser user = p.getUser();
/*  536 */         String param1 = p.getParameter(1);
/*  537 */         String param2 = p.getParameter(2);
/*  538 */         String msg = (p.getParameterCount() > 2) ? p.getTrailing() : "";
/*  539 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  540 */           this.listeners[i].onKick(param1, user, param2, msg);
/*      */         }
/*  542 */       } else if (command.equalsIgnoreCase("INVITE")) {
/*      */         
/*  544 */         IRCUser user = p.getUser();
/*  545 */         String middle = p.getMiddle();
/*  546 */         String trailing = p.getTrailing();
/*  547 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  548 */           this.listeners[i].onInvite(trailing, user, middle);
/*      */         }
/*  550 */       } else if (command.equalsIgnoreCase("TOPIC")) {
/*      */         
/*  552 */         IRCUser user = p.getUser();
/*  553 */         String middle = p.getMiddle();
/*  554 */         String trailing = p.getTrailing();
/*  555 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  556 */           this.listeners[i].onTopic(middle, user, trailing);
/*      */         }
/*  558 */       } else if (command.equalsIgnoreCase("ERROR")) {
/*      */         
/*  560 */         String trailing = p.getTrailing();
/*  561 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  562 */           this.listeners[i].onError(trailing);
/*      */         }
/*      */       } else {
/*      */         
/*  566 */         String prefix = p.getPrefix();
/*  567 */         String middle = p.getMiddle();
/*  568 */         String trailing = p.getTrailing();
/*  569 */         for (int i = this.listeners.length - 1; i >= 0; i--) {
/*  570 */           this.listeners[i].unknown(prefix, command, middle, trailing);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void close() {
/*      */     try {
/*  590 */       if (!isInterrupted())
/*  591 */         interrupt(); 
/*  592 */     } catch (Exception exc) {
/*  593 */       exc.printStackTrace();
/*      */     } 
/*      */     try {
/*  596 */       if (this.socket != null)
/*  597 */         this.socket.close(); 
/*  598 */     } catch (Exception exc) {
/*  599 */       exc.printStackTrace();
/*      */     } 
/*      */     try {
/*  602 */       if (this.out != null)
/*  603 */         this.out.close(); 
/*  604 */     } catch (Exception exc) {
/*  605 */       exc.printStackTrace();
/*      */     } 
/*      */     try {
/*  608 */       if (this.in != null)
/*  609 */         this.in.close(); 
/*  610 */     } catch (Exception exc) {
/*  611 */       exc.printStackTrace();
/*      */     } 
/*  613 */     if (this.level != -1) {
/*  614 */       this.level = -1;
/*  615 */       for (int i = this.listeners.length - 1; i >= 0; i--)
/*  616 */         this.listeners[i].onDisconnected(); 
/*      */     } 
/*  618 */     this.socket = null;
/*  619 */     this.in = null;
/*  620 */     this.out = null;
/*  621 */     this.listeners = new IRCEventListener[0];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void addIRCEventListener(IRCEventListener l) {
/*  635 */     if (l == null)
/*  636 */       throw new IllegalArgumentException("Listener is null."); 
/*  637 */     int len = this.listeners.length;
/*  638 */     IRCEventListener[] oldListeners = this.listeners;
/*  639 */     this.listeners = new IRCEventListener[len + 1];
/*  640 */     System.arraycopy(oldListeners, 0, this.listeners, 0, len);
/*  641 */     this.listeners[len] = l;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized boolean removeIRCEventListener(IRCEventListener l) {
/*  655 */     if (l == null)
/*  656 */       return false; 
/*  657 */     int index = -1;
/*  658 */     for (int i = 0; i < this.listeners.length; i++) {
/*  659 */       if (this.listeners[i].equals(l)) {
/*  660 */         index = i; break;
/*      */       } 
/*      */     } 
/*  663 */     if (index == -1)
/*  664 */       return false; 
/*  665 */     this.listeners[index] = null;
/*  666 */     int len = this.listeners.length - 1;
/*  667 */     IRCEventListener[] newListeners = new IRCEventListener[len];
/*  668 */     for (int k = 0, j = 0; k < len; j++) {
/*  669 */       if (this.listeners[j] != null)
/*  670 */         newListeners[k++] = this.listeners[j]; 
/*  671 */     }  this.listeners = newListeners;
/*  672 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColors(boolean colors) {
/*  683 */     this.colorsEnabled = colors;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPong(boolean pong) {
/*  695 */     this.pongAutomatic = pong;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEncoding(String encoding) {
/*  708 */     this.encoding = encoding;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTimeout(int millis) {
/*  718 */     if (this.socket != null)
/*      */       try {
/*  720 */         this.socket.setSoTimeout(millis);
/*  721 */       } catch (IOException exc) {
/*  722 */         exc.printStackTrace();
/*      */       }  
/*  724 */     this.timeout = millis;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isConnected() {
/*  739 */     return (this.level >= 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNick() {
/*  749 */     return this.nick;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getRealname() {
/*  759 */     return this.realname;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUsername() {
/*  769 */     return this.username;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHost() {
/*  779 */     return this.host;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPassword() {
/*  791 */     return this.pass;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] getPorts() {
/*  802 */     return this.ports;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPort() {
/*  814 */     return (this.socket != null) ? this.socket.getPort() : 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getColors() {
/*  824 */     return this.colorsEnabled;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getPong() {
/*  834 */     return this.pongAutomatic;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEncoding() {
/*  844 */     return this.encoding;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTimeout() {
/*  855 */     if (this.socket != null) {
/*      */       try {
/*  857 */         return this.socket.getSoTimeout();
/*  858 */       } catch (IOException exc) {
/*  859 */         exc.printStackTrace();
/*  860 */         return -1;
/*      */       } 
/*      */     }
/*  863 */     return this.timeout;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  877 */     return String.valueOf(getClass().getName()) + "[" + this.host + "," + getPort() + "," + this.username + "," + 
/*  878 */       this.nick + "," + this.realname + "," + this.pass + "," + isConnected() + "]";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doAway() {
/*  887 */     send("AWAY");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doAway(String msg) {
/*  897 */     send("AWAY :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doInvite(String nick, String chan) {
/*  908 */     send("INVITE " + nick + " " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doIson(String nick) {
/*  918 */     send("ISON " + nick);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doJoin(String chan) {
/*  928 */     send("JOIN " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doJoin(String chan, String key) {
/*  939 */     send("JOIN " + chan + " " + key);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doKick(String chan, String nick) {
/*  950 */     send("KICK " + chan + " " + nick);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doKick(String chan, String nick, String msg) {
/*  962 */     send("KICK " + chan + " " + nick + " :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doList() {
/*  971 */     send("LIST");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doList(String chan) {
/*  981 */     send("LIST " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doNames() {
/*  990 */     send("NAMES");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doNames(String chan) {
/* 1000 */     send("NAMES " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doPrivmsg(String target, String msg) {
/* 1011 */     send("PRIVMSG " + target + " :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doMode(String chan) {
/* 1021 */     send("MODE " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doMode(String target, String mode) {
/* 1036 */     send("MODE " + target + " " + mode);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doNick(String nick) {
/* 1046 */     send("NICK " + nick);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doNotice(String target, String msg) {
/* 1058 */     send("NOTICE " + target + " :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doPart(String chan) {
/* 1068 */     send("PART " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doPart(String chan, String msg) {
/* 1079 */     send("PART " + chan + " :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doPong(String ping) {
/* 1093 */     send("PONG :" + ping);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doQuit() {
/* 1107 */     send("QUIT");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doQuit(String msg) {
/* 1122 */     send("QUIT :" + msg);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doTopic(String chan) {
/* 1132 */     send("TOPIC " + chan);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doTopic(String chan, String topic) {
/* 1143 */     send("TOPIC " + chan + " :" + topic);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doWho(String criteric) {
/* 1154 */     send("WHO " + criteric);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doWhois(String nick) {
/* 1164 */     send("WHOIS " + nick);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doWhowas(String nick) {
/* 1174 */     send("WHOWAS " + nick);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void doUserhost(String nick) {
/* 1185 */     send("USERHOST " + nick);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\IRCConnection.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */