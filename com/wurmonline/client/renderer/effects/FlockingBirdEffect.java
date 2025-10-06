/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.particles.Bird;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ 
/*    */ 
/*    */ public class FlockingBirdEffect
/*    */   extends Effect
/*    */ {
/*    */   final float x;
/*    */   final float y;
/*    */   final float h;
/*    */   boolean addBird = true;
/*    */   
/*    */   public FlockingBirdEffect(World world, float x, float y, float h) {
/* 17 */     super(world);
/* 18 */     this.x = x;
/* 19 */     this.y = y;
/* 20 */     this.h = h;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 26 */     if (this.addBird) {
/*    */       
/* 28 */       getWorld().getWorldRenderer().addParticle((Particle)new Bird(getWorld(), getWorld().getLightManager(0), this.x, this.y, this.h));
/* 29 */       this.addBird = false;
/*    */     } 
/*    */     
/* 32 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FlockingBirdEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */