/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Matrix3f;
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
/*     */ public class CapsuleShape
/*     */   extends ConvexInternalShape
/*     */ {
/*     */   protected int upAxis;
/*     */   
/*     */   CapsuleShape() {}
/*     */   
/*     */   public CapsuleShape(float radius, float height) {
/*  58 */     this.upAxis = 1;
/*  59 */     this.implicitShapeDimensions.set(radius, 0.5F * height, radius);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec0, Vector3f out) {
/*  64 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/*  65 */       object.set(0.0F, 0.0F, 0.0F);
/*     */       
/*  67 */       float maxDot = -1.0E30F;
/*     */       
/*  69 */       Vector3f vec = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  70 */       float lenSqr = vec.lengthSquared();
/*  71 */       if (lenSqr < 1.0E-4F) {
/*  72 */         vec.set(1.0F, 0.0F, 0.0F);
/*     */       } else {
/*     */         
/*  75 */         float rlen = 1.0F / (float)Math.sqrt(lenSqr);
/*  76 */         vec.scale(rlen);
/*     */       } 
/*     */       
/*  79 */       Vector3f vtx = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  82 */       float radius = getRadius();
/*     */       
/*  84 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  85 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*  86 */       Vector3f pos = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  89 */       pos.set(0.0F, 0.0F, 0.0F);
/*  90 */       VectorUtil.setCoord(pos, getUpAxis(), getHalfHeight());
/*     */       
/*  92 */       VectorUtil.mul(tmp1, vec, this.localScaling);
/*  93 */       tmp1.scale(radius);
/*  94 */       tmp2.scale(getMargin(), (Tuple3f)vec);
/*  95 */       vtx.add((Tuple3f)pos, (Tuple3f)tmp1);
/*  96 */       vtx.sub((Tuple3f)tmp2);
/*  97 */       float newDot = vec.dot(vtx);
/*  98 */       if (newDot > maxDot) {
/*  99 */         maxDot = newDot;
/* 100 */         object.set((Tuple3f)vtx);
/*     */       } 
/*     */ 
/*     */       
/* 104 */       pos.set(0.0F, 0.0F, 0.0F);
/* 105 */       VectorUtil.setCoord(pos, getUpAxis(), -getHalfHeight());
/*     */       
/* 107 */       VectorUtil.mul(tmp1, vec, this.localScaling);
/* 108 */       tmp1.scale(radius);
/* 109 */       tmp2.scale(getMargin(), (Tuple3f)vec);
/* 110 */       vtx.add((Tuple3f)pos, (Tuple3f)tmp1);
/* 111 */       vtx.sub((Tuple3f)tmp2);
/* 112 */       newDot = vec.dot(vtx);
/* 113 */       if (newDot > maxDot) {
/* 114 */         maxDot = newDot;
/* 115 */         object.set((Tuple3f)vtx);
/*     */       } 
/*     */ 
/*     */       
/* 119 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 125 */     throw new UnsupportedOperationException("Not supported yet.");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 132 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform ident = stack.get$com$bulletphysics$linearmath$Transform();
/* 133 */       ident.setIdentity();
/*     */       
/* 135 */       float radius = getRadius();
/*     */       
/* 137 */       Vector3f halfExtents = stack.get$javax$vecmath$Vector3f();
/* 138 */       halfExtents.set(radius, radius, radius);
/* 139 */       VectorUtil.setCoord(halfExtents, getUpAxis(), radius + getHalfHeight());
/*     */       
/* 141 */       float margin = 0.04F;
/*     */       
/* 143 */       float lx = 2.0F * (halfExtents.x + margin);
/* 144 */       float ly = 2.0F * (halfExtents.y + margin);
/* 145 */       float lz = 2.0F * (halfExtents.z + margin);
/* 146 */       float x2 = lx * lx;
/* 147 */       float y2 = ly * ly;
/* 148 */       float z2 = lz * lz;
/* 149 */       float scaledmass = SYNTHETIC_LOCAL_VARIABLE_1 * 0.08333333F;
/*     */       
/* 151 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).x = scaledmass * (y2 + z2);
/* 152 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).y = scaledmass * (x2 + z2);
/* 153 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).z = scaledmass * (x2 + y2); return; }
/* 154 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public BroadphaseNativeType getShapeType() {
/* 158 */     return BroadphaseNativeType.CAPSULE_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/* 163 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 165 */       Vector3f halfExtents = stack.get$javax$vecmath$Vector3f();
/* 166 */       halfExtents.set(getRadius(), getRadius(), getRadius());
/* 167 */       VectorUtil.setCoord(halfExtents, this.upAxis, getRadius() + getHalfHeight());
/*     */       
/* 169 */       halfExtents.x += getMargin();
/* 170 */       halfExtents.y += getMargin();
/* 171 */       halfExtents.z += getMargin();
/*     */       
/* 173 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f();
/* 174 */       abs_b.set(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/* 175 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 177 */       Vector3f center = ((Transform)SYNTHETIC_LOCAL_VARIABLE_1).origin;
/* 178 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 180 */       abs_b.getRow(0, tmp);
/* 181 */       extent.x = tmp.dot(halfExtents);
/* 182 */       abs_b.getRow(1, tmp);
/* 183 */       extent.y = tmp.dot(halfExtents);
/* 184 */       abs_b.getRow(2, tmp);
/* 185 */       extent.z = tmp.dot(halfExtents);
/*     */       
/* 187 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)center, (Tuple3f)extent);
/* 188 */       SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 189 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */   public String getName() {
/* 193 */     return "CapsuleShape";
/*     */   }
/*     */   
/*     */   public int getUpAxis() {
/* 197 */     return this.upAxis;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/* 201 */     int radiusAxis = (this.upAxis + 2) % 3;
/* 202 */     return VectorUtil.getCoord(this.implicitShapeDimensions, radiusAxis);
/*     */   }
/*     */   
/*     */   public float getHalfHeight() {
/* 206 */     return VectorUtil.getCoord(this.implicitShapeDimensions, this.upAxis);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CapsuleShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */