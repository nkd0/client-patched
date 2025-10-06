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
/*     */ public abstract class Tuple4f
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = 7068460319248845763L;
/*     */   public float x;
/*     */   public float y;
/*     */   public float z;
/*     */   public float w;
/*     */   
/*     */   public Tuple4f(float x, float y, float z, float w) {
/*  75 */     this.x = x;
/*  76 */     this.y = y;
/*  77 */     this.z = z;
/*  78 */     this.w = w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4f(float[] t) {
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
/*     */   public Tuple4f(Tuple4f t1) {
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
/*     */ 
/*     */   
/*     */   public Tuple4f(Tuple4d t1) {
/* 114 */     this.x = (float)t1.x;
/* 115 */     this.y = (float)t1.y;
/* 116 */     this.z = (float)t1.z;
/* 117 */     this.w = (float)t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4f() {
/* 126 */     this.x = 0.0F;
/* 127 */     this.y = 0.0F;
/* 128 */     this.z = 0.0F;
/* 129 */     this.w = 0.0F;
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
/*     */   public final void set(float x, float y, float z, float w) {
/* 142 */     this.x = x;
/* 143 */     this.y = y;
/* 144 */     this.z = z;
/* 145 */     this.w = w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(float[] t) {
/* 156 */     this.x = t[0];
/* 157 */     this.y = t[1];
/* 158 */     this.z = t[2];
/* 159 */     this.w = t[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple4f t1) {
/* 169 */     this.x = t1.x;
/* 170 */     this.y = t1.y;
/* 171 */     this.z = t1.z;
/* 172 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple4d t1) {
/* 182 */     this.x = (float)t1.x;
/* 183 */     this.y = (float)t1.y;
/* 184 */     this.z = (float)t1.z;
/* 185 */     this.w = (float)t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(float[] t) {
/* 195 */     t[0] = this.x;
/* 196 */     t[1] = this.y;
/* 197 */     t[2] = this.z;
/* 198 */     t[3] = this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple4f t) {
/* 208 */     t.x = this.x;
/* 209 */     t.y = this.y;
/* 210 */     t.z = this.z;
/* 211 */     t.w = this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4f t1, Tuple4f t2) {
/* 222 */     t1.x += t2.x;
/* 223 */     t1.y += t2.y;
/* 224 */     t1.z += t2.z;
/* 225 */     t1.w += t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4f t1) {
/* 235 */     this.x += t1.x;
/* 236 */     this.y += t1.y;
/* 237 */     this.z += t1.z;
/* 238 */     this.w += t1.w;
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
/*     */   public final void sub(Tuple4f t1, Tuple4f t2) {
/* 250 */     t1.x -= t2.x;
/* 251 */     t1.y -= t2.y;
/* 252 */     t1.z -= t2.z;
/* 253 */     t1.w -= t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple4f t1) {
/* 264 */     this.x -= t1.x;
/* 265 */     this.y -= t1.y;
/* 266 */     this.z -= t1.z;
/* 267 */     this.w -= t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple4f t1) {
/* 277 */     this.x = -t1.x;
/* 278 */     this.y = -t1.y;
/* 279 */     this.z = -t1.z;
/* 280 */     this.w = -t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 289 */     this.x = -this.x;
/* 290 */     this.y = -this.y;
/* 291 */     this.z = -this.z;
/* 292 */     this.w = -this.w;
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
/*     */   public final void scale(float s, Tuple4f t1) {
/* 304 */     this.x = s * t1.x;
/* 305 */     this.y = s * t1.y;
/* 306 */     this.z = s * t1.z;
/* 307 */     this.w = s * t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(float s) {
/* 318 */     this.x *= s;
/* 319 */     this.y *= s;
/* 320 */     this.z *= s;
/* 321 */     this.w *= s;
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
/*     */   public final void scaleAdd(float s, Tuple4f t1, Tuple4f t2) {
/* 334 */     this.x = s * t1.x + t2.x;
/* 335 */     this.y = s * t1.y + t2.y;
/* 336 */     this.z = s * t1.z + t2.z;
/* 337 */     this.w = s * t1.w + t2.w;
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
/*     */   public final void scaleAdd(float s, Tuple4f t1) {
/* 349 */     this.x = s * this.x + t1.x;
/* 350 */     this.y = s * this.y + t1.y;
/* 351 */     this.z = s * this.z + t1.z;
/* 352 */     this.w = s * this.w + t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 363 */     return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Tuple4f t1) {
/*     */     try {
/* 375 */       return (this.x == t1.x && this.y == t1.y && this.z == t1.z && this.w == t1.w);
/*     */     } catch (NullPointerException e2) {
/*     */       
/* 378 */       return false;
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
/*     */   public boolean equals(Object t1) {
/*     */     
/* 391 */     try { Tuple4f t2 = (Tuple4f)t1;
/* 392 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z && this.w == t2.w); }
/*     */     catch (NullPointerException e2)
/*     */     
/* 395 */     { return false; }
/* 396 */     catch (ClassCastException e1) { return false; }
/*     */   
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
/*     */   public boolean epsilonEquals(Tuple4f t1, float epsilon) {
/* 414 */     float diff = this.x - t1.x;
/* 415 */     if (Float.isNaN(diff)) return false; 
/* 416 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 418 */     diff = this.y - t1.y;
/* 419 */     if (Float.isNaN(diff)) return false; 
/* 420 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 422 */     diff = this.z - t1.z;
/* 423 */     if (Float.isNaN(diff)) return false; 
/* 424 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 426 */     diff = this.w - t1.w;
/* 427 */     if (Float.isNaN(diff)) return false; 
/* 428 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 430 */     return true;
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
/* 443 */     long bits = 1L;
/* 444 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.x);
/* 445 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.y);
/* 446 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.z);
/* 447 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.w);
/* 448 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public final void clamp(float min, float max, Tuple4f t) {
/* 461 */     if (t.x > max) {
/* 462 */       this.x = max;
/* 463 */     } else if (t.x < min) {
/* 464 */       this.x = min;
/*     */     } else {
/* 466 */       this.x = t.x;
/*     */     } 
/*     */     
/* 469 */     if (t.y > max) {
/* 470 */       this.y = max;
/* 471 */     } else if (t.y < min) {
/* 472 */       this.y = min;
/*     */     } else {
/* 474 */       this.y = t.y;
/*     */     } 
/*     */     
/* 477 */     if (t.z > max) {
/* 478 */       this.z = max;
/* 479 */     } else if (t.z < min) {
/* 480 */       this.z = min;
/*     */     } else {
/* 482 */       this.z = t.z;
/*     */     } 
/*     */     
/* 485 */     if (t.w > max) {
/* 486 */       this.w = max;
/* 487 */     } else if (t.w < min) {
/* 488 */       this.w = min;
/*     */     } else {
/* 490 */       this.w = t.w;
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
/*     */   public final void clampMin(float min, Tuple4f t) {
/* 504 */     if (t.x < min) {
/* 505 */       this.x = min;
/*     */     } else {
/* 507 */       this.x = t.x;
/*     */     } 
/*     */     
/* 510 */     if (t.y < min) {
/* 511 */       this.y = min;
/*     */     } else {
/* 513 */       this.y = t.y;
/*     */     } 
/*     */     
/* 516 */     if (t.z < min) {
/* 517 */       this.z = min;
/*     */     } else {
/* 519 */       this.z = t.z;
/*     */     } 
/*     */     
/* 522 */     if (t.w < min) {
/* 523 */       this.w = min;
/*     */     } else {
/* 525 */       this.w = t.w;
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
/*     */   public final void clampMax(float max, Tuple4f t) {
/* 540 */     if (t.x > max) {
/* 541 */       this.x = max;
/*     */     } else {
/* 543 */       this.x = t.x;
/*     */     } 
/*     */     
/* 546 */     if (t.y > max) {
/* 547 */       this.y = max;
/*     */     } else {
/* 549 */       this.y = t.y;
/*     */     } 
/*     */     
/* 552 */     if (t.z > max) {
/* 553 */       this.z = max;
/*     */     } else {
/* 555 */       this.z = t.z;
/*     */     } 
/*     */     
/* 558 */     if (t.w > max) {
/* 559 */       this.w = max;
/*     */     } else {
/* 561 */       this.w = t.z;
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
/*     */   public final void absolute(Tuple4f t) {
/* 574 */     this.x = Math.abs(t.x);
/* 575 */     this.y = Math.abs(t.y);
/* 576 */     this.z = Math.abs(t.z);
/* 577 */     this.w = Math.abs(t.w);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(float min, float max) {
/* 588 */     if (this.x > max) {
/* 589 */       this.x = max;
/* 590 */     } else if (this.x < min) {
/* 591 */       this.x = min;
/*     */     } 
/*     */     
/* 594 */     if (this.y > max) {
/* 595 */       this.y = max;
/* 596 */     } else if (this.y < min) {
/* 597 */       this.y = min;
/*     */     } 
/*     */     
/* 600 */     if (this.z > max) {
/* 601 */       this.z = max;
/* 602 */     } else if (this.z < min) {
/* 603 */       this.z = min;
/*     */     } 
/*     */     
/* 606 */     if (this.w > max) {
/* 607 */       this.w = max;
/* 608 */     } else if (this.w < min) {
/* 609 */       this.w = min;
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
/*     */   public final void clampMin(float min) {
/* 621 */     if (this.x < min) this.x = min; 
/* 622 */     if (this.y < min) this.y = min; 
/* 623 */     if (this.z < min) this.z = min; 
/* 624 */     if (this.w < min) this.w = min;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(float max) {
/* 635 */     if (this.x > max) this.x = max; 
/* 636 */     if (this.y > max) this.y = max; 
/* 637 */     if (this.z > max) this.z = max; 
/* 638 */     if (this.w > max) this.w = max;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 648 */     this.x = Math.abs(this.x);
/* 649 */     this.y = Math.abs(this.y);
/* 650 */     this.z = Math.abs(this.z);
/* 651 */     this.w = Math.abs(this.w);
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
/*     */   public void interpolate(Tuple4f t1, Tuple4f t2, float alpha) {
/* 664 */     this.x = (1.0F - alpha) * t1.x + alpha * t2.x;
/* 665 */     this.y = (1.0F - alpha) * t1.y + alpha * t2.y;
/* 666 */     this.z = (1.0F - alpha) * t1.z + alpha * t2.z;
/* 667 */     this.w = (1.0F - alpha) * t1.w + alpha * t2.w;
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
/*     */   public void interpolate(Tuple4f t1, float alpha) {
/* 680 */     this.x = (1.0F - alpha) * this.x + alpha * t1.x;
/* 681 */     this.y = (1.0F - alpha) * this.y + alpha * t1.y;
/* 682 */     this.z = (1.0F - alpha) * this.z + alpha * t1.z;
/* 683 */     this.w = (1.0F - alpha) * this.w + alpha * t1.w;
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
/*     */   public Object clone() {
/*     */     try {
/* 698 */       return super.clone();
/* 699 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 701 */       throw new InternalError();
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
/*     */   public final float getX() {
/* 713 */     return this.x;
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
/*     */   public final void setX(float x) {
/* 725 */     this.x = x;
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
/*     */   public final float getY() {
/* 737 */     return this.y;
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
/*     */   public final void setY(float y) {
/* 749 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getZ() {
/* 760 */     return this.z;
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
/*     */   public final void setZ(float z) {
/* 772 */     this.z = z;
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
/*     */   public final float getW() {
/* 784 */     return this.w;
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
/*     */   public final void setW(float w) {
/* 796 */     this.w = w;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple4f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */