/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.renderer.WorldRender;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TerrainDataBuffer
/*     */ {
/*  13 */   private final byte[] normals = new byte[786432];
/*     */   
/*  15 */   private final byte[] types = new byte[262144];
/*     */   
/*  17 */   private final byte[] extraData = new byte[262144];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  26 */   private final float[] heights = new float[262144];
/*     */   
/*  28 */   final byte[] tempTypes = new byte[262144];
/*     */   
/*  30 */   private TerrainChangeListener[] listeners = new TerrainChangeListener[0];
/*     */   
/*     */   private WorldRender worldRenderer;
/*     */   
/*     */   private static final int NO_DATA = -3001;
/*     */   
/*     */   private static final float HALF_TILE_WIDTH = 2.0F;
/*     */   
/*  38 */   int rowsReceived = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   static final int ROWS_TO_STARTMOVING = 10;
/*     */ 
/*     */ 
/*     */   
/*     */   TerrainDataBuffer() {
/*  47 */     clear();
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
/*     */   final int getBufferIndex(int x, int y) {
/*  70 */     return x & 0x1FF | (y & 0x1FF) << 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addListener(TerrainChangeListener terrainChangeListener) {
/*  75 */     TerrainChangeListener[] old = this.listeners;
/*  76 */     this.listeners = new TerrainChangeListener[old.length + 1];
/*  77 */     System.arraycopy(old, 0, this.listeners, 0, old.length);
/*     */     
/*  79 */     this.listeners[old.length] = terrainChangeListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setWorldRenderer(WorldRender worldRenderer) {
/*  84 */     this.worldRenderer = worldRenderer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   final void updateListeners(int startX, int startY, int width, int height, boolean heightsChanged) {
/*  90 */     for (int i = 0; i < this.listeners.length; i++)
/*     */     {
/*  92 */       this.listeners[i].terrainUpdated(startX, startY, startX + width, startY + height, heightsChanged, (this.rowsReceived >= 10));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   final void resetRowsReceived() {
/*  99 */     this.rowsReceived = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   void clear() {
/* 104 */     Arrays.fill(this.types, Tiles.Tile.TILE_DIRT.id);
/* 105 */     Arrays.fill(this.heights, -3001.0F);
/* 106 */     Arrays.fill(this.normals, (byte)0);
/* 107 */     Arrays.fill(this.extraData, (byte)0);
/* 108 */     Arrays.fill(this.tempTypes, (byte)-1);
/* 109 */     for (int i = 1; i < this.normals.length; i += 3)
/*     */     {
/* 111 */       this.normals[i] = 1;
/*     */     }
/*     */     
/* 114 */     updateListeners(0, 0, 4096, 4096, true);
/*     */   }
/*     */ 
/*     */   
/*     */   final void calculateNormals(int x1, int y1, int x2, int y2) {
/* 119 */     int stepWidth = 4 * getStepSize();
/*     */     
/* 121 */     if (x2 > x1 + 512)
/*     */     {
/* 123 */       x2 = x1 + 512;
/*     */     }
/* 125 */     if (y2 > y1 + 512)
/*     */     {
/* 127 */       y2 = y1 + 512;
/*     */     }
/*     */     
/* 130 */     for (int x = x1 - 1; x < x2 + 1; x++) {
/*     */       
/* 132 */       for (int y = y1 - 1; y < y2 + 1; y++) {
/*     */         
/* 134 */         float hMid = getHeightInternal(x, y);
/*     */         
/* 136 */         float hMidN = getHeightInternal(x, y - 1);
/* 137 */         float hMidW = getHeightInternal(x - 1, y);
/* 138 */         float hMidS = getHeightInternal(x, y + 1);
/* 139 */         float hMidE = getHeightInternal(x + 1, y);
/*     */ 
/*     */         
/* 142 */         float v1x = stepWidth;
/* 143 */         float v1y = 0.0F;
/* 144 */         float v1z = hMidE - hMid;
/*     */ 
/*     */         
/* 147 */         float v2x = 0.0F;
/* 148 */         float v2y = stepWidth;
/* 149 */         float v2z = hMidS - hMid;
/*     */ 
/*     */         
/* 152 */         float vx = v1y * v2z - v1z * v2y;
/* 153 */         float vy = v1z * v2x - v1x * v2z;
/* 154 */         float vz = v1x * v2y - v1y * v2x;
/*     */ 
/*     */         
/* 157 */         v1x = -stepWidth;
/* 158 */         v1y = 0.0F;
/* 159 */         v1z = hMidW - hMid;
/*     */ 
/*     */         
/* 162 */         v2x = 0.0F;
/* 163 */         v2y = -stepWidth;
/* 164 */         v2z = hMidN - hMid;
/*     */ 
/*     */         
/* 167 */         vx += v1y * v2z - v1z * v2y;
/* 168 */         vy += v1z * v2x - v1x * v2z;
/* 169 */         vz += v1x * v2y - v1y * v2x;
/*     */ 
/*     */         
/* 172 */         float dist = (float)Math.sqrt((vx * vx + vy * vy + vz * vz));
/* 173 */         vx /= dist;
/* 174 */         vy /= dist;
/* 175 */         vz /= dist;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 208 */         int index = getBufferIndex(x, y);
/* 209 */         this.normals[index * 3 + 0] = (byte)(int)((vx + 1.0F) / 2.0F * 255.0F);
/* 210 */         this.normals[index * 3 + 1] = (byte)(int)((-vz + 1.0F) / 2.0F * 255.0F);
/* 211 */         this.normals[index * 3 + 2] = (byte)(int)((vy + 1.0F) / 2.0F * 255.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 215 */     if (this.worldRenderer != null)
/*     */     {
/* 217 */       this.worldRenderer.terrainNormalsUpdated(this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final byte[] getNormals() {
/* 226 */     return this.normals;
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
/*     */ 
/*     */   
/*     */   public final void getNormal(float worldX, float worldY, float[] norm) {
/* 431 */     float sampleOffset = 1.0F;
/* 432 */     float hL = getInterpolatedHeight(worldX - sampleOffset, worldY);
/* 433 */     float hR = getInterpolatedHeight(worldX + sampleOffset, worldY);
/* 434 */     float hD = getInterpolatedHeight(worldX, worldY - sampleOffset);
/* 435 */     float hU = getInterpolatedHeight(worldX, worldY + sampleOffset);
/*     */     
/* 437 */     norm[0] = hL - hR;
/* 438 */     norm[1] = hD - hU;
/* 439 */     norm[2] = 2.0F;
/*     */     
/* 441 */     float sqrlength = norm[0] * norm[0] + norm[1] * norm[1] + norm[2] * norm[2];
/* 442 */     if (Math.abs(sqrlength - 1.0F) > 0.001F) {
/*     */       
/* 444 */       float invlength = 1.0F / (float)Math.sqrt(sqrlength);
/* 445 */       norm[0] = norm[0] * invlength;
/* 446 */       norm[1] = norm[1] * invlength;
/* 447 */       norm[2] = norm[2] * invlength;
/*     */     }
/*     */     else {
/*     */       
/* 451 */       norm[0] = 0.0F;
/* 452 */       norm[1] = 0.0F;
/* 453 */       norm[2] = 1.0F;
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
/*     */   public final void getRealNormal(float worldX, float worldY, float[] norm) {
/*     */     float c0x, c0y, c0z, c1x, c1y, c1z;
/* 516 */     int stepSize = getStepSize();
/* 517 */     float preciseTileX = worldX / 4.0F / stepSize;
/* 518 */     float preciseTileY = worldY / 4.0F / stepSize;
/* 519 */     int tileX = (int)Math.floor(preciseTileX);
/* 520 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 522 */     float dx = preciseTileX - tileX;
/* 523 */     float dy = preciseTileY - tileY;
/*     */     
/* 525 */     float xfactor = Math.abs(dx - 0.5F) * 2.0F;
/* 526 */     float yfactor = Math.abs(dy - 0.5F) * 2.0F;
/* 527 */     float factor = xfactor * yfactor;
/*     */     
/* 529 */     float h0 = getHeightInternal(tileX, tileY);
/* 530 */     float h1 = getHeightInternal(tileX + 1, tileY);
/* 531 */     float h2 = getHeightInternal(tileX, tileY + 1);
/* 532 */     float h3 = getHeightInternal(tileX + 1, tileY + 1);
/*     */     
/* 534 */     if (h0 == -3001.0F || h1 == -3001.0F || h2 == -3001.0F || h3 == -3001.0F) {
/*     */       
/* 536 */       norm[0] = 0.0F;
/* 537 */       norm[1] = 0.0F;
/* 538 */       norm[2] = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 551 */     float hM = 0.25F * (h0 + h1 + h2 + h3);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 556 */     if (dx < 0.5D) {
/*     */       
/* 558 */       if (2.0D * (0.5D - dx) - dy > 0.0D)
/*     */       {
/* 560 */         c0x = -2.0F; c0y = 2.0F; c0z = h2 - hM;
/* 561 */         c1x = -2.0F; c1y = -2.0F; c1z = h0 - hM;
/*     */ 
/*     */       
/*     */       }
/* 565 */       else if (dy < 0.5D)
/*     */       {
/* 567 */         c0x = -2.0F; c0y = -2.0F; c0z = h0 - hM;
/* 568 */         c1x = 2.0F; c1y = -2.0F; c1z = h1 - hM;
/*     */       }
/*     */       else
/*     */       {
/* 572 */         c0x = 2.0F; c0y = 2.0F; c0z = h3 - hM;
/* 573 */         c1x = -2.0F; c1y = 2.0F; c1z = h2 - hM;
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 579 */     else if (2.0D * (dx - 0.5D) - dy > 0.0D) {
/*     */       
/* 581 */       c0x = 2.0F; c0y = -2.0F; c0z = h1 - hM;
/* 582 */       c1x = 2.0F; c1y = 2.0F; c1z = h3 - hM;
/*     */ 
/*     */     
/*     */     }
/* 586 */     else if (dy < 0.5D) {
/*     */       
/* 588 */       c0x = -2.0F; c0y = -2.0F; c0z = h0 - hM;
/* 589 */       c1x = 2.0F; c1y = -2.0F; c1z = h1 - hM;
/*     */     }
/*     */     else {
/*     */       
/* 593 */       c0x = 2.0F; c0y = 2.0F; c0z = h3 - hM;
/* 594 */       c1x = -2.0F; c1y = 2.0F; c1z = h2 - hM;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 599 */     norm[0] = c0y * c1z - c0z * c1y;
/* 600 */     norm[1] = c0z * c1x - c0x * c1z;
/* 601 */     norm[2] = c0x * c1y - c0y * c1x;
/*     */     
/* 603 */     float sqrlength = norm[0] * norm[0] + norm[1] * norm[1] + norm[2] * norm[2];
/* 604 */     if (Math.abs(sqrlength - 1.0F) > 0.001F) {
/*     */       
/* 606 */       float invlength = 1.0F / (float)Math.sqrt(sqrlength);
/* 607 */       norm[0] = norm[0] * invlength;
/* 608 */       norm[1] = norm[1] * invlength;
/* 609 */       norm[2] = norm[2] * invlength;
/*     */     }
/*     */     else {
/*     */       
/* 613 */       norm[0] = 0.0F;
/* 614 */       norm[1] = 0.0F;
/* 615 */       norm[2] = 1.0F;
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
/*     */   public abstract int getStepSize();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract int getStepBits();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getInterpolatedHeight(float worldX, float worldY) {
/* 648 */     int stepSize = getStepSize();
/* 649 */     float preciseTileX = worldX / 4.0F / stepSize;
/* 650 */     float preciseTileY = worldY / 4.0F / stepSize;
/* 651 */     int tileX = (int)Math.floor(preciseTileX);
/* 652 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 654 */     float dx = preciseTileX - tileX;
/* 655 */     float dy = preciseTileY - tileY;
/*     */     
/* 657 */     float h0 = getHeightInternal(tileX, tileY);
/* 658 */     float h1 = getHeightInternal(tileX + 1, tileY);
/* 659 */     float h2 = getHeightInternal(tileX, tileY + 1);
/* 660 */     float h3 = getHeightInternal(tileX + 1, tileY + 1);
/*     */     
/* 662 */     if (h0 == -3001.0F || h1 == -3001.0F || h2 == -3001.0F || h3 == -3001.0F)
/*     */     {
/* 664 */       return -1.0F;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 672 */     return h0 * (1.0F - dx) * (1.0F - dy) + h1 * dx * (1.0F - dy) + h2 * (1.0F - dx) * dy + h3 * dx * dy;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final long getRandomSeed(int x, int y) {
/* 680 */     return x * 31273612L + y * 4327864168313L;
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
/*     */   final boolean putHeight(int p, float height) {
/* 693 */     if (height == this.heights[p])
/*     */     {
/* 695 */       return false;
/*     */     }
/* 697 */     this.heights[p] = height;
/* 698 */     return true;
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
/*     */   final float getHeightInternal(int x, int y) {
/* 711 */     float height = this.heights[getBufferIndex(x, y)];
/* 712 */     if (height == -3001.0F)
/* 713 */       return -1.0F; 
/* 714 */     return height;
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
/*     */   public abstract float getHeight(int paramInt1, int paramInt2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void putType(int p, byte type, byte extra) {
/* 735 */     if (Tiles.getTile(type) == null) {
/*     */       
/* 737 */       int x = p & 0x1FF;
/* 738 */       int y = p >> 9 & 0x1FF;
/* 739 */       System.out.println("Null tile type: " + type + " at (" + x + "," + y + ")! Please let client developers know!");
/*     */ 
/*     */       
/* 742 */       this.types[p] = Tiles.Tile.TILE_DIRT.id;
/* 743 */       this.extraData[p] = 0;
/*     */     }
/*     */     else {
/*     */       
/* 747 */       this.types[p] = type;
/* 748 */       this.extraData[p] = extra;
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
/*     */   final void putType(int p, byte type) {
/* 761 */     putType(p, type, (byte)0);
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
/*     */   final byte getRawTypeInternal(int x, int y) {
/* 774 */     return this.types[getBufferIndex(x, y)];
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
/*     */   public abstract byte getRawType(int paramInt1, int paramInt2);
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
/*     */   public final Tiles.Tile getTileType(int x, int y) {
/* 799 */     return Tiles.getTile(getRawType(x, y));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Tiles.Tile getSecondaryType(int x, int y) {
/* 807 */     return Tiles.getTile(Tiles.getSecondTypeforRoad(getRawType(x, y)));
/*     */   }
/*     */ 
/*     */   
/*     */   public final byte getTempType(int x, int y) {
/* 812 */     return this.tempTypes[getBufferIndex(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final Tiles.Tile getTempTileType(int x, int y) {
/* 817 */     return Tiles.getTile(this.tempTypes[getBufferIndex(x, y)]);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasTempType(int x, int y) {
/* 822 */     return (getTempType(x, y) != -1);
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
/* 834 */     int stepSize = getStepSize();
/* 835 */     float preciseTileX = worldX / 4.0F / stepSize;
/* 836 */     float preciseTileY = worldY / 4.0F / stepSize;
/* 837 */     int tileX = (int)Math.floor(preciseTileX);
/* 838 */     int tileY = (int)Math.floor(preciseTileY);
/*     */     
/* 840 */     float h0 = this.heights[getBufferIndex(tileX, tileY)];
/* 841 */     float h1 = this.heights[getBufferIndex(tileX + 1, tileY)];
/* 842 */     float h2 = this.heights[getBufferIndex(tileX, tileY + 1)];
/* 843 */     float h3 = this.heights[getBufferIndex(tileX + 1, tileY + 1)];
/*     */     
/* 845 */     if (h0 == -3001.0F || h1 == -3001.0F || h2 == -3001.0F || h3 == -3001.0F)
/*     */     {
/*     */       
/* 848 */       return false;
/*     */     }
/* 850 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getExtraData(int x, int y) {
/* 855 */     return this.extraData[getBufferIndex(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTileForageable(int x, int y) {
/* 860 */     return ((this.extraData[getBufferIndex(x, y)] & 0x40) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTileBotanizable(int x, int y) {
/* 865 */     return ((this.extraData[getBufferIndex(x, y)] & 0x80) > 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TerrainDataBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */