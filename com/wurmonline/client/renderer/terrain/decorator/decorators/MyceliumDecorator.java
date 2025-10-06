/*    */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*    */ 
/*    */ import com.wurmonline.client.renderer.particles.Leaf;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.mesh.FoliageAge;
/*    */ import com.wurmonline.mesh.Tiles;
/*    */ 
/*    */ 
/*    */ final class MyceliumDecorator
/*    */   extends VegetationDecorator
/*    */ {
/*    */   MyceliumDecorator() {
/* 13 */     super(0.2F, "img.texture.myceliumsprite", 2, 2, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void gameTick() {
/* 19 */     Tiles.Tile type = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/* 20 */     if (type == Tiles.Tile.TILE_MYCELIUM_TREE) {
/*    */       
/* 22 */       byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*    */       
/* 24 */       int age = FoliageAge.getAgeAsByte(data);
/* 25 */       if (age > 6 && Math.random() < 0.10000000149011612D) {
/*    */         
/* 27 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 28 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 29 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + 0.5D) * age;
/* 30 */         this.world.getWorldRenderer().addParticle((Particle)new Leaf(this.world, this.world.getLightManager(0), x, y, z, this.world.getSeasonManager().getSeasonAppendix()));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\MyceliumDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */