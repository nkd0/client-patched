/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ final class TextLine
/*    */ {
/*    */   private final float r;
/*    */   private final float g;
/*    */   private final float b;
/*    */   private final String string;
/*    */   
/*    */   TextLine(float r, float g, float b, String string) {
/* 12 */     this.r = r;
/* 13 */     this.g = g;
/* 14 */     this.b = b;
/* 15 */     this.string = string;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getR() {
/* 23 */     return this.r;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getG() {
/* 31 */     return this.g;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getB() {
/* 39 */     return this.b;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   String getString() {
/* 47 */     return this.string;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TextLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */