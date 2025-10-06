/*    */ package com.wurmonline.client.startup.packs;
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
/*    */ class MultiPackException
/*    */   extends RuntimeException
/*    */ {
/*    */   private final Exception cause;
/*    */   private final boolean interrupted;
/*    */   
/*    */   public MultiPackException(String message) {
/* 20 */     this(message, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public MultiPackException(String message, Exception cause) {
/* 25 */     super(message);
/* 26 */     this.cause = cause;
/* 27 */     this.interrupted = cause instanceof InterruptedException;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void printStackTrace() {
/* 33 */     System.out.println(this);
/* 34 */     if (this.cause != null) this.cause.printStackTrace();
/*    */   
/*    */   }
/*    */   
/*    */   public boolean wasInterrupt() {
/* 39 */     return this.interrupted;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\packs\MultiPackException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */