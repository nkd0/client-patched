/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.game.SkillLogicSet;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*      */ import java.util.Arrays;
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
/*      */ public class PaperDollInventory
/*      */   extends WWindow
/*      */   implements InventoryMetaListener
/*      */ {
/*      */   private final WurmBorderPanel mainPanel;
/*   31 */   private final Map<Long, PaperDollSlot> frameList = new HashMap<>();
/*      */   
/*      */   private ResourceTexture background;
/*      */   private ResourceTexture frame;
/*   35 */   private final int frameSize = 44;
/*      */   
/*      */   private ResourceTexture playerBackground;
/*      */   
/*      */   private ResourceTexture wound;
/*      */   
/*      */   private ResourceTexture emptyFrameSheet;
/*      */   
/*      */   private ResourceTexture woundPropertiesIcon;
/*      */   private ResourceTexture bodyWound1;
/*      */   private ResourceTexture bodyWound2;
/*      */   private ResourceTexture bodyWound3;
/*      */   private ResourceTexture bodyWound4;
/*      */   private ResourceTexture bodyWound5;
/*      */   private ResourceTexture bodyWound6;
/*      */   private ResourceTexture bodyWound7;
/*      */   private ResourceTexture bodyWound8;
/*      */   private ResourceTexture bodyWound9;
/*      */   private ResourceTexture bodyWound10;
/*   54 */   private byte lastPressedEquipmentSlot = -1;
/*   55 */   private byte lastPressedWoundSlot = -1;
/*      */   
/*      */   private final PlayerBodyRenderable playerBody;
/*      */   
/*      */   private List<EquipementSlots> slotList;
/*      */   
/*      */   private ResourceTexture equippedWeightTexture;
/*      */   
/*      */   private PaperDollSlot equippedWeightItem;
/*   64 */   private final int equippedWeightOffsetX = 7;
/*   65 */   private final int equippedWeightOffsetY = 23;
/*      */   
/*      */   private InventoryMetaItem inventoryItem;
/*      */   
/*      */   private ResourceTexture bodyTexture;
/*      */   private PaperDollSlot bodyItem;
/*   71 */   private final int bodyOffsetX = 7;
/*   72 */   private final int bodyOffsetY = 412;
/*      */   
/*      */   private ResourceTexture handTexture;
/*      */   
/*      */   private PaperDollSlot workingHandItem;
/*   77 */   private final int workinghandOffsetX = 282;
/*   78 */   private final int workinghandOffsetY = 418;
/*      */   
/*      */   private boolean leftClickedAtPlayerButton = false;
/*      */   
/*      */   private ResourceTexture showPlayerButton;
/*   83 */   private final int showPlayerButtondwidht = 36;
/*   84 */   private final int showPlayerButtonHeight = 71;
/*      */ 
/*      */   
/*      */   private boolean showPlayer = false;
/*      */   
/*   89 */   private final int playerX = 59;
/*   90 */   private final int playerY = 89;
/*   91 */   private final int playerWidth = 205;
/*   92 */   private final int playerHeight = 308;
/*      */   
/*      */   private boolean leftClickedAtPlayer = false;
/*      */   
/*      */   private float rotation;
/*      */   
/*      */   private int lastMX;
/*      */   private static final float ICON_SHEET_WIDHT = 512.0F;
/*      */   private static final float ICON_SHEET_HEIGHT = 256.0F;
/*  101 */   private int bodypartCount = 0;
/*      */   private final int maxBodyparts;
/*      */   
/*      */   private enum EquipementSlots
/*      */   {
/*  106 */     EQUIPMENT_SLOT_LEFT_HAND((byte)0, 272, 320, 0, 0, 16, 16, 2, 1),
/*  107 */     EQUIPMENT_SLOT_RIGHT_HAND((byte)1, 10, 320, 81, 232, 16, 16, 1, 1),
/*  108 */     EQUIPMENT_SLOT_ARMOR_HEAD((byte)2, 140, 28, 141, 79, 39, 45, 12, 0),
/*  109 */     EQUIPMENT_SLOT_ARMOR_TORSO((byte)3, 10, 128, 129, 124, 57, 98, 5, 0),
/*  110 */     EQUIPMENT_SLOT_ARMOR_LEGS((byte)4, 140, 416, 122, 222, 70, 126, 2, 0),
/*  111 */     EQUIPMENT_SLOT_ARMOR_LEFT_ARM((byte)5, 272, 176, 186, 129, 28, 93, 3, 0),
/*  112 */     EQUIPMENT_SLOT_ARMOR_RIGHT_ARM((byte)6, 10, 176, 106, 128, 23, 94, 4, 0),
/*  113 */     EQUIPMENT_SLOT_ARMOR_LEFT_HAND((byte)7, 272, 272, 201, 222, 23, 40, 8, 0),
/*  114 */     EQUIPMENT_SLOT_ARMOR_RIGHT_HAND((byte)8, 10, 272, 104, 222, 16, 39, 7, 0),
/*  115 */     EQUIPMENT_SLOT_ARMOR_LEFT_FOOT((byte)9, 236, 416, 161, 348, 24, 28, 0, 1),
/*  116 */     EQUIPMENT_SLOT_ARMOR_RIGHT_FOOT((byte)10, 44, 416, 131, 348, 30, 25, 15, 0),
/*  117 */     EQUIPMENT_SLOT_SHIELD((byte)11, 272, 224, 200, 290, 16, 16, 13, 0),
/*      */ 
/*      */     
/*  120 */     EQUIPMENT_SLOT_CAPE((byte)14, 44, 28, 200, 310, 16, 16, 3, 1),
/*  121 */     EQUIPMENT_SLOT_TABARD((byte)15, 10, 224, 200, 330, 16, 16, 6, 0),
/*  122 */     EQUIPMENT_SLOT_RIGHT_RING((byte)16, 10, 368, 200, 350, 16, 16, 9, 0),
/*  123 */     EQUIPMENT_SLOT_LEFT_RING((byte)17, 272, 368, 200, 370, 16, 16, 9, 0),
/*  124 */     EQUIPMENT_LEFT_SHOULDER((byte)18, 272, 80, 188, 356, 16, 16, 5, 1),
/*  125 */     EQUIPMENT_RIGHT_SHOULDER((byte)19, 10, 80, 200, 350, 16, 16, 4, 1),
/*      */     
/*  127 */     EQUIPMENT_SLOT_BACK((byte)20, 92, 28, 200, 390, 16, 16, 14, 0),
/*  128 */     EQUIPMENT_SLOT_NECK((byte)21, 236, 28, 200, 410, 16, 16, 10, 0),
/*  129 */     EQUIPMENT_SLOT_BELT((byte)22, 92, 416, 200, 430, 16, 16, 0, 0),
/*  130 */     EQUIPMENT_SLOT_QUIVER((byte)23, 188, 416, 200, 450, 16, 16, 1, 0),
/*  131 */     EQUIPMENT_SLOT_FACE((byte)25, 188, 28, 202, 79, 32, 41, 11, 0);
/*      */     
/*      */     private final byte id;
/*      */     
/*      */     private final int xPosition;
/*      */     
/*      */     private final int yPosition;
/*      */     
/*      */     private final int woundXPosition;
/*      */     private final int woundYPosition;
/*      */     private final int woundHeight;
/*      */     private final int woundWidht;
/*      */     private final float textureCoordinateX;
/*      */     private final float textureCoordinateY;
/*      */     private final float textureCoordinateX2;
/*      */     private final float textureCoordinateY2;
/*      */     
/*      */     EquipementSlots(byte id, int xPosition, int yPosition, int woundXPosition, int woundYPosition, int woundWidht, int woundHeight, int numberOnTextureSheetX, int numberOnTextureSheetY) {
/*  149 */       this.id = id;
/*  150 */       this.xPosition = xPosition;
/*  151 */       this.yPosition = yPosition;
/*  152 */       this.woundXPosition = woundXPosition + 3;
/*  153 */       this.woundYPosition = woundYPosition + 21;
/*  154 */       this.woundWidht = woundWidht;
/*  155 */       this.woundHeight = woundHeight;
/*      */       
/*  157 */       this.textureCoordinateX = numberOnTextureSheetX * 32.0F / 512.0F;
/*  158 */       this.textureCoordinateY = numberOnTextureSheetY * 32.0F / 256.0F;
/*  159 */       this.textureCoordinateX2 = (numberOnTextureSheetX + 1) * 32.0F / 512.0F;
/*  160 */       this.textureCoordinateY2 = (numberOnTextureSheetY + 1) * 32.0F / 256.0F;
/*      */     }
/*      */ 
/*      */     
/*      */     byte getId() {
/*  165 */       return this.id;
/*      */     }
/*      */ 
/*      */     
/*      */     int getXPosition() {
/*  170 */       return this.xPosition;
/*      */     }
/*      */ 
/*      */     
/*      */     int getYPosition() {
/*  175 */       return this.yPosition;
/*      */     }
/*      */ 
/*      */     
/*      */     int getWoundXPosition() {
/*  180 */       return this.woundXPosition;
/*      */     }
/*      */ 
/*      */     
/*      */     int getWoundYPosition() {
/*  185 */       return this.woundYPosition;
/*      */     }
/*      */ 
/*      */     
/*      */     int getWoundWidht() {
/*  190 */       return this.woundWidht;
/*      */     }
/*      */ 
/*      */     
/*      */     int getWoundHeight() {
/*  195 */       return this.woundHeight;
/*      */     }
/*      */ 
/*      */     
/*      */     float getTextureCoordinateX() {
/*  200 */       return this.textureCoordinateX;
/*      */     }
/*      */ 
/*      */     
/*      */     float getTextureCoordinateY() {
/*  205 */       return this.textureCoordinateY;
/*      */     }
/*      */ 
/*      */     
/*      */     float getTextureCoordinateX2() {
/*  210 */       return this.textureCoordinateX2;
/*      */     }
/*      */ 
/*      */     
/*      */     float getTextureCoordinateY2() {
/*  215 */       return this.textureCoordinateY2;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   PaperDollInventory(PlayerBodyRenderable playerBody, InventoryMetaWindowView playerInventory) {
/*  221 */     super("Character");
/*      */     
/*  223 */     this.playerBody = playerBody;
/*      */     
/*  225 */     playerInventory.addItemListener(this);
/*      */     
/*  227 */     setTitle("Character");
/*  228 */     this.resizable = false;
/*      */     
/*  230 */     this.mainPanel = new WurmBorderPanel("Character");
/*  231 */     this.slotList = Arrays.asList(EquipementSlots.values());
/*      */ 
/*      */     
/*  234 */     this.maxBodyparts = this.slotList.size() + 1;
/*      */     
/*  236 */     setComponent(this.mainPanel);
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadTextures() {
/*  241 */     this.background = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.background");
/*  242 */     this.frame = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.frame");
/*  243 */     this.wound = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.wound");
/*  244 */     this.handTexture = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.handTexture");
/*  245 */     this.bodyTexture = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyTexture");
/*  246 */     this.equippedWeightTexture = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.weight_icon");
/*  247 */     this.showPlayerButton = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodySwitchButton");
/*      */     
/*  249 */     this.woundPropertiesIcon = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.woundDot");
/*  250 */     this.bodyWound1 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound1");
/*  251 */     this.bodyWound2 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound2");
/*  252 */     this.bodyWound3 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound3");
/*  253 */     this.bodyWound4 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound4");
/*  254 */     this.bodyWound5 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound5");
/*  255 */     this.bodyWound6 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound6");
/*  256 */     this.bodyWound7 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound7");
/*  257 */     this.bodyWound8 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound8");
/*  258 */     this.bodyWound9 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound9");
/*  259 */     this.bodyWound10 = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.bodyWound10");
/*      */     
/*  261 */     this.emptyFrameSheet = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.emptyFrameSheet");
/*  262 */     this.playerBackground = ResourceTextureLoader.getNearestTexture("img.gui.paperdoll.playerBackground");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addInventoryItem(InventoryMetaItem item) {
/*  268 */     if (item != null) {
/*      */       
/*  270 */       short typeBits = item.getTypeBits();
/*  271 */       if (ItemTypeUtilites.isBodypart(typeBits)) {
/*      */         
/*  273 */         addBodyPart(item);
/*  274 */         this.bodypartCount++;
/*      */         
/*  276 */         if (this.bodypartCount == this.maxBodyparts)
/*      */         {
/*  278 */           checkAvilibilityOnAllSlots();
/*  279 */           this.bodypartCount = 0;
/*      */         }
/*      */       
/*      */       }
/*  283 */       else if (ItemTypeUtilites.isWound(typeBits)) {
/*      */         
/*  285 */         addWound(item.getParentId(), item);
/*      */       }
/*      */       else {
/*      */         
/*  289 */         addItem(item.getParentId(), item);
/*  290 */         setAvailabilityOnSlotsWhenAddingItem(item);
/*  291 */         checkIfShouldSetActivity(item.getParentId());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkAvilibilityOnAllSlots() {
/*  298 */     PaperDollSlot slot = getFrameFromSlotnumber((byte)11);
/*  299 */     if (slot != null)
/*      */     {
/*  301 */       if (slot.getEquippedItem() != null)
/*      */       {
/*  303 */         setAvailabilityOnFrames((byte)0, false);
/*      */       }
/*      */     }
/*      */     
/*  307 */     slot = getFrameFromSlotnumber((byte)0);
/*  308 */     if (slot != null)
/*      */     {
/*  310 */       if (slot.getEquippedItem() != null) {
/*      */         
/*  312 */         setAvailabilityOnFrames((byte)11, false);
/*      */         
/*  314 */         InventoryMetaItem item = slot.getEquippedItem().getItem();
/*  315 */         if (ItemTypeUtilites.isTwoHanded(item.getTypeBits()))
/*      */         {
/*  317 */           setAvailabilityOnFrames((byte)1, false);
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*  322 */     slot = getFrameFromSlotnumber((byte)1);
/*  323 */     if (slot != null)
/*      */     {
/*  325 */       if (slot.getEquippedItem() != null) {
/*      */         
/*  327 */         InventoryMetaItem item = slot.getEquippedItem().getItem();
/*  328 */         if (ItemTypeUtilites.isTwoHanded(item.getTypeBits())) {
/*      */           
/*  330 */           setAvailabilityOnFrames((byte)11, false);
/*  331 */           setAvailabilityOnFrames((byte)0, false);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkIfShouldSetActivity(long parentId) {
/*  339 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  340 */     if (slot != null)
/*      */     {
/*  342 */       if (slot.getEquipmentSlot() == 20) {
/*      */         
/*  344 */         hud.getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.BACKPACK, true);
/*      */       }
/*  346 */       else if (slot.getEquipmentSlot() == 23) {
/*      */         
/*  348 */         hud.getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.QUIVER, true);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkIfShouldRemoveActivity(long parentId) {
/*  355 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  356 */     if (slot != null)
/*      */     {
/*  358 */       if (slot.getEquipmentSlot() == 20) {
/*      */         
/*  360 */         hud.getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.BACKPACK, false);
/*  361 */         hud.getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.BACKPACK, false);
/*      */       }
/*  363 */       else if (slot.getEquipmentSlot() == 23) {
/*      */         
/*  365 */         hud.getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.QUIVER, false);
/*  366 */         hud.getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.QUIVER, false);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void setAvailabilityOnSlotsWhenAddingItem(InventoryMetaItem item) {
/*  373 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(item.getParentId()));
/*  374 */     if (slot != null)
/*      */     {
/*  376 */       if (ItemTypeUtilites.isTwoHanded(item.getTypeBits())) {
/*      */         
/*  378 */         setAvailabilityOnFrames((byte)11, false);
/*      */         
/*  380 */         if (slot.getEquipmentSlot() == 0)
/*      */         {
/*  382 */           setAvailabilityOnFrames((byte)1, false);
/*      */         }
/*      */         else
/*      */         {
/*  386 */           setAvailabilityOnFrames((byte)0, false);
/*      */         }
/*      */       
/*  389 */       } else if (slot.getEquipmentSlot() == 11) {
/*      */         
/*  391 */         setAvailabilityOnFrames((byte)0, false);
/*      */       }
/*  393 */       else if (slot.getEquipmentSlot() == 0) {
/*      */         
/*  395 */         setAvailabilityOnFrames((byte)11, false);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void setAvailabilityOnSlotsWhenRemovingItem(InventoryMetaItem item) {
/*  402 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(item.getParentId()));
/*  403 */     if (slot != null)
/*      */     {
/*  405 */       if (ItemTypeUtilites.isTwoHanded(item.getTypeBits())) {
/*      */         
/*  407 */         setAvailabilityOnFrames((byte)11, true);
/*  408 */         setAvailabilityOnFrames((byte)1, true);
/*  409 */         setAvailabilityOnFrames((byte)0, true);
/*      */       }
/*  411 */       else if (slot.getEquipmentSlot() == 11) {
/*      */         
/*  413 */         setAvailabilityOnFrames((byte)0, true);
/*      */       }
/*  415 */       else if (slot.getEquipmentSlot() == 0) {
/*      */         
/*  417 */         setAvailabilityOnFrames((byte)11, true);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void addBodyPart(InventoryMetaItem item) {
/*  425 */     byte equipmentSlot = item.getAuxData();
/*      */     
/*  427 */     if (equipmentSlot >= 0)
/*      */     {
/*  429 */       if (equipmentSlot == 24) {
/*      */         
/*  431 */         this.bodyItem = new PaperDollSlot((byte)-1, item, this.bodyTexture, null, 0.0F, 0.0F, 0.0F, 0.0F, 7, 412, 34, 58, null, null, 0, 0);
/*      */         
/*  433 */         this.equippedWeightItem = new PaperDollSlot((byte)-1, item, this.equippedWeightTexture, null, 0.0F, 0.0F, 0.0F, 0.0F, 7, 23, 34, 58, null, null, 0, 0);
/*      */       
/*      */       }
/*  436 */       else if (equipmentSlot == 8) {
/*      */         
/*  438 */         addFrameItem(item.getId(), equipmentSlot, item);
/*  439 */         this.workingHandItem = new PaperDollSlot((byte)8, item, this.handTexture, null, 0.0F, 0.0F, 0.0F, 0.0F, 282, 418, 38, 50, null, null, 0, 0);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  444 */         addFrameItem(item.getId(), equipmentSlot, item);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void addFrameItem(long id, byte equipmentSlot, InventoryMetaItem item) {
/*  451 */     int xPos = getPositionX(equipmentSlot);
/*  452 */     int yPos = getPositionY(equipmentSlot);
/*      */     
/*  454 */     int woundWidth = 16;
/*  455 */     int woundHeight = 16;
/*      */     
/*  457 */     float texCoordX = 0.0F;
/*  458 */     float texCoordY = 0.0F;
/*  459 */     float texCoordX2 = 1.0F;
/*  460 */     float texCoordY2 = 1.0F;
/*      */     
/*  462 */     EquipementSlots eqSlot = getEquipementSlots(equipmentSlot);
/*  463 */     if (eqSlot != null) {
/*      */       
/*  465 */       woundWidth = eqSlot.getWoundWidht();
/*  466 */       woundHeight = eqSlot.getWoundHeight();
/*      */       
/*  468 */       texCoordX = eqSlot.getTextureCoordinateX();
/*  469 */       texCoordY = eqSlot.getTextureCoordinateY();
/*  470 */       texCoordX2 = eqSlot.getTextureCoordinateX2();
/*  471 */       texCoordY2 = eqSlot.getTextureCoordinateY2();
/*      */     } 
/*      */     
/*  474 */     this.frameList.put(Long.valueOf(id), new PaperDollSlot(equipmentSlot, item, this.frame, this.emptyFrameSheet, texCoordX, texCoordY, texCoordX2, texCoordY2, xPos, yPos, 44, 44, 
/*  475 */           getwoundTexture(equipmentSlot), this.woundPropertiesIcon, woundWidth, woundHeight));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void addItem(long parentId, InventoryMetaItem item) {
/*  481 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  482 */     if (slot != null) {
/*      */       
/*  484 */       slot.setEquipedItem(new PaperDollItem(slot.getEquipmentSlot(), item, 32, 32));
/*      */     }
/*  486 */     else if (parentId == -1L) {
/*      */ 
/*      */       
/*  489 */       this.inventoryItem = item;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void addWound(long parentId, InventoryMetaItem item) {
/*  495 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  496 */     if (slot != null)
/*      */     {
/*  498 */       slot.addWound(new PaperDollItem(slot.getEquipmentSlot(), item, 16, 16));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private ResourceTexture getwoundTexture(byte id) {
/*  504 */     switch (id) {
/*      */       
/*      */       case 25:
/*  507 */         return this.bodyWound1;
/*      */       case 2:
/*  509 */         return this.bodyWound2;
/*      */       case 3:
/*  511 */         return this.bodyWound3;
/*      */       case 4:
/*  513 */         return this.bodyWound4;
/*      */       case 5:
/*  515 */         return this.bodyWound5;
/*      */       case 6:
/*  517 */         return this.bodyWound6;
/*      */       case 7:
/*  519 */         return this.bodyWound7;
/*      */       case 8:
/*  521 */         return this.bodyWound8;
/*      */       case 9:
/*  523 */         return this.bodyWound9;
/*      */       case 10:
/*  525 */         return this.bodyWound10;
/*      */     } 
/*  527 */     return this.wound;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeInventoryItem(InventoryMetaItem item) {
/*  534 */     if (item != null) {
/*      */       
/*  536 */       short typeBits = item.getTypeBits();
/*  537 */       if (ItemTypeUtilites.isWound(typeBits)) {
/*      */         
/*  539 */         removeWound(item.getParentId(), item.getId());
/*      */       }
/*      */       else {
/*      */         
/*  543 */         removeItem(item.getParentId());
/*  544 */         setAvailabilityOnSlotsWhenRemovingItem(item);
/*  545 */         checkIfShouldRemoveActivity(item.getParentId());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void removeItem(long parentId) {
/*  552 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  553 */     if (slot != null)
/*      */     {
/*  555 */       slot.setEquipedItem(null);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void removeWound(long parentId, long woundId) {
/*  561 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(parentId));
/*  562 */     if (slot != null)
/*      */     {
/*  564 */       slot.removeWound(woundId);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateInventoryItem(InventoryMetaItem item) {
/*  571 */     if (item != null)
/*      */     {
/*  573 */       if (ItemTypeUtilites.isWound(item.getTypeBits())) {
/*      */         
/*  575 */         PaperDollSlot slot = this.frameList.get(Long.valueOf(item.getParentId()));
/*  576 */         if (slot != null)
/*      */         {
/*  578 */           slot.updateWounds();
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addFakeInventoryItem(long parentId) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeFakeInventoryItem(long parentId) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private PaperDollSlot getFrameAt(int xMouse, int yMouse) {
/*  599 */     byte slotNumber = getSlotNumberAt(xMouse, yMouse);
/*  600 */     long id = getFrameIdFromEquipmtnSlot(slotNumber);
/*  601 */     return this.frameList.get(Long.valueOf(id));
/*      */   }
/*      */ 
/*      */   
/*      */   private PaperDollSlot getWoundSlotAt(int xMouse, int yMouse) {
/*  606 */     byte slotNumber = getWoundButtonAt(xMouse, yMouse);
/*  607 */     long id = getFrameIdFromEquipmtnSlot(slotNumber);
/*  608 */     return this.frameList.get(Long.valueOf(id));
/*      */   }
/*      */ 
/*      */   
/*      */   private PaperDollSlot getFrameFromSlotnumber(byte slotNumber) {
/*  613 */     long id = getFrameIdFromEquipmtnSlot(slotNumber);
/*  614 */     return this.frameList.get(Long.valueOf(id));
/*      */   }
/*      */ 
/*      */   
/*      */   private void setAvailabilityOnFrames(byte slotNumber, boolean availability) {
/*  619 */     PaperDollSlot slot = getFrameFromSlotnumber(slotNumber);
/*      */     
/*  621 */     if (slot != null)
/*      */     {
/*  623 */       slot.setIsAvailable(availability);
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
/*      */   private PaperDollItem getItemAt(int xMouse, int yMouse) {
/*  636 */     PaperDollSlot slot = getFrameAt(xMouse, yMouse);
/*  637 */     if (slot != null)
/*      */     {
/*  639 */       return slot.getEquippedItemAt(xMouse, yMouse);
/*      */     }
/*      */     
/*  642 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public InventoryMetaItem getInventoryMetaItemAt(int xMouse, int yMouse) {
/*  647 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/*  648 */     if (item != null)
/*      */     {
/*  650 */       return item.getItem();
/*      */     }
/*      */     
/*  653 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public DraggableComponent getDraggableComponentAt(int xMouse, int yMouse) {
/*  658 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/*  659 */     if (item != null)
/*      */     {
/*  661 */       return item;
/*      */     }
/*      */     
/*  664 */     if (this.workingHandItem.checkIfHovered(xMouse, yMouse))
/*      */     {
/*  666 */       return this.workingHandItem;
/*      */     }
/*      */     
/*  669 */     if (this.bodyItem.checkIfHovered(xMouse, yMouse))
/*      */     {
/*  671 */       return this.bodyItem;
/*      */     }
/*      */     
/*  674 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private PaperDollItem getWoundAt(int xMouse, int yMouse) {
/*  679 */     long id = getFrameIdFromEquipmtnSlot(this.lastPressedWoundSlot);
/*  680 */     PaperDollSlot slot = this.frameList.get(Long.valueOf(id));
/*  681 */     if (slot != null)
/*      */     {
/*  683 */       if (slot.isWoundButtonOpen())
/*      */       {
/*  685 */         return slot.getWoundAt(xMouse, yMouse);
/*      */       }
/*      */     }
/*      */     
/*  689 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void gameTick() {
/*  695 */     super.gameTick();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderComponent(Queue queue, float alpha) {
/*  701 */     super.renderComponent(queue, alpha);
/*      */     
/*  703 */     renderBackground(queue);
/*      */     
/*  705 */     if (this.showPlayer) {
/*      */       float tr, tg, tb, ta;
/*  707 */       renderResourceTexture(queue, this.x + 59, this.y + 89, 206, 312, this.playerBackground, 1.0F, 1.0F, 1.0F, 1.0F);
/*      */       
/*  709 */       renderFrames(queue);
/*      */ 
/*      */       
/*  712 */       if (hasWound()) {
/*      */         
/*  714 */         tr = 1.0F;
/*  715 */         tg = 0.0F;
/*  716 */         tb = 0.0F;
/*  717 */         ta = 1.0F;
/*      */       }
/*  719 */       else if (this.leftClickedAtPlayerButton) {
/*      */         
/*  721 */         tr = tg = tb = 0.5F;
/*  722 */         ta = 1.0F;
/*      */       } else {
/*      */         
/*  725 */         tr = tg = tb = ta = 1.0F;
/*      */       } 
/*  727 */       renderResourceTexture(queue, this.x + 59, this.y + 89, 36, 71, this.showPlayerButton, tr, tg, tb, ta);
/*      */     } else {
/*      */       float tr, tg, tb, ta;
/*      */       
/*  731 */       renderFrames(queue);
/*  732 */       renderWounds(queue);
/*      */ 
/*      */       
/*  735 */       if (hasWound()) {
/*      */         
/*  737 */         tr = 1.0F;
/*  738 */         tg = 0.0F;
/*  739 */         tb = 0.0F;
/*  740 */         ta = 1.0F;
/*      */       }
/*  742 */       else if (this.leftClickedAtPlayerButton) {
/*      */         
/*  744 */         tr = tg = tb = 0.5F;
/*  745 */         ta = 1.0F;
/*      */       } else {
/*      */         
/*  748 */         tr = tg = tb = ta = 1.0F;
/*      */       } 
/*  750 */       renderResourceTexture(queue, this.x + 59, this.y + 89, 36, 71, this.showPlayerButton, tr, tg, tb, ta);
/*      */     } 
/*      */     
/*  753 */     if (this.showPlayer)
/*      */     {
/*  755 */       renderPapderDoll(queue);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderBackground(Queue queue) {
/*  761 */     renderResourceTexture(queue, this.x + 3, this.y + 21, 320, 450, this.background, 1.0F, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderFrames(Queue queue) {
/*  766 */     for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet()) {
/*      */       
/*  768 */       byte id = ((PaperDollSlot)item.getValue()).getEquipmentSlot();
/*      */       
/*  770 */       ((PaperDollSlot)item.getValue()).setPosition(getPositionX(id), getPositionY(id));
/*      */       
/*  772 */       boolean isActive = false;
/*  773 */       if (((PaperDollSlot)item.getValue()).getEquippedItem() != null)
/*      */       {
/*  775 */         isActive = isItemActive(((PaperDollSlot)item.getValue()).getEquippedItem().getItem());
/*      */       }
/*      */       
/*  778 */       ((PaperDollSlot)item.getValue()).render(queue, isActive, false);
/*      */     } 
/*      */     
/*  781 */     if (this.workingHandItem != null) {
/*      */       
/*  783 */       boolean isActive = isItemActive(this.workingHandItem.getItem());
/*  784 */       this.workingHandItem.setPosition(this.x + 282, this.y + 418);
/*  785 */       this.workingHandItem.render(queue, false, isActive);
/*      */     } 
/*      */     
/*  788 */     if (this.bodyItem != null) {
/*      */       
/*  790 */       boolean isActive = isItemActive(this.bodyItem.getItem());
/*  791 */       this.bodyItem.setPosition(this.x + 7, this.y + 412);
/*  792 */       this.bodyItem.render(queue, false, isActive);
/*      */     } 
/*      */     
/*  795 */     if (this.equippedWeightItem != null) {
/*      */       
/*  797 */       this.equippedWeightItem.setPosition(this.x + 7, this.y + 23);
/*  798 */       this.equippedWeightItem.render(queue, false, false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean isItemActive(InventoryMetaItem item) {
/*  804 */     if (hud.getSourceItem() != null)
/*      */     {
/*  806 */       if (item != null)
/*      */       {
/*  808 */         if (item == hud.getSourceItem())
/*      */         {
/*  810 */           return true;
/*      */         }
/*      */       }
/*      */     }
/*      */     
/*  815 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean hasWound() {
/*  820 */     for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet()) {
/*      */       
/*  822 */       if (((PaperDollSlot)item.getValue()).hasWounds()) {
/*  823 */         return true;
/*      */       }
/*      */     } 
/*  826 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderWounds(Queue queue) {
/*  832 */     for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet()) {
/*      */       
/*  834 */       byte id = ((PaperDollSlot)item.getValue()).getEquipmentSlot();
/*  835 */       ((PaperDollSlot)item.getValue()).setPosition(getWoundPositionX(id), getWoundPositionY(id));
/*  836 */       ((PaperDollSlot)item.getValue()).renderWounds(queue);
/*      */     } 
/*      */ 
/*      */     
/*  840 */     for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet()) {
/*      */       
/*  842 */       byte id = ((PaperDollSlot)item.getValue()).getEquipmentSlot();
/*  843 */       ((PaperDollSlot)item.getValue()).setPosition(getWoundPositionX(id), getWoundPositionY(id));
/*  844 */       ((PaperDollSlot)item.getValue()).renderWoundsOpen(queue);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private int getPositionX(byte slot) {
/*  850 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/*  852 */       if (eqslot.getId() == slot)
/*      */       {
/*  854 */         return this.x + eqslot.getXPosition();
/*      */       }
/*      */     } 
/*      */     
/*  858 */     return this.x;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private EquipementSlots getEquipementSlots(byte slot) {
/*  869 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/*  871 */       if (eqslot.getId() == slot)
/*      */       {
/*  873 */         return eqslot;
/*      */       }
/*      */     } 
/*      */     
/*  877 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private int getPositionY(byte slot) {
/*  882 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/*  884 */       if (eqslot.getId() == slot)
/*      */       {
/*  886 */         return this.y + eqslot.getYPosition();
/*      */       }
/*      */     } 
/*      */     
/*  890 */     return this.y;
/*      */   }
/*      */ 
/*      */   
/*      */   private int getWoundPositionX(byte slot) {
/*  895 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/*  897 */       if (eqslot.getId() == slot)
/*      */       {
/*  899 */         return this.x + eqslot.getWoundXPosition();
/*      */       }
/*      */     } 
/*      */     
/*  903 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   private int getWoundPositionY(byte slot) {
/*  908 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/*  910 */       if (eqslot.getId() == slot)
/*      */       {
/*  912 */         return this.y + eqslot.getWoundYPosition();
/*      */       }
/*      */     } 
/*      */     
/*  916 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderResourceTexture(Queue queue, int xPosition, int yPosition, int width1, int height1, ResourceTexture texture, float tr, float tg, float tb, float ta) {
/*  923 */     if (texture != null) {
/*  924 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)texture, tr, tg, tb, ta, xPosition, yPosition, width1, height1, 0.0F, 0.0F, 1.0F, 1.0F);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  931 */     PaperDollSlot slot = getWoundSlotAt(xMouse, yMouse);
/*  932 */     if (!this.showPlayer) {
/*      */       
/*  934 */       PaperDollItem paperDollItem = getWoundAt(xMouse, yMouse);
/*  935 */       if (paperDollItem != null) {
/*      */         
/*  937 */         pickData.reset();
/*  938 */         pickData.addText(paperDollItem.getItemName() + " (" + paperDollItem.getItem().getCustomName() + ")");
/*  939 */         pickData.addText("Damage: " + paperDollItem.getDamage());
/*      */         
/*      */         return;
/*      */       } 
/*  943 */       if (slot != null) {
/*      */         
/*  945 */         pickData.reset();
/*  946 */         if (slot.hasWounds()) {
/*      */           
/*  948 */           pickData.addText(slot.getItemName() + " wounds");
/*  949 */           pickData.addText("Damage: " + slot.getTotalWoundDamage());
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     } 
/*  955 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/*  956 */     if (item != null) {
/*      */       
/*  958 */       pickData.reset();
/*      */       
/*  960 */       pickData.addText(item.getItem().getDisplayName());
/*  961 */       pickData.addText("QL: " + item.getQl());
/*  962 */       pickData.addText("Damage: " + item.getDamage());
/*      */       
/*      */       return;
/*      */     } 
/*  966 */     slot = getFrameAt(xMouse, yMouse);
/*  967 */     if (slot != null) {
/*      */       
/*  969 */       pickData.reset();
/*      */       
/*  971 */       String nameWithCustom = slot.getItemName();
/*  972 */       if (!slot.getItem().getCustomName().isEmpty())
/*      */       {
/*  974 */         nameWithCustom = nameWithCustom + " (" + slot.getItem().getCustomName() + ")";
/*      */       }
/*      */       
/*  977 */       pickData.addText(nameWithCustom);
/*      */       
/*      */       return;
/*      */     } 
/*  981 */     if (isItemHovered(this.workingHandItem, xMouse, yMouse)) {
/*      */       
/*  983 */       pickData.reset();
/*  984 */       pickData.addText("hands");
/*      */       
/*      */       return;
/*      */     } 
/*  988 */     if (isItemHovered(this.bodyItem, xMouse, yMouse)) {
/*      */       
/*  990 */       pickData.reset();
/*  991 */       pickData.addText(this.bodyItem.getItemName());
/*      */       
/*      */       return;
/*      */     } 
/*  995 */     if (isItemHovered(this.equippedWeightItem, xMouse, yMouse)) {
/*      */       
/*  997 */       pickData.reset();
/*  998 */       pickData.addText("equipment weight: " + this.equippedWeightItem.getWeight());
/*      */       
/* 1000 */       if (this.inventoryItem != null) {
/*      */         
/* 1002 */         pickData.addText("inventory weight: " + this.inventoryItem.getWeight());
/* 1003 */         float totalWeight = this.equippedWeightItem.getWeight() + this.inventoryItem.getWeight();
/* 1004 */         pickData.addText("total weight: " + totalWeight);
/*      */       } 
/*      */ 
/*      */       
/* 1008 */       float bs = SkillLogicSet.getSkill("Body strength").getValue();
/* 1009 */       double bsFloor = Math.floor(bs);
/* 1010 */       pickData.addText("");
/* 1011 */       pickData.addText("100% speed limit: " + (bsFloor * 2.0D));
/* 1012 */       pickData.addText("75% speed limit: " + (bsFloor * 3.5D));
/* 1013 */       pickData.addText("25% speed limit: " + (bsFloor * 7.0D));
/* 1014 */       pickData.addText("max weight: " + (bs * 7.0F));
/*      */       
/*      */       return;
/*      */     } 
/* 1018 */     if (isHovered(xMouse, yMouse, 59, 89, 36, 71)) {
/*      */       
/* 1020 */       pickData.reset();
/*      */       
/* 1022 */       if (this.showPlayer) {
/*      */         
/* 1024 */         pickData.addText("show wounds");
/*      */       }
/*      */       else {
/*      */         
/* 1028 */         pickData.addText("show player");
/*      */       } 
/*      */       return;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 1038 */     this.lastMX = xMouse;
/*      */     
/* 1040 */     if (!this.showPlayer) {
/*      */       
/* 1042 */       PaperDollItem paperDollItem = getWoundAt(xMouse, yMouse);
/* 1043 */       if (paperDollItem != null) {
/*      */         
/* 1045 */         hud.popupRequested(xMouse, yMouse, paperDollItem.getItem().getDisplayName(), paperDollItem.getId());
/*      */         
/*      */         return;
/*      */       } 
/* 1049 */       PaperDollSlot slot = getWoundSlotAt(xMouse, yMouse);
/* 1050 */       if (slot != null) {
/*      */         
/* 1052 */         long[] ids = slot.getAllWoundsId();
/* 1053 */         if (ids != null) {
/*      */           
/* 1055 */           if (ids.length == 1) {
/*      */             
/* 1057 */             hud.popupRequested(xMouse, yMouse, slot.getItem().getDisplayName() + " wounds", ids[0]);
/*      */           }
/* 1059 */           else if (ids.length > 1) {
/*      */             
/* 1061 */             hud.popupRequested(xMouse, yMouse, slot.getItem().getDisplayName() + " wounds", ids[0], ids);
/*      */           } 
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1069 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/*      */     
/* 1071 */     if (item != null) {
/*      */       
/* 1073 */       hud.popupRequested(xMouse, yMouse, item.getItem().getDisplayName(), item.getId());
/*      */       
/*      */       return;
/*      */     } 
/* 1077 */     if (isItemHovered(this.workingHandItem, xMouse, yMouse)) {
/*      */       
/* 1079 */       hud.popupRequested(xMouse, yMouse, this.workingHandItem.getItem().getDisplayName(), this.workingHandItem.getItemId());
/*      */       
/*      */       return;
/*      */     } 
/* 1083 */     if (isItemHovered(this.bodyItem, xMouse, yMouse)) {
/*      */       
/* 1085 */       hud.popupRequested(xMouse, yMouse, this.bodyItem.getItem().getDisplayName(), this.bodyItem.getItemId());
/*      */       return;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private byte getSlotNumberAt(int xMouse, int yMouse) {
/* 1092 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/* 1094 */       float xpos = (this.x + eqslot.getXPosition());
/* 1095 */       float ypos = (this.y + eqslot.getYPosition());
/*      */       
/* 1097 */       if (xMouse >= xpos && xMouse <= xpos + 44.0F)
/*      */       {
/* 1099 */         if (yMouse >= ypos && yMouse <= ypos + 44.0F)
/*      */         {
/* 1101 */           return eqslot.getId();
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 1106 */     return -1;
/*      */   }
/*      */ 
/*      */   
/*      */   private byte getWoundButtonAt(int xMouse, int yMouse) {
/* 1111 */     for (EquipementSlots eqslot : this.slotList) {
/*      */       
/* 1113 */       float xpos = (this.x + eqslot.getWoundXPosition());
/* 1114 */       float ypos = (this.y + eqslot.getWoundYPosition());
/* 1115 */       float woundWidht = eqslot.getWoundWidht();
/* 1116 */       float woundHeight = eqslot.getWoundHeight();
/*      */       
/* 1118 */       if (xMouse >= xpos && xMouse <= xpos + woundWidht)
/*      */       {
/* 1120 */         if (yMouse >= ypos && yMouse <= ypos + woundHeight)
/*      */         {
/* 1122 */           return eqslot.getId();
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 1127 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void itemDropped(int xMouse, int yMouse, DraggableComponent draggedObject) {
/* 1133 */     byte slotNumber = getSlotNumberAt(xMouse, yMouse);
/* 1134 */     long id = getFrameIdFromEquipmtnSlot(slotNumber);
/*      */     
/* 1136 */     boolean isDropAutoEquip = false;
/*      */     
/* 1138 */     if (id == -1L)
/*      */     {
/*      */       
/* 1141 */       if (isHovered(xMouse, yMouse, 59, 89, 205, 308))
/*      */       {
/* 1143 */         isDropAutoEquip = true;
/*      */       }
/*      */     }
/*      */     
/* 1147 */     if (draggedObject instanceof InventoryListComponent.InventoryTreeListItem) {
/*      */       
/* 1149 */       InventoryListComponent.InventoryTreeListItem draggedItem = (InventoryListComponent.InventoryTreeListItem)draggedObject;
/* 1150 */       if (isDropAutoEquip)
/*      */       {
/* 1152 */         hud.world.getServerConnection().sendEquipSomeItems(draggedItem.getOwner().getSelectedCommandTargets());
/*      */       }
/*      */       else
/*      */       {
/* 1156 */         hud.world.getServerConnection().sendMoveSomeItems(id, draggedItem.getOwner().getSelectedCommandTargets());
/*      */       }
/*      */     
/* 1159 */     } else if (draggedObject instanceof PaperDollItem) {
/*      */       
/* 1161 */       PaperDollItem draggedItem = (PaperDollItem)draggedObject;
/* 1162 */       if (isDropAutoEquip)
/*      */       {
/* 1164 */         hud.world.getServerConnection().sendEquipSomeItems(getCommandTargetsFrom(draggedItem.getItem()));
/*      */       }
/*      */       else
/*      */       {
/* 1168 */         hud.world.getServerConnection().sendMoveSomeItems(id, getCommandTargetsFrom(draggedItem.getItem()));
/*      */       }
/*      */     
/* 1171 */     } else if (draggedObject instanceof InventoryContainerWindow.InventoryContainerItem) {
/*      */       
/* 1173 */       InventoryContainerWindow.InventoryContainerItem draggedItem = (InventoryContainerWindow.InventoryContainerItem)draggedObject;
/*      */       
/* 1175 */       if (isDropAutoEquip)
/*      */       {
/* 1177 */         hud.world.getServerConnection().sendEquipSomeItems(getCommandTargetsFrom(draggedItem.getItem()));
/*      */       }
/*      */       else
/*      */       {
/* 1181 */         hud.world.getServerConnection().sendMoveSomeItems(id, getCommandTargetsFrom(draggedItem.getItem()));
/*      */       }
/*      */     
/* 1184 */     } else if (draggedObject instanceof ToolBeltComponent.ToolBeltItem) {
/*      */       
/* 1186 */       ToolBeltComponent.ToolBeltItem draggedItem = (ToolBeltComponent.ToolBeltItem)draggedObject;
/*      */       
/* 1188 */       if (isDropAutoEquip) {
/*      */         
/* 1190 */         hud.world.getServerConnection().sendEquipSomeItems(getCommandTargetsFrom(draggedItem.getItem()));
/*      */       }
/*      */       else {
/*      */         
/* 1194 */         hud.world.getServerConnection().sendMoveSomeItems(id, getCommandTargetsFrom(draggedItem.getItem()));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void mouseDragged(int xMouse, int yMouse) {
/* 1202 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/* 1203 */     if (item != null) {
/*      */ 
/*      */       
/* 1206 */       if (item.getEquipmentSlot() == this.lastPressedEquipmentSlot)
/*      */       {
/* 1208 */         hud.startDrag(item);
/*      */       }
/*      */     }
/* 1211 */     else if (isItemHovered(this.workingHandItem, xMouse, yMouse)) {
/*      */       
/* 1213 */       if (this.workingHandItem.getEquipmentSlot() == this.lastPressedEquipmentSlot)
/*      */       {
/* 1215 */         hud.startDrag(this.workingHandItem);
/*      */       }
/*      */     }
/* 1218 */     else if (isItemHovered(this.bodyItem, xMouse, yMouse)) {
/*      */       
/* 1220 */       if (this.bodyItem.getEquipmentSlot() == this.lastPressedEquipmentSlot)
/*      */       {
/* 1222 */         hud.startDrag(this.bodyItem);
/*      */       }
/*      */     } 
/*      */     
/* 1226 */     updatePaperDollModelRotation(xMouse);
/*      */     
/* 1228 */     this.lastMX = xMouse;
/*      */     
/* 1230 */     super.mouseDragged(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */   
/*      */   public long[] getCommandTargetsFrom(InventoryMetaItem item) {
/* 1235 */     if (item != null)
/*      */     {
/* 1237 */       return new long[] { item
/* 1238 */           .getId() };
/*      */     }
/* 1240 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 1246 */     loadTextures();
/*      */     
/* 1248 */     byte equipmentSlot = getSlotNumberAt(xMouse, yMouse);
/* 1249 */     this.lastPressedEquipmentSlot = equipmentSlot;
/*      */ 
/*      */     
/* 1252 */     if (this.lastPressedEquipmentSlot == -1)
/*      */     {
/* 1254 */       if (isItemHovered(this.bodyItem, xMouse, yMouse)) {
/*      */         
/* 1256 */         this.lastPressedEquipmentSlot = this.bodyItem.getEquipmentSlot();
/*      */       }
/* 1258 */       else if (isItemHovered(this.workingHandItem, xMouse, yMouse)) {
/*      */         
/* 1260 */         this.lastPressedEquipmentSlot = this.workingHandItem.getEquipmentSlot();
/*      */       } 
/*      */     }
/*      */     
/* 1264 */     if (this.showPlayer)
/*      */     {
/* 1266 */       this.leftClickedAtPlayer = checkIfClickedAtPlayer(xMouse, yMouse);
/*      */     }
/*      */     
/* 1269 */     this.leftClickedAtPlayerButton = isHovered(xMouse, yMouse, 59, 89, 36, 71);
/*      */     
/* 1271 */     this.lastMX = xMouse;
/*      */     
/* 1273 */     super.leftPressed(xMouse, yMouse, clickCount);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkIfClickedAtPlayer(int xMouse, int yMouse) {
/* 1278 */     if (xMouse >= this.x + 59 && xMouse <= this.x + 59 + 205)
/*      */     {
/* 1280 */       if (yMouse >= this.y + 89 && yMouse <= this.y + 89 + 308)
/*      */       {
/* 1282 */         return true;
/*      */       }
/*      */     }
/*      */     
/* 1286 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void updatePaperDollModelRotation(int xMouse) {
/* 1291 */     if (this.leftClickedAtPlayer)
/*      */     {
/* 1293 */       if (xMouse >= this.x + 20 && xMouse <= this.x + this.width - 20)
/*      */       {
/* 1295 */         this.rotation += (xMouse - this.lastMX);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void leftReleased(int xMouse, int yMouse) {
/* 1304 */     boolean dontDoAnything = checkIfActivateWound(xMouse, yMouse);
/*      */ 
/*      */     
/* 1307 */     if (!dontDoAnything)
/*      */     {
/* 1309 */       dontDoAnything = checkIfToggleWoundList(xMouse, yMouse);
/*      */     }
/*      */ 
/*      */     
/* 1313 */     if (!dontDoAnything)
/*      */     {
/* 1315 */       dontDoAnything = checkIfActivateItem(xMouse, yMouse);
/*      */     }
/*      */     
/* 1318 */     if (!dontDoAnything)
/*      */     {
/* 1320 */       dontDoAnything = checkIfActivateSlots(xMouse, yMouse);
/*      */     }
/*      */     
/* 1323 */     if (this.leftClickedAtPlayerButton)
/*      */     {
/* 1325 */       if (isHovered(xMouse, yMouse, 59, 89, 36, 71))
/*      */       {
/* 1327 */         this.showPlayer = !this.showPlayer;
/*      */       }
/*      */     }
/*      */     
/* 1331 */     this.lastPressedEquipmentSlot = -1;
/* 1332 */     this.leftClickedAtPlayer = false;
/* 1333 */     this.leftClickedAtPlayerButton = false;
/*      */     
/* 1335 */     super.leftReleased(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean checkIfActivateWound(int xMouse, int yMouse) {
/* 1345 */     if (this.lastPressedWoundSlot != -1) {
/*      */       
/* 1347 */       PaperDollItem woundItem = getWoundAt(xMouse, yMouse);
/*      */       
/* 1349 */       if (woundItem != null) {
/*      */         
/* 1351 */         hud.setActiveToolItem(woundItem.getItem());
/* 1352 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1356 */     byte equipmentSlot = getSlotNumberAt(xMouse, yMouse);
/* 1357 */     this.lastPressedWoundSlot = equipmentSlot;
/* 1358 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkIfToggleWoundList(int xMouse, int yMouse) {
/* 1363 */     boolean doNothingMore = false;
/*      */     
/* 1365 */     PaperDollSlot slotToPress = getWoundSlotAt(xMouse, yMouse);
/* 1366 */     if (slotToPress != null) {
/*      */       
/* 1368 */       for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet())
/*      */       {
/* 1370 */         PaperDollSlot slot = item.getValue();
/* 1371 */         if (slot != null)
/*      */         {
/* 1373 */           if (slot.getEquipmentSlot() == slotToPress.getEquipmentSlot()) {
/*      */             
/* 1375 */             boolean didToggle = slot.toggleWoundButton(xMouse, yMouse);
/*      */             
/* 1377 */             this.lastPressedWoundSlot = slot.getEquipmentSlot();
/* 1378 */             if (didToggle)
/*      */             {
/* 1380 */               doNothingMore = true;
/*      */             }
/*      */             
/*      */             continue;
/*      */           } 
/* 1385 */           slot.leftReleased();
/*      */         }
/*      */       
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1392 */       for (Map.Entry<Long, PaperDollSlot> item : this.frameList.entrySet())
/*      */       {
/* 1394 */         ((PaperDollSlot)item.getValue()).leftReleased();
/*      */       }
/*      */       
/* 1397 */       this.lastPressedWoundSlot = -1;
/*      */     } 
/*      */     
/* 1400 */     return doNothingMore;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkIfActivateItem(int xMouse, int yMouse) {
/* 1405 */     PaperDollItem item = getItemAt(xMouse, yMouse);
/* 1406 */     if (item != null) {
/*      */       
/* 1408 */       if (item.getEquipmentSlot() == this.lastPressedEquipmentSlot)
/*      */       {
/* 1410 */         hud.setActiveToolItem(item.getItem());
/*      */       }
/* 1412 */       return true;
/*      */     } 
/*      */     
/* 1415 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean checkIfActivateSlots(int xMouse, int yMouse) {
/* 1420 */     if (isItemHovered(this.workingHandItem, xMouse, yMouse)) {
/*      */       
/* 1422 */       hud.setActiveToolItem(this.workingHandItem.getItem());
/* 1423 */       return true;
/*      */     } 
/* 1425 */     if (isItemHovered(this.bodyItem, xMouse, yMouse)) {
/*      */       
/* 1427 */       hud.setActiveToolItem(this.bodyItem.getItem());
/* 1428 */       return true;
/*      */     } 
/*      */     
/* 1431 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private long getFrameIdFromEquipmtnSlot(byte equipmentSlot) {
/* 1436 */     for (Map.Entry<Long, PaperDollSlot> frameSlot : this.frameList.entrySet()) {
/*      */       
/* 1438 */       PaperDollSlot slot = frameSlot.getValue();
/* 1439 */       if (slot != null)
/*      */       {
/* 1441 */         if (slot.getEquipmentSlot() == equipmentSlot)
/*      */         {
/* 1443 */           return slot.getItemId();
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 1448 */     return -1L;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void closePressed() {
/* 1454 */     hud.togglePaperdollInventoryVisible();
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderPapderDoll(Queue queue) {
/* 1459 */     hud.getPaperDollRendererInventory().requestRender(this.playerBody, this.rotation, 205, 308, false);
/*      */     
/* 1461 */     Texture texture = hud.getPaperDollRendererInventory().getTexture();
/* 1462 */     if (texture != null) {
/* 1463 */       Renderer.texturedQuadAlphaBlend(queue, texture, 1.0F, 1.0F, 1.0F, 1.0F, (this.x + 59), (this.y + 89), 205.0F, 308.0F, 0.0F, 1.0F, 1.0F, -1.0F);
/*      */     }
/*      */   }
/*      */   
/*      */   private boolean isItemHovered(PaperDollSlot slot, int xMouse, int yMouse) {
/* 1468 */     if (slot != null)
/*      */     {
/* 1470 */       return slot.checkIfHovered(xMouse, yMouse);
/*      */     }
/*      */     
/* 1473 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean isHovered(int xMouse, int yMouse, int x1, int y1, int width1, int height1) {
/* 1479 */     if (yMouse >= this.y + y1 && yMouse < this.y + y1 + height1 && xMouse >= this.x + x1 && xMouse < this.x + x1 + width1)
/*      */     {
/* 1481 */       return true;
/*      */     }
/*      */     
/* 1484 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleContainer(byte id) {
/* 1489 */     PaperDollSlot slot = getFrameFromSlotnumber(id);
/* 1490 */     if (slot != null) {
/*      */       
/* 1492 */       PaperDollItem equippedItem = slot.getEquippedItem();
/*      */       
/* 1494 */       if (equippedItem != null)
/*      */       {
/* 1496 */         return hud.toggleInventoryContainerWindow(equippedItem.getId());
/*      */       }
/*      */     } 
/*      */     
/* 1500 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 1506 */     PaperDollItem item = getWoundAt(xMouse, yMouse);
/* 1507 */     if (item != null)
/*      */     {
/* 1509 */       return getCommandTargetsFrom(item.getItem());
/*      */     }
/*      */     
/* 1512 */     PaperDollSlot slot = getWoundSlotAt(xMouse, yMouse);
/* 1513 */     if (slot != null)
/*      */     {
/* 1515 */       if (!this.showPlayer)
/*      */       {
/* 1517 */         return slot.getAllWoundsId();
/*      */       }
/*      */     }
/*      */     
/* 1521 */     item = getItemAt(xMouse, yMouse);
/* 1522 */     if (item != null)
/*      */     {
/* 1524 */       return getCommandTargetsFrom(item.getItem());
/*      */     }
/*      */     
/* 1527 */     if (isItemHovered(this.workingHandItem, xMouse, yMouse))
/*      */     {
/* 1529 */       return getCommandTargetsFrom(this.workingHandItem.getItem());
/*      */     }
/*      */     
/* 1532 */     if (isItemHovered(this.bodyItem, xMouse, yMouse))
/*      */     {
/* 1534 */       return getCommandTargetsFrom(this.bodyItem.getItem());
/*      */     }
/*      */     
/* 1537 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isItemIdEquipedInSlot(long id, byte equipmentSlot) {
/* 1542 */     PaperDollSlot slot = getFrameFromSlotnumber(equipmentSlot);
/* 1543 */     if (slot != null) {
/*      */       
/* 1545 */       PaperDollItem equippedItem = slot.getEquippedItem();
/*      */       
/* 1547 */       if (equippedItem != null)
/*      */       {
/* 1549 */         if (equippedItem.getId() == id)
/*      */         {
/* 1551 */           return true;
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 1556 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public InventoryMetaItem getHandItem() {
/* 1561 */     return this.workingHandItem.getItem();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PaperDollInventory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */