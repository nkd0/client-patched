/*      */ package com.wurmonline.client.renderer.backend;
/*      */ 
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.debug.TimeDebug;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.light.LightManager;
/*      */ import com.wurmonline.client.renderer.light.MasterLightManager;
/*      */ import com.wurmonline.client.renderer.shaders.Program;
/*      */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import org.lwjgl.opengl.GL11;
/*      */ import org.lwjgl.opengl.GL13;
/*      */ import org.lwjgl.opengl.GL30;
/*      */ import org.lwjgl.opengl.GL31;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Queue
/*      */ {
/*      */   public static final int QUEUE_FIRST = 0;
/*      */   public static final int QUEUE_STARTUPSCREEN = 0;
/*      */   public static final int QUEUE_PLAYER = 5;
/*      */   public static final int QUEUE_TERRAIN = 10;
/*      */   public static final int QUEUE_CAVE = 15;
/*      */   public static final int QUEUE_SKY = 20;
/*      */   public static final int QUEUE_CAVE_OBJECTS = 25;
/*      */   public static final int QUEUE_STRUCTURES = 30;
/*      */   public static final int QUEUE_OBJECTS = 31;
/*      */   public static final int QUEUE_VEGETATION = 32;
/*      */   public static final int QUEUE_DECORATION = 33;
/*      */   public static final int QUEUE_ACTIVITY = 34;
/*      */   public static final int QUEUE_GRASS = 35;
/*      */   public static final int QUEUE_DEBUG = 36;
/*      */   public static final int QUEUE_SOLIDPARTICLES = 37;
/*      */   public static final int QUEUE_WATERPARTICLES = 38;
/*      */   public static final int QUEUE_WATER = 40;
/*      */   public static final int QUEUE_CAVE_TRANSPARENT = 44;
/*      */   public static final int QUEUE_TRANSPARENT = 45;
/*      */   public static final int QUEUE_OCCLUSION = 50;
/*      */   public static final int QUEUE_WEATHER = 55;
/*      */   public static final int QUEUE_EFFECT = 60;
/*      */   public static final int QUEUE_PARTICLES = 65;
/*      */   public static final int QUEUE_PICK = 70;
/*      */   public static final int QUEUE_POSTPROCESS = 75;
/*      */   public static final int QUEUE_HUD = 80;
/*      */   public static final int QUEUE_LAST = 100;
/*  136 */   public static final String[] queueOrderName = new String[100];
/*      */ 
/*      */   
/*      */   protected Matrix projection;
/*      */ 
/*      */   
/*      */   protected Matrix view;
/*      */ 
/*      */   
/*      */   protected Matrix viewprojection;
/*      */ 
/*      */   
/*      */   protected float fogNear;
/*      */ 
/*      */   
/*      */   protected float fogFar;
/*      */ 
/*      */   
/*      */   protected int fogMode;
/*      */ 
/*      */   
/*      */   protected float fogDensity;
/*      */ 
/*      */   
/*  160 */   protected Color fogColor = new Color();
/*      */ 
/*      */   
/*      */   protected boolean cullBackface;
/*      */ 
/*      */   
/*      */   protected Frustum frustum;
/*      */ 
/*      */   
/*      */   protected MasterLightManager primaryLightManager;
/*      */ 
/*      */   
/*      */   protected LightManager secondaryLightManager;
/*      */ 
/*      */   
/*      */   protected UniformBuffer ubo;
/*      */ 
/*      */   
/*      */   private volatile Primitive[] queue;
/*      */ 
/*      */   
/*      */   private int[] sortedindex;
/*      */ 
/*      */   
/*      */   public int order;
/*      */ 
/*      */   
/*      */   private int queueCount;
/*      */ 
/*      */   
/*      */   private boolean sorted;
/*      */ 
/*      */   
/*      */   private boolean shouldSort;
/*      */ 
/*      */   
/*      */   private int[][] sortbucket;
/*      */ 
/*      */   
/*      */   private int[] sortbucketcount;
/*      */ 
/*      */   
/*      */   public TimeDebug timeDebug;
/*      */ 
/*      */   
/*  205 */   private static Primitive.BlendMode stateBlend = Primitive.BlendMode.OPAQUE;
/*      */ 
/*      */   
/*  208 */   private static int[] stateTex = new int[8];
/*      */ 
/*      */   
/*  211 */   private static Primitive.TexEnv[] stateTexenv = new Primitive.TexEnv[8];
/*      */ 
/*      */   
/*  214 */   private static Primitive.TestFunc stateAlphaTest = Primitive.TestFunc.ALWAYS;
/*      */ 
/*      */   
/*  217 */   private static float stateAlphaVal = 0.0F;
/*      */ 
/*      */   
/*  220 */   private static Primitive.TestFunc stateDepthTest = Primitive.TestFunc.LESSEQUAL;
/*      */ 
/*      */   
/*      */   private static boolean stateDepthWrite = true;
/*      */ 
/*      */   
/*  226 */   private static Program stateProgram = null;
/*      */ 
/*      */   
/*  229 */   private static float stateDepthOffset = 0.0F;
/*      */ 
/*      */   
/*      */   private Primitive[] store;
/*      */   
/*  234 */   private final Primitive fallback = new Primitive();
/*      */ 
/*      */   
/*      */   private int storeCounter;
/*      */ 
/*      */   
/*      */   private boolean modernGL;
/*      */   
/*      */   private boolean deferredShading;
/*      */   
/*      */   private boolean isPlaneReflection;
/*      */   
/*  246 */   private float[] tmp = new float[16384];
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*  251 */     queueOrderName[5] = "Player";
/*  252 */     queueOrderName[10] = "Terrain";
/*  253 */     queueOrderName[15] = "Cave";
/*  254 */     queueOrderName[20] = "Sky";
/*  255 */     queueOrderName[25] = "Cave objects";
/*  256 */     queueOrderName[30] = "Structures";
/*  257 */     queueOrderName[31] = "Objects";
/*  258 */     queueOrderName[32] = "Vegetation";
/*  259 */     queueOrderName[33] = "Decoration";
/*  260 */     queueOrderName[35] = "Grass";
/*  261 */     queueOrderName[40] = "Water";
/*  262 */     queueOrderName[44] = "Cave (transparent)";
/*  263 */     queueOrderName[45] = "Transparent";
/*  264 */     queueOrderName[55] = "Weather";
/*  265 */     queueOrderName[60] = "Effect";
/*  266 */     queueOrderName[65] = "Particles";
/*  267 */     queueOrderName[70] = "Pick";
/*  268 */     queueOrderName[75] = "Postprocess";
/*  269 */     queueOrderName[80] = "HUD";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Queue(int numPrimitives, boolean doSort) {
/*  279 */     int allocPrimitives = Math.max(numPrimitives, 128);
/*      */     
/*  281 */     this.projection = new Matrix();
/*  282 */     this.view = null;
/*  283 */     this.viewprojection = new Matrix();
/*  284 */     this.queue = new Primitive[allocPrimitives];
/*  285 */     this.sortedindex = new int[allocPrimitives];
/*  286 */     this.queueCount = 0;
/*  287 */     this.sorted = false;
/*  288 */     this.cullBackface = true;
/*  289 */     this.shouldSort = doSort;
/*  290 */     this.store = new Primitive[allocPrimitives];
/*  291 */     for (int i = 0; i < this.store.length; i++)
/*  292 */       this.store[i] = new Primitive(); 
/*  293 */     this.storeCounter = 0;
/*      */     
/*  295 */     if (doSort) {
/*      */       
/*  297 */       this.sortbucketcount = new int[256];
/*  298 */       this.sortbucket = new int[256][];
/*  299 */       for (int ibucket = 0; ibucket < 256; ibucket++)
/*  300 */         this.sortbucket[ibucket] = new int[64]; 
/*      */     } 
/*  302 */     setFog(1.0F, 1.0F, 0, 0.0F, Color.BLACK);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Primitive reservePrimitive() {
/*  313 */     if (this.storeCounter >= this.store.length) {
/*      */       
/*  315 */       int newLength = this.store.length * 2;
/*  316 */       if (newLength > 8192)
/*  317 */         newLength = 8192; 
/*  318 */       if (newLength > this.store.length) {
/*  319 */         Primitive[] newStore = new Primitive[newLength];
/*  320 */         System.arraycopy(this.store, 0, newStore, 0, this.store.length);
/*  321 */         for (int i = this.store.length; i < newLength; i++)
/*  322 */           newStore[i] = new Primitive(); 
/*  323 */         this.store = newStore;
/*      */       }
/*      */       else {
/*      */         
/*  327 */         if (this.fallback.destroyBuffers) {
/*      */           
/*  329 */           if (this.fallback.vertex != null) {
/*      */             
/*  331 */             this.fallback.vertex.delete();
/*  332 */             this.fallback.vertex = null;
/*      */           } 
/*  334 */           if (this.fallback.index != null) {
/*      */             
/*  336 */             this.fallback.index.delete();
/*  337 */             this.fallback.index = null;
/*      */           } 
/*      */         } 
/*  340 */         this.fallback.destroyBuffers = false;
/*  341 */         prepareReservedPrimitive(this.fallback);
/*  342 */         this.fallback.queued = true;
/*  343 */         return this.fallback;
/*      */       } 
/*      */     } 
/*  346 */     Primitive p = this.store[this.storeCounter++];
/*  347 */     prepareReservedPrimitive(p);
/*  348 */     return p;
/*      */   }
/*      */ 
/*      */   
/*      */   private void prepareReservedPrimitive(Primitive p) {
/*  353 */     for (int i = 1; i < p.texture.length; i++)
/*      */     {
/*  355 */       p.texture[i] = null;
/*      */     }
/*  357 */     p.program = null;
/*  358 */     p.bindings = null;
/*  359 */     p.lightManager = null;
/*  360 */     if (p.texturematrix != null)
/*  361 */       p.texturematrix.identity(); 
/*  362 */     p.numSecondaryLights = 0;
/*  363 */     p.multipass = null;
/*  364 */     p.offset = 0;
/*  365 */     p.statesort = 0;
/*  366 */     p.destroyBuffers = false;
/*  367 */     p.r = p.g = p.b = p.a = 1.0F;
/*  368 */     p.emissive = null;
/*  369 */     p.specular = null;
/*  370 */     p.shininess = 0.0F;
/*  371 */     p.twosided = false;
/*  372 */     p.nolight = false;
/*  373 */     p.nofog = false;
/*  374 */     p.custom = null;
/*  375 */     p.clipRect = null;
/*  376 */     p.query = null;
/*  377 */     p.queued = false;
/*  378 */     p.index = null;
/*  379 */     p.rarity = 0;
/*  380 */     p.materialInstance = null;
/*  381 */     p.materialInstanceInstanced = null;
/*  382 */     p.instanceCount = 1;
/*  383 */     p.ubo = null;
/*  384 */     p.materialColor = null;
/*  385 */     p.secondaryColor = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix setProjectionMatrix(Matrix mat) {
/*  395 */     this.projection.set(mat);
/*  396 */     if (this.view != null) {
/*  397 */       Matrix.mult(this.projection, this.view, this.viewprojection);
/*      */     } else {
/*  399 */       this.viewprojection.set(this.projection);
/*      */     } 
/*  401 */     return this.projection;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix getProjectionMatrix() {
/*  410 */     return this.projection;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Matrix getViewProjectionMatrix() {
/*  415 */     return this.viewprojection;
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
/*      */   public final Matrix setViewMatrix(Matrix mat) {
/*  428 */     if (mat == null) {
/*  429 */       this.view = null;
/*  430 */     } else if (this.view == null) {
/*  431 */       this.view = new Matrix(mat);
/*      */     } else {
/*  433 */       this.view.set(mat);
/*      */     } 
/*  435 */     if (this.view != null)
/*  436 */       Matrix.mult(this.projection, this.view, this.viewprojection); 
/*  437 */     return this.view;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Matrix getViewMatrix() {
/*  446 */     return this.view;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setBackfaceCulling(boolean enabled) {
/*  455 */     this.cullBackface = enabled;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean getBackfaceCulling() {
/*  464 */     return this.cullBackface;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Frustum setFrustum(Frustum frustum) {
/*  474 */     this.frustum = frustum;
/*  475 */     return this.frustum;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Frustum getFrustum() {
/*  484 */     return this.frustum;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final LightManager setPrimaryLightManager(MasterLightManager lightManager) {
/*  494 */     this.primaryLightManager = lightManager;
/*  495 */     return (LightManager)this.primaryLightManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final MasterLightManager getPrimaryLightManager() {
/*  504 */     return this.primaryLightManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final LightManager setSecondaryLightManager(LightManager lightManager) {
/*  514 */     this.secondaryLightManager = lightManager;
/*  515 */     return this.secondaryLightManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final LightManager getSecondaryLightManager() {
/*  524 */     return this.secondaryLightManager;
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
/*      */   public void setFog(float near, float far, int mode, float density, Color color) {
/*  539 */     this.fogNear = near;
/*  540 */     this.fogFar = far;
/*  541 */     this.fogMode = mode;
/*  542 */     this.fogDensity = density;
/*  543 */     this.fogColor.set(color);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDefaultFog(float fogginess, Color color) {
/*  554 */     float ff = fogginess * 0.9F;
/*  555 */     ff = ff * ff * ff * ff * ff * ff * ff;
/*  556 */     float density = ff + 2.0E-4F;
/*      */     
/*  558 */     float fogScale = 1.0F - fogginess;
/*  559 */     if (Options.prettyWeather.value()) {
/*      */       
/*  561 */       fogScale = fogScale * fogScale * fogScale;
/*      */     }
/*      */     else {
/*      */       
/*  565 */       fogScale *= fogScale;
/*      */     } 
/*  567 */     fogScale = 1.0F - fogScale;
/*      */     
/*  569 */     setFog(0.0F, 8000.0F, 1, density, color);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNoFog() {
/*  577 */     setFog(0.0F, 8000.0F, 1, 0.0F, Color.BLACK);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clear() {
/*  586 */     for (int iidx = 0; iidx < this.queueCount; iidx++) {
/*      */       
/*  588 */       Primitive p = this.queue[iidx];
/*  589 */       if (p != null)
/*      */       {
/*  591 */         if (p.destroyBuffers) {
/*      */           
/*  593 */           if (p.vertex != null) {
/*      */             
/*  595 */             p.vertex.delete();
/*  596 */             p.vertex = null;
/*      */           } 
/*  598 */           if (p.index != null) {
/*      */             
/*  600 */             p.index.delete();
/*  601 */             p.index = null;
/*      */           } 
/*  603 */           p.destroyBuffers = false;
/*      */         }  } 
/*      */     } 
/*  606 */     if (this.fallback.destroyBuffers) {
/*      */       
/*  608 */       if (this.fallback.vertex != null) {
/*      */         
/*  610 */         this.fallback.vertex.delete();
/*  611 */         this.fallback.vertex = null;
/*      */       } 
/*  613 */       if (this.fallback.index != null) {
/*      */         
/*  615 */         this.fallback.index.delete();
/*  616 */         this.fallback.index = null;
/*      */       } 
/*  618 */       this.fallback.destroyBuffers = false;
/*      */     } 
/*  620 */     this.queueCount = 0;
/*  621 */     this.sorted = false;
/*  622 */     this.storeCounter = 0;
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
/*      */   public final void queue(Primitive primitive, Matrix model) {
/*  635 */     if (primitive.isValid() && this.queue != null && !primitive.queued) {
/*      */       
/*  637 */       primitive.queued = true;
/*  638 */       primitive.model = (model != null) ? model : Matrix.identityMatrix;
/*  639 */       if (isModern()) {
/*      */         
/*  641 */         if (primitive.mvp == null)
/*  642 */           primitive.mvp = new Matrix(); 
/*  643 */         if (model == null) {
/*  644 */           primitive.mvp.set(this.viewprojection);
/*      */         } else {
/*  646 */           Matrix.mult(this.viewprojection, model, primitive.mvp);
/*      */         } 
/*  648 */         if (primitive.statesort == 0) {
/*  649 */           primitive.calcState();
/*      */         }
/*      */       } else {
/*      */         
/*  653 */         if (primitive.modelview == null)
/*  654 */           primitive.modelview = new Matrix(); 
/*  655 */         if (model == null) {
/*  656 */           primitive.modelview.set(this.view);
/*  657 */         } else if (this.view == null) {
/*  658 */           primitive.modelview.set(model);
/*      */         } else {
/*  660 */           Matrix.mult(this.view, model, primitive.modelview);
/*  661 */         }  if (primitive.statesort == 0) {
/*  662 */           primitive.calcState();
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  668 */       if (this.queueCount == this.queue.length) {
/*      */         
/*  670 */         Primitive[] oldq = this.queue;
/*  671 */         int[] olds = this.sortedindex;
/*      */         
/*  673 */         this.queue = new Primitive[this.queueCount * 2];
/*  674 */         this.sortedindex = new int[this.queueCount * 2];
/*      */         
/*  676 */         System.arraycopy(oldq, 0, this.queue, 0, this.queueCount);
/*  677 */         System.arraycopy(olds, 0, this.sortedindex, 0, this.queueCount);
/*      */       } 
/*      */       
/*  680 */       this.queue[this.queueCount++] = primitive;
/*      */     }
/*  682 */     else if (primitive.destroyBuffers) {
/*      */       
/*  684 */       if (primitive.vertex != null) {
/*      */         
/*  686 */         primitive.vertex.delete();
/*  687 */         primitive.vertex = null;
/*      */       } 
/*  689 */       if (primitive.index != null) {
/*      */         
/*  691 */         primitive.index.delete();
/*  692 */         primitive.index = null;
/*      */       } 
/*  694 */       primitive.destroyBuffers = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void sort() {
/*  704 */     if (this.sorted)
/*      */       return; 
/*  706 */     if (!this.shouldSort) {
/*      */       
/*  708 */       for (int iidx = 0; iidx < this.queueCount; iidx++) {
/*  709 */         this.sortedindex[iidx] = iidx;
/*      */       }
/*      */       return;
/*      */     } 
/*  713 */     Primitive[] localQueue = this.queue;
/*  714 */     this.queue = null;
/*      */     
/*  716 */     for (int i = 0; i < this.sortbucket.length; i++) {
/*  717 */       this.sortbucketcount[i] = 0;
/*      */     }
/*  719 */     for (int iloop = 0; iloop < 4; iloop++) {
/*      */       
/*  721 */       int bits = 8 * iloop;
/*  722 */       for (int ip = 0; ip < this.queueCount; ip++) {
/*      */         
/*  724 */         int pidx = (iloop == 0) ? ip : this.sortedindex[ip];
/*  725 */         Primitive p = localQueue[pidx];
/*  726 */         int bucket = (p.statesort >> bits) % 255;
/*  727 */         if (this.sortbucketcount[bucket] >= (this.sortbucket[bucket]).length) {
/*      */           
/*  729 */           int[] oldbucket = this.sortbucket[bucket];
/*  730 */           this.sortbucket[bucket] = new int[oldbucket.length * 2];
/*  731 */           System.arraycopy(oldbucket, 0, this.sortbucket[bucket], 0, oldbucket.length);
/*      */         } 
/*  733 */         this.sortbucketcount[bucket] = this.sortbucketcount[bucket] + 1; this.sortbucket[bucket][this.sortbucketcount[bucket]] = pidx;
/*      */       } 
/*      */       
/*  736 */       int isort = 0;
/*  737 */       for (int ibucket = 0; ibucket < 256; ibucket++) {
/*      */         
/*  739 */         if (this.sortbucketcount[ibucket] > 0)
/*  740 */           System.arraycopy(this.sortbucket[ibucket], 0, this.sortedindex, isort, this.sortbucketcount[ibucket]); 
/*  741 */         isort += this.sortbucketcount[ibucket];
/*  742 */         this.sortbucketcount[ibucket] = 0;
/*      */       } 
/*      */     } 
/*      */     
/*  746 */     boolean debugCheckSort = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  762 */     this.sorted = true;
/*  763 */     this.queue = localQueue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void merge(Queue q) {
/*  772 */     if (q.queueCount <= 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  781 */     if (this.queue.length < this.queueCount + q.queueCount) {
/*      */       
/*  783 */       Primitive[] oldq = this.queue;
/*  784 */       int[] olds = this.sortedindex;
/*  785 */       int oldlen = this.queue.length;
/*      */       
/*  787 */       this.queue = new Primitive[oldlen + q.queueCount];
/*  788 */       this.sortedindex = new int[oldlen * q.queueCount];
/*      */       
/*  790 */       System.arraycopy(oldq, 0, this.queue, 0, this.queueCount);
/*  791 */       System.arraycopy(olds, 0, this.sortedindex, 0, this.queueCount);
/*      */     } 
/*      */     
/*  794 */     System.arraycopy(q.queue, 0, this.queue, this.queueCount, q.queueCount);
/*  795 */     System.arraycopy(q.sortedindex, 0, this.sortedindex, this.queueCount, q.queueCount);
/*      */     
/*  797 */     this.queueCount += q.queueCount;
/*      */     
/*  799 */     this.sorted = false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void doInstancing() {
/*  805 */     Primitive[] localQueue = this.queue;
/*  806 */     if (this.queueCount <= 1) {
/*      */       return;
/*      */     }
/*  809 */     int INSTANCE_THRESHOLD = 10;
/*  810 */     int MAX_INSTANCES = GLHelper.getMaxInstances();
/*  811 */     Primitive lastPrimitive = localQueue[this.sortedindex[0]];
/*  812 */     int startPrimitive = 0;
/*      */     
/*  814 */     for (int i = 1; i < this.queueCount; i++) {
/*      */ 
/*      */       
/*  817 */       Primitive prim = localQueue[this.sortedindex[i]];
/*  818 */       if (prim != null) {
/*      */ 
/*      */         
/*  821 */         int instanceCount = i - startPrimitive;
/*  822 */         boolean breakBatch = (lastPrimitive.texture[0] != prim.texture[0] || lastPrimitive.vertex != prim.vertex || lastPrimitive.num != prim.num || instanceCount >= MAX_INSTANCES);
/*      */ 
/*      */ 
/*      */         
/*  826 */         if (!breakBatch && i == this.queueCount - 1 && instanceCount != MAX_INSTANCES) {
/*      */           
/*  828 */           instanceCount++;
/*  829 */           breakBatch = true;
/*      */         } 
/*  831 */         if (breakBatch) {
/*      */           
/*  833 */           if (instanceCount >= 10 && lastPrimitive.materialInstanceInstanced != null) {
/*      */             
/*  835 */             UniformBuffer ubo = GLPooler.getUBO();
/*  836 */             FloatBuffer fb = ubo.lock();
/*  837 */             Primitive base = null;
/*  838 */             int ai = 0;
/*  839 */             for (int j = startPrimitive; j < startPrimitive + instanceCount; j++) {
/*      */               
/*  841 */               Primitive p = localQueue[this.sortedindex[j]];
/*      */               
/*  843 */               if (p != null) {
/*      */ 
/*      */                 
/*  846 */                 p.model.put(this.tmp, ai);
/*  847 */                 ai += 16;
/*  848 */                 p.mvp.put(this.tmp, ai);
/*  849 */                 ai += 16;
/*  850 */                 this.tmp[ai++] = p.r;
/*  851 */                 this.tmp[ai++] = p.g;
/*  852 */                 this.tmp[ai++] = p.b;
/*  853 */                 this.tmp[ai++] = p.a;
/*      */                 
/*  855 */                 if (p.materialColor != null) {
/*      */                   
/*  857 */                   this.tmp[ai++] = p.materialColor.r;
/*  858 */                   this.tmp[ai++] = p.materialColor.g;
/*  859 */                   this.tmp[ai++] = p.materialColor.b;
/*  860 */                   this.tmp[ai++] = p.materialColor.a;
/*      */                   
/*  862 */                   this.tmp[ai++] = p.secondaryColor.r;
/*  863 */                   this.tmp[ai++] = p.secondaryColor.g;
/*  864 */                   this.tmp[ai++] = p.secondaryColor.b;
/*  865 */                   this.tmp[ai++] = p.secondaryColor.a;
/*      */                 } 
/*      */                 
/*  868 */                 if (j != startPrimitive) {
/*  869 */                   localQueue[this.sortedindex[j]] = null;
/*      */                 } else {
/*  871 */                   base = p;
/*      */                 } 
/*      */               } 
/*  874 */             }  fb.put(this.tmp, 0, ai);
/*  875 */             ubo.unlock();
/*      */             
/*  877 */             if (base != null) {
/*      */               
/*  879 */               base.instanceCount = instanceCount;
/*  880 */               base.ubo = ubo;
/*  881 */               base.materialInstance = base.materialInstanceInstanced;
/*  882 */               base.materialInstanceInstanced = null;
/*  883 */               base.program = base.materialInstance.getProgram();
/*  884 */               base.bindings = base.materialInstance.getProgramBindings(base.program);
/*      */             } 
/*      */           } 
/*  887 */           startPrimitive = i;
/*      */         } 
/*  889 */         lastPrimitive = prim;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public final void render() {
/*      */     boolean useFog;
/*  895 */     Primitive[] localQueue = this.queue;
/*  896 */     this.queue = null;
/*      */     
/*  898 */     initializeState();
/*      */     
/*  900 */     GL11.glMatrixMode(5889);
/*  901 */     GL11.glLoadMatrix(this.projection.getBuffer());
/*      */     
/*  903 */     GL11.glMatrixMode(5890);
/*  904 */     GL11.glLoadIdentity();
/*      */     
/*  906 */     GL11.glMatrixMode(5888);
/*  907 */     if (this.view != null) {
/*  908 */       GL11.glLoadMatrix(this.view.getBuffer());
/*      */     } else {
/*  910 */       GL11.glLoadIdentity();
/*      */     } 
/*  912 */     boolean useLighting = (this.primaryLightManager != null);
/*  913 */     boolean noLighting = false;
/*  914 */     LightManager lightManager = null;
/*  915 */     int lightsFirstPass = 0;
/*  916 */     if (useLighting) {
/*      */       
/*  918 */       GL11.glEnable(2896);
/*  919 */       this.primaryLightManager.setupDominantLight();
/*  920 */       LightManager.disableAllSecondaryLights(true);
/*  921 */       if (Options.useGLSL.disabled())
/*      */       {
/*      */         
/*  924 */         GL11.glEnable(2903);
/*  925 */         GL11.glEnable(2977);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  930 */       GL11.glDisable(2896);
/*  931 */       LightManager.disableAllLights();
/*      */     } 
/*      */     
/*  934 */     boolean reinitPrimaryLight = false;
/*  935 */     boolean reinitSecondaryLight = false;
/*      */     
/*  937 */     if (this.fogDensity > 0.0F) {
/*      */       
/*  939 */       GL11.glFogf(2915, this.fogNear);
/*  940 */       GL11.glFogf(2916, this.fogFar);
/*  941 */       GL11.glFogf(2914, this.fogDensity);
/*  942 */       GL11.glFogi(2917, (this.fogMode == 0) ? 9729 : 2048);
/*  943 */       GL11.glFog(2918, BufferUtil.wrap(this.fogColor.r, this.fogColor.g, this.fogColor.b, this.fogColor.a));
/*  944 */       if (WurmClientBase.isExtensionAvailable("GL_NV_fog_distance"))
/*      */       {
/*  946 */         GL11.glFogi(34138, 34139);
/*      */       }
/*  948 */       GL11.glEnable(2912);
/*  949 */       useFog = true;
/*      */     }
/*      */     else {
/*      */       
/*  953 */       GL11.glFogf(2915, 1.0F);
/*  954 */       GL11.glFogf(2916, 1.0F);
/*  955 */       GL11.glFogf(2914, 0.0F);
/*  956 */       GL11.glFogi(2917, 2048);
/*  957 */       GL11.glFog(2918, Color.BLACK_BUFFER);
/*  958 */       GL11.glDisable(2912);
/*  959 */       useFog = false;
/*      */     } 
/*  961 */     boolean noClip = true;
/*  962 */     boolean noFog = false;
/*  963 */     boolean twosided = !this.cullBackface;
/*  964 */     Matrix texturematrix = null;
/*  965 */     Color emissive = null;
/*  966 */     Color specular = null;
/*      */     
/*  968 */     GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/*  969 */     GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/*      */     
/*  971 */     for (int iidx = 0; iidx < this.queueCount; iidx++) {
/*      */       
/*  973 */       Primitive p = localQueue[this.sortedindex[iidx]];
/*      */       
/*  975 */       Backend.primitiveCount++;
/*  976 */       Backend.primitiveCountQueue[this.order] = Backend.primitiveCountQueue[this.order] + 1;
/*      */       
/*  978 */       p.queued = false;
/*  979 */       if (p.num > 0) {
/*      */ 
/*      */ 
/*      */         
/*  983 */         int startLight = 0;
/*  984 */         int lightsPreviousPass = 0;
/*  985 */         int passCount = 0;
/*  986 */         if (useLighting) {
/*      */           
/*  988 */           if (p.nolight && !noLighting) {
/*      */             
/*  990 */             GL11.glDisable(2896);
/*  991 */             LightManager.disableAllLights();
/*  992 */             noLighting = true;
/*      */           }
/*  994 */           else if (!p.nolight && noLighting) {
/*      */             
/*  996 */             GL11.glEnable(2896);
/*  997 */             this.primaryLightManager.setupDominantLight();
/*  998 */             LightManager.disableAllSecondaryLights(true);
/*  999 */             lightManager = null;
/* 1000 */             noLighting = false;
/*      */           } 
/*      */           
/* 1003 */           if (!noLighting && reinitPrimaryLight) {
/*      */             
/* 1005 */             reinitPrimaryLight = false;
/* 1006 */             this.primaryLightManager.setupDominantLight();
/*      */           } 
/*      */           
/* 1009 */           int i = reinitSecondaryLight | ((this.primaryLightManager != lightManager) ? 1 : 0);
/*      */           
/* 1011 */           if (!noLighting && i != 0) {
/*      */             
/* 1013 */             i = 0;
/* 1014 */             MasterLightManager masterLightManager = this.primaryLightManager;
/* 1015 */             if (masterLightManager != null) {
/*      */               
/* 1017 */               lightsFirstPass = LightManager.getMaxSecondaryLights((LightManager)masterLightManager, 0, null);
/* 1018 */               masterLightManager.setupSecondaryLights(startLight, lightsFirstPass);
/*      */             }
/*      */             else {
/*      */               
/* 1022 */               lightsFirstPass = 0;
/* 1023 */               LightManager.disableAllSecondaryLights(false);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 1028 */         if (noFog && useFog && !p.nofog) {
/*      */           
/* 1030 */           noFog = false;
/* 1031 */           GL11.glEnable(2912);
/*      */         }
/* 1033 */         else if (!noFog && useFog && p.nofog) {
/*      */           
/* 1035 */           noFog = true;
/* 1036 */           GL11.glDisable(2912);
/*      */         } 
/*      */         
/* 1039 */         GL11.glPushMatrix();
/* 1040 */         GL11.glLoadMatrix(p.modelview.getBuffer());
/*      */         
/* 1042 */         if (!p.vertex.bind(false)) {
/*      */           
/* 1044 */           GL11.glPopMatrix();
/*      */         }
/*      */         else {
/*      */           
/* 1048 */           Texture primaryTexture = p.texture[0];
/*      */           
/* 1050 */           int primaryTextureId = (primaryTexture != null) ? primaryTexture.getId() : Backend.defaultTextureId;
/*      */ 
/*      */           
/* 1053 */           GL11.glBindTexture(3553, primaryTextureId);
/*      */ 
/*      */           
/* 1056 */           if (primaryTexture != null) {
/*      */             
/* 1058 */             primaryTexture.tick();
/* 1059 */             if (primaryTexture.needReinit())
/* 1060 */               primaryTexture.reinit(); 
/* 1061 */             if (primaryTexture.needMipmap()) {
/* 1062 */               primaryTexture.generateMipmap();
/*      */             }
/*      */           } 
/* 1065 */           if (p.texenv[0] != stateTexenv[0] && p.program == null) {
/*      */             
/* 1067 */             switch (p.texenv[0]) {
/*      */               
/*      */               case LINES:
/* 1070 */                 GL11.glTexEnvf(8960, 8704, 34160.0F);
/* 1071 */                 GL11.glTexEnvf(8960, 34161, 34478.0F);
/* 1072 */                 GL11.glTexEnvf(8960, 34162, 8448.0F);
/* 1073 */                 GL11.glTexEnvf(8960, 34176, 5890.0F);
/* 1074 */                 GL11.glTexEnvf(8960, 34192, 768.0F);
/* 1075 */                 GL11.glTexEnvf(8960, 34177, 34168.0F);
/* 1076 */                 GL11.glTexEnvf(8960, 34193, 768.0F);
/*      */                 break;
/*      */               case LINELOOP:
/* 1079 */                 GL11.glTexEnvf(8960, 8704, 8448.0F);
/*      */                 break;
/*      */               case LINESTRIP:
/* 1082 */                 GL11.glTexEnvf(8960, 8704, 7681.0F);
/*      */                 break;
/*      */             } 
/* 1085 */             stateTexenv[0] = p.texenv[0];
/*      */           } 
/* 1087 */           if (p.texturematrix != texturematrix) {
/*      */             
/* 1089 */             GL11.glMatrixMode(5890);
/* 1090 */             if (p.texturematrix == null) {
/* 1091 */               GL11.glLoadIdentity();
/*      */             } else {
/* 1093 */               GL11.glLoadMatrix(p.texturematrix.getBuffer());
/* 1094 */             }  texturematrix = p.texturematrix;
/* 1095 */             GL11.glMatrixMode(5888);
/*      */           } 
/*      */           
/* 1098 */           for (int i = 1; i < p.texture.length; i++) {
/*      */             
/* 1100 */             Texture texture = p.texture[i];
/* 1101 */             int textureId = (texture != null) ? texture.getId() : 0;
/*      */ 
/*      */ 
/*      */             
/* 1105 */             GL13.glActiveTexture(33984 + i);
/* 1106 */             GL11.glBindTexture(3553, textureId);
/* 1107 */             if (stateTex[i] == 0 && textureId != 0) {
/* 1108 */               GL11.glEnable(3553);
/* 1109 */             } else if (stateTex[i] != 0 && textureId == 0) {
/* 1110 */               GL11.glDisable(3553);
/*      */             } 
/* 1112 */             if (texture != null) {
/*      */               
/* 1114 */               if (texture.needReinit())
/* 1115 */                 texture.reinit(); 
/* 1116 */               if (texture.needMipmap()) {
/* 1117 */                 texture.generateMipmap();
/*      */               }
/*      */             } 
/* 1120 */             stateTex[i] = textureId;
/*      */             
/* 1122 */             if (textureId != 0 && p.texenv[i] != stateTexenv[i] && p.program == null) {
/*      */               
/* 1124 */               switch (p.texenv[i]) {
/*      */                 
/*      */                 case LINES:
/* 1127 */                   GL11.glTexEnvf(8960, 8704, 34160.0F);
/* 1128 */                   GL11.glTexEnvf(8960, 34161, 34478.0F);
/* 1129 */                   GL11.glTexEnvf(8960, 34162, 8448.0F);
/* 1130 */                   GL11.glTexEnvf(8960, 34176, 5890.0F);
/* 1131 */                   GL11.glTexEnvf(8960, 34192, 768.0F);
/* 1132 */                   GL11.glTexEnvf(8960, 34177, 34168.0F);
/* 1133 */                   GL11.glTexEnvf(8960, 34193, 768.0F);
/*      */                   break;
/*      */                 case LINELOOP:
/* 1136 */                   GL11.glTexEnvf(8960, 8704, 8448.0F);
/*      */                   break;
/*      */                 case LINESTRIP:
/* 1139 */                   GL11.glTexEnvf(8960, 8704, 7681.0F);
/*      */                   break;
/*      */               } 
/* 1142 */               stateTexenv[i] = p.texenv[i];
/*      */             } 
/*      */           } 
/* 1145 */           GL13.glActiveTexture(33984);
/*      */           
/* 1147 */           if (p.materialColor != null) {
/*      */             
/* 1149 */             StateUniformManager.get().setMaterialColor(p.materialColor.r, p.materialColor.g, p.materialColor.b, 1.0F);
/*      */             
/* 1151 */             if (p.secondaryColor != null) {
/* 1152 */               StateUniformManager.get().setSecondaryColor(p.secondaryColor.r, p.secondaryColor.g, p.secondaryColor.b, 1.0F);
/*      */             } else {
/* 1154 */               StateUniformManager.get().setSecondaryColor(1.0F, 1.0F, 1.0F, 1.0F);
/*      */             } 
/*      */           } 
/* 1157 */           if (p.rarity > 0 && p.bindings != null)
/*      */           {
/* 1159 */             p.materialInstance.bindUniformFloat("rarity", p.materialInstance.makeRarityBuffer(p.rarity));
/*      */           }
/*      */           
/* 1162 */           GL11.glColor4f(p.r, p.g, p.b, p.a);
/* 1163 */           if (p.emissive != emissive) {
/*      */             
/* 1165 */             if (p.emissive != null) {
/*      */               
/* 1167 */               GL11.glMaterial(1032, 5632, BufferUtil.wrap(p.emissive.r, p.emissive.g, p.emissive.b, 0.0F));
/*      */             } else {
/*      */               
/* 1170 */               GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/* 1171 */             }  emissive = p.emissive;
/*      */           } 
/* 1173 */           if (p.specular != specular) {
/*      */             
/* 1175 */             if (p.specular != null) {
/*      */               
/* 1177 */               GL11.glMaterial(1032, 4610, BufferUtil.wrap(p.specular.r, p.specular.g, p.specular.b, 0.0F));
/* 1178 */               float clamped = p.shininess * 128.0F;
/* 1179 */               clamped = Math.max(4.0F, Math.min(clamped, 128.0F));
/* 1180 */               GL11.glMaterialf(1032, 5633, clamped);
/*      */             } else {
/*      */               
/* 1183 */               GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/* 1184 */             }  specular = p.specular;
/*      */           } 
/*      */           
/* 1187 */           if (p.blendmode != stateBlend) {
/*      */             
/* 1189 */             switch (p.blendmode) {
/*      */               
/*      */               case LINES:
/* 1192 */                 GL11.glDisable(3042);
/*      */                 break;
/*      */               case LINELOOP:
/* 1195 */                 GL11.glBlendFunc(774, 0);
/* 1196 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case LINESTRIP:
/* 1199 */                 GL11.glBlendFunc(1, 1);
/* 1200 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case POINTS:
/* 1203 */                 GL11.glBlendFunc(770, 771);
/* 1204 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case TRIANGLEFAN:
/* 1207 */                 GL11.glBlendFunc(770, 1);
/* 1208 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case TRIANGLES:
/* 1211 */                 GL11.glBlendFunc(0, 769);
/* 1212 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case TRIANGLESTRIP:
/* 1215 */                 GL11.glBlendFunc(775, 0);
/* 1216 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case QUADS:
/* 1219 */                 GL11.glBlendFunc(769, 1);
/* 1220 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */               case QUADSTRIP:
/* 1223 */                 GL11.glBlendFunc(768, 1);
/* 1224 */                 GL11.glEnable(3042);
/*      */                 break;
/*      */             } 
/* 1227 */             stateBlend = p.blendmode;
/*      */           } 
/*      */           
/* 1230 */           if (p.alphatest != stateAlphaTest || Math.abs(p.alphaval - stateAlphaVal) > 0.01F) {
/*      */             
/* 1232 */             switch (p.alphatest) {
/*      */               
/*      */               case LINES:
/* 1235 */                 GL11.glDisable(3008);
/*      */                 break;
/*      */               
/*      */               case LINELOOP:
/* 1239 */                 GL11.glAlphaFunc(514, p.alphaval);
/* 1240 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */               case LINESTRIP:
/* 1243 */                 GL11.glAlphaFunc(516, p.alphaval);
/* 1244 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */               case POINTS:
/* 1247 */                 GL11.glAlphaFunc(518, p.alphaval);
/* 1248 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */               case TRIANGLEFAN:
/* 1251 */                 GL11.glAlphaFunc(513, p.alphaval);
/* 1252 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */               case TRIANGLES:
/* 1255 */                 GL11.glAlphaFunc(515, p.alphaval);
/* 1256 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */               case TRIANGLESTRIP:
/* 1259 */                 GL11.glAlphaFunc(512, p.alphaval);
/* 1260 */                 GL11.glEnable(3008);
/*      */                 break;
/*      */             } 
/*      */ 
/*      */             
/* 1265 */             stateAlphaTest = p.alphatest;
/* 1266 */             stateAlphaVal = p.alphaval;
/*      */           } 
/*      */           
/* 1269 */           if (p.depthtest != stateDepthTest) {
/*      */             
/* 1271 */             switch (p.depthtest) {
/*      */               
/*      */               case LINES:
/* 1274 */                 GL11.glDepthFunc(519);
/* 1275 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case LINELOOP:
/* 1278 */                 GL11.glDepthFunc(514);
/* 1279 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case LINESTRIP:
/* 1282 */                 GL11.glDepthFunc(516);
/* 1283 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case POINTS:
/* 1286 */                 GL11.glDepthFunc(518);
/* 1287 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case TRIANGLEFAN:
/* 1290 */                 GL11.glDepthFunc(513);
/* 1291 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case TRIANGLES:
/* 1294 */                 GL11.glDepthFunc(515);
/* 1295 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */               case TRIANGLESTRIP:
/* 1298 */                 GL11.glDepthFunc(512);
/* 1299 */                 GL11.glEnable(2929);
/*      */                 break;
/*      */             } 
/*      */ 
/*      */             
/* 1304 */             stateDepthTest = p.depthtest;
/*      */           } 
/*      */           
/* 1307 */           if (p.depthwrite != stateDepthWrite) {
/*      */             
/* 1309 */             GL11.glDepthMask(p.depthwrite);
/* 1310 */             stateDepthWrite = p.depthwrite;
/*      */           } 
/*      */           
/* 1313 */           if (Math.abs(p.depthOffset - stateDepthOffset) > 0.01F) {
/*      */             
/* 1315 */             if (p.depthOffset > 0.0F) {
/*      */               
/* 1317 */               GL11.glEnable(32823);
/* 1318 */               GL11.glPolygonOffset(1.0F, p.depthOffset);
/*      */             }
/* 1320 */             else if (p.depthOffset < 0.0F) {
/*      */               
/* 1322 */               GL11.glEnable(32823);
/* 1323 */               GL11.glPolygonOffset(-1.0F, p.depthOffset);
/*      */             } else {
/*      */               
/* 1326 */               GL11.glDisable(32823);
/* 1327 */             }  stateDepthOffset = p.depthOffset;
/*      */           } 
/*      */           
/* 1330 */           if (p.twosided != twosided && this.cullBackface) {
/*      */             
/* 1332 */             if (p.twosided) {
/* 1333 */               GL11.glDisable(2884);
/*      */             } else {
/* 1335 */               GL11.glEnable(2884);
/* 1336 */             }  twosided = p.twosided;
/*      */           } 
/*      */           
/* 1339 */           if (p.program != stateProgram) {
/*      */             
/* 1341 */             if (stateProgram != null)
/* 1342 */               stateProgram.unbind(); 
/* 1343 */             stateProgram = p.program;
/* 1344 */             if (stateProgram != null)
/* 1345 */               stateProgram.bind(); 
/*      */           } 
/* 1347 */           if (stateProgram != null && p.bindings != null) {
/* 1348 */             p.bindings.bind(p, lightsFirstPass + 1);
/*      */           }
/*      */           
/* 1351 */           if (p.clipRect != null) {
/*      */             
/* 1353 */             p.clipRect.doClip();
/* 1354 */             if (noClip)
/*      */             {
/* 1356 */               GL11.glEnable(3089);
/* 1357 */               noClip = false;
/*      */             }
/*      */           
/* 1360 */           } else if (!noClip) {
/*      */             
/* 1362 */             GL11.glDisable(3089);
/* 1363 */             noClip = true;
/*      */           } 
/*      */           
/* 1366 */           if (p.query != null) {
/* 1367 */             p.query.beginSamples();
/*      */           }
/* 1369 */           if (p.custom != null) {
/* 1370 */             p.custom.preRender(p);
/*      */           }
/* 1372 */           lightsPreviousPass = lightsFirstPass;
/*      */           
/* 1374 */           boolean renderPass = true;
/* 1375 */           while (renderPass) {
/*      */             
/* 1377 */             renderPass = false;
/*      */             
/* 1379 */             int pNum = 0;
/* 1380 */             int pType = 0;
/*      */             
/* 1382 */             switch (p.type) {
/*      */               
/*      */               case LINES:
/* 1385 */                 pNum = p.num * 2;
/* 1386 */                 pType = 1;
/*      */                 break;
/*      */               case LINELOOP:
/* 1389 */                 pNum = p.num;
/* 1390 */                 pType = 2;
/*      */                 break;
/*      */               case LINESTRIP:
/* 1393 */                 pNum = p.num + 1;
/* 1394 */                 pType = 3;
/*      */                 break;
/*      */               case POINTS:
/* 1397 */                 pNum = p.num;
/* 1398 */                 pType = 0;
/*      */                 break;
/*      */               case TRIANGLEFAN:
/* 1401 */                 pNum = p.num + 2;
/* 1402 */                 pType = 6;
/*      */                 break;
/*      */               case TRIANGLES:
/* 1405 */                 pNum = p.num * 3;
/* 1406 */                 pType = 4;
/*      */                 break;
/*      */               case TRIANGLESTRIP:
/* 1409 */                 pNum = p.num + 2;
/* 1410 */                 pType = 5;
/*      */                 break;
/*      */               case QUADS:
/* 1413 */                 pNum = p.num * 4;
/* 1414 */                 pType = 7;
/*      */                 break;
/*      */               case QUADSTRIP:
/* 1417 */                 pNum = p.num * 2 + 2;
/* 1418 */                 pType = 8;
/*      */                 break;
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/* 1424 */             if (p.index == null) {
/*      */               
/* 1426 */               GL11.glDrawArrays(pType, p.offset, pNum);
/*      */             }
/* 1428 */             else if (p.index.inGPU()) {
/*      */               
/* 1430 */               p.index.bind();
/* 1431 */               GL11.glDrawElements(pType, pNum, 5125, p.offset);
/*      */             }
/*      */             else {
/*      */               
/* 1435 */               IndexBuffer.unbind();
/* 1436 */               IntBuffer ibuffer = p.index.getSystemBuffer();
/* 1437 */               ibuffer.position(p.offset);
/* 1438 */               ibuffer.limit(p.offset + pNum);
/* 1439 */               GL11.glDrawElements(pType, ibuffer);
/*      */             } 
/*      */             
/* 1442 */             switch (p.type) {
/*      */               
/*      */               case LINES:
/*      */               case LINELOOP:
/*      */               case LINESTRIP:
/* 1447 */                 Backend.lineCount += p.num;
/*      */               
/*      */               case POINTS:
/* 1450 */                 Backend.pointCount += p.num;
/*      */               
/*      */               case TRIANGLEFAN:
/*      */               case TRIANGLES:
/*      */               case TRIANGLESTRIP:
/* 1455 */                 Backend.triangleCount += p.num;
/* 1456 */                 Backend.triangleCountQueue[this.order] = Backend.triangleCountQueue[this.order] + p.num;
/*      */               
/*      */               case QUADS:
/*      */               case QUADSTRIP:
/* 1460 */                 Backend.triangleCount += p.num * 2;
/* 1461 */                 Backend.triangleCountQueue[this.order] = Backend.triangleCountQueue[this.order] + p.num * 2;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           } 
/* 1540 */           if (p.custom != null) {
/* 1541 */             p.custom.postRender(p);
/*      */           }
/* 1543 */           if (p.query != null) {
/* 1544 */             p.query.endSamples();
/*      */           }
/* 1546 */           GL11.glPopMatrix();
/*      */         } 
/*      */       } 
/*      */     } 
/* 1550 */     GLHelper.checkGlError("Queue render ", this);
/*      */     
/* 1552 */     LightManager.disableAllSecondaryLights(true);
/*      */     
/* 1554 */     restoreState();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1562 */     this.queue = localQueue;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void renderModern() {
/* 1567 */     Primitive[] localQueue = this.queue;
/* 1568 */     this.queue = null;
/*      */     
/* 1570 */     initializeState();
/*      */     
/* 1572 */     boolean twosided = !this.cullBackface;
/*      */     
/* 1574 */     Matrix texturematrix = null;
/*      */     
/* 1576 */     VertexBuffer vertex = null;
/*      */     
/* 1578 */     Texture stateTexPrimary = null;
/* 1579 */     GL11.glBindTexture(3553, 0);
/* 1580 */     GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
/* 1581 */     GL11.glDisable(3008);
/*      */ 
/*      */     
/* 1584 */     for (int i = 1; i < 8; i++) {
/*      */       
/* 1586 */       GL13.glActiveTexture(33984 + i);
/* 1587 */       GL11.glBindTexture(3553, 0);
/* 1588 */       GL11.glDisable(3553);
/* 1589 */       stateTex[i] = 0;
/*      */     } 
/* 1591 */     GL13.glActiveTexture(33984);
/*      */     
/* 1593 */     for (int iidx = 0; iidx < this.queueCount; iidx++) {
/*      */       
/* 1595 */       Primitive p = localQueue[this.sortedindex[iidx]];
/*      */       
/* 1597 */       if (p == null)
/*      */         continue; 
/* 1599 */       Backend.primitiveCount++;
/* 1600 */       Backend.primitiveCountQueue[this.order] = Backend.primitiveCountQueue[this.order] + 1;
/*      */       
/* 1602 */       p.queued = false;
/* 1603 */       if (p.num <= 0)
/*      */         continue; 
/* 1605 */       if (p.program == null) {
/*      */         continue;
/*      */       }
/* 1608 */       if (p.vertex != vertex) {
/*      */         
/* 1610 */         if (!p.vertex.bind(true)) {
/*      */           continue;
/*      */         }
/*      */         
/* 1614 */         vertex = p.vertex;
/*      */       } 
/* 1616 */       Texture primaryTexture = p.texture[0];
/* 1617 */       int primaryTextureId = (primaryTexture != null) ? primaryTexture.getId() : Backend.defaultTextureId;
/*      */       
/* 1619 */       if (stateTexPrimary != primaryTexture) {
/*      */         
/* 1621 */         GL11.glBindTexture(3553, primaryTextureId);
/* 1622 */         stateTexPrimary = primaryTexture;
/*      */         
/* 1624 */         if (primaryTexture != null) {
/*      */           
/* 1626 */           primaryTexture.tick();
/* 1627 */           if (primaryTexture.needReinit())
/* 1628 */             primaryTexture.reinit(); 
/* 1629 */           if (primaryTexture.needMipmap())
/* 1630 */             primaryTexture.generateMipmap(); 
/*      */         } 
/*      */       } 
/* 1633 */       if (p.texenv[0] != stateTexenv[0] && p.program == null) {
/*      */         
/* 1635 */         switch (p.texenv[0]) {
/*      */           
/*      */           case LINES:
/* 1638 */             GL11.glTexEnvf(8960, 8704, 34160.0F);
/* 1639 */             GL11.glTexEnvf(8960, 34161, 34478.0F);
/* 1640 */             GL11.glTexEnvf(8960, 34162, 8448.0F);
/* 1641 */             GL11.glTexEnvf(8960, 34176, 5890.0F);
/* 1642 */             GL11.glTexEnvf(8960, 34192, 768.0F);
/* 1643 */             GL11.glTexEnvf(8960, 34177, 34168.0F);
/* 1644 */             GL11.glTexEnvf(8960, 34193, 768.0F);
/*      */             break;
/*      */           case LINELOOP:
/* 1647 */             GL11.glTexEnvf(8960, 8704, 8448.0F);
/*      */             break;
/*      */           case LINESTRIP:
/* 1650 */             GL11.glTexEnvf(8960, 8704, 7681.0F);
/*      */             break;
/*      */         } 
/* 1653 */         stateTexenv[0] = p.texenv[0];
/*      */       } 
/* 1655 */       if (p.texturematrix != texturematrix) {
/*      */         
/* 1657 */         GL11.glMatrixMode(5890);
/* 1658 */         if (p.texturematrix == null) {
/* 1659 */           GL11.glLoadIdentity();
/*      */         } else {
/* 1661 */           GL11.glLoadMatrix(p.texturematrix.getBuffer());
/* 1662 */         }  texturematrix = p.texturematrix;
/* 1663 */         GL11.glMatrixMode(5888);
/*      */       } 
/*      */       
/* 1666 */       for (int j = 1; j < p.texture.length; j++) {
/*      */         
/* 1668 */         Texture texture = p.texture[j];
/* 1669 */         int textureId = (texture != null) ? texture.getId() : 0;
/* 1670 */         if (stateTex[j] != textureId) {
/*      */           
/* 1672 */           GL13.glActiveTexture(33984 + j);
/* 1673 */           GL11.glBindTexture(3553, textureId);
/* 1674 */           if (stateTex[j] == 0 && textureId != 0) {
/* 1675 */             GL11.glEnable(3553);
/* 1676 */           } else if (stateTex[j] != 0 && textureId == 0) {
/* 1677 */             GL11.glDisable(3553);
/*      */           } 
/* 1679 */         }  if (texture != null) {
/*      */           
/* 1681 */           if (texture.needReinit())
/* 1682 */             texture.reinit(); 
/* 1683 */           if (texture.needMipmap()) {
/* 1684 */             texture.generateMipmap();
/*      */           }
/*      */         } 
/* 1687 */         stateTex[j] = textureId;
/* 1688 */         if (textureId != 0 && p.texenv[j] != stateTexenv[j] && p.program == null) {
/*      */           
/* 1690 */           switch (p.texenv[1]) {
/*      */             
/*      */             case LINES:
/* 1693 */               GL11.glTexEnvf(8960, 8704, 34160.0F);
/* 1694 */               GL11.glTexEnvf(8960, 34161, 34478.0F);
/* 1695 */               GL11.glTexEnvf(8960, 34162, 8448.0F);
/* 1696 */               GL11.glTexEnvf(8960, 34176, 5890.0F);
/* 1697 */               GL11.glTexEnvf(8960, 34192, 768.0F);
/* 1698 */               GL11.glTexEnvf(8960, 34177, 34168.0F);
/* 1699 */               GL11.glTexEnvf(8960, 34193, 768.0F);
/*      */               break;
/*      */             case LINELOOP:
/* 1702 */               GL11.glTexEnvf(8960, 8704, 8448.0F);
/*      */               break;
/*      */             case LINESTRIP:
/* 1705 */               GL11.glTexEnvf(8960, 8704, 7681.0F);
/*      */               break;
/*      */           } 
/* 1708 */           stateTexenv[j] = p.texenv[j];
/*      */         } 
/*      */       } 
/* 1711 */       GL13.glActiveTexture(33984);
/*      */       
/* 1713 */       if (p.blendmode != stateBlend) {
/*      */         
/* 1715 */         switch (p.blendmode) {
/*      */           
/*      */           case LINES:
/* 1718 */             GL11.glDisable(3042);
/*      */             break;
/*      */           case LINELOOP:
/* 1721 */             GL11.glBlendFunc(774, 0);
/* 1722 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case LINESTRIP:
/* 1725 */             GL11.glBlendFunc(1, 1);
/* 1726 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case POINTS:
/* 1729 */             GL11.glBlendFunc(770, 771);
/* 1730 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case TRIANGLEFAN:
/* 1733 */             GL11.glBlendFunc(770, 1);
/* 1734 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case TRIANGLES:
/* 1737 */             GL11.glBlendFunc(0, 769);
/* 1738 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case TRIANGLESTRIP:
/* 1741 */             GL11.glBlendFunc(775, 0);
/* 1742 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case QUADS:
/* 1745 */             GL11.glBlendFunc(769, 1);
/* 1746 */             GL11.glEnable(3042);
/*      */             break;
/*      */           case QUADSTRIP:
/* 1749 */             GL11.glBlendFunc(768, 1);
/* 1750 */             GL11.glEnable(3042);
/*      */             break;
/*      */         } 
/* 1753 */         stateBlend = p.blendmode;
/*      */       } 
/*      */ 
/*      */       
/* 1757 */       if (p.depthtest != stateDepthTest) {
/*      */         
/* 1759 */         switch (p.depthtest) {
/*      */           
/*      */           case LINES:
/* 1762 */             GL11.glDepthFunc(519);
/* 1763 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case LINELOOP:
/* 1766 */             GL11.glDepthFunc(514);
/* 1767 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case LINESTRIP:
/* 1770 */             GL11.glDepthFunc(516);
/* 1771 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case POINTS:
/* 1774 */             GL11.glDepthFunc(518);
/* 1775 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case TRIANGLEFAN:
/* 1778 */             GL11.glDepthFunc(513);
/* 1779 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case TRIANGLES:
/* 1782 */             GL11.glDepthFunc(515);
/* 1783 */             GL11.glEnable(2929);
/*      */             break;
/*      */           case TRIANGLESTRIP:
/* 1786 */             GL11.glDepthFunc(512);
/* 1787 */             GL11.glEnable(2929);
/*      */             break;
/*      */         } 
/*      */ 
/*      */         
/* 1792 */         stateDepthTest = p.depthtest;
/*      */       } 
/*      */       
/* 1795 */       if (p.depthwrite != stateDepthWrite) {
/*      */         
/* 1797 */         GL11.glDepthMask(p.depthwrite);
/* 1798 */         stateDepthWrite = p.depthwrite;
/*      */       } 
/*      */       
/* 1801 */       if (Math.abs(p.depthOffset - stateDepthOffset) > 0.01F) {
/*      */         
/* 1803 */         if (p.depthOffset > 0.0F) {
/*      */           
/* 1805 */           GL11.glEnable(32823);
/* 1806 */           GL11.glPolygonOffset(1.0F, p.depthOffset);
/*      */         }
/* 1808 */         else if (p.depthOffset < 0.0F) {
/*      */           
/* 1810 */           GL11.glEnable(32823);
/* 1811 */           GL11.glPolygonOffset(-1.0F, p.depthOffset);
/*      */         } else {
/*      */           
/* 1814 */           GL11.glDisable(32823);
/* 1815 */         }  stateDepthOffset = p.depthOffset;
/*      */       } 
/*      */       
/* 1818 */       if (p.twosided != twosided && this.cullBackface) {
/*      */         
/* 1820 */         if (p.twosided) {
/* 1821 */           GL11.glDisable(2884);
/*      */         } else {
/* 1823 */           GL11.glEnable(2884);
/* 1824 */         }  twosided = p.twosided;
/*      */       } 
/*      */       
/* 1827 */       if (p.program != stateProgram) {
/*      */         
/* 1829 */         if (stateProgram != null)
/* 1830 */           stateProgram.unbind(); 
/* 1831 */         stateProgram = p.program;
/* 1832 */         if (stateProgram != null) {
/* 1833 */           stateProgram.bind();
/*      */         }
/*      */       } 
/* 1836 */       if (stateProgram != null && p.bindings != null) {
/* 1837 */         p.bindings.bind(p, 0);
/*      */       }
/* 1839 */       if (p.query != null) {
/* 1840 */         p.query.beginSamples();
/*      */       }
/* 1842 */       if (p.custom != null) {
/* 1843 */         p.custom.preRender(p);
/*      */       }
/* 1845 */       int pNum = 0;
/* 1846 */       int pType = 0;
/*      */       
/* 1848 */       switch (p.type) {
/*      */         
/*      */         case LINES:
/* 1851 */           pNum = p.num * 2;
/* 1852 */           pType = 1;
/*      */           break;
/*      */         case LINELOOP:
/* 1855 */           pNum = p.num;
/* 1856 */           pType = 2;
/*      */           break;
/*      */         case LINESTRIP:
/* 1859 */           pNum = p.num + 1;
/* 1860 */           pType = 3;
/*      */           break;
/*      */         case POINTS:
/* 1863 */           pNum = p.num;
/* 1864 */           pType = 0;
/*      */           break;
/*      */         case TRIANGLEFAN:
/* 1867 */           pNum = p.num + 2;
/* 1868 */           pType = 6;
/*      */           break;
/*      */         case TRIANGLES:
/* 1871 */           pNum = p.num * 3;
/* 1872 */           pType = 4;
/*      */           break;
/*      */         case TRIANGLESTRIP:
/* 1875 */           pNum = p.num + 2;
/* 1876 */           pType = 5;
/*      */           break;
/*      */         case QUADS:
/* 1879 */           pNum = p.num * 4;
/* 1880 */           pType = 7;
/*      */           break;
/*      */         case QUADSTRIP:
/* 1883 */           pNum = p.num * 2 + 2;
/* 1884 */           pType = 8;
/*      */           break;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1890 */       if (p.ubo != null)
/* 1891 */         p.ubo.upload(); 
/* 1892 */       if (p.ubo == null && this.ubo != null) {
/* 1893 */         GL30.glBindBufferBase(35345, 0, 0);
/* 1894 */       } else if (p.ubo != null) {
/* 1895 */         GL30.glBindBufferBase(35345, 0, p.ubo.getObject());
/* 1896 */       }  this.ubo = p.ubo;
/*      */       
/* 1898 */       if (p.index == null) {
/*      */         
/* 1900 */         if (p.instanceCount > 1) {
/* 1901 */           GL31.glDrawArraysInstanced(pType, p.offset, pNum, p.instanceCount);
/*      */         } else {
/* 1903 */           GL11.glDrawArrays(pType, p.offset, pNum);
/*      */         } 
/* 1905 */       } else if (p.index.inGPU()) {
/*      */         
/* 1907 */         p.index.bind();
/* 1908 */         if (p.instanceCount > 1) {
/* 1909 */           GL31.glDrawElementsInstanced(pType, pNum, 5125, p.offset, p.instanceCount);
/*      */         } else {
/* 1911 */           GL11.glDrawElements(pType, pNum, 5125, p.offset);
/*      */         } 
/*      */       } else {
/*      */         
/* 1915 */         IndexBuffer.unbind();
/* 1916 */         IntBuffer ibuffer = p.index.getSystemBuffer();
/* 1917 */         ibuffer.position(p.offset);
/* 1918 */         ibuffer.limit(p.offset + pNum);
/*      */ 
/*      */         
/* 1921 */         if (p.instanceCount > 1) {
/* 1922 */           GL31.glDrawElementsInstanced(pType, ibuffer, p.instanceCount);
/*      */         } else {
/* 1924 */           GL11.glDrawElements(pType, ibuffer);
/*      */         } 
/*      */       } 
/* 1927 */       switch (p.type) {
/*      */         
/*      */         case LINES:
/*      */         case LINELOOP:
/*      */         case LINESTRIP:
/* 1932 */           Backend.lineCount += p.num;
/*      */           break;
/*      */         case POINTS:
/* 1935 */           Backend.pointCount += p.num;
/*      */           break;
/*      */         case TRIANGLEFAN:
/*      */         case TRIANGLES:
/*      */         case TRIANGLESTRIP:
/* 1940 */           Backend.triangleCount += p.num * p.instanceCount;
/* 1941 */           Backend.triangleCountQueue[this.order] = Backend.triangleCountQueue[this.order] + p.num * p.instanceCount;
/*      */           break;
/*      */         case QUADS:
/*      */         case QUADSTRIP:
/* 1945 */           Backend.triangleCount += p.num * 2 * p.instanceCount;
/* 1946 */           Backend.triangleCountQueue[this.order] = Backend.triangleCountQueue[this.order] + p.num * 2 * p.instanceCount;
/*      */           break;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1952 */       if (p.custom != null) {
/* 1953 */         p.custom.postRender(p);
/*      */       }
/* 1955 */       if (p.query != null)
/* 1956 */         p.query.endSamples(); 
/*      */       continue;
/*      */     } 
/* 1959 */     if (this.ubo != null)
/* 1960 */       GL30.glBindBufferBase(35345, 0, 0); 
/* 1961 */     GL30.glBindVertexArray(0);
/* 1962 */     GLHelper.checkGlError("Queue modern render ", this);
/*      */     
/* 1964 */     restoreState();
/*      */     
/* 1966 */     this.queue = localQueue;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean doLines = false;
/*      */   
/*      */   public static void toggleDoLines() {
/* 1973 */     doLines = !doLines;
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
/*      */   public void initializeState() {
/* 1986 */     if (this.cullBackface) {
/* 1987 */       GL11.glEnable(2884);
/*      */     } else {
/* 1989 */       GL11.glDisable(2884);
/*      */     } 
/*      */     
/* 1992 */     if (doLines) {
/* 1993 */       GL11.glPolygonMode(1032, 6913);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void restoreState() {
/* 2004 */     GL11.glDisable(3089);
/*      */ 
/*      */     
/* 2007 */     GL11.glEnable(2884);
/*      */ 
/*      */     
/* 2010 */     if (doLines) {
/* 2011 */       GL11.glPolygonMode(1032, 6914);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Primitive[] getQueue() {
/* 2020 */     return this.queue;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getQueueCount() {
/* 2029 */     return this.queueCount;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isModern() {
/* 2034 */     return this.modernGL;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setModern(boolean modern) {
/* 2039 */     this.modernGL = modern;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isReflection() {
/* 2044 */     return this.isPlaneReflection;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setIsReflection(boolean isReflection) {
/* 2049 */     this.isPlaneReflection = isReflection;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isDeferred() {
/* 2054 */     return this.deferredShading;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setDeferred(boolean deferred) {
/* 2059 */     this.deferredShading = deferred;
/* 2060 */     setModern(deferred);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Queue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */