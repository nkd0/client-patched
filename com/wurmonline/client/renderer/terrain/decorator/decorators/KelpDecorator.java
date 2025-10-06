/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.mesh.GrassData;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class KelpDecorator
/*     */   extends DirtDecorator
/*     */ {
/*     */   private static final int GRASS_TEX_WIDTH = 2;
/*     */   private static final int GRASS_TEX_HEIGHT = 4;
/*     */   
/*     */   public String getSpriteTextureName() {
/*  21 */     return "img.texture.kelp";
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFlowerType() {
/*  26 */     int t = 100;
/*  27 */     for (int i = 0; i < 6; i++) {
/*     */       
/*  29 */       int v = random.nextInt(7) + 1;
/*  30 */       if (v < t) t = v; 
/*     */     } 
/*  32 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*  41 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  43 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/*  44 */     float randomFlowerOdds = random.nextFloat() * 0.07F * sp.getFlowerRate() + 0.005F;
/*     */     
/*  46 */     float mainFlowerOdds = 0.8F;
/*     */     
/*  48 */     byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*  49 */     int mainFlower = GrassData.getFlowerType(data);
/*     */     
/*  51 */     float uSize = 0.5F;
/*  52 */     float vSize = 0.25F;
/*     */     
/*  54 */     for (int i = 0; i < sprites.length; i++) {
/*     */       
/*  56 */       if (sprites[i] == null)
/*     */       {
/*  58 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  60 */       DecoratorSprite s = sprites[i];
/*     */       
/*  62 */       int type = 0;
/*  63 */       if (random.nextBoolean())
/*     */       
/*     */       { 
/*     */         
/*  67 */         if (random.nextFloat() < 0.8F) type = mainFlower;
/*     */         
/*     */         
/*     */          }
/*     */       
/*  72 */       else if (random.nextFloat() < randomFlowerOdds) { type = getFlowerType(); }
/*     */ 
/*     */       
/*  75 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/*  78 */       float height = (random.nextFloat() * random.nextFloat() * 0.9F + 0.3F) * sp.getGrassScale();
/*     */ 
/*     */       
/*  81 */       float x = (xTilePosition + random.nextFloat()) * 4.0F;
/*  82 */       float z = (yTilePosition + random.nextFloat()) * 4.0F;
/*     */ 
/*     */       
/*  85 */       float xDrift = (float)Math.sin(dir) * height;
/*  86 */       float yDrift = (float)Math.cos(dir) * height;
/*     */       
/*  88 */       float x0 = x - xDrift;
/*  89 */       float y0 = z - yDrift;
/*  90 */       float x1 = x + xDrift;
/*  91 */       float y1 = z + yDrift;
/*     */       
/*  93 */       s.setPosition(x0, y0, x1, y1);
/*     */       
/*  95 */       s.setSpriteHeight(height);
/*     */ 
/*     */       
/*  98 */       float br = random.nextFloat() * 0.2F + 0.8F;
/*  99 */       s.setColor(br, br, br);
/*     */       
/* 101 */       float u0 = (type % 2) / 2.0F;
/* 102 */       float v0 = (type / 2) / 4.0F;
/*     */ 
/*     */       
/* 105 */       if ((type / 2 + 1) % 2 == 0) {
/* 106 */         s.setFlipped(true);
/*     */       } else {
/* 108 */         s.setFlipped(false);
/*     */       } 
/* 110 */       s.setTexCoords(u0, v0, 0.5F, 0.25F);
/*     */       
/* 112 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 115 */     return sprites.length;
/*     */   }
/*     */   
/*     */   public void gameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\KelpDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */