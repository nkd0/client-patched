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
/*      */ public final class Matrix3f
/*      */   implements Serializable, Cloneable
/*      */ {
/*   42 */   private static final Logger logger = Logger.getLogger(Matrix3f.class.getName());
/*      */   
/*      */   private static final long serialVersionUID = 1L;
/*      */   
/*      */   float m00;
/*      */   float m01;
/*      */   float m02;
/*      */   float m10;
/*      */   float m11;
/*      */   float m12;
/*      */   float m20;
/*      */   float m21;
/*      */   float m22;
/*      */   
/*      */   public Matrix3f() {
/*   57 */     loadIdentity();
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
/*      */   public Matrix3f(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22) {
/*   86 */     this.m00 = m00;
/*   87 */     this.m01 = m01;
/*   88 */     this.m02 = m02;
/*   89 */     this.m10 = m10;
/*   90 */     this.m11 = m11;
/*   91 */     this.m12 = m12;
/*   92 */     this.m20 = m20;
/*   93 */     this.m21 = m21;
/*   94 */     this.m22 = m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f(Matrix3f mat) {
/*  105 */     copy(mat);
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
/*      */   public void copy(Matrix3f matrix) {
/*  117 */     if (null == matrix) {
/*      */       
/*  119 */       loadIdentity();
/*      */     }
/*      */     else {
/*      */       
/*  123 */       this.m00 = matrix.m00;
/*  124 */       this.m01 = matrix.m01;
/*  125 */       this.m02 = matrix.m02;
/*  126 */       this.m10 = matrix.m10;
/*  127 */       this.m11 = matrix.m11;
/*  128 */       this.m12 = matrix.m12;
/*  129 */       this.m20 = matrix.m20;
/*  130 */       this.m21 = matrix.m21;
/*  131 */       this.m22 = matrix.m22;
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
/*  147 */     switch (i) {
/*      */       
/*      */       case 0:
/*  150 */         switch (j) {
/*      */           
/*      */           case 0:
/*  153 */             return this.m00;
/*      */           case 1:
/*  155 */             return this.m01;
/*      */           case 2:
/*  157 */             return this.m02;
/*      */         } 
/*      */         break;
/*      */       case 1:
/*  161 */         switch (j) {
/*      */           
/*      */           case 0:
/*  164 */             return this.m10;
/*      */           case 1:
/*  166 */             return this.m11;
/*      */           case 2:
/*  168 */             return this.m12;
/*      */         } 
/*      */         break;
/*      */       case 2:
/*  172 */         switch (j) {
/*      */           
/*      */           case 0:
/*  175 */             return this.m20;
/*      */           case 1:
/*  177 */             return this.m21;
/*      */           case 2:
/*  179 */             return this.m22;
/*      */         } 
/*      */         
/*      */         break;
/*      */     } 
/*  184 */     logger.warning("Invalid matrix index.");
/*  185 */     throw new Exception("Invalid indices into matrix.");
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
/*      */   public void get(float[] data, boolean rowMajor) throws Exception {
/*  200 */     if (data.length == 9) {
/*      */       
/*  202 */       if (rowMajor)
/*      */       {
/*  204 */         data[0] = this.m00;
/*  205 */         data[1] = this.m01;
/*  206 */         data[2] = this.m02;
/*  207 */         data[3] = this.m10;
/*  208 */         data[4] = this.m11;
/*  209 */         data[5] = this.m12;
/*  210 */         data[6] = this.m20;
/*  211 */         data[7] = this.m21;
/*  212 */         data[8] = this.m22;
/*      */       }
/*      */       else
/*      */       {
/*  216 */         data[0] = this.m00;
/*  217 */         data[1] = this.m10;
/*  218 */         data[2] = this.m20;
/*  219 */         data[3] = this.m01;
/*  220 */         data[4] = this.m11;
/*  221 */         data[5] = this.m21;
/*  222 */         data[6] = this.m02;
/*  223 */         data[7] = this.m12;
/*  224 */         data[8] = this.m22;
/*      */       }
/*      */     
/*  227 */     } else if (data.length == 16) {
/*      */       
/*  229 */       if (rowMajor)
/*      */       {
/*  231 */         data[0] = this.m00;
/*  232 */         data[1] = this.m01;
/*  233 */         data[2] = this.m02;
/*  234 */         data[4] = this.m10;
/*  235 */         data[5] = this.m11;
/*  236 */         data[6] = this.m12;
/*  237 */         data[8] = this.m20;
/*  238 */         data[9] = this.m21;
/*  239 */         data[10] = this.m22;
/*      */       }
/*      */       else
/*      */       {
/*  243 */         data[0] = this.m00;
/*  244 */         data[1] = this.m10;
/*  245 */         data[2] = this.m20;
/*  246 */         data[4] = this.m01;
/*  247 */         data[5] = this.m11;
/*  248 */         data[6] = this.m21;
/*  249 */         data[8] = this.m02;
/*  250 */         data[9] = this.m12;
/*  251 */         data[10] = this.m22;
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  256 */       throw new Exception("Array size must be 9 or 16 in Matrix3f.get().");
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
/*      */   public Vector3f getColumn(int i) {
/*  270 */     return getColumn(i, null);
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
/*      */   public Vector3f getColumn(int i, Vector3f store) {
/*  285 */     if (store == null)
/*  286 */       store = new Vector3f(); 
/*  287 */     switch (i) {
/*      */       
/*      */       case 0:
/*  290 */         store.x = this.m00;
/*  291 */         store.y = this.m10;
/*  292 */         store.z = this.m20;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  309 */         return store;case 1: store.x = this.m01; store.y = this.m11; store.z = this.m21; return store;case 2: store.x = this.m02; store.y = this.m12; store.z = this.m22; return store;
/*      */     } 
/*      */     logger.warning("Invalid column index.");
/*      */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getRow(int i) {
/*  322 */     return getRow(i, null);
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
/*      */   public Vector3f getRow(int i, Vector3f store) {
/*  337 */     if (store == null)
/*  338 */       store = new Vector3f(); 
/*  339 */     switch (i) {
/*      */       
/*      */       case 0:
/*  342 */         store.x = this.m00;
/*  343 */         store.y = this.m01;
/*  344 */         store.z = this.m02;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  361 */         return store;case 1: store.x = this.m10; store.y = this.m11; store.z = this.m12; return store;case 2: store.x = this.m20; store.y = this.m21; store.z = this.m22; return store;
/*      */     } 
/*      */     logger.warning("Invalid row index.");
/*      */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public FloatBuffer fillFloatBuffer(FloatBuffer fb) {
/*  373 */     fb.put(this.m00).put(this.m01).put(this.m02);
/*  374 */     fb.put(this.m10).put(this.m11).put(this.m12);
/*  375 */     fb.put(this.m20).put(this.m21).put(this.m22);
/*  376 */     return fb;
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
/*      */   public void setColumn(int i, Vector3f column) {
/*  391 */     if (column == null) {
/*      */       
/*  393 */       logger.warning("Column is null. Ignoring.");
/*      */       return;
/*      */     } 
/*  396 */     switch (i) {
/*      */       
/*      */       case 0:
/*  399 */         this.m00 = column.x;
/*  400 */         this.m10 = column.y;
/*  401 */         this.m20 = column.z;
/*      */         return;
/*      */       case 1:
/*  404 */         this.m01 = column.x;
/*  405 */         this.m11 = column.y;
/*  406 */         this.m21 = column.z;
/*      */         return;
/*      */       case 2:
/*  409 */         this.m02 = column.x;
/*  410 */         this.m12 = column.y;
/*  411 */         this.m22 = column.z;
/*      */         return;
/*      */     } 
/*  414 */     logger.warning("Invalid column index.");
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
/*      */   public void setRow(int i, Vector3f row) {
/*  431 */     if (row == null) {
/*      */       
/*  433 */       logger.warning("Row is null. Ignoring.");
/*      */       return;
/*      */     } 
/*  436 */     switch (i) {
/*      */       
/*      */       case 0:
/*  439 */         this.m00 = row.x;
/*  440 */         this.m01 = row.y;
/*  441 */         this.m02 = row.z;
/*      */         return;
/*      */       case 1:
/*  444 */         this.m10 = row.x;
/*  445 */         this.m11 = row.y;
/*  446 */         this.m12 = row.z;
/*      */         return;
/*      */       case 2:
/*  449 */         this.m20 = row.x;
/*  450 */         this.m21 = row.y;
/*  451 */         this.m22 = row.z;
/*      */         return;
/*      */     } 
/*  454 */     logger.warning("Invalid row index.");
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
/*      */   public void set(int i, int j, float value) {
/*  472 */     switch (i) {
/*      */       
/*      */       case 0:
/*  475 */         switch (j) {
/*      */           
/*      */           case 0:
/*  478 */             this.m00 = value;
/*      */             return;
/*      */           case 1:
/*  481 */             this.m01 = value;
/*      */             return;
/*      */           case 2:
/*  484 */             this.m02 = value;
/*      */             return;
/*      */         } 
/*      */         break;
/*      */       case 1:
/*  489 */         switch (j) {
/*      */           
/*      */           case 0:
/*  492 */             this.m10 = value;
/*      */             return;
/*      */           case 1:
/*  495 */             this.m11 = value;
/*      */             return;
/*      */           case 2:
/*  498 */             this.m12 = value;
/*      */             return;
/*      */         } 
/*      */         break;
/*      */       case 2:
/*  503 */         switch (j) {
/*      */           
/*      */           case 0:
/*  506 */             this.m20 = value;
/*      */             return;
/*      */           case 1:
/*  509 */             this.m21 = value;
/*      */             return;
/*      */           case 2:
/*  512 */             this.m22 = value;
/*      */             return;
/*      */         } 
/*      */         
/*      */         break;
/*      */     } 
/*  518 */     logger.warning("Invalid matrix index.");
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
/*      */   public void set(float[][] matrix) throws Exception {
/*  533 */     if (matrix.length != 3 || (matrix[0]).length != 3)
/*      */     {
/*  535 */       throw new Exception("Array must be of size 9.");
/*      */     }
/*      */ 
/*      */     
/*  539 */     this.m00 = matrix[0][0];
/*  540 */     this.m01 = matrix[0][1];
/*  541 */     this.m02 = matrix[0][2];
/*  542 */     this.m10 = matrix[1][0];
/*  543 */     this.m11 = matrix[1][1];
/*  544 */     this.m12 = matrix[1][2];
/*  545 */     this.m20 = matrix[2][0];
/*  546 */     this.m21 = matrix[2][1];
/*  547 */     this.m22 = matrix[2][2];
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
/*      */   public void fromAxes(Vector3f uAxis, Vector3f vAxis, Vector3f wAxis) {
/*  562 */     this.m00 = uAxis.x;
/*  563 */     this.m10 = uAxis.y;
/*  564 */     this.m20 = uAxis.z;
/*      */     
/*  566 */     this.m01 = vAxis.x;
/*  567 */     this.m11 = vAxis.y;
/*  568 */     this.m21 = vAxis.z;
/*      */     
/*  570 */     this.m02 = wAxis.x;
/*  571 */     this.m12 = wAxis.y;
/*  572 */     this.m22 = wAxis.z;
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
/*  583 */     set(matrix, true);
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
/*  596 */     if (matrix.length != 9) {
/*  597 */       throw new Exception("Array must be of size 9.");
/*      */     }
/*      */     
/*  600 */     if (rowMajor) {
/*      */       
/*  602 */       this.m00 = matrix[0];
/*  603 */       this.m01 = matrix[1];
/*  604 */       this.m02 = matrix[2];
/*  605 */       this.m10 = matrix[3];
/*  606 */       this.m11 = matrix[4];
/*  607 */       this.m12 = matrix[5];
/*  608 */       this.m20 = matrix[6];
/*  609 */       this.m21 = matrix[7];
/*  610 */       this.m22 = matrix[8];
/*      */     }
/*      */     else {
/*      */       
/*  614 */       this.m00 = matrix[0];
/*  615 */       this.m01 = matrix[3];
/*  616 */       this.m02 = matrix[6];
/*  617 */       this.m10 = matrix[1];
/*  618 */       this.m11 = matrix[4];
/*  619 */       this.m12 = matrix[7];
/*  620 */       this.m20 = matrix[2];
/*  621 */       this.m21 = matrix[5];
/*  622 */       this.m22 = matrix[8];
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
/*      */   public void set(Quaternion quaternion) {
/*  636 */     quaternion.toRotationMatrix(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadIdentity() {
/*  646 */     this.m01 = this.m02 = this.m10 = this.m12 = this.m20 = this.m21 = 0.0F;
/*  647 */     this.m00 = this.m11 = this.m22 = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isIdentity() {
/*  655 */     return (this.m00 == 1.0F && this.m01 == 0.0F && this.m02 == 0.0F && this.m10 == 0.0F && this.m11 == 1.0F && this.m12 == 0.0F && this.m20 == 0.0F && this.m21 == 0.0F && this.m22 == 1.0F);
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
/*      */   public void fromAngleAxis(float angle, Vector3f axis) {
/*  671 */     Vector3f normAxis = axis.normalize();
/*  672 */     fromAngleNormalAxis(angle, normAxis);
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
/*  685 */     float fCos = FastMath.cos(angle);
/*  686 */     float fSin = FastMath.sin(angle);
/*  687 */     float fOneMinusCos = 1.0F - fCos;
/*  688 */     float fX2 = axis.x * axis.x;
/*  689 */     float fY2 = axis.y * axis.y;
/*  690 */     float fZ2 = axis.z * axis.z;
/*  691 */     float fXYM = axis.x * axis.y * fOneMinusCos;
/*  692 */     float fXZM = axis.x * axis.z * fOneMinusCos;
/*  693 */     float fYZM = axis.y * axis.z * fOneMinusCos;
/*  694 */     float fXSin = axis.x * fSin;
/*  695 */     float fYSin = axis.y * fSin;
/*  696 */     float fZSin = axis.z * fSin;
/*      */     
/*  698 */     this.m00 = fX2 * fOneMinusCos + fCos;
/*  699 */     this.m01 = fXYM - fZSin;
/*  700 */     this.m02 = fXZM + fYSin;
/*  701 */     this.m10 = fXYM + fZSin;
/*  702 */     this.m11 = fY2 * fOneMinusCos + fCos;
/*  703 */     this.m12 = fYZM - fXSin;
/*  704 */     this.m20 = fXZM - fYSin;
/*  705 */     this.m21 = fYZM + fXSin;
/*  706 */     this.m22 = fZ2 * fOneMinusCos + fCos;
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
/*      */   public Matrix3f mult(Matrix3f mat) {
/*  719 */     return mult(mat, (Matrix3f)null);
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
/*      */   public Matrix3f mult(Matrix3f mat, Matrix3f product) {
/*  739 */     if (product == null)
/*  740 */       product = new Matrix3f(); 
/*  741 */     float temp00 = this.m00 * mat.m00 + this.m01 * mat.m10 + this.m02 * mat.m20;
/*  742 */     float temp01 = this.m00 * mat.m01 + this.m01 * mat.m11 + this.m02 * mat.m21;
/*  743 */     float temp02 = this.m00 * mat.m02 + this.m01 * mat.m12 + this.m02 * mat.m22;
/*  744 */     float temp10 = this.m10 * mat.m00 + this.m11 * mat.m10 + this.m12 * mat.m20;
/*  745 */     float temp11 = this.m10 * mat.m01 + this.m11 * mat.m11 + this.m12 * mat.m21;
/*  746 */     float temp12 = this.m10 * mat.m02 + this.m11 * mat.m12 + this.m12 * mat.m22;
/*  747 */     float temp20 = this.m20 * mat.m00 + this.m21 * mat.m10 + this.m22 * mat.m20;
/*  748 */     float temp21 = this.m20 * mat.m01 + this.m21 * mat.m11 + this.m22 * mat.m21;
/*  749 */     float temp22 = this.m20 * mat.m02 + this.m21 * mat.m12 + this.m22 * mat.m22;
/*      */     
/*  751 */     product.m00 = temp00;
/*  752 */     product.m01 = temp01;
/*  753 */     product.m02 = temp02;
/*  754 */     product.m10 = temp10;
/*  755 */     product.m11 = temp11;
/*  756 */     product.m12 = temp12;
/*  757 */     product.m20 = temp20;
/*  758 */     product.m21 = temp21;
/*  759 */     product.m22 = temp22;
/*      */     
/*  761 */     return product;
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
/*      */   public Vector3f mult(Vector3f vec) {
/*  774 */     return mult(vec, (Vector3f)null);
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
/*      */   public Vector3f mult(Vector3f vec, Vector3f product) {
/*  789 */     if (null == product)
/*      */     {
/*  791 */       product = new Vector3f();
/*      */     }
/*      */     
/*  794 */     float x = vec.x;
/*  795 */     float y = vec.y;
/*  796 */     float z = vec.z;
/*      */     
/*  798 */     product.x = this.m00 * x + this.m01 * y + this.m02 * z;
/*  799 */     product.y = this.m10 * x + this.m11 * y + this.m12 * z;
/*  800 */     product.z = this.m20 * x + this.m21 * y + this.m22 * z;
/*  801 */     return product;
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
/*      */   public Matrix3f multLocal(float scale) {
/*  813 */     this.m00 *= scale;
/*  814 */     this.m01 *= scale;
/*  815 */     this.m02 *= scale;
/*  816 */     this.m10 *= scale;
/*  817 */     this.m11 *= scale;
/*  818 */     this.m12 *= scale;
/*  819 */     this.m20 *= scale;
/*  820 */     this.m21 *= scale;
/*  821 */     this.m22 *= scale;
/*  822 */     return this;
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
/*      */   public Vector3f multLocal(Vector3f vec) {
/*  835 */     if (vec == null)
/*  836 */       return null; 
/*  837 */     float x = vec.x;
/*  838 */     float y = vec.y;
/*  839 */     vec.x = this.m00 * x + this.m01 * y + this.m02 * vec.z;
/*  840 */     vec.y = this.m10 * x + this.m11 * y + this.m12 * vec.z;
/*  841 */     vec.z = this.m20 * x + this.m21 * y + this.m22 * vec.z;
/*  842 */     return vec;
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
/*      */   public Matrix3f multLocal(Matrix3f mat) {
/*  856 */     return mult(mat, this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f transposeLocal() throws Exception {
/*  866 */     float[] tmp = new float[9];
/*  867 */     get(tmp, false);
/*  868 */     set(tmp, true);
/*  869 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f invert() {
/*  879 */     return invert(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f invert(Matrix3f store) {
/*  889 */     if (store == null) {
/*  890 */       store = new Matrix3f();
/*      */     }
/*  892 */     float det = determinant();
/*  893 */     if (FastMath.abs(det) <= 0.0F) {
/*  894 */       return store.zero();
/*      */     }
/*  896 */     store.m00 = this.m11 * this.m22 - this.m12 * this.m21;
/*  897 */     store.m01 = this.m02 * this.m21 - this.m01 * this.m22;
/*  898 */     store.m02 = this.m01 * this.m12 - this.m02 * this.m11;
/*  899 */     store.m10 = this.m12 * this.m20 - this.m10 * this.m22;
/*  900 */     store.m11 = this.m00 * this.m22 - this.m02 * this.m20;
/*  901 */     store.m12 = this.m02 * this.m10 - this.m00 * this.m12;
/*  902 */     store.m20 = this.m10 * this.m21 - this.m11 * this.m20;
/*  903 */     store.m21 = this.m01 * this.m20 - this.m00 * this.m21;
/*  904 */     store.m22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */     
/*  906 */     store.multLocal(1.0F / det);
/*  907 */     return store;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f invertLocal() {
/*  917 */     float det = determinant();
/*  918 */     if (FastMath.abs(det) <= 1.1920929E-7F) {
/*  919 */       return zero();
/*      */     }
/*  921 */     float f00 = this.m11 * this.m22 - this.m12 * this.m21;
/*  922 */     float f01 = this.m02 * this.m21 - this.m01 * this.m22;
/*  923 */     float f02 = this.m01 * this.m12 - this.m02 * this.m11;
/*  924 */     float f10 = this.m12 * this.m20 - this.m10 * this.m22;
/*  925 */     float f11 = this.m00 * this.m22 - this.m02 * this.m20;
/*  926 */     float f12 = this.m02 * this.m10 - this.m00 * this.m12;
/*  927 */     float f20 = this.m10 * this.m21 - this.m11 * this.m20;
/*  928 */     float f21 = this.m01 * this.m20 - this.m00 * this.m21;
/*  929 */     float f22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */     
/*  931 */     this.m00 = f00;
/*  932 */     this.m01 = f01;
/*  933 */     this.m02 = f02;
/*  934 */     this.m10 = f10;
/*  935 */     this.m11 = f11;
/*  936 */     this.m12 = f12;
/*  937 */     this.m20 = f20;
/*  938 */     this.m21 = f21;
/*  939 */     this.m22 = f22;
/*      */     
/*  941 */     multLocal(1.0F / det);
/*  942 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f adjoint() {
/*  952 */     return adjoint(null);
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
/*      */   public Matrix3f adjoint(Matrix3f store) {
/*  964 */     if (store == null) {
/*  965 */       store = new Matrix3f();
/*      */     }
/*  967 */     store.m00 = this.m11 * this.m22 - this.m12 * this.m21;
/*  968 */     store.m01 = this.m02 * this.m21 - this.m01 * this.m22;
/*  969 */     store.m02 = this.m01 * this.m12 - this.m02 * this.m11;
/*  970 */     store.m10 = this.m12 * this.m20 - this.m10 * this.m22;
/*  971 */     store.m11 = this.m00 * this.m22 - this.m02 * this.m20;
/*  972 */     store.m12 = this.m02 * this.m10 - this.m00 * this.m12;
/*  973 */     store.m20 = this.m10 * this.m21 - this.m11 * this.m20;
/*  974 */     store.m21 = this.m01 * this.m20 - this.m00 * this.m21;
/*  975 */     store.m22 = this.m00 * this.m11 - this.m01 * this.m10;
/*      */     
/*  977 */     return store;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float determinant() {
/*  987 */     float fCo00 = this.m11 * this.m22 - this.m12 * this.m21;
/*  988 */     float fCo10 = this.m12 * this.m20 - this.m10 * this.m22;
/*  989 */     float fCo20 = this.m10 * this.m21 - this.m11 * this.m20;
/*  990 */     float fDet = this.m00 * fCo00 + this.m01 * fCo10 + this.m02 * fCo20;
/*  991 */     return fDet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f zero() {
/* 1001 */     this.m00 = this.m01 = this.m02 = this.m10 = this.m11 = this.m12 = this.m20 = this.m21 = this.m22 = 0.0F;
/* 1002 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(Matrix3f mat) {
/* 1013 */     this.m00 += mat.m00;
/* 1014 */     this.m01 += mat.m01;
/* 1015 */     this.m02 += mat.m02;
/* 1016 */     this.m10 += mat.m10;
/* 1017 */     this.m11 += mat.m11;
/* 1018 */     this.m12 += mat.m12;
/* 1019 */     this.m20 += mat.m20;
/* 1020 */     this.m21 += mat.m21;
/* 1021 */     this.m22 += mat.m22;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f transpose() throws Exception {
/* 1032 */     return transposeLocal();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f transposeNew() {
/* 1042 */     Matrix3f ret = new Matrix3f(this.m00, this.m10, this.m20, this.m01, this.m11, this.m21, this.m02, this.m12, this.m22);
/* 1043 */     return ret;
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
/*      */   public String toString() {
/* 1060 */     StringBuilder result = new StringBuilder("com.jme.math.Matrix3f\n[\n");
/* 1061 */     result.append(' ');
/* 1062 */     result.append(this.m00);
/* 1063 */     result.append("  ");
/* 1064 */     result.append(this.m01);
/* 1065 */     result.append("  ");
/* 1066 */     result.append(this.m02);
/* 1067 */     result.append(" \n");
/* 1068 */     result.append(' ');
/* 1069 */     result.append(this.m10);
/* 1070 */     result.append("  ");
/* 1071 */     result.append(this.m11);
/* 1072 */     result.append("  ");
/* 1073 */     result.append(this.m12);
/* 1074 */     result.append(" \n");
/* 1075 */     result.append(' ');
/* 1076 */     result.append(this.m20);
/* 1077 */     result.append("  ");
/* 1078 */     result.append(this.m21);
/* 1079 */     result.append("  ");
/* 1080 */     result.append(this.m22);
/* 1081 */     result.append(" \n]");
/* 1082 */     return result.toString();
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
/* 1096 */     int hash = 37;
/* 1097 */     hash = 37 * hash + Float.floatToIntBits(this.m00);
/* 1098 */     hash = 37 * hash + Float.floatToIntBits(this.m01);
/* 1099 */     hash = 37 * hash + Float.floatToIntBits(this.m02);
/*      */     
/* 1101 */     hash = 37 * hash + Float.floatToIntBits(this.m10);
/* 1102 */     hash = 37 * hash + Float.floatToIntBits(this.m11);
/* 1103 */     hash = 37 * hash + Float.floatToIntBits(this.m12);
/*      */     
/* 1105 */     hash = 37 * hash + Float.floatToIntBits(this.m20);
/* 1106 */     hash = 37 * hash + Float.floatToIntBits(this.m21);
/* 1107 */     hash = 37 * hash + Float.floatToIntBits(this.m22);
/*      */     
/* 1109 */     return hash;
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
/* 1122 */     if (!(o instanceof Matrix3f))
/*      */     {
/* 1124 */       return false;
/*      */     }
/*      */     
/* 1127 */     if (this == o)
/*      */     {
/* 1129 */       return true;
/*      */     }
/*      */     
/* 1132 */     Matrix3f comp = (Matrix3f)o;
/* 1133 */     if (Float.compare(this.m00, comp.m00) != 0)
/* 1134 */       return false; 
/* 1135 */     if (Float.compare(this.m01, comp.m01) != 0)
/* 1136 */       return false; 
/* 1137 */     if (Float.compare(this.m02, comp.m02) != 0) {
/* 1138 */       return false;
/*      */     }
/* 1140 */     if (Float.compare(this.m10, comp.m10) != 0)
/* 1141 */       return false; 
/* 1142 */     if (Float.compare(this.m11, comp.m11) != 0)
/* 1143 */       return false; 
/* 1144 */     if (Float.compare(this.m12, comp.m12) != 0) {
/* 1145 */       return false;
/*      */     }
/* 1147 */     if (Float.compare(this.m20, comp.m20) != 0)
/* 1148 */       return false; 
/* 1149 */     if (Float.compare(this.m21, comp.m21) != 0)
/* 1150 */       return false; 
/* 1151 */     if (Float.compare(this.m22, comp.m22) != 0) {
/* 1152 */       return false;
/*      */     }
/* 1154 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Class<? extends Matrix3f> getClassTag() {
/* 1159 */     return (Class)getClass();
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
/*      */   public void fromStartEndVectors(Vector3f start, Vector3f end) throws Exception {
/* 1174 */     Vector3f v = new Vector3f();
/*      */ 
/*      */     
/* 1177 */     start.cross(end, v);
/* 1178 */     float e = start.dot(end);
/* 1179 */     float f = (e < 0.0F) ? -e : e;
/*      */ 
/*      */     
/* 1182 */     if (f > 0.9999F) {
/*      */       
/* 1184 */       Vector3f u = new Vector3f();
/* 1185 */       Vector3f x = new Vector3f();
/*      */ 
/*      */ 
/*      */       
/* 1189 */       x.x = (start.x > 0.0D) ? start.x : -start.x;
/* 1190 */       x.y = (start.y > 0.0D) ? start.y : -start.y;
/* 1191 */       x.z = (start.z > 0.0D) ? start.z : -start.z;
/*      */       
/* 1193 */       if (x.x < x.y) {
/*      */         
/* 1195 */         if (x.x < x.z)
/*      */         {
/* 1197 */           x.x = 1.0F;
/* 1198 */           x.y = x.z = 0.0F;
/*      */         }
/*      */         else
/*      */         {
/* 1202 */           x.z = 1.0F;
/* 1203 */           x.x = x.y = 0.0F;
/*      */         
/*      */         }
/*      */       
/*      */       }
/* 1208 */       else if (x.y < x.z) {
/*      */         
/* 1210 */         x.y = 1.0F;
/* 1211 */         x.x = x.z = 0.0F;
/*      */       }
/*      */       else {
/*      */         
/* 1215 */         x.z = 1.0F;
/* 1216 */         x.x = x.y = 0.0F;
/*      */       } 
/*      */ 
/*      */       
/* 1220 */       x.x -= start.x;
/* 1221 */       x.y -= start.y;
/* 1222 */       x.z -= start.z;
/* 1223 */       x.x -= end.x;
/* 1224 */       x.y -= end.y;
/* 1225 */       x.z -= end.z;
/*      */       
/* 1227 */       float c1 = 2.0F / u.dot(u);
/* 1228 */       float c2 = 2.0F / v.dot(v);
/* 1229 */       float c3 = c1 * c2 * u.dot(v);
/*      */       
/* 1231 */       for (int i = 0; i < 3; i++)
/*      */       {
/* 1233 */         for (int j = 0; j < 3; j++) {
/*      */ 
/*      */           
/* 1236 */           float f1 = -c1 * u.get(i) * u.get(j) - c2 * v.get(i) * v.get(j) + c3 * v.get(i) * u.get(j);
/* 1237 */           set(i, j, f1);
/*      */         } 
/* 1239 */         float val = get(i, i);
/* 1240 */         set(i, i, val + 1.0F);
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1247 */       float h = 1.0F / (1.0F + e);
/* 1248 */       float hvx = h * v.x;
/* 1249 */       float hvz = h * v.z;
/* 1250 */       float hvxy = hvx * v.y;
/* 1251 */       float hvxz = hvx * v.z;
/* 1252 */       float hvyz = hvz * v.y;
/* 1253 */       set(0, 0, e + hvx * v.x);
/* 1254 */       set(0, 1, hvxy - v.z);
/* 1255 */       set(0, 2, hvxz + v.y);
/*      */       
/* 1257 */       set(1, 0, hvxy + v.z);
/* 1258 */       set(1, 1, e + h * v.y * v.y);
/* 1259 */       set(1, 2, hvyz - v.x);
/*      */       
/* 1261 */       set(2, 0, hvxz - v.y);
/* 1262 */       set(2, 1, hvyz + v.x);
/* 1263 */       set(2, 2, e + hvz * v.z);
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
/*      */   public void scale(Vector3f scale) {
/* 1275 */     this.m00 *= scale.x;
/* 1276 */     this.m10 *= scale.x;
/* 1277 */     this.m20 *= scale.x;
/* 1278 */     this.m01 *= scale.y;
/* 1279 */     this.m11 *= scale.y;
/* 1280 */     this.m21 *= scale.y;
/* 1281 */     this.m02 *= scale.z;
/* 1282 */     this.m12 *= scale.z;
/* 1283 */     this.m22 *= scale.z;
/*      */   }
/*      */ 
/*      */   
/*      */   static final boolean equalIdentity(Matrix3f mat) {
/* 1288 */     if (Math.abs(mat.m00 - 1.0F) > 1.0E-4D)
/* 1289 */       return false; 
/* 1290 */     if (Math.abs(mat.m11 - 1.0F) > 1.0E-4D)
/* 1291 */       return false; 
/* 1292 */     if (Math.abs(mat.m22 - 1.0F) > 1.0E-4D) {
/* 1293 */       return false;
/*      */     }
/* 1295 */     if (Math.abs(mat.m01) > 1.0E-4D)
/* 1296 */       return false; 
/* 1297 */     if (Math.abs(mat.m02) > 1.0E-4D) {
/* 1298 */       return false;
/*      */     }
/* 1300 */     if (Math.abs(mat.m10) > 1.0E-4D)
/* 1301 */       return false; 
/* 1302 */     if (Math.abs(mat.m12) > 1.0E-4D) {
/* 1303 */       return false;
/*      */     }
/* 1305 */     if (Math.abs(mat.m20) > 1.0E-4D)
/* 1306 */       return false; 
/* 1307 */     if (Math.abs(mat.m21) > 1.0E-4D) {
/* 1308 */       return false;
/*      */     }
/* 1310 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f clone() {
/*      */     try {
/* 1318 */       return (Matrix3f)super.clone();
/*      */     }
/* 1320 */     catch (CloneNotSupportedException e) {
/*      */       
/* 1322 */       throw new AssertionError();
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\math\Matrix3f.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */