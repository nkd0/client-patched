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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CylinderShape
/*     */   extends BoxShape
/*     */ {
/*     */   protected int upAxis;
/*     */   
/*     */   public CylinderShape(Vector3f halfExtents) {
/*  45 */     super(halfExtents);
/*  46 */     this.upAxis = 1;
/*  47 */     recalcLocalAabb();
/*     */   }
/*     */   
/*     */   protected CylinderShape(Vector3f halfExtents, boolean unused) {
/*  51 */     super(halfExtents);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  56 */     _PolyhedralConvexShape_getAabb(t, aabbMin, aabbMax);
/*     */   }
/*     */   
/*     */   protected Vector3f cylinderLocalSupportX(Vector3f halfExtents, Vector3f v, Vector3f out) {
/*  60 */     return cylinderLocalSupport(halfExtents, v, 0, 1, 0, 2, out);
/*     */   }
/*     */   
/*     */   protected Vector3f cylinderLocalSupportY(Vector3f halfExtents, Vector3f v, Vector3f out) {
/*  64 */     return cylinderLocalSupport(halfExtents, v, 1, 0, 1, 2, out);
/*     */   }
/*     */   
/*     */   protected Vector3f cylinderLocalSupportZ(Vector3f halfExtents, Vector3f v, Vector3f out) {
/*  68 */     return cylinderLocalSupport(halfExtents, v, 2, 0, 2, 1, out);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Vector3f cylinderLocalSupport(Vector3f halfExtents, Vector3f v, int cylinderUpAxis, int XX, int YY, int ZZ, Vector3f out) {
/*  75 */     float radius = VectorUtil.getCoord(halfExtents, XX);
/*  76 */     float halfHeight = VectorUtil.getCoord(halfExtents, cylinderUpAxis);
/*     */ 
/*     */ 
/*     */     
/*  80 */     float s = (float)Math.sqrt((VectorUtil.getCoord(v, XX) * VectorUtil.getCoord(v, XX) + VectorUtil.getCoord(v, ZZ) * VectorUtil.getCoord(v, ZZ)));
/*  81 */     if (s != 0.0F) {
/*  82 */       float d = radius / s;
/*  83 */       VectorUtil.setCoord(out, XX, VectorUtil.getCoord(v, XX) * d);
/*  84 */       VectorUtil.setCoord(out, YY, (VectorUtil.getCoord(v, YY) < 0.0F) ? -halfHeight : halfHeight);
/*  85 */       VectorUtil.setCoord(out, ZZ, VectorUtil.getCoord(v, ZZ) * d);
/*  86 */       return out;
/*     */     } 
/*     */     
/*  89 */     VectorUtil.setCoord(out, XX, radius);
/*  90 */     VectorUtil.setCoord(out, YY, (VectorUtil.getCoord(v, YY) < 0.0F) ? -halfHeight : halfHeight);
/*  91 */     VectorUtil.setCoord(out, ZZ, 0.0F);
/*  92 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f localGetSupportingVertexWithoutMargin(Vector3f vec, Vector3f out) {
/*  98 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); return cylinderLocalSupportY(getHalfExtentsWithoutMargin(stack.get$javax$vecmath$Vector3f()), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void batchedUnitVectorGetSupportingVertexWithoutMargin(Vector3f[] vectors, Vector3f[] supportVerticesOut, int numVectors) {
/* 103 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); for (int i = 0; i < SYNTHETIC_LOCAL_VARIABLE_3; i++)
/* 104 */         cylinderLocalSupportY(getHalfExtentsWithoutMargin(stack.get$javax$vecmath$Vector3f()), (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1[i], (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2[i]);  return; }
/*     */     finally
/* 106 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public Vector3f localGetSupportingVertex(Vector3f vec, Vector3f out) {
/* 110 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/* 111 */       localGetSupportingVertexWithoutMargin((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)object);
/*     */       
/* 113 */       if (getMargin() != 0.0F) {
/* 114 */         Vector3f vecnorm = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 115 */         if (vecnorm.lengthSquared() < 1.4210855E-14F) {
/* 116 */           vecnorm.set(-1.0F, -1.0F, -1.0F);
/*     */         }
/* 118 */         vecnorm.normalize();
/* 119 */         object.scaleAdd(getMargin(), (Tuple3f)vecnorm, (Tuple3f)object);
/*     */       } 
/* 121 */       return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/* 126 */     return BroadphaseNativeType.CYLINDER_SHAPE_PROXYTYPE;
/*     */   }
/*     */   
/*     */   public int getUpAxis() {
/* 130 */     return this.upAxis;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/* 134 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); return (getHalfExtentsWithMargin(stack.get$javax$vecmath$Vector3f())).x; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   
/*     */   public String getName() {
/* 139 */     return "CylinderY";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CylinderShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */