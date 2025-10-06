/*    */ package com.wurmonline.client.collision.jbullet;
/*    */ 
/*    */ import com.bulletphysics.collision.broadphase.BroadphasePair;
/*    */ import com.bulletphysics.collision.broadphase.HashedOverlappingPairCache;
/*    */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*    */ import com.bulletphysics.collision.dispatch.PairCachingGhostObject;
/*    */ import com.bulletphysics.collision.narrowphase.ManifoldPoint;
/*    */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*    */ import com.bulletphysics.collision.shapes.ConvexShape;
/*    */ import com.bulletphysics.dynamics.ActionInterface;
/*    */ import com.bulletphysics.linearmath.IDebugDraw;
/*    */ import com.bulletphysics.util.ObjectArrayList;
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PlayerController
/*    */   extends ActionInterface
/*    */ {
/*    */   private PairCachingGhostObject ghostObject;
/* 24 */   private ObjectArrayList<PersistentManifold> manifoldArray = new ObjectArrayList();
/*    */   
/* 26 */   private ObjectArrayList<ManifoldPoint> contactPoints = new ObjectArrayList();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 32 */   private Vector3f tmpVecA = new Vector3f();
/* 33 */   private Vector3f tmpVecB = new Vector3f();
/*    */   
/* 35 */   private Vector3f color = new Vector3f(1.0F, 1.0F, 1.0F);
/*    */ 
/*    */   
/*    */   public PlayerController(PairCachingGhostObject ghostObject, ConvexShape convexShape) {
/* 39 */     this.ghostObject = ghostObject;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void debugDraw(IDebugDraw debugDraw) {
/* 46 */     for (ManifoldPoint point : this.contactPoints) {
/*    */       
/* 48 */       point.getPositionWorldOnA(this.tmpVecA);
/* 49 */       point.getPositionWorldOnB(this.tmpVecB);
/* 50 */       debugDraw.drawLine(this.tmpVecA, this.tmpVecB, this.color);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateAction(CollisionWorld collisionWorld, float deltaTime) {
/* 59 */     HashedOverlappingPairCache pairCache = this.ghostObject.getOverlappingPairCache();
/*    */     
/* 61 */     ObjectArrayList<BroadphasePair> overlappingPairArray = pairCache.getOverlappingPairArray();
/*    */     
/* 63 */     int numPairs = pairCache.getNumOverlappingPairs();
/* 64 */     this.manifoldArray.clear();
/* 65 */     this.contactPoints.clear();
/* 66 */     for (int i = 0; i < numPairs; i++) {
/*    */       
/* 68 */       BroadphasePair pair = (BroadphasePair)overlappingPairArray.get(i);
/*    */       
/* 70 */       BroadphasePair collisionPair = collisionWorld.getPairCache().findPair(pair.pProxy0, pair.pProxy1);
/* 71 */       collisionPair.algorithm.getAllContactManifolds(this.manifoldArray);
/* 72 */       int numManifolds = this.manifoldArray.size();
/* 73 */       for (int j = 0; j < numManifolds; j++) {
/*    */         
/* 75 */         PersistentManifold manifold = (PersistentManifold)this.manifoldArray.get(j);
/* 76 */         for (int p = 0; p < manifold.getNumContacts(); p++) {
/*    */           
/* 78 */           ManifoldPoint point = manifold.getContactPoint(p);
/* 79 */           this.contactPoints.add(point);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\jbullet\PlayerController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */