/*    */ package com.wurmonline.client.steam;
/*    */ 
/*    */ 
/*    */ public class SteamAuthTicket
/*    */ {
/*    */   private final long authTicket;
/*    */   private final byte[] ticketArray;
/*    */   private final long tokenLen;
/*    */   
/*    */   SteamAuthTicket(long authTicket, byte[] ticketArray, long tokenLen) {
/* 11 */     this.authTicket = authTicket;
/* 12 */     this.ticketArray = ticketArray;
/* 13 */     this.tokenLen = tokenLen;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getAuthTicket() {
/* 18 */     return this.authTicket;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] getTicketArray() {
/* 23 */     return this.ticketArray;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getTokenLen() {
/* 28 */     return this.tokenLen;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\steam\SteamAuthTicket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */