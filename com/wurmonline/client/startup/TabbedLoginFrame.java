/*      */ package com.wurmonline.client.startup;
/*      */ import com.wurmonline.client.ClientProperties;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.resources.Resources;
/*      */ import com.wurmonline.client.settings.GlobalData;
/*      */ import com.wurmonline.client.settings.Profile;
/*      */ import com.wurmonline.client.util.WurmStats;
/*      */ import com.wurmonline.client.util.WurmXMLStats;
/*      */ import java.awt.CardLayout;
/*      */ import java.awt.Container;
/*      */ import java.awt.Dimension;
/*      */ import java.awt.GridBagConstraints;
/*      */ import java.awt.GridLayout;
/*      */ import java.awt.Insets;
/*      */ import java.awt.Point;
/*      */ import java.awt.event.ActionEvent;
/*      */ import java.awt.event.ActionListener;
/*      */ import java.awt.event.MouseEvent;
/*      */ import java.awt.image.BufferedImage;
/*      */ import java.io.IOException;
/*      */ import java.net.URL;
/*      */ import java.util.List;
/*      */ import javax.swing.AbstractButton;
/*      */ import javax.swing.ButtonGroup;
/*      */ import javax.swing.JButton;
/*      */ import javax.swing.JCheckBox;
/*      */ import javax.swing.JComboBox;
/*      */ import javax.swing.JComponent;
/*      */ import javax.swing.JEditorPane;
/*      */ import javax.swing.JFrame;
/*      */ import javax.swing.JLabel;
/*      */ import javax.swing.JOptionPane;
/*      */ import javax.swing.JPanel;
/*      */ import javax.swing.JScrollPane;
/*      */ import javax.swing.JTabbedPane;
/*      */ import javax.swing.JTable;
/*      */ import javax.swing.JTextField;
/*      */ import javax.swing.JTextPane;
/*      */ import javax.swing.JToggleButton;
/*      */ import javax.swing.border.EmptyBorder;
/*      */ import javax.swing.event.DocumentEvent;
/*      */ import javax.swing.event.HyperlinkEvent;
/*      */ 
/*      */ public final class TabbedLoginFrame extends JFrame implements LoginFramesCallback, Options.OptionsCheckCallback {
/*      */   private static final String TAB_WELCOME = "Welcome";
/*      */   private static final String TAB_NEWS = "News";
/*      */   private static final String TAB_PACKS = "Pack updates";
/*   50 */   private final LoginFrameListener listener = new LoginFrameListener(); private static final String TAB_SETTINGS = "Settings"; private static final String TAB_EULA = "EULA"; private static final String TAB_CREDITS = "Credits"; public static TabbedLoginFrame instance;
/*   51 */   private final TabListener tabListener = new TabListener();
/*   52 */   private final MoveListener moveListener = new MoveListener();
/*      */   private boolean gameStarted = false;
/*   54 */   private List<String> checkedPackNames = null;
/*      */   
/*      */   private boolean firstTimeLaunch = false;
/*      */   
/*      */   private JComboBox<String> nameField;
/*      */   
/*      */   private JTextField passwordField;
/*      */   
/*      */   private JCheckBox rememberPassword;
/*      */   
/*      */   private JCheckBox eulaAccepted;
/*      */   
/*      */   private JComponent viewPanel;
/*      */   
/*      */   private UpdateView updatePanel;
/*      */   
/*      */   private OptionsView settingsPanel;
/*      */   
/*      */   private JButton quitButton;
/*      */   
/*      */   private JButton playButton;
/*      */   private JLabel disabledWarningLabel;
/*      */   private Timer statusUpdateTimer;
/*      */   private JComponent statusPanel;
/*      */   private JEditorPane wurmStatus;
/*      */   private JTable serverStatus;
/*   80 */   private final int statusUpdateInterval = 30000;
/*   81 */   private final String[] statusColNames = new String[] { "Server", "Status", "Players" };
/*      */   
/*   83 */   private final Profile profile = Profile.getProfile();
/*      */   
/*      */   private static final int MIN_PASSWORD_LENGTH = 3;
/*      */   
/*      */   private static final int MAX_PASSWORD_LENGTH = 40;
/*      */   
/*      */   private TabbedLoginFrame(boolean undecorated, boolean firstTime) {
/*   90 */     super("Wurm Startup " + (ClientProperties.isTest() ? ("(" + ClientProperties.getCommitSha() + ")") : ""));
/*   91 */     this.firstTimeLaunch = firstTime;
/*      */     
/*   93 */     setDefaultCloseOperation(0);
/*   94 */     addWindowListener(this.listener);
/*   95 */     addMouseListener(this.moveListener);
/*   96 */     addMouseMotionListener(this.moveListener);
/*      */     
/*   98 */     String[] iconNames = WurmStage.getIconNames();
/*   99 */     List<BufferedImage> icons = new ArrayList<>();
/*  100 */     for (String iconName : iconNames)
/*      */     {
/*  102 */       icons.add(Computer.loadIcon(iconName));
/*      */     }
/*  104 */     setIconImages((List)icons);
/*  105 */     populateContentPane(getContentPane());
/*      */ 
/*      */     
/*  108 */     setUndecorated(undecorated);
/*      */ 
/*      */     
/*  111 */     pack();
/*      */     
/*  113 */     setLocationRelativeTo((Component)null);
/*  114 */     this.updatePanel.startUpdate(false);
/*      */   }
/*      */ 
/*      */   
/*      */   private void populateContentPane(Container contentPane) {
/*  119 */     contentPane.setLayout(new GridBagLayout());
/*      */     
/*  121 */     GridBagConstraints cViews = new GridBagConstraints();
/*  122 */     cViews.fill = 1;
/*  123 */     cViews.gridwidth = -1;
/*  124 */     cViews.gridheight = 0;
/*  125 */     cViews.weightx = 1.0D;
/*  126 */     cViews.weighty = 1.0D;
/*      */     
/*  128 */     GridBagConstraints cTabs = new GridBagConstraints();
/*  129 */     cTabs.fill = 2;
/*      */ 
/*      */     
/*  132 */     cTabs.weightx = 1.0D;
/*  133 */     cTabs.weighty = 0.0D;
/*      */     
/*  135 */     GridBagConstraints cLogin = new GridBagConstraints();
/*  136 */     cLogin.fill = 1;
/*      */ 
/*      */     
/*  139 */     cLogin.weightx = 1.0D;
/*  140 */     cLogin.weighty = 1.0D;
/*      */     
/*  142 */     this.viewPanel = buildViewsPanel();
/*  143 */     JComponent tabsPanel = buildTabsPanel();
/*  144 */     this.statusPanel = buildStatusPanel();
/*  145 */     ActionListener statusUpdate = e -> {
/*      */         if (WurmStats.getInstance().refresh()) {
/*      */           updateStatusPanel();
/*      */         }
/*      */       };
/*  150 */     this.statusUpdateTimer = new Timer(30000, statusUpdate);
/*  151 */     this.statusUpdateTimer.start();
/*  152 */     JComponent loginPanel = buildLoginPanel();
/*      */     
/*  154 */     tabsPanel.add(this.statusPanel);
/*      */     
/*  156 */     this.viewPanel.setPreferredSize(new Dimension(640, 630));
/*  157 */     tabsPanel.setPreferredSize(new Dimension(200, 440));
/*  158 */     loginPanel.setPreferredSize(new Dimension(200, 160));
/*      */     
/*  160 */     EmptyBorder border = new EmptyBorder(10, 10, 10, 10);
/*  161 */     this.viewPanel.setBorder(border);
/*  162 */     tabsPanel.setBorder(border);
/*  163 */     loginPanel.setBorder(border);
/*      */     
/*  165 */     contentPane.add(this.viewPanel, cViews);
/*  166 */     contentPane.add(tabsPanel, cTabs);
/*  167 */     contentPane.add(loginPanel, cLogin);
/*      */   }
/*      */ 
/*      */   
/*      */   private JComponent buildViewsPanel() {
/*  172 */     JPanel pane = new JPanel();
/*  173 */     pane.setLayout(new CardLayout());
/*      */     
/*  175 */     this.settingsPanel = new OptionsView(this);
/*      */     
/*  177 */     pane.add(buildWelcomeView(), "Welcome");
/*  178 */     pane.add(buildNewsView(), "News");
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
/*  190 */     this.updatePanel = new UpdateView(this);
/*  191 */     pane.add(this.updatePanel, "Pack updates");
/*  192 */     pane.add(this.settingsPanel, "Settings");
/*  193 */     pane.add(buildTermsView(), "EULA");
/*  194 */     pane.add(buildCreditsView(), "Credits");
/*      */     
/*  196 */     return pane;
/*      */   }
/*      */ 
/*      */   
/*      */   private JComponent buildTabsPanel() {
/*  201 */     JPanel tabs = new JPanel();
/*  202 */     JPanel btns = new JPanel();
/*  203 */     ButtonGroup group = new ButtonGroup();
/*      */     
/*  205 */     tabs.setLayout(new GridLayout(0, 1));
/*  206 */     btns.setLayout(new GridLayout(0, 1));
/*      */     
/*  208 */     AbstractButton welcome = makeButton("Welcome", group);
/*  209 */     AbstractButton news = makeButton("News", group);
/*      */     
/*  211 */     if (this.firstTimeLaunch) {
/*  212 */       welcome.setSelected(true);
/*      */     } else {
/*  214 */       news.doClick();
/*      */     } 
/*  216 */     btns.add(welcome);
/*  217 */     btns.add(news);
/*  218 */     btns.add(makeButton("Pack updates", group));
/*  219 */     btns.add(makeButton("Settings", group));
/*  220 */     btns.add(makeButton("EULA", group));
/*  221 */     btns.add(makeButton("Credits", group));
/*      */     
/*  223 */     tabs.add(btns);
/*      */     
/*  225 */     return tabs;
/*      */   }
/*      */   
/*      */   private void updateStatusPanel() {
/*  229 */     WurmXMLStats stats = WurmStats.getInstance().getStats();
/*  230 */     if (!stats.isLoaded())
/*      */       return; 
/*  232 */     this.serverStatus.setModel(new DefaultTableModel((Object[][])stats.getServerTable(), (Object[])this.statusColNames));
/*  233 */     this.serverStatus.getTableHeader().setPreferredSize(new Dimension(180, 18));
/*  234 */     this.serverStatus.getColumnModel().getColumn(0).setPreferredWidth(80);
/*  235 */     this.serverStatus.getColumnModel().getColumn(1).setPreferredWidth(50);
/*  236 */     this.serverStatus.getColumnModel().getColumn(2).setPreferredWidth(50);
/*  237 */     this.wurmStatus.setText("<span style='font-family: sans-serif; font-size: 10px;'><b>Time & Wind</b><br/>" + stats
/*  238 */         .getWurmTime() + "<br/>" + stats
/*  239 */         .getWeather() + "</span>");
/*      */   }
/*      */ 
/*      */   
/*      */   private JComponent buildStatusPanel() {
/*  244 */     WurmXMLStats stats = WurmStats.getInstance().getStats();
/*  245 */     if (!stats.isLoaded()) {
/*  246 */       return new JPanel();
/*      */     }
/*      */     
/*  249 */     this.serverStatus = new JTable();
/*  250 */     JScrollPane scrollPane = new JScrollPane(this.serverStatus);
/*  251 */     this.serverStatus.setEnabled(false);
/*  252 */     this.serverStatus.setFillsViewportHeight(true);
/*  253 */     scrollPane.setPreferredSize(new Dimension(180, 180));
/*      */ 
/*      */     
/*  256 */     this.wurmStatus = new JEditorPane("text/html", "Loading...");
/*  257 */     this.wurmStatus.setEditable(false);
/*  258 */     this.wurmStatus.setPreferredSize(new Dimension(180, 180));
/*  259 */     JScrollPane statsScroll = new JScrollPane(this.wurmStatus);
/*  260 */     statsScroll.setPreferredSize(new Dimension(180, 180));
/*      */ 
/*      */     
/*  263 */     JTabbedPane status = new JTabbedPane();
/*  264 */     status.setPreferredSize(new Dimension(185, 190));
/*  265 */     status.addTab("Servers", scrollPane);
/*  266 */     status.addTab("Time & Wind", statsScroll);
/*      */     
/*  268 */     updateStatusPanel();
/*  269 */     return status;
/*      */   }
/*      */ 
/*      */   
/*      */   private AbstractButton makeButton(String text, ButtonGroup group) {
/*  274 */     JToggleButton button = new JToggleButton(text);
/*  275 */     button.addActionListener(this.tabListener);
/*  276 */     button.setActionCommand(text);
/*  277 */     group.add(button);
/*  278 */     return button;
/*      */   }
/*      */ 
/*      */   
/*      */   private void showView(String view) {
/*  283 */     CardLayout cl = (CardLayout)this.viewPanel.getLayout();
/*  284 */     cl.show(this.viewPanel, view);
/*      */   }
/*      */ 
/*      */   
/*      */   private JComponent buildLoginPanel() {
/*  289 */     JPanel loginPanel = new JPanel();
/*  290 */     loginPanel.setLayout(new GridBagLayout());
/*  291 */     Insets insets = new Insets(2, 2, 2, 2);
/*      */     
/*  293 */     GridBagConstraints cField = new GridBagConstraints();
/*  294 */     cField.weightx = 1.0D;
/*  295 */     cField.fill = 2;
/*  296 */     cField.gridwidth = 0;
/*  297 */     cField.insets = insets;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  305 */     GridBagConstraints cButton = new GridBagConstraints();
/*  306 */     cButton.fill = 0;
/*  307 */     cButton.gridwidth = 1;
/*  308 */     cButton.insets = insets;
/*      */     
/*  310 */     GridBagConstraints cFiller = new GridBagConstraints();
/*  311 */     cFiller.weightx = 1.0D;
/*  312 */     cFiller.gridwidth = 1;
/*      */ 
/*      */ 
/*      */     
/*  316 */     JLabel nameLabel = new JLabel("Name: ");
/*  317 */     JLabel passwordLabel = new JLabel("Password: ");
/*      */     
/*  319 */     this.nameField = new JComboBox<>();
/*  320 */     this.passwordField = new JPasswordField();
/*      */     
/*  322 */     this.rememberPassword = new JCheckBox("Remember password");
/*  323 */     this.eulaAccepted = new JCheckBox("I agree to the terms");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  333 */     this.disabledWarningLabel = new JLabel(" ", 4);
/*  334 */     this.disabledWarningLabel.setFont(this.disabledWarningLabel.getFont().deriveFont(2));
/*  335 */     this.disabledWarningLabel.setForeground(Color.RED);
/*      */     
/*  337 */     this.quitButton = new JButton("Quit");
/*  338 */     this.playButton = new JButton("Play");
/*      */ 
/*      */ 
/*      */     
/*  342 */     loginPanel.add(nameLabel, cField);
/*  343 */     loginPanel.add(this.nameField, cField);
/*      */     
/*  345 */     loginPanel.add(passwordLabel, cField);
/*  346 */     loginPanel.add(this.passwordField, cField);
/*      */     
/*  348 */     loginPanel.add(this.rememberPassword, cField);
/*      */     
/*  350 */     loginPanel.add(this.eulaAccepted, cField);
/*      */ 
/*      */ 
/*      */     
/*  354 */     loginPanel.add(this.disabledWarningLabel, cField);
/*      */     
/*  356 */     loginPanel.add(new JLabel(), cFiller);
/*  357 */     loginPanel.add(this.playButton, cButton);
/*  358 */     loginPanel.add(this.quitButton, cButton);
/*      */ 
/*      */ 
/*      */     
/*  362 */     this.nameField.setEditable(true);
/*  363 */     this.nameField.setModel(new DefaultComboBoxModel<>(this.profile.getPlayerList()));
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
/*  374 */     this.nameField.setSelectedItem(this.profile.getPlayer());
/*  375 */     this.passwordField.setText(this.profile.getPassword());
/*      */     
/*  377 */     configChanged();
/*      */ 
/*      */ 
/*      */     
/*  381 */     this.nameField.addActionListener(this.listener);
/*  382 */     this.passwordField.getDocument().addDocumentListener(this.listener);
/*      */     
/*  384 */     this.eulaAccepted.addActionListener(this.listener);
/*      */ 
/*      */     
/*  387 */     this.playButton.addActionListener(this.listener);
/*  388 */     this.quitButton.addActionListener(this.listener);
/*      */     
/*  390 */     return loginPanel;
/*      */   }
/*      */ 
/*      */   
/*      */   private Container buildWelcomeView() {
/*      */     String welcomePage;
/*  396 */     JEditorPane welcomePane = new JEditorPane();
/*  397 */     welcomePane.setText("  Loading..");
/*  398 */     welcomePane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  399 */     welcomePane.setEditable(false);
/*  400 */     welcomePane.addHyperlinkListener(this.listener);
/*      */ 
/*      */     
/*  403 */     if (this.firstTimeLaunch) {
/*  404 */       welcomePage = "html/welcome_first_time.html";
/*      */     } else {
/*  406 */       welcomePage = "html/welcome.html";
/*      */     } 
/*  408 */     URL welcomeSource = WurmClientBase.class.getResource(welcomePage);
/*      */     
/*      */     try {
/*  411 */       welcomePane.setPage(welcomeSource);
/*      */     }
/*  413 */     catch (IOException e) {
/*      */       
/*  415 */       welcomePane.setText("<html>Failed to load the welcome page. Please let a developer know.");
/*      */     } 
/*      */     
/*  418 */     return new JScrollPane(welcomePane);
/*      */   }
/*      */ 
/*      */   
/*      */   private Container buildNewsView() {
/*  423 */     JTabbedPane tabbedPane = new JTabbedPane();
/*  424 */     tabbedPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*      */     
/*  426 */     tabbedPane.addTab("Update News", updateNewsView());
/*  427 */     tabbedPane.addTab("Client Changelog", updateClientView());
/*  428 */     tabbedPane.addTab("Art Changelog", updateArtView());
/*      */     
/*  430 */     return tabbedPane;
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
/*      */   public void setPackChangelog(String changelog) {}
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
/*      */   private Thread getNewsPageLoader(JEditorPane newsPane, String newsPage) {
/*  470 */     return new Thread(() -> {
/*      */           try {
/*      */             newsPane.setPage(newsPage);
/*      */ 
/*      */             
/*      */             newsPane.setContentType("text/html;charset=UTF-8");
/*  476 */           } catch (IOException e) {
/*      */             newsPane.setContentType("text/html");
/*      */             newsPane.setText("<html><h1>Failed to load the news page.</h1><p>It might just be a connection hiccup, so don't give up just yet.<p>If the pack update also fails, it's probably a connection problem. It's also possible the web server is offline or overloaded. Using a utility like ping or traceroute can help you find out which it is, if you know them.<p>You can also connect to the Wurm Online IRC channel #wurm on irc.rizon.net (<a href='http://www.rizon.net/index.php?do=chat'>browser link</a>, join the room with <kbd>/join #wurm</kbd>) to ask for help and information about the server status.<p>Even if you can't play right now, please try again later. Wurm is waiting!");
/*      */           } 
/*      */         }"News page loader");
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
/*      */   private Container updateNewsView() {
/*      */     String newsPage;
/*  495 */     JEditorPane newsPane = new JEditorPane();
/*  496 */     newsPane.setText("  Loading..");
/*  497 */     newsPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  498 */     newsPane.setEditable(false);
/*  499 */     newsPane.addHyperlinkListener(this.listener);
/*      */ 
/*      */     
/*  502 */     if (WurmMain.USES_TEST_SERVER) {
/*  503 */       newsPage = "http://www.wurmonline.com/ontest/";
/*      */     } else {
/*  505 */       newsPage = "http://www.wurmonline.com/ingame2/";
/*      */     } 
/*  507 */     Thread t = getNewsPageLoader(newsPane, newsPage);
/*  508 */     t.setDaemon(true);
/*  509 */     t.start();
/*      */     
/*  511 */     return new JScrollPane(newsPane);
/*      */   }
/*      */   
/*      */   private Container updateClientView() {
/*      */     String newsPage;
/*  516 */     JEditorPane newsPane = new JEditorPane();
/*  517 */     newsPane.setText("  Loading..");
/*  518 */     newsPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  519 */     newsPane.setEditable(false);
/*  520 */     newsPane.addHyperlinkListener(this.listener);
/*      */ 
/*      */ 
/*      */     
/*  524 */     if (WurmMain.IS_TEST_CLIENT) {
/*      */       
/*  526 */       if (WurmMain.USES_TEST_SERVER)
/*      */       {
/*  528 */         newsPage = "http://www.wurmonline.com/ingame2/client-test.php";
/*      */       }
/*      */       else
/*      */       {
/*  532 */         newsPage = "http://www.wurmonline.com/ingame2/client-unstable.php";
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  537 */       newsPage = "http://www.wurmonline.com/ingame2/client.php";
/*      */     } 
/*      */     
/*  540 */     Thread t = getNewsPageLoader(newsPane, newsPage);
/*  541 */     t.setDaemon(true);
/*  542 */     t.start();
/*      */     
/*  544 */     return new JScrollPane(newsPane);
/*      */   }
/*      */   
/*      */   private Container updateArtView() {
/*      */     String newsPage;
/*  549 */     JEditorPane newsPane = new JEditorPane();
/*  550 */     newsPane.setText("  Loading..");
/*  551 */     newsPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  552 */     newsPane.setEditable(false);
/*  553 */     newsPane.addHyperlinkListener(this.listener);
/*      */ 
/*      */ 
/*      */     
/*  557 */     if (WurmMain.IS_TEST_CLIENT) {
/*      */       
/*  559 */       if (WurmMain.USES_TEST_SERVER)
/*      */       {
/*  561 */         newsPage = "http://www.wurmonline.com/ingame2/art-test.php";
/*      */       }
/*      */       else
/*      */       {
/*  565 */         newsPage = "http://www.wurmonline.com/ingame2/art.php";
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  570 */       newsPage = "http://www.wurmonline.com/ingame2/art.php";
/*      */     } 
/*      */     
/*  573 */     Thread t = getNewsPageLoader(newsPane, newsPage);
/*  574 */     t.setDaemon(true);
/*  575 */     t.start();
/*      */     
/*  577 */     return new JScrollPane(newsPane);
/*      */   }
/*      */ 
/*      */   
/*      */   private Container buildTermsView() {
/*  582 */     JEditorPane eulaPane = new JEditorPane();
/*  583 */     eulaPane.setText("  Loading..");
/*  584 */     eulaPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  585 */     eulaPane.setEditable(false);
/*  586 */     eulaPane.addHyperlinkListener(this.listener);
/*      */     
/*  588 */     URL eulaSource = WurmClientBase.class.getResource("html/eula.html");
/*      */     
/*      */     try {
/*  591 */       eulaPane.setPage(eulaSource);
/*      */     }
/*  593 */     catch (IOException e) {
/*      */       
/*  595 */       eulaPane.setText("<html>Failed to load the EULA page. Please let a developer know.");
/*      */     } 
/*      */     
/*  598 */     return new JScrollPane(eulaPane);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private Container buildCreditsView() {
/*  604 */     JEditorPane creditsPane = new JEditorPane();
/*  605 */     creditsPane.setText("  Loading..");
/*  606 */     creditsPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  607 */     creditsPane.setEditable(false);
/*  608 */     creditsPane.addHyperlinkListener(this.listener);
/*      */     
/*  610 */     URL creditsSource = WurmClientBase.class.getResource("html/credits.html");
/*      */     
/*      */     try {
/*  613 */       creditsPane.setPage(creditsSource);
/*      */     }
/*  615 */     catch (IOException e) {
/*      */       
/*  617 */       creditsPane.setText("<html>Failed to load the credits page. Please let a developer know.");
/*      */     } 
/*      */     
/*  620 */     return new JScrollPane(creditsPane);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void configChanged() {
/*  626 */     this.eulaAccepted.setSelected(Options.readEula.value());
/*  627 */     this.rememberPassword.setSelected(Options.rememberPassword.value());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPacksReady(List<String> packNames) {
/*  634 */     this.checkedPackNames = packNames;
/*  635 */     checkEnabled();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Frame getFrame() {
/*  641 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   Profile getProfile() {
/*  646 */     return this.profile;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkEnabled() {
/*  652 */     String reason = checkEnabledReason();
/*      */     
/*  654 */     boolean ok = (reason == null);
/*      */     
/*  656 */     if (!ok) {
/*      */       
/*  658 */       this.disabledWarningLabel.setText(reason);
/*      */     }
/*      */     else {
/*      */       
/*  662 */       this.disabledWarningLabel.setText(" ");
/*      */     } 
/*      */     
/*  665 */     this.playButton.setEnabled(ok);
/*      */   }
/*      */ 
/*      */   
/*      */   private String checkEnabledReason() {
/*  670 */     String charName = (String)this.nameField.getSelectedItem();
/*  671 */     if (charName == null) {
/*  672 */       return "No player name selected.";
/*      */     }
/*  674 */     charName = charName.trim();
/*      */     
/*  676 */     if (charName.length() <= 2)
/*      */     {
/*  678 */       return "The name is too short";
/*      */     }
/*  680 */     if (charName.length() >= 32)
/*      */     {
/*  682 */       return "The name is too long";
/*      */     }
/*      */     
/*  685 */     for (int i = 0; i < charName.length(); i++) {
/*      */       
/*  687 */       if (!Character.isLetter(charName.charAt(i)))
/*      */       {
/*  689 */         return "The name contains weird letters";
/*      */       }
/*      */     } 
/*      */     
/*  693 */     String password = this.passwordField.getText().trim();
/*  694 */     if (password.length() < 3)
/*      */     {
/*  696 */       return "The password is too short";
/*      */     }
/*  698 */     if (password.length() > 40)
/*      */     {
/*  700 */       return "The password is too long";
/*      */     }
/*      */     
/*  703 */     if (!Options.readEula.value())
/*      */     {
/*  705 */       return "You must read and agree to the EULA to play the game.";
/*      */     }
/*      */     
/*  708 */     if (this.checkedPackNames == null)
/*      */     {
/*  710 */       return "Downloading " + this.updatePanel.getPackName() + " " + (int)this.updatePanel.getTotalProgress() + "%";
/*      */     }
/*      */     
/*  713 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private synchronized void prepareGameStart() {
/*  718 */     if (this.gameStarted) {
/*      */       return;
/*      */     }
/*  721 */     this.gameStarted = true;
/*  722 */     this.statusUpdateTimer.stop();
/*  723 */     String username = (String)this.nameField.getSelectedItem();
/*  724 */     if (this.nameField.getSelectedIndex() == -1) {
/*      */       
/*  726 */       this.profile.createPlayer(username);
/*  727 */       this.profile.loadPlayer(username);
/*      */     } 
/*  729 */     if (this.rememberPassword.isSelected()) {
/*      */       
/*  731 */       this.profile.setPassword(this.passwordField.getText());
/*      */     }
/*      */     else {
/*      */       
/*  735 */       this.profile.setPassword(null);
/*      */     } 
/*  737 */     this.profile.associateConfig();
/*  738 */     this.settingsPanel.save();
/*      */     
/*  740 */     Options.rememberPassword.set(this.rememberPassword.isSelected());
/*      */     
/*  742 */     WurmClientBase.setPassword(this.passwordField.getText());
/*  743 */     WurmClientBase.setUsername(username);
/*  744 */     WurmClientBase.setExtraTileData(Options.isExtraTileData.value());
/*      */     
/*  746 */     if (this.checkedPackNames == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  752 */     Resources resources = new Resources(GlobalData.getPackDirectory(), this.checkedPackNames);
/*  753 */     if (!this.updatePanel.verify()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  763 */     LwjglClient.setStartupDevice(getGraphicsConfiguration().getDevice());
/*      */ 
/*      */     
/*  766 */     setVisible(false);
/*      */ 
/*      */     
/*  769 */     Options.checkOptionsVersion();
/*      */     
/*  771 */     dispose();
/*      */ 
/*      */     
/*  774 */     System.gc();
/*      */     
/*  776 */     WurmClientBase.launch(this.profile.launchProfile(), resources, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void performExit() {
/*  782 */     setVisible(false);
/*  783 */     WurmClientBase.performShutdown();
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkUsageDataPermission() {
/*  788 */     int setting = Options.sendClientData.value();
/*      */     
/*  790 */     if (setting == 1)
/*  791 */       return true; 
/*  792 */     if (setting == 2) {
/*  793 */       return false;
/*      */     }
/*  795 */     String[] options = { "Yes", "No", "Always send data" };
/*      */ 
/*      */     
/*  798 */     int result = JOptionPane.showOptionDialog(this, new String[] { "To help with improving the game, the client can submit useful data to the client team.", "The data submitted includes the game configuration used, supported OpenGL features, and computer info like OS and graphics card.", "We anonymize the data before sending it, username and everything.", "Allow the client to submit data? (You can permanently disable sending data with the 'submit client data' setting.)" }, "Submit client data?", -1, 3, null, (Object[])options, options[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  807 */     if (result == 2)
/*      */     {
/*  809 */       Options.sendClientData.set(1);
/*      */     }
/*  811 */     return (result == 0 || result == 2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void showMessageDialog(String message) {
/*  817 */     JOptionPane.showMessageDialog(this, formatMessage(message), "Upgrading old settings", 2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean showConfirmDialog(String message) {
/*  823 */     int result = JOptionPane.showConfirmDialog(this, formatMessage(message), "Upgrading old settings", 2);
/*      */     
/*  825 */     return (result == 0);
/*      */   }
/*      */ 
/*      */   
/*      */   private Object formatMessage(String message) {
/*  830 */     JTextPane text = new JTextPane();
/*  831 */     text.setText(message);
/*  832 */     text.setEditable(false);
/*  833 */     JScrollPane scroll = new JScrollPane(text);
/*  834 */     scroll.setPreferredSize(new Dimension(400, 150));
/*  835 */     return scroll;
/*      */   }
/*      */ 
/*      */   
/*      */   public static void startThread(JFrame previous) {
/*  840 */     boolean usingCustom = false;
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
/*  871 */     EventQueue.invokeLater(() -> {
/*      */           try {
/*      */             boolean firstTime = !GlobalData.isWurmInstalled();
/*      */             
/*      */             if (firstTime) {
/*      */               GlobalData.setWurmInstalled(true);
/*      */             }
/*      */             
/*      */             instance = new TabbedLoginFrame(false, firstTime);
/*      */             
/*      */             previous.setVisible(false);
/*      */             previous.dispose();
/*      */             instance.setVisible(true);
/*  884 */           } catch (Throwable e) {
/*      */             WurmClientBase.processError(e, "while launching login");
/*      */           } finally {
/*      */             System.out.println(">>> LoginFrame queue entry exiting.");
/*      */           } 
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final class LoginFrameListener
/*      */     extends WindowAdapter
/*      */     implements HyperlinkListener, ActionListener, DocumentListener
/*      */   {
/*      */     private boolean noEvents;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void hyperlinkUpdate(HyperlinkEvent evt) {
/*  907 */       if (evt.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
/*      */         
/*  909 */         String href = evt.getDescription();
/*  910 */         if (href.startsWith("file:")) {
/*      */           
/*  912 */           JEditorPane src = (JEditorPane)evt.getSource();
/*      */           
/*      */           try {
/*  915 */             src.setPage(href);
/*      */           }
/*  917 */           catch (IOException e) {
/*      */             
/*  919 */             src.setText("Could not load " + href);
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/*  924 */           Computer.openURL(href);
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void actionPerformed(ActionEvent evt) {
/*  934 */       if (this.noEvents) {
/*      */         return;
/*      */       }
/*  937 */       Object src = evt.getSource();
/*      */       
/*  939 */       if (src == TabbedLoginFrame.this.nameField) {
/*      */         
/*  941 */         if (TabbedLoginFrame.this.nameField.getSelectedIndex() > -1) {
/*      */ 
/*      */           
/*  944 */           if (!TabbedLoginFrame.this.settingsPanel.prepareConfigChange()) {
/*      */             
/*  946 */             this.noEvents = true;
/*  947 */             TabbedLoginFrame.this.nameField.setSelectedItem(TabbedLoginFrame.this.profile.getPlayer());
/*  948 */             this.noEvents = false;
/*      */             
/*      */             return;
/*      */           } 
/*      */           
/*  953 */           String playerName = (String)TabbedLoginFrame.this.nameField.getSelectedItem();
/*  954 */           TabbedLoginFrame.this.profile.loadPlayer(playerName);
/*      */           
/*  956 */           TabbedLoginFrame.this.passwordField.setText(TabbedLoginFrame.this.profile.getPassword());
/*      */           
/*  958 */           TabbedLoginFrame.this.settingsPanel.load();
/*      */         } 
/*  960 */         TabbedLoginFrame.this.checkEnabled();
/*      */       }
/*  962 */       else if (src == TabbedLoginFrame.this.playButton) {
/*      */         
/*      */         try
/*      */         {
/*  966 */           TabbedLoginFrame.this.prepareGameStart();
/*      */         }
/*  968 */         catch (Throwable e)
/*      */         {
/*  970 */           WurmClientBase.processError(e, "while setting up game");
/*      */         }
/*      */         finally
/*      */         {
/*  974 */           System.out.println(">>> Launch queue entry exiting.");
/*      */         }
/*      */       
/*  977 */       } else if (src == TabbedLoginFrame.this.quitButton) {
/*      */         
/*  979 */         System.out.println("Quitting Wurm after Quit button was clicked");
/*  980 */         TabbedLoginFrame.this.performExit();
/*      */       }
/*  982 */       else if (src == TabbedLoginFrame.this.eulaAccepted) {
/*      */         
/*  984 */         Options.readEula.set(TabbedLoginFrame.this.eulaAccepted.isSelected());
/*  985 */         TabbedLoginFrame.this.checkEnabled();
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void changedUpdate(DocumentEvent e) {
/*  998 */       TabbedLoginFrame.this.checkEnabled();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void insertUpdate(DocumentEvent e) {
/* 1004 */       TabbedLoginFrame.this.checkEnabled();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void removeUpdate(DocumentEvent e) {
/* 1010 */       TabbedLoginFrame.this.checkEnabled();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void windowClosing(WindowEvent evt) {
/* 1017 */       TabbedLoginFrame.this.performExit();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   class TabListener
/*      */     implements ActionListener
/*      */   {
/*      */     public void actionPerformed(ActionEvent evt) {
/* 1030 */       TabbedLoginFrame.this.showView(evt.getActionCommand());
/*      */     }
/*      */   }
/*      */   
/*      */   class MoveListener
/*      */     extends MouseAdapter
/*      */   {
/* 1037 */     private final Point origin = new Point();
/* 1038 */     private final Point current = new Point();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void mousePressed(MouseEvent evt) {
/* 1047 */       this.origin.x = evt.getX();
/* 1048 */       this.origin.y = evt.getY();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void mouseDragged(MouseEvent evt) {
/* 1054 */       TabbedLoginFrame.this.getLocation(this.current);
/* 1055 */       this.current.x += evt.getX() - this.origin.x;
/* 1056 */       this.current.y += evt.getY() - this.origin.y;
/* 1057 */       TabbedLoginFrame.this.setLocation(this.current);
/*      */     }
/*      */     
/*      */     public void mouseMoved(MouseEvent evt) {}
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\TabbedLoginFrame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */