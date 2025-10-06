/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.security.MessageDigest;
/*    */ import java.security.NoSuchAlgorithmException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class HashUtil
/*    */ {
/*    */   private static final MessageDigest DIGEST;
/*    */   
/*    */   static {
/*    */     MessageDigest temp;
/*    */     try {
/* 28 */       temp = MessageDigest.getInstance("SHA-1");
/*    */     }
/* 30 */     catch (NoSuchAlgorithmException e) {
/*    */       
/* 32 */       e.printStackTrace();
/* 33 */       temp = null;
/*    */     } 
/* 35 */     DIGEST = temp;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String hash(String s) {
/* 46 */     return hash(s.getBytes());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String hash(byte[] bytes) {
/* 57 */     DIGEST.update(bytes);
/* 58 */     byte[] sumBytes = DIGEST.digest();
/* 59 */     return Computer.byteArrayToHexString(sumBytes);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String hash(InputStream is) {
/* 75 */     byte[] buffer = new byte[8192];
/* 76 */     int read = 0;
/*    */     
/*    */     try {
/* 79 */       while ((read = is.read(buffer)) > 0)
/*    */       {
/* 81 */         DIGEST.update(buffer, 0, read);
/*    */       }
/* 83 */       byte[] sumBytes = DIGEST.digest();
/* 84 */       return Computer.byteArrayToHexString(sumBytes);
/*    */     }
/* 86 */     catch (IOException e) {
/*    */       
/* 88 */       throw GameCrashedException.forCrash("Unable to process stream for MD5", e);
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 94 */         is.close();
/*    */       }
/* 96 */       catch (IOException e) {
/*    */         
/* 98 */         e.printStackTrace();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\HashUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */