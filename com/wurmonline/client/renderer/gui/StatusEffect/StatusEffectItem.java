/*     */ package com.wurmonline.client.renderer.gui.StatusEffect;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.ImageTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ public class StatusEffectItem
/*     */ {
/*     */   private String name;
/*     */   private final TextureButton button;
/*     */   private long endTime;
/*     */   private final TextureButton glow;
/*     */   private boolean showGlow = true;
/*  18 */   private float alphacolour = 3.0F;
/*     */   
/*  20 */   private final TextFont text = TextFont.getStaticSizeText();
/*     */ 
/*     */   
/*     */   public StatusEffectItem(String name, short iconId, int duration, int currentSize, String hoverText) {
/*  24 */     this.name = name;
/*  25 */     ImageTexture imageTexture = IconLoader.getIcon(Short.valueOf(iconId));
/*  26 */     this.button = new TextureButton((Texture)imageTexture, currentSize, currentSize, 0, 0, hoverText, 3, 3);
/*  27 */     this.glow = new TextureButton("img.plonkExclamation.glow", currentSize, currentSize, 0, 0, hoverText, 3, 3);
/*  28 */     this.glow.loadTexture();
/*  29 */     if (duration != -1) {
/*     */       
/*  31 */       this.endTime = System.currentTimeMillis() / 1000L + duration;
/*     */     }
/*     */     else {
/*     */       
/*  35 */       this.endTime = -1L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setName(String newName) {
/*  41 */     this.name = newName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDuration(int newDuration) {
/*  46 */     if (newDuration != -1) {
/*     */       
/*  48 */       this.endTime = System.currentTimeMillis() / 1000L + newDuration;
/*     */     }
/*     */     else {
/*     */       
/*  52 */       this.endTime = -1L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick(int windowX, int windowY) {
/*  58 */     this.button.gameTick(windowX, windowY);
/*     */     
/*  60 */     if (this.showGlow) {
/*     */       
/*  62 */       this.glow.gameTick(windowX, windowY);
/*     */       
/*  64 */       this.alphacolour -= 0.1F;
/*     */       
/*  66 */       if (this.alphacolour < 0.0F)
/*     */       {
/*  68 */         this.showGlow = false;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  75 */     if (this.button.checkIfHovered(xMouse, yMouse)) {
/*     */       
/*  77 */       pickData.reset();
/*  78 */       pickData.addText(this.name);
/*  79 */       if (this.button.getPickDataText() != null)
/*     */       {
/*  81 */         pickData.addText(this.button.getPickDataText());
/*     */       }
/*     */       
/*  84 */       String time = getRemainingTimeString();
/*  85 */       if (!time.isEmpty())
/*     */       {
/*  87 */         pickData.addText(time);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/*  94 */     this.button.render(queue, false);
/*     */     
/*  96 */     if (this.showGlow) {
/*     */       
/*  98 */       this.glow.render(queue, false);
/*  99 */       this.glow.setColourAlpha(this.alphacolour);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderText(Queue queue, boolean isBig) {
/* 105 */     String time = getRemainingTimeStringShort();
/* 106 */     if (!time.isEmpty()) {
/*     */       
/* 108 */       if (isBig) {
/*     */         
/* 110 */         this.text.moveTo(this.button.getX() + 16 - time.length() * 2 - 2, this.button.getY() + this.button.getHeight() + 18);
/*     */       }
/*     */       else {
/*     */         
/* 114 */         this.text.moveTo(this.button.getX(), this.button.getY() + this.button.getHeight() + 18);
/*     */       } 
/* 116 */       this.text.paint(queue, time);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWidth(int width) {
/* 122 */     this.button.setWidth(width);
/* 123 */     this.glow.setWidth(width);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeight(int height) {
/* 128 */     this.button.setHeight(height);
/* 129 */     this.glow.setHeight(height);
/*     */   }
/*     */ 
/*     */   
/*     */   private int getRemainingTime() {
/* 134 */     long delta = this.endTime - System.currentTimeMillis() / 1000L;
/* 135 */     return (int)delta;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRemainingTimeString() {
/* 140 */     if (this.endTime == -1L)
/*     */     {
/* 142 */       return "";
/*     */     }
/*     */     
/* 145 */     int time = getRemainingTime();
/*     */     
/* 147 */     int seconds = time % 60;
/* 148 */     time /= 60;
/*     */     
/* 150 */     int minutes = time % 60;
/* 151 */     time /= 60;
/*     */     
/* 153 */     int hours = time % 24;
/* 154 */     time /= 24;
/*     */     
/* 156 */     int days = time;
/*     */     
/* 158 */     if (days > 0)
/*     */     {
/* 160 */       return days + "d " + hours + "h";
/*     */     }
/*     */     
/* 163 */     if (hours > 0)
/*     */     {
/* 165 */       return hours + "h " + minutes + "m";
/*     */     }
/*     */     
/* 168 */     if (minutes > 0)
/*     */     {
/* 170 */       return minutes + "m " + seconds + "s";
/*     */     }
/*     */     
/* 173 */     return seconds + "s";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRemainingTimeStringShort() {
/* 178 */     if (this.endTime == -1L)
/*     */     {
/* 180 */       return "";
/*     */     }
/*     */     
/* 183 */     int time = getRemainingTime();
/*     */     
/* 185 */     int seconds = time % 60;
/* 186 */     time /= 60;
/*     */     
/* 188 */     int minutes = time % 60;
/* 189 */     time /= 60;
/*     */     
/* 191 */     int hours = time % 24;
/* 192 */     time /= 24;
/*     */     
/* 194 */     int days = time;
/*     */     
/* 196 */     if (days > 0)
/*     */     {
/* 198 */       return days + "d ";
/*     */     }
/*     */     
/* 201 */     if (hours > 0)
/*     */     {
/* 203 */       return hours + "h ";
/*     */     }
/*     */     
/* 206 */     if (minutes > 0)
/*     */     {
/* 208 */       return minutes + "m ";
/*     */     }
/*     */     
/* 211 */     return seconds + "s";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StatusEffect\StatusEffectItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */