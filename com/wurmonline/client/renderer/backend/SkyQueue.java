/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import org.lwjgl.opengl.GL11;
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
/*    */ public class SkyQueue
/*    */   extends Queue
/*    */ {
/*    */   public SkyQueue(int numPrimitives) {
/* 20 */     super(numPrimitives, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void initializeState() {
/* 30 */     super.initializeState();
/*    */ 
/*    */     
/* 33 */     GL11.glDepthRange(1.0D, 1.0D);
/* 34 */     GL11.glDisable(2884);
/*    */   }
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
/*    */   public void restoreState() {
/* 47 */     GL11.glDepthRange(0.0D, 1.0D);
/* 48 */     GL11.glEnable(2884);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 53 */     super.restoreState();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\SkyQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */