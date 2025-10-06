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
/*     */ final class CompressorRange
/*     */   extends CompressorColourFit
/*     */ {
/*  34 */   private final int[] closest = new int[16];
/*  35 */   private final int[] indices = new int[16];
/*  36 */   private final Vec[] codes = new Vec[4];
/*     */   
/*     */   private final Squish.CompressionMetric metric;
/*     */   private final ColourBlock colourBlockWriter;
/*  40 */   private final Vec start = new Vec();
/*  41 */   private final Vec end = new Vec();
/*     */   
/*     */   private float bestError;
/*     */   
/*     */   CompressorRange(ColourSet colours, Squish.CompressionType type, Squish.CompressionMetric metric, ColourBlock writer) {
/*  46 */     super(colours, type);
/*     */     
/*  48 */     for (int i = 0; i < this.codes.length; i++) {
/*  49 */       this.codes[i] = new Vec();
/*     */     }
/*     */ 
/*     */     
/*  53 */     this.metric = metric;
/*     */     
/*  55 */     this.colourBlockWriter = writer;
/*     */   }
/*     */ 
/*     */   
/*     */   void init() {
/*  60 */     this.bestError = Float.MAX_VALUE;
/*     */ 
/*     */     
/*  63 */     int count = this.colours.getCount();
/*  64 */     Vec[] points = this.colours.getPoints();
/*     */ 
/*     */     
/*  67 */     Matrix covariance = Matrix.computeWeightedCovariance(this.colours, null);
/*     */ 
/*     */     
/*  70 */     Vec principle = Matrix.computePrincipleComponent(covariance);
/*     */ 
/*     */     
/*  73 */     if (count > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  80 */       float bX = points[0].x(), aX = bX;
/*  81 */       float bY = points[0].y(), aY = bY;
/*  82 */       float bZ = points[0].z(), aZ = bZ;
/*  83 */       float max = points[0].dot(principle), min = max;
/*  84 */       for (int i = 1; i < count; i++) {
/*  85 */         Vec p = points[i];
/*  86 */         float val = p.dot(principle);
/*     */         
/*  88 */         if (val < min) {
/*  89 */           aX = p.x();
/*  90 */           aY = p.y();
/*  91 */           aZ = p.z();
/*     */           
/*  93 */           min = val;
/*  94 */         } else if (val > max) {
/*  95 */           bX = p.x();
/*  96 */           bY = p.y();
/*  97 */           bZ = p.z();
/*     */           
/*  99 */           max = val;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 104 */       aX = clamp(aX, 31.0F, 0.032258064F);
/* 105 */       aY = clamp(aY, 63.0F, 0.015873017F);
/* 106 */       aZ = clamp(aZ, 31.0F, 0.032258064F);
/*     */       
/* 108 */       this.start.set(aX, aY, aZ);
/*     */       
/* 110 */       bX = clamp(bX, 31.0F, 0.032258064F);
/* 111 */       bY = clamp(bY, 63.0F, 0.015873017F);
/* 112 */       bZ = clamp(bZ, 31.0F, 0.032258064F);
/*     */       
/* 114 */       this.end.set(bX, bY, bZ);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void compress3(byte[] block, int offset) {
/* 120 */     int count = this.colours.getCount();
/* 121 */     Vec[] points = this.colours.getPoints();
/*     */     
/* 123 */     Vec v = new Vec();
/*     */ 
/*     */     
/* 126 */     this.codes[0].set(this.start);
/* 127 */     this.codes[1].set(this.end);
/* 128 */     this.codes[2].set(this.start).add(this.end).mul(0.5F);
/*     */ 
/*     */     
/* 131 */     float error = 0.0F;
/* 132 */     for (int i = 0; i < count; i++) {
/* 133 */       Vec p = points[i];
/*     */ 
/*     */       
/* 136 */       float dist = Float.MAX_VALUE;
/* 137 */       int index = 0;
/* 138 */       for (int j = 0; j < 3; j++) {
/* 139 */         Vec c = this.codes[j];
/* 140 */         v.set((
/* 141 */             p.x() - c.x()) * this.metric.r, (
/* 142 */             p.y() - c.y()) * this.metric.g, (
/* 143 */             p.z() - c.z()) * this.metric.b);
/*     */         
/* 145 */         float d = v.lengthSQ();
/* 146 */         if (d < dist) {
/* 147 */           dist = d;
/* 148 */           index = j;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 153 */       this.closest[i] = index;
/*     */ 
/*     */       
/* 156 */       error += dist;
/*     */     } 
/*     */ 
/*     */     
/* 160 */     if (error < this.bestError) {
/*     */       
/* 162 */       this.colours.remapIndices(this.closest, this.indices);
/*     */ 
/*     */       
/* 165 */       this.colourBlockWriter.writeColourBlock3(this.start, this.end, this.indices, block, offset);
/*     */ 
/*     */       
/* 168 */       this.bestError = error;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void compress4(byte[] block, int offset) {
/* 174 */     int count = this.colours.getCount();
/* 175 */     Vec[] points = this.colours.getPoints();
/*     */     
/* 177 */     Vec v = new Vec();
/*     */ 
/*     */     
/* 180 */     this.codes[0].set(this.start);
/* 181 */     this.codes[1].set(this.end);
/* 182 */     this.codes[2].set(0.6666667F).mul(this.start).add(v.set(0.33333334F).mul(this.end));
/* 183 */     this.codes[3].set(0.33333334F).mul(this.start).add(v.set(0.6666667F).mul(this.end));
/*     */ 
/*     */     
/* 186 */     float error = 0.0F;
/* 187 */     for (int i = 0; i < count; i++) {
/* 188 */       Vec p = points[i];
/*     */ 
/*     */       
/* 191 */       float dist = Float.MAX_VALUE;
/* 192 */       int index = 0;
/* 193 */       for (int j = 0; j < 4; j++) {
/* 194 */         Vec c = this.codes[j];
/* 195 */         v.set((
/* 196 */             p.x() - c.x()) * this.metric.r, (
/* 197 */             p.y() - c.y()) * this.metric.g, (
/* 198 */             p.z() - c.z()) * this.metric.b);
/*     */         
/* 200 */         float d = v.lengthSQ();
/* 201 */         if (d < dist) {
/* 202 */           dist = d;
/* 203 */           index = j;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 208 */       this.closest[i] = index;
/*     */ 
/*     */       
/* 211 */       error += dist;
/*     */     } 
/*     */ 
/*     */     
/* 215 */     if (error < this.bestError) {
/*     */       
/* 217 */       this.colours.remapIndices(this.closest, this.indices);
/*     */ 
/*     */       
/* 220 */       this.colourBlockWriter.writeColourBlock4(this.start, this.end, this.indices, block, offset);
/*     */ 
/*     */       
/* 223 */       this.bestError = error;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\CompressorRange.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */