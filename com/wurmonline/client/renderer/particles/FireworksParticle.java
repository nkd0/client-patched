/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ public class FireworksParticle
/*    */   extends AlphaParticle
/*    */ {
/*  9 */   private float age = 0.0F;
/*    */   
/*    */   public float totalAge;
/*    */   private final float ageSpeed;
/* 13 */   private float xDirection = 0.0F;
/* 14 */   private float yDirection = 0.0F;
/* 15 */   private float hDirection = 0.0F;
/*    */   
/*    */   private final float speed;
/*    */ 
/*    */   
/*    */   public FireworksParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/* 21 */     super(world, x, y, h, life, random, blendMode);
/*    */     
/* 23 */     this.ageSpeed = 0.015F + random.nextFloat() * 0.01F;
/*    */     
/* 25 */     this.speed = random.nextFloat() * 0.1F;
/* 26 */     getA().setValue(1.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setDirections(float xDirection, float yDirection, float hDirection) {
/* 32 */     this.xDirection = xDirection;
/* 33 */     this.yDirection = yDirection;
/* 34 */     this.hDirection = hDirection;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 40 */     float xPosition = getXValue();
/* 41 */     float yPosition = getYValue();
/* 42 */     float hPosition = getHValue();
/*    */     
/* 44 */     xPosition += this.speed * this.xDirection;
/* 45 */     yPosition += this.speed * this.yDirection;
/* 46 */     hPosition += this.speed * this.hDirection;
/*    */     
/* 48 */     setXValue(xPosition);
/* 49 */     setYValue(yPosition);
/* 50 */     setHValue(hPosition);
/*    */     
/* 52 */     this.age += this.ageSpeed;
/*    */     
/* 54 */     super.gameTick();
/*    */     
/* 56 */     return (this.age < this.totalAge);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\FireworksParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */