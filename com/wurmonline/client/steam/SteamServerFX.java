/*     */ package com.wurmonline.client.steam;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import javafx.beans.property.SimpleIntegerProperty;
/*     */ import javafx.beans.property.SimpleStringProperty;
/*     */ import javafx.scene.image.ImageView;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SteamServerFX
/*     */ {
/*     */   private final ImageView passwordImage;
/*     */   private final SimpleStringProperty serverName;
/*     */   private final SimpleStringProperty serverVersion;
/*     */   private final SimpleStringProperty serverPlayers;
/*     */   private final SimpleIntegerProperty ping;
/*     */   private final boolean haspassword;
/*     */   private final String ipAddressString;
/*     */   private final long ipAdressLong;
/*     */   private final short port;
/*     */   private final short queryPort;
/*     */   private final int numberOfPlayers;
/*     */   private final int maxPlayers;
/*     */   private boolean isOfflineServer;
/*     */   
/*     */   public SteamServerFX(String serverName, String ipAddressString, int numberOfPlayers, int maxPlayers, boolean hasPassword, int ping, boolean isSecure, long ipAdressLong, short port, short queryPort, String gameTags) {
/*  31 */     this.passwordImage = new ImageView(WurmMain.imageResources + "/padlock_icon_16.png");
/*  32 */     this.passwordImage.setStyle("-fx-translate-x: 5; -fx-translate-y: 1;");
/*     */     
/*  34 */     this.serverName = new SimpleStringProperty(serverName);
/*  35 */     this.serverPlayers = new SimpleStringProperty(numberOfPlayers + " / " + maxPlayers);
/*  36 */     this.ping = new SimpleIntegerProperty(ping);
/*  37 */     this.ipAddressString = ipAddressString;
/*  38 */     this.numberOfPlayers = numberOfPlayers;
/*  39 */     this.maxPlayers = maxPlayers;
/*  40 */     this.ipAdressLong = ipAdressLong;
/*  41 */     this.port = port;
/*  42 */     this.haspassword = hasPassword;
/*  43 */     this.queryPort = queryPort;
/*     */     
/*  45 */     String version = "UNKNOWN";
/*  46 */     this.isOfflineServer = false;
/*     */     
/*  48 */     if (!gameTags.isEmpty()) {
/*     */       
/*  50 */       String[] tags = gameTags.split(";");
/*     */       
/*  52 */       for (int i = 0; i < tags.length; i++) {
/*     */         
/*  54 */         String currentTag = tags[i];
/*  55 */         if (currentTag.contains("version")) {
/*     */           
/*  57 */           version = currentTag.replaceFirst("version=", "");
/*     */         }
/*  59 */         else if (currentTag.contains("OFFLINE")) {
/*     */           
/*  61 */           this.isOfflineServer = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  66 */     this.serverVersion = new SimpleStringProperty(version);
/*     */   }
/*     */ 
/*     */   
/*     */   public ImageView getPasswordImage() {
/*  71 */     if (this.haspassword)
/*     */     {
/*  73 */       return this.passwordImage;
/*     */     }
/*     */     
/*  76 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getServerName() {
/*  81 */     return this.serverName.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getServerVersion() {
/*  86 */     return this.serverVersion.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getServerPlayers() {
/*  91 */     return this.serverPlayers.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPing() {
/*  96 */     return this.ping.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getIpAdress() {
/* 101 */     return this.ipAddressString;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getIpAdressLong() {
/* 106 */     return this.ipAdressLong;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getPort() {
/* 111 */     return this.port;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getQueryPort() {
/* 116 */     return this.queryPort;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getHasPassword() {
/* 121 */     return this.haspassword;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isServerFull() {
/* 126 */     if (this.numberOfPlayers >= this.maxPlayers)
/*     */     {
/* 128 */       return true;
/*     */     }
/*     */     
/* 131 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isServerEmpty() {
/* 136 */     if (this.numberOfPlayers == 0)
/*     */     {
/* 138 */       return true;
/*     */     }
/*     */     
/* 141 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsOfflineServer() {
/* 146 */     return this.isOfflineServer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\steam\SteamServerFX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */