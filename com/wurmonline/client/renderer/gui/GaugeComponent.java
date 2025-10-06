/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class GaugeComponent
/*     */   extends WurmComponent
/*     */ {
/*     */   private static final int ATLAS_WIDTH = 512;
/*     */   private static final int ATLAS_HEIGHT = 512;
/*     */   private float gaugeValue;
/*     */   private UITexture texture;
/*     */   private float minimum;
/*     */   private float maximum;
/*     */   public boolean reverse = false;
/*     */   
/*     */   protected GaugeComponent(String newName, float minValue, float maxValue) {
/*  21 */     super(newName);
/*  22 */     this.minimum = minValue;
/*  23 */     this.maximum = maxValue;
/*  24 */     this.gaugeValue = this.maximum;
/*  25 */     this.texture = new UITexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGaugeValuePercent() {
/*  30 */     return this.gaugeValue * 100.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGaugeValue() {
/*  35 */     return this.gaugeValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLocation(int newX, int newY, int newWidth, int newHeight) {
/*  41 */     this.x = newX;
/*  42 */     this.y = newY;
/*  43 */     this.width = newWidth;
/*  44 */     this.height = newHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmComponent getComponentAt(int xMouse, int yMouse) {
/*  50 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRange(float f, float g) {
/*  55 */     this.minimum = f;
/*  56 */     this.maximum = g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(float newValue) {
/*  64 */     float percentToFill = newValue / (this.maximum - this.minimum);
/*  65 */     this.gaugeValue = percentToFill;
/*     */ 
/*     */     
/*  68 */     if (this.reverse);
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
/*     */   public String getHoverText() {
/*  80 */     return this.name + " " + this.gaugeValue + "/" + this.maximum + " (" + (this.gaugeValue * (this.maximum - this.minimum)) + ")";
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
/*     */   public void setAtlasUVCoords(int x, int y, int width, int height) {
/*  94 */     this.texture.setTextureUV(x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getVertexArray() {
/*  99 */     if (this.reverse) {
/*     */       
/* 101 */       float gaugeWidthInPixels = this.gaugeValue * this.width;
/* 102 */       return new float[] { (this.x + this.width) - gaugeWidthInPixels, this.y, (this.x + this.width) - gaugeWidthInPixels, (this.y + this.height), (this.x + this.width), (this.y + this.height), (this.x + this.width), this.y };
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     return new float[] { this.x, this.y, this.x, (this.y + this.height), this.x + this.gaugeValue * this.width, (this.y + this.height), this.x + this.gaugeValue * this.width, this.y };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class UITexture
/*     */   {
/*     */     int widthUIT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int heightUIT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int xUIT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int yUIT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void setTextureUV(int newXUIT, int newYUIT, int newWidth, int newHeight) {
/* 154 */       this.xUIT = newXUIT;
/* 155 */       this.yUIT = newYUIT;
/* 156 */       this.widthUIT = newWidth;
/* 157 */       this.heightUIT = newHeight;
/*     */     }
/*     */ 
/*     */     
/*     */     void setTextureWidth(int newValue) {
/* 162 */       this.widthUIT = newValue;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getTextureArray() {
/* 168 */     int newTextureWidth = (int)(getGaugeValue() * this.texture.widthUIT);
/*     */     
/* 170 */     if (this.reverse)
/* 171 */       return TranslateLocationtoUV(this.texture.xUIT + this.texture.widthUIT - newTextureWidth, this.texture.yUIT, newTextureWidth, this.texture.widthUIT, 512, 512); 
/* 172 */     return TranslateLocationtoUV(this.texture.xUIT, this.texture.yUIT, newTextureWidth, this.texture.widthUIT, 512, 512);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float[] TranslateLocationtoUV(int x, int y, int width, int height, int atlasWidth, int atlasHeight) {
/* 180 */     return new float[] { x / atlasWidth, y / atlasHeight, x / atlasWidth, (y + height) / atlasHeight, (x + width) / atlasWidth, (y + height) / atlasHeight, (x + width) / atlasWidth, y / atlasHeight };
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\GaugeComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */