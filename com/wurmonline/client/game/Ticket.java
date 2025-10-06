/*    */ package com.wurmonline.client.game;
/*    */ 
/*    */ import com.wurmonline.shared.constants.TicketGroup;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Ticket
/*    */   extends TicketData
/*    */ {
/*    */   private TicketGroup ticketGroup;
/* 39 */   private final List<TicketData> data = new ArrayList<>();
/*    */ 
/*    */   
/*    */   public Ticket(long wurmId, TicketGroup aTicketGroup, String aDescription, String aMessage, byte aColourCode) {
/* 43 */     super(wurmId, 0, aMessage, aDescription);
/* 44 */     this.colourCode = aColourCode;
/* 45 */     this.ticketGroup = aTicketGroup;
/*    */   }
/*    */ 
/*    */   
/*    */   public void update(TicketGroup aTicketGroup, String aDescription, String aMessage, byte aColourCode) {
/* 50 */     this.colourCode = aColourCode;
/* 51 */     this.ticketGroup = aTicketGroup;
/* 52 */     update(aMessage, aDescription);
/*    */   }
/*    */ 
/*    */   
/*    */   public TicketGroup getTicketGroup() {
/* 57 */     return this.ticketGroup;
/*    */   }
/*    */ 
/*    */   
/*    */   public void addTicketData(TicketData ticketData) {
/* 62 */     this.data.add(ticketData);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final List<TicketData> getTicketData() {
/* 70 */     return this.data;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\Ticket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */