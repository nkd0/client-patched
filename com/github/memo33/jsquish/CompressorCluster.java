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
/*     */ final class CompressorCluster
/*     */   extends CompressorColourFit
/*     */ {
/*     */   private static final int MAX_ITERATIONS = 10;
/*  46 */   private final int[] indices = new int[16];
/*  47 */   private final int[] bestIndices = new int[16];
/*  48 */   private final int[] unordered = new int[16];
/*  49 */   private final int[] orders = new int[160];
/*     */   
/*  51 */   private final float[] alpha = new float[16];
/*  52 */   private final float[] beta = new float[16];
/*  53 */   private final float[] weights = new float[16];
/*  54 */   private final float[] weighted = new float[48];
/*     */   
/*     */   private final Squish.CompressionMetric metric;
/*     */   private final ColourBlock colourBlockWriter;
/*  58 */   private final Vec xxSum = new Vec();
/*     */   
/*     */   private Vec principle;
/*     */   private float totalBestError;
/*     */   
/*     */   CompressorCluster(ColourSet colours, Squish.CompressionType type, Squish.CompressionMetric metric, ColourBlock writer) {
/*  64 */     super(colours, type);
/*     */     
/*  66 */     this.metric = metric;
/*     */     
/*  68 */     this.colourBlockWriter = writer;
/*     */   }
/*     */ 
/*     */   
/*     */   void init() {
/*  73 */     this.totalBestError = Float.MAX_VALUE;
/*     */ 
/*     */     
/*  76 */     Matrix covariance = Matrix.computeWeightedCovariance(this.colours, null);
/*     */ 
/*     */     
/*  79 */     this.principle = Matrix.computePrincipleComponent(covariance);
/*     */   }
/*     */   
/*     */   void compress3(byte[] block, int offset) {
/*  83 */     int count = this.colours.getCount();
/*     */     
/*  85 */     Vec bestStart = new Vec(0.0F);
/*  86 */     Vec bestEnd = new Vec(0.0F);
/*  87 */     float bestError = this.totalBestError;
/*     */     
/*  89 */     Vec a = new Vec();
/*  90 */     Vec b = new Vec();
/*     */ 
/*     */     
/*  93 */     int[] canonical = constructOrderingAndCanonicalCluster(this.principle, 0, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     int bestIteration = 0;
/*  99 */     int iteration = 0;
/*     */     do {
/* 101 */       for (int m = 0; m < count; m++) {
/* 102 */         this.indices[m] = 0;
/* 103 */         this.alpha[m] = this.weights[m];
/* 104 */         this.beta[m] = 0.0F;
/*     */       } 
/* 106 */       for (int x = -canonical[1]; x <= canonical[0]; x++) {
/* 107 */         int i = canonical[0] - x;
/*     */         
/* 109 */         for (int j = i; j < count; j++) {
/* 110 */           this.indices[j] = 2;
/* 111 */           this.beta[j] = 0.5F * this.weights[j]; this.alpha[j] = 0.5F * this.weights[j];
/*     */         } 
/* 113 */         for (int y = -canonical[2]; y <= canonical[1] && y <= canonical[1] + x; y++) {
/* 114 */           int k = i + canonical[1] + x - y;
/*     */           
/* 116 */           if (k < count) {
/* 117 */             this.indices[k] = 1;
/* 118 */             this.alpha[k] = 0.0F;
/* 119 */             this.beta[k] = this.weights[k];
/*     */           } 
/*     */ 
/*     */           
/* 123 */           float error = solveLeastSquares(a, b);
/*     */ 
/*     */           
/* 126 */           if (error < bestError) {
/* 127 */             bestStart.set(a);
/* 128 */             bestEnd.set(b);
/* 129 */             System.arraycopy(this.indices, 0, this.bestIndices, 0, 16);
/* 130 */             bestError = error;
/* 131 */             bestIteration = iteration;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 137 */       if (bestIteration != iteration) {
/*     */         break;
/*     */       }
/*     */       
/* 141 */       if (++iteration == 10) {
/*     */         break;
/*     */       }
/*     */       
/* 145 */       canonical = constructOrderingAndCanonicalCluster(a.set(bestEnd).sub(bestStart), iteration, false);
/* 146 */     } while (canonical != null);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     if (bestError < this.totalBestError) {
/*     */       
/* 153 */       int order = 16 * bestIteration;
/*     */       
/* 155 */       for (int i = 0; i < count; i++)
/* 156 */         this.unordered[this.orders[order + i]] = this.bestIndices[i]; 
/* 157 */       this.colours.remapIndices(this.unordered, this.bestIndices);
/*     */ 
/*     */       
/* 160 */       this.colourBlockWriter.writeColourBlock3(bestStart, bestEnd, this.bestIndices, block, offset);
/*     */ 
/*     */       
/* 163 */       this.totalBestError = bestError;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void compress4(byte[] block, int offset) {
/* 169 */     int count = this.colours.getCount();
/*     */     
/* 171 */     Vec bestStart = new Vec(0.0F);
/* 172 */     Vec bestEnd = new Vec(0.0F);
/* 173 */     float bestError = this.totalBestError;
/*     */     
/* 175 */     Vec start = new Vec();
/* 176 */     Vec end = new Vec();
/*     */ 
/*     */     
/* 179 */     int[] canonical = constructOrderingAndCanonicalCluster(this.principle, 0, true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     int bestIteration = 0;
/* 185 */     int iteration = 0;
/*     */     do {
/* 187 */       for (int m = 0; m < count; m++) {
/* 188 */         this.indices[m] = 0;
/* 189 */         this.alpha[m] = this.weights[m];
/* 190 */         this.beta[m] = 0.0F;
/*     */       } 
/* 192 */       for (int x = -canonical[1]; x <= canonical[0]; x++) {
/* 193 */         int i = canonical[0] - x;
/*     */         
/* 195 */         for (int j = i; j < count; j++) {
/* 196 */           this.indices[j] = 2;
/* 197 */           this.alpha[j] = 0.6666667F * this.weights[j];
/* 198 */           this.beta[j] = 0.33333334F * this.weights[j];
/*     */         } 
/* 200 */         for (int y = -canonical[2]; y <= canonical[1] && y <= canonical[1] + x; y++) {
/* 201 */           int k = i + canonical[1] + x - y;
/*     */           
/* 203 */           for (int n = k; n < count; n++) {
/* 204 */             this.indices[n] = 3;
/* 205 */             this.alpha[n] = 0.33333334F * this.weights[n];
/* 206 */             this.beta[n] = 0.6666667F * this.weights[n];
/*     */           } 
/* 208 */           for (int z = -canonical[3]; z <= canonical[2] && z <= canonical[2] + y; z++) {
/* 209 */             int i1 = k + canonical[2] + y - z;
/*     */             
/* 211 */             if (i1 < count) {
/* 212 */               this.indices[i1] = 1;
/* 213 */               this.alpha[i1] = 0.0F;
/* 214 */               this.beta[i1] = this.weights[i1];
/*     */             } 
/*     */ 
/*     */             
/* 218 */             float error = solveLeastSquares(start, end);
/*     */ 
/*     */             
/* 221 */             if (error < bestError) {
/* 222 */               bestStart.set(start);
/* 223 */               bestEnd.set(end);
/* 224 */               System.arraycopy(this.indices, 0, this.bestIndices, 0, 16);
/* 225 */               bestError = error;
/* 226 */               bestIteration = iteration;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 233 */       if (bestIteration != iteration) {
/*     */         break;
/*     */       }
/*     */       
/* 237 */       iteration++;
/* 238 */       if (iteration == 10) {
/*     */         break;
/*     */       }
/*     */       
/* 242 */       canonical = constructOrderingAndCanonicalCluster(start.set(bestEnd).sub(bestStart), iteration, true);
/* 243 */     } while (canonical != null);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 248 */     if (bestError < this.totalBestError) {
/*     */       
/* 250 */       int order = 16 * bestIteration;
/* 251 */       for (int i = 0; i < count; i++)
/* 252 */         this.unordered[this.orders[order + i]] = this.bestIndices[i]; 
/* 253 */       this.colours.remapIndices(this.unordered, this.bestIndices);
/*     */ 
/*     */       
/* 256 */       this.colourBlockWriter.writeColourBlock4(bestStart, bestEnd, this.bestIndices, block, offset);
/*     */ 
/*     */       
/* 259 */       this.totalBestError = bestError;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int[] constructOrderingAndCanonicalCluster(Vec axis, int iteration, boolean isComp4) {
/* 266 */     int count = this.colours.getCount();
/* 267 */     Vec[] values = this.colours.getPoints();
/*     */ 
/*     */     
/* 270 */     float[] dps = new float[16];
/* 271 */     int order = 16 * iteration; int i;
/* 272 */     for (i = 0; i < count; i++) {
/* 273 */       dps[i] = values[i].dot(axis);
/* 274 */       this.orders[order + i] = i;
/*     */     } 
/*     */ 
/*     */     
/* 278 */     for (i = 0; i < count; i++) {
/* 279 */       for (int m = i; m > 0 && dps[m] < dps[m - 1]; m--) {
/* 280 */         float tmpF = dps[m];
/* 281 */         dps[m] = dps[m - 1];
/* 282 */         dps[m - 1] = tmpF;
/*     */         
/* 284 */         int tmpI = this.orders[order + m];
/* 285 */         this.orders[order + m] = this.orders[order + m - 1];
/* 286 */         this.orders[order + m - 1] = tmpI;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 291 */     for (int it = 0; it < iteration; it++) {
/* 292 */       int prev = 16 * it;
/* 293 */       boolean same = true;
/* 294 */       for (int m = 0; m < count; m++) {
/* 295 */         if (this.orders[order + m] != this.orders[prev + m]) {
/* 296 */           same = false;
/*     */           break;
/*     */         } 
/*     */       } 
/* 300 */       if (same) {
/* 301 */         return null;
/*     */       }
/*     */     } 
/*     */     
/* 305 */     Vec[] points = this.colours.getPoints();
/* 306 */     float[] cWeights = this.colours.getWeights();
/* 307 */     this.xxSum.set(0.0F);
/*     */     
/* 309 */     for (int k = 0, j = 0; k < count; k++, j += 3) {
/* 310 */       int p = this.orders[order + k];
/*     */       
/* 312 */       float weight = cWeights[p];
/* 313 */       Vec point = points[p];
/*     */       
/* 315 */       this.weights[k] = weight;
/*     */       
/* 317 */       float wX = weight * point.x();
/* 318 */       float wY = weight * point.y();
/* 319 */       float wZ = weight * point.z();
/*     */       
/* 321 */       this.xxSum.add(wX * wX, wY * wY, wZ * wZ);
/*     */       
/* 323 */       this.weighted[j + 0] = wX;
/* 324 */       this.weighted[j + 1] = wY;
/* 325 */       this.weighted[j + 2] = wZ;
/*     */     } 
/* 327 */     return canonicalCluster(dps, count, isComp4);
/*     */   }
/*     */   
/*     */   private static int[] canonicalCluster(float[] dps, int count, boolean isComp4) {
/* 331 */     int[] cluster = new int[isComp4 ? 4 : 3];
/* 332 */     if (count == 0) return cluster;
/*     */ 
/*     */ 
/*     */     
/* 336 */     float a = dps[0];
/* 337 */     float b = dps[count - 1];
/*     */     
/* 339 */     (new float[4])[0] = (3.0F * a + b) / 4.0F; (new float[4])[1] = (a + b) / 2.0F; (new float[4])[2] = (a + 3.0F * b) / 4.0F; (new float[4])[3] = b;
/* 340 */     (new float[3])[0] = (2.0F * a + b) / 3.0F; (new float[3])[1] = (a + 2.0F * b) / 3.0F; (new float[3])[2] = b; float[] c = isComp4 ? new float[4] : new float[3];
/* 341 */     for (int i = 0, j = 0; i < count; i++) {
/* 342 */       while (dps[i] > c[j])
/* 343 */         j++; 
/* 344 */       cluster[j] = cluster[j] + 1;
/*     */     } 
/* 346 */     return cluster;
/*     */   }
/*     */   
/*     */   private float solveLeastSquares(Vec start, Vec end) {
/* 350 */     int count = this.colours.getCount();
/*     */     
/* 352 */     float alpha2_sum = 0.0F;
/* 353 */     float beta2_sum = 0.0F;
/* 354 */     float alphabeta_sum = 0.0F;
/*     */     
/* 356 */     float alphax_sumX = 0.0F;
/* 357 */     float alphax_sumY = 0.0F;
/* 358 */     float alphax_sumZ = 0.0F;
/*     */     
/* 360 */     float betax_sumX = 0.0F;
/* 361 */     float betax_sumY = 0.0F;
/* 362 */     float betax_sumZ = 0.0F;
/*     */ 
/*     */     
/* 365 */     for (int i = 0, j = 0; i < count; i++, j += 3) {
/* 366 */       float a = this.alpha[i];
/* 367 */       float b = this.beta[i];
/*     */       
/* 369 */       alpha2_sum += a * a;
/* 370 */       beta2_sum += b * b;
/* 371 */       alphabeta_sum += a * b;
/*     */       
/* 373 */       alphax_sumX += this.weighted[j + 0] * a;
/* 374 */       alphax_sumY += this.weighted[j + 1] * a;
/* 375 */       alphax_sumZ += this.weighted[j + 2] * a;
/*     */       
/* 377 */       betax_sumX += this.weighted[j + 0] * b;
/* 378 */       betax_sumY += this.weighted[j + 1] * b;
/* 379 */       betax_sumZ += this.weighted[j + 2] * b;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 386 */     if (beta2_sum == 0.0F) {
/* 387 */       float rcp = 1.0F / alpha2_sum;
/*     */       
/* 389 */       aX = alphax_sumX * rcp;
/* 390 */       aY = alphax_sumY * rcp;
/* 391 */       aZ = alphax_sumZ * rcp;
/* 392 */       bX = bY = bZ = 0.0F;
/* 393 */     } else if (alpha2_sum == 0.0F) {
/* 394 */       float rcp = 1.0F / beta2_sum;
/*     */       
/* 396 */       aX = aY = aZ = 0.0F;
/* 397 */       bX = betax_sumX * rcp;
/* 398 */       bY = betax_sumY * rcp;
/* 399 */       bZ = betax_sumZ * rcp;
/*     */     } else {
/* 401 */       float rcp = 1.0F / (alpha2_sum * beta2_sum - alphabeta_sum * alphabeta_sum);
/* 402 */       if (rcp == Float.POSITIVE_INFINITY) {
/* 403 */         return Float.MAX_VALUE;
/*     */       }
/* 405 */       aX = (alphax_sumX * beta2_sum - betax_sumX * alphabeta_sum) * rcp;
/* 406 */       aY = (alphax_sumY * beta2_sum - betax_sumY * alphabeta_sum) * rcp;
/* 407 */       aZ = (alphax_sumZ * beta2_sum - betax_sumZ * alphabeta_sum) * rcp;
/*     */       
/* 409 */       bX = (betax_sumX * alpha2_sum - alphax_sumX * alphabeta_sum) * rcp;
/* 410 */       bY = (betax_sumY * alpha2_sum - alphax_sumY * alphabeta_sum) * rcp;
/* 411 */       bZ = (betax_sumZ * alpha2_sum - alphax_sumZ * alphabeta_sum) * rcp;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 416 */     float aX = clamp(aX, 31.0F, 0.032258064F);
/* 417 */     float aY = clamp(aY, 63.0F, 0.015873017F);
/* 418 */     float aZ = clamp(aZ, 31.0F, 0.032258064F);
/*     */     
/* 420 */     start.set(aX, aY, aZ);
/*     */     
/* 422 */     float bX = clamp(bX, 31.0F, 0.032258064F);
/* 423 */     float bY = clamp(bY, 63.0F, 0.015873017F);
/* 424 */     float bZ = clamp(bZ, 31.0F, 0.032258064F);
/*     */     
/* 426 */     end.set(bX, bY, bZ);
/*     */ 
/*     */     
/* 429 */     float eX = aX * aX * alpha2_sum + bX * bX * beta2_sum + this.xxSum.x() + 2.0F * (aX * bX * alphabeta_sum - aX * alphax_sumX - bX * betax_sumX);
/* 430 */     float eY = aY * aY * alpha2_sum + bY * bY * beta2_sum + this.xxSum.y() + 2.0F * (aY * bY * alphabeta_sum - aY * alphax_sumY - bY * betax_sumY);
/* 431 */     float eZ = aZ * aZ * alpha2_sum + bZ * bZ * beta2_sum + this.xxSum.z() + 2.0F * (aZ * bZ * alphabeta_sum - aZ * alphax_sumZ - bZ * betax_sumZ);
/*     */ 
/*     */     
/* 434 */     return this.metric.dot(eX, eY, eZ);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\CompressorCluster.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */