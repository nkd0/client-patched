/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*    */ import com.wurmonline.client.util.SecureStrings;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VolcanoEruptEffect
/*    */   extends Effect
/*    */ {
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final Random random;
/*    */   private float timer;
/*    */   private float time;
/*    */   private final int radiusTile;
/*    */   
/*    */   public VolcanoEruptEffect(World world, float x, float y, int radius) {
/* 23 */     super(world);
/* 24 */     this.x = x;
/* 25 */     this.y = y;
/* 26 */     this.timer = 0.0F;
/* 27 */     this.time = 0.0F;
/* 28 */     this.random = new Random();
/* 29 */     this.radiusTile = radius;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 35 */     addSmoke();
/*    */     
/* 37 */     if (this.time > 0.5F) {
/*    */       
/* 39 */       this.time = 0.0F;
/*    */       
/* 41 */       int randX = (int)(this.x / 4.0F) - 10 + this.random.nextInt(21);
/* 42 */       int randY = (int)(this.y / 4.0F) - 10 + this.random.nextInt(21);
/* 43 */       int landX = randX - 100 + this.random.nextInt(200);
/* 44 */       int landY = randY - 100 + this.random.nextInt(200);
/*    */       
/* 46 */       int secondsInAir = Math.max(5, Math.max(Math.abs(randX - landX), Math.abs(randY - landY)) / 10);
/*    */       
/* 48 */       float startX = (randX * 4 + 2);
/* 49 */       float startY = (randY * 4 + 2);
/* 50 */       float startH = getWorld().getNearTerrainBuffer().getInterpolatedHeight(startX, startY);
/*    */       
/* 52 */       float endX = (landX * 4 + 2);
/* 53 */       float endY = (landY * 4 + 2);
/* 54 */       float endH = getWorld().getNearTerrainBuffer().getInterpolatedHeight(endX, endY);
/*    */       
/* 56 */       float rot = this.random.nextFloat() * 360.0F;
/*    */       
/* 58 */       LavaBoulderProjectile boulder = new LavaBoulderProjectile(getWorld(), new SecureStrings("model.resource.boulder.adamantine"), startX, startY, startH, landX, landY, endH, secondsInAir, rot, 0);
/* 59 */       getWorld().getWorldRenderer().getEffectRenderer().addEffect(boulder);
/*    */     } 
/*    */     
/* 62 */     if (this.timer >= 67.5F)
/*    */     {
/* 64 */       return false;
/*    */     }
/*    */     
/* 67 */     this.time += 0.041666668F;
/* 68 */     this.timer += 0.041666668F;
/*    */     
/* 70 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private void addSmoke() {
/* 75 */     float sizeScale = 30.0F;
/* 76 */     for (int i = 0; i < 5; i++) {
/*    */       
/* 78 */       float xDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 79 */       float yDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 80 */       float hDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 81 */       float len = (float)Math.sqrt((xDirection * xDirection + yDirection * yDirection + hDirection * hDirection));
/*    */       
/* 83 */       float xPosition = this.x + xDirection / len * (this.radiusTile * 4);
/* 84 */       float yPosition = this.y + yDirection / len * (this.radiusTile * 4);
/* 85 */       float hPosition = getWorld().getNearTerrainBuffer().getInterpolatedHeight(xPosition, yPosition);
/*    */       
/* 87 */       SmokeParticle smoke = new SmokeParticle(getWorld(), xPosition, yPosition, hPosition, this.random.nextInt(30) + 60, this.random, 0);
/* 88 */       smoke.setTexture("img.sprite.smoke");
/*    */       
/* 90 */       getWorld().getWorldRenderer().addParticle((Particle)smoke);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\VolcanoEruptEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */