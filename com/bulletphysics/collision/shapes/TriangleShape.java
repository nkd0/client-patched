/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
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
/*     */ public class TriangleShape
/*     */   extends PolyhedralConvexShape
/*     */ {
/*  39 */   public final Vector3f[] vertices1 = new Vector3f[] { new Vector3f(), new Vector3f(), new Vector3f() };
/*     */ 
/*     */   
/*     */   public TriangleShape() {}
/*     */ 
/*     */   
/*     */   public TriangleShape(Vector3f p0, Vector3f p1, Vector3f p2) {
/*  46 */     this.vertices1[0].set((Tuple3f)p0);
/*  47 */     this.vertices1[1].set((Tuple3f)p1);
/*  48 */     this.vertices1[2].set((Tuple3f)p2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(Vector3f p0, Vector3f p1, Vector3f p2) {
/*  53 */     this.vertices1[0].set((Tuple3f)p0);
/*  54 */     this.vertices1[1].set((Tuple3f)p1);
/*  55 */     this.vertices1[2].set((Tuple3f)p2);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/*  60 */     return 3;
/*     */   }
/*     */   
/*     */   public Vector3f getVertexPtr(int index) {
/*  64 */     return this.vertices1[index];
/*     */   }
/*     */ 
/*     */   
/*     */   public void getVertex(int index, Vector3f vert) {
/*  69 */     vert.set((Tuple3f)this.vertices1[index]);
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/*  74 */     return BroadphaseNativeType.TRIANGLE_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumEdges() {
/*  79 */     return 3;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getEdge(int i, Vector3f pa, Vector3f pb) {
/*  84 */     getVertex(i, pa);
/*  85 */     getVertex((i + 1) % 3, pb);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  91 */     getAabbSlow(t, aabbMin, aabbMax);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f dir, Vector3f out) {
/*  96 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f dots = stack.get$javax$vecmath$Vector3f();
/*  97 */       dots.set(SYNTHETIC_LOCAL_VARIABLE_1.dot(this.vertices1[0]), SYNTHETIC_LOCAL_VARIABLE_1.dot(this.vertices1[1]), SYNTHETIC_LOCAL_VARIABLE_1.dot(this.vertices1[2]));
/*  98 */       SYNTHETIC_LOCAL_VARIABLE_2.set((Tuple3f)this.vertices1[VectorUtil.maxAxis(dots)]);
/*  99 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 104 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f dots = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 106 */       for (int i = 0; i < SYNTHETIC_LOCAL_VARIABLE_3; i++) {
/* 107 */         Object object = SYNTHETIC_LOCAL_VARIABLE_1[i];
/* 108 */         dots.set(object.dot(this.vertices1[0]), object.dot(this.vertices1[1]), object.dot(this.vertices1[2]));
/* 109 */         SYNTHETIC_LOCAL_VARIABLE_2[i].set((Tuple3f)this.vertices1[VectorUtil.maxAxis(dots)]);
/*     */       }  return; }
/* 111 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void getPlane(Vector3f planeNormal, Vector3f planeSupport, int i) {
/* 115 */     getPlaneEquation(i, planeNormal, planeSupport);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumPlanes() {
/* 120 */     return 1;
/*     */   }
/*     */   
/*     */   public void calcNormal(Vector3f normal) {
/* 124 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 125 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 127 */       tmp1.sub((Tuple3f)this.vertices1[1], (Tuple3f)this.vertices1[0]);
/* 128 */       tmp2.sub((Tuple3f)this.vertices1[2], (Tuple3f)this.vertices1[0]);
/*     */       
/* 130 */       SYNTHETIC_LOCAL_VARIABLE_1.cross(tmp1, tmp2);
/* 131 */       SYNTHETIC_LOCAL_VARIABLE_1.normalize(); return; }
/* 132 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void getPlaneEquation(int i, Vector3f planeNormal, Vector3f planeSupport) {
/* 135 */     calcNormal(planeNormal);
/* 136 */     planeSupport.set((Tuple3f)this.vertices1[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/*     */     assert false;
/* 142 */     inertia.set(0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInside(Vector3f pt, float tolerance) {
/* 147 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f normal = stack.get$javax$vecmath$Vector3f();
/* 148 */       calcNormal(normal);
/*     */       
/* 150 */       float dist = SYNTHETIC_LOCAL_VARIABLE_1.dot(normal);
/* 151 */       float planeconst = this.vertices1[0].dot(normal);
/* 152 */       dist -= planeconst;
/* 153 */       if (dist >= -SYNTHETIC_LOCAL_VARIABLE_2 && dist <= SYNTHETIC_LOCAL_VARIABLE_2) {
/*     */ 
/*     */         
/* 156 */         for (int i = 0; i < 3; i++) {
/* 157 */           Vector3f pa = stack.get$javax$vecmath$Vector3f(), pb = stack.get$javax$vecmath$Vector3f();
/* 158 */           getEdge(i, pa, pb);
/* 159 */           Vector3f edge = stack.get$javax$vecmath$Vector3f();
/* 160 */           edge.sub((Tuple3f)pb, (Tuple3f)pa);
/* 161 */           Vector3f edgeNormal = stack.get$javax$vecmath$Vector3f();
/* 162 */           edgeNormal.cross(edge, normal);
/* 163 */           edgeNormal.normalize();
/* 164 */           dist = SYNTHETIC_LOCAL_VARIABLE_1.dot(edgeNormal);
/* 165 */           float edgeConst = pa.dot(edgeNormal);
/* 166 */           dist -= edgeConst;
/* 167 */           if (dist < -SYNTHETIC_LOCAL_VARIABLE_2) {
/* 168 */             return false;
/*     */           }
/*     */         } 
/*     */         
/* 172 */         return true;
/*     */       } 
/*     */       
/* 175 */       return false; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public String getName() {
/* 180 */     return "Triangle";
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumPreferredPenetrationDirections() {
/* 185 */     return 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getPreferredPenetrationDirection(int index, Vector3f penetrationVector) {
/* 190 */     calcNormal(penetrationVector);
/* 191 */     if (index != 0)
/* 192 */       penetrationVector.scale(-1.0F); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\TriangleShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */