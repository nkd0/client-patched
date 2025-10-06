/*    */ package com.wurmonline.client.sound;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Sample
/*    */ {
/*    */   private long fadeInEnd;
/*    */   private long fadeOutEnd;
/*    */   private long startedFading;
/*    */   private float fadeMillis;
/*    */   
/*    */   public final float getFadeRate() {
/* 17 */     if (this.startedFading > 0L)
/*    */     {
/* 19 */       if (this.fadeInEnd > 0L) {
/*    */         
/* 21 */         if (System.currentTimeMillis() < this.fadeInEnd) {
/* 22 */           return (float)(System.currentTimeMillis() - this.startedFading) / this.fadeMillis;
/*    */         }
/*    */ 
/*    */         
/* 26 */         this.fadeInEnd = -1L;
/* 27 */         this.fadeOutEnd = -1L;
/* 28 */         this.startedFading = 0L;
/* 29 */         this.fadeMillis = 0.0F;
/*    */       }
/* 31 */       else if (this.fadeOutEnd > 0L) {
/*    */         
/* 33 */         if (System.currentTimeMillis() < this.fadeOutEnd) {
/* 34 */           return 1.0F - (float)(System.currentTimeMillis() - this.startedFading) / this.fadeMillis;
/*    */         }
/*    */ 
/*    */         
/* 38 */         this.fadeInEnd = -1L;
/*    */ 
/*    */ 
/*    */         
/* 42 */         this.fadeMillis = 0.0F;
/* 43 */         return 0.0F;
/*    */       } 
/*    */     }
/* 46 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void startFadeIn(long millis) {
/* 51 */     this.startedFading = System.currentTimeMillis();
/* 52 */     this.fadeMillis = (float)millis;
/* 53 */     this.fadeInEnd = this.startedFading + millis;
/* 54 */     this.fadeOutEnd = -1L;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void startFadeOut(long millis) {
/* 65 */     this.startedFading = System.currentTimeMillis();
/* 66 */     this.fadeMillis = (float)millis;
/* 67 */     this.fadeOutEnd = this.startedFading + millis;
/* 68 */     this.fadeInEnd = -1L;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void cleanup() {
/* 78 */     this.fadeInEnd = -1L;
/* 79 */     this.fadeOutEnd = -1L;
/*    */     
/* 81 */     this.fadeMillis = 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final long getStartedFading() {
/* 90 */     return this.startedFading;
/*    */   }
/*    */   
/*    */   public abstract boolean isMusic();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\Sample.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */