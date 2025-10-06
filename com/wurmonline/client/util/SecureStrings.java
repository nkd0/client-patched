/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ public final class SecureStrings
/*    */ {
/*  8 */   private static final Random RANDOM = new Random();
/*    */   
/*    */   private final char[] chars;
/*    */   
/*    */   private final int offs;
/*    */   
/*    */   public SecureStrings(String string) {
/* 15 */     this.offs = RANDOM.nextInt(100);
/* 16 */     this.chars = string.toCharArray();
/* 17 */     for (int i = 0; i < this.chars.length; i++) {
/* 18 */       this.chars[i] = (char)(this.chars[i] + this.offs);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 24 */     for (int i = 0; i < this.chars.length; i++) {
/* 25 */       this.chars[i] = (char)(this.chars[i] - this.offs);
/*    */     }
/* 27 */     String tmp = new String(this.chars);
/*    */     
/* 29 */     for (int j = 0; j < this.chars.length; j++) {
/* 30 */       this.chars[j] = (char)(this.chars[j] + this.offs);
/*    */     }
/* 32 */     return tmp;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\SecureStrings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */