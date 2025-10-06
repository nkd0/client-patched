/*     */ package com.wurmonline.client.game.inventory;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class InventoryMetaWindowManager
/*     */ {
/*     */   private final InventoryMetaWindow playerInventory;
/*     */   private final InventoryMetaWindow playerEquipment;
/*     */   private final InventoryMetaWindow[] tradeWindows;
/*     */   private final Map<Long, InventoryMetaWindow> inventoryWindows;
/*     */   private final List<InventoryMetaWindowListener> inventoryWindowListeners;
/*     */   
/*     */   public InventoryMetaWindowManager() {
/*  21 */     this.playerInventory = new InventoryMetaWindow(-1L, "Inventory");
/*  22 */     this.playerEquipment = new InventoryMetaWindow(-2L, "Equipment");
/*     */     
/*  24 */     this.tradeWindows = new InventoryMetaWindow[] { new InventoryMetaWindow(1L, "Offer passive"), new InventoryMetaWindow(2L, "Offer active"), new InventoryMetaWindow(3L, "Selected passive"), new InventoryMetaWindow(4L, "Selected active") };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  32 */     this.inventoryWindows = new HashMap<>();
/*  33 */     this.inventoryWindowListeners = new ArrayList<>();
/*     */     
/*  35 */     clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addWindowListener(InventoryMetaWindowListener inventoryWindowListener) {
/*  40 */     this.inventoryWindowListeners.add(inventoryWindowListener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  45 */     if (InventoryMetaWindow.SHOW_ACTIVITY)
/*     */     {
/*  47 */       System.out.println("Performing global inventory reset");
/*     */     }
/*     */     
/*  50 */     for (InventoryMetaWindow inventoryWindow : this.inventoryWindows.values())
/*     */     {
/*  52 */       inventoryWindow.clear();
/*     */     }
/*     */     
/*  55 */     this.inventoryWindows.clear();
/*     */     
/*  57 */     this.inventoryWindows.put(Long.valueOf(this.playerInventory.getWindowId()), this.playerInventory);
/*  58 */     this.inventoryWindows.put(Long.valueOf(this.playerEquipment.getWindowId()), this.playerEquipment);
/*  59 */     for (InventoryMetaWindow tradeWindow : this.tradeWindows)
/*     */     {
/*  61 */       this.inventoryWindows.put(Long.valueOf(tradeWindow.getWindowId()), tradeWindow);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addWindow(long inventoryWindowId, String title) {
/*  68 */     Long id = Long.valueOf(inventoryWindowId);
/*     */     
/*  70 */     InventoryMetaWindow newWindow = new InventoryMetaWindow(inventoryWindowId, title);
/*  71 */     InventoryMetaWindowView oldWindow = this.inventoryWindows.put(id, newWindow);
/*  72 */     if (oldWindow != null) {
/*     */       
/*  74 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  76 */         System.out.println("WARNING: Created window " + inventoryWindowId + " already existed.");
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*  81 */     if (InventoryMetaWindow.SHOW_ACTIVITY)
/*     */     {
/*  83 */       System.out.println("Adding window " + newWindow);
/*     */     }
/*     */     
/*  86 */     for (int i = 0; i < this.inventoryWindowListeners.size(); i++)
/*     */     {
/*  88 */       ((InventoryMetaWindowListener)this.inventoryWindowListeners.get(i)).addInventoryWindow(newWindow);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeWindow(long inventoryWindowId) {
/*  94 */     Long id = Long.valueOf(inventoryWindowId);
/*     */     
/*  96 */     InventoryMetaWindow oldWindow = this.inventoryWindows.remove(id);
/*  97 */     if (oldWindow == null) {
/*     */       
/*  99 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 101 */         System.out.println("WARNING: Missing window " + inventoryWindowId + " closed.");
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 106 */     if (InventoryMetaWindow.SHOW_ACTIVITY)
/*     */     {
/* 108 */       System.out.println("Removing window " + oldWindow);
/*     */     }
/*     */     
/* 111 */     for (int i = 0; i < this.inventoryWindowListeners.size(); i++)
/*     */     {
/* 113 */       ((InventoryMetaWindowListener)this.inventoryWindowListeners.get(i)).removeInventoryWindow(oldWindow);
/*     */     }
/*     */ 
/*     */     
/* 117 */     oldWindow.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public InventoryMetaWindowControl getWindow(long inventoryWindowId) {
/* 122 */     Long id = Long.valueOf(inventoryWindowId);
/*     */     
/* 124 */     InventoryMetaWindow inventoryWindow = this.inventoryWindows.get(id);
/* 125 */     if (inventoryWindow == null)
/*     */     {
/* 127 */       return new InventoryMetaWindowFake(inventoryWindowId);
/*     */     }
/*     */     
/* 130 */     return inventoryWindow;
/*     */   }
/*     */ 
/*     */   
/*     */   public InventoryMetaWindowView getPlayerInventory() {
/* 135 */     return this.playerInventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public InventoryMetaWindowView getPlayerEquipment() {
/* 140 */     return this.playerEquipment;
/*     */   }
/*     */ 
/*     */   
/*     */   public InventoryMetaWindowView getTradeWindow(long tradeWindowId) {
/* 145 */     return this.inventoryWindows.get(Long.valueOf(tradeWindowId));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaWindowManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */