/*    */ package com.bulletphysics.collision.broadphase;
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
/*    */ public enum DispatchFunc
/*    */ {
/* 32 */   DISPATCH_DISCRETE(1),
/* 33 */   DISPATCH_CONTINUOUS(2);
/*    */   
/*    */   private int value;
/*    */   
/*    */   DispatchFunc(int value) {
/* 38 */     this.value = value;
/*    */   }
/*    */   
/*    */   public int getValue() {
/* 42 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\DispatchFunc.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */