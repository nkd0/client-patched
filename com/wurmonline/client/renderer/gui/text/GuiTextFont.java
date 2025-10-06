/*     */ package com.wurmonline.client.renderer.gui.text;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import java.awt.Font;
/*     */ import java.awt.FontMetrics;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.image.BufferedImage;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GuiTextFont
/*     */   extends TextFont
/*     */ {
/*     */   private static final int IMAGE_SIZE = 128;
/*     */   private final BufferedImage bi;
/*     */   private final Graphics2D g;
/*     */   private final FontMetrics fm;
/*     */   
/*     */   private static final class CachedCharacter
/*     */   {
/*     */     private final int listId;
/*     */     private final int charWidth;
/*     */     
/*     */     CachedCharacter(int id, int cw) {
/*  37 */       this.charWidth = cw;
/*  38 */       this.listId = id;
/*     */     }
/*     */ 
/*     */     
/*     */     int getId() {
/*  43 */       return this.listId;
/*     */     }
/*     */ 
/*     */     
/*     */     int getWidth() {
/*  48 */       return this.charWidth;
/*     */     }
/*     */   }
/*     */   
/*  52 */   private Map<Character, CachedCharacter> definedChars = new HashMap<>();
/*     */ 
/*     */   
/*     */   GuiTextFont(Font font) {
/*  56 */     this.bi = new BufferedImage(128, 128, 2);
/*  57 */     this.g = this.bi.createGraphics();
/*  58 */     this.g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
/*  59 */     this.g.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_DISABLE);
/*  60 */     this.g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
/*  61 */     this.g.setFont(font);
/*  62 */     this.fm = this.g.getFontMetrics();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setNewlineInset(String newLineInset) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moveTo(int x, int y) {
/*  75 */     GuiText.setPos(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int paint(Queue queue, String str, float cr, float cg, float cb, float ca) {
/*  81 */     int width = 0;
/*  82 */     char[] ch = str.toCharArray();
/*     */     
/*  84 */     for (int i = 0; i < ch.length; i++) {
/*     */       
/*  86 */       CachedCharacter cachedChar = this.definedChars.get(Character.valueOf(ch[i]));
/*  87 */       if (cachedChar == null)
/*     */       {
/*  89 */         cachedChar = grabChar(ch[i]);
/*     */       }
/*     */ 
/*     */       
/*  93 */       width += cachedChar.getWidth();
/*     */     } 
/*  95 */     return width;
/*     */   }
/*     */ 
/*     */   
/*     */   private CachedCharacter grabChar(char ch) {
/* 100 */     CachedCharacter cachedChar = this.definedChars.get(Character.valueOf(ch));
/* 101 */     if (cachedChar == null) {
/*     */ 
/*     */ 
/*     */       
/* 105 */       int id = -1;
/* 106 */       int width = defineChar(-1, ch);
/* 107 */       cachedChar = new CachedCharacter(-1, width);
/* 108 */       this.definedChars.put(Character.valueOf(ch), cachedChar);
/*     */     } 
/*     */     
/* 111 */     return cachedChar;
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
/*     */   private int defineChar(int id, char ch) {
/* 179 */     return this.fm.charWidth(ch);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth(String str) {
/* 185 */     return this.fm.stringWidth(str);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth(char[] data, int off, int len) {
/* 191 */     return this.fm.charsWidth(data, off, len);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 197 */     return this.fm.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDescent() {
/* 203 */     return this.fm.getDescent();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAscent() {
/* 209 */     return this.fm.getAscent();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLeading() {
/* 215 */     return this.fm.getLeading();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\GuiTextFont.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */