/*     */ package com.wurmonline.client.collision.simple;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Vec
/*     */ {
/*  10 */   float x = 0.0F;
/*     */   
/*  12 */   float y = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec(float ax, float ay) {
/*  21 */     this.x = ax;
/*  22 */     this.y = ay;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float lengthSqr() {
/*  31 */     return this.x * this.x + this.y * this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float length() {
/*  40 */     return (float)Math.sqrt(lengthSqr());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void normalize() {
/*  49 */     scale(1.0F / length());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float dot(Vec v) {
/*  59 */     return this.x * v.x + this.y * v.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void add(Vec v) {
/*  68 */     this.x += v.x;
/*  69 */     this.y += v.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void scale(float f) {
/*  78 */     this.x *= f;
/*  79 */     this.y *= f;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float distanceSqr(Vec pos) {
/*  89 */     float xd = pos.x - this.x;
/*  90 */     float yd = pos.y - this.y;
/*  91 */     return xd * xd + yd * yd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float distance(Vec pos) {
/* 101 */     return (float)Math.sqrt(distanceSqr(pos));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(float ax, float ay) {
/* 111 */     this.x = ax;
/* 112 */     this.y = ay;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\Vec.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */