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
/*     */ public class GVector
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   private int length;
/*     */   double[] values;
/*     */   static final long serialVersionUID = 1398850036893875112L;
/*     */   
/*     */   public GVector(int length) {
/*  58 */     this.length = length;
/*  59 */     this.values = new double[length];
/*  60 */     for (int i = 0; i < length; ) { this.values[i] = 0.0D; i++; }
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
/*     */   public GVector(double[] vector) {
/*  74 */     this.length = vector.length;
/*  75 */     this.values = new double[vector.length];
/*  76 */     for (int i = 0; i < this.length; ) { this.values[i] = vector[i]; i++; }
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
/*     */   public GVector(GVector vector) {
/*  88 */     this.values = new double[vector.length];
/*  89 */     this.length = vector.length;
/*  90 */     for (int i = 0; i < this.length; ) { this.values[i] = vector.values[i]; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GVector(Tuple2f tuple) {
/* 100 */     this.values = new double[2];
/* 101 */     this.values[0] = tuple.x;
/* 102 */     this.values[1] = tuple.y;
/* 103 */     this.length = 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GVector(Tuple3f tuple) {
/* 113 */     this.values = new double[3];
/* 114 */     this.values[0] = tuple.x;
/* 115 */     this.values[1] = tuple.y;
/* 116 */     this.values[2] = tuple.z;
/* 117 */     this.length = 3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GVector(Tuple3d tuple) {
/* 127 */     this.values = new double[3];
/* 128 */     this.values[0] = tuple.x;
/* 129 */     this.values[1] = tuple.y;
/* 130 */     this.values[2] = tuple.z;
/* 131 */     this.length = 3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GVector(Tuple4f tuple) {
/* 141 */     this.values = new double[4];
/* 142 */     this.values[0] = tuple.x;
/* 143 */     this.values[1] = tuple.y;
/* 144 */     this.values[2] = tuple.z;
/* 145 */     this.values[3] = tuple.w;
/* 146 */     this.length = 4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GVector(Tuple4d tuple) {
/* 156 */     this.values = new double[4];
/* 157 */     this.values[0] = tuple.x;
/* 158 */     this.values[1] = tuple.y;
/* 159 */     this.values[2] = tuple.z;
/* 160 */     this.values[3] = tuple.w;
/* 161 */     this.length = 4;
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
/*     */   public GVector(double[] vector, int length) {
/* 177 */     this.length = length;
/* 178 */     this.values = new double[length];
/* 179 */     for (int i = 0; i < length; i++) {
/* 180 */       this.values[i] = vector[i];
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
/*     */   public final double norm() {
/* 192 */     double sq = 0.0D;
/*     */ 
/*     */     
/* 195 */     for (int i = 0; i < this.length; i++) {
/* 196 */       sq += this.values[i] * this.values[i];
/*     */     }
/*     */     
/* 199 */     return Math.sqrt(sq);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double normSquared() {
/* 210 */     double sq = 0.0D;
/*     */ 
/*     */     
/* 213 */     for (int i = 0; i < this.length; i++) {
/* 214 */       sq += this.values[i] * this.values[i];
/*     */     }
/*     */     
/* 217 */     return sq;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void normalize(GVector v1) {
/* 226 */     double sq = 0.0D;
/*     */ 
/*     */     
/* 229 */     if (this.length != v1.length)
/* 230 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector0")); 
/*     */     int i;
/* 232 */     for (i = 0; i < this.length; i++) {
/* 233 */       sq += v1.values[i] * v1.values[i];
/*     */     }
/*     */ 
/*     */     
/* 237 */     double invMag = 1.0D / Math.sqrt(sq);
/*     */     
/* 239 */     for (i = 0; i < this.length; i++) {
/* 240 */       this.values[i] = v1.values[i] * invMag;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void normalize() {
/* 250 */     double sq = 0.0D;
/*     */     
/*     */     int i;
/* 253 */     for (i = 0; i < this.length; i++) {
/* 254 */       sq += this.values[i] * this.values[i];
/*     */     }
/*     */ 
/*     */     
/* 258 */     double invMag = 1.0D / Math.sqrt(sq);
/*     */     
/* 260 */     for (i = 0; i < this.length; i++) {
/* 261 */       this.values[i] = this.values[i] * invMag;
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
/*     */   public final void scale(double s, GVector v1) {
/* 275 */     if (this.length != v1.length) {
/* 276 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector1"));
/*     */     }
/* 278 */     for (int i = 0; i < this.length; i++) {
/* 279 */       this.values[i] = v1.values[i] * s;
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
/*     */   public final void scale(double s) {
/* 291 */     for (int i = 0; i < this.length; i++) {
/* 292 */       this.values[i] = this.values[i] * s;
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
/*     */   public final void scaleAdd(double s, GVector v1, GVector v2) {
/* 308 */     if (v2.length != v1.length) {
/* 309 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector2"));
/*     */     }
/* 311 */     if (this.length != v1.length) {
/* 312 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector3"));
/*     */     }
/* 314 */     for (int i = 0; i < this.length; i++) {
/* 315 */       this.values[i] = v1.values[i] * s + v2.values[i];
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
/*     */   public final void add(GVector vector) {
/* 328 */     if (this.length != vector.length) {
/* 329 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector4"));
/*     */     }
/* 331 */     for (int i = 0; i < this.length; i++) {
/* 332 */       this.values[i] = this.values[i] + vector.values[i];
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
/*     */   public final void add(GVector vector1, GVector vector2) {
/* 346 */     if (vector1.length != vector2.length) {
/* 347 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector5"));
/*     */     }
/* 349 */     if (this.length != vector1.length) {
/* 350 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector6"));
/*     */     }
/* 352 */     for (int i = 0; i < this.length; i++) {
/* 353 */       this.values[i] = vector1.values[i] + vector2.values[i];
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
/*     */   public final void sub(GVector vector) {
/* 365 */     if (this.length != vector.length) {
/* 366 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector7"));
/*     */     }
/* 368 */     for (int i = 0; i < this.length; i++) {
/* 369 */       this.values[i] = this.values[i] - vector.values[i];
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
/*     */   public final void sub(GVector vector1, GVector vector2) {
/* 384 */     if (vector1.length != vector2.length) {
/* 385 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector8"));
/*     */     }
/* 387 */     if (this.length != vector1.length) {
/* 388 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector9"));
/*     */     }
/* 390 */     for (int i = 0; i < this.length; i++) {
/* 391 */       this.values[i] = vector1.values[i] - vector2.values[i];
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void mul(GMatrix m1, GVector v1) {
/*     */     double[] v;
/* 401 */     if (m1.getNumCol() != v1.length) {
/* 402 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector10"));
/*     */     }
/* 404 */     if (this.length != m1.getNumRow()) {
/* 405 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector11"));
/*     */     }
/*     */     
/* 408 */     if (v1 != this) {
/* 409 */       v = v1.values;
/*     */     } else {
/* 411 */       v = (double[])this.values.clone();
/*     */     } 
/*     */     
/* 414 */     for (int j = this.length - 1; j >= 0; j--) {
/* 415 */       this.values[j] = 0.0D;
/* 416 */       for (int i = v1.length - 1; i >= 0; i--) {
/* 417 */         this.values[j] = this.values[j] + m1.values[j][i] * v[i];
/*     */       }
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
/*     */   public final void mul(GVector v1, GMatrix m1) {
/*     */     double[] v;
/* 433 */     if (m1.getNumRow() != v1.length) {
/* 434 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector12"));
/*     */     }
/* 436 */     if (this.length != m1.getNumCol()) {
/* 437 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector13"));
/*     */     }
/*     */     
/* 440 */     if (v1 != this) {
/* 441 */       v = v1.values;
/*     */     } else {
/* 443 */       v = (double[])this.values.clone();
/*     */     } 
/*     */     
/* 446 */     for (int j = this.length - 1; j >= 0; j--) {
/* 447 */       this.values[j] = 0.0D;
/* 448 */       for (int i = v1.length - 1; i >= 0; i--) {
/* 449 */         this.values[j] = this.values[j] + m1.values[i][j] * v[i];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void negate() {
/* 458 */     for (int i = this.length - 1; i >= 0; i--) {
/* 459 */       this.values[i] = this.values[i] * -1.0D;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void zero() {
/* 467 */     for (int i = 0; i < this.length; i++) {
/* 468 */       this.values[i] = 0.0D;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSize(int length) {
/*     */     int max;
/* 479 */     double[] tmp = new double[length];
/*     */ 
/*     */     
/* 482 */     if (this.length < length) {
/* 483 */       max = this.length;
/*     */     } else {
/* 485 */       max = length;
/*     */     } 
/* 487 */     for (int i = 0; i < max; i++) {
/* 488 */       tmp[i] = this.values[i];
/*     */     }
/* 490 */     this.length = length;
/*     */     
/* 492 */     this.values = tmp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(double[] vector) {
/* 503 */     for (int i = this.length - 1; i >= 0; i--) {
/* 504 */       this.values[i] = vector[i];
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(GVector vector) {
/* 514 */     if (this.length < vector.length) {
/* 515 */       this.length = vector.length;
/* 516 */       this.values = new double[this.length];
/* 517 */       for (int i = 0; i < this.length; i++)
/* 518 */         this.values[i] = vector.values[i]; 
/*     */     } else {
/* 520 */       int i; for (i = 0; i < vector.length; i++)
/* 521 */         this.values[i] = vector.values[i]; 
/* 522 */       for (i = vector.length; i < this.length; i++) {
/* 523 */         this.values[i] = 0.0D;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple2f tuple) {
/* 533 */     if (this.length < 2) {
/* 534 */       this.length = 2;
/* 535 */       this.values = new double[2];
/*     */     } 
/* 537 */     this.values[0] = tuple.x;
/* 538 */     this.values[1] = tuple.y;
/* 539 */     for (int i = 2; i < this.length; ) { this.values[i] = 0.0D; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3f tuple) {
/* 549 */     if (this.length < 3) {
/* 550 */       this.length = 3;
/* 551 */       this.values = new double[3];
/*     */     } 
/* 553 */     this.values[0] = tuple.x;
/* 554 */     this.values[1] = tuple.y;
/* 555 */     this.values[2] = tuple.z;
/* 556 */     for (int i = 3; i < this.length; ) { this.values[i] = 0.0D; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple3d tuple) {
/* 565 */     if (this.length < 3) {
/* 566 */       this.length = 3;
/* 567 */       this.values = new double[3];
/*     */     } 
/* 569 */     this.values[0] = tuple.x;
/* 570 */     this.values[1] = tuple.y;
/* 571 */     this.values[2] = tuple.z;
/* 572 */     for (int i = 3; i < this.length; ) { this.values[i] = 0.0D; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple4f tuple) {
/* 581 */     if (this.length < 4) {
/* 582 */       this.length = 4;
/* 583 */       this.values = new double[4];
/*     */     } 
/* 585 */     this.values[0] = tuple.x;
/* 586 */     this.values[1] = tuple.y;
/* 587 */     this.values[2] = tuple.z;
/* 588 */     this.values[3] = tuple.w;
/* 589 */     for (int i = 4; i < this.length; ) { this.values[i] = 0.0D; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(Tuple4d tuple) {
/* 598 */     if (this.length < 4) {
/* 599 */       this.length = 4;
/* 600 */       this.values = new double[4];
/*     */     } 
/* 602 */     this.values[0] = tuple.x;
/* 603 */     this.values[1] = tuple.y;
/* 604 */     this.values[2] = tuple.z;
/* 605 */     this.values[3] = tuple.w;
/* 606 */     for (int i = 4; i < this.length; ) { this.values[i] = 0.0D; i++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getSize() {
/* 615 */     return this.values.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double getElement(int index) {
/* 625 */     return this.values[index];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setElement(int index, double value) {
/* 636 */     this.values[index] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 644 */     StringBuffer buffer = new StringBuffer(this.length * 8);
/*     */ 
/*     */ 
/*     */     
/* 648 */     for (int i = 0; i < this.length; i++) {
/* 649 */       buffer.append(this.values[i]).append(" ");
/*     */     }
/*     */     
/* 652 */     return buffer.toString();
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
/*     */   public int hashCode() {
/* 667 */     long bits = 1L;
/*     */     
/* 669 */     for (int i = 0; i < this.length; i++) {
/* 670 */       bits = 31L * bits + VecMathUtil.doubleToLongBits(this.values[i]);
/*     */     }
/*     */     
/* 673 */     return (int)(bits ^ bits >> 32L);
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
/*     */   public boolean equals(GVector vector1) {
/*     */     try {
/* 686 */       if (this.length != vector1.length) return false;
/*     */       
/* 688 */       for (int i = 0; i < this.length; i++) {
/* 689 */         if (this.values[i] != vector1.values[i]) return false;
/*     */       
/*     */       } 
/* 692 */       return true;
/*     */     } catch (NullPointerException e2) {
/* 694 */       return false;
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
/* 707 */     try { GVector v2 = (GVector)o1;
/*     */       
/* 709 */       if (this.length != v2.length) return false;
/*     */       
/* 711 */       for (int i = 0; i < this.length; i++) {
/* 712 */         if (this.values[i] != v2.values[i]) return false; 
/*     */       } 
/* 714 */       return true; }
/*     */     catch (ClassCastException e1)
/* 716 */     { return false; }
/* 717 */     catch (NullPointerException e2) { return false; }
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
/*     */   public boolean epsilonEquals(GVector v1, double epsilon) {
/* 734 */     if (this.length != v1.length) return false;
/*     */     
/* 736 */     for (int i = 0; i < this.length; i++) {
/* 737 */       double diff = this.values[i] - v1.values[i];
/* 738 */       if (((diff < 0.0D) ? -diff : diff) > epsilon) return false; 
/*     */     } 
/* 740 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double dot(GVector v1) {
/* 750 */     if (this.length != v1.length) {
/* 751 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector14"));
/*     */     }
/* 753 */     double result = 0.0D;
/* 754 */     for (int i = 0; i < this.length; i++) {
/* 755 */       result += this.values[i] * v1.values[i];
/*     */     }
/* 757 */     return result;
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
/*     */   public final void SVDBackSolve(GMatrix U, GMatrix W, GMatrix V, GVector b) {
/* 774 */     if (U.nRow != b.getSize() || U.nRow != U.nCol || U.nRow != W.nRow)
/*     */     {
/*     */       
/* 777 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector15"));
/*     */     }
/*     */     
/* 780 */     if (W.nCol != this.values.length || W.nCol != V.nCol || W.nCol != V.nRow)
/*     */     {
/*     */       
/* 783 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector23"));
/*     */     }
/*     */     
/* 786 */     GMatrix tmp = new GMatrix(U.nRow, W.nCol);
/* 787 */     tmp.mul(U, V);
/* 788 */     tmp.mulTransposeRight(U, W);
/* 789 */     tmp.invert();
/* 790 */     mul(tmp, b);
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
/*     */   public final void LUDBackSolve(GMatrix LU, GVector b, GVector permutation) {
/* 808 */     int size = LU.nRow * LU.nCol;
/*     */     
/* 810 */     double[] temp = new double[size];
/* 811 */     double[] result = new double[size];
/* 812 */     int[] row_perm = new int[b.getSize()];
/*     */ 
/*     */     
/* 815 */     if (LU.nRow != b.getSize()) {
/* 816 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector16"));
/*     */     }
/*     */     
/* 819 */     if (LU.nRow != permutation.getSize()) {
/* 820 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector24"));
/*     */     }
/*     */     
/* 823 */     if (LU.nRow != LU.nCol) {
/* 824 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector25"));
/*     */     }
/*     */     int i;
/* 827 */     for (i = 0; i < LU.nRow; i++) {
/* 828 */       for (int j = 0; j < LU.nCol; j++) {
/* 829 */         temp[i * LU.nCol + j] = LU.values[i][j];
/*     */       }
/*     */     } 
/*     */     
/* 833 */     for (i = 0; i < size; ) { result[i] = 0.0D; i++; }
/* 834 */      for (i = 0; i < LU.nRow; ) { result[i * LU.nCol] = b.values[i]; i++; }
/* 835 */      for (i = 0; i < LU.nCol; ) { row_perm[i] = (int)permutation.values[i]; i++; }
/*     */     
/* 837 */     GMatrix.luBacksubstitution(LU.nRow, temp, row_perm, result);
/*     */     
/* 839 */     for (i = 0; i < LU.nRow; ) { this.values[i] = result[i * LU.nCol]; i++; }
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
/*     */   public final double angle(GVector v1) {
/* 851 */     return Math.acos(dot(v1) / norm() * v1.norm());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void interpolate(GVector v1, GVector v2, float alpha) {
/* 859 */     interpolate(v1, v2, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void interpolate(GVector v1, float alpha) {
/* 867 */     interpolate(v1, alpha);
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
/*     */   public final void interpolate(GVector v1, GVector v2, double alpha) {
/* 880 */     if (v2.length != v1.length) {
/* 881 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector20"));
/*     */     }
/* 883 */     if (this.length != v1.length) {
/* 884 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector21"));
/*     */     }
/* 886 */     for (int i = 0; i < this.length; i++) {
/* 887 */       this.values[i] = (1.0D - alpha) * v1.values[i] + alpha * v2.values[i];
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
/*     */   public final void interpolate(GVector v1, double alpha) {
/* 899 */     if (v1.length != this.length) {
/* 900 */       throw new MismatchedSizeException(VecMathI18N.getString("GVector22"));
/*     */     }
/* 902 */     for (int i = 0; i < this.length; i++) {
/* 903 */       this.values[i] = (1.0D - alpha) * this.values[i] + alpha * v1.values[i];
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
/*     */   public Object clone() {
/* 916 */     GVector v1 = null;
/*     */     try {
/* 918 */       v1 = (GVector)super.clone();
/* 919 */     } catch (CloneNotSupportedException e) {
/*     */       
/* 921 */       throw new InternalError();
/*     */     } 
/*     */ 
/*     */     
/* 925 */     v1.values = new double[this.length];
/* 926 */     for (int i = 0; i < this.length; i++) {
/* 927 */       v1.values[i] = this.values[i];
/*     */     }
/*     */     
/* 930 */     return v1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\GVector.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */