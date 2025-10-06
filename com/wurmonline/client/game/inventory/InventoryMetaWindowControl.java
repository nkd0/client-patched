package com.wurmonline.client.game.inventory;

public interface InventoryMetaWindowControl {
  void addItem(long paramLong1, long paramLong2, short paramShort1, String paramString1, String paramString2, String paramString3, byte paramByte1, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, short paramShort2, float paramFloat4, float paramFloat5, float paramFloat6, short paramShort3, byte paramByte2, byte paramByte3, byte paramByte4);
  
  void removeItem(long paramLong);
  
  void updateItem(long paramLong1, long paramLong2, String paramString1, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, short paramShort1, float paramFloat4, float paramFloat5, float paramFloat6, byte paramByte1, byte paramByte2, byte paramByte3, short paramShort2);
  
  void updateItemData(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, short paramShort);
  
  void updateItemParent(long paramLong1, long paramLong2);
  
  void updateItemName(long paramLong, String paramString);
  
  void updateItemCustomName(long paramLong, String paramString);
  
  void updateItemColor(long paramLong, float paramFloat1, float paramFloat2, float paramFloat3, boolean paramBoolean);
  
  void updateItemType(long paramLong, short paramShort, String paramString);
  
  void updateItemTemperature(long paramLong, byte paramByte);
  
  void addFakeItem(long paramLong);
  
  void removeFakeItem(long paramLong);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaWindowControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */