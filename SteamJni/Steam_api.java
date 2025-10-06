/*     */ package SteamJni;
/*     */ 
/*     */ import com.wurmonline.client.startup.ServerBrowserFX;
/*     */ import com.wurmonline.client.steam.SteamAuthTicket;
/*     */ import com.wurmonline.client.steam.SteamHandler;
/*     */ import com.wurmonline.client.steam.SteamServerFX;
/*     */ 
/*     */ 
/*     */ public class Steam_api
/*     */ {
/*     */   static {
/*  12 */     System.loadLibrary("SteamClientJni");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUserStatsReady = false;
/*     */   
/*     */   private SteamHandler steamHandler;
/*     */   
/*     */   public Steam_api(SteamHandler steamHandler) {
/*  21 */     this.steamHandler = steamHandler;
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
/*     */   public void UserStatsReceived_t() {
/* 102 */     this.isUserStatsReady = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void GameRichPresenceJoinRequested_t(String serverAddress) {
/* 111 */     System.out.println("GameRichPresencejoinRequestcallback " + serverAddress);
/*     */     
/* 113 */     this.steamHandler.ConnectToServerConvert(serverAddress, false);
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
/*     */   public void SteamServersConnected_t() {}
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
/*     */   public void ServerResponded(String gameName, String ipAddressString, long ipAddress, short portAddress, int numberOfPlayers, int maxPlayers, boolean hasPassword, int ping, boolean isSecure, short queryPortAddress, String gameTags) {
/* 173 */     int convertednumberOfPlayers = numberOfPlayers & 0xFF;
/* 174 */     int convertedMaxPlayers = maxPlayers & 0xFF;
/*     */     
/* 176 */     SteamServerFX server = new SteamServerFX(gameName, ipAddressString, convertednumberOfPlayers, convertedMaxPlayers, hasPassword, ping, isSecure, ipAddress, portAddress, queryPortAddress, gameTags);
/*     */     
/* 178 */     boolean addServerToServerList = true;
/*     */ 
/*     */     
/* 181 */     if (this.steamHandler.getCurrentRefreshing() == ServerBrowserFX.Refreshing.Internet)
/*     */     {
/* 183 */       if (server.getIsOfflineServer())
/*     */       {
/* 185 */         addServerToServerList = false;
/*     */       }
/*     */     }
/*     */     
/* 189 */     if (addServerToServerList) {
/*     */       
/* 191 */       this.steamHandler.getServerListFX().add(server);
/* 192 */       this.steamHandler.ServerListUpdated();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void ServerFailedToRespond() {
/* 198 */     this.steamHandler.ServerFailedToRespond();
/*     */   }
/*     */ 
/*     */   
/*     */   public void RefreshComplete() {
/* 203 */     this.steamHandler.RefreshComplete();
/*     */   }
/*     */   
/*     */   public native boolean SteamAPI_RestartAppIfNecessary(int paramInt);
/*     */   
/*     */   public native boolean SteamAPI_Init();
/*     */   
/*     */   public native void SteamAPI_ShutDown();
/*     */   
/*     */   public native void SetOverlayNotificationPosition(int paramInt);
/*     */   
/*     */   public native boolean IsSteamUserLoggedOn();
/*     */   
/*     */   public native boolean RequestCurrentStats();
/*     */   
/*     */   public native int GetStatInt(String paramString);
/*     */   
/*     */   public native void SetStatInt(String paramString, int paramInt);
/*     */   
/*     */   public native float GetStatFloat(String paramString);
/*     */   
/*     */   public native void SetStatFloat(String paramString, float paramFloat);
/*     */   
/*     */   public native void SteamAPI_RunCallbacks();
/*     */   
/*     */   public native void CreateCallback();
/*     */   
/*     */   public native void DeleteCallback();
/*     */   
/*     */   public native void setAchievements(String paramString);
/*     */   
/*     */   public native boolean getAchievements(String paramString);
/*     */   
/*     */   public native void setClearAchievement(String paramString);
/*     */   
/*     */   public native void StoreStats();
/*     */   
/*     */   public native void RequestLANServerList();
/*     */   
/*     */   public native void RequestInternetServerList();
/*     */   
/*     */   public native void RequestFavoriteServerList();
/*     */   
/*     */   public native void RequestHistoryServerList();
/*     */   
/*     */   public native void RequestFriendsServerList();
/*     */   
/*     */   public native void CancelServerListRequest();
/*     */   
/*     */   public native SteamAuthTicket GetAuthSessionTicket();
/*     */   
/*     */   public native void CancelAuthTicket(long paramLong);
/*     */   
/*     */   public native String GetCSteamIDString();
/*     */   
/*     */   public native boolean OverlayNeedsPresent();
/*     */   
/*     */   public native void AddFavoriteServer(long paramLong1, short paramShort1, short paramShort2, long paramLong2);
/*     */   
/*     */   public native void RemoveFavoriteServer(long paramLong, short paramShort1, short paramShort2);
/*     */   
/*     */   public native void AddHistoryServer(long paramLong1, short paramShort1, short paramShort2, long paramLong2);
/*     */   
/*     */   public native void RemoveHistoryServer(long paramLong, short paramShort1, short paramShort2);
/*     */   
/*     */   public native void UpdateRichPresenceConnectionInfo(long paramLong, short paramShort1, short paramShort2, boolean paramBoolean, String paramString);
/*     */   
/*     */   public native boolean StartWurmDedicatedServerProcess();
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\SteamJni\Steam_api.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */