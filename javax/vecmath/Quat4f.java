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
/*     */ public class Quat4f
/*     */   extends Tuple4f
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 2675933778405442383L;
/*     */   static final double EPS = 1.0E-6D;
/*     */   static final double EPS2 = 1.0E-30D;
/*     */   static final double PIO2 = 1.57079632679D;
/*     */   
/*     */   public Quat4f(float x, float y, float z, float w) {
/*  60 */     float mag = (float)(1.0D / Math.sqrt((x * x + y * y + z * z + w * w)));
/*  61 */     this.x = x * mag;
/*  62 */     this.y = y * mag;
/*  63 */     this.z = z * mag;
/*  64 */     this.w = w * mag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4f(float[] q) {
/*  75 */     float mag = (float)(1.0D / Math.sqrt((q[0] * q[0] + q[1] * q[1] + q[2] * q[2] + q[3] * q[3])));
/*  76 */     this.x = q[0] * mag;
/*  77 */     this.y = q[1] * mag;
/*  78 */     this.z = q[2] * mag;
/*  79 */     this.w = q[3] * mag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4f(Quat4f q1) {
/*  90 */     super(q1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4f(Quat4d q1) {
/*  99 */     super(q1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4f(Tuple4f t1) {
/* 110 */     float mag = (float)(1.0D / Math.sqrt((t1.x * t1.x + t1.y * t1.y + t1.z * t1.z + t1.w * t1.w)));
/* 111 */     this.x = t1.x * mag;
/* 112 */     this.y = t1.y * mag;
/* 113 */     this.z = t1.z * mag;
/* 114 */     this.w = t1.w * mag;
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
/*     */   public Quat4f(Tuple4d t1) {
/* 126 */     double mag = 1.0D / Math.sqrt(t1.x * t1.x + t1.y * t1.y + t1.z * t1.z + t1.w * t1.w);
/* 127 */     this.x = (float)(t1.x * mag);
/* 128 */     this.y = (float)(t1.y * mag);
/* 129 */     this.z = (float)(t1.z * mag);
/* 130 */     this.w = (float)(t1.w * mag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quat4f() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void conjugate(Quat4f q1) {
/* 149 */     this.x = -q1.x;
/* 150 */     this.y = -q1.y;
/* 151 */     this.z = -q1.z;
/* 152 */     this.w = q1.w;
/*     */   }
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
/*     */   public final void mul(Quat4f q1, Quat4f q2) {
/* 175 */     if (this != q1 && this != q2) {
/* 176 */       this.w = q1.w * q2.w - q1.x * q2.x - q1.y * q2.y - q1.z * q2.z;
/* 177 */       this.x = q1.w * q2.x + q2.w * q1.x + q1.y * q2.z - q1.z * q2.y;
/* 178 */       this.y = q1.w * q2.y + q2.w * q1.y - q1.x * q2.z + q1.z * q2.x;
/* 179 */       this.z = q1.w * q2.z + q2.w * q1.z + q1.x * q2.y - q1.y * q2.x;
/*     */     }
/*     */     else {
/*     */       
/* 183 */       float w = q1.w * q2.w - q1.x * q2.x - q1.y * q2.y - q1.z * q2.z;
/* 184 */       float x = q1.w * q2.x + q2.w * q1.x + q1.y * q2.z - q1.z * q2.y;
/* 185 */       float y = q1.w * q2.y + q2.w * q1.y - q1.x * q2.z + q1.z * q2.x;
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
/*     */   public final void mul(Quat4f q1) {
/* 203 */     float w = this.w * q1.w - this.x * q1.x - this.y * q1.y - this.z * q1.z;
/* 204 */     float x = this.w * q1.x + q1.w * this.x + this.y * q1.z - this.z * q1.y;
/* 205 */     float y = this.w * q1.y + q1.w * this.y - this.x * q1.z + this.z * q1.x;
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
/*     */   public final void mulInverse(Quat4f q1, Quat4f q2) {
/* 222 */     Quat4f tempQuat = new Quat4f(q2);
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
/*     */   public final void mulInverse(Quat4f q1) {
/* 238 */     Quat4f tempQuat = new Quat4f(q1);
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
/*     */   
/*     */   public final void inverse(Quat4f q1) {
/* 254 */     float norm = 1.0F / (q1.w * q1.w + q1.x * q1.x + q1.y * q1.y + q1.z * q1.z);
/* 255 */     this.w = norm * q1.w;
/* 256 */     this.x = -norm * q1.x;
/* 257 */     this.y = -norm * q1.y;
/* 258 */     this.z = -norm * q1.z;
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
/* 269 */     float norm = 1.0F / (this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z);
/* 270 */     this.w *= norm;
/* 271 */     this.x *= -norm;
/* 272 */     this.y *= -norm;
/* 273 */     this.z *= -norm;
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
/*     */   public final void normalize(Quat4f q1) {
/* 286 */     float norm = q1.x * q1.x + q1.y * q1.y + q1.z * q1.z + q1.w * q1.w;
/*     */     
/* 288 */     if (norm > 0.0F) {
/* 289 */       norm = 1.0F / (float)Math.sqrt(norm);
/* 290 */       this.x = norm * q1.x;
/* 291 */       this.y = norm * q1.y;
/* 292 */       this.z = norm * q1.z;
/* 293 */       this.w = norm * q1.w;
/*     */     } else {
/* 295 */       this.x = 0.0F;
/* 296 */       this.y = 0.0F;
/* 297 */       this.z = 0.0F;
/* 298 */       this.w = 0.0F;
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
/* 310 */     float norm = this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
/*     */     
/* 312 */     if (norm > 0.0F) {
/* 313 */       norm = 1.0F / (float)Math.sqrt(norm);
/* 314 */       this.x *= norm;
/* 315 */       this.y *= norm;
/* 316 */       this.z *= norm;
/* 317 */       this.w *= norm;
/*     */     } else {
/* 319 */       this.x = 0.0F;
/* 320 */       this.y = 0.0F;
/* 321 */       this.z = 0.0F;
/* 322 */       this.w = 0.0F;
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
/* 334 */     float ww = 0.25F * (m1.m00 + m1.m11 + m1.m22 + m1.m33);
/*     */     
/* 336 */     if (ww >= 0.0F) {
/* 337 */       if (ww >= 1.0E-30D) {
/* 338 */         this.w = (float)Math.sqrt(ww);
/* 339 */         ww = 0.25F / this.w;
/* 340 */         this.x = (m1.m21 - m1.m12) * ww;
/* 341 */         this.y = (m1.m02 - m1.m20) * ww;
/* 342 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 346 */       this.w = 0.0F;
/* 347 */       this.x = 0.0F;
/* 348 */       this.y = 0.0F;
/* 349 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 353 */     this.w = 0.0F;
/* 354 */     ww = -0.5F * (m1.m11 + m1.m22);
/*     */     
/* 356 */     if (ww >= 0.0F) {
/* 357 */       if (ww >= 1.0E-30D) {
/* 358 */         this.x = (float)Math.sqrt(ww);
/* 359 */         ww = 1.0F / 2.0F * this.x;
/* 360 */         this.y = m1.m10 * ww;
/* 361 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 365 */       this.x = 0.0F;
/* 366 */       this.y = 0.0F;
/* 367 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 371 */     this.x = 0.0F;
/* 372 */     ww = 0.5F * (1.0F - m1.m22);
/*     */     
/* 374 */     if (ww >= 1.0E-30D) {
/* 375 */       this.y = (float)Math.sqrt(ww);
/* 376 */       this.z = m1.m21 / 2.0F * this.y;
/*     */       
/*     */       return;
/*     */     } 
/* 380 */     this.y = 0.0F;
/* 381 */     this.z = 1.0F;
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
/* 392 */     double ww = 0.25D * (m1.m00 + m1.m11 + m1.m22 + m1.m33);
/*     */     
/* 394 */     if (ww >= 0.0D) {
/* 395 */       if (ww >= 1.0E-30D) {
/* 396 */         this.w = (float)Math.sqrt(ww);
/* 397 */         ww = 0.25D / this.w;
/* 398 */         this.x = (float)((m1.m21 - m1.m12) * ww);
/* 399 */         this.y = (float)((m1.m02 - m1.m20) * ww);
/* 400 */         this.z = (float)((m1.m10 - m1.m01) * ww);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 404 */       this.w = 0.0F;
/* 405 */       this.x = 0.0F;
/* 406 */       this.y = 0.0F;
/* 407 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 411 */     this.w = 0.0F;
/* 412 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 413 */     if (ww >= 0.0D) {
/* 414 */       if (ww >= 1.0E-30D) {
/* 415 */         this.x = (float)Math.sqrt(ww);
/* 416 */         ww = 0.5D / this.x;
/* 417 */         this.y = (float)(m1.m10 * ww);
/* 418 */         this.z = (float)(m1.m20 * ww);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 422 */       this.x = 0.0F;
/* 423 */       this.y = 0.0F;
/* 424 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 428 */     this.x = 0.0F;
/* 429 */     ww = 0.5D * (1.0D - m1.m22);
/* 430 */     if (ww >= 1.0E-30D) {
/* 431 */       this.y = (float)Math.sqrt(ww);
/* 432 */       this.z = (float)(m1.m21 / 2.0D * this.y);
/*     */       
/*     */       return;
/*     */     } 
/* 436 */     this.y = 0.0F;
/* 437 */     this.z = 1.0F;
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
/* 448 */     float ww = 0.25F * (m1.m00 + m1.m11 + m1.m22 + 1.0F);
/*     */     
/* 450 */     if (ww >= 0.0F) {
/* 451 */       if (ww >= 1.0E-30D) {
/* 452 */         this.w = (float)Math.sqrt(ww);
/* 453 */         ww = 0.25F / this.w;
/* 454 */         this.x = (m1.m21 - m1.m12) * ww;
/* 455 */         this.y = (m1.m02 - m1.m20) * ww;
/* 456 */         this.z = (m1.m10 - m1.m01) * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 460 */       this.w = 0.0F;
/* 461 */       this.x = 0.0F;
/* 462 */       this.y = 0.0F;
/* 463 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 467 */     this.w = 0.0F;
/* 468 */     ww = -0.5F * (m1.m11 + m1.m22);
/* 469 */     if (ww >= 0.0F) {
/* 470 */       if (ww >= 1.0E-30D) {
/* 471 */         this.x = (float)Math.sqrt(ww);
/* 472 */         ww = 0.5F / this.x;
/* 473 */         this.y = m1.m10 * ww;
/* 474 */         this.z = m1.m20 * ww;
/*     */         return;
/*     */       } 
/*     */     } else {
/* 478 */       this.x = 0.0F;
/* 479 */       this.y = 0.0F;
/* 480 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 484 */     this.x = 0.0F;
/* 485 */     ww = 0.5F * (1.0F - m1.m22);
/* 486 */     if (ww >= 1.0E-30D) {
/* 487 */       this.y = (float)Math.sqrt(ww);
/* 488 */       this.z = m1.m21 / 2.0F * this.y;
/*     */       
/*     */       return;
/*     */     } 
/* 492 */     this.y = 0.0F;
/* 493 */     this.z = 1.0F;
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
/* 504 */     double ww = 0.25D * (m1.m00 + m1.m11 + m1.m22 + 1.0D);
/*     */     
/* 506 */     if (ww >= 0.0D) {
/* 507 */       if (ww >= 1.0E-30D) {
/* 508 */         this.w = (float)Math.sqrt(ww);
/* 509 */         ww = 0.25D / this.w;
/* 510 */         this.x = (float)((m1.m21 - m1.m12) * ww);
/* 511 */         this.y = (float)((m1.m02 - m1.m20) * ww);
/* 512 */         this.z = (float)((m1.m10 - m1.m01) * ww);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 516 */       this.w = 0.0F;
/* 517 */       this.x = 0.0F;
/* 518 */       this.y = 0.0F;
/* 519 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 523 */     this.w = 0.0F;
/* 524 */     ww = -0.5D * (m1.m11 + m1.m22);
/* 525 */     if (ww >= 0.0D) {
/* 526 */       if (ww >= 1.0E-30D) {
/* 527 */         this.x = (float)Math.sqrt(ww);
/* 528 */         ww = 0.5D / this.x;
/* 529 */         this.y = (float)(m1.m10 * ww);
/* 530 */         this.z = (float)(m1.m20 * ww);
/*     */         return;
/*     */       } 
/*     */     } else {
/* 534 */       this.x = 0.0F;
/* 535 */       this.y = 0.0F;
/* 536 */       this.z = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 540 */     this.x = 0.0F;
/* 541 */     ww = 0.5D * (1.0D - m1.m22);
/* 542 */     if (ww >= 1.0E-30D) {
/* 543 */       this.y = (float)Math.sqrt(ww);
/* 544 */       this.z = (float)(m1.m21 / 2.0D * this.y);
/*     */       
/*     */       return;
/*     */     } 
/* 548 */     this.y = 0.0F;
/* 549 */     this.z = 1.0F;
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
/*     */   public final void set(AxisAngle4f a) {
/* 562 */     float amag = (float)Math.sqrt((a.x * a.x + a.y * a.y + a.z * a.z));
/* 563 */     if (amag < 1.0E-6D) {
/* 564 */       this.w = 0.0F;
/* 565 */       this.x = 0.0F;
/* 566 */       this.y = 0.0F;
/* 567 */       this.z = 0.0F;
/*     */     } else {
/* 569 */       amag = 1.0F / amag;
/* 570 */       float mag = (float)Math.sin(a.angle / 2.0D);
/* 571 */       this.w = (float)Math.cos(a.angle / 2.0D);
/* 572 */       this.x = a.x * amag * mag;
/* 573 */       this.y = a.y * amag * mag;
/* 574 */       this.z = a.z * amag * mag;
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
/* 589 */     float amag = (float)(1.0D / Math.sqrt(a.x * a.x + a.y * a.y + a.z * a.z));
/*     */     
/* 591 */     if (amag < 1.0E-6D) {
/* 592 */       this.w = 0.0F;
/* 593 */       this.x = 0.0F;
/* 594 */       this.y = 0.0F;
/* 595 */       this.z = 0.0F;
/*     */     } else {
/* 597 */       amag = 1.0F / amag;
/* 598 */       float mag = (float)Math.sin(a.angle / 2.0D);
/* 599 */       this.w = (float)Math.cos(a.angle / 2.0D);
/* 600 */       this.x = (float)a.x * amag * mag;
/* 601 */       this.y = (float)a.y * amag * mag;
/* 602 */       this.z = (float)a.z * amag * mag;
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
/*     */ 
/*     */   
/*     */   public final void interpolate(Quat4f q1, float alpha) {
/* 625 */     double s1, s2, dot = (this.x * q1.x + this.y * q1.y + this.z * q1.z + this.w * q1.w);
/*     */     
/* 627 */     if (dot < 0.0D) {
/*     */       
/* 629 */       q1.x = -q1.x; q1.y = -q1.y; q1.z = -q1.z; q1.w = -q1.w;
/* 630 */       dot = -dot;
/*     */     } 
/*     */     
/* 633 */     if (1.0D - dot > 1.0E-6D) {
/* 634 */       double om = Math.acos(dot);
/* 635 */       double sinom = Math.sin(om);
/* 636 */       s1 = Math.sin((1.0D - alpha) * om) / sinom;
/* 637 */       s2 = Math.sin(alpha * om) / sinom;
/*     */     } else {
/* 639 */       s1 = 1.0D - alpha;
/* 640 */       s2 = alpha;
/*     */     } 
/*     */     
/* 643 */     this.w = (float)(s1 * this.w + s2 * q1.w);
/* 644 */     this.x = (float)(s1 * this.x + s2 * q1.x);
/* 645 */     this.y = (float)(s1 * this.y + s2 * q1.y);
/* 646 */     this.z = (float)(s1 * this.z + s2 * q1.z);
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
/*     */ 
/*     */   
/*     */   public final void interpolate(Quat4f q1, Quat4f q2, float alpha) {
/* 668 */     double s1, s2, dot = (q2.x * q1.x + q2.y * q1.y + q2.z * q1.z + q2.w * q1.w);
/*     */     
/* 670 */     if (dot < 0.0D) {
/*     */       
/* 672 */       q1.x = -q1.x; q1.y = -q1.y; q1.z = -q1.z; q1.w = -q1.w;
/* 673 */       dot = -dot;
/*     */     } 
/*     */     
/* 676 */     if (1.0D - dot > 1.0E-6D) {
/* 677 */       double om = Math.acos(dot);
/* 678 */       double sinom = Math.sin(om);
/* 679 */       s1 = Math.sin((1.0D - alpha) * om) / sinom;
/* 680 */       s2 = Math.sin(alpha * om) / sinom;
/*     */     } else {
/* 682 */       s1 = 1.0D - alpha;
/* 683 */       s2 = alpha;
/*     */     } 
/* 685 */     this.w = (float)(s1 * q1.w + s2 * q2.w);
/* 686 */     this.x = (float)(s1 * q1.x + s2 * q2.x);
/* 687 */     this.y = (float)(s1 * q1.y + s2 * q2.y);
/* 688 */     this.z = (float)(s1 * q1.z + s2 * q2.z);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Quat4f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */