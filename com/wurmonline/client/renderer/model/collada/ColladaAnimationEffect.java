/*    */ package com.wurmonline.client.renderer.model.collada;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*    */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*    */ import com.wurmonline.client.renderer.effects.Effect;
/*    */ 
/*    */ public class ColladaAnimationEffect
/*    */ {
/*    */   private CustomParticleEffect effect;
/*    */   private float time;
/*    */   private boolean shouldPlay;
/*    */   
/*    */   public ColladaAnimationEffect(CustomParticleEffect effect, float time) {
/* 16 */     this.effect = effect;
/* 17 */     this.time = time;
/* 18 */     this.shouldPlay = true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void initialize(World world, CustomParticleEffectInfo effectInfo, CellRenderable cellrenderable, int layer) {
/* 23 */     this.effect.initialize(world, effectInfo, cellrenderable, layer, 0.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ColladaAnimationEffect(ColladaAnimationEffect original) {
/* 34 */     if (original.effect != null)
/*    */     {
/* 36 */       this.effect = new CustomParticleEffect(original.effect.getWorld(), original.effect);
/*    */     }
/* 38 */     this.time = original.time;
/* 39 */     this.shouldPlay = true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateAnimationEffect(World world, float timeInSeconds) {
/* 45 */     if (timeInSeconds >= this.time)
/*    */     {
/* 47 */       if (this.shouldPlay) {
/*    */         
/* 49 */         this.effect.reset();
/* 50 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)this.effect);
/* 51 */         this.shouldPlay = false;
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void reset() {
/* 58 */     this.shouldPlay = true;
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomParticleEffect customParticleEffect() {
/* 63 */     return this.effect;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaAnimationEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */