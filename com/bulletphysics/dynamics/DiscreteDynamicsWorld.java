/*      */ package com.bulletphysics.dynamics;
/*      */ 
/*      */ import com.bulletphysics.;
/*      */ import com.bulletphysics.BulletGlobals;
/*      */ import com.bulletphysics.BulletStats;
/*      */ import com.bulletphysics.collision.broadphase.BroadphaseInterface;
/*      */ import com.bulletphysics.collision.broadphase.BroadphasePair;
/*      */ import com.bulletphysics.collision.broadphase.BroadphaseProxy;
/*      */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*      */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*      */ import com.bulletphysics.collision.broadphase.OverlappingPairCache;
/*      */ import com.bulletphysics.collision.dispatch.CollisionConfiguration;
/*      */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*      */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*      */ import com.bulletphysics.collision.dispatch.SimulationIslandManager;
/*      */ import com.bulletphysics.collision.narrowphase.ManifoldPoint;
/*      */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*      */ import com.bulletphysics.collision.shapes.CollisionShape;
/*      */ import com.bulletphysics.collision.shapes.ConvexShape;
/*      */ import com.bulletphysics.collision.shapes.SphereShape;
/*      */ import com.bulletphysics.dynamics.constraintsolver.ConstraintSolver;
/*      */ import com.bulletphysics.dynamics.constraintsolver.ContactSolverInfo;
/*      */ import com.bulletphysics.dynamics.constraintsolver.SequentialImpulseConstraintSolver;
/*      */ import com.bulletphysics.dynamics.constraintsolver.TypedConstraint;
/*      */ import com.bulletphysics.dynamics.vehicle.RaycastVehicle;
/*      */ import com.bulletphysics.linearmath.CProfileManager;
/*      */ import com.bulletphysics.linearmath.IDebugDraw;
/*      */ import com.bulletphysics.linearmath.MiscUtil;
/*      */ import com.bulletphysics.linearmath.ScalarUtil;
/*      */ import com.bulletphysics.linearmath.Transform;
/*      */ import com.bulletphysics.linearmath.TransformUtil;
/*      */ import com.bulletphysics.util.ObjectArrayList;
/*      */ import java.util.Comparator;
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
/*      */ public class DiscreteDynamicsWorld
/*      */   extends DynamicsWorld
/*      */ {
/*      */   protected ConstraintSolver constraintSolver;
/*      */   protected SimulationIslandManager islandManager;
/*   73 */   protected final ObjectArrayList<TypedConstraint> constraints = new ObjectArrayList();
/*   74 */   protected final Vector3f gravity = new Vector3f(0.0F, -10.0F, 0.0F);
/*      */ 
/*      */   
/*   77 */   protected float localTime = 0.016666668F;
/*      */   
/*      */   protected boolean ownsIslandManager;
/*      */   
/*      */   protected boolean ownsConstraintSolver;
/*      */   
/*   83 */   protected ObjectArrayList<RaycastVehicle> vehicles = new ObjectArrayList();
/*      */   
/*   85 */   protected ObjectArrayList<ActionInterface> actions = new ObjectArrayList();
/*      */   
/*   87 */   protected int profileTimings = 0; private ObjectArrayList<TypedConstraint> sortedConstraints;
/*      */   private InplaceSolverIslandCallback solverCallback;
/*      */   
/*   90 */   public DiscreteDynamicsWorld(Dispatcher dispatcher, BroadphaseInterface pairCache, ConstraintSolver constraintSolver, CollisionConfiguration collisionConfiguration) { super(dispatcher, pairCache, collisionConfiguration);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  614 */     this.sortedConstraints = new ObjectArrayList();
/*  615 */     this.solverCallback = new InplaceSolverIslandCallback(); this.constraintSolver = constraintSolver; if (this.constraintSolver == null) { this.constraintSolver = (ConstraintSolver)new SequentialImpulseConstraintSolver(); this.ownsConstraintSolver = true; } else { this.ownsConstraintSolver = false; }  this.islandManager = new SimulationIslandManager(); this.ownsIslandManager = true; }
/*      */   protected void saveKinematicState(float timeStep) { for (int i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null) if (body.getActivationState() != 2 && body.isKinematicObject()) body.saveKinematicState(timeStep);   }  }
/*      */   public void debugDrawWorld() { .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); if (getDebugDrawer() != null && (getDebugDrawer().getDebugMode() & 0x8) != 0) { int numManifolds = getDispatcher().getNumManifolds(); Vector3f color = stack.get$javax$vecmath$Vector3f(); color.set(0.0F, 0.0F, 0.0F); for (int i = 0; i < numManifolds; i++) { PersistentManifold contactManifold = getDispatcher().getManifoldByIndexInternal(i); int numContacts = contactManifold.getNumContacts(); for (int j = 0; j < numContacts; j++) { ManifoldPoint cp = contactManifold.getContactPoint(j); getDebugDrawer().drawContactPoint(cp.positionWorldOnB, cp.normalWorldOnB, cp.getDistance(), cp.getLifeTime(), color); }  }  }  if (getDebugDrawer() != null && (getDebugDrawer().getDebugMode() & 0x3) != 0) { Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform(); Vector3f minAabb = stack.get$javax$vecmath$Vector3f(); Vector3f maxAabb = stack.get$javax$vecmath$Vector3f(); Vector3f colorvec = stack.get$javax$vecmath$Vector3f(); int i; for (i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); if (getDebugDrawer() != null && (getDebugDrawer().getDebugMode() & 0x1) != 0) { Vector3f color = stack.get$javax$vecmath$Vector3f(); color.set(255.0F, 255.0F, 255.0F); switch (colObj.getActivationState()) { case 1: color.set(255.0F, 255.0F, 255.0F); break;case 2: color.set(0.0F, 255.0F, 0.0F); break;case 3: color.set(0.0F, 255.0F, 255.0F); break;case 4: color.set(255.0F, 0.0F, 0.0F); break;case 5: color.set(255.0F, 255.0F, 0.0F); break;default: color.set(255.0F, 0.0F, 0.0F); break; }  debugDrawObject(colObj.getWorldTransform(tmpTrans), colObj.getCollisionShape(), color); }  if (this.debugDrawer != null && (this.debugDrawer.getDebugMode() & 0x2) != 0) { colorvec.set(1.0F, 0.0F, 0.0F); colObj.getCollisionShape().getAabb(colObj.getWorldTransform(tmpTrans), minAabb, maxAabb); this.debugDrawer.drawAabb(minAabb, maxAabb, colorvec); }  }  Vector3f wheelColor = stack.get$javax$vecmath$Vector3f(); Vector3f wheelPosWS = stack.get$javax$vecmath$Vector3f(); Vector3f axle = stack.get$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f(); for (i = 0; i < this.vehicles.size(); i++) { for (int v = 0; v < ((RaycastVehicle)this.vehicles.getQuick(i)).getNumWheels(); v++) { wheelColor.set(0.0F, 255.0F, 255.0F); if ((((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).raycastInfo.isInContact) { wheelColor.set(0.0F, 0.0F, 255.0F); } else { wheelColor.set(255.0F, 0.0F, 255.0F); }  wheelPosWS.set((Tuple3f)(((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).worldTransform.origin); axle.set((((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).worldTransform.basis.getElement(0, ((RaycastVehicle)this.vehicles.getQuick(i)).getRightAxis()), (((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).worldTransform.basis.getElement(1, ((RaycastVehicle)this.vehicles.getQuick(i)).getRightAxis()), (((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).worldTransform.basis.getElement(2, ((RaycastVehicle)this.vehicles.getQuick(i)).getRightAxis())); tmp.add((Tuple3f)wheelPosWS, (Tuple3f)axle); this.debugDrawer.drawLine(wheelPosWS, tmp, wheelColor); this.debugDrawer.drawLine(wheelPosWS, (((RaycastVehicle)this.vehicles.getQuick(i)).getWheelInfo(v)).raycastInfo.contactPointWS, wheelColor); }  }  if (getDebugDrawer() != null && getDebugDrawer().getDebugMode() != 0) for (i = 0; i < this.actions.size(); i++) ((ActionInterface)this.actions.getQuick(i)).debugDraw(this.debugDrawer);   }  return; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }  }
/*  618 */   public void clearForces() { for (int i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null) body.clearForces();  }  } public void applyGravity() { for (int i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null && body.isActive()) body.applyGravity();  }  } protected void synchronizeMotionStates() { .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform interpolatedTransform = stack.get$com$bulletphysics$linearmath$Transform(); Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform(); Vector3f tmpLinVel = stack.get$javax$vecmath$Vector3f(); Vector3f tmpAngVel = stack.get$javax$vecmath$Vector3f(); int i; for (i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null && body.getMotionState() != null && !body.isStaticOrKinematicObject()) { TransformUtil.integrateTransform(body.getInterpolationWorldTransform(tmpTrans), body.getInterpolationLinearVelocity(tmpLinVel), body.getInterpolationAngularVelocity(tmpAngVel), this.localTime * body.getHitFraction(), interpolatedTransform); body.getMotionState().setWorldTransform(interpolatedTransform); }  }  if (getDebugDrawer() != null && (getDebugDrawer().getDebugMode() & 0x1) != 0) for (i = 0; i < this.vehicles.size(); i++) { for (int v = 0; v < ((RaycastVehicle)this.vehicles.getQuick(i)).getNumWheels(); v++) ((RaycastVehicle)this.vehicles.getQuick(i)).updateWheelTransform(v, true);  }   return; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }  } public int stepSimulation(float timeStep, int maxSubSteps, float fixedTimeStep) { startProfiling(timeStep); long t0 = System.nanoTime(); BulletStats.pushProfile("stepSimulation"); try { int numSimulationSubSteps = 0; if (maxSubSteps != 0) { this.localTime += timeStep; if (this.localTime >= fixedTimeStep) { numSimulationSubSteps = (int)(this.localTime / fixedTimeStep); this.localTime -= numSimulationSubSteps * fixedTimeStep; }  } else { fixedTimeStep = timeStep; this.localTime = timeStep; if (ScalarUtil.fuzzyZero(timeStep)) { numSimulationSubSteps = 0; maxSubSteps = 0; } else { numSimulationSubSteps = 1; maxSubSteps = 1; }  }  if (getDebugDrawer() != null) BulletGlobals.setDeactivationDisabled(((getDebugDrawer().getDebugMode() & 0x10) != 0));  if (numSimulationSubSteps != 0) { saveKinematicState(fixedTimeStep); applyGravity(); int clampedSimulationSteps = (numSimulationSubSteps > maxSubSteps) ? maxSubSteps : numSimulationSubSteps; for (int i = 0; i < clampedSimulationSteps; i++) { internalSingleStepSimulation(fixedTimeStep); synchronizeMotionStates(); }  }  synchronizeMotionStates(); clearForces(); CProfileManager.incrementFrameCounter(); return numSimulationSubSteps; } finally { BulletStats.popProfile(); BulletStats.stepSimulationTime = (System.nanoTime() - t0) / 1000000L; }  } protected void internalSingleStepSimulation(float timeStep) { BulletStats.pushProfile("internalSingleStepSimulation"); try { predictUnconstraintMotion(timeStep); DispatcherInfo dispatchInfo = getDispatchInfo(); dispatchInfo.timeStep = timeStep; dispatchInfo.stepCount = 0; dispatchInfo.debugDraw = getDebugDrawer(); performDiscreteCollisionDetection(); calculateSimulationIslands(); (getSolverInfo()).timeStep = timeStep; solveConstraints(getSolverInfo()); integrateTransforms(timeStep); updateActions(timeStep); updateVehicles(timeStep); updateActivationState(timeStep); if (this.internalTickCallback != null) this.internalTickCallback.internalTick(this, timeStep);  } finally { BulletStats.popProfile(); }  } public void setGravity(Vector3f gravity) { this.gravity.set((Tuple3f)gravity); for (int i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null) body.setGravity(gravity);  }  } public Vector3f getGravity(Vector3f out) { out.set((Tuple3f)this.gravity); return out; } public void removeRigidBody(RigidBody body) { removeCollisionObject(body); } public void addRigidBody(RigidBody body) { if (!body.isStaticOrKinematicObject()) body.setGravity(this.gravity);  if (body.getCollisionShape() != null) { boolean isDynamic = (!body.isStaticObject() && !body.isKinematicObject()); short collisionFilterGroup = isDynamic ? 1 : 2; short collisionFilterMask = isDynamic ? -1 : -3; addCollisionObject(body, collisionFilterGroup, collisionFilterMask); }  } protected void solveConstraints(ContactSolverInfo solverInfo) { BulletStats.pushProfile("solveConstraints");
/*      */ 
/*      */     
/*  621 */     try { this.sortedConstraints.clear();
/*  622 */       for (int i = 0; i < this.constraints.size(); i++) {
/*  623 */         this.sortedConstraints.add(this.constraints.getQuick(i));
/*      */       }
/*      */       
/*  626 */       MiscUtil.quickSort(this.sortedConstraints, sortConstraintOnIslandPredicate);
/*      */       
/*  628 */       ObjectArrayList<TypedConstraint> constraintsPtr = (getNumConstraints() != 0) ? this.sortedConstraints : null;
/*      */       
/*  630 */       this.solverCallback.init(solverInfo, this.constraintSolver, constraintsPtr, this.sortedConstraints.size(), this.debugDrawer, this.dispatcher1);
/*      */       
/*  632 */       this.constraintSolver.prepareSolve(getCollisionWorld().getNumCollisionObjects(), getCollisionWorld().getDispatcher().getNumManifolds());
/*      */ 
/*      */       
/*  635 */       this.islandManager.buildAndProcessIslands(getCollisionWorld().getDispatcher(), getCollisionWorld().getCollisionObjectArray(), this.solverCallback);
/*      */       
/*  637 */       this.constraintSolver.allSolved(solverInfo, this.debugDrawer); }
/*      */     finally
/*      */     
/*  640 */     { BulletStats.popProfile(); }  }
/*      */   public void addRigidBody(RigidBody body, short group, short mask) { if (!body.isStaticOrKinematicObject()) body.setGravity(this.gravity);  if (body.getCollisionShape() != null) addCollisionObject(body, group, mask);  }
/*      */   public void updateActions(float timeStep) { BulletStats.pushProfile("updateActions"); try { for (int i = 0; i < this.actions.size(); i++) ((ActionInterface)this.actions.getQuick(i)).updateAction(this, timeStep);  } finally { BulletStats.popProfile(); }  }
/*      */   protected void updateVehicles(float timeStep) { BulletStats.pushProfile("updateVehicles"); try { for (int i = 0; i < this.vehicles.size(); i++) { RaycastVehicle vehicle = (RaycastVehicle)this.vehicles.getQuick(i); vehicle.updateVehicle(timeStep); }  } finally { BulletStats.popProfile(); }  }
/*      */   protected void updateActivationState(float timeStep) { .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); BulletStats.pushProfile("updateActivationState"); try { Vector3f tmp = stack.get$javax$vecmath$Vector3f(); for (int i = 0; i < this.collisionObjects.size(); i++) { CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i); RigidBody body = RigidBody.upcast(colObj); if (body != null) { body.updateDeactivation(SYNTHETIC_LOCAL_VARIABLE_1); if (body.wantsSleeping()) { if (body.isStaticOrKinematicObject()) { body.setActivationState(2); } else { if (body.getActivationState() == 1) body.setActivationState(3);  if (body.getActivationState() == 2) { tmp.set(0.0F, 0.0F, 0.0F); body.setAngularVelocity(tmp); body.setLinearVelocity(tmp); }  }  } else if (body.getActivationState() != 4) { body.setActivationState(1); }  }  }  } finally { BulletStats.popProfile(); }  return; } finally { stack.pop$javax$vecmath$Vector3f(); }  } public void addConstraint(TypedConstraint constraint, boolean disableCollisionsBetweenLinkedBodies) { this.constraints.add(constraint); if (disableCollisionsBetweenLinkedBodies) { constraint.getRigidBodyA().addConstraintRef(constraint); constraint.getRigidBodyB().addConstraintRef(constraint); }  } public void removeConstraint(TypedConstraint constraint) { this.constraints.remove(constraint); constraint.getRigidBodyA().removeConstraintRef(constraint); constraint.getRigidBodyB().removeConstraintRef(constraint); } public void addAction(ActionInterface action) { this.actions.add(action); } public void removeAction(ActionInterface action) { this.actions.remove(action); } public void addVehicle(RaycastVehicle vehicle) { this.vehicles.add(vehicle); } public void removeVehicle(RaycastVehicle vehicle) { this.vehicles.remove(vehicle); } private static int getConstraintIslandId(TypedConstraint lhs) { CollisionObject rcolObj0 = lhs.getRigidBodyA(); CollisionObject rcolObj1 = lhs.getRigidBodyB(); int islandId = (rcolObj0.getIslandTag() >= 0) ? rcolObj0.getIslandTag() : rcolObj1.getIslandTag(); return islandId; } private static class InplaceSolverIslandCallback extends SimulationIslandManager.IslandCallback {
/*  645 */     public ContactSolverInfo solverInfo; public ConstraintSolver solver; public ObjectArrayList<TypedConstraint> sortedConstraints; public int numConstraints; public IDebugDraw debugDrawer; public Dispatcher dispatcher; private InplaceSolverIslandCallback() {} public void init(ContactSolverInfo solverInfo, ConstraintSolver solver, ObjectArrayList<TypedConstraint> sortedConstraints, int numConstraints, IDebugDraw debugDrawer, Dispatcher dispatcher) { this.solverInfo = solverInfo; this.solver = solver; this.sortedConstraints = sortedConstraints; this.numConstraints = numConstraints; this.debugDrawer = debugDrawer; this.dispatcher = dispatcher; } public void processIsland(ObjectArrayList<CollisionObject> bodies, int numBodies, ObjectArrayList<PersistentManifold> manifolds, int manifolds_offset, int numManifolds, int islandId) { if (islandId < 0) { this.solver.solveGroup(bodies, numBodies, manifolds, manifolds_offset, numManifolds, this.sortedConstraints, 0, this.numConstraints, this.solverInfo, this.debugDrawer, this.dispatcher); } else { int startConstraint_idx = -1; int numCurConstraints = 0; int i; for (i = 0; i < this.numConstraints; i++) { if (DiscreteDynamicsWorld.getConstraintIslandId((TypedConstraint)this.sortedConstraints.getQuick(i)) == islandId) { startConstraint_idx = i; break; }  }  for (; i < this.numConstraints; i++) { if (DiscreteDynamicsWorld.getConstraintIslandId((TypedConstraint)this.sortedConstraints.getQuick(i)) == islandId) numCurConstraints++;  }  if (numManifolds + numCurConstraints > 0) this.solver.solveGroup(bodies, numBodies, manifolds, manifolds_offset, numManifolds, this.sortedConstraints, startConstraint_idx, numCurConstraints, this.solverInfo, this.debugDrawer, this.dispatcher);  }  } } protected void calculateSimulationIslands() { BulletStats.pushProfile("calculateSimulationIslands");
/*      */     try {
/*  647 */       getSimulationIslandManager().updateActivationState(getCollisionWorld(), getCollisionWorld().getDispatcher());
/*      */ 
/*      */ 
/*      */       
/*  651 */       int numConstraints = this.constraints.size();
/*  652 */       for (int i = 0; i < numConstraints; i++) {
/*  653 */         TypedConstraint constraint = (TypedConstraint)this.constraints.getQuick(i);
/*      */         
/*  655 */         RigidBody colObj0 = constraint.getRigidBodyA();
/*  656 */         RigidBody colObj1 = constraint.getRigidBodyB();
/*      */         
/*  658 */         if (colObj0 != null && !colObj0.isStaticOrKinematicObject() && colObj1 != null && !colObj1.isStaticOrKinematicObject())
/*      */         {
/*      */           
/*  661 */           if (colObj0.isActive() || colObj1.isActive()) {
/*  662 */             getSimulationIslandManager().getUnionFind().unite(colObj0.getIslandTag(), colObj1.getIslandTag());
/*      */           }
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  669 */       getSimulationIslandManager().storeIslandActivationState(getCollisionWorld());
/*      */     } finally {
/*      */       
/*  672 */       BulletStats.popProfile();
/*      */     }  }
/*      */ 
/*      */   
/*      */   protected void integrateTransforms(float timeStep) {
/*  677 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); BulletStats.pushProfile("integrateTransforms");
/*      */       try {
/*  679 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  680 */         Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*      */         
/*  682 */         Transform predictedTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  683 */         for (int i = 0; i < this.collisionObjects.size(); i++) {
/*  684 */           CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i);
/*  685 */           RigidBody body = RigidBody.upcast(colObj);
/*  686 */           if (body != null) {
/*  687 */             body.setHitFraction(1.0F);
/*      */             
/*  689 */             if (body.isActive() && !body.isStaticOrKinematicObject()) {
/*  690 */               body.predictIntegratedTransform(SYNTHETIC_LOCAL_VARIABLE_1, predictedTrans);
/*      */               
/*  692 */               tmp.sub((Tuple3f)predictedTrans.origin, (Tuple3f)(body.getWorldTransform(tmpTrans)).origin);
/*  693 */               float squareMotion = tmp.lengthSquared();
/*      */               
/*  695 */               if (body.getCcdSquareMotionThreshold() != 0.0F && body.getCcdSquareMotionThreshold() < squareMotion) {
/*  696 */                 BulletStats.pushProfile("CCD motion clamping");
/*      */                 try {
/*  698 */                   if (body.getCollisionShape().isConvex()) {
/*  699 */                     BulletStats.gNumClampedCcdMotions++;
/*      */                     
/*  701 */                     ClosestNotMeConvexResultCallback sweepResults = new ClosestNotMeConvexResultCallback(body, (body.getWorldTransform(tmpTrans)).origin, predictedTrans.origin, getBroadphase().getOverlappingPairCache(), getDispatcher());
/*      */                     
/*  703 */                     SphereShape tmpSphere = new SphereShape(body.getCcdSweptSphereRadius());
/*      */                     
/*  705 */                     sweepResults.collisionFilterGroup = (body.getBroadphaseProxy()).collisionFilterGroup;
/*  706 */                     sweepResults.collisionFilterMask = (body.getBroadphaseProxy()).collisionFilterMask;
/*      */                     
/*  708 */                     convexSweepTest((ConvexShape)tmpSphere, body.getWorldTransform(tmpTrans), predictedTrans, (CollisionWorld.ConvexResultCallback)sweepResults);
/*      */                     
/*  710 */                     if (sweepResults.hasHit() && sweepResults.closestHitFraction > 1.0E-4F) {
/*  711 */                       body.setHitFraction(sweepResults.closestHitFraction);
/*  712 */                       body.predictIntegratedTransform(SYNTHETIC_LOCAL_VARIABLE_1 * body.getHitFraction(), predictedTrans);
/*  713 */                       body.setHitFraction(0.0F);
/*      */                     }
/*      */                   
/*      */                   } 
/*      */                 } finally {
/*      */                   
/*  719 */                   BulletStats.popProfile();
/*      */                 } 
/*      */               } 
/*      */               
/*  723 */               body.proceedToTransform(predictedTrans);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } finally {
/*      */         
/*  729 */         BulletStats.popProfile();
/*      */       }  return; }
/*  731 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } protected void predictUnconstraintMotion(float timeStep) {
/*  734 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); BulletStats.pushProfile("predictUnconstraintMotion");
/*      */       try {
/*  736 */         Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*      */         
/*  738 */         for (int i = 0; i < this.collisionObjects.size(); i++) {
/*  739 */           CollisionObject colObj = (CollisionObject)this.collisionObjects.getQuick(i);
/*  740 */           RigidBody body = RigidBody.upcast(colObj);
/*  741 */           if (body != null && 
/*  742 */             !body.isStaticOrKinematicObject() && 
/*  743 */             body.isActive()) {
/*  744 */             body.integrateVelocities(SYNTHETIC_LOCAL_VARIABLE_1);
/*      */             
/*  746 */             body.applyDamping(SYNTHETIC_LOCAL_VARIABLE_1);
/*      */             
/*  748 */             body.predictIntegratedTransform(SYNTHETIC_LOCAL_VARIABLE_1, body.getInterpolationWorldTransform(tmpTrans));
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       } finally {
/*      */         
/*  755 */         BulletStats.popProfile();
/*      */       }  return; }
/*  757 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*      */   
/*      */   }
/*      */   protected void startProfiling(float timeStep) {
/*  761 */     CProfileManager.reset();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void debugDrawSphere(float radius, Transform transform, Vector3f color) {
/*  766 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f start = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin);
/*      */       
/*  768 */       Vector3f xoffs = stack.get$javax$vecmath$Vector3f();
/*  769 */       xoffs.set(SYNTHETIC_LOCAL_VARIABLE_1, 0.0F, 0.0F);
/*  770 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis.transform((Tuple3f)xoffs);
/*  771 */       Vector3f yoffs = stack.get$javax$vecmath$Vector3f();
/*  772 */       yoffs.set(0.0F, SYNTHETIC_LOCAL_VARIABLE_1, 0.0F);
/*  773 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis.transform((Tuple3f)yoffs);
/*  774 */       Vector3f zoffs = stack.get$javax$vecmath$Vector3f();
/*  775 */       zoffs.set(0.0F, 0.0F, SYNTHETIC_LOCAL_VARIABLE_1);
/*  776 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis.transform((Tuple3f)zoffs);
/*      */       
/*  778 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  779 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*      */ 
/*      */       
/*  782 */       tmp1.sub((Tuple3f)start, (Tuple3f)xoffs);
/*  783 */       tmp2.add((Tuple3f)start, (Tuple3f)yoffs);
/*  784 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  785 */       tmp1.add((Tuple3f)start, (Tuple3f)yoffs);
/*  786 */       tmp2.add((Tuple3f)start, (Tuple3f)xoffs);
/*  787 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  788 */       tmp1.add((Tuple3f)start, (Tuple3f)xoffs);
/*  789 */       tmp2.sub((Tuple3f)start, (Tuple3f)yoffs);
/*  790 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  791 */       tmp1.sub((Tuple3f)start, (Tuple3f)yoffs);
/*  792 */       tmp2.sub((Tuple3f)start, (Tuple3f)xoffs);
/*  793 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*      */ 
/*      */       
/*  796 */       tmp1.sub((Tuple3f)start, (Tuple3f)xoffs);
/*  797 */       tmp2.add((Tuple3f)start, (Tuple3f)zoffs);
/*  798 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  799 */       tmp1.add((Tuple3f)start, (Tuple3f)zoffs);
/*  800 */       tmp2.add((Tuple3f)start, (Tuple3f)xoffs);
/*  801 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  802 */       tmp1.add((Tuple3f)start, (Tuple3f)xoffs);
/*  803 */       tmp2.sub((Tuple3f)start, (Tuple3f)zoffs);
/*  804 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  805 */       tmp1.sub((Tuple3f)start, (Tuple3f)zoffs);
/*  806 */       tmp2.sub((Tuple3f)start, (Tuple3f)xoffs);
/*  807 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*      */ 
/*      */       
/*  810 */       tmp1.sub((Tuple3f)start, (Tuple3f)yoffs);
/*  811 */       tmp2.add((Tuple3f)start, (Tuple3f)zoffs);
/*  812 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  813 */       tmp1.add((Tuple3f)start, (Tuple3f)zoffs);
/*  814 */       tmp2.add((Tuple3f)start, (Tuple3f)yoffs);
/*  815 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  816 */       tmp1.add((Tuple3f)start, (Tuple3f)yoffs);
/*  817 */       tmp2.sub((Tuple3f)start, (Tuple3f)zoffs);
/*  818 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  819 */       tmp1.sub((Tuple3f)start, (Tuple3f)zoffs);
/*  820 */       tmp2.sub((Tuple3f)start, (Tuple3f)yoffs);
/*  821 */       getDebugDrawer().drawLine(tmp1, tmp2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3); return; }
/*  822 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public void debugDrawObject(Transform worldTransform, CollisionShape shape, Vector3f color) {
/*  825 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  826 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*      */ 
/*      */ 
/*      */       
/*  830 */       Vector3f start = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin);
/*      */       
/*  832 */       tmp.set(1.0F, 0.0F, 0.0F);
/*  833 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.transform((Tuple3f)tmp);
/*  834 */       tmp.add((Tuple3f)start);
/*  835 */       tmp2.set(1.0F, 0.0F, 0.0F);
/*  836 */       getDebugDrawer().drawLine(start, tmp, tmp2);
/*      */       
/*  838 */       tmp.set(0.0F, 1.0F, 0.0F);
/*  839 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.transform((Tuple3f)tmp);
/*  840 */       tmp.add((Tuple3f)start);
/*  841 */       tmp2.set(0.0F, 1.0F, 0.0F);
/*  842 */       getDebugDrawer().drawLine(start, tmp, tmp2);
/*      */       
/*  844 */       tmp.set(0.0F, 0.0F, 1.0F);
/*  845 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis.transform((Tuple3f)tmp);
/*  846 */       tmp.add((Tuple3f)start);
/*  847 */       tmp2.set(0.0F, 0.0F, 1.0F);
/*  848 */       getDebugDrawer().drawLine(start, tmp, tmp2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       return; }
/*      */     finally
/* 1009 */     { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */   public void setConstraintSolver(ConstraintSolver solver) {
/* 1013 */     if (this.ownsConstraintSolver);
/*      */ 
/*      */     
/* 1016 */     this.ownsConstraintSolver = false;
/* 1017 */     this.constraintSolver = solver;
/*      */   }
/*      */ 
/*      */   
/*      */   public ConstraintSolver getConstraintSolver() {
/* 1022 */     return this.constraintSolver;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumConstraints() {
/* 1027 */     return this.constraints.size();
/*      */   }
/*      */ 
/*      */   
/*      */   public TypedConstraint getConstraint(int index) {
/* 1032 */     return (TypedConstraint)this.constraints.getQuick(index);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNumActions() {
/* 1038 */     return this.actions.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ActionInterface getAction(int index) {
/* 1044 */     return (ActionInterface)this.actions.getQuick(index);
/*      */   }
/*      */   
/*      */   public SimulationIslandManager getSimulationIslandManager() {
/* 1048 */     return this.islandManager;
/*      */   }
/*      */   
/*      */   public CollisionWorld getCollisionWorld() {
/* 1052 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public DynamicsWorldType getWorldType() {
/* 1057 */     return DynamicsWorldType.DISCRETE_DYNAMICS_WORLD;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNumTasks(int numTasks) {}
/*      */ 
/*      */   
/* 1065 */   private static final Comparator<TypedConstraint> sortConstraintOnIslandPredicate = new Comparator<TypedConstraint>()
/*      */     {
/*      */       public int compare(TypedConstraint lhs, TypedConstraint rhs) {
/* 1068 */         int rIslandId0 = DiscreteDynamicsWorld.getConstraintIslandId(rhs);
/* 1069 */         int lIslandId0 = DiscreteDynamicsWorld.getConstraintIslandId(lhs);
/* 1070 */         return (lIslandId0 < rIslandId0) ? -1 : 1;
/*      */       }
/*      */     };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static class ClosestNotMeConvexResultCallback
/*      */     extends CollisionWorld.ClosestConvexResultCallback
/*      */   {
/*      */     private CollisionObject me;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1107 */     private float allowedPenetration = 0.0F;
/*      */     private OverlappingPairCache pairCache;
/*      */     private Dispatcher dispatcher;
/*      */     
/*      */     public ClosestNotMeConvexResultCallback(CollisionObject me, Vector3f fromA, Vector3f toA, OverlappingPairCache pairCache, Dispatcher dispatcher) {
/* 1112 */       super(fromA, toA);
/* 1113 */       this.me = me;
/* 1114 */       this.pairCache = pairCache;
/* 1115 */       this.dispatcher = dispatcher;
/*      */     }
/*      */ 
/*      */     
/*      */     public float addSingleResult(CollisionWorld.LocalConvexResult convexResult, boolean normalInWorldSpace) {
/* 1120 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); if (((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitCollisionObject == this.me) {
/* 1121 */           return 1.0F;
/*      */         }
/*      */         
/* 1124 */         Vector3f linVelA = stack.get$javax$vecmath$Vector3f(), linVelB = stack.get$javax$vecmath$Vector3f();
/* 1125 */         linVelA.sub((Tuple3f)this.convexToWorld, (Tuple3f)this.convexFromWorld);
/* 1126 */         linVelB.set(0.0F, 0.0F, 0.0F);
/*      */         
/* 1128 */         Vector3f relativeVelocity = stack.get$javax$vecmath$Vector3f();
/* 1129 */         relativeVelocity.sub((Tuple3f)linVelA, (Tuple3f)linVelB);
/*      */         
/* 1131 */         if (((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1).hitNormalLocal.dot(relativeVelocity) >= -this.allowedPenetration) {
/* 1132 */           return 1.0F;
/*      */         }
/*      */         
/* 1135 */         return super.addSingleResult((CollisionWorld.LocalConvexResult)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */     
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean needsCollision(BroadphaseProxy proxy0) {
/* 1141 */       if (proxy0.clientObject == this.me) {
/* 1142 */         return false;
/*      */       }
/*      */ 
/*      */       
/* 1146 */       if (!super.needsCollision(proxy0)) {
/* 1147 */         return false;
/*      */       }
/*      */       
/* 1150 */       CollisionObject otherObj = (CollisionObject)proxy0.clientObject;
/*      */ 
/*      */       
/* 1153 */       if (this.dispatcher.needsResponse(this.me, otherObj)) {
/*      */         
/* 1155 */         ObjectArrayList<PersistentManifold> manifoldArray = new ObjectArrayList();
/* 1156 */         BroadphasePair collisionPair = this.pairCache.findPair(this.me.getBroadphaseHandle(), proxy0);
/* 1157 */         if (collisionPair != null && 
/* 1158 */           collisionPair.algorithm != null) {
/*      */           
/* 1160 */           collisionPair.algorithm.getAllContactManifolds(manifoldArray);
/* 1161 */           for (int j = 0; j < manifoldArray.size(); j++) {
/* 1162 */             PersistentManifold manifold = (PersistentManifold)manifoldArray.getQuick(j);
/* 1163 */             if (manifold.getNumContacts() > 0) {
/* 1164 */               return false;
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1170 */       return true;
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\DiscreteDynamicsWorld.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */