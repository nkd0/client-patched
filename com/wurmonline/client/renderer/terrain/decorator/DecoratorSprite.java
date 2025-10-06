/*     */ package com.wurmonline.client.renderer.terrain.decorator;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DecoratorSprite
/*     */   implements Comparable<DecoratorSprite>
/*     */ {
/*     */   private float x0;
/*     */   private float y0;
/*     */   private float x1;
/*     */   private float y1;
/*     */   private float xCenter;
/*     */   private float yCenter;
/*     */   private float spriteHeight;
/*     */   private float groundHeight0;
/*     */   private float groundHeight1;
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private float uTexOffs;
/*     */   private float vTexOffs;
/*     */   private float uSize;
/*     */   private float vSize;
/*     */   private boolean flipped;
/*  48 */   private float[] groundNormal0 = new float[3];
/*  49 */   private float[] groundNormal1 = new float[3];
/*     */ 
/*     */ 
/*     */   
/*     */   private float distance;
/*     */ 
/*     */ 
/*     */   
/*     */   private int subdivision;
/*     */ 
/*     */ 
/*     */   
/*     */   public float getX0() {
/*  62 */     return this.x0;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY0() {
/*  67 */     return this.y0;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX1() {
/*  72 */     return this.x1;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY1() {
/*  77 */     return this.y1;
/*     */   }
/*     */ 
/*     */   
/*     */   float getXCenter() {
/*  82 */     return this.xCenter;
/*     */   }
/*     */ 
/*     */   
/*     */   float getYCenter() {
/*  87 */     return this.yCenter;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float x0, float y0, float x1, float y1) {
/*  92 */     this.x0 = x0;
/*  93 */     this.y0 = y0;
/*  94 */     this.x1 = x1;
/*  95 */     this.y1 = y1;
/*     */   }
/*     */ 
/*     */   
/*     */   float getSpriteHeight() {
/* 100 */     return this.spriteHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSpriteHeight(float aH) {
/* 105 */     this.spriteHeight = aH;
/*     */   }
/*     */ 
/*     */   
/*     */   float getR() {
/* 110 */     return this.r;
/*     */   }
/*     */ 
/*     */   
/*     */   float getG() {
/* 115 */     return this.g;
/*     */   }
/*     */ 
/*     */   
/*     */   float getB() {
/* 120 */     return this.b;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b) {
/* 125 */     this.r = r;
/* 126 */     this.g = g;
/* 127 */     this.b = b;
/*     */   }
/*     */ 
/*     */   
/*     */   float getGroundHeight0() {
/* 132 */     return this.groundHeight0;
/*     */   }
/*     */ 
/*     */   
/*     */   float getGroundHeight1() {
/* 137 */     return this.groundHeight1;
/*     */   }
/*     */ 
/*     */   
/*     */   float[] getGroundNormal0() {
/* 142 */     return this.groundNormal0;
/*     */   }
/*     */ 
/*     */   
/*     */   float[] getGroundNormal1() {
/* 147 */     return this.groundNormal1;
/*     */   }
/*     */ 
/*     */   
/*     */   float getUTexOffs() {
/* 152 */     return this.uTexOffs;
/*     */   }
/*     */ 
/*     */   
/*     */   float getVTexOffs() {
/* 157 */     return this.vTexOffs;
/*     */   }
/*     */ 
/*     */   
/*     */   float getUSize() {
/* 162 */     return this.uSize;
/*     */   }
/*     */ 
/*     */   
/*     */   float getVSize() {
/* 167 */     return this.vSize;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean getFlipped() {
/* 172 */     return this.flipped;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFlipped(boolean isFlipped) {
/* 177 */     this.flipped = isFlipped;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTexCoords(float u0, float v0, float uSize, float vSize) {
/* 182 */     this.uTexOffs = u0;
/* 183 */     this.vTexOffs = v0;
/* 184 */     this.uSize = uSize;
/* 185 */     this.vSize = vSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSubdivision(int subdiv) {
/* 190 */     this.subdivision = subdiv;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSubdivision() {
/* 195 */     return this.subdivision;
/*     */   }
/*     */ 
/*     */   
/*     */   public void compile(World world) {
/* 200 */     this.xCenter = (this.x0 + this.x1) * 0.5F;
/* 201 */     this.yCenter = (this.y0 + this.y1) * 0.5F;
/*     */ 
/*     */     
/* 204 */     this.groundHeight0 = world.getNearTerrainBuffer().getInterpolatedHeight(this.x0, this.y0);
/* 205 */     this.groundHeight1 = world.getNearTerrainBuffer().getInterpolatedHeight(this.x1, this.y1);
/*     */     
/* 207 */     if (DecorationChunk.useShaders() && this.subdivision <= 1) {
/*     */       
/* 209 */       world.getNearTerrainBuffer().getNormal(this.x0, this.y0, this.groundNormal0);
/* 210 */       world.getNearTerrainBuffer().getNormal(this.x1, this.y1, this.groundNormal1);
/*     */     }
/*     */     else {
/*     */       
/* 214 */       this.groundNormal1[0] = 0.0F; this.groundNormal0[0] = 0.0F;
/* 215 */       this.groundNormal1[1] = 0.0F; this.groundNormal0[1] = 0.0F;
/* 216 */       this.groundNormal1[2] = 1.0F; this.groundNormal0[2] = 1.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setDistance(float distance) {
/* 222 */     this.distance = distance;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getDistance() {
/* 227 */     return this.distance;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(DecoratorSprite s) {
/* 233 */     if (this.distance > s.distance)
/* 234 */       return -1; 
/* 235 */     if (this.distance < s.distance)
/* 236 */       return 1; 
/* 237 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\DecoratorSprite.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */