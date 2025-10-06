/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.ConcaveShape;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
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
/*     */ 
/*     */ public abstract class GImpactShapeInterface
/*     */   extends ConcaveShape
/*     */ {
/*  47 */   protected BoxCollision.AABB localAABB = new BoxCollision.AABB();
/*     */   protected boolean needs_update;
/*  49 */   protected final Vector3f localScaling = new Vector3f();
/*  50 */   GImpactBvh box_set = new GImpactBvh();
/*     */   
/*     */   public GImpactShapeInterface() {
/*  53 */     this.localAABB.invalidate();
/*  54 */     this.needs_update = true;
/*  55 */     this.localScaling.set(1.0F, 1.0F, 1.0F);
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
/*     */   public void updateBound() {
/*  68 */     if (!this.needs_update) {
/*     */       return;
/*     */     }
/*  71 */     calcLocalAABB();
/*  72 */     this.needs_update = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  81 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); BoxCollision.AABB transformedbox = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB(this.localAABB);
/*  82 */       transformedbox.appy_transform((Transform)SYNTHETIC_LOCAL_VARIABLE_1);
/*  83 */       SYNTHETIC_LOCAL_VARIABLE_2.set((Tuple3f)transformedbox.min);
/*  84 */       SYNTHETIC_LOCAL_VARIABLE_3.set((Tuple3f)transformedbox.max); return; }
/*  85 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void postUpdate() {
/*  91 */     this.needs_update = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoxCollision.AABB getLocalBox(BoxCollision.AABB out) {
/*  98 */     out.set(this.localAABB);
/*  99 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/* 104 */     return BroadphaseNativeType.GIMPACT_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 112 */     this.localScaling.set((Tuple3f)scaling);
/* 113 */     postUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 118 */     out.set((Tuple3f)this.localScaling);
/* 119 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMargin(float margin) {
/* 124 */     this.collisionMargin = margin;
/* 125 */     int i = getNumChildShapes();
/* 126 */     while (i-- != 0) {
/* 127 */       CollisionShape child = getChildShape(i);
/* 128 */       child.setMargin(margin);
/*     */     } 
/*     */     
/* 131 */     this.needs_update = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   abstract ShapeType getGImpactShapeType();
/*     */ 
/*     */   
/*     */   GImpactBvh getBoxSet() {
/* 140 */     return this.box_set;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasBoxSet() {
/* 147 */     if (this.box_set.getNodeCount() == 0) {
/* 148 */       return false;
/*     */     }
/* 150 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract PrimitiveManagerBase getPrimitiveManager();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract int getNumChildShapes();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean childrenHasTransform();
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean needsRetrieveTriangles();
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean needsRetrieveTetrahedrons();
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void getBulletTriangle(int paramInt, TriangleShapeEx paramTriangleShapeEx);
/*     */ 
/*     */ 
/*     */   
/*     */   abstract void getBulletTetrahedron(int paramInt, TetrahedronShapeEx paramTetrahedronShapeEx);
/*     */ 
/*     */ 
/*     */   
/*     */   public void lockChildShapes() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void unlockChildShapes() {}
/*     */ 
/*     */ 
/*     */   
/*     */   void getPrimitiveTriangle(int index, PrimitiveTriangle triangle) {
/* 195 */     getPrimitiveManager().get_primitive_triangle(index, triangle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void calcLocalAABB() {
/* 202 */     lockChildShapes();
/* 203 */     if (this.box_set.getNodeCount() == 0) {
/* 204 */       this.box_set.buildSet();
/*     */     } else {
/*     */       
/* 207 */       this.box_set.update();
/*     */     } 
/* 209 */     unlockChildShapes();
/*     */     
/* 211 */     this.box_set.getGlobalBox(this.localAABB);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getChildAabb(int child_index, Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/* 218 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); BoxCollision.AABB child_aabb = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 219 */       getPrimitiveManager().get_primitive_box(SYNTHETIC_LOCAL_VARIABLE_1, child_aabb);
/* 220 */       child_aabb.appy_transform((Transform)SYNTHETIC_LOCAL_VARIABLE_2);
/* 221 */       SYNTHETIC_LOCAL_VARIABLE_3.set((Tuple3f)child_aabb.min);
/* 222 */       SYNTHETIC_LOCAL_VARIABLE_4.set((Tuple3f)child_aabb.max); return; }
/* 223 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   }
/*     */   
/*     */   public abstract CollisionShape getChildShape(int paramInt);
/*     */   
/*     */   public abstract Transform getChildTransform(int paramInt);
/*     */   
/*     */   public abstract void setChildTransform(int paramInt, Transform paramTransform);
/*     */   
/*     */   public void rayTest(Vector3f rayFrom, Vector3f rayTo, CollisionWorld.RayResultCallback resultCallback) {}
/*     */   
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactShapeInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */