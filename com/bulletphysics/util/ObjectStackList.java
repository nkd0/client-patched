/*    */ package com.bulletphysics.util;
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
/*    */ public class ObjectStackList<T>
/*    */   extends StackList<T>
/*    */ {
/*    */   private Class<T> cls;
/*    */   
/*    */   public ObjectStackList(Class<T> cls) {
/* 36 */     super(false);
/* 37 */     this.cls = cls;
/*    */   }
/*    */ 
/*    */   
/*    */   protected T create() {
/*    */     try {
/* 43 */       return this.cls.newInstance();
/*    */     }
/* 45 */     catch (InstantiationException e) {
/* 46 */       throw new IllegalStateException(e);
/*    */     }
/* 48 */     catch (IllegalAccessException e) {
/* 49 */       throw new IllegalStateException(e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void copy(T dest, T src) {
/* 55 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysic\\util\ObjectStackList.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */