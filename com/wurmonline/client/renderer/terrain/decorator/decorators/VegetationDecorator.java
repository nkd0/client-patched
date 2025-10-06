/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class VegetationDecorator
/*     */   extends TileDecorator
/*     */ {
/*     */   private final int texWidth;
/*     */   private final int texHeight;
/*     */   private final int texSprites;
/*     */   private final String textureName;
/*     */   private final float spriteHeight;
/*     */   private final int subdivision;
/*     */   
/*     */   VegetationDecorator(float vegetationHeight, String texName, int texElementsH, int texElementsV, int subdivision) {
/*  36 */     this.textureName = texName;
/*  37 */     this.spriteHeight = vegetationHeight;
/*  38 */     this.texWidth = texElementsH;
/*  39 */     this.texHeight = texElementsV;
/*  40 */     this.texSprites = this.texWidth * this.texHeight;
/*  41 */     this.subdivision = subdivision;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpriteTextureName() {
/*  47 */     return this.textureName + this.world.getSeasonManager().getSeasonAppendix();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/*  53 */     random.setSeed(this.world.getNearTerrainBuffer().getRandomSeed(xTilePosition, yTilePosition));
/*     */     
/*  55 */     int spriteCount = Math.min(24, sprites.length);
/*     */     
/*  57 */     float uSize = 1.0F / this.texWidth;
/*  58 */     float vSize = 1.0F / this.texHeight;
/*     */     
/*  60 */     for (int i = 0; i < spriteCount; i++) {
/*     */       
/*  62 */       if (sprites[i] == null)
/*     */       {
/*  64 */         sprites[i] = new DecoratorSprite();
/*     */       }
/*  66 */       DecoratorSprite s = sprites[i];
/*     */       
/*  68 */       float dir = random.nextFloat() * 3.1415927F * 2.0F;
/*     */ 
/*     */       
/*  71 */       float height = this.spriteHeight * (random.nextFloat() * 0.4F + 1.0F);
/*     */ 
/*     */       
/*  74 */       float x = (xTilePosition + random.nextFloat()) * 4.0F;
/*  75 */       float y = (yTilePosition + random.nextFloat()) * 4.0F;
/*     */ 
/*     */       
/*  78 */       float xDrift = (float)Math.sin(dir) * height;
/*  79 */       float yDrift = (float)Math.cos(dir) * height;
/*     */       
/*  81 */       float x0 = x - xDrift;
/*  82 */       float y0 = y - yDrift;
/*  83 */       float x1 = x + xDrift;
/*  84 */       float y1 = y + yDrift;
/*     */       
/*  86 */       s.setPosition(x0, y0, x1, y1);
/*  87 */       s.setSubdivision(this.subdivision);
/*  88 */       s.setSpriteHeight(height);
/*     */ 
/*     */       
/*  91 */       float br = random.nextFloat() * 0.2F + 0.8F;
/*  92 */       s.setColor(br, br, br);
/*     */       
/*  94 */       int type = random.nextInt(this.texSprites);
/*  95 */       float u0 = (type % this.texWidth) / this.texWidth;
/*  96 */       float v0 = (type / this.texWidth) / this.texHeight;
/*     */ 
/*     */       
/*  99 */       if ((type / this.texWidth + 1) % 2 == 0) {
/* 100 */         s.setFlipped(true);
/*     */       } else {
/* 102 */         s.setFlipped(false);
/*     */       } 
/* 104 */       s.setTexCoords(u0, v0, uSize, vSize);
/*     */       
/* 106 */       s.compile(this.world);
/*     */     } 
/*     */     
/* 109 */     return spriteCount;
/*     */   }
/*     */   
/*     */   public void render(Queue queue) {}
/*     */   
/*     */   public void gameTick() {}
/*     */   
/*     */   public void frameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\VegetationDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */