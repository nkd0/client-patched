/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ public class Gas
/*    */   extends AlphaParticle
/*    */ {
/*  9 */   private float age = 0.0F;
/* 10 */   private final float totalAge = 0.6F;
/*    */   
/*    */   private final float ageSpeed;
/*    */   
/*    */   private final float speed;
/*    */   private final float xDirection;
/*    */   private final float yDirection;
/*    */   private final float hDirection;
/* 18 */   private float rotation = 0.0F;
/*    */   private final float rotateDirection;
/* 20 */   private float rotationSpeed = 1.0F;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Gas(World world, float x, float y, float h, int life, Random random, int blendMode, float red, float green, float blue, float xDirection, float yDirection, float hDirection, float size, float rotationSpeed) {
/* 26 */     super(world, x, y, h, life, random, blendMode);
/*    */     
/* 28 */     this.xDirection = xDirection;
/* 29 */     this.yDirection = yDirection;
/* 30 */     this.hDirection = hDirection;
/*    */     
/* 32 */     this.ageSpeed = 0.015F + random.nextFloat() * 0.01F;
/*    */     
/* 34 */     this.speed = 0.02F;
/* 35 */     getA().setValue(0.6F);
/* 36 */     getR().setValue(red);
/* 37 */     getG().setValue(green);
/* 38 */     getB().setValue(blue);
/*    */     
/* 40 */     this.rotateDirection = random.nextFloat() * 2.0F - 1.0F;
/* 41 */     this.rotationSpeed = rotationSpeed;
/*    */     
/* 43 */     getSize().setValue(size);
/* 44 */     setTexture("img.sprite.poisongas");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 50 */     float xPosition = getXValue();
/* 51 */     float yPosition = getYValue();
/* 52 */     float hPosition = getHValue();
/*    */     
/* 54 */     xPosition += this.speed * this.xDirection;
/* 55 */     yPosition += this.speed * this.yDirection;
/* 56 */     hPosition += this.speed * this.hDirection;
/*    */     
/* 58 */     setXValue(xPosition);
/* 59 */     setYValue(yPosition);
/* 60 */     setHValue(hPosition);
/*    */     
/* 62 */     getA().setValue(0.6F - this.age);
/*    */     
/* 64 */     this.rotation += this.rotateDirection * this.rotationSpeed;
/* 65 */     setRotation(this.rotation);
/*    */     
/* 67 */     this.age += this.ageSpeed;
/*    */     
/* 69 */     super.gameTick();
/*    */     
/* 71 */     return (this.age < 0.6F);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Gas.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */