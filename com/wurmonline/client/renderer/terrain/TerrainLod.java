/*      */ package com.wurmonline.client.renderer.terrain;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.game.DistantTerrainDataBuffer;
/*      */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*      */ import com.wurmonline.client.game.TerrainChangeListener;
/*      */ import com.wurmonline.client.game.TerrainDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.job.JobCompletionCallback;
/*      */ import com.wurmonline.client.job.JobManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.MaterialInstance;
/*      */ import com.wurmonline.client.renderer.WorldRender;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.cell.Volume;
/*      */ import com.wurmonline.client.renderer.light.LightManager;
/*      */ import com.wurmonline.client.renderer.light.TerrainLightManager;
/*      */ import com.wurmonline.client.renderer.structures.MineDoorData;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.util.Random;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class TerrainLod
/*      */   implements TerrainChangeListener, Job, JobCompletionCallback
/*      */ {
/*      */   public static final int SIZE_SCALE = 4;
/*      */   private final World world;
/*   58 */   private final TerrainLightManager[] lightManager = new TerrainLightManager[4];
/*      */   
/*      */   private MaterialInstance material;
/*      */   
/*      */   private MaterialInstance materialModern;
/*      */   
/*      */   private MaterialInstance materialReflection;
/*      */   private MaterialInstance materialDeferred;
/*      */   private MaterialInstance shadowMaterial;
/*      */   private Texture shadowMap;
/*      */   private final int detail;
/*   69 */   private static final boolean[] detailDebugLights = new boolean[32];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   int xLodStart;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   int yLodStart;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int stepCount;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int stepSize;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int lodSize;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final TerrainLod innerLod;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final boolean tesselateUp;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final boolean tesselateDown;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  133 */   private float minHeight = 1.0E9F;
/*      */ 
/*      */   
/*  136 */   private float maxHeight = -1.0E9F;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final TerrainDataBuffer innerTerrainBuffer;
/*      */ 
/*      */ 
/*      */   
/*      */   private final TerrainDataBuffer outerTerrainBuffer;
/*      */ 
/*      */ 
/*      */   
/*      */   private final TerrainTexture[] terrainTextures;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean dirty;
/*      */ 
/*      */ 
/*      */   
/*      */   private final VertexBuffer vbo;
/*      */ 
/*      */ 
/*      */   
/*  161 */   private final IndexBuffer[] ibo = new IndexBuffer[4];
/*      */   
/*  163 */   private final Primitive[] primitive = new Primitive[4];
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean caveHolesAreTransparent;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCavesVisible;
/*      */ 
/*      */ 
/*      */   
/*  177 */   private final Volume[] volumes = new Volume[8];
/*      */   
/*      */   private final boolean isDistant;
/*      */   
/*      */   private volatile int jobToken;
/*      */   
/*      */   private volatile boolean jobDone;
/*      */   
/*  185 */   private static float terrainShininess = 0.5F;
/*      */ 
/*      */ 
/*      */   
/*      */   public TerrainLod(int lodDetail, int size, int width, boolean tesselateUp, boolean tesselateDown, TerrainLod innerLod, World world, WorldRender worldRenderer) {
/*  190 */     this.detail = lodDetail;
/*  191 */     this.world = world;
/*      */     
/*  193 */     this.stepSize = size;
/*  194 */     this.stepCount = width;
/*  195 */     this.lodSize = this.stepCount * this.stepSize;
/*      */     
/*  197 */     this.innerLod = innerLod;
/*  198 */     this.tesselateUp = tesselateUp;
/*  199 */     this.tesselateDown = tesselateDown;
/*      */     
/*  201 */     this.caveHolesAreTransparent = (this.detail <= 3);
/*      */     
/*  203 */     if (!Options.useGLSL.disabled() && !Options.useVBO.disabled())
/*      */     {
/*  205 */       if (GLHelper.useDeferredShading()) {
/*      */         
/*  207 */         this.material = Material.load("material.terrain.bumpmap").instance();
/*  208 */         this.materialDeferred = Material.load("material.gbuffer.terrain").instance();
/*  209 */         this.materialModern = Material.load("material.forward_dirlight").instance();
/*  210 */         this.materialReflection = Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance();
/*  211 */         this.shadowMaterial = Material.load("material.vsm.modern").instance();
/*      */       }
/*      */       else {
/*      */         
/*  215 */         this.material = Material.load("material.terrain.bumpmap").instance();
/*  216 */         this.materialModern = this.material;
/*  217 */         this.materialReflection = this.material;
/*  218 */         this.shadowMaterial = Material.load("material.vsm").instance();
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  225 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.TERRAIN, (width + 2) * (width + 2), true, false, true, true, false, 2, 2, false, true);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  230 */     for (int i = 0; i < 4; i++) {
/*  231 */       this.ibo[i] = IndexBuffer.create((this.stepCount / 2 + 2) * (this.stepCount / 2 + 1) * 4, false, true);
/*      */     }
/*  233 */     NearTerrainDataBuffer _nearTerrainBuffer = world.getNearTerrainBuffer();
/*  234 */     DistantTerrainDataBuffer _distantTerrainBuffer = world.getDistantTerrainBuffer();
/*      */ 
/*      */     
/*  237 */     boolean almostDistant = (this.detail == 7);
/*      */     
/*  239 */     this.isDistant = (this.detail > 7);
/*      */     
/*  241 */     this.jobToken = -1;
/*  242 */     this.jobDone = true;
/*      */     
/*  244 */     if (this.isDistant) {
/*      */       
/*  246 */       this.innerTerrainBuffer = (TerrainDataBuffer)_distantTerrainBuffer;
/*  247 */       this.outerTerrainBuffer = (TerrainDataBuffer)_distantTerrainBuffer;
/*      */     }
/*  249 */     else if (almostDistant) {
/*      */       
/*  251 */       this.innerTerrainBuffer = (TerrainDataBuffer)_nearTerrainBuffer;
/*  252 */       this.outerTerrainBuffer = (TerrainDataBuffer)_distantTerrainBuffer;
/*      */       
/*  254 */       this.outerTerrainBuffer.addListener(this);
/*      */     }
/*      */     else {
/*      */       
/*  258 */       this.innerTerrainBuffer = (TerrainDataBuffer)_nearTerrainBuffer;
/*  259 */       this.outerTerrainBuffer = (TerrainDataBuffer)_nearTerrainBuffer;
/*      */     } 
/*      */     
/*  262 */     this.innerTerrainBuffer.addListener(this);
/*      */     
/*  264 */     this.terrainTextures = new TerrainTexture[4];
/*  265 */     createTextures(_nearTerrainBuffer, _distantTerrainBuffer);
/*      */     
/*  267 */     this.lightManager[0] = new TerrainLightManager((LightManager)world.getLightManager(0), world);
/*  268 */     this.lightManager[1] = new TerrainLightManager((LightManager)world.getLightManager(0), world);
/*  269 */     this.lightManager[2] = new TerrainLightManager((LightManager)world.getLightManager(0), world);
/*  270 */     this.lightManager[3] = new TerrainLightManager((LightManager)world.getLightManager(0), world);
/*      */     int j;
/*  272 */     for (j = 0; j < 4; j++) {
/*      */       
/*  274 */       this.primitive[j] = new Primitive();
/*  275 */       (this.primitive[j]).type = Primitive.Type.TRIANGLESTRIP;
/*  276 */       (this.primitive[j]).vertex = this.vbo;
/*  277 */       (this.primitive[j]).index = this.ibo[j];
/*  278 */       (this.primitive[j]).statesort = 1 + j + this.detail * 5;
/*      */     } 
/*      */     
/*  281 */     for (j = 0; j < 8; j++) {
/*  282 */       this.volumes[j] = new Volume();
/*      */     }
/*  284 */     this.dirty = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void createTextures(NearTerrainDataBuffer _nearTerrainBuffer, DistantTerrainDataBuffer _distantTerrainBuffer) {
/*  291 */     int texSize = this.lodSize / 2;
/*      */     
/*  293 */     if (!this.isDistant) {
/*      */       
/*  295 */       this.terrainTextures[0] = new TerrainTexture(this, 0, 0, texSize, (TerrainDataBuffer)_nearTerrainBuffer, false, this.world);
/*  296 */       this.terrainTextures[1] = new TerrainTexture(this, 1, 0, texSize, (TerrainDataBuffer)_nearTerrainBuffer, false, this.world);
/*  297 */       this.terrainTextures[2] = new TerrainTexture(this, 0, 1, texSize, (TerrainDataBuffer)_nearTerrainBuffer, false, this.world);
/*  298 */       this.terrainTextures[3] = new TerrainTexture(this, 1, 1, texSize, (TerrainDataBuffer)_nearTerrainBuffer, false, this.world);
/*      */     }
/*      */     else {
/*      */       
/*  302 */       this.terrainTextures[0] = new TerrainTexture(this, 0, 0, texSize, (TerrainDataBuffer)_distantTerrainBuffer, true, this.world);
/*  303 */       this.terrainTextures[1] = new TerrainTexture(this, 1, 0, texSize, (TerrainDataBuffer)_distantTerrainBuffer, true, this.world);
/*  304 */       this.terrainTextures[2] = new TerrainTexture(this, 0, 1, texSize, (TerrainDataBuffer)_distantTerrainBuffer, true, this.world);
/*  305 */       this.terrainTextures[3] = new TerrainTexture(this, 1, 1, texSize, (TerrainDataBuffer)_distantTerrainBuffer, true, this.world);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void tesselate() {
/*  311 */     this.isCavesVisible = false;
/*  312 */     boolean isNearest = (this.innerLod == null);
/*      */     
/*  314 */     FloatBuffer vdata = this.vbo.lock();
/*      */     
/*  316 */     float[] n0 = { 0.0F, 1.0F, 0.0F };
/*  317 */     float[] n1 = { 0.0F, 1.0F, 0.0F };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  329 */     float vs = 0.25F;
/*  330 */     boolean repeatRow = false;
/*  331 */     boolean repeatColumn = false;
/*  332 */     boolean firstQuadY = true;
/*  333 */     boolean firstQuadX = true;
/*      */     
/*  335 */     boolean hasNormals = this.vbo.hasNormals();
/*      */     
/*  337 */     for (int y = 0; y <= this.stepCount; ) {
/*      */ 
/*      */       
/*  340 */       int _y0 = this.yLodStart + y * this.stepSize;
/*  341 */       float vy0 = _y0 * 0.25F;
/*  342 */       float ty1 = y / this.stepCount;
/*  343 */       float ty0 = 2.0F * ty1;
/*  344 */       if (ty0 >= 0.999F && firstQuadY) {
/*      */         
/*  346 */         ty0 = 1.0F;
/*  347 */         repeatRow = true;
/*      */       }
/*  349 */       else if (!firstQuadY) {
/*  350 */         ty0--;
/*      */       } 
/*  352 */       for (int x = 0; x <= this.stepCount; ) {
/*      */ 
/*      */         
/*  355 */         int _x0 = this.xLodStart + x * this.stepSize;
/*  356 */         float vx0 = _x0 * 0.25F;
/*  357 */         float tx1 = x / this.stepCount;
/*  358 */         float tx0 = 2.0F * tx1;
/*  359 */         if (tx0 >= 0.999F && firstQuadX) {
/*      */           
/*  361 */           tx0 = 1.0F;
/*  362 */           repeatColumn = true;
/*      */         }
/*  364 */         else if (!firstQuadX) {
/*  365 */           tx0--;
/*      */         } 
/*  367 */         boolean hvalid = false;
/*  368 */         float _h0 = 0.0F;
/*  369 */         float _d0 = 0.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  379 */         if (this.tesselateUp) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  384 */           float cover = 0.0F;
/*      */ 
/*      */           
/*  387 */           if ((y == 0 || y == this.stepCount) && (x & 0x1) == 1) {
/*      */             
/*  389 */             float hBefore = getHeight2(this.world, this.outerTerrainBuffer, _x0 - this.stepSize, _y0, n0);
/*  390 */             float hAfter = getHeight2(this.world, this.outerTerrainBuffer, _x0 + this.stepSize, _y0, n1);
/*  391 */             float dBefore = getDisplacement(this.world, this.innerTerrainBuffer, _x0 - this.stepSize, _y0);
/*  392 */             float dAfter = getDisplacement(this.world, this.innerTerrainBuffer, _x0 + this.stepSize, _y0);
/*  393 */             _h0 = (hBefore + hAfter) / 2.0F + 0.0F;
/*  394 */             _d0 = (dBefore + dAfter) / 2.0F + 0.0F;
/*  395 */             hvalid = true;
/*  396 */             n0[0] = (n0[0] + n1[0]) * 0.5F;
/*  397 */             n0[1] = (n0[1] + n1[1]) * 0.5F;
/*  398 */             n0[2] = (n0[2] + n1[2]) * 0.5F;
/*  399 */             float invlen = 1.0F / (float)Math.sqrt((n0[0] * n0[0] + n0[1] * n0[1] + n0[2] * n0[2]));
/*  400 */             n0[0] = n0[0] * invlen;
/*  401 */             n0[1] = n0[1] * invlen;
/*  402 */             n0[2] = n0[2] * invlen;
/*      */           } 
/*      */ 
/*      */           
/*  406 */           if ((x == 0 || x == this.stepCount) && (y & 0x1) == 1) {
/*      */             
/*  408 */             float hBefore = getHeight2(this.world, this.outerTerrainBuffer, _x0, _y0 - this.stepSize, n0);
/*  409 */             float hAfter = getHeight2(this.world, this.outerTerrainBuffer, _x0, _y0 + this.stepSize, n1);
/*  410 */             float dBefore = getDisplacement(this.world, this.innerTerrainBuffer, _x0, _y0 - this.stepSize);
/*  411 */             float dAfter = getDisplacement(this.world, this.innerTerrainBuffer, _x0, _y0 + this.stepSize);
/*  412 */             _h0 = (hBefore + hAfter) / 2.0F + 0.0F;
/*  413 */             _d0 = (dBefore + dAfter) / 2.0F + 0.0F;
/*  414 */             hvalid = true;
/*  415 */             n0[0] = (n0[0] + n1[0]) * 0.5F;
/*  416 */             n0[1] = (n0[1] + n1[1]) * 0.5F;
/*  417 */             n0[2] = (n0[2] + n1[2]) * 0.5F;
/*  418 */             float invlen = 1.0F / (float)Math.sqrt((n0[0] * n0[0] + n0[1] * n0[1] + n0[2] * n0[2]));
/*  419 */             n0[0] = n0[0] * invlen;
/*  420 */             n0[1] = n0[1] * invlen;
/*  421 */             n0[2] = n0[2] * invlen;
/*      */           } 
/*      */ 
/*      */           
/*  425 */           if (!hvalid && (y == 0 || y == this.stepCount || x == 0 || x == this.stepCount)) {
/*      */             
/*  427 */             _h0 = getHeight2(this.world, this.outerTerrainBuffer, _x0, _y0, n0);
/*  428 */             _d0 = getDisplacement(this.world, this.innerTerrainBuffer, _x0, _y0);
/*  429 */             hvalid = true;
/*      */           } 
/*      */         } 
/*      */         
/*  433 */         if (!hvalid) {
/*      */           
/*  435 */           _h0 = getHeight2(this.world, this.innerTerrainBuffer, _x0, _y0, n0);
/*  436 */           _d0 = getDisplacement(this.world, this.innerTerrainBuffer, _x0, _y0);
/*      */         } 
/*      */         
/*  439 */         if (_h0 > this.maxHeight) this.maxHeight = _h0; 
/*  440 */         if (_h0 < this.minHeight) this.minHeight = _h0;
/*      */         
/*  442 */         vdata.put(vx0 - this.world.getRenderOriginX());
/*  443 */         vdata.put(_h0);
/*  444 */         vdata.put(vy0 - this.world.getRenderOriginY());
/*  445 */         if (hasNormals) {
/*  446 */           vdata.put(n0);
/*      */         }
/*  448 */         vdata.put(Options.useGLSL.inCore() ? (_d0 + 0.5F) : 1.0F);
/*  449 */         vdata.put(1.0F);
/*  450 */         vdata.put(1.0F);
/*  451 */         vdata.put(1.0F);
/*      */         
/*  453 */         vdata.put(tx0);
/*  454 */         vdata.put(ty0);
/*  455 */         vdata.put(tx1);
/*  456 */         vdata.put(1.0F - ty1);
/*      */ 
/*      */ 
/*      */         
/*  460 */         if (repeatColumn) {
/*      */           
/*  462 */           repeatColumn = false;
/*  463 */           firstQuadX = false;
/*      */           
/*      */           continue;
/*      */         } 
/*  467 */         x++;
/*      */       } 
/*      */ 
/*      */       
/*  471 */       if (repeatRow) {
/*      */         
/*  473 */         repeatRow = false;
/*  474 */         firstQuadY = false;
/*      */       }
/*      */       else {
/*      */         
/*  478 */         y++;
/*      */       } 
/*  480 */       firstQuadX = true;
/*      */     } 
/*      */     
/*  483 */     if (hasNormals);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  488 */     this.vbo.unlock();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  541 */     IntBuffer idata = this.ibo[0].lock();
/*  542 */     idata.clear();
/*  543 */     if (idata.limit() < this.stepCount / 2 * (1 + this.stepCount / 2) * 4) {
/*  544 */       throw GameCrashedException.forFailure("Terrain index buffer 0 too small (" + idata.limit() + ", need " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */     }
/*      */     
/*  547 */     int columnCount = this.stepCount + 2;
/*  548 */     int lastIdx = 0;
/*  549 */     int numPrims = 0;
/*  550 */     int startRow = 0;
/*  551 */     int endRow = this.stepCount / 2;
/*  552 */     int midRow = startRow + (endRow - startRow) / 2 + 1; int i;
/*  553 */     for (i = startRow; i < endRow; i++) {
/*      */ 
/*      */       
/*  556 */       int _y0 = this.yLodStart + i * this.stepSize;
/*      */       
/*  558 */       int startColumn = 0;
/*  559 */       int endColumn = (isNearest || i < midRow) ? (this.stepCount / 2) : (this.stepCount / 4 + 1);
/*  560 */       int baseIdx = i * columnCount + 0;
/*  561 */       for (int x = 0; x <= endColumn; x++) {
/*      */ 
/*      */         
/*  564 */         int _x0 = this.xLodStart + x * this.stepSize;
/*      */         
/*  566 */         if (numPrims + 4 > idata.limit()) {
/*  567 */           throw GameCrashedException.forFailure("Terrain index buffer 0 too small in loop (" + idata.limit() + ", need " + (numPrims + 4) + ", expected limit " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */         }
/*      */         
/*  570 */         if (i != startRow && x == 0) {
/*      */           
/*  572 */           idata.put(lastIdx);
/*  573 */           idata.put(baseIdx);
/*  574 */           numPrims += 2;
/*      */         } 
/*      */         
/*  577 */         if (this.caveHolesAreTransparent && x > 0) {
/*      */ 
/*      */           
/*  580 */           int prevX = _x0 - this.stepSize;
/*  581 */           int prevY = _y0;
/*      */ 
/*      */           
/*  584 */           Tiles.Tile t = this.innerTerrainBuffer.getTileType(prevX >> 4, prevY >> 4);
/*      */           
/*  586 */           if (t == Tiles.Tile.TILE_HOLE || hasMineDoor(t, prevX >> 4, prevY >> 4)) {
/*      */             
/*  588 */             this.isCavesVisible = true;
/*      */ 
/*      */             
/*  591 */             idata.put(lastIdx);
/*      */ 
/*      */             
/*  594 */             idata.put(baseIdx);
/*      */             
/*  596 */             numPrims += 2;
/*      */           } 
/*      */         } 
/*      */         
/*  600 */         idata.put(baseIdx);
/*      */         
/*  602 */         lastIdx = baseIdx + columnCount;
/*  603 */         idata.put(lastIdx);
/*      */         
/*  605 */         baseIdx++;
/*  606 */         numPrims += 2;
/*      */       } 
/*      */     } 
/*      */     
/*  610 */     (this.primitive[0]).num = numPrims - 2;
/*      */     
/*  612 */     this.ibo[0].unlock();
/*      */ 
/*      */     
/*  615 */     idata = this.ibo[1].lock();
/*  616 */     idata.clear();
/*  617 */     if (idata.limit() < this.stepCount / 2 * (1 + this.stepCount / 2) * 4) {
/*  618 */       throw GameCrashedException.forFailure("Terrain index buffer 1 too small (" + idata.limit() + ", need " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */     }
/*  620 */     lastIdx = 0;
/*  621 */     numPrims = 0;
/*  622 */     startRow = 0;
/*  623 */     endRow = this.stepCount / 2;
/*  624 */     midRow = startRow + (endRow - startRow) / 2 + 1;
/*  625 */     for (i = startRow; i < endRow; i++) {
/*      */ 
/*      */       
/*  628 */       int _y0 = this.yLodStart + i * this.stepSize;
/*      */       
/*  630 */       int startColumn = (isNearest || i < midRow) ? (this.stepCount / 2) : (3 * this.stepCount / 4);
/*  631 */       int endColumn = this.stepCount;
/*      */       
/*  633 */       int baseIdx = i * columnCount + startColumn + 1;
/*  634 */       for (int x = startColumn; x <= endColumn; x++) {
/*      */ 
/*      */         
/*  637 */         int _x0 = this.xLodStart + x * this.stepSize;
/*      */         
/*  639 */         if (numPrims + 4 > idata.limit()) {
/*  640 */           throw GameCrashedException.forFailure("Terrain index buffer 1 too small in loop (" + idata.limit() + ", need " + (numPrims + 4) + ", expected limit " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */         }
/*      */         
/*  643 */         if (i != startRow && x == startColumn) {
/*      */           
/*  645 */           idata.put(lastIdx);
/*  646 */           idata.put(baseIdx);
/*  647 */           numPrims += 2;
/*      */         } 
/*      */         
/*  650 */         if (this.caveHolesAreTransparent && x > startColumn) {
/*      */ 
/*      */           
/*  653 */           int prevX = _x0 - this.stepSize;
/*  654 */           int prevY = _y0;
/*      */ 
/*      */           
/*  657 */           Tiles.Tile t = this.innerTerrainBuffer.getTileType(prevX >> 4, prevY >> 4);
/*      */           
/*  659 */           if (t == Tiles.Tile.TILE_HOLE || hasMineDoor(t, prevX >> 4, prevY >> 4)) {
/*      */             
/*  661 */             this.isCavesVisible = true;
/*      */ 
/*      */             
/*  664 */             idata.put(lastIdx);
/*      */ 
/*      */             
/*  667 */             idata.put(baseIdx);
/*      */             
/*  669 */             numPrims += 2;
/*      */           } 
/*      */         } 
/*      */         
/*  673 */         idata.put(baseIdx);
/*      */         
/*  675 */         lastIdx = baseIdx + columnCount;
/*  676 */         idata.put(lastIdx);
/*      */         
/*  678 */         baseIdx++;
/*  679 */         numPrims += 2;
/*      */       } 
/*      */     } 
/*      */     
/*  683 */     (this.primitive[1]).num = numPrims - 2;
/*      */     
/*  685 */     this.ibo[1].unlock();
/*      */ 
/*      */     
/*  688 */     idata = this.ibo[2].lock();
/*  689 */     idata.clear();
/*  690 */     if (idata.limit() < this.stepCount / 2 * (1 + this.stepCount / 2) * 4) {
/*  691 */       throw GameCrashedException.forFailure("Terrain index buffer 2 too small (" + idata.limit() + ", need " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */     }
/*  693 */     lastIdx = 0;
/*  694 */     numPrims = 0;
/*  695 */     startRow = this.stepCount - 1;
/*  696 */     endRow = this.stepCount / 2;
/*  697 */     midRow = startRow + (endRow - startRow) / 2;
/*  698 */     for (i = startRow; i >= endRow; i--) {
/*      */ 
/*      */       
/*  701 */       int _y0 = this.yLodStart + i * this.stepSize;
/*      */       
/*  703 */       int startColumn = 0;
/*  704 */       int endColumn = (isNearest || i >= midRow) ? (this.stepCount / 2) : (this.stepCount / 4 + 1);
/*      */       
/*  706 */       int baseIdx = (i + 1) * columnCount + 0;
/*  707 */       for (int x = 0; x <= endColumn; x++) {
/*      */ 
/*      */         
/*  710 */         int _x0 = this.xLodStart + x * this.stepSize;
/*      */         
/*  712 */         if (numPrims + 4 > idata.limit()) {
/*  713 */           throw GameCrashedException.forFailure("Terrain index buffer 2 too small in loop (" + idata.limit() + ", need " + (numPrims + 4) + ", expected limit " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */         }
/*      */         
/*  716 */         if (i != startRow && x == 0) {
/*      */           
/*  718 */           idata.put(lastIdx);
/*  719 */           idata.put(baseIdx);
/*  720 */           numPrims += 2;
/*      */         } 
/*      */         
/*  723 */         if (this.caveHolesAreTransparent && x > 0) {
/*      */ 
/*      */           
/*  726 */           int prevX = _x0 - this.stepSize;
/*  727 */           int prevY = _y0;
/*      */ 
/*      */           
/*  730 */           Tiles.Tile t = this.innerTerrainBuffer.getTileType(prevX >> 4, prevY >> 4);
/*      */           
/*  732 */           if (t == Tiles.Tile.TILE_HOLE || hasMineDoor(t, prevX >> 4, prevY >> 4)) {
/*      */             
/*  734 */             this.isCavesVisible = true;
/*      */ 
/*      */             
/*  737 */             idata.put(lastIdx);
/*      */ 
/*      */             
/*  740 */             idata.put(baseIdx);
/*      */             
/*  742 */             numPrims += 2;
/*      */           } 
/*      */         } 
/*      */         
/*  746 */         idata.put(baseIdx);
/*  747 */         lastIdx = baseIdx + columnCount;
/*  748 */         idata.put(lastIdx);
/*      */         
/*  750 */         baseIdx++;
/*  751 */         numPrims += 2;
/*      */       } 
/*      */     } 
/*  754 */     (this.primitive[2]).num = numPrims - 2;
/*      */     
/*  756 */     this.ibo[2].unlock();
/*      */ 
/*      */     
/*  759 */     idata = this.ibo[3].lock();
/*  760 */     idata.clear();
/*  761 */     if (idata.limit() < this.stepCount / 2 * (1 + this.stepCount / 2) * 4) {
/*  762 */       throw GameCrashedException.forFailure("Terrain index buffer 3 too small (" + idata.limit() + ", need " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */     }
/*  764 */     lastIdx = 0;
/*  765 */     numPrims = 0;
/*  766 */     startRow = this.stepCount - 1;
/*  767 */     endRow = this.stepCount / 2;
/*  768 */     midRow = startRow + (endRow - startRow) / 2;
/*  769 */     for (i = startRow; i >= endRow; i--) {
/*      */ 
/*      */       
/*  772 */       int _y0 = this.yLodStart + i * this.stepSize;
/*      */       
/*  774 */       int startColumn = (isNearest || i >= midRow) ? (this.stepCount / 2) : (3 * this.stepCount / 4);
/*  775 */       int endColumn = this.stepCount;
/*      */       
/*  777 */       int baseIdx = (i + 1) * columnCount + startColumn + 1;
/*  778 */       for (int x = startColumn; x <= endColumn; x++) {
/*      */ 
/*      */         
/*  781 */         int _x0 = this.xLodStart + x * this.stepSize;
/*      */         
/*  783 */         if (numPrims + 4 > idata.limit()) {
/*  784 */           throw GameCrashedException.forFailure("Terrain index buffer 3 too small in loop (" + idata.limit() + ", need " + (numPrims + 4) + ", expected limit " + (this.stepCount / 2 * (1 + this.stepCount / 2) * 4) + ")");
/*      */         }
/*      */         
/*  787 */         if (i != startRow && x == startColumn) {
/*      */           
/*  789 */           idata.put(lastIdx);
/*  790 */           idata.put(baseIdx);
/*  791 */           numPrims += 2;
/*      */         } 
/*      */         
/*  794 */         if (this.caveHolesAreTransparent && x > startColumn) {
/*      */ 
/*      */           
/*  797 */           int prevX = _x0 - this.stepSize;
/*  798 */           int prevY = _y0;
/*      */ 
/*      */           
/*  801 */           Tiles.Tile t = this.innerTerrainBuffer.getTileType(prevX >> 4, prevY >> 4);
/*      */           
/*  803 */           if (t == Tiles.Tile.TILE_HOLE || hasMineDoor(t, prevX >> 4, prevY >> 4)) {
/*      */             
/*  805 */             this.isCavesVisible = true;
/*      */ 
/*      */             
/*  808 */             idata.put(lastIdx);
/*      */ 
/*      */             
/*  811 */             idata.put(baseIdx);
/*      */             
/*  813 */             numPrims += 2;
/*      */           } 
/*      */         } 
/*      */         
/*  817 */         idata.put(baseIdx);
/*      */         
/*  819 */         lastIdx = baseIdx + columnCount;
/*  820 */         idata.put(lastIdx);
/*      */         
/*  822 */         baseIdx++;
/*  823 */         numPrims += 2;
/*      */       } 
/*      */     } 
/*      */     
/*  827 */     (this.primitive[3]).num = numPrims - 2;
/*      */     
/*  829 */     this.ibo[3].unlock();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean isVisible(Frustum frustum, int xStart, int yStart, int xEnd, int yEnd) {
/*  835 */     for (int i = 0; i < 8; i++) {
/*      */       
/*  837 */       if (this.volumes[i].isVisible(frustum))
/*  838 */         return true; 
/*      */     } 
/*  840 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isVisible(Frustum frustum, int xx, int yy) {
/*  845 */     if (xx == 0 && yy == 0)
/*      */     {
/*  847 */       if (this.volumes[0].isVisible(frustum) || this.volumes[1].isVisible(frustum))
/*  848 */         return true; 
/*      */     }
/*  850 */     if (xx == 1 && yy == 0)
/*      */     {
/*  852 */       if (this.volumes[2].isVisible(frustum) || this.volumes[3].isVisible(frustum))
/*  853 */         return true; 
/*      */     }
/*  855 */     if (xx == 0 && yy == 1)
/*      */     {
/*  857 */       if (this.volumes[4].isVisible(frustum) || this.volumes[5].isVisible(frustum))
/*  858 */         return true; 
/*      */     }
/*  860 */     if (xx == 1 && yy == 1)
/*      */     {
/*  862 */       if (this.volumes[6].isVisible(frustum) || this.volumes[7].isVisible(frustum))
/*  863 */         return true; 
/*      */     }
/*  865 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void buildVolumes() {
/*  870 */     int x0 = this.xLodStart;
/*  871 */     int x1 = this.xLodStart + this.lodSize / 2;
/*  872 */     int x2 = this.xLodStart + this.lodSize;
/*      */     
/*  874 */     int y0 = this.yLodStart;
/*  875 */     int y1 = this.yLodStart + this.lodSize / 2;
/*  876 */     int y2 = this.yLodStart + this.lodSize;
/*      */     
/*  878 */     float h0 = this.minHeight;
/*  879 */     float h1 = this.maxHeight;
/*      */     
/*  881 */     if (hasInnerLod()) {
/*      */       
/*  883 */       this.volumes[0].set((x0 / 4), h0, (y0 / 4), ((x1 + this.stepSize) - this.lodSize / 4.0F) / 4.0F, h1, (y1 / 4));
/*  884 */       this.volumes[1].set((x0 / 4), h0, (y0 / 4), (x1 / 4), h1, ((y1 + this.stepSize - this.lodSize / 4) / 4));
/*      */       
/*  886 */       this.volumes[2].set(((x1 + this.lodSize / 4) / 4), h0, (y0 / 4), (x2 / 4), h1, (y1 / 4));
/*  887 */       this.volumes[3].set((x1 / 4), h0, (y0 / 4), (x2 / 4), h1, ((y1 + this.stepSize - this.lodSize / 4) / 4));
/*      */ 
/*      */       
/*  890 */       this.volumes[4].set((x0 / 4), h0, (y1 / 4), ((x1 + this.stepSize - this.lodSize / 4) / 4), h1, (y2 / 4));
/*  891 */       this.volumes[5].set((x0 / 4), h0, ((y1 + this.lodSize / 4) / 4), (x1 / 4), h1, (y2 / 4));
/*      */       
/*  893 */       this.volumes[6].set((x1 / 4), h0, ((y1 + this.lodSize / 4) / 4), (x2 / 4), h1, (y2 / 4));
/*  894 */       this.volumes[7].set(((x1 + this.lodSize / 4) / 4), h0, (y1 / 4), (x2 / 4), h1, (y2 / 4));
/*      */     }
/*      */     else {
/*      */       
/*  898 */       this.volumes[0].set(x0 / 4.0F, h0, (y0 / 4), (x1 / 4), h1, (y1 / 4));
/*  899 */       this.volumes[1] = this.volumes[0];
/*      */       
/*  901 */       this.volumes[2].set(x1 / 4.0F, h0, y0 / 4.0F, x2 / 4.0F, h1, y1 / 4.0F);
/*  902 */       this.volumes[3] = this.volumes[2];
/*      */       
/*  904 */       this.volumes[4].set(x0 / 4.0F, h0, y1 / 4.0F, x1 / 4.0F, h1, y2 / 4.0F);
/*  905 */       this.volumes[5] = this.volumes[4];
/*      */       
/*  907 */       this.volumes[6].set(x1 / 4.0F, h0, y1 / 4.0F, x2 / 4.0F, h1, y2 / 4.0F);
/*  908 */       this.volumes[7] = this.volumes[6];
/*      */     } 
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
/*      */   public void render(Queue queue, Texture shadowMap) {
/*  928 */     this.shadowMap = shadowMap;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  935 */     if (this.volumes[0].isVisible(queue.getFrustum()) || this.volumes[1].isVisible(queue.getFrustum())) {
/*      */       
/*  937 */       Primitive prim = queue.reservePrimitive();
/*  938 */       prim.copyFrom(this.primitive[0]);
/*  939 */       renderBlock(queue, prim, 0);
/*      */     } 
/*      */     
/*  942 */     if (this.volumes[2].isVisible(queue.getFrustum()) || this.volumes[3].isVisible(queue.getFrustum())) {
/*      */       
/*  944 */       Primitive prim = queue.reservePrimitive();
/*  945 */       prim.copyFrom(this.primitive[1]);
/*  946 */       renderBlock(queue, prim, 1);
/*      */     } 
/*      */     
/*  949 */     if (this.volumes[4].isVisible(queue.getFrustum()) || this.volumes[5].isVisible(queue.getFrustum())) {
/*      */       
/*  951 */       Primitive prim = queue.reservePrimitive();
/*  952 */       prim.copyFrom(this.primitive[2]);
/*  953 */       renderBlock(queue, prim, 2);
/*      */     } 
/*      */     
/*  956 */     if (this.volumes[6].isVisible(queue.getFrustum()) || this.volumes[7].isVisible(queue.getFrustum())) {
/*      */       
/*  958 */       Primitive prim = queue.reservePrimitive();
/*  959 */       prim.copyFrom(this.primitive[3]);
/*  960 */       renderBlock(queue, prim, 3);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderBlock(Queue queue, Primitive primitive, int targetTexture) {
/*  967 */     primitive.texture[0] = this.terrainTextures[targetTexture].getTexture();
/*  968 */     primitive.texture[3] = this.terrainTextures[targetTexture].getNormalMap();
/*  969 */     primitive.lightManager = (LightManager)queue.getPrimaryLightManager();
/*      */     
/*  971 */     MaterialInstance usedMaterial = queue.isDeferred() ? this.materialDeferred : (queue.isReflection() ? this.materialReflection : (queue.isModern() ? this.materialModern : this.material));
/*  972 */     if (usedMaterial != null) {
/*      */       
/*  974 */       primitive.texture[1] = this.shadowMap;
/*  975 */       primitive.program = usedMaterial.getProgram();
/*  976 */       primitive.bindings = usedMaterial.getProgramBindings(primitive.program);
/*  977 */       primitive.materialInstance = usedMaterial;
/*      */     }
/*      */     else {
/*      */       
/*  981 */       primitive.texture[1] = null;
/*  982 */       primitive.program = null;
/*  983 */       primitive.bindings = null;
/*      */     } 
/*      */     
/*  986 */     if (primitive.lightManager != null)
/*      */     {
/*  988 */       primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*      */     }
/*  990 */     primitive.setColor(Color.WHITE);
/*  991 */     if (Options.useGLSL.disabled() || !GLHelper.useNormalMaps()) {
/*  992 */       primitive.specular = Color.BLACK;
/*      */     } else {
/*  994 */       primitive.specular = Color.WHITE;
/*  995 */     }  primitive.shininess = terrainShininess;
/*  996 */     queue.queue(primitive, null);
/*      */ 
/*      */     
/*  999 */     if (this.world.getServerConnection().isDev() && detailDebugLights[this.detail]) {
/* 1000 */       this.lightManager[targetTexture].renderDebug(queue);
/*      */     }
/*      */   }
/*      */   
/*      */   public void renderSoftShadows(Queue queue) {
/* 1005 */     if (this.shadowMaterial == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1013 */     int x0 = this.xLodStart;
/* 1014 */     int x1 = this.xLodStart + this.lodSize / 2;
/* 1015 */     int x2 = this.xLodStart + this.lodSize;
/*      */     
/* 1017 */     int y0 = this.yLodStart;
/* 1018 */     int y1 = this.yLodStart + this.lodSize / 2;
/* 1019 */     int y2 = this.yLodStart + this.lodSize;
/*      */     
/* 1021 */     if (isVisible(queue.getFrustum(), x0, y0, x1, y1)) {
/*      */       
/* 1023 */       Primitive prim = queue.reservePrimitive();
/* 1024 */       prim.copyFrom(this.primitive[0]);
/* 1025 */       renderSoftShadowBlock(queue, prim);
/*      */     } 
/* 1027 */     if (isVisible(queue.getFrustum(), x1, y0, x2, y1)) {
/*      */       
/* 1029 */       Primitive prim = queue.reservePrimitive();
/* 1030 */       prim.copyFrom(this.primitive[1]);
/* 1031 */       renderSoftShadowBlock(queue, prim);
/*      */     } 
/* 1033 */     if (isVisible(queue.getFrustum(), x0, y1, x1, y2)) {
/*      */       
/* 1035 */       Primitive prim = queue.reservePrimitive();
/* 1036 */       prim.copyFrom(this.primitive[2]);
/* 1037 */       renderSoftShadowBlock(queue, prim);
/*      */     } 
/* 1039 */     if (isVisible(queue.getFrustum(), x1, y1, x2, y2)) {
/*      */       
/* 1041 */       Primitive prim = queue.reservePrimitive();
/* 1042 */       prim.copyFrom(this.primitive[3]);
/* 1043 */       renderSoftShadowBlock(queue, prim);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderSoftShadowBlock(Queue queue, Primitive prim) {
/* 1050 */     prim.lightManager = null;
/* 1051 */     prim.program = this.shadowMaterial.getProgram();
/* 1052 */     prim.bindings = this.shadowMaterial.getProgramBindings(prim.program);
/*      */     
/* 1054 */     queue.queue(prim, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void execute(Object arg) {
/* 1060 */     tesselateTerrain();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onJobComplete(int token) {
/* 1067 */     if (token == this.jobToken) {
/* 1068 */       this.jobDone = true;
/*      */     } else {
/* 1070 */       throw GameCrashedException.forFailure("Unknown job in terrain lod callback");
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void scheduleTesselation() {
/* 1075 */     if (this.jobToken >= 0) {
/* 1076 */       throw GameCrashedException.forFailure("Tesselation still pending when rendered");
/*      */     }
/* 1078 */     this.jobDone = false;
/* 1079 */     this.jobToken = JobManager.getInstance().nextToken();
/* 1080 */     JobManager.getInstance().schedule(this.jobToken, this, null, this);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void finalizeTesselation() {
/* 1085 */     if (this.jobToken < 0) {
/*      */       return;
/*      */     }
/* 1088 */     while (!this.jobDone) {
/* 1089 */       JobManager.getInstance().yield();
/*      */     }
/* 1091 */     this.jobToken = -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void tesselateTerrain() {
/* 1096 */     float xPlayer = this.world.getPlayerPosX();
/* 1097 */     float yPlayer = this.world.getPlayerPosY();
/*      */ 
/*      */     
/* 1100 */     float floatLodX = xPlayer * 4.0F;
/* 1101 */     float floatLodY = yPlayer * 4.0F;
/*      */ 
/*      */ 
/*      */     
/* 1105 */     int invDist = this.stepSize * 2;
/*      */     
/* 1107 */     int invCoordX = (int)(floatLodX / invDist);
/* 1108 */     int invCoordY = (int)(floatLodY / invDist);
/* 1109 */     int xNewStart = invCoordX * invDist - this.lodSize / 2;
/* 1110 */     int yNewStart = invCoordY * invDist - this.lodSize / 2;
/*      */ 
/*      */     
/* 1113 */     if (xNewStart != this.xLodStart || yNewStart != this.yLodStart) {
/*      */       
/* 1115 */       this.xLodStart = xNewStart;
/* 1116 */       this.yLodStart = yNewStart;
/*      */       
/* 1118 */       this.dirty = true;
/*      */     } 
/*      */     
/* 1121 */     if (this.dirty) {
/*      */       
/* 1123 */       tesselate();
/* 1124 */       this.dirty = false;
/* 1125 */       buildVolumes();
/*      */     } 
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
/*      */   public void updateTerrainTextures(int textureSize, Frustum mainFrustum, Frustum reflectionFrustum) {
/* 1140 */     if (!Options.noTerrainRender.value())
/*      */     {
/* 1142 */       for (int i = 0; i < 4; i++) {
/*      */         
/* 1144 */         this.terrainTextures[i].setupTexture(textureSize);
/* 1145 */         this.terrainTextures[i].renderTexture(mainFrustum, reflectionFrustum);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void finalizeTerrainTextures(boolean force) {
/* 1156 */     for (int i = 0; i < 4; i++) {
/* 1157 */       this.terrainTextures[i].finalizeTexture(force);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void patchTerrainPrimitiveTextures(Queue queue) {
/* 1162 */     for (int i = 0; i < 4; i++) {
/* 1163 */       this.terrainTextures[i].patchTerrainPrimitiveTextures(queue);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void terrainUpdated(int xTile0, int yTile0, int xTile1, int yTile1, boolean heightsChanged, boolean rowsReceived) {
/* 1170 */     int xLod0 = xTile0 * 4 * 4;
/* 1171 */     int yLod0 = yTile0 * 4 * 4;
/* 1172 */     int xLod1 = xTile1 * 4 * 4;
/* 1173 */     int yLod1 = yTile1 * 4 * 4;
/*      */ 
/*      */     
/* 1176 */     if (xLod1 < this.xLodStart || xLod0 > this.xLodStart + this.lodSize || yLod1 < this.yLodStart || yLod0 > this.yLodStart + this.lodSize) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1182 */     this.dirty = true;
/* 1183 */     for (int i = 0; i < 4; i++) {
/* 1184 */       this.terrainTextures[i].setDirty(xTile0 - 1, yTile0 - 1, xTile1 + 1, yTile1 + 1);
/*      */     }
/*      */   }
/*      */   
/*      */   public void refresh() {
/* 1189 */     for (int i = 0; i < this.terrainTextures.length; i++) {
/* 1190 */       this.terrainTextures[i].refresh();
/*      */     }
/* 1192 */     this.dirty = true;
/*      */   }
/*      */ 
/*      */   
/* 1196 */   private static final float[][][][] displacementMaps = new float[(Tiles.Tile.getTiles()).length][][][];
/* 1197 */   private static final float[] generalTileDisplacement = new float[(Tiles.Tile.getTiles()).length];
/*      */   
/*      */   static {
/* 1200 */     Random random = new Random(73290813897123417L);
/* 1201 */     float[][][] normalDisplacementMap = generateDisplacementMap(random, 1.5F, 6);
/* 1202 */     float[][][] lesserDisplacementMap = generateDisplacementMap(random, 0.8F, 6);
/* 1203 */     float[][][] roadDisplacementMap = generateDisplacementMap(random, 1.0F, 8);
/* 1204 */     float[][][] cobbleDisplacementMap = generateDisplacementMap(random, 0.3F, 3);
/* 1205 */     float[][][] flatDisplacementMap = generateDisplacementMap(random, 0.2F, 6);
/* 1206 */     float[][][] noDisplacementMap = generateDisplacementMap(random, 0.0F, 0);
/*      */     
/* 1208 */     Tiles.Tile[] tiles = Tiles.Tile.getTiles();
/* 1209 */     for (int i = 0; i < tiles.length; i++) {
/*      */       
/* 1211 */       Tiles.Tile tile = tiles[i];
/* 1212 */       if (tile != null)
/*      */       {
/* 1214 */         if (tile == Tiles.Tile.TILE_COBBLESTONE || tile == Tiles.Tile.TILE_COBBLESTONE_ROUGH || tile == Tiles.Tile.TILE_COBBLESTONE_ROUND || tile == Tiles.Tile.TILE_GRAVEL) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1219 */           displacementMaps[i] = cobbleDisplacementMap;
/* 1220 */           generalTileDisplacement[i] = 0.3F;
/*      */         }
/* 1222 */         else if (tile == Tiles.Tile.TILE_DIRT_PACKED || tile == Tiles.Tile.TILE_FIELD || tile == Tiles.Tile.TILE_FIELD2) {
/*      */           
/* 1224 */           displacementMaps[i] = roadDisplacementMap;
/* 1225 */           generalTileDisplacement[i] = 0.8F;
/*      */         }
/* 1227 */         else if (tile == Tiles.Tile.TILE_ROCK || tile == Tiles.Tile.TILE_MINE_DOOR_STONE) {
/*      */ 
/*      */           
/* 1230 */           displacementMaps[i] = lesserDisplacementMap;
/* 1231 */           generalTileDisplacement[i] = 1.0F;
/*      */         }
/* 1233 */         else if (tile == Tiles.Tile.TILE_STONE_SLABS || tile == Tiles.Tile.TILE_SLATE_SLABS || tile == Tiles.Tile.TILE_MARBLE_SLABS || tile == Tiles.Tile.TILE_SANDSTONE_SLABS || tile == Tiles.Tile.TILE_TAR || tile == Tiles.Tile.TILE_PLANKS || tile == Tiles.Tile.TILE_PLANKS_TARRED || tile == Tiles.Tile.TILE_SLATE_BRICKS || tile == Tiles.Tile.TILE_MARBLE_BRICKS || tile == Tiles.Tile.TILE_SANDSTONE_BRICKS || tile == Tiles.Tile.TILE_POTTERY_BRICKS || tile == Tiles.Tile.TILE_LAWN || tile == Tiles.Tile.TILE_MYCELIUM_LAWN || tile == Tiles.Tile.TILE_LAWN || 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1247 */           Tiles.isVisibleMineDoor(tile)) {
/*      */           
/* 1249 */           displacementMaps[i] = flatDisplacementMap;
/* 1250 */           generalTileDisplacement[i] = 0.0F;
/*      */         }
/* 1252 */         else if (tile == Tiles.Tile.TILE_HOLE || tile.isVisibleCaveDoor()) {
/*      */           
/* 1254 */           displacementMaps[i] = noDisplacementMap;
/* 1255 */           generalTileDisplacement[i] = 0.0F;
/*      */         }
/*      */         else {
/*      */           
/* 1259 */           displacementMaps[i] = normalDisplacementMap;
/* 1260 */           generalTileDisplacement[i] = 1.1F;
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private static final float[][][] generateDisplacementMap(Random random, float height, int blur) {
/* 1267 */     float[][][] lDisplacementMaps = new float[16][][];
/* 1268 */     for (int m = 0; m < 16; m++) {
/*      */       
/* 1270 */       float[][] displacementMap = new float[16][16];
/* 1271 */       for (int x = 0; x < 16; x++) {
/*      */         
/* 1273 */         for (int y = 0; y < 16; y++)
/*      */         {
/* 1275 */           displacementMap[x][y] = (random.nextFloat() - 0.5F) * 2.0F * height;
/*      */         }
/*      */       } 
/*      */       
/* 1279 */       for (int i = 0; i < blur; i++) {
/*      */         
/* 1281 */         float[][] t = new float[16][16];
/* 1282 */         for (int j = 0; j < 16; j++) {
/*      */           
/* 1284 */           for (int y = 0; y < 16; y++) {
/*      */             
/* 1286 */             float h = displacementMap[j][y];
/* 1287 */             for (int xx = j - 1; xx <= j + 1; xx++) {
/*      */               
/* 1289 */               for (int yy = y - 1; yy <= y + 1; yy++)
/*      */               {
/* 1291 */                 h += displacementMap[xx & 0xF][yy & 0xF];
/*      */               }
/*      */             } 
/* 1294 */             t[j][y] = h / 10.0F;
/*      */           } 
/*      */         } 
/* 1297 */         displacementMap = t;
/*      */       } 
/* 1299 */       lDisplacementMaps[m] = displacementMap;
/*      */     } 
/* 1301 */     return lDisplacementMaps;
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
/*      */   public static final float getHeight2(World world, TerrainDataBuffer terrainBuffer, int lodX, int lodY, float[] norm) {
/* 1322 */     boolean usingDistant = terrainBuffer instanceof DistantTerrainDataBuffer;
/* 1323 */     int tileX = lodX >> 4;
/* 1324 */     int tileY = lodY >> 4;
/* 1325 */     float worldX = lodX / 4.0F;
/* 1326 */     float worldY = lodY / 4.0F;
/*      */     
/* 1328 */     int stepBits = terrainBuffer.getStepBits();
/*      */ 
/*      */ 
/*      */     
/* 1332 */     int mapX = lodX >> stepBits & 0xF;
/* 1333 */     int mapY = lodY >> stepBits & 0xF;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1338 */     if (norm != null) {
/*      */       
/* 1340 */       terrainBuffer.getNormal(worldX, worldY, norm);
/*      */       
/* 1342 */       float tmp = norm[1];
/* 1343 */       norm[1] = norm[2];
/* 1344 */       norm[2] = tmp;
/*      */     } 
/*      */ 
/*      */     
/* 1348 */     if (mapX == 0 && mapY == 0)
/*      */     {
/* 1350 */       return terrainBuffer.getHeight(tileX, tileY);
/*      */     }
/*      */ 
/*      */     
/* 1354 */     if (world.getCellRenderer().isHouseFloorAtSurfaceAt(tileX, tileY))
/*      */     {
/* 1356 */       return terrainBuffer.getHeight(tileX, tileY);
/*      */     }
/*      */ 
/*      */     
/* 1360 */     if (!usingDistant) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1366 */       int terrainStepSize = terrainBuffer.getStepSize();
/*      */       
/* 1368 */       if (mapY == 0 && terrainBuffer.getTileType(tileX, tileY - terrainStepSize) == Tiles.Tile.TILE_HOLE)
/*      */       {
/* 1370 */         return terrainBuffer.getInterpolatedHeight(worldX, worldY);
/*      */       }
/*      */       
/* 1373 */       if (mapX == 0 && terrainBuffer.getTileType(tileX - terrainStepSize, tileY) == Tiles.Tile.TILE_HOLE)
/*      */       {
/* 1375 */         return terrainBuffer.getInterpolatedHeight(worldX, worldY);
/*      */       }
/*      */     } 
/*      */     
/* 1379 */     return terrainBuffer.getInterpolatedHeight(worldX, worldY);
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
/*      */   public static final float getRealDisplacement(float height, float displacement) {
/* 1391 */     float depthMod = Math.max(0.0F, Math.min(1.0F, height * 2.0F));
/* 1392 */     return displacement * depthMod;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final float getDisplacement(World world, TerrainDataBuffer terrainBuffer, int lodX, int lodY) {
/* 1397 */     if (Options.terrainDetail.value() != Options.terrainDetail.high) {
/* 1398 */       return 0.0F;
/*      */     }
/* 1400 */     boolean usingDistant = terrainBuffer instanceof DistantTerrainDataBuffer;
/* 1401 */     int tileX = lodX >> 4;
/* 1402 */     int tileY = lodY >> 4;
/*      */     
/* 1404 */     int stepBits = terrainBuffer.getStepBits();
/*      */ 
/*      */ 
/*      */     
/* 1408 */     int mapX = lodX >> stepBits & 0xF;
/* 1409 */     int mapY = lodY >> stepBits & 0xF;
/*      */ 
/*      */ 
/*      */     
/* 1413 */     int mapIdX = lodX >> stepBits + 4 & 0x3;
/* 1414 */     int mapIdY = lodY >> stepBits + 4 & 0x3;
/* 1415 */     int mapId = mapIdY << 2 | mapIdX;
/*      */ 
/*      */     
/* 1418 */     byte type = usingDistant ? Tiles.Tile.TILE_GRASS.id : terrainBuffer.getRawType(tileX, tileY);
/*      */     
/* 1420 */     float[][][] displacementMap = displacementMaps[type & 0xFF];
/* 1421 */     float displacement = displacementMap[mapId][mapX][mapY];
/*      */     
/* 1423 */     if (mapX == 0) {
/*      */       
/* 1425 */       byte xType = usingDistant ? Tiles.Tile.TILE_GRASS.id : terrainBuffer.getRawType(tileX - 1, tileY);
/* 1426 */       float[][][] xDisplacementMap = displacementMaps[xType & 0xFF];
/*      */       
/* 1428 */       if (xDisplacementMap != displacementMap) {
/*      */         
/* 1430 */         float xDisplacement = xDisplacementMap[mapId][mapX][mapY];
/*      */         
/* 1432 */         if (Math.abs(xDisplacement) < Math.abs(displacement))
/*      */         {
/* 1434 */           displacement = xDisplacement;
/*      */         }
/*      */       } 
/*      */     } 
/* 1438 */     if (mapY == 0) {
/*      */       
/* 1440 */       byte yType = usingDistant ? Tiles.Tile.TILE_GRASS.id : terrainBuffer.getRawType(tileX, tileY - 1);
/* 1441 */       float[][][] yDisplacementMap = displacementMaps[yType & 0xFF];
/*      */       
/* 1443 */       if (yDisplacementMap != displacementMap) {
/*      */         
/* 1445 */         float yDisplacement = yDisplacementMap[mapId][mapX][mapY];
/*      */         
/* 1447 */         if (Math.abs(yDisplacement) < Math.abs(displacement))
/*      */         {
/* 1449 */           displacement = yDisplacement;
/*      */         }
/*      */       } 
/*      */     } 
/* 1453 */     return displacement / 2.0F;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean hasMineDoor(Tiles.Tile t, int xTile, int yTile) {
/* 1499 */     if (t.isVisibleCaveDoor()) {
/*      */       
/* 1501 */       MineDoorData mdd = MineDoorData.getDoor(xTile, yTile);
/* 1502 */       return (mdd != null);
/*      */     } 
/* 1504 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getDetail() {
/* 1509 */     return this.detail;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean hasInnerLod() {
/* 1514 */     return (this.innerLod != null);
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getSize() {
/* 1519 */     return this.lodSize;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getLodStartX() {
/* 1524 */     return this.xLodStart;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getLodStartY() {
/* 1529 */     return this.yLodStart;
/*      */   }
/*      */ 
/*      */   
/*      */   public final World getWorld() {
/* 1534 */     return this.world;
/*      */   }
/*      */ 
/*      */   
/*      */   public TerrainDataBuffer getInnerTerrainBuffer() {
/* 1539 */     return this.innerTerrainBuffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void toggleDebugLights(int detail) {
/* 1544 */     if (detail > 0 && detail < detailDebugLights.length) {
/* 1545 */       detailDebugLights[detail] = !detailDebugLights[detail];
/*      */     }
/*      */   }
/*      */   
/*      */   public static void setShininess(float shininess) {
/* 1550 */     terrainShininess = shininess;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\TerrainLod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */