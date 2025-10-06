/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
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
/*     */ public class ConvexHullShape
/*     */   extends PolyhedralConvexShape
/*     */ {
/*  42 */   private final ObjectArrayList<Vector3f> points = new ObjectArrayList();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConvexHullShape(ObjectArrayList<Vector3f> points) {
/*  53 */     for (int i = 0; i < points.size(); i++) {
/*  54 */       this.points.add(new Vector3f((Vector3f)points.getQuick(i)));
/*     */     }
/*     */     
/*  57 */     recalcLocalAabb();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/*  62 */     this.localScaling.set((Tuple3f)scaling);
/*  63 */     recalcLocalAabb();
/*     */   }
/*     */   
/*     */   public void addPoint(Vector3f point) {
/*  67 */     this.points.add(new Vector3f(point));
/*  68 */     recalcLocalAabb();
/*     */   }
/*     */   
/*     */   public ObjectArrayList<Vector3f> getPoints() {
/*  72 */     return this.points;
/*     */   }
/*     */   
/*     */   public int getNumPoints() {
/*  76 */     return this.points.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec0, Vector3f out) {
/*  81 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/*  82 */       object.set(0.0F, 0.0F, 0.0F);
/*  83 */       float maxDot = -1.0E30F;
/*     */       
/*  85 */       Vector3f vec = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  86 */       float lenSqr = vec.lengthSquared();
/*  87 */       if (lenSqr < 1.0E-4F) {
/*  88 */         vec.set(1.0F, 0.0F, 0.0F);
/*     */       } else {
/*     */         
/*  91 */         float rlen = 1.0F / (float)Math.sqrt(lenSqr);
/*  92 */         vec.scale(rlen);
/*     */       } 
/*     */ 
/*     */       
/*  96 */       Vector3f vtx = stack.get$javax$vecmath$Vector3f();
/*  97 */       for (int i = 0; i < this.points.size(); i++) {
/*  98 */         VectorUtil.mul(vtx, (Vector3f)this.points.getQuick(i), this.localScaling);
/*     */         
/* 100 */         float newDot = vec.dot(vtx);
/* 101 */         if (newDot > maxDot) {
/* 102 */           maxDot = newDot;
/* 103 */           object.set((Tuple3f)vtx);
/*     */         } 
/*     */       } 
/* 106 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 115 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); float[] wcoords = new float[SYNTHETIC_LOCAL_VARIABLE_3];
/*     */ 
/*     */ 
/*     */       
/* 119 */       for (int i = 0; i < SYNTHETIC_LOCAL_VARIABLE_3; i++)
/*     */       {
/* 121 */         wcoords[i] = -1.0E30F;
/*     */       }
/*     */       
/* 124 */       Vector3f vtx = stack.get$javax$vecmath$Vector3f();
/* 125 */       for (int j = 0; j < this.points.size(); j++) {
/* 126 */         VectorUtil.mul(vtx, (Vector3f)this.points.getQuick(j), this.localScaling);
/*     */         
/* 128 */         for (int k = 0; k < SYNTHETIC_LOCAL_VARIABLE_3; k++) {
/* 129 */           Object object = SYNTHETIC_LOCAL_VARIABLE_1[k];
/*     */           
/* 131 */           float newDot = object.dot(vtx);
/*     */           
/* 133 */           if (newDot > wcoords[k]) {
/*     */             
/* 135 */             SYNTHETIC_LOCAL_VARIABLE_2[k].set((Tuple3f)vtx);
/*     */             
/* 137 */             wcoords[k] = newDot;
/*     */           } 
/*     */         } 
/*     */       }  return; }
/* 141 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public Vector3f localGetSupportingVertex(Vector3f vec, Vector3f out) {
/* 145 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f supVertex = localGetSupportingVertexWithoutMargin((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 147 */       if (getMargin() != 0.0F) {
/* 148 */         Vector3f vecnorm = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 149 */         if (vecnorm.lengthSquared() < 1.4210855E-14F) {
/* 150 */           vecnorm.set(-1.0F, -1.0F, -1.0F);
/*     */         }
/* 152 */         vecnorm.normalize();
/* 153 */         supVertex.scaleAdd(getMargin(), (Tuple3f)vecnorm, (Tuple3f)supVertex);
/*     */       } 
/* 155 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/* 164 */     return this.points.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumEdges() {
/* 169 */     return this.points.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public void getEdge(int i, Vector3f pa, Vector3f pb) {
/* 174 */     int index0 = i % this.points.size();
/* 175 */     int index1 = (i + 1) % this.points.size();
/* 176 */     VectorUtil.mul(pa, (Vector3f)this.points.getQuick(index0), this.localScaling);
/* 177 */     VectorUtil.mul(pb, (Vector3f)this.points.getQuick(index1), this.localScaling);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getVertex(int i, Vector3f vtx) {
/* 182 */     VectorUtil.mul(vtx, (Vector3f)this.points.getQuick(i), this.localScaling);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumPlanes() {
/* 187 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getPlane(Vector3f planeNormal, Vector3f planeSupport, int i) {
/*     */     assert false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInside(Vector3f pt, float tolerance) {
/*     */     assert false;
/* 198 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/* 203 */     return BroadphaseNativeType.CONVEX_HULL_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 208 */     return "Convex";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\ConvexHullShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */