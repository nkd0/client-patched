/*    */ package com.bulletphysics.extras.gimpact;
/*    */ 
/*    */ import com.bulletphysics.collision.shapes.BU_Simplex1to4;
/*    */ import javax.vecmath.Tuple3f;
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class TetrahedronShapeEx
/*    */   extends BU_Simplex1to4
/*    */ {
/*    */   public TetrahedronShapeEx() {
/* 42 */     for (int i = 0; i < this.numVertices; i++) {
/* 43 */       this.vertices[i] = new Vector3f();
/*    */     }
/*    */   }
/*    */   
/*    */   public void setVertices(Vector3f v0, Vector3f v1, Vector3f v2, Vector3f v3) {
/* 48 */     this.vertices[0].set((Tuple3f)v0);
/* 49 */     this.vertices[1].set((Tuple3f)v1);
/* 50 */     this.vertices[2].set((Tuple3f)v2);
/* 51 */     this.vertices[3].set((Tuple3f)v3);
/* 52 */     recalcLocalAabb();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\TetrahedronShapeEx.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */