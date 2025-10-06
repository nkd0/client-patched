/*     */ package com.bulletphysics.collision.narrowphase;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.ConvexShape;
/*     */ import com.bulletphysics.linearmath.MatrixUtil;
/*     */ import com.bulletphysics.linearmath.QuaternionUtil;
/*     */ import com.bulletphysics.linearmath.Transform;
/*     */ import com.bulletphysics.util.ArrayPool;
/*     */ import com.bulletphysics.util.ObjectStackList;
/*     */ import java.util.Arrays;
/*     */ import javax.vecmath.Matrix3f;
/*     */ import javax.vecmath.Quat4f;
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
/*     */ public class GjkEpaSolver
/*     */ {
/*  52 */   protected final ArrayPool<float[]> floatArrays = ArrayPool.get(float.class);
/*     */   
/*  54 */   protected final ObjectStackList<Mkv> stackMkv = new ObjectStackList(Mkv.class);
/*  55 */   protected final ObjectStackList<He> stackHe = new ObjectStackList(He.class);
/*  56 */   protected final ObjectStackList<Face> stackFace = new ObjectStackList(Face.class); private static final float cstInf = 3.4028235E38F; private static final float cstPi = 3.1415927F; private static final float cst2Pi = 6.2831855F; private static final int GJK_maxiterations = 128; private static final int GJK_hashsize = 64;
/*     */   
/*     */   protected void pushStack() {
/*  59 */     this.stackMkv.push();
/*  60 */     this.stackHe.push();
/*  61 */     this.stackFace.push();
/*     */   }
/*     */   private static final int GJK_hashmask = 63; private static final float GJK_insimplex_eps = 1.0E-4F; private static final float GJK_sqinsimplex_eps = 9.999999E-9F; private static final int EPA_maxiterations = 256; private static final float EPA_inface_eps = 0.01F; private static final float EPA_accuracy = 0.001F;
/*     */   protected void popStack() {
/*  65 */     this.stackMkv.pop();
/*  66 */     this.stackHe.pop();
/*  67 */     this.stackFace.pop();
/*     */   }
/*     */   
/*     */   public enum ResultsStatus {
/*  71 */     Separated,
/*  72 */     Penetrating,
/*  73 */     GJK_Failed,
/*  74 */     EPA_Failed;
/*     */   }
/*     */   
/*     */   public static class Results {
/*     */     public GjkEpaSolver.ResultsStatus status;
/*  79 */     public final Vector3f[] witnesses = new Vector3f[] { new Vector3f(), new Vector3f() };
/*  80 */     public final Vector3f normal = new Vector3f();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float depth;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int epa_iterations;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int gjk_iterations;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Mkv
/*     */   {
/* 103 */     public final Vector3f w = new Vector3f();
/* 104 */     public final Vector3f r = new Vector3f();
/*     */     
/*     */     public void set(Mkv m) {
/* 107 */       this.w.set((Tuple3f)m.w);
/* 108 */       this.r.set((Tuple3f)m.r);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class He {
/* 113 */     public final Vector3f v = new Vector3f();
/*     */ 
/*     */     
/*     */     public He n;
/*     */   }
/*     */ 
/*     */   
/*     */   protected class GJK
/*     */   {
/* 122 */     public final GjkEpaSolver.He[] table = new GjkEpaSolver.He[64];
/* 123 */     public final Matrix3f[] wrotations = new Matrix3f[] { new Matrix3f(), new Matrix3f() };
/* 124 */     public final Vector3f[] positions = new Vector3f[] { new Vector3f(), new Vector3f() };
/* 125 */     public final ConvexShape[] shapes = new ConvexShape[2];
/* 126 */     public final GjkEpaSolver.Mkv[] simplex = new GjkEpaSolver.Mkv[5];
/* 127 */     public final Vector3f ray = new Vector3f();
/*     */     public int order;
/*     */     public int iterations;
/*     */     public float margin;
/*     */     public boolean failed;
/*     */     
/*     */     public GJK() {
/* 134 */       for (int i = 0; i < this.simplex.length; ) { this.simplex[i] = new GjkEpaSolver.Mkv(); i++; }  } public GJK(Matrix3f wrot0, Vector3f pos0, ConvexShape shape0, Matrix3f wrot1, Vector3f pos1, ConvexShape shape1, float pmargin) { for (int i = 0; i < this.simplex.length; ) { this.simplex[i] = new GjkEpaSolver.Mkv(); i++; }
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
/* 150 */       init(wrot0, pos0, shape0, wrot1, pos1, shape1, pmargin); }
/*     */     
/*     */     public GJK(Matrix3f wrot0, Vector3f pos0, ConvexShape shape0, Matrix3f wrot1, Vector3f pos1, ConvexShape shape1) {
/*     */       this(wrot0, pos0, shape0, wrot1, pos1, shape1, 0.0F);
/*     */     }
/*     */     
/*     */     public void init(Matrix3f wrot0, Vector3f pos0, ConvexShape shape0, Matrix3f wrot1, Vector3f pos1, ConvexShape shape1, float pmargin) {
/* 157 */       GjkEpaSolver.this.pushStack();
/* 158 */       this.wrotations[0].set(wrot0);
/* 159 */       this.positions[0].set((Tuple3f)pos0);
/* 160 */       this.shapes[0] = shape0;
/* 161 */       this.wrotations[1].set(wrot1);
/* 162 */       this.positions[1].set((Tuple3f)pos1);
/* 163 */       this.shapes[1] = shape1;
/*     */ 
/*     */       
/* 166 */       this.margin = pmargin;
/* 167 */       this.failed = false;
/*     */     }
/*     */     
/*     */     public void destroy() {
/* 171 */       GjkEpaSolver.this.popStack();
/*     */     }
/*     */ 
/*     */     
/*     */     public int Hash(Vector3f v) {
/* 176 */       int h = (int)(v.x * 15461.0F) ^ (int)(v.y * 83003.0F) ^ (int)(v.z * 15473.0F);
/* 177 */       return h * 169639 & 0x3F;
/*     */     }
/*     */     
/*     */     public Vector3f LocalSupport(Vector3f d, int i, Vector3f out) {
/* 181 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 182 */         MatrixUtil.transposeTransform(tmp, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, this.wrotations[SYNTHETIC_LOCAL_VARIABLE_2]);
/*     */         
/* 184 */         this.shapes[SYNTHETIC_LOCAL_VARIABLE_2].localGetSupportingVertex(tmp, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 185 */         this.wrotations[SYNTHETIC_LOCAL_VARIABLE_2].transform((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 186 */         SYNTHETIC_LOCAL_VARIABLE_3.add((Tuple3f)this.positions[SYNTHETIC_LOCAL_VARIABLE_2]);
/*     */         
/* 188 */         return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     public void Support(Vector3f d, GjkEpaSolver.Mkv v) {
/* 192 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).r.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*     */         
/* 194 */         Vector3f tmp1 = LocalSupport((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, 0, stack.get$javax$vecmath$Vector3f());
/*     */         
/* 196 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 197 */         tmp.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 198 */         tmp.negate();
/* 199 */         Vector3f tmp2 = LocalSupport(tmp, 1, stack.get$javax$vecmath$Vector3f());
/*     */         
/* 201 */         ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w.sub((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 202 */         ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w.scaleAdd(this.margin, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w); return; }
/* 203 */       finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     } public boolean FetchSupport() {
/* 206 */       int h = Hash(this.ray);
/* 207 */       GjkEpaSolver.He e = this.table[h];
/* 208 */       while (e != null) {
/* 209 */         if (e.v.equals((Tuple3f)this.ray)) {
/* 210 */           this.order--;
/* 211 */           return false;
/*     */         } 
/*     */         
/* 214 */         e = e.n;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 219 */       e = (GjkEpaSolver.He)GjkEpaSolver.this.stackHe.get();
/* 220 */       e.v.set((Tuple3f)this.ray);
/* 221 */       e.n = this.table[h];
/* 222 */       this.table[h] = e;
/* 223 */       Support(this.ray, this.simplex[++this.order]);
/* 224 */       return (this.ray.dot((this.simplex[this.order]).w) > 0.0F);
/*     */     }
/*     */     
/*     */     public boolean SolveSimplex2(Vector3f ao, Vector3f ab) {
/* 228 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); if (SYNTHETIC_LOCAL_VARIABLE_2.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) >= 0.0F) {
/* 229 */           Vector3f cabo = stack.get$javax$vecmath$Vector3f();
/* 230 */           cabo.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 231 */           if (cabo.lengthSquared() > 9.999999E-9F) {
/* 232 */             this.ray.cross(cabo, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */           } else {
/*     */             
/* 235 */             return true;
/*     */           } 
/*     */         } else {
/*     */           
/* 239 */           this.order = 0;
/* 240 */           this.simplex[0].set(this.simplex[1]);
/* 241 */           this.ray.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*     */         } 
/* 243 */         return false; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     
/*     */     public boolean SolveSimplex3(Vector3f ao, Vector3f ab, Vector3f ac) {
/* 248 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 249 */         tmp.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 250 */         return SolveSimplex3a((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, tmp); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean SolveSimplex3a(Vector3f ao, Vector3f ab, Vector3f ac, Vector3f cabc) {
/* 256 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 257 */         tmp.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */         
/* 259 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 260 */         tmp2.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         
/* 262 */         if (tmp.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) < -1.0E-4F) {
/* 263 */           this.order = 1;
/* 264 */           this.simplex[0].set(this.simplex[1]);
/* 265 */           this.simplex[1].set(this.simplex[2]);
/* 266 */           return SolveSimplex2((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */         } 
/* 268 */         if (tmp2.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) > 1.0E-4F) {
/* 269 */           this.order = 1;
/* 270 */           this.simplex[1].set(this.simplex[2]);
/* 271 */           return SolveSimplex2((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         } 
/*     */         
/* 274 */         float d = SYNTHETIC_LOCAL_VARIABLE_4.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 275 */         if (Math.abs(d) > 1.0E-4F) {
/* 276 */           if (d > 0.0F) {
/* 277 */             this.ray.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */           } else {
/*     */             
/* 280 */             this.ray.negate((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */             
/* 282 */             GjkEpaSolver.Mkv swapTmp = new GjkEpaSolver.Mkv();
/* 283 */             swapTmp.set(this.simplex[0]);
/* 284 */             this.simplex[0].set(this.simplex[1]);
/* 285 */             this.simplex[1].set(swapTmp);
/*     */           } 
/* 287 */           return false;
/*     */         } 
/*     */         
/* 290 */         return true; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean SolveSimplex4(Vector3f ao, Vector3f ab, Vector3f ac, Vector3f ad) {
/* 298 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f crs = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 300 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 301 */         tmp.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         
/* 303 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 304 */         tmp2.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*     */         
/* 306 */         Vector3f tmp3 = stack.get$javax$vecmath$Vector3f();
/* 307 */         tmp3.cross((Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*     */         
/* 309 */         if (tmp.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) > 1.0E-4F) {
/* 310 */           crs.set((Tuple3f)tmp);
/* 311 */           this.order = 2;
/* 312 */           this.simplex[0].set(this.simplex[1]);
/* 313 */           this.simplex[1].set(this.simplex[2]);
/* 314 */           this.simplex[2].set(this.simplex[3]);
/* 315 */           return SolveSimplex3a((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, crs);
/*     */         } 
/* 317 */         if (tmp2.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) > 1.0E-4F) {
/* 318 */           crs.set((Tuple3f)tmp2);
/* 319 */           this.order = 2;
/* 320 */           this.simplex[2].set(this.simplex[3]);
/* 321 */           return SolveSimplex3a((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, crs);
/*     */         } 
/* 323 */         if (tmp3.dot((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1) > 1.0E-4F) {
/* 324 */           crs.set((Tuple3f)tmp3);
/* 325 */           this.order = 2;
/* 326 */           this.simplex[1].set(this.simplex[0]);
/* 327 */           this.simplex[0].set(this.simplex[2]);
/* 328 */           this.simplex[2].set(this.simplex[3]);
/* 329 */           return SolveSimplex3a((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, crs);
/*     */         } 
/*     */         
/* 332 */         return true; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     
/*     */     public boolean SearchOrigin() {
/* 337 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 338 */         tmp.set(1.0F, 0.0F, 0.0F);
/* 339 */         return SearchOrigin(tmp); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     public boolean SearchOrigin(Vector3f initray) {
/* 343 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 344 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 345 */         Vector3f tmp3 = stack.get$javax$vecmath$Vector3f();
/* 346 */         Vector3f tmp4 = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 348 */         this.iterations = 0;
/* 349 */         this.order = -1;
/* 350 */         this.failed = false;
/* 351 */         this.ray.set((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 352 */         this.ray.normalize();
/*     */         
/* 354 */         Arrays.fill((Object[])this.table, (Object)null);
/*     */         
/* 356 */         FetchSupport();
/* 357 */         this.ray.negate((Tuple3f)(this.simplex[0]).w);
/* 358 */         for (; this.iterations < 128; this.iterations++) {
/* 359 */           float rl = this.ray.length();
/* 360 */           this.ray.scale(1.0F / ((rl > 0.0F) ? rl : 1.0F));
/* 361 */           if (FetchSupport()) {
/* 362 */             boolean found = false;
/* 363 */             switch (this.order) {
/*     */               case 1:
/* 365 */                 tmp1.negate((Tuple3f)(this.simplex[1]).w);
/* 366 */                 tmp2.sub((Tuple3f)(this.simplex[0]).w, (Tuple3f)(this.simplex[1]).w);
/* 367 */                 found = SolveSimplex2(tmp1, tmp2);
/*     */                 break;
/*     */               
/*     */               case 2:
/* 371 */                 tmp1.negate((Tuple3f)(this.simplex[2]).w);
/* 372 */                 tmp2.sub((Tuple3f)(this.simplex[1]).w, (Tuple3f)(this.simplex[2]).w);
/* 373 */                 tmp3.sub((Tuple3f)(this.simplex[0]).w, (Tuple3f)(this.simplex[2]).w);
/* 374 */                 found = SolveSimplex3(tmp1, tmp2, tmp3);
/*     */                 break;
/*     */               
/*     */               case 3:
/* 378 */                 tmp1.negate((Tuple3f)(this.simplex[3]).w);
/* 379 */                 tmp2.sub((Tuple3f)(this.simplex[2]).w, (Tuple3f)(this.simplex[3]).w);
/* 380 */                 tmp3.sub((Tuple3f)(this.simplex[1]).w, (Tuple3f)(this.simplex[3]).w);
/* 381 */                 tmp4.sub((Tuple3f)(this.simplex[0]).w, (Tuple3f)(this.simplex[3]).w);
/* 382 */                 found = SolveSimplex4(tmp1, tmp2, tmp3, tmp4);
/*     */                 break;
/*     */             } 
/*     */             
/* 386 */             if (found) {
/* 387 */               return true;
/*     */             }
/*     */           } else {
/*     */             
/* 391 */             return false;
/*     */           } 
/*     */         } 
/* 394 */         this.failed = true;
/* 395 */         return false; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     public boolean EncloseOrigin() {
/* 399 */       .Stack stack = .Stack.get(); try { Vector3f ab, n, b[]; float[] m; Quat4f tmpQuat; Matrix3f r; Vector3f w; stack.push$javax$vecmath$Vector3f(); stack.push$javax$vecmath$Quat4f(); stack.push$javax$vecmath$Matrix3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 400 */         Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 401 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 403 */         switch (this.order) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/* 409 */             ab = stack.get$javax$vecmath$Vector3f();
/* 410 */             ab.sub((Tuple3f)(this.simplex[1]).w, (Tuple3f)(this.simplex[0]).w);
/*     */             
/* 412 */             b = new Vector3f[] { stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f() };
/* 413 */             b[0].set(1.0F, 0.0F, 0.0F);
/* 414 */             b[1].set(0.0F, 1.0F, 0.0F);
/* 415 */             b[2].set(0.0F, 0.0F, 1.0F);
/*     */             
/* 417 */             b[0].cross(ab, b[0]);
/* 418 */             b[1].cross(ab, b[1]);
/* 419 */             b[2].cross(ab, b[2]);
/*     */             
/* 421 */             m = new float[] { b[0].lengthSquared(), b[1].lengthSquared(), b[2].lengthSquared() };
/*     */             
/* 423 */             tmpQuat = stack.get$javax$vecmath$Quat4f();
/* 424 */             tmp.normalize(ab);
/* 425 */             QuaternionUtil.setRotation(tmpQuat, tmp, 2.0943952F);
/*     */             
/* 427 */             r = stack.get$javax$vecmath$Matrix3f();
/* 428 */             MatrixUtil.setRotation(r, tmpQuat);
/*     */             
/* 430 */             w = stack.get$javax$vecmath$Vector3f();
/* 431 */             w.set((Tuple3f)b[(m[0] > m[1]) ? ((m[0] > m[2]) ? 0 : 2) : ((m[1] > m[2]) ? 1 : 2)]);
/*     */             
/* 433 */             tmp.normalize(w);
/* 434 */             Support(tmp, this.simplex[4]); r.transform((Tuple3f)w);
/* 435 */             tmp.normalize(w);
/* 436 */             Support(tmp, this.simplex[2]); r.transform((Tuple3f)w);
/* 437 */             tmp.normalize(w);
/* 438 */             Support(tmp, this.simplex[3]); r.transform((Tuple3f)w);
/* 439 */             this.order = 4;
/* 440 */             return true;
/*     */ 
/*     */           
/*     */           case 2:
/* 444 */             tmp1.sub((Tuple3f)(this.simplex[1]).w, (Tuple3f)(this.simplex[0]).w);
/* 445 */             tmp2.sub((Tuple3f)(this.simplex[2]).w, (Tuple3f)(this.simplex[0]).w);
/* 446 */             n = stack.get$javax$vecmath$Vector3f();
/* 447 */             n.cross(tmp1, tmp2);
/* 448 */             n.normalize();
/*     */             
/* 450 */             Support(n, this.simplex[3]);
/*     */             
/* 452 */             tmp.negate((Tuple3f)n);
/* 453 */             Support(tmp, this.simplex[4]);
/* 454 */             this.order = 4;
/* 455 */             return true;
/*     */ 
/*     */           
/*     */           case 3:
/* 459 */             return true;
/*     */           
/*     */           case 4:
/* 462 */             return true;
/*     */         } 
/* 464 */         return false; } finally { stack.pop$javax$vecmath$Vector3f(); stack.pop$javax$vecmath$Quat4f(); stack.pop$javax$vecmath$Matrix3f(); }
/*     */     
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 471 */   private static int[] mod3 = new int[] { 0, 1, 2, 0, 1 };
/*     */   
/* 473 */   private static final int[][] tetrahedron_fidx = new int[][] { { 2, 1, 0 }, { 3, 0, 1 }, { 3, 1, 2 }, { 3, 2, 0 } };
/* 474 */   private static final int[][] tetrahedron_eidx = new int[][] { { 0, 0, 2, 1 }, { 0, 1, 1, 1 }, { 0, 2, 3, 1 }, { 1, 0, 3, 2 }, { 2, 0, 1, 2 }, { 3, 0, 2, 2 } };
/*     */   
/* 476 */   private static final int[][] hexahedron_fidx = new int[][] { { 2, 0, 4 }, { 4, 1, 2 }, { 1, 4, 0 }, { 0, 3, 1 }, { 0, 2, 3 }, { 1, 3, 2 } };
/* 477 */   private static final int[][] hexahedron_eidx = new int[][] { { 0, 0, 4, 0 }, { 0, 1, 2, 1 }, { 0, 2, 1, 2 }, { 1, 1, 5, 2 }, { 1, 0, 2, 0 }, { 2, 2, 3, 2 }, { 3, 1, 5, 0 }, { 3, 0, 4, 2 }, { 5, 1, 4, 1 } };
/*     */   
/*     */   public static class Face {
/* 480 */     public final GjkEpaSolver.Mkv[] v = new GjkEpaSolver.Mkv[3];
/* 481 */     public final Face[] f = new Face[3];
/* 482 */     public final int[] e = new int[3];
/* 483 */     public final Vector3f n = new Vector3f();
/*     */     
/*     */     public float d;
/*     */     
/*     */     public int mark;
/*     */     public Face prev;
/*     */     public Face next;
/*     */   }
/*     */   
/*     */   protected class EPA
/*     */   {
/*     */     public GjkEpaSolver.GJK gjk;
/*     */     public GjkEpaSolver.Face root;
/*     */     public int nfaces;
/*     */     public int iterations;
/* 498 */     public final Vector3f[][] features = new Vector3f[2][3];
/* 499 */     public final Vector3f[] nearest = new Vector3f[] { new Vector3f(), new Vector3f() };
/* 500 */     public final Vector3f normal = new Vector3f();
/*     */     public float depth;
/*     */     public boolean failed;
/*     */     
/*     */     public EPA(GjkEpaSolver.GJK pgjk) {
/* 505 */       for (int i = 0; i < this.features.length; i++) {
/* 506 */         for (int j = 0; j < (this.features[i]).length; j++) {
/* 507 */           this.features[i][j] = new Vector3f();
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 513 */       this.gjk = pgjk;
/*     */     }
/*     */ 
/*     */     
/*     */     public Vector3f GetCoordinates(GjkEpaSolver.Face face, Vector3f out) {
/* 518 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/* 519 */         Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 520 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 522 */         Vector3f o = stack.get$javax$vecmath$Vector3f();
/* 523 */         o.scale(-((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).d, (Tuple3f)((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).n);
/*     */         
/* 525 */         float[] a = (float[])GjkEpaSolver.this.floatArrays.getFixed(3);
/*     */         
/* 527 */         tmp1.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[0]).w, (Tuple3f)o);
/* 528 */         tmp2.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[1]).w, (Tuple3f)o);
/* 529 */         tmp.cross(tmp1, tmp2);
/* 530 */         a[0] = tmp.length();
/*     */         
/* 532 */         tmp1.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[1]).w, (Tuple3f)o);
/* 533 */         tmp2.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[2]).w, (Tuple3f)o);
/* 534 */         tmp.cross(tmp1, tmp2);
/* 535 */         a[1] = tmp.length();
/*     */         
/* 537 */         tmp1.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[2]).w, (Tuple3f)o);
/* 538 */         tmp2.sub((Tuple3f)(((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[0]).w, (Tuple3f)o);
/* 539 */         tmp.cross(tmp1, tmp2);
/* 540 */         a[2] = tmp.length();
/*     */         
/* 542 */         float sm = a[0] + a[1] + a[2];
/*     */         
/* 544 */         SYNTHETIC_LOCAL_VARIABLE_2.set(a[1], a[2], a[0]);
/* 545 */         SYNTHETIC_LOCAL_VARIABLE_2.scale(1.0F / ((sm > 0.0F) ? sm : 1.0F));
/*     */         
/* 547 */         GjkEpaSolver.this.floatArrays.release(a);
/*     */         
/* 549 */         return (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     public GjkEpaSolver.Face FindBest() {
/* 553 */       GjkEpaSolver.Face bf = null;
/* 554 */       if (this.root != null) {
/* 555 */         GjkEpaSolver.Face cf = this.root;
/* 556 */         float bd = Float.MAX_VALUE;
/*     */         do {
/* 558 */           if (cf.d >= bd)
/* 559 */             continue;  bd = cf.d;
/* 560 */           bf = cf;
/*     */         
/*     */         }
/* 563 */         while (null != (cf = cf.next));
/*     */       } 
/* 565 */       return bf;
/*     */     }
/*     */     
/*     */     public boolean Set(GjkEpaSolver.Face f, GjkEpaSolver.Mkv a, GjkEpaSolver.Mkv b, GjkEpaSolver.Mkv c) {
/* 569 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/* 570 */         Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/* 571 */         Vector3f tmp3 = stack.get$javax$vecmath$Vector3f();
/*     */         
/* 573 */         Vector3f nrm = stack.get$javax$vecmath$Vector3f();
/* 574 */         tmp1.sub((Tuple3f)((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_3).w, (Tuple3f)((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w);
/* 575 */         tmp2.sub((Tuple3f)((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_4).w, (Tuple3f)((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w);
/* 576 */         nrm.cross(tmp1, tmp2);
/*     */         
/* 578 */         float len = nrm.length();
/*     */         
/* 580 */         tmp1.cross(((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w, ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_3).w);
/* 581 */         tmp2.cross(((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_3).w, ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_4).w);
/* 582 */         tmp3.cross(((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_4).w, ((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w);
/*     */         
/* 584 */         boolean valid = (tmp1.dot(nrm) >= -0.01F && tmp2.dot(nrm) >= -0.01F && tmp3.dot(nrm) >= -0.01F);
/*     */ 
/*     */ 
/*     */         
/* 588 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[0] = (GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2;
/* 589 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[1] = (GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_3;
/* 590 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).v[2] = (GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_4;
/* 591 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).mark = 0;
/* 592 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).n.scale(1.0F / ((len > 0.0F) ? len : Float.MAX_VALUE), (Tuple3f)nrm);
/* 593 */         ((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).d = Math.max(0.0F, -((GjkEpaSolver.Face)SYNTHETIC_LOCAL_VARIABLE_1).n.dot(((GjkEpaSolver.Mkv)SYNTHETIC_LOCAL_VARIABLE_2).w));
/* 594 */         return valid; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */     
/*     */     public GjkEpaSolver.Face NewFace(GjkEpaSolver.Mkv a, GjkEpaSolver.Mkv b, GjkEpaSolver.Mkv c) {
/* 599 */       GjkEpaSolver.Face pf = (GjkEpaSolver.Face)GjkEpaSolver.this.stackFace.get();
/* 600 */       if (Set(pf, a, b, c)) {
/* 601 */         if (this.root != null) {
/* 602 */           this.root.prev = pf;
/*     */         }
/* 604 */         pf.prev = null;
/* 605 */         pf.next = this.root;
/* 606 */         this.root = pf;
/* 607 */         this.nfaces++;
/*     */       } else {
/*     */         
/* 610 */         pf.prev = pf.next = null;
/*     */       } 
/* 612 */       return pf;
/*     */     }
/*     */     
/*     */     public void Detach(GjkEpaSolver.Face face) {
/* 616 */       if (face.prev != null || face.next != null) {
/* 617 */         this.nfaces--;
/* 618 */         if (face == this.root) {
/* 619 */           this.root = face.next;
/* 620 */           this.root.prev = null;
/*     */         
/*     */         }
/* 623 */         else if (face.next == null) {
/* 624 */           face.prev.next = null;
/*     */         } else {
/*     */           
/* 627 */           face.prev.next = face.next;
/* 628 */           face.next.prev = face.prev;
/*     */         } 
/*     */         
/* 631 */         face.prev = face.next = null;
/*     */       } 
/*     */     }
/*     */     
/*     */     public void Link(GjkEpaSolver.Face f0, int e0, GjkEpaSolver.Face f1, int e1) {
/* 636 */       f0.f[e0] = f1; f1.e[e1] = e0;
/* 637 */       f1.f[e1] = f0; f0.e[e0] = e1;
/*     */     }
/*     */ 
/*     */     
/*     */     public GjkEpaSolver.Mkv Support(Vector3f w) {
/* 642 */       GjkEpaSolver.Mkv v = (GjkEpaSolver.Mkv)GjkEpaSolver.this.stackMkv.get();
/* 643 */       this.gjk.Support(w, v);
/* 644 */       return v;
/*     */     }
/*     */     
/*     */     public int BuildHorizon(int markid, GjkEpaSolver.Mkv w, GjkEpaSolver.Face f, int e, GjkEpaSolver.Face[] cf, GjkEpaSolver.Face[] ff) {
/* 648 */       int ne = 0;
/* 649 */       if (f.mark != markid) {
/* 650 */         int e1 = GjkEpaSolver.mod3[e + 1];
/* 651 */         if (f.n.dot(w.w) + f.d > 0.0F) {
/* 652 */           GjkEpaSolver.Face nf = NewFace(f.v[e1], f.v[e], w);
/* 653 */           Link(nf, 0, f, e);
/* 654 */           if (cf[0] != null) {
/* 655 */             Link(cf[0], 1, nf, 2);
/*     */           } else {
/*     */             
/* 658 */             ff[0] = nf;
/*     */           } 
/* 660 */           cf[0] = nf;
/* 661 */           ne = 1;
/*     */         } else {
/*     */           
/* 664 */           int e2 = GjkEpaSolver.mod3[e + 2];
/* 665 */           Detach(f);
/* 666 */           f.mark = markid;
/* 667 */           ne += BuildHorizon(markid, w, f.f[e1], f.e[e1], cf, ff);
/* 668 */           ne += BuildHorizon(markid, w, f.f[e2], f.e[e2], cf, ff);
/*     */         } 
/*     */       } 
/* 671 */       return ne;
/*     */     }
/*     */     
/*     */     public float EvaluatePD() {
/* 675 */       return EvaluatePD(0.001F);
/*     */     }
/*     */     
/*     */     public float EvaluatePD(float accuracy) {
/* 679 */       .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); GjkEpaSolver.this.pushStack();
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
/*     */          }
/*     */       
/*     */       finally
/*     */       
/*     */       { 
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
/* 821 */         stack.pop$javax$vecmath$Vector3f(); }
/*     */     
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 829 */   private GJK gjk = new GJK();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean collide(ConvexShape shape0, Transform wtrs0, ConvexShape shape1, Transform wtrs1, float radialmargin, Results results) {
/* 838 */     results.witnesses[0].set(0.0F, 0.0F, 0.0F);
/* 839 */     results.witnesses[1].set(0.0F, 0.0F, 0.0F);
/* 840 */     results.normal.set(0.0F, 0.0F, 0.0F);
/* 841 */     results.depth = 0.0F;
/* 842 */     results.status = ResultsStatus.Separated;
/* 843 */     results.epa_iterations = 0;
/* 844 */     results.gjk_iterations = 0;
/*     */     
/* 846 */     this.gjk.init(wtrs0.basis, wtrs0.origin, shape0, wtrs1.basis, wtrs1.origin, shape1, radialmargin + 0.001F);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 851 */       boolean collide = this.gjk.SearchOrigin();
/* 852 */       results.gjk_iterations = this.gjk.iterations + 1;
/* 853 */       if (collide) {
/*     */         
/* 855 */         EPA epa = new EPA(this.gjk);
/* 856 */         float pd = epa.EvaluatePD();
/* 857 */         results.epa_iterations = epa.iterations + 1;
/* 858 */         if (pd > 0.0F) {
/* 859 */           results.status = ResultsStatus.Penetrating;
/* 860 */           results.normal.set((Tuple3f)epa.normal);
/* 861 */           results.depth = pd;
/* 862 */           results.witnesses[0].set((Tuple3f)epa.nearest[0]);
/* 863 */           results.witnesses[1].set((Tuple3f)epa.nearest[1]);
/* 864 */           return true;
/*     */         } 
/*     */         
/* 867 */         if (epa.failed) {
/* 868 */           results.status = ResultsStatus.EPA_Failed;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 873 */       else if (this.gjk.failed) {
/* 874 */         results.status = ResultsStatus.GJK_Failed;
/*     */       } 
/*     */       
/* 877 */       return false;
/*     */     } finally {
/*     */       
/* 880 */       this.gjk.destroy();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\GjkEpaSolver.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */