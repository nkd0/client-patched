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
/*     */ public abstract class Tuple4d
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = -4748953690425311052L;
/*     */   public double x;
/*     */   public double y;
/*     */   public double z;
/*     */   public double w;
/*     */   
/*     */   public Tuple4d(double x, double y, double z, double w) {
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
/*     */   
/*     */   public Tuple4d(double[] t) {
/*  89 */     this.x = t[0];
/*  90 */     this.y = t[1];
/*  91 */     this.z = t[2];
/*  92 */     this.w = t[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4d(Tuple4d t1) {
/* 102 */     this.x = t1.x;
/* 103 */     this.y = t1.y;
/* 104 */     this.z = t1.z;
/* 105 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4d(Tuple4f t1) {
/* 115 */     this.x = t1.x;
/* 116 */     this.y = t1.y;
/* 117 */     this.z = t1.z;
/* 118 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple4d() {
/* 127 */     this.x = 0.0D;
/* 128 */     this.y = 0.0D;
/* 129 */     this.z = 0.0D;
/* 130 */     this.w = 0.0D;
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
/*     */   public final void set(double x, double y, double z, double w) {
/* 143 */     this.x = x;
/* 144 */     this.y = y;
/* 145 */     this.z = z;
/* 146 */     this.w = w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(double[] t) {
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
/*     */   public final void set(Tuple4d t1) {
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
/*     */   public final void set(Tuple4f t1) {
/* 182 */     this.x = t1.x;
/* 183 */     this.y = t1.y;
/* 184 */     this.z = t1.z;
/* 185 */     this.w = t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(double[] t) {
/* 196 */     t[0] = this.x;
/* 197 */     t[1] = this.y;
/* 198 */     t[2] = this.z;
/* 199 */     t[3] = this.w;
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
/*     */   public final void get(Tuple4d t) {
/* 211 */     t.x = this.x;
/* 212 */     t.y = this.y;
/* 213 */     t.z = this.z;
/* 214 */     t.w = this.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4d t1, Tuple4d t2) {
/* 225 */     t1.x += t2.x;
/* 226 */     t1.y += t2.y;
/* 227 */     t1.z += t2.z;
/* 228 */     t1.w += t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple4d t1) {
/* 238 */     this.x += t1.x;
/* 239 */     this.y += t1.y;
/* 240 */     this.z += t1.z;
/* 241 */     this.w += t1.w;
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
/*     */   public final void sub(Tuple4d t1, Tuple4d t2) {
/* 253 */     t1.x -= t2.x;
/* 254 */     t1.y -= t2.y;
/* 255 */     t1.z -= t2.z;
/* 256 */     t1.w -= t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple4d t1) {
/* 267 */     this.x -= t1.x;
/* 268 */     this.y -= t1.y;
/* 269 */     this.z -= t1.z;
/* 270 */     this.w -= t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple4d t1) {
/* 280 */     this.x = -t1.x;
/* 281 */     this.y = -t1.y;
/* 282 */     this.z = -t1.z;
/* 283 */     this.w = -t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 292 */     this.x = -this.x;
/* 293 */     this.y = -this.y;
/* 294 */     this.z = -this.z;
/* 295 */     this.w = -this.w;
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
/*     */   public final void scale(double s, Tuple4d t1) {
/* 307 */     this.x = s * t1.x;
/* 308 */     this.y = s * t1.y;
/* 309 */     this.z = s * t1.z;
/* 310 */     this.w = s * t1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(double s) {
/* 321 */     this.x *= s;
/* 322 */     this.y *= s;
/* 323 */     this.z *= s;
/* 324 */     this.w *= s;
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
/*     */   public final void scaleAdd(double s, Tuple4d t1, Tuple4d t2) {
/* 337 */     this.x = s * t1.x + t2.x;
/* 338 */     this.y = s * t1.y + t2.y;
/* 339 */     this.z = s * t1.z + t2.z;
/* 340 */     this.w = s * t1.w + t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(float s, Tuple4d t1) {
/* 349 */     scaleAdd(s, t1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(double s, Tuple4d t1) {
/* 360 */     this.x = s * this.x + t1.x;
/* 361 */     this.y = s * this.y + t1.y;
/* 362 */     this.z = s * this.z + t1.z;
/* 363 */     this.w = s * this.w + t1.w;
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
/* 374 */     return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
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
/*     */   public boolean equals(Tuple4d t1) {
/*     */     try {
/* 387 */       return (this.x == t1.x && this.y == t1.y && this.z == t1.z && this.w == t1.w);
/*     */     } catch (NullPointerException e2) {
/*     */       
/* 390 */       return false;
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
/*     */   public boolean equals(Object t1) {
/*     */     
/* 404 */     try { Tuple4d t2 = (Tuple4d)t1;
/* 405 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z && this.w == t2.w); }
/*     */     catch (NullPointerException e2)
/*     */     
/* 408 */     { return false; }
/* 409 */     catch (ClassCastException e1) { return false; }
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
/*     */   public boolean epsilonEquals(Tuple4d t1, double epsilon) {
/* 427 */     double diff = this.x - t1.x;
/* 428 */     if (Double.isNaN(diff)) return false; 
/* 429 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 431 */     diff = this.y - t1.y;
/* 432 */     if (Double.isNaN(diff)) return false; 
/* 433 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 435 */     diff = this.z - t1.z;
/* 436 */     if (Double.isNaN(diff)) return false; 
/* 437 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 439 */     diff = this.w - t1.w;
/* 440 */     if (Double.isNaN(diff)) return false; 
/* 441 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 443 */     return true;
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
/*     */   public int hashCode() {
/* 457 */     long bits = 1L;
/* 458 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.x);
/* 459 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.y);
/* 460 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.z);
/* 461 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.w);
/* 462 */     return (int)(bits ^ bits >> 32L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(float min, float max, Tuple4d t) {
/* 470 */     clamp(min, max, t);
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
/*     */   public final void clamp(double min, double max, Tuple4d t) {
/* 482 */     if (t.x > max) {
/* 483 */       this.x = max;
/* 484 */     } else if (t.x < min) {
/* 485 */       this.x = min;
/*     */     } else {
/* 487 */       this.x = t.x;
/*     */     } 
/*     */     
/* 490 */     if (t.y > max) {
/* 491 */       this.y = max;
/* 492 */     } else if (t.y < min) {
/* 493 */       this.y = min;
/*     */     } else {
/* 495 */       this.y = t.y;
/*     */     } 
/*     */     
/* 498 */     if (t.z > max) {
/* 499 */       this.z = max;
/* 500 */     } else if (t.z < min) {
/* 501 */       this.z = min;
/*     */     } else {
/* 503 */       this.z = t.z;
/*     */     } 
/*     */     
/* 506 */     if (t.w > max) {
/* 507 */       this.w = max;
/* 508 */     } else if (t.w < min) {
/* 509 */       this.w = min;
/*     */     } else {
/* 511 */       this.w = t.w;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(float min, Tuple4d t) {
/* 521 */     clampMin(min, t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(double min, Tuple4d t) {
/* 532 */     if (t.x < min) {
/* 533 */       this.x = min;
/*     */     } else {
/* 535 */       this.x = t.x;
/*     */     } 
/*     */     
/* 538 */     if (t.y < min) {
/* 539 */       this.y = min;
/*     */     } else {
/* 541 */       this.y = t.y;
/*     */     } 
/*     */     
/* 544 */     if (t.z < min) {
/* 545 */       this.z = min;
/*     */     } else {
/* 547 */       this.z = t.z;
/*     */     } 
/*     */     
/* 550 */     if (t.w < min) {
/* 551 */       this.w = min;
/*     */     } else {
/* 553 */       this.w = t.w;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(float max, Tuple4d t) {
/* 563 */     clampMax(max, t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(double max, Tuple4d t) {
/* 574 */     if (t.x > max) {
/* 575 */       this.x = max;
/*     */     } else {
/* 577 */       this.x = t.x;
/*     */     } 
/*     */     
/* 580 */     if (t.y > max) {
/* 581 */       this.y = max;
/*     */     } else {
/* 583 */       this.y = t.y;
/*     */     } 
/*     */     
/* 586 */     if (t.z > max) {
/* 587 */       this.z = max;
/*     */     } else {
/* 589 */       this.z = t.z;
/*     */     } 
/*     */     
/* 592 */     if (t.w > max) {
/* 593 */       this.w = max;
/*     */     } else {
/* 595 */       this.w = t.z;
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
/*     */   public final void absolute(Tuple4d t) {
/* 608 */     this.x = Math.abs(t.x);
/* 609 */     this.y = Math.abs(t.y);
/* 610 */     this.z = Math.abs(t.z);
/* 611 */     this.w = Math.abs(t.w);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(float min, float max) {
/* 621 */     clamp(min, max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(double min, double max) {
/* 631 */     if (this.x > max) {
/* 632 */       this.x = max;
/* 633 */     } else if (this.x < min) {
/* 634 */       this.x = min;
/*     */     } 
/*     */     
/* 637 */     if (this.y > max) {
/* 638 */       this.y = max;
/* 639 */     } else if (this.y < min) {
/* 640 */       this.y = min;
/*     */     } 
/*     */     
/* 643 */     if (this.z > max) {
/* 644 */       this.z = max;
/* 645 */     } else if (this.z < min) {
/* 646 */       this.z = min;
/*     */     } 
/*     */     
/* 649 */     if (this.w > max) {
/* 650 */       this.w = max;
/* 651 */     } else if (this.w < min) {
/* 652 */       this.w = min;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(float min) {
/* 662 */     clampMin(min);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(double min) {
/* 671 */     if (this.x < min) this.x = min; 
/* 672 */     if (this.y < min) this.y = min; 
/* 673 */     if (this.z < min) this.z = min; 
/* 674 */     if (this.w < min) this.w = min;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(float max) {
/* 682 */     clampMax(max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(double max) {
/* 691 */     if (this.x > max) this.x = max; 
/* 692 */     if (this.y > max) this.y = max; 
/* 693 */     if (this.z > max) this.z = max; 
/* 694 */     if (this.w > max) this.w = max;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 704 */     this.x = Math.abs(this.x);
/* 705 */     this.y = Math.abs(this.y);
/* 706 */     this.z = Math.abs(this.z);
/* 707 */     this.w = Math.abs(this.w);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolate(Tuple4d t1, Tuple4d t2, float alpha) {
/* 716 */     interpolate(t1, t2, alpha);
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
/*     */   public void interpolate(Tuple4d t1, Tuple4d t2, double alpha) {
/* 728 */     this.x = (1.0D - alpha) * t1.x + alpha * t2.x;
/* 729 */     this.y = (1.0D - alpha) * t1.y + alpha * t2.y;
/* 730 */     this.z = (1.0D - alpha) * t1.z + alpha * t2.z;
/* 731 */     this.w = (1.0D - alpha) * t1.w + alpha * t2.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolate(Tuple4d t1, float alpha) {
/* 739 */     interpolate(t1, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolate(Tuple4d t1, double alpha) {
/* 750 */     this.x = (1.0D - alpha) * this.x + alpha * t1.x;
/* 751 */     this.y = (1.0D - alpha) * this.y + alpha * t1.y;
/* 752 */     this.z = (1.0D - alpha) * this.z + alpha * t1.z;
/* 753 */     this.w = (1.0D - alpha) * this.w + alpha * t1.w;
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
/* 767 */       return super.clone();
/* 768 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 770 */       throw new InternalError();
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
/*     */   public final double getX() {
/* 782 */     return this.x;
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
/*     */   public final void setX(double x) {
/* 794 */     this.x = x;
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
/*     */   public final double getY() {
/* 806 */     return this.y;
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
/*     */   public final void setY(double y) {
/* 818 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double getZ() {
/* 829 */     return this.z;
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
/*     */   public final void setZ(double z) {
/* 841 */     this.z = z;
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
/*     */   public final double getW() {
/* 853 */     return this.w;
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
/*     */   public final void setW(double w) {
/* 865 */     this.w = w;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple4d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */