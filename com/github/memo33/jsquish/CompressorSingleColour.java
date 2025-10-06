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
/*     */ final class CompressorSingleColour
/*     */   extends CompressorColourFit
/*     */ {
/*  37 */   private final int[] indices = new int[16];
/*     */   
/*  39 */   private final int[][][][] lookups = new int[3][][][];
/*     */   
/*  41 */   private final int[][] sources = new int[3][];
/*     */   
/*     */   private final ColourBlock colourBlockWriter;
/*  44 */   private final Vec start = new Vec();
/*  45 */   private final Vec end = new Vec();
/*     */   
/*  47 */   private final int[] index = new int[1];
/*     */   
/*     */   private int totalBestError;
/*     */   
/*  51 */   private int[] colour = new int[3];
/*     */   
/*     */   CompressorSingleColour(ColourSet colours, Squish.CompressionType type, ColourBlock writer) {
/*  54 */     super(colours, type);
/*     */     
/*  56 */     this.colourBlockWriter = writer;
/*     */   }
/*     */ 
/*     */   
/*     */   void init() {
/*  61 */     Vec colour = this.colours.getPoints()[0];
/*  62 */     this.colour[0] = Math.round(255.0F * colour.x());
/*  63 */     this.colour[1] = Math.round(255.0F * colour.y());
/*  64 */     this.colour[2] = Math.round(255.0F * colour.z());
/*     */ 
/*     */     
/*  67 */     this.totalBestError = Integer.MAX_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   void compress3(byte[] block, int offset) {
/*  72 */     this.lookups[0] = SingleColourLookup3.LOOKUP_5_3;
/*  73 */     this.lookups[1] = SingleColourLookup3.LOOKUP_6_3;
/*  74 */     this.lookups[2] = SingleColourLookup3.LOOKUP_5_3;
/*     */ 
/*     */     
/*  77 */     int error = computeEndPoints(3, this.lookups);
/*     */ 
/*     */     
/*  80 */     if (error < this.totalBestError) {
/*     */       
/*  82 */       this.colours.remapIndices(this.index, this.indices);
/*     */ 
/*     */       
/*  85 */       this.colourBlockWriter.writeColourBlock3(this.start, this.end, this.indices, block, offset);
/*     */ 
/*     */       
/*  88 */       this.totalBestError = error;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void compress4(byte[] block, int offset) {
/*  94 */     this.lookups[0] = SingleColourLookup4.LOOKUP_5_4;
/*  95 */     this.lookups[1] = SingleColourLookup4.LOOKUP_6_4;
/*  96 */     this.lookups[2] = SingleColourLookup4.LOOKUP_5_4;
/*     */ 
/*     */     
/*  99 */     int error = computeEndPoints(4, this.lookups);
/*     */ 
/*     */     
/* 102 */     if (error < this.totalBestError) {
/*     */       
/* 104 */       this.colours.remapIndices(this.index, this.indices);
/*     */ 
/*     */       
/* 107 */       this.colourBlockWriter.writeColourBlock4(this.start, this.end, this.indices, block, offset);
/*     */ 
/*     */       
/* 110 */       this.totalBestError = error;
/*     */     } 
/*     */   }
/*     */   
/*     */   private int computeEndPoints(int count, int[][][][] lookups) {
/* 115 */     int bestError = this.totalBestError;
/*     */ 
/*     */     
/* 118 */     for (int index = 0; index < count; index++) {
/*     */       
/* 120 */       int error = 0;
/* 121 */       for (int channel = 0; channel < 3; channel++) {
/*     */         
/* 123 */         int[][][] lookup = lookups[channel];
/* 124 */         int target = this.colour[channel];
/*     */ 
/*     */         
/* 127 */         this.sources[channel] = lookup[target][index];
/*     */ 
/*     */         
/* 130 */         int diff = this.sources[channel][2];
/* 131 */         error += diff * diff;
/*     */       } 
/*     */ 
/*     */       
/* 135 */       if (error < bestError) {
/* 136 */         this.start.set(this.sources[0][0] * 0.032258064F, 
/* 137 */             this.sources[1][0] * 0.015873017F, 
/* 138 */             this.sources[2][0] * 0.032258064F);
/*     */         
/* 140 */         this.end.set(this.sources[0][1] * 0.032258064F, 
/* 141 */             this.sources[1][1] * 0.015873017F, 
/* 142 */             this.sources[2][1] * 0.032258064F);
/*     */         
/* 144 */         this.index[0] = index;
/* 145 */         bestError = error;
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     return bestError;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\CompressorSingleColour.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */