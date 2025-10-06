package com.wurmonline.client.game.inventory;

public interface InventoryMetaWindowView {
  long getWindowId();
  
  String getWindowName();
  
  InventoryMetaItem getRootItem();
  
  InventoryMetaItem getItem(long paramLong);
  
  boolean contains(long paramLong);
  
  void addItemListener(InventoryMetaListener paramInventoryMetaListener);
  
  void removeItemListener(InventoryMetaListener paramInventoryMetaListener);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaWindowView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */