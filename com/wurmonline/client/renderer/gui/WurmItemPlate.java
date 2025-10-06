/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WurmItemPlate
/*     */   extends WurmBorderPanel
/*     */   implements InventoryMetaListener
/*     */ {
/*     */   private InventoryMetaItem item;
/*  18 */   private final WurmLabel lblName = new WurmLabel("This is the name label...", "name", false, this);
/*  19 */   private final WurmLabel lblDescription = new WurmLabel("This is the description label...", "description", false, this);
/*  20 */   private final WurmLabel lblQL = new WurmLabel(" QL", "Quality", false, this);
/*  21 */   private final WurmLabel lblWT = new WurmLabel("WGT", "Weight", false, this);
/*  22 */   private final WurmLabel lblDMG = new WurmLabel("DMG", "Damage", false, this);
/*  23 */   private final WurmLabel lblCreator = new WurmLabel("Creator", "Creator", false, this);
/*  24 */   private final WurmLabel lblExamine = new WurmLabel("Examine...", "Creator", false, this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   WurmItemPlate() {
/*  32 */     super("WurmItemPlate Component");
/*     */     
/*  34 */     WurmArrayPanel<WurmLabel> arrayPanel = new WurmArrayPanel<>(0);
/*  35 */     arrayPanel.addComponent(this.lblDescription);
/*  36 */     arrayPanel.addComponent(this.lblName);
/*  37 */     arrayPanel.addComponent(this.lblExamine);
/*  38 */     arrayPanel.addComponent(this.lblCreator);
/*  39 */     arrayPanel.addComponent(this.lblQL);
/*  40 */     arrayPanel.addComponent(this.lblWT);
/*  41 */     arrayPanel.addComponent(this.lblDMG);
/*  42 */     setComponent(arrayPanel, 4);
/*  43 */     setSize(arrayPanel.width, arrayPanel.height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setInventoryItem(InventoryMetaItem inventoryItem) {
/*  51 */     this.item = inventoryItem;
/*  52 */     updateData();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void updateData() {
/*  63 */     if (this.item != null) {
/*     */       
/*  65 */       this.lblQL.setLabel(String.format("QL:  %.2f", new Object[] { Float.valueOf(this.item.getQuality()) }));
/*  66 */       this.lblDMG.setLabel(String.format("DMG: %.2f", new Object[] { Float.valueOf(this.item.getDamage()) }));
/*  67 */       this.lblWT.setLabel(String.format("WT:  %.2f", new Object[] { Float.valueOf(this.item.getWeight()) }));
/*  68 */       String lName = this.item.getBaseName();
/*  69 */       String description = this.item.getCustomName();
/*  70 */       if (description == null) {
/*     */         
/*  72 */         this.lblDescription.setLabel("Description: " + this.item.getId() + " does not have a description.");
/*     */       }
/*     */       else {
/*     */         
/*  76 */         this.lblDescription.setLabel("Description: " + description);
/*     */       } 
/*     */       
/*  79 */       if (lName != null) {
/*     */         
/*  81 */         this.lblName.setLabel("Name: " + lName);
/*     */       }
/*     */       else {
/*     */         
/*  85 */         this.lblName.setLabel("Name: ");
/*     */       } 
/*     */       
/*  88 */       this.lblExamine.setLabel("Examine string goes here.", "Tooltip for examine string.\nIt has a line break.\nI don't know if it works.");
/*  89 */       this.lblCreator.setLabel("Creator: No creator information yet.", "Creator: No creator information yet.");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  96 */     hud.hideItemPlate();
/*  97 */     super.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(int newX, int newY) {
/* 104 */     super.setPosition(newX, newY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float tickAlpha) {
/* 110 */     float bgAlpha = Options.guiTransparancy.value() * 0.25F;
/*     */     
/* 112 */     drawTexture(queue, (Texture)backgroundTexture, this.r, this.g, this.b, bgAlpha, this.x, this.y, this.width, this.height, 0, 0, 2 * this.width, 2 * this.height);
/*     */     
/* 114 */     super.renderComponent(queue, tickAlpha);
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
/*     */   public void addFakeInventoryItem(long parentId) {}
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
/*     */   public void addInventoryItem(InventoryMetaItem inventoryItem) {}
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
/*     */   public void removeFakeInventoryItem(long parentId) {
/* 149 */     if (this.item.getId() == this.item.getId()) {
/*     */       
/* 151 */       this.item = null;
/* 152 */       hud.hideItemPlate();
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
/*     */   
/*     */   public void removeInventoryItem(InventoryMetaItem aItem) {
/* 167 */     if (aItem.getId() == this.item.getId()) {
/*     */       
/* 169 */       this.item = null;
/* 170 */       hud.hideItemPlate();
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
/*     */   public void updateInventoryItem(InventoryMetaItem newItem) {
/* 182 */     if (newItem.getId() == this.item.getId()) {
/*     */       
/* 184 */       setInventoryItem(newItem);
/* 185 */       updateData();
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
/*     */   public void show(InventoryMetaItem newItem, int xMouse, int yMouse) {
/* 197 */     setInventoryItem(newItem);
/* 198 */     setPosition(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void hide() {
/* 205 */     setInventoryItem((InventoryMetaItem)null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmItemPlate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */