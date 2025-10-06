/*    */ package com.wurmonline.client.renderer.terrain.sky;
/*    */ 
/*    */ import com.wurmonline.client.timing.IFloat;
/*    */ 
/*    */ final class Flames
/*    */ {
/*    */   private float rot;
/*    */   private float rot2;
/*    */   private float maxSize;
/*    */   private boolean flip;
/* 11 */   private float s = 0.0F;
/*    */   private final IFloat size;
/* 13 */   private float growSpeed = 0.0F;
/*    */ 
/*    */   
/*    */   Flames() {
/* 17 */     this.size = new IFloat(0.0F);
/* 18 */     init();
/*    */   }
/*    */ 
/*    */   
/*    */   void init() {
/* 23 */     this.growSpeed = (float)(Math.random() + Math.random() + 0.5D) * 0.01F;
/* 24 */     this.s = 0.0F;
/* 25 */     this.size.setValue(this.s);
/* 26 */     this.size.setValue(this.s);
/* 27 */     this.rot = (float)(Math.random() * 360.0D);
/* 28 */     this.rot2 = (float)(Math.random() * 40.0D) - 20.0F;
/* 29 */     this.flip = (Math.random() < 0.5D);
/* 30 */     this.maxSize = (float)(Math.random() * Math.random() + 0.5D);
/*    */   }
/*    */ 
/*    */   
/*    */   void tick() {
/* 35 */     if (this.s >= 1.0F)
/*    */     {
/* 37 */       init();
/*    */     }
/* 39 */     this.s += this.growSpeed;
/* 40 */     this.size.setValue(this.s);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getRot() {
/* 48 */     return this.rot;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getRot2() {
/* 56 */     return this.rot2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getMaxSize() {
/* 64 */     return this.maxSize;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   boolean isFlip() {
/* 72 */     return this.flip;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   IFloat getSize() {
/* 80 */     return this.size;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\Flames.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */