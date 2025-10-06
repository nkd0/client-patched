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
/*     */ 
/*     */ public class AxisAngle4f
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = -163246355858070601L;
/*     */   public float x;
/*     */   public float y;
/*     */   public float z;
/*     */   public float angle;
/*     */   static final double EPS = 1.0E-6D;
/*     */   
/*     */   public AxisAngle4f(float x, float y, float z, float angle) {
/*  78 */     this.x = x;
/*  79 */     this.y = y;
/*  80 */     this.z = z;
/*  81 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4f(float[] a) {
/*  91 */     this.x = a[0];
/*  92 */     this.y = a[1];
/*  93 */     this.z = a[2];
/*  94 */     this.angle = a[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4f(AxisAngle4f a1) {
/* 105 */     this.x = a1.x;
/* 106 */     this.y = a1.y;
/* 107 */     this.z = a1.z;
/* 108 */     this.angle = a1.angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4f(AxisAngle4d a1) {
/* 118 */     this.x = (float)a1.x;
/* 119 */     this.y = (float)a1.y;
/* 120 */     this.z = (float)a1.z;
/* 121 */     this.angle = (float)a1.angle;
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
/*     */   public AxisAngle4f(Vector3f axis, float angle) {
/* 134 */     this.x = axis.x;
/* 135 */     this.y = axis.y;
/* 136 */     this.z = axis.z;
/* 137 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4f() {
/* 146 */     this.x = 0.0F;
/* 147 */     this.y = 0.0F;
/* 148 */     this.z = 1.0F;
/* 149 */     this.angle = 0.0F;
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
/*     */   public final void set(float x, float y, float z, float angle) {
/* 162 */     this.x = x;
/* 163 */     this.y = y;
/* 164 */     this.z = z;
/* 165 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(float[] a) {
/* 176 */     this.x = a[0];
/* 177 */     this.y = a[1];
/* 178 */     this.z = a[2];
/* 179 */     this.angle = a[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(AxisAngle4f a1) {
/* 189 */     this.x = a1.x;
/* 190 */     this.y = a1.y;
/* 191 */     this.z = a1.z;
/* 192 */     this.angle = a1.angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(AxisAngle4d a1) {
/* 202 */     this.x = (float)a1.x;
/* 203 */     this.y = (float)a1.y;
/* 204 */     this.z = (float)a1.z;
/* 205 */     this.angle = (float)a1.angle;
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
/*     */   public final void set(Vector3f axis, float angle) {
/* 218 */     this.x = axis.x;
/* 219 */     this.y = axis.y;
/* 220 */     this.z = axis.z;
/* 221 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(float[] a) {
/* 231 */     a[0] = this.x;
/* 232 */     a[1] = this.y;
/* 233 */     a[2] = this.z;
/* 234 */     a[3] = this.angle;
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
/*     */   public final void set(Quat4f q1) {
/* 247 */     double mag = (q1.x * q1.x + q1.y * q1.y + q1.z * q1.z);
/*     */     
/* 249 */     if (mag > 1.0E-6D) {
/* 250 */       mag = Math.sqrt(mag);
/* 251 */       double invMag = 1.0D / mag;
/*     */       
/* 253 */       this.x = (float)(q1.x * invMag);
/* 254 */       this.y = (float)(q1.y * invMag);
/* 255 */       this.z = (float)(q1.z * invMag);
/* 256 */       this.angle = (float)(2.0D * Math.atan2(mag, q1.w));
/*     */     } else {
/* 258 */       this.x = 0.0F;
/* 259 */       this.y = 1.0F;
/* 260 */       this.z = 0.0F;
/* 261 */       this.angle = 0.0F;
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
/*     */   public final void set(Quat4d q1) {
/* 275 */     double mag = q1.x * q1.x + q1.y * q1.y + q1.z * q1.z;
/*     */     
/* 277 */     if (mag > 1.0E-6D) {
/* 278 */       mag = Math.sqrt(mag);
/* 279 */       double invMag = 1.0D / mag;
/*     */       
/* 281 */       this.x = (float)(q1.x * invMag);
/* 282 */       this.y = (float)(q1.y * invMag);
/* 283 */       this.z = (float)(q1.z * invMag);
/* 284 */       this.angle = (float)(2.0D * Math.atan2(mag, q1.w));
/*     */     } else {
/* 286 */       this.x = 0.0F;
/* 287 */       this.y = 1.0F;
/* 288 */       this.z = 0.0F;
/* 289 */       this.angle = 0.0F;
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
/*     */   public final void set(Matrix4f m1) {
/* 303 */     Matrix3f m3f = new Matrix3f();
/*     */     
/* 305 */     m1.get(m3f);
/*     */     
/* 307 */     this.x = m3f.m21 - m3f.m12;
/* 308 */     this.y = m3f.m02 - m3f.m20;
/* 309 */     this.z = m3f.m10 - m3f.m01;
/* 310 */     double mag = (this.x * this.x + this.y * this.y + this.z * this.z);
/*     */     
/* 312 */     if (mag > 1.0E-6D) {
/* 313 */       mag = Math.sqrt(mag);
/* 314 */       double sin = 0.5D * mag;
/* 315 */       double cos = 0.5D * ((m3f.m00 + m3f.m11 + m3f.m22) - 1.0D);
/*     */       
/* 317 */       this.angle = (float)Math.atan2(sin, cos);
/* 318 */       double invMag = 1.0D / mag;
/* 319 */       this.x = (float)(this.x * invMag);
/* 320 */       this.y = (float)(this.y * invMag);
/* 321 */       this.z = (float)(this.z * invMag);
/*     */     } else {
/* 323 */       this.x = 0.0F;
/* 324 */       this.y = 1.0F;
/* 325 */       this.z = 0.0F;
/* 326 */       this.angle = 0.0F;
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
/*     */   public final void set(Matrix4d m1) {
/* 342 */     Matrix3d m3d = new Matrix3d();
/*     */     
/* 344 */     m1.get(m3d);
/*     */ 
/*     */     
/* 347 */     this.x = (float)(m3d.m21 - m3d.m12);
/* 348 */     this.y = (float)(m3d.m02 - m3d.m20);
/* 349 */     this.z = (float)(m3d.m10 - m3d.m01);
/* 350 */     double mag = (this.x * this.x + this.y * this.y + this.z * this.z);
/*     */     
/* 352 */     if (mag > 1.0E-6D) {
/* 353 */       mag = Math.sqrt(mag);
/* 354 */       double sin = 0.5D * mag;
/* 355 */       double cos = 0.5D * (m3d.m00 + m3d.m11 + m3d.m22 - 1.0D);
/* 356 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 358 */       double invMag = 1.0D / mag;
/* 359 */       this.x = (float)(this.x * invMag);
/* 360 */       this.y = (float)(this.y * invMag);
/* 361 */       this.z = (float)(this.z * invMag);
/*     */     } else {
/* 363 */       this.x = 0.0F;
/* 364 */       this.y = 1.0F;
/* 365 */       this.z = 0.0F;
/* 366 */       this.angle = 0.0F;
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
/*     */   public final void set(Matrix3f m1) {
/* 381 */     this.x = m1.m21 - m1.m12;
/* 382 */     this.y = m1.m02 - m1.m20;
/* 383 */     this.z = m1.m10 - m1.m01;
/* 384 */     double mag = (this.x * this.x + this.y * this.y + this.z * this.z);
/* 385 */     if (mag > 1.0E-6D) {
/* 386 */       mag = Math.sqrt(mag);
/* 387 */       double sin = 0.5D * mag;
/* 388 */       double cos = 0.5D * ((m1.m00 + m1.m11 + m1.m22) - 1.0D);
/*     */       
/* 390 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 392 */       double invMag = 1.0D / mag;
/* 393 */       this.x = (float)(this.x * invMag);
/* 394 */       this.y = (float)(this.y * invMag);
/* 395 */       this.z = (float)(this.z * invMag);
/*     */     } else {
/* 397 */       this.x = 0.0F;
/* 398 */       this.y = 1.0F;
/* 399 */       this.z = 0.0F;
/* 400 */       this.angle = 0.0F;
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
/*     */   public final void set(Matrix3d m1) {
/* 416 */     this.x = (float)(m1.m21 - m1.m12);
/* 417 */     this.y = (float)(m1.m02 - m1.m20);
/* 418 */     this.z = (float)(m1.m10 - m1.m01);
/* 419 */     double mag = (this.x * this.x + this.y * this.y + this.z * this.z);
/*     */     
/* 421 */     if (mag > 1.0E-6D) {
/* 422 */       mag = Math.sqrt(mag);
/* 423 */       double sin = 0.5D * mag;
/* 424 */       double cos = 0.5D * (m1.m00 + m1.m11 + m1.m22 - 1.0D);
/*     */       
/* 426 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 428 */       double invMag = 1.0D / mag;
/* 429 */       this.x = (float)(this.x * invMag);
/* 430 */       this.y = (float)(this.y * invMag);
/* 431 */       this.z = (float)(this.z * invMag);
/*     */     } else {
/* 433 */       this.x = 0.0F;
/* 434 */       this.y = 1.0F;
/* 435 */       this.z = 0.0F;
/* 436 */       this.angle = 0.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 447 */     return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.angle + ")";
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
/*     */   public boolean equals(AxisAngle4f a1) {
/*     */     try {
/* 460 */       return (this.x == a1.x && this.y == a1.y && this.z == a1.z && this.angle == a1.angle);
/*     */     } catch (NullPointerException e2) {
/*     */       
/* 463 */       return false;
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
/*     */   public boolean equals(Object o1) {
/*     */     
/* 477 */     try { AxisAngle4f a2 = (AxisAngle4f)o1;
/* 478 */       return (this.x == a2.x && this.y == a2.y && this.z == a2.z && this.angle == a2.angle); }
/*     */     catch (NullPointerException e2)
/*     */     
/* 481 */     { return false; }
/* 482 */     catch (ClassCastException e1) { return false; }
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
/*     */   public boolean epsilonEquals(AxisAngle4f a1, float epsilon) {
/* 499 */     float diff = this.x - a1.x;
/* 500 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 502 */     diff = this.y - a1.y;
/* 503 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 505 */     diff = this.z - a1.z;
/* 506 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 508 */     diff = this.angle - a1.angle;
/* 509 */     if (((diff < 0.0F) ? -diff : diff) > epsilon) return false;
/*     */     
/* 511 */     return true;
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
/* 525 */     long bits = 1L;
/* 526 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.x);
/* 527 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.y);
/* 528 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.z);
/* 529 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.angle);
/* 530 */     return (int)(bits ^ bits >> 32L);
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
/* 544 */       return super.clone();
/* 545 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 547 */       throw new InternalError();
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
/*     */   public final float getAngle() {
/* 561 */     return this.angle;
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
/*     */   public final void setAngle(float angle) {
/* 574 */     this.angle = angle;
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
/* 586 */     return this.x;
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
/* 598 */     this.x = x;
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
/* 610 */     return this.y;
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
/* 622 */     this.y = y;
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
/*     */   public final float getZ() {
/* 634 */     return this.z;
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
/* 646 */     this.z = z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\AxisAngle4f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */