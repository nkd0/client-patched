/*    */ package com.wurmonline.client.util;
/*    */ 
/*    */ import java.nio.ShortBuffer;
/*    */ 
/*    */ public class SharedShortBuffer
/*    */ {
/*    */   public ShortBuffer buffer;
/*  8 */   private int refCount = 0;
/*    */ 
/*    */   
/*    */   public SharedShortBuffer(ShortBuffer buffer) {
/* 12 */     this.buffer = buffer;
/* 13 */     this.refCount = 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void reference() {
/* 18 */     if (this.refCount > 0) {
/* 19 */       this.refCount++;
/*    */     }
/*    */   }
/*    */   
/*    */   public final void release() {
/* 24 */     if (--this.refCount == 0) {
/*    */       
/* 26 */       if (this.buffer != null)
/* 27 */         BufferUtil.deallocate(this.buffer); 
/* 28 */       this.buffer = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public final int getRefCount() {
/* 34 */     return this.refCount;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\SharedShortBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */