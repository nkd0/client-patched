/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.io.IOException;
/*     */ import javafx.fxml.FXML;
/*     */ import javafx.fxml.FXMLLoader;
/*     */ import javafx.scene.Parent;
/*     */ import javafx.scene.Scene;
/*     */ import javafx.scene.control.PasswordField;
/*     */ import javafx.scene.control.TextField;
/*     */ import javafx.scene.input.MouseEvent;
/*     */ import javafx.scene.text.Text;
/*     */ import javafx.stage.Modality;
/*     */ import javafx.stage.Stage;
/*     */ import javafx.stage.StageStyle;
/*     */ import javafx.stage.Window;
/*     */ 
/*     */ public class ServerBrowserDirectConnect
/*     */   extends Stage
/*     */ {
/*     */   @FXML
/*     */   private TextField ipAddressField;
/*     */   @FXML
/*     */   private TextField portField;
/*     */   @FXML
/*     */   private PasswordField passwordField;
/*     */   @FXML
/*     */   private Text warningText;
/*     */   private final ServerBrowserFX owner;
/*     */   private double xOffset;
/*     */   private double yOffset;
/*     */   
/*     */   public ServerBrowserDirectConnect(ServerBrowserFX owner) {
/*  36 */     this.owner = owner;
/*     */     
/*  38 */     initStyle(StageStyle.TRANSPARENT);
/*  39 */     initModality(Modality.APPLICATION_MODAL);
/*  40 */     initOwner((Window)owner);
/*     */     
/*  42 */     Parent root = null;
/*     */ 
/*     */     
/*     */     try {
/*  46 */       FXMLLoader loader = new FXMLLoader(WurmClientBase.getResource("/serverdirectconnect.fxml"));
/*  47 */       loader.setController(this);
/*  48 */       root = (Parent)loader.load();
/*  49 */       root.setStyle("-fx-background-color: transparent;");
/*     */     }
/*  51 */     catch (IOException ex) {
/*     */ 
/*     */       
/*  54 */       WurmClientBase.processError(ex, "Could not load server popup");
/*     */       
/*     */       return;
/*     */     } 
/*  58 */     Scene scene = new Scene(root, 349.0D, 234.0D);
/*  59 */     scene.setFill(null);
/*     */     
/*  61 */     String css = WurmClientBase.getResource("/Launcher.css").toExternalForm();
/*  62 */     String css1 = WurmClientBase.getResource("/ServerBrowserStyleSheet.css").toExternalForm();
/*  63 */     scene.getStylesheets().clear();
/*  64 */     scene.getStylesheets().add(css);
/*  65 */     scene.getStylesheets().add(css1);
/*     */     
/*  67 */     setScene(scene);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadOptions() {
/*  72 */     this.ipAddressField.setText(Options.connectByIpIp.value());
/*  73 */     this.portField.setText(Options.connectByIpPort.value());
/*     */   }
/*     */ 
/*     */   
/*     */   private void saveOptions() {
/*  78 */     String ipAddress = this.ipAddressField.getText();
/*     */     
/*  80 */     if (ipAddress != null)
/*     */     {
/*  82 */       if (!ipAddress.isEmpty())
/*     */       {
/*  84 */         Options.connectByIpIp.set(ipAddress);
/*     */       }
/*     */     }
/*     */     
/*  88 */     String port = this.portField.getText();
/*     */     
/*  90 */     if (port != null)
/*     */     {
/*  92 */       if (!port.isEmpty())
/*     */       {
/*  94 */         Options.connectByIpPort.set(port);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void prepareDragLauncher(MouseEvent evt) {
/* 105 */     this.xOffset = getX() - evt.getScreenX();
/* 106 */     this.yOffset = getY() - evt.getScreenY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void dragLauncher(MouseEvent evt) {
/* 116 */     setX(evt.getScreenX() + this.xOffset);
/* 117 */     setY(evt.getScreenY() + this.yOffset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void cancelButtonClicked() {
/* 126 */     close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FXML
/*     */   public void connectToIpButtonClicked() {
/* 135 */     if (isPasswordToLong()) {
/*     */       
/* 137 */       addPasswordToLongWarning();
/*     */       
/*     */       return;
/*     */     } 
/* 141 */     if (!isIpAddressValid()) {
/*     */       
/* 143 */       addIpNotValidWarning();
/*     */       
/*     */       return;
/*     */     } 
/* 147 */     int newPort = getPortAsInt();
/* 148 */     if (newPort == -1) {
/*     */       
/* 150 */       addPortNotValidWarning();
/*     */       
/*     */       return;
/*     */     } 
/* 154 */     String newpassword = this.passwordField.getText();
/*     */     
/* 156 */     WurmMain.serverIp = this.ipAddressField.getText();
/* 157 */     WurmMain.serverPort = newPort;
/*     */     
/* 159 */     saveOptions();
/*     */ 
/*     */     
/* 162 */     this.owner.steamCallbackTimer.cancel();
/*     */     
/* 164 */     this.owner.launchGame(newpassword);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isPasswordToLong() {
/* 169 */     String newpassword = this.passwordField.getText();
/* 170 */     if (newpassword.length() <= 127)
/*     */     {
/* 172 */       return false;
/*     */     }
/*     */     
/* 175 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isIpAddressValid() {
/* 180 */     String ipAddress = this.ipAddressField.getText();
/*     */ 
/*     */     
/* 183 */     if (ipAddress.isEmpty())
/*     */     {
/* 185 */       return false;
/*     */     }
/*     */     
/* 188 */     String[] parts = ipAddress.split("\\.", -1);
/*     */ 
/*     */     
/* 191 */     if (parts.length != 4)
/*     */     {
/* 193 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 198 */       for (int i = 0; i < parts.length; i++)
/*     */       {
/*     */         
/* 201 */         int intPart = Integer.parseInt(parts[i]);
/* 202 */         if (intPart < 0 || intPart > 255)
/*     */         {
/* 204 */           return false;
/*     */         }
/*     */       }
/*     */     
/* 208 */     } catch (NumberFormatException numberFormatException) {
/*     */ 
/*     */       
/* 211 */       return false;
/*     */     } 
/*     */     
/* 214 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getPortAsInt() {
/* 219 */     int returnPort = -1;
/* 220 */     String portString = this.portField.getText();
/*     */     
/* 222 */     if (portString.isEmpty())
/*     */     {
/* 224 */       return -1;
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 229 */       returnPort = Integer.parseInt(portString);
/*     */     }
/* 231 */     catch (NumberFormatException numberFormatException) {
/*     */ 
/*     */       
/* 234 */       return -1;
/*     */     } 
/*     */     
/* 237 */     if (returnPort < 0)
/*     */     {
/* 239 */       return -1;
/*     */     }
/*     */     
/* 242 */     return returnPort;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addIpNotValidWarning() {
/* 247 */     this.warningText.setText("The IP address is not valid.");
/*     */   }
/*     */ 
/*     */   
/*     */   private void addPortNotValidWarning() {
/* 252 */     this.warningText.setText("The port is not valid.");
/*     */   }
/*     */ 
/*     */   
/*     */   private void addPasswordToLongWarning() {
/* 257 */     this.warningText.setText("The password is too long.");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\ServerBrowserDirectConnect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */