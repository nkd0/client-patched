/*      */ package com.wurmonline.client.renderer.structures;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.SubPickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.StructureConstants;
/*      */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*      */ import com.wurmonline.shared.constants.StructureTypeEnum;
/*      */ import com.wurmonline.shared.constants.WallConstants;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class HouseData
/*      */   extends StructureData
/*      */ {
/*      */   private static final int HAS_NORTH_WALL = 1;
/*      */   private static final int HAS_WEST_WALL = 2;
/*      */   private static final int HAS_SOUTH_WALL = 4;
/*      */   private static final int HAS_EAST_WALL = 8;
/*      */   private static final float HEIGHT_OFFSET_TO_NEXT_ROOF = 3.5F;
/*      */   
/*      */   private final class HouseTile
/*      */   {
/*      */     final int iX;
/*      */     final int iY;
/*      */     final byte iLayer;
/*      */     boolean isWallCorner;
/*      */     int wallMask;
/*      */     
/*      */     HouseTile(int aX, int aY, byte aLayer) {
/*   82 */       this.iX = aX;
/*   83 */       this.iY = aY;
/*   84 */       this.iLayer = aLayer;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public int hashCode() {
/*   90 */       int prime = 31;
/*   91 */       int result = 1;
/*   92 */       result = 31 * result + getOuterType().hashCode();
/*   93 */       result = 31 * result + this.iX;
/*   94 */       result = 31 * result + this.iY;
/*   95 */       result = 31 * result + this.iLayer;
/*   96 */       return result;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean equals(Object obj) {
/*  102 */       if (this == obj)
/*  103 */         return true; 
/*  104 */       if (obj == null)
/*  105 */         return false; 
/*  106 */       if (!(obj instanceof HouseTile))
/*  107 */         return false; 
/*  108 */       HouseTile other = (HouseTile)obj;
/*  109 */       if (!getOuterType().equals(other.getOuterType()))
/*  110 */         return false; 
/*  111 */       if (this.iX != other.iX)
/*  112 */         return false; 
/*  113 */       if (this.iY != other.iY)
/*  114 */         return false; 
/*  115 */       if (this.iLayer != other.iLayer)
/*  116 */         return false; 
/*  117 */       return true;
/*      */     }
/*      */ 
/*      */     
/*      */     private HouseData getOuterType() {
/*  122 */       return HouseData.this;
/*      */     }
/*      */   }
/*      */   
/*  126 */   private final Map<Long, HouseRoofData> roofs = new HashMap<>();
/*      */   
/*  128 */   private final Map<Long, HouseFloorData> floors = new HashMap<>();
/*      */ 
/*      */   
/*  131 */   private final Map<Long, HouseWallData> walls = new HashMap<>();
/*      */ 
/*      */   
/*  134 */   private final Map<Long, HouseWallData> fakeWalls = new HashMap<>();
/*      */ 
/*      */   
/*  137 */   private final List<HouseTile> tiles = new ArrayList<>();
/*      */ 
/*      */   
/*      */   private String name;
/*      */ 
/*      */   
/*      */   private final VertexBuffer vbo;
/*      */   
/*      */   private final IndexBuffer ibo;
/*      */   
/*      */   private boolean needRebuiltVBO;
/*      */   
/*  149 */   private static final RenderState renderState = new RenderState();
/*      */   private boolean checkFirstTime;
/*      */   private boolean isHouseFlat;
/*      */   Map<Long, HouseRoofData> roofCalcMap;
/*      */   Map<Long, HouseRoofData> roofCheckMap;
/*      */   int heightLevel;
/*      */   public final void setName(String name) { this.name = name; }
/*      */   String getName() { return this.name; }
/*      */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) { return 0; }
/*      */   public void render(Queue queue) { renderWithMode(queue, ModelRenderMode.RENDER_NORMAL); }
/*      */   private void renderWithMode(Queue queue, ModelRenderMode mode) { if (isHouseFlat()) return;  if (!isFinished()) return;  if (mode == ModelRenderMode.RENDER_NORMAL) { ResourceTexture resourceTexture1 = ResourceTextureLoader.getTexture("img.texture.house.wall.roof".concat(world.getSeasonManager().getSeasonAppendix())); ResourceTexture resourceTexture2 = ResourceTextureLoader.getTexture("img.texture.house.wall.ceiling"); renderRoof(queue, (Texture)resourceTexture1, mode); renderCeiling(queue, (Texture)resourceTexture2, mode); } else { renderRoof(queue, (Texture)null, mode); }  }
/*      */   private boolean isHouseFlat() { if (this.checkFirstTime) { this.checkFirstTime = false; int listSize = this.tiles.size(); for (int i = 0; i < listSize; i++) { HouseTile tile = this.tiles.get(i); int worldX = tile.iX; int worldY = tile.iY; float h0 = this.terrainBuffer.getHeight(worldX, worldY); float h1 = this.terrainBuffer.getHeight(worldX + 1, worldY); float h2 = this.terrainBuffer.getHeight(worldX, worldY + 1); float h3 = this.terrainBuffer.getHeight(worldX + 1, worldY + 1); if (h0 == -1.0F || h1 == -1.0F || h2 == -1.0F || h3 == -1.0F) { this.checkFirstTime = true; break; }  if (h0 == h1 && h0 == h2 && h0 == h3) { this.isHouseFlat = true; } else { this.isHouseFlat = false; break; }  }  }  return this.isHouseFlat; }
/*      */   public boolean containsTile(int tx, int ty) { int listSize = this.tiles.size(); for (int i = 0; i < listSize; i++) { HouseTile t = this.tiles.get(i); if (t.iX == tx && t.iY == ty) return true;  }  return false; }
/*      */   public boolean isFinished() { return this.fakeWalls.isEmpty(); }
/*      */   public boolean isStatic() { return true; }
/*      */   private boolean isReverseWall(int x, int y, byte aLayer, int dir) { if (dir == 0) return isFree(x, y - 1, aLayer);  if (dir == 1) return isFree(x, y, aLayer);  if (Options.logExtraErrors.value()) System.out.println(dir + " is not a house direction!");  return false; }
/*  165 */   public void addWall(int aX, int aY, int aHeightOffset, byte dir, StructureTypeEnum type, String material, float r, float g, float b, float a, byte layer, String doorName, boolean overrideReverse) { short newType = WallConstants.translateWallType(type, material); StructureConstantsEnum sce = StructureConstantsEnum.getEnumByValue(newType); long wallId = Tiles.getHouseWallId(aX, aY, aHeightOffset, layer, dir); WallData oldWall = this.walls.remove(Long.valueOf(wallId)); if (oldWall != null) { world.getCollisionManager().removeStructure(oldWall); world.getCellRenderer().removeStructure(oldWall); oldWall.setRemoveFromAnimationList(true); if (Options.logExtraErrors.value()); }  WallData oldFakeWall = this.fakeWalls.remove(Long.valueOf(wallId)); if (oldFakeWall != null) { world.getCellRenderer().removeStructure(oldFakeWall); world.getCollisionManager().removeStructure(oldFakeWall); }  HouseWallData wall = new HouseWallData(wallId, this, aX, aY, aHeightOffset, dir, sce, isReverseWall(aX, aY, layer, dir), layer, doorName, overrideReverse); wall.initialize(); wall.setColor(r, g, b, a); this.walls.put(Long.valueOf(wallId), wall); world.getCellRenderer().addStructure(wall); world.getCollisionManager().addStructure(wall); world.getHud().getSelectBar().setNewSelectedIftheSameId((PickableUnit)wall); } private void addFakeWallIfFree(int aX, int aY, int aHeightOffset, byte dir, Set<Long> newWalls, byte layer) { long wallId = Tiles.getHouseWallId(aX, aY, aHeightOffset, layer, dir); if (this.walls.containsKey(Long.valueOf(wallId))) return;  newWalls.add(Long.valueOf(wallId)); if (this.fakeWalls.containsKey(Long.valueOf(wallId))) return;  HouseWallData wall = new HouseWallData(wallId, this, aX, aY, aHeightOffset, dir, StructureConstantsEnum.NO_WALL, isReverseWall(aX, aY, layer, dir), layer, null, false); wall.initialize(); this.fakeWalls.put(Long.valueOf(wallId), wall); world.getCellRenderer().addStructure(wall); } public void preparePick() {} public void touch() { getVolume().setEmpty(); for (HouseTile tile : this.tiles) { float h = this.terrainBuffer.getHeight(tile.iX, tile.iY); getVolume().growToFit((tile.iX * 4), h + 3.0F, (tile.iY * 4), ((tile.iX + 1) * 4), h + 4.0F, ((tile.iY + 1) * 4)); if (getLayer() != 0) { world.getCollisionManager().removeCaveCeiling(world.getCaveBuffer(), tile.iX, tile.iY); world.getCollisionManager().addCaveCeiling(world.getCaveBuffer(), tile.iX, tile.iY); }  }  this.needRebuiltVBO = true; } public boolean toggleTile(int aX, int aY, byte aLayer) { HouseTile tile = getTile(aX, aY, aLayer); if (tile == null) { this.tiles.add(new HouseTile(aX, aY, aLayer)); } else { this.tiles.remove(tile); }  touch(); this.cell.structureUpdated(this); buildWalls(); return (tile == null); } private HouseTile getTile(int aX, int aY, byte aLayer) { int listSize = this.tiles.size(); for (int i = 0; i < listSize; i++) { HouseTile tile = this.tiles.get(i); if (tile.iX == aX && tile.iY == aY && tile.iLayer == aLayer) return tile;  }  return null; } boolean isFree(int aX, int aY, byte aLayer) { return (getTile(aX, aY, aLayer) == null); } private void buildWalls() { Set<Long> newWalls = new HashSet<>(); int listSize = this.tiles.size(); int i; for (i = 0; i < listSize; i++) { HouseTile tile = this.tiles.get(i); tile.isWallCorner = false; tile.wallMask = 0; }  for (i = 0; i < listSize; i++) { HouseTile tile = this.tiles.get(i); if (isFree(tile.iX - 1, tile.iY, tile.iLayer)) { addFakeWallIfFree(tile.iX, tile.iY, 0, (byte)1, newWalls, tile.iLayer); tile.wallMask |= 0x2; tile.isWallCorner = true; HouseTile south = getTile(tile.iX, tile.iY + 1, tile.iLayer); if (south != null) south.isWallCorner = true;  }  if (isFree(tile.iX, tile.iY - 1, tile.iLayer)) { addFakeWallIfFree(tile.iX, tile.iY, 0, (byte)0, newWalls, tile.iLayer); tile.wallMask |= 0x1; tile.isWallCorner = true; HouseTile east = getTile(tile.iX + 1, tile.iY, tile.iLayer); if (east != null) east.isWallCorner = true;  }  if (isFree(tile.iX + 1, tile.iY, tile.iLayer)) { addFakeWallIfFree(tile.iX + 1, tile.iY, 0, (byte)1, newWalls, tile.iLayer); tile.wallMask |= 0x8; }  if (isFree(tile.iX, tile.iY + 1, tile.iLayer)) { addFakeWallIfFree(tile.iX, tile.iY + 1, 0, (byte)0, newWalls, tile.iLayer); tile.wallMask |= 0x4; }  }  for (Iterator<Map.Entry<Long, HouseWallData>> it = this.fakeWalls.entrySet().iterator(); it.hasNext(); ) { Map.Entry<Long, HouseWallData> entry = it.next(); if (!newWalls.contains(entry.getKey())) { world.getCellRenderer().removeStructure(entry.getValue()); it.remove(); }  }  } public HouseData(long aId, String aName, int aX, int aY, byte aLayer) { super(aId, aX, aY, 0, aLayer);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  267 */     this.checkFirstTime = true;
/*      */     
/*  269 */     this.isHouseFlat = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1246 */     this.roofCalcMap = new HashMap<>();
/*      */     
/* 1248 */     this.roofCheckMap = new HashMap<>();
/*      */     
/* 1250 */     this.heightLevel = 0; this.name = aName; this.vbo = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, 18, true, false, true, false, false, 2, 0, true, true); this.ibo = IndexBuffer.create(24, true, true); this.needRebuiltVBO = true; }
/*      */   private void renderRoof(Queue queue, Texture texture, ModelRenderMode mode) { renderCeiling(queue, texture, false, mode); }
/*      */   private void renderCeiling(Queue queue, Texture texture, ModelRenderMode mode) { renderCeiling(queue, texture, true, mode); }
/*      */   private void renderCeiling(Queue queue, Texture texture, boolean reverse, ModelRenderMode mode) { if (this.needRebuiltVBO) rebuildVertexBuffer();  Primitive p = queue.reservePrimitive(); int icount = this.tiles.size(); p.copyStateFrom(renderState); p.clearTextures(); p.clearProgram(); p.texture[0] = texture; p.vertex = this.vbo; p.index = this.ibo; p.type = Primitive.Type.TRIANGLESTRIP; p.num = 16 * icount - 2; if (reverse) p.offset = icount * 18 - 2;  queue.queue(p, null); }
/* 1254 */   private void rebuildVertexBuffer() { this.needRebuiltVBO = false; int icount = this.tiles.size(); if (this.vbo.getNumVertex() != icount * 18) { this.vbo.resize(icount * 18); this.ibo.resize(icount * 36); }  short currentIdx = 0; short lastIdx = -1; FloatBuffer vbuf = this.vbo.lock(); IntBuffer ibuf = this.ibo.lock(); for (int pass = 0; pass < 2; pass++) { for (Iterator<HouseTile> it = this.tiles.iterator(); it.hasNext(); ) { HouseTile tile = it.next(); int aX = tile.iX; int aY = tile.iY; byte aLayer = tile.iLayer; float normalY = 1.0F; if (pass == 1) normalY = -1.0F;  float floor0 = 0.0F; float floor1 = 0.0F; float floor2 = 0.0F; float floor3 = 0.0F; floor0 = this.terrainBuffer.getHeight(aX, aY); floor1 = this.terrainBuffer.getHeight(aX + 1, aY); floor2 = this.terrainBuffer.getHeight(aX, aY + 1); floor3 = this.terrainBuffer.getHeight(aX + 1, aY + 1); float floorUp = (floor0 + floor1) / 2.0F; float floorLeft = (floor0 + floor2) / 2.0F; float floorDown = (floor2 + floor3) / 2.0F; float floorRight = (floor1 + floor3) / 2.0F; float floorMiddle = (floor0 + floor1 + floor2 + floor3) / 4.0F; float height0 = getCeilingHeight(isWallCorner(aX, aY, aLayer)); float height1 = getCeilingHeight(isWallCorner(aX + 1, aY, aLayer)); float height2 = getCeilingHeight(isWallCorner(aX, aY + 1, aLayer)); float height3 = getCeilingHeight(isWallCorner(aX + 1, aY + 1, aLayer)); float heightUp = getCeilingHeight(((tile.wallMask & 0x1) > 0)); float heightLeft = getCeilingHeight(((tile.wallMask & 0x2) > 0)); float heightDown = getCeilingHeight(((tile.wallMask & 0x4) > 0)); float heightRight = getCeilingHeight(((tile.wallMask & 0x8) > 0)); float heightMiddle = 4.0F; vbuf.put((aX * 4)); vbuf.put(floorLeft + heightLeft); vbuf.put((aY + 0.5F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.0F); vbuf.put(0.5F); vbuf.put((aX * 4)); vbuf.put(floor2 + height2); vbuf.put((aY + 1.0F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.0F); vbuf.put(1.0F); vbuf.put((aX + 0.5F) * 4.0F); vbuf.put(floorMiddle + 4.0F); vbuf.put((aY + 0.5F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.5F); vbuf.put(0.5F); vbuf.put((aX + 0.5F) * 4.0F); vbuf.put(floorDown + heightDown); vbuf.put((aY + 1.0F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.5F); vbuf.put(1.0F); vbuf.put((aX + 1.0F) * 4.0F); vbuf.put(floor3 + height3); vbuf.put((aY + 1.0F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(1.0F); vbuf.put(1.0F); vbuf.put((aX + 1.0F) * 4.0F); vbuf.put(floorRight + heightRight); vbuf.put((aY + 0.5F) * 4.0F); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(1.0F); vbuf.put(0.5F); vbuf.put((aX + 1.0F) * 4.0F); vbuf.put(floor1 + height1); vbuf.put((aY * 4)); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(1.0F); vbuf.put(0.0F); vbuf.put((aX + 0.5F) * 4.0F); vbuf.put(floorUp + heightUp); vbuf.put((aY * 4)); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.5F); vbuf.put(0.0F); vbuf.put((aX * 4)); vbuf.put(floor0 + height0); vbuf.put((aY * 4)); vbuf.put(0.0F); vbuf.put(normalY); vbuf.put(0.0F); vbuf.put(0.0F); vbuf.put(0.0F); if (lastIdx >= 0) { ibuf.put(lastIdx); ibuf.put(currentIdx); }  if (pass == 0) { ibuf.put(currentIdx); ibuf.put(currentIdx + 1); ibuf.put(currentIdx + 2); ibuf.put(currentIdx + 3); ibuf.put(currentIdx + 4); ibuf.put(currentIdx + 4); ibuf.put(currentIdx + 2); ibuf.put(currentIdx + 5); ibuf.put(currentIdx + 6); ibuf.put(currentIdx + 6); ibuf.put(currentIdx + 2); ibuf.put(currentIdx + 7); ibuf.put(currentIdx + 8); ibuf.put(currentIdx + 8); ibuf.put(currentIdx + 2); ibuf.put(currentIdx); } else { ibuf.put(currentIdx); ibuf.put((short)(currentIdx + 8)); ibuf.put((short)(currentIdx + 2)); ibuf.put((short)(currentIdx + 7)); ibuf.put((short)(currentIdx + 6)); ibuf.put((short)(currentIdx + 6)); ibuf.put((short)(currentIdx + 2)); ibuf.put((short)(currentIdx + 5)); ibuf.put((short)(currentIdx + 4)); ibuf.put((short)(currentIdx + 4)); ibuf.put((short)(currentIdx + 2)); ibuf.put((short)(currentIdx + 3)); ibuf.put((short)(currentIdx + 1)); ibuf.put((short)(currentIdx + 1)); ibuf.put((short)(currentIdx + 2)); ibuf.put(currentIdx); }  lastIdx = currentIdx; currentIdx = (short)(currentIdx + 9); }  lastIdx = -1; }  this.ibo.unlock(); this.vbo.unlock(); } private int getCeilingHeight(boolean lowPoint) { if (!lowPoint) return 4;  return 3; } private boolean isWallCorner(int aX, int aY, byte aLayer) { HouseTile corner = getTile(aX, aY, aLayer); if (corner == null || corner.isWallCorner) return true;  return false; } private void calculateRoofConstruction(Map<Long, HouseRoofData> t) { if (t == null) {
/*      */ 
/*      */       
/* 1257 */       this.roofCalcMap.clear(); Iterator<HouseRoofData> iterator;
/* 1258 */       for (iterator = this.roofs.values().iterator(); iterator.hasNext(); ) {
/*      */         
/* 1260 */         HouseRoofData roof = iterator.next();
/* 1261 */         this.roofCalcMap.put(Long.valueOf(roof.id), roof);
/*      */       } 
/*      */       
/* 1264 */       this.roofCheckMap.clear();
/* 1265 */       for (iterator = this.roofs.values().iterator(); iterator.hasNext(); ) {
/*      */         
/* 1267 */         HouseRoofData roof = iterator.next();
/* 1268 */         this.roofCheckMap.put(Long.valueOf(roof.id), roof);
/*      */       } 
/*      */       
/* 1271 */       this.heightLevel = 0;
/*      */       
/* 1273 */       t = this.roofCalcMap;
/*      */     } 
/*      */     Iterator<HouseRoofData> it;
/* 1276 */     for (it = t.values().iterator(); it.hasNext(); ) {
/*      */       
/* 1278 */       HouseRoofData roof = it.next();
/*      */       
/* 1280 */       boolean remove = true;
/*      */ 
/*      */       
/* 1283 */       if (roof.roofState == StructureConstants.FloorState.PLANNING || roof.roofState == StructureConstants.FloorState.BUILDING) {
/*      */         
/* 1285 */         it.remove();
/*      */         
/*      */         continue;
/*      */       } 
/* 1289 */       int tileX = roof.xTile;
/* 1290 */       int tileY = roof.yTile;
/* 1291 */       float heightOffset1 = roof.getHeightOffset();
/*      */       
/* 1293 */       boolean isRoofNorth = isRoofFinishedAt(tileX + 0, tileY - 1, heightOffset1, this.roofCheckMap);
/* 1294 */       boolean isRoofNorthEast = isRoofFinishedAt(tileX + 1, tileY - 1, heightOffset1, this.roofCheckMap);
/* 1295 */       boolean isRoofEast = isRoofFinishedAt(tileX + 1, tileY - 0, heightOffset1, this.roofCheckMap);
/* 1296 */       boolean isRoofSouthEast = isRoofFinishedAt(tileX + 1, tileY + 1, heightOffset1, this.roofCheckMap);
/* 1297 */       boolean isRoofSouth = isRoofFinishedAt(tileX + 0, tileY + 1, heightOffset1, this.roofCheckMap);
/* 1298 */       boolean isRoofSouthWest = isRoofFinishedAt(tileX - 1, tileY + 1, heightOffset1, this.roofCheckMap);
/* 1299 */       boolean isRoofWest = isRoofFinishedAt(tileX - 1, tileY + 0, heightOffset1, this.roofCheckMap);
/* 1300 */       boolean isRoofNorthWest = isRoofFinishedAt(tileX - 1, tileY - 1, heightOffset1, this.roofCheckMap);
/*      */       
/* 1302 */       String modelName = StructureConstants.FloorType.getModelName(roof.roofType, roof.roofMaterial, roof.roofState) + ".";
/* 1303 */       float rotation = roof.getRotation();
/*      */       
/* 1305 */       byte special = roof.getSpecialRoofId();
/*      */ 
/*      */ 
/*      */       
/* 1309 */       if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && isRoofSouthEast && isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1317 */         remove = false;
/*      */       
/*      */       }
/* 1320 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthEast && isRoofSouthEast && !isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1325 */         rotation = 0.0F;
/* 1326 */         modelName = modelName + "15";
/*      */       }
/* 1328 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && !isRoofSouthEast && isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1333 */         rotation = 90.0F;
/* 1334 */         modelName = modelName + "15";
/*      */       
/*      */       }
/* 1337 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && !isRoofSouthEast && isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1342 */         rotation = 180.0F;
/* 1343 */         modelName = modelName + "12";
/*      */       }
/* 1345 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthEast && isRoofSouthEast && isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1350 */         rotation = 270.0F;
/* 1351 */         modelName = modelName + "12";
/*      */       }
/* 1353 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && isRoofSouthEast && !isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1358 */         rotation = 90.0F;
/* 1359 */         modelName = modelName + "12";
/*      */       }
/* 1361 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && isRoofSouthEast && isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1366 */         rotation = 0.0F;
/* 1367 */         modelName = modelName + "12";
/*      */       
/*      */       }
/* 1370 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofSouthWest && !isRoofSouthEast && isRoofNorthWest && isRoofNorthEast) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1375 */         rotation = 270.0F;
/* 1376 */         modelName = modelName + "11";
/*      */       }
/* 1378 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthWest && !isRoofSouthWest && isRoofNorthEast && isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1383 */         rotation = 180.0F;
/* 1384 */         modelName = modelName + "11";
/*      */       }
/* 1386 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthWest && !isRoofNorthEast && isRoofSouthWest && isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1391 */         rotation = 90.0F;
/* 1392 */         modelName = modelName + "11";
/*      */       }
/* 1394 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthWest && !isRoofNorthEast && isRoofSouthWest && !isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1399 */         rotation = 0.0F;
/* 1400 */         modelName = modelName + "11";
/*      */       
/*      */       }
/* 1403 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthEast && !isRoofSouthEast && !isRoofSouthWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1408 */         rotation = 0.0F;
/* 1409 */         modelName = modelName + "14";
/*      */       }
/* 1411 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && isRoofNorthEast && !isRoofSouthEast && !isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1416 */         rotation = 270.0F;
/* 1417 */         modelName = modelName + "14";
/*      */       }
/* 1419 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthEast && isRoofSouthEast && !isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1424 */         rotation = 180.0F;
/* 1425 */         modelName = modelName + "14";
/*      */       }
/* 1427 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthEast && !isRoofSouthEast && isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1432 */         rotation = 90.0F;
/* 1433 */         modelName = modelName + "14";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 1441 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofSouthEast && isRoofSouthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1445 */         rotation = 0.0F;
/* 1446 */         modelName = modelName + "8";
/*      */       }
/* 1448 */       else if (isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest && isRoofNorthWest && !isRoofSouthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1452 */         rotation = 270.0F;
/* 1453 */         modelName = modelName + "8";
/*      */       }
/* 1455 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && isRoofWest && !isRoofNorthWest && isRoofNorthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1459 */         rotation = 180.0F;
/* 1460 */         modelName = modelName + "8";
/*      */       }
/* 1462 */       else if (isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest && !isRoofNorthEast && isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1466 */         rotation = 90.0F;
/* 1467 */         modelName = modelName + "8";
/*      */ 
/*      */       
/*      */       }
/* 1471 */       else if (isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest && !isRoofSouthEast && isRoofNorthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1475 */         rotation = 270.0F;
/* 1476 */         modelName = modelName + "13";
/*      */       }
/* 1478 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofSouthWest && isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1482 */         rotation = 180.0F;
/* 1483 */         modelName = modelName + "13";
/*      */       }
/* 1485 */       else if (isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest && !isRoofNorthWest && isRoofSouthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1489 */         rotation = 90.0F;
/* 1490 */         modelName = modelName + "13";
/*      */       }
/* 1492 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && isRoofWest && !isRoofNorthEast && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1496 */         rotation = 0.0F;
/* 1497 */         modelName = modelName + "13";
/*      */ 
/*      */       
/*      */       }
/* 1501 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && isRoofWest && !isRoofNorthEast && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1505 */         rotation = 90.0F;
/* 1506 */         modelName = modelName + "10";
/*      */       }
/* 1508 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && isRoofWest && !isRoofSouthEast && !isRoofSouthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1512 */         rotation = 270.0F;
/* 1513 */         modelName = modelName + "10";
/*      */       }
/* 1515 */       else if (isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest && !isRoofSouthWest && !isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1520 */         rotation = 180.0F;
/* 1521 */         modelName = modelName + "10";
/*      */       }
/* 1523 */       else if (isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest && !isRoofNorthEast && !isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1527 */         rotation = 0.0F;
/* 1528 */         modelName = modelName + "10";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 1535 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest && isRoofSouthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1539 */         rotation = 180.0F;
/* 1540 */         modelName = modelName + "2";
/*      */       }
/* 1542 */       else if (!isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest && isRoofSouthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1546 */         rotation = 90.0F;
/* 1547 */         modelName = modelName + "2";
/*      */       }
/* 1549 */       else if (isRoofNorth && !isRoofEast && !isRoofSouth && isRoofWest && isRoofNorthWest) {
/*      */ 
/*      */ 
/*      */         
/* 1553 */         rotation = 0.0F;
/* 1554 */         modelName = modelName + "2";
/*      */       }
/* 1556 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && !isRoofWest && isRoofNorthEast) {
/*      */ 
/*      */ 
/*      */         
/* 1560 */         rotation = 270.0F;
/* 1561 */         modelName = modelName + "2";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 1568 */       else if (!isRoofNorth && !isRoofEast && !isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1571 */         rotation = 0.0F;
/* 1572 */         modelName = modelName + "1";
/*      */ 
/*      */       
/*      */       }
/* 1576 */       else if (isRoofNorth && !isRoofEast && !isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1579 */         rotation = 270.0F;
/* 1580 */         modelName = modelName + "5";
/*      */       }
/* 1582 */       else if (!isRoofNorth && isRoofEast && !isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1585 */         rotation = 180.0F;
/* 1586 */         modelName = modelName + "5";
/*      */       }
/* 1588 */       else if (!isRoofNorth && !isRoofEast && isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1591 */         rotation = 90.0F;
/* 1592 */         modelName = modelName + "5";
/*      */       }
/* 1594 */       else if (!isRoofNorth && !isRoofEast && !isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1597 */         rotation = 0.0F;
/* 1598 */         modelName = modelName + "5";
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 1603 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1606 */         rotation = 270.0F;
/* 1607 */         modelName = modelName + "9";
/*      */       }
/* 1609 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1612 */         rotation = 0.0F;
/* 1613 */         modelName = modelName + "9";
/*      */       }
/* 1615 */       else if (isRoofNorth && !isRoofEast && !isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1618 */         rotation = 90.0F;
/* 1619 */         modelName = modelName + "9";
/*      */       }
/* 1621 */       else if (!isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1624 */         rotation = 180.0F;
/* 1625 */         modelName = modelName + "9";
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 1630 */       else if (isRoofNorth && !isRoofEast && isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1633 */         rotation = 90.0F;
/* 1634 */         modelName = modelName + "6";
/*      */       }
/* 1636 */       else if (!isRoofNorth && isRoofEast && !isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1639 */         rotation = 0.0F;
/* 1640 */         modelName = modelName + "6";
/*      */ 
/*      */       
/*      */       }
/* 1644 */       else if (isRoofNorth && isRoofEast && isRoofSouth && !isRoofWest) {
/*      */ 
/*      */         
/* 1647 */         rotation = 90.0F;
/* 1648 */         modelName = modelName + "4";
/*      */       }
/* 1650 */       else if (!isRoofNorth && isRoofEast && isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1653 */         rotation = 0.0F;
/* 1654 */         modelName = modelName + "4";
/*      */       }
/* 1656 */       else if (isRoofNorth && !isRoofEast && isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1659 */         rotation = 270.0F;
/* 1660 */         modelName = modelName + "4";
/*      */       }
/* 1662 */       else if (isRoofNorth && isRoofEast && !isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1665 */         rotation = 180.0F;
/* 1666 */         modelName = modelName + "4";
/*      */ 
/*      */       
/*      */       }
/* 1670 */       else if (isRoofNorth && isRoofEast && isRoofSouth && isRoofWest) {
/*      */ 
/*      */         
/* 1673 */         rotation = 0.0F;
/* 1674 */         modelName = modelName + "7";
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1680 */       if (special != -1) {
/*      */         
/* 1682 */         rotation = roof.getRotation();
/* 1683 */         modelName = modelName + "." + special;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1688 */       roof.setRotation(rotation);
/* 1689 */       roof.setInternalHOffset(this.heightLevel * 3.5F);
/* 1690 */       roof.touch();
/* 1691 */       roof.changeModel(modelName);
/*      */       
/* 1693 */       if (remove)
/*      */       {
/* 1695 */         it.remove();
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1700 */     this.roofCheckMap.clear();
/* 1701 */     for (it = t.values().iterator(); it.hasNext(); ) {
/*      */       
/* 1703 */       HouseRoofData roof = it.next();
/* 1704 */       this.roofCheckMap.put(Long.valueOf(roof.id), roof);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1709 */     if (!this.roofCalcMap.isEmpty()) {
/*      */       
/* 1711 */       this.heightLevel++;
/* 1712 */       calculateRoofConstruction(this.roofCalcMap);
/*      */     } 
/*      */ 
/*      */     
/* 1716 */     if (this.cell != null)
/*      */     {
/* 1718 */       this.cell.structureUpdated(this); }  } public WallData getWallAt(int x, int y, int endX, int endY, byte layer) { return getWallAt(x, y, endX, endY, layer, 0); } public WallData getWallAt(int x, int y, int endX, int endY, byte layer, int height) { byte dir = (byte)((y == endY) ? 0 : 1); long wallId = Tiles.getHouseWallId(x, y, height, layer, dir); return this.walls.get(Long.valueOf(wallId)); } public FloorData getFloorAt(int x, int y, byte layer, int height) { long floorId = Tiles.getFloorId(x, y, height, layer); return this.floors.get(Long.valueOf(floorId)); } public RoofData getRoofAt(int x, int y, byte layer, int height) { long floorId = Tiles.getFloorId(x, y, height, layer); return this.roofs.get(Long.valueOf(floorId)); } public void setWallOpen(int aX, int aY, int aHeightOffset, byte layer, byte dir, boolean open, boolean canPass) { long wallId = Tiles.getHouseWallId(aX, aY, aHeightOffset, layer, dir); WallData wall = this.walls.get(Long.valueOf(wallId)); if (wall != null) { wall.setOpen(open); world.getCollisionManager().setMayPass(wall, canPass); } else if (Options.logExtraErrors.value()) { System.out.println("Attempted to open non-euclidean wall."); }  } public void setWallPassable(int aX, int aY, int aHeightOffset, byte layer, byte dir, boolean passable) { long wallId = Tiles.getHouseWallId(aX, aY, aHeightOffset, layer, dir); WallData wall = this.walls.get(Long.valueOf(wallId)); if (wall != null) { wall.setMayPass(passable); world.getCollisionManager().setMayPass(wall, passable); } else if (Options.logExtraErrors.value()) { System.out.println("Attempted to toggle non-euclidean wall."); }  } public final void setDamageState(long wallId, byte newState) { StructureData floor = this.floors.get(Long.valueOf(wallId)); if (floor != null) { floor.setDamageState(newState); return; }  StructureData roof = this.roofs.get(Long.valueOf(wallId)); if (roof != null) { roof.setDamageState(newState); return; }  StructureData wall = this.walls.get(Long.valueOf(wallId)); if (wall != null) { wall.setDamageState(newState); } else { StructureData sameWall = this.walls.get(Long.valueOf(wallId & 0xFFFFFFFFFFFFFFL)); if (sameWall != null) sameWall.setDamageState(newState);  }  } public String getHoverName() { return this.name; } public void remove() { Iterator<HouseWallData> iterator1; for (iterator1 = this.fakeWalls.values().iterator(); iterator1.hasNext(); ) { HouseWallData next = iterator1.next(); world.getCellRenderer().removeStructure(next); world.getCollisionManager().removeStructure(next); next.remove(); }  for (iterator1 = this.walls.values().iterator(); iterator1.hasNext(); ) { HouseWallData next = iterator1.next(); removeFromSelectBar((PickableUnit)next); world.getCellRenderer().removeStructure(next); world.getCollisionManager().removeStructure(next); next.remove(); }  for (Iterator<HouseFloorData> iterator = this.floors.values().iterator(); iterator.hasNext(); ) { HouseFloorData next = iterator.next(); removeFromSelectBar((PickableUnit)next); world.getCellRenderer().removeStructure(next); world.getCollisionManager().removeStructure(next); next.remove(); }  for (Iterator<HouseRoofData> it = this.roofs.values().iterator(); it.hasNext(); ) { HouseRoofData next = it.next(); removeFromSelectBar((PickableUnit)next); world.getCellRenderer().removeStructure(next); world.getCollisionManager().removeStructure(next); next.remove(); }  if (this.vbo != null) this.vbo.delete();  } private void removeFromSelectBar(PickableUnit pickableUnit) { if (pickableUnit != null) world.getHud().getSelectBar().removeItem(pickableUnit.getId());  } public void pick(Queue queue, boolean rough) {} public void renderShadow(Queue queue) {} public void renderPicked(Queue queue, RenderState state, Color color) {} public boolean targetMatches(int targetMask) { return ((targetMask & 0x800) != 0); } public AnimationData getAnimation(String animationName) { return null; } public ModelResourceWrapper getModelWrapper() { return null; } public void RemoveIndoorWall(int x, int y, int aHeightOffset, byte dir, byte layer) { long wallId = Tiles.getHouseWallId(x, y, aHeightOffset, layer, dir); WallData wall = this.walls.get(Long.valueOf(wallId)); if (wall != null) { this.walls.remove(Long.valueOf(wallId)); world.getCollisionManager().removeStructure(wall); }  world.getCellRenderer().removeStructure(wall); removeFromSelectBar((PickableUnit)wall); }
/*      */   public void addRoof(int x, int y, short heightOffset1, StructureConstants.FloorType roofType, StructureConstants.FloorMaterial roofMaterial, StructureConstants.FloorState roofState, byte layer, float rotation, byte specialRoofId) { long id = Tiles.getFloorId(x, y, heightOffset1, layer); RoofData oldRoof = this.roofs.remove(Long.valueOf(id)); if (oldRoof != null) { this.roofs.remove(Long.valueOf(id)); world.getCellRenderer().removeStructure(oldRoof); world.getCollisionManager().removeStructure(oldRoof); }  HouseRoofData roof = new HouseRoofData(id, this, x, y, heightOffset1, layer, roofType, roofMaterial, roofState, rotation, specialRoofId); roof.initialize(); this.roofs.put(Long.valueOf(id), roof); calculateRoofConstruction((Map<Long, HouseRoofData>)null); world.getCellRenderer().addStructure(roof); if (roofState == StructureConstants.FloorState.COMPLETED) world.getCollisionManager().addStructure(roof);  world.getHud().getSelectBar().setNewSelectedIftheSameId((PickableUnit)roof); }
/*      */   public void removeRoof(int x, int y, short heightOffset1, byte layer) { long id = Tiles.getFloorId(x, y, heightOffset1, layer); RoofData oldRoof = this.roofs.get(Long.valueOf(id)); this.roofs.remove(Long.valueOf(id)); removeFromSelectBar((PickableUnit)oldRoof); if (oldRoof != null) { world.getCellRenderer().removeStructure(oldRoof); world.getCollisionManager().removeStructure(oldRoof); }  calculateRoofConstruction((Map<Long, HouseRoofData>)null); }
/*      */   public void addFloor(int x, int y, short floorHeightOffset, StructureConstants.FloorType floorType, StructureConstants.FloorMaterial floorMaterial, StructureConstants.FloorState floorState, byte layer, byte dir) { long id = Tiles.getFloorId(x, y, floorHeightOffset, layer); FloorData oldFloor = this.floors.remove(Long.valueOf(id)); if (oldFloor != null) { world.getCollisionManager().removeStructure(oldFloor); world.getCellRenderer().removeStructure(oldFloor); oldFloor.setRemoveFromAnimationList(true); if (Options.logExtraErrors.value()); }  HouseFloorData floor = new HouseFloorData(id, this, x, y, floorHeightOffset, floorType, floorMaterial, floorState, layer, dir); floor.initialize(); this.floors.put(Long.valueOf(id), floor); world.getCellRenderer().addStructure(floor); world.getCollisionManager().addStructure(floor); world.getHud().getSelectBar().setNewSelectedIftheSameId((PickableUnit)floor); }
/*      */   public void removeFloor(int x, int y, short hOffset, byte layer) { long id = Tiles.getFloorId(x, y, hOffset, layer); if (this.floors != null && this.floors.containsKey(Long.valueOf(id))) { FloorData floor = this.floors.get(Long.valueOf(id)); this.floors.remove(Long.valueOf(floor.getId())); world.getCellRenderer().removeStructure(floor); world.getCollisionManager().removeStructure(floor); removeFromSelectBar((PickableUnit)floor); }  }
/*      */   public List<SubPickableUnit> getSubPickableUnitList() { return null; }
/*      */   private HouseRoofData getRoof(int tileX, int tileY, float heightOffset1, Map<Long, HouseRoofData> roofMap) { for (Iterator<HouseRoofData> it = roofMap.values().iterator(); it.hasNext(); ) { HouseRoofData roof = it.next(); if (roof.xTile == tileX && roof.yTile == tileY && roof.getHeightOffset() == heightOffset1) return roof;  }  return null; }
/*      */   private boolean isRoofFinishedAt(int tileX, int tileY, float heightOffset1, Map<Long, HouseRoofData> roofMap) { HouseRoofData houseRoofData = getRoof(tileX, tileY, heightOffset1, roofMap); if (houseRoofData == null) return false;  if (houseRoofData.roofState == StructureConstants.FloorState.PLANNING) return false;  if (houseRoofData.roofState == StructureConstants.FloorState.BUILDING) return false;  return true; }
/* 1726 */   public Texture getIconTexture() { return null; }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public short getIconId() {
/* 1732 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getModel() {
/* 1738 */     return null;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\HouseData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */