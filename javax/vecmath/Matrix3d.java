/*      */ package javax.vecmath;
/*      */ 
/*      */ import java.io.Serializable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Matrix3d
/*      */   implements Serializable, Cloneable
/*      */ {
/*      */   static final long serialVersionUID = 6837536777072402710L;
/*      */   public double m00;
/*      */   public double m01;
/*      */   public double m02;
/*      */   public double m10;
/*      */   public double m11;
/*      */   public double m12;
/*      */   public double m20;
/*      */   public double m21;
/*      */   public double m22;
/*      */   private static final double EPS = 1.110223024E-16D;
/*      */   private static final double ERR_EPS = 1.0E-8D;
/*      */   private static double xin;
/*      */   private static double yin;
/*      */   private static double zin;
/*      */   private static double xout;
/*      */   private static double yout;
/*      */   private static double zout;
/*      */   
/*      */   public Matrix3d(double m00, double m01, double m02, double m10, double m11, double m12, double m20, double m21, double m22) {
/*  114 */     this.m00 = m00;
/*  115 */     this.m01 = m01;
/*  116 */     this.m02 = m02;
/*      */     
/*  118 */     this.m10 = m10;
/*  119 */     this.m11 = m11;
/*  120 */     this.m12 = m12;
/*      */     
/*  122 */     this.m20 = m20;
/*  123 */     this.m21 = m21;
/*  124 */     this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3d(double[] v) {
/*  135 */     this.m00 = v[0];
/*  136 */     this.m01 = v[1];
/*  137 */     this.m02 = v[2];
/*      */     
/*  139 */     this.m10 = v[3];
/*  140 */     this.m11 = v[4];
/*  141 */     this.m12 = v[5];
/*      */     
/*  143 */     this.m20 = v[6];
/*  144 */     this.m21 = v[7];
/*  145 */     this.m22 = v[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3d(Matrix3d m1) {
/*  156 */     this.m00 = m1.m00;
/*  157 */     this.m01 = m1.m01;
/*  158 */     this.m02 = m1.m02;
/*      */     
/*  160 */     this.m10 = m1.m10;
/*  161 */     this.m11 = m1.m11;
/*  162 */     this.m12 = m1.m12;
/*      */     
/*  164 */     this.m20 = m1.m20;
/*  165 */     this.m21 = m1.m21;
/*  166 */     this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3d(Matrix3f m1) {
/*  177 */     this.m00 = m1.m00;
/*  178 */     this.m01 = m1.m01;
/*  179 */     this.m02 = m1.m02;
/*      */     
/*  181 */     this.m10 = m1.m10;
/*  182 */     this.m11 = m1.m11;
/*  183 */     this.m12 = m1.m12;
/*      */     
/*  185 */     this.m20 = m1.m20;
/*  186 */     this.m21 = m1.m21;
/*  187 */     this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3d() {
/*  196 */     this.m00 = 0.0D;
/*  197 */     this.m01 = 0.0D;
/*  198 */     this.m02 = 0.0D;
/*      */     
/*  200 */     this.m10 = 0.0D;
/*  201 */     this.m11 = 0.0D;
/*  202 */     this.m12 = 0.0D;
/*      */     
/*  204 */     this.m20 = 0.0D;
/*  205 */     this.m21 = 0.0D;
/*  206 */     this.m22 = 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  215 */     return this.m00 + ", " + this.m01 + ", " + this.m02 + "\n" + this.m10 + ", " + this.m11 + ", " + this.m12 + "\n" + this.m20 + ", " + this.m21 + ", " + this.m22 + "\n";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setIdentity() {
/*  226 */     this.m00 = 1.0D;
/*  227 */     this.m01 = 0.0D;
/*  228 */     this.m02 = 0.0D;
/*      */     
/*  230 */     this.m10 = 0.0D;
/*  231 */     this.m11 = 1.0D;
/*  232 */     this.m12 = 0.0D;
/*      */     
/*  234 */     this.m20 = 0.0D;
/*  235 */     this.m21 = 0.0D;
/*  236 */     this.m22 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setScale(double scale) {
/*  248 */     double[] tmp_rot = new double[9];
/*  249 */     double[] tmp_scale = new double[3];
/*      */     
/*  251 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  253 */     this.m00 = tmp_rot[0] * scale;
/*  254 */     this.m01 = tmp_rot[1] * scale;
/*  255 */     this.m02 = tmp_rot[2] * scale;
/*      */     
/*  257 */     this.m10 = tmp_rot[3] * scale;
/*  258 */     this.m11 = tmp_rot[4] * scale;
/*  259 */     this.m12 = tmp_rot[5] * scale;
/*      */     
/*  261 */     this.m20 = tmp_rot[6] * scale;
/*  262 */     this.m21 = tmp_rot[7] * scale;
/*  263 */     this.m22 = tmp_rot[8] * scale;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setElement(int row, int column, double value) {
/*  274 */     switch (row) {
/*      */       
/*      */       case 0:
/*  277 */         switch (column) {
/*      */           
/*      */           case 0:
/*  280 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  283 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  286 */             this.m02 = value;
/*      */             return;
/*      */         } 
/*  289 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/*  294 */         switch (column) {
/*      */           
/*      */           case 0:
/*  297 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  300 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  303 */             this.m12 = value;
/*      */             return;
/*      */         } 
/*  306 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d0"));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*  312 */         switch (column) {
/*      */           
/*      */           case 0:
/*  315 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  318 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  321 */             this.m22 = value;
/*      */             return;
/*      */         } 
/*  324 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d0"));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  329 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d0"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getElement(int row, int column) {
/*  342 */     switch (row) {
/*      */       
/*      */       case 0:
/*  345 */         switch (column) {
/*      */           
/*      */           case 0:
/*  348 */             return this.m00;
/*      */           case 1:
/*  350 */             return this.m01;
/*      */           case 2:
/*  352 */             return this.m02;
/*      */         } 
/*      */         
/*      */         break;
/*      */       
/*      */       case 1:
/*  358 */         switch (column) {
/*      */           
/*      */           case 0:
/*  361 */             return this.m10;
/*      */           case 1:
/*  363 */             return this.m11;
/*      */           case 2:
/*  365 */             return this.m12;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 2:
/*  372 */         switch (column) {
/*      */           
/*      */           case 0:
/*  375 */             return this.m20;
/*      */           case 1:
/*  377 */             return this.m21;
/*      */           case 2:
/*  379 */             return this.m22;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  389 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d1"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, Vector3d v) {
/*  398 */     if (row == 0) {
/*  399 */       v.x = this.m00;
/*  400 */       v.y = this.m01;
/*  401 */       v.z = this.m02;
/*  402 */     } else if (row == 1) {
/*  403 */       v.x = this.m10;
/*  404 */       v.y = this.m11;
/*  405 */       v.z = this.m12;
/*  406 */     } else if (row == 2) {
/*  407 */       v.x = this.m20;
/*  408 */       v.y = this.m21;
/*  409 */       v.z = this.m22;
/*      */     } else {
/*  411 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d2"));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, double[] v) {
/*  422 */     if (row == 0) {
/*  423 */       v[0] = this.m00;
/*  424 */       v[1] = this.m01;
/*  425 */       v[2] = this.m02;
/*  426 */     } else if (row == 1) {
/*  427 */       v[0] = this.m10;
/*  428 */       v[1] = this.m11;
/*  429 */       v[2] = this.m12;
/*  430 */     } else if (row == 2) {
/*  431 */       v[0] = this.m20;
/*  432 */       v[1] = this.m21;
/*  433 */       v[2] = this.m22;
/*      */     } else {
/*  435 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d2"));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getColumn(int column, Vector3d v) {
/*  447 */     if (column == 0) {
/*  448 */       v.x = this.m00;
/*  449 */       v.y = this.m10;
/*  450 */       v.z = this.m20;
/*  451 */     } else if (column == 1) {
/*  452 */       v.x = this.m01;
/*  453 */       v.y = this.m11;
/*  454 */       v.z = this.m21;
/*  455 */     } else if (column == 2) {
/*  456 */       v.x = this.m02;
/*  457 */       v.y = this.m12;
/*  458 */       v.z = this.m22;
/*      */     } else {
/*  460 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d4"));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getColumn(int column, double[] v) {
/*  472 */     if (column == 0) {
/*  473 */       v[0] = this.m00;
/*  474 */       v[1] = this.m10;
/*  475 */       v[2] = this.m20;
/*  476 */     } else if (column == 1) {
/*  477 */       v[0] = this.m01;
/*  478 */       v[1] = this.m11;
/*  479 */       v[2] = this.m21;
/*  480 */     } else if (column == 2) {
/*  481 */       v[0] = this.m02;
/*  482 */       v[1] = this.m12;
/*  483 */       v[2] = this.m22;
/*      */     } else {
/*  485 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d4"));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, double x, double y, double z) {
/*  500 */     switch (row) {
/*      */       case 0:
/*  502 */         this.m00 = x;
/*  503 */         this.m01 = y;
/*  504 */         this.m02 = z;
/*      */         return;
/*      */       
/*      */       case 1:
/*  508 */         this.m10 = x;
/*  509 */         this.m11 = y;
/*  510 */         this.m12 = z;
/*      */         return;
/*      */       
/*      */       case 2:
/*  514 */         this.m20 = x;
/*  515 */         this.m21 = y;
/*  516 */         this.m22 = z;
/*      */         return;
/*      */     } 
/*      */     
/*  520 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, Vector3d v) {
/*  531 */     switch (row) {
/*      */       case 0:
/*  533 */         this.m00 = v.x;
/*  534 */         this.m01 = v.y;
/*  535 */         this.m02 = v.z;
/*      */         return;
/*      */       
/*      */       case 1:
/*  539 */         this.m10 = v.x;
/*  540 */         this.m11 = v.y;
/*  541 */         this.m12 = v.z;
/*      */         return;
/*      */       
/*      */       case 2:
/*  545 */         this.m20 = v.x;
/*  546 */         this.m21 = v.y;
/*  547 */         this.m22 = v.z;
/*      */         return;
/*      */     } 
/*      */     
/*  551 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, double[] v) {
/*  562 */     switch (row) {
/*      */       case 0:
/*  564 */         this.m00 = v[0];
/*  565 */         this.m01 = v[1];
/*  566 */         this.m02 = v[2];
/*      */         return;
/*      */       
/*      */       case 1:
/*  570 */         this.m10 = v[0];
/*  571 */         this.m11 = v[1];
/*  572 */         this.m12 = v[2];
/*      */         return;
/*      */       
/*      */       case 2:
/*  576 */         this.m20 = v[0];
/*  577 */         this.m21 = v[1];
/*  578 */         this.m22 = v[2];
/*      */         return;
/*      */     } 
/*      */     
/*  582 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, double x, double y, double z) {
/*  595 */     switch (column) {
/*      */       case 0:
/*  597 */         this.m00 = x;
/*  598 */         this.m10 = y;
/*  599 */         this.m20 = z;
/*      */         return;
/*      */       
/*      */       case 1:
/*  603 */         this.m01 = x;
/*  604 */         this.m11 = y;
/*  605 */         this.m21 = z;
/*      */         return;
/*      */       
/*      */       case 2:
/*  609 */         this.m02 = x;
/*  610 */         this.m12 = y;
/*  611 */         this.m22 = z;
/*      */         return;
/*      */     } 
/*      */     
/*  615 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, Vector3d v) {
/*  626 */     switch (column) {
/*      */       case 0:
/*  628 */         this.m00 = v.x;
/*  629 */         this.m10 = v.y;
/*  630 */         this.m20 = v.z;
/*      */         return;
/*      */       
/*      */       case 1:
/*  634 */         this.m01 = v.x;
/*  635 */         this.m11 = v.y;
/*  636 */         this.m21 = v.z;
/*      */         return;
/*      */       
/*      */       case 2:
/*  640 */         this.m02 = v.x;
/*  641 */         this.m12 = v.y;
/*  642 */         this.m22 = v.z;
/*      */         return;
/*      */     } 
/*      */     
/*  646 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, double[] v) {
/*  657 */     switch (column) {
/*      */       case 0:
/*  659 */         this.m00 = v[0];
/*  660 */         this.m10 = v[1];
/*  661 */         this.m20 = v[2];
/*      */         return;
/*      */       
/*      */       case 1:
/*  665 */         this.m01 = v[0];
/*  666 */         this.m11 = v[1];
/*  667 */         this.m21 = v[2];
/*      */         return;
/*      */       
/*      */       case 2:
/*  671 */         this.m02 = v[0];
/*  672 */         this.m12 = v[1];
/*  673 */         this.m22 = v[2];
/*      */         return;
/*      */     } 
/*      */     
/*  677 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3d9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getScale() {
/*  691 */     double[] tmp_scale = new double[3];
/*  692 */     double[] tmp_rot = new double[9];
/*  693 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  695 */     return max3(tmp_scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(double scalar) {
/*  705 */     this.m00 += scalar;
/*  706 */     this.m01 += scalar;
/*  707 */     this.m02 += scalar;
/*      */     
/*  709 */     this.m10 += scalar;
/*  710 */     this.m11 += scalar;
/*  711 */     this.m12 += scalar;
/*      */     
/*  713 */     this.m20 += scalar;
/*  714 */     this.m21 += scalar;
/*  715 */     this.m22 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(double scalar, Matrix3d m1) {
/*  727 */     m1.m00 += scalar;
/*  728 */     m1.m01 += scalar;
/*  729 */     m1.m02 += scalar;
/*      */     
/*  731 */     m1.m10 += scalar;
/*  732 */     m1.m11 += scalar;
/*  733 */     m1.m12 += scalar;
/*      */     
/*  735 */     m1.m20 += scalar;
/*  736 */     m1.m21 += scalar;
/*  737 */     m1.m22 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix3d m1, Matrix3d m2) {
/*  747 */     m1.m00 += m2.m00;
/*  748 */     m1.m01 += m2.m01;
/*  749 */     m1.m02 += m2.m02;
/*      */     
/*  751 */     m1.m10 += m2.m10;
/*  752 */     m1.m11 += m2.m11;
/*  753 */     m1.m12 += m2.m12;
/*      */     
/*  755 */     m1.m20 += m2.m20;
/*  756 */     m1.m21 += m2.m21;
/*  757 */     m1.m22 += m2.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix3d m1) {
/*  766 */     this.m00 += m1.m00;
/*  767 */     this.m01 += m1.m01;
/*  768 */     this.m02 += m1.m02;
/*      */     
/*  770 */     this.m10 += m1.m10;
/*  771 */     this.m11 += m1.m11;
/*  772 */     this.m12 += m1.m12;
/*      */     
/*  774 */     this.m20 += m1.m20;
/*  775 */     this.m21 += m1.m21;
/*  776 */     this.m22 += m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix3d m1, Matrix3d m2) {
/*  787 */     m1.m00 -= m2.m00;
/*  788 */     m1.m01 -= m2.m01;
/*  789 */     m1.m02 -= m2.m02;
/*      */     
/*  791 */     m1.m10 -= m2.m10;
/*  792 */     m1.m11 -= m2.m11;
/*  793 */     m1.m12 -= m2.m12;
/*      */     
/*  795 */     m1.m20 -= m2.m20;
/*  796 */     m1.m21 -= m2.m21;
/*  797 */     m1.m22 -= m2.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix3d m1) {
/*  807 */     this.m00 -= m1.m00;
/*  808 */     this.m01 -= m1.m01;
/*  809 */     this.m02 -= m1.m02;
/*      */     
/*  811 */     this.m10 -= m1.m10;
/*  812 */     this.m11 -= m1.m11;
/*  813 */     this.m12 -= m1.m12;
/*      */     
/*  815 */     this.m20 -= m1.m20;
/*  816 */     this.m21 -= m1.m21;
/*  817 */     this.m22 -= m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose() {
/*  827 */     double temp = this.m10;
/*  828 */     this.m10 = this.m01;
/*  829 */     this.m01 = temp;
/*      */     
/*  831 */     temp = this.m20;
/*  832 */     this.m20 = this.m02;
/*  833 */     this.m02 = temp;
/*      */     
/*  835 */     temp = this.m21;
/*  836 */     this.m21 = this.m12;
/*  837 */     this.m12 = temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose(Matrix3d m1) {
/*  846 */     if (this != m1) {
/*  847 */       this.m00 = m1.m00;
/*  848 */       this.m01 = m1.m10;
/*  849 */       this.m02 = m1.m20;
/*      */       
/*  851 */       this.m10 = m1.m01;
/*  852 */       this.m11 = m1.m11;
/*  853 */       this.m12 = m1.m21;
/*      */       
/*  855 */       this.m20 = m1.m02;
/*  856 */       this.m21 = m1.m12;
/*  857 */       this.m22 = m1.m22;
/*      */     } else {
/*  859 */       transpose();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4d q1) {
/*  869 */     this.m00 = 1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z;
/*  870 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z);
/*  871 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/*  873 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z);
/*  874 */     this.m11 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z;
/*  875 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/*  877 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y);
/*  878 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x);
/*  879 */     this.m22 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4d a1) {
/*  889 */     double mag = Math.sqrt(a1.x * a1.x + a1.y * a1.y + a1.z * a1.z);
/*      */     
/*  891 */     if (mag < 1.110223024E-16D) {
/*  892 */       this.m00 = 1.0D;
/*  893 */       this.m01 = 0.0D;
/*  894 */       this.m02 = 0.0D;
/*      */       
/*  896 */       this.m10 = 0.0D;
/*  897 */       this.m11 = 1.0D;
/*  898 */       this.m12 = 0.0D;
/*      */       
/*  900 */       this.m20 = 0.0D;
/*  901 */       this.m21 = 0.0D;
/*  902 */       this.m22 = 1.0D;
/*      */     } else {
/*  904 */       mag = 1.0D / mag;
/*  905 */       double ax = a1.x * mag;
/*  906 */       double ay = a1.y * mag;
/*  907 */       double az = a1.z * mag;
/*      */       
/*  909 */       double sinTheta = Math.sin(a1.angle);
/*  910 */       double cosTheta = Math.cos(a1.angle);
/*  911 */       double t = 1.0D - cosTheta;
/*      */       
/*  913 */       double xz = ax * az;
/*  914 */       double xy = ax * ay;
/*  915 */       double yz = ay * az;
/*      */       
/*  917 */       this.m00 = t * ax * ax + cosTheta;
/*  918 */       this.m01 = t * xy - sinTheta * az;
/*  919 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/*  921 */       this.m10 = t * xy + sinTheta * az;
/*  922 */       this.m11 = t * ay * ay + cosTheta;
/*  923 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/*  925 */       this.m20 = t * xz - sinTheta * ay;
/*  926 */       this.m21 = t * yz + sinTheta * ax;
/*  927 */       this.m22 = t * az * az + cosTheta;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4f q1) {
/*  938 */     this.m00 = 1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z;
/*  939 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z);
/*  940 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/*  942 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z);
/*  943 */     this.m11 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z;
/*  944 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/*  946 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y);
/*  947 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x);
/*  948 */     this.m22 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4f a1) {
/*  958 */     double mag = Math.sqrt((a1.x * a1.x + a1.y * a1.y + a1.z * a1.z));
/*  959 */     if (mag < 1.110223024E-16D) {
/*  960 */       this.m00 = 1.0D;
/*  961 */       this.m01 = 0.0D;
/*  962 */       this.m02 = 0.0D;
/*      */       
/*  964 */       this.m10 = 0.0D;
/*  965 */       this.m11 = 1.0D;
/*  966 */       this.m12 = 0.0D;
/*      */       
/*  968 */       this.m20 = 0.0D;
/*  969 */       this.m21 = 0.0D;
/*  970 */       this.m22 = 1.0D;
/*      */     } else {
/*  972 */       mag = 1.0D / mag;
/*  973 */       double ax = a1.x * mag;
/*  974 */       double ay = a1.y * mag;
/*  975 */       double az = a1.z * mag;
/*  976 */       double sinTheta = Math.sin(a1.angle);
/*  977 */       double cosTheta = Math.cos(a1.angle);
/*  978 */       double t = 1.0D - cosTheta;
/*      */       
/*  980 */       double xz = ax * az;
/*  981 */       double xy = ax * ay;
/*  982 */       double yz = ay * az;
/*      */       
/*  984 */       this.m00 = t * ax * ax + cosTheta;
/*  985 */       this.m01 = t * xy - sinTheta * az;
/*  986 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/*  988 */       this.m10 = t * xy + sinTheta * az;
/*  989 */       this.m11 = t * ay * ay + cosTheta;
/*  990 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/*  992 */       this.m20 = t * xz - sinTheta * ay;
/*  993 */       this.m21 = t * yz + sinTheta * ax;
/*  994 */       this.m22 = t * az * az + cosTheta;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix3f m1) {
/* 1005 */     this.m00 = m1.m00;
/* 1006 */     this.m01 = m1.m01;
/* 1007 */     this.m02 = m1.m02;
/*      */     
/* 1009 */     this.m10 = m1.m10;
/* 1010 */     this.m11 = m1.m11;
/* 1011 */     this.m12 = m1.m12;
/*      */     
/* 1013 */     this.m20 = m1.m20;
/* 1014 */     this.m21 = m1.m21;
/* 1015 */     this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix3d m1) {
/* 1025 */     this.m00 = m1.m00;
/* 1026 */     this.m01 = m1.m01;
/* 1027 */     this.m02 = m1.m02;
/*      */     
/* 1029 */     this.m10 = m1.m10;
/* 1030 */     this.m11 = m1.m11;
/* 1031 */     this.m12 = m1.m12;
/*      */     
/* 1033 */     this.m20 = m1.m20;
/* 1034 */     this.m21 = m1.m21;
/* 1035 */     this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(double[] m) {
/* 1046 */     this.m00 = m[0];
/* 1047 */     this.m01 = m[1];
/* 1048 */     this.m02 = m[2];
/*      */     
/* 1050 */     this.m10 = m[3];
/* 1051 */     this.m11 = m[4];
/* 1052 */     this.m12 = m[5];
/*      */     
/* 1054 */     this.m20 = m[6];
/* 1055 */     this.m21 = m[7];
/* 1056 */     this.m22 = m[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert(Matrix3d m1) {
/* 1067 */     invertGeneral(m1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert() {
/* 1075 */     invertGeneral(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void invertGeneral(Matrix3d m1) {
/* 1087 */     double[] result = new double[9];
/* 1088 */     int[] row_perm = new int[3];
/*      */     
/* 1090 */     double[] tmp = new double[9];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1096 */     tmp[0] = m1.m00;
/* 1097 */     tmp[1] = m1.m01;
/* 1098 */     tmp[2] = m1.m02;
/*      */     
/* 1100 */     tmp[3] = m1.m10;
/* 1101 */     tmp[4] = m1.m11;
/* 1102 */     tmp[5] = m1.m12;
/*      */     
/* 1104 */     tmp[6] = m1.m20;
/* 1105 */     tmp[7] = m1.m21;
/* 1106 */     tmp[8] = m1.m22;
/*      */ 
/*      */ 
/*      */     
/* 1110 */     if (!luDecomposition(tmp, row_perm))
/*      */     {
/* 1112 */       throw new SingularMatrixException(VecMathI18N.getString("Matrix3d12"));
/*      */     }
/*      */ 
/*      */     
/* 1116 */     for (int i = 0; i < 9; ) { result[i] = 0.0D; i++; }
/* 1117 */      result[0] = 1.0D; result[4] = 1.0D; result[8] = 1.0D;
/* 1118 */     luBacksubstitution(tmp, row_perm, result);
/*      */     
/* 1120 */     this.m00 = result[0];
/* 1121 */     this.m01 = result[1];
/* 1122 */     this.m02 = result[2];
/*      */     
/* 1124 */     this.m10 = result[3];
/* 1125 */     this.m11 = result[4];
/* 1126 */     this.m12 = result[5];
/*      */     
/* 1128 */     this.m20 = result[6];
/* 1129 */     this.m21 = result[7];
/* 1130 */     this.m22 = result[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static boolean luDecomposition(double[] matrix0, int[] row_perm) {
/* 1157 */     double[] row_scale = new double[3];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1165 */     int ptr = 0;
/* 1166 */     int rs = 0;
/*      */ 
/*      */     
/* 1169 */     int i = 3;
/* 1170 */     while (i-- != 0) {
/* 1171 */       double big = 0.0D;
/*      */ 
/*      */       
/* 1174 */       int k = 3;
/* 1175 */       while (k-- != 0) {
/* 1176 */         double temp = matrix0[ptr++];
/* 1177 */         temp = Math.abs(temp);
/* 1178 */         if (temp > big) {
/* 1179 */           big = temp;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1184 */       if (big == 0.0D) {
/* 1185 */         return false;
/*      */       }
/* 1187 */       row_scale[rs++] = 1.0D / big;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1195 */     int mtx = 0;
/*      */ 
/*      */     
/* 1198 */     for (int j = 0; j < 3; j++) {
/*      */       int k;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1204 */       for (k = 0; k < j; k++) {
/* 1205 */         int target = mtx + 3 * k + j;
/* 1206 */         double sum = matrix0[target];
/* 1207 */         int m = k;
/* 1208 */         int p1 = mtx + 3 * k;
/* 1209 */         int p2 = mtx + j;
/* 1210 */         while (m-- != 0) {
/* 1211 */           sum -= matrix0[p1] * matrix0[p2];
/* 1212 */           p1++;
/* 1213 */           p2 += 3;
/*      */         } 
/* 1215 */         matrix0[target] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1220 */       double big = 0.0D;
/* 1221 */       int imax = -1;
/* 1222 */       for (k = j; k < 3; k++) {
/* 1223 */         int target = mtx + 3 * k + j;
/* 1224 */         double sum = matrix0[target];
/* 1225 */         int m = j;
/* 1226 */         int p1 = mtx + 3 * k;
/* 1227 */         int p2 = mtx + j;
/* 1228 */         while (m-- != 0) {
/* 1229 */           sum -= matrix0[p1] * matrix0[p2];
/* 1230 */           p1++;
/* 1231 */           p2 += 3;
/*      */         } 
/* 1233 */         matrix0[target] = sum;
/*      */         
/*      */         double temp;
/* 1236 */         if ((temp = row_scale[k] * Math.abs(sum)) >= big) {
/* 1237 */           big = temp;
/* 1238 */           imax = k;
/*      */         } 
/*      */       } 
/*      */       
/* 1242 */       if (imax < 0) {
/* 1243 */         throw new RuntimeException(VecMathI18N.getString("Matrix3d13"));
/*      */       }
/*      */ 
/*      */       
/* 1247 */       if (j != imax) {
/*      */         
/* 1249 */         int m = 3;
/* 1250 */         int p1 = mtx + 3 * imax;
/* 1251 */         int p2 = mtx + 3 * j;
/* 1252 */         while (m-- != 0) {
/* 1253 */           double temp = matrix0[p1];
/* 1254 */           matrix0[p1++] = matrix0[p2];
/* 1255 */           matrix0[p2++] = temp;
/*      */         } 
/*      */ 
/*      */         
/* 1259 */         row_scale[imax] = row_scale[j];
/*      */       } 
/*      */ 
/*      */       
/* 1263 */       row_perm[j] = imax;
/*      */ 
/*      */       
/* 1266 */       if (matrix0[mtx + 3 * j + j] == 0.0D) {
/* 1267 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1271 */       if (j != 2) {
/* 1272 */         double temp = 1.0D / matrix0[mtx + 3 * j + j];
/* 1273 */         int target = mtx + 3 * (j + 1) + j;
/* 1274 */         k = 2 - j;
/* 1275 */         while (k-- != 0) {
/* 1276 */           matrix0[target] = matrix0[target] * temp;
/* 1277 */           target += 3;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1283 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void luBacksubstitution(double[] matrix1, int[] row_perm, double[] matrix2) {
/* 1313 */     int rp = 0;
/*      */ 
/*      */     
/* 1316 */     for (int k = 0; k < 3; k++) {
/*      */       
/* 1318 */       int cv = k;
/* 1319 */       int ii = -1;
/*      */ 
/*      */       
/* 1322 */       for (int i = 0; i < 3; i++) {
/*      */ 
/*      */         
/* 1325 */         int ip = row_perm[rp + i];
/* 1326 */         double sum = matrix2[cv + 3 * ip];
/* 1327 */         matrix2[cv + 3 * ip] = matrix2[cv + 3 * i];
/* 1328 */         if (ii >= 0) {
/*      */           
/* 1330 */           int m = i * 3;
/* 1331 */           for (int j = ii; j <= i - 1; j++) {
/* 1332 */             sum -= matrix1[m + j] * matrix2[cv + 3 * j];
/*      */           }
/*      */         }
/* 1335 */         else if (sum != 0.0D) {
/* 1336 */           ii = i;
/*      */         } 
/* 1338 */         matrix2[cv + 3 * i] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1343 */       int rv = 6;
/* 1344 */       matrix2[cv + 6] = matrix2[cv + 6] / matrix1[rv + 2];
/*      */       
/* 1346 */       rv -= 3;
/* 1347 */       matrix2[cv + 3] = (matrix2[cv + 3] - matrix1[rv + 2] * matrix2[cv + 6]) / matrix1[rv + 1];
/*      */ 
/*      */       
/* 1350 */       rv -= 3;
/* 1351 */       matrix2[cv + 0] = (matrix2[cv + 0] - matrix1[rv + 1] * matrix2[cv + 3] - matrix1[rv + 2] * matrix2[cv + 6]) / matrix1[rv + 0];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double determinant() {
/* 1366 */     double total = this.m00 * (this.m11 * this.m22 - this.m12 * this.m21) + this.m01 * (this.m12 * this.m20 - this.m10 * this.m22) + this.m02 * (this.m10 * this.m21 - this.m11 * this.m20);
/*      */ 
/*      */     
/* 1369 */     return total;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(double scale) {
/* 1379 */     this.m00 = scale;
/* 1380 */     this.m01 = 0.0D;
/* 1381 */     this.m02 = 0.0D;
/*      */     
/* 1383 */     this.m10 = 0.0D;
/* 1384 */     this.m11 = scale;
/* 1385 */     this.m12 = 0.0D;
/*      */     
/* 1387 */     this.m20 = 0.0D;
/* 1388 */     this.m21 = 0.0D;
/* 1389 */     this.m22 = scale;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void rotX(double angle) {
/* 1401 */     double sinAngle = Math.sin(angle);
/* 1402 */     double cosAngle = Math.cos(angle);
/*      */     
/* 1404 */     this.m00 = 1.0D;
/* 1405 */     this.m01 = 0.0D;
/* 1406 */     this.m02 = 0.0D;
/*      */     
/* 1408 */     this.m10 = 0.0D;
/* 1409 */     this.m11 = cosAngle;
/* 1410 */     this.m12 = -sinAngle;
/*      */     
/* 1412 */     this.m20 = 0.0D;
/* 1413 */     this.m21 = sinAngle;
/* 1414 */     this.m22 = cosAngle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void rotY(double angle) {
/* 1426 */     double sinAngle = Math.sin(angle);
/* 1427 */     double cosAngle = Math.cos(angle);
/*      */     
/* 1429 */     this.m00 = cosAngle;
/* 1430 */     this.m01 = 0.0D;
/* 1431 */     this.m02 = sinAngle;
/*      */     
/* 1433 */     this.m10 = 0.0D;
/* 1434 */     this.m11 = 1.0D;
/* 1435 */     this.m12 = 0.0D;
/*      */     
/* 1437 */     this.m20 = -sinAngle;
/* 1438 */     this.m21 = 0.0D;
/* 1439 */     this.m22 = cosAngle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void rotZ(double angle) {
/* 1451 */     double sinAngle = Math.sin(angle);
/* 1452 */     double cosAngle = Math.cos(angle);
/*      */     
/* 1454 */     this.m00 = cosAngle;
/* 1455 */     this.m01 = -sinAngle;
/* 1456 */     this.m02 = 0.0D;
/*      */     
/* 1458 */     this.m10 = sinAngle;
/* 1459 */     this.m11 = cosAngle;
/* 1460 */     this.m12 = 0.0D;
/*      */     
/* 1462 */     this.m20 = 0.0D;
/* 1463 */     this.m21 = 0.0D;
/* 1464 */     this.m22 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(double scalar) {
/* 1473 */     this.m00 *= scalar;
/* 1474 */     this.m01 *= scalar;
/* 1475 */     this.m02 *= scalar;
/*      */     
/* 1477 */     this.m10 *= scalar;
/* 1478 */     this.m11 *= scalar;
/* 1479 */     this.m12 *= scalar;
/*      */     
/* 1481 */     this.m20 *= scalar;
/* 1482 */     this.m21 *= scalar;
/* 1483 */     this.m22 *= scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(double scalar, Matrix3d m1) {
/* 1495 */     this.m00 = scalar * m1.m00;
/* 1496 */     this.m01 = scalar * m1.m01;
/* 1497 */     this.m02 = scalar * m1.m02;
/*      */     
/* 1499 */     this.m10 = scalar * m1.m10;
/* 1500 */     this.m11 = scalar * m1.m11;
/* 1501 */     this.m12 = scalar * m1.m12;
/*      */     
/* 1503 */     this.m20 = scalar * m1.m20;
/* 1504 */     this.m21 = scalar * m1.m21;
/* 1505 */     this.m22 = scalar * m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(Matrix3d m1) {
/* 1520 */     double m00 = this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20;
/* 1521 */     double m01 = this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21;
/* 1522 */     double m02 = this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22;
/*      */     
/* 1524 */     double m10 = this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20;
/* 1525 */     double m11 = this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21;
/* 1526 */     double m12 = this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22;
/*      */     
/* 1528 */     double m20 = this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20;
/* 1529 */     double m21 = this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21;
/* 1530 */     double m22 = this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22;
/*      */     
/* 1532 */     this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1533 */     this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1534 */     this.m20 = m20; this.m21 = m21; this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(Matrix3d m1, Matrix3d m2) {
/* 1545 */     if (this != m1 && this != m2) {
/* 1546 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20;
/* 1547 */       this.m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21;
/* 1548 */       this.m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22;
/*      */       
/* 1550 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20;
/* 1551 */       this.m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21;
/* 1552 */       this.m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22;
/*      */       
/* 1554 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20;
/* 1555 */       this.m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21;
/* 1556 */       this.m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1562 */       double m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20;
/* 1563 */       double m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21;
/* 1564 */       double m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22;
/*      */       
/* 1566 */       double m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20;
/* 1567 */       double m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21;
/* 1568 */       double m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22;
/*      */       
/* 1570 */       double m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20;
/* 1571 */       double m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21;
/* 1572 */       double m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22;
/*      */       
/* 1574 */       this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1575 */       this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1576 */       this.m20 = m20; this.m21 = m21; this.m22 = m22;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulNormalize(Matrix3d m1) {
/* 1588 */     double[] tmp = new double[9];
/* 1589 */     double[] tmp_rot = new double[9];
/* 1590 */     double[] tmp_scale = new double[3];
/*      */     
/* 1592 */     tmp[0] = this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20;
/* 1593 */     tmp[1] = this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21;
/* 1594 */     tmp[2] = this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22;
/*      */     
/* 1596 */     tmp[3] = this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20;
/* 1597 */     tmp[4] = this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21;
/* 1598 */     tmp[5] = this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22;
/*      */     
/* 1600 */     tmp[6] = this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20;
/* 1601 */     tmp[7] = this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21;
/* 1602 */     tmp[8] = this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22;
/*      */     
/* 1604 */     compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1606 */     this.m00 = tmp_rot[0];
/* 1607 */     this.m01 = tmp_rot[1];
/* 1608 */     this.m02 = tmp_rot[2];
/*      */     
/* 1610 */     this.m10 = tmp_rot[3];
/* 1611 */     this.m11 = tmp_rot[4];
/* 1612 */     this.m12 = tmp_rot[5];
/*      */     
/* 1614 */     this.m20 = tmp_rot[6];
/* 1615 */     this.m21 = tmp_rot[7];
/* 1616 */     this.m22 = tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulNormalize(Matrix3d m1, Matrix3d m2) {
/* 1630 */     double[] tmp = new double[9];
/* 1631 */     double[] tmp_rot = new double[9];
/* 1632 */     double[] tmp_scale = new double[3];
/*      */     
/* 1634 */     tmp[0] = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20;
/* 1635 */     tmp[1] = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21;
/* 1636 */     tmp[2] = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22;
/*      */     
/* 1638 */     tmp[3] = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20;
/* 1639 */     tmp[4] = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21;
/* 1640 */     tmp[5] = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22;
/*      */     
/* 1642 */     tmp[6] = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20;
/* 1643 */     tmp[7] = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21;
/* 1644 */     tmp[8] = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22;
/*      */     
/* 1646 */     compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1648 */     this.m00 = tmp_rot[0];
/* 1649 */     this.m01 = tmp_rot[1];
/* 1650 */     this.m02 = tmp_rot[2];
/*      */     
/* 1652 */     this.m10 = tmp_rot[3];
/* 1653 */     this.m11 = tmp_rot[4];
/* 1654 */     this.m12 = tmp_rot[5];
/*      */     
/* 1656 */     this.m20 = tmp_rot[6];
/* 1657 */     this.m21 = tmp_rot[7];
/* 1658 */     this.m22 = tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulTransposeBoth(Matrix3d m1, Matrix3d m2) {
/* 1670 */     if (this != m1 && this != m2) {
/* 1671 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02;
/* 1672 */       this.m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12;
/* 1673 */       this.m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22;
/*      */       
/* 1675 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02;
/* 1676 */       this.m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12;
/* 1677 */       this.m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22;
/*      */       
/* 1679 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02;
/* 1680 */       this.m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12;
/* 1681 */       this.m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1687 */       double m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02;
/* 1688 */       double m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12;
/* 1689 */       double m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22;
/*      */       
/* 1691 */       double m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02;
/* 1692 */       double m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12;
/* 1693 */       double m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22;
/*      */       
/* 1695 */       double m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02;
/* 1696 */       double m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12;
/* 1697 */       double m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22;
/*      */       
/* 1699 */       this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1700 */       this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1701 */       this.m20 = m20; this.m21 = m21; this.m22 = m22;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulTransposeRight(Matrix3d m1, Matrix3d m2) {
/* 1714 */     if (this != m1 && this != m2) {
/* 1715 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02;
/* 1716 */       this.m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12;
/* 1717 */       this.m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22;
/*      */       
/* 1719 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02;
/* 1720 */       this.m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12;
/* 1721 */       this.m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22;
/*      */       
/* 1723 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02;
/* 1724 */       this.m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12;
/* 1725 */       this.m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1731 */       double m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02;
/* 1732 */       double m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12;
/* 1733 */       double m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22;
/*      */       
/* 1735 */       double m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02;
/* 1736 */       double m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12;
/* 1737 */       double m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22;
/*      */       
/* 1739 */       double m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02;
/* 1740 */       double m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12;
/* 1741 */       double m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22;
/*      */       
/* 1743 */       this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1744 */       this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1745 */       this.m20 = m20; this.m21 = m21; this.m22 = m22;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulTransposeLeft(Matrix3d m1, Matrix3d m2) {
/* 1757 */     if (this != m1 && this != m2) {
/* 1758 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20;
/* 1759 */       this.m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21;
/* 1760 */       this.m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22;
/*      */       
/* 1762 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20;
/* 1763 */       this.m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21;
/* 1764 */       this.m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22;
/*      */       
/* 1766 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20;
/* 1767 */       this.m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21;
/* 1768 */       this.m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1774 */       double m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20;
/* 1775 */       double m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21;
/* 1776 */       double m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22;
/*      */       
/* 1778 */       double m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20;
/* 1779 */       double m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21;
/* 1780 */       double m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22;
/*      */       
/* 1782 */       double m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20;
/* 1783 */       double m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21;
/* 1784 */       double m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22;
/*      */       
/* 1786 */       this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1787 */       this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1788 */       this.m20 = m20; this.m21 = m21; this.m22 = m22;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalize() {
/* 1798 */     double[] tmp_rot = new double[9];
/* 1799 */     double[] tmp_scale = new double[3];
/*      */     
/* 1801 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 1803 */     this.m00 = tmp_rot[0];
/* 1804 */     this.m01 = tmp_rot[1];
/* 1805 */     this.m02 = tmp_rot[2];
/*      */     
/* 1807 */     this.m10 = tmp_rot[3];
/* 1808 */     this.m11 = tmp_rot[4];
/* 1809 */     this.m12 = tmp_rot[5];
/*      */     
/* 1811 */     this.m20 = tmp_rot[6];
/* 1812 */     this.m21 = tmp_rot[7];
/* 1813 */     this.m22 = tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalize(Matrix3d m1) {
/* 1825 */     double[] tmp = new double[9];
/* 1826 */     double[] tmp_rot = new double[9];
/* 1827 */     double[] tmp_scale = new double[3];
/*      */     
/* 1829 */     tmp[0] = m1.m00;
/* 1830 */     tmp[1] = m1.m01;
/* 1831 */     tmp[2] = m1.m02;
/*      */     
/* 1833 */     tmp[3] = m1.m10;
/* 1834 */     tmp[4] = m1.m11;
/* 1835 */     tmp[5] = m1.m12;
/*      */     
/* 1837 */     tmp[6] = m1.m20;
/* 1838 */     tmp[7] = m1.m21;
/* 1839 */     tmp[8] = m1.m22;
/*      */     
/* 1841 */     compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1843 */     this.m00 = tmp_rot[0];
/* 1844 */     this.m01 = tmp_rot[1];
/* 1845 */     this.m02 = tmp_rot[2];
/*      */     
/* 1847 */     this.m10 = tmp_rot[3];
/* 1848 */     this.m11 = tmp_rot[4];
/* 1849 */     this.m12 = tmp_rot[5];
/*      */     
/* 1851 */     this.m20 = tmp_rot[6];
/* 1852 */     this.m21 = tmp_rot[7];
/* 1853 */     this.m22 = tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalizeCP() {
/* 1863 */     double mag = 1.0D / Math.sqrt(this.m00 * this.m00 + this.m10 * this.m10 + this.m20 * this.m20);
/* 1864 */     this.m00 *= mag;
/* 1865 */     this.m10 *= mag;
/* 1866 */     this.m20 *= mag;
/*      */     
/* 1868 */     mag = 1.0D / Math.sqrt(this.m01 * this.m01 + this.m11 * this.m11 + this.m21 * this.m21);
/* 1869 */     this.m01 *= mag;
/* 1870 */     this.m11 *= mag;
/* 1871 */     this.m21 *= mag;
/*      */     
/* 1873 */     this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
/* 1874 */     this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
/* 1875 */     this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalizeCP(Matrix3d m1) {
/* 1886 */     double mag = 1.0D / Math.sqrt(m1.m00 * m1.m00 + m1.m10 * m1.m10 + m1.m20 * m1.m20);
/* 1887 */     m1.m00 *= mag;
/* 1888 */     m1.m10 *= mag;
/* 1889 */     m1.m20 *= mag;
/*      */     
/* 1891 */     mag = 1.0D / Math.sqrt(m1.m01 * m1.m01 + m1.m11 * m1.m11 + m1.m21 * m1.m21);
/* 1892 */     m1.m01 *= mag;
/* 1893 */     m1.m11 *= mag;
/* 1894 */     m1.m21 *= mag;
/*      */     
/* 1896 */     this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
/* 1897 */     this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
/* 1898 */     this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean equals(Matrix3d m1) {
/*      */     try {
/* 1910 */       return (this.m00 == m1.m00 && this.m01 == m1.m01 && this.m02 == m1.m02 && this.m10 == m1.m10 && this.m11 == m1.m11 && this.m12 == m1.m12 && this.m20 == m1.m20 && this.m21 == m1.m21 && this.m22 == m1.m22);
/*      */     }
/*      */     catch (NullPointerException e2) {
/*      */       
/* 1914 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean equals(Object t1) {
/*      */     
/* 1928 */     try { Matrix3d m2 = (Matrix3d)t1;
/* 1929 */       return (this.m00 == m2.m00 && this.m01 == m2.m01 && this.m02 == m2.m02 && this.m10 == m2.m10 && this.m11 == m2.m11 && this.m12 == m2.m12 && this.m20 == m2.m20 && this.m21 == m2.m21 && this.m22 == m2.m22); }
/*      */     
/*      */     catch (ClassCastException e1)
/*      */     
/* 1933 */     { return false; }
/* 1934 */     catch (NullPointerException e2) { return false; }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean epsilonEquals(Matrix3d m1, double epsilon) {
/* 1951 */     double diff = this.m00 - m1.m00;
/* 1952 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1954 */     diff = this.m01 - m1.m01;
/* 1955 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1957 */     diff = this.m02 - m1.m02;
/* 1958 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1960 */     diff = this.m10 - m1.m10;
/* 1961 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1963 */     diff = this.m11 - m1.m11;
/* 1964 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1966 */     diff = this.m12 - m1.m12;
/* 1967 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1969 */     diff = this.m20 - m1.m20;
/* 1970 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1972 */     diff = this.m21 - m1.m21;
/* 1973 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1975 */     diff = this.m22 - m1.m22;
/* 1976 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 1978 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int hashCode() {
/* 1991 */     long bits = 1L;
/* 1992 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m00);
/* 1993 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m01);
/* 1994 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m02);
/* 1995 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m10);
/* 1996 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m11);
/* 1997 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m12);
/* 1998 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m20);
/* 1999 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m21);
/* 2000 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m22);
/* 2001 */     return (int)(bits ^ bits >> 32L);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setZero() {
/* 2010 */     this.m00 = 0.0D;
/* 2011 */     this.m01 = 0.0D;
/* 2012 */     this.m02 = 0.0D;
/*      */     
/* 2014 */     this.m10 = 0.0D;
/* 2015 */     this.m11 = 0.0D;
/* 2016 */     this.m12 = 0.0D;
/*      */     
/* 2018 */     this.m20 = 0.0D;
/* 2019 */     this.m21 = 0.0D;
/* 2020 */     this.m22 = 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate() {
/* 2029 */     this.m00 = -this.m00;
/* 2030 */     this.m01 = -this.m01;
/* 2031 */     this.m02 = -this.m02;
/*      */     
/* 2033 */     this.m10 = -this.m10;
/* 2034 */     this.m11 = -this.m11;
/* 2035 */     this.m12 = -this.m12;
/*      */     
/* 2037 */     this.m20 = -this.m20;
/* 2038 */     this.m21 = -this.m21;
/* 2039 */     this.m22 = -this.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate(Matrix3d m1) {
/* 2050 */     this.m00 = -m1.m00;
/* 2051 */     this.m01 = -m1.m01;
/* 2052 */     this.m02 = -m1.m02;
/*      */     
/* 2054 */     this.m10 = -m1.m10;
/* 2055 */     this.m11 = -m1.m11;
/* 2056 */     this.m12 = -m1.m12;
/*      */     
/* 2058 */     this.m20 = -m1.m20;
/* 2059 */     this.m21 = -m1.m21;
/* 2060 */     this.m22 = -m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transform(Tuple3d t) {
/* 2071 */     double x = this.m00 * t.x + this.m01 * t.y + this.m02 * t.z;
/* 2072 */     double y = this.m10 * t.x + this.m11 * t.y + this.m12 * t.z;
/* 2073 */     double z = this.m20 * t.x + this.m21 * t.y + this.m22 * t.z;
/* 2074 */     t.set(x, y, z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transform(Tuple3d t, Tuple3d result) {
/* 2085 */     double x = this.m00 * t.x + this.m01 * t.y + this.m02 * t.z;
/* 2086 */     double y = this.m10 * t.x + this.m11 * t.y + this.m12 * t.z;
/* 2087 */     result.z = this.m20 * t.x + this.m21 * t.y + this.m22 * t.z;
/* 2088 */     result.x = x;
/* 2089 */     result.y = y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void getScaleRotate(double[] scales, double[] rots) {
/* 2097 */     double[] tmp = new double[9];
/*      */     
/* 2099 */     tmp[0] = this.m00;
/* 2100 */     tmp[1] = this.m01;
/* 2101 */     tmp[2] = this.m02;
/*      */     
/* 2103 */     tmp[3] = this.m10;
/* 2104 */     tmp[4] = this.m11;
/* 2105 */     tmp[5] = this.m12;
/*      */     
/* 2107 */     tmp[6] = this.m20;
/* 2108 */     tmp[7] = this.m21;
/* 2109 */     tmp[8] = this.m22;
/* 2110 */     compute_svd(tmp, scales, rots);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void compute_svd(double[] m, double[] outScale, double[] outRot) {
/* 2118 */     double[] u1 = new double[9];
/* 2119 */     double[] v1 = new double[9];
/* 2120 */     double[] t1 = new double[9];
/* 2121 */     double[] t2 = new double[9];
/*      */     
/* 2123 */     double[] tmp = t1;
/* 2124 */     double[] single_values = t2;
/*      */     
/* 2126 */     double[] rot = new double[9];
/* 2127 */     double[] e = new double[3];
/* 2128 */     double[] scales = new double[3];
/*      */     
/* 2130 */     int negCnt = 0;
/*      */ 
/*      */ 
/*      */     
/*      */     int i;
/*      */ 
/*      */     
/* 2137 */     for (i = 0; i < 9; i++) {
/* 2138 */       rot[i] = m[i];
/*      */     }
/*      */ 
/*      */     
/* 2142 */     if (m[3] * m[3] < 1.110223024E-16D) {
/* 2143 */       u1[0] = 1.0D; u1[1] = 0.0D; u1[2] = 0.0D;
/* 2144 */       u1[3] = 0.0D; u1[4] = 1.0D; u1[5] = 0.0D;
/* 2145 */       u1[6] = 0.0D; u1[7] = 0.0D; u1[8] = 1.0D;
/* 2146 */     } else if (m[0] * m[0] < 1.110223024E-16D) {
/* 2147 */       tmp[0] = m[0];
/* 2148 */       tmp[1] = m[1];
/* 2149 */       tmp[2] = m[2];
/* 2150 */       m[0] = m[3];
/* 2151 */       m[1] = m[4];
/* 2152 */       m[2] = m[5];
/*      */       
/* 2154 */       m[3] = -tmp[0];
/* 2155 */       m[4] = -tmp[1];
/* 2156 */       m[5] = -tmp[2];
/*      */       
/* 2158 */       u1[0] = 0.0D; u1[1] = 1.0D; u1[2] = 0.0D;
/* 2159 */       u1[3] = -1.0D; u1[4] = 0.0D; u1[5] = 0.0D;
/* 2160 */       u1[6] = 0.0D; u1[7] = 0.0D; u1[8] = 1.0D;
/*      */     } else {
/* 2162 */       double g = 1.0D / Math.sqrt(m[0] * m[0] + m[3] * m[3]);
/* 2163 */       double c1 = m[0] * g;
/* 2164 */       double s1 = m[3] * g;
/* 2165 */       tmp[0] = c1 * m[0] + s1 * m[3];
/* 2166 */       tmp[1] = c1 * m[1] + s1 * m[4];
/* 2167 */       tmp[2] = c1 * m[2] + s1 * m[5];
/*      */       
/* 2169 */       m[3] = -s1 * m[0] + c1 * m[3];
/* 2170 */       m[4] = -s1 * m[1] + c1 * m[4];
/* 2171 */       m[5] = -s1 * m[2] + c1 * m[5];
/*      */       
/* 2173 */       m[0] = tmp[0];
/* 2174 */       m[1] = tmp[1];
/* 2175 */       m[2] = tmp[2];
/* 2176 */       u1[0] = c1; u1[1] = s1; u1[2] = 0.0D;
/* 2177 */       u1[3] = -s1; u1[4] = c1; u1[5] = 0.0D;
/* 2178 */       u1[6] = 0.0D; u1[7] = 0.0D; u1[8] = 1.0D;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2183 */     if (m[6] * m[6] >= 1.110223024E-16D) {
/* 2184 */       if (m[0] * m[0] < 1.110223024E-16D) {
/* 2185 */         tmp[0] = m[0];
/* 2186 */         tmp[1] = m[1];
/* 2187 */         tmp[2] = m[2];
/* 2188 */         m[0] = m[6];
/* 2189 */         m[1] = m[7];
/* 2190 */         m[2] = m[8];
/*      */         
/* 2192 */         m[6] = -tmp[0];
/* 2193 */         m[7] = -tmp[1];
/* 2194 */         m[8] = -tmp[2];
/*      */         
/* 2196 */         tmp[0] = u1[0];
/* 2197 */         tmp[1] = u1[1];
/* 2198 */         tmp[2] = u1[2];
/* 2199 */         u1[0] = u1[6];
/* 2200 */         u1[1] = u1[7];
/* 2201 */         u1[2] = u1[8];
/*      */         
/* 2203 */         u1[6] = -tmp[0];
/* 2204 */         u1[7] = -tmp[1];
/* 2205 */         u1[8] = -tmp[2];
/*      */       } else {
/* 2207 */         double g = 1.0D / Math.sqrt(m[0] * m[0] + m[6] * m[6]);
/* 2208 */         double c2 = m[0] * g;
/* 2209 */         double s2 = m[6] * g;
/* 2210 */         tmp[0] = c2 * m[0] + s2 * m[6];
/* 2211 */         tmp[1] = c2 * m[1] + s2 * m[7];
/* 2212 */         tmp[2] = c2 * m[2] + s2 * m[8];
/*      */         
/* 2214 */         m[6] = -s2 * m[0] + c2 * m[6];
/* 2215 */         m[7] = -s2 * m[1] + c2 * m[7];
/* 2216 */         m[8] = -s2 * m[2] + c2 * m[8];
/* 2217 */         m[0] = tmp[0];
/* 2218 */         m[1] = tmp[1];
/* 2219 */         m[2] = tmp[2];
/*      */         
/* 2221 */         tmp[0] = c2 * u1[0];
/* 2222 */         tmp[1] = c2 * u1[1];
/* 2223 */         u1[2] = s2;
/*      */         
/* 2225 */         tmp[6] = -u1[0] * s2;
/* 2226 */         tmp[7] = -u1[1] * s2;
/* 2227 */         u1[8] = c2;
/* 2228 */         u1[0] = tmp[0];
/* 2229 */         u1[1] = tmp[1];
/* 2230 */         u1[6] = tmp[6];
/* 2231 */         u1[7] = tmp[7];
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 2236 */     if (m[2] * m[2] < 1.110223024E-16D) {
/* 2237 */       v1[0] = 1.0D; v1[1] = 0.0D; v1[2] = 0.0D;
/* 2238 */       v1[3] = 0.0D; v1[4] = 1.0D; v1[5] = 0.0D;
/* 2239 */       v1[6] = 0.0D; v1[7] = 0.0D; v1[8] = 1.0D;
/* 2240 */     } else if (m[1] * m[1] < 1.110223024E-16D) {
/* 2241 */       tmp[2] = m[2];
/* 2242 */       tmp[5] = m[5];
/* 2243 */       tmp[8] = m[8];
/* 2244 */       m[2] = -m[1];
/* 2245 */       m[5] = -m[4];
/* 2246 */       m[8] = -m[7];
/*      */       
/* 2248 */       m[1] = tmp[2];
/* 2249 */       m[4] = tmp[5];
/* 2250 */       m[7] = tmp[8];
/*      */       
/* 2252 */       v1[0] = 1.0D; v1[1] = 0.0D; v1[2] = 0.0D;
/* 2253 */       v1[3] = 0.0D; v1[4] = 0.0D; v1[5] = -1.0D;
/* 2254 */       v1[6] = 0.0D; v1[7] = 1.0D; v1[8] = 0.0D;
/*      */     } else {
/* 2256 */       double g = 1.0D / Math.sqrt(m[1] * m[1] + m[2] * m[2]);
/* 2257 */       double c3 = m[1] * g;
/* 2258 */       double s3 = m[2] * g;
/* 2259 */       tmp[1] = c3 * m[1] + s3 * m[2];
/* 2260 */       m[2] = -s3 * m[1] + c3 * m[2];
/* 2261 */       m[1] = tmp[1];
/*      */       
/* 2263 */       tmp[4] = c3 * m[4] + s3 * m[5];
/* 2264 */       m[5] = -s3 * m[4] + c3 * m[5];
/* 2265 */       m[4] = tmp[4];
/*      */       
/* 2267 */       tmp[7] = c3 * m[7] + s3 * m[8];
/* 2268 */       m[8] = -s3 * m[7] + c3 * m[8];
/* 2269 */       m[7] = tmp[7];
/*      */       
/* 2271 */       v1[0] = 1.0D; v1[1] = 0.0D; v1[2] = 0.0D;
/* 2272 */       v1[3] = 0.0D; v1[4] = c3; v1[5] = -s3;
/* 2273 */       v1[6] = 0.0D; v1[7] = s3; v1[8] = c3;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2278 */     if (m[7] * m[7] >= 1.110223024E-16D) {
/* 2279 */       if (m[4] * m[4] < 1.110223024E-16D) {
/* 2280 */         tmp[3] = m[3];
/* 2281 */         tmp[4] = m[4];
/* 2282 */         tmp[5] = m[5];
/* 2283 */         m[3] = m[6];
/* 2284 */         m[4] = m[7];
/* 2285 */         m[5] = m[8];
/*      */         
/* 2287 */         m[6] = -tmp[3];
/* 2288 */         m[7] = -tmp[4];
/* 2289 */         m[8] = -tmp[5];
/*      */         
/* 2291 */         tmp[3] = u1[3];
/* 2292 */         tmp[4] = u1[4];
/* 2293 */         tmp[5] = u1[5];
/* 2294 */         u1[3] = u1[6];
/* 2295 */         u1[4] = u1[7];
/* 2296 */         u1[5] = u1[8];
/*      */         
/* 2298 */         u1[6] = -tmp[3];
/* 2299 */         u1[7] = -tmp[4];
/* 2300 */         u1[8] = -tmp[5];
/*      */       } else {
/*      */         
/* 2303 */         double g = 1.0D / Math.sqrt(m[4] * m[4] + m[7] * m[7]);
/* 2304 */         double c4 = m[4] * g;
/* 2305 */         double s4 = m[7] * g;
/* 2306 */         tmp[3] = c4 * m[3] + s4 * m[6];
/* 2307 */         m[6] = -s4 * m[3] + c4 * m[6];
/* 2308 */         m[3] = tmp[3];
/*      */         
/* 2310 */         tmp[4] = c4 * m[4] + s4 * m[7];
/* 2311 */         m[7] = -s4 * m[4] + c4 * m[7];
/* 2312 */         m[4] = tmp[4];
/*      */         
/* 2314 */         tmp[5] = c4 * m[5] + s4 * m[8];
/* 2315 */         m[8] = -s4 * m[5] + c4 * m[8];
/* 2316 */         m[5] = tmp[5];
/*      */         
/* 2318 */         tmp[3] = c4 * u1[3] + s4 * u1[6];
/* 2319 */         u1[6] = -s4 * u1[3] + c4 * u1[6];
/* 2320 */         u1[3] = tmp[3];
/*      */         
/* 2322 */         tmp[4] = c4 * u1[4] + s4 * u1[7];
/* 2323 */         u1[7] = -s4 * u1[4] + c4 * u1[7];
/* 2324 */         u1[4] = tmp[4];
/*      */         
/* 2326 */         tmp[5] = c4 * u1[5] + s4 * u1[8];
/* 2327 */         u1[8] = -s4 * u1[5] + c4 * u1[8];
/* 2328 */         u1[5] = tmp[5];
/*      */       } 
/*      */     }
/* 2331 */     single_values[0] = m[0];
/* 2332 */     single_values[1] = m[4];
/* 2333 */     single_values[2] = m[8];
/* 2334 */     e[0] = m[1];
/* 2335 */     e[1] = m[5];
/*      */     
/* 2337 */     if (e[0] * e[0] >= 1.110223024E-16D || e[1] * e[1] >= 1.110223024E-16D)
/*      */     {
/*      */       
/* 2340 */       compute_qr(single_values, e, u1, v1);
/*      */     }
/*      */     
/* 2343 */     scales[0] = single_values[0];
/* 2344 */     scales[1] = single_values[1];
/* 2345 */     scales[2] = single_values[2];
/*      */ 
/*      */ 
/*      */     
/* 2349 */     if (almostEqual(Math.abs(scales[0]), 1.0D) && 
/* 2350 */       almostEqual(Math.abs(scales[1]), 1.0D) && 
/* 2351 */       almostEqual(Math.abs(scales[2]), 1.0D)) {
/*      */ 
/*      */       
/* 2354 */       for (i = 0; i < 3; i++) {
/* 2355 */         if (scales[i] < 0.0D)
/* 2356 */           negCnt++; 
/*      */       } 
/* 2358 */       if (negCnt == 0 || negCnt == 2) {
/*      */         
/* 2360 */         outScale[2] = 1.0D; outScale[1] = 1.0D; outScale[0] = 1.0D;
/* 2361 */         for (i = 0; i < 9; i++) {
/* 2362 */           outRot[i] = rot[i];
/*      */         }
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */     
/* 2369 */     transpose_mat(u1, t1);
/* 2370 */     transpose_mat(v1, t2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2384 */     svdReorder(m, t1, t2, scales, outRot, outScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void svdReorder(double[] m, double[] t1, double[] t2, double[] scales, double[] outRot, double[] outScale) {
/* 2391 */     int[] out = new int[3];
/* 2392 */     int[] in = new int[3];
/*      */     
/* 2394 */     double[] mag = new double[3];
/* 2395 */     double[] rot = new double[9];
/*      */ 
/*      */ 
/*      */     
/* 2399 */     if (scales[0] < 0.0D) {
/* 2400 */       scales[0] = -scales[0];
/* 2401 */       t2[0] = -t2[0];
/* 2402 */       t2[1] = -t2[1];
/* 2403 */       t2[2] = -t2[2];
/*      */     } 
/* 2405 */     if (scales[1] < 0.0D) {
/* 2406 */       scales[1] = -scales[1];
/* 2407 */       t2[3] = -t2[3];
/* 2408 */       t2[4] = -t2[4];
/* 2409 */       t2[5] = -t2[5];
/*      */     } 
/* 2411 */     if (scales[2] < 0.0D) {
/* 2412 */       scales[2] = -scales[2];
/* 2413 */       t2[6] = -t2[6];
/* 2414 */       t2[7] = -t2[7];
/* 2415 */       t2[8] = -t2[8];
/*      */     } 
/*      */     
/* 2418 */     mat_mul(t1, t2, rot);
/*      */ 
/*      */     
/* 2421 */     if (almostEqual(Math.abs(scales[0]), Math.abs(scales[1])) && 
/* 2422 */       almostEqual(Math.abs(scales[1]), Math.abs(scales[2]))) {
/* 2423 */       int i; for (i = 0; i < 9; i++) {
/* 2424 */         outRot[i] = rot[i];
/*      */       }
/* 2426 */       for (i = 0; i < 3; i++) {
/* 2427 */         outScale[i] = scales[i];
/*      */       }
/*      */     } else {
/*      */       int in0, in1, in2;
/*      */ 
/*      */       
/* 2433 */       if (scales[0] > scales[1]) {
/* 2434 */         if (scales[0] > scales[2]) {
/* 2435 */           if (scales[2] > scales[1]) {
/* 2436 */             out[0] = 0; out[1] = 2; out[2] = 1;
/*      */           } else {
/* 2438 */             out[0] = 0; out[1] = 1; out[2] = 2;
/*      */           } 
/*      */         } else {
/* 2441 */           out[0] = 2; out[1] = 0; out[2] = 1;
/*      */         }
/*      */       
/* 2444 */       } else if (scales[1] > scales[2]) {
/* 2445 */         if (scales[2] > scales[0]) {
/* 2446 */           out[0] = 1; out[1] = 2; out[2] = 0;
/*      */         } else {
/* 2448 */           out[0] = 1; out[1] = 0; out[2] = 2;
/*      */         } 
/*      */       } else {
/* 2451 */         out[0] = 2; out[1] = 1; out[2] = 0;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2463 */       mag[0] = m[0] * m[0] + m[1] * m[1] + m[2] * m[2];
/* 2464 */       mag[1] = m[3] * m[3] + m[4] * m[4] + m[5] * m[5];
/* 2465 */       mag[2] = m[6] * m[6] + m[7] * m[7] + m[8] * m[8];
/*      */       
/* 2467 */       if (mag[0] > mag[1]) {
/* 2468 */         if (mag[0] > mag[2]) {
/* 2469 */           if (mag[2] > mag[1]) {
/*      */             
/* 2471 */             in0 = 0; in2 = 1; in1 = 2;
/*      */           } else {
/*      */             
/* 2474 */             in0 = 0; in1 = 1; in2 = 2;
/*      */           } 
/*      */         } else {
/*      */           
/* 2478 */           in2 = 0; in0 = 1; in1 = 2;
/*      */         }
/*      */       
/* 2481 */       } else if (mag[1] > mag[2]) {
/* 2482 */         if (mag[2] > mag[0]) {
/*      */           
/* 2484 */           in1 = 0; in2 = 1; in0 = 2;
/*      */         } else {
/*      */           
/* 2487 */           in1 = 0; in0 = 1; in2 = 2;
/*      */         } 
/*      */       } else {
/*      */         
/* 2491 */         in2 = 0; in1 = 1; in0 = 2;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2496 */       int index = out[in0];
/* 2497 */       outScale[0] = scales[index];
/*      */       
/* 2499 */       index = out[in1];
/* 2500 */       outScale[1] = scales[index];
/*      */       
/* 2502 */       index = out[in2];
/* 2503 */       outScale[2] = scales[index];
/*      */ 
/*      */       
/* 2506 */       index = out[in0];
/* 2507 */       outRot[0] = rot[index];
/*      */       
/* 2509 */       index = out[in0] + 3;
/* 2510 */       outRot[3] = rot[index];
/*      */       
/* 2512 */       index = out[in0] + 6;
/* 2513 */       outRot[6] = rot[index];
/*      */       
/* 2515 */       index = out[in1];
/* 2516 */       outRot[1] = rot[index];
/*      */       
/* 2518 */       index = out[in1] + 3;
/* 2519 */       outRot[4] = rot[index];
/*      */       
/* 2521 */       index = out[in1] + 6;
/* 2522 */       outRot[7] = rot[index];
/*      */       
/* 2524 */       index = out[in2];
/* 2525 */       outRot[2] = rot[index];
/*      */       
/* 2527 */       index = out[in2] + 3;
/* 2528 */       outRot[5] = rot[index];
/*      */       
/* 2530 */       index = out[in2] + 6;
/* 2531 */       outRot[8] = rot[index];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static int compute_qr(double[] s, double[] e, double[] u, double[] v) {
/* 2540 */     double[] cosl = new double[2];
/* 2541 */     double[] cosr = new double[2];
/* 2542 */     double[] sinl = new double[2];
/* 2543 */     double[] sinr = new double[2];
/* 2544 */     double[] m = new double[9];
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2549 */     int MAX_INTERATIONS = 10;
/* 2550 */     double CONVERGE_TOL = 4.89E-15D;
/*      */     
/* 2552 */     double c_b48 = 1.0D;
/* 2553 */     double c_b71 = -1.0D;
/*      */     
/* 2555 */     boolean converged = false;
/*      */ 
/*      */     
/* 2558 */     int first = 1;
/*      */     
/* 2560 */     if (Math.abs(e[1]) < 4.89E-15D || Math.abs(e[0]) < 4.89E-15D) converged = true;
/*      */     
/* 2562 */     for (int k = 0; k < 10 && !converged; k++) {
/* 2563 */       double shift = compute_shift(s[1], e[1], s[2]);
/* 2564 */       double f = (Math.abs(s[0]) - shift) * (d_sign(c_b48, s[0]) + shift / s[0]);
/* 2565 */       double g = e[0];
/* 2566 */       double r = compute_rot(f, g, sinr, cosr, 0, first);
/* 2567 */       f = cosr[0] * s[0] + sinr[0] * e[0];
/* 2568 */       e[0] = cosr[0] * e[0] - sinr[0] * s[0];
/* 2569 */       g = sinr[0] * s[1];
/* 2570 */       s[1] = cosr[0] * s[1];
/*      */       
/* 2572 */       r = compute_rot(f, g, sinl, cosl, 0, first);
/* 2573 */       first = 0;
/* 2574 */       s[0] = r;
/* 2575 */       f = cosl[0] * e[0] + sinl[0] * s[1];
/* 2576 */       s[1] = cosl[0] * s[1] - sinl[0] * e[0];
/* 2577 */       g = sinl[0] * e[1];
/* 2578 */       e[1] = cosl[0] * e[1];
/*      */       
/* 2580 */       r = compute_rot(f, g, sinr, cosr, 1, first);
/* 2581 */       e[0] = r;
/* 2582 */       f = cosr[1] * s[1] + sinr[1] * e[1];
/* 2583 */       e[1] = cosr[1] * e[1] - sinr[1] * s[1];
/* 2584 */       g = sinr[1] * s[2];
/* 2585 */       s[2] = cosr[1] * s[2];
/*      */       
/* 2587 */       r = compute_rot(f, g, sinl, cosl, 1, first);
/* 2588 */       s[1] = r;
/* 2589 */       f = cosl[1] * e[1] + sinl[1] * s[2];
/* 2590 */       s[2] = cosl[1] * s[2] - sinl[1] * e[1];
/* 2591 */       e[1] = f;
/*      */ 
/*      */       
/* 2594 */       double utemp = u[0];
/* 2595 */       u[0] = cosl[0] * utemp + sinl[0] * u[3];
/* 2596 */       u[3] = -sinl[0] * utemp + cosl[0] * u[3];
/* 2597 */       utemp = u[1];
/* 2598 */       u[1] = cosl[0] * utemp + sinl[0] * u[4];
/* 2599 */       u[4] = -sinl[0] * utemp + cosl[0] * u[4];
/* 2600 */       utemp = u[2];
/* 2601 */       u[2] = cosl[0] * utemp + sinl[0] * u[5];
/* 2602 */       u[5] = -sinl[0] * utemp + cosl[0] * u[5];
/*      */       
/* 2604 */       utemp = u[3];
/* 2605 */       u[3] = cosl[1] * utemp + sinl[1] * u[6];
/* 2606 */       u[6] = -sinl[1] * utemp + cosl[1] * u[6];
/* 2607 */       utemp = u[4];
/* 2608 */       u[4] = cosl[1] * utemp + sinl[1] * u[7];
/* 2609 */       u[7] = -sinl[1] * utemp + cosl[1] * u[7];
/* 2610 */       utemp = u[5];
/* 2611 */       u[5] = cosl[1] * utemp + sinl[1] * u[8];
/* 2612 */       u[8] = -sinl[1] * utemp + cosl[1] * u[8];
/*      */ 
/*      */ 
/*      */       
/* 2616 */       double vtemp = v[0];
/* 2617 */       v[0] = cosr[0] * vtemp + sinr[0] * v[1];
/* 2618 */       v[1] = -sinr[0] * vtemp + cosr[0] * v[1];
/* 2619 */       vtemp = v[3];
/* 2620 */       v[3] = cosr[0] * vtemp + sinr[0] * v[4];
/* 2621 */       v[4] = -sinr[0] * vtemp + cosr[0] * v[4];
/* 2622 */       vtemp = v[6];
/* 2623 */       v[6] = cosr[0] * vtemp + sinr[0] * v[7];
/* 2624 */       v[7] = -sinr[0] * vtemp + cosr[0] * v[7];
/*      */       
/* 2626 */       vtemp = v[1];
/* 2627 */       v[1] = cosr[1] * vtemp + sinr[1] * v[2];
/* 2628 */       v[2] = -sinr[1] * vtemp + cosr[1] * v[2];
/* 2629 */       vtemp = v[4];
/* 2630 */       v[4] = cosr[1] * vtemp + sinr[1] * v[5];
/* 2631 */       v[5] = -sinr[1] * vtemp + cosr[1] * v[5];
/* 2632 */       vtemp = v[7];
/* 2633 */       v[7] = cosr[1] * vtemp + sinr[1] * v[8];
/* 2634 */       v[8] = -sinr[1] * vtemp + cosr[1] * v[8];
/*      */ 
/*      */       
/* 2637 */       m[0] = s[0]; m[1] = e[0]; m[2] = 0.0D;
/* 2638 */       m[3] = 0.0D; m[4] = s[1]; m[5] = e[1];
/* 2639 */       m[6] = 0.0D; m[7] = 0.0D; m[8] = s[2];
/*      */       
/* 2641 */       if (Math.abs(e[1]) < 4.89E-15D || Math.abs(e[0]) < 4.89E-15D) converged = true;
/*      */     
/*      */     } 
/* 2644 */     if (Math.abs(e[1]) < 4.89E-15D) {
/* 2645 */       compute_2X2(s[0], e[0], s[1], s, sinl, cosl, sinr, cosr, 0);
/*      */       
/* 2647 */       double utemp = u[0];
/* 2648 */       u[0] = cosl[0] * utemp + sinl[0] * u[3];
/* 2649 */       u[3] = -sinl[0] * utemp + cosl[0] * u[3];
/* 2650 */       utemp = u[1];
/* 2651 */       u[1] = cosl[0] * utemp + sinl[0] * u[4];
/* 2652 */       u[4] = -sinl[0] * utemp + cosl[0] * u[4];
/* 2653 */       utemp = u[2];
/* 2654 */       u[2] = cosl[0] * utemp + sinl[0] * u[5];
/* 2655 */       u[5] = -sinl[0] * utemp + cosl[0] * u[5];
/*      */ 
/*      */ 
/*      */       
/* 2659 */       double vtemp = v[0];
/* 2660 */       v[0] = cosr[0] * vtemp + sinr[0] * v[1];
/* 2661 */       v[1] = -sinr[0] * vtemp + cosr[0] * v[1];
/* 2662 */       vtemp = v[3];
/* 2663 */       v[3] = cosr[0] * vtemp + sinr[0] * v[4];
/* 2664 */       v[4] = -sinr[0] * vtemp + cosr[0] * v[4];
/* 2665 */       vtemp = v[6];
/* 2666 */       v[6] = cosr[0] * vtemp + sinr[0] * v[7];
/* 2667 */       v[7] = -sinr[0] * vtemp + cosr[0] * v[7];
/*      */     } else {
/* 2669 */       compute_2X2(s[1], e[1], s[2], s, sinl, cosl, sinr, cosr, 1);
/*      */       
/* 2671 */       double utemp = u[3];
/* 2672 */       u[3] = cosl[0] * utemp + sinl[0] * u[6];
/* 2673 */       u[6] = -sinl[0] * utemp + cosl[0] * u[6];
/* 2674 */       utemp = u[4];
/* 2675 */       u[4] = cosl[0] * utemp + sinl[0] * u[7];
/* 2676 */       u[7] = -sinl[0] * utemp + cosl[0] * u[7];
/* 2677 */       utemp = u[5];
/* 2678 */       u[5] = cosl[0] * utemp + sinl[0] * u[8];
/* 2679 */       u[8] = -sinl[0] * utemp + cosl[0] * u[8];
/*      */ 
/*      */ 
/*      */       
/* 2683 */       double vtemp = v[1];
/* 2684 */       v[1] = cosr[0] * vtemp + sinr[0] * v[2];
/* 2685 */       v[2] = -sinr[0] * vtemp + cosr[0] * v[2];
/* 2686 */       vtemp = v[4];
/* 2687 */       v[4] = cosr[0] * vtemp + sinr[0] * v[5];
/* 2688 */       v[5] = -sinr[0] * vtemp + cosr[0] * v[5];
/* 2689 */       vtemp = v[7];
/* 2690 */       v[7] = cosr[0] * vtemp + sinr[0] * v[8];
/* 2691 */       v[8] = -sinr[0] * vtemp + cosr[0] * v[8];
/*      */     } 
/*      */     
/* 2694 */     return 0;
/*      */   }
/*      */   static double max(double a, double b) {
/* 2697 */     if (a > b) {
/* 2698 */       return a;
/*      */     }
/* 2700 */     return b;
/*      */   }
/*      */   static double min(double a, double b) {
/* 2703 */     if (a < b) {
/* 2704 */       return a;
/*      */     }
/* 2706 */     return b;
/*      */   }
/*      */   
/*      */   static double d_sign(double a, double b) {
/* 2710 */     double x = (a >= 0.0D) ? a : -a;
/* 2711 */     return (b >= 0.0D) ? x : -x;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static double compute_shift(double f, double g, double h) {
/* 2719 */     double ssmin, fa = Math.abs(f);
/* 2720 */     double ga = Math.abs(g);
/* 2721 */     double ha = Math.abs(h);
/* 2722 */     double fhmn = min(fa, ha);
/* 2723 */     double fhmx = max(fa, ha);
/* 2724 */     if (fhmn == 0.0D) {
/* 2725 */       ssmin = 0.0D;
/* 2726 */       if (fhmx != 0.0D)
/*      */       {
/* 2728 */         double d = min(fhmx, ga) / max(fhmx, ga);
/*      */       }
/*      */     }
/* 2731 */     else if (ga < fhmx) {
/* 2732 */       double as = fhmn / fhmx + 1.0D;
/* 2733 */       double at = (fhmx - fhmn) / fhmx;
/* 2734 */       double d__1 = ga / fhmx;
/* 2735 */       double au = d__1 * d__1;
/* 2736 */       double c = 2.0D / (Math.sqrt(as * as + au) + Math.sqrt(at * at + au));
/* 2737 */       ssmin = fhmn * c;
/*      */     } else {
/* 2739 */       double au = fhmx / ga;
/* 2740 */       if (au == 0.0D) {
/* 2741 */         ssmin = fhmn * fhmx / ga;
/*      */       } else {
/* 2743 */         double as = fhmn / fhmx + 1.0D;
/* 2744 */         double at = (fhmx - fhmn) / fhmx;
/* 2745 */         double d__1 = as * au;
/* 2746 */         double d__2 = at * au;
/* 2747 */         double c = 1.0D / (Math.sqrt(d__1 * d__1 + 1.0D) + Math.sqrt(d__2 * d__2 + 1.0D));
/* 2748 */         ssmin = fhmn * c * au;
/* 2749 */         ssmin += ssmin;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2754 */     return ssmin;
/*      */   }
/*      */   
/*      */   static int compute_2X2(double f, double g, double h, double[] single_values, double[] snl, double[] csl, double[] snr, double[] csr, int index) {
/*      */     boolean swap;
/* 2759 */     double c_b3 = 2.0D;
/* 2760 */     double c_b4 = 1.0D;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2772 */     double ssmax = single_values[0];
/* 2773 */     double ssmin = single_values[1];
/* 2774 */     double clt = 0.0D;
/* 2775 */     double crt = 0.0D;
/* 2776 */     double slt = 0.0D;
/* 2777 */     double srt = 0.0D;
/* 2778 */     double tsign = 0.0D;
/*      */     
/* 2780 */     double ft = f;
/* 2781 */     double fa = Math.abs(ft);
/* 2782 */     double ht = h;
/* 2783 */     double ha = Math.abs(h);
/*      */     
/* 2785 */     int pmax = 1;
/* 2786 */     if (ha > fa) {
/* 2787 */       swap = true;
/*      */     } else {
/* 2789 */       swap = false;
/*      */     } 
/* 2791 */     if (swap) {
/* 2792 */       pmax = 3;
/* 2793 */       double temp = ft;
/* 2794 */       ft = ht;
/* 2795 */       ht = temp;
/* 2796 */       temp = fa;
/* 2797 */       fa = ha;
/* 2798 */       ha = temp;
/*      */     } 
/*      */     
/* 2801 */     double gt = g;
/* 2802 */     double ga = Math.abs(gt);
/* 2803 */     if (ga == 0.0D) {
/*      */       
/* 2805 */       single_values[1] = ha;
/* 2806 */       single_values[0] = fa;
/* 2807 */       clt = 1.0D;
/* 2808 */       crt = 1.0D;
/* 2809 */       slt = 0.0D;
/* 2810 */       srt = 0.0D;
/*      */     } else {
/* 2812 */       boolean gasmal = true;
/*      */       
/* 2814 */       if (ga > fa) {
/* 2815 */         pmax = 2;
/* 2816 */         if (fa / ga < 1.110223024E-16D) {
/*      */           
/* 2818 */           gasmal = false;
/* 2819 */           ssmax = ga;
/* 2820 */           if (ha > 1.0D) {
/* 2821 */             ssmin = fa / ga / ha;
/*      */           } else {
/* 2823 */             ssmin = fa / ga * ha;
/*      */           } 
/* 2825 */           clt = 1.0D;
/* 2826 */           slt = ht / gt;
/* 2827 */           srt = 1.0D;
/* 2828 */           crt = ft / gt;
/*      */         } 
/*      */       } 
/* 2831 */       if (gasmal) {
/*      */         
/* 2833 */         double l, r, d = fa - ha;
/* 2834 */         if (d == fa) {
/*      */           
/* 2836 */           l = 1.0D;
/*      */         } else {
/* 2838 */           l = d / fa;
/*      */         } 
/*      */         
/* 2841 */         double m = gt / ft;
/*      */         
/* 2843 */         double t = 2.0D - l;
/*      */         
/* 2845 */         double mm = m * m;
/* 2846 */         double tt = t * t;
/* 2847 */         double s = Math.sqrt(tt + mm);
/*      */         
/* 2849 */         if (l == 0.0D) {
/* 2850 */           r = Math.abs(m);
/*      */         } else {
/* 2852 */           r = Math.sqrt(l * l + mm);
/*      */         } 
/*      */         
/* 2855 */         double a = (s + r) * 0.5D;
/*      */         
/* 2857 */         if (ga > fa) {
/* 2858 */           pmax = 2;
/* 2859 */           if (fa / ga < 1.110223024E-16D) {
/*      */             
/* 2861 */             gasmal = false;
/* 2862 */             ssmax = ga;
/* 2863 */             if (ha > 1.0D) {
/* 2864 */               ssmin = fa / ga / ha;
/*      */             } else {
/* 2866 */               ssmin = fa / ga * ha;
/*      */             } 
/* 2868 */             clt = 1.0D;
/* 2869 */             slt = ht / gt;
/* 2870 */             srt = 1.0D;
/* 2871 */             crt = ft / gt;
/*      */           } 
/*      */         } 
/* 2874 */         if (gasmal) {
/*      */           
/* 2876 */           d = fa - ha;
/* 2877 */           if (d == fa) {
/*      */             
/* 2879 */             l = 1.0D;
/*      */           } else {
/* 2881 */             l = d / fa;
/*      */           } 
/*      */           
/* 2884 */           m = gt / ft;
/*      */           
/* 2886 */           t = 2.0D - l;
/*      */           
/* 2888 */           mm = m * m;
/* 2889 */           tt = t * t;
/* 2890 */           s = Math.sqrt(tt + mm);
/*      */           
/* 2892 */           if (l == 0.0D) {
/* 2893 */             r = Math.abs(m);
/*      */           } else {
/* 2895 */             r = Math.sqrt(l * l + mm);
/*      */           } 
/*      */           
/* 2898 */           a = (s + r) * 0.5D;
/*      */ 
/*      */           
/* 2901 */           ssmin = ha / a;
/* 2902 */           ssmax = fa * a;
/* 2903 */           if (mm == 0.0D) {
/*      */             
/* 2905 */             if (l == 0.0D) {
/* 2906 */               t = d_sign(c_b3, ft) * d_sign(c_b4, gt);
/*      */             } else {
/* 2908 */               t = gt / d_sign(d, ft) + m / t;
/*      */             } 
/*      */           } else {
/* 2911 */             t = (m / (s + t) + m / (r + l)) * (a + 1.0D);
/*      */           } 
/* 2913 */           l = Math.sqrt(t * t + 4.0D);
/* 2914 */           crt = 2.0D / l;
/* 2915 */           srt = t / l;
/* 2916 */           clt = (crt + srt * m) / a;
/* 2917 */           slt = ht / ft * srt / a;
/*      */         } 
/*      */       } 
/* 2920 */       if (swap) {
/* 2921 */         csl[0] = srt;
/* 2922 */         snl[0] = crt;
/* 2923 */         csr[0] = slt;
/* 2924 */         snr[0] = clt;
/*      */       } else {
/* 2926 */         csl[0] = clt;
/* 2927 */         snl[0] = slt;
/* 2928 */         csr[0] = crt;
/* 2929 */         snr[0] = srt;
/*      */       } 
/*      */       
/* 2932 */       if (pmax == 1) {
/* 2933 */         tsign = d_sign(c_b4, csr[0]) * d_sign(c_b4, csl[0]) * d_sign(c_b4, f);
/*      */       }
/* 2935 */       if (pmax == 2) {
/* 2936 */         tsign = d_sign(c_b4, snr[0]) * d_sign(c_b4, csl[0]) * d_sign(c_b4, g);
/*      */       }
/* 2938 */       if (pmax == 3) {
/* 2939 */         tsign = d_sign(c_b4, snr[0]) * d_sign(c_b4, snl[0]) * d_sign(c_b4, h);
/*      */       }
/* 2941 */       single_values[index] = d_sign(ssmax, tsign);
/* 2942 */       double d__1 = tsign * d_sign(c_b4, f) * d_sign(c_b4, h);
/* 2943 */       single_values[index + 1] = d_sign(ssmin, d__1);
/*      */     } 
/*      */ 
/*      */     
/* 2947 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static double compute_rot(double f, double g, double[] sin, double[] cos, int index, int first) {
/* 2958 */     double cs, sn, r, safmn2 = 2.002083095183101E-146D;
/* 2959 */     double safmx2 = 4.994797680505588E145D;
/*      */     
/* 2961 */     if (g == 0.0D) {
/* 2962 */       cs = 1.0D;
/* 2963 */       sn = 0.0D;
/* 2964 */       r = f;
/* 2965 */     } else if (f == 0.0D) {
/* 2966 */       cs = 0.0D;
/* 2967 */       sn = 1.0D;
/* 2968 */       r = g;
/*      */     } else {
/* 2970 */       double f1 = f;
/* 2971 */       double g1 = g;
/* 2972 */       double scale = max(Math.abs(f1), Math.abs(g1));
/* 2973 */       if (scale >= 4.994797680505588E145D) {
/* 2974 */         int count = 0;
/* 2975 */         while (scale >= 4.994797680505588E145D) {
/* 2976 */           count++;
/* 2977 */           f1 *= 2.002083095183101E-146D;
/* 2978 */           g1 *= 2.002083095183101E-146D;
/* 2979 */           scale = max(Math.abs(f1), Math.abs(g1));
/*      */         } 
/* 2981 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 2982 */         cs = f1 / r;
/* 2983 */         sn = g1 / r;
/* 2984 */         int i__1 = count;
/* 2985 */         for (int i = 1; i <= count; i++) {
/* 2986 */           r *= 4.994797680505588E145D;
/*      */         }
/* 2988 */       } else if (scale <= 2.002083095183101E-146D) {
/* 2989 */         int count = 0;
/* 2990 */         while (scale <= 2.002083095183101E-146D) {
/* 2991 */           count++;
/* 2992 */           f1 *= 4.994797680505588E145D;
/* 2993 */           g1 *= 4.994797680505588E145D;
/* 2994 */           scale = max(Math.abs(f1), Math.abs(g1));
/*      */         } 
/* 2996 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 2997 */         cs = f1 / r;
/* 2998 */         sn = g1 / r;
/* 2999 */         int i__1 = count;
/* 3000 */         for (int i = 1; i <= count; i++) {
/* 3001 */           r *= 2.002083095183101E-146D;
/*      */         }
/*      */       } else {
/* 3004 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 3005 */         cs = f1 / r;
/* 3006 */         sn = g1 / r;
/*      */       } 
/* 3008 */       if (Math.abs(f) > Math.abs(g) && cs < 0.0D) {
/* 3009 */         cs = -cs;
/* 3010 */         sn = -sn;
/* 3011 */         r = -r;
/*      */       } 
/*      */     } 
/* 3014 */     sin[index] = sn;
/* 3015 */     cos[index] = cs;
/* 3016 */     return r;
/*      */   }
/*      */ 
/*      */   
/*      */   static void print_mat(double[] mat) {
/* 3021 */     for (int i = 0; i < 3; i++) {
/* 3022 */       System.out.println(mat[i * 3 + 0] + " " + mat[i * 3 + 1] + " " + mat[i * 3 + 2] + "\n");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static void print_det(double[] mat) {
/* 3029 */     double det = mat[0] * mat[4] * mat[8] + mat[1] * mat[5] * mat[6] + mat[2] * mat[3] * mat[7] - mat[2] * mat[4] * mat[6] - mat[0] * mat[5] * mat[7] - mat[1] * mat[3] * mat[8];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3035 */     System.out.println("det= " + det);
/*      */   }
/*      */   
/*      */   static void mat_mul(double[] m1, double[] m2, double[] m3) {
/* 3039 */     double[] tmp = new double[9];
/*      */     
/* 3041 */     tmp[0] = m1[0] * m2[0] + m1[1] * m2[3] + m1[2] * m2[6];
/* 3042 */     tmp[1] = m1[0] * m2[1] + m1[1] * m2[4] + m1[2] * m2[7];
/* 3043 */     tmp[2] = m1[0] * m2[2] + m1[1] * m2[5] + m1[2] * m2[8];
/*      */     
/* 3045 */     tmp[3] = m1[3] * m2[0] + m1[4] * m2[3] + m1[5] * m2[6];
/* 3046 */     tmp[4] = m1[3] * m2[1] + m1[4] * m2[4] + m1[5] * m2[7];
/* 3047 */     tmp[5] = m1[3] * m2[2] + m1[4] * m2[5] + m1[5] * m2[8];
/*      */     
/* 3049 */     tmp[6] = m1[6] * m2[0] + m1[7] * m2[3] + m1[8] * m2[6];
/* 3050 */     tmp[7] = m1[6] * m2[1] + m1[7] * m2[4] + m1[8] * m2[7];
/* 3051 */     tmp[8] = m1[6] * m2[2] + m1[7] * m2[5] + m1[8] * m2[8];
/*      */     
/* 3053 */     for (int i = 0; i < 9; i++)
/* 3054 */       m3[i] = tmp[i]; 
/*      */   }
/*      */   
/*      */   static void transpose_mat(double[] in, double[] out) {
/* 3058 */     out[0] = in[0];
/* 3059 */     out[1] = in[3];
/* 3060 */     out[2] = in[6];
/*      */     
/* 3062 */     out[3] = in[1];
/* 3063 */     out[4] = in[4];
/* 3064 */     out[5] = in[7];
/*      */     
/* 3066 */     out[6] = in[2];
/* 3067 */     out[7] = in[5];
/* 3068 */     out[8] = in[8];
/*      */   }
/*      */   static double max3(double[] values) {
/* 3071 */     if (values[0] > values[1]) {
/* 3072 */       if (values[0] > values[2]) {
/* 3073 */         return values[0];
/*      */       }
/* 3075 */       return values[2];
/*      */     } 
/* 3077 */     if (values[1] > values[2]) {
/* 3078 */       return values[1];
/*      */     }
/* 3080 */     return values[2];
/*      */   }
/*      */ 
/*      */   
/*      */   private static final boolean almostEqual(double a, double b) {
/* 3085 */     if (a == b) {
/* 3086 */       return true;
/*      */     }
/* 3088 */     double EPSILON_ABSOLUTE = 1.0E-6D;
/* 3089 */     double EPSILON_RELATIVE = 1.0E-4D;
/* 3090 */     double diff = Math.abs(a - b);
/* 3091 */     double absA = Math.abs(a);
/* 3092 */     double absB = Math.abs(b);
/* 3093 */     double max = (absA >= absB) ? absA : absB;
/*      */     
/* 3095 */     if (diff < 1.0E-6D) {
/* 3096 */       return true;
/*      */     }
/* 3098 */     if (diff / max < 1.0E-4D) {
/* 3099 */       return true;
/*      */     }
/* 3101 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object clone() {
/* 3113 */     Matrix3d m1 = null;
/*      */     try {
/* 3115 */       m1 = (Matrix3d)super.clone();
/* 3116 */     } catch (CloneNotSupportedException e) {
/*      */       
/* 3118 */       throw new InternalError();
/*      */     } 
/*      */ 
/*      */     
/* 3122 */     return m1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM00() {
/* 3131 */     return this.m00;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM00(double m00) {
/* 3142 */     this.m00 = m00;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM01() {
/* 3153 */     return this.m01;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM01(double m01) {
/* 3164 */     this.m01 = m01;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM02() {
/* 3175 */     return this.m02;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM02(double m02) {
/* 3186 */     this.m02 = m02;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM10() {
/* 3197 */     return this.m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM10(double m10) {
/* 3208 */     this.m10 = m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM11() {
/* 3219 */     return this.m11;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM11(double m11) {
/* 3230 */     this.m11 = m11;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM12() {
/* 3241 */     return this.m12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM12(double m12) {
/* 3252 */     this.m12 = m12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM20() {
/* 3263 */     return this.m20;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM20(double m20) {
/* 3274 */     this.m20 = m20;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM21() {
/* 3285 */     return this.m21;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM21(double m21) {
/* 3296 */     this.m21 = m21;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM22() {
/* 3307 */     return this.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM22(double m22) {
/* 3318 */     this.m22 = m22;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Matrix3d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */