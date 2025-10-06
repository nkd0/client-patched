/*      */ package com.bulletphysics.dynamics.constraintsolver;
/*      */ 
/*      */ import com.bulletphysics.;
/*      */ import com.bulletphysics.BulletGlobals;
/*      */ import com.bulletphysics.BulletStats;
/*      */ import com.bulletphysics.ContactDestroyedCallback;
/*      */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*      */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*      */ import com.bulletphysics.collision.narrowphase.ManifoldPoint;
/*      */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*      */ import com.bulletphysics.dynamics.RigidBody;
/*      */ import com.bulletphysics.linearmath.IDebugDraw;
/*      */ import com.bulletphysics.linearmath.TransformUtil;
/*      */ import com.bulletphysics.util.IntArrayList;
/*      */ import com.bulletphysics.util.ObjectArrayList;
/*      */ import com.bulletphysics.util.ObjectPool;
/*      */ import javax.vecmath.Matrix3f;
/*      */ import javax.vecmath.Tuple3f;
/*      */ import javax.vecmath.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class SequentialImpulseConstraintSolver
/*      */   extends ConstraintSolver
/*      */ {
/*   59 */   private static final int MAX_CONTACT_SOLVER_TYPES = ContactConstraintEnum.MAX_CONTACT_SOLVER_TYPES.ordinal();
/*      */   
/*      */   private static final int SEQUENTIAL_IMPULSE_MAX_SOLVER_POINTS = 16384;
/*   62 */   private OrderIndex[] gOrder = new OrderIndex[16384];
/*      */   
/*   64 */   private int totalCpd = 0; private final ObjectPool<SolverBody> bodiesPool; private final ObjectPool<SolverConstraint> constraintsPool; private final ObjectPool<JacobianEntry> jacobiansPool; private final ObjectArrayList<SolverBody> tmpSolverBodyPool; private final ObjectArrayList<SolverConstraint> tmpSolverConstraintPool;
/*      */   public SequentialImpulseConstraintSolver() {
/*      */     int i;
/*   67 */     for (i = 0; i < this.gOrder.length; i++) {
/*   68 */       this.gOrder[i] = new OrderIndex();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   74 */     this.bodiesPool = ObjectPool.get(SolverBody.class);
/*   75 */     this.constraintsPool = ObjectPool.get(SolverConstraint.class);
/*   76 */     this.jacobiansPool = ObjectPool.get(JacobianEntry.class);
/*      */     
/*   78 */     this.tmpSolverBodyPool = new ObjectArrayList();
/*   79 */     this.tmpSolverConstraintPool = new ObjectArrayList();
/*   80 */     this.tmpSolverFrictionConstraintPool = new ObjectArrayList();
/*   81 */     this.orderTmpConstraintPool = new IntArrayList();
/*   82 */     this.orderFrictionConstraintPool = new IntArrayList();
/*      */     
/*   84 */     this.contactDispatch = new ContactSolverFunc[MAX_CONTACT_SOLVER_TYPES][MAX_CONTACT_SOLVER_TYPES];
/*   85 */     this.frictionDispatch = new ContactSolverFunc[MAX_CONTACT_SOLVER_TYPES][MAX_CONTACT_SOLVER_TYPES];
/*      */ 
/*      */     
/*   88 */     this.btSeed2 = 0L;
/*      */ 
/*      */     
/*   91 */     BulletGlobals.setContactDestroyedCallback(new ContactDestroyedCallback() {
/*      */           public boolean contactDestroyed(Object userPersistentData) {
/*   93 */             assert userPersistentData != null;
/*   94 */             ConstraintPersistentData cpd = (ConstraintPersistentData)userPersistentData;
/*      */             
/*   96 */             SequentialImpulseConstraintSolver.this.totalCpd--;
/*      */             
/*   98 */             return true;
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */     
/*  104 */     for (i = 0; i < MAX_CONTACT_SOLVER_TYPES; i++) {
/*  105 */       for (int j = 0; j < MAX_CONTACT_SOLVER_TYPES; j++) {
/*  106 */         this.contactDispatch[i][j] = ContactConstraint.resolveSingleCollision;
/*  107 */         this.frictionDispatch[i][j] = ContactConstraint.resolveSingleFriction;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   private final ObjectArrayList<SolverConstraint> tmpSolverFrictionConstraintPool; private final IntArrayList orderTmpConstraintPool; private final IntArrayList orderFrictionConstraintPool; protected final ContactSolverFunc[][] contactDispatch; protected final ContactSolverFunc[][] frictionDispatch; protected long btSeed2;
/*      */   public long rand2() {
/*  113 */     this.btSeed2 = 1664525L * this.btSeed2 + 1013904223L & 0xFFFFFFFFFFFFFFFFL;
/*  114 */     return this.btSeed2;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int randInt2(int n) {
/*  120 */     long un = n;
/*  121 */     long r = rand2();
/*      */ 
/*      */ 
/*      */     
/*  125 */     if (un <= 65536L) {
/*  126 */       r ^= r >>> 16L;
/*  127 */       if (un <= 256L) {
/*  128 */         r ^= r >>> 8L;
/*  129 */         if (un <= 16L) {
/*  130 */           r ^= r >>> 4L;
/*  131 */           if (un <= 4L) {
/*  132 */             r ^= r >>> 2L;
/*  133 */             if (un <= 2L) {
/*  134 */               r ^= r >>> 1L;
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  142 */     return (int)Math.abs(r % un);
/*      */   }
/*      */   
/*      */   private void initSolverBody(SolverBody solverBody, CollisionObject collisionObject) {
/*  146 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); RigidBody rb = RigidBody.upcast((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2);
/*  147 */       if (rb != null) {
/*  148 */         rb.getAngularVelocity(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularVelocity);
/*  149 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).centerOfMassPosition.set((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin);
/*  150 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).friction = SYNTHETIC_LOCAL_VARIABLE_2.getFriction();
/*  151 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).invMass = rb.getInvMass();
/*  152 */         rb.getLinearVelocity(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).linearVelocity);
/*  153 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).originalBody = rb;
/*  154 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularFactor = rb.getAngularFactor();
/*      */       } else {
/*      */         
/*  157 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularVelocity.set(0.0F, 0.0F, 0.0F);
/*  158 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).centerOfMassPosition.set((Tuple3f)(SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform())).origin);
/*  159 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).friction = SYNTHETIC_LOCAL_VARIABLE_2.getFriction();
/*  160 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).invMass = 0.0F;
/*  161 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).linearVelocity.set(0.0F, 0.0F, 0.0F);
/*  162 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).originalBody = null;
/*  163 */         ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularFactor = 1.0F;
/*      */       } 
/*      */       
/*  166 */       ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).pushVelocity.set(0.0F, 0.0F, 0.0F);
/*  167 */       ((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).turnVelocity.set(0.0F, 0.0F, 0.0F); return; }
/*  168 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*      */   
/*      */   } private float restitutionCurve(float rel_vel, float restitution) {
/*  171 */     float rest = restitution * -rel_vel;
/*  172 */     return rest;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void resolveSplitPenetrationImpulseCacheFriendly(SolverBody body1, SolverBody body2, SolverConstraint contactConstraint, ContactSolverInfo solverInfo) {
/*  181 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); if (((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).penetration < ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).splitImpulsePenetrationThreshold) {
/*  182 */         BulletStats.gNumSplitImpulseRecoveries++;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  192 */         float vel1Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).pushVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos1CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).turnVelocity);
/*  193 */         float vel2Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).pushVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos2CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).turnVelocity);
/*      */         
/*  195 */         float rel_vel = vel1Dotn - vel2Dotn;
/*      */         
/*  197 */         float positionalError = -((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).penetration * ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).erp2 / ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).timeStep;
/*      */ 
/*      */         
/*  200 */         float velocityError = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).restitution - rel_vel;
/*      */         
/*  202 */         float penetrationImpulse = positionalError * ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).jacDiagABInv;
/*  203 */         float velocityImpulse = velocityError * ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).jacDiagABInv;
/*  204 */         float normalImpulse = penetrationImpulse + velocityImpulse;
/*      */ 
/*      */         
/*  207 */         float oldNormalImpulse = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedPushImpulse;
/*  208 */         float sum = oldNormalImpulse + normalImpulse;
/*  209 */         ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedPushImpulse = (0.0F > sum) ? 0.0F : sum;
/*      */         
/*  211 */         normalImpulse = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedPushImpulse - oldNormalImpulse;
/*      */         
/*  213 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*      */         
/*  215 */         tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  216 */         SYNTHETIC_LOCAL_VARIABLE_1.internalApplyPushImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentA, normalImpulse);
/*      */         
/*  218 */         tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  219 */         SYNTHETIC_LOCAL_VARIABLE_2.internalApplyPushImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentB, -normalImpulse);
/*      */       }  return; }
/*  221 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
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
/*      */   private float resolveSingleCollisionCombinedCacheFriendly(SolverBody body1, SolverBody body2, SolverConstraint contactConstraint, ContactSolverInfo solverInfo) {
/*  243 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); float vel1Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).linearVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos1CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularVelocity);
/*  244 */       float vel2Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).linearVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos2CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).angularVelocity);
/*      */       
/*  246 */       float rel_vel = vel1Dotn - vel2Dotn;
/*      */       
/*  248 */       float positionalError = 0.0F;
/*  249 */       if (!((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).splitImpulse || ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).penetration > ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).splitImpulsePenetrationThreshold) {
/*  250 */         positionalError = -((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).penetration * ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).erp / ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_4).timeStep;
/*      */       }
/*      */       
/*  253 */       float velocityError = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).restitution - rel_vel;
/*      */       
/*  255 */       float penetrationImpulse = positionalError * ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).jacDiagABInv;
/*  256 */       float velocityImpulse = velocityError * ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).jacDiagABInv;
/*  257 */       float normalImpulse = penetrationImpulse + velocityImpulse;
/*      */ 
/*      */ 
/*      */       
/*  261 */       float oldNormalImpulse = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse;
/*  262 */       float sum = oldNormalImpulse + normalImpulse;
/*  263 */       ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse = (0.0F > sum) ? 0.0F : sum;
/*      */       
/*  265 */       normalImpulse = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse - oldNormalImpulse;
/*      */       
/*  267 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*      */       
/*  269 */       tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  270 */       SYNTHETIC_LOCAL_VARIABLE_1.internalApplyImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentA, normalImpulse);
/*      */       
/*  272 */       tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  273 */       SYNTHETIC_LOCAL_VARIABLE_2.internalApplyImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentB, -normalImpulse);
/*      */ 
/*      */       
/*  276 */       return normalImpulse; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float resolveSingleFrictionCacheFriendly(SolverBody body1, SolverBody body2, SolverConstraint contactConstraint, ContactSolverInfo solverInfo, float appliedNormalImpulse) {
/*  285 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); float combinedFriction = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).friction;
/*      */       
/*  287 */       float limit = SYNTHETIC_LOCAL_VARIABLE_5 * combinedFriction;
/*      */       
/*  289 */       if (SYNTHETIC_LOCAL_VARIABLE_5 > 0.0F) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  296 */         float vel1Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).linearVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos1CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).angularVelocity);
/*  297 */         float vel2Dotn = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).linearVelocity) + ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).relpos2CrossNormal.dot(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).angularVelocity);
/*  298 */         float rel_vel = vel1Dotn - vel2Dotn;
/*      */ 
/*      */         
/*  301 */         float j1 = -rel_vel * ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).jacDiagABInv;
/*      */ 
/*      */         
/*  304 */         float oldTangentImpulse = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse;
/*  305 */         ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse = oldTangentImpulse + j1;
/*      */         
/*  307 */         if (limit < ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse) {
/*  308 */           ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse = limit;
/*      */         
/*      */         }
/*  311 */         else if (((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse < -limit) {
/*  312 */           ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse = -limit;
/*      */         } 
/*      */         
/*  315 */         j1 = ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).appliedImpulse - oldTangentImpulse;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  331 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*      */         
/*  333 */         tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_1).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  334 */         SYNTHETIC_LOCAL_VARIABLE_1.internalApplyImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentA, j1);
/*      */         
/*  336 */         tmp.scale(((SolverBody)SYNTHETIC_LOCAL_VARIABLE_2).invMass, (Tuple3f)((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).contactNormal);
/*  337 */         SYNTHETIC_LOCAL_VARIABLE_2.internalApplyImpulse(tmp, ((SolverConstraint)SYNTHETIC_LOCAL_VARIABLE_3).angularComponentB, -j1);
/*      */       } 
/*  339 */       return 0.0F; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */   
/*      */   protected void addFrictionConstraint(Vector3f normalAxis, int solverBodyIdA, int solverBodyIdB, int frictionIndex, ManifoldPoint cp, Vector3f rel_pos1, Vector3f rel_pos2, CollisionObject colObj0, CollisionObject colObj1, float relaxation) {
/*  344 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); RigidBody body0 = RigidBody.upcast((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_8);
/*  345 */       RigidBody body1 = RigidBody.upcast((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_9);
/*      */       
/*  347 */       SolverConstraint solverConstraint = (SolverConstraint)this.constraintsPool.get();
/*  348 */       this.tmpSolverFrictionConstraintPool.add(solverConstraint);
/*      */       
/*  350 */       solverConstraint.contactNormal.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*      */       
/*  352 */       solverConstraint.solverBodyIdA = SYNTHETIC_LOCAL_VARIABLE_2;
/*  353 */       solverConstraint.solverBodyIdB = SYNTHETIC_LOCAL_VARIABLE_3;
/*  354 */       solverConstraint.constraintType = SolverConstraintType.SOLVER_FRICTION_1D;
/*  355 */       solverConstraint.frictionIndex = SYNTHETIC_LOCAL_VARIABLE_4;
/*      */       
/*  357 */       solverConstraint.friction = ((ManifoldPoint)SYNTHETIC_LOCAL_VARIABLE_5).combinedFriction;
/*  358 */       solverConstraint.originalContactPoint = null;
/*      */       
/*  360 */       solverConstraint.appliedImpulse = 0.0F;
/*  361 */       solverConstraint.appliedPushImpulse = 0.0F;
/*  362 */       solverConstraint.penetration = 0.0F;
/*      */       
/*  364 */       Vector3f ftorqueAxis1 = stack.get$javax$vecmath$Vector3f();
/*  365 */       Matrix3f tmpMat = stack.get$javax$vecmath$Matrix3f();
/*      */ 
/*      */       
/*  368 */       ftorqueAxis1.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_6, solverConstraint.contactNormal);
/*  369 */       solverConstraint.relpos1CrossNormal.set((Tuple3f)ftorqueAxis1);
/*  370 */       if (body0 != null) {
/*  371 */         solverConstraint.angularComponentA.set((Tuple3f)ftorqueAxis1);
/*  372 */         body0.getInvInertiaTensorWorld(tmpMat).transform((Tuple3f)solverConstraint.angularComponentA);
/*      */       } else {
/*      */         
/*  375 */         solverConstraint.angularComponentA.set(0.0F, 0.0F, 0.0F);
/*      */       } 
/*      */ 
/*      */       
/*  379 */       ftorqueAxis1.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_7, solverConstraint.contactNormal);
/*  380 */       solverConstraint.relpos2CrossNormal.set((Tuple3f)ftorqueAxis1);
/*  381 */       if (body1 != null) {
/*  382 */         solverConstraint.angularComponentB.set((Tuple3f)ftorqueAxis1);
/*  383 */         body1.getInvInertiaTensorWorld(tmpMat).transform((Tuple3f)solverConstraint.angularComponentB);
/*      */       } else {
/*      */         
/*  386 */         solverConstraint.angularComponentB.set(0.0F, 0.0F, 0.0F);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  394 */       Vector3f vec = stack.get$javax$vecmath$Vector3f();
/*  395 */       float denom0 = 0.0F;
/*  396 */       float denom1 = 0.0F;
/*  397 */       if (body0 != null) {
/*  398 */         vec.cross(solverConstraint.angularComponentA, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_6);
/*  399 */         denom0 = body0.getInvMass() + SYNTHETIC_LOCAL_VARIABLE_1.dot(vec);
/*      */       } 
/*  401 */       if (body1 != null) {
/*  402 */         vec.cross(solverConstraint.angularComponentB, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_7);
/*  403 */         denom1 = body1.getInvMass() + SYNTHETIC_LOCAL_VARIABLE_1.dot(vec);
/*      */       } 
/*      */ 
/*      */       
/*  407 */       float denom = SYNTHETIC_LOCAL_VARIABLE_10 / (denom0 + denom1);
/*  408 */       solverConstraint.jacDiagABInv = denom; return; }
/*  409 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*      */   
/*      */   } public float solveGroupCacheFriendlySetup(ObjectArrayList<CollisionObject> bodies, int numBodies, ObjectArrayList<PersistentManifold> manifoldPtr, int manifold_offset, int numManifolds, ObjectArrayList<TypedConstraint> constraints, int constraints_offset, int numConstraints, ContactSolverInfo infoGlobal, IDebugDraw debugDrawer) {
/*  412 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */        }
/*      */     
/*      */     finally
/*      */     
/*      */     { 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  785 */       stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*      */   
/*      */   }
/*      */   
/*      */   public float solveGroupCacheFriendlyIterations(ObjectArrayList<CollisionObject> bodies, int numBodies, ObjectArrayList<PersistentManifold> manifoldPtr, int manifold_offset, int numManifolds, ObjectArrayList<TypedConstraint> constraints, int constraints_offset, int numConstraints, ContactSolverInfo infoGlobal, IDebugDraw debugDrawer) {
/*  790 */     BulletStats.pushProfile("solveGroupCacheFriendlyIterations");
/*      */     try {
/*  792 */       int numConstraintPool = this.tmpSolverConstraintPool.size();
/*  793 */       int numFrictionPool = this.tmpSolverFrictionConstraintPool.size();
/*      */ 
/*      */       
/*      */       int iteration;
/*      */       
/*  798 */       for (iteration = 0; iteration < infoGlobal.numIterations; iteration++) {
/*      */ 
/*      */         
/*  801 */         if ((infoGlobal.solverMode & 0x1) != 0 && (
/*  802 */           iteration & 0x7) == 0) {
/*  803 */           int i; for (i = 0; i < numConstraintPool; i++) {
/*  804 */             int tmp = this.orderTmpConstraintPool.get(i);
/*  805 */             int swapi = randInt2(i + 1);
/*  806 */             this.orderTmpConstraintPool.set(i, this.orderTmpConstraintPool.get(swapi));
/*  807 */             this.orderTmpConstraintPool.set(swapi, tmp);
/*      */           } 
/*      */           
/*  810 */           for (i = 0; i < numFrictionPool; i++) {
/*  811 */             int tmp = this.orderFrictionConstraintPool.get(i);
/*  812 */             int swapi = randInt2(i + 1);
/*  813 */             this.orderFrictionConstraintPool.set(i, this.orderFrictionConstraintPool.get(swapi));
/*  814 */             this.orderFrictionConstraintPool.set(swapi, tmp);
/*      */           } 
/*      */         } 
/*      */         
/*      */         int j;
/*  819 */         for (j = 0; j < numConstraints; j++) {
/*  820 */           TypedConstraint constraint = (TypedConstraint)constraints.getQuick(constraints_offset + j);
/*      */ 
/*      */           
/*  823 */           if (constraint.getRigidBodyA().getIslandTag() >= 0 && constraint.getRigidBodyA().getCompanionId() >= 0) {
/*  824 */             ((SolverBody)this.tmpSolverBodyPool.getQuick(constraint.getRigidBodyA().getCompanionId())).writebackVelocity();
/*      */           }
/*  826 */           if (constraint.getRigidBodyB().getIslandTag() >= 0 && constraint.getRigidBodyB().getCompanionId() >= 0) {
/*  827 */             ((SolverBody)this.tmpSolverBodyPool.getQuick(constraint.getRigidBodyB().getCompanionId())).writebackVelocity();
/*      */           }
/*      */           
/*  830 */           constraint.solveConstraint(infoGlobal.timeStep);
/*      */           
/*  832 */           if (constraint.getRigidBodyA().getIslandTag() >= 0 && constraint.getRigidBodyA().getCompanionId() >= 0) {
/*  833 */             ((SolverBody)this.tmpSolverBodyPool.getQuick(constraint.getRigidBodyA().getCompanionId())).readVelocity();
/*      */           }
/*  835 */           if (constraint.getRigidBodyB().getIslandTag() >= 0 && constraint.getRigidBodyB().getCompanionId() >= 0) {
/*  836 */             ((SolverBody)this.tmpSolverBodyPool.getQuick(constraint.getRigidBodyB().getCompanionId())).readVelocity();
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/*  841 */         int numPoolConstraints = this.tmpSolverConstraintPool.size();
/*  842 */         for (j = 0; j < numPoolConstraints; j++) {
/*  843 */           SolverConstraint solveManifold = (SolverConstraint)this.tmpSolverConstraintPool.getQuick(this.orderTmpConstraintPool.get(j));
/*  844 */           resolveSingleCollisionCombinedCacheFriendly((SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdA), (SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdB), solveManifold, infoGlobal);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  850 */         int numFrictionPoolConstraints = this.tmpSolverFrictionConstraintPool.size();
/*      */         
/*  852 */         for (j = 0; j < numFrictionPoolConstraints; j++) {
/*  853 */           SolverConstraint solveManifold = (SolverConstraint)this.tmpSolverFrictionConstraintPool.getQuick(this.orderFrictionConstraintPool.get(j));
/*      */           
/*  855 */           float totalImpulse = ((SolverConstraint)this.tmpSolverConstraintPool.getQuick(solveManifold.frictionIndex)).appliedImpulse + ((SolverConstraint)this.tmpSolverConstraintPool.getQuick(solveManifold.frictionIndex)).appliedPushImpulse;
/*      */ 
/*      */           
/*  858 */           resolveSingleFrictionCacheFriendly((SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdA), (SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdB), solveManifold, infoGlobal, totalImpulse);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  865 */       if (infoGlobal.splitImpulse) {
/*  866 */         for (iteration = 0; iteration < infoGlobal.numIterations; iteration++) {
/*      */           
/*  868 */           int numPoolConstraints = this.tmpSolverConstraintPool.size();
/*      */           
/*  870 */           for (int j = 0; j < numPoolConstraints; j++) {
/*  871 */             SolverConstraint solveManifold = (SolverConstraint)this.tmpSolverConstraintPool.getQuick(this.orderTmpConstraintPool.get(j));
/*      */             
/*  873 */             resolveSplitPenetrationImpulseCacheFriendly((SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdA), (SolverBody)this.tmpSolverBodyPool.getQuick(solveManifold.solverBodyIdB), solveManifold, infoGlobal);
/*      */           } 
/*      */         } 
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  881 */       return 0.0F;
/*      */     } finally {
/*      */       
/*  884 */       BulletStats.popProfile();
/*      */     } 
/*      */   }
/*      */   
/*      */   public float solveGroupCacheFriendly(ObjectArrayList<CollisionObject> bodies, int numBodies, ObjectArrayList<PersistentManifold> manifoldPtr, int manifold_offset, int numManifolds, ObjectArrayList<TypedConstraint> constraints, int constraints_offset, int numConstraints, ContactSolverInfo infoGlobal, IDebugDraw debugDrawer) {
/*  889 */     solveGroupCacheFriendlySetup(bodies, numBodies, manifoldPtr, manifold_offset, numManifolds, constraints, constraints_offset, numConstraints, infoGlobal, debugDrawer);
/*  890 */     solveGroupCacheFriendlyIterations(bodies, numBodies, manifoldPtr, manifold_offset, numManifolds, constraints, constraints_offset, numConstraints, infoGlobal, debugDrawer);
/*      */     
/*  892 */     int numPoolConstraints = this.tmpSolverConstraintPool.size();
/*  893 */     for (int j = 0; j < numPoolConstraints; j++) {
/*      */       
/*  895 */       SolverConstraint solveManifold = (SolverConstraint)this.tmpSolverConstraintPool.getQuick(j);
/*  896 */       ManifoldPoint pt = (ManifoldPoint)solveManifold.originalContactPoint;
/*  897 */       assert pt != null;
/*  898 */       pt.appliedImpulse = solveManifold.appliedImpulse;
/*  899 */       pt.appliedImpulseLateral1 = ((SolverConstraint)this.tmpSolverFrictionConstraintPool.getQuick(solveManifold.frictionIndex)).appliedImpulse;
/*  900 */       pt.appliedImpulseLateral1 = ((SolverConstraint)this.tmpSolverFrictionConstraintPool.getQuick(solveManifold.frictionIndex + 1)).appliedImpulse;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  905 */     if (infoGlobal.splitImpulse) {
/*  906 */       for (int k = 0; k < this.tmpSolverBodyPool.size(); k++) {
/*  907 */         ((SolverBody)this.tmpSolverBodyPool.getQuick(k)).writebackVelocity(infoGlobal.timeStep);
/*  908 */         this.bodiesPool.release(this.tmpSolverBodyPool.getQuick(k));
/*      */       } 
/*      */     } else {
/*      */       
/*  912 */       for (int k = 0; k < this.tmpSolverBodyPool.size(); k++) {
/*  913 */         ((SolverBody)this.tmpSolverBodyPool.getQuick(k)).writebackVelocity();
/*  914 */         this.bodiesPool.release(this.tmpSolverBodyPool.getQuick(k));
/*      */       } 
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
/*  929 */     this.tmpSolverBodyPool.clear();
/*      */     int i;
/*  931 */     for (i = 0; i < this.tmpSolverConstraintPool.size(); i++) {
/*  932 */       this.constraintsPool.release(this.tmpSolverConstraintPool.getQuick(i));
/*      */     }
/*  934 */     this.tmpSolverConstraintPool.clear();
/*      */     
/*  936 */     for (i = 0; i < this.tmpSolverFrictionConstraintPool.size(); i++) {
/*  937 */       this.constraintsPool.release(this.tmpSolverFrictionConstraintPool.getQuick(i));
/*      */     }
/*  939 */     this.tmpSolverFrictionConstraintPool.clear();
/*      */     
/*  941 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float solveGroup(ObjectArrayList<CollisionObject> bodies, int numBodies, ObjectArrayList<PersistentManifold> manifoldPtr, int manifold_offset, int numManifolds, ObjectArrayList<TypedConstraint> constraints, int constraints_offset, int numConstraints, ContactSolverInfo infoGlobal, IDebugDraw debugDrawer, Dispatcher dispatcher) {
/*  949 */     BulletStats.pushProfile("solveGroup");
/*      */     
/*      */     try {
/*  952 */       if ((infoGlobal.solverMode & 0x8) != 0) {
/*      */ 
/*      */         
/*  955 */         assert bodies != null;
/*  956 */         assert numBodies != 0;
/*  957 */         float value = solveGroupCacheFriendly(bodies, numBodies, manifoldPtr, manifold_offset, numManifolds, constraints, constraints_offset, numConstraints, infoGlobal, debugDrawer);
/*  958 */         return value;
/*      */       } 
/*      */       
/*  961 */       ContactSolverInfo info = new ContactSolverInfo(infoGlobal);
/*      */       
/*  963 */       int numiter = infoGlobal.numIterations;
/*      */       
/*  965 */       int totalPoints = 0;
/*      */       
/*      */       short s;
/*  968 */       for (s = 0; s < numManifolds; s = (short)(s + 1)) {
/*  969 */         PersistentManifold manifold = (PersistentManifold)manifoldPtr.getQuick(manifold_offset + s);
/*  970 */         prepareConstraints(manifold, info, debugDrawer);
/*      */         short p;
/*  972 */         for (p = 0; p < ((PersistentManifold)manifoldPtr.getQuick(manifold_offset + s)).getNumContacts(); p = (short)(p + 1)) {
/*  973 */           (this.gOrder[totalPoints]).manifoldIndex = s;
/*  974 */           (this.gOrder[totalPoints]).pointIndex = p;
/*  975 */           totalPoints++;
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  982 */       for (int j = 0; j < numConstraints; j++) {
/*  983 */         TypedConstraint constraint = (TypedConstraint)constraints.getQuick(constraints_offset + j);
/*  984 */         constraint.buildJacobian();
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  991 */       for (int iteration = 0; iteration < numiter; iteration++) {
/*      */         
/*  993 */         if ((infoGlobal.solverMode & 0x1) != 0 && (
/*  994 */           iteration & 0x7) == 0) {
/*  995 */           for (int k = 0; k < totalPoints; k++) {
/*      */             
/*  997 */             OrderIndex tmp = this.gOrder[k];
/*  998 */             int swapi = randInt2(k + 1);
/*  999 */             this.gOrder[k] = this.gOrder[swapi];
/* 1000 */             this.gOrder[swapi] = tmp;
/*      */           } 
/*      */         }
/*      */         
/*      */         int i;
/* 1005 */         for (i = 0; i < numConstraints; i++) {
/* 1006 */           TypedConstraint constraint = (TypedConstraint)constraints.getQuick(constraints_offset + i);
/* 1007 */           constraint.solveConstraint(info.timeStep);
/*      */         } 
/*      */         
/* 1010 */         for (i = 0; i < totalPoints; i++) {
/* 1011 */           PersistentManifold manifold = (PersistentManifold)manifoldPtr.getQuick(manifold_offset + (this.gOrder[i]).manifoldIndex);
/* 1012 */           solve((RigidBody)manifold.getBody0(), (RigidBody)manifold.getBody1(), manifold.getContactPoint((this.gOrder[i]).pointIndex), info, iteration, debugDrawer);
/*      */         } 
/*      */ 
/*      */         
/* 1016 */         for (i = 0; i < totalPoints; i++) {
/* 1017 */           PersistentManifold manifold = (PersistentManifold)manifoldPtr.getQuick(manifold_offset + (this.gOrder[i]).manifoldIndex);
/* 1018 */           solveFriction((RigidBody)manifold.getBody0(), (RigidBody)manifold.getBody1(), manifold.getContactPoint((this.gOrder[i]).pointIndex), info, iteration, debugDrawer);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1025 */       return 0.0F;
/*      */     } finally {
/*      */       
/* 1028 */       BulletStats.popProfile();
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void prepareConstraints(PersistentManifold manifoldPtr, ContactSolverInfo info, IDebugDraw debugDrawer) {
/* 1033 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); RigidBody body0 = (RigidBody)SYNTHETIC_LOCAL_VARIABLE_1.getBody0();
/* 1034 */       RigidBody body1 = (RigidBody)SYNTHETIC_LOCAL_VARIABLE_1.getBody1();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1041 */       int numpoints = SYNTHETIC_LOCAL_VARIABLE_1.getNumContacts();
/*      */       
/* 1043 */       BulletStats.gTotalContactPoints += numpoints;
/*      */       
/* 1045 */       Vector3f tmpVec = stack.get$javax$vecmath$Vector3f();
/* 1046 */       Matrix3f tmpMat3 = stack.get$javax$vecmath$Matrix3f();
/*      */       
/* 1048 */       Vector3f pos1 = stack.get$javax$vecmath$Vector3f();
/* 1049 */       Vector3f pos2 = stack.get$javax$vecmath$Vector3f();
/* 1050 */       Vector3f rel_pos1 = stack.get$javax$vecmath$Vector3f();
/* 1051 */       Vector3f rel_pos2 = stack.get$javax$vecmath$Vector3f();
/* 1052 */       Vector3f vel1 = stack.get$javax$vecmath$Vector3f();
/* 1053 */       Vector3f vel2 = stack.get$javax$vecmath$Vector3f();
/* 1054 */       Vector3f vel = stack.get$javax$vecmath$Vector3f();
/* 1055 */       Vector3f totalImpulse = stack.get$javax$vecmath$Vector3f();
/* 1056 */       Vector3f torqueAxis0 = stack.get$javax$vecmath$Vector3f();
/* 1057 */       Vector3f torqueAxis1 = stack.get$javax$vecmath$Vector3f();
/* 1058 */       Vector3f ftorqueAxis0 = stack.get$javax$vecmath$Vector3f();
/* 1059 */       Vector3f ftorqueAxis1 = stack.get$javax$vecmath$Vector3f();
/*      */       
/* 1061 */       for (int i = 0; i < numpoints; i++) {
/* 1062 */         ManifoldPoint cp = SYNTHETIC_LOCAL_VARIABLE_1.getContactPoint(i);
/* 1063 */         if (cp.getDistance() <= 0.0F) {
/* 1064 */           cp.getPositionWorldOnA(pos1);
/* 1065 */           cp.getPositionWorldOnB(pos2);
/*      */           
/* 1067 */           rel_pos1.sub((Tuple3f)pos1, (Tuple3f)body0.getCenterOfMassPosition(tmpVec));
/* 1068 */           rel_pos2.sub((Tuple3f)pos2, (Tuple3f)body1.getCenterOfMassPosition(tmpVec));
/*      */ 
/*      */           
/* 1071 */           Matrix3f mat1 = (body0.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform())).basis;
/* 1072 */           mat1.transpose();
/*      */           
/* 1074 */           Matrix3f mat2 = (body1.getCenterOfMassTransform(stack.get$com$bulletphysics$linearmath$Transform())).basis;
/* 1075 */           mat2.transpose();
/*      */           
/* 1077 */           JacobianEntry jac = (JacobianEntry)this.jacobiansPool.get();
/* 1078 */           jac.init(mat1, mat2, rel_pos1, rel_pos2, cp.normalWorldOnB, body0.getInvInertiaDiagLocal(stack.get$javax$vecmath$Vector3f()), body0.getInvMass(), body1.getInvInertiaDiagLocal(stack.get$javax$vecmath$Vector3f()), body1.getInvMass());
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1083 */           float jacDiagAB = jac.getDiagonal();
/* 1084 */           this.jacobiansPool.release(jac);
/*      */           
/* 1086 */           ConstraintPersistentData cpd = (ConstraintPersistentData)cp.userPersistentData;
/* 1087 */           if (cpd != null) {
/*      */             
/* 1089 */             cpd.persistentLifeTime++;
/* 1090 */             if (cpd.persistentLifeTime != cp.getLifeTime())
/*      */             {
/*      */               
/* 1093 */               cpd.reset();
/* 1094 */               cpd.persistentLifeTime = cp.getLifeTime();
/*      */ 
/*      */             
/*      */             }
/*      */ 
/*      */ 
/*      */           
/*      */           }
/*      */           else {
/*      */ 
/*      */             
/* 1105 */             cpd = new ConstraintPersistentData();
/*      */ 
/*      */             
/* 1108 */             this.totalCpd++;
/*      */             
/* 1110 */             cp.userPersistentData = cpd;
/* 1111 */             cpd.persistentLifeTime = cp.getLifeTime();
/*      */           } 
/*      */           
/* 1114 */           assert cpd != null;
/*      */           
/* 1116 */           cpd.jacDiagABInv = 1.0F / jacDiagAB;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1121 */           cpd.frictionSolverFunc = this.frictionDispatch[body0.frictionSolverType][body1.frictionSolverType];
/* 1122 */           cpd.contactSolverFunc = this.contactDispatch[body0.contactSolverType][body1.contactSolverType];
/*      */           
/* 1124 */           body0.getVelocityInLocalPoint(rel_pos1, vel1);
/* 1125 */           body1.getVelocityInLocalPoint(rel_pos2, vel2);
/* 1126 */           vel.sub((Tuple3f)vel1, (Tuple3f)vel2);
/*      */ 
/*      */           
/* 1129 */           float rel_vel = cp.normalWorldOnB.dot(vel);
/*      */           
/* 1131 */           float combinedRestitution = cp.combinedRestitution;
/*      */           
/* 1133 */           cpd.penetration = cp.getDistance();
/* 1134 */           cpd.friction = cp.combinedFriction;
/* 1135 */           cpd.restitution = restitutionCurve(rel_vel, combinedRestitution);
/* 1136 */           if (cpd.restitution <= 0.0F) {
/* 1137 */             cpd.restitution = 0.0F;
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1143 */           float penVel = -cpd.penetration / ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_2).timeStep;
/*      */           
/* 1145 */           if (cpd.restitution > penVel) {
/* 1146 */             cpd.penetration = 0.0F;
/*      */           }
/*      */           
/* 1149 */           float relaxation = ((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_2).damping;
/* 1150 */           if ((((ContactSolverInfo)SYNTHETIC_LOCAL_VARIABLE_2).solverMode & 0x4) != 0) {
/* 1151 */             cpd.appliedImpulse *= relaxation;
/*      */           } else {
/*      */             
/* 1154 */             cpd.appliedImpulse = 0.0F;
/*      */           } 
/*      */ 
/*      */           
/* 1158 */           cpd.prevAppliedImpulse = cpd.appliedImpulse;
/*      */ 
/*      */           
/* 1161 */           TransformUtil.planeSpace1(cp.normalWorldOnB, cpd.frictionWorldTangential0, cpd.frictionWorldTangential1);
/*      */ 
/*      */ 
/*      */           
/* 1165 */           cpd.accumulatedTangentImpulse0 = 0.0F;
/* 1166 */           cpd.accumulatedTangentImpulse1 = 0.0F;
/*      */           
/* 1168 */           float denom0 = body0.computeImpulseDenominator(pos1, cpd.frictionWorldTangential0);
/* 1169 */           float denom1 = body1.computeImpulseDenominator(pos2, cpd.frictionWorldTangential0);
/* 1170 */           float denom = relaxation / (denom0 + denom1);
/* 1171 */           cpd.jacDiagABInvTangent0 = denom;
/*      */           
/* 1173 */           denom0 = body0.computeImpulseDenominator(pos1, cpd.frictionWorldTangential1);
/* 1174 */           denom1 = body1.computeImpulseDenominator(pos2, cpd.frictionWorldTangential1);
/* 1175 */           denom = relaxation / (denom0 + denom1);
/* 1176 */           cpd.jacDiagABInvTangent1 = denom;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1184 */           totalImpulse.scale(cpd.appliedImpulse, (Tuple3f)cp.normalWorldOnB);
/*      */ 
/*      */ 
/*      */           
/* 1188 */           torqueAxis0.cross(rel_pos1, cp.normalWorldOnB);
/*      */           
/* 1190 */           cpd.angularComponentA.set((Tuple3f)torqueAxis0);
/* 1191 */           body0.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.angularComponentA);
/*      */           
/* 1193 */           torqueAxis1.cross(rel_pos2, cp.normalWorldOnB);
/*      */           
/* 1195 */           cpd.angularComponentB.set((Tuple3f)torqueAxis1);
/* 1196 */           body1.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.angularComponentB);
/*      */ 
/*      */           
/* 1199 */           ftorqueAxis0.cross(rel_pos1, cpd.frictionWorldTangential0);
/*      */           
/* 1201 */           cpd.frictionAngularComponent0A.set((Tuple3f)ftorqueAxis0);
/* 1202 */           body0.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.frictionAngularComponent0A);
/*      */ 
/*      */           
/* 1205 */           ftorqueAxis1.cross(rel_pos1, cpd.frictionWorldTangential1);
/*      */           
/* 1207 */           cpd.frictionAngularComponent1A.set((Tuple3f)ftorqueAxis1);
/* 1208 */           body0.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.frictionAngularComponent1A);
/*      */ 
/*      */           
/* 1211 */           ftorqueAxis0.cross(rel_pos2, cpd.frictionWorldTangential0);
/*      */           
/* 1213 */           cpd.frictionAngularComponent0B.set((Tuple3f)ftorqueAxis0);
/* 1214 */           body1.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.frictionAngularComponent0B);
/*      */ 
/*      */           
/* 1217 */           ftorqueAxis1.cross(rel_pos2, cpd.frictionWorldTangential1);
/*      */           
/* 1219 */           cpd.frictionAngularComponent1B.set((Tuple3f)ftorqueAxis1);
/* 1220 */           body1.getInvInertiaTensorWorld(tmpMat3).transform((Tuple3f)cpd.frictionAngularComponent1B);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1226 */           body0.applyImpulse(totalImpulse, rel_pos1);
/*      */           
/* 1228 */           tmpVec.negate((Tuple3f)totalImpulse);
/* 1229 */           body1.applyImpulse(tmpVec, rel_pos2);
/*      */         } 
/*      */       } 
/*      */       return; }
/*      */     finally
/* 1234 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*      */   
/*      */   } public float solveCombinedContactFriction(RigidBody body0, RigidBody body1, ManifoldPoint cp, ContactSolverInfo info, int iter, IDebugDraw debugDrawer) {
/* 1237 */     float maxImpulse = 0.0F;
/*      */ 
/*      */     
/* 1240 */     if (cp.getDistance() <= 0.0F) {
/*      */ 
/*      */       
/* 1243 */       float impulse = ContactConstraint.resolveSingleCollisionCombined(body0, body1, cp, info);
/*      */       
/* 1245 */       if (maxImpulse < impulse) {
/* 1246 */         maxImpulse = impulse;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1251 */     return maxImpulse;
/*      */   }
/*      */   
/*      */   protected float solve(RigidBody body0, RigidBody body1, ManifoldPoint cp, ContactSolverInfo info, int iter, IDebugDraw debugDrawer) {
/* 1255 */     float maxImpulse = 0.0F;
/*      */ 
/*      */     
/* 1258 */     if (cp.getDistance() <= 0.0F) {
/*      */       
/* 1260 */       ConstraintPersistentData cpd = (ConstraintPersistentData)cp.userPersistentData;
/* 1261 */       float impulse = cpd.contactSolverFunc.resolveContact(body0, body1, cp, info);
/*      */       
/* 1263 */       if (maxImpulse < impulse) {
/* 1264 */         maxImpulse = impulse;
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1270 */     return maxImpulse;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float solveFriction(RigidBody body0, RigidBody body1, ManifoldPoint cp, ContactSolverInfo info, int iter, IDebugDraw debugDrawer) {
/* 1275 */     if (cp.getDistance() <= 0.0F) {
/* 1276 */       ConstraintPersistentData cpd = (ConstraintPersistentData)cp.userPersistentData;
/* 1277 */       cpd.frictionSolverFunc.resolveContact(body0, body1, cp, info);
/*      */     } 
/*      */     
/* 1280 */     return 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void reset() {
/* 1285 */     this.btSeed2 = 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setContactSolverFunc(ContactSolverFunc func, int type0, int type1) {
/* 1293 */     this.contactDispatch[type0][type1] = func;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFrictionSolverFunc(ContactSolverFunc func, int type0, int type1) {
/* 1301 */     this.frictionDispatch[type0][type1] = func;
/*      */   }
/*      */   
/*      */   public void setRandSeed(long seed) {
/* 1305 */     this.btSeed2 = seed;
/*      */   }
/*      */   
/*      */   public long getRandSeed() {
/* 1309 */     return this.btSeed2;
/*      */   }
/*      */   
/*      */   private static class OrderIndex {
/*      */     public int manifoldIndex;
/*      */     public int pointIndex;
/*      */     
/*      */     private OrderIndex() {}
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\constraintsolver\SequentialImpulseConstraintSolver.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */