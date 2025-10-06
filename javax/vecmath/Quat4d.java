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
/*     */ public class Quat4d
/*     */   extends Tuple4d
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 7577479888820201099L;
/*     */   static final double EPS = 1.0E-12D;
/*     */   static final double EPS2 = 1.0E-30D;
/*     */   static final double PIO2 = 1.57079632679D;
/*     */   
/*     */   public Quat4d(double x, double y, double z, double w) {
/*  59 */     double mag = 1.0D / Math.sqrt(x * x + y * y + z * z + w * w);
/*  60 */     this.x = x * mag;
/*  61 */     this.y = y * mag;
/*  62 */     this.z = z * mag;
/*  63 */     this.w = w * mag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4d(double[] q) {
/*  74 */     double mag = 1.0D / Math.sqrt(q[0] * q[0] + q[1] * q[1] + q[2] * q[2] + q[3] * q[3]);
/*  75 */     this.x = q[0] * mag;
/*  76 */     this.y = q[1] * mag;
/*  77 */     this.z = q[2] * mag;
/*  78 */     this.w = q[3] * mag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4d(Quat4d q1) {
/*  88 */     super(q1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4d(Quat4f q1) {
/*  97 */     super(q1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4d(Tuple4f t1) {
/* 108 */     double mag = 1.0D / Math.sqrt((t1.x * t1.x + t1.y * t1.y + t1.z * t1.z + t1.w * t1.w));
/* 109 */     this.x = t1.x * mag;
/* 110 */     this.y = t1.y * mag;
/* 111 */     this.z = t1.z * mag;
/* 112 */     this.w = t1.w * mag;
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
/*     */   public Quat4d(Tuple4d t1) {
/* 124 */     double mag = 1.0D / Math.sqrt(t1.x * t1.x + t1.y * t1.y + t1.z * t1.z + t1.w * t1.w);
/* 125 */     this.x = t1.x * mag;
/* 126 */     this.y = t1.y * mag;
/* 127 */     this.z = t1.z * mag;
/* 128 */     this.w = t1.w * mag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4d() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void conjugate(Quat4d q1) {
/* 147 */     this.x = -q1.x;
/* 148 */     this.y = -q1.y;
/* 149 */     this.z = -q1.z;
/* 150 */     this.w = q1.w;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void conjugate() {
/* 160 */     this.x = -this.x;
/* 161 */     this.y = -this.y;
/* 162 */     this.z = -this.z;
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
/*     */   public final void mul(Quat4d q1, Quat4d q2) {
/* 175 */     if (this != q1 && this != q2) {
/* 176 */       this.w = q1.w * q2.w - q1.x * q2.x - q1.y * q2.y - q1.z * q2.z;
/* 177 */       this.x = q1.w * q2.x + q2.w * q1.x + q1.y * q2.z - q1.z * q2.y;
/* 178 */       this.y = q1.w * q2.y + q2.w * q1.y - q1.x * q2.z + q1.z * q2.x;
/* 179 */       this.z = q1.w * q2.z + q2.w * q1.z + q1.x * q2.y - q1.y * q2.x;
/*     */     }
/*     */     else {
/*     */       
/* 183 */       double w = q1.w * q2.w - q1.x * q2.x - q1.y * q2.y - q1.z * q2.z;
/* 184 */       double x = q1.w * q2.x + q2.w * q1.x + q1.y * q2.z - q1.z * q2.y;
/* 185 */       double y = q1.w * q2.y + q2.w * q1.y - q1.x * q2.z + q1.z * q2.x;
/* 186 */       this.z = q1.w * q2.z + q2.w * q1.z + q1.x * q2.y - q1.y * q2.x;
/* 187 */       this.w = w;
/* 188 */       this.x = x;
/* 189 */       this.y = y;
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
/*     */   public final void mul(Quat4d q1) {
/* 203 */     double w = this.w * q1.w - this.x * q1.x - this.y * q1.y - this.z * q1.z;
/* 204 */     double x = this.w * q1.x + q1.w * this.x + this.y * q1.z - this.z * q1.y;
/* 205 */     double y = this.w * q1.y + q1.w * this.y - this.x * q1.z + this.z * q1.x;
/* 206 */     this.z = this.w * q1.z + q1.w * this.z + this.x * q1.y - this.y * q1.x;
/* 207 */     this.w = w;
/* 208 */     this.x = x;
/* 209 */     this.y = y;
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
/*     */   public final void mulInverse(Quat4d q1, Quat4d q2) {
/* 222 */     Quat4d tempQuat = new Quat4d(q2);
/*     */     
/* 224 */     tempQuat.inverse();
/* 225 */     mul(q1, tempQuat);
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
/*     */   public final void mulInverse(Quat4d q1) {
/* 238 */     Quat4d tempQuat = new Quat4d(q1);
/*     */     
/* 240 */     tempQuat.inverse();
/* 241 */     mul(tempQuat);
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
/*     */   public final void inverse(Quat4d q1) {
/* 253 */     double norm = 1.0D / (q1.w * q1.w + q1.x * q1.x + q1.y * q1.y + q1.z * q1.z);
/* 254 */     this.w = norm * q1.w;
/* 255 */     this.x = -norm * q1.x;
/* 256 */     this.y = -norm * q1.y;
/* 257 */     this.z = -norm * q1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void inverse() {
/* 268 */     double norm = 1.0D / (this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z);
/* 269 */     this.w *= norm;
/* 270 */     this.x *= -norm;
/* 271 */     this.y *= -norm;
/* 272 */     this.z *= -norm;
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
/*     */   public final void normalize(Quat4d q1) {
/* 285 */     double norm = q1.x * q1.x + q1.y * q1.y + q1.z * q1.z + q1.w * q1.w;
/*     */     
/* 287 */     if (norm > 0.0D) {
/* 288 */       norm = 1.0D / Math.sqrt(norm);
/* 289 */       this.x = norm * q1.x;
/* 290 */       this.y = norm * q1.y;
/* 291 */       this.z = norm * q1.z;
/* 292 */       this.w = norm * q1.w;
/*     */     } else {
/* 294 */       this.x = 0.0D;
/* 295 */       this.y = 0.0D;
/* 296 */       this.z = 0.0D;
/* 297 */       this.w = 0.0D;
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
/*     */   public final void normalize() {
/* 309 */     double norm = this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
/*     */     
/* 311 */     if (norm > 0.0D) {
/* 312 */       norm = 1.0D / Math.sqrt(norm);
/* 313 */       this.x *= norm;
/* 314 */       this.y *= norm;
/* 315 */       this.z *= norm;
/* 316 */       this.w *= norm;
/*     */     } else {
/* 318 */       this.x = 0.0D;
/* 319 */       this.y = 0.0D;
/* 320 */       this.z = 0.0D;
/* 321 */       this.w = 0.0D;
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
/*     */   public final void set(Matrix4f m1) {
/* 333 */     double ww = 0.25D * (m1.m00 + m1.m11 + m1.m22 + m1.m33);
/*     */     
/* 335 */     if (ww >= 0.0D) {
/* 336 */       if (ww >= 1.0E-30D) {
/* 337 */         this.w = Math.sqrt(ww);
/* 338 */         ww = 0.25D / this.w;
/* 339 */         this.x = (m1.m21 - m1.m12) * ww;
/* 340 */         this.y = (m1.m02 - m1.m20) * ww;
/* 341 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 345 */       this.w = 0.0D;
/* 346 */       this.x = 0.0D;
/* 347 */       this.y = 0.0D;
/* 348 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 352 */     this.w = 0.0D;
/* 353 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 354 */     if (ww >= 0.0D) {
/* 355 */       if (ww >= 1.0E-30D) {
/* 356 */         this.x = Math.sqrt(ww);
/* 357 */         ww = 1.0D / 2.0D * this.x;
/* 358 */         this.y = m1.m10 * ww;
/* 359 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 363 */       this.x = 0.0D;
/* 364 */       this.y = 0.0D;
/* 365 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 369 */     this.x = 0.0D;
/* 370 */     ww = 0.5D * (1.0D - m1.m22);
/* 371 */     if (ww >= 1.0E-30D) {
/* 372 */       this.y = Math.sqrt(ww);
/* 373 */       this.z = m1.m21 / 2.0D * this.y;
/*     */       
/*     */       return;
/*     */     } 
/* 377 */     this.y = 0.0D;
/* 378 */     this.z = 1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Matrix4d m1) {
/* 389 */     double ww = 0.25D * (m1.m00 + m1.m11 + m1.m22 + m1.m33);
/*     */     
/* 391 */     if (ww >= 0.0D) {
/* 392 */       if (ww >= 1.0E-30D) {
/* 393 */         this.w = Math.sqrt(ww);
/* 394 */         ww = 0.25D / this.w;
/* 395 */         this.x = (m1.m21 - m1.m12) * ww;
/* 396 */         this.y = (m1.m02 - m1.m20) * ww;
/* 397 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 401 */       this.w = 0.0D;
/* 402 */       this.x = 0.0D;
/* 403 */       this.y = 0.0D;
/* 404 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 408 */     this.w = 0.0D;
/* 409 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 410 */     if (ww >= 0.0D) {
/* 411 */       if (ww >= 1.0E-30D) {
/* 412 */         this.x = Math.sqrt(ww);
/* 413 */         ww = 0.5D / this.x;
/* 414 */         this.y = m1.m10 * ww;
/* 415 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 419 */       this.x = 0.0D;
/* 420 */       this.y = 0.0D;
/* 421 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 425 */     this.x = 0.0D;
/* 426 */     ww = 0.5D * (1.0D - m1.m22);
/* 427 */     if (ww >= 1.0E-30D) {
/* 428 */       this.y = Math.sqrt(ww);
/* 429 */       this.z = m1.m21 / 2.0D * this.y;
/*     */       
/*     */       return;
/*     */     } 
/* 433 */     this.y = 0.0D;
/* 434 */     this.z = 1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Matrix3f m1) {
/* 445 */     double ww = 0.25D * ((m1.m00 + m1.m11 + m1.m22) + 1.0D);
/*     */     
/* 447 */     if (ww >= 0.0D) {
/* 448 */       if (ww >= 1.0E-30D) {
/* 449 */         this.w = Math.sqrt(ww);
/* 450 */         ww = 0.25D / this.w;
/* 451 */         this.x = (m1.m21 - m1.m12) * ww;
/* 452 */         this.y = (m1.m02 - m1.m20) * ww;
/* 453 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 457 */       this.w = 0.0D;
/* 458 */       this.x = 0.0D;
/* 459 */       this.y = 0.0D;
/* 460 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 464 */     this.w = 0.0D;
/* 465 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 466 */     if (ww >= 0.0D) {
/* 467 */       if (ww >= 1.0E-30D) {
/* 468 */         this.x = Math.sqrt(ww);
/* 469 */         ww = 0.5D / this.x;
/* 470 */         this.y = m1.m10 * ww;
/* 471 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 475 */       this.x = 0.0D;
/* 476 */       this.y = 0.0D;
/* 477 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 481 */     this.x = 0.0D;
/* 482 */     ww = 0.5D * (1.0D - m1.m22);
/* 483 */     if (ww >= 1.0E-30D) {
/* 484 */       this.y = Math.sqrt(ww);
/* 485 */       this.z = m1.m21 / 2.0D * this.y;
/*     */     } 
/*     */     
/* 488 */     this.y = 0.0D;
/* 489 */     this.z = 1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Matrix3d m1) {
/* 500 */     double ww = 0.25D * (m1.m00 + m1.m11 + m1.m22 + 1.0D);
/*     */     
/* 502 */     if (ww >= 0.0D) {
/* 503 */       if (ww >= 1.0E-30D) {
/* 504 */         this.w = Math.sqrt(ww);
/* 505 */         ww = 0.25D / this.w;
/* 506 */         this.x = (m1.m21 - m1.m12) * ww;
/* 507 */         this.y = (m1.m02 - m1.m20) * ww;
/* 508 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 512 */       this.w = 0.0D;
/* 513 */       this.x = 0.0D;
/* 514 */       this.y = 0.0D;
/* 515 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 519 */     this.w = 0.0D;
/* 520 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 521 */     if (ww >= 0.0D) {
/* 522 */       if (ww >= 1.0E-30D) {
/* 523 */         this.x = Math.sqrt(ww);
/* 524 */         ww = 0.5D / this.x;
/* 525 */         this.y = m1.m10 * ww;
/* 526 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 530 */       this.x = 0.0D;
/* 531 */       this.y = 0.0D;
/* 532 */       this.z = 1.0D;
/*     */       
/*     */       return;
/*     */     } 
/* 536 */     this.x = 0.0D;
/* 537 */     ww = 0.5D * (1.0D - m1.m22);
/* 538 */     if (ww >= 1.0E-30D) {
/* 539 */       this.y = Math.sqrt(ww);
/* 540 */       this.z = m1.m21 / 2.0D * this.y;
/*     */       
/*     */       return;
/*     */     } 
/* 544 */     this.y = 0.0D;
/* 545 */     this.z = 1.0D;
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
/*     */   public final void set(AxisAngle4f a) {
/* 559 */     double amag = Math.sqrt((a.x * a.x + a.y * a.y + a.z * a.z));
/* 560 */     if (amag < 1.0E-12D) {
/* 561 */       this.w = 0.0D;
/* 562 */       this.x = 0.0D;
/* 563 */       this.y = 0.0D;
/* 564 */       this.z = 0.0D;
/*     */     } else {
/* 566 */       double mag = Math.sin(a.angle / 2.0D);
/* 567 */       amag = 1.0D / amag;
/* 568 */       this.w = Math.cos(a.angle / 2.0D);
/* 569 */       this.x = a.x * amag * mag;
/* 570 */       this.y = a.y * amag * mag;
/* 571 */       this.z = a.z * amag * mag;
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
/*     */   public final void set(AxisAngle4d a) {
/* 586 */     double amag = Math.sqrt(a.x * a.x + a.y * a.y + a.z * a.z);
/* 587 */     if (amag < 1.0E-12D) {
/* 588 */       this.w = 0.0D;
/* 589 */       this.x = 0.0D;
/* 590 */       this.y = 0.0D;
/* 591 */       this.z = 0.0D;
/*     */     } else {
/* 593 */       amag = 1.0D / amag;
/* 594 */       double mag = Math.sin(a.angle / 2.0D);
/* 595 */       this.w = Math.cos(a.angle / 2.0D);
/* 596 */       this.x = a.x * amag * mag;
/* 597 */       this.y = a.y * amag * mag;
/* 598 */       this.z = a.z * amag * mag;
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
/*     */ 
/*     */   
/*     */   public final void interpolate(Quat4d q1, double alpha) {
/* 619 */     double s1, s2, dot = this.x * q1.x + this.y * q1.y + this.z * q1.z + this.w * q1.w;
/*     */     
/* 621 */     if (dot < 0.0D) {
/*     */       
/* 623 */       q1.x = -q1.x; q1.y = -q1.y; q1.z = -q1.z; q1.w = -q1.w;
/* 624 */       dot = -dot;
/*     */     } 
/*     */     
/* 627 */     if (1.0D - dot > 1.0E-12D) {
/* 628 */       double om = Math.acos(dot);
/* 629 */       double sinom = Math.sin(om);
/* 630 */       s1 = Math.sin((1.0D - alpha) * om) / sinom;
/* 631 */       s2 = Math.sin(alpha * om) / sinom;
/*     */     } else {
/* 633 */       s1 = 1.0D - alpha;
/* 634 */       s2 = alpha;
/*     */     } 
/*     */     
/* 637 */     this.w = s1 * this.w + s2 * q1.w;
/* 638 */     this.x = s1 * this.x + s2 * q1.x;
/* 639 */     this.y = s1 * this.y + s2 * q1.y;
/* 640 */     this.z = s1 * this.z + s2 * q1.z;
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
/*     */   public final void interpolate(Quat4d q1, Quat4d q2, double alpha) {
/* 659 */     double s1, s2, dot = q2.x * q1.x + q2.y * q1.y + q2.z * q1.z + q2.w * q1.w;
/*     */     
/* 661 */     if (dot < 0.0D) {
/*     */       
/* 663 */       q1.x = -q1.x; q1.y = -q1.y; q1.z = -q1.z; q1.w = -q1.w;
/* 664 */       dot = -dot;
/*     */     } 
/*     */     
/* 667 */     if (1.0D - dot > 1.0E-12D) {
/* 668 */       double om = Math.acos(dot);
/* 669 */       double sinom = Math.sin(om);
/* 670 */       s1 = Math.sin((1.0D - alpha) * om) / sinom;
/* 671 */       s2 = Math.sin(alpha * om) / sinom;
/*     */     } else {
/* 673 */       s1 = 1.0D - alpha;
/* 674 */       s2 = alpha;
/*     */     } 
/* 676 */     this.w = s1 * q1.w + s2 * q2.w;
/* 677 */     this.x = s1 * q1.x + s2 * q2.x;
/* 678 */     this.y = s1 * q1.y + s2 * q2.y;
/* 679 */     this.z = s1 * q1.z + s2 * q2.z;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Quat4d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */