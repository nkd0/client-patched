/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*    */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*    */ 
/*    */ public class EquipmentWindow
/*    */   extends WWindow {
/*    */   private final InventoryListComponent component;
/*    */   private final ItemLabel itemLabel;
/*    */   
/*    */   EquipmentWindow(InventoryMetaWindowView equipmentWindow) {
/* 12 */     super("Equipment window");
/*    */     
/* 14 */     this.component = new InventoryListComponent(equipmentWindow, false, true, true)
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
/* 30 */     this.itemLabel = new ItemLabel("Equipment active label");
/*    */ 
/*    */     
/* 33 */     WurmBorderPanel panel2 = new WurmBorderPanel("Inventory main panel");
/* 34 */     panel2.setComponent(this.component, 4);
/* 35 */     panel2.setComponent(this.itemLabel, 2);
/*    */     
/* 37 */     setComponent(panel2);
/* 38 */     setTitle(equipmentWindow.getWindowName());
/*    */   }
/*    */ 
/*    */   
/*    */   final void setItem(InventoryMetaItem item, InventoryMetaItem oldItem) {
/* 43 */     this.component.uncolorItem(oldItem);
/* 44 */     this.component.colorItem(item);
/* 45 */     this.itemLabel.setItem(item);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 51 */     hud.toggleEquipmentVisible();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\EquipmentWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */