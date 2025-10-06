/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BridgePart
/*     */   implements DraggableComponent
/*     */ {
/*     */   final char bridgePart;
/*     */   final WurmImage image;
/*     */   
/*     */   BridgePart(char aBridgePart, WurmImage aImage) {
/*  36 */     this.bridgePart = aBridgePart;
/*  37 */     this.image = aImage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/*  48 */     pd.addText(getType(this.bridgePart));
/*  49 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/*  51 */       pd.addDevText("bridge part = [" + this.bridgePart + "]");
/*  52 */       pd.addDevText("image location = '" + this.image + "'");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String getType(char c) {
/*  58 */     switch (c) {
/*     */       
/*     */       case 'A':
/*  61 */         return "abutment.right";
/*     */       case 'a':
/*  63 */         return "abutment.left";
/*     */       case 'B':
/*  65 */         return "bracing.right";
/*     */       case 'b':
/*  67 */         return "bracing.left";
/*     */       case 'C':
/*  69 */         return "crown";
/*     */       case 'D':
/*  71 */         return "double";
/*     */       case 'E':
/*  73 */         return "end";
/*     */       case 'F':
/*  75 */         return "floating";
/*     */       case 'S':
/*  77 */         return "support";
/*     */     } 
/*  79 */     return "floating";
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
/*     */   public Texture getIcon() {
/*  91 */     return this.image.getTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIconSize() {
/*  97 */     return 32;
/*     */   }
/*     */ 
/*     */   
/*     */   public char getBridgePart() {
/* 102 */     return this.bridgePart;
/*     */   }
/*     */ 
/*     */   
/*     */   public WurmImage getImage() {
/* 107 */     return this.image;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\BridgePart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */