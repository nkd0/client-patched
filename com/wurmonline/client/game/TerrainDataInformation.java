/*     */ package com.wurmonline.client.game;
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
/*     */ public final class TerrainDataInformation
/*     */ {
/*     */   private final byte tileType;
/*     */   private final float dominationPercent;
/*     */   private final boolean inWater;
/*     */   private final boolean nearWater;
/*     */   private final float tileHeight;
/*     */   private final float maxHeight;
/*     */   
/*     */   public TerrainDataInformation(byte _tileType, float _dominationPercent, float _tileHeight, boolean _inWater, boolean _nearWater, float _maxHeight) {
/*  30 */     this.tileType = _tileType;
/*  31 */     this.dominationPercent = _dominationPercent;
/*  32 */     this.inWater = _inWater;
/*  33 */     this.nearWater = _nearWater;
/*  34 */     this.tileHeight = _tileHeight;
/*  35 */     this.maxHeight = _maxHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDominationPercent() {
/*  40 */     return this.dominationPercent;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getTileType() {
/*  45 */     return this.tileType;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMaxHeight() {
/*  50 */     return this.maxHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInWater() {
/*  55 */     return this.inWater;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isNearWater() {
/*  60 */     return this.nearWater;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTileHeight() {
/*  65 */     return this.tileHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  74 */     int prime = 31;
/*  75 */     int result = 1;
/*  76 */     result = 31 * result + Float.floatToIntBits(this.dominationPercent);
/*  77 */     result = 31 * result + (this.inWater ? 1231 : 1237);
/*  78 */     result = 31 * result + (this.nearWater ? 1231 : 1237);
/*  79 */     result = 31 * result + this.tileType;
/*  80 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/*  89 */     if (this == obj)
/*  90 */       return true; 
/*  91 */     if (obj == null)
/*  92 */       return false; 
/*  93 */     if (!(obj instanceof TerrainDataInformation))
/*  94 */       return false; 
/*  95 */     TerrainDataInformation other = (TerrainDataInformation)obj;
/*  96 */     if (Float.floatToIntBits(this.dominationPercent) != Float.floatToIntBits(other.dominationPercent))
/*  97 */       return false; 
/*  98 */     if (this.inWater != other.inWater)
/*  99 */       return false; 
/* 100 */     if (this.nearWater != other.nearWater)
/* 101 */       return false; 
/* 102 */     if (this.tileType != other.tileType)
/* 103 */       return false; 
/* 104 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TerrainDataInformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */