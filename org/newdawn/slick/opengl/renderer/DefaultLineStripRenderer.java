/*    */ package org.newdawn.slick.opengl.renderer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DefaultLineStripRenderer
/*    */   implements LineStripRenderer
/*    */ {
/* 11 */   private static SGL GL = Renderer.get();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void end() {
/* 17 */     GL.glEnd();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setAntiAlias(boolean antialias) {
/* 24 */     if (antialias) {
/* 25 */       GL.glEnable(2848);
/*    */     } else {
/* 27 */       GL.glDisable(2848);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setWidth(float width) {
/* 35 */     GL.glLineWidth(width);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 42 */     GL.glBegin(3);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void vertex(float x, float y) {
/* 49 */     GL.glVertex2f(x, y);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void color(float r, float g, float b, float a) {
/* 56 */     GL.glColor4f(r, g, b, a);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\renderer\DefaultLineStripRenderer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */