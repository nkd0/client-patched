/*    */ package com.wurmonline.client.startup;
/*    */ 
/*    */ import java.io.UnsupportedEncodingException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DesEncrypter
/*    */ {
/*    */   public String encrypt(String str, String key) {
/*    */     try {
/* 12 */       byte[] strBytes = str.getBytes("UTF-8");
/* 13 */       byte[] keyBytes = key.getBytes("UTF-8");
/* 14 */       int p = 0;
/* 15 */       String result = "";
/* 16 */       for (int i = 0; i < strBytes.length; i++) {
/*    */         
/* 18 */         int in = strBytes[i] & 0xFF;
/* 19 */         int xor = keyBytes[p++ % keyBytes.length] & 0xFF;
/* 20 */         int phase = keyBytes[p++ % keyBytes.length] & 0xFF;
/* 21 */         int obfuscated = (in ^ xor) + phase & 0xFF;
/* 22 */         result = result + Integer.toHexString(obfuscated >> 4 & 0xF);
/* 23 */         result = result + Integer.toHexString(obfuscated >> 0 & 0xF);
/*    */       } 
/* 25 */       return result;
/*    */     }
/* 27 */     catch (UnsupportedEncodingException e) {
/*    */       
/* 29 */       e.printStackTrace();
/* 30 */       return str;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String decrypt(String str, String key) {
/*    */     try {
/* 38 */       byte[] keyBytes = key.getBytes("UTF-8");
/* 39 */       byte[] outBytes = new byte[str.length() / 2];
/* 40 */       int p = 0;
/* 41 */       for (int i = 0; i < str.length() / 2; i++) {
/*    */         
/* 43 */         int xor = keyBytes[p++ % keyBytes.length] & 0xFF;
/* 44 */         int phase = keyBytes[p++ % keyBytes.length] & 0xFF;
/* 45 */         int highNibble = Integer.parseInt(str.substring(i * 2, i * 2 + 1), 16);
/* 46 */         int lowNibble = Integer.parseInt(str.substring(i * 2 + 1, i * 2 + 2), 16);
/* 47 */         int obfuscated = highNibble << 4 | lowNibble;
/* 48 */         outBytes[i] = (byte)(obfuscated - phase & 0xFF ^ xor);
/*    */       } 
/* 50 */       return new String(outBytes, "UTF-8");
/*    */     }
/* 52 */     catch (UnsupportedEncodingException e) {
/*    */       
/* 54 */       e.printStackTrace();
/* 55 */       return str;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\DesEncrypter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */