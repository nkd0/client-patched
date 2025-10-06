/*    */ package com.wurmonline.client.renderer.particlesystem;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ @Deprecated
/*    */ public class ParticleSystemRenderer
/*    */ {
/*    */   private final World world;
/*    */   private final ParticleSystem ownerSystem;
/*    */   
/*    */   public ParticleSystemRenderer(World _world, ParticleSystem _owner) {
/* 43 */     this.world = _world;
/* 44 */     this.ownerSystem = _owner;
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
/*    */   
/*    */   public void renderUsingPointSprites(List<ParticleSystemParticle> pList, float alpha) {
/* 58 */     int foo = 0;
/*    */   }
/*    */   
/*    */   public void renderusingVBO(List<ParticleSystemParticle> pList, float alpha) {}
/*    */   
/*    */   public void renderUsingQuads(List<ParticleSystemParticle> pList, float alpha) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleSystemRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */