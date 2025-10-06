/*    */ package com.wurmonline.client.sound;
/*    */ 
/*    */ public final class OffsetSoundSource
/*    */   implements SoundListener
/*    */ {
/*    */   private final SoundSource soundSource;
/*    */   private final float xo;
/*    */   private final float yo;
/*    */   private final float ho;
/*    */   
/*    */   public OffsetSoundSource(SoundSource aSoundSource, float aXo, float aYo, float aHo) {
/* 12 */     this.soundSource = aSoundSource;
/* 13 */     this.xo = aXo;
/* 14 */     this.yo = aYo;
/* 15 */     this.ho = aHo;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getX(float alpha) {
/* 21 */     return this.soundSource.getX(alpha) + this.xo;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getY(float alpha) {
/* 27 */     return this.soundSource.getY(alpha) + this.yo;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getH(float alpha) {
/* 33 */     return this.soundSource.getH(alpha) + this.ho;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getXDelta(float alpha) {
/* 39 */     return this.soundSource.getXDelta(alpha);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getYDelta(float alpha) {
/* 45 */     return this.soundSource.getYDelta(alpha);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getHDelta(float alpha) {
/* 51 */     return this.soundSource.getHDelta(alpha);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getXRot(float alpha) {
/* 57 */     if (this.soundSource instanceof SoundListener) {
/* 58 */       return ((SoundListener)this.soundSource).getXRot(alpha);
/*    */     }
/* 60 */     return 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getYRot(float alpha) {
/* 66 */     if (this.soundSource instanceof SoundListener) {
/* 67 */       return ((SoundListener)this.soundSource).getYRot(alpha);
/*    */     }
/* 69 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\OffsetSoundSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */