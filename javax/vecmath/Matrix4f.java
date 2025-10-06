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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Matrix4f
/*      */   implements Serializable, Cloneable
/*      */ {
/*      */   static final long serialVersionUID = -8405036035410109353L;
/*      */   public float m00;
/*      */   public float m01;
/*      */   public float m02;
/*      */   public float m03;
/*      */   public float m10;
/*      */   public float m11;
/*      */   public float m12;
/*      */   public float m13;
/*      */   public float m20;
/*      */   public float m21;
/*      */   public float m22;
/*      */   public float m23;
/*      */   public float m30;
/*      */   public float m31;
/*      */   public float m32;
/*      */   public float m33;
/*      */   private static final double EPS = 1.0E-8D;
/*      */   
/*      */   public Matrix4f(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float m20, float m21, float m22, float m23, float m30, float m31, float m32, float m33) {
/*  156 */     this.m00 = m00;
/*  157 */     this.m01 = m01;
/*  158 */     this.m02 = m02;
/*  159 */     this.m03 = m03;
/*      */     
/*  161 */     this.m10 = m10;
/*  162 */     this.m11 = m11;
/*  163 */     this.m12 = m12;
/*  164 */     this.m13 = m13;
/*      */     
/*  166 */     this.m20 = m20;
/*  167 */     this.m21 = m21;
/*  168 */     this.m22 = m22;
/*  169 */     this.m23 = m23;
/*      */     
/*  171 */     this.m30 = m30;
/*  172 */     this.m31 = m31;
/*  173 */     this.m32 = m32;
/*  174 */     this.m33 = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f(float[] v) {
/*  185 */     this.m00 = v[0];
/*  186 */     this.m01 = v[1];
/*  187 */     this.m02 = v[2];
/*  188 */     this.m03 = v[3];
/*      */     
/*  190 */     this.m10 = v[4];
/*  191 */     this.m11 = v[5];
/*  192 */     this.m12 = v[6];
/*  193 */     this.m13 = v[7];
/*      */     
/*  195 */     this.m20 = v[8];
/*  196 */     this.m21 = v[9];
/*  197 */     this.m22 = v[10];
/*  198 */     this.m23 = v[11];
/*      */     
/*  200 */     this.m30 = v[12];
/*  201 */     this.m31 = v[13];
/*  202 */     this.m32 = v[14];
/*  203 */     this.m33 = v[15];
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
/*      */   public Matrix4f(Quat4f q1, Vector3f t1, float s) {
/*  218 */     this.m00 = (float)(s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z));
/*  219 */     this.m10 = (float)(s * 2.0D * (q1.x * q1.y + q1.w * q1.z));
/*  220 */     this.m20 = (float)(s * 2.0D * (q1.x * q1.z - q1.w * q1.y));
/*      */     
/*  222 */     this.m01 = (float)(s * 2.0D * (q1.x * q1.y - q1.w * q1.z));
/*  223 */     this.m11 = (float)(s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z));
/*  224 */     this.m21 = (float)(s * 2.0D * (q1.y * q1.z + q1.w * q1.x));
/*      */     
/*  226 */     this.m02 = (float)(s * 2.0D * (q1.x * q1.z + q1.w * q1.y));
/*  227 */     this.m12 = (float)(s * 2.0D * (q1.y * q1.z - q1.w * q1.x));
/*  228 */     this.m22 = (float)(s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y));
/*      */     
/*  230 */     this.m03 = t1.x;
/*  231 */     this.m13 = t1.y;
/*  232 */     this.m23 = t1.z;
/*      */     
/*  234 */     this.m30 = 0.0F;
/*  235 */     this.m31 = 0.0F;
/*  236 */     this.m32 = 0.0F;
/*  237 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f(Matrix4d m1) {
/*  248 */     this.m00 = (float)m1.m00;
/*  249 */     this.m01 = (float)m1.m01;
/*  250 */     this.m02 = (float)m1.m02;
/*  251 */     this.m03 = (float)m1.m03;
/*      */     
/*  253 */     this.m10 = (float)m1.m10;
/*  254 */     this.m11 = (float)m1.m11;
/*  255 */     this.m12 = (float)m1.m12;
/*  256 */     this.m13 = (float)m1.m13;
/*      */     
/*  258 */     this.m20 = (float)m1.m20;
/*  259 */     this.m21 = (float)m1.m21;
/*  260 */     this.m22 = (float)m1.m22;
/*  261 */     this.m23 = (float)m1.m23;
/*      */     
/*  263 */     this.m30 = (float)m1.m30;
/*  264 */     this.m31 = (float)m1.m31;
/*  265 */     this.m32 = (float)m1.m32;
/*  266 */     this.m33 = (float)m1.m33;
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
/*      */   public Matrix4f(Matrix4f m1) {
/*  278 */     this.m00 = m1.m00;
/*  279 */     this.m01 = m1.m01;
/*  280 */     this.m02 = m1.m02;
/*  281 */     this.m03 = m1.m03;
/*      */     
/*  283 */     this.m10 = m1.m10;
/*  284 */     this.m11 = m1.m11;
/*  285 */     this.m12 = m1.m12;
/*  286 */     this.m13 = m1.m13;
/*      */     
/*  288 */     this.m20 = m1.m20;
/*  289 */     this.m21 = m1.m21;
/*  290 */     this.m22 = m1.m22;
/*  291 */     this.m23 = m1.m23;
/*      */     
/*  293 */     this.m30 = m1.m30;
/*  294 */     this.m31 = m1.m31;
/*  295 */     this.m32 = m1.m32;
/*  296 */     this.m33 = m1.m33;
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
/*      */   public Matrix4f(Matrix3f m1, Vector3f t1, float s) {
/*  312 */     this.m00 = m1.m00 * s;
/*  313 */     this.m01 = m1.m01 * s;
/*  314 */     this.m02 = m1.m02 * s;
/*  315 */     this.m03 = t1.x;
/*      */     
/*  317 */     this.m10 = m1.m10 * s;
/*  318 */     this.m11 = m1.m11 * s;
/*  319 */     this.m12 = m1.m12 * s;
/*  320 */     this.m13 = t1.y;
/*      */     
/*  322 */     this.m20 = m1.m20 * s;
/*  323 */     this.m21 = m1.m21 * s;
/*  324 */     this.m22 = m1.m22 * s;
/*  325 */     this.m23 = t1.z;
/*      */     
/*  327 */     this.m30 = 0.0F;
/*  328 */     this.m31 = 0.0F;
/*  329 */     this.m32 = 0.0F;
/*  330 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f() {
/*  340 */     this.m00 = 0.0F;
/*  341 */     this.m01 = 0.0F;
/*  342 */     this.m02 = 0.0F;
/*  343 */     this.m03 = 0.0F;
/*      */     
/*  345 */     this.m10 = 0.0F;
/*  346 */     this.m11 = 0.0F;
/*  347 */     this.m12 = 0.0F;
/*  348 */     this.m13 = 0.0F;
/*      */     
/*  350 */     this.m20 = 0.0F;
/*  351 */     this.m21 = 0.0F;
/*  352 */     this.m22 = 0.0F;
/*  353 */     this.m23 = 0.0F;
/*      */     
/*  355 */     this.m30 = 0.0F;
/*  356 */     this.m31 = 0.0F;
/*  357 */     this.m32 = 0.0F;
/*  358 */     this.m33 = 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  367 */     return this.m00 + ", " + this.m01 + ", " + this.m02 + ", " + this.m03 + "\n" + this.m10 + ", " + this.m11 + ", " + this.m12 + ", " + this.m13 + "\n" + this.m20 + ", " + this.m21 + ", " + this.m22 + ", " + this.m23 + "\n" + this.m30 + ", " + this.m31 + ", " + this.m32 + ", " + this.m33 + "\n";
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
/*      */   public final void setIdentity() {
/*  379 */     this.m00 = 1.0F;
/*  380 */     this.m01 = 0.0F;
/*  381 */     this.m02 = 0.0F;
/*  382 */     this.m03 = 0.0F;
/*      */     
/*  384 */     this.m10 = 0.0F;
/*  385 */     this.m11 = 1.0F;
/*  386 */     this.m12 = 0.0F;
/*  387 */     this.m13 = 0.0F;
/*      */     
/*  389 */     this.m20 = 0.0F;
/*  390 */     this.m21 = 0.0F;
/*  391 */     this.m22 = 1.0F;
/*  392 */     this.m23 = 0.0F;
/*      */     
/*  394 */     this.m30 = 0.0F;
/*  395 */     this.m31 = 0.0F;
/*  396 */     this.m32 = 0.0F;
/*  397 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setElement(int row, int column, float value) {
/*  408 */     switch (row) {
/*      */       
/*      */       case 0:
/*  411 */         switch (column) {
/*      */           
/*      */           case 0:
/*  414 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  417 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  420 */             this.m02 = value;
/*      */             return;
/*      */           case 3:
/*  423 */             this.m03 = value;
/*      */             return;
/*      */         } 
/*  426 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/*  431 */         switch (column) {
/*      */           
/*      */           case 0:
/*  434 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  437 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  440 */             this.m12 = value;
/*      */             return;
/*      */           case 3:
/*  443 */             this.m13 = value;
/*      */             return;
/*      */         } 
/*  446 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*  451 */         switch (column) {
/*      */           
/*      */           case 0:
/*  454 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  457 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  460 */             this.m22 = value;
/*      */             return;
/*      */           case 3:
/*  463 */             this.m23 = value;
/*      */             return;
/*      */         } 
/*  466 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 3:
/*  471 */         switch (column) {
/*      */           
/*      */           case 0:
/*  474 */             this.m30 = value;
/*      */             return;
/*      */           case 1:
/*  477 */             this.m31 = value;
/*      */             return;
/*      */           case 2:
/*  480 */             this.m32 = value;
/*      */             return;
/*      */           case 3:
/*  483 */             this.m33 = value;
/*      */             return;
/*      */         } 
/*  486 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f0"));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  491 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f0"));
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
/*  503 */     switch (row) {
/*      */       
/*      */       case 0:
/*  506 */         switch (column) {
/*      */           
/*      */           case 0:
/*  509 */             return this.m00;
/*      */           case 1:
/*  511 */             return this.m01;
/*      */           case 2:
/*  513 */             return this.m02;
/*      */           case 3:
/*  515 */             return this.m03;
/*      */         } 
/*      */         
/*      */         break;
/*      */       
/*      */       case 1:
/*  521 */         switch (column) {
/*      */           
/*      */           case 0:
/*  524 */             return this.m10;
/*      */           case 1:
/*  526 */             return this.m11;
/*      */           case 2:
/*  528 */             return this.m12;
/*      */           case 3:
/*  530 */             return this.m13;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 2:
/*  537 */         switch (column) {
/*      */           
/*      */           case 0:
/*  540 */             return this.m20;
/*      */           case 1:
/*  542 */             return this.m21;
/*      */           case 2:
/*  544 */             return this.m22;
/*      */           case 3:
/*  546 */             return this.m23;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 3:
/*  553 */         switch (column) {
/*      */           
/*      */           case 0:
/*  556 */             return this.m30;
/*      */           case 1:
/*  558 */             return this.m31;
/*      */           case 2:
/*  560 */             return this.m32;
/*      */           case 3:
/*  562 */             return this.m33;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/*  571 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f1"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, Vector4f v) {
/*  580 */     if (row == 0) {
/*  581 */       v.x = this.m00;
/*  582 */       v.y = this.m01;
/*  583 */       v.z = this.m02;
/*  584 */       v.w = this.m03;
/*  585 */     } else if (row == 1) {
/*  586 */       v.x = this.m10;
/*  587 */       v.y = this.m11;
/*  588 */       v.z = this.m12;
/*  589 */       v.w = this.m13;
/*  590 */     } else if (row == 2) {
/*  591 */       v.x = this.m20;
/*  592 */       v.y = this.m21;
/*  593 */       v.z = this.m22;
/*  594 */       v.w = this.m23;
/*  595 */     } else if (row == 3) {
/*  596 */       v.x = this.m30;
/*  597 */       v.y = this.m31;
/*  598 */       v.z = this.m32;
/*  599 */       v.w = this.m33;
/*      */     } else {
/*  601 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f2"));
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
/*  612 */     if (row == 0) {
/*  613 */       v[0] = this.m00;
/*  614 */       v[1] = this.m01;
/*  615 */       v[2] = this.m02;
/*  616 */       v[3] = this.m03;
/*  617 */     } else if (row == 1) {
/*  618 */       v[0] = this.m10;
/*  619 */       v[1] = this.m11;
/*  620 */       v[2] = this.m12;
/*  621 */       v[3] = this.m13;
/*  622 */     } else if (row == 2) {
/*  623 */       v[0] = this.m20;
/*  624 */       v[1] = this.m21;
/*  625 */       v[2] = this.m22;
/*  626 */       v[3] = this.m23;
/*  627 */     } else if (row == 3) {
/*  628 */       v[0] = this.m30;
/*  629 */       v[1] = this.m31;
/*  630 */       v[2] = this.m32;
/*  631 */       v[3] = this.m33;
/*      */     } else {
/*  633 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f2"));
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
/*      */   public final void getColumn(int column, Vector4f v) {
/*  645 */     if (column == 0) {
/*  646 */       v.x = this.m00;
/*  647 */       v.y = this.m10;
/*  648 */       v.z = this.m20;
/*  649 */       v.w = this.m30;
/*  650 */     } else if (column == 1) {
/*  651 */       v.x = this.m01;
/*  652 */       v.y = this.m11;
/*  653 */       v.z = this.m21;
/*  654 */       v.w = this.m31;
/*  655 */     } else if (column == 2) {
/*  656 */       v.x = this.m02;
/*  657 */       v.y = this.m12;
/*  658 */       v.z = this.m22;
/*  659 */       v.w = this.m32;
/*  660 */     } else if (column == 3) {
/*  661 */       v.x = this.m03;
/*  662 */       v.y = this.m13;
/*  663 */       v.z = this.m23;
/*  664 */       v.w = this.m33;
/*      */     } else {
/*  666 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f4"));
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
/*  678 */     if (column == 0) {
/*  679 */       v[0] = this.m00;
/*  680 */       v[1] = this.m10;
/*  681 */       v[2] = this.m20;
/*  682 */       v[3] = this.m30;
/*  683 */     } else if (column == 1) {
/*  684 */       v[0] = this.m01;
/*  685 */       v[1] = this.m11;
/*  686 */       v[2] = this.m21;
/*  687 */       v[3] = this.m31;
/*  688 */     } else if (column == 2) {
/*  689 */       v[0] = this.m02;
/*  690 */       v[1] = this.m12;
/*  691 */       v[2] = this.m22;
/*  692 */       v[3] = this.m32;
/*  693 */     } else if (column == 3) {
/*  694 */       v[0] = this.m03;
/*  695 */       v[1] = this.m13;
/*  696 */       v[2] = this.m23;
/*  697 */       v[3] = this.m33;
/*      */     } else {
/*  699 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f4"));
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
/*      */   public final void setScale(float scale) {
/*  713 */     double[] tmp_rot = new double[9];
/*  714 */     double[] tmp_scale = new double[3];
/*  715 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  717 */     this.m00 = (float)(tmp_rot[0] * scale);
/*  718 */     this.m01 = (float)(tmp_rot[1] * scale);
/*  719 */     this.m02 = (float)(tmp_rot[2] * scale);
/*      */     
/*  721 */     this.m10 = (float)(tmp_rot[3] * scale);
/*  722 */     this.m11 = (float)(tmp_rot[4] * scale);
/*  723 */     this.m12 = (float)(tmp_rot[5] * scale);
/*      */     
/*  725 */     this.m20 = (float)(tmp_rot[6] * scale);
/*  726 */     this.m21 = (float)(tmp_rot[7] * scale);
/*  727 */     this.m22 = (float)(tmp_rot[8] * scale);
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
/*      */   public final void get(Matrix3d m1) {
/*  739 */     double[] tmp_rot = new double[9];
/*  740 */     double[] tmp_scale = new double[3];
/*      */     
/*  742 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  744 */     m1.m00 = tmp_rot[0];
/*  745 */     m1.m01 = tmp_rot[1];
/*  746 */     m1.m02 = tmp_rot[2];
/*      */     
/*  748 */     m1.m10 = tmp_rot[3];
/*  749 */     m1.m11 = tmp_rot[4];
/*  750 */     m1.m12 = tmp_rot[5];
/*      */     
/*  752 */     m1.m20 = tmp_rot[6];
/*  753 */     m1.m21 = tmp_rot[7];
/*  754 */     m1.m22 = tmp_rot[8];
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
/*      */   public final void get(Matrix3f m1) {
/*  766 */     double[] tmp_rot = new double[9];
/*  767 */     double[] tmp_scale = new double[3];
/*      */     
/*  769 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  771 */     m1.m00 = (float)tmp_rot[0];
/*  772 */     m1.m01 = (float)tmp_rot[1];
/*  773 */     m1.m02 = (float)tmp_rot[2];
/*      */     
/*  775 */     m1.m10 = (float)tmp_rot[3];
/*  776 */     m1.m11 = (float)tmp_rot[4];
/*  777 */     m1.m12 = (float)tmp_rot[5];
/*      */     
/*  779 */     m1.m20 = (float)tmp_rot[6];
/*  780 */     m1.m21 = (float)tmp_rot[7];
/*  781 */     m1.m22 = (float)tmp_rot[8];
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
/*      */   public final float get(Matrix3f m1, Vector3f t1) {
/*  796 */     double[] tmp_rot = new double[9];
/*  797 */     double[] tmp_scale = new double[3];
/*      */     
/*  799 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  801 */     m1.m00 = (float)tmp_rot[0];
/*  802 */     m1.m01 = (float)tmp_rot[1];
/*  803 */     m1.m02 = (float)tmp_rot[2];
/*      */     
/*  805 */     m1.m10 = (float)tmp_rot[3];
/*  806 */     m1.m11 = (float)tmp_rot[4];
/*  807 */     m1.m12 = (float)tmp_rot[5];
/*      */     
/*  809 */     m1.m20 = (float)tmp_rot[6];
/*  810 */     m1.m21 = (float)tmp_rot[7];
/*  811 */     m1.m22 = (float)tmp_rot[8];
/*      */     
/*  813 */     t1.x = this.m03;
/*  814 */     t1.y = this.m13;
/*  815 */     t1.z = this.m23;
/*      */     
/*  817 */     return (float)Matrix3d.max3(tmp_scale);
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
/*      */   public final void get(Quat4f q1) {
/*  829 */     double[] tmp_rot = new double[9];
/*  830 */     double[] tmp_scale = new double[3];
/*  831 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */ 
/*      */ 
/*      */     
/*  835 */     double ww = 0.25D * (1.0D + tmp_rot[0] + tmp_rot[4] + tmp_rot[8]);
/*  836 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  837 */       q1.w = (float)Math.sqrt(ww);
/*  838 */       ww = 0.25D / q1.w;
/*  839 */       q1.x = (float)((tmp_rot[7] - tmp_rot[5]) * ww);
/*  840 */       q1.y = (float)((tmp_rot[2] - tmp_rot[6]) * ww);
/*  841 */       q1.z = (float)((tmp_rot[3] - tmp_rot[1]) * ww);
/*      */       
/*      */       return;
/*      */     } 
/*  845 */     q1.w = 0.0F;
/*  846 */     ww = -0.5D * (tmp_rot[4] + tmp_rot[8]);
/*  847 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  848 */       q1.x = (float)Math.sqrt(ww);
/*  849 */       ww = 0.5D / q1.x;
/*  850 */       q1.y = (float)(tmp_rot[3] * ww);
/*  851 */       q1.z = (float)(tmp_rot[6] * ww);
/*      */       
/*      */       return;
/*      */     } 
/*  855 */     q1.x = 0.0F;
/*  856 */     ww = 0.5D * (1.0D - tmp_rot[8]);
/*  857 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  858 */       q1.y = (float)Math.sqrt(ww);
/*  859 */       q1.z = (float)(tmp_rot[7] / 2.0D * q1.y);
/*      */       
/*      */       return;
/*      */     } 
/*  863 */     q1.y = 0.0F;
/*  864 */     q1.z = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void get(Vector3f trans) {
/*  875 */     trans.x = this.m03;
/*  876 */     trans.y = this.m13;
/*  877 */     trans.z = this.m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRotationScale(Matrix3f m1) {
/*  887 */     m1.m00 = this.m00; m1.m01 = this.m01; m1.m02 = this.m02;
/*  888 */     m1.m10 = this.m10; m1.m11 = this.m11; m1.m12 = this.m12;
/*  889 */     m1.m20 = this.m20; m1.m21 = this.m21; m1.m22 = this.m22;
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
/*      */   public final float getScale() {
/*  901 */     double[] tmp_rot = new double[9];
/*  902 */     double[] tmp_scale = new double[3];
/*      */     
/*  904 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  906 */     return (float)Matrix3d.max3(tmp_scale);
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
/*      */   public final void setRotationScale(Matrix3f m1) {
/*  918 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02;
/*  919 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12;
/*  920 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22;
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
/*      */   public final void setRow(int row, float x, float y, float z, float w) {
/*  934 */     switch (row) {
/*      */       case 0:
/*  936 */         this.m00 = x;
/*  937 */         this.m01 = y;
/*  938 */         this.m02 = z;
/*  939 */         this.m03 = w;
/*      */         return;
/*      */       
/*      */       case 1:
/*  943 */         this.m10 = x;
/*  944 */         this.m11 = y;
/*  945 */         this.m12 = z;
/*  946 */         this.m13 = w;
/*      */         return;
/*      */       
/*      */       case 2:
/*  950 */         this.m20 = x;
/*  951 */         this.m21 = y;
/*  952 */         this.m22 = z;
/*  953 */         this.m23 = w;
/*      */         return;
/*      */       
/*      */       case 3:
/*  957 */         this.m30 = x;
/*  958 */         this.m31 = y;
/*  959 */         this.m32 = z;
/*  960 */         this.m33 = w;
/*      */         return;
/*      */     } 
/*      */     
/*  964 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f6"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRow(int row, Vector4f v) {
/*  975 */     switch (row) {
/*      */       case 0:
/*  977 */         this.m00 = v.x;
/*  978 */         this.m01 = v.y;
/*  979 */         this.m02 = v.z;
/*  980 */         this.m03 = v.w;
/*      */         return;
/*      */       
/*      */       case 1:
/*  984 */         this.m10 = v.x;
/*  985 */         this.m11 = v.y;
/*  986 */         this.m12 = v.z;
/*  987 */         this.m13 = v.w;
/*      */         return;
/*      */       
/*      */       case 2:
/*  991 */         this.m20 = v.x;
/*  992 */         this.m21 = v.y;
/*  993 */         this.m22 = v.z;
/*  994 */         this.m23 = v.w;
/*      */         return;
/*      */       
/*      */       case 3:
/*  998 */         this.m30 = v.x;
/*  999 */         this.m31 = v.y;
/* 1000 */         this.m32 = v.z;
/* 1001 */         this.m33 = v.w;
/*      */         return;
/*      */     } 
/*      */     
/* 1005 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f6"));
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
/*      */   public final void setRow(int row, float[] v) {
/* 1017 */     switch (row) {
/*      */       case 0:
/* 1019 */         this.m00 = v[0];
/* 1020 */         this.m01 = v[1];
/* 1021 */         this.m02 = v[2];
/* 1022 */         this.m03 = v[3];
/*      */         return;
/*      */       
/*      */       case 1:
/* 1026 */         this.m10 = v[0];
/* 1027 */         this.m11 = v[1];
/* 1028 */         this.m12 = v[2];
/* 1029 */         this.m13 = v[3];
/*      */         return;
/*      */       
/*      */       case 2:
/* 1033 */         this.m20 = v[0];
/* 1034 */         this.m21 = v[1];
/* 1035 */         this.m22 = v[2];
/* 1036 */         this.m23 = v[3];
/*      */         return;
/*      */       
/*      */       case 3:
/* 1040 */         this.m30 = v[0];
/* 1041 */         this.m31 = v[1];
/* 1042 */         this.m32 = v[2];
/* 1043 */         this.m33 = v[3];
/*      */         return;
/*      */     } 
/*      */     
/* 1047 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f6"));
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
/*      */   public final void setColumn(int column, float x, float y, float z, float w) {
/* 1061 */     switch (column) {
/*      */       case 0:
/* 1063 */         this.m00 = x;
/* 1064 */         this.m10 = y;
/* 1065 */         this.m20 = z;
/* 1066 */         this.m30 = w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1070 */         this.m01 = x;
/* 1071 */         this.m11 = y;
/* 1072 */         this.m21 = z;
/* 1073 */         this.m31 = w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1077 */         this.m02 = x;
/* 1078 */         this.m12 = y;
/* 1079 */         this.m22 = z;
/* 1080 */         this.m32 = w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1084 */         this.m03 = x;
/* 1085 */         this.m13 = y;
/* 1086 */         this.m23 = z;
/* 1087 */         this.m33 = w;
/*      */         return;
/*      */     } 
/*      */     
/* 1091 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, Vector4f v) {
/* 1102 */     switch (column) {
/*      */       case 0:
/* 1104 */         this.m00 = v.x;
/* 1105 */         this.m10 = v.y;
/* 1106 */         this.m20 = v.z;
/* 1107 */         this.m30 = v.w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1111 */         this.m01 = v.x;
/* 1112 */         this.m11 = v.y;
/* 1113 */         this.m21 = v.z;
/* 1114 */         this.m31 = v.w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1118 */         this.m02 = v.x;
/* 1119 */         this.m12 = v.y;
/* 1120 */         this.m22 = v.z;
/* 1121 */         this.m32 = v.w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1125 */         this.m03 = v.x;
/* 1126 */         this.m13 = v.y;
/* 1127 */         this.m23 = v.z;
/* 1128 */         this.m33 = v.w;
/*      */         return;
/*      */     } 
/*      */     
/* 1132 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f9"));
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
/* 1143 */     switch (column) {
/*      */       case 0:
/* 1145 */         this.m00 = v[0];
/* 1146 */         this.m10 = v[1];
/* 1147 */         this.m20 = v[2];
/* 1148 */         this.m30 = v[3];
/*      */         return;
/*      */       
/*      */       case 1:
/* 1152 */         this.m01 = v[0];
/* 1153 */         this.m11 = v[1];
/* 1154 */         this.m21 = v[2];
/* 1155 */         this.m31 = v[3];
/*      */         return;
/*      */       
/*      */       case 2:
/* 1159 */         this.m02 = v[0];
/* 1160 */         this.m12 = v[1];
/* 1161 */         this.m22 = v[2];
/* 1162 */         this.m32 = v[3];
/*      */         return;
/*      */       
/*      */       case 3:
/* 1166 */         this.m03 = v[0];
/* 1167 */         this.m13 = v[1];
/* 1168 */         this.m23 = v[2];
/* 1169 */         this.m33 = v[3];
/*      */         return;
/*      */     } 
/*      */     
/* 1173 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4f9"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(float scalar) {
/* 1183 */     this.m00 += scalar;
/* 1184 */     this.m01 += scalar;
/* 1185 */     this.m02 += scalar;
/* 1186 */     this.m03 += scalar;
/* 1187 */     this.m10 += scalar;
/* 1188 */     this.m11 += scalar;
/* 1189 */     this.m12 += scalar;
/* 1190 */     this.m13 += scalar;
/* 1191 */     this.m20 += scalar;
/* 1192 */     this.m21 += scalar;
/* 1193 */     this.m22 += scalar;
/* 1194 */     this.m23 += scalar;
/* 1195 */     this.m30 += scalar;
/* 1196 */     this.m31 += scalar;
/* 1197 */     this.m32 += scalar;
/* 1198 */     this.m33 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(float scalar, Matrix4f m1) {
/* 1209 */     m1.m00 += scalar;
/* 1210 */     m1.m01 += scalar;
/* 1211 */     m1.m02 += scalar;
/* 1212 */     m1.m03 += scalar;
/* 1213 */     m1.m10 += scalar;
/* 1214 */     m1.m11 += scalar;
/* 1215 */     m1.m12 += scalar;
/* 1216 */     m1.m13 += scalar;
/* 1217 */     m1.m20 += scalar;
/* 1218 */     m1.m21 += scalar;
/* 1219 */     m1.m22 += scalar;
/* 1220 */     m1.m23 += scalar;
/* 1221 */     m1.m30 += scalar;
/* 1222 */     m1.m31 += scalar;
/* 1223 */     m1.m32 += scalar;
/* 1224 */     m1.m33 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix4f m1, Matrix4f m2) {
/* 1234 */     m1.m00 += m2.m00;
/* 1235 */     m1.m01 += m2.m01;
/* 1236 */     m1.m02 += m2.m02;
/* 1237 */     m1.m03 += m2.m03;
/*      */     
/* 1239 */     m1.m10 += m2.m10;
/* 1240 */     m1.m11 += m2.m11;
/* 1241 */     m1.m12 += m2.m12;
/* 1242 */     m1.m13 += m2.m13;
/*      */     
/* 1244 */     m1.m20 += m2.m20;
/* 1245 */     m1.m21 += m2.m21;
/* 1246 */     m1.m22 += m2.m22;
/* 1247 */     m1.m23 += m2.m23;
/*      */     
/* 1249 */     m1.m30 += m2.m30;
/* 1250 */     m1.m31 += m2.m31;
/* 1251 */     m1.m32 += m2.m32;
/* 1252 */     m1.m33 += m2.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix4f m1) {
/* 1262 */     this.m00 += m1.m00;
/* 1263 */     this.m01 += m1.m01;
/* 1264 */     this.m02 += m1.m02;
/* 1265 */     this.m03 += m1.m03;
/*      */     
/* 1267 */     this.m10 += m1.m10;
/* 1268 */     this.m11 += m1.m11;
/* 1269 */     this.m12 += m1.m12;
/* 1270 */     this.m13 += m1.m13;
/*      */     
/* 1272 */     this.m20 += m1.m20;
/* 1273 */     this.m21 += m1.m21;
/* 1274 */     this.m22 += m1.m22;
/* 1275 */     this.m23 += m1.m23;
/*      */     
/* 1277 */     this.m30 += m1.m30;
/* 1278 */     this.m31 += m1.m31;
/* 1279 */     this.m32 += m1.m32;
/* 1280 */     this.m33 += m1.m33;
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
/*      */   public final void sub(Matrix4f m1, Matrix4f m2) {
/* 1292 */     m1.m00 -= m2.m00;
/* 1293 */     m1.m01 -= m2.m01;
/* 1294 */     m1.m02 -= m2.m02;
/* 1295 */     m1.m03 -= m2.m03;
/*      */     
/* 1297 */     m1.m10 -= m2.m10;
/* 1298 */     m1.m11 -= m2.m11;
/* 1299 */     m1.m12 -= m2.m12;
/* 1300 */     m1.m13 -= m2.m13;
/*      */     
/* 1302 */     m1.m20 -= m2.m20;
/* 1303 */     m1.m21 -= m2.m21;
/* 1304 */     m1.m22 -= m2.m22;
/* 1305 */     m1.m23 -= m2.m23;
/*      */     
/* 1307 */     m1.m30 -= m2.m30;
/* 1308 */     m1.m31 -= m2.m31;
/* 1309 */     m1.m32 -= m2.m32;
/* 1310 */     m1.m33 -= m2.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix4f m1) {
/* 1320 */     this.m00 -= m1.m00;
/* 1321 */     this.m01 -= m1.m01;
/* 1322 */     this.m02 -= m1.m02;
/* 1323 */     this.m03 -= m1.m03;
/*      */     
/* 1325 */     this.m10 -= m1.m10;
/* 1326 */     this.m11 -= m1.m11;
/* 1327 */     this.m12 -= m1.m12;
/* 1328 */     this.m13 -= m1.m13;
/*      */     
/* 1330 */     this.m20 -= m1.m20;
/* 1331 */     this.m21 -= m1.m21;
/* 1332 */     this.m22 -= m1.m22;
/* 1333 */     this.m23 -= m1.m23;
/*      */     
/* 1335 */     this.m30 -= m1.m30;
/* 1336 */     this.m31 -= m1.m31;
/* 1337 */     this.m32 -= m1.m32;
/* 1338 */     this.m33 -= m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose() {
/* 1348 */     float temp = this.m10;
/* 1349 */     this.m10 = this.m01;
/* 1350 */     this.m01 = temp;
/*      */     
/* 1352 */     temp = this.m20;
/* 1353 */     this.m20 = this.m02;
/* 1354 */     this.m02 = temp;
/*      */     
/* 1356 */     temp = this.m30;
/* 1357 */     this.m30 = this.m03;
/* 1358 */     this.m03 = temp;
/*      */     
/* 1360 */     temp = this.m21;
/* 1361 */     this.m21 = this.m12;
/* 1362 */     this.m12 = temp;
/*      */     
/* 1364 */     temp = this.m31;
/* 1365 */     this.m31 = this.m13;
/* 1366 */     this.m13 = temp;
/*      */     
/* 1368 */     temp = this.m32;
/* 1369 */     this.m32 = this.m23;
/* 1370 */     this.m23 = temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose(Matrix4f m1) {
/* 1379 */     if (this != m1) {
/* 1380 */       this.m00 = m1.m00;
/* 1381 */       this.m01 = m1.m10;
/* 1382 */       this.m02 = m1.m20;
/* 1383 */       this.m03 = m1.m30;
/*      */       
/* 1385 */       this.m10 = m1.m01;
/* 1386 */       this.m11 = m1.m11;
/* 1387 */       this.m12 = m1.m21;
/* 1388 */       this.m13 = m1.m31;
/*      */       
/* 1390 */       this.m20 = m1.m02;
/* 1391 */       this.m21 = m1.m12;
/* 1392 */       this.m22 = m1.m22;
/* 1393 */       this.m23 = m1.m32;
/*      */       
/* 1395 */       this.m30 = m1.m03;
/* 1396 */       this.m31 = m1.m13;
/* 1397 */       this.m32 = m1.m23;
/* 1398 */       this.m33 = m1.m33;
/*      */     } else {
/* 1400 */       transpose();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4f q1) {
/* 1410 */     this.m00 = 1.0F - 2.0F * q1.y * q1.y - 2.0F * q1.z * q1.z;
/* 1411 */     this.m10 = 2.0F * (q1.x * q1.y + q1.w * q1.z);
/* 1412 */     this.m20 = 2.0F * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1414 */     this.m01 = 2.0F * (q1.x * q1.y - q1.w * q1.z);
/* 1415 */     this.m11 = 1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.z * q1.z;
/* 1416 */     this.m21 = 2.0F * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1418 */     this.m02 = 2.0F * (q1.x * q1.z + q1.w * q1.y);
/* 1419 */     this.m12 = 2.0F * (q1.y * q1.z - q1.w * q1.x);
/* 1420 */     this.m22 = 1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.y * q1.y;
/*      */     
/* 1422 */     this.m03 = 0.0F;
/* 1423 */     this.m13 = 0.0F;
/* 1424 */     this.m23 = 0.0F;
/*      */     
/* 1426 */     this.m30 = 0.0F;
/* 1427 */     this.m31 = 0.0F;
/* 1428 */     this.m32 = 0.0F;
/* 1429 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4f a1) {
/* 1439 */     float mag = (float)Math.sqrt((a1.x * a1.x + a1.y * a1.y + a1.z * a1.z));
/* 1440 */     if (mag < 1.0E-8D) {
/* 1441 */       this.m00 = 1.0F;
/* 1442 */       this.m01 = 0.0F;
/* 1443 */       this.m02 = 0.0F;
/*      */       
/* 1445 */       this.m10 = 0.0F;
/* 1446 */       this.m11 = 1.0F;
/* 1447 */       this.m12 = 0.0F;
/*      */       
/* 1449 */       this.m20 = 0.0F;
/* 1450 */       this.m21 = 0.0F;
/* 1451 */       this.m22 = 1.0F;
/*      */     } else {
/* 1453 */       mag = 1.0F / mag;
/* 1454 */       float ax = a1.x * mag;
/* 1455 */       float ay = a1.y * mag;
/* 1456 */       float az = a1.z * mag;
/*      */       
/* 1458 */       float sinTheta = (float)Math.sin(a1.angle);
/* 1459 */       float cosTheta = (float)Math.cos(a1.angle);
/* 1460 */       float t = 1.0F - cosTheta;
/*      */       
/* 1462 */       float xz = ax * az;
/* 1463 */       float xy = ax * ay;
/* 1464 */       float yz = ay * az;
/*      */       
/* 1466 */       this.m00 = t * ax * ax + cosTheta;
/* 1467 */       this.m01 = t * xy - sinTheta * az;
/* 1468 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/* 1470 */       this.m10 = t * xy + sinTheta * az;
/* 1471 */       this.m11 = t * ay * ay + cosTheta;
/* 1472 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/* 1474 */       this.m20 = t * xz - sinTheta * ay;
/* 1475 */       this.m21 = t * yz + sinTheta * ax;
/* 1476 */       this.m22 = t * az * az + cosTheta;
/*      */     } 
/* 1478 */     this.m03 = 0.0F;
/* 1479 */     this.m13 = 0.0F;
/* 1480 */     this.m23 = 0.0F;
/*      */     
/* 1482 */     this.m30 = 0.0F;
/* 1483 */     this.m31 = 0.0F;
/* 1484 */     this.m32 = 0.0F;
/* 1485 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4d q1) {
/* 1495 */     this.m00 = (float)(1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/* 1496 */     this.m10 = (float)(2.0D * (q1.x * q1.y + q1.w * q1.z));
/* 1497 */     this.m20 = (float)(2.0D * (q1.x * q1.z - q1.w * q1.y));
/*      */     
/* 1499 */     this.m01 = (float)(2.0D * (q1.x * q1.y - q1.w * q1.z));
/* 1500 */     this.m11 = (float)(1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/* 1501 */     this.m21 = (float)(2.0D * (q1.y * q1.z + q1.w * q1.x));
/*      */     
/* 1503 */     this.m02 = (float)(2.0D * (q1.x * q1.z + q1.w * q1.y));
/* 1504 */     this.m12 = (float)(2.0D * (q1.y * q1.z - q1.w * q1.x));
/* 1505 */     this.m22 = (float)(1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/* 1507 */     this.m03 = 0.0F;
/* 1508 */     this.m13 = 0.0F;
/* 1509 */     this.m23 = 0.0F;
/*      */     
/* 1511 */     this.m30 = 0.0F;
/* 1512 */     this.m31 = 0.0F;
/* 1513 */     this.m32 = 0.0F;
/* 1514 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4d a1) {
/* 1524 */     double mag = Math.sqrt(a1.x * a1.x + a1.y * a1.y + a1.z * a1.z);
/*      */     
/* 1526 */     if (mag < 1.0E-8D) {
/* 1527 */       this.m00 = 1.0F;
/* 1528 */       this.m01 = 0.0F;
/* 1529 */       this.m02 = 0.0F;
/*      */       
/* 1531 */       this.m10 = 0.0F;
/* 1532 */       this.m11 = 1.0F;
/* 1533 */       this.m12 = 0.0F;
/*      */       
/* 1535 */       this.m20 = 0.0F;
/* 1536 */       this.m21 = 0.0F;
/* 1537 */       this.m22 = 1.0F;
/*      */     } else {
/* 1539 */       mag = 1.0D / mag;
/* 1540 */       double ax = a1.x * mag;
/* 1541 */       double ay = a1.y * mag;
/* 1542 */       double az = a1.z * mag;
/*      */       
/* 1544 */       float sinTheta = (float)Math.sin(a1.angle);
/* 1545 */       float cosTheta = (float)Math.cos(a1.angle);
/* 1546 */       float t = 1.0F - cosTheta;
/*      */       
/* 1548 */       float xz = (float)(ax * az);
/* 1549 */       float xy = (float)(ax * ay);
/* 1550 */       float yz = (float)(ay * az);
/*      */       
/* 1552 */       this.m00 = t * (float)(ax * ax) + cosTheta;
/* 1553 */       this.m01 = t * xy - sinTheta * (float)az;
/* 1554 */       this.m02 = t * xz + sinTheta * (float)ay;
/*      */       
/* 1556 */       this.m10 = t * xy + sinTheta * (float)az;
/* 1557 */       this.m11 = t * (float)(ay * ay) + cosTheta;
/* 1558 */       this.m12 = t * yz - sinTheta * (float)ax;
/*      */       
/* 1560 */       this.m20 = t * xz - sinTheta * (float)ay;
/* 1561 */       this.m21 = t * yz + sinTheta * (float)ax;
/* 1562 */       this.m22 = t * (float)(az * az) + cosTheta;
/*      */     } 
/* 1564 */     this.m03 = 0.0F;
/* 1565 */     this.m13 = 0.0F;
/* 1566 */     this.m23 = 0.0F;
/*      */     
/* 1568 */     this.m30 = 0.0F;
/* 1569 */     this.m31 = 0.0F;
/* 1570 */     this.m32 = 0.0F;
/* 1571 */     this.m33 = 1.0F;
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
/*      */   public final void set(Quat4d q1, Vector3d t1, double s) {
/* 1583 */     this.m00 = (float)(s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z));
/* 1584 */     this.m10 = (float)(s * 2.0D * (q1.x * q1.y + q1.w * q1.z));
/* 1585 */     this.m20 = (float)(s * 2.0D * (q1.x * q1.z - q1.w * q1.y));
/*      */     
/* 1587 */     this.m01 = (float)(s * 2.0D * (q1.x * q1.y - q1.w * q1.z));
/* 1588 */     this.m11 = (float)(s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z));
/* 1589 */     this.m21 = (float)(s * 2.0D * (q1.y * q1.z + q1.w * q1.x));
/*      */     
/* 1591 */     this.m02 = (float)(s * 2.0D * (q1.x * q1.z + q1.w * q1.y));
/* 1592 */     this.m12 = (float)(s * 2.0D * (q1.y * q1.z - q1.w * q1.x));
/* 1593 */     this.m22 = (float)(s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y));
/*      */     
/* 1595 */     this.m03 = (float)t1.x;
/* 1596 */     this.m13 = (float)t1.y;
/* 1597 */     this.m23 = (float)t1.z;
/*      */     
/* 1599 */     this.m30 = 0.0F;
/* 1600 */     this.m31 = 0.0F;
/* 1601 */     this.m32 = 0.0F;
/* 1602 */     this.m33 = 1.0F;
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
/*      */   public final void set(Quat4f q1, Vector3f t1, float s) {
/* 1614 */     this.m00 = s * (1.0F - 2.0F * q1.y * q1.y - 2.0F * q1.z * q1.z);
/* 1615 */     this.m10 = s * 2.0F * (q1.x * q1.y + q1.w * q1.z);
/* 1616 */     this.m20 = s * 2.0F * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1618 */     this.m01 = s * 2.0F * (q1.x * q1.y - q1.w * q1.z);
/* 1619 */     this.m11 = s * (1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.z * q1.z);
/* 1620 */     this.m21 = s * 2.0F * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1622 */     this.m02 = s * 2.0F * (q1.x * q1.z + q1.w * q1.y);
/* 1623 */     this.m12 = s * 2.0F * (q1.y * q1.z - q1.w * q1.x);
/* 1624 */     this.m22 = s * (1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.y * q1.y);
/*      */     
/* 1626 */     this.m03 = t1.x;
/* 1627 */     this.m13 = t1.y;
/* 1628 */     this.m23 = t1.z;
/*      */     
/* 1630 */     this.m30 = 0.0F;
/* 1631 */     this.m31 = 0.0F;
/* 1632 */     this.m32 = 0.0F;
/* 1633 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4d m1) {
/* 1643 */     this.m00 = (float)m1.m00;
/* 1644 */     this.m01 = (float)m1.m01;
/* 1645 */     this.m02 = (float)m1.m02;
/* 1646 */     this.m03 = (float)m1.m03;
/*      */     
/* 1648 */     this.m10 = (float)m1.m10;
/* 1649 */     this.m11 = (float)m1.m11;
/* 1650 */     this.m12 = (float)m1.m12;
/* 1651 */     this.m13 = (float)m1.m13;
/*      */     
/* 1653 */     this.m20 = (float)m1.m20;
/* 1654 */     this.m21 = (float)m1.m21;
/* 1655 */     this.m22 = (float)m1.m22;
/* 1656 */     this.m23 = (float)m1.m23;
/*      */     
/* 1658 */     this.m30 = (float)m1.m30;
/* 1659 */     this.m31 = (float)m1.m31;
/* 1660 */     this.m32 = (float)m1.m32;
/* 1661 */     this.m33 = (float)m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4f m1) {
/* 1671 */     this.m00 = m1.m00;
/* 1672 */     this.m01 = m1.m01;
/* 1673 */     this.m02 = m1.m02;
/* 1674 */     this.m03 = m1.m03;
/*      */     
/* 1676 */     this.m10 = m1.m10;
/* 1677 */     this.m11 = m1.m11;
/* 1678 */     this.m12 = m1.m12;
/* 1679 */     this.m13 = m1.m13;
/*      */     
/* 1681 */     this.m20 = m1.m20;
/* 1682 */     this.m21 = m1.m21;
/* 1683 */     this.m22 = m1.m22;
/* 1684 */     this.m23 = m1.m23;
/*      */     
/* 1686 */     this.m30 = m1.m30;
/* 1687 */     this.m31 = m1.m31;
/* 1688 */     this.m32 = m1.m32;
/* 1689 */     this.m33 = m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert(Matrix4f m1) {
/* 1700 */     invertGeneral(m1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert() {
/* 1708 */     invertGeneral(this);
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
/*      */   final void invertGeneral(Matrix4f m1) {
/* 1720 */     double[] temp = new double[16];
/* 1721 */     double[] result = new double[16];
/* 1722 */     int[] row_perm = new int[4];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1729 */     temp[0] = m1.m00;
/* 1730 */     temp[1] = m1.m01;
/* 1731 */     temp[2] = m1.m02;
/* 1732 */     temp[3] = m1.m03;
/*      */     
/* 1734 */     temp[4] = m1.m10;
/* 1735 */     temp[5] = m1.m11;
/* 1736 */     temp[6] = m1.m12;
/* 1737 */     temp[7] = m1.m13;
/*      */     
/* 1739 */     temp[8] = m1.m20;
/* 1740 */     temp[9] = m1.m21;
/* 1741 */     temp[10] = m1.m22;
/* 1742 */     temp[11] = m1.m23;
/*      */     
/* 1744 */     temp[12] = m1.m30;
/* 1745 */     temp[13] = m1.m31;
/* 1746 */     temp[14] = m1.m32;
/* 1747 */     temp[15] = m1.m33;
/*      */ 
/*      */     
/* 1750 */     if (!luDecomposition(temp, row_perm))
/*      */     {
/* 1752 */       throw new SingularMatrixException(VecMathI18N.getString("Matrix4f12"));
/*      */     }
/*      */ 
/*      */     
/* 1756 */     for (int i = 0; i < 16; ) { result[i] = 0.0D; i++; }
/* 1757 */      result[0] = 1.0D; result[5] = 1.0D; result[10] = 1.0D; result[15] = 1.0D;
/* 1758 */     luBacksubstitution(temp, row_perm, result);
/*      */     
/* 1760 */     this.m00 = (float)result[0];
/* 1761 */     this.m01 = (float)result[1];
/* 1762 */     this.m02 = (float)result[2];
/* 1763 */     this.m03 = (float)result[3];
/*      */     
/* 1765 */     this.m10 = (float)result[4];
/* 1766 */     this.m11 = (float)result[5];
/* 1767 */     this.m12 = (float)result[6];
/* 1768 */     this.m13 = (float)result[7];
/*      */     
/* 1770 */     this.m20 = (float)result[8];
/* 1771 */     this.m21 = (float)result[9];
/* 1772 */     this.m22 = (float)result[10];
/* 1773 */     this.m23 = (float)result[11];
/*      */     
/* 1775 */     this.m30 = (float)result[12];
/* 1776 */     this.m31 = (float)result[13];
/* 1777 */     this.m32 = (float)result[14];
/* 1778 */     this.m33 = (float)result[15];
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
/* 1805 */     double[] row_scale = new double[4];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1813 */     int ptr = 0;
/* 1814 */     int rs = 0;
/*      */ 
/*      */     
/* 1817 */     int i = 4;
/* 1818 */     while (i-- != 0) {
/* 1819 */       double big = 0.0D;
/*      */ 
/*      */       
/* 1822 */       int k = 4;
/* 1823 */       while (k-- != 0) {
/* 1824 */         double temp = matrix0[ptr++];
/* 1825 */         temp = Math.abs(temp);
/* 1826 */         if (temp > big) {
/* 1827 */           big = temp;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1832 */       if (big == 0.0D) {
/* 1833 */         return false;
/*      */       }
/* 1835 */       row_scale[rs++] = 1.0D / big;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1843 */     int mtx = 0;
/*      */ 
/*      */     
/* 1846 */     for (int j = 0; j < 4; j++) {
/*      */       int k;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1852 */       for (k = 0; k < j; k++) {
/* 1853 */         int target = mtx + 4 * k + j;
/* 1854 */         double sum = matrix0[target];
/* 1855 */         int m = k;
/* 1856 */         int p1 = mtx + 4 * k;
/* 1857 */         int p2 = mtx + j;
/* 1858 */         while (m-- != 0) {
/* 1859 */           sum -= matrix0[p1] * matrix0[p2];
/* 1860 */           p1++;
/* 1861 */           p2 += 4;
/*      */         } 
/* 1863 */         matrix0[target] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1868 */       double big = 0.0D;
/* 1869 */       int imax = -1;
/* 1870 */       for (k = j; k < 4; k++) {
/* 1871 */         int target = mtx + 4 * k + j;
/* 1872 */         double sum = matrix0[target];
/* 1873 */         int m = j;
/* 1874 */         int p1 = mtx + 4 * k;
/* 1875 */         int p2 = mtx + j;
/* 1876 */         while (m-- != 0) {
/* 1877 */           sum -= matrix0[p1] * matrix0[p2];
/* 1878 */           p1++;
/* 1879 */           p2 += 4;
/*      */         } 
/* 1881 */         matrix0[target] = sum;
/*      */         
/*      */         double temp;
/* 1884 */         if ((temp = row_scale[k] * Math.abs(sum)) >= big) {
/* 1885 */           big = temp;
/* 1886 */           imax = k;
/*      */         } 
/*      */       } 
/*      */       
/* 1890 */       if (imax < 0) {
/* 1891 */         throw new RuntimeException(VecMathI18N.getString("Matrix4f13"));
/*      */       }
/*      */ 
/*      */       
/* 1895 */       if (j != imax) {
/*      */         
/* 1897 */         int m = 4;
/* 1898 */         int p1 = mtx + 4 * imax;
/* 1899 */         int p2 = mtx + 4 * j;
/* 1900 */         while (m-- != 0) {
/* 1901 */           double temp = matrix0[p1];
/* 1902 */           matrix0[p1++] = matrix0[p2];
/* 1903 */           matrix0[p2++] = temp;
/*      */         } 
/*      */ 
/*      */         
/* 1907 */         row_scale[imax] = row_scale[j];
/*      */       } 
/*      */ 
/*      */       
/* 1911 */       row_perm[j] = imax;
/*      */ 
/*      */       
/* 1914 */       if (matrix0[mtx + 4 * j + j] == 0.0D) {
/* 1915 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1919 */       if (j != 3) {
/* 1920 */         double temp = 1.0D / matrix0[mtx + 4 * j + j];
/* 1921 */         int target = mtx + 4 * (j + 1) + j;
/* 1922 */         k = 3 - j;
/* 1923 */         while (k-- != 0) {
/* 1924 */           matrix0[target] = matrix0[target] * temp;
/* 1925 */           target += 4;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1931 */     return true;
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
/* 1961 */     int rp = 0;
/*      */ 
/*      */     
/* 1964 */     for (int k = 0; k < 4; k++) {
/*      */       
/* 1966 */       int cv = k;
/* 1967 */       int ii = -1;
/*      */ 
/*      */       
/* 1970 */       for (int i = 0; i < 4; i++) {
/*      */ 
/*      */         
/* 1973 */         int ip = row_perm[rp + i];
/* 1974 */         double sum = matrix2[cv + 4 * ip];
/* 1975 */         matrix2[cv + 4 * ip] = matrix2[cv + 4 * i];
/* 1976 */         if (ii >= 0) {
/*      */           
/* 1978 */           int m = i * 4;
/* 1979 */           for (int j = ii; j <= i - 1; j++) {
/* 1980 */             sum -= matrix1[m + j] * matrix2[cv + 4 * j];
/*      */           }
/*      */         }
/* 1983 */         else if (sum != 0.0D) {
/* 1984 */           ii = i;
/*      */         } 
/* 1986 */         matrix2[cv + 4 * i] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1991 */       int rv = 12;
/* 1992 */       matrix2[cv + 12] = matrix2[cv + 12] / matrix1[rv + 3];
/*      */       
/* 1994 */       rv -= 4;
/* 1995 */       matrix2[cv + 8] = (matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 2];
/*      */ 
/*      */       
/* 1998 */       rv -= 4;
/* 1999 */       matrix2[cv + 4] = (matrix2[cv + 4] - matrix1[rv + 2] * matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 1];
/*      */ 
/*      */ 
/*      */       
/* 2003 */       rv -= 4;
/* 2004 */       matrix2[cv + 0] = (matrix2[cv + 0] - matrix1[rv + 1] * matrix2[cv + 4] - matrix1[rv + 2] * matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 0];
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
/*      */ 
/*      */   
/*      */   public final float determinant() {
/* 2021 */     float det = this.m00 * (this.m11 * this.m22 * this.m33 + this.m12 * this.m23 * this.m31 + this.m13 * this.m21 * this.m32 - this.m13 * this.m22 * this.m31 - this.m11 * this.m23 * this.m32 - this.m12 * this.m21 * this.m33);
/*      */     
/* 2023 */     det -= this.m01 * (this.m10 * this.m22 * this.m33 + this.m12 * this.m23 * this.m30 + this.m13 * this.m20 * this.m32 - this.m13 * this.m22 * this.m30 - this.m10 * this.m23 * this.m32 - this.m12 * this.m20 * this.m33);
/*      */     
/* 2025 */     det += this.m02 * (this.m10 * this.m21 * this.m33 + this.m11 * this.m23 * this.m30 + this.m13 * this.m20 * this.m31 - this.m13 * this.m21 * this.m30 - this.m10 * this.m23 * this.m31 - this.m11 * this.m20 * this.m33);
/*      */     
/* 2027 */     det -= this.m03 * (this.m10 * this.m21 * this.m32 + this.m11 * this.m22 * this.m30 + this.m12 * this.m20 * this.m31 - this.m12 * this.m21 * this.m30 - this.m10 * this.m22 * this.m31 - this.m11 * this.m20 * this.m32);
/*      */ 
/*      */     
/* 2030 */     return det;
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
/* 2042 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02; this.m03 = 0.0F;
/* 2043 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12; this.m13 = 0.0F;
/* 2044 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22; this.m23 = 0.0F;
/* 2045 */     this.m30 = 0.0F; this.m31 = 0.0F; this.m32 = 0.0F; this.m33 = 1.0F;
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
/* 2057 */     this.m00 = (float)m1.m00; this.m01 = (float)m1.m01; this.m02 = (float)m1.m02; this.m03 = 0.0F;
/* 2058 */     this.m10 = (float)m1.m10; this.m11 = (float)m1.m11; this.m12 = (float)m1.m12; this.m13 = 0.0F;
/* 2059 */     this.m20 = (float)m1.m20; this.m21 = (float)m1.m21; this.m22 = (float)m1.m22; this.m23 = 0.0F;
/* 2060 */     this.m30 = 0.0F; this.m31 = 0.0F; this.m32 = 0.0F; this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(float scale) {
/* 2070 */     this.m00 = scale;
/* 2071 */     this.m01 = 0.0F;
/* 2072 */     this.m02 = 0.0F;
/* 2073 */     this.m03 = 0.0F;
/*      */     
/* 2075 */     this.m10 = 0.0F;
/* 2076 */     this.m11 = scale;
/* 2077 */     this.m12 = 0.0F;
/* 2078 */     this.m13 = 0.0F;
/*      */     
/* 2080 */     this.m20 = 0.0F;
/* 2081 */     this.m21 = 0.0F;
/* 2082 */     this.m22 = scale;
/* 2083 */     this.m23 = 0.0F;
/*      */     
/* 2085 */     this.m30 = 0.0F;
/* 2086 */     this.m31 = 0.0F;
/* 2087 */     this.m32 = 0.0F;
/* 2088 */     this.m33 = 1.0F;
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
/* 2099 */     this.m00 = m[0];
/* 2100 */     this.m01 = m[1];
/* 2101 */     this.m02 = m[2];
/* 2102 */     this.m03 = m[3];
/* 2103 */     this.m10 = m[4];
/* 2104 */     this.m11 = m[5];
/* 2105 */     this.m12 = m[6];
/* 2106 */     this.m13 = m[7];
/* 2107 */     this.m20 = m[8];
/* 2108 */     this.m21 = m[9];
/* 2109 */     this.m22 = m[10];
/* 2110 */     this.m23 = m[11];
/* 2111 */     this.m30 = m[12];
/* 2112 */     this.m31 = m[13];
/* 2113 */     this.m32 = m[14];
/* 2114 */     this.m33 = m[15];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Vector3f v1) {
/* 2124 */     this.m00 = 1.0F;
/* 2125 */     this.m01 = 0.0F;
/* 2126 */     this.m02 = 0.0F;
/* 2127 */     this.m03 = v1.x;
/*      */     
/* 2129 */     this.m10 = 0.0F;
/* 2130 */     this.m11 = 1.0F;
/* 2131 */     this.m12 = 0.0F;
/* 2132 */     this.m13 = v1.y;
/*      */     
/* 2134 */     this.m20 = 0.0F;
/* 2135 */     this.m21 = 0.0F;
/* 2136 */     this.m22 = 1.0F;
/* 2137 */     this.m23 = v1.z;
/*      */     
/* 2139 */     this.m30 = 0.0F;
/* 2140 */     this.m31 = 0.0F;
/* 2141 */     this.m32 = 0.0F;
/* 2142 */     this.m33 = 1.0F;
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
/*      */   public final void set(float scale, Vector3f t1) {
/* 2154 */     this.m00 = scale;
/* 2155 */     this.m01 = 0.0F;
/* 2156 */     this.m02 = 0.0F;
/* 2157 */     this.m03 = t1.x;
/*      */     
/* 2159 */     this.m10 = 0.0F;
/* 2160 */     this.m11 = scale;
/* 2161 */     this.m12 = 0.0F;
/* 2162 */     this.m13 = t1.y;
/*      */     
/* 2164 */     this.m20 = 0.0F;
/* 2165 */     this.m21 = 0.0F;
/* 2166 */     this.m22 = scale;
/* 2167 */     this.m23 = t1.z;
/*      */     
/* 2169 */     this.m30 = 0.0F;
/* 2170 */     this.m31 = 0.0F;
/* 2171 */     this.m32 = 0.0F;
/* 2172 */     this.m33 = 1.0F;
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
/*      */   public final void set(Vector3f t1, float scale) {
/* 2184 */     this.m00 = scale;
/* 2185 */     this.m01 = 0.0F;
/* 2186 */     this.m02 = 0.0F;
/* 2187 */     this.m03 = scale * t1.x;
/*      */     
/* 2189 */     this.m10 = 0.0F;
/* 2190 */     this.m11 = scale;
/* 2191 */     this.m12 = 0.0F;
/* 2192 */     this.m13 = scale * t1.y;
/*      */     
/* 2194 */     this.m20 = 0.0F;
/* 2195 */     this.m21 = 0.0F;
/* 2196 */     this.m22 = scale;
/* 2197 */     this.m23 = scale * t1.z;
/*      */     
/* 2199 */     this.m30 = 0.0F;
/* 2200 */     this.m31 = 0.0F;
/* 2201 */     this.m32 = 0.0F;
/* 2202 */     this.m33 = 1.0F;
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
/*      */   public final void set(Matrix3f m1, Vector3f t1, float scale) {
/* 2215 */     this.m00 = m1.m00 * scale;
/* 2216 */     this.m01 = m1.m01 * scale;
/* 2217 */     this.m02 = m1.m02 * scale;
/* 2218 */     this.m03 = t1.x;
/*      */     
/* 2220 */     this.m10 = m1.m10 * scale;
/* 2221 */     this.m11 = m1.m11 * scale;
/* 2222 */     this.m12 = m1.m12 * scale;
/* 2223 */     this.m13 = t1.y;
/*      */     
/* 2225 */     this.m20 = m1.m20 * scale;
/* 2226 */     this.m21 = m1.m21 * scale;
/* 2227 */     this.m22 = m1.m22 * scale;
/* 2228 */     this.m23 = t1.z;
/*      */     
/* 2230 */     this.m30 = 0.0F;
/* 2231 */     this.m31 = 0.0F;
/* 2232 */     this.m32 = 0.0F;
/* 2233 */     this.m33 = 1.0F;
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
/*      */   public final void set(Matrix3d m1, Vector3d t1, double scale) {
/* 2246 */     this.m00 = (float)(m1.m00 * scale);
/* 2247 */     this.m01 = (float)(m1.m01 * scale);
/* 2248 */     this.m02 = (float)(m1.m02 * scale);
/* 2249 */     this.m03 = (float)t1.x;
/*      */     
/* 2251 */     this.m10 = (float)(m1.m10 * scale);
/* 2252 */     this.m11 = (float)(m1.m11 * scale);
/* 2253 */     this.m12 = (float)(m1.m12 * scale);
/* 2254 */     this.m13 = (float)t1.y;
/*      */     
/* 2256 */     this.m20 = (float)(m1.m20 * scale);
/* 2257 */     this.m21 = (float)(m1.m21 * scale);
/* 2258 */     this.m22 = (float)(m1.m22 * scale);
/* 2259 */     this.m23 = (float)t1.z;
/*      */     
/* 2261 */     this.m30 = 0.0F;
/* 2262 */     this.m31 = 0.0F;
/* 2263 */     this.m32 = 0.0F;
/* 2264 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setTranslation(Vector3f trans) {
/* 2275 */     this.m03 = trans.x;
/* 2276 */     this.m13 = trans.y;
/* 2277 */     this.m23 = trans.z;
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
/*      */   public final void rotX(float angle) {
/* 2290 */     float sinAngle = (float)Math.sin(angle);
/* 2291 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 2293 */     this.m00 = 1.0F;
/* 2294 */     this.m01 = 0.0F;
/* 2295 */     this.m02 = 0.0F;
/* 2296 */     this.m03 = 0.0F;
/*      */     
/* 2298 */     this.m10 = 0.0F;
/* 2299 */     this.m11 = cosAngle;
/* 2300 */     this.m12 = -sinAngle;
/* 2301 */     this.m13 = 0.0F;
/*      */     
/* 2303 */     this.m20 = 0.0F;
/* 2304 */     this.m21 = sinAngle;
/* 2305 */     this.m22 = cosAngle;
/* 2306 */     this.m23 = 0.0F;
/*      */     
/* 2308 */     this.m30 = 0.0F;
/* 2309 */     this.m31 = 0.0F;
/* 2310 */     this.m32 = 0.0F;
/* 2311 */     this.m33 = 1.0F;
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
/* 2323 */     float sinAngle = (float)Math.sin(angle);
/* 2324 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 2326 */     this.m00 = cosAngle;
/* 2327 */     this.m01 = 0.0F;
/* 2328 */     this.m02 = sinAngle;
/* 2329 */     this.m03 = 0.0F;
/*      */     
/* 2331 */     this.m10 = 0.0F;
/* 2332 */     this.m11 = 1.0F;
/* 2333 */     this.m12 = 0.0F;
/* 2334 */     this.m13 = 0.0F;
/*      */     
/* 2336 */     this.m20 = -sinAngle;
/* 2337 */     this.m21 = 0.0F;
/* 2338 */     this.m22 = cosAngle;
/* 2339 */     this.m23 = 0.0F;
/*      */     
/* 2341 */     this.m30 = 0.0F;
/* 2342 */     this.m31 = 0.0F;
/* 2343 */     this.m32 = 0.0F;
/* 2344 */     this.m33 = 1.0F;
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
/* 2356 */     float sinAngle = (float)Math.sin(angle);
/* 2357 */     float cosAngle = (float)Math.cos(angle);
/*      */     
/* 2359 */     this.m00 = cosAngle;
/* 2360 */     this.m01 = -sinAngle;
/* 2361 */     this.m02 = 0.0F;
/* 2362 */     this.m03 = 0.0F;
/*      */     
/* 2364 */     this.m10 = sinAngle;
/* 2365 */     this.m11 = cosAngle;
/* 2366 */     this.m12 = 0.0F;
/* 2367 */     this.m13 = 0.0F;
/*      */     
/* 2369 */     this.m20 = 0.0F;
/* 2370 */     this.m21 = 0.0F;
/* 2371 */     this.m22 = 1.0F;
/* 2372 */     this.m23 = 0.0F;
/*      */     
/* 2374 */     this.m30 = 0.0F;
/* 2375 */     this.m31 = 0.0F;
/* 2376 */     this.m32 = 0.0F;
/* 2377 */     this.m33 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(float scalar) {
/* 2386 */     this.m00 *= scalar;
/* 2387 */     this.m01 *= scalar;
/* 2388 */     this.m02 *= scalar;
/* 2389 */     this.m03 *= scalar;
/* 2390 */     this.m10 *= scalar;
/* 2391 */     this.m11 *= scalar;
/* 2392 */     this.m12 *= scalar;
/* 2393 */     this.m13 *= scalar;
/* 2394 */     this.m20 *= scalar;
/* 2395 */     this.m21 *= scalar;
/* 2396 */     this.m22 *= scalar;
/* 2397 */     this.m23 *= scalar;
/* 2398 */     this.m30 *= scalar;
/* 2399 */     this.m31 *= scalar;
/* 2400 */     this.m32 *= scalar;
/* 2401 */     this.m33 *= scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(float scalar, Matrix4f m1) {
/* 2412 */     m1.m00 *= scalar;
/* 2413 */     m1.m01 *= scalar;
/* 2414 */     m1.m02 *= scalar;
/* 2415 */     m1.m03 *= scalar;
/* 2416 */     m1.m10 *= scalar;
/* 2417 */     m1.m11 *= scalar;
/* 2418 */     m1.m12 *= scalar;
/* 2419 */     m1.m13 *= scalar;
/* 2420 */     m1.m20 *= scalar;
/* 2421 */     m1.m21 *= scalar;
/* 2422 */     m1.m22 *= scalar;
/* 2423 */     m1.m23 *= scalar;
/* 2424 */     m1.m30 *= scalar;
/* 2425 */     m1.m31 *= scalar;
/* 2426 */     m1.m32 *= scalar;
/* 2427 */     m1.m33 *= scalar;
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
/*      */   public final void mul(Matrix4f m1) {
/* 2442 */     float m00 = this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20 + this.m03 * m1.m30;
/*      */     
/* 2444 */     float m01 = this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21 + this.m03 * m1.m31;
/*      */     
/* 2446 */     float m02 = this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22 + this.m03 * m1.m32;
/*      */     
/* 2448 */     float m03 = this.m00 * m1.m03 + this.m01 * m1.m13 + this.m02 * m1.m23 + this.m03 * m1.m33;
/*      */ 
/*      */     
/* 2451 */     float m10 = this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20 + this.m13 * m1.m30;
/*      */     
/* 2453 */     float m11 = this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21 + this.m13 * m1.m31;
/*      */     
/* 2455 */     float m12 = this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22 + this.m13 * m1.m32;
/*      */     
/* 2457 */     float m13 = this.m10 * m1.m03 + this.m11 * m1.m13 + this.m12 * m1.m23 + this.m13 * m1.m33;
/*      */ 
/*      */     
/* 2460 */     float m20 = this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20 + this.m23 * m1.m30;
/*      */     
/* 2462 */     float m21 = this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21 + this.m23 * m1.m31;
/*      */     
/* 2464 */     float m22 = this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22 + this.m23 * m1.m32;
/*      */     
/* 2466 */     float m23 = this.m20 * m1.m03 + this.m21 * m1.m13 + this.m22 * m1.m23 + this.m23 * m1.m33;
/*      */ 
/*      */     
/* 2469 */     float m30 = this.m30 * m1.m00 + this.m31 * m1.m10 + this.m32 * m1.m20 + this.m33 * m1.m30;
/*      */     
/* 2471 */     float m31 = this.m30 * m1.m01 + this.m31 * m1.m11 + this.m32 * m1.m21 + this.m33 * m1.m31;
/*      */     
/* 2473 */     float m32 = this.m30 * m1.m02 + this.m31 * m1.m12 + this.m32 * m1.m22 + this.m33 * m1.m32;
/*      */     
/* 2475 */     float m33 = this.m30 * m1.m03 + this.m31 * m1.m13 + this.m32 * m1.m23 + this.m33 * m1.m33;
/*      */ 
/*      */     
/* 2478 */     this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2479 */     this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2480 */     this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2481 */     this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(Matrix4f m1, Matrix4f m2) {
/* 2492 */     if (this != m1 && this != m2) {
/*      */       
/* 2494 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20 + m1.m03 * m2.m30;
/*      */       
/* 2496 */       this.m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21 + m1.m03 * m2.m31;
/*      */       
/* 2498 */       this.m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22 + m1.m03 * m2.m32;
/*      */       
/* 2500 */       this.m03 = m1.m00 * m2.m03 + m1.m01 * m2.m13 + m1.m02 * m2.m23 + m1.m03 * m2.m33;
/*      */ 
/*      */       
/* 2503 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20 + m1.m13 * m2.m30;
/*      */       
/* 2505 */       this.m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21 + m1.m13 * m2.m31;
/*      */       
/* 2507 */       this.m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22 + m1.m13 * m2.m32;
/*      */       
/* 2509 */       this.m13 = m1.m10 * m2.m03 + m1.m11 * m2.m13 + m1.m12 * m2.m23 + m1.m13 * m2.m33;
/*      */ 
/*      */       
/* 2512 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20 + m1.m23 * m2.m30;
/*      */       
/* 2514 */       this.m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21 + m1.m23 * m2.m31;
/*      */       
/* 2516 */       this.m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22 + m1.m23 * m2.m32;
/*      */       
/* 2518 */       this.m23 = m1.m20 * m2.m03 + m1.m21 * m2.m13 + m1.m22 * m2.m23 + m1.m23 * m2.m33;
/*      */ 
/*      */       
/* 2521 */       this.m30 = m1.m30 * m2.m00 + m1.m31 * m2.m10 + m1.m32 * m2.m20 + m1.m33 * m2.m30;
/*      */       
/* 2523 */       this.m31 = m1.m30 * m2.m01 + m1.m31 * m2.m11 + m1.m32 * m2.m21 + m1.m33 * m2.m31;
/*      */       
/* 2525 */       this.m32 = m1.m30 * m2.m02 + m1.m31 * m2.m12 + m1.m32 * m2.m22 + m1.m33 * m2.m32;
/*      */       
/* 2527 */       this.m33 = m1.m30 * m2.m03 + m1.m31 * m2.m13 + m1.m32 * m2.m23 + m1.m33 * m2.m33;
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 2534 */       float m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20 + m1.m03 * m2.m30;
/* 2535 */       float m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21 + m1.m03 * m2.m31;
/* 2536 */       float m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22 + m1.m03 * m2.m32;
/* 2537 */       float m03 = m1.m00 * m2.m03 + m1.m01 * m2.m13 + m1.m02 * m2.m23 + m1.m03 * m2.m33;
/*      */       
/* 2539 */       float m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20 + m1.m13 * m2.m30;
/* 2540 */       float m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21 + m1.m13 * m2.m31;
/* 2541 */       float m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22 + m1.m13 * m2.m32;
/* 2542 */       float m13 = m1.m10 * m2.m03 + m1.m11 * m2.m13 + m1.m12 * m2.m23 + m1.m13 * m2.m33;
/*      */       
/* 2544 */       float m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20 + m1.m23 * m2.m30;
/* 2545 */       float m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21 + m1.m23 * m2.m31;
/* 2546 */       float m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22 + m1.m23 * m2.m32;
/* 2547 */       float m23 = m1.m20 * m2.m03 + m1.m21 * m2.m13 + m1.m22 * m2.m23 + m1.m23 * m2.m33;
/*      */       
/* 2549 */       float m30 = m1.m30 * m2.m00 + m1.m31 * m2.m10 + m1.m32 * m2.m20 + m1.m33 * m2.m30;
/* 2550 */       float m31 = m1.m30 * m2.m01 + m1.m31 * m2.m11 + m1.m32 * m2.m21 + m1.m33 * m2.m31;
/* 2551 */       float m32 = m1.m30 * m2.m02 + m1.m31 * m2.m12 + m1.m32 * m2.m22 + m1.m33 * m2.m32;
/* 2552 */       float m33 = m1.m30 * m2.m03 + m1.m31 * m2.m13 + m1.m32 * m2.m23 + m1.m33 * m2.m33;
/*      */       
/* 2554 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2555 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2556 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2557 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeBoth(Matrix4f m1, Matrix4f m2) {
/* 2569 */     if (this != m1 && this != m2) {
/* 2570 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02 + m1.m30 * m2.m03;
/* 2571 */       this.m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12 + m1.m30 * m2.m13;
/* 2572 */       this.m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22 + m1.m30 * m2.m23;
/* 2573 */       this.m03 = m1.m00 * m2.m30 + m1.m10 * m2.m31 + m1.m20 * m2.m32 + m1.m30 * m2.m33;
/*      */       
/* 2575 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02 + m1.m31 * m2.m03;
/* 2576 */       this.m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12 + m1.m31 * m2.m13;
/* 2577 */       this.m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22 + m1.m31 * m2.m23;
/* 2578 */       this.m13 = m1.m01 * m2.m30 + m1.m11 * m2.m31 + m1.m21 * m2.m32 + m1.m31 * m2.m33;
/*      */       
/* 2580 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02 + m1.m32 * m2.m03;
/* 2581 */       this.m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12 + m1.m32 * m2.m13;
/* 2582 */       this.m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22 + m1.m32 * m2.m23;
/* 2583 */       this.m23 = m1.m02 * m2.m30 + m1.m12 * m2.m31 + m1.m22 * m2.m32 + m1.m32 * m2.m33;
/*      */       
/* 2585 */       this.m30 = m1.m03 * m2.m00 + m1.m13 * m2.m01 + m1.m23 * m2.m02 + m1.m33 * m2.m03;
/* 2586 */       this.m31 = m1.m03 * m2.m10 + m1.m13 * m2.m11 + m1.m23 * m2.m12 + m1.m33 * m2.m13;
/* 2587 */       this.m32 = m1.m03 * m2.m20 + m1.m13 * m2.m21 + m1.m23 * m2.m22 + m1.m33 * m2.m23;
/* 2588 */       this.m33 = m1.m03 * m2.m30 + m1.m13 * m2.m31 + m1.m23 * m2.m32 + m1.m33 * m2.m33;
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 2595 */       float m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02 + m1.m30 * m2.m03;
/* 2596 */       float m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12 + m1.m30 * m2.m13;
/* 2597 */       float m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22 + m1.m30 * m2.m23;
/* 2598 */       float m03 = m1.m00 * m2.m30 + m1.m10 * m2.m31 + m1.m20 * m2.m32 + m1.m30 * m2.m33;
/*      */       
/* 2600 */       float m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02 + m1.m31 * m2.m03;
/* 2601 */       float m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12 + m1.m31 * m2.m13;
/* 2602 */       float m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22 + m1.m31 * m2.m23;
/* 2603 */       float m13 = m1.m01 * m2.m30 + m1.m11 * m2.m31 + m1.m21 * m2.m32 + m1.m31 * m2.m33;
/*      */       
/* 2605 */       float m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02 + m1.m32 * m2.m03;
/* 2606 */       float m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12 + m1.m32 * m2.m13;
/* 2607 */       float m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22 + m1.m32 * m2.m23;
/* 2608 */       float m23 = m1.m02 * m2.m30 + m1.m12 * m2.m31 + m1.m22 * m2.m32 + m1.m32 * m2.m33;
/*      */       
/* 2610 */       float m30 = m1.m03 * m2.m00 + m1.m13 * m2.m01 + m1.m23 * m2.m02 + m1.m33 * m2.m03;
/* 2611 */       float m31 = m1.m03 * m2.m10 + m1.m13 * m2.m11 + m1.m23 * m2.m12 + m1.m33 * m2.m13;
/* 2612 */       float m32 = m1.m03 * m2.m20 + m1.m13 * m2.m21 + m1.m23 * m2.m22 + m1.m33 * m2.m23;
/* 2613 */       float m33 = m1.m03 * m2.m30 + m1.m13 * m2.m31 + m1.m23 * m2.m32 + m1.m33 * m2.m33;
/*      */       
/* 2615 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2616 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2617 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2618 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeRight(Matrix4f m1, Matrix4f m2) {
/* 2631 */     if (this != m1 && this != m2) {
/* 2632 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02 + m1.m03 * m2.m03;
/* 2633 */       this.m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12 + m1.m03 * m2.m13;
/* 2634 */       this.m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22 + m1.m03 * m2.m23;
/* 2635 */       this.m03 = m1.m00 * m2.m30 + m1.m01 * m2.m31 + m1.m02 * m2.m32 + m1.m03 * m2.m33;
/*      */       
/* 2637 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02 + m1.m13 * m2.m03;
/* 2638 */       this.m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12 + m1.m13 * m2.m13;
/* 2639 */       this.m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22 + m1.m13 * m2.m23;
/* 2640 */       this.m13 = m1.m10 * m2.m30 + m1.m11 * m2.m31 + m1.m12 * m2.m32 + m1.m13 * m2.m33;
/*      */       
/* 2642 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02 + m1.m23 * m2.m03;
/* 2643 */       this.m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12 + m1.m23 * m2.m13;
/* 2644 */       this.m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22 + m1.m23 * m2.m23;
/* 2645 */       this.m23 = m1.m20 * m2.m30 + m1.m21 * m2.m31 + m1.m22 * m2.m32 + m1.m23 * m2.m33;
/*      */       
/* 2647 */       this.m30 = m1.m30 * m2.m00 + m1.m31 * m2.m01 + m1.m32 * m2.m02 + m1.m33 * m2.m03;
/* 2648 */       this.m31 = m1.m30 * m2.m10 + m1.m31 * m2.m11 + m1.m32 * m2.m12 + m1.m33 * m2.m13;
/* 2649 */       this.m32 = m1.m30 * m2.m20 + m1.m31 * m2.m21 + m1.m32 * m2.m22 + m1.m33 * m2.m23;
/* 2650 */       this.m33 = m1.m30 * m2.m30 + m1.m31 * m2.m31 + m1.m32 * m2.m32 + m1.m33 * m2.m33;
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 2657 */       float m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02 + m1.m03 * m2.m03;
/* 2658 */       float m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12 + m1.m03 * m2.m13;
/* 2659 */       float m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22 + m1.m03 * m2.m23;
/* 2660 */       float m03 = m1.m00 * m2.m30 + m1.m01 * m2.m31 + m1.m02 * m2.m32 + m1.m03 * m2.m33;
/*      */       
/* 2662 */       float m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02 + m1.m13 * m2.m03;
/* 2663 */       float m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12 + m1.m13 * m2.m13;
/* 2664 */       float m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22 + m1.m13 * m2.m23;
/* 2665 */       float m13 = m1.m10 * m2.m30 + m1.m11 * m2.m31 + m1.m12 * m2.m32 + m1.m13 * m2.m33;
/*      */       
/* 2667 */       float m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02 + m1.m23 * m2.m03;
/* 2668 */       float m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12 + m1.m23 * m2.m13;
/* 2669 */       float m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22 + m1.m23 * m2.m23;
/* 2670 */       float m23 = m1.m20 * m2.m30 + m1.m21 * m2.m31 + m1.m22 * m2.m32 + m1.m23 * m2.m33;
/*      */       
/* 2672 */       float m30 = m1.m30 * m2.m00 + m1.m31 * m2.m01 + m1.m32 * m2.m02 + m1.m33 * m2.m03;
/* 2673 */       float m31 = m1.m30 * m2.m10 + m1.m31 * m2.m11 + m1.m32 * m2.m12 + m1.m33 * m2.m13;
/* 2674 */       float m32 = m1.m30 * m2.m20 + m1.m31 * m2.m21 + m1.m32 * m2.m22 + m1.m33 * m2.m23;
/* 2675 */       float m33 = m1.m30 * m2.m30 + m1.m31 * m2.m31 + m1.m32 * m2.m32 + m1.m33 * m2.m33;
/*      */       
/* 2677 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2678 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2679 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2680 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeLeft(Matrix4f m1, Matrix4f m2) {
/* 2694 */     if (this != m1 && this != m2) {
/* 2695 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20 + m1.m30 * m2.m30;
/* 2696 */       this.m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21 + m1.m30 * m2.m31;
/* 2697 */       this.m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22 + m1.m30 * m2.m32;
/* 2698 */       this.m03 = m1.m00 * m2.m03 + m1.m10 * m2.m13 + m1.m20 * m2.m23 + m1.m30 * m2.m33;
/*      */       
/* 2700 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20 + m1.m31 * m2.m30;
/* 2701 */       this.m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21 + m1.m31 * m2.m31;
/* 2702 */       this.m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22 + m1.m31 * m2.m32;
/* 2703 */       this.m13 = m1.m01 * m2.m03 + m1.m11 * m2.m13 + m1.m21 * m2.m23 + m1.m31 * m2.m33;
/*      */       
/* 2705 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20 + m1.m32 * m2.m30;
/* 2706 */       this.m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21 + m1.m32 * m2.m31;
/* 2707 */       this.m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22 + m1.m32 * m2.m32;
/* 2708 */       this.m23 = m1.m02 * m2.m03 + m1.m12 * m2.m13 + m1.m22 * m2.m23 + m1.m32 * m2.m33;
/*      */       
/* 2710 */       this.m30 = m1.m03 * m2.m00 + m1.m13 * m2.m10 + m1.m23 * m2.m20 + m1.m33 * m2.m30;
/* 2711 */       this.m31 = m1.m03 * m2.m01 + m1.m13 * m2.m11 + m1.m23 * m2.m21 + m1.m33 * m2.m31;
/* 2712 */       this.m32 = m1.m03 * m2.m02 + m1.m13 * m2.m12 + m1.m23 * m2.m22 + m1.m33 * m2.m32;
/* 2713 */       this.m33 = m1.m03 * m2.m03 + m1.m13 * m2.m13 + m1.m23 * m2.m23 + m1.m33 * m2.m33;
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/* 2722 */       float m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20 + m1.m30 * m2.m30;
/* 2723 */       float m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21 + m1.m30 * m2.m31;
/* 2724 */       float m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22 + m1.m30 * m2.m32;
/* 2725 */       float m03 = m1.m00 * m2.m03 + m1.m10 * m2.m13 + m1.m20 * m2.m23 + m1.m30 * m2.m33;
/*      */       
/* 2727 */       float m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20 + m1.m31 * m2.m30;
/* 2728 */       float m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21 + m1.m31 * m2.m31;
/* 2729 */       float m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22 + m1.m31 * m2.m32;
/* 2730 */       float m13 = m1.m01 * m2.m03 + m1.m11 * m2.m13 + m1.m21 * m2.m23 + m1.m31 * m2.m33;
/*      */       
/* 2732 */       float m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20 + m1.m32 * m2.m30;
/* 2733 */       float m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21 + m1.m32 * m2.m31;
/* 2734 */       float m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22 + m1.m32 * m2.m32;
/* 2735 */       float m23 = m1.m02 * m2.m03 + m1.m12 * m2.m13 + m1.m22 * m2.m23 + m1.m32 * m2.m33;
/*      */       
/* 2737 */       float m30 = m1.m03 * m2.m00 + m1.m13 * m2.m10 + m1.m23 * m2.m20 + m1.m33 * m2.m30;
/* 2738 */       float m31 = m1.m03 * m2.m01 + m1.m13 * m2.m11 + m1.m23 * m2.m21 + m1.m33 * m2.m31;
/* 2739 */       float m32 = m1.m03 * m2.m02 + m1.m13 * m2.m12 + m1.m23 * m2.m22 + m1.m33 * m2.m32;
/* 2740 */       float m33 = m1.m03 * m2.m03 + m1.m13 * m2.m13 + m1.m23 * m2.m23 + m1.m33 * m2.m33;
/*      */       
/* 2742 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2743 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2744 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2745 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public boolean equals(Matrix4f m1) {
/*      */     try {
/* 2760 */       return (this.m00 == m1.m00 && this.m01 == m1.m01 && this.m02 == m1.m02 && this.m03 == m1.m03 && this.m10 == m1.m10 && this.m11 == m1.m11 && this.m12 == m1.m12 && this.m13 == m1.m13 && this.m20 == m1.m20 && this.m21 == m1.m21 && this.m22 == m1.m22 && this.m23 == m1.m23 && this.m30 == m1.m30 && this.m31 == m1.m31 && this.m32 == m1.m32 && this.m33 == m1.m33);
/*      */ 
/*      */     
/*      */     }
/*      */     catch (NullPointerException e2) {
/*      */ 
/*      */       
/* 2767 */       return false;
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
/* 2781 */     try { Matrix4f m2 = (Matrix4f)t1;
/* 2782 */       return (this.m00 == m2.m00 && this.m01 == m2.m01 && this.m02 == m2.m02 && this.m03 == m2.m03 && this.m10 == m2.m10 && this.m11 == m2.m11 && this.m12 == m2.m12 && this.m13 == m2.m13 && this.m20 == m2.m20 && this.m21 == m2.m21 && this.m22 == m2.m22 && this.m23 == m2.m23 && this.m30 == m2.m30 && this.m31 == m2.m31 && this.m32 == m2.m32 && this.m33 == m2.m33);
/*      */       
/*      */        }
/*      */     
/*      */     catch (ClassCastException e1)
/*      */     
/*      */     { 
/* 2789 */       return false; }
/* 2790 */     catch (NullPointerException e2) { return false; }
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
/*      */   public boolean epsilonEquals(Matrix4f m1, float epsilon) {
/* 2805 */     boolean status = true;
/*      */     
/* 2807 */     if (Math.abs(this.m00 - m1.m00) > epsilon) status = false; 
/* 2808 */     if (Math.abs(this.m01 - m1.m01) > epsilon) status = false; 
/* 2809 */     if (Math.abs(this.m02 - m1.m02) > epsilon) status = false; 
/* 2810 */     if (Math.abs(this.m03 - m1.m03) > epsilon) status = false;
/*      */     
/* 2812 */     if (Math.abs(this.m10 - m1.m10) > epsilon) status = false; 
/* 2813 */     if (Math.abs(this.m11 - m1.m11) > epsilon) status = false; 
/* 2814 */     if (Math.abs(this.m12 - m1.m12) > epsilon) status = false; 
/* 2815 */     if (Math.abs(this.m13 - m1.m13) > epsilon) status = false;
/*      */     
/* 2817 */     if (Math.abs(this.m20 - m1.m20) > epsilon) status = false; 
/* 2818 */     if (Math.abs(this.m21 - m1.m21) > epsilon) status = false; 
/* 2819 */     if (Math.abs(this.m22 - m1.m22) > epsilon) status = false; 
/* 2820 */     if (Math.abs(this.m23 - m1.m23) > epsilon) status = false;
/*      */     
/* 2822 */     if (Math.abs(this.m30 - m1.m30) > epsilon) status = false; 
/* 2823 */     if (Math.abs(this.m31 - m1.m31) > epsilon) status = false; 
/* 2824 */     if (Math.abs(this.m32 - m1.m32) > epsilon) status = false; 
/* 2825 */     if (Math.abs(this.m33 - m1.m33) > epsilon) status = false;
/*      */     
/* 2827 */     return status;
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
/* 2841 */     long bits = 1L;
/* 2842 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m00);
/* 2843 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m01);
/* 2844 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m02);
/* 2845 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m03);
/* 2846 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m10);
/* 2847 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m11);
/* 2848 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m12);
/* 2849 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m13);
/* 2850 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m20);
/* 2851 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m21);
/* 2852 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m22);
/* 2853 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m23);
/* 2854 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m30);
/* 2855 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m31);
/* 2856 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m32);
/* 2857 */     bits = 31L * bits + VecMathUtil.floatToIntBits(this.m33);
/* 2858 */     return (int)(bits ^ bits >> 32L);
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
/*      */   public final void transform(Tuple4f vec, Tuple4f vecOut) {
/* 2871 */     float x = this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w;
/*      */     
/* 2873 */     float y = this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w;
/*      */     
/* 2875 */     float z = this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w;
/*      */     
/* 2877 */     vecOut.w = this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w;
/*      */     
/* 2879 */     vecOut.x = x;
/* 2880 */     vecOut.y = y;
/* 2881 */     vecOut.z = z;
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
/*      */   public final void transform(Tuple4f vec) {
/* 2894 */     float x = this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w;
/*      */     
/* 2896 */     float y = this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w;
/*      */     
/* 2898 */     float z = this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w;
/*      */     
/* 2900 */     vec.w = this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w;
/*      */     
/* 2902 */     vec.x = x;
/* 2903 */     vec.y = y;
/* 2904 */     vec.z = z;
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
/*      */   public final void transform(Point3f point, Point3f pointOut) {
/* 2917 */     float x = this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03;
/* 2918 */     float y = this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13;
/* 2919 */     pointOut.z = this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23;
/* 2920 */     pointOut.x = x;
/* 2921 */     pointOut.y = y;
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
/*      */   public final void transform(Point3f point) {
/* 2934 */     float x = this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03;
/* 2935 */     float y = this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13;
/* 2936 */     point.z = this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23;
/* 2937 */     point.x = x;
/* 2938 */     point.y = y;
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
/*      */   public final void transform(Vector3f normal, Vector3f normalOut) {
/* 2951 */     float x = this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z;
/* 2952 */     float y = this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z;
/* 2953 */     normalOut.z = this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z;
/* 2954 */     normalOut.x = x;
/* 2955 */     normalOut.y = y;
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
/*      */   public final void transform(Vector3f normal) {
/* 2968 */     float x = this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z;
/* 2969 */     float y = this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z;
/* 2970 */     normal.z = this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z;
/* 2971 */     normal.x = x;
/* 2972 */     normal.y = y;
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
/*      */   public final void setRotation(Matrix3d m1) {
/* 2988 */     double[] tmp_rot = new double[9];
/* 2989 */     double[] tmp_scale = new double[3];
/*      */     
/* 2991 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 2993 */     this.m00 = (float)(m1.m00 * tmp_scale[0]);
/* 2994 */     this.m01 = (float)(m1.m01 * tmp_scale[1]);
/* 2995 */     this.m02 = (float)(m1.m02 * tmp_scale[2]);
/*      */     
/* 2997 */     this.m10 = (float)(m1.m10 * tmp_scale[0]);
/* 2998 */     this.m11 = (float)(m1.m11 * tmp_scale[1]);
/* 2999 */     this.m12 = (float)(m1.m12 * tmp_scale[2]);
/*      */     
/* 3001 */     this.m20 = (float)(m1.m20 * tmp_scale[0]);
/* 3002 */     this.m21 = (float)(m1.m21 * tmp_scale[1]);
/* 3003 */     this.m22 = (float)(m1.m22 * tmp_scale[2]);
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
/*      */   public final void setRotation(Matrix3f m1) {
/* 3018 */     double[] tmp_rot = new double[9];
/* 3019 */     double[] tmp_scale = new double[3];
/*      */     
/* 3021 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3023 */     this.m00 = (float)(m1.m00 * tmp_scale[0]);
/* 3024 */     this.m01 = (float)(m1.m01 * tmp_scale[1]);
/* 3025 */     this.m02 = (float)(m1.m02 * tmp_scale[2]);
/*      */     
/* 3027 */     this.m10 = (float)(m1.m10 * tmp_scale[0]);
/* 3028 */     this.m11 = (float)(m1.m11 * tmp_scale[1]);
/* 3029 */     this.m12 = (float)(m1.m12 * tmp_scale[2]);
/*      */     
/* 3031 */     this.m20 = (float)(m1.m20 * tmp_scale[0]);
/* 3032 */     this.m21 = (float)(m1.m21 * tmp_scale[1]);
/* 3033 */     this.m22 = (float)(m1.m22 * tmp_scale[2]);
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
/*      */   public final void setRotation(Quat4f q1) {
/* 3047 */     double[] tmp_rot = new double[9];
/* 3048 */     double[] tmp_scale = new double[3];
/* 3049 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3051 */     this.m00 = (float)((1.0F - 2.0F * q1.y * q1.y - 2.0F * q1.z * q1.z) * tmp_scale[0]);
/* 3052 */     this.m10 = (float)((2.0F * (q1.x * q1.y + q1.w * q1.z)) * tmp_scale[0]);
/* 3053 */     this.m20 = (float)((2.0F * (q1.x * q1.z - q1.w * q1.y)) * tmp_scale[0]);
/*      */     
/* 3055 */     this.m01 = (float)((2.0F * (q1.x * q1.y - q1.w * q1.z)) * tmp_scale[1]);
/* 3056 */     this.m11 = (float)((1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.z * q1.z) * tmp_scale[1]);
/* 3057 */     this.m21 = (float)((2.0F * (q1.y * q1.z + q1.w * q1.x)) * tmp_scale[1]);
/*      */     
/* 3059 */     this.m02 = (float)((2.0F * (q1.x * q1.z + q1.w * q1.y)) * tmp_scale[2]);
/* 3060 */     this.m12 = (float)((2.0F * (q1.y * q1.z - q1.w * q1.x)) * tmp_scale[2]);
/* 3061 */     this.m22 = (float)((1.0F - 2.0F * q1.x * q1.x - 2.0F * q1.y * q1.y) * tmp_scale[2]);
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
/*      */   public final void setRotation(Quat4d q1) {
/* 3077 */     double[] tmp_rot = new double[9];
/* 3078 */     double[] tmp_scale = new double[3];
/*      */     
/* 3080 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3082 */     this.m00 = (float)((1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z) * tmp_scale[0]);
/* 3083 */     this.m10 = (float)(2.0D * (q1.x * q1.y + q1.w * q1.z) * tmp_scale[0]);
/* 3084 */     this.m20 = (float)(2.0D * (q1.x * q1.z - q1.w * q1.y) * tmp_scale[0]);
/*      */     
/* 3086 */     this.m01 = (float)(2.0D * (q1.x * q1.y - q1.w * q1.z) * tmp_scale[1]);
/* 3087 */     this.m11 = (float)((1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z) * tmp_scale[1]);
/* 3088 */     this.m21 = (float)(2.0D * (q1.y * q1.z + q1.w * q1.x) * tmp_scale[1]);
/*      */     
/* 3090 */     this.m02 = (float)(2.0D * (q1.x * q1.z + q1.w * q1.y) * tmp_scale[2]);
/* 3091 */     this.m12 = (float)(2.0D * (q1.y * q1.z - q1.w * q1.x) * tmp_scale[2]);
/* 3092 */     this.m22 = (float)((1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y) * tmp_scale[2]);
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
/*      */   public final void setRotation(AxisAngle4f a1) {
/* 3106 */     double[] tmp_rot = new double[9];
/* 3107 */     double[] tmp_scale = new double[3];
/*      */     
/* 3109 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3111 */     double mag = Math.sqrt((a1.x * a1.x + a1.y * a1.y + a1.z * a1.z));
/* 3112 */     if (mag < 1.0E-8D) {
/* 3113 */       this.m00 = 1.0F;
/* 3114 */       this.m01 = 0.0F;
/* 3115 */       this.m02 = 0.0F;
/*      */       
/* 3117 */       this.m10 = 0.0F;
/* 3118 */       this.m11 = 1.0F;
/* 3119 */       this.m12 = 0.0F;
/*      */       
/* 3121 */       this.m20 = 0.0F;
/* 3122 */       this.m21 = 0.0F;
/* 3123 */       this.m22 = 1.0F;
/*      */     } else {
/* 3125 */       mag = 1.0D / mag;
/* 3126 */       double ax = a1.x * mag;
/* 3127 */       double ay = a1.y * mag;
/* 3128 */       double az = a1.z * mag;
/*      */       
/* 3130 */       double sinTheta = Math.sin(a1.angle);
/* 3131 */       double cosTheta = Math.cos(a1.angle);
/* 3132 */       double t = 1.0D - cosTheta;
/*      */       
/* 3134 */       double xz = (a1.x * a1.z);
/* 3135 */       double xy = (a1.x * a1.y);
/* 3136 */       double yz = (a1.y * a1.z);
/*      */       
/* 3138 */       this.m00 = (float)((t * ax * ax + cosTheta) * tmp_scale[0]);
/* 3139 */       this.m01 = (float)((t * xy - sinTheta * az) * tmp_scale[1]);
/* 3140 */       this.m02 = (float)((t * xz + sinTheta * ay) * tmp_scale[2]);
/*      */       
/* 3142 */       this.m10 = (float)((t * xy + sinTheta * az) * tmp_scale[0]);
/* 3143 */       this.m11 = (float)((t * ay * ay + cosTheta) * tmp_scale[1]);
/* 3144 */       this.m12 = (float)((t * yz - sinTheta * ax) * tmp_scale[2]);
/*      */       
/* 3146 */       this.m20 = (float)((t * xz - sinTheta * ay) * tmp_scale[0]);
/* 3147 */       this.m21 = (float)((t * yz + sinTheta * ax) * tmp_scale[1]);
/* 3148 */       this.m22 = (float)((t * az * az + cosTheta) * tmp_scale[2]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setZero() {
/* 3159 */     this.m00 = 0.0F;
/* 3160 */     this.m01 = 0.0F;
/* 3161 */     this.m02 = 0.0F;
/* 3162 */     this.m03 = 0.0F;
/* 3163 */     this.m10 = 0.0F;
/* 3164 */     this.m11 = 0.0F;
/* 3165 */     this.m12 = 0.0F;
/* 3166 */     this.m13 = 0.0F;
/* 3167 */     this.m20 = 0.0F;
/* 3168 */     this.m21 = 0.0F;
/* 3169 */     this.m22 = 0.0F;
/* 3170 */     this.m23 = 0.0F;
/* 3171 */     this.m30 = 0.0F;
/* 3172 */     this.m31 = 0.0F;
/* 3173 */     this.m32 = 0.0F;
/* 3174 */     this.m33 = 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate() {
/* 3182 */     this.m00 = -this.m00;
/* 3183 */     this.m01 = -this.m01;
/* 3184 */     this.m02 = -this.m02;
/* 3185 */     this.m03 = -this.m03;
/* 3186 */     this.m10 = -this.m10;
/* 3187 */     this.m11 = -this.m11;
/* 3188 */     this.m12 = -this.m12;
/* 3189 */     this.m13 = -this.m13;
/* 3190 */     this.m20 = -this.m20;
/* 3191 */     this.m21 = -this.m21;
/* 3192 */     this.m22 = -this.m22;
/* 3193 */     this.m23 = -this.m23;
/* 3194 */     this.m30 = -this.m30;
/* 3195 */     this.m31 = -this.m31;
/* 3196 */     this.m32 = -this.m32;
/* 3197 */     this.m33 = -this.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate(Matrix4f m1) {
/* 3207 */     this.m00 = -m1.m00;
/* 3208 */     this.m01 = -m1.m01;
/* 3209 */     this.m02 = -m1.m02;
/* 3210 */     this.m03 = -m1.m03;
/* 3211 */     this.m10 = -m1.m10;
/* 3212 */     this.m11 = -m1.m11;
/* 3213 */     this.m12 = -m1.m12;
/* 3214 */     this.m13 = -m1.m13;
/* 3215 */     this.m20 = -m1.m20;
/* 3216 */     this.m21 = -m1.m21;
/* 3217 */     this.m22 = -m1.m22;
/* 3218 */     this.m23 = -m1.m23;
/* 3219 */     this.m30 = -m1.m30;
/* 3220 */     this.m31 = -m1.m31;
/* 3221 */     this.m32 = -m1.m32;
/* 3222 */     this.m33 = -m1.m33;
/*      */   }
/*      */   
/*      */   private final void getScaleRotate(double[] scales, double[] rots) {
/* 3226 */     double[] tmp = new double[9];
/* 3227 */     tmp[0] = this.m00;
/* 3228 */     tmp[1] = this.m01;
/* 3229 */     tmp[2] = this.m02;
/*      */     
/* 3231 */     tmp[3] = this.m10;
/* 3232 */     tmp[4] = this.m11;
/* 3233 */     tmp[5] = this.m12;
/*      */     
/* 3235 */     tmp[6] = this.m20;
/* 3236 */     tmp[7] = this.m21;
/* 3237 */     tmp[8] = this.m22;
/*      */     
/* 3239 */     Matrix3d.compute_svd(tmp, scales, rots);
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
/*      */   public Object clone() {
/* 3253 */     Matrix4f m1 = null;
/*      */     try {
/* 3255 */       m1 = (Matrix4f)super.clone();
/* 3256 */     } catch (CloneNotSupportedException e) {
/*      */       
/* 3258 */       throw new InternalError();
/*      */     } 
/*      */     
/* 3261 */     return m1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM00() {
/* 3272 */     return this.m00;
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
/* 3283 */     this.m00 = m00;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM01() {
/* 3294 */     return this.m01;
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
/* 3305 */     this.m01 = m01;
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
/* 3316 */     return this.m02;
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
/* 3327 */     this.m02 = m02;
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
/* 3338 */     return this.m10;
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
/* 3349 */     this.m10 = m10;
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
/* 3360 */     return this.m11;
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
/* 3371 */     this.m11 = m11;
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
/* 3382 */     return this.m12;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM12(float m12) {
/* 3393 */     this.m12 = m12;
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
/* 3404 */     return this.m20;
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
/* 3415 */     this.m20 = m20;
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
/* 3426 */     return this.m21;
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
/* 3437 */     this.m21 = m21;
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
/* 3448 */     return this.m22;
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
/* 3459 */     this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM03() {
/* 3470 */     return this.m03;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM03(float m03) {
/* 3481 */     this.m03 = m03;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM13() {
/* 3492 */     return this.m13;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM13(float m13) {
/* 3503 */     this.m13 = m13;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM23() {
/* 3514 */     return this.m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM23(float m23) {
/* 3525 */     this.m23 = m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM30() {
/* 3536 */     return this.m30;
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
/*      */   public final void setM30(float m30) {
/* 3548 */     this.m30 = m30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM31() {
/* 3559 */     return this.m31;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM31(float m31) {
/* 3570 */     this.m31 = m31;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM32() {
/* 3581 */     return this.m32;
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
/*      */   public final void setM32(float m32) {
/* 3593 */     this.m32 = m32;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getM33() {
/* 3604 */     return this.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM33(float m33) {
/* 3615 */     this.m33 = m33;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Matrix4f.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */