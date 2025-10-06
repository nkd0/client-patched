/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ public class ScornOfLibila
/*    */   extends Effect
/*    */ {
/*    */   private final CellRenderable target;
/*    */   private final Random random;
/*    */   private final float r;
/*    */   private final float g;
/*    */   private final float b;
/*    */   private float x;
/*    */   private float y;
/*    */   private float h;
/*    */   private float hOffset;
/*    */   private final float hoffsetSpeed;
/*    */   
/*    */   public ScornOfLibila(World world, CellRenderable target) {
/* 26 */     super(world);
/* 27 */     this.target = target;
/* 28 */     this.random = new Random();
/*    */     
/* 30 */     this.r = 0.12F;
/* 31 */     this.g = 0.83F;
/* 32 */     this.b = 0.38F;
/*    */     
/* 34 */     this.x = target.getXPos();
/* 35 */     this.y = target.getYPos();
/* 36 */     this.h = target.getHPos();
/*    */     
/* 38 */     this.hOffset = 1.5F;
/* 39 */     this.hoffsetSpeed = -0.07F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 45 */     this.x = this.target.getXPos();
/* 46 */     this.y = this.target.getYPos();
/* 47 */     this.h = this.target.getHPos();
/*    */     
/* 49 */     this.hOffset += this.hoffsetSpeed;
/*    */     
/* 51 */     if (this.hOffset <= 0.1F)
/*    */     {
/* 53 */       return false;
/*    */     }
/*    */     
/* 56 */     for (int i = 0; i < 4; i++) {
/*    */ 
/*    */       
/* 59 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.x + (float)(Math.random() - 0.5D) * 0.5F, this.y + (float)(Math.random() - 0.5D) * 0.5F, this.h + this.hOffset - 0.1F, 1, this.random, 2);
/*    */       
/* 61 */       keyframeAlphaParticle.setTexture("img.sprite.skull");
/* 62 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*    */       
/* 64 */       int life = this.random.nextInt(20) + 10;
/* 65 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 66 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 67 */       float rot1 = 0.0F;
/* 68 */       float rot2 = 0.0F;
/*    */       
/* 70 */       if (this.random.nextFloat() > 0.5D) {
/*    */         
/* 72 */         rot1 = 22.5F;
/* 73 */         rot2 = 45.0F;
/*    */       }
/*    */       else {
/*    */         
/* 77 */         rot1 = -22.5F;
/* 78 */         rot2 = -45.0F;
/*    */       } 
/*    */       
/* 81 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, this.r, this.g, this.b, 1.0F, 1.5F, xParticlePosition, yParticlePosition, 0.04F, 0.0F));
/*    */       
/* 83 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, this.r, this.g, this.b, 1.0F, 0.6F, 0.0F, 0.0F, 0.04F, rot1));
/* 84 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, this.r, this.g, this.b, 0.0F, 0.3F, 0.0F, 0.0F, 0.04F, rot2));
/*    */       
/* 86 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*    */     } 
/*    */     
/* 89 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ScornOfLibila.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */