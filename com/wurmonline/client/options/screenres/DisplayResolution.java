/*    */ package com.wurmonline.client.options.screenres;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ 
/*    */ public class DisplayResolution
/*    */   implements Comparable<DisplayResolution> {
/*    */   public final int width;
/*    */   public final int height;
/*    */   public FrameRate[] rates;
/* 12 */   final List<FrameRate> rateList = new ArrayList<>();
/*    */ 
/*    */   
/*    */   public DisplayResolution(int width, int height) {
/* 16 */     this.width = width;
/* 17 */     this.height = height;
/*    */   }
/*    */ 
/*    */   
/*    */   public FrameRate getRate(int hz) {
/* 22 */     if (this.rates != null) {
/*    */       
/* 24 */       for (FrameRate candidate : this.rates) {
/*    */         
/* 26 */         if (hz == candidate.rate)
/*    */         {
/* 28 */           return candidate;
/*    */         }
/*    */       } 
/* 31 */       return this.rates[0];
/*    */     } 
/* 33 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void addRate(int rate) {
/* 38 */     this.rateList.add(new FrameRate(rate));
/*    */   }
/*    */ 
/*    */   
/*    */   final void compile() {
/* 43 */     this.rates = this.rateList.<FrameRate>toArray(new FrameRate[this.rateList.size()]);
/* 44 */     Arrays.sort((Object[])this.rates);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 50 */     return this.width + " x " + this.height;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final int compareTo(DisplayResolution other) {
/* 59 */     return this.width * this.height - other.width * other.height;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\screenres\DisplayResolution.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */