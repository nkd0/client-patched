/*     */ package com.bulletphysics.dynamics.constraintsolver;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.dynamics.RigidBody;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.TransformUtil;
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
/*     */ public class SolverBody
/*     */ {
/*  42 */   public final Vector3f angularVelocity = new Vector3f();
/*     */   public float angularFactor;
/*     */   public float invMass;
/*     */   public float friction;
/*     */   public RigidBody originalBody;
/*  47 */   public final Vector3f linearVelocity = new Vector3f();
/*  48 */   public final Vector3f centerOfMassPosition = new Vector3f();
/*     */   
/*  50 */   public final Vector3f pushVelocity = new Vector3f();
/*  51 */   public final Vector3f turnVelocity = new Vector3f();
/*     */   
/*     */   public void getVelocityInLocalPoint(Vector3f rel_pos, Vector3f velocity) {
/*  54 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  55 */       tmp.cross(this.angularVelocity, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  56 */       SYNTHETIC_LOCAL_VARIABLE_2.add((Tuple3f)this.linearVelocity, (Tuple3f)tmp); return; }
/*  57 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void internalApplyImpulse(Vector3f linearComponent, Vector3f angularComponent, float impulseMagnitude) {
/*  63 */     if (this.invMass != 0.0F) {
/*  64 */       this.linearVelocity.scaleAdd(impulseMagnitude, (Tuple3f)linearComponent, (Tuple3f)this.linearVelocity);
/*  65 */       this.angularVelocity.scaleAdd(impulseMagnitude * this.angularFactor, (Tuple3f)angularComponent, (Tuple3f)this.angularVelocity);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void internalApplyPushImpulse(Vector3f linearComponent, Vector3f angularComponent, float impulseMagnitude) {
/*  70 */     if (this.invMass != 0.0F) {
/*  71 */       this.pushVelocity.scaleAdd(impulseMagnitude, (Tuple3f)linearComponent, (Tuple3f)this.pushVelocity);
/*  72 */       this.turnVelocity.scaleAdd(impulseMagnitude * this.angularFactor, (Tuple3f)angularComponent, (Tuple3f)this.turnVelocity);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void writebackVelocity() {
/*  77 */     if (this.invMass != 0.0F) {
/*  78 */       this.originalBody.setLinearVelocity(this.linearVelocity);
/*  79 */       this.originalBody.setAngularVelocity(this.angularVelocity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void writebackVelocity(float timeStep) {
/*  85 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); if (this.invMass != 0.0F) {
/*  86 */         this.originalBody.setLinearVelocity(this.linearVelocity);
/*  87 */         this.originalBody.setAngularVelocity(this.angularVelocity);
/*     */ 
/*     */         
/*  90 */         Transform newTransform = stack.get$com$bulletphysics$linearmath$Transform();
/*  91 */         Transform curTrans = this.originalBody.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*  92 */         TransformUtil.integrateTransform(curTrans, this.pushVelocity, this.turnVelocity, SYNTHETIC_LOCAL_VARIABLE_1, newTransform);
/*  93 */         this.originalBody.setWorldTransform(newTransform);
/*     */       } 
/*     */       return; }
/*     */     finally
/*  97 */     { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   } public void readVelocity() {
/* 100 */     if (this.invMass != 0.0F) {
/* 101 */       this.originalBody.getLinearVelocity(this.linearVelocity);
/* 102 */       this.originalBody.getAngularVelocity(this.angularVelocity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\constraintsolver\SolverBody.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */