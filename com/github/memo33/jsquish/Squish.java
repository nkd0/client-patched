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
/*     */ public final class Squish
/*     */ {
/*     */   public enum CompressionType
/*     */   {
/*  33 */     DXT1(8),
/*  34 */     DXT3(16),
/*  35 */     DXT5(16);
/*     */     
/*     */     public final int blockSize;
/*     */     public final int blockOffset;
/*     */     
/*     */     CompressionType(int blockSize) {
/*  41 */       this.blockSize = blockSize;
/*  42 */       this.blockOffset = blockSize - 8;
/*     */     }
/*     */   }
/*     */   
/*     */   public enum CompressionMethod
/*     */   {
/*  48 */     CLUSTER_FIT
/*     */     {
/*     */       CompressorColourFit getCompressor(ColourSet colours, Squish.CompressionType type, Squish.CompressionMetric metric, ColourBlock writer) {
/*  51 */         return new CompressorCluster(colours, type, metric, writer);
/*     */       }
/*     */     },
/*  54 */     RANGE_FIT
/*     */     {
/*     */       CompressorColourFit getCompressor(ColourSet colours, Squish.CompressionType type, Squish.CompressionMetric metric, ColourBlock writer) {
/*  57 */         return new CompressorRange(colours, type, metric, writer);
/*     */       }
/*     */     };
/*     */ 
/*     */     
/*     */     abstract CompressorColourFit getCompressor(ColourSet param1ColourSet, Squish.CompressionType param1CompressionType, Squish.CompressionMetric param1CompressionMetric, ColourBlock param1ColourBlock);
/*     */   }
/*     */   
/*     */   public enum CompressionMetric
/*     */   {
/*  67 */     PERCEPTUAL(0.2126F, 0.7152F, 0.0722F),
/*  68 */     UNIFORM(1.0F, 1.0F, 1.0F);
/*     */     
/*     */     public final float r;
/*     */     
/*     */     public final float g;
/*     */     
/*     */     public final float b;
/*     */     
/*     */     CompressionMetric(float r, float g, float b) {
/*  77 */       this.r = r;
/*  78 */       this.g = g;
/*  79 */       this.b = b;
/*     */     }
/*     */     
/*     */     public float dot(float x, float y, float z) {
/*  83 */       return this.r * x + this.g * y + this.b * z;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class CompressionTask
/*     */   {
/*  90 */     private final ColourSet colours = new ColourSet();
/*  91 */     private final ColourBlock writer = new ColourBlock();
/*     */     
/*     */     private final Squish.CompressionType type;
/*     */     
/*     */     private final Squish.CompressionMethod method;
/*     */     private final Squish.CompressionMetric metric;
/*     */     private final boolean weightAlpha;
/*     */     private final CompressorColourFit multiColour;
/*  99 */     private CompressorSingleColour singleColour = null;
/* 100 */     private CompressorAlpha alphaCompressor = null;
/*     */     
/*     */     CompressionTask(Squish.CompressionType type, Squish.CompressionMethod method, Squish.CompressionMetric metric, boolean weightAlpha) {
/* 103 */       this.type = type;
/* 104 */       this.method = method;
/* 105 */       this.metric = metric;
/* 106 */       this.weightAlpha = weightAlpha;
/* 107 */       this.multiColour = method.getCompressor(this.colours, type, metric, this.writer);
/*     */     }
/*     */ 
/*     */     
/*     */     CompressorSingleColour getSingleColourCompressor() {
/* 112 */       if (this.singleColour == null) {
/* 113 */         this.singleColour = new CompressorSingleColour(this.colours, this.type, this.writer);
/*     */       }
/* 115 */       return this.singleColour;
/*     */     }
/*     */ 
/*     */     
/*     */     CompressorAlpha getAlphaCompressor() {
/* 120 */       if (this.alphaCompressor == null) {
/* 121 */         this.alphaCompressor = new CompressorAlpha();
/*     */       }
/* 123 */       return this.alphaCompressor;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getStorageRequirements(int width, int height, CompressionType type) {
/* 131 */     if (width <= 0 || height <= 0) {
/* 132 */       throw new IllegalArgumentException("Invalid image dimensions specified: " + width + " x " + height);
/*     */     }
/* 134 */     int blockcount = (width + 3) / 4 * (height + 3) / 4;
/*     */     
/* 136 */     return blockcount * type.blockSize;
/*     */   }
/*     */   
/*     */   public static byte[] compressImage(byte[] rgba, int width, int height, byte[] blocks, CompressionType type) {
/* 140 */     return compressImage(rgba, width, height, blocks, type, CompressionMethod.CLUSTER_FIT, CompressionMetric.PERCEPTUAL, false);
/*     */   }
/*     */   
/*     */   public static byte[] compressImage(byte[] rgba, int width, int height, byte[] blocks, CompressionType type, CompressionMethod method) {
/* 144 */     return compressImage(rgba, width, height, blocks, type, method, CompressionMetric.PERCEPTUAL, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] compressImage(byte[] rgba, int width, int height, byte[] blocks, CompressionType type, CompressionMethod method, CompressionMetric metric, boolean weightAlpha) {
/* 151 */     blocks = checkCompressInput(rgba, width, height, blocks, type);
/*     */     
/* 153 */     byte[] sourceRGBA = new byte[64];
/*     */     
/* 155 */     CompressionTask task = new CompressionTask(type, method, metric, weightAlpha);
/*     */ 
/*     */     
/* 158 */     int targetBlock = 0;
/* 159 */     for (int y = 0; y < height; y += 4) {
/* 160 */       for (int x = 0; x < width; x += 4) {
/*     */         
/* 162 */         int targetPixel = 0;
/* 163 */         int mask = 0;
/* 164 */         for (int py = 0; py < 4; py++) {
/* 165 */           int sy = y + py;
/* 166 */           for (int px = 0; px < 4; px++) {
/*     */             
/* 168 */             int sx = x + px;
/*     */ 
/*     */             
/* 171 */             if (sx < width && sy < height) {
/*     */               
/* 173 */               int sourcePixel = 4 * (width * sy + sx);
/* 174 */               for (int i = 0; i < 4; i++) {
/* 175 */                 sourceRGBA[targetPixel++] = rgba[sourcePixel++];
/*     */               }
/*     */               
/* 178 */               mask |= 1 << 4 * py + px;
/*     */             } else {
/*     */               
/* 181 */               targetPixel += 4;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 187 */         compress(sourceRGBA, mask, blocks, targetBlock, task);
/*     */ 
/*     */         
/* 190 */         targetBlock += type.blockSize;
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     return blocks;
/*     */   }
/*     */   
/*     */   private static byte[] checkCompressInput(byte[] rgba, int width, int height, byte[] blocks, CompressionType type) {
/* 198 */     int storageSize = getStorageRequirements(width, height, type);
/*     */     
/* 200 */     if (rgba == null || rgba.length < width * height * 4) {
/* 201 */       throw new IllegalArgumentException("Invalid source image data specified.");
/*     */     }
/* 203 */     if (blocks == null || blocks.length < storageSize) {
/* 204 */       blocks = new byte[storageSize];
/*     */     }
/* 206 */     return blocks;
/*     */   }
/*     */   private static void compress(byte[] rgba, int mask, byte[] block, int offset, CompressionTask task) {
/*     */     CompressorColourFit fit;
/* 210 */     CompressionType type = task.type;
/*     */     
/* 212 */     int colourBlock = offset + type.blockOffset;
/* 213 */     int alphaBlock = offset;
/*     */ 
/*     */     
/* 216 */     task.colours.init(rgba, mask, type, task.weightAlpha);
/*     */ 
/*     */ 
/*     */     
/* 220 */     if (task.colours.getCount() == 1) {
/* 221 */       fit = task.getSingleColourCompressor();
/*     */     } else {
/* 223 */       fit = task.multiColour;
/* 224 */     }  fit.init();
/* 225 */     fit.compress(block, colourBlock);
/*     */ 
/*     */     
/* 228 */     if (type == CompressionType.DXT3) {
/* 229 */       task.getAlphaCompressor().compressAlphaDxt3(rgba, mask, block, alphaBlock);
/* 230 */     } else if (type == CompressionType.DXT5) {
/* 231 */       task.getAlphaCompressor().compressAlphaDxt5(rgba, mask, block, alphaBlock);
/*     */     } 
/*     */   }
/*     */   public static byte[] decompressImage(byte[] rgba, int width, int height, byte[] blocks, CompressionType type) {
/* 235 */     rgba = checkDecompressInput(rgba, width, height, blocks, type);
/*     */     
/* 237 */     byte[] targetRGBA = new byte[64];
/* 238 */     ColourBlock writer = new ColourBlock();
/* 239 */     CompressorAlpha alphaCompressor = new CompressorAlpha();
/*     */ 
/*     */     
/* 242 */     int sourceBlock = 0;
/* 243 */     for (int y = 0; y < height; y += 4) {
/* 244 */       for (int x = 0; x < width; x += 4) {
/*     */         
/* 246 */         decompress(targetRGBA, blocks, sourceBlock, type, writer, alphaCompressor);
/*     */ 
/*     */         
/* 249 */         int sourcePixel = 0;
/* 250 */         for (int py = 0; py < 4; py++) {
/* 251 */           for (int px = 0; px < 4; px++) {
/*     */             
/* 253 */             int sx = x + px;
/* 254 */             int sy = y + py;
/* 255 */             if (sx < width && sy < height) {
/*     */               
/* 257 */               int targetPixel = 4 * (width * sy + sx);
/* 258 */               for (int i = 0; i < 4; i++) {
/* 259 */                 rgba[targetPixel++] = targetRGBA[sourcePixel++];
/*     */               }
/*     */             } else {
/* 262 */               sourcePixel += 4;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 268 */         sourceBlock += type.blockSize;
/*     */       } 
/*     */     } 
/*     */     
/* 272 */     return rgba;
/*     */   }
/*     */   
/*     */   private static byte[] checkDecompressInput(byte[] rgba, int width, int height, byte[] blocks, CompressionType type) {
/* 276 */     int storageSize = getStorageRequirements(width, height, type);
/*     */     
/* 278 */     if (blocks == null || blocks.length < storageSize) {
/* 279 */       throw new IllegalArgumentException("Invalid source image data specified.");
/*     */     }
/* 281 */     if (rgba == null || rgba.length < width * height * 4) {
/* 282 */       rgba = new byte[width * height * 4];
/*     */     }
/* 284 */     return rgba;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void decompress(byte[] rgba, byte[] block, int offset, CompressionType type, ColourBlock writer, CompressorAlpha alphaCompressor) {
/* 289 */     int colourBlock = offset + type.blockOffset;
/* 290 */     int alphaBock = offset;
/*     */ 
/*     */     
/* 293 */     writer.decompressColour(rgba, block, colourBlock, (type == CompressionType.DXT1));
/*     */ 
/*     */     
/* 296 */     if (type == CompressionType.DXT3) {
/* 297 */       alphaCompressor.decompressAlphaDxt3(rgba, block, alphaBock);
/* 298 */     } else if (type == CompressionType.DXT5) {
/* 299 */       alphaCompressor.decompressAlphaDxt5(rgba, block, alphaBock);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\Squish.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */