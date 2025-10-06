/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.github.memo33.jsquish.Squish;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.cell.PlayerArmorBuilderComponent;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.awt.Color;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Image;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.Raster;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.imageio.ImageIO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PlayerTextureBuilder
/*     */   implements ComputeTextureTask
/*     */ {
/*     */   public static boolean DEBUG_MODE = false;
/*  31 */   private Logger logger = Logger.getLogger(PlayerTextureBuilder.class.getName());
/*     */   
/*     */   private BufferedImage result;
/*     */   
/*     */   private BufferedImage skinMask;
/*     */   private BufferedImage skin;
/*     */   private float scaleFactor;
/*  38 */   private static final Color clearWithTransparent = new Color(0, 0, 0, 0);
/*     */   
/*     */   private final ResourceUrl modelPath;
/*     */   
/*     */   private final String baseTextureName;
/*     */   private final String baseClothTextureName;
/*     */   private final String skinColourName;
/*     */   private final Map<String, PlayerArmorBuilderComponent> armorTexture;
/*     */   private final byte kingdomId;
/*  47 */   private String textureResolution = "1024";
/*     */   
/*     */   private final boolean default256;
/*     */   
/*     */   private final boolean compress;
/*     */   
/*     */   private String key;
/*     */ 
/*     */   
/*     */   public PlayerTextureBuilder(ResourceUrl modelPath, String baseTextureName, String baseClothTextureName, String skinColourName, Map<String, PlayerArmorBuilderComponent> armorTexture, byte kingdomId, boolean default256, boolean compress) {
/*  57 */     this.modelPath = modelPath;
/*  58 */     this.baseTextureName = baseTextureName;
/*  59 */     this.baseClothTextureName = baseClothTextureName;
/*  60 */     this.skinColourName = skinColourName;
/*  61 */     this.armorTexture = armorTexture;
/*  62 */     this.kingdomId = kingdomId;
/*  63 */     this.default256 = default256;
/*  64 */     this.compress = compress;
/*     */     
/*  66 */     creatKey();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void creatKey() {
/*  74 */     this.key = "base" + this.baseTextureName;
/*  75 */     this.key += "baseCloth" + this.baseClothTextureName;
/*  76 */     this.key += "skinColor" + this.skinColourName + getBirthKingdomName(this.kingdomId);
/*     */     
/*  78 */     if (this.default256)
/*     */     {
/*  80 */       this.key += "256";
/*     */     }
/*     */     
/*  83 */     for (Map.Entry<String, PlayerArmorBuilderComponent> it : this.armorTexture.entrySet()) {
/*     */       
/*  85 */       String texturePlace = it.getKey();
/*  86 */       PlayerArmorBuilderComponent component = it.getValue();
/*     */       
/*  88 */       if (component == null) {
/*     */         continue;
/*     */       }
/*  91 */       if (component.getTextureList() != null)
/*     */       {
/*  93 */         for (int i = 0; i < component.getTextureList().size(); i++)
/*     */         {
/*  95 */           this.key += texturePlace + (String)component.getTextureList().get(i);
/*     */         }
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKey() {
/* 104 */     return this.key;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PreProcessedTextureData call() {
/* 110 */     initialize();
/*     */     
/* 112 */     PreProcessedTextureData preProcessedTextureData = getPreProcessedTextureData();
/*     */     
/* 114 */     unLoad();
/*     */     
/* 116 */     return preProcessedTextureData;
/*     */   }
/*     */ 
/*     */   
/*     */   private void initialize() {
/* 121 */     int texSize = Options.getTextureSize(Options.maxTextureSize);
/*     */     
/* 123 */     if (this.default256)
/*     */     {
/* 125 */       texSize = 256;
/*     */     }
/*     */     
/* 128 */     this.scaleFactor = texSize / 2048.0F;
/*     */     
/* 130 */     this.textureResolution = String.valueOf(texSize);
/*     */     
/* 132 */     this.result = new BufferedImage(texSize, texSize, 5);
/* 133 */     this.skinMask = new BufferedImage(texSize, texSize, 2);
/* 134 */     this.skin = new BufferedImage(texSize, texSize, 2);
/*     */   }
/*     */ 
/*     */   
/*     */   private void unLoad() {
/* 139 */     this.result.flush();
/* 140 */     this.skinMask.flush();
/* 141 */     this.skin.flush();
/* 142 */     this.result = null;
/* 143 */     this.skinMask = null;
/* 144 */     this.skin = null;
/*     */   }
/*     */   
/*     */   private PreProcessedTextureData getPreProcessedTextureData() {
/*     */     PreProcessedTextureData preProcessedTextureData;
/* 149 */     if (this.armorTexture == null)
/*     */     {
/* 151 */       return null;
/*     */     }
/*     */     
/* 154 */     Graphics2D g = (Graphics2D)this.skinMask.getGraphics();
/*     */     
/* 156 */     BufferedImage baseImage = loadImage(this.modelPath, this.baseTextureName);
/* 157 */     if (baseImage != null) {
/*     */       
/* 159 */       drawImageToTexture(g, "base", baseImage);
/*     */ 
/*     */       
/* 162 */       BufferedImage image = loadImageWithKingdomSuffix(this.skinColourName, this.kingdomId);
/* 163 */       if (image != null)
/*     */       {
/* 165 */         this.skinMask = blendSkin(image);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 170 */     g = this.skinMask.createGraphics();
/*     */     
/* 172 */     baseImage = loadImage(this.modelPath, this.baseClothTextureName);
/* 173 */     if (baseImage != null)
/*     */     {
/* 175 */       drawImageToTexture(g, "base", baseImage);
/*     */     }
/*     */     
/* 178 */     for (Map.Entry<String, PlayerArmorBuilderComponent> it : this.armorTexture.entrySet()) {
/*     */       
/* 180 */       String texturePlace = it.getKey();
/* 181 */       PlayerArmorBuilderComponent component = it.getValue();
/*     */       
/* 183 */       if (component == null) {
/*     */         continue;
/*     */       }
/* 186 */       if (component.getTextureList() != null)
/*     */       {
/* 188 */         for (int i = 0; i < component.getTextureList().size(); i++) {
/*     */           
/* 190 */           String extraTextureName = component.getTextureList().get(i);
/*     */           
/* 192 */           if (extraTextureName != null) {
/*     */ 
/*     */             
/* 195 */             BufferedImage image1 = loadImage(this.modelPath, extraTextureName);
/*     */             
/* 197 */             if (image1 != null)
/*     */             {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 203 */               drawImageToTexture(g, texturePlace, image1); } 
/*     */           } 
/*     */         }  } 
/*     */     } 
/* 207 */     g.dispose();
/*     */     
/* 209 */     Graphics2D resultGraphics = (Graphics2D)this.result.getGraphics();
/* 210 */     resultGraphics.setBackground(clearWithTransparent);
/* 211 */     resultGraphics.clearRect(0, 0, this.result.getWidth(), this.result.getHeight());
/* 212 */     resultGraphics.drawImage(this.skinMask, 0, 0, this.result.getWidth(), this.result.getHeight(), null);
/* 213 */     resultGraphics.dispose();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     if (GLHelper.canCompressTextures() && this.compress) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 223 */       byte[] combined = new byte[Squish.getStorageRequirements(this.result.getWidth(), this.result.getHeight(), Squish.CompressionType.DXT1) + Squish.getStorageRequirements(this.result.getWidth() / 2, this.result.getHeight() / 2, Squish.CompressionType.DXT1) + Squish.getStorageRequirements(this.result.getWidth() / 4, this.result.getHeight() / 4, Squish.CompressionType.DXT1) + Squish.getStorageRequirements(this.result.getWidth() / 8, this.result.getHeight() / 8, Squish.CompressionType.DXT1)];
/*     */ 
/*     */       
/* 226 */       byte[] tex = compressDXT1(mipmapBytes(this.result, 1), this.result.getWidth(), this.result.getHeight());
/* 227 */       byte[] mip1 = compressDXT1(mipmapBytes(this.result, 2), this.result.getWidth() / 2, this.result.getHeight() / 2);
/* 228 */       byte[] mip2 = compressDXT1(mipmapBytes(this.result, 3), this.result.getWidth() / 4, this.result.getHeight() / 4);
/* 229 */       byte[] mip3 = compressDXT1(mipmapBytes(this.result, 4), this.result.getWidth() / 8, this.result.getHeight() / 8);
/*     */ 
/*     */       
/* 232 */       System.arraycopy(tex, 0, combined, 0, tex.length);
/* 233 */       System.arraycopy(mip1, 0, combined, tex.length, mip1.length);
/* 234 */       System.arraycopy(mip2, 0, combined, tex.length + mip1.length, mip2.length);
/* 235 */       System.arraycopy(mip3, 0, combined, tex.length + mip1.length + mip2.length, mip3.length);
/*     */ 
/*     */       
/* 238 */       preProcessedTextureData = new PreProcessedTextureData(combined, this.result.getWidth(), this.result.getHeight(), false, false, 827611204, 3);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 243 */       byte[] data = (byte[])this.result.getRaster().getDataElements(0, 0, this.result.getWidth(), this.result
/* 244 */           .getHeight(), null);
/*     */       
/* 246 */       preProcessedTextureData = new PreProcessedTextureData(data, this.result.getWidth(), this.result.getHeight(), false);
/*     */     } 
/* 248 */     return preProcessedTextureData;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private byte[] compressDXT1(byte[] img, int width, int height) {
/* 255 */     byte[] imgAlpha = new byte[width * height * 4];
/* 256 */     int idx = 0;
/* 257 */     for (int i = 0; i < imgAlpha.length; i++) {
/*     */       
/* 259 */       if ((i + 1) % 4 == 0) {
/*     */         
/* 261 */         imgAlpha[i] = -1;
/*     */       } else {
/*     */         
/* 264 */         imgAlpha[i] = img[idx];
/* 265 */         idx++;
/*     */       } 
/* 267 */     }  byte[] compressionResult = new byte[Squish.getStorageRequirements(width, height, Squish.CompressionType.DXT1)];
/* 268 */     Squish.compressImage(imgAlpha, width, height, compressionResult, Squish.CompressionType.DXT1, Squish.CompressionMethod.RANGE_FIT);
/* 269 */     return compressionResult;
/*     */   }
/*     */ 
/*     */   
/*     */   private byte[] mipmapBytes(BufferedImage image, int level) {
/* 274 */     int width = image.getWidth();
/* 275 */     int height = image.getHeight();
/*     */     
/* 277 */     int sizeDiv = (int)Math.pow(2.0D, (level - 1));
/* 278 */     BufferedImage scaled = new BufferedImage(width / sizeDiv, height / sizeDiv, 5);
/* 279 */     Image im = image.getScaledInstance(width / sizeDiv, height / sizeDiv, 16);
/* 280 */     scaled.getGraphics().drawImage(im, 0, 0, null);
/* 281 */     im.flush();
/*     */     
/* 283 */     byte[] ret = (byte[])scaled.getRaster().getDataElements(0, 0, width / sizeDiv, height / sizeDiv, null);
/* 284 */     scaled.flush();
/* 285 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage blendSkin(BufferedImage colourImage) {
/* 290 */     Graphics2D skinGraphics = this.skin.createGraphics();
/* 291 */     skinGraphics.setBackground(clearWithTransparent);
/* 292 */     skinGraphics.clearRect(0, 0, this.skin.getWidth(), this.skin.getHeight());
/*     */ 
/*     */     
/* 295 */     skinGraphics.drawImage(colourImage, 0, 0, this.skin.getWidth(), this.skin.getHeight(), null);
/*     */     
/* 297 */     skinGraphics.dispose();
/*     */     
/* 299 */     return blendWithOverlay(this.skinMask, this.skin, this.skin.getWidth(), this.skin.getHeight());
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
/*     */   private static BufferedImage blendWithOverlay(BufferedImage maskImage, BufferedImage colorImage, int width, int height) {
/* 377 */     float alpha = 1.0F;
/*     */     
/* 379 */     int maskType = maskImage.getType();
/* 380 */     int colorType = colorImage.getType();
/*     */     
/* 382 */     if (maskType != colorType)
/*     */     {
/*     */       
/* 385 */       return maskImage;
/*     */     }
/*     */     
/* 388 */     BufferedImage out = new BufferedImage(width, height, maskType);
/*     */     
/* 390 */     int[] maskRgb = new int[width];
/* 391 */     int[] colorRgb = new int[width];
/* 392 */     int[] outRgb = new int[width];
/* 393 */     WritableRaster raster = out.getRaster();
/*     */     
/* 395 */     Raster colorRaster = colorImage.getData();
/* 396 */     Raster maskRaster = maskImage.getData();
/* 397 */     for (int y = 0; y < height; y++) {
/*     */       
/* 399 */       maskRaster.getDataElements(0, y, width, 1, maskRgb);
/* 400 */       colorRaster.getDataElements(0, y, width, 1, colorRgb);
/*     */       
/* 402 */       for (int x = 0; x < width; x++) {
/*     */ 
/*     */         
/* 405 */         int rgb1 = maskRgb[x];
/* 406 */         int r1 = rgb1 >> 16 & 0xFF;
/* 407 */         int g1 = rgb1 >> 8 & 0xFF;
/* 408 */         int b1 = rgb1 & 0xFF;
/* 409 */         int a1 = rgb1 >> 24 & 0xFF;
/*     */         
/* 411 */         int rgb2 = colorRgb[x];
/* 412 */         int r2 = rgb2 >> 16 & 0xFF;
/* 413 */         int g2 = rgb2 >> 8 & 0xFF;
/* 414 */         int b2 = rgb2 & 0xFF;
/*     */ 
/*     */ 
/*     */         
/* 418 */         int r3 = (r2 < 128) ? (r2 * r1 >> 7) : (255 - ((255 - r2) * (255 - r1) >> 7));
/* 419 */         int g3 = (g2 < 128) ? (g2 * g1 >> 7) : (255 - ((255 - g2) * (255 - g1) >> 7));
/* 420 */         int b3 = (b2 < 128) ? (b2 * b1 >> 7) : (255 - ((255 - b2) * (255 - b1) >> 7));
/*     */ 
/*     */         
/* 423 */         outRgb[x] = (a1 & 0xFF) << 24 | ((int)(r2 + (r3 - r2) * 1.0F) & 0xFF) << 16 | ((int)(g2 + (g3 - g2) * 1.0F) & 0xFF) << 8 | (int)(b2 + (b3 - b2) * 1.0F) & 0xFF;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 428 */       raster.setDataElements(0, y, width, 1, outRgb);
/*     */     } 
/*     */     
/* 431 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithResolution(String textureName) {
/* 436 */     String resultTextureName = "";
/*     */     
/* 438 */     if (textureName != null)
/*     */     {
/* 440 */       if (textureName.indexOf('/') != -1) {
/*     */         
/* 442 */         String beginning = textureName.substring(0, textureName.indexOf('/'));
/* 443 */         String ending = textureName.substring(textureName.indexOf('/'));
/* 444 */         resultTextureName = beginning + "/" + this.textureResolution + ending;
/*     */       }
/*     */       else {
/*     */         
/* 448 */         resultTextureName = textureName;
/*     */       } 
/*     */     }
/*     */     
/* 452 */     return resultTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage loadImage(ResourceUrl path, String textureName) {
/* 457 */     String resultTextureName = getTextureNameWithResolution(textureName);
/*     */     
/* 459 */     BufferedImage image = null;
/*     */ 
/*     */     
/*     */     try {
/* 463 */       ResourceUrl url = path.derive(resultTextureName);
/* 464 */       image = ImageIO.read(url.openStream());
/*     */     }
/* 466 */     catch (Exception e) {
/*     */       
/* 468 */       if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */       {
/* 470 */         this.logger.log(Level.WARNING, "Could not load" + resultTextureName);
/*     */       }
/*     */     } 
/*     */     
/* 474 */     return image;
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage loadImageWithKingdomSuffix(String name, byte curKingdomId) {
/* 479 */     BufferedImage image = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 484 */       image = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(name + getBirthKingdomName(curKingdomId)));
/*     */     }
/* 486 */     catch (Exception e) {
/*     */       
/* 488 */       if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */       {
/* 490 */         this.logger.log(Level.WARNING, "Could not load" + name + getBirthKingdomName(curKingdomId));
/*     */       }
/*     */     } 
/*     */     
/* 494 */     if (image == null) {
/*     */       
/*     */       try {
/*     */         
/* 498 */         image = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(name + "Default"));
/*     */       }
/* 500 */       catch (Exception e) {
/*     */         
/* 502 */         if (Options.USE_DEV_DEBUG && DEBUG_MODE)
/*     */         {
/* 504 */           this.logger.log(Level.WARNING, "Could not load" + name + "Default");
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 509 */     return image;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getBirthKingdomName(byte kingdomId) {
/* 514 */     String baseTextureName = "Default";
/* 515 */     switch (kingdomId)
/*     */     
/*     */     { case 2:
/* 518 */         baseTextureName = "Default";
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
/* 534 */         return baseTextureName;case 1: baseTextureName = "Hots"; return baseTextureName;case 4: baseTextureName = "Jk"; return baseTextureName;case 8: baseTextureName = "Mr"; return baseTextureName; }  baseTextureName = "Default"; return baseTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawImageToTexture(Graphics2D g, String texturePlace, BufferedImage textureToDraw) {
/* 539 */     if (texturePlace == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 544 */     int textureWidht = textureToDraw.getWidth();
/* 545 */     int textureHeight = textureToDraw.getHeight();
/*     */     
/* 547 */     if (texturePlace.equals("head")) {
/*     */       
/* 549 */       g.drawImage(textureToDraw, 0, (int)(1432.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 551 */     else if (texturePlace.equals("legs")) {
/*     */       
/* 553 */       g.drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), (int)(906.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 555 */     else if (texturePlace.equals("LLL")) {
/*     */       
/* 557 */       g.drawImage(textureToDraw, (int)(1564.0F * this.scaleFactor), (int)(1412.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     
/*     */     }
/* 560 */     else if (texturePlace.equals("LLR")) {
/*     */       
/* 562 */       g.drawImage(textureToDraw, (int)(1080.0F * this.scaleFactor), (int)(1412.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     
/*     */     }
/* 565 */     else if (texturePlace.equals("torso")) {
/*     */       
/* 567 */       g.drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, null);
/*     */     }
/* 569 */     else if (texturePlace.equals("UAL")) {
/*     */       
/* 571 */       g.drawImage(textureToDraw, (int)(1574.0F * this.scaleFactor), 0, textureWidht, textureHeight, null);
/*     */     }
/* 573 */     else if (texturePlace.equals("UAR")) {
/*     */       
/* 575 */       g.drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), 0, textureWidht, textureHeight, null);
/*     */     }
/* 577 */     else if (texturePlace.equals("LAL")) {
/*     */       
/* 579 */       g.drawImage(textureToDraw, (int)(1574.0F * this.scaleFactor), (int)(378.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 581 */     else if (texturePlace.equals("LAR")) {
/*     */       
/* 583 */       g.drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), (int)(378.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 585 */     else if (texturePlace.equals("handL")) {
/*     */       
/* 587 */       g.drawImage(textureToDraw, (int)(350.0F * this.scaleFactor), (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 589 */     else if (texturePlace.equals("handR")) {
/*     */       
/* 591 */       g.drawImage(textureToDraw, 0, (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 593 */     else if (texturePlace.equals("footL")) {
/*     */       
/* 595 */       g.drawImage(textureToDraw, (int)(700.0F * this.scaleFactor), (int)(1278.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 597 */     else if (texturePlace.equals("footR")) {
/*     */       
/* 599 */       g.drawImage(textureToDraw, (int)(700.0F * this.scaleFactor), (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 601 */     else if (texturePlace.equals("tasset")) {
/*     */       
/* 603 */       g.drawImage(textureToDraw, 0, (int)(699.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 605 */     else if (texturePlace.equals("cape")) {
/*     */       
/* 607 */       g.drawImage(textureToDraw, (int)(934.0F * this.scaleFactor), (int)(1466.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 609 */     else if (texturePlace.equals("belt")) {
/*     */       
/* 611 */       g.drawImage(textureToDraw, (int)(1020.0F * this.scaleFactor), 0, textureWidht, textureHeight, null);
/*     */     }
/* 613 */     else if (texturePlace.equals("helmetNeck")) {
/*     */       
/* 615 */       g.drawImage(textureToDraw, 0, (int)(1432.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 617 */     else if (texturePlace.equals("helmetTorso")) {
/*     */       
/* 619 */       g.drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, null);
/*     */     }
/* 621 */     else if (texturePlace.equals("tabardTop")) {
/*     */       
/* 623 */       g.drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, null);
/*     */     }
/* 625 */     else if (texturePlace.equals("tabardDown")) {
/*     */       
/* 627 */       g.drawImage(textureToDraw, (int)(670.0F * this.scaleFactor), (int)(1466.0F * this.scaleFactor), textureWidht, textureHeight, null);
/*     */     }
/* 629 */     else if (texturePlace.equals("base")) {
/*     */       
/* 631 */       g.drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, null);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\PlayerTextureBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */