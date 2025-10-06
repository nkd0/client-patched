/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.renderer.particles.Butterfly;
/*     */ import com.wurmonline.client.renderer.particles.Firefly;
/*     */ import com.wurmonline.client.renderer.particles.Leaf;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.mesh.FoliageAge;
/*     */ import com.wurmonline.mesh.GrassData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class GrassDecorator
/*     */   extends DirtDecorator
/*     */ {
/*     */   private static final int GRASS_TEX_WIDTH = 2;
/*     */   private static final int GRASS_TEX_HEIGHT = 4;
/*     */   
/*     */   public String getSpriteTextureName() {
/*  31 */     return "img.texture.grass2" + this.world.getSeasonManager().getSeasonAppendix();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFlowerType() {
/*  36 */     int t = 100;
/*  37 */     for (int i = 0; i < 6; i++) {
/*     */       
/*  39 */       int v = random.nextInt(7) + 1;
/*  40 */       if (v < t) t = v; 
/*     */     } 
/*  42 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*     */     int mainFlower;
/*     */     float growthModifier;
/*  51 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  53 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/*  54 */     float randomFlowerOdds = random.nextFloat() * 0.07F * sp.getFlowerRate() + 0.005F;
/*     */     
/*  56 */     float mainFlowerOdds = 0.8F;
/*     */ 
/*     */ 
/*     */     
/*  60 */     byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*     */ 
/*     */     
/*  63 */     Tiles.Tile tileType = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/*  64 */     if (tileType.isBush() || tileType.isTree()) {
/*     */ 
/*     */       
/*  67 */       randomFlowerOdds = 0.0F;
/*  68 */       mainFlower = 0;
/*  69 */       if (tileType.usesNewData()) {
/*  70 */         growthModifier = getGrassTreeGrowthModifier(data);
/*     */       } else {
/*  72 */         growthModifier = 0.0F;
/*     */       } 
/*     */     } else {
/*     */       
/*  76 */       mainFlower = GrassData.getFlowerType(data);
/*  77 */       growthModifier = getGrassGrowthModifier(tileType, data);
/*     */     } 
/*     */     
/*  80 */     float uSize = 0.5F;
/*  81 */     float vSize = 0.25F;
/*     */     
/*  83 */     for (int i = 0; i < sprites.length; i++) {
/*     */       float height;
/*  85 */       if (sprites[i] == null)
/*     */       {
/*  87 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  89 */       DecoratorSprite s = sprites[i];
/*     */       
/*  91 */       int type = 0;
/*  92 */       if (random.nextBoolean())
/*     */       
/*     */       { 
/*     */         
/*  96 */         if (random.nextFloat() < 0.8F) type = mainFlower;
/*     */         
/*     */         
/*     */          }
/*     */       
/* 101 */       else if (random.nextFloat() < randomFlowerOdds) { type = getFlowerType(); }
/*     */ 
/*     */       
/* 104 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/* 107 */       if (tileType == Tiles.Tile.TILE_LAWN) {
/*     */ 
/*     */         
/* 110 */         height = 0.3F;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 115 */         height = (random.nextFloat() * random.nextFloat() * 0.9F + 0.3F + growthModifier) * sp.getGrassScale();
/* 116 */         height *= 0.7F;
/*     */       } 
/*     */ 
/*     */       
/* 120 */       float x = random.nextFloat() * 4.0F;
/* 121 */       float z = random.nextFloat() * 4.0F;
/*     */ 
/*     */       
/* 124 */       float xDrift = (float)Math.sin(dir) * height;
/* 125 */       float yDrift = (float)Math.cos(dir) * height;
/*     */       
/* 127 */       float x0 = x - xDrift;
/* 128 */       float y0 = z - yDrift;
/* 129 */       float x1 = x + xDrift;
/* 130 */       float y1 = z + yDrift;
/*     */       
/* 132 */       s.setPosition((xTilePosition * 4) + x0, (yTilePosition * 4) + y0, (xTilePosition * 4) + x1, (yTilePosition * 4) + y1);
/* 133 */       s.setSubdivision(5);
/* 134 */       s.setSpriteHeight(height);
/*     */ 
/*     */       
/* 137 */       float br = random.nextFloat() * 0.1F + 0.9F;
/* 138 */       s.setColor(br, br, br);
/*     */       
/* 140 */       float u0 = (type % 2) / 2.0F;
/* 141 */       float v0 = (type / 2) / 4.0F;
/*     */ 
/*     */       
/* 144 */       if ((type / 2 + 1) % 2 == 0) {
/* 145 */         s.setFlipped(true);
/*     */       } else {
/* 147 */         s.setFlipped(false);
/*     */       } 
/* 149 */       s.setTexCoords(u0, v0, 0.5F, 0.25F);
/*     */       
/* 151 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 154 */     return sprites.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 160 */     Tiles.Tile type = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/* 161 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/* 162 */     if (type.isTree()) {
/*     */       
/* 164 */       byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/* 165 */       int age = FoliageAge.getAgeAsByte(data);
/* 166 */       if (age > 6 && Math.random() < (0.2F * sp.getFlowerRate())) {
/*     */         
/* 168 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 169 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 170 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + 0.5D) * age;
/* 171 */         this.world.getWorldRenderer().addParticle((Particle)new Leaf(this.world, this.world.getLightManager(0), x, y, z, this.world.getSeasonManager().getSeasonAppendix()));
/*     */       } 
/*     */       
/* 174 */       if (Math.random() < ((1.0F - (Weather.getInstance()).sky.getDayFactor()) * 0.2F * sp.getFireflyRate()))
/*     */       {
/* 176 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 177 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 178 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() * 0.5D + 0.10000000149011612D);
/* 179 */         this.world.getWorldRenderer().addParticle((Particle)new Firefly(this.world, x, y, z));
/*     */       }
/*     */     
/* 182 */     } else if (type == Tiles.Tile.TILE_GRASS || type == Tiles.Tile.TILE_REED || type == Tiles.Tile.TILE_LAWN) {
/*     */       
/* 184 */       if (Math.random() < ((Weather.getInstance()).sky.getDayFactor() * 0.2F * sp.getInsectRate()))
/*     */       {
/* 186 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 187 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 188 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + Math.random());
/* 189 */         this.world.getWorldRenderer().addParticle((Particle)new Butterfly(this.world, this.world.getLightManager(0), x, y, z));
/*     */       }
/*     */     
/* 192 */     } else if (type == Tiles.Tile.TILE_KELP) {
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private float getGrassGrowthModifier(Tiles.Tile tileType, byte data) {
/* 200 */     if (tileType == Tiles.Tile.TILE_GRASS) {
/*     */       
/* 202 */       GrassData.GrowthStage growthStage = GrassData.GrowthStage.decodeTileData(data);
/* 203 */       switch (growthStage) {
/*     */         
/*     */         case SHORT:
/* 206 */           return 0.0F;
/*     */         case MEDIUM:
/* 208 */           return 0.05F;
/*     */         case TALL:
/* 210 */           return 0.25F;
/*     */         case null:
/* 212 */           return 0.5F;
/*     */       } 
/* 214 */       return 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 218 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   private float getGrassTreeGrowthModifier(byte data) {
/* 223 */     GrassData.GrowthTreeStage growthTreeStage = GrassData.GrowthTreeStage.decodeTileData(data);
/* 224 */     switch (growthTreeStage) {
/*     */       
/*     */       case SHORT:
/* 227 */         return 0.0F;
/*     */       case MEDIUM:
/* 229 */         return 0.05F;
/*     */       case TALL:
/* 231 */         return 0.25F;
/*     */     } 
/* 233 */     return 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\GrassDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */