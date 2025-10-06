/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.renderer.cave.CaveBufferChangeListener;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import javax.vecmath.Matrix4f;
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
/*     */ public final class CaveDataBuffer
/*     */   implements TerrainDataInformationProvider, IDataBuffer
/*     */ {
/*     */   public static final int NO_ENTRANCE = -1;
/*     */   public static final int ENTRANCE_SOUTH_BORDER = 0;
/*     */   public static final int ENTRANCE_EAST_BORDER = 1;
/*     */   public static final int ENTRANCE_NORTH_BORDER = 2;
/*     */   public static final int ENTRANCE_WEST_BORDER = 3;
/*     */   private static final short NO_DATA = -100;
/*     */   private static final int CAVE_GRID_SIZE = 64;
/*     */   private static final float HALF_TILE_WIDTH_SCALED = 20.0F;
/*  36 */   private final short[] floors = new short[4096];
/*  37 */   private final short[] ceilings = new short[4096];
/*  38 */   private final byte[] types = new byte[4096];
/*  39 */   private final byte[] tempTypes = new byte[4096];
/*  40 */   private final boolean[] tempTypesChanged = new boolean[4096];
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  45 */   private byte[] extras = new byte[4096];
/*     */   
/*  47 */   private short[] waterHeight = new short[4096];
/*     */   
/*  49 */   private short maxx = Short.MIN_VALUE;
/*  50 */   private short minx = Short.MAX_VALUE;
/*  51 */   private short maxy = Short.MIN_VALUE;
/*  52 */   private short miny = Short.MAX_VALUE;
/*     */   
/*  54 */   private CaveBufferChangeListener[] listeners = new CaveBufferChangeListener[0];
/*     */   private final World world;
/*     */   private boolean inWater = false;
/*  57 */   private float dominationPercent = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   CaveDataBuffer(World aworld) {
/*  67 */     this.world = aworld;
/*  68 */     clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  76 */     for (int x = 0; x < 64; x++) {
/*     */       
/*  78 */       for (int y = 0; y < 64; y++) {
/*     */         
/*  80 */         int p = getOffset(x, y);
/*  81 */         this.types[p] = Tiles.Tile.TILE_CAVE_WALL.id;
/*  82 */         this.tempTypes[p] = -1;
/*  83 */         this.tempTypesChanged[p] = false;
/*  84 */         this.floors[p] = -100;
/*  85 */         this.ceilings[p] = -100;
/*     */       } 
/*     */     } 
/*  88 */     for (int i = 0; i < this.listeners.length; i++)
/*     */     {
/*  90 */       this.listeners[i].caveChanged(0, 0, 4096, 4096, true);
/*     */     }
/*  92 */     if (this.world.getCollisionManager() != null)
/*  93 */       this.world.getCollisionManager().removeCaveLines(); 
/*  94 */     this.maxx = Short.MIN_VALUE;
/*  95 */     this.minx = Short.MAX_VALUE;
/*  96 */     this.maxy = Short.MIN_VALUE;
/*  97 */     this.miny = Short.MAX_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getOffset(int x, int y) {
/* 102 */     return x & 0x3F | (y & 0x3F) << 6;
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
/*     */   public short getRawFloor(int x, int y) {
/* 116 */     if (x > this.maxx || x < this.minx || y > this.maxy || y < this.miny)
/* 117 */       return -100; 
/* 118 */     return this.floors[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAdjustedFloor(int x, int y) {
/* 123 */     return getRawFloor(x, y) / 10.0F;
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
/*     */   public float getExtrapolatedFloor(float x, float y, int tileBorder) {
/* 137 */     float adx = x;
/* 138 */     float ady = y;
/* 139 */     if (tileBorder == 8 && !isFloor(x, y))
/* 140 */       ady += 0.2F; 
/* 141 */     if (tileBorder == 10 && !isFloor(x, y))
/* 142 */       ady -= 0.2F; 
/* 143 */     if (tileBorder == 11 && !isFloor(x, y))
/* 144 */       adx -= 0.2F; 
/* 145 */     if (tileBorder == 9 && !isFloor(x, y))
/* 146 */       adx += 0.2F; 
/* 147 */     float xFraction = adx / 4.0F;
/* 148 */     float yFraction = ady / 4.0F;
/* 149 */     int xInt = (int)Math.floor(xFraction);
/* 150 */     int yInt = (int)Math.floor(yFraction);
/*     */     
/* 152 */     float dx = xFraction - xInt;
/* 153 */     float dy = yFraction - yInt;
/*     */     
/* 155 */     float h0 = getInterpolatedFloor((xInt * 4), (yInt * 4));
/* 156 */     float h1 = getInterpolatedFloor((xInt * 4 + 4), (yInt * 4));
/* 157 */     float h2 = getInterpolatedFloor((xInt * 4), (yInt * 4 + 4));
/* 158 */     float h3 = getInterpolatedFloor((xInt * 4 + 4), (yInt * 4 + 4));
/*     */     
/* 160 */     return h0 * (1.0F - dx) * (1.0F - dy) + h1 * dx * (1.0F - dy) + h2 * (1.0F - dx) * dy + h3 * dx * dy;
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
/*     */   public float getInterpolatedFloor(float x, float y) {
/* 177 */     float xFraction = x / 4.0F;
/* 178 */     float yFraction = y / 4.0F;
/* 179 */     int xInt = (int)Math.floor(xFraction);
/* 180 */     int yInt = (int)Math.floor(yFraction);
/*     */     
/* 182 */     float dx = xFraction - xInt;
/* 183 */     float dy = yFraction - yInt;
/*     */     
/* 185 */     short h0 = getRawFloor(xInt, yInt);
/* 186 */     short h1 = getRawFloor(xInt + 1, yInt);
/* 187 */     short h2 = getRawFloor(xInt, yInt + 1);
/* 188 */     short h3 = getRawFloor(xInt + 1, yInt + 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 196 */     return (h0 * (1.0F - dx) * (1.0F - dy) + h1 * dx * (1.0F - dy) + h2 * (1.0F - dx) * dy + h3 * dx * dy) / 10.0F;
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
/*     */   public final void getNormal(float worldX, float worldY, float[] norm) {
/* 209 */     float c0x, c0y, c0z, c1x, c1y, c1z, preciseTileX = worldX / 4.0F;
/* 210 */     float preciseTileY = worldY / 4.0F;
/* 211 */     int tileX = (int)Math.floor(preciseTileX);
/* 212 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 214 */     float dx = preciseTileX - tileX;
/* 215 */     float dy = preciseTileY - tileY;
/*     */     
/* 217 */     float h0 = getRawFloor(tileX, tileY);
/* 218 */     float h1 = getRawFloor(tileX + 1, tileY);
/* 219 */     float h2 = getRawFloor(tileX, tileY + 1);
/* 220 */     float h3 = getRawFloor(tileX + 1, tileY + 1);
/*     */     
/* 222 */     if (h0 == -100.0F || h1 == -100.0F || h2 == -100.0F || h3 == -100.0F) {
/*     */       
/* 224 */       norm[0] = 0.0F;
/* 225 */       norm[1] = 0.0F;
/* 226 */       norm[2] = 1.0F;
/*     */       
/*     */       return;
/*     */     } 
/* 230 */     float hM = 0.25F * (h0 + h1 + h2 + h3);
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
/* 244 */     if (dx < 0.5D) {
/*     */       
/* 246 */       if (2.0D * (0.5D - dx) - dy > 0.0D)
/*     */       {
/* 248 */         c0x = -20.0F; c0y = 20.0F; c0z = h2 - hM;
/* 249 */         c1x = -20.0F; c1y = -20.0F; c1z = h0 - hM;
/*     */ 
/*     */       
/*     */       }
/* 253 */       else if (dy < 0.5D)
/*     */       {
/* 255 */         c0x = -20.0F; c0y = -20.0F; c0z = h0 - hM;
/* 256 */         c1x = 20.0F; c1y = -20.0F; c1z = h1 - hM;
/*     */       }
/*     */       else
/*     */       {
/* 260 */         c0x = 20.0F; c0y = 20.0F; c0z = h3 - hM;
/* 261 */         c1x = -20.0F; c1y = 20.0F; c1z = h2 - hM;
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 267 */     else if (2.0D * (dx - 0.5D) - dy > 0.0D) {
/*     */       
/* 269 */       c0x = 20.0F; c0y = -20.0F; c0z = h1 - hM;
/* 270 */       c1x = 20.0F; c1y = 20.0F; c1z = h3 - hM;
/*     */ 
/*     */     
/*     */     }
/* 274 */     else if (dy < 0.5D) {
/*     */       
/* 276 */       c0x = -20.0F; c0y = -20.0F; c0z = h0 - hM;
/* 277 */       c1x = 20.0F; c1y = -20.0F; c1z = h1 - hM;
/*     */     }
/*     */     else {
/*     */       
/* 281 */       c0x = 20.0F; c0y = 20.0F; c0z = h3 - hM;
/* 282 */       c1x = -20.0F; c1y = 20.0F; c1z = h2 - hM;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 287 */     norm[0] = c0y * c1z - c0z * c1y;
/* 288 */     norm[1] = c0z * c1x - c0x * c1z;
/* 289 */     norm[2] = c0x * c1y - c0y * c1x;
/*     */     
/* 291 */     float sqrlength = norm[0] * norm[0] + norm[1] * norm[1] + norm[2] * norm[2];
/* 292 */     if (Math.abs(sqrlength - 1.0F) > 0.001F) {
/*     */       
/* 294 */       float invlength = 1.0F / (float)Math.sqrt(sqrlength);
/* 295 */       norm[0] = norm[0] * invlength;
/* 296 */       norm[1] = norm[1] * invlength;
/* 297 */       norm[2] = norm[2] * invlength;
/*     */     }
/*     */     else {
/*     */       
/* 301 */       norm[0] = 0.0F;
/* 302 */       norm[1] = 0.0F;
/* 303 */       norm[2] = 1.0F;
/*     */     } 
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
/*     */   public short getRawCeiling(int x, int y) {
/* 318 */     if (x > this.maxx || x < this.minx || y > this.maxy || y < this.miny)
/* 319 */       return -100; 
/* 320 */     return this.ceilings[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAdjustedCeiling(int x, int y) {
/* 325 */     return getRawCeiling(x, y) / 10.0F;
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
/*     */   public float getInterpolatedCeiling(float x, float y) {
/* 339 */     float xFraction = x / 4.0F;
/* 340 */     float yFraction = y / 4.0F;
/* 341 */     int xInt = (int)Math.floor(xFraction);
/* 342 */     int yInt = (int)Math.floor(yFraction);
/*     */     
/* 344 */     float dx = xFraction - xInt;
/* 345 */     float dy = yFraction - yInt;
/*     */     
/* 347 */     short h0 = getRawCeiling(xInt, yInt);
/* 348 */     short h1 = getRawCeiling(xInt + 1, yInt);
/* 349 */     short h2 = getRawCeiling(xInt, yInt + 1);
/* 350 */     short h3 = getRawCeiling(xInt + 1, yInt + 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 358 */     return (h0 * (1.0F - dx) * (1.0F - dy) + h1 * dx * (1.0F - dy) + h2 * (1.0F - dx) * dy + h3 * dx * dy) / 10.0F;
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
/*     */   byte getRawType(int x, int y) {
/* 375 */     if (x > this.maxx || x < this.minx || y > this.maxy || y < this.miny)
/* 376 */       return Tiles.Tile.TILE_CAVE_WALL.id; 
/* 377 */     return this.types[getOffset(x, y)];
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
/*     */   public Tiles.Tile getTileType(int x, int y) {
/* 392 */     return Tiles.getTile(getRawType(x, y));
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
/*     */   byte getRawTempType(int x, int y) {
/* 406 */     return this.tempTypes[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasTempType(int x, int y) {
/* 411 */     return (getRawTempType(x, y) != -1);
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
/*     */   public Tiles.Tile getTileTempType(int x, int y) {
/* 425 */     return Tiles.getTile(getRawTempType(x, y));
/*     */   }
/*     */ 
/*     */   
/*     */   public void putTempType(int x, int y, byte tempType) {
/* 430 */     this.tempTypes[getOffset(x, y)] = tempType;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTempTypesChanged(int x, int y, boolean tempTypesChanged) {
/* 435 */     this.tempTypesChanged[getOffset(x, y)] = tempTypesChanged;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasTempTypesChanged(int x, int y) {
/* 440 */     return this.tempTypesChanged[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final byte getExtra(int x, int y) {
/* 445 */     return this.extras[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final short getWaterHeight(int x, int y) {
/* 450 */     return this.waterHeight[getOffset(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final void putWaterHeight(int x, int y, short height) {
/* 455 */     this.waterHeight[getOffset(x, y)] = height;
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
/*     */   public void tileStrip(short xStart, short yStart, short width, short height, int[][] tiles, short[][] waterHeights, byte[][] extra) {
/* 483 */     if (xStart + width - 1 > this.maxx) {
/*     */       
/* 485 */       this.maxx = (short)(xStart + width - 1);
/* 486 */       this.minx = (short)(xStart + width - 64);
/*     */     }
/* 488 */     else if (xStart < this.minx) {
/*     */       
/* 490 */       this.minx = xStart;
/* 491 */       this.maxx = (short)(xStart + 63);
/*     */     } 
/*     */     
/* 494 */     if (yStart + height - 1 > this.maxy) {
/*     */       
/* 496 */       this.maxy = (short)(yStart + height - 1);
/* 497 */       this.miny = (short)(yStart + height - 64);
/*     */     }
/* 499 */     else if (yStart < this.miny) {
/*     */       
/* 501 */       this.miny = yStart;
/* 502 */       this.maxy = (short)(yStart + 63);
/*     */     } 
/*     */     
/* 505 */     boolean heightsChanged = false;
/*     */     
/* 507 */     for (int x = xStart; x < xStart + width; x++) {
/*     */       
/* 509 */       for (int y = yStart; y < yStart + height; y++) {
/*     */         
/* 511 */         int tile = tiles[x - xStart][y - yStart];
/* 512 */         int offset = getOffset(x, y);
/*     */         
/* 514 */         heightsChanged |= putHeights(offset, Tiles.decodeHeight(tile), Tiles.decodeData(tile));
/* 515 */         this.types[offset] = Tiles.decodeType(tile);
/* 516 */         this.extras[offset] = extra[x - xStart][y - yStart];
/* 517 */         putWaterHeight(x, y, waterHeights[x - xStart][y - yStart]);
/*     */       } 
/*     */     } 
/*     */     
/* 521 */     refreshCollision(xStart, yStart, width, height);
/*     */     
/* 523 */     for (int i = 0; i < this.listeners.length; i++)
/*     */     {
/* 525 */       this.listeners[i].caveChanged(xStart, yStart, xStart + width, yStart + height, heightsChanged);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final boolean putHeights(int offset, short floor, byte height) {
/* 532 */     short ceiling = (short)(floor + (height & 0xFF));
/* 533 */     if (floor == this.floors[offset] && ceiling == this.ceilings[offset])
/*     */     {
/* 535 */       return false;
/*     */     }
/* 537 */     this.floors[offset] = floor;
/* 538 */     this.ceilings[offset] = ceiling;
/* 539 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCaveEntranceBorder(int x, int y) {
/* 544 */     if (getTileType(x, y) != Tiles.Tile.TILE_CAVE_EXIT)
/*     */     {
/* 546 */       return -1;
/*     */     }
/*     */ 
/*     */     
/* 550 */     if (isOnExitBorder(x, y)) {
/*     */ 
/*     */       
/* 553 */       if (isOnExitBorder(x + 1, y))
/*     */       {
/* 555 */         return 2;
/*     */       }
/* 557 */       return 3;
/*     */     } 
/*     */ 
/*     */     
/* 561 */     if (isOnExitBorder(x + 1, y))
/*     */     {
/* 563 */       return 1;
/*     */     }
/* 565 */     return 0;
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
/*     */   public boolean shouldHaveNorthWall(int x, int y) {
/* 579 */     int thisExit = getCaveEntranceBorder(x, y);
/*     */     
/* 581 */     if (thisExit == 2)
/*     */     {
/* 583 */       return false;
/*     */     }
/* 585 */     int northExit = getCaveEntranceBorder(x, y - 1);
/*     */     
/* 587 */     if (northExit == 0)
/*     */     {
/* 589 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 598 */     Tiles.Tile thisTile = getTileType(x, y);
/* 599 */     Tiles.Tile northTile = getTileType(x, y - 1);
/* 600 */     return (Tiles.isSolidCave(thisTile) != Tiles.isSolidCave(northTile));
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
/*     */   public boolean shouldHaveWestWall(int x, int y) {
/* 614 */     int thisExit = getCaveEntranceBorder(x, y);
/*     */     
/* 616 */     if (thisExit == 3)
/*     */     {
/* 618 */       return false;
/*     */     }
/* 620 */     int westExit = getCaveEntranceBorder(x - 1, y);
/*     */     
/* 622 */     if (westExit == 1)
/*     */     {
/* 624 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 633 */     Tiles.Tile thisTile = getTileType(x, y);
/* 634 */     Tiles.Tile westTile = getTileType(x - 1, y);
/* 635 */     return (Tiles.isSolidCave(thisTile) != Tiles.isSolidCave(westTile));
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
/*     */   private void refreshCollision(short xStart, short yStart, short width, short height) {
/* 652 */     for (int x = xStart; x <= xStart + width; x++) {
/*     */       
/* 654 */       for (int y = yStart; y <= yStart + height; y++) {
/*     */         
/* 656 */         this.world.getCollisionManager().addOrRemoveCaveWall(this, x, y);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 661 */         if (x == xStart)
/*     */         {
/* 663 */           this.world.getCollisionManager().addOrRemoveCaveWall(this, x - 1, y);
/*     */         }
/* 665 */         if (y == yStart)
/*     */         {
/* 667 */           this.world.getCollisionManager().addOrRemoveCaveWall(this, x, y - 1);
/*     */         }
/*     */ 
/*     */         
/* 671 */         for (int xx = -1; xx <= 0; xx++) {
/*     */           
/* 673 */           for (int yy = -1; yy <= 0; yy++) {
/*     */             
/* 675 */             if (this.world.getStructureTiles().covers(x + xx, y + yy, (byte)-1)) {
/*     */               
/* 677 */               this.world.getCollisionManager().removeCaveCeiling(this, x + xx, y + yy);
/* 678 */               this.world.getCollisionManager().addCaveCeiling(this, x + xx, y + yy);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCaveBufferListener(CaveBufferChangeListener listener) {
/* 694 */     CaveBufferChangeListener[] old = this.listeners;
/* 695 */     this.listeners = new CaveBufferChangeListener[old.length + 1];
/* 696 */     System.arraycopy(old, 0, this.listeners, 0, old.length);
/*     */     
/* 698 */     this.listeners[old.length] = listener;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TerrainDataInformation getTerrainInformation(int centerx, int centery, int range) {
/* 704 */     int belowSurface = 0;
/* 705 */     this.inWater = false;
/* 706 */     boolean nearWater = false;
/* 707 */     int maxHeight = 0;
/* 708 */     Map<Byte, Integer> m = new HashMap<>();
/* 709 */     for (int x = centerx - range; x < centerx + range; x++) {
/*     */       
/* 711 */       for (int y = centery - range; y < centery + range; y++) {
/*     */         
/* 713 */         int p = getOffset(x, y);
/*     */         
/* 715 */         Integer t = m.get(Byte.valueOf(this.types[p]));
/* 716 */         if (t != null) {
/* 717 */           t = Integer.valueOf(t.intValue() + 1);
/*     */         } else {
/* 719 */           t = Integer.valueOf(1);
/* 720 */         }  m.put(Byte.valueOf(this.types[p]), t);
/* 721 */         if (x == centerx && y == centery)
/*     */         {
/* 723 */           if (this.floors[p] < 1)
/* 724 */             this.inWater = true; 
/*     */         }
/* 726 */         if (this.floors[p] < 1)
/* 727 */           belowSurface++; 
/* 728 */         if (this.floors[p] > maxHeight)
/* 729 */           maxHeight = this.floors[p]; 
/*     */       } 
/*     */     } 
/* 732 */     if (belowSurface > range * range) {
/*     */       
/* 734 */       nearWater = true;
/* 735 */       this.dominationPercent = belowSurface / (range * range) / 4.0F;
/*     */     } 
/* 737 */     int max = 0;
/* 738 */     byte type = Tiles.Tile.TILE_CAVE_WALL.id;
/*     */     
/* 740 */     for (Iterator<Map.Entry<Byte, Integer>> mit = m.entrySet().iterator(); mit.hasNext(); ) {
/*     */       
/* 742 */       Map.Entry<Byte, Integer> entry = mit.next();
/* 743 */       if (((Integer)entry.getValue()).intValue() > max) {
/*     */         
/* 745 */         max = ((Integer)entry.getValue()).intValue();
/* 746 */         type = ((Byte)entry.getKey()).byteValue();
/*     */         
/* 748 */         this.dominationPercent = Math.min(1.0F, max / (range * range) / 2.0F); continue;
/*     */       } 
/* 750 */       if (((Byte)entry.getKey()).intValue() == Tiles.Tile.TILE_CAVE.id)
/*     */       {
/* 752 */         if (((Integer)entry.getValue()).intValue() > range * 2) {
/*     */           
/* 754 */           max = range * range;
/*     */           
/* 756 */           this.dominationPercent = Math.min(1.0F, ((Integer)entry.getValue()).intValue() / (range * range) / 2.0F);
/* 757 */           type = Tiles.Tile.TILE_CAVE.id;
/*     */           break;
/*     */         } 
/*     */       }
/*     */     } 
/* 762 */     float tileHeight = this.floors[getOffset(centerx, centery)];
/* 763 */     return new TerrainDataInformation(type, this.dominationPercent, tileHeight, this.inWater, nearWater, maxHeight / 10.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInWater() {
/* 773 */     return this.inWater;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnReinforcedTile(int x, int y) {
/* 779 */     Tiles.Tile tt = getTileType(x, y);
/* 780 */     if (tt.isRoad() || tt.isReinforcedFloor())
/* 781 */       return true; 
/* 782 */     Tiles.Tile ttW = getTileType(x - 1, y);
/* 783 */     if (ttW.isRoad() || ttW.isReinforcedFloor())
/* 784 */       return true; 
/* 785 */     Tiles.Tile ttS = getTileType(x, y - 1);
/* 786 */     if (ttS.isRoad() || ttS.isReinforcedFloor())
/* 787 */       return true; 
/* 788 */     Tiles.Tile ttSW = getTileType(x - 1, y - 1);
/* 789 */     if (ttSW.isRoad() || ttSW.isReinforcedFloor())
/* 790 */       return true; 
/* 791 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getNoisyTile(int x, int y) {
/* 796 */     Tiles.Tile tt = (getExtra(x, y) == 0) ? getTileType(x, y) : Tiles.getTile(getExtra(x, y));
/* 797 */     if (tt.isReinforcedCave() || tt.isFlatRoad() || tt.isReinforcedFloor())
/* 798 */       return 0.0F; 
/* 799 */     Tiles.Tile ttW = getTileType(x - 1, y);
/* 800 */     if (ttW.isReinforcedCave() || ttW.isFlatRoad() || ttW.isReinforcedFloor())
/* 801 */       return 0.0F; 
/* 802 */     Tiles.Tile ttS = getTileType(x, y - 1);
/* 803 */     if (ttS.isReinforcedCave() || ttS.isFlatRoad() || ttS.isReinforcedFloor())
/* 804 */       return 0.0F; 
/* 805 */     Tiles.Tile ttSW = getTileType(x - 1, y - 1);
/* 806 */     if (ttSW.isReinforcedCave() || ttSW.isFlatRoad() || ttSW.isReinforcedFloor()) {
/* 807 */       return 0.0F;
/*     */     }
/* 809 */     if (tt.isRoad() || ttW.isRoad() || ttS.isRoad() || ttSW.isRoad())
/* 810 */       return 0.0F; 
/* 811 */     return 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnExitTile(int x, int y) {
/* 820 */     if (getTileType(x, y) == Tiles.Tile.TILE_CAVE_EXIT)
/* 821 */       return true; 
/* 822 */     if (getTileType(x - 1, y) == Tiles.Tile.TILE_CAVE_EXIT)
/* 823 */       return true; 
/* 824 */     if (getTileType(x, y - 1) == Tiles.Tile.TILE_CAVE_EXIT)
/* 825 */       return true; 
/* 826 */     if (getTileType(x - 1, y - 1) == Tiles.Tile.TILE_CAVE_EXIT)
/* 827 */       return true; 
/* 828 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnExitBorder(int x, int y) {
/* 837 */     return (getRawFloor(x, y) != -100 && 
/* 838 */       getRawFloor(x, y) == getRawCeiling(x, y));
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
/*     */   public final boolean isValid(float worldX, float worldY) {
/* 850 */     float xFraction = worldX / 4.0F;
/* 851 */     float yFraction = worldY / 4.0F;
/* 852 */     int xInt = (int)Math.floor(xFraction);
/* 853 */     int yInt = (int)Math.floor(yFraction);
/*     */     
/* 855 */     short h0 = getRawFloor(xInt, yInt);
/* 856 */     short h1 = getRawFloor(xInt + 1, yInt);
/* 857 */     short h2 = getRawFloor(xInt, yInt + 1);
/* 858 */     short h3 = getRawFloor(xInt + 1, yInt + 1);
/*     */     
/* 860 */     if (h0 == -100 || h1 == -100 || h2 == -100 || h3 == -100)
/*     */     {
/*     */       
/* 863 */       return false;
/*     */     }
/* 865 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isFloor(float worldX, float worldY) {
/* 876 */     float xFraction = worldX / 4.0F;
/* 877 */     float yFraction = worldY / 4.0F;
/* 878 */     int xInt = (int)Math.floor(xFraction);
/* 879 */     int yInt = (int)Math.floor(yFraction);
/*     */     
/* 881 */     short h0 = getRawFloor(xInt, yInt);
/* 882 */     short h1 = getRawFloor(xInt + 1, yInt);
/* 883 */     short h2 = getRawFloor(xInt, yInt + 1);
/* 884 */     short h3 = getRawFloor(xInt + 1, yInt + 1);
/*     */     
/* 886 */     if (h0 == -100 || h1 == -100 || h2 == -100 || h3 == -100 || 
/*     */       
/* 888 */       Tiles.isSolidCave(getTileType(xInt, yInt)))
/*     */     {
/* 890 */       return false;
/*     */     }
/* 892 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getSlopeMatrix() {
/* 897 */     Matrix4f mat = new Matrix4f();
/* 898 */     mat.setIdentity();
/* 899 */     return mat;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getSlopeMatrix(int x, int y, boolean isNorth) {
/* 904 */     float dist = 4.0F;
/*     */     
/* 906 */     Matrix4f mat = new Matrix4f();
/* 907 */     mat.setIdentity();
/*     */ 
/*     */ 
/*     */     
/* 911 */     float hc1 = getAdjustedCeiling(x, y);
/* 912 */     if (isNorth) {
/*     */ 
/*     */       
/* 915 */       float hc2 = getAdjustedCeiling(x + 1, y);
/* 916 */       mat.m10 = (hc2 - hc1) / 4.0F;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 921 */       float hc2 = getAdjustedCeiling(x, y + 1);
/* 922 */       mat.m12 = (hc2 - hc1) / 4.0F;
/*     */     } 
/*     */     
/* 925 */     return mat;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHeight(int x, int y) {
/* 936 */     return getAdjustedFloor(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getInterpolatedHeight(float worldX, float worldY) {
/* 947 */     return getInterpolatedFloor(worldX, worldY);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\CaveDataBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */