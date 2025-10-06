package com.wurmonline.client.game.inventory;

public interface InventoryMetaListener {
  void addInventoryItem(InventoryMetaItem paramInventoryMetaItem);
  
  void removeInventoryItem(InventoryMetaItem paramInventoryMetaItem);
  
  void updateInventoryItem(InventoryMetaItem paramInventoryMetaItem);
  
  void addFakeInventoryItem(long paramLong);
  
  void removeFakeInventoryItem(long paramLong);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */