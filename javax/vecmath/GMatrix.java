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
/*      */ public class GMatrix
/*      */   implements Serializable, Cloneable
/*      */ {
/*      */   static final long serialVersionUID = 2777097312029690941L;
/*      */   private static final boolean debug = false;
/*      */   int nRow;
/*      */   int nCol;
/*      */   double[][] values;
/*      */   private static final double EPS = 1.0E-10D;
/*      */   
/*      */   public GMatrix(int nRow, int nCol) {
/*      */     int l;
/*   66 */     this.values = new double[nRow][nCol];
/*   67 */     this.nRow = nRow;
/*   68 */     this.nCol = nCol;
/*      */     
/*      */     int i;
/*   71 */     for (i = 0; i < nRow; i++) {
/*   72 */       for (int j = 0; j < nCol; j++) {
/*   73 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*   78 */     if (nRow < nCol) {
/*   79 */       l = nRow;
/*      */     } else {
/*   81 */       l = nCol;
/*      */     } 
/*   83 */     for (i = 0; i < l; i++) {
/*   84 */       this.values[i][i] = 1.0D;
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
/*      */   
/*      */   public GMatrix(int nRow, int nCol, double[] matrix) {
/*  102 */     this.values = new double[nRow][nCol];
/*  103 */     this.nRow = nRow;
/*  104 */     this.nCol = nCol;
/*      */ 
/*      */     
/*  107 */     for (int i = 0; i < nRow; i++) {
/*  108 */       for (int j = 0; j < nCol; j++) {
/*  109 */         this.values[i][j] = matrix[i * nCol + j];
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public GMatrix(GMatrix matrix) {
/*  121 */     this.nRow = matrix.nRow;
/*  122 */     this.nCol = matrix.nCol;
/*  123 */     this.values = new double[this.nRow][this.nCol];
/*      */ 
/*      */     
/*  126 */     for (int i = 0; i < this.nRow; i++) {
/*  127 */       for (int j = 0; j < this.nCol; j++) {
/*  128 */         this.values[i][j] = matrix.values[i][j];
/*      */       }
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
/*      */   public final void mul(GMatrix m1) {
/*  142 */     if (this.nCol != m1.nRow || this.nCol != m1.nCol) {
/*  143 */       throw new MismatchedSizeException(
/*  144 */           VecMathI18N.getString("GMatrix0"));
/*      */     }
/*  146 */     double[][] tmp = new double[this.nRow][this.nCol];
/*      */     
/*  148 */     for (int i = 0; i < this.nRow; i++) {
/*  149 */       for (int j = 0; j < this.nCol; j++) {
/*  150 */         tmp[i][j] = 0.0D;
/*  151 */         for (int k = 0; k < this.nCol; k++) {
/*  152 */           tmp[i][j] = tmp[i][j] + this.values[i][k] * m1.values[k][j];
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  157 */     this.values = tmp;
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
/*      */   public final void mul(GMatrix m1, GMatrix m2) {
/*  170 */     if (m1.nCol != m2.nRow || this.nRow != m1.nRow || this.nCol != m2.nCol) {
/*  171 */       throw new MismatchedSizeException(
/*  172 */           VecMathI18N.getString("GMatrix1"));
/*      */     }
/*  174 */     double[][] tmp = new double[this.nRow][this.nCol];
/*      */     
/*  176 */     for (int i = 0; i < m1.nRow; i++) {
/*  177 */       for (int j = 0; j < m2.nCol; j++) {
/*  178 */         tmp[i][j] = 0.0D;
/*  179 */         for (int k = 0; k < m1.nCol; k++) {
/*  180 */           tmp[i][j] = tmp[i][j] + m1.values[i][k] * m2.values[k][j];
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  185 */     this.values = tmp;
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
/*      */   public final void mul(GVector v1, GVector v2) {
/*  200 */     if (this.nRow < v1.getSize()) {
/*  201 */       throw new MismatchedSizeException(
/*  202 */           VecMathI18N.getString("GMatrix2"));
/*      */     }
/*  204 */     if (this.nCol < v2.getSize()) {
/*  205 */       throw new MismatchedSizeException(
/*  206 */           VecMathI18N.getString("GMatrix3"));
/*      */     }
/*  208 */     for (int i = 0; i < v1.getSize(); i++) {
/*  209 */       for (int j = 0; j < v2.getSize(); j++) {
/*  210 */         this.values[i][j] = v1.values[i] * v2.values[j];
/*      */       }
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
/*      */   public final void add(GMatrix m1) {
/*  223 */     if (this.nRow != m1.nRow) {
/*  224 */       throw new MismatchedSizeException(
/*  225 */           VecMathI18N.getString("GMatrix4"));
/*      */     }
/*  227 */     if (this.nCol != m1.nCol) {
/*  228 */       throw new MismatchedSizeException(
/*  229 */           VecMathI18N.getString("GMatrix5"));
/*      */     }
/*  231 */     for (int i = 0; i < this.nRow; i++) {
/*  232 */       for (int j = 0; j < this.nCol; j++) {
/*  233 */         this.values[i][j] = this.values[i][j] + m1.values[i][j];
/*      */       }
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
/*      */   public final void add(GMatrix m1, GMatrix m2) {
/*  247 */     if (m2.nRow != m1.nRow) {
/*  248 */       throw new MismatchedSizeException(
/*  249 */           VecMathI18N.getString("GMatrix6"));
/*      */     }
/*  251 */     if (m2.nCol != m1.nCol) {
/*  252 */       throw new MismatchedSizeException(
/*  253 */           VecMathI18N.getString("GMatrix7"));
/*      */     }
/*  255 */     if (this.nCol != m1.nCol || this.nRow != m1.nRow) {
/*  256 */       throw new MismatchedSizeException(
/*  257 */           VecMathI18N.getString("GMatrix8"));
/*      */     }
/*  259 */     for (int i = 0; i < this.nRow; i++) {
/*  260 */       for (int j = 0; j < this.nCol; j++) {
/*  261 */         this.values[i][j] = m1.values[i][j] + m2.values[i][j];
/*      */       }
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
/*      */   public final void sub(GMatrix m1) {
/*  274 */     if (this.nRow != m1.nRow) {
/*  275 */       throw new MismatchedSizeException(
/*  276 */           VecMathI18N.getString("GMatrix9"));
/*      */     }
/*  278 */     if (this.nCol != m1.nCol) {
/*  279 */       throw new MismatchedSizeException(
/*  280 */           VecMathI18N.getString("GMatrix28"));
/*      */     }
/*  282 */     for (int i = 0; i < this.nRow; i++) {
/*  283 */       for (int j = 0; j < this.nCol; j++) {
/*  284 */         this.values[i][j] = this.values[i][j] - m1.values[i][j];
/*      */       }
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
/*      */   public final void sub(GMatrix m1, GMatrix m2) {
/*  298 */     if (m2.nRow != m1.nRow) {
/*  299 */       throw new MismatchedSizeException(
/*  300 */           VecMathI18N.getString("GMatrix10"));
/*      */     }
/*  302 */     if (m2.nCol != m1.nCol) {
/*  303 */       throw new MismatchedSizeException(
/*  304 */           VecMathI18N.getString("GMatrix11"));
/*      */     }
/*  306 */     if (this.nRow != m1.nRow || this.nCol != m1.nCol) {
/*  307 */       throw new MismatchedSizeException(
/*  308 */           VecMathI18N.getString("GMatrix12"));
/*      */     }
/*  310 */     for (int i = 0; i < this.nRow; i++) {
/*  311 */       for (int j = 0; j < this.nCol; j++) {
/*  312 */         this.values[i][j] = m1.values[i][j] - m2.values[i][j];
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void negate() {
/*  323 */     for (int i = 0; i < this.nRow; i++) {
/*  324 */       for (int j = 0; j < this.nCol; j++) {
/*  325 */         this.values[i][j] = -this.values[i][j];
/*      */       }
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
/*      */   public final void negate(GMatrix m1) {
/*  338 */     if (this.nRow != m1.nRow || this.nCol != m1.nCol) {
/*  339 */       throw new MismatchedSizeException(
/*  340 */           VecMathI18N.getString("GMatrix13"));
/*      */     }
/*  342 */     for (int i = 0; i < this.nRow; i++) {
/*  343 */       for (int j = 0; j < this.nCol; j++) {
/*  344 */         this.values[i][j] = -m1.values[i][j];
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setIdentity() {
/*      */     int l;
/*      */     int i;
/*  355 */     for (i = 0; i < this.nRow; i++) {
/*  356 */       for (int j = 0; j < this.nCol; j++) {
/*  357 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  362 */     if (this.nRow < this.nCol) {
/*  363 */       l = this.nRow;
/*      */     } else {
/*  365 */       l = this.nCol;
/*      */     } 
/*  367 */     for (i = 0; i < l; i++) {
/*  368 */       this.values[i][i] = 1.0D;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setZero() {
/*  378 */     for (int i = 0; i < this.nRow; i++) {
/*  379 */       for (int j = 0; j < this.nCol; j++) {
/*  380 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void identityMinus() {
/*      */     int l;
/*      */     int i;
/*  393 */     for (i = 0; i < this.nRow; i++) {
/*  394 */       for (int j = 0; j < this.nCol; j++) {
/*  395 */         this.values[i][j] = -this.values[i][j];
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  400 */     if (this.nRow < this.nCol) {
/*  401 */       l = this.nRow;
/*      */     } else {
/*  403 */       l = this.nCol;
/*      */     } 
/*  405 */     for (i = 0; i < l; i++) {
/*  406 */       this.values[i][i] = this.values[i][i] + 1.0D;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert() {
/*  416 */     invertGeneral(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void invert(GMatrix m1) {
/*  426 */     invertGeneral(m1);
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
/*      */   public final void copySubMatrix(int rowSource, int colSource, int numRow, int numCol, int rowDest, int colDest, GMatrix target) {
/*  451 */     if (this != target) {
/*  452 */       for (int i = 0; i < numRow; i++) {
/*  453 */         for (int j = 0; j < numCol; j++) {
/*  454 */           target.values[rowDest + i][colDest + j] = this.values[rowSource + i][colSource + j];
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/*  459 */       double[][] tmp = new double[numRow][numCol]; int i;
/*  460 */       for (i = 0; i < numRow; i++) {
/*  461 */         for (int j = 0; j < numCol; j++) {
/*  462 */           tmp[i][j] = this.values[rowSource + i][colSource + j];
/*      */         }
/*      */       } 
/*  465 */       for (i = 0; i < numRow; i++) {
/*  466 */         for (int j = 0; j < numCol; j++) {
/*  467 */           target.values[rowDest + i][colDest + j] = tmp[i][j];
/*      */         }
/*      */       } 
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
/*      */   public final void setSize(int nRow, int nCol) {
/*      */     int maxRow, maxCol;
/*  482 */     double[][] tmp = new double[nRow][nCol];
/*      */ 
/*      */     
/*  485 */     if (this.nRow < nRow) {
/*  486 */       maxRow = this.nRow;
/*      */     } else {
/*  488 */       maxRow = nRow;
/*      */     } 
/*  490 */     if (this.nCol < nCol) {
/*  491 */       maxCol = this.nCol;
/*      */     } else {
/*  493 */       maxCol = nCol;
/*      */     } 
/*  495 */     for (int i = 0; i < maxRow; i++) {
/*  496 */       for (int j = 0; j < maxCol; j++) {
/*  497 */         tmp[i][j] = this.values[i][j];
/*      */       }
/*      */     } 
/*      */     
/*  501 */     this.nRow = nRow;
/*  502 */     this.nCol = nCol;
/*      */     
/*  504 */     this.values = tmp;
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
/*      */   public final void set(double[] matrix) {
/*  519 */     for (int i = 0; i < this.nRow; i++) {
/*  520 */       for (int j = 0; j < this.nCol; j++) {
/*  521 */         this.values[i][j] = matrix[this.nCol * i + j];
/*      */       }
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
/*      */   public final void set(Matrix3f m1) {
/*  534 */     if (this.nCol < 3 || this.nRow < 3) {
/*  535 */       this.nCol = 3;
/*  536 */       this.nRow = 3;
/*  537 */       this.values = new double[this.nRow][this.nCol];
/*      */     } 
/*      */     
/*  540 */     this.values[0][0] = m1.m00;
/*  541 */     this.values[0][1] = m1.m01;
/*  542 */     this.values[0][2] = m1.m02;
/*      */     
/*  544 */     this.values[1][0] = m1.m10;
/*  545 */     this.values[1][1] = m1.m11;
/*  546 */     this.values[1][2] = m1.m12;
/*      */     
/*  548 */     this.values[2][0] = m1.m20;
/*  549 */     this.values[2][1] = m1.m21;
/*  550 */     this.values[2][2] = m1.m22;
/*      */     
/*  552 */     for (int i = 3; i < this.nRow; i++) {
/*  553 */       for (int j = 3; j < this.nCol; j++) {
/*  554 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix3d m1) {
/*  565 */     if (this.nRow < 3 || this.nCol < 3) {
/*  566 */       this.values = new double[3][3];
/*  567 */       this.nRow = 3;
/*  568 */       this.nCol = 3;
/*      */     } 
/*      */     
/*  571 */     this.values[0][0] = m1.m00;
/*  572 */     this.values[0][1] = m1.m01;
/*  573 */     this.values[0][2] = m1.m02;
/*      */     
/*  575 */     this.values[1][0] = m1.m10;
/*  576 */     this.values[1][1] = m1.m11;
/*  577 */     this.values[1][2] = m1.m12;
/*      */     
/*  579 */     this.values[2][0] = m1.m20;
/*  580 */     this.values[2][1] = m1.m21;
/*  581 */     this.values[2][2] = m1.m22;
/*      */     
/*  583 */     for (int i = 3; i < this.nRow; i++) {
/*  584 */       for (int j = 3; j < this.nCol; j++) {
/*  585 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4f m1) {
/*  597 */     if (this.nRow < 4 || this.nCol < 4) {
/*  598 */       this.values = new double[4][4];
/*  599 */       this.nRow = 4;
/*  600 */       this.nCol = 4;
/*      */     } 
/*      */     
/*  603 */     this.values[0][0] = m1.m00;
/*  604 */     this.values[0][1] = m1.m01;
/*  605 */     this.values[0][2] = m1.m02;
/*  606 */     this.values[0][3] = m1.m03;
/*      */     
/*  608 */     this.values[1][0] = m1.m10;
/*  609 */     this.values[1][1] = m1.m11;
/*  610 */     this.values[1][2] = m1.m12;
/*  611 */     this.values[1][3] = m1.m13;
/*      */     
/*  613 */     this.values[2][0] = m1.m20;
/*  614 */     this.values[2][1] = m1.m21;
/*  615 */     this.values[2][2] = m1.m22;
/*  616 */     this.values[2][3] = m1.m23;
/*      */     
/*  618 */     this.values[3][0] = m1.m30;
/*  619 */     this.values[3][1] = m1.m31;
/*  620 */     this.values[3][2] = m1.m32;
/*  621 */     this.values[3][3] = m1.m33;
/*      */     
/*  623 */     for (int i = 4; i < this.nRow; i++) {
/*  624 */       for (int j = 4; j < this.nCol; j++) {
/*  625 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void set(Matrix4d m1) {
/*  636 */     if (this.nRow < 4 || this.nCol < 4) {
/*  637 */       this.values = new double[4][4];
/*  638 */       this.nRow = 4;
/*  639 */       this.nCol = 4;
/*      */     } 
/*      */     
/*  642 */     this.values[0][0] = m1.m00;
/*  643 */     this.values[0][1] = m1.m01;
/*  644 */     this.values[0][2] = m1.m02;
/*  645 */     this.values[0][3] = m1.m03;
/*      */     
/*  647 */     this.values[1][0] = m1.m10;
/*  648 */     this.values[1][1] = m1.m11;
/*  649 */     this.values[1][2] = m1.m12;
/*  650 */     this.values[1][3] = m1.m13;
/*      */     
/*  652 */     this.values[2][0] = m1.m20;
/*  653 */     this.values[2][1] = m1.m21;
/*  654 */     this.values[2][2] = m1.m22;
/*  655 */     this.values[2][3] = m1.m23;
/*      */     
/*  657 */     this.values[3][0] = m1.m30;
/*  658 */     this.values[3][1] = m1.m31;
/*  659 */     this.values[3][2] = m1.m32;
/*  660 */     this.values[3][3] = m1.m33;
/*      */     
/*  662 */     for (int i = 4; i < this.nRow; i++) {
/*  663 */       for (int j = 4; j < this.nCol; j++) {
/*  664 */         this.values[i][j] = 0.0D;
/*      */       }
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
/*      */   public final void set(GMatrix m1) {
/*  677 */     if (this.nRow < m1.nRow || this.nCol < m1.nCol) {
/*  678 */       this.nRow = m1.nRow;
/*  679 */       this.nCol = m1.nCol;
/*  680 */       this.values = new double[this.nRow][this.nCol];
/*      */     } 
/*      */     int i;
/*  683 */     for (i = 0; i < Math.min(this.nRow, m1.nRow); i++) {
/*  684 */       for (int j = 0; j < Math.min(this.nCol, m1.nCol); j++) {
/*  685 */         this.values[i][j] = m1.values[i][j];
/*      */       }
/*      */     } 
/*      */     
/*  689 */     for (i = m1.nRow; i < this.nRow; i++) {
/*  690 */       for (int j = m1.nCol; j < this.nCol; j++) {
/*  691 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getNumRow() {
/*  702 */     return this.nRow;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getNumCol() {
/*  711 */     return this.nCol;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getElement(int row, int column) {
/*  722 */     return this.values[row][column];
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
/*      */   public final void setElement(int row, int column, double value) {
/*  734 */     this.values[row][column] = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, double[] array) {
/*  744 */     for (int i = 0; i < this.nCol; i++) {
/*  745 */       array[i] = this.values[row][i];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getRow(int row, GVector vector) {
/*  756 */     if (vector.getSize() < this.nCol) {
/*  757 */       vector.setSize(this.nCol);
/*      */     }
/*  759 */     for (int i = 0; i < this.nCol; i++) {
/*  760 */       vector.values[i] = this.values[row][i];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void getColumn(int col, double[] array) {
/*  771 */     for (int i = 0; i < this.nRow; i++) {
/*  772 */       array[i] = this.values[i][col];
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
/*      */   public final void getColumn(int col, GVector vector) {
/*  784 */     if (vector.getSize() < this.nRow) {
/*  785 */       vector.setSize(this.nRow);
/*      */     }
/*  787 */     for (int i = 0; i < this.nRow; i++) {
/*  788 */       vector.values[i] = this.values[i][col];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void get(Matrix3d m1) {
/*  799 */     if (this.nRow < 3 || this.nCol < 3) {
/*  800 */       m1.setZero();
/*  801 */       if (this.nCol > 0) {
/*  802 */         if (this.nRow > 0) {
/*  803 */           m1.m00 = this.values[0][0];
/*  804 */           if (this.nRow > 1) {
/*  805 */             m1.m10 = this.values[1][0];
/*  806 */             if (this.nRow > 2) {
/*  807 */               m1.m20 = this.values[2][0];
/*      */             }
/*      */           } 
/*      */         } 
/*  811 */         if (this.nCol > 1) {
/*  812 */           if (this.nRow > 0) {
/*  813 */             m1.m01 = this.values[0][1];
/*  814 */             if (this.nRow > 1) {
/*  815 */               m1.m11 = this.values[1][1];
/*  816 */               if (this.nRow > 2) {
/*  817 */                 m1.m21 = this.values[2][1];
/*      */               }
/*      */             } 
/*      */           } 
/*  821 */           if (this.nCol > 2 && 
/*  822 */             this.nRow > 0) {
/*  823 */             m1.m02 = this.values[0][2];
/*  824 */             if (this.nRow > 1) {
/*  825 */               m1.m12 = this.values[1][2];
/*  826 */               if (this.nRow > 2) {
/*  827 */                 m1.m22 = this.values[2][2];
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/*  835 */       m1.m00 = this.values[0][0];
/*  836 */       m1.m01 = this.values[0][1];
/*  837 */       m1.m02 = this.values[0][2];
/*      */       
/*  839 */       m1.m10 = this.values[1][0];
/*  840 */       m1.m11 = this.values[1][1];
/*  841 */       m1.m12 = this.values[1][2];
/*      */       
/*  843 */       m1.m20 = this.values[2][0];
/*  844 */       m1.m21 = this.values[2][1];
/*  845 */       m1.m22 = this.values[2][2];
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
/*      */   public final void get(Matrix3f m1) {
/*  857 */     if (this.nRow < 3 || this.nCol < 3) {
/*  858 */       m1.setZero();
/*  859 */       if (this.nCol > 0) {
/*  860 */         if (this.nRow > 0) {
/*  861 */           m1.m00 = (float)this.values[0][0];
/*  862 */           if (this.nRow > 1) {
/*  863 */             m1.m10 = (float)this.values[1][0];
/*  864 */             if (this.nRow > 2) {
/*  865 */               m1.m20 = (float)this.values[2][0];
/*      */             }
/*      */           } 
/*      */         } 
/*  869 */         if (this.nCol > 1) {
/*  870 */           if (this.nRow > 0) {
/*  871 */             m1.m01 = (float)this.values[0][1];
/*  872 */             if (this.nRow > 1) {
/*  873 */               m1.m11 = (float)this.values[1][1];
/*  874 */               if (this.nRow > 2) {
/*  875 */                 m1.m21 = (float)this.values[2][1];
/*      */               }
/*      */             } 
/*      */           } 
/*  879 */           if (this.nCol > 2 && 
/*  880 */             this.nRow > 0) {
/*  881 */             m1.m02 = (float)this.values[0][2];
/*  882 */             if (this.nRow > 1) {
/*  883 */               m1.m12 = (float)this.values[1][2];
/*  884 */               if (this.nRow > 2) {
/*  885 */                 m1.m22 = (float)this.values[2][2];
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/*  893 */       m1.m00 = (float)this.values[0][0];
/*  894 */       m1.m01 = (float)this.values[0][1];
/*  895 */       m1.m02 = (float)this.values[0][2];
/*      */       
/*  897 */       m1.m10 = (float)this.values[1][0];
/*  898 */       m1.m11 = (float)this.values[1][1];
/*  899 */       m1.m12 = (float)this.values[1][2];
/*      */       
/*  901 */       m1.m20 = (float)this.values[2][0];
/*  902 */       m1.m21 = (float)this.values[2][1];
/*  903 */       m1.m22 = (float)this.values[2][2];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void get(Matrix4d m1) {
/*  914 */     if (this.nRow < 4 || this.nCol < 4) {
/*  915 */       m1.setZero();
/*  916 */       if (this.nCol > 0) {
/*  917 */         if (this.nRow > 0) {
/*  918 */           m1.m00 = this.values[0][0];
/*  919 */           if (this.nRow > 1) {
/*  920 */             m1.m10 = this.values[1][0];
/*  921 */             if (this.nRow > 2) {
/*  922 */               m1.m20 = this.values[2][0];
/*  923 */               if (this.nRow > 3) {
/*  924 */                 m1.m30 = this.values[3][0];
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*  929 */         if (this.nCol > 1) {
/*  930 */           if (this.nRow > 0) {
/*  931 */             m1.m01 = this.values[0][1];
/*  932 */             if (this.nRow > 1) {
/*  933 */               m1.m11 = this.values[1][1];
/*  934 */               if (this.nRow > 2) {
/*  935 */                 m1.m21 = this.values[2][1];
/*  936 */                 if (this.nRow > 3) {
/*  937 */                   m1.m31 = this.values[3][1];
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*  942 */           if (this.nCol > 2) {
/*  943 */             if (this.nRow > 0) {
/*  944 */               m1.m02 = this.values[0][2];
/*  945 */               if (this.nRow > 1) {
/*  946 */                 m1.m12 = this.values[1][2];
/*  947 */                 if (this.nRow > 2) {
/*  948 */                   m1.m22 = this.values[2][2];
/*  949 */                   if (this.nRow > 3) {
/*  950 */                     m1.m32 = this.values[3][2];
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             } 
/*  955 */             if (this.nCol > 3 && 
/*  956 */               this.nRow > 0) {
/*  957 */               m1.m03 = this.values[0][3];
/*  958 */               if (this.nRow > 1) {
/*  959 */                 m1.m13 = this.values[1][3];
/*  960 */                 if (this.nRow > 2) {
/*  961 */                   m1.m23 = this.values[2][3];
/*  962 */                   if (this.nRow > 3) {
/*  963 */                     m1.m33 = this.values[3][3];
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/*  973 */       m1.m00 = this.values[0][0];
/*  974 */       m1.m01 = this.values[0][1];
/*  975 */       m1.m02 = this.values[0][2];
/*  976 */       m1.m03 = this.values[0][3];
/*      */       
/*  978 */       m1.m10 = this.values[1][0];
/*  979 */       m1.m11 = this.values[1][1];
/*  980 */       m1.m12 = this.values[1][2];
/*  981 */       m1.m13 = this.values[1][3];
/*      */       
/*  983 */       m1.m20 = this.values[2][0];
/*  984 */       m1.m21 = this.values[2][1];
/*  985 */       m1.m22 = this.values[2][2];
/*  986 */       m1.m23 = this.values[2][3];
/*      */       
/*  988 */       m1.m30 = this.values[3][0];
/*  989 */       m1.m31 = this.values[3][1];
/*  990 */       m1.m32 = this.values[3][2];
/*  991 */       m1.m33 = this.values[3][3];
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
/*      */   public final void get(Matrix4f m1) {
/* 1004 */     if (this.nRow < 4 || this.nCol < 4) {
/* 1005 */       m1.setZero();
/* 1006 */       if (this.nCol > 0) {
/* 1007 */         if (this.nRow > 0) {
/* 1008 */           m1.m00 = (float)this.values[0][0];
/* 1009 */           if (this.nRow > 1) {
/* 1010 */             m1.m10 = (float)this.values[1][0];
/* 1011 */             if (this.nRow > 2) {
/* 1012 */               m1.m20 = (float)this.values[2][0];
/* 1013 */               if (this.nRow > 3) {
/* 1014 */                 m1.m30 = (float)this.values[3][0];
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/* 1019 */         if (this.nCol > 1) {
/* 1020 */           if (this.nRow > 0) {
/* 1021 */             m1.m01 = (float)this.values[0][1];
/* 1022 */             if (this.nRow > 1) {
/* 1023 */               m1.m11 = (float)this.values[1][1];
/* 1024 */               if (this.nRow > 2) {
/* 1025 */                 m1.m21 = (float)this.values[2][1];
/* 1026 */                 if (this.nRow > 3) {
/* 1027 */                   m1.m31 = (float)this.values[3][1];
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/* 1032 */           if (this.nCol > 2) {
/* 1033 */             if (this.nRow > 0) {
/* 1034 */               m1.m02 = (float)this.values[0][2];
/* 1035 */               if (this.nRow > 1) {
/* 1036 */                 m1.m12 = (float)this.values[1][2];
/* 1037 */                 if (this.nRow > 2) {
/* 1038 */                   m1.m22 = (float)this.values[2][2];
/* 1039 */                   if (this.nRow > 3) {
/* 1040 */                     m1.m32 = (float)this.values[3][2];
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             } 
/* 1045 */             if (this.nCol > 3 && 
/* 1046 */               this.nRow > 0) {
/* 1047 */               m1.m03 = (float)this.values[0][3];
/* 1048 */               if (this.nRow > 1) {
/* 1049 */                 m1.m13 = (float)this.values[1][3];
/* 1050 */                 if (this.nRow > 2) {
/* 1051 */                   m1.m23 = (float)this.values[2][3];
/* 1052 */                   if (this.nRow > 3) {
/* 1053 */                     m1.m33 = (float)this.values[3][3];
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/* 1063 */       m1.m00 = (float)this.values[0][0];
/* 1064 */       m1.m01 = (float)this.values[0][1];
/* 1065 */       m1.m02 = (float)this.values[0][2];
/* 1066 */       m1.m03 = (float)this.values[0][3];
/*      */       
/* 1068 */       m1.m10 = (float)this.values[1][0];
/* 1069 */       m1.m11 = (float)this.values[1][1];
/* 1070 */       m1.m12 = (float)this.values[1][2];
/* 1071 */       m1.m13 = (float)this.values[1][3];
/*      */       
/* 1073 */       m1.m20 = (float)this.values[2][0];
/* 1074 */       m1.m21 = (float)this.values[2][1];
/* 1075 */       m1.m22 = (float)this.values[2][2];
/* 1076 */       m1.m23 = (float)this.values[2][3];
/*      */       
/* 1078 */       m1.m30 = (float)this.values[3][0];
/* 1079 */       m1.m31 = (float)this.values[3][1];
/* 1080 */       m1.m32 = (float)this.values[3][2];
/* 1081 */       m1.m33 = (float)this.values[3][3];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void get(GMatrix m1) {
/*      */     int nc;
/*      */     int nr;
/* 1094 */     if (this.nCol < m1.nCol) {
/* 1095 */       nc = this.nCol;
/*      */     } else {
/* 1097 */       nc = m1.nCol;
/*      */     } 
/* 1099 */     if (this.nRow < m1.nRow) {
/* 1100 */       nr = this.nRow;
/*      */     } else {
/* 1102 */       nr = m1.nRow;
/*      */     }  int i;
/* 1104 */     for (i = 0; i < nr; i++) {
/* 1105 */       for (int k = 0; k < nc; k++) {
/* 1106 */         m1.values[i][k] = this.values[i][k];
/*      */       }
/*      */     } 
/* 1109 */     for (i = nr; i < m1.nRow; i++) {
/* 1110 */       for (int k = 0; k < m1.nCol; k++) {
/* 1111 */         m1.values[i][k] = 0.0D;
/*      */       }
/*      */     } 
/* 1114 */     for (int j = nc; j < m1.nCol; j++) {
/* 1115 */       for (i = 0; i < nr; i++) {
/* 1116 */         m1.values[i][j] = 0.0D;
/*      */       }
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
/*      */   public final void setRow(int row, double[] array) {
/* 1130 */     for (int i = 0; i < this.nCol; i++) {
/* 1131 */       this.values[row][i] = array[i];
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
/*      */   public final void setRow(int row, GVector vector) {
/* 1144 */     for (int i = 0; i < this.nCol; i++) {
/* 1145 */       this.values[row][i] = vector.values[i];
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
/*      */   public final void setColumn(int col, double[] array) {
/* 1158 */     for (int i = 0; i < this.nRow; i++) {
/* 1159 */       this.values[i][col] = array[i];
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
/*      */   public final void setColumn(int col, GVector vector) {
/* 1172 */     for (int i = 0; i < this.nRow; i++) {
/* 1173 */       this.values[i][col] = vector.values[i];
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
/*      */   public final void mulTransposeBoth(GMatrix m1, GMatrix m2) {
/* 1188 */     if (m1.nRow != m2.nCol || this.nRow != m1.nCol || this.nCol != m2.nRow) {
/* 1189 */       throw new MismatchedSizeException(
/* 1190 */           VecMathI18N.getString("GMatrix14"));
/*      */     }
/* 1192 */     if (m1 == this || m2 == this) {
/* 1193 */       double[][] tmp = new double[this.nRow][this.nCol];
/* 1194 */       for (int i = 0; i < this.nRow; i++) {
/* 1195 */         for (int j = 0; j < this.nCol; j++) {
/* 1196 */           tmp[i][j] = 0.0D;
/* 1197 */           for (int k = 0; k < m1.nRow; k++) {
/* 1198 */             tmp[i][j] = tmp[i][j] + m1.values[k][i] * m2.values[j][k];
/*      */           }
/*      */         } 
/*      */       } 
/* 1202 */       this.values = tmp;
/*      */     } else {
/* 1204 */       for (int i = 0; i < this.nRow; i++) {
/* 1205 */         for (int j = 0; j < this.nCol; j++) {
/* 1206 */           this.values[i][j] = 0.0D;
/* 1207 */           for (int k = 0; k < m1.nRow; k++) {
/* 1208 */             this.values[i][j] = this.values[i][j] + m1.values[k][i] * m2.values[j][k];
/*      */           }
/*      */         } 
/*      */       } 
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
/*      */   public final void mulTransposeRight(GMatrix m1, GMatrix m2) {
/* 1225 */     if (m1.nCol != m2.nCol || this.nCol != m2.nRow || this.nRow != m1.nRow) {
/* 1226 */       throw new MismatchedSizeException(
/* 1227 */           VecMathI18N.getString("GMatrix15"));
/*      */     }
/* 1229 */     if (m1 == this || m2 == this) {
/* 1230 */       double[][] tmp = new double[this.nRow][this.nCol];
/* 1231 */       for (int i = 0; i < this.nRow; i++) {
/* 1232 */         for (int j = 0; j < this.nCol; j++) {
/* 1233 */           tmp[i][j] = 0.0D;
/* 1234 */           for (int k = 0; k < m1.nCol; k++) {
/* 1235 */             tmp[i][j] = tmp[i][j] + m1.values[i][k] * m2.values[j][k];
/*      */           }
/*      */         } 
/*      */       } 
/* 1239 */       this.values = tmp;
/*      */     } else {
/* 1241 */       for (int i = 0; i < this.nRow; i++) {
/* 1242 */         for (int j = 0; j < this.nCol; j++) {
/* 1243 */           this.values[i][j] = 0.0D;
/* 1244 */           for (int k = 0; k < m1.nCol; k++) {
/* 1245 */             this.values[i][j] = this.values[i][j] + m1.values[i][k] * m2.values[j][k];
/*      */           }
/*      */         } 
/*      */       } 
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
/*      */   public final void mulTransposeLeft(GMatrix m1, GMatrix m2) {
/* 1264 */     if (m1.nRow != m2.nRow || this.nCol != m2.nCol || this.nRow != m1.nCol) {
/* 1265 */       throw new MismatchedSizeException(
/* 1266 */           VecMathI18N.getString("GMatrix16"));
/*      */     }
/* 1268 */     if (m1 == this || m2 == this) {
/* 1269 */       double[][] tmp = new double[this.nRow][this.nCol];
/* 1270 */       for (int i = 0; i < this.nRow; i++) {
/* 1271 */         for (int j = 0; j < this.nCol; j++) {
/* 1272 */           tmp[i][j] = 0.0D;
/* 1273 */           for (int k = 0; k < m1.nRow; k++) {
/* 1274 */             tmp[i][j] = tmp[i][j] + m1.values[k][i] * m2.values[k][j];
/*      */           }
/*      */         } 
/*      */       } 
/* 1278 */       this.values = tmp;
/*      */     } else {
/* 1280 */       for (int i = 0; i < this.nRow; i++) {
/* 1281 */         for (int j = 0; j < this.nCol; j++) {
/* 1282 */           this.values[i][j] = 0.0D;
/* 1283 */           for (int k = 0; k < m1.nRow; k++) {
/* 1284 */             this.values[i][j] = this.values[i][j] + m1.values[k][i] * m2.values[k][j];
/*      */           }
/*      */         } 
/*      */       } 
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
/*      */   public final void transpose() {
/* 1299 */     if (this.nRow != this.nCol) {
/*      */       
/* 1301 */       int i = this.nRow;
/* 1302 */       this.nRow = this.nCol;
/* 1303 */       this.nCol = i;
/* 1304 */       double[][] tmp = new double[this.nRow][this.nCol];
/* 1305 */       for (i = 0; i < this.nRow; i++) {
/* 1306 */         for (int j = 0; j < this.nCol; j++) {
/* 1307 */           tmp[i][j] = this.values[j][i];
/*      */         }
/*      */       } 
/* 1310 */       this.values = tmp;
/*      */     } else {
/*      */       
/* 1313 */       for (int i = 0; i < this.nRow; i++) {
/* 1314 */         for (int j = 0; j < i; j++) {
/* 1315 */           double swap = this.values[i][j];
/* 1316 */           this.values[i][j] = this.values[j][i];
/* 1317 */           this.values[j][i] = swap;
/*      */         } 
/*      */       } 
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
/*      */   public final void transpose(GMatrix m1) {
/* 1331 */     if (this.nRow != m1.nCol || this.nCol != m1.nRow) {
/* 1332 */       throw new MismatchedSizeException(
/* 1333 */           VecMathI18N.getString("GMatrix17"));
/*      */     }
/* 1335 */     if (m1 != this) {
/* 1336 */       for (int i = 0; i < this.nRow; i++) {
/* 1337 */         for (int j = 0; j < this.nCol; j++) {
/* 1338 */           this.values[i][j] = m1.values[j][i];
/*      */         }
/*      */       } 
/*      */     } else {
/* 1342 */       transpose();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/* 1352 */     StringBuffer buffer = new StringBuffer(this.nRow * this.nCol * 8);
/*      */ 
/*      */ 
/*      */     
/* 1356 */     for (int i = 0; i < this.nRow; i++) {
/* 1357 */       for (int j = 0; j < this.nCol; j++) {
/* 1358 */         buffer.append(this.values[i][j]).append(" ");
/*      */       }
/* 1360 */       buffer.append("\n");
/*      */     } 
/*      */     
/* 1363 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkMatrix(GMatrix m) {
/* 1370 */     for (int i = 0; i < m.nRow; i++) {
/* 1371 */       for (int j = 0; j < m.nCol; j++) {
/* 1372 */         if (Math.abs(m.values[i][j]) < 1.0E-10D) {
/* 1373 */           System.out.print(" 0.0     ");
/*      */         } else {
/* 1375 */           System.out.print(" " + m.values[i][j]);
/*      */         } 
/*      */       } 
/* 1378 */       System.out.print("\n");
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
/*      */   public int hashCode() {
/* 1393 */     long bits = 1L;
/*      */     
/* 1395 */     bits = 31L * bits + this.nRow;
/* 1396 */     bits = 31L * bits + this.nCol;
/*      */     
/* 1398 */     for (int i = 0; i < this.nRow; i++) {
/* 1399 */       for (int j = 0; j < this.nCol; j++) {
/* 1400 */         bits = 31L * bits + VecMathUtil.doubleToLongBits(this.values[i][j]);
/*      */       }
/*      */     } 
/*      */     
/* 1404 */     return (int)(bits ^ bits >> 32L);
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
/*      */   public boolean equals(GMatrix m1) {
/*      */     try {
/* 1419 */       if (this.nRow != m1.nRow || this.nCol != m1.nCol) {
/* 1420 */         return false;
/*      */       }
/* 1422 */       for (int i = 0; i < this.nRow; i++) {
/* 1423 */         for (int j = 0; j < this.nCol; j++) {
/* 1424 */           if (this.values[i][j] != m1.values[i][j])
/* 1425 */             return false; 
/*      */         } 
/*      */       } 
/* 1428 */       return true;
/*      */     }
/* 1430 */     catch (NullPointerException e2) {
/* 1431 */       return false;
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
/*      */   public boolean equals(Object o1) {
/*      */     try {
/* 1445 */       GMatrix m2 = (GMatrix)o1;
/*      */       
/* 1447 */       if (this.nRow != m2.nRow || this.nCol != m2.nCol) {
/* 1448 */         return false;
/*      */       }
/* 1450 */       for (int i = 0; i < this.nRow; i++) {
/* 1451 */         for (int j = 0; j < this.nCol; j++) {
/* 1452 */           if (this.values[i][j] != m2.values[i][j])
/* 1453 */             return false; 
/*      */         } 
/*      */       } 
/* 1456 */       return true;
/*      */     }
/* 1458 */     catch (ClassCastException e1) {
/* 1459 */       return false;
/*      */     }
/* 1461 */     catch (NullPointerException e2) {
/* 1462 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean epsilonEquals(GMatrix m1, float epsilon) {
/* 1470 */     return epsilonEquals(m1, epsilon);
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
/*      */   public boolean epsilonEquals(GMatrix m1, double epsilon) {
/* 1486 */     if (this.nRow != m1.nRow || this.nCol != m1.nCol) {
/* 1487 */       return false;
/*      */     }
/* 1489 */     for (int i = 0; i < this.nRow; i++) {
/* 1490 */       for (int j = 0; j < this.nCol; j++) {
/* 1491 */         double diff = this.values[i][j] - m1.values[i][j];
/* 1492 */         if (((diff < 0.0D) ? -diff : diff) > epsilon)
/* 1493 */           return false; 
/*      */       } 
/*      */     } 
/* 1496 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double trace() {
/*      */     int l;
/* 1508 */     if (this.nRow < this.nCol) {
/* 1509 */       l = this.nRow;
/*      */     } else {
/* 1511 */       l = this.nCol;
/*      */     } 
/* 1513 */     double t = 0.0D;
/* 1514 */     for (int i = 0; i < l; i++) {
/* 1515 */       t += this.values[i][i];
/*      */     }
/* 1517 */     return t;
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
/*      */   public final int SVD(GMatrix U, GMatrix W, GMatrix V) {
/* 1539 */     if (this.nCol != V.nCol || this.nCol != V.nRow) {
/* 1540 */       throw new MismatchedSizeException(
/* 1541 */           VecMathI18N.getString("GMatrix18"));
/*      */     }
/*      */     
/* 1544 */     if (this.nRow != U.nRow || this.nRow != U.nCol) {
/* 1545 */       throw new MismatchedSizeException(
/* 1546 */           VecMathI18N.getString("GMatrix25"));
/*      */     }
/*      */     
/* 1549 */     if (this.nRow != W.nRow || this.nCol != W.nCol) {
/* 1550 */       throw new MismatchedSizeException(
/* 1551 */           VecMathI18N.getString("GMatrix26"));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1564 */     if (this.nRow == 2 && this.nCol == 2 && 
/* 1565 */       this.values[1][0] == 0.0D) {
/* 1566 */       U.setIdentity();
/* 1567 */       V.setIdentity();
/*      */       
/* 1569 */       if (this.values[0][1] == 0.0D) {
/* 1570 */         return 2;
/*      */       }
/*      */       
/* 1573 */       double[] sinl = new double[1];
/* 1574 */       double[] sinr = new double[1];
/* 1575 */       double[] cosl = new double[1];
/* 1576 */       double[] cosr = new double[1];
/* 1577 */       double[] single_values = new double[2];
/*      */       
/* 1579 */       single_values[0] = this.values[0][0];
/* 1580 */       single_values[1] = this.values[1][1];
/*      */       
/* 1582 */       compute_2X2(this.values[0][0], this.values[0][1], this.values[1][1], single_values, sinl, cosl, sinr, cosr, 0);
/*      */ 
/*      */       
/* 1585 */       update_u(0, U, cosl, sinl);
/* 1586 */       update_v(0, V, cosr, sinr);
/*      */       
/* 1588 */       return 2;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1593 */     return computeSVD(this, U, W, V);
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
/*      */   public final int LUD(GMatrix LU, GVector permutation) {
/* 1617 */     int size = LU.nRow * LU.nCol;
/* 1618 */     double[] temp = new double[size];
/* 1619 */     int[] even_row_exchange = new int[1];
/* 1620 */     int[] row_perm = new int[LU.nRow];
/*      */ 
/*      */     
/* 1623 */     if (this.nRow != this.nCol) {
/* 1624 */       throw new MismatchedSizeException(
/* 1625 */           VecMathI18N.getString("GMatrix19"));
/*      */     }
/*      */     
/* 1628 */     if (this.nRow != LU.nRow) {
/* 1629 */       throw new MismatchedSizeException(
/* 1630 */           VecMathI18N.getString("GMatrix27"));
/*      */     }
/*      */     
/* 1633 */     if (this.nCol != LU.nCol) {
/* 1634 */       throw new MismatchedSizeException(
/* 1635 */           VecMathI18N.getString("GMatrix27"));
/*      */     }
/*      */     
/* 1638 */     if (LU.nRow != permutation.getSize()) {
/* 1639 */       throw new MismatchedSizeException(
/* 1640 */           VecMathI18N.getString("GMatrix20"));
/*      */     }
/*      */     int i;
/* 1643 */     for (i = 0; i < this.nRow; i++) {
/* 1644 */       for (int j = 0; j < this.nCol; j++) {
/* 1645 */         temp[i * this.nCol + j] = this.values[i][j];
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1650 */     if (!luDecomposition(LU.nRow, temp, row_perm, even_row_exchange))
/*      */     {
/* 1652 */       throw new SingularMatrixException(
/* 1653 */           VecMathI18N.getString("GMatrix21"));
/*      */     }
/*      */     
/* 1656 */     for (i = 0; i < this.nRow; i++) {
/* 1657 */       for (int j = 0; j < this.nCol; j++) {
/* 1658 */         LU.values[i][j] = temp[i * this.nCol + j];
/*      */       }
/*      */     } 
/*      */     
/* 1662 */     for (i = 0; i < LU.nRow; i++) {
/* 1663 */       permutation.values[i] = row_perm[i];
/*      */     }
/*      */     
/* 1666 */     return even_row_exchange[0];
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
/*      */     int l;
/* 1678 */     if (this.nRow < this.nCol) {
/* 1679 */       l = this.nRow;
/*      */     } else {
/* 1681 */       l = this.nCol;
/*      */     }  int i;
/* 1683 */     for (i = 0; i < this.nRow; i++) {
/* 1684 */       for (int j = 0; j < this.nCol; j++) {
/* 1685 */         this.values[i][j] = 0.0D;
/*      */       }
/*      */     } 
/*      */     
/* 1689 */     for (i = 0; i < l; i++) {
/* 1690 */       this.values[i][i] = scale;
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
/*      */   final void invertGeneral(GMatrix m1) {
/* 1703 */     int size = m1.nRow * m1.nCol;
/* 1704 */     double[] temp = new double[size];
/* 1705 */     double[] result = new double[size];
/* 1706 */     int[] row_perm = new int[m1.nRow];
/* 1707 */     int[] even_row_exchange = new int[1];
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1712 */     if (m1.nRow != m1.nCol)
/*      */     {
/* 1714 */       throw new MismatchedSizeException(
/* 1715 */           VecMathI18N.getString("GMatrix22"));
/*      */     }
/*      */     
/*      */     int i;
/* 1719 */     for (i = 0; i < this.nRow; i++) {
/* 1720 */       for (int j = 0; j < this.nCol; j++) {
/* 1721 */         temp[i * this.nCol + j] = m1.values[i][j];
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1726 */     if (!luDecomposition(m1.nRow, temp, row_perm, even_row_exchange))
/*      */     {
/* 1728 */       throw new SingularMatrixException(
/* 1729 */           VecMathI18N.getString("GMatrix21"));
/*      */     }
/*      */ 
/*      */     
/* 1733 */     for (i = 0; i < size; i++) {
/* 1734 */       result[i] = 0.0D;
/*      */     }
/* 1736 */     for (i = 0; i < this.nCol; i++) {
/* 1737 */       result[i + i * this.nCol] = 1.0D;
/*      */     }
/* 1739 */     luBacksubstitution(m1.nRow, temp, row_perm, result);
/*      */     
/* 1741 */     for (i = 0; i < this.nRow; i++) {
/* 1742 */       for (int j = 0; j < this.nCol; j++) {
/* 1743 */         this.values[i][j] = result[i * this.nCol + j];
/*      */       }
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static boolean luDecomposition(int dim, double[] matrix0, int[] row_perm, int[] even_row_xchg) {
/* 1768 */     double[] row_scale = new double[dim];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1775 */     int ptr = 0;
/* 1776 */     int rs = 0;
/* 1777 */     even_row_xchg[0] = 1;
/*      */ 
/*      */     
/* 1780 */     int i = dim;
/* 1781 */     while (i-- != 0) {
/* 1782 */       double big = 0.0D;
/*      */ 
/*      */       
/* 1785 */       int k = dim;
/* 1786 */       while (k-- != 0) {
/* 1787 */         double temp = matrix0[ptr++];
/* 1788 */         temp = Math.abs(temp);
/* 1789 */         if (temp > big) {
/* 1790 */           big = temp;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1795 */       if (big == 0.0D) {
/* 1796 */         return false;
/*      */       }
/* 1798 */       row_scale[rs++] = 1.0D / big;
/*      */     } 
/*      */ 
/*      */     
/* 1802 */     int mtx = 0;
/* 1803 */     for (int j = 0; j < dim; j++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1809 */       for (i = 0; i < j; i++) {
/* 1810 */         int target = mtx + dim * i + j;
/* 1811 */         double sum = matrix0[target];
/* 1812 */         int k = i;
/* 1813 */         int p1 = mtx + dim * i;
/* 1814 */         int p2 = mtx + j;
/* 1815 */         while (k-- != 0) {
/* 1816 */           sum -= matrix0[p1] * matrix0[p2];
/* 1817 */           p1++;
/* 1818 */           p2 += dim;
/*      */         } 
/* 1820 */         matrix0[target] = sum;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1825 */       double big = 0.0D;
/* 1826 */       int imax = -1;
/* 1827 */       for (i = j; i < dim; i++) {
/* 1828 */         int target = mtx + dim * i + j;
/* 1829 */         double sum = matrix0[target];
/* 1830 */         int k = j;
/* 1831 */         int p1 = mtx + dim * i;
/* 1832 */         int p2 = mtx + j;
/* 1833 */         while (k-- != 0) {
/* 1834 */           sum -= matrix0[p1] * matrix0[p2];
/* 1835 */           p1++;
/* 1836 */           p2 += dim;
/*      */         } 
/* 1838 */         matrix0[target] = sum;
/*      */         
/*      */         double temp;
/* 1841 */         if ((temp = row_scale[i] * Math.abs(sum)) >= big) {
/* 1842 */           big = temp;
/* 1843 */           imax = i;
/*      */         } 
/*      */       } 
/*      */       
/* 1847 */       if (imax < 0) {
/* 1848 */         throw new RuntimeException(VecMathI18N.getString("GMatrix24"));
/*      */       }
/*      */ 
/*      */       
/* 1852 */       if (j != imax) {
/*      */         
/* 1854 */         int k = dim;
/* 1855 */         int p1 = mtx + dim * imax;
/* 1856 */         int p2 = mtx + dim * j;
/* 1857 */         while (k-- != 0) {
/* 1858 */           double temp = matrix0[p1];
/* 1859 */           matrix0[p1++] = matrix0[p2];
/* 1860 */           matrix0[p2++] = temp;
/*      */         } 
/*      */ 
/*      */         
/* 1864 */         row_scale[imax] = row_scale[j];
/* 1865 */         even_row_xchg[0] = -even_row_xchg[0];
/*      */       } 
/*      */ 
/*      */       
/* 1869 */       row_perm[j] = imax;
/*      */ 
/*      */       
/* 1872 */       if (matrix0[mtx + dim * j + j] == 0.0D) {
/* 1873 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1877 */       if (j != dim - 1) {
/* 1878 */         double temp = 1.0D / matrix0[mtx + dim * j + j];
/* 1879 */         int target = mtx + dim * (j + 1) + j;
/* 1880 */         i = dim - 1 - j;
/* 1881 */         while (i-- != 0) {
/* 1882 */           matrix0[target] = matrix0[target] * temp;
/* 1883 */           target += dim;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1889 */     return true;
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
/*      */   
/*      */   static void luBacksubstitution(int dim, double[] matrix1, int[] row_perm, double[] matrix2) {
/* 1920 */     int rp = 0;
/*      */ 
/*      */     
/* 1923 */     for (int k = 0; k < dim; k++) {
/*      */       
/* 1925 */       int cv = k;
/* 1926 */       int ii = -1;
/*      */       
/*      */       int i;
/* 1929 */       for (i = 0; i < dim; i++) {
/*      */ 
/*      */         
/* 1932 */         int ip = row_perm[rp + i];
/* 1933 */         double sum = matrix2[cv + dim * ip];
/* 1934 */         matrix2[cv + dim * ip] = matrix2[cv + dim * i];
/* 1935 */         if (ii >= 0) {
/*      */           
/* 1937 */           int rv = i * dim;
/* 1938 */           for (int j = ii; j <= i - 1; j++) {
/* 1939 */             sum -= matrix1[rv + j] * matrix2[cv + dim * j];
/*      */           }
/*      */         }
/* 1942 */         else if (sum != 0.0D) {
/* 1943 */           ii = i;
/*      */         } 
/* 1945 */         matrix2[cv + dim * i] = sum;
/*      */       } 
/*      */ 
/*      */       
/* 1949 */       for (i = 0; i < dim; i++) {
/* 1950 */         int ri = dim - 1 - i;
/* 1951 */         int rv = dim * ri;
/* 1952 */         double tt = 0.0D;
/* 1953 */         for (int j = 1; j <= i; j++) {
/* 1954 */           tt += matrix1[rv + dim - j] * matrix2[cv + dim * (dim - j)];
/*      */         }
/* 1956 */         matrix2[cv + dim * ri] = (matrix2[cv + dim * ri] - tt) / matrix1[rv + ri];
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static int computeSVD(GMatrix mat, GMatrix U, GMatrix W, GMatrix V) {
/*      */     int eLength, sLength, vecLength;
/* 1969 */     GMatrix tmp = new GMatrix(mat.nRow, mat.nCol);
/* 1970 */     GMatrix u = new GMatrix(mat.nRow, mat.nCol);
/* 1971 */     GMatrix v = new GMatrix(mat.nRow, mat.nCol);
/* 1972 */     GMatrix m = new GMatrix(mat);
/*      */ 
/*      */     
/* 1975 */     if (m.nRow >= m.nCol) {
/* 1976 */       sLength = m.nCol;
/* 1977 */       eLength = m.nCol - 1;
/*      */     } else {
/* 1979 */       sLength = m.nRow;
/* 1980 */       eLength = m.nRow;
/*      */     } 
/*      */     
/* 1983 */     if (m.nRow > m.nCol) {
/* 1984 */       vecLength = m.nRow;
/*      */     } else {
/* 1986 */       vecLength = m.nCol;
/*      */     } 
/* 1988 */     double[] vec = new double[vecLength];
/* 1989 */     double[] single_values = new double[sLength];
/* 1990 */     double[] e = new double[eLength];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1996 */     int rank = 0;
/*      */     
/* 1998 */     U.setIdentity();
/* 1999 */     V.setIdentity();
/*      */     
/* 2001 */     int nr = m.nRow;
/* 2002 */     int nc = m.nCol;
/*      */ 
/*      */     
/* 2005 */     for (int si = 0; si < sLength; si++) {
/*      */ 
/*      */       
/* 2008 */       if (nr > 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2015 */         double mag = 0.0D; int k;
/* 2016 */         for (k = 0; k < nr; k++) {
/* 2017 */           mag += m.values[k + si][si] * m.values[k + si][si];
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2024 */         mag = Math.sqrt(mag);
/* 2025 */         if (m.values[si][si] == 0.0D) {
/* 2026 */           vec[0] = mag;
/*      */         } else {
/* 2028 */           vec[0] = m.values[si][si] + d_sign(mag, m.values[si][si]);
/*      */         } 
/*      */         
/* 2031 */         for (k = 1; k < nr; k++) {
/* 2032 */           vec[k] = m.values[si + k][si];
/*      */         }
/*      */         
/* 2035 */         double scale = 0.0D;
/* 2036 */         for (k = 0; k < nr; k++)
/*      */         {
/*      */ 
/*      */           
/* 2040 */           scale += vec[k] * vec[k];
/*      */         }
/*      */         
/* 2043 */         scale = 2.0D / scale;
/*      */         
/*      */         int j;
/*      */         
/* 2047 */         for (j = si; j < m.nRow; j++) {
/* 2048 */           for (int n = si; n < m.nRow; n++) {
/* 2049 */             u.values[j][n] = -scale * vec[j - si] * vec[n - si];
/*      */           }
/*      */         } 
/*      */         
/* 2053 */         for (k = si; k < m.nRow; k++) {
/* 2054 */           u.values[k][k] = u.values[k][k] + 1.0D;
/*      */         }
/*      */ 
/*      */         
/* 2058 */         double t = 0.0D;
/* 2059 */         for (k = si; k < m.nRow; k++) {
/* 2060 */           t += u.values[si][k] * m.values[k][si];
/*      */         }
/* 2062 */         m.values[si][si] = t;
/*      */ 
/*      */         
/* 2065 */         for (j = si; j < m.nRow; j++) {
/* 2066 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2067 */             tmp.values[j][n] = 0.0D;
/* 2068 */             for (k = si; k < m.nCol; k++) {
/* 2069 */               tmp.values[j][n] = tmp.values[j][n] + u.values[j][k] * m.values[k][n];
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 2074 */         for (j = si; j < m.nRow; j++) {
/* 2075 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2076 */             m.values[j][n] = tmp.values[j][n];
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2086 */         for (j = si; j < m.nRow; j++) {
/* 2087 */           for (int n = 0; n < m.nCol; n++) {
/* 2088 */             tmp.values[j][n] = 0.0D;
/* 2089 */             for (k = si; k < m.nCol; k++) {
/* 2090 */               tmp.values[j][n] = tmp.values[j][n] + u.values[j][k] * U.values[k][n];
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 2095 */         for (j = si; j < m.nRow; j++) {
/* 2096 */           for (int n = 0; n < m.nCol; n++) {
/* 2097 */             U.values[j][n] = tmp.values[j][n];
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2108 */         nr--;
/*      */       } 
/*      */       
/* 2111 */       if (nc > 2) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2117 */         double mag = 0.0D; int k;
/* 2118 */         for (k = 1; k < nc; k++) {
/* 2119 */           mag += m.values[si][si + k] * m.values[si][si + k];
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2127 */         mag = Math.sqrt(mag);
/* 2128 */         if (m.values[si][si + 1] == 0.0D) {
/* 2129 */           vec[0] = mag;
/*      */         } else {
/* 2131 */           vec[0] = m.values[si][si + 1] + 
/* 2132 */             d_sign(mag, m.values[si][si + 1]);
/*      */         } 
/*      */         
/* 2135 */         for (k = 1; k < nc - 1; k++) {
/* 2136 */           vec[k] = m.values[si][si + k + 1];
/*      */         }
/*      */ 
/*      */         
/* 2140 */         double scale = 0.0D;
/* 2141 */         for (k = 0; k < nc - 1; k++)
/*      */         {
/* 2143 */           scale += vec[k] * vec[k];
/*      */         }
/*      */         
/* 2146 */         scale = 2.0D / scale;
/*      */         
/*      */         int j;
/*      */         
/* 2150 */         for (j = si + 1; j < nc; j++) {
/* 2151 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2152 */             v.values[j][n] = -scale * vec[j - si - 1] * vec[n - si - 1];
/*      */           }
/*      */         } 
/*      */         
/* 2156 */         for (k = si + 1; k < m.nCol; k++) {
/* 2157 */           v.values[k][k] = v.values[k][k] + 1.0D;
/*      */         }
/*      */         
/* 2160 */         double t = 0.0D;
/* 2161 */         for (k = si; k < m.nCol; k++) {
/* 2162 */           t += v.values[k][si + 1] * m.values[si][k];
/*      */         }
/* 2164 */         m.values[si][si + 1] = t;
/*      */ 
/*      */         
/* 2167 */         for (j = si + 1; j < m.nRow; j++) {
/* 2168 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2169 */             tmp.values[j][n] = 0.0D;
/* 2170 */             for (k = si + 1; k < m.nCol; k++) {
/* 2171 */               tmp.values[j][n] = tmp.values[j][n] + v.values[k][n] * m.values[j][k];
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 2176 */         for (j = si + 1; j < m.nRow; j++) {
/* 2177 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2178 */             m.values[j][n] = tmp.values[j][n];
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2189 */         for (j = 0; j < m.nRow; j++) {
/* 2190 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2191 */             tmp.values[j][n] = 0.0D;
/* 2192 */             for (k = si + 1; k < m.nCol; k++) {
/* 2193 */               tmp.values[j][n] = tmp.values[j][n] + v.values[k][n] * V.values[j][k];
/*      */             }
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2201 */         for (j = 0; j < m.nRow; j++) {
/* 2202 */           for (int n = si + 1; n < m.nCol; n++) {
/* 2203 */             V.values[j][n] = tmp.values[j][n];
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2212 */         nc--;
/*      */       } 
/*      */     } 
/*      */     int i;
/* 2216 */     for (i = 0; i < sLength; i++) {
/* 2217 */       single_values[i] = m.values[i][i];
/*      */     }
/*      */     
/* 2220 */     for (i = 0; i < eLength; i++) {
/* 2221 */       e[i] = m.values[i][i + 1];
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2234 */     if (m.nRow == 2 && m.nCol == 2) {
/* 2235 */       double[] cosl = new double[1];
/* 2236 */       double[] cosr = new double[1];
/* 2237 */       double[] sinl = new double[1];
/* 2238 */       double[] sinr = new double[1];
/*      */       
/* 2240 */       compute_2X2(single_values[0], e[0], single_values[1], single_values, sinl, cosl, sinr, cosr, 0);
/*      */ 
/*      */       
/* 2243 */       update_u(0, U, cosl, sinl);
/* 2244 */       update_v(0, V, cosr, sinr);
/*      */       
/* 2246 */       return 2;
/*      */     } 
/*      */ 
/*      */     
/* 2250 */     compute_qr(0, e.length - 1, single_values, e, U, V);
/*      */ 
/*      */     
/* 2253 */     rank = single_values.length;
/*      */ 
/*      */ 
/*      */     
/* 2257 */     return rank;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void compute_qr(int start, int end, double[] s, double[] e, GMatrix u, GMatrix v) {
/* 2266 */     double[] cosl = new double[1];
/* 2267 */     double[] cosr = new double[1];
/* 2268 */     double[] sinl = new double[1];
/* 2269 */     double[] sinr = new double[1];
/* 2270 */     GMatrix m = new GMatrix(u.nCol, v.nRow);
/*      */     
/* 2272 */     int MAX_INTERATIONS = 2;
/* 2273 */     double CONVERGE_TOL = 4.89E-15D;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2297 */     double c_b48 = 1.0D;
/* 2298 */     double c_b71 = -1.0D;
/* 2299 */     boolean converged = false;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2304 */     double f = 0.0D;
/* 2305 */     double g = 0.0D;
/*      */     
/* 2307 */     for (int k = 0; k < 2 && !converged; k++) {
/* 2308 */       int j; for (j = start; j <= end; j++) {
/*      */ 
/*      */         
/* 2311 */         if (j == start) {
/* 2312 */           int sl; if (e.length == s.length) {
/* 2313 */             sl = end;
/*      */           } else {
/* 2315 */             sl = end + 1;
/*      */           } 
/* 2317 */           double shift = compute_shift(s[sl - 1], e[end], s[sl]);
/*      */ 
/*      */           
/* 2320 */           f = (Math.abs(s[j]) - shift) * (d_sign(c_b48, s[j]) + shift / s[j]);
/* 2321 */           g = e[j];
/*      */         } 
/*      */         
/* 2324 */         double r = compute_rot(f, g, sinr, cosr);
/* 2325 */         if (j != start) {
/* 2326 */           e[j - 1] = r;
/*      */         }
/* 2328 */         f = cosr[0] * s[j] + sinr[0] * e[j];
/* 2329 */         e[j] = cosr[0] * e[j] - sinr[0] * s[j];
/* 2330 */         g = sinr[0] * s[j + 1];
/* 2331 */         s[j + 1] = cosr[0] * s[j + 1];
/*      */ 
/*      */         
/* 2334 */         update_v(j, v, cosr, sinr);
/*      */ 
/*      */ 
/*      */         
/* 2338 */         r = compute_rot(f, g, sinl, cosl);
/* 2339 */         s[j] = r;
/* 2340 */         f = cosl[0] * e[j] + sinl[0] * s[j + 1];
/* 2341 */         s[j + 1] = cosl[0] * s[j + 1] - sinl[0] * e[j];
/*      */         
/* 2343 */         if (j < end) {
/*      */           
/* 2345 */           g = sinl[0] * e[j + 1];
/* 2346 */           e[j + 1] = cosl[0] * e[j + 1];
/*      */         } 
/*      */ 
/*      */         
/* 2350 */         update_u(j, u, cosl, sinl);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2356 */       if (s.length == e.length) {
/* 2357 */         double r = compute_rot(f, g, sinr, cosr);
/* 2358 */         f = cosr[0] * s[j] + sinr[0] * e[j];
/* 2359 */         e[j] = cosr[0] * e[j] - sinr[0] * s[j];
/* 2360 */         s[j + 1] = cosr[0] * s[j + 1];
/*      */         
/* 2362 */         update_v(j, v, cosr, sinr);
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
/*      */       
/* 2375 */       while (end - start > 1 && Math.abs(e[end]) < 4.89E-15D) {
/* 2376 */         end--;
/*      */       }
/*      */ 
/*      */       
/* 2380 */       for (int n = end - 2; n > start; n--) {
/* 2381 */         if (Math.abs(e[n]) < 4.89E-15D) {
/* 2382 */           compute_qr(n + 1, end, s, e, u, v);
/* 2383 */           end = n - 1;
/*      */ 
/*      */           
/* 2386 */           while (end - start > 1 && 
/* 2387 */             Math.abs(e[end]) < 4.89E-15D) {
/* 2388 */             end--;
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2396 */       if (end - start <= 1 && Math.abs(e[start + 1]) < 4.89E-15D) {
/* 2397 */         converged = true;
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2407 */     if (Math.abs(e[1]) < 4.89E-15D) {
/* 2408 */       compute_2X2(s[start], e[start], s[start + 1], s, sinl, cosl, sinr, cosr, 0);
/*      */       
/* 2410 */       e[start] = 0.0D;
/* 2411 */       e[start + 1] = 0.0D;
/*      */     } 
/*      */ 
/*      */     
/* 2415 */     int i = start;
/* 2416 */     update_u(i, u, cosl, sinl);
/* 2417 */     update_v(i, v, cosr, sinr);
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
/*      */   private static void print_se(double[] s, double[] e) {
/* 2429 */     System.out.println("\ns =" + s[0] + " " + s[1] + " " + s[2]);
/* 2430 */     System.out.println("e =" + e[0] + " " + e[1]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void update_v(int index, GMatrix v, double[] cosr, double[] sinr) {
/* 2438 */     for (int j = 0; j < v.nRow; j++) {
/* 2439 */       double vtemp = v.values[j][index];
/* 2440 */       v.values[j][index] = cosr[0] * vtemp + sinr[0] * v.values[j][index + 1];
/*      */       
/* 2442 */       v.values[j][index + 1] = -sinr[0] * vtemp + cosr[0] * v.values[j][index + 1];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void chase_up(double[] s, double[] e, int k, GMatrix v) {
/* 2449 */     double[] cosr = new double[1];
/* 2450 */     double[] sinr = new double[1];
/*      */     
/* 2452 */     GMatrix t = new GMatrix(v.nRow, v.nCol);
/* 2453 */     GMatrix m = new GMatrix(v.nRow, v.nCol);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2465 */     double f = e[k];
/* 2466 */     double g = s[k];
/*      */     int i;
/* 2468 */     for (i = k; i > 0; i--) {
/* 2469 */       double r = compute_rot(f, g, sinr, cosr);
/* 2470 */       f = -e[i - 1] * sinr[0];
/* 2471 */       g = s[i - 1];
/* 2472 */       s[i] = r;
/* 2473 */       e[i - 1] = e[i - 1] * cosr[0];
/* 2474 */       update_v_split(i, k + 1, v, cosr, sinr, t, m);
/*      */     } 
/*      */     
/* 2477 */     s[i + 1] = compute_rot(f, g, sinr, cosr);
/* 2478 */     update_v_split(i, k + 1, v, cosr, sinr, t, m);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void chase_across(double[] s, double[] e, int k, GMatrix u) {
/* 2483 */     double[] cosl = new double[1];
/* 2484 */     double[] sinl = new double[1];
/*      */     
/* 2486 */     GMatrix t = new GMatrix(u.nRow, u.nCol);
/* 2487 */     GMatrix m = new GMatrix(u.nRow, u.nCol);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2499 */     double g = e[k];
/* 2500 */     double f = s[k + 1];
/*      */     int i;
/* 2502 */     for (i = k; i < u.nCol - 2; i++) {
/* 2503 */       double r = compute_rot(f, g, sinl, cosl);
/* 2504 */       g = -e[i + 1] * sinl[0];
/* 2505 */       f = s[i + 2];
/* 2506 */       s[i + 1] = r;
/* 2507 */       e[i + 1] = e[i + 1] * cosl[0];
/* 2508 */       update_u_split(k, i + 1, u, cosl, sinl, t, m);
/*      */     } 
/*      */     
/* 2511 */     s[i + 1] = compute_rot(f, g, sinl, cosl);
/* 2512 */     update_u_split(k, i + 1, u, cosl, sinl, t, m);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void update_v_split(int topr, int bottomr, GMatrix v, double[] cosr, double[] sinr, GMatrix t, GMatrix m) {
/* 2521 */     for (int j = 0; j < v.nRow; j++) {
/* 2522 */       double vtemp = v.values[j][topr];
/* 2523 */       v.values[j][topr] = cosr[0] * vtemp - sinr[0] * v.values[j][bottomr];
/* 2524 */       v.values[j][bottomr] = sinr[0] * vtemp + cosr[0] * v.values[j][bottomr];
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2538 */     System.out.println("topr    =" + topr);
/* 2539 */     System.out.println("bottomr =" + bottomr);
/* 2540 */     System.out.println("cosr =" + cosr[0]);
/* 2541 */     System.out.println("sinr =" + sinr[0]);
/* 2542 */     System.out.println("\nm =");
/* 2543 */     checkMatrix(m);
/* 2544 */     System.out.println("\nv =");
/* 2545 */     checkMatrix(t);
/* 2546 */     m.mul(m, t);
/* 2547 */     System.out.println("\nt*m =");
/* 2548 */     checkMatrix(m);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void update_u_split(int topr, int bottomr, GMatrix u, double[] cosl, double[] sinl, GMatrix t, GMatrix m) {
/* 2557 */     for (int j = 0; j < u.nCol; j++) {
/* 2558 */       double utemp = u.values[topr][j];
/* 2559 */       u.values[topr][j] = cosl[0] * utemp - sinl[0] * u.values[bottomr][j];
/* 2560 */       u.values[bottomr][j] = sinl[0] * utemp + cosl[0] * u.values[bottomr][j];
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2573 */     System.out.println("\nm=");
/* 2574 */     checkMatrix(m);
/* 2575 */     System.out.println("\nu=");
/* 2576 */     checkMatrix(t);
/* 2577 */     m.mul(t, m);
/* 2578 */     System.out.println("\nt*m=");
/* 2579 */     checkMatrix(m);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void update_u(int index, GMatrix u, double[] cosl, double[] sinl) {
/* 2587 */     for (int j = 0; j < u.nCol; j++) {
/* 2588 */       double utemp = u.values[index][j];
/* 2589 */       u.values[index][j] = cosl[0] * utemp + sinl[0] * u.values[index + 1][j];
/*      */       
/* 2591 */       u.values[index + 1][j] = -sinl[0] * utemp + cosl[0] * u.values[index + 1][j];
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static void print_m(GMatrix m, GMatrix u, GMatrix v) {
/* 2597 */     GMatrix mtmp = new GMatrix(m.nCol, m.nRow);
/*      */     
/* 2599 */     mtmp.mul(u, mtmp);
/* 2600 */     mtmp.mul(mtmp, v);
/* 2601 */     System.out.println("\n m = \n" + toString(mtmp));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static String toString(GMatrix m) {
/* 2607 */     StringBuffer buffer = new StringBuffer(m.nRow * m.nCol * 8);
/*      */ 
/*      */     
/* 2610 */     for (int i = 0; i < m.nRow; i++) {
/* 2611 */       for (int j = 0; j < m.nCol; j++) {
/* 2612 */         if (Math.abs(m.values[i][j]) < 1.0E-9D) {
/* 2613 */           buffer.append("0.0000 ");
/*      */         } else {
/* 2615 */           buffer.append(m.values[i][j]).append(" ");
/*      */         } 
/*      */       } 
/* 2618 */       buffer.append("\n");
/*      */     } 
/* 2620 */     return buffer.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void print_svd(double[] s, double[] e, GMatrix u, GMatrix v) {
/* 2626 */     GMatrix mtmp = new GMatrix(u.nCol, v.nRow);
/*      */     
/* 2628 */     System.out.println(" \ns = "); int i;
/* 2629 */     for (i = 0; i < s.length; i++) {
/* 2630 */       System.out.println(" " + s[i]);
/*      */     }
/*      */     
/* 2633 */     System.out.println(" \ne = ");
/* 2634 */     for (i = 0; i < e.length; i++) {
/* 2635 */       System.out.println(" " + e[i]);
/*      */     }
/*      */     
/* 2638 */     System.out.println(" \nu  = \n" + u.toString());
/* 2639 */     System.out.println(" \nv  = \n" + v.toString());
/*      */     
/* 2641 */     mtmp.setIdentity();
/* 2642 */     for (i = 0; i < s.length; i++) {
/* 2643 */       mtmp.values[i][i] = s[i];
/*      */     }
/* 2645 */     for (i = 0; i < e.length; i++) {
/* 2646 */       mtmp.values[i][i + 1] = e[i];
/*      */     }
/* 2648 */     System.out.println(" \nm  = \n" + mtmp.toString());
/*      */     
/* 2650 */     mtmp.mulTransposeLeft(u, mtmp);
/* 2651 */     mtmp.mulTransposeRight(mtmp, v);
/*      */     
/* 2653 */     System.out.println(" \n u.transpose*m*v.transpose  = \n" + mtmp
/* 2654 */         .toString());
/*      */   }
/*      */   
/*      */   static double max(double a, double b) {
/* 2658 */     if (a > b) {
/* 2659 */       return a;
/*      */     }
/* 2661 */     return b;
/*      */   }
/*      */   
/*      */   static double min(double a, double b) {
/* 2665 */     if (a < b) {
/* 2666 */       return a;
/*      */     }
/* 2668 */     return b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static double compute_shift(double f, double g, double h) {
/* 2676 */     double ssmin, fa = Math.abs(f);
/* 2677 */     double ga = Math.abs(g);
/* 2678 */     double ha = Math.abs(h);
/* 2679 */     double fhmn = min(fa, ha);
/* 2680 */     double fhmx = max(fa, ha);
/*      */     
/* 2682 */     if (fhmn == 0.0D) {
/* 2683 */       ssmin = 0.0D;
/* 2684 */       if (fhmx != 0.0D)
/*      */       {
/* 2686 */         double d = min(fhmx, ga) / max(fhmx, ga);
/*      */       }
/*      */     }
/* 2689 */     else if (ga < fhmx) {
/* 2690 */       double as = fhmn / fhmx + 1.0D;
/* 2691 */       double at = (fhmx - fhmn) / fhmx;
/* 2692 */       double d__1 = ga / fhmx;
/* 2693 */       double au = d__1 * d__1;
/* 2694 */       double c = 2.0D / (Math.sqrt(as * as + au) + Math.sqrt(at * at + au));
/* 2695 */       ssmin = fhmn * c;
/*      */     } else {
/* 2697 */       double au = fhmx / ga;
/* 2698 */       if (au == 0.0D) {
/* 2699 */         ssmin = fhmn * fhmx / ga;
/*      */       } else {
/* 2701 */         double as = fhmn / fhmx + 1.0D;
/* 2702 */         double at = (fhmx - fhmn) / fhmx;
/* 2703 */         double d__1 = as * au;
/* 2704 */         double d__2 = at * au;
/*      */         
/* 2706 */         double c = 1.0D / (Math.sqrt(d__1 * d__1 + 1.0D) + Math.sqrt(d__2 * d__2 + 1.0D));
/* 2707 */         ssmin = fhmn * c * au;
/* 2708 */         ssmin += ssmin;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2713 */     return ssmin;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static int compute_2X2(double f, double g, double h, double[] single_values, double[] snl, double[] csl, double[] snr, double[] csr, int index) {
/*      */     boolean swap;
/* 2720 */     double c_b3 = 2.0D;
/* 2721 */     double c_b4 = 1.0D;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2733 */     double ssmax = single_values[0];
/* 2734 */     double ssmin = single_values[1];
/* 2735 */     double clt = 0.0D;
/* 2736 */     double crt = 0.0D;
/* 2737 */     double slt = 0.0D;
/* 2738 */     double srt = 0.0D;
/* 2739 */     double tsign = 0.0D;
/*      */     
/* 2741 */     double ft = f;
/* 2742 */     double fa = Math.abs(ft);
/* 2743 */     double ht = h;
/* 2744 */     double ha = Math.abs(h);
/*      */     
/* 2746 */     int pmax = 1;
/* 2747 */     if (ha > fa) {
/* 2748 */       swap = true;
/*      */     } else {
/* 2750 */       swap = false;
/*      */     } 
/* 2752 */     if (swap) {
/* 2753 */       pmax = 3;
/* 2754 */       double temp = ft;
/* 2755 */       ft = ht;
/* 2756 */       ht = temp;
/* 2757 */       temp = fa;
/* 2758 */       fa = ha;
/* 2759 */       ha = temp;
/*      */     } 
/*      */ 
/*      */     
/* 2763 */     double gt = g;
/* 2764 */     double ga = Math.abs(gt);
/* 2765 */     if (ga == 0.0D) {
/* 2766 */       single_values[1] = ha;
/* 2767 */       single_values[0] = fa;
/* 2768 */       clt = 1.0D;
/* 2769 */       crt = 1.0D;
/* 2770 */       slt = 0.0D;
/* 2771 */       srt = 0.0D;
/*      */     } else {
/* 2773 */       boolean gasmal = true;
/* 2774 */       if (ga > fa) {
/* 2775 */         pmax = 2;
/* 2776 */         if (fa / ga < 1.0E-10D) {
/* 2777 */           gasmal = false;
/* 2778 */           ssmax = ga;
/*      */           
/* 2780 */           if (ha > 1.0D) {
/* 2781 */             ssmin = fa / ga / ha;
/*      */           } else {
/* 2783 */             ssmin = fa / ga * ha;
/*      */           } 
/* 2785 */           clt = 1.0D;
/* 2786 */           slt = ht / gt;
/* 2787 */           srt = 1.0D;
/* 2788 */           crt = ft / gt;
/*      */         } 
/*      */       } 
/* 2791 */       if (gasmal) {
/* 2792 */         double l, r, d = fa - ha;
/* 2793 */         if (d == fa) {
/*      */           
/* 2795 */           l = 1.0D;
/*      */         } else {
/* 2797 */           l = d / fa;
/*      */         } 
/*      */         
/* 2800 */         double m = gt / ft;
/* 2801 */         double t = 2.0D - l;
/* 2802 */         double mm = m * m;
/* 2803 */         double tt = t * t;
/* 2804 */         double s = Math.sqrt(tt + mm);
/*      */         
/* 2806 */         if (l == 0.0D) {
/* 2807 */           r = Math.abs(m);
/*      */         } else {
/* 2809 */           r = Math.sqrt(l * l + mm);
/*      */         } 
/*      */         
/* 2812 */         double a = (s + r) * 0.5D;
/* 2813 */         if (ga > fa) {
/* 2814 */           pmax = 2;
/* 2815 */           if (fa / ga < 1.0E-10D) {
/* 2816 */             gasmal = false;
/* 2817 */             ssmax = ga;
/* 2818 */             if (ha > 1.0D) {
/* 2819 */               ssmin = fa / ga / ha;
/*      */             } else {
/* 2821 */               ssmin = fa / ga * ha;
/*      */             } 
/* 2823 */             clt = 1.0D;
/* 2824 */             slt = ht / gt;
/* 2825 */             srt = 1.0D;
/* 2826 */             crt = ft / gt;
/*      */           } 
/*      */         } 
/* 2829 */         if (gasmal) {
/* 2830 */           d = fa - ha;
/* 2831 */           if (d == fa) {
/* 2832 */             l = 1.0D;
/*      */           } else {
/* 2834 */             l = d / fa;
/*      */           } 
/*      */           
/* 2837 */           m = gt / ft;
/* 2838 */           t = 2.0D - l;
/*      */           
/* 2840 */           mm = m * m;
/* 2841 */           tt = t * t;
/* 2842 */           s = Math.sqrt(tt + mm);
/*      */           
/* 2844 */           if (l == 0.0D) {
/* 2845 */             r = Math.abs(m);
/*      */           } else {
/* 2847 */             r = Math.sqrt(l * l + mm);
/*      */           } 
/*      */           
/* 2850 */           a = (s + r) * 0.5D;
/* 2851 */           ssmin = ha / a;
/* 2852 */           ssmax = fa * a;
/*      */           
/* 2854 */           if (mm == 0.0D) {
/* 2855 */             if (l == 0.0D) {
/* 2856 */               t = d_sign(c_b3, ft) * d_sign(c_b4, gt);
/*      */             } else {
/* 2858 */               t = gt / d_sign(d, ft) + m / t;
/*      */             } 
/*      */           } else {
/* 2861 */             t = (m / (s + t) + m / (r + l)) * (a + 1.0D);
/*      */           } 
/*      */           
/* 2864 */           l = Math.sqrt(t * t + 4.0D);
/* 2865 */           crt = 2.0D / l;
/* 2866 */           srt = t / l;
/* 2867 */           clt = (crt + srt * m) / a;
/* 2868 */           slt = ht / ft * srt / a;
/*      */         } 
/*      */       } 
/* 2871 */       if (swap) {
/* 2872 */         csl[0] = srt;
/* 2873 */         snl[0] = crt;
/* 2874 */         csr[0] = slt;
/* 2875 */         snr[0] = clt;
/*      */       } else {
/* 2877 */         csl[0] = clt;
/* 2878 */         snl[0] = slt;
/* 2879 */         csr[0] = crt;
/* 2880 */         snr[0] = srt;
/*      */       } 
/*      */       
/* 2883 */       if (pmax == 1)
/*      */       {
/* 2885 */         tsign = d_sign(c_b4, csr[0]) * d_sign(c_b4, csl[0]) * d_sign(c_b4, f);
/*      */       }
/* 2887 */       if (pmax == 2)
/*      */       {
/* 2889 */         tsign = d_sign(c_b4, snr[0]) * d_sign(c_b4, csl[0]) * d_sign(c_b4, g);
/*      */       }
/* 2891 */       if (pmax == 3)
/*      */       {
/* 2893 */         tsign = d_sign(c_b4, snr[0]) * d_sign(c_b4, snl[0]) * d_sign(c_b4, h);
/*      */       }
/*      */       
/* 2896 */       single_values[index] = d_sign(ssmax, tsign);
/* 2897 */       double d__1 = tsign * d_sign(c_b4, f) * d_sign(c_b4, h);
/* 2898 */       single_values[index + 1] = d_sign(ssmin, d__1);
/*      */     } 
/*      */     
/* 2901 */     return 0;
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
/*      */   static double compute_rot(double f, double g, double[] sin, double[] cos) {
/* 2913 */     double cs, sn, r, safmn2 = 2.002083095183101E-146D;
/* 2914 */     double safmx2 = 4.994797680505588E145D;
/*      */     
/* 2916 */     if (g == 0.0D) {
/* 2917 */       cs = 1.0D;
/* 2918 */       sn = 0.0D;
/* 2919 */       r = f;
/* 2920 */     } else if (f == 0.0D) {
/* 2921 */       cs = 0.0D;
/* 2922 */       sn = 1.0D;
/* 2923 */       r = g;
/*      */     } else {
/* 2925 */       double f1 = f;
/* 2926 */       double g1 = g;
/* 2927 */       double scale = max(Math.abs(f1), Math.abs(g1));
/* 2928 */       if (scale >= 4.994797680505588E145D) {
/* 2929 */         int count = 0;
/* 2930 */         while (scale >= 4.994797680505588E145D) {
/* 2931 */           count++;
/* 2932 */           f1 *= 2.002083095183101E-146D;
/* 2933 */           g1 *= 2.002083095183101E-146D;
/* 2934 */           scale = max(Math.abs(f1), Math.abs(g1));
/*      */         } 
/* 2936 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 2937 */         cs = f1 / r;
/* 2938 */         sn = g1 / r;
/* 2939 */         int i__1 = count;
/* 2940 */         for (int i = 1; i <= count; i++) {
/* 2941 */           r *= 4.994797680505588E145D;
/*      */         }
/* 2943 */       } else if (scale <= 2.002083095183101E-146D) {
/* 2944 */         int count = 0;
/* 2945 */         while (scale <= 2.002083095183101E-146D) {
/* 2946 */           count++;
/* 2947 */           f1 *= 4.994797680505588E145D;
/* 2948 */           g1 *= 4.994797680505588E145D;
/* 2949 */           scale = max(Math.abs(f1), Math.abs(g1));
/*      */         } 
/* 2951 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 2952 */         cs = f1 / r;
/* 2953 */         sn = g1 / r;
/* 2954 */         int i__1 = count;
/* 2955 */         for (int i = 1; i <= count; i++) {
/* 2956 */           r *= 2.002083095183101E-146D;
/*      */         }
/*      */       } else {
/* 2959 */         r = Math.sqrt(f1 * f1 + g1 * g1);
/* 2960 */         cs = f1 / r;
/* 2961 */         sn = g1 / r;
/*      */       } 
/* 2963 */       if (Math.abs(f) > Math.abs(g) && cs < 0.0D) {
/* 2964 */         cs = -cs;
/* 2965 */         sn = -sn;
/* 2966 */         r = -r;
/*      */       } 
/*      */     } 
/* 2969 */     sin[0] = sn;
/* 2970 */     cos[0] = cs;
/* 2971 */     return r;
/*      */   }
/*      */ 
/*      */   
/*      */   static double d_sign(double a, double b) {
/* 2976 */     double x = (a >= 0.0D) ? a : -a;
/* 2977 */     return (b >= 0.0D) ? x : -x;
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
/* 2989 */     GMatrix m1 = null;
/*      */     try {
/* 2991 */       m1 = (GMatrix)super.clone();
/* 2992 */     } catch (CloneNotSupportedException e) {
/*      */       
/* 2994 */       throw new InternalError();
/*      */     } 
/*      */ 
/*      */     
/* 2998 */     m1.values = new double[this.nRow][this.nCol];
/* 2999 */     for (int i = 0; i < this.nRow; i++) {
/* 3000 */       for (int j = 0; j < this.nCol; j++) {
/* 3001 */         m1.values[i][j] = this.values[i][j];
/*      */       }
/*      */     } 
/*      */     
/* 3005 */     return m1;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\GMatrix.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */