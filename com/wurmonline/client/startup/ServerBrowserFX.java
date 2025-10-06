/*      */ package com.wurmonline.client.startup;
/*      */ 
/*      */ import com.sun.javafx.scene.control.skin.TableHeaderRow;
/*      */ import com.wurmonline.client.LwjglClient;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*      */ import com.wurmonline.client.launcherfx.WurmStage;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.gui.OptionsWindow;
/*      */ import com.wurmonline.client.resources.Resources;
/*      */ import com.wurmonline.client.settings.GlobalData;
/*      */ import com.wurmonline.client.settings.Profile;
/*      */ import com.wurmonline.client.steam.SteamServerFX;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import com.wurmonline.shared.constants.SteamVersion;
/*      */ import java.awt.Desktop;
/*      */ import java.awt.GraphicsDevice;
/*      */ import java.awt.GraphicsEnvironment;
/*      */ import java.awt.Rectangle;
/*      */ import java.io.File;
/*      */ import java.io.IOException;
/*      */ import java.net.URI;
/*      */ import java.net.URL;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.Timer;
/*      */ import java.util.TimerTask;
/*      */ import javafx.application.Application;
/*      */ import javafx.application.Platform;
/*      */ import javafx.beans.binding.Bindings;
/*      */ import javafx.beans.value.ChangeListener;
/*      */ import javafx.beans.value.ObservableBooleanValue;
/*      */ import javafx.beans.value.ObservableValue;
/*      */ import javafx.collections.FXCollections;
/*      */ import javafx.collections.ObservableList;
/*      */ import javafx.collections.transformation.FilteredList;
/*      */ import javafx.collections.transformation.SortedList;
/*      */ import javafx.event.ActionEvent;
/*      */ import javafx.event.Event;
/*      */ import javafx.event.EventHandler;
/*      */ import javafx.fxml.FXML;
/*      */ import javafx.fxml.FXMLLoader;
/*      */ import javafx.fxml.Initializable;
/*      */ import javafx.geometry.Rectangle2D;
/*      */ import javafx.scene.Node;
/*      */ import javafx.scene.Parent;
/*      */ import javafx.scene.Scene;
/*      */ import javafx.scene.control.Alert;
/*      */ import javafx.scene.control.Button;
/*      */ import javafx.scene.control.CheckBox;
/*      */ import javafx.scene.control.ComboBox;
/*      */ import javafx.scene.control.ContextMenu;
/*      */ import javafx.scene.control.Label;
/*      */ import javafx.scene.control.MenuItem;
/*      */ import javafx.scene.control.Tab;
/*      */ import javafx.scene.control.TabPane;
/*      */ import javafx.scene.control.TableCell;
/*      */ import javafx.scene.control.TableColumn;
/*      */ import javafx.scene.control.TableRow;
/*      */ import javafx.scene.control.TableView;
/*      */ import javafx.scene.control.TextField;
/*      */ import javafx.scene.control.Tooltip;
/*      */ import javafx.scene.control.cell.PropertyValueFactory;
/*      */ import javafx.scene.image.ImageView;
/*      */ import javafx.scene.input.MouseEvent;
/*      */ import javafx.scene.layout.AnchorPane;
/*      */ import javafx.scene.text.Font;
/*      */ import javafx.scene.text.Text;
/*      */ import javafx.stage.Screen;
/*      */ import javafx.stage.StageStyle;
/*      */ import javafx.util.Callback;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ServerBrowserFX
/*      */   extends WurmStage
/*      */   implements Initializable
/*      */ {
/*      */   private final Application application;
/*      */   
/*      */   public enum Refreshing
/*      */   {
/*   87 */     None,
/*   88 */     Internet,
/*   89 */     LAN,
/*   90 */     Friends,
/*   91 */     Favorite,
/*   92 */     History;
/*      */   }
/*      */   
/*   95 */   Refreshing currentRefresh = Refreshing.None;
/*      */   
/*      */   ObservableList<SteamServerFX> dataInternet;
/*      */   
/*      */   ObservableList<SteamServerFX> dataLan;
/*      */   
/*      */   ObservableList<SteamServerFX> dataFriends;
/*      */   
/*      */   ObservableList<SteamServerFX> dataFavorite;
/*      */   
/*      */   ObservableList<SteamServerFX> dataHistory;
/*      */   
/*      */   FilteredList<SteamServerFX> filteredInternet;
/*      */   
/*      */   FilteredList<SteamServerFX> filteredLAN;
/*      */   
/*      */   FilteredList<SteamServerFX> filteredFriends;
/*      */   FilteredList<SteamServerFX> filteredFavorite;
/*      */   FilteredList<SteamServerFX> filteredHistory;
/*      */   SortedList<SteamServerFX> sortedInternet;
/*      */   SortedList<SteamServerFX> sortedLAN;
/*      */   SortedList<SteamServerFX> sortedFriends;
/*      */   SortedList<SteamServerFX> sortedFavorite;
/*      */   SortedList<SteamServerFX> sortedHistory;
/*      */   @FXML
/*      */   TabPane ServerTabPane;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, ImageView> PasswordCellInternet;
/*      */   @FXML
/*      */   TableView<SteamServerFX> tableViewInternet;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerNameColumnInternet;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerVersionColumnInternet;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerPlayersColumnInternet;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, Integer> pingColumnInternet;
/*      */   @FXML
/*      */   TableView<SteamServerFX> tableViewLAN;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, ImageView> PasswordCellLan;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerNameColumnLAN;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerVersionColumnLAN;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerPlayersColumnLAN;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, Integer> pingColumnLAN;
/*      */   @FXML
/*      */   TableView<SteamServerFX> tableViewFavorite;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, ImageView> PasswordCellFavorite;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerNameColumnFavorite;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerVersionColumnFavorite;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerPlayersColumnFavorite;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, Integer> pingColumnFavorite;
/*      */   @FXML
/*      */   TableView<SteamServerFX> tableViewFriends;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, ImageView> PasswordCellFriends;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerNameColumnFriends;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerVersionColumnFriends;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerPlayersColumnFriends;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, Integer> pingColumnFriends;
/*      */   @FXML
/*      */   TableView<SteamServerFX> tableViewHistory;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, ImageView> PasswordCellHistory;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerNameColumnHistory;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerVersionColumnHistory;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, String> ServerPlayersColumnHistory;
/*      */   @FXML
/*      */   TableColumn<SteamServerFX, Integer> pingColumnHistory;
/*      */   @FXML
/*      */   Button ConnectButton;
/*      */   @FXML
/*      */   Button RefreshButton;
/*      */   @FXML
/*      */   Button CancelRefreshButton;
/*      */   @FXML
/*      */   Button ConnectToOfflineServer;
/*      */   @FXML
/*      */   Button WurmOnlineBanner;
/*      */   @FXML
/*      */   CheckBox IsDedicatedServerCheckBox;
/*      */   @FXML
/*      */   TextField NameFilter;
/*      */   @FXML
/*      */   CheckBox ServerFullCheckBox;
/*      */   @FXML
/*      */   CheckBox ServerEmptyCheckBox;
/*      */   @FXML
/*      */   ComboBox<String> PingFilterComboBox;
/*      */   @FXML
/*      */   CheckBox ServerPasswordCheckBox;
/*      */   @FXML
/*      */   CheckBox ServerVersionCheckBox;
/*      */   @FXML
/*      */   Text ClientVersionText;
/*  207 */   final String PingFilterAll = "All";
/*  208 */   final String PingFilter50 = "< 50";
/*  209 */   final String PingFilter100 = "< 100";
/*  210 */   final String PingFilter150 = "< 150";
/*  211 */   final String PingFilter250 = "< 250";
/*  212 */   final String PingFilter350 = "< 350"; public String theRealName; final ServerBrowserPasswordPopup serverpopup; final ServerBrowserPasswordPopupWithName serverpopupWithName; final ServerBrowserUsernamePopup serverBrowserUsernamePopup;
/*      */   final ServerBrowserDirectConnect serverBrowserDirectConnect;
/*      */   public Timer steamCallbackTimer;
/*      */   private final Runnable callback;
/*      */   @FXML
/*      */   private AnchorPane root;
/*      */   @FXML
/*      */   private ComboBox<String> userNameBox;
/*      */   @FXML
/*      */   private ComboBox<String> userConfigBox;
/*      */   @FXML
/*      */   private Label refreshingStatusLabel;
/*      */   
/*      */   class UpdateSteamTask extends TimerTask { public void run() {
/*  226 */       WurmClientBase.steamHandler.update();
/*      */     } }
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
/*  242 */   private final Profile profile = Profile.getProfile();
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
/*      */   private double xOffset;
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
/*      */   private double yOffset;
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
/*      */   private boolean gameStarted;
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
/*      */   boolean isServerBrowserInitialized = false;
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
/*      */   final OptionsWindow keyBindingWindow;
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
/*      */   boolean dontChange;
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
/*      */   public void initializeTableView(final TableView<SteamServerFX> tableViewToInitialize, final boolean showAddFavorite, final boolean showRemoveFavorite, final boolean ShowRemoveHistory) {
/*  395 */     tableViewToInitialize.setOnMousePressed(new EventHandler<MouseEvent>()
/*      */         {
/*      */ 
/*      */           
/*      */           public void handle(MouseEvent event)
/*      */           {
/*  401 */             if (event.isPrimaryButtonDown() && event.getClickCount() == 2)
/*      */             {
/*  403 */               ServerBrowserFX.this.Connect();
/*      */             }
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  409 */     tableViewToInitialize.setRowFactory(new Callback<TableView<SteamServerFX>, TableRow<SteamServerFX>>()
/*      */         {
/*      */           
/*      */           public TableRow<SteamServerFX> call(TableView<SteamServerFX> param)
/*      */           {
/*  414 */             TableRow<SteamServerFX> row = new TableRow();
/*  415 */             ContextMenu contextMenu = new ContextMenu();
/*      */ 
/*      */ 
/*      */             
/*  419 */             if (showAddFavorite) {
/*      */               
/*  421 */               MenuItem addToFavoritesMenuItem = new MenuItem("Add to favorites");
/*  422 */               addToFavoritesMenuItem.setOnAction(new EventHandler<ActionEvent>()
/*      */                   {
/*      */                     
/*      */                     public void handle(ActionEvent event)
/*      */                     {
/*  427 */                       ServerBrowserFX.this.AddServerToFavorite();
/*      */                     }
/*      */                   });
/*  430 */               contextMenu.getItems().add(addToFavoritesMenuItem);
/*      */             } 
/*      */             
/*  433 */             if (showRemoveFavorite) {
/*      */               
/*  435 */               MenuItem removeFromFavoritesMenuItem = new MenuItem("Remove from favorites");
/*  436 */               removeFromFavoritesMenuItem.setOnAction(new EventHandler<ActionEvent>()
/*      */                   {
/*      */                     
/*      */                     public void handle(ActionEvent event)
/*      */                     {
/*  441 */                       ServerBrowserFX.this.RemoveServerFromFavorite();
/*  442 */                       ServerBrowserFX.this.Refresh();
/*      */                     }
/*      */                   });
/*      */               
/*  446 */               contextMenu.getItems().add(removeFromFavoritesMenuItem);
/*      */             } 
/*      */             
/*  449 */             if (ShowRemoveHistory) {
/*      */               
/*  451 */               MenuItem removeFromHistoryMenuItem = new MenuItem("Remove from history");
/*  452 */               removeFromHistoryMenuItem.setOnAction(new EventHandler<ActionEvent>()
/*      */                   {
/*      */                     
/*      */                     public void handle(ActionEvent event)
/*      */                     {
/*  457 */                       ServerBrowserFX.this.RemoveServerFromHistory();
/*  458 */                       ServerBrowserFX.this.Refresh();
/*      */                     }
/*      */                   });
/*      */               
/*  462 */               contextMenu.getItems().add(removeFromHistoryMenuItem);
/*      */             } 
/*      */ 
/*      */             
/*  466 */             row.contextMenuProperty().bind(
/*  467 */                 (ObservableValue)Bindings.when((ObservableBooleanValue)row.emptyProperty())
/*  468 */                 .then(null)
/*  469 */                 .otherwise(contextMenu));
/*      */ 
/*      */             
/*  472 */             return row;
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  477 */     tableViewToInitialize.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<SteamServerFX>()
/*      */         {
/*      */ 
/*      */ 
/*      */           
/*      */           public void changed(ObservableValue<? extends SteamServerFX> observable, SteamServerFX oldValue, SteamServerFX newValue)
/*      */           {
/*  484 */             ServerBrowserFX.this.ConnectButton.setDisable(false);
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */     
/*  490 */     tableViewToInitialize.widthProperty().addListener(new ChangeListener<Number>()
/*      */         {
/*      */           
/*      */           public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue)
/*      */           {
/*  495 */             final TableHeaderRow header = (TableHeaderRow)tableViewToInitialize.lookup("TableHeaderRow");
/*  496 */             header.reorderingProperty().addListener(new ChangeListener<Boolean>()
/*      */                 {
/*      */ 
/*      */                   
/*      */                   public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue)
/*      */                   {
/*  502 */                     header.setReordering(false);
/*      */                   }
/*      */                 });
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void initialize(URL url, ResourceBundle rb) {
/*  512 */     Comparator<String> playerCountComparator = (s0, s1) -> {
/*      */         int firstPlayerCount = Integer.parseInt(s0.split("/")[0].trim());
/*      */         
/*      */         int secondPlayerCount = Integer.parseInt(s1.split("/")[0].trim());
/*      */         
/*      */         return firstPlayerCount - secondPlayerCount;
/*      */       };
/*      */     
/*  520 */     this.sortedInternet.comparatorProperty().bind((ObservableValue)this.tableViewInternet.comparatorProperty());
/*      */ 
/*      */     
/*  523 */     this.tableViewInternet.setPlaceholder((Node)new Label(""));
/*  524 */     this.tableViewInternet.setItems((ObservableList)this.sortedInternet);
/*      */     
/*  526 */     this.PasswordCellInternet.setCellValueFactory((Callback)new PropertyValueFactory("passwordImage"));
/*  527 */     this.ServerNameColumnInternet.setCellValueFactory((Callback)new PropertyValueFactory("serverName"));
/*  528 */     this.ServerVersionColumnInternet.setCellValueFactory((Callback)new PropertyValueFactory("serverVersion"));
/*  529 */     this.ServerPlayersColumnInternet.setCellValueFactory((Callback)new PropertyValueFactory("serverPlayers"));
/*  530 */     this.ServerPlayersColumnInternet.setComparator(playerCountComparator);
/*  531 */     this.pingColumnInternet.setCellValueFactory((Callback)new PropertyValueFactory("ping"));
/*      */ 
/*      */     
/*  534 */     this.sortedLAN.comparatorProperty().bind((ObservableValue)this.tableViewLAN.comparatorProperty());
/*      */ 
/*      */     
/*  537 */     this.tableViewLAN.setPlaceholder((Node)new Label(""));
/*  538 */     this.tableViewLAN.setItems((ObservableList)this.sortedLAN);
/*      */     
/*  540 */     this.PasswordCellLan.setCellValueFactory((Callback)new PropertyValueFactory("passwordImage"));
/*  541 */     this.ServerNameColumnLAN.setCellValueFactory((Callback)new PropertyValueFactory("serverName"));
/*  542 */     this.ServerVersionColumnLAN.setCellValueFactory((Callback)new PropertyValueFactory("serverVersion"));
/*  543 */     this.ServerPlayersColumnLAN.setCellValueFactory((Callback)new PropertyValueFactory("serverPlayers"));
/*  544 */     this.ServerPlayersColumnLAN.setComparator(playerCountComparator);
/*  545 */     this.pingColumnLAN.setCellValueFactory((Callback)new PropertyValueFactory("ping"));
/*      */ 
/*      */     
/*  548 */     this.sortedFavorite.comparatorProperty().bind((ObservableValue)this.tableViewFavorite.comparatorProperty());
/*      */ 
/*      */     
/*  551 */     this.tableViewFavorite.setPlaceholder((Node)new Label(""));
/*  552 */     this.tableViewFavorite.setItems((ObservableList)this.sortedFavorite);
/*      */     
/*  554 */     this.PasswordCellFavorite.setCellValueFactory((Callback)new PropertyValueFactory("passwordImage"));
/*  555 */     this.ServerNameColumnFavorite.setCellValueFactory((Callback)new PropertyValueFactory("serverName"));
/*  556 */     this.ServerVersionColumnFavorite.setCellValueFactory((Callback)new PropertyValueFactory("serverVersion"));
/*  557 */     this.ServerPlayersColumnFavorite.setCellValueFactory((Callback)new PropertyValueFactory("serverPlayers"));
/*  558 */     this.ServerPlayersColumnFavorite.setComparator(playerCountComparator);
/*  559 */     this.pingColumnFavorite.setCellValueFactory((Callback)new PropertyValueFactory("ping"));
/*      */ 
/*      */     
/*  562 */     this.sortedFriends.comparatorProperty().bind((ObservableValue)this.tableViewFriends.comparatorProperty());
/*      */ 
/*      */     
/*  565 */     this.tableViewFriends.setPlaceholder((Node)new Label(""));
/*  566 */     this.tableViewFriends.setItems((ObservableList)this.sortedFriends);
/*      */     
/*  568 */     this.PasswordCellFriends.setCellValueFactory((Callback)new PropertyValueFactory("passwordImage"));
/*  569 */     this.ServerNameColumnFriends.setCellValueFactory((Callback)new PropertyValueFactory("serverName"));
/*  570 */     this.ServerVersionColumnFriends.setCellValueFactory((Callback)new PropertyValueFactory("serverVersion"));
/*  571 */     this.ServerPlayersColumnFriends.setCellValueFactory((Callback)new PropertyValueFactory("serverPlayers"));
/*  572 */     this.ServerPlayersColumnFriends.setComparator(playerCountComparator);
/*  573 */     this.pingColumnFriends.setCellValueFactory((Callback)new PropertyValueFactory("ping"));
/*      */ 
/*      */     
/*  576 */     this.sortedHistory.comparatorProperty().bind((ObservableValue)this.tableViewHistory.comparatorProperty());
/*      */ 
/*      */     
/*  579 */     this.tableViewHistory.setPlaceholder((Node)new Label(""));
/*  580 */     this.tableViewHistory.setItems((ObservableList)this.sortedHistory);
/*      */     
/*  582 */     this.PasswordCellHistory.setCellValueFactory((Callback)new PropertyValueFactory("passwordImage"));
/*  583 */     this.ServerNameColumnHistory.setCellValueFactory((Callback)new PropertyValueFactory("serverName"));
/*  584 */     this.ServerVersionColumnHistory.setCellValueFactory((Callback)new PropertyValueFactory("serverVersion"));
/*  585 */     this.ServerPlayersColumnHistory.setCellValueFactory((Callback)new PropertyValueFactory("serverPlayers"));
/*  586 */     this.ServerPlayersColumnHistory.setComparator(playerCountComparator);
/*  587 */     this.pingColumnHistory.setCellValueFactory((Callback)new PropertyValueFactory("ping"));
/*      */ 
/*      */     
/*  590 */     this.userNameBox.setItems(FXCollections.observableArrayList((Object[])this.profile.getPlayerList()));
/*  591 */     this.userNameBox.getSelectionModel().select(this.profile.getPlayer());
/*  592 */     this.userNameBox.getEditor().textProperty().addListener(new ChangeListener<String>()
/*      */         {
/*      */ 
/*      */           
/*      */           public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2)
/*      */           {
/*  598 */             ServerBrowserFX.this.theRealName = arg2;
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  603 */     this.userConfigBox.setItems(FXCollections.observableArrayList((Object[])this.profile.getConfigList()));
/*  604 */     this.userConfigBox.getSelectionModel().select(this.profile.getConfig());
/*      */ 
/*      */     
/*  607 */     this.IsDedicatedServerCheckBox.setSelected(Options.startDedicatedServer.value());
/*  608 */     this.IsDedicatedServerCheckBox.setOnAction(new EventHandler<ActionEvent>()
/*      */         {
/*      */ 
/*      */           
/*      */           public void handle(ActionEvent event)
/*      */           {
/*  614 */             System.out.println(ServerBrowserFX.this.IsDedicatedServerCheckBox.isSelected());
/*      */             
/*  616 */             Options.startDedicatedServer.set(ServerBrowserFX.this.IsDedicatedServerCheckBox.isSelected());
/*  617 */             ServerBrowserFX.this.profile.storeConfig();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  622 */     this.PingFilterComboBox.setItems(FXCollections.observableArrayList((Object[])new String[] { "All", "< 50", "< 100", "< 150", "< 250", "< 350" }));
/*  623 */     this.PingFilterComboBox.getSelectionModel().select(0);
/*      */ 
/*      */     
/*  626 */     InitializeServerNameColumFactory(this.ServerNameColumnInternet);
/*  627 */     InitializeServerNameColumFactory(this.ServerNameColumnLAN);
/*  628 */     InitializeServerNameColumFactory(this.ServerNameColumnFavorite);
/*  629 */     InitializeServerNameColumFactory(this.ServerNameColumnFriends);
/*  630 */     InitializeServerNameColumFactory(this.ServerNameColumnHistory);
/*      */     
/*  632 */     InitializeVersionColumn(this.ServerVersionColumnInternet);
/*  633 */     InitializeVersionColumn(this.ServerVersionColumnLAN);
/*  634 */     InitializeVersionColumn(this.ServerVersionColumnFavorite);
/*  635 */     InitializeVersionColumn(this.ServerVersionColumnFriends);
/*  636 */     InitializeVersionColumn(this.ServerVersionColumnHistory);
/*      */     
/*  638 */     this.ClientVersionText.setText("Version: " + SteamVersion.getCurrentVersion().toString());
/*      */     
/*  640 */     this.isServerBrowserInitialized = true;
/*      */     
/*  642 */     this.callback.run();
/*  643 */     requestFocus();
/*  644 */     toFront();
/*      */ 
/*      */     
/*  647 */     Refresh();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void InitializeServerNameColumFactory(TableColumn<SteamServerFX, String> serverNameColumn) {
/*  656 */     serverNameColumn.setCellFactory(column -> new TableCell<SteamServerFX, String>()
/*      */         {
/*      */ 
/*      */ 
/*      */           
/*      */           protected void updateItem(String item, boolean empty)
/*      */           {
/*  663 */             super.updateItem(item, empty);
/*      */ 
/*      */             
/*  666 */             if (getItem() != null) {
/*      */               
/*  668 */               setText(((String)getItem()).toString());
/*  669 */               setTooltip(new Tooltip(((String)getItem()).toString()));
/*      */             }
/*      */             else {
/*      */               
/*  673 */               setText("");
/*      */             } 
/*  675 */             setGraphic(null);
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void InitializeVersionColumn(TableColumn<SteamServerFX, String> versionColumn) {
/*  684 */     versionColumn.setCellFactory(column -> new TableCell<SteamServerFX, String>()
/*      */         {
/*      */ 
/*      */ 
/*      */           
/*      */           protected void updateItem(String item, boolean empty)
/*      */           {
/*  691 */             super.updateItem(item, empty);
/*  692 */             SteamVersion version = new SteamVersion(item);
/*      */             
/*  694 */             setText(empty ? "" : ((String)getItem()).toString());
/*  695 */             setGraphic(null);
/*      */             
/*  697 */             TableRow currentRow = getTableRow();
/*      */             
/*  699 */             if (currentRow != null)
/*      */             {
/*      */               
/*  702 */               if (!isEmpty()) {
/*      */                 
/*  704 */                 if (!SteamVersion.getCurrentVersion().isCompatibleWith(version))
/*      */                 {
/*  706 */                   currentRow.setStyle("-fx-control-inner-background:grey");
/*      */                 }
/*      */                 else
/*      */                 {
/*  710 */                   currentRow.setStyle("-fx-control-inner-background:#D2BA94");
/*      */                 }
/*      */               
/*      */               } else {
/*      */                 
/*  715 */                 currentRow.setStyle("-fx-control-inner-background:#D2BA94");
/*      */               } 
/*      */             }
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @FXML
/*      */   public void changeProfile() {
/*  729 */     String name = (String)this.userNameBox.getSelectionModel().getSelectedItem();
/*  730 */     triggerChangeProfile(name);
/*      */   }
/*      */   
/*  733 */   public ServerBrowserFX(Application application, Runnable callback) { this.dontChange = false; this.application = application; this.keyBindingWindow = new OptionsWindow(); this.callback = callback; this.dataInternet = FXCollections.observableArrayList(); this.dataLan = FXCollections.observableArrayList(); this.dataFriends = FXCollections.observableArrayList(); this.dataFavorite = FXCollections.observableArrayList(); this.dataHistory = FXCollections.observableArrayList(); this.filteredInternet = new FilteredList(this.dataInternet, Predicate -> true); this.filteredLAN = new FilteredList(this.dataLan, Predicate -> true); this.filteredFriends = new FilteredList(this.dataFriends, Predicate -> true); this.filteredFavorite = new FilteredList(this.dataFavorite, Predicate -> true); this.filteredHistory = new FilteredList(this.dataHistory, Predicate -> true); this.sortedInternet = new SortedList((ObservableList)this.filteredInternet); this.sortedLAN = new SortedList((ObservableList)this.filteredLAN); this.sortedFriends = new SortedList((ObservableList)this.filteredFriends); this.sortedFavorite = new SortedList((ObservableList)this.filteredFavorite); this.sortedHistory = new SortedList((ObservableList)this.filteredHistory); this.tableViewInternet = new TableView(); this.PasswordCellInternet = new TableColumn(); this.ServerNameColumnInternet = new TableColumn(); this.ServerVersionColumnInternet = new TableColumn(); this.ServerPlayersColumnInternet = new TableColumn(); this.pingColumnInternet = new TableColumn(); this.tableViewLAN = new TableView(); this.PasswordCellLan = new TableColumn(); this.ServerNameColumnLAN = new TableColumn(); this.ServerVersionColumnLAN = new TableColumn(); this.ServerPlayersColumnLAN = new TableColumn(); this.pingColumnLAN = new TableColumn(); this.tableViewFavorite = new TableView(); this.PasswordCellFriends = new TableColumn(); this.ServerNameColumnFavorite = new TableColumn(); this.ServerVersionColumnFavorite = new TableColumn(); this.ServerPlayersColumnFavorite = new TableColumn(); this.pingColumnFavorite = new TableColumn(); this.tableViewFriends = new TableView(); this.PasswordCellFavorite = new TableColumn(); this.ServerNameColumnFriends = new TableColumn(); this.ServerVersionColumnFriends = new TableColumn(); this.ServerPlayersColumnFriends = new TableColumn(); this.pingColumnFriends = new TableColumn(); this.tableViewHistory = new TableView(); this.PasswordCellHistory = new TableColumn(); this.ServerNameColumnHistory = new TableColumn(); this.ServerVersionColumnHistory = new TableColumn(); this.ServerPlayersColumnHistory = new TableColumn(); this.pingColumnHistory = new TableColumn(); this.ClientVersionText = new Text(); this.serverpopup = new ServerBrowserPasswordPopup(this); this.serverpopupWithName = new ServerBrowserPasswordPopupWithName(this, this.profile); this.serverBrowserUsernamePopup = new ServerBrowserUsernamePopup(this, this.profile); this.serverBrowserDirectConnect = new ServerBrowserDirectConnect(this); Platform.setImplicitExit(false); Font.loadFont(WurmClientBase.getResource("/PalatinoLTStd-Roman.otf").toExternalForm(), 10.0D); initStyle(StageStyle.TRANSPARENT); Parent root = null; try { FXMLLoader loader = new FXMLLoader(WurmClientBase.getResource("/ServerBrowser.fxml")); loader.setController(this); root = (Parent)loader.load(); root.setStyle("-fx-background-color: transparent;"); } catch (IOException ex) { WurmClientBase.processError(ex, "while loading launcher data"); return; }  Scene scene = new Scene(root, 1080.0D, 730.0D); scene.setFill(null); String css = WurmClientBase.getResource("/Launcher.css").toExternalForm(); scene.getStylesheets().clear(); scene.getStylesheets().add(css); String css1 = WurmClientBase.getResource("/ServerBrowserStyleSheet.css").toExternalForm(); scene.getStylesheets().add(css1); setTitle("Wurm Unlimited"); setScene(scene); this.steamCallbackTimer = new Timer("ServerBrowserTimer"); this.steamCallbackTimer.scheduleAtFixedRate(new UpdateSteamTask(), 16L, 16L); initializeTableView(this.tableViewInternet, true, false, false); initializeTableView(this.tableViewLAN, true, false, false); initializeTableView(this.tableViewFavorite, false, true, false); initializeTableView(this.tableViewFriends, true, false, false); initializeTableView(this.tableViewHistory, true, false, true); this.userNameBox.focusedProperty().addListener(new ChangeListener<Boolean>() { public void changed(ObservableValue<? extends Boolean> arg0, Boolean oldPropertyValue, Boolean newPropertyValue) { ServerBrowserFX.this.userNameBox.getSelectionModel().select(ServerBrowserFX.this.theRealName); } }
/*      */       ); this.ConnectButton.setDisable(true); this.ServerTabPane.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() { public void changed(ObservableValue<? extends Number> ov, Number oldValue, Number newValue) { if (ServerBrowserFX.this.isServerBrowserInitialized) { if (ServerBrowserFX.this.currentRefresh != ServerBrowserFX.Refreshing.None) { WurmClientBase.steamHandler.cancelServerListRequest(); ServerBrowserFX.this.RefreshButton.setDisable(false); }
/*      */                ServerBrowserFX.Refreshing newRefresh = ServerBrowserFX.this.getRefreshingEnumFromInt(newValue.intValue()); ServerBrowserFX.this.RefreshByRefreshStatus(newRefresh); }
/*      */              } }
/*  737 */       ); } public void triggerChangeProfile(String name) { System.out.println("Changed profile " + name);
/*  738 */     this.profile.loadPlayer(name);
/*      */ 
/*      */ 
/*      */     
/*  742 */     this.dontChange = true;
/*  743 */     this.userConfigBox.setItems(FXCollections.observableArrayList((Object[])this.profile.getConfigList()));
/*  744 */     this.userConfigBox.getSelectionModel().select(this.profile.getConfig());
/*  745 */     this.dontChange = false; }
/*      */ 
/*      */ 
/*      */   
/*      */   public void launchGame(String serverpasswrd) {
/*  750 */     launchGame(serverpasswrd, "");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void launchGame(String serverpasswrd, String userNameOverride) {
/*  756 */     CancelRefresh();
/*      */     
/*  758 */     if (this.gameStarted) {
/*      */       return;
/*      */     }
/*      */     
/*  762 */     this.gameStarted = true;
/*      */     
/*  764 */     String username = "";
/*      */     
/*  766 */     if (userNameOverride.isEmpty()) {
/*      */       
/*  768 */       username = (String)this.userNameBox.getValue();
/*      */       
/*  770 */       if (this.userNameBox.getSelectionModel().getSelectedIndex() == -1)
/*      */       {
/*  772 */         this.profile.createPlayer(username);
/*  773 */         this.profile.loadPlayer(username);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  778 */       username = userNameOverride;
/*      */     } 
/*      */     
/*  781 */     this.profile.associateConfig();
/*      */ 
/*      */     
/*  784 */     WurmClientBase.setServerPassword(serverpasswrd);
/*  785 */     WurmClientBase.setPassword(WurmClientBase.steamHandler.getSteamIdAsString());
/*  786 */     WurmClientBase.setUsername(username);
/*  787 */     WurmClientBase.setExtraTileData(Options.isExtraTileData.value());
/*      */ 
/*      */     
/*  790 */     List<String> checkedPackNames = new ArrayList<>();
/*  791 */     checkedPackNames.add("sound.jar");
/*  792 */     checkedPackNames.add("pmk.jar");
/*  793 */     checkedPackNames.add("graphics.jar");
/*      */     
/*  795 */     Resources resources = new Resources(GlobalData.getPackDirectory(), checkedPackNames);
/*      */     
/*  797 */     Screen mainScreen = (Screen)Screen.getScreensForRectangle(getX(), getY(), getWidth(), getHeight()).get(0);
/*  798 */     Rectangle2D mainBounds = mainScreen.getBounds();
/*      */     
/*  800 */     GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
/*  801 */     GraphicsDevice[] gs = ge.getScreenDevices();
/*  802 */     for (int i = 0; i < gs.length; i++) {
/*  803 */       GraphicsDevice device = gs[i];
/*  804 */       Rectangle rect = device.getDefaultConfiguration().getBounds();
/*  805 */       Rectangle2D bounds = new Rectangle2D(rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight());
/*  806 */       if (bounds.equals(mainBounds)) {
/*  807 */         LwjglClient.setStartupDevice(device);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  812 */     hide();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  818 */     System.gc();
/*      */     
/*  820 */     WurmClientBase.launch(this.profile.launchProfile(), resources, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void launchSettings() {
/*  828 */     WurmSettingsFX instance = WurmSettingsFX.getInstance(true);
/*  829 */     instance.setLauncherWindow(this);
/*  830 */     instance.restart();
/*  831 */     instance.show();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void launchKeybinding() {
/*  839 */     this.keyBindingWindow.checkForUpdates();
/*  840 */     this.keyBindingWindow.open(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void launchForums() {
/*      */     try {
/*  850 */       Desktop.getDesktop().browse(new URI("http://forum.wurmonline.com"));
/*      */     }
/*  852 */     catch (Exception exception) {}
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
/*      */   public void launchWurmpedia() {
/*      */     try {
/*  865 */       Desktop.getDesktop().browse(new URI("http://www.wurmpedia.com/index.php/Main_Page"));
/*      */     }
/*  867 */     catch (Exception exception) {}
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
/*      */   public void launchCredits() {
/*      */     try {
/*  880 */       Desktop.getDesktop().browse(WurmClientBase.getResource("/html/credits_wu.html").toURI());
/*      */     }
/*  882 */     catch (Exception exception) {}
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
/*      */   public void exitLauncher() {
/*  894 */     this.steamCallbackTimer.cancel();
/*  895 */     WurmClientBase.steamHandler.shutdownSteam();
/*  896 */     Platform.exit();
/*  897 */     System.exit(0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void minimizeLauncher() {
/*  905 */     setIconified(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void prepareDragLauncher(MouseEvent evt) {
/*  913 */     this.xOffset = getX() - evt.getScreenX();
/*  914 */     this.yOffset = getY() - evt.getScreenY();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void dragLauncher(MouseEvent evt) {
/*  922 */     setX(evt.getScreenX() + this.xOffset);
/*  923 */     setY(evt.getScreenY() + this.yOffset);
/*      */   }
/*      */ 
/*      */   
/*      */   public void UpdateServerList() {
/*  928 */     switch (this.currentRefresh) {
/*      */ 
/*      */       
/*      */       case Internet:
/*  932 */         updateServerTab(this.dataInternet);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case LAN:
/*  938 */         updateServerTab(this.dataLan);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case Favorite:
/*  944 */         updateServerTab(this.dataFavorite);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case Friends:
/*  950 */         updateServerTab(this.dataFriends);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case History:
/*  956 */         updateServerTab(this.dataHistory);
/*      */         break;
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
/*      */   private void updateServerTab(final ObservableList<SteamServerFX> observableServerList) {
/*  969 */     Platform.runLater(new Runnable()
/*      */         {
/*      */           
/*      */           public void run()
/*      */           {
/*  974 */             observableServerList.clear();
/*      */             
/*  976 */             for (int i = 0; i < WurmClientBase.steamHandler.getServerListFX().size(); i++) {
/*      */               
/*  978 */               SteamServerFX server = WurmClientBase.steamHandler.getServerListFX().get(i);
/*  979 */               observableServerList.add(server);
/*      */             } 
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void RefreshComplete() {
/*  988 */     Platform.runLater(new Runnable()
/*      */         {
/*      */           
/*      */           public void run()
/*      */           {
/*  993 */             ServerBrowserFX.this.RefreshButton.setDisable(false);
/*  994 */             ServerBrowserFX.this.CancelRefreshButton.setDisable(true);
/*  995 */             ServerBrowserFX.this.refreshingStatusLabel.setText("Refresh complete");
/*  996 */             ServerBrowserFX.this.currentRefresh = ServerBrowserFX.Refreshing.None;
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void Refresh() {
/* 1004 */     switch (((Tab)this.ServerTabPane.getSelectionModel().getSelectedItem()).getId()) {
/*      */ 
/*      */       
/*      */       case "internetTab":
/* 1008 */         this.currentRefresh = Refreshing.Internet;
/* 1009 */         RefreshInternet();
/*      */         break;
/*      */ 
/*      */       
/*      */       case "LANTab":
/* 1014 */         this.currentRefresh = Refreshing.LAN;
/* 1015 */         RefreshLan();
/*      */         break;
/*      */ 
/*      */       
/*      */       case "FavoriteTab":
/* 1020 */         this.currentRefresh = Refreshing.Favorite;
/* 1021 */         RefreshFavorite();
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case "FriendsTab":
/* 1027 */         this.currentRefresh = Refreshing.Friends;
/* 1028 */         RefreshFriends();
/*      */         break;
/*      */ 
/*      */       
/*      */       case "HistoryTab":
/* 1033 */         this.currentRefresh = Refreshing.History;
/* 1034 */         RefreshHistory();
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/* 1039 */     this.RefreshButton.setDisable(true);
/* 1040 */     this.ConnectButton.setDisable(true);
/* 1041 */     this.CancelRefreshButton.setDisable(false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void RefreshByRefreshStatus(Refreshing refreshStatus) {
/* 1047 */     switch (refreshStatus) {
/*      */ 
/*      */       
/*      */       case Internet:
/* 1051 */         this.currentRefresh = Refreshing.Internet;
/* 1052 */         RefreshInternet();
/*      */         break;
/*      */ 
/*      */       
/*      */       case LAN:
/* 1057 */         this.currentRefresh = Refreshing.LAN;
/* 1058 */         RefreshLan();
/*      */         break;
/*      */ 
/*      */       
/*      */       case Favorite:
/* 1063 */         this.currentRefresh = Refreshing.Favorite;
/* 1064 */         RefreshFavorite();
/*      */         break;
/*      */ 
/*      */       
/*      */       case Friends:
/* 1069 */         this.currentRefresh = Refreshing.Friends;
/* 1070 */         RefreshFriends();
/*      */         break;
/*      */ 
/*      */       
/*      */       case History:
/* 1075 */         this.currentRefresh = Refreshing.History;
/* 1076 */         RefreshHistory();
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case None:
/*      */         return;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1087 */     this.RefreshButton.setDisable(true);
/* 1088 */     this.ConnectButton.setDisable(true);
/* 1089 */     this.CancelRefreshButton.setDisable(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void CancelRefresh() {
/* 1094 */     WurmClientBase.steamHandler.cancelServerListRequest();
/* 1095 */     this.RefreshButton.setDisable(false);
/* 1096 */     RefreshComplete();
/*      */   }
/*      */ 
/*      */   
/*      */   public void RefreshInternet() {
/* 1101 */     this.dataInternet.clear();
/*      */     
/* 1103 */     WurmClientBase.steamHandler.requestInternetServerList();
/*      */     
/* 1105 */     this.refreshingStatusLabel.setText("Refreshing internet servers");
/*      */   }
/*      */ 
/*      */   
/*      */   public void RefreshLan() {
/* 1110 */     this.dataLan.clear();
/*      */     
/* 1112 */     WurmClientBase.steamHandler.requestLanServerList();
/*      */     
/* 1114 */     this.refreshingStatusLabel.setText("Refreshing LAN servers");
/*      */   }
/*      */ 
/*      */   
/*      */   public void RefreshFavorite() {
/* 1119 */     this.dataFavorite.clear();
/*      */     
/* 1121 */     WurmClientBase.steamHandler.requestFavoriteServerList();
/* 1122 */     this.refreshingStatusLabel.setText("Refreshing favorite servers");
/*      */   }
/*      */ 
/*      */   
/*      */   public void RefreshFriends() {
/* 1127 */     this.dataFriends.clear();
/*      */     
/* 1129 */     WurmClientBase.steamHandler.requestFriendsServerList();
/* 1130 */     this.refreshingStatusLabel.setText("Refreshing friends servers");
/*      */   }
/*      */ 
/*      */   
/*      */   public void RefreshHistory() {
/* 1135 */     this.dataHistory.clear();
/*      */     
/* 1137 */     WurmClientBase.steamHandler.requestHistoryServerList();
/* 1138 */     this.refreshingStatusLabel.setText("Refreshing history servers");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @FXML
/*      */   public void ConnectToOfflineServer() {
/* 1147 */     if (!checkUsername()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1152 */     this.serverBrowserDirectConnect.loadOptions();
/* 1153 */     this.serverBrowserDirectConnect.show();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void Connect() {
/* 1159 */     if (!checkUsername()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1164 */     switch (((Tab)this.ServerTabPane.getSelectionModel().getSelectedItem()).getId()) {
/*      */ 
/*      */       
/*      */       case "internetTab":
/* 1168 */         ConnectTo(this.tableViewInternet);
/*      */         break;
/*      */ 
/*      */       
/*      */       case "LANTab":
/* 1173 */         ConnectTo(this.tableViewLAN);
/*      */         break;
/*      */ 
/*      */       
/*      */       case "FavoriteTab":
/* 1178 */         ConnectTo(this.tableViewFavorite);
/*      */         break;
/*      */ 
/*      */       
/*      */       case "FriendsTab":
/* 1183 */         ConnectTo(this.tableViewFriends);
/*      */         break;
/*      */ 
/*      */       
/*      */       case "HistoryTab":
/* 1188 */         ConnectTo(this.tableViewHistory);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void ConnectTo(TableView<SteamServerFX> tableView) {
/* 1196 */     if (tableView.getSelectionModel() != null && tableView.getSelectionModel().getSelectedItem() != null) {
/*      */ 
/*      */       
/* 1199 */       if (((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getHasPassword()) {
/*      */         
/* 1201 */         OpenServerPasswordDialog(tableView);
/*      */         
/*      */         return;
/*      */       } 
/* 1205 */       String version = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getServerVersion();
/*      */ 
/*      */       
/* 1208 */       if (!versionCheck(version)) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 1213 */       String ip = "";
/*      */       
/* 1215 */       ip = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getIpAdress();
/*      */       
/* 1217 */       String newIp = ip.substring(0, ip.indexOf(":"));
/* 1218 */       String stringPort = ip.substring(ip.indexOf(":") + 1, ip.length());
/* 1219 */       int newPort = Integer.parseInt(stringPort);
/*      */       
/* 1221 */       WurmMain.serverIp = newIp;
/* 1222 */       WurmMain.serverPort = newPort;
/*      */       
/* 1224 */       long longIp = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getIpAdressLong();
/* 1225 */       short shortPort = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getPort();
/* 1226 */       short queryPort = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getQueryPort();
/*      */ 
/*      */       
/* 1229 */       long unixTime = System.currentTimeMillis() / 1000L;
/* 1230 */       WurmClientBase.steamHandler.AddHistoryServer(longIp, shortPort, queryPort, unixTime);
/* 1231 */       WurmClientBase.steamHandler.UpdateRichPresenceConnectionInfo(longIp, shortPort, queryPort, false, version);
/*      */ 
/*      */       
/* 1234 */       this.steamCallbackTimer.cancel();
/*      */       
/* 1236 */       launchGame("");
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void ConnectWithPassword(TableView<SteamServerFX> tableView, String serverpasswrd, String userNameOverride) {
/* 1242 */     if (tableView.getSelectionModel() != null && tableView.getSelectionModel().getSelectedItem() != null) {
/*      */       
/* 1244 */       String version = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getServerVersion();
/*      */ 
/*      */       
/* 1247 */       if (!versionCheck(version)) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 1252 */       String ip = "";
/*      */       
/* 1254 */       ip = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getIpAdress();
/*      */       
/* 1256 */       String newIp = ip.substring(0, ip.indexOf(":"));
/* 1257 */       String stringPort = ip.substring(ip.indexOf(":") + 1, ip.length());
/* 1258 */       int newPort = Integer.parseInt(stringPort);
/*      */       
/* 1260 */       WurmMain.serverIp = newIp;
/* 1261 */       WurmMain.serverPort = newPort;
/*      */       
/* 1263 */       long longIp = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getIpAdressLong();
/* 1264 */       short shortPort = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getPort();
/* 1265 */       short queryPort = ((SteamServerFX)tableView.getSelectionModel().getSelectedItem()).getQueryPort();
/*      */ 
/*      */       
/* 1268 */       long unixTime = System.currentTimeMillis() / 1000L;
/* 1269 */       WurmClientBase.steamHandler.AddHistoryServer(longIp, shortPort, queryPort, unixTime);
/* 1270 */       WurmClientBase.steamHandler.UpdateRichPresenceConnectionInfo(longIp, shortPort, queryPort, true, version);
/*      */ 
/*      */       
/* 1273 */       this.steamCallbackTimer.cancel();
/*      */       
/* 1275 */       launchGame(serverpasswrd, userNameOverride);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void ConnectWithIpCheckForpassword(String ip, long LongServerAddress, boolean isPasswordProtected, boolean startedFromNotRunningGame, short queryPort, String version) {
/* 1281 */     String newIp = ip.substring(0, ip.indexOf(":"));
/* 1282 */     String stringPort = ip.substring(ip.indexOf(":") + 1, ip.length());
/* 1283 */     int newPort = Integer.parseInt(stringPort);
/* 1284 */     short shortPort = Short.parseShort(stringPort);
/*      */     
/* 1286 */     if (isPasswordProtected) {
/*      */       
/* 1288 */       if (startedFromNotRunningGame) {
/*      */         
/* 1290 */         this.serverpopupWithName.showPopupWithIp(newIp, newPort, LongServerAddress, shortPort, queryPort, version);
/*      */       }
/*      */       else {
/*      */         
/* 1294 */         this.serverpopup.showPopupWithIp(newIp, newPort, LongServerAddress, shortPort, queryPort, version);
/*      */       } 
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1301 */     if (startedFromNotRunningGame) {
/*      */       
/* 1303 */       this.serverBrowserUsernamePopup.showPopupWithIp(newIp, newPort, LongServerAddress, shortPort, queryPort, version);
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1309 */     if (!versionCheck(version)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1314 */     WurmMain.serverIp = newIp;
/* 1315 */     WurmMain.serverPort = newPort;
/*      */ 
/*      */     
/* 1318 */     long unixTime = System.currentTimeMillis() / 1000L;
/* 1319 */     WurmClientBase.steamHandler.AddHistoryServer(LongServerAddress, shortPort, queryPort, unixTime);
/* 1320 */     WurmClientBase.steamHandler.UpdateRichPresenceConnectionInfo(LongServerAddress, shortPort, queryPort, false, version);
/*      */ 
/*      */     
/* 1323 */     this.steamCallbackTimer.cancel();
/*      */     
/* 1325 */     launchGame("");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void ConnectWithIp(String ip, int port, long longIp, short shortIp, short queryPort, String serverpasswrd, String userNameOverride, boolean isPasswordProtected, String version) {
/* 1331 */     if (!versionCheck(version)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1336 */     WurmMain.serverIp = ip;
/* 1337 */     WurmMain.serverPort = port;
/*      */ 
/*      */     
/* 1340 */     long unixTime = System.currentTimeMillis() / 1000L;
/* 1341 */     WurmClientBase.steamHandler.AddHistoryServer(longIp, shortIp, queryPort, unixTime);
/* 1342 */     WurmClientBase.steamHandler.UpdateRichPresenceConnectionInfo(longIp, shortIp, queryPort, isPasswordProtected, version);
/*      */ 
/*      */     
/* 1345 */     this.steamCallbackTimer.cancel();
/*      */     
/* 1347 */     launchGame(serverpasswrd, userNameOverride);
/*      */   }
/*      */ 
/*      */   
/*      */   private void OpenServerPasswordDialog(TableView<SteamServerFX> tableView) {
/* 1352 */     this.serverpopup.showPopup(tableView);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void ManageServer() {
/* 1358 */     if (this.IsDedicatedServerCheckBox.isSelected()) {
/*      */       
/* 1360 */       if (WurmClientBase.steamHandler.StartDedicatedServerProcess())
/*      */       {
/* 1362 */         System.out.println("Started a dedicated server.");
/*      */       }
/*      */       else
/*      */       {
/* 1366 */         System.out.println("Could not start the dedicated server.");
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1371 */       startNonDedicatedServer();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean startNonDedicatedServer() {
/*      */     try {
/* 1379 */       String path1 = "../../Wurm Unlimited Dedicated Server/WurmServerLauncher/WurmServerLauncher.exe";
/* 1380 */       String path2 = "../Wurm Unlimited Dedicated Server/WurmServerLauncher/WurmServerLauncher.exe";
/* 1381 */       String path3 = "../WurmServerLauncher/WurmServerLauncher.exe";
/* 1382 */       String path4 = "/WurmServerLauncher/WurmServerLauncher.exe";
/*      */       
/* 1384 */       if (!startServerProcces("../../Wurm Unlimited Dedicated Server/WurmServerLauncher/WurmServerLauncher.exe"))
/*      */       {
/* 1386 */         if (!startServerProcces("../Wurm Unlimited Dedicated Server/WurmServerLauncher/WurmServerLauncher.exe"))
/*      */         {
/* 1388 */           if (!startServerProcces("../WurmServerLauncher/WurmServerLauncher.exe"))
/*      */           {
/* 1390 */             if (!startServerProcces("/WurmServerLauncher/WurmServerLauncher.exe"))
/*      */             {
/* 1392 */               System.out.println("Could not Start the server");
/* 1393 */               return false;
/*      */             }
/*      */           
/*      */           }
/*      */         }
/*      */       }
/* 1399 */     } catch (IOException e) {
/*      */       
/* 1401 */       e.printStackTrace();
/* 1402 */       return false;
/*      */     } 
/*      */     
/* 1405 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean startServerProcces(String path) throws IOException {
/* 1410 */     String launchPath = path;
/* 1411 */     if (Computer.isUnix())
/*      */     {
/* 1413 */       launchPath = launchPath.replace(".exe", "");
/*      */     }
/*      */     
/* 1416 */     File file = new File(launchPath);
/* 1417 */     if (file.exists()) {
/*      */       
/* 1419 */       System.out.println("Trying to launch " + launchPath);
/* 1420 */       ProcessBuilder pb = null;
/*      */       
/* 1422 */       if (Computer.isWindows()) {
/*      */         
/* 1424 */         pb = new ProcessBuilder(new String[] { "cmd.exe", "/c", file.getCanonicalPath() });
/*      */       }
/* 1426 */       else if (Computer.isUnix()) {
/*      */         
/* 1428 */         pb = new ProcessBuilder(new String[] { file.getCanonicalPath() });
/*      */       } 
/*      */       
/* 1431 */       pb.directory(new File("../WurmServerLauncher/"));
/* 1432 */       Process p = pb.start();
/*      */       
/* 1434 */       assert pb.redirectInput() == ProcessBuilder.Redirect.PIPE;
/*      */       
/* 1436 */       assert p.getInputStream().read() == -1;
/*      */       
/* 1438 */       return true;
/*      */     } 
/*      */     
/* 1441 */     System.out.println("Failed to launch " + launchPath);
/*      */     
/* 1443 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public Refreshing getRefreshingEnumFromInt(int number) {
/* 1448 */     switch (number) {
/*      */ 
/*      */       
/*      */       case 0:
/* 1452 */         return Refreshing.Internet;
/*      */ 
/*      */       
/*      */       case 1:
/* 1456 */         return Refreshing.LAN;
/*      */ 
/*      */       
/*      */       case 2:
/* 1460 */         return Refreshing.Favorite;
/*      */ 
/*      */       
/*      */       case 3:
/* 1464 */         return Refreshing.Friends;
/*      */ 
/*      */       
/*      */       case 4:
/* 1468 */         return Refreshing.History;
/*      */     } 
/*      */ 
/*      */     
/* 1472 */     return Refreshing.None;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Refreshing getCurrentRefreshing() {
/* 1479 */     return this.currentRefresh;
/*      */   }
/*      */ 
/*      */   
/*      */   public void AddServerToFavorite() {
/* 1484 */     SteamServerFX selectedServer = getSelectedServer();
/* 1485 */     if (selectedServer != null) {
/*      */       
/* 1487 */       long unixTime = System.currentTimeMillis() / 1000L;
/* 1488 */       WurmClientBase.steamHandler.AddFavoriteServer(selectedServer.getIpAdressLong(), selectedServer.getPort(), selectedServer.getQueryPort(), unixTime);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void RemoveServerFromFavorite() {
/* 1494 */     SteamServerFX selectedServer = getSelectedServer();
/* 1495 */     if (selectedServer != null)
/*      */     {
/* 1497 */       WurmClientBase.steamHandler.RemoveFavoriteServer(selectedServer.getIpAdressLong(), selectedServer.getPort(), selectedServer.getQueryPort());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void RemoveServerFromHistory() {
/* 1503 */     SteamServerFX selectedServer = getSelectedServer();
/* 1504 */     if (selectedServer != null)
/*      */     {
/* 1506 */       WurmClientBase.steamHandler.RemoveHistoryServer(selectedServer.getIpAdressLong(), selectedServer.getPort(), selectedServer.getQueryPort());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private SteamServerFX getSelectedServer() {
/* 1512 */     TableView<SteamServerFX> currentTab = getSelectedServerTab();
/* 1513 */     if (currentTab != null)
/*      */     {
/* 1515 */       return (SteamServerFX)currentTab.getSelectionModel().getSelectedItem();
/*      */     }
/*      */     
/* 1518 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private TableView<SteamServerFX> getSelectedServerTab() {
/* 1523 */     switch (((Tab)this.ServerTabPane.getSelectionModel().getSelectedItem()).getId()) {
/*      */ 
/*      */       
/*      */       case "internetTab":
/* 1527 */         return this.tableViewInternet;
/*      */ 
/*      */       
/*      */       case "LANTab":
/* 1531 */         return this.tableViewLAN;
/*      */ 
/*      */       
/*      */       case "FavoriteTab":
/* 1535 */         return this.tableViewFavorite;
/*      */ 
/*      */       
/*      */       case "FriendsTab":
/* 1539 */         return this.tableViewFriends;
/*      */ 
/*      */       
/*      */       case "HistoryTab":
/* 1543 */         return this.tableViewHistory;
/*      */     } 
/*      */ 
/*      */     
/* 1547 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void FilterAllServers() {
/* 1555 */     FilterServer(this.filteredInternet);
/* 1556 */     FilterServer(this.filteredLAN);
/* 1557 */     FilterServer(this.filteredFriends);
/* 1558 */     FilterServer(this.filteredFavorite);
/* 1559 */     FilterServer(this.filteredHistory);
/*      */   }
/*      */ 
/*      */   
/*      */   public void FilterServer(FilteredList<SteamServerFX> currentFilterList) {
/* 1564 */     if (currentFilterList != null)
/*      */     {
/* 1566 */       currentFilterList.setPredicate(serverToFilter -> !FilterName(serverToFilter) ? false : (!FilterServerFull(serverToFilter) ? false : (!FilterServerEmpty(serverToFilter) ? false : (!FilterServerPing(serverToFilter) ? false : (!FilterServerPassword(serverToFilter) ? false : (!!FilterServerVersion(serverToFilter)))))));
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
/*      */   public boolean FilterName(SteamServerFX serverToFilter) {
/* 1610 */     if (serverToFilter != null) {
/*      */       
/* 1612 */       String filterText = this.NameFilter.getText();
/*      */ 
/*      */       
/* 1615 */       if (filterText.isEmpty())
/*      */       {
/* 1617 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1621 */       if (serverToFilter.getServerName().toLowerCase(Locale.ENGLISH).contains(filterText.toLowerCase(Locale.ENGLISH)))
/*      */       {
/* 1623 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1627 */       return false;
/*      */     } 
/*      */     
/* 1630 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean FilterServerFull(SteamServerFX serverToFilter) {
/* 1635 */     if (serverToFilter != null) {
/*      */       
/* 1637 */       boolean isChecked = this.ServerFullCheckBox.isSelected();
/*      */ 
/*      */ 
/*      */       
/* 1641 */       if (!isChecked)
/*      */       {
/* 1643 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1647 */       if (serverToFilter.isServerFull())
/*      */       {
/* 1649 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1653 */       return true;
/*      */     } 
/*      */     
/* 1656 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean FilterServerEmpty(SteamServerFX serverToFilter) {
/* 1661 */     if (serverToFilter != null) {
/*      */       
/* 1663 */       boolean isChecked = this.ServerEmptyCheckBox.isSelected();
/*      */ 
/*      */       
/* 1666 */       if (!isChecked)
/*      */       {
/* 1668 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1672 */       if (serverToFilter.isServerEmpty())
/*      */       {
/* 1674 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1678 */       return true;
/*      */     } 
/*      */     
/* 1681 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean FilterServerPassword(SteamServerFX serverToFilter) {
/* 1686 */     if (serverToFilter != null) {
/*      */       
/* 1688 */       boolean isChecked = this.ServerPasswordCheckBox.isSelected();
/*      */ 
/*      */       
/* 1691 */       if (!isChecked)
/*      */       {
/* 1693 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1697 */       if (serverToFilter.getHasPassword())
/*      */       {
/* 1699 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1703 */       return true;
/*      */     } 
/*      */     
/* 1706 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean FilterServerVersion(SteamServerFX serverToFilter) {
/* 1711 */     if (serverToFilter != null) {
/*      */       
/* 1713 */       boolean isChecked = this.ServerVersionCheckBox.isSelected();
/*      */ 
/*      */       
/* 1716 */       if (!isChecked)
/*      */       {
/* 1718 */         return true;
/*      */       }
/*      */ 
/*      */       
/* 1722 */       if (!SteamVersion.getCurrentVersion().isCompatibleWith(serverToFilter.getServerVersion()))
/*      */       {
/* 1724 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 1728 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean FilterServerPing(SteamServerFX serverToFilter) {
/* 1733 */     if (serverToFilter != null) {
/*      */       
/* 1735 */       String currentPingFilter = (String)this.PingFilterComboBox.getValue();
/* 1736 */       int serverping = serverToFilter.getPing();
/*      */       
/* 1738 */       switch (currentPingFilter) {
/*      */ 
/*      */         
/*      */         case "All":
/* 1742 */           return true;
/*      */ 
/*      */         
/*      */         case "< 50":
/* 1746 */           if (serverping <= 50)
/*      */           {
/* 1748 */             return true;
/*      */           }
/*      */           
/* 1751 */           return false;
/*      */ 
/*      */         
/*      */         case "< 100":
/* 1755 */           if (serverping <= 100)
/*      */           {
/* 1757 */             return true;
/*      */           }
/*      */           
/* 1760 */           return false;
/*      */ 
/*      */         
/*      */         case "< 150":
/* 1764 */           if (serverping <= 150)
/*      */           {
/* 1766 */             return true;
/*      */           }
/*      */           
/* 1769 */           return false;
/*      */ 
/*      */         
/*      */         case "< 250":
/* 1773 */           if (serverping <= 250)
/*      */           {
/* 1775 */             return true;
/*      */           }
/*      */           
/* 1778 */           return false;
/*      */ 
/*      */         
/*      */         case "< 350":
/* 1782 */           if (serverping <= 350)
/*      */           {
/* 1784 */             return true;
/*      */           }
/*      */           
/* 1787 */           return false;
/*      */       } 
/*      */       
/* 1790 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 1794 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkUsername() {
/* 1799 */     if (this.userNameBox.getSelectionModel().getSelectedItem() == null) {
/*      */       
/* 1801 */       showUsernameTooShortWarning();
/* 1802 */       return false;
/*      */     } 
/*      */     
/* 1805 */     String userNameToCheck = ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString();
/* 1806 */     if (userNameToCheck == null) {
/*      */       
/* 1808 */       showUsernameTooShortWarning();
/* 1809 */       return false;
/*      */     } 
/*      */     
/* 1812 */     if (userNameToCheck.length() <= 3) {
/*      */       
/* 1814 */       showUsernameTooShortWarning();
/* 1815 */       return false;
/*      */     } 
/*      */     
/* 1818 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   private void showUsernameTooShortWarning() {
/* 1823 */     Alert alert = new Alert(Alert.AlertType.ERROR);
/* 1824 */     alert.setTitle("Error Dialog");
/* 1825 */     alert.setHeaderText("Name is too short");
/* 1826 */     alert.setContentText("The name must be over 3 characters");
/* 1827 */     alert.showAndWait();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @FXML
/*      */   public void OpenWurmOnlineWebsite() {
/* 1836 */     this.application.getHostServices().showDocument("http://www.wurmonline.com");
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean versionCheck(String version) {
/* 1841 */     if (!SteamVersion.getCurrentVersion().isCompatibleWith(version)) {
/*      */       
/* 1843 */       Alert alert = new Alert(Alert.AlertType.ERROR);
/* 1844 */       alert.setTitle("Error Dialog");
/* 1845 */       alert.setHeaderText("Version mismatch");
/* 1846 */       alert.setContentText("The client and the server versions are not the same, either the client needs to be updated or the server.");
/* 1847 */       alert.showAndWait();
/*      */       
/* 1849 */       return false;
/*      */     } 
/*      */     
/* 1852 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @FXML
/*      */   public void changeConfig() {
/* 1861 */     if (this.dontChange) {
/*      */       return;
/*      */     }
/*      */     
/* 1865 */     String configName = (String)this.userConfigBox.getValue();
/* 1866 */     this.profile.loadConfig(configName);
/*      */ 
/*      */     
/* 1869 */     WurmSettingsFX.getInstance(true).restart();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateConfigSelection() {
/* 1874 */     if (!this.userConfigBox.getItems().contains(this.profile.getConfig()))
/* 1875 */       this.userConfigBox.getItems().add(this.profile.getConfig()); 
/* 1876 */     this.userConfigBox.getSelectionModel().select(this.profile.getConfig());
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\ServerBrowserFX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */