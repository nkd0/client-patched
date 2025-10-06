/*     */ package com.wurmonline.client.renderer.particlesystem;
/*     */ 
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ 
/*     */ public class Smoke
/*     */   implements ParticleMover
/*     */ {
/*   8 */   Weather weather = Weather.getInstance();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class ColorHeight
/*     */   {
/*     */     float r;
/*     */ 
/*     */     
/*     */     float g;
/*     */ 
/*     */     
/*     */     float b;
/*     */ 
/*     */     
/*     */     float a;
/*     */ 
/*     */     
/*  27 */     float height = 0.0F;
/*  28 */     float sizedelta = 0.0F;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ColorHeight(float height, float r, float g, float b, float a, float speed, float sizedelta) {
/*  50 */       this.r = r;
/*  51 */       this.g = g;
/*  52 */       this.b = b;
/*  53 */       this.a = a;
/*  54 */       this.height = height;
/*  55 */       this.sizedelta = sizedelta;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*  60 */   static final ColorHeight[] rules = new ColorHeight[4];
/*     */   
/*     */   static {
/*  63 */     rules[0] = new ColorHeight(0.1F, 1.949F, 0.0F, 0.0F, 0.5F, 0.05F, -0.001F);
/*  64 */     rules[1] = new ColorHeight(0.2F, 0.949F, 0.396F, 0.133F, 0.5F, 0.05F, -0.001F);
/*  65 */     rules[2] = new ColorHeight(3.0F, 0.717F, 0.717F, 0.717F, 0.2F, 0.5F, 0.02F);
/*  66 */     rules[3] = new ColorHeight(5.0F, 0.717F, 0.717F, 0.717F, 0.1F, 0.5F, 0.02F);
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
/*     */   public void moveParticle(ParticleSystemParticle p) {
/*  79 */     float xPos = p.getXValue(0.0F);
/*  80 */     float yPos = p.getYValue(0.0F);
/*  81 */     float hPos = p.getHValue(0.0F);
/*  82 */     float size = p.getSize().getValue();
/*     */     
/*  84 */     xPos += p.getXSpeed();
/*  85 */     yPos += p.getYSpeed();
/*  86 */     hPos += p.getHSpeed();
/*     */ 
/*     */     
/*  89 */     xPos += this.weather.xWind;
/*  90 */     yPos += this.weather.yWind;
/*     */     
/*  92 */     p.setHValue(hPos);
/*  93 */     p.setXValue(xPos);
/*  94 */     p.setYValue(yPos);
/*  95 */     p.setRotationValue(p.getRotation().getValue() + p.getRotationSpeed());
/*     */ 
/*     */     
/*  98 */     for (int i = 0; i < rules.length; i++) {
/*     */       
/* 100 */       if (p.getHValue(0.0F) < (rules[i]).height) {
/*     */         
/* 102 */         p.getR().setValue((rules[i]).r);
/* 103 */         p.getG().setValue((rules[i]).g);
/* 104 */         p.getB().setValue((rules[i]).b);
/* 105 */         p.getA().setValue((rules[i]).a);
/* 106 */         size += (rules[i]).sizedelta;
/* 107 */         p.getSize().setValue(size);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\Smoke.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */