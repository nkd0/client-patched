/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*     */ import com.wurmonline.client.settings.PlayerData;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ToolBelt
/*     */ {
/*     */   public static final int MAX_SLOTS = 10;
/*     */   public static final int MAX_ARRANGEMENTS = 10;
/*     */   public static final int MAX_ARRANGEMENT_NUMBER = 9;
/*     */   public static final int INVALID_SLOT = -1;
/*     */   private final InventoryMetaWindowView playerInventory;
/*     */   private ToolBeltComponent.ToolBeltItem[] items;
/*  21 */   private int slotCount = 0;
/*     */ 
/*     */   
/*     */   public ToolBelt(InventoryMetaWindowView playerInventory, ToolBeltComponent.ToolBeltItem[] items) {
/*  25 */     this.playerInventory = playerInventory;
/*  26 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean validateArrangementNumber(int arrangementNumber) {
/*  36 */     if (arrangementNumber < 0 || arrangementNumber >= 10) {
/*     */       
/*  38 */       System.out.println("Toolbelt arrangement number must be between 0 and 9 inclusive.");
/*  39 */       return false;
/*     */     } 
/*  41 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void nextArrangement() {
/*  50 */     PlayerData.lastToolBelt = (PlayerData.lastToolBelt + 1) % 10;
/*  51 */     loadArrangement(PlayerData.lastToolBelt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prevArrangement() {
/*  60 */     PlayerData.lastToolBelt = (PlayerData.lastToolBelt + 10 - 1) % 10;
/*  61 */     loadArrangement(PlayerData.lastToolBelt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadArrangement(int arrangementNumber) {
/*  71 */     if (validateArrangementNumber(arrangementNumber)) {
/*     */       
/*  73 */       PlayerData.lastToolBelt = arrangementNumber;
/*  74 */       setSlots(PlayerData.toolBelts[PlayerData.lastToolBelt]);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean saveArrangement(int arrangementNumber) {
/*  85 */     if (validateArrangementNumber(arrangementNumber)) {
/*     */       
/*  87 */       PlayerData.lastToolBelt = arrangementNumber;
/*  88 */       saveArrangement();
/*  89 */       return true;
/*     */     } 
/*  91 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int saveArrangement() {
/*  99 */     int arrangementNumber = PlayerData.lastToolBelt;
/* 100 */     long[] destToolBelt = PlayerData.toolBelts[arrangementNumber];
/* 101 */     for (int i = 0; i < this.items.length; i++)
/*     */     {
/* 103 */       destToolBelt[i] = (this.items[i] == null) ? -1L : this.items[i].getItem().getId();
/*     */     }
/*     */     
/* 106 */     long[] destToolBelt1 = PlayerData.toolSlots;
/* 107 */     for (int j = 0; j < this.items.length; j++)
/*     */     {
/* 109 */       destToolBelt1[j] = (this.items[j] == null) ? -1L : this.items[j].getItem().getId();
/*     */     }
/* 111 */     onArrangementSaved(arrangementNumber);
/* 112 */     return arrangementNumber;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setSlots(long[] slots) {
/* 117 */     for (int i = 0; i < this.slotCount; i++) {
/*     */       
/* 119 */       long toolId = slots[i];
/* 120 */       setSlot(i, toolId);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void setSlot(int slot, long toolId) {
/*     */     ToolBeltComponent.ToolBeltItem toolBeltItem;
/* 127 */     if (toolId != -1L) {
/*     */       
/* 129 */       toolBeltItem = toolBeltItemForId(toolId);
/*     */     }
/*     */     else {
/*     */       
/* 133 */       toolBeltItem = null;
/*     */     } 
/*     */     
/* 136 */     if (toolBeltItem != null) {
/*     */       
/* 138 */       this.items[slot] = toolBeltItem;
/* 139 */       PlayerData.toolSlots[slot] = toolId;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 144 */       this.items[slot] = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSlotCount() {
/* 153 */     return this.slotCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSlotCount(int slots) {
/* 164 */     if (this.slotCount == slots) {
/*     */       return;
/*     */     }
/*     */     
/* 168 */     int newSlots = Math.min(Math.max(0, slots), 10);
/*     */ 
/*     */     
/*     */     int i;
/*     */     
/* 173 */     for (i = this.slotCount; i < newSlots; i++) {
/*     */       
/* 175 */       long toolId = PlayerData.toolSlots[i];
/* 176 */       setSlot(i, toolId);
/*     */     } 
/*     */ 
/*     */     
/* 180 */     for (i = newSlots; i < 10; i++)
/*     */     {
/* 182 */       this.items[i] = null;
/*     */     }
/*     */     
/* 185 */     if (this.slotCount != newSlots) {
/*     */       
/* 187 */       this.slotCount = newSlots;
/* 188 */       onSlotCountChanged(newSlots);
/*     */     }
/*     */     else {
/*     */       
/* 192 */       this.slotCount = newSlots;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InventoryMetaItem getItemInSlot(int slot) {
/* 204 */     if (slot < 0 || slot > this.slotCount)
/*     */     {
/* 206 */       return null;
/*     */     }
/* 208 */     if (this.items[slot] == null)
/*     */     {
/* 210 */       return null;
/*     */     }
/* 212 */     return this.items[slot].getItem();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setItem(long id, int slot) {
/* 228 */     if (slot < this.slotCount && slot >= 0 && id != -1L) {
/*     */       
/* 230 */       InventoryMetaItem item = this.playerInventory.getItem(id);
/* 231 */       if (item != null && item.getId() != -1L) {
/*     */         
/* 233 */         removeItem(item);
/* 234 */         this.items[slot] = toolBeltItemForId(id);
/* 235 */         PlayerData.toolSlots[slot] = id;
/* 236 */         return true;
/*     */       } 
/*     */     } 
/* 239 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setItem(InventoryMetaItem item, int slot, boolean makeActive) {
/* 244 */     if (this.playerInventory.contains(item.getId())) {
/*     */       
/* 246 */       this.items[slot] = toolBeltItemForId(item.getId());
/* 247 */       PlayerData.toolSlots[slot] = item.getId();
/*     */       
/* 249 */       if (makeActive)
/*     */       {
/* 251 */         activateItemInSlot(slot);
/*     */       }
/* 253 */       return true;
/*     */     } 
/* 255 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeItem(InventoryMetaItem item) {
/* 265 */     boolean itemFoundAndRemoved = false;
/* 266 */     for (int i = 0; i < this.items.length; i++) {
/*     */       
/* 268 */       if (this.items[i] != null)
/*     */       {
/* 270 */         if (this.items[i].getItem() == item) {
/*     */           
/* 272 */           this.items[i] = null;
/* 273 */           itemFoundAndRemoved = true;
/*     */         } 
/*     */       }
/*     */     } 
/* 277 */     return itemFoundAndRemoved;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addInventoryItem(InventoryMetaItem item) {
/* 287 */     for (int i = 0; i < this.slotCount; i++) {
/*     */       
/* 289 */       if (item.getId() == PlayerData.toolSlots[i])
/*     */       {
/* 291 */         setItem(item, i, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected abstract void onArrangementSaved(int paramInt);
/*     */   
/*     */   protected abstract void onSlotCountChanged(int paramInt);
/*     */   
/*     */   protected abstract void activateItemInSlot(int paramInt);
/*     */   
/*     */   protected abstract ToolBeltComponent.ToolBeltItem toolBeltItemForId(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ToolBelt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */