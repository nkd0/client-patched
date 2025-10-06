/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BackBuffer
/*    */   extends Target
/*    */ {
/*    */   public int getWidth() {
/* 17 */     return WurmClientBase.getGameWindow().getWidth();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 23 */     return WurmClientBase.getGameWindow().getHeight();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean activate() {
/* 30 */     return true;
/*    */   }
/*    */   
/*    */   public void deactivate() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\BackBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */