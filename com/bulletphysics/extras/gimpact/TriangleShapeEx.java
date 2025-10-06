/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.collision.shapes.TriangleShape;
/*     */ import com.bulletphysics.linearmath.Transform;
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
/*     */ 
/*     */ public class TriangleShapeEx
/*     */   extends TriangleShape
/*     */ {
/*     */   public TriangleShapeEx() {}
/*     */   
/*     */   public TriangleShapeEx(Vector3f p0, Vector3f p1, Vector3f p2) {
/*  48 */     super(p0, p1, p2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAabb(Transform t, Vector3f aabbMin, Vector3f aabbMax) {
/*  53 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.push$javax$vecmath$Vector3f(); Vector3f tv0 = stack.get$javax$vecmath$Vector3f(this.vertices1[0]);
/*  54 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(tv0);
/*  55 */       Vector3f tv1 = stack.get$javax$vecmath$Vector3f(this.vertices1[1]);
/*  56 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(tv1);
/*  57 */       Vector3f tv2 = stack.get$javax$vecmath$Vector3f(this.vertices1[2]);
/*  58 */       SYNTHETIC_LOCAL_VARIABLE_1.transform(tv2);
/*     */       
/*  60 */       BoxCollision.AABB trianglebox = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/*  61 */       trianglebox.init(tv0, tv1, tv2, this.collisionMargin);
/*     */       
/*  63 */       SYNTHETIC_LOCAL_VARIABLE_2.set((Tuple3f)trianglebox.min);
/*  64 */       SYNTHETIC_LOCAL_VARIABLE_3.set((Tuple3f)trianglebox.max); return; }
/*  65 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public void applyTransform(Transform t) {
/*  68 */     t.transform(this.vertices1[0]);
/*  69 */     t.transform(this.vertices1[1]);
/*  70 */     t.transform(this.vertices1[2]);
/*     */   }
/*     */   
/*     */   public void buildTriPlane(Vector4f plane) {
/*  74 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  75 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  77 */       Vector3f normal = stack.get$javax$vecmath$Vector3f();
/*  78 */       tmp1.sub((Tuple3f)this.vertices1[1], (Tuple3f)this.vertices1[0]);
/*  79 */       tmp2.sub((Tuple3f)this.vertices1[2], (Tuple3f)this.vertices1[0]);
/*  80 */       normal.cross(tmp1, tmp2);
/*  81 */       normal.normalize();
/*     */       
/*  83 */       SYNTHETIC_LOCAL_VARIABLE_1.set(normal.x, normal.y, normal.z, this.vertices1[0].dot(normal)); return; }
/*  84 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   } public boolean overlap_test_conservative(TriangleShapeEx other) {
/*  87 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector4f(); float total_margin = getMargin() + SYNTHETIC_LOCAL_VARIABLE_1.getMargin();
/*     */       
/*  89 */       Vector4f plane0 = stack.get$javax$vecmath$Vector4f();
/*  90 */       buildTriPlane(plane0);
/*  91 */       Vector4f plane1 = stack.get$javax$vecmath$Vector4f();
/*  92 */       SYNTHETIC_LOCAL_VARIABLE_1.buildTriPlane(plane1);
/*     */ 
/*     */       
/*  95 */       float dis0 = ClipPolygon.distance_point_plane(plane0, ((TriangleShapeEx)SYNTHETIC_LOCAL_VARIABLE_1).vertices1[0]) - total_margin;
/*     */       
/*  97 */       float dis1 = ClipPolygon.distance_point_plane(plane0, ((TriangleShapeEx)SYNTHETIC_LOCAL_VARIABLE_1).vertices1[1]) - total_margin;
/*     */       
/*  99 */       float dis2 = ClipPolygon.distance_point_plane(plane0, ((TriangleShapeEx)SYNTHETIC_LOCAL_VARIABLE_1).vertices1[2]) - total_margin;
/*     */       
/* 101 */       if (dis0 > 0.0F && dis1 > 0.0F && dis2 > 0.0F) {
/* 102 */         return false;
/*     */       }
/* 104 */       dis0 = ClipPolygon.distance_point_plane(plane1, this.vertices1[0]) - total_margin;
/*     */       
/* 106 */       dis1 = ClipPolygon.distance_point_plane(plane1, this.vertices1[1]) - total_margin;
/*     */       
/* 108 */       dis2 = ClipPolygon.distance_point_plane(plane1, this.vertices1[2]) - total_margin;
/*     */       
/* 110 */       if (dis0 > 0.0F && dis1 > 0.0F && dis2 > 0.0F) {
/* 111 */         return false;
/*     */       }
/* 113 */       return true; } finally { stack.pop$javax$vecmath$Vector4f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\TriangleShapeEx.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */