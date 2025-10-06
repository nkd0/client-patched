/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.dispatch.CollisionWorld;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.StridingMeshInterface;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.util.ObjectArrayList;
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
/*     */ public class GImpactMeshShape
/*     */   extends GImpactShapeInterface
/*     */ {
/*  46 */   protected ObjectArrayList<GImpactMeshShapePart> mesh_parts = new ObjectArrayList();
/*     */   
/*     */   public GImpactMeshShape(StridingMeshInterface meshInterface) {
/*  49 */     buildMeshParts(meshInterface);
/*     */   }
/*     */   
/*     */   public int getMeshPartCount() {
/*  53 */     return this.mesh_parts.size();
/*     */   }
/*     */   
/*     */   public GImpactMeshShapePart getMeshPart(int index) {
/*  57 */     return (GImpactMeshShapePart)this.mesh_parts.getQuick(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/*  62 */     this.localScaling.set((Tuple3f)scaling);
/*     */     
/*  64 */     int i = this.mesh_parts.size();
/*  65 */     while (i-- != 0) {
/*  66 */       GImpactMeshShapePart part = (GImpactMeshShapePart)this.mesh_parts.getQuick(i);
/*  67 */       part.setLocalScaling(scaling);
/*     */     } 
/*     */     
/*  70 */     this.needs_update = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMargin(float margin) {
/*  75 */     this.collisionMargin = margin;
/*     */     
/*  77 */     int i = this.mesh_parts.size();
/*  78 */     while (i-- != 0) {
/*  79 */       GImpactMeshShapePart part = (GImpactMeshShapePart)this.mesh_parts.getQuick(i);
/*  80 */       part.setMargin(margin);
/*     */     } 
/*     */     
/*  83 */     this.needs_update = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void postUpdate() {
/*  88 */     int i = this.mesh_parts.size();
/*  89 */     while (i-- != 0) {
/*  90 */       GImpactMeshShapePart part = (GImpactMeshShapePart)this.mesh_parts.getQuick(i);
/*  91 */       part.postUpdate();
/*     */     } 
/*     */     
/*  94 */     this.needs_update = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 100 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); SYNTHETIC_LOCAL_VARIABLE_2.set(0.0F, 0.0F, 0.0F);
/*     */       
/* 102 */       int i = getMeshPartCount();
/* 103 */       float partmass = SYNTHETIC_LOCAL_VARIABLE_1 / i;
/*     */       
/* 105 */       Vector3f partinertia = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 107 */       while (i-- != 0) {
/* 108 */         getMeshPart(i).calculateLocalInertia(partmass, partinertia);
/* 109 */         SYNTHETIC_LOCAL_VARIABLE_2.add((Tuple3f)partinertia);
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return; }
/*     */     finally
/* 126 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   PrimitiveManagerBase getPrimitiveManager() {
/*     */     assert false;
/* 131 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumChildShapes() {
/*     */     assert false;
/* 137 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean childrenHasTransform() {
/*     */     assert false;
/* 143 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsRetrieveTriangles() {
/*     */     assert false;
/* 149 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsRetrieveTetrahedrons() {
/*     */     assert false;
/* 155 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getBulletTriangle(int prim_index, TriangleShapeEx triangle) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   void getBulletTetrahedron(int prim_index, TetrahedronShapeEx tetrahedron) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void lockChildShapes() {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unlockChildShapes() {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getChildAabb(int child_index, Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   public CollisionShape getChildShape(int index) {
/*     */     assert false;
/* 186 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Transform getChildTransform(int index) {
/*     */     assert false;
/* 192 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChildTransform(int index, Transform transform) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   ShapeType getGImpactShapeType() {
/* 202 */     return ShapeType.TRIMESH_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 207 */     return "GImpactMesh";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rayTest(Vector3f rayFrom, Vector3f rayTo, CollisionWorld.RayResultCallback resultCallback) {}
/*     */ 
/*     */   
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/* 216 */     int i = this.mesh_parts.size();
/* 217 */     while (i-- != 0) {
/* 218 */       ((GImpactMeshShapePart)this.mesh_parts.getQuick(i)).processAllTriangles(callback, aabbMin, aabbMax);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void buildMeshParts(StridingMeshInterface meshInterface) {
/* 223 */     for (int i = 0; i < meshInterface.getNumSubParts(); i++) {
/* 224 */       GImpactMeshShapePart newpart = new GImpactMeshShapePart(meshInterface, i);
/* 225 */       this.mesh_parts.add(newpart);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void calcLocalAABB() {
/* 231 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); BoxCollision.AABB tmpAABB = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/*     */       
/* 233 */       this.localAABB.invalidate();
/* 234 */       int i = this.mesh_parts.size();
/* 235 */       while (i-- != 0) {
/* 236 */         ((GImpactMeshShapePart)this.mesh_parts.getQuick(i)).updateBound();
/* 237 */         this.localAABB.merge(((GImpactMeshShapePart)this.mesh_parts.getQuick(i)).getLocalBox(tmpAABB));
/*     */       }  return; }
/* 239 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactMeshShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */