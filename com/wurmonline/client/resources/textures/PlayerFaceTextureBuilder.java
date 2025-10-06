/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.cell.PlayerFace;
/*     */ import java.awt.Color;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ImageObserver;
/*     */ import java.awt.image.Raster;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.imageio.ImageIO;
/*     */ 
/*     */ 
/*     */ public class PlayerFaceTextureBuilder
/*     */   implements ComputeTextureTask
/*     */ {
/*     */   public static boolean DEBUG_MODE = false;
/*  21 */   private Logger logger = Logger.getLogger(PlayerFaceTextureBuilder.class.getName());
/*     */   
/*     */   private BufferedImage faceResult;
/*     */   private BufferedImage skinResult;
/*     */   private BufferedImage hairResult;
/*     */   private BufferedImage hairCombinedMask;
/*  27 */   private final Color clearWithTransparent = new Color(0, 0, 0, 0);
/*  28 */   private float scaleFactor = 1.0F;
/*     */   
/*     */   private final PlayerFace playerFace;
/*     */   
/*     */   private final byte birthKingdomId;
/*     */   
/*     */   private final boolean isMale;
/*     */   private final String sex;
/*  36 */   private int texSize = 1024;
/*  37 */   private String textureResolution = "1024";
/*     */   
/*     */   private String key;
/*     */   
/*     */   private final boolean default256;
/*     */ 
/*     */   
/*     */   public PlayerFaceTextureBuilder(PlayerFace playerFace, byte birthKingdomId, boolean isMale, boolean default256) {
/*  45 */     this.playerFace = playerFace;
/*  46 */     this.birthKingdomId = birthKingdomId;
/*  47 */     this.isMale = isMale;
/*  48 */     this.default256 = default256;
/*     */     
/*  50 */     this.sex = isMale ? "" : ".female";
/*     */     
/*  52 */     creatKey();
/*     */   }
/*     */ 
/*     */   
/*     */   private void creatKey() {
/*  57 */     String sex1 = this.isMale ? ".male" : ".female";
/*  58 */     this.key = this.playerFace.getFaceId() + getBirthKingdomName(this.birthKingdomId) + sex1;
/*     */     
/*  60 */     if (this.default256)
/*     */     {
/*  62 */       this.key += "256";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKey() {
/*  69 */     return this.key;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PreProcessedTextureData call() {
/*  75 */     initializeFace();
/*     */     
/*  77 */     PreProcessedTextureData preProcessedTextureData = getPreProcessedTextureData();
/*     */     
/*  79 */     unLoad();
/*     */     
/*  81 */     return preProcessedTextureData;
/*     */   }
/*     */ 
/*     */   
/*     */   private void initializeFace() {
/*  86 */     this.texSize = Options.getTextureSize(Options.maxTextureSize);
/*     */ 
/*     */     
/*  89 */     if (this.texSize == 1024)
/*     */     {
/*  91 */       this.texSize = 512;
/*     */     }
/*     */ 
/*     */     
/*  95 */     this.texSize = Math.min(this.texSize, 1024);
/*     */     
/*  97 */     if (this.default256)
/*     */     {
/*  99 */       this.texSize = 256;
/*     */     }
/*     */     
/* 102 */     this.textureResolution = String.valueOf(this.texSize);
/*     */     
/* 104 */     this.scaleFactor = this.texSize / 1024.0F;
/*     */     
/* 106 */     this.faceResult = new BufferedImage(this.texSize, this.texSize, 2);
/* 107 */     this.skinResult = new BufferedImage(this.texSize, this.texSize, 2);
/* 108 */     this.hairResult = new BufferedImage(this.texSize, this.texSize, 2);
/* 109 */     this.hairCombinedMask = new BufferedImage(this.texSize, this.texSize, 2);
/*     */   }
/*     */ 
/*     */   
/*     */   private void unLoad() {
/* 114 */     this.faceResult.flush();
/* 115 */     this.skinResult.flush();
/* 116 */     this.hairResult.flush();
/* 117 */     this.hairCombinedMask.flush();
/* 118 */     this.faceResult = null;
/* 119 */     this.skinResult = null;
/* 120 */     this.hairResult = null;
/* 121 */     this.hairCombinedMask = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private PreProcessedTextureData getPreProcessedTextureData() {
/* 126 */     drawHairTexture(this.playerFace);
/*     */     
/* 128 */     drawFaceImageToTintedTexture(this.playerFace, this.birthKingdomId);
/*     */     
/* 130 */     BufferedImage finalTexture = new BufferedImage(this.texSize, this.texSize, 5);
/*     */     
/* 132 */     drawFaceImageToFinalTexture(finalTexture, this.playerFace);
/*     */     
/* 134 */     byte[] data = (byte[])finalTexture.getRaster().getDataElements(0, 0, finalTexture.getWidth(), finalTexture
/* 135 */         .getHeight(), null);
/*     */ 
/*     */     
/* 138 */     PreProcessedTextureData preProcessedTextureData = new PreProcessedTextureData(data, finalTexture.getWidth(), finalTexture.getHeight(), false);
/*     */     
/* 140 */     return preProcessedTextureData;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void drawHairTexture(PlayerFace curPlayerFace) {
/* 146 */     Graphics2D combinedMaskGraphics = (Graphics2D)this.hairCombinedMask.getGraphics();
/* 147 */     combinedMaskGraphics.setBackground(this.clearWithTransparent);
/* 148 */     combinedMaskGraphics.clearRect(0, 0, this.texSize, this.texSize);
/*     */ 
/*     */     
/* 151 */     BufferedImage hairImage = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getHairTypeTextureName()));
/* 152 */     if (hairImage != null)
/*     */     {
/* 154 */       combinedMaskGraphics.drawImage(hairImage, 0, 0, hairImage.getWidth(), hairImage.getHeight(), null);
/*     */     }
/*     */     
/* 157 */     BufferedImage facialHairImage = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getFacialHairTextureName()));
/* 158 */     if (facialHairImage != null)
/*     */     {
/* 160 */       combinedMaskGraphics.drawImage(facialHairImage, 0, (int)(250.0F * this.scaleFactor), facialHairImage.getWidth(), facialHairImage.getHeight(), null);
/*     */     }
/* 162 */     combinedMaskGraphics.dispose();
/*     */     
/* 164 */     Graphics2D hairGraphics = (Graphics2D)this.hairResult.getGraphics();
/* 165 */     hairGraphics.setBackground(this.clearWithTransparent);
/* 166 */     hairGraphics.clearRect(0, 0, this.texSize, this.texSize);
/*     */ 
/*     */     
/* 169 */     BufferedImage colorImage = loadImageWithKingdomSuffix(curPlayerFace.getHairColorTextureName(), this.birthKingdomId);
/* 170 */     if (colorImage != null)
/*     */     {
/* 172 */       hairGraphics.drawImage(colorImage, 0, 0, this.texSize, this.texSize, null);
/*     */     }
/*     */     
/* 175 */     hairGraphics.dispose();
/*     */     
/* 177 */     this.hairResult = blendWithMultiply(this.hairCombinedMask, this.hairResult, this.texSize, this.texSize);
/*     */     
/* 179 */     this.hairCombinedMask.flush();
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
/*     */   private void drawFaceImageToTintedTexture(PlayerFace curPlayerFace, byte curKingdomId) {
/* 191 */     Graphics2D g = (Graphics2D)this.faceResult.getGraphics();
/*     */     
/* 193 */     int w = 0;
/* 194 */     int h = 0;
/*     */ 
/*     */     
/* 197 */     BufferedImage image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getHeadTypeTextureName()));
/* 198 */     if (image != null) {
/*     */       
/* 200 */       w = image.getWidth();
/* 201 */       h = image.getHeight();
/* 202 */       g.drawImage(image, 0, 0, w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 206 */     image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getEyeTypeTextureName()));
/* 207 */     if (image != null) {
/*     */       
/* 209 */       w = image.getWidth();
/* 210 */       h = image.getHeight();
/* 211 */       g.drawImage(image, 0, (int)(355.0F * this.scaleFactor), (ImageObserver)null);
/*     */     } 
/*     */ 
/*     */     
/* 215 */     image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getEyeBrowTypeTextureName()));
/* 216 */     if (image != null) {
/*     */       
/* 218 */       w = image.getWidth();
/* 219 */       h = image.getHeight();
/* 220 */       g.drawImage(image, (int)(20.0F * this.scaleFactor), (int)(335.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 224 */     image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getChinTypeTextureName()));
/* 225 */     if (image != null) {
/*     */       
/* 227 */       w = image.getWidth();
/* 228 */       h = image.getHeight();
/* 229 */       g.drawImage(image, 0, (int)(515.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 233 */     image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getnoseTypeTextureName()));
/* 234 */     if (image != null) {
/*     */       
/* 236 */       w = image.getWidth();
/* 237 */       h = image.getHeight();
/* 238 */       g.drawImage(image, 0, (int)(355.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 242 */     image = loadFaceImage(getTextureNameWithSexSufix(curPlayerFace.getComplexionTypeTextureName()));
/* 243 */     if (image != null) {
/*     */       
/* 245 */       w = image.getWidth();
/* 246 */       h = image.getHeight();
/* 247 */       g.drawImage(image, 0, (int)(205.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 251 */     image = loadImageWithKingdomSuffix(curPlayerFace.getSkinColorTextureName(), curKingdomId);
/* 252 */     if (image != null) {
/*     */       
/* 254 */       Graphics2D skinGraphics = (Graphics2D)this.skinResult.getGraphics();
/* 255 */       skinGraphics.setBackground(this.clearWithTransparent);
/* 256 */       skinGraphics.clearRect(0, 0, this.texSize, this.texSize);
/*     */ 
/*     */       
/* 259 */       skinGraphics.drawImage(image, 0, 0, this.texSize, this.texSize, null);
/* 260 */       skinGraphics.dispose();
/*     */       
/* 262 */       this.faceResult = blendWithOverlay(this.faceResult, this.skinResult, this.texSize, this.texSize);
/*     */     } 
/*     */     
/* 265 */     g.dispose();
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawFaceImageToFinalTexture(BufferedImage finalTexture, PlayerFace curPlayerFace) {
/* 270 */     Graphics2D finishedGraphics = (Graphics2D)finalTexture.getGraphics();
/*     */     
/* 272 */     int w = 0;
/* 273 */     int h = 0;
/*     */ 
/*     */     
/* 276 */     BufferedImage image = loadFaceImage(getTextureNameWithSexSufix("eyeWhite"));
/* 277 */     if (image != null) {
/*     */       
/* 279 */       w = image.getWidth();
/* 280 */       h = image.getHeight();
/* 281 */       finishedGraphics.drawImage(image, (int)(64.0F * this.scaleFactor), (int)(409.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */ 
/*     */     
/* 285 */     image = loadImageWithKingdomSuffix(getTextureNameWithSexSufix(curPlayerFace.getEyeColorTextureName()), this.birthKingdomId);
/* 286 */     if (image != null) {
/*     */       
/* 288 */       w = image.getWidth();
/* 289 */       h = image.getHeight();
/* 290 */       finishedGraphics.drawImage(image, (int)(74.0F * this.scaleFactor), (int)(415.0F * this.scaleFactor), w, h, null);
/*     */     } 
/*     */     
/* 293 */     finishedGraphics.drawImage(this.faceResult, 0, 0, this.faceResult.getWidth(), this.faceResult
/* 294 */         .getHeight(), null);
/*     */     
/* 296 */     finishedGraphics.drawImage(this.hairResult, 0, 0, this.hairResult.getWidth(), this.hairResult
/* 297 */         .getHeight(), null);
/*     */     
/* 299 */     finishedGraphics.dispose();
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage loadImageWithKingdomSuffix(String name, byte kingdomId) {
/* 304 */     BufferedImage image = null;
/* 305 */     String resultTextureName = name + getBirthKingdomName(kingdomId) + "." + this.textureResolution;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 310 */       image = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(resultTextureName));
/*     */     }
/* 312 */     catch (Exception e) {
/*     */       
/* 314 */       if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */       {
/* 316 */         this.logger.log(Level.WARNING, "Could not load" + resultTextureName);
/*     */       }
/*     */     } 
/*     */     
/* 320 */     if (image == null) {
/*     */       
/* 322 */       resultTextureName = name + "Default." + this.textureResolution;
/*     */       
/*     */       try {
/* 325 */         image = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(resultTextureName));
/*     */       }
/* 327 */       catch (Exception e) {
/*     */         
/* 329 */         if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */         {
/* 331 */           this.logger.log(Level.WARNING, "Could not load" + resultTextureName);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 336 */     return image;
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
/*     */   private static BufferedImage blendWithMultiply(BufferedImage maskImage, BufferedImage colorImage, int width, int heigth) {
/* 348 */     float alpha = 1.0F;
/*     */     
/* 350 */     int maskType = maskImage.getType();
/* 351 */     int colorType = colorImage.getType();
/*     */     
/* 353 */     if (maskType != colorType)
/*     */     {
/*     */       
/* 356 */       return maskImage;
/*     */     }
/*     */     
/* 359 */     BufferedImage out = new BufferedImage(width, heigth, maskType);
/*     */     
/* 361 */     int[] maskRgb = new int[width];
/* 362 */     int[] colorRgb = new int[width];
/* 363 */     int[] outRgb = new int[width];
/* 364 */     WritableRaster raster = out.getRaster();
/*     */     
/* 366 */     Raster colorRaster = colorImage.getData();
/* 367 */     Raster maskRaster = maskImage.getData();
/* 368 */     for (int y = 0; y < heigth; y++) {
/*     */       
/* 370 */       maskRaster.getDataElements(0, y, width, 1, maskRgb);
/* 371 */       colorRaster.getDataElements(0, y, width, 1, colorRgb);
/*     */       
/* 373 */       for (int x = 0; x < width; x++) {
/*     */ 
/*     */         
/* 376 */         int rgb1 = maskRgb[x];
/* 377 */         int r1 = rgb1 >> 16 & 0xFF;
/* 378 */         int g1 = rgb1 >> 8 & 0xFF;
/* 379 */         int b1 = rgb1 & 0xFF;
/* 380 */         int a1 = rgb1 >> 24 & 0xFF;
/*     */         
/* 382 */         int rgb2 = colorRgb[x];
/* 383 */         int r2 = rgb2 >> 16 & 0xFF;
/* 384 */         int g2 = rgb2 >> 8 & 0xFF;
/* 385 */         int b2 = rgb2 & 0xFF;
/*     */ 
/*     */ 
/*     */         
/* 389 */         int r3 = r1 * r2 / 255;
/* 390 */         int g3 = g1 * g2 / 255;
/* 391 */         int b3 = b1 * b2 / 255;
/*     */ 
/*     */         
/* 394 */         outRgb[x] = (a1 & 0xFF) << 24 | ((int)(r2 + (r3 - r2) * 1.0F) & 0xFF) << 16 | ((int)(g2 + (g3 - g2) * 1.0F) & 0xFF) << 8 | (int)(b2 + (b3 - b2) * 1.0F) & 0xFF;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 399 */       raster.setDataElements(0, y, width, 1, outRgb);
/*     */     } 
/*     */     
/* 402 */     return out;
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
/*     */   private static BufferedImage blendWithOverlay(BufferedImage maskImage, BufferedImage colorImage, int width, int height) {
/* 414 */     float alpha = 1.0F;
/*     */     
/* 416 */     int maskType = maskImage.getType();
/* 417 */     int colorType = colorImage.getType();
/*     */     
/* 419 */     if (maskType != colorType)
/*     */     {
/*     */       
/* 422 */       return maskImage;
/*     */     }
/*     */     
/* 425 */     BufferedImage out = new BufferedImage(width, height, maskType);
/*     */     
/* 427 */     int[] maskRgb = new int[width];
/* 428 */     int[] colorRgb = new int[width];
/* 429 */     int[] outRgb = new int[width];
/* 430 */     WritableRaster raster = out.getRaster();
/*     */     
/* 432 */     Raster colorRaster = colorImage.getData();
/* 433 */     Raster maskRaster = maskImage.getData();
/* 434 */     for (int y = 0; y < height; y++) {
/*     */       
/* 436 */       maskRaster.getDataElements(0, y, width, 1, maskRgb);
/* 437 */       colorRaster.getDataElements(0, y, width, 1, colorRgb);
/*     */       
/* 439 */       for (int x = 0; x < width; x++) {
/*     */ 
/*     */         
/* 442 */         int rgb1 = maskRgb[x];
/* 443 */         int r1 = rgb1 >> 16 & 0xFF;
/* 444 */         int g1 = rgb1 >> 8 & 0xFF;
/* 445 */         int b1 = rgb1 & 0xFF;
/* 446 */         int a1 = rgb1 >> 24 & 0xFF;
/*     */         
/* 448 */         int rgb2 = colorRgb[x];
/* 449 */         int r2 = rgb2 >> 16 & 0xFF;
/* 450 */         int g2 = rgb2 >> 8 & 0xFF;
/* 451 */         int b2 = rgb2 & 0xFF;
/*     */ 
/*     */ 
/*     */         
/* 455 */         int r3 = (r2 < 128) ? (r2 * r1 >> 7) : (255 - ((255 - r2) * (255 - r1) >> 7));
/* 456 */         int g3 = (g2 < 128) ? (g2 * g1 >> 7) : (255 - ((255 - g2) * (255 - g1) >> 7));
/* 457 */         int b3 = (b2 < 128) ? (b2 * b1 >> 7) : (255 - ((255 - b2) * (255 - b1) >> 7));
/*     */ 
/*     */         
/* 460 */         outRgb[x] = (a1 & 0xFF) << 24 | ((int)(r2 + (r3 - r2) * 1.0F) & 0xFF) << 16 | ((int)(g2 + (g3 - g2) * 1.0F) & 0xFF) << 8 | (int)(b2 + (b3 - b2) * 1.0F) & 0xFF;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 465 */       raster.setDataElements(0, y, width, 1, outRgb);
/*     */     } 
/*     */     
/* 468 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage loadFaceImage(String name) {
/* 473 */     BufferedImage image = null;
/* 474 */     String resultTextureName = name + "." + this.textureResolution;
/*     */     
/*     */     try {
/* 477 */       image = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(resultTextureName));
/*     */     }
/* 479 */     catch (Exception e) {
/*     */       
/* 481 */       if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */       {
/* 483 */         this.logger.log(Level.WARNING, "Could not load" + resultTextureName);
/*     */       }
/*     */     } 
/*     */     
/* 487 */     return image;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithSexSufix(String textureName) {
/* 492 */     return textureName + this.sex;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getBirthKingdomName(byte kingdomId) {
/* 497 */     String baseTextureName = "Default";
/* 498 */     switch (kingdomId)
/*     */     
/*     */     { case 2:
/* 501 */         baseTextureName = "Default";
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
/* 517 */         return baseTextureName;case 1: baseTextureName = "Hots"; return baseTextureName;case 4: baseTextureName = "Jk"; return baseTextureName;case 8: baseTextureName = "Mr"; return baseTextureName; }  baseTextureName = "Default"; return baseTextureName;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\PlayerFaceTextureBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */