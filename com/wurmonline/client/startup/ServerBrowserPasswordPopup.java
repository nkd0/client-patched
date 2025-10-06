/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.steam.SteamServerFX;
/*     */ import java.net.URL;
/*     */ import javafx.fxml.FXML;
/*     */ import javafx.fxml.FXMLLoader;
/*     */ import javafx.scene.Parent;
/*     */ import javafx.scene.Scene;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerBrowserPasswordPopup
/*     */   extends Stage
/*     */ {
/*     */   @FXML
/*     */   PasswordField passwordField;
/*     */   @FXML
/*     */   Text warningText;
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
/*     */   
/*     */   public ServerBrowserPasswordPopup(ServerBrowserFX owner) {
/*  45 */     this.owner = owner;
/*     */     
/*  47 */     initStyle(StageStyle.TRANSPARENT);
/*  48 */     initModality(Modality.APPLICATION_MODAL);
/*  49 */     initOwner((Window)owner);
/*     */     
/*  51 */     Parent root = null;
/*     */     
/*     */     try {
/*  54 */       URL path = WurmClientBase.getResource("serverPopup.fxml");
/*  55 */       if (path == null) throw new Exception("URL invalid"); 
/*  56 */       FXMLLoader loader = new FXMLLoader(path);
/*  57 */       loader.setController(this);
/*  58 */       root = (Parent)loader.load();
/*  59 */       root.setStyle("-fx-background-color: transparent;");
/*     */     }
/*  61 */     catch (Exception ex) {
/*     */ 
/*     */       
/*  64 */       WurmClientBase.processError(ex, "Could not load server popup");
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  69 */     Scene scene = new Scene(root, 349.0D, 234.0D);
/*  70 */     scene.setFill(null);
/*     */     
/*  72 */     String css = WurmClientBase.getResource("/Launcher.css").toExternalForm();
/*  73 */     String css1 = WurmClientBase.getResource("/ServerBrowserStyleSheet.css").toExternalForm();
/*  74 */     scene.getStylesheets().clear();
/*  75 */     scene.getStylesheets().add(css);
/*  76 */     scene.getStylesheets().add(css1);
/*     */     
/*  78 */     setScene(scene);
/*  79 */     this.hasDirectIp = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void showPopup(TableView<SteamServerFX> currentTableView) {
/*  85 */     this.currentTableView = currentTableView;
/*  86 */     show();
/*     */   }
/*     */ 
/*     */   
/*     */   public void showPopupWithIp(String newIp, int newPort, long longIp, short shortIp, short queryPort, String version) {
/*  91 */     this.hasDirectIp = true;
/*  92 */     this.ip = newIp;
/*  93 */     this.port = newPort;
/*  94 */     this.queryPort = queryPort;
/*  95 */     this.longIp = longIp;
/*  96 */     this.shortIp = shortIp;
/*  97 */     this.version = version;
/*     */     
/*  99 */     show();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void okButton() {
/* 107 */     String newpassword = this.passwordField.getText();
/* 108 */     if (newpassword.length() <= 127) {
/*     */       
/* 110 */       if (this.hasDirectIp) {
/*     */         
/* 112 */         this.owner.ConnectWithIp(this.ip, this.port, this.longIp, this.shortIp, this.queryPort, newpassword, "", true, this.version);
/*     */         
/*     */         return;
/*     */       } 
/* 116 */       if (this.currentTableView != null) {
/*     */         
/* 118 */         this.owner.ConnectWithPassword(this.currentTableView, newpassword, "");
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 123 */     System.out.println("The password is too long");
/* 124 */     this.warningText.setText("The password is too long");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelButton() {
/* 132 */     this.hasDirectIp = false;
/* 133 */     this.ip = "";
/* 134 */     this.port = 0;
/* 135 */     this.queryPort = 0;
/* 136 */     this.longIp = 0L;
/* 137 */     this.shortIp = 0;
/* 138 */     this.version = "UNKNOWN";
/*     */     
/* 140 */     close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareDragLauncher(MouseEvent evt) {
/* 148 */     this.xOffset = getX() - evt.getScreenX();
/* 149 */     this.yOffset = getY() - evt.getScreenY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dragLauncher(MouseEvent evt) {
/* 158 */     setX(evt.getScreenX() + this.xOffset);
/* 159 */     setY(evt.getScreenY() + this.yOffset);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\ServerBrowserPasswordPopup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */