/*     */ package com.wurmonline.client.launcherfx;
/*     */ 
/*     */ import com.sun.javafx.webkit.Accessor;
/*     */ import com.sun.webkit.WebPage;
/*     */ import com.sun.webkit.graphics.WCPoint;
/*     */ import com.wurmonline.client.LwjglClient;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.Resources;
/*     */ import com.wurmonline.client.settings.GlobalData;
/*     */ import com.wurmonline.client.settings.Profile;
/*     */ import com.wurmonline.client.startup.packs.MultiPack;
/*     */ import com.wurmonline.client.startup.packs.MultiPackUpdater;
/*     */ import java.awt.Color;
/*     */ import java.awt.GraphicsDevice;
/*     */ import java.awt.GraphicsEnvironment;
/*     */ import java.awt.Rectangle;
/*     */ import java.io.IOException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.ResourceBundle;
/*     */ import java.util.Set;
/*     */ import java.util.Timer;
/*     */ import java.util.TimerTask;
/*     */ import javafx.application.Application;
/*     */ import javafx.application.Platform;
/*     */ import javafx.beans.value.ObservableValue;
/*     */ import javafx.collections.FXCollections;
/*     */ import javafx.collections.ListChangeListener;
/*     */ import javafx.fxml.FXML;
/*     */ import javafx.fxml.FXMLLoader;
/*     */ import javafx.fxml.Initializable;
/*     */ import javafx.geometry.Rectangle2D;
/*     */ import javafx.scene.Node;
/*     */ import javafx.scene.Parent;
/*     */ import javafx.scene.Scene;
/*     */ import javafx.scene.control.Alert;
/*     */ import javafx.scene.control.ButtonType;
/*     */ import javafx.scene.control.CheckBox;
/*     */ import javafx.scene.control.ComboBox;
/*     */ import javafx.scene.control.Dialog;
/*     */ import javafx.scene.control.Label;
/*     */ import javafx.scene.control.ProgressBar;
/*     */ import javafx.scene.input.MouseEvent;
/*     */ import javafx.scene.input.ScrollEvent;
/*     */ import javafx.scene.layout.GridPane;
/*     */ import javafx.scene.paint.Color;
/*     */ import javafx.scene.paint.Paint;
/*     */ import javafx.scene.text.Font;
/*     */ import javafx.scene.web.WebEngine;
/*     */ import javafx.scene.web.WebView;
/*     */ import javafx.stage.Screen;
/*     */ import org.w3c.dom.Document;
/*     */ 
/*     */ public final class WurmLauncherFX extends WurmStage implements Initializable, MultiPackListener {
/*     */   private final Application application;
/*     */   private final Runnable callback;
/*     */   @FXML
/*     */   private AnchorPane root;
/*     */   @FXML
/*     */   private Button playButton;
/*     */   @FXML
/*     */   private Pagination newsPagination;
/*     */   private final String[] labels;
/*     */   private final WebView[] pages;
/*     */   @FXML
/*     */   private Label previousLabel;
/*     */   @FXML
/*     */   private Label nextLabel;
/*     */   
/*     */   WurmLauncherFX(Application application, Runnable callback) { Parent root;
/*  75 */     this.labels = new String[] { "Welcome", "News", "Credits" };
/*  76 */     this.pages = new WebView[3];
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
/*  98 */     this.profile = Profile.getProfile();
/*     */ 
/*     */     
/* 101 */     this.checkedPackNames = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     this.realName = "";
/*     */ 
/*     */     
/* 114 */     this.serverState = 0;
/*     */ 
/*     */     
/* 117 */     this.application = application;
/* 118 */     this.callback = callback;
/*     */     
/* 120 */     this.downloadDialog = new DownloadDialog();
/*     */     
/* 122 */     this.updateHandler = new MultiPackUpdater(this);
/*     */     
/* 124 */     Platform.setImplicitExit(false);
/* 125 */     Font.loadFont(WurmClientBase.class.getResource("PalatinoLTStd-Roman.otf").toExternalForm(), 10.0D);
/*     */     
/* 127 */     initStyle(StageStyle.TRANSPARENT);
/*     */     
/*     */     try {
/* 130 */       FXMLLoader loader = new FXMLLoader(getClass().getResource("Launcher.fxml"));
/* 131 */       loader.setController(this);
/* 132 */       root = (Parent)loader.load();
/* 133 */       root.setStyle("-fx-background-color: transparent;");
/* 134 */     } catch (IOException ex) {
/*     */       
/* 136 */       WurmClientBase.processError(ex, "while loading launcher data");
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     Scene scene = new Scene(root, 1080.0D, 730.0D);
/* 141 */     scene.setFill(null);
/*     */     
/* 143 */     String css = WurmLauncherFX.class.getResource("Launcher.css").toExternalForm();
/* 144 */     scene.getStylesheets().clear();
/* 145 */     scene.getStylesheets().add(css);
/*     */     
/* 147 */     setTitle("Wurm Unlimited");
/* 148 */     setScene(scene); } @FXML private VBox serverStatusBox; private Timer serverStatusUpdater; @FXML private ComboBox<String> userNameBox; @FXML private PasswordField userPasswordBox; @FXML private ComboBox<String> userConfigBox; @FXML
/*     */   private CheckBox rememberPasswordBox; @FXML
/*     */   private CheckBox termsAcceptedBox; private CheckBox updateGraphicsPacks; private CheckBox updateSoundPacks; private CheckBox updateExperimentalPacks; private DownloadDialog downloadDialog; @FXML
/*     */   private Label statusLabel; @FXML
/*     */   private Label updateStatusLabel; @FXML
/*     */   private ProgressBar updateStatusBar; @FXML
/* 154 */   private Label clientversionLabel; private final Profile profile; private final MultiPackUpdater updateHandler; private List<String> checkedPackNames; private double xOffset; private double yOffset; private boolean gameStarted; private String latestOpenedPage; private String realName; private static final byte S_ONLINE = 0; private static final byte S_OFFLINE = 1; private static final byte S_SHUTTINGDOWN = 2; private byte serverState; public void initialize(URL url, ResourceBundle rb) { this.newsPagination.getStyleClass().add("bullet");
/* 155 */     this.newsPagination.getStyleClass().add("pagesNav");
/* 156 */     this.newsPagination.setPageCount(3);
/*     */     
/* 158 */     this.serverStatusUpdater = new Timer();
/* 159 */     this.serverStatusUpdater.scheduleAtFixedRate(new TimerTask()
/*     */         {
/*     */           public void run()
/*     */           {
/* 163 */             Platform.runLater(() -> WurmLauncherFX.this.updateServerStatus());
/*     */           }
/*     */         },  0L, 300000L);
/*     */     
/* 167 */     this.userNameBox.setItems(FXCollections.observableArrayList((Object[])this.profile.getPlayerList()));
/* 168 */     this.userNameBox.getSelectionModel().select(this.profile.getPlayer());
/*     */     
/* 170 */     this.realName = this.profile.getPlayer();
/*     */ 
/*     */     
/* 173 */     this.userNameBox.getEditor().textProperty().addListener((observable, oldValue, newValue) -> this.realName = newValue);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     this.userNameBox.focusedProperty().addListener((observable, oldValue, newValue) -> this.userNameBox.getSelectionModel().select(this.realName));
/*     */ 
/*     */ 
/*     */     
/* 182 */     this.userPasswordBox.setText(this.profile.getPassword());
/* 183 */     this.userConfigBox.setItems(FXCollections.observableArrayList((Object[])this.profile.getConfigList()));
/* 184 */     this.userConfigBox.getSelectionModel().select(this.profile.getConfig());
/* 185 */     this.rememberPasswordBox.setSelected(Options.rememberPassword.value());
/*     */     
/* 187 */     this.termsAcceptedBox.selectedProperty().addListener((observable, oldValue, newValue) -> updatePlayButton());
/*     */ 
/*     */     
/* 190 */     this.termsAcceptedBox.setSelected(Options.readEula.value());
/*     */     
/* 192 */     this.newsPagination.setPageFactory(pageIndex -> {
/*     */           URL resource;
/*     */           String newsPage;
/*     */           if (this.labels != null) {
/*     */             if (this.previousLabel != null) {
/*     */               this.previousLabel.setText((pageIndex.intValue() == 0) ? "" : this.labels[pageIndex.intValue() - 1]);
/*     */             }
/*     */             if (this.nextLabel != null) {
/*     */               this.nextLabel.setText((pageIndex.intValue() == this.labels.length - 1) ? "" : this.labels[pageIndex.intValue() + 1]);
/*     */             }
/*     */           } 
/*     */           if (this.pages[pageIndex.intValue()] != null) {
/*     */             return (Node)this.pages[pageIndex.intValue()];
/*     */           }
/*     */           switch (pageIndex.intValue()) {
/*     */             case 0:
/*     */               resource = getClass().getClassLoader().getResource("com/wurmonline/client/html/welcome2.html");
/*     */               this.pages[pageIndex.intValue()] = createWebView(resource);
/*     */               return (Node)this.pages[pageIndex.intValue()];
/*     */             
/*     */             case 1:
/*     */               if (WurmMain.USES_TEST_SERVER) {
/*     */                 newsPage = "http://www.wurmonline.com/ingame2/index_test2.php";
/*     */               } else {
/*     */                 newsPage = "http://www.wurmonline.com/ingame2/index2.php";
/*     */               } 
/*     */               try {
/*     */                 resource = new URL(newsPage);
/* 220 */               } catch (Exception e) {
/*     */                 e.printStackTrace();
/*     */                 return null;
/*     */               } 
/*     */               this.pages[pageIndex.intValue()] = createWebView(resource);
/*     */               return (Node)this.pages[pageIndex.intValue()];
/*     */ 
/*     */             
/*     */             case 2:
/*     */               resource = getClass().getClassLoader().getResource("com/wurmonline/client/html/credits2.html");
/*     */               this.pages[pageIndex.intValue()] = createWebView(resource);
/*     */               return (Node)this.pages[pageIndex.intValue()];
/*     */           } 
/*     */ 
/*     */           
/*     */           return null;
/*     */         });
/* 237 */     if (!WurmMain.isFirstLaunch()) {
/* 238 */       this.newsPagination.setCurrentPageIndex(1);
/*     */     }
/*     */     
/* 241 */     startUpdate(false);
/*     */     
/* 243 */     this.callback.run();
/* 244 */     requestFocus();
/* 245 */     toFront(); }
/*     */ 
/*     */   
/*     */   private WebView createWebView(URL page) {
/* 249 */     WebView web = new WebView();
/*     */     
/* 251 */     WebEngine engine = web.getEngine();
/* 252 */     engine.load(page.toExternalForm());
/* 253 */     engine.locationProperty().addListener((ov, oldLoc, loc) -> Platform.runLater(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 262 */     engine.getHistory().getEntries().addListener(change -> {
/*     */           if (engine.getHistory().getEntries().size() == 1) {
/*     */             return;
/*     */           }
/*     */           
/*     */           Platform.runLater(());
/*     */         });
/* 269 */     engine.documentProperty().addListener((observable, oldValue, newValue) -> {
/*     */           WebPage www = Accessor.getPageFor(engine);
/*     */           
/*     */           www.setBackgroundColor((new Color(0, 0, 0, 0)).getRGB());
/*     */         });
/* 274 */     web.setOnScroll(event -> {
/*     */           int currentScroll = ((Integer)engine.executeScript("document.body.scrollTop")).intValue();
/*     */           
/*     */           web.setZoom(1.0000001192092896D);
/*     */           web.setZoom(1.0D);
/*     */           WebPage www = Accessor.getPageFor(engine);
/*     */           www.scrollToPosition(www.getMainFrame(), new WCPoint(0.0F, currentScroll - (float)event.getDeltaY()));
/*     */         });
/* 282 */     web.setOnMouseDragged(event -> {
/*     */           web.setZoom(1.0000001192092896D);
/*     */           
/*     */           web.setZoom(1.0D);
/*     */         });
/* 287 */     return web;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePlayButton() {
/* 292 */     if (this.playButton.getText().equals("Play")) {
/*     */       
/* 294 */       if (!this.termsAcceptedBox.isSelected()) {
/*     */         
/* 296 */         this.playButton.setDisable(true);
/* 297 */         Options.readEula.set(false);
/*     */       }
/*     */       else {
/*     */         
/* 301 */         Options.readEula.set(true);
/* 302 */         switch (this.serverState) {
/*     */           
/*     */           case 0:
/*     */           case 2:
/* 306 */             this.playButton.setDisable(false);
/*     */             break;
/*     */           case 1:
/* 309 */             this.playButton.setDisable(true);
/*     */             break;
/*     */         } 
/*     */ 
/*     */       
/*     */       } 
/*     */     } else {
/* 316 */       this.playButton.setDisable(true);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateServerStatus() {
/* 321 */     String statusText = WurmStats.getInstance().getStats().getStatus();
/* 322 */     this.statusLabel.setText(statusText);
/*     */     
/* 324 */     switch (statusText) {
/*     */       case "online":
/* 326 */         this.serverState = 0;
/* 327 */         this.statusLabel.setTextFill((Paint)Color.GREEN);
/* 328 */         this.statusLabel.setText((WurmMain.USES_TEST_SERVER ? "Test " : "") + "Servers Online");
/*     */         break;
/*     */       case "offline":
/* 331 */         this.serverState = 1;
/* 332 */         this.statusLabel.setTextFill((Paint)Color.RED);
/* 333 */         this.statusLabel.setText((WurmMain.USES_TEST_SERVER ? "Test " : "") + "Servers Offline");
/*     */         break;
/*     */       case "shutting down":
/* 336 */         this.serverState = 2;
/* 337 */         this.statusLabel.setTextFill((Paint)Color.ORANGE);
/* 338 */         this.statusLabel.setText((WurmMain.USES_TEST_SERVER ? "Test " : "") + "Servers Shutting Down");
/*     */         break;
/*     */     } 
/*     */     
/* 342 */     updatePlayButton();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void changeProfile() {
/* 467 */     String name = (String)this.userNameBox.getValue();
/* 468 */     this.profile.loadPlayer(name);
/* 469 */     this.userPasswordBox.setText(this.profile.getPassword());
/*     */     
/* 471 */     updateConfigSelection();
/*     */   }
/*     */   
/*     */   public void updateConfigSelection() {
/* 475 */     if (!this.userConfigBox.getItems().contains(this.profile.getConfig()))
/* 476 */       this.userConfigBox.getItems().add(this.profile.getConfig()); 
/* 477 */     this.userConfigBox.getSelectionModel().select(this.profile.getConfig());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void changeConfig() {
/* 487 */     String configName = (String)this.userConfigBox.getValue();
/* 488 */     this.profile.loadConfig(configName);
/*     */ 
/*     */     
/* 491 */     WurmSettingsFX.getInstance(true).restart();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchGame(MouseEvent evt) {
/* 499 */     if (!this.updateHandler.verify()) {
/*     */       return;
/*     */     }
/*     */     
/* 503 */     if (this.gameStarted) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 508 */     this.userNameBox.getSelectionModel().select(this.realName);
/*     */     
/* 510 */     this.gameStarted = true;
/*     */     
/* 512 */     String username = (String)this.userNameBox.getValue();
/*     */     
/* 514 */     if (this.userNameBox.getSelectionModel().getSelectedIndex() == -1) {
/* 515 */       this.profile.createPlayer(username);
/* 516 */       this.profile.loadPlayer(username);
/*     */     } 
/* 518 */     if (this.rememberPasswordBox.isSelected()) {
/* 519 */       this.profile.setPassword(this.userPasswordBox.getText());
/*     */     } else {
/*     */       
/* 522 */       this.profile.setPassword(null);
/*     */     } 
/* 524 */     this.profile.associateConfig();
/*     */ 
/*     */     
/* 527 */     Options.rememberPassword.set(this.rememberPasswordBox.isSelected());
/*     */     
/* 529 */     this.profile.storeConfig();
/* 530 */     WurmClientBase.setWindowDirty(false);
/*     */     
/* 532 */     WurmClientBase.setPassword(this.userPasswordBox.getText());
/* 533 */     WurmClientBase.setUsername(username);
/* 534 */     WurmClientBase.setExtraTileData(Options.isExtraTileData.value());
/*     */     
/* 536 */     if (this.checkedPackNames == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 541 */     Resources resources = new Resources(GlobalData.getPackDirectory(), this.checkedPackNames);
/*     */     
/* 543 */     Screen mainScreen = (Screen)Screen.getScreensForRectangle(getX(), getY(), getWidth(), getHeight()).get(0);
/* 544 */     Rectangle2D mainBounds = mainScreen.getBounds();
/*     */     
/* 546 */     GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
/* 547 */     GraphicsDevice[] gs = ge.getScreenDevices();
/* 548 */     for (GraphicsDevice device : gs) {
/*     */       
/* 550 */       Rectangle rect = device.getDefaultConfiguration().getBounds();
/* 551 */       Rectangle2D bounds = new Rectangle2D(rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight());
/* 552 */       if (bounds.equals(mainBounds))
/*     */       {
/* 554 */         LwjglClient.setStartupDevice(device);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 559 */     hide();
/*     */ 
/*     */     
/* 562 */     Options.checkOptionsVersion();
/*     */ 
/*     */     
/* 565 */     System.gc();
/*     */     
/* 567 */     WurmClientBase.launch(this.profile.launchProfile(), resources, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchSettings() {
/* 575 */     WurmSettingsFX.getInstance(true).restart();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchDownloadSettings() {
/* 583 */     Optional<Object> result = this.downloadDialog.showAndWait();
/*     */     
/* 585 */     if (result.isPresent() && ((ButtonType)result.get()).getText().equals("Retry")) {
/* 586 */       startUpdate(false);
/* 587 */     } else if (result.isPresent() && result.get() != ButtonType.CLOSE) {
/* 588 */       startUpdate(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchForums() {
/* 596 */     this.application.getHostServices().showDocument("http://forum.wurmonline.com");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchWurmpedia() {
/* 604 */     this.application.getHostServices().showDocument("http://www.wurmpedia.com/index.php/Main_Page");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchEula() {
/* 612 */     this.application.getHostServices().showDocument("http://www.wurmonline.com/wurm-online-game-agreement/");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchShop() {
/* 620 */     this.application.getHostServices().showDocument("http://shop.wurmonline.com/WurmWeb/index.jsp");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void launchWebsite() {
/* 628 */     this.application.getHostServices().showDocument("http://www.wurmonline.com");
/*     */   }
/*     */   
/*     */   @FXML
/*     */   public void launchRegister() {
/* 633 */     this.application.getHostServices().showDocument("http://register.wurmonline.com");
/*     */   }
/*     */   
/*     */   @FXML
/*     */   public void launchChange() {
/* 638 */     this.application.getHostServices().showDocument("http://jenn001.game.wurmonline.com/WurmWeb/index.jsp?c=changepassword");
/*     */   }
/*     */   
/*     */   @FXML
/*     */   public void launchForgot() {
/* 643 */     this.application.getHostServices().showDocument("http://jenn001.game.wurmonline.com/WurmWeb/index.jsp?c=resetpassword");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void exitLauncher() {
/* 651 */     Platform.exit();
/* 652 */     System.exit(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void minimizeLauncher() {
/* 660 */     setIconified(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void prepareDragLauncher(MouseEvent evt) {
/* 668 */     this.xOffset = getX() - evt.getScreenX();
/* 669 */     this.yOffset = getY() - evt.getScreenY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void dragLauncher(MouseEvent evt) {
/* 677 */     setX(evt.getScreenX() + this.xOffset);
/* 678 */     setY(evt.getScreenY() + this.yOffset);
/*     */   }
/*     */   
/*     */   private void startUpdate(boolean forceCheck) {
/* 682 */     Set<String> packTypes = new LinkedHashSet<>();
/* 683 */     packTypes.add("base");
/* 684 */     if (this.updateGraphicsPacks.isSelected())
/* 685 */       packTypes.add("graphics"); 
/* 686 */     if (this.updateSoundPacks.isSelected())
/* 687 */       packTypes.add("sound"); 
/* 688 */     if (this.updateExperimentalPacks.isSelected()) {
/* 689 */       packTypes.add("experimental");
/*     */     }
/* 691 */     GlobalData.setPackTypes(packTypes.toString());
/*     */     
/* 693 */     if (forceCheck) {
/* 694 */       packTypes.add("force-check");
/*     */     }
/* 696 */     updateProgress("Starting up...");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 702 */     this.checkedPackNames = null;
/* 703 */     this.updateHandler.startThread(packTypes);
/*     */     
/* 705 */     Platform.runLater(() -> {
/*     */           this.playButton.setText("Updating...");
/*     */           updatePlayButton();
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateProgress(String message) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFailed(String message) {
/* 721 */     this.playButton.setOnMouseClicked(event -> startUpdate(false));
/*     */     
/* 723 */     Platform.runLater(() -> {
/*     */           this.updateStatusLabel.setText("Update failed! (" + message + ")");
/*     */           this.updateStatusBar.setProgress(0.0D);
/*     */           this.playButton.setText("Retry Update");
/*     */           this.playButton.setDisable(false);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateComplete(String message, List<MultiPack> packs) {
/* 735 */     List<String> packNames = new ArrayList<>();
/*     */     
/* 737 */     for (MultiPack pack : packs) packNames.add(0, pack.getName());
/*     */     
/* 739 */     this.checkedPackNames = packNames;
/*     */     
/* 741 */     Platform.runLater(() -> {
/*     */           this.updateStatusLabel.setText("Update complete! (" + message + ")");
/*     */           
/*     */           this.updateStatusBar.setProgress(1.0D);
/*     */           this.playButton.setText("Play");
/*     */           updatePlayButton();
/*     */         });
/* 748 */     this.playButton.setOnMouseClicked(this::launchGame);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackList(List<MultiPack> packs) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackStatus(MultiPack pack, String message, String mode) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackProgress(MultiPack pack, String piece, long current, long total) {
/* 768 */     Platform.runLater(() -> {
/*     */           float progress = (float)current / (float)total;
/*     */           this.updateStatusLabel.setText("Update progress: " + String.format("%.2f", new Object[] { Float.valueOf(progress * 100.0F) }) + "% [" + pack.getName() + "]:" + piece);
/*     */           this.updateStatusBar.setProgress(progress);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackTransfer(MultiPack pack, long current, long total) {
/* 778 */     Platform.runLater(() -> {
/*     */           float progress = (float)current / (float)total;
/*     */           this.updateStatusLabel.setText("Update progress: " + String.format("%.2f", new Object[] { Float.valueOf(progress * 100.0F) }) + "% [" + pack.getName() + "]");
/*     */           this.updateStatusBar.setProgress(progress);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackFailed(MultiPack pack, String message) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackComplete(MultiPack pack, String message) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackChangelog(String string) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean checkUsageDataPermission() {
/* 808 */     int setting = Options.sendClientData.value();
/*     */     
/* 810 */     if (setting == 1)
/* 811 */       return true; 
/* 812 */     if (setting == 2) {
/* 813 */       return false;
/*     */     }
/* 815 */     Alert dataAlert = new Alert(Alert.AlertType.CONFIRMATION);
/* 816 */     dataAlert.setTitle("Submit Client Data?");
/* 817 */     dataAlert.setHeaderText(null);
/* 818 */     dataAlert.setContentText("To help with improving the game, the client can submit useful data to the development team.\r\n\r\nThe data submitted includes the game configuration, supported OpenGL features, and computer info like OS and graphics card info.\r\n\r\nWe anonymize all data before sending it, including username.\r\n\r\nAllow the client to submit data?");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 823 */     ButtonType yesButton = new ButtonType("Yes");
/* 824 */     ButtonType noButton = new ButtonType("No");
/* 825 */     ButtonType alwaysButton = new ButtonType("Always");
/* 826 */     ButtonType neverButton = new ButtonType("Never");
/*     */     
/* 828 */     dataAlert.getButtonTypes().setAll((Object[])new ButtonType[] { yesButton, noButton, alwaysButton, neverButton });
/*     */     
/* 830 */     Optional<ButtonType> result = dataAlert.showAndWait();
/* 831 */     if (result.isPresent() && result.get() == yesButton)
/*     */     {
/* 833 */       return true;
/*     */     }
/* 835 */     if (result.isPresent() && result.get() == noButton)
/*     */     {
/* 837 */       return false;
/*     */     }
/* 839 */     if (result.isPresent() && result.get() == alwaysButton) {
/*     */       
/* 841 */       Options.sendClientData.set(1);
/* 842 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 846 */     Options.sendClientData.set(2);
/* 847 */     return false;
/*     */   }
/*     */   
/*     */   private class DownloadDialog
/*     */     extends Dialog<Object>
/*     */   {
/*     */     DownloadDialog() {
/* 854 */       WurmLauncherFX.this.updateGraphicsPacks = new CheckBox("Optional PMK Graphics");
/* 855 */       WurmLauncherFX.this.updateSoundPacks = new CheckBox("Optional Sound Files");
/* 856 */       WurmLauncherFX.this.updateExperimentalPacks = new CheckBox("Optional Experimental Files");
/*     */       
/* 858 */       boolean useGraphics = GlobalData.getPackTypes().contains("graphics");
/* 859 */       boolean useSound = GlobalData.getPackTypes().contains("sound");
/* 860 */       boolean useExperimental = GlobalData.getPackTypes().contains("unknown");
/*     */       
/* 862 */       WurmLauncherFX.this.updateGraphicsPacks.setSelected(useGraphics);
/* 863 */       WurmLauncherFX.this.updateSoundPacks.setSelected(useSound);
/* 864 */       WurmLauncherFX.this.updateExperimentalPacks.setSelected(useExperimental);
/*     */       
/* 866 */       GridPane grid = new GridPane();
/* 867 */       grid.setHgap(10.0D);
/* 868 */       grid.setVgap(10.0D);
/* 869 */       grid.setPadding(new Insets(20.0D, 150.0D, 10.0D, 10.0D));
/*     */       
/* 871 */       grid.add((Node)WurmLauncherFX.this.updateGraphicsPacks, 0, 0);
/* 872 */       grid.add((Node)WurmLauncherFX.this.updateSoundPacks, 0, 1);
/* 873 */       grid.add((Node)WurmLauncherFX.this.updateExperimentalPacks, 0, 2);
/*     */       
/* 875 */       getDialogPane().setContent((Node)grid);
/* 876 */       getDialogPane().getButtonTypes().clear();
/* 877 */       getDialogPane().getButtonTypes().add(new ButtonType("Verify"));
/* 878 */       getDialogPane().getButtonTypes().add(new ButtonType("Retry"));
/* 879 */       getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
/*     */       
/* 881 */       setTitle("Select Packs to Update");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\WurmLauncherFX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */