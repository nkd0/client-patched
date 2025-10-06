/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChallangeDestructionEffect
/*    */   extends Effect
/*    */ {
/*    */   private final Random random;
/* 12 */   private float lightningTime = 0.0F;
/*    */   
/*    */   private boolean useLightning = false;
/*    */ 
/*    */   
/*    */   public ChallangeDestructionEffect(World world, int step) {
/* 18 */     super(world);
/* 19 */     this.random = new Random();
/*    */     
/* 21 */     switch (step) {
/*    */ 
/*    */       
/*    */       case 1:
/* 25 */         setNight();
/*    */         break;
/*    */ 
/*    */       
/*    */       case 2:
/* 30 */         world.getWeather().setIgnoreWeather(true);
/* 31 */         world.getWeather().setChallengeDestruction(true);
/* 32 */         world.getWeather().changeToRain();
/* 33 */         world.getWeather().setRainColor(1.0F, 0.0F, 0.0F);
/* 34 */         world.getWeather().setRain(1.0F);
/*    */         
/* 36 */         this.useLightning = true;
/*    */         break;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       case 4:
/* 46 */         world.getCellRenderer().setGhostMode(true);
/* 47 */         world.getCellRenderer().setAllPlayersInGhostMode();
/*    */         break;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 59 */     if (this.useLightning) {
/*    */       
/* 61 */       this.lightningTime += 0.041666668F;
/* 62 */       if (this.lightningTime > 1.0F) {
/*    */         
/* 64 */         int radie = 4000;
/* 65 */         int randomX = -radie + this.random.nextInt(radie * 2 + 1);
/* 66 */         int randomY = -radie + this.random.nextInt(radie * 2 + 1);
/*    */         
/* 68 */         getWorld().getWorldRenderer().getEffectRenderer().addEffect(new LightningBoltEffect(getWorld(), getWorld().getPlayerPosX() + randomX, getWorld().getPlayerPosY() + randomY, getWorld().getPlayerPosH()));
/* 69 */         this.lightningTime = 0.0F;
/*    */       } 
/*    */     } 
/*    */     
/* 73 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private void setNight() {
/* 78 */     float dayfraction = (float)getWorld().getDayFraction();
/*    */     
/* 80 */     long offsetTime = getWorld().getWurmTimeOffset();
/* 81 */     offsetTime = (long)((float)offsetTime + -(dayfraction * 24.0F) * 3600.0F);
/*    */     
/* 83 */     getWorld().setWurmTimeOffset(offsetTime);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ChallangeDestructionEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */