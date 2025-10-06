/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ContactInfo
/*     */ {
/*  12 */   float dist = 1.0F;
/*     */   Shape shape1;
/*     */   Shape shape2;
/*  15 */   Transform transform1 = new Transform();
/*  16 */   Transform transform2 = new Transform();
/*     */   
/*  18 */   final Transform secondToFirstTransform = new Transform();
/*  19 */   final Vector3f transVelocity = new Vector3f();
/*     */   
/*  21 */   final Vector3f sepAxis = new Vector3f();
/*     */ 
/*     */ 
/*     */   
/*     */   boolean penetration;
/*     */ 
/*     */ 
/*     */   
/*     */   boolean reversed;
/*     */ 
/*     */ 
/*     */   
/*     */   void reverse() {
/*  34 */     Shape tmpShape = this.shape1;
/*  35 */     this.shape1 = this.shape2;
/*  36 */     this.shape2 = tmpShape;
/*     */     
/*  38 */     Transform tmpTrans = this.transform1;
/*  39 */     this.transform1 = this.transform2;
/*  40 */     this.transform2 = tmpTrans;
/*     */     
/*  42 */     this.secondToFirstTransform.invert();
/*  43 */     this.secondToFirstTransform.transform(this.transVelocity);
/*  44 */     this.secondToFirstTransform.transform(this.sepAxis);
/*     */     
/*  46 */     this.transVelocity.negate();
/*  47 */     this.sepAxis.negate();
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(ContactInfo ci) {
/*  52 */     this.dist = ci.dist;
/*  53 */     this.shape1 = ci.shape1;
/*  54 */     this.shape2 = ci.shape2;
/*  55 */     this.transform1.set(ci.transform1);
/*  56 */     this.transform2.set(ci.transform2);
/*     */     
/*  58 */     this.secondToFirstTransform.set(ci.secondToFirstTransform);
/*  59 */     this.transVelocity.set((Tuple3f)ci.transVelocity);
/*     */     
/*  61 */     this.sepAxis.set((Tuple3f)ci.sepAxis);
/*     */     
/*  63 */     this.penetration = ci.penetration;
/*     */     
/*  65 */     this.reversed = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getDist() {
/*  75 */     return this.dist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setDist(float dist) {
/*  86 */     this.dist = dist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Shape getShape1() {
/*  96 */     return this.shape1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setShape1(Shape shape1) {
/* 107 */     this.shape1 = shape1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Shape getShape2() {
/* 117 */     return this.shape2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setShape2(Shape shape2) {
/* 128 */     this.shape2 = shape2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Transform getTransform1() {
/* 138 */     return this.transform1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setTransform1(Transform transform1) {
/* 149 */     this.transform1 = transform1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Transform getTransform2() {
/* 159 */     return this.transform2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setTransform2(Transform transform2) {
/* 170 */     this.transform2 = transform2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isPenetration() {
/* 180 */     return this.penetration;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setPenetration(boolean penetration) {
/* 191 */     this.penetration = penetration;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isReversed() {
/* 201 */     return this.reversed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setReversed(boolean reversed) {
/* 212 */     this.reversed = reversed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Transform getSecondToFirstTransform() {
/* 222 */     return this.secondToFirstTransform;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f getTransVelocity() {
/* 232 */     return this.transVelocity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f getSepAxis() {
/* 242 */     return this.sepAxis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\ContactInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */