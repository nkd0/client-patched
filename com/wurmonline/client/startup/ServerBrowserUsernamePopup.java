/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.settings.Profile;
/*     */ import com.wurmonline.client.steam.SteamServerFX;
/*     */ import java.io.IOException;
/*     */ import javafx.beans.value.ChangeListener;
/*     */ import javafx.beans.value.ObservableValue;
/*     */ import javafx.collections.FXCollections;
/*     */ import javafx.fxml.FXML;
/*     */ import javafx.fxml.FXMLLoader;
/*     */ import javafx.scene.Parent;
/*     */ import javafx.scene.Scene;
/*     */ import javafx.scene.control.ComboBox;
/*     */ import javafx.scene.control.TableView;
/*     */ import javafx.scene.input.MouseEvent;
/*     */ import javafx.scene.text.Text;
/*     */ import javafx.stage.Modality;
/*     */ import javafx.stage.Stage;
/*     */ import javafx.stage.StageStyle;
/*     */ import javafx.stage.Window;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerBrowserUsernamePopup
/*     */   extends Stage
/*     */ {
/*     */   @FXML
/*     */   private ComboBox<String> userNameBox;
/*     */   @FXML
/*     */   Text warningText;
/*     */   final Profile profile;
/*     */   final ServerBrowserFX owner;
/*     */   TableView<SteamServerFX> currentTableView;
/*     */   private double xOffset;
/*     */   private double yOffset;
/*     */   boolean hasDirectIp;
/*     */   String ip;
/*     */   int port;
/*     */   short queryPort;
/*     */   long longIp;
/*     */   short shortIp;
/*     */   String version;
/*     */   String realUserName;
/*     */   
/*     */   public ServerBrowserUsernamePopup(ServerBrowserFX owner, Profile profile) {
/*  50 */     this.owner = owner;
/*  51 */     this.profile = profile;
/*     */     
/*  53 */     initStyle(StageStyle.TRANSPARENT);
/*  54 */     initModality(Modality.APPLICATION_MODAL);
/*  55 */     initOwner((Window)owner);
/*     */     
/*  57 */     Parent root = null;
/*     */     
/*     */     try {
/*  60 */       FXMLLoader loader = new FXMLLoader(WurmClientBase.getResource("/userNamePopup.fxml"));
/*  61 */       loader.setController(this);
/*  62 */       root = (Parent)loader.load();
/*  63 */       root.setStyle("-fx-background-color: transparent;");
/*     */     }
/*  65 */     catch (IOException ex) {
/*     */ 
/*     */       
/*  68 */       WurmClientBase.processError(ex, "Could not load server popup");
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  73 */     Scene scene = new Scene(root, 349.0D, 234.0D);
/*  74 */     scene.setFill(null);
/*     */     
/*  76 */     String css = WurmClientBase.getResource("/Launcher.css").toExternalForm();
/*  77 */     String css1 = WurmClientBase.getResource("/ServerBrowserStyleSheet.css").toExternalForm();
/*  78 */     scene.getStylesheets().clear();
/*  79 */     scene.getStylesheets().add(css);
/*  80 */     scene.getStylesheets().add(css1);
/*     */     
/*  82 */     setScene(scene);
/*  83 */     this.hasDirectIp = false;
/*     */ 
/*     */     
/*  86 */     this.userNameBox.setItems(FXCollections.observableArrayList((Object[])profile.getPlayerList()));
/*  87 */     this.userNameBox.getSelectionModel().select(profile.getPlayer());
/*  88 */     this.userNameBox.getEditor().textProperty().addListener(new ChangeListener<String>()
/*     */         {
/*     */ 
/*     */           
/*     */           public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2)
/*     */           {
/*  94 */             ServerBrowserUsernamePopup.this.realUserName = arg2;
/*     */           }
/*     */         });
/*  97 */     this.userNameBox.focusedProperty().addListener(new ChangeListener<Boolean>()
/*     */         {
/*     */           
/*     */           public void changed(ObservableValue<? extends Boolean> arg0, Boolean oldPropertyValue, Boolean newPropertyValue)
/*     */           {
/* 102 */             ServerBrowserUsernamePopup.this.userNameBox.getSelectionModel().select(ServerBrowserUsernamePopup.this.realUserName);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void showPopup(TableView<SteamServerFX> currentTableView) {
/* 109 */     this.currentTableView = currentTableView;
/* 110 */     show();
/*     */   }
/*     */ 
/*     */   
/*     */   public void showPopupWithIp(String newIp, int newPort, long longIp, short shortIp, short queryPort, String version) {
/* 115 */     this.hasDirectIp = true;
/* 116 */     this.ip = newIp;
/* 117 */     this.port = newPort;
/* 118 */     this.queryPort = queryPort;
/* 119 */     this.longIp = longIp;
/* 120 */     this.shortIp = shortIp;
/* 121 */     this.version = version;
/*     */     
/* 123 */     show();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void okButton() {
/* 131 */     String name = ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString();
/*     */     
/* 133 */     if (name.length() <= 3) {
/*     */       
/* 135 */       System.out.println("The name must be over 3 characters");
/* 136 */       this.warningText.setText("The name must be over 3 characters");
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     if (this.hasDirectIp) {
/*     */       
/* 142 */       this.owner.ConnectWithIp(this.ip, this.port, this.longIp, this.shortIp, this.queryPort, "", name, false, this.version);
/*     */       
/*     */       return;
/*     */     } 
/* 146 */     if (this.currentTableView != null) {
/*     */       
/* 148 */       this.owner.ConnectWithPassword(this.currentTableView, "", name);
/*     */       
/*     */       return;
/*     */     } 
/* 152 */     System.out.println("The password is too long");
/* 153 */     this.warningText.setText("The password is too long");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelButton() {
/* 161 */     this.hasDirectIp = false;
/* 162 */     this.ip = "";
/* 163 */     this.port = 0;
/* 164 */     this.queryPort = 0;
/* 165 */     this.longIp = 0L;
/* 166 */     this.shortIp = 0;
/* 167 */     this.version = "UNKNOWN";
/*     */     
/* 169 */     close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeProfile() {
/* 177 */     System.out.println("Changed profile " + ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString());
/* 178 */     String name = ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString();
/* 179 */     this.profile.loadPlayer(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareDragLauncher(MouseEvent evt) {
/* 187 */     this.xOffset = getX() - evt.getScreenX();
/* 188 */     this.yOffset = getY() - evt.getScreenY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dragLauncher(MouseEvent evt) {
/* 197 */     setX(evt.getScreenX() + this.xOffset);
/* 198 */     setY(evt.getScreenY() + this.yOffset);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\ServerBrowserUsernamePopup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */