/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ParticleKeyFrame
/*     */ {
/*     */   private int time;
/*     */   private final float r;
/*     */   private final float g;
/*     */   private final float b;
/*     */   private final float a;
/*     */   private final float size;
/*     */   private final float xa;
/*     */   private final float ya;
/*     */   private final float ha;
/*     */   private final float rotation;
/*     */   private final boolean hasRotation;
/*     */   
/*     */   public ParticleKeyFrame(int time, float r, float g, float b, float a, float size, float xa, float ya, float ha) {
/*  23 */     this.time = time;
/*  24 */     this.r = r;
/*  25 */     this.g = g;
/*  26 */     this.b = b;
/*  27 */     this.a = a;
/*  28 */     this.size = size;
/*  29 */     this.xa = xa;
/*  30 */     this.ya = ya;
/*  31 */     this.ha = ha;
/*  32 */     this.rotation = 0.0F;
/*  33 */     this.hasRotation = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ParticleKeyFrame(int time, float r, float g, float b, float a, float size, float xa, float ya, float ha, float rotation) {
/*  39 */     this.time = time;
/*  40 */     this.r = r;
/*  41 */     this.g = g;
/*  42 */     this.b = b;
/*  43 */     this.a = a;
/*  44 */     this.size = size;
/*  45 */     this.xa = xa;
/*  46 */     this.ya = ya;
/*  47 */     this.ha = ha;
/*  48 */     this.rotation = rotation;
/*  49 */     this.hasRotation = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int getTime() {
/*  57 */     return this.time;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getR() {
/*  65 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getG() {
/*  73 */     return this.g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getB() {
/*  81 */     return this.b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getA() {
/*  89 */     return this.a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getSize() {
/*  97 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getXa() {
/* 105 */     return this.xa;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getYa() {
/* 113 */     return this.ya;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getHa() {
/* 121 */     return this.ha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getRotation() {
/* 129 */     return this.rotation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final boolean hasRotation() {
/* 137 */     return this.hasRotation;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\ParticleKeyFrame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */