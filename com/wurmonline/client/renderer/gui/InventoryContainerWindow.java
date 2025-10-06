/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class InventoryContainerWindow
/*     */   extends WWindow
/*     */   implements InventoryMetaListener {
/*     */   private final WurmTreeList<InventoryContainerItem> list;
/*     */   private final InventoryContainerItem rootItem;
/*     */   private final Map<Long, InventoryContainerItem> itemList;
/*     */   
/*     */   public class InventoryContainerItem
/*     */     extends TreeListItem {
/*     */     private static final int QL = 0;
/*     */     private static final int DAMAGE = 1;
/*     */     private static final int WEIGHT = 2;
/*     */     private final InventoryMetaItem item;
/*     */     private final boolean isContainer;
/*     */     
/*     */     public InventoryContainerItem(InventoryMetaItem item) {
/*  30 */       this.item = item;
/*  31 */       this.isContainer = ItemTypeUtilites.isContainer(item.getTypeBits());
/*  32 */       updateColour();
/*     */     }
/*     */ 
/*     */     
/*     */     public long getId() {
/*  37 */       return this.item.getId();
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryMetaItem getItem() {
/*  42 */       return this.item;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  48 */       return this.item.getDisplayName();
/*     */     }
/*     */ 
/*     */     
/*     */     float getQuality() {
/*  53 */       return this.item.getQuality();
/*     */     }
/*     */ 
/*     */     
/*     */     float getDamage() {
/*  58 */       return this.item.getDamage();
/*     */     }
/*     */ 
/*     */     
/*     */     float getWeight() {
/*  63 */       return this.item.getWeight();
/*     */     }
/*     */ 
/*     */     
/*     */     short getImproveIconId() {
/*  68 */       return this.item.getImproveIconId();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean getIsContainer() {
/*  73 */       return this.isContainer;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  79 */       switch (param) {
/*     */         
/*     */         case 0:
/*  82 */           return decimalFormat.format(this.item.getQuality());
/*     */         case 1:
/*  84 */           return decimalFormat.format(this.item.getDamage());
/*     */         case 2:
/*  86 */           return decimalFormat.format(this.item.getWeight());
/*     */       } 
/*  88 */       return "";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void doubleClick(int xMouse, int yMouse) {
/*  95 */       WurmComponent.hud.setActiveToolItem(this.item);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void rightClick(int xMouse, int yMouse) {
/* 101 */       WurmComponent.hud.popupRequested(xMouse, yMouse, this.item.getDisplayName(), this.item.getId(), getSelectedCommandTargets());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Texture getIcon() {
/* 107 */       return InventoryListComponent.getIcon(Short.valueOf(this.item.getType()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     final Texture getImpIcon() {
/* 113 */       return InventoryListComponent.getIcon(Short.valueOf(this.item.getImproveIconId()));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem aItem, int sortOn) {
/* 119 */       if (!(aItem instanceof InventoryContainerItem))
/*     */       {
/* 121 */         return 0;
/*     */       }
/*     */       
/* 124 */       InventoryContainerItem other = (InventoryContainerItem)aItem;
/*     */       
/* 126 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/* 129 */           return getName().compareToIgnoreCase(other.getName());
/*     */         case 0:
/* 131 */           return Float.compare(getQuality(), other.getQuality());
/*     */         case 1:
/* 133 */           return Float.compare(getDamage(), other.getDamage());
/*     */         case 2:
/* 135 */           return Float.compare(getWeight(), other.getWeight());
/*     */         case -3:
/* 137 */           return getImproveIconId() - other.getImproveIconId();
/*     */       } 
/*     */       
/* 140 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     DraggableComponent getDraggable() {
/* 147 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public long[] getSelectedCommandTargets() {
/* 152 */       return InventoryContainerWindow.this.getSelectedCommandTargets1(0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void updateColour() {
/* 157 */       if (this.item.getRarity() >= 1) {
/*     */         
/* 159 */         float[] rarityColors = this.item.getRarityColors();
/* 160 */         setCustomColor(rarityColors[0], rarityColors[1], rarityColors[2]);
/*     */       } 
/*     */       
/* 163 */       if (this.item.isColorOverride())
/*     */       {
/* 165 */         setCustomColor(this.item.getR(), this.item.getG(), this.item.getB());
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void setActiveColor() {
/* 171 */       setCustomColor(0.0F, 1.0F, 0.0F);
/* 172 */       setCustomSecondaryColor(0.0F, 1.0F, 0.5F);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void unsetActiveColor() {
/* 178 */       unsetCustomColor();
/* 179 */       unsetCustomSecondaryColor();
/* 180 */       updateColour();
/*     */     }
/*     */ 
/*     */     
/*     */     public final List<InventoryContainerItem> getSelectedItems() {
/* 185 */       return InventoryContainerWindow.this.getSelectedItems1();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/* 191 */       String pickText = getName();
/* 192 */       int count = getSelectedItems().size();
/* 193 */       if (count > 1)
/* 194 */         pickText = pickText + " (" + count + " items selected)"; 
/* 195 */       pd.addText(pickText);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InventoryContainerWindow(InventoryMetaItem item, InventoryMetaItem activeItem) {
/* 205 */     super(item.getBaseName());
/* 206 */     setTitle(item.getBaseName());
/*     */     
/* 208 */     this.rootItem = new InventoryContainerItem(item);
/*     */     
/* 210 */     int colWidth = this.text.getWidth("100.00") + 4;
/* 211 */     int weightWidth = this.text.getWidth("2000.00") + 4;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 217 */     String thirdColName = "Weight";
/*     */     
/* 219 */     int[] cols = { colWidth, colWidth, weightWidth };
/*     */     
/* 221 */     String[] colNames = { "QL", "DMG", thirdColName };
/*     */ 
/*     */     
/* 224 */     this
/* 225 */       .list = new WurmTreeList<>(item.getBaseName(), cols, colNames, true, true, this.rootItem, false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     this.itemList = new HashMap<>();
/* 234 */     this.itemList.put(Long.valueOf(this.rootItem.getId()), this.rootItem);
/*     */     
/* 236 */     addChildrend(this.rootItem, activeItem);
/* 237 */     setComponent(this.list);
/*     */     
/* 239 */     setPosition(hud.getWidth() / 2, hud.getHeight() / 2);
/* 240 */     setInitialSize(300, 400, false);
/*     */     
/* 242 */     hud.world.getInventoryManager().getPlayerInventory().addItemListener(this);
/* 243 */     hud.setEnabledOnPlayerStateButton(this.rootItem.getId(), true);
/*     */     
/* 245 */     boolean needToUpdateItems = false;
/* 246 */     if (item.getChildren().size() == 0)
/*     */     {
/* 248 */       needToUpdateItems = true;
/*     */     }
/*     */     
/* 251 */     if (!Options.loadInventoryStartup.value() && needToUpdateItems)
/*     */     {
/* 253 */       hud.world.getServerConnection().sendOpenInventory(-1L, item.getId());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 260 */     hud.setEnabledOnPlayerStateButton(this.rootItem.getId(), false);
/* 261 */     hud.world.getInventoryManager().getPlayerInventory().removeItemListener(this);
/* 262 */     hud.removeInventoryContainerWindow(this.rootItem.getId());
/*     */   }
/*     */ 
/*     */   
/*     */   private void addChildrend(InventoryContainerItem parentItem, InventoryMetaItem activeItem) {
/* 267 */     InventoryMetaItem item = parentItem.getItem();
/* 268 */     for (int i = 0; i < item.getChildren().size(); i++) {
/*     */       
/* 270 */       if (item.getChildren().get(i) != null) {
/*     */         
/* 272 */         InventoryContainerItem child = new InventoryContainerItem(item.getChildren().get(i));
/*     */         
/* 274 */         if (activeItem != null)
/*     */         {
/*     */           
/* 277 */           if (child.getId() == activeItem.getId())
/*     */           {
/* 279 */             child.setActiveColor();
/*     */           }
/*     */         }
/*     */         
/* 283 */         this.list.addTreeListItem(child, parentItem);
/* 284 */         this.itemList.put(Long.valueOf(child.getId()), child);
/* 285 */         addChildrend(child, activeItem);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addInventoryItem(InventoryMetaItem item) {
/* 294 */     InventoryContainerItem parentItem = this.itemList.get(Long.valueOf(item.getParentId()));
/* 295 */     if (parentItem != null) {
/*     */       
/* 297 */       InventoryContainerItem itemToAdd = new InventoryContainerItem(item);
/* 298 */       this.list.addTreeListItem(itemToAdd, parentItem);
/* 299 */       this.itemList.put(Long.valueOf(item.getId()), itemToAdd);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeInventoryItem(InventoryMetaItem item) {
/* 306 */     InventoryContainerItem itemToRemove = this.itemList.get(Long.valueOf(item.getId()));
/*     */     
/* 308 */     if (itemToRemove != null) {
/*     */ 
/*     */       
/* 311 */       if (itemToRemove.getId() == this.rootItem.getId()) {
/*     */         
/* 313 */         closePressed();
/*     */         return;
/*     */       } 
/* 316 */       this.itemList.remove(Long.valueOf(item.getId()));
/* 317 */       this.list.removeTreeListItem(itemToRemove);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateInventoryItem(InventoryMetaItem item) {
/* 324 */     InventoryContainerItem itemToUpdate = this.itemList.get(Long.valueOf(item.getId()));
/*     */     
/* 326 */     if (itemToUpdate != null)
/*     */     {
/* 328 */       itemToUpdate.updateColour();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFakeInventoryItem(long parentId) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeFakeInventoryItem(long parentId) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void itemDropped(int xMouse, int yMouse, DraggableComponent draggedObject) {
/* 348 */     if (draggedObject instanceof InventoryListComponent.InventoryTreeListItem) {
/*     */       
/* 350 */       handleInventoryTreeListItemDropped(xMouse, yMouse, (InventoryListComponent.InventoryTreeListItem)draggedObject);
/*     */       return;
/*     */     } 
/* 353 */     if (draggedObject instanceof InventoryContainerItem) {
/*     */       
/* 355 */       handleInventoryContainerItemDropped(xMouse, yMouse, (InventoryContainerItem)draggedObject);
/*     */     }
/* 357 */     else if (draggedObject instanceof PaperDollItem) {
/*     */       
/* 359 */       handleInventoryPaperDollItemDropped(xMouse, yMouse, (PaperDollItem)draggedObject);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleInventoryContainerItemDropped(int xMouse, int yMouse, InventoryContainerItem draggedItem) {
/* 365 */     WTreeListNode<InventoryContainerItem> droppedOnItem = this.list.getNodeAt(xMouse, yMouse);
/* 366 */     WTreeListNode<InventoryContainerItem> targetNode = (droppedOnItem != null) ? droppedOnItem : this.list.getNode(this.rootItem);
/*     */ 
/*     */     
/* 369 */     InventoryContainerItem targetItem = (InventoryContainerItem)targetNode.item;
/* 370 */     long targetId = targetItem.getId();
/*     */     
/* 372 */     List<WTreeListNode<InventoryContainerItem>> selectedLocals = new ArrayList<>();
/* 373 */     boolean selectedRemotes = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 379 */     if (!targetItem.getIsContainer() && draggedItem.getItem().getParentId() == targetItem.getItem().getParentId() && draggedItem.getItem() != targetItem.getItem()) {
/*     */ 
/*     */       
/* 382 */       long targetParentId = targetItem.getItem().getParentId();
/* 383 */       List<WTreeListNode<InventoryContainerItem>> nearLocals = new ArrayList<>();
/*     */ 
/*     */       
/* 386 */       selectedRemotes = false;
/*     */ 
/*     */       
/* 389 */       for (InventoryContainerItem selectedItem : this.list.getSelections()) {
/*     */ 
/*     */         
/* 392 */         WTreeListNode<InventoryContainerItem> selectedNode = this.list.getNode(selectedItem);
/*     */ 
/*     */ 
/*     */         
/* 396 */         if (selectedItem.getItem().getParentId() == targetParentId) {
/*     */ 
/*     */           
/* 399 */           selectedNode.setSelected(false);
/*     */           
/* 401 */           selectedLocals.add(selectedNode);
/*     */ 
/*     */           
/* 404 */           nearLocals.add(selectedNode);
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 409 */         selectedRemotes = true;
/*     */       } 
/*     */ 
/*     */       
/* 413 */       if (!nearLocals.isEmpty())
/*     */       {
/* 415 */         this.list.insertBefore(nearLocals, targetNode, yMouse);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 420 */     if (selectedRemotes)
/*     */     {
/* 422 */       hud.world.getServerConnection().sendMoveSomeItems(targetId, draggedItem.getSelectedCommandTargets());
/*     */     }
/*     */     
/* 425 */     for (WTreeListNode<InventoryContainerItem> selectedNode : selectedLocals)
/*     */     {
/* 427 */       selectedNode.setSelected(true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleInventoryTreeListItemDropped(int xMouse, int yMouse, InventoryListComponent.InventoryTreeListItem item) {
/* 433 */     WTreeListNode<InventoryContainerItem> droppedOnItem = this.list.getNodeAt(xMouse, yMouse);
/* 434 */     long id = this.rootItem.getId();
/*     */     
/* 436 */     if (droppedOnItem != null)
/*     */     {
/* 438 */       id = ((InventoryContainerItem)droppedOnItem.item).getId();
/*     */     }
/*     */     
/* 441 */     hud.world.getServerConnection().sendMoveSomeItems(id, item.getOwner().getSelectedCommandTargets());
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleInventoryPaperDollItemDropped(int xMouse, int yMouse, PaperDollItem item) {
/* 446 */     WTreeListNode<InventoryContainerItem> droppedOnItem = this.list.getNodeAt(xMouse, yMouse);
/* 447 */     long id = this.rootItem.getId();
/*     */     
/* 449 */     if (droppedOnItem != null)
/*     */     {
/* 451 */       id = ((InventoryContainerItem)droppedOnItem.item).getId();
/*     */     }
/*     */     
/* 454 */     hud.world.getServerConnection().sendMoveSomeItems(id, getCommandTargetsFrom(item.getItem()));
/*     */   }
/*     */ 
/*     */   
/*     */   public long[] getCommandTargetsFrom(InventoryMetaItem item) {
/* 459 */     if (item != null)
/*     */     {
/* 461 */       return new long[] { item
/* 462 */           .getId() };
/*     */     }
/* 464 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final long[] getSelectedCommandTargets1(int maxPerStack) {
/* 470 */     List<InventoryContainerItem> list1 = this.list.getSelections();
/*     */ 
/*     */     
/* 473 */     int count = 0;
/* 474 */     for (InventoryContainerItem item1 : list1) {
/*     */       
/* 476 */       int num = 1;
/* 477 */       if (maxPerStack > 0 && num > maxPerStack) {
/* 478 */         num = maxPerStack;
/*     */       }
/* 480 */       count += num;
/*     */     } 
/*     */     
/* 483 */     long[] result = new long[count];
/*     */     
/* 485 */     int pos = 0;
/* 486 */     for (InventoryContainerItem item : list1) {
/*     */       
/* 488 */       long[] ids = { item.getId() };
/* 489 */       int num = ids.length;
/* 490 */       if (maxPerStack > 0 && num > maxPerStack) {
/* 491 */         num = maxPerStack;
/*     */       }
/* 493 */       System.arraycopy(ids, 0, result, pos, num);
/* 494 */       pos += num;
/*     */     } 
/*     */     
/* 497 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public final List<InventoryContainerItem> getSelectedItems1() {
/* 502 */     return this.list.getSelections();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItem(InventoryMetaItem item, InventoryMetaItem oldItem) {
/* 507 */     if (item != null) {
/*     */       
/* 509 */       Long newId = Long.valueOf(item.getId());
/* 510 */       InventoryContainerItem newItem = this.itemList.get(newId);
/* 511 */       if (newItem != null)
/*     */       {
/* 513 */         newItem.setActiveColor();
/*     */       }
/*     */     } 
/*     */     
/* 517 */     if (oldItem != null) {
/*     */       
/* 519 */       Long oldId = Long.valueOf(oldItem.getId());
/* 520 */       InventoryContainerItem unColorItem = this.itemList.get(oldId);
/* 521 */       if (unColorItem != null)
/*     */       {
/* 523 */         unColorItem.unsetActiveColor();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 531 */     WTreeListNode<InventoryContainerItem> line = this.list.getNodeAt(xMouse, yMouse);
/*     */     
/* 533 */     if (line != null)
/*     */     {
/* 535 */       if (line.item != null) {
/*     */         
/* 537 */         long[] targetItemId = getCommandTargetsFrom(((InventoryContainerItem)line.item).getItem());
/* 538 */         if (targetItemId == null)
/*     */         {
/* 540 */           return null;
/*     */         }
/*     */         
/* 543 */         long[] selectedItemIds = getSelectedCommandTargets1(0);
/* 544 */         if (selectedItemIds == null)
/*     */         {
/* 546 */           return targetItemId;
/*     */         }
/*     */         
/* 549 */         for (int i = 0; i < targetItemId.length; i++) {
/*     */           
/* 551 */           for (int j = 0; j < selectedItemIds.length; j++) {
/*     */             
/* 553 */             if (targetItemId[i] == selectedItemIds[j])
/*     */             {
/*     */ 
/*     */               
/* 557 */               return selectedItemIds;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 562 */         return targetItemId;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 567 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public DraggableComponent getDraggableComponentAt(int xMouse, int yMouse) {
/* 572 */     WTreeListNode<InventoryContainerItem> item = this.list.getNodeAt(xMouse, yMouse);
/*     */     
/* 574 */     if (item != null)
/*     */     {
/* 576 */       return (DraggableComponent)item.item;
/*     */     }
/*     */     
/* 579 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final InventoryContainerItem getItemAt(int xMouse, int yMouse) {
/* 585 */     WTreeListNode<InventoryContainerItem> line = this.list.getNodeAt(xMouse, yMouse);
/* 586 */     if (line != null)
/*     */     {
/* 588 */       return (InventoryContainerItem)line.item;
/*     */     }
/* 590 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\InventoryContainerWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */