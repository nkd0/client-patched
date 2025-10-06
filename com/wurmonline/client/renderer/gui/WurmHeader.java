/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*    */ 
/*    */ final class WurmHeader
/*    */   extends FlexComponent
/*    */ {
/*    */   private String label;
/*    */   private final boolean filledBg = false;
/* 11 */   private float rText = 1.0F;
/* 12 */   private float gText = 1.0F;
/* 13 */   private float bText = 1.0F;
/*    */ 
/*    */   
/*    */   WurmHeader(String label) {
/* 17 */     super("Header with text " + label);
/* 18 */     this.label = label;
/* 19 */     this.text = TextFont.getHeaderText();
/* 20 */     setSize(this.text.getWidth(label) + 8, this.text.getHeight());
/*    */   }
/*    */ 
/*    */   
/*    */   WurmHeader(String label, float r, float g, float b) {
/* 25 */     this(label);
/*    */     
/* 27 */     this.rText = r;
/* 28 */     this.gText = g;
/* 29 */     this.bText = b;
/*    */   }
/*    */ 
/*    */   
/*    */   void setLabel(String label) {
/* 34 */     this.label = label;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 43 */     this.text.moveTo(this.x + 4, this.y + this.text.getHeight() - this.text.getDescent());
/* 44 */     this.text.paint(queue, this.label, this.rText, this.gText, this.bText, 1.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   boolean isCenterable() {
/* 50 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */