/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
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
/*     */ public class DdsUtils
/*     */ {
/*     */   static final int PrecompressedDXT1 = 1;
/*     */   static final int PrecompressedDXT3 = 3;
/*     */   static final int PrecompressedDXT5 = 5;
/*     */   private static final int ThreeBitMask = 7;
/*     */   
/*     */   public static byte[] flipDXT(byte[] rawData, int width, int height, int precompressedFormat) {
/*  39 */     byte[] returnData = new byte[rawData.length];
/*     */     
/*  41 */     int blocksPerColumn = width + 3 >> 2;
/*  42 */     int blocksPerRow = height + 3 >> 2;
/*  43 */     int bytesPerBlock = 8;
/*     */     
/*  45 */     for (int sourceRow = 0; sourceRow < blocksPerRow; sourceRow++) {
/*     */       
/*  47 */       int targetRow = blocksPerRow - sourceRow - 1;
/*  48 */       for (int column = 0; column < blocksPerColumn; column++) {
/*     */         
/*  50 */         int target = (targetRow * blocksPerColumn + column) * 8;
/*  51 */         int source = (sourceRow * blocksPerColumn + column) * 8;
/*     */         
/*  53 */         switch (precompressedFormat) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/*  59 */             System.arraycopy(rawData, source, returnData, target, 4);
/*     */             
/*  61 */             returnData[target + 4] = rawData[source + 7];
/*  62 */             returnData[target + 5] = rawData[source + 6];
/*  63 */             returnData[target + 6] = rawData[source + 5];
/*  64 */             returnData[target + 7] = rawData[source + 4];
/*     */             break;
/*     */           
/*     */           case 3:
/*  68 */             returnData[target] = rawData[source + 6];
/*  69 */             returnData[target + 1] = rawData[source + 7];
/*  70 */             returnData[target + 2] = rawData[source + 4];
/*  71 */             returnData[target + 3] = rawData[source + 5];
/*  72 */             returnData[target + 4] = rawData[source + 2];
/*  73 */             returnData[target + 5] = rawData[source + 3];
/*  74 */             returnData[target + 6] = rawData[source];
/*  75 */             returnData[target + 7] = rawData[source + 1];
/*     */ 
/*     */             
/*  78 */             System.arraycopy(rawData, source + 8, returnData, target + 8, 4);
/*  79 */             returnData[target + 12] = rawData[source + 15];
/*  80 */             returnData[target + 13] = rawData[source + 14];
/*  81 */             returnData[target + 14] = rawData[source + 13];
/*  82 */             returnData[target + 15] = rawData[source + 12];
/*     */             break;
/*     */           
/*     */           case 5:
/*  86 */             returnData[target] = rawData[source];
/*  87 */             returnData[target + 1] = rawData[source + 1];
/*     */ 
/*     */             
/*  90 */             getBytesFromUInt24(returnData, target + 5, flipUInt24(getUInt24(rawData, source + 2)));
/*  91 */             getBytesFromUInt24(returnData, target + 2, flipUInt24(getUInt24(rawData, source + 5)));
/*     */ 
/*     */             
/*  94 */             System.arraycopy(rawData, source + 8, returnData, target + 8, 4);
/*  95 */             returnData[target + 12] = rawData[source + 15];
/*  96 */             returnData[target + 13] = rawData[source + 14];
/*  97 */             returnData[target + 14] = rawData[source + 13];
/*  98 */             returnData[target + 15] = rawData[source + 12];
/*     */             break;
/*     */         } 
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
/*     */       } 
/*     */     } 
/* 121 */     return returnData;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getUInt24(byte[] input, int offset) {
/* 127 */     int result = 0;
/* 128 */     result |= input[offset] & 0xFF;
/* 129 */     result |= (input[offset + 1] & 0xFF) << 8;
/* 130 */     result |= (input[offset + 2] & 0xFF) << 16;
/* 131 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void getBytesFromUInt24(byte[] input, int offset, int uint24) {
/* 136 */     input[offset] = (byte)(uint24 & 0xFF);
/* 137 */     input[offset + 1] = (byte)((uint24 & 0xFF00) >> 8);
/* 138 */     input[offset + 2] = (byte)((uint24 & 0xFF0000) >> 16);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int flipUInt24(int uint24) {
/* 145 */     byte[][] threeBits = new byte[2][];
/* 146 */     for (int i = 0; i < 2; i++) {
/* 147 */       threeBits[i] = new byte[4];
/*     */     }
/*     */ 
/*     */     
/* 151 */     threeBits[0][0] = (byte)(uint24 & 0x7);
/* 152 */     uint24 >>= 3;
/* 153 */     threeBits[0][1] = (byte)(uint24 & 0x7);
/* 154 */     uint24 >>= 3;
/* 155 */     threeBits[0][2] = (byte)(uint24 & 0x7);
/* 156 */     uint24 >>= 3;
/* 157 */     threeBits[0][3] = (byte)(uint24 & 0x7);
/* 158 */     uint24 >>= 3;
/* 159 */     threeBits[1][0] = (byte)(uint24 & 0x7);
/* 160 */     uint24 >>= 3;
/* 161 */     threeBits[1][1] = (byte)(uint24 & 0x7);
/* 162 */     uint24 >>= 3;
/* 163 */     threeBits[1][2] = (byte)(uint24 & 0x7);
/* 164 */     uint24 >>= 3;
/* 165 */     threeBits[1][3] = (byte)(uint24 & 0x7);
/*     */ 
/*     */     
/* 168 */     int result = 0;
/* 169 */     result |= threeBits[1][0];
/* 170 */     result |= threeBits[1][1] << 3;
/* 171 */     result |= threeBits[1][2] << 6;
/* 172 */     result |= threeBits[1][3] << 9;
/* 173 */     result |= threeBits[0][0] << 12;
/* 174 */     result |= threeBits[0][1] << 15;
/* 175 */     result |= threeBits[0][2] << 18;
/* 176 */     result |= threeBits[0][3] << 21;
/* 177 */     return result;
/*     */   }
/*     */   
/*     */   static class LittleEndianDataInput
/*     */   {
/*     */     InputStream in;
/*     */     
/*     */     LittleEndianDataInput(InputStream in) {
/* 185 */       this.in = in;
/*     */     }
/*     */     
/*     */     int readInt() {
/* 189 */       int val = 0;
/*     */ 
/*     */       
/*     */       try {
/* 193 */         val |= this.in.read();
/* 194 */         val |= this.in.read() << 8;
/* 195 */         val |= this.in.read() << 16;
/* 196 */         val |= this.in.read() << 24;
/*     */       
/*     */       }
/* 199 */       catch (IOException iOException) {}
/*     */ 
/*     */       
/* 202 */       return val;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static class DdsPixelFormat
/*     */   {
/*     */     static final int DDPF_ALPHAPIXELS = 1;
/*     */     
/*     */     static final int DDPF_ALPHA = 2;
/*     */     
/*     */     static final int DDPF_FOURCC = 4;
/*     */     
/*     */     static final int DDPF_RGB = 64;
/*     */     
/*     */     static final int DDPF_YUV = 512;
/*     */     
/*     */     static final int DDPF_LUMINANCE = 131072;
/*     */     
/*     */     int dwSize;
/*     */     
/*     */     int dwFlags;
/*     */     
/*     */     int dwFourCC;
/*     */     
/*     */     int dwRGBBitCount;
/*     */     
/*     */     int dwRBitMask;
/*     */     
/*     */     int dwGBitMask;
/*     */     
/*     */     int dwBBitMask;
/*     */     
/*     */     int dwABitMask;
/*     */ 
/*     */     
/*     */     static DdsPixelFormat read(DdsUtils.LittleEndianDataInput in) throws IOException {
/* 240 */       DdsPixelFormat format = new DdsPixelFormat();
/* 241 */       format.dwSize = in.readInt();
/* 242 */       if (format.dwSize != 32) {
/* 243 */         throw new Error("invalid pixel format size: " + format.dwSize);
/*     */       }
/* 245 */       format.dwFlags = in.readInt();
/* 246 */       format.dwFourCC = in.readInt();
/* 247 */       format.dwRGBBitCount = in.readInt();
/* 248 */       format.dwRBitMask = in.readInt();
/* 249 */       format.dwGBitMask = in.readInt();
/* 250 */       format.dwBBitMask = in.readInt();
/* 251 */       format.dwABitMask = in.readInt();
/* 252 */       return format;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class DdsHeader
/*     */   {
/*     */     static final int DDSD_CAPS = 1;
/*     */     
/*     */     static final int DDSD_HEIGHT = 2;
/*     */     
/*     */     static final int DDSD_WIDTH = 4;
/*     */     
/*     */     static final int DDSD_PITCH = 8;
/*     */     
/*     */     static final int DDSD_PIXELFORMAT = 4096;
/*     */     
/*     */     static final int DDSD_MIPMAPCOUNT = 131072;
/*     */     
/*     */     static final int DDSD_LINEARSIZE = 524288;
/*     */     
/*     */     static final int DDSD_DEPTH = 8388608;
/*     */     
/*     */     static final int DDSCAPS_COMPLEX = 8;
/*     */     
/*     */     static final int DDSCAPS_MIPMAP = 4194304;
/*     */     
/*     */     static final int DDSCAPS_TEXTURE = 4096;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP = 512;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_POSITIVEX = 1024;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_NEGATIVEX = 2048;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_POSITIVEY = 4096;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_NEGATIVEY = 8192;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_POSITIVEZ = 16384;
/*     */     
/*     */     static final int DDSCAPS2_CUBEMAP_NEGATIVEZ = 32768;
/*     */     
/*     */     static final int DDSCAPS2_VOLUME = 2097152;
/*     */     
/*     */     public static final int D3DFMT_DXT1 = 827611204;
/*     */     
/*     */     public static final int D3DFMT_DXT5 = 894720068;
/*     */     
/*     */     int dwSize;
/*     */     
/*     */     int dwFlags;
/*     */     
/*     */     int dwHeight;
/*     */     
/*     */     int dwWidth;
/*     */     
/*     */     int dwLinearSize;
/*     */     
/*     */     int dwDepth;
/*     */     
/*     */     int dwMipMapCount;
/*     */     
/*     */     int dwAlphaBitDepth;
/*     */     
/* 317 */     int[] dwReserved1 = new int[10];
/*     */ 
/*     */     
/*     */     DdsUtils.DdsPixelFormat ddpf;
/*     */     
/*     */     int dwCaps;
/*     */     
/*     */     int dwCaps2;
/*     */     
/*     */     int dwCaps3;
/*     */     
/*     */     int dwCaps4;
/*     */     
/*     */     int dwTextureStage;
/*     */ 
/*     */     
/*     */     static DdsHeader read(DdsUtils.LittleEndianDataInput in) throws IOException {
/* 334 */       DdsHeader header = new DdsHeader();
/* 335 */       header.dwSize = in.readInt();
/* 336 */       if (header.dwSize != 124) {
/* 337 */         throw new Error("invalid dds header size: " + header.dwSize);
/*     */       }
/* 339 */       header.dwFlags = in.readInt();
/* 340 */       header.dwHeight = in.readInt();
/* 341 */       header.dwWidth = in.readInt();
/* 342 */       header.dwLinearSize = in.readInt();
/* 343 */       header.dwDepth = in.readInt();
/* 344 */       header.dwMipMapCount = in.readInt();
/* 345 */       header.dwAlphaBitDepth = in.readInt();
/* 346 */       for (int i = 0; i < header.dwReserved1.length; i++) {
/* 347 */         header.dwReserved1[i] = in.readInt();
/*     */       }
/* 349 */       header.ddpf = DdsUtils.DdsPixelFormat.read(in);
/* 350 */       header.dwCaps = in.readInt();
/* 351 */       header.dwCaps2 = in.readInt();
/* 352 */       header.dwCaps3 = in.readInt();
/* 353 */       header.dwCaps4 = in.readInt();
/* 354 */       header.dwTextureStage = in.readInt();
/*     */       
/* 356 */       int expectedMipmaps = 1 + (int)Math.ceil(Math.log(Math.max(header.dwHeight, header.dwWidth)) / 
/* 357 */           Math.log(2.0D));
/*     */       
/* 359 */       if (isSet(header.dwCaps, 4194304)) {
/* 360 */         if (!isSet(header.dwFlags, 131072)) {
/* 361 */           header.dwMipMapCount = expectedMipmaps;
/* 362 */         } else if (header.dwMipMapCount != expectedMipmaps) {
/*     */         
/*     */         } 
/*     */       } else {
/* 366 */         header.dwMipMapCount = 1;
/*     */       } 
/*     */       
/* 369 */       if (header.ddpf.dwFourCC == 827611204) {
/* 370 */         header.dwAlphaBitDepth = 0;
/*     */       }
/* 372 */       return header;
/*     */     }
/*     */     
/*     */     static boolean isSet(int value, int bitMask) {
/* 376 */       return ((value & bitMask) == bitMask);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static int getTotStreamSize(DdsHeader header) {
/* 385 */       int totSize = 0;
/* 386 */       int levelW = header.dwWidth;
/* 387 */       int levelH = header.dwHeight;
/* 388 */       for (int level = 0; level < header.dwMipMapCount; level++) {
/*     */         
/* 390 */         int pixelsArea = (levelW + 3 & 0xFFFFFFFC) * (levelH + 3 & 0xFFFFFFFC);
/* 391 */         totSize += pixelsArea * getFmtBlockSize(header) / 16;
/* 392 */         levelW /= 2;
/* 393 */         levelH /= 2;
/*     */         
/* 395 */         if (levelW == 0) levelW = 1; 
/* 396 */         if (levelH == 0) levelH = 1;
/*     */       
/*     */       } 
/* 399 */       return totSize;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static int getFmtBlockSize(DdsHeader header) {
/* 408 */       assert isSet(header.dwFlags, 4096);
/* 409 */       if (isSet(header.ddpf.dwFlags, 4)) {
/*     */         
/* 411 */         switch (header.ddpf.dwFourCC) {
/*     */           
/*     */           case 827611204:
/* 414 */             return 8;
/*     */           case 894720068:
/* 416 */             return 16;
/*     */         } 
/* 418 */         assert false : "Unknown FOURCC!";
/* 419 */         return 1;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 424 */       assert isSet(header.ddpf.dwFlags, 64) : "Unhandled/impossible pixel format!";
/* 425 */       return header.ddpf.dwRGBBitCount * 2;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\DdsUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */