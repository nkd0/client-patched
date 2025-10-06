/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import com.wurmonline.client.util.BufferUtil;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WaterTextureQueue
/*    */   extends Queue
/*    */ {
/*    */   private final boolean isSky;
/*    */   
/*    */   public WaterTextureQueue(int numPrimitives, boolean sky, boolean sort) {
/* 28 */     super(numPrimitives, sort);
/*    */     
/* 30 */     this.isSky = sky;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void initializeState() {
/* 36 */     super.initializeState();
/*    */ 
/*    */     
/* 39 */     if (!isModern()) {
/*    */       
/* 41 */       GL11.glMatrixMode(5888);
/* 42 */       GL11.glLoadMatrix(this.view.getBuffer());
/*    */       
/* 44 */       GL11.glClipPlane(12288, BufferUtil.wrap(0.0D, 1.0D, 0.0D, 0.0D));
/* 45 */       GL11.glEnable(12288);
/*    */       
/* 47 */       GL11.glLoadIdentity();
/*    */     } 
/* 49 */     if (this.isSky) {
/*    */ 
/*    */       
/* 52 */       GL11.glDepthRange(1.0D, 1.0D);
/* 53 */       GL11.glDisable(2884);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void restoreState() {
/* 60 */     if (this.isSky) {
/*    */ 
/*    */       
/* 63 */       GL11.glDepthRange(0.0D, 1.0D);
/* 64 */       GL11.glEnable(2884);
/*    */     } 
/*    */ 
/*    */     
/* 68 */     if (!isModern()) {
/* 69 */       GL11.glDisable(12288);
/*    */     }
/* 71 */     super.restoreState();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\WaterTextureQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */