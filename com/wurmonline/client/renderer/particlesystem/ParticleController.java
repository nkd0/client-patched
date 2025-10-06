/*    */ package com.wurmonline.client.renderer.particlesystem;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParticleController
/*    */ {
/* 21 */   private final Smoke smokeMover = new Smoke();
/*    */ 
/*    */ 
/*    */   
/*    */   private float maxHeight;
/*    */ 
/*    */ 
/*    */   
/*    */   public void moveParticles(List<ParticleSystemParticle> pList) {
/* 30 */     for (Iterator<ParticleSystemParticle> iter = pList.iterator(); iter.hasNext(); ) {
/*    */       
/* 32 */       ParticleSystemParticle p = iter.next();
/* 33 */       this.smokeMover.moveParticle(p);
/*    */       
/* 35 */       if (!p.ageParticle() || p.getHValue(1.0F) > this.maxHeight)
/*    */       {
/* 37 */         iter.remove();
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setMaxHeight(float _maxHeight) {
/* 49 */     this.maxHeight = _maxHeight;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */