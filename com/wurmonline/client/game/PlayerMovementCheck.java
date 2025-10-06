/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.renderer.structures.BridgeData;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import com.wurmonline.shared.util.MovementChecker;
/*     */ 
/*     */ 
/*     */ final class PlayerMovementCheck
/*     */   extends MovementChecker
/*     */ {
/*     */   private final World world;
/*     */   
/*     */   PlayerMovementCheck(World aWorld) {
/*  19 */     this.world = aWorld;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void hitGround(float speed) {
/*  30 */     if (Math.abs(speed) > 1.0F)
/*     */     {
/*  32 */       Stats.falls.add(1);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getHeightOfBridge(int xTile, int yTile, int layer) {
/*  39 */     Cell cell = this.world.getCellRenderer().findCellFromTile(xTile, yTile, layer);
/*  40 */     if (cell != null) {
/*     */       
/*  42 */       BridgePartData bridgePart = cell.getBridgeAtSurfaceAt(xTile, yTile);
/*  43 */       if (bridgePart != null)
/*     */       {
/*  45 */         return bridgePart.getHPos();
/*     */       }
/*     */     } 
/*  48 */     return -1000.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected byte getTextureForTile(int xTile, int yTile, int layer, long bridgeId) {
/*  59 */     if (bridgeId > 0L)
/*     */     {
/*  61 */       if (this.world.getServerConnection().getServerConnectionListener() != null) {
/*     */ 
/*     */         
/*  64 */         BridgeData hd = (BridgeData)this.world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(bridgeId));
/*  65 */         if (hd != null)
/*     */         {
/*  67 */           for (BridgePartData bpd : hd.getBridgeParts().values()) {
/*     */             
/*  69 */             if (bpd.getTileX() == xTile && bpd.getTileY() == yTile) {
/*     */               
/*  71 */               if (bpd.getMaterial() == BridgeConstants.BridgeMaterial.WOOD || bpd.getMaterial() == BridgeConstants.BridgeMaterial.ROPE)
/*  72 */                 return Tiles.Tile.TILE_PLANKS.id; 
/*  73 */               if (bpd.getMaterial() == BridgeConstants.BridgeMaterial.BRICK) {
/*  74 */                 return Tiles.Tile.TILE_COBBLESTONE.id;
/*     */               }
/*     */               
/*  77 */               return Tiles.Tile.TILE_STONE_SLABS.id;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*  83 */     if (layer == 0)
/*  84 */       return this.world.getNearTerrainBuffer().getRawType(xTile, yTile); 
/*  85 */     return this.world.getCaveBuffer().getRawType(xTile, yTile);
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
/*     */   public float getTileSteepness(int tilex, int tiley, int clayer) {
/*  99 */     if (getBridgeId() > 0L)
/*     */     {
/* 101 */       return 0.0F;
/*     */     }
/* 103 */     float highest = -100.0F;
/* 104 */     float lowest = 32000.0F;
/* 105 */     for (int x = 0; x <= 1; x++) {
/*     */       
/* 107 */       for (int y = 0; y <= 1; y++) {
/*     */         
/* 109 */         if (clayer >= 0) {
/*     */           
/* 111 */           float height = this.world.getNearTerrainBuffer().getHeight(tilex + x, tiley + y);
/* 112 */           if (height > highest)
/* 113 */             highest = height; 
/* 114 */           if (height < lowest) {
/* 115 */             lowest = height;
/*     */           }
/*     */         } else {
/*     */           
/* 119 */           float height = this.world.getCaveBuffer().getAdjustedFloor(tilex + x, tiley + y);
/* 120 */           if (height > highest)
/* 121 */             highest = height; 
/* 122 */           if (height < lowest)
/* 123 */             lowest = height; 
/*     */         } 
/*     */       } 
/*     */     } 
/* 127 */     return highest - lowest;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected float getCeilingForNode(int xNode, int yNode) {
/* 138 */     return this.world.getCaveBuffer().getAdjustedCeiling(xNode, yNode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected float getHeightForNode(int xNode, int yNode, int layer) {
/* 149 */     if (layer == 0) {
/* 150 */       return this.world.getNearTerrainBuffer().getHeight(xNode, yNode);
/*     */     }
/* 152 */     return this.world.getCaveBuffer().getAdjustedFloor(xNode, yNode);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected float[] getNodeHeights(int xNode, int yNode, int layer, long bridgeId) {
/* 158 */     float northWest = 0.0F;
/* 159 */     float northEast = 0.0F;
/* 160 */     float southWest = 0.0F;
/* 161 */     float southEast = 0.0F;
/*     */     
/* 163 */     if (bridgeId > 0L)
/*     */     {
/* 165 */       if (this.world.getServerConnection().getServerConnectionListener() != null) {
/*     */ 
/*     */         
/* 168 */         BridgeData hd = (BridgeData)this.world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(bridgeId));
/* 169 */         if (hd != null)
/*     */         {
/* 171 */           for (BridgePartData bpd : hd.getBridgeParts().values()) {
/*     */             
/* 173 */             if (bpd.getTileX() == xNode && bpd.getTileY() == yNode) {
/*     */               
/* 175 */               northWest = bpd.getRealHeight() / 10.0F;
/* 176 */               southEast = northWest + bpd.getSlope();
/* 177 */               if (bpd.getDir() == 0 || bpd.getDir() == 4) {
/*     */                 
/* 179 */                 northEast = northWest;
/* 180 */                 southWest = southEast;
/*     */               
/*     */               }
/*     */               else {
/*     */                 
/* 185 */                 northEast = southEast;
/* 186 */                 southWest = northWest;
/*     */               } 
/*     */               
/* 189 */               return new float[] { northWest, northEast, southWest, southEast };
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     northWest = getHeightForNode(xNode, yNode, layer);
/* 200 */     northEast = getHeightForNode(xNode + 1, yNode, layer);
/* 201 */     southWest = getHeightForNode(xNode, yNode + 1, layer);
/* 202 */     southEast = getHeightForNode(xNode + 1, yNode + 1, layer);
/*     */     
/* 204 */     return new float[] { northWest, northEast, southWest, southEast };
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
/*     */   protected boolean handleWrongLayer(int clientInput, int expectedDistance) {
/* 217 */     System.out.println("Wrong layer! " + clientInput + " vs " + expectedDistance);
/* 218 */     return true;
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
/*     */   protected boolean handleMoveTooFar(float clientInput, float expectedDistance) {
/* 237 */     return true;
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
/*     */   protected boolean handleMoveTooShort(float clientInput, float expectedDistance) {
/* 257 */     return true;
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
/*     */   protected boolean handleZError(float clientInput, float expectedPosition) {
/* 277 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void handlePlayerInRock() {
/* 288 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/* 290 */       int tilex = (int)(getX() / 4.0F);
/* 291 */       int tiley = (int)(getY() / 4.0F);
/* 292 */       System.out.println("IN rock at " + getX() + "," + getY() + ", " + tilex + "," + tiley);
/*     */     } 
/* 294 */     setXa(0.0F);
/* 295 */     setYa(0.0F);
/* 296 */     setZa(0.0F);
/* 297 */     setX(getXold());
/* 298 */     setY(getYold());
/* 299 */     setZ(getZold());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setLayer(int layer) {
/* 305 */     if (layer == -1)
/*     */     {
/* 307 */       this.world.getPlayer().setGroundOffset(0, true, true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected float getWaterLevel(float x, float y) {
/* 314 */     return this.world.getWorldRenderer().getWaterRenderer().getWaterLevel(x, y);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\PlayerMovementCheck.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */