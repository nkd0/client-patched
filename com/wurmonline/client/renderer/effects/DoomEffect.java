/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ 
/*    */ 
/*    */ public class DoomEffect
/*    */   extends Effect
/*    */ {
/*    */   private float timer;
/*    */   
/*    */   public DoomEffect(World world) {
/* 12 */     super(world);
/* 13 */     getWorld().getSky().setIsDoom(true);
/*    */     
/* 15 */     this.timer = 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 21 */     this.timer += 0.041666668F;
/*    */     
/* 23 */     if (this.timer >= 67.5F) {
/*    */       
/* 25 */       getWorld().getSky().setIsDoom(false);
/* 26 */       return false;
/*    */     } 
/*    */     
/* 29 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\DoomEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */