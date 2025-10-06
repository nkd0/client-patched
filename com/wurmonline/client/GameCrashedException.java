/*     */ package com.wurmonline.client;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GameCrashedException
/*     */   extends RuntimeException
/*     */ {
/*     */   public enum Mode
/*     */   {
/*  17 */     GAME_CRASH, DISCONNECTED, CONNECT_DENIED, FAILED_ASSERT, WRONG_VERSION;
/*     */   }
/*     */ 
/*     */   
/*  21 */   private static final boolean WARN_IS_FATAL = (!WurmMain.IS_RELEASE || WurmMain.IS_TEST_CLIENT);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Mode mode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void warn(String warning) {
/*  35 */     if (WARN_IS_FATAL)
/*     */     {
/*  37 */       throw forFailure(warning);
/*     */     }
/*  39 */     System.out.println("WARNING: " + warning);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forCrash(String message) {
/*  47 */     return new GameCrashedException(Mode.GAME_CRASH, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forCrash(String message, Throwable cause) {
/*  55 */     return new GameCrashedException(Mode.GAME_CRASH, message, cause);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forFailure(String message) {
/*  63 */     return new GameCrashedException(Mode.FAILED_ASSERT, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forFailure(String message, Throwable cause) {
/*  71 */     return new GameCrashedException(Mode.FAILED_ASSERT, message, cause);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forConnectDenied(String message) {
/*  79 */     return new GameCrashedException(Mode.CONNECT_DENIED, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forDisconnect(String message) {
/*  87 */     return new GameCrashedException(Mode.DISCONNECTED, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final GameCrashedException forWrongVersion(String message) {
/*  95 */     return new GameCrashedException(Mode.WRONG_VERSION, message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private GameCrashedException(Mode mode, String message) {
/* 102 */     super(message);
/* 103 */     this.mode = mode;
/*     */   }
/*     */ 
/*     */   
/*     */   private GameCrashedException(Mode mode, String message, Throwable cause) {
/* 108 */     super(message, cause);
/* 109 */     this.mode = mode;
/*     */   }
/*     */ 
/*     */   
/*     */   public Mode getMode() {
/* 114 */     return this.mode;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\GameCrashedException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */