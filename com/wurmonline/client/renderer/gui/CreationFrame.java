/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.shared.constants.PlayerAction;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ public class CreationFrame
/*     */ {
/*     */   protected enum RemovedResult
/*     */   {
/*  22 */     NONE,
/*  23 */     ONE,
/*  24 */     ALL;
/*     */   }
/*     */   
/*     */   public enum ItemType
/*     */   {
/*  29 */     NONE,
/*  30 */     ITEM,
/*  31 */     FENCE,
/*  32 */     WALL,
/*  33 */     FLOOR_OR_ROOF,
/*  34 */     BRIDGEPART;
/*     */   }
/*     */   
/*  37 */   private final DecimalFormat decimalFormat = new DecimalFormat("##0.00");
/*  38 */   private final int maxCharacterToRender = 20; private final TextureButton frame; protected GroundCreationItem groundCreationItem;
/*     */   protected final List<InventoryMetaItem> itemList;
/*     */   private Texture itemTexture;
/*     */   private TextureButton removeButton;
/*     */   private TextureButton combineButton;
/*     */   
/*     */   public class GroundCreationItem { private CreationFrame.ItemType itemType;
/*     */     private String name;
/*     */     private String shortName;
/*     */     private final long id;
/*     */     private float quality;
/*     */     private float damage;
/*     */     private float weight;
/*     */     
/*     */     public GroundCreationItem(String name, long id, float quality, float damage, float weight, CreationFrame.ItemType itemType) {
/*  53 */       this.name = name;
/*  54 */       this.id = id;
/*  55 */       this.quality = quality;
/*  56 */       this.damage = damage;
/*  57 */       this.weight = weight;
/*  58 */       this.itemType = itemType;
/*     */       
/*  60 */       if (name.length() > 20) {
/*     */         
/*  62 */         this.shortName = name.substring(0, Math.min(name.length(), 20));
/*  63 */         this.shortName += "...";
/*     */       }
/*     */       else {
/*     */         
/*  67 */         this.shortName = name;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public long getId() {
/*  73 */       return this.id;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isUnFinished() {
/*  78 */       return (this.name.toLowerCase(Locale.ENGLISH).startsWith("unfinished") || this.name
/*  79 */         .toLowerCase(Locale.ENGLISH).startsWith("incomplete") || this.name
/*  80 */         .toLowerCase(Locale.ENGLISH).startsWith("planned"));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isItem() {
/*  85 */       if (isUnFinished())
/*     */       {
/*  87 */         if (this.itemType == CreationFrame.ItemType.ITEM)
/*     */         {
/*  89 */           return true;
/*     */         }
/*     */       }
/*     */       
/*  93 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isTool() {
/*  98 */       if (isUnFinished() || this.quality == -1.0F)
/*     */       {
/* 100 */         return false;
/*     */       }
/* 102 */       if (this.itemType == CreationFrame.ItemType.ITEM)
/*     */       {
/* 104 */         return true;
/*     */       }
/*     */       
/* 107 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isFence() {
/* 112 */       if (this.itemType == CreationFrame.ItemType.FENCE)
/*     */       {
/* 114 */         return true;
/*     */       }
/*     */       
/* 117 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isWall() {
/* 122 */       if (this.itemType == CreationFrame.ItemType.WALL)
/*     */       {
/* 124 */         return true;
/*     */       }
/*     */       
/* 127 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isFloorOrRoof() {
/* 132 */       if (this.itemType == CreationFrame.ItemType.FLOOR_OR_ROOF)
/*     */       {
/* 134 */         return true;
/*     */       }
/*     */       
/* 137 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isBridgePart() {
/* 142 */       if (this.itemType == CreationFrame.ItemType.BRIDGEPART)
/*     */       {
/* 144 */         return true;
/*     */       }
/*     */       
/* 147 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getName() {
/* 152 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getNameShort() {
/* 157 */       return this.shortName;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getQuality() {
/* 162 */       return this.quality;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getWeight() {
/* 167 */       return this.weight;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getDamage() {
/* 172 */       return this.damage;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setItemName(String name) {
/* 177 */       this.name = name;
/* 178 */       if (name.length() > 20) {
/*     */         
/* 180 */         this.shortName = name.substring(0, Math.min(name.length(), 20));
/* 181 */         this.shortName += "...";
/*     */       }
/*     */       else {
/*     */         
/* 185 */         this.shortName = name;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void setItemType(CreationFrame.ItemType itemType) {
/* 191 */       this.itemType = itemType;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setItemProperties(float quality, float weight, float damage) {
/* 196 */       this.quality = quality;
/* 197 */       this.weight = weight;
/* 198 */       this.damage = damage;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 209 */   private final int frameWidth = 44;
/* 210 */   private final int frameheight = 44;
/*     */ 
/*     */   
/*     */   private int x;
/*     */ 
/*     */   
/*     */   private int y;
/*     */ 
/*     */   
/*     */   private final Comparator<InventoryMetaItem> comp;
/*     */ 
/*     */   
/*     */   public CreationFrame(int xPosition, int yPosition, String hoverText) {
/* 223 */     this.comp = new Comparator<InventoryMetaItem>()
/*     */       {
/*     */         
/*     */         public int compare(InventoryMetaItem item1, InventoryMetaItem item2)
/*     */         {
/* 228 */           float r1 = item1.getWeight();
/* 229 */           float r2 = item2.getWeight();
/* 230 */           if (r1 > r2)
/* 231 */             return -1; 
/* 232 */           if (r1 < r2)
/* 233 */             return 1; 
/* 234 */           return 0; }
/*     */       };
/*     */     this.frame = new TextureButton("img.gui.paperdoll.frame", 44, 44, xPosition, yPosition, hoverText, 3, 21);
/*     */     this.removeButton = new TextureButton("img.gui.crafting.remove", 20, 20, xPosition + 45, yPosition - 3, "Remove", 3, 21);
/*     */     this.combineButton = new TextureButton("img.gui.crafting.combine", 20, 20, xPosition + 45, yPosition + 18, "Combine", 3, 21);
/*     */     this.itemList = new ArrayList<>(); } public void addItem(InventoryMetaItem item) {
/* 240 */     if (item != null)
/*     */     {
/* 242 */       this.itemList.add(item);
/*     */     }
/*     */     
/* 245 */     sortAfterWeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sortAfterWeight() {
/*     */     try {
/* 252 */       Collections.sort(this.itemList, this.comp);
/*     */     }
/* 254 */     catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RemovedResult removeItem(InventoryMetaItem item) {
/* 261 */     RemovedResult removeResult = RemovedResult.NONE;
/*     */     
/* 263 */     if (item != null) {
/*     */       
/* 265 */       boolean didRemove = this.itemList.remove(item);
/*     */       
/* 267 */       if (didRemove)
/*     */       {
/* 269 */         removeResult = RemovedResult.ONE;
/*     */       }
/*     */       
/* 272 */       if (this.itemList.isEmpty() && this.groundCreationItem == null) {
/*     */         
/* 274 */         clearTexture();
/* 275 */         if (didRemove)
/*     */         {
/* 277 */           removeResult = RemovedResult.ALL;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 282 */     return removeResult;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addGroundItem(String name, long id, float quality, float damage, float weight, ItemType itemType) {
/* 288 */     if (this.groundCreationItem != null)
/*     */     {
/*     */       
/* 291 */       if (this.groundCreationItem.getId() == id) {
/*     */         
/* 293 */         this.groundCreationItem.setItemName(name);
/* 294 */         this.groundCreationItem.setItemProperties(quality, weight, damage);
/* 295 */         this.groundCreationItem.setItemType(itemType);
/*     */         
/*     */         return;
/*     */       } 
/*     */     }
/* 300 */     this.groundCreationItem = new GroundCreationItem(name, id, quality, damage, weight, itemType);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearGroundItemIfId(long id) {
/* 306 */     if (this.groundCreationItem != null)
/*     */     {
/* 308 */       if (this.groundCreationItem.getId() == id) {
/*     */         
/* 310 */         clearGroundItem();
/* 311 */         clearTexture();
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearGroundItem() {
/* 318 */     this.groundCreationItem = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearItemList() {
/* 323 */     this.itemList.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearTexture() {
/* 328 */     this.itemTexture = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, int windowX, int windowY) {
/* 333 */     this.x = windowX;
/* 334 */     this.y = windowY;
/*     */     
/* 336 */     this.frame.loadTexture();
/* 337 */     this.frame.gameTick(windowX, windowY);
/* 338 */     this.frame.render(queue, false);
/*     */     
/* 340 */     this.removeButton.loadTexture();
/* 341 */     this.removeButton.gameTick(windowX, windowY);
/* 342 */     this.removeButton.render(queue, this.removeButton.getIsToggled());
/*     */     
/* 344 */     this.combineButton.loadTexture();
/* 345 */     this.combineButton.gameTick(windowX, windowY);
/* 346 */     this.combineButton.render(queue, this.combineButton.getIsToggled());
/*     */     
/* 348 */     if (this.itemTexture != null) {
/*     */       
/* 350 */       int x1 = this.x + this.frame.getLocalPositionX() + 3 + 5;
/* 351 */       int y1 = this.y + this.frame.getLocalPositionY() + 21 + 5;
/*     */       
/* 353 */       Renderer.texturedQuadAlphaBlend(queue, this.itemTexture, 1.0F, 1.0F, 1.0F, 1.0F, x1, y1, 32.0F, 32.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderText(Queue queue, TextFont text) {
/* 362 */     text.moveTo(this.x + this.frame.getLocalPositionX() + 3, this.y + this.frame.getLocalPositionY() + 21);
/*     */     
/* 364 */     int x1 = this.x + this.frame.getLocalPositionX() + 3 - 49;
/* 365 */     int y1 = this.y + this.frame.getLocalPositionY() + 21;
/*     */     
/* 367 */     if (this.groundCreationItem != null) {
/*     */       
/* 369 */       text.moveTo(x1, y1 + 57);
/* 370 */       text.paint(queue, this.groundCreationItem.getNameShort());
/*     */       
/* 372 */       text.moveTo(x1 + 54, y1 + 15);
/* 373 */       text.paint(queue, "1");
/*     */       
/* 375 */       if (this.groundCreationItem.getQuality() >= 0.0F) {
/*     */         
/* 377 */         text.moveTo(x1, y1 + 57 + text.getHeight());
/* 378 */         text.paint(queue, "QL: " + this.decimalFormat.format(this.groundCreationItem.getQuality()));
/*     */       } 
/*     */       
/* 381 */       if (this.groundCreationItem.getWeight() >= 0.0F) {
/*     */         
/* 383 */         text.moveTo(x1, y1 + 57 + text.getHeight() * 2);
/* 384 */         text.paint(queue, "Weight: " + this.decimalFormat.format(this.groundCreationItem.getWeight()));
/*     */       } 
/*     */       
/* 387 */       if (this.groundCreationItem.getDamage() >= 0.0F)
/*     */       {
/* 389 */         text.moveTo(x1, y1 + 57 + text.getHeight() * 3);
/* 390 */         text.paint(queue, "Damage: " + this.decimalFormat.format(this.groundCreationItem.getDamage()));
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 395 */       for (int i = 0; i < this.itemList.size(); i++) {
/*     */         
/* 397 */         InventoryMetaItem item = this.itemList.get(i);
/* 398 */         if (item != null) {
/*     */           
/* 400 */           text.moveTo(x1, y1 + 57);
/*     */           
/* 402 */           String itemName = item.getBaseName();
/* 403 */           if (item.getBaseName().length() > 20) {
/*     */             
/* 405 */             itemName = item.getBaseName().substring(0, Math.min(item.getBaseName().length(), 20));
/* 406 */             itemName = itemName + "...";
/*     */           } 
/* 408 */           text.paint(queue, itemName);
/*     */           
/* 410 */           text.moveTo(x1 + 54, y1 + 18);
/* 411 */           text.paint(queue, "" + this.itemList.size());
/*     */           
/* 413 */           if (item.getQuality() >= 0.0F) {
/*     */             
/* 415 */             text.moveTo(x1, y1 + 57 + text.getHeight());
/* 416 */             text.paint(queue, "QL: " + this.decimalFormat.format(item.getQuality()));
/*     */           } 
/*     */           
/* 419 */           if (item.getWeight() >= 0.0F) {
/*     */             
/* 421 */             text.moveTo(x1, y1 + 57 + text.getHeight() * 2);
/* 422 */             text.paint(queue, "Weight: " + this.decimalFormat.format(item.getWeight()));
/*     */           } 
/*     */           
/* 425 */           if (item.getDamage() >= 0.0F) {
/*     */             
/* 427 */             text.moveTo(x1, y1 + 57 + text.getHeight() * 3);
/* 428 */             text.paint(queue, "Damage: " + this.decimalFormat.format(item.getDamage()));
/*     */           } 
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkIfSlotHovered(int xMouse, int yMouse) {
/* 438 */     return this.frame.checkIfHovered(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 443 */     this.removeButton.pick(pickData, xMouse, yMouse);
/* 444 */     this.combineButton.pick(pickData, xMouse, yMouse);
/*     */     
/* 446 */     if (checkIfitemHovered(xMouse, yMouse))
/*     */     {
/* 448 */       pickItem(pickData);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkIfitemHovered(int xMouse, int yMouse) {
/* 454 */     if (!this.itemList.isEmpty() || this.groundCreationItem != null) {
/*     */       
/* 456 */       int x1 = this.x + this.frame.getLocalPositionX() + 3;
/* 457 */       int y1 = this.y + this.frame.getLocalPositionY() + 21;
/*     */       
/* 459 */       if (yMouse >= y1 && yMouse < y1 + 44 && xMouse >= x1 && xMouse < x1 + 44)
/*     */       {
/* 461 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 465 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void pickItem(PickData pickData) {
/* 470 */     pickData.reset();
/*     */     
/* 472 */     if (this.groundCreationItem != null) {
/*     */       
/* 474 */       pickData.addText(this.groundCreationItem.getName());
/*     */       
/* 476 */       if (this.groundCreationItem.getQuality() >= 0.0F)
/*     */       {
/* 478 */         pickData.addText("QL: " + this.groundCreationItem.getQuality());
/*     */       }
/*     */       
/* 481 */       if (this.groundCreationItem.getWeight() >= 0.0F)
/*     */       {
/* 483 */         pickData.addText("weight: " + this.groundCreationItem.getWeight());
/*     */       }
/*     */       
/* 486 */       if (this.groundCreationItem.getDamage() >= 0.0F)
/*     */       {
/* 488 */         pickData.addText("Damage: " + this.groundCreationItem.getDamage());
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 493 */       for (int i = 0; i < this.itemList.size(); i++) {
/*     */         
/* 495 */         InventoryMetaItem item = this.itemList.get(i);
/* 496 */         if (item != null) {
/*     */           
/* 498 */           pickData.addText(item.getDisplayName());
/*     */           
/* 500 */           if (item.getQuality() >= 0.0F)
/*     */           {
/* 502 */             pickData.addText("QL: " + item.getQuality());
/*     */           }
/*     */           
/* 505 */           if (item.getWeight() >= 0.0F)
/*     */           {
/* 507 */             pickData.addText("weight: " + item.getWeight());
/*     */           }
/*     */           
/* 510 */           if (item.getDamage() >= 0.0F)
/*     */           {
/* 512 */             pickData.addText("Damage: " + item.getDamage());
/*     */           }
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsTogglesOnButtons(boolean isToggled) {
/* 522 */     this.removeButton.setIsToggled(isToggled);
/* 523 */     this.combineButton.setIsToggled(isToggled);
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftPressed(int xMouse, int yMouse) {
/* 528 */     if (this.removeButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 530 */       this.removeButton.setIsToggled(true);
/*     */     }
/* 532 */     else if (this.combineButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 534 */       this.combineButton.setIsToggled(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftReleased(CreationWindow creationWindow, int xMouse, int yMouse) {
/* 540 */     if (this.removeButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 542 */       if (this.removeButton.getIsToggled()) {
/*     */         
/* 544 */         addToRemovedUsedItems(creationWindow, creationWindow.getActionInUse());
/*     */         
/* 546 */         if (this.groundCreationItem != null)
/*     */         {
/* 548 */           this.groundCreationItem = null;
/* 549 */           clearTexture();
/* 550 */           creationWindow.requestCreationList();
/*     */         }
/*     */         else
/*     */         {
/* 554 */           clearTexture();
/* 555 */           clearItemList();
/* 556 */           creationWindow.requestCreationList();
/*     */         }
/*     */       
/*     */       } 
/* 560 */     } else if (this.combineButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 562 */       if (this.combineButton.getIsToggled()) {
/*     */         
/* 564 */         long sourceId = getFirstItemId();
/* 565 */         long[] targetIds = new long[this.itemList.size()];
/* 566 */         for (int i = 0; i < this.itemList.size(); i++)
/*     */         {
/* 568 */           targetIds[i] = ((InventoryMetaItem)this.itemList.get(i)).getId();
/*     */         }
/*     */         
/* 571 */         creationWindow.sendCombineAction(sourceId, targetIds, this);
/*     */       } 
/*     */     } 
/*     */     
/* 575 */     this.removeButton.setIsToggled(false);
/* 576 */     this.combineButton.setIsToggled(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClicked(HeadsUpDisplay hud, final CreationWindow creationWindow, int xMouse, int yMouse) {
/* 581 */     String itemName = "";
/* 582 */     if (this.itemList.size() > 0) {
/*     */       
/* 584 */       InventoryMetaItem firstItem = this.itemList.get(0);
/* 585 */       itemName = firstItem.getDisplayName();
/*     */     }
/* 587 */     else if (this.groundCreationItem != null) {
/*     */       
/* 589 */       itemName = this.groundCreationItem.getName();
/*     */     } 
/*     */     
/* 592 */     WurmPopup popup = new WurmPopup("item", itemName, xMouse, yMouse);
/*     */     
/* 594 */     popup.addSeparator();
/* 595 */     if (!Options.hideMenuExamine.value()) {
/*     */       
/* 597 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Examine", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 602 */               if (CreationFrame.this.groundCreationItem != null) {
/*     */                 
/* 604 */                 hud.getWorld().getServerConnection().sendSingleAction(-1L, CreationFrame.this.groundCreationItem.getId(), PlayerAction.EXAMINE);
/*     */               }
/*     */               else {
/*     */                 
/* 608 */                 for (int i = 0; i < CreationFrame.this.itemList.size(); i++) {
/*     */                   
/* 610 */                   InventoryMetaItem item = CreationFrame.this.itemList.get(i);
/* 611 */                   hud.getWorld().getServerConnection().sendSingleAction(-1L, item.getId(), PlayerAction.EXAMINE);
/*     */                 } 
/*     */               } 
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 618 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Remove", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 623 */             CreationFrame.this.addToRemovedUsedItems(creationWindow, 1);
/*     */             
/* 625 */             if (CreationFrame.this.groundCreationItem != null) {
/*     */               
/* 627 */               CreationFrame.this.groundCreationItem = null;
/* 628 */               CreationFrame.this.clearTexture();
/* 629 */               creationWindow.requestCreationList();
/*     */             }
/* 631 */             else if (CreationFrame.this.itemList.size() > 0) {
/*     */               
/* 633 */               CreationFrame.this.itemList.remove(0);
/*     */               
/* 635 */               if (CreationFrame.this.itemList.isEmpty()) {
/*     */                 
/* 637 */                 CreationFrame.this.clearTexture();
/* 638 */                 creationWindow.requestCreationList();
/*     */               } 
/*     */             } 
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 645 */     if (this.itemList.size() > 1) {
/*     */       
/* 647 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Remove all", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 652 */               CreationFrame.this.addToRemovedUsedItems(creationWindow, creationWindow.getActionInUse());
/*     */               
/* 654 */               CreationFrame.this.clearTexture();
/* 655 */               CreationFrame.this.clearItemList();
/* 656 */               creationWindow.requestCreationList();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 661 */     if (this.itemList.size() == 1) {
/*     */       
/* 663 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Repair", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 668 */               hud.getWorld().getServerConnection().sendSingleAction(-1L, ((InventoryMetaItem)CreationFrame.this.itemList.get(0)).getId(), PlayerAction.REPAIR);
/*     */             }
/*     */           });
/*     */     }
/* 672 */     else if (this.groundCreationItem != null && this.groundCreationItem.isTool()) {
/*     */       
/* 674 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Repair", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 679 */               hud.getWorld().getServerConnection().sendSingleAction(-1L, CreationFrame.this.groundCreationItem.getId(), PlayerAction.REPAIR);
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */     
/* 685 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getFirstItemId() {
/* 690 */     if (this.groundCreationItem != null)
/*     */     {
/* 692 */       return this.groundCreationItem.getId();
/*     */     }
/*     */     
/* 695 */     for (int i = 0; i < this.itemList.size(); i++) {
/*     */       
/* 697 */       InventoryMetaItem item = this.itemList.get(i);
/* 698 */       if (item != null)
/*     */       {
/* 700 */         return item.getId();
/*     */       }
/*     */     } 
/*     */     
/* 704 */     return -1L;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getGroundItemId() {
/* 709 */     if (this.groundCreationItem != null)
/*     */     {
/* 711 */       return this.groundCreationItem.getId();
/*     */     }
/*     */     
/* 714 */     return -1L;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateGroundItem(float quality, float weight, float damage) {
/* 719 */     if (this.groundCreationItem != null)
/*     */     {
/* 721 */       this.groundCreationItem.setItemProperties(quality, weight, damage);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFirstItemName() {
/* 727 */     if (this.groundCreationItem != null)
/*     */     {
/* 729 */       return this.groundCreationItem.getName();
/*     */     }
/*     */     
/* 732 */     for (int i = 0; i < this.itemList.size(); i++) {
/*     */       
/* 734 */       InventoryMetaItem item = this.itemList.get(i);
/* 735 */       if (item != null)
/*     */       {
/* 737 */         return item.getBaseName();
/*     */       }
/*     */     } 
/*     */     
/* 741 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isItemUnfinished() {
/* 746 */     if (this.groundCreationItem != null)
/*     */     {
/* 748 */       return this.groundCreationItem.isUnFinished();
/*     */     }
/*     */     
/* 751 */     for (int i = 0; i < this.itemList.size(); i++) {
/*     */       
/* 753 */       InventoryMetaItem item = this.itemList.get(i);
/* 754 */       if (item != null)
/*     */       {
/* 756 */         return item.isUnfinished();
/*     */       }
/*     */     } 
/*     */     
/* 760 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFence() {
/* 765 */     if (this.groundCreationItem != null)
/*     */     {
/* 767 */       return this.groundCreationItem.isFence();
/*     */     }
/*     */     
/* 770 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWall() {
/* 775 */     if (this.groundCreationItem != null)
/*     */     {
/* 777 */       return this.groundCreationItem.isWall();
/*     */     }
/*     */     
/* 780 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFloorOrRoof() {
/* 785 */     if (this.groundCreationItem != null)
/*     */     {
/* 787 */       return this.groundCreationItem.isFloorOrRoof();
/*     */     }
/*     */     
/* 790 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBridgePart() {
/* 795 */     if (this.groundCreationItem != null)
/*     */     {
/* 797 */       return this.groundCreationItem.isBridgePart();
/*     */     }
/*     */     
/* 800 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStructure() {
/* 809 */     if (isFence())
/*     */     {
/* 811 */       return true;
/*     */     }
/* 813 */     if (isWall())
/*     */     {
/* 815 */       return true;
/*     */     }
/* 817 */     if (isFloorOrRoof())
/*     */     {
/* 819 */       return true;
/*     */     }
/* 821 */     if (isBridgePart())
/*     */     {
/* 823 */       return true;
/*     */     }
/*     */     
/* 826 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTexture(short iconId) {
/* 832 */     this.itemTexture = InventoryListComponent.getIcon(Short.valueOf(iconId));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTexture(InventoryMetaItem item) {
/* 837 */     if (item != null)
/*     */     {
/* 839 */       this.itemTexture = InventoryListComponent.getIcon(Short.valueOf(item.getType()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean IsUseOnGroundOnly() {
/* 845 */     if (this.groundCreationItem != null)
/*     */     {
/* 847 */       return true;
/*     */     }
/*     */     
/* 850 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getIdAt(int position) {
/* 855 */     if (position >= 0)
/*     */     {
/* 857 */       if (this.itemList.size() > position)
/*     */       {
/* 859 */         return ((InventoryMetaItem)this.itemList.get(position)).getId();
/*     */       }
/*     */     }
/*     */     
/* 863 */     return -1L;
/*     */   }
/*     */ 
/*     */   
/*     */   public int itemSize() {
/* 868 */     if (this.groundCreationItem != null)
/*     */     {
/* 870 */       return 1;
/*     */     }
/*     */     
/* 873 */     return this.itemList.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 878 */     return this.itemTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addToRemovedUsedItems(CreationWindow creationWindow, int howManyActions) {
/* 888 */     if (creationWindow.getActionInUse() > 0) {
/*     */       
/* 890 */       if (this.groundCreationItem != null) {
/*     */         
/* 892 */         Long id = Long.valueOf(this.groundCreationItem.getId());
/* 893 */         creationWindow.removedUsedItems.add(id);
/*     */       } 
/*     */       
/* 896 */       for (int i = 0; i < this.itemList.size(); i++) {
/*     */         
/* 898 */         if (i >= howManyActions) {
/*     */           break;
/*     */         }
/*     */ 
/*     */         
/* 903 */         InventoryMetaItem item = this.itemList.get(i);
/* 904 */         if (item != null) {
/*     */           
/* 906 */           Long id = Long.valueOf(item.getId());
/*     */           
/* 908 */           if (!creationWindow.removedUsedItems.contains(id))
/*     */           {
/* 910 */             creationWindow.removedUsedItems.add(id);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CreationFrame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */