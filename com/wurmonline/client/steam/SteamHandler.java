/*     */ package com.wurmonline.client.steam;
/*     */ 
/*     */ import SteamJni.Steam_api;
/*     */ import com.wurmonline.client.startup.ServerBrowserFX;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javafx.application.Platform;
/*     */ 
/*     */ 
/*     */ public class SteamHandler
/*     */ {
/*     */   private Steam_api steamApi;
/*     */   private SteamAuthTicket authTicket;
/*     */   
/*     */   public enum SteamInitializeResults
/*     */   {
/*  17 */     InitSuccess,
/*  18 */     SteamisNotRunningNeedToRestart,
/*  19 */     SteamApiFailed;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  24 */   private String steamIdAsString = "";
/*     */   
/*     */   private boolean wantToLoadAchievements;
/*     */   
/*     */   private boolean isSteamRunning = false;
/*     */   
/*     */   private List<SteamServerFX> serverListFX;
/*     */   private ServerBrowserFX serverBrowserFX;
/*     */   
/*     */   public SteamHandler() {
/*  34 */     this.serverListFX = new ArrayList<>();
/*     */     
/*  36 */     this.steamApi = new Steam_api(this);
/*     */     
/*  38 */     this.wantToLoadAchievements = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setServerBrowserFX(ServerBrowserFX serverBrowserFX) {
/*  43 */     this.serverBrowserFX = serverBrowserFX;
/*     */   }
/*     */ 
/*     */   
/*     */   public SteamInitializeResults initializeSteam() {
/*  48 */     boolean steamNotStarted = this.steamApi.SteamAPI_RestartAppIfNecessary(366220);
/*  49 */     if (steamNotStarted)
/*     */     {
/*  51 */       return SteamInitializeResults.SteamisNotRunningNeedToRestart;
/*     */     }
/*     */     
/*  54 */     boolean initSucces = this.steamApi.SteamAPI_Init();
/*  55 */     if (!initSucces)
/*     */     {
/*  57 */       return SteamInitializeResults.SteamApiFailed;
/*     */     }
/*  59 */     this.isSteamRunning = true;
/*     */     
/*  61 */     this.steamApi.SetOverlayNotificationPosition(3);
/*     */     
/*  63 */     this.steamApi.CreateCallback();
/*     */     
/*  65 */     this.steamApi.RequestCurrentStats();
/*     */     
/*  67 */     requestSteamId();
/*     */     
/*  69 */     return SteamInitializeResults.InitSuccess;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdownSteam() {
/*  74 */     if (this.isSteamRunning) {
/*     */       
/*  76 */       if (this.authTicket != null) {
/*     */         
/*  78 */         this.steamApi.CancelAuthTicket(this.authTicket.getAuthTicket());
/*  79 */         this.authTicket = null;
/*     */       } 
/*  81 */       this.steamApi.SteamAPI_ShutDown();
/*  82 */       this.steamApi.DeleteCallback();
/*  83 */       this.isSteamRunning = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*  89 */     if (!this.isSteamRunning) {
/*     */       return;
/*     */     }
/*     */     
/*  93 */     this.steamApi.SteamAPI_RunCallbacks();
/*     */ 
/*     */     
/*  96 */     if (this.wantToLoadAchievements && this.steamApi.isUserStatsReady) {
/*     */       
/*  98 */       LoadAchievements();
/*  99 */       this.wantToLoadAchievements = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void requestInternetServerList() {
/* 106 */     this.serverListFX.clear();
/*     */     
/* 108 */     this.steamApi.RequestInternetServerList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void requestLanServerList() {
/* 114 */     this.serverListFX.clear();
/*     */     
/* 116 */     this.steamApi.RequestLANServerList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void requestFavoriteServerList() {
/* 122 */     this.serverListFX.clear();
/*     */     
/* 124 */     this.steamApi.RequestFavoriteServerList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void requestHistoryServerList() {
/* 130 */     this.serverListFX.clear();
/*     */     
/* 132 */     this.steamApi.RequestHistoryServerList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void requestFriendsServerList() {
/* 138 */     this.serverListFX.clear();
/*     */     
/* 140 */     this.steamApi.RequestFriendsServerList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void cancelServerListRequest() {
/* 145 */     this.steamApi.CancelServerListRequest();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void ServerFailedToRespond() {}
/*     */ 
/*     */   
/*     */   public void ServerListUpdated() {
/* 154 */     if (this.serverBrowserFX != null)
/*     */     {
/* 156 */       this.serverBrowserFX.UpdateServerList();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void RefreshComplete() {
/* 162 */     if (this.serverBrowserFX != null)
/*     */     {
/* 164 */       this.serverBrowserFX.RefreshComplete();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ServerBrowserFX.Refreshing getCurrentRefreshing() {
/* 170 */     if (this.serverBrowserFX != null)
/*     */     {
/* 172 */       return this.serverBrowserFX.getCurrentRefreshing();
/*     */     }
/*     */     
/* 175 */     return ServerBrowserFX.Refreshing.None;
/*     */   }
/*     */ 
/*     */   
/*     */   public void requestAuthTicket() {
/* 180 */     this.authTicket = this.steamApi.GetAuthSessionTicket();
/*     */   }
/*     */ 
/*     */   
/*     */   public void cancelAuthTicket() {
/* 185 */     if (this.authTicket != null)
/*     */     {
/* 187 */       this.steamApi.CancelAuthTicket(this.authTicket.getAuthTicket());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void requestSteamId() {
/* 193 */     this.steamIdAsString = this.steamApi.GetCSteamIDString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void LoadAchievements() {}
/*     */ 
/*     */   
/*     */   public SteamAuthTicket getAuthTicket() {
/* 202 */     return this.authTicket;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSteamIdAsString() {
/* 207 */     return this.steamIdAsString;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<SteamServerFX> getServerListFX() {
/* 212 */     return this.serverListFX;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean OverlayNeedsPresent() {
/* 217 */     return this.steamApi.OverlayNeedsPresent();
/*     */   }
/*     */ 
/*     */   
/*     */   public void AddFavoriteServer(long ipAdress, short port, short query, long currentTime) {
/* 222 */     this.steamApi.AddFavoriteServer(ipAdress, port, query, currentTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void RemoveFavoriteServer(long ipAdress, short port, short query) {
/* 227 */     this.steamApi.RemoveFavoriteServer(ipAdress, port, query);
/*     */   }
/*     */ 
/*     */   
/*     */   public void AddHistoryServer(long ipAdress, short port, short query, long currentTime) {
/* 232 */     this.steamApi.AddHistoryServer(ipAdress, port, query, currentTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void RemoveHistoryServer(long ipAdress, short port, short query) {
/* 237 */     this.steamApi.RemoveHistoryServer(ipAdress, port, query);
/*     */   }
/*     */ 
/*     */   
/*     */   public void UpdateRichPresenceConnectionInfo(long ipAdress, short port, short queryPort, boolean isPasswordProtected, String version) {
/* 242 */     this.steamApi.UpdateRichPresenceConnectionInfo(ipAdress, port, queryPort, isPasswordProtected, version);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean StartDedicatedServerProcess() {
/* 247 */     return this.steamApi.StartWurmDedicatedServerProcess();
/*     */   }
/*     */ 
/*     */   
/*     */   public void ConnectToServerConvert(final String connectionString, final boolean startedFromNotRunningGame) {
/* 252 */     Platform.runLater(new Runnable()
/*     */         {
/*     */ 
/*     */           
/*     */           public void run()
/*     */           {
/* 258 */             boolean isPasswordProtected = false;
/* 259 */             long LongServerAddress = 0L;
/* 260 */             String serverAddress = connectionString;
/*     */ 
/*     */             
/* 263 */             serverAddress = serverAddress.replace("+connect ", "");
/*     */             
/* 265 */             String version = "UNKNOWN";
/*     */ 
/*     */             
/* 268 */             int versionPos = serverAddress.indexOf("?V");
/* 269 */             if (versionPos != -1) {
/*     */ 
/*     */               
/* 272 */               version = serverAddress.substring(versionPos + 2);
/*     */ 
/*     */               
/* 275 */               serverAddress = serverAddress.substring(0, versionPos);
/*     */             } 
/*     */ 
/*     */             
/* 279 */             int passwordPos = serverAddress.indexOf("?P");
/* 280 */             if (passwordPos != -1) {
/*     */               
/* 282 */               isPasswordProtected = true;
/* 283 */               serverAddress = serverAddress.substring(0, passwordPos);
/*     */             } 
/*     */ 
/*     */             
/* 287 */             short queryPort = 27016;
/*     */             
/* 289 */             int queryPos = serverAddress.indexOf("?Q");
/* 290 */             if (queryPos != -1) {
/*     */ 
/*     */               
/* 293 */               String queryPortString = serverAddress.substring(queryPos + 2);
/* 294 */               queryPort = Short.valueOf(queryPortString).shortValue();
/*     */ 
/*     */               
/* 297 */               serverAddress = serverAddress.substring(0, queryPos);
/*     */             } 
/*     */ 
/*     */             
/* 301 */             int ipPos = serverAddress.indexOf(":");
/* 302 */             if (ipPos != -1) {
/*     */               
/* 304 */               String onlyIpString = serverAddress.substring(0, ipPos);
/*     */               
/* 306 */               LongServerAddress = Long.valueOf(onlyIpString).longValue();
/*     */             } 
/*     */             
/* 309 */             if (SteamHandler.this.serverBrowserFX != null)
/*     */             {
/* 311 */               SteamHandler.this.serverBrowserFX.ConnectWithIpCheckForpassword(serverAddress, LongServerAddress, isPasswordProtected, startedFromNotRunningGame, queryPort, version);
/*     */             }
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\steam\SteamHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */