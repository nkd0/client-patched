/*      */ package com.wurmonline.client.renderer.cave;
/*      */ 
/*      */ import com.wurmonline.client.game.CaveDataBuffer;
/*      */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*      */ import com.wurmonline.client.game.TerrainDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.MaterialInstance;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.cell.Cell;
/*      */ import com.wurmonline.client.renderer.cell.Volume;
/*      */ import com.wurmonline.client.renderer.light.LightManager;
/*      */ import com.wurmonline.client.renderer.structures.MineDoorData;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Random;
/*      */ import javax.vecmath.Point2f;
/*      */ import javax.vecmath.Point3f;
/*      */ import javax.vecmath.Point4f;
/*      */ import javax.vecmath.Tuple3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ final class CaveTileData
/*      */ {
/*      */   private int xTilePos;
/*      */   private int yTilePos;
/*      */   private CaveEntranceLighting entranceLight;
/*      */   private boolean entranceLightDisplayed;
/*      */   private final World world;
/*      */   private final Volume volume;
/*      */   private final NearTerrainDataBuffer nearTerrainBuffer;
/*      */   private final CaveDataBuffer caveBuffer;
/*      */   private boolean dirty;
/*      */   private boolean dirtyVolume;
/*      */   private boolean dirtyType;
/*   59 */   private final Map<Long, CaveCorner> corners = new HashMap<>();
/*   60 */   private final List<CaveTriangle> renderTriangles = new ArrayList<>();
/*   61 */   private List<CaveTriangle> pickTriangles = new ArrayList<>();
/*      */   
/*      */   private boolean isCaveExit = false;
/*   64 */   private static final Random random = new Random();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   71 */   private final float[] heights = new float[8];
/*      */   
/*      */   private boolean mineDoorPossible;
/*   74 */   private final Point4f[] mineDoorPoints = new Point4f[4];
/*   75 */   List<CaveTriangle> mineDoorTriangles = new ArrayList<>();
/*      */   
/*      */   private final VertexBuffer vboPick;
/*   78 */   private int numPickVertex = 0;
/*      */   
/*      */   private static MaterialInstance materialReflection;
/*      */   
/*      */   private static MaterialInstance caveDeferredMaterial;
/*      */   
/*      */   static {
/*   85 */     if (!Options.useGLSL.disabled())
/*      */     {
/*   87 */       if (GLHelper.useDeferredShading()) {
/*      */         
/*   89 */         materialReflection = Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance();
/*   90 */         caveDeferredMaterial = Material.load("material.gbuffer.static").instance();
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private final class Segment
/*      */   {
/*      */     public final VertexBuffer vbo;
/*      */     public Texture texture;
/*      */     public Texture normalmap;
/*      */     public Matrix textureMatrix;
/*      */     public int used;
/*      */     
/*      */     public Segment(VertexBuffer vbo, Texture texture, Matrix textureMatrix) {
/*  105 */       this.vbo = vbo;
/*  106 */       this.texture = texture;
/*  107 */       this.textureMatrix = textureMatrix;
/*  108 */       this.used = 0;
/*      */     }
/*      */   }
/*      */   
/*  112 */   private final List<Segment> segmentsStore = new ArrayList<>();
/*  113 */   private final List<Segment> segmentsUsed = new ArrayList<>();
/*      */ 
/*      */   
/*      */   CaveTileData(World world) {
/*  117 */     this.world = world;
/*  118 */     this.caveBuffer = world.getCaveBuffer();
/*  119 */     this.nearTerrainBuffer = world.getNearTerrainBuffer();
/*  120 */     this.vboPick = VertexBuffer.create(VertexBuffer.Usage.PICK, 128, true, false, false, true, false, 0, 0, true, false);
/*  121 */     this.xTilePos = -9999;
/*  122 */     this.yTilePos = -9999;
/*  123 */     this.volume = new Volume();
/*  124 */     this.dirty = true;
/*  125 */     this.dirtyVolume = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void prepareRender(int x, int y) {
/*  131 */     if (!isAt(x, y)) {
/*      */       
/*  133 */       this.xTilePos = x;
/*  134 */       this.yTilePos = y;
/*  135 */       this.dirty = true;
/*  136 */       this.dirtyVolume = true;
/*  137 */       this.dirtyType = true;
/*      */     } 
/*      */     
/*  140 */     if (this.caveBuffer.hasTempTypesChanged(x, y)) {
/*      */       
/*  142 */       this.dirty = true;
/*  143 */       this.dirtyVolume = true;
/*  144 */       this.dirtyType = true;
/*  145 */       this.caveBuffer.setTempTypesChanged(x, y, false);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  155 */     Tiles.Tile thisTile = this.caveBuffer.getTileType(this.xTilePos, this.yTilePos);
/*  156 */     this.isCaveExit = (thisTile == Tiles.Tile.TILE_CAVE_EXIT);
/*  157 */     this.dirtyType = false;
/*      */ 
/*      */ 
/*      */     
/*  161 */     if (this.dirty) {
/*  162 */       rebuild();
/*      */     }
/*      */     
/*  165 */     if (this.dirtyVolume) {
/*  166 */       calcVolume();
/*      */     }
/*      */   }
/*      */   
/*      */   void render(Queue queue, Cell cell) {
/*  171 */     Frustum frustum = queue.getFrustum();
/*      */ 
/*      */ 
/*      */     
/*  175 */     if (!isVisible(frustum))
/*      */       return; 
/*  177 */     for (Segment segment : this.segmentsUsed) {
/*      */       
/*  179 */       Primitive prim = queue.reservePrimitive();
/*      */       
/*  181 */       prim.setDefaultState();
/*  182 */       prim.index = null;
/*  183 */       prim.vertex = segment.vbo;
/*  184 */       prim.num = segment.used / 3;
/*  185 */       if (this.world.getPlayerLayer() >= 0 || this.world.getServerConnection().canFly()) {
/*  186 */         prim.twosided = false;
/*      */       } else {
/*  188 */         prim.twosided = true;
/*      */       } 
/*  190 */       prim.offset = 0;
/*  191 */       prim.type = Primitive.Type.TRIANGLES;
/*  192 */       prim.lightManager = (LightManager)queue.getPrimaryLightManager();
/*  193 */       prim.numSecondaryLights = LightManager.getMaxSecondaryLights(prim.lightManager, 0, null);
/*  194 */       prim.texture[0] = segment.texture;
/*  195 */       if (!queue.isDeferred()) {
/*      */         
/*  197 */         prim.texture[1] = (Texture)ResourceTextureLoader.getTexture("img.texture.cave.noise");
/*      */       }
/*      */       else {
/*      */         
/*  201 */         prim.texture[3] = segment.normalmap;
/*      */       } 
/*  203 */       prim.texenv[0] = Primitive.TexEnv.MODULATE;
/*  204 */       prim.texenv[1] = Primitive.TexEnv.MODULATE;
/*  205 */       prim.blendmode = Primitive.BlendMode.OPAQUE;
/*      */ 
/*      */       
/*  208 */       MaterialInstance material = queue.isDeferred() ? caveDeferredMaterial : (queue.isReflection() ? materialReflection : null);
/*  209 */       prim.shininess = 0.4F;
/*  210 */       prim.specular = Color.WHITE;
/*  211 */       if (material != null) {
/*      */         
/*  213 */         prim.program = material.getProgram();
/*  214 */         prim.bindings = material.getProgramBindings(prim.program);
/*  215 */         prim.materialInstance = material;
/*      */       } 
/*      */       
/*  218 */       queue.queue(prim, null);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isAt(int x, int y) {
/*  224 */     return (this.xTilePos == x && this.yTilePos == y);
/*      */   }
/*      */ 
/*      */   
/*      */   private void resetMineDoor() {
/*  229 */     this.mineDoorPossible = false;
/*  230 */     this.mineDoorPoints[0] = null;
/*  231 */     this.mineDoorPoints[1] = null;
/*  232 */     this.mineDoorPoints[2] = null;
/*  233 */     this.mineDoorPoints[3] = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateEntranceLight() {
/*  239 */     if (this.isCaveExit && this.mineDoorTriangles.isEmpty()) {
/*      */       
/*  241 */       if (this.entranceLight == null) {
/*      */         
/*  243 */         float lx = (this.xTilePos + 0.5F) * 4.0F;
/*  244 */         float lz = (this.yTilePos + 0.5F) * 4.0F;
/*  245 */         float lh = this.caveBuffer.getInterpolatedFloor(lx, lz) + 2.0F;
/*      */         
/*  247 */         this.entranceLight = new CaveEntranceLighting(this.world, lx, lz, lh);
/*      */       } 
/*      */       
/*  250 */       if (!this.entranceLightDisplayed)
/*      */       {
/*  252 */         this.world.getLightManager(-1).addLight(this.entranceLight);
/*  253 */         this.entranceLightDisplayed = true;
/*      */       
/*      */       }
/*      */     
/*      */     }
/*  258 */     else if (this.entranceLight != null) {
/*      */       
/*  260 */       if (this.entranceLightDisplayed) {
/*      */         
/*  262 */         this.world.getLightManager(-1).removeLight(this.entranceLight);
/*  263 */         this.entranceLightDisplayed = false;
/*      */       } 
/*      */       
/*  266 */       this.entranceLight = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void rebuild() {
/*  273 */     Tiles.Tile thisTile = this.caveBuffer.getTileType(this.xTilePos, this.yTilePos);
/*      */ 
/*      */     
/*  276 */     ResourceTextureLoader.getTexture(thisTile.getTextureResource());
/*      */ 
/*      */     
/*  279 */     if (!Tiles.isSolidCave(thisTile)) {
/*      */ 
/*      */       
/*  282 */       resetMineDoor();
/*      */ 
/*      */       
/*  285 */       this.corners.clear();
/*  286 */       this.renderTriangles.clear();
/*      */       
/*  288 */       this.segmentsStore.addAll(this.segmentsUsed);
/*  289 */       this.segmentsUsed.clear();
/*      */ 
/*      */       
/*  292 */       List<CaveTriangle> newPickTriangles = new ArrayList<>();
/*  293 */       tesselate(this.renderTriangles, false);
/*  294 */       tesselate(newPickTriangles, true);
/*      */       
/*  296 */       List<CaveTriangle> newDoorTriangles = new ArrayList<>();
/*  297 */       if (this.mineDoorPossible) {
/*      */         
/*  299 */         Tiles.Tile surfaceTile = this.nearTerrainBuffer.getTileType(this.xTilePos, this.yTilePos);
/*  300 */         if (surfaceTile != Tiles.Tile.TILE_HOLE && this.world.getPlayerLayer() == -1 && !MineDoorData.doorExists(this.xTilePos, this.yTilePos))
/*      */         {
/*  302 */           subDivideQuad(surfaceTile.textureResource, newDoorTriangles, 6, this.mineDoorPoints[0], this.mineDoorPoints[2], this.mineDoorPoints[1], this.mineDoorPoints[3], 0.0F, 0.0F, 0.0F, 0.0F, Options.caveDetail
/*      */               
/*  304 */               .value());
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  309 */       for (CaveCorner corner : this.corners.values()) {
/*  310 */         corner.normalize();
/*      */       }
/*      */       
/*  313 */       for (CaveTriangle triangle : this.renderTriangles)
/*  314 */         triangle.normalize(); 
/*  315 */       for (CaveTriangle triangle : newPickTriangles)
/*  316 */         triangle.normalize(); 
/*  317 */       for (CaveTriangle triangle : newDoorTriangles) {
/*  318 */         triangle.normalize();
/*      */       }
/*  320 */       buffer(this.renderTriangles, null);
/*      */       
/*  322 */       if (!newDoorTriangles.isEmpty()) {
/*      */         
/*  324 */         Matrix textureMatrix = null;
/*  325 */         int entrance = this.caveBuffer.getCaveEntranceBorder(this.xTilePos, this.yTilePos);
/*  326 */         if (entrance != 0) {
/*      */           
/*  328 */           textureMatrix = Matrix.createIdentity();
/*  329 */           textureMatrix.fromTranslationRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float)Math.toRadians(entrance * -90.0D));
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  338 */         buffer(newDoorTriangles, textureMatrix);
/*      */       } 
/*      */       
/*  341 */       this.pickTriangles = newPickTriangles;
/*  342 */       this.mineDoorTriangles = newDoorTriangles;
/*      */       
/*  344 */       for (Segment segment : this.segmentsUsed) {
/*  345 */         segment.vbo.unlock();
/*      */       }
/*      */     } 
/*  348 */     updateEntranceLight();
/*      */     
/*  350 */     this.dirty = false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void calcVolume() {
/*  355 */     Tiles.Tile thisTile = this.caveBuffer.getTileType(this.xTilePos, this.yTilePos);
/*  356 */     if (Tiles.isSolidCave(thisTile)) {
/*      */ 
/*      */       
/*  359 */       this.volume.setEmpty();
/*      */     }
/*      */     else {
/*      */       
/*  363 */       short lowest = Short.MAX_VALUE;
/*  364 */       short highest = Short.MIN_VALUE;
/*  365 */       for (int xTile = this.xTilePos; xTile <= this.xTilePos + 1; xTile++) {
/*      */         
/*  367 */         for (int yTile = this.yTilePos; yTile <= this.yTilePos + 1; yTile++) {
/*      */           
/*  369 */           short f = this.caveBuffer.getRawFloor(xTile, yTile);
/*  370 */           short c = this.caveBuffer.getRawCeiling(xTile, yTile);
/*  371 */           if (f < lowest)
/*  372 */             lowest = f; 
/*  373 */           if (c > highest) {
/*  374 */             highest = c;
/*      */           }
/*      */         } 
/*      */       } 
/*  378 */       this.volume.set((this.xTilePos - 0.25F) * 4.0F, (lowest - 1) / 10.0F, (this.yTilePos - 0.25F) * 4.0F, (this.xTilePos + 1.25F) * 4.0F, (highest + 1) / 10.0F, (this.yTilePos + 1.25F) * 4.0F);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  384 */     this.dirtyVolume = false;
/*      */   }
/*      */ 
/*      */   
/*      */   void updateCaveEntrance() {
/*  389 */     setDirty();
/*      */   }
/*      */ 
/*      */   
/*      */   void setDirtyIfCovers(int x0, int y0, int x1, int y1) {
/*  394 */     if (x1 < this.xTilePos || y1 < this.yTilePos || x0 > this.xTilePos + 1 || y0 > this.yTilePos + 1) {
/*      */       return;
/*      */     }
/*      */     
/*  398 */     this.dirty = true;
/*  399 */     this.dirtyVolume = true;
/*      */     
/*  401 */     Cell cell = this.world.getCellRenderer().findCell((this.xTilePos * 4), (this.yTilePos * 4), -1);
/*  402 */     if (cell != null)
/*      */     {
/*  404 */       cell.setCellRenderablesTouchDirty = true;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void setDirty() {
/*  410 */     this.dirty = true;
/*  411 */     this.dirtyVolume = true;
/*      */     
/*  413 */     Cell cell = this.world.getCellRenderer().findCell((this.xTilePos * 4), (this.yTilePos * 4), -1);
/*  414 */     if (cell != null)
/*      */     {
/*  416 */       cell.setCellRenderablesTouchDirty = true;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void buffer(List<CaveTriangle> triangles, Matrix textureMatrix) {
/*  422 */     Segment segment = null;
/*  423 */     String lastTexture = "";
/*  424 */     for (CaveTriangle triangle : triangles) {
/*      */       
/*  426 */       if (segment == null || !triangle.texture.equals(lastTexture)) {
/*      */         
/*  428 */         ResourceTexture tritex = ResourceTextureLoader.getTexture(triangle.texture);
/*      */         
/*  430 */         segment = null;
/*  431 */         for (Segment s : this.segmentsUsed) {
/*      */           
/*  433 */           if (s.texture == tritex && s.used + 3 < s.vbo.getNumVertex()) {
/*      */             
/*  435 */             segment = s;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  440 */         if (segment == null) {
/*      */           
/*  442 */           if (this.segmentsStore.size() > 0) {
/*      */             
/*  444 */             segment = this.segmentsStore.get(this.segmentsStore.size() - 1);
/*  445 */             this.segmentsStore.remove(this.segmentsStore.size() - 1);
/*  446 */             segment.texture = (Texture)tritex;
/*  447 */             segment.normalmap = null;
/*  448 */             segment.used = 0;
/*      */             
/*  450 */             if (GLHelper.useNormalMaps())
/*      */             {
/*  452 */               segment.normalmap = getNormalMap(tritex);
/*      */             
/*      */             }
/*      */           }
/*      */           else {
/*      */             
/*  458 */             segment = new Segment(VertexBuffer.create(VertexBuffer.Usage.CAVE, 512, true, false, true, false, true, 2, 2, true, true), (Texture)tritex, textureMatrix);
/*      */             
/*  460 */             if (GLHelper.useNormalMaps())
/*      */             {
/*  462 */               segment.normalmap = getNormalMap(tritex);
/*      */             }
/*      */           } 
/*      */           
/*  466 */           segment.vbo.lock();
/*      */           
/*  468 */           this.segmentsUsed.add(segment);
/*      */         } 
/*      */         
/*  471 */         lastTexture = triangle.texture;
/*      */       } 
/*      */       
/*  474 */       FloatBuffer vertex = segment.vbo.getSystemBuffer();
/*      */ 
/*      */       
/*  477 */       float noiseDiv = 4.0F;
/*      */       
/*  479 */       float ox = this.world.getRenderOriginX(), oy = this.world.getRenderOriginY();
/*  480 */       vertex.put(triangle.corner0.point.x - ox); vertex.put(triangle.corner0.point.z); vertex.put(triangle.corner0.point.y - oy);
/*  481 */       vertex.put(triangle.normal0.x); vertex.put(triangle.normal0.z); vertex.put(triangle.normal0.y);
/*  482 */       vertex.put(triangle.corner0.color.x); vertex.put(triangle.corner0.color.y); vertex.put(triangle.corner0.color.z); vertex.put(1.0F);
/*  483 */       vertex.put(triangle.texCoords0.x); vertex.put(triangle.texCoords0.y);
/*  484 */       vertex.put(triangle.texCoords0.x / 4.0F); vertex.put(triangle.texCoords0.y / 4.0F);
/*      */       
/*  486 */       vertex.put(triangle.corner1.point.x - ox); vertex.put(triangle.corner1.point.z); vertex.put(triangle.corner1.point.y - oy);
/*  487 */       vertex.put(triangle.normal1.x); vertex.put(triangle.normal1.z); vertex.put(triangle.normal1.y);
/*  488 */       vertex.put(triangle.corner1.color.x); vertex.put(triangle.corner1.color.y); vertex.put(triangle.corner1.color.z); vertex.put(1.0F);
/*  489 */       vertex.put(triangle.texCoords1.x); vertex.put(triangle.texCoords1.y);
/*  490 */       vertex.put(triangle.texCoords1.x / 4.0F); vertex.put(triangle.texCoords1.y / 4.0F);
/*      */       
/*  492 */       vertex.put(triangle.corner2.point.x - ox); vertex.put(triangle.corner2.point.z); vertex.put(triangle.corner2.point.y - oy);
/*  493 */       vertex.put(triangle.normal2.x); vertex.put(triangle.normal2.z); vertex.put(triangle.normal2.y);
/*  494 */       vertex.put(triangle.corner2.color.x); vertex.put(triangle.corner2.color.y); vertex.put(triangle.corner2.color.z); vertex.put(1.0F);
/*  495 */       vertex.put(triangle.texCoords2.x); vertex.put(triangle.texCoords2.y);
/*  496 */       vertex.put(triangle.texCoords2.x / 4.0F); vertex.put(triangle.texCoords2.y / 4.0F);
/*      */       
/*  498 */       segment.used += 3;
/*      */       
/*  500 */       if (segment.used + 3 > segment.vbo.getNumVertex()) {
/*  501 */         segment = null;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private Texture getNormalMap(ResourceTexture texture) {
/*      */     try {
/*  509 */       String[] spl = texture.getUrl().getFilePath().split("/");
/*  510 */       String filename = spl[spl.length - 1];
/*  511 */       ResourceUrl normalUrl = texture.getUrl().derive(filename.replace(".dds", "_n.dds").replace(".png", "_n.png"));
/*      */       
/*  513 */       Object key = new Object();
/*  514 */       ResourceTextureLoader.prepareTexture(normalUrl, key, true);
/*  515 */       ResourceTexture ntex = ResourceTextureLoader.getPreparedTexture(normalUrl, key);
/*      */       
/*  517 */       return (Texture)ntex;
/*      */     }
/*  519 */     catch (Exception exception) {
/*      */ 
/*      */ 
/*      */       
/*  523 */       return null;
/*      */     } 
/*      */   }
/*      */   private void addFloorPickTriangles(List<CaveTriangle> triangles, int wallSide) {
/*      */     float x0, x1, y0, y1;
/*  528 */     int x = this.xTilePos;
/*  529 */     int y = this.yTilePos;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  535 */     float PICK_WIDTH = 0.2F;
/*  536 */     float curX = (x * 4);
/*  537 */     float curY = (y * 4);
/*  538 */     float nextX = ((x + 1) * 4);
/*  539 */     float nextY = ((y + 1) * 4);
/*  540 */     if (wallSide == 0) {
/*      */       
/*  542 */       x0 = curX + 0.2F;
/*  543 */       y0 = curY + 0.2F;
/*  544 */       x1 = nextX - 0.2F;
/*  545 */       y1 = nextY - 0.2F;
/*      */     }
/*  547 */     else if (wallSide == 8) {
/*      */       
/*  549 */       x0 = curX + 0.2F;
/*  550 */       y0 = curY - 0.2F;
/*  551 */       x1 = nextX - 0.2F;
/*  552 */       y1 = curY + 0.2F;
/*      */     }
/*  554 */     else if (wallSide == 10) {
/*      */       
/*  556 */       x0 = curX + 0.2F;
/*  557 */       y0 = curY - 0.2F + 4.0F;
/*  558 */       x1 = nextX - 0.2F;
/*  559 */       y1 = curY + 0.2F + 4.0F;
/*      */     }
/*  561 */     else if (wallSide == 9) {
/*      */       
/*  563 */       x0 = curX - 0.2F;
/*  564 */       y0 = curY + 0.2F;
/*  565 */       x1 = curX + 0.2F;
/*  566 */       y1 = nextY - 0.2F;
/*      */     }
/*  568 */     else if (wallSide == 11) {
/*      */       
/*  570 */       x0 = curX - 0.2F + 4.0F;
/*  571 */       y0 = curY + 0.2F;
/*  572 */       x1 = curX + 0.2F + 4.0F;
/*  573 */       y1 = nextY - 0.2F;
/*      */     }
/*      */     else {
/*      */       
/*  577 */       x0 = curX - 0.2F;
/*  578 */       y0 = curY - 0.2F;
/*  579 */       x1 = curX + 0.2F;
/*  580 */       y1 = curY + 0.2F;
/*      */     } 
/*      */     
/*  583 */     float z0 = this.caveBuffer.getExtrapolatedFloor(x0, y0, wallSide);
/*  584 */     float z1 = this.caveBuffer.getExtrapolatedFloor(x1, y0, wallSide);
/*  585 */     float z2 = this.caveBuffer.getExtrapolatedFloor(x0, y1, wallSide);
/*  586 */     float z3 = this.caveBuffer.getExtrapolatedFloor(x1, y1, wallSide);
/*      */     
/*  588 */     CaveCorner c0 = new CaveCorner(); c0.point = new Point3f(x0, y0, z0);
/*  589 */     CaveCorner c2 = new CaveCorner(); c2.point = new Point3f(x0, y1, z2);
/*  590 */     CaveCorner c1 = new CaveCorner(); c1.point = new Point3f(x1, y0, z1);
/*      */     
/*  592 */     CaveCorner c3 = new CaveCorner(); c3.point = new Point3f(x1, y1, z3);
/*  593 */     CaveCorner c4 = new CaveCorner(); c4.point = new Point3f(x0, y1, z2);
/*  594 */     CaveCorner c5 = new CaveCorner(); c5.point = new Point3f(x1, y0, z1);
/*      */     
/*  596 */     Point2f tex = new Point2f();
/*  597 */     triangles.add(new CaveTriangle("", x, y, wallSide, c1, c0, c2, tex, tex, tex));
/*  598 */     triangles.add(new CaveTriangle("", x, y, wallSide, c4, c3, c5, tex, tex, tex));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void tesselate(List<CaveTriangle> triangles, boolean pick) {
/*  604 */     int x = this.xTilePos;
/*  605 */     int y = this.yTilePos;
/*      */     
/*  607 */     Tiles.Tile tile = (this.caveBuffer.getExtra(x, y) == 0) ? this.caveBuffer.getTileType(x, y) : Tiles.getTile(this.caveBuffer.getExtra(x, y));
/*      */     
/*  609 */     if (tile == null) {
/*      */       
/*  611 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/*  613 */         System.out.println("Broken cave tile @ (" + x + ", " + y + ")");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/*  618 */     boolean exitUpLeft = this.caveBuffer.isOnExitTile(x, y);
/*  619 */     boolean exitUpRight = this.caveBuffer.isOnExitTile(x + 1, y);
/*  620 */     boolean exitDownLeft = this.caveBuffer.isOnExitTile(x, y + 1);
/*  621 */     boolean exitDownRight = this.caveBuffer.isOnExitTile(x + 1, y + 1);
/*      */     
/*  623 */     this.heights[0] = this.caveBuffer.getAdjustedFloor(x, y);
/*  624 */     this.heights[1] = this.caveBuffer.getAdjustedFloor(x + 1, y);
/*  625 */     this.heights[2] = this.caveBuffer.getAdjustedFloor(x, y + 1);
/*  626 */     this.heights[3] = this.caveBuffer.getAdjustedFloor(x + 1, y + 1);
/*      */     
/*  628 */     this.heights[4] = exitUpLeft ? this.nearTerrainBuffer.getHeight(x, y) : this.caveBuffer.getAdjustedCeiling(x, y);
/*  629 */     this.heights[5] = exitUpRight ? this.nearTerrainBuffer.getHeight(x + 1, y) : this.caveBuffer.getAdjustedCeiling(x + 1, y);
/*  630 */     this.heights[6] = exitDownLeft ? this.nearTerrainBuffer.getHeight(x, y + 1) : this.caveBuffer.getAdjustedCeiling(x, y + 1);
/*  631 */     this.heights[7] = exitDownRight ? this.nearTerrainBuffer.getHeight(x + 1, y + 1) : this.caveBuffer.getAdjustedCeiling(x + 1, y + 1);
/*      */     
/*  633 */     float noiseUpLeft = exitUpLeft ? 0.0F : this.caveBuffer.getNoisyTile(x, y);
/*  634 */     float noiseUpRight = exitUpRight ? 0.0F : this.caveBuffer.getNoisyTile(x + 1, y);
/*  635 */     float noiseDownLeft = exitDownLeft ? 0.0F : this.caveBuffer.getNoisyTile(x, y + 1);
/*  636 */     float noiseDownRight = exitDownRight ? 0.0F : this.caveBuffer.getNoisyTile(x + 1, y + 1);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  643 */     Point4f floorUpLeft = new Point4f(0.0F, 0.0F, 0.0F, 0.0F);
/*  644 */     Point4f floorUpRight = new Point4f(1.0F, 0.0F, 0.0F, 0.0F);
/*  645 */     Point4f floorDownLeft = new Point4f(0.0F, 1.0F, 0.0F, 0.0F);
/*  646 */     Point4f floorDownRight = new Point4f(1.0F, 1.0F, 0.0F, 0.0F);
/*      */ 
/*      */     
/*  649 */     Point4f ceilUpLeft = new Point4f(0.0F, 0.0F, 1.0F, this.caveBuffer.isOnExitBorder(x, y) ? 0.0F : 1.0F);
/*  650 */     Point4f ceilUpRight = new Point4f(1.0F, 0.0F, 1.0F, this.caveBuffer.isOnExitBorder(x + 1, y) ? 0.0F : 1.0F);
/*  651 */     Point4f ceilDownLeft = new Point4f(0.0F, 1.0F, 1.0F, this.caveBuffer.isOnExitBorder(x, y + 1) ? 0.0F : 1.0F);
/*  652 */     Point4f ceilDownRight = new Point4f(1.0F, 1.0F, 1.0F, this.caveBuffer.isOnExitBorder(x + 1, y + 1) ? 0.0F : 1.0F);
/*      */ 
/*      */     
/*  655 */     int subDivLevels = pick ? 0 : Options.caveDetail.value();
/*      */     
/*  657 */     if (pick) {
/*      */       
/*  659 */       boolean hasNorthWall = !Tiles.isSolidCave(this.caveBuffer.getTileType(this.xTilePos, this.yTilePos - 1));
/*  660 */       boolean hasWestWall = !Tiles.isSolidCave(this.caveBuffer.getTileType(this.xTilePos - 1, this.yTilePos));
/*  661 */       boolean hasNorthWestWall = !Tiles.isSolidCave(this.caveBuffer.getTileType(this.xTilePos - 1, this.yTilePos - 1));
/*  662 */       boolean hasSouthWall = !Tiles.isSolidCave(this.caveBuffer.getTileType(this.xTilePos, this.yTilePos + 1));
/*  663 */       boolean hasEastWall = !Tiles.isSolidCave(this.caveBuffer.getTileType(this.xTilePos + 1, this.yTilePos));
/*  664 */       addFloorPickTriangles(triangles, 0);
/*      */       
/*  666 */       if (this.caveBuffer.getCaveEntranceBorder(this.xTilePos, this.yTilePos) != 2)
/*  667 */         addFloorPickTriangles(triangles, 8); 
/*  668 */       if (this.caveBuffer.getCaveEntranceBorder(this.xTilePos, this.yTilePos) != 3) {
/*  669 */         addFloorPickTriangles(triangles, 9);
/*      */       }
/*      */       
/*  672 */       if (!hasSouthWall && this.caveBuffer.getCaveEntranceBorder(this.xTilePos, this.yTilePos) != 0)
/*  673 */         addFloorPickTriangles(triangles, 10); 
/*  674 */       if (!hasEastWall && this.caveBuffer.getCaveEntranceBorder(this.xTilePos, this.yTilePos) != 1) {
/*  675 */         addFloorPickTriangles(triangles, 11);
/*      */       }
/*      */       
/*  678 */       if (hasWestWall && hasNorthWall && hasNorthWestWall) {
/*  679 */         addFloorPickTriangles(triangles, 7);
/*      */       
/*      */       }
/*      */     
/*      */     }
/*  684 */     else if (this.caveBuffer.hasTempType(this.xTilePos, this.yTilePos)) {
/*      */       
/*  686 */       Tiles.Tile tempTile = this.caveBuffer.getTileTempType(this.xTilePos, this.yTilePos);
/*      */       
/*  688 */       subDivideQuad(tempTile.textureResource, triangles, 0, floorDownLeft, floorDownRight, floorUpLeft, floorUpRight, noiseDownLeft, noiseDownRight, noiseUpLeft, noiseUpRight, subDivLevels);
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/*  694 */       subDivideQuad(tile.textureResource, triangles, 0, floorDownLeft, floorDownRight, floorUpLeft, floorUpRight, noiseDownLeft, noiseDownRight, noiseUpLeft, noiseUpRight, subDivLevels);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  701 */     if (!this.isCaveExit) {
/*      */       
/*  703 */       Tiles.Tile ceiling = Tiles.Tile.TILE_CAVE;
/*  704 */       subDivideQuad(ceiling.textureResource, triangles, 1, ceilUpLeft, ceilUpRight, ceilDownLeft, ceilDownRight, noiseUpLeft, noiseUpRight, noiseDownLeft, noiseDownRight, subDivLevels);
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/*  711 */       this.mineDoorPossible = true;
/*  712 */       this.mineDoorPoints[0] = ceilUpRight;
/*  713 */       this.mineDoorPoints[1] = ceilUpLeft;
/*  714 */       this.mineDoorPoints[2] = ceilDownRight;
/*  715 */       this.mineDoorPoints[3] = ceilDownLeft;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  724 */     int exitSide = this.caveBuffer.getCaveEntranceBorder(x, y);
/*      */     
/*  726 */     Tiles.Tile tileUp = this.caveBuffer.getTileType(x, y - 1);
/*  727 */     if (exitSide != 2 && Tiles.isSolidCave(tileUp))
/*      */     {
/*  729 */       subDivideQuad(tileUp.textureResource, triangles, 3, floorUpLeft, floorUpRight, ceilUpLeft, ceilUpRight, noiseUpLeft, noiseUpRight, noiseUpLeft, noiseUpRight, subDivLevels);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  734 */     Tiles.Tile tileDown = this.caveBuffer.getTileType(x, y + 1);
/*  735 */     if (exitSide != 0 && Tiles.isSolidCave(tileDown))
/*      */     {
/*  737 */       subDivideQuad(tileDown.textureResource, triangles, 5, floorDownRight, floorDownLeft, ceilDownRight, ceilDownLeft, noiseDownRight, noiseDownLeft, noiseDownRight, noiseDownLeft, subDivLevels);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  742 */     Tiles.Tile tileRight = this.caveBuffer.getTileType(x + 1, y);
/*  743 */     if (exitSide != 1 && Tiles.isSolidCave(tileRight))
/*      */     {
/*  745 */       subDivideQuad(tileRight.textureResource, triangles, 4, floorUpRight, floorDownRight, ceilUpRight, ceilDownRight, noiseUpRight, noiseDownRight, noiseUpRight, noiseDownRight, subDivLevels);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  750 */     Tiles.Tile tileLeft = this.caveBuffer.getTileType(x - 1, y);
/*  751 */     if (exitSide != 3 && Tiles.isSolidCave(tileLeft))
/*      */     {
/*  753 */       subDivideQuad(tileLeft.textureResource, triangles, 2, floorDownLeft, floorUpLeft, ceilDownLeft, ceilUpLeft, noiseDownLeft, noiseUpLeft, noiseDownLeft, noiseUpLeft, subDivLevels);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Point4f midway(Point4f point0, Point4f point1) {
/*  761 */     return new Point4f((point0.x + point1.x) / 2.0F, (point0.y + point1.y) / 2.0F, (point0.z + point1.z) / 2.0F, (point0.w + point1.w) / 2.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private CaveCorner getCorner(Point4f fractions, float rawNoise) {
/*  788 */     long id = (long)((this.xTilePos + fractions.x) * 3129741.0F) + (long)((this.yTilePos + fractions.y) * 3.1297325E10F) + (long)(fractions.w * 3.129783E11F);
/*      */ 
/*      */     
/*  791 */     CaveCorner corner = this.corners.get(Long.valueOf(id));
/*  792 */     if (corner == null) {
/*      */       float noise;
/*  794 */       corner = new CaveCorner();
/*  795 */       this.corners.put(Long.valueOf(id), corner);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  801 */       corner.point = getInterpolatedPoint(fractions);
/*  802 */       corner.rawPoint = fractions;
/*      */       
/*  804 */       random.setSeed(id);
/*      */ 
/*      */       
/*  807 */       if ((fractions.x == 0.0F || fractions.x == 1.0F) && (fractions.y == 0.0F || fractions.y == 1.0F) && (fractions.z == 0.0F || fractions.z == 1.0F)) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  812 */         noise = 0.0F;
/*      */       }
/*      */       else {
/*      */         
/*  816 */         noise = rawNoise;
/*      */       } 
/*      */ 
/*      */       
/*  820 */       if (noise != 0.0F) {
/*      */         
/*  822 */         corner.point.add((Tuple3f)new Point3f(
/*  823 */               (float)random.nextGaussian() * noise * 0.25F, 
/*  824 */               (float)random.nextGaussian() * noise * 0.25F, 
/*  825 */               (float)random.nextGaussian() * noise * 0.25F));
/*  826 */         corner.normal.add((Tuple3f)new Point3f(
/*  827 */               (float)random.nextGaussian() * 0.2F, 
/*  828 */               (float)random.nextGaussian() * 0.2F, 
/*  829 */               (float)random.nextGaussian() * 0.2F));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  844 */       float surfaceHeight = TerrainLod.getHeight2(this.world, (TerrainDataBuffer)this.nearTerrainBuffer, (int)(corner.point.x * 4.0F), (int)(corner.point.y * 4.0F), null);
/*      */       
/*  846 */       if (corner.point.z > surfaceHeight) {
/*      */         
/*  848 */         if (Options.USE_DEV_DEBUG);
/*      */ 
/*      */ 
/*      */         
/*  852 */         corner.point.z = surfaceHeight;
/*      */       } 
/*      */ 
/*      */       
/*  856 */       float br = random.nextFloat() * 0.3F + 0.65F;
/*  857 */       float r = random.nextFloat() * 0.05F + br;
/*  858 */       float g = random.nextFloat() * 0.05F + br;
/*  859 */       float b = random.nextFloat() * 0.05F + br;
/*      */ 
/*      */ 
/*      */       
/*  863 */       if (corner.point.z < 0.0F) {
/*      */         
/*  865 */         r /= 1.0F - corner.point.z * 0.7F;
/*  866 */         g /= 1.0F - corner.point.z * 0.55F;
/*  867 */         b /= 1.0F - corner.point.z * 0.5F;
/*      */       } 
/*      */       
/*  870 */       corner.color.set(r, g, b);
/*      */     } 
/*      */     
/*  873 */     return corner;
/*      */   }
/*      */ 
/*      */   
/*      */   private Point3f getInterpolatedPoint(Point4f fractions) {
/*  878 */     float cz, cx = (this.xTilePos + fractions.x) * 4.0F;
/*  879 */     float cy = (this.yTilePos + fractions.y) * 4.0F;
/*      */ 
/*      */ 
/*      */     
/*  883 */     if (fractions.z != 0.0F && fractions.z != 1.0F) {
/*      */ 
/*      */       
/*  886 */       if (fractions.y != 0.0F && fractions.y != 1.0F)
/*      */       {
/*  888 */         int x = (fractions.x == 0.0F) ? 0 : 1;
/*  889 */         cz = getInterpolatedHeight(fractions.y, fractions.z, x + 0, x + 2, x + 4, x + 6);
/*      */       
/*      */       }
/*      */       else
/*      */       {
/*  894 */         int y = (fractions.y == 0.0F) ? 0 : 2;
/*  895 */         cz = getInterpolatedHeight(fractions.x, fractions.z, y + 0, y + 1, y + 4, y + 5);
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  901 */       int z = (fractions.z == 0.0F) ? 0 : 4;
/*  902 */       cz = getInterpolatedHeight(fractions.x, fractions.y, z + 0, z + 1, z + 2, z + 3);
/*      */     } 
/*      */ 
/*      */     
/*  906 */     return new Point3f(cx, cy, cz);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private float getInterpolatedHeight(float dx, float dy, int i0, int i1, int i2, int i3) {
/*  912 */     return this.heights[i0] * (1.0F - dx) * (1.0F - dy) + this.heights[i1] * dx * (1.0F - dy) + this.heights[i2] * (1.0F - dx) * dy + this.heights[i3] * dx * dy;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void subDivideQuad(String texture, List<CaveTriangle> triangles, int wallSide, Point4f pointUpLeft, Point4f pointUpRight, Point4f pointDownLeft, Point4f pointDownRight, float noiseUpLeft, float noiseUpRight, float noiseDownLeft, float noiseDownRight, int levels) {
/*  924 */     if (levels == 0) {
/*      */       
/*  926 */       CaveCorner cornerUpLeft = getCorner(pointUpLeft, noiseUpLeft);
/*  927 */       CaveCorner cornerUpRight = getCorner(pointUpRight, noiseUpRight);
/*  928 */       CaveCorner cornerDownLeft = getCorner(pointDownLeft, noiseDownLeft);
/*  929 */       CaveCorner cornerDownRight = getCorner(pointDownRight, noiseDownRight);
/*      */       
/*  931 */       tesselateQuad(texture, triangles, wallSide, cornerUpLeft, cornerUpRight, cornerDownLeft, cornerDownRight);
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  937 */     float noiseUp = (noiseUpLeft + noiseUpRight) / 2.0F;
/*  938 */     float noiseDown = (noiseDownLeft + noiseDownRight) / 2.0F;
/*  939 */     float noiseLeft = (noiseUpLeft + noiseDownLeft) / 2.0F;
/*  940 */     float noiseRight = (noiseUpRight + noiseDownRight) / 2.0F;
/*  941 */     float noiseMiddle = (noiseUp + noiseDown) / 2.0F;
/*      */     
/*  943 */     Point4f pointUp = midway(pointUpLeft, pointUpRight);
/*  944 */     Point4f pointDown = midway(pointDownLeft, pointDownRight);
/*  945 */     Point4f pointLeft = midway(pointUpLeft, pointDownLeft);
/*  946 */     Point4f pointRight = midway(pointUpRight, pointDownRight);
/*  947 */     Point4f pointMiddle = midway(pointUp, pointDown);
/*      */ 
/*      */     
/*  950 */     subDivideQuad(texture, triangles, wallSide, pointUpLeft, pointUp, pointLeft, pointMiddle, noiseUpLeft, noiseUp, noiseLeft, noiseMiddle, levels - 1);
/*      */ 
/*      */     
/*  953 */     subDivideQuad(texture, triangles, wallSide, pointUp, pointUpRight, pointMiddle, pointRight, noiseUp, noiseUpRight, noiseMiddle, noiseRight, levels - 1);
/*      */ 
/*      */     
/*  956 */     subDivideQuad(texture, triangles, wallSide, pointLeft, pointMiddle, pointDownLeft, pointDown, noiseLeft, noiseMiddle, noiseDownLeft, noiseDown, levels - 1);
/*      */ 
/*      */     
/*  959 */     subDivideQuad(texture, triangles, wallSide, pointMiddle, pointRight, pointDown, pointDownRight, noiseMiddle, noiseRight, noiseDown, noiseDownRight, levels - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void tesselateQuad(String texture, List<CaveTriangle> triangles, int wallSide, CaveCorner corner0, CaveCorner corner1, CaveCorner corner2, CaveCorner corner3) {
/*      */     Point2f texCoord0, texCoord1, texCoord2, texCoord3;
/*  978 */     float ox = this.world.getRenderOriginX(), oy = this.world.getRenderOriginY();
/*  979 */     float tox = ox / 4.0F, toy = oy / 4.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  985 */     switch (wallSide) {
/*      */       
/*      */       case 2:
/*  988 */         texCoord0 = new Point2f(corner0.point.y / 4.0F - toy, corner0.point.z / 4.0F);
/*  989 */         texCoord1 = new Point2f(corner1.point.y / 4.0F - toy, corner1.point.z / 4.0F);
/*  990 */         texCoord2 = new Point2f(corner2.point.y / 4.0F - toy, corner2.point.z / 4.0F);
/*  991 */         texCoord3 = new Point2f(corner3.point.y / 4.0F - toy, corner3.point.z / 4.0F);
/*      */         break;
/*      */       case 4:
/*  994 */         texCoord0 = new Point2f(-corner0.point.y / 4.0F + toy, corner0.point.z / 4.0F);
/*  995 */         texCoord1 = new Point2f(-corner1.point.y / 4.0F + toy, corner1.point.z / 4.0F);
/*  996 */         texCoord2 = new Point2f(-corner2.point.y / 4.0F + toy, corner2.point.z / 4.0F);
/*  997 */         texCoord3 = new Point2f(-corner3.point.y / 4.0F + toy, corner3.point.z / 4.0F);
/*      */         break;
/*      */       case 5:
/* 1000 */         texCoord0 = new Point2f(corner0.point.x / 4.0F - tox, corner0.point.z / 4.0F);
/* 1001 */         texCoord1 = new Point2f(corner1.point.x / 4.0F - tox, corner1.point.z / 4.0F);
/* 1002 */         texCoord2 = new Point2f(corner2.point.x / 4.0F - tox, corner2.point.z / 4.0F);
/* 1003 */         texCoord3 = new Point2f(corner3.point.x / 4.0F - tox, corner3.point.z / 4.0F);
/*      */         break;
/*      */       case 3:
/* 1006 */         texCoord0 = new Point2f(-corner0.point.x / 4.0F + tox, corner0.point.z / 4.0F);
/* 1007 */         texCoord1 = new Point2f(-corner1.point.x / 4.0F + tox, corner1.point.z / 4.0F);
/* 1008 */         texCoord2 = new Point2f(-corner2.point.x / 4.0F + tox, corner2.point.z / 4.0F);
/* 1009 */         texCoord3 = new Point2f(-corner3.point.x / 4.0F + tox, corner3.point.z / 4.0F);
/*      */         break;
/*      */       default:
/* 1012 */         texCoord0 = new Point2f(corner0.point.x / 4.0F - tox, corner0.point.y / 4.0F - toy);
/* 1013 */         texCoord1 = new Point2f(corner1.point.x / 4.0F - tox, corner1.point.y / 4.0F - toy);
/* 1014 */         texCoord2 = new Point2f(corner2.point.x / 4.0F - tox, corner2.point.y / 4.0F - toy);
/* 1015 */         texCoord3 = new Point2f(corner3.point.x / 4.0F - tox, corner3.point.y / 4.0F - toy);
/*      */         break;
/*      */     } 
/*      */ 
/*      */     
/* 1020 */     if (corner0.point.distance(corner2.point) > 0.01F)
/*      */     {
/* 1022 */       triangles.add(new CaveTriangle(texture, this.xTilePos, this.yTilePos, wallSide, corner0, corner3, corner2, texCoord0, texCoord3, texCoord2));
/*      */     }
/*      */     
/* 1025 */     if (corner1.point.distance(corner3.point) > 0.01F)
/*      */     {
/* 1027 */       triangles.add(new CaveTriangle(texture, this.xTilePos, this.yTilePos, wallSide, corner0, corner1, corner3, texCoord0, texCoord1, texCoord3));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void pick(Queue queue) {
/* 1036 */     List<CaveTriangle> curTriangles = this.pickTriangles;
/* 1037 */     List<CaveTriangle> curDoorTriangles = this.mineDoorTriangles;
/* 1038 */     if (this.vboPick.getNumVertex() < curTriangles.size() * 3 + curDoorTriangles.size() * 3) {
/* 1039 */       this.vboPick.resize(curTriangles.size() * 3 + curDoorTriangles.size() * 3);
/*      */     }
/* 1041 */     this.numPickVertex = 0;
/* 1042 */     FloatBuffer vertex = this.vboPick.lock();
/*      */     
/* 1044 */     subPick(curTriangles, vertex);
/* 1045 */     subPick(curDoorTriangles, vertex);
/*      */     
/* 1047 */     this.vboPick.unlock();
/*      */     
/* 1049 */     Primitive p = queue.reservePrimitive();
/* 1050 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 1051 */     p.type = Primitive.Type.TRIANGLES;
/* 1052 */     p.num = this.numPickVertex / 3;
/* 1053 */     p.vertex = this.vboPick;
/* 1054 */     p.twosided = true;
/* 1055 */     p.index = null;
/* 1056 */     queue.queue(p, null);
/*      */   }
/*      */ 
/*      */   
/*      */   private void subPick(List<CaveTriangle> triangles, FloatBuffer vertex) {
/* 1061 */     for (CaveTriangle triangle : triangles) {
/*      */       
/* 1063 */       ColorPicker.pushName(triangle.xTile);
/* 1064 */       ColorPicker.pushName(triangle.yTile);
/* 1065 */       ColorPicker.pushName(triangle.wallSide);
/*      */       
/* 1067 */       Color color = ColorPicker.colorCurrent();
/*      */       
/* 1069 */       float ox = this.world.getRenderOriginX(), oy = this.world.getRenderOriginY();
/*      */       
/* 1071 */       vertex.put(triangle.corner0.point.x - ox); vertex.put(triangle.corner0.point.z); vertex.put(triangle.corner0.point.y - oy);
/* 1072 */       vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(color.a);
/* 1073 */       vertex.put(triangle.corner1.point.x - ox); vertex.put(triangle.corner1.point.z); vertex.put(triangle.corner1.point.y - oy);
/* 1074 */       vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(color.a);
/* 1075 */       vertex.put(triangle.corner2.point.x - ox); vertex.put(triangle.corner2.point.z); vertex.put(triangle.corner2.point.y - oy);
/* 1076 */       vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(color.a);
/*      */       
/* 1078 */       ColorPicker.popName();
/* 1079 */       ColorPicker.popName();
/* 1080 */       ColorPicker.popName();
/*      */     } 
/*      */     
/* 1083 */     this.numPickVertex += triangles.size() * 3;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addTrianglesFor(int x, int y, int wallSide, List<CaveTriangle> triangles2) {
/* 1095 */     for (int i = 0; i < this.pickTriangles.size(); i++) {
/*      */       
/* 1097 */       CaveTriangle triangle = this.pickTriangles.get(i);
/* 1098 */       if (triangle.xTile == x && triangle.yTile == y && triangle.wallSide == wallSide)
/*      */       {
/* 1100 */         triangles2.add(triangle);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isCaveExit() {
/* 1107 */     return this.isCaveExit;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean isCaveExitVisible(Frustum frustum) {
/* 1119 */     if (!this.isCaveExit)
/*      */     {
/* 1121 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1125 */     Tiles.Tile tile = this.world.getNearTerrainBuffer().getTileType(this.xTilePos, this.yTilePos);
/* 1126 */     if (tile != Tiles.Tile.TILE_HOLE && !tile.isVisibleCaveDoor())
/*      */     {
/* 1128 */       return false;
/*      */     }
/*      */     
/* 1131 */     if (this.dirtyVolume) {
/* 1132 */       calcVolume();
/*      */     }
/*      */     
/* 1135 */     if (!isVisible(frustum))
/*      */     {
/* 1137 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1141 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean isCaveExitVisible(Frustum frustum, boolean fromOutside) {
/* 1153 */     if (!isCaveExitVisible(frustum))
/*      */     {
/* 1155 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1159 */     boolean occluded = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1218 */     return !occluded;
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isVisible(Frustum frustum) {
/* 1223 */     return this.volume.isVisible(frustum);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderCaveExitQuad(boolean fromOutside) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getX() {
/* 1253 */     return this.xTilePos;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getY() {
/* 1258 */     return this.yTilePos;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveTileData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */