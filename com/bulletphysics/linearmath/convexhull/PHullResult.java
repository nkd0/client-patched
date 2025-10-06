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
/*    */ class PHullResult
/*    */ {
/* 36 */   public int vcount = 0;
/* 37 */   public int indexCount = 0;
/* 38 */   public int faceCount = 0;
/* 39 */   public ObjectArrayList<Vector3f> vertices = null;
/* 40 */   public IntArrayList indices = new IntArrayList();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\linearmath\convexhull\PHullResult.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */