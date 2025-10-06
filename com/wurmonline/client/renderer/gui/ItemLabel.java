/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.text.DecimalFormat;
/*     */ 
/*     */ final class ItemLabel
/*     */   extends FlexComponent
/*     */ {
/*  12 */   private static final DecimalFormat decimalFormat = new DecimalFormat("##0.00");
/*     */ 
/*     */   
/*     */   private static final String ACTIVE_LABEL = "Activated:  ";
/*     */ 
/*     */   
/*     */   private InventoryMetaItem item;
/*     */ 
/*     */   
/*     */   private static final int TPOS_START_X = 0;
/*     */ 
/*     */   
/*     */   private static final int TPOS_START_Y = 0;
/*     */ 
/*     */   
/*     */   private static final int TPOS_END_X = 8;
/*     */ 
/*     */   
/*     */   private static final int TPOS_END_Y = 0;
/*     */ 
/*     */   
/*     */   private static final int TPOS_TILING_H = 93;
/*     */   
/*     */   private static final int TEX_HEIGHT = 16;
/*     */   
/*     */   private static final int TEX_WIDTH = 8;
/*     */ 
/*     */   
/*     */   ItemLabel(String name) {
/*  41 */     super(name);
/*  42 */     setSize(16, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   void setItem(InventoryMetaItem item) {
/*  47 */     this.item = item;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  53 */     renderBorder(queue);
/*     */     
/*  55 */     this.text.moveTo(this.x + 4, this.y + this.text.getHeight());
/*  56 */     this.text.paint(queue, "Activated:  ");
/*  57 */     int labelWidth = this.text.getWidth("Activated:  ");
/*     */     
/*  59 */     if (this.item != null) {
/*     */       
/*  61 */       float cr = 1.0F;
/*  62 */       float cg = 1.0F;
/*  63 */       float cb = 1.0F;
/*  64 */       float ca = 1.0F;
/*  65 */       if (this.item.isUnfinished()) {
/*     */         
/*  67 */         cr = cg = cb = 0.5F;
/*  68 */         ca = 0.4F;
/*     */       } 
/*     */       
/*  71 */       Texture icon = InventoryListComponent.getIcon(Short.valueOf(this.item.getType()));
/*     */       
/*  73 */       if (icon != null)
/*     */       {
/*  75 */         Renderer.texturedQuadAlphaBlend(queue, icon, cr, cg, cb, ca, (this.x + labelWidth), (this.y + 2), fontSize, fontSize, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  80 */       this.text.moveTo(this.x + labelWidth + fontSize + 4, this.y + this.text.getHeight());
/*  81 */       this.text.paint(queue, this.item.getDisplayName());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int aX, int aY) {
/*  88 */     if (this.item != null) {
/*     */       
/*  90 */       pickData.addText(this.item.getDisplayName());
/*  91 */       pickData.addText("Quality: " + decimalFormat.format(this.item.getQuality()));
/*  92 */       pickData.addText("Damage: " + decimalFormat.format(this.item.getDamage()));
/*  93 */       pickData.addText("Weight: " + decimalFormat.format(this.item.getWeight()));
/*     */     }
/*     */     else {
/*     */       
/*  97 */       pickData.addText("Nothing activated. Activate an item by double clicking it in your inventory");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 104 */     if (this.item != null)
/*     */     {
/* 106 */       return new long[] { this.item
/* 107 */           .getId() };
/*     */     }
/* 109 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 115 */     if (this.item != null)
/*     */     {
/* 117 */       hud.popupRequested(xMouse, yMouse, this.item.getDisplayName(), this.item.getId());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderBorder(Queue queue) {
/* 124 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, 16, 0, 0, 8, 16);
/*     */ 
/*     */     
/* 127 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 8, this.y, 8, 16, 8, 0, 8, 16);
/*     */ 
/*     */ 
/*     */     
/* 131 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16, 16, 93, 16);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ItemLabel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */