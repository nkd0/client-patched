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
/*     */ import javafx.scene.control.PasswordField;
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
/*     */ public class ServerBrowserPasswordPopupWithName
/*     */   extends Stage
/*     */ {
/*     */   @FXML
/*     */   private ComboBox<String> userNameBox;
/*     */   @FXML
/*     */   PasswordField passwordField;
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
/*     */   long longIp;
/*     */   short shortIp;
/*     */   short queryPort;
/*     */   String realUserName;
/*     */   String version;
/*     */   
/*     */   public ServerBrowserPasswordPopupWithName(ServerBrowserFX owner, Profile profile) {
/*  51 */     this.owner = owner;
/*  52 */     this.profile = profile;
/*     */     
/*  54 */     initStyle(StageStyle.TRANSPARENT);
/*  55 */     initModality(Modality.APPLICATION_MODAL);
/*  56 */     initOwner((Window)owner);
/*     */     
/*  58 */     Parent root = null;
/*     */     
/*     */     try {
/*  61 */       FXMLLoader loader = new FXMLLoader(WurmClientBase.getResource("/serverPopupuserName.fxml"));
/*  62 */       loader.setController(this);
/*  63 */       root = (Parent)loader.load();
/*  64 */       root.setStyle("-fx-background-color: transparent;");
/*     */     }
/*  66 */     catch (IOException ex) {
/*     */ 
/*     */       
/*  69 */       WurmClientBase.processError(ex, "Could not load server popup");
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  74 */     Scene scene = new Scene(root, 349.0D, 234.0D);
/*  75 */     scene.setFill(null);
/*     */     
/*  77 */     String css = WurmClientBase.getResource("/Launcher.css").toExternalForm();
/*  78 */     String css1 = WurmClientBase.getResource("/ServerBrowserStyleSheet.css").toExternalForm();
/*  79 */     scene.getStylesheets().clear();
/*  80 */     scene.getStylesheets().add(css);
/*  81 */     scene.getStylesheets().add(css1);
/*     */     
/*  83 */     setScene(scene);
/*  84 */     this.hasDirectIp = false;
/*     */ 
/*     */     
/*  87 */     this.userNameBox.setItems(FXCollections.observableArrayList((Object[])profile.getPlayerList()));
/*  88 */     this.userNameBox.getSelectionModel().select(profile.getPlayer());
/*  89 */     this.userNameBox.getEditor().textProperty().addListener(new ChangeListener<String>()
/*     */         {
/*     */ 
/*     */           
/*     */           public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2)
/*     */           {
/*  95 */             ServerBrowserPasswordPopupWithName.this.realUserName = arg2;
/*     */           }
/*     */         });
/*  98 */     this.userNameBox.focusedProperty().addListener(new ChangeListener<Boolean>()
/*     */         {
/*     */           
/*     */           public void changed(ObservableValue<? extends Boolean> arg0, Boolean oldPropertyValue, Boolean newPropertyValue)
/*     */           {
/* 103 */             ServerBrowserPasswordPopupWithName.this.userNameBox.getSelectionModel().select(ServerBrowserPasswordPopupWithName.this.realUserName);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void showPopup(TableView<SteamServerFX> currentTableView) {
/* 110 */     this.currentTableView = currentTableView;
/* 111 */     show();
/*     */   }
/*     */ 
/*     */   
/*     */   public void showPopupWithIp(String newIp, int newPort, long longIp, short shortIp, short queryPort, String version) {
/* 116 */     this.hasDirectIp = true;
/* 117 */     this.ip = newIp;
/* 118 */     this.port = newPort;
/* 119 */     this.longIp = longIp;
/* 120 */     this.shortIp = shortIp;
/* 121 */     this.queryPort = queryPort;
/* 122 */     this.version = version;
/*     */     
/* 124 */     show();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void okButton() {
/* 132 */     String newpassword = this.passwordField.getText();
/* 133 */     String name = ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString();
/*     */     
/* 135 */     if (name.length() <= 3) {
/*     */       
/* 137 */       System.out.println("The name must be over 3 characters");
/* 138 */       this.warningText.setText("The name must be over 3 characters");
/*     */       
/*     */       return;
/*     */     } 
/* 142 */     if (newpassword.length() <= 127) {
/*     */       
/* 144 */       if (this.hasDirectIp) {
/*     */         
/* 146 */         this.owner.ConnectWithIp(this.ip, this.port, this.longIp, this.shortIp, this.queryPort, newpassword, name, true, this.version);
/*     */         
/*     */         return;
/*     */       } 
/* 150 */       if (this.currentTableView != null) {
/*     */         
/* 152 */         this.owner.ConnectWithPassword(this.currentTableView, newpassword, name);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 157 */     System.out.println("The password is too long");
/* 158 */     this.warningText.setText("The password is too long");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelButton() {
/* 166 */     this.hasDirectIp = false;
/* 167 */     this.ip = "";
/* 168 */     this.port = 0;
/* 169 */     this.longIp = 0L;
/* 170 */     this.shortIp = 0;
/* 171 */     this.queryPort = 0;
/* 172 */     this.version = "UNKNOWN";
/*     */     
/* 174 */     close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeProfile() {
/* 182 */     System.out.println("Changed profile " + ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString());
/* 183 */     String name = ((String)this.userNameBox.getSelectionModel().getSelectedItem()).toString();
/* 184 */     this.profile.loadPlayer(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareDragLauncher(MouseEvent evt) {
/* 192 */     this.xOffset = getX() - evt.getScreenX();
/* 193 */     this.yOffset = getY() - evt.getScreenY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dragLauncher(MouseEvent evt) {
/* 202 */     setX(evt.getScreenX() + this.xOffset);
/* 203 */     setY(evt.getScreenY() + this.yOffset);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\ServerBrowserPasswordPopupWithName.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */