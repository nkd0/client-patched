/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ public class PaperDollItem
/*     */   implements DraggableComponent {
/*     */   private final Texture texture;
/*  11 */   private int x = 0;
/*  12 */   private int y = 0;
/*     */   
/*     */   private final int width;
/*     */   
/*     */   private final int height;
/*     */   
/*     */   private final InventoryMetaItem item;
/*     */   private final byte equipmentSlot;
/*     */   private boolean isTreated;
/*     */   private boolean isBandaged;
/*     */   
/*     */   public PaperDollItem(byte equipmentSlot, InventoryMetaItem item, int width, int height) {
/*  24 */     this.equipmentSlot = equipmentSlot;
/*  25 */     this.item = item;
/*  26 */     this.texture = InventoryListComponent.getIcon(Short.valueOf(item.getType()));
/*  27 */     this.width = width;
/*  28 */     this.height = height;
/*  29 */     this.isTreated = false;
/*  30 */     this.isBandaged = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public PaperDollItem(Texture texture, byte equipmentSlot, InventoryMetaItem item, int width, int height) {
/*  35 */     this.equipmentSlot = equipmentSlot;
/*  36 */     this.item = item;
/*  37 */     this.texture = texture;
/*  38 */     this.width = width;
/*  39 */     this.height = height;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float r, float g, float b, float a) {
/*  44 */     if (this.texture != null) {
/*  45 */       Renderer.texturedQuadAlphaBlend(queue, this.texture, r, g, b, a, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public InventoryMetaItem getItem() {
/*  50 */     return this.item;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getItemName() {
/*  55 */     return this.item.getBaseName();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getQl() {
/*  60 */     return this.item.getQuality();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDamage() {
/*  65 */     return this.item.getDamage();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWeight() {
/*  70 */     return this.item.getWeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/*  75 */     return this.texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getId() {
/*  80 */     return this.item.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean checkIfHovered(int xMouse, int yMouse) {
/*  85 */     if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width)
/*     */     {
/*  87 */       return true;
/*     */     }
/*     */     
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(int positionX, int positionY) {
/*  95 */     this.x = positionX;
/*  96 */     this.y = positionY;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getEquipmentSlot() {
/* 101 */     return this.equipmentSlot;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXPosition() {
/* 106 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYPosition() {
/* 111 */     return this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 117 */     pd.addText(getItemName());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 123 */     return this.texture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIconSize() {
/* 129 */     return 16;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTreated() {
/* 134 */     return this.isTreated;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBandaged() {
/* 139 */     return this.isBandaged;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateWoundProperties() {
/* 144 */     if (this.item.getCustomName().contains("bandaged")) {
/*     */       
/* 146 */       this.isBandaged = true;
/*     */     }
/*     */     else {
/*     */       
/* 150 */       this.isBandaged = false;
/*     */     } 
/*     */     
/* 153 */     if (this.item.getCustomName().contains("treated")) {
/*     */       
/* 155 */       this.isTreated = true;
/*     */     }
/*     */     else {
/*     */       
/* 159 */       this.isTreated = false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PaperDollItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */