/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.particles.Butterfly;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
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
/*     */ public class LawnGrassDecorator
/*     */   extends TileDecorator
/*     */ {
/*     */   private static final int GRASS_TEX_WIDTH = 1;
/*     */   private static final int GRASS_TEX_HEIGHT = 2;
/*     */   
/*     */   public void render(Queue queue) {}
/*     */   
/*     */   public void gameTick() {
/*  29 */     SeasonManager.SeasonProperties sp = this.world.getSeasonManager().getSeasonProperties();
/*     */     
/*  31 */     if (Math.random() < ((Weather.getInstance()).sky.getDayFactor() * 0.2F * sp.getInsectRate())) {
/*     */       
/*  33 */       float x = (this.xTile + (float)Math.random()) * 4.0F;
/*  34 */       float y = (this.yTile + (float)Math.random()) * 4.0F;
/*  35 */       float z = this.nearTerrainBuffer.getInterpolatedHeight(x, y) + (float)(Math.random() + Math.random());
/*  36 */       this.world.getWorldRenderer().addParticle((Particle)new Butterfly(this.world, this.world.getLightManager(0), x, y, z));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpriteTextureName() {
/*  43 */     return "img.texture.lawn" + this.world.getSeasonManager().getSeasonAppendix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*  52 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  54 */     float uSize = 1.0F;
/*  55 */     float vSize = 0.5F;
/*     */     
/*  57 */     for (int i = 0; i < sprites.length; i++) {
/*     */       
/*  59 */       if (sprites[i] == null)
/*     */       {
/*  61 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  63 */       DecoratorSprite s = sprites[i];
/*     */       
/*  65 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/*  68 */       float height = 0.3F;
/*     */ 
/*     */       
/*  71 */       float x = (xTilePosition + random.nextFloat()) * 4.0F;
/*  72 */       float z = (yTilePosition + random.nextFloat()) * 4.0F;
/*     */ 
/*     */       
/*  75 */       float xDrift = (float)Math.sin(dir) * 0.3F;
/*  76 */       float yDrift = (float)Math.cos(dir) * 0.3F;
/*     */       
/*  78 */       float x0 = x - xDrift;
/*  79 */       float y0 = z - yDrift;
/*  80 */       float x1 = x + xDrift;
/*  81 */       float y1 = z + yDrift;
/*     */       
/*  83 */       s.setPosition(x0, y0, x1, y1);
/*  84 */       s.setSubdivision(5);
/*  85 */       s.setSpriteHeight(0.3F);
/*     */ 
/*     */       
/*  88 */       float br = random.nextFloat() * 0.2F + 0.8F;
/*  89 */       s.setColor(br, br, br);
/*     */       
/*  91 */       int type = random.nextBoolean() ? 0 : 1;
/*     */       
/*  93 */       float u0 = (type % 1) / 1.0F;
/*  94 */       float v0 = (type / 1) / 2.0F;
/*     */ 
/*     */ 
/*     */       
/*  98 */       if ((type / 1 + 1) % 2 == 0) {
/*  99 */         s.setFlipped(true);
/*     */       } else {
/* 101 */         s.setFlipped(false);
/*     */       } 
/* 103 */       s.setTexCoords(u0, v0, 1.0F, 0.5F);
/*     */       
/* 105 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 108 */     return sprites.length;
/*     */   }
/*     */   
/*     */   public void frameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\LawnGrassDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */