/*      */ package com.wurmonline.client.comm;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.FishingSystem;
/*      */ import com.wurmonline.client.renderer.gui.CreationFrame;
/*      */ import com.wurmonline.client.renderer.gui.CreationListItem;
/*      */ import com.wurmonline.client.renderer.gui.Recipe;
/*      */ import com.wurmonline.client.renderer.gui.RecipeGroup;
/*      */ import com.wurmonline.client.renderer.gui.RecipeIngredient;
/*      */ import com.wurmonline.client.renderer.gui.RecipeIngredientGroup;
/*      */ import com.wurmonline.client.renderer.gui.ValreiMap;
/*      */ import com.wurmonline.client.stats.Stats;
/*      */ import com.wurmonline.communication.SimpleConnectionListener;
/*      */ import com.wurmonline.communication.SocketConnection;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.constants.PlayerOnlineStatus;
/*      */ import com.wurmonline.shared.constants.StructureConstants;
/*      */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*      */ import com.wurmonline.shared.constants.StructureTypeEnum;
/*      */ import com.wurmonline.shared.constants.TicketGroup;
/*      */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*      */ import java.io.IOException;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.net.InetAddress;
/*      */ import java.net.UnknownHostException;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Random;
/*      */ import java.util.Timer;
/*      */ import java.util.TimerTask;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class SimpleServerConnectionClass
/*      */   implements SimpleConnectionListener
/*      */ {
/*   48 */   private static final Logger logger = Logger.getLogger(SimpleServerConnectionClass.class.getName());
/*      */ 
/*      */   
/*   51 */   private static final String CLASS_NAME = SimpleServerConnectionClass.class.getName();
/*      */ 
/*      */   
/*      */   private static final int MAX_BLOCKS_PER_ITERATION = 1000000;
/*      */ 
/*      */   
/*      */   private static final long NOID = -10L;
/*      */ 
/*      */   
/*   60 */   private int commnums = 0;
/*      */   
/*   62 */   private static final Random r = new Random();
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
/*      */   private SocketConnection2 connection;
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
/*      */   private final ServerConnectionListenerClass serverConnectionListener;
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
/*      */   private boolean disconnected;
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
/*      */   private String disconnectReason;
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
/*      */   private String username;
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
/*      */   private String password;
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
/*  140 */   private String serverPassword = "";
/*      */   
/*      */   private boolean isExtraTileData;
/*      */   
/*      */   private boolean steamAuthenticateSucces = false;
/*      */   
/*  146 */   private String steamAuthenticateFailedMessage = "";
/*      */   
/*      */   private boolean loggedIn;
/*      */   
/*      */   private boolean isConnecting = false;
/*      */   private boolean reconnectingWaitingSteam = false;
/*      */   private boolean isReconnecting = false;
/*  153 */   private String reconnectSessionKey = "";
/*      */   
/*      */   private boolean steamAuthFailedCrash = false;
/*  156 */   private int retryIn = -1;
/*      */   
/*  158 */   private String loginStatus = "";
/*      */   
/*      */   private boolean isDev = false;
/*      */   
/*      */   private boolean canFly = false;
/*      */   
/*      */   private byte[] serverIp;
/*      */   
/*  166 */   private int ipPointer = 0;
/*      */ 
/*      */ 
/*      */   
/*  170 */   private final float[] last_movementData_x = new float[6];
/*      */   
/*  172 */   private final float[] last_movementData_y = new float[6];
/*      */   
/*  174 */   private final float[] last_movementData_h = new float[6];
/*      */   
/*  176 */   private final float[] last_movementData_xrot = new float[6];
/*      */   
/*  178 */   private final byte[] last_movementData_bitmap = new byte[6];
/*      */   
/*  180 */   private final byte[] last_movementDataFlags_bitmap = new byte[6];
/*  181 */   private final int[] last_movementData_layer = new int[6];
/*      */   
/*      */   private float f_last_movementData_x;
/*      */   
/*      */   private float f_last_movementData_y;
/*      */   
/*      */   private float f_last_movementData_h;
/*      */   
/*      */   private float f_last_movementData_xrot;
/*      */   
/*      */   private byte f_last_movementData_bitmap;
/*      */   
/*      */   private byte f_last_movementDataFlags_bitmap;
/*      */   
/*      */   private int f_last_movementData_layer;
/*      */   private boolean firstMovement = true;
/*  197 */   private static final Map<Long, float[]> movelog = (Map)new HashMap<>();
/*      */   
/*  199 */   private int newSeedPointer = 0;
/*      */   
/*  201 */   private long newSeed = 0L;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int MAX_ACTION_QUEUE = 10;
/*      */ 
/*      */ 
/*      */   
/*  209 */   private int nums = 0;
/*      */   
/*  211 */   private int numOne = 0;
/*      */   
/*  213 */   private int numOneOThree = 0;
/*      */   
/*  215 */   private int numThree = 0;
/*      */   
/*  217 */   private int numMinNine = 0;
/*      */   
/*  219 */   private final Map<Integer, Integer> commMap = new HashMap<>();
/*      */   
/*  221 */   private static final byte[] stringByteArray = new byte[65535];
/*      */ 
/*      */   
/*  224 */   private short bmlId = -1;
/*  225 */   private String bmlTitle = "";
/*  226 */   private int bmlWidth = 500;
/*  227 */   private int bmlHeight = 500;
/*  228 */   private float bmlX = 0.5F;
/*  229 */   private float bmlY = 0.5F;
/*      */   private boolean bmlResizeable = false;
/*      */   private boolean bmlCloseable = false;
/*  232 */   private float bmlRed = 1.0F;
/*  233 */   private float bmlGreen = 1.0F;
/*  234 */   private float bmlBlue = 1.0F;
/*  235 */   private byte bmlMaxParts = 1;
/*  236 */   private String bmlContents = "";
/*      */   
/*      */   public Timer updateReconnectSteamAuthTask;
/*      */ 
/*      */   
/*      */   private static final class SocketConnection2
/*      */     extends SocketConnection
/*      */   {
/*      */     protected SocketConnection2(String ip, int port) throws UnknownHostException, IOException {
/*  245 */       super(ip, port, false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void changeSeed(long seed) {
/*  250 */       this.decryptRandom.setSeed(this.decryptRandom.nextLong() ^ seed);
/*  251 */       changeProtocol(seed);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public SimpleServerConnectionClass(ServerConnectionListenerClass aServerConnectionListener) {
/*  257 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/*  259 */       logger.entering(CLASS_NAME, "ServerConnection", new Object[] { aServerConnectionListener });
/*      */     }
/*      */     
/*  262 */     this.serverConnectionListener = aServerConnectionListener;
/*      */   }
/*      */ 
/*      */   
/*      */   public void update() throws IOException {
/*  267 */     if (this.disconnected) {
/*  268 */       throw new IOException(this.disconnectReason);
/*      */     }
/*  270 */     if (this.steamAuthFailedCrash)
/*      */     {
/*  272 */       throw GameCrashedException.forConnectDenied(getSteamAuthenticateFailedMessage());
/*      */     }
/*      */ 
/*      */     
/*      */     try {
/*  277 */       this.connection.tick();
/*      */     }
/*  279 */     catch (IOException e) {
/*      */       
/*  281 */       disconnect(e.toString());
/*  282 */       throw e;
/*      */     }
/*  284 */     catch (IllegalArgumentException e) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  294 */       String message = "Network alignment error, reconnecting...";
/*  295 */       disconnect("Network alignment error, reconnecting...");
/*  296 */       throw new IOException("Network alignment error, reconnecting...", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void disconnect(String reason) {
/*  302 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/*  304 */       logger.entering(CLASS_NAME, "disconnect", reason);
/*      */     }
/*  306 */     if (this.connection != null) {
/*  307 */       this.connection.disconnect();
/*      */     }
/*  309 */     this.disconnectReason = reason;
/*  310 */     this.disconnected = true;
/*  311 */     this.serverConnectionListener.resetMovement();
/*  312 */     this.serverConnectionListener.stopSoundEngine();
/*      */   }
/*      */ 
/*      */   
/*      */   public void disconnectAndConnectTo(String aServerIp, int serverPort) throws IOException {
/*  317 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/*  319 */       logger.entering(CLASS_NAME, "disconnectAndConnectTo", new Object[] { aServerIp, 
/*  320 */             Integer.valueOf(serverPort) });
/*      */     }
/*  322 */     if (this.connection != null) {
/*  323 */       this.connection.disconnect();
/*      */     }
/*  325 */     this.disconnected = false;
/*  326 */     this.serverConnectionListener.resetMovement();
/*      */     
/*  328 */     this.serverConnectionListener.checkIfStartSoundEngine();
/*  329 */     this.newSeedPointer = 0;
/*  330 */     this.newSeed = 0L;
/*      */ 
/*      */     
/*      */     try {
/*  334 */       this.serverIp = InetAddress.getByName(aServerIp).getAddress();
/*      */     }
/*  336 */     catch (UnknownHostException e) {
/*      */ 
/*      */       
/*  339 */       throw GameCrashedException.forCrash("Unable to locate server", e);
/*      */     } 
/*      */     
/*  342 */     this.connection = new SocketConnection2(aServerIp, serverPort);
/*  343 */     this.connection.setMaxBlocksPerIteration(1000000);
/*  344 */     this.connection.setConnectionListener(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLoginInfo(String uname, String password, String serverPassword, boolean extraTileData) {
/*  349 */     this.username = uname;
/*  350 */     this.password = password;
/*  351 */     this.serverPassword = serverPassword;
/*  352 */     this.isExtraTileData = extraTileData;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean sendSteamAuthTicket(boolean sendAsReconnect) {
/*  357 */     if (!sendAsReconnect) {
/*      */       
/*  359 */       this.isConnecting = true;
/*      */     }
/*      */     else {
/*      */       
/*  363 */       this.reconnectingWaitingSteam = true;
/*      */     } 
/*      */     
/*  366 */     WurmClientBase.steamHandler.requestAuthTicket();
/*      */     
/*  368 */     if (WurmClientBase.steamHandler.getSteamIdAsString().isEmpty()) {
/*      */       
/*  370 */       logger.log(Level.WARNING, "Could not get steam id");
/*  371 */       return false;
/*      */     } 
/*      */     
/*  374 */     if (WurmClientBase.steamHandler.getAuthTicket() == null) {
/*      */       
/*  376 */       logger.log(Level.WARNING, "Could not Authenticate");
/*  377 */       return false;
/*      */     } 
/*      */     
/*  380 */     String steamId = WurmClientBase.steamHandler.getSteamIdAsString();
/*  381 */     long authTicket = WurmClientBase.steamHandler.getAuthTicket().getAuthTicket();
/*  382 */     byte[] ticketArray = WurmClientBase.steamHandler.getAuthTicket().getTicketArray();
/*  383 */     long tokenLen = WurmClientBase.steamHandler.getAuthTicket().getTokenLen();
/*      */     
/*  385 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  387 */     buf.put((byte)-52);
/*      */     
/*  389 */     byte[] steamIdByte = getBytesFromString(steamId);
/*  390 */     buf.put((byte)steamIdByte.length);
/*  391 */     buf.put(steamIdByte);
/*      */     
/*  393 */     buf.putLong(authTicket);
/*  394 */     buf.putInt(ticketArray.length);
/*  395 */     for (int i = 0; i < ticketArray.length; i++)
/*      */     {
/*  397 */       buf.put(ticketArray[i]);
/*      */     }
/*  399 */     buf.putLong(tokenLen);
/*      */     
/*  401 */     reallySend();
/*      */     
/*  403 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void login(String steamIdAsString) {
/*  408 */     this.firstMovement = true;
/*  409 */     this.loggedIn = false;
/*  410 */     this.isConnecting = true;
/*  411 */     this.retryIn = 0;
/*  412 */     this.ipPointer = 0;
/*      */     
/*  414 */     byte[] nameBytes = getBytesFromString(this.username);
/*  415 */     byte[] passwordBytes = getBytesFromString(this.password);
/*  416 */     byte[] serverPasswordBytes = getBytesFromString(this.serverPassword);
/*      */     
/*  418 */     ByteBuffer buf = this.connection.getBuffer();
/*  419 */     buf.put((byte)-15);
/*  420 */     buf.putInt(250990585);
/*      */     
/*  422 */     buf.put((byte)nameBytes.length);
/*  423 */     buf.put(nameBytes);
/*      */     
/*  425 */     buf.put((byte)passwordBytes.length);
/*  426 */     buf.put(passwordBytes);
/*      */     
/*  428 */     buf.put((byte)serverPasswordBytes.length);
/*  429 */     buf.put(serverPasswordBytes);
/*      */     
/*  431 */     byte[] steamIdBytes = getBytesFromString(steamIdAsString);
/*  432 */     buf.put((byte)steamIdBytes.length);
/*  433 */     buf.put(steamIdBytes);
/*      */     
/*  435 */     buf.put((byte)(this.isExtraTileData ? 1 : 0));
/*      */     
/*  437 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isConnecting() {
/*  442 */     return this.isConnecting;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean GetSteamAuthenticateSucces() {
/*  447 */     return this.steamAuthenticateSucces;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getSteamAuthenticateFailedMessage() {
/*  452 */     return this.steamAuthenticateFailedMessage;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isLoggedIn() {
/*  457 */     return (!this.isConnecting && this.loggedIn);
/*      */   }
/*      */ 
/*      */   
/*      */   public String getLoginStatus() {
/*  462 */     return this.loginStatus;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getRetryIn() {
/*  470 */     return this.retryIn;
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendmessage5(String title, String message) {
/*  475 */     byte[] titleBytes = getBytesFromString(title);
/*  476 */     byte[] messageBytes = getBytesFromString(message);
/*      */     
/*  478 */     ByteBuffer buf = this.connection.getBuffer();
/*  479 */     buf.put((byte)99);
/*  480 */     buf.put((byte)messageBytes.length);
/*  481 */     buf.put(messageBytes);
/*  482 */     buf.put((byte)titleBytes.length);
/*  483 */     buf.put(titleBytes);
/*      */     
/*  485 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void reconn(String lServerIp, int serverPort, String sessionKey, String steamIdAsString) {
/*  491 */     WurmClientBase.steamHandler.cancelAuthTicket();
/*      */ 
/*      */     
/*      */     try {
/*  495 */       disconnectAndConnectTo(lServerIp, serverPort);
/*      */     }
/*  497 */     catch (IOException e) {
/*      */       
/*  499 */       e.printStackTrace();
/*  500 */       disconnect("Failed to connect to the new game server");
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  506 */     this.isReconnecting = true;
/*  507 */     this.reconnectSessionKey = sessionKey;
/*      */ 
/*      */     
/*  510 */     sendSteamAuthTicket(true);
/*      */ 
/*      */     
/*  513 */     this.updateReconnectSteamAuthTask = new Timer("Update Steam");
/*  514 */     this.updateReconnectSteamAuthTask.scheduleAtFixedRate(new UpdateSteamAuthTask(), 16L, 16L);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean checkAuthenticationShouldReconnect() {
/*  519 */     if (this.isReconnecting)
/*      */     {
/*  521 */       if (!this.reconnectingWaitingSteam) {
/*      */         
/*  523 */         this.isReconnecting = false;
/*      */ 
/*      */         
/*  526 */         if (!GetSteamAuthenticateSucces()) {
/*      */           
/*  528 */           this.steamAuthFailedCrash = true;
/*  529 */           return true;
/*      */         } 
/*      */ 
/*      */         
/*  533 */         sendReconn(this.reconnectSessionKey, WurmClientBase.steamHandler.getSteamIdAsString());
/*      */ 
/*      */         
/*  536 */         this.reconnectSessionKey = "";
/*  537 */         return true;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  542 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   class UpdateSteamAuthTask
/*      */     extends TimerTask
/*      */   {
/*      */     public void run() {
/*  554 */       if (SimpleServerConnectionClass.this.checkAuthenticationShouldReconnect())
/*      */       {
/*  556 */         cancel();
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendReconn(String sessionKey, String steamIdAsString) {
/*  563 */     this.firstMovement = true;
/*  564 */     this.ipPointer = 0;
/*      */     
/*  566 */     byte[] nameBytes = getBytesFromString(this.username);
/*  567 */     byte[] sessionKeyBytes = getBytesFromString(sessionKey);
/*  568 */     byte[] serverPasswordBytes = getBytesFromString(this.serverPassword);
/*      */     
/*  570 */     ByteBuffer buf = this.connection.getBuffer();
/*  571 */     buf.put((byte)23);
/*      */     
/*  573 */     buf.putInt(250990585);
/*  574 */     buf.put((byte)nameBytes.length);
/*  575 */     buf.put(nameBytes);
/*      */     
/*  577 */     buf.put((byte)sessionKeyBytes.length);
/*  578 */     buf.put(sessionKeyBytes);
/*      */     
/*  580 */     buf.put((byte)serverPasswordBytes.length);
/*  581 */     buf.put(serverPasswordBytes);
/*      */     
/*  583 */     byte[] steamIdBytes = getBytesFromString(steamIdAsString);
/*  584 */     buf.put((byte)steamIdBytes.length);
/*  585 */     buf.put(steamIdBytes);
/*      */     
/*  587 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean isSameAsLast(float movementData_x, float movementData_y, float movementData_h, float movementData_xrot, byte movementData_bitmap, int movementData_layer) {
/*      */     try {
/*  595 */       if (this.firstMovement) {
/*      */         
/*  597 */         this.firstMovement = false;
/*  598 */         return false;
/*      */       } 
/*      */ 
/*      */       
/*  602 */       if (movementData_x != this.f_last_movementData_x)
/*  603 */         return false; 
/*  604 */       if (movementData_y != this.f_last_movementData_y)
/*  605 */         return false; 
/*  606 */       if (movementData_h != this.f_last_movementData_h)
/*  607 */         return false; 
/*  608 */       if (movementData_xrot != this.f_last_movementData_xrot)
/*  609 */         return false; 
/*  610 */       if (movementData_bitmap != this.f_last_movementData_bitmap)
/*  611 */         return false; 
/*  612 */       if (movementData_layer != this.f_last_movementData_layer) {
/*  613 */         return false;
/*      */       }
/*      */       
/*  616 */       return true;
/*      */     }
/*      */     finally {
/*      */       
/*  620 */       this.f_last_movementData_x = movementData_x;
/*  621 */       this.f_last_movementData_y = movementData_y;
/*  622 */       this.f_last_movementData_h = movementData_h;
/*  623 */       this.f_last_movementData_xrot = movementData_xrot;
/*  624 */       this.f_last_movementData_bitmap = movementData_bitmap;
/*  625 */       this.f_last_movementData_layer = movementData_layer;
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
/*      */   private boolean isSameAsLast(float movementData_x, float movementData_y, float movementData_h, float movementData_xrot, byte movementData_bitmap, int movementData_layer, byte movementDataFlags_bitmap) {
/*      */     try {
/*  645 */       if (this.firstMovement) {
/*      */         
/*  647 */         this.firstMovement = false;
/*  648 */         return false;
/*      */       } 
/*      */ 
/*      */       
/*  652 */       if (movementData_x != this.f_last_movementData_x)
/*  653 */         return false; 
/*  654 */       if (movementData_y != this.f_last_movementData_y)
/*  655 */         return false; 
/*  656 */       if (movementData_h != this.f_last_movementData_h)
/*  657 */         return false; 
/*  658 */       if (movementData_xrot != this.f_last_movementData_xrot)
/*  659 */         return false; 
/*  660 */       if (movementData_bitmap != this.f_last_movementData_bitmap)
/*  661 */         return false; 
/*  662 */       if (movementData_layer != this.f_last_movementData_layer)
/*  663 */         return false; 
/*  664 */       if (movementDataFlags_bitmap != this.f_last_movementDataFlags_bitmap) {
/*  665 */         return false;
/*      */       }
/*      */       
/*  668 */       return true;
/*      */     }
/*      */     finally {
/*      */       
/*  672 */       this.f_last_movementData_x = movementData_x;
/*  673 */       this.f_last_movementData_y = movementData_y;
/*  674 */       this.f_last_movementData_h = movementData_h;
/*  675 */       this.f_last_movementData_xrot = movementData_xrot;
/*  676 */       this.f_last_movementData_bitmap = movementData_bitmap;
/*  677 */       this.f_last_movementData_layer = movementData_layer;
/*  678 */       this.f_last_movementDataFlags_bitmap = movementDataFlags_bitmap;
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
/*      */   public void moveToMod(float movementData_x, float movementData_y, float movementData_h, float movementData_xrot, byte movementData_bitmap, byte movementData_flags, int movementData_layer, long bridgeIdMovementDatas, int offsetMovementDatas, boolean speedChange) {
/*  696 */     if (!speedChange && isSameAsLast(movementData_x, movementData_y, movementData_h, movementData_xrot, movementData_bitmap, movementData_layer, movementData_flags)) {
/*      */ 
/*      */       
/*  699 */       if (movementData_bitmap > 0) {
/*      */         
/*  701 */         ByteBuffer buf = this.connection.getBuffer();
/*  702 */         buf.put((byte)9);
/*  703 */         reallySend();
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/*      */     } else {
/*  709 */       ByteBuffer buf = this.connection.getBuffer();
/*  710 */       buf.put((byte)-29);
/*      */ 
/*      */ 
/*      */       
/*  714 */       buf.putFloat(movementData_x);
/*      */       
/*  716 */       buf.putFloat(movementData_y);
/*  717 */       buf.putFloat(movementData_h);
/*  718 */       buf.putFloat(movementData_xrot);
/*  719 */       if (isDev()) {
/*  720 */         movelog.put(Long.valueOf(System.currentTimeMillis()), new float[] { movementData_x, movementData_y });
/*      */       }
/*      */ 
/*      */       
/*  724 */       if ((this.serverIp[this.ipPointer >> 3] & 1 << (this.ipPointer & 0x7)) != 0)
/*      */       {
/*  726 */         movementData_bitmap = (byte)(movementData_bitmap | 0x10);
/*      */       }
/*  728 */       if (++this.ipPointer >= 32)
/*      */       {
/*  730 */         this.ipPointer = 0;
/*      */       }
/*  732 */       buf.put(movementData_bitmap);
/*  733 */       buf.put((byte)movementData_layer);
/*  734 */       buf.put(movementData_flags);
/*      */       
/*  736 */       if ((movementData_flags & 0x2) != 0)
/*      */       {
/*  738 */         buf.putLong(bridgeIdMovementDatas);
/*      */       }
/*  740 */       if ((movementData_flags & 0x8) != 0)
/*      */       {
/*  742 */         buf.putInt(offsetMovementDatas);
/*      */       }
/*      */       
/*  745 */       reallySend();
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
/*      */   public void moveTo(float movementData_x, float movementData_y, float movementData_h, float movementData_xrot, byte movementData_bitmap, int movementData_layer, boolean speedChange, float dampen, float fallMod) {
/*  763 */     boolean send = false;
/*      */     
/*  765 */     if (!speedChange && isSameAsLast(movementData_x, movementData_y, movementData_h, movementData_xrot, movementData_bitmap, movementData_layer)) {
/*      */ 
/*      */       
/*  768 */       if (movementData_bitmap > 0 || speedChange) {
/*      */         
/*  770 */         ByteBuffer buf = this.connection.getBuffer();
/*  771 */         buf.put((byte)9);
/*  772 */         reallySend();
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/*      */     } else {
/*  778 */       ByteBuffer buf = this.connection.getBuffer();
/*  779 */       buf.put((byte)36);
/*  780 */       this.commnums++;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  785 */       buf.putFloat(movementData_x);
/*      */       
/*  787 */       buf.putFloat(movementData_y);
/*  788 */       buf.putFloat(movementData_h);
/*  789 */       buf.putFloat(movementData_xrot);
/*  790 */       if (isDev()) {
/*  791 */         movelog.put(Long.valueOf(System.currentTimeMillis()), new float[] { movementData_x, movementData_y });
/*      */       }
/*      */ 
/*      */       
/*  795 */       if ((this.serverIp[this.ipPointer >> 3] & 1 << (this.ipPointer & 0x7)) != 0)
/*      */       {
/*  797 */         movementData_bitmap = (byte)(movementData_bitmap | 0x10);
/*      */       }
/*  799 */       if (++this.ipPointer >= 32)
/*      */       {
/*  801 */         this.ipPointer = 0;
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  807 */       buf.put(movementData_bitmap);
/*  808 */       buf.put((byte)movementData_layer);
/*      */       
/*  810 */       reallySend();
/*  811 */       if (this.commnums > 980 && r.nextInt(5000) == 0)
/*      */       {
/*  813 */         send = true;
/*      */       }
/*      */     } 
/*      */     
/*  817 */     if (send) {
/*      */       
/*  819 */       ByteBuffer buf2 = this.connection.getBuffer();
/*  820 */       buf2.put((byte)62);
/*  821 */       buf2.put((byte)5);
/*  822 */       buf2.put((byte)r.nextInt(20));
/*  823 */       buf2.putFloat(movementData_x);
/*  824 */       buf2.putFloat(movementData_y);
/*  825 */       buf2.putFloat(movementData_h);
/*  826 */       buf2.putFloat(dampen);
/*  827 */       buf2.putFloat(fallMod);
/*  828 */       this.commnums = 0;
/*  829 */       reallySend();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void requestActions(byte requestId, long source, long target) {
/*  835 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  837 */     buf.put((byte)126);
/*  838 */     buf.put(requestId);
/*  839 */     buf.putLong(target);
/*  840 */     buf.putLong(source);
/*      */     
/*  842 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void requestSelectionBarActions(byte requestId, long source, long target) {
/*  847 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  849 */     buf.put((byte)-23);
/*  850 */     buf.put(requestId);
/*  851 */     buf.putLong(target);
/*  852 */     buf.putLong(source);
/*      */     
/*  854 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendAction(long source, long[] targets, PlayerAction action) {
/*  859 */     Stats.actions.add(1);
/*      */     
/*  861 */     int length = targets.length;
/*  862 */     if (!action.isAtomic() && length > 10)
/*      */     {
/*  864 */       length = 10;
/*      */     }
/*      */     
/*  867 */     ByteBuffer buf = this.connection.getBuffer();
/*  868 */     buf.put((byte)97);
/*  869 */     buf.putShort((short)length);
/*  870 */     buf.putLong(source);
/*  871 */     for (int i = 0; i < length; i++)
/*      */     {
/*  873 */       buf.putLong(targets[i]);
/*      */     }
/*  875 */     buf.putShort(action.getId());
/*      */     
/*  877 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendSingleAction(long source, long target, PlayerAction action) {
/*  882 */     Stats.actions.add(1);
/*      */     
/*  884 */     ByteBuffer buf = this.connection.getBuffer();
/*  885 */     buf.put((byte)97);
/*  886 */     buf.putShort((short)1);
/*  887 */     buf.putLong(source);
/*  888 */     buf.putLong(target);
/*  889 */     buf.putShort(action.getId());
/*      */     
/*  891 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendToggleSwitchD(int toggle, int requestedValue) {
/*  896 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  898 */     buf.put((byte)62);
/*  899 */     buf.put((byte)toggle);
/*  900 */     buf.put((byte)requestedValue);
/*      */     
/*  902 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendMoveSomeItems(long targetId, long[] sourceIds) {
/*  907 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  909 */     buf.put((byte)43);
/*  910 */     buf.putShort((short)sourceIds.length);
/*  911 */     for (int i = 0; i < sourceIds.length; i++)
/*      */     {
/*  913 */       buf.putLong(sourceIds[i]);
/*      */     }
/*  915 */     buf.putLong(targetId);
/*      */     
/*  917 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendEquipSomeItems(long[] sourceIds) {
/*  922 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  924 */     buf.put((byte)-32);
/*  925 */     buf.putShort((short)sourceIds.length);
/*  926 */     for (int i = 0; i < sourceIds.length; i++)
/*      */     {
/*  928 */       buf.putLong(sourceIds[i]);
/*      */     }
/*  930 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRecruitmentAdMessage(String description) {
/*  935 */     ByteBuffer buf = this.connection.getBuffer();
/*  936 */     buf.put((byte)-42);
/*  937 */     buf.put((byte)0);
/*  938 */     byte[] descBytes = getBytesFromString(description);
/*  939 */     buf.putShort((short)descBytes.length);
/*  940 */     buf.put(descBytes);
/*  941 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendTogglePlonkDisable() {
/*  946 */     ByteBuffer buf = this.connection.getBuffer();
/*  947 */     buf.put((byte)-49);
/*  948 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendBmlResponse(Map<String, String> values, String buttonPressed) {
/*  953 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  955 */     buf.put((byte)106);
/*  956 */     buf.put((byte)1);
/*  957 */     byte[] buttonBytes = getBytesFromString(buttonPressed);
/*      */     
/*  959 */     buf.put((byte)buttonBytes.length);
/*  960 */     buf.put(buttonBytes);
/*      */     
/*  962 */     buf.putShort((short)values.size());
/*  963 */     for (Iterator<String> it = values.keySet().iterator(); it.hasNext(); ) {
/*      */       
/*  965 */       String key = it.next();
/*  966 */       String value = values.get(key);
/*      */       
/*  968 */       byte[] keyBytes = getBytesFromString(key);
/*  969 */       byte[] valueBytes = getBytesFromString(value);
/*      */       
/*  971 */       buf.put((byte)keyBytes.length);
/*  972 */       buf.put(keyBytes);
/*      */       
/*  974 */       buf.putShort((short)valueBytes.length);
/*  975 */       buf.put(valueBytes);
/*      */     } 
/*      */     
/*  978 */     reallySend();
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
/*      */   public void sendTeleportOkNew(int teleportNumber) {
/*  992 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/*  994 */     buf.put((byte)51);
/*  995 */     buf.putInt(teleportNumber);
/*  996 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendInventoryWindowClosed(long id) {
/* 1001 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1003 */     buf.put((byte)120);
/* 1004 */     buf.putLong(id);
/*      */     
/* 1006 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendTradeAgree(boolean agree, int id) {
/* 1011 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1013 */     buf.put((byte)42);
/* 1014 */     buf.put((byte)(agree ? 1 : 0));
/*      */     
/* 1016 */     buf.putInt(id);
/*      */     
/* 1018 */     reallySend();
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
/*      */   public void sendGroundOffsetChanged(int newGroundOffset, boolean immediately) {
/* 1033 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1035 */     buf.put((byte)94);
/* 1036 */     buf.putInt(newGroundOffset);
/* 1037 */     buf.put(immediately ? 1 : 0);
/* 1038 */     reallySend();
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
/*      */   public void sendMovechanges(boolean mountSpeedChanged, short mountSpeed, boolean windImpactChanged, byte windImpact, boolean moveSpeedChanged, float moveSpeed, boolean weatherReceived, boolean climbChanged, boolean isClimbing) {
/* 1073 */     ByteBuffer bb = this.connection.getBuffer();
/* 1074 */     bb.put((byte)32);
/* 1075 */     bb.put(mountSpeedChanged ? 1 : 0);
/* 1076 */     bb.putShort(mountSpeed);
/* 1077 */     bb.put(windImpactChanged ? 1 : 0);
/* 1078 */     bb.put(windImpact);
/* 1079 */     bb.put(moveSpeedChanged ? 1 : 0);
/* 1080 */     bb.putFloat(moveSpeed);
/* 1081 */     bb.put(weatherReceived ? 1 : 0);
/* 1082 */     bb.put(climbChanged ? 1 : 0);
/* 1083 */     bb.put(isClimbing ? 1 : 0);
/* 1084 */     reallySend();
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
/*      */   public void sendTradeWindowClosed() {
/* 1097 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1099 */     buf.put((byte)121);
/*      */     
/* 1101 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendOpenInventory(long inventoryWindowId, long parentId) {
/* 1106 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1108 */     buf.put((byte)29);
/* 1109 */     buf.putLong(inventoryWindowId);
/* 1110 */     buf.putLong(parentId);
/*      */     
/* 1112 */     reallySend();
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
/*      */   public void sendNewTicket(byte category, String message) {
/* 1126 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 1128 */     buf.put((byte)-34);
/* 1129 */     buf.put(category);
/* 1130 */     byte[] buttonBytes = getBytesFromString(message);
/* 1131 */     buf.put((byte)buttonBytes.length);
/* 1132 */     buf.put(buttonBytes);
/*      */     
/* 1134 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendAddAnnotation(byte type, String name, String serverName, int x, int y, byte iconId) {
/* 1139 */     ByteBuffer buf = this.connection.getBuffer();
/* 1140 */     buf.put((byte)-43);
/* 1141 */     buf.put((byte)0);
/* 1142 */     buf.put(type);
/*      */     
/* 1144 */     byte[] nameBytes = getBytesFromString(name);
/* 1145 */     buf.putShort((short)nameBytes.length);
/* 1146 */     buf.put(nameBytes);
/*      */     
/* 1148 */     byte[] serverNameBytes = getBytesFromString(serverName);
/* 1149 */     buf.putShort((short)serverNameBytes.length);
/* 1150 */     buf.put(serverNameBytes);
/*      */     
/* 1152 */     buf.putInt(x);
/* 1153 */     buf.putInt(y);
/* 1154 */     buf.put(iconId);
/*      */     
/* 1156 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRemoveAnnotation(long id, byte type) {
/* 1161 */     ByteBuffer buf = this.connection.getBuffer();
/* 1162 */     buf.put((byte)-43);
/*      */     
/* 1164 */     buf.put((byte)1);
/* 1165 */     buf.putLong(id);
/* 1166 */     buf.put(type);
/*      */     
/* 1168 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRequestMapPermissions() {
/* 1173 */     ByteBuffer buf = this.connection.getBuffer();
/* 1174 */     buf.put((byte)-43);
/*      */     
/* 1176 */     buf.put((byte)2);
/*      */     
/* 1178 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRequestCreateItemList(long source, long target) {
/* 1183 */     ByteBuffer buf = this.connection.getBuffer();
/* 1184 */     buf.put((byte)-46);
/* 1185 */     buf.put((byte)0);
/*      */     
/* 1187 */     buf.putLong(source);
/* 1188 */     buf.putLong(target);
/*      */     
/* 1190 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRequestFullCreateItemList() {
/* 1195 */     ByteBuffer buf = this.connection.getBuffer();
/* 1196 */     buf.put((byte)-46);
/* 1197 */     buf.put((byte)3);
/*      */     
/* 1199 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRequestFullRecipeList() {
/* 1204 */     ByteBuffer buf = this.connection.getBuffer();
/* 1205 */     buf.put((byte)-55);
/* 1206 */     buf.put((byte)0);
/*      */     
/* 1208 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRequestForRecipe(short recipeId) {
/* 1213 */     ByteBuffer buf = this.connection.getBuffer();
/* 1214 */     buf.put((byte)-55);
/* 1215 */     buf.put((byte)1);
/* 1216 */     buf.putShort(recipeId);
/*      */     
/* 1218 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRecipeFavourite(short recipeId, boolean isFavourite) {
/* 1223 */     ByteBuffer buf = this.connection.getBuffer();
/* 1224 */     buf.put((byte)-55);
/* 1225 */     buf.put((byte)2);
/* 1226 */     buf.putShort(recipeId);
/* 1227 */     buf.put((byte)(isFavourite ? 1 : 0));
/*      */     
/* 1229 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRecipeNotes(short recipeId, String notes) {
/* 1234 */     ByteBuffer buf = this.connection.getBuffer();
/* 1235 */     buf.put((byte)-55);
/* 1236 */     buf.put((byte)3);
/* 1237 */     buf.putShort(recipeId);
/* 1238 */     byte[] notesBytes = getBytesFromString(notes);
/* 1239 */     buf.put((byte)notesBytes.length);
/* 1240 */     buf.put(notesBytes);
/*      */     
/* 1242 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendRemoveRecipe(short recipeId) {
/* 1247 */     ByteBuffer buf = this.connection.getBuffer();
/* 1248 */     buf.put((byte)-55);
/* 1249 */     buf.put((byte)5);
/* 1250 */     buf.putShort(recipeId);
/*      */     
/* 1252 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendMarkRecipe(short recipeId) {
/* 1257 */     ByteBuffer buf = this.connection.getBuffer();
/* 1258 */     buf.put((byte)-55);
/* 1259 */     buf.put((byte)4);
/* 1260 */     buf.putShort(recipeId);
/*      */     
/* 1262 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendServerPortal(int id) {
/* 1267 */     ByteBuffer buf = this.connection.getBuffer();
/* 1268 */     buf.put((byte)-20);
/* 1269 */     buf.putInt(id);
/*      */     
/* 1271 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendNewBridgeId(long newBridgeId) {
/* 1276 */     ByteBuffer buf = this.connection.getBuffer();
/* 1277 */     buf.put((byte)-21);
/* 1278 */     buf.putLong(newBridgeId);
/* 1279 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendLeaveBridge() {
/* 1284 */     ByteBuffer buf = this.connection.getBuffer();
/* 1285 */     buf.put((byte)-21);
/* 1286 */     buf.putLong(-10L);
/* 1287 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendPermissionsAddedManually(String playerName) {
/* 1292 */     ByteBuffer buf = this.connection.getBuffer();
/* 1293 */     buf.put((byte)-26);
/* 1294 */     buf.put((byte)1);
/*      */     
/* 1296 */     byte[] playerNameBytes = getBytesFromString(playerName);
/* 1297 */     buf.put((byte)playerNameBytes.length);
/* 1298 */     buf.put(playerNameBytes);
/*      */     
/* 1300 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendPermissionsApplyChanges(int qId, String objectName, String ownerName, boolean allowManage, long[] pids, boolean[][] allowed) {
/* 1307 */     ByteBuffer buf = this.connection.getBuffer();
/* 1308 */     buf.put((byte)-26);
/* 1309 */     buf.put((byte)2);
/* 1310 */     buf.putInt(qId);
/*      */     
/* 1312 */     byte[] objectNameBytes = getBytesFromString(objectName);
/* 1313 */     buf.put((byte)objectNameBytes.length);
/* 1314 */     buf.put(objectNameBytes);
/*      */     
/* 1316 */     byte[] ownerNameBytes = getBytesFromString(ownerName);
/* 1317 */     buf.put((byte)ownerNameBytes.length);
/* 1318 */     buf.put(ownerNameBytes);
/*      */     
/* 1320 */     buf.put(allowManage ? 1 : 0);
/*      */ 
/*      */     
/* 1323 */     int plen = pids.length;
/* 1324 */     buf.putShort((short)plen);
/* 1325 */     if (plen > 0) {
/*      */       
/* 1327 */       int cols = (allowed[0]).length;
/* 1328 */       buf.put((byte)cols);
/* 1329 */       for (int i = 0; i < plen; i++) {
/*      */         
/* 1331 */         buf.putLong(pids[i]);
/* 1332 */         for (int j = 0; j < cols; j++)
/*      */         {
/* 1334 */           buf.put(allowed[i][j] ? 1 : 0);
/*      */         }
/*      */       } 
/*      */     } 
/* 1338 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendPermissionsBack(int qId) {
/* 1343 */     ByteBuffer buf = this.connection.getBuffer();
/* 1344 */     buf.put((byte)-26);
/* 1345 */     buf.put((byte)3);
/* 1346 */     buf.putInt(qId);
/*      */     
/* 1348 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallySend() {
/*      */     try {
/* 1355 */       this.connection.flush();
/*      */     }
/* 1357 */     catch (IOException e) {
/*      */       
/* 1359 */       disconnect(e.toString());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void debugCommunication(int cmd) {
/* 1366 */     this.nums++;
/* 1367 */     Integer found = this.commMap.get(Integer.valueOf(cmd));
/* 1368 */     if (found == null) {
/* 1369 */       found = Integer.valueOf(1);
/*      */     } else {
/* 1371 */       found = Integer.valueOf(found.intValue() + 1);
/* 1372 */     }  this.commMap.put(Integer.valueOf(cmd), found);
/* 1373 */     if (found.intValue() % 100 == 0)
/* 1374 */       System.out.println("Received " + cmd + ". Total received=" + this.nums + ", " + this.numOne + ", " + this.numOneOThree + ", " + this.numThree + ", " + this.numMinNine + " Latest=" + cmd + " (" + found
/* 1375 */           .intValue() + ")");  } public void reallyHandle(int num, ByteBuffer bb) { long inventoryWindowId, wurmId; byte subCommand; long id, bridgeId; byte subtype; float ql; long parentId; String name; float nr; short type; byte temps;
/*      */     float damage, ng;
/*      */     String desc, str1;
/*      */     int rawWeight;
/*      */     float nb, weight;
/*      */     short impIcon;
/* 1381 */     byte cmd = bb.get();
/*      */     
/* 1383 */     switch (cmd) {
/*      */ 
/*      */       
/*      */       case 36:
/* 1387 */         reallyHandleCmdMoveCreature(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 99:
/* 1392 */         reallyHandleCmdMessage(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 45:
/* 1397 */         reallyHandleCmdMessageMulticolored(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 76:
/* 1402 */         reallyHandleCmdAddToInventory(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -10:
/* 1407 */         reallyHandleCmdRemoveFromInventory(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 68:
/* 1412 */         reallyHandleCmdUpdateInventory(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case -7:
/* 1421 */         inventoryWindowId = bb.getLong();
/* 1422 */         id = bb.getLong();
/* 1423 */         subtype = bb.get();
/*      */ 
/*      */ 
/*      */         
/* 1427 */         switch (subtype) {
/*      */ 
/*      */           
/*      */           case 1:
/* 1431 */             ql = bb.getFloat();
/* 1432 */             damage = bb.getFloat();
/* 1433 */             rawWeight = bb.getInt();
/* 1434 */             weight = rawWeight * 0.001F;
/* 1435 */             impIcon = bb.getShort();
/*      */             
/* 1437 */             this.serverConnectionListener.updateInventoryItemData(inventoryWindowId, id, ql, damage, weight, impIcon);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 2:
/* 1442 */             parentId = bb.getLong();
/*      */             
/* 1444 */             this.serverConnectionListener.updateInventoryItemParent(inventoryWindowId, id, parentId);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 3:
/* 1449 */             name = readStringByteLength(bb);
/*      */             
/* 1451 */             this.serverConnectionListener.updateInventoryItemCustomName(inventoryWindowId, id, name);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 4:
/* 1456 */             nr = (bb.get() & 0xFF) / 255.0F;
/* 1457 */             ng = (bb.get() & 0xFF) / 255.0F;
/* 1458 */             nb = (bb.get() & 0xFF) / 255.0F;
/*      */             
/* 1460 */             this.serverConnectionListener.updateInventoryItemColor(inventoryWindowId, id, nr, ng, nb);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 5:
/* 1465 */             type = bb.getShort();
/* 1466 */             desc = readStringByteLength(bb);
/*      */             
/* 1468 */             this.serverConnectionListener.updateInventoryItemType(inventoryWindowId, id, type, desc);
/*      */             break;
/*      */ 
/*      */ 
/*      */           
/*      */           case 6:
/*      */             break;
/*      */ 
/*      */           
/*      */           case 7:
/* 1478 */             temps = bb.get();
/* 1479 */             str1 = readStringShortLength(bb);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1486 */             if (!str1.isEmpty())
/*      */             {
/* 1488 */               this.serverConnectionListener.updateInventoryItemName(inventoryWindowId, id, str1);
/*      */             }
/*      */             
/* 1491 */             this.serverConnectionListener.updateInventoryItemTemperature(inventoryWindowId, id, temps);
/*      */             break;
/*      */         } 
/*      */ 
/*      */         
/* 1496 */         if (Options.USE_DEV_DEBUG)
/*      */         {
/* 1498 */           System.out.println("Unknown inventory update subtype " + subtype + " for win=" + inventoryWindowId + " and item=" + id);
/*      */         }
/*      */         return;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case -21:
/* 1509 */         wurmId = bb.getLong();
/* 1510 */         bridgeId = bb.getLong();
/* 1511 */         this.serverConnectionListener.setBridgeId(wurmId, bridgeId);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 50:
/* 1516 */         reallyHandleCmdFocusLevelChanged(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 108:
/* 1521 */         reallyHandleCmdAddCreature(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 72:
/* 1526 */         reallyHandleCmdMoveCreatureAndSetZ(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 14:
/* 1531 */         reallyHandleCmdDeleteCreature(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 103:
/* 1536 */         reallyHandleCmdTilestripFar(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 73:
/* 1541 */         reallyHandleCmdTilestrip(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 70:
/* 1547 */         reallyHandleCmdTilestripNear(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 102:
/* 1552 */         reallyHandleCmdTilestripCave(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -23:
/* 1557 */         subCommand = bb.get();
/* 1558 */         if (subCommand == 0) {
/*      */           
/* 1560 */           byte requestId = bb.get();
/* 1561 */           int actionCount = bb.get() & 0xFF;
/*      */           
/* 1563 */           List<PlayerAction> actionList = new ArrayList<>();
/*      */           
/* 1565 */           for (int i = 0; i < actionCount; i++) {
/*      */             
/* 1567 */             short s = bb.getShort();
/* 1568 */             boolean instant = (bb.get() != 0);
/* 1569 */             actionList.add(new PlayerAction(s, 65535, "", instant));
/*      */           } 
/* 1571 */           this.serverConnectionListener.addAvailableSelectionBarActions(requestId, actionList); break;
/*      */         } 
/* 1573 */         if (subCommand == 2) {
/*      */           
/* 1575 */           long l = bb.getLong();
/* 1576 */           this.serverConnectionListener.setSelectedItemForKeeping(l); break;
/*      */         } 
/* 1578 */         if (subCommand == 1) {
/*      */           
/* 1580 */           long l = bb.getLong();
/* 1581 */           this.serverConnectionListener.updateSelectionbarActions(l);
/*      */         } 
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 20:
/* 1588 */         reallyHandleCmdAvailableActions(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -9:
/* 1593 */         reallyHandleCmdAddItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 75:
/* 1598 */         receiveItemOrCorpse(bb.getLong(), bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 10:
/* 1603 */         reallyHandleCmdRemoveItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 44:
/* 1608 */         reallyHandleCmdRenameItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -48:
/* 1613 */         reallyHandleCmdChangeModelName(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 80:
/* 1618 */         reallyHandleCmdWound();
/*      */         break;
/*      */ 
/*      */       
/*      */       case 124:
/* 1623 */         reallyHandleCmdSetSkill(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 66:
/* 1628 */         reallyHandleCmdUpdateSkill(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -12:
/* 1633 */         reallyHandleCmdActionString(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 64:
/* 1638 */         reallyHandleCmdAddEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 95:
/* 1643 */         reallyHandleCmdAdvancedEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 19:
/* 1648 */         reallyHandleCmdSetItemState(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 37:
/* 1653 */         reallyHandleCmdRemoveEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 90:
/* 1658 */         reallyHandleCmdStatusStamina(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 61:
/* 1663 */         reallyHandleCmdStatusHunger(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 105:
/* 1668 */         reallyHandleCmdStatusThirst(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 5:
/* 1673 */         reallyHandleCmdStatusWeight(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 32:
/* 1678 */         reallyHandleCmdSpeedModifier(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 87:
/* 1683 */         reallyHandleCmdTimeLeft(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 112:
/* 1688 */         reallyHandleCmdAddStructure(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 48:
/* 1693 */         reallyHandleCmdRemoveStructure(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 96:
/* 1698 */         reallyHandleCmdBuildMark(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 49:
/* 1703 */         reallyHandleCmdAddWall(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 122:
/* 1708 */         reallyHandleCmdOpenWall(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 127:
/* 1713 */         reallyHandleCmdCloseWall(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 54:
/* 1718 */         reallyHandleCmdRemoveWall(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 125:
/* 1723 */         reallyHandleCmdSetPassable(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 107:
/* 1728 */         reallyHandleCmdServerTime(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 82:
/* 1733 */         reallyHandleCmdAddFloor(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 77:
/* 1738 */         reallyHandleCmdRemoveFloor(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case -11:
/* 1749 */         reallyHandleCmd(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 47:
/* 1754 */         reallyHandleCmdRename(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 98:
/* 1759 */         reallyHandleCmdFightMoveOptions(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -14:
/* 1764 */         reallyHandleCmdFightStatus(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -17:
/* 1769 */         reallyHandleCmdSpecialMove(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -37:
/* 1774 */         reallyHandleCmdUpdatePlayerKingdom(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 25:
/* 1779 */         reallyHandleCmdSetTarget(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 53:
/* 1784 */         reallyHandleCmdHasTarget(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 11:
/* 1789 */         reallyHandleCmdSetCreatureDamage(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 51:
/* 1794 */         reallyHandleCmdTeleport(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 116:
/* 1799 */         reallyHandleCmdOpenInventoryWindow(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 58:
/* 1804 */         reallyHandleCmdOpenInventoryContainer(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 120:
/* 1809 */         reallyHandleCmdCloseInventoryWindow(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -44:
/* 1814 */         reallyHandleCmdOpenWindowType(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 119:
/* 1819 */         reallyHandleCmdOpenTradeWindow(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 121:
/* 1824 */         reallyHandleCmdCloseTradeWIndow();
/*      */         break;
/*      */ 
/*      */       
/*      */       case 42:
/* 1829 */         reallyHandleCmdSetTradeAgree(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 91:
/* 1834 */         reallyHandleCmdTradeChanged(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 12:
/* 1839 */         reallyHandleCmdAddFence(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 13:
/* 1844 */         reallyHandleCmdRemoveFence(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 83:
/* 1849 */         reallyHandleCmdOpenFence(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -58:
/* 1854 */         reallyHandleCmdAddMineDoor(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -59:
/* 1859 */         reallyHandleCmdRemoveMineDoor(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -60:
/* 1864 */         reallyHandleCmdOpenMineDoor(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -61:
/* 1869 */         reallyHandleCmdCloseMineDoor(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 86:
/* 1874 */         reallyHandleCmdPlaySound(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 115:
/* 1879 */         reallyHandleCmdPlayMusic(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -18:
/* 1884 */         reallyHandleCmdStatusString(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -13:
/* 1889 */         reallyHandleCmdJoinGroup(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 114:
/* 1894 */         reallyHandleCmdPartGroup(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 6:
/* 1899 */         reallyHandleCmdSetCreatureAttitude(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 40:
/* 1904 */         reallyHandleCmdSendAllKingdom(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 39:
/* 1909 */         reallyHandleCmdSendNewKingdom(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -20:
/* 1914 */         reallyHandleCmdServerPortal();
/*      */         break;
/*      */ 
/*      */       
/*      */       case -45:
/* 1919 */         reallyHandleCmdSendMapInfo(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -43:
/* 1924 */         reallyHandleCmdMapAnnotations(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case -50:
/* 1930 */         reallyHandleCmdValreiMap(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -46:
/* 1935 */         reallyHandleCmdItemCreationList(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -49:
/* 1940 */         reallyHandleCmdSendPlonk(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -42:
/* 1945 */         reallyHandleCmdSendWindowTypeData(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 100:
/* 1950 */         reallyHandleCmdAchievementList(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 38:
/* 1955 */         reallyHandleCmdNewAchievement(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -39:
/* 1960 */         reallyHandleCmdPersonalGoalList(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 46:
/* 1965 */         reallyHandleCmdWeatherUpdate(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 23:
/* 1972 */         reallyHandleCmdReconnect(bb);
/*      */         return;
/*      */ 
/*      */       
/*      */       case 62:
/* 1977 */         reallyHandleCmdToggleSwitch(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 79:
/* 1982 */         reallyHandleCmdClimb(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 28:
/* 1987 */         reallyHandleCmdStunned(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 65:
/* 1992 */         reallyHandleCmdDead();
/*      */         break;
/*      */ 
/*      */       
/*      */       case 29:
/* 1997 */         reallyHandleCmdMoreItems(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -16:
/* 2002 */         reallyHandleCmdEmpty(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 30:
/* 2007 */         reallyHandleCmdCreatureLayer(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -30:
/* 2012 */         reallyHandleCmdToggleClientFeature(bb);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 106:
/* 2022 */         reallyHandleCmdBmlForm(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 109:
/* 2027 */         reallyHandleCmdAttachEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 18:
/* 2032 */         reallyHandleCmdUnattachEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 101:
/* 2037 */         reallyHandleCmdSetEquipment(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 110:
/* 2042 */         reallyHandleCmdUseItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 71:
/* 2047 */         reallyHandleCmdStopUseItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 92:
/* 2052 */         reallyHandleCmdRepaint(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 74:
/* 2057 */         reallyHandleCmdResize(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -54:
/* 2062 */         reallyHandleCmdRarity(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 22:
/* 2067 */         reallyHandleCmdStateDamage(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 34:
/* 2072 */         reallyHandleCmdStateHousewallDamage(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 4:
/* 2077 */         reallyHandleCmdClientQuit(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 111:
/* 2082 */         reallyHandleCmdAttachCreature(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 63:
/* 2087 */         reallyHandleCmdSetVehicleController(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 24:
/* 2092 */         reallyHandleCmdPlayAnimation(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -19:
/* 2097 */         reallyHandleCmdSetWater(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 88:
/* 2102 */         reallyHandleCmdAnimationWithTarget(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 85:
/* 2107 */         reallyHandleCmdSetStance(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 26:
/* 2112 */         reallyHandleCmdSetFightStyle(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 94:
/* 2117 */         reallyHandleCmdSetGroundOffset(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 117:
/* 2122 */         reallyHandleCmdWindImpact(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 60:
/* 2127 */         reallyHandleCmdMountSpeed(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 67:
/* 2132 */         reallyHandleCmdRotate(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 35:
/* 2137 */         reallyHandleCmdProjectile(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 59:
/* 2142 */         reallyHandleCmdAvailableServer(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 52:
/* 2147 */         reallyHandleCmdNewFace(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 2:
/* 2152 */         reallyHandleCmdCustomizeFace(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 3:
/* 2157 */         reallyHandleCmdAck(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -28:
/* 2162 */         this.serverConnectionListener.startMoving();
/*      */         break;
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
/*      */       case 93:
/*      */         break;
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
/*      */       case 7:
/* 2195 */         reallyHandleCmdAddSpellEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -47:
/* 2200 */         reallyHandleCmdStatusEffectBar(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 17:
/* 2205 */         reallyHandleCmdRemoveSpellEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -4:
/* 2210 */         reallyHandleCmdAddTileEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -5:
/* 2215 */         reallyHandleCmdRemoveTileEffect(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 33:
/* 2220 */         reallyHandleCmdMissionState(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 113:
/* 2225 */         reallyHandleCmdRemoveMissionState(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 78:
/* 2230 */         reallyHandleCmdItemModelName(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 21:
/* 2235 */         reallyHandleCmdAddClothing(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 27:
/* 2240 */         reallyHandleCmdRemoveClothing(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -31:
/* 2245 */         reallyHandleCmdAddHorseItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 55:
/* 2250 */         reallyHandleCmdRemoveHorseItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -15:
/* 2255 */         reallyHandleCmdLogin(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -52:
/* 2260 */         reallyHandleCmdSteamAuth(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 118:
/* 2265 */         reallyHandleCmdLoginFailure(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -33:
/* 2270 */         this.serverConnectionListener.updatePlayerTitles(readStringShortLength(bb), readStringShortLength(bb));
/*      */         break;
/*      */ 
/*      */       
/*      */       case 1:
/* 2275 */         reallyHandleCmdSleepBonusInfo(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -27:
/* 2280 */         reallyHandleTargetStatus(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 56:
/* 2285 */         this.serverConnectionListener.drumrollStarted();
/*      */         break;
/*      */ 
/*      */       
/*      */       case 89:
/* 2290 */         reallyHandleCmdUpdateFriendsList(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -34:
/* 2295 */         reallyHandleCmdTicketAdd(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -36:
/* 2300 */         reallyHandleCmdTicketRemove(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -25:
/* 2305 */         reallyHandleCmdBridge(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -26:
/* 2310 */         reallyHandleCmdPermissions(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -51:
/* 2315 */         reallyHandleCmdShowDeedPlan(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -55:
/* 2320 */         reallyHandleCmdCookbook(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -56:
/* 2325 */         reallyHandleCmdWaystone(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -57:
/* 2330 */         reallyHandleCmdShowLinks(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -62:
/* 2335 */         reallyHandleCmdValreiFight(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -63:
/* 2340 */         reallyHandleCmdPlaceItem(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -64:
/* 2345 */         reallyHandleCmdFish(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -65:
/* 2350 */         reallyHandleCmdClearWindow(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       case -66:
/* 2355 */         reallyHandleCmdOpenCloseWindow(bb);
/*      */         break;
/*      */ 
/*      */       
/*      */       default:
/* 2360 */         if (isDev())
/*      */         {
/* 2362 */           System.out.println("Ignoring unknown cmd " + cmd);
/*      */         }
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/* 2368 */     reallyHandleHasRemaining(bb, cmd);
/*      */     
/* 2370 */     if (this.newSeedPointer == 32) {
/*      */       
/* 2372 */       this.connection.decryptRandom.setSeed(this.newSeed);
/* 2373 */       this.newSeedPointer = 0;
/* 2374 */       this.newSeed = 0L;
/*      */     }  }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleHasRemaining(ByteBuffer bb, byte cmd) {
/* 2380 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 2382 */       if (bb.hasRemaining()) {
/*      */         
/* 2384 */         System.out.println("NOTICE: " + bb.remaining() + " additional bytes after message " + cmd);
/*      */ 
/*      */         
/* 2387 */         dumpByteBuffer(bb);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void dumpByteBuffer(ByteBuffer bb) {
/* 2395 */     int nuls = 0;
/*      */     
/* 2397 */     while (bb.remaining() >= 4) {
/*      */       
/* 2399 */       int asInt = bb.getInt();
/* 2400 */       if (asInt == 0) {
/*      */         
/* 2402 */         nuls++;
/*      */         
/*      */         continue;
/*      */       } 
/* 2406 */       if (nuls > 0) {
/*      */         
/* 2408 */         System.out.println((nuls * 4) + " NULL bytes");
/* 2409 */         nuls = 0;
/*      */       } 
/* 2411 */       float asFloat = bb.getFloat(bb.position() - 4);
/* 2412 */       bb.position(bb.position() - 4);
/* 2413 */       int i1 = bb.get() & 0xFF;
/* 2414 */       int i2 = bb.get() & 0xFF;
/* 2415 */       int i3 = bb.get() & 0xFF;
/* 2416 */       int i4 = bb.get() & 0xFF;
/*      */       
/* 2418 */       byte b1 = (i1 < 32 || i1 > 126) ? 32 : (byte)i1;
/* 2419 */       byte b2 = (i2 < 32 || i2 > 126) ? 32 : (byte)i2;
/* 2420 */       byte b3 = (i3 < 32 || i3 > 126) ? 32 : (byte)i3;
/* 2421 */       byte b4 = (i4 < 32 || i4 > 126) ? 32 : (byte)i4;
/* 2422 */       String asString = new String(new byte[] { b1, b2, b3, b4 });
/*      */       
/* 2424 */       System.out.println("0x" + Integer.toHexString(i1).toUpperCase() + " 0x" + 
/* 2425 */           Integer.toHexString(i2).toUpperCase() + " 0x" + Integer.toHexString(i3).toUpperCase() + " 0x" + 
/* 2426 */           Integer.toHexString(i4).toUpperCase() + " [" + asString + "] " + asInt + " " + asFloat + "f");
/*      */     } 
/*      */     
/* 2429 */     if (nuls > 0) {
/*      */       
/* 2431 */       System.out.println((nuls * 4) + " NULL bytes");
/* 2432 */       nuls = 0;
/*      */     } 
/* 2434 */     while (bb.remaining() > 0)
/*      */     {
/* 2436 */       System.out.print("0x" + Integer.toHexString(bb.get() & 0xFF).toUpperCase() + " ");
/*      */     }
/* 2438 */     System.out.println();
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMoveCreature(ByteBuffer bb) {
/* 2443 */     this.numOneOThree++;
/* 2444 */     long id = bb.getLong();
/* 2445 */     float yPos = bb.getFloat();
/* 2446 */     float xPos = bb.getFloat();
/*      */     
/* 2448 */     byte rotDiff = bb.get();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2453 */     this.serverConnectionListener.moveTheCreature(id, xPos, yPos, rotDiff);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdClearWindow(ByteBuffer bb) {
/* 2458 */     String window = readStringByteLength(bb);
/*      */     
/* 2460 */     this.serverConnectionListener.clearTextWindow(window);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenCloseWindow(ByteBuffer bb) {
/* 2465 */     byte openClose = bb.get();
/* 2466 */     if (openClose <= 1) {
/*      */       
/* 2468 */       short windowId = bb.getShort();
/* 2469 */       byte blink = (openClose == 0) ? bb.get() : 0;
/*      */       
/* 2471 */       this.serverConnectionListener.openCloseWindow(openClose, windowId, (blink == 1));
/*      */     }
/*      */     else {
/*      */       
/* 2475 */       this.serverConnectionListener.modifyQuickbarButton(openClose, bb);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMessage(ByteBuffer bb) {
/* 2481 */     String title = readStringByteLength(bb);
/*      */     
/* 2483 */     int nr = bb.get() & 0xFF;
/* 2484 */     int ng = bb.get() & 0xFF;
/* 2485 */     int nb = bb.get() & 0xFF;
/*      */     
/* 2487 */     String message = readStringShortLength(bb);
/*      */     
/* 2489 */     byte onScreenType = bb.get();
/*      */     
/* 2491 */     this.serverConnectionListener.textMessage(title, nr / 255.0F, ng / 255.0F, nb / 255.0F, message, onScreenType);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMessageMulticolored(ByteBuffer bb) {
/* 2496 */     String title = readStringByteLength(bb);
/*      */     
/* 2498 */     int numSegments = bb.getShort();
/*      */     
/* 2500 */     List<MulticolorLineSegment> segments = new ArrayList<>();
/*      */     
/* 2502 */     for (int i = 0; i < numSegments; i++)
/*      */     {
/* 2504 */       segments.add(new MulticolorLineSegment(readStringShortLength(bb), (byte)(bb.get() & 0xFF)));
/*      */     }
/*      */     
/* 2507 */     byte onScreenType = bb.get();
/*      */     
/* 2509 */     this.serverConnectionListener.textMessage(title, segments, onScreenType);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddToInventory(ByteBuffer bb) {
/* 2514 */     long inventoryWindowId = bb.getLong();
/*      */     
/* 2516 */     long parentId = bb.getLong();
/* 2517 */     long id = bb.getLong();
/* 2518 */     short iconId = bb.getShort();
/*      */     
/* 2520 */     String baseName = readStringByteLength(bb);
/*      */     
/* 2522 */     String hoverText = readStringByteLength(bb);
/*      */     
/* 2524 */     String customName = readStringByteLength(bb);
/* 2525 */     float quality = bb.getFloat();
/* 2526 */     float damage = bb.getFloat();
/* 2527 */     int w = bb.getInt();
/* 2528 */     float weight = w / 1000.0F;
/*      */     
/* 2530 */     float red = 1.0F;
/* 2531 */     float green = 1.0F;
/* 2532 */     float blue = 1.0F;
/*      */     
/* 2534 */     boolean hasColors = (bb.get() != 0);
/* 2535 */     if (hasColors) {
/*      */       
/* 2537 */       red = (bb.get() & 0xFF) / 255.0F;
/* 2538 */       green = (bb.get() & 0xFF) / 255.0F;
/* 2539 */       blue = (bb.get() & 0xFF) / 255.0F;
/*      */     } 
/* 2541 */     int price = -1;
/* 2542 */     boolean hasPrice = (bb.get() != 0);
/* 2543 */     if (hasPrice)
/* 2544 */       price = bb.getInt(); 
/* 2545 */     boolean hasImproveIcon = (bb.get() != 0);
/* 2546 */     short impIconId = -1;
/* 2547 */     if (hasImproveIcon)
/* 2548 */       impIconId = bb.getShort(); 
/* 2549 */     short typeBits = bb.getShort();
/* 2550 */     byte materialId = bb.get();
/* 2551 */     byte temperature = bb.hasRemaining() ? bb.get() : 0;
/* 2552 */     byte rarity = bb.get();
/*      */     
/* 2554 */     byte auxData = -1;
/* 2555 */     if (bb.hasRemaining())
/*      */     {
/* 2557 */       auxData = bb.get();
/*      */     }
/*      */ 
/*      */     
/* 2561 */     this.serverConnectionListener.addInventoryItem(inventoryWindowId, id, parentId, iconId, baseName, hoverText, customName, materialId, quality, damage, weight, red, green, blue, price, impIconId, typeBits, temperature, rarity, auxData);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveFromInventory(ByteBuffer bb) {
/* 2567 */     long inventoryWindowId = bb.getLong();
/*      */     
/* 2569 */     long id = bb.getLong();
/*      */     
/* 2571 */     this.serverConnectionListener.removeInventoryItem(inventoryWindowId, id);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUpdateInventory(ByteBuffer bb) {
/* 2576 */     long inventoryWindowId = bb.getLong();
/*      */     
/* 2578 */     long id = bb.getLong();
/* 2579 */     long newParentId = bb.getLong();
/*      */     
/* 2581 */     String newBaseName = readStringByteLength(bb);
/*      */     
/* 2583 */     String newCustomName = readStringByteLength(bb);
/*      */     
/* 2585 */     float newQuality = bb.getFloat();
/* 2586 */     float newDamage = bb.getFloat();
/* 2587 */     float newWeight = (bb.getInt() & 0xFFFFFFFF) / 1000.0F;
/*      */     
/* 2589 */     float red = 1.0F;
/* 2590 */     float green = 1.0F;
/* 2591 */     float blue = 1.0F;
/*      */     
/* 2593 */     boolean hasColors = (bb.get() != 0);
/* 2594 */     if (hasColors) {
/*      */       
/* 2596 */       red = (bb.get() & 0xFF) / 255.0F;
/* 2597 */       green = (bb.get() & 0xFF) / 255.0F;
/* 2598 */       blue = (bb.get() & 0xFF) / 255.0F;
/*      */     } 
/* 2600 */     int newPrice = -1;
/* 2601 */     boolean hasPrice = (bb.get() != 0);
/* 2602 */     if (hasPrice)
/* 2603 */       newPrice = bb.getInt(); 
/* 2604 */     boolean hasImproveIcon = (bb.get() != 0);
/* 2605 */     short impIconId = -1;
/* 2606 */     if (hasImproveIcon)
/* 2607 */       impIconId = bb.getShort(); 
/* 2608 */     byte temperature = bb.hasRemaining() ? bb.get() : 0;
/* 2609 */     byte rarity = bb.get();
/* 2610 */     byte material = bb.get();
/* 2611 */     short newIconId = bb.getShort();
/*      */ 
/*      */ 
/*      */     
/* 2615 */     this.serverConnectionListener.updateInventoryItem(inventoryWindowId, id, newParentId, newBaseName, newCustomName, newQuality, newDamage, newWeight, red, green, blue, newPrice, impIconId, temperature, rarity, material, newIconId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdFocusLevelChanged(ByteBuffer bb) {
/* 2621 */     byte fightlevel = bb.get();
/* 2622 */     long targetId = bb.getLong();
/* 2623 */     byte msgLength = bb.get();
/* 2624 */     String msg = readStringGivenLength(bb, msgLength);
/*      */     
/* 2626 */     if (fightlevel < 1 || fightlevel > 5) {
/* 2627 */       msg = "You are not focused on combat.";
/* 2628 */     } else if (fightlevel == 1) {
/* 2629 */       msg = "You balance your feet and your soul.";
/* 2630 */     } else if (fightlevel == 2) {
/* 2631 */       msg = "You are now focused on the enemy and its every move.";
/* 2632 */     } else if (fightlevel == 3) {
/* 2633 */       msg = "You feel lightning inside, quickening your reflexes.";
/* 2634 */     } else if (fightlevel == 4) {
/* 2635 */       msg = "Your consciousness is lifted to a higher level, making you very attentive.";
/* 2636 */     } else if (fightlevel == 5) {
/* 2637 */       msg = "You feel supernatural. Invincible!";
/*      */     } else {
/* 2639 */       msg = "You feel somewhat focused on combat.";
/* 2640 */     }  this.serverConnectionListener.focusLevelChanged(fightlevel, targetId, msg);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddCreature(ByteBuffer bb) {
/* 2645 */     long id = bb.getLong();
/* 2646 */     int modelNameLength = bb.get() & 0xFF;
/*      */     
/* 2648 */     String modelName = readStringGivenLength(bb, modelNameLength);
/* 2649 */     boolean solid = (bb.get() == 1);
/*      */     
/* 2651 */     float y = bb.getFloat();
/* 2652 */     float x = bb.getFloat();
/*      */     
/* 2654 */     long onBridge = bb.getLong();
/*      */     
/* 2656 */     float rot = bb.getFloat();
/* 2657 */     float h = bb.getFloat();
/*      */     
/* 2659 */     String lName = readStringByteLength(bb);
/* 2660 */     String hoverText = readStringByteLength(bb);
/*      */     
/* 2662 */     boolean floating = ((bb.get() & 0xF) == 1);
/*      */     
/* 2664 */     byte layer = bb.get();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2669 */     byte type = bb.get();
/* 2670 */     byte materialId = bb.hasRemaining() ? bb.get() : 0;
/*      */     
/* 2672 */     int soundSourceID = -1;
/* 2673 */     byte kingdom = bb.get();
/* 2674 */     long face = bb.getLong();
/*      */     
/* 2676 */     if (type == 1)
/*      */     {
/* 2678 */       soundSourceID = bb.getInt();
/*      */     }
/*      */     
/* 2681 */     byte bloodKingdom = bb.get();
/*      */     
/* 2683 */     byte modtype = bb.get();
/* 2684 */     byte rarity = 0;
/* 2685 */     if (bb.hasRemaining())
/*      */     {
/* 2687 */       rarity = bb.get();
/*      */     }
/*      */     
/* 2690 */     this.serverConnectionListener.addTheCreature(id, modelName, lName, hoverText, materialId, x, y, h, rot, layer, floating, type, solid, soundSourceID, kingdom, bloodKingdom, rarity, onBridge, modtype);
/*      */     
/* 2692 */     this.serverConnectionListener.setNewFace(id, face);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMoveCreatureAndSetZ(ByteBuffer bb) {
/* 2697 */     long id = bb.getLong();
/*      */     
/* 2699 */     float hPos = bb.getFloat();
/* 2700 */     float xPos = bb.getFloat();
/* 2701 */     byte rotDiff = bb.get();
/* 2702 */     float yPos = bb.getFloat();
/* 2703 */     this.serverConnectionListener.moveCreature(id, xPos, yPos, hPos, rotDiff);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdDeleteCreature(ByteBuffer bb) {
/* 2708 */     long id = bb.getLong();
/*      */     
/* 2710 */     this.serverConnectionListener.deleteCreature(id);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTilestripFar(ByteBuffer bb) {
/* 2715 */     this.numThree++;
/* 2716 */     short xStart = bb.getShort();
/* 2717 */     short yStart = bb.getShort();
/* 2718 */     short width = bb.getShort();
/* 2719 */     short height = bb.getShort();
/*      */     
/* 2721 */     short[][] tiles = new short[width][height];
/* 2722 */     for (int x = 0; x < width; x++) {
/*      */       
/* 2724 */       for (int y = 0; y < height; y++)
/*      */       {
/* 2726 */         tiles[x][y] = bb.getShort();
/*      */       }
/*      */     } 
/*      */     
/* 2730 */     byte[][] types = new byte[width][height];
/* 2731 */     for (int i = 0; i < width; i++) {
/*      */       
/* 2733 */       for (int y = 0; y < height; y++)
/*      */       {
/* 2735 */         types[i][y] = bb.get();
/*      */       }
/*      */     } 
/*      */     
/* 2739 */     this.serverConnectionListener.tileSomeStripFar(width, height, tiles, xStart, yStart, types);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTilestrip(ByteBuffer bb) {
/* 2744 */     this.numOne++;
/* 2745 */     boolean hasWater = (bb.get() != 0);
/* 2746 */     boolean hasExtra = (bb.get() != 0);
/* 2747 */     short yStart = bb.getShort();
/* 2748 */     short width = bb.getShort();
/* 2749 */     short height = bb.getShort();
/* 2750 */     short xStart = bb.getShort();
/* 2751 */     int[][] tiles = new int[width][height];
/* 2752 */     short[][] waters = new short[width][height];
/* 2753 */     byte[][] extra = new byte[width][height];
/* 2754 */     for (int x = 0; x < width; x++) {
/*      */       
/* 2756 */       for (int y = 0; y < height; y++) {
/*      */         
/* 2758 */         tiles[x][y] = bb.getInt();
/* 2759 */         waters[x][y] = hasWater ? bb.getShort() : 0;
/* 2760 */         extra[x][y] = hasExtra ? bb.get() : 0;
/*      */       } 
/*      */     } 
/* 2763 */     this.serverConnectionListener.tileSomeStrip(width, height, tiles, waters, xStart, yStart, extra);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTilestripNear(ByteBuffer bb) {
/* 2769 */     this.numOne++;
/* 2770 */     boolean hasWater = (bb.get() != 0);
/* 2771 */     boolean hasExtra = (bb.get() != 0);
/* 2772 */     short yStart = bb.getShort();
/* 2773 */     short width = bb.getShort();
/* 2774 */     short height = bb.getShort();
/* 2775 */     short xStart = bb.getShort();
/* 2776 */     int[][] tiles = new int[width][height];
/* 2777 */     short[][] waters = new short[width][height];
/* 2778 */     byte[][] extra = new byte[width][height];
/*      */     
/* 2780 */     for (int x = 0; x < width; x++) {
/*      */       
/* 2782 */       for (int y = 0; y < height; y++) {
/*      */         
/* 2784 */         tiles[x][y] = bb.getInt();
/* 2785 */         waters[x][y] = hasWater ? bb.getShort() : 0;
/* 2786 */         extra[x][y] = hasExtra ? bb.get() : 0;
/*      */       } 
/*      */     } 
/* 2789 */     this.serverConnectionListener.tileSomeStrip(width, height, tiles, waters, xStart, yStart, extra);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTilestripCave(ByteBuffer bb) {
/* 2794 */     boolean hasWater = (bb.get() != 0);
/* 2795 */     boolean hasExtra = (bb.get() != 0);
/* 2796 */     short xStart = bb.getShort();
/* 2797 */     short yStart = bb.getShort();
/* 2798 */     short width = bb.getShort();
/* 2799 */     short height = bb.getShort();
/*      */     
/* 2801 */     int[][] tiles = new int[width][height];
/* 2802 */     short[][] waters = new short[width][height];
/* 2803 */     byte[][] extra = new byte[width][height];
/*      */     
/* 2805 */     for (int x = 0; x < width; x++) {
/*      */       
/* 2807 */       for (int y = 0; y < height; y++) {
/*      */         
/* 2809 */         tiles[x][y] = bb.getInt();
/* 2810 */         waters[x][y] = hasWater ? bb.getShort() : 0;
/* 2811 */         extra[x][y] = hasExtra ? bb.get() : 0;
/*      */       } 
/*      */     } 
/* 2814 */     this.serverConnectionListener.tileSomeStripCave(xStart, yStart, width, tiles, height, waters, extra);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAvailableActions(ByteBuffer bb) {
/* 2819 */     byte requestId = bb.get();
/* 2820 */     int actionCount = bb.get() & 0xFF;
/*      */     
/* 2822 */     List<PlayerAction> actionList = new ArrayList<>();
/*      */     
/* 2824 */     for (int i = 0; i < actionCount; i++) {
/*      */       
/* 2826 */       short id = bb.getShort();
/* 2827 */       String descr = readStringByteLength(bb);
/* 2828 */       boolean instant = (bb.get() != 0);
/* 2829 */       actionList.add(new PlayerAction(id, 65535, descr, instant));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2834 */     String helpTopic = readStringByteLength(bb);
/* 2835 */     this.serverConnectionListener.addAvailableActions(requestId, actionList, helpTopic);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddItem(ByteBuffer bb) {
/* 2840 */     this.numMinNine++;
/* 2841 */     receiveItemOrCorpse(-10L, bb);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveItem(ByteBuffer bb) {
/* 2846 */     long id = bb.getLong();
/*      */     
/* 2848 */     this.serverConnectionListener.removeItem(id);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRenameItem(ByteBuffer bb) {
/* 2853 */     long id = bb.getLong();
/*      */     
/* 2855 */     String lName = readStringByteLength(bb);
/* 2856 */     String modelName = readStringByteLength(bb);
/*      */     
/* 2858 */     byte materialId = bb.get();
/*      */     
/* 2860 */     String lDescription = readStringByteLength(bb);
/* 2861 */     short iconId = bb.hasRemaining() ? bb.getShort() : 0;
/* 2862 */     byte rarity = bb.hasRemaining() ? bb.get() : 0;
/* 2863 */     this.serverConnectionListener.renameItem(id, lName, modelName, materialId, lDescription, iconId, rarity);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdChangeModelName(ByteBuffer bb) {
/* 2868 */     long id = bb.getLong();
/* 2869 */     String modelName = readStringByteLength(bb);
/*      */     
/* 2871 */     this.serverConnectionListener.changeModelName(id, modelName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdWound() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetSkill(ByteBuffer bb) {
/* 2884 */     long parentId = bb.getLong();
/* 2885 */     long id = bb.getLong();
/* 2886 */     String lName = readStringByteLength(bb);
/* 2887 */     float value = bb.getFloat();
/* 2888 */     float maxValue = bb.getFloat();
/* 2889 */     byte affinities = bb.get();
/*      */     
/* 2891 */     this.serverConnectionListener.setSkill(id, parentId, lName, value, maxValue, affinities);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUpdateSkill(ByteBuffer bb) {
/* 2896 */     long id = bb.getLong();
/* 2897 */     float newValue = bb.getFloat();
/* 2898 */     byte affinities = bb.get();
/*      */     
/* 2900 */     this.serverConnectionListener.updateSkill(id, newValue, affinities);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdActionString(ByteBuffer bb) {
/* 2905 */     String actionString = readStringByteLength(bb);
/* 2906 */     short timeLeft = bb.getShort();
/* 2907 */     long creatureID = bb.getLong();
/* 2908 */     this.serverConnectionListener.setActionString(creatureID, actionString, timeLeft);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddEffect(ByteBuffer bb) {
/* 2913 */     long id = bb.getLong();
/* 2914 */     short type = bb.getShort();
/* 2915 */     float x = bb.getFloat();
/* 2916 */     float y = bb.getFloat();
/* 2917 */     float h = bb.getFloat();
/* 2918 */     byte layer = bb.get();
/*      */     
/* 2920 */     String effectName = null;
/* 2921 */     float timeout = -1.0F;
/* 2922 */     float rotationOffset = 0.0F;
/* 2923 */     if (type == 27) {
/*      */       
/* 2925 */       effectName = readStringByteLength(bb);
/* 2926 */       timeout = bb.getFloat();
/* 2927 */       rotationOffset = bb.getFloat();
/*      */     } 
/*      */     
/* 2930 */     this.serverConnectionListener.addEffect(id, type, x, y, h, layer, effectName, timeout, rotationOffset);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAdvancedEffect(ByteBuffer bb) {
/* 2935 */     long id = bb.getLong();
/* 2936 */     long target = bb.getLong();
/* 2937 */     short type = bb.getShort();
/* 2938 */     float x = bb.getFloat();
/* 2939 */     float y = bb.getFloat();
/* 2940 */     float h = bb.getFloat();
/* 2941 */     byte layer = bb.get();
/* 2942 */     float radiusMeters = bb.getFloat();
/* 2943 */     float lengthMeters = bb.getFloat();
/* 2944 */     int direction = bb.getInt();
/* 2945 */     byte kingdom = bb.get();
/* 2946 */     byte entityId = bb.get();
/*      */     
/* 2948 */     this.serverConnectionListener.addComplexEffect(id, target, type, x, y, h, layer, radiusMeters, lengthMeters, direction, kingdom, entityId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetItemState(ByteBuffer bb) {
/* 2954 */     long id = bb.getLong();
/*      */     
/* 2956 */     short state = bb.getShort();
/* 2957 */     this.serverConnectionListener.setItemState(id, state);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveEffect(ByteBuffer bb) {
/* 2962 */     long id = bb.getLong();
/* 2963 */     this.serverConnectionListener.removeEffect(id);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStatusStamina(ByteBuffer bb) {
/* 2969 */     int stamina = bb.getShort() & 0xFFFF;
/* 2970 */     int damage = bb.getShort() & 0xFFFF;
/* 2971 */     if (this.newSeedPointer == 32)
/* 2972 */       this.connection.changeSeed(this.newSeed); 
/* 2973 */     this.newSeed |= (stamina & 0x1L) << this.newSeedPointer++;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2979 */     this.serverConnectionListener.setStamina(stamina / 65535.0F, damage / 65535.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStatusHunger(ByteBuffer bb) {
/* 2989 */     float hunger = (bb.getShort() & 0xFFFF) / 65535.0F;
/* 2990 */     byte nutrition = bb.get();
/* 2991 */     if (bb.hasRemaining()) {
/*      */ 
/*      */       
/* 2994 */       byte calories = bb.get();
/* 2995 */       byte carbs = bb.get();
/* 2996 */       byte fats = bb.get();
/* 2997 */       byte protein = bb.get();
/* 2998 */       this.serverConnectionListener.setHunger(hunger, nutrition, calories, carbs, fats, protein);
/*      */     } else {
/*      */       
/* 3001 */       this.serverConnectionListener.setHunger(hunger, nutrition);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void reallyHandleCmdStatusThirst(ByteBuffer bb) {
/* 3006 */     float thirst = (bb.getShort() & 0xFFFF) / 65535.0F;
/* 3007 */     this.serverConnectionListener.setThirst(thirst);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStatusWeight(ByteBuffer bb) {
/* 3012 */     float weight = bb.getFloat();
/* 3013 */     this.serverConnectionListener.setWeight(weight);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSpeedModifier(ByteBuffer bb) {
/* 3018 */     float speed = bb.getFloat();
/* 3019 */     this.serverConnectionListener.setSpeedModifier(speed);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTimeLeft(ByteBuffer bb) {
/* 3024 */     short timeleft = bb.getShort();
/* 3025 */     this.serverConnectionListener.setTimeleft(timeleft);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddStructure(ByteBuffer bb) {
/* 3030 */     long id = bb.getLong();
/* 3031 */     byte type = bb.get();
/* 3032 */     String lName = readStringByteLength(bb);
/* 3033 */     short xCenter = bb.getShort();
/* 3034 */     short yCenter = bb.getShort();
/* 3035 */     byte layer = bb.get();
/*      */     
/* 3037 */     if (type == 0) {
/* 3038 */       this.serverConnectionListener.addHouse(id, lName, xCenter, yCenter, layer);
/*      */     } else {
/* 3040 */       this.serverConnectionListener.addBridge(id, lName, xCenter, yCenter, layer);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void reallyHandleCmdRemoveStructure(ByteBuffer bb) {
/* 3045 */     long id = bb.getLong();
/* 3046 */     this.serverConnectionListener.removeHouse(id);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdBuildMark(ByteBuffer bb) {
/* 3052 */     long id = bb.getLong();
/* 3053 */     byte layer = bb.get();
/* 3054 */     byte count = bb.get();
/* 3055 */     for (int i = 0; i < count; i++) {
/*      */       
/* 3057 */       short x = bb.getShort();
/* 3058 */       short y = bb.getShort();
/* 3059 */       this.serverConnectionListener.buildMark(id, x, y, layer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddWall(ByteBuffer bb) {
/* 3065 */     long houseId = bb.getLong();
/* 3066 */     int y = bb.getShort() & 0xFFFF;
/* 3067 */     int x = bb.getShort() & 0xFFFF;
/* 3068 */     byte dir = bb.get();
/* 3069 */     StructureTypeEnum type = StructureTypeEnum.getTypeByINDEX(bb.get());
/* 3070 */     String material = readStringByteLength(bb);
/*      */     
/* 3072 */     float rc = 1.0F;
/* 3073 */     float gc = 1.0F;
/* 3074 */     float bc = 1.0F;
/* 3075 */     float ac = 0.0F;
/*      */     
/* 3077 */     boolean hasColors = (bb.get() != 0);
/* 3078 */     if (hasColors) {
/*      */       
/* 3080 */       rc = (bb.get() & 0xFF) / 255.0F;
/* 3081 */       gc = (bb.get() & 0xFF) / 255.0F;
/* 3082 */       bc = (bb.get() & 0xFF) / 255.0F;
/* 3083 */       ac = 1.0F;
/*      */     } 
/*      */     
/* 3086 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3087 */     byte layer = bb.get();
/*      */     
/* 3089 */     boolean overrideReverse = (bb.get() != 0);
/*      */     
/* 3091 */     String name = null;
/* 3092 */     if (bb.hasRemaining())
/*      */     {
/* 3094 */       name = readStringByteLength(bb);
/*      */     }
/*      */     
/* 3097 */     this.serverConnectionListener.addWall(houseId, x, y, heightOffset, dir, type, material, rc, gc, bc, ac, layer, name, overrideReverse);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenWall(ByteBuffer bb) {
/* 3103 */     long houseId = bb.getLong();
/* 3104 */     int x = bb.getShort() & 0xFFFF;
/* 3105 */     int y = bb.getShort() & 0xFFFF;
/*      */     
/* 3107 */     byte dir = bb.get();
/* 3108 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3109 */     byte layer = bb.get();
/* 3110 */     boolean canPass = (bb.get() == 1);
/*      */ 
/*      */     
/* 3113 */     this.serverConnectionListener.setWallOpen(houseId, x, y, heightOffset, dir, true, layer, canPass);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCloseWall(ByteBuffer bb) {
/* 3118 */     long houseId = bb.getLong();
/* 3119 */     int x = bb.getShort() & 0xFFFF;
/* 3120 */     int y = bb.getShort() & 0xFFFF;
/* 3121 */     byte dir = bb.get();
/*      */     
/* 3123 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3124 */     byte layer = bb.get();
/*      */ 
/*      */     
/* 3127 */     this.serverConnectionListener.setWallOpen(houseId, x, y, heightOffset, dir, false, layer, false);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveWall(ByteBuffer bb) {
/* 3132 */     long houseId = bb.getLong();
/* 3133 */     int x = bb.getShort() & 0xFFFF;
/* 3134 */     int y = bb.getShort() & 0xFFFF;
/* 3135 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3136 */     byte dir = bb.get();
/* 3137 */     byte layer = bb.get();
/* 3138 */     this.serverConnectionListener.removeWall(houseId, x, y, heightOffset, dir, layer);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetPassable(ByteBuffer bb) {
/* 3143 */     long houseId = bb.getLong();
/* 3144 */     int x = bb.getShort() & 0xFFFF;
/* 3145 */     int y = bb.getShort() & 0xFFFF;
/* 3146 */     boolean passable = (bb.get() != 0);
/* 3147 */     byte dir = bb.get();
/* 3148 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3149 */     byte layer = bb.get();
/*      */     
/* 3151 */     this.serverConnectionListener.setWallPassable(houseId, x, y, heightOffset, dir, passable, layer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdServerTime(ByteBuffer bb) {
/* 3162 */     long serverTimeMillis = bb.getLong();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3172 */     long wurmTimeSeconds = bb.getLong();
/*      */     
/* 3174 */     this.serverConnectionListener.serverTime(wurmTimeSeconds, serverTimeMillis);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddFloor(ByteBuffer bb) {
/* 3179 */     long houseId = bb.getLong();
/* 3180 */     int x = bb.getShort() & 0xFFFF;
/* 3181 */     int y = bb.getShort() & 0xFFFF;
/* 3182 */     short heightOffset = bb.getShort();
/* 3183 */     byte floorTypeByte = bb.get();
/* 3184 */     byte floorMaterialByte = bb.get();
/* 3185 */     byte floorStateByte = bb.get();
/* 3186 */     byte layer = bb.get();
/* 3187 */     byte dir = bb.get();
/*      */     
/* 3189 */     StructureConstants.FloorType floorType = StructureConstants.FloorType.fromByte(floorTypeByte);
/* 3190 */     StructureConstants.FloorMaterial floorMaterial = StructureConstants.FloorMaterial.fromByte(floorMaterialByte);
/* 3191 */     StructureConstants.FloorState floorState = StructureConstants.FloorState.fromByte(floorStateByte);
/*      */ 
/*      */     
/* 3194 */     byte specialRoofId = -1;
/* 3195 */     float rotation = 0.0F;
/*      */ 
/*      */     
/* 3198 */     if (floorType == StructureConstants.FloorType.ROOF) {
/*      */       
/* 3200 */       this.serverConnectionListener.addRoof(houseId, x, y, heightOffset, floorType, floorMaterial, floorState, layer, 0.0F, (byte)-1);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 3205 */       this.serverConnectionListener.addFloor(houseId, x, y, heightOffset, floorType, floorMaterial, floorState, layer, dir);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveFloor(ByteBuffer bb) {
/* 3211 */     StructureConstants.FloorType floorType = StructureConstants.FloorType.FLOOR;
/* 3212 */     long houseId = bb.getLong();
/* 3213 */     int tilex = bb.getShort() & 0xFFFF;
/* 3214 */     int tiley = bb.getShort() & 0xFFFF;
/* 3215 */     short heightOffset = bb.getShort();
/* 3216 */     byte layer = bb.get();
/*      */     
/* 3218 */     if (bb.hasRemaining()) {
/*      */       
/* 3220 */       byte floorTypeByte = bb.get();
/* 3221 */       floorType = StructureConstants.FloorType.fromByte(floorTypeByte);
/*      */     } 
/*      */     
/* 3224 */     if (floorType == StructureConstants.FloorType.ROOF) {
/*      */       
/* 3226 */       this.serverConnectionListener.removeRoof(houseId, tilex, tiley, heightOffset, layer);
/*      */     }
/*      */     else {
/*      */       
/* 3230 */       this.serverConnectionListener.removeFloor(houseId, tilex, tiley, heightOffset, layer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmd(ByteBuffer bb) {
/* 3236 */     String title = readStringByteLength(bb);
/* 3237 */     String content = readStringShortLength(bb);
/*      */     
/* 3239 */     this.serverConnectionListener.showHtml(title, content);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRename(ByteBuffer bb) {
/* 3244 */     int type = bb.get() & 0xFF;
/* 3245 */     long id = bb.getLong();
/*      */     
/* 3247 */     String lName = readStringByteLength(bb);
/*      */     
/* 3249 */     this.serverConnectionListener.rename(type, id, lName);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdFightMoveOptions(ByteBuffer bb) {
/* 3254 */     byte optionsize = bb.get();
/* 3255 */     byte[] fightOptions = new byte[optionsize];
/* 3256 */     bb.get(fightOptions);
/*      */     
/* 3258 */     short tenthsOfSeconds = bb.getShort();
/*      */     
/* 3260 */     this.serverConnectionListener.setFightMoveOptions(fightOptions, tenthsOfSeconds);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdFightStatus(ByteBuffer bb) {
/* 3265 */     float distanceToTarget = bb.getFloat();
/* 3266 */     float footing = bb.getFloat();
/* 3267 */     byte playerStance = bb.get();
/*      */     
/* 3269 */     this.serverConnectionListener.setFightPosition(distanceToTarget, footing, playerStance);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSpecialMove(ByteBuffer bb) {
/* 3274 */     short move = bb.getShort();
/* 3275 */     if (move == 105) {
/*      */       
/* 3277 */       this.serverConnectionListener.toggleShield((bb.get() != 0));
/*      */     }
/*      */     else {
/*      */       
/* 3281 */       String lName = readStringByteLength(bb);
/* 3282 */       this.serverConnectionListener.addFightMove(move, lName);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUpdatePlayerKingdom(ByteBuffer bb) {
/* 3288 */     byte kingdomId = bb.get();
/* 3289 */     this.serverConnectionListener.setUpdatePlayerKingdom(kingdomId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetTarget(ByteBuffer bb) {
/* 3294 */     this.serverConnectionListener.setTargetCreature(bb.getLong());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdHasTarget(ByteBuffer bb) {
/* 3299 */     long creatureId = bb.getLong();
/* 3300 */     boolean hasTarget = (bb.get() != 0);
/* 3301 */     this.serverConnectionListener.setHasTarget(creatureId, hasTarget);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetCreatureDamage(ByteBuffer bb) {
/* 3306 */     this.serverConnectionListener.setCreatureDamage(bb.getLong(), bb.getFloat());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTeleport(ByteBuffer bb) {
/* 3311 */     float x = bb.getFloat();
/* 3312 */     float y = bb.getFloat();
/* 3313 */     float h = bb.getFloat();
/* 3314 */     float yRot = bb.getFloat();
/* 3315 */     boolean isLocal = (bb.get() != 0);
/* 3316 */     int layer = bb.get();
/* 3317 */     boolean disembark = (bb.get() != 0);
/* 3318 */     byte commandType = bb.get();
/* 3319 */     int counter = bb.getInt();
/* 3320 */     if (!isLocal) {
/* 3321 */       this.serverConnectionListener.setDead(false);
/*      */     }
/*      */     
/* 3324 */     this.serverConnectionListener.teleport(isLocal, x, y, h, yRot, layer, 1, disembark, commandType, counter);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenInventoryWindow(ByteBuffer bb) {
/* 3329 */     long inventoryWindowId = bb.getLong();
/* 3330 */     String title = readStringByteLength(bb);
/*      */     
/* 3332 */     this.serverConnectionListener.openInventoryWindow(inventoryWindowId, title);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenInventoryContainer(ByteBuffer bb) {
/* 3337 */     long containerId = bb.getLong();
/*      */     
/* 3339 */     this.serverConnectionListener.openInventoryContainerWindow(containerId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCloseInventoryWindow(ByteBuffer bb) {
/* 3344 */     long inventoryWindowId = bb.getLong();
/*      */     
/* 3346 */     this.serverConnectionListener.closeInventoryWindow(inventoryWindowId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenWindowType(ByteBuffer bb) {
/* 3351 */     byte windowType = bb.get();
/* 3352 */     this.serverConnectionListener.openWindofOfType(windowType);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenTradeWindow(ByteBuffer bb) {
/* 3357 */     String opponent = readStringByteLength(bb);
/*      */     
/* 3359 */     long[] ids = new long[4];
/* 3360 */     for (int i = 0; i < 4; i++)
/*      */     {
/* 3362 */       ids[i] = bb.getLong();
/*      */     }
/*      */ 
/*      */     
/* 3366 */     boolean playerInitiated = (ids[0] == 1L);
/*      */     
/* 3368 */     this.serverConnectionListener.openTradeWindow(opponent, playerInitiated);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCloseTradeWIndow() {
/* 3373 */     this.serverConnectionListener.closeTradeWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetTradeAgree(ByteBuffer bb) {
/* 3378 */     boolean isAgree = (bb.get() != 0);
/*      */     
/* 3380 */     this.serverConnectionListener.setTradeAgree(isAgree);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTradeChanged(ByteBuffer bb) {
/* 3385 */     int changeId = bb.getInt();
/*      */     
/* 3387 */     this.serverConnectionListener.tradeChanged(changeId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddFence(ByteBuffer bb) {
/* 3392 */     int x = bb.getShort();
/* 3393 */     int y = bb.getShort();
/* 3394 */     byte dir = bb.get();
/*      */     
/* 3396 */     StructureConstantsEnum type = StructureConstantsEnum.getEnumByINDEX(bb.getShort());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3402 */     boolean complete = (bb.get() != 0);
/*      */     
/* 3404 */     float nr = 1.0F;
/* 3405 */     float ng = 1.0F;
/* 3406 */     float nb = 1.0F;
/* 3407 */     float na = 0.0F;
/*      */     
/* 3409 */     boolean hasColors = (bb.get() != 0);
/* 3410 */     if (hasColors) {
/*      */       
/* 3412 */       nr = (bb.get() & 0xFF) / 255.0F;
/* 3413 */       ng = (bb.get() & 0xFF) / 255.0F;
/* 3414 */       nb = (bb.get() & 0xFF) / 255.0F;
/* 3415 */       na = 1.0F;
/*      */     } 
/* 3417 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 3418 */     byte layer = bb.get();
/* 3419 */     String name = null;
/* 3420 */     if (bb.hasRemaining())
/*      */     {
/* 3422 */       name = readStringByteLength(bb);
/*      */     }
/* 3424 */     this.serverConnectionListener.addFence(x, y, heightOffset, dir, type, nr, ng, nb, na, layer, name);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveFence(ByteBuffer bb) {
/* 3429 */     int x = bb.getShort() & 0xFFFF;
/* 3430 */     int y = bb.getShort() & 0xFFFF;
/* 3431 */     byte dir = bb.get();
/* 3432 */     int height = bb.getShort() & 0xFFFF;
/* 3433 */     byte layer = bb.get();
/* 3434 */     this.serverConnectionListener.removeFence(x, y, height, dir, layer);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenFence(ByteBuffer bb) {
/* 3439 */     int x = bb.getShort() & 0xFFFF;
/* 3440 */     int y = bb.getShort() & 0xFFFF;
/* 3441 */     byte dir = bb.get();
/* 3442 */     boolean open = (bb.get() == 1);
/*      */     
/* 3444 */     byte passByte = bb.get();
/* 3445 */     boolean changePassable = (passByte != 2);
/* 3446 */     boolean mayPass = false;
/* 3447 */     if (changePassable)
/* 3448 */       mayPass = (passByte == 1); 
/* 3449 */     int height = bb.getShort() & 0xFFFF;
/* 3450 */     byte layer = bb.get();
/*      */     
/* 3452 */     this.serverConnectionListener.openFence(x, y, height, dir, open, changePassable, mayPass, layer);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddMineDoor(ByteBuffer bb) {
/* 3457 */     int x = bb.getShort();
/* 3458 */     int y = bb.getShort();
/* 3459 */     byte type = bb.get();
/* 3460 */     this.serverConnectionListener.addMineDoor(x, y, type);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveMineDoor(ByteBuffer bb) {
/* 3465 */     int x = bb.getShort();
/* 3466 */     int y = bb.getShort();
/*      */     
/* 3468 */     this.serverConnectionListener.removeMineDoor(x, y);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdOpenMineDoor(ByteBuffer bb) {
/* 3473 */     int x = bb.getShort();
/* 3474 */     int y = bb.getShort();
/*      */     
/* 3476 */     this.serverConnectionListener.openMineDoor(x, y);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCloseMineDoor(ByteBuffer bb) {
/* 3481 */     int x = bb.getShort();
/* 3482 */     int y = bb.getShort();
/*      */     
/* 3484 */     this.serverConnectionListener.closeMineDoor(x, y);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdPlaySound(ByteBuffer bb) {
/* 3489 */     String soundName = readStringByteLength(bb);
/*      */     
/* 3491 */     float x = bb.getFloat();
/* 3492 */     float y = bb.getFloat();
/* 3493 */     float h = bb.getFloat();
/* 3494 */     float pitch = bb.getFloat();
/* 3495 */     float volume = bb.getFloat();
/* 3496 */     float prio = bb.getFloat();
/*      */     
/* 3498 */     this.serverConnectionListener.playSound(soundName, x, y, h, pitch, volume, prio, false);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdPlayMusic(ByteBuffer bb) {
/* 3503 */     String soundName = readStringByteLength(bb);
/*      */     
/* 3505 */     float x = bb.getFloat();
/* 3506 */     float y = bb.getFloat();
/* 3507 */     float h = bb.getFloat();
/* 3508 */     float pitch = bb.getFloat();
/* 3509 */     float volume = bb.getFloat();
/* 3510 */     float prio = bb.getFloat();
/*      */     
/* 3512 */     this.serverConnectionListener.playMusic(soundName, x, y, h, pitch, volume, prio);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStatusString(ByteBuffer bb) {
/* 3517 */     String status = readStringByteLength(bb);
/*      */     
/* 3519 */     this.serverConnectionListener.setStatusString(status);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdJoinGroup(ByteBuffer bb) {
/* 3524 */     String group = readStringByteLength(bb);
/* 3525 */     String lName = readStringByteLength(bb);
/* 3526 */     long playerId = bb.getLong();
/*      */     
/* 3528 */     this.serverConnectionListener.joinGroup(group, lName, playerId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdPartGroup(ByteBuffer bb) {
/* 3533 */     String group = readStringByteLength(bb);
/* 3534 */     String lName = readStringByteLength(bb);
/*      */     
/* 3536 */     this.serverConnectionListener.partGroup(group, lName);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetCreatureAttitude(ByteBuffer bb) {
/* 3541 */     long id = bb.getLong();
/* 3542 */     int attitude = bb.get() & 0xFF;
/* 3543 */     this.serverConnectionListener.setCreatureAttitude(id, attitude);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSendAllKingdom(ByteBuffer bb) {
/* 3548 */     int numberOfKingdoms = bb.getInt();
/* 3549 */     for (int x = 0; x < numberOfKingdoms; x++)
/*      */     {
/* 3551 */       reallyHandleCmdSendNewKingdom(bb);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSendNewKingdom(ByteBuffer bb) {
/* 3557 */     this.serverConnectionListener.addToKingdomList(bb.get(), readStringByteLength(bb), readStringByteLength(bb));
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdServerPortal() {
/* 3562 */     this.serverConnectionListener.openPortalMap();
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSendMapInfo(ByteBuffer bb) {
/* 3567 */     String serverName = readStringByteLength(bb);
/* 3568 */     int cluster = bb.get();
/*      */ 
/*      */     
/* 3571 */     boolean isEpic = (cluster != 0);
/*      */     
/* 3573 */     this.serverConnectionListener.setCurrentServerInformation(isEpic, cluster, serverName);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMapAnnotations(ByteBuffer bb) {
/* 3578 */     byte addRemoveType = bb.get();
/*      */     
/* 3580 */     if (addRemoveType == 0) {
/*      */       
/* 3582 */       int count = bb.getShort() & 0xFFFF;
/*      */       
/* 3584 */       for (int i = 0; i < count; i++)
/*      */       {
/* 3586 */         long id = bb.getLong();
/* 3587 */         byte type = bb.get();
/* 3588 */         String serverName = readStringShortLength(bb);
/* 3589 */         int positionX = bb.getShort() & 0xFFFF;
/* 3590 */         int positionY = bb.getShort() & 0xFFFF;
/* 3591 */         String annotationName = readStringShortLength(bb);
/* 3592 */         byte iconId = bb.get();
/*      */         
/* 3594 */         this.serverConnectionListener.addMapAnnotations(id, type, serverName, positionX, positionY, annotationName, iconId);
/*      */       }
/*      */     
/* 3597 */     } else if (addRemoveType == 1) {
/*      */       
/* 3599 */       long id = bb.getLong();
/* 3600 */       byte type = bb.get();
/* 3601 */       String serverName = readStringShortLength(bb);
/*      */       
/* 3603 */       this.serverConnectionListener.removeMapAnnotations(id, type, serverName);
/*      */     }
/* 3605 */     else if (addRemoveType == 2) {
/*      */       
/* 3607 */       boolean haveVillagePermission = (bb.get() != 0);
/* 3608 */       boolean haveAlliancePermission = (bb.get() != 0);
/* 3609 */       this.serverConnectionListener.setMapPermissionsAnnotations(haveVillagePermission, haveAlliancePermission);
/*      */     }
/* 3611 */     else if (addRemoveType == 3) {
/*      */       
/* 3613 */       byte type = bb.get();
/* 3614 */       this.serverConnectionListener.clearMapAnnotationsByType(type);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdValreiMap(ByteBuffer bb) {
/* 3620 */     byte subCommand = bb.get();
/*      */     
/* 3622 */     if (subCommand == 0) {
/*      */       
/* 3624 */       long entityId = bb.getLong();
/* 3625 */       int type = bb.getInt();
/* 3626 */       int newHexId = bb.getInt();
/*      */ 
/*      */ 
/*      */       
/* 3630 */       float bodyStr = bb.getFloat();
/* 3631 */       float bodySta = bb.getFloat();
/* 3632 */       float bodyCon = bb.getFloat();
/* 3633 */       float mindLog = bb.getFloat();
/* 3634 */       float mindSpe = bb.getFloat();
/* 3635 */       float soulStr = bb.getFloat();
/* 3636 */       float soulDep = bb.getFloat();
/*      */       
/* 3638 */       long timeToNextMove = bb.getLong();
/* 3639 */       int targetHexId = bb.getInt();
/*      */       
/* 3641 */       String collectibleNameToAdd = "";
/* 3642 */       int numberOfCollectibles = 0;
/* 3643 */       int numberOfSourceToken = 0;
/*      */ 
/*      */       
/* 3646 */       int count = bb.getInt();
/* 3647 */       for (int i = 0; i < count; i++) {
/*      */         
/* 3649 */         String collectibleName = readStringShortLength(bb);
/* 3650 */         int collectibleType = bb.getInt();
/*      */         
/* 3652 */         if (collectibleType == ValreiMap.EntityTypeCollectible) {
/*      */           
/* 3654 */           collectibleNameToAdd = collectibleName;
/* 3655 */           numberOfCollectibles++;
/*      */         }
/* 3657 */         else if (collectibleType == ValreiMap.EntityTypeSourceToken) {
/*      */           
/* 3659 */           numberOfSourceToken++;
/*      */         } 
/*      */       } 
/*      */       
/* 3663 */       if (entityId > ValreiMap.EntityTypeCustomGod)
/*      */       {
/* 3665 */         String customGodname = readStringShortLength(bb);
/*      */         
/* 3667 */         if (!this.serverConnectionListener.hasValreiMapCreatureWithId(entityId))
/*      */         {
/* 3669 */           this.serverConnectionListener.addValreiMapCustomDeityEntity(entityId, customGodname, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, timeToNextMove, targetHexId);
/*      */         
/*      */         }
/*      */         else
/*      */         {
/* 3674 */           this.serverConnectionListener.updateValreiMapCreatureEntity(entityId, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, timeToNextMove, targetHexId);
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */       
/*      */       }
/* 3681 */       else if (!this.serverConnectionListener.hasValreiMapCreatureWithId(entityId))
/*      */       {
/* 3683 */         this.serverConnectionListener.addValreiMapCreatureEntity(entityId, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, timeToNextMove, targetHexId);
/*      */       
/*      */       }
/*      */       else
/*      */       {
/* 3688 */         this.serverConnectionListener.updateValreiMapCreatureEntity(entityId, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, timeToNextMove, targetHexId);
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/* 3694 */     else if (subCommand == 3) {
/*      */       
/* 3696 */       long entityId = bb.getLong();
/* 3697 */       int type = bb.getInt();
/* 3698 */       int newHexId = bb.getInt();
/*      */ 
/*      */ 
/*      */       
/* 3702 */       float bodyStr = bb.getFloat();
/* 3703 */       float bodySta = bb.getFloat();
/* 3704 */       float bodyCon = bb.getFloat();
/* 3705 */       float mindLog = bb.getFloat();
/* 3706 */       float mindSpe = bb.getFloat();
/* 3707 */       float soulStr = bb.getFloat();
/* 3708 */       float soulDep = bb.getFloat();
/*      */       
/* 3710 */       String collectibleNameToAdd = "";
/* 3711 */       int numberOfCollectibles = 0;
/* 3712 */       int numberOfSourceToken = 0;
/*      */ 
/*      */       
/* 3715 */       int count = bb.getInt();
/* 3716 */       for (int i = 0; i < count; i++) {
/*      */         
/* 3718 */         String collectibleName = readStringShortLength(bb);
/* 3719 */         int collectibleType = bb.getInt();
/*      */         
/* 3721 */         if (collectibleType == ValreiMap.EntityTypeCollectible) {
/*      */           
/* 3723 */           collectibleNameToAdd = collectibleName;
/* 3724 */           numberOfCollectibles++;
/*      */         }
/* 3726 */         else if (collectibleType == ValreiMap.EntityTypeSourceToken) {
/*      */           
/* 3728 */           numberOfSourceToken++;
/*      */         } 
/*      */       } 
/*      */       
/* 3732 */       this.serverConnectionListener.addValreiMapCreatureEntity(entityId, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, -1L, 0);
/*      */ 
/*      */     
/*      */     }
/* 3736 */     else if (subCommand == 2) {
/*      */       
/* 3738 */       long entityId = bb.getLong();
/* 3739 */       int type = bb.getInt();
/* 3740 */       int newHexId = bb.getInt();
/*      */ 
/*      */ 
/*      */       
/* 3744 */       float bodyStr = bb.getFloat();
/* 3745 */       float bodySta = bb.getFloat();
/* 3746 */       float bodyCon = bb.getFloat();
/* 3747 */       float mindLog = bb.getFloat();
/* 3748 */       float mindSpe = bb.getFloat();
/* 3749 */       float soulStr = bb.getFloat();
/* 3750 */       float soulDep = bb.getFloat();
/*      */       
/* 3752 */       String collectibleNameToAdd = "";
/* 3753 */       int numberOfCollectibles = 0;
/* 3754 */       int numberOfSourceToken = 0;
/*      */ 
/*      */       
/* 3757 */       int count = bb.getInt();
/* 3758 */       for (int i = 0; i < count; i++) {
/*      */         
/* 3760 */         String collectibleName = readStringShortLength(bb);
/* 3761 */         int collectibleType = bb.getInt();
/*      */         
/* 3763 */         if (collectibleType == ValreiMap.EntityTypeCollectible) {
/*      */           
/* 3765 */           collectibleNameToAdd = collectibleName;
/* 3766 */           numberOfCollectibles++;
/*      */         }
/* 3768 */         else if (collectibleType == ValreiMap.EntityTypeSourceToken) {
/*      */           
/* 3770 */           numberOfSourceToken++;
/*      */         } 
/*      */       } 
/*      */       
/* 3774 */       String demiGodName = readStringShortLength(bb);
/*      */       
/* 3776 */       this.serverConnectionListener.addValreiMapDemiGodEntity(entityId, demiGodName, newHexId, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, collectibleNameToAdd, numberOfCollectibles, numberOfSourceToken, -1L, 0);
/*      */     
/*      */     }
/* 3779 */     else if (subCommand == 1) {
/*      */       
/* 3781 */       long entityId = bb.getLong();
/* 3782 */       int type = bb.getInt();
/* 3783 */       int newHexId = bb.getInt();
/* 3784 */       String itemName = readStringShortLength(bb);
/*      */       
/* 3786 */       if (type == ValreiMap.EntityTypeCollectible)
/*      */       {
/* 3788 */         this.serverConnectionListener.addValreiCollectibleEntityToHex(newHexId, itemName, "");
/*      */       }
/* 3790 */       else if (type == ValreiMap.EntityTypeSourceToken)
/*      */       {
/* 3792 */         this.serverConnectionListener.addValreiSourceTokenEntityToHex(newHexId, "", "");
/*      */       }
/*      */     
/*      */     }
/* 3796 */     else if (subCommand == 4) {
/*      */       
/* 3798 */       long id = bb.getLong();
/* 3799 */       long timeToNextMove = bb.getLong();
/*      */       
/* 3801 */       this.serverConnectionListener.updateValreMapCreatureTimeToMove(id, timeToNextMove);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdItemCreationList(ByteBuffer bb) {
/* 3807 */     byte type = bb.get();
/*      */     
/* 3809 */     if (type == 0) {
/*      */ 
/*      */       
/* 3812 */       this.serverConnectionListener.clearItemListsForCreationWindow();
/*      */       
/* 3814 */       boolean isUnfinished = !(bb.get() == 0);
/* 3815 */       this.serverConnectionListener.setIsUnfinishedViewForCreationWindow(isUnfinished);
/*      */       
/* 3817 */       short numberOfCategorys = bb.getShort();
/*      */       
/* 3819 */       for (int j = 0; j < numberOfCategorys; j++) {
/*      */         
/* 3821 */         String categoryName = readStringByteLength(bb);
/* 3822 */         short numberOfItems = bb.getShort();
/*      */         
/* 3824 */         this.serverConnectionListener.setCurrentCategoryForCreationWindow(categoryName);
/*      */         
/* 3826 */         for (int i = 0; i < numberOfItems; i++) {
/*      */           
/* 3828 */           String itemName = readStringByteLength(bb);
/* 3829 */           short iconId = bb.getShort();
/* 3830 */           short procent = bb.getShort();
/* 3831 */           short actionId = bb.getShort();
/* 3832 */           this.serverConnectionListener.addCreationItem(itemName, procent, actionId, iconId);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3839 */       this.serverConnectionListener.sortCreationItemList();
/*      */     }
/* 3841 */     else if (type == 9) {
/*      */       
/* 3843 */       long fenceId = bb.getLong();
/*      */       
/* 3845 */       this.serverConnectionListener.requestStructureCreationList(fenceId);
/*      */     }
/* 3847 */     else if (type == 1) {
/*      */       
/* 3849 */       String name = readStringShortLength(bb);
/* 3850 */       long id = bb.getLong();
/* 3851 */       float quality = bb.getFloat();
/* 3852 */       float damage = bb.getFloat();
/* 3853 */       float weight = bb.getFloat();
/* 3854 */       short iconId = bb.getShort();
/*      */       
/* 3856 */       this.serverConnectionListener.addCreationGroundItem(name, id, quality, damage, weight, iconId, CreationFrame.ItemType.ITEM);
/*      */     }
/* 3858 */     else if (type == 7) {
/*      */       
/* 3860 */       String name = readStringByteLength(bb);
/* 3861 */       long id = bb.getLong();
/* 3862 */       float quality = -1.0F;
/* 3863 */       float damage = -1.0F;
/* 3864 */       float weight = -1.0F;
/* 3865 */       short iconId = bb.getShort();
/*      */       
/* 3867 */       this.serverConnectionListener.addCreationGroundItem(name, id, -1.0F, -1.0F, -1.0F, iconId, CreationFrame.ItemType.ITEM);
/*      */     }
/* 3869 */     else if (type == 8) {
/*      */       
/* 3871 */       long replaceWithId = bb.getLong();
/* 3872 */       String name = readStringShortLength(bb);
/* 3873 */       long id = bb.getLong();
/* 3874 */       float quality = bb.getFloat();
/* 3875 */       float damage = bb.getFloat();
/* 3876 */       float weight = -1.0F;
/* 3877 */       short iconId = bb.getShort();
/*      */       
/* 3879 */       this.serverConnectionListener.replaceCreationGroundItem(replaceWithId, name, id, quality, damage, -1.0F, iconId, CreationFrame.ItemType.FENCE);
/*      */     
/*      */     }
/* 3882 */     else if (type == 10) {
/*      */       
/* 3884 */       long replaceWithId = bb.getLong();
/* 3885 */       String name = readStringShortLength(bb);
/* 3886 */       long id = bb.getLong();
/* 3887 */       float quality = bb.getFloat();
/* 3888 */       float damage = bb.getFloat();
/* 3889 */       float weight = -1.0F;
/* 3890 */       short iconId = bb.getShort();
/*      */       
/* 3892 */       this.serverConnectionListener.replaceCreationGroundItem(replaceWithId, name, id, quality, damage, -1.0F, iconId, CreationFrame.ItemType.WALL);
/*      */     
/*      */     }
/* 3895 */     else if (type == 11) {
/*      */       
/* 3897 */       long replaceWithId = bb.getLong();
/* 3898 */       String name = readStringShortLength(bb);
/* 3899 */       long id = bb.getLong();
/* 3900 */       float quality = bb.getFloat();
/* 3901 */       float damage = bb.getFloat();
/* 3902 */       float weight = -1.0F;
/* 3903 */       short iconId = bb.getShort();
/*      */       
/* 3905 */       this.serverConnectionListener.replaceCreationGroundItem(replaceWithId, name, id, quality, damage, -1.0F, iconId, CreationFrame.ItemType.FLOOR_OR_ROOF);
/*      */     
/*      */     }
/* 3908 */     else if (type == 12) {
/*      */       
/* 3910 */       long replaceWithId = bb.getLong();
/* 3911 */       String name = readStringShortLength(bb);
/* 3912 */       long id = bb.getLong();
/* 3913 */       float quality = bb.getFloat();
/* 3914 */       float damage = bb.getFloat();
/* 3915 */       float weight = -1.0F;
/* 3916 */       short iconId = bb.getShort();
/*      */       
/* 3918 */       this.serverConnectionListener.replaceCreationGroundItem(replaceWithId, name, id, quality, damage, -1.0F, iconId, CreationFrame.ItemType.BRIDGEPART);
/*      */     
/*      */     }
/* 3921 */     else if (type == 5) {
/*      */       
/* 3923 */       boolean isFail = (bb.get() == 0);
/* 3924 */       this.serverConnectionListener.setActionResult(isFail);
/*      */     }
/* 3926 */     else if (type == 6) {
/*      */       
/* 3928 */       long id = bb.getLong();
/* 3929 */       float ql = bb.getFloat();
/* 3930 */       float weight = bb.getFloat();
/* 3931 */       float damage = bb.getFloat();
/*      */       
/* 3933 */       this.serverConnectionListener.updateCreationGroundItem(id, ql, weight, damage);
/*      */     }
/* 3935 */     else if (type == 2) {
/*      */       
/* 3937 */       long id = bb.getLong();
/* 3938 */       this.serverConnectionListener.removeCreationGroundItem(id);
/*      */     }
/* 3940 */     else if (type == 4) {
/*      */       
/* 3942 */       Map<Short, CreationListItem> categoryMap = new HashMap<>();
/* 3943 */       short numberOfCategorys = bb.getShort();
/* 3944 */       for (int i = 0; i < numberOfCategorys; i++) {
/*      */         
/* 3946 */         short categoryid = bb.getShort();
/* 3947 */         String categoryName = readStringShortLength(bb);
/* 3948 */         categoryMap.put(Short.valueOf(categoryid), new CreationListItem(categoryName, "", 0, (short)-1, categoryid, true));
/*      */       } 
/*      */ 
/*      */       
/* 3952 */       short numberofItems = bb.getShort();
/*      */       
/* 3954 */       this.serverConnectionListener.addCreationCategoryLists(categoryMap, numberofItems);
/*      */     }
/* 3956 */     else if (type == 3) {
/*      */       
/* 3958 */       short categoryId = bb.getShort();
/*      */ 
/*      */       
/* 3961 */       short iconId = bb.getShort();
/* 3962 */       String itemName = readStringShortLength(bb);
/* 3963 */       String skill = readStringShortLength(bb);
/*      */       
/* 3965 */       CreationListItem parentItem = new CreationListItem(itemName, skill, 0, iconId, categoryId, false);
/*      */ 
/*      */       
/* 3968 */       short sourceIconId = bb.getShort();
/* 3969 */       String sourceItemName = readStringShortLength(bb);
/* 3970 */       parentItem.addChild(new CreationListItem(sourceItemName, "", 1, sourceIconId, categoryId, false));
/*      */ 
/*      */       
/* 3973 */       short targetIconId = bb.getShort();
/* 3974 */       String targetItemName = readStringShortLength(bb);
/* 3975 */       parentItem.addChild(new CreationListItem(targetItemName, "", 1, targetIconId, categoryId, false));
/*      */       
/* 3977 */       short numberOfAdditonalItems = bb.getShort();
/* 3978 */       for (int k = 0; k < numberOfAdditonalItems; k++) {
/*      */         
/* 3980 */         short additionalTemplateId = bb.getShort();
/* 3981 */         String additionalItemName = readStringShortLength(bb);
/* 3982 */         short itemSize = bb.getShort();
/*      */         
/* 3984 */         parentItem.addChild(new CreationListItem(additionalItemName, "", itemSize, additionalTemplateId, categoryId, false));
/*      */       } 
/*      */ 
/*      */       
/* 3988 */       this.serverConnectionListener.addItemToCreationList(parentItem);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSendPlonk(ByteBuffer bb) {
/* 3994 */     short plonkId = bb.getShort();
/*      */     
/* 3996 */     this.serverConnectionListener.addPlonk(plonkId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSendWindowTypeData(ByteBuffer bb) {
/* 4001 */     byte type = bb.get();
/*      */     
/* 4003 */     if (type == 1) {
/*      */       
/* 4005 */       int id = bb.getInt();
/* 4006 */       String villageName = readStringShortLength(bb);
/* 4007 */       String creator = readStringShortLength(bb);
/* 4008 */       boolean isOnline = (bb.get() != 0);
/* 4009 */       String description = readStringShortLength(bb);
/*      */       
/* 4011 */       this.serverConnectionListener.addLookingForVillageItem(id, villageName, description, creator, isOnline);
/*      */     }
/* 4013 */     else if (type == 0) {
/*      */       
/* 4015 */       String description = readStringShortLength(bb);
/* 4016 */       this.serverConnectionListener.openaManageRecruitmentAdWindow(description);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAchievementList(ByteBuffer bb) {
/* 4022 */     int numach = bb.getInt();
/* 4023 */     for (int x = 0; x < numach; x++)
/*      */     {
/* 4025 */       this.serverConnectionListener.addToAchievementList(bb.getInt(), readStringByteLength(bb), readStringByteLength(bb), bb
/* 4026 */           .get(), bb.getLong(), bb.getInt());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdNewAchievement(ByteBuffer bb) {
/* 4032 */     this.serverConnectionListener.addAchievement((bb.get() == 1), (bb.get() == 1), bb.getInt(), readStringByteLength(bb), 
/* 4033 */         readStringByteLength(bb), bb.get(), bb.getLong(), bb.getInt());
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
/*      */   private void reallyHandleCmdPersonalGoalList(ByteBuffer bb) {
/* 4048 */     byte type = bb.get();
/* 4049 */     if (type == 1) {
/*      */       
/* 4051 */       byte tierId = bb.get();
/* 4052 */       boolean completed = (bb.get() == 1);
/* 4053 */       String tierName = readStringShortLength(bb);
/* 4054 */       String hoverString = readStringShortLength(bb);
/* 4055 */       this.serverConnectionListener.addJournalTier(tierId, tierName, hoverString, completed);
/*      */       
/* 4057 */       int numOfAchievements = bb.getInt();
/* 4058 */       for (int i = 0; i < numOfAchievements; i++)
/*      */       {
/* 4060 */         int achvId = bb.getInt();
/* 4061 */         String achievementName = readStringShortLength(bb);
/* 4062 */         String achievementHover = readStringShortLength(bb);
/* 4063 */         byte completionPercent = bb.get();
/* 4064 */         boolean achvCompleted = (completionPercent == -1);
/*      */         
/* 4066 */         this.serverConnectionListener.addJournalAchievement(tierId, achvId, achievementName, achievementHover, achvCompleted, completionPercent);
/*      */       }
/*      */     
/* 4069 */     } else if (type == 2) {
/*      */       
/* 4071 */       byte tierId = bb.get();
/* 4072 */       boolean completed = (bb.get() == 1);
/* 4073 */       String hoverString = readStringShortLength(bb);
/*      */       
/* 4075 */       this.serverConnectionListener.updateJournalTier(tierId, hoverString, completed);
/*      */     }
/* 4077 */     else if (type == 3) {
/*      */       
/* 4079 */       int achievementId = bb.getInt();
/* 4080 */       String achievementName = readStringShortLength(bb);
/* 4081 */       String achievementHover = readStringShortLength(bb);
/* 4082 */       byte completionPercent = bb.get();
/* 4083 */       boolean achvCompleted = (completionPercent == -1);
/*      */       
/* 4085 */       this.serverConnectionListener.updateJournalAchievement(achievementId, achievementName, achievementHover, achvCompleted, completionPercent);
/*      */     }
/* 4087 */     else if (type == 4) {
/*      */       
/* 4089 */       byte parentId = bb.get();
/* 4090 */       byte tutorialId = bb.get();
/* 4091 */       String name = readStringShortLength(bb);
/*      */       
/* 4093 */       this.serverConnectionListener.addJournalTutorial(parentId, tutorialId, name);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdWeatherUpdate(ByteBuffer bb) {
/* 4100 */     float cloudiness = bb.getFloat();
/*      */     
/* 4102 */     float fog = bb.getFloat();
/*      */     
/* 4104 */     float rain = bb.getFloat();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4109 */     float windRot = bb.getFloat();
/*      */     
/* 4111 */     float windPower = bb.getFloat();
/*      */     
/* 4113 */     this.serverConnectionListener.setWeather(cloudiness, fog, rain, windRot, windPower, 20.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdReconnect(ByteBuffer bb) {
/* 4118 */     String lServerIp = readStringByteLength(bb);
/* 4119 */     int serverPort = bb.getInt();
/* 4120 */     String sessionKey = readStringByteLength(bb);
/*      */     
/* 4122 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 4124 */       System.out.println("Received CMD_RECONNECT from server to " + lServerIp + ":" + serverPort);
/*      */     }
/*      */     
/* 4127 */     this.serverConnectionListener.reconnect();
/* 4128 */     reconn(lServerIp, serverPort, sessionKey, WurmClientBase.steamHandler.getSteamIdAsString());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdToggleSwitch(ByteBuffer bb) {
/* 4133 */     int toggle = bb.get() & 0xFF;
/* 4134 */     int value = bb.get() & 0xFF;
/* 4135 */     if (toggle == 100) {
/* 4136 */       this.serverConnectionListener.toggleArcheryMode(value);
/*      */     } else {
/* 4138 */       this.serverConnectionListener.setToggle(toggle, value);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void reallyHandleCmdClimb(ByteBuffer bb) {
/* 4143 */     boolean shouldClimb = (bb.get() != 0);
/* 4144 */     this.serverConnectionListener.setClimbing(shouldClimb);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStunned(ByteBuffer bb) {
/* 4149 */     this.serverConnectionListener.setStunned((bb.get() != 0));
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdDead() {
/* 4154 */     this.serverConnectionListener.setDead(true);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMoreItems(ByteBuffer bb) {
/* 4159 */     long inventoryWindowId = bb.getLong();
/* 4160 */     long parentId = bb.getLong();
/*      */     
/* 4162 */     this.serverConnectionListener.addFakeInventoryItem(inventoryWindowId, parentId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdEmpty(ByteBuffer bb) {
/* 4167 */     long inventoryWindowId = bb.getLong();
/* 4168 */     long parentId = bb.getLong();
/* 4169 */     this.serverConnectionListener.removeFakeInventoryItem(inventoryWindowId, parentId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCreatureLayer(ByteBuffer bb) {
/* 4174 */     long id = bb.getLong();
/* 4175 */     byte layer = bb.get();
/*      */     
/* 4177 */     this.serverConnectionListener.setCreatureLayer(id, layer);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdToggleClientFeature(ByteBuffer bb) {
/* 4182 */     int type = bb.get() & 0xFF;
/* 4183 */     int value = bb.get() & 0xFF;
/*      */     
/* 4185 */     this.serverConnectionListener.toggleClientFeature(type, value);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdBmlForm(ByteBuffer bb) {
/* 4191 */     int partNo = bb.get();
/* 4192 */     if (partNo == 1) {
/*      */ 
/*      */       
/* 4195 */       this.bmlId = bb.getShort();
/* 4196 */       this.bmlTitle = readStringByteLength(bb);
/*      */       
/* 4198 */       this.bmlWidth = bb.getShort();
/* 4199 */       this.bmlHeight = bb.getShort();
/* 4200 */       this.bmlX = bb.getFloat();
/* 4201 */       this.bmlY = bb.getFloat();
/*      */       
/* 4203 */       this.bmlResizeable = (bb.get() != 0);
/* 4204 */       this.bmlCloseable = (bb.get() != 0);
/*      */       
/* 4206 */       this.bmlRed = (bb.get() & 0xFF) / 255.0F;
/* 4207 */       this.bmlGreen = (bb.get() & 0xFF) / 255.0F;
/* 4208 */       this.bmlBlue = (bb.get() & 0xFF) / 255.0F;
/* 4209 */       this.bmlMaxParts = bb.get();
/* 4210 */       int bmlLength = bb.getShort() & 0xFFFF;
/* 4211 */       this.bmlContents = readStringGivenLength(bb, bmlLength);
/*      */     }
/*      */     else {
/*      */       
/* 4215 */       int bmlLength = bb.getShort() & 0xFFFF;
/* 4216 */       String contents = readStringGivenLength(bb, bmlLength);
/* 4217 */       this.bmlContents += contents;
/*      */     } 
/*      */     
/* 4220 */     if (partNo == this.bmlMaxParts) {
/* 4221 */       this.serverConnectionListener.showBMLForm(this.bmlId, this.bmlTitle, this.bmlWidth, this.bmlHeight, this.bmlX, this.bmlY, this.bmlCloseable, this.bmlResizeable, this.bmlRed, this.bmlGreen, this.bmlBlue, this.bmlContents);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAttachEffect(ByteBuffer bb) {
/* 4228 */     long wurmId = bb.getLong();
/* 4229 */     byte effectType = bb.get();
/*      */ 
/*      */     
/* 4232 */     byte data0 = bb.get();
/* 4233 */     byte data1 = bb.get();
/* 4234 */     byte data2 = bb.get();
/*      */ 
/*      */     
/* 4237 */     byte data3 = bb.get();
/*      */     
/* 4239 */     this.serverConnectionListener.attachEffect(wurmId, effectType, data0, data1, data2, data3);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUnattachEffect(ByteBuffer bb) {
/* 4244 */     long wurmId = bb.getLong();
/* 4245 */     byte effectType = bb.get();
/*      */ 
/*      */     
/* 4248 */     this.serverConnectionListener.unattachEffect(wurmId, effectType);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetEquipment(ByteBuffer bb) {
/* 4253 */     long wurmId = bb.getLong();
/* 4254 */     int slot = bb.get() & 0xFF;
/* 4255 */     String model = readStringShortLength(bb);
/*      */     
/* 4257 */     if (model.length() == 0) {
/* 4258 */       model = null;
/*      */     }
/* 4260 */     byte rarity = bb.get();
/*      */     
/* 4262 */     float red = bb.getFloat();
/* 4263 */     float green = bb.getFloat();
/* 4264 */     float blue = bb.getFloat();
/*      */     
/* 4266 */     float secondaryRed = bb.getFloat();
/* 4267 */     float secondaryGreen = bb.getFloat();
/* 4268 */     float secondaryBlue = bb.getFloat();
/* 4269 */     this.serverConnectionListener.setEquipment(wurmId, slot, model, rarity, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUseItem(ByteBuffer bb) {
/* 4274 */     long wurmId = bb.getLong();
/* 4275 */     String model = readStringShortLength(bb);
/* 4276 */     byte rarity = bb.get();
/*      */     
/* 4278 */     float red = bb.getFloat();
/* 4279 */     float green = bb.getFloat();
/* 4280 */     float blue = bb.getFloat();
/*      */     
/* 4282 */     float secondaryRed = bb.getFloat();
/* 4283 */     float secondaryGreen = bb.getFloat();
/* 4284 */     float secondaryBlue = bb.getFloat();
/* 4285 */     this.serverConnectionListener.useItem(wurmId, model, rarity, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStopUseItem(ByteBuffer bb) {
/* 4290 */     long wurmId = bb.getLong();
/*      */     
/* 4292 */     this.serverConnectionListener.useItem(wurmId, null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRepaint(ByteBuffer bb) {
/* 4297 */     long id = bb.getLong();
/*      */ 
/*      */     
/* 4300 */     float nr = (bb.get() & 0xFF) / 255.0F;
/* 4301 */     float ng = (bb.get() & 0xFF) / 255.0F;
/* 4302 */     float nb = (bb.get() & 0xFF) / 255.0F;
/* 4303 */     float na = (bb.get() & 0xFF) / 255.0F;
/* 4304 */     int paintType = bb.get() & 0xFF;
/*      */     
/* 4306 */     this.serverConnectionListener.repaint(id, nr, ng, nb, na, paintType);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdResize(ByteBuffer bb) {
/* 4311 */     long id = bb.getLong();
/* 4312 */     float xScale = (bb.get() & 0xFF) / 64.0F;
/* 4313 */     float yScale = (bb.get() & 0xFF) / 64.0F;
/* 4314 */     float hScale = (bb.get() & 0xFF) / 64.0F;
/*      */     
/* 4316 */     this.serverConnectionListener.resize(id, xScale, hScale, yScale);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRarity(ByteBuffer bb) {
/* 4321 */     long id = bb.getLong();
/* 4322 */     byte rarity = bb.get();
/* 4323 */     this.serverConnectionListener.setRarity(id, rarity);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStateDamage(ByteBuffer bb) {
/* 4328 */     long id = bb.getLong();
/*      */     
/* 4330 */     byte damage = bb.get();
/* 4331 */     this.serverConnectionListener.setDamageState(id, damage);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStateHousewallDamage(ByteBuffer bb) {
/* 4336 */     long houseId = bb.getLong();
/* 4337 */     long wallId = bb.getLong();
/* 4338 */     byte damage = bb.get();
/* 4339 */     this.serverConnectionListener.setDamageState(houseId, wallId, damage);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdClientQuit(ByteBuffer bb) {
/* 4345 */     String reason = readStringShortLength(bb);
/* 4346 */     if (reason.length() == 0) {
/* 4347 */       reason = "Server requested client quit.";
/*      */     }
/* 4349 */     boolean requested = (bb.get() > 0);
/*      */     
/* 4351 */     if (requested) {
/*      */       
/* 4353 */       System.out.println("Quit confirmed, closing client. (This is usually from going to sleep.)");
/* 4354 */       WurmClientBase.performShutdown();
/*      */     }
/*      */     else {
/*      */       
/* 4358 */       throw GameCrashedException.forDisconnect(reason);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAttachCreature(ByteBuffer bb) {
/* 4364 */     long source = bb.getLong();
/*      */     
/* 4366 */     long target = bb.getLong();
/*      */     
/* 4368 */     float xOffset = bb.getFloat();
/* 4369 */     float yOffset = bb.getFloat();
/* 4370 */     float hOffset = bb.getFloat();
/*      */     
/* 4372 */     byte placeId = 0;
/* 4373 */     if (bb.hasRemaining())
/*      */     {
/* 4375 */       placeId = bb.get();
/*      */     }
/*      */     
/* 4378 */     this.serverConnectionListener.attachCreature(source, target, xOffset, yOffset, hOffset, placeId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetVehicleController(ByteBuffer bb) {
/* 4383 */     long source = bb.getLong();
/*      */     
/* 4385 */     long target = bb.getLong();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4391 */     float xOffset = bb.getFloat();
/* 4392 */     float yOffset = bb.getFloat();
/* 4393 */     float hOffset = bb.getFloat();
/* 4394 */     float maxDepth = bb.getFloat();
/* 4395 */     float maxHeight = bb.getFloat();
/* 4396 */     float maxHeightDiff = bb.getFloat();
/* 4397 */     float vehicleRotation = bb.getFloat();
/*      */     
/* 4399 */     byte placeId = 0;
/* 4400 */     if (bb.hasRemaining())
/*      */     {
/* 4402 */       placeId = bb.get();
/*      */     }
/* 4404 */     this.serverConnectionListener.setVehicleController(source, target, xOffset, yOffset, hOffset, maxDepth, maxHeight, maxHeightDiff, vehicleRotation, placeId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdPlayAnimation(ByteBuffer bb) {
/* 4414 */     long creature = bb.getLong();
/* 4415 */     String animationName = readStringByteLength(bb);
/* 4416 */     boolean looping = (bb.get() != 0);
/* 4417 */     boolean freeze = (bb.get() != 0);
/* 4418 */     this.serverConnectionListener.playAnimation(creature, animationName, looping, freeze);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetWater(ByteBuffer bb) {
/* 4423 */     int tilex = bb.getShort() & 0xFFFF;
/* 4424 */     int tiley = bb.getShort() & 0xFFFF;
/* 4425 */     int layer = bb.get();
/* 4426 */     int height = bb.getShort() & 0xFFFF;
/*      */     
/* 4428 */     this.serverConnectionListener.setWater(tilex, tiley, layer, height);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAnimationWithTarget(ByteBuffer bb) {
/* 4437 */     long creature = bb.getLong();
/* 4438 */     String animationName = readStringByteLength(bb);
/* 4439 */     boolean looping = (bb.get() != 0);
/* 4440 */     boolean freeze = (bb.get() != 0);
/* 4441 */     long targetItem = bb.getLong();
/*      */     
/* 4443 */     this.serverConnectionListener.playAnimationWithTargetItem(creature, animationName, looping, freeze, targetItem);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetStance(ByteBuffer bb) {
/* 4448 */     long creature = bb.getLong();
/* 4449 */     byte stance = bb.get();
/*      */     
/* 4451 */     this.serverConnectionListener.setStance(creature, stance);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetFightStyle(ByteBuffer bb) {
/* 4456 */     this.serverConnectionListener.setFightStyle(bb.get());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSetGroundOffset(ByteBuffer bb) {
/* 4461 */     this.serverConnectionListener.setGroundOffset(bb.getInt(), (bb.get() != 0));
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdWindImpact(ByteBuffer bb) {
/* 4466 */     this.serverConnectionListener.setWindImpact(bb.get());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMountSpeed(ByteBuffer bb) {
/* 4471 */     this.serverConnectionListener.setMountSpeed(bb.getShort());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRotate(ByteBuffer bb) {
/* 4476 */     this.serverConnectionListener.setRotation(bb.getLong(), bb.getFloat());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdProjectile(ByteBuffer bb) {
/* 4481 */     byte type = bb.get();
/*      */     
/* 4483 */     if (type == -1) {
/*      */       
/* 4485 */       byte realType = bb.get();
/* 4486 */       String modelName = readStringByteLength(bb);
/* 4487 */       String name = readStringByteLength(bb);
/* 4488 */       long id = bb.getLong();
/* 4489 */       byte material = bb.get();
/*      */       
/* 4491 */       Vector3f startingPosition = new Vector3f(bb.getFloat(), bb.getFloat(), bb.getFloat());
/* 4492 */       Vector3f startingVelocity = new Vector3f(bb.getFloat(), bb.getFloat(), bb.getFloat());
/* 4493 */       Vector3f endingPosition = new Vector3f(bb.getFloat(), bb.getFloat(), bb.getFloat());
/*      */       
/* 4495 */       float rotation = bb.getFloat();
/* 4496 */       byte layer = bb.get();
/*      */       
/* 4498 */       this.serverConnectionListener.addNewProjectile(id, realType, modelName, name, material, startingPosition, startingVelocity, endingPosition, rotation, layer);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 4503 */       String modelName = readStringByteLength(bb);
/* 4504 */       String name = readStringByteLength(bb);
/* 4505 */       long id = bb.getLong();
/* 4506 */       byte material = bb.get();
/*      */       
/* 4508 */       this.serverConnectionListener.addProjectile(id, type, modelName, name, material, bb.getFloat(), bb.getFloat(), bb
/* 4509 */           .getFloat(), bb.getFloat(), bb.get(), bb.getFloat(), bb.getFloat(), bb.getFloat(), bb.getLong(), bb.getLong(), bb
/* 4510 */           .getFloat(), bb.getFloat());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAvailableServer(ByteBuffer bb) {
/* 4516 */     byte dir = bb.get();
/* 4517 */     byte availState = bb.get();
/* 4518 */     this.serverConnectionListener.setAvailableServer(dir, (availState > 0));
/* 4519 */     sendAvailServer(dir, availState);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdNewFace(ByteBuffer bb) {
/* 4524 */     this.serverConnectionListener.setNewFace(bb.getLong(), bb.getLong());
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCustomizeFace(ByteBuffer bb) {
/* 4529 */     long oldFaceId = bb.getLong();
/* 4530 */     long mirrorItemId = bb.getLong();
/* 4531 */     this.serverConnectionListener.openFaceCustomization(oldFaceId, mirrorItemId);
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAck(ByteBuffer bb) {
/* 4536 */     float xpos = bb.getFloat();
/* 4537 */     float ypos = bb.getFloat();
/* 4538 */     long now = System.currentTimeMillis();
/* 4539 */     long toremove = -1L;
/* 4540 */     for (Iterator<Map.Entry<Long, float[]>> it = movelog.entrySet().iterator(); it.hasNext(); ) {
/*      */       
/* 4542 */       Map.Entry<Long, float[]> entry = it.next();
/*      */       
/* 4544 */       float[] moves = entry.getValue();
/* 4545 */       float x = moves[0];
/* 4546 */       if (x == xpos) {
/*      */         
/* 4548 */         float y = moves[1];
/* 4549 */         if (y == ypos) {
/*      */           
/* 4551 */           toremove = ((Long)entry.getKey()).longValue();
/* 4552 */           long roundtrip = now - toremove;
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 4560 */     if (toremove != -1L) {
/* 4561 */       movelog.remove(Long.valueOf(toremove));
/*      */     }
/*      */   }
/*      */   
/*      */   private void reallyHandleCmdSteamAuth(ByteBuffer bb) {
/* 4566 */     this.steamAuthenticateSucces = (bb.get() != 0);
/*      */     
/* 4568 */     this.steamAuthenticateFailedMessage = readStringShortLength(bb);
/*      */     
/* 4570 */     if (!this.isReconnecting) {
/*      */       
/* 4572 */       this.isConnecting = false;
/*      */     }
/*      */     else {
/*      */       
/* 4576 */       this.reconnectingWaitingSteam = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddSpellEffect(ByteBuffer bb) {
/* 4582 */     long id = bb.getLong();
/* 4583 */     String lName = readStringByteLength(bb);
/* 4584 */     byte type = bb.get();
/* 4585 */     byte effectType = bb.get();
/* 4586 */     byte influence = bb.get();
/* 4587 */     int duration = bb.getInt();
/* 4588 */     float power = bb.getFloat();
/*      */     
/* 4590 */     this.serverConnectionListener.addSpellEffect(id, lName, type, effectType, influence, duration, power);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdStatusEffectBar(ByteBuffer bb) {
/* 4598 */     byte type = bb.get();
/*      */     
/* 4600 */     if (type == 0) {
/*      */       
/* 4602 */       long id = bb.getLong();
/* 4603 */       int typeId = bb.getInt();
/* 4604 */       int duration = bb.getInt();
/* 4605 */       String name = "";
/* 4606 */       if (bb.hasRemaining())
/*      */       {
/* 4608 */         name = readStringByteLength(bb);
/*      */       }
/* 4610 */       this.serverConnectionListener.addStatusEffect(id, typeId, duration, name);
/*      */     }
/* 4612 */     else if (type == 1) {
/*      */       
/* 4614 */       long id = bb.getLong();
/* 4615 */       this.serverConnectionListener.removeStatusEffect(id);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveSpellEffect(ByteBuffer bb) {
/* 4624 */     long id = bb.getLong();
/*      */     
/* 4626 */     this.serverConnectionListener.removeSpellEffect(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddTileEffect(ByteBuffer bb) {
/* 4634 */     int tilex = bb.getShort() & 0xFFFF;
/* 4635 */     int tiley = bb.getShort() & 0xFFFF;
/* 4636 */     int layer = bb.get();
/* 4637 */     byte type = bb.get();
/* 4638 */     int heightOffset = bb.getShort() & 0xFFFF;
/* 4639 */     boolean loop = ((bb.get() & 0x1) == 1);
/* 4640 */     int floorLevel = bb.get();
/*      */     
/* 4642 */     this.serverConnectionListener.addTileEffect(tilex, tiley, layer, type, loop, floorLevel, heightOffset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveTileEffect(ByteBuffer bb) {
/* 4650 */     int tilex = bb.getShort() & 0xFFFF;
/* 4651 */     int tiley = bb.getShort() & 0xFFFF;
/* 4652 */     int layer = bb.get();
/*      */     
/* 4654 */     this.serverConnectionListener.removeTileEffect(tilex, tiley, layer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdMissionState(ByteBuffer bb) {
/* 4662 */     long wurmid = bb.getLong();
/* 4663 */     String name = readStringByteLength(bb);
/* 4664 */     String description = readStringShortLength(bb);
/* 4665 */     String creator = readStringByteLength(bb);
/*      */ 
/*      */     
/* 4668 */     long startTime = bb.getLong();
/*      */     
/* 4670 */     long endedTime = bb.getLong();
/*      */ 
/*      */     
/* 4673 */     long expireDate = bb.getLong();
/*      */     
/* 4675 */     boolean restartable = (bb.get() == 1);
/* 4676 */     float state = bb.getFloat();
/*      */     
/* 4678 */     byte difficulty = bb.get();
/* 4679 */     String rewards = readStringShortLength(bb);
/*      */     
/* 4681 */     this.serverConnectionListener.addMissionState(wurmid, name, creator, description, startTime, endedTime, expireDate, state, restartable, difficulty, rewards);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveMissionState(ByteBuffer bb) {
/* 4690 */     long widToRemove = bb.getLong();
/* 4691 */     this.serverConnectionListener.removeMissionState(widToRemove);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdItemModelName(ByteBuffer bb) {
/* 4699 */     int itemId = bb.getInt();
/* 4700 */     String modelName = readStringByteLength(bb);
/* 4701 */     this.serverConnectionListener.addTemplateItem(itemId, modelName);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddClothing(ByteBuffer bb) {
/* 4709 */     long wurmId = bb.getLong();
/* 4710 */     int itemId = bb.getInt();
/* 4711 */     byte bodyPart = bb.get();
/* 4712 */     boolean hasColour = (bb.get() != 0);
/*      */     
/* 4714 */     float red = 0.0F;
/* 4715 */     float green = 0.0F;
/* 4716 */     float blue = 0.0F;
/* 4717 */     float secondaryRed = 0.0F;
/* 4718 */     float secondaryGreen = 0.0F;
/* 4719 */     float secondaryBlue = 0.0F;
/*      */     
/* 4721 */     if (hasColour) {
/*      */       
/* 4723 */       red = bb.getFloat();
/* 4724 */       green = bb.getFloat();
/* 4725 */       blue = bb.getFloat();
/* 4726 */       secondaryRed = bb.getFloat();
/* 4727 */       secondaryGreen = bb.getFloat();
/* 4728 */       secondaryBlue = bb.getFloat();
/*      */     } 
/*      */     
/* 4731 */     byte material = bb.get();
/* 4732 */     byte rarity = bb.get();
/*      */     
/* 4734 */     this.serverConnectionListener.addClothing(wurmId, itemId, bodyPart, hasColour, red, green, blue, secondaryRed, secondaryGreen, secondaryBlue, material, rarity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveClothing(ByteBuffer bb) {
/* 4742 */     long wurmId = bb.getLong();
/* 4743 */     byte bodyPart = bb.get();
/* 4744 */     this.serverConnectionListener.removeClothing(wurmId, bodyPart);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdAddHorseItem(ByteBuffer bb) {
/* 4752 */     long wurmId = bb.getLong();
/* 4753 */     int itemId = bb.getInt();
/* 4754 */     byte material = bb.get();
/* 4755 */     byte slot = bb.get();
/* 4756 */     byte aux = bb.get();
/* 4757 */     this.serverConnectionListener.addMountItem(wurmId, itemId, material, slot, aux);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdRemoveHorseItem(ByteBuffer bb) {
/* 4765 */     long wurmId = bb.getLong();
/* 4766 */     int itemId = bb.getInt();
/* 4767 */     byte slot = bb.get();
/* 4768 */     this.serverConnectionListener.removeMountItem(wurmId, itemId, slot);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdLogin(ByteBuffer bb) {
/* 4776 */     this.loggedIn = (bb.get() != 0);
/* 4777 */     this.isConnecting = false;
/* 4778 */     this.loginStatus = readStringShortLength(bb);
/*      */     
/* 4780 */     int layer = bb.get();
/*      */     
/* 4782 */     long wurmTimeSeconds = bb.getLong();
/* 4783 */     long serverTimeMillis = bb.getLong();
/* 4784 */     float yRot = bb.getFloat();
/* 4785 */     float x = bb.getFloat();
/* 4786 */     float y = bb.getFloat();
/* 4787 */     float h = bb.getFloat();
/*      */     
/* 4789 */     String model = readStringShortLength(bb);
/* 4790 */     byte power = bb.get();
/* 4791 */     this.isDev = (power == 1);
/* 4792 */     this.canFly = (power == 1 || power == 2);
/* 4793 */     byte commandType = bb.get();
/*      */     
/* 4795 */     int retryInSeconds = bb.getShort();
/*      */     
/* 4797 */     long face = bb.getLong();
/* 4798 */     byte kingdomId = bb.get();
/* 4799 */     int teleportCounter = bb.getInt();
/*      */     
/* 4801 */     byte bloodKingdom = bb.get();
/* 4802 */     long bridgeId = bb.getLong();
/* 4803 */     float groundOffset = bb.getFloat();
/* 4804 */     int worldSize = bb.getInt();
/* 4805 */     if (this.loggedIn) {
/*      */       
/* 4807 */       this.serverConnectionListener.loginResult(this.loginStatus, model, x, y, h, yRot, layer, wurmTimeSeconds, serverTimeMillis, commandType, kingdomId, teleportCounter, bloodKingdom, bridgeId, groundOffset, worldSize);
/*      */       
/* 4809 */       this.serverConnectionListener.setNewFace(-1L, face);
/*      */     }
/*      */     else {
/*      */       
/* 4813 */       this.retryIn = retryInSeconds;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdLoginFailure(ByteBuffer bb) {
/* 4822 */     this.loggedIn = false;
/* 4823 */     this.isConnecting = false;
/* 4824 */     this.loginStatus = readStringShortLength(bb);
/*      */ 
/*      */     
/* 4827 */     this.retryIn = bb.getShort();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdSleepBonusInfo(ByteBuffer bb) {
/* 4835 */     byte status = bb.get();
/*      */     
/* 4837 */     int secondsLeft = bb.getInt();
/*      */     
/* 4839 */     this.serverConnectionListener.updateSleepBonusInfo(status, secondsLeft);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleTargetStatus(ByteBuffer bb) {
/* 4847 */     long targetId = bb.getLong();
/* 4848 */     byte type = bb.get();
/* 4849 */     float status = bb.getFloat();
/* 4850 */     this.serverConnectionListener.updateTargetStatus(targetId, type, status);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdUpdateFriendsList(ByteBuffer bb) {
/* 4858 */     int playerstatus = bb.get();
/*      */ 
/*      */     
/* 4861 */     if (!bb.hasRemaining() && playerstatus == PlayerOnlineStatus.DELETE_ME.getId()) {
/* 4862 */       this.serverConnectionListener.clearFriendsList();
/*      */     } else {
/*      */       
/* 4865 */       String playername = readStringByteLength(bb);
/* 4866 */       long lastseen = bb.getLong();
/* 4867 */       String playerserver = readStringByteLength(bb);
/*      */       
/* 4869 */       boolean hasNote = bb.hasRemaining();
/* 4870 */       String note = "";
/* 4871 */       if (hasNote) {
/* 4872 */         note = readStringByteLength(bb);
/*      */       }
/* 4874 */       this.serverConnectionListener.updateFriendList(playername, playerstatus, lastseen, playerserver, hasNote, note);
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
/*      */   private void reallyHandleCmdTicketAdd(ByteBuffer bb) {
/* 4887 */     int numrecords = bb.getInt();
/* 4888 */     if (numrecords == 0)
/* 4889 */       this.serverConnectionListener.clearSupportTickets(); 
/* 4890 */     for (int i = 0; i < numrecords; i++) {
/*      */       
/* 4892 */       long ticketNo = bb.getLong();
/* 4893 */       byte ticketGroupId = bb.get();
/* 4894 */       String message = readStringByteLength(bb);
/* 4895 */       byte colourCode = bb.get();
/* 4896 */       String description = readStringShortLength(bb);
/* 4897 */       this.serverConnectionListener.updateSupportTicket(ticketNo, TicketGroup.ticketGroupFromId(ticketGroupId), description, message, colourCode);
/*      */       
/* 4899 */       int numActions = bb.get();
/* 4900 */       for (int j = 0; j < numActions; j++) {
/*      */         
/* 4902 */         int actionNo = bb.getInt();
/* 4903 */         String msg = readStringByteLength(bb);
/* 4904 */         String desc = readStringByteLength(bb);
/* 4905 */         this.serverConnectionListener.updateSupportTicketData(ticketNo, actionNo, msg, desc);
/*      */       } 
/*      */     }  } private void reallyHandleCmdPermissions(ByteBuffer bb) { int j; long playerId; int qId; byte flags; String errorMessage; boolean canGoBack; String playerName; boolean isOwner, canChangeOwner, isManaged, managedEnabled; String objectType, objectName, ownerName, mayManageText, mayManageHover, warningText, messageOnTick, questionOnTick, messageUnTick, questionUnTick, allowAlliesText, allowCitizensText, allowKingdomText, allowEveryoneText, allowRolePermissionText; int numcols; String[] header1, header2, hover; int i, numtrusted; String[] trusted; long[] tIds; int k, numfriends; String[] friends; long[] fIds; int m, numcitizens;
/*      */     String mySettlement, citizens[];
/*      */     long[] cIds;
/*      */     int n, numpermitted;
/*      */     String[] permitted;
/*      */     long[] pIds;
/*      */     boolean[][] allowed;
/*      */     int i1;
/* 4915 */     byte type = bb.get();
/* 4916 */     switch (type) {
/*      */ 
/*      */       
/*      */       case 0:
/* 4920 */         j = bb.getInt();
/* 4921 */         flags = bb.get();
/* 4922 */         canGoBack = ((flags & 0x1) != 0);
/* 4923 */         isOwner = ((flags & 0x2) != 0);
/* 4924 */         canChangeOwner = ((flags & 0x4) != 0);
/* 4925 */         isManaged = ((flags & 0x8) != 0);
/* 4926 */         managedEnabled = ((flags & 0x10) != 0);
/*      */         
/* 4928 */         objectType = readStringByteLength(bb);
/* 4929 */         objectName = readStringByteLength(bb);
/* 4930 */         ownerName = readStringByteLength(bb);
/* 4931 */         mayManageText = readStringByteLength(bb);
/* 4932 */         mayManageHover = readStringByteLength(bb);
/* 4933 */         warningText = readStringByteLength(bb);
/* 4934 */         messageOnTick = readStringByteLength(bb);
/* 4935 */         questionOnTick = readStringByteLength(bb);
/* 4936 */         messageUnTick = readStringByteLength(bb);
/* 4937 */         questionUnTick = readStringByteLength(bb);
/* 4938 */         allowAlliesText = readStringByteLength(bb);
/* 4939 */         allowCitizensText = readStringByteLength(bb);
/* 4940 */         allowKingdomText = readStringByteLength(bb);
/* 4941 */         allowEveryoneText = readStringByteLength(bb);
/* 4942 */         allowRolePermissionText = readStringByteLength(bb);
/*      */ 
/*      */         
/* 4945 */         numcols = bb.getInt();
/* 4946 */         header1 = new String[numcols];
/* 4947 */         header2 = new String[numcols];
/* 4948 */         hover = new String[numcols];
/* 4949 */         for (i = 0; i < numcols; i++) {
/*      */           
/* 4951 */           header1[i] = readStringByteLength(bb);
/* 4952 */           header2[i] = readStringByteLength(bb);
/* 4953 */           hover[i] = readStringByteLength(bb);
/*      */         } 
/*      */         
/* 4956 */         numtrusted = bb.getInt();
/* 4957 */         trusted = new String[numtrusted];
/* 4958 */         tIds = new long[numtrusted];
/*      */         
/* 4960 */         for (k = 0; k < numtrusted; k++) {
/*      */           
/* 4962 */           trusted[k] = readStringByteLength(bb);
/* 4963 */           tIds[k] = bb.getLong();
/*      */         } 
/*      */         
/* 4966 */         numfriends = bb.getInt();
/* 4967 */         friends = new String[numfriends];
/* 4968 */         fIds = new long[numfriends];
/*      */         
/* 4970 */         for (m = 0; m < numfriends; m++) {
/*      */           
/* 4972 */           friends[m] = readStringByteLength(bb);
/* 4973 */           fIds[m] = bb.getLong();
/*      */         } 
/*      */         
/* 4976 */         numcitizens = bb.getInt();
/* 4977 */         mySettlement = "";
/* 4978 */         if (numcitizens > 0)
/* 4979 */           mySettlement = readStringByteLength(bb); 
/* 4980 */         citizens = new String[numcitizens];
/* 4981 */         cIds = new long[numcitizens];
/*      */         
/* 4983 */         for (n = 0; n < numcitizens; n++) {
/*      */           
/* 4985 */           citizens[n] = readStringByteLength(bb);
/* 4986 */           cIds[n] = bb.getLong();
/*      */         } 
/*      */         
/* 4989 */         numpermitted = bb.getInt();
/* 4990 */         permitted = new String[numpermitted];
/* 4991 */         pIds = new long[numpermitted];
/* 4992 */         allowed = new boolean[numpermitted][numcols];
/*      */         
/* 4994 */         for (i1 = 0; i1 < numpermitted; i1++) {
/*      */           
/* 4996 */           permitted[i1] = readStringByteLength(bb);
/* 4997 */           pIds[i1] = bb.getLong();
/* 4998 */           for (int i2 = 0; i2 < numcols; i2++)
/*      */           {
/* 5000 */             allowed[i1][i2] = (bb.get() != 0);
/*      */           }
/*      */         } 
/*      */         
/* 5004 */         this.serverConnectionListener.setupPermissionsManagement(j, objectType, objectName, ownerName, canGoBack, isOwner, canChangeOwner, isManaged, managedEnabled, mayManageText, mayManageHover, warningText, messageOnTick, questionOnTick, messageUnTick, questionUnTick, allowAlliesText, allowCitizensText, allowKingdomText, allowEveryoneText, allowRolePermissionText, header1, header2, hover, trusted, tIds, friends, fIds, mySettlement, citizens, cIds, permitted, pIds, allowed);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/* 5016 */         playerId = bb.getLong();
/* 5017 */         playerName = readStringByteLength(bb);
/* 5018 */         this.serverConnectionListener.permissionsManuallyAddReply(playerName, playerId);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/* 5025 */         qId = bb.getInt();
/* 5026 */         errorMessage = readStringByteLength(bb);
/* 5027 */         this.serverConnectionListener.permissionsApplyChangeFail(qId, errorMessage);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 4:
/* 5033 */         this.serverConnectionListener.permissionsHide();
/*      */         break;
/*      */     }  }
/*      */   
/*      */   private void reallyHandleCmdShowDeedPlan(ByteBuffer bb) {
/*      */     int qId;
/*      */     String deedName;
/*      */     int tokenX, tokenY, startX, startY, endX, endY, perimSize;
/* 5041 */     byte type = bb.get();
/* 5042 */     switch (type) {
/*      */ 
/*      */       
/*      */       case 0:
/* 5046 */         qId = bb.getInt();
/* 5047 */         deedName = readStringByteLength(bb);
/* 5048 */         tokenX = bb.getInt();
/* 5049 */         tokenY = bb.getInt();
/* 5050 */         startX = bb.getInt();
/* 5051 */         startY = bb.getInt();
/* 5052 */         endX = bb.getInt();
/* 5053 */         endY = bb.getInt();
/* 5054 */         perimSize = bb.getInt();
/* 5055 */         this.serverConnectionListener.showDeedPlan(qId, deedName, tokenX, tokenY, startX, startY, endX, endY, perimSize);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdCookbook(ByteBuffer bb) {
/*      */     byte chunk;
/*      */     Recipe recipe;
/*      */     short recipeId;
/*      */     boolean isFavourite;
/*      */     String notes;
/* 5069 */     byte type = bb.get();
/* 5070 */     switch (type) {
/*      */ 
/*      */       
/*      */       case 0:
/* 5074 */         chunk = bb.get();
/* 5075 */         if (chunk == 1) {
/*      */ 
/*      */           
/* 5078 */           int rno = bb.getShort();
/* 5079 */           for (int x = 0; x < rno; x++) {
/*      */             
/* 5081 */             short s1 = bb.getShort();
/* 5082 */             String recipeName = readStringByteLength(bb);
/* 5083 */             boolean isKnown = (bb.get() != 0);
/* 5084 */             byte colourCode = bb.get();
/* 5085 */             short imageNumber = bb.getShort();
/* 5086 */             boolean isLootable = (bb.get() != 0);
/* 5087 */             boolean bool1 = (bb.get() != 0);
/* 5088 */             String str1 = readStringByteLength(bb);
/* 5089 */             this.serverConnectionListener.addRecipe(s1, recipeName, isKnown, colourCode, imageNumber, isLootable, bool1, str1);
/*      */           } 
/*      */           
/* 5092 */           this.serverConnectionListener.showList();
/*      */         } 
/* 5094 */         while (bb.hasRemaining()) {
/*      */           
/* 5096 */           Recipe recipe1 = readRecipe(bb);
/* 5097 */           this.serverConnectionListener.addRecipe(recipe1);
/*      */         } 
/*      */         break;
/*      */ 
/*      */       
/*      */       case 1:
/* 5103 */         recipe = readRecipe(bb);
/* 5104 */         this.serverConnectionListener.addRecipe(recipe);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 2:
/* 5109 */         recipeId = bb.getShort();
/* 5110 */         isFavourite = (bb.get() != 0);
/* 5111 */         this.serverConnectionListener.changeRecipeFavourite(recipeId, isFavourite);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 3:
/* 5116 */         recipeId = bb.getShort();
/* 5117 */         notes = readStringByteLength(bb);
/* 5118 */         this.serverConnectionListener.changeRecipeNotes(recipeId, notes);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdWaystone(ByteBuffer bb) {
/* 5129 */     long id = bb.getLong();
/* 5130 */     byte count = bb.get();
/* 5131 */     byte[] dirs = new byte[count];
/* 5132 */     byte[] glows = new byte[count];
/* 5133 */     String[] villages = new String[count];
/* 5134 */     int[] distances = new int[count];
/* 5135 */     for (int x = 0; x < count; x++) {
/*      */       
/* 5137 */       dirs[x] = bb.get();
/* 5138 */       glows[x] = bb.get();
/* 5139 */       villages[x] = readStringByteLength(bb);
/* 5140 */       distances[x] = bb.getShort() & 0xFFFF;
/*      */     } 
/*      */     
/* 5143 */     this.serverConnectionListener.setWaystoneData(id, dirs, glows, villages, distances); } private void reallyHandleCmdShowLinks(ByteBuffer bb) { byte count, protectedCount;
/*      */     int[] xs, ys;
/*      */     boolean[] onSurfaces;
/*      */     long[] bridgeIds;
/*      */     byte[] floorLevels;
/*      */     int i;
/*      */     byte[] glow;
/*      */     int x, j;
/* 5151 */     byte type = bb.get();
/* 5152 */     switch (type) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 0:
/* 5161 */         count = bb.get();
/* 5162 */         xs = new int[count];
/* 5163 */         ys = new int[count];
/* 5164 */         onSurfaces = new boolean[count];
/* 5165 */         bridgeIds = new long[count];
/* 5166 */         floorLevels = new byte[count];
/* 5167 */         for (i = 0; i < count; i++) {
/*      */           
/* 5169 */           xs[i] = bb.getShort() & 0xFFFF;
/* 5170 */           ys[i] = bb.getShort() & 0xFFFF;
/* 5171 */           onSurfaces[i] = (bb.get() != 0);
/* 5172 */           bridgeIds[i] = bb.getLong();
/* 5173 */           floorLevels[i] = bb.get();
/*      */         } 
/*      */         
/* 5176 */         glow = new byte[8];
/* 5177 */         for (j = 0; j < 8; j++)
/*      */         {
/* 5179 */           glow[j] = bb.get();
/*      */         }
/* 5181 */         this.serverConnectionListener.setLinks(count, xs, ys, onSurfaces, bridgeIds, floorLevels, glow);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/* 5189 */         protectedCount = bb.get();
/* 5190 */         xs = new int[protectedCount];
/* 5191 */         ys = new int[protectedCount];
/* 5192 */         onSurfaces = new boolean[protectedCount];
/* 5193 */         bridgeIds = new long[protectedCount];
/* 5194 */         floorLevels = new byte[protectedCount];
/* 5195 */         for (x = 0; x < protectedCount; x++) {
/*      */           
/* 5197 */           xs[x] = bb.getShort() & 0xFFFF;
/* 5198 */           ys[x] = bb.getShort() & 0xFFFF;
/* 5199 */           onSurfaces[x] = (bb.get() != 0);
/* 5200 */           bridgeIds[x] = bb.getLong();
/* 5201 */           floorLevels[x] = bb.get();
/*      */         } 
/* 5203 */         this.serverConnectionListener.setLinksProtection(protectedCount, xs, ys, onSurfaces, bridgeIds, floorLevels);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 1:
/* 5208 */         this.serverConnectionListener.hideLinks();
/*      */         break;
/*      */     }  }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdValreiFight(ByteBuffer bb) {
/* 5216 */     byte type = bb.get();
/*      */     
/* 5218 */     if (type == 0) {
/*      */       
/* 5220 */       int totalPages = bb.getInt();
/* 5221 */       int listPage = bb.getInt();
/* 5222 */       byte fightsCount = bb.get();
/*      */       
/* 5224 */       long[] fightIds = new long[fightsCount];
/* 5225 */       String[] fightTitles = new String[fightsCount];
/* 5226 */       for (int i = 0; i < fightsCount; i++) {
/*      */         
/* 5228 */         fightIds[i] = bb.getLong();
/* 5229 */         fightTitles[i] = readStringShortLength(bb);
/*      */       } 
/*      */       
/* 5232 */       this.serverConnectionListener.updateValreiFightList(fightIds, fightTitles);
/*      */     }
/* 5234 */     else if (type == 1) {
/*      */       
/* 5236 */       long fightId = bb.getLong();
/* 5237 */       long fightTime = bb.getLong();
/*      */       
/* 5239 */       long fighter1 = bb.getLong();
/* 5240 */       String fighterName1 = readStringByteLength(bb);
/* 5241 */       long fighter2 = bb.getLong();
/* 5242 */       String fighterName2 = readStringByteLength(bb);
/*      */       
/* 5244 */       int totalActions = bb.getInt();
/*      */       
/* 5246 */       short[] actionIds = new short[totalActions];
/* 5247 */       ByteBuffer[] actionData = new ByteBuffer[totalActions];
/* 5248 */       for (int i = 0; i < totalActions; i++) {
/*      */         
/* 5250 */         actionIds[i] = bb.getShort();
/*      */         
/* 5252 */         byte actionDataLength = bb.get();
/* 5253 */         actionData[i] = ByteBuffer.allocate(actionDataLength);
/* 5254 */         bb.get(actionData[i].array(), 0, actionDataLength);
/*      */       } 
/*      */       
/* 5257 */       this.serverConnectionListener.openValreiFightWindow(fighter1, fighterName1, fighter2, fighterName2, actionIds, actionData);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdPlaceItem(ByteBuffer bb) {
/* 5263 */     long id = bb.getLong();
/*      */     
/* 5265 */     if (id == -10L) {
/*      */       
/* 5267 */       this.serverConnectionListener.cancelPlacingItem();
/*      */       return;
/*      */     } 
/* 5270 */     String name = readStringByteLength(bb);
/* 5271 */     String model = readStringByteLength(bb);
/* 5272 */     byte material = bb.get();
/* 5273 */     float scale = bb.getFloat();
/* 5274 */     byte rarity = bb.get();
/*      */     
/* 5276 */     this.serverConnectionListener.startPlacingItem(id, name, model, material, scale, rarity); } private void reallyHandleCmdFish(ByteBuffer bb) { float minRadius; long l1; boolean auto; byte fishType; long playerId; byte season; float maxRadius; long fishId; byte rodType; float f1; byte b1; float posX; byte rodMaterial; float f2;
/*      */     long l2;
/*      */     float posY;
/*      */     byte reelType, floatType, reelMaterial, b2, baitType;
/*      */     boolean bool1;
/* 5281 */     byte subCommand = bb.get();
/* 5282 */     switch (subCommand) {
/*      */ 
/*      */ 
/*      */       
/*      */       case 0:
/* 5287 */         minRadius = bb.getFloat();
/* 5288 */         maxRadius = bb.getFloat();
/* 5289 */         rodType = bb.get();
/* 5290 */         rodMaterial = bb.get();
/* 5291 */         reelType = bb.get();
/* 5292 */         reelMaterial = bb.get();
/* 5293 */         b2 = bb.get();
/* 5294 */         baitType = bb.get();
/* 5295 */         bool1 = (bb.get() != 0);
/* 5296 */         this.serverConnectionListener.startFishing(FishingSystem.Mode.FISHING, minRadius, maxRadius, rodType, rodMaterial, reelType, reelMaterial, b2, baitType, bool1);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 9:
/* 5303 */         l1 = bb.getLong();
/* 5304 */         f1 = bb.getFloat();
/* 5305 */         f2 = bb.getFloat();
/* 5306 */         floatType = bb.get();
/* 5307 */         this.serverConnectionListener.setFishCasted(l1, floatType, f1, f2);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/* 5313 */         l1 = bb.getLong();
/* 5314 */         b1 = bb.get();
/* 5315 */         l2 = bb.getLong();
/*      */         
/* 5317 */         this.serverConnectionListener.setFishBiting(l1, true, b1, l2);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 2:
/* 5322 */         l1 = bb.getLong();
/* 5323 */         this.serverConnectionListener.setFishBiting(l1, false, (byte)-1, -1L);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 3:
/* 5329 */         l1 = bb.getLong();
/* 5330 */         this.serverConnectionListener.setFishHooked(l1);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 12:
/* 5342 */         l1 = bb.getLong();
/* 5343 */         this.serverConnectionListener.cancelFishing(l1);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 4:
/* 5348 */         l1 = bb.getLong();
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 6:
/* 5354 */         l1 = bb.getLong();
/* 5355 */         this.serverConnectionListener.cancelFishing(l1);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 13:
/* 5361 */         this.serverConnectionListener.cancelFishing(-1L);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 15:
/* 5366 */         l1 = bb.getLong();
/* 5367 */         this.serverConnectionListener.cancelFishing(l1);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 20:
/* 5374 */         auto = (bb.get() != 0);
/* 5375 */         this.serverConnectionListener.startFishing(FishingSystem.Mode.SPEAR_FISHING, 0.0F, 0.0F, (byte)0, (byte)0, (byte)0, (byte)0, (byte)0, (byte)0, auto);
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 22:
/* 5382 */         fishType = bb.get();
/* 5383 */         fishId = bb.getLong();
/* 5384 */         this.serverConnectionListener.cancelFishing(-1L);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 26:
/* 5389 */         playerId = bb.getLong();
/* 5390 */         posX = bb.getFloat();
/* 5391 */         posY = bb.getFloat();
/* 5392 */         this.serverConnectionListener.showSpearStrike(playerId, posX, posY);
/*      */         break;
/*      */ 
/*      */       
/*      */       case 29:
/* 5397 */         playerId = bb.getLong();
/* 5398 */         this.serverConnectionListener.cancelFishing(playerId);
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 45:
/* 5404 */         for (season = 0; season < 4; season = (byte)(season + 1)) {
/*      */           
/* 5406 */           byte bgRed = bb.get();
/* 5407 */           byte bgGreen = bb.get();
/* 5408 */           byte bgBlue = bb.get();
/* 5409 */           int offX = bb.getInt();
/* 5410 */           int offY = bb.getInt();
/* 5411 */           byte spots = bb.get(); byte spot;
/* 5412 */           for (spot = 0; spot < spots; spot = (byte)(spot + 1)) {
/*      */             
/* 5414 */             int spotX = bb.getInt();
/* 5415 */             int spotY = bb.getInt();
/* 5416 */             byte spotRed = bb.get();
/* 5417 */             byte spotGreen = bb.get();
/* 5418 */             byte b3 = bb.get();
/*      */           } 
/*      */         } 
/*      */         break;
/*      */     }  }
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
/*      */   private Recipe readRecipe(ByteBuffer bb) {
/* 5434 */     short recipeId = bb.getShort();
/* 5435 */     String name = readStringByteLength(bb);
/* 5436 */     byte colourCode = bb.get();
/* 5437 */     short icon = bb.getShort();
/* 5438 */     boolean isLootable = (bb.get() != 0);
/* 5439 */     boolean isFavourite = (bb.get() != 0);
/* 5440 */     String notes = readStringByteLength(bb);
/* 5441 */     String skillName = readStringByteLength(bb);
/* 5442 */     List<RecipeIngredient> cookerList = new ArrayList<>();
/* 5443 */     byte cookersize = bb.get();
/* 5444 */     if (cookersize > 0)
/*      */     {
/* 5446 */       for (int i = 0; i < cookersize; i++) {
/*      */         
/* 5448 */         String cookername = readStringByteLength(bb);
/* 5449 */         short cookericon = bb.getShort();
/* 5450 */         cookerList.add(new RecipeIngredient(cookername, (byte)0, cookericon, (short)-1, false, false, ""));
/*      */       } 
/*      */     }
/*      */     
/* 5454 */     List<RecipeIngredient> containerList = new ArrayList<>();
/* 5455 */     byte containersize = bb.get();
/* 5456 */     if (containersize > 0)
/*      */     {
/* 5458 */       for (int i = 0; i < containersize; i++) {
/*      */         
/* 5460 */         String containername = readStringByteLength(bb);
/* 5461 */         short containericon = bb.getShort();
/* 5462 */         containerList.add(new RecipeIngredient(containername, (byte)0, containericon, (short)-1, false, false, ""));
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 5467 */     Recipe recipe = new Recipe(recipeId, name, colourCode, icon, isLootable, isFavourite, notes, skillName, cookerList, containerList);
/*      */ 
/*      */ 
/*      */     
/* 5471 */     byte active = bb.get();
/* 5472 */     if (active != 0) {
/*      */       
/* 5474 */       boolean isTool = (active == 2);
/* 5475 */       RecipeIngredientGroup ingredientGroup = readRecipeIngredientGroup(bb);
/* 5476 */       ingredientGroup.setIsTool(isTool);
/* 5477 */       recipe.setActive(ingredientGroup);
/*      */     } 
/* 5479 */     boolean hasTarget = (bb.get() != 0);
/* 5480 */     if (hasTarget)
/*      */     {
/* 5482 */       recipe.setTarget(readRecipeIngredientGroup(bb));
/*      */     }
/* 5484 */     byte groups = bb.get();
/* 5485 */     for (int x = 0; x < groups; x++) {
/*      */       
/* 5487 */       byte groupType = bb.get();
/* 5488 */       RecipeGroup rg = recipe.addGroup((byte)x, groupType);
/* 5489 */       byte ingredients = bb.get();
/* 5490 */       for (int y = 0; y < ingredients; y++)
/* 5491 */         rg.add(readRecipeIngredientGroup(bb)); 
/*      */     } 
/* 5493 */     return recipe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RecipeIngredientGroup readRecipeIngredientGroup(ByteBuffer bb) {
/* 5503 */     short iconId = bb.getShort();
/* 5504 */     String name = readStringByteLength(bb);
/* 5505 */     RecipeIngredientGroup rig = new RecipeIngredientGroup(name, iconId);
/* 5506 */     byte rno = bb.get();
/* 5507 */     if (rno == 0) {
/*      */       
/* 5509 */       byte colourCode = bb.get();
/* 5510 */       short linkRecipeId = -1;
/* 5511 */       boolean isLinkKnown = false;
/* 5512 */       boolean linkFavourite = false;
/* 5513 */       String linkNotes = "";
/* 5514 */       rig.addIngredient(name, colourCode, iconId, (short)-1, false, false, "");
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 5519 */       for (int x = 0; x < rno; x++) {
/*      */         
/* 5521 */         short linkRecipeId = bb.getShort();
/* 5522 */         String recipeName = readStringByteLength(bb);
/* 5523 */         byte colourCode = bb.get();
/* 5524 */         boolean isLinkKnown = (bb.get() != 0);
/* 5525 */         boolean linkFavourite = (bb.get() != 0);
/* 5526 */         String linkNotes = readStringByteLength(bb);
/* 5527 */         rig.addIngredient(recipeName, colourCode, iconId, linkRecipeId, isLinkKnown, linkFavourite, linkNotes);
/*      */       } 
/*      */     } 
/* 5530 */     return rig;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void reallyHandleCmdTicketRemove(ByteBuffer bb) {
/* 5538 */     int numrecords = bb.get();
/* 5539 */     for (int i = 0; i < numrecords; i++) {
/*      */       
/* 5541 */       long ticketNo = bb.getLong();
/* 5542 */       this.serverConnectionListener.removeSupportTicket(ticketNo);
/*      */     }  } private void reallyHandleCmdBridge(ByteBuffer bb) { String planName; long structureId; byte planDirection, planLength; int x; byte planWidth; int y, startX; short realHeight; int startY; byte bridgeTypeByte, layer; int startH; byte bridgeMaterialByte; int endX; byte bridgeStateByte; int endY; byte dir; int endH; byte slope, planMaterial, roadType; String planCustom;
/*      */     byte b1;
/*      */     BridgeConstants.BridgeType bridgeType;
/*      */     BridgeConstants.BridgeMaterial bridgeMaterial;
/*      */     BridgeConstants.BridgeState bridgeState;
/* 5548 */     byte action = bb.get();
/* 5549 */     switch (action) {
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/* 5554 */         planName = readStringByteLength(bb);
/* 5555 */         planDirection = bb.get();
/* 5556 */         planLength = bb.get();
/* 5557 */         planWidth = bb.get();
/* 5558 */         startX = bb.getInt();
/* 5559 */         startY = bb.getInt();
/* 5560 */         startH = bb.getInt();
/* 5561 */         endX = bb.getInt();
/* 5562 */         endY = bb.getInt();
/* 5563 */         endH = bb.getInt();
/*      */         
/* 5565 */         planMaterial = bb.get();
/*      */         
/* 5567 */         planCustom = readStringByteLength(bb);
/*      */         
/* 5569 */         this.serverConnectionListener.openPlanWindow(planName, planDirection, planLength, planWidth, startX, startY, startH, endX, endY, endH, planMaterial, planCustom);
/*      */         return;
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/* 5575 */         this.serverConnectionListener.closePlanWindow();
/*      */         return;
/*      */ 
/*      */ 
/*      */       
/*      */       case 3:
/* 5581 */         structureId = bb.getLong();
/* 5582 */         x = bb.getShort() & 0xFFFF;
/* 5583 */         y = bb.getShort() & 0xFFFF;
/* 5584 */         realHeight = bb.getShort();
/* 5585 */         bridgeTypeByte = bb.get();
/* 5586 */         bridgeMaterialByte = bb.get();
/* 5587 */         bridgeStateByte = bb.get();
/* 5588 */         dir = bb.get();
/* 5589 */         slope = bb.get();
/* 5590 */         roadType = bb.hasRemaining() ? bb.get() : 0;
/* 5591 */         b1 = bb.hasRemaining() ? bb.get() : 0;
/*      */         
/* 5593 */         bridgeType = BridgeConstants.BridgeType.fromByte(bridgeTypeByte);
/* 5594 */         bridgeMaterial = BridgeConstants.BridgeMaterial.fromByte(bridgeMaterialByte);
/* 5595 */         bridgeState = BridgeConstants.BridgeState.fromByte(bridgeStateByte);
/*      */         
/* 5597 */         this.serverConnectionListener.addBridgePart(structureId, x, y, realHeight, bridgeType, bridgeMaterial, bridgeState, dir, slope, roadType, b1);
/*      */         return;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 4:
/* 5604 */         structureId = bb.getLong();
/* 5605 */         x = bb.getShort() & 0xFFFF;
/* 5606 */         y = bb.getShort() & 0xFFFF;
/* 5607 */         realHeight = bb.getShort();
/* 5608 */         layer = bb.hasRemaining() ? bb.get() : 0;
/* 5609 */         this.serverConnectionListener.removeBridgePart(structureId, x, y, realHeight, layer);
/*      */         return;
/*      */     } 
/*      */ 
/*      */     
/* 5614 */     if (isDev())
/*      */     {
/* 5616 */       System.out.println("Ignoring unknown sub-command for CMD_BRIDGE " + action);
/*      */     } }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void receiveItemOrCorpse(long creatureDeadId, ByteBuffer bb) {
/* 5625 */     long itemId = bb.getLong();
/* 5626 */     float x = bb.getFloat();
/* 5627 */     float y = bb.getFloat();
/* 5628 */     float rot = bb.getFloat();
/* 5629 */     float h = bb.getFloat();
/* 5630 */     String lName = readStringByteLength(bb);
/* 5631 */     String hoverText = readStringByteLength(bb);
/* 5632 */     String modelName = readStringByteLength(bb);
/*      */     
/* 5634 */     byte layer = bb.get();
/* 5635 */     byte materialId = bb.get();
/*      */     
/* 5637 */     String lDescription = readStringByteLength(bb);
/* 5638 */     short iconId = bb.getShort();
/* 5639 */     if (bb.get() == 1) {
/*      */       
/* 5641 */       bb.getFloat();
/* 5642 */       bb.getFloat();
/*      */     } 
/* 5644 */     float scale = bb.getFloat();
/* 5645 */     long bridgeId = bb.getLong();
/* 5646 */     byte rarity = bb.get();
/* 5647 */     byte placeable = bb.get();
/* 5648 */     long parent = (placeable == 2) ? bb.getLong() : -10L;
/*      */     
/* 5650 */     int extra1 = 0;
/* 5651 */     int extra2 = 0;
/* 5652 */     if (bb.get() == 1) {
/*      */       
/* 5654 */       extra1 = bb.getInt();
/* 5655 */       extra2 = bb.getInt();
/*      */     } 
/*      */     
/* 5658 */     if (creatureDeadId < 0L) {
/* 5659 */       this.serverConnectionListener.addItem(itemId, modelName, lName, hoverText, materialId, x, y, h, rot, layer, lDescription, iconId, scale, bridgeId, rarity, placeable, parent, extra2);
/*      */     } else {
/*      */       
/* 5662 */       this.serverConnectionListener.playDeadThenReplaceWithCorpse(creatureDeadId, itemId, modelName, lName, hoverText, materialId, x, y, h, rot, layer, lDescription, iconId, scale, extra2);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void sendAvailServer(byte direction, byte availState) {
/* 5668 */     ByteBuffer bb = this.connection.getBuffer();
/* 5669 */     bb.put((byte)59);
/* 5670 */     bb.put(direction);
/* 5671 */     bb.put(availState);
/*      */     
/* 5673 */     reallySend();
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
/*      */   public String getName() {
/* 5701 */     return this.username;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isDev() {
/* 5709 */     if (!this.loggedIn) {
/* 5710 */       return false;
/*      */     }
/* 5712 */     return this.isDev;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canFly() {
/* 5717 */     if (!this.loggedIn) {
/* 5718 */       return false;
/*      */     }
/* 5720 */     return this.canFly;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void sendNewFace(long newFace, long mirrorItemId) {
/* 5725 */     ByteBuffer buf = this.connection.getBuffer();
/* 5726 */     buf.put((byte)52);
/*      */     
/* 5728 */     buf.putLong(newFace);
/* 5729 */     buf.putLong(mirrorItemId);
/* 5730 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ServerConnectionListenerClass getServerConnectionListener() {
/* 5738 */     return this.serverConnectionListener;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private byte[] getBytesFromString(String string) {
/*      */     try {
/* 5745 */       return string.getBytes("UTF-8");
/*      */     }
/* 5747 */     catch (UnsupportedEncodingException e) {
/*      */ 
/*      */       
/* 5750 */       throw GameCrashedException.forFailure("Impossible encoding error, alert devs.", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private String readStringGivenLength(ByteBuffer bb, int length) {
/* 5756 */     if (length > 65535)
/*      */     {
/* 5758 */       throw GameCrashedException.forFailure("String too long!");
/*      */     }
/*      */     
/* 5761 */     bb.get(stringByteArray, 0, length);
/*      */ 
/*      */     
/*      */     try {
/* 5765 */       return new String(stringByteArray, 0, length, "UTF-8");
/*      */     }
/* 5767 */     catch (UnsupportedEncodingException e) {
/*      */ 
/*      */       
/* 5770 */       throw GameCrashedException.forFailure("Impossible encoding error, alert devs.", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private String readStringByteLength(ByteBuffer bb) {
/* 5776 */     return readStringGivenLength(bb, bb.get() & 0xFF);
/*      */   }
/*      */ 
/*      */   
/*      */   private String readStringShortLength(ByteBuffer bb) {
/* 5781 */     return readStringGivenLength(bb, bb.getShort() & 0xFFFF);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private float getReadBytes() {
/* 5787 */     int in = this.connection.getReadBytes();
/* 5788 */     this.connection.clearReadBytes();
/* 5789 */     return in;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private float getWrittenBytes() {
/* 5795 */     int out = this.connection.getSentBytes();
/* 5796 */     this.connection.clearSentBytes();
/*      */     
/* 5798 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void p2pCall(String name) {
/* 5809 */     System.out.println("EIGC CMD_GET_EIGC_NAME for player " + name);
/* 5810 */     byte[] nameBytes = getBytesFromString(name);
/*      */     
/* 5812 */     ByteBuffer buf = this.connection.getBuffer();
/* 5813 */     buf.put((byte)-1);
/*      */     
/* 5815 */     buf.put((byte)nameBytes.length);
/* 5816 */     buf.put(nameBytes);
/*      */     
/* 5818 */     System.out.println("EIGC NAME ASKED: " + name);
/*      */     
/* 5820 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getGameName(String name) {
/* 5831 */     byte[] nameBytes = getBytesFromString(name);
/*      */     
/* 5833 */     ByteBuffer buf = this.connection.getBuffer();
/* 5834 */     buf.put((byte)-2);
/*      */     
/* 5836 */     buf.put((byte)nameBytes.length);
/* 5837 */     buf.put(nameBytes);
/*      */     
/* 5839 */     System.out.println("GAME NAME ASKED");
/*      */     
/* 5841 */     reallySend();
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
/*      */   public void teamInvite(String inviterName, String invitedName, long teamID) {
/* 5854 */     byte[] inviterNameBytes = getBytesFromString(inviterName);
/* 5855 */     byte[] invitedNameBytes = getBytesFromString(invitedName);
/*      */     
/* 5857 */     ByteBuffer buf = this.connection.getBuffer();
/* 5858 */     buf.put((byte)104);
/*      */     
/* 5860 */     buf.put((byte)inviterNameBytes.length);
/* 5861 */     buf.put(inviterNameBytes);
/*      */     
/* 5863 */     buf.put((byte)invitedNameBytes.length);
/* 5864 */     buf.put(invitedNameBytes);
/*      */     
/* 5866 */     buf.putInt((int)teamID);
/*      */     
/* 5868 */     System.out.println("TEAM INVITE ASKED");
/*      */     
/* 5870 */     reallySend();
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
/*      */   public void teamMuteParticipant(String name, int confID, int mute) {
/* 5885 */     byte[] nameBytes = getBytesFromString(name);
/*      */     
/* 5887 */     ByteBuffer buf = this.connection.getBuffer();
/* 5888 */     buf.put((byte)123);
/*      */     
/* 5890 */     buf.put((byte)nameBytes.length);
/* 5891 */     buf.put(nameBytes);
/* 5892 */     buf.putInt(confID);
/* 5893 */     buf.putInt(mute);
/*      */     
/* 5895 */     System.out.println("PLAYER MUTE ASKED");
/*      */     
/* 5897 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loginToEIGC() {
/* 5906 */     ByteBuffer buf = this.connection.getBuffer();
/* 5907 */     buf.put((byte)-3);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5912 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendTabClose(String tabName) {
/* 5917 */     ByteBuffer buf = this.connection.getBuffer();
/* 5918 */     byte[] tabNameBytes = getBytesFromString(tabName);
/* 5919 */     buf.put((byte)57);
/* 5920 */     buf.put((byte)tabNameBytes.length);
/* 5921 */     buf.put(tabNameBytes);
/*      */     
/* 5923 */     reallySend();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendBuildingPlan(int startX, int startY, int startH, int endX, int endY, int endH, String bridgeName, byte planDirection, byte bridgeMaterial, String plan) {
/* 5929 */     ByteBuffer buf = this.connection.getBuffer();
/*      */     
/* 5931 */     buf.put((byte)-25);
/* 5932 */     buf.putInt(startX);
/* 5933 */     buf.putInt(startY);
/* 5934 */     buf.putInt(startH);
/* 5935 */     buf.putInt(endX);
/* 5936 */     buf.putInt(endY);
/* 5937 */     buf.putInt(endH);
/*      */     
/* 5939 */     byte[] nameBytes = getBytesFromString(bridgeName);
/* 5940 */     buf.put((byte)nameBytes.length);
/* 5941 */     buf.put(nameBytes);
/*      */     
/* 5943 */     buf.put(planDirection);
/* 5944 */     buf.put(bridgeMaterial);
/*      */     
/* 5946 */     byte[] planBytes = getBytesFromString(plan);
/* 5947 */     buf.put((byte)planBytes.length);
/* 5948 */     buf.put(planBytes);
/*      */     
/* 5950 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendTabSelected(String tabName) {
/* 5955 */     ByteBuffer buf = this.connection.getBuffer();
/* 5956 */     byte[] tabNameBytes = getBytesFromString(tabName);
/* 5957 */     buf.put((byte)-22);
/* 5958 */     buf.put((byte)tabNameBytes.length);
/* 5959 */     buf.put(tabNameBytes);
/*      */     
/* 5961 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendFlying(boolean flying) {
/* 5966 */     ByteBuffer buf = this.connection.getBuffer();
/* 5967 */     buf.put((byte)-24);
/* 5968 */     buf.put((byte)(flying ? 1 : 0));
/*      */     
/* 5970 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendValreiFightListRequest(int page) {
/* 5975 */     ByteBuffer buf = this.connection.getBuffer();
/* 5976 */     buf.put((byte)-62);
/* 5977 */     buf.put((byte)0);
/* 5978 */     buf.putInt(page);
/*      */     
/* 5980 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendValreiFightDetailRequest(long fightId) {
/* 5985 */     ByteBuffer buf = this.connection.getBuffer();
/* 5986 */     buf.put((byte)-62);
/* 5987 */     buf.put((byte)1);
/* 5988 */     buf.putLong(fightId);
/*      */     
/* 5990 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendPlaceItem(long id, long parentid, float xPos, float yPos, float zPos, float rotation) {
/* 5995 */     ByteBuffer buf = this.connection.getBuffer();
/* 5996 */     buf.put((byte)-63);
/* 5997 */     buf.putLong(id);
/* 5998 */     buf.putLong(parentid);
/* 5999 */     buf.putFloat(xPos);
/* 6000 */     buf.putFloat(yPos);
/* 6001 */     buf.putFloat(zPos);
/* 6002 */     buf.putFloat(rotation);
/* 6003 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendCancelPlacingItem() {
/* 6008 */     sendPlaceItem(-10L, -10L, 0.0F, 0.0F, 0.0F, 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendCancelFishing(FishingSystem.Mode type) {
/* 6013 */     ByteBuffer buf = this.connection.getBuffer();
/* 6014 */     buf.put((byte)-64);
/* 6015 */     if (type == FishingSystem.Mode.SPEAR_FISHING) {
/* 6016 */       buf.put((byte)27);
/*      */     } else {
/* 6018 */       buf.put((byte)10);
/* 6019 */     }  reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendCastFishing(float x, float y) {
/* 6024 */     ByteBuffer buf = this.connection.getBuffer();
/* 6025 */     buf.put((byte)-64);
/* 6026 */     buf.put((byte)9);
/* 6027 */     buf.putFloat(x);
/* 6028 */     buf.putFloat(y);
/* 6029 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendStrikeFishing() {
/* 6034 */     ByteBuffer buf = this.connection.getBuffer();
/* 6035 */     buf.put((byte)-64);
/* 6036 */     buf.put((byte)11);
/* 6037 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendStrikeFishingSpear(float x, float y) {
/* 6042 */     ByteBuffer buf = this.connection.getBuffer();
/* 6043 */     buf.put((byte)-64);
/* 6044 */     buf.put((byte)26);
/* 6045 */     buf.putFloat(x);
/* 6046 */     buf.putFloat(y);
/* 6047 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendOpenCloseWindow(short windowId, boolean opened) {
/* 6052 */     ByteBuffer buf = this.connection.getBuffer();
/* 6053 */     buf.put((byte)-66);
/* 6054 */     buf.put(opened ? 0 : 1);
/* 6055 */     buf.putShort(windowId);
/* 6056 */     reallySend();
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendOpenTutorial(byte parentId, byte tutorialId) {
/* 6061 */     ByteBuffer buf = this.connection.getBuffer();
/* 6062 */     buf.put((byte)-39);
/* 6063 */     buf.put((byte)5);
/* 6064 */     buf.put(parentId);
/* 6065 */     buf.put(tutorialId);
/* 6066 */     reallySend();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\comm\SimpleServerConnectionClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */