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
/*     */ final class CompressorAlpha
/*     */ {
/*  33 */   private final int[] swapped = new int[16];
/*     */   
/*  35 */   private final int[] codes5 = new int[8];
/*  36 */   private final int[] codes7 = new int[8];
/*     */   
/*  38 */   private final int[] indices5 = new int[16];
/*  39 */   private final int[] indices7 = new int[16];
/*     */   
/*  41 */   private final int[] codes = new int[8];
/*  42 */   private final int[] indices = new int[16];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void compressAlphaDxt3(byte[] rgba, int mask, byte[] block, int offset) {
/*  48 */     for (int i = 0; i < 8; i++) {
/*     */       
/*  50 */       float alpha1 = (rgba[8 * i + 3] & 0xFF) * 0.05882353F;
/*  51 */       float alpha2 = (rgba[8 * i + 7] & 0xFF) * 0.05882353F;
/*  52 */       int quant1 = Math.round(alpha1);
/*  53 */       int quant2 = Math.round(alpha2);
/*     */ 
/*     */       
/*  56 */       int bit1 = 1 << 2 * i;
/*  57 */       int bit2 = 1 << 2 * i + 1;
/*  58 */       if ((mask & bit1) == 0)
/*  59 */         quant1 = 0; 
/*  60 */       if ((mask & bit2) == 0) {
/*  61 */         quant2 = 0;
/*     */       }
/*     */       
/*  64 */       block[offset + i] = (byte)(quant1 | quant2 << 4);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void decompressAlphaDxt3(byte[] rgba, byte[] block, int offset) {
/*  70 */     for (int i = 0; i < 8; i++) {
/*     */       
/*  72 */       int quant = block[offset + i] & 0xFF;
/*     */ 
/*     */       
/*  75 */       int lo = quant & 0xF;
/*  76 */       int hi = quant & 0xF0;
/*     */ 
/*     */       
/*  79 */       rgba[8 * i + 3] = (byte)(lo | lo << 4);
/*  80 */       rgba[8 * i + 7] = (byte)(hi | hi >> 4);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int fitCodes(byte[] rgba, int mask, int[] codes, int[] indices) {
/*  86 */     int err = 0;
/*  87 */     for (int i = 0; i < 16; i++) {
/*     */       
/*  89 */       int bit = 1 << i;
/*  90 */       if ((mask & bit) == 0) {
/*     */         
/*  92 */         indices[i] = 0;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/*  97 */         int value = rgba[4 * i + 3] & 0xFF;
/*  98 */         int least = Integer.MAX_VALUE;
/*  99 */         int index = 0;
/* 100 */         for (int j = 0; j < 8; j++) {
/*     */           
/* 102 */           int dist = value - codes[j];
/* 103 */           dist *= dist;
/*     */ 
/*     */           
/* 106 */           if (dist < least) {
/* 107 */             least = dist;
/* 108 */             index = j;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 113 */         indices[i] = index;
/* 114 */         err += least;
/*     */       } 
/*     */     } 
/*     */     
/* 118 */     return err;
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeAlphaBlock(int alpha0, int alpha1, int[] indices, byte[] block, int offset) {
/* 123 */     block[offset + 0] = (byte)alpha0;
/* 124 */     block[offset + 1] = (byte)alpha1;
/*     */ 
/*     */     
/* 127 */     int src = 0;
/* 128 */     int dest = 2;
/* 129 */     for (int i = 0; i < 2; i++) {
/*     */       
/* 131 */       int value = 0; int j;
/* 132 */       for (j = 0; j < 8; j++) {
/* 133 */         int index = indices[src++];
/* 134 */         value |= index << 3 * j;
/*     */       } 
/*     */ 
/*     */       
/* 138 */       for (j = 0; j < 3; j++) {
/* 139 */         block[offset + dest++] = (byte)(value >> 8 * j & 0xFF);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void writeAlphaBlock5(int alpha0, int alpha1, int[] indices, byte[] block, int offset) {
/* 145 */     if (alpha0 > alpha1) {
/*     */       
/* 147 */       for (int i = 0; i < 16; i++) {
/* 148 */         int index = indices[i];
/* 149 */         if (index == 0) {
/* 150 */           this.swapped[i] = 1;
/* 151 */         } else if (index == 1) {
/* 152 */           this.swapped[i] = 0;
/* 153 */         } else if (index <= 5) {
/* 154 */           this.swapped[i] = 7 - index;
/*     */         } else {
/* 156 */           this.swapped[i] = index;
/*     */         } 
/*     */       } 
/*     */       
/* 160 */       writeAlphaBlock(alpha1, alpha0, this.swapped, block, offset);
/*     */     } else {
/*     */       
/* 163 */       writeAlphaBlock(alpha0, alpha1, indices, block, offset);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeAlphaBlock7(int alpha0, int alpha1, int[] indices, byte[] block, int offset) {
/* 169 */     if (alpha0 < alpha1) {
/*     */       
/* 171 */       for (int i = 0; i < 16; i++) {
/* 172 */         int index = indices[i];
/* 173 */         if (index == 0) {
/* 174 */           this.swapped[i] = 1;
/* 175 */         } else if (index == 1) {
/* 176 */           this.swapped[i] = 0;
/*     */         } else {
/* 178 */           this.swapped[i] = 9 - index;
/*     */         } 
/*     */       } 
/*     */       
/* 182 */       writeAlphaBlock(alpha1, alpha0, this.swapped, block, offset);
/*     */     } else {
/*     */       
/* 185 */       writeAlphaBlock(alpha0, alpha1, indices, block, offset);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void compressAlphaDxt5(byte[] rgba, int mask, byte[] block, int offset) {
/* 191 */     int min5 = 255;
/* 192 */     int max5 = 0;
/* 193 */     int min7 = 255;
/* 194 */     int max7 = 0; int i;
/* 195 */     for (i = 0; i < 16; i++) {
/*     */       
/* 197 */       int bit = 1 << i;
/* 198 */       if ((mask & bit) != 0) {
/*     */ 
/*     */ 
/*     */         
/* 202 */         int value = rgba[4 * i + 3] & 0xFF;
/* 203 */         if (value < min7)
/* 204 */           min7 = value; 
/* 205 */         if (value > max7)
/* 206 */           max7 = value; 
/* 207 */         if (value != 0 && value < min5)
/* 208 */           min5 = value; 
/* 209 */         if (value != 255 && value > max5) {
/* 210 */           max5 = value;
/*     */         }
/*     */       } 
/*     */     } 
/* 214 */     if (min5 > max5)
/* 215 */       min5 = max5; 
/* 216 */     if (min7 > max7) {
/* 217 */       min7 = max7;
/*     */     }
/*     */     
/* 220 */     if (max5 - min5 < 5)
/* 221 */       max5 = Math.min(min5 + 5, 255); 
/* 222 */     if (max5 - min5 < 5) {
/* 223 */       min5 = Math.max(0, max5 - 5);
/*     */     }
/* 225 */     if (max7 - min7 < 7)
/* 226 */       max7 = Math.min(min7 + 7, 255); 
/* 227 */     if (max7 - min7 < 7) {
/* 228 */       min7 = Math.max(0, max7 - 7);
/*     */     }
/*     */     
/* 231 */     this.codes5[0] = min5;
/* 232 */     this.codes5[1] = max5;
/* 233 */     for (i = 1; i < 5; i++)
/* 234 */       this.codes5[1 + i] = ((5 - i) * min5 + i * max5) / 5; 
/* 235 */     this.codes5[6] = 0;
/* 236 */     this.codes5[7] = 255;
/*     */ 
/*     */     
/* 239 */     this.codes7[0] = min7;
/* 240 */     this.codes7[1] = max7;
/* 241 */     for (i = 1; i < 7; i++) {
/* 242 */       this.codes7[1 + i] = ((7 - i) * min7 + i * max7) / 7;
/*     */     }
/*     */     
/* 245 */     int err5 = fitCodes(rgba, mask, this.codes5, this.indices5);
/* 246 */     int err7 = fitCodes(rgba, mask, this.codes7, this.indices7);
/*     */ 
/*     */     
/* 249 */     if (err5 <= err7) {
/* 250 */       writeAlphaBlock5(min5, max5, this.indices5, block, offset);
/*     */     } else {
/* 252 */       writeAlphaBlock7(min7, max7, this.indices7, block, offset);
/*     */     } 
/*     */   }
/*     */   
/*     */   void decompressAlphaDxt5(byte[] rgba, byte[] block, int offset) {
/* 257 */     int alpha0 = block[offset + 0] & 0xFF;
/* 258 */     int alpha1 = block[offset + 1] & 0xFF;
/*     */ 
/*     */     
/* 261 */     this.codes[0] = alpha0;
/* 262 */     this.codes[1] = alpha1;
/* 263 */     if (alpha0 <= alpha1) {
/*     */       
/* 265 */       for (int j = 1; j < 5; j++)
/* 266 */         this.codes[1 + j] = ((5 - j) * alpha0 + j * alpha1) / 5; 
/* 267 */       this.codes[6] = 0;
/* 268 */       this.codes[7] = 255;
/*     */     } else {
/*     */       
/* 271 */       for (int j = 1; j < 7; j++) {
/* 272 */         this.codes[1 + j] = ((7 - j) * alpha0 + j * alpha1) / 7;
/*     */       }
/*     */     } 
/*     */     
/* 276 */     int src = 2;
/* 277 */     int dest = 0; int i;
/* 278 */     for (i = 0; i < 2; i++) {
/*     */       
/* 280 */       int value = 0; int j;
/* 281 */       for (j = 0; j < 3; j++) {
/* 282 */         int b = block[offset + src++] & 0xFF;
/* 283 */         value |= b << 8 * j;
/*     */       } 
/*     */ 
/*     */       
/* 287 */       for (j = 0; j < 8; j++) {
/* 288 */         int index = value >> 3 * j & 0x7;
/* 289 */         this.indices[dest++] = index;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 294 */     for (i = 0; i < 16; i++)
/* 295 */       rgba[4 * i + 3] = (byte)this.codes[this.indices[i]]; 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\CompressorAlpha.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */