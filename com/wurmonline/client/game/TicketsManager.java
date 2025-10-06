/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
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
/*     */ public final class TicketsManager
/*     */ {
/*  33 */   private static final TicketsManager instance = new TicketsManager();
/*     */   
/*  35 */   private final List<Ticket> tickets = new ArrayList<>();
/*  36 */   private final List<TicketListener> listeners = new LinkedList<>();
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
/*     */   public static TicketsManager getInstance() {
/*  51 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerListener(TicketListener listener) {
/*  59 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterListener(TicketListener listener) {
/*  67 */     if (this.listeners.contains(listener)) {
/*  68 */       this.listeners.remove(listener);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final List<Ticket> getTickets() {
/*  76 */     return this.tickets;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int size() {
/*  81 */     return this.tickets.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeAllTickets() {
/*  86 */     for (Ticket ticket : this.tickets) {
/*     */       
/*  88 */       for (TicketListener listener : this.listeners)
/*  89 */         listener.ticketRemoved(ticket); 
/*     */     } 
/*  91 */     this.tickets.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateTicket(Ticket ticket) {
/* 100 */     for (Ticket t : this.tickets) {
/*     */       
/* 102 */       if (t.getWurmId() == ticket.getWurmId()) {
/*     */ 
/*     */         
/* 105 */         t.update(ticket.getTicketGroup(), ticket.getDescription(), ticket.getMessage(), ticket.getColourCode());
/* 106 */         for (TicketListener listener : this.listeners)
/* 107 */           listener.ticketUpdated(t); 
/*     */         return;
/*     */       } 
/*     */     } 
/* 111 */     this.tickets.add(ticket);
/* 112 */     for (TicketListener listener : this.listeners) {
/* 113 */       listener.ticketAdded(ticket);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void removeTicket(long ticketNo) {
/* 118 */     Ticket ticket = getTicket(ticketNo);
/*     */     
/* 120 */     if (ticket != null) {
/*     */       
/* 122 */       this.tickets.remove(this.tickets.indexOf(ticket));
/* 123 */       for (TicketListener listener : this.listeners) {
/* 124 */         listener.ticketRemoved(ticket);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addTicketData(TicketData ticketData) {
/* 131 */     Ticket ticket = getTicket(ticketData.getTicketNo());
/* 132 */     if (ticket != null) {
/*     */ 
/*     */       
/* 135 */       for (TicketData td : ticket.getTicketData()) {
/*     */         
/* 137 */         if (td.getActionNo() == ticketData.getActionNo()) {
/*     */           return;
/*     */         }
/*     */       } 
/* 141 */       ticket.addTicketData(ticketData);
/* 142 */       for (TicketListener listener : this.listeners) {
/* 143 */         listener.ticketDataAdded(ticketData);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final Ticket getTicket(long ticketNo) {
/* 150 */     for (Ticket ticket : this.tickets) {
/*     */       
/* 152 */       if (ticket.getTicketNo() == ticketNo)
/* 153 */         return ticket; 
/*     */     } 
/* 155 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TicketsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */