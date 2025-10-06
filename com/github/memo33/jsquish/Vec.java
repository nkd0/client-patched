/*     */ package com.github.memo33.jsquish;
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
/*     */ final class Vec
/*     */ {
/*     */   private float x;
/*     */   private float y;
/*     */   private float z;
/*     */   
/*     */   Vec() {}
/*     */   
/*     */   Vec(float a) {
/*  39 */     this(a, a, a);
/*     */   }
/*     */   
/*     */   Vec(Vec v) {
/*  43 */     this(v.x, v.y, v.z);
/*     */   }
/*     */   
/*     */   Vec(float a, float b, float c) {
/*  47 */     this.x = a;
/*  48 */     this.y = b;
/*  49 */     this.z = c;
/*     */   }
/*     */   float x() {
/*  52 */     return this.x;
/*     */   } float y() {
/*  54 */     return this.y;
/*     */   } float z() {
/*  56 */     return this.z;
/*     */   }
/*     */   Vec set(float a) {
/*  59 */     this.x = a;
/*  60 */     this.y = a;
/*  61 */     this.z = a;
/*     */     
/*  63 */     return this;
/*     */   }
/*     */   
/*     */   Vec set(float x, float y, float z) {
/*  67 */     this.x = x;
/*  68 */     this.y = y;
/*  69 */     this.z = z;
/*     */     
/*  71 */     return this;
/*     */   }
/*     */   
/*     */   Vec set(Vec v) {
/*  75 */     this.x = v.x;
/*  76 */     this.y = v.y;
/*  77 */     this.z = v.z;
/*     */     
/*  79 */     return this;
/*     */   }
/*     */   
/*     */   Vec add(Vec v) {
/*  83 */     this.x += v.x;
/*  84 */     this.y += v.y;
/*  85 */     this.z += v.z;
/*     */     
/*  87 */     return this;
/*     */   }
/*     */   
/*     */   Vec add(float x, float y, float z) {
/*  91 */     this.x += x;
/*  92 */     this.y += y;
/*  93 */     this.z += z;
/*     */     
/*  95 */     return this;
/*     */   }
/*     */   
/*     */   Vec sub(Vec v) {
/*  99 */     this.x -= v.x;
/* 100 */     this.y -= v.y;
/* 101 */     this.z -= v.z;
/*     */     
/* 103 */     return this;
/*     */   }
/*     */   
/*     */   Vec mul(float s) {
/* 107 */     this.x *= s;
/* 108 */     this.y *= s;
/* 109 */     this.z *= s;
/*     */     
/* 111 */     return this;
/*     */   }
/*     */   
/*     */   Vec mul(Vec v) {
/* 115 */     this.x *= v.x;
/* 116 */     this.y *= v.y;
/* 117 */     this.z *= v.z;
/*     */     
/* 119 */     return this;
/*     */   }
/*     */   
/*     */   Vec div(float s) {
/* 123 */     float t = 1.0F / s;
/*     */     
/* 125 */     this.x *= t;
/* 126 */     this.y *= t;
/* 127 */     this.z *= t;
/*     */     
/* 129 */     return this;
/*     */   }
/*     */   
/*     */   float lengthSQ() {
/* 133 */     return dot(this);
/*     */   }
/*     */   
/*     */   float dot(Vec v) {
/* 137 */     return this.x * v.x + this.y * v.y + this.z * v.z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\Vec.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */