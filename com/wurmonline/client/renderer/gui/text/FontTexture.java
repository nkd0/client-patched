/*     */ package com.wurmonline.client.renderer.gui.text;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.textures.ImageTexture;
/*     */ import com.wurmonline.client.resources.textures.ImageTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.FontMetrics;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ImageObserver;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class FontTexture
/*     */ {
/*     */   private static final int MIN_TEX_SIZE = 256;
/*     */   private final Font f;
/*     */   private final FontMetrics fm;
/*     */   private final Object fontAntialias;
/*     */   private int texSize;
/*     */   private boolean texturesDone = false;
/*  32 */   private int fontHeight = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Map<Character, CharDetails> charMap;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final boolean enhancedSet;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  47 */   private int[][] charsToLoad = new int[][] { { 32, 126 }, { 161, 255 }, { 880, 1023 }, { 1024, 1327 }, { 257, 560 } };
/*     */ 
/*     */   
/*     */   private ImageTexture fontTexture;
/*     */ 
/*     */ 
/*     */   
/*     */   static final class CharDetails
/*     */   {
/*     */     final int width;
/*     */ 
/*     */     
/*     */     final int height;
/*     */ 
/*     */     
/*     */     final float u0;
/*     */ 
/*     */     
/*     */     final float u1;
/*     */     
/*     */     final float v0;
/*     */     
/*     */     final float v1;
/*     */ 
/*     */     
/*     */     CharDetails(int width, int height, float u0, float v0, float u1, float v1) {
/*  73 */       this.width = width;
/*  74 */       this.height = height;
/*  75 */       this.u0 = u0;
/*  76 */       this.v0 = v0;
/*  77 */       this.u1 = u1;
/*  78 */       this.v1 = v1;
/*     */     }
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
/*     */   FontTexture(Font f, boolean enhanced) {
/*  92 */     this.f = f;
/*  93 */     this.enhancedSet = enhanced;
/*     */     
/*  95 */     int charCount = 0;
/*  96 */     int endPos = this.enhancedSet ? this.charsToLoad.length : 1;
/*  97 */     for (int i = 0; i < endPos; i++)
/*     */     {
/*  99 */       charCount += this.charsToLoad[i][1] - this.charsToLoad[i][0];
/*     */     }
/*     */     
/* 102 */     this.charMap = new HashMap<>(charCount + charCount / 2);
/* 103 */     this.texSize = Options.getTextureSize(Options.maxTextureSize);
/*     */ 
/*     */     
/* 106 */     FontMetrics fontMetrics = null;
/*     */ 
/*     */     
/* 109 */     BufferedImage bTest = new BufferedImage(1, 1, 6);
/* 110 */     Graphics2D g2d = bTest.createGraphics();
/* 111 */     g2d.setFont(f);
/* 112 */     fontMetrics = g2d.getFontMetrics();
/*     */     
/* 114 */     int maxHeight = fontMetrics.getHeight();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     int overallWidth = 0;
/* 120 */     for (int j = 0; j < endPos; j++) {
/*     */       
/* 122 */       int minChar = this.charsToLoad[j][0];
/* 123 */       int maxChar = this.charsToLoad[j][1];
/*     */       
/* 125 */       for (int ch = minChar; ch <= maxChar; ch++)
/*     */       {
/* 127 */         overallWidth += fontMetrics.charWidth(ch);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 132 */     while (Math.ceil((overallWidth / 0.5F * this.texSize)) <= (this.texSize / 2.0F * maxHeight))
/*     */     {
/* 134 */       this.texSize /= 2;
/*     */     }
/*     */ 
/*     */     
/* 138 */     this.fm = fontMetrics;
/*     */     
/* 140 */     switch (Options.enableFontSmoothing.value()) {
/*     */       
/*     */       case 0:
/* 143 */         this.fontAntialias = RenderingHints.VALUE_TEXT_ANTIALIAS_OFF;
/*     */         return;
/*     */       case 1:
/* 146 */         this.fontAntialias = RenderingHints.VALUE_TEXT_ANTIALIAS_GASP;
/*     */         return;
/*     */       case 2:
/* 149 */         this.fontAntialias = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;
/*     */         return;
/*     */     } 
/* 152 */     this.fontAntialias = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/*     */     String fontStyle;
/* 159 */     switch (this.f.getStyle()) {
/*     */       
/*     */       case 1:
/* 162 */         fontStyle = ", bold";
/*     */         break;
/*     */       case 2:
/* 165 */         fontStyle = ", italic";
/*     */         break;
/*     */       default:
/* 168 */         fontStyle = "";
/*     */         break;
/*     */     } 
/* 171 */     System.out.println("Initializing font texture for " + this.f
/* 172 */         .getFamily() + " (" + this.f.getSize() + fontStyle + "). Texture Size: " + this.texSize);
/*     */     
/* 174 */     createSet();
/* 175 */     this.texturesDone = true;
/*     */   }
/*     */ 
/*     */   
/*     */   private BufferedImage getFontImage(char ch) {
/* 180 */     int charwidth = this.fm.charWidth(ch);
/*     */     
/* 182 */     if (charwidth <= 0) charwidth = 1; 
/* 183 */     if (ch == 'W') charwidth++;
/*     */     
/* 185 */     int charheight = this.fm.getHeight();
/* 186 */     if (charheight <= 0) charheight = this.f.getSize();
/*     */ 
/*     */     
/* 189 */     BufferedImage charImage = new BufferedImage(charwidth, charheight, 6);
/* 190 */     Graphics2D g = charImage.createGraphics();
/* 191 */     g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
/* 192 */     g.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
/* 193 */     g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, this.fontAntialias);
/* 194 */     g.setFont(this.f);
/*     */     
/* 196 */     g.setColor(Color.WHITE);
/* 197 */     int charX = (ch == 'W') ? 1 : 0;
/* 198 */     int charY = 0;
/* 199 */     g.drawString(String.valueOf(ch), charX, 0 + this.fm.getAscent());
/*     */     
/* 201 */     return charImage;
/*     */   }
/*     */ 
/*     */   
/*     */   private void createSet() {
/* 206 */     BufferedImage imgTemp = new BufferedImage(this.texSize, this.texSize, 6);
/* 207 */     Graphics2D g = imgTemp.createGraphics();
/*     */     
/* 209 */     g.setColor(new Color(255, 255, 255, 0));
/* 210 */     g.fillRect(0, 0, this.texSize, this.texSize);
/*     */     
/* 212 */     int rowHeight = 0;
/* 213 */     int positionX = 0;
/* 214 */     int positionY = 0;
/*     */     
/* 216 */     int endPos = this.enhancedSet ? this.charsToLoad.length : 1;
/* 217 */     for (int i = 0; i < endPos; i++) {
/*     */       
/* 219 */       int minChar = this.charsToLoad[i][0];
/* 220 */       int maxChar = this.charsToLoad[i][1];
/*     */       
/* 222 */       for (int j = minChar; j <= maxChar; j++) {
/*     */         
/* 224 */         char ch = (char)j;
/*     */         
/* 226 */         BufferedImage fontImage = getFontImage(ch);
/*     */         
/* 228 */         int charWidth = fontImage.getWidth();
/* 229 */         int charHeight = fontImage.getHeight();
/*     */         
/* 231 */         if (positionX + charWidth >= this.texSize) {
/*     */           
/* 233 */           positionX = 0;
/* 234 */           positionY += rowHeight;
/* 235 */           rowHeight = 0;
/*     */         } 
/*     */         
/* 238 */         if (positionY + charHeight > this.texSize) {
/*     */           break;
/*     */         }
/* 241 */         float u0 = positionX / this.texSize;
/* 242 */         float v0 = positionY / this.texSize;
/* 243 */         float u1 = u0 + charWidth / this.texSize;
/* 244 */         float v1 = v0 + charHeight / this.texSize;
/*     */         
/* 246 */         if (charHeight > this.fontHeight) {
/* 247 */           this.fontHeight = charHeight;
/*     */         }
/* 249 */         if (charHeight > rowHeight) {
/* 250 */           rowHeight = charHeight;
/*     */         }
/* 252 */         g.drawImage(fontImage, positionX, positionY, (ImageObserver)null);
/*     */         
/* 254 */         positionX += charWidth;
/*     */         
/* 256 */         CharDetails newCharDetails = new CharDetails(charWidth, charHeight, u0, v0, u1, v1);
/* 257 */         this.charMap.put(Character.valueOf(ch), newCharDetails);
/*     */         
/* 259 */         fontImage = null;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 264 */     this.fontTexture = ImageTextureLoader.loadNowrapNearestTexture(imgTemp, false);
/*     */   }
/*     */ 
/*     */   
/*     */   CharDetails getCharDetails(char c) {
/* 269 */     return this.charMap.get(Character.valueOf(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextureSize() {
/* 274 */     return this.texSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxWidth() {
/* 279 */     return this.fm.getMaxAdvance();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeight() {
/* 284 */     return this.fm.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAscent() {
/* 289 */     return this.fm.getAscent();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDescent() {
/* 294 */     return this.fm.getDescent();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLeading() {
/* 299 */     return this.fm.getLeading();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth(String s) {
/* 304 */     int width = this.fm.stringWidth(s);
/* 305 */     for (int i = 0; i < s.length(); i++) {
/*     */       
/* 307 */       char c = s.charAt(i);
/* 308 */       if (c == 'W')
/*     */       {
/* 310 */         width++;
/*     */       }
/*     */     } 
/* 313 */     return width;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth(char[] data, int off, int len) {
/* 318 */     return this.fm.charsWidth(data, off, len);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean texturesLoaded() {
/* 323 */     return this.texturesDone;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Texture getTexture() {
/* 328 */     return (Texture)this.fontTexture;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\FontTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */