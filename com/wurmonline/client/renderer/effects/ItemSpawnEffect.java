/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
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
/*    */ public class ItemSpawnEffect
/*    */   extends Effect
/*    */ {
/*    */   private CustomParticleEffect particleEffect2;
/*    */   
/*    */   public ItemSpawnEffect(World world, float x, float y, float h) {
/* 22 */     super(world);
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
/* 35 */     String effectName2 = "spawneffect2";
/* 36 */     CustomParticleEffectInfo effectInfo2 = CustomParticleEffectXml.getCustomParticleList().get("spawneffect2");
/*    */     
/* 38 */     if (effectInfo2 != null) {
/*    */       
/* 40 */       this.particleEffect2 = new CustomParticleEffect(world, "spawneffect2", "");
/* 41 */       this.particleEffect2.setPosition(x, h, y);
/* 42 */       this.particleEffect2.initialize(world, effectInfo2, null, 0, 0.0F);
/* 43 */       world.getWorldRenderer().getEffectRenderer().addEffect(this.particleEffect2);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void removed() {
/* 55 */     if (this.particleEffect2 != null)
/*    */     {
/* 57 */       this.particleEffect2.removeEffectInNextGameTick();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ItemSpawnEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */