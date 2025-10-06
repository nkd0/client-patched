/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import com.bulletphysics.util.ObjectArrayList;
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
/*     */ public class CompoundShape
/*     */   extends CollisionShape
/*     */ {
/*  45 */   private final ObjectArrayList<CompoundShapeChild> children = new ObjectArrayList();
/*  46 */   private final Vector3f localAabbMin = new Vector3f(1.0E30F, 1.0E30F, 1.0E30F);
/*  47 */   private final Vector3f localAabbMax = new Vector3f(-1.0E30F, -1.0E30F, -1.0E30F);
/*     */   
/*  49 */   private OptimizedBvh aabbTree = null;
/*     */   
/*  51 */   private float collisionMargin = 0.0F;
/*  52 */   protected final Vector3f localScaling = new Vector3f(1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*     */   public void addChildShape(Transform localTransform, CollisionShape shape) {
/*  57 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); CompoundShapeChild child = new CompoundShapeChild();
/*  58 */       child.transform.set((Transform)SYNTHETIC_LOCAL_VARIABLE_1);
/*  59 */       child.childShape = (CollisionShape)SYNTHETIC_LOCAL_VARIABLE_2;
/*  60 */       child.childShapeType = SYNTHETIC_LOCAL_VARIABLE_2.getShapeType();
/*  61 */       child.childMargin = SYNTHETIC_LOCAL_VARIABLE_2.getMargin();
/*     */       
/*  63 */       this.children.add(child);
/*     */ 
/*     */       
/*  66 */       Vector3f _localAabbMin = stack.get$javax$vecmath$Vector3f(), _localAabbMax = stack.get$javax$vecmath$Vector3f();
/*  67 */       SYNTHETIC_LOCAL_VARIABLE_2.getAabb((Transform)SYNTHETIC_LOCAL_VARIABLE_1, _localAabbMin, _localAabbMax);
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
/*  81 */       VectorUtil.setMin(this.localAabbMin, _localAabbMin);
/*  82 */       VectorUtil.setMax(this.localAabbMax, _localAabbMax); return; }
/*  83 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeChildShape(CollisionShape shape) {
/*     */     boolean done_removing;
/*     */     do {
/*  93 */       done_removing = true;
/*     */       
/*  95 */       for (int i = 0; i < this.children.size(); i++) {
/*  96 */         if (((CompoundShapeChild)this.children.getQuick(i)).childShape == shape) {
/*  97 */           this.children.removeQuick(i);
/*  98 */           done_removing = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 103 */     } while (!done_removing);
/*     */     
/* 105 */     recalculateLocalAabb();
/*     */   }
/*     */   
/*     */   public int getNumChildShapes() {
/* 109 */     return this.children.size();
/*     */   }
/*     */   
/*     */   public CollisionShape getChildShape(int index) {
/* 113 */     return ((CompoundShapeChild)this.children.getQuick(index)).childShape;
/*     */   }
/*     */   
/*     */   public Transform getChildTransform(int index, Transform out) {
/* 117 */     out.set(((CompoundShapeChild)this.children.getQuick(index)).transform);
/* 118 */     return out;
/*     */   }
/*     */   
/*     */   public ObjectArrayList<CompoundShapeChild> getChildList() {
/* 122 */     return this.children;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getAabb(Transform trans, Vector3f aabbMin, Vector3f aabbMax) {
/* 130 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); Vector3f localHalfExtents = stack.get$javax$vecmath$Vector3f();
/* 131 */       localHalfExtents.sub((Tuple3f)this.localAabbMax, (Tuple3f)this.localAabbMin);
/* 132 */       localHalfExtents.scale(0.5F);
/* 133 */       localHalfExtents.x += getMargin();
/* 134 */       localHalfExtents.y += getMargin();
/* 135 */       localHalfExtents.z += getMargin();
/*     */       
/* 137 */       Vector3f localCenter = stack.get$javax$vecmath$Vector3f();
/* 138 */       localCenter.add((Tuple3f)this.localAabbMax, (Tuple3f)this.localAabbMin);
/* 139 */       localCenter.scale(0.5F);
/*     */       
/* 141 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_1).basis);
/* 142 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 144 */       Vector3f center = stack.get$javax$vecmath$Vector3f(localCenter);
/* 145 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(center);
/*     */       
/* 147 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 149 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 150 */       abs_b.getRow(0, tmp);
/* 151 */       extent.x = tmp.dot(localHalfExtents);
/* 152 */       abs_b.getRow(1, tmp);
/* 153 */       extent.y = tmp.dot(localHalfExtents);
/* 154 */       abs_b.getRow(2, tmp);
/* 155 */       extent.z = tmp.dot(localHalfExtents);
/*     */       
/* 157 */       SYNTHETIC_LOCAL_VARIABLE_2.sub((Tuple3f)center, (Tuple3f)extent);
/* 158 */       SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 159 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void recalculateLocalAabb() {
/* 168 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); this.localAabbMin.set(1.0E30F, 1.0E30F, 1.0E30F);
/* 169 */       this.localAabbMax.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*     */       
/* 171 */       Vector3f tmpLocalAabbMin = stack.get$javax$vecmath$Vector3f();
/* 172 */       Vector3f tmpLocalAabbMax = stack.get$javax$vecmath$Vector3f();
/*     */ 
/*     */       
/* 175 */       for (int j = 0; j < this.children.size(); j++) {
/* 176 */         ((CompoundShapeChild)this.children.getQuick(j)).childShape.getAabb(((CompoundShapeChild)this.children.getQuick(j)).transform, tmpLocalAabbMin, tmpLocalAabbMax);
/*     */         
/* 178 */         for (int i = 0; i < 3; i++) {
/* 179 */           if (VectorUtil.getCoord(this.localAabbMin, i) > VectorUtil.getCoord(tmpLocalAabbMin, i)) {
/* 180 */             VectorUtil.setCoord(this.localAabbMin, i, VectorUtil.getCoord(tmpLocalAabbMin, i));
/*     */           }
/* 182 */           if (VectorUtil.getCoord(this.localAabbMax, i) < VectorUtil.getCoord(tmpLocalAabbMax, i))
/* 183 */             VectorUtil.setCoord(this.localAabbMax, i, VectorUtil.getCoord(tmpLocalAabbMax, i)); 
/*     */         } 
/*     */       }  return; }
/*     */     finally
/* 187 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public void setLocalScaling(Vector3f scaling) {
/* 191 */     this.localScaling.set((Tuple3f)scaling);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getLocalScaling(Vector3f out) {
/* 196 */     out.set((Tuple3f)this.localScaling);
/* 197 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateLocalInertia(float mass, Vector3f inertia) {
/* 203 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$linearmath$Transform(); stack.push$javax$vecmath$Vector3f(); Transform ident = stack.get$com$bulletphysics$linearmath$Transform();
/* 204 */       ident.setIdentity();
/* 205 */       Vector3f aabbMin = stack.get$javax$vecmath$Vector3f(), aabbMax = stack.get$javax$vecmath$Vector3f();
/* 206 */       getAabb(ident, aabbMin, aabbMax);
/*     */       
/* 208 */       Vector3f halfExtents = stack.get$javax$vecmath$Vector3f();
/* 209 */       halfExtents.sub((Tuple3f)aabbMax, (Tuple3f)aabbMin);
/* 210 */       halfExtents.scale(0.5F);
/*     */       
/* 212 */       float lx = 2.0F * halfExtents.x;
/* 213 */       float ly = 2.0F * halfExtents.y;
/* 214 */       float lz = 2.0F * halfExtents.z;
/*     */       
/* 216 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).x = SYNTHETIC_LOCAL_VARIABLE_1 / 12.0F * (ly * ly + lz * lz);
/* 217 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).y = SYNTHETIC_LOCAL_VARIABLE_1 / 12.0F * (lx * lx + lz * lz);
/* 218 */       ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2).z = SYNTHETIC_LOCAL_VARIABLE_1 / 12.0F * (lx * lx + ly * ly); return; }
/* 219 */     finally { stack.pop$com$bulletphysics$linearmath$Transform(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   public BroadphaseNativeType getShapeType() {
/* 223 */     return BroadphaseNativeType.COMPOUND_SHAPE_PROXYTYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMargin(float margin) {
/* 228 */     this.collisionMargin = margin;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMargin() {
/* 233 */     return this.collisionMargin;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 238 */     return "Compound";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OptimizedBvh getAabbTree() {
/* 245 */     return this.aabbTree;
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
/*     */   public void calculatePrincipalAxisTransform(float[] masses, Transform principal, Vector3f inertia) {
/* 259 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); int n = this.children.size();
/*     */       
/* 261 */       float totalMass = 0.0F;
/* 262 */       Vector3f center = stack.get$javax$vecmath$Vector3f();
/* 263 */       center.set(0.0F, 0.0F, 0.0F);
/* 264 */       for (int k = 0; k < n; k++) {
/* 265 */         center.scaleAdd(SYNTHETIC_LOCAL_VARIABLE_1[k], (Tuple3f)((CompoundShapeChild)this.children.getQuick(k)).transform.origin, (Tuple3f)center);
/* 266 */         totalMass += SYNTHETIC_LOCAL_VARIABLE_1[k];
/*     */       } 
/* 268 */       center.scale(1.0F / totalMass);
/* 269 */       ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin.set((Tuple3f)center);
/*     */       
/* 271 */       Matrix3f tensor = stack.get$javax$vecmath$Matrix3f();
/* 272 */       tensor.setZero();
/*     */       
/* 274 */       for (int i = 0; i < n; i++) {
/* 275 */         Vector3f vector3f1 = stack.get$javax$vecmath$Vector3f();
/* 276 */         ((CompoundShapeChild)this.children.getQuick(i)).childShape.calculateLocalInertia(SYNTHETIC_LOCAL_VARIABLE_1[i], vector3f1);
/*     */         
/* 278 */         Transform t = ((CompoundShapeChild)this.children.getQuick(i)).transform;
/* 279 */         Vector3f o = stack.get$javax$vecmath$Vector3f();
/* 280 */         o.sub((Tuple3f)t.origin, (Tuple3f)center);
/*     */ 
/*     */         
/* 283 */         Matrix3f j = stack.get$javax$vecmath$Matrix3f();
/* 284 */         j.transpose(t.basis);
/*     */         
/* 286 */         j.m00 *= vector3f1.x;
/* 287 */         j.m01 *= vector3f1.x;
/* 288 */         j.m02 *= vector3f1.x;
/* 289 */         j.m10 *= vector3f1.y;
/* 290 */         j.m11 *= vector3f1.y;
/* 291 */         j.m12 *= vector3f1.y;
/* 292 */         j.m20 *= vector3f1.z;
/* 293 */         j.m21 *= vector3f1.z;
/* 294 */         j.m22 *= vector3f1.z;
/*     */         
/* 296 */         j.mul(t.basis, j);
/*     */ 
/*     */         
/* 299 */         tensor.add(j);
/*     */ 
/*     */         
/* 302 */         float o2 = o.lengthSquared();
/* 303 */         j.setRow(0, o2, 0.0F, 0.0F);
/* 304 */         j.setRow(1, 0.0F, o2, 0.0F);
/* 305 */         j.setRow(2, 0.0F, 0.0F, o2);
/* 306 */         j.m00 += o.x * -o.x;
/* 307 */         j.m01 += o.y * -o.x;
/* 308 */         j.m02 += o.z * -o.x;
/* 309 */         j.m10 += o.x * -o.y;
/* 310 */         j.m11 += o.y * -o.y;
/* 311 */         j.m12 += o.z * -o.y;
/* 312 */         j.m20 += o.x * -o.z;
/* 313 */         j.m21 += o.y * -o.z;
/* 314 */         j.m22 += o.z * -o.z;
/*     */ 
/*     */         
/* 317 */         tensor.m00 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m00;
/* 318 */         tensor.m01 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m01;
/* 319 */         tensor.m02 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m02;
/* 320 */         tensor.m10 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m10;
/* 321 */         tensor.m11 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m11;
/* 322 */         tensor.m12 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m12;
/* 323 */         tensor.m20 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m20;
/* 324 */         tensor.m21 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m21;
/* 325 */         tensor.m22 += SYNTHETIC_LOCAL_VARIABLE_1[i] * j.m22;
/*     */       } 
/*     */       
/* 328 */       MatrixUtil.diagonalize(tensor, ((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis, 1.0E-5F, 20);
/*     */       
/* 330 */       SYNTHETIC_LOCAL_VARIABLE_3.set(tensor.m00, tensor.m11, tensor.m22); return; }
/* 331 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CompoundShape.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */