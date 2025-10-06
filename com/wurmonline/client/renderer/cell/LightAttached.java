/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import org.lwjgl.util.vector.Vector4f;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LightAttached
/*     */   implements LightSource
/*     */ {
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private final CellRenderable renderable;
/*     */   private static final float br = 1.0F;
/*     */   private int modifier;
/*     */   private float hOffset;
/*  32 */   private Color lightColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  33 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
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
/*     */   LightAttached(CellRenderable renderable, float r, float g, float b, float hOffset) {
/*  46 */     this.renderable = renderable;
/*  47 */     this.r = r;
/*  48 */     this.g = g;
/*  49 */     this.b = b;
/*  50 */     this.modifier = 0;
/*  51 */     this.hOffset = hOffset;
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
/*     */   public boolean gameTick() {
/*  64 */     return true;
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
/*     */   
/*     */   public Color getLightColor(float alpha) {
/*  79 */     this.lightColor.r = this.r * 1.0F;
/*  80 */     this.lightColor.g = this.g * 1.0F;
/*  81 */     this.lightColor.b = this.b * 1.0F;
/*  82 */     return this.lightColor;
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
/*     */   public int getLayer() {
/*  94 */     return this.renderable.getLayer();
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
/*     */   public float getLightSize(float alpha) {
/* 108 */     return 25.0F;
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
/*     */   public Vector4f getLightPosition(float alpha) {
/* 122 */     this.lightPosition.x = this.renderable.getXPosValue(alpha);
/* 123 */     this.lightPosition.y = this.renderable.getYPosValue(alpha);
/* 124 */     this.lightPosition.z = this.renderable.getHPosValue(alpha) + this.hOffset;
/*     */     
/* 126 */     if (this.renderable instanceof PlayerCellRenderable) {
/*     */       
/* 128 */       this.lightPosition.x += (float)Math.sin(this.renderable.getRot() * Math.PI / 180.0D) * 0.5F;
/* 129 */       this.lightPosition.y += (float)Math.cos(this.renderable.getRot() * Math.PI / 180.0D) * 0.5F;
/*     */     } 
/* 131 */     return this.lightPosition;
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
/*     */   public boolean isAlive() {
/* 143 */     return true;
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
/*     */   
/*     */   public void setColor(float r, float g, float b) {
/* 158 */     this.r = r;
/* 159 */     this.g = g;
/* 160 */     this.b = b;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 166 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 168 */       return "Light attached to " + this.renderable.toString();
/*     */     }
/* 170 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 176 */     return this.modifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setModifier(int modifier) {
/* 181 */     this.modifier = modifier;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\LightAttached.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */