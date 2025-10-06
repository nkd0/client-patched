/*     */ package com.wurmonline.client.renderer.terrain.decorator;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.math.WMath;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DecorationLeanBuffer
/*     */ {
/*     */   private static final int MAP_SIZE = 16;
/*     */   private static final float CHUNK_SIZE = 1.0F;
/*     */   private final IFloat[] xLeans;
/*     */   private final IFloat[] yLeans;
/*     */   private float[] xLeansA;
/*     */   private float[] yLeansA;
/*     */   private float[] xLeansAA;
/*     */   private float[] yLeansAA;
/*     */   private float[] xLeansAA2;
/*     */   private float[] yLeansAA2;
/*     */   private World world;
/*     */   
/*     */   public DecorationLeanBuffer(World world) {
/*  28 */     this.world = world;
/*     */     
/*  30 */     this.xLeans = new IFloat[256];
/*  31 */     this.yLeans = new IFloat[256];
/*     */     
/*  33 */     this.xLeansA = new float[256];
/*  34 */     this.yLeansA = new float[256];
/*     */     
/*  36 */     this.xLeansAA = new float[256];
/*  37 */     this.yLeansAA = new float[256];
/*     */     
/*  39 */     this.xLeansAA2 = new float[256];
/*  40 */     this.yLeansAA2 = new float[256];
/*     */     
/*  42 */     for (int i = 0; i < 256; i++) {
/*     */       
/*  44 */       this.xLeans[i] = new IFloat();
/*  45 */       this.yLeans[i] = new IFloat();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getXLean(float x, float y, float alpha) {
/*  51 */     x /= 1.0F;
/*  52 */     y /= 1.0F;
/*     */     
/*  54 */     int xChunk = WMath.floor(x);
/*  55 */     int yChunk = WMath.floor(y);
/*     */     
/*  57 */     x -= xChunk;
/*  58 */     y -= yChunk;
/*     */     
/*  60 */     int x0 = xChunk + 0 & 0xF;
/*  61 */     int x1 = xChunk + 1 & 0xF;
/*     */     
/*  63 */     int y0 = yChunk + 0 & 0xF;
/*  64 */     int y1 = yChunk + 1 & 0xF;
/*     */     
/*  66 */     float l0 = this.xLeans[x0 + y0 * 16].getValue(alpha) * x + this.xLeans[x1 + y0 * 16].getValue(alpha) * (1.0F - x);
/*  67 */     float l1 = this.xLeans[x0 + y1 * 16].getValue(alpha) * x + this.xLeans[x1 + y1 * 16].getValue(alpha) * (1.0F - x);
/*     */     
/*  69 */     return l0 * y + l1 * (1.0F - y);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getYLean(float x, float y, float alpha) {
/*  74 */     x /= 1.0F;
/*  75 */     y /= 1.0F;
/*     */     
/*  77 */     int xChunk = WMath.floor(x);
/*  78 */     int yChunk = WMath.floor(y);
/*     */     
/*  80 */     x -= xChunk;
/*  81 */     y -= yChunk;
/*     */     
/*  83 */     int x0 = xChunk + 0 & 0xF;
/*  84 */     int x1 = xChunk + 1 & 0xF;
/*     */     
/*  86 */     int y0 = yChunk + 0 & 0xF;
/*  87 */     int y1 = yChunk + 1 & 0xF;
/*     */     
/*  89 */     float l0 = this.yLeans[x0 + y0 * 16].getValue(alpha) * x + this.yLeans[x1 + y0 * 16].getValue(alpha) * (1.0F - x);
/*  90 */     float l1 = this.yLeans[x0 + y1 * 16].getValue(alpha) * x + this.yLeans[x1 + y1 * 16].getValue(alpha) * (1.0F - x);
/*     */     
/*  92 */     return l0 * y + l1 * (1.0F - y);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  97 */     for (int i = 0; i < 256; i++) {
/*     */       
/*  99 */       float windPow = (float)Math.random() * 0.1F;
/*     */       
/* 101 */       this.xLeansAA[i] = this.xLeansAA[i] + (this.world.getWeather()).xWind * windPow;
/* 102 */       this.yLeansAA[i] = this.yLeansAA[i] + (this.world.getWeather()).yWind * windPow;
/*     */       
/* 104 */       this.xLeansAA[i] = this.xLeansAA[i] * 0.91F;
/* 105 */       this.yLeansAA[i] = this.yLeansAA[i] * 0.91F;
/*     */       
/* 107 */       this.xLeansA[i] = this.xLeansA[i] * 0.95F;
/* 108 */       this.yLeansA[i] = this.yLeansA[i] * 0.95F;
/*     */       
/* 110 */       float xl = this.xLeans[i].getValue();
/* 111 */       float yl = this.yLeans[i].getValue();
/*     */       
/* 113 */       this.xLeansA[i] = this.xLeansA[i] - xl / 10.0F;
/* 114 */       this.yLeansA[i] = this.yLeansA[i] - yl / 10.0F;
/*     */       
/* 116 */       this.xLeansA[i] = this.xLeansA[i] + this.xLeansAA[i] / 6.0F;
/* 117 */       this.yLeansA[i] = this.yLeansA[i] + this.yLeansAA[i] / 6.0F;
/*     */       
/* 119 */       this.xLeans[i].setValue(xl * 0.9F + this.xLeansA[i]);
/* 120 */       this.yLeans[i].setValue(yl * 0.9F + this.yLeansA[i]);
/*     */       
/* 122 */       this.xLeansAA2[i] = this.xLeansA[i];
/* 123 */       this.yLeansAA2[i] = this.yLeansA[i];
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\DecorationLeanBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */