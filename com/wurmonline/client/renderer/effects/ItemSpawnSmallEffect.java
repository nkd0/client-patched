/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemSpawnSmallEffect
/*    */   extends Effect
/*    */ {
/*    */   private CustomParticleEffect particleEffect;
/*    */   final CustomParticleEffectInfo effectInfo;
/*    */   private float timer;
/*    */   private final float timerSwitch;
/*    */   private final float groundHeight;
/*    */   private float groundHeightOffset;
/*    */   private final float groundHeightOffsetDefault;
/*    */   private final float x;
/*    */   private final float y;
/*    */   
/*    */   public ItemSpawnSmallEffect(World world, float x, float y, float h) {
/* 22 */     super(world);
/* 23 */     this.x = x;
/* 24 */     this.y = y;
/*    */     
/* 26 */     this.groundHeight = h;
/* 27 */     this.groundHeightOffsetDefault = 1000.0F;
/* 28 */     this.groundHeightOffset = this.groundHeightOffsetDefault;
/*    */     
/* 30 */     String effectName = "spawneffectshort";
/* 31 */     this.effectInfo = CustomParticleEffectXml.getCustomParticleList().get("spawneffectshort");
/*    */     
/* 33 */     if (this.effectInfo != null) {
/*    */       
/* 35 */       this.particleEffect = new CustomParticleEffect(world, "spawneffectshort", "");
/* 36 */       this.particleEffect.setPosition(x, this.groundHeight + this.groundHeightOffset, y);
/* 37 */       this.particleEffect.initialize(world, this.effectInfo, null, 0, 0.0F);
/* 38 */       world.getWorldRenderer().getEffectRenderer().addEffect(this.particleEffect);
/*    */     } 
/*    */     
/* 41 */     this.timer = 0.0F;
/* 42 */     this.timerSwitch = 30.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 48 */     if (this.particleEffect != null)
/*    */     {
/* 50 */       if (this.groundHeightOffset <= 0.0F) {
/*    */         
/* 52 */         if (this.timer == 0.0F)
/*    */         {
/*    */           
/* 55 */           this.particleEffect.removeEffectInNextGameTick();
/* 56 */           this.timer += 0.041666668F;
/*    */         }
/* 58 */         else if (this.timer > this.timerSwitch)
/*    */         {
/*    */           
/* 61 */           this.groundHeightOffset = 1000.0F;
/*    */ 
/*    */           
/* 64 */           getWorld().getWorldRenderer().getEffectRenderer().removeEffect(this.particleEffect);
/*    */           
/* 66 */           if (this.effectInfo != null) {
/*    */             
/* 68 */             this.particleEffect.setPosition(this.x, this.groundHeight + this.groundHeightOffset, this.y);
/* 69 */             this.particleEffect.initialize(getWorld(), this.effectInfo, null, 0, 0.0F);
/* 70 */             getWorld().getWorldRenderer().getEffectRenderer().addEffect(this.particleEffect);
/*    */           } 
/*    */           
/* 73 */           this.timer = 0.0F;
/*    */         }
/*    */         else
/*    */         {
/* 77 */           this.timer += 0.041666668F;
/*    */         }
/*    */       
/*    */       } else {
/*    */         
/* 82 */         this.groundHeightOffset -= 1.7F;
/* 83 */         this.particleEffect.setPosition(this.x, this.groundHeight + this.groundHeightOffset, this.y);
/*    */       } 
/*    */     }
/*    */     
/* 87 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void removed() {
/* 93 */     if (this.particleEffect != null)
/*    */     {
/* 95 */       this.particleEffect.removeEffectInNextGameTick();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ItemSpawnSmallEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */