/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LookingForVillageWindow
/*    */   extends WWindow
/*    */ {
/*    */   public static boolean isOpen = false;
/*    */   private final WurmBorderPanel mainPanel;
/*    */   private final WurmScrollPanel scroll;
/*    */   private final WurmArrayPanel<FlexComponent> allReqruits;
/*    */   private final Map<Integer, LookingForVillageItem> LookingForVillageItems;
/*    */   
/*    */   public LookingForVillageWindow() {
/* 18 */     super("Looking For Village");
/* 19 */     setTitle("Looking For Village");
/* 20 */     this.resizable = true;
/*    */     
/* 22 */     this.LookingForVillageItems = new HashMap<>();
/*    */     
/* 24 */     this.mainPanel = new WurmBorderPanel("Looking For Village");
/* 25 */     setInitialSize(600, 250, false);
/* 26 */     setComponent(this.mainPanel);
/*    */     
/* 28 */     this.allReqruits = new WurmArrayPanel<>(0);
/* 29 */     this.scroll = new WurmScrollPanel(this.allReqruits);
/* 30 */     this.scroll.setSize(this.width, this.height);
/* 31 */     this.scroll.stickyBottom = false;
/*    */     
/* 33 */     this.mainPanel.setComponent(this.scroll, 4);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addItem(int id, String villageName, String description, String creator, boolean isOnline) {
/* 39 */     if (!this.LookingForVillageItems.containsKey(Integer.valueOf(id))) {
/*    */       
/* 41 */       LookingForVillageItem item = new LookingForVillageItem(villageName, description, creator, isOnline);
/* 42 */       this.allReqruits.addComponent(item);
/* 43 */       this.LookingForVillageItems.put(Integer.valueOf(id), item);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 50 */     closeWindow();
/*    */   }
/*    */ 
/*    */   
/*    */   private void closeWindow() {
/* 55 */     hud.removeDynamicComponent(this);
/* 56 */     isOpen = false;
/* 57 */     this.allReqruits.removeAllComponents();
/* 58 */     this.LookingForVillageItems.clear();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\LookingForVillageWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */