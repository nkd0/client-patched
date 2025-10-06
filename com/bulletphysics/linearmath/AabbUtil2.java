/*     */ package com.bulletphysics.linearmath;
/*     */ 
/*     */ import com.bulletphysics.;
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
/*     */ public class AabbUtil2
/*     */ {
/*     */   public static void aabbExpand(Vector3f aabbMin, Vector3f aabbMax, Vector3f expansionMin, Vector3f expansionMax) {
/*  38 */     aabbMin.add((Tuple3f)expansionMin);
/*  39 */     aabbMax.add((Tuple3f)expansionMax);
/*     */   }
/*     */   
/*     */   public static int outcode(Vector3f p, Vector3f halfExtent) {
/*  43 */     return ((p.x < -halfExtent.x) ? 1 : 0) | ((p.x > halfExtent.x) ? 8 : 0) | ((p.y < -halfExtent.y) ? 2 : 0) | ((p.y > halfExtent.y) ? 16 : 0) | ((p.z < -halfExtent.z) ? 4 : 0) | ((p.z > halfExtent.z) ? 32 : 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean rayAabb(Vector3f rayFrom, Vector3f rayTo, Vector3f aabbMin, Vector3f aabbMax, float[] param, Vector3f normal) {
/*  52 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f aabbHalfExtent = stack.get$javax$vecmath$Vector3f();
/*  53 */       Vector3f aabbCenter = stack.get$javax$vecmath$Vector3f();
/*  54 */       Vector3f source = stack.get$javax$vecmath$Vector3f();
/*  55 */       Vector3f target = stack.get$javax$vecmath$Vector3f();
/*  56 */       Vector3f r = stack.get$javax$vecmath$Vector3f();
/*  57 */       Vector3f hitNormal = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  59 */       aabbHalfExtent.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  60 */       aabbHalfExtent.scale(0.5F);
/*     */       
/*  62 */       aabbCenter.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  63 */       aabbCenter.scale(0.5F);
/*     */       
/*  65 */       source.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0, (Tuple3f)aabbCenter);
/*  66 */       target.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)aabbCenter);
/*     */       
/*  68 */       int sourceOutcode = outcode(source, aabbHalfExtent);
/*  69 */       int targetOutcode = outcode(target, aabbHalfExtent);
/*  70 */       if ((sourceOutcode & targetOutcode) == 0) {
/*  71 */         float f1, lambda_enter = 0.0F;
/*  72 */         Object object = SYNTHETIC_LOCAL_VARIABLE_4[0];
/*  73 */         r.sub((Tuple3f)target, (Tuple3f)source);
/*     */         
/*  75 */         float normSign = 1.0F;
/*  76 */         hitNormal.set(0.0F, 0.0F, 0.0F);
/*  77 */         int bit = 1;
/*     */         
/*  79 */         for (int j = 0; j < 2; j++) {
/*  80 */           for (int i = 0; i != 3; i++) {
/*  81 */             if ((sourceOutcode & bit) != 0) {
/*  82 */               float lambda = (-VectorUtil.getCoord(source, i) - VectorUtil.getCoord(aabbHalfExtent, i) * normSign) / VectorUtil.getCoord(r, i);
/*  83 */               if (lambda_enter <= lambda) {
/*  84 */                 lambda_enter = lambda;
/*  85 */                 hitNormal.set(0.0F, 0.0F, 0.0F);
/*  86 */                 VectorUtil.setCoord(hitNormal, i, normSign);
/*     */               }
/*     */             
/*  89 */             } else if ((targetOutcode & bit) != 0) {
/*  90 */               float lambda = (-VectorUtil.getCoord(source, i) - VectorUtil.getCoord(aabbHalfExtent, i) * normSign) / VectorUtil.getCoord(r, i);
/*     */               
/*  92 */               f1 = Math.min(object, lambda);
/*     */             } 
/*  94 */             bit <<= 1;
/*     */           } 
/*  96 */           normSign = -1.0F;
/*     */         } 
/*  98 */         if (lambda_enter <= f1) {
/*  99 */           SYNTHETIC_LOCAL_VARIABLE_4[0] = lambda_enter;
/* 100 */           SYNTHETIC_LOCAL_VARIABLE_5.set((Tuple3f)hitNormal);
/* 101 */           return true;
/*     */         } 
/*     */       } 
/* 104 */       return false; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean testAabbAgainstAabb2(Vector3f aabbMin1, Vector3f aabbMax1, Vector3f aabbMin2, Vector3f aabbMax2) {
/* 111 */     boolean overlap = true;
/* 112 */     overlap = (aabbMin1.x > aabbMax2.x || aabbMax1.x < aabbMin2.x) ? false : overlap;
/* 113 */     overlap = (aabbMin1.z > aabbMax2.z || aabbMax1.z < aabbMin2.z) ? false : overlap;
/* 114 */     overlap = (aabbMin1.y > aabbMax2.y || aabbMax1.y < aabbMin2.y) ? false : overlap;
/* 115 */     return overlap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean testTriangleAgainstAabb2(Vector3f[] vertices, Vector3f aabbMin, Vector3f aabbMax) {
/* 122 */     Vector3f p1 = vertices[0];
/* 123 */     Vector3f p2 = vertices[1];
/* 124 */     Vector3f p3 = vertices[2];
/*     */     
/* 126 */     if (Math.min(Math.min(p1.x, p2.x), p3.x) > aabbMax.x) return false; 
/* 127 */     if (Math.max(Math.max(p1.x, p2.x), p3.x) < aabbMin.x) return false;
/*     */     
/* 129 */     if (Math.min(Math.min(p1.z, p2.z), p3.z) > aabbMax.z) return false; 
/* 130 */     if (Math.max(Math.max(p1.z, p2.z), p3.z) < aabbMin.z) return false;
/*     */     
/* 132 */     if (Math.min(Math.min(p1.y, p2.y), p3.y) > aabbMax.y) return false; 
/* 133 */     if (Math.max(Math.max(p1.y, p2.y), p3.y) < aabbMin.y) return false;
/*     */     
/* 135 */     return true;
/*     */   }
/*     */   
/*     */   public static void transformAabb(Vector3f halfExtents, float margin, Transform t, Vector3f aabbMinOut, Vector3f aabbMaxOut) {
/* 139 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); Vector3f halfExtentsWithMargin = stack.get$javax$vecmath$Vector3f();
/* 140 */       halfExtentsWithMargin.x = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).x + SYNTHETIC_LOCAL_VARIABLE_1;
/* 141 */       halfExtentsWithMargin.y = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).y + SYNTHETIC_LOCAL_VARIABLE_1;
/* 142 */       halfExtentsWithMargin.z = ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).z + SYNTHETIC_LOCAL_VARIABLE_1;
/*     */       
/* 144 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_2).basis);
/* 145 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 147 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 149 */       Vector3f center = stack.get$javax$vecmath$Vector3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_2).origin);
/* 150 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 151 */       abs_b.getRow(0, tmp);
/* 152 */       extent.x = tmp.dot(halfExtentsWithMargin);
/* 153 */       abs_b.getRow(1, tmp);
/* 154 */       extent.y = tmp.dot(halfExtentsWithMargin);
/* 155 */       abs_b.getRow(2, tmp);
/* 156 */       extent.z = tmp.dot(halfExtentsWithMargin);
/*     */       
/* 158 */       SYNTHETIC_LOCAL_VARIABLE_3.sub((Tuple3f)center, (Tuple3f)extent);
/* 159 */       SYNTHETIC_LOCAL_VARIABLE_4.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 160 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   } public static void transformAabb(Vector3f localAabbMin, Vector3f localAabbMax, float margin, Transform trans, Vector3f aabbMinOut, Vector3f aabbMaxOut) {
/* 163 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Matrix3f(); assert ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).x <= ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1).x;
/* 164 */       assert ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).y <= ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1).y;
/* 165 */       assert ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_0).z <= ((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1).z;
/*     */       
/* 167 */       Vector3f localHalfExtents = stack.get$javax$vecmath$Vector3f();
/* 168 */       localHalfExtents.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/* 169 */       localHalfExtents.scale(0.5F);
/*     */       
/* 171 */       localHalfExtents.x += SYNTHETIC_LOCAL_VARIABLE_2;
/* 172 */       localHalfExtents.y += SYNTHETIC_LOCAL_VARIABLE_2;
/* 173 */       localHalfExtents.z += SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/* 175 */       Vector3f localCenter = stack.get$javax$vecmath$Vector3f();
/* 176 */       localCenter.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/* 177 */       localCenter.scale(0.5F);
/*     */       
/* 179 */       Matrix3f abs_b = stack.get$javax$vecmath$Matrix3f(((Transform)SYNTHETIC_LOCAL_VARIABLE_3).basis);
/* 180 */       MatrixUtil.absolute(abs_b);
/*     */       
/* 182 */       Vector3f center = stack.get$javax$vecmath$Vector3f(localCenter);
/* 183 */       SYNTHETIC_LOCAL_VARIABLE_3.transform(center);
/*     */       
/* 185 */       Vector3f extent = stack.get$javax$vecmath$Vector3f();
/* 186 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*     */       
/* 188 */       abs_b.getRow(0, tmp);
/* 189 */       extent.x = tmp.dot(localHalfExtents);
/* 190 */       abs_b.getRow(1, tmp);
/* 191 */       extent.y = tmp.dot(localHalfExtents);
/* 192 */       abs_b.getRow(2, tmp);
/* 193 */       extent.z = tmp.dot(localHalfExtents);
/*     */       
/* 195 */       SYNTHETIC_LOCAL_VARIABLE_4.sub((Tuple3f)center, (Tuple3f)extent);
/* 196 */       SYNTHETIC_LOCAL_VARIABLE_5.add((Tuple3f)center, (Tuple3f)extent); return; }
/* 197 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\AabbUtil2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */