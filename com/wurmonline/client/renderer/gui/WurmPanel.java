/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ 
/*    */ class WurmPanel
/*    */   extends FlexComponent
/*    */ {
/*    */   private boolean opaque;
/*    */   
/*    */   WurmPanel() {
/* 11 */     this(1, 1, true);
/*    */   }
/*    */ 
/*    */   
/*    */   WurmPanel(boolean opaque) {
/* 16 */     this(1, 1, opaque);
/*    */   }
/*    */ 
/*    */   
/*    */   WurmPanel(int w, int h, boolean opaque) {
/* 21 */     super("TODO: Spacer", 0, 0, w, h);
/* 22 */     this.opaque = opaque;
/*    */     
/* 24 */     if (!opaque)
/*    */     {
/* 26 */       this.sizeFlags = 3;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected final void renderComponent(Queue queue, float alpha) {
/* 33 */     if (this.opaque)
/* 34 */       fillRect(queue, this.r, this.g, this.b, 1.0F, this.x, this.y, this.width, this.height); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */