/*     */ package com.wurmonline.client.sound;
/*     */ 
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import com.wurmonline.shared.constants.SoundNames;
/*     */ 
/*     */ public final class MovementSound
/*     */   implements SoundNames {
/*     */   public enum MovementType {
/*  10 */     WALK, ROLL, FLOAT; }
/*     */   
/*     */   public enum MovementSwim {
/*  13 */     SWIM, NOSWIM, HEIGHT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMovementSound(int counter, float modelsHPos, float modelHeight, float walkSpeed, byte tileType, MovementType movementType, BridgeConstants.BridgeMaterial bridgeMaterial, MovementSwim swim) {
/*  25 */     switch (movementType) {
/*     */       
/*     */       case WALK:
/*  28 */         return getFootstepSound(counter, modelsHPos, modelHeight, walkSpeed, tileType, bridgeMaterial, swim);
/*     */       case ROLL:
/*  30 */         return getWheelSound(counter);
/*     */       case FLOAT:
/*  32 */         return getFloatSound(counter);
/*     */     } 
/*  34 */     return getFootstepSound(counter, modelsHPos, modelHeight, walkSpeed, tileType, bridgeMaterial, swim);
/*     */   }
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
/*     */   private static String getFootstepSound(int counter, float modelsHPos, float modelHeight, float walkSpeed, byte tileType, BridgeConstants.BridgeMaterial bridgeMaterial, MovementSwim swim) {
/*  51 */     if (swim == MovementSwim.SWIM || (swim == MovementSwim.HEIGHT && modelsHPos + modelHeight / 3.0F < 0.0F)) {
/*     */       
/*  53 */       if (walkSpeed == 0.0F)
/*     */       {
/*  55 */         return "sound.7.1.006.0022.001";
/*     */       }
/*  57 */       if (walkSpeed > 0.1D)
/*  58 */         return "sound.7.1.006.0020.001"; 
/*  59 */       return "sound.7.1.006.0021.001";
/*     */     } 
/*     */ 
/*     */     
/*  63 */     if (bridgeMaterial != null) {
/*     */       
/*  65 */       String returnString = getBridgeSound(bridgeMaterial, counter);
/*  66 */       if (!returnString.isEmpty())
/*     */       {
/*  68 */         return returnString;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  73 */     if (modelsHPos < 0.0F)
/*     */     {
/*     */       
/*  76 */       if (modelsHPos <= 1.53D || (tileType != Tiles.Tile.TILE_PLANKS.id && tileType != Tiles.Tile.TILE_PLANKS_TARRED.id && tileType != Tiles.Tile.TILE_STONE_SLABS.id && tileType != Tiles.Tile.TILE_SLATE_SLABS.id && tileType != Tiles.Tile.TILE_SLATE_BRICKS.id && tileType != Tiles.Tile.TILE_SANDSTONE_SLABS.id && tileType != Tiles.Tile.TILE_SANDSTONE_BRICKS.id && tileType != Tiles.Tile.TILE_MARBLE_SLABS.id && tileType != Tiles.Tile.TILE_MARBLE_BRICKS.id && tileType != Tiles.Tile.TILE_POTTERY_BRICKS.id))
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  87 */         switch (counter) {
/*     */           
/*     */           case 1:
/*  90 */             return "sound.7.1.006.0011.001";
/*     */           case 2:
/*  92 */             return "sound.7.1.006.0011.002";
/*     */           case 3:
/*  94 */             return "sound.7.1.006.0011.003";
/*     */           case 4:
/*  96 */             return "sound.7.1.006.0011.004";
/*     */           case 5:
/*  98 */             return "sound.7.1.006.0011.005";
/*     */           case 6:
/* 100 */             return "sound.7.1.006.0011.006";
/*     */         } 
/*     */ 
/*     */       
/*     */       }
/*     */     }
/* 106 */     Tiles.Tile tile = Tiles.getTile(tileType);
/*     */     
/* 108 */     if (tileType == Tiles.Tile.TILE_GRASS.id || tileType == Tiles.Tile.TILE_MOSS.id || tileType == Tiles.Tile.TILE_MYCELIUM.id || tileType == Tiles.Tile.TILE_ENCHANTED_GRASS.id || tile.isTree() || tile.isBush())
/*     */     {
/* 110 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 113 */           return "sound.7.1.006.0002.001";
/*     */         case 2:
/* 115 */           return "sound.7.1.006.0002.002";
/*     */         case 3:
/* 117 */           return "sound.7.1.006.0002.003";
/*     */         case 4:
/* 119 */           return "sound.7.1.006.0002.004";
/*     */         case 5:
/* 121 */           return "sound.7.1.006.0002.005";
/*     */         case 6:
/* 123 */           return "sound.7.1.006.0002.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 128 */     if (tileType == Tiles.Tile.TILE_ROCK.id || tileType == Tiles.Tile.TILE_CLIFF.id || Tiles.isMineDoor(tileType))
/*     */     {
/* 130 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 133 */           return "sound.7.1.006.0001.001";
/*     */         case 2:
/* 135 */           return "sound.7.1.006.0001.002";
/*     */         case 3:
/* 137 */           return "sound.7.1.006.0001.003";
/*     */         case 4:
/* 139 */           return "sound.7.1.006.0001.004";
/*     */         case 5:
/* 141 */           return "sound.7.1.006.0001.005";
/*     */         case 6:
/* 143 */           return "sound.7.1.006.0001.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 148 */     if (tileType == Tiles.Tile.TILE_PLANKS.id || tileType == Tiles.Tile.TILE_PLANKS_TARRED.id)
/*     */     {
/* 150 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 153 */           return "sound.7.1.006.0006.001";
/*     */         case 2:
/* 155 */           return "sound.7.1.006.0006.002";
/*     */         case 3:
/* 157 */           return "sound.7.1.006.0006.003";
/*     */         case 4:
/* 159 */           return "sound.7.1.006.0006.004";
/*     */         case 5:
/* 161 */           return "sound.7.1.006.0006.005";
/*     */         case 6:
/* 163 */           return "sound.7.1.006.0006.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 168 */     if (tileType == Tiles.Tile.TILE_COBBLESTONE.id || tileType == Tiles.Tile.TILE_COBBLESTONE_ROUND.id || tileType == Tiles.Tile.TILE_COBBLESTONE_ROUGH.id || tileType == Tiles.Tile.TILE_SLATE_BRICKS.id || tileType == Tiles.Tile.TILE_MARBLE_BRICKS.id || tileType == Tiles.Tile.TILE_SANDSTONE_BRICKS.id || tileType == Tiles.Tile.TILE_POTTERY_BRICKS.id)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 173 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 176 */           return "sound.7.1.006.0003.001";
/*     */         case 2:
/* 178 */           return "sound.7.1.006.0003.002";
/*     */         case 3:
/* 180 */           return "sound.7.1.006.0003.003";
/*     */         case 4:
/* 182 */           return "sound.7.1.006.0003.004";
/*     */         case 5:
/* 184 */           return "sound.7.1.006.0003.005";
/*     */         case 6:
/* 186 */           return "sound.7.1.006.0003.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 191 */     if (tileType == Tiles.Tile.TILE_DIRT.id || tileType == Tiles.Tile.TILE_DIRT_PACKED.id || tileType == Tiles.Tile.TILE_FIELD.id || tileType == Tiles.Tile.TILE_FIELD2.id)
/*     */     {
/*     */       
/* 194 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 197 */           return "sound.7.1.006.0004.001";
/*     */         case 2:
/* 199 */           return "sound.7.1.006.0004.002";
/*     */         case 3:
/* 201 */           return "sound.7.1.006.0004.003";
/*     */         case 4:
/* 203 */           return "sound.7.1.006.0004.004";
/*     */         case 5:
/* 205 */           return "sound.7.1.006.0004.005";
/*     */         case 6:
/* 207 */           return "sound.7.1.006.0004.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 212 */     if (tileType == Tiles.Tile.TILE_GRAVEL.id)
/*     */     {
/* 214 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 217 */           return "sound.7.1.006.0005.001";
/*     */         case 2:
/* 219 */           return "sound.7.1.006.0005.002";
/*     */         case 3:
/* 221 */           return "sound.7.1.006.0005.003";
/*     */         case 4:
/* 223 */           return "sound.7.1.006.0005.004";
/*     */         case 5:
/* 225 */           return "sound.7.1.006.0005.005";
/*     */         case 6:
/* 227 */           return "sound.7.1.006.0005.006";
/*     */       } 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 233 */     if (tileType == Tiles.Tile.TILE_STONE_SLABS.id || tileType == Tiles.Tile.TILE_SLATE_SLABS.id || tileType == Tiles.Tile.TILE_MARBLE_SLABS.id || tileType == Tiles.Tile.TILE_SANDSTONE_SLABS.id)
/*     */     {
/*     */       
/* 236 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 239 */           return "sound.7.1.006.0007.001";
/*     */         case 2:
/* 241 */           return "sound.7.1.006.0007.002";
/*     */         case 3:
/* 243 */           return "sound.7.1.006.0007.003";
/*     */         case 4:
/* 245 */           return "sound.7.1.006.0007.004";
/*     */         case 5:
/* 247 */           return "sound.7.1.006.0007.005";
/*     */         case 6:
/* 249 */           return "sound.7.1.006.0007.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 254 */     if (tileType == Tiles.Tile.TILE_SAND.id)
/*     */     {
/* 256 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 259 */           return "sound.7.1.006.0008.001";
/*     */         case 2:
/* 261 */           return "sound.7.1.006.0008.002";
/*     */         case 3:
/* 263 */           return "sound.7.1.006.0008.003";
/*     */         case 4:
/* 265 */           return "sound.7.1.006.0008.004";
/*     */         case 5:
/* 267 */           return "sound.7.1.006.0008.005";
/*     */         case 6:
/* 269 */           return "sound.7.1.006.0008.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 274 */     if (tileType == Tiles.Tile.TILE_STEPPE.id || tileType == Tiles.Tile.TILE_PEAT.id)
/*     */     {
/* 276 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 279 */           return "sound.7.1.006.0009.001";
/*     */         case 2:
/* 281 */           return "sound.7.1.006.0009.002";
/*     */         case 3:
/* 283 */           return "sound.7.1.006.0009.003";
/*     */         case 4:
/* 285 */           return "sound.7.1.006.0009.004";
/*     */         case 5:
/* 287 */           return "sound.7.1.006.0009.005";
/*     */         case 6:
/* 289 */           return "sound.7.1.006.0009.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 294 */     if (tileType == Tiles.Tile.TILE_CAVE.id || tileType == Tiles.Tile.TILE_CAVE_EXIT.id || tileType == Tiles.Tile.TILE_CAVE_WALL.id || 
/* 295 */       Tiles.isReinforcedFloor(tileType))
/*     */     {
/* 297 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 300 */           return "sound.7.1.006.0010.001";
/*     */         case 2:
/* 302 */           return "sound.7.1.006.0010.002";
/*     */         case 3:
/* 304 */           return "sound.7.1.006.0010.003";
/*     */         case 4:
/* 306 */           return "sound.7.1.006.0010.004";
/*     */         case 5:
/* 308 */           return "sound.7.1.006.0010.005";
/*     */         case 6:
/* 310 */           return "sound.7.1.006.0010.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 315 */     if (tileType == Tiles.Tile.TILE_CLAY.id || tileType == Tiles.Tile.TILE_MARSH.id || tileType == Tiles.Tile.TILE_TAR.id)
/*     */     {
/* 317 */       switch (counter) {
/*     */         
/*     */         case 1:
/* 320 */           return "sound.7.1.006.0011.001";
/*     */         case 2:
/* 322 */           return "sound.7.1.006.0011.002";
/*     */         case 3:
/* 324 */           return "sound.7.1.006.0011.003";
/*     */         case 4:
/* 326 */           return "sound.7.1.006.0011.004";
/*     */         case 5:
/* 328 */           return "sound.7.1.006.0011.005";
/*     */         case 6:
/* 330 */           return "sound.7.1.006.0011.006";
/*     */       } 
/*     */ 
/*     */     
/*     */     }
/* 335 */     switch (counter) {
/*     */       
/*     */       case 1:
/* 338 */         return "sound.7.1.006.0004.001";
/*     */       case 2:
/* 340 */         return "sound.7.1.006.0004.002";
/*     */       case 3:
/* 342 */         return "sound.7.1.006.0004.003";
/*     */       case 4:
/* 344 */         return "sound.7.1.006.0004.004";
/*     */       case 5:
/* 346 */         return "sound.7.1.006.0004.005";
/*     */       case 6:
/* 348 */         return "sound.7.1.006.0004.006";
/*     */     } 
/*     */ 
/*     */     
/* 352 */     return "sound.7.1.006.0004.001";
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getWheelSound(int counter) {
/* 357 */     switch (counter) {
/*     */       
/*     */       case 1:
/* 360 */         return "sound.7.1.006.0023.001";
/*     */       case 2:
/* 362 */         return "sound.7.1.006.0023.002";
/*     */       case 3:
/* 364 */         return "sound.7.1.006.0023.003";
/*     */       case 4:
/* 366 */         return "sound.7.1.006.0023.004";
/*     */       case 5:
/* 368 */         return "sound.7.1.006.0023.005";
/*     */       case 6:
/* 370 */         return "sound.7.1.006.0023.006";
/*     */     } 
/*     */ 
/*     */     
/* 374 */     return "sound.7.1.006.0023.001";
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getBridgeSound(BridgeConstants.BridgeMaterial bridgeMaterial, int counter) {
/* 379 */     if (bridgeMaterial != null)
/*     */     {
/* 381 */       if (bridgeMaterial == BridgeConstants.BridgeMaterial.WOOD || bridgeMaterial == BridgeConstants.BridgeMaterial.ROPE) {
/*     */         
/* 383 */         switch (counter) {
/*     */           
/*     */           case 1:
/* 386 */             return "sound.7.1.006.0006.001";
/*     */           case 2:
/* 388 */             return "sound.7.1.006.0006.002";
/*     */           case 3:
/* 390 */             return "sound.7.1.006.0006.003";
/*     */           case 4:
/* 392 */             return "sound.7.1.006.0006.004";
/*     */           case 5:
/* 394 */             return "sound.7.1.006.0006.005";
/*     */           case 6:
/* 396 */             return "sound.7.1.006.0006.006";
/*     */         } 
/*     */ 
/*     */ 
/*     */       
/* 401 */       } else if (bridgeMaterial == BridgeConstants.BridgeMaterial.BRICK || bridgeMaterial == BridgeConstants.BridgeMaterial.MARBLE) {
/*     */         
/* 403 */         switch (counter) {
/*     */           
/*     */           case 1:
/* 406 */             return "sound.7.1.006.0003.001";
/*     */           case 2:
/* 408 */             return "sound.7.1.006.0003.002";
/*     */           case 3:
/* 410 */             return "sound.7.1.006.0003.003";
/*     */           case 4:
/* 412 */             return "sound.7.1.006.0003.004";
/*     */           case 5:
/* 414 */             return "sound.7.1.006.0003.005";
/*     */           case 6:
/* 416 */             return "sound.7.1.006.0003.006";
/*     */         } 
/*     */ 
/*     */ 
/*     */       
/*     */       } 
/*     */     }
/* 423 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getFloatSound(int counter) {
/* 428 */     return "sound.not.implemented";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\MovementSound.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */