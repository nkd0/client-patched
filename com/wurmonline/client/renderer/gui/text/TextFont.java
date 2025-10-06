/*     */ package com.wurmonline.client.renderer.gui.text;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import java.awt.Font;
/*     */ import java.awt.FontFormatException;
/*     */ import java.io.IOException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TextFont
/*     */ {
/*  16 */   private static Map<String, Font> textFonts = new HashMap<>();
/*     */   
/*  18 */   private static Map<String, TextFont> fontMap = new HashMap<>();
/*     */ 
/*     */   
/*     */   static {
/*  22 */     textFonts.put("static", new Font("SansSerif", 0, Options.fontSizeStatic.value()));
/*  23 */     textFonts.put("default", new Font("SansSerif", 0, Options.fontSizeDefault.value()));
/*  24 */     textFonts.put("italic", new Font("SansSerif", 2, Options.fontSizeDefault.value()));
/*  25 */     textFonts.put("bold", new Font("SansSerif", 1, Options.fontSizeDefault.value()));
/*  26 */     textFonts.put("header", new Font("SansSerif", 1, Options.fontSizeHeader.value()));
/*  27 */     textFonts.put("monospaced", new Font("Monospaced", 0, Options.fontSizeDefault.value()));
/*  28 */     textFonts.put("bolditalic", new Font("SansSerif", 3, Options.fontSizeDefault.value()));
/*     */     
/*  30 */     textFonts.put("achievement", new Font("SansSerif", 1, 15));
/*  31 */     textFonts.put("staticSizeFont", new Font("SansSerif", 0, 12));
/*     */ 
/*     */     
/*     */     try {
/*  35 */       Font f = Font.createFont(0, WurmClientBase.getResourceManager().getResourceAsStream("font.sign"));
/*  36 */       textFonts.put("sign", f.deriveFont(64.0F / Math.max(1.0F, 1024.0F / Options.getTextureSize(Options.maxTextureSize))));
/*     */     }
/*  38 */     catch (Exception e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  44 */       textFonts.put("sign", new Font("SansSerif", 1, 32));
/*     */     } 
/*     */     
/*  47 */     fontMap.put("default", new SimpleTextFont(textFonts.get("default"), true));
/*  48 */     if (Options.fontSizeStatic.value() == Options.fontSizeDefault.value()) {
/*     */       
/*  50 */       fontMap.put("static", fontMap.get("default"));
/*     */     }
/*     */     else {
/*     */       
/*  54 */       fontMap.put("static", new SimpleTextFont(textFonts.get("static"), false));
/*     */     } 
/*  56 */     fontMap.put("italic", new SimpleTextFont(textFonts.get("italic"), false));
/*  57 */     fontMap.put("bold", new SimpleTextFont(textFonts.get("bold"), false));
/*  58 */     fontMap.put("header", new SimpleTextFont(textFonts.get("header"), false));
/*  59 */     fontMap.put("monospaced", new SimpleTextFont(textFonts.get("monospaced"), false));
/*  60 */     fontMap.put("bolditalic", new SimpleTextFont(textFonts.get("bolditalic"), false));
/*     */     
/*  62 */     fontMap.put("achievement", new SimpleTextFont(textFonts.get("achievement"), false));
/*  63 */     fontMap.put("staticSizeFont", new SimpleTextFont(textFonts.get("staticSizeFont"), false));
/*  64 */     fontMap.put("sign", new SimpleTextFont(textFonts.get("sign"), false));
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getFixedSizeText() {
/*  69 */     return getText("static");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getText() {
/*  74 */     return getText("default");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getItalicText() {
/*  79 */     return getText("italic");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getBoldText() {
/*  84 */     return getText("bold");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getBoldItalicText() {
/*  89 */     return getText("bolditalic");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getMonospaced() {
/*  94 */     return getText("monospaced");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getHeaderText() {
/*  99 */     return getText("header");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getHugeHeaderText() {
/* 104 */     return getText("hugeheader");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getAchievementText() {
/* 109 */     return getText("achievement");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getSignText() {
/* 114 */     return getText("sign");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getStaticSizeText() {
/* 119 */     return getText("staticSizeFont");
/*     */   }
/*     */ 
/*     */   
/*     */   public static TextFont getCustomFont(String source) {
/* 124 */     if (!fontMap.containsKey(source)) {
/*     */       
/*     */       try {
/*     */         
/* 128 */         Font f = Font.createFont(0, WurmClientBase.getResourceManager().getResourceAsStream(source));
/* 129 */         textFonts.put(source, f.deriveFont(Options.fontSizeDefault.value()));
/* 130 */         fontMap.put(source, new SimpleTextFont(textFonts.get(source), false));
/*     */       }
/* 132 */       catch (FontFormatException e) {
/*     */         
/* 134 */         System.out.println("Unable to load custom font \"" + source + "\". Using defualt font.");
/* 135 */         fontMap.put(source, fontMap.get("default"));
/*     */       }
/* 137 */       catch (IOException e) {
/*     */         
/* 139 */         e.printStackTrace();
/* 140 */         fontMap.put(source, fontMap.get("default"));
/*     */       } 
/*     */     }
/*     */     
/* 144 */     return getText(source);
/*     */   }
/*     */ 
/*     */   
/*     */   private static TextFont getText(String descr) {
/* 149 */     TextFont text = fontMap.get(descr);
/* 150 */     if (text == null) {
/*     */       
/* 152 */       text = new GuiTextFont(textFonts.get(descr));
/* 153 */       fontMap.put(descr, text);
/*     */     } 
/*     */     
/* 156 */     return text;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int paint(Queue queue, String s) {
/* 162 */     return paint(queue, s, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public abstract void moveTo(int paramInt1, int paramInt2);
/*     */   
/*     */   public abstract int paint(Queue paramQueue, String paramString, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   public abstract int getWidth(String paramString);
/*     */   
/*     */   public abstract int getWidth(char[] paramArrayOfchar, int paramInt1, int paramInt2);
/*     */   
/*     */   public abstract int getHeight();
/*     */   
/*     */   public abstract int getDescent();
/*     */   
/*     */   public abstract int getAscent();
/*     */   
/*     */   public abstract int getLeading();
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\TextFont.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */