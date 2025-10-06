/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.resources.textures.IconLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*      */ import com.wurmonline.shared.util.MaterialUtilities;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InventoryListComponent
/*      */   extends WurmDecorator
/*      */   implements InventoryMetaListener
/*      */ {
/*      */   private static final boolean SHOW_ACTIVITY = false;
/*      */   final InventoryMetaWindowView inventoryWindow;
/*      */   final WurmTreeList<InventoryTreeListItem> itemList;
/*      */   private final Map<Long, SingleTreeListItem> inventoryTreeListItems;
/*      */   final SingleTreeListItem rootItem;
/*      */   private final boolean preload;
/*      */   private static final String BML_DROP_FIELD_ID = "answer";
/*      */   private static final String BML_DROP_BUTTON_ID = "drop";
/*      */   private static final String XML_DROP = "<varray rescale='true'><text type='bold' text='Number of items to drop' /><input id='answer' maxchars='3' text='%d' /><harray><button text='Okay' id='drop' /></harray></varray>";
/*      */   
/*      */   abstract class InventoryTreeListItem
/*      */     extends TreeListItem
/*      */   {
/*      */     private static final int NO_IMP = -1;
/*      */     protected static final int QL = 0;
/*      */     protected static final int DAMAGE = 1;
/*      */     protected static final int WEIGHT = 2;
/*      */     protected static final int PRICE = 3;
/*      */     InventoryMetaItem item;
/*      */     String qlValue;
/*      */     String dmgValue;
/*      */     String weightValue;
/*      */     String itemName;
/*      */     String priceValue;
/*      */     String prettyPriceValue;
/*      */     float quality;
/*      */     float damage;
/*      */     float weight;
/*      */     float bodyDamage;
/*      */     float maxWoundDamage;
/*   84 */     int price = -1;
/*      */     
/*   86 */     short improveIconId = -1;
/*      */     
/*      */     final boolean isWound;
/*      */     
/*      */     final boolean isBodyPart;
/*      */     
/*      */     final boolean isContainer;
/*      */     
/*      */     final boolean isNodrop;
/*      */     
/*      */     final boolean isInventoryGroup;
/*      */ 
/*      */     
/*      */     InventoryTreeListItem() {
/*  100 */       this.isWound = false;
/*  101 */       this.isBodyPart = false;
/*  102 */       this.isContainer = false;
/*  103 */       this.isNodrop = false;
/*  104 */       this.isInventoryGroup = false;
/*      */     }
/*      */ 
/*      */     
/*      */     InventoryTreeListItem(InventoryMetaItem aItem) {
/*  109 */       short typeBits = aItem.getTypeBits();
/*  110 */       this.isWound = ItemTypeUtilites.isWound(typeBits);
/*  111 */       this.isBodyPart = ItemTypeUtilites.isBodypart(typeBits);
/*  112 */       this.isContainer = ItemTypeUtilites.isContainer(typeBits);
/*  113 */       this.isNodrop = ItemTypeUtilites.isNodrop(typeBits);
/*  114 */       this.isInventoryGroup = ItemTypeUtilites.isInventoryGroup(typeBits);
/*  115 */       this.item = aItem;
/*      */     }
/*      */ 
/*      */     
/*      */     abstract void update();
/*      */     
/*      */     final void updateStrings() {
/*  122 */       this.qlValue = decimalFormat.format(this.quality);
/*  123 */       this.dmgValue = decimalFormat.format(this.damage);
/*  124 */       this.weightValue = decimalFormat.format(this.weight);
/*      */       
/*  126 */       if (this.price > 0) {
/*      */         
/*  128 */         int val = this.price;
/*  129 */         int iron = val % 100;
/*  130 */         val /= 100;
/*  131 */         int copper = val % 100;
/*  132 */         val /= 100;
/*  133 */         int silver = val % 100;
/*  134 */         val /= 100;
/*  135 */         int gold = val;
/*      */         
/*  137 */         String str = "";
/*  138 */         if (gold > 0)
/*  139 */           str = str + gold + "g "; 
/*  140 */         if (silver > 0)
/*  141 */           str = str + silver + "s "; 
/*  142 */         if (copper > 0)
/*  143 */           str = str + copper + "c "; 
/*  144 */         if (iron > 0) {
/*  145 */           str = str + iron + "i ";
/*      */         }
/*  147 */         this.priceValue = bigdecimalFormat.format(this.price / 10000.0D);
/*  148 */         this.prettyPriceValue = str;
/*      */       }
/*      */       else {
/*      */         
/*  152 */         this.priceValue = "";
/*  153 */         this.prettyPriceValue = null;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void isBeingRenderered() {
/*  160 */       if (this.maxWoundDamage > 0.0F)
/*      */       
/*  162 */       { float sev = this.maxWoundDamage;
/*  163 */         if (sev > 64.0F) sev = 64.0F; 
/*  164 */         sev = (float)(Math.log(sev) / Math.log(2.0D));
/*      */         
/*  166 */         setCustomColor(1.0F, 0.95F - sev * 0.15F, 0.4F - sev * 0.05F);
/*      */         
/*      */          }
/*      */       
/*  170 */       else if (this.isWound || this.isBodyPart) { unsetCustomColor(); }
/*      */     
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getName() {
/*  177 */       return this.itemName;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getParameter(int param) {
/*  183 */       switch (param) {
/*      */         
/*      */         case 0:
/*  186 */           return this.qlValue;
/*      */         case 1:
/*  188 */           return this.dmgValue;
/*      */         case 2:
/*  190 */           return this.weightValue;
/*      */         case 3:
/*  192 */           return this.priceValue;
/*      */       } 
/*  194 */       GameCrashedException.warn("Unexpected ITLI parameter " + param);
/*  195 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     int compareTo(TreeListItem aItem, int sortOn) {
/*  202 */       if (!(aItem instanceof InventoryTreeListItem)) {
/*      */         
/*  204 */         GameCrashedException.warn("Incompatible ITLI comparison");
/*  205 */         return 0;
/*      */       } 
/*      */       
/*  208 */       InventoryTreeListItem other = (InventoryTreeListItem)aItem;
/*      */ 
/*      */       
/*  211 */       int inventoryContainerSort = sortInventoryContainer(other);
/*  212 */       if (inventoryContainerSort != 0)
/*      */       {
/*  214 */         return inventoryContainerSort;
/*      */       }
/*      */       
/*      */       try {
/*  218 */         switch (sortOn) {
/*      */           
/*      */           case -2:
/*  221 */             return this.itemName.compareToIgnoreCase(other.itemName);
/*      */           case 0:
/*  223 */             return Float.compare(this.quality, other.quality);
/*      */           case 1:
/*  225 */             return Float.compare(this.damage, other.damage);
/*      */           case 2:
/*  227 */             return Float.compare(this.weight, other.weight);
/*      */           case 3:
/*  229 */             return Float.compare(this.price, other.price);
/*      */           case -3:
/*  231 */             return this.improveIconId - other.improveIconId;
/*      */         } 
/*      */         
/*  234 */         GameCrashedException.warn("Unexpected ITLI sort " + sortOn);
/*  235 */         return 0;
/*      */       }
/*  237 */       catch (Exception ex) {
/*  238 */         return 0;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private int sortInventoryContainer(InventoryTreeListItem other) {
/*  249 */       if (this.isInventoryGroup) {
/*      */         
/*  251 */         if (other.isInventoryGroup)
/*      */         {
/*  253 */           return 0;
/*      */         }
/*      */ 
/*      */         
/*  257 */         return 1;
/*      */       } 
/*      */       
/*  260 */       if (other.isInventoryGroup)
/*      */       {
/*      */         
/*  263 */         return -1;
/*      */       }
/*      */       
/*  266 */       return 0;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Texture getIcon() {
/*  272 */       return InventoryListComponent.getIcon(Short.valueOf(this.item.getType()));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final Texture getImpIcon() {
/*  279 */       if (this.improveIconId == -1)
/*      */       {
/*  281 */         return null;
/*      */       }
/*  283 */       return InventoryListComponent.getIcon(Short.valueOf(this.improveIconId));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void rightClick(int xMouse, int yMouse) {
/*  289 */       WurmComponent.hud.popupRequested(xMouse, yMouse, this.item.getDisplayName(), this.item.getId(), InventoryListComponent.this.getSelectedCommandTargets());
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void leftClick(int xMouse, int yMouse) {}
/*      */ 
/*      */ 
/*      */     
/*      */     long getDropTarget() {
/*  300 */       return this.item.getId();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     DraggableComponent getDraggable() {
/*  306 */       return this;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void doubleClick(int xMouse, int yMouse) {
/*  312 */       InventoryListComponent.this.itemDoubleClicked(this.item);
/*      */     }
/*      */ 
/*      */     
/*      */     abstract int getCommandTargetCount();
/*      */     
/*      */     abstract long[] getCommandTargetIds();
/*      */     
/*      */     public List<InventoryTreeListItem> getSelectedItems() {
/*  321 */       return InventoryListComponent.this.itemList.getSelections();
/*      */     }
/*      */ 
/*      */     
/*      */     final InventoryListComponent getOwner() {
/*  326 */       return InventoryListComponent.this;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private final class SingleTreeListItem
/*      */     extends InventoryTreeListItem
/*      */   {
/*      */     private final Map<String, InventoryListComponent.GroupTreeListItem> groups;
/*      */     
/*      */     private InventoryListComponent.GroupTreeListItem parentGroup;
/*      */     InventoryListComponent.FakeInventoryTreeListItem fakeInventoryItem;
/*      */     
/*      */     SingleTreeListItem(InventoryMetaItem aItem) {
/*  340 */       super(aItem);
/*      */       
/*  342 */       this.groups = new HashMap<>();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void update() {
/*  348 */       this.itemName = this.item.getDisplayName();
/*  349 */       this.improveIconId = this.item.getImproveIconId();
/*      */       
/*  351 */       this.quality = this.item.getQuality();
/*  352 */       this.damage = this.item.getDamage();
/*  353 */       this.price = this.item.getPrice();
/*  354 */       this.weight = this.item.getWeight();
/*      */       
/*  356 */       if (this.item.getRarity() >= 1) {
/*      */         
/*  358 */         boolean isThisItemActivated = false;
/*      */ 
/*      */         
/*  361 */         long activatedItemId = WurmComponent.hud.getActiveToolItemId();
/*  362 */         if (activatedItemId != -1L)
/*      */         {
/*  364 */           if (activatedItemId == this.item.getId())
/*      */           {
/*  366 */             isThisItemActivated = true;
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*  371 */         if (!isThisItemActivated) {
/*      */           
/*  373 */           float[] rarityColors = this.item.getRarityColors();
/*  374 */           setCustomColor(rarityColors[0], rarityColors[1], rarityColors[2]);
/*      */         } 
/*      */       } 
/*      */       
/*  378 */       if (this.item.isColorOverride())
/*      */       {
/*  380 */         setCustomColor(this.item.getR(), this.item.getG(), this.item.getB());
/*      */       }
/*  382 */       if (Options.colorItemsDamage.value())
/*      */       {
/*  384 */         if (this.damage >= 20.0F) {
/*      */           
/*  386 */           setColumnColor(1, 1.0F, 0.75F, 0.5F);
/*      */         }
/*  388 */         else if (this.damage > 0.0F) {
/*      */           
/*  390 */           setColumnColor(1, 1.0F, 1.0F, 0.5F);
/*      */         }
/*      */         else {
/*      */           
/*  394 */           unsetColumnColor(1);
/*      */         } 
/*      */       }
/*      */       
/*  398 */       updateStrings();
/*  399 */       updateWounds(false);
/*      */       
/*  401 */       if (this.parentGroup != null)
/*      */       {
/*  403 */         this.parentGroup.update();
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*      */     void updateWounds(boolean bubble) {
/*  409 */       if (!this.isWound && !this.isBodyPart) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/*  414 */       if (this.isWound) {
/*      */         
/*  416 */         this.bodyDamage = this.damage;
/*  417 */         this.maxWoundDamage = this.damage;
/*      */       }
/*  419 */       else if (this.isBodyPart) {
/*      */         
/*  421 */         this.bodyDamage = 0.0F;
/*  422 */         this.maxWoundDamage = 0.0F;
/*  423 */         for (InventoryListComponent.GroupTreeListItem childGroup : this.groups.values()) {
/*      */           
/*  425 */           if (childGroup.isWound || childGroup.isBodyPart) {
/*      */             
/*  427 */             this.bodyDamage += childGroup.bodyDamage;
/*  428 */             if (this.maxWoundDamage < childGroup.maxWoundDamage) {
/*  429 */               this.maxWoundDamage = childGroup.maxWoundDamage;
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*  434 */       if (this.parentGroup != null && bubble)
/*      */       {
/*  436 */         this.parentGroup.updateWounds();
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void getHoverDescription(PickData pd) {
/*  443 */       String pickText = getName();
/*  444 */       if (this.price > 0)
/*      */       {
/*  446 */         pickText = pickText + ": " + this.prettyPriceValue;
/*      */       }
/*      */       
/*  449 */       int count = InventoryListComponent.this.itemList.getSelections().size();
/*  450 */       if (count > 1)
/*      */       {
/*  452 */         pickText = pickText + " (" + count + " items selected)";
/*      */       }
/*      */       
/*  455 */       pd.addText(pickText);
/*  456 */       if (this.item.getTemperature() != 0)
/*      */       {
/*  458 */         pd.addText(this.item.getTemperatureStateText());
/*      */       }
/*  460 */       if (!this.item.getHoverText().isEmpty())
/*      */       {
/*  462 */         pd.addText(this.item.getHoverText());
/*      */       }
/*  464 */       pd.addDevText("Id: " + this.item.getId() + " parent: " + this.item.getParentId());
/*  465 */       pd.addDevText("Damage: " + this.damage + ", bodyDamage: " + this.bodyDamage + ", maxWoundDamage: " + this.maxWoundDamage);
/*  466 */       pd.addDevText("isWound:" + this.isWound + " isBody: " + this.isBodyPart);
/*  467 */       pd.addDevText("isContainer: " + this.isContainer + " isNodrop: " + this.isNodrop);
/*  468 */       byte materialId = this.item.getMaterialId();
/*  469 */       pd.addDevText("material: " + MaterialUtilities.getMaterialString(materialId) + " (" + materialId + ")");
/*  470 */       pd.addDevText("baseName: " + this.item.getBaseName());
/*  471 */       pd.addDevText("groupName: " + this.item.getGroupName());
/*  472 */       pd.addDevText("temperature: " + this.item.getTemperature());
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public int getTemperatureIndex() {
/*  478 */       int tempState = this.item.getTemperature();
/*      */ 
/*      */       
/*  481 */       if (tempState == 0 || tempState > 7) {
/*  482 */         return 0;
/*      */       }
/*  484 */       return tempState + 2;
/*      */     }
/*      */ 
/*      */     
/*      */     void addChild(SingleTreeListItem itli) {
/*  489 */       InventoryListComponent.GroupTreeListItem group = getGroup(itli.item);
/*      */       
/*  491 */       group.addMember(itli);
/*  492 */       itli.parentGroup = group;
/*      */       
/*  494 */       update();
/*      */     }
/*      */ 
/*      */     
/*      */     void removeChild(SingleTreeListItem itli) {
/*  499 */       InventoryListComponent.GroupTreeListItem group = getGroup(itli.item);
/*      */       
/*  501 */       if (group.removeMember(itli))
/*      */       {
/*      */         
/*  504 */         this.groups.remove(itli.item.getGroupName());
/*      */       }
/*  506 */       itli.parentGroup = null;
/*      */       
/*  508 */       update();
/*      */     }
/*      */ 
/*      */     
/*      */     private InventoryListComponent.GroupTreeListItem getGroup(InventoryMetaItem aItem) {
/*  513 */       InventoryListComponent.GroupTreeListItem group = this.groups.get(aItem.getGroupName());
/*  514 */       if (group == null) {
/*      */         
/*  516 */         group = new InventoryListComponent.GroupTreeListItem(aItem, this);
/*  517 */         this.groups.put(aItem.getGroupName(), group);
/*      */       } 
/*  519 */       return group;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     boolean isContainer() {
/*  525 */       return this.isContainer;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     int getCommandTargetCount() {
/*  531 */       return 1;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     long[] getCommandTargetIds() {
/*  537 */       return new long[] { this.item
/*  538 */           .getId() };
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public String toString() {
/*  544 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/*  546 */         return (this.item != null) ? this.item.toString() : "Null item";
/*      */       }
/*  548 */       return super.toString();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final class GroupTreeListItem
/*      */     extends InventoryTreeListItem
/*      */   {
/*      */     private final List<InventoryListComponent.SingleTreeListItem> items;
/*      */ 
/*      */ 
/*      */     
/*      */     private final InventoryListComponent.SingleTreeListItem parentItli;
/*      */ 
/*      */     
/*      */     private boolean expanded;
/*      */ 
/*      */ 
/*      */     
/*      */     GroupTreeListItem(InventoryMetaItem aItem, InventoryListComponent.SingleTreeListItem parent) {
/*  570 */       super(aItem);
/*  571 */       this.parentItli = parent;
/*      */       
/*  573 */       this.items = new ArrayList<>();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void update() {
/*  579 */       this.itemName = this.item.getGroupName() + " (" + this.items.size() + "x)";
/*      */       
/*  581 */       this.quality = 0.0F;
/*  582 */       this.damage = 0.0F;
/*  583 */       this.price = 0;
/*  584 */       this.weight = 0.0F;
/*      */       
/*  586 */       if (this.item.getRarity() >= 1) {
/*      */         
/*  588 */         float[] rarityColors = this.item.getRarityColors();
/*  589 */         setCustomColor(rarityColors[0], rarityColors[1], rarityColors[2]);
/*      */       } 
/*      */       
/*  592 */       for (InventoryListComponent.InventoryTreeListItem itli : this.items) {
/*      */         
/*  594 */         this.quality += itli.quality;
/*  595 */         this.damage += itli.damage;
/*  596 */         this.price += Math.max(0, itli.price);
/*  597 */         this.weight += itli.weight;
/*      */       } 
/*      */       
/*  600 */       this.quality /= this.items.size();
/*  601 */       if (!this.isWound)
/*      */       {
/*  603 */         this.damage /= this.items.size();
/*      */       }
/*      */       
/*  606 */       if (Options.colorItemsDamage.value())
/*      */       {
/*  608 */         if (this.damage >= 20.0F) {
/*      */           
/*  610 */           setColumnColor(1, 1.0F, 0.75F, 0.5F);
/*      */         }
/*  612 */         else if (this.damage > 0.0F) {
/*      */           
/*  614 */           setColumnColor(1, 1.0F, 1.0F, 0.5F);
/*      */         }
/*      */         else {
/*      */           
/*  618 */           unsetColumnColor(1);
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/*  623 */       updateStrings();
/*  624 */       updateWounds();
/*      */     }
/*      */ 
/*      */     
/*      */     void updateWounds() {
/*  629 */       if (!this.isWound && !this.isBodyPart) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/*  634 */       this.bodyDamage = 0.0F;
/*  635 */       this.maxWoundDamage = 0.0F;
/*  636 */       for (InventoryListComponent.InventoryTreeListItem child : this.items) {
/*      */         
/*  638 */         this.bodyDamage += child.bodyDamage;
/*  639 */         if (this.maxWoundDamage < child.maxWoundDamage) {
/*  640 */           this.maxWoundDamage = child.maxWoundDamage;
/*      */         }
/*      */       } 
/*  643 */       this.parentItli.updateWounds(true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void getHoverDescription(PickData pd) {
/*  649 */       pd.addText("Pile of " + this.items.size() + " " + this.item.getGroupName());
/*  650 */       if (this.price > 0)
/*      */       {
/*  652 */         pd.addText("Value: " + this.prettyPriceValue + "total");
/*      */       }
/*      */       
/*  655 */       int count = InventoryListComponent.this.itemList.getSelections().size();
/*  656 */       if (count > 1)
/*      */       {
/*  658 */         pd.addText(count + " items selected");
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void orderChanged() {
/*  665 */       List<WTreeListNode<InventoryListComponent.InventoryTreeListItem>> nodeChildren = (List)(InventoryListComponent.this.itemList.getNode((T)this)).children;
/*      */       
/*  667 */       this.items.clear();
/*  668 */       for (WTreeListNode<InventoryListComponent.InventoryTreeListItem> nodeChild : nodeChildren)
/*      */       {
/*  670 */         this.items.add((InventoryListComponent.SingleTreeListItem)nodeChild.item);
/*      */       }
/*      */       
/*  673 */       this.item = ((InventoryListComponent.SingleTreeListItem)this.items.get(0)).item;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void addMember(InventoryListComponent.SingleTreeListItem itli) {
/*  679 */       if (this.items.isEmpty()) {
/*      */         
/*  681 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " was a new group");
/*      */         
/*  683 */         InventoryListComponent.this.itemList.addTreeListItem(itli, this.parentItli);
/*      */       
/*      */       }
/*  686 */       else if (this.items.size() == 1) {
/*      */         
/*  688 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " made a pair");
/*      */         
/*  690 */         InventoryListComponent.InventoryTreeListItem singleItem = this.items.get(0);
/*      */ 
/*      */         
/*  693 */         InventoryListComponent.this.itemList.spliceTreeListItem(singleItem, this);
/*      */ 
/*      */         
/*  696 */         InventoryListComponent.this.itemList.getNode(this).setOpen(this.expanded);
/*      */         
/*  698 */         InventoryListComponent.this.itemList.addTreeListItem(itli, this);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  703 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " was added to the others");
/*      */ 
/*      */         
/*  706 */         InventoryListComponent.this.itemList.addTreeListItem(itli, this);
/*      */       } 
/*      */       
/*  709 */       this.items.add(itli);
/*      */ 
/*      */ 
/*      */       
/*  713 */       update();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     boolean removeMember(InventoryListComponent.SingleTreeListItem itli) {
/*  723 */       if (this.items.size() == 1) {
/*      */         
/*  725 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " was the last item");
/*      */ 
/*      */         
/*  728 */         InventoryListComponent.this.itemList.removeTreeListItem(itli);
/*      */         
/*  730 */         return true;
/*      */       } 
/*      */       
/*  733 */       if (this.items.size() == 2) {
/*      */         
/*  735 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " was a pair");
/*      */         
/*  737 */         InventoryListComponent.SingleTreeListItem otherItem = this.items.get(0);
/*  738 */         if (otherItem == itli) {
/*  739 */           otherItem = this.items.get(1);
/*      */         }
/*      */         
/*  742 */         this.expanded = InventoryListComponent.this.itemList.getNode(this).isOpen();
/*      */         
/*  744 */         InventoryListComponent.this.itemList.removeTreeListItem(itli);
/*      */         
/*  746 */         InventoryListComponent.this.itemList.unspliceTreeListItem(this, otherItem);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  751 */         if (InventoryListComponent.SHOW_ACTIVITY) System.out.println(itli + " leaves a group");
/*      */ 
/*      */         
/*  754 */         InventoryListComponent.this.itemList.removeTreeListItem(itli);
/*      */       } 
/*      */       
/*  757 */       this.items.remove(itli);
/*      */ 
/*      */       
/*  760 */       this.item = ((InventoryListComponent.SingleTreeListItem)this.items.get(0)).item;
/*      */       
/*  762 */       update();
/*      */       
/*  764 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     int getCommandTargetCount() {
/*  770 */       return this.items.size();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     long[] getCommandTargetIds() {
/*  776 */       long[] targetIds = new long[this.items.size()];
/*  777 */       for (int i = 0; i < targetIds.length; i++)
/*      */       {
/*  779 */         targetIds[i] = ((InventoryListComponent.SingleTreeListItem)this.items.get(i)).item.getId();
/*      */       }
/*  781 */       return targetIds;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public List<InventoryListComponent.InventoryTreeListItem> getSelectedItems() {
/*  787 */       List<InventoryListComponent.InventoryTreeListItem> returnList = new ArrayList<>();
/*      */       
/*  789 */       for (int i = 0; i < this.items.size(); i++) {
/*      */         
/*  791 */         if (this.items.get(i) != null)
/*      */         {
/*  793 */           returnList.add(this.items.get(i));
/*      */         }
/*      */       } 
/*  796 */       return returnList;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public String toString() {
/*  802 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/*  804 */         return "Group of " + this.items.size() + "x " + this.item;
/*      */       }
/*  806 */       return super.toString();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private final class FakeInventoryTreeListItem
/*      */     extends InventoryTreeListItem
/*      */   {
/*      */     boolean hasSentRequest = false;
/*      */     private final long parentId;
/*      */     
/*      */     FakeInventoryTreeListItem(long aParentId) {
/*  818 */       this.parentId = aParentId;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void update() {}
/*      */ 
/*      */ 
/*      */     
/*      */     void isBeingRenderered() {
/*  829 */       if (!this.hasSentRequest) {
/*      */         
/*  831 */         this.hasSentRequest = true;
/*  832 */         WurmComponent.hud.world.getServerConnection().sendOpenInventory(InventoryListComponent.this.inventoryWindow.getWindowId(), this.parentId);
/*      */       } 
/*      */       
/*  835 */       super.isBeingRenderered();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getName() {
/*  841 */       return "Loading..";
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getParameter(int i) {
/*  847 */       return "";
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     int compareTo(TreeListItem aItem, int sortOn) {
/*  853 */       return -1;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Texture getIcon() {
/*  859 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void rightClick(int xMouse, int yMouse) {}
/*      */ 
/*      */ 
/*      */     
/*      */     long getDropTarget() {
/*  870 */       return this.parentId;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     DraggableComponent getDraggable() {
/*  876 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void doubleClick(int xMouse, int yMouse) {}
/*      */ 
/*      */ 
/*      */     
/*      */     int getCommandTargetCount() {
/*  887 */       return 0;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     long[] getCommandTargetIds() {
/*  893 */       return new long[0];
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public String toString() {
/*  899 */       if (Options.USE_DEV_DEBUG) {
/*      */ 
/*      */         
/*  902 */         InventoryListComponent.InventoryTreeListItem lParent = (InventoryListComponent.InventoryTreeListItem)InventoryListComponent.this.inventoryTreeListItems.get(Long.valueOf(this.parentId));
/*  903 */         return "Fake child of " + lParent;
/*      */       } 
/*  905 */       return super.toString();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static Texture getIcon(Short image_id) {
/*  936 */     return (Texture)IconLoader.getIcon(image_id);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public InventoryListComponent(InventoryMetaWindowView _inventoryWindow, boolean _showPrice, boolean _canShowImp, boolean _canPreload) {
/*  942 */     super((String)null, (FlexComponent)null);
/*      */     int[] cols;
/*      */     String colNames[], thirdColName;
/*  945 */     boolean showPrice = _showPrice;
/*  946 */     this.preload = _canPreload;
/*  947 */     this.inventoryWindow = _inventoryWindow;
/*      */     
/*  949 */     this.inventoryTreeListItems = new HashMap<>();
/*      */     
/*  951 */     int colWidth = this.text.getWidth("100.00") + 4;
/*  952 */     int weightWidth = this.text.getWidth("2000.00") + 4;
/*  953 */     int priceWidth = this.text.getWidth("1000.0000") + 4;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  958 */     if (this.inventoryWindow.getWindowName().matches("^[A-Za-z ]*storage bin.*") || this.inventoryWindow
/*  959 */       .getWindowName().matches("^[A-Za-z ]*container unit.*")) {
/*      */       
/*  961 */       thirdColName = "Volume";
/*      */     }
/*      */     else {
/*      */       
/*  965 */       thirdColName = "Weight";
/*      */     } 
/*      */     
/*  968 */     if (showPrice) {
/*      */       
/*  970 */       cols = new int[] { colWidth, colWidth, weightWidth, priceWidth };
/*      */       
/*  972 */       colNames = new String[] { "QL", "DMG", thirdColName, "Price" };
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  977 */       cols = new int[] { colWidth, colWidth, weightWidth };
/*      */       
/*  979 */       colNames = new String[] { "QL", "DMG", thirdColName };
/*      */     } 
/*      */ 
/*      */     
/*  983 */     this.rootItem = new SingleTreeListItem(this.inventoryWindow.getRootItem());
/*  984 */     this.inventoryTreeListItems.put(Long.valueOf(this.rootItem.item.getId()), this.rootItem);
/*      */ 
/*      */     
/*  987 */     boolean isPlayerOneInventory = (this.inventoryWindow.getWindowId() == -1L);
/*      */     
/*  989 */     this
/*  990 */       .itemList = new WurmTreeList<>("Inv treelist " + this.inventoryWindow, cols, colNames, _canShowImp, Options.impColumn.value(), this.rootItem, isPlayerOneInventory);
/*  991 */     this.component = this.itemList;
/*  992 */     this.component.parent = this;
/*      */     
/*  994 */     this.inventoryWindow.addItemListener(this);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addInventoryItem(InventoryMetaItem item) {
/* 1000 */     SingleTreeListItem itli, lParent = this.inventoryTreeListItems.get(Long.valueOf(item.getParentId()));
/* 1001 */     if (lParent == null) {
/*      */       
/* 1003 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value())
/* 1004 */         System.out.println("ERROR: Parent not found for " + item); 
/* 1005 */       lParent = this.rootItem;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1011 */     if (item.isMarkedForUpdate()) {
/*      */       
/* 1013 */       itli = this.inventoryTreeListItems.get(Long.valueOf(item.getId()));
/* 1014 */       if (itli == null) {
/*      */         
/* 1016 */         if (SHOW_ACTIVITY || Options.logExtraErrors.value())
/* 1017 */           System.out.println("WARNING: Marked item not found for " + item); 
/*      */         return;
/*      */       } 
/* 1020 */       if (SHOW_ACTIVITY) System.out.println("Found marked item for " + item);
/*      */     
/*      */     } else {
/*      */       
/* 1024 */       itli = new SingleTreeListItem(item);
/* 1025 */       this.inventoryTreeListItems.put(Long.valueOf(item.getId()), itli);
/* 1026 */       if (SHOW_ACTIVITY) System.out.println("Creating new item for " + item);
/*      */     
/*      */     } 
/* 1029 */     lParent.addChild(itli);
/* 1030 */     updateInventoryItem(item);
/*      */ 
/*      */ 
/*      */     
/* 1034 */     if (itli.fakeInventoryItem != null && !itli.fakeInventoryItem.hasSentRequest)
/*      */     {
/* 1036 */       this.itemList.addTreeListItem(itli.fakeInventoryItem, itli);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeInventoryItem(InventoryMetaItem item) {
/*      */     SingleTreeListItem itli;
/* 1044 */     if (item.isMarkedForUpdate()) {
/*      */       
/* 1046 */       itli = this.inventoryTreeListItems.get(Long.valueOf(item.getId()));
/* 1047 */       if (SHOW_ACTIVITY) System.out.println("Marking item for " + item);
/*      */     
/*      */     } else {
/*      */       
/* 1051 */       itli = this.inventoryTreeListItems.remove(Long.valueOf(item.getId()));
/* 1052 */       if (SHOW_ACTIVITY) System.out.println("Removing item for " + item);
/*      */     
/*      */     } 
/* 1055 */     if (itli == null) {
/*      */       
/* 1057 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1058 */         System.out.println("WARNING: Existing item not found for " + item);
/*      */       }
/*      */       return;
/*      */     } 
/* 1062 */     SingleTreeListItem lParent = this.inventoryTreeListItems.get(Long.valueOf(item.getParentId()));
/* 1063 */     if (lParent == null) {
/*      */       
/* 1065 */       lParent = this.rootItem;
/* 1066 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1067 */         System.out.println("WARNING: Parent not found in removal of " + item);
/*      */       }
/*      */     } 
/* 1070 */     lParent.removeChild(itli);
/* 1071 */     updateInventoryItem(lParent.item);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1077 */     if (itli.fakeInventoryItem != null) {
/*      */       
/* 1079 */       this.itemList.removeTreeListItem(itli.fakeInventoryItem);
/* 1080 */       if (!item.isMarkedForUpdate()) {
/*      */         
/* 1082 */         itli.fakeInventoryItem = null;
/* 1083 */         if (SHOW_ACTIVITY) System.out.println("Automatically removing fake item for " + item);
/*      */       
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateInventoryItem(InventoryMetaItem item) {
/* 1092 */     if (item == this.rootItem.item) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1097 */     SingleTreeListItem lParent = this.inventoryTreeListItems.get(Long.valueOf(item.getParentId()));
/* 1098 */     if (lParent == null) {
/*      */       
/* 1100 */       lParent = this.rootItem;
/* 1101 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1102 */         System.out.println("ERROR: Parent not found in update of " + item);
/*      */       }
/*      */     } 
/* 1105 */     if (SHOW_ACTIVITY) System.out.println("Updated item for " + item);
/*      */     
/* 1107 */     SingleTreeListItem itli = this.inventoryTreeListItems.get(Long.valueOf(item.getId()));
/* 1108 */     itli.update();
/*      */   }
/*      */ 
/*      */   
/*      */   void destroy() {
/* 1113 */     this.inventoryWindow.removeItemListener(this);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private long getDroppedOnTargetId(int xMouse, int yMouse) {
/* 1119 */     WTreeListNode<InventoryTreeListItem> rawTargetNode = this.itemList.getNodeAt(xMouse, yMouse);
/*      */ 
/*      */     
/* 1122 */     WTreeListNode<InventoryTreeListItem> targetNode = (rawTargetNode != null) ? rawTargetNode : this.itemList.getNode(this.rootItem);
/*      */     
/* 1124 */     InventoryTreeListItem targetItem = (InventoryTreeListItem)targetNode.item;
/*      */     
/* 1126 */     return targetItem.getDropTarget();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InventoryMetaItem getItemWithName(String nameToFind, int itemNumber) {
/* 1137 */     InventoryMetaItem root = this.rootItem.item;
/*      */     
/* 1139 */     int itemToFindSize = 0;
/*      */     
/* 1141 */     for (int i = 0; i < root.getChildren().size(); i++) {
/*      */       
/* 1143 */       InventoryMetaItem item = root.getChildren().get(i);
/*      */       
/* 1145 */       if (item != null) {
/*      */         
/* 1147 */         if (item.getBaseName().equalsIgnoreCase(nameToFind)) {
/*      */           
/* 1149 */           if (itemToFindSize == itemNumber)
/*      */           {
/* 1151 */             return item;
/*      */           }
/* 1153 */           itemToFindSize++;
/*      */         } 
/*      */         
/* 1156 */         if (!item.getChildren().isEmpty()) {
/*      */           
/* 1158 */           InventoryMetaItem childItem = getFirstItemWithNameFromChildren(item.getChildren(), nameToFind, itemNumber);
/*      */           
/* 1160 */           if (childItem != null)
/*      */           {
/* 1162 */             return childItem;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1168 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private InventoryMetaItem getFirstItemWithNameFromChildren(List<InventoryMetaItem> children, String nameToFind, int itemNumber) {
/* 1173 */     int itemToFindSize = 0;
/*      */     
/* 1175 */     for (int j = 0; j < children.size(); j++) {
/*      */       
/* 1177 */       InventoryMetaItem child = children.get(j);
/* 1178 */       if (child != null) {
/*      */         
/* 1180 */         if (child.getBaseName().equalsIgnoreCase(nameToFind)) {
/*      */           
/* 1182 */           if (itemToFindSize == itemNumber)
/*      */           {
/* 1184 */             return child;
/*      */           }
/* 1186 */           itemToFindSize++;
/*      */         }
/* 1188 */         else if (child.getDisplayName().equalsIgnoreCase(nameToFind)) {
/*      */           
/* 1190 */           if (itemToFindSize == itemNumber)
/*      */           {
/* 1192 */             return child;
/*      */           }
/* 1194 */           itemToFindSize++;
/*      */         } 
/*      */         
/* 1197 */         if (!child.getChildren().isEmpty()) {
/*      */           
/* 1199 */           InventoryMetaItem item = getFirstItemWithNameFromChildren(child.getChildren(), nameToFind, itemToFindSize);
/* 1200 */           if (item != null)
/*      */           {
/* 1202 */             return item;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1208 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void itemDropped(int xMouse, int yMouse, DraggableComponent draggedObject) {
/* 1215 */     if (draggedObject instanceof PaperDollItem) {
/*      */       
/* 1217 */       PaperDollItem p = (PaperDollItem)draggedObject;
/* 1218 */       long l = getDroppedOnTargetId(xMouse, yMouse);
/* 1219 */       hud.world.getServerConnection().sendMoveSomeItems(l, new long[] { p
/* 1220 */             .getItem().getId() });
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1225 */     if (draggedObject instanceof InventoryContainerWindow.InventoryContainerItem) {
/*      */       
/* 1227 */       InventoryContainerWindow.InventoryContainerItem item = (InventoryContainerWindow.InventoryContainerItem)draggedObject;
/* 1228 */       long l = getDroppedOnTargetId(xMouse, yMouse);
/*      */       
/* 1230 */       hud.world.getServerConnection().sendMoveSomeItems(l, item.getSelectedCommandTargets());
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1235 */     if (!(draggedObject instanceof InventoryTreeListItem)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1240 */     InventoryTreeListItem draggedItem = (InventoryTreeListItem)draggedObject;
/*      */ 
/*      */     
/* 1243 */     WTreeListNode<InventoryTreeListItem> rawTargetNode = this.itemList.getNodeAt(xMouse, yMouse);
/*      */ 
/*      */     
/* 1246 */     WTreeListNode<InventoryTreeListItem> targetNode = (rawTargetNode != null) ? rawTargetNode : this.itemList.getNode(this.rootItem);
/*      */     
/* 1248 */     InventoryTreeListItem targetItem = (InventoryTreeListItem)targetNode.item;
/* 1249 */     long targetId = targetItem.getDropTarget();
/*      */     
/* 1251 */     List<WTreeListNode<InventoryTreeListItem>> selectedLocals = new ArrayList<>();
/* 1252 */     boolean selectedRemotes = true;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1257 */     if (!targetItem.isContainer && draggedItem.getOwner() == this && draggedItem != targetItem) {
/*      */ 
/*      */       
/* 1260 */       WTreeListNode<InventoryTreeListItem> targetParentNode = targetNode.getParent();
/* 1261 */       long targetParentId = targetItem.item.getParentId();
/*      */       
/* 1263 */       List<WTreeListNode<InventoryTreeListItem>> nearLocals = new ArrayList<>();
/*      */       
/* 1265 */       selectedRemotes = false;
/*      */ 
/*      */       
/* 1268 */       for (InventoryTreeListItem selectedItem : this.itemList.getSelections()) {
/*      */ 
/*      */         
/* 1271 */         WTreeListNode<InventoryTreeListItem> selectedNode = this.itemList.getNode(selectedItem);
/*      */ 
/*      */ 
/*      */         
/* 1275 */         if (selectedItem.item.getParentId() == targetParentId) {
/*      */ 
/*      */           
/* 1278 */           selectedNode.setSelected(false);
/*      */           
/* 1280 */           selectedLocals.add(selectedNode);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1286 */           if (selectedNode.getParent() == targetParentNode)
/*      */           {
/*      */             
/* 1289 */             nearLocals.add(selectedNode);
/*      */           }
/*      */           
/*      */           continue;
/*      */         } 
/*      */         
/* 1295 */         selectedRemotes = true;
/*      */       } 
/*      */ 
/*      */       
/* 1299 */       if (!nearLocals.isEmpty())
/*      */       {
/* 1301 */         this.itemList.insertBefore(nearLocals, targetNode, yMouse);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1306 */     if (selectedRemotes)
/*      */     {
/* 1308 */       if (Options.shiftDragEnabled.value() && hud.isShiftDown()) {
/*      */         
/* 1310 */         showItemCountRequest(this, draggedItem, targetId);
/*      */       }
/*      */       else {
/*      */         
/* 1314 */         handleDrop(targetId, draggedItem.getOwner().getSelectedCommandTargets());
/*      */       } 
/*      */     }
/*      */     
/* 1318 */     for (WTreeListNode<InventoryTreeListItem> selectedNode : selectedLocals)
/*      */     {
/* 1320 */       selectedNode.setSelected(true);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void showItemCountRequest(final InventoryListComponent destination, final InventoryTreeListItem rawDraggedItem, final long targetId) {
/* 1337 */     int defCount = Options.shiftDragDefault.value();
/*      */     
/* 1339 */     String bml = String.format("<varray rescale='true'><text type='bold' text='Number of items to drop' /><input id='answer' maxchars='3' text='%d' /><harray><button text='Okay' id='drop' /></harray></varray>", new Object[] { Integer.valueOf(defCount) });
/* 1340 */     BmlWindowComponent bmlWindow = new BmlWindowComponent("Moving items", hud.xmlParser.parseString(bml), new BmlWindowListener()
/*      */         {
/*      */ 
/*      */           
/*      */           public void cancel(BmlWindowComponent window)
/*      */           {
/* 1346 */             WurmComponent.hud.removeDynamicComponent(window);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void submit(BmlWindowComponent window, String buttonName) {
/* 1352 */             WurmComponent.hud.removeDynamicComponent(window);
/* 1353 */             if ("drop".equals(buttonName)) {
/*      */               
/* 1355 */               Map<String, String> result = window.buildOutMap();
/* 1356 */               String countString = result.get("answer");
/* 1357 */               if (countString != null && countString.length() > 0) {
/*      */                 
/*      */                 try {
/*      */                   
/* 1361 */                   int realCount = Integer.parseInt(countString);
/* 1362 */                   destination.itemDroppedAmount(rawDraggedItem, targetId, realCount);
/*      */                 }
/* 1364 */                 catch (NumberFormatException numberFormatException) {}
/*      */               }
/*      */             } 
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */     
/* 1372 */     bmlWindow.setInitialSize(200, 100, true);
/* 1373 */     bmlWindow.setColor(this.r, this.g, this.b);
/*      */     
/* 1375 */     hud.addDynamicComponent(bmlWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   void itemDroppedAmount(InventoryTreeListItem draggedItem, long targetId, int maxCount) {
/* 1380 */     long[] sourceItems = draggedItem.getOwner().getSelectedCommandTargets(maxCount);
/*      */     
/* 1382 */     if (sourceItems.length == 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1387 */     handleDrop(targetId, sourceItems);
/*      */   }
/*      */ 
/*      */   
/*      */   private void handleDrop(long targetId, long[] sourceItems) {
/* 1392 */     hud.world.getServerConnection().sendMoveSomeItems(targetId, sourceItems);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void itemDoubleClicked(InventoryMetaItem item) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addFakeInventoryItem(long parentId) {
/* 1406 */     SingleTreeListItem lParent = this.inventoryTreeListItems.get(Long.valueOf(parentId));
/* 1407 */     if (lParent == null) {
/*      */       
/* 1409 */       lParent = this.rootItem;
/* 1410 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1411 */         System.out.println("WARNING: Fake parent not found for " + parentId);
/*      */       }
/*      */     } 
/* 1414 */     if (lParent.fakeInventoryItem != null) {
/*      */       
/* 1416 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1417 */         System.out.println("WARNING: Fake already existed for " + lParent);
/*      */       }
/*      */     } else {
/*      */       
/* 1421 */       FakeInventoryTreeListItem itli = new FakeInventoryTreeListItem(parentId);
/* 1422 */       lParent.fakeInventoryItem = itli;
/* 1423 */       this.itemList.addTreeListItem(itli, lParent);
/* 1424 */       if (SHOW_ACTIVITY) System.out.println("Added fake to " + lParent);
/*      */ 
/*      */ 
/*      */       
/* 1428 */       if (Options.loadInventoryStartup.value() && !lParent.isBodyPart && this.preload)
/*      */       {
/* 1430 */         itli.isBeingRenderered();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void removeFakeInventoryItem(long parentId) {
/* 1438 */     SingleTreeListItem lParent = this.inventoryTreeListItems.get(Long.valueOf(parentId));
/* 1439 */     if (lParent == null) {
/*      */       
/* 1441 */       lParent = this.rootItem;
/* 1442 */       if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1443 */         System.out.println("WARNING: Fake parent not found for " + parentId);
/*      */       }
/*      */     } 
/* 1446 */     if (lParent.fakeInventoryItem == null) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1451 */       if (lParent != this.rootItem)
/*      */       {
/* 1453 */         if (SHOW_ACTIVITY || Options.logExtraErrors.value()) {
/* 1454 */           System.out.println("WARNING: Fake did not exist for " + lParent);
/*      */         }
/*      */       }
/*      */     } else {
/*      */       
/* 1459 */       FakeInventoryTreeListItem itli = lParent.fakeInventoryItem;
/* 1460 */       lParent.fakeInventoryItem = null;
/* 1461 */       this.itemList.removeTreeListItem(itli);
/* 1462 */       if (SHOW_ACTIVITY) System.out.println("Removed fake from " + lParent);
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   public final long[] getSelectedCommandTargets() {
/* 1468 */     return getSelectedCommandTargets(0);
/*      */   }
/*      */ 
/*      */   
/*      */   public final long[] getSelectedCommandTargets(int maxPerStack) {
/* 1473 */     List<InventoryTreeListItem> list = this.itemList.getSelections();
/*      */     
/* 1475 */     int count = 0;
/* 1476 */     for (InventoryTreeListItem item : list) {
/*      */       
/* 1478 */       int num = item.getCommandTargetCount();
/* 1479 */       if (maxPerStack > 0 && num > maxPerStack) {
/* 1480 */         num = maxPerStack;
/*      */       }
/* 1482 */       count += num;
/*      */     } 
/*      */     
/* 1485 */     long[] result = new long[count];
/*      */     
/* 1487 */     int pos = 0;
/* 1488 */     for (InventoryTreeListItem item : list) {
/*      */       
/* 1490 */       long[] ids = item.getCommandTargetIds();
/* 1491 */       int num = ids.length;
/* 1492 */       if (maxPerStack > 0 && num > maxPerStack) {
/* 1493 */         num = maxPerStack;
/*      */       }
/* 1495 */       System.arraycopy(ids, 0, result, pos, num);
/* 1496 */       pos += num;
/*      */     } 
/*      */     
/* 1499 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 1505 */     WTreeListNode<InventoryTreeListItem> line = this.itemList.getNodeAt(xMouse, yMouse);
/* 1506 */     if (line == null)
/*      */     {
/* 1508 */       return null;
/*      */     }
/*      */ 
/*      */     
/* 1512 */     if (line.isSelected())
/*      */     {
/* 1514 */       return getSelectedCommandTargets();
/*      */     }
/*      */ 
/*      */     
/* 1518 */     return ((InventoryTreeListItem)line.item).getCommandTargetIds();
/*      */   }
/*      */ 
/*      */   
/*      */   public final InventoryMetaItem getItemAt(int xMouse, int yMouse) {
/* 1523 */     WTreeListNode<InventoryTreeListItem> line = this.itemList.getNodeAt(xMouse, yMouse);
/* 1524 */     if (line != null)
/*      */     {
/* 1526 */       return ((InventoryTreeListItem)line.item).item;
/*      */     }
/* 1528 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void colorItem(InventoryMetaItem item) {
/* 1533 */     if (item == null)
/* 1534 */       return;  InventoryTreeListItem itli = this.inventoryTreeListItems.get(Long.valueOf(item.getId()));
/* 1535 */     if (itli == null)
/* 1536 */       return;  itli.setCustomColor(0.0F, 1.0F, 0.0F);
/* 1537 */     itli.setCustomSecondaryColor(0.0F, 1.0F, 0.5F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void uncolorItem(InventoryMetaItem item) {
/* 1542 */     if (item == null)
/* 1543 */       return;  InventoryTreeListItem itli = this.inventoryTreeListItems.get(Long.valueOf(item.getId()));
/* 1544 */     if (itli == null)
/* 1545 */       return;  itli.unsetCustomColor();
/* 1546 */     itli.unsetCustomSecondaryColor();
/*      */     
/* 1548 */     itli.update();
/*      */   }
/*      */ 
/*      */   
/*      */   public InventoryTreeListItem getDraggableComponentAt(int xMouse, int yMouse) {
/* 1553 */     WTreeListNode<InventoryTreeListItem> line = this.itemList.getNodeAt(xMouse, yMouse);
/* 1554 */     if (line != null)
/*      */     {
/* 1556 */       return (InventoryTreeListItem)line.item;
/*      */     }
/*      */     
/* 1559 */     return null;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\InventoryListComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */