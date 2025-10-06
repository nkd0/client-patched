/*      */ package com.wurmonline.client.renderer;
/*      */ 
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.nio.FloatBuffer;
/*      */ import javax.vecmath.Matrix4f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Matrix
/*      */ {
/*   40 */   public static final float[] identityArray = new float[] { 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F };
/*   41 */   public static final Matrix identityMatrix = new Matrix(identityArray); private FloatBuffer buffer; float m00; float m01; float m02; float m03; float m10; float m11;
/*      */   float m12;
/*      */   float m13;
/*      */   
/*      */   public Matrix() {
/*   46 */     this.m00 = 1.0F;
/*   47 */     this.m11 = 1.0F;
/*   48 */     this.m22 = 1.0F;
/*   49 */     this.m33 = 1.0F;
/*   50 */     this.affine = true;
/*      */   }
/*      */   float m20; float m21; float m22; float m23; float m30; float m31; float m32; float m33; int properties; private boolean affine;
/*      */   
/*      */   public Matrix(float[] arr) {
/*   55 */     set(arr);
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix(Matrix m) {
/*   60 */     this.m00 = m.m00;
/*   61 */     this.m01 = m.m01;
/*   62 */     this.m02 = m.m02;
/*   63 */     this.m03 = m.m03;
/*   64 */     this.m10 = m.m10;
/*   65 */     this.m11 = m.m11;
/*   66 */     this.m12 = m.m12;
/*   67 */     this.m13 = m.m13;
/*   68 */     this.m20 = m.m20;
/*   69 */     this.m21 = m.m21;
/*   70 */     this.m22 = m.m22;
/*   71 */     this.m23 = m.m23;
/*   72 */     this.m30 = m.m30;
/*   73 */     this.m31 = m.m31;
/*   74 */     this.m32 = m.m32;
/*   75 */     this.m33 = m.m33;
/*   76 */     this.affine = m.affine;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void delete() {
/*   81 */     if (this.buffer != null)
/*   82 */       BufferUtil.deallocate(this.buffer); 
/*   83 */     this.buffer = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public final FloatBuffer getBuffer() {
/*   88 */     if (this.buffer == null)
/*   89 */       this.buffer = BufferUtil.newFloatBuffer(16); 
/*   90 */     this.buffer.clear();
/*   91 */     this.buffer.put(this.m00);
/*   92 */     this.buffer.put(this.m01);
/*   93 */     this.buffer.put(this.m02);
/*   94 */     this.buffer.put(this.m03);
/*      */     
/*   96 */     this.buffer.put(this.m10);
/*   97 */     this.buffer.put(this.m11);
/*   98 */     this.buffer.put(this.m12);
/*   99 */     this.buffer.put(this.m13);
/*      */     
/*  101 */     this.buffer.put(this.m20);
/*  102 */     this.buffer.put(this.m21);
/*  103 */     this.buffer.put(this.m22);
/*  104 */     this.buffer.put(this.m23);
/*      */     
/*  106 */     this.buffer.put(this.m30);
/*  107 */     this.buffer.put(this.m31);
/*  108 */     this.buffer.put(this.m32);
/*  109 */     this.buffer.put(this.m33);
/*  110 */     this.buffer.rewind();
/*  111 */     return this.buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix set(Matrix mat) {
/*  116 */     if (mat == null) {
/*      */       
/*  118 */       identity();
/*      */     }
/*      */     else {
/*      */       
/*  122 */       this.m00 = mat.m00;
/*  123 */       this.m01 = mat.m01;
/*  124 */       this.m02 = mat.m02;
/*  125 */       this.m03 = mat.m03;
/*      */       
/*  127 */       this.m10 = mat.m10;
/*  128 */       this.m11 = mat.m11;
/*  129 */       this.m12 = mat.m12;
/*  130 */       this.m13 = mat.m13;
/*      */       
/*  132 */       this.m20 = mat.m20;
/*  133 */       this.m21 = mat.m21;
/*  134 */       this.m22 = mat.m22;
/*  135 */       this.m23 = mat.m23;
/*      */       
/*  137 */       this.m30 = mat.m30;
/*  138 */       this.m31 = mat.m31;
/*  139 */       this.m32 = mat.m32;
/*  140 */       this.m33 = mat.m33;
/*  141 */       this.affine = mat.affine;
/*      */     } 
/*  143 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix set(float[] mat) {
/*  148 */     if (mat == null) {
/*      */       
/*  150 */       identity();
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  155 */       this.m00 = mat[0];
/*  156 */       this.m01 = mat[1];
/*  157 */       this.m02 = mat[2];
/*  158 */       this.m03 = mat[3];
/*  159 */       this.m10 = mat[4];
/*  160 */       this.m11 = mat[5];
/*  161 */       this.m12 = mat[6];
/*  162 */       this.m13 = mat[7];
/*  163 */       this.m20 = mat[8];
/*  164 */       this.m21 = mat[9];
/*  165 */       this.m22 = mat[10];
/*  166 */       this.m23 = mat[11];
/*  167 */       this.m30 = mat[12];
/*  168 */       this.m31 = mat[13];
/*  169 */       this.m32 = mat[14];
/*  170 */       this.m33 = mat[15];
/*      */     } 
/*  172 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix identity() {
/*  177 */     this.m00 = 1.0F;
/*  178 */     this.m01 = 0.0F;
/*  179 */     this.m02 = 0.0F;
/*  180 */     this.m03 = 0.0F;
/*  181 */     this.m10 = 0.0F;
/*  182 */     this.m11 = 1.0F;
/*  183 */     this.m12 = 0.0F;
/*  184 */     this.m13 = 0.0F;
/*  185 */     this.m20 = 0.0F;
/*  186 */     this.m21 = 0.0F;
/*  187 */     this.m22 = 1.0F;
/*  188 */     this.m23 = 0.0F;
/*  189 */     this.m30 = 0.0F;
/*  190 */     this.m31 = 0.0F;
/*  191 */     this.m32 = 0.0F;
/*  192 */     this.m33 = 1.0F;
/*      */     
/*  194 */     this.affine = true;
/*  195 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix invert(Matrix dst) {
/*  221 */     float a = this.m00 * this.m11 - this.m01 * this.m10;
/*  222 */     float b = this.m00 * this.m12 - this.m02 * this.m10;
/*  223 */     float c = this.m00 * this.m13 - this.m03 * this.m10;
/*  224 */     float d = this.m01 * this.m12 - this.m02 * this.m11;
/*  225 */     float e = this.m01 * this.m13 - this.m03 * this.m11;
/*  226 */     float f = this.m02 * this.m13 - this.m03 * this.m12;
/*  227 */     float g = this.m20 * this.m31 - this.m21 * this.m30;
/*  228 */     float h = this.m20 * this.m32 - this.m22 * this.m30;
/*  229 */     float i = this.m20 * this.m33 - this.m23 * this.m30;
/*  230 */     float j = this.m21 * this.m32 - this.m22 * this.m31;
/*  231 */     float k = this.m21 * this.m33 - this.m23 * this.m31;
/*  232 */     float l = this.m22 * this.m33 - this.m23 * this.m32;
/*  233 */     float det = a * l - b * k + c * j + d * i - e * h + f * g;
/*      */     
/*  235 */     det = 1.0F / det;
/*  236 */     float nm00 = (this.m11 * l - this.m12 * k + this.m13 * j) * det;
/*  237 */     float nm01 = (-this.m01 * l + this.m02 * k - this.m03 * j) * det;
/*  238 */     float nm02 = (this.m31 * f - this.m32 * e + this.m33 * d) * det;
/*  239 */     float nm03 = (-this.m21 * f + this.m22 * e - this.m23 * d) * det;
/*  240 */     float nm10 = (-this.m10 * l + this.m12 * i - this.m13 * h) * det;
/*  241 */     float nm11 = (this.m00 * l - this.m02 * i + this.m03 * h) * det;
/*  242 */     float nm12 = (-this.m30 * f + this.m32 * c - this.m33 * b) * det;
/*  243 */     float nm13 = (this.m20 * f - this.m22 * c + this.m23 * b) * det;
/*  244 */     float nm20 = (this.m10 * k - this.m11 * i + this.m13 * g) * det;
/*  245 */     float nm21 = (-this.m00 * k + this.m01 * i - this.m03 * g) * det;
/*  246 */     float nm22 = (this.m30 * e - this.m31 * c + this.m33 * a) * det;
/*  247 */     float nm23 = (-this.m20 * e + this.m21 * c - this.m23 * a) * det;
/*  248 */     float nm30 = (-this.m10 * j + this.m11 * h - this.m12 * g) * det;
/*  249 */     float nm31 = (this.m00 * j - this.m01 * h + this.m02 * g) * det;
/*  250 */     float nm32 = (-this.m30 * d + this.m31 * b - this.m32 * a) * det;
/*  251 */     float nm33 = (this.m20 * d - this.m21 * b + this.m22 * a) * det;
/*  252 */     dst.m00 = nm00;
/*  253 */     dst.m01 = nm01;
/*  254 */     dst.m02 = nm02;
/*  255 */     dst.m03 = nm03;
/*  256 */     dst.m10 = nm10;
/*  257 */     dst.m11 = nm11;
/*  258 */     dst.m12 = nm12;
/*  259 */     dst.m13 = nm13;
/*  260 */     dst.m20 = nm20;
/*  261 */     dst.m21 = nm21;
/*  262 */     dst.m22 = nm22;
/*  263 */     dst.m23 = nm23;
/*  264 */     dst.m30 = nm30;
/*  265 */     dst.m31 = nm31;
/*  266 */     dst.m32 = nm32;
/*  267 */     dst.m33 = nm33;
/*  268 */     dst.affine = false;
/*  269 */     return dst;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix clearTranslation() {
/*  274 */     return setTranslation(0.0F, 0.0F, 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix clearTranslationXZ() {
/*  279 */     this.m30 = 0.0F;
/*  280 */     this.m32 = 0.0F;
/*  281 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix setTranslation(float x, float y, float z) {
/*  286 */     this.m30 = x;
/*  287 */     this.m31 = y;
/*  288 */     this.m32 = z;
/*  289 */     this.m33 = 1.0F;
/*  290 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void get(float[] arr) {
/*  295 */     arr[0] = this.m00;
/*  296 */     arr[1] = this.m01;
/*  297 */     arr[2] = this.m02;
/*  298 */     arr[3] = this.m03;
/*  299 */     arr[4] = this.m10;
/*  300 */     arr[5] = this.m11;
/*  301 */     arr[6] = this.m12;
/*  302 */     arr[7] = this.m13;
/*  303 */     arr[8] = this.m20;
/*  304 */     arr[9] = this.m21;
/*  305 */     arr[10] = this.m22;
/*  306 */     arr[11] = this.m23;
/*  307 */     arr[12] = this.m30;
/*  308 */     arr[13] = this.m31;
/*  309 */     arr[14] = this.m32;
/*  310 */     arr[15] = this.m33;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromColladaMatrixRotation(Matrix4f mat) {
/*  315 */     this.m00 = mat.m00;
/*  316 */     this.m01 = mat.m10;
/*  317 */     this.m02 = mat.m20;
/*  318 */     this.m03 = 0.0F;
/*      */     
/*  320 */     this.m10 = mat.m01;
/*  321 */     this.m11 = mat.m11;
/*  322 */     this.m12 = mat.m21;
/*  323 */     this.m13 = 0.0F;
/*      */     
/*  325 */     this.m20 = mat.m02;
/*  326 */     this.m21 = mat.m12;
/*  327 */     this.m22 = mat.m22;
/*  328 */     this.m23 = 0.0F;
/*      */     
/*  330 */     this.m30 = 0.0F;
/*  331 */     this.m31 = 0.0F;
/*  332 */     this.m32 = 0.0F;
/*  333 */     this.m33 = 1.0F;
/*  334 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix fromColladaMatrix(Matrix4f mat) {
/*  340 */     this.m00 = mat.m00;
/*  341 */     this.m01 = mat.m10;
/*  342 */     this.m02 = mat.m20;
/*  343 */     this.m03 = mat.m30;
/*      */     
/*  345 */     this.m10 = mat.m01;
/*  346 */     this.m11 = mat.m11;
/*  347 */     this.m12 = mat.m21;
/*  348 */     this.m13 = mat.m31;
/*      */     
/*  350 */     this.m20 = mat.m02;
/*  351 */     this.m21 = mat.m12;
/*  352 */     this.m22 = mat.m22;
/*  353 */     this.m23 = mat.m32;
/*      */     
/*  355 */     this.m30 = mat.m03;
/*  356 */     this.m31 = mat.m13;
/*  357 */     this.m32 = mat.m23;
/*  358 */     this.m33 = mat.m33;
/*  359 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTransform(Transform tform) {
/*  364 */     return fromTransformAndScale(tform, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTransformAndScale(Transform tform, float scale) {
/*  369 */     float[] quat = tform.rotation.getQuat();
/*  370 */     float qx = quat[0];
/*  371 */     float qy = quat[1];
/*  372 */     float qz = quat[2];
/*  373 */     float qs = quat[3];
/*      */     
/*  375 */     float tx = 2.0F * qx;
/*  376 */     float ty = 2.0F * qy;
/*  377 */     float tz = 2.0F * qz;
/*  378 */     float tsx = tx * qs;
/*  379 */     float tsy = ty * qs;
/*  380 */     float tsz = tz * qs;
/*  381 */     float txx = tx * qx;
/*  382 */     float txy = ty * qx;
/*  383 */     float txz = tz * qx;
/*  384 */     float tyy = ty * qy;
/*  385 */     float tyz = tz * qy;
/*  386 */     float tzz = tz * qz;
/*      */     
/*  388 */     this.m00 = (1.0F - tyy + tzz) * scale;
/*  389 */     this.m01 = (txy + tsz) * scale;
/*  390 */     this.m02 = (txz - tsy) * scale;
/*  391 */     this.m03 = 0.0F;
/*      */     
/*  393 */     this.m10 = (txy - tsz) * scale;
/*  394 */     this.m11 = (1.0F - txx + tzz) * scale;
/*  395 */     this.m12 = (tyz + tsx) * scale;
/*  396 */     this.m13 = 0.0F;
/*      */     
/*  398 */     this.m20 = (txz + tsy) * scale;
/*  399 */     this.m21 = (tyz - tsx) * scale;
/*  400 */     this.m22 = (1.0F - txx + tyy) * scale;
/*  401 */     this.m23 = 0.0F;
/*      */     
/*  403 */     this.m30 = tform.translation.x;
/*  404 */     this.m31 = tform.translation.y;
/*  405 */     this.m32 = tform.translation.z;
/*  406 */     this.m33 = 1.0F;
/*  407 */     this.affine = true;
/*  408 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTransformAndNonUniformScale(Transform tform, float scaleX, float scaleY, float scaleZ) {
/*  413 */     float[] quat = tform.rotation.getQuat();
/*  414 */     float qx = quat[0];
/*  415 */     float qy = quat[1];
/*  416 */     float qz = quat[2];
/*  417 */     float qs = quat[3];
/*      */     
/*  419 */     float tx = 2.0F * qx;
/*  420 */     float ty = 2.0F * qy;
/*  421 */     float tz = 2.0F * qz;
/*  422 */     float tsx = tx * qs;
/*  423 */     float tsy = ty * qs;
/*  424 */     float tsz = tz * qs;
/*  425 */     float txx = tx * qx;
/*  426 */     float txy = ty * qx;
/*  427 */     float txz = tz * qx;
/*  428 */     float tyy = ty * qy;
/*  429 */     float tyz = tz * qy;
/*  430 */     float tzz = tz * qz;
/*      */     
/*  432 */     this.m00 = (1.0F - tyy + tzz) * scaleX;
/*  433 */     this.m01 = (txy + tsz) * scaleY;
/*  434 */     this.m02 = (txz - tsy) * scaleZ;
/*  435 */     this.m03 = 0.0F;
/*      */     
/*  437 */     this.m10 = (txy - tsz) * scaleX;
/*  438 */     this.m11 = (1.0F - txx + tzz) * scaleY;
/*  439 */     this.m12 = (tyz + tsx) * scaleZ;
/*  440 */     this.m13 = 0.0F;
/*      */     
/*  442 */     this.m20 = (txz + tsy) * scaleX;
/*  443 */     this.m21 = (tyz - tsx) * scaleY;
/*  444 */     this.m22 = (1.0F - txx + tyy) * scaleZ;
/*  445 */     this.m23 = 0.0F;
/*      */     
/*  447 */     this.m30 = tform.translation.x;
/*  448 */     this.m31 = tform.translation.y;
/*  449 */     this.m32 = tform.translation.z;
/*  450 */     this.m33 = 1.0F;
/*  451 */     this.affine = true;
/*  452 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromRotation(float rx, float ry, float rz) {
/*  457 */     return fromTranslationRotationAndNonUniformScale(0.0F, 0.0F, 0.0F, rx, ry, rz, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTranslationRotation(float x, float y, float z, float rx, float ry, float rz) {
/*  462 */     return fromTranslationRotationAndNonUniformScale(x, y, z, rx, ry, rz, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTranslationAndNonUniformScale(float x, float y, float z, float scaleX, float scaleY, float scaleZ) {
/*  467 */     this.m00 = scaleX;
/*  468 */     this.m01 = 0.0F;
/*  469 */     this.m02 = 0.0F;
/*  470 */     this.m03 = 0.0F;
/*      */     
/*  472 */     this.m10 = 0.0F;
/*  473 */     this.m11 = scaleY;
/*  474 */     this.m12 = 0.0F;
/*  475 */     this.m13 = 0.0F;
/*      */     
/*  477 */     this.m20 = 0.0F;
/*  478 */     this.m21 = 0.0F;
/*  479 */     this.m22 = scaleZ;
/*  480 */     this.m23 = 0.0F;
/*      */     
/*  482 */     this.m30 = x;
/*  483 */     this.m31 = y;
/*  484 */     this.m32 = z;
/*  485 */     this.m33 = 1.0F;
/*  486 */     this.affine = true;
/*  487 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix fromTranslationRotationAndNonUniformScale(float x, float y, float z, float rx, float ry, float rz, float scaleX, float scaleY, float scaleZ) {
/*  492 */     float cr = (float)Math.cos(rx);
/*  493 */     float sr = (float)Math.sin(rx);
/*  494 */     float cp = (float)Math.cos(ry);
/*  495 */     float sp = (float)Math.sin(ry);
/*  496 */     float cy = (float)Math.cos(rz);
/*  497 */     float sy = (float)Math.sin(rz);
/*      */     
/*  499 */     float srsp = sr * sp;
/*  500 */     float crsp = cr * sp;
/*      */     
/*  502 */     this.m00 = cp * cy * scaleX;
/*  503 */     this.m01 = cp * sy * scaleX;
/*  504 */     this.m02 = -sp * scaleX;
/*  505 */     this.m03 = 0.0F;
/*      */     
/*  507 */     this.m10 = (srsp * cy - cr * sy) * scaleY;
/*  508 */     this.m11 = (srsp * sy + cr * cy) * scaleY;
/*  509 */     this.m12 = sr * cp * scaleY;
/*  510 */     this.m13 = 0.0F;
/*      */     
/*  512 */     this.m20 = (crsp * cy + sr * sy) * scaleZ;
/*  513 */     this.m21 = (crsp * sy - sr * cy) * scaleZ;
/*  514 */     this.m22 = cr * cp * scaleZ;
/*  515 */     this.m23 = 0.0F;
/*      */     
/*  517 */     this.m30 = x;
/*  518 */     this.m31 = y;
/*  519 */     this.m32 = z;
/*  520 */     this.m33 = 1.0F;
/*  521 */     this.affine = true;
/*  522 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix mult(Matrix right) {
/*  527 */     return mult(this, right, this);
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix mult(Matrix right, Matrix res) {
/*  532 */     return mult(this, right, res);
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix mult(Matrix left, Matrix right, Matrix res) {
/*  537 */     if (left.affine && right.affine)
/*  538 */       return multAffine(left, right, res); 
/*  539 */     if (right.affine) {
/*  540 */       return multAffineR(left, right, res);
/*      */     }
/*  542 */     return multGeneric(left, right, res);
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix multAffineR(Matrix left, Matrix right, Matrix dest) {
/*  547 */     float nm00 = left.m00 * right.m00 + left.m10 * right.m01 + left.m20 * right.m02;
/*  548 */     float nm01 = left.m01 * right.m00 + left.m11 * right.m01 + left.m21 * right.m02;
/*  549 */     float nm02 = left.m02 * right.m00 + left.m12 * right.m01 + left.m22 * right.m02;
/*  550 */     float nm03 = left.m03 * right.m00 + left.m13 * right.m01 + left.m23 * right.m02;
/*  551 */     float nm10 = left.m00 * right.m10 + left.m10 * right.m11 + left.m20 * right.m12;
/*  552 */     float nm11 = left.m01 * right.m10 + left.m11 * right.m11 + left.m21 * right.m12;
/*  553 */     float nm12 = left.m02 * right.m10 + left.m12 * right.m11 + left.m22 * right.m12;
/*  554 */     float nm13 = left.m03 * right.m10 + left.m13 * right.m11 + left.m23 * right.m12;
/*  555 */     float nm20 = left.m00 * right.m20 + left.m10 * right.m21 + left.m20 * right.m22;
/*  556 */     float nm21 = left.m01 * right.m20 + left.m11 * right.m21 + left.m21 * right.m22;
/*  557 */     float nm22 = left.m02 * right.m20 + left.m12 * right.m21 + left.m22 * right.m22;
/*  558 */     float nm23 = left.m03 * right.m20 + left.m13 * right.m21 + left.m23 * right.m22;
/*  559 */     float nm30 = left.m00 * right.m30 + left.m10 * right.m31 + left.m20 * right.m32 + left.m30;
/*  560 */     float nm31 = left.m01 * right.m30 + left.m11 * right.m31 + left.m21 * right.m32 + left.m31;
/*  561 */     float nm32 = left.m02 * right.m30 + left.m12 * right.m31 + left.m22 * right.m32 + left.m32;
/*  562 */     float nm33 = left.m03 * right.m30 + left.m13 * right.m31 + left.m23 * right.m32 + left.m33;
/*  563 */     dest.m00 = nm00;
/*  564 */     dest.m01 = nm01;
/*  565 */     dest.m02 = nm02;
/*  566 */     dest.m03 = nm03;
/*  567 */     dest.m10 = nm10;
/*  568 */     dest.m11 = nm11;
/*  569 */     dest.m12 = nm12;
/*  570 */     dest.m13 = nm13;
/*  571 */     dest.m20 = nm20;
/*  572 */     dest.m21 = nm21;
/*  573 */     dest.m22 = nm22;
/*  574 */     dest.m23 = nm23;
/*  575 */     dest.m30 = nm30;
/*  576 */     dest.m31 = nm31;
/*  577 */     dest.m32 = nm32;
/*  578 */     dest.m33 = nm33;
/*  579 */     dest.affine = false;
/*  580 */     return dest;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix multAffine(Matrix left, Matrix right, Matrix dest) {
/*  585 */     float nm00 = left.m00 * right.m00 + left.m10 * right.m01 + left.m20 * right.m02;
/*  586 */     float nm01 = left.m01 * right.m00 + left.m11 * right.m01 + left.m21 * right.m02;
/*  587 */     float nm02 = left.m02 * right.m00 + left.m12 * right.m01 + left.m22 * right.m02;
/*  588 */     float nm03 = left.m03;
/*  589 */     float nm10 = left.m00 * right.m10 + left.m10 * right.m11 + left.m20 * right.m12;
/*  590 */     float nm11 = left.m01 * right.m10 + left.m11 * right.m11 + left.m21 * right.m12;
/*  591 */     float nm12 = left.m02 * right.m10 + left.m12 * right.m11 + left.m22 * right.m12;
/*  592 */     float nm13 = left.m13;
/*  593 */     float nm20 = left.m00 * right.m20 + left.m10 * right.m21 + left.m20 * right.m22;
/*  594 */     float nm21 = left.m01 * right.m20 + left.m11 * right.m21 + left.m21 * right.m22;
/*  595 */     float nm22 = left.m02 * right.m20 + left.m12 * right.m21 + left.m22 * right.m22;
/*  596 */     float nm23 = left.m23;
/*  597 */     float nm30 = left.m00 * right.m30 + left.m10 * right.m31 + left.m20 * right.m32 + left.m30;
/*  598 */     float nm31 = left.m01 * right.m30 + left.m11 * right.m31 + left.m21 * right.m32 + left.m31;
/*  599 */     float nm32 = left.m02 * right.m30 + left.m12 * right.m31 + left.m22 * right.m32 + left.m32;
/*  600 */     float nm33 = left.m33;
/*  601 */     dest.m00 = nm00;
/*  602 */     dest.m01 = nm01;
/*  603 */     dest.m02 = nm02;
/*  604 */     dest.m03 = nm03;
/*  605 */     dest.m10 = nm10;
/*  606 */     dest.m11 = nm11;
/*  607 */     dest.m12 = nm12;
/*  608 */     dest.m13 = nm13;
/*  609 */     dest.m20 = nm20;
/*  610 */     dest.m21 = nm21;
/*  611 */     dest.m22 = nm22;
/*  612 */     dest.m23 = nm23;
/*  613 */     dest.m30 = nm30;
/*  614 */     dest.m31 = nm31;
/*  615 */     dest.m32 = nm32;
/*  616 */     dest.m33 = nm33;
/*  617 */     dest.affine = true;
/*  618 */     return dest;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix multGeneric(Matrix left, Matrix right, Matrix dest) {
/*  623 */     float nm00 = left.m00 * right.m00 + left.m10 * right.m01 + left.m20 * right.m02 + left.m30 * right.m03;
/*  624 */     float nm01 = left.m01 * right.m00 + left.m11 * right.m01 + left.m21 * right.m02 + left.m31 * right.m03;
/*  625 */     float nm02 = left.m02 * right.m00 + left.m12 * right.m01 + left.m22 * right.m02 + left.m32 * right.m03;
/*  626 */     float nm03 = left.m03 * right.m00 + left.m13 * right.m01 + left.m23 * right.m02 + left.m33 * right.m03;
/*  627 */     float nm10 = left.m00 * right.m10 + left.m10 * right.m11 + left.m20 * right.m12 + left.m30 * right.m13;
/*  628 */     float nm11 = left.m01 * right.m10 + left.m11 * right.m11 + left.m21 * right.m12 + left.m31 * right.m13;
/*  629 */     float nm12 = left.m02 * right.m10 + left.m12 * right.m11 + left.m22 * right.m12 + left.m32 * right.m13;
/*  630 */     float nm13 = left.m03 * right.m10 + left.m13 * right.m11 + left.m23 * right.m12 + left.m33 * right.m13;
/*  631 */     float nm20 = left.m00 * right.m20 + left.m10 * right.m21 + left.m20 * right.m22 + left.m30 * right.m23;
/*  632 */     float nm21 = left.m01 * right.m20 + left.m11 * right.m21 + left.m21 * right.m22 + left.m31 * right.m23;
/*  633 */     float nm22 = left.m02 * right.m20 + left.m12 * right.m21 + left.m22 * right.m22 + left.m32 * right.m23;
/*  634 */     float nm23 = left.m03 * right.m20 + left.m13 * right.m21 + left.m23 * right.m22 + left.m33 * right.m23;
/*  635 */     float nm30 = left.m00 * right.m30 + left.m10 * right.m31 + left.m20 * right.m32 + left.m30 * right.m33;
/*  636 */     float nm31 = left.m01 * right.m30 + left.m11 * right.m31 + left.m21 * right.m32 + left.m31 * right.m33;
/*  637 */     float nm32 = left.m02 * right.m30 + left.m12 * right.m31 + left.m22 * right.m32 + left.m32 * right.m33;
/*  638 */     float nm33 = left.m03 * right.m30 + left.m13 * right.m31 + left.m23 * right.m32 + left.m33 * right.m33;
/*      */     
/*  640 */     dest.m00 = nm00;
/*  641 */     dest.m01 = nm01;
/*  642 */     dest.m02 = nm02;
/*  643 */     dest.m03 = nm03;
/*  644 */     dest.m10 = nm10;
/*  645 */     dest.m11 = nm11;
/*  646 */     dest.m12 = nm12;
/*  647 */     dest.m13 = nm13;
/*  648 */     dest.m20 = nm20;
/*  649 */     dest.m21 = nm21;
/*  650 */     dest.m22 = nm22;
/*  651 */     dest.m23 = nm23;
/*  652 */     dest.m30 = nm30;
/*  653 */     dest.m31 = nm31;
/*  654 */     dest.m32 = nm32;
/*  655 */     dest.m33 = nm33;
/*  656 */     dest.affine = false;
/*  657 */     return dest;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix perspectiveProjectionPick(float x, float y, float pickwidth, float pickheight, float viewx, float viewy, float viewwidth, float viewheight, float fov, float near, float far) {
/*  665 */     float sx = viewwidth / pickwidth;
/*  666 */     float sy = viewheight / pickheight;
/*  667 */     float tx = (viewwidth + 2.0F * (viewx - x)) / pickwidth;
/*  668 */     float ty = (viewheight + 2.0F * (viewy - y)) / pickheight;
/*      */     
/*  670 */     Matrix pick = new Matrix();
/*  671 */     pick.m00 = sx;
/*  672 */     pick.m01 = 0.0F;
/*  673 */     pick.m02 = 0.0F;
/*  674 */     pick.m03 = 0.0F;
/*      */     
/*  676 */     pick.m10 = 0.0F;
/*  677 */     pick.m11 = sy;
/*  678 */     pick.m12 = 0.0F;
/*  679 */     pick.m13 = 0.0F;
/*      */     
/*  681 */     pick.m20 = 0.0F;
/*  682 */     pick.m21 = 0.0F;
/*  683 */     pick.m22 = 1.0F;
/*  684 */     pick.m23 = 0.0F;
/*      */     
/*  686 */     pick.m30 = tx;
/*  687 */     pick.m31 = ty;
/*  688 */     pick.m32 = 0.0F;
/*  689 */     pick.m33 = 1.0F;
/*  690 */     pick.affine = false;
/*      */     
/*  692 */     Matrix proj = new Matrix();
/*  693 */     proj.perspectiveProjection(viewwidth / viewheight, fov, near, far);
/*      */     
/*  695 */     mult(pick, proj, this);
/*      */     
/*  697 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix perspectiveProjection(float aspect, float verticalfov, float near, float far) {
/*  702 */     float height = 2.0F * near * (float)Math.tan(Math.toRadians(verticalfov) * 0.5D);
/*  703 */     float width = height * aspect;
/*      */     
/*  705 */     identity();
/*      */     
/*  707 */     this.m00 = 2.0F * near / width;
/*  708 */     this.m11 = 2.0F * near / height;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  714 */     this.m22 = -(far + near) / (far - near);
/*  715 */     this.m23 = -1.0F;
/*  716 */     this.m32 = -2.0F * near * far / (far - near);
/*  717 */     this.m33 = 0.0F;
/*  718 */     this.affine = false;
/*  719 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix orthoProjection(float left, float right, float top, float bottom, float near, float far) {
/*  724 */     identity();
/*      */     
/*  726 */     this.m00 = 2.0F / (right - left);
/*  727 */     this.m11 = 2.0F / (top - bottom);
/*  728 */     this.m22 = 2.0F / (far - near);
/*      */     
/*  730 */     this.m30 = (left + right) / (left - right);
/*  731 */     this.m31 = (top + bottom) / (bottom - top);
/*  732 */     this.m32 = -(far + near) / (far - near);
/*  733 */     this.m33 = 1.0F;
/*  734 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix scaleAndTranslate2D(float x, float y, float width, float height) {
/*  739 */     this.m00 = width;
/*  740 */     this.m11 = height;
/*  741 */     this.m22 = 1.0F;
/*      */     
/*  743 */     this.m30 = x;
/*  744 */     this.m31 = y;
/*  745 */     this.m33 = 1.0F;
/*  746 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix setAxisX(float x, float y, float z) {
/*  751 */     this.m00 = x;
/*  752 */     this.m01 = y;
/*  753 */     this.m02 = z;
/*  754 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix setAxisY(float x, float y, float z) {
/*  759 */     this.m10 = x;
/*  760 */     this.m11 = y;
/*  761 */     this.m12 = z;
/*  762 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix setAxisZ(float x, float y, float z) {
/*  767 */     this.m20 = x;
/*  768 */     this.m21 = y;
/*  769 */     this.m22 = z;
/*  770 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix scale(float scale) {
/*  775 */     this.m00 *= scale;
/*  776 */     this.m01 *= scale;
/*  777 */     this.m02 *= scale;
/*  778 */     this.m10 *= scale;
/*  779 */     this.m11 *= scale;
/*  780 */     this.m12 *= scale;
/*  781 */     this.m20 *= scale;
/*  782 */     this.m21 *= scale;
/*  783 */     this.m22 *= scale;
/*  784 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix scaleNonUniform(float scaleX, float scaleY, float scaleZ) {
/*  789 */     this.m00 *= scaleX;
/*  790 */     this.m01 *= scaleX;
/*  791 */     this.m02 *= scaleX;
/*  792 */     this.m10 *= scaleY;
/*  793 */     this.m11 *= scaleY;
/*  794 */     this.m12 *= scaleY;
/*  795 */     this.m20 *= scaleZ;
/*  796 */     this.m21 *= scaleZ;
/*  797 */     this.m22 *= scaleZ;
/*  798 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix createIdentity() {
/*  803 */     return new Matrix(identityArray);
/*      */   }
/*      */ 
/*      */   
/*      */   public static Matrix staticIdentity() {
/*  808 */     return identityMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public void getTranslation(Vector3f trn) {
/*  813 */     trn.x = this.m20;
/*  814 */     trn.y = this.m21;
/*  815 */     trn.z = this.m22;
/*      */   }
/*      */ 
/*      */   
/*      */   public void transformInPlace(Vector3f vec) {
/*  820 */     float x = this.m00 * vec.x + this.m10 * vec.y + this.m20 * vec.z + this.m30;
/*  821 */     float y = this.m01 * vec.x + this.m11 * vec.y + this.m21 * vec.z + this.m31;
/*  822 */     float z = this.m02 * vec.x + this.m12 * vec.y + this.m22 * vec.z + this.m32;
/*  823 */     vec.x = x;
/*  824 */     vec.y = y;
/*  825 */     vec.z = z;
/*      */   }
/*      */ 
/*      */   
/*      */   public void rotateInPlace(Vector3f vec) {
/*  830 */     float x = this.m00 * vec.x + this.m10 * vec.y + this.m20 * vec.z;
/*  831 */     float y = this.m01 * vec.x + this.m11 * vec.y + this.m21 * vec.z;
/*  832 */     float z = this.m02 * vec.x + this.m12 * vec.y + this.m22 * vec.z;
/*  833 */     vec.x = x;
/*  834 */     vec.y = y;
/*  835 */     vec.z = z;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void finalize() throws Throwable {
/*  841 */     delete();
/*  842 */     super.finalize();
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix fromMatrix4f(Matrix4f mat) {
/*  847 */     this.m00 = mat.m00;
/*  848 */     this.m01 = mat.m10;
/*  849 */     this.m02 = mat.m20;
/*  850 */     this.m03 = mat.m30;
/*      */     
/*  852 */     this.m10 = mat.m01;
/*  853 */     this.m11 = mat.m11;
/*  854 */     this.m12 = mat.m21;
/*  855 */     this.m13 = mat.m31;
/*      */     
/*  857 */     this.m20 = mat.m02;
/*  858 */     this.m21 = mat.m12;
/*  859 */     this.m22 = mat.m22;
/*  860 */     this.m23 = mat.m32;
/*      */     
/*  862 */     this.m30 = mat.m03;
/*  863 */     this.m31 = mat.m13;
/*  864 */     this.m32 = mat.m23;
/*  865 */     this.m33 = mat.m33;
/*  866 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m00() {
/*  871 */     return this.m00;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m01() {
/*  876 */     return this.m01;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m02() {
/*  881 */     return this.m02;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m03() {
/*  886 */     return this.m03;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m10() {
/*  891 */     return this.m10;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m11() {
/*  896 */     return this.m11;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m12() {
/*  901 */     return this.m12;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m13() {
/*  906 */     return this.m13;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m20() {
/*  911 */     return this.m20;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m21() {
/*  916 */     return this.m21;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m22() {
/*  921 */     return this.m22;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m23() {
/*  926 */     return this.m23;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m30() {
/*  931 */     return this.m30;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m31() {
/*  936 */     return this.m31;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m32() {
/*  941 */     return this.m32;
/*      */   }
/*      */ 
/*      */   
/*      */   public float _m33() {
/*  946 */     return this.m33;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m00(float m) {
/*  951 */     this.m00 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m01(float m) {
/*  956 */     this.m01 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m02(float m) {
/*  961 */     this.m02 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m03(float m) {
/*  966 */     this.m13 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m10(float m) {
/*  971 */     this.m10 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m11(float m) {
/*  976 */     this.m11 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m12(float m) {
/*  981 */     this.m12 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m13(float m) {
/*  986 */     this.m03 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m20(float m) {
/*  991 */     this.m20 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m21(float m) {
/*  996 */     this.m21 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m22(float m) {
/* 1001 */     this.m22 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m23(float m) {
/* 1006 */     this.m23 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m30(float m) {
/* 1011 */     this.m30 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m31(float m) {
/* 1016 */     this.m31 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m32(float m) {
/* 1021 */     this.m32 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public void m33(float m) {
/* 1026 */     this.m33 = m;
/*      */   }
/*      */ 
/*      */   
/*      */   public float[] put(float[] arr, int offset) {
/* 1031 */     arr[offset + 0] = this.m00;
/* 1032 */     arr[offset + 1] = this.m01;
/* 1033 */     arr[offset + 2] = this.m02;
/* 1034 */     arr[offset + 3] = this.m03;
/*      */     
/* 1036 */     arr[offset + 4] = this.m10;
/* 1037 */     arr[offset + 5] = this.m11;
/* 1038 */     arr[offset + 6] = this.m12;
/* 1039 */     arr[offset + 7] = this.m13;
/*      */     
/* 1041 */     arr[offset + 8] = this.m20;
/* 1042 */     arr[offset + 9] = this.m21;
/* 1043 */     arr[offset + 10] = this.m22;
/* 1044 */     arr[offset + 11] = this.m23;
/*      */     
/* 1046 */     arr[offset + 12] = this.m30;
/* 1047 */     arr[offset + 13] = this.m31;
/* 1048 */     arr[offset + 14] = this.m32;
/* 1049 */     arr[offset + 15] = this.m33;
/* 1050 */     return arr;
/*      */   }
/*      */ 
/*      */   
/*      */   public FloatBuffer put(FloatBuffer buffer) {
/* 1055 */     buffer.put(this.m00);
/* 1056 */     buffer.put(this.m01);
/* 1057 */     buffer.put(this.m02);
/* 1058 */     buffer.put(this.m03);
/*      */     
/* 1060 */     buffer.put(this.m10);
/* 1061 */     buffer.put(this.m11);
/* 1062 */     buffer.put(this.m12);
/* 1063 */     buffer.put(this.m13);
/*      */     
/* 1065 */     buffer.put(this.m20);
/* 1066 */     buffer.put(this.m21);
/* 1067 */     buffer.put(this.m22);
/* 1068 */     buffer.put(this.m23);
/*      */     
/* 1070 */     buffer.put(this.m30);
/* 1071 */     buffer.put(this.m31);
/* 1072 */     buffer.put(this.m32);
/* 1073 */     buffer.put(this.m33);
/* 1074 */     return buffer;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\Matrix.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */