/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.collision.simple.Collideable;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.job.JobCompletionCallback;
/*      */ import com.wurmonline.client.job.JobManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.HitNamesData;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Query;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.mesh.Mesh;
/*      */ import com.wurmonline.client.renderer.mesh.MeshBaker;
/*      */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.renderer.structures.BridgeData;
/*      */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*      */ import com.wurmonline.client.renderer.structures.FloorData;
/*      */ import com.wurmonline.client.renderer.structures.HouseData;
/*      */ import com.wurmonline.client.renderer.structures.StructureData;
/*      */ import com.wurmonline.client.renderer.structures.WallData;
/*      */ import com.wurmonline.client.renderer.terrain.weather.SkyOcclusion;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Random;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class Cell
/*      */   implements JobCompletionCallback
/*      */ {
/*   66 */   private static final Logger logger = Logger.getLogger(Cell.class.getName());
/*      */   
/*   68 */   protected static final float CELL_RADIUS = (float)Math.sqrt(8192.0D) / 2.0F;
/*      */   
/*      */   protected static final int TILES_PER_CELL = 16;
/*      */   
/*      */   protected static final int MAX_SHADOW_DISTANCE = 3;
/*      */   
/*      */   private static final int PICK_STATIC_RENDERABLE = 0;
/*      */   private static final int PICK_MOBILE_RENDERABLE = 1;
/*      */   private static final int PICK_STATIC_STRUCTURE = 2;
/*      */   private static final int PICK_MOBILE_STRUCTURE = 3;
/*      */   private static final int PICK_ANIMATED_STATIC_RENDERABLE = 4;
/*   79 */   protected List<CellRenderable> mobileRenderables = new ArrayList<>();
/*   80 */   protected List<CellRenderable> staticRenderables = new ArrayList<>();
/*   81 */   protected List<CellRenderable> staticAnimatedRenderables = new ArrayList<>();
/*   82 */   protected List<StructureData> staticStructures = new ArrayList<>();
/*   83 */   protected List<StructureData> staticUnmergedStructures = new ArrayList<>();
/*   84 */   protected List<StructureData> mobileStructures = new ArrayList<>();
/*      */   
/*   86 */   protected List<CellRenderable> renderablesToAdd = new ArrayList<>();
/*   87 */   protected List<CellRenderable> renderablesToRemove = new ArrayList<>();
/*      */   
/*   89 */   protected List<StructureData> structuresToAdd = new ArrayList<>();
/*   90 */   protected List<StructureData> structuresToRemove = new ArrayList<>();
/*      */   
/*      */   private boolean rebuildStaticStructures = false;
/*   93 */   private int rebuildStructuresWaitForModels = 30;
/*   94 */   private List<Mesh> staticStructureMeshes = new ArrayList<>();
/*   95 */   private List<Mesh> staticSwapStructureMeshes = new ArrayList<>();
/*      */   
/*      */   private boolean structureTerrainDirty = false;
/*      */   
/*      */   public boolean setCellRenderablesTouchDirty = false;
/*      */   
/*      */   protected int xPos;
/*      */   
/*      */   protected int yPos;
/*      */   protected final World world;
/*  105 */   protected final Volume volume = new Volume();
/*  106 */   private final Volume structureVolume = new Volume();
/*      */   
/*      */   protected boolean isClose;
/*      */   protected int distance;
/*  110 */   protected int updateDelay = 0;
/*      */   
/*      */   public boolean debugLightManager = false;
/*      */   
/*      */   public boolean debugStructureLightManager = false;
/*      */   
/*  116 */   protected final Random random = new Random();
/*      */   
/*  118 */   private Map<Integer, Effect> effect = new HashMap<>();
/*      */   
/*      */   private int layer;
/*      */   
/*  122 */   private Query query = new Query();
/*      */   
/*      */   private boolean occluded = false;
/*  125 */   private RenderState skyOcclusionState = new RenderState(); MeshBaker baker;
/*      */   int bakerJob;
/*      */   
/*      */   Cell(World world, int layer) {
/*  129 */     this(world, layer, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getLayer() {
/*  140 */     return this.layer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getXCenter() {
/*  150 */     return (this.xPos + 0.5F) * 64.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getYCenter() {
/*  160 */     return (this.yPos + 0.5F) * 64.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getXPos() {
/*  168 */     return this.xPos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getYPos() {
/*  176 */     return this.yPos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addRenderable(CellRenderable renderable) {
/*  186 */     renderable.setCell(this);
/*  187 */     this.renderablesToAdd.add(renderable);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean addAllLoadedRenderables() {
/*  198 */     boolean updatedRenderables = false;
/*  199 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*      */       
/*  201 */       if (this.renderablesToAdd.size() > 0)
/*  202 */         logger.finer("Waiting for " + this.renderablesToAdd.size() + " renderables..."); 
/*  203 */       if (this.structuresToAdd.size() > 0)
/*  204 */         logger.finer("Waiting for " + this.structuresToAdd.size() + " structures..."); 
/*      */     } 
/*  206 */     for (CellRenderable renderable : this.renderablesToRemove) {
/*      */       
/*  208 */       this.staticAnimatedRenderables.remove(renderable);
/*  209 */       this.staticRenderables.remove(renderable);
/*  210 */       this.mobileRenderables.remove(renderable);
/*      */     } 
/*  212 */     this.renderablesToRemove.clear();
/*      */     
/*  214 */     if (!this.renderablesToAdd.isEmpty())
/*      */     {
/*  216 */       for (Iterator<CellRenderable> it = this.renderablesToAdd.iterator(); it.hasNext(); ) {
/*      */         
/*  218 */         CellRenderable renderable = it.next();
/*  219 */         if (renderable.isLoaded()) {
/*      */           
/*  221 */           if (renderable.isStatic()) {
/*      */             
/*  223 */             if (renderable.getModelWrapper().hasAnimation()) {
/*  224 */               this.staticAnimatedRenderables.add(renderable);
/*      */             } else {
/*  226 */               this.staticRenderables.add(renderable);
/*      */             } 
/*      */           } else {
/*      */             
/*  230 */             this.mobileRenderables.add(renderable);
/*      */           } 
/*  232 */           updatedRenderables = true;
/*  233 */           it.remove();
/*      */         } 
/*      */       } 
/*      */     }
/*  237 */     boolean updatedStructures = false;
/*  238 */     if (!this.structuresToAdd.isEmpty())
/*      */     {
/*  240 */       for (Iterator<StructureData> it = this.structuresToAdd.iterator(); it.hasNext(); ) {
/*      */         
/*  242 */         StructureData structure = it.next();
/*  243 */         if (structure.isLoaded()) {
/*      */           
/*  245 */           updatedStructures = true;
/*  246 */           if (structure.isStatic()) {
/*      */             
/*  248 */             this.staticStructures.add(structure);
/*  249 */             markBakedStructuresDirty();
/*      */           }
/*      */           else {
/*      */             
/*  253 */             this.mobileStructures.add(structure);
/*      */           } 
/*  255 */           it.remove();
/*      */         } 
/*      */       } 
/*      */     }
/*  259 */     if (!this.structuresToRemove.isEmpty())
/*      */     {
/*  261 */       for (Iterator<StructureData> it = this.structuresToRemove.iterator(); it.hasNext(); ) {
/*      */         
/*  263 */         StructureData structure = it.next();
/*  264 */         if (structure.isLoaded()) {
/*      */           
/*  266 */           updatedStructures = true;
/*  267 */           markBakedStructuresDirty();
/*  268 */           this.staticStructures.remove(structure);
/*  269 */           this.mobileStructures.remove(structure);
/*  270 */           it.remove();
/*      */         } 
/*      */       } 
/*      */     }
/*  274 */     if (updatedStructures) {
/*      */       
/*  276 */       for (CreatureCellRenderable renderable : this.world.getClient().getConnectionListener().getCreatures().values())
/*  277 */         renderable.setCalcHPos(); 
/*  278 */       for (CreatureCellRenderable renderable : this.world.getClient().getConnectionListener().getCreatures().values()) {
/*  279 */         renderable.setCalcHPos();
/*      */       }
/*  281 */       SkyOcclusion occlusion = SkyOcclusion.getInstance();
/*  282 */       if (occlusion != null)
/*  283 */         occlusion.setDirty(true); 
/*      */     } 
/*  285 */     if (updatedRenderables || updatedStructures)
/*  286 */       this.setCellRenderablesTouchDirty = true; 
/*  287 */     return (updatedRenderables || updatedStructures);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void removeRenderable(CellRenderable renderable) {
/*  297 */     this.renderablesToAdd.remove(renderable);
/*  298 */     this.renderablesToRemove.add(renderable);
/*  299 */     renderable.setCell(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void recalcStructuresFromTerrain() {
/*  307 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*      */       
/*  309 */       logger.finer("staticStructures.size: " + this.staticStructures.size());
/*  310 */       logger.finer("mobileStructures.size: " + this.mobileStructures.size());
/*  311 */       logger.finer("structuresToAdd.size: " + this.structuresToAdd.size());
/*      */     } 
/*  313 */     this.structureVolume.setEmpty();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  318 */     int staticStructuresCount = this.staticStructures.size();
/*  319 */     for (int i = 0; i < staticStructuresCount; i++) {
/*      */       
/*  321 */       StructureData structure = this.staticStructures.get(i);
/*  322 */       structure.touch();
/*  323 */       this.structureVolume.growToFit(structure.getVolume());
/*      */     } 
/*  325 */     int mobileStructuresCount = this.mobileStructures.size();
/*  326 */     for (int j = 0; j < mobileStructuresCount; j++) {
/*      */       
/*  328 */       StructureData structure = this.mobileStructures.get(j);
/*  329 */       structure.touch();
/*  330 */       this.structureVolume.growToFit(structure.getVolume());
/*      */     } 
/*  332 */     int structuresToAddCount = this.structuresToAdd.size();
/*  333 */     for (int k = 0; k < structuresToAddCount; k++) {
/*      */       
/*  335 */       StructureData structure = this.structuresToAdd.get(k);
/*  336 */       structure.touch();
/*  337 */       this.structureVolume.growToFit(structure.getVolume());
/*      */     } 
/*      */     
/*  340 */     this.structureTerrainDirty = false;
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
/*      */   final boolean isAt(int xTest, int yTest) {
/*  352 */     return (this.xPos == xTest && this.yPos == yTest);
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
/*      */   void reassignTo(int newX, int newY, LimboCell limbo) {
/*  365 */     this.xPos = newX;
/*  366 */     this.yPos = newY;
/*      */     
/*  368 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*      */       
/*  370 */       logger.finer("staticRenderables.size: " + this.staticRenderables.size());
/*  371 */       logger.finer("staticAnimatedRenderables.size: " + this.staticAnimatedRenderables.size());
/*  372 */       logger.finer("mobileRenderables.size: " + this.mobileRenderables.size());
/*  373 */       logger.finer("renderablesToAdd.size: " + this.renderablesToAdd.size());
/*  374 */       logger.finer("staticStructures.size: " + this.staticStructures.size());
/*  375 */       logger.finer("mobileStructures.size: " + this.mobileStructures.size());
/*  376 */       logger.finer("structuresToAdd.size: " + this.structuresToAdd.size());
/*      */     } 
/*      */     
/*  379 */     tick();
/*      */     
/*  381 */     limbo.addAllRenderables(this.staticRenderables);
/*  382 */     limbo.addAllRenderables(this.staticAnimatedRenderables);
/*  383 */     limbo.addAllRenderables(this.mobileRenderables);
/*  384 */     limbo.addAllRenderables(this.renderablesToAdd);
/*  385 */     limbo.addAllStructures(this.staticStructures);
/*  386 */     limbo.addAllStructures(this.mobileStructures);
/*  387 */     limbo.addAllStructures(this.structuresToAdd);
/*      */     
/*  389 */     clear();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void touch() {
/*  398 */     for (CellRenderable renderable : this.staticRenderables)
/*      */     {
/*  400 */       renderable.touch();
/*      */     }
/*      */     
/*  403 */     for (CellRenderable renderable : this.staticAnimatedRenderables)
/*      */     {
/*  405 */       renderable.touch();
/*      */     }
/*      */     
/*  408 */     for (StructureData structure : this.staticStructures)
/*      */     {
/*  410 */       structure.touch();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean playerInsideCell() {
/*  416 */     float xPlayer = this.world.getPlayerPosX();
/*  417 */     float hPlayer = this.world.getPlayerPosH() + this.world.getPlayer().getCameraHeightOffSet();
/*  418 */     float yPlayer = this.world.getPlayerPosY();
/*      */     
/*  420 */     return this.volume.containsPoint(xPlayer, hPlayer, yPlayer);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  425 */     if (this.setCellRenderablesTouchDirty) {
/*      */       
/*  427 */       updateVolume();
/*  428 */       touch();
/*  429 */       this.setCellRenderablesTouchDirty = false;
/*      */     } 
/*      */     
/*  432 */     if (!this.renderablesToAdd.isEmpty() || !this.renderablesToRemove.isEmpty() || 
/*  433 */       !this.structuresToAdd.isEmpty() || !this.structuresToRemove.isEmpty()) {
/*  434 */       addAllLoadedRenderables();
/*      */     }
/*  436 */     if (this.updateDelay <= 0) {
/*      */       
/*  438 */       updateTrees();
/*      */       
/*  440 */       if (this.structureTerrainDirty && shouldRenderStructures()) {
/*      */         
/*  442 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/*  444 */           logger.finer("Recalculating structures from terrain");
/*      */         }
/*  446 */         recalcStructuresFromTerrain();
/*  447 */         this.updateDelay = this.random.nextInt(10) + 5;
/*  448 */         this.setCellRenderablesTouchDirty = true;
/*      */       } 
/*      */       
/*  451 */       this.updateDelay = this.random.nextInt(10) + 5;
/*      */     }
/*      */     else {
/*      */       
/*  455 */       this.updateDelay--;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean wantsOcclusionCulling() {
/*  461 */     if (!GLHelper.isOcclusionQueryAvailable() || this instanceof CaveCell)
/*  462 */       return false; 
/*  463 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void performOcclusionCheck() {
/*  468 */     if (this.query.isPending()) {
/*      */       
/*  470 */       int samples = this.query.getResult();
/*  471 */       if (!this.query.isPending())
/*      */       {
/*  473 */         if (samples > 0 || samples == -1) {
/*  474 */           this.occluded = false;
/*      */         } else {
/*  476 */           this.occluded = true;
/*      */         } 
/*      */       }
/*      */     } 
/*  480 */     if (playerInsideCell() || this.volume.getDistance(this.world.getPlayerPosX(), this.world.getPlayerPosH(), this.world.getPlayerPosY()) < 5.0F)
/*      */     {
/*  482 */       this.occluded = false;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void renderOcclusion(Queue queue) {
/*  488 */     if (this.volume.isVisible(queue.getFrustum()) && !this.query.isPending()) {
/*  489 */       this.volume.renderForOcclusion(queue, this.query, this.world);
/*      */     }
/*      */   }
/*      */   
/*      */   public void renderRainOcclusion(Queue queue) {
/*  494 */     for (Mesh mesh : this.staticStructureMeshes) {
/*      */       
/*  496 */       if (mesh.isVisible(queue.getFrustum())) {
/*      */         
/*  498 */         this.skyOcclusionState.nolight = true;
/*  499 */         this.skyOcclusionState.customstate = (Primitive.CustomPrimitive)SkyOcclusion.getInstance().getStructureCustom();
/*  500 */         mesh.render(queue, mesh.getMatrix(), Color.ZERO, null, this.skyOcclusionState, ModelRenderMode.RENDER_SOLID, 0, 0.0F, Mesh.LODLevel.FULLDETAIL);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isOccluded(Frustum frustum) {
/*  507 */     return (this.occluded && wantsOcclusionCulling() && frustum == Frustum.mainFrustum);
/*      */   }
/*      */ 
/*      */   
/*      */   public void prepareRender() {
/*  512 */     for (CellRenderable renderable : this.staticRenderables) {
/*  513 */       renderable.prepareRender();
/*      */     }
/*  515 */     for (CellRenderable renderable : this.staticAnimatedRenderables) {
/*  516 */       renderable.prepareRender();
/*      */     }
/*  518 */     for (CellRenderable renderable : this.mobileRenderables) {
/*  519 */       renderable.prepareRender();
/*      */     }
/*      */     
/*  522 */     for (StructureData structure : this.mobileStructures) {
/*  523 */       structure.prepareRender();
/*      */     }
/*  525 */     for (StructureData structure : this.staticUnmergedStructures) {
/*  526 */       structure.prepareRender();
/*      */     }
/*  528 */     if (this.rebuildStaticStructures) {
/*  529 */       buildStaticStructureMeshes();
/*      */     }
/*      */     
/*  532 */     synchronized (this.staticSwapStructureMeshes) {
/*      */       
/*  534 */       if (this.staticSwapStructureMeshes.size() > 0) {
/*      */         
/*  536 */         for (Mesh mesh : this.staticStructureMeshes)
/*  537 */           mesh.free(); 
/*  538 */         this.staticStructureMeshes.clear();
/*  539 */         this.staticStructureMeshes.addAll(this.staticSwapStructureMeshes);
/*  540 */         this.staticSwapStructureMeshes.clear();
/*  541 */         this.staticUnmergedStructures.clear();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void render(Queue queue, Frustum frustum, boolean objects, boolean structures, boolean transparent) {
/*  548 */     if (!this.volume.isVisible(frustum) || isOccluded(frustum)) {
/*      */       return;
/*      */     }
/*  551 */     if (objects && shouldRenderCreaturesAndItems()) {
/*      */       
/*  553 */       for (CellRenderable renderable : this.staticRenderables) {
/*      */         
/*  555 */         if (renderable.isVisible(frustum)) {
/*      */           
/*  557 */           if (transparent)
/*  558 */             renderable.renderTransparent(queue); 
/*  559 */           if (renderable.isTransparent() == transparent) {
/*  560 */             renderable.render(queue);
/*      */           }
/*      */         } 
/*      */       } 
/*  564 */       for (CellRenderable renderable : this.staticAnimatedRenderables) {
/*      */         
/*  566 */         if (renderable.isVisible(frustum) && renderable.isTransparent() == transparent) {
/*  567 */           renderable.render(queue);
/*      */         }
/*      */       } 
/*  570 */       for (CellRenderable renderable : this.mobileRenderables) {
/*      */         
/*  572 */         if (renderable.isVisible(frustum) && renderable.isTransparent() == transparent)
/*  573 */           renderable.render(queue); 
/*      */       } 
/*      */     } 
/*  576 */     if (!transparent && structures && shouldRenderStructures()) {
/*      */ 
/*      */ 
/*      */       
/*  580 */       for (Mesh mesh : this.staticStructureMeshes) {
/*      */         
/*  582 */         if (mesh.isVisible(frustum)) {
/*      */           
/*  584 */           mesh.render(queue);
/*  585 */           if (this.world.getServerConnection().isDev() && this.debugStructureLightManager)
/*  586 */             mesh.getLightManager().renderDebug(queue); 
/*      */         } 
/*      */       } 
/*  589 */       for (StructureData structure : this.staticUnmergedStructures) {
/*      */         
/*  591 */         if (structure.isVisible(frustum)) {
/*      */           
/*  593 */           structure.setClose(this.isClose);
/*  594 */           structure.render(queue);
/*  595 */           if (Options.SHOW_BOUNDING_BOXES) {
/*  596 */             structure.getVolume().renderAABB(queue, true, this.world);
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  602 */       for (StructureData structure : this.staticStructures) {
/*      */         
/*  604 */         if (structure instanceof BridgePartData && structure.isVisible(frustum))
/*      */         {
/*  606 */           ((BridgePartData)structure).renderPaving(queue);
/*      */         }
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
/*      */ 
/*      */       
/*  624 */       for (StructureData structure : this.mobileStructures) {
/*      */         
/*  626 */         if (structure.isVisible(frustum)) {
/*      */           
/*  628 */           structure.setClose(this.isClose);
/*  629 */           structure.render(queue);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void renderPlacing(Queue queue, Frustum frustum) {
/*  637 */     if (!this.volume.isVisible(frustum) || isOccluded(frustum)) {
/*      */       return;
/*      */     }
/*  640 */     if (shouldRenderCreaturesAndItems()) {
/*      */       
/*  642 */       for (CellRenderable renderable : this.staticRenderables) {
/*      */         
/*  644 */         if (renderable.isVisible(frustum) && renderable.canPlaceOn()) {
/*  645 */           renderable.renderPlacing(queue);
/*      */         }
/*      */       } 
/*  648 */       for (CellRenderable renderable : this.staticAnimatedRenderables) {
/*      */         
/*  650 */         if (renderable.isVisible(frustum) && renderable.canPlaceOn()) {
/*  651 */           renderable.renderPlacing(queue);
/*      */         }
/*      */       } 
/*  654 */       for (CellRenderable renderable : this.mobileRenderables) {
/*      */         
/*  656 */         if (renderable.isVisible(frustum) && renderable.canPlaceOn())
/*  657 */           renderable.renderPlacing(queue); 
/*      */       } 
/*      */     } 
/*  660 */     if (shouldRenderStructures()) {
/*      */ 
/*      */       
/*  663 */       for (Mesh mesh : this.staticStructureMeshes) {
/*      */         
/*  665 */         if (mesh.isVisible(frustum)) {
/*      */           
/*  667 */           mesh.renderPlacing(queue);
/*  668 */           if (this.world.getServerConnection().isDev() && this.debugStructureLightManager)
/*  669 */             mesh.getLightManager().renderDebug(queue); 
/*      */         } 
/*      */       } 
/*  672 */       for (StructureData structure : this.staticUnmergedStructures) {
/*      */         
/*  674 */         if (structure.isVisible(frustum)) {
/*      */           
/*  676 */           structure.setClose(this.isClose);
/*  677 */           structure.renderPlacing(queue);
/*  678 */           if (Options.SHOW_BOUNDING_BOXES) {
/*  679 */             structure.getVolume().renderAABB(queue, true, this.world);
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  685 */       for (StructureData structure : this.mobileStructures) {
/*      */         
/*  687 */         if (structure.isVisible(frustum)) {
/*      */           
/*  689 */           structure.setClose(this.isClose);
/*  690 */           structure.renderPlacing(queue);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   Cell(World world, int layer, boolean renderable) {
/*  697 */     this.bakerJob = -1;
/*      */     this.world = world;
/*      */     this.layer = layer; } private final void buildStaticStructureMeshes() {
/*  700 */     if (this.bakerJob >= 0)
/*      */       return; 
/*  702 */     if (this.baker == null)
/*  703 */       this.baker = new MeshBaker(this.world); 
/*  704 */     List<ModelResourceWrapper> models = new ArrayList<>();
/*  705 */     List<Matrix> matrix = new ArrayList<>();
/*  706 */     boolean missingModel = false;
/*  707 */     boolean hadModel = false;
/*      */     
/*  709 */     for (StructureData structure : this.staticStructures) {
/*      */       
/*  711 */       models.clear();
/*  712 */       matrix.clear();
/*      */       
/*  714 */       int num = structure.getModels(models, matrix);
/*  715 */       if (num == 0) {
/*      */         continue;
/*      */       }
/*  718 */       for (int mod = 0; mod < num; mod++) {
/*      */         
/*  720 */         AbstractModelData data = ((ModelResourceWrapper)models.get(mod)).getModelData();
/*  721 */         if (data == null) {
/*      */           
/*  723 */           missingModel = true;
/*  724 */           if (this.rebuildStructuresWaitForModels > 0) {
/*      */             
/*  726 */             this.rebuildStructuresWaitForModels--;
/*      */             return;
/*      */           } 
/*      */         } 
/*  730 */         if (data != null && data instanceof AbstractColladaModelData) {
/*      */           
/*  732 */           AbstractColladaModelData modeldata = (AbstractColladaModelData)data;
/*  733 */           for (ColladaGeometry geometry : modeldata.getModel().getGeometryArray()) {
/*      */             
/*  735 */             for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*      */               
/*  737 */               if (mesh.shouldRender && mesh.enableRender && mesh.getMeshType() != TriangleMesh.MeshType.BoundingBox && mesh
/*  738 */                 .getMeshType() != TriangleMesh.MeshType.PickingBox && mesh.getMeshType() != TriangleMesh.MeshType.Collision && mesh.lodLevel == TriangleMesh.LODLevel.NONE) {
/*      */ 
/*      */ 
/*      */                 
/*  742 */                 this.baker.add(mesh, matrix.get(mod), (Texture)modeldata.getLoadedTextures().get(mesh.getColladaMaterial()), (Texture)mesh.getNormalMap());
/*  743 */                 hadModel = true;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  753 */     if (hadModel) {
/*      */       
/*  755 */       this.bakerJob = JobManager.getInstance().nextToken();
/*  756 */       JobManager.getInstance().schedule(this.bakerJob, (Job)this.baker, null, this);
/*      */     } 
/*      */     
/*  759 */     if ((!missingModel && hadModel) || this.staticStructures.size() == 0) {
/*      */       
/*  761 */       this.rebuildStaticStructures = false;
/*  762 */       if (this.staticStructures.size() == 0) {
/*      */         
/*  764 */         for (Mesh mesh : this.staticStructureMeshes)
/*  765 */           mesh.free(); 
/*  766 */         this.staticStructureMeshes.clear();
/*      */       } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onJobComplete(int token) {
/*  807 */     if (token != this.bakerJob) {
/*      */       return;
/*      */     }
/*  810 */     synchronized (this.staticSwapStructureMeshes) {
/*      */       
/*  812 */       this.staticSwapStructureMeshes.clear();
/*  813 */       this.staticSwapStructureMeshes.addAll(this.baker.getOutput());
/*      */     } 
/*  815 */     this.bakerJob = -1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void refresh() {
/*  821 */     for (CellRenderable rend : this.staticRenderables)
/*      */     {
/*  823 */       rend.updated();
/*      */     }
/*  825 */     for (CellRenderable rend : this.staticAnimatedRenderables)
/*      */     {
/*  827 */       rend.updated();
/*      */     }
/*  829 */     for (CellRenderable rend : this.mobileStructures)
/*      */     {
/*  831 */       rend.updated();
/*      */     }
/*  833 */     for (CellRenderable rend : this.staticStructures)
/*      */     {
/*  835 */       rend.updated();
/*      */     }
/*  837 */     for (CellRenderable rend : this.renderablesToAdd)
/*      */     {
/*  839 */       rend.updated();
/*      */     }
/*  841 */     for (CellRenderable rend : this.renderablesToRemove)
/*      */     {
/*  843 */       rend.updated();
/*      */     }
/*  845 */     this.volume.prepareMatrix(this.world);
/*  846 */     buildStaticStructureMeshes();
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
/*      */   private boolean shouldRenderCreaturesAndItems() {
/*  862 */     return (shouldRenderStructures() && this.distance <= Options.itemCreatureRenderingDistance.value() * 2 + 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean shouldRenderStructures() {
/*  872 */     return (shouldRenderTrees() && this.distance <= Options.structureRenderingDistance.value() * 2 + 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean shouldRenderTrees() {
/*  882 */     return (this.distance <= Options.treeRenderingDistance.value() * 2 + 1);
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
/*      */   void setDistance(int distance, boolean isClose) {
/*  895 */     this.distance = distance;
/*      */     
/*  897 */     if (this.isClose != isClose)
/*      */     {
/*  899 */       this.isClose = isClose;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setDirty(boolean heightsToo) {
/*  910 */     if (heightsToo) {
/*      */       
/*  912 */       this.structureTerrainDirty = true;
/*  913 */       this.setCellRenderablesTouchDirty = true;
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
/*      */   void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged) {
/*  932 */     int xc0 = this.xPos * 16 - 4;
/*  933 */     int yc0 = this.yPos * 16 - 4;
/*  934 */     int xc1 = (this.xPos + 1) * 16 + 4;
/*  935 */     int yc1 = (this.yPos + 1) * 16 + 4;
/*      */     
/*  937 */     if (xc0 > x1 + 1 || yc0 > y1 + 1 || xc1 < x0 - 1 || yc1 < y0 - 1) {
/*      */       return;
/*      */     }
/*      */     
/*  941 */     CellRenderable renderable = null;
/*  942 */     for (int i = 0; i < this.mobileRenderables.size(); i++) {
/*      */       
/*  944 */       renderable = this.mobileRenderables.get(i);
/*  945 */       renderable.touch();
/*      */     } 
/*      */     
/*  948 */     if (heightsChanged || this instanceof CaveCell) {
/*  949 */       markBakedStructuresDirty();
/*      */     }
/*  951 */     setDirty(heightsChanged);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void renderSoftShadows(Queue queue, boolean renderStatic, boolean renderDynamic) {
/* 1024 */     if (!this.volume.isVisible(queue.getFrustum())) {
/*      */       return;
/*      */     }
/* 1027 */     if (this.distance < 3) {
/*      */       
/* 1029 */       if (shouldRenderCreaturesAndItems()) {
/*      */         
/* 1031 */         if (renderStatic)
/*      */         {
/* 1033 */           for (int i = 0; i < this.staticRenderables.size(); i++) {
/*      */             
/* 1035 */             CellRenderable renderable = this.staticRenderables.get(i);
/* 1036 */             renderable.renderShadow(queue);
/*      */           } 
/*      */         }
/*      */         
/* 1040 */         if (renderDynamic) {
/*      */           int i;
/* 1042 */           for (i = 0; i < this.mobileRenderables.size(); i++) {
/*      */             
/* 1044 */             CellRenderable renderable = this.mobileRenderables.get(i);
/* 1045 */             renderable.renderShadow(queue);
/*      */           } 
/*      */           
/* 1048 */           for (i = 0; i < this.staticAnimatedRenderables.size(); i++) {
/*      */             
/* 1050 */             CellRenderable renderable = this.staticAnimatedRenderables.get(i);
/* 1051 */             renderable.renderShadow(queue);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1056 */       if (Options.shadowLevel.value() >= 3 && shouldRenderStructures()) {
/*      */         
/* 1058 */         if (renderStatic)
/*      */         {
/* 1060 */           for (Mesh mesh : this.staticStructureMeshes)
/*      */           {
/* 1062 */             mesh.renderSoftShadow(queue);
/*      */           }
/*      */         }
/*      */         
/* 1066 */         if (renderDynamic)
/*      */         {
/* 1068 */           for (int i = 0; i < this.mobileStructures.size(); i++) {
/*      */             
/* 1070 */             CellRenderable renderable = (CellRenderable)this.mobileStructures.get(i);
/* 1071 */             renderable.renderShadow(queue);
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   final void pick(Queue queue) {
/* 1080 */     Frustum frustum = queue.getFrustum();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1086 */     if (!this.volume.isVisible(frustum)) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1091 */     ColorPicker.pushName(this.xPos);
/* 1092 */     ColorPicker.pushName(this.yPos);
/* 1093 */     pickInternal(queue);
/* 1094 */     ColorPicker.popName();
/* 1095 */     ColorPicker.popName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void pickInternal(Queue queue) {
/* 1106 */     Frustum frustum = queue.getFrustum();
/*      */     
/* 1108 */     if (this.staticRenderables.size() > 0 && shouldRenderCreaturesAndItems()) {
/*      */       
/* 1110 */       ColorPicker.pushName(0);
/* 1111 */       for (int i = 0; i < this.staticRenderables.size(); i++) {
/*      */         
/* 1113 */         CellRenderable renderable = this.staticRenderables.get(i);
/* 1114 */         if (renderable.isVisible(frustum)) {
/*      */           
/* 1116 */           ColorPicker.pushName(i);
/* 1117 */           renderable.pick(queue, false);
/* 1118 */           ColorPicker.popName();
/*      */         } 
/*      */       } 
/* 1121 */       ColorPicker.popName();
/*      */     } 
/*      */     
/* 1124 */     if (this.staticStructures.size() > 0 && shouldRenderStructures()) {
/*      */       
/* 1126 */       ColorPicker.pushName(2);
/* 1127 */       for (int i = 0; i < this.staticStructures.size(); i++) {
/*      */         
/* 1129 */         StructureData structure = this.staticStructures.get(i);
/* 1130 */         if (structure.isVisible(frustum)) {
/*      */           
/* 1132 */           ColorPicker.pushName(i);
/* 1133 */           structure.pick(queue, false);
/* 1134 */           ColorPicker.popName();
/*      */         } 
/*      */       } 
/* 1137 */       ColorPicker.popName();
/*      */     } 
/*      */     
/* 1140 */     ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */     
/* 1142 */     if (this.staticAnimatedRenderables.size() > 0 && shouldRenderCreaturesAndItems()) {
/*      */       
/* 1144 */       ColorPicker.pushName(4);
/* 1145 */       for (int i = 0; i < this.staticAnimatedRenderables.size(); i++) {
/*      */         
/* 1147 */         CellRenderable renderable = this.staticAnimatedRenderables.get(i);
/* 1148 */         if (renderable.isVisible(frustum)) {
/*      */           
/* 1150 */           ColorPicker.pushName(i);
/* 1151 */           renderable.pick(queue, false);
/* 1152 */           ColorPicker.popName();
/*      */         } 
/*      */       } 
/* 1155 */       ColorPicker.popName();
/*      */     } 
/*      */     
/* 1158 */     if (this.mobileRenderables.size() > 0 && shouldRenderCreaturesAndItems()) {
/*      */       
/* 1160 */       ColorPicker.pushName(1);
/* 1161 */       for (int i = 0; i < this.mobileRenderables.size(); i++) {
/*      */         
/* 1163 */         CellRenderable renderable = this.mobileRenderables.get(i);
/* 1164 */         if (renderable.isVisible(frustum)) {
/*      */           
/* 1166 */           ColorPicker.pushName(i);
/* 1167 */           renderable.pick(queue, false);
/* 1168 */           ColorPicker.popName();
/*      */         } 
/*      */       } 
/* 1171 */       ColorPicker.popName();
/*      */     } 
/*      */     
/* 1174 */     if (this.mobileStructures.size() > 0 && shouldRenderStructures()) {
/*      */       
/* 1176 */       ColorPicker.pushName(3);
/* 1177 */       for (int i = 0; i < this.mobileStructures.size(); i++) {
/*      */         
/* 1179 */         StructureData structure = this.mobileStructures.get(i);
/* 1180 */         if (structure.isVisible(frustum)) {
/*      */           
/* 1182 */           ColorPicker.pushName(i);
/* 1183 */           structure.pick(queue, false);
/* 1184 */           ColorPicker.popName();
/*      */         } 
/*      */       } 
/* 1187 */       ColorPicker.popName();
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
/*      */   final PickableUnit getPickedObject(HitNamesData hitNames) {
/* 1199 */     int type = hitNames.next();
/* 1200 */     int index = hitNames.next();
/*      */     
/*      */     try {
/* 1203 */       if (type == 0)
/*      */       {
/* 1205 */         return this.staticRenderables.get(index);
/*      */       }
/* 1207 */       if (type == 4)
/*      */       {
/* 1209 */         return this.staticAnimatedRenderables.get(index);
/*      */       }
/* 1211 */       if (type == 1)
/*      */       {
/* 1213 */         return this.mobileRenderables.get(index);
/*      */       }
/* 1215 */       if (type == 2)
/*      */       {
/* 1217 */         return (PickableUnit)this.staticStructures.get(index);
/*      */       }
/* 1219 */       if (type == 3)
/*      */       {
/* 1221 */         return (PickableUnit)this.mobileStructures.get(index);
/*      */       }
/*      */     }
/* 1224 */     catch (Exception exception) {}
/* 1225 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void mobileMoved(CellRenderable renderable) {
/* 1235 */     this.volume.growToFit(renderable.getVolume());
/* 1236 */     this.world.getCellRenderer().renderableMoved(renderable);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void addStructure(StructureData structure) {
/* 1246 */     structure.setCell(this);
/* 1247 */     this.structuresToRemove.remove(structure);
/* 1248 */     this.structuresToAdd.add(structure);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void removeStructure(StructureData structure) {
/* 1258 */     this.structuresToAdd.remove(structure);
/* 1259 */     this.structuresToRemove.add(structure);
/* 1260 */     structure.setCell(null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void structureUpdated(StructureData structure) {
/* 1270 */     markBakedStructuresDirty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void renderableUpdated(StaticModelRenderable renderable) {
/* 1281 */     if (!(renderable instanceof GroundItemCellRenderable) || renderable.getModelWrapper().getModelData() == null) {
/*      */       return;
/*      */     }
/* 1284 */     GroundItemCellRenderable groundRenderable = (GroundItemCellRenderable)renderable;
/* 1285 */     if ((renderable.getModelWrapper().hasAnimation() || renderable.getModelWrapper().useWindAsRotation()) && !renderable.wantsGameTicks()) {
/*      */       
/* 1287 */       groundRenderable.setWantsGameTicks(true);
/* 1288 */       this.world.getCellRenderer().updateRenderable(groundRenderable);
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
/*      */ 
/*      */ 
/*      */   
/*      */   private void addWallsLinkedToBorder(List<Collideable> walls, StructureData structure, int x1, int y1, int x2, int y2) {
/* 1311 */     if (structure instanceof WallData) {
/*      */       
/* 1313 */       WallData wall = (WallData)structure;
/* 1314 */       if (wall.touches(x1, y1) || wall.touches(x2, y2));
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addWallsLinkedToBorder(List<Collideable> walls, int x1, int y1, int x2, int y2) {
/* 1340 */     for (StructureData structure : this.staticStructures)
/*      */     {
/* 1342 */       addWallsLinkedToBorder(walls, structure, x1, y1, x2, y2);
/*      */     }
/*      */     
/* 1345 */     for (StructureData structure : this.structuresToAdd)
/*      */     {
/* 1347 */       addWallsLinkedToBorder(walls, structure, x1, y1, x2, y2);
/*      */     }
/*      */     
/* 1350 */     for (StructureData structure : this.mobileStructures)
/*      */     {
/* 1352 */       addWallsLinkedToBorder(walls, structure, x1, y1, x2, y2);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void clear() {
/* 1361 */     this.mobileRenderables.clear();
/* 1362 */     this.staticRenderables.clear();
/* 1363 */     this.staticAnimatedRenderables.clear();
/* 1364 */     this.renderablesToAdd.clear();
/* 1365 */     this.staticStructures.clear();
/* 1366 */     this.staticUnmergedStructures.clear();
/* 1367 */     this.mobileStructures.clear();
/* 1368 */     this.structuresToAdd.clear();
/* 1369 */     this.structuresToRemove.clear();
/* 1370 */     this.effect.clear();
/*      */     
/* 1372 */     setDirty(true);
/*      */     
/* 1374 */     for (Mesh mesh : this.staticStructureMeshes)
/* 1375 */       mesh.free(); 
/* 1376 */     this.staticStructureMeshes.clear();
/* 1377 */     markBakedStructuresDirty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void updateVolume() {
/* 1385 */     this.volume.setEmpty();
/* 1386 */     for (CellRenderable renderable : this.staticRenderables)
/*      */     {
/* 1388 */       this.volume.growToFit(renderable.getVolume());
/*      */     }
/* 1390 */     for (CellRenderable renderable : this.staticAnimatedRenderables)
/*      */     {
/* 1392 */       this.volume.growToFit(renderable.getVolume());
/*      */     }
/* 1394 */     for (CellRenderable renderable : this.mobileRenderables)
/*      */     {
/* 1396 */       this.volume.growToFit(renderable.getVolume());
/*      */     }
/*      */     
/* 1399 */     recalcStructuresFromTerrain();
/* 1400 */     this.volume.growToFit(this.structureVolume);
/*      */     
/* 1402 */     for (CellRenderable renderable : this.mobileStructures)
/*      */     {
/* 1404 */       this.volume.growToFit(renderable.getVolume());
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
/*      */   final boolean containsHouseAt(int tx, int ty) {
/* 1417 */     int staticStructuresCount = this.staticStructures.size();
/* 1418 */     for (int i = 0; i < staticStructuresCount; i++) {
/*      */       
/* 1420 */       StructureData s = this.staticStructures.get(i);
/* 1421 */       if (s instanceof HouseData) {
/*      */         
/* 1423 */         HouseData h = (HouseData)s;
/* 1424 */         if (h.isFinished() && h.containsTile(tx, ty))
/*      */         {
/* 1426 */           return true;
/*      */         }
/*      */       } 
/*      */     } 
/* 1430 */     return false;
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
/*      */   public boolean containsHouseFloorAtSurfaceAt(int tx, int ty) {
/* 1442 */     int staticStructuresCount = this.staticStructures.size();
/* 1443 */     for (int i = 0; i < staticStructuresCount; i++) {
/*      */       
/* 1445 */       StructureData s = this.staticStructures.get(i);
/* 1446 */       if (s instanceof FloorData) {
/*      */         
/* 1448 */         FloorData floor = (FloorData)s;
/* 1449 */         if (floor.isCompleted() && floor.isOnTileSurface(tx, ty))
/*      */         {
/* 1451 */           if (floor.getHeightOffset() == 0)
/* 1452 */             return true; 
/*      */         }
/*      */       } 
/*      */     } 
/* 1456 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public FloorData getFloorAtOffsetRange(int tx, int ty, int offset, int range) {
/* 1461 */     for (StructureData s : this.staticStructures) {
/*      */       
/* 1463 */       if (s instanceof FloorData) {
/*      */         
/* 1465 */         FloorData floor = (FloorData)s;
/* 1466 */         if (floor.isCompleted() && floor.isOnTileSurface(tx, ty))
/*      */         {
/* 1468 */           if (floor.getHeightOffset() >= offset - range && floor.getHeightOffset() <= offset + range)
/* 1469 */             return floor; 
/*      */         }
/*      */       } 
/*      */     } 
/* 1473 */     return null;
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
/*      */   public BridgePartData getBridgeAtSurfaceAt(int tx, int ty) {
/* 1485 */     for (StructureData s : this.staticStructures) {
/*      */       
/* 1487 */       if (s instanceof BridgePartData) {
/*      */         
/* 1489 */         BridgePartData bridgePart = (BridgePartData)s;
/* 1490 */         if (bridgePart.getBridgeId() > 0L && bridgePart.isCompleted() && bridgePart.getTileX() == tx && bridgePart
/* 1491 */           .getTileY() == ty)
/*      */         {
/* 1493 */           return bridgePart;
/*      */         }
/*      */       } 
/*      */     } 
/* 1497 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/* 1503 */     if (Options.USE_DEV_DEBUG) {
/*      */       
/* 1505 */       String rawClassName = getClass().getName();
/* 1506 */       String className = rawClassName.substring(rawClassName.lastIndexOf('.') + 1);
/* 1507 */       return "[" + className + " " + this.xPos + ", " + this.yPos + "]";
/*      */     } 
/* 1509 */     return super.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setEffect(int x, int y, Effect effect) {
/* 1514 */     int result = x + 1;
/* 1515 */     result += 4096 * (y + 1);
/*      */ 
/*      */     
/* 1518 */     if (this.effect.containsKey(Integer.valueOf(result)))
/*      */     {
/* 1520 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/* 1522 */         logger.log(Level.WARNING, "key alredy in map");
/*      */       }
/*      */     }
/*      */     
/* 1526 */     this.effect.put(Integer.valueOf(result), effect);
/*      */   }
/*      */ 
/*      */   
/*      */   public Effect getEffect(int x, int y) {
/* 1531 */     int result = x + 1;
/* 1532 */     result += 4096 * (y + 1);
/*      */     
/* 1534 */     return this.effect.get(Integer.valueOf(result));
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeEffect(int x, int y) {
/* 1539 */     int result = x + 1;
/* 1540 */     result += 4096 * (y + 1);
/* 1541 */     this.effect.remove(Integer.valueOf(result));
/*      */   }
/*      */ 
/*      */   
/*      */   public final World getWorld() {
/* 1546 */     return this.world;
/*      */   }
/*      */ 
/*      */   
/*      */   public void markBakedStructuresDirty() {
/* 1551 */     this.rebuildStaticStructures = true;
/* 1552 */     this.rebuildStructuresWaitForModels = 30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getHeightForNode(int xNode, int yNode, int layer) {
/* 1562 */     if (layer == 0) {
/* 1563 */       return this.world.getNearTerrainBuffer().getHeight(xNode, yNode);
/*      */     }
/* 1565 */     return this.world.getCaveBuffer().getAdjustedFloor(xNode, yNode);
/*      */   }
/*      */ 
/*      */   
/*      */   public final float[] getNodeHeights(int xNode, int yNode, int layer, long bridgeId) {
/* 1570 */     float NW = 0.0F;
/* 1571 */     float NE = 0.0F;
/* 1572 */     float SW = 0.0F;
/* 1573 */     float SE = 0.0F;
/*      */     
/* 1575 */     if (bridgeId > 0L)
/*      */     {
/* 1577 */       if (this.world.getServerConnection().getServerConnectionListener() != null) {
/*      */ 
/*      */         
/* 1580 */         BridgeData bd = (BridgeData)this.world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(bridgeId));
/* 1581 */         if (bd != null)
/*      */         {
/* 1583 */           for (BridgePartData fd : bd.getBridgeParts().values()) {
/*      */             
/* 1585 */             if (fd.getTileX() == xNode && fd.getTileY() == yNode) {
/*      */               
/* 1587 */               NW = fd.getRealHeight() / 10.0F;
/* 1588 */               SE = NW + fd.getSlope();
/* 1589 */               if (fd.getDir() == 0 || fd.getDir() == 4) {
/*      */                 
/* 1591 */                 NE = NW;
/* 1592 */                 SW = SE;
/*      */               
/*      */               }
/*      */               else {
/*      */                 
/* 1597 */                 NE = SE;
/* 1598 */                 SW = NW;
/*      */               } 
/*      */               
/* 1601 */               return new float[] { NW, NE, SW, SE };
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1611 */     NW = getHeightForNode(xNode, yNode, layer);
/* 1612 */     NE = getHeightForNode(xNode + 1, yNode, layer);
/* 1613 */     SW = getHeightForNode(xNode, yNode + 1, layer);
/* 1614 */     SE = getHeightForNode(xNode + 1, yNode + 1, layer);
/*      */     
/* 1616 */     return new float[] { NW, NE, SW, SE };
/*      */   }
/*      */   
/*      */   abstract boolean updateTrees();
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\Cell.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */