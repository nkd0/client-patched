/*    */ package com.wurmonline.client.sound;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class FixedSoundSource
/*    */   implements SoundSource
/*    */ {
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final float h;
/*    */   
/*    */   public FixedSoundSource(float aX, float aY, float aH) {
/* 14 */     this.x = aX;
/* 15 */     this.y = aY;
/* 16 */     this.h = aH;
/*    */   }
/*    */ 
/*    */   
/*    */   public FixedSoundSource(SoundSource soundSource) {
/* 21 */     this.x = soundSource.getX(1.0F);
/* 22 */     this.y = soundSource.getY(1.0F);
/* 23 */     this.h = soundSource.getH(1.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getX(float alpha) {
/* 34 */     return this.x;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getY(float alpha) {
/* 45 */     return this.y;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getH(float alpha) {
/* 56 */     return this.h;
/*    */   }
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
/*    */   public float getXDelta(float alpha) {
/* 69 */     return 0.0F;
/*    */   }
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
/*    */   public float getYDelta(float alpha) {
/* 82 */     return 0.0F;
/*    */   }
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
/*    */   public float getHDelta(float alpha) {
/* 95 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\FixedSoundSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */