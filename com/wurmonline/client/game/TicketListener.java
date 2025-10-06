package com.wurmonline.client.game;

public interface TicketListener {
  void ticketUpdated(Ticket paramTicket);
  
  void ticketRemoved(Ticket paramTicket);
  
  void ticketAdded(Ticket paramTicket);
  
  void ticketDataAdded(TicketData paramTicketData);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TicketListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */