/*    */ package com.wurmonline.client.sound.sonar.sample;
/*    */ 
/*    */ import com.wurmonline.client.sound.Sample;
/*    */ 
/*    */ public final class SonarSample
/*    */   extends Sample {
/*    */   private float[] buf;
/*    */   private final float rate;
/*    */   private final boolean music;
/* 10 */   private static final float[] emptyFloats = new float[0];
/*    */   
/*    */   public SonarSample(float[] aBuf, float aRate, boolean _music) {
/* 13 */     this.buf = aBuf;
/* 14 */     this.rate = aRate;
/* 15 */     this.music = _music;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isMusic() {
/* 21 */     return this.music;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void cleanup() {
/* 27 */     super.cleanup();
/* 28 */     this.buf = emptyFloats;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float[] getBuf() {
/* 35 */     return this.buf;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getRate() {
/* 43 */     return this.rate;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\sample\SonarSample.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */