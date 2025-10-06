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
/*     */ public abstract class Tuple2i
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = -3555701650170169638L;
/*     */   public int x;
/*     */   public int y;
/*     */   
/*     */   public Tuple2i(int x, int y) {
/*  64 */     this.x = x;
/*  65 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple2i(int[] t) {
/*  74 */     this.x = t[0];
/*  75 */     this.y = t[1];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple2i(Tuple2i t1) {
/*  85 */     this.x = t1.x;
/*  86 */     this.y = t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Tuple2i() {
/*  94 */     this.x = 0;
/*  95 */     this.y = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(int x, int y) {
/* 106 */     this.x = x;
/* 107 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(int[] t) {
/* 117 */     this.x = t[0];
/* 118 */     this.y = t[1];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple2i t1) {
/* 127 */     this.x = t1.x;
/* 128 */     this.y = t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(int[] t) {
/* 137 */     t[0] = this.x;
/* 138 */     t[1] = this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(Tuple2i t) {
/* 147 */     t.x = this.x;
/* 148 */     t.y = this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple2i t1, Tuple2i t2) {
/* 158 */     t1.x += t2.x;
/* 159 */     t1.y += t2.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void add(Tuple2i t1) {
/* 168 */     this.x += t1.x;
/* 169 */     this.y += t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple2i t1, Tuple2i t2) {
/* 180 */     t1.x -= t2.x;
/* 181 */     t1.y -= t2.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sub(Tuple2i t1) {
/* 191 */     this.x -= t1.x;
/* 192 */     this.y -= t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate(Tuple2i t1) {
/* 201 */     this.x = -t1.x;
/* 202 */     this.y = -t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 210 */     this.x = -this.x;
/* 211 */     this.y = -this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s, Tuple2i t1) {
/* 222 */     this.x = s * t1.x;
/* 223 */     this.y = s * t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scale(int s) {
/* 233 */     this.x *= s;
/* 234 */     this.y *= s;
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
/*     */   public final void scaleAdd(int s, Tuple2i t1, Tuple2i t2) {
/* 246 */     this.x = s * t1.x + t2.x;
/* 247 */     this.y = s * t1.y + t2.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scaleAdd(int s, Tuple2i t1) {
/* 258 */     this.x = s * this.x + t1.x;
/* 259 */     this.y = s * this.y + t1.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 269 */     return "(" + this.x + ", " + this.y + ")";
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
/* 281 */       Tuple2i t2 = (Tuple2i)t1;
/* 282 */       return (this.x == t2.x && this.y == t2.y);
/*     */     }
/* 284 */     catch (NullPointerException e2) {
/* 285 */       return false;
/*     */     }
/* 287 */     catch (ClassCastException e1) {
/* 288 */       return false;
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
/* 302 */     long bits = 1L;
/* 303 */     bits = 31L * bits + this.x;
/* 304 */     bits = 31L * bits + this.y;
/* 305 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public final void clamp(int min, int max, Tuple2i t) {
/* 317 */     if (t.x > max) {
/* 318 */       this.x = max;
/* 319 */     } else if (t.x < min) {
/* 320 */       this.x = min;
/*     */     } else {
/* 322 */       this.x = t.x;
/*     */     } 
/*     */     
/* 325 */     if (t.y > max) {
/* 326 */       this.y = max;
/* 327 */     } else if (t.y < min) {
/* 328 */       this.y = min;
/*     */     } else {
/* 330 */       this.y = t.y;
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
/*     */   public final void clampMin(int min, Tuple2i t) {
/* 342 */     if (t.x < min) {
/* 343 */       this.x = min;
/*     */     } else {
/* 345 */       this.x = t.x;
/*     */     } 
/*     */     
/* 348 */     if (t.y < min) {
/* 349 */       this.y = min;
/*     */     } else {
/* 351 */       this.y = t.y;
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
/*     */   public final void clampMax(int max, Tuple2i t) {
/* 363 */     if (t.x > max) {
/* 364 */       this.x = max;
/*     */     } else {
/* 366 */       this.x = t.x;
/*     */     } 
/*     */     
/* 369 */     if (t.y > max) {
/* 370 */       this.y = max;
/*     */     } else {
/* 372 */       this.y = t.y;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute(Tuple2i t) {
/* 383 */     this.x = Math.abs(t.x);
/* 384 */     this.y = Math.abs(t.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clamp(int min, int max) {
/* 394 */     if (this.x > max) {
/* 395 */       this.x = max;
/* 396 */     } else if (this.x < min) {
/* 397 */       this.x = min;
/*     */     } 
/*     */     
/* 400 */     if (this.y > max) {
/* 401 */       this.y = max;
/* 402 */     } else if (this.y < min) {
/* 403 */       this.y = min;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMin(int min) {
/* 413 */     if (this.x < min) {
/* 414 */       this.x = min;
/*     */     }
/* 416 */     if (this.y < min) {
/* 417 */       this.y = min;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clampMax(int max) {
/* 426 */     if (this.x > max) {
/* 427 */       this.x = max;
/*     */     }
/* 429 */     if (this.y > max) {
/* 430 */       this.y = max;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void absolute() {
/* 438 */     this.x = Math.abs(this.x);
/* 439 */     this.y = Math.abs(this.y);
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
/*     */   public Object clone() {
/*     */     try {
/* 452 */       return super.clone();
/* 453 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 455 */       throw new InternalError();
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
/* 468 */     return this.x;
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
/* 480 */     this.x = x;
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
/* 492 */     return this.y;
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
/* 504 */     this.y = y;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Tuple2i.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */