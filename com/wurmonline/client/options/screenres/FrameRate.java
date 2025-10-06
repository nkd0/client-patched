/*    */ package com.wurmonline.client.options.screenres;
/*    */ 
/*    */ 
/*    */ public class FrameRate
/*    */   implements Comparable<FrameRate>
/*    */ {
/*    */   public final int rate;
/*    */   
/*    */   FrameRate(int rate) {
/* 10 */     this.rate = rate;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final String toString() {
/* 16 */     return this.rate + " hz";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final int compareTo(FrameRate other) {
/* 25 */     return other.rate - this.rate;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\screenres\FrameRate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */