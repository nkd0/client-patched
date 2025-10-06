/*      */ package com.wurmonline.client.renderer.model.collada.math;
/*      */ 
/*      */ import com.wurmonline.math.FastMath;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.io.Externalizable;
/*      */ import java.io.IOException;
/*      */ import java.io.ObjectInput;
/*      */ import java.io.ObjectOutput;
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
/*      */ public final class Quaternion
/*      */   implements Externalizable, Cloneable
/*      */ {
/*   25 */   private static final Logger logger = Logger.getLogger(Quaternion.class.getName());
/*      */   
/*      */   private static final long serialVersionUID = 1L;
/*      */   
/*      */   public float x;
/*      */   
/*      */   public float y;
/*      */   
/*      */   public float z;
/*      */   
/*      */   public float w;
/*      */   
/*      */   public Quaternion() {
/*   38 */     this.x = 0.0F;
/*   39 */     this.y = 0.0F;
/*   40 */     this.z = 0.0F;
/*   41 */     this.w = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion(float x, float y, float z, float w) {
/*   59 */     this.x = x;
/*   60 */     this.y = y;
/*   61 */     this.z = z;
/*   62 */     this.w = w;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void set(float x, float y, float z, float w) {
/*   80 */     this.x = x;
/*   81 */     this.y = y;
/*   82 */     this.z = z;
/*   83 */     this.w = w;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion set(Quaternion q) {
/*   97 */     this.x = q.x;
/*   98 */     this.y = q.y;
/*   99 */     this.z = q.z;
/*  100 */     this.w = q.w;
/*  101 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion(float[] angles) {
/*  114 */     fromAngles(angles);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion(Quaternion q1, Quaternion q2, float interp) {
/*  130 */     slerp(q1, q2, interp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion(Quaternion q) {
/*  142 */     this.x = q.x;
/*  143 */     this.y = q.y;
/*  144 */     this.z = q.z;
/*  145 */     this.w = q.w;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadIdentity() {
/*  159 */     identity();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void identity() {
/*  169 */     this.x = this.y = this.z = 0.0F;
/*  170 */     this.w = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isIdentity() {
/*  178 */     return (this.x == 0.0F && this.y == 0.0F && this.z == 0.0F && this.w == 1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void fromAngles(float[] angles) {
/*  190 */     if (angles.length != 3) {
/*  191 */       throw new IllegalArgumentException("Angles array must have three elements");
/*      */     }
/*  193 */     fromAngles(angles[0], angles[1], angles[2]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromAngles(float yaw, float roll, float pitch) {
/*  217 */     float angle = pitch * 0.5F;
/*  218 */     float sinPitch = FastMath.sin(angle);
/*  219 */     float cosPitch = FastMath.cos(angle);
/*  220 */     angle = roll * 0.5F;
/*  221 */     float sinRoll = FastMath.sin(angle);
/*  222 */     float cosRoll = FastMath.cos(angle);
/*  223 */     angle = yaw * 0.5F;
/*  224 */     float sinYaw = FastMath.sin(angle);
/*  225 */     float cosYaw = FastMath.cos(angle);
/*      */ 
/*      */     
/*  228 */     float cosRollXcosPitch = cosRoll * cosPitch;
/*  229 */     float sinRollXsinPitch = sinRoll * sinPitch;
/*  230 */     float cosRollXsinPitch = cosRoll * sinPitch;
/*  231 */     float sinRollXcosPitch = sinRoll * cosPitch;
/*      */     
/*  233 */     this.w = cosRollXcosPitch * cosYaw - sinRollXsinPitch * sinYaw;
/*  234 */     this.x = cosRollXcosPitch * sinYaw + sinRollXsinPitch * cosYaw;
/*  235 */     this.y = sinRollXcosPitch * cosYaw + cosRollXsinPitch * sinYaw;
/*  236 */     this.z = cosRollXsinPitch * cosYaw - sinRollXcosPitch * sinYaw;
/*      */     
/*  238 */     normalize();
/*  239 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] toAngles(float[] angles) {
/*  255 */     if (angles == null) {
/*  256 */       angles = new float[3];
/*  257 */     } else if (angles.length != 3) {
/*  258 */       throw new IllegalArgumentException("Angles array must have three elements");
/*      */     } 
/*  260 */     float sqw = this.w * this.w;
/*  261 */     float sqx = this.x * this.x;
/*  262 */     float sqy = this.y * this.y;
/*  263 */     float sqz = this.z * this.z;
/*  264 */     float unit = sqx + sqy + sqz + sqw;
/*      */ 
/*      */     
/*  267 */     float test = this.x * this.y + this.z * this.w;
/*  268 */     if (test > 0.499D * unit) {
/*      */       
/*  270 */       angles[1] = 2.0F * FastMath.atan2(this.x, this.w);
/*  271 */       angles[2] = 1.5707964F;
/*  272 */       angles[0] = 0.0F;
/*      */     }
/*  274 */     else if (test < -0.499D * unit) {
/*      */       
/*  276 */       angles[1] = -2.0F * FastMath.atan2(this.x, this.w);
/*  277 */       angles[2] = -1.5707964F;
/*  278 */       angles[0] = 0.0F;
/*      */     }
/*      */     else {
/*      */       
/*  282 */       angles[1] = FastMath.atan2(2.0F * this.y * this.w - 2.0F * this.x * this.z, sqx - sqy - sqz + sqw);
/*      */ 
/*      */       
/*  285 */       angles[2] = FastMath.asin(2.0F * test / unit);
/*  286 */       angles[0] = FastMath.atan2(2.0F * this.x * this.w - 2.0F * this.y * this.z, -sqx + sqy - sqz + sqw);
/*      */     } 
/*      */ 
/*      */     
/*  290 */     return angles;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromRotationMatrix(Matrix3f matrix) {
/*  304 */     return fromRotationMatrix(matrix.m00, matrix.m01, matrix.m02, matrix.m10, matrix.m11, matrix.m12, matrix.m20, matrix.m21, matrix.m22);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromRotationMatrix(Matrix4f matrix) {
/*  310 */     return fromRotationMatrix(matrix.m00, matrix.m01, matrix.m02, matrix.m10, matrix.m11, matrix.m12, matrix.m20, matrix.m21, matrix.m22);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromRotationMatrix(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22) {
/*  323 */     float t = m00 + m11 + m22;
/*      */ 
/*      */     
/*  326 */     if (t >= 0.0F) {
/*      */       
/*  328 */       float s = FastMath.sqrt(t + 1.0F);
/*  329 */       this.w = 0.5F * s;
/*  330 */       s = 0.5F / s;
/*  331 */       this.x = (m21 - m12) * s;
/*  332 */       this.y = (m02 - m20) * s;
/*  333 */       this.z = (m10 - m01) * s;
/*      */     }
/*  335 */     else if (m00 > m11 && m00 > m22) {
/*      */       
/*  337 */       float s = FastMath.sqrt(1.0F + m00 - m11 - m22);
/*  338 */       this.x = s * 0.5F;
/*  339 */       s = 0.5F / s;
/*  340 */       this.y = (m10 + m01) * s;
/*  341 */       this.z = (m02 + m20) * s;
/*  342 */       this.w = (m21 - m12) * s;
/*      */     }
/*  344 */     else if (m11 > m22) {
/*      */       
/*  346 */       float s = FastMath.sqrt(1.0F + m11 - m00 - m22);
/*  347 */       this.y = s * 0.5F;
/*  348 */       s = 0.5F / s;
/*  349 */       this.x = (m10 + m01) * s;
/*  350 */       this.z = (m21 + m12) * s;
/*  351 */       this.w = (m02 - m20) * s;
/*      */     }
/*      */     else {
/*      */       
/*  355 */       float s = FastMath.sqrt(1.0F + m22 - m00 - m11);
/*  356 */       this.z = s * 0.5F;
/*  357 */       s = 0.5F / s;
/*  358 */       this.x = (m02 + m20) * s;
/*  359 */       this.y = (m21 + m12) * s;
/*  360 */       this.w = (m10 - m01) * s;
/*      */     } 
/*      */     
/*  363 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f toRotationMatrix() {
/*  375 */     Matrix3f matrix = new Matrix3f();
/*  376 */     return toRotationMatrix(matrix);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix3f toRotationMatrix(Matrix3f result) {
/*  390 */     float norm = norm();
/*      */ 
/*      */     
/*  393 */     float s = (norm == 1.0F) ? 2.0F : ((norm > 0.0F) ? (2.0F / norm) : 0.0F);
/*      */ 
/*      */ 
/*      */     
/*  397 */     float xs = this.x * s;
/*  398 */     float ys = this.y * s;
/*  399 */     float zs = this.z * s;
/*  400 */     float xx = this.x * xs;
/*  401 */     float xy = this.x * ys;
/*  402 */     float xz = this.x * zs;
/*  403 */     float xw = this.w * xs;
/*  404 */     float yy = this.y * ys;
/*  405 */     float yz = this.y * zs;
/*  406 */     float yw = this.w * ys;
/*  407 */     float zz = this.z * zs;
/*  408 */     float zw = this.w * zs;
/*      */ 
/*      */     
/*  411 */     result.m00 = 1.0F - yy + zz;
/*  412 */     result.m01 = xy - zw;
/*  413 */     result.m02 = xz + yw;
/*  414 */     result.m10 = xy + zw;
/*  415 */     result.m11 = 1.0F - xx + zz;
/*  416 */     result.m12 = yz - xw;
/*  417 */     result.m20 = xz - yw;
/*  418 */     result.m21 = yz + xw;
/*  419 */     result.m22 = 1.0F - xx + yy;
/*      */     
/*  421 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f toRotationMatrix(Matrix4f result) {
/*  437 */     float norm = norm();
/*      */ 
/*      */     
/*  440 */     float s = (norm == 1.0F) ? 2.0F : ((norm > 0.0F) ? (2.0F / norm) : 0.0F);
/*      */ 
/*      */ 
/*      */     
/*  444 */     float xs = this.x * s;
/*  445 */     float ys = this.y * s;
/*  446 */     float zs = this.z * s;
/*  447 */     float xx = this.x * xs;
/*  448 */     float xy = this.x * ys;
/*  449 */     float xz = this.x * zs;
/*  450 */     float xw = this.w * xs;
/*  451 */     float yy = this.y * ys;
/*  452 */     float yz = this.y * zs;
/*  453 */     float yw = this.w * ys;
/*  454 */     float zz = this.z * zs;
/*  455 */     float zw = this.w * zs;
/*      */ 
/*      */     
/*  458 */     result.m00 = 1.0F - yy + zz;
/*  459 */     result.m01 = xy - zw;
/*  460 */     result.m02 = xz + yw;
/*  461 */     result.m10 = xy + zw;
/*  462 */     result.m11 = 1.0F - xx + zz;
/*  463 */     result.m12 = yz - xw;
/*  464 */     result.m20 = xz - yw;
/*  465 */     result.m21 = yz + xw;
/*  466 */     result.m22 = 1.0F - xx + yy;
/*      */     
/*  468 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getRotationColumn(int i) throws Exception {
/*  481 */     return getRotationColumn(i, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getRotationColumn(int i, Vector3f store) throws Exception {
/*  498 */     if (store == null) {
/*  499 */       store = new Vector3f();
/*      */     }
/*  501 */     float norm = norm();
/*  502 */     if (norm != 1.0F)
/*      */     {
/*  504 */       norm = FastMath.invSqrt(norm);
/*      */     }
/*      */     
/*  507 */     float xx = this.x * this.x * norm;
/*  508 */     float xy = this.x * this.y * norm;
/*  509 */     float xz = this.x * this.z * norm;
/*  510 */     float xw = this.x * this.w * norm;
/*  511 */     float yy = this.y * this.y * norm;
/*  512 */     float yz = this.y * this.z * norm;
/*  513 */     float yw = this.y * this.w * norm;
/*  514 */     float zz = this.z * this.z * norm;
/*  515 */     float zw = this.z * this.w * norm;
/*      */     
/*  517 */     switch (i) {
/*      */       
/*      */       case 0:
/*  520 */         store.x = 1.0F - 2.0F * (yy + zz);
/*  521 */         store.y = 2.0F * (xy + zw);
/*  522 */         store.z = 2.0F * (xz - yw);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  539 */         return store;case 1: store.x = 2.0F * (xy - zw); store.y = 1.0F - 2.0F * (xx + zz); store.z = 2.0F * (yz + xw); return store;case 2: store.x = 2.0F * (xz + yw); store.y = 2.0F * (yz - xw); store.z = 1.0F - 2.0F * (xx + yy); return store;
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
/*      */ 
/*      */   
/*      */   public Quaternion fromAngleAxis(float angle, Vector3f axis) {
/*  556 */     Vector3f normAxis = axis.normalize();
/*  557 */     fromAngleNormalAxis(angle, normAxis);
/*  558 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromAngleNormalAxis(float angle, Vector3f axis) {
/*  572 */     if (axis.x == 0.0F && axis.y == 0.0F && axis.z == 0.0F) {
/*      */       
/*  574 */       loadIdentity();
/*      */     }
/*      */     else {
/*      */       
/*  578 */       float halfAngle = 0.5F * angle;
/*  579 */       float sin = FastMath.sin(halfAngle);
/*  580 */       this.w = FastMath.cos(halfAngle);
/*  581 */       this.x = sin * axis.x;
/*  582 */       this.y = sin * axis.y;
/*  583 */       this.z = sin * axis.z;
/*      */     } 
/*  585 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float toAngleAxis(Vector3f axisStore) {
/*  600 */     float angle, sqrLength = this.x * this.x + this.y * this.y + this.z * this.z;
/*      */     
/*  602 */     if (sqrLength == 0.0F) {
/*      */       
/*  604 */       angle = 0.0F;
/*  605 */       if (axisStore != null)
/*      */       {
/*  607 */         axisStore.x = 1.0F;
/*  608 */         axisStore.y = 0.0F;
/*  609 */         axisStore.z = 0.0F;
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  614 */       angle = 2.0F * FastMath.acos(this.w);
/*  615 */       if (axisStore != null) {
/*      */         
/*  617 */         float invLength = 1.0F / FastMath.sqrt(sqrLength);
/*  618 */         axisStore.x = this.x * invLength;
/*  619 */         axisStore.y = this.y * invLength;
/*  620 */         axisStore.z = this.z * invLength;
/*      */       } 
/*      */     } 
/*      */     
/*  624 */     return angle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion slerp(Quaternion q1, Quaternion q2, float t) {
/*  641 */     if (q1.x == q2.x && q1.y == q2.y && q1.z == q2.z && q1.w == q2.w) {
/*      */       
/*  643 */       set(q1);
/*  644 */       return this;
/*      */     } 
/*      */     
/*  647 */     float result = q1.x * q2.x + q1.y * q2.y + q1.z * q2.z + q1.w * q2.w;
/*      */     
/*  649 */     if (result < 0.0F) {
/*      */ 
/*      */       
/*  652 */       q2.x = -q2.x;
/*  653 */       q2.y = -q2.y;
/*  654 */       q2.z = -q2.z;
/*  655 */       q2.w = -q2.w;
/*  656 */       result = -result;
/*      */     } 
/*      */ 
/*      */     
/*  660 */     float scale0 = 1.0F - t;
/*  661 */     float scale1 = t;
/*      */ 
/*      */ 
/*      */     
/*  665 */     if (1.0F - result > 0.1F) {
/*      */ 
/*      */       
/*  668 */       float theta = FastMath.acos(result);
/*  669 */       float invSinTheta = 1.0F / FastMath.sin(theta);
/*      */ 
/*      */ 
/*      */       
/*  673 */       scale0 = FastMath.sin((1.0F - t) * theta) * invSinTheta;
/*  674 */       scale1 = FastMath.sin(t * theta) * invSinTheta;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  680 */     this.x = scale0 * q1.x + scale1 * q2.x;
/*  681 */     this.y = scale0 * q1.y + scale1 * q2.y;
/*  682 */     this.z = scale0 * q1.z + scale1 * q2.z;
/*  683 */     this.w = scale0 * q1.w + scale1 * q2.w;
/*      */ 
/*      */     
/*  686 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void slerp(Quaternion q2, float changeAmnt) {
/*  700 */     if (this.x == q2.x && this.y == q2.y && this.z == q2.z && this.w == q2.w) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  705 */     float result = this.x * q2.x + this.y * q2.y + this.z * q2.z + this.w * q2.w;
/*      */     
/*  707 */     if (result < 0.0F) {
/*      */ 
/*      */       
/*  710 */       q2.x = -q2.x;
/*  711 */       q2.y = -q2.y;
/*  712 */       q2.z = -q2.z;
/*  713 */       q2.w = -q2.w;
/*  714 */       result = -result;
/*      */     } 
/*      */ 
/*      */     
/*  718 */     float scale0 = 1.0F - changeAmnt;
/*  719 */     float scale1 = changeAmnt;
/*      */ 
/*      */ 
/*      */     
/*  723 */     if (1.0F - result > 0.1F) {
/*      */ 
/*      */ 
/*      */       
/*  727 */       float theta = FastMath.acos(result);
/*  728 */       float invSinTheta = 1.0F / FastMath.sin(theta);
/*      */ 
/*      */ 
/*      */       
/*  732 */       scale0 = FastMath.sin((1.0F - changeAmnt) * theta) * invSinTheta;
/*  733 */       scale1 = FastMath.sin(changeAmnt * theta) * invSinTheta;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  739 */     this.x = scale0 * this.x + scale1 * q2.x;
/*  740 */     this.y = scale0 * this.y + scale1 * q2.y;
/*  741 */     this.z = scale0 * this.z + scale1 * q2.z;
/*  742 */     this.w = scale0 * this.w + scale1 * q2.w;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion add(Quaternion q) {
/*  756 */     return new Quaternion(this.x + q.x, this.y + q.y, this.z + q.z, this.w + q.w);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion addLocal(Quaternion q) {
/*  770 */     this.x += q.x;
/*  771 */     this.y += q.y;
/*  772 */     this.z += q.z;
/*  773 */     this.w += q.w;
/*  774 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion subtract(Quaternion q) {
/*  788 */     return new Quaternion(this.x - q.x, this.y - q.y, this.z - q.z, this.w - q.w);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion subtractLocal(Quaternion q) {
/*  802 */     this.x -= q.x;
/*  803 */     this.y -= q.y;
/*  804 */     this.z -= q.z;
/*  805 */     this.w -= q.w;
/*  806 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion mult(Quaternion q) {
/*  821 */     return mult(q, (Quaternion)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion mult(Quaternion q, Quaternion res) {
/*  842 */     if (res == null)
/*  843 */       res = new Quaternion(); 
/*  844 */     float qw = q.w, qx = q.x, qy = q.y, qz = q.z;
/*  845 */     res.x = this.x * qw + this.y * qz - this.z * qy + this.w * qx;
/*  846 */     res.y = -this.x * qz + this.y * qw + this.z * qx + this.w * qy;
/*  847 */     res.z = this.x * qy - this.y * qx + this.z * qw + this.w * qz;
/*  848 */     res.w = -this.x * qx - this.y * qy - this.z * qz + this.w * qw;
/*  849 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void apply(Matrix3f matrix) {
/*  861 */     float oldX = this.x, oldY = this.y, oldZ = this.z, oldW = this.w;
/*  862 */     fromRotationMatrix(matrix);
/*  863 */     float tempX = this.x, tempY = this.y, tempZ = this.z, tempW = this.w;
/*      */     
/*  865 */     this.x = oldX * tempW + oldY * tempZ - oldZ * tempY + oldW * tempX;
/*  866 */     this.y = -oldX * tempZ + oldY * tempW + oldZ * tempX + oldW * tempY;
/*  867 */     this.z = oldX * tempY - oldY * tempX + oldZ * tempW + oldW * tempZ;
/*  868 */     this.w = -oldX * tempX - oldY * tempY - oldZ * tempZ + oldW * tempW;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromAxes(Vector3f[] axis) {
/*  885 */     if (axis.length != 3)
/*  886 */       throw new IllegalArgumentException("Axis array must have three elements"); 
/*  887 */     return fromAxes(axis[0], axis[1], axis[2]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion fromAxes(Vector3f xAxis, Vector3f yAxis, Vector3f zAxis) {
/*  907 */     return fromRotationMatrix(xAxis.x, yAxis.x, zAxis.x, xAxis.y, yAxis.y, zAxis.y, xAxis.z, yAxis.z, zAxis.z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toAxes(Vector3f[] axis) {
/*  921 */     Matrix3f tempMat = toRotationMatrix();
/*  922 */     axis[0] = tempMat.getColumn(0, axis[0]);
/*  923 */     axis[1] = tempMat.getColumn(1, axis[1]);
/*  924 */     axis[2] = tempMat.getColumn(2, axis[2]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f mult(Vector3f v) {
/*  938 */     return mult(v, (Vector3f)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f multLocal(Vector3f v) {
/*  955 */     float tempX = this.w * this.w * v.x + 2.0F * this.y * this.w * v.z - 2.0F * this.z * this.w * v.y + this.x * this.x * v.x + 2.0F * this.y * this.x * v.y + 2.0F * this.z * this.x * v.z - this.z * this.z * v.x - this.y * this.y * v.x;
/*      */     
/*  957 */     float tempY = 2.0F * this.x * this.y * v.x + this.y * this.y * v.y + 2.0F * this.z * this.y * v.z + 2.0F * this.w * this.z * v.x - this.z * this.z * v.y + this.w * this.w * v.y - 2.0F * this.x * this.w * v.z - this.x * this.x * v.y;
/*      */     
/*  959 */     v.z = 2.0F * this.x * this.z * v.x + 2.0F * this.y * this.z * v.y + this.z * this.z * v.z - 2.0F * this.w * this.y * v.x - this.y * this.y * v.z + 2.0F * this.w * this.x * v.y - this.x * this.x * v.z + this.w * this.w * v.z;
/*      */     
/*  961 */     v.x = tempX;
/*  962 */     v.y = tempY;
/*  963 */     return v;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion multLocal(Quaternion q) {
/*  977 */     float x1 = this.x * q.w + this.y * q.z - this.z * q.y + this.w * q.x;
/*  978 */     float y1 = -this.x * q.z + this.y * q.w + this.z * q.x + this.w * q.y;
/*  979 */     float z1 = this.x * q.y - this.y * q.x + this.z * q.w + this.w * q.z;
/*  980 */     this.w = -this.x * q.x - this.y * q.y - this.z * q.z + this.w * q.w;
/*  981 */     this.x = x1;
/*  982 */     this.y = y1;
/*  983 */     this.z = z1;
/*  984 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion multLocal(float qx, float qy, float qz, float qw) {
/* 1005 */     float x1 = this.x * qw + this.y * qz - this.z * qy + this.w * qx;
/* 1006 */     float y1 = -this.x * qz + this.y * qw + this.z * qx + this.w * qy;
/* 1007 */     float z1 = this.x * qy - this.y * qx + this.z * qw + this.w * qz;
/* 1008 */     this.w = -this.x * qx - this.y * qy - this.z * qz + this.w * qw;
/* 1009 */     this.x = x1;
/* 1010 */     this.y = y1;
/* 1011 */     this.z = z1;
/* 1012 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f mult(Vector3f v, Vector3f store) {
/* 1029 */     if (store == null)
/* 1030 */       store = new Vector3f(); 
/* 1031 */     if (v.x == 0.0F && v.y == 0.0F && v.z == 0.0F) {
/*      */       
/* 1033 */       store.set(0.0F, 0.0F, 0.0F);
/*      */     }
/*      */     else {
/*      */       
/* 1037 */       float vx = v.x, vy = v.y, vz = v.z;
/* 1038 */       store.x = this.w * this.w * vx + 2.0F * this.y * this.w * vz - 2.0F * this.z * this.w * vy + this.x * this.x * vx + 2.0F * this.y * this.x * vy + 2.0F * this.z * this.x * vz - this.z * this.z * vx - this.y * this.y * vx;
/*      */       
/* 1040 */       store.y = 2.0F * this.x * this.y * vx + this.y * this.y * vy + 2.0F * this.z * this.y * vz + 2.0F * this.w * this.z * vx - this.z * this.z * vy + this.w * this.w * vy - 2.0F * this.x * this.w * vz - this.x * this.x * vy;
/*      */       
/* 1042 */       store.z = 2.0F * this.x * this.z * vx + 2.0F * this.y * this.z * vy + this.z * this.z * vz - 2.0F * this.w * this.y * vx - this.y * this.y * vz + 2.0F * this.w * this.x * vy - this.x * this.x * vz + this.w * this.w * vz;
/*      */     } 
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
/*      */   public Quaternion mult(float scalar) {
/* 1058 */     return new Quaternion(scalar * this.x, scalar * this.y, scalar * this.z, scalar * this.w);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion multLocal(float scalar) {
/* 1071 */     this.w *= scalar;
/* 1072 */     this.x *= scalar;
/* 1073 */     this.y *= scalar;
/* 1074 */     this.z *= scalar;
/* 1075 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float dot(Quaternion q) {
/* 1088 */     return this.w * q.w + this.x * q.x + this.y * q.y + this.z * q.z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float norm() {
/* 1099 */     return this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void normalize() {
/* 1107 */     float n = FastMath.invSqrt(norm());
/* 1108 */     this.x *= n;
/* 1109 */     this.y *= n;
/* 1110 */     this.z *= n;
/* 1111 */     this.w *= n;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion inverse() {
/* 1124 */     float norm = norm();
/* 1125 */     if (norm > 0.0D) {
/*      */       
/* 1127 */       float invNorm = 1.0F / norm;
/* 1128 */       return new Quaternion(-this.x * invNorm, -this.y * invNorm, -this.z * invNorm, this.w * invNorm);
/*      */     } 
/*      */     
/* 1131 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion inverseLocal() {
/* 1144 */     float norm = norm();
/* 1145 */     if (norm > 0.0D) {
/*      */       
/* 1147 */       float invNorm = 1.0F / norm;
/* 1148 */       this.x *= -invNorm;
/* 1149 */       this.y *= -invNorm;
/* 1150 */       this.z *= -invNorm;
/* 1151 */       this.w *= invNorm;
/*      */     } 
/* 1153 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void negate() {
/* 1162 */     this.x *= -1.0F;
/* 1163 */     this.y *= -1.0F;
/* 1164 */     this.z *= -1.0F;
/* 1165 */     this.w *= -1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 1185 */     return "[x=" + this.x + " y=" + this.y + " z=" + this.z + " w=" + this.w + "]";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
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
/* 1200 */     if (!(o instanceof Quaternion))
/*      */     {
/* 1202 */       return false;
/*      */     }
/*      */     
/* 1205 */     if (this == o)
/*      */     {
/* 1207 */       return true;
/*      */     }
/*      */     
/* 1210 */     Quaternion comp = (Quaternion)o;
/* 1211 */     if (Float.compare(this.x, comp.x) != 0)
/* 1212 */       return false; 
/* 1213 */     if (Float.compare(this.y, comp.y) != 0)
/* 1214 */       return false; 
/* 1215 */     if (Float.compare(this.z, comp.z) != 0)
/* 1216 */       return false; 
/* 1217 */     if (Float.compare(this.w, comp.w) != 0)
/* 1218 */       return false; 
/* 1219 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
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
/* 1234 */     int hash = 37;
/* 1235 */     hash = 37 * hash + Float.floatToIntBits(this.x);
/* 1236 */     hash = 37 * hash + Float.floatToIntBits(this.y);
/* 1237 */     hash = 37 * hash + Float.floatToIntBits(this.z);
/* 1238 */     hash = 37 * hash + Float.floatToIntBits(this.w);
/* 1239 */     return hash;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void readExternal(ObjectInput in) throws IOException {
/* 1257 */     this.x = in.readFloat();
/* 1258 */     this.y = in.readFloat();
/* 1259 */     this.z = in.readFloat();
/* 1260 */     this.w = in.readFloat();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeExternal(ObjectOutput out) throws IOException {
/* 1277 */     out.writeFloat(this.x);
/* 1278 */     out.writeFloat(this.y);
/* 1279 */     out.writeFloat(this.z);
/* 1280 */     out.writeFloat(this.w);
/*      */   }
/*      */   
/* 1283 */   private static final Vector3f tmpYaxis = new Vector3f();
/*      */   
/* 1285 */   private static final Vector3f tmpZaxis = new Vector3f();
/*      */   
/* 1287 */   private static final Vector3f tmpXaxis = new Vector3f();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void lookAt(Vector3f direction, Vector3f up) {
/* 1303 */     tmpZaxis.set(direction).normalizeLocal();
/* 1304 */     tmpXaxis.set(up).crossLocal(direction).normalizeLocal();
/* 1305 */     tmpYaxis.set(direction).crossLocal(tmpXaxis).normalizeLocal();
/* 1306 */     fromAxes(tmpXaxis, tmpYaxis, tmpZaxis);
/*      */   }
/*      */ 
/*      */   
/*      */   public Class<? extends Quaternion> getClassTag() {
/* 1311 */     return (Class)getClass();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion opposite() {
/* 1320 */     return opposite(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion opposite(Quaternion store) {
/* 1336 */     if (store == null) {
/* 1337 */       store = new Quaternion();
/*      */     }
/* 1339 */     Vector3f axis = new Vector3f();
/* 1340 */     float angle = toAngleAxis(axis);
/*      */     
/* 1342 */     store.fromAngleAxis(3.1415927F + angle, axis);
/* 1343 */     return store;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion oppositeLocal() {
/* 1353 */     return opposite(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion clone() {
/*      */     try {
/* 1361 */       return (Quaternion)super.clone();
/*      */     }
/* 1363 */     catch (CloneNotSupportedException e) {
/*      */       
/* 1365 */       throw new AssertionError();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public float getX() {
/* 1371 */     return this.x;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setX(float x) {
/* 1376 */     this.x = x;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getY() {
/* 1381 */     return this.y;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setY(float y) {
/* 1386 */     this.y = y;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getZ() {
/* 1391 */     return this.z;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setZ(float z) {
/* 1396 */     this.z = z;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getW() {
/* 1401 */     return this.w;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setW(float w) {
/* 1406 */     this.w = w;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\math\Quaternion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */