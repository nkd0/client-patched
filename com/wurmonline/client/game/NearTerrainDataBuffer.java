/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NearTerrainDataBuffer
/*     */   extends TerrainDataBuffer
/*     */   implements TerrainDataInformationProvider, IDataBuffer
/*     */ {
/*  38 */   private byte[] datas = new byte[262144];
/*     */ 
/*     */   
/*  41 */   private short[] waterHeight = new short[262144];
/*     */   
/*     */   private boolean inWater = false;
/*     */   
/*     */   private boolean nearWater = false;
/*     */   
/*  47 */   private float dominationPercent = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStepSize() {
/*  59 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStepBits() {
/*  65 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHeight(int x, int y) {
/*  71 */     return getHeightInternal(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getRawType(int x, int y) {
/*  77 */     return getRawTypeInternal(x, y);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void tileStrip(short xStart, short yStart, short width, short height, int[][] tileData, short[][] waterHeights, byte[][] extra) {
/*  82 */     boolean heightsChanged = false;
/*     */     
/*  84 */     for (int x = 0; x < width; x++) {
/*     */       
/*  86 */       for (int y = 0; y < height; y++) {
/*     */         
/*  88 */         int p = getBufferIndex(x + xStart, y + yStart);
/*  89 */         int tileDataInt = tileData[x][y];
/*  90 */         heightsChanged |= putHeight(p, Tiles.decodeHeightAsFloat(tileDataInt));
/*  91 */         this.datas[p] = Tiles.decodeData(tileDataInt);
/*  92 */         putType(p, Tiles.decodeType(tileDataInt), extra[x][y]);
/*     */         
/*  94 */         putWaterHeight(xStart + x, yStart + y, waterHeights[x][y]);
/*     */       } 
/*  96 */       if (this.rowsReceived < 10) {
/*  97 */         this.rowsReceived++;
/*     */       }
/*     */     } 
/* 100 */     updateListeners(xStart, yStart, width, height, heightsChanged);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void tileChanged(int xTile, int yTile) {
/* 105 */     updateListeners(xTile, yTile, 1, 1, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void clear() {
/* 115 */     this.datas = new byte[262144]; int x;
/* 116 */     for (x = 0; x < this.datas.length; x++) {
/* 117 */       this.datas[x] = 0;
/*     */     }
/* 119 */     if (this.tempTypes != null) {
/* 120 */       for (x = 0; x < this.tempTypes.length; x++) {
/* 121 */         this.tempTypes[x] = -1;
/*     */       }
/*     */     }
/* 124 */     this.waterHeight = new short[262144];
/* 125 */     for (x = 0; x < this.waterHeight.length; x++) {
/* 126 */       this.waterHeight[x] = 0;
/*     */     }
/* 128 */     super.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void putTempType(int x, int y, byte tempType) {
/* 133 */     int p = x & 0x1FF | (y & 0x1FF) << 9;
/* 134 */     this.tempTypes[p] = tempType;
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
/*     */   public final byte getData(int x, int y) {
/* 163 */     return this.datas[getBufferIndex(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final short getWaterHeight(int x, int y) {
/* 168 */     return this.waterHeight[getBufferIndex(x, y)];
/*     */   }
/*     */ 
/*     */   
/*     */   public final void putWaterHeight(int x, int y, short height) {
/* 173 */     this.waterHeight[getBufferIndex(x, y)] = height;
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getCollectiveTileTypeFor(int type) {
/* 178 */     switch (type) {
/*     */       
/*     */       case 5:
/*     */       case 8:
/* 182 */         return 5;
/*     */       case 9:
/*     */       case 16:
/*     */       case 36:
/*     */       case 37:
/*     */       case 41:
/*     */       case 42:
/*     */       case 44:
/*     */       case 45:
/*     */       case 46:
/*     */       case 47:
/*     */       case 48:
/* 194 */         return 9;
/*     */     } 
/* 196 */     return type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final TerrainDataInformation getTerrainInformation(int centerx, int centery, int range) {
/* 203 */     int belowSurface = 0;
/* 204 */     this.inWater = false;
/* 205 */     this.nearWater = false;
/* 206 */     float maxHeight = 0.0F;
/* 207 */     Map<Byte, Integer> m = new HashMap<>();
/* 208 */     for (int x = centerx - range; x < centerx + range; x++) {
/*     */       
/* 210 */       for (int y = centery - range; y < centery + range; y++) {
/*     */         
/* 212 */         byte b = (byte)getCollectiveTileTypeFor(getRawTypeInternal(x, y) & 0xFF);
/* 213 */         float height = getHeightInternal(x, y);
/*     */         
/* 215 */         Integer t = m.get(Byte.valueOf(b));
/* 216 */         if (t != null) {
/* 217 */           t = Integer.valueOf(t.intValue() + 1);
/*     */         } else {
/* 219 */           t = Integer.valueOf(1);
/* 220 */         }  m.put(Byte.valueOf(b), t);
/* 221 */         if (x == centerx && y == centery)
/*     */         {
/* 223 */           if (height < 1.0F)
/* 224 */             this.inWater = true; 
/*     */         }
/* 226 */         if (height < 1.0F)
/* 227 */           belowSurface++; 
/* 228 */         if (height > maxHeight)
/* 229 */           maxHeight = height; 
/*     */       } 
/*     */     } 
/* 232 */     if (belowSurface > range * range) {
/*     */       
/* 234 */       this.nearWater = true;
/* 235 */       this.dominationPercent = belowSurface / (range * range) / 4.0F;
/*     */     } 
/* 237 */     int max = 0;
/* 238 */     byte type = Tiles.Tile.TILE_DIRT.id;
/*     */     
/* 240 */     for (Map.Entry<Byte, Integer> entry : m.entrySet()) {
/*     */       
/* 242 */       if (((Integer)entry.getValue()).intValue() > max) {
/*     */         
/* 244 */         max = ((Integer)entry.getValue()).intValue();
/* 245 */         type = ((Byte)entry.getKey()).byteValue();
/*     */         
/* 247 */         this.dominationPercent = Math.min(1.0F, max / (range * range) / 2.0F); continue;
/*     */       } 
/* 249 */       if (((Byte)entry.getKey()).intValue() == Tiles.Tile.TILE_TREE.id)
/*     */       {
/*     */         
/* 252 */         if (((Integer)entry.getValue()).intValue() > range * 2) {
/*     */           
/* 254 */           max = range * range;
/*     */           
/* 256 */           this.dominationPercent = Math.min(1.0F, ((Integer)entry.getValue()).intValue() / (range * range) / 2.0F);
/* 257 */           type = Tiles.Tile.TILE_TREE.id;
/*     */           break;
/*     */         } 
/*     */       }
/*     */     } 
/* 262 */     float tileHeight = getHeightInternal(centerx, centery);
/* 263 */     return new TerrainDataInformation(type, this.dominationPercent, tileHeight, this.inWater, this.nearWater, maxHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isInWater() {
/* 271 */     return this.inWater;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\NearTerrainDataBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */