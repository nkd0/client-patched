/*    */ package com.wurmonline.client.renderer.particlesystem;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParticleEmitter
/*    */ {
/* 14 */   private static final Random random = new Random();
/*    */   
/*    */   public enum EmitterType
/*    */   {
/* 18 */     Point, Line, Polygon;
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
/*    */   public boolean emitParticles(List<ParticleSystemParticle> particles) {
/* 31 */     if (random.nextFloat() <= 1.0F) {
/*    */       
/* 33 */       ParticleSystemParticle p = new ParticleSystemParticle();
/*    */       
/* 35 */       p.setRotationValue(0.0F);
/* 36 */       p.setHValue(0.0F);
/* 37 */       p.setXValue(0.0F);
/* 38 */       p.setYValue(0.0F);
/* 39 */       p.setSpeed(0.0F, 0.0F, 0.05F + random.nextFloat() * 0.03F);
/* 40 */       p.getSize().setValue(0.1F + p.getHSpeed());
/* 41 */       p.setMaxAge(2.0F);
/* 42 */       p.setRotationSpeed(1.0F);
/* 43 */       p.setRotationValue(0.0F);
/* 44 */       p.getR().setValue(1.0F);
/* 45 */       p.getG().setValue(0.949F);
/* 46 */       p.getB().setValue(0.0F);
/* 47 */       p.getA().setValue(1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 54 */       p.setAgeSpeed(0.015F + random.nextFloat() * 0.1F);
/* 55 */       particles.add(p);
/* 56 */       return true;
/*    */     } 
/*    */ 
/*    */     
/* 60 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleEmitter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */