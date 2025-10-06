/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProjectileLandEffect
/*    */   extends Effect
/*    */ {
/*    */   private final World world;
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final float z;
/*    */   private final Random random;
/*    */   
/*    */   public ProjectileLandEffect(World world, float x, float y, float z) {
/* 20 */     super(world);
/*    */     
/* 22 */     this.world = world;
/* 23 */     this.x = x;
/* 24 */     this.y = y;
/* 25 */     this.z = z;
/* 26 */     this.random = new Random();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 32 */     addSmoke();
/* 33 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   private void addSmoke() {
/* 38 */     for (int i = 0; i < 5; i++) {
/*    */       
/* 40 */       float xDirection = this.random.nextFloat() - 0.5F;
/* 41 */       float yDirection = this.random.nextFloat() - 0.5F;
/* 42 */       float hDirection = this.random.nextFloat() - 0.5F;
/* 43 */       float len = (float)Math.sqrt((xDirection * xDirection + yDirection * yDirection + hDirection * hDirection));
/*    */       
/* 45 */       float xPosition = this.x + xDirection / len;
/* 46 */       float yPosition = this.y + yDirection / len;
/* 47 */       float hPosition = this.z + hDirection / 2.0F;
/*    */       
/* 49 */       SmokeParticle smoke = new SmokeParticle(this.world, xPosition, yPosition, hPosition, 15, this.random, 0);
/* 50 */       smoke.setHeat(1.0F);
/* 51 */       smoke.setTexture("img.sprite.smoke");
/*    */       
/* 53 */       getWorld().getWorldRenderer().addParticle((Particle)smoke);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ProjectileLandEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */