/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WaystonePointerData
/*    */ {
/*    */   private boolean pointer;
/*    */   private boolean arrow;
/*    */   private boolean gemRed;
/*    */   private boolean gemBlue;
/*    */   private boolean gemGreen;
/*    */   private String village;
/*    */   private int distance;
/*    */   
/*    */   WaystonePointerData(boolean pointer, boolean arrow, boolean gemRed, boolean gemBlue, boolean gemGreen, String village, int distance) {
/* 21 */     this.pointer = pointer;
/* 22 */     this.arrow = arrow;
/* 23 */     this.gemRed = gemRed;
/* 24 */     this.gemBlue = gemBlue;
/* 25 */     this.gemGreen = gemGreen;
/* 26 */     this.village = village;
/* 27 */     this.distance = distance;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean getPointer() {
/* 32 */     return this.pointer;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean getArrow() {
/* 37 */     return this.arrow;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean getGemRed() {
/* 42 */     return this.gemRed;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean getGemBlue() {
/* 47 */     return this.gemBlue;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean getGemGreen() {
/* 52 */     return this.gemGreen;
/*    */   }
/*    */ 
/*    */   
/*    */   String getVillage() {
/* 57 */     return this.village;
/*    */   }
/*    */ 
/*    */   
/*    */   int getDistance() {
/* 62 */     return this.distance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\WaystonePointerData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */