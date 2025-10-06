/*     */ package com.github.memo33.jsquish;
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
/*     */ final class ColourSet
/*     */ {
/*     */   private int count;
/*  35 */   private final Vec[] points = new Vec[16];
/*  36 */   private final float[] weights = new float[16];
/*  37 */   private final int[] remap = new int[16];
/*     */   
/*     */   private boolean transparent;
/*     */   
/*     */   ColourSet() {
/*  42 */     for (int i = 0; i < this.points.length; i++) {
/*  43 */       this.points[i] = new Vec();
/*     */     }
/*     */   }
/*     */   
/*     */   void init(byte[] rgba, int mask, Squish.CompressionType type, boolean weightAlpha) {
/*  48 */     boolean isDXT1 = (type == Squish.CompressionType.DXT1);
/*     */     
/*  50 */     this.count = 0;
/*  51 */     this.transparent = false;
/*     */ 
/*     */     
/*  54 */     for (int i = 0; i < 16; i++) {
/*     */       
/*  56 */       int bit = 1 << i;
/*  57 */       if ((mask & bit) == 0) {
/*  58 */         this.remap[i] = -1;
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*  63 */       else if (isDXT1 && (rgba[4 * i + 3] & 0xFF) < 128) {
/*  64 */         this.remap[i] = -1;
/*  65 */         this.transparent = true;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/*  70 */         for (int j = 0;; j++) {
/*     */           
/*  72 */           if (j == i) {
/*     */             
/*  74 */             float r = (rgba[4 * i] & 0xFF) / 255.0F;
/*  75 */             float g = (rgba[4 * i + 1] & 0xFF) / 255.0F;
/*  76 */             float b = (rgba[4 * i + 2] & 0xFF) / 255.0F;
/*     */ 
/*     */             
/*  79 */             this.points[this.count].set(r, g, b);
/*     */             
/*  81 */             this.weights[this.count] = weightAlpha ? (((rgba[4 * i + 3] & 0xFF) + 1) / 256.0F) : 1.0F;
/*  82 */             this.remap[i] = this.count++;
/*     */             
/*     */             break;
/*     */           } 
/*     */           
/*  87 */           int oldbit = 1 << j;
/*  88 */           boolean match = ((mask & oldbit) != 0 && 
/*  89 */             rgba[4 * i] == rgba[4 * j] && 
/*  90 */             rgba[4 * i + 1] == rgba[4 * j + 1] && 
/*  91 */             rgba[4 * i + 2] == rgba[4 * j + 2] && (
/*  92 */             rgba[4 * j + 3] >= 128 || !isDXT1));
/*     */           
/*  94 */           if (match) {
/*     */             
/*  96 */             int index = this.remap[j];
/*     */ 
/*     */ 
/*     */             
/* 100 */             this.weights[index] = this.weights[index] + (weightAlpha ? (((rgba[4 * i + 3] & 0xFF) + 1) / 256.0F) : 1.0F);
/* 101 */             this.remap[i] = index;
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   } int getCount() {
/* 108 */     return this.count;
/*     */   } Vec[] getPoints() {
/* 110 */     return this.points;
/*     */   } float[] getWeights() {
/* 112 */     return this.weights;
/*     */   } boolean isTransparent() {
/* 114 */     return this.transparent;
/*     */   }
/*     */   void remapIndices(int[] source, int[] target) {
/* 117 */     for (int i = 0; i < 16; i++) {
/* 118 */       int j = this.remap[i];
/* 119 */       if (j == -1) {
/* 120 */         target[i] = 3;
/*     */       } else {
/* 122 */         target[i] = source[j];
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\ColourSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */