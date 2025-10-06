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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Matrix3f
/*      */   implements Serializable, Cloneable
/*      */ {
/*      */   static final long serialVersionUID = 329697160112089834L;
/*      */   public float m00;
/*      */   public float m01;
/*      */   public float m02;
/*      */   public float m10;
/*      */   public float m11;
/*      */   public float m12;
/*      */   public float m20;
/*      */   public float m21;
/*      */   public float m22;
/*      */   private static final double EPS = 1.0E-8D;
/*      */   
/*      */   public Matrix3f(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22) {
/*  115 */     this.m00 = m00;
/*  116 */     this.m01 = m01;
/*  117 */     this.m02 = m02;
/*      */     
/*  119 */     this.m10 = m10;
/*  120 */     this.m11 = m11;
/*  121 */     this.m12 = m12;
/*      */     
/*  123 */     this.m20 = m20;
/*  124 */     this.m21 = m21;
/*  125 */     this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f(float[] v) {
/*  136 */     this.m00 = v[0];
/*  137 */     this.m01 = v[1];
/*  138 */     this.m02 = v[2];
/*      */     
/*  140 */     this.m10 = v[3];
/*  141 */     this.m11 = v[4];
/*  142 */     this.m12 = v[5];
/*      */     
/*  144 */     this.m20 = v[6];
/*  145 */     this.m21 = v[7];
/*  146 */     this.m22 = v[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f(Matrix3d m1) {
/*  157 */     this.m00 = (float)m1.m00;
/*  158 */     this.m01 = (float)m1.m01;
/*  159 */     this.m02 = (float)m1.m02;
/*      */     
/*  161 */     this.m10 = (float)m1.m10;
/*  162 */     this.m11 = (float)m1.m11;
/*  163 */     this.m12 = (float)m1.m12;
/*      */     
/*  165 */     this.m20 = (float)m1.m20;
/*  166 */     this.m21 = (float)m1.m21;
/*  167 */     this.m22 = (float)m1.m22;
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
/*      */   public Matrix3f(Matrix3f m1) {
/*  179 */     this.m00 = m1.m00;
/*  180 */     this.m01 = m1.m01;
/*  181 */     this.m02 = m1.m02;
/*      */     
/*  183 */     this.m10 = m1.m10;
/*  184 */     this.m11 = m1.m11;
/*  185 */     this.m12 = m1.m12;
/*      */     
/*  187 */     this.m20 = m1.m20;
/*  188 */     this.m21 = m1.m21;
/*  189 */     this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f() {
/*  199 */     this.m00 = 0.0F;
/*  200 */     this.m01 = 0.0F;
/*  201 */     this.m02 = 0.0F;
/*      */     
/*  203 */     this.m10 = 0.0F;
/*  204 */     this.m11 = 0.0F;
/*  205 */     this.m12 = 0.0F;
/*      */     
/*  207 */     this.m20 = 0.0F;
/*  208 */     this.m21 = 0.0F;
/*  209 */     this.m22 = 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  218 */     return this.m00 + ", " + this.m01 + ", " + this.m02 + "\n" + this.m10 + ", " + this.m11 + ", " + this.m12 + "\n" + this.m20 + ", " + this.m21 + ", " + this.m22 + "\n";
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
/*  229 */     this.m00 = 1.0F;
/*  230 */     this.m01 = 0.0F;
/*  231 */     this.m02 = 0.0F;
/*      */     
/*  233 */     this.m10 = 0.0F;
/*  234 */     this.m11 = 1.0F;
/*  235 */     this.m12 = 0.0F;
/*      */     
/*  237 */     this.m20 = 0.0F;
/*  238 */     this.m21 = 0.0F;
/*  239 */     this.m22 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setScale(float scale) {
/*  250 */     double[] tmp_rot = new double[9];
/*  251 */     double[] tmp_scale = new double[3];
/*      */     
/*  253 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  255 */     this.m00 = (float)(tmp_rot[0] * scale);
/*  256 */     this.m01 = (float)(tmp_rot[1] * scale);
/*  257 */     this.m02 = (float)(tmp_rot[2] * scale);
/*      */     
/*  259 */     this.m10 = (float)(tmp_rot[3] * scale);
/*  260 */     this.m11 = (float)(tmp_rot[4] * scale);
/*  261 */     this.m12 = (float)(tmp_rot[5] * scale);
/*      */     
/*  263 */     this.m20 = (float)(tmp_rot[6] * scale);
/*  264 */     this.m21 = (float)(tmp_rot[7] * scale);
/*  265 */     this.m22 = (float)(tmp_rot[8] * scale);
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
/*      */   public final void setElement(int row, int column, float value) {
/*  277 */     switch (row) {
/*      */       
/*      */       case 0:
/*  280 */         switch (column) {
/*      */           
/*      */           case 0:
/*  283 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  286 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  289 */             this.m02 = value;
/*      */             return;
/*      */         } 
/*  292 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/*  297 */         switch (column) {
/*      */           
/*      */           case 0:
/*  300 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  303 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  306 */             this.m12 = value;
/*      */             return;
/*      */         } 
/*  309 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*  314 */         switch (column) {
/*      */           
/*      */           case 0:
/*  317 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  320 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  323 */             this.m22 = value;
/*      */             return;
/*      */         } 
/*      */         
/*  327 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f0"));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  332 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f0"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, Vector3f v) {
/*  342 */     if (row == 0) {
/*  343 */       v.x = this.m00;
/*  344 */       v.y = this.m01;
/*  345 */       v.z = this.m02;
/*  346 */     } else if (row == 1) {
/*  347 */       v.x = this.m10;
/*  348 */       v.y = this.m11;
/*  349 */       v.z = this.m12;
/*  350 */     } else if (row == 2) {
/*  351 */       v.x = this.m20;
/*  352 */       v.y = this.m21;
/*  353 */       v.z = this.m22;
/*      */     } else {
/*  355 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f1"));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, float[] v) {
/*  366 */     if (row == 0) {
/*  367 */       v[0] = this.m00;
/*  368 */       v[1] = this.m01;
/*  369 */       v[2] = this.m02;
/*  370 */     } else if (row == 1) {
/*  371 */       v[0] = this.m10;
/*  372 */       v[1] = this.m11;
/*  373 */       v[2] = this.m12;
/*  374 */     } else if (row == 2) {
/*  375 */       v[0] = this.m20;
/*  376 */       v[1] = this.m21;
/*  377 */       v[2] = this.m22;
/*      */     } else {
/*  379 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f1"));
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
/*      */   public final void getColumn(int column, Vector3f v) {
/*  391 */     if (column == 0) {
/*  392 */       v.x = this.m00;
/*  393 */       v.y = this.m10;
/*  394 */       v.z = this.m20;
/*  395 */     } else if (column == 1) {
/*  396 */       v.x = this.m01;
/*  397 */       v.y = this.m11;
/*  398 */       v.z = this.m21;
/*  399 */     } else if (column == 2) {
/*  400 */       v.x = this.m02;
/*  401 */       v.y = this.m12;
/*  402 */       v.z = this.m22;
/*      */     } else {
/*  404 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f3"));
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
/*      */   public final void getColumn(int column, float[] v) {
/*  416 */     if (column == 0) {
/*  417 */       v[0] = this.m00;
/*  418 */       v[1] = this.m10;
/*  419 */       v[2] = this.m20;
/*  420 */     } else if (column == 1) {
/*  421 */       v[0] = this.m01;
/*  422 */       v[1] = this.m11;
/*  423 */       v[2] = this.m21;
/*  424 */     } else if (column == 2) {
/*  425 */       v[0] = this.m02;
/*  426 */       v[1] = this.m12;
/*  427 */       v[2] = this.m22;
/*      */     } else {
/*  429 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f3"));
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
/*      */   public final float getElement(int row, int column) {
/*  442 */     switch (row) {
/*      */       
/*      */       case 0:
/*  445 */         switch (column) {
/*      */           
/*      */           case 0:
/*  448 */             return this.m00;
/*      */           case 1:
/*  450 */             return this.m01;
/*      */           case 2:
/*  452 */             return this.m02;
/*      */         } 
/*      */         
/*      */         break;
/*      */       
/*      */       case 1:
/*  458 */         switch (column) {
/*      */           
/*      */           case 0:
/*  461 */             return this.m10;
/*      */           case 1:
/*  463 */             return this.m11;
/*      */           case 2:
/*  465 */             return this.m12;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 2:
/*  472 */         switch (column) {
/*      */           
/*      */           case 0:
/*  475 */             return this.m20;
/*      */           case 1:
/*  477 */             return this.m21;
/*      */           case 2:
/*  479 */             return this.m22;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/*  488 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f5"));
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
/*      */   public final void setRow(int row, float x, float y, float z) {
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
/*  520 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, Vector3f v) {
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
/*  551 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, float[] v) {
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
/*  582 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f6"));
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
/*      */   public final void setColumn(int column, float x, float y, float z) {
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
/*  615 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, Vector3f v) {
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
/*  646 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, float[] v) {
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
/*  677 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix3f9"));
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
/*      */   public final float getScale() {
/*  691 */     double[] tmp_rot = new double[9];
/*  692 */     double[] tmp_scale = new double[3];
/*  693 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  695 */     return (float)Matrix3d.max3(tmp_scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(float scalar) {
/*  705 */     this.m00 += scalar;
/*  706 */     this.m01 += scalar;
/*  707 */     this.m02 += scalar;
/*  708 */     this.m10 += scalar;
/*  709 */     this.m11 += scalar;
/*  710 */     this.m12 += scalar;
/*  711 */     this.m20 += scalar;
/*  712 */     this.m21 += scalar;
/*  713 */     this.m22 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(float scalar, Matrix3f m1) {
/*  724 */     m1.m00 += scalar;
/*  725 */     m1.m01 += scalar;
/*  726 */     m1.m02 += scalar;
/*  727 */     m1.m10 += scalar;
/*  728 */     m1.m11 += scalar;
/*  729 */     m1.m12 += scalar;
/*  730 */     m1.m20 += scalar;
/*  731 */     m1.m21 += scalar;
/*  732 */     m1.m22 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix3f m1, Matrix3f m2) {
/*  742 */     m1.m00 += m2.m00;
/*  743 */     m1.m01 += m2.m01;
/*  744 */     m1.m02 += m2.m02;
/*      */     
/*  746 */     m1.m10 += m2.m10;
/*  747 */     m1.m11 += m2.m11;
/*  748 */     m1.m12 += m2.m12;
/*      */     
/*  750 */     m1.m20 += m2.m20;
/*  751 */     m1.m21 += m2.m21;
/*  752 */     m1.m22 += m2.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix3f m1) {
/*  762 */     this.m00 += m1.m00;
/*  763 */     this.m01 += m1.m01;
/*  764 */     this.m02 += m1.m02;
/*      */     
/*  766 */     this.m10 += m1.m10;
/*  767 */     this.m11 += m1.m11;
/*  768 */     this.m12 += m1.m12;
/*      */     
/*  770 */     this.m20 += m1.m20;
/*  771 */     this.m21 += m1.m21;
/*  772 */     this.m22 += m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix3f m1, Matrix3f m2) {
/*  783 */     m1.m00 -= m2.m00;
/*  784 */     m1.m01 -= m2.m01;
/*  785 */     m1.m02 -= m2.m02;
/*      */     
/*  787 */     m1.m10 -= m2.m10;
/*  788 */     m1.m11 -= m2.m11;
/*  789 */     m1.m12 -= m2.m12;
/*      */     
/*  791 */     m1.m20 -= m2.m20;
/*  792 */     m1.m21 -= m2.m21;
/*  793 */     m1.m22 -= m2.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix3f m1) {
/*  803 */     this.m00 -= m1.m00;
/*  804 */     this.m01 -= m1.m01;
/*  805 */     this.m02 -= m1.m02;
/*      */     
/*  807 */     this.m10 -= m1.m10;
/*  808 */     this.m11 -= m1.m11;
/*  809 */     this.m12 -= m1.m12;
/*      */     
/*  811 */     this.m20 -= m1.m20;
/*  812 */     this.m21 -= m1.m21;
/*  813 */     this.m22 -= m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose() {
/*  823 */     float temp = this.m10;
/*  824 */     this.m10 = this.m01;
/*  825 */     this.m01 = temp;
/*      */     
/*  827 */     temp = this.m20;
/*  828 */     this.m20 = this.m02;
/*  829 */     this.m02 = temp;
/*      */     
/*  831 */     temp = this.m21;
/*  832 */     this.m21 = this.m12;
/*  833 */     this.m12 = temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose(Matrix3f m1) {
/*  842 */     if (this != m1) {
/*  843 */       this.m00 = m1.m00;
/*  844 */       this.m01 = m1.m10;
/*  845 */       this.m02 = m1.m20;
/*      */       
/*  847 */       this.m10 = m1.m01;
/*  848 */       this.m11 = m1.m11;
/*  849 */       this.m12 = m1.m21;
/*      */       
/*  851 */       this.m20 = m1.m02;
/*  852 */       this.m21 = m1.m12;
/*  853 */       this.m22 = m1.m22;
/*      */     } else {
/*  855 */       transpose();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4f q1) {
/*  865 */     this.m00 = 1.0F - 2.0F * q1.y * q1.y - 2.0F * q1.z * q1.z;
/*  866 */     this.m10 = 2.0F * (q1.x * q1.y + q1.w * q1.z);
/*  867 */     this.m20 = 2.0F * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/*  869 */     this.m01 = 2.0F * (q1.x * q1.y - q1.w * q1.z);
/*  870 */     this.m11 = 1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.z * q1.z;
/*  871 */     this.m21 = 2.0F * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/*  873 */     this.m02 = 2.0F * (q1.x * q1.z + q1.w * q1.y);
/*  874 */     this.m12 = 2.0F * (q1.y * q1.z - q1.w * q1.x);
/*  875 */     this.m22 = 1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.y * q1.y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4f a1) {
/*  885 */     float mag = (float)Math.sqrt((a1.x * a1.x + a1.y * a1.y + a1.z * a1.z));
/*  886 */     if (mag < 1.0E-8D) {
/*  887 */       this.m00 = 1.0F;
/*  888 */       this.m01 = 0.0F;
/*  889 */       this.m02 = 0.0F;
/*      */       
/*  891 */       this.m10 = 0.0F;
/*  892 */       this.m11 = 1.0F;
/*  893 */       this.m12 = 0.0F;
/*      */       
/*  895 */       this.m20 = 0.0F;
/*  896 */       this.m21 = 0.0F;
/*  897 */       this.m22 = 1.0F;
/*      */     } else {
/*  899 */       mag = 1.0F / mag;
/*  900 */       float ax = a1.x * mag;
/*  901 */       float ay = a1.y * mag;
/*  902 */       float az = a1.z * mag;
/*      */       
/*  904 */       float sinTheta = (float)Math.sin(a1.angle);
/*  905 */       float cosTheta = (float)Math.cos(a1.angle);
/*  906 */       float t = 1.0F - cosTheta;
/*      */       
/*  908 */       float xz = ax * az;
/*  909 */       float xy = ax * ay;
/*  910 */       float yz = ay * az;
/*      */       
/*  912 */       this.m00 = t * ax * ax + cosTheta;
/*  913 */       this.m01 = t * xy - sinTheta * az;
/*  914 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/*  916 */       this.m10 = t * xy + sinTheta * az;
/*  917 */       this.m11 = t * ay * ay + cosTheta;
/*  918 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/*  920 */       this.m20 = t * xz - sinTheta * ay;
/*  921 */       this.m21 = t * yz + sinTheta * ax;
/*  922 */       this.m22 = t * az * az + cosTheta;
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
/*      */   public final void set(AxisAngle4d a1) {
/*  934 */     double mag = Math.sqrt(a1.x * a1.x + a1.y * a1.y + a1.z * a1.z);
/*  935 */     if (mag < 1.0E-8D) {
/*  936 */       this.m00 = 1.0F;
/*  937 */       this.m01 = 0.0F;
/*  938 */       this.m02 = 0.0F;
/*      */       
/*  940 */       this.m10 = 0.0F;
/*  941 */       this.m11 = 1.0F;
/*  942 */       this.m12 = 0.0F;
/*      */       
/*  944 */       this.m20 = 0.0F;
/*  945 */       this.m21 = 0.0F;
/*  946 */       this.m22 = 1.0F;
/*      */     } else {
/*  948 */       mag = 1.0D / mag;
/*  949 */       double ax = a1.x * mag;
/*  950 */       double ay = a1.y * mag;
/*  951 */       double az = a1.z * mag;
/*      */       
/*  953 */       double sinTheta = Math.sin(a1.angle);
/*  954 */       double cosTheta = Math.cos(a1.angle);
/*  955 */       double t = 1.0D - cosTheta;
/*      */       
/*  957 */       double xz = ax * az;
/*  958 */       double xy = ax * ay;
/*  959 */       double yz = ay * az;
/*      */       
/*  961 */       this.m00 = (float)(t * ax * ax + cosTheta);
/*  962 */       this.m01 = (float)(t * xy - sinTheta * az);
/*  963 */       this.m02 = (float)(t * xz + sinTheta * ay);
/*      */       
/*  965 */       this.m10 = (float)(t * xy + sinTheta * az);
/*  966 */       this.m11 = (float)(t * ay * ay + cosTheta);
/*  967 */       this.m12 = (float)(t * yz - sinTheta * ax);
/*      */       
/*  969 */       this.m20 = (float)(t * xz - sinTheta * ay);
/*  970 */       this.m21 = (float)(t * yz + sinTheta * ax);
/*  971 */       this.m22 = (float)(t * az * az + cosTheta);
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
/*      */   public final void set(Quat4d q1) {
/*  983 */     this.m00 = (float)(1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/*  984 */     this.m10 = (float)(2.0D * (q1.x * q1.y + q1.w * q1.z));
/*  985 */     this.m20 = (float)(2.0D * (q1.x * q1.z - q1.w * q1.y));
/*      */     
/*  987 */     this.m01 = (float)(2.0D * (q1.x * q1.y - q1.w * q1.z));
/*  988 */     this.m11 = (float)(1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/*  989 */     this.m21 = (float)(2.0D * (q1.y * q1.z + q1.w * q1.x));
/*      */     
/*  991 */     this.m02 = (float)(2.0D * (q1.x * q1.z + q1.w * q1.y));
/*  992 */     this.m12 = (float)(2.0D * (q1.y * q1.z - q1.w * q1.x));
/*  993 */     this.m22 = (float)(1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(float[] m) {
/* 1004 */     this.m00 = m[0];
/* 1005 */     this.m01 = m[1];
/* 1006 */     this.m02 = m[2];
/*      */     
/* 1008 */     this.m10 = m[3];
/* 1009 */     this.m11 = m[4];
/* 1010 */     this.m12 = m[5];
/*      */     
/* 1012 */     this.m20 = m[6];
/* 1013 */     this.m21 = m[7];
/* 1014 */     this.m22 = m[8];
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
/*      */   public final void set(Matrix3f m1) {
/* 1026 */     this.m00 = m1.m00;
/* 1027 */     this.m01 = m1.m01;
/* 1028 */     this.m02 = m1.m02;
/*      */     
/* 1030 */     this.m10 = m1.m10;
/* 1031 */     this.m11 = m1.m11;
/* 1032 */     this.m12 = m1.m12;
/*      */     
/* 1034 */     this.m20 = m1.m20;
/* 1035 */     this.m21 = m1.m21;
/* 1036 */     this.m22 = m1.m22;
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
/*      */   public final void set(Matrix3d m1) {
/* 1048 */     this.m00 = (float)m1.m00;
/* 1049 */     this.m01 = (float)m1.m01;
/* 1050 */     this.m02 = (float)m1.m02;
/*      */     
/* 1052 */     this.m10 = (float)m1.m10;
/* 1053 */     this.m11 = (float)m1.m11;
/* 1054 */     this.m12 = (float)m1.m12;
/*      */     
/* 1056 */     this.m20 = (float)m1.m20;
/* 1057 */     this.m21 = (float)m1.m21;
/* 1058 */     this.m22 = (float)m1.m22;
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
/*      */   public final void invert(Matrix3f m1) {
/* 1070 */     invertGeneral(m1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert() {
/* 1078 */     invertGeneral(this);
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
/*      */   private final void invertGeneral(Matrix3f m1) {
/* 1090 */     double[] temp = new double[9];
/* 1091 */     double[] result = new double[9];
/* 1092 */     int[] row_perm = new int[3];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1099 */     temp[0] = m1.m00;
/* 1100 */     temp[1] = m1.m01;
/* 1101 */     temp[2] = m1.m02;
/*      */     
/* 1103 */     temp[3] = m1.m10;
/* 1104 */     temp[4] = m1.m11;
/* 1105 */     temp[5] = m1.m12;
/*      */     
/* 1107 */     temp[6] = m1.m20;
/* 1108 */     temp[7] = m1.m21;
/* 1109 */     temp[8] = m1.m22;
/*      */ 
/*      */ 
/*      */     
/* 1113 */     if (!luDecomposition(temp, row_perm))
/*      */     {
/* 1115 */       throw new SingularMatrixException(VecMathI18N.getString("Matrix3f12"));
/*      */     }
/*      */ 
/*      */     
/* 1119 */     for (int i = 0; i < 9; ) { result[i] = 0.0D; i++; }
/* 1120 */      result[0] = 1.0D; result[4] = 1.0D; result[8] = 1.0D;
/* 1121 */     luBacksubstitution(temp, row_perm, result);
/*      */     
/* 1123 */     this.m00 = (float)result[0];
/* 1124 */     this.m01 = (float)result[1];
/* 1125 */     this.m02 = (float)result[2];
/*      */     
/* 1127 */     this.m10 = (float)result[3];
/* 1128 */     this.m11 = (float)result[4];
/* 1129 */     this.m12 = (float)result[5];
/*      */     
/* 1131 */     this.m20 = (float)result[6];
/* 1132 */     this.m21 = (float)result[7];
/* 1133 */     this.m22 = (float)result[8];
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
/* 1160 */     double[] row_scale = new double[3];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1168 */     int ptr = 0;
/* 1169 */     int rs = 0;
/*      */ 
/*      */     
/* 1172 */     int i = 3;
/* 1173 */     while (i-- != 0) {
/* 1174 */       double big = 0.0D;
/*      */ 
/*      */       
/* 1177 */       int k = 3;
/* 1178 */       while (k-- != 0) {
/* 1179 */         double temp = matrix0[ptr++];
/* 1180 */         temp = Math.abs(temp);
/* 1181 */         if (temp > big) {
/* 1182 */           big = temp;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1187 */       if (big == 0.0D) {
/* 1188 */         return false;
/*      */       }
/* 1190 */       row_scale[rs++] = 1.0D / big;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1198 */     int mtx = 0;
/*      */ 
/*      */     
/* 1201 */     for (int j = 0; j < 3; j++) {
/*      */       int k;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1207 */       for (k = 0; k < j; k++) {
/* 1208 */         int target = mtx + 3 * k + j;
/* 1209 */         double sum = matrix0[target];
/* 1210 */         int m = k;
/* 1211 */         int p1 = mtx + 3 * k;
/* 1212 */         int p2 = mtx + j;
/* 1213 */         while (m-- != 0) {
/* 1214 */           sum -= matrix0[p1] * matrix0[p2];
/* 1215 */           p1++;
/* 1216 */           p2 += 3;
/*      */         } 
/* 1218 */         matrix0[target] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1223 */       double big = 0.0D;
/* 1224 */       int imax = -1;
/* 1225 */       for (k = j; k < 3; k++) {
/* 1226 */         int target = mtx + 3 * k + j;
/* 1227 */         double sum = matrix0[target];
/* 1228 */         int m = j;
/* 1229 */         int p1 = mtx + 3 * k;
/* 1230 */         int p2 = mtx + j;
/* 1231 */         while (m-- != 0) {
/* 1232 */           sum -= matrix0[p1] * matrix0[p2];
/* 1233 */           p1++;
/* 1234 */           p2 += 3;
/*      */         } 
/* 1236 */         matrix0[target] = sum;
/*      */         
/*      */         double temp;
/* 1239 */         if ((temp = row_scale[k] * Math.abs(sum)) >= big) {
/* 1240 */           big = temp;
/* 1241 */           imax = k;
/*      */         } 
/*      */       } 
/*      */       
/* 1245 */       if (imax < 0) {
/* 1246 */         throw new RuntimeException(VecMathI18N.getString("Matrix3f13"));
/*      */       }
/*      */ 
/*      */       
/* 1250 */       if (j != imax) {
/*      */         
/* 1252 */         int m = 3;
/* 1253 */         int p1 = mtx + 3 * imax;
/* 1254 */         int p2 = mtx + 3 * j;
/* 1255 */         while (m-- != 0) {
/* 1256 */           double temp = matrix0[p1];
/* 1257 */           matrix0[p1++] = matrix0[p2];
/* 1258 */           matrix0[p2++] = temp;
/*      */         } 
/*      */ 
/*      */         
/* 1262 */         row_scale[imax] = row_scale[j];
/*      */       } 
/*      */ 
/*      */       
/* 1266 */       row_perm[j] = imax;
/*      */ 
/*      */       
/* 1269 */       if (matrix0[mtx + 3 * j + j] == 0.0D) {
/* 1270 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1274 */       if (j != 2) {
/* 1275 */         double temp = 1.0D / matrix0[mtx + 3 * j + j];
/* 1276 */         int target = mtx + 3 * (j + 1) + j;
/* 1277 */         k = 2 - j;
/* 1278 */         while (k-- != 0) {
/* 1279 */           matrix0[target] = matrix0[target] * temp;
/* 1280 */           target += 3;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1286 */     return true;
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
/* 1316 */     int rp = 0;
/*      */ 
/*      */     
/* 1319 */     for (int k = 0; k < 3; k++) {
/*      */       
/* 1321 */       int cv = k;
/* 1322 */       int ii = -1;
/*      */ 
/*      */       
/* 1325 */       for (int i = 0; i < 3; i++) {
/*      */ 
/*      */         
/* 1328 */         int ip = row_perm[rp + i];
/* 1329 */         double sum = matrix2[cv + 3 * ip];
/* 1330 */         matrix2[cv + 3 * ip] = matrix2[cv + 3 * i];
/* 1331 */         if (ii >= 0) {
/*      */           
/* 1333 */           int m = i * 3;
/* 1334 */           for (int j = ii; j <= i - 1; j++) {
/* 1335 */             sum -= matrix1[m + j] * matrix2[cv + 3 * j];
/*      */           }
/*      */         }
/* 1338 */         else if (sum != 0.0D) {
/* 1339 */           ii = i;
/*      */         } 
/* 1341 */         matrix2[cv + 3 * i] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1346 */       int rv = 6;
/* 1347 */       matrix2[cv + 6] = matrix2[cv + 6] / matrix1[rv + 2];
/*      */       
/* 1349 */       rv -= 3;
/* 1350 */       matrix2[cv + 3] = (matrix2[cv + 3] - matrix1[rv + 2] * matrix2[cv + 6]) / matrix1[rv + 1];
/*      */ 
/*      */       
/* 1353 */       rv -= 3;
/* 1354 */       matrix2[cv + 0] = (matrix2[cv + 0] - matrix1[rv + 1] * matrix2[cv + 3] - matrix1[rv + 2] * matrix2[cv + 6]) / matrix1[rv + 0];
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
/*      */   public final float determinant() {
/* 1367 */     float total = this.m00 * (this.m11 * this.m22 - this.m12 * this.m21) + this.m01 * (this.m12 * this.m20 - this.m10 * this.m22) + this.m02 * (this.m10 * this.m21 - this.m11 * this.m20);
/*      */ 
/*      */     
/* 1370 */     return total;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(float scale) {
/* 1380 */     this.m00 = scale;
/* 1381 */     this.m01 = 0.0F;
/* 1382 */     this.m02 = 0.0F;
/*      */     
/* 1384 */     this.m10 = 0.0F;
/* 1385 */     this.m11 = scale;
/* 1386 */     this.m12 = 0.0F;
/*      */     
/* 1388 */     this.m20 = 0.0F;
/* 1389 */     this.m21 = 0.0F;
/* 1390 */     this.m22 = scale;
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
/*      */   public final void rotX(float angle) {
/* 1402 */     float sinAngle = (float)Math.sin(angle);
/* 1403 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 1405 */     this.m00 = 1.0F;
/* 1406 */     this.m01 = 0.0F;
/* 1407 */     this.m02 = 0.0F;
/*      */     
/* 1409 */     this.m10 = 0.0F;
/* 1410 */     this.m11 = cosAngle;
/* 1411 */     this.m12 = -sinAngle;
/*      */     
/* 1413 */     this.m20 = 0.0F;
/* 1414 */     this.m21 = sinAngle;
/* 1415 */     this.m22 = cosAngle;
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
/*      */   public final void rotY(float angle) {
/* 1427 */     float sinAngle = (float)Math.sin(angle);
/* 1428 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 1430 */     this.m00 = cosAngle;
/* 1431 */     this.m01 = 0.0F;
/* 1432 */     this.m02 = sinAngle;
/*      */     
/* 1434 */     this.m10 = 0.0F;
/* 1435 */     this.m11 = 1.0F;
/* 1436 */     this.m12 = 0.0F;
/*      */     
/* 1438 */     this.m20 = -sinAngle;
/* 1439 */     this.m21 = 0.0F;
/* 1440 */     this.m22 = cosAngle;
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
/*      */   public final void rotZ(float angle) {
/* 1452 */     float sinAngle = (float)Math.sin(angle);
/* 1453 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 1455 */     this.m00 = cosAngle;
/* 1456 */     this.m01 = -sinAngle;
/* 1457 */     this.m02 = 0.0F;
/*      */     
/* 1459 */     this.m10 = sinAngle;
/* 1460 */     this.m11 = cosAngle;
/* 1461 */     this.m12 = 0.0F;
/*      */     
/* 1463 */     this.m20 = 0.0F;
/* 1464 */     this.m21 = 0.0F;
/* 1465 */     this.m22 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(float scalar) {
/* 1474 */     this.m00 *= scalar;
/* 1475 */     this.m01 *= scalar;
/* 1476 */     this.m02 *= scalar;
/*      */     
/* 1478 */     this.m10 *= scalar;
/* 1479 */     this.m11 *= scalar;
/* 1480 */     this.m12 *= scalar;
/*      */     
/* 1482 */     this.m20 *= scalar;
/* 1483 */     this.m21 *= scalar;
/* 1484 */     this.m22 *= scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(float scalar, Matrix3f m1) {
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
/*      */   public final void mul(Matrix3f m1) {
/* 1520 */     float m00 = this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20;
/* 1521 */     float m01 = this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21;
/* 1522 */     float m02 = this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22;
/*      */     
/* 1524 */     float m10 = this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20;
/* 1525 */     float m11 = this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21;
/* 1526 */     float m12 = this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22;
/*      */     
/* 1528 */     float m20 = this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20;
/* 1529 */     float m21 = this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21;
/* 1530 */     float m22 = this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22;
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
/*      */   public final void mul(Matrix3f m1, Matrix3f m2) {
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
/* 1562 */       float m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20;
/* 1563 */       float m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21;
/* 1564 */       float m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22;
/*      */       
/* 1566 */       float m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20;
/* 1567 */       float m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21;
/* 1568 */       float m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22;
/*      */       
/* 1570 */       float m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20;
/* 1571 */       float m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21;
/* 1572 */       float m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22;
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
/*      */   public final void mulNormalize(Matrix3f m1) {
/* 1588 */     double[] tmp = new double[9];
/* 1589 */     double[] tmp_rot = new double[9];
/* 1590 */     double[] tmp_scale = new double[3];
/*      */     
/* 1592 */     tmp[0] = (this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20);
/* 1593 */     tmp[1] = (this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21);
/* 1594 */     tmp[2] = (this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22);
/*      */     
/* 1596 */     tmp[3] = (this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20);
/* 1597 */     tmp[4] = (this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21);
/* 1598 */     tmp[5] = (this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22);
/*      */     
/* 1600 */     tmp[6] = (this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20);
/* 1601 */     tmp[7] = (this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21);
/* 1602 */     tmp[8] = (this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22);
/*      */     
/* 1604 */     Matrix3d.compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1606 */     this.m00 = (float)tmp_rot[0];
/* 1607 */     this.m01 = (float)tmp_rot[1];
/* 1608 */     this.m02 = (float)tmp_rot[2];
/*      */     
/* 1610 */     this.m10 = (float)tmp_rot[3];
/* 1611 */     this.m11 = (float)tmp_rot[4];
/* 1612 */     this.m12 = (float)tmp_rot[5];
/*      */     
/* 1614 */     this.m20 = (float)tmp_rot[6];
/* 1615 */     this.m21 = (float)tmp_rot[7];
/* 1616 */     this.m22 = (float)tmp_rot[8];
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
/*      */   public final void mulNormalize(Matrix3f m1, Matrix3f m2) {
/* 1629 */     double[] tmp = new double[9];
/* 1630 */     double[] tmp_rot = new double[9];
/* 1631 */     double[] tmp_scale = new double[3];
/*      */ 
/*      */     
/* 1634 */     tmp[0] = (m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20);
/* 1635 */     tmp[1] = (m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21);
/* 1636 */     tmp[2] = (m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22);
/*      */     
/* 1638 */     tmp[3] = (m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20);
/* 1639 */     tmp[4] = (m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21);
/* 1640 */     tmp[5] = (m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22);
/*      */     
/* 1642 */     tmp[6] = (m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20);
/* 1643 */     tmp[7] = (m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21);
/* 1644 */     tmp[8] = (m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22);
/*      */     
/* 1646 */     Matrix3d.compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1648 */     this.m00 = (float)tmp_rot[0];
/* 1649 */     this.m01 = (float)tmp_rot[1];
/* 1650 */     this.m02 = (float)tmp_rot[2];
/*      */     
/* 1652 */     this.m10 = (float)tmp_rot[3];
/* 1653 */     this.m11 = (float)tmp_rot[4];
/* 1654 */     this.m12 = (float)tmp_rot[5];
/*      */     
/* 1656 */     this.m20 = (float)tmp_rot[6];
/* 1657 */     this.m21 = (float)tmp_rot[7];
/* 1658 */     this.m22 = (float)tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mulTransposeBoth(Matrix3f m1, Matrix3f m2) {
/* 1669 */     if (this != m1 && this != m2) {
/* 1670 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02;
/* 1671 */       this.m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12;
/* 1672 */       this.m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22;
/*      */       
/* 1674 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02;
/* 1675 */       this.m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12;
/* 1676 */       this.m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22;
/*      */       
/* 1678 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02;
/* 1679 */       this.m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12;
/* 1680 */       this.m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22;
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1686 */       float m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02;
/* 1687 */       float m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12;
/* 1688 */       float m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22;
/*      */       
/* 1690 */       float m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02;
/* 1691 */       float m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12;
/* 1692 */       float m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22;
/*      */       
/* 1694 */       float m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02;
/* 1695 */       float m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12;
/* 1696 */       float m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22;
/*      */       
/* 1698 */       this.m00 = m00; this.m01 = m01; this.m02 = m02;
/* 1699 */       this.m10 = m10; this.m11 = m11; this.m12 = m12;
/* 1700 */       this.m20 = m20; this.m21 = m21; this.m22 = m22;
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
/*      */   public final void mulTransposeRight(Matrix3f m1, Matrix3f m2) {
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
/* 1731 */       float m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02;
/* 1732 */       float m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12;
/* 1733 */       float m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22;
/*      */       
/* 1735 */       float m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02;
/* 1736 */       float m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12;
/* 1737 */       float m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22;
/*      */       
/* 1739 */       float m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02;
/* 1740 */       float m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12;
/* 1741 */       float m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22;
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
/*      */   public final void mulTransposeLeft(Matrix3f m1, Matrix3f m2) {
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
/* 1774 */       float m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20;
/* 1775 */       float m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21;
/* 1776 */       float m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22;
/*      */       
/* 1778 */       float m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20;
/* 1779 */       float m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21;
/* 1780 */       float m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22;
/*      */       
/* 1782 */       float m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20;
/* 1783 */       float m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21;
/* 1784 */       float m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22;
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
/*      */   public final void normalize() {
/* 1797 */     double[] tmp_rot = new double[9];
/* 1798 */     double[] tmp_scale = new double[3];
/* 1799 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 1801 */     this.m00 = (float)tmp_rot[0];
/* 1802 */     this.m01 = (float)tmp_rot[1];
/* 1803 */     this.m02 = (float)tmp_rot[2];
/*      */     
/* 1805 */     this.m10 = (float)tmp_rot[3];
/* 1806 */     this.m11 = (float)tmp_rot[4];
/* 1807 */     this.m12 = (float)tmp_rot[5];
/*      */     
/* 1809 */     this.m20 = (float)tmp_rot[6];
/* 1810 */     this.m21 = (float)tmp_rot[7];
/* 1811 */     this.m22 = (float)tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalize(Matrix3f m1) {
/* 1821 */     double[] tmp = new double[9];
/* 1822 */     double[] tmp_rot = new double[9];
/* 1823 */     double[] tmp_scale = new double[3];
/*      */     
/* 1825 */     tmp[0] = m1.m00;
/* 1826 */     tmp[1] = m1.m01;
/* 1827 */     tmp[2] = m1.m02;
/*      */     
/* 1829 */     tmp[3] = m1.m10;
/* 1830 */     tmp[4] = m1.m11;
/* 1831 */     tmp[5] = m1.m12;
/*      */     
/* 1833 */     tmp[6] = m1.m20;
/* 1834 */     tmp[7] = m1.m21;
/* 1835 */     tmp[8] = m1.m22;
/*      */     
/* 1837 */     Matrix3d.compute_svd(tmp, tmp_scale, tmp_rot);
/*      */     
/* 1839 */     this.m00 = (float)tmp_rot[0];
/* 1840 */     this.m01 = (float)tmp_rot[1];
/* 1841 */     this.m02 = (float)tmp_rot[2];
/*      */     
/* 1843 */     this.m10 = (float)tmp_rot[3];
/* 1844 */     this.m11 = (float)tmp_rot[4];
/* 1845 */     this.m12 = (float)tmp_rot[5];
/*      */     
/* 1847 */     this.m20 = (float)tmp_rot[6];
/* 1848 */     this.m21 = (float)tmp_rot[7];
/* 1849 */     this.m22 = (float)tmp_rot[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalizeCP() {
/* 1858 */     float mag = 1.0F / (float)Math.sqrt((this.m00 * this.m00 + this.m10 * this.m10 + this.m20 * this.m20));
/* 1859 */     this.m00 *= mag;
/* 1860 */     this.m10 *= mag;
/* 1861 */     this.m20 *= mag;
/*      */     
/* 1863 */     mag = 1.0F / (float)Math.sqrt((this.m01 * this.m01 + this.m11 * this.m11 + this.m21 * this.m21));
/* 1864 */     this.m01 *= mag;
/* 1865 */     this.m11 *= mag;
/* 1866 */     this.m21 *= mag;
/*      */     
/* 1868 */     this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
/* 1869 */     this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
/* 1870 */     this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void normalizeCP(Matrix3f m1) {
/* 1881 */     float mag = 1.0F / (float)Math.sqrt((m1.m00 * m1.m00 + m1.m10 * m1.m10 + m1.m20 * m1.m20));
/* 1882 */     m1.m00 *= mag;
/* 1883 */     m1.m10 *= mag;
/* 1884 */     m1.m20 *= mag;
/*      */     
/* 1886 */     mag = 1.0F / (float)Math.sqrt((m1.m01 * m1.m01 + m1.m11 * m1.m11 + m1.m21 * m1.m21));
/* 1887 */     m1.m01 *= mag;
/* 1888 */     m1.m11 *= mag;
/* 1889 */     m1.m21 *= mag;
/*      */     
/* 1891 */     this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
/* 1892 */     this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
/* 1893 */     this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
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
/*      */   public boolean equals(Matrix3f m1) {
/*      */     try {
/* 1907 */       return (this.m00 == m1.m00 && this.m01 == m1.m01 && this.m02 == m1.m02 && this.m10 == m1.m10 && this.m11 == m1.m11 && this.m12 == m1.m12 && this.m20 == m1.m20 && this.m21 == m1.m21 && this.m22 == m1.m22);
/*      */     }
/*      */     catch (NullPointerException e2) {
/*      */       
/* 1911 */       return false;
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
/*      */   public boolean equals(Object o1) {
/*      */     
/* 1926 */     try { Matrix3f m2 = (Matrix3f)o1;
/* 1927 */       return (this.m00 == m2.m00 && this.m01 == m2.m01 && this.m02 == m2.m02 && this.m10 == m2.m10 && this.m11 == m2.m11 && this.m12 == m2.m12 && this.m20 == m2.m20 && this.m21 == m2.m21 && this.m22 == m2.m22); }
/*      */     
/*      */     catch (ClassCastException e1)
/*      */     
/* 1931 */     { return false; }
/* 1932 */     catch (NullPointerException e2) { return false; }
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
/*      */   public boolean epsilonEquals(Matrix3f m1, float epsilon) {
/* 1946 */     boolean status = true;
/*      */     
/* 1948 */     if (Math.abs(this.m00 - m1.m00) > epsilon) status = false; 
/* 1949 */     if (Math.abs(this.m01 - m1.m01) > epsilon) status = false; 
/* 1950 */     if (Math.abs(this.m02 - m1.m02) > epsilon) status = false;
/*      */     
/* 1952 */     if (Math.abs(this.m10 - m1.m10) > epsilon) status = false; 
/* 1953 */     if (Math.abs(this.m11 - m1.m11) > epsilon) status = false; 
/* 1954 */     if (Math.abs(this.m12 - m1.m12) > epsilon) status = false;
/*      */     
/* 1956 */     if (Math.abs(this.m20 - m1.m20) > epsilon) status = false; 
/* 1957 */     if (Math.abs(this.m21 - m1.m21) > epsilon) status = false; 
/* 1958 */     if (Math.abs(this.m22 - m1.m22) > epsilon) status = false;
/*      */     
/* 1960 */     return status;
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
/*      */   public int hashCode() {
/* 1974 */     long bits = 1L;
/* 1975 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m00);
/* 1976 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m01);
/* 1977 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m02);
/* 1978 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m10);
/* 1979 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m11);
/* 1980 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m12);
/* 1981 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m20);
/* 1982 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m21);
/* 1983 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m22);
/* 1984 */     return (int)(bits ^ bits >> 32L);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setZero() {
/* 1993 */     this.m00 = 0.0F;
/* 1994 */     this.m01 = 0.0F;
/* 1995 */     this.m02 = 0.0F;
/*      */     
/* 1997 */     this.m10 = 0.0F;
/* 1998 */     this.m11 = 0.0F;
/* 1999 */     this.m12 = 0.0F;
/*      */     
/* 2001 */     this.m20 = 0.0F;
/* 2002 */     this.m21 = 0.0F;
/* 2003 */     this.m22 = 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate() {
/* 2012 */     this.m00 = -this.m00;
/* 2013 */     this.m01 = -this.m01;
/* 2014 */     this.m02 = -this.m02;
/*      */     
/* 2016 */     this.m10 = -this.m10;
/* 2017 */     this.m11 = -this.m11;
/* 2018 */     this.m12 = -this.m12;
/*      */     
/* 2020 */     this.m20 = -this.m20;
/* 2021 */     this.m21 = -this.m21;
/* 2022 */     this.m22 = -this.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate(Matrix3f m1) {
/* 2033 */     this.m00 = -m1.m00;
/* 2034 */     this.m01 = -m1.m01;
/* 2035 */     this.m02 = -m1.m02;
/*      */     
/* 2037 */     this.m10 = -m1.m10;
/* 2038 */     this.m11 = -m1.m11;
/* 2039 */     this.m12 = -m1.m12;
/*      */     
/* 2041 */     this.m20 = -m1.m20;
/* 2042 */     this.m21 = -m1.m21;
/* 2043 */     this.m22 = -m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transform(Tuple3f t) {
/* 2054 */     float x = this.m00 * t.x + this.m01 * t.y + this.m02 * t.z;
/* 2055 */     float y = this.m10 * t.x + this.m11 * t.y + this.m12 * t.z;
/* 2056 */     float z = this.m20 * t.x + this.m21 * t.y + this.m22 * t.z;
/* 2057 */     t.set(x, y, z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transform(Tuple3f t, Tuple3f result) {
/* 2068 */     float x = this.m00 * t.x + this.m01 * t.y + this.m02 * t.z;
/* 2069 */     float y = this.m10 * t.x + this.m11 * t.y + this.m12 * t.z;
/* 2070 */     result.z = this.m20 * t.x + this.m21 * t.y + this.m22 * t.z;
/* 2071 */     result.x = x;
/* 2072 */     result.y = y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void getScaleRotate(double[] scales, double[] rot) {
/* 2080 */     double[] tmp = new double[9];
/* 2081 */     tmp[0] = this.m00;
/* 2082 */     tmp[1] = this.m01;
/* 2083 */     tmp[2] = this.m02;
/* 2084 */     tmp[3] = this.m10;
/* 2085 */     tmp[4] = this.m11;
/* 2086 */     tmp[5] = this.m12;
/* 2087 */     tmp[6] = this.m20;
/* 2088 */     tmp[7] = this.m21;
/* 2089 */     tmp[8] = this.m22;
/* 2090 */     Matrix3d.compute_svd(tmp, scales, rot);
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
/*      */   public Object clone() {
/* 2105 */     Matrix3f m1 = null;
/*      */     try {
/* 2107 */       m1 = (Matrix3f)super.clone();
/* 2108 */     } catch (CloneNotSupportedException e) {
/*      */       
/* 2110 */       throw new InternalError();
/*      */     } 
/* 2112 */     return m1;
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
/*      */   public final float getM00() {
/* 2124 */     return this.m00;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM00(float m00) {
/* 2135 */     this.m00 = m00;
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
/*      */   public final float getM01() {
/* 2147 */     return this.m01;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM01(float m01) {
/* 2158 */     this.m01 = m01;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM02() {
/* 2169 */     return this.m02;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM02(float m02) {
/* 2180 */     this.m02 = m02;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM10() {
/* 2191 */     return this.m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM10(float m10) {
/* 2202 */     this.m10 = m10;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM11() {
/* 2213 */     return this.m11;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM11(float m11) {
/* 2224 */     this.m11 = m11;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM12() {
/* 2235 */     return this.m12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM12(float m12) {
/* 2244 */     this.m12 = m12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM20() {
/* 2255 */     return this.m20;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM20(float m20) {
/* 2266 */     this.m20 = m20;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM21() {
/* 2277 */     return this.m21;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM21(float m21) {
/* 2288 */     this.m21 = m21;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM22() {
/* 2299 */     return this.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM22(float m22) {
/* 2310 */     this.m22 = m22;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Matrix3f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */