/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ public class HudQueue
/*    */   extends Queue
/*    */ {
/*    */   public HudQueue(int numPrimitives) {
/* 11 */     super(numPrimitives, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void initializeState() {
/* 17 */     super.initializeState();
/*    */ 
/*    */     
/* 20 */     GL11.glDepthRange(0.0D, 0.0D);
/* 21 */     GL11.glDisable(2884);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void restoreState() {
/* 28 */     GL11.glDepthRange(0.0D, 1.0D);
/* 29 */     GL11.glEnable(2884);
/*    */     
/* 31 */     super.restoreState();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HudQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */