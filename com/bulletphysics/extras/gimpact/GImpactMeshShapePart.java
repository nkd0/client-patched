/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.CollisionShape;
/*     */ import com.bulletphysics.collision.shapes.StridingMeshInterface;
/*     */ import com.bulletphysics.collision.shapes.TriangleCallback;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.util.IntArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GImpactMeshShapePart
/*     */   extends GImpactShapeInterface
/*     */ {
/*  53 */   TrimeshPrimitiveManager primitive_manager = new TrimeshPrimitiveManager();
/*     */   
/*  55 */   private final IntArrayList collided = new IntArrayList();
/*     */   
/*     */   public GImpactMeshShapePart() {
/*  58 */     this.box_set.setPrimitiveManager(this.primitive_manager);
/*     */   }
/*     */   
/*     */   public GImpactMeshShapePart(StridingMeshInterface meshInterface, int part) {
/*  62 */     this.primitive_manager.meshInterface = meshInterface;
/*  63 */     this.primitive_manager.part = part;
/*  64 */     this.box_set.setPrimitiveManager(this.primitive_manager);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean childrenHasTransform() {
/*  69 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void lockChildShapes() {
/*  74 */     TrimeshPrimitiveManager dummymanager = (TrimeshPrimitiveManager)this.box_set.getPrimitiveManager();
/*  75 */     dummymanager.lock();
/*     */   }
/*     */ 
/*     */   
/*     */   public void unlockChildShapes() {
/*  80 */     TrimeshPrimitiveManager dummymanager = (TrimeshPrimitiveManager)this.box_set.getPrimitiveManager();
/*  81 */     dummymanager.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumChildShapes() {
/*  86 */     return this.primitive_manager.get_primitive_count();
/*     */   }
/*     */ 
/*     */   
/*     */   public CollisionShape getChildShape(int index) {
/*     */     assert false;
/*  92 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Transform getChildTransform(int index) {
/*     */     assert false;
/*  98 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChildTransform(int index, Transform transform) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   PrimitiveManagerBase getPrimitiveManager() {
/* 108 */     return this.primitive_manager;
/*     */   }
/*     */   
/*     */   TrimeshPrimitiveManager getTrimeshPrimitiveManager() {
/* 112 */     return this.primitive_manager;
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 117 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); lockChildShapes();
/*     */ 
/*     */ 
/*     */       
/* 121 */       SYNTHETIC_LOCAL_VARIABLE_2.set(0.0F, 0.0F, 0.0F);
/*     */       
/* 123 */       int i = getVertexCount();
/* 124 */       float pointmass = SYNTHETIC_LOCAL_VARIABLE_1 / i;
/*     */       
/* 126 */       Vector3f pointintertia = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 128 */       while (i-- != 0) {
/* 129 */         getVertex(i, pointintertia);
/* 130 */         GImpactMassUtil.get_point_inertia(pointintertia, pointmass, pointintertia);
/* 131 */         SYNTHETIC_LOCAL_VARIABLE_2.add((Tuple3f)pointintertia);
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 150 */       unlockChildShapes(); return; }
/* 151 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public String getName() {
/* 155 */     return "GImpactMeshShapePart";
/*     */   }
/*     */ 
/*     */   
/*     */   ShapeType getGImpactShapeType() {
/* 160 */     return ShapeType.TRIMESH_SHAPE_PART;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsRetrieveTriangles() {
/* 165 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsRetrieveTetrahedrons() {
/* 170 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getBulletTriangle(int prim_index, TriangleShapeEx triangle) {
/* 175 */     this.primitive_manager.get_bullet_triangle(prim_index, triangle);
/*     */   }
/*     */ 
/*     */   
/*     */   void getBulletTetrahedron(int prim_index, TetrahedronShapeEx tetrahedron) {
/*     */     assert false;
/*     */   }
/*     */   
/*     */   public int getVertexCount() {
/* 184 */     return this.primitive_manager.get_vertex_count();
/*     */   }
/*     */   
/*     */   public void getVertex(int vertex_index, Vector3f vertex) {
/* 188 */     this.primitive_manager.get_vertex(vertex_index, vertex);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMargin(float margin) {
/* 193 */     this.primitive_manager.margin = margin;
/* 194 */     postUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMargin() {
/* 199 */     return this.primitive_manager.margin;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 204 */     this.primitive_manager.scale.set((Tuple3f)scaling);
/* 205 */     postUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 210 */     out.set((Tuple3f)this.primitive_manager.scale);
/* 211 */     return out;
/*     */   }
/*     */   
/*     */   public int getPart() {
/* 215 */     return this.primitive_manager.part;
/*     */   }
/*     */ 
/*     */   
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/* 220 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.push$com$bulletphysics$extras$gimpact$PrimitiveTriangle(); lockChildShapes();
/* 221 */       BoxCollision.AABB box = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 222 */       box.min.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 223 */       box.max.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 225 */       this.collided.clear();
/* 226 */       this.box_set.boxQuery(box, this.collided);
/*     */       
/* 228 */       if (this.collided.size() == 0) {
/* 229 */         unlockChildShapes();
/*     */         
/*     */         return;
/*     */       } 
/* 233 */       int part = getPart();
/* 234 */       PrimitiveTriangle triangle = stack.get$com$bulletphysics$extras$gimpact$PrimitiveTriangle();
/* 235 */       int i = this.collided.size();
/* 236 */       while (i-- != 0) {
/* 237 */         getPrimitiveTriangle(this.collided.get(i), triangle);
/* 238 */         SYNTHETIC_LOCAL_VARIABLE_1.processTriangle(triangle.vertices, part, this.collided.get(i));
/*     */       } 
/* 240 */       unlockChildShapes(); return; }
/* 241 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.pop$com$bulletphysics$extras$gimpact$PrimitiveTriangle(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GImpactMeshShapePart.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */