/*     */ package com.wurmonline.client.collision.jbullet;
/*     */ 
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseInterface;
/*     */ import com.bulletphysics.collision.broadphase.DbvtBroadphase;
/*     */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*     */ import com.bulletphysics.collision.broadphase.OverlappingPairCallback;
/*     */ import com.bulletphysics.collision.dispatch.CollisionConfiguration;
/*     */ import com.bulletphysics.collision.dispatch.CollisionDispatcher;
/*     */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*     */ import com.bulletphysics.collision.dispatch.DefaultCollisionConfiguration;
/*     */ import com.bulletphysics.collision.dispatch.GhostObject;
/*     */ import com.bulletphysics.collision.dispatch.GhostPairCallback;
/*     */ import com.bulletphysics.collision.dispatch.PairCachingGhostObject;
/*     */ import com.bulletphysics.collision.shapes.BoxShape;
/*     */ import com.bulletphysics.collision.shapes.CapsuleShape;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.collision.shapes.SphereShape;
/*     */ import com.bulletphysics.dynamics.DiscreteDynamicsWorld;
/*     */ import com.bulletphysics.dynamics.DynamicsWorld;
/*     */ import com.bulletphysics.dynamics.InternalTickCallback;
/*     */ import com.bulletphysics.dynamics.RigidBody;
/*     */ import com.bulletphysics.dynamics.RigidBodyConstructionInfo;
/*     */ import com.bulletphysics.dynamics.constraintsolver.ConstraintSolver;
/*     */ import com.bulletphysics.dynamics.constraintsolver.SequentialImpulseConstraintSolver;
/*     */ import com.bulletphysics.linearmath.DefaultMotionState;
/*     */ import com.bulletphysics.linearmath.IDebugDraw;
/*     */ import com.bulletphysics.linearmath.MotionState;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.wurmonline.client.collision.CollisionManager;
/*     */ import com.wurmonline.client.game.CaveDataBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.TreePosition;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.structures.FloorData;
/*     */ import com.wurmonline.client.renderer.structures.RoofData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CollisionManagerDiscreteDynamic
/*     */   implements CollisionManager
/*     */ {
/*  53 */   private final Map<StructureData, RigidBody> structures = new HashMap<>();
/*  54 */   private final Map<TreePosition, RigidBody> trees = new HashMap<>();
/*     */ 
/*     */   
/*     */   private final DiscreteDynamicsWorld dynamicsWorld;
/*     */   
/*     */   GhostObject player;
/*     */   
/*  61 */   SphereShape treeShape = new SphereShape(1.0F);
/*  62 */   BoxShape horizontalWallShape = new BoxShape(new Vector3f(2.0F, 0.1F, 2.0F));
/*  63 */   BoxShape verticalWallShape = new BoxShape(new Vector3f(0.1F, 2.0F, 2.0F));
/*  64 */   private Vector3f currentPosition = new Vector3f();
/*  65 */   private Vector3f targetPosition = new Vector3f();
/*  66 */   private Vector3f playerSpeed = new Vector3f();
/*     */ 
/*     */   
/*     */   private PlayerController playerController;
/*     */ 
/*     */   
/*     */   boolean onFloor = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionManagerDiscreteDynamic() {
/*  77 */     DefaultCollisionConfiguration defaultCollisionConfiguration = new DefaultCollisionConfiguration();
/*     */ 
/*     */ 
/*     */     
/*  81 */     CollisionDispatcher dispatcher = new CollisionDispatcher((CollisionConfiguration)defaultCollisionConfiguration);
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
/*  95 */     DbvtBroadphase broadPhaseInterface = new DbvtBroadphase();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     SequentialImpulseConstraintSolver solver = new SequentialImpulseConstraintSolver();
/*     */ 
/*     */     
/* 105 */     this.dynamicsWorld = new DiscreteDynamicsWorld((Dispatcher)dispatcher, (BroadphaseInterface)broadPhaseInterface, (ConstraintSolver)solver, (CollisionConfiguration)defaultCollisionConfiguration);
/*     */     
/* 107 */     this.dynamicsWorld.setGravity(new Vector3f(0.0F, 0.0F, -1.0F));
/* 108 */     this.player = createPlayerCapsule();
/* 109 */     this.dynamicsWorld.addCollisionObject((CollisionObject)this.player);
/* 110 */     InternalTickCallback cb = new WurmCallback();
/* 111 */     this.dynamicsWorld.setInternalTickCallback(cb, "world user");
/* 112 */     IDebugDraw debugDrawer = new WurmGLDebugDrawer();
/* 113 */     debugDrawer.setDebugMode(11);
/* 114 */     this.dynamicsWorld.setDebugDrawer(debugDrawer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class WurmCallback
/*     */     extends InternalTickCallback
/*     */   {
/*     */     public void internalTick(DynamicsWorld world, float timeStep) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dumpStatistics() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(WallData wall) {
/*     */     BoxShape boxShape;
/* 144 */     Transform transform = new Transform();
/* 145 */     transform.setIdentity();
/*     */ 
/*     */     
/* 148 */     if (wall.getDir() == 0) {
/*     */       
/* 150 */       boxShape = this.horizontalWallShape;
/* 151 */       transform.origin.set((Tuple3f)new Vector3f(wall.getXPos() + 2.0F, wall.getYPos(), wall.getHPos() + 1.0F));
/*     */     }
/*     */     else {
/*     */       
/* 155 */       boxShape = this.verticalWallShape;
/* 156 */       transform.origin.set((Tuple3f)new Vector3f(wall.getXPos(), wall.getYPos() + 2.0F, wall.getHPos() + 1.0F));
/*     */     } 
/*     */     
/* 159 */     DefaultMotionState defaultMotionState = new DefaultMotionState(transform);
/*     */     
/* 161 */     RigidBodyConstructionInfo rbConstructionInfo = new RigidBodyConstructionInfo(0.0F, (MotionState)defaultMotionState, (CollisionShape)boxShape);
/* 162 */     RigidBody rigidBody = new RigidBody(rbConstructionInfo);
/* 163 */     rigidBody.setCollisionFlags(rigidBody.getCollisionFlags() | 0x4);
/* 164 */     rigidBody.setCollisionFlags(rigidBody.getCollisionFlags() | 0x1);
/* 165 */     this.structures.put(wall, rigidBody);
/* 166 */     this.dynamicsWorld.addRigidBody(rigidBody);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(WallData structure) {
/* 177 */     RigidBody toDelete = this.structures.get(structure);
/*     */     
/* 179 */     if (toDelete == null)
/* 180 */       return false; 
/* 181 */     this.structures.remove(structure);
/* 182 */     this.dynamicsWorld.removeRigidBody(toDelete);
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moveObject(long wurmId, Vector3f p) {
/* 192 */     Transform start = new Transform();
/* 193 */     Transform end = new Transform();
/* 194 */     start.setIdentity();
/* 195 */     end.setIdentity();
/*     */     
/* 197 */     this.targetPosition = p;
/* 198 */     Transform moved = new Transform();
/* 199 */     moved.setIdentity();
/* 200 */     moved.origin.set(p.x, p.y, p.z);
/* 201 */     this.player.setWorldTransform(moved);
/*     */ 
/*     */     
/* 204 */     start.origin.set((Tuple3f)this.currentPosition);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private GhostObject createPlayerCapsule() {
/* 224 */     CapsuleShape capsuleShape = new CapsuleShape(2.0F, 5.0F);
/* 225 */     Vector3f inertia = new Vector3f(0.0F, 0.0F, 0.0F);
/* 226 */     float mass = 1.0F;
/* 227 */     Transform transform = new Transform();
/* 228 */     transform.origin.set((Tuple3f)new Vector3f(0.0F, 50.0F, 0.0F));
/* 229 */     capsuleShape.calculateLocalInertia(1.0F, inertia);
/* 230 */     PairCachingGhostObject ob = new PairCachingGhostObject();
/* 231 */     ob.setActivationState(4);
/*     */ 
/*     */     
/* 234 */     ob.setCollisionFlags(ob.getCollisionFlags() | 0x10);
/* 235 */     ob.setCollisionShape((CollisionShape)capsuleShape);
/*     */     
/* 237 */     GhostPairCallback ghostPairCallback = new GhostPairCallback();
/* 238 */     this.dynamicsWorld.getPairCache().setInternalGhostPairCallback((OverlappingPairCallback)ghostPairCallback);
/*     */     
/* 240 */     this.playerController = new PlayerController(ob, (ConvexShape)capsuleShape);
/*     */     
/* 242 */     this.dynamicsWorld.addAction(this.playerController);
/* 243 */     return (GhostObject)ob;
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
/*     */   public void clear() {}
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
/*     */   public Vector3f getObjectPosition(long wurmId) {
/* 267 */     return this.targetPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stepSimulation(boolean ignoreCollisions, float terrainHeight) {
/* 273 */     this.dynamicsWorld.stepSimulation(0.016666668F, 10);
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
/*     */ 
/*     */   
/*     */   public boolean removeStructure(FloorData floor) {
/* 326 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(RoofData roof) {
/* 333 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTree(TreePosition tree) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(FloorData floor) {
/* 347 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(RoofData roof) {
/* 354 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(StructureData structure) {
/* 361 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeStructure(StructureData structure) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMayPass(FenceData fence, boolean passable) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMayPass(WallData wall, boolean passable) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMayPass(FloorData floor, boolean passable) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMayPass(BridgePartData bridgePart, boolean passable) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rigCollidables(float xPosUsed, float yPosUsed, int layer, boolean onStartTile, boolean isFlying, int heightOffset, Vector3f newPosition) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlayerSize(float f) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTree(TreePosition treePosition) {
/* 414 */     Transform transform = new Transform();
/*     */ 
/*     */     
/* 417 */     transform.setIdentity();
/* 418 */     transform.origin.set((Tuple3f)new Vector3f(treePosition.getX(), treePosition.getY(), treePosition.getH()));
/* 419 */     DefaultMotionState defaultMotionState = new DefaultMotionState(transform);
/* 420 */     RigidBodyConstructionInfo rbConstructionInfo = new RigidBodyConstructionInfo(0.0F, (MotionState)defaultMotionState, (CollisionShape)this.treeShape);
/* 421 */     RigidBody rigidBody = new RigidBody(rbConstructionInfo);
/* 422 */     rigidBody.setCollisionFlags(rigidBody.getCollisionFlags() | 0x4);
/* 423 */     rigidBody.setCollisionFlags(rigidBody.getCollisionFlags() | 0x1);
/* 424 */     this.trees.put(treePosition, rigidBody);
/* 425 */     this.dynamicsWorld.addRigidBody(rigidBody);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addMesh(long wurmId, TriangleMesh[] mesh) {
/* 431 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeMesh(long wurmId) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCaveLines() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addOrRemoveCaveWall(CaveDataBuffer b, int x, int y) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDebug(Queue queue, int height, int width) {
/* 470 */     this.dynamicsWorld.debugDrawWorld();
/*     */   }
/*     */   
/*     */   public class KinematicMotionState
/*     */     extends MotionState
/*     */   {
/*     */     private final Transform worldTransform;
/*     */     
/*     */     public KinematicMotionState() {
/* 479 */       this.worldTransform = new Transform();
/* 480 */       this.worldTransform.setIdentity();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Transform getWorldTransform(Transform out) {
/* 486 */       out.set(this.worldTransform);
/* 487 */       return out;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setWorldTransform(Transform worldTrans) {
/* 493 */       this.worldTransform.set(worldTrans);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(FenceData fence) {
/* 500 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(FenceData fence) {
/* 507 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 513 */     return new Vector3f();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnFloor() {
/* 519 */     return this.onFloor;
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
/*     */   public boolean addStructure(BridgePartData bridgePart) {
/* 531 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(BridgePartData bridgePart) {
/* 542 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\jbullet\CollisionManagerDiscreteDynamic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */