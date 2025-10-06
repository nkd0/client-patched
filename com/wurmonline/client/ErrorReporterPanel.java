/*     */ package com.wurmonline.client;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmStage;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.Color;
/*     */ import java.awt.Component;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.EventQueue;
/*     */ import java.awt.Font;
/*     */ import java.awt.Toolkit;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTextPane;
/*     */ import javax.swing.border.EmptyBorder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ErrorReporterPanel
/*     */   extends JFrame
/*     */   implements ActionListener, Runnable
/*     */ {
/*     */   private final String displayMessage;
/*     */   private final String logMessage;
/*     */   private final Color backgroundColor;
/*     */   private final Color foregroundColor;
/*     */   private final String[] headerTexts;
/*     */   private final String[] buttonTexts;
/*     */   private final List<BufferedImage> icons;
/*     */   private final String logContents;
/*     */   boolean waitCompleted = false;
/*     */   private JButton closeButton;
/*     */   
/*     */   private ErrorReporterPanel(String title, String displayMessage, String logMessage, Color foregroundColor, Color backgroundColor, String[] headerTexts, String[] buttonTexts) {
/*  50 */     super(title);
/*     */     
/*  52 */     this.displayMessage = displayMessage;
/*  53 */     this.logMessage = logMessage;
/*  54 */     this.backgroundColor = backgroundColor;
/*  55 */     this.foregroundColor = foregroundColor;
/*  56 */     this.headerTexts = headerTexts;
/*  57 */     this.buttonTexts = buttonTexts;
/*     */     
/*  59 */     String[] iconNames = WurmStage.getIconNames();
/*  60 */     this.icons = new ArrayList<>();
/*  61 */     for (String iconName : iconNames)
/*     */     {
/*  63 */       this.icons.add(Computer.loadIcon(iconName));
/*     */     }
/*  65 */     this.logContents = WurmClientBase.getLogContents();
/*     */     
/*  67 */     EventQueue.invokeLater(this);
/*     */ 
/*     */     
/*     */     try {
/*  71 */       Thread.sleep(3000L);
/*     */     }
/*  73 */     catch (InterruptedException interruptedException) {}
/*     */ 
/*     */ 
/*     */     
/*  77 */     EventQueue.invokeLater(new Runnable()
/*     */         {
/*     */           
/*     */           public void run()
/*     */           {
/*  82 */             ErrorReporterPanel.this.setInteractive();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setInteractive() {
/*  89 */     this.closeButton.setEnabled(true);
/*  90 */     this.waitCompleted = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  96 */     setContentPane(buildContentPane());
/*     */     
/*  98 */     addWindowListener(new WindowAdapter()
/*     */         {
/*     */           
/*     */           public final void windowClosing(WindowEvent e)
/*     */           {
/* 103 */             if (ErrorReporterPanel.this.waitCompleted)
/*     */             {
/* 105 */               ErrorReporterPanel.this.shutdown();
/*     */             }
/*     */           }
/*     */         });
/*     */     
/* 110 */     Toolkit toolkit = Toolkit.getDefaultToolkit();
/* 111 */     Dimension size = toolkit.getScreenSize();
/*     */     
/* 113 */     setSize(500, 300);
/* 114 */     setLocation((int)(size.getWidth() - getWidth()) / 2, (int)(size.getHeight() - getHeight()) / 2);
/* 115 */     setDefaultCloseOperation(0);
/*     */ 
/*     */     
/*     */     try {
/* 119 */       setIconImages((List)this.icons);
/*     */     }
/* 121 */     catch (Exception e3) {
/*     */       
/* 123 */       e3.printStackTrace();
/*     */     } 
/*     */     
/* 126 */     setVisible(true);
/* 127 */     toFront();
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel buildContentPane() {
/* 132 */     JPanel panel = new JPanel();
/* 133 */     panel.setBorder(new EmptyBorder(10, 10, 10, 10));
/* 134 */     panel.setLayout(new BorderLayout());
/* 135 */     panel.add(buildHeader(), "North");
/* 136 */     panel.add(buildCenter(), "Center");
/* 137 */     panel.add(buildButtons(), "South");
/*     */     
/* 139 */     panel.setBackground(this.backgroundColor);
/*     */     
/* 141 */     return panel;
/*     */   }
/*     */ 
/*     */   
/*     */   private Component buildCenter() {
/* 146 */     StringBuilder report = new StringBuilder();
/* 147 */     report.append(this.displayMessage);
/* 148 */     report.append("\n\n");
/* 149 */     report.append(this.logContents);
/*     */     
/* 151 */     JTextPane textPanel = new JTextPane();
/* 152 */     textPanel.setText(report.toString());
/* 153 */     textPanel.setEditable(false);
/* 154 */     textPanel.setCaretPosition(0);
/*     */     
/* 156 */     JPanel panel = new JPanel();
/* 157 */     panel.setLayout(new BorderLayout());
/* 158 */     panel.setBorder(new EmptyBorder(10, 0, 10, 0));
/* 159 */     panel.setForeground(this.foregroundColor);
/* 160 */     panel.setBackground(this.backgroundColor);
/* 161 */     panel.add(new JScrollPane(textPanel), "Center");
/* 162 */     return panel;
/*     */   }
/*     */ 
/*     */   
/*     */   private Component buildHeader() {
/* 167 */     String headerText = this.headerTexts[(new Random()).nextInt(this.headerTexts.length)];
/*     */     
/* 169 */     JLabel label = new JLabel(headerText, 0);
/* 170 */     label.setFont(new Font("sans-serif", 1, 22));
/* 171 */     label.setForeground(this.foregroundColor);
/* 172 */     label.setBackground(this.backgroundColor);
/* 173 */     return label;
/*     */   }
/*     */ 
/*     */   
/*     */   private Component buildButtons() {
/* 178 */     String buttonText = this.buttonTexts[(new Random()).nextInt(this.buttonTexts.length)];
/*     */     
/* 180 */     this.closeButton = new JButton(buttonText);
/* 181 */     this.closeButton.setEnabled(false);
/* 182 */     this.closeButton.addActionListener(this);
/*     */     
/* 184 */     JPanel panel = new JPanel();
/* 185 */     panel.setLayout(new BorderLayout());
/* 186 */     panel.add(this.closeButton, "East");
/* 187 */     panel.setBackground(this.backgroundColor);
/* 188 */     panel.setForeground(this.foregroundColor);
/* 189 */     return panel;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPerformed(ActionEvent e) {
/* 195 */     shutdown();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void shutdown() {
/* 200 */     System.out.println(this.logMessage);
/* 201 */     WurmClientBase.performShutdown();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void crashed(Throwable e, String message) {
/* 206 */     String title = "Wurm Unlimited (client crash)";
/*     */ 
/*     */     
/* 209 */     String displayMessage = ((message != null) ? message : "Unfortunately, the Wurm Unlimited client crashed.") + " The error was: <" + e.getMessage() + ">\n\nIt's possible you might figure out what's wrong from the log file below, but if you can't, post the full log on the wurm unlimited forums, and someone else might be able to help you.";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     String logMessage = "Exiting Wurm after an Error";
/* 215 */     Color foreground = Color.BLACK;
/* 216 */     Color background = Color.RED;
/* 217 */     String[] HEADER_TEXTS = { "Argh, wurm crashed!", "Noo! Crash!", "Meh, client crash..", "Holy crash, Batman!" };
/* 218 */     String[] BUTTON_TEXTS = { "Bah!", "Noo!", "Argh!", "Damnit!" };
/*     */     
/* 220 */     System.out.println("====== CLIENT CRASH ======");
/* 221 */     System.out.println(message);
/* 222 */     e.printStackTrace();
/*     */     
/* 224 */     new ErrorReporterPanel("Wurm Unlimited (client crash)", displayMessage, "Exiting Wurm after an Error", foreground, background, HEADER_TEXTS, BUTTON_TEXTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void failed(Throwable e) {
/* 231 */     String title = "You found a bug!";
/*     */     
/* 233 */     String displayMessage = "Congratulations, you found a bug in the test client: <" + e.getMessage() + ">\n\nPlease post the console log below on the wurm unlimited forums, and describe what you were doing when it happened.";
/*     */ 
/*     */ 
/*     */     
/* 237 */     String logMessage = "Exiting Wurm after Assertion Failure";
/* 238 */     Color foreground = Color.BLACK;
/* 239 */     Color background = Color.GREEN;
/* 240 */     String[] HEADER_TEXTS = { "Bug found!", "Glitch in the Matrix!", "That's not supposed to happen!" };
/* 241 */     String[] BUTTON_TEXTS = { "Brilliant!", "Right on!", "Sweet!" };
/*     */     
/* 243 */     System.out.println("====== FAILED ASSERT ======");
/* 244 */     e.printStackTrace();
/*     */     
/* 246 */     new ErrorReporterPanel("You found a bug!", displayMessage, "Exiting Wurm after Assertion Failure", foreground, background, HEADER_TEXTS, BUTTON_TEXTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void wrongVersion(Throwable e) {
/* 253 */     String title = "Client version mismatch!";
/* 254 */     String displayMessage = e.getMessage() + "\n\nThe log below is only included in case there's a bug in the version checker.";
/*     */ 
/*     */     
/* 257 */     String logMessage = "Exiting Wurm after Wrong Version";
/* 258 */     Color foreground = Color.BLACK;
/* 259 */     Color background = Color.GREEN;
/* 260 */     String[] HEADER_TEXTS = { "Client version mismatch" };
/* 261 */     String[] BUTTON_TEXTS = { "I'll go update" };
/*     */     
/* 263 */     System.out.println("====== WRONG VERSION ======");
/* 264 */     e.printStackTrace();
/*     */     
/* 266 */     new ErrorReporterPanel("Client version mismatch!", displayMessage, "Exiting Wurm after Wrong Version", foreground, background, HEADER_TEXTS, BUTTON_TEXTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void disconnected(Throwable e) {
/* 273 */     String title = "Disconnected!";
/*     */     
/* 275 */     String displayMessage = "You got disconnected from the server for some reason: <" + e.getMessage() + ">\n\nLikely reasons include networks problems, the server going down for an update,and someone tripping over the cable.\n\nUsually reconnecting in a few minutes will solve the problem, but if it doesn't, post the console log below on the wurm unlimited forums, and someone might be able to help you.";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 283 */     String logMessage = "Exiting Wurm after Disconnecting";
/* 284 */     Color foreground = Color.BLACK;
/* 285 */     Color background = Color.LIGHT_GRAY;
/* 286 */     String[] HEADER_TEXTS = { "Disconnected!", "Connection lost!", "Hey, where did the server go!?" };
/* 287 */     String[] BUTTON_TEXTS = { "Oh.", "I see.", "Hmph.", "Right!" };
/*     */     
/* 289 */     System.out.println("====== DISCONNECTED ======");
/* 290 */     e.printStackTrace();
/*     */     
/* 292 */     new ErrorReporterPanel("Disconnected!", displayMessage, "Exiting Wurm after Disconnecting", foreground, background, HEADER_TEXTS, BUTTON_TEXTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void connectDenied(String message) {
/* 299 */     String title = "Login denied!";
/* 300 */     String displayMessage = "The server denied your connection attempt for the following reason: <" + message + ">\n\nIf you need help resolving this, please visit the wurm unlimited forums.";
/*     */ 
/*     */ 
/*     */     
/* 304 */     String logMessage = "Exiting Wurm after Connection Denied";
/* 305 */     Color foreground = Color.BLACK;
/* 306 */     Color background = Color.LIGHT_GRAY;
/* 307 */     String[] HEADER_TEXTS = { "No soup for you!", "Computer says no.", "BALETED" };
/* 308 */     String[] BUTTON_TEXTS = { "Oh.", "I see.", "Hmph.", "Right!" };
/*     */     
/* 310 */     System.out.println("====== CONNECT DENIED ======");
/* 311 */     System.out.println(message);
/*     */     
/* 313 */     new ErrorReporterPanel("Login denied!", displayMessage, "Exiting Wurm after Connection Denied", foreground, background, HEADER_TEXTS, BUTTON_TEXTS);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\ErrorReporterPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */