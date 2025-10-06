/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.TransformUtil;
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
/*     */ public class StaticPlaneShape
/*     */   extends ConcaveShape
/*     */ {
/*  40 */   protected final Vector3f localAabbMin = new Vector3f();
/*  41 */   protected final Vector3f localAabbMax = new Vector3f();
/*     */   
/*  43 */   protected final Vector3f planeNormal = new Vector3f();
/*     */   protected float planeConstant;
/*  45 */   protected final Vector3f localScaling = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */   
/*     */   public StaticPlaneShape(Vector3f planeNormal, float planeConstant) {
/*  48 */     this.planeNormal.normalize(planeNormal);
/*  49 */     this.planeConstant = planeConstant;
/*     */   }
/*     */   
/*     */   public Vector3f getPlaneNormal(Vector3f out) {
/*  53 */     out.set((Tuple3f)this.planeNormal);
/*  54 */     return out;
/*     */   }
/*     */   
/*     */   public float getPlaneConstant() {
/*  58 */     return this.planeConstant;
/*     */   }
/*     */ 
/*     */   
/*     */   public void processAllTriangles(TriangleCallback callback, Vector3f aabbMin, Vector3f aabbMax) {
/*  63 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  64 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  65 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  67 */       Vector3f halfExtents = stack.get$javax$vecmath$Vector3f();
/*  68 */       halfExtents.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  69 */       halfExtents.scale(0.5F);
/*     */       
/*  71 */       float radius = halfExtents.length();
/*  72 */       Vector3f center = stack.get$javax$vecmath$Vector3f();
/*  73 */       center.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  74 */       center.scale(0.5F);
/*     */ 
/*     */ 
/*     */       
/*  78 */       Vector3f tangentDir0 = stack.get$javax$vecmath$Vector3f(), tangentDir1 = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/*  81 */       TransformUtil.planeSpace1(this.planeNormal, tangentDir0, tangentDir1);
/*     */       
/*  83 */       Vector3f supVertex0 = stack.get$javax$vecmath$Vector3f(), supVertex1 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  85 */       Vector3f projectedCenter = stack.get$javax$vecmath$Vector3f();
/*  86 */       tmp.scale(this.planeNormal.dot(center) - this.planeConstant, (Tuple3f)this.planeNormal);
/*  87 */       projectedCenter.sub((Tuple3f)center, (Tuple3f)tmp);
/*     */       
/*  89 */       Vector3f[] triangle = { stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f() };
/*     */       
/*  91 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/*  92 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/*  93 */       VectorUtil.add(triangle[0], projectedCenter, tmp1, tmp2);
/*     */       
/*  95 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/*  96 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/*  97 */       tmp.sub((Tuple3f)tmp1, (Tuple3f)tmp2);
/*  98 */       VectorUtil.add(triangle[1], projectedCenter, tmp);
/*     */       
/* 100 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/* 101 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/* 102 */       tmp.sub((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 103 */       triangle[2].sub((Tuple3f)projectedCenter, (Tuple3f)tmp);
/*     */       
/* 105 */       SYNTHETIC_LOCAL_VARIABLE_1.processTriangle(triangle, 0, 0);
/*     */       
/* 107 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/* 108 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/* 109 */       tmp.sub((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 110 */       triangle[0].sub((Tuple3f)projectedCenter, (Tuple3f)tmp);
/*     */       
/* 112 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/* 113 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/* 114 */       tmp.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 115 */       triangle[1].sub((Tuple3f)projectedCenter, (Tuple3f)tmp);
/*     */       
/* 117 */       tmp1.scale(radius, (Tuple3f)tangentDir0);
/* 118 */       tmp2.scale(radius, (Tuple3f)tangentDir1);
/* 119 */       VectorUtil.add(triangle[2], projectedCenter, tmp1, tmp2);
/*     */       
/* 121 */       SYNTHETIC_LOCAL_VARIABLE_1.processTriangle(triangle, 0, 1); return; }
/* 122 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/* 126 */     aabbMin.set(-1.0E30F, -1.0E30F, -1.0E30F);
/* 127 */     aabbMax.set(1.0E30F, 1.0E30F, 1.0E30F);
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/* 132 */     return BroadphaseNativeType.STATIC_PLANE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 137 */     this.localScaling.set((Tuple3f)scaling);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 142 */     out.set((Tuple3f)this.localScaling);
/* 143 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 149 */     inertia.set(0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 154 */     return "STATICPLANE";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\StaticPlaneShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */