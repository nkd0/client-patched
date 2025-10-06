/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.SeasonManager;
/*      */ import com.wurmonline.client.game.TerrainChangeListener;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.HitNamesData;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.cave.CaveBufferChangeListener;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*      */ import com.wurmonline.client.renderer.structures.StructureData;
/*      */ import com.wurmonline.client.renderer.terrain.decorator.decorators.TileDecorator;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.math.WMath;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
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
/*      */ public final class CellRenderer
/*      */   implements TerrainChangeListener, CaveBufferChangeListener
/*      */ {
/*      */   private static final boolean DEBUG_VOLUMES = false;
/*   48 */   private static final Logger logger = Logger.getLogger(CellRenderer.class.getName());
/*      */ 
/*      */   
/*      */   public static final int CELL_GRID = 16;
/*      */ 
/*      */   
/*      */   private static final int CELL_MASK = 15;
/*      */   
/*      */   private static final int CELL_COUNT = 256;
/*      */   
/*      */   public static final int METERS_PER_CELL = 64;
/*      */   
/*      */   private final World world;
/*      */   
/*      */   private final LimboCell limbo;
/*      */   
/*   64 */   private final SurfaceCell[][] surfaceCells = new SurfaceCell[16][16];
/*   65 */   private final SurfaceCell[][] surfaceCellsArrange = new SurfaceCell[16][16];
/*      */   
/*   67 */   private final CaveCell[][] caveCells = new CaveCell[16][16];
/*   68 */   private final CaveCell[][] caveCellsArrange = new CaveCell[16][16];
/*      */   
/*   70 */   private final SurfaceCell[] surfaceSorted = new SurfaceCell[256];
/*   71 */   private final CaveCell[] caveSorted = new CaveCell[256];
/*      */   
/*   73 */   private final Comparator<Cell> cellComparator = new Comparator<Cell>()
/*      */     {
/*      */       
/*      */       public int compare(Cell o1, Cell o2)
/*      */       {
/*   78 */         return o1.distance - o2.distance;
/*      */       }
/*      */     };
/*      */   
/*   82 */   private int xPos = -99999999;
/*      */   
/*   84 */   private int yPos = -99999999;
/*      */   
/*   86 */   private final List<CellRenderable> tickRenderables = new ArrayList<>();
/*   87 */   private final List<CellRenderable> tickRenderablesAdd = new ArrayList<>();
/*   88 */   private final List<CellRenderable> tickRenderablesRemove = new ArrayList<>();
/*      */ 
/*      */   
/*      */   private static final int closeRadius = 1;
/*      */   
/*      */   private boolean everythingIsClose = false;
/*      */   
/*      */   private int surfaceUpdateCell;
/*      */   
/*      */   private int caveUpdateCell;
/*      */   
/*      */   private boolean playerPositionChanged = false;
/*      */   
/*  101 */   private int playerPositionChanges = 0;
/*      */   
/*      */   private int debugVal;
/*      */   
/*  105 */   private final float cleanupCutoff = 1500.0F;
/*  106 */   private long cleanupTime = 0L;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean cleanupPending = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean ghostMode = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean ghostModeAll = false;
/*      */ 
/*      */ 
/*      */   
/*      */   public class OcclusionRenderer
/*      */     implements Job
/*      */   {
/*      */     public void execute(Object arg) {
/*  126 */       Queue queue = (Queue)arg;
/*  127 */       if (queue.getFrustum() != Frustum.mainFrustum)
/*      */         return; 
/*  129 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  131 */         CellRenderer.this.surfaceSorted[i].renderOcclusion(queue);
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public class ObjectRenderer
/*      */     implements Job {
/*      */     final boolean transparent;
/*      */     
/*      */     public ObjectRenderer(boolean transparent) {
/*  141 */       this.transparent = transparent;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void execute(Object arg) {
/*  148 */       Queue queue = (Queue)arg;
/*      */       
/*  150 */       if (queue.timeDebug != null) {
/*  151 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*      */       
/*  154 */       ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */       
/*  156 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  158 */         CellRenderer.this.surfaceSorted[i].render(queue, queue.getFrustum(), true, false, this.transparent);
/*      */       }
/*  160 */       queue.setSecondaryLightManager(null);
/*      */       
/*  162 */       if (queue.timeDebug != null) {
/*  163 */         Debugs.endDebugTimer(queue.timeDebug);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public class StructureRenderer
/*      */     implements Job
/*      */   {
/*      */     public void execute(Object arg) {
/*  173 */       Queue queue = (Queue)arg;
/*      */       
/*  175 */       if (queue.timeDebug != null) {
/*  176 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*  178 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  180 */         CellRenderer.this.surfaceSorted[i].render(queue, queue.getFrustum(), false, true, false);
/*      */       }
/*  182 */       queue.setSecondaryLightManager(null);
/*      */       
/*  184 */       if (queue.timeDebug != null) {
/*  185 */         Debugs.endDebugTimer(queue.timeDebug);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public class VegetationRenderer
/*      */     implements Job
/*      */   {
/*      */     public void execute(Object arg) {
/*  195 */       Queue queue = (Queue)arg;
/*      */       
/*  197 */       if (queue.timeDebug != null) {
/*  198 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  203 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  205 */         CellRenderer.this.surfaceSorted[i].renderTrees(queue, queue.getFrustum(), CellRenderer.this.playerPositionChanged);
/*      */       }
/*      */       
/*  208 */       queue.setSecondaryLightManager(null);
/*      */       
/*  210 */       CellRenderer.this.playerPositionChanged = false;
/*      */       
/*  212 */       if (queue.timeDebug != null) {
/*  213 */         Debugs.endDebugTimer(queue.timeDebug);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public class DecorationRenderer
/*      */     implements Job
/*      */   {
/*      */     public void execute(Object arg) {
/*  223 */       Queue queue = (Queue)arg;
/*      */       
/*  225 */       if (queue.timeDebug != null) {
/*  226 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*  228 */       int xTile = CellRenderer.this.world.getPlayerCurrentTileX();
/*  229 */       int yTile = CellRenderer.this.world.getPlayerCurrentTileY();
/*      */       
/*  231 */       int decoDistance = 6;
/*  232 */       for (int x = -6; x <= 6; x++) {
/*      */         
/*  234 */         for (int y = -6; y <= 6; y++) {
/*      */           
/*  236 */           TileDecorator decorator = TileDecorator.getTileDecorators(CellRenderer.this.world, xTile + x, yTile + y);
/*  237 */           Cell cell = CellRenderer.this.findCellFromTile(xTile + x, yTile + y, 0);
/*  238 */           if (cell != null)
/*      */           {
/*  240 */             if (decorator != null)
/*  241 */               decorator.render(queue); 
/*      */           }
/*      */         } 
/*      */       } 
/*  245 */       queue.setSecondaryLightManager(null);
/*      */       
/*  247 */       if (queue.timeDebug != null)
/*  248 */         Debugs.endDebugTimer(queue.timeDebug); 
/*      */     }
/*      */   }
/*      */   
/*      */   public class CaveRenderer
/*      */     implements Job
/*      */   {
/*      */     final boolean transparent;
/*      */     
/*      */     public CaveRenderer(boolean transparent) {
/*  258 */       this.transparent = transparent;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void execute(Object arg) {
/*  265 */       Queue queue = (Queue)arg;
/*      */       
/*  267 */       if (queue.timeDebug != null) {
/*  268 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*      */       
/*  271 */       ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */       
/*  273 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  275 */         CellRenderer.this.caveSorted[i].render(queue, queue.getFrustum(), true, true, this.transparent);
/*      */       }
/*  277 */       queue.setSecondaryLightManager(null);
/*      */       
/*  279 */       if (queue.timeDebug != null) {
/*  280 */         Debugs.endDebugTimer(queue.timeDebug);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public class SoftShadowRenderer
/*      */     implements Job
/*      */   {
/*      */     public void execute(Object arg) {
/*  294 */       Queue queue = (Queue)arg;
/*      */       
/*  296 */       if (queue.timeDebug != null) {
/*  297 */         Debugs.beginDebugTimer(queue.timeDebug);
/*      */       }
/*      */       
/*  300 */       ColladaAnimationHandler.getInstance().finalizeAnimations();
/*      */       
/*  302 */       CellRenderer.this.renderSoftShadows(queue, true, true);
/*      */       
/*  304 */       if (queue.timeDebug != null)
/*  305 */         Debugs.endDebugTimer(queue.timeDebug); 
/*      */     }
/*      */   }
/*      */   
/*  309 */   public ObjectRenderer rendererObjects = new ObjectRenderer(false);
/*  310 */   public ObjectRenderer rendererObjectsTransparent = new ObjectRenderer(true);
/*  311 */   public StructureRenderer rendererStructures = new StructureRenderer();
/*  312 */   public VegetationRenderer rendererVegetation = new VegetationRenderer();
/*  313 */   public DecorationRenderer rendererDecoration = new DecorationRenderer();
/*  314 */   public CaveRenderer rendererCave = new CaveRenderer(false);
/*  315 */   public CaveRenderer rendererCaveTransparent = new CaveRenderer(true);
/*  316 */   public SoftShadowRenderer rendererSoftShadows = new SoftShadowRenderer();
/*  317 */   public OcclusionRenderer rendererOcclusion = new OcclusionRenderer();
/*      */ 
/*      */   
/*      */   public CellRenderer(World newWorld) {
/*  321 */     this.world = newWorld;
/*      */     
/*  323 */     this.limbo = new LimboCell(this.world);
/*  324 */     this.world.getNearTerrainBuffer().addListener(this);
/*  325 */     this.world.getCaveBuffer().addCaveBufferListener(this);
/*      */     
/*  327 */     for (int x = 0; x < 16; x++) {
/*      */       
/*  329 */       for (int y = 0; y < 16; y++) {
/*      */         
/*  331 */         this.surfaceCells[x][y] = new SurfaceCell(this.world);
/*  332 */         this.caveCells[x][y] = new CaveCell(this.world);
/*      */         
/*  334 */         this.surfaceSorted[x * 16 + y] = this.surfaceCells[x][y];
/*  335 */         this.caveSorted[x * 16 + y] = this.caveCells[x][y];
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
/*      */   private SurfaceCell getSurfaceCell(int x, int y) {
/*  349 */     return this.surfaceCells[x & 0xF][y & 0xF];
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
/*      */   private CaveCell getCaveCell(int x, int y) {
/*  361 */     return this.caveCells[x & 0xF][y & 0xF];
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
/*      */   public void touchLimboCell() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addRenderable(CellRenderable renderable) {
/*  383 */     if (renderable.cell != null) {
/*      */       
/*  385 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER) && 
/*  386 */         !"com.wurmonline.client.GroundItemRenderable".equals(renderable.getClass().getName()))
/*      */       {
/*  388 */         logger.finer("Removing renderable while inside addRenderable " + renderable);
/*      */       }
/*  390 */       removeRenderable(renderable, false);
/*      */     } 
/*      */     
/*  393 */     if (renderable.wantsGameTicks())
/*      */     {
/*  395 */       synchronized (this.tickRenderablesAdd) { this.tickRenderablesAdd.add(renderable); }
/*      */     
/*      */     }
/*      */     
/*  399 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER) && 
/*  400 */       !"com.wurmonline.client.GroundItemRenderable".equals(renderable.getClass().getName()))
/*      */     {
/*  402 */       logger.finer("Adding " + renderable + " to cell " + 
/*  403 */           findCell(renderable.getXPos(), renderable.getYPos(), renderable.getLayer()));
/*      */     }
/*      */     
/*  406 */     if (renderable.cell == null) {
/*      */       
/*  408 */       Cell cell = findCell(renderable.getXPos(), renderable.getYPos(), renderable.getLayer());
/*  409 */       cell.addRenderable(renderable);
/*      */     } 
/*  411 */     renderable.added();
/*  412 */     if (renderable.getModelWrapper() != null && renderable.getModelWrapper().isCollada())
/*      */     {
/*  414 */       if (renderable.getModelWrapper().hasAnimation())
/*  415 */         ColladaAnimationHandler.getInstance().addToSynchQue(renderable); 
/*      */     }
/*  417 */     addGhostMode(renderable);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderableMoved(CellRenderable renderable) {
/*  428 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINEST))
/*      */     {
/*  430 */       logger.entering(getClass().getName(), "renderableMoved");
/*      */     }
/*      */     
/*  433 */     Cell cell = findCell(renderable.getXPos(), renderable.getYPos(), renderable.getLayer());
/*  434 */     if (cell != renderable.cell) {
/*      */       
/*  436 */       renderable.cell.removeRenderable(renderable);
/*  437 */       cell.addRenderable(renderable);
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
/*      */   public void removeRenderable(CellRenderable renderable, boolean removeEffects) {
/*  456 */     renderable.removed(removeEffects);
/*      */     
/*  458 */     this.tickRenderablesAdd.remove(renderable);
/*  459 */     this.tickRenderablesRemove.add(renderable);
/*      */     
/*  461 */     if (renderable.cell == null) {
/*      */       
/*  463 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINEST)) {
/*  464 */         logger.finest("Can't remove renderable " + renderable + ", as it's not in a cell");
/*      */       }
/*      */     } else {
/*      */       
/*  468 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER) && "com.wurmonline.client.GroundItemRenderable"
/*  469 */         .equals(renderable.getClass().getName()))
/*      */       {
/*  471 */         logger.finer("Removing " + renderable + " from cell " + renderable.cell);
/*      */       }
/*      */       
/*  474 */       if (renderable.getModelWrapper() != null && renderable.getModelWrapper().isCollada())
/*      */       {
/*  476 */         if (renderable.getModelWrapper().hasAnimation()) {
/*  477 */           ColladaAnimationHandler.getInstance().addToRemoveSynchQue(renderable);
/*      */         }
/*      */       }
/*  480 */       renderable.cell.removeRenderable(renderable);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateRenderable(CellRenderable renderable) {
/*  490 */     if (renderable.getModelWrapper() != null && renderable.getModelWrapper().isCollada())
/*      */     {
/*  492 */       if (renderable.getModelWrapper().hasAnimation())
/*  493 */         ColladaAnimationHandler.getInstance().addToRemoveSynchQue(renderable); 
/*      */     }
/*  495 */     if (renderable.wantsGameTicks())
/*      */     {
/*  497 */       synchronized (this.tickRenderablesAdd) { this.tickRenderablesAdd.add(renderable); }
/*      */     
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updatePos() {
/*  506 */     int newXPos = WMath.floor(this.world.getPlayerPosX() / 64.0F);
/*  507 */     int newYPos = WMath.floor(this.world.getPlayerPosY() / 64.0F);
/*  508 */     if (newXPos != this.xPos || newYPos != this.yPos)
/*      */     {
/*  510 */       setPos(newXPos, newYPos);
/*      */     }
/*      */     
/*  513 */     for (int x = 0; x < 16; x++) {
/*      */       
/*  515 */       for (int y = 0; y < 16; y++) {
/*      */         
/*  517 */         int xd = x - 8;
/*  518 */         int yd = y - 8;
/*      */         
/*  520 */         boolean isClose = (this.everythingIsClose || (xd >= -1 && xd <= 1 && yd >= -1 && yd <= 1));
/*      */         
/*  522 */         int distance = Math.max(Math.abs(xd), Math.abs(yd));
/*  523 */         int xCellPos = this.xPos + xd;
/*  524 */         int yCellPos = this.yPos + yd;
/*      */         
/*  526 */         Cell surfaceCell = getSurfaceCell(xCellPos, yCellPos);
/*  527 */         surfaceCell.setDistance(distance, isClose);
/*      */         
/*  529 */         Cell caveCell = getCaveCell(xCellPos, yCellPos);
/*  530 */         caveCell.setDistance(distance, isClose);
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
/*      */   public void renderSoftShadows(Queue queue, boolean renderStatic, boolean renderDynamic) {
/*  555 */     for (int i = 0; i < 256; i++) {
/*  556 */       this.surfaceSorted[i].renderSoftShadows(queue, renderStatic, renderDynamic);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void binocularsToggled(boolean enabled) {
/*  566 */     this.everythingIsClose = enabled;
/*  567 */     setPos(this.xPos, this.yPos);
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
/*      */   private synchronized void setPos(int newPosX, int newPosY) {
/*  582 */     int dx = newPosX - this.xPos;
/*  583 */     int dy = newPosY - this.yPos;
/*      */     
/*  585 */     this.xPos = newPosX;
/*  586 */     this.yPos = newPosY;
/*      */     
/*  588 */     int halfGrid = 8;
/*      */     
/*  590 */     int firstCellX = this.xPos - 8;
/*  591 */     int lastCellX = firstCellX + 16;
/*      */     
/*  593 */     int firstCellY = this.yPos - 8;
/*  594 */     int lastCellY = firstCellY + 16;
/*      */     
/*  596 */     int surfaceReassignCount = 0;
/*  597 */     int caveReassignCount = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     int x;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  610 */     for (x = 0; x < 16; x++) {
/*      */       
/*  612 */       for (int y = 0; y < 16; y++) {
/*      */         
/*  614 */         this.surfaceCellsArrange[x][y] = null;
/*  615 */         this.caveCellsArrange[x][y] = null;
/*      */       } 
/*      */     } 
/*      */     
/*  619 */     for (x = 0; x < 16; x++) {
/*      */       
/*  621 */       for (int y = 0; y < 16; y++) {
/*      */         
/*  623 */         SurfaceCell surfaceCell = this.surfaceCells[x][y];
/*  624 */         int surfaceX = surfaceCell.getXPos();
/*  625 */         int surfaceY = surfaceCell.getYPos();
/*      */         
/*  627 */         if (surfaceX < firstCellX || surfaceX >= lastCellX || surfaceY < firstCellY || surfaceY >= lastCellY) {
/*      */           
/*  629 */           this.surfaceSorted[surfaceReassignCount++] = surfaceCell;
/*      */ 
/*      */         
/*      */         }
/*  633 */         else if (this.surfaceCellsArrange[surfaceX & 0xF][surfaceY & 0xF] != null) {
/*  634 */           this.surfaceSorted[surfaceReassignCount++] = surfaceCell;
/*      */         } else {
/*  636 */           this.surfaceCellsArrange[surfaceX & 0xF][surfaceY & 0xF] = surfaceCell;
/*      */         } 
/*      */         
/*  639 */         CaveCell caveCell = this.caveCells[x][y];
/*  640 */         int caveX = caveCell.getXPos();
/*  641 */         int caveY = caveCell.getYPos();
/*      */         
/*  643 */         if (caveX < firstCellX || caveX >= lastCellX || caveY < firstCellY || caveY >= lastCellY) {
/*      */           
/*  645 */           this.caveSorted[caveReassignCount++] = caveCell;
/*      */ 
/*      */         
/*      */         }
/*  649 */         else if (this.caveCellsArrange[caveX & 0xF][caveY & 0xF] != null) {
/*  650 */           this.caveSorted[caveReassignCount++] = caveCell;
/*      */         } else {
/*  652 */           this.caveCellsArrange[caveX & 0xF][caveY & 0xF] = caveCell;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  657 */     for (int xpos = firstCellX; xpos < lastCellX; xpos++) {
/*      */       
/*  659 */       for (int ypos = firstCellY; ypos < lastCellY; ypos++) {
/*      */         
/*  661 */         int j = xpos & 0xF;
/*  662 */         int y = ypos & 0xF;
/*      */         
/*  664 */         if (this.surfaceCellsArrange[j][y] == null) {
/*      */           
/*  666 */           this.surfaceCells[j][y] = this.surfaceSorted[--surfaceReassignCount];
/*  667 */           this.surfaceCells[j][y].reassignTo(xpos, ypos, this.limbo);
/*      */         }
/*      */         else {
/*      */           
/*  671 */           this.surfaceCells[j][y] = this.surfaceCellsArrange[j][y];
/*      */         } 
/*      */         
/*  674 */         if (this.caveCellsArrange[j][y] == null) {
/*      */           
/*  676 */           this.caveCells[j][y] = this.caveSorted[--caveReassignCount];
/*  677 */           this.caveCells[j][y].reassignTo(xpos, ypos, this.limbo);
/*      */         }
/*      */         else {
/*      */           
/*  681 */           this.caveCells[j][y] = this.caveCellsArrange[j][y];
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  686 */     int cellCount = 0;
/*  687 */     for (int i = 0; i < 16; i++) {
/*      */       
/*  689 */       for (int y = 0; y < 16; y++, cellCount++) {
/*      */         
/*  691 */         this.surfaceSorted[cellCount] = this.surfaceCells[i][y];
/*  692 */         this.caveSorted[cellCount] = this.caveCells[i][y];
/*      */       } 
/*      */     } 
/*      */     
/*  696 */     this.limbo.dump(this);
/*      */     
/*  698 */     Arrays.sort((Cell[])this.surfaceSorted, this.cellComparator);
/*  699 */     Arrays.sort((Cell[])this.caveSorted, this.cellComparator);
/*      */     
/*  701 */     tick();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell findCell(float x, float y, int layer) {
/*  710 */     int xCellPos = WMath.floor(x / 64.0F);
/*  711 */     int yCellPos = WMath.floor(y / 64.0F);
/*      */     
/*  713 */     if (layer >= 0) {
/*      */       
/*  715 */       Cell potentialCell = getSurfaceCell(xCellPos, yCellPos);
/*  716 */       if (potentialCell.isAt(xCellPos, yCellPos)) {
/*  717 */         return potentialCell;
/*      */       }
/*      */     } else {
/*      */       
/*  721 */       Cell potentialCell = getCaveCell(xCellPos, yCellPos);
/*  722 */       if (potentialCell.isAt(xCellPos, yCellPos)) {
/*  723 */         return potentialCell;
/*      */       }
/*      */     } 
/*  726 */     return this.limbo;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell findCellFromTile(int tilex, int tiley, int layer) {
/*  731 */     return findCell((tilex * 4), (tiley * 4), layer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAllDirty() {
/*  739 */     for (int i = 0; i < 256; i++) {
/*      */       
/*  741 */       this.surfaceSorted[i].setDirty(true);
/*  742 */       this.caveSorted[i].setDirty(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playerMoved() {
/*  752 */     if (this.world.getPlayer().getSpeed() < 0.2D) {
/*      */       
/*  754 */       this.playerPositionChanged = true;
/*  755 */       this.playerPositionChanges = 0;
/*      */     }
/*      */     else {
/*      */       
/*  759 */       this.playerPositionChanges++;
/*  760 */       if (this.playerPositionChanges > 5) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  766 */         this.playerPositionChanges = 0;
/*  767 */         this.playerPositionChanged = true;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged, boolean rowsReceived) {
/*  776 */     for (int i = 0; i < 256; i++)
/*      */     {
/*  778 */       this.surfaceSorted[i].terrainUpdated(x0, y0, x1, y1, heightsChanged);
/*      */     }
/*  780 */     this.world.getPlayer().setAwaitingTiles(rowsReceived);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void caveChanged(int x0, int y0, int x1, int y1, boolean heightsChanged) {
/*  786 */     for (int i = 0; i < 256; i++)
/*      */     {
/*  788 */       this.caveSorted[i].terrainUpdated(x0, y0, x1, y1, heightsChanged);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(Queue queue) {
/*  798 */     Frustum frustum = queue.getFrustum();
/*      */     
/*  800 */     if (frustum.surfaceVisible) {
/*      */       
/*  802 */       ColorPicker.pushName(0);
/*  803 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  805 */         this.surfaceSorted[i].pick(queue);
/*      */       }
/*  807 */       ColorPicker.popName();
/*      */     } 
/*      */     
/*  810 */     if (frustum.cavesVisible) {
/*      */       
/*  812 */       ColorPicker.pushName(1);
/*  813 */       for (int i = 0; i < 256; i++)
/*      */       {
/*  815 */         this.caveSorted[i].pick(queue);
/*      */       }
/*  817 */       ColorPicker.popName();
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
/*      */   public PickableUnit getPickedObject(HitNamesData hitNames) {
/*  829 */     int layer = hitNames.next();
/*  830 */     int x = hitNames.next();
/*  831 */     int y = hitNames.next();
/*  832 */     if (layer == 0)
/*  833 */       return getSurfaceCell(x, y).getPickedObject(hitNames); 
/*  834 */     return getCaveCell(x, y).getPickedObject(hitNames);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  839 */     updatePos();
/*      */     
/*  841 */     for (int i = 0; i < 256; i++) {
/*      */       
/*  843 */       this.surfaceSorted[i].tick();
/*  844 */       this.caveSorted[i].tick();
/*      */     } 
/*      */     
/*  847 */     if (this.ghostModeAll) {
/*      */       
/*  849 */       for (CellRenderable renderable : this.tickRenderables) {
/*      */         
/*  851 */         if (renderable instanceof PlayerCellRenderable)
/*  852 */           ghostModePlayer((PlayerCellRenderable)renderable); 
/*      */       } 
/*  854 */       this.ghostModeAll = false;
/*      */     } 
/*      */     
/*  857 */     if (this.cleanupPending && this.world.getWurmTime() > this.cleanupTime)
/*      */     {
/*      */ 
/*      */       
/*  861 */       this.cleanupPending = false;
/*      */     }
/*      */     
/*  864 */     for (CellRenderable ticker : this.tickRenderablesRemove)
/*      */     {
/*  866 */       this.tickRenderables.remove(ticker);
/*      */     }
/*  868 */     this.tickRenderablesRemove.clear();
/*      */     
/*  870 */     for (CellRenderable ticker : this.tickRenderablesAdd) {
/*      */       
/*  872 */       if (this.ghostMode)
/*      */       {
/*  874 */         if (ticker instanceof PlayerCellRenderable)
/*  875 */           ghostModePlayer((PlayerCellRenderable)ticker); 
/*      */       }
/*  877 */       this.tickRenderables.add(ticker);
/*      */     } 
/*  879 */     this.tickRenderablesAdd.clear();
/*      */     
/*  881 */     for (CellRenderable ticker : this.tickRenderables) {
/*  882 */       ticker.gameTick();
/*      */     }
/*      */     
/*  885 */     SeasonManager seasonManager = this.world.getSeasonManager();
/*  886 */     if (TreePosition.treeTexture == null && seasonManager.isInitialized()) {
/*      */       
/*  888 */       String seasonApp = seasonManager.getSeasonAppendix();
/*  889 */       TreePosition.treeTexture = ResourceTextureLoader.getTexture("img.terrain.treemap" + seasonApp);
/*      */     } 
/*      */     
/*  892 */     if (TreePosition.bushTexture == null && seasonManager.isInitialized()) {
/*      */       
/*  894 */       String seasonApp = seasonManager.getSeasonAppendix();
/*  895 */       TreePosition.bushTexture = ResourceTextureLoader.getTexture("img.terrain.bushmap" + seasonApp);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickAnimations() {
/*  901 */     for (CellRenderable ticker : this.tickRenderables) {
/*  902 */       ticker.animTick();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void prepareRender() {
/*  908 */     for (SurfaceCell cell : this.surfaceSorted) {
/*      */       
/*  910 */       cell.prepareRender();
/*      */       
/*  912 */       if (cell.wantsOcclusionCulling()) {
/*  913 */         cell.performOcclusionCheck();
/*      */       }
/*      */     } 
/*  916 */     for (CaveCell cell : this.caveSorted)
/*      */     {
/*  918 */       cell.prepareRender();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addStructure(StructureData structure) {
/*  929 */     if (structure.wantsGameTicks())
/*      */     {
/*  931 */       synchronized (this.tickRenderablesAdd) { this.tickRenderablesAdd.add(structure); }
/*      */        } 
/*  933 */     Cell cell = findCell(structure.getXPos(), structure.getYPos(), structure.getLayer());
/*      */     
/*  935 */     cell.addStructure(structure);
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
/*      */   public void removeStructure(StructureData structure) {
/*  948 */     if (structure == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  954 */     if (structure.wantsGameTicks())
/*      */     {
/*  956 */       this.tickRenderables.remove(structure);
/*      */     }
/*      */     
/*  959 */     if (structure.cell != null)
/*      */     {
/*  961 */       structure.cell.removeStructure(structure);
/*      */     }
/*      */     
/*  964 */     if (structure.getModelWrapper() != null)
/*      */     {
/*  966 */       if (structure.getModelWrapper().isCollada())
/*      */       {
/*  968 */         if (structure.getModelWrapper().hasAnimation()) {
/*  969 */           ColladaAnimationHandler.getInstance().addToRemoveSynchQue((CellRenderable)structure);
/*      */         }
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public StructureData getStructureAt(int tilex, int tiley, int layer) {
/*  976 */     Cell cell = findCell((tilex * 4), (tiley * 4), layer);
/*  977 */     for (StructureData sd : cell.staticStructures) {
/*      */       
/*  979 */       if (sd.getTileX() == tilex && sd.getTileY() == tiley)
/*      */       {
/*  981 */         return sd;
/*      */       }
/*      */     } 
/*  984 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public BridgePartData getBridgePartAt(int tilex, int tiley, int layer) {
/*  989 */     Cell cell = findCell((tilex * 4), (tiley * 4), layer);
/*  990 */     return cell.getBridgeAtSurfaceAt(tilex, tiley);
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
/*      */   public boolean isHouseAt(int tilex, int tiley) {
/* 1002 */     Cell cell = findCell((tilex * 4), (tiley * 4), 0);
/* 1003 */     return cell.containsHouseAt(tilex, tiley);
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
/*      */   public boolean isHouseFloorAtSurfaceAt(int tilex, int tiley) {
/* 1015 */     Cell cell = findCell((tilex * 4), (tiley * 4), 0);
/* 1016 */     return cell.containsHouseFloorAtSurfaceAt(tilex, tiley);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/* 1024 */     this.limbo.clear();
/* 1025 */     this.tickRenderables.clear();
/*      */     
/* 1027 */     for (int i = 0; i < 256; i++) {
/*      */       
/* 1029 */       this.surfaceSorted[i].clear();
/* 1030 */       this.caveSorted[i].clear();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private float fastRenderableDist(CellRenderable renderable) {
/* 1036 */     float xp = this.world.getPlayerPosX();
/* 1037 */     float yp = this.world.getPlayerPosY();
/* 1038 */     float xr = renderable.getXPos();
/* 1039 */     float yr = renderable.getYPos();
/* 1040 */     return (float)Math.sqrt(((xp - xr) * (xp - xr))) + (yp - yr) * (yp - yr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void requestCleanup() {
/* 1051 */     int timeOffset = 32;
/* 1052 */     this.cleanupPending = true;
/* 1053 */     this.cleanupTime = this.world.getWurmTime() + 32L;
/*      */   }
/*      */ 
/*      */   
/*      */   public void doCleanup() {
/* 1058 */     synchronized (this.tickRenderablesRemove) {
/*      */       
/* 1060 */       for (CellRenderable ticker : this.tickRenderables) {
/*      */         
/* 1062 */         if ((ticker.cell == null || ticker.cell == this.limbo) && fastRenderableDist(ticker) > 1500.0F) {
/*      */           
/* 1064 */           if (ticker == this.world.getPlayer().getPlayerBody()) {
/*      */             continue;
/*      */           }
/* 1067 */           this.tickRenderablesRemove.add(ticker);
/*      */           
/* 1069 */           if (ticker.cell == this.limbo)
/*      */           {
/* 1071 */             if (ticker instanceof StructureData) {
/* 1072 */               this.limbo.removeStructure((StructureData)ticker);
/*      */             } else {
/* 1074 */               this.limbo.removeRenderable(ticker);
/*      */             }  } 
/* 1076 */           if (ticker.getModelWrapper() != null)
/*      */           {
/* 1078 */             if (ticker.getModelWrapper().isCollada())
/*      */             {
/* 1080 */               if (ticker.getModelWrapper().hasAnimation())
/* 1081 */                 ColladaAnimationHandler.getInstance().addToRemoveSynchQue(ticker); 
/*      */             }
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/* 1087 */     this.limbo.doCleanup();
/*      */   }
/*      */ 
/*      */   
/*      */   public void layerChanged(CellRenderable renderable) {
/* 1092 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/* 1093 */       logger.entering(getClass().getName(), "layerChanged", renderable);
/*      */     }
/* 1095 */     if (renderable.cell != null)
/*      */     {
/* 1097 */       renderable.cell.removeRenderable(renderable);
/*      */     }
/*      */     
/* 1100 */     Cell cell = findCell(renderable.getXPos(), renderable.getYPos(), renderable.getLayer());
/* 1101 */     cell.addRenderable(renderable);
/* 1102 */     renderable.layerChanged();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setGhostMode(boolean ghostMode) {
/* 1111 */     this.ghostMode = ghostMode;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAllPlayersInGhostMode() {
/* 1116 */     this.ghostModeAll = true;
/*      */   }
/*      */ 
/*      */   
/*      */   private void ghostModePlayer(PlayerCellRenderable renderable) {
/* 1121 */     renderable.addEffect((byte)2, (byte)0, (byte)1, (byte)0, (byte)0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addGhostMode(CellRenderable renderable) {
/* 1130 */     if (this.ghostMode)
/*      */     {
/* 1132 */       if (renderable != null)
/*      */       {
/* 1134 */         if (renderable instanceof PlayerCellRenderable)
/*      */         {
/* 1136 */           ((PlayerCellRenderable)renderable).addEffect((byte)2, (byte)0, (byte)1, (byte)0, (byte)0);
/*      */         }
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public void reloadItemColors() {
/* 1143 */     for (SurfaceCell[] cells : this.surfaceCells) {
/* 1144 */       for (SurfaceCell cell : cells) {
/* 1145 */         for (CellRenderable rend : cell.mobileRenderables) {
/* 1146 */           if (rend instanceof MobileModelRenderable)
/* 1147 */             ((MobileModelRenderable)rend).loadMaterialColor(); 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   } public void refresh() {
/* 1152 */     for (int i = 0; i < 256; i++) {
/*      */       
/* 1154 */       this.surfaceSorted[i].refresh();
/* 1155 */       this.caveSorted[i].refresh();
/* 1156 */       this.limbo.refresh();
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\CellRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */