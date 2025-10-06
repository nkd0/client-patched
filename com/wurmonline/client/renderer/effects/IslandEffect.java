/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.particles.IcePillarParticle;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IslandEffect
/*    */   extends Effect
/*    */ {
/*    */   private final Random random;
/*    */   private final float xPosition;
/*    */   private final float yPosition;
/*    */   private final float hPosition;
/*    */   private final float radius;
/*    */   private float duration;
/*    */   private final float length;
/*    */   private float[] xPos;
/*    */   private float[] yPos;
/*    */   private float[] time;
/*    */   private final float[] timeSpeed;
/*    */   
/*    */   public IslandEffect(World world, float xPosition, float yPosition, float radius, float length) {
/* 29 */     super(world);
/* 30 */     this.xPosition = xPosition;
/* 31 */     this.yPosition = yPosition;
/* 32 */     this.hPosition = world.getNearTerrainBuffer().getInterpolatedHeight(xPosition, yPosition);
/* 33 */     this.radius = radius * 4.0F;
/* 34 */     this.length = length * 4.0F;
/* 35 */     this.random = new Random();
/*    */     
/* 37 */     this.xPos = new float[10];
/* 38 */     this.yPos = new float[10];
/* 39 */     this.time = new float[10];
/* 40 */     this.timeSpeed = new float[10];
/*    */     
/* 42 */     for (int i = 0; i < 10; i++) {
/*    */       
/* 44 */       this.xPos[i] = 0.0F;
/* 45 */       this.yPos[i] = 0.0F;
/* 46 */       this.time[i] = 100.0F;
/* 47 */       this.timeSpeed[i] = Math.max(0.1F, this.random.nextFloat());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 54 */     this.duration += 0.041666668F;
/*    */     int i;
/* 56 */     for (i = 0; i < 10; i++) {
/*    */       
/* 58 */       this.time[i] = this.time[i] + this.timeSpeed[i];
/* 59 */       if (this.time[i] >= 10.0F) {
/*    */         
/* 61 */         this.time[i] = 0.0F;
/* 62 */         this.xPos[i] = (2 * this.random.nextInt((int)this.length)) - this.length;
/* 63 */         this.yPos[i] = (2 * this.random.nextInt((int)this.radius)) - this.radius;
/*    */       } 
/*    */     } 
/*    */     
/* 67 */     for (i = 0; i < 10; i++)
/*    */     {
/* 69 */       addParticle(this.xPosition + this.xPos[i], this.yPosition + this.yPos[i], this.hPosition);
/*    */     }
/*    */     
/* 72 */     if (this.duration > 67.5F)
/*    */     {
/* 74 */       return false;
/*    */     }
/*    */     
/* 77 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private void addParticle(float x, float y, float h) {
/* 82 */     for (int i = 0; i < 5; i++) {
/*    */       
/* 84 */       IcePillarParticle particle = new IcePillarParticle(getWorld(), x, y, h, 1, this.random, 0, 3.0F);
/* 85 */       particle.setTexture("img.sprite.bubble");
/* 86 */       particle.setTexCoord(null);
/* 87 */       particle.setRotation(this.random.nextInt(360));
/*    */       
/* 89 */       getWorld().getWorldRenderer().addParticle((Particle)particle);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\IslandEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */