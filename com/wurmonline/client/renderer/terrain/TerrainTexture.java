/*      */ package com.wurmonline.client.renderer.terrain;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.TerrainDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.job.JobCompletionCallback;
/*      */ import com.wurmonline.client.job.JobManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.Offscreen;
/*      */ import com.wurmonline.client.renderer.backend.Pipeline;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.Target;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.shaders.Program;
/*      */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import org.lwjgl.BufferUtils;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class TerrainTexture
/*      */   implements Job, JobCompletionCallback
/*      */ {
/*      */   private static final int MAX_VERTEX_BUFFER_SIZE = 240;
/*   52 */   static final boolean[] noTransitionTable = new boolean[256];
/*      */ 
/*      */   
/*      */   private final TerrainLod terrainLod;
/*      */ 
/*      */   
/*      */   private final TerrainDataBuffer terrainBuffer;
/*      */ 
/*      */   
/*      */   private final World world;
/*      */ 
/*      */   
/*      */   private final int xx;
/*      */ 
/*      */   
/*      */   private final int yy;
/*      */ 
/*      */   
/*      */   private static int textureSize;
/*      */ 
/*      */   
/*      */   private Offscreen offscreen;
/*      */ 
/*      */   
/*      */   private Offscreen normalMap;
/*      */ 
/*      */   
/*      */   private final TerrainPlaceholderTexture placeholderTexture;
/*      */ 
/*      */   
/*      */   private Pipeline pipelineTexture;
/*      */ 
/*      */   
/*      */   private Pipeline pipelineNormalMap;
/*      */ 
/*      */   
/*      */   private Queue queueTexture;
/*      */ 
/*      */   
/*      */   private Queue queueNormalMap;
/*      */ 
/*      */   
/*      */   private Matrix projectionMatrix;
/*      */ 
/*      */   
/*      */   private volatile int jobToken;
/*      */ 
/*      */   
/*      */   private volatile boolean jobDone;
/*      */ 
/*      */   
/*      */   private static final int maxTriangleCountIndexed = 120;
/*      */ 
/*      */   
/*      */   private static final int maxTriangleCountNonIndexed = 80;
/*      */ 
/*      */   
/*      */   private static final int maxQuadCountNonIndexed = 60;
/*      */ 
/*      */   
/*      */   private Primitive primitiveBase;
/*      */ 
/*      */   
/*      */   private Primitive primitiveCurrent;
/*      */ 
/*      */   
/*      */   private Primitive primitiveCurrentAlpha;
/*      */ 
/*      */   
/*      */   private Primitive primitiveCurrentNonIndexed;
/*      */ 
/*      */   
/*      */   private final List<Primitive> primitivesPending;
/*      */ 
/*      */   
/*      */   private final List<Primitive> primitivesPendingAlpha;
/*      */ 
/*      */   
/*      */   private final List<Primitive> primitivesPendingNonIndexed;
/*      */ 
/*      */   
/*      */   private final List<Primitive> primitivesPendingTransition;
/*      */ 
/*      */   
/*      */   private final List<Primitive> primitivesDoneTransition;
/*      */ 
/*      */   
/*      */   private final Primitive primitiveOld;
/*      */ 
/*      */   
/*      */   private final float[] vertex;
/*      */ 
/*      */   
/*      */   private final float[][] transVertex;
/*      */ 
/*      */   
/*      */   private final Texture[] transTextures;
/*      */ 
/*      */   
/*      */   private final TilePropertiesXml.TileProperties[] transProperties;
/*      */ 
/*      */   
/*      */   private int xLodStart;
/*      */ 
/*      */   
/*      */   private int yLodStart;
/*      */ 
/*      */   
/*      */   private int dxLast;
/*      */ 
/*      */   
/*      */   private int dyLast;
/*      */ 
/*      */   
/*      */   private final int texLodSize;
/*      */   
/*      */   private final boolean isDistant;
/*      */   
/*      */   private boolean dirty;
/*      */   
/*      */   private int xDirty0;
/*      */   
/*      */   private int yDirty0;
/*      */   
/*      */   private int xDirty1;
/*      */   
/*      */   private int yDirty1;
/*      */   
/*      */   private boolean forceFull;
/*      */   
/*      */   private final int tileWidth;
/*      */   
/*      */   private final int tileSpan;
/*      */   
/*      */   private final int blockWidth;
/*      */   
/*      */   private final Matrix modelMatrix;
/*      */   
/*      */   private static final List<TerrainTexture> pendingRender;
/*      */   
/*  192 */   private static final TerrainTexture[] current = new TerrainTexture[8];
/*      */   
/*      */   private static int maxParallellJobs;
/*      */   
/*      */   private static Offscreen pendingOffscreen;
/*      */   
/*      */   private static Offscreen pendingNormalMap;
/*      */   
/*      */   private static boolean createIbo = true;
/*      */   
/*      */   private static IndexBuffer iboGlobal;
/*      */   
/*      */   private static Object vertexBufferLists;
/*      */   
/*      */   private static List<VertexBuffer> vertexBufferPending;
/*      */   
/*      */   private static List<VertexBuffer> vertexBufferUsed;
/*      */   
/*      */   private static List<ProgramBindings> bindingsPending;
/*      */   private static List<ProgramBindings> bindingsUsed;
/*      */   private static List<FloatBuffer> uniformsPending;
/*      */   private static List<FloatBuffer> uniformsUsed;
/*  214 */   private static String[] textureNames = new String[256];
/*      */   
/*  216 */   private static Texture[] textures = new Texture[256];
/*  217 */   private static Texture[] normalMaps = new Texture[256];
/*  218 */   private static TilePropertiesXml.TileProperties[] properties = new TilePropertiesXml.TileProperties[256]; private static Program blendProgram; private static ProgramBindings blendBindings; private static Program tileProgram; private static ProgramBindings tileBindings; private final int[] tempTiles;
/*      */   private static int maxPrimitives;
/*  220 */   private static HashMap<Texture, Texture> textureNormalmap = new HashMap<>();
/*      */   TerrainTexture(TerrainLod terrainLod, int xx, int yy, int texSize, TerrainDataBuffer terrainBuffer, boolean lodIsDistant, World world) { noTransitionTable[Tiles.Tile.TILE_HOLE.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_PLANKS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_PLANKS_TARRED.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_STONE_SLABS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_COBBLESTONE.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_COBBLESTONE_ROUND.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_COBBLESTONE_ROUGH.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_MARBLE_SLABS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_MARBLE_BRICKS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_SLATE_SLABS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_SLATE_BRICKS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_SANDSTONE_SLABS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_SANDSTONE_BRICKS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_POTTERY_BRICKS.getIntId()] = true; noTransitionTable[Tiles.Tile.TILE_GRAVEL.getIntId()] = true; for (int i = 0; i < 256; i++) { if (Tiles.isVisibleMineDoor(i))
/*      */         noTransitionTable[i] = true;  }
/*      */      this.vertex = new float[9]; this.transVertex = new float[4][9]; this.transTextures = new Texture[4]; this.transProperties = new TilePropertiesXml.TileProperties[4]; this.tempTiles = new int[8]; this.terrainLod = terrainLod; this.terrainBuffer = terrainBuffer; this.world = world; this.xx = xx; this.yy = yy; this.texLodSize = texSize; this.modelMatrix = new Matrix(); this.offscreen = new Offscreen(); if (pendingOffscreen == null)
/*      */       pendingOffscreen = new Offscreen();  this.isDistant = lodIsDistant; this.pipelineTexture = new Pipeline(null); this.queueTexture = new Queue(512, true); if (useNormalMaps()) { this.pipelineNormalMap = new Pipeline(null); this.queueNormalMap = new Queue(512, true); this.pipelineNormalMap.addQueue(10, this.queueNormalMap); this.normalMap = new Offscreen(); if (pendingNormalMap == null)
/*      */         pendingNormalMap = new Offscreen();  }
/*      */      this.jobToken = -1; this.jobDone = true; this.placeholderTexture = new TerrainPlaceholderTexture(); this.pipelineTexture.addQueue(10, this.queueTexture); this.projectionMatrix = new Matrix(); this.primitivesPending = new ArrayList<>(); this.primitivesPendingAlpha = new ArrayList<>(); this.primitivesPendingNonIndexed = new ArrayList<>(); this.primitivesPendingTransition = new ArrayList<>(); this.primitivesDoneTransition = new ArrayList<>(); this.tileWidth = 16; int requiredTileSpan = terrainBuffer.getStepSize(); if (createIbo) { createIbo = false; iboGlobal = IndexBuffer.create(360, false, true); IntBuffer idata = iboGlobal.lock(); for (int j = 0; j < 60; j++) { idata.put(j * 4); idata.put(j * 4 + 1); idata.put(j * 4 + 2); idata.put(j * 4 + 2); idata.put(j * 4 + 1); idata.put(j * 4 + 3); }
/*      */        iboGlobal.unlock(); }
/*      */      this.primitiveBase = new Primitive(); this.primitiveBase.type = Primitive.Type.TRIANGLES; this.primitiveBase.offset = 0; this.primitiveBase.num = 0; this.primitiveBase.depthtest = Primitive.TestFunc.ALWAYS; this.primitiveBase.depthwrite = false; this.primitiveBase.index = iboGlobal; this.primitiveBase.statesort = 1; this.primitiveBase.blendmode = Primitive.BlendMode.OPAQUE; this.primitiveOld = new Primitive(); this.primitiveOld.type = Primitive.Type.TRIANGLESTRIP; this.primitiveOld.offset = 0; this.primitiveOld.num = 2; this.primitiveOld.depthtest = Primitive.TestFunc.ALWAYS; this.primitiveOld.depthwrite = false; this.primitiveOld.vertex = VertexBuffer.create(VertexBuffer.Usage.TERRAIN, 4, true, false, false, false, false, 2, 0, true, false); this.primitiveOld.statesort = 1; this.primitiveOld.blendmode = Primitive.BlendMode.OPAQUE; this.tileSpan = requiredTileSpan; this.blockWidth = this.tileWidth * this.tileSpan; this.forceFull = true; maxParallellJobs = JobManager.getInstance().getNumWorkers() - 2; if (maxParallellJobs > current.length)
/*      */       maxParallellJobs = current.length;  if (maxParallellJobs < 1)
/*      */       maxParallellJobs = 1;  }
/*      */   public static void swapBuffers() { synchronized (vertexBufferLists) { vertexBufferPending.addAll(vertexBufferUsed); vertexBufferUsed.clear(); bindingsPending.addAll(bindingsUsed); bindingsUsed.clear(); uniformsPending.addAll(uniformsUsed); uniformsUsed.clear(); }
/*  232 */      } static { textureSize = 0;
/*  233 */     pendingRender = new ArrayList<>();
/*  234 */     pendingOffscreen = null;
/*  235 */     pendingNormalMap = null;
/*  236 */     vertexBufferLists = new Object();
/*  237 */     vertexBufferPending = new ArrayList<>();
/*  238 */     vertexBufferUsed = new ArrayList<>();
/*      */     
/*  240 */     bindingsPending = new ArrayList<>();
/*  241 */     bindingsUsed = new ArrayList<>();
/*      */     
/*  243 */     uniformsPending = new ArrayList<>();
/*  244 */     uniformsUsed = new ArrayList<>();
/*      */     
/*  246 */     blendProgram = Program.load("program.tileblend");
/*  247 */     tileProgram = Program.load("program.tile");
/*  248 */     if (blendProgram != null) {
/*      */       
/*  250 */       blendBindings = new ProgramBindings();
/*  251 */       blendBindings.bindUniformSampler(blendProgram.getUniformByName("tex0").getLocation(), 0);
/*  252 */       blendBindings.bindUniformSampler(blendProgram.getUniformByName("tex1").getLocation(), 1);
/*  253 */       blendBindings.bindUniformSampler(blendProgram.getUniformByName("tex2").getLocation(), 2);
/*  254 */       blendBindings.bindUniformSampler(blendProgram.getUniformByName("tex3").getLocation(), 3);
/*      */     } 
/*  256 */     if (tileProgram != null) {
/*      */       
/*  258 */       tileBindings = new ProgramBindings();
/*  259 */       tileBindings.bindUniformSampler(tileProgram.getUniformByName("tex0").getLocation(), 0);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  577 */     maxPrimitives = 0; } public void delete() { setupTexture(0); }
/*      */   public void setupTexture(int newTextureSize) { int oldTextureSize = textureSize; if (newTextureSize != textureSize || this.offscreen.getWidth() != textureSize) { this.offscreen.init(newTextureSize, newTextureSize, false, true, true, false, true); if (useNormalMaps()) this.normalMap.init(newTextureSize, newTextureSize, false, true, true, true, true);  textureSize = this.offscreen.getWidth(); refresh(); if (oldTextureSize != textureSize) if (Options.SHOW_MODEL_LOADING) System.out.println("Now using terrain offscreen " + this.offscreen + " size " + textureSize);   }  if (pendingOffscreen.getWidth() != textureSize) { pendingOffscreen.init(textureSize, textureSize, false, true, true, false, true); if (useNormalMaps())
/*      */         pendingNormalMap.init(textureSize, textureSize, false, true, true, true, true);  }  }
/*  580 */   public final void finalizeTexture(boolean force) { if (this.jobToken < 0) {
/*      */       return;
/*      */     }
/*  583 */     if (!force && !this.jobDone) {
/*      */       return;
/*      */     }
/*  586 */     while (!this.jobDone) {
/*  587 */       JobManager.getInstance().yield();
/*      */     }
/*  589 */     this.jobToken = -1;
/*      */     
/*  591 */     Object textureDebugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE);
/*  592 */     Object flushDebugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_FLUSH);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  597 */     Offscreen prevOffscreen = this.offscreen;
/*  598 */     this.offscreen = pendingOffscreen;
/*      */     
/*  600 */     this.pipelineTexture.setTarget((Target)this.offscreen);
/*  601 */     this.pipelineTexture.setViewport(0, 0, this.offscreen.getWidth(), this.offscreen.getHeight());
/*      */ 
/*      */     
/*  604 */     Primitive[] queue = this.queueTexture.getQueue();
/*  605 */     int queueCount = this.queueTexture.getQueueCount();
/*      */     
/*  607 */     int blending = 0;
/*  608 */     int noblend = 0;
/*  609 */     for (int ip = 0; ip < queueCount; ip++) {
/*      */       
/*  611 */       Primitive p = queue[ip];
/*  612 */       if (p.texture[0] == this.placeholderTexture) {
/*  613 */         p.texture[0] = prevOffscreen.getTexture();
/*  614 */       } else if (p.texture[0] != null) {
/*  615 */         p.texture[0].reinit();
/*      */       } 
/*  617 */       if (p.texture[2] == null) {
/*      */         
/*  619 */         p.texture[3] = null;
/*  620 */         noblend++;
/*      */       }
/*      */       else {
/*      */         
/*  624 */         blending++;
/*      */       } 
/*      */     } 
/*  627 */     maxPrimitives = (queueCount > maxPrimitives) ? queueCount : maxPrimitives;
/*  628 */     if (!this.pipelineTexture.flush()) {
/*      */       
/*  630 */       textureSize = -1;
/*  631 */       this.forceFull = true;
/*      */     } 
/*      */     
/*  634 */     this.queueTexture.clear();
/*      */     
/*  636 */     if (useNormalMaps()) {
/*      */       
/*  638 */       Offscreen prevNormalMap = this.normalMap;
/*  639 */       this.normalMap = pendingNormalMap;
/*  640 */       this.pipelineNormalMap.setTarget((Target)this.normalMap);
/*  641 */       this.pipelineNormalMap.setViewport(0, 0, this.normalMap.getWidth(), this.normalMap.getHeight());
/*      */       
/*  643 */       queue = this.queueNormalMap.getQueue();
/*  644 */       queueCount = this.queueNormalMap.getQueueCount();
/*  645 */       for (int j = 0; j < queueCount; j++) {
/*      */         
/*  647 */         Primitive p = queue[j];
/*  648 */         if (p.texture[0] == this.placeholderTexture) {
/*  649 */           p.texture[0] = prevNormalMap.getTexture();
/*  650 */         } else if (p.texture[0] != null) {
/*  651 */           p.texture[0].reinit();
/*      */         } 
/*      */       } 
/*      */       
/*  655 */       this.pipelineNormalMap.flush();
/*  656 */       this.queueNormalMap.clear();
/*      */       
/*  658 */       pendingNormalMap = prevNormalMap;
/*      */     } 
/*      */ 
/*      */     
/*  662 */     pendingOffscreen = prevOffscreen;
/*      */     
/*  664 */     for (int i = 0; i < maxParallellJobs; i++) {
/*      */       
/*  666 */       if (current[i] == this) {
/*  667 */         current[i] = null;
/*      */       }
/*      */     } 
/*  670 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_FLUSH, flushDebugToken);
/*  671 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE, textureDebugToken);
/*      */     
/*  673 */     processPending(); } public final boolean renderTexture(Frustum mainFrustum, Frustum reflectionFrustum) { boolean wasRendered = false; int x0 = this.terrainLod.xLodStart + this.xx * this.texLodSize; int y0 = this.terrainLod.yLodStart + this.yy * this.texLodSize; int x1 = x0 + this.texLodSize; int y1 = y0 + this.texLodSize; if ((mainFrustum.surfaceVisible && this.terrainLod.isVisible(mainFrustum, this.xx, this.yy)) || (reflectionFrustum.surfaceVisible && this.terrainLod.isVisible(reflectionFrustum, this.xx, this.yy))) { if (x0 != this.xLodStart || y0 != this.yLodStart || this.dirty || this.forceFull)
/*      */         queueForRendering(this);  wasRendered = true; }  return wasRendered; }
/*      */   private static void queueForRendering(TerrainTexture texture) { if (pendingRender.contains(texture))
/*      */       return;  pendingRender.add(texture); }
/*      */   public static boolean processPending() { boolean hasCurrent = false; for (int i = 0; i < maxParallellJobs; i++) { if (current[i] != null)
/*      */         hasCurrent = true;  }  while (pendingRender.size() > 0) { int free = -1; for (int j = 0; j < maxParallellJobs; j++) { if (current[j] == null) { free = j; break; }  hasCurrent = true; }
/*      */        if (free < 0)
/*      */         break;  TerrainTexture texture = pendingRender.get(0); pendingRender.remove(0); current[free] = texture; texture.doRender(); hasCurrent = true; }
/*      */      return (hasCurrent || pendingRender.size() > 0); }
/*      */   private void doRender() { int x0 = this.terrainLod.xLodStart + this.xx * this.texLodSize; int y0 = this.terrainLod.yLodStart + this.yy * this.texLodSize; this.dxLast = x0 - this.xLodStart; this.dyLast = y0 - this.yLodStart; this.xLodStart = x0; this.yLodStart = y0; this.queueTexture.setProjectionMatrix(this.projectionMatrix.orthoProjection(0.0F, 1.0F, 1.0F, 0.0F, -1.0F, 1.0F)); this.queueTexture.setViewMatrix(Matrix.staticIdentity()); this.queueTexture.setBackfaceCulling(false); if (useNormalMaps()) { this.queueNormalMap.setProjectionMatrix(this.queueTexture.getProjectionMatrix()); this.queueNormalMap.setViewMatrix(this.queueTexture.getViewMatrix()); this.queueNormalMap.setBackfaceCulling(false); }
/*      */      if (this.jobToken >= 0)
/*      */       throw GameCrashedException.forFailure("Terrain texture still pending when rendered");  this.jobDone = false; this.jobToken = JobManager.getInstance().nextToken(); JobManager.getInstance().schedule(this.jobToken, this, this.queueTexture, this); }
/*  685 */   public void execute(Object arg) { Queue queue = (Queue)arg;
/*      */     
/*  687 */     Object textureDebugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE);
/*  688 */     Object queueDebugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_QUEUE);
/*      */     
/*  690 */     float vScale = 1.0F / this.texLodSize;
/*  691 */     this.modelMatrix.identity().scaleAndTranslate2D(-(this.xLodStart) * vScale, -(this.yLodStart) * vScale, vScale, vScale);
/*      */ 
/*      */     
/*  694 */     boolean fullRender = (this.forceFull || this.dxLast >= this.texLodSize || this.dxLast <= -this.texLodSize || this.dyLast >= this.texLodSize || this.dxLast <= -this.texLodSize);
/*  695 */     this.forceFull = false;
/*      */     
/*  697 */     if (!fullRender) {
/*      */       
/*  699 */       int xDirtyStart = Math.max(0, this.xDirty0 * this.tileWidth - this.xLodStart);
/*  700 */       int yDirtyStart = Math.max(0, this.yDirty0 * this.tileWidth - this.yLodStart);
/*  701 */       int xDirtyEnd = Math.min(this.texLodSize, this.xDirty1 * this.tileWidth - this.xLodStart);
/*  702 */       int yDirtyEnd = Math.min(this.texLodSize, this.yDirty1 * this.tileWidth - this.yLodStart);
/*      */ 
/*      */       
/*  705 */       if (2 + Math.abs(this.dxLast) + 2 + Math.abs(this.dyLast) + (this.dirty ? (2 + xDirtyEnd - xDirtyStart + 2 + yDirtyEnd + yDirtyStart) : 0) >= this.texLodSize / 2) {
/*  706 */         fullRender = true;
/*      */       }
/*      */     } 
/*      */     
/*  710 */     if (fullRender) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  715 */       renderNewTexture(queue, 0, 0, this.texLodSize, this.texLodSize);
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/*  723 */       renderOldTexture(queue, this.dxLast, this.dyLast);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  728 */       int xTop = 0;
/*  729 */       int xBot = this.texLodSize;
/*      */ 
/*      */       
/*  732 */       if (this.dxLast < 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  737 */         int xStart = 0;
/*  738 */         int xEnd = -this.dxLast;
/*  739 */         renderNewTexturePart(queue, 0, 0, xEnd, this.texLodSize);
/*  740 */         xTop = xEnd;
/*      */       
/*      */       }
/*  743 */       else if (this.dxLast > 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  748 */         int xStart = this.texLodSize - this.dxLast;
/*  749 */         int xEnd = this.texLodSize;
/*  750 */         renderNewTexturePart(queue, xStart, 0, xEnd, this.texLodSize);
/*  751 */         xBot = xStart;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  756 */       if (this.dyLast < 0) {
/*      */         
/*  758 */         int yStart = 0;
/*  759 */         int yEnd = -this.dyLast;
/*  760 */         renderNewTexturePart(queue, xTop, 0, xBot, yEnd);
/*      */       }
/*  762 */       else if (this.dyLast > 0) {
/*      */         
/*  764 */         int yStart = this.texLodSize - this.dyLast;
/*  765 */         int yEnd = this.texLodSize;
/*  766 */         renderNewTexturePart(queue, xTop, yStart, xBot, yEnd);
/*      */       } 
/*      */       
/*  769 */       if (this.dirty)
/*      */       {
/*  771 */         renderDirtyTextureTiles(queue);
/*      */       }
/*      */       
/*  774 */       this.dxLast = 0;
/*  775 */       this.dyLast = 0;
/*      */     } 
/*      */     
/*  778 */     this.dirty = false;
/*      */     
/*  780 */     queuePendingPrimitives(queue);
/*      */     
/*  782 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE_QUEUE, queueDebugToken);
/*  783 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_WORLD_TERRAIN_TEXTURE, textureDebugToken); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void queuePendingPrimitives(Queue queue) {
/*  791 */     for (Primitive p : this.primitivesPending) {
/*      */       
/*  793 */       p.vertex.unlock();
/*  794 */       if (useNormalMaps()) {
/*      */         
/*  796 */         Primitive pn = this.queueNormalMap.reservePrimitive();
/*  797 */         pn.copyFrom(p);
/*  798 */         pn.texture[0] = p.texture[3];
/*  799 */         pn.texture[3] = null;
/*  800 */         this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */       } 
/*  802 */       p.texture[3] = null;
/*  803 */       queue.queue(p, this.modelMatrix);
/*      */     } 
/*  805 */     for (Primitive p : this.primitivesPendingNonIndexed) {
/*      */       
/*  807 */       p.vertex.unlock();
/*  808 */       if (useNormalMaps()) {
/*      */         
/*  810 */         Primitive pn = this.queueNormalMap.reservePrimitive();
/*  811 */         pn.copyFrom(p);
/*  812 */         pn.texture[0] = p.texture[3];
/*  813 */         pn.texture[3] = null;
/*  814 */         this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */       } 
/*  816 */       p.texture[3] = null;
/*  817 */       queue.queue(p, this.modelMatrix);
/*      */     } 
/*  819 */     for (Primitive p : this.primitivesPendingAlpha) {
/*      */       
/*  821 */       p.vertex.unlock();
/*  822 */       if (useNormalMaps()) {
/*      */         
/*  824 */         Primitive pn = this.queueNormalMap.reservePrimitive();
/*  825 */         pn.copyFrom(p);
/*  826 */         pn.texture[0] = p.texture[3];
/*  827 */         pn.texture[3] = null;
/*  828 */         this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */       } 
/*  830 */       p.texture[3] = null;
/*  831 */       queue.queue(p, this.modelMatrix);
/*      */     } 
/*      */     
/*  834 */     for (Primitive p : this.primitivesPendingTransition) {
/*      */       
/*  836 */       p.vertex.unlock();
/*  837 */       if (useNormalMaps()) {
/*      */         
/*  839 */         Primitive pn = this.queueNormalMap.reservePrimitive();
/*  840 */         pn.copyFrom(p);
/*  841 */         pn.texture[0] = textureNormalmap.get(p.texture[0]);
/*  842 */         pn.texture[1] = textureNormalmap.get(p.texture[1]);
/*  843 */         pn.texture[2] = textureNormalmap.get(p.texture[2]);
/*  844 */         pn.texture[3] = textureNormalmap.get(p.texture[3]);
/*  845 */         this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */       } 
/*  847 */       queue.queue(p, this.modelMatrix);
/*      */     } 
/*  849 */     for (Primitive p : this.primitivesDoneTransition) {
/*      */       
/*  851 */       p.vertex.unlock();
/*  852 */       if (useNormalMaps()) {
/*      */         
/*  854 */         Primitive pn = this.queueNormalMap.reservePrimitive();
/*  855 */         pn.copyFrom(p);
/*  856 */         pn.texture[0] = textureNormalmap.get(p.texture[0]);
/*  857 */         pn.texture[1] = textureNormalmap.get(p.texture[1]);
/*  858 */         pn.texture[2] = textureNormalmap.get(p.texture[2]);
/*  859 */         pn.texture[3] = textureNormalmap.get(p.texture[3]);
/*  860 */         this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */       } 
/*  862 */       queue.queue(p, this.modelMatrix);
/*      */     } 
/*  864 */     this.primitivesPending.clear();
/*  865 */     this.primitivesPendingAlpha.clear();
/*  866 */     this.primitivesPendingNonIndexed.clear();
/*      */     
/*  868 */     this.primitivesPendingTransition.clear();
/*      */     
/*  870 */     this.primitivesDoneTransition.clear();
/*      */     
/*  872 */     this.primitiveCurrent = null;
/*  873 */     this.primitiveCurrentAlpha = null;
/*  874 */     this.primitiveCurrentNonIndexed = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderOldTexture(Queue queue, int dx, int dy) {
/*  884 */     float vx0 = (dx < 0) ? (-dx / this.texLodSize) : 0.0F;
/*  885 */     float vx1 = (dx > 0) ? ((this.texLodSize - dx) / this.texLodSize) : 1.0F;
/*      */     
/*  887 */     float vy0 = (dy > 0) ? ((this.texLodSize - dy) / this.texLodSize) : 1.0F;
/*  888 */     float vy1 = (dy < 0) ? (-dy / this.texLodSize) : 0.0F;
/*      */     
/*  890 */     float tx0 = (dx > 0) ? (dx / this.texLodSize) : 0.0F;
/*  891 */     float tx1 = (dx < 0) ? ((this.texLodSize + dx) / this.texLodSize) : 1.0F;
/*      */     
/*  893 */     float ty0 = (dy < 0) ? ((this.texLodSize + dy) / this.texLodSize) : 1.0F;
/*  894 */     float ty1 = (dy > 0) ? (dy / this.texLodSize) : 0.0F;
/*      */     
/*  896 */     this.primitiveOld.texture[0] = this.placeholderTexture;
/*      */     
/*  898 */     FloatBuffer vdata = this.primitiveOld.vertex.lock();
/*      */     
/*  900 */     vdata.put(vx0);
/*  901 */     vdata.put(vy0);
/*  902 */     vdata.put(0.0F);
/*  903 */     vdata.put(tx0);
/*  904 */     vdata.put(ty0);
/*      */     
/*  906 */     vdata.put(vx1);
/*  907 */     vdata.put(vy0);
/*  908 */     vdata.put(0.0F);
/*  909 */     vdata.put(tx1);
/*  910 */     vdata.put(ty0);
/*      */     
/*  912 */     vdata.put(vx0);
/*  913 */     vdata.put(vy1);
/*  914 */     vdata.put(0.0F);
/*  915 */     vdata.put(tx0);
/*  916 */     vdata.put(ty1);
/*      */     
/*  918 */     vdata.put(vx1);
/*  919 */     vdata.put(vy1);
/*  920 */     vdata.put(0.0F);
/*  921 */     vdata.put(tx1);
/*  922 */     vdata.put(ty1);
/*      */     
/*  924 */     this.primitiveOld.vertex.unlock();
/*      */     
/*  926 */     queue.queue(this.primitiveOld, null);
/*      */     
/*  928 */     if (useNormalMaps()) {
/*      */       
/*  930 */       Primitive pn = this.queueNormalMap.reservePrimitive();
/*  931 */       pn.copyFrom(this.primitiveOld);
/*  932 */       pn.texture[0] = this.placeholderTexture;
/*  933 */       this.queueNormalMap.queue(pn, null);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderDirtyTextureTiles(Queue queue) {
/*  939 */     int xStart = Math.max(0, this.xDirty0 * this.tileWidth - this.xLodStart);
/*  940 */     int yStart = Math.max(0, this.yDirty0 * this.tileWidth - this.yLodStart);
/*  941 */     int xEnd = Math.min(this.texLodSize, this.xDirty1 * this.tileWidth - this.xLodStart);
/*  942 */     int yEnd = Math.min(this.texLodSize, this.yDirty1 * this.tileWidth - this.yLodStart);
/*      */     
/*  944 */     renderNewTexturePart(queue, xStart, yStart, xEnd, yEnd);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderNewTexturePart(Queue queue, int xStart, int yStart, int xEnd, int yEnd) {
/*  950 */     if (xStart >= xEnd || yStart >= yEnd) {
/*      */       return;
/*      */     }
/*  953 */     renderNewTexture(queue, xStart, yStart, xEnd, yEnd);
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
/*      */   private void renderNewTexture(Queue queue, int xStart, int yStart, int xEnd, int yEnd) {
/*  966 */     int xLodTextureStart = this.xLodStart + xStart;
/*  967 */     int yLodTextureStart = this.yLodStart + yStart;
/*  968 */     int xLodTextureEnd = this.xLodStart + xEnd;
/*  969 */     int yLodTextureEnd = this.yLodStart + yEnd;
/*      */     
/*  971 */     int xTileStart = xLodTextureStart / this.tileWidth;
/*  972 */     int yTileStart = yLodTextureStart / this.tileWidth;
/*  973 */     int xTileEnd = xLodTextureEnd / this.tileWidth;
/*  974 */     int yTileEnd = yLodTextureEnd / this.tileWidth;
/*      */ 
/*      */     
/*  977 */     if (this.tileSpan > 1) {
/*      */ 
/*      */       
/*  980 */       xTileStart = xTileStart / this.tileSpan * this.tileSpan;
/*  981 */       yTileStart = yTileStart / this.tileSpan * this.tileSpan;
/*      */       
/*  983 */       xTileEnd = xTileEnd / this.tileSpan * this.tileSpan;
/*  984 */       yTileEnd = yTileEnd / this.tileSpan * this.tileSpan;
/*      */     } 
/*      */ 
/*      */     
/*  988 */     renderNoTransitionTiles(queue, xTileStart, yTileStart, xTileEnd, yTileEnd, false);
/*      */     
/*  990 */     if (Options.tileDecorations.value() > 0)
/*      */     {
/*      */ 
/*      */       
/*  994 */       if (Options.useGLSL.inCore() && Options.terrainDetail.value() == Options.terrainDetail.high) {
/*  995 */         renderNewTransitionTiles(queue, xTileStart, yTileStart, xTileEnd, yTileEnd);
/*      */       } else {
/*  997 */         renderTransitionTiles(queue, xTileStart, yTileStart, xTileEnd, yTileEnd);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private void renderTransitionQuad(Queue queue, float[][] vertex, Texture[] textures, TilePropertiesXml.TileProperties[] properties) {
/* 1003 */     Primitive primitive = null;
/* 1004 */     for (Primitive p : this.primitivesPendingTransition) {
/*      */       
/* 1006 */       if (p.texture[0] == textures[0] && p.texture[1] == textures[1] && p.texture[2] == textures[2] && p.texture[3] == textures[3]) {
/*      */ 
/*      */         
/* 1009 */         primitive = p;
/*      */         break;
/*      */       } 
/*      */     } 
/* 1013 */     if (primitive == null) {
/*      */       
/* 1015 */       primitive = queue.reservePrimitive();
/* 1016 */       FloatBuffer specBot = null;
/* 1017 */       FloatBuffer specRan = null;
/* 1018 */       synchronized (vertexBufferLists) {
/*      */         
/* 1020 */         if (vertexBufferPending.size() > 0) {
/* 1021 */           primitive.vertex = vertexBufferPending.remove(vertexBufferPending.size() - 1);
/*      */         } else {
/* 1023 */           primitive.vertex = VertexBuffer.create(VertexBuffer.Usage.TERRAIN, 240, true, false, false, true, false, 2, 0, false, false);
/* 1024 */         }  vertexBufferUsed.add(primitive.vertex);
/*      */         
/* 1026 */         if (bindingsPending.size() > 0) {
/* 1027 */           primitive.bindings = bindingsPending.remove(bindingsPending.size() - 1);
/*      */         } else {
/*      */           
/* 1030 */           primitive.bindings = new ProgramBindings(blendBindings);
/* 1031 */           primitive.bindings.bindUniformSampler(blendProgram.getUniformByName("tex0").getLocation(), 0);
/* 1032 */           primitive.bindings.bindUniformSampler(blendProgram.getUniformByName("tex1").getLocation(), 1);
/* 1033 */           primitive.bindings.bindUniformSampler(blendProgram.getUniformByName("tex2").getLocation(), 2);
/* 1034 */           primitive.bindings.bindUniformSampler(blendProgram.getUniformByName("tex3").getLocation(), 3);
/*      */         } 
/*      */         
/* 1037 */         if (useNormalMaps()) {
/*      */           
/* 1039 */           specBot = getPendingBuffer();
/* 1040 */           specRan = getPendingBuffer();
/*      */         } 
/*      */         
/* 1043 */         bindingsUsed.add(primitive.bindings);
/*      */       } 
/* 1045 */       if (specBot != null) {
/*      */         
/* 1047 */         specBot.rewind();
/* 1048 */         specBot.put((properties[0]).specularLowest);
/* 1049 */         specBot.put((properties[1]).specularLowest);
/* 1050 */         specBot.put((properties[2]).specularLowest);
/* 1051 */         specBot.put((properties[3]).specularLowest);
/* 1052 */         primitive.bindings.bindUniformFloat(blendProgram.getUniformByName("specularBottom"), specBot);
/* 1053 */         specRan.rewind();
/* 1054 */         specRan.put((properties[0]).specularRange);
/* 1055 */         specRan.put((properties[1]).specularRange);
/* 1056 */         specRan.put((properties[2]).specularRange);
/* 1057 */         specRan.put((properties[3]).specularRange);
/* 1058 */         primitive.bindings.bindUniformFloat(blendProgram.getUniformByName("specularRange"), specRan);
/*      */       } 
/*      */       
/* 1061 */       primitive.vertex.lock();
/* 1062 */       primitive.num = 0;
/*      */       
/* 1064 */       primitive.texture[0] = textures[0];
/* 1065 */       primitive.texture[1] = textures[1];
/* 1066 */       primitive.texture[2] = textures[2];
/* 1067 */       primitive.texture[3] = textures[3];
/*      */       
/* 1069 */       primitive.depthtest = Primitive.TestFunc.ALWAYS;
/* 1070 */       primitive.depthwrite = false;
/* 1071 */       primitive.blendmode = Primitive.BlendMode.OPAQUE;
/* 1072 */       primitive.program = blendProgram;
/* 1073 */       primitive.alphatest = Primitive.TestFunc.ALWAYS;
/*      */       
/* 1075 */       primitive.type = Primitive.Type.QUADS;
/*      */       
/* 1077 */       primitive.depthtest = Primitive.TestFunc.ALWAYS;
/*      */       
/* 1079 */       this.primitivesPendingTransition.add(primitive);
/*      */     } 
/*      */     
/* 1082 */     FloatBuffer vbuffer = primitive.vertex.getSystemBuffer();
/* 1083 */     vbuffer.put(vertex[1]);
/* 1084 */     vbuffer.put(vertex[0]);
/* 1085 */     vbuffer.put(vertex[2]);
/* 1086 */     vbuffer.put(vertex[3]);
/* 1087 */     primitive.num++;
/*      */     
/* 1089 */     if (primitive.num >= 60) {
/*      */       
/* 1091 */       this.primitivesDoneTransition.add(primitive);
/* 1092 */       this.primitivesPendingTransition.remove(primitive);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderNewTransitionTiles(Queue queue, int xTileStart, int yTileStart, int xTileEnd, int yTileEnd) {
/* 1098 */     Primitive primitive = null;
/* 1099 */     Tiles.Tile lastTile = null;
/*      */     
/* 1101 */     float overlapFactor = 0.25F;
/* 1102 */     int coordModifier = this.isDistant ? 16 : 1;
/* 1103 */     float t0 = 0.25F * coordModifier;
/* 1104 */     float t1 = (0 * coordModifier);
/* 1105 */     float t2 = (0 * coordModifier);
/* 1106 */     float t3 = (1 * coordModifier);
/* 1107 */     float t4 = (1 * coordModifier);
/* 1108 */     float t5 = 0.75F * coordModifier;
/*      */     
/* 1110 */     float v0 = t0 * this.blockWidth / coordModifier;
/* 1111 */     float v1 = t1 * this.blockWidth / coordModifier;
/* 1112 */     float v2 = t2 * this.blockWidth / coordModifier;
/* 1113 */     float v3 = t3 * this.blockWidth / coordModifier;
/* 1114 */     float v4 = t4 * this.blockWidth / coordModifier;
/* 1115 */     float v5 = t5 * this.blockWidth / coordModifier;
/*      */     
/* 1117 */     float c0 = 0.0F;
/* 1118 */     float c1 = 0.5F;
/*      */     
/* 1120 */     String seasonApp = this.world.getSeasonManager().getSeasonAppendix();
/*      */ 
/*      */     
/*      */     int xTile;
/*      */ 
/*      */     
/* 1126 */     for (xTile = xTileStart; xTile <= xTileEnd; xTile += this.tileSpan) {
/*      */       
/* 1128 */       float vx0 = (xTile * this.tileWidth);
/*      */       int yTile;
/* 1130 */       for (yTile = yTileStart; yTile <= yTileEnd; yTile += this.tileSpan) {
/*      */         
/* 1132 */         float vy0 = (yTile * this.tileWidth);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1137 */         Tiles.Tile tile = this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile) : (this.terrainBuffer.hasTempType(xTile, yTile) ? this.terrainBuffer.getTempTileType(xTile, yTile) : this.terrainBuffer.getTileType(xTile, yTile));
/*      */ 
/*      */         
/* 1140 */         if (!noTransitionTable[tile.getIntId()]) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1146 */           Tiles.Tile NW = getTransitionTile(xTile - this.tileSpan, yTile - this.tileSpan);
/* 1147 */           Tiles.Tile N = getTransitionTile(xTile, yTile - this.tileSpan);
/* 1148 */           Tiles.Tile NE = getTransitionTile(xTile + this.tileSpan, yTile - this.tileSpan);
/* 1149 */           Tiles.Tile E = getTransitionTile(xTile + this.tileSpan, yTile);
/* 1150 */           Tiles.Tile SE = getTransitionTile(xTile + this.tileSpan, yTile + this.tileSpan);
/* 1151 */           Tiles.Tile S = getTransitionTile(xTile, yTile + this.tileSpan);
/* 1152 */           Tiles.Tile SW = getTransitionTile(xTile - this.tileSpan, yTile + this.tileSpan);
/* 1153 */           Tiles.Tile W = getTransitionTile(xTile - this.tileSpan, yTile);
/* 1154 */           Tiles.Tile T = tile;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1160 */           if ((NW.textureResource != N.textureResource || N.textureResource != W.textureResource || W.textureResource != T.textureResource) && (
/* 1161 */             !noTransitionTable[NW.getIntId()] || !noTransitionTable[N.getIntId()] || 
/* 1162 */             !noTransitionTable[W.getIntId()] || !noTransitionTable[T.getIntId()])) {
/*      */             
/* 1164 */             Tiles.Tile nNW = NW;
/* 1165 */             Tiles.Tile nNE = N;
/* 1166 */             Tiles.Tile nSW = W;
/* 1167 */             Tiles.Tile nSE = T;
/*      */             
/* 1169 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1170 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1171 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1172 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1174 */             this.transProperties[0] = getTileProperties(nNW);
/* 1175 */             this.transProperties[1] = getTileProperties(nNE);
/* 1176 */             this.transProperties[2] = getTileProperties(nSW);
/* 1177 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1179 */             this.transVertex[0][0] = vx0 + v0;
/* 1180 */             this.transVertex[0][1] = vy0 + v2;
/* 1181 */             this.transVertex[0][3] = 1.0F;
/* 1182 */             this.transVertex[0][4] = 0.5F;
/* 1183 */             this.transVertex[0][5] = 1.0F;
/* 1184 */             this.transVertex[0][6] = 1.0F;
/* 1185 */             this.transVertex[0][7] = t1 + t0;
/* 1186 */             this.transVertex[0][8] = t1;
/*      */             
/* 1188 */             this.transVertex[1][0] = vx0 + v0;
/* 1189 */             this.transVertex[1][1] = vy0 + 0.25F * this.blockWidth;
/* 1190 */             this.transVertex[1][3] = 1.0F;
/* 1191 */             this.transVertex[1][4] = 1.0F;
/* 1192 */             this.transVertex[1][5] = 0.0F;
/* 1193 */             this.transVertex[1][6] = 1.0F;
/* 1194 */             this.transVertex[1][7] = t0 * 2.0F - t0;
/* 1195 */             this.transVertex[1][8] = t2 + t0;
/*      */             
/* 1197 */             this.transVertex[2][0] = vx0 + v1;
/* 1198 */             this.transVertex[2][1] = vy0 + v1;
/* 1199 */             this.transVertex[2][3] = 0.5F;
/* 1200 */             this.transVertex[2][4] = 0.5F;
/* 1201 */             this.transVertex[2][5] = 1.0F;
/* 1202 */             this.transVertex[2][6] = 1.0F;
/* 1203 */             this.transVertex[2][7] = t1;
/* 1204 */             this.transVertex[2][8] = t1;
/*      */             
/* 1206 */             this.transVertex[3][0] = vx0 + v1;
/* 1207 */             this.transVertex[3][1] = vy0 + 0.25F * this.blockWidth;
/* 1208 */             this.transVertex[3][3] = 0.5F;
/* 1209 */             this.transVertex[3][4] = 1.0F;
/* 1210 */             this.transVertex[3][5] = 0.0F;
/* 1211 */             this.transVertex[3][6] = 1.0F;
/* 1212 */             this.transVertex[3][7] = t1;
/* 1213 */             this.transVertex[3][8] = t1 + t0;
/* 1214 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1221 */           if ((N.textureResource != NE.textureResource || NE.textureResource != T.textureResource || T.textureResource != E.textureResource) && (
/* 1222 */             !noTransitionTable[N.getIntId()] || !noTransitionTable[NE.getIntId()] || 
/* 1223 */             !noTransitionTable[T.getIntId()] || !noTransitionTable[E.getIntId()])) {
/*      */ 
/*      */             
/* 1226 */             Tiles.Tile nNW = N;
/* 1227 */             Tiles.Tile nNE = NE;
/* 1228 */             Tiles.Tile nSW = T;
/* 1229 */             Tiles.Tile nSE = E;
/* 1230 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1231 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1232 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1233 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1235 */             this.transProperties[0] = getTileProperties(nNW);
/* 1236 */             this.transProperties[1] = getTileProperties(nNE);
/* 1237 */             this.transProperties[2] = getTileProperties(nSW);
/* 1238 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1240 */             this.transVertex[0][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1241 */             this.transVertex[0][1] = vy0 + v2;
/* 1242 */             this.transVertex[0][3] = 0.0F;
/* 1243 */             this.transVertex[0][4] = 0.5F;
/* 1244 */             this.transVertex[0][5] = 1.0F;
/* 1245 */             this.transVertex[0][6] = 1.0F;
/* 1246 */             this.transVertex[0][7] = t4 - t0;
/* 1247 */             this.transVertex[0][8] = t1;
/*      */             
/* 1249 */             this.transVertex[1][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1250 */             this.transVertex[1][1] = vy0 + 0.25F * this.blockWidth;
/* 1251 */             this.transVertex[1][3] = 0.0F;
/* 1252 */             this.transVertex[1][4] = 1.0F;
/* 1253 */             this.transVertex[1][5] = 0.0F;
/* 1254 */             this.transVertex[1][6] = 1.0F;
/* 1255 */             this.transVertex[1][7] = t4 - t0;
/* 1256 */             this.transVertex[1][8] = t2 + t0;
/*      */             
/* 1258 */             this.transVertex[2][0] = vx0 + v4;
/* 1259 */             this.transVertex[2][1] = vy0 + v1;
/* 1260 */             this.transVertex[2][3] = 0.5F;
/* 1261 */             this.transVertex[2][4] = 0.5F;
/* 1262 */             this.transVertex[2][5] = 1.0F;
/* 1263 */             this.transVertex[2][6] = 1.0F;
/* 1264 */             this.transVertex[2][7] = t4;
/* 1265 */             this.transVertex[2][8] = t1;
/*      */             
/* 1267 */             this.transVertex[3][0] = vx0 + v4;
/* 1268 */             this.transVertex[3][1] = vy0 + 0.25F * this.blockWidth;
/* 1269 */             this.transVertex[3][3] = 0.5F;
/* 1270 */             this.transVertex[3][4] = 1.0F;
/* 1271 */             this.transVertex[3][5] = 0.0F;
/* 1272 */             this.transVertex[3][6] = 1.0F;
/* 1273 */             this.transVertex[3][7] = t4;
/* 1274 */             this.transVertex[3][8] = t1 + t0;
/* 1275 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1281 */           if ((T.textureResource != E.textureResource || E.textureResource != S.textureResource || S.textureResource != SE.textureResource) && (
/* 1282 */             !noTransitionTable[T.getIntId()] || !noTransitionTable[E.getIntId()] || 
/* 1283 */             !noTransitionTable[S.getIntId()] || !noTransitionTable[SE.getIntId()])) {
/*      */             
/* 1285 */             Tiles.Tile nNW = T;
/* 1286 */             Tiles.Tile nNE = E;
/* 1287 */             Tiles.Tile nSW = S;
/* 1288 */             Tiles.Tile nSE = SE;
/* 1289 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1290 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1291 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1292 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1294 */             this.transProperties[0] = getTileProperties(nNW);
/* 1295 */             this.transProperties[1] = getTileProperties(nNE);
/* 1296 */             this.transProperties[2] = getTileProperties(nSW);
/* 1297 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1299 */             this.transVertex[0][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1300 */             this.transVertex[0][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1301 */             this.transVertex[0][3] = 0.0F;
/* 1302 */             this.transVertex[0][4] = 0.0F;
/* 1303 */             this.transVertex[0][5] = 1.0F;
/* 1304 */             this.transVertex[0][6] = 1.0F;
/* 1305 */             this.transVertex[0][7] = t4 - t0;
/* 1306 */             this.transVertex[0][8] = t4 - t0;
/*      */             
/* 1308 */             this.transVertex[1][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1309 */             this.transVertex[1][1] = vy0 + v4;
/* 1310 */             this.transVertex[1][3] = 0.0F;
/* 1311 */             this.transVertex[1][4] = 0.5F;
/* 1312 */             this.transVertex[1][5] = 0.0F;
/* 1313 */             this.transVertex[1][6] = 1.0F;
/* 1314 */             this.transVertex[1][7] = t4 - t0;
/* 1315 */             this.transVertex[1][8] = t4;
/*      */             
/* 1317 */             this.transVertex[2][0] = vx0 + v4;
/* 1318 */             this.transVertex[2][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1319 */             this.transVertex[2][3] = 0.5F;
/* 1320 */             this.transVertex[2][4] = 0.0F;
/* 1321 */             this.transVertex[2][5] = 1.0F;
/* 1322 */             this.transVertex[2][6] = 1.0F;
/* 1323 */             this.transVertex[2][7] = t4;
/* 1324 */             this.transVertex[2][8] = t4 - t0;
/*      */             
/* 1326 */             this.transVertex[3][0] = vx0 + v4;
/* 1327 */             this.transVertex[3][1] = vy0 + v4;
/* 1328 */             this.transVertex[3][3] = 0.5F;
/* 1329 */             this.transVertex[3][4] = 0.5F;
/* 1330 */             this.transVertex[3][5] = 0.0F;
/* 1331 */             this.transVertex[3][6] = 1.0F;
/* 1332 */             this.transVertex[3][7] = t4;
/* 1333 */             this.transVertex[3][8] = t4;
/* 1334 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1341 */           if ((W.textureResource != T.textureResource || T.textureResource != SW.textureResource || SW.textureResource != S.textureResource) && (
/* 1342 */             !noTransitionTable[W.getIntId()] || !noTransitionTable[T.getIntId()] || 
/* 1343 */             !noTransitionTable[SW.getIntId()] || !noTransitionTable[S.getIntId()])) {
/*      */             
/* 1345 */             Tiles.Tile nNW = W;
/* 1346 */             Tiles.Tile nNE = T;
/* 1347 */             Tiles.Tile nSW = SW;
/* 1348 */             Tiles.Tile nSE = S;
/* 1349 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1350 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1351 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1352 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1354 */             this.transProperties[0] = getTileProperties(nNW);
/* 1355 */             this.transProperties[1] = getTileProperties(nNE);
/* 1356 */             this.transProperties[2] = getTileProperties(nSW);
/* 1357 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1359 */             this.transVertex[0][0] = vx0 + v1;
/* 1360 */             this.transVertex[0][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1361 */             this.transVertex[0][3] = 0.5F;
/* 1362 */             this.transVertex[0][4] = 0.0F;
/* 1363 */             this.transVertex[0][5] = 1.0F;
/* 1364 */             this.transVertex[0][6] = 1.0F;
/* 1365 */             this.transVertex[0][7] = t1;
/* 1366 */             this.transVertex[0][8] = t4 - t0;
/*      */             
/* 1368 */             this.transVertex[1][0] = vx0 + v1;
/* 1369 */             this.transVertex[1][1] = vy0 + v4;
/* 1370 */             this.transVertex[1][3] = 0.5F;
/* 1371 */             this.transVertex[1][4] = 0.5F;
/* 1372 */             this.transVertex[1][5] = 0.0F;
/* 1373 */             this.transVertex[1][6] = 1.0F;
/* 1374 */             this.transVertex[1][7] = t1;
/* 1375 */             this.transVertex[1][8] = t4;
/*      */             
/* 1377 */             this.transVertex[2][0] = vx0 + v1 + 0.25F * this.blockWidth;
/* 1378 */             this.transVertex[2][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1379 */             this.transVertex[2][3] = 1.0F;
/* 1380 */             this.transVertex[2][4] = 0.0F;
/* 1381 */             this.transVertex[2][5] = 1.0F;
/* 1382 */             this.transVertex[2][6] = 1.0F;
/* 1383 */             this.transVertex[2][7] = t1 + t0;
/* 1384 */             this.transVertex[2][8] = t4 - t0;
/*      */             
/* 1386 */             this.transVertex[3][0] = vx0 + v1 + 0.25F * this.blockWidth;
/* 1387 */             this.transVertex[3][1] = vy0 + v4;
/* 1388 */             this.transVertex[3][3] = 1.0F;
/* 1389 */             this.transVertex[3][4] = 0.5F;
/* 1390 */             this.transVertex[3][5] = 0.0F;
/* 1391 */             this.transVertex[3][6] = 1.0F;
/* 1392 */             this.transVertex[3][7] = t1 + t0;
/* 1393 */             this.transVertex[3][8] = t4;
/* 1394 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */           
/* 1398 */           Tiles.Tile other = S;
/*      */ 
/*      */ 
/*      */           
/* 1402 */           if (other != null && other.textureResource != tile.textureResource && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1404 */             Tiles.Tile nNW = tile;
/* 1405 */             Tiles.Tile nNE = tile;
/* 1406 */             Tiles.Tile nSW = other;
/* 1407 */             Tiles.Tile nSE = other;
/* 1408 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1409 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1410 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1411 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1413 */             this.transProperties[0] = getTileProperties(nNW);
/* 1414 */             this.transProperties[1] = getTileProperties(nNE);
/* 1415 */             this.transProperties[2] = getTileProperties(nSW);
/* 1416 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1418 */             this.transVertex[0][0] = vx0 + v2 + 0.25F * this.blockWidth;
/* 1419 */             this.transVertex[0][1] = vy0 + v5;
/* 1420 */             this.transVertex[0][3] = 0.0F;
/* 1421 */             this.transVertex[0][4] = 0.0F;
/* 1422 */             this.transVertex[0][5] = 1.0F;
/* 1423 */             this.transVertex[0][6] = 1.0F;
/* 1424 */             this.transVertex[0][7] = t2 + t0;
/* 1425 */             this.transVertex[0][8] = t5;
/*      */             
/* 1427 */             this.transVertex[1][0] = vx0 + v3 - 0.25F * this.blockWidth;
/* 1428 */             this.transVertex[1][1] = vy0 + v5;
/* 1429 */             this.transVertex[1][3] = 1.0F;
/* 1430 */             this.transVertex[1][4] = 0.0F;
/* 1431 */             this.transVertex[1][5] = 1.0F;
/* 1432 */             this.transVertex[1][6] = 1.0F;
/* 1433 */             this.transVertex[1][7] = t3 - t0;
/* 1434 */             this.transVertex[1][8] = t5;
/*      */             
/* 1436 */             this.transVertex[2][0] = vx0 + v1 + 0.25F * this.blockWidth;
/* 1437 */             this.transVertex[2][1] = vy0 + v4;
/* 1438 */             this.transVertex[2][3] = 0.0F;
/* 1439 */             this.transVertex[2][4] = 0.5F;
/* 1440 */             this.transVertex[2][5] = 1.0F;
/* 1441 */             this.transVertex[2][6] = 1.0F;
/* 1442 */             this.transVertex[2][7] = t1 + t0;
/* 1443 */             this.transVertex[2][8] = t4;
/*      */             
/* 1445 */             this.transVertex[3][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1446 */             this.transVertex[3][1] = vy0 + v4;
/* 1447 */             this.transVertex[3][3] = 1.0F;
/* 1448 */             this.transVertex[3][4] = 0.5F;
/* 1449 */             this.transVertex[3][5] = 1.0F;
/* 1450 */             this.transVertex[3][6] = 1.0F;
/* 1451 */             this.transVertex[3][7] = t4 - t0;
/* 1452 */             this.transVertex[3][8] = t4;
/* 1453 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */           
/* 1457 */           other = getTransitionTile(xTile, yTile - this.tileSpan);
/* 1458 */           if (other != null && other.textureResource != tile.textureResource && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1460 */             Tiles.Tile nNW = other;
/* 1461 */             Tiles.Tile nNE = other;
/* 1462 */             Tiles.Tile nSW = tile;
/* 1463 */             Tiles.Tile nSE = tile;
/* 1464 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1465 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1466 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1467 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1469 */             this.transProperties[0] = getTileProperties(nNW);
/* 1470 */             this.transProperties[1] = getTileProperties(nNE);
/* 1471 */             this.transProperties[2] = getTileProperties(nSW);
/* 1472 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1474 */             this.transVertex[0][0] = vx0 + v3 - 0.25F * this.blockWidth;
/* 1475 */             this.transVertex[0][1] = vy0 + v0;
/* 1476 */             this.transVertex[0][3] = 1.0F;
/* 1477 */             this.transVertex[0][4] = 1.0F;
/* 1478 */             this.transVertex[0][5] = 1.0F;
/* 1479 */             this.transVertex[0][6] = 1.0F;
/* 1480 */             this.transVertex[0][7] = t3 - t0;
/* 1481 */             this.transVertex[0][8] = t0;
/*      */             
/* 1483 */             this.transVertex[1][0] = vx0 + v2 + 0.25F * this.blockWidth;
/* 1484 */             this.transVertex[1][1] = vy0 + v0;
/* 1485 */             this.transVertex[1][3] = 1.0F;
/* 1486 */             this.transVertex[1][4] = 1.0F;
/* 1487 */             this.transVertex[1][5] = 1.0F;
/* 1488 */             this.transVertex[1][6] = 1.0F;
/* 1489 */             this.transVertex[1][7] = t2 + t0;
/* 1490 */             this.transVertex[1][8] = t0;
/*      */             
/* 1492 */             this.transVertex[2][0] = vx0 + v4 - 0.25F * this.blockWidth;
/* 1493 */             this.transVertex[2][1] = vy0 + v1;
/* 1494 */             this.transVertex[2][3] = 1.0F;
/* 1495 */             this.transVertex[2][4] = 0.5F;
/* 1496 */             this.transVertex[2][5] = 1.0F;
/* 1497 */             this.transVertex[2][6] = 1.0F;
/* 1498 */             this.transVertex[2][7] = t4 - t0;
/* 1499 */             this.transVertex[2][8] = t1;
/*      */             
/* 1501 */             this.transVertex[3][0] = vx0 + v1 + 0.25F * this.blockWidth;
/* 1502 */             this.transVertex[3][1] = vy0 + v1;
/* 1503 */             this.transVertex[3][3] = 1.0F;
/* 1504 */             this.transVertex[3][4] = 0.5F;
/* 1505 */             this.transVertex[3][5] = 1.0F;
/* 1506 */             this.transVertex[3][6] = 1.0F;
/* 1507 */             this.transVertex[3][7] = t1 + t0;
/* 1508 */             this.transVertex[3][8] = t1;
/* 1509 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */ 
/*      */ 
/*      */           
/* 1514 */           other = getTransitionTile(xTile - this.tileSpan, yTile);
/*      */ 
/*      */           
/* 1517 */           if (other != null && other.textureResource != tile.textureResource && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1519 */             Tiles.Tile nNW = other;
/* 1520 */             Tiles.Tile nNE = other;
/* 1521 */             Tiles.Tile nSW = tile;
/* 1522 */             Tiles.Tile nSE = tile;
/* 1523 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1524 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1525 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1526 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1528 */             this.transProperties[0] = getTileProperties(nNW);
/* 1529 */             this.transProperties[1] = getTileProperties(nNE);
/* 1530 */             this.transProperties[2] = getTileProperties(nSW);
/* 1531 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1533 */             this.transVertex[0][0] = vx0 + v0;
/* 1534 */             this.transVertex[0][1] = vy0 + v2 + 0.25F * this.blockWidth;
/* 1535 */             this.transVertex[0][3] = 1.0F;
/* 1536 */             this.transVertex[0][4] = 1.0F;
/* 1537 */             this.transVertex[0][5] = 1.0F;
/* 1538 */             this.transVertex[0][6] = 1.0F;
/* 1539 */             this.transVertex[0][7] = t0 * 2.0F - 0.25F;
/* 1540 */             this.transVertex[0][8] = t2 + 0.25F;
/*      */             
/* 1542 */             this.transVertex[1][0] = vx0 + v0;
/* 1543 */             this.transVertex[1][1] = vy0 + v3 - 0.25F * this.blockWidth;
/* 1544 */             this.transVertex[1][3] = 0.0F;
/* 1545 */             this.transVertex[1][4] = 1.0F;
/* 1546 */             this.transVertex[1][5] = 0.0F;
/* 1547 */             this.transVertex[1][6] = 1.0F;
/* 1548 */             this.transVertex[1][7] = t0 * 2.0F - 0.25F;
/* 1549 */             this.transVertex[1][8] = t3 - 0.25F;
/*      */             
/* 1551 */             this.transVertex[2][0] = vx0 + v1;
/* 1552 */             this.transVertex[2][1] = vy0 + v1 + 0.25F * this.blockWidth;
/* 1553 */             this.transVertex[2][3] = 1.0F;
/* 1554 */             this.transVertex[2][4] = 0.5F;
/* 1555 */             this.transVertex[2][5] = 1.0F;
/* 1556 */             this.transVertex[2][6] = 1.0F;
/* 1557 */             this.transVertex[2][7] = t1;
/* 1558 */             this.transVertex[2][8] = t1 + 0.25F;
/*      */             
/* 1560 */             this.transVertex[3][0] = vx0 + v1;
/* 1561 */             this.transVertex[3][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1562 */             this.transVertex[3][3] = 0.0F;
/* 1563 */             this.transVertex[3][4] = 0.5F;
/* 1564 */             this.transVertex[3][5] = 0.0F;
/* 1565 */             this.transVertex[3][6] = 1.0F;
/* 1566 */             this.transVertex[3][7] = t1;
/* 1567 */             this.transVertex[3][8] = t4 - 0.25F;
/* 1568 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */           
/* 1571 */           other = getTransitionTile(xTile + this.tileSpan, yTile);
/*      */ 
/*      */           
/* 1574 */           if (other != null && other.textureResource != tile.textureResource && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1576 */             Tiles.Tile nNW = other;
/* 1577 */             Tiles.Tile nNE = other;
/* 1578 */             Tiles.Tile nSW = tile;
/* 1579 */             Tiles.Tile nSE = tile;
/*      */             
/* 1581 */             this.transTextures[0] = getTileTexture(this.world, nNW);
/* 1582 */             this.transTextures[1] = getTileTexture(this.world, nNE);
/* 1583 */             this.transTextures[2] = getTileTexture(this.world, nSW);
/* 1584 */             this.transTextures[3] = getTileTexture(this.world, nSE);
/*      */             
/* 1586 */             this.transProperties[0] = getTileProperties(nNW);
/* 1587 */             this.transProperties[1] = getTileProperties(nNE);
/* 1588 */             this.transProperties[2] = getTileProperties(nSW);
/* 1589 */             this.transProperties[3] = getTileProperties(nSE);
/*      */             
/* 1591 */             this.transVertex[0][0] = vx0 + v5;
/* 1592 */             this.transVertex[0][1] = vy0 + v3 - 0.25F * this.blockWidth;
/* 1593 */             this.transVertex[0][3] = 1.0F;
/* 1594 */             this.transVertex[0][4] = 1.0F;
/* 1595 */             this.transVertex[0][5] = 1.0F;
/* 1596 */             this.transVertex[0][6] = 1.0F;
/* 1597 */             this.transVertex[0][7] = t5;
/* 1598 */             this.transVertex[0][8] = t3 - 0.25F;
/*      */             
/* 1600 */             this.transVertex[1][0] = vx0 + v5;
/* 1601 */             this.transVertex[1][1] = vy0 + v2 + 0.25F * this.blockWidth;
/* 1602 */             this.transVertex[1][3] = 1.0F;
/* 1603 */             this.transVertex[1][4] = 1.0F;
/* 1604 */             this.transVertex[1][5] = 1.0F;
/* 1605 */             this.transVertex[1][6] = 1.0F;
/* 1606 */             this.transVertex[1][7] = t5;
/* 1607 */             this.transVertex[1][8] = t2 + 0.25F;
/*      */             
/* 1609 */             this.transVertex[2][0] = vx0 + v4;
/* 1610 */             this.transVertex[2][1] = vy0 + v4 - 0.25F * this.blockWidth;
/* 1611 */             this.transVertex[2][3] = 1.0F;
/* 1612 */             this.transVertex[2][4] = 0.5F;
/* 1613 */             this.transVertex[2][5] = 1.0F;
/* 1614 */             this.transVertex[2][6] = 1.0F;
/* 1615 */             this.transVertex[2][7] = t4;
/* 1616 */             this.transVertex[2][8] = t4 - 0.25F;
/*      */             
/* 1618 */             this.transVertex[3][0] = vx0 + v4;
/* 1619 */             this.transVertex[3][1] = vy0 + v1 + 0.25F * this.blockWidth;
/* 1620 */             this.transVertex[3][3] = 1.0F;
/* 1621 */             this.transVertex[3][4] = 0.5F;
/* 1622 */             this.transVertex[3][5] = 1.0F;
/* 1623 */             this.transVertex[3][6] = 1.0F;
/* 1624 */             this.transVertex[3][7] = t4;
/* 1625 */             this.transVertex[3][8] = t1 + 0.25F;
/* 1626 */             renderTransitionQuad(queue, this.transVertex, this.transTextures, this.transProperties);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Tiles.Tile getTransitionTile(int xTile, int yTile) {
/* 1637 */     Tiles.Tile T = this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile) : (this.terrainBuffer.hasTempType(xTile, yTile) ? this.terrainBuffer.getTempTileType(xTile, yTile) : this.terrainBuffer.getTileType(xTile, yTile));
/* 1638 */     if (!noTransitionTable[T.getIntId()])
/* 1639 */       return T; 
/* 1640 */     if (T == Tiles.Tile.TILE_HOLE || T.isCaveDoor()) {
/* 1641 */       return Tiles.Tile.TILE_ROCK;
/*      */     }
/* 1643 */     int i = 0;
/* 1644 */     for (int x = -1; x <= 1; x++) {
/*      */       
/* 1646 */       for (int y = -1; y <= 1; y++) {
/*      */         
/* 1648 */         if (x != 0 || y != 0)
/*      */         {
/* 1650 */           this.tempTiles[i++] = (this.isDistant ? this.terrainBuffer.getTileType(xTile + this.tileSpan * x, yTile + this.tileSpan * y) : (this.terrainBuffer.hasTempType(xTile + this.tileSpan * x, yTile + this.tileSpan * y) ? this.terrainBuffer
/* 1651 */             .getTempTileType(xTile + this.tileSpan * x, yTile + this.tileSpan * y) : this.terrainBuffer
/* 1652 */             .getTileType(xTile + this.tileSpan * x, yTile + this.tileSpan * y))).getIntId(); } 
/*      */       } 
/*      */     } 
/* 1655 */     Arrays.sort(this.tempTiles);
/*      */     
/* 1657 */     int current = this.tempTiles[0];
/* 1658 */     int count = 0;
/* 1659 */     int maxCount = 0;
/* 1660 */     int maxValue = current;
/* 1661 */     for (i = 0; i < 8; i++) {
/*      */       
/* 1663 */       if (!noTransitionTable[this.tempTiles[i]])
/*      */       {
/*      */         
/* 1666 */         if (this.tempTiles[i] == current) {
/* 1667 */           count++;
/*      */         } else {
/*      */           
/* 1670 */           if (count > maxCount) {
/*      */             
/* 1672 */             maxValue = current;
/* 1673 */             maxCount = count;
/*      */           } 
/* 1675 */           count = 1;
/* 1676 */           current = this.tempTiles[i];
/* 1677 */           if (count > maxCount) {
/*      */             
/* 1679 */             maxValue = current;
/* 1680 */             maxCount = count;
/*      */           } 
/*      */         }  } 
/*      */     } 
/* 1684 */     if (count == 0) {
/* 1685 */       return null;
/*      */     }
/* 1687 */     return Tiles.getTile(maxValue);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderTransitionTiles(Queue queue, int xTileStart, int yTileStart, int xTileEnd, int yTileEnd) {
/* 1692 */     Primitive primitive = null;
/* 1693 */     Tiles.Tile lastTile = null;
/*      */     
/* 1695 */     float overlapFactor = 0.25F;
/* 1696 */     int coordModifier = this.isDistant ? 16 : 1;
/* 1697 */     float t0 = 0.25F * coordModifier;
/* 1698 */     float t1 = (0 * coordModifier);
/* 1699 */     float t2 = (0 * coordModifier);
/* 1700 */     float t3 = (1 * coordModifier);
/* 1701 */     float t4 = (1 * coordModifier);
/* 1702 */     float t5 = 0.75F * coordModifier;
/*      */     
/* 1704 */     float v0 = t0 * this.blockWidth / coordModifier;
/* 1705 */     float v1 = t1 * this.blockWidth / coordModifier;
/* 1706 */     float v2 = t2 * this.blockWidth / coordModifier;
/* 1707 */     float v3 = t3 * this.blockWidth / coordModifier;
/* 1708 */     float v4 = t4 * this.blockWidth / coordModifier;
/* 1709 */     float v5 = t5 * this.blockWidth / coordModifier;
/*      */     
/* 1711 */     float c0 = 0.0F;
/* 1712 */     float c1 = 0.5F;
/*      */     
/* 1714 */     String seasonApp = this.world.getSeasonManager().getSeasonAppendix();
/*      */ 
/*      */     
/*      */     int xTile;
/*      */ 
/*      */     
/* 1720 */     for (xTile = xTileStart; xTile <= xTileEnd; xTile += this.tileSpan) {
/*      */       
/* 1722 */       float vx0 = (xTile * this.tileWidth);
/*      */       int yTile;
/* 1724 */       for (yTile = yTileStart; yTile <= yTileEnd; yTile += this.tileSpan) {
/*      */         
/* 1726 */         float vy0 = (yTile * this.tileWidth);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1731 */         Tiles.Tile tile = this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile) : (this.terrainBuffer.hasTempType(xTile, yTile) ? this.terrainBuffer.getTempTileType(xTile, yTile) : this.terrainBuffer.getTileType(xTile, yTile));
/*      */         
/* 1733 */         if (!noTransitionTable[tile.getIntId()]) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1744 */           Tiles.Tile other = this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile - this.tileSpan) : (this.terrainBuffer.hasTempType(xTile, yTile - this.tileSpan) ? this.terrainBuffer.getTempTileType(xTile, yTile - this.tileSpan) : this.terrainBuffer.getTileType(xTile, yTile - this.tileSpan));
/* 1745 */           if (other != null && other != tile && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1747 */             if (lastTile != other || primitive == null) {
/*      */               
/* 1749 */               primitive = getPrimitiveIndexed(getTileTexture(this.world, other), (other == null) ? 
/* 1750 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(other), true);
/*      */ 
/*      */               
/* 1753 */               lastTile = other;
/*      */             } 
/* 1755 */             primitive = verifyPrimitiveIndexed(queue, primitive, 8, true);
/* 1756 */             FloatBuffer vbuffer = primitive.vertex.getSystemBuffer();
/*      */             
/* 1758 */             this.vertex[0] = vx0 + v3;
/* 1759 */             this.vertex[1] = vy0 + v0;
/* 1760 */             getColor(xTile + this.tileSpan, yTile, 0.0F);
/* 1761 */             this.vertex[7] = t3;
/* 1762 */             this.vertex[8] = t0;
/* 1763 */             vbuffer.put(this.vertex);
/*      */             
/* 1765 */             this.vertex[0] = vx0 + v2;
/* 1766 */             this.vertex[1] = vy0 + v0;
/* 1767 */             getColor(xTile, yTile, 0.0F);
/* 1768 */             this.vertex[7] = t2;
/* 1769 */             this.vertex[8] = t0;
/* 1770 */             vbuffer.put(this.vertex);
/*      */             
/* 1772 */             this.vertex[0] = vx0 + v4;
/* 1773 */             this.vertex[1] = vy0 + v1;
/* 1774 */             getColor(xTile + this.tileSpan, yTile, 0.5F);
/* 1775 */             this.vertex[7] = t4;
/* 1776 */             this.vertex[8] = t1;
/* 1777 */             vbuffer.put(this.vertex);
/*      */             
/* 1779 */             this.vertex[0] = vx0 + v1;
/* 1780 */             this.vertex[1] = vy0 + v1;
/* 1781 */             getColor(xTile, yTile, 0.5F);
/* 1782 */             this.vertex[7] = t1;
/* 1783 */             this.vertex[8] = t1;
/* 1784 */             vbuffer.put(this.vertex);
/*      */             
/* 1786 */             primitive.num += 2;
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1792 */           other = this.isDistant ? this.terrainBuffer.getTileType(xTile - this.tileSpan, yTile) : (this.terrainBuffer.hasTempType(xTile - this.tileSpan, yTile) ? this.terrainBuffer.getTempTileType(xTile - this.tileSpan, yTile) : this.terrainBuffer.getTileType(xTile - this.tileSpan, yTile));
/* 1793 */           if (other != null && other != tile && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1795 */             if (lastTile != other || primitive == null) {
/*      */               
/* 1797 */               primitive = getPrimitiveIndexed(getTileTexture(this.world, other), (other == null) ? 
/* 1798 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(other), true);
/*      */ 
/*      */               
/* 1801 */               lastTile = other;
/*      */             } 
/* 1803 */             primitive = verifyPrimitiveIndexed(queue, primitive, 8, true);
/* 1804 */             FloatBuffer vbuffer = primitive.vertex.getSystemBuffer();
/*      */             
/* 1806 */             this.vertex[0] = vx0 + v0;
/* 1807 */             this.vertex[1] = vy0 + v2;
/* 1808 */             getColor(xTile, yTile, 0.0F);
/* 1809 */             this.vertex[7] = t0;
/* 1810 */             this.vertex[8] = t2;
/* 1811 */             vbuffer.put(this.vertex);
/*      */             
/* 1813 */             this.vertex[0] = vx0 + v0;
/* 1814 */             this.vertex[1] = vy0 + v3;
/* 1815 */             getColor(xTile, yTile + this.tileSpan, 0.0F);
/* 1816 */             this.vertex[7] = t0;
/* 1817 */             this.vertex[8] = t3;
/* 1818 */             vbuffer.put(this.vertex);
/*      */             
/* 1820 */             this.vertex[0] = vx0 + v1;
/* 1821 */             this.vertex[1] = vy0 + v1;
/* 1822 */             getColor(xTile, yTile, 0.5F);
/* 1823 */             this.vertex[7] = t1;
/* 1824 */             this.vertex[8] = t1;
/* 1825 */             vbuffer.put(this.vertex);
/*      */             
/* 1827 */             this.vertex[0] = vx0 + v1;
/* 1828 */             this.vertex[1] = vy0 + v4;
/* 1829 */             getColor(xTile, yTile + this.tileSpan, 0.5F);
/* 1830 */             this.vertex[7] = t1;
/* 1831 */             this.vertex[8] = t4;
/* 1832 */             vbuffer.put(this.vertex);
/*      */             
/* 1834 */             primitive.num += 2;
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1842 */           other = this.isDistant ? this.terrainBuffer.getTileType(xTile + this.tileSpan, yTile) : (this.terrainBuffer.hasTempType(xTile + this.tileSpan, yTile) ? this.terrainBuffer.getTempTileType(xTile + this.tileSpan, yTile) : this.terrainBuffer.getTileType(xTile + this.tileSpan, yTile));
/* 1843 */           if (other != null && other != tile && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1845 */             if (lastTile != other || primitive == null) {
/*      */               
/* 1847 */               primitive = getPrimitiveIndexed(getTileTexture(this.world, other), (other == null) ? 
/* 1848 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(other), true);
/*      */ 
/*      */               
/* 1851 */               lastTile = other;
/*      */             } 
/* 1853 */             primitive = verifyPrimitiveIndexed(queue, primitive, 8, true);
/* 1854 */             FloatBuffer vbuffer = primitive.vertex.getSystemBuffer();
/*      */             
/* 1856 */             this.vertex[0] = vx0 + v5;
/* 1857 */             this.vertex[1] = vy0 + v3;
/* 1858 */             getColor(xTile + this.tileSpan, yTile + this.tileSpan, 0.0F);
/* 1859 */             this.vertex[7] = t5;
/* 1860 */             this.vertex[8] = t3;
/* 1861 */             vbuffer.put(this.vertex);
/*      */             
/* 1863 */             this.vertex[0] = vx0 + v5;
/* 1864 */             this.vertex[1] = vy0 + v2;
/* 1865 */             getColor(xTile + this.tileSpan, yTile, 0.0F);
/* 1866 */             this.vertex[7] = t5;
/* 1867 */             this.vertex[8] = t2;
/* 1868 */             vbuffer.put(this.vertex);
/*      */             
/* 1870 */             this.vertex[0] = vx0 + v4;
/* 1871 */             this.vertex[1] = vy0 + v4;
/* 1872 */             getColor(xTile + this.tileSpan, yTile + this.tileSpan, 0.5F);
/* 1873 */             this.vertex[7] = t4;
/* 1874 */             this.vertex[8] = t4;
/* 1875 */             vbuffer.put(this.vertex);
/*      */             
/* 1877 */             this.vertex[0] = vx0 + v4;
/* 1878 */             this.vertex[1] = vy0 + v1;
/* 1879 */             getColor(xTile + this.tileSpan, yTile, 0.5F);
/* 1880 */             this.vertex[7] = t4;
/* 1881 */             this.vertex[8] = t1;
/* 1882 */             vbuffer.put(this.vertex);
/*      */             
/* 1884 */             primitive.num += 2;
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1890 */           other = this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile + this.tileSpan) : (this.terrainBuffer.hasTempType(xTile, yTile + this.tileSpan) ? this.terrainBuffer.getTempTileType(xTile, yTile + this.tileSpan) : this.terrainBuffer.getTileType(xTile, yTile + this.tileSpan));
/* 1891 */           if (other != null && other != tile && !noTransitionTable[other.getIntId()]) {
/*      */             
/* 1893 */             if (lastTile != other || primitive == null) {
/*      */               
/* 1895 */               primitive = getPrimitiveIndexed(getTileTexture(this.world, other), (other == null) ? 
/* 1896 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(other), true);
/*      */ 
/*      */               
/* 1899 */               lastTile = other;
/*      */             } 
/* 1901 */             primitive = verifyPrimitiveIndexed(queue, primitive, 8, true);
/* 1902 */             FloatBuffer vbuffer = primitive.vertex.getSystemBuffer();
/*      */             
/* 1904 */             this.vertex[0] = vx0 + v2;
/* 1905 */             this.vertex[1] = vy0 + v5;
/* 1906 */             getColor(xTile, yTile + this.tileSpan, 0.0F);
/* 1907 */             this.vertex[7] = t2;
/* 1908 */             this.vertex[8] = t5;
/* 1909 */             vbuffer.put(this.vertex);
/*      */             
/* 1911 */             this.vertex[0] = vx0 + v3;
/* 1912 */             this.vertex[1] = vy0 + v5;
/* 1913 */             getColor(xTile + this.tileSpan, yTile + this.tileSpan, 0.0F);
/* 1914 */             this.vertex[7] = t3;
/* 1915 */             this.vertex[8] = t5;
/* 1916 */             vbuffer.put(this.vertex);
/*      */             
/* 1918 */             this.vertex[0] = vx0 + v1;
/* 1919 */             this.vertex[1] = vy0 + v4;
/* 1920 */             getColor(xTile, yTile + this.tileSpan, 0.5F);
/* 1921 */             this.vertex[7] = t1;
/* 1922 */             this.vertex[8] = t4;
/* 1923 */             vbuffer.put(this.vertex);
/*      */             
/* 1925 */             this.vertex[0] = vx0 + v4;
/* 1926 */             this.vertex[1] = vy0 + v4;
/* 1927 */             getColor(xTile + this.tileSpan, yTile + this.tileSpan, 0.5F);
/* 1928 */             this.vertex[7] = t4;
/* 1929 */             this.vertex[8] = t4;
/* 1930 */             vbuffer.put(this.vertex);
/*      */             
/* 1932 */             primitive.num += 2;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private final Tiles.Tile getTileType(int xTile, int yTile) {
/* 1941 */     return this.isDistant ? this.terrainBuffer.getTileType(xTile, yTile) : (this.terrainBuffer.hasTempType(xTile, yTile) ? this.terrainBuffer
/* 1942 */       .getTempTileType(xTile, yTile) : this.terrainBuffer
/* 1943 */       .getTileType(xTile, yTile));
/*      */   }
/*      */ 
/*      */   
/*      */   private final Tiles.Tile getSecondaryTileType(int xTile, int yTile) {
/* 1948 */     return this.terrainBuffer.getSecondaryType(xTile, yTile);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderNoTransitionTiles(Queue queue, int xTileStart, int yTileStart, int xTileEnd, int yTileEnd, boolean notrans) {
/* 1954 */     Tiles.Tile lastTypeNorm = null;
/* 1955 */     Tiles.Tile lastTypeDiag = null;
/* 1956 */     Primitive primitiveIndexed = null;
/* 1957 */     Primitive primitiveNonIndexed = null;
/*      */ 
/*      */     
/* 1960 */     String seasonApp = this.world.getSeasonManager().getSeasonAppendix();
/*      */     int xTile;
/* 1962 */     for (xTile = xTileStart; xTile <= xTileEnd; xTile += this.tileSpan) {
/*      */       
/* 1964 */       float vx0 = (xTile * this.tileWidth);
/* 1965 */       float vx1 = vx0 + this.blockWidth;
/* 1966 */       float vxMid = vx0 + (this.blockWidth / 2);
/*      */       int yTile;
/* 1968 */       for (yTile = yTileStart; yTile <= yTileEnd; yTile += this.tileSpan) {
/*      */         
/* 1970 */         float vy0 = (yTile * this.tileWidth);
/* 1971 */         float vy1 = vy0 + this.blockWidth;
/* 1972 */         float vyMid = vy0 + (this.blockWidth / 2);
/*      */         
/* 1974 */         Tiles.Tile tile = getTileType(xTile, yTile);
/* 1975 */         TilePropertiesXml.TileProperties tileProperties = properties[tile.getIntId()];
/*      */         
/* 1977 */         boolean isTrans = false;
/* 1978 */         if (noTransitionTable[tile.getIntId()] || !notrans) {
/*      */           int rotation;
/*      */ 
/*      */           
/* 1982 */           if (noTransitionTable[tile.getIntId()])
/*      */           {
/* 1984 */             isTrans = true;
/*      */           }
/*      */ 
/*      */           
/* 1988 */           if (Tiles.isVisibleMineDoor(tile)) {
/*      */             
/* 1990 */             rotation = this.terrainLod.getWorld().getCaveBuffer().getCaveEntranceBorder(xTile, yTile);
/*      */           }
/*      */           else {
/*      */             
/* 1994 */             rotation = -1;
/*      */           } 
/*      */ 
/*      */ 
/*      */           
/* 1999 */           Tiles.TileRoadDirection roadDirection = Tiles.TileRoadDirection.DIR_STRAIGHT;
/* 2000 */           if (tile.isRoad()) {
/*      */ 
/*      */             
/* 2003 */             int roaddir = this.world.getNearTerrainBuffer().getData(xTile, yTile) & 0x7;
/* 2004 */             if (roaddir == 1) {
/* 2005 */               roadDirection = Tiles.TileRoadDirection.DIR_NW;
/* 2006 */             } else if (roaddir == 2) {
/* 2007 */               roadDirection = Tiles.TileRoadDirection.DIR_NE;
/* 2008 */             } else if (roaddir == 3) {
/* 2009 */               roadDirection = Tiles.TileRoadDirection.DIR_SE;
/* 2010 */             } else if (roaddir == 4) {
/* 2011 */               roadDirection = Tiles.TileRoadDirection.DIR_SW;
/*      */             } 
/* 2013 */           }  if (roadDirection != Tiles.TileRoadDirection.DIR_STRAIGHT) {
/*      */             
/* 2015 */             Tiles.Tile secondType = null;
/* 2016 */             Tiles.Tile thirdType = null;
/*      */             
/* 2018 */             primitiveNonIndexed = getPrimitiveNonIndexed((tile == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, tile), (tile == null) ? 
/* 2019 */                 BuiltinTexture.getFlatNormalMap() : getTileNormalMap(tile));
/* 2020 */             lastTypeDiag = tile;
/*      */ 
/*      */             
/* 2023 */             if (roadDirection == Tiles.TileRoadDirection.DIR_NW)
/*      */             {
/*      */               
/* 2026 */               FloatBuffer vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2028 */               this.vertex[0] = vx0;
/* 2029 */               this.vertex[1] = vy0;
/* 2030 */               getColor(tileProperties);
/* 2031 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2032 */               vbuffer.put(this.vertex);
/*      */               
/* 2034 */               this.vertex[0] = vx1;
/* 2035 */               this.vertex[1] = vy0;
/* 2036 */               getColor(tileProperties);
/* 2037 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2038 */               vbuffer.put(this.vertex);
/*      */               
/* 2040 */               this.vertex[0] = vx0;
/* 2041 */               this.vertex[1] = vy1;
/* 2042 */               getColor(tileProperties);
/* 2043 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2044 */               vbuffer.put(this.vertex);
/*      */               
/* 2046 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2049 */               secondType = getSecondaryTileType(xTile, yTile + this.tileSpan);
/*      */               
/* 2051 */               primitiveNonIndexed = getPrimitiveNonIndexed((secondType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, secondType), (secondType == null) ? 
/* 2052 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(secondType));
/* 2053 */               lastTypeDiag = secondType;
/*      */               
/* 2055 */               TilePropertiesXml.TileProperties secondProperties = properties[secondType.getIntId()];
/*      */               
/* 2057 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2059 */               this.vertex[0] = vx0;
/* 2060 */               this.vertex[1] = vy1;
/* 2061 */               getColor(secondProperties);
/* 2062 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2063 */               vbuffer.put(this.vertex);
/*      */               
/* 2065 */               this.vertex[0] = vxMid;
/* 2066 */               this.vertex[1] = vyMid;
/* 2067 */               getColor(secondProperties);
/* 2068 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2069 */               vbuffer.put(this.vertex);
/*      */               
/* 2071 */               this.vertex[0] = vx1;
/* 2072 */               this.vertex[1] = vy1;
/* 2073 */               getColor(secondProperties);
/* 2074 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2075 */               vbuffer.put(this.vertex);
/*      */               
/* 2077 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2080 */               thirdType = getSecondaryTileType(xTile + this.tileSpan, yTile);
/*      */               
/* 2082 */               primitiveNonIndexed = getPrimitiveNonIndexed((thirdType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, thirdType), (thirdType == null) ? 
/* 2083 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(thirdType));
/* 2084 */               lastTypeDiag = thirdType;
/*      */               
/* 2086 */               TilePropertiesXml.TileProperties thirdProperties = properties[thirdType.getIntId()];
/* 2087 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2089 */               this.vertex[0] = vxMid;
/* 2090 */               this.vertex[1] = vyMid;
/* 2091 */               getColor(thirdProperties);
/* 2092 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2093 */               vbuffer.put(this.vertex);
/*      */               
/* 2095 */               this.vertex[0] = vx1;
/* 2096 */               this.vertex[1] = vy0;
/* 2097 */               getColor(thirdProperties);
/* 2098 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2099 */               vbuffer.put(this.vertex);
/*      */               
/* 2101 */               this.vertex[0] = vx1;
/* 2102 */               this.vertex[1] = vy1;
/* 2103 */               getColor(thirdProperties);
/* 2104 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2105 */               vbuffer.put(this.vertex);
/*      */               
/* 2107 */               primitiveNonIndexed.num++;
/*      */             }
/* 2109 */             else if (roadDirection == Tiles.TileRoadDirection.DIR_NE)
/*      */             {
/*      */               
/* 2112 */               FloatBuffer vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2114 */               this.vertex[0] = vx0;
/* 2115 */               this.vertex[1] = vy0;
/* 2116 */               getColor(tileProperties);
/* 2117 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2118 */               vbuffer.put(this.vertex);
/*      */               
/* 2120 */               this.vertex[0] = vx1;
/* 2121 */               this.vertex[1] = vy0;
/* 2122 */               getColor(tileProperties);
/* 2123 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2124 */               vbuffer.put(this.vertex);
/*      */               
/* 2126 */               this.vertex[0] = vx1;
/* 2127 */               this.vertex[1] = vy1;
/* 2128 */               getColor(tileProperties);
/* 2129 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2130 */               vbuffer.put(this.vertex);
/*      */               
/* 2132 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2135 */               secondType = getSecondaryTileType(xTile, yTile + this.tileSpan);
/*      */               
/* 2137 */               primitiveNonIndexed = getPrimitiveNonIndexed((secondType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, secondType), (secondType == null) ? 
/* 2138 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(secondType));
/* 2139 */               lastTypeDiag = secondType;
/*      */               
/* 2141 */               TilePropertiesXml.TileProperties secondProperties = properties[secondType.getIntId()];
/* 2142 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2144 */               this.vertex[0] = vx0;
/* 2145 */               this.vertex[1] = vy1;
/* 2146 */               getColor(secondProperties);
/* 2147 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2148 */               vbuffer.put(this.vertex);
/*      */               
/* 2150 */               this.vertex[0] = vxMid;
/* 2151 */               this.vertex[1] = vyMid;
/* 2152 */               getColor(secondProperties);
/* 2153 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2154 */               vbuffer.put(this.vertex);
/*      */               
/* 2156 */               this.vertex[0] = vx1;
/* 2157 */               this.vertex[1] = vy1;
/* 2158 */               getColor(secondProperties);
/* 2159 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2160 */               vbuffer.put(this.vertex);
/*      */               
/* 2162 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2165 */               thirdType = getSecondaryTileType(xTile - this.tileSpan, yTile);
/*      */               
/* 2167 */               primitiveNonIndexed = getPrimitiveNonIndexed((thirdType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, thirdType), (thirdType == null) ? 
/* 2168 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(thirdType));
/* 2169 */               lastTypeDiag = thirdType;
/*      */               
/* 2171 */               TilePropertiesXml.TileProperties thirdProperties = properties[thirdType.getIntId()];
/*      */               
/* 2173 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2175 */               this.vertex[0] = vx0;
/* 2176 */               this.vertex[1] = vy0;
/* 2177 */               getColor(thirdProperties);
/* 2178 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2179 */               vbuffer.put(this.vertex);
/*      */               
/* 2181 */               this.vertex[0] = vxMid;
/* 2182 */               this.vertex[1] = vyMid;
/* 2183 */               getColor(thirdProperties);
/* 2184 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2185 */               vbuffer.put(this.vertex);
/*      */               
/* 2187 */               this.vertex[0] = vx0;
/* 2188 */               this.vertex[1] = vy1;
/* 2189 */               getColor(thirdProperties);
/* 2190 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2191 */               vbuffer.put(this.vertex);
/*      */               
/* 2193 */               primitiveNonIndexed.num++;
/*      */             }
/* 2195 */             else if (roadDirection == Tiles.TileRoadDirection.DIR_SE)
/*      */             {
/*      */               
/* 2198 */               FloatBuffer vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2200 */               this.vertex[0] = vx0;
/* 2201 */               this.vertex[1] = vy1;
/* 2202 */               getColor(tileProperties);
/* 2203 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2204 */               vbuffer.put(this.vertex);
/*      */               
/* 2206 */               this.vertex[0] = vx1;
/* 2207 */               this.vertex[1] = vy0;
/* 2208 */               getColor(tileProperties);
/* 2209 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2210 */               vbuffer.put(this.vertex);
/*      */               
/* 2212 */               this.vertex[0] = vx1;
/* 2213 */               this.vertex[1] = vy1;
/* 2214 */               getColor(tileProperties);
/* 2215 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2216 */               vbuffer.put(this.vertex);
/*      */               
/* 2218 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2221 */               secondType = getSecondaryTileType(xTile, yTile - this.tileSpan);
/*      */               
/* 2223 */               primitiveNonIndexed = getPrimitiveNonIndexed((secondType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, secondType), (secondType == null) ? 
/* 2224 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(secondType));
/* 2225 */               lastTypeDiag = secondType;
/*      */               
/* 2227 */               TilePropertiesXml.TileProperties secondProperties = properties[secondType.getIntId()];
/* 2228 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2230 */               this.vertex[0] = vx0;
/* 2231 */               this.vertex[1] = vy0;
/* 2232 */               getColor(secondProperties);
/* 2233 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2234 */               vbuffer.put(this.vertex);
/*      */               
/* 2236 */               this.vertex[0] = vx1;
/* 2237 */               this.vertex[1] = vy0;
/* 2238 */               getColor(secondProperties);
/* 2239 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2240 */               vbuffer.put(this.vertex);
/*      */               
/* 2242 */               this.vertex[0] = vxMid;
/* 2243 */               this.vertex[1] = vyMid;
/* 2244 */               getColor(secondProperties);
/* 2245 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2246 */               vbuffer.put(this.vertex);
/*      */               
/* 2248 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2251 */               thirdType = getSecondaryTileType(xTile - this.tileSpan, yTile);
/*      */               
/* 2253 */               primitiveNonIndexed = getPrimitiveNonIndexed((thirdType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, thirdType), (thirdType == null) ? 
/* 2254 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(thirdType));
/* 2255 */               lastTypeDiag = thirdType;
/*      */               
/* 2257 */               TilePropertiesXml.TileProperties thirdProperties = properties[thirdType.getIntId()];
/*      */               
/* 2259 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2261 */               this.vertex[0] = vx0;
/* 2262 */               this.vertex[1] = vy0;
/* 2263 */               getColor(thirdProperties);
/* 2264 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2265 */               vbuffer.put(this.vertex);
/*      */               
/* 2267 */               this.vertex[0] = vxMid;
/* 2268 */               this.vertex[1] = vyMid;
/* 2269 */               getColor(thirdProperties);
/* 2270 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2271 */               vbuffer.put(this.vertex);
/*      */               
/* 2273 */               this.vertex[0] = vx0;
/* 2274 */               this.vertex[1] = vy1;
/* 2275 */               getColor(thirdProperties);
/* 2276 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2277 */               vbuffer.put(this.vertex);
/*      */               
/* 2279 */               primitiveNonIndexed.num++;
/*      */             }
/*      */             else
/*      */             {
/* 2283 */               FloatBuffer vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2285 */               this.vertex[0] = vx0;
/* 2286 */               this.vertex[1] = vy0;
/* 2287 */               getColor(tileProperties);
/* 2288 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2289 */               vbuffer.put(this.vertex);
/*      */               
/* 2291 */               this.vertex[0] = vx1;
/* 2292 */               this.vertex[1] = vy1;
/* 2293 */               getColor(tileProperties);
/* 2294 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2295 */               vbuffer.put(this.vertex);
/*      */               
/* 2297 */               this.vertex[0] = vx0;
/* 2298 */               this.vertex[1] = vy1;
/* 2299 */               getColor(tileProperties);
/* 2300 */               getTexCoord(0.0F, 1.0F, rotation);
/* 2301 */               vbuffer.put(this.vertex);
/*      */               
/* 2303 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2306 */               secondType = getSecondaryTileType(xTile, yTile - this.tileSpan);
/*      */               
/* 2308 */               primitiveNonIndexed = getPrimitiveNonIndexed((secondType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, secondType), (secondType == null) ? 
/* 2309 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(secondType));
/* 2310 */               lastTypeDiag = secondType;
/*      */               
/* 2312 */               TilePropertiesXml.TileProperties secondProperties = properties[secondType.getIntId()];
/* 2313 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2315 */               this.vertex[0] = vx0;
/* 2316 */               this.vertex[1] = vy0;
/* 2317 */               getColor(secondProperties);
/* 2318 */               getTexCoord(0.0F, 0.0F, rotation);
/* 2319 */               vbuffer.put(this.vertex);
/*      */               
/* 2321 */               this.vertex[0] = vx1;
/* 2322 */               this.vertex[1] = vy0;
/* 2323 */               getColor(secondProperties);
/* 2324 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2325 */               vbuffer.put(this.vertex);
/*      */               
/* 2327 */               this.vertex[0] = vxMid;
/* 2328 */               this.vertex[1] = vyMid;
/* 2329 */               getColor(secondProperties);
/* 2330 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2331 */               vbuffer.put(this.vertex);
/*      */               
/* 2333 */               primitiveNonIndexed.num++;
/*      */ 
/*      */               
/* 2336 */               thirdType = getSecondaryTileType(xTile + this.tileSpan, yTile);
/*      */               
/* 2338 */               primitiveNonIndexed = getPrimitiveNonIndexed((thirdType == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, thirdType), (thirdType == null) ? 
/* 2339 */                   BuiltinTexture.getFlatNormalMap() : getTileNormalMap(thirdType));
/* 2340 */               lastTypeDiag = thirdType;
/*      */               
/* 2342 */               TilePropertiesXml.TileProperties thirdProperties = properties[thirdType.getIntId()];
/* 2343 */               vbuffer = primitiveNonIndexed.vertex.getSystemBuffer();
/*      */               
/* 2345 */               this.vertex[0] = vxMid;
/* 2346 */               this.vertex[1] = vyMid;
/* 2347 */               getColor(thirdProperties);
/* 2348 */               getTexCoord(0.5F, 0.5F, rotation);
/* 2349 */               vbuffer.put(this.vertex);
/*      */               
/* 2351 */               this.vertex[0] = vx1;
/* 2352 */               this.vertex[1] = vy0;
/* 2353 */               getColor(thirdProperties);
/* 2354 */               getTexCoord(1.0F, 0.0F, rotation);
/* 2355 */               vbuffer.put(this.vertex);
/*      */               
/* 2357 */               this.vertex[0] = vx1;
/* 2358 */               this.vertex[1] = vy1;
/* 2359 */               getColor(thirdProperties);
/* 2360 */               getTexCoord(1.0F, 1.0F, rotation);
/* 2361 */               vbuffer.put(this.vertex);
/*      */               
/* 2363 */               primitiveNonIndexed.num++;
/*      */             }
/*      */           
/*      */           }
/*      */           else {
/*      */             
/* 2369 */             primitiveIndexed = getPrimitiveIndexed((tile == null) ? BuiltinTexture.getWhite() : getTileTexture(this.world, tile), (tile == null) ? 
/* 2370 */                 BuiltinTexture.getFlatNormalMap() : getTileNormalMap(tile), false);
/* 2371 */             lastTypeNorm = tile;
/*      */ 
/*      */             
/* 2374 */             primitiveIndexed = verifyPrimitiveIndexed(queue, primitiveIndexed, 2, false);
/*      */             
/* 2376 */             FloatBuffer vbuffer = primitiveIndexed.vertex.getSystemBuffer();
/* 2377 */             this.vertex[0] = vx0;
/* 2378 */             this.vertex[1] = vy0;
/* 2379 */             getColor(tileProperties);
/*      */             
/* 2381 */             getTexCoord(0.0F, 0.0F, rotation);
/* 2382 */             vbuffer.put(this.vertex);
/*      */             
/* 2384 */             this.vertex[0] = vx1;
/* 2385 */             this.vertex[1] = vy0;
/* 2386 */             getColor(tileProperties);
/* 2387 */             getTexCoord(1.0F, 0.0F, rotation);
/* 2388 */             vbuffer.put(this.vertex);
/*      */             
/* 2390 */             this.vertex[0] = vx0;
/* 2391 */             this.vertex[1] = vy1;
/* 2392 */             getColor(tileProperties);
/* 2393 */             getTexCoord(0.0F, 1.0F, rotation);
/* 2394 */             vbuffer.put(this.vertex);
/*      */             
/* 2396 */             this.vertex[0] = vx1;
/* 2397 */             this.vertex[1] = vy1;
/* 2398 */             getColor(xTile + this.tileSpan, yTile + this.tileSpan, 0.6F);
/* 2399 */             getColor(tileProperties);
/* 2400 */             getTexCoord(1.0F, 1.0F, rotation);
/* 2401 */             vbuffer.put(this.vertex);
/*      */             
/* 2403 */             primitiveIndexed.num += 2;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private static TilePropertiesXml.TileProperties getTileProperties(Tiles.Tile tile) {
/* 2411 */     return properties[tile.getIntId()];
/*      */   }
/*      */ 
/*      */   
/*      */   public static Texture getTileTexture(World world, Tiles.Tile tile) {
/* 2416 */     if (textures[tile.getIntId()] == null) {
/*      */       
/* 2418 */       String seasonApp = world.getSeasonManager().getSeasonAppendix();
/* 2419 */       textureNames[tile.getIntId()] = tile.getTextureResource() + seasonApp;
/* 2420 */       textures[tile.getIntId()] = (Texture)ResourceTextureLoader.getResidentTexture(textureNames[tile.getIntId()], true);
/*      */       
/* 2422 */       properties[tile.getIntId()] = TilePropertiesXml.findTile(textureNames[tile.getIntId()]);
/*      */     } 
/* 2424 */     return textures[tile.getIntId()];
/*      */   }
/*      */ 
/*      */   
/*      */   public static Texture getTileNormalMap(Tiles.Tile tile) {
/* 2429 */     if (textures[tile.getIntId()] != null && normalMaps[tile.getIntId()] == null) {
/*      */       
/* 2431 */       ResourceTexture tex = (ResourceTexture)textures[tile.getIntId()];
/* 2432 */       String[] spl = tex.getUrl().getFilePath().split("/");
/* 2433 */       String filename = spl[spl.length - 1];
/*      */ 
/*      */       
/*      */       try {
/* 2437 */         ResourceUrl newUrl = tex.getUrl().derive(filename.replace(".dds", "_n.dds").replace(".png", "_n.png"));
/* 2438 */         Object key = new Object();
/* 2439 */         ResourceTextureLoader.prepareTexture(newUrl, key, true);
/* 2440 */         ResourceTexture ntex = ResourceTextureLoader.getPreparedTexture(newUrl, key);
/*      */         
/* 2442 */         normalMaps[tile.getIntId()] = (Texture)ntex;
/*      */       }
/* 2444 */       catch (Exception e) {
/*      */ 
/*      */         
/*      */         try {
/* 2448 */           ResourceUrl newUrl = tex.getUrl().derive(filename.replace(".dds", "_n.png"));
/* 2449 */           Object key = new Object();
/* 2450 */           ResourceTextureLoader.prepareTexture(newUrl, key, true);
/* 2451 */           ResourceTexture ntex = ResourceTextureLoader.getPreparedTexture(newUrl, key);
/*      */           
/* 2453 */           normalMaps[tile.getIntId()] = (Texture)ntex;
/*      */         }
/* 2455 */         catch (Exception ee) {
/*      */           
/* 2457 */           normalMaps[tile.getIntId()] = BuiltinTexture.getFlatNormalMap();
/*      */         } 
/*      */       } 
/* 2460 */       properties[tile.getIntId()] = TilePropertiesXml.findTile(textureNames[tile.getIntId()]);
/*      */       
/* 2462 */       textureNormalmap.put(textures[tile.getIntId()], normalMaps[tile.getIntId()]);
/*      */     } 
/* 2464 */     return normalMaps[tile.getIntId()];
/*      */   }
/*      */ 
/*      */   
/*      */   public static void reloadNormalMaps() {
/* 2469 */     for (int i = 0; i < normalMaps.length; i++)
/* 2470 */       normalMaps[i] = null; 
/* 2471 */     for (Tiles.Tile tile : Tiles.Tile.getTiles()) {
/*      */       
/* 2473 */       if (tile != null) {
/* 2474 */         getTileNormalMap(tile);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void getTexCoord(float xCoord, float yCoord, int rotation) {
/*      */     float tx, ty;
/* 2483 */     switch (rotation) {
/*      */       
/*      */       case 1:
/* 2486 */         tx = 1.0F - yCoord;
/* 2487 */         ty = xCoord;
/*      */         break;
/*      */       case 3:
/* 2490 */         tx = yCoord;
/* 2491 */         ty = 1.0F - xCoord;
/*      */         break;
/*      */       case 2:
/* 2494 */         tx = 1.0F - xCoord;
/* 2495 */         ty = 1.0F - yCoord;
/*      */         break;
/*      */ 
/*      */       
/*      */       default:
/* 2500 */         tx = xCoord;
/* 2501 */         ty = yCoord;
/*      */         break;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2511 */     int coordModifier = this.isDistant ? 16 : 1;
/* 2512 */     this.vertex[7] = tx * coordModifier;
/* 2513 */     this.vertex[8] = ty * coordModifier;
/*      */   }
/*      */ 
/*      */   
/*      */   private void getColor(TilePropertiesXml.TileProperties properties) {
/* 2518 */     if (Options.useGLSL.disabled()) {
/*      */       
/* 2520 */       this.vertex[3] = 1.0F;
/* 2521 */       this.vertex[4] = 1.0F;
/* 2522 */       this.vertex[5] = 1.0F;
/* 2523 */       this.vertex[6] = 1.0F;
/*      */       return;
/*      */     } 
/* 2526 */     this.vertex[3] = properties.specularLowest;
/* 2527 */     this.vertex[4] = properties.specularRange;
/*      */   }
/*      */ 
/*      */   
/*      */   private void getColor(int x, int y, float alpha) {
/* 2532 */     this.vertex[3] = 1.0F;
/* 2533 */     this.vertex[4] = 1.0F;
/* 2534 */     this.vertex[5] = 1.0F;
/* 2535 */     this.vertex[6] = alpha;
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
/*      */   private final Primitive getPrimitiveIndexed(Texture tex, Texture normalmap, boolean alpha) {
/* 2548 */     if (tex == null)
/*      */     {
/*      */       
/* 2551 */       tex = BuiltinTexture.getWhite();
/*      */     }
/* 2553 */     if (!alpha) {
/*      */       
/* 2555 */       if (this.primitiveCurrent != null && this.primitiveCurrent.texture[0] == tex)
/* 2556 */         return this.primitiveCurrent; 
/* 2557 */       for (Primitive primitive : this.primitivesPending) {
/*      */         
/* 2559 */         if (primitive.texture[0] == tex)
/*      */         {
/* 2561 */           this.primitiveCurrent = primitive;
/* 2562 */           return primitive;
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/* 2568 */       if (this.primitiveCurrentAlpha != null && this.primitiveCurrentAlpha.texture[0] == tex)
/* 2569 */         return this.primitiveCurrentAlpha; 
/* 2570 */       for (Primitive primitive : this.primitivesPendingAlpha) {
/*      */         
/* 2572 */         if (primitive.texture[0] == tex) {
/*      */           
/* 2574 */           this.primitiveCurrentAlpha = primitive;
/* 2575 */           return primitive;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 2580 */     Primitive p = this.queueTexture.reservePrimitive();
/* 2581 */     p.type = this.primitiveBase.type;
/* 2582 */     p.offset = this.primitiveBase.offset;
/* 2583 */     p.depthtest = this.primitiveBase.depthtest;
/* 2584 */     p.depthwrite = this.primitiveBase.depthwrite;
/* 2585 */     p.program = alpha ? null : tileProgram;
/* 2586 */     p.bindings = alpha ? null : tileBindings;
/*      */     
/* 2588 */     p.texture[0] = tex;
/* 2589 */     p.texture[1] = null;
/* 2590 */     p.texture[3] = normalmap;
/*      */     
/* 2592 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 2593 */     p.texturematrix = null;
/* 2594 */     p.num = 0;
/* 2595 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 2596 */     p.depthwrite = false;
/* 2597 */     p.alphatest = Primitive.TestFunc.ALWAYS;
/* 2598 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 2599 */     p.lightManager = null;
/*      */     
/* 2601 */     p.index = this.primitiveBase.index;
/* 2602 */     synchronized (vertexBufferLists) {
/* 2603 */       if (vertexBufferPending.size() > 0) {
/* 2604 */         p.vertex = vertexBufferPending.remove(vertexBufferPending.size() - 1);
/*      */       } else {
/* 2606 */         p.vertex = VertexBuffer.create(VertexBuffer.Usage.TERRAIN, 240, true, false, false, true, false, 2, 0, false, false);
/* 2607 */       }  vertexBufferUsed.add(p.vertex);
/*      */     } 
/* 2609 */     p.vertex.lock();
/*      */     
/* 2611 */     if (!alpha) {
/*      */       
/* 2613 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 2614 */       p.statesort = 2;
/* 2615 */       this.primitiveCurrent = p;
/* 2616 */       this.primitivesPending.add(p);
/*      */     }
/*      */     else {
/*      */       
/* 2620 */       p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 2621 */       p.statesort = 3;
/* 2622 */       this.primitiveCurrentAlpha = p;
/* 2623 */       this.primitivesPendingAlpha.add(p);
/*      */     } 
/*      */     
/* 2626 */     return p;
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
/*      */   private final Primitive getPrimitiveNonIndexed(Texture tex, Texture normalmap) {
/* 2639 */     if (this.primitiveCurrentNonIndexed != null && this.primitiveCurrentNonIndexed.texture[0] == tex && this.primitiveCurrentNonIndexed.num + 4 < 80) {
/* 2640 */       return this.primitiveCurrentNonIndexed;
/*      */     }
/* 2642 */     for (Primitive primitive : this.primitivesPendingNonIndexed) {
/*      */       
/* 2644 */       if (primitive.texture[0] == tex && primitive.num + 4 < 80) {
/*      */         
/* 2646 */         this.primitiveCurrentNonIndexed = primitive;
/* 2647 */         return primitive;
/*      */       } 
/*      */     } 
/*      */     
/* 2651 */     Primitive p = this.queueTexture.reservePrimitive();
/* 2652 */     p.type = this.primitiveBase.type;
/* 2653 */     p.offset = this.primitiveBase.offset;
/* 2654 */     p.depthtest = this.primitiveBase.depthtest;
/* 2655 */     p.depthwrite = this.primitiveBase.depthwrite;
/*      */     
/* 2657 */     p.texture[0] = tex;
/* 2658 */     p.texture[1] = null;
/* 2659 */     p.texture[3] = normalmap;
/* 2660 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 2661 */     p.texturematrix = null;
/*      */     
/* 2663 */     p.program = tileProgram;
/* 2664 */     p.bindings = tileBindings;
/* 2665 */     p.num = 0;
/*      */     
/* 2667 */     p.lightManager = null;
/*      */     
/* 2669 */     p.index = null;
/* 2670 */     synchronized (vertexBufferLists) {
/* 2671 */       if (vertexBufferPending.size() > 0) {
/* 2672 */         p.vertex = vertexBufferPending.remove(vertexBufferPending.size() - 1);
/*      */       } else {
/* 2674 */         p.vertex = VertexBuffer.create(VertexBuffer.Usage.TERRAIN, 240, true, false, false, true, false, 2, 0, false, false);
/* 2675 */       }  vertexBufferUsed.add(p.vertex);
/*      */     } 
/* 2677 */     p.vertex.lock();
/*      */     
/* 2679 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 2680 */     p.statesort = 2;
/* 2681 */     this.primitiveCurrentNonIndexed = p;
/* 2682 */     this.primitivesPendingNonIndexed.add(p);
/*      */     
/* 2684 */     return p;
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
/*      */   private final Primitive verifyPrimitiveIndexed(Queue queue, Primitive primitive, int numAdd, boolean alpha) {
/* 2696 */     if (primitive == null)
/* 2697 */       return null; 
/* 2698 */     if (primitive.num + numAdd <= 120) {
/* 2699 */       return primitive;
/*      */     }
/* 2701 */     primitive.vertex.unlock();
/*      */     
/* 2703 */     if (useNormalMaps()) {
/*      */       
/* 2705 */       Primitive pn = this.queueNormalMap.reservePrimitive();
/* 2706 */       pn.copyFrom(primitive);
/* 2707 */       pn.texture[0] = pn.texture[3];
/* 2708 */       pn.texture[3] = null;
/* 2709 */       this.queueNormalMap.queue(pn, this.modelMatrix);
/*      */     } 
/*      */     
/* 2712 */     queue.queue(primitive, this.modelMatrix);
/*      */ 
/*      */ 
/*      */     
/* 2716 */     if (!alpha) {
/*      */       
/* 2718 */       this.primitivesPending.remove(primitive);
/* 2719 */       this.primitiveCurrent = null;
/*      */     }
/*      */     else {
/*      */       
/* 2723 */       this.primitivesPendingAlpha.remove(primitive);
/* 2724 */       this.primitiveCurrentAlpha = null;
/*      */     } 
/*      */     
/* 2727 */     return getPrimitiveIndexed(primitive.texture[0], primitive.texture[3], alpha);
/*      */   }
/*      */ 
/*      */   
/*      */   public final Texture getTexture() {
/* 2732 */     return this.placeholderTexture;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Texture getNormalMap() {
/* 2737 */     return useNormalMaps() ? this.placeholderTexture : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean useNormalMaps() {
/* 2742 */     return (GLHelper.useNormalMaps() && this.terrainLod.getDetail() < 5);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDirty(int x0, int y0, int x1, int y1) {
/* 2747 */     if (!this.dirty) {
/*      */       
/* 2749 */       this.xDirty0 = x0;
/* 2750 */       this.yDirty0 = y0;
/* 2751 */       this.xDirty1 = x1;
/* 2752 */       this.yDirty1 = y1;
/* 2753 */       this.dirty = true;
/*      */     }
/*      */     else {
/*      */       
/* 2757 */       if (this.xDirty0 > x0)
/* 2758 */         this.xDirty0 = x0; 
/* 2759 */       if (this.yDirty0 > y0) {
/* 2760 */         this.yDirty0 = y0;
/*      */       }
/* 2762 */       if (this.xDirty1 < x1)
/* 2763 */         this.xDirty1 = x1; 
/* 2764 */       if (this.yDirty1 < y1) {
/* 2765 */         this.yDirty1 = y1;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void refresh() {
/* 2771 */     this.forceFull = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void patchTerrainPrimitiveTextures(Queue queue) {
/* 2776 */     Primitive[] q = queue.getQueue();
/* 2777 */     for (int ip = 0; ip < queue.getQueueCount(); ip++) {
/*      */       
/* 2779 */       Primitive p = q[ip];
/* 2780 */       if (p.texture[0] == this.placeholderTexture)
/*      */       {
/* 2782 */         p.texture[0] = this.offscreen.getTexture();
/*      */       }
/* 2784 */       if (p.texture[3] == this.placeholderTexture)
/*      */       {
/* 2786 */         p.texture[3] = this.normalMap.getTexture();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onJobComplete(int token) {
/* 2794 */     if (token == this.jobToken) {
/* 2795 */       this.jobDone = true;
/*      */     } else {
/* 2797 */       throw GameCrashedException.forFailure("Unknown job in terrain texture callback");
/*      */     } 
/*      */   }
/*      */   
/*      */   private static FloatBuffer getPendingBuffer() {
/*      */     FloatBuffer fb;
/* 2803 */     if (uniformsPending.size() > 0) {
/*      */       
/* 2805 */       fb = uniformsPending.remove(uniformsPending.size() - 1);
/*      */     }
/*      */     else {
/*      */       
/* 2809 */       fb = BufferUtils.createFloatBuffer(4);
/*      */     } 
/* 2811 */     uniformsUsed.add(fb);
/* 2812 */     return fb;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\TerrainTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */