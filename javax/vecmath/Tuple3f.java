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
/*     */ public abstract class Tuple3f
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = 5019834619484343712L;
/*     */   public float x;
/*     */   public float y;
/*     */   public float z;
/*     */   
/*     */   public Tuple3f(float x, float y, float z) {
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
/*     */   
/*     */   public Tuple3f(float[] t) {
/*  81 */     this.x = t[0];
/*  82 */     this.y = t[1];
/*  83 */     this.z = t[2];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3f(Tuple3f t1) {
/*  93 */     this.x = t1.x;
/*  94 */     this.y = t1.y;
/*  95 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3f(Tuple3d t1) {
/* 105 */     this.x = (float)t1.x;
/* 106 */     this.y = (float)t1.y;
/* 107 */     this.z = (float)t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3f() {
/* 116 */     this.x = 0.0F;
/* 117 */     this.y = 0.0F;
/* 118 */     this.z = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 128 */     return "(" + this.x + ", " + this.y + ", " + this.z + ")";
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
/*     */   public final void set(float x, float y, float z) {
/* 140 */     this.x = x;
/* 141 */     this.y = y;
/* 142 */     this.z = z;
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
/* 153 */     this.x = t[0];
/* 154 */     this.y = t[1];
/* 155 */     this.z = t[2];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3f t1) {
/* 165 */     this.x = t1.x;
/* 166 */     this.y = t1.y;
/* 167 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3d t1) {
/* 177 */     this.x = (float)t1.x;
/* 178 */     this.y = (float)t1.y;
/* 179 */     this.z = (float)t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(float[] t) {
/* 189 */     t[0] = this.x;
/* 190 */     t[1] = this.y;
/* 191 */     t[2] = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple3f t) {
/* 201 */     t.x = this.x;
/* 202 */     t.y = this.y;
/* 203 */     t.z = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3f t1, Tuple3f t2) {
/* 214 */     t1.x += t2.x;
/* 215 */     t1.y += t2.y;
/* 216 */     t1.z += t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3f t1) {
/* 226 */     this.x += t1.x;
/* 227 */     this.y += t1.y;
/* 228 */     this.z += t1.z;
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
/*     */   public final void sub(Tuple3f t1, Tuple3f t2) {
/* 240 */     t1.x -= t2.x;
/* 241 */     t1.y -= t2.y;
/* 242 */     t1.z -= t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple3f t1) {
/* 253 */     this.x -= t1.x;
/* 254 */     this.y -= t1.y;
/* 255 */     this.z -= t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple3f t1) {
/* 265 */     this.x = -t1.x;
/* 266 */     this.y = -t1.y;
/* 267 */     this.z = -t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 276 */     this.x = -this.x;
/* 277 */     this.y = -this.y;
/* 278 */     this.z = -this.z;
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
/*     */   public final void scale(float s, Tuple3f t1) {
/* 290 */     this.x = s * t1.x;
/* 291 */     this.y = s * t1.y;
/* 292 */     this.z = s * t1.z;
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
/* 303 */     this.x *= s;
/* 304 */     this.y *= s;
/* 305 */     this.z *= s;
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
/*     */   public final void scaleAdd(float s, Tuple3f t1, Tuple3f t2) {
/* 318 */     this.x = s * t1.x + t2.x;
/* 319 */     this.y = s * t1.y + t2.y;
/* 320 */     this.z = s * t1.z + t2.z;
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
/*     */   public final void scaleAdd(float s, Tuple3f t1) {
/* 333 */     this.x = s * this.x + t1.x;
/* 334 */     this.y = s * this.y + t1.y;
/* 335 */     this.z = s * this.z + t1.z;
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
/*     */   public boolean equals(Tuple3f t1) {
/*     */     try {
/* 349 */       return (this.x == t1.x && this.y == t1.y && this.z == t1.z);
/*     */     } catch (NullPointerException e2) {
/* 351 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object t1) {
/*     */     
/* 363 */     try { Tuple3f t2 = (Tuple3f)t1;
/* 364 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z); }
/*     */     catch (NullPointerException e2)
/* 366 */     { return false; }
/* 367 */     catch (ClassCastException e1) { return false; }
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
/*     */   public boolean epsilonEquals(Tuple3f t1, float epsilon) {
/* 384 */     float diff = this.x - t1.x;
/* 385 */     if (Float.isNaN(diff)) return false; 
/* 386 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 388 */     diff = this.y - t1.y;
/* 389 */     if (Float.isNaN(diff)) return false; 
/* 390 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 392 */     diff = this.z - t1.z;
/* 393 */     if (Float.isNaN(diff)) return false; 
/* 394 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 396 */     return true;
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
/* 410 */     long bits = 1L;
/* 411 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.x);
/* 412 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.y);
/* 413 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.z);
/* 414 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public final void clamp(float min, float max, Tuple3f t) {
/* 428 */     if (t.x > max) {
/* 429 */       this.x = max;
/* 430 */     } else if (t.x < min) {
/* 431 */       this.x = min;
/*     */     } else {
/* 433 */       this.x = t.x;
/*     */     } 
/*     */     
/* 436 */     if (t.y > max) {
/* 437 */       this.y = max;
/* 438 */     } else if (t.y < min) {
/* 439 */       this.y = min;
/*     */     } else {
/* 441 */       this.y = t.y;
/*     */     } 
/*     */     
/* 444 */     if (t.z > max) {
/* 445 */       this.z = max;
/* 446 */     } else if (t.z < min) {
/* 447 */       this.z = min;
/*     */     } else {
/* 449 */       this.z = t.z;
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
/*     */   public final void clampMin(float min, Tuple3f t) {
/* 463 */     if (t.x < min) {
/* 464 */       this.x = min;
/*     */     } else {
/* 466 */       this.x = t.x;
/*     */     } 
/*     */     
/* 469 */     if (t.y < min) {
/* 470 */       this.y = min;
/*     */     } else {
/* 472 */       this.y = t.y;
/*     */     } 
/*     */     
/* 475 */     if (t.z < min) {
/* 476 */       this.z = min;
/*     */     } else {
/* 478 */       this.z = t.z;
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
/*     */   public final void clampMax(float max, Tuple3f t) {
/* 492 */     if (t.x > max) {
/* 493 */       this.x = max;
/*     */     } else {
/* 495 */       this.x = t.x;
/*     */     } 
/*     */     
/* 498 */     if (t.y > max) {
/* 499 */       this.y = max;
/*     */     } else {
/* 501 */       this.y = t.y;
/*     */     } 
/*     */     
/* 504 */     if (t.z > max) {
/* 505 */       this.z = max;
/*     */     } else {
/* 507 */       this.z = t.z;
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
/*     */   public final void absolute(Tuple3f t) {
/* 520 */     this.x = Math.abs(t.x);
/* 521 */     this.y = Math.abs(t.y);
/* 522 */     this.z = Math.abs(t.z);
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
/*     */   public final void clamp(float min, float max) {
/* 534 */     if (this.x > max) {
/* 535 */       this.x = max;
/* 536 */     } else if (this.x < min) {
/* 537 */       this.x = min;
/*     */     } 
/*     */     
/* 540 */     if (this.y > max) {
/* 541 */       this.y = max;
/* 542 */     } else if (this.y < min) {
/* 543 */       this.y = min;
/*     */     } 
/*     */     
/* 546 */     if (this.z > max) {
/* 547 */       this.z = max;
/* 548 */     } else if (this.z < min) {
/* 549 */       this.z = min;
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
/* 561 */     if (this.x < min) this.x = min; 
/* 562 */     if (this.y < min) this.y = min; 
/* 563 */     if (this.z < min) this.z = min;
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
/* 574 */     if (this.x > max) this.x = max; 
/* 575 */     if (this.y > max) this.y = max; 
/* 576 */     if (this.z > max) this.z = max;
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 586 */     this.x = Math.abs(this.x);
/* 587 */     this.y = Math.abs(this.y);
/* 588 */     this.z = Math.abs(this.z);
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
/*     */   public final void interpolate(Tuple3f t1, Tuple3f t2, float alpha) {
/* 602 */     this.x = (1.0F - alpha) * t1.x + alpha * t2.x;
/* 603 */     this.y = (1.0F - alpha) * t1.y + alpha * t2.y;
/* 604 */     this.z = (1.0F - alpha) * t1.z + alpha * t2.z;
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
/*     */   public final void interpolate(Tuple3f t1, float alpha) {
/* 618 */     this.x = (1.0F - alpha) * this.x + alpha * t1.x;
/* 619 */     this.y = (1.0F - alpha) * this.y + alpha * t1.y;
/* 620 */     this.z = (1.0F - alpha) * this.z + alpha * t1.z;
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
/*     */   public Object clone() {
/*     */     try {
/* 636 */       return super.clone();
/* 637 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 639 */       throw new InternalError();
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
/*     */   public final float getX() {
/* 652 */     return this.x;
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
/* 664 */     this.x = x;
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
/* 676 */     return this.y;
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
/* 688 */     this.y = y;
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
/* 699 */     return this.z;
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
/* 711 */     this.z = z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple3f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */