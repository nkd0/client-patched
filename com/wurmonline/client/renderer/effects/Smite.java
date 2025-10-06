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
/*    */ public class Smite
/*    */   extends Effect
/*    */ {
/*    */   private final CellRenderable target;
/*    */   private final Random random;
/*    */   private float x;
/*    */   private float y;
/*    */   private float h;
/*    */   private float hOffset;
/*    */   private final float hoffsetSpeed;
/* 21 */   private final float[][] textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Smite(World world, CellRenderable target) {
/* 30 */     super(world);
/* 31 */     this.target = target;
/* 32 */     this.random = new Random();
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
/* 51 */     if (this.hOffset <= 0.0F)
/*    */     {
/* 53 */       return false;
/*    */     }
/*    */     
/* 56 */     for (int i = 0; i < 10; i++) {
/*    */ 
/*    */ 
/*    */       
/* 60 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.x + (float)(Math.random() - 0.5D) * 0.5F, this.y + (float)(Math.random() - 0.5D) * 0.5F, this.h + this.hOffset - 0.1F, 1, this.random, 1);
/*    */       
/* 62 */       keyframeAlphaParticle.setTexture("img.sprite.fireflame");
/* 63 */       keyframeAlphaParticle.setTexCoord(this.textureCoords[this.random.nextInt(3)]);
/* 64 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*    */       
/* 66 */       int life = this.random.nextInt(20) + 10;
/* 67 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 68 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 69 */       float rot = 0.0F;
/*    */       
/* 71 */       if (this.random.nextFloat() > 0.5D) {
/*    */         
/* 73 */         rot = (this.random.nextInt(45) + 22);
/*    */       }
/*    */       else {
/*    */         
/* 77 */         rot = -(this.random.nextInt(45) + 22);
/*    */       } 
/* 79 */       float size = (this.random.nextInt(5) + 1) / 10.0F;
/*    */       
/* 81 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, size, xParticlePosition, yParticlePosition, 0.04F, 0.0F));
/*    */       
/* 83 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, 1.0F, 0.3F, 0.0F, size / 2.0F, 0.6F, 0.0F, 0.0F, 0.04F, rot / 2.0F));
/*    */       
/* 85 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.04F, rot));
/*    */       
/* 87 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*    */     } 
/*    */     
/* 90 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\Smite.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */