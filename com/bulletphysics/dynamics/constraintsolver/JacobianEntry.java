/*     */ package com.bulletphysics.dynamics.constraintsolver;
/*     */ 
/*     */ import com.bulletphysics.;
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
/*     */ public class JacobianEntry
/*     */ {
/*  48 */   public final Vector3f linearJointAxis = new Vector3f();
/*  49 */   public final Vector3f aJ = new Vector3f();
/*  50 */   public final Vector3f bJ = new Vector3f();
/*  51 */   public final Vector3f m_0MinvJt = new Vector3f();
/*  52 */   public final Vector3f m_1MinvJt = new Vector3f();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float Adiag;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(Matrix3f world2A, Matrix3f world2B, Vector3f rel_pos1, Vector3f rel_pos2, Vector3f jointAxis, Vector3f inertiaInvA, float massInvA, Vector3f inertiaInvB, float massInvB) {
/*  71 */     this.linearJointAxis.set((Tuple3f)jointAxis);
/*     */     
/*  73 */     this.aJ.cross(rel_pos1, this.linearJointAxis);
/*  74 */     world2A.transform((Tuple3f)this.aJ);
/*     */     
/*  76 */     this.bJ.set((Tuple3f)this.linearJointAxis);
/*  77 */     this.bJ.negate();
/*  78 */     this.bJ.cross(rel_pos2, this.bJ);
/*  79 */     world2B.transform((Tuple3f)this.bJ);
/*     */     
/*  81 */     VectorUtil.mul(this.m_0MinvJt, inertiaInvA, this.aJ);
/*  82 */     VectorUtil.mul(this.m_1MinvJt, inertiaInvB, this.bJ);
/*  83 */     this.Adiag = massInvA + this.m_0MinvJt.dot(this.aJ) + massInvB + this.m_1MinvJt.dot(this.bJ);
/*     */     
/*  85 */     assert this.Adiag > 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(Vector3f jointAxis, Matrix3f world2A, Matrix3f world2B, Vector3f inertiaInvA, Vector3f inertiaInvB) {
/*  97 */     this.linearJointAxis.set(0.0F, 0.0F, 0.0F);
/*     */     
/*  99 */     this.aJ.set((Tuple3f)jointAxis);
/* 100 */     world2A.transform((Tuple3f)this.aJ);
/*     */     
/* 102 */     this.bJ.set((Tuple3f)jointAxis);
/* 103 */     this.bJ.negate();
/* 104 */     world2B.transform((Tuple3f)this.bJ);
/*     */     
/* 106 */     VectorUtil.mul(this.m_0MinvJt, inertiaInvA, this.aJ);
/* 107 */     VectorUtil.mul(this.m_1MinvJt, inertiaInvB, this.bJ);
/* 108 */     this.Adiag = this.m_0MinvJt.dot(this.aJ) + this.m_1MinvJt.dot(this.bJ);
/*     */     
/* 110 */     assert this.Adiag > 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(Vector3f axisInA, Vector3f axisInB, Vector3f inertiaInvA, Vector3f inertiaInvB) {
/* 121 */     this.linearJointAxis.set(0.0F, 0.0F, 0.0F);
/* 122 */     this.aJ.set((Tuple3f)axisInA);
/*     */     
/* 124 */     this.bJ.set((Tuple3f)axisInB);
/* 125 */     this.bJ.negate();
/*     */     
/* 127 */     VectorUtil.mul(this.m_0MinvJt, inertiaInvA, this.aJ);
/* 128 */     VectorUtil.mul(this.m_1MinvJt, inertiaInvB, this.bJ);
/* 129 */     this.Adiag = this.m_0MinvJt.dot(this.aJ) + this.m_1MinvJt.dot(this.bJ);
/*     */     
/* 131 */     assert this.Adiag > 0.0F;
/*     */   }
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
/*     */   public void init(Matrix3f world2A, Vector3f rel_pos1, Vector3f rel_pos2, Vector3f jointAxis, Vector3f inertiaInvA, float massInvA) {
/* 144 */     this.linearJointAxis.set((Tuple3f)jointAxis);
/*     */     
/* 146 */     this.aJ.cross(rel_pos1, jointAxis);
/* 147 */     world2A.transform((Tuple3f)this.aJ);
/*     */     
/* 149 */     this.bJ.set((Tuple3f)jointAxis);
/* 150 */     this.bJ.negate();
/* 151 */     this.bJ.cross(rel_pos2, this.bJ);
/* 152 */     world2A.transform((Tuple3f)this.bJ);
/*     */     
/* 154 */     VectorUtil.mul(this.m_0MinvJt, inertiaInvA, this.aJ);
/* 155 */     this.m_1MinvJt.set(0.0F, 0.0F, 0.0F);
/* 156 */     this.Adiag = massInvA + this.m_0MinvJt.dot(this.aJ);
/*     */     
/* 158 */     assert this.Adiag > 0.0F;
/*     */   }
/*     */   public float getDiagonal() {
/* 161 */     return this.Adiag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getNonDiagonal(JacobianEntry jacB, float massInvA) {
/* 167 */     JacobianEntry jacA = this;
/* 168 */     float lin = massInvA * jacA.linearJointAxis.dot(jacB.linearJointAxis);
/* 169 */     float ang = jacA.m_0MinvJt.dot(jacB.aJ);
/* 170 */     return lin + ang;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getNonDiagonal(JacobianEntry jacB, float massInvA, float massInvB) {
/* 177 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); JacobianEntry jacA = this;
/*     */       
/* 179 */       Vector3f lin = stack.get$javax$vecmath$Vector3f();
/* 180 */       VectorUtil.mul(lin, jacA.linearJointAxis, ((JacobianEntry)SYNTHETIC_LOCAL_VARIABLE_1).linearJointAxis);
/*     */       
/* 182 */       Vector3f ang0 = stack.get$javax$vecmath$Vector3f();
/* 183 */       VectorUtil.mul(ang0, jacA.m_0MinvJt, ((JacobianEntry)SYNTHETIC_LOCAL_VARIABLE_1).aJ);
/*     */       
/* 185 */       Vector3f ang1 = stack.get$javax$vecmath$Vector3f();
/* 186 */       VectorUtil.mul(ang1, jacA.m_1MinvJt, ((JacobianEntry)SYNTHETIC_LOCAL_VARIABLE_1).bJ);
/*     */       
/* 188 */       Vector3f lin0 = stack.get$javax$vecmath$Vector3f();
/* 189 */       lin0.scale(SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)lin);
/*     */       
/* 191 */       Vector3f lin1 = stack.get$javax$vecmath$Vector3f();
/* 192 */       lin1.scale(SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)lin);
/*     */       
/* 194 */       Vector3f sum = stack.get$javax$vecmath$Vector3f();
/* 195 */       VectorUtil.add(sum, ang0, ang1, lin0, lin1);
/*     */       
/* 197 */       return sum.x + sum.y + sum.z; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public float getRelativeVelocity(Vector3f linvelA, Vector3f angvelA, Vector3f linvelB, Vector3f angvelB) {
/* 201 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f linrel = stack.get$javax$vecmath$Vector3f();
/* 202 */       linrel.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 204 */       Vector3f angvela = stack.get$javax$vecmath$Vector3f();
/* 205 */       VectorUtil.mul(angvela, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, this.aJ);
/*     */       
/* 207 */       Vector3f angvelb = stack.get$javax$vecmath$Vector3f();
/* 208 */       VectorUtil.mul(angvelb, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, this.bJ);
/*     */       
/* 210 */       VectorUtil.mul(linrel, linrel, this.linearJointAxis);
/*     */       
/* 212 */       angvela.add((Tuple3f)angvelb);
/* 213 */       angvela.add((Tuple3f)linrel);
/*     */       
/* 215 */       float rel_vel2 = angvela.x + angvela.y + angvela.z;
/* 216 */       return rel_vel2 + 1.1920929E-7F; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\constraintsolver\JacobianEntry.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */