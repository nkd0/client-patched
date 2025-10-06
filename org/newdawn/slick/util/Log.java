/*     */ package org.newdawn.slick.util;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import java.security.AccessController;
/*     */ import java.security.PrivilegedAction;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Log
/*     */ {
/*  15 */   public static PrintStream out = System.out;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean verbose = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean forcedVerbose = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String forceVerboseProperty = "org.newdawn.slick.forceVerboseLog";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String forceVerbosePropertyOnValue = "true";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setVerbose(boolean v) {
/*  48 */     if (forcedVerbose)
/*     */       return; 
/*  50 */     verbose = v;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void checkVerboseLogSetting() {
/*  58 */     AccessController.doPrivileged((PrivilegedAction)new Object());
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
/*     */   public static void setForcedVerboseOn() {
/*  76 */     forcedVerbose = true;
/*  77 */     verbose = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void error(String message, Throwable e) {
/*  87 */     error(message);
/*  88 */     error(e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void error(Throwable e) {
/*  97 */     out.println(new Date() + " ERROR:" + e.getMessage());
/*  98 */     e.printStackTrace(out);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void error(String message) {
/* 107 */     out.println(new Date() + " ERROR:" + message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void warn(String message) {
/* 116 */     out.println(new Date() + " WARN:" + message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void info(String message) {
/* 125 */     if (verbose || forcedVerbose) {
/* 126 */       out.println(new Date() + " INFO:" + message);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void debug(String message) {
/* 136 */     if (verbose || forcedVerbose)
/* 137 */       out.println(new Date() + " DEBUG:" + message); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slic\\util\Log.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */