/*    */ package com.bulletphysics.collision.shapes;
/*    */ 
/*    */ import java.io.Serializable;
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
/*    */ public class OptimizedBvhNode
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/* 38 */   public final Vector3f aabbMinOrg = new Vector3f();
/* 39 */   public final Vector3f aabbMaxOrg = new Vector3f();
/*    */   
/*    */   public int escapeIndex;
/*    */   
/*    */   public int subPart;
/*    */   
/*    */   public int triangleIndex;
/*    */   
/*    */   public void set(OptimizedBvhNode n) {
/* 48 */     this.aabbMinOrg.set((Tuple3f)n.aabbMinOrg);
/* 49 */     this.aabbMaxOrg.set((Tuple3f)n.aabbMaxOrg);
/* 50 */     this.escapeIndex = n.escapeIndex;
/* 51 */     this.subPart = n.subPart;
/* 52 */     this.triangleIndex = n.triangleIndex;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\OptimizedBvhNode.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */