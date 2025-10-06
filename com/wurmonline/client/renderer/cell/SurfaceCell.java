/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Arrays;
/*     */ import java.util.LinkedHashMap;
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
/*     */ public final class SurfaceCell
/*     */   extends Cell
/*     */ {
/*     */   private boolean treeVertexDirty;
/*     */   private boolean treeDataDirty;
/*  40 */   private final Volume treeVolume = new Volume();
/*     */   
/*     */   private boolean treeVolumeDirty;
/*  43 */   private final Map<Long, TreePosition> trees = new LinkedHashMap<>();
/*     */   
/*  45 */   private TreePosition[] treesSorted = new TreePosition[0];
/*     */   
/*     */   private boolean treesSortedDirty = false;
/*     */   
/*     */   private boolean distanceChanged = false;
/*     */   
/*  51 */   private RenderVector lastBillboardViewDir = new RenderVector(0.0F, 0.0F, 0.0F);
/*  52 */   private RenderVector newBillboardViewDir = new RenderVector(0.0F, 0.0F, 0.0F);
/*     */   
/*  54 */   private VertexBuffer vbo = null;
/*     */   
/*     */   private boolean initialized = false;
/*  57 */   private int requiredVertex = 0;
/*  58 */   private int allocatedVertex = 0;
/*  59 */   private int usedTreeVertex = 0;
/*  60 */   private int usedBushVertex = 0;
/*     */   
/*     */   private final RenderState billboardState;
/*     */   
/*     */   private boolean usePrettyTrees;
/*     */   
/*     */   private static MaterialInstance materialTreeDeferred;
/*     */   
/*     */   private static MaterialInstance material;
/*     */   
/*     */   private static MaterialInstance materialReflection;
/*     */ 
/*     */   
/*     */   static {
/*  74 */     if (GLHelper.useDeferredShading()) {
/*     */       
/*  76 */       materialTreeDeferred = Material.load("material.gbuffer.static").instance();
/*  77 */       materialReflection = Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   SurfaceCell(World aworld) {
/*  83 */     super(aworld, 0);
/*     */     
/*  85 */     this.billboardState = new RenderState();
/*     */     
/*  87 */     this.billboardState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/*  88 */     this.billboardState.alphaval = 0.7F;
/*  89 */     this.billboardState.depthwrite = true;
/*  90 */     this.billboardState.depthtest = Primitive.TestFunc.LESSEQUAL;
/*  91 */     if (GLHelper.useDeferredShading()) {
/*  92 */       this.billboardState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     } else {
/*  94 */       this.billboardState.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  99 */     this.usePrettyTrees = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void prepareTreeBuffers() {
/* 108 */     int treeCount = this.trees.values().size();
/* 109 */     if (treeCount == 0 || this.usePrettyTrees) {
/*     */       
/* 111 */       clearBuffers();
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 116 */     this.requiredVertex = treeCount * 6 * 6;
/*     */     
/* 118 */     if (this.initialized)
/*     */     {
/* 120 */       if (this.requiredVertex > this.allocatedVertex || 2 * this.requiredVertex < this.allocatedVertex)
/*     */       {
/*     */         
/* 123 */         clearBuffers();
/*     */       }
/*     */     }
/*     */     
/* 127 */     if (!this.initialized) {
/*     */       
/* 129 */       this.vbo = VertexBuffer.create(VertexBuffer.Usage.VEGETATION, this.requiredVertex, true, false, true, true, false, 2, 0, false, true);
/*     */       
/* 131 */       this.allocatedVertex = this.requiredVertex;
/* 132 */       this.usedTreeVertex = 0;
/* 133 */       this.usedBushVertex = 0;
/* 134 */       this.usedBushVertex = 0;
/* 135 */       this.initialized = true;
/* 136 */       this.treeVertexDirty = true;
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
/*     */   private void rebuildTreeArray(boolean force) {
/* 153 */     int x0 = this.xPos * 16;
/* 154 */     int y0 = this.yPos * 16;
/* 155 */     NearTerrainDataBuffer nearTerrainBuffer = this.world.getNearTerrainBuffer();
/*     */     
/* 157 */     this.treeVolume.setEmpty();
/* 158 */     for (int x = x0, i = 0; i < 16; x++, i++) {
/*     */       
/* 160 */       for (int y = y0, j = 0; j < 16; y++, j++) {
/*     */         
/* 162 */         Long key = Long.valueOf(x << 32L | y);
/* 163 */         TreePosition tree = this.trees.get(key);
/* 164 */         Tiles.Tile type = nearTerrainBuffer.getTileType(x, y);
/* 165 */         if (type.isTree() || type.isBush()) {
/*     */           
/* 167 */           if (tree == null) {
/*     */             
/* 169 */             tree = new TreePosition(this.world, this);
/* 170 */             this.trees.put(key, tree);
/* 171 */             this.treeVertexDirty = true;
/*     */           } 
/* 173 */           this.random.setSeed(nearTerrainBuffer.getRandomSeed(x, y));
/* 174 */           if (tree.init(this.random, x, y, force))
/*     */           {
/* 176 */             this.treeVertexDirty = true;
/*     */           
/*     */           }
/*     */         
/*     */         }
/* 181 */         else if (tree != null) {
/*     */ 
/*     */           
/* 184 */           this.world.getCollisionManager().removeTree(tree);
/* 185 */           this.trees.remove(key);
/* 186 */           this.treeVertexDirty = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 192 */     int treeCount = this.trees.values().size();
/* 193 */     this.treesSorted = new TreePosition[treeCount];
/* 194 */     this.trees.values().toArray((Object[])this.treesSorted);
/* 195 */     this.treeDataDirty = false;
/* 196 */     this.treeVolumeDirty = true;
/*     */     
/* 198 */     prepareTreeBuffers();
/*     */   }
/*     */ 
/*     */   
/*     */   private void rebuildTreeVolume() {
/* 203 */     this.treeVolume.setEmpty();
/* 204 */     for (TreePosition tree : this.trees.values())
/*     */     {
/* 206 */       this.treeVolume.growToFit(tree.getVolume());
/*     */     }
/* 208 */     this.volume.growToFit(this.treeVolume);
/*     */     
/* 210 */     this.treeVolumeDirty = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void prepareUglyTrees() {
/* 216 */     FloatBuffer vbuffer = (this.vbo != null) ? this.vbo.lock() : null;
/* 217 */     if (vbuffer != null) {
/*     */       
/* 219 */       this.usedTreeVertex = 0;
/*     */       
/* 221 */       if (!this.isClose) {
/*     */         
/* 223 */         for (TreePosition tree : this.treesSorted)
/*     */         {
/* 225 */           Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(tree.getTileX(), tree.getTileY());
/* 226 */           if (tileType.isTree())
/*     */           {
/* 228 */             this.usedTreeVertex += tree.prepareBillboard(vbuffer);
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 234 */         for (TreePosition tree : this.treesSorted) {
/*     */           
/* 236 */           Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(tree.getTileX(), tree.getTileY());
/* 237 */           if (tileType.isTree())
/*     */           {
/* 239 */             this.usedTreeVertex += tree.prepareBillboardCross(vbuffer);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 244 */       this.usedBushVertex = 0;
/*     */       
/* 246 */       if (!this.isClose) {
/*     */         
/* 248 */         for (TreePosition tree : this.treesSorted)
/*     */         {
/* 250 */           Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(tree.getTileX(), tree.getTileY());
/* 251 */           if (tileType.isBush())
/*     */           {
/* 253 */             this.usedBushVertex += tree.prepareBillboard(vbuffer);
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 259 */         for (TreePosition tree : this.treesSorted) {
/*     */           
/* 261 */           Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(tree.getTileX(), tree.getTileY());
/* 262 */           if (tileType.isBush())
/*     */           {
/* 264 */             this.usedBushVertex += tree.prepareBillboardCross(vbuffer);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 269 */     if (this.vbo != null) {
/* 270 */       this.vbo.unlock();
/*     */     }
/* 272 */     this.treeVertexDirty = false;
/* 273 */     this.distanceChanged = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean updateTrees() {
/* 279 */     if (!shouldRenderTrees())
/*     */     {
/* 281 */       return false;
/*     */     }
/*     */     
/* 284 */     boolean changed = false;
/* 285 */     boolean shouldUsePrettyTrees = (this.isClose && Options.prettyTrees.value());
/*     */     
/* 287 */     if (this.treeDataDirty) {
/*     */       
/* 289 */       rebuildTreeArray(false);
/* 290 */       changed = true;
/*     */     } 
/*     */     
/* 293 */     if (this.treeVolumeDirty) {
/*     */       
/* 295 */       rebuildTreeVolume();
/* 296 */       changed = true;
/*     */     } 
/*     */     
/* 299 */     if (changed || this.usePrettyTrees != shouldUsePrettyTrees) {
/*     */       
/* 301 */       this.usePrettyTrees = shouldUsePrettyTrees;
/* 302 */       prepareTreeBuffers();
/*     */     } 
/*     */     
/* 305 */     if (this.distanceChanged) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 311 */       if (!this.isClose) {
/*     */         
/* 313 */         float viewDirX = this.world.getPlayerPosX() - getXCenter();
/* 314 */         float viewDirY = this.world.getPlayerPosY() - getYCenter();
/* 315 */         this.newBillboardViewDir.set(viewDirX, viewDirY, 0.0F);
/* 316 */         this.newBillboardViewDir.normalize();
/* 317 */         float cosphi = RenderVector.dotProduct(this.newBillboardViewDir, this.lastBillboardViewDir);
/* 318 */         if (Math.abs(cosphi) < 0.9975D) {
/*     */           
/* 320 */           this.lastBillboardViewDir.set(this.newBillboardViewDir);
/* 321 */           this.treeVertexDirty = true;
/*     */         } 
/*     */       } 
/* 324 */       this.distanceChanged = false;
/*     */     } 
/*     */     
/* 327 */     if (this.treeVertexDirty && !this.usePrettyTrees) {
/* 328 */       prepareUglyTrees();
/*     */     }
/* 330 */     return changed;
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBillboardTrees(Queue queue, Frustum frustum) {
/* 335 */     if (!this.initialized) {
/*     */       return;
/*     */     }
/*     */     
/* 339 */     if (this.usedTreeVertex == 0 && this.usedBushVertex == 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 344 */     if (this.usedTreeVertex > 0) {
/*     */       
/* 346 */       Primitive prim = queue.reservePrimitive();
/*     */       
/* 348 */       prim.type = Primitive.Type.TRIANGLES;
/* 349 */       prim.vertex = this.vbo;
/* 350 */       prim.index = null;
/* 351 */       prim.offset = 0;
/* 352 */       prim.num = this.usedTreeVertex / 3;
/* 353 */       prim.texture[0] = (Texture)TreePosition.treeTexture;
/* 354 */       prim.texture[1] = null;
/* 355 */       prim.texenv[0] = Primitive.TexEnv.MODULATE;
/* 356 */       prim.texturematrix = null;
/* 357 */       prim.setColor(null);
/* 358 */       if (queue.isDeferred() && materialTreeDeferred != null) {
/*     */         
/* 360 */         prim.materialInstance = materialTreeDeferred;
/* 361 */         prim.program = materialTreeDeferred.getProgram();
/* 362 */         prim.bindings = materialTreeDeferred.getProgramBindings();
/*     */       }
/* 364 */       else if (queue.isReflection()) {
/*     */         
/* 366 */         prim.materialInstance = materialReflection;
/* 367 */         prim.program = materialReflection.getProgram();
/* 368 */         prim.bindings = materialReflection.getProgramBindings();
/*     */       } 
/* 370 */       prim.lightManager = null;
/* 371 */       prim.copyStateFrom(this.billboardState);
/*     */       
/* 373 */       queue.queue(prim, null);
/*     */     } 
/*     */     
/* 376 */     if (this.usedBushVertex > 0) {
/*     */       
/* 378 */       Primitive prim = queue.reservePrimitive();
/*     */       
/* 380 */       prim.type = Primitive.Type.TRIANGLES;
/* 381 */       prim.vertex = this.vbo;
/* 382 */       prim.index = null;
/* 383 */       prim.offset = this.usedTreeVertex;
/* 384 */       prim.num = this.usedBushVertex / 3;
/* 385 */       prim.texture[0] = (Texture)TreePosition.bushTexture;
/* 386 */       prim.texture[1] = null;
/* 387 */       prim.texenv[0] = Primitive.TexEnv.MODULATE;
/* 388 */       prim.texturematrix = null;
/* 389 */       prim.setColor(null);
/* 390 */       if (queue.isDeferred() && materialTreeDeferred != null) {
/*     */         
/* 392 */         prim.materialInstance = materialTreeDeferred;
/* 393 */         prim.program = materialTreeDeferred.getProgram();
/* 394 */         prim.bindings = materialTreeDeferred.getProgramBindings(prim.program);
/*     */       }
/* 396 */       else if (queue.isReflection()) {
/*     */         
/* 398 */         prim.materialInstance = materialReflection;
/* 399 */         prim.program = materialReflection.getProgram();
/* 400 */         prim.bindings = materialReflection.getProgramBindings();
/*     */       } 
/* 402 */       prim.copyStateFrom(this.billboardState);
/*     */       
/* 404 */       queue.queue(prim, null);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean shouldTreesSway() {
/* 411 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderModelTrees(Queue queue, Frustum frustum, boolean playerMoved) {
/* 416 */     if (playerMoved) {
/* 417 */       this.treesSortedDirty = true;
/*     */     }
/*     */     
/* 420 */     for (TreePosition tree : this.treesSorted) {
/*     */       
/* 422 */       if (tree.getVolume().isVisible(frustum))
/*     */       {
/* 424 */         tree.renderPretty(queue, null, ModelRenderMode.RENDER_NORMAL, TriangleMesh.LODLevel.NONE);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderTrees(Queue queue, Frustum frustum, boolean playerMoved) {
/* 431 */     if (!shouldRenderTrees()) {
/*     */       return;
/*     */     }
/* 434 */     if (!this.volume.isVisible(queue.getFrustum())) {
/*     */       return;
/*     */     }
/* 437 */     if (isOccluded(frustum)) {
/*     */       return;
/*     */     }
/* 440 */     if (this.usePrettyTrees) {
/*     */       
/* 442 */       renderModelTrees(queue, queue.getFrustum(), playerMoved);
/*     */     }
/*     */     else {
/*     */       
/* 446 */       renderBillboardTrees(queue, queue.getFrustum());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setDistance(int newDistance, boolean newClose) {
/* 454 */     if (this.isClose != newClose) {
/*     */       
/* 456 */       this.treeVertexDirty = true;
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 461 */     else if (!this.isClose) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 467 */       this.distanceChanged = true;
/*     */     } 
/*     */     
/* 470 */     super.setDistance(newDistance, newClose);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setDirty(boolean heightsChanged) {
/* 476 */     super.setDirty(heightsChanged);
/* 477 */     this.treeVertexDirty = true;
/* 478 */     this.treeDataDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void treeVolumeChanged() {
/* 483 */     this.treeVolumeDirty = true;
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
/*     */   void renderSoftShadows(Queue queue, boolean renderStatic, boolean renderDynamic) {
/* 497 */     super.renderSoftShadows(queue, renderStatic, renderDynamic);
/*     */ 
/*     */     
/* 500 */     if (renderStatic)
/*     */     {
/*     */       
/* 503 */       if (shouldRenderTrees() && Options.shadowLevel.value() >= 4)
/*     */       {
/* 505 */         if (this.usePrettyTrees)
/*     */         {
/* 507 */           for (TreePosition tree : this.trees.values()) {
/*     */             
/* 509 */             if (tree.getVolume().isVisible(queue.getFrustum())) {
/* 510 */               tree.renderPretty(queue, null, ModelRenderMode.RENDER_SHADOW, TriangleMesh.LODLevel.NONE);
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
/*     */   
/*     */   void clear() {
/* 527 */     super.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 541 */     for (TreePosition p : this.treesSorted)
/*     */     {
/* 543 */       this.world.getCollisionManager().removeTree(p);
/*     */     }
/* 545 */     this.trees.clear();
/* 546 */     this.treesSorted = new TreePosition[0];
/* 547 */     this.lastBillboardViewDir = new RenderVector(0.0F, 0.0F, 0.0F);
/*     */     
/* 549 */     clearBuffers();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void clearBuffers() {
/* 557 */     this.initialized = false;
/* 558 */     this.allocatedVertex = 0;
/* 559 */     this.usedTreeVertex = 0;
/* 560 */     this.usedBushVertex = 0;
/* 561 */     this.usedBushVertex = 0;
/*     */     
/* 563 */     if (this.vbo != null) {
/*     */       
/* 565 */       this.vbo.delete();
/* 566 */       this.vbo = null;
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
/*     */   void updateVolume() {
/* 580 */     super.updateVolume();
/* 581 */     this.volume.growToFit(this.treeVolume);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void refresh() {
/* 587 */     super.refresh();
/* 588 */     rebuildTreeArray(true);
/* 589 */     updateTrees();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 595 */     super.tick();
/*     */     
/* 597 */     if (this.treesSortedDirty) {
/*     */       
/* 599 */       this.treesSortedDirty = false;
/* 600 */       Arrays.sort((Object[])this.treesSorted);
/*     */     } 
/*     */     
/* 603 */     if (shouldTreesSway() && this.usePrettyTrees) {
/* 604 */       tickTrees();
/*     */     }
/*     */   }
/*     */   
/*     */   private final void tickTrees() {
/* 609 */     for (TreePosition tree : this.treesSorted)
/* 610 */       tree.tick(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\SurfaceCell.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */