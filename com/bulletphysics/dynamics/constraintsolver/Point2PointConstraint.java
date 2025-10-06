/*     */ package com.bulletphysics.dynamics.constraintsolver;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.dynamics.RigidBody;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Matrix3f;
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
/*     */ public class Point2PointConstraint
/*     */   extends TypedConstraint
/*     */ {
/*  41 */   private final JacobianEntry[] jac = new JacobianEntry[] { new JacobianEntry(), new JacobianEntry(), new JacobianEntry() };
/*     */   
/*  43 */   private final Vector3f pivotInA = new Vector3f();
/*  44 */   private final Vector3f pivotInB = new Vector3f();
/*     */   
/*  46 */   public ConstraintSetting setting = new ConstraintSetting();
/*     */   
/*     */   public Point2PointConstraint() {
/*  49 */     super(TypedConstraintType.POINT2POINT_CONSTRAINT_TYPE);
/*     */   }
/*     */   
/*     */   public Point2PointConstraint(RigidBody rbA, RigidBody rbB, Vector3f pivotInA, Vector3f pivotInB) {
/*  53 */     super(TypedConstraintType.POINT2POINT_CONSTRAINT_TYPE, rbA, rbB);
/*  54 */     this.pivotInA.set((Tuple3f)pivotInA);
/*  55 */     this.pivotInB.set((Tuple3f)pivotInB);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Point2PointConstraint(RigidBody rbA, Vector3f pivotInA) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildJacobian() {
/*  67 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); this.appliedImpulse = 0.0F;
/*     */       
/*  69 */       Vector3f normal = stack.get$javax$vecmath$Vector3f();
/*  70 */       normal.set(0.0F, 0.0F, 0.0F);
/*     */       
/*  72 */       Matrix3f tmpMat1 = stack.get$javax$vecmath$Matrix3f();
/*  73 */       Matrix3f tmpMat2 = stack.get$javax$vecmath$Matrix3f();
/*  74 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  75 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*  76 */       Vector3f tmpVec = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  78 */       Transform centerOfMassA = this.rbA.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*  79 */       Transform centerOfMassB = this.rbB.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/*  81 */       for (int i = 0; i < 3; i++) {
/*  82 */         VectorUtil.setCoord(normal, i, 1.0F);
/*     */         
/*  84 */         tmpMat1.transpose(centerOfMassA.basis);
/*  85 */         tmpMat2.transpose(centerOfMassB.basis);
/*     */         
/*  87 */         tmp1.set((Tuple3f)this.pivotInA);
/*  88 */         centerOfMassA.transform(tmp1);
/*  89 */         tmp1.sub((Tuple3f)this.rbA.getCenterOfMassPosition(tmpVec));
/*     */         
/*  91 */         tmp2.set((Tuple3f)this.pivotInB);
/*  92 */         centerOfMassB.transform(tmp2);
/*  93 */         tmp2.sub((Tuple3f)this.rbB.getCenterOfMassPosition(tmpVec));
/*     */         
/*  95 */         this.jac[i].init(tmpMat1, tmpMat2, tmp1, tmp2, normal, this.rbA.getInvInertiaDiagLocal(stack.get$javax$vecmath$Vector3f()), this.rbA.getInvMass(), this.rbB.getInvInertiaDiagLocal(stack.get$javax$vecmath$Vector3f()), this.rbB.getInvMass());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 105 */         VectorUtil.setCoord(normal, i, 0.0F);
/*     */       }  return; }
/* 107 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */   public void solveConstraint(float timeStep) {
/* 111 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 112 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 113 */       Vector3f tmpVec = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 115 */       Transform centerOfMassA = this.rbA.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 116 */       Transform centerOfMassB = this.rbB.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 118 */       Vector3f pivotAInW = stack.get$javax$vecmath$Vector3f(this.pivotInA);
/* 119 */       centerOfMassA.transform(pivotAInW);
/*     */       
/* 121 */       Vector3f pivotBInW = stack.get$javax$vecmath$Vector3f(this.pivotInB);
/* 122 */       centerOfMassB.transform(pivotBInW);
/*     */       
/* 124 */       Vector3f normal = stack.get$javax$vecmath$Vector3f();
/* 125 */       normal.set(0.0F, 0.0F, 0.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 130 */       for (int i = 0; i < 3; i++) {
/* 131 */         VectorUtil.setCoord(normal, i, 1.0F);
/* 132 */         float jacDiagABInv = 1.0F / this.jac[i].getDiagonal();
/*     */         
/* 134 */         Vector3f rel_pos1 = stack.get$javax$vecmath$Vector3f();
/* 135 */         rel_pos1.sub((Tuple3f)pivotAInW, (Tuple3f)this.rbA.getCenterOfMassPosition(tmpVec));
/* 136 */         Vector3f rel_pos2 = stack.get$javax$vecmath$Vector3f();
/* 137 */         rel_pos2.sub((Tuple3f)pivotBInW, (Tuple3f)this.rbB.getCenterOfMassPosition(tmpVec));
/*     */ 
/*     */         
/* 140 */         Vector3f vel1 = this.rbA.getVelocityInLocalPoint(rel_pos1, stack.get$javax$vecmath$Vector3f());
/* 141 */         Vector3f vel2 = this.rbB.getVelocityInLocalPoint(rel_pos2, stack.get$javax$vecmath$Vector3f());
/* 142 */         Vector3f vel = stack.get$javax$vecmath$Vector3f();
/* 143 */         vel.sub((Tuple3f)vel1, (Tuple3f)vel2);
/*     */ 
/*     */         
/* 146 */         float rel_vel = normal.dot(vel);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 155 */         tmp.sub((Tuple3f)pivotAInW, (Tuple3f)pivotBInW);
/* 156 */         float depth = -tmp.dot(normal);
/*     */         
/* 158 */         float impulse = depth * this.setting.tau / SYNTHETIC_LOCAL_VARIABLE_1 * jacDiagABInv - this.setting.damping * rel_vel * jacDiagABInv;
/*     */         
/* 160 */         float impulseClamp = this.setting.impulseClamp;
/* 161 */         if (impulseClamp > 0.0F) {
/* 162 */           if (impulse < -impulseClamp) {
/* 163 */             impulse = -impulseClamp;
/*     */           }
/* 165 */           if (impulse > impulseClamp) {
/* 166 */             impulse = impulseClamp;
/*     */           }
/*     */         } 
/*     */         
/* 170 */         this.appliedImpulse += impulse;
/* 171 */         Vector3f impulse_vector = stack.get$javax$vecmath$Vector3f();
/* 172 */         impulse_vector.scale(impulse, (Tuple3f)normal);
/* 173 */         tmp.sub((Tuple3f)pivotAInW, (Tuple3f)this.rbA.getCenterOfMassPosition(tmpVec));
/* 174 */         this.rbA.applyImpulse(impulse_vector, tmp);
/* 175 */         tmp.negate((Tuple3f)impulse_vector);
/* 176 */         tmp2.sub((Tuple3f)pivotBInW, (Tuple3f)this.rbB.getCenterOfMassPosition(tmpVec));
/* 177 */         this.rbB.applyImpulse(tmp, tmp2);
/*     */         
/* 179 */         VectorUtil.setCoord(normal, i, 0.0F);
/*     */       }  return; }
/* 181 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void updateRHS(float timeStep) {}
/*     */   
/*     */   public void setPivotA(Vector3f pivotA) {
/* 187 */     this.pivotInA.set((Tuple3f)pivotA);
/*     */   }
/*     */   
/*     */   public void setPivotB(Vector3f pivotB) {
/* 191 */     this.pivotInB.set((Tuple3f)pivotB);
/*     */   }
/*     */   
/*     */   public Vector3f getPivotInA(Vector3f out) {
/* 195 */     out.set((Tuple3f)this.pivotInA);
/* 196 */     return out;
/*     */   }
/*     */   
/*     */   public Vector3f getPivotInB(Vector3f out) {
/* 200 */     out.set((Tuple3f)this.pivotInB);
/* 201 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConstraintSetting
/*     */   {
/* 207 */     public float tau = 0.3F;
/* 208 */     public float damping = 1.0F;
/* 209 */     public float impulseClamp = 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\constraintsolver\Point2PointConstraint.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */