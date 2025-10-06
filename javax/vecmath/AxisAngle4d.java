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
/*     */ 
/*     */ public class AxisAngle4d
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   static final long serialVersionUID = 3644296204459140589L;
/*     */   public double x;
/*     */   public double y;
/*     */   public double z;
/*     */   public double angle;
/*     */   static final double EPS = 1.0E-12D;
/*     */   
/*     */   public AxisAngle4d(double x, double y, double z, double angle) {
/*  79 */     this.x = x;
/*  80 */     this.y = y;
/*  81 */     this.z = z;
/*  82 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4d(double[] a) {
/*  93 */     this.x = a[0];
/*  94 */     this.y = a[1];
/*  95 */     this.z = a[2];
/*  96 */     this.angle = a[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4d(AxisAngle4d a1) {
/* 104 */     this.x = a1.x;
/* 105 */     this.y = a1.y;
/* 106 */     this.z = a1.z;
/* 107 */     this.angle = a1.angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisAngle4d(AxisAngle4f a1) {
/* 118 */     this.x = a1.x;
/* 119 */     this.y = a1.y;
/* 120 */     this.z = a1.z;
/* 121 */     this.angle = a1.angle;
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
/*     */   public AxisAngle4d(Vector3d axis, double angle) {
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
/*     */   public AxisAngle4d() {
/* 146 */     this.x = 0.0D;
/* 147 */     this.y = 0.0D;
/* 148 */     this.z = 1.0D;
/* 149 */     this.angle = 0.0D;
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
/*     */   public final void set(double x, double y, double z, double angle) {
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
/*     */   public final void set(double[] a) {
/* 175 */     this.x = a[0];
/* 176 */     this.y = a[1];
/* 177 */     this.z = a[2];
/* 178 */     this.angle = a[3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(AxisAngle4d a1) {
/* 188 */     this.x = a1.x;
/* 189 */     this.y = a1.y;
/* 190 */     this.z = a1.z;
/* 191 */     this.angle = a1.angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(AxisAngle4f a1) {
/* 201 */     this.x = a1.x;
/* 202 */     this.y = a1.y;
/* 203 */     this.z = a1.z;
/* 204 */     this.angle = a1.angle;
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
/*     */   public final void set(Vector3d axis, double angle) {
/* 217 */     this.x = axis.x;
/* 218 */     this.y = axis.y;
/* 219 */     this.z = axis.z;
/* 220 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void get(double[] a) {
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
/*     */   
/*     */   public final void set(Matrix4f m1) {
/* 248 */     Matrix3d m3d = new Matrix3d();
/*     */     
/* 250 */     m1.get(m3d);
/*     */     
/* 252 */     this.x = (float)(m3d.m21 - m3d.m12);
/* 253 */     this.y = (float)(m3d.m02 - m3d.m20);
/* 254 */     this.z = (float)(m3d.m10 - m3d.m01);
/* 255 */     double mag = this.x * this.x + this.y * this.y + this.z * this.z;
/*     */     
/* 257 */     if (mag > 1.0E-12D) {
/* 258 */       mag = Math.sqrt(mag);
/* 259 */       double sin = 0.5D * mag;
/* 260 */       double cos = 0.5D * (m3d.m00 + m3d.m11 + m3d.m22 - 1.0D);
/*     */       
/* 262 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 264 */       double invMag = 1.0D / mag;
/* 265 */       this.x *= invMag;
/* 266 */       this.y *= invMag;
/* 267 */       this.z *= invMag;
/*     */     } else {
/* 269 */       this.x = 0.0D;
/* 270 */       this.y = 1.0D;
/* 271 */       this.z = 0.0D;
/* 272 */       this.angle = 0.0D;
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
/*     */   public final void set(Matrix4d m1) {
/* 287 */     Matrix3d m3d = new Matrix3d();
/*     */     
/* 289 */     m1.get(m3d);
/*     */     
/* 291 */     this.x = (float)(m3d.m21 - m3d.m12);
/* 292 */     this.y = (float)(m3d.m02 - m3d.m20);
/* 293 */     this.z = (float)(m3d.m10 - m3d.m01);
/*     */     
/* 295 */     double mag = this.x * this.x + this.y * this.y + this.z * this.z;
/*     */     
/* 297 */     if (mag > 1.0E-12D) {
/* 298 */       mag = Math.sqrt(mag);
/*     */       
/* 300 */       double sin = 0.5D * mag;
/* 301 */       double cos = 0.5D * (m3d.m00 + m3d.m11 + m3d.m22 - 1.0D);
/* 302 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 304 */       double invMag = 1.0D / mag;
/* 305 */       this.x *= invMag;
/* 306 */       this.y *= invMag;
/* 307 */       this.z *= invMag;
/*     */     } else {
/* 309 */       this.x = 0.0D;
/* 310 */       this.y = 1.0D;
/* 311 */       this.z = 0.0D;
/* 312 */       this.angle = 0.0D;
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
/*     */   public final void set(Matrix3f m1) {
/* 326 */     this.x = (m1.m21 - m1.m12);
/* 327 */     this.y = (m1.m02 - m1.m20);
/* 328 */     this.z = (m1.m10 - m1.m01);
/* 329 */     double mag = this.x * this.x + this.y * this.y + this.z * this.z;
/*     */     
/* 331 */     if (mag > 1.0E-12D) {
/* 332 */       mag = Math.sqrt(mag);
/*     */       
/* 334 */       double sin = 0.5D * mag;
/* 335 */       double cos = 0.5D * ((m1.m00 + m1.m11 + m1.m22) - 1.0D);
/* 336 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 338 */       double invMag = 1.0D / mag;
/* 339 */       this.x *= invMag;
/* 340 */       this.y *= invMag;
/* 341 */       this.z *= invMag;
/*     */     } else {
/* 343 */       this.x = 0.0D;
/* 344 */       this.y = 1.0D;
/* 345 */       this.z = 0.0D;
/* 346 */       this.angle = 0.0D;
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
/*     */   public final void set(Matrix3d m1) {
/* 360 */     this.x = (float)(m1.m21 - m1.m12);
/* 361 */     this.y = (float)(m1.m02 - m1.m20);
/* 362 */     this.z = (float)(m1.m10 - m1.m01);
/*     */     
/* 364 */     double mag = this.x * this.x + this.y * this.y + this.z * this.z;
/*     */     
/* 366 */     if (mag > 1.0E-12D) {
/* 367 */       mag = Math.sqrt(mag);
/*     */       
/* 369 */       double sin = 0.5D * mag;
/* 370 */       double cos = 0.5D * (m1.m00 + m1.m11 + m1.m22 - 1.0D);
/*     */       
/* 372 */       this.angle = (float)Math.atan2(sin, cos);
/*     */       
/* 374 */       double invMag = 1.0D / mag;
/* 375 */       this.x *= invMag;
/* 376 */       this.y *= invMag;
/* 377 */       this.z *= invMag;
/*     */     } else {
/* 379 */       this.x = 0.0D;
/* 380 */       this.y = 1.0D;
/* 381 */       this.z = 0.0D;
/* 382 */       this.angle = 0.0D;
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
/*     */   public final void set(Quat4f q1) {
/* 398 */     double mag = (q1.x * q1.x + q1.y * q1.y + q1.z * q1.z);
/*     */     
/* 400 */     if (mag > 1.0E-12D) {
/* 401 */       mag = Math.sqrt(mag);
/* 402 */       double invMag = 1.0D / mag;
/*     */       
/* 404 */       this.x = q1.x * invMag;
/* 405 */       this.y = q1.y * invMag;
/* 406 */       this.z = q1.z * invMag;
/* 407 */       this.angle = 2.0D * Math.atan2(mag, q1.w);
/*     */     } else {
/* 409 */       this.x = 0.0D;
/* 410 */       this.y = 1.0D;
/* 411 */       this.z = 0.0D;
/* 412 */       this.angle = 0.0D;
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
/* 426 */     double mag = q1.x * q1.x + q1.y * q1.y + q1.z * q1.z;
/*     */     
/* 428 */     if (mag > 1.0E-12D) {
/* 429 */       mag = Math.sqrt(mag);
/* 430 */       double invMag = 1.0D / mag;
/*     */       
/* 432 */       this.x = q1.x * invMag;
/* 433 */       this.y = q1.y * invMag;
/* 434 */       this.z = q1.z * invMag;
/* 435 */       this.angle = 2.0D * Math.atan2(mag, q1.w);
/*     */     } else {
/* 437 */       this.x = 0.0D;
/* 438 */       this.y = 1.0D;
/* 439 */       this.z = 0.0D;
/* 440 */       this.angle = 0.0D;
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
/* 451 */     return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.angle + ")";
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
/*     */   public boolean equals(AxisAngle4d a1) {
/*     */     try {
/* 464 */       return (this.x == a1.x && this.y == a1.y && this.z == a1.z && this.angle == a1.angle);
/*     */     } catch (NullPointerException e2) {
/*     */       
/* 467 */       return false;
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
/*     */   public boolean equals(Object o1) {
/*     */     
/* 480 */     try { AxisAngle4d a2 = (AxisAngle4d)o1;
/* 481 */       return (this.x == a2.x && this.y == a2.y && this.z == a2.z && this.angle == a2.angle); }
/*     */     catch (NullPointerException e2)
/*     */     
/* 484 */     { return false; }
/* 485 */     catch (ClassCastException e1) { return false; }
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
/*     */   public boolean epsilonEquals(AxisAngle4d a1, double epsilon) {
/* 503 */     double diff = this.x - a1.x;
/* 504 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 506 */     diff = this.y - a1.y;
/* 507 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 509 */     diff = this.z - a1.z;
/* 510 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 512 */     diff = this.angle - a1.angle;
/* 513 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*     */     
/* 515 */     return true;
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
/* 528 */     long bits = 1L;
/* 529 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.x);
/* 530 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.y);
/* 531 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.z);
/* 532 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.angle);
/* 533 */     return (int)(bits ^ bits >> 32L);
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
/* 547 */       return super.clone();
/* 548 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 550 */       throw new InternalError();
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
/*     */   public final double getAngle() {
/* 564 */     return this.angle;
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
/*     */   public final void setAngle(double angle) {
/* 577 */     this.angle = angle;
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
/*     */   public double getX() {
/* 589 */     return this.x;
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
/* 601 */     this.x = x;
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
/* 613 */     return this.y;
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
/* 625 */     this.y = y;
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
/*     */   public double getZ() {
/* 637 */     return this.z;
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
/* 649 */     this.z = z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\AxisAngle4d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */