/*    */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*    */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class LavaDecorator
/*    */   extends TileDecorator
/*    */ {
/*    */   public void gameTick() {
/* 19 */     float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 20 */     float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 21 */     float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) - 1.0F;
/*    */     
/* 23 */     SmokeParticle smokeParticle = new SmokeParticle(this.world, x, y, z, 200, random, 0);
/* 24 */     smokeParticle.setTexture("img.sprite.smoke");
/* 25 */     this.world.getWorldRenderer().addParticle((Particle)smokeParticle);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void render(Queue queue) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getSpriteTextureName() {
/* 37 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/* 43 */     return 0;
/*    */   }
/*    */   
/*    */   public void frameTick() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\LavaDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */