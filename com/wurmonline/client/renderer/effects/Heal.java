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
/*    */ public class Heal
/*    */   extends Effect
/*    */ {
/*    */   private final Random random;
/*    */   private final CellRenderable target;
/*    */   private float x;
/*    */   private float y;
/*    */   private float h;
/*    */   private final float r;
/*    */   private final float g;
/*    */   private final float b;
/*    */   private float hOffset;
/*    */   private final float hoffsetSpeed;
/*    */   
/*    */   public Heal(World world, CellRenderable target) {
/* 26 */     super(world);
/* 27 */     this.target = target;
/* 28 */     this.random = new Random();
/* 29 */     this.r = 0.1F;
/* 30 */     this.g = 1.0F;
/* 31 */     this.b = 0.0F;
/* 32 */     this.hOffset = 0.0F;
/* 33 */     this.hoffsetSpeed = 0.07F;
/*    */     
/* 35 */     this.x = target.getXPos();
/* 36 */     this.y = target.getYPos();
/* 37 */     this.h = target.getHPos();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 43 */     this.x = this.target.getXPos();
/* 44 */     this.y = this.target.getYPos();
/* 45 */     this.h = this.target.getHPos();
/*    */     
/* 47 */     this.hOffset += this.hoffsetSpeed;
/*    */     
/* 49 */     if (this.hOffset >= 1.7F)
/*    */     {
/* 51 */       return false;
/*    */     }
/*    */     
/* 54 */     for (int i = 0; i < 4; i++) {
/*    */ 
/*    */       
/* 57 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.x + (float)(Math.random() - 0.5D) * 0.5F, this.y + (float)(Math.random() - 0.5D) * 0.5F, this.h + this.hOffset - 0.1F, 1, this.random, 1);
/*    */       
/* 59 */       keyframeAlphaParticle.setTexture("img.sprite.health");
/* 60 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*    */       
/* 62 */       int life = this.random.nextInt(10) + 10;
/* 63 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 64 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 65 */       float rot1 = 0.0F;
/* 66 */       float rot2 = 0.0F;
/*    */       
/* 68 */       if (this.random.nextFloat() > 0.5D) {
/*    */         
/* 70 */         rot1 = 22.5F;
/* 71 */         rot2 = 45.0F;
/*    */       }
/*    */       else {
/*    */         
/* 75 */         rot1 = -22.5F;
/* 76 */         rot2 = -45.0F;
/*    */       } 
/*    */       
/* 79 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, this.r, this.g, this.b, 1.0F, 0.3F, xParticlePosition, yParticlePosition, 0.0F, 0.0F));
/*    */       
/* 81 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, this.r, this.g, this.b, 0.3F, 0.6F, 0.0F, 0.0F, 0.0F, rot1));
/* 82 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, this.r, this.g, this.b, 0.0F, 0.3F, 0.0F, 0.0F, 0.0F, rot2));
/*    */       
/* 84 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*    */     } 
/*    */     
/* 87 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\Heal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */