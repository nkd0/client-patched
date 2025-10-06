/*    */ package com.wurmonline.client.collision.advanced;
/*    */ 
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CollisionResult
/*    */ {
/* 15 */   public final Vector3f normal = new Vector3f();
/* 16 */   private Set<CollisionObject> objSet = new HashSet<>();
/*    */ 
/*    */   
/*    */   public final void addCollision(CollisionObject obj) {
/* 20 */     this.objSet.add(obj);
/*    */   }
/*    */ 
/*    */   
/*    */   public final void clearCollision() {
/* 25 */     this.objSet.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public final Set<CollisionObject> getCollisionSet() {
/* 30 */     return this.objSet;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\CollisionResult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */