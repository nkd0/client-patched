package com.wurmonline.client.game;

import com.wurmonline.client.game.inventory.InventoryMetaItem;

public interface WoundListener {
  void woundAdded(InventoryMetaItem paramInventoryMetaItem);
  
  void woundRemoved(InventoryMetaItem paramInventoryMetaItem);
  
  void woundUpdated(InventoryMetaItem paramInventoryMetaItem);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\WoundListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */