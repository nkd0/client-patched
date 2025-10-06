/*     */ package com.wurmonline.client.resources.textures;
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
/*     */ public final class PreProcessedTextureData
/*     */ {
/*     */   private final byte[][] rasters;
/*     */   private final int[] frameDelays;
/*     */   private final int width;
/*     */   private final int heigth;
/*     */   private final int frames;
/*     */   private final boolean hasAlpha;
/*     */   private final int mipMapCount;
/*     */   private final boolean isDDS;
/*     */   private final int FOURCC;
/*     */   public static final int D3DFMT_DXT1 = 827611204;
/*     */   public static final int D3DFMT_DXT5 = 894720068;
/*     */   
/*     */   public PreProcessedTextureData(byte[][] arasters, int[] delays, int awidth, int aheigth, int aframes, boolean ahasAlpha) {
/*  34 */     this.rasters = arasters;
/*  35 */     this.frameDelays = delays;
/*  36 */     this.frames = aframes;
/*  37 */     this.width = awidth;
/*  38 */     this.heigth = aheigth;
/*  39 */     this.hasAlpha = ahasAlpha;
/*  40 */     this.isDDS = false;
/*  41 */     this.FOURCC = 0;
/*  42 */     this.mipMapCount = 0;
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
/*     */   public PreProcessedTextureData(byte[] araster, int awidth, int aheigth, boolean ahasAlpha) {
/*  54 */     this.rasters = new byte[1][];
/*  55 */     this.rasters[0] = araster;
/*  56 */     this.width = awidth;
/*  57 */     this.heigth = aheigth;
/*  58 */     this.hasAlpha = ahasAlpha;
/*  59 */     this.isDDS = false;
/*  60 */     this.FOURCC = 0;
/*  61 */     this.mipMapCount = 0;
/*  62 */     this.frames = 1;
/*  63 */     this.frameDelays = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PreProcessedTextureData(byte[] compressedData, int awidth, int aheigth, boolean ahasAlpha, boolean isDDS, int FOURCC, int mipMapCount) {
/*  72 */     this.rasters = new byte[1][];
/*  73 */     this.rasters[0] = compressedData;
/*  74 */     this.width = awidth;
/*  75 */     this.heigth = aheigth;
/*  76 */     this.isDDS = isDDS;
/*  77 */     if (isDDS && FOURCC == 894720068) {
/*     */       
/*  79 */       this.hasAlpha = true;
/*     */     }
/*     */     else {
/*     */       
/*  83 */       this.hasAlpha = ahasAlpha;
/*     */     } 
/*  85 */     this.FOURCC = FOURCC;
/*  86 */     this.mipMapCount = mipMapCount;
/*  87 */     this.frames = 1;
/*  88 */     this.frameDelays = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getHeight() {
/*  96 */     return this.heigth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean hasAlpha() {
/* 105 */     return this.hasAlpha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getWidth() {
/* 113 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isDDS() {
/* 118 */     return this.isDDS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final boolean isCompressed() {
/* 127 */     return (this.isDDS || this.FOURCC == 827611204 || this.FOURCC == 894720068);
/*     */   }
/*     */   final int getMipMapCount() {
/* 130 */     return this.mipMapCount;
/*     */   } final int getFOURCC() {
/* 132 */     return this.FOURCC;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   byte[] getRaster() {
/* 139 */     return this.rasters[0];
/*     */   }
/*     */ 
/*     */   
/*     */   byte[] getRaster(int index) {
/* 144 */     return this.rasters[index];
/*     */   }
/*     */ 
/*     */   
/*     */   int getFrames() {
/* 149 */     return this.frames;
/*     */   }
/*     */ 
/*     */   
/*     */   int getDelay(int index) {
/* 154 */     return (this.frameDelays == null) ? 0 : this.frameDelays[index];
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\PreProcessedTextureData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */