/*     */ package javax.vecmath;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ public abstract class Tuple4i
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = 8064614250942616720L;
/*     */   public int x;
/*     */   public int y;
/*     */   public int z;
/*     */   public int w;
/*     */   
/*     */   public Tuple4i(int x, int y, int z, int w) {
/*  76 */     this.x = x;
/*  77 */     this.y = y;
/*  78 */     this.z = z;
/*  79 */     this.w = w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4i(int[] t) {
/*  88 */     this.x = t[0];
/*  89 */     this.y = t[1];
/*  90 */     this.z = t[2];
/*  91 */     this.w = t[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4i(Tuple4i t1) {
/* 101 */     this.x = t1.x;
/* 102 */     this.y = t1.y;
/* 103 */     this.z = t1.z;
/* 104 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4i() {
/* 112 */     this.x = 0;
/* 113 */     this.y = 0;
/* 114 */     this.z = 0;
/* 115 */     this.w = 0;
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
/*     */   public final void set(int x, int y, int z, int w) {
/* 128 */     this.x = x;
/* 129 */     this.y = y;
/* 130 */     this.z = z;
/* 131 */     this.w = w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(int[] t) {
/* 141 */     this.x = t[0];
/* 142 */     this.y = t[1];
/* 143 */     this.z = t[2];
/* 144 */     this.w = t[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple4i t1) {
/* 153 */     this.x = t1.x;
/* 154 */     this.y = t1.y;
/* 155 */     this.z = t1.z;
/* 156 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(int[] t) {
/* 165 */     t[0] = this.x;
/* 166 */     t[1] = this.y;
/* 167 */     t[2] = this.z;
/* 168 */     t[3] = this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple4i t) {
/* 177 */     t.x = this.x;
/* 178 */     t.y = this.y;
/* 179 */     t.z = this.z;
/* 180 */     t.w = this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4i t1, Tuple4i t2) {
/* 190 */     t1.x += t2.x;
/* 191 */     t1.y += t2.y;
/* 192 */     t1.z += t2.z;
/* 193 */     t1.w += t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4i t1) {
/* 202 */     this.x += t1.x;
/* 203 */     this.y += t1.y;
/* 204 */     this.z += t1.z;
/* 205 */     this.w += t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple4i t1, Tuple4i t2) {
/* 216 */     t1.x -= t2.x;
/* 217 */     t1.y -= t2.y;
/* 218 */     t1.z -= t2.z;
/* 219 */     t1.w -= t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple4i t1) {
/* 229 */     this.x -= t1.x;
/* 230 */     this.y -= t1.y;
/* 231 */     this.z -= t1.z;
/* 232 */     this.w -= t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple4i t1) {
/* 241 */     this.x = -t1.x;
/* 242 */     this.y = -t1.y;
/* 243 */     this.z = -t1.z;
/* 244 */     this.w = -t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 252 */     this.x = -this.x;
/* 253 */     this.y = -this.y;
/* 254 */     this.z = -this.z;
/* 255 */     this.w = -this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s, Tuple4i t1) {
/* 266 */     this.x = s * t1.x;
/* 267 */     this.y = s * t1.y;
/* 268 */     this.z = s * t1.z;
/* 269 */     this.w = s * t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s) {
/* 279 */     this.x *= s;
/* 280 */     this.y *= s;
/* 281 */     this.z *= s;
/* 282 */     this.w *= s;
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
/*     */   public final void scaleAdd(int s, Tuple4i t1, Tuple4i t2) {
/* 294 */     this.x = s * t1.x + t2.x;
/* 295 */     this.y = s * t1.y + t2.y;
/* 296 */     this.z = s * t1.z + t2.z;
/* 297 */     this.w = s * t1.w + t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(int s, Tuple4i t1) {
/* 308 */     this.x = s * this.x + t1.x;
/* 309 */     this.y = s * this.y + t1.y;
/* 310 */     this.z = s * this.z + t1.z;
/* 311 */     this.w = s * this.w + t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 321 */     return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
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
/*     */   public boolean equals(Object t1) {
/*     */     try {
/* 334 */       Tuple4i t2 = (Tuple4i)t1;
/* 335 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z && this.w == t2.w);
/*     */     
/*     */     }
/* 338 */     catch (NullPointerException e2) {
/* 339 */       return false;
/*     */     }
/* 341 */     catch (ClassCastException e1) {
/* 342 */       return false;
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
/*     */   public int hashCode() {
/* 356 */     long bits = 1L;
/* 357 */     bits = 31L * bits + this.x;
/* 358 */     bits = 31L * bits + this.y;
/* 359 */     bits = 31L * bits + this.z;
/* 360 */     bits = 31L * bits + this.w;
/* 361 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public final void clamp(int min, int max, Tuple4i t) {
/* 373 */     if (t.x > max) {
/* 374 */       this.x = max;
/* 375 */     } else if (t.x < min) {
/* 376 */       this.x = min;
/*     */     } else {
/* 378 */       this.x = t.x;
/*     */     } 
/*     */     
/* 381 */     if (t.y > max) {
/* 382 */       this.y = max;
/* 383 */     } else if (t.y < min) {
/* 384 */       this.y = min;
/*     */     } else {
/* 386 */       this.y = t.y;
/*     */     } 
/*     */     
/* 389 */     if (t.z > max) {
/* 390 */       this.z = max;
/* 391 */     } else if (t.z < min) {
/* 392 */       this.z = min;
/*     */     } else {
/* 394 */       this.z = t.z;
/*     */     } 
/*     */     
/* 397 */     if (t.w > max) {
/* 398 */       this.w = max;
/* 399 */     } else if (t.w < min) {
/* 400 */       this.w = min;
/*     */     } else {
/* 402 */       this.w = t.w;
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
/*     */   public final void clampMin(int min, Tuple4i t) {
/* 414 */     if (t.x < min) {
/* 415 */       this.x = min;
/*     */     } else {
/* 417 */       this.x = t.x;
/*     */     } 
/*     */     
/* 420 */     if (t.y < min) {
/* 421 */       this.y = min;
/*     */     } else {
/* 423 */       this.y = t.y;
/*     */     } 
/*     */     
/* 426 */     if (t.z < min) {
/* 427 */       this.z = min;
/*     */     } else {
/* 429 */       this.z = t.z;
/*     */     } 
/*     */     
/* 432 */     if (t.w < min) {
/* 433 */       this.w = min;
/*     */     } else {
/* 435 */       this.w = t.w;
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
/*     */   public final void clampMax(int max, Tuple4i t) {
/* 449 */     if (t.x > max) {
/* 450 */       this.x = max;
/*     */     } else {
/* 452 */       this.x = t.x;
/*     */     } 
/*     */     
/* 455 */     if (t.y > max) {
/* 456 */       this.y = max;
/*     */     } else {
/* 458 */       this.y = t.y;
/*     */     } 
/*     */     
/* 461 */     if (t.z > max) {
/* 462 */       this.z = max;
/*     */     } else {
/* 464 */       this.z = t.z;
/*     */     } 
/*     */     
/* 467 */     if (t.w > max) {
/* 468 */       this.w = max;
/*     */     } else {
/* 470 */       this.w = t.z;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute(Tuple4i t) {
/* 481 */     this.x = Math.abs(t.x);
/* 482 */     this.y = Math.abs(t.y);
/* 483 */     this.z = Math.abs(t.z);
/* 484 */     this.w = Math.abs(t.w);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(int min, int max) {
/* 494 */     if (this.x > max) {
/* 495 */       this.x = max;
/* 496 */     } else if (this.x < min) {
/* 497 */       this.x = min;
/*     */     } 
/*     */     
/* 500 */     if (this.y > max) {
/* 501 */       this.y = max;
/* 502 */     } else if (this.y < min) {
/* 503 */       this.y = min;
/*     */     } 
/*     */     
/* 506 */     if (this.z > max) {
/* 507 */       this.z = max;
/* 508 */     } else if (this.z < min) {
/* 509 */       this.z = min;
/*     */     } 
/*     */     
/* 512 */     if (this.w > max) {
/* 513 */       this.w = max;
/* 514 */     } else if (this.w < min) {
/* 515 */       this.w = min;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(int min) {
/* 525 */     if (this.x < min) {
/* 526 */       this.x = min;
/*     */     }
/* 528 */     if (this.y < min) {
/* 529 */       this.y = min;
/*     */     }
/* 531 */     if (this.z < min) {
/* 532 */       this.z = min;
/*     */     }
/* 534 */     if (this.w < min) {
/* 535 */       this.w = min;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(int max) {
/* 544 */     if (this.x > max) {
/* 545 */       this.x = max;
/*     */     }
/* 547 */     if (this.y > max) {
/* 548 */       this.y = max;
/*     */     }
/* 550 */     if (this.z > max) {
/* 551 */       this.z = max;
/*     */     }
/* 553 */     if (this.w > max) {
/* 554 */       this.w = max;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 562 */     this.x = Math.abs(this.x);
/* 563 */     this.y = Math.abs(this.y);
/* 564 */     this.z = Math.abs(this.z);
/* 565 */     this.w = Math.abs(this.w);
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
/*     */   public Object clone() {
/*     */     try {
/* 579 */       return super.clone();
/* 580 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 582 */       throw new InternalError();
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
/*     */   public final int getX() {
/* 596 */     return this.x;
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
/*     */   public final void setX(int x) {
/* 608 */     this.x = x;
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
/*     */   public final int getY() {
/* 620 */     return this.y;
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
/*     */   public final void setY(int y) {
/* 632 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getZ() {
/* 643 */     return this.z;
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
/*     */   public final void setZ(int z) {
/* 655 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getW() {
/* 665 */     return this.w;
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
/*     */   public final void setW(int w) {
/* 677 */     this.w = w;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple4i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */