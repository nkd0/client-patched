/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*    */ 
/*    */ public class ItemListWindow
/*    */   extends WWindow
/*    */ {
/*    */   private final InventoryListComponent component;
/*    */   private final InventoryMetaWindowView inventoryWindow;
/*    */   
/*    */   ItemListWindow(InventoryMetaWindowView inventoryWindow) {
/* 12 */     super("Itemlist - " + inventoryWindow.getWindowName());
/*    */     
/* 14 */     this.inventoryWindow = inventoryWindow;
/*    */     
/* 16 */     this.component = new InventoryListComponent(inventoryWindow, false, true, false);
/* 17 */     setComponent(this.component);
/* 18 */     setTitle(inventoryWindow.getWindowName());
/*    */   }
/*    */ 
/*    */   
/*    */   final void destroy() {
/* 23 */     this.component.destroy();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 29 */     long id = this.inventoryWindow.getWindowId();
/* 30 */     hud.world.getServerConnection().sendInventoryWindowClosed(id);
/* 31 */     hud.removeInventoryWindow(this.inventoryWindow);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ItemListWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */