/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.AabbUtil2;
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
/*     */ public abstract class PolyhedralConvexShape
/*     */   extends ConvexInternalShape
/*     */ {
/*  39 */   private static Vector3f[] _directions = new Vector3f[] { new Vector3f(1.0F, 0.0F, 0.0F), new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f(0.0F, 0.0F, 1.0F), new Vector3f(-1.0F, 0.0F, 0.0F), new Vector3f(0.0F, -1.0F, 0.0F), new Vector3f(0.0F, 0.0F, -1.0F) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  48 */   private static Vector3f[] _supporting = new Vector3f[] { new Vector3f(0.0F, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 0.0F) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  57 */   protected final Vector3f localAabbMin = new Vector3f(1.0F, 1.0F, 1.0F);
/*  58 */   protected final Vector3f localAabbMax = new Vector3f(-1.0F, -1.0F, -1.0F);
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isLocalAabbValid = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec0, Vector3f out) {
/*  67 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/*  68 */       object.set(0.0F, 0.0F, 0.0F);
/*     */       
/*  70 */       float maxDot = -1.0E30F;
/*     */       
/*  72 */       Vector3f vec = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  73 */       float lenSqr = vec.lengthSquared();
/*  74 */       if (lenSqr < 1.0E-4F) {
/*  75 */         vec.set(1.0F, 0.0F, 0.0F);
/*     */       } else {
/*     */         
/*  78 */         float rlen = 1.0F / (float)Math.sqrt(lenSqr);
/*  79 */         vec.scale(rlen);
/*     */       } 
/*     */       
/*  82 */       Vector3f vtx = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  85 */       for (int i = 0; i < getNumVertices(); i++) {
/*  86 */         getVertex(i, vtx);
/*  87 */         float newDot = vec.dot(vtx);
/*  88 */         if (newDot > maxDot) {
/*  89 */           maxDot = newDot;
/*  90 */           object = vtx;
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 101 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f vtx = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 106 */       float[] wcoords = new float[SYNTHETIC_LOCAL_VARIABLE_3];
/*     */       int i;
/* 108 */       for (i = 0; i < SYNTHETIC_LOCAL_VARIABLE_3; i++)
/*     */       {
/*     */         
/* 111 */         wcoords[i] = -1.0E30F;
/*     */       }
/*     */       
/* 114 */       for (int j = 0; j < SYNTHETIC_LOCAL_VARIABLE_3; j++) {
/* 115 */         Object object = SYNTHETIC_LOCAL_VARIABLE_1[j];
/*     */         
/* 117 */         for (i = 0; i < getNumVertices(); i++) {
/* 118 */           getVertex(i, vtx);
/* 119 */           float newDot = object.dot(vtx);
/*     */           
/* 121 */           if (newDot > wcoords[j]) {
/*     */             
/* 123 */             SYNTHETIC_LOCAL_VARIABLE_2[j].set((Tuple3f)vtx);
/*     */             
/* 125 */             wcoords[j] = newDot;
/*     */           } 
/*     */         } 
/*     */       }  return; }
/* 129 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 135 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); float margin = getMargin();
/*     */       
/* 137 */       Transform ident = stack.get$com$bulletphysics$linearmath$Transform();
/* 138 */       ident.setIdentity();
/* 139 */       Vector3f aabbMin = stack.get$javax$vecmath$Vector3f(), aabbMax = stack.get$javax$vecmath$Vector3f();
/* 140 */       getAabb(ident, aabbMin, aabbMax);
/*     */       
/* 142 */       Vector3f halfExtents = stack.get$javax$vecmath$Vector3f();
/* 143 */       halfExtents.sub((Tuple3f)aabbMax, (Tuple3f)aabbMin);
/* 144 */       halfExtents.scale(0.5F);
/*     */       
/* 146 */       float lx = 2.0F * (halfExtents.x + margin);
/* 147 */       float ly = 2.0F * (halfExtents.y + margin);
/* 148 */       float lz = 2.0F * (halfExtents.z + margin);
/* 149 */       float x2 = lx * lx;
/* 150 */       float y2 = ly * ly;
/* 151 */       float z2 = lz * lz;
/* 152 */       float scaledmass = SYNTHETIC_LOCAL_VARIABLE_1 * 0.08333333F;
/*     */       
/* 154 */       SYNTHETIC_LOCAL_VARIABLE_2.set(y2 + z2, x2 + z2, x2 + y2);
/* 155 */       SYNTHETIC_LOCAL_VARIABLE_2.scale(scaledmass); return; }
/* 156 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   private void getNonvirtualAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax, float margin) {
/* 160 */     assert this.isLocalAabbValid;
/*     */     
/* 162 */     AabbUtil2.transformAabb(this.localAabbMin, this.localAabbMax, margin, trans, aabbMin, aabbMax);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax) {
/* 167 */     getNonvirtualAabb(trans, aabbMin, aabbMax, getMargin());
/*     */   }
/*     */   
/*     */   protected final void _PolyhedralConvexShape_getAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax) {
/* 171 */     getNonvirtualAabb(trans, aabbMin, aabbMax, getMargin());
/*     */   }
/*     */   
/*     */   public void recalcLocalAabb() {
/* 175 */     this.isLocalAabbValid = true;
/*     */ 
/*     */ 
/*     */     
/* 179 */     batchedUnitVectorGetSupportingVertexWithoutMargin(_directions, _supporting, 6);
/*     */     
/* 181 */     for (int i = 0; i < 3; i++) {
/* 182 */       VectorUtil.setCoord(this.localAabbMax, i, VectorUtil.getCoord(_supporting[i], i) + this.collisionMargin);
/* 183 */       VectorUtil.setCoord(this.localAabbMin, i, VectorUtil.getCoord(_supporting[i + 3], i) - this.collisionMargin);
/*     */     } 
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
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 202 */     super.setLocalScaling(scaling);
/* 203 */     recalcLocalAabb();
/*     */   }
/*     */   
/*     */   public abstract int getNumVertices();
/*     */   
/*     */   public abstract int getNumEdges();
/*     */   
/*     */   public abstract void getEdge(int paramInt, Vector3f paramVector3f1, Vector3f paramVector3f2);
/*     */   
/*     */   public abstract void getVertex(int paramInt, Vector3f paramVector3f);
/*     */   
/*     */   public abstract int getNumPlanes();
/*     */   
/*     */   public abstract void getPlane(Vector3f paramVector3f1, Vector3f paramVector3f2, int paramInt);
/*     */   
/*     */   public abstract boolean isInside(Vector3f paramVector3f, float paramFloat);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\PolyhedralConvexShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */