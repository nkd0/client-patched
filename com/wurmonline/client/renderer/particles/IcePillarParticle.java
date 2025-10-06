/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ public class IcePillarParticle
/*    */   extends AlphaParticle
/*    */ {
/*    */   private final float size;
/*    */   private final float ageSpeed;
/* 11 */   private float age = 0.0F;
/* 12 */   private final float totalAge = 1.0F;
/*    */   
/*    */   private final float directionX;
/*    */   
/*    */   private final float directionY;
/*    */   private final Random random;
/* 18 */   private final float gravity = 0.02F;
/* 19 */   private float velocityX = 0.0F;
/* 20 */   private float velocityY = 0.0F;
/* 21 */   private float velocityH = 0.0F;
/* 22 */   private final float directionH = 1.0F;
/*    */   
/*    */   private boolean pushForce = true;
/*    */   private final float hForce;
/*    */   
/*    */   public IcePillarParticle(World world, float x, float y, float h, int life, Random random, int blendMode, float hForce) {
/* 28 */     super(world, x, y, h, life, random, blendMode);
/* 29 */     this.random = random;
/* 30 */     this.hForce = hForce;
/*    */     
/* 32 */     this.ageSpeed = 0.015F + random.nextFloat() * 0.01F;
/* 33 */     this.size = Math.min(0.5F + random.nextFloat(), 1.0F);
/* 34 */     getSize().setValue(this.size);
/* 35 */     setTexture("img.sprite.snow");
/*    */ 
/*    */     
/* 38 */     float[][] textureCoords = { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 46 */     int textureId = random.nextInt(4);
/* 47 */     setTexCoord(textureCoords[textureId]);
/*    */     
/* 49 */     getR().setValue(1.0F);
/* 50 */     getG().setValue(1.0F);
/* 51 */     getB().setValue(1.0F);
/* 52 */     getA().setValue(1.0F);
/*    */     
/* 54 */     this.directionX = (random.nextInt(7) - 3) / 10.0F;
/* 55 */     this.directionY = (random.nextInt(7) - 3) / 10.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 61 */     float xPosition = getXValue();
/* 62 */     float yPosition = getYValue();
/* 63 */     float hPosition = getHValue();
/*    */     
/* 65 */     if (this.pushForce) {
/*    */       
/* 67 */       this.velocityX += this.directionX * this.random.nextFloat() * 0.4F * getSize().getValue();
/* 68 */       this.velocityY += this.directionY * this.random.nextFloat() * 0.4F * getSize().getValue();
/* 69 */       this.velocityH += 1.0F * this.random.nextFloat() * 0.4F * getSize().getValue() * this.hForce;
/* 70 */       this.pushForce = false;
/*    */     } 
/*    */     
/* 73 */     this.velocityH -= 0.02F;
/*    */     
/* 75 */     xPosition += this.velocityX;
/* 76 */     yPosition += this.velocityY;
/* 77 */     hPosition += this.velocityH;
/*    */     
/* 79 */     setXValue(xPosition);
/* 80 */     setYValue(yPosition);
/* 81 */     setHValue(hPosition);
/*    */     
/* 83 */     getA().setValue(1.0F * this.hForce - this.age);
/*    */     
/* 85 */     this.age += this.ageSpeed;
/*    */     
/* 87 */     super.gameTick();
/*    */     
/* 89 */     return (this.age < 1.0F * this.hForce);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\IcePillarParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */