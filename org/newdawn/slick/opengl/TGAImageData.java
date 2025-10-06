/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ public class TGAImageData
/*     */   implements LoadableImageData
/*     */ {
/*     */   private int texWidth;
/*     */   private int texHeight;
/*     */   private int width;
/*     */   private int height;
/*     */   private short pixelDepth;
/*     */   
/*     */   private short flipEndian(short signedShort) {
/*  47 */     int input = signedShort & 0xFFFF;
/*  48 */     return (short)(input << 8 | (input & 0xFF00) >>> 8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDepth() {
/*  55 */     return this.pixelDepth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  62 */     return this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/*  69 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTexWidth() {
/*  76 */     return this.texWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTexHeight() {
/*  83 */     return this.texHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis) throws IOException {
/*  90 */     return loadImage(fis, true, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis, boolean flipped, int[] transparent) throws IOException {
/*  97 */     return loadImage(fis, flipped, false, transparent);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis, boolean flipped, boolean forceAlpha, int[] transparent) throws IOException {
/* 104 */     if (transparent != null) {
/* 105 */       forceAlpha = true;
/*     */     }
/* 107 */     byte red = 0;
/* 108 */     byte green = 0;
/* 109 */     byte blue = 0;
/* 110 */     byte alpha = 0;
/*     */     
/* 112 */     BufferedInputStream bis = new BufferedInputStream(fis, 100000);
/* 113 */     DataInputStream dis = new DataInputStream(bis);
/*     */ 
/*     */     
/* 116 */     short idLength = (short)dis.read();
/* 117 */     short colorMapType = (short)dis.read();
/* 118 */     short imageType = (short)dis.read();
/* 119 */     short cMapStart = flipEndian(dis.readShort());
/* 120 */     short cMapLength = flipEndian(dis.readShort());
/* 121 */     short cMapDepth = (short)dis.read();
/* 122 */     short xOffset = flipEndian(dis.readShort());
/* 123 */     short yOffset = flipEndian(dis.readShort());
/*     */     
/* 125 */     this.width = flipEndian(dis.readShort());
/* 126 */     this.height = flipEndian(dis.readShort());
/* 127 */     this.pixelDepth = (short)dis.read();
/*     */     
/* 129 */     this.texWidth = get2Fold(this.width);
/* 130 */     this.texHeight = get2Fold(this.height);
/*     */     
/* 132 */     short imageDescriptor = (short)dis.read();
/* 133 */     if ((imageDescriptor & 0x20) == 0) {
/* 134 */       flipped = !flipped;
/*     */     }
/*     */ 
/*     */     
/* 138 */     if (idLength > 0) {
/* 139 */       bis.skip(idLength);
/*     */     }
/*     */     
/* 142 */     byte[] rawData = null;
/* 143 */     if (this.pixelDepth == 32 || forceAlpha) {
/* 144 */       this.pixelDepth = 32;
/* 145 */       rawData = new byte[this.texWidth * this.texHeight * 4];
/* 146 */     } else if (this.pixelDepth == 24) {
/* 147 */       rawData = new byte[this.texWidth * this.texHeight * 3];
/*     */     } else {
/* 149 */       throw new RuntimeException("Only 24 and 32 bit TGAs are supported");
/*     */     } 
/*     */     
/* 152 */     if (this.pixelDepth == 24) {
/* 153 */       if (flipped) {
/* 154 */         for (int i = this.height - 1; i >= 0; i--) {
/* 155 */           for (int j = 0; j < this.width; j++) {
/* 156 */             blue = dis.readByte();
/* 157 */             green = dis.readByte();
/* 158 */             red = dis.readByte();
/*     */             
/* 160 */             int ofs = (j + i * this.texWidth) * 3;
/* 161 */             rawData[ofs] = red;
/* 162 */             rawData[ofs + 1] = green;
/* 163 */             rawData[ofs + 2] = blue;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 167 */         for (int i = 0; i < this.height; i++) {
/* 168 */           for (int j = 0; j < this.width; j++) {
/* 169 */             blue = dis.readByte();
/* 170 */             green = dis.readByte();
/* 171 */             red = dis.readByte();
/*     */             
/* 173 */             int ofs = (j + i * this.texWidth) * 3;
/* 174 */             rawData[ofs] = red;
/* 175 */             rawData[ofs + 1] = green;
/* 176 */             rawData[ofs + 2] = blue;
/*     */           } 
/*     */         } 
/*     */       } 
/* 180 */     } else if (this.pixelDepth == 32) {
/* 181 */       if (flipped) {
/* 182 */         for (int i = this.height - 1; i >= 0; i--) {
/* 183 */           for (int j = 0; j < this.width; j++) {
/* 184 */             blue = dis.readByte();
/* 185 */             green = dis.readByte();
/* 186 */             red = dis.readByte();
/* 187 */             if (forceAlpha) {
/* 188 */               alpha = -1;
/*     */             } else {
/* 190 */               alpha = dis.readByte();
/*     */             } 
/*     */             
/* 193 */             int ofs = (j + i * this.texWidth) * 4;
/*     */             
/* 195 */             rawData[ofs] = red;
/* 196 */             rawData[ofs + 1] = green;
/* 197 */             rawData[ofs + 2] = blue;
/* 198 */             rawData[ofs + 3] = alpha;
/*     */             
/* 200 */             if (alpha == 0) {
/* 201 */               rawData[ofs + 2] = 0;
/* 202 */               rawData[ofs + 1] = 0;
/* 203 */               rawData[ofs] = 0;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } else {
/* 208 */         for (int i = 0; i < this.height; i++) {
/* 209 */           for (int j = 0; j < this.width; j++) {
/* 210 */             blue = dis.readByte();
/* 211 */             green = dis.readByte();
/* 212 */             red = dis.readByte();
/* 213 */             if (forceAlpha) {
/* 214 */               alpha = -1;
/*     */             } else {
/* 216 */               alpha = dis.readByte();
/*     */             } 
/*     */             
/* 219 */             int ofs = (j + i * this.texWidth) * 4;
/*     */             
/* 221 */             if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
/* 222 */               rawData[ofs] = red;
/* 223 */               rawData[ofs + 1] = green;
/* 224 */               rawData[ofs + 2] = blue;
/* 225 */               rawData[ofs + 3] = alpha;
/*     */             } else {
/* 227 */               rawData[ofs] = red;
/* 228 */               rawData[ofs + 1] = green;
/* 229 */               rawData[ofs + 2] = blue;
/* 230 */               rawData[ofs + 3] = alpha;
/*     */             } 
/*     */             
/* 233 */             if (alpha == 0) {
/* 234 */               rawData[ofs + 2] = 0;
/* 235 */               rawData[ofs + 1] = 0;
/* 236 */               rawData[ofs] = 0;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 242 */     fis.close();
/*     */     
/* 244 */     if (transparent != null) {
/* 245 */       for (int i = 0; i < rawData.length; i += 4) {
/* 246 */         boolean match = true;
/* 247 */         for (int c = 0; c < 3; c++) {
/* 248 */           if (rawData[i + c] != transparent[c]) {
/* 249 */             match = false;
/*     */           }
/*     */         } 
/*     */         
/* 253 */         if (match) {
/* 254 */           rawData[i + 3] = 0;
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 260 */     ByteBuffer scratch = BufferUtils.createByteBuffer(rawData.length);
/* 261 */     scratch.put(rawData);
/* 262 */     scratch.flip();
/*     */     
/* 264 */     return scratch;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int get2Fold(int fold) {
/* 274 */     int ret = 2;
/* 275 */     while (ret < fold) {
/* 276 */       ret *= 2;
/*     */     }
/* 278 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getImageBufferData() {
/* 285 */     throw new RuntimeException("TGAImageData doesn't store it's image.");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\TGAImageData.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */