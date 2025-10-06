/*     */ package com.bulletphysics.linearmath;
/*     */ 
/*     */ import com.bulletphysics.;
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
/*     */ public abstract class IDebugDraw
/*     */ {
/*     */   public abstract void drawLine(Vector3f paramVector3f1, Vector3f paramVector3f2, Vector3f paramVector3f3);
/*     */   
/*     */   public void drawTriangle(Vector3f v0, Vector3f v1, Vector3f v2, Vector3f n0, Vector3f n1, Vector3f n2, Vector3f color, float alpha) {
/*  50 */     drawTriangle(v0, v1, v2, color, alpha);
/*     */   }
/*     */   
/*     */   public void drawTriangle(Vector3f v0, Vector3f v1, Vector3f v2, Vector3f color, float alpha) {
/*  54 */     drawLine(v0, v1, color);
/*  55 */     drawLine(v1, v2, color);
/*  56 */     drawLine(v2, v0, color);
/*     */   }
/*     */   
/*     */   public abstract void drawContactPoint(Vector3f paramVector3f1, Vector3f paramVector3f2, float paramFloat, int paramInt, Vector3f paramVector3f3);
/*     */   
/*     */   public abstract void reportErrorWarning(String paramString);
/*     */   
/*     */   public abstract void draw3dText(Vector3f paramVector3f, String paramString);
/*     */   
/*     */   public abstract void setDebugMode(int paramInt);
/*     */   
/*     */   public abstract int getDebugMode();
/*     */   
/*     */   public void drawAabb(Vector3f from, Vector3f to, Vector3f color) {
/*  70 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f halfExtents = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  71 */       halfExtents.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  72 */       halfExtents.scale(0.5F);
/*     */       
/*  74 */       Vector3f center = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  75 */       center.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1);
/*  76 */       center.scale(0.5F);
/*     */ 
/*     */ 
/*     */       
/*  80 */       Vector3f edgecoord = stack.get$javax$vecmath$Vector3f();
/*  81 */       edgecoord.set(1.0F, 1.0F, 1.0F);
/*  82 */       Vector3f pa = stack.get$javax$vecmath$Vector3f(), pb = stack.get$javax$vecmath$Vector3f();
/*  83 */       for (int i = 0; i < 4; i++) {
/*  84 */         for (int j = 0; j < 3; j++) {
/*  85 */           pa.set(edgecoord.x * halfExtents.x, edgecoord.y * halfExtents.y, edgecoord.z * halfExtents.z);
/*  86 */           pa.add((Tuple3f)center);
/*     */           
/*  88 */           int othercoord = j % 3;
/*     */           
/*  90 */           VectorUtil.mulCoord(edgecoord, othercoord, -1.0F);
/*  91 */           pb.set(edgecoord.x * halfExtents.x, edgecoord.y * halfExtents.y, edgecoord.z * halfExtents.z);
/*  92 */           pb.add((Tuple3f)center);
/*     */           
/*  94 */           drawLine(pa, pb, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*     */         } 
/*  96 */         edgecoord.set(-1.0F, -1.0F, -1.0F);
/*  97 */         if (i < 3)
/*  98 */           VectorUtil.mulCoord(edgecoord, i, -1.0F); 
/*     */       }  return; }
/*     */     finally
/* 101 */     { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\IDebugDraw.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */