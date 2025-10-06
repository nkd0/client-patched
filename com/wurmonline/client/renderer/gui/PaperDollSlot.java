/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class PaperDollSlot
/*     */   implements DraggableComponent
/*     */ {
/*     */   private final ResourceTexture backgroundTexture;
/*     */   private final ResourceTexture emptyTexture;
/*     */   private final float emptyTextureX;
/*     */   private final float emptyTextureY;
/*     */   private final float emptyTextureX2;
/*     */   private final float emptyTextureY2;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final InventoryMetaItem item;
/*     */   private final byte equipmentSlot;
/*  24 */   private final List<PaperDollItem> woundList = new ArrayList<>();
/*     */   
/*  26 */   private int x = 0;
/*  27 */   private int y = 0;
/*     */ 
/*     */   
/*     */   private PaperDollItem equippedItem;
/*     */   
/*     */   private PaperDollWoundButton woundbutton;
/*     */   
/*     */   private boolean isAvailable;
/*     */ 
/*     */   
/*     */   public PaperDollSlot(byte equipmentSlot, InventoryMetaItem item, ResourceTexture backgroundTexture, ResourceTexture emptyTexture, float emptyTextureX, float emptyTextureY, float emptyTextureX2, float emptyTextureY2, int x, int y, int width, int height, ResourceTexture woundTexture, ResourceTexture woundPropertiesIcon, int woundWidth, int woundHeight) {
/*  38 */     this.equipmentSlot = equipmentSlot;
/*  39 */     this.item = item;
/*  40 */     this.backgroundTexture = backgroundTexture;
/*  41 */     this.emptyTexture = emptyTexture;
/*  42 */     this.emptyTextureX = emptyTextureX;
/*  43 */     this.emptyTextureY = emptyTextureY;
/*  44 */     this.emptyTextureX2 = emptyTextureX2;
/*  45 */     this.emptyTextureY2 = emptyTextureY2;
/*  46 */     this.x = x;
/*  47 */     this.y = y;
/*  48 */     this.width = width;
/*  49 */     this.height = height;
/*     */     
/*  51 */     this.woundbutton = new PaperDollWoundButton(woundTexture, woundPropertiesIcon, this.woundList, x + 34, y, woundWidth, woundHeight);
/*  52 */     this.woundbutton.setPosition(x + 34, y);
/*     */     
/*  54 */     this.isAvailable = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, boolean isActiveItem, boolean isSlotActive) {
/*  60 */     if (!this.isAvailable) {
/*  61 */       renderBackground(queue, 0.6F, 0.6F, 0.6F, 1.0F);
/*  62 */     } else if (isSlotActive) {
/*  63 */       renderBackground(queue, 0.0F, 1.0F, 0.5F, 1.0F);
/*     */     } else {
/*  65 */       renderBackground(queue, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*  67 */     renderItem(queue, isActiveItem);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderBackground(Queue queue, float r, float g, float b, float a) {
/*  72 */     if (this.equippedItem != null)
/*     */     {
/*  74 */       if (this.equippedItem.getDamage() > 60.0F) {
/*     */         
/*  76 */         r = 0.5F;
/*  77 */         g = b = 0.0F;
/*     */       }
/*  79 */       else if (this.equippedItem.getDamage() > 40.0F) {
/*     */         
/*  81 */         r = 0.7F;
/*  82 */         g = b = 0.0F;
/*     */       }
/*  84 */       else if (this.equippedItem.getDamage() > 20.0F) {
/*     */         
/*  86 */         r = 1.0F;
/*  87 */         g = 0.3F;
/*  88 */         b = 0.0F;
/*     */       }
/*  90 */       else if (this.equippedItem.getDamage() > 10.0F) {
/*     */         
/*  92 */         r = 1.0F;
/*  93 */         g = 0.6F;
/*  94 */         b = 0.0F;
/*     */       }
/*  96 */       else if (this.equippedItem.getDamage() > 5.0F) {
/*     */         
/*  98 */         r = 1.0F;
/*  99 */         g = 0.8F;
/* 100 */         b = 0.0F;
/*     */       }
/* 102 */       else if (this.equippedItem.getDamage() > 2.5F) {
/*     */         
/* 104 */         r = 1.0F;
/* 105 */         g = 1.0F;
/* 106 */         b = 0.0F;
/*     */       }
/* 108 */       else if (this.equippedItem.getDamage() > 0.0F) {
/*     */         
/* 110 */         r = 1.0F;
/* 111 */         g = 1.0F;
/* 112 */         b = 0.5F;
/*     */       } 
/*     */     }
/*     */     
/* 116 */     if (this.backgroundTexture != null) {
/* 117 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)this.backgroundTexture, r, g, b, a, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public void renderItem(Queue queue, boolean isActiveItem) {
/* 122 */     if (this.equippedItem != null) {
/*     */       
/* 124 */       this.equippedItem.setPosition(this.x + 5, this.y + 5);
/*     */       
/* 126 */       if (isActiveItem) {
/* 127 */         this.equippedItem.render(queue, 0.0F, 1.0F, 0.5F, 1.0F);
/*     */       } else {
/* 129 */         this.equippedItem.render(queue, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */       } 
/* 131 */     } else if (this.emptyTexture != null) {
/*     */       float r, g, b;
/*     */       
/* 134 */       if (!this.isAvailable) {
/* 135 */         r = g = b = 0.4F;
/*     */       } else {
/* 137 */         r = g = b = 1.0F;
/* 138 */       }  Renderer.texturedQuadAlphaBlend(queue, (Texture)this.emptyTexture, r, g, b, 1.0F, (this.x + 5), (this.y + 5), 32.0F, 32.0F, this.emptyTextureX, this.emptyTextureY, this.emptyTextureX2 - this.emptyTextureX, this.emptyTextureY2 - this.emptyTextureY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderWounds(Queue queue) {
/* 145 */     if (!this.woundList.isEmpty()) {
/*     */       
/* 147 */       this.woundbutton.setPosition(this.x, this.y);
/* 148 */       this.woundbutton.render(queue);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWoundsOpen(Queue queue) {
/* 154 */     this.woundbutton.renderOpen(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public InventoryMetaItem getItem() {
/* 159 */     return this.item;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getItemName() {
/* 164 */     return this.item.getBaseName();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getQl() {
/* 169 */     return this.item.getQuality();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDamage() {
/* 174 */     return this.item.getDamage();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWeight() {
/* 179 */     return this.item.getWeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getItemId() {
/* 184 */     return this.item.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean checkIfHovered(int xMouse, int yMouse) {
/* 189 */     if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width)
/*     */     {
/* 191 */       return true;
/*     */     }
/*     */     
/* 194 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(int positionX, int positionY) {
/* 199 */     this.x = positionX;
/* 200 */     this.y = positionY;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getEquipmentSlot() {
/* 205 */     return this.equipmentSlot;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXPosition() {
/* 210 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYPosition() {
/* 215 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public PaperDollItem getEquippedItem() {
/* 220 */     return this.equippedItem;
/*     */   }
/*     */ 
/*     */   
/*     */   public PaperDollItem getEquippedItemAt(int xMouse, int yMouse) {
/* 225 */     if (this.equippedItem != null)
/*     */     {
/* 227 */       if (this.equippedItem.checkIfHovered(xMouse, yMouse))
/*     */       {
/* 229 */         return this.equippedItem;
/*     */       }
/*     */     }
/*     */     
/* 233 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public PaperDollItem getWoundAt(int xMouse, int yMouse) {
/* 238 */     for (int i = 0; i < this.woundList.size(); i++) {
/*     */       
/* 240 */       PaperDollItem wound = this.woundList.get(i);
/* 241 */       if (wound != null)
/*     */       {
/* 243 */         if (wound.checkIfHovered(xMouse, yMouse))
/*     */         {
/* 245 */           return wound;
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 250 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long[] getAllWoundsId() {
/* 259 */     if (!this.woundList.isEmpty()) {
/*     */       
/* 261 */       int size = this.woundList.size();
/* 262 */       long[] ids = new long[size];
/*     */       
/* 264 */       for (int i = 0; i < this.woundList.size(); i++) {
/*     */         
/* 266 */         PaperDollItem wound = this.woundList.get(i);
/* 267 */         if (wound != null)
/*     */         {
/* 269 */           if (i < ids.length)
/*     */           {
/* 271 */             ids[i] = wound.getId();
/*     */           }
/*     */         }
/*     */       } 
/*     */       
/* 276 */       return ids;
/*     */     } 
/*     */     
/* 279 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addWound(PaperDollItem wound) {
/* 285 */     this.woundList.add(wound);
/* 286 */     wound.updateWoundProperties();
/* 287 */     sortWounds();
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeWound(long woundId) {
/* 292 */     int idToRemove = -1;
/* 293 */     for (int i = 0; i < this.woundList.size(); i++) {
/*     */       
/* 295 */       PaperDollItem wound = this.woundList.get(i);
/* 296 */       if (wound != null)
/*     */       {
/* 298 */         if (wound.getId() == woundId) {
/*     */           
/* 300 */           idToRemove = i;
/*     */           
/*     */           break;
/*     */         } 
/*     */       }
/*     */     } 
/* 306 */     if (idToRemove != -1)
/*     */     {
/* 308 */       this.woundList.remove(idToRemove);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isWoundButtonOpen() {
/* 314 */     return this.woundbutton.isOpen();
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
/*     */   protected boolean toggleWoundButton(int xMouse, int yMouse) {
/* 326 */     if (this.woundbutton.isHovered(xMouse, yMouse)) {
/*     */       
/* 328 */       this.woundbutton.toggleOpen();
/* 329 */       return true;
/*     */     } 
/*     */     
/* 332 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftReleased() {
/* 337 */     this.woundbutton.setOpen(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasWounds() {
/* 342 */     if (this.woundList.isEmpty())
/*     */     {
/* 344 */       return false;
/*     */     }
/*     */     
/* 347 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTotalWoundDamage() {
/* 352 */     float totalDamage = 0.0F;
/* 353 */     for (int i = 0; i < this.woundList.size(); i++)
/*     */     {
/* 355 */       totalDamage += ((PaperDollItem)this.woundList.get(i)).getDamage();
/*     */     }
/*     */     
/* 358 */     return totalDamage;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEquipedItem(PaperDollItem equippedItem) {
/* 363 */     this.equippedItem = equippedItem;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 369 */     pd.addText(getItemName());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 375 */     return (Texture)this.backgroundTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIconSize() {
/* 381 */     return 16;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateWounds() {
/* 386 */     for (int i = 0; i < this.woundList.size(); i++)
/*     */     {
/* 388 */       ((PaperDollItem)this.woundList.get(i)).updateWoundProperties();
/*     */     }
/* 390 */     sortWounds();
/*     */   }
/*     */   
/*     */   private void sortWounds() {
/* 394 */     this.woundList.sort((wound0, wound1) -> 
/* 395 */         (wound0.isBandaged() && !wound1.isBandaged()) ? 1 : (
/*     */ 
/*     */         
/* 398 */         (wound1.isBandaged() && !wound0.isBandaged()) ? -1 : ((wound0.getDamage() < wound1.getDamage()) ? 1 : -1)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIsAvailable(boolean isAvailable) {
/* 408 */     this.isAvailable = isAvailable;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAvailable() {
/* 413 */     return this.isAvailable;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PaperDollSlot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */