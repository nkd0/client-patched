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
/*     */ public abstract class Tuple3i
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = -732740491767276200L;
/*     */   public int x;
/*     */   public int y;
/*     */   public int z;
/*     */   
/*     */   public Tuple3i(int x, int y, int z) {
/*  70 */     this.x = x;
/*  71 */     this.y = y;
/*  72 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3i(int[] t) {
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
/*     */   public Tuple3i(Tuple3i t1) {
/*  93 */     this.x = t1.x;
/*  94 */     this.y = t1.y;
/*  95 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple3i() {
/* 103 */     this.x = 0;
/* 104 */     this.y = 0;
/* 105 */     this.z = 0;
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
/*     */   public final void set(int x, int y, int z) {
/* 117 */     this.x = x;
/* 118 */     this.y = y;
/* 119 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(int[] t) {
/* 129 */     this.x = t[0];
/* 130 */     this.y = t[1];
/* 131 */     this.z = t[2];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3i t1) {
/* 140 */     this.x = t1.x;
/* 141 */     this.y = t1.y;
/* 142 */     this.z = t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(int[] t) {
/* 151 */     t[0] = this.x;
/* 152 */     t[1] = this.y;
/* 153 */     t[2] = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple3i t) {
/* 162 */     t.x = this.x;
/* 163 */     t.y = this.y;
/* 164 */     t.z = this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3i t1, Tuple3i t2) {
/* 174 */     t1.x += t2.x;
/* 175 */     t1.y += t2.y;
/* 176 */     t1.z += t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple3i t1) {
/* 185 */     this.x += t1.x;
/* 186 */     this.y += t1.y;
/* 187 */     this.z += t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple3i t1, Tuple3i t2) {
/* 198 */     t1.x -= t2.x;
/* 199 */     t1.y -= t2.y;
/* 200 */     t1.z -= t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple3i t1) {
/* 210 */     this.x -= t1.x;
/* 211 */     this.y -= t1.y;
/* 212 */     this.z -= t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple3i t1) {
/* 221 */     this.x = -t1.x;
/* 222 */     this.y = -t1.y;
/* 223 */     this.z = -t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 231 */     this.x = -this.x;
/* 232 */     this.y = -this.y;
/* 233 */     this.z = -this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s, Tuple3i t1) {
/* 244 */     this.x = s * t1.x;
/* 245 */     this.y = s * t1.y;
/* 246 */     this.z = s * t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s) {
/* 256 */     this.x *= s;
/* 257 */     this.y *= s;
/* 258 */     this.z *= s;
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
/*     */   public final void scaleAdd(int s, Tuple3i t1, Tuple3i t2) {
/* 270 */     this.x = s * t1.x + t2.x;
/* 271 */     this.y = s * t1.y + t2.y;
/* 272 */     this.z = s * t1.z + t2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(int s, Tuple3i t1) {
/* 283 */     this.x = s * this.x + t1.x;
/* 284 */     this.y = s * this.y + t1.y;
/* 285 */     this.z = s * this.z + t1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 295 */     return "(" + this.x + ", " + this.y + ", " + this.z + ")";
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
/*     */     try {
/* 307 */       Tuple3i t2 = (Tuple3i)t1;
/* 308 */       return (this.x == t2.x && this.y == t2.y && this.z == t2.z);
/*     */     }
/* 310 */     catch (NullPointerException e2) {
/* 311 */       return false;
/*     */     }
/* 313 */     catch (ClassCastException e1) {
/* 314 */       return false;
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
/* 328 */     long bits = 1L;
/* 329 */     bits = 31L * bits + this.x;
/* 330 */     bits = 31L * bits + this.y;
/* 331 */     bits = 31L * bits + this.z;
/* 332 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public final void clamp(int min, int max, Tuple3i t) {
/* 344 */     if (t.x > max) {
/* 345 */       this.x = max;
/* 346 */     } else if (t.x < min) {
/* 347 */       this.x = min;
/*     */     } else {
/* 349 */       this.x = t.x;
/*     */     } 
/*     */     
/* 352 */     if (t.y > max) {
/* 353 */       this.y = max;
/* 354 */     } else if (t.y < min) {
/* 355 */       this.y = min;
/*     */     } else {
/* 357 */       this.y = t.y;
/*     */     } 
/*     */     
/* 360 */     if (t.z > max) {
/* 361 */       this.z = max;
/* 362 */     } else if (t.z < min) {
/* 363 */       this.z = min;
/*     */     } else {
/* 365 */       this.z = t.z;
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
/*     */   public final void clampMin(int min, Tuple3i t) {
/* 377 */     if (t.x < min) {
/* 378 */       this.x = min;
/*     */     } else {
/* 380 */       this.x = t.x;
/*     */     } 
/*     */     
/* 383 */     if (t.y < min) {
/* 384 */       this.y = min;
/*     */     } else {
/* 386 */       this.y = t.y;
/*     */     } 
/*     */     
/* 389 */     if (t.z < min) {
/* 390 */       this.z = min;
/*     */     } else {
/* 392 */       this.z = t.z;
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
/*     */   public final void clampMax(int max, Tuple3i t) {
/* 404 */     if (t.x > max) {
/* 405 */       this.x = max;
/*     */     } else {
/* 407 */       this.x = t.x;
/*     */     } 
/*     */     
/* 410 */     if (t.y > max) {
/* 411 */       this.y = max;
/*     */     } else {
/* 413 */       this.y = t.y;
/*     */     } 
/*     */     
/* 416 */     if (t.z > max) {
/* 417 */       this.z = max;
/*     */     } else {
/* 419 */       this.z = t.z;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute(Tuple3i t) {
/* 430 */     this.x = Math.abs(t.x);
/* 431 */     this.y = Math.abs(t.y);
/* 432 */     this.z = Math.abs(t.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(int min, int max) {
/* 442 */     if (this.x > max) {
/* 443 */       this.x = max;
/* 444 */     } else if (this.x < min) {
/* 445 */       this.x = min;
/*     */     } 
/*     */     
/* 448 */     if (this.y > max) {
/* 449 */       this.y = max;
/* 450 */     } else if (this.y < min) {
/* 451 */       this.y = min;
/*     */     } 
/*     */     
/* 454 */     if (this.z > max) {
/* 455 */       this.z = max;
/* 456 */     } else if (this.z < min) {
/* 457 */       this.z = min;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(int min) {
/* 467 */     if (this.x < min) {
/* 468 */       this.x = min;
/*     */     }
/* 470 */     if (this.y < min) {
/* 471 */       this.y = min;
/*     */     }
/* 473 */     if (this.z < min) {
/* 474 */       this.z = min;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(int max) {
/* 483 */     if (this.x > max) {
/* 484 */       this.x = max;
/*     */     }
/* 486 */     if (this.y > max) {
/* 487 */       this.y = max;
/*     */     }
/* 489 */     if (this.z > max) {
/* 490 */       this.z = max;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 498 */     this.x = Math.abs(this.x);
/* 499 */     this.y = Math.abs(this.y);
/* 500 */     this.z = Math.abs(this.z);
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
/* 514 */       return super.clone();
/* 515 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 517 */       throw new InternalError();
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
/*     */   public final int getX() {
/* 530 */     return this.x;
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
/* 542 */     this.x = x;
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
/* 554 */     return this.y;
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
/* 566 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getZ() {
/* 576 */     return this.z;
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
/* 588 */     this.z = z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple3i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */