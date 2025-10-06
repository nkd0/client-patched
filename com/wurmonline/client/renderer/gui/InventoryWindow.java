/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*    */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*    */ 
/*    */ public class InventoryWindow
/*    */   extends WWindow {
/*    */   private final InventoryListComponent component;
/*    */   private final ItemLabel itemLabel;
/*    */   
/*    */   InventoryWindow(InventoryMetaWindowView inventoryWindow) {
/* 12 */     super("Inventory", true);
/*    */     
/* 14 */     this.component = new InventoryListComponent(inventoryWindow, false, true, true)
/*    */       {
/*    */         
/*    */         public void itemDoubleClicked(InventoryMetaItem item)
/*    */         {
/* 19 */           hud.setActiveToolItem(item);
/*    */         }
/*    */ 
/*    */ 
/*    */         
/*    */         public void removeInventoryItem(InventoryMetaItem item) {
/* 25 */           super.removeInventoryItem(item);
/* 26 */           hud.removeActiveToolItem(item);
/*    */         }
/*    */       };
/*    */     
/* 30 */     this.itemLabel = new ItemLabel("Inventory active label");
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
/* 47 */     WurmBorderPanel panel2 = new WurmBorderPanel("Inventory main panel");
/* 48 */     panel2.setComponent(this.component, 4);
/* 49 */     panel2.setComponent(this.itemLabel, 2);
/*    */ 
/*    */     
/* 52 */     setComponent(panel2);
/* 53 */     setTitle(inventoryWindow.getWindowName());
/*    */   }
/*    */ 
/*    */   
/*    */   final void setItem(InventoryMetaItem item, InventoryMetaItem oldItem) {
/* 58 */     this.component.uncolorItem(oldItem);
/* 59 */     this.component.colorItem(item);
/* 60 */     this.itemLabel.setItem(item);
/*    */   }
/*    */ 
/*    */   
/*    */   public final InventoryListComponent getInventoryListComponent() {
/* 65 */     return this.component;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 71 */     hud.toggleInventoryVisible();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\InventoryWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */