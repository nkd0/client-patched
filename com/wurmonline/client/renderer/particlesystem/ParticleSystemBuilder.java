/*    */ package com.wurmonline.client.renderer.particlesystem;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ParticleSystemBuilder
/*    */ {
/*    */   protected ParticleSystem particleSystem;
/*    */   
/*    */   public void createNewParticleSystem() {
/* 15 */     this.particleSystem = new ParticleSystem();
/* 16 */     this.particleSystem.setTexture("img.sprite.smoke");
/*    */   }
/*    */   
/*    */   public abstract void buildEmitter();
/*    */   
/*    */   public abstract void buildRenderer();
/*    */   
/*    */   public abstract void buildController();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleSystemBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */