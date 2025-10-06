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
/*      */ 
/*      */ public class Matrix4d
/*      */   implements Serializable, Cloneable
/*      */ {
/*      */   static final long serialVersionUID = 8223903484171633710L;
/*      */   public double m00;
/*      */   public double m01;
/*      */   public double m02;
/*      */   public double m03;
/*      */   public double m10;
/*      */   public double m11;
/*      */   public double m12;
/*      */   public double m13;
/*      */   public double m20;
/*      */   public double m21;
/*      */   public double m22;
/*      */   public double m23;
/*      */   public double m30;
/*      */   public double m31;
/*      */   public double m32;
/*      */   public double m33;
/*      */   private static final double EPS = 1.0E-10D;
/*      */   
/*      */   public Matrix4d(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double m20, double m21, double m22, double m23, double m30, double m31, double m32, double m33) {
/*  157 */     this.m00 = m00;
/*  158 */     this.m01 = m01;
/*  159 */     this.m02 = m02;
/*  160 */     this.m03 = m03;
/*      */     
/*  162 */     this.m10 = m10;
/*  163 */     this.m11 = m11;
/*  164 */     this.m12 = m12;
/*  165 */     this.m13 = m13;
/*      */     
/*  167 */     this.m20 = m20;
/*  168 */     this.m21 = m21;
/*  169 */     this.m22 = m22;
/*  170 */     this.m23 = m23;
/*      */     
/*  172 */     this.m30 = m30;
/*  173 */     this.m31 = m31;
/*  174 */     this.m32 = m32;
/*  175 */     this.m33 = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4d(double[] v) {
/*  186 */     this.m00 = v[0];
/*  187 */     this.m01 = v[1];
/*  188 */     this.m02 = v[2];
/*  189 */     this.m03 = v[3];
/*      */     
/*  191 */     this.m10 = v[4];
/*  192 */     this.m11 = v[5];
/*  193 */     this.m12 = v[6];
/*  194 */     this.m13 = v[7];
/*      */     
/*  196 */     this.m20 = v[8];
/*  197 */     this.m21 = v[9];
/*  198 */     this.m22 = v[10];
/*  199 */     this.m23 = v[11];
/*      */     
/*  201 */     this.m30 = v[12];
/*  202 */     this.m31 = v[13];
/*  203 */     this.m32 = v[14];
/*  204 */     this.m33 = v[15];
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
/*      */   public Matrix4d(Quat4d q1, Vector3d t1, double s) {
/*  219 */     this.m00 = s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/*  220 */     this.m10 = s * 2.0D * (q1.x * q1.y + q1.w * q1.z);
/*  221 */     this.m20 = s * 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/*  223 */     this.m01 = s * 2.0D * (q1.x * q1.y - q1.w * q1.z);
/*  224 */     this.m11 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/*  225 */     this.m21 = s * 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/*  227 */     this.m02 = s * 2.0D * (q1.x * q1.z + q1.w * q1.y);
/*  228 */     this.m12 = s * 2.0D * (q1.y * q1.z - q1.w * q1.x);
/*  229 */     this.m22 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/*  231 */     this.m03 = t1.x;
/*  232 */     this.m13 = t1.y;
/*  233 */     this.m23 = t1.z;
/*      */     
/*  235 */     this.m30 = 0.0D;
/*  236 */     this.m31 = 0.0D;
/*  237 */     this.m32 = 0.0D;
/*  238 */     this.m33 = 1.0D;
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
/*      */   public Matrix4d(Quat4f q1, Vector3d t1, double s) {
/*  253 */     this.m00 = s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/*  254 */     this.m10 = s * 2.0D * (q1.x * q1.y + q1.w * q1.z);
/*  255 */     this.m20 = s * 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/*  257 */     this.m01 = s * 2.0D * (q1.x * q1.y - q1.w * q1.z);
/*  258 */     this.m11 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/*  259 */     this.m21 = s * 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/*  261 */     this.m02 = s * 2.0D * (q1.x * q1.z + q1.w * q1.y);
/*  262 */     this.m12 = s * 2.0D * (q1.y * q1.z - q1.w * q1.x);
/*  263 */     this.m22 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/*  265 */     this.m03 = t1.x;
/*  266 */     this.m13 = t1.y;
/*  267 */     this.m23 = t1.z;
/*      */     
/*  269 */     this.m30 = 0.0D;
/*  270 */     this.m31 = 0.0D;
/*  271 */     this.m32 = 0.0D;
/*  272 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4d(Matrix4d m1) {
/*  283 */     this.m00 = m1.m00;
/*  284 */     this.m01 = m1.m01;
/*  285 */     this.m02 = m1.m02;
/*  286 */     this.m03 = m1.m03;
/*      */     
/*  288 */     this.m10 = m1.m10;
/*  289 */     this.m11 = m1.m11;
/*  290 */     this.m12 = m1.m12;
/*  291 */     this.m13 = m1.m13;
/*      */     
/*  293 */     this.m20 = m1.m20;
/*  294 */     this.m21 = m1.m21;
/*  295 */     this.m22 = m1.m22;
/*  296 */     this.m23 = m1.m23;
/*      */     
/*  298 */     this.m30 = m1.m30;
/*  299 */     this.m31 = m1.m31;
/*  300 */     this.m32 = m1.m32;
/*  301 */     this.m33 = m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4d(Matrix4f m1) {
/*  312 */     this.m00 = m1.m00;
/*  313 */     this.m01 = m1.m01;
/*  314 */     this.m02 = m1.m02;
/*  315 */     this.m03 = m1.m03;
/*      */     
/*  317 */     this.m10 = m1.m10;
/*  318 */     this.m11 = m1.m11;
/*  319 */     this.m12 = m1.m12;
/*  320 */     this.m13 = m1.m13;
/*      */     
/*  322 */     this.m20 = m1.m20;
/*  323 */     this.m21 = m1.m21;
/*  324 */     this.m22 = m1.m22;
/*  325 */     this.m23 = m1.m23;
/*      */     
/*  327 */     this.m30 = m1.m30;
/*  328 */     this.m31 = m1.m31;
/*  329 */     this.m32 = m1.m32;
/*  330 */     this.m33 = m1.m33;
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
/*      */   public Matrix4d(Matrix3f m1, Vector3d t1, double s) {
/*  345 */     this.m00 = m1.m00 * s;
/*  346 */     this.m01 = m1.m01 * s;
/*  347 */     this.m02 = m1.m02 * s;
/*  348 */     this.m03 = t1.x;
/*      */     
/*  350 */     this.m10 = m1.m10 * s;
/*  351 */     this.m11 = m1.m11 * s;
/*  352 */     this.m12 = m1.m12 * s;
/*  353 */     this.m13 = t1.y;
/*      */     
/*  355 */     this.m20 = m1.m20 * s;
/*  356 */     this.m21 = m1.m21 * s;
/*  357 */     this.m22 = m1.m22 * s;
/*  358 */     this.m23 = t1.z;
/*      */     
/*  360 */     this.m30 = 0.0D;
/*  361 */     this.m31 = 0.0D;
/*  362 */     this.m32 = 0.0D;
/*  363 */     this.m33 = 1.0D;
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
/*      */   public Matrix4d(Matrix3d m1, Vector3d t1, double s) {
/*  378 */     this.m00 = m1.m00 * s;
/*  379 */     this.m01 = m1.m01 * s;
/*  380 */     this.m02 = m1.m02 * s;
/*  381 */     this.m03 = t1.x;
/*      */     
/*  383 */     this.m10 = m1.m10 * s;
/*  384 */     this.m11 = m1.m11 * s;
/*  385 */     this.m12 = m1.m12 * s;
/*  386 */     this.m13 = t1.y;
/*      */     
/*  388 */     this.m20 = m1.m20 * s;
/*  389 */     this.m21 = m1.m21 * s;
/*  390 */     this.m22 = m1.m22 * s;
/*  391 */     this.m23 = t1.z;
/*      */     
/*  393 */     this.m30 = 0.0D;
/*  394 */     this.m31 = 0.0D;
/*  395 */     this.m32 = 0.0D;
/*  396 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4d() {
/*  405 */     this.m00 = 0.0D;
/*  406 */     this.m01 = 0.0D;
/*  407 */     this.m02 = 0.0D;
/*  408 */     this.m03 = 0.0D;
/*      */     
/*  410 */     this.m10 = 0.0D;
/*  411 */     this.m11 = 0.0D;
/*  412 */     this.m12 = 0.0D;
/*  413 */     this.m13 = 0.0D;
/*      */     
/*  415 */     this.m20 = 0.0D;
/*  416 */     this.m21 = 0.0D;
/*  417 */     this.m22 = 0.0D;
/*  418 */     this.m23 = 0.0D;
/*      */     
/*  420 */     this.m30 = 0.0D;
/*  421 */     this.m31 = 0.0D;
/*  422 */     this.m32 = 0.0D;
/*  423 */     this.m33 = 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  432 */     return this.m00 + ", " + this.m01 + ", " + this.m02 + ", " + this.m03 + "\n" + this.m10 + ", " + this.m11 + ", " + this.m12 + ", " + this.m13 + "\n" + this.m20 + ", " + this.m21 + ", " + this.m22 + ", " + this.m23 + "\n" + this.m30 + ", " + this.m31 + ", " + this.m32 + ", " + this.m33 + "\n";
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
/*  444 */     this.m00 = 1.0D;
/*  445 */     this.m01 = 0.0D;
/*  446 */     this.m02 = 0.0D;
/*  447 */     this.m03 = 0.0D;
/*      */     
/*  449 */     this.m10 = 0.0D;
/*  450 */     this.m11 = 1.0D;
/*  451 */     this.m12 = 0.0D;
/*  452 */     this.m13 = 0.0D;
/*      */     
/*  454 */     this.m20 = 0.0D;
/*  455 */     this.m21 = 0.0D;
/*  456 */     this.m22 = 1.0D;
/*  457 */     this.m23 = 0.0D;
/*      */     
/*  459 */     this.m30 = 0.0D;
/*  460 */     this.m31 = 0.0D;
/*  461 */     this.m32 = 0.0D;
/*  462 */     this.m33 = 1.0D;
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
/*  473 */     switch (row) {
/*      */       
/*      */       case 0:
/*  476 */         switch (column) {
/*      */           
/*      */           case 0:
/*  479 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  482 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  485 */             this.m02 = value;
/*      */             return;
/*      */           case 3:
/*  488 */             this.m03 = value;
/*      */             return;
/*      */         } 
/*  491 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 1:
/*  496 */         switch (column) {
/*      */           
/*      */           case 0:
/*  499 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  502 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  505 */             this.m12 = value;
/*      */             return;
/*      */           case 3:
/*  508 */             this.m13 = value;
/*      */             return;
/*      */         } 
/*  511 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 2:
/*  516 */         switch (column) {
/*      */           
/*      */           case 0:
/*  519 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  522 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  525 */             this.m22 = value;
/*      */             return;
/*      */           case 3:
/*  528 */             this.m23 = value;
/*      */             return;
/*      */         } 
/*  531 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d0"));
/*      */ 
/*      */ 
/*      */       
/*      */       case 3:
/*  536 */         switch (column) {
/*      */           
/*      */           case 0:
/*  539 */             this.m30 = value;
/*      */             return;
/*      */           case 1:
/*  542 */             this.m31 = value;
/*      */             return;
/*      */           case 2:
/*  545 */             this.m32 = value;
/*      */             return;
/*      */           case 3:
/*  548 */             this.m33 = value;
/*      */             return;
/*      */         } 
/*  551 */         throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d0"));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  556 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d0"));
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
/*      */   public final double getElement(int row, int column) {
/*  568 */     switch (row) {
/*      */       
/*      */       case 0:
/*  571 */         switch (column) {
/*      */           
/*      */           case 0:
/*  574 */             return this.m00;
/*      */           case 1:
/*  576 */             return this.m01;
/*      */           case 2:
/*  578 */             return this.m02;
/*      */           case 3:
/*  580 */             return this.m03;
/*      */         } 
/*      */         
/*      */         break;
/*      */       
/*      */       case 1:
/*  586 */         switch (column) {
/*      */           
/*      */           case 0:
/*  589 */             return this.m10;
/*      */           case 1:
/*  591 */             return this.m11;
/*      */           case 2:
/*  593 */             return this.m12;
/*      */           case 3:
/*  595 */             return this.m13;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 2:
/*  602 */         switch (column) {
/*      */           
/*      */           case 0:
/*  605 */             return this.m20;
/*      */           case 1:
/*  607 */             return this.m21;
/*      */           case 2:
/*  609 */             return this.m22;
/*      */           case 3:
/*  611 */             return this.m23;
/*      */         } 
/*      */ 
/*      */         
/*      */         break;
/*      */       
/*      */       case 3:
/*  618 */         switch (column) {
/*      */           
/*      */           case 0:
/*  621 */             return this.m30;
/*      */           case 1:
/*  623 */             return this.m31;
/*      */           case 2:
/*  625 */             return this.m32;
/*      */           case 3:
/*  627 */             return this.m33;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/*  636 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d1"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, Vector4d v) {
/*  645 */     if (row == 0) {
/*  646 */       v.x = this.m00;
/*  647 */       v.y = this.m01;
/*  648 */       v.z = this.m02;
/*  649 */       v.w = this.m03;
/*  650 */     } else if (row == 1) {
/*  651 */       v.x = this.m10;
/*  652 */       v.y = this.m11;
/*  653 */       v.z = this.m12;
/*  654 */       v.w = this.m13;
/*  655 */     } else if (row == 2) {
/*  656 */       v.x = this.m20;
/*  657 */       v.y = this.m21;
/*  658 */       v.z = this.m22;
/*  659 */       v.w = this.m23;
/*  660 */     } else if (row == 3) {
/*  661 */       v.x = this.m30;
/*  662 */       v.y = this.m31;
/*  663 */       v.z = this.m32;
/*  664 */       v.w = this.m33;
/*      */     } else {
/*  666 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d2"));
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
/*  677 */     if (row == 0) {
/*  678 */       v[0] = this.m00;
/*  679 */       v[1] = this.m01;
/*  680 */       v[2] = this.m02;
/*  681 */       v[3] = this.m03;
/*  682 */     } else if (row == 1) {
/*  683 */       v[0] = this.m10;
/*  684 */       v[1] = this.m11;
/*  685 */       v[2] = this.m12;
/*  686 */       v[3] = this.m13;
/*  687 */     } else if (row == 2) {
/*  688 */       v[0] = this.m20;
/*  689 */       v[1] = this.m21;
/*  690 */       v[2] = this.m22;
/*  691 */       v[3] = this.m23;
/*  692 */     } else if (row == 3) {
/*  693 */       v[0] = this.m30;
/*  694 */       v[1] = this.m31;
/*  695 */       v[2] = this.m32;
/*  696 */       v[3] = this.m33;
/*      */     } else {
/*      */       
/*  699 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d2"));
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
/*      */   public final void getColumn(int column, Vector4d v) {
/*  712 */     if (column == 0) {
/*  713 */       v.x = this.m00;
/*  714 */       v.y = this.m10;
/*  715 */       v.z = this.m20;
/*  716 */       v.w = this.m30;
/*  717 */     } else if (column == 1) {
/*  718 */       v.x = this.m01;
/*  719 */       v.y = this.m11;
/*  720 */       v.z = this.m21;
/*  721 */       v.w = this.m31;
/*  722 */     } else if (column == 2) {
/*  723 */       v.x = this.m02;
/*  724 */       v.y = this.m12;
/*  725 */       v.z = this.m22;
/*  726 */       v.w = this.m32;
/*  727 */     } else if (column == 3) {
/*  728 */       v.x = this.m03;
/*  729 */       v.y = this.m13;
/*  730 */       v.z = this.m23;
/*  731 */       v.w = this.m33;
/*      */     } else {
/*  733 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d3"));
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
/*      */   public final void getColumn(int column, double[] v) {
/*  748 */     if (column == 0) {
/*  749 */       v[0] = this.m00;
/*  750 */       v[1] = this.m10;
/*  751 */       v[2] = this.m20;
/*  752 */       v[3] = this.m30;
/*  753 */     } else if (column == 1) {
/*  754 */       v[0] = this.m01;
/*  755 */       v[1] = this.m11;
/*  756 */       v[2] = this.m21;
/*  757 */       v[3] = this.m31;
/*  758 */     } else if (column == 2) {
/*  759 */       v[0] = this.m02;
/*  760 */       v[1] = this.m12;
/*  761 */       v[2] = this.m22;
/*  762 */       v[3] = this.m32;
/*  763 */     } else if (column == 3) {
/*  764 */       v[0] = this.m03;
/*  765 */       v[1] = this.m13;
/*  766 */       v[2] = this.m23;
/*  767 */       v[3] = this.m33;
/*      */     } else {
/*  769 */       throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d3"));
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
/*      */   public final void get(Matrix3d m1) {
/*  785 */     double[] tmp_rot = new double[9];
/*  786 */     double[] tmp_scale = new double[3];
/*  787 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  789 */     m1.m00 = tmp_rot[0];
/*  790 */     m1.m01 = tmp_rot[1];
/*  791 */     m1.m02 = tmp_rot[2];
/*      */     
/*  793 */     m1.m10 = tmp_rot[3];
/*  794 */     m1.m11 = tmp_rot[4];
/*  795 */     m1.m12 = tmp_rot[5];
/*      */     
/*  797 */     m1.m20 = tmp_rot[6];
/*  798 */     m1.m21 = tmp_rot[7];
/*  799 */     m1.m22 = tmp_rot[8];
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
/*      */   public final void get(Matrix3f m1) {
/*  812 */     double[] tmp_rot = new double[9];
/*  813 */     double[] tmp_scale = new double[3];
/*      */     
/*  815 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  817 */     m1.m00 = (float)tmp_rot[0];
/*  818 */     m1.m01 = (float)tmp_rot[1];
/*  819 */     m1.m02 = (float)tmp_rot[2];
/*      */     
/*  821 */     m1.m10 = (float)tmp_rot[3];
/*  822 */     m1.m11 = (float)tmp_rot[4];
/*  823 */     m1.m12 = (float)tmp_rot[5];
/*      */     
/*  825 */     m1.m20 = (float)tmp_rot[6];
/*  826 */     m1.m21 = (float)tmp_rot[7];
/*  827 */     m1.m22 = (float)tmp_rot[8];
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
/*      */   public final double get(Matrix3d m1, Vector3d t1) {
/*  841 */     double[] tmp_rot = new double[9];
/*  842 */     double[] tmp_scale = new double[3];
/*  843 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  845 */     m1.m00 = tmp_rot[0];
/*  846 */     m1.m01 = tmp_rot[1];
/*  847 */     m1.m02 = tmp_rot[2];
/*      */     
/*  849 */     m1.m10 = tmp_rot[3];
/*  850 */     m1.m11 = tmp_rot[4];
/*  851 */     m1.m12 = tmp_rot[5];
/*      */     
/*  853 */     m1.m20 = tmp_rot[6];
/*  854 */     m1.m21 = tmp_rot[7];
/*  855 */     m1.m22 = tmp_rot[8];
/*      */     
/*  857 */     t1.x = this.m03;
/*  858 */     t1.y = this.m13;
/*  859 */     t1.z = this.m23;
/*      */     
/*  861 */     return Matrix3d.max3(tmp_scale);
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
/*      */   public final double get(Matrix3f m1, Vector3d t1) {
/*  875 */     double[] tmp_rot = new double[9];
/*  876 */     double[] tmp_scale = new double[3];
/*  877 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/*  879 */     m1.m00 = (float)tmp_rot[0];
/*  880 */     m1.m01 = (float)tmp_rot[1];
/*  881 */     m1.m02 = (float)tmp_rot[2];
/*      */     
/*  883 */     m1.m10 = (float)tmp_rot[3];
/*  884 */     m1.m11 = (float)tmp_rot[4];
/*  885 */     m1.m12 = (float)tmp_rot[5];
/*      */     
/*  887 */     m1.m20 = (float)tmp_rot[6];
/*  888 */     m1.m21 = (float)tmp_rot[7];
/*  889 */     m1.m22 = (float)tmp_rot[8];
/*      */     
/*  891 */     t1.x = this.m03;
/*  892 */     t1.y = this.m13;
/*  893 */     t1.z = this.m23;
/*      */     
/*  895 */     return Matrix3d.max3(tmp_scale);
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
/*      */   public final void get(Quat4f q1) {
/*  908 */     double[] tmp_rot = new double[9];
/*  909 */     double[] tmp_scale = new double[3];
/*  910 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */ 
/*      */ 
/*      */     
/*  914 */     double ww = 0.25D * (1.0D + tmp_rot[0] + tmp_rot[4] + tmp_rot[8]);
/*  915 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  916 */       q1.w = (float)Math.sqrt(ww);
/*  917 */       ww = 0.25D / q1.w;
/*  918 */       q1.x = (float)((tmp_rot[7] - tmp_rot[5]) * ww);
/*  919 */       q1.y = (float)((tmp_rot[2] - tmp_rot[6]) * ww);
/*  920 */       q1.z = (float)((tmp_rot[3] - tmp_rot[1]) * ww);
/*      */       
/*      */       return;
/*      */     } 
/*  924 */     q1.w = 0.0F;
/*  925 */     ww = -0.5D * (tmp_rot[4] + tmp_rot[8]);
/*  926 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  927 */       q1.x = (float)Math.sqrt(ww);
/*  928 */       ww = 0.5D / q1.x;
/*  929 */       q1.y = (float)(tmp_rot[3] * ww);
/*  930 */       q1.z = (float)(tmp_rot[6] * ww);
/*      */       
/*      */       return;
/*      */     } 
/*  934 */     q1.x = 0.0F;
/*  935 */     ww = 0.5D * (1.0D - tmp_rot[8]);
/*  936 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  937 */       q1.y = (float)Math.sqrt(ww);
/*  938 */       q1.z = (float)(tmp_rot[7] / 2.0D * q1.y);
/*      */       
/*      */       return;
/*      */     } 
/*  942 */     q1.y = 0.0F;
/*  943 */     q1.z = 1.0F;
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
/*      */   public final void get(Quat4d q1) {
/*  955 */     double[] tmp_rot = new double[9];
/*  956 */     double[] tmp_scale = new double[3];
/*      */     
/*  958 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */ 
/*      */ 
/*      */     
/*  962 */     double ww = 0.25D * (1.0D + tmp_rot[0] + tmp_rot[4] + tmp_rot[8]);
/*  963 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  964 */       q1.w = Math.sqrt(ww);
/*  965 */       ww = 0.25D / q1.w;
/*  966 */       q1.x = (tmp_rot[7] - tmp_rot[5]) * ww;
/*  967 */       q1.y = (tmp_rot[2] - tmp_rot[6]) * ww;
/*  968 */       q1.z = (tmp_rot[3] - tmp_rot[1]) * ww;
/*      */       
/*      */       return;
/*      */     } 
/*  972 */     q1.w = 0.0D;
/*  973 */     ww = -0.5D * (tmp_rot[4] + tmp_rot[8]);
/*  974 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  975 */       q1.x = Math.sqrt(ww);
/*  976 */       ww = 0.5D / q1.x;
/*  977 */       q1.y = tmp_rot[3] * ww;
/*  978 */       q1.z = tmp_rot[6] * ww;
/*      */       
/*      */       return;
/*      */     } 
/*  982 */     q1.x = 0.0D;
/*  983 */     ww = 0.5D * (1.0D - tmp_rot[8]);
/*  984 */     if (((ww < 0.0D) ? -ww : ww) >= 1.0E-30D) {
/*  985 */       q1.y = Math.sqrt(ww);
/*  986 */       q1.z = tmp_rot[7] / 2.0D * q1.y;
/*      */       
/*      */       return;
/*      */     } 
/*  990 */     q1.y = 0.0D;
/*  991 */     q1.z = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void get(Vector3d trans) {
/* 1000 */     trans.x = this.m03;
/* 1001 */     trans.y = this.m13;
/* 1002 */     trans.z = this.m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRotationScale(Matrix3f m1) {
/* 1012 */     m1.m00 = (float)this.m00; m1.m01 = (float)this.m01; m1.m02 = (float)this.m02;
/* 1013 */     m1.m10 = (float)this.m10; m1.m11 = (float)this.m11; m1.m12 = (float)this.m12;
/* 1014 */     m1.m20 = (float)this.m20; m1.m21 = (float)this.m21; m1.m22 = (float)this.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRotationScale(Matrix3d m1) {
/* 1024 */     m1.m00 = this.m00; m1.m01 = this.m01; m1.m02 = this.m02;
/* 1025 */     m1.m10 = this.m10; m1.m11 = this.m11; m1.m12 = this.m12;
/* 1026 */     m1.m20 = this.m20; m1.m21 = this.m21; m1.m22 = this.m22;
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
/*      */   public final double getScale() {
/* 1039 */     double[] tmp_rot = new double[9];
/* 1040 */     double[] tmp_scale = new double[3];
/* 1041 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 1043 */     return Matrix3d.max3(tmp_scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRotationScale(Matrix3d m1) {
/* 1054 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02;
/* 1055 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12;
/* 1056 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRotationScale(Matrix3f m1) {
/* 1066 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02;
/* 1067 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12;
/* 1068 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setScale(double scale) {
/* 1079 */     double[] tmp_rot = new double[9];
/* 1080 */     double[] tmp_scale = new double[3];
/*      */     
/* 1082 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 1084 */     this.m00 = tmp_rot[0] * scale;
/* 1085 */     this.m01 = tmp_rot[1] * scale;
/* 1086 */     this.m02 = tmp_rot[2] * scale;
/*      */     
/* 1088 */     this.m10 = tmp_rot[3] * scale;
/* 1089 */     this.m11 = tmp_rot[4] * scale;
/* 1090 */     this.m12 = tmp_rot[5] * scale;
/*      */     
/* 1092 */     this.m20 = tmp_rot[6] * scale;
/* 1093 */     this.m21 = tmp_rot[7] * scale;
/* 1094 */     this.m22 = tmp_rot[8] * scale;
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
/*      */   public final void setRow(int row, double x, double y, double z, double w) {
/* 1108 */     switch (row) {
/*      */       case 0:
/* 1110 */         this.m00 = x;
/* 1111 */         this.m01 = y;
/* 1112 */         this.m02 = z;
/* 1113 */         this.m03 = w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1117 */         this.m10 = x;
/* 1118 */         this.m11 = y;
/* 1119 */         this.m12 = z;
/* 1120 */         this.m13 = w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1124 */         this.m20 = x;
/* 1125 */         this.m21 = y;
/* 1126 */         this.m22 = z;
/* 1127 */         this.m23 = w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1131 */         this.m30 = x;
/* 1132 */         this.m31 = y;
/* 1133 */         this.m32 = z;
/* 1134 */         this.m33 = w;
/*      */         return;
/*      */     } 
/*      */     
/* 1138 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d4"));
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
/*      */   public final void setRow(int row, Vector4d v) {
/* 1150 */     switch (row) {
/*      */       case 0:
/* 1152 */         this.m00 = v.x;
/* 1153 */         this.m01 = v.y;
/* 1154 */         this.m02 = v.z;
/* 1155 */         this.m03 = v.w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1159 */         this.m10 = v.x;
/* 1160 */         this.m11 = v.y;
/* 1161 */         this.m12 = v.z;
/* 1162 */         this.m13 = v.w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1166 */         this.m20 = v.x;
/* 1167 */         this.m21 = v.y;
/* 1168 */         this.m22 = v.z;
/* 1169 */         this.m23 = v.w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1173 */         this.m30 = v.x;
/* 1174 */         this.m31 = v.y;
/* 1175 */         this.m32 = v.z;
/* 1176 */         this.m33 = v.w;
/*      */         return;
/*      */     } 
/*      */     
/* 1180 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d4"));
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
/* 1191 */     switch (row) {
/*      */       case 0:
/* 1193 */         this.m00 = v[0];
/* 1194 */         this.m01 = v[1];
/* 1195 */         this.m02 = v[2];
/* 1196 */         this.m03 = v[3];
/*      */         return;
/*      */       
/*      */       case 1:
/* 1200 */         this.m10 = v[0];
/* 1201 */         this.m11 = v[1];
/* 1202 */         this.m12 = v[2];
/* 1203 */         this.m13 = v[3];
/*      */         return;
/*      */       
/*      */       case 2:
/* 1207 */         this.m20 = v[0];
/* 1208 */         this.m21 = v[1];
/* 1209 */         this.m22 = v[2];
/* 1210 */         this.m23 = v[3];
/*      */         return;
/*      */       
/*      */       case 3:
/* 1214 */         this.m30 = v[0];
/* 1215 */         this.m31 = v[1];
/* 1216 */         this.m32 = v[2];
/* 1217 */         this.m33 = v[3];
/*      */         return;
/*      */     } 
/*      */     
/* 1221 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d4"));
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
/*      */   public final void setColumn(int column, double x, double y, double z, double w) {
/* 1235 */     switch (column) {
/*      */       case 0:
/* 1237 */         this.m00 = x;
/* 1238 */         this.m10 = y;
/* 1239 */         this.m20 = z;
/* 1240 */         this.m30 = w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1244 */         this.m01 = x;
/* 1245 */         this.m11 = y;
/* 1246 */         this.m21 = z;
/* 1247 */         this.m31 = w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1251 */         this.m02 = x;
/* 1252 */         this.m12 = y;
/* 1253 */         this.m22 = z;
/* 1254 */         this.m32 = w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1258 */         this.m03 = x;
/* 1259 */         this.m13 = y;
/* 1260 */         this.m23 = z;
/* 1261 */         this.m33 = w;
/*      */         return;
/*      */     } 
/*      */     
/* 1265 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d7"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColumn(int column, Vector4d v) {
/* 1276 */     switch (column) {
/*      */       case 0:
/* 1278 */         this.m00 = v.x;
/* 1279 */         this.m10 = v.y;
/* 1280 */         this.m20 = v.z;
/* 1281 */         this.m30 = v.w;
/*      */         return;
/*      */       
/*      */       case 1:
/* 1285 */         this.m01 = v.x;
/* 1286 */         this.m11 = v.y;
/* 1287 */         this.m21 = v.z;
/* 1288 */         this.m31 = v.w;
/*      */         return;
/*      */       
/*      */       case 2:
/* 1292 */         this.m02 = v.x;
/* 1293 */         this.m12 = v.y;
/* 1294 */         this.m22 = v.z;
/* 1295 */         this.m32 = v.w;
/*      */         return;
/*      */       
/*      */       case 3:
/* 1299 */         this.m03 = v.x;
/* 1300 */         this.m13 = v.y;
/* 1301 */         this.m23 = v.z;
/* 1302 */         this.m33 = v.w;
/*      */         return;
/*      */     } 
/*      */     
/* 1306 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d7"));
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
/* 1317 */     switch (column) {
/*      */       case 0:
/* 1319 */         this.m00 = v[0];
/* 1320 */         this.m10 = v[1];
/* 1321 */         this.m20 = v[2];
/* 1322 */         this.m30 = v[3];
/*      */         return;
/*      */       
/*      */       case 1:
/* 1326 */         this.m01 = v[0];
/* 1327 */         this.m11 = v[1];
/* 1328 */         this.m21 = v[2];
/* 1329 */         this.m31 = v[3];
/*      */         return;
/*      */       
/*      */       case 2:
/* 1333 */         this.m02 = v[0];
/* 1334 */         this.m12 = v[1];
/* 1335 */         this.m22 = v[2];
/* 1336 */         this.m32 = v[3];
/*      */         return;
/*      */       
/*      */       case 3:
/* 1340 */         this.m03 = v[0];
/* 1341 */         this.m13 = v[1];
/* 1342 */         this.m23 = v[2];
/* 1343 */         this.m33 = v[3];
/*      */         return;
/*      */     } 
/*      */     
/* 1347 */     throw new ArrayIndexOutOfBoundsException(VecMathI18N.getString("Matrix4d7"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(double scalar) {
/* 1357 */     this.m00 += scalar;
/* 1358 */     this.m01 += scalar;
/* 1359 */     this.m02 += scalar;
/* 1360 */     this.m03 += scalar;
/* 1361 */     this.m10 += scalar;
/* 1362 */     this.m11 += scalar;
/* 1363 */     this.m12 += scalar;
/* 1364 */     this.m13 += scalar;
/* 1365 */     this.m20 += scalar;
/* 1366 */     this.m21 += scalar;
/* 1367 */     this.m22 += scalar;
/* 1368 */     this.m23 += scalar;
/* 1369 */     this.m30 += scalar;
/* 1370 */     this.m31 += scalar;
/* 1371 */     this.m32 += scalar;
/* 1372 */     this.m33 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(double scalar, Matrix4d m1) {
/* 1383 */     m1.m00 += scalar;
/* 1384 */     m1.m01 += scalar;
/* 1385 */     m1.m02 += scalar;
/* 1386 */     m1.m03 += scalar;
/* 1387 */     m1.m10 += scalar;
/* 1388 */     m1.m11 += scalar;
/* 1389 */     m1.m12 += scalar;
/* 1390 */     m1.m13 += scalar;
/* 1391 */     m1.m20 += scalar;
/* 1392 */     m1.m21 += scalar;
/* 1393 */     m1.m22 += scalar;
/* 1394 */     m1.m23 += scalar;
/* 1395 */     m1.m30 += scalar;
/* 1396 */     m1.m31 += scalar;
/* 1397 */     m1.m32 += scalar;
/* 1398 */     m1.m33 += scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix4d m1, Matrix4d m2) {
/* 1408 */     m1.m00 += m2.m00;
/* 1409 */     m1.m01 += m2.m01;
/* 1410 */     m1.m02 += m2.m02;
/* 1411 */     m1.m03 += m2.m03;
/*      */     
/* 1413 */     m1.m10 += m2.m10;
/* 1414 */     m1.m11 += m2.m11;
/* 1415 */     m1.m12 += m2.m12;
/* 1416 */     m1.m13 += m2.m13;
/*      */     
/* 1418 */     m1.m20 += m2.m20;
/* 1419 */     m1.m21 += m2.m21;
/* 1420 */     m1.m22 += m2.m22;
/* 1421 */     m1.m23 += m2.m23;
/*      */     
/* 1423 */     m1.m30 += m2.m30;
/* 1424 */     m1.m31 += m2.m31;
/* 1425 */     m1.m32 += m2.m32;
/* 1426 */     m1.m33 += m2.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void add(Matrix4d m1) {
/* 1435 */     this.m00 += m1.m00;
/* 1436 */     this.m01 += m1.m01;
/* 1437 */     this.m02 += m1.m02;
/* 1438 */     this.m03 += m1.m03;
/*      */     
/* 1440 */     this.m10 += m1.m10;
/* 1441 */     this.m11 += m1.m11;
/* 1442 */     this.m12 += m1.m12;
/* 1443 */     this.m13 += m1.m13;
/*      */     
/* 1445 */     this.m20 += m1.m20;
/* 1446 */     this.m21 += m1.m21;
/* 1447 */     this.m22 += m1.m22;
/* 1448 */     this.m23 += m1.m23;
/*      */     
/* 1450 */     this.m30 += m1.m30;
/* 1451 */     this.m31 += m1.m31;
/* 1452 */     this.m32 += m1.m32;
/* 1453 */     this.m33 += m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix4d m1, Matrix4d m2) {
/* 1464 */     m1.m00 -= m2.m00;
/* 1465 */     m1.m01 -= m2.m01;
/* 1466 */     m1.m02 -= m2.m02;
/* 1467 */     m1.m03 -= m2.m03;
/*      */     
/* 1469 */     m1.m10 -= m2.m10;
/* 1470 */     m1.m11 -= m2.m11;
/* 1471 */     m1.m12 -= m2.m12;
/* 1472 */     m1.m13 -= m2.m13;
/*      */     
/* 1474 */     m1.m20 -= m2.m20;
/* 1475 */     m1.m21 -= m2.m21;
/* 1476 */     m1.m22 -= m2.m22;
/* 1477 */     m1.m23 -= m2.m23;
/*      */     
/* 1479 */     m1.m30 -= m2.m30;
/* 1480 */     m1.m31 -= m2.m31;
/* 1481 */     m1.m32 -= m2.m32;
/* 1482 */     m1.m33 -= m2.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sub(Matrix4d m1) {
/* 1493 */     this.m00 -= m1.m00;
/* 1494 */     this.m01 -= m1.m01;
/* 1495 */     this.m02 -= m1.m02;
/* 1496 */     this.m03 -= m1.m03;
/*      */     
/* 1498 */     this.m10 -= m1.m10;
/* 1499 */     this.m11 -= m1.m11;
/* 1500 */     this.m12 -= m1.m12;
/* 1501 */     this.m13 -= m1.m13;
/*      */     
/* 1503 */     this.m20 -= m1.m20;
/* 1504 */     this.m21 -= m1.m21;
/* 1505 */     this.m22 -= m1.m22;
/* 1506 */     this.m23 -= m1.m23;
/*      */     
/* 1508 */     this.m30 -= m1.m30;
/* 1509 */     this.m31 -= m1.m31;
/* 1510 */     this.m32 -= m1.m32;
/* 1511 */     this.m33 -= m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose() {
/* 1521 */     double temp = this.m10;
/* 1522 */     this.m10 = this.m01;
/* 1523 */     this.m01 = temp;
/*      */     
/* 1525 */     temp = this.m20;
/* 1526 */     this.m20 = this.m02;
/* 1527 */     this.m02 = temp;
/*      */     
/* 1529 */     temp = this.m30;
/* 1530 */     this.m30 = this.m03;
/* 1531 */     this.m03 = temp;
/*      */     
/* 1533 */     temp = this.m21;
/* 1534 */     this.m21 = this.m12;
/* 1535 */     this.m12 = temp;
/*      */     
/* 1537 */     temp = this.m31;
/* 1538 */     this.m31 = this.m13;
/* 1539 */     this.m13 = temp;
/*      */     
/* 1541 */     temp = this.m32;
/* 1542 */     this.m32 = this.m23;
/* 1543 */     this.m23 = temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void transpose(Matrix4d m1) {
/* 1552 */     if (this != m1) {
/* 1553 */       this.m00 = m1.m00;
/* 1554 */       this.m01 = m1.m10;
/* 1555 */       this.m02 = m1.m20;
/* 1556 */       this.m03 = m1.m30;
/*      */       
/* 1558 */       this.m10 = m1.m01;
/* 1559 */       this.m11 = m1.m11;
/* 1560 */       this.m12 = m1.m21;
/* 1561 */       this.m13 = m1.m31;
/*      */       
/* 1563 */       this.m20 = m1.m02;
/* 1564 */       this.m21 = m1.m12;
/* 1565 */       this.m22 = m1.m22;
/* 1566 */       this.m23 = m1.m32;
/*      */       
/* 1568 */       this.m30 = m1.m03;
/* 1569 */       this.m31 = m1.m13;
/* 1570 */       this.m32 = m1.m23;
/* 1571 */       this.m33 = m1.m33;
/*      */     } else {
/* 1573 */       transpose();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(double[] m) {
/* 1584 */     this.m00 = m[0];
/* 1585 */     this.m01 = m[1];
/* 1586 */     this.m02 = m[2];
/* 1587 */     this.m03 = m[3];
/* 1588 */     this.m10 = m[4];
/* 1589 */     this.m11 = m[5];
/* 1590 */     this.m12 = m[6];
/* 1591 */     this.m13 = m[7];
/* 1592 */     this.m20 = m[8];
/* 1593 */     this.m21 = m[9];
/* 1594 */     this.m22 = m[10];
/* 1595 */     this.m23 = m[11];
/* 1596 */     this.m30 = m[12];
/* 1597 */     this.m31 = m[13];
/* 1598 */     this.m32 = m[14];
/* 1599 */     this.m33 = m[15];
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
/* 1611 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02; this.m03 = 0.0D;
/* 1612 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12; this.m13 = 0.0D;
/* 1613 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22; this.m23 = 0.0D;
/* 1614 */     this.m30 = 0.0D; this.m31 = 0.0D; this.m32 = 0.0D; this.m33 = 1.0D;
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
/* 1626 */     this.m00 = m1.m00; this.m01 = m1.m01; this.m02 = m1.m02; this.m03 = 0.0D;
/* 1627 */     this.m10 = m1.m10; this.m11 = m1.m11; this.m12 = m1.m12; this.m13 = 0.0D;
/* 1628 */     this.m20 = m1.m20; this.m21 = m1.m21; this.m22 = m1.m22; this.m23 = 0.0D;
/* 1629 */     this.m30 = 0.0D; this.m31 = 0.0D; this.m32 = 0.0D; this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4d q1) {
/* 1639 */     this.m00 = 1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z;
/* 1640 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z);
/* 1641 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1643 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z);
/* 1644 */     this.m11 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z;
/* 1645 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1647 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y);
/* 1648 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x);
/* 1649 */     this.m22 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y;
/*      */     
/* 1651 */     this.m03 = 0.0D;
/* 1652 */     this.m13 = 0.0D;
/* 1653 */     this.m23 = 0.0D;
/*      */     
/* 1655 */     this.m30 = 0.0D;
/* 1656 */     this.m31 = 0.0D;
/* 1657 */     this.m32 = 0.0D;
/* 1658 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4d a1) {
/* 1668 */     double mag = Math.sqrt(a1.x * a1.x + a1.y * a1.y + a1.z * a1.z);
/*      */     
/* 1670 */     if (mag < 1.0E-10D) {
/* 1671 */       this.m00 = 1.0D;
/* 1672 */       this.m01 = 0.0D;
/* 1673 */       this.m02 = 0.0D;
/*      */       
/* 1675 */       this.m10 = 0.0D;
/* 1676 */       this.m11 = 1.0D;
/* 1677 */       this.m12 = 0.0D;
/*      */       
/* 1679 */       this.m20 = 0.0D;
/* 1680 */       this.m21 = 0.0D;
/* 1681 */       this.m22 = 1.0D;
/*      */     } else {
/* 1683 */       mag = 1.0D / mag;
/* 1684 */       double ax = a1.x * mag;
/* 1685 */       double ay = a1.y * mag;
/* 1686 */       double az = a1.z * mag;
/*      */       
/* 1688 */       double sinTheta = Math.sin(a1.angle);
/* 1689 */       double cosTheta = Math.cos(a1.angle);
/* 1690 */       double t = 1.0D - cosTheta;
/*      */       
/* 1692 */       double xz = ax * az;
/* 1693 */       double xy = ax * ay;
/* 1694 */       double yz = ay * az;
/*      */       
/* 1696 */       this.m00 = t * ax * ax + cosTheta;
/* 1697 */       this.m01 = t * xy - sinTheta * az;
/* 1698 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/* 1700 */       this.m10 = t * xy + sinTheta * az;
/* 1701 */       this.m11 = t * ay * ay + cosTheta;
/* 1702 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/* 1704 */       this.m20 = t * xz - sinTheta * ay;
/* 1705 */       this.m21 = t * yz + sinTheta * ax;
/* 1706 */       this.m22 = t * az * az + cosTheta;
/*      */     } 
/*      */     
/* 1709 */     this.m03 = 0.0D;
/* 1710 */     this.m13 = 0.0D;
/* 1711 */     this.m23 = 0.0D;
/*      */     
/* 1713 */     this.m30 = 0.0D;
/* 1714 */     this.m31 = 0.0D;
/* 1715 */     this.m32 = 0.0D;
/* 1716 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Quat4f q1) {
/* 1726 */     this.m00 = 1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z;
/* 1727 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z);
/* 1728 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1730 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z);
/* 1731 */     this.m11 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z;
/* 1732 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1734 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y);
/* 1735 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x);
/* 1736 */     this.m22 = 1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y;
/*      */     
/* 1738 */     this.m03 = 0.0D;
/* 1739 */     this.m13 = 0.0D;
/* 1740 */     this.m23 = 0.0D;
/*      */     
/* 1742 */     this.m30 = 0.0D;
/* 1743 */     this.m31 = 0.0D;
/* 1744 */     this.m32 = 0.0D;
/* 1745 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(AxisAngle4f a1) {
/* 1755 */     double mag = Math.sqrt((a1.x * a1.x + a1.y * a1.y + a1.z * a1.z));
/*      */     
/* 1757 */     if (mag < 1.0E-10D) {
/* 1758 */       this.m00 = 1.0D;
/* 1759 */       this.m01 = 0.0D;
/* 1760 */       this.m02 = 0.0D;
/*      */       
/* 1762 */       this.m10 = 0.0D;
/* 1763 */       this.m11 = 1.0D;
/* 1764 */       this.m12 = 0.0D;
/*      */       
/* 1766 */       this.m20 = 0.0D;
/* 1767 */       this.m21 = 0.0D;
/* 1768 */       this.m22 = 1.0D;
/*      */     } else {
/* 1770 */       mag = 1.0D / mag;
/* 1771 */       double ax = a1.x * mag;
/* 1772 */       double ay = a1.y * mag;
/* 1773 */       double az = a1.z * mag;
/*      */       
/* 1775 */       double sinTheta = Math.sin(a1.angle);
/* 1776 */       double cosTheta = Math.cos(a1.angle);
/* 1777 */       double t = 1.0D - cosTheta;
/*      */       
/* 1779 */       double xz = ax * az;
/* 1780 */       double xy = ax * ay;
/* 1781 */       double yz = ay * az;
/*      */       
/* 1783 */       this.m00 = t * ax * ax + cosTheta;
/* 1784 */       this.m01 = t * xy - sinTheta * az;
/* 1785 */       this.m02 = t * xz + sinTheta * ay;
/*      */       
/* 1787 */       this.m10 = t * xy + sinTheta * az;
/* 1788 */       this.m11 = t * ay * ay + cosTheta;
/* 1789 */       this.m12 = t * yz - sinTheta * ax;
/*      */       
/* 1791 */       this.m20 = t * xz - sinTheta * ay;
/* 1792 */       this.m21 = t * yz + sinTheta * ax;
/* 1793 */       this.m22 = t * az * az + cosTheta;
/*      */     } 
/* 1795 */     this.m03 = 0.0D;
/* 1796 */     this.m13 = 0.0D;
/* 1797 */     this.m23 = 0.0D;
/*      */     
/* 1799 */     this.m30 = 0.0D;
/* 1800 */     this.m31 = 0.0D;
/* 1801 */     this.m32 = 0.0D;
/* 1802 */     this.m33 = 1.0D;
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
/* 1814 */     this.m00 = s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/* 1815 */     this.m10 = s * 2.0D * (q1.x * q1.y + q1.w * q1.z);
/* 1816 */     this.m20 = s * 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1818 */     this.m01 = s * 2.0D * (q1.x * q1.y - q1.w * q1.z);
/* 1819 */     this.m11 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/* 1820 */     this.m21 = s * 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1822 */     this.m02 = s * 2.0D * (q1.x * q1.z + q1.w * q1.y);
/* 1823 */     this.m12 = s * 2.0D * (q1.y * q1.z - q1.w * q1.x);
/* 1824 */     this.m22 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/* 1826 */     this.m03 = t1.x;
/* 1827 */     this.m13 = t1.y;
/* 1828 */     this.m23 = t1.z;
/*      */     
/* 1830 */     this.m30 = 0.0D;
/* 1831 */     this.m31 = 0.0D;
/* 1832 */     this.m32 = 0.0D;
/* 1833 */     this.m33 = 1.0D;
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
/*      */   public final void set(Quat4f q1, Vector3d t1, double s) {
/* 1845 */     this.m00 = s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/* 1846 */     this.m10 = s * 2.0D * (q1.x * q1.y + q1.w * q1.z);
/* 1847 */     this.m20 = s * 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1849 */     this.m01 = s * 2.0D * (q1.x * q1.y - q1.w * q1.z);
/* 1850 */     this.m11 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/* 1851 */     this.m21 = s * 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1853 */     this.m02 = s * 2.0D * (q1.x * q1.z + q1.w * q1.y);
/* 1854 */     this.m12 = s * 2.0D * (q1.y * q1.z - q1.w * q1.x);
/* 1855 */     this.m22 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/* 1857 */     this.m03 = t1.x;
/* 1858 */     this.m13 = t1.y;
/* 1859 */     this.m23 = t1.z;
/*      */     
/* 1861 */     this.m30 = 0.0D;
/* 1862 */     this.m31 = 0.0D;
/* 1863 */     this.m32 = 0.0D;
/* 1864 */     this.m33 = 1.0D;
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
/* 1876 */     this.m00 = s * (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z);
/* 1877 */     this.m10 = s * 2.0D * (q1.x * q1.y + q1.w * q1.z);
/* 1878 */     this.m20 = s * 2.0D * (q1.x * q1.z - q1.w * q1.y);
/*      */     
/* 1880 */     this.m01 = s * 2.0D * (q1.x * q1.y - q1.w * q1.z);
/* 1881 */     this.m11 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z);
/* 1882 */     this.m21 = s * 2.0D * (q1.y * q1.z + q1.w * q1.x);
/*      */     
/* 1884 */     this.m02 = s * 2.0D * (q1.x * q1.z + q1.w * q1.y);
/* 1885 */     this.m12 = s * 2.0D * (q1.y * q1.z - q1.w * q1.x);
/* 1886 */     this.m22 = s * (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y);
/*      */     
/* 1888 */     this.m03 = t1.x;
/* 1889 */     this.m13 = t1.y;
/* 1890 */     this.m23 = t1.z;
/*      */     
/* 1892 */     this.m30 = 0.0D;
/* 1893 */     this.m31 = 0.0D;
/* 1894 */     this.m32 = 0.0D;
/* 1895 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4f m1) {
/* 1905 */     this.m00 = m1.m00;
/* 1906 */     this.m01 = m1.m01;
/* 1907 */     this.m02 = m1.m02;
/* 1908 */     this.m03 = m1.m03;
/*      */     
/* 1910 */     this.m10 = m1.m10;
/* 1911 */     this.m11 = m1.m11;
/* 1912 */     this.m12 = m1.m12;
/* 1913 */     this.m13 = m1.m13;
/*      */     
/* 1915 */     this.m20 = m1.m20;
/* 1916 */     this.m21 = m1.m21;
/* 1917 */     this.m22 = m1.m22;
/* 1918 */     this.m23 = m1.m23;
/*      */     
/* 1920 */     this.m30 = m1.m30;
/* 1921 */     this.m31 = m1.m31;
/* 1922 */     this.m32 = m1.m32;
/* 1923 */     this.m33 = m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4d m1) {
/* 1933 */     this.m00 = m1.m00;
/* 1934 */     this.m01 = m1.m01;
/* 1935 */     this.m02 = m1.m02;
/* 1936 */     this.m03 = m1.m03;
/*      */     
/* 1938 */     this.m10 = m1.m10;
/* 1939 */     this.m11 = m1.m11;
/* 1940 */     this.m12 = m1.m12;
/* 1941 */     this.m13 = m1.m13;
/*      */     
/* 1943 */     this.m20 = m1.m20;
/* 1944 */     this.m21 = m1.m21;
/* 1945 */     this.m22 = m1.m22;
/* 1946 */     this.m23 = m1.m23;
/*      */     
/* 1948 */     this.m30 = m1.m30;
/* 1949 */     this.m31 = m1.m31;
/* 1950 */     this.m32 = m1.m32;
/* 1951 */     this.m33 = m1.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert(Matrix4d m1) {
/* 1962 */     invertGeneral(m1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert() {
/* 1970 */     invertGeneral(this);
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
/*      */   final void invertGeneral(Matrix4d m1) {
/* 1982 */     double[] result = new double[16];
/* 1983 */     int[] row_perm = new int[4];
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1988 */     double[] tmp = new double[16];
/*      */     
/* 1990 */     tmp[0] = m1.m00;
/* 1991 */     tmp[1] = m1.m01;
/* 1992 */     tmp[2] = m1.m02;
/* 1993 */     tmp[3] = m1.m03;
/*      */     
/* 1995 */     tmp[4] = m1.m10;
/* 1996 */     tmp[5] = m1.m11;
/* 1997 */     tmp[6] = m1.m12;
/* 1998 */     tmp[7] = m1.m13;
/*      */     
/* 2000 */     tmp[8] = m1.m20;
/* 2001 */     tmp[9] = m1.m21;
/* 2002 */     tmp[10] = m1.m22;
/* 2003 */     tmp[11] = m1.m23;
/*      */     
/* 2005 */     tmp[12] = m1.m30;
/* 2006 */     tmp[13] = m1.m31;
/* 2007 */     tmp[14] = m1.m32;
/* 2008 */     tmp[15] = m1.m33;
/*      */ 
/*      */     
/* 2011 */     if (!luDecomposition(tmp, row_perm))
/*      */     {
/* 2013 */       throw new SingularMatrixException(VecMathI18N.getString("Matrix4d10"));
/*      */     }
/*      */ 
/*      */     
/* 2017 */     for (int i = 0; i < 16; ) { result[i] = 0.0D; i++; }
/* 2018 */      result[0] = 1.0D; result[5] = 1.0D; result[10] = 1.0D; result[15] = 1.0D;
/* 2019 */     luBacksubstitution(tmp, row_perm, result);
/*      */     
/* 2021 */     this.m00 = result[0];
/* 2022 */     this.m01 = result[1];
/* 2023 */     this.m02 = result[2];
/* 2024 */     this.m03 = result[3];
/*      */     
/* 2026 */     this.m10 = result[4];
/* 2027 */     this.m11 = result[5];
/* 2028 */     this.m12 = result[6];
/* 2029 */     this.m13 = result[7];
/*      */     
/* 2031 */     this.m20 = result[8];
/* 2032 */     this.m21 = result[9];
/* 2033 */     this.m22 = result[10];
/* 2034 */     this.m23 = result[11];
/*      */     
/* 2036 */     this.m30 = result[12];
/* 2037 */     this.m31 = result[13];
/* 2038 */     this.m32 = result[14];
/* 2039 */     this.m33 = result[15];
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
/* 2066 */     double[] row_scale = new double[4];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2074 */     int ptr = 0;
/* 2075 */     int rs = 0;
/*      */ 
/*      */     
/* 2078 */     int i = 4;
/* 2079 */     while (i-- != 0) {
/* 2080 */       double big = 0.0D;
/*      */ 
/*      */       
/* 2083 */       int k = 4;
/* 2084 */       while (k-- != 0) {
/* 2085 */         double temp = matrix0[ptr++];
/* 2086 */         temp = Math.abs(temp);
/* 2087 */         if (temp > big) {
/* 2088 */           big = temp;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 2093 */       if (big == 0.0D) {
/* 2094 */         return false;
/*      */       }
/* 2096 */       row_scale[rs++] = 1.0D / big;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2104 */     int mtx = 0;
/*      */ 
/*      */     
/* 2107 */     for (int j = 0; j < 4; j++) {
/*      */       int k;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2113 */       for (k = 0; k < j; k++) {
/* 2114 */         int target = mtx + 4 * k + j;
/* 2115 */         double sum = matrix0[target];
/* 2116 */         int m = k;
/* 2117 */         int p1 = mtx + 4 * k;
/* 2118 */         int p2 = mtx + j;
/* 2119 */         while (m-- != 0) {
/* 2120 */           sum -= matrix0[p1] * matrix0[p2];
/* 2121 */           p1++;
/* 2122 */           p2 += 4;
/*      */         } 
/* 2124 */         matrix0[target] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2129 */       double big = 0.0D;
/* 2130 */       int imax = -1;
/* 2131 */       for (k = j; k < 4; k++) {
/* 2132 */         int target = mtx + 4 * k + j;
/* 2133 */         double sum = matrix0[target];
/* 2134 */         int m = j;
/* 2135 */         int p1 = mtx + 4 * k;
/* 2136 */         int p2 = mtx + j;
/* 2137 */         while (m-- != 0) {
/* 2138 */           sum -= matrix0[p1] * matrix0[p2];
/* 2139 */           p1++;
/* 2140 */           p2 += 4;
/*      */         } 
/* 2142 */         matrix0[target] = sum;
/*      */         
/*      */         double temp;
/* 2145 */         if ((temp = row_scale[k] * Math.abs(sum)) >= big) {
/* 2146 */           big = temp;
/* 2147 */           imax = k;
/*      */         } 
/*      */       } 
/*      */       
/* 2151 */       if (imax < 0) {
/* 2152 */         throw new RuntimeException(VecMathI18N.getString("Matrix4d11"));
/*      */       }
/*      */ 
/*      */       
/* 2156 */       if (j != imax) {
/*      */         
/* 2158 */         int m = 4;
/* 2159 */         int p1 = mtx + 4 * imax;
/* 2160 */         int p2 = mtx + 4 * j;
/* 2161 */         while (m-- != 0) {
/* 2162 */           double temp = matrix0[p1];
/* 2163 */           matrix0[p1++] = matrix0[p2];
/* 2164 */           matrix0[p2++] = temp;
/*      */         } 
/*      */ 
/*      */         
/* 2168 */         row_scale[imax] = row_scale[j];
/*      */       } 
/*      */ 
/*      */       
/* 2172 */       row_perm[j] = imax;
/*      */ 
/*      */       
/* 2175 */       if (matrix0[mtx + 4 * j + j] == 0.0D) {
/* 2176 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 2180 */       if (j != 3) {
/* 2181 */         double temp = 1.0D / matrix0[mtx + 4 * j + j];
/* 2182 */         int target = mtx + 4 * (j + 1) + j;
/* 2183 */         k = 3 - j;
/* 2184 */         while (k-- != 0) {
/* 2185 */           matrix0[target] = matrix0[target] * temp;
/* 2186 */           target += 4;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2192 */     return true;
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
/* 2222 */     int rp = 0;
/*      */ 
/*      */     
/* 2225 */     for (int k = 0; k < 4; k++) {
/*      */       
/* 2227 */       int cv = k;
/* 2228 */       int ii = -1;
/*      */ 
/*      */       
/* 2231 */       for (int i = 0; i < 4; i++) {
/*      */ 
/*      */         
/* 2234 */         int ip = row_perm[rp + i];
/* 2235 */         double sum = matrix2[cv + 4 * ip];
/* 2236 */         matrix2[cv + 4 * ip] = matrix2[cv + 4 * i];
/* 2237 */         if (ii >= 0) {
/*      */           
/* 2239 */           int m = i * 4;
/* 2240 */           for (int j = ii; j <= i - 1; j++) {
/* 2241 */             sum -= matrix1[m + j] * matrix2[cv + 4 * j];
/*      */           }
/*      */         }
/* 2244 */         else if (sum != 0.0D) {
/* 2245 */           ii = i;
/*      */         } 
/* 2247 */         matrix2[cv + 4 * i] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2252 */       int rv = 12;
/* 2253 */       matrix2[cv + 12] = matrix2[cv + 12] / matrix1[rv + 3];
/*      */       
/* 2255 */       rv -= 4;
/* 2256 */       matrix2[cv + 8] = (matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 2];
/*      */ 
/*      */       
/* 2259 */       rv -= 4;
/* 2260 */       matrix2[cv + 4] = (matrix2[cv + 4] - matrix1[rv + 2] * matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 1];
/*      */ 
/*      */ 
/*      */       
/* 2264 */       rv -= 4;
/* 2265 */       matrix2[cv + 0] = (matrix2[cv + 0] - matrix1[rv + 1] * matrix2[cv + 4] - matrix1[rv + 2] * matrix2[cv + 8] - matrix1[rv + 3] * matrix2[cv + 12]) / matrix1[rv + 0];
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
/*      */   public final double determinant() {
/* 2282 */     double det = this.m00 * (this.m11 * this.m22 * this.m33 + this.m12 * this.m23 * this.m31 + this.m13 * this.m21 * this.m32 - this.m13 * this.m22 * this.m31 - this.m11 * this.m23 * this.m32 - this.m12 * this.m21 * this.m33);
/*      */     
/* 2284 */     det -= this.m01 * (this.m10 * this.m22 * this.m33 + this.m12 * this.m23 * this.m30 + this.m13 * this.m20 * this.m32 - this.m13 * this.m22 * this.m30 - this.m10 * this.m23 * this.m32 - this.m12 * this.m20 * this.m33);
/*      */     
/* 2286 */     det += this.m02 * (this.m10 * this.m21 * this.m33 + this.m11 * this.m23 * this.m30 + this.m13 * this.m20 * this.m31 - this.m13 * this.m21 * this.m30 - this.m10 * this.m23 * this.m31 - this.m11 * this.m20 * this.m33);
/*      */     
/* 2288 */     det -= this.m03 * (this.m10 * this.m21 * this.m32 + this.m11 * this.m22 * this.m30 + this.m12 * this.m20 * this.m31 - this.m12 * this.m21 * this.m30 - this.m10 * this.m22 * this.m31 - this.m11 * this.m20 * this.m32);
/*      */ 
/*      */     
/* 2291 */     return det;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(double scale) {
/* 2301 */     this.m00 = scale;
/* 2302 */     this.m01 = 0.0D;
/* 2303 */     this.m02 = 0.0D;
/* 2304 */     this.m03 = 0.0D;
/*      */     
/* 2306 */     this.m10 = 0.0D;
/* 2307 */     this.m11 = scale;
/* 2308 */     this.m12 = 0.0D;
/* 2309 */     this.m13 = 0.0D;
/*      */     
/* 2311 */     this.m20 = 0.0D;
/* 2312 */     this.m21 = 0.0D;
/* 2313 */     this.m22 = scale;
/* 2314 */     this.m23 = 0.0D;
/*      */     
/* 2316 */     this.m30 = 0.0D;
/* 2317 */     this.m31 = 0.0D;
/* 2318 */     this.m32 = 0.0D;
/* 2319 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Vector3d v1) {
/* 2329 */     this.m00 = 1.0D;
/* 2330 */     this.m01 = 0.0D;
/* 2331 */     this.m02 = 0.0D;
/* 2332 */     this.m03 = v1.x;
/*      */     
/* 2334 */     this.m10 = 0.0D;
/* 2335 */     this.m11 = 1.0D;
/* 2336 */     this.m12 = 0.0D;
/* 2337 */     this.m13 = v1.y;
/*      */     
/* 2339 */     this.m20 = 0.0D;
/* 2340 */     this.m21 = 0.0D;
/* 2341 */     this.m22 = 1.0D;
/* 2342 */     this.m23 = v1.z;
/*      */     
/* 2344 */     this.m30 = 0.0D;
/* 2345 */     this.m31 = 0.0D;
/* 2346 */     this.m32 = 0.0D;
/* 2347 */     this.m33 = 1.0D;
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
/*      */   public final void set(double scale, Vector3d v1) {
/* 2359 */     this.m00 = scale;
/* 2360 */     this.m01 = 0.0D;
/* 2361 */     this.m02 = 0.0D;
/* 2362 */     this.m03 = v1.x;
/*      */     
/* 2364 */     this.m10 = 0.0D;
/* 2365 */     this.m11 = scale;
/* 2366 */     this.m12 = 0.0D;
/* 2367 */     this.m13 = v1.y;
/*      */     
/* 2369 */     this.m20 = 0.0D;
/* 2370 */     this.m21 = 0.0D;
/* 2371 */     this.m22 = scale;
/* 2372 */     this.m23 = v1.z;
/*      */     
/* 2374 */     this.m30 = 0.0D;
/* 2375 */     this.m31 = 0.0D;
/* 2376 */     this.m32 = 0.0D;
/* 2377 */     this.m33 = 1.0D;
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
/*      */   public final void set(Vector3d v1, double scale) {
/* 2389 */     this.m00 = scale;
/* 2390 */     this.m01 = 0.0D;
/* 2391 */     this.m02 = 0.0D;
/* 2392 */     this.m03 = scale * v1.x;
/*      */     
/* 2394 */     this.m10 = 0.0D;
/* 2395 */     this.m11 = scale;
/* 2396 */     this.m12 = 0.0D;
/* 2397 */     this.m13 = scale * v1.y;
/*      */     
/* 2399 */     this.m20 = 0.0D;
/* 2400 */     this.m21 = 0.0D;
/* 2401 */     this.m22 = scale;
/* 2402 */     this.m23 = scale * v1.z;
/*      */     
/* 2404 */     this.m30 = 0.0D;
/* 2405 */     this.m31 = 0.0D;
/* 2406 */     this.m32 = 0.0D;
/* 2407 */     this.m33 = 1.0D;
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
/* 2420 */     this.m00 = (m1.m00 * scale);
/* 2421 */     this.m01 = (m1.m01 * scale);
/* 2422 */     this.m02 = (m1.m02 * scale);
/* 2423 */     this.m03 = t1.x;
/*      */     
/* 2425 */     this.m10 = (m1.m10 * scale);
/* 2426 */     this.m11 = (m1.m11 * scale);
/* 2427 */     this.m12 = (m1.m12 * scale);
/* 2428 */     this.m13 = t1.y;
/*      */     
/* 2430 */     this.m20 = (m1.m20 * scale);
/* 2431 */     this.m21 = (m1.m21 * scale);
/* 2432 */     this.m22 = (m1.m22 * scale);
/* 2433 */     this.m23 = t1.z;
/*      */     
/* 2435 */     this.m30 = 0.0D;
/* 2436 */     this.m31 = 0.0D;
/* 2437 */     this.m32 = 0.0D;
/* 2438 */     this.m33 = 1.0D;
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
/*      */   public final void set(Matrix3d m1, Vector3d t1, double scale) {
/* 2452 */     this.m00 = m1.m00 * scale;
/* 2453 */     this.m01 = m1.m01 * scale;
/* 2454 */     this.m02 = m1.m02 * scale;
/* 2455 */     this.m03 = t1.x;
/*      */     
/* 2457 */     this.m10 = m1.m10 * scale;
/* 2458 */     this.m11 = m1.m11 * scale;
/* 2459 */     this.m12 = m1.m12 * scale;
/* 2460 */     this.m13 = t1.y;
/*      */     
/* 2462 */     this.m20 = m1.m20 * scale;
/* 2463 */     this.m21 = m1.m21 * scale;
/* 2464 */     this.m22 = m1.m22 * scale;
/* 2465 */     this.m23 = t1.z;
/*      */     
/* 2467 */     this.m30 = 0.0D;
/* 2468 */     this.m31 = 0.0D;
/* 2469 */     this.m32 = 0.0D;
/* 2470 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setTranslation(Vector3d trans) {
/* 2481 */     this.m03 = trans.x;
/* 2482 */     this.m13 = trans.y;
/* 2483 */     this.m23 = trans.z;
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
/* 2495 */     double sinAngle = Math.sin(angle);
/* 2496 */     double cosAngle = Math.cos(angle);
/*      */     
/* 2498 */     this.m00 = 1.0D;
/* 2499 */     this.m01 = 0.0D;
/* 2500 */     this.m02 = 0.0D;
/* 2501 */     this.m03 = 0.0D;
/*      */     
/* 2503 */     this.m10 = 0.0D;
/* 2504 */     this.m11 = cosAngle;
/* 2505 */     this.m12 = -sinAngle;
/* 2506 */     this.m13 = 0.0D;
/*      */     
/* 2508 */     this.m20 = 0.0D;
/* 2509 */     this.m21 = sinAngle;
/* 2510 */     this.m22 = cosAngle;
/* 2511 */     this.m23 = 0.0D;
/*      */     
/* 2513 */     this.m30 = 0.0D;
/* 2514 */     this.m31 = 0.0D;
/* 2515 */     this.m32 = 0.0D;
/* 2516 */     this.m33 = 1.0D;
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
/* 2528 */     double sinAngle = Math.sin(angle);
/* 2529 */     double cosAngle = Math.cos(angle);
/*      */     
/* 2531 */     this.m00 = cosAngle;
/* 2532 */     this.m01 = 0.0D;
/* 2533 */     this.m02 = sinAngle;
/* 2534 */     this.m03 = 0.0D;
/*      */     
/* 2536 */     this.m10 = 0.0D;
/* 2537 */     this.m11 = 1.0D;
/* 2538 */     this.m12 = 0.0D;
/* 2539 */     this.m13 = 0.0D;
/*      */     
/* 2541 */     this.m20 = -sinAngle;
/* 2542 */     this.m21 = 0.0D;
/* 2543 */     this.m22 = cosAngle;
/* 2544 */     this.m23 = 0.0D;
/*      */     
/* 2546 */     this.m30 = 0.0D;
/* 2547 */     this.m31 = 0.0D;
/* 2548 */     this.m32 = 0.0D;
/* 2549 */     this.m33 = 1.0D;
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
/* 2561 */     double sinAngle = Math.sin(angle);
/* 2562 */     double cosAngle = Math.cos(angle);
/*      */     
/* 2564 */     this.m00 = cosAngle;
/* 2565 */     this.m01 = -sinAngle;
/* 2566 */     this.m02 = 0.0D;
/* 2567 */     this.m03 = 0.0D;
/*      */     
/* 2569 */     this.m10 = sinAngle;
/* 2570 */     this.m11 = cosAngle;
/* 2571 */     this.m12 = 0.0D;
/* 2572 */     this.m13 = 0.0D;
/*      */     
/* 2574 */     this.m20 = 0.0D;
/* 2575 */     this.m21 = 0.0D;
/* 2576 */     this.m22 = 1.0D;
/* 2577 */     this.m23 = 0.0D;
/*      */     
/* 2579 */     this.m30 = 0.0D;
/* 2580 */     this.m31 = 0.0D;
/* 2581 */     this.m32 = 0.0D;
/* 2582 */     this.m33 = 1.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(double scalar) {
/* 2591 */     this.m00 *= scalar;
/* 2592 */     this.m01 *= scalar;
/* 2593 */     this.m02 *= scalar;
/* 2594 */     this.m03 *= scalar;
/* 2595 */     this.m10 *= scalar;
/* 2596 */     this.m11 *= scalar;
/* 2597 */     this.m12 *= scalar;
/* 2598 */     this.m13 *= scalar;
/* 2599 */     this.m20 *= scalar;
/* 2600 */     this.m21 *= scalar;
/* 2601 */     this.m22 *= scalar;
/* 2602 */     this.m23 *= scalar;
/* 2603 */     this.m30 *= scalar;
/* 2604 */     this.m31 *= scalar;
/* 2605 */     this.m32 *= scalar;
/* 2606 */     this.m33 *= scalar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(double scalar, Matrix4d m1) {
/* 2617 */     m1.m00 *= scalar;
/* 2618 */     m1.m01 *= scalar;
/* 2619 */     m1.m02 *= scalar;
/* 2620 */     m1.m03 *= scalar;
/* 2621 */     m1.m10 *= scalar;
/* 2622 */     m1.m11 *= scalar;
/* 2623 */     m1.m12 *= scalar;
/* 2624 */     m1.m13 *= scalar;
/* 2625 */     m1.m20 *= scalar;
/* 2626 */     m1.m21 *= scalar;
/* 2627 */     m1.m22 *= scalar;
/* 2628 */     m1.m23 *= scalar;
/* 2629 */     m1.m30 *= scalar;
/* 2630 */     m1.m31 *= scalar;
/* 2631 */     m1.m32 *= scalar;
/* 2632 */     m1.m33 *= scalar;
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
/*      */   public final void mul(Matrix4d m1) {
/* 2647 */     double m00 = this.m00 * m1.m00 + this.m01 * m1.m10 + this.m02 * m1.m20 + this.m03 * m1.m30;
/*      */     
/* 2649 */     double m01 = this.m00 * m1.m01 + this.m01 * m1.m11 + this.m02 * m1.m21 + this.m03 * m1.m31;
/*      */     
/* 2651 */     double m02 = this.m00 * m1.m02 + this.m01 * m1.m12 + this.m02 * m1.m22 + this.m03 * m1.m32;
/*      */     
/* 2653 */     double m03 = this.m00 * m1.m03 + this.m01 * m1.m13 + this.m02 * m1.m23 + this.m03 * m1.m33;
/*      */ 
/*      */     
/* 2656 */     double m10 = this.m10 * m1.m00 + this.m11 * m1.m10 + this.m12 * m1.m20 + this.m13 * m1.m30;
/*      */     
/* 2658 */     double m11 = this.m10 * m1.m01 + this.m11 * m1.m11 + this.m12 * m1.m21 + this.m13 * m1.m31;
/*      */     
/* 2660 */     double m12 = this.m10 * m1.m02 + this.m11 * m1.m12 + this.m12 * m1.m22 + this.m13 * m1.m32;
/*      */     
/* 2662 */     double m13 = this.m10 * m1.m03 + this.m11 * m1.m13 + this.m12 * m1.m23 + this.m13 * m1.m33;
/*      */ 
/*      */     
/* 2665 */     double m20 = this.m20 * m1.m00 + this.m21 * m1.m10 + this.m22 * m1.m20 + this.m23 * m1.m30;
/*      */     
/* 2667 */     double m21 = this.m20 * m1.m01 + this.m21 * m1.m11 + this.m22 * m1.m21 + this.m23 * m1.m31;
/*      */     
/* 2669 */     double m22 = this.m20 * m1.m02 + this.m21 * m1.m12 + this.m22 * m1.m22 + this.m23 * m1.m32;
/*      */     
/* 2671 */     double m23 = this.m20 * m1.m03 + this.m21 * m1.m13 + this.m22 * m1.m23 + this.m23 * m1.m33;
/*      */ 
/*      */     
/* 2674 */     double m30 = this.m30 * m1.m00 + this.m31 * m1.m10 + this.m32 * m1.m20 + this.m33 * m1.m30;
/*      */     
/* 2676 */     double m31 = this.m30 * m1.m01 + this.m31 * m1.m11 + this.m32 * m1.m21 + this.m33 * m1.m31;
/*      */     
/* 2678 */     double m32 = this.m30 * m1.m02 + this.m31 * m1.m12 + this.m32 * m1.m22 + this.m33 * m1.m32;
/*      */     
/* 2680 */     double m33 = this.m30 * m1.m03 + this.m31 * m1.m13 + this.m32 * m1.m23 + this.m33 * m1.m33;
/*      */ 
/*      */     
/* 2683 */     this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2684 */     this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2685 */     this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2686 */     this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mul(Matrix4d m1, Matrix4d m2) {
/* 2697 */     if (this != m1 && this != m2) {
/*      */       
/* 2699 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20 + m1.m03 * m2.m30;
/*      */       
/* 2701 */       this.m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21 + m1.m03 * m2.m31;
/*      */       
/* 2703 */       this.m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22 + m1.m03 * m2.m32;
/*      */       
/* 2705 */       this.m03 = m1.m00 * m2.m03 + m1.m01 * m2.m13 + m1.m02 * m2.m23 + m1.m03 * m2.m33;
/*      */ 
/*      */       
/* 2708 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20 + m1.m13 * m2.m30;
/*      */       
/* 2710 */       this.m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21 + m1.m13 * m2.m31;
/*      */       
/* 2712 */       this.m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22 + m1.m13 * m2.m32;
/*      */       
/* 2714 */       this.m13 = m1.m10 * m2.m03 + m1.m11 * m2.m13 + m1.m12 * m2.m23 + m1.m13 * m2.m33;
/*      */ 
/*      */       
/* 2717 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20 + m1.m23 * m2.m30;
/*      */       
/* 2719 */       this.m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21 + m1.m23 * m2.m31;
/*      */       
/* 2721 */       this.m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22 + m1.m23 * m2.m32;
/*      */       
/* 2723 */       this.m23 = m1.m20 * m2.m03 + m1.m21 * m2.m13 + m1.m22 * m2.m23 + m1.m23 * m2.m33;
/*      */ 
/*      */       
/* 2726 */       this.m30 = m1.m30 * m2.m00 + m1.m31 * m2.m10 + m1.m32 * m2.m20 + m1.m33 * m2.m30;
/*      */       
/* 2728 */       this.m31 = m1.m30 * m2.m01 + m1.m31 * m2.m11 + m1.m32 * m2.m21 + m1.m33 * m2.m31;
/*      */       
/* 2730 */       this.m32 = m1.m30 * m2.m02 + m1.m31 * m2.m12 + m1.m32 * m2.m22 + m1.m33 * m2.m32;
/*      */       
/* 2732 */       this.m33 = m1.m30 * m2.m03 + m1.m31 * m2.m13 + m1.m32 * m2.m23 + m1.m33 * m2.m33;
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/* 2741 */       double m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20 + m1.m03 * m2.m30;
/* 2742 */       double m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21 + m1.m03 * m2.m31;
/* 2743 */       double m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22 + m1.m03 * m2.m32;
/* 2744 */       double m03 = m1.m00 * m2.m03 + m1.m01 * m2.m13 + m1.m02 * m2.m23 + m1.m03 * m2.m33;
/*      */       
/* 2746 */       double m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20 + m1.m13 * m2.m30;
/* 2747 */       double m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21 + m1.m13 * m2.m31;
/* 2748 */       double m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22 + m1.m13 * m2.m32;
/* 2749 */       double m13 = m1.m10 * m2.m03 + m1.m11 * m2.m13 + m1.m12 * m2.m23 + m1.m13 * m2.m33;
/*      */       
/* 2751 */       double m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20 + m1.m23 * m2.m30;
/* 2752 */       double m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21 + m1.m23 * m2.m31;
/* 2753 */       double m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22 + m1.m23 * m2.m32;
/* 2754 */       double m23 = m1.m20 * m2.m03 + m1.m21 * m2.m13 + m1.m22 * m2.m23 + m1.m23 * m2.m33;
/*      */       
/* 2756 */       double m30 = m1.m30 * m2.m00 + m1.m31 * m2.m10 + m1.m32 * m2.m20 + m1.m33 * m2.m30;
/* 2757 */       double m31 = m1.m30 * m2.m01 + m1.m31 * m2.m11 + m1.m32 * m2.m21 + m1.m33 * m2.m31;
/* 2758 */       double m32 = m1.m30 * m2.m02 + m1.m31 * m2.m12 + m1.m32 * m2.m22 + m1.m33 * m2.m32;
/* 2759 */       double m33 = m1.m30 * m2.m03 + m1.m31 * m2.m13 + m1.m32 * m2.m23 + m1.m33 * m2.m33;
/*      */       
/* 2761 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2762 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2763 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2764 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeBoth(Matrix4d m1, Matrix4d m2) {
/* 2777 */     if (this != m1 && this != m2) {
/* 2778 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02 + m1.m30 * m2.m03;
/* 2779 */       this.m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12 + m1.m30 * m2.m13;
/* 2780 */       this.m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22 + m1.m30 * m2.m23;
/* 2781 */       this.m03 = m1.m00 * m2.m30 + m1.m10 * m2.m31 + m1.m20 * m2.m32 + m1.m30 * m2.m33;
/*      */       
/* 2783 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02 + m1.m31 * m2.m03;
/* 2784 */       this.m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12 + m1.m31 * m2.m13;
/* 2785 */       this.m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22 + m1.m31 * m2.m23;
/* 2786 */       this.m13 = m1.m01 * m2.m30 + m1.m11 * m2.m31 + m1.m21 * m2.m32 + m1.m31 * m2.m33;
/*      */       
/* 2788 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02 + m1.m32 * m2.m03;
/* 2789 */       this.m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12 + m1.m32 * m2.m13;
/* 2790 */       this.m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22 + m1.m32 * m2.m23;
/* 2791 */       this.m23 = m1.m02 * m2.m30 + m1.m12 * m2.m31 + m1.m22 * m2.m32 + m1.m32 * m2.m33;
/*      */       
/* 2793 */       this.m30 = m1.m03 * m2.m00 + m1.m13 * m2.m01 + m1.m23 * m2.m02 + m1.m33 * m2.m03;
/* 2794 */       this.m31 = m1.m03 * m2.m10 + m1.m13 * m2.m11 + m1.m23 * m2.m12 + m1.m33 * m2.m13;
/* 2795 */       this.m32 = m1.m03 * m2.m20 + m1.m13 * m2.m21 + m1.m23 * m2.m22 + m1.m33 * m2.m23;
/* 2796 */       this.m33 = m1.m03 * m2.m30 + m1.m13 * m2.m31 + m1.m23 * m2.m32 + m1.m33 * m2.m33;
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 2803 */       double m00 = m1.m00 * m2.m00 + m1.m10 * m2.m01 + m1.m20 * m2.m02 + m1.m30 * m2.m03;
/* 2804 */       double m01 = m1.m00 * m2.m10 + m1.m10 * m2.m11 + m1.m20 * m2.m12 + m1.m30 * m2.m13;
/* 2805 */       double m02 = m1.m00 * m2.m20 + m1.m10 * m2.m21 + m1.m20 * m2.m22 + m1.m30 * m2.m23;
/* 2806 */       double m03 = m1.m00 * m2.m30 + m1.m10 * m2.m31 + m1.m20 * m2.m32 + m1.m30 * m2.m33;
/*      */       
/* 2808 */       double m10 = m1.m01 * m2.m00 + m1.m11 * m2.m01 + m1.m21 * m2.m02 + m1.m31 * m2.m03;
/* 2809 */       double m11 = m1.m01 * m2.m10 + m1.m11 * m2.m11 + m1.m21 * m2.m12 + m1.m31 * m2.m13;
/* 2810 */       double m12 = m1.m01 * m2.m20 + m1.m11 * m2.m21 + m1.m21 * m2.m22 + m1.m31 * m2.m23;
/* 2811 */       double m13 = m1.m01 * m2.m30 + m1.m11 * m2.m31 + m1.m21 * m2.m32 + m1.m31 * m2.m33;
/*      */       
/* 2813 */       double m20 = m1.m02 * m2.m00 + m1.m12 * m2.m01 + m1.m22 * m2.m02 + m1.m32 * m2.m03;
/* 2814 */       double m21 = m1.m02 * m2.m10 + m1.m12 * m2.m11 + m1.m22 * m2.m12 + m1.m32 * m2.m13;
/* 2815 */       double m22 = m1.m02 * m2.m20 + m1.m12 * m2.m21 + m1.m22 * m2.m22 + m1.m32 * m2.m23;
/* 2816 */       double m23 = m1.m02 * m2.m30 + m1.m12 * m2.m31 + m1.m22 * m2.m32 + m1.m32 * m2.m33;
/*      */       
/* 2818 */       double m30 = m1.m03 * m2.m00 + m1.m13 * m2.m01 + m1.m23 * m2.m02 + m1.m33 * m2.m03;
/* 2819 */       double m31 = m1.m03 * m2.m10 + m1.m13 * m2.m11 + m1.m23 * m2.m12 + m1.m33 * m2.m13;
/* 2820 */       double m32 = m1.m03 * m2.m20 + m1.m13 * m2.m21 + m1.m23 * m2.m22 + m1.m33 * m2.m23;
/* 2821 */       double m33 = m1.m03 * m2.m30 + m1.m13 * m2.m31 + m1.m23 * m2.m32 + m1.m33 * m2.m33;
/*      */       
/* 2823 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2824 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2825 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2826 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeRight(Matrix4d m1, Matrix4d m2) {
/* 2841 */     if (this != m1 && this != m2) {
/* 2842 */       this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02 + m1.m03 * m2.m03;
/* 2843 */       this.m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12 + m1.m03 * m2.m13;
/* 2844 */       this.m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22 + m1.m03 * m2.m23;
/* 2845 */       this.m03 = m1.m00 * m2.m30 + m1.m01 * m2.m31 + m1.m02 * m2.m32 + m1.m03 * m2.m33;
/*      */       
/* 2847 */       this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02 + m1.m13 * m2.m03;
/* 2848 */       this.m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12 + m1.m13 * m2.m13;
/* 2849 */       this.m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22 + m1.m13 * m2.m23;
/* 2850 */       this.m13 = m1.m10 * m2.m30 + m1.m11 * m2.m31 + m1.m12 * m2.m32 + m1.m13 * m2.m33;
/*      */       
/* 2852 */       this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02 + m1.m23 * m2.m03;
/* 2853 */       this.m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12 + m1.m23 * m2.m13;
/* 2854 */       this.m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22 + m1.m23 * m2.m23;
/* 2855 */       this.m23 = m1.m20 * m2.m30 + m1.m21 * m2.m31 + m1.m22 * m2.m32 + m1.m23 * m2.m33;
/*      */       
/* 2857 */       this.m30 = m1.m30 * m2.m00 + m1.m31 * m2.m01 + m1.m32 * m2.m02 + m1.m33 * m2.m03;
/* 2858 */       this.m31 = m1.m30 * m2.m10 + m1.m31 * m2.m11 + m1.m32 * m2.m12 + m1.m33 * m2.m13;
/* 2859 */       this.m32 = m1.m30 * m2.m20 + m1.m31 * m2.m21 + m1.m32 * m2.m22 + m1.m33 * m2.m23;
/* 2860 */       this.m33 = m1.m30 * m2.m30 + m1.m31 * m2.m31 + m1.m32 * m2.m32 + m1.m33 * m2.m33;
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 2867 */       double m00 = m1.m00 * m2.m00 + m1.m01 * m2.m01 + m1.m02 * m2.m02 + m1.m03 * m2.m03;
/* 2868 */       double m01 = m1.m00 * m2.m10 + m1.m01 * m2.m11 + m1.m02 * m2.m12 + m1.m03 * m2.m13;
/* 2869 */       double m02 = m1.m00 * m2.m20 + m1.m01 * m2.m21 + m1.m02 * m2.m22 + m1.m03 * m2.m23;
/* 2870 */       double m03 = m1.m00 * m2.m30 + m1.m01 * m2.m31 + m1.m02 * m2.m32 + m1.m03 * m2.m33;
/*      */       
/* 2872 */       double m10 = m1.m10 * m2.m00 + m1.m11 * m2.m01 + m1.m12 * m2.m02 + m1.m13 * m2.m03;
/* 2873 */       double m11 = m1.m10 * m2.m10 + m1.m11 * m2.m11 + m1.m12 * m2.m12 + m1.m13 * m2.m13;
/* 2874 */       double m12 = m1.m10 * m2.m20 + m1.m11 * m2.m21 + m1.m12 * m2.m22 + m1.m13 * m2.m23;
/* 2875 */       double m13 = m1.m10 * m2.m30 + m1.m11 * m2.m31 + m1.m12 * m2.m32 + m1.m13 * m2.m33;
/*      */       
/* 2877 */       double m20 = m1.m20 * m2.m00 + m1.m21 * m2.m01 + m1.m22 * m2.m02 + m1.m23 * m2.m03;
/* 2878 */       double m21 = m1.m20 * m2.m10 + m1.m21 * m2.m11 + m1.m22 * m2.m12 + m1.m23 * m2.m13;
/* 2879 */       double m22 = m1.m20 * m2.m20 + m1.m21 * m2.m21 + m1.m22 * m2.m22 + m1.m23 * m2.m23;
/* 2880 */       double m23 = m1.m20 * m2.m30 + m1.m21 * m2.m31 + m1.m22 * m2.m32 + m1.m23 * m2.m33;
/*      */       
/* 2882 */       double m30 = m1.m30 * m2.m00 + m1.m31 * m2.m01 + m1.m32 * m2.m02 + m1.m33 * m2.m03;
/* 2883 */       double m31 = m1.m30 * m2.m10 + m1.m31 * m2.m11 + m1.m32 * m2.m12 + m1.m33 * m2.m13;
/* 2884 */       double m32 = m1.m30 * m2.m20 + m1.m31 * m2.m21 + m1.m32 * m2.m22 + m1.m33 * m2.m23;
/* 2885 */       double m33 = m1.m30 * m2.m30 + m1.m31 * m2.m31 + m1.m32 * m2.m32 + m1.m33 * m2.m33;
/*      */       
/* 2887 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2888 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2889 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2890 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public final void mulTransposeLeft(Matrix4d m1, Matrix4d m2) {
/* 2903 */     if (this != m1 && this != m2) {
/* 2904 */       this.m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20 + m1.m30 * m2.m30;
/* 2905 */       this.m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21 + m1.m30 * m2.m31;
/* 2906 */       this.m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22 + m1.m30 * m2.m32;
/* 2907 */       this.m03 = m1.m00 * m2.m03 + m1.m10 * m2.m13 + m1.m20 * m2.m23 + m1.m30 * m2.m33;
/*      */       
/* 2909 */       this.m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20 + m1.m31 * m2.m30;
/* 2910 */       this.m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21 + m1.m31 * m2.m31;
/* 2911 */       this.m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22 + m1.m31 * m2.m32;
/* 2912 */       this.m13 = m1.m01 * m2.m03 + m1.m11 * m2.m13 + m1.m21 * m2.m23 + m1.m31 * m2.m33;
/*      */       
/* 2914 */       this.m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20 + m1.m32 * m2.m30;
/* 2915 */       this.m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21 + m1.m32 * m2.m31;
/* 2916 */       this.m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22 + m1.m32 * m2.m32;
/* 2917 */       this.m23 = m1.m02 * m2.m03 + m1.m12 * m2.m13 + m1.m22 * m2.m23 + m1.m32 * m2.m33;
/*      */       
/* 2919 */       this.m30 = m1.m03 * m2.m00 + m1.m13 * m2.m10 + m1.m23 * m2.m20 + m1.m33 * m2.m30;
/* 2920 */       this.m31 = m1.m03 * m2.m01 + m1.m13 * m2.m11 + m1.m23 * m2.m21 + m1.m33 * m2.m31;
/* 2921 */       this.m32 = m1.m03 * m2.m02 + m1.m13 * m2.m12 + m1.m23 * m2.m22 + m1.m33 * m2.m32;
/* 2922 */       this.m33 = m1.m03 * m2.m03 + m1.m13 * m2.m13 + m1.m23 * m2.m23 + m1.m33 * m2.m33;
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/* 2931 */       double m00 = m1.m00 * m2.m00 + m1.m10 * m2.m10 + m1.m20 * m2.m20 + m1.m30 * m2.m30;
/* 2932 */       double m01 = m1.m00 * m2.m01 + m1.m10 * m2.m11 + m1.m20 * m2.m21 + m1.m30 * m2.m31;
/* 2933 */       double m02 = m1.m00 * m2.m02 + m1.m10 * m2.m12 + m1.m20 * m2.m22 + m1.m30 * m2.m32;
/* 2934 */       double m03 = m1.m00 * m2.m03 + m1.m10 * m2.m13 + m1.m20 * m2.m23 + m1.m30 * m2.m33;
/*      */       
/* 2936 */       double m10 = m1.m01 * m2.m00 + m1.m11 * m2.m10 + m1.m21 * m2.m20 + m1.m31 * m2.m30;
/* 2937 */       double m11 = m1.m01 * m2.m01 + m1.m11 * m2.m11 + m1.m21 * m2.m21 + m1.m31 * m2.m31;
/* 2938 */       double m12 = m1.m01 * m2.m02 + m1.m11 * m2.m12 + m1.m21 * m2.m22 + m1.m31 * m2.m32;
/* 2939 */       double m13 = m1.m01 * m2.m03 + m1.m11 * m2.m13 + m1.m21 * m2.m23 + m1.m31 * m2.m33;
/*      */       
/* 2941 */       double m20 = m1.m02 * m2.m00 + m1.m12 * m2.m10 + m1.m22 * m2.m20 + m1.m32 * m2.m30;
/* 2942 */       double m21 = m1.m02 * m2.m01 + m1.m12 * m2.m11 + m1.m22 * m2.m21 + m1.m32 * m2.m31;
/* 2943 */       double m22 = m1.m02 * m2.m02 + m1.m12 * m2.m12 + m1.m22 * m2.m22 + m1.m32 * m2.m32;
/* 2944 */       double m23 = m1.m02 * m2.m03 + m1.m12 * m2.m13 + m1.m22 * m2.m23 + m1.m32 * m2.m33;
/*      */       
/* 2946 */       double m30 = m1.m03 * m2.m00 + m1.m13 * m2.m10 + m1.m23 * m2.m20 + m1.m33 * m2.m30;
/* 2947 */       double m31 = m1.m03 * m2.m01 + m1.m13 * m2.m11 + m1.m23 * m2.m21 + m1.m33 * m2.m31;
/* 2948 */       double m32 = m1.m03 * m2.m02 + m1.m13 * m2.m12 + m1.m23 * m2.m22 + m1.m33 * m2.m32;
/* 2949 */       double m33 = m1.m03 * m2.m03 + m1.m13 * m2.m13 + m1.m23 * m2.m23 + m1.m33 * m2.m33;
/*      */       
/* 2951 */       this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
/* 2952 */       this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
/* 2953 */       this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
/* 2954 */       this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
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
/*      */   public boolean equals(Matrix4d m1) {
/*      */     try {
/* 2969 */       return (this.m00 == m1.m00 && this.m01 == m1.m01 && this.m02 == m1.m02 && this.m03 == m1.m03 && this.m10 == m1.m10 && this.m11 == m1.m11 && this.m12 == m1.m12 && this.m13 == m1.m13 && this.m20 == m1.m20 && this.m21 == m1.m21 && this.m22 == m1.m22 && this.m23 == m1.m23 && this.m30 == m1.m30 && this.m31 == m1.m31 && this.m32 == m1.m32 && this.m33 == m1.m33);
/*      */ 
/*      */     
/*      */     }
/*      */     catch (NullPointerException e2) {
/*      */ 
/*      */       
/* 2976 */       return false;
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
/* 2990 */     try { Matrix4d m2 = (Matrix4d)t1;
/* 2991 */       return (this.m00 == m2.m00 && this.m01 == m2.m01 && this.m02 == m2.m02 && this.m03 == m2.m03 && this.m10 == m2.m10 && this.m11 == m2.m11 && this.m12 == m2.m12 && this.m13 == m2.m13 && this.m20 == m2.m20 && this.m21 == m2.m21 && this.m22 == m2.m22 && this.m23 == m2.m23 && this.m30 == m2.m30 && this.m31 == m2.m31 && this.m32 == m2.m32 && this.m33 == m2.m33);
/*      */       
/*      */        }
/*      */     
/*      */     catch (ClassCastException e1)
/*      */     
/*      */     { 
/* 2998 */       return false; }
/* 2999 */     catch (NullPointerException e2) { return false; }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean epsilonEquals(Matrix4d m1, float epsilon) {
/* 3006 */     return epsilonEquals(m1, epsilon);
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
/*      */   public boolean epsilonEquals(Matrix4d m1, double epsilon) {
/* 3021 */     double diff = this.m00 - m1.m00;
/* 3022 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3024 */     diff = this.m01 - m1.m01;
/* 3025 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3027 */     diff = this.m02 - m1.m02;
/* 3028 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3030 */     diff = this.m03 - m1.m03;
/* 3031 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3033 */     diff = this.m10 - m1.m10;
/* 3034 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3036 */     diff = this.m11 - m1.m11;
/* 3037 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3039 */     diff = this.m12 - m1.m12;
/* 3040 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3042 */     diff = this.m13 - m1.m13;
/* 3043 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3045 */     diff = this.m20 - m1.m20;
/* 3046 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3048 */     diff = this.m21 - m1.m21;
/* 3049 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3051 */     diff = this.m22 - m1.m22;
/* 3052 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3054 */     diff = this.m23 - m1.m23;
/* 3055 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3057 */     diff = this.m30 - m1.m30;
/* 3058 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3060 */     diff = this.m31 - m1.m31;
/* 3061 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3063 */     diff = this.m32 - m1.m32;
/* 3064 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3066 */     diff = this.m33 - m1.m33;
/* 3067 */     if (((diff < 0.0D) ? -diff : diff) > epsilon) return false;
/*      */     
/* 3069 */     return true;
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
/*      */   public int hashCode() {
/* 3081 */     long bits = 1L;
/* 3082 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m00);
/* 3083 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m01);
/* 3084 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m02);
/* 3085 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m03);
/* 3086 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m10);
/* 3087 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m11);
/* 3088 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m12);
/* 3089 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m13);
/* 3090 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m20);
/* 3091 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m21);
/* 3092 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m22);
/* 3093 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m23);
/* 3094 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m30);
/* 3095 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m31);
/* 3096 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m32);
/* 3097 */     bits = 31L * bits + VecMathUtil.doubleToLongBits(this.m33);
/* 3098 */     return (int)(bits ^ bits >> 32L);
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
/*      */   public final void transform(Tuple4d vec, Tuple4d vecOut) {
/* 3111 */     double x = this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w;
/*      */     
/* 3113 */     double y = this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w;
/*      */     
/* 3115 */     double z = this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w;
/*      */     
/* 3117 */     vecOut.w = this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w;
/*      */     
/* 3119 */     vecOut.x = x;
/* 3120 */     vecOut.y = y;
/* 3121 */     vecOut.z = z;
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
/*      */   public final void transform(Tuple4d vec) {
/* 3133 */     double x = this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w;
/*      */     
/* 3135 */     double y = this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w;
/*      */     
/* 3137 */     double z = this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w;
/*      */     
/* 3139 */     vec.w = this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w;
/*      */     
/* 3141 */     vec.x = x;
/* 3142 */     vec.y = y;
/* 3143 */     vec.z = z;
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
/*      */   public final void transform(Tuple4f vec, Tuple4f vecOut) {
/* 3155 */     float x = (float)(this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w);
/*      */     
/* 3157 */     float y = (float)(this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w);
/*      */     
/* 3159 */     float z = (float)(this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w);
/*      */     
/* 3161 */     vecOut.w = (float)(this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w);
/*      */     
/* 3163 */     vecOut.x = x;
/* 3164 */     vecOut.y = y;
/* 3165 */     vecOut.z = z;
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
/*      */   public final void transform(Tuple4f vec) {
/* 3177 */     float x = (float)(this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z + this.m03 * vec.w);
/*      */     
/* 3179 */     float y = (float)(this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z + this.m13 * vec.w);
/*      */     
/* 3181 */     float z = (float)(this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z + this.m23 * vec.w);
/*      */     
/* 3183 */     vec.w = (float)(this.m30 * vec.x + this.m31 * vec.y + this.m32 * vec.z + this.m33 * vec.w);
/*      */     
/* 3185 */     vec.x = x;
/* 3186 */     vec.y = y;
/* 3187 */     vec.z = z;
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
/*      */   public final void transform(Point3d point, Point3d pointOut) {
/* 3201 */     double x = this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03;
/* 3202 */     double y = this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13;
/* 3203 */     pointOut.z = this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23;
/* 3204 */     pointOut.x = x;
/* 3205 */     pointOut.y = y;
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
/*      */   public final void transform(Point3d point) {
/* 3219 */     double x = this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03;
/* 3220 */     double y = this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13;
/* 3221 */     point.z = this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23;
/* 3222 */     point.x = x;
/* 3223 */     point.y = y;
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
/*      */   public final void transform(Point3f point, Point3f pointOut) {
/* 3238 */     float x = (float)(this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03);
/* 3239 */     float y = (float)(this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13);
/* 3240 */     pointOut.z = (float)(this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23);
/* 3241 */     pointOut.x = x;
/* 3242 */     pointOut.y = y;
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
/* 3255 */     float x = (float)(this.m00 * point.x + this.m01 * point.y + this.m02 * point.z + this.m03);
/* 3256 */     float y = (float)(this.m10 * point.x + this.m11 * point.y + this.m12 * point.z + this.m13);
/* 3257 */     point.z = (float)(this.m20 * point.x + this.m21 * point.y + this.m22 * point.z + this.m23);
/* 3258 */     point.x = x;
/* 3259 */     point.y = y;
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
/*      */   public final void transform(Vector3d normal, Vector3d normalOut) {
/* 3272 */     double x = this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z;
/* 3273 */     double y = this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z;
/* 3274 */     normalOut.z = this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z;
/* 3275 */     normalOut.x = x;
/* 3276 */     normalOut.y = y;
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
/*      */   public final void transform(Vector3d normal) {
/* 3289 */     double x = this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z;
/* 3290 */     double y = this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z;
/* 3291 */     normal.z = this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z;
/* 3292 */     normal.x = x;
/* 3293 */     normal.y = y;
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
/* 3306 */     float x = (float)(this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z);
/* 3307 */     float y = (float)(this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z);
/* 3308 */     normalOut.z = (float)(this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z);
/* 3309 */     normalOut.x = x;
/* 3310 */     normalOut.y = y;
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
/* 3323 */     float x = (float)(this.m00 * normal.x + this.m01 * normal.y + this.m02 * normal.z);
/* 3324 */     float y = (float)(this.m10 * normal.x + this.m11 * normal.y + this.m12 * normal.z);
/* 3325 */     normal.z = (float)(this.m20 * normal.x + this.m21 * normal.y + this.m22 * normal.z);
/* 3326 */     normal.x = x;
/* 3327 */     normal.y = y;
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
/*      */   public final void setRotation(Matrix3d m1) {
/* 3341 */     double[] tmp_rot = new double[9];
/* 3342 */     double[] tmp_scale = new double[3];
/*      */     
/* 3344 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3346 */     this.m00 = m1.m00 * tmp_scale[0];
/* 3347 */     this.m01 = m1.m01 * tmp_scale[1];
/* 3348 */     this.m02 = m1.m02 * tmp_scale[2];
/*      */     
/* 3350 */     this.m10 = m1.m10 * tmp_scale[0];
/* 3351 */     this.m11 = m1.m11 * tmp_scale[1];
/* 3352 */     this.m12 = m1.m12 * tmp_scale[2];
/*      */     
/* 3354 */     this.m20 = m1.m20 * tmp_scale[0];
/* 3355 */     this.m21 = m1.m21 * tmp_scale[1];
/* 3356 */     this.m22 = m1.m22 * tmp_scale[2];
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
/*      */   public final void setRotation(Matrix3f m1) {
/* 3374 */     double[] tmp_rot = new double[9];
/* 3375 */     double[] tmp_scale = new double[3];
/* 3376 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3378 */     this.m00 = m1.m00 * tmp_scale[0];
/* 3379 */     this.m01 = m1.m01 * tmp_scale[1];
/* 3380 */     this.m02 = m1.m02 * tmp_scale[2];
/*      */     
/* 3382 */     this.m10 = m1.m10 * tmp_scale[0];
/* 3383 */     this.m11 = m1.m11 * tmp_scale[1];
/* 3384 */     this.m12 = m1.m12 * tmp_scale[2];
/*      */     
/* 3386 */     this.m20 = m1.m20 * tmp_scale[0];
/* 3387 */     this.m21 = m1.m21 * tmp_scale[1];
/* 3388 */     this.m22 = m1.m22 * tmp_scale[2];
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
/* 3402 */     double[] tmp_rot = new double[9];
/* 3403 */     double[] tmp_scale = new double[3];
/* 3404 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3406 */     this.m00 = (1.0D - (2.0F * q1.y * q1.y) - (2.0F * q1.z * q1.z)) * tmp_scale[0];
/* 3407 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z) * tmp_scale[0];
/* 3408 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y) * tmp_scale[0];
/*      */     
/* 3410 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z) * tmp_scale[1];
/* 3411 */     this.m11 = (1.0D - (2.0F * q1.x * q1.x) - (2.0F * q1.z * q1.z)) * tmp_scale[1];
/* 3412 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x) * tmp_scale[1];
/*      */     
/* 3414 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y) * tmp_scale[2];
/* 3415 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x) * tmp_scale[2];
/* 3416 */     this.m22 = (1.0D - (2.0F * q1.x * q1.x) - (2.0F * q1.y * q1.y)) * tmp_scale[2];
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
/*      */   public final void setRotation(Quat4d q1) {
/* 3433 */     double[] tmp_rot = new double[9];
/* 3434 */     double[] tmp_scale = new double[3];
/* 3435 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3437 */     this.m00 = (1.0D - 2.0D * q1.y * q1.y - 2.0D * q1.z * q1.z) * tmp_scale[0];
/* 3438 */     this.m10 = 2.0D * (q1.x * q1.y + q1.w * q1.z) * tmp_scale[0];
/* 3439 */     this.m20 = 2.0D * (q1.x * q1.z - q1.w * q1.y) * tmp_scale[0];
/*      */     
/* 3441 */     this.m01 = 2.0D * (q1.x * q1.y - q1.w * q1.z) * tmp_scale[1];
/* 3442 */     this.m11 = (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.z * q1.z) * tmp_scale[1];
/* 3443 */     this.m21 = 2.0D * (q1.y * q1.z + q1.w * q1.x) * tmp_scale[1];
/*      */     
/* 3445 */     this.m02 = 2.0D * (q1.x * q1.z + q1.w * q1.y) * tmp_scale[2];
/* 3446 */     this.m12 = 2.0D * (q1.y * q1.z - q1.w * q1.x) * tmp_scale[2];
/* 3447 */     this.m22 = (1.0D - 2.0D * q1.x * q1.x - 2.0D * q1.y * q1.y) * tmp_scale[2];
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
/*      */   public final void setRotation(AxisAngle4d a1) {
/* 3463 */     double[] tmp_rot = new double[9];
/* 3464 */     double[] tmp_scale = new double[3];
/*      */     
/* 3466 */     getScaleRotate(tmp_scale, tmp_rot);
/*      */     
/* 3468 */     double mag = 1.0D / Math.sqrt(a1.x * a1.x + a1.y * a1.y + a1.z * a1.z);
/* 3469 */     double ax = a1.x * mag;
/* 3470 */     double ay = a1.y * mag;
/* 3471 */     double az = a1.z * mag;
/*      */     
/* 3473 */     double sinTheta = Math.sin(a1.angle);
/* 3474 */     double cosTheta = Math.cos(a1.angle);
/* 3475 */     double t = 1.0D - cosTheta;
/*      */     
/* 3477 */     double xz = a1.x * a1.z;
/* 3478 */     double xy = a1.x * a1.y;
/* 3479 */     double yz = a1.y * a1.z;
/*      */     
/* 3481 */     this.m00 = (t * ax * ax + cosTheta) * tmp_scale[0];
/* 3482 */     this.m01 = (t * xy - sinTheta * az) * tmp_scale[1];
/* 3483 */     this.m02 = (t * xz + sinTheta * ay) * tmp_scale[2];
/*      */     
/* 3485 */     this.m10 = (t * xy + sinTheta * az) * tmp_scale[0];
/* 3486 */     this.m11 = (t * ay * ay + cosTheta) * tmp_scale[1];
/* 3487 */     this.m12 = (t * yz - sinTheta * ax) * tmp_scale[2];
/*      */     
/* 3489 */     this.m20 = (t * xz - sinTheta * ay) * tmp_scale[0];
/* 3490 */     this.m21 = (t * yz + sinTheta * ax) * tmp_scale[1];
/* 3491 */     this.m22 = (t * az * az + cosTheta) * tmp_scale[2];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setZero() {
/* 3500 */     this.m00 = 0.0D;
/* 3501 */     this.m01 = 0.0D;
/* 3502 */     this.m02 = 0.0D;
/* 3503 */     this.m03 = 0.0D;
/* 3504 */     this.m10 = 0.0D;
/* 3505 */     this.m11 = 0.0D;
/* 3506 */     this.m12 = 0.0D;
/* 3507 */     this.m13 = 0.0D;
/* 3508 */     this.m20 = 0.0D;
/* 3509 */     this.m21 = 0.0D;
/* 3510 */     this.m22 = 0.0D;
/* 3511 */     this.m23 = 0.0D;
/* 3512 */     this.m30 = 0.0D;
/* 3513 */     this.m31 = 0.0D;
/* 3514 */     this.m32 = 0.0D;
/* 3515 */     this.m33 = 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate() {
/* 3523 */     this.m00 = -this.m00;
/* 3524 */     this.m01 = -this.m01;
/* 3525 */     this.m02 = -this.m02;
/* 3526 */     this.m03 = -this.m03;
/* 3527 */     this.m10 = -this.m10;
/* 3528 */     this.m11 = -this.m11;
/* 3529 */     this.m12 = -this.m12;
/* 3530 */     this.m13 = -this.m13;
/* 3531 */     this.m20 = -this.m20;
/* 3532 */     this.m21 = -this.m21;
/* 3533 */     this.m22 = -this.m22;
/* 3534 */     this.m23 = -this.m23;
/* 3535 */     this.m30 = -this.m30;
/* 3536 */     this.m31 = -this.m31;
/* 3537 */     this.m32 = -this.m32;
/* 3538 */     this.m33 = -this.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate(Matrix4d m1) {
/* 3548 */     this.m00 = -m1.m00;
/* 3549 */     this.m01 = -m1.m01;
/* 3550 */     this.m02 = -m1.m02;
/* 3551 */     this.m03 = -m1.m03;
/* 3552 */     this.m10 = -m1.m10;
/* 3553 */     this.m11 = -m1.m11;
/* 3554 */     this.m12 = -m1.m12;
/* 3555 */     this.m13 = -m1.m13;
/* 3556 */     this.m20 = -m1.m20;
/* 3557 */     this.m21 = -m1.m21;
/* 3558 */     this.m22 = -m1.m22;
/* 3559 */     this.m23 = -m1.m23;
/* 3560 */     this.m30 = -m1.m30;
/* 3561 */     this.m31 = -m1.m31;
/* 3562 */     this.m32 = -m1.m32;
/* 3563 */     this.m33 = -m1.m33;
/*      */   }
/*      */   private final void getScaleRotate(double[] scales, double[] rots) {
/* 3566 */     double[] tmp = new double[9];
/* 3567 */     tmp[0] = this.m00;
/* 3568 */     tmp[1] = this.m01;
/* 3569 */     tmp[2] = this.m02;
/*      */     
/* 3571 */     tmp[3] = this.m10;
/* 3572 */     tmp[4] = this.m11;
/* 3573 */     tmp[5] = this.m12;
/*      */     
/* 3575 */     tmp[6] = this.m20;
/* 3576 */     tmp[7] = this.m21;
/* 3577 */     tmp[8] = this.m22;
/*      */     
/* 3579 */     Matrix3d.compute_svd(tmp, scales, rots);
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
/* 3593 */     Matrix4d m1 = null;
/*      */     try {
/* 3595 */       m1 = (Matrix4d)super.clone();
/* 3596 */     } catch (CloneNotSupportedException e) {
/*      */       
/* 3598 */       throw new InternalError();
/*      */     } 
/*      */     
/* 3601 */     return m1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM00() {
/* 3612 */     return this.m00;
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
/*      */   public final void setM00(double m00) {
/* 3624 */     this.m00 = m00;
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
/* 3635 */     return this.m01;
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
/* 3646 */     this.m01 = m01;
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
/* 3657 */     return this.m02;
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
/* 3668 */     this.m02 = m02;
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
/* 3679 */     return this.m10;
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
/* 3690 */     this.m10 = m10;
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
/* 3701 */     return this.m11;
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
/* 3712 */     this.m11 = m11;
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
/* 3723 */     return this.m12;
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
/*      */   public final void setM12(double m12) {
/* 3735 */     this.m12 = m12;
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
/* 3746 */     return this.m20;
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
/* 3757 */     this.m20 = m20;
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
/* 3768 */     return this.m21;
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
/* 3779 */     this.m21 = m21;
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
/* 3790 */     return this.m22;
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
/* 3801 */     this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM03() {
/* 3812 */     return this.m03;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM03(double m03) {
/* 3823 */     this.m03 = m03;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM13() {
/* 3834 */     return this.m13;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM13(double m13) {
/* 3845 */     this.m13 = m13;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM23() {
/* 3856 */     return this.m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM23(double m23) {
/* 3867 */     this.m23 = m23;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM30() {
/* 3878 */     return this.m30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM30(double m30) {
/* 3889 */     this.m30 = m30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM31() {
/* 3900 */     return this.m31;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM31(double m31) {
/* 3911 */     this.m31 = m31;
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
/*      */   public final double getM32() {
/* 3923 */     return this.m32;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM32(double m32) {
/* 3934 */     this.m32 = m32;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getM33() {
/* 3945 */     return this.m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setM33(double m33) {
/* 3956 */     this.m33 = m33;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\Matrix4d.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */