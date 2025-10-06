/*    */ package com.wurmonline.client.sound;
/*    */ 
/*    */ public class MovableSoundSource
/*    */   implements SoundSource
/*    */ {
/*    */   private float x;
/*    */   private float y;
/*    */   private float h;
/*    */   
/*    */   public MovableSoundSource() {
/* 11 */     this.x = 0.0F;
/* 12 */     this.y = 0.0F;
/* 13 */     this.h = 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public MovableSoundSource(float aX, float aY, float aH) {
/* 18 */     this.x = aX;
/* 19 */     this.y = aY;
/* 20 */     this.h = aH;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPosition(float aX, float aY, float aH) {
/* 25 */     this.x = aX;
/* 26 */     this.y = aY;
/* 27 */     this.h = aH;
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
/* 38 */     return this.x;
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
/* 49 */     return this.y;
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
/* 60 */     return this.h;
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
/* 73 */     return 0.0F;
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
/* 86 */     return 0.0F;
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
/* 99 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\MovableSoundSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */