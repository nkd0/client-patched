/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FireParticle
/*    */   extends AlphaParticle
/*    */ {
/*    */   private float age;
/*    */   private float life;
/*    */   private float ageSpeed;
/*    */   private float heat;
/*    */   
/*    */   public FireParticle(World world, float x, float y, float h, int life, Random random, int blendMode, String textureName) {
/* 17 */     super(world, x, y, h, life, random, blendMode);
/* 18 */     this.life = life;
/*    */     
/* 20 */     this.age = 0.0F;
/* 21 */     this.heat = (random.nextFloat() + random.nextFloat()) * 0.5F + 0.5F;
/* 22 */     this.ageSpeed = 0.015F + random.nextFloat() * 0.1F;
/*    */     
/* 24 */     getR().setValue(1.0F);
/* 25 */     getG().setValue(0.3F);
/* 26 */     getB().setValue(0.0F);
/*    */     
/* 28 */     setTexture(textureName);
/* 29 */     getSize().setValue(0.5F);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 35 */     float xPosition = getXValue();
/* 36 */     float yPosition = getYValue();
/* 37 */     float hPosition = getHValue();
/*    */     
/* 39 */     this.age += this.ageSpeed;
/*    */     
/* 41 */     getSize().setValue(this.age * 2.0F + 0.8F);
/*    */     
/* 43 */     this.ha = (float)(this.ha + this.heat * 0.01D + 5.0E-4D);
/*    */     
/* 45 */     this.xa = (float)(this.xa * 0.99D);
/* 46 */     this.ya = (float)(this.ya * 0.99D);
/* 47 */     this.ha = (float)(this.ha * 0.99D);
/*    */     
/* 49 */     xPosition += this.xa;
/* 50 */     yPosition += this.ya;
/* 51 */     hPosition += this.ha;
/*    */     
/* 53 */     this.heat = (float)(this.heat * 0.95D);
/*    */     
/* 55 */     setXValue(xPosition);
/* 56 */     setYValue(yPosition);
/* 57 */     setHValue(hPosition);
/*    */     
/* 59 */     float br = this.age / 10.0F;
/* 60 */     getG().setValue(br * 0.7F + 0.3F);
/* 61 */     getA().setValue((1.0F - br) * 0.8F);
/*    */     
/* 63 */     super.gameTick();
/*    */     
/* 65 */     return (this.age < this.life);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setLife(float life) {
/* 70 */     this.life = life;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\FireParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */