/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.renderer.particles.Butterfly;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.mesh.GrassData;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ReedDecorator
/*     */   extends DirtDecorator
/*     */ {
/*     */   private static final int GRASS_TEX_WIDTH = 2;
/*     */   private static final int GRASS_TEX_HEIGHT = 4;
/*     */   
/*     */   public String getSpriteTextureName() {
/*  23 */     return "img.texture.reed" + this.world.getSeasonManager().getSeasonAppendix();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFlowerType() {
/*  28 */     int t = 100;
/*  29 */     for (int i = 0; i < 6; i++) {
/*     */       
/*  31 */       int v = random.nextInt(7) + 1;
/*  32 */       if (v < t) t = v; 
/*     */     } 
/*  34 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*  43 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  45 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/*  46 */     float randomFlowerOdds = random.nextFloat() * 0.07F * sp.getFlowerRate() + 0.005F;
/*     */     
/*  48 */     float mainFlowerOdds = 0.8F;
/*     */     
/*  50 */     byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*  51 */     int mainFlower = GrassData.getFlowerType(data);
/*     */     
/*  53 */     float uSize = 0.5F;
/*  54 */     float vSize = 0.25F;
/*     */     
/*  56 */     for (int i = 0; i < sprites.length; i++) {
/*     */       
/*  58 */       if (sprites[i] == null)
/*     */       {
/*  60 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  62 */       DecoratorSprite s = sprites[i];
/*     */       
/*  64 */       int type = 0;
/*  65 */       if (random.nextBoolean())
/*     */       
/*     */       { 
/*     */         
/*  69 */         if (random.nextFloat() < 0.8F) type = mainFlower;
/*     */         
/*     */         
/*     */          }
/*     */       
/*  74 */       else if (random.nextFloat() < randomFlowerOdds) { type = getFlowerType(); }
/*     */ 
/*     */       
/*  77 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/*  80 */       float height = (random.nextFloat() * random.nextFloat() * 0.9F + 0.3F) * sp.getGrassScale();
/*     */ 
/*     */       
/*  83 */       float x = (xTilePosition + random.nextFloat()) * 4.0F;
/*  84 */       float z = (yTilePosition + random.nextFloat()) * 4.0F;
/*     */ 
/*     */       
/*  87 */       float xDrift = (float)Math.sin(dir) * height;
/*  88 */       float yDrift = (float)Math.cos(dir) * height;
/*     */       
/*  90 */       float x0 = x - xDrift;
/*  91 */       float y0 = z - yDrift;
/*  92 */       float x1 = x + xDrift;
/*  93 */       float y1 = z + yDrift;
/*     */       
/*  95 */       s.setPosition(x0, y0, x1, y1);
/*     */       
/*  97 */       s.setSpriteHeight(height);
/*     */ 
/*     */       
/* 100 */       float br = random.nextFloat() * 0.2F + 0.8F;
/* 101 */       s.setColor(br, br, br);
/*     */       
/* 103 */       float u0 = (type % 2) / 2.0F;
/* 104 */       float v0 = (type / 2) / 4.0F;
/*     */ 
/*     */       
/* 107 */       if ((type / 2 + 1) % 2 == 0) {
/* 108 */         s.setFlipped(true);
/*     */       } else {
/* 110 */         s.setFlipped(false);
/*     */       } 
/* 112 */       s.setTexCoords(u0, v0, 0.5F, 0.25F);
/*     */       
/* 114 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 117 */     return sprites.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 123 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/* 124 */     if (Math.random() < ((Weather.getInstance()).sky.getDayFactor() * 0.2F * sp.getInsectRate())) {
/*     */       
/* 126 */       float x = (this.xTile + (float)Math.random()) * 4.0F;
/* 127 */       float y = (this.yTile + (float)Math.random()) * 4.0F;
/* 128 */       float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + Math.random());
/* 129 */       this.world.getWorldRenderer().addParticle((Particle)new Butterfly(this.world, this.world.getLightManager(0), x, y, z));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\ReedDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */