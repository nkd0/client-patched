/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.color.ColorSpace;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.awt.image.ComponentColorModel;
/*     */ import java.awt.image.DataBufferByte;
/*     */ import java.awt.image.ImageObserver;
/*     */ import java.awt.image.Raster;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.util.Hashtable;
/*     */ import javax.imageio.ImageIO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImageIOImageData
/*     */   implements LoadableImageData
/*     */ {
/*  30 */   private static final ColorModel glAlphaColorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8, 8 }, true, false, 3, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   private static final ColorModel glColorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8, 0 }, false, false, 1, 0);
/*     */ 
/*     */ 
/*     */   
/*     */   private int depth;
/*     */ 
/*     */ 
/*     */   
/*     */   private int height;
/*     */ 
/*     */ 
/*     */   
/*     */   private int width;
/*     */ 
/*     */   
/*     */   private int texWidth;
/*     */ 
/*     */   
/*     */   private int texHeight;
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDepth() {
/*  62 */     return this.depth;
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
/*     */   public int getTexHeight() {
/*  76 */     return this.texHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTexWidth() {
/*  83 */     return this.texWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  90 */     return this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis) throws IOException {
/*  97 */     return loadImage(fis, true, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis, boolean flipped, int[] transparent) throws IOException {
/* 104 */     return loadImage(fis, flipped, false, transparent);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer loadImage(InputStream fis, boolean flipped, boolean forceAlpha, int[] transparent) throws IOException {
/*     */     BufferedImage texImage;
/* 111 */     if (transparent != null) {
/* 112 */       forceAlpha = true;
/*     */     }
/*     */     
/* 115 */     BufferedImage bufferedImage = ImageIO.read(fis);
/* 116 */     ByteBuffer imageBuffer = null;
/*     */ 
/*     */ 
/*     */     
/* 120 */     int texWidth = 2;
/* 121 */     int texHeight = 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     while (texWidth < bufferedImage.getWidth()) {
/* 127 */       texWidth *= 2;
/*     */     }
/* 129 */     while (texHeight < bufferedImage.getHeight()) {
/* 130 */       texHeight *= 2;
/*     */     }
/*     */     
/* 133 */     this.width = bufferedImage.getWidth();
/* 134 */     this.height = bufferedImage.getHeight();
/* 135 */     this.texHeight = texHeight;
/* 136 */     this.texWidth = texWidth;
/*     */ 
/*     */ 
/*     */     
/* 140 */     if (bufferedImage.getColorModel().hasAlpha() || forceAlpha) {
/* 141 */       this.depth = 32;
/* 142 */       WritableRaster raster = Raster.createInterleavedRaster(0, texWidth, texHeight, 4, null);
/* 143 */       texImage = new BufferedImage(glAlphaColorModel, raster, false, new Hashtable());
/*     */     } else {
/* 145 */       this.depth = 24;
/* 146 */       WritableRaster raster = Raster.createInterleavedRaster(0, texWidth, texHeight, 3, null);
/* 147 */       texImage = new BufferedImage(glColorModel, raster, false, new Hashtable());
/*     */     } 
/*     */ 
/*     */     
/* 151 */     Graphics2D g = (Graphics2D)texImage.getGraphics();
/* 152 */     g.setColor(new Color(0.0F, 0.0F, 0.0F, 0.0F));
/* 153 */     g.fillRect(0, 0, texWidth, texHeight);
/* 154 */     if (flipped) {
/* 155 */       g.scale(1.0D, -1.0D);
/* 156 */       g.drawImage(bufferedImage, 0, -this.height, (ImageObserver)null);
/*     */     } else {
/* 158 */       g.drawImage(bufferedImage, 0, 0, (ImageObserver)null);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 163 */     byte[] data = ((DataBufferByte)texImage.getRaster().getDataBuffer()).getData();
/*     */     
/* 165 */     if (transparent != null) {
/* 166 */       for (int i = 0; i < data.length; i += 4) {
/* 167 */         boolean match = true;
/* 168 */         for (int c = 0; c < 3; c++) {
/* 169 */           int value = (data[i + c] < 0) ? (256 + data[i + c]) : data[i + c];
/* 170 */           if (value != transparent[c]) {
/* 171 */             match = false;
/*     */           }
/*     */         } 
/*     */         
/* 175 */         if (match) {
/* 176 */           data[i + 3] = 0;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 181 */     imageBuffer = ByteBuffer.allocateDirect(data.length);
/* 182 */     imageBuffer.order(ByteOrder.nativeOrder());
/* 183 */     imageBuffer.put(data, 0, data.length);
/* 184 */     imageBuffer.flip();
/* 185 */     g.dispose();
/*     */     
/* 187 */     return imageBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getImageBufferData() {
/* 194 */     throw new RuntimeException("ImageIOImageData doesn't store it's image.");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\ImageIOImageData.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */