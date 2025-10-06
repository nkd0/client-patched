/*     */ package com.github.memo33.jsquish;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ final class ColourBlock
/*     */ {
/*  36 */   private final int[] remapped = new int[16];
/*  37 */   private final int[] indices = new int[16];
/*  38 */   private final int[] codes = new int[16];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static int gammaColour(float colour, float scale) {
/*  44 */     return Math.round(scale * colour);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int floatTo565(Vec colour) {
/*  49 */     int r = Math.round(31.0F * colour.x());
/*  50 */     int g = Math.round(63.0F * colour.y());
/*  51 */     int b = Math.round(31.0F * colour.z());
/*     */ 
/*     */     
/*  54 */     return r << 11 | g << 5 | b;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void writeColourBlock(int a, int b, int[] indices, byte[] block, int offset) {
/*  59 */     block[offset + 0] = (byte)(a & 0xFF);
/*  60 */     block[offset + 1] = (byte)(a >> 8);
/*  61 */     block[offset + 2] = (byte)(b & 0xFF);
/*  62 */     block[offset + 3] = (byte)(b >> 8);
/*     */ 
/*     */     
/*  65 */     for (int i = 0; i < 4; i++) {
/*  66 */       int index = 4 * i;
/*  67 */       block[offset + 4 + i] = (byte)(indices[index + 0] | indices[index + 1] << 2 | indices[index + 2] << 4 | indices[index + 3] << 6);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void writeColourBlock3(Vec start, Vec end, int[] indices, byte[] block, int offset) {
/*  73 */     int a = floatTo565(start);
/*  74 */     int b = floatTo565(end);
/*     */ 
/*     */     
/*  77 */     if (a <= b) {
/*     */       
/*  79 */       System.arraycopy(indices, 0, this.remapped, 0, 16);
/*     */     } else {
/*     */       
/*  82 */       int tmp = a;
/*  83 */       a = b;
/*  84 */       b = tmp;
/*  85 */       for (int i = 0; i < 16; i++) {
/*  86 */         if (indices[i] == 0) {
/*  87 */           this.remapped[i] = 1;
/*  88 */         } else if (indices[i] == 1) {
/*  89 */           this.remapped[i] = 0;
/*     */         } else {
/*  91 */           this.remapped[i] = indices[i];
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     writeColourBlock(a, b, this.remapped, block, offset);
/*     */   }
/*     */ 
/*     */   
/*     */   void writeColourBlock4(Vec start, Vec end, int[] indices, byte[] block, int offset) {
/* 101 */     int a = floatTo565(start);
/* 102 */     int b = floatTo565(end);
/*     */ 
/*     */ 
/*     */     
/* 106 */     if (a < b) {
/*     */       
/* 108 */       int tmp = a;
/* 109 */       a = b;
/* 110 */       b = tmp;
/* 111 */       for (int i = 0; i < 16; i++)
/* 112 */         this.remapped[i] = (indices[i] ^ 0x1) & 0x3; 
/* 113 */     } else if (a == b) {
/*     */       
/* 115 */       Arrays.fill(this.remapped, 0);
/*     */     } else {
/*     */       
/* 118 */       System.arraycopy(indices, 0, this.remapped, 0, 16);
/*     */     } 
/*     */ 
/*     */     
/* 122 */     writeColourBlock(a, b, this.remapped, block, offset);
/*     */   }
/*     */ 
/*     */   
/*     */   void decompressColour(byte[] rgba, byte[] block, int offset, boolean isDXT1) {
/* 127 */     int a = unpack565(block, offset, this.codes, 0);
/* 128 */     int b = unpack565(block, offset + 2, this.codes, 4);
/*     */     
/*     */     int i;
/* 131 */     for (i = 0; i < 3; i++) {
/* 132 */       int c = this.codes[i];
/* 133 */       int d = this.codes[4 + i];
/*     */       
/* 135 */       if (isDXT1 && a <= b) {
/* 136 */         this.codes[8 + i] = (c + d) / 2;
/* 137 */         this.codes[12 + i] = 0;
/*     */       } else {
/* 139 */         this.codes[8 + i] = (2 * c + d) / 3;
/* 140 */         this.codes[12 + i] = (c + 2 * d) / 3;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 145 */     this.codes[11] = 255;
/* 146 */     this.codes[15] = (isDXT1 && a <= b) ? 0 : 255;
/*     */ 
/*     */     
/* 149 */     for (i = 0; i < 4; i++) {
/* 150 */       int index = 4 * i;
/* 151 */       int packed = block[offset + 4 + i] & 0xFF;
/*     */       
/* 153 */       this.indices[index + 0] = packed & 0x3;
/* 154 */       this.indices[index + 1] = packed >> 2 & 0x3;
/* 155 */       this.indices[index + 2] = packed >> 4 & 0x3;
/* 156 */       this.indices[index + 3] = packed >> 6 & 0x3;
/*     */     } 
/*     */ 
/*     */     
/* 160 */     for (i = 0; i < 16; i++) {
/* 161 */       int index = 4 * this.indices[i];
/* 162 */       for (int j = 0; j < 4; j++) {
/* 163 */         rgba[4 * i + j] = (byte)this.codes[index + j];
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int unpack565(byte[] packed, int pOffset, int[] colour, int cOffset) {
/* 169 */     int value = packed[pOffset + 0] & 0xFF | (packed[pOffset + 1] & 0xFF) << 8;
/*     */ 
/*     */     
/* 172 */     int red = value >> 11 & 0x1F;
/* 173 */     int green = value >> 5 & 0x3F;
/* 174 */     int blue = value & 0x1F;
/*     */ 
/*     */     
/* 177 */     colour[cOffset + 0] = red << 3 | red >> 2;
/* 178 */     colour[cOffset + 1] = green << 2 | green >> 4;
/* 179 */     colour[cOffset + 2] = blue << 3 | blue >> 2;
/* 180 */     colour[cOffset + 3] = 255;
/*     */ 
/*     */     
/* 183 */     return value;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\ColourBlock.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */