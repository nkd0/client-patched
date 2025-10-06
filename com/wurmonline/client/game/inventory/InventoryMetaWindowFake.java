/*    */ package com.wurmonline.client.game.inventory;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ 
/*    */ public class InventoryMetaWindowFake
/*    */   implements InventoryMetaWindowControl
/*    */ {
/*    */   private final long windowId;
/*    */   
/*    */   InventoryMetaWindowFake(long id) {
/* 11 */     this.windowId = id;
/*    */   }
/*    */ 
/*    */   
/*    */   private void report(String method) {
/* 16 */     if (Options.logExtraErrors.value())
/*    */     {
/* 18 */       System.out.println("WARNING: " + method + " on missing window " + this.windowId);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addFakeItem(long parentId) {
/* 25 */     report("fake add");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void addItem(long id, long parentId, short iconId, String baseName, String hoverText, String customName, byte materialId, float quality, float damage, float weight, int price, short impIconId, float r, float g, float b, short typeBits, byte temperature, byte rarity, byte auxData) {
/* 34 */     report("add");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeFakeItem(long parentId) {
/* 40 */     report("fake remove");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeItem(long id) {
/* 46 */     report("remove");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItem(long id, long newParentId, String newBaseName, String newCustomName, float newQuality, float newDamage, float newWeight, int newPrice, short improveIconId, float r, float g, float b, byte newTemperature, byte rarity, byte material, short newIconId) {
/* 55 */     report("update");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemColor(long id, float r, float g, float b, boolean override) {
/* 61 */     report("update c");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemData(long id, float ql, float damage, float weight, short impIcon) {
/* 67 */     report("update d");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemName(long id, String customName) {
/* 73 */     report("update bn");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemCustomName(long id, String customName) {
/* 79 */     report("update n");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemParent(long id, long parentId) {
/* 85 */     report("update p");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemType(long id, short icon, String baseName) {
/* 91 */     report("update t");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateItemTemperature(long itemid, byte newTemperature) {
/* 97 */     report("update tmp");
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaWindowFake.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */