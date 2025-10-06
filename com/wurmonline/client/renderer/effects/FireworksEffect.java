/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.particles.FireParticle;
/*    */ import com.wurmonline.client.renderer.particles.FireworksParticle;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.sound.FixedSoundSource;
/*    */ import com.wurmonline.client.sound.SoundSource;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FireworksEffect
/*    */   extends Effect
/*    */ {
/*    */   private final float xPosition;
/*    */   private final float yPosition;
/*    */   private float hPosition;
/*    */   private final Random random;
/*    */   private final float maxH;
/*    */   private final float r;
/*    */   private final float g;
/*    */   private final float b;
/*    */   private final short type;
/*    */   
/*    */   public FireworksEffect(World world, float xPosition, float yPosition, float hPosition, short type) {
/* 29 */     super(world);
/* 30 */     this.xPosition = xPosition;
/* 31 */     this.yPosition = yPosition;
/* 32 */     this.hPosition = world.getNearTerrainBuffer().getHeight((int)xPosition / 4, (int)yPosition / 4);
/*    */     
/* 34 */     this.type = type;
/*    */     
/* 36 */     this.random = new Random((long)hPosition);
/*    */     
/* 38 */     this.r = this.random.nextFloat();
/* 39 */     this.g = this.random.nextFloat();
/* 40 */     this.b = this.random.nextFloat();
/* 41 */     this.maxH = this.hPosition + (this.random.nextInt(20) + 20);
/*    */     
/* 43 */     world.getSoundEngine().play("sound.effect.pop", (SoundSource)new FixedSoundSource(xPosition, yPosition, hPosition), 1.0F, 5.0F, 1.0F, false, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 50 */     this.hPosition += 0.5F;
/*    */     
/* 52 */     FireParticle fireworksParticleTail = new FireParticle(getWorld(), this.xPosition, this.yPosition, this.hPosition, 1, this.random, 1, "img.sprite.smoke");
/*    */     
/* 54 */     fireworksParticleTail.setLife(0.1F);
/* 55 */     fireworksParticleTail.getR().setValue(1.0F);
/* 56 */     fireworksParticleTail.getG().setValue(1.0F);
/* 57 */     fireworksParticleTail.getB().setValue(0.0F);
/* 58 */     fireworksParticleTail.getA().setValue(0.5F);
/*    */     
/* 60 */     fireworksParticleTail.getSize().setValue(1.0F);
/* 61 */     getWorld().getWorldRenderer().addParticle((Particle)fireworksParticleTail);
/*    */     
/* 63 */     if (this.hPosition >= this.maxH) {
/*    */       
/* 65 */       for (int i = 0; i < 1000; i++) {
/*    */         
/* 67 */         float xDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 68 */         float yDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 69 */         float hDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 70 */         float len = (float)Math.sqrt((xDirection * xDirection + yDirection * yDirection + hDirection * hDirection));
/*    */         
/* 72 */         FireworksParticle fireworksParticle = new FireworksParticle(getWorld(), this.xPosition, this.yPosition, this.hPosition, 1, this.random, 1);
/*    */ 
/*    */         
/* 75 */         fireworksParticle.totalAge = 0.5F;
/* 76 */         fireworksParticle.setTexture("img.sprite.smoke");
/* 77 */         fireworksParticle.setDirections(xDirection / len, yDirection / len, hDirection / len);
/*    */         
/* 79 */         fireworksParticle.getR().setValue(this.r);
/* 80 */         fireworksParticle.getG().setValue(this.g);
/* 81 */         fireworksParticle.getB().setValue(this.b);
/* 82 */         fireworksParticle.getSize().setValue(0.2F);
/*    */         
/* 84 */         getWorld().getWorldRenderer().addParticle((Particle)fireworksParticle);
/*    */       } 
/*    */       
/* 87 */       getWorld().getSoundEngine().play("sound.effect.fireworks", (SoundSource)new FixedSoundSource(this.xPosition, this.yPosition, this.hPosition), 1.0F, 5.0F, 1.0F, false, false);
/*    */ 
/*    */       
/* 90 */       return false;
/*    */     } 
/*    */     
/* 93 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FireworksEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */