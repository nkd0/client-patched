/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.gui.text.GuiText;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public final class ScissorControl
/*     */ {
/*     */   private final List<ClipRect> stack;
/*     */   private ClipRect current;
/*     */   int canvasWidth;
/*     */   int canvasHeight;
/*     */   
/*     */   public final class ClipRect
/*     */   {
/*     */     int x0;
/*     */     int y0;
/*     */     int x1;
/*     */     int y1;
/*     */     
/*     */     ClipRect(int x0, int y0, int x1, int y1) {
/*  48 */       this.x0 = x0;
/*  49 */       this.y0 = y0;
/*  50 */       this.x1 = x1;
/*  51 */       this.y1 = y1;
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
/*     */     ClipRect clip(int nx0, int ny0, int nx1, int ny1) {
/*  63 */       return new ClipRect(Math.max(this.x0, nx0), Math.max(this.y0, ny0), 
/*  64 */           Math.min(this.x1, nx1), Math.min(this.y1, ny1));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void applyToGui() {
/*  73 */       GuiText.setOrigin((this.x0 + this.x1) / 2, ScissorControl.this.canvasHeight - (this.y0 + this.y1) / 2);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean isVisible() {
/*  83 */       return (this.x1 > this.x0 && this.y1 > this.y0);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final void doClip() {
/*  92 */       GL11.glScissor(this.x0, ScissorControl.this.canvasHeight - this.y1, this.x1 - this.x0 + 1, this.y1 - this.y0 + 1);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ScissorControl() {
/* 101 */     this.stack = new ArrayList<>();
/* 102 */     this.current = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset(int width, int height) {
/* 112 */     if (!this.stack.isEmpty()) {
/*     */       
/* 114 */       GameCrashedException.warn("Non-empty scissor stack during frame start.");
/* 115 */       this.stack.clear();
/*     */     } 
/*     */     
/* 118 */     this.current = new ClipRect(0, 0, width, height);
/* 119 */     this.canvasWidth = width;
/* 120 */     this.canvasHeight = height;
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
/*     */   public boolean pushClip(int x0, int y0, int width, int height) {
/* 137 */     int x1 = x0 + width;
/* 138 */     int y1 = y0 + height;
/*     */ 
/*     */ 
/*     */     
/* 142 */     ClipRect newClip = this.current.clip(x0, y0, x1, y1);
/*     */     
/* 144 */     this.stack.add(this.current);
/* 145 */     this.current = newClip;
/* 146 */     this.current.applyToGui();
/*     */     
/* 148 */     if (!this.current.isVisible()) {
/* 149 */       return false;
/*     */     }
/* 151 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void popClip() {
/* 160 */     this.current = this.stack.remove(this.stack.size() - 1);
/* 161 */     this.current.applyToGui();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStartY() {
/* 170 */     return this.current.y0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getEndY() {
/* 179 */     return this.current.y1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ClipRect getCurrent() {
/* 188 */     return this.current;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\ScissorControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */