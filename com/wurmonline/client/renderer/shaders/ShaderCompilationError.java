/*    */ package com.wurmonline.client.renderer.shaders;
/*    */ 
/*    */ import com.wurmonline.shared.exceptions.WurmClientException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ShaderCompilationError
/*    */   extends WurmClientException
/*    */ {
/*    */   ShaderCompilationError(String aMessage) {
/* 17 */     super(aMessage);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ShaderCompilationError(String aMessage, Throwable aCause) {
/* 26 */     super(aMessage, aCause);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\ShaderCompilationError.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */