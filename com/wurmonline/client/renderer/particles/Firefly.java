/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Firefly
/*    */   extends AlphaParticle
/*    */ {
/*    */   private static final String TEXTURE = "img.sprite.smoke";
/* 37 */   private static final Random DEFAULT_FIREFLY_RANDOM = new Random();
/*    */ 
/*    */   
/*    */   private static final int MAX_AGE_TICKS = 480;
/*    */   
/*    */   private static final int FADEIN_TICKS = 12;
/*    */   
/*    */   private static final int FADEOUT_TICKS = 24;
/*    */   
/*    */   private int age;
/*    */ 
/*    */   
/*    */   public Firefly(World world, float x, float y, float h) {
/* 50 */     super(world, x, y, h, 480, DEFAULT_FIREFLY_RANDOM, 1);
/* 51 */     getA().setValue(0.0F);
/* 52 */     getR().setValue(0.93F);
/* 53 */     getG().setValue(0.98F);
/* 54 */     getB().setValue(0.0F);
/* 55 */     setTexture("img.sprite.smoke");
/* 56 */     getSize().setValue(0.1F);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 62 */     this.xa += (getRandom().nextFloat() - 0.5F) * 0.007F;
/* 63 */     this.ya += (getRandom().nextFloat() - 0.5F) * 0.007F;
/* 64 */     this.ha += (getRandom().nextFloat() - 0.5F) * 0.003F;
/*    */     
/* 66 */     this.age++;
/*    */     
/* 68 */     int lifeRemaining = 480 - this.age;
/*    */     
/* 70 */     if (lifeRemaining < 0)
/*    */     {
/* 72 */       lifeRemaining = 0;
/*    */     }
/*    */     
/* 75 */     if (lifeRemaining < 24) {
/*    */       
/* 77 */       getA().setValue(lifeRemaining / 24.0F);
/*    */     }
/* 79 */     else if (this.age < 12) {
/*    */       
/* 81 */       getA().setValue(this.age / 12.0F);
/*    */     } 
/*    */     
/* 84 */     return super.gameTick();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Firefly.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */