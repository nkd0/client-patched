/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PaperDollWoundButton
/*     */ {
/*     */   private final ResourceTexture buttonTexture;
/*     */   private final List<PaperDollItem> woundList;
/*     */   private ResourceTexture woundPropertiesIcon;
/*     */   private final Texture ironwood;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private boolean open;
/*     */   private int x;
/*     */   private int y;
/*     */   
/*     */   PaperDollWoundButton(ResourceTexture buttonTexture, ResourceTexture woundPropertiesIcon, List<PaperDollItem> woundList, int x, int y, int width, int height) {
/*  29 */     this.buttonTexture = buttonTexture;
/*  30 */     this.woundPropertiesIcon = woundPropertiesIcon;
/*  31 */     this.woundList = woundList;
/*  32 */     this.x = x;
/*  33 */     this.y = y;
/*  34 */     this.width = width;
/*  35 */     this.height = height;
/*  36 */     this.ironwood = (Texture)ResourceTextureLoader.getNowrapLinearTexture("img.gui.background.ironwood");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setPosition(int x, int y) {
/*  41 */     this.x = x;
/*  42 */     this.y = y;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(Queue queue) {
/*  47 */     float r2 = 1.0F;
/*  48 */     float g2 = 1.0F;
/*  49 */     float b2 = 1.0F;
/*     */     
/*  51 */     float sev = 0.0F;
/*  52 */     for (int i = 0; i < this.woundList.size(); i++) {
/*     */       
/*  54 */       PaperDollItem wound = this.woundList.get(i);
/*  55 */       if (wound != null)
/*     */       {
/*  57 */         sev += wound.getDamage();
/*     */       }
/*     */     } 
/*     */     
/*  61 */     if (sev > 64.0F)
/*     */     {
/*  63 */       sev = 64.0F;
/*     */     }
/*     */     
/*  66 */     sev = (float)(Math.log(sev) / Math.log(2.0D));
/*     */     
/*  68 */     r2 = 1.0F;
/*  69 */     g2 = 0.95F - sev * 0.15F;
/*  70 */     b2 = 0.4F - sev * 0.05F;
/*     */     
/*  72 */     if (isOpen()) {
/*     */       
/*  74 */       r2 /= 2.0F;
/*  75 */       g2 /= 2.0F;
/*  76 */       b2 /= 2.0F;
/*     */     } 
/*     */     
/*  79 */     if (this.buttonTexture != null) {
/*  80 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)this.buttonTexture, r2, g2, b2, 1.0F, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   private void renderOpenBackground(Queue queue) {
/*  85 */     int row = 1;
/*  86 */     int rowCounter = 0;
/*  87 */     int column = 1;
/*     */     
/*  89 */     int bgheight = 16;
/*  90 */     int bgwidth = 16;
/*  91 */     for (int i = 0; i < this.woundList.size(); i++) {
/*     */       
/*  93 */       if (rowCounter >= 7) {
/*     */         
/*  95 */         row++;
/*  96 */         rowCounter = 0;
/*  97 */         column = 0;
/*     */       } 
/*     */       
/* 100 */       bgheight = Math.max(bgheight, 16 * column);
/* 101 */       bgwidth = Math.max(bgwidth, 16 * row);
/*     */       
/* 103 */       rowCounter++;
/* 104 */       column++;
/*     */     } 
/*     */ 
/*     */     
/* 108 */     bgheight += 4;
/* 109 */     bgwidth += 4;
/*     */     
/* 111 */     Renderer.texturedQuadAlphaBlend(queue, this.ironwood, 1.0F, 1.0F, 1.0F, 0.55F, (this.x - 2), (this.y - 2), bgwidth, bgheight, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderOpen(Queue queue) {
/* 116 */     if (this.open)
/*     */     {
/* 118 */       if (this.woundList.size() > 0) {
/*     */         
/* 120 */         renderOpenBackground(queue);
/* 121 */         int row = 0;
/* 122 */         int rowCounter = 0;
/* 123 */         int column = 0;
/*     */         
/* 125 */         for (int i = 0; i < this.woundList.size(); i++) {
/*     */           
/* 127 */           if (rowCounter >= 7) {
/*     */             
/* 129 */             row++;
/* 130 */             rowCounter = 0;
/* 131 */             column = 0;
/*     */           } 
/*     */           
/* 134 */           int xPos = this.x + 16 * row;
/* 135 */           int yPos = this.y + 16 * column;
/*     */           
/* 137 */           PaperDollItem wound = this.woundList.get(i);
/* 138 */           if (wound != null) {
/*     */             
/* 140 */             wound.setPosition(xPos, yPos);
/*     */ 
/*     */             
/* 143 */             float sev = wound.getDamage();
/* 144 */             if (sev > 64.0F)
/* 145 */               sev = 64.0F; 
/* 146 */             sev = (float)(Math.log(sev) / Math.log(2.0D));
/*     */             
/* 148 */             wound.render(queue, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */             
/* 150 */             renderWoundPropertiesTexture(queue, xPos + 11, yPos, 1.0F, 0.95F - sev * 0.15F, 0.4F - sev * 0.05F, 1.0F);
/*     */             
/* 152 */             if (wound.isBandaged()) {
/* 153 */               renderWoundPropertiesTexture(queue, xPos, yPos + 11, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */             }
/*     */             
/* 156 */             if (wound.isTreated()) {
/* 157 */               renderWoundPropertiesTexture(queue, xPos + 4, yPos + 11, 0.29804F, 0.87843F, 0.6F, 1.0F);
/*     */             }
/*     */           } 
/* 160 */           rowCounter++;
/* 161 */           column++;
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderWoundPropertiesTexture(Queue queue, int xPos, int yPos, float r, float g, float b, float a) {
/* 170 */     if (this.woundPropertiesIcon != null) {
/* 171 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)this.woundPropertiesIcon, r, g, b, a, xPos, yPos, 5.0F, 5.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isOpen() {
/* 176 */     return this.open;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOpen(boolean open) {
/* 181 */     this.open = open;
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleOpen() {
/* 186 */     this.open = !this.open;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHovered(int xMouse, int yMouse) {
/* 191 */     if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width)
/*     */     {
/* 193 */       return true;
/*     */     }
/*     */     
/* 196 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PaperDollWoundButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */