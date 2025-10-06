/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.CompoundShape;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.util.ObjectArrayList;
/*     */ import com.bulletphysics.util.ObjectPool;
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
/*     */ public class CompoundCollisionAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*  45 */   private final ObjectArrayList<CollisionAlgorithm> childCollisionAlgorithms = new ObjectArrayList();
/*     */   private boolean isSwapped;
/*     */   
/*     */   public void init(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1, boolean isSwapped) {
/*  49 */     init(ci);
/*     */     
/*  51 */     this.isSwapped = isSwapped;
/*     */     
/*  53 */     CollisionObject colObj = isSwapped ? body1 : body0;
/*  54 */     CollisionObject otherObj = isSwapped ? body0 : body1;
/*  55 */     assert colObj.getCollisionShape().isCompound();
/*     */     
/*  57 */     CompoundShape compoundShape = (CompoundShape)colObj.getCollisionShape();
/*  58 */     int numChildren = compoundShape.getNumChildShapes();
/*     */ 
/*     */ 
/*     */     
/*  62 */     for (int i = 0; i < numChildren; i++) {
/*  63 */       CollisionShape tmpShape = colObj.getCollisionShape();
/*  64 */       CollisionShape childShape = compoundShape.getChildShape(i);
/*  65 */       colObj.internalSetTemporaryCollisionShape(childShape);
/*  66 */       this.childCollisionAlgorithms.add(ci.dispatcher1.findAlgorithm(colObj, otherObj));
/*  67 */       colObj.internalSetTemporaryCollisionShape(tmpShape);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  73 */     int numChildren = this.childCollisionAlgorithms.size();
/*  74 */     for (int i = 0; i < numChildren; i++)
/*     */     {
/*  76 */       this.dispatcher.freeCollisionAlgorithm((CollisionAlgorithm)this.childCollisionAlgorithms.getQuick(i));
/*     */     }
/*  78 */     this.childCollisionAlgorithms.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  83 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); Object object1 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_1;
/*  84 */       Object object2 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_1 : SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/*  86 */       assert object1.getCollisionShape().isCompound();
/*  87 */       CompoundShape compoundShape = (CompoundShape)object1.getCollisionShape();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  97 */       Transform orgTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  98 */       Transform childTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*  99 */       Transform orgInterpolationTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 100 */       Transform newChildWorldTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 102 */       int numChildren = this.childCollisionAlgorithms.size();
/*     */       
/* 104 */       for (int i = 0; i < numChildren; i++) {
/*     */         
/* 106 */         CollisionShape childShape = compoundShape.getChildShape(i);
/*     */ 
/*     */         
/* 109 */         object1.getWorldTransform(orgTrans);
/* 110 */         object1.getInterpolationWorldTransform(orgInterpolationTrans);
/*     */         
/* 112 */         compoundShape.getChildTransform(i, childTrans);
/* 113 */         newChildWorldTrans.mul(orgTrans, childTrans);
/* 114 */         object1.setWorldTransform(newChildWorldTrans);
/* 115 */         object1.setInterpolationWorldTransform(newChildWorldTrans);
/*     */ 
/*     */         
/* 118 */         CollisionShape tmpShape = object1.getCollisionShape();
/* 119 */         object1.internalSetTemporaryCollisionShape(childShape);
/* 120 */         ((CollisionAlgorithm)this.childCollisionAlgorithms.getQuick(i)).processCollision((CollisionObject)object1, (CollisionObject)object2, (DispatcherInfo)SYNTHETIC_LOCAL_VARIABLE_3, (ManifoldResult)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */         
/* 122 */         object1.internalSetTemporaryCollisionShape(tmpShape);
/* 123 */         object1.setWorldTransform(orgTrans);
/* 124 */         object1.setInterpolationWorldTransform(orgInterpolationTrans);
/*     */       }  return; }
/* 126 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   }
/*     */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 130 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); Object object1 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_1;
/* 131 */       Object object2 = this.isSwapped ? SYNTHETIC_LOCAL_VARIABLE_1 : SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/* 133 */       assert object1.getCollisionShape().isCompound();
/*     */       
/* 135 */       CompoundShape compoundShape = (CompoundShape)object1.getCollisionShape();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 144 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 145 */       Transform orgTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 146 */       Transform childTrans = stack.get$com$bulletphysics$linearmath$Transform();
/* 147 */       float hitFraction = 1.0F;
/*     */       
/* 149 */       int numChildren = this.childCollisionAlgorithms.size();
/*     */       
/* 151 */       for (int i = 0; i < numChildren; i++) {
/*     */         
/* 153 */         CollisionShape childShape = compoundShape.getChildShape(i);
/*     */ 
/*     */         
/* 156 */         object1.getWorldTransform(orgTrans);
/*     */         
/* 158 */         compoundShape.getChildTransform(i, childTrans);
/*     */         
/* 160 */         tmpTrans.set(orgTrans);
/* 161 */         tmpTrans.mul(childTrans);
/* 162 */         object1.setWorldTransform(tmpTrans);
/*     */         
/* 164 */         CollisionShape tmpShape = object1.getCollisionShape();
/* 165 */         object1.internalSetTemporaryCollisionShape(childShape);
/* 166 */         float frac = ((CollisionAlgorithm)this.childCollisionAlgorithms.getQuick(i)).calculateTimeOfImpact((CollisionObject)object1, (CollisionObject)object2, (DispatcherInfo)SYNTHETIC_LOCAL_VARIABLE_3, (ManifoldResult)SYNTHETIC_LOCAL_VARIABLE_4);
/* 167 */         if (frac < hitFraction) {
/* 168 */           hitFraction = frac;
/*     */         }
/*     */         
/* 171 */         object1.internalSetTemporaryCollisionShape(tmpShape);
/* 172 */         object1.setWorldTransform(orgTrans);
/*     */       } 
/* 174 */       return hitFraction; } finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 179 */     for (int i = 0; i < this.childCollisionAlgorithms.size(); i++) {
/* 180 */       ((CollisionAlgorithm)this.childCollisionAlgorithms.getQuick(i)).getAllContactManifolds(manifoldArray);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc
/*     */   {
/* 187 */     private final ObjectPool<CompoundCollisionAlgorithm> pool = ObjectPool.get(CompoundCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 191 */       CompoundCollisionAlgorithm algo = (CompoundCollisionAlgorithm)this.pool.get();
/* 192 */       algo.init(ci, body0, body1, false);
/* 193 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 198 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SwappedCreateFunc extends CollisionAlgorithmCreateFunc {
/* 203 */     private final ObjectPool<CompoundCollisionAlgorithm> pool = ObjectPool.get(CompoundCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 207 */       CompoundCollisionAlgorithm algo = (CompoundCollisionAlgorithm)this.pool.get();
/* 208 */       algo.init(ci, body0, body1, true);
/* 209 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 214 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\CompoundCollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */