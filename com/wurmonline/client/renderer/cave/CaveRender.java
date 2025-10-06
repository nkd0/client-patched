/*     */ package com.wurmonline.client.renderer.cave;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.CaveDataBuffer;
/*     */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*     */ import com.wurmonline.client.game.TerrainChangeListener;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.HitNamesData;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.renderer.terrain.weather.SkyOcclusion;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CaveRender
/*     */   implements CaveBufferChangeListener, TerrainChangeListener, Job
/*     */ {
/*     */   private static final int GRID_BITS = 5;
/*     */   private static final int GRID_SIZE = 32;
/*     */   private static final int GRID_MASK = 31;
/*     */   public static final int GRID_OFFSET = 16;
/*     */   private static final int OCCLUSION_MARGIN = 2;
/*     */   private final World world;
/*     */   private final CaveDataBuffer caveBuffer;
/*  55 */   private final CaveTileData[] caveTiles = new CaveTileData[1024];
/*     */   
/*     */   private CaveWallPicker caveWallPicker;
/*     */   
/*     */   private final ResourceTexture caveNoiseTexture;
/*     */   
/*     */   private final VertexBuffer vboEnd;
/*     */   
/*     */   private static MaterialInstance materialDeferred;
/*     */   
/*     */   private static MaterialInstance materialReflection;
/*  66 */   private VertexBuffer occlusionVertex = VertexBuffer.create(VertexBuffer.Usage.CAVE, 31104, true, false, false, false, false, 0, 0, true, true);
/*     */ 
/*     */   
/*     */   static {
/*  70 */     if (GLHelper.useDeferredShading()) {
/*     */       
/*  72 */       materialDeferred = Material.load("material.gbuffer.static").instance();
/*  73 */       materialReflection = Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public CaveRender(World world) {
/*  79 */     this.world = world;
/*  80 */     this.caveBuffer = world.getCaveBuffer();
/*  81 */     world.getCaveBuffer().addCaveBufferListener(this);
/*  82 */     world.getNearTerrainBuffer().addListener(this);
/*     */     
/*  84 */     for (int i = 0; i < this.caveTiles.length; i++)
/*     */     {
/*  86 */       this.caveTiles[i] = new CaveTileData(world);
/*     */     }
/*     */     
/*  89 */     this.caveNoiseTexture = ResourceTextureLoader.getTexture("img.texture.cave.noise");
/*  90 */     this.caveWallPicker = new CaveWallPicker(world);
/*     */     
/*  92 */     int numEndVertex = 264;
/*  93 */     this.vboEnd = VertexBuffer.create(VertexBuffer.Usage.CAVE, 264, true, false, false, false, false, 0, 0, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private CaveTileData getTile(int x, int y) {
/*  98 */     int index = (y & 0x1F) << 5 | x & 0x1F;
/*  99 */     return this.caveTiles[index];
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/* 104 */     int xTile = this.world.getPlayerCurrentTileX();
/* 105 */     int yTile = this.world.getPlayerCurrentTileY();
/*     */     
/* 107 */     for (int xOff = -16; xOff < 16; xOff++) {
/*     */       
/* 109 */       int x = xTile + xOff;
/* 110 */       for (int m = -16; m < 16; m++) {
/*     */         
/* 112 */         int y = yTile + m;
/* 113 */         CaveTileData tile = getTile(x, y);
/*     */ 
/*     */ 
/*     */         
/* 117 */         tile.prepareRender(x, y);
/*     */       } 
/*     */     } 
/*     */     
/* 121 */     float ox = this.world.getRenderOriginX(), oy = this.world.getRenderOriginY();
/*     */     
/* 123 */     FloatBuffer vertex = this.vboEnd.lock();
/*     */     
/* 125 */     float bias = 0.0F;
/*     */     
/* 127 */     for (int k = -16; k <= 16; k++) {
/*     */       
/* 129 */       int x = xTile + k;
/* 130 */       int y = yTile - 16;
/* 131 */       float h0 = this.caveBuffer.getAdjustedFloor(x, y);
/* 132 */       float h1 = this.caveBuffer.getAdjustedCeiling(x, y);
/* 133 */       vertex.put((x * 4) - ox); vertex.put(h1); vertex.put((y * 4) - oy + bias);
/* 134 */       vertex.put((x * 4) - ox); vertex.put(h0); vertex.put((y * 4) - oy + bias);
/*     */     } 
/*     */     
/* 137 */     for (int j = -16; j <= 16; j++) {
/*     */       
/* 139 */       int x = xTile + 16;
/* 140 */       int y = yTile + j;
/* 141 */       float h0 = this.caveBuffer.getAdjustedFloor(x, y);
/* 142 */       float h1 = this.caveBuffer.getAdjustedCeiling(x, y);
/* 143 */       vertex.put((x * 4) - ox - bias); vertex.put(h1); vertex.put((y * 4) - oy);
/* 144 */       vertex.put((x * 4) - ox - bias); vertex.put(h0); vertex.put((y * 4) - oy);
/*     */     } 
/*     */     
/* 147 */     for (int i = 16; i >= -16; i--) {
/*     */       
/* 149 */       int x = xTile + i;
/* 150 */       int y = yTile + 16;
/* 151 */       float h0 = this.caveBuffer.getAdjustedFloor(x, y);
/* 152 */       float h1 = this.caveBuffer.getAdjustedCeiling(x, y);
/* 153 */       vertex.put((x * 4) - ox); vertex.put(h1); vertex.put((y * 4) - oy - bias);
/* 154 */       vertex.put((x * 4) - ox); vertex.put(h0); vertex.put((y * 4) - oy - bias);
/*     */     } 
/*     */     
/* 157 */     for (int yOff = 16; yOff >= -16; yOff--) {
/*     */       
/* 159 */       int x = xTile - 16;
/* 160 */       int y = yTile + yOff;
/* 161 */       float h0 = this.caveBuffer.getAdjustedFloor(x, y);
/* 162 */       float h1 = this.caveBuffer.getAdjustedCeiling(x, y);
/* 163 */       vertex.put((x * 4) - ox + bias); vertex.put(h1); vertex.put((y * 4) - oy);
/* 164 */       vertex.put((x * 4) - ox + bias); vertex.put(h0); vertex.put((y * 4) - oy);
/*     */     } 
/* 166 */     this.vboEnd.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 171 */     Frustum frustum = queue.getFrustum();
/*     */     
/* 173 */     int xTile = this.world.getPlayerCurrentTileX();
/* 174 */     int yTile = this.world.getPlayerCurrentTileY();
/*     */     
/* 176 */     for (CaveTileData tile : this.caveTiles) {
/*     */       
/* 178 */       Cell cell = this.world.getCellRenderer().findCellFromTile(xTile, yTile, -1);
/* 179 */       tile.render(queue, cell);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 191 */     Primitive p = queue.reservePrimitive();
/* 192 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 193 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 194 */     p.vertex = this.vboEnd;
/* 195 */     p.index = null;
/* 196 */     p.twosided = true;
/* 197 */     p.num = this.vboEnd.getNumVertex() - 2;
/* 198 */     p.texture[0] = BuiltinTexture.getWhite();
/* 199 */     p.nolight = true;
/* 200 */     p.setColor(Color.BLACK);
/* 201 */     if (queue.isDeferred()) {
/*     */       
/* 203 */       p.materialInstance = materialDeferred;
/* 204 */       p.program = materialDeferred.getProgram();
/* 205 */       p.bindings = materialDeferred.getProgramBindings(p.program);
/*     */     }
/* 207 */     else if (queue.isReflection()) {
/*     */       
/* 209 */       p.materialInstance = materialReflection;
/* 210 */       p.program = materialReflection.getProgram();
/* 211 */       p.bindings = materialReflection.getProgramBindings(p.program);
/*     */     } 
/* 213 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderSkyOcclusion(Queue queue) {
/* 218 */     int xTile = this.world.getPlayerCurrentTileX();
/* 219 */     int yTile = this.world.getPlayerCurrentTileY();
/*     */     
/* 221 */     int extent = 32;
/* 222 */     float cameraH = this.world.getPlayerPosH();
/* 223 */     float maxTerrainH = cameraH + 200.0F;
/* 224 */     FloatBuffer fb = this.occlusionVertex.lock();
/* 225 */     int tris = 0;
/* 226 */     for (int xOff = -extent - 2; xOff < extent + 2; xOff++) {
/*     */       
/* 228 */       int x = xTile + xOff;
/* 229 */       for (int yOff = -extent - 2; yOff < extent + 2; yOff++) {
/*     */         
/* 231 */         int y = yTile + yOff;
/*     */         
/* 233 */         float usedH = this.world.getNearTerrainBuffer().getHeight(x, y);
/* 234 */         usedH = Math.min(usedH, maxTerrainH);
/* 235 */         fb.put((x * 4) - this.world.getRenderOriginX());
/* 236 */         fb.put(usedH);
/* 237 */         fb.put((y * 4) - this.world.getRenderOriginY());
/*     */         
/* 239 */         usedH = this.world.getNearTerrainBuffer().getHeight(x + 1, y);
/* 240 */         usedH = Math.min(usedH, maxTerrainH);
/* 241 */         fb.put((x * 4 + 4) - this.world.getRenderOriginX());
/* 242 */         fb.put(usedH);
/* 243 */         fb.put((y * 4) - this.world.getRenderOriginY());
/*     */         
/* 245 */         usedH = this.world.getNearTerrainBuffer().getHeight(x, y + 1);
/* 246 */         usedH = Math.min(usedH, maxTerrainH);
/* 247 */         fb.put((x * 4) - this.world.getRenderOriginX());
/* 248 */         fb.put(usedH);
/* 249 */         fb.put((y * 4 + 4) - this.world.getRenderOriginY());
/*     */         
/* 251 */         usedH = this.world.getNearTerrainBuffer().getHeight(x + 1, y);
/* 252 */         usedH = Math.min(usedH, maxTerrainH);
/* 253 */         fb.put((x * 4 + 4) - this.world.getRenderOriginX());
/* 254 */         fb.put(usedH);
/* 255 */         fb.put((y * 4) - this.world.getRenderOriginY());
/*     */         
/* 257 */         usedH = this.world.getNearTerrainBuffer().getHeight(x + 1, y + 1);
/* 258 */         usedH = Math.min(usedH, maxTerrainH);
/* 259 */         fb.put((x * 4 + 4) - this.world.getRenderOriginX());
/* 260 */         fb.put(usedH);
/* 261 */         fb.put((y * 4 + 4) - this.world.getRenderOriginY());
/*     */         
/* 263 */         usedH = this.world.getNearTerrainBuffer().getHeight(x, y + 1);
/* 264 */         usedH = Math.min(usedH, maxTerrainH);
/* 265 */         fb.put((x * 4) - this.world.getRenderOriginX());
/* 266 */         fb.put(usedH);
/* 267 */         fb.put((y * 4 + 4) - this.world.getRenderOriginY());
/*     */         
/* 269 */         tris += 2;
/*     */       } 
/*     */     } 
/* 272 */     this.occlusionVertex.unlock();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 282 */     Primitive p = queue.reservePrimitive();
/* 283 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 284 */     p.type = Primitive.Type.TRIANGLES;
/* 285 */     p.vertex = this.occlusionVertex;
/* 286 */     p.index = null;
/* 287 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 288 */     p.twosided = false;
/* 289 */     p.num = tris;
/* 290 */     p.texture[0] = BuiltinTexture.getWhite();
/* 291 */     p.program = SkyOcclusion.getInstance().getCaveProgram();
/* 292 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void caveChanged(int x0, int y0, int x1, int y1, boolean heightsChanged) {
/* 302 */     for (CaveTileData tile : this.caveTiles)
/*     */     {
/* 304 */       tile.setDirtyIfCovers(x0, y0, x1, y1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAllDirty() {
/* 310 */     for (CaveTileData tile : this.caveTiles)
/*     */     {
/* 312 */       tile.setDirty();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(Queue queue) {
/* 318 */     Frustum frustum = queue.getFrustum();
/* 319 */     for (CaveTileData tile : this.caveTiles) {
/*     */       
/* 321 */       if (tile.isVisible(frustum))
/*     */       {
/* 323 */         tile.pick(queue); } 
/*     */     } 
/*     */   }
/*     */   public PickableUnit getPickedWall(HitNamesData hitNames) {
/*     */     int xNeighbor, yNeighbor;
/*     */     Tiles.Tile neighborTile;
/*     */     List<CaveTriangle> triangles;
/* 330 */     int x = hitNames.next();
/* 331 */     int y = hitNames.next();
/* 332 */     int wallSide = hitNames.next();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 337 */     switch (wallSide) {
/*     */       
/*     */       case 2:
/* 340 */         xNeighbor = x - 1;
/* 341 */         yNeighbor = y;
/*     */         break;
/*     */       case 4:
/* 344 */         xNeighbor = x + 1;
/* 345 */         yNeighbor = y;
/*     */         break;
/*     */       case 5:
/* 348 */         xNeighbor = x;
/* 349 */         yNeighbor = y + 1;
/*     */         break;
/*     */       case 3:
/* 352 */         xNeighbor = x;
/* 353 */         yNeighbor = y - 1;
/*     */         break;
/*     */       case 11:
/* 356 */         xNeighbor = x;
/* 357 */         yNeighbor = y;
/*     */         break;
/*     */       case 10:
/* 360 */         xNeighbor = x;
/* 361 */         yNeighbor = y;
/*     */         break;
/*     */       default:
/* 364 */         xNeighbor = x;
/* 365 */         yNeighbor = y;
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 373 */     if (wallSide == 6) {
/*     */       
/* 375 */       neighborTile = this.world.getNearTerrainBuffer().getTileType(xNeighbor, yNeighbor);
/* 376 */       triangles = (getTile(x, y)).mineDoorTriangles;
/*     */     }
/*     */     else {
/*     */       
/* 380 */       neighborTile = this.caveBuffer.getTileType(xNeighbor, yNeighbor);
/*     */ 
/*     */ 
/*     */       
/* 384 */       triangles = new ArrayList<>();
/* 385 */       getTile(x, y).addTrianglesFor(x, y, wallSide, triangles);
/*     */     } 
/*     */     
/* 388 */     String name = (wallSide == 1) ? "Cave ceiling" : neighborTile.getTileName((byte)wallSide);
/*     */     
/* 390 */     CaveWallPicker picker = this.caveWallPicker;
/* 391 */     if (this.caveWallPicker.getXNeighbor() != xNeighbor || this.caveWallPicker
/* 392 */       .getYNeighbor() != yNeighbor || this.caveWallPicker
/* 393 */       .getWallId() != wallSide)
/*     */     {
/* 395 */       this.caveWallPicker = picker = new CaveWallPicker(this.world);
/*     */     }
/* 397 */     picker.init(x, y, wallSide, xNeighbor, yNeighbor, name, triangles);
/*     */     
/* 399 */     return picker;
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
/*     */   public boolean isTerrainVisible(Frustum frustum) {
/* 413 */     for (CaveTileData tile : this.caveTiles) {
/*     */       
/* 415 */       if (tile.isCaveExitVisible(frustum))
/*     */       {
/* 417 */         return true;
/*     */       }
/*     */     } 
/* 420 */     return false;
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
/*     */   public boolean isTerrainReallyVisible(Frustum frustum) {
/* 433 */     boolean visible = false;
/*     */     
/* 435 */     for (CaveTileData tile : this.caveTiles) {
/*     */       
/* 437 */       if (tile.isCaveExitVisible(frustum, false)) {
/*     */         
/* 439 */         visible = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 444 */     return visible;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCaveReallyVisible(Frustum frustum) {
/* 455 */     boolean visible = false;
/*     */     
/* 457 */     for (CaveTileData tile : this.caveTiles) {
/*     */       
/* 459 */       if (tile.isCaveExitVisible(frustum, true)) {
/*     */         
/* 461 */         visible = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 466 */     return visible;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged, boolean rowsReceived) {
/* 473 */     NearTerrainDataBuffer terrainBuffer = this.world.getNearTerrainBuffer();
/* 474 */     for (int x = x0; x < x1; x++) {
/*     */       
/* 476 */       for (int y = y0; y < y1; y++) {
/*     */         
/* 478 */         Tiles.Tile type = terrainBuffer.getTileType(x, y);
/* 479 */         if (type == Tiles.Tile.TILE_HOLE || Tiles.isMineDoor(type)) {
/*     */           
/* 481 */           CaveTileData candidate = getTile(x, y);
/* 482 */           if (candidate.isAt(x, y))
/*     */           {
/* 484 */             candidate.updateCaveEntrance();
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 494 */     Queue queue = (Queue)arg;
/*     */     
/* 496 */     Debugs.beginDebugTimer(queue.timeDebug);
/* 497 */     render(queue);
/* 498 */     Debugs.endDebugTimer(queue.timeDebug);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveRender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */