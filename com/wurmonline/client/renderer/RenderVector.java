/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ public final class RenderVector
/*     */ {
/*     */   public static final int X = 0;
/*     */   public static final int Y = 1;
/*     */   public static final int Z = 2;
/*   8 */   private static final double COS_45 = Math.cos(0.7853981633974483D);
/*     */   
/*  10 */   public float[] p = new float[3];
/*     */   
/*  12 */   public static final RenderVector AXIS_X = new RenderVector(1.0F, 0.0F, 0.0F);
/*  13 */   public static final RenderVector AXIS_Y = new RenderVector(0.0F, 1.0F, 0.0F);
/*  14 */   public static final RenderVector AXIS_Z = new RenderVector(0.0F, 0.0F, 1.0F);
/*     */ 
/*     */   
/*     */   public static RenderVector fromAngles(float phi, float theta) {
/*  18 */     RenderVector vector = new RenderVector(0.0F, -1.0F, 0.0F);
/*  19 */     vector.rotateX(-theta);
/*  20 */     vector.rotateZ(-phi);
/*  21 */     return vector;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RenderVector() {}
/*     */ 
/*     */   
/*     */   public RenderVector(RenderVector v) {
/*  30 */     this(v.p[0], v.p[1], v.p[2]);
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector(float x, float y, float z) {
/*  35 */     this.p[0] = x;
/*  36 */     this.p[1] = y;
/*  37 */     this.p[2] = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/*  42 */     return this.p[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/*  47 */     return this.p[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getZ() {
/*  52 */     return this.p[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public void setX(float val) {
/*  57 */     this.p[0] = val;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setY(float val) {
/*  62 */     this.p[1] = val;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setZ(float val) {
/*  67 */     this.p[2] = val;
/*     */   }
/*     */ 
/*     */   
/*     */   public final RenderVector set(float v0, float v1, float v2) {
/*  72 */     this.p[0] = v0;
/*  73 */     this.p[1] = v1;
/*  74 */     this.p[2] = v2;
/*  75 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public final RenderVector set(RenderVector v) {
/*  80 */     this.p[0] = v.p[0];
/*  81 */     this.p[1] = v.p[1];
/*  82 */     this.p[2] = v.p[2];
/*  83 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector subtract(double x, double y, double z) {
/*  88 */     this.p[0] = (float)(this.p[0] - x);
/*  89 */     this.p[1] = (float)(this.p[1] - y);
/*  90 */     this.p[2] = (float)(this.p[2] - z);
/*  91 */     return this;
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
/*     */   public RenderVector add(double x, double y, double z) {
/* 105 */     this.p[0] = (float)(this.p[0] + x);
/* 106 */     this.p[1] = (float)(this.p[1] + y);
/* 107 */     this.p[2] = (float)(this.p[2] + z);
/* 108 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector add(RenderVector v) {
/* 113 */     for (int i = 0; i < 3; i++)
/*     */     {
/* 115 */       this.p[i] = this.p[i] + v.p[i];
/*     */     }
/*     */     
/* 118 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector crossProduct(RenderVector v1, RenderVector v2) {
/* 123 */     this.p[0] = v1.p[1] * v2.p[2] - v1.p[2] * v2.p[1];
/* 124 */     this.p[1] = v1.p[2] * v2.p[0] - v1.p[0] * v2.p[2];
/* 125 */     this.p[2] = v1.p[0] * v2.p[1] - v1.p[1] * v2.p[0];
/* 126 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector normalize() {
/* 131 */     float sqrlength = this.p[0] * this.p[0] + this.p[1] * this.p[1] + this.p[2] * this.p[2];
/* 132 */     if (Math.abs(sqrlength - 1.0F) > 0.001F) {
/*     */       
/* 134 */       float invlength = 1.0F / (float)Math.sqrt(sqrlength);
/* 135 */       for (int i = 0; i < 3; i++)
/* 136 */         this.p[i] = this.p[i] * invlength; 
/*     */     } 
/* 138 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float dotProduct(RenderVector v1, RenderVector v2) {
/* 143 */     return v1.p[0] * v2.p[0] + v1.p[1] * v2.p[1] + v1.p[2] * v2.p[2];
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
/*     */   public void scale(RenderVector v) {
/* 195 */     for (int i = 0; i < 3; i++)
/*     */     {
/* 197 */       this.p[i] = this.p[i] * v.p[i];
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateYsmallangle(double yr) {
/* 216 */     double xx = Math.cos(yr) * this.p[0] - Math.sin(yr) * this.p[2];
/* 217 */     double zz = Math.cos(yr) * this.p[2] + Math.sin(yr) * this.p[0];
/* 218 */     this.p[0] = (float)xx;
/* 219 */     this.p[2] = (float)zz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateY(double yr) {
/* 230 */     double xx = 0.0D;
/* 231 */     double zz = 0.0D;
/*     */     
/* 233 */     if (Math.abs(yr) <= 0.7853981633974483D) {
/*     */ 
/*     */       
/* 236 */       xx = Math.cos(yr) * this.p[0] - Math.sin(yr) * this.p[2];
/* 237 */       zz = Math.cos(yr) * this.p[2] + Math.sin(yr) * this.p[0];
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 243 */       double rem = yr % 0.7853981633974483D;
/* 244 */       double count = (yr - rem) / 0.7853981633974483D;
/*     */       
/* 246 */       int sign = (count < 0.0D) ? -1 : 1;
/*     */       
/* 248 */       int n = sign * (int)Math.round(count) % 8;
/* 249 */       double xt = this.p[0];
/* 250 */       double zt = this.p[2];
/* 251 */       xx = this.p[0];
/* 252 */       zz = this.p[2];
/*     */       
/* 254 */       for (int i = 0; i < n; i++) {
/*     */         
/* 256 */         xx = COS_45 * xt - sign * COS_45 * zt;
/* 257 */         zz = COS_45 * zt + sign * COS_45 * xt;
/* 258 */         xt = xx;
/* 259 */         zt = zz;
/*     */       } 
/*     */ 
/*     */       
/* 263 */       if (Math.abs(rem) > 0.0D) {
/*     */         
/* 265 */         xx = Math.cos(rem) * xt - Math.sin(rem) * zt;
/* 266 */         zz = Math.cos(rem) * zt + Math.sin(rem) * xt;
/*     */       } 
/*     */     } 
/*     */     
/* 270 */     this.p[0] = (float)xx;
/* 271 */     this.p[2] = (float)zz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateXsmallangle(double xr) {
/* 282 */     double yy = Math.cos(xr) * this.p[1] - Math.sin(xr) * this.p[2];
/* 283 */     double zz = Math.cos(xr) * this.p[2] + Math.sin(xr) * this.p[1];
/* 284 */     this.p[1] = (float)yy;
/* 285 */     this.p[2] = (float)zz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateX(double xr) {
/* 296 */     double yy = 0.0D;
/* 297 */     double zz = 0.0D;
/*     */     
/* 299 */     if (Math.abs(xr) <= 0.7853981633974483D) {
/*     */       
/* 301 */       yy = Math.cos(xr) * this.p[1] - Math.sin(xr) * this.p[2];
/* 302 */       zz = Math.cos(xr) * this.p[2] + Math.sin(xr) * this.p[1];
/*     */     }
/*     */     else {
/*     */       
/* 306 */       double rem = xr % 0.7853981633974483D;
/* 307 */       double count = (xr - rem) / 0.7853981633974483D;
/* 308 */       int sign = (count < 0.0D) ? -1 : 1;
/* 309 */       int n = sign * (int)Math.round(count) % 8;
/* 310 */       double yt = this.p[1];
/* 311 */       double zt = this.p[2];
/* 312 */       yy = this.p[1];
/* 313 */       zz = this.p[2];
/*     */       
/* 315 */       for (int i = 0; i < n; i++) {
/*     */         
/* 317 */         yy = COS_45 * yt - sign * COS_45 * zt;
/* 318 */         zz = COS_45 * zt + sign * COS_45 * yt;
/* 319 */         yt = yy;
/* 320 */         zt = zz;
/*     */       } 
/*     */       
/* 323 */       if (Math.abs(rem) > 0.0D) {
/*     */         
/* 325 */         yy = Math.cos(rem) * yt - Math.sin(rem) * zt;
/* 326 */         zz = Math.cos(rem) * zt + Math.sin(rem) * yt;
/*     */       } 
/*     */     } 
/*     */     
/* 330 */     this.p[1] = (float)yy;
/* 331 */     this.p[2] = (float)zz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateZsmallangle(double zr) {
/* 342 */     double yy = Math.cos(zr) * this.p[1] - Math.sin(zr) * this.p[0];
/* 343 */     double xx = Math.cos(zr) * this.p[0] + Math.sin(zr) * this.p[1];
/* 344 */     this.p[1] = (float)yy;
/* 345 */     this.p[0] = (float)xx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateZ(double zr) {
/* 356 */     double yy = 0.0D;
/* 357 */     double xx = 0.0D;
/*     */     
/* 359 */     if (Math.abs(zr) <= 0.7853981633974483D) {
/*     */       
/* 361 */       yy = Math.cos(zr) * this.p[1] - Math.sin(zr) * this.p[0];
/* 362 */       xx = Math.cos(zr) * this.p[0] + Math.sin(zr) * this.p[1];
/*     */     }
/*     */     else {
/*     */       
/* 366 */       double rem = zr % 0.7853981633974483D;
/* 367 */       double count = (zr - rem) / 0.7853981633974483D;
/* 368 */       int sign = (count < 0.0D) ? -1 : 1;
/* 369 */       int n = sign * (int)Math.round(count) % 8;
/* 370 */       double yt = this.p[1];
/* 371 */       double xt = this.p[0];
/* 372 */       yy = this.p[1];
/* 373 */       xx = this.p[0];
/*     */       
/* 375 */       for (int i = 0; i < n; i++) {
/*     */         
/* 377 */         yy = COS_45 * yt - sign * COS_45 * xt;
/* 378 */         xx = COS_45 * xt + sign * COS_45 * yt;
/* 379 */         yt = yy;
/* 380 */         xt = xx;
/*     */       } 
/*     */       
/* 383 */       if (Math.abs(rem) > 0.0D) {
/*     */         
/* 385 */         yy = Math.cos(rem) * yt - Math.sin(rem) * xt;
/* 386 */         xx = Math.cos(rem) * xt + Math.sin(rem) * yt;
/*     */       } 
/*     */     } 
/*     */     
/* 390 */     this.p[1] = (float)yy;
/* 391 */     this.p[0] = (float)xx;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\RenderVector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */