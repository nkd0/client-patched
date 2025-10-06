/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ final class WurmProgressBar extends FlexComponent {
/*   7 */   private String title = "";
/*     */   
/*     */   private boolean changeColor = false;
/*     */   
/*  11 */   private float progress = 0.0F;
/*     */ 
/*     */   
/*     */   private static final int TPOS_TILING_H = 109;
/*     */ 
/*     */   
/*     */   private static final int TEX_HEIGHT = 16;
/*     */ 
/*     */   
/*     */   private static final int TEX_WIDTH = 8;
/*     */   
/*     */   private boolean useCustomHeight = false;
/*     */   
/*     */   private boolean renderbackground = true;
/*     */ 
/*     */   
/*     */   WurmProgressBar(String name) {
/*  28 */     super(name);
/*  29 */     setSize(16, fontSize + 5);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  35 */     int yo = 32;
/*     */     
/*  37 */     if (this.renderbackground)
/*     */     {
/*  39 */       if (this.useCustomHeight) {
/*     */ 
/*     */         
/*  42 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, this.height, 64, 48, 8, 16);
/*     */         
/*  44 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 8, this.y, 8, this.height, 88, 48, 8, 16);
/*     */         
/*  46 */         if (this.width > 16) {
/*  47 */           drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16, this.height, 109, 16);
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/*  52 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, fontSize + 5, 64, 48, 8, 16);
/*     */         
/*  54 */         drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 8, this.y, 8, fontSize + 5, 88, 48, 8, 16);
/*     */         
/*  56 */         if (this.width > 16) {
/*  57 */           drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16, fontSize + 5, 109, 16);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  62 */     int barWidth = (int)(this.progress * (this.width - 2));
/*  63 */     int endElemWidth = Math.min(barWidth / 2, 7);
/*  64 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 1, this.y + 1, endElemWidth, this.height - 2, 16, 1, endElemWidth, 14);
/*  65 */     if (barWidth > 14) {
/*     */       
/*  67 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 1 + 7, this.y + 1, barWidth - 14, this.height - 2, 23, 1, 2, 14);
/*  68 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 1 + barWidth - 7, this.y + 1, 7, this.height - 2, 25, 1, 7, 14);
/*     */     }
/*     */     else {
/*     */       
/*  72 */       drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + 1 + endElemWidth, this.y + 1, Math.min(barWidth - endElemWidth, 7), this.height - 2, 32 - endElemWidth, 1, endElemWidth, 14);
/*     */     } 
/*     */ 
/*     */     
/*  76 */     this.text.moveTo(this.x + (this.width - this.text.getWidth(this.title)) / 2, this.y + this.text.getHeight());
/*  77 */     this.text.paint(queue, this.title, this.changeColor ? 0.0F : 1.0F, this.changeColor ? 0.7F : 1.0F, this.changeColor ? 0.0F : 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   void setProgress(float aProgress, String actionMessage, boolean setColor) {
/*  82 */     if (aProgress < 0.0F)
/*  83 */       aProgress = 0.0F; 
/*  84 */     if (aProgress > 1.0F)
/*  85 */       aProgress = 1.0F; 
/*  86 */     this.progress = aProgress;
/*  87 */     this.title = actionMessage;
/*  88 */     this.changeColor = setColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomHeight(int customHeight) {
/*  93 */     this.useCustomHeight = true;
/*  94 */     this.height = customHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRenderbackground() {
/* 102 */     return this.renderbackground;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRenderbackground(boolean renderbackground) {
/* 110 */     this.renderbackground = renderbackground;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmProgressBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */