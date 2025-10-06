/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.mesh.FieldData;
/*     */ import com.wurmonline.mesh.GrassData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TileDecorator
/*     */ {
/*  18 */   static final Random random = new Random();
/*     */   
/*  20 */   private static final GrassDecorator grassDecorator = new GrassDecorator();
/*  21 */   private static final LawnGrassDecorator lawnGrassDecorator = new LawnGrassDecorator();
/*  22 */   private static final FernDecorator fernDecorator = new FernDecorator(3, "model.terrain.decoration.fern", true, 1, 3, 5, 7, false);
/*  23 */   private static final VegetationDecorator reedDecorator = new VegetationDecorator(2.0F, "img.texture.reed", 2, 2, 1);
/*  24 */   private static final VegetationDecorator kelpDecorator = new VegetationDecorator(2.0F, "img.texture.kelp", 2, 2, 1);
/*  25 */   private static final DirtDecorator dirtDecorator = new DirtDecorator();
/*  26 */   private static final MyceliumDecorator myceliumDecorator = new MyceliumDecorator();
/*  27 */   private static final CropDecorator cropDecorator = new CropDecorator();
/*  28 */   private static final LavaDecorator lavaDecorator = new LavaDecorator();
/*  29 */   private static final VegetationDecorator steppeDecorator = new VegetationDecorator(1.0F, "img.texture.steppesprite", 2, 2, 1);
/*  30 */   private static final VegetationDecorator marshDecorator = new VegetationDecorator(1.0F, "img.texture.marshsprite", 2, 2, 1);
/*  31 */   private static final VegetationDecorator tundraDecorator = new VegetationDecorator(0.3F, "img.texture.tundrasprite", 2, 2, 1);
/*  32 */   private static final VegetationDecorator enchantedGrassDecorator = new VegetationDecorator(0.6F, "img.texture.enchantedgrasssprite", 2, 2, 5);
/*  33 */   private static final VegetationDecorator rockDecorator = new VegetationDecorator(0.2F, "img.texture.rocksprite", 2, 2, 1);
/*  34 */   private static final PumpkinDecorator pumpkinDecorator = new PumpkinDecorator();
/*     */   
/*  36 */   private static final TileDecorator[] decorators = new TileDecorator[] { grassDecorator, lawnGrassDecorator, fernDecorator, reedDecorator, kelpDecorator, dirtDecorator, myceliumDecorator, cropDecorator, lavaDecorator, steppeDecorator, marshDecorator, tundraDecorator, enchantedGrassDecorator, rockDecorator, pumpkinDecorator };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected NearTerrainDataBuffer nearTerrainBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int xTile;
/*     */ 
/*     */ 
/*     */   
/*     */   protected int yTile;
/*     */ 
/*     */ 
/*     */   
/*     */   protected World world;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TileDecorator getTileDecorators(World world, int xTile, int yTile) {
/*  60 */     TileDecorator decorator = null;
/*     */ 
/*     */     
/*  63 */     if (world.getCellRenderer().isHouseFloorAtSurfaceAt(xTile, yTile)) {
/*  64 */       return null;
/*     */     }
/*  66 */     NearTerrainDataBuffer nearTerrainBuffer = world.getNearTerrainBuffer();
/*  67 */     random.setSeed(nearTerrainBuffer.getRandomSeed(xTile, yTile));
/*     */     
/*  69 */     Tiles.Tile tile = nearTerrainBuffer.getTileType(xTile, yTile);
/*  70 */     byte data = nearTerrainBuffer.getData(xTile, yTile);
/*     */     
/*  72 */     if (tile == Tiles.Tile.TILE_GRASS) {
/*     */       
/*  74 */       decorator = grassDecorator;
/*     */       
/*  76 */       if (world.getSeasonManager().getSeason() != SeasonManager.Season.WINTER)
/*     */       {
/*     */         
/*  79 */         if (random.nextInt(100) > 90)
/*     */         {
/*     */           
/*  82 */           if (GrassData.GrowthStage.decodeTileData(data) == GrassData.GrowthStage.WILD)
/*     */           {
/*  84 */             decorator = fernDecorator;
/*     */           }
/*     */         }
/*     */       }
/*     */     }
/*  89 */     else if (tile == Tiles.Tile.TILE_LAWN) {
/*     */ 
/*     */       
/*  92 */       if (Options.tileDecorations.value() > 1)
/*     */       {
/*  94 */         if (world.getSeasonManager().getSeason() != SeasonManager.Season.WINTER)
/*     */         {
/*  96 */           decorator = lawnGrassDecorator;
/*     */         }
/*     */       }
/*     */     }
/* 100 */     else if (tile == Tiles.Tile.TILE_KELP) {
/*     */       
/* 102 */       decorator = kelpDecorator;
/*     */     }
/* 104 */     else if (tile == Tiles.Tile.TILE_REED) {
/*     */       
/* 106 */       decorator = reedDecorator;
/*     */     }
/* 108 */     else if (tile == Tiles.Tile.TILE_TREE) {
/* 109 */       decorator = grassDecorator;
/* 110 */     } else if (tile == Tiles.Tile.TILE_BUSH) {
/* 111 */       decorator = grassDecorator;
/* 112 */     } else if (tile == Tiles.Tile.TILE_DIRT) {
/* 113 */       decorator = dirtDecorator;
/* 114 */     } else if (tile == Tiles.Tile.TILE_MYCELIUM || tile == Tiles.Tile.TILE_MYCELIUM_TREE || tile == Tiles.Tile.TILE_MYCELIUM_BUSH || tile == Tiles.Tile.TILE_MYCELIUM_LAWN) {
/* 115 */       decorator = myceliumDecorator;
/* 116 */     } else if (tile.isMycelium() && (tile.isTree() || tile.isBush())) {
/* 117 */       decorator = myceliumDecorator;
/* 118 */     } else if (tile.isTundra() && (tile.isTree() || tile.isBush())) {
/* 119 */       decorator = tundraDecorator;
/* 120 */     } else if (tile.usesNewData() && tile.isNormal() && (tile.isTree() || tile.isBush())) {
/*     */       
/* 122 */       GrassData.GrowthTreeStage growth = GrassData.GrowthTreeStage.decodeTileData(data);
/* 123 */       if (growth == GrassData.GrowthTreeStage.LAWN) {
/*     */ 
/*     */         
/* 126 */         if (Options.tileDecorations.value() > 1)
/*     */         {
/* 128 */           if (world.getSeasonManager().getSeason() != SeasonManager.Season.WINTER)
/*     */           {
/* 130 */             decorator = lawnGrassDecorator;
/*     */           }
/*     */         }
/*     */       } else {
/*     */         
/* 135 */         decorator = grassDecorator;
/*     */       } 
/* 137 */     } else if (tile == Tiles.Tile.TILE_FIELD || tile == Tiles.Tile.TILE_FIELD2) {
/*     */       
/* 139 */       if (FieldData.getType(tile, data) == 5 || 
/* 140 */         FieldData.getType(tile, data) == 15) {
/* 141 */         decorator = pumpkinDecorator;
/*     */       } else {
/* 143 */         decorator = cropDecorator;
/*     */       } 
/* 145 */     } else if (tile == Tiles.Tile.TILE_LAVA) {
/* 146 */       decorator = lavaDecorator;
/* 147 */     } else if (tile == Tiles.Tile.TILE_STEPPE) {
/* 148 */       decorator = steppeDecorator;
/* 149 */     } else if (tile == Tiles.Tile.TILE_MARSH) {
/* 150 */       decorator = marshDecorator;
/* 151 */     } else if (tile.isEnchanted()) {
/* 152 */       decorator = enchantedGrassDecorator;
/* 153 */     } else if (tile == Tiles.Tile.TILE_TUNDRA) {
/* 154 */       decorator = tundraDecorator;
/* 155 */     } else if (tile == Tiles.Tile.TILE_ROCK || tile == Tiles.Tile.TILE_MINE_DOOR_STONE) {
/* 156 */       decorator = rockDecorator;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     if (decorator != null) {
/*     */       
/* 167 */       decorator.nearTerrainBuffer = nearTerrainBuffer;
/* 168 */       decorator.xTile = xTile;
/* 169 */       decorator.yTile = yTile;
/* 170 */       decorator.world = world;
/*     */     } 
/*     */     
/* 173 */     return decorator;
/*     */   }
/*     */ 
/*     */   
/*     */   public static TileDecorator[] getAllDecorators() {
/* 178 */     return decorators;
/*     */   }
/*     */   
/*     */   public abstract void render(Queue paramQueue);
/*     */   
/*     */   public abstract void frameTick();
/*     */   
/*     */   public abstract void gameTick();
/*     */   
/*     */   public abstract String getSpriteTextureName();
/*     */   
/*     */   public abstract int addSprites(DecoratorSprite[] paramArrayOfDecoratorSprite, int paramInt1, int paramInt2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\TileDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */