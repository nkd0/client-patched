/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SAT
/*     */ {
/*  12 */   private final Vector3f transVelocity = new Vector3f();
/*     */   
/*     */   private boolean discreteTest;
/*  15 */   private float maxFirst = -3.4028235E38F;
/*  16 */   private float minLast = Float.MAX_VALUE;
/*  17 */   private final Vector3f bestSepAxis = new Vector3f();
/*     */   
/*  19 */   private float minOverlap = Float.MAX_VALUE;
/*     */   private boolean nonOverlapping = false;
/*  21 */   private final Vector3f discreteSepAxis = new Vector3f();
/*     */ 
/*     */   
/*     */   public SAT(Vector3f transVelocity, boolean discreteTest) {
/*  25 */     this.transVelocity.set((Tuple3f)transVelocity);
/*  26 */     this.discreteTest = discreteTest;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getCurrentDist() {
/*  31 */     return this.maxFirst;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean update(Vector3f sepAxis, float min1, float max1, float min2, float max2) {
/*  36 */     float epsilon = 1.0E-4F;
/*     */     
/*  38 */     float vel = sepAxis.dot(this.transVelocity);
/*     */     
/*  40 */     float first = -3.4028235E38F;
/*  41 */     float last = Float.MAX_VALUE;
/*     */     
/*  43 */     if (vel > 0.0F) {
/*     */       
/*  45 */       if (max1 < min2) {
/*  46 */         return false;
/*     */       }
/*  48 */       first = (min1 - max2) / vel;
/*  49 */       last = (max1 - min2) / vel;
/*     */     }
/*  51 */     else if (vel < 0.0F) {
/*     */       
/*  53 */       if (max2 < min1) {
/*  54 */         return false;
/*     */       }
/*  56 */       first = (min2 - max1) / -vel;
/*  57 */       last = (max2 - min1) / -vel;
/*     */ 
/*     */     
/*     */     }
/*  61 */     else if (min2 > max1 || min1 > max2) {
/*     */       
/*  63 */       first = 0.0F;
/*  64 */       last = 0.0F;
/*     */     } 
/*     */ 
/*     */     
/*  68 */     if (first > this.maxFirst + 1.0E-4F) {
/*     */       
/*  70 */       this.maxFirst = first;
/*     */       
/*  72 */       this.bestSepAxis.set((Tuple3f)sepAxis);
/*  73 */       if (vel > 0.0F) {
/*  74 */         this.bestSepAxis.negate();
/*     */       }
/*     */     } 
/*  77 */     if (last < this.minLast - 1.0E-4F) {
/*  78 */       this.minLast = last;
/*     */     }
/*  80 */     if (this.maxFirst >= this.minLast) {
/*  81 */       return false;
/*     */     }
/*  83 */     if (this.discreteTest && !this.nonOverlapping) {
/*     */       
/*  85 */       min2 += vel;
/*  86 */       max2 += vel;
/*     */       
/*  88 */       float min = Math.max(min1, min2);
/*  89 */       float max = Math.min(max1, max2);
/*  90 */       float overlap = max - min;
/*     */       
/*  92 */       if (overlap < 0.0F) {
/*  93 */         this.nonOverlapping = true;
/*     */       }
/*  95 */       boolean invert = (min1 + (max1 - min1) * 0.5F > min2 + (max2 - min2) * 0.5F);
/*     */       
/*  97 */       boolean bigger1 = (min1 < min2 && max1 > max2);
/*  98 */       boolean bigger2 = (min2 < min1 && max2 > max1);
/*     */       
/* 100 */       if (bigger1 || bigger2) {
/*     */         
/* 102 */         float minseg = Math.abs(min1 - min2);
/* 103 */         float maxseg = Math.abs(max1 - max2);
/* 104 */         if (minseg < maxseg) {
/*     */           
/* 106 */           overlap += minseg;
/* 107 */           invert = !bigger2;
/*     */         }
/*     */         else {
/*     */           
/* 111 */           overlap += maxseg;
/* 112 */           invert = bigger2;
/*     */         } 
/*     */       } 
/*     */       
/* 116 */       if (overlap < this.minOverlap - 1.0E-4F) {
/*     */         
/* 118 */         this.minOverlap = overlap;
/* 119 */         this.discreteSepAxis.set((Tuple3f)sepAxis);
/*     */         
/* 121 */         if (invert) {
/* 122 */           this.discreteSepAxis.negate();
/*     */         }
/*     */       } 
/*     */     } 
/* 126 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float finish(Shape shape1, Shape shape2, Transform tr1, Transform tr2, Transform secondToFirstTransform, Vector3f normalOut, ContactInfo info) {
/* 132 */     if (this.maxFirst >= this.minLast || this.maxFirst >= 1.0F) {
/* 133 */       return 1.0F;
/*     */     }
/* 135 */     if (normalOut != null) {
/* 136 */       tr1.transform(this.bestSepAxis, normalOut);
/*     */     }
/* 138 */     if (info != null) {
/*     */       
/* 140 */       if (this.discreteTest && this.maxFirst < 0.0F && this.nonOverlapping) {
/* 141 */         return 1.0F;
/*     */       }
/* 143 */       info.dist = this.maxFirst;
/* 144 */       info.shape1 = shape1;
/* 145 */       info.shape2 = shape2;
/* 146 */       info.transform1.set(tr1);
/* 147 */       info.transform2.set(tr2);
/* 148 */       info.secondToFirstTransform.set(secondToFirstTransform);
/* 149 */       info.transVelocity.set((Tuple3f)this.transVelocity);
/* 150 */       info.reversed = false;
/*     */       
/* 152 */       if (this.discreteTest && this.maxFirst < 0.0F) {
/*     */         
/* 154 */         info.sepAxis.set((Tuple3f)this.discreteSepAxis);
/* 155 */         info.penetration = true;
/*     */       }
/*     */       else {
/*     */         
/* 159 */         info.sepAxis.set((Tuple3f)this.bestSepAxis);
/* 160 */         info.penetration = false;
/*     */       } 
/*     */     } 
/*     */     
/* 164 */     return this.maxFirst;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\SAT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */