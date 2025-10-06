/*    */ package com.wurmonline.client.game;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KingdomInfo
/*    */ {
/*    */   private final byte id;
/*    */   private final String name;
/*    */   private final String suffix;
/*    */   
/*    */   public KingdomInfo(byte id, String name, String suffix) {
/* 13 */     this.id = id;
/* 14 */     this.name = name;
/* 15 */     this.suffix = suffix;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getId() {
/* 20 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 25 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getSuffix() {
/* 30 */     return this.suffix;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\KingdomInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */