/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.timing.IRotFloat;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PlayerPosition
/*     */   implements SoundListener
/*     */ {
/*  15 */   final IRotFloat xRot = new IRotFloat(0.0F);
/*  16 */   final IFloat yRot = new IFloat(0.0F);
/*     */   
/*  18 */   final IFloat xPos = new IFloat(0.0F);
/*  19 */   final IFloat yPos = new IFloat(0.0F);
/*  20 */   final IFloat hPos = new IFloat(0.0F);
/*     */   
/*     */   private float x;
/*     */   
/*     */   private float y;
/*     */   
/*     */   private float h;
/*  27 */   private int tileX = 0;
/*  28 */   private int tileY = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int layer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   PlayerPosition(float aX, float aY, float aH, int aI, float aRot) {
/*  42 */     this.xPos.reallySetValue(aX);
/*  43 */     this.x = aX;
/*     */     
/*  45 */     this.yPos.reallySetValue(aY);
/*  46 */     this.y = aY;
/*     */     
/*  48 */     this.hPos.reallySetValue(aH);
/*  49 */     this.h = aH;
/*     */     
/*  51 */     this.xRot.reallySetValue(aRot);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PlayerPosition() {
/*  60 */     this.layer = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean moveFast() {
/*  65 */     this.xPos.reallySetValue(this.x);
/*  66 */     this.yPos.reallySetValue(this.y);
/*  67 */     this.hPos.reallySetValue(this.h);
/*  68 */     if ((int)this.x / 4 != this.tileX || (int)this.y / 4 != this.tileY) {
/*     */       
/*  70 */       this.tileX = (int)this.x / 4;
/*  71 */       this.tileY = (int)this.y / 4;
/*  72 */       return true;
/*     */     } 
/*  74 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotateX(float newXRot) {
/*  79 */     this.xRot.reallySetValue(newXRot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean move() {
/*  84 */     this.xPos.setValue(this.x);
/*  85 */     this.yPos.setValue(this.y);
/*  86 */     this.hPos.setValue(this.h);
/*  87 */     if ((int)this.x / 4 != this.tileX || (int)this.y / 4 != this.tileY) {
/*     */       
/*  89 */       this.tileX = (int)this.x / 4;
/*  90 */       this.tileY = (int)this.y / 4;
/*  91 */       return true;
/*     */     } 
/*  93 */     return false;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getX() {
/* 139 */     return this.x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setX(float aX) {
/* 147 */     this.x = aX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getY() {
/* 155 */     return this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setY(float aY) {
/* 163 */     this.y = aY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getH() {
/* 171 */     return this.h;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setH(float aH) {
/* 179 */     this.h = aH;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTileX() {
/* 187 */     return this.tileX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTileY() {
/* 195 */     return this.tileY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLayer() {
/* 203 */     return this.layer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLayer(int aLayer) {
/* 212 */     this.layer = aLayer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getH(float alpha) {
/* 218 */     return this.hPos.getValue(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getY(float alpha) {
/* 224 */     return this.yPos.getValue(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getX(float alpha) {
/* 230 */     return this.xPos.getValue(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getXDelta(float alpha) {
/* 236 */     return this.xPos.getDelta();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getYDelta(float alpha) {
/* 242 */     return this.yPos.getDelta();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHDelta(float alpha) {
/* 248 */     return this.hPos.getDelta();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getXRot(float alpha) {
/* 254 */     return this.xRot.getValue(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getYRot(float alpha) {
/* 260 */     return this.yRot.getValue(alpha);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\PlayerPosition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */