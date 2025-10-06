/*     */ package com.wurmonline.client.sound;
/*     */ 
/*     */ import com.wurmonline.client.game.TerrainDataInformation;
/*     */ import com.wurmonline.client.game.TerrainDataInformationProvider;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.SoundNames;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class AmbientSound
/*     */   implements SoundNames
/*     */ {
/*     */   private final float posx;
/*     */   private final float posy;
/*     */   private float posz;
/*     */   private TerrainDataInformation currentTerrain;
/*     */   private TerrainDataInformation nextTerrain;
/*     */   private static TerrainDataInformationProvider surfaceTerrainProvider;
/*     */   private static TerrainDataInformationProvider caveTerrainProvider;
/*     */   private SoundSource soundSource;
/*  28 */   private int soundChannelNum = -1;
/*     */   
/*     */   private static final int terrainCalcRange = 5;
/*     */   
/*     */   private static SoundEngine<?> soundEngine;
/*     */   
/*  34 */   private static final Random rand = new Random();
/*     */ 
/*     */   
/*     */   private boolean toggleNight = false;
/*     */ 
/*     */   
/*     */   AmbientSound(float px, float py) {
/*  41 */     this.posx = px;
/*  42 */     this.posy = py;
/*  43 */     this.soundSource = new FixedSoundSource(this.posx, this.posy, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   void setNextTerrain(TerrainDataInformation t) {
/*  48 */     this.nextTerrain = t;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isClosestSoundSource(SoundSource _soundSource) {
/*  53 */     return (Math.abs(_soundSource.getX(1.0F) - this.posx) < 32.0F && 
/*  54 */       Math.abs(_soundSource.getY(1.0F) - this.posy) < 32.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   void shutDown() {
/*  59 */     Sample samp = (Sample)soundEngine.getSample(this.soundChannelNum);
/*  60 */     if (samp != null)
/*     */     {
/*  62 */       if (samp.getStartedFading() <= 0L)
/*     */       {
/*     */ 
/*     */         
/*  66 */         samp.startFadeOut(2000L);
/*     */       }
/*     */     }
/*     */     
/*  70 */     this.currentTerrain = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void update(boolean terrainChanged, boolean changedLayer, SoundSource playerSound, boolean nightChanged) {
/*  76 */     if (terrainChanged || changedLayer || nightChanged) {
/*     */       
/*  78 */       boolean closestAmbient = isClosestSoundSource(playerSound);
/*     */       
/*  80 */       if (!changedLayer || !closestAmbient || nightChanged) {
/*     */         
/*  82 */         if (SoundEngine.currentLayer >= 0) {
/*  83 */           this.nextTerrain = surfaceTerrainProvider.getTerrainInformation((int)this.soundSource.getX(1.0F) >> 2, 
/*  84 */               (int)this.soundSource.getY(1.0F) >> 2, 5);
/*     */         } else {
/*  86 */           this.nextTerrain = caveTerrainProvider.getTerrainInformation((int)this.soundSource.getX(1.0F) >> 2, 
/*  87 */               (int)this.soundSource.getY(1.0F) >> 2, 5);
/*  88 */         }  this.posz = 0.0F;
/*  89 */         if (this.nextTerrain.getTileHeight() > 0.0F)
/*  90 */           this.posz = this.nextTerrain.getTileHeight() + 4.0F; 
/*  91 */         this.soundSource = new FixedSoundSource(this.posx, this.posy, this.posz);
/*     */       } 
/*  93 */       if (nightChanged)
/*  94 */         this.toggleNight = true; 
/*     */     } 
/*  96 */     boolean playnext = true;
/*     */     
/*  98 */     if (this.nextTerrain != null && (this.currentTerrain == null || !this.currentTerrain.equals(this.nextTerrain) || this.toggleNight)) {
/*     */       
/* 100 */       Sample samp = (Sample)soundEngine.getSample(this.soundChannelNum);
/* 101 */       if (samp != null) {
/*     */         
/* 103 */         playnext = false;
/* 104 */         if (samp.getStartedFading() > 0L) {
/*     */           
/* 106 */           if (samp.getFadeRate() <= 0.0F)
/*     */           {
/*     */             
/* 109 */             playnext = true;
/*     */           }
/*     */         }
/*     */         else {
/*     */           
/* 114 */           samp.startFadeOut(2000L);
/*     */         } 
/*     */       } 
/*     */       
/* 118 */       if (playnext) {
/*     */         
/* 120 */         String next = selectAmbientSoundName(this.nextTerrain.getTileType(), this.nextTerrain.isNearWater(), this.nextTerrain
/* 121 */             .isInWater(), this.soundChannelNum, this.nextTerrain.getMaxHeight());
/* 122 */         if (soundEngine.ambientSounds && next != null)
/*     */         {
/* 124 */           soundEngine.playAmbient(next, this.nextTerrain.getDominationPercent(), 1.0F, 1.0F, this);
/*     */         }
/* 126 */         this.toggleNight = false;
/* 127 */         this.currentTerrain = this.nextTerrain;
/* 128 */         this.nextTerrain = null;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String selectAmbientSoundName(int predominantTerrain, boolean nearWater, boolean inWater, int _soundChannelNum, float maxHeight) {
/* 137 */     boolean night = soundEngine.night;
/* 138 */     String resourceName = null;
/*     */     
/* 140 */     if (predominantTerrain == Tiles.Tile.TILE_GRASS.id || predominantTerrain == Tiles.Tile.TILE_TUNDRA.id)
/*     */     {
/* 142 */       if (night) {
/*     */         
/* 144 */         resourceName = "sound.2.3.018.0003.001";
/* 145 */         if (rand.nextInt(2) == 0) {
/* 146 */           resourceName = "sound.2.4.018.0003.001";
/*     */         }
/*     */       } else {
/*     */         
/* 150 */         resourceName = "sound.2.3.012.0002.001";
/* 151 */         if (rand.nextInt(2) == 0)
/* 152 */           resourceName = "sound.2.4.012.0002.001"; 
/*     */       } 
/*     */     }
/* 155 */     if (predominantTerrain == Tiles.Tile.TILE_TREE.id)
/*     */     {
/* 157 */       if (night) {
/*     */         
/* 159 */         if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 160 */           resourceName = "sound.2.3.013.0003.001";
/* 161 */         } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 162 */           resourceName = "sound.2.3.013.0003.002";
/* 163 */         } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/* 164 */           resourceName = "sound.2.4.013.0003.001";
/* 165 */         } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/* 166 */           resourceName = "sound.2.4.013.0003.002";
/*     */         }
/*     */       
/*     */       }
/* 170 */       else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 171 */         resourceName = "sound.2.3.013.0002.001";
/* 172 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 173 */         resourceName = "sound.2.4.013.0002.001";
/* 174 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/* 175 */         resourceName = "sound.2.3.013.0002.002";
/* 176 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/* 177 */         resourceName = "sound.2.4.013.0002.002";
/*     */       } 
/*     */     }
/* 180 */     if (predominantTerrain == Tiles.Tile.TILE_FIELD.id || predominantTerrain == Tiles.Tile.TILE_FIELD2.id)
/*     */     {
/* 182 */       if (night) {
/*     */         
/* 184 */         if (rand.nextInt(2) == 0) {
/* 185 */           resourceName = "sound.2.3.018.0003.001";
/*     */         } else {
/* 187 */           resourceName = "sound.2.4.018.0003.001";
/*     */         }
/*     */       
/*     */       }
/* 191 */       else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 192 */         resourceName = "sound.2.3.018.0002.001";
/* 193 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 194 */         resourceName = "sound.2.3.018.0002.002";
/* 195 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/* 196 */         resourceName = "sound.2.4.018.0002.001";
/* 197 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/* 198 */         resourceName = "sound.2.4.018.0002.002";
/*     */       } 
/*     */     }
/* 201 */     if (predominantTerrain == Tiles.Tile.TILE_SAND.id)
/*     */     {
/* 203 */       if (night) {
/*     */         
/* 205 */         if (rand.nextInt(2) == 0) {
/* 206 */           resourceName = "sound.2.3.018.0003.001";
/*     */         } else {
/* 208 */           resourceName = "sound.2.4.018.0003.001";
/*     */         }
/*     */       
/*     */       }
/* 212 */       else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 213 */         resourceName = "sound.2.3.019.0002.001";
/* 214 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 215 */         resourceName = "sound.2.4.019.0002.001";
/* 216 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/* 217 */         resourceName = "sound.2.3.019.0002.001";
/* 218 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/* 219 */         resourceName = "sound.2.4.019.0002.001";
/*     */       } 
/*     */     }
/* 222 */     if (predominantTerrain == Tiles.Tile.TILE_STEPPE.id)
/*     */     {
/* 224 */       if (night) {
/*     */         
/* 226 */         if (rand.nextInt(2) == 0) {
/* 227 */           resourceName = "sound.2.3.017.0003.001";
/*     */         } else {
/* 229 */           resourceName = "sound.2.4.017.0003.001";
/*     */         }
/*     */       
/*     */       }
/* 233 */       else if (rand.nextInt(2) == 0) {
/* 234 */         resourceName = "sound.2.3.017.0002.001";
/*     */       } else {
/* 236 */         resourceName = "sound.2.4.017.0002.001";
/*     */       } 
/*     */     }
/* 239 */     if (predominantTerrain == Tiles.Tile.TILE_CAVE_WALL.id || predominantTerrain == Tiles.Tile.TILE_CAVE.id)
/*     */     {
/* 241 */       if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 242 */         resourceName = "sound.2.3.021.0002.001";
/* 243 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 244 */         resourceName = "sound.2.4.021.0002.001";
/* 245 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/* 246 */         resourceName = "sound.2.3.021.0004.001";
/* 247 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/* 248 */         resourceName = "sound.2.4.021.0004.001";
/*     */       }  } 
/* 250 */     if (predominantTerrain == Tiles.Tile.TILE_ROCK.id)
/*     */     {
/* 252 */       if (night) {
/*     */         
/* 254 */         if (maxHeight > 200.0F) {
/*     */           
/* 256 */           if (rand.nextInt(2) == 0) {
/* 257 */             resourceName = "sound.2.3.015.0003.001";
/*     */           } else {
/* 259 */             resourceName = "sound.2.4.015.0003.001";
/*     */           }
/*     */         
/*     */         }
/* 263 */         else if (rand.nextInt(2) == 0) {
/* 264 */           resourceName = "sound.2.3.022.0003.001";
/*     */         } else {
/* 266 */           resourceName = "sound.2.4.022.0003.001";
/*     */         }
/*     */       
/* 269 */       } else if (maxHeight > 200.0F) {
/*     */         
/* 271 */         if (rand.nextInt(2) == 0) {
/* 272 */           resourceName = "sound.2.3.015.0002.001";
/*     */         } else {
/* 274 */           resourceName = "sound.2.4.015.0002.001";
/*     */         }
/*     */       
/*     */       }
/* 278 */       else if (rand.nextInt(2) == 0) {
/* 279 */         resourceName = "sound.2.3.022.0002.001";
/*     */       } else {
/* 281 */         resourceName = "sound.2.4.022.0002.001";
/*     */       } 
/*     */     }
/* 284 */     if (predominantTerrain == Tiles.Tile.TILE_STONE_SLABS.id || predominantTerrain == Tiles.Tile.TILE_SLATE_SLABS.id || predominantTerrain == Tiles.Tile.TILE_MARBLE_SLABS.id || predominantTerrain == Tiles.Tile.TILE_SANDSTONE_SLABS.id || predominantTerrain == Tiles.Tile.TILE_MARBLE_BRICKS.id || predominantTerrain == Tiles.Tile.TILE_SANDSTONE_BRICKS.id || predominantTerrain == Tiles.Tile.TILE_SLATE_BRICKS.id || predominantTerrain == Tiles.Tile.TILE_COBBLESTONE.id || predominantTerrain == Tiles.Tile.TILE_COBBLESTONE_ROUND.id || predominantTerrain == Tiles.Tile.TILE_COBBLESTONE_ROUGH.id || predominantTerrain == Tiles.Tile.TILE_POTTERY_BRICKS.id);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     if (predominantTerrain == Tiles.Tile.TILE_DIRT.id || predominantTerrain == Tiles.Tile.TILE_DIRT_PACKED.id);
/*     */ 
/*     */     
/* 295 */     if (predominantTerrain == Tiles.Tile.TILE_LAVA.id);
/*     */ 
/*     */     
/* 298 */     if (predominantTerrain == Tiles.Tile.TILE_MYCELIUM.id) {
/*     */       
/* 300 */       int r = rand.nextInt(2);
/* 301 */       if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_1) {
/* 302 */         resourceName = "sound.1.3.020.0001.001";
/* 303 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_2) {
/* 304 */         resourceName = "sound.1.4.020.0001.001";
/* 305 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_3) {
/*     */         
/* 307 */         if (r == 0) {
/* 308 */           resourceName = "sound.1.3.020.0001.002";
/*     */         } else {
/* 310 */           resourceName = "sound.1.4.020.0001.002";
/*     */         } 
/* 312 */       } else if (_soundChannelNum == SoundEngine.CHANNEL_AMBIENT_4) {
/*     */         
/* 314 */         if (r == 0) {
/* 315 */           resourceName = "sound.1.3.020.0001.003";
/*     */         } else {
/* 317 */           resourceName = "sound.1.4.020.0001.003";
/*     */         } 
/*     */       } 
/*     */     } 
/* 321 */     if (nearWater)
/*     */     {
/* 323 */       if (predominantTerrain == Tiles.Tile.TILE_CAVE_WALL.id || predominantTerrain == Tiles.Tile.TILE_CAVE.id) {
/*     */         
/* 325 */         int num = rand.nextInt(2);
/* 326 */         if (num == 0) {
/* 327 */           resourceName = "sound.2.3.021.0003.001";
/* 328 */         } else if (num == 1) {
/* 329 */           resourceName = "sound.2.4.021.0003.001";
/*     */         }
/*     */       
/*     */       }
/* 333 */       else if (night) {
/*     */         
/* 335 */         int num = rand.nextInt(2);
/* 336 */         if (num == 0) {
/* 337 */           resourceName = "sound.2.3.014.0003.001";
/* 338 */         } else if (num == 1) {
/* 339 */           resourceName = "sound.2.4.014.0003.001";
/*     */         } 
/*     */       } else {
/*     */         
/* 343 */         int num = rand.nextInt(8);
/* 344 */         if (num == 0) {
/* 345 */           resourceName = "sound.2.3.014.0003.002";
/* 346 */         } else if (num == 1) {
/* 347 */           resourceName = "sound.2.4.014.0002.003";
/* 348 */         } else if (num == 2) {
/* 349 */           resourceName = "sound.2.3.014.0003.003";
/* 350 */         } else if (num == 3) {
/* 351 */           resourceName = "sound.2.4.014.0003.002";
/* 352 */         } else if (num == 4) {
/* 353 */           resourceName = "sound.2.3.014.0002.001";
/* 354 */         } else if (num == 5) {
/* 355 */           resourceName = "sound.2.4.014.0002.001";
/* 356 */         } else if (num == 6) {
/* 357 */           resourceName = "sound.2.3.014.0002.002";
/*     */         } else {
/* 359 */           resourceName = "sound.2.4.014.0002.002";
/*     */         } 
/*     */       } 
/*     */     }
/* 363 */     return resourceName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   TerrainDataInformation getCurrentTerrain() {
/* 371 */     return this.currentTerrain;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TerrainDataInformationProvider getSurfaceTerrainProvider() {
/* 379 */     return surfaceTerrainProvider;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void setSurfaceTerrainProvider(TerrainDataInformationProvider aSurfaceTerrainProvider) {
/* 388 */     surfaceTerrainProvider = aSurfaceTerrainProvider;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void setCaveTerrainProvider(TerrainDataInformationProvider aCaveTerrainProvider) {
/* 397 */     caveTerrainProvider = aCaveTerrainProvider;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SoundSource getSoundSource() {
/* 405 */     return this.soundSource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getSoundChannelNum() {
/* 413 */     return this.soundChannelNum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setSoundChannelNum(int aSoundChannelNum) {
/* 422 */     this.soundChannelNum = aSoundChannelNum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void setSoundEngine(SoundEngine<?> aSoundEngine) {
/* 431 */     soundEngine = aSoundEngine;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\AmbientSound.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */