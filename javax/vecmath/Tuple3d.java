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
/*     */ public abstract class Tuple3d
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = 5542096614926168415L;
/*     */   public double x;
/*     */   public double y;
/*     */   public double z;
/*     */   
/*     */   public Tuple3d(double x, double y, double z) {
/*  69 */     this.x = x;
/*  70 */     this.y = y;
/*  71 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3d(double[] t) {
/*  80 */     this.x = t[0];
/*  81 */     this.y = t[1];
/*  82 */     this.z = t[2];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3d(Tuple3d t1) {
/*  91 */     this.x = t1.x;
/*  92 */     this.y = t1.y;
/*  93 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3d(Tuple3f t1) {
/* 102 */     this.x = t1.x;
/* 103 */     this.y = t1.y;
/* 104 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3d() {
/* 112 */     this.x = 0.0D;
/* 113 */     this.y = 0.0D;
/* 114 */     this.z = 0.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(double x, double y, double z) {
/* 125 */     this.x = x;
/* 126 */     this.y = y;
/* 127 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(double[] t) {
/* 137 */     this.x = t[0];
/* 138 */     this.y = t[1];
/* 139 */     this.z = t[2];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3d t1) {
/* 148 */     this.x = t1.x;
/* 149 */     this.y = t1.y;
/* 150 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3f t1) {
/* 159 */     this.x = t1.x;
/* 160 */     this.y = t1.y;
/* 161 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(double[] t) {
/* 171 */     t[0] = this.x;
/* 172 */     t[1] = this.y;
/* 173 */     t[2] = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple3d t) {
/* 183 */     t.x = this.x;
/* 184 */     t.y = this.y;
/* 185 */     t.z = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3d t1, Tuple3d t2) {
/* 196 */     t1.x += t2.x;
/* 197 */     t1.y += t2.y;
/* 198 */     t1.z += t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3d t1) {
/* 208 */     this.x += t1.x;
/* 209 */     this.y += t1.y;
/* 210 */     this.z += t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple3d t1, Tuple3d t2) {
/* 221 */     t1.x -= t2.x;
/* 222 */     t1.y -= t2.y;
/* 223 */     t1.z -= t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple3d t1) {
/* 233 */     this.x -= t1.x;
/* 234 */     this.y -= t1.y;
/* 235 */     this.z -= t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple3d t1) {
/* 245 */     this.x = -t1.x;
/* 246 */     this.y = -t1.y;
/* 247 */     this.z = -t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 256 */     this.x = -this.x;
/* 257 */     this.y = -this.y;
/* 258 */     this.z = -this.z;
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
/*     */   public final void scale(double s, Tuple3d t1) {
/* 270 */     this.x = s * t1.x;
/* 271 */     this.y = s * t1.y;
/* 272 */     this.z = s * t1.z;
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
/* 283 */     this.x *= s;
/* 284 */     this.y *= s;
/* 285 */     this.z *= s;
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
/*     */   public final void scaleAdd(double s, Tuple3d t1, Tuple3d t2) {
/* 298 */     this.x = s * t1.x + t2.x;
/* 299 */     this.y = s * t1.y + t2.y;
/* 300 */     this.z = s * t1.z + t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(double s, Tuple3f t1) {
/* 308 */     scaleAdd(s, new Point3d(t1));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(double s, Tuple3d t1) {
/* 319 */     this.x = s * this.x + t1.x;
/* 320 */     this.y = s * this.y + t1.y;
/* 321 */     this.z = s * this.z + t1.z;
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
/* 332 */     return "(" + this.x + ", " + this.y + ", " + this.z + ")";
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
/* 345 */     long bits = 1L;
/* 346 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.x);
/* 347 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.y);
/* 348 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.z);
/* 349 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public boolean equals(Tuple3d t1) {
/*     */     try {
/* 362 */       return (this.x == t1.x && this.y == t1.y && this.z == t1.z);
/*     */     } catch (NullPointerException e2) {
/* 364 */       return false;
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
/* 377 */     try { Tuple3d t2 = (Tuple3d)t1;
/* 378 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z); }
/*     */     catch (ClassCastException e1)
/* 380 */     { return false; }
/* 381 */     catch (NullPointerException e2) { return false; }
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
/*     */   public boolean epsilonEquals(Tuple3d t1, double epsilon) {
/* 398 */     double diff = this.x - t1.x;
/* 399 */     if (Double.isNaN(diff)) return false; 
/* 400 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 402 */     diff = this.y - t1.y;
/* 403 */     if (Double.isNaN(diff)) return false; 
/* 404 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 406 */     diff = this.z - t1.z;
/* 407 */     if (Double.isNaN(diff)) return false; 
/* 408 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 410 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(float min, float max, Tuple3d t) {
/* 419 */     clamp(min, max, t);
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
/*     */   public final void clamp(double min, double max, Tuple3d t) {
/* 431 */     if (t.x > max) {
/* 432 */       this.x = max;
/* 433 */     } else if (t.x < min) {
/* 434 */       this.x = min;
/*     */     } else {
/* 436 */       this.x = t.x;
/*     */     } 
/*     */     
/* 439 */     if (t.y > max) {
/* 440 */       this.y = max;
/* 441 */     } else if (t.y < min) {
/* 442 */       this.y = min;
/*     */     } else {
/* 444 */       this.y = t.y;
/*     */     } 
/*     */     
/* 447 */     if (t.z > max) {
/* 448 */       this.z = max;
/* 449 */     } else if (t.z < min) {
/* 450 */       this.z = min;
/*     */     } else {
/* 452 */       this.z = t.z;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(float min, Tuple3d t) {
/* 462 */     clampMin(min, t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(double min, Tuple3d t) {
/* 473 */     if (t.x < min) {
/* 474 */       this.x = min;
/*     */     } else {
/* 476 */       this.x = t.x;
/*     */     } 
/*     */     
/* 479 */     if (t.y < min) {
/* 480 */       this.y = min;
/*     */     } else {
/* 482 */       this.y = t.y;
/*     */     } 
/*     */     
/* 485 */     if (t.z < min) {
/* 486 */       this.z = min;
/*     */     } else {
/* 488 */       this.z = t.z;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(float max, Tuple3d t) {
/* 498 */     clampMax(max, t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(double max, Tuple3d t) {
/* 509 */     if (t.x > max) {
/* 510 */       this.x = max;
/*     */     } else {
/* 512 */       this.x = t.x;
/*     */     } 
/*     */     
/* 515 */     if (t.y > max) {
/* 516 */       this.y = max;
/*     */     } else {
/* 518 */       this.y = t.y;
/*     */     } 
/*     */     
/* 521 */     if (t.z > max) {
/* 522 */       this.z = max;
/*     */     } else {
/* 524 */       this.z = t.z;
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
/*     */   public final void absolute(Tuple3d t) {
/* 537 */     this.x = Math.abs(t.x);
/* 538 */     this.y = Math.abs(t.y);
/* 539 */     this.z = Math.abs(t.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(float min, float max) {
/* 548 */     clamp(min, max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(double min, double max) {
/* 558 */     if (this.x > max) {
/* 559 */       this.x = max;
/* 560 */     } else if (this.x < min) {
/* 561 */       this.x = min;
/*     */     } 
/*     */     
/* 564 */     if (this.y > max) {
/* 565 */       this.y = max;
/* 566 */     } else if (this.y < min) {
/* 567 */       this.y = min;
/*     */     } 
/*     */     
/* 570 */     if (this.z > max) {
/* 571 */       this.z = max;
/* 572 */     } else if (this.z < min) {
/* 573 */       this.z = min;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(float min) {
/* 583 */     clampMin(min);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(double min) {
/* 592 */     if (this.x < min) this.x = min; 
/* 593 */     if (this.y < min) this.y = min; 
/* 594 */     if (this.z < min) this.z = min;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(float max) {
/* 603 */     clampMax(max);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(double max) {
/* 612 */     if (this.x > max) this.x = max; 
/* 613 */     if (this.y > max) this.y = max; 
/* 614 */     if (this.z > max) this.z = max;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 623 */     this.x = Math.abs(this.x);
/* 624 */     this.y = Math.abs(this.y);
/* 625 */     this.z = Math.abs(this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void interpolate(Tuple3d t1, Tuple3d t2, float alpha) {
/* 633 */     interpolate(t1, t2, alpha);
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
/*     */   public final void interpolate(Tuple3d t1, Tuple3d t2, double alpha) {
/* 645 */     this.x = (1.0D - alpha) * t1.x + alpha * t2.x;
/* 646 */     this.y = (1.0D - alpha) * t1.y + alpha * t2.y;
/* 647 */     this.z = (1.0D - alpha) * t1.z + alpha * t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void interpolate(Tuple3d t1, float alpha) {
/* 655 */     interpolate(t1, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void interpolate(Tuple3d t1, double alpha) {
/* 666 */     this.x = (1.0D - alpha) * this.x + alpha * t1.x;
/* 667 */     this.y = (1.0D - alpha) * this.y + alpha * t1.y;
/* 668 */     this.z = (1.0D - alpha) * this.z + alpha * t1.z;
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
/* 682 */       return super.clone();
/* 683 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 685 */       throw new InternalError();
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
/* 697 */     return this.x;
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
/* 709 */     this.x = x;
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
/* 721 */     return this.y;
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
/* 733 */     this.y = y;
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
/* 744 */     return this.z;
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
/* 756 */     this.z = z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple3d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */