/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SmokeParticle
/*     */   extends AlphaParticle
/*     */ {
/*     */   private float heat;
/*     */   private float initialHeight;
/*  16 */   private float maxH = -1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  21 */   private float chimneyOpeningHeight = -1.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   public SmokeParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/*  26 */     super(world, x, y, h, life, random, blendMode);
/*     */ 
/*     */     
/*  29 */     this.heat = 0.7F;
/*  30 */     this.initialHeight = h;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChimneyOpeningHeight(float nchimneyOpeningHeight) {
/*  40 */     this.chimneyOpeningHeight = nchimneyOpeningHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxH(float nmaxH) {
/*  50 */     this.maxH = nmaxH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeat(float heat) {
/*  55 */     this.heat = heat;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  64 */     float alpha, xPos = getXValue();
/*  65 */     float yPos = getYValue();
/*  66 */     float hPos = getHValue();
/*     */     
/*  68 */     float age = getAge();
/*     */     
/*  70 */     getSize().setValue(age * 3.0F + 0.3F + 0.1F * ((this.world.getWeather()).windForce + 0.5F));
/*     */     
/*  72 */     this.ha = (float)(this.ha + this.heat * 0.001D + 0.0015D);
/*  73 */     hPos += this.ha;
/*     */     
/*  75 */     if (this.chimneyOpeningHeight < hPos) {
/*     */       
/*  77 */       double hCoeff = Math.pow(((hPos - this.initialHeight) / 10.0F), 0.27D) * 0.00800000037997961D;
/*  78 */       this.xa = (float)(this.xa + (this.world.getWeather()).xWind * hCoeff);
/*  79 */       this.ya = (float)(this.ya + (this.world.getWeather()).yWind * hCoeff);
/*     */     } 
/*     */     
/*  82 */     this.xa = (float)(this.xa * 0.99D);
/*  83 */     this.ya = (float)(this.ya * 0.99D);
/*  84 */     this.ha = (float)(this.ha * 0.99D);
/*     */     
/*  86 */     xPos += this.xa;
/*  87 */     yPos += this.ya;
/*     */     
/*  89 */     if (this.maxH > 0.0F && hPos + this.ha > this.maxH)
/*     */     {
/*  91 */       return false;
/*     */     }
/*     */     
/*  94 */     this.heat *= 0.95F;
/*     */     
/*  96 */     setXValue(xPos);
/*  97 */     setYValue(yPos);
/*  98 */     setHValue(hPos);
/*     */     
/* 100 */     float br = age;
/* 101 */     getR().setValue(br * 0.4F + 0.6F);
/* 102 */     getG().setValue(br * 0.4F + 0.6F);
/* 103 */     getB().setValue(br * 0.4F + 0.6F);
/*     */ 
/*     */     
/* 106 */     if (age > 0.5F) {
/*     */ 
/*     */       
/* 109 */       alpha = 2.0F - age * 2.0F;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 114 */       alpha = (age > 0.5F) ? 1.0F : (age * 2.0F);
/*     */     } 
/* 116 */     getA().setValue(alpha * 0.8F);
/*     */     
/* 118 */     return super.gameTick();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\SmokeParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */