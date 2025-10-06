/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Target
/*     */ {
/*     */   private int viewportX;
/*     */   private int viewportY;
/*     */   private int viewportWidth;
/*     */   private int viewportHeight;
/*     */   
/*     */   public abstract boolean activate();
/*     */   
/*     */   public abstract void deactivate();
/*     */   
/*     */   public abstract int getWidth();
/*     */   
/*     */   public abstract int getHeight();
/*     */   
/*     */   public int getBackingWidth() {
/*  62 */     return getWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBackingHeight() {
/*  70 */     return getHeight();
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
/*     */   public void clearTarget(boolean color, boolean depth, Color colorValue, float depthValue) {
/*  83 */     int bits = 0;
/*  84 */     if (color) {
/*     */       
/*  86 */       bits |= 0x4000;
/*  87 */       GL11.glClearColor(colorValue.r, colorValue.g, colorValue.b, colorValue.a);
/*     */     } 
/*  89 */     if (depth) {
/*     */       
/*  91 */       bits |= 0x100;
/*  92 */       GL11.glDepthMask(true);
/*  93 */       GL11.glClearDepth(depthValue);
/*     */     } 
/*  95 */     if (bits != 0) {
/*     */       
/*  97 */       boolean doClip = false;
/*  98 */       if (this.viewportX != 0 || this.viewportY != 0 || this.viewportWidth != getBackingWidth() || this.viewportHeight != getBackingHeight()) {
/*     */         
/* 100 */         doClip = true;
/* 101 */         GL11.glScissor(this.viewportX, getHeight() - this.viewportY + this.viewportHeight, this.viewportWidth, this.viewportHeight);
/* 102 */         GL11.glEnable(3089);
/*     */       } 
/*     */       
/* 105 */       GL11.glClear(bits);
/*     */       
/* 107 */       if (doClip) {
/* 108 */         GL11.glDisable(3089);
/*     */       }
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
/*     */   public void applyViewport(int x, int y, int width, int height) {
/* 121 */     this.viewportX = x;
/* 122 */     this.viewportY = y;
/* 123 */     this.viewportWidth = width;
/* 124 */     this.viewportHeight = height;
/*     */     
/* 126 */     GL11.glViewport(x, getHeight() - y + height, width, height);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Target.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */