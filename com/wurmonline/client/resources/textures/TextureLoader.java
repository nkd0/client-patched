/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.FastMath;
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ImageObserver;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL13;
/*     */ import org.lwjgl.util.glu.GLU;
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
/*     */ public final class TextureLoader
/*     */ {
/*  42 */   private static final Logger logger = Logger.getLogger(TextureLoader.class.getName());
/*     */   
/*  44 */   private static ByteBuffer dataBuffer = BufferUtil.newByteBuffer(1048576);
/*     */   
/*  46 */   private static int bufferOversized = 0;
/*     */ 
/*     */   
/*     */   public enum Filter
/*     */   {
/*  51 */     MIPMAP,
/*     */     
/*  53 */     LINEAR,
/*     */     
/*  55 */     NEAREST,
/*     */     
/*  57 */     MIPMAPNEAREST;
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
/*     */ 
/*     */ 
/*     */   
/*     */   static PreProcessedTextureData preprocessImage(BufferedImage img, boolean useScaling) {
/*  72 */     long startTime = System.nanoTime();
/*     */     
/*  74 */     int width = img.getWidth();
/*  75 */     int height = img.getHeight();
/*  76 */     float scale = 1.0F;
/*     */     
/*  78 */     if (useScaling) {
/*     */       
/*  80 */       int lMaximumTextureSize = Options.getTextureSize(Options.maxTextureSize);
/*  81 */       while (width > lMaximumTextureSize || height > lMaximumTextureSize) {
/*     */         
/*  83 */         width /= 2;
/*  84 */         height /= 2;
/*  85 */         scale /= 2.0F;
/*     */       } 
/*  87 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER) && scale != 1.0F)
/*     */       {
/*  89 */         logger.finer("Scaled texture from " + img.getWidth() + 'x' + img.getHeight() + " (WxH) to " + width + 'x' + height + " (WxH), scale: " + scale + ", MaxtextureSize is: " + lMaximumTextureSize);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  94 */     boolean hasAlpha = img.getColorModel().hasAlpha();
/*     */     
/*  96 */     BufferedImage targetImage = new BufferedImage(width, height, hasAlpha ? 6 : 5);
/*     */     
/*  98 */     Graphics2D g = (Graphics2D)targetImage.getGraphics();
/*  99 */     if (scale != 1.0F) {
/*     */       
/* 101 */       g.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
/* 102 */       g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
/* 103 */       g.setTransform(AffineTransform.getScaleInstance(scale, scale));
/*     */     } 
/* 105 */     if (hasAlpha)
/*     */     {
/* 107 */       g.setComposite(AlphaComposite.Src);
/*     */     }
/* 109 */     g.drawImage(img, 0, 0, (ImageObserver)null);
/* 110 */     g.dispose();
/*     */     
/* 112 */     byte[] data = (byte[])targetImage.getRaster().getDataElements(0, 0, width, height, null);
/*     */     
/* 114 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 116 */       logger.finer(((System.nanoTime() - startTime) / 1000L) + "us to load and scale image, scale: " + scale);
/*     */     }
/*     */     
/* 119 */     return new PreProcessedTextureData(data, width, height, hasAlpha);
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
/*     */ 
/*     */   
/*     */   public static boolean initProxyTexture(int size) {
/* 133 */     int format = getFormat(false, false);
/* 134 */     GL11.glTexImage2D(32868, 1, format, size, size, 0, 6407, 5121, (ByteBuffer)null);
/*     */     
/* 136 */     int realSize = GL11.glGetTexLevelParameteri(32868, 1, 4096);
/*     */     
/* 138 */     return (realSize == size);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean updateGifTexture(Texture texture, PreProcessedTextureData data, int frame) {
/* 143 */     int bufferShrinkThreshold = 1048576;
/* 144 */     byte[] rawBytes = data.getRaster(frame);
/*     */ 
/*     */     
/* 147 */     if (rawBytes.length > dataBuffer.capacity()) {
/*     */       
/* 149 */       int cap = dataBuffer.capacity();
/* 150 */       while (cap < rawBytes.length)
/*     */       {
/*     */         
/* 153 */         cap <<= 2;
/*     */       }
/* 155 */       BufferUtil.deallocate(dataBuffer);
/* 156 */       dataBuffer = BufferUtil.newByteBuffer(cap);
/*     */       
/* 158 */       if (Options.logExtraErrors.value())
/*     */       {
/* 160 */         System.out.println("Increasing image buffer to " + cap);
/*     */       }
/* 162 */       bufferOversized = 0;
/*     */     }
/* 164 */     else if (rawBytes.length > 1048576) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 170 */       if (rawBytes.length <= dataBuffer.capacity() / 4) {
/*     */         
/* 172 */         bufferOversized++;
/* 173 */         if (bufferOversized > 50)
/*     */         {
/* 175 */           bufferOversized = 0;
/* 176 */           int newCap = dataBuffer.capacity() / 4;
/* 177 */           BufferUtil.deallocate(dataBuffer);
/* 178 */           dataBuffer = BufferUtil.newByteBuffer(newCap);
/*     */           
/* 180 */           if (Options.logExtraErrors.value())
/*     */           {
/* 182 */             System.out.println("Decreasing image buffer to " + newCap);
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 188 */         bufferOversized = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 192 */     ByteBuffer bytes = dataBuffer;
/* 193 */     bytes.clear();
/* 194 */     bytes.put(rawBytes);
/* 195 */     bytes.flip();
/*     */     
/* 197 */     GL11.glBindTexture(3553, texture.getId());
/*     */     
/* 199 */     if (texture.hasAlpha()) {
/* 200 */       GL11.glTexSubImage2D(3553, 0, 0, 0, texture.getWidth(), texture.getHeight(), 6408, 5121, bytes);
/*     */     } else {
/* 202 */       GL11.glTexSubImage2D(3553, 0, 0, 0, texture.getWidth(), texture.getHeight(), 6407, 5121, bytes);
/*     */     } 
/* 204 */     return true;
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
/*     */   public static boolean initTexture(Texture texture, PreProcessedTextureData data, Filter filter, boolean doCompress, boolean useWrap, boolean anisotropicFiltering) {
/*     */     int format;
/* 228 */     GL11.glBindTexture(3553, texture.getId());
/*     */ 
/*     */     
/* 231 */     if (useWrap) {
/*     */       
/* 233 */       GL11.glTexParameteri(3553, 10242, 10497);
/* 234 */       GL11.glTexParameteri(3553, 10243, 10497);
/*     */     }
/*     */     else {
/*     */       
/* 238 */       GL11.glTexParameteri(3553, 10242, 33071);
/* 239 */       GL11.glTexParameteri(3553, 10243, 33071);
/*     */     } 
/*     */     
/* 242 */     switch (filter) {
/*     */       
/*     */       case MIPMAP:
/* 245 */         GL11.glTexParameteri(3553, 10240, 9729);
/* 246 */         GL11.glTexParameteri(3553, 10241, 9987);
/*     */         break;
/*     */       case LINEAR:
/* 249 */         GL11.glTexParameteri(3553, 10240, 9729);
/* 250 */         GL11.glTexParameteri(3553, 10241, 9729);
/*     */         break;
/*     */       case NEAREST:
/* 253 */         GL11.glTexParameteri(3553, 10240, 9728);
/* 254 */         GL11.glTexParameteri(3553, 10241, 9728);
/*     */         break;
/*     */       case MIPMAPNEAREST:
/* 257 */         GL11.glTexParameteri(3553, 10240, 9728);
/* 258 */         GL11.glTexParameteri(3553, 10241, 9985);
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 263 */     if (anisotropicFiltering) {
/* 264 */       GLHelper.setAnisotropicTextureFiltering();
/*     */     }
/*     */     
/* 267 */     int bufferShrinkThreshold = 1048576;
/*     */     
/* 269 */     byte[] rawBytes = data.getRaster();
/*     */ 
/*     */     
/* 272 */     if (rawBytes.length > dataBuffer.capacity()) {
/*     */       
/* 274 */       int cap = dataBuffer.capacity();
/* 275 */       while (cap < rawBytes.length)
/*     */       {
/*     */         
/* 278 */         cap <<= 2;
/*     */       }
/* 280 */       BufferUtil.deallocate(dataBuffer);
/* 281 */       dataBuffer = BufferUtil.newByteBuffer(cap);
/*     */       
/* 283 */       if (Options.logExtraErrors.value())
/*     */       {
/* 285 */         System.out.println("Increasing image buffer to " + cap);
/*     */       }
/* 287 */       bufferOversized = 0;
/*     */     }
/* 289 */     else if (rawBytes.length > 1048576) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 295 */       if (rawBytes.length <= dataBuffer.capacity() / 4) {
/*     */         
/* 297 */         bufferOversized++;
/* 298 */         if (bufferOversized > 50)
/*     */         {
/* 300 */           bufferOversized = 0;
/* 301 */           int newCap = dataBuffer.capacity() / 4;
/* 302 */           BufferUtil.deallocate(dataBuffer);
/* 303 */           dataBuffer = BufferUtil.newByteBuffer(newCap);
/*     */           
/* 305 */           if (Options.logExtraErrors.value())
/*     */           {
/* 307 */             System.out.println("Decreasing image buffer to " + newCap);
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 313 */         bufferOversized = 0;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 318 */     int width = data.getWidth();
/* 319 */     int height = data.getHeight();
/*     */     
/* 321 */     boolean hasAlpha = data.hasAlpha();
/*     */     
/* 323 */     boolean isDDS = data.isDDS();
/* 324 */     boolean isCompressed = data.isCompressed();
/*     */ 
/*     */     
/* 327 */     if (isDDS || isCompressed) {
/*     */ 
/*     */       
/* 330 */       boolean prevSet = Options.useCompressedTexture.value();
/* 331 */       boolean prevS3TC = Options.useCompressedTextureS3TC.value();
/*     */       
/* 333 */       if (isCompressed) {
/*     */         
/* 335 */         Options.useCompressedTexture.set(true);
/* 336 */         Options.useCompressedTextureS3TC.set(true);
/*     */       } 
/* 338 */       format = getFormat(hasAlpha, true);
/* 339 */       if (isCompressed) {
/*     */         
/* 341 */         Options.useCompressedTextureS3TC.set(prevS3TC);
/* 342 */         Options.useCompressedTexture.set(prevSet);
/*     */       } 
/*     */     } else {
/*     */       
/* 346 */       format = getFormat(hasAlpha, false);
/*     */     } 
/*     */     
/* 349 */     if (isDDS || isCompressed) {
/*     */ 
/*     */ 
/*     */       
/* 353 */       uploadPreCompressedTexture(data, format, (!isDDS && isCompressed));
/*     */ 
/*     */       
/* 356 */       dataBuffer.clear();
/*     */       
/* 358 */       int i = GL11.glGetTexLevelParameteri(3553, 0, 4096);
/* 359 */       assert i == width : "width: " + width + ", realWidth: " + i;
/* 360 */       return (i > 0);
/*     */     } 
/*     */     
/* 363 */     ByteBuffer bytes = dataBuffer;
/* 364 */     bytes.clear();
/* 365 */     bytes.put(rawBytes);
/* 366 */     bytes.flip();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 371 */     boolean isNonPowerOfTwo = (!FastMath.isPowerOfTwo(height) || !FastMath.isPowerOfTwo(width));
/*     */     
/* 373 */     boolean wantsMipmap = (filter == Filter.MIPMAP || filter == Filter.MIPMAPNEAREST);
/*     */     
/* 375 */     boolean requiresGluMipmap = (isNonPowerOfTwo && Options.useNonPowerOfTwo.disabled());
/*     */     
/* 377 */     boolean usegluBuildMipmap = (requiresGluMipmap || (wantsMipmap && Options.useAutoMipMaps.disabled()));
/*     */     
/* 379 */     if (!usegluBuildMipmap) {
/*     */       
/* 381 */       if (wantsMipmap)
/*     */       {
/* 383 */         if (Options.useAutoMipMaps.inCore()) {
/*     */           
/* 385 */           GL11.glTexParameteri(3553, 33169, 1);
/*     */         }
/* 387 */         else if (Options.useAutoMipMaps.inExtension()) {
/*     */           
/* 389 */           GL11.glTexParameteri(3553, 33169, 1);
/*     */         } 
/*     */       }
/*     */       
/* 393 */       if (hasAlpha) {
/* 394 */         GL11.glTexImage2D(3553, 0, format, width, height, 0, 6408, 5121, bytes);
/*     */       } else {
/* 396 */         GL11.glTexImage2D(3553, 0, format, width, height, 0, 6407, 5121, bytes);
/*     */       }
/*     */     
/*     */     }
/* 400 */     else if (hasAlpha) {
/* 401 */       GLU.gluBuild2DMipmaps(3553, format, width, height, 6408, 5121, bytes);
/*     */     } else {
/* 403 */       GLU.gluBuild2DMipmaps(3553, format, width, height, 6407, 5121, bytes);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 408 */     if (doCompress && GLHelper.canCompressTextures()) {
/*     */       int i;
/* 410 */       boolean wasError = false;
/* 411 */       boolean wasOOM = false;
/* 412 */       int error = GL11.glGetError();
/* 413 */       while (error != 0) {
/*     */         
/* 415 */         System.out.println("Problem with compressed textures: " + GLHelper.getGlErrorString(error));
/* 416 */         wasError = true;
/* 417 */         i = wasOOM | ((error == 1285) ? 1 : 0);
/* 418 */         error = GL11.glGetError();
/*     */       } 
/* 420 */       if (wasError) {
/*     */ 
/*     */         
/* 423 */         if (i == 0) {
/*     */           
/* 425 */           Options.useCompressedTexture.set(false);
/* 426 */           System.out.println("Error during compression, disabling compressed textures");
/* 427 */           return initTexture(texture, data, filter, false, useWrap, anisotropicFiltering);
/*     */         } 
/* 429 */         return false;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 435 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*     */       
/* 437 */       int lImageSize, lIsCompressed = GL11.glGetTexLevelParameteri(3553, 0, 34465);
/*     */       
/* 439 */       int lInternalFormat = GL11.glGetTexLevelParameteri(3553, 0, 4099);
/*     */ 
/*     */       
/* 442 */       if (isCompressed) {
/*     */         
/* 444 */         lImageSize = GL11.glGetTexLevelParameteri(3553, 0, 34464);
/*     */       }
/*     */       else {
/*     */         
/* 448 */         lImageSize = -1;
/*     */       } 
/* 450 */       logger.finer("Texture obj: " + texture + ", Is Compressed?: " + isCompressed + ", internal format: " + 
/* 451 */           GLHelper.getInternalTextureFormatAsString(lInternalFormat) + (isCompressed ? (", compressed image size: " + lImageSize) : ""));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 456 */       boolean wasOOM = false; int error;
/* 457 */       while ((error = GL11.glGetError()) != 0) {
/*     */         
/* 459 */         logger.warning("problem getting image details glTexImage2D " + GLU.gluGetString(error));
/* 460 */         if (error == 1285)
/* 461 */           wasOOM = true; 
/*     */       } 
/* 463 */       if (wasOOM) {
/* 464 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 469 */     if (!usegluBuildMipmap)
/*     */     {
/* 471 */       if (wantsMipmap);
/*     */     }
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
/* 488 */     int realWidth = GL11.glGetTexLevelParameteri(3553, 0, 4096);
/* 489 */     return (realWidth > 0);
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
/*     */   private static void uploadPreCompressedTexture(PreProcessedTextureData data, int format, boolean createMipmaps) {
/* 556 */     ByteBuffer bytes = dataBuffer;
/* 557 */     byte[] rawBytes = data.getRaster();
/* 558 */     int width = data.getWidth();
/* 559 */     int height = data.getHeight();
/* 560 */     int mipLevels = data.getMipMapCount();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 568 */     int maxSize = Options.getTextureSize(Options.maxTextureSize);
/* 569 */     int srcOffset = 0;
/* 570 */     int levelW = width;
/* 571 */     int levelH = height;
/* 572 */     int realLevel = 0;
/* 573 */     for (int level = 0; level < mipLevels; level++) {
/*     */ 
/*     */       
/* 576 */       int bufSize, pixelsArea = (levelW + 3 & 0xFFFFFFFC) * (levelH + 3 & 0xFFFFFFFC);
/*     */ 
/*     */ 
/*     */       
/* 580 */       if (data.getFOURCC() == 827611204) {
/* 581 */         bufSize = pixelsArea / 2;
/*     */       } else {
/* 583 */         bufSize = pixelsArea;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 589 */       assert rawBytes.length >= srcOffset + bufSize;
/*     */       
/* 591 */       if ((levelW <= maxSize && levelH <= maxSize) || level == mipLevels - 1) {
/*     */ 
/*     */         
/* 594 */         bytes.clear();
/* 595 */         bytes.put(rawBytes, srcOffset, bufSize);
/* 596 */         bytes.flip();
/*     */         
/*     */         int error;
/*     */         
/* 600 */         while ((error = GL11.glGetError()) != 0) {
/*     */           
/* 602 */           logger.warning("While cleaning error state: " + GLHelper.getGlErrorString(error));
/* 603 */           System.out.println("While cleaning error state: " + GLHelper.getGlErrorString(error));
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 608 */         GL13.glCompressedTexImage2D(3553, realLevel, format, levelW, levelH, 0, bytes);
/*     */         
/* 610 */         error = GL11.glGetError();
/* 611 */         if (error != 0) {
/*     */           
/* 613 */           logger.severe("glCompressedTexImage2D failed: " + GLHelper.getGlErrorString(error));
/* 614 */           System.out.println("glCompressedTexImage2D failed: " + GLHelper.getGlErrorString(error));
/*     */         } 
/* 616 */         realLevel++;
/*     */       } 
/* 618 */       srcOffset += bufSize;
/* 619 */       levelW /= 2;
/* 620 */       levelH /= 2;
/*     */       
/* 622 */       if (levelW == 0) levelW = 1; 
/* 623 */       if (levelH == 0) levelH = 1;
/*     */     
/*     */     } 
/* 626 */     GL11.glTexParameteri(3553, 33085, realLevel - 1);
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
/*     */   private static int getFormat(boolean hasAlpha, boolean doCompress) {
/* 638 */     if (doCompress)
/*     */     {
/* 640 */       if (GLHelper.canCompressTextures())
/*     */       {
/* 642 */         return hasAlpha ? 33779 : 33776;
/*     */       }
/*     */     }
/* 645 */     return hasAlpha ? 32856 : 32849;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\TextureLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */