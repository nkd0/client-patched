/*      */ package com.wurmonline.client.renderer.model.collada.math;
/*      */ 
/*      */ import com.wurmonline.math.FastMath;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.io.Serializable;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class Matrix4f
/*      */   implements Serializable, Cloneable
/*      */ {
/*   46 */   private static final Logger logger = Logger.getLogger(Matrix4f.class.getName()); private static final long serialVersionUID = 1L; public float m00;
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
/*      */   
/*      */   public Matrix4f() {
/*   64 */     loadIdentity();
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
/*      */   public Matrix4f(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float m20, float m21, float m22, float m23, float m30, float m31, float m32, float m33) {
/*   76 */     this.m00 = m00;
/*   77 */     this.m01 = m01;
/*   78 */     this.m02 = m02;
/*   79 */     this.m03 = m03;
/*   80 */     this.m10 = m10;
/*   81 */     this.m11 = m11;
/*   82 */     this.m12 = m12;
/*   83 */     this.m13 = m13;
/*   84 */     this.m20 = m20;
/*   85 */     this.m21 = m21;
/*   86 */     this.m22 = m22;
/*   87 */     this.m23 = m23;
/*   88 */     this.m30 = m30;
/*   89 */     this.m31 = m31;
/*   90 */     this.m32 = m32;
/*   91 */     this.m33 = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f(float[] array) throws Exception {
/*  102 */     set(array, false);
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
/*      */   public Matrix4f(Matrix4f mat) {
/*  114 */     copy(mat);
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
/*      */   public void copy(Matrix4f matrix) {
/*  126 */     if (null == matrix) {
/*      */       
/*  128 */       loadIdentity();
/*      */     }
/*      */     else {
/*      */       
/*  132 */       this.m00 = matrix.m00;
/*  133 */       this.m01 = matrix.m01;
/*  134 */       this.m02 = matrix.m02;
/*  135 */       this.m03 = matrix.m03;
/*  136 */       this.m10 = matrix.m10;
/*  137 */       this.m11 = matrix.m11;
/*  138 */       this.m12 = matrix.m12;
/*  139 */       this.m13 = matrix.m13;
/*  140 */       this.m20 = matrix.m20;
/*  141 */       this.m21 = matrix.m21;
/*  142 */       this.m22 = matrix.m22;
/*  143 */       this.m23 = matrix.m23;
/*  144 */       this.m30 = matrix.m30;
/*  145 */       this.m31 = matrix.m31;
/*  146 */       this.m32 = matrix.m32;
/*  147 */       this.m33 = matrix.m33;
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
/*      */   public void get(float[] matrix) throws Exception {
/*  159 */     get(matrix, true);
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
/*      */   public void get(float[] matrix, boolean rowMajor) throws Exception {
/*  172 */     if (matrix.length != 16) {
/*  173 */       throw new Exception("Array must be of size 16.");
/*      */     }
/*      */     
/*  176 */     if (rowMajor) {
/*      */       
/*  178 */       matrix[0] = this.m00;
/*  179 */       matrix[1] = this.m01;
/*  180 */       matrix[2] = this.m02;
/*  181 */       matrix[3] = this.m03;
/*  182 */       matrix[4] = this.m10;
/*  183 */       matrix[5] = this.m11;
/*  184 */       matrix[6] = this.m12;
/*  185 */       matrix[7] = this.m13;
/*  186 */       matrix[8] = this.m20;
/*  187 */       matrix[9] = this.m21;
/*  188 */       matrix[10] = this.m22;
/*  189 */       matrix[11] = this.m23;
/*  190 */       matrix[12] = this.m30;
/*  191 */       matrix[13] = this.m31;
/*  192 */       matrix[14] = this.m32;
/*  193 */       matrix[15] = this.m33;
/*      */     }
/*      */     else {
/*      */       
/*  197 */       matrix[0] = this.m00;
/*  198 */       matrix[4] = this.m01;
/*  199 */       matrix[8] = this.m02;
/*  200 */       matrix[12] = this.m03;
/*  201 */       matrix[1] = this.m10;
/*  202 */       matrix[5] = this.m11;
/*  203 */       matrix[9] = this.m12;
/*  204 */       matrix[13] = this.m13;
/*  205 */       matrix[2] = this.m20;
/*  206 */       matrix[6] = this.m21;
/*  207 */       matrix[10] = this.m22;
/*  208 */       matrix[14] = this.m23;
/*  209 */       matrix[3] = this.m30;
/*  210 */       matrix[7] = this.m31;
/*  211 */       matrix[11] = this.m32;
/*  212 */       matrix[15] = this.m33;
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
/*      */   public float get(int i, int j) throws Exception {
/*  228 */     switch (i) {
/*      */       
/*      */       case 0:
/*  231 */         switch (j) {
/*      */           
/*      */           case 0:
/*  234 */             return this.m00;
/*      */           case 1:
/*  236 */             return this.m01;
/*      */           case 2:
/*  238 */             return this.m02;
/*      */           case 3:
/*  240 */             return this.m03;
/*      */         } 
/*  242 */         logger.warning("Invalid matrix index.");
/*  243 */         throw new Exception("Invalid indices into matrix.");
/*      */       
/*      */       case 1:
/*  246 */         switch (j) {
/*      */           
/*      */           case 0:
/*  249 */             return this.m10;
/*      */           case 1:
/*  251 */             return this.m11;
/*      */           case 2:
/*  253 */             return this.m12;
/*      */           case 3:
/*  255 */             return this.m13;
/*      */         } 
/*  257 */         logger.warning("Invalid matrix index.");
/*  258 */         throw new Exception("Invalid indices into matrix.");
/*      */       
/*      */       case 2:
/*  261 */         switch (j) {
/*      */           
/*      */           case 0:
/*  264 */             return this.m20;
/*      */           case 1:
/*  266 */             return this.m21;
/*      */           case 2:
/*  268 */             return this.m22;
/*      */           case 3:
/*  270 */             return this.m23;
/*      */         } 
/*  272 */         logger.warning("Invalid matrix index.");
/*  273 */         throw new Exception("Invalid indices into matrix.");
/*      */       
/*      */       case 3:
/*  276 */         switch (j) {
/*      */           
/*      */           case 0:
/*  279 */             return this.m30;
/*      */           case 1:
/*  281 */             return this.m31;
/*      */           case 2:
/*  283 */             return this.m32;
/*      */           case 3:
/*  285 */             return this.m33;
/*      */         } 
/*  287 */         logger.warning("Invalid matrix index.");
/*  288 */         throw new Exception("Invalid indices into matrix.");
/*      */     } 
/*      */     
/*  291 */     logger.warning("Invalid matrix index.");
/*  292 */     throw new Exception("Invalid indices into matrix.");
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
/*      */   public float[] getColumn(int i) throws Exception {
/*  306 */     return getColumn(i, null);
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
/*      */   public float[] getColumn(int i, float[] store) throws Exception {
/*  320 */     if (store == null)
/*  321 */       store = new float[4]; 
/*  322 */     switch (i) {
/*      */       
/*      */       case 0:
/*  325 */         store[0] = this.m00;
/*  326 */         store[1] = this.m10;
/*  327 */         store[2] = this.m20;
/*  328 */         store[3] = this.m30;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  352 */         return store;case 1: store[0] = this.m01; store[1] = this.m11; store[2] = this.m21; store[3] = this.m31; return store;case 2: store[0] = this.m02; store[1] = this.m12; store[2] = this.m22; store[3] = this.m32; return store;case 3: store[0] = this.m03; store[1] = this.m13; store[2] = this.m23; store[3] = this.m33; return store;
/*      */     } 
/*      */     logger.warning("Invalid column index.");
/*      */     throw new Exception("Invalid column index. " + i);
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
/*      */   public void setColumn(int i, float[] column) throws Exception {
/*  367 */     if (column == null) {
/*      */       
/*  369 */       logger.warning("Column is null. Ignoring.");
/*      */       return;
/*      */     } 
/*  372 */     switch (i) {
/*      */       
/*      */       case 0:
/*  375 */         this.m00 = column[0];
/*  376 */         this.m10 = column[1];
/*  377 */         this.m20 = column[2];
/*  378 */         this.m30 = column[3];
/*      */         return;
/*      */       case 1:
/*  381 */         this.m01 = column[0];
/*  382 */         this.m11 = column[1];
/*  383 */         this.m21 = column[2];
/*  384 */         this.m31 = column[3];
/*      */         return;
/*      */       case 2:
/*  387 */         this.m02 = column[0];
/*  388 */         this.m12 = column[1];
/*  389 */         this.m22 = column[2];
/*  390 */         this.m32 = column[3];
/*      */         return;
/*      */       case 3:
/*  393 */         this.m03 = column[0];
/*  394 */         this.m13 = column[1];
/*  395 */         this.m23 = column[2];
/*  396 */         this.m33 = column[3];
/*      */         return;
/*      */     } 
/*  399 */     logger.warning("Invalid column index.");
/*  400 */     throw new Exception("Invalid column index. " + i);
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
/*      */   public void set(int i, int j, float value) throws Exception {
/*  417 */     switch (i) {
/*      */       
/*      */       case 0:
/*  420 */         switch (j) {
/*      */           
/*      */           case 0:
/*  423 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  426 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  429 */             this.m02 = value;
/*      */             return;
/*      */           case 3:
/*  432 */             this.m03 = value;
/*      */             return;
/*      */         } 
/*      */         break;
/*      */       case 1:
/*  437 */         switch (j) {
/*      */           
/*      */           case 0:
/*  440 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  443 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  446 */             this.m12 = value;
/*      */             return;
/*      */           case 3:
/*  449 */             this.m13 = value;
/*      */             return;
/*      */         } 
/*      */         break;
/*      */       case 2:
/*  454 */         switch (j) {
/*      */           
/*      */           case 0:
/*  457 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  460 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  463 */             this.m22 = value;
/*      */             return;
/*      */           case 3:
/*  466 */             this.m23 = value;
/*      */             return;
/*      */         } 
/*      */         break;
/*      */       case 3:
/*  471 */         switch (j) {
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
/*      */         
/*      */         break;
/*      */     } 
/*  489 */     logger.warning("Invalid matrix index.");
/*  490 */     throw new Exception("Invalid indices into matrix.");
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
/*      */   public void set(float[][] matrix) throws Exception {
/*  503 */     if (matrix.length != 4 || (matrix[0]).length != 4)
/*      */     {
/*  505 */       throw new Exception("Array must be of size 16.");
/*      */     }
/*      */ 
/*      */     
/*  509 */     this.m00 = matrix[0][0];
/*  510 */     this.m01 = matrix[0][1];
/*  511 */     this.m02 = matrix[0][2];
/*  512 */     this.m03 = matrix[0][3];
/*  513 */     this.m10 = matrix[1][0];
/*  514 */     this.m11 = matrix[1][1];
/*  515 */     this.m12 = matrix[1][2];
/*  516 */     this.m13 = matrix[1][3];
/*  517 */     this.m20 = matrix[2][0];
/*  518 */     this.m21 = matrix[2][1];
/*  519 */     this.m22 = matrix[2][2];
/*  520 */     this.m23 = matrix[2][3];
/*  521 */     this.m30 = matrix[3][0];
/*  522 */     this.m31 = matrix[3][1];
/*  523 */     this.m32 = matrix[3][2];
/*  524 */     this.m33 = matrix[3][3];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f set(Matrix4f matrix) {
/*  535 */     this.m00 = matrix.m00;
/*  536 */     this.m01 = matrix.m01;
/*  537 */     this.m02 = matrix.m02;
/*  538 */     this.m03 = matrix.m03;
/*  539 */     this.m10 = matrix.m10;
/*  540 */     this.m11 = matrix.m11;
/*  541 */     this.m12 = matrix.m12;
/*  542 */     this.m13 = matrix.m13;
/*  543 */     this.m20 = matrix.m20;
/*  544 */     this.m21 = matrix.m21;
/*  545 */     this.m22 = matrix.m22;
/*  546 */     this.m23 = matrix.m23;
/*  547 */     this.m30 = matrix.m30;
/*  548 */     this.m31 = matrix.m31;
/*  549 */     this.m32 = matrix.m32;
/*  550 */     this.m33 = matrix.m33;
/*  551 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void set(float[] matrix) throws Exception {
/*  562 */     set(matrix, true);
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
/*      */   public void set(float[] matrix, boolean rowMajor) throws Exception {
/*  575 */     if (matrix.length != 16) {
/*  576 */       throw new Exception("Array must be of size 16.");
/*      */     }
/*      */     
/*  579 */     if (rowMajor) {
/*      */       
/*  581 */       this.m00 = matrix[0];
/*  582 */       this.m01 = matrix[1];
/*  583 */       this.m02 = matrix[2];
/*  584 */       this.m03 = matrix[3];
/*  585 */       this.m10 = matrix[4];
/*  586 */       this.m11 = matrix[5];
/*  587 */       this.m12 = matrix[6];
/*  588 */       this.m13 = matrix[7];
/*  589 */       this.m20 = matrix[8];
/*  590 */       this.m21 = matrix[9];
/*  591 */       this.m22 = matrix[10];
/*  592 */       this.m23 = matrix[11];
/*  593 */       this.m30 = matrix[12];
/*  594 */       this.m31 = matrix[13];
/*  595 */       this.m32 = matrix[14];
/*  596 */       this.m33 = matrix[15];
/*      */     }
/*      */     else {
/*      */       
/*  600 */       this.m00 = matrix[0];
/*  601 */       this.m01 = matrix[4];
/*  602 */       this.m02 = matrix[8];
/*  603 */       this.m03 = matrix[12];
/*  604 */       this.m10 = matrix[1];
/*  605 */       this.m11 = matrix[5];
/*  606 */       this.m12 = matrix[9];
/*  607 */       this.m13 = matrix[13];
/*  608 */       this.m20 = matrix[2];
/*  609 */       this.m21 = matrix[6];
/*  610 */       this.m22 = matrix[10];
/*  611 */       this.m23 = matrix[14];
/*  612 */       this.m30 = matrix[3];
/*  613 */       this.m31 = matrix[7];
/*  614 */       this.m32 = matrix[11];
/*  615 */       this.m33 = matrix[15];
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f transpose() throws Exception {
/*  621 */     float[] tmp = new float[16];
/*  622 */     get(tmp, true);
/*  623 */     Matrix4f mat = new Matrix4f(tmp);
/*  624 */     return mat;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f transposeLocal() {
/*  634 */     float tmp = this.m01;
/*  635 */     this.m01 = this.m10;
/*  636 */     this.m10 = tmp;
/*      */     
/*  638 */     tmp = this.m02;
/*  639 */     this.m02 = this.m20;
/*  640 */     this.m20 = tmp;
/*      */     
/*  642 */     tmp = this.m03;
/*  643 */     this.m03 = this.m30;
/*  644 */     this.m30 = tmp;
/*      */     
/*  646 */     tmp = this.m12;
/*  647 */     this.m12 = this.m21;
/*  648 */     this.m21 = tmp;
/*      */     
/*  650 */     tmp = this.m13;
/*  651 */     this.m13 = this.m31;
/*  652 */     this.m31 = tmp;
/*      */     
/*  654 */     tmp = this.m23;
/*  655 */     this.m23 = this.m32;
/*  656 */     this.m32 = tmp;
/*      */     
/*  658 */     return this;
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
/*      */   public FloatBuffer fillFloatBuffer(FloatBuffer fb) {
/*  670 */     return fillFloatBuffer(fb, false);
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
/*      */   public FloatBuffer fillFloatBuffer(FloatBuffer fb, boolean columnMajor) {
/*  684 */     if (columnMajor) {
/*      */       
/*  686 */       fb.put(this.m00).put(this.m10).put(this.m20).put(this.m30);
/*  687 */       fb.put(this.m01).put(this.m11).put(this.m21).put(this.m31);
/*  688 */       fb.put(this.m02).put(this.m12).put(this.m22).put(this.m32);
/*  689 */       fb.put(this.m03).put(this.m13).put(this.m23).put(this.m33);
/*      */     }
/*      */     else {
/*      */       
/*  693 */       fb.put(this.m00).put(this.m01).put(this.m02).put(this.m03);
/*  694 */       fb.put(this.m10).put(this.m11).put(this.m12).put(this.m13);
/*  695 */       fb.put(this.m20).put(this.m21).put(this.m22).put(this.m23);
/*  696 */       fb.put(this.m30).put(this.m31).put(this.m32).put(this.m33);
/*      */     } 
/*  698 */     return fb;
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
/*      */   public Matrix4f readFloatBuffer(FloatBuffer fb) {
/*  710 */     return readFloatBuffer(fb, false);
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
/*      */   public Matrix4f readFloatBuffer(FloatBuffer fb, boolean columnMajor) {
/*  725 */     if (columnMajor) {
/*      */       
/*  727 */       this.m00 = fb.get();
/*  728 */       this.m10 = fb.get();
/*  729 */       this.m20 = fb.get();
/*  730 */       this.m30 = fb.get();
/*  731 */       this.m01 = fb.get();
/*  732 */       this.m11 = fb.get();
/*  733 */       this.m21 = fb.get();
/*  734 */       this.m31 = fb.get();
/*  735 */       this.m02 = fb.get();
/*  736 */       this.m12 = fb.get();
/*  737 */       this.m22 = fb.get();
/*  738 */       this.m32 = fb.get();
/*  739 */       this.m03 = fb.get();
/*  740 */       this.m13 = fb.get();
/*  741 */       this.m23 = fb.get();
/*  742 */       this.m33 = fb.get();
/*      */     }
/*      */     else {
/*      */       
/*  746 */       this.m00 = fb.get();
/*  747 */       this.m01 = fb.get();
/*  748 */       this.m02 = fb.get();
/*  749 */       this.m03 = fb.get();
/*  750 */       this.m10 = fb.get();
/*  751 */       this.m11 = fb.get();
/*  752 */       this.m12 = fb.get();
/*  753 */       this.m13 = fb.get();
/*  754 */       this.m20 = fb.get();
/*  755 */       this.m21 = fb.get();
/*  756 */       this.m22 = fb.get();
/*  757 */       this.m23 = fb.get();
/*  758 */       this.m30 = fb.get();
/*  759 */       this.m31 = fb.get();
/*  760 */       this.m32 = fb.get();
/*  761 */       this.m33 = fb.get();
/*      */     } 
/*  763 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadIdentity() {
/*  772 */     setIdentity();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setIdentity() {
/*  781 */     this.m01 = this.m02 = this.m03 = this.m10 = this.m12 = this.m13 = this.m20 = this.m21 = this.m23 = this.m30 = this.m31 = this.m32 = 0.0F;
/*      */     
/*  783 */     this.m00 = this.m11 = this.m22 = this.m33 = 1.0F;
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
/*      */   public void fromAngleAxis(float angle, Vector3f axis) {
/*  797 */     Vector3f normAxis = axis.normalize();
/*  798 */     fromAngleNormalAxis(angle, normAxis);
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
/*      */   public void fromAngleNormalAxis(float angle, Vector3f axis) {
/*  811 */     zero();
/*  812 */     this.m33 = 1.0F;
/*      */     
/*  814 */     float fCos = FastMath.cos(angle);
/*  815 */     float fSin = FastMath.sin(angle);
/*  816 */     float fOneMinusCos = 1.0F - fCos;
/*  817 */     float fX2 = axis.x * axis.x;
/*  818 */     float fY2 = axis.y * axis.y;
/*  819 */     float fZ2 = axis.z * axis.z;
/*  820 */     float fXYM = axis.x * axis.y * fOneMinusCos;
/*  821 */     float fXZM = axis.x * axis.z * fOneMinusCos;
/*  822 */     float fYZM = axis.y * axis.z * fOneMinusCos;
/*  823 */     float fXSin = axis.x * fSin;
/*  824 */     float fYSin = axis.y * fSin;
/*  825 */     float fZSin = axis.z * fSin;
/*      */     
/*  827 */     this.m00 = fX2 * fOneMinusCos + fCos;
/*  828 */     this.m01 = fXYM - fZSin;
/*  829 */     this.m02 = fXZM + fYSin;
/*  830 */     this.m10 = fXYM + fZSin;
/*  831 */     this.m11 = fY2 * fOneMinusCos + fCos;
/*  832 */     this.m12 = fYZM - fXSin;
/*  833 */     this.m20 = fXZM - fYSin;
/*  834 */     this.m21 = fYZM + fXSin;
/*  835 */     this.m22 = fZ2 * fOneMinusCos + fCos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void multLocal(float scalar) {
/*  846 */     this.m00 *= scalar;
/*  847 */     this.m01 *= scalar;
/*  848 */     this.m02 *= scalar;
/*  849 */     this.m03 *= scalar;
/*  850 */     this.m10 *= scalar;
/*  851 */     this.m11 *= scalar;
/*  852 */     this.m12 *= scalar;
/*  853 */     this.m13 *= scalar;
/*  854 */     this.m20 *= scalar;
/*  855 */     this.m21 *= scalar;
/*  856 */     this.m22 *= scalar;
/*  857 */     this.m23 *= scalar;
/*  858 */     this.m30 *= scalar;
/*  859 */     this.m31 *= scalar;
/*  860 */     this.m32 *= scalar;
/*  861 */     this.m33 *= scalar;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f mult(float scalar) {
/*  866 */     Matrix4f out = new Matrix4f();
/*  867 */     out.set(this);
/*  868 */     out.multLocal(scalar);
/*  869 */     return out;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f mult(float scalar, Matrix4f store) {
/*  874 */     store.set(this);
/*  875 */     store.multLocal(scalar);
/*  876 */     return store;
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
/*      */   public Matrix4f mult(Matrix4f in2) {
/*  889 */     return mult(in2, (Matrix4f)null);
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
/*      */   public Matrix4f mult(Matrix4f in2, Matrix4f store) {
/*  904 */     if (store == null) {
/*  905 */       store = new Matrix4f();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  912 */     float temp00 = this.m00 * in2.m00 + this.m01 * in2.m10 + this.m02 * in2.m20 + this.m03 * in2.m30;
/*      */ 
/*      */ 
/*      */     
/*  916 */     float temp01 = this.m00 * in2.m01 + this.m01 * in2.m11 + this.m02 * in2.m21 + this.m03 * in2.m31;
/*      */ 
/*      */ 
/*      */     
/*  920 */     float temp02 = this.m00 * in2.m02 + this.m01 * in2.m12 + this.m02 * in2.m22 + this.m03 * in2.m32;
/*      */ 
/*      */ 
/*      */     
/*  924 */     float temp03 = this.m00 * in2.m03 + this.m01 * in2.m13 + this.m02 * in2.m23 + this.m03 * in2.m33;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  929 */     float temp10 = this.m10 * in2.m00 + this.m11 * in2.m10 + this.m12 * in2.m20 + this.m13 * in2.m30;
/*      */ 
/*      */ 
/*      */     
/*  933 */     float temp11 = this.m10 * in2.m01 + this.m11 * in2.m11 + this.m12 * in2.m21 + this.m13 * in2.m31;
/*      */ 
/*      */ 
/*      */     
/*  937 */     float temp12 = this.m10 * in2.m02 + this.m11 * in2.m12 + this.m12 * in2.m22 + this.m13 * in2.m32;
/*      */ 
/*      */ 
/*      */     
/*  941 */     float temp13 = this.m10 * in2.m03 + this.m11 * in2.m13 + this.m12 * in2.m23 + this.m13 * in2.m33;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  946 */     float temp20 = this.m20 * in2.m00 + this.m21 * in2.m10 + this.m22 * in2.m20 + this.m23 * in2.m30;
/*      */ 
/*      */ 
/*      */     
/*  950 */     float temp21 = this.m20 * in2.m01 + this.m21 * in2.m11 + this.m22 * in2.m21 + this.m23 * in2.m31;
/*      */ 
/*      */ 
/*      */     
/*  954 */     float temp22 = this.m20 * in2.m02 + this.m21 * in2.m12 + this.m22 * in2.m22 + this.m23 * in2.m32;
/*      */ 
/*      */ 
/*      */     
/*  958 */     float temp23 = this.m20 * in2.m03 + this.m21 * in2.m13 + this.m22 * in2.m23 + this.m23 * in2.m33;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  963 */     float temp30 = this.m30 * in2.m00 + this.m31 * in2.m10 + this.m32 * in2.m20 + this.m33 * in2.m30;
/*      */ 
/*      */ 
/*      */     
/*  967 */     float temp31 = this.m30 * in2.m01 + this.m31 * in2.m11 + this.m32 * in2.m21 + this.m33 * in2.m31;
/*      */ 
/*      */ 
/*      */     
/*  971 */     float temp32 = this.m30 * in2.m02 + this.m31 * in2.m12 + this.m32 * in2.m22 + this.m33 * in2.m32;
/*      */ 
/*      */ 
/*      */     
/*  975 */     float temp33 = this.m30 * in2.m03 + this.m31 * in2.m13 + this.m32 * in2.m23 + this.m33 * in2.m33;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  980 */     store.m00 = temp00;
/*  981 */     store.m01 = temp01;
/*  982 */     store.m02 = temp02;
/*  983 */     store.m03 = temp03;
/*  984 */     store.m10 = temp10;
/*  985 */     store.m11 = temp11;
/*  986 */     store.m12 = temp12;
/*  987 */     store.m13 = temp13;
/*  988 */     store.m20 = temp20;
/*  989 */     store.m21 = temp21;
/*  990 */     store.m22 = temp22;
/*  991 */     store.m23 = temp23;
/*  992 */     store.m30 = temp30;
/*  993 */     store.m31 = temp31;
/*  994 */     store.m32 = temp32;
/*  995 */     store.m33 = temp33;
/*      */     
/*  997 */     return store;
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
/*      */   public Matrix4f multLocal(Matrix4f in2) {
/* 1011 */     return mult(in2, this);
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
/*      */   public Vector3f mult(Vector3f vec) {
/* 1023 */     return mult(vec, (Vector3f)null);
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
/*      */   public Vector3f mult(Vector3f vec, Vector3f store) {
/* 1037 */     if (store == null) {
/* 1038 */       store = new Vector3f();
/*      */     }
/* 1040 */     float vx = vec.x, vy = vec.y, vz = vec.z;
/* 1041 */     store.x = this.m00 * vx + this.m01 * vy + this.m02 * vz + this.m03;
/* 1042 */     store.y = this.m10 * vx + this.m11 * vy + this.m12 * vz + this.m13;
/* 1043 */     store.z = this.m20 * vx + this.m21 * vy + this.m22 * vz + this.m23;
/*      */     
/* 1045 */     return store;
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
/*      */   public Vector3f multAcross(Vector3f vec, Vector3f store) {
/* 1059 */     if (null == vec) {
/*      */       
/* 1061 */       logger.info("Source vector is null, null result returned.");
/* 1062 */       return null;
/*      */     } 
/* 1064 */     if (store == null) {
/* 1065 */       store = new Vector3f();
/*      */     }
/* 1067 */     float vx = vec.x, vy = vec.y, vz = vec.z;
/* 1068 */     store.x = this.m00 * vx + this.m10 * vy + this.m20 * vz + this.m30 * 1.0F;
/* 1069 */     store.y = this.m01 * vx + this.m11 * vy + this.m21 * vz + this.m31 * 1.0F;
/* 1070 */     store.z = this.m02 * vx + this.m12 * vy + this.m22 * vz + this.m32 * 1.0F;
/*      */     
/* 1072 */     return store;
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
/*      */   public Quaternion mult(Quaternion vec, Quaternion store) {
/* 1087 */     if (null == vec) {
/*      */       
/* 1089 */       logger.warning("Source vector is null, null result returned.");
/* 1090 */       return null;
/*      */     } 
/* 1092 */     if (store == null) {
/* 1093 */       store = new Quaternion();
/*      */     }
/* 1095 */     float x = this.m00 * vec.x + this.m10 * vec.y + this.m20 * vec.z + this.m30 * vec.w;
/* 1096 */     float y = this.m01 * vec.x + this.m11 * vec.y + this.m21 * vec.z + this.m31 * vec.w;
/* 1097 */     float z = this.m02 * vec.x + this.m12 * vec.y + this.m22 * vec.z + this.m32 * vec.w;
/* 1098 */     float w = this.m03 * vec.x + this.m13 * vec.y + this.m23 * vec.z + this.m33 * vec.w;
/* 1099 */     store.x = x;
/* 1100 */     store.y = y;
/* 1101 */     store.z = z;
/* 1102 */     store.w = w;
/*      */     
/* 1104 */     return store;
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
/*      */   public float[] mult(float[] vec4f) {
/* 1117 */     if (null == vec4f || vec4f.length != 4) {
/*      */       
/* 1119 */       logger.warning("invalid array given, must be nonnull and length 4");
/* 1120 */       return null;
/*      */     } 
/*      */     
/* 1123 */     float x = vec4f[0], y = vec4f[1], z = vec4f[2], w = vec4f[3];
/*      */     
/* 1125 */     vec4f[0] = this.m00 * x + this.m01 * y + this.m02 * z + this.m03 * w;
/* 1126 */     vec4f[1] = this.m10 * x + this.m11 * y + this.m12 * z + this.m13 * w;
/* 1127 */     vec4f[2] = this.m20 * x + this.m21 * y + this.m22 * z + this.m23 * w;
/* 1128 */     vec4f[3] = this.m30 * x + this.m31 * y + this.m32 * z + this.m33 * w;
/*      */     
/* 1130 */     return vec4f;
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
/*      */   public float[] multAcross(float[] vec4f) {
/* 1143 */     if (null == vec4f || vec4f.length != 4) {
/*      */       
/* 1145 */       logger.warning("invalid array given, must be nonnull and length 4");
/* 1146 */       return null;
/*      */     } 
/*      */     
/* 1149 */     float x = vec4f[0], y = vec4f[1], z = vec4f[2], w = vec4f[3];
/*      */     
/* 1151 */     vec4f[0] = this.m00 * x + this.m10 * y + this.m20 * z + this.m30 * w;
/* 1152 */     vec4f[1] = this.m01 * x + this.m11 * y + this.m21 * z + this.m31 * w;
/* 1153 */     vec4f[2] = this.m02 * x + this.m12 * y + this.m22 * z + this.m32 * w;
/* 1154 */     vec4f[3] = this.m03 * x + this.m13 * y + this.m23 * z + this.m33 * w;
/*      */     
/* 1156 */     return vec4f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f invert() {
/* 1166 */     return invert(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f invert(Matrix4f store) {
/* 1176 */     if (store == null) {
/* 1177 */       store = new Matrix4f();
/*      */     }
/* 1179 */     float fA0 = this.m00 * this.m11 - this.m01 * this.m10;
/* 1180 */     float fA1 = this.m00 * this.m12 - this.m02 * this.m10;
/* 1181 */     float fA2 = this.m00 * this.m13 - this.m03 * this.m10;
/* 1182 */     float fA3 = this.m01 * this.m12 - this.m02 * this.m11;
/* 1183 */     float fA4 = this.m01 * this.m13 - this.m03 * this.m11;
/* 1184 */     float fA5 = this.m02 * this.m13 - this.m03 * this.m12;
/* 1185 */     float fB0 = this.m20 * this.m31 - this.m21 * this.m30;
/* 1186 */     float fB1 = this.m20 * this.m32 - this.m22 * this.m30;
/* 1187 */     float fB2 = this.m20 * this.m33 - this.m23 * this.m30;
/* 1188 */     float fB3 = this.m21 * this.m32 - this.m22 * this.m31;
/* 1189 */     float fB4 = this.m21 * this.m33 - this.m23 * this.m31;
/* 1190 */     float fB5 = this.m22 * this.m33 - this.m23 * this.m32;
/* 1191 */     float fDet = fA0 * fB5 - fA1 * fB4 + fA2 * fB3 + fA3 * fB2 - fA4 * fB1 + fA5 * fB0;
/*      */     
/* 1193 */     if (FastMath.abs(fDet) <= 0.0F) {
/* 1194 */       return store.zero();
/*      */     }
/* 1196 */     store.m00 = this.m11 * fB5 - this.m12 * fB4 + this.m13 * fB3;
/* 1197 */     store.m10 = -this.m10 * fB5 + this.m12 * fB2 - this.m13 * fB1;
/* 1198 */     store.m20 = this.m10 * fB4 - this.m11 * fB2 + this.m13 * fB0;
/* 1199 */     store.m30 = -this.m10 * fB3 + this.m11 * fB1 - this.m12 * fB0;
/* 1200 */     store.m01 = -this.m01 * fB5 + this.m02 * fB4 - this.m03 * fB3;
/* 1201 */     store.m11 = this.m00 * fB5 - this.m02 * fB2 + this.m03 * fB1;
/* 1202 */     store.m21 = -this.m00 * fB4 + this.m01 * fB2 - this.m03 * fB0;
/* 1203 */     store.m31 = this.m00 * fB3 - this.m01 * fB1 + this.m02 * fB0;
/* 1204 */     store.m02 = this.m31 * fA5 - this.m32 * fA4 + this.m33 * fA3;
/* 1205 */     store.m12 = -this.m30 * fA5 + this.m32 * fA2 - this.m33 * fA1;
/* 1206 */     store.m22 = this.m30 * fA4 - this.m31 * fA2 + this.m33 * fA0;
/* 1207 */     store.m32 = -this.m30 * fA3 + this.m31 * fA1 - this.m32 * fA0;
/* 1208 */     store.m03 = -this.m21 * fA5 + this.m22 * fA4 - this.m23 * fA3;
/* 1209 */     store.m13 = this.m20 * fA5 - this.m22 * fA2 + this.m23 * fA1;
/* 1210 */     store.m23 = -this.m20 * fA4 + this.m21 * fA2 - this.m23 * fA0;
/* 1211 */     store.m33 = this.m20 * fA3 - this.m21 * fA1 + this.m22 * fA0;
/*      */     
/* 1213 */     float fInvDet = 1.0F / fDet;
/* 1214 */     store.multLocal(fInvDet);
/*      */     
/* 1216 */     return store;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f invertLocal() {
/* 1227 */     float fA0 = this.m00 * this.m11 - this.m01 * this.m10;
/* 1228 */     float fA1 = this.m00 * this.m12 - this.m02 * this.m10;
/* 1229 */     float fA2 = this.m00 * this.m13 - this.m03 * this.m10;
/* 1230 */     float fA3 = this.m01 * this.m12 - this.m02 * this.m11;
/* 1231 */     float fA4 = this.m01 * this.m13 - this.m03 * this.m11;
/* 1232 */     float fA5 = this.m02 * this.m13 - this.m03 * this.m12;
/* 1233 */     float fB0 = this.m20 * this.m31 - this.m21 * this.m30;
/* 1234 */     float fB1 = this.m20 * this.m32 - this.m22 * this.m30;
/* 1235 */     float fB2 = this.m20 * this.m33 - this.m23 * this.m30;
/* 1236 */     float fB3 = this.m21 * this.m32 - this.m22 * this.m31;
/* 1237 */     float fB4 = this.m21 * this.m33 - this.m23 * this.m31;
/* 1238 */     float fB5 = this.m22 * this.m33 - this.m23 * this.m32;
/* 1239 */     float fDet = fA0 * fB5 - fA1 * fB4 + fA2 * fB3 + fA3 * fB2 - fA4 * fB1 + fA5 * fB0;
/*      */     
/* 1241 */     if (FastMath.abs(fDet) <= 1.1920929E-7F) {
/* 1242 */       return zero();
/*      */     }
/* 1244 */     float f00 = this.m11 * fB5 - this.m12 * fB4 + this.m13 * fB3;
/* 1245 */     float f10 = -this.m10 * fB5 + this.m12 * fB2 - this.m13 * fB1;
/* 1246 */     float f20 = this.m10 * fB4 - this.m11 * fB2 + this.m13 * fB0;
/* 1247 */     float f30 = -this.m10 * fB3 + this.m11 * fB1 - this.m12 * fB0;
/* 1248 */     float f01 = -this.m01 * fB5 + this.m02 * fB4 - this.m03 * fB3;
/* 1249 */     float f11 = this.m00 * fB5 - this.m02 * fB2 + this.m03 * fB1;
/* 1250 */     float f21 = -this.m00 * fB4 + this.m01 * fB2 - this.m03 * fB0;
/* 1251 */     float f31 = this.m00 * fB3 - this.m01 * fB1 + this.m02 * fB0;
/* 1252 */     float f02 = this.m31 * fA5 - this.m32 * fA4 + this.m33 * fA3;
/* 1253 */     float f12 = -this.m30 * fA5 + this.m32 * fA2 - this.m33 * fA1;
/* 1254 */     float f22 = this.m30 * fA4 - this.m31 * fA2 + this.m33 * fA0;
/* 1255 */     float f32 = -this.m30 * fA3 + this.m31 * fA1 - this.m32 * fA0;
/* 1256 */     float f03 = -this.m21 * fA5 + this.m22 * fA4 - this.m23 * fA3;
/* 1257 */     float f13 = this.m20 * fA5 - this.m22 * fA2 + this.m23 * fA1;
/* 1258 */     float f23 = -this.m20 * fA4 + this.m21 * fA2 - this.m23 * fA0;
/* 1259 */     float f33 = this.m20 * fA3 - this.m21 * fA1 + this.m22 * fA0;
/*      */     
/* 1261 */     this.m00 = f00;
/* 1262 */     this.m01 = f01;
/* 1263 */     this.m02 = f02;
/* 1264 */     this.m03 = f03;
/* 1265 */     this.m10 = f10;
/* 1266 */     this.m11 = f11;
/* 1267 */     this.m12 = f12;
/* 1268 */     this.m13 = f13;
/* 1269 */     this.m20 = f20;
/* 1270 */     this.m21 = f21;
/* 1271 */     this.m22 = f22;
/* 1272 */     this.m23 = f23;
/* 1273 */     this.m30 = f30;
/* 1274 */     this.m31 = f31;
/* 1275 */     this.m32 = f32;
/* 1276 */     this.m33 = f33;
/*      */     
/* 1278 */     float fInvDet = 1.0F / fDet;
/* 1279 */     multLocal(fInvDet);
/*      */     
/* 1281 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f adjoint() {
/* 1291 */     return adjoint(null);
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
/*      */   public Matrix4f adjoint(Matrix4f store) {
/* 1303 */     if (store == null) {
/* 1304 */       store = new Matrix4f();
/*      */     }
/* 1306 */     float fA0 = this.m00 * this.m11 - this.m01 * this.m10;
/* 1307 */     float fA1 = this.m00 * this.m12 - this.m02 * this.m10;
/* 1308 */     float fA2 = this.m00 * this.m13 - this.m03 * this.m10;
/* 1309 */     float fA3 = this.m01 * this.m12 - this.m02 * this.m11;
/* 1310 */     float fA4 = this.m01 * this.m13 - this.m03 * this.m11;
/* 1311 */     float fA5 = this.m02 * this.m13 - this.m03 * this.m12;
/* 1312 */     float fB0 = this.m20 * this.m31 - this.m21 * this.m30;
/* 1313 */     float fB1 = this.m20 * this.m32 - this.m22 * this.m30;
/* 1314 */     float fB2 = this.m20 * this.m33 - this.m23 * this.m30;
/* 1315 */     float fB3 = this.m21 * this.m32 - this.m22 * this.m31;
/* 1316 */     float fB4 = this.m21 * this.m33 - this.m23 * this.m31;
/* 1317 */     float fB5 = this.m22 * this.m33 - this.m23 * this.m32;
/*      */     
/* 1319 */     store.m00 = this.m11 * fB5 - this.m12 * fB4 + this.m13 * fB3;
/* 1320 */     store.m10 = -this.m10 * fB5 + this.m12 * fB2 - this.m13 * fB1;
/* 1321 */     store.m20 = this.m10 * fB4 - this.m11 * fB2 + this.m13 * fB0;
/* 1322 */     store.m30 = -this.m10 * fB3 + this.m11 * fB1 - this.m12 * fB0;
/* 1323 */     store.m01 = -this.m01 * fB5 + this.m02 * fB4 - this.m03 * fB3;
/* 1324 */     store.m11 = this.m00 * fB5 - this.m02 * fB2 + this.m03 * fB1;
/* 1325 */     store.m21 = -this.m00 * fB4 + this.m01 * fB2 - this.m03 * fB0;
/* 1326 */     store.m31 = this.m00 * fB3 - this.m01 * fB1 + this.m02 * fB0;
/* 1327 */     store.m02 = this.m31 * fA5 - this.m32 * fA4 + this.m33 * fA3;
/* 1328 */     store.m12 = -this.m30 * fA5 + this.m32 * fA2 - this.m33 * fA1;
/* 1329 */     store.m22 = this.m30 * fA4 - this.m31 * fA2 + this.m33 * fA0;
/* 1330 */     store.m32 = -this.m30 * fA3 + this.m31 * fA1 - this.m32 * fA0;
/* 1331 */     store.m03 = -this.m21 * fA5 + this.m22 * fA4 - this.m23 * fA3;
/* 1332 */     store.m13 = this.m20 * fA5 - this.m22 * fA2 + this.m23 * fA1;
/* 1333 */     store.m23 = -this.m20 * fA4 + this.m21 * fA2 - this.m23 * fA0;
/* 1334 */     store.m33 = this.m20 * fA3 - this.m21 * fA1 + this.m22 * fA0;
/*      */     
/* 1336 */     return store;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float determinant() {
/* 1346 */     float fA0 = this.m00 * this.m11 - this.m01 * this.m10;
/* 1347 */     float fA1 = this.m00 * this.m12 - this.m02 * this.m10;
/* 1348 */     float fA2 = this.m00 * this.m13 - this.m03 * this.m10;
/* 1349 */     float fA3 = this.m01 * this.m12 - this.m02 * this.m11;
/* 1350 */     float fA4 = this.m01 * this.m13 - this.m03 * this.m11;
/* 1351 */     float fA5 = this.m02 * this.m13 - this.m03 * this.m12;
/* 1352 */     float fB0 = this.m20 * this.m31 - this.m21 * this.m30;
/* 1353 */     float fB1 = this.m20 * this.m32 - this.m22 * this.m30;
/* 1354 */     float fB2 = this.m20 * this.m33 - this.m23 * this.m30;
/* 1355 */     float fB3 = this.m21 * this.m32 - this.m22 * this.m31;
/* 1356 */     float fB4 = this.m21 * this.m33 - this.m23 * this.m31;
/* 1357 */     float fB5 = this.m22 * this.m33 - this.m23 * this.m32;
/* 1358 */     float fDet = fA0 * fB5 - fA1 * fB4 + fA2 * fB3 + fA3 * fB2 - fA4 * fB1 + fA5 * fB0;
/* 1359 */     return fDet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f zero() {
/* 1369 */     this.m00 = this.m01 = this.m02 = this.m03 = this.m10 = this.m11 = this.m12 = this.m13 = this.m20 = this.m21 = this.m22 = this.m23 = this.m30 = this.m31 = this.m32 = this.m33 = 0.0F;
/*      */     
/* 1371 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f add(Matrix4f mat) {
/* 1376 */     Matrix4f result = new Matrix4f();
/* 1377 */     this.m00 += mat.m00;
/* 1378 */     this.m01 += mat.m01;
/* 1379 */     this.m02 += mat.m02;
/* 1380 */     this.m03 += mat.m03;
/* 1381 */     this.m10 += mat.m10;
/* 1382 */     this.m11 += mat.m11;
/* 1383 */     this.m12 += mat.m12;
/* 1384 */     this.m13 += mat.m13;
/* 1385 */     this.m20 += mat.m20;
/* 1386 */     this.m21 += mat.m21;
/* 1387 */     this.m22 += mat.m22;
/* 1388 */     this.m23 += mat.m23;
/* 1389 */     this.m30 += mat.m30;
/* 1390 */     this.m31 += mat.m31;
/* 1391 */     this.m32 += mat.m32;
/* 1392 */     this.m33 += mat.m33;
/* 1393 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addLocal(Matrix4f mat) {
/* 1404 */     this.m00 += mat.m00;
/* 1405 */     this.m01 += mat.m01;
/* 1406 */     this.m02 += mat.m02;
/* 1407 */     this.m03 += mat.m03;
/* 1408 */     this.m10 += mat.m10;
/* 1409 */     this.m11 += mat.m11;
/* 1410 */     this.m12 += mat.m12;
/* 1411 */     this.m13 += mat.m13;
/* 1412 */     this.m20 += mat.m20;
/* 1413 */     this.m21 += mat.m21;
/* 1414 */     this.m22 += mat.m22;
/* 1415 */     this.m23 += mat.m23;
/* 1416 */     this.m30 += mat.m30;
/* 1417 */     this.m31 += mat.m31;
/* 1418 */     this.m32 += mat.m32;
/* 1419 */     this.m33 += mat.m33;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vector3f toTranslationVector() {
/* 1424 */     return new Vector3f(this.m03, this.m13, this.m23);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toTranslationVector(Vector3f vector) {
/* 1429 */     vector.set(this.m03, this.m13, this.m23);
/*      */   }
/*      */ 
/*      */   
/*      */   public Quaternion toRotationQuat() {
/* 1434 */     Quaternion quat = new Quaternion();
/* 1435 */     quat.fromRotationMatrix(toRotationMatrix());
/* 1436 */     return quat;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toRotationQuat(Quaternion q) {
/* 1441 */     q.fromRotationMatrix(toRotationMatrix());
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix3f toRotationMatrix() {
/* 1446 */     return new Matrix3f(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toRotationMatrix(Matrix3f mat) {
/* 1451 */     mat.m00 = this.m00;
/* 1452 */     mat.m01 = this.m01;
/* 1453 */     mat.m02 = this.m02;
/* 1454 */     mat.m10 = this.m10;
/* 1455 */     mat.m11 = this.m11;
/* 1456 */     mat.m12 = this.m12;
/* 1457 */     mat.m20 = this.m20;
/* 1458 */     mat.m21 = this.m21;
/* 1459 */     mat.m22 = this.m22;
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
/*      */   public void setTranslation(float[] translation) throws Exception {
/* 1473 */     if (translation.length != 3)
/*      */     {
/* 1475 */       throw new Exception("Translation size must be 3.");
/*      */     }
/*      */     
/* 1478 */     this.m03 = translation[0];
/* 1479 */     this.m13 = translation[1];
/* 1480 */     this.m23 = translation[2];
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
/*      */   public void setTranslation(float x, float y, float z) {
/* 1495 */     this.m03 = x;
/* 1496 */     this.m13 = y;
/* 1497 */     this.m23 = z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTranslation(Vector3f translation) {
/* 1508 */     this.m03 = translation.x;
/* 1509 */     this.m13 = translation.y;
/* 1510 */     this.m23 = translation.z;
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
/*      */   public void setInverseTranslation(float[] translation) throws Exception {
/* 1523 */     if (translation.length != 3)
/*      */     {
/* 1525 */       throw new Exception("Translation size must be 3.");
/*      */     }
/*      */     
/* 1528 */     this.m03 = -translation[0];
/* 1529 */     this.m13 = -translation[1];
/* 1530 */     this.m23 = -translation[2];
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
/*      */   public void angleRotation(Vector3f angles) {
/* 1545 */     float angle = angles.z * 0.017453292F;
/* 1546 */     float sy = FastMath.sin(angle);
/* 1547 */     float cy = FastMath.cos(angle);
/* 1548 */     angle = angles.y * 0.017453292F;
/* 1549 */     float sp = FastMath.sin(angle);
/* 1550 */     float cp = FastMath.cos(angle);
/* 1551 */     angle = angles.x * 0.017453292F;
/* 1552 */     float sr = FastMath.sin(angle);
/* 1553 */     float cr = FastMath.cos(angle);
/*      */ 
/*      */     
/* 1556 */     this.m00 = cp * cy;
/* 1557 */     this.m10 = cp * sy;
/* 1558 */     this.m20 = -sp;
/* 1559 */     this.m01 = sr * sp * cy + cr * -sy;
/* 1560 */     this.m11 = sr * sp * sy + cr * cy;
/* 1561 */     this.m21 = sr * cp;
/* 1562 */     this.m02 = cr * sp * cy + -sr * -sy;
/* 1563 */     this.m12 = cr * sp * sy + -sr * cy;
/* 1564 */     this.m22 = cr * cp;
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
/*      */   public void setRotationQuaternion(Quaternion quat) {
/* 1581 */     quat.toRotationMatrix(this);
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
/*      */   public void setInverseRotationRadians(float[] angles) throws Exception {
/* 1594 */     if (angles.length != 3)
/*      */     {
/* 1596 */       throw new Exception("Angles must be of size 3.");
/*      */     }
/*      */     
/* 1599 */     double cr = FastMath.cos(angles[0]);
/* 1600 */     double sr = FastMath.sin(angles[0]);
/* 1601 */     double cp = FastMath.cos(angles[1]);
/* 1602 */     double sp = FastMath.sin(angles[1]);
/* 1603 */     double cy = FastMath.cos(angles[2]);
/* 1604 */     double sy = FastMath.sin(angles[2]);
/*      */     
/* 1606 */     this.m00 = (float)(cp * cy);
/* 1607 */     this.m10 = (float)(cp * sy);
/* 1608 */     this.m20 = (float)-sp;
/*      */     
/* 1610 */     double srsp = sr * sp;
/* 1611 */     double crsp = cr * sp;
/*      */     
/* 1613 */     this.m01 = (float)(srsp * cy - cr * sy);
/* 1614 */     this.m11 = (float)(srsp * sy + cr * cy);
/* 1615 */     this.m21 = (float)(sr * cp);
/*      */     
/* 1617 */     this.m02 = (float)(crsp * cy + sr * sy);
/* 1618 */     this.m12 = (float)(crsp * sy - sr * cy);
/* 1619 */     this.m22 = (float)(cr * cp);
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
/*      */   public void setInverseRotationDegrees(float[] angles) throws Exception {
/* 1632 */     if (angles.length != 3)
/*      */     {
/* 1634 */       throw new Exception("Angles must be of size 3.");
/*      */     }
/*      */     
/* 1637 */     float[] vec = new float[3];
/* 1638 */     vec[0] = angles[0] * 57.295776F;
/* 1639 */     vec[1] = angles[1] * 57.295776F;
/* 1640 */     vec[2] = angles[2] * 57.295776F;
/* 1641 */     setInverseRotationRadians(vec);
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
/*      */   public void inverseTranslateVect(float[] vec) throws Exception {
/* 1655 */     if (vec.length != 3)
/*      */     {
/* 1657 */       throw new Exception("vec must be of size 3.");
/*      */     }
/*      */ 
/*      */     
/* 1661 */     vec[0] = vec[0] - this.m03;
/* 1662 */     vec[1] = vec[1] - this.m13;
/* 1663 */     vec[2] = vec[2] - this.m23;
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
/*      */   public void inverseTranslateVect(Vector3f data) {
/* 1675 */     data.x -= this.m03;
/* 1676 */     data.y -= this.m13;
/* 1677 */     data.z -= this.m23;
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
/*      */   public void translateVect(Vector3f data) {
/* 1689 */     data.x += this.m03;
/* 1690 */     data.y += this.m13;
/* 1691 */     data.z += this.m23;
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
/*      */   public void inverseRotateVect(Vector3f vec) {
/* 1703 */     float vx = vec.x, vy = vec.y, vz = vec.z;
/*      */     
/* 1705 */     vec.x = vx * this.m00 + vy * this.m10 + vz * this.m20;
/* 1706 */     vec.y = vx * this.m01 + vy * this.m11 + vz * this.m21;
/* 1707 */     vec.z = vx * this.m02 + vy * this.m12 + vz * this.m22;
/*      */   }
/*      */ 
/*      */   
/*      */   public void rotateVect(Vector3f vec) {
/* 1712 */     float vx = vec.x, vy = vec.y, vz = vec.z;
/*      */     
/* 1714 */     vec.x = vx * this.m00 + vy * this.m01 + vz * this.m02;
/* 1715 */     vec.y = vx * this.m10 + vy * this.m11 + vz * this.m12;
/* 1716 */     vec.z = vx * this.m20 + vy * this.m21 + vz * this.m22;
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
/*      */   public String toString() {
/* 1734 */     StringBuilder result = new StringBuilder("com.jme.math.Matrix4f\n[\n");
/* 1735 */     result.append(" ");
/* 1736 */     result.append(this.m00);
/* 1737 */     result.append("  ");
/* 1738 */     result.append(this.m01);
/* 1739 */     result.append("  ");
/* 1740 */     result.append(this.m02);
/* 1741 */     result.append("  ");
/* 1742 */     result.append(this.m03);
/* 1743 */     result.append(" \n");
/* 1744 */     result.append(" ");
/* 1745 */     result.append(this.m10);
/* 1746 */     result.append("  ");
/* 1747 */     result.append(this.m11);
/* 1748 */     result.append("  ");
/* 1749 */     result.append(this.m12);
/* 1750 */     result.append("  ");
/* 1751 */     result.append(this.m13);
/* 1752 */     result.append(" \n");
/* 1753 */     result.append(" ");
/* 1754 */     result.append(this.m20);
/* 1755 */     result.append("  ");
/* 1756 */     result.append(this.m21);
/* 1757 */     result.append("  ");
/* 1758 */     result.append(this.m22);
/* 1759 */     result.append("  ");
/* 1760 */     result.append(this.m23);
/* 1761 */     result.append(" \n");
/* 1762 */     result.append(" ");
/* 1763 */     result.append(this.m30);
/* 1764 */     result.append("  ");
/* 1765 */     result.append(this.m31);
/* 1766 */     result.append("  ");
/* 1767 */     result.append(this.m32);
/* 1768 */     result.append("  ");
/* 1769 */     result.append(this.m33);
/* 1770 */     result.append(" \n]");
/* 1771 */     return result.toString();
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
/* 1785 */     int hash = 37;
/* 1786 */     hash = 37 * hash + Float.floatToIntBits(this.m00);
/* 1787 */     hash = 37 * hash + Float.floatToIntBits(this.m01);
/* 1788 */     hash = 37 * hash + Float.floatToIntBits(this.m02);
/* 1789 */     hash = 37 * hash + Float.floatToIntBits(this.m03);
/*      */     
/* 1791 */     hash = 37 * hash + Float.floatToIntBits(this.m10);
/* 1792 */     hash = 37 * hash + Float.floatToIntBits(this.m11);
/* 1793 */     hash = 37 * hash + Float.floatToIntBits(this.m12);
/* 1794 */     hash = 37 * hash + Float.floatToIntBits(this.m13);
/*      */     
/* 1796 */     hash = 37 * hash + Float.floatToIntBits(this.m20);
/* 1797 */     hash = 37 * hash + Float.floatToIntBits(this.m21);
/* 1798 */     hash = 37 * hash + Float.floatToIntBits(this.m22);
/* 1799 */     hash = 37 * hash + Float.floatToIntBits(this.m23);
/*      */     
/* 1801 */     hash = 37 * hash + Float.floatToIntBits(this.m30);
/* 1802 */     hash = 37 * hash + Float.floatToIntBits(this.m31);
/* 1803 */     hash = 37 * hash + Float.floatToIntBits(this.m32);
/* 1804 */     hash = 37 * hash + Float.floatToIntBits(this.m33);
/*      */     
/* 1806 */     return hash;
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
/*      */   public boolean equals(Object o) {
/* 1819 */     if (!(o instanceof Matrix4f))
/*      */     {
/* 1821 */       return false;
/*      */     }
/*      */     
/* 1824 */     if (this == o)
/*      */     {
/* 1826 */       return true;
/*      */     }
/*      */     
/* 1829 */     Matrix4f comp = (Matrix4f)o;
/* 1830 */     if (Float.compare(this.m00, comp.m00) != 0)
/* 1831 */       return false; 
/* 1832 */     if (Float.compare(this.m01, comp.m01) != 0)
/* 1833 */       return false; 
/* 1834 */     if (Float.compare(this.m02, comp.m02) != 0)
/* 1835 */       return false; 
/* 1836 */     if (Float.compare(this.m03, comp.m03) != 0) {
/* 1837 */       return false;
/*      */     }
/* 1839 */     if (Float.compare(this.m10, comp.m10) != 0)
/* 1840 */       return false; 
/* 1841 */     if (Float.compare(this.m11, comp.m11) != 0)
/* 1842 */       return false; 
/* 1843 */     if (Float.compare(this.m12, comp.m12) != 0)
/* 1844 */       return false; 
/* 1845 */     if (Float.compare(this.m13, comp.m13) != 0) {
/* 1846 */       return false;
/*      */     }
/* 1848 */     if (Float.compare(this.m20, comp.m20) != 0)
/* 1849 */       return false; 
/* 1850 */     if (Float.compare(this.m21, comp.m21) != 0)
/* 1851 */       return false; 
/* 1852 */     if (Float.compare(this.m22, comp.m22) != 0)
/* 1853 */       return false; 
/* 1854 */     if (Float.compare(this.m23, comp.m23) != 0) {
/* 1855 */       return false;
/*      */     }
/* 1857 */     if (Float.compare(this.m30, comp.m30) != 0)
/* 1858 */       return false; 
/* 1859 */     if (Float.compare(this.m31, comp.m31) != 0)
/* 1860 */       return false; 
/* 1861 */     if (Float.compare(this.m32, comp.m32) != 0)
/* 1862 */       return false; 
/* 1863 */     if (Float.compare(this.m33, comp.m33) != 0) {
/* 1864 */       return false;
/*      */     }
/* 1866 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Class<? extends Matrix4f> getClassTag() {
/* 1871 */     return (Class)getClass();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isIdentity() {
/* 1879 */     return (this.m00 == 1.0F && this.m01 == 0.0F && this.m02 == 0.0F && this.m03 == 0.0F && this.m10 == 0.0F && this.m11 == 1.0F && this.m12 == 0.0F && this.m13 == 0.0F && this.m20 == 0.0F && this.m21 == 0.0F && this.m22 == 1.0F && this.m23 == 0.0F && this.m30 == 0.0F && this.m31 == 0.0F && this.m32 == 0.0F && this.m33 == 1.0F);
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
/*      */   public void scale(Vector3f scale) {
/* 1893 */     this.m00 *= scale.getX();
/* 1894 */     this.m10 *= scale.getX();
/* 1895 */     this.m20 *= scale.getX();
/* 1896 */     this.m30 *= scale.getX();
/* 1897 */     this.m01 *= scale.getY();
/* 1898 */     this.m11 *= scale.getY();
/* 1899 */     this.m21 *= scale.getY();
/* 1900 */     this.m31 *= scale.getY();
/* 1901 */     this.m02 *= scale.getZ();
/* 1902 */     this.m12 *= scale.getZ();
/* 1903 */     this.m22 *= scale.getZ();
/* 1904 */     this.m32 *= scale.getZ();
/*      */   }
/*      */ 
/*      */   
/*      */   static final boolean equalIdentity(Matrix4f mat) {
/* 1909 */     if (Math.abs(mat.m00 - 1.0F) > 1.0E-4D)
/* 1910 */       return false; 
/* 1911 */     if (Math.abs(mat.m11 - 1.0F) > 1.0E-4D)
/* 1912 */       return false; 
/* 1913 */     if (Math.abs(mat.m22 - 1.0F) > 1.0E-4D)
/* 1914 */       return false; 
/* 1915 */     if (Math.abs(mat.m33 - 1.0F) > 1.0E-4D) {
/* 1916 */       return false;
/*      */     }
/* 1918 */     if (Math.abs(mat.m01) > 1.0E-4D)
/* 1919 */       return false; 
/* 1920 */     if (Math.abs(mat.m02) > 1.0E-4D)
/* 1921 */       return false; 
/* 1922 */     if (Math.abs(mat.m03) > 1.0E-4D) {
/* 1923 */       return false;
/*      */     }
/* 1925 */     if (Math.abs(mat.m10) > 1.0E-4D)
/* 1926 */       return false; 
/* 1927 */     if (Math.abs(mat.m12) > 1.0E-4D)
/* 1928 */       return false; 
/* 1929 */     if (Math.abs(mat.m13) > 1.0E-4D) {
/* 1930 */       return false;
/*      */     }
/* 1932 */     if (Math.abs(mat.m20) > 1.0E-4D)
/* 1933 */       return false; 
/* 1934 */     if (Math.abs(mat.m21) > 1.0E-4D)
/* 1935 */       return false; 
/* 1936 */     if (Math.abs(mat.m23) > 1.0E-4D) {
/* 1937 */       return false;
/*      */     }
/* 1939 */     if (Math.abs(mat.m30) > 1.0E-4D)
/* 1940 */       return false; 
/* 1941 */     if (Math.abs(mat.m31) > 1.0E-4D)
/* 1942 */       return false; 
/* 1943 */     if (Math.abs(mat.m32) > 1.0E-4D) {
/* 1944 */       return false;
/*      */     }
/* 1946 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void multLocal(Quaternion rotation) {
/* 1952 */     Vector3f axis = new Vector3f();
/* 1953 */     float angle = rotation.toAngleAxis(axis);
/* 1954 */     Matrix4f matrix4f = new Matrix4f();
/* 1955 */     matrix4f.fromAngleAxis(angle, axis);
/* 1956 */     multLocal(matrix4f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f clone() {
/*      */     try {
/* 1964 */       return (Matrix4f)super.clone();
/*      */     }
/* 1966 */     catch (CloneNotSupportedException e) {
/*      */       
/* 1968 */       throw new AssertionError();
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\math\Matrix4f.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */