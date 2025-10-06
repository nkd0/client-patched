/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class ServerStatus
/*    */ {
/*    */   private String name;
/*    */   private int players;
/*    */   private int maxPlayers;
/*    */   
/*    */   ServerStatus(String name, int players, int maxPlayers) {
/* 13 */     this.name = name;
/* 14 */     this.players = players;
/* 15 */     this.maxPlayers = maxPlayers;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 19 */     return this.name;
/*    */   }
/*    */   
/*    */   public int getPlayers() {
/* 23 */     return this.players;
/*    */   }
/*    */   
/*    */   private int getMaxPlayers() {
/* 27 */     return this.maxPlayers;
/*    */   }
/*    */   
/*    */   public String getStatus() {
/* 31 */     return (getMaxPlayers() == 0) ? "offline" : "online";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\ServerStatus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */