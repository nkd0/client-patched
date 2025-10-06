/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
/*     */ import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;
/*     */ import com.bulletphysics.collision.broadphase.DispatcherInfo;
/*     */ import com.bulletphysics.collision.dispatch.CollisionAlgorithmCreateFunc;
/*     */ import com.bulletphysics.collision.dispatch.CollisionDispatcher;
/*     */ import com.bulletphysics.collision.dispatch.CollisionObject;
/*     */ import com.bulletphysics.collision.dispatch.ManifoldResult;
/*     */ import com.bulletphysics.collision.narrowphase.PersistentManifold;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.CompoundShape;
/*     */ import com.bulletphysics.collision.shapes.ConcaveShape;
/*     */ import com.bulletphysics.collision.shapes.StaticPlaneShape;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.IntArrayList;
/*     */ import com.bulletphysics.util.ObjectArrayList;
/*     */ import com.bulletphysics.util.ObjectPool;
/*     */ import javax.vecmath.Vector3f;
/*     */ import javax.vecmath.Vector4f;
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
/*     */ public class GImpactCollisionAlgorithm
/*     */   extends CollisionAlgorithm
/*     */ {
/*     */   protected CollisionAlgorithm convex_algorithm;
/*     */   protected PersistentManifold manifoldPtr;
/*     */   protected ManifoldResult resultOut;
/*     */   protected DispatcherInfo dispatchInfo;
/*     */   protected int triface0;
/*     */   protected int part0;
/*     */   protected int triface1;
/*     */   protected int part1;
/*  75 */   private PairSet tmpPairset = new PairSet();
/*     */   
/*     */   public void init(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/*  78 */     init(ci);
/*  79 */     this.manifoldPtr = null;
/*  80 */     this.convex_algorithm = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  85 */     clearCache();
/*     */   }
/*     */ 
/*     */   
/*     */   public void processCollision(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/*  90 */     clearCache();
/*     */     
/*  92 */     this.resultOut = resultOut;
/*  93 */     this.dispatchInfo = dispatchInfo;
/*     */ 
/*     */ 
/*     */     
/*  97 */     if (body0.getCollisionShape().getShapeType() == BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE) {
/*     */       
/*  99 */       GImpactShapeInterface gimpactshape0 = (GImpactShapeInterface)body0.getCollisionShape();
/*     */       
/* 101 */       if (body1.getCollisionShape().getShapeType() == BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE)
/*     */       {
/* 103 */         GImpactShapeInterface gimpactshape1 = (GImpactShapeInterface)body1.getCollisionShape();
/*     */         
/* 105 */         gimpact_vs_gimpact(body0, body1, gimpactshape0, gimpactshape1);
/*     */       }
/*     */       else
/*     */       {
/* 109 */         gimpact_vs_shape(body0, body1, gimpactshape0, body1.getCollisionShape(), false);
/*     */       }
/*     */     
/*     */     }
/* 113 */     else if (body1.getCollisionShape().getShapeType() == BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE) {
/*     */       
/* 115 */       GImpactShapeInterface gimpactshape1 = (GImpactShapeInterface)body1.getCollisionShape();
/*     */       
/* 117 */       gimpact_vs_shape(body1, body0, gimpactshape1, body0.getCollisionShape(), true);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void gimpact_vs_gimpact(CollisionObject body0, CollisionObject body1, GImpactShapeInterface shape0, GImpactShapeInterface shape1) {
/* 122 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); if (SYNTHETIC_LOCAL_VARIABLE_3.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE) {
/* 123 */         GImpactMeshShape meshshape0 = (GImpactMeshShape)SYNTHETIC_LOCAL_VARIABLE_3;
/* 124 */         this.part0 = meshshape0.getMeshPartCount();
/*     */         
/* 126 */         while (this.part0-- != 0) {
/* 127 */           gimpact_vs_gimpact((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, meshshape0.getMeshPart(this.part0), (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 133 */       if (SYNTHETIC_LOCAL_VARIABLE_4.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE) {
/* 134 */         GImpactMeshShape meshshape1 = (GImpactMeshShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 135 */         this.part1 = meshshape1.getMeshPartCount();
/*     */         
/* 137 */         while (this.part1-- != 0) {
/* 138 */           gimpact_vs_gimpact((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, meshshape1.getMeshPart(this.part1));
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 144 */       Transform orgtrans0 = SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 145 */       Transform orgtrans1 = SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 147 */       PairSet pairset = this.tmpPairset;
/* 148 */       pairset.clear();
/*     */       
/* 150 */       gimpact_vs_gimpact_find_pairs(orgtrans0, orgtrans1, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_4, pairset);
/*     */       
/* 152 */       if (pairset.size() == 0) {
/*     */         return;
/*     */       }
/* 155 */       if (SYNTHETIC_LOCAL_VARIABLE_3.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE_PART && SYNTHETIC_LOCAL_VARIABLE_4.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE_PART) {
/*     */ 
/*     */         
/* 158 */         GImpactMeshShapePart shapepart0 = (GImpactMeshShapePart)SYNTHETIC_LOCAL_VARIABLE_3;
/* 159 */         GImpactMeshShapePart shapepart1 = (GImpactMeshShapePart)SYNTHETIC_LOCAL_VARIABLE_4;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 165 */         collide_sat_triangles((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, shapepart0, shapepart1, pairset, pairset.size());
/*     */ 
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */       
/* 173 */       SYNTHETIC_LOCAL_VARIABLE_3.lockChildShapes();
/* 174 */       SYNTHETIC_LOCAL_VARIABLE_4.lockChildShapes();
/*     */       
/* 176 */       GIM_ShapeRetriever retriever0 = new GIM_ShapeRetriever((GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3);
/* 177 */       GIM_ShapeRetriever retriever1 = new GIM_ShapeRetriever((GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */       
/* 179 */       boolean child_has_transform0 = SYNTHETIC_LOCAL_VARIABLE_3.childrenHasTransform();
/* 180 */       boolean child_has_transform1 = SYNTHETIC_LOCAL_VARIABLE_4.childrenHasTransform();
/*     */       
/* 182 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 184 */       int i = pairset.size();
/* 185 */       while (i-- != 0) {
/* 186 */         Pair pair = pairset.get(i);
/* 187 */         this.triface0 = pair.index1;
/* 188 */         this.triface1 = pair.index2;
/* 189 */         CollisionShape colshape0 = retriever0.getChildShape(this.triface0);
/* 190 */         CollisionShape colshape1 = retriever1.getChildShape(this.triface1);
/*     */         
/* 192 */         if (child_has_transform0) {
/* 193 */           tmpTrans.mul(orgtrans0, SYNTHETIC_LOCAL_VARIABLE_3.getChildTransform(this.triface0));
/* 194 */           SYNTHETIC_LOCAL_VARIABLE_1.setWorldTransform(tmpTrans);
/*     */         } 
/*     */         
/* 197 */         if (child_has_transform1) {
/* 198 */           tmpTrans.mul(orgtrans1, SYNTHETIC_LOCAL_VARIABLE_4.getChildTransform(this.triface1));
/* 199 */           SYNTHETIC_LOCAL_VARIABLE_2.setWorldTransform(tmpTrans);
/*     */         } 
/*     */ 
/*     */         
/* 203 */         convex_vs_convex_collision((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, colshape0, colshape1);
/*     */         
/* 205 */         if (child_has_transform0) {
/* 206 */           SYNTHETIC_LOCAL_VARIABLE_1.setWorldTransform(orgtrans0);
/*     */         }
/*     */         
/* 209 */         if (child_has_transform1) {
/* 210 */           SYNTHETIC_LOCAL_VARIABLE_2.setWorldTransform(orgtrans1);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 215 */       SYNTHETIC_LOCAL_VARIABLE_3.unlockChildShapes();
/* 216 */       SYNTHETIC_LOCAL_VARIABLE_4.unlockChildShapes(); return; }
/* 217 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   } public void gimpact_vs_shape(CollisionObject body0, CollisionObject body1, GImpactShapeInterface shape0, CollisionShape shape1, boolean swapped) {
/* 220 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); if (SYNTHETIC_LOCAL_VARIABLE_3.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE) {
/* 221 */         GImpactMeshShape meshshape0 = (GImpactMeshShape)SYNTHETIC_LOCAL_VARIABLE_3;
/* 222 */         this.part0 = meshshape0.getMeshPartCount();
/*     */         
/* 224 */         while (this.part0-- != 0) {
/* 225 */           gimpact_vs_shape((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, meshshape0.getMeshPart(this.part0), (CollisionShape)SYNTHETIC_LOCAL_VARIABLE_4, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 235 */       if (SYNTHETIC_LOCAL_VARIABLE_3.getGImpactShapeType() == ShapeType.TRIMESH_SHAPE_PART && SYNTHETIC_LOCAL_VARIABLE_4.getShapeType() == BroadphaseNativeType.STATIC_PLANE_PROXYTYPE) {
/*     */         
/* 237 */         GImpactMeshShapePart shapepart = (GImpactMeshShapePart)SYNTHETIC_LOCAL_VARIABLE_3;
/* 238 */         StaticPlaneShape planeshape = (StaticPlaneShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 239 */         gimpacttrimeshpart_vs_plane_collision((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, shapepart, planeshape, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 244 */       if (SYNTHETIC_LOCAL_VARIABLE_4.isCompound()) {
/* 245 */         CompoundShape compoundshape = (CompoundShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 246 */         gimpact_vs_compoundshape((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, compoundshape, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */         return;
/*     */       } 
/* 249 */       if (SYNTHETIC_LOCAL_VARIABLE_4.isConcave()) {
/* 250 */         ConcaveShape concaveshape = (ConcaveShape)SYNTHETIC_LOCAL_VARIABLE_4;
/* 251 */         gimpact_vs_concave((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, concaveshape, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */         
/*     */         return;
/*     */       } 
/* 255 */       Transform orgtrans0 = SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 256 */       Transform orgtrans1 = SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 258 */       IntArrayList collided_results = new IntArrayList();
/*     */       
/* 260 */       gimpact_vs_shape_find_pairs(orgtrans0, orgtrans1, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, (CollisionShape)SYNTHETIC_LOCAL_VARIABLE_4, collided_results);
/*     */       
/* 262 */       if (collided_results.size() == 0) {
/*     */         return;
/*     */       }
/* 265 */       SYNTHETIC_LOCAL_VARIABLE_3.lockChildShapes();
/*     */       
/* 267 */       GIM_ShapeRetriever retriever0 = new GIM_ShapeRetriever((GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 269 */       boolean child_has_transform0 = SYNTHETIC_LOCAL_VARIABLE_3.childrenHasTransform();
/*     */       
/* 271 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 273 */       int i = collided_results.size();
/*     */       
/* 275 */       while (i-- != 0) {
/* 276 */         int child_index = collided_results.get(i);
/* 277 */         if (SYNTHETIC_LOCAL_VARIABLE_5 != null) {
/* 278 */           this.triface1 = child_index;
/*     */         } else {
/*     */           
/* 281 */           this.triface0 = child_index;
/*     */         } 
/* 283 */         CollisionShape colshape0 = retriever0.getChildShape(child_index);
/*     */         
/* 285 */         if (child_has_transform0) {
/* 286 */           tmpTrans.mul(orgtrans0, SYNTHETIC_LOCAL_VARIABLE_3.getChildTransform(child_index));
/* 287 */           SYNTHETIC_LOCAL_VARIABLE_1.setWorldTransform(tmpTrans);
/*     */         } 
/*     */ 
/*     */         
/* 291 */         if (SYNTHETIC_LOCAL_VARIABLE_5 != null) {
/* 292 */           shape_vs_shape_collision((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionShape)SYNTHETIC_LOCAL_VARIABLE_4, colshape0);
/*     */         } else {
/*     */           
/* 295 */           shape_vs_shape_collision((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, colshape0, (CollisionShape)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */         } 
/*     */ 
/*     */         
/* 299 */         if (child_has_transform0) {
/* 300 */           SYNTHETIC_LOCAL_VARIABLE_1.setWorldTransform(orgtrans0);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 305 */       SYNTHETIC_LOCAL_VARIABLE_3.unlockChildShapes(); return; }
/* 306 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   } public void gimpact_vs_compoundshape(CollisionObject body0, CollisionObject body1, GImpactShapeInterface shape0, CompoundShape shape1, boolean swapped) {
/* 309 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); Transform orgtrans1 = SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 310 */       Transform childtrans1 = stack.get$com$bulletphysics$linearmath$Transform();
/* 311 */       Transform tmpTrans = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 313 */       int i = SYNTHETIC_LOCAL_VARIABLE_4.getNumChildShapes();
/* 314 */       while (i-- != 0) {
/* 315 */         CollisionShape colshape1 = SYNTHETIC_LOCAL_VARIABLE_4.getChildShape(i);
/* 316 */         childtrans1.mul(orgtrans1, SYNTHETIC_LOCAL_VARIABLE_4.getChildTransform(i, tmpTrans));
/*     */         
/* 318 */         SYNTHETIC_LOCAL_VARIABLE_2.setWorldTransform(childtrans1);
/*     */ 
/*     */         
/* 321 */         gimpact_vs_shape((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3, colshape1, SYNTHETIC_LOCAL_VARIABLE_5);
/*     */ 
/*     */ 
/*     */         
/* 325 */         SYNTHETIC_LOCAL_VARIABLE_2.setWorldTransform(orgtrans1);
/*     */       }  return; }
/* 327 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); }
/*     */   
/*     */   }
/*     */   public void gimpact_vs_concave(CollisionObject body0, CollisionObject body1, GImpactShapeInterface shape0, ConcaveShape shape1, boolean swapped) {
/* 331 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); GImpactTriangleCallback tricallback = new GImpactTriangleCallback();
/* 332 */       tricallback.algorithm = this;
/* 333 */       tricallback.body0 = (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1;
/* 334 */       tricallback.body1 = (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2;
/* 335 */       tricallback.gimpactshape0 = (GImpactShapeInterface)SYNTHETIC_LOCAL_VARIABLE_3;
/* 336 */       tricallback.swapped = SYNTHETIC_LOCAL_VARIABLE_5;
/* 337 */       tricallback.margin = SYNTHETIC_LOCAL_VARIABLE_4.getMargin();
/*     */ 
/*     */       
/* 340 */       Transform gimpactInConcaveSpace = stack.get$com$bulletphysics$linearmath$Transform();
/*     */       
/* 342 */       SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(gimpactInConcaveSpace);
/* 343 */       gimpactInConcaveSpace.inverse();
/* 344 */       gimpactInConcaveSpace.mul(SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform()));
/*     */       
/* 346 */       Vector3f minAABB = stack.get$javax$vecmath$Vector3f(), maxAABB = stack.get$javax$vecmath$Vector3f();
/* 347 */       SYNTHETIC_LOCAL_VARIABLE_3.getAabb(gimpactInConcaveSpace, minAABB, maxAABB);
/*     */       
/* 349 */       SYNTHETIC_LOCAL_VARIABLE_4.processAllTriangles(tricallback, minAABB, maxAABB); return; }
/* 350 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected PersistentManifold newContactManifold(CollisionObject body0, CollisionObject body1) {
/* 356 */     this.manifoldPtr = this.dispatcher.getNewManifold(body0, body1);
/* 357 */     return this.manifoldPtr;
/*     */   }
/*     */   
/*     */   protected void destroyConvexAlgorithm() {
/* 361 */     if (this.convex_algorithm != null) {
/*     */       
/* 363 */       this.dispatcher.freeCollisionAlgorithm(this.convex_algorithm);
/* 364 */       this.convex_algorithm = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void destroyContactManifolds() {
/* 369 */     if (this.manifoldPtr == null)
/* 370 */       return;  this.dispatcher.releaseManifold(this.manifoldPtr);
/* 371 */     this.manifoldPtr = null;
/*     */   }
/*     */   
/*     */   protected void clearCache() {
/* 375 */     destroyContactManifolds();
/* 376 */     destroyConvexAlgorithm();
/*     */     
/* 378 */     this.triface0 = -1;
/* 379 */     this.part0 = -1;
/* 380 */     this.triface1 = -1;
/* 381 */     this.part1 = -1;
/*     */   }
/*     */   
/*     */   protected PersistentManifold getLastManifold() {
/* 385 */     return this.manifoldPtr;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void checkManifold(CollisionObject body0, CollisionObject body1) {
/* 392 */     if (getLastManifold() == null) {
/* 393 */       newContactManifold(body0, body1);
/*     */     }
/*     */     
/* 396 */     this.resultOut.setPersistentManifold(getLastManifold());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected CollisionAlgorithm newAlgorithm(CollisionObject body0, CollisionObject body1) {
/* 403 */     checkManifold(body0, body1);
/*     */     
/* 405 */     CollisionAlgorithm convex_algorithm = this.dispatcher.findAlgorithm(body0, body1, getLastManifold());
/* 406 */     return convex_algorithm;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void checkConvexAlgorithm(CollisionObject body0, CollisionObject body1) {
/* 413 */     if (this.convex_algorithm != null)
/* 414 */       return;  this.convex_algorithm = newAlgorithm(body0, body1);
/*     */   }
/*     */   
/*     */   protected void addContactPoint(CollisionObject body0, CollisionObject body1, Vector3f point, Vector3f normal, float distance) {
/* 418 */     this.resultOut.setShapeIdentifiers(this.part0, this.triface0, this.part1, this.triface1);
/* 419 */     checkManifold(body0, body1);
/* 420 */     this.resultOut.addContactPoint(normal, point, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void collide_sat_triangles(CollisionObject body0, CollisionObject body1, GImpactMeshShapePart shape0, GImpactMeshShapePart shape1, PairSet pairs, int pair_count) {
/* 429 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$com$bulletphysics$extras$gimpact$PrimitiveTriangle(); stack.push$javax$vecmath$Vector3f(); stack.push$com$bulletphysics$extras$gimpact$TriangleContact(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 431 */       Transform orgtrans0 = SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 432 */       Transform orgtrans1 = SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 434 */       PrimitiveTriangle ptri0 = stack.get$com$bulletphysics$extras$gimpact$PrimitiveTriangle();
/* 435 */       PrimitiveTriangle ptri1 = stack.get$com$bulletphysics$extras$gimpact$PrimitiveTriangle();
/* 436 */       TriangleContact contact_data = stack.get$com$bulletphysics$extras$gimpact$TriangleContact();
/*     */       
/* 438 */       SYNTHETIC_LOCAL_VARIABLE_3.lockChildShapes();
/* 439 */       SYNTHETIC_LOCAL_VARIABLE_4.lockChildShapes();
/*     */       
/* 441 */       int pair_pointer = 0;
/*     */       
/* 443 */       SYNTHETIC_LOCAL_VARIABLE_6--; while (SYNTHETIC_LOCAL_VARIABLE_6 != null) {
/*     */ 
/*     */ 
/*     */         
/* 447 */         Pair pair = SYNTHETIC_LOCAL_VARIABLE_5.get(pair_pointer++);
/* 448 */         this.triface0 = pair.index1;
/* 449 */         this.triface1 = pair.index2;
/*     */         
/* 451 */         SYNTHETIC_LOCAL_VARIABLE_3.getPrimitiveTriangle(this.triface0, ptri0);
/* 452 */         SYNTHETIC_LOCAL_VARIABLE_4.getPrimitiveTriangle(this.triface1, ptri1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 458 */         ptri0.applyTransform(orgtrans0);
/* 459 */         ptri1.applyTransform(orgtrans1);
/*     */ 
/*     */         
/* 462 */         ptri0.buildTriPlane();
/* 463 */         ptri1.buildTriPlane();
/*     */ 
/*     */         
/* 466 */         if (ptri0.overlap_test_conservative(ptri1) && 
/* 467 */           ptri0.find_triangle_collision_clip_method(ptri1, contact_data)) {
/*     */           
/* 469 */           int j = contact_data.point_count;
/* 470 */           while (j-- != 0) {
/* 471 */             tmp.x = contact_data.separating_normal.x;
/* 472 */             tmp.y = contact_data.separating_normal.y;
/* 473 */             tmp.z = contact_data.separating_normal.z;
/*     */             
/* 475 */             addContactPoint((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, contact_data.points[j], tmp, -contact_data.penetration_depth);
/*     */           } 
/*     */         } 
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
/* 488 */       SYNTHETIC_LOCAL_VARIABLE_3.unlockChildShapes();
/* 489 */       SYNTHETIC_LOCAL_VARIABLE_4.unlockChildShapes(); return; }
/* 490 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$com$bulletphysics$extras$gimpact$PrimitiveTriangle(); stack.pop$javax$vecmath$Vector3f(); stack.pop$com$bulletphysics$extras$gimpact$TriangleContact(); }
/*     */   
/*     */   } protected void shape_vs_shape_collision(CollisionObject body0, CollisionObject body1, CollisionShape shape0, CollisionShape shape1) {
/* 493 */     CollisionShape tmpShape0 = body0.getCollisionShape();
/* 494 */     CollisionShape tmpShape1 = body1.getCollisionShape();
/*     */     
/* 496 */     body0.internalSetTemporaryCollisionShape(shape0);
/* 497 */     body1.internalSetTemporaryCollisionShape(shape1);
/*     */ 
/*     */     
/* 500 */     CollisionAlgorithm algor = newAlgorithm(body0, body1);
/*     */ 
/*     */     
/* 503 */     this.resultOut.setShapeIdentifiers(this.part0, this.triface0, this.part1, this.triface1);
/*     */     
/* 505 */     algor.processCollision(body0, body1, this.dispatchInfo, this.resultOut);
/*     */ 
/*     */     
/* 508 */     this.dispatcher.freeCollisionAlgorithm(algor);
/*     */ 
/*     */     
/* 511 */     body0.internalSetTemporaryCollisionShape(tmpShape0);
/* 512 */     body1.internalSetTemporaryCollisionShape(tmpShape1);
/*     */   }
/*     */   
/*     */   protected void convex_vs_convex_collision(CollisionObject body0, CollisionObject body1, CollisionShape shape0, CollisionShape shape1) {
/* 516 */     CollisionShape tmpShape0 = body0.getCollisionShape();
/* 517 */     CollisionShape tmpShape1 = body1.getCollisionShape();
/*     */     
/* 519 */     body0.internalSetTemporaryCollisionShape(shape0);
/* 520 */     body1.internalSetTemporaryCollisionShape(shape1);
/*     */     
/* 522 */     this.resultOut.setShapeIdentifiers(this.part0, this.triface0, this.part1, this.triface1);
/*     */     
/* 524 */     checkConvexAlgorithm(body0, body1);
/* 525 */     this.convex_algorithm.processCollision(body0, body1, this.dispatchInfo, this.resultOut);
/*     */     
/* 527 */     body0.internalSetTemporaryCollisionShape(tmpShape0);
/* 528 */     body1.internalSetTemporaryCollisionShape(tmpShape1);
/*     */   }
/*     */   
/*     */   void gimpact_vs_gimpact_find_pairs(Transform trans0, Transform trans1, GImpactShapeInterface shape0, GImpactShapeInterface shape1, PairSet pairset) {
/* 532 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); if (SYNTHETIC_LOCAL_VARIABLE_3.hasBoxSet() && SYNTHETIC_LOCAL_VARIABLE_4.hasBoxSet()) {
/* 533 */         GImpactBvh.find_collision(SYNTHETIC_LOCAL_VARIABLE_3.getBoxSet(), (Transform)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_4.getBoxSet(), (Transform)SYNTHETIC_LOCAL_VARIABLE_2, (PairSet)SYNTHETIC_LOCAL_VARIABLE_5);
/*     */       } else {
/*     */         
/* 536 */         BoxCollision.AABB boxshape0 = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 537 */         BoxCollision.AABB boxshape1 = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 538 */         int i = SYNTHETIC_LOCAL_VARIABLE_3.getNumChildShapes();
/*     */         
/* 540 */         while (i-- != 0) {
/* 541 */           SYNTHETIC_LOCAL_VARIABLE_3.getChildAabb(i, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, boxshape0.min, boxshape0.max);
/*     */           
/* 543 */           int j = SYNTHETIC_LOCAL_VARIABLE_4.getNumChildShapes();
/* 544 */           while (j-- != 0) {
/* 545 */             SYNTHETIC_LOCAL_VARIABLE_4.getChildAabb(i, (Transform)SYNTHETIC_LOCAL_VARIABLE_2, boxshape1.min, boxshape1.max);
/*     */             
/* 547 */             if (boxshape1.has_collision(boxshape0))
/* 548 */               SYNTHETIC_LOCAL_VARIABLE_5.push_pair(i, j); 
/*     */           } 
/*     */         } 
/*     */       }  return; }
/*     */     finally
/* 553 */     { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   } protected void gimpact_vs_shape_find_pairs(Transform trans0, Transform trans1, GImpactShapeInterface shape0, CollisionShape shape1, IntArrayList collided_primitives) {
/* 556 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); BoxCollision.AABB boxshape = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/*     */       
/* 558 */       if (SYNTHETIC_LOCAL_VARIABLE_3.hasBoxSet()) {
/* 559 */         Transform trans1to0 = stack.get$com$bulletphysics$linearmath$Transform();
/* 560 */         trans1to0.inverse((Transform)SYNTHETIC_LOCAL_VARIABLE_1);
/* 561 */         trans1to0.mul((Transform)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */         
/* 563 */         SYNTHETIC_LOCAL_VARIABLE_4.getAabb(trans1to0, boxshape.min, boxshape.max);
/*     */         
/* 565 */         SYNTHETIC_LOCAL_VARIABLE_3.getBoxSet().boxQuery(boxshape, (IntArrayList)SYNTHETIC_LOCAL_VARIABLE_5);
/*     */       } else {
/*     */         
/* 568 */         SYNTHETIC_LOCAL_VARIABLE_4.getAabb((Transform)SYNTHETIC_LOCAL_VARIABLE_2, boxshape.min, boxshape.max);
/*     */         
/* 570 */         BoxCollision.AABB boxshape0 = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 571 */         int i = SYNTHETIC_LOCAL_VARIABLE_3.getNumChildShapes();
/*     */         
/* 573 */         while (i-- != 0) {
/* 574 */           SYNTHETIC_LOCAL_VARIABLE_3.getChildAabb(i, (Transform)SYNTHETIC_LOCAL_VARIABLE_1, boxshape0.min, boxshape0.max);
/*     */           
/* 576 */           if (boxshape.has_collision(boxshape0))
/* 577 */             SYNTHETIC_LOCAL_VARIABLE_5.add(i); 
/*     */         } 
/*     */       }  return; }
/*     */     finally
/* 581 */     { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   } protected void gimpacttrimeshpart_vs_plane_collision(CollisionObject body0, CollisionObject body1, GImpactMeshShapePart shape0, StaticPlaneShape shape1, boolean swapped) {
/* 584 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Vector4f(); Transform orgtrans0 = SYNTHETIC_LOCAL_VARIABLE_1.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/* 585 */       Transform orgtrans1 = SYNTHETIC_LOCAL_VARIABLE_2.getWorldTransform(stack.get$com$bulletphysics$linearmath$Transform());
/*     */       
/* 587 */       Object object = SYNTHETIC_LOCAL_VARIABLE_4;
/* 588 */       Vector4f plane = stack.get$javax$vecmath$Vector4f();
/* 589 */       PlaneShape.get_plane_equation_transformed((StaticPlaneShape)object, orgtrans1, plane);
/*     */ 
/*     */ 
/*     */       
/* 593 */       BoxCollision.AABB tribox = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 594 */       SYNTHETIC_LOCAL_VARIABLE_3.getAabb(orgtrans0, tribox.min, tribox.max);
/* 595 */       tribox.increment_margin(object.getMargin());
/*     */       
/* 597 */       if (tribox.plane_classify(plane) != PlaneIntersectionType.COLLIDE_PLANE) {
/*     */         return;
/*     */       }
/* 600 */       SYNTHETIC_LOCAL_VARIABLE_3.lockChildShapes();
/*     */       
/* 602 */       float margin = SYNTHETIC_LOCAL_VARIABLE_3.getMargin() + object.getMargin();
/*     */       
/* 604 */       Vector3f vertex = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 606 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 608 */       int vi = SYNTHETIC_LOCAL_VARIABLE_3.getVertexCount();
/* 609 */       while (vi-- != 0) {
/* 610 */         SYNTHETIC_LOCAL_VARIABLE_3.getVertex(vi, vertex);
/* 611 */         orgtrans0.transform(vertex);
/*     */         
/* 613 */         float distance = VectorUtil.dot3(vertex, plane) - plane.w - margin;
/*     */         
/* 615 */         if (distance < 0.0F) {
/*     */           
/* 617 */           if (SYNTHETIC_LOCAL_VARIABLE_5 != null) {
/* 618 */             tmp.set(-plane.x, -plane.y, -plane.z);
/* 619 */             addContactPoint((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, vertex, tmp, distance);
/*     */             continue;
/*     */           } 
/* 622 */           tmp.set(plane.x, plane.y, plane.z);
/* 623 */           addContactPoint((CollisionObject)SYNTHETIC_LOCAL_VARIABLE_1, (CollisionObject)SYNTHETIC_LOCAL_VARIABLE_2, vertex, tmp, distance);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 628 */       SYNTHETIC_LOCAL_VARIABLE_3.unlockChildShapes(); return; }
/* 629 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Vector4f(); }
/*     */   
/*     */   }
/*     */   public void setFace0(int value) {
/* 633 */     this.triface0 = value;
/*     */   }
/*     */   
/*     */   public int getFace0() {
/* 637 */     return this.triface0;
/*     */   }
/*     */   
/*     */   public void setFace1(int value) {
/* 641 */     this.triface1 = value;
/*     */   }
/*     */   
/*     */   public int getFace1() {
/* 645 */     return this.triface1;
/*     */   }
/*     */   
/*     */   public void setPart0(int value) {
/* 649 */     this.part0 = value;
/*     */   }
/*     */   
/*     */   public int getPart0() {
/* 653 */     return this.part0;
/*     */   }
/*     */   
/*     */   public void setPart1(int value) {
/* 657 */     this.part1 = value;
/*     */   }
/*     */   
/*     */   public int getPart1() {
/* 661 */     return this.part1;
/*     */   }
/*     */ 
/*     */   
/*     */   public float calculateTimeOfImpact(CollisionObject body0, CollisionObject body1, DispatcherInfo dispatchInfo, ManifoldResult resultOut) {
/* 666 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAllContactManifolds(ObjectArrayList<PersistentManifold> manifoldArray) {
/* 671 */     if (this.manifoldPtr != null) {
/* 672 */       manifoldArray.add(this.manifoldPtr);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void registerAlgorithm(CollisionDispatcher dispatcher) {
/* 682 */     CreateFunc createFunc = new CreateFunc();
/*     */     int i;
/* 684 */     for (i = 0; i < BroadphaseNativeType.MAX_BROADPHASE_COLLISION_TYPES.ordinal(); i++) {
/* 685 */       dispatcher.registerCollisionCreateFunc(BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE.ordinal(), i, createFunc);
/*     */     }
/*     */     
/* 688 */     for (i = 0; i < BroadphaseNativeType.MAX_BROADPHASE_COLLISION_TYPES.ordinal(); i++)
/* 689 */       dispatcher.registerCollisionCreateFunc(i, BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE.ordinal(), createFunc); 
/*     */   }
/*     */   
/*     */   public static class CreateFunc
/*     */     extends CollisionAlgorithmCreateFunc {
/* 694 */     private final ObjectPool<GImpactCollisionAlgorithm> pool = ObjectPool.get(GImpactCollisionAlgorithm.class);
/*     */ 
/*     */     
/*     */     public CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo ci, CollisionObject body0, CollisionObject body1) {
/* 698 */       GImpactCollisionAlgorithm algo = (GImpactCollisionAlgorithm)this.pool.get();
/* 699 */       algo.init(ci, body0, body1);
/* 700 */       return algo;
/*     */     }
/*     */ 
/*     */     
/*     */     public void releaseCollisionAlgorithm(CollisionAlgorithm algo) {
/* 705 */       this.pool.release(algo);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactCollisionAlgorithm.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */