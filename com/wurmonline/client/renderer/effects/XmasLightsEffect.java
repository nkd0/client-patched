/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*    */ import java.util.Random;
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
/*    */ public final class XmasLightsEffect
/*    */   extends Effect
/*    */ {
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final float h;
/*    */   private final Random random;
/*    */   
/*    */   public XmasLightsEffect(World world, float x, float y, float h, boolean holy) {
/* 36 */     super(world);
/* 37 */     this.random = new Random();
/* 38 */     this.x = x;
/* 39 */     this.y = y;
/* 40 */     this.h = h;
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
/*    */   public void render(Queue queue, float alpha) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 62 */     double d2 = this.random.nextDouble() * Math.PI * 2.0D;
/* 63 */     float xx = (float)Math.sin(d2);
/* 64 */     float yy = (float)Math.cos(d2);
/* 65 */     KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.x, this.y, this.h + this.random.nextFloat() * this.random.nextFloat() * 4000.0F, 100, this.random, 1);
/* 66 */     keyframeAlphaParticle.setTexture("img.sprite.smoke");
/*    */     
/* 68 */     double d = this.random.nextDouble() * Math.PI * 2.0D;
/* 69 */     float r = (float)Math.sin(d + 0.0D) * 0.5F + 0.5F;
/* 70 */     float g = (float)Math.sin(d + 2.0943951023931953D) * 0.5F + 0.5F;
/* 71 */     float b = (float)Math.sin(d + 4.1887902047863905D) * 0.5F + 0.5F;
/*    */     
/* 73 */     keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, r, g, b, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
/* 74 */     keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(200, b, r, g, 0.0F, this.random.nextFloat() * 100.0F + 50.0F, xx * 0.4F, yy * 0.4F, 2.0F));
/* 75 */     getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/* 76 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isAlive() {
/* 86 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\XmasLightsEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */