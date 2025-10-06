/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ 
/*     */ 
/*     */ public class HealthBarClassicRenderer
/*     */   extends HealthBarRenderer
/*     */ {
/*     */   private static final int FIXED_WIDTH = 160;
/*     */   private static final int HEALTH_COLOR = 7987067;
/*     */   private static final int WATER_COLOR = 7968479;
/*     */   private static final int FOOD_COLOR = 13019246;
/*     */   private static final int DAMAGE_COLOR = 13238272;
/*     */   private static final int FAVOR_COLOR = 9109759;
/*     */   private static final int SLEEP_COLOR_ACTIVE = 11184810;
/*     */   private static final int SLEEP_COLOR_OFF = 5592405;
/*     */   private static final int CALORIES_COLOR = 11096802;
/*     */   private static final int CARBS_COLOR = 6343893;
/*     */   private static final int FATS_COLOR = 13425658;
/*     */   private static final int PROTEINS_COLOR = 13234558;
/*  23 */   private int halfWidth = 80;
/*  24 */   private int quarterWidth = 40;
/*     */ 
/*     */   
/*     */   public HealthBarClassicRenderer(HealthBar healthBar) {
/*  28 */     super(healthBar);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  40 */     int x = this.healthBar.x;
/*  41 */     int y = this.healthBar.y;
/*  42 */     int yPos = y;
/*  43 */     TextFont text = this.healthBar.text;
/*     */ 
/*     */     
/*  46 */     if (this.healthBar.showName) {
/*     */       
/*  48 */       text.moveTo(x, y + text.getHeight());
/*  49 */       text.paint(queue, this.healthBar.player.getPlayerName() + (
/*  50 */           this.healthBar.normalTitle.isEmpty() ? "" : (" [" + this.healthBar.normalTitle + "]")));
/*  51 */       yPos += text.getHeight();
/*     */     } 
/*     */ 
/*     */     
/*  55 */     renderBar(queue, x, yPos, this.healthBar.width - 1, 10, 7987067, this.healthBar.stamina.getValue(alpha), 13238272, 1.0F - this.healthBar.damage
/*  56 */         .getValue(alpha));
/*  57 */     yPos += 10;
/*     */     
/*  59 */     renderBar(queue, x, yPos, this.halfWidth, 6, 7968479, 0.0F, 7968479, 1.0F - this.healthBar.water.getValue(alpha));
/*  60 */     int nutritionColor = 43118 + ((int)(this.healthBar.nutrition.getValue(alpha) * 255.0F) << 16);
/*     */     
/*  62 */     renderBar(queue, x + this.halfWidth, yPos, this.halfWidth, 6, nutritionColor, this.healthBar.food.getValue(alpha), 13019246, 1.0F);
/*  63 */     yPos += 6;
/*  64 */     if (this.healthBar.showCCFP()) {
/*     */ 
/*     */       
/*  67 */       renderBar(queue, x, yPos, this.quarterWidth, 6, 11096802, 0.0F, 11096802, 1.0F - this.healthBar.calories.getValue(alpha));
/*  68 */       renderBar(queue, x + this.quarterWidth, yPos, this.quarterWidth, 6, 6343893, this.healthBar.carbs.getValue(alpha), 6343893, 1.0F);
/*  69 */       renderBar(queue, x + this.halfWidth, yPos, this.quarterWidth, 6, 13425658, 0.0F, 13425658, 1.0F - this.healthBar.fats.getValue(alpha));
/*  70 */       renderBar(queue, x + this.halfWidth + this.quarterWidth, yPos, this.quarterWidth, 6, 13234558, this.healthBar.proteins.getValue(alpha), 13234558, 1.0F);
/*  71 */       yPos += 6;
/*     */     } 
/*     */     
/*  74 */     if (this.healthBar.showSB) {
/*     */       
/*  76 */       float fsb = this.healthBar.player.getSleepBonusSecondsLeft();
/*  77 */       if (this.healthBar.player.isSleepBonusActive()) {
/*     */         
/*  79 */         renderBar(queue, x, yPos, this.healthBar.width - 1, 6, 11184810, fsb / 18000.0F, 11184810, 1.0F);
/*     */       }
/*     */       else {
/*     */         
/*  83 */         renderBar(queue, x, yPos, this.healthBar.width - 1, 6, 5592405, fsb / 18000.0F, 5592405, 1.0F);
/*     */       } 
/*  85 */       yPos += 6;
/*     */     } 
/*     */     
/*  88 */     if (this.healthBar.isPriest) {
/*     */       
/*  90 */       renderBar(queue, x, yPos, this.healthBar.width - 1, 10, 9109759, this.healthBar.favorValue / this.healthBar.faithValue, 9109759, 1.0F);
/*     */       
/*  92 */       yPos += 10;
/*     */     } 
/*     */ 
/*     */     
/*  96 */     if (this.healthBar.showSpeed) {
/*     */       
/*  98 */       String speed = Stats.speed.getCurrent();
/*  99 */       text.moveTo(x + this.healthBar.width - text.getWidth(speed), yPos + text.getHeight());
/* 100 */       text.paint(queue, speed);
/*     */     } 
/*     */     
/* 103 */     if (this.healthBar.showFps) {
/*     */       
/* 105 */       String fps = "FPS: " + Stats.fps.getCurrent();
/* 106 */       this.healthBar.text.moveTo(x, yPos + text.getHeight());
/* 107 */       this.healthBar.text.paint(queue, fps);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderBar(Queue queue, int aX, int aY, int aWidth, int aHeight, int color, float val, int color2, float val2) {
/* 115 */     float r1 = (color >> 16 & 0xFF) / 255.0F;
/* 116 */     float g1 = (color >> 8 & 0xFF) / 255.0F;
/* 117 */     float b1 = (color >> 0 & 0xFF) / 255.0F;
/*     */     
/* 119 */     float r2 = (color2 >> 16 & 0xFF) / 255.0F;
/* 120 */     float g2 = (color2 >> 8 & 0xFF) / 255.0F;
/* 121 */     float b2 = (color2 >> 0 & 0xFF) / 255.0F;
/*     */     
/* 123 */     int mid = (int)(val * aWidth);
/* 124 */     int mid2 = (int)(val2 * aWidth);
/*     */     
/* 126 */     float br1 = 0.8F;
/* 127 */     float br2 = 0.3F;
/*     */ 
/*     */     
/* 130 */     fillRect(queue, aX + 1, aY + 1, mid, aHeight - 1, r1 * 0.8F, g1 * 0.8F, b1 * 0.8F, 0.8F);
/*     */     
/* 132 */     fillRect(queue, aX + 1, aY + 2, mid, 1, 1.0F, 1.0F, 1.0F, 0.7F);
/*     */ 
/*     */     
/* 135 */     fillRect(queue, aX + 1 + mid2, aY + 1, aWidth - 1 - mid2, aHeight - 1, r2 * 0.8F, g2 * 0.8F, b2 * 0.8F, 0.8F);
/*     */     
/* 137 */     fillRect(queue, aX + 1 + mid2, aY + 2, aWidth - 1 - mid2, 1, 1.0F, 1.0F, 1.0F, 0.7F);
/*     */ 
/*     */     
/* 140 */     fillRect(queue, aX + 1 + mid, aY + 1, mid2 - mid, aHeight - 1, r1 * 0.3F, g1 * 0.3F, b1 * 0.3F, 0.8F);
/*     */     
/* 142 */     fillRect(queue, aX + 1 + mid, aY + 1, mid2 - mid, 2, 0.0F, 0.0F, 0.0F, 0.3F);
/*     */ 
/*     */     
/* 145 */     fillRect(queue, aX + 1 + mid, aY + 3, 2, aHeight - 3, 0.0F, 0.0F, 0.0F, 0.3F);
/*     */     
/* 147 */     drawRect(queue, aX, aY, aWidth, aHeight, 0.0F, 0.0F, 0.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawRect(Queue queue, int aX, int aY, int aWidth, int aHeight, float r, float g, float b, float a) {
/* 152 */     fillRect(queue, aX, aY, aWidth, 1, r, g, b, a);
/* 153 */     fillRect(queue, aX, aY + 1, 1, aHeight, r, g, b, a);
/* 154 */     fillRect(queue, aX + 1, aY + aHeight, aWidth, 1, r, g, b, a);
/* 155 */     fillRect(queue, aX + aWidth, aY, 1, aHeight, r, g, b, a);
/*     */   }
/*     */ 
/*     */   
/*     */   private void fillRect(Queue queue, int x, int y, int w, int h, float r, float g, float b, float a) {
/* 160 */     Renderer.texturedQuadAlphaBlend(queue, null, r, g, b, a, x, y, w, h, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/* 166 */     int w = 161;
/* 167 */     int textWidth = this.healthBar.text.getWidth("FPS: 999 99.99 km/h");
/* 168 */     if (textWidth > w) {
/*     */       
/* 170 */       w = textWidth;
/* 171 */       this.halfWidth = textWidth / 2;
/*     */     } 
/* 173 */     int mainHeight = 17 + (this.healthBar.showName ? this.healthBar.text.getHeight() : 0) + ((this.healthBar.showSpeed || this.healthBar.showFps) ? this.healthBar.text.getHeight() : 0) + (this.healthBar.isPriest ? 10 : 0) + (this.healthBar.showSB ? 8 : 0);
/*     */     
/* 175 */     this.healthBar.setSize(w, mainHeight);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HealthBarClassicRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */