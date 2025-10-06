/*    */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*    */ import com.wurmonline.mesh.FieldData;
/*    */ import com.wurmonline.mesh.Tiles;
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
/*    */ final class CropDecorator
/*    */   extends TileDecorator
/*    */ {
/*    */   private static final int CROP_TEX_WIDTH = 2;
/*    */   private static final int CROP_TEX_HEIGHT = 4;
/*    */   
/*    */   public String getSpriteTextureName() {
/* 24 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.xTile, this.yTile);
/* 25 */     byte data = this.world.getNearTerrainBuffer().getData(this.xTile, this.yTile);
/* 26 */     int fieldType = FieldData.getType(type, data);
/* 27 */     return FieldData.getModelResourceName(fieldType);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/* 33 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*    */     
/* 35 */     byte data = this.world.getNearTerrainBuffer().getData(this.xTile, this.yTile);
/* 36 */     boolean isFarmed = FieldData.isTended(data);
/* 37 */     int fieldAge = FieldData.getAge(data);
/*    */     
/* 39 */     float xFarmed = isFarmed ? 0.2F : 0.8F;
/* 40 */     float yFarmed = isFarmed ? 0.2F : 0.5F;
/*    */     
/* 42 */     int spriteCount = Math.min(16, sprites.length);
/*    */     
/* 44 */     float uSize = 0.5F;
/* 45 */     float vSize = 0.25F;
/* 46 */     float u0 = (fieldAge % 2) / 2.0F;
/* 47 */     float v0 = (fieldAge / 2) / 4.0F;
/* 48 */     boolean flippedSubTex = false;
/*    */ 
/*    */     
/* 51 */     if ((fieldAge / 2 + 1) % 2 == 0)
/*    */     {
/* 53 */       flippedSubTex = true;
/*    */     }
/*    */     
/* 56 */     for (int i = 0; i < spriteCount; i++) {
/*    */       
/* 58 */       if (sprites[i] == null)
/*    */       {
/* 60 */         sprites[i] = new DecoratorSprite();
/*    */       }
/* 62 */       DecoratorSprite s = sprites[i];
/*    */ 
/*    */       
/* 65 */       float xCenter = (xTilePosition + (i + 0.5F) / spriteCount) * 4.0F;
/*    */       
/* 67 */       float xDrift = (random.nextFloat() - 0.5F) * xFarmed;
/*    */ 
/*    */       
/* 70 */       float yShift = (random.nextFloat() - 0.5F) * yFarmed;
/*    */       
/* 72 */       float yStart = (yTilePosition + 0.25F - yShift) * 4.0F;
/*    */       
/* 74 */       float width = 2.0F;
/*    */       
/* 76 */       s.setPosition(xCenter - xDrift, yStart, xCenter + xDrift, yStart + 2.0F);
/*    */       
/* 78 */       float h = 1.0F + (random.nextFloat() - random.nextFloat()) * 0.05F;
/* 79 */       s.setSpriteHeight(h);
/*    */ 
/*    */       
/* 82 */       float br = random.nextFloat() * 0.2F + 0.8F;
/* 83 */       s.setColor(br, br, br);
/*    */       
/* 85 */       s.setTexCoords(u0, v0, 0.5F, 0.25F);
/* 86 */       s.setFlipped(flippedSubTex);
/*    */       
/* 88 */       s.compile(this.world);
/*    */     } 
/*    */     
/* 91 */     return spriteCount;
/*    */   }
/*    */   
/*    */   public void render(Queue queue) {}
/*    */   
/*    */   public void gameTick() {}
/*    */   
/*    */   public void frameTick() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\CropDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */