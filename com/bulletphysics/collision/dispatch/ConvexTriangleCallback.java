/*     */ package com.bulletphysics.collision.dispatch;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.Dispatcher;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.collision.shapes.TriangleShape;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ class ConvexTriangleCallback
/*     */   extends TriangleCallback
/*     */ {
/*     */   private CollisionObject convexBody;
/*     */   private CollisionObject triBody;
/*  51 */   private final Vector3f aabbMin = new Vector3f();
/*  52 */   private final Vector3f aabbMax = new Vector3f();
/*     */ 
/*     */   
/*     */   private ManifoldResult resultOut;
/*     */ 
/*     */   
/*     */   private Dispatcher dispatcher;
/*     */ 
/*     */   
/*     */   private DispatcherInfo dispatchInfoPtr;
/*     */ 
/*     */   
/*     */   private float collisionMarginTriangle;
/*     */ 
/*     */   
/*     */   public int triangleCount;
/*     */ 
/*     */   
/*     */   public PersistentManifold manifoldPtr;
/*     */ 
/*     */   
/*     */   private CollisionAlgorithmConstructionInfo ci;
/*     */   
/*     */   private TriangleShape tm;
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  79 */     clearCache();
/*  80 */     this.dispatcher.releaseManifold(this.manifoldPtr);
/*     */   }
/*     */   
/*     */   public void setTimeStepAndCounters(float collisionMarginTriangle, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  84 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); this.dispatchInfoPtr = (DispatcherInfo)SYNTHETIC_LOCAL_VARIABLE_2;
/*  85 */       this.collisionMarginTriangle = SYNTHETIC_LOCAL_VARIABLE_1;
/*  86 */       this.resultOut = (ManifoldResult)SYNTHETIC_LOCAL_VARIABLE_3;
/*     */ 
/*     */       
/*  89 */       Transform convexInTriangleSpace = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/*  91 */       this.triBody.getWorldTransform(convexInTriangleSpace);
/*  92 */       convexInTriangleSpace.inverse();
/*  93 */       convexInTriangleSpace.mul(this.convexBody.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform()));
/*     */       
/*  95 */       CollisionShape convexShape = this.convexBody.getCollisionShape();
/*     */       
/*  97 */       convexShape.getAabb(convexInTriangleSpace, this.aabbMin, this.aabbMax);
/*  98 */       Object object = SYNTHETIC_LOCAL_VARIABLE_1;
/*  99 */       Vector3f extra = stack.get$javax$vecmath$Vector3f();
/* 100 */       extra.set(object, object, object);
/*     */       
/* 102 */       this.aabbMax.add((Tuple3f)extra);
/* 103 */       this.aabbMin.sub((Tuple3f)extra); return; }
/* 104 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */      } public ConvexTriangleCallback(Dispatcher dispatcher, CollisionObject body0, CollisionObject body1, boolean isSwapped) {
/* 106 */     this.ci = new CollisionAlgorithmConstructionInfo();
/* 107 */     this.tm = new TriangleShape();
/*     */     this.dispatcher = dispatcher;
/*     */     this.dispatchInfoPtr = null;
/*     */     this.convexBody = isSwapped ? body1 : body0;
/*     */     this.triBody = isSwapped ? body0 : body1;
/*     */     this.manifoldPtr = dispatcher.getNewManifold(this.convexBody, this.triBody);
/*     */     clearCache();
/*     */   } public void processTriangle(Vector3f[] triangle, int partId, int triangleIndex) {
/* 115 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); this.ci.dispatcher1 = this.dispatcher;
/*     */       
/* 117 */       CollisionObject ob = this.triBody;
/*     */ 
/*     */       
/* 120 */       if (this.dispatchInfoPtr != null && this.dispatchInfoPtr.debugDraw != null && this.dispatchInfoPtr.debugDraw.getDebugMode() > 0) {
/* 121 */         Vector3f color = stack.get$javax$vecmath$Vector3f();
/* 122 */         color.set(255.0F, 255.0F, 0.0F);
/* 123 */         Transform tr = ob.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */         
/* 125 */         Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 126 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 128 */         tmp1.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[0]); tr.transform(tmp1);
/* 129 */         tmp2.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[1]); tr.transform(tmp2);
/* 130 */         this.dispatchInfoPtr.debugDraw.drawLine(tmp1, tmp2, color);
/*     */         
/* 132 */         tmp1.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[1]); tr.transform(tmp1);
/* 133 */         tmp2.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[2]); tr.transform(tmp2);
/* 134 */         this.dispatchInfoPtr.debugDraw.drawLine(tmp1, tmp2, color);
/*     */         
/* 136 */         tmp1.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[2]); tr.transform(tmp1);
/* 137 */         tmp2.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1[0]); tr.transform(tmp2);
/* 138 */         this.dispatchInfoPtr.debugDraw.drawLine(tmp1, tmp2, color);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 149 */       if (this.convexBody.getCollisionShape().isConvex()) {
/* 150 */         this.tm.init((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1[0], (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1[1], (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1[2]);
/* 151 */         this.tm.setMargin(this.collisionMarginTriangle);
/*     */         
/* 153 */         CollisionShape tmpShape = ob.getCollisionShape();
/* 154 */         ob.internalSetTemporaryCollisionShape((CollisionShape)this.tm);
/*     */         
/* 156 */         CollisionAlgorithm colAlgo = this.ci.dispatcher1.findAlgorithm(this.convexBody, this.triBody, this.manifoldPtr);
/*     */ 
/*     */ 
/*     */         
/* 160 */         this.resultOut.setShapeIdentifiers(-1, -1, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3);
/*     */ 
/*     */         
/* 163 */         colAlgo.processCollision(this.convexBody, this.triBody, this.dispatchInfoPtr, this.resultOut);
/*     */         
/* 165 */         this.ci.dispatcher1.freeCollisionAlgorithm(colAlgo);
/* 166 */         ob.internalSetTemporaryCollisionShape(tmpShape);
/*     */       }  return; }
/* 168 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void clearCache() {
/* 171 */     this.dispatcher.clearManifold(this.manifoldPtr);
/*     */   }
/*     */   
/*     */   public Vector3f getAabbMin(Vector3f out) {
/* 175 */     out.set((Tuple3f)this.aabbMin);
/* 176 */     return out;
/*     */   }
/*     */   
/*     */   public Vector3f getAabbMax(Vector3f out) {
/* 180 */     out.set((Tuple3f)this.aabbMax);
/* 181 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\ConvexTriangleCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */