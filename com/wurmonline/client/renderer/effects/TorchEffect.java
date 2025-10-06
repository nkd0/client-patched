/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*    */ import com.wurmonline.client.timing.IFloat;
/*    */ 
/*    */ 
/*    */ public final class TorchEffect
/*    */   extends FireEffect
/*    */ {
/*    */   private boolean enabled = true;
/* 13 */   private final IFloat power = new IFloat();
/*    */ 
/*    */   
/*    */   public TorchEffect(World world) {
/* 17 */     super(world, world.getPlayerPosX(), world.getPlayerPosY(), world.getPlayerPosH());
/* 18 */     setSizeScale(3.5F);
/* 19 */     setLayer(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 30 */     float pow = this.power.getValue();
/*    */     
/* 32 */     float newPower = -((float)((Weather.getInstance()).sky.getSun().getTheta() - 1.5707963267948966D)) * 4.0F + 0.5F;
/* 33 */     if (newPower < 0.0F)
/* 34 */       newPower = 0.0F; 
/* 35 */     if (newPower > 1.0F)
/* 36 */       newPower = 1.0F; 
/* 37 */     newPower *= 0.5F;
/* 38 */     if (getWorld().getPlayerLayer() < 0)
/* 39 */       newPower = 1.0F; 
/* 40 */     pow = pow * 0.95F + newPower * 0.05F;
/* 41 */     if (!this.enabled)
/* 42 */       pow = 0.0F; 
/* 43 */     this.power.setValue(pow);
/*    */     
/* 45 */     updateSelf();
/*    */     
/* 47 */     return true;
/*    */   }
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
/*    */   private void updateSelf() {
/* 62 */     float ss = (float)Math.sin((-getWorld().getPlayerRotX() + 90.0F) * Math.PI / 180.0D) * 0.4F;
/* 63 */     float cc = (float)Math.cos((-getWorld().getPlayerRotX() + 90.0F) * Math.PI / 180.0D) * 0.4F;
/*    */     
/* 65 */     setX(getWorld().getPlayerPosX() + ss);
/* 66 */     setY(getWorld().getPlayerPosY() + cc);
/* 67 */     setH(getWorld().getPlayerPosH() + 1.9F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Color getLightColor(float alpha) {
/* 78 */     float p = this.power.getValue(alpha);
/* 79 */     this.colorInterp.r = p * 1.0F;
/* 80 */     this.colorInterp.g = p * 0.9F;
/* 81 */     this.colorInterp.b = p * 0.8F;
/* 82 */     return this.colorInterp;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void toggle() {
/* 90 */     this.enabled = !this.enabled;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\TorchEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */