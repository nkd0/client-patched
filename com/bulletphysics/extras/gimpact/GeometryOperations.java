/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ import javax.vecmath.Vector4f;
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
/*     */ class GeometryOperations
/*     */ {
/*     */   public static final float PLANEDIREPSILON = 1.0E-7F;
/*     */   public static final float PARALELENORMALS = 1.0E-6F;
/*     */   
/*     */   public static final float CLAMP(float number, float minval, float maxval) {
/*  46 */     return (number < minval) ? minval : ((number > maxval) ? maxval : number);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void edge_plane(Vector3f e1, Vector3f e2, Vector3f normal, Vector4f plane) {
/*  53 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f planenormal = stack.get$javax$vecmath$Vector3f();
/*  54 */       planenormal.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/*  55 */       planenormal.cross(planenormal, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  56 */       planenormal.normalize();
/*     */       
/*  58 */       SYNTHETIC_LOCAL_VARIABLE_3.set((Tuple3f)planenormal);
/*  59 */       ((Vector4f)SYNTHETIC_LOCAL_VARIABLE_3).w = SYNTHETIC_LOCAL_VARIABLE_1.dot(planenormal); return; }
/*  60 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public static void closest_point_on_segment(Vector3f cp, Vector3f v, Vector3f e1, Vector3f e2) {
/*  66 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f n = stack.get$javax$vecmath$Vector3f();
/*  67 */       n.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  68 */       SYNTHETIC_LOCAL_VARIABLE_0.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  69 */       float _scalar = SYNTHETIC_LOCAL_VARIABLE_0.dot(n) / n.dot(n);
/*  70 */       if (_scalar < 0.0F) {
/*  71 */         Object object = SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       } else {
/*  73 */         Object object; if (_scalar > 1.0F)
/*  74 */         { object = SYNTHETIC_LOCAL_VARIABLE_3; }
/*     */         else
/*     */         
/*  77 */         { object.scaleAdd(_scalar, (Tuple3f)n, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2); } 
/*     */       }  return; }
/*  79 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int line_plane_collision(Vector4f plane, Vector3f vDir, Vector3f vPoint, Vector3f pout, float[] tparam, float tmin, float tmax) {
/*  87 */     float _dotdir = VectorUtil.dot3(vDir, plane);
/*     */     
/*  89 */     if (Math.abs(_dotdir) < 1.0E-7F) {
/*  90 */       tparam[0] = tmax;
/*  91 */       return 0;
/*     */     } 
/*     */     
/*  94 */     float _dis = ClipPolygon.distance_point_plane(plane, vPoint);
/*  95 */     int returnvalue = (_dis < 0.0F) ? 2 : 1;
/*  96 */     tparam[0] = -_dis / _dotdir;
/*     */     
/*  98 */     if (tparam[0] < tmin) {
/*  99 */       returnvalue = 0;
/* 100 */       tparam[0] = tmin;
/*     */     }
/* 102 */     else if (tparam[0] > tmax) {
/* 103 */       returnvalue = 0;
/* 104 */       tparam[0] = tmax;
/*     */     } 
/* 106 */     pout.scaleAdd(tparam[0], (Tuple3f)vDir, (Tuple3f)vPoint);
/* 107 */     return returnvalue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void segment_collision(Vector3f vA1, Vector3f vA2, Vector3f vB1, Vector3f vB2, Vector3f vPointA, Vector3f vPointB) {
/* 114 */     .Stack stack = .Stack.get(); try { Object object1, object2; stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Vector4f(); Vector3f AD = stack.get$javax$vecmath$Vector3f();
/* 115 */       AD.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_0);
/*     */       
/* 117 */       Vector3f BD = stack.get$javax$vecmath$Vector3f();
/* 118 */       BD.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */       
/* 120 */       Vector3f N = stack.get$javax$vecmath$Vector3f();
/* 121 */       N.cross(AD, BD);
/* 122 */       float[] tp = { N.lengthSquared() };
/*     */       
/* 124 */       Vector4f _M = stack.get$javax$vecmath$Vector4f();
/*     */       
/* 126 */       if (tp[0] < 1.1920929E-7F) {
/*     */ 
/*     */         
/* 129 */         boolean invert_b_order = false;
/* 130 */         _M.x = SYNTHETIC_LOCAL_VARIABLE_2.dot(AD);
/* 131 */         _M.y = SYNTHETIC_LOCAL_VARIABLE_3.dot(AD);
/*     */         
/* 133 */         if (_M.x > _M.y) {
/* 134 */           invert_b_order = true;
/*     */           
/* 136 */           _M.x += _M.y;
/* 137 */           _M.y = _M.x - _M.y;
/* 138 */           _M.x -= _M.y;
/*     */         } 
/* 140 */         _M.z = SYNTHETIC_LOCAL_VARIABLE_0.dot(AD);
/* 141 */         _M.w = SYNTHETIC_LOCAL_VARIABLE_1.dot(AD);
/*     */         
/* 143 */         N.x = (_M.x + _M.y) * 0.5F;
/* 144 */         N.y = (_M.z + _M.w) * 0.5F;
/*     */         
/* 146 */         if (N.x < N.y) {
/* 147 */           if (_M.y < _M.z) {
/* 148 */             object2 = invert_b_order ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_3;
/* 149 */             object1 = SYNTHETIC_LOCAL_VARIABLE_0;
/*     */           }
/* 151 */           else if (_M.y < _M.w) {
/* 152 */             object2 = invert_b_order ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_3;
/* 153 */             closest_point_on_segment((Vector3f)object1, (Vector3f)object2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_0, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*     */           } else {
/*     */             
/* 156 */             object1 = SYNTHETIC_LOCAL_VARIABLE_1;
/* 157 */             closest_point_on_segment((Vector3f)object2, (Vector3f)object1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */           }
/*     */         
/*     */         }
/* 161 */         else if (_M.w < _M.x) {
/* 162 */           object2 = invert_b_order ? SYNTHETIC_LOCAL_VARIABLE_3 : SYNTHETIC_LOCAL_VARIABLE_2;
/* 163 */           object1 = SYNTHETIC_LOCAL_VARIABLE_1;
/*     */         }
/* 165 */         else if (_M.w < _M.y) {
/* 166 */           object1 = SYNTHETIC_LOCAL_VARIABLE_1;
/* 167 */           closest_point_on_segment((Vector3f)object2, (Vector3f)object1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         } else {
/*     */           
/* 170 */           object2 = invert_b_order ? SYNTHETIC_LOCAL_VARIABLE_2 : SYNTHETIC_LOCAL_VARIABLE_3;
/* 171 */           closest_point_on_segment((Vector3f)object1, (Vector3f)object2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_0, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 177 */       N.cross(N, BD);
/* 178 */       _M.set(N.x, N.y, N.z, SYNTHETIC_LOCAL_VARIABLE_2.dot(N));
/*     */ 
/*     */       
/* 181 */       line_plane_collision(_M, AD, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_0, (Vector3f)object1, tp, 0.0F, 1.0F);
/*     */ 
/*     */       
/* 184 */       object2.sub((Tuple3f)object1, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 185 */       tp[0] = object2.dot(BD);
/* 186 */       tp[0] = tp[0] / BD.dot(BD);
/* 187 */       tp[0] = CLAMP(tp[0], 0.0F, 1.0F);
/*     */       
/* 189 */       object2.scaleAdd(tp[0], (Tuple3f)BD, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2); return; }
/* 190 */     finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Vector4f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\GeometryOperations.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */