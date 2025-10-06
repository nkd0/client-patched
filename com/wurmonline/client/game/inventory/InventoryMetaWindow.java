/*     */ package com.wurmonline.client.game.inventory;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class InventoryMetaWindow
/*     */   implements InventoryMetaWindowControl, InventoryMetaWindowView
/*     */ {
/*     */   static final boolean SHOW_ACTIVITY = false;
/*     */   private final long windowId;
/*     */   private final String windowName;
/*     */   private final InventoryMetaItem rootItem;
/*     */   private final Map<Long, InventoryMetaItem> items;
/*     */   private final List<InventoryMetaListener> inventoryListeners;
/*     */   
/*     */   InventoryMetaWindow(long inventoryWindowId, String inventoryWindowName) {
/*  29 */     this.windowId = inventoryWindowId;
/*  30 */     this.windowName = inventoryWindowName;
/*  31 */     this.rootItem = new InventoryMetaItem(inventoryWindowId, inventoryWindowId, (short)-1, inventoryWindowName, "", "", (byte)0, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, -1, (short)-1, (short)0, (byte)0, (byte)0, (byte)-1);
/*     */ 
/*     */ 
/*     */     
/*  35 */     this.inventoryListeners = new ArrayList<>();
/*  36 */     this.items = new HashMap<>();
/*  37 */     this.items.put(Long.valueOf(inventoryWindowId), this.rootItem);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getWindowId() {
/*  43 */     return this.windowId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getWindowName() {
/*  49 */     return this.windowName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InventoryMetaItem getRootItem() {
/*  55 */     return this.rootItem;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InventoryMetaItem getItem(long id) {
/*  61 */     return this.items.get(Long.valueOf(id));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(long id) {
/*  67 */     return this.items.containsKey(Long.valueOf(id));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void clear() {
/*  73 */     List<InventoryMetaItem> children = new ArrayList<>(this.rootItem.getChildren());
/*  74 */     for (InventoryMetaItem child : children)
/*     */     {
/*  76 */       removeItemInternal(child.getId());
/*     */     }
/*     */     
/*  79 */     if (this.items.size() != 1)
/*     */     {
/*  81 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  83 */         System.out.println("WARNING: Items remained after clear of " + this);
/*     */       }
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
/*     */   public void addItem(long id, long parentId, short iconId, String baseName, String hoverText, String customName, byte materialId, float quality, float damage, float weight, int price, short impIconId, float r, float g, float b, short typeBits, byte temperature, byte rarity, byte auxData) {
/*  96 */     InventoryMetaItem oldItem = getItem(id);
/*  97 */     if (oldItem != null) {
/*     */       
/*  99 */       if (Options.USE_DEV_DEBUG) {
/*     */         
/* 101 */         System.out.println("WARNING: Existing item added to " + this);
/* 102 */         System.out.println("\tUpdating item instead, old data: " + oldItem);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 107 */       updateItem(id, parentId, baseName, customName, quality, damage, weight, price, impIconId, r, g, b, temperature, rarity, materialId, iconId);
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */     
/* 114 */     InventoryMetaItem item = new InventoryMetaItem(id, parentId, iconId, baseName, hoverText, customName, materialId, quality, damage, weight, r, g, b, price, impIconId, typeBits, temperature, rarity, auxData);
/*     */ 
/*     */ 
/*     */     
/* 118 */     if (parentId == 0L) {
/*     */       
/* 120 */       if (!contains(0L))
/*     */       {
/* 122 */         if (SHOW_ACTIVITY)
/*     */         {
/* 124 */           System.out.println("Reparenting zero parent");
/*     */         }
/* 126 */         item.setParentId(this.windowId);
/*     */ 
/*     */       
/*     */       }
/* 130 */       else if (Options.USE_DEV_DEBUG)
/*     */       {
/* 132 */         System.out.println("WARNING: Existing zero parent for add to " + this);
/* 133 */         System.out.println("\tNew item: " + item);
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 139 */     else if (!contains(parentId)) {
/*     */       
/* 141 */       if (Options.USE_DEV_DEBUG) {
/*     */         
/* 143 */         System.out.println("WARNING: Unknown parent for add to " + this);
/* 144 */         System.out.println("\tNew item: " + item);
/*     */       } 
/* 146 */       if (Options.logExtraErrors.value())
/*     */       {
/* 148 */         System.out.println("Ignoring ghost item.");
/*     */       }
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */     
/* 156 */     if (SHOW_ACTIVITY)
/*     */     {
/* 158 */       System.out.println("Add to " + this + " with " + item);
/*     */     }
/*     */     
/* 161 */     this.items.put(Long.valueOf(item.getId()), item);
/*     */     
/* 163 */     InventoryMetaItem parent = getItem(item.getParentId());
/* 164 */     parent.getChildren().add(item);
/*     */     
/* 166 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 168 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).addInventoryItem(item);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeItem(long id) {
/* 175 */     if (SHOW_ACTIVITY)
/*     */     {
/* 177 */       System.out.println("Remove from " + this + " by server");
/*     */     }
/*     */     
/* 180 */     removeItemInternal(id);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void removeItemInternal(long id) {
/* 186 */     InventoryMetaItem item = getItem(id);
/* 187 */     if (item == null) {
/*     */       
/* 189 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 191 */         System.out.println("WARNING: Missing item " + id + " removed from " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 196 */     if (SHOW_ACTIVITY)
/*     */     {
/* 198 */       System.out.println("Remove from " + this + " with " + item);
/*     */     }
/*     */     
/* 201 */     List<InventoryMetaItem> childrenCopy = new ArrayList<>(item.getChildren());
/* 202 */     if (!childrenCopy.isEmpty()) {
/*     */       
/* 204 */       if (SHOW_ACTIVITY) System.out.println("Item had children, removing them.");
/*     */       
/* 206 */       for (int j = 0; j < childrenCopy.size(); j++)
/*     */       {
/* 208 */         removeItemInternal(((InventoryMetaItem)childrenCopy.get(j)).getId());
/*     */       }
/*     */     } 
/*     */     
/* 212 */     InventoryMetaItem parent = getItem(item.getParentId());
/* 213 */     parent.getChildren().remove(item);
/*     */     
/* 215 */     this.items.remove(new Long(id));
/*     */     
/* 217 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 219 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).removeInventoryItem(item);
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
/*     */ 
/*     */   
/*     */   private void recursivelyRemoveItem(InventoryMetaItem item) {
/* 233 */     if (SHOW_ACTIVITY) System.out.println("Recursive remove in " + this + " of " + item);
/*     */     
/* 235 */     List<InventoryMetaItem> children = item.getChildren();
/* 236 */     for (InventoryMetaItem child : children)
/*     */     {
/* 238 */       recursivelyRemoveItem(child);
/*     */     }
/*     */     
/* 241 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 243 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).removeInventoryItem(item);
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
/*     */ 
/*     */   
/*     */   private void recursivelyAddItem(InventoryMetaItem item) {
/* 257 */     if (SHOW_ACTIVITY) System.out.println("Recursive add in " + this + " of " + item);
/*     */     
/* 259 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 261 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).addInventoryItem(item);
/*     */     }
/*     */     
/* 264 */     List<InventoryMetaItem> children = item.getChildren();
/* 265 */     for (InventoryMetaItem child : children)
/*     */     {
/* 267 */       recursivelyAddItem(child);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItem(long id, long newParentId, String newBaseName, String newCustomName, float newQuality, float newDamage, float newWeight, int newPrice, short improveIconId, float r, float g, float b, byte newTemperature, byte newRarity, byte newMaterial, short newIconId) {
/* 278 */     InventoryMetaItem item = getItem(id);
/* 279 */     if (item == null) {
/*     */       
/* 281 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 283 */         System.out.println("WARNING: Missing item " + id + " updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 288 */     if (SHOW_ACTIVITY)
/*     */     {
/* 290 */       System.out.println("Update in " + this + " on " + item);
/*     */     }
/*     */     
/* 293 */     if (newQuality != item.getQuality() || newDamage != item.getDamage() || newWeight != item
/* 294 */       .getWeight() || improveIconId != item.getImproveIconId())
/*     */     {
/* 296 */       updateItemData(id, newQuality, newDamage, newWeight, improveIconId);
/*     */     }
/*     */     
/* 299 */     if (newParentId != item.getParentId())
/*     */     {
/* 301 */       updateItemParent(id, newParentId);
/*     */     }
/*     */     
/* 304 */     if (!newCustomName.equals(item.getCustomName()))
/*     */     {
/* 306 */       updateItemCustomName(id, newCustomName);
/*     */     }
/*     */     
/* 309 */     if (r != item.getR() || g != item.getG() || b != item.getB())
/*     */     {
/* 311 */       updateItemColor(id, r, g, b, false);
/*     */     }
/*     */     
/* 314 */     if (!newBaseName.equals(item.getBaseName()))
/*     */     {
/* 316 */       updateItemType(id, item.getType(), newBaseName);
/*     */     }
/*     */     
/* 319 */     if (newRarity != item.getRarity())
/*     */     {
/* 321 */       updateItemRarity(id, newRarity);
/*     */     }
/*     */     
/* 324 */     if (newMaterial != item.getMaterialId())
/*     */     {
/* 326 */       updateItemMaterial(id, newMaterial);
/*     */     }
/*     */     
/* 329 */     if (newPrice != item.getPrice())
/*     */     {
/* 331 */       GameCrashedException.warn("WARNING: Price change in item update! new: " + newPrice + " item:" + item
/* 332 */           .getPrice());
/*     */     }
/*     */     
/* 335 */     if (newTemperature != item.getTemperature())
/*     */     {
/* 337 */       updateItemTemperature(id, newTemperature);
/*     */     }
/*     */     
/* 340 */     if (newIconId != item.getType())
/*     */     {
/* 342 */       updateItemType(item.getId(), newIconId, newBaseName);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemData(long id, float ql, float damage, float weight, short impIcon) {
/* 351 */     InventoryMetaItem item = getItem(id);
/* 352 */     if (item == null) {
/*     */       
/* 354 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 356 */         System.out.println("WARNING: Missing item " + id + " data updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 361 */     if (SHOW_ACTIVITY)
/*     */     {
/* 363 */       System.out.println("Data update in " + this + " on " + item + " with (" + ql + ", " + damage + ", " + weight + ", " + impIcon + ")");
/*     */     }
/*     */ 
/*     */     
/* 367 */     item.setData(ql, damage, weight, impIcon);
/*     */     
/* 369 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 371 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).updateInventoryItem(item);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemParent(long id, long parentId) {
/* 379 */     InventoryMetaItem item = getItem(id);
/* 380 */     if (item == null) {
/*     */       
/* 382 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 384 */         System.out.println("WARNING: Missing item " + id + " parent updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 389 */     if (SHOW_ACTIVITY)
/*     */     {
/* 391 */       System.out.println("Parent update in " + this + " on " + item + " with (" + parentId + ")");
/*     */     }
/*     */ 
/*     */     
/* 395 */     if (item.equals(this.rootItem)) {
/*     */       
/* 397 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 399 */         System.out.println("WARNING: Parent update on root item in " + this);
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 404 */       item.setMarkedForUpdate(true);
/* 405 */       recursivelyRemoveItem(item);
/*     */       
/* 407 */       InventoryMetaItem oldParent = getItem(item.getParentId());
/* 408 */       oldParent.getChildren().remove(item);
/*     */       
/* 410 */       if (contains(parentId)) {
/*     */         
/* 412 */         item.setParentId(parentId);
/*     */       }
/*     */       else {
/*     */         
/* 416 */         item.setParentId(this.windowId);
/* 417 */         if (Options.USE_DEV_DEBUG)
/*     */         {
/* 419 */           System.out.println("WARNING: Invalid new parent " + parentId + " in " + this);
/*     */         }
/*     */       } 
/*     */       
/* 423 */       InventoryMetaItem newParent = getItem(item.getParentId());
/* 424 */       newParent.getChildren().add(item);
/*     */       
/* 426 */       recursivelyAddItem(item);
/* 427 */       item.setMarkedForUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemName(long id, String name) {
/* 435 */     InventoryMetaItem item = getItem(id);
/* 436 */     if (item == null) {
/*     */       
/* 438 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 440 */         System.out.println("WARNING: Missing item " + id + " name updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 445 */     if (item.getBaseName().equals(name)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 451 */     if (SHOW_ACTIVITY)
/*     */     {
/* 453 */       System.out.println("Name update in " + this + " on " + item + " with (" + name + ")");
/*     */     }
/*     */ 
/*     */     
/* 457 */     if (item.equals(this.rootItem)) {
/*     */       
/* 459 */       item.setBaseName(name);
/*     */     }
/*     */     else {
/*     */       
/* 463 */       item.setMarkedForUpdate(true);
/* 464 */       recursivelyRemoveItem(item);
/*     */       
/* 466 */       item.setBaseName(name);
/*     */       
/* 468 */       recursivelyAddItem(item);
/* 469 */       item.setMarkedForUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemCustomName(long id, String name) {
/* 477 */     InventoryMetaItem item = getItem(id);
/* 478 */     if (item == null) {
/*     */       
/* 480 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 482 */         System.out.println("WARNING: Missing item " + id + " name updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 487 */     if (SHOW_ACTIVITY)
/*     */     {
/* 489 */       System.out.println("Name update in " + this + " on " + item + " with (" + name + ")");
/*     */     }
/*     */ 
/*     */     
/* 493 */     item.setCustomName(name);
/*     */     
/* 495 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 497 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).updateInventoryItem(item);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemColor(long id, float r, float g, float b, boolean override) {
/* 505 */     InventoryMetaItem item = getItem(id);
/* 506 */     if (item == null) {
/*     */       
/* 508 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 510 */         System.out.println("WARNING: Missing item " + id + " color updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 515 */     if (SHOW_ACTIVITY)
/*     */     {
/* 517 */       System.out.println("Color update in " + this + " on " + item + " with (" + r + ", " + g + ", " + b + ")");
/*     */     }
/*     */ 
/*     */     
/* 521 */     item.setR(r);
/* 522 */     item.setG(g);
/* 523 */     item.setB(b);
/* 524 */     item.setColorOverride(override);
/*     */     
/* 526 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 528 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).updateInventoryItem(item);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemType(long id, short icon, String baseName) {
/* 536 */     InventoryMetaItem item = getItem(id);
/* 537 */     if (item == null) {
/*     */       
/* 539 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 541 */         System.out.println("WARNING: Missing item " + id + " type updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 546 */     if (SHOW_ACTIVITY)
/*     */     {
/* 548 */       System.out.println("Type update in " + this + " on " + item + " with (" + icon + ", " + baseName + ")");
/*     */     }
/*     */ 
/*     */     
/* 552 */     if (item.equals(this.rootItem)) {
/*     */       
/* 554 */       item.setType(icon, baseName);
/*     */     }
/*     */     else {
/*     */       
/* 558 */       item.setMarkedForUpdate(true);
/* 559 */       recursivelyRemoveItem(item);
/*     */       
/* 561 */       item.setType(icon, baseName);
/*     */       
/* 563 */       recursivelyAddItem(item);
/* 564 */       item.setMarkedForUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemRarity(long id, byte newRarity) {
/* 571 */     InventoryMetaItem item = getItem(id);
/* 572 */     if (item == null) {
/*     */       
/* 574 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 576 */         System.out.println("WARNING: Missing item " + id + " type updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 581 */     if (SHOW_ACTIVITY)
/*     */     {
/* 583 */       System.out.println("Rarity update in " + this + " on " + item + " with (" + newRarity + ")");
/*     */     }
/*     */ 
/*     */     
/* 587 */     if (item.equals(this.rootItem)) {
/*     */       
/* 589 */       item.setRarity(newRarity);
/*     */     }
/*     */     else {
/*     */       
/* 593 */       item.setMarkedForUpdate(true);
/* 594 */       recursivelyRemoveItem(item);
/*     */       
/* 596 */       item.setRarity(newRarity);
/*     */       
/* 598 */       recursivelyAddItem(item);
/* 599 */       item.setMarkedForUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemMaterial(long id, byte newMaterial) {
/* 606 */     InventoryMetaItem item = getItem(id);
/* 607 */     if (item == null) {
/*     */       
/* 609 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 611 */         System.out.println("WARNING: Missing item " + id + " material updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 616 */     if (SHOW_ACTIVITY)
/*     */     {
/* 618 */       System.out.println("Material update in " + this + " on " + item + " with (" + newMaterial + ")");
/*     */     }
/*     */ 
/*     */     
/* 622 */     if (item.equals(this.rootItem)) {
/*     */       
/* 624 */       item.setMaterialId(newMaterial);
/*     */     }
/*     */     else {
/*     */       
/* 628 */       item.setMarkedForUpdate(true);
/* 629 */       recursivelyRemoveItem(item);
/*     */       
/* 631 */       item.setMaterialId(newMaterial);
/*     */       
/* 633 */       recursivelyAddItem(item);
/* 634 */       item.setMarkedForUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addItemListener(InventoryMetaListener inventoryListener) {
/* 641 */     this.inventoryListeners.add(inventoryListener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeItemListener(InventoryMetaListener inventoryListener) {
/* 647 */     this.inventoryListeners.remove(inventoryListener);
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
/*     */   public void addFakeItem(long parentId) {
/* 661 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 663 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).addFakeInventoryItem(parentId);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFakeItem(long parentId) {
/* 670 */     for (int i = 0; i < this.inventoryListeners.size(); i++)
/*     */     {
/* 672 */       ((InventoryMetaListener)this.inventoryListeners.get(i)).removeFakeInventoryItem(parentId);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 679 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 681 */       return this.windowName + " (" + this.windowId + ")";
/*     */     }
/* 683 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateItemTemperature(long id, byte temperature) {
/* 690 */     InventoryMetaItem item = getItem(id);
/* 691 */     if (item == null) {
/*     */       
/* 693 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 695 */         System.out.println("WARNING: Missing item " + id + " type updated in " + this);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 700 */     if (SHOW_ACTIVITY)
/*     */     {
/* 702 */       System.out.println("Temperature update in " + this + " on " + item + " with (" + temperature + ")");
/*     */     }
/*     */ 
/*     */     
/* 706 */     item.setTemperatureState(temperature);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */