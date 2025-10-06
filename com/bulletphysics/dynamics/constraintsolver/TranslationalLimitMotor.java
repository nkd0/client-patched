/*     */ package com.bulletphysics.dynamics.constraintsolver;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.dynamics.RigidBody;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TranslationalLimitMotor
/*     */ {
/*  47 */   public final Vector3f lowerLimit = new Vector3f();
/*  48 */   public final Vector3f upperLimit = new Vector3f();
/*  49 */   public final Vector3f accumulatedImpulse = new Vector3f();
/*     */   
/*     */   public float limitSoftness;
/*     */   public float damping;
/*     */   public float restitution;
/*     */   
/*     */   public TranslationalLimitMotor() {
/*  56 */     this.lowerLimit.set(0.0F, 0.0F, 0.0F);
/*  57 */     this.upperLimit.set(0.0F, 0.0F, 0.0F);
/*  58 */     this.accumulatedImpulse.set(0.0F, 0.0F, 0.0F);
/*     */     
/*  60 */     this.limitSoftness = 0.7F;
/*  61 */     this.damping = 1.0F;
/*  62 */     this.restitution = 0.5F;
/*     */   }
/*     */   
/*     */   public TranslationalLimitMotor(TranslationalLimitMotor other) {
/*  66 */     this.lowerLimit.set((Tuple3f)other.lowerLimit);
/*  67 */     this.upperLimit.set((Tuple3f)other.upperLimit);
/*  68 */     this.accumulatedImpulse.set((Tuple3f)other.accumulatedImpulse);
/*     */     
/*  70 */     this.limitSoftness = other.limitSoftness;
/*  71 */     this.damping = other.damping;
/*  72 */     this.restitution = other.restitution;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLimited(int limitIndex) {
/*  83 */     return (VectorUtil.getCoord(this.upperLimit, limitIndex) >= VectorUtil.getCoord(this.lowerLimit, limitIndex));
/*     */   }
/*     */ 
/*     */   
/*     */   public float solveLinearAxis(float timeStep, float jacDiagABInv, RigidBody body1, Vector3f pointInA, RigidBody body2, Vector3f pointInB, int limit_index, Vector3f axis_normal_on_a, Vector3f anchorPos) {
/*  88 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  89 */       Vector3f tmpVec = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  92 */       Vector3f rel_pos1 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  94 */       rel_pos1.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_9, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3.getCenterOfMassPosition(tmpVec));
/*     */       
/*  96 */       Vector3f rel_pos2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  98 */       rel_pos2.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_9, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_5.getCenterOfMassPosition(tmpVec));
/*     */       
/* 100 */       Vector3f vel1 = SYNTHETIC_LOCAL_VARIABLE_3.getVelocityInLocalPoint(rel_pos1, stack.get$javax$vecmath$Vector3f());
/* 101 */       Vector3f vel2 = SYNTHETIC_LOCAL_VARIABLE_5.getVelocityInLocalPoint(rel_pos2, stack.get$javax$vecmath$Vector3f());
/* 102 */       Vector3f vel = stack.get$javax$vecmath$Vector3f();
/* 103 */       vel.sub((Tuple3f)vel1, (Tuple3f)vel2);
/*     */       
/* 105 */       float rel_vel = SYNTHETIC_LOCAL_VARIABLE_8.dot(vel);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 110 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_6);
/* 111 */       float depth = -tmp.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_8);
/* 112 */       float lo = -1.0E30F;
/* 113 */       float hi = 1.0E30F;
/*     */       
/* 115 */       float minLimit = VectorUtil.getCoord(this.lowerLimit, SYNTHETIC_LOCAL_VARIABLE_7);
/* 116 */       float maxLimit = VectorUtil.getCoord(this.upperLimit, SYNTHETIC_LOCAL_VARIABLE_7);
/*     */ 
/*     */       
/* 119 */       if (minLimit < maxLimit)
/*     */       {
/* 121 */         if (depth > maxLimit) {
/* 122 */           depth -= maxLimit;
/* 123 */           lo = 0.0F;
/*     */ 
/*     */         
/*     */         }
/* 127 */         else if (depth < minLimit) {
/* 128 */           depth -= minLimit;
/* 129 */           hi = 0.0F;
/*     */         } else {
/*     */           
/* 132 */           return 0.0F;
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 138 */       float normalImpulse = this.limitSoftness * (this.restitution * depth / SYNTHETIC_LOCAL_VARIABLE_1 - this.damping * rel_vel) * SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/* 140 */       float oldNormalImpulse = VectorUtil.getCoord(this.accumulatedImpulse, SYNTHETIC_LOCAL_VARIABLE_7);
/* 141 */       float sum = oldNormalImpulse + normalImpulse;
/* 142 */       VectorUtil.setCoord(this.accumulatedImpulse, SYNTHETIC_LOCAL_VARIABLE_7, (sum > hi) ? 0.0F : ((sum < lo) ? 0.0F : sum));
/* 143 */       normalImpulse = VectorUtil.getCoord(this.accumulatedImpulse, SYNTHETIC_LOCAL_VARIABLE_7) - oldNormalImpulse;
/*     */       
/* 145 */       Vector3f impulse_vector = stack.get$javax$vecmath$Vector3f();
/* 146 */       impulse_vector.scale(normalImpulse, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_8);
/* 147 */       SYNTHETIC_LOCAL_VARIABLE_3.applyImpulse(impulse_vector, rel_pos1);
/*     */       
/* 149 */       tmp.negate((Tuple3f)impulse_vector);
/* 150 */       SYNTHETIC_LOCAL_VARIABLE_5.applyImpulse(tmp, rel_pos2);
/* 151 */       return normalImpulse; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\constraintsolver\TranslationalLimitMotor.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */