/*     */ package com.wurmonline.client.renderer.model;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.cell.Volume;
/*     */ 
/*     */ 
/*     */ public final class ModelDataBounds
/*     */   extends Volume
/*     */ {
/*     */   public ModelDataBounds(float x0, float y0, float z0, float x1, float y1, float z1) {
/*  11 */     super(x0, y0, z0, x1, y1, z1);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelDataBounds() {
/*  16 */     setEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds(ModelDataBounds source) {
/*  26 */     this(source.getX0(), source.getH0(), source.getY0(), source.getX1(), source.getH1(), source
/*  27 */         .getY1());
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelDataBounds rotate(float[] mtrx) {
/*  32 */     ModelDataBounds bounds = new ModelDataBounds();
/*  33 */     for (int xx = 0; xx < 2; xx++) {
/*     */       
/*  35 */       float xs = (xx == 0) ? this.x0 : this.x1;
/*  36 */       for (int hh = 0; hh < 2; hh++) {
/*     */         
/*  38 */         float hs = (hh == 0) ? this.h0 : this.h1;
/*  39 */         for (int yy = 0; yy < 2; yy++) {
/*     */           
/*  41 */           float ys = (yy == 0) ? this.y0 : this.y1;
/*     */           
/*  43 */           float x = mtrx[0] * xs + mtrx[4] * hs + mtrx[8] * ys + mtrx[12];
/*  44 */           float h = mtrx[1] * xs + mtrx[5] * hs + mtrx[9] * ys + mtrx[13];
/*  45 */           float y = mtrx[2] * xs + mtrx[6] * hs + mtrx[10] * ys + mtrx[14];
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  50 */           bounds.growToFit(x, h, y);
/*     */         } 
/*     */       } 
/*     */     } 
/*  54 */     return bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  63 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/*  65 */       return "ModelDataBounds [" + this.x0 + ", " + this.h0 + ", " + this.y0 + " -> " + this.x1 + ", " + this.h1 + ", " + this.y1 + ']';
/*     */     }
/*  67 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getX0() {
/*  73 */     return this.x0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getH0() {
/*  79 */     return this.h0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getY0() {
/*  85 */     return this.y0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getX1() {
/*  91 */     return this.x1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getH1() {
/*  97 */     return this.h1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getY1() {
/* 103 */     return this.y1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\ModelDataBounds.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */