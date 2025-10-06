/*    */ package com.bulletphysics.linearmath.convexhull;
/*    */ 
/*    */ import com.bulletphysics.util.IntArrayList;
/*    */ import com.bulletphysics.util.ObjectArrayList;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HullResult
/*    */ {
/*    */   public boolean polygons = true;
/* 45 */   public int numOutputVertices = 0;
/*    */ 
/*    */   
/* 48 */   public final ObjectArrayList<Vector3f> outputVertices = new ObjectArrayList();
/*    */ 
/*    */   
/* 51 */   public int numFaces = 0;
/*    */ 
/*    */   
/* 54 */   public int numIndices = 0;
/*    */ 
/*    */   
/* 57 */   public final IntArrayList indices = new IntArrayList();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\convexhull\HullResult.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */