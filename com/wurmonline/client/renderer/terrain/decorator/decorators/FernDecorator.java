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
/*     */ public class FernDecorator
/*     */   extends ModelDecorator
/*     */ {
/*     */   private static final int GRASS_TEX_WIDTH = 2;
/*     */   private static final int GRASS_TEX_HEIGHT = 4;
/*     */   
/*     */   public FernDecorator(int numberOfModels, String modelName, boolean rotatedByTerrain, int maxNumberOfModelSparse, int maxNumberOfModelMedium, int maxNumberOfModelDense, int maxNumberOfModelExtreme, boolean forceModelOnTile) {
/*  25 */     super(numberOfModels, modelName, rotatedByTerrain, maxNumberOfModelSparse, maxNumberOfModelMedium, maxNumberOfModelDense, maxNumberOfModelExtreme, forceModelOnTile);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpriteTextureName() {
/*  32 */     return "img.texture.grass2" + this.world.getSeasonManager().getSeasonAppendix();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFlowerType() {
/*  37 */     int t = 100;
/*  38 */     for (int i = 0; i < 6; i++) {
/*     */       
/*  40 */       int v = random.nextInt(7) + 1;
/*  41 */       if (v < t) t = v; 
/*     */     } 
/*  43 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*     */     int mainFlower;
/*     */     float growthModifier;
/*  52 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  54 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/*  55 */     float randomFlowerOdds = random.nextFloat() * 0.07F * sp.getFlowerRate() + 0.005F;
/*     */     
/*  57 */     float mainFlowerOdds = 0.8F;
/*     */ 
/*     */ 
/*     */     
/*  61 */     byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*     */ 
/*     */     
/*  64 */     Tiles.Tile tileType = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/*  65 */     if (tileType.isTree() || tileType.isBush()) {
/*     */ 
/*     */       
/*  68 */       randomFlowerOdds = 0.0F;
/*  69 */       mainFlower = 0;
/*  70 */       if (tileType.usesNewData()) {
/*  71 */         growthModifier = getGrassTreeGrowthModifier(data);
/*     */       } else {
/*  73 */         growthModifier = 0.0F;
/*     */       } 
/*     */     } else {
/*     */       
/*  77 */       mainFlower = GrassData.getFlowerType(data);
/*  78 */       growthModifier = getGrassGrowthModifier(tileType, data);
/*     */     } 
/*     */     
/*  81 */     float uSize = 0.5F;
/*  82 */     float vSize = 0.25F;
/*     */     
/*  84 */     for (int i = 0; i < sprites.length; i++) {
/*     */       float height;
/*  86 */       if (sprites[i] == null)
/*     */       {
/*  88 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  90 */       DecoratorSprite s = sprites[i];
/*     */       
/*  92 */       int type = 0;
/*  93 */       if (random.nextBoolean())
/*     */       
/*     */       { 
/*     */         
/*  97 */         if (random.nextFloat() < 0.8F) type = mainFlower;
/*     */         
/*     */         
/*     */          }
/*     */       
/* 102 */       else if (random.nextFloat() < randomFlowerOdds) { type = getFlowerType(); }
/*     */ 
/*     */       
/* 105 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/* 108 */       if (tileType == Tiles.Tile.TILE_LAWN) {
/*     */ 
/*     */         
/* 111 */         height = 0.3F;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 116 */         height = (random.nextFloat() * random.nextFloat() * 0.9F + 0.3F + growthModifier) * sp.getGrassScale();
/* 117 */         height *= 0.7F;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 122 */       float x = (xTilePosition + random.nextFloat()) * 4.0F;
/* 123 */       float z = (yTilePosition + random.nextFloat()) * 4.0F;
/*     */ 
/*     */       
/* 126 */       float xDrift = (float)Math.sin(dir) * height;
/* 127 */       float yDrift = (float)Math.cos(dir) * height;
/*     */       
/* 129 */       float x0 = x - xDrift;
/* 130 */       float y0 = z - yDrift;
/* 131 */       float x1 = x + xDrift;
/* 132 */       float y1 = z + yDrift;
/*     */       
/* 134 */       s.setPosition(x0, y0, x1, y1);
/* 135 */       s.setSubdivision(5);
/* 136 */       s.setSpriteHeight(height);
/*     */ 
/*     */       
/* 139 */       float br = random.nextFloat() * 0.2F + 0.8F;
/* 140 */       s.setColor(br, br, br);
/*     */       
/* 142 */       float u0 = (type % 2) / 2.0F;
/* 143 */       float v0 = (type / 2) / 4.0F;
/*     */ 
/*     */       
/* 146 */       if ((type / 2 + 1) % 2 == 0) {
/* 147 */         s.setFlipped(true);
/*     */       } else {
/* 149 */         s.setFlipped(false);
/*     */       } 
/* 151 */       s.setTexCoords(u0, v0, 0.5F, 0.25F);
/*     */       
/* 153 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 156 */     return sprites.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 162 */     Tiles.Tile type = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/* 163 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/* 164 */     if (type.isTree()) {
/*     */       
/* 166 */       byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/* 167 */       int age = FoliageAge.getAgeAsByte(data);
/* 168 */       if (age > 6 && Math.random() < (0.2F * sp.getFlowerRate())) {
/*     */         
/* 170 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 171 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 172 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + 0.5D) * age;
/* 173 */         this.world.getWorldRenderer().addParticle((Particle)new Leaf(this.world, this.world.getLightManager(0), x, y, z, this.world.getSeasonManager().getSeasonAppendix()));
/*     */       } 
/*     */       
/* 176 */       if (Math.random() < ((1.0F - (Weather.getInstance()).sky.getDayFactor()) * 0.2F * sp.getFireflyRate()))
/*     */       {
/* 178 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 179 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 180 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() * 0.5D + 0.10000000149011612D);
/* 181 */         this.world.getWorldRenderer().addParticle((Particle)new Firefly(this.world, x, y, z));
/*     */       }
/*     */     
/* 184 */     } else if (type == Tiles.Tile.TILE_GRASS || type == Tiles.Tile.TILE_REED || type == Tiles.Tile.TILE_LAWN) {
/*     */       
/* 186 */       if (Math.random() < ((Weather.getInstance()).sky.getDayFactor() * 0.2F * sp.getInsectRate()))
/*     */       {
/* 188 */         float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 189 */         float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 190 */         float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + Math.random());
/* 191 */         this.world.getWorldRenderer().addParticle((Particle)new Butterfly(this.world, this.world.getLightManager(0), x, y, z));
/*     */       }
/*     */     
/* 194 */     } else if (type == Tiles.Tile.TILE_KELP) {
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private float getGrassGrowthModifier(Tiles.Tile tileType, byte data) {
/* 202 */     if (tileType == Tiles.Tile.TILE_GRASS) {
/*     */       
/* 204 */       GrassData.GrowthStage growthStage = GrassData.GrowthStage.decodeTileData(data);
/* 205 */       switch (growthStage) {
/*     */         
/*     */         case SHORT:
/* 208 */           return 0.0F;
/*     */         case MEDIUM:
/* 210 */           return 0.05F;
/*     */         case TALL:
/* 212 */           return 0.25F;
/*     */         case null:
/* 214 */           return 0.5F;
/*     */       } 
/* 216 */       return 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 220 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   private float getGrassTreeGrowthModifier(byte data) {
/* 225 */     GrassData.GrowthTreeStage growthTreeStage = GrassData.GrowthTreeStage.decodeTileData(data);
/* 226 */     switch (growthTreeStage) {
/*     */       
/*     */       case SHORT:
/* 229 */         return 0.0F;
/*     */       case MEDIUM:
/* 231 */         return 0.05F;
/*     */       case TALL:
/* 233 */         return 0.25F;
/*     */     } 
/* 235 */     return 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\FernDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */