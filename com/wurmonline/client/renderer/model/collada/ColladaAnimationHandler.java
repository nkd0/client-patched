/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.debug.AbstractDebug;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.job.JobCompletionCallback;
/*     */ import com.wurmonline.client.job.JobManager;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ColladaAnimationHandler
/*     */   implements JobCompletionCallback
/*     */ {
/*  25 */   private static final ColladaAnimationHandler INSTANCE = new ColladaAnimationHandler();
/*     */   
/*  27 */   private final List<CellRenderable> toSynchQueue = new ArrayList<>();
/*  28 */   private final List<CellRenderable> toSynchRemoveQueue = new ArrayList<>();
/*  29 */   private final List<CellRenderable> toUpdateQueue = new ArrayList<>();
/*     */   
/*  31 */   private long lastFrame = 0L;
/*  32 */   private float sortTimer = 0.0F;
/*     */   
/*     */   private final int maxObjectAnimated;
/*     */   
/*     */   private final float maxDistanceForAnimation;
/*     */   
/*     */   private final float maxVerticesGoodAnimation;
/*     */   
/*     */   private final float maxVerticesMediumAnimation;
/*     */   
/*     */   private boolean animationsDisabled = false;
/*     */   private boolean clear = false;
/*  44 */   private ColladaAnimationJob[] jobArray = new ColladaAnimationJob[16];
/*  45 */   private ColladaAnimationJobArg[] argArray = new ColladaAnimationJobArg[16];
/*  46 */   private int[] jobTokens = new int[16];
/*  47 */   private AtomicInteger numJobs = new AtomicInteger(0);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Comparator<CellRenderable> comp;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ColladaAnimationHandler() {
/* 100 */     this.comp = new Comparator<CellRenderable>()
/*     */       {
/*     */         
/*     */         public int compare(CellRenderable renderable1, CellRenderable renderable2)
/*     */         {
/* 105 */           double r1 = renderable1.getAnimationPoints();
/* 106 */           double r2 = renderable2.getAnimationPoints();
/* 107 */           if (r1 > r2)
/* 108 */             return 1; 
/* 109 */           if (r1 < r2)
/* 110 */             return -1; 
/* 111 */           return 0; } }; for (int i = 0; i < this.jobArray.length; i++)
/*     */       this.jobArray[i] = new ColladaAnimationJob();  this.animationsDisabled = false; if (Options.colladaAnimations.value() == 0) { this.animationsDisabled = true; this.maxObjectAnimated = 0; this.maxDistanceForAnimation = 0.0F; this.maxVerticesGoodAnimation = 0.0F; this.maxVerticesMediumAnimation = 0.0F; } else if (Options.colladaAnimations.value() == 1) { this.maxObjectAnimated = 30; this.maxDistanceForAnimation = 50.0F; this.maxVerticesGoodAnimation = 5000.0F; this.maxVerticesMediumAnimation = 10000.0F; }
/*     */     else if (Options.colladaAnimations.value() == 2) { this.maxObjectAnimated = 50; this.maxDistanceForAnimation = 50.0F; this.maxVerticesGoodAnimation = 10000.0F; this.maxVerticesMediumAnimation = 50000.0F; }
/*     */     else if (Options.colladaAnimations.value() == 3) { this.maxObjectAnimated = 100; this.maxDistanceForAnimation = 150.0F; this.maxVerticesGoodAnimation = 70000.0F; this.maxVerticesMediumAnimation = 100000.0F; }
/*     */     else if (Options.colladaAnimations.value() == 4) { this.maxObjectAnimated = 300; this.maxDistanceForAnimation = 300.0F; this.maxVerticesGoodAnimation = 140000.0F; this.maxVerticesMediumAnimation = 200000.0F; }
/*     */     else { this.maxObjectAnimated = 50; this.maxDistanceForAnimation = 50.0F; this.maxVerticesGoodAnimation = 10000.0F; this.maxVerticesMediumAnimation = 50000.0F; }
/* 117 */      } public void tickAnimations() { boolean shouldSort = false;
/* 118 */     boolean gpuSkin = Material.gpuSkinningSupported();
/*     */     
/* 120 */     if (this.numJobs.get() > 0) {
/* 121 */       throw GameCrashedException.forFailure("Animations still pending when ticked");
/*     */     }
/* 123 */     if (this.clear) {
/*     */       
/* 125 */       this.toUpdateQueue.clear();
/* 126 */       this.clear = false;
/*     */     } 
/*     */     
/* 129 */     for (CellRenderable renderable : this.toSynchRemoveQueue) {
/*     */       
/* 131 */       this.toUpdateQueue.remove(renderable);
/* 132 */       shouldSort = true;
/* 133 */       this.sortTimer = 0.0F;
/*     */     } 
/* 135 */     this.toSynchRemoveQueue.clear();
/*     */     
/* 137 */     for (CellRenderable renderable : this.toSynchQueue) {
/*     */       
/* 139 */       if (!this.toUpdateQueue.contains(renderable)) {
/*     */         
/* 141 */         this.toUpdateQueue.add(renderable);
/* 142 */         shouldSort = true;
/*     */       } 
/*     */     } 
/* 145 */     this.toSynchQueue.clear();
/*     */     
/* 147 */     float deltaTime = getDeltaTime();
/* 148 */     this.sortTimer += deltaTime;
/*     */ 
/*     */     
/* 151 */     if (this.sortTimer >= 1000.0F) {
/* 152 */       shouldSort = true;
/*     */     }
/* 154 */     if (shouldSort && !gpuSkin) {
/*     */       
/* 156 */       try { Collections.sort(this.toUpdateQueue, this.comp); } catch (Exception exception) {}
/* 157 */       this.sortTimer = 0.0F;
/*     */     } 
/*     */     
/* 160 */     int maxJobs = this.jobTokens.length;
/* 161 */     int currentWorker = 0;
/* 162 */     int curJobs = 0;
/*     */     
/* 164 */     if (maxJobs > JobManager.getInstance().getNumWorkers()) {
/* 165 */       maxJobs = JobManager.getInstance().getNumWorkers();
/*     */     }
/* 167 */     for (int iarg = 0; iarg < this.argArray.length; iarg++) {
/*     */       
/* 169 */       if (this.argArray[iarg] != null) {
/* 170 */         (this.argArray[iarg]).num = 0;
/*     */       }
/*     */     } 
/* 173 */     int objectCount = 0;
/* 174 */     float vertixCount = 0.0F;
/* 175 */     int animatedCount = 0;
/* 176 */     for (CellRenderable renderable : this.toUpdateQueue) {
/*     */       
/* 178 */       if (renderable == null) {
/*     */         continue;
/*     */       }
/*     */       
/* 182 */       if (renderable.getRemoveFromAnimationList()) {
/*     */         
/* 184 */         renderable.setRemoveFromAnimationList(false);
/* 185 */         addToRemoveSynchQue(renderable);
/*     */         
/*     */         continue;
/*     */       } 
/* 189 */       if (renderable.getCell() == null) {
/*     */ 
/*     */         
/* 192 */         addToRemoveSynchQue(renderable);
/*     */         
/*     */         continue;
/*     */       } 
/* 196 */       if (!renderable.getModelWrapper().isLoaded()) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 201 */       ColladaModelData modeldata = (ColladaModelData)renderable.getModelWrapper().getModelData();
/* 202 */       if (modeldata == null) {
/*     */         continue;
/*     */       }
/* 205 */       ColladaModel colladaModel = modeldata.getModel();
/* 206 */       if (colladaModel == null)
/*     */         continue; 
/* 208 */       colladaModel.addTimeSinceAnimated(deltaTime);
/*     */       
/* 210 */       if (!(renderable instanceof com.wurmonline.client.renderer.PlayerBodyRenderable))
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 215 */         if (modeldata.getShouldBeRendered()) {
/*     */           
/* 217 */           if (!renderable.wasVisible())
/*     */             continue; 
/* 219 */           if (!renderable.isCellVisible(Frustum.mainFrustum))
/*     */             continue; 
/* 221 */           if (!gpuSkin) {
/*     */             
/* 223 */             if (renderable.getLengthFromPlayer() > this.maxDistanceForAnimation)
/*     */               continue; 
/* 225 */             if (objectCount >= this.maxObjectAnimated) {
/*     */               continue;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/* 231 */       objectCount++;
/* 232 */       vertixCount += colladaModel.getTotalVertices();
/*     */       
/* 234 */       float animationRate = 0.0F;
/* 235 */       if (gpuSkin) {
/*     */ 
/*     */         
/* 238 */         animationRate = 0.0F;
/*     */       }
/* 240 */       else if (vertixCount <= this.maxVerticesGoodAnimation) {
/*     */ 
/*     */         
/* 243 */         animationRate = 33.300003F;
/*     */       }
/* 245 */       else if (vertixCount <= this.maxVerticesMediumAnimation) {
/*     */ 
/*     */         
/* 248 */         animationRate = 50.0F;
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 255 */         animationRate = objectCount / 100.0F * 1000.0F;
/*     */       } 
/*     */       
/* 258 */       if (colladaModel.getTimeSinceAnimated() >= animationRate) {
/*     */         
/* 260 */         colladaModel.resetTimeSinceAnimated();
/*     */         
/* 262 */         ColladaAnimationJobArg arg = this.argArray[currentWorker];
/* 263 */         if (arg == null) {
/*     */           
/* 265 */           this.argArray[currentWorker] = new ColladaAnimationJobArg();
/* 266 */           arg = this.argArray[currentWorker];
/*     */         } 
/*     */         
/* 269 */         currentWorker++;
/* 270 */         if (currentWorker >= maxJobs)
/* 271 */           currentWorker = 0; 
/* 272 */         if (curJobs < maxJobs) {
/* 273 */           curJobs++;
/*     */         }
/* 275 */         if (arg.num == arg.renderable.length) {
/*     */           
/* 277 */           int newLength = arg.renderable.length * 2;
/* 278 */           CellRenderable[] newRenderable = new CellRenderable[newLength];
/* 279 */           ColladaModel[] newModel = new ColladaModel[newLength];
/* 280 */           ColladaModelData[] newModelData = new ColladaModelData[newLength];
/*     */           
/* 282 */           for (int a = 0; a < arg.renderable.length; a++) {
/*     */             
/* 284 */             newRenderable[a] = arg.renderable[a];
/* 285 */             newModel[a] = arg.model[a];
/* 286 */             newModelData[a] = arg.modelData[a];
/*     */           } 
/*     */           
/* 289 */           arg.renderable = newRenderable;
/* 290 */           arg.model = newModel;
/* 291 */           arg.modelData = newModelData;
/*     */         } 
/*     */         
/* 294 */         arg.renderable[arg.num] = renderable;
/* 295 */         arg.model[arg.num] = colladaModel;
/* 296 */         arg.modelData[arg.num] = modeldata;
/*     */         
/* 298 */         arg.num++;
/* 299 */         animatedCount++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 304 */     if (curJobs > 0) {
/*     */       
/* 306 */       int addedJobs = JobManager.getInstance().schedule((Job[])this.jobArray, (Object[])this.argArray, curJobs, this.jobTokens, this);
/* 307 */       this.numJobs.addAndGet(addedJobs);
/*     */     } 
/*     */     
/* 310 */     Debugs.setDebugValue((AbstractDebug)Debugs.ANIMATION_COUNT, animatedCount); }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void finalizeAnimations() {
/* 315 */     while (this.numJobs.get() > 0) {
/* 316 */       JobManager.getInstance().yield();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void shutdown() {}
/*     */ 
/*     */   
/*     */   public static ColladaAnimationHandler getInstance() {
/* 326 */     return INSTANCE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addToSynchQue(CellRenderable renderable) {
/* 331 */     if (renderable.getModelWrapper().isCollada() && !this.animationsDisabled)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 338 */       if (!this.toSynchQueue.contains(renderable) && renderable.getCell() != null)
/*     */       {
/* 340 */         this.toSynchQueue.add(renderable);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addToRemoveSynchQue(CellRenderable renderable) {
/* 347 */     if (renderable.getModelWrapper().isCollada() && !this.animationsDisabled) {
/*     */       
/* 349 */       this.toSynchRemoveQueue.add(renderable);
/*     */ 
/*     */       
/* 352 */       this.toSynchQueue.remove(renderable);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearToUpdateQueue() {
/* 361 */     this.clear = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final float getDeltaTime() {
/* 367 */     long time = System.nanoTime();
/* 368 */     if (this.lastFrame == 0L)
/* 369 */       this.lastFrame = time; 
/* 370 */     float delta = (float)((time - this.lastFrame) / 1000L) / 1000.0F;
/* 371 */     this.lastFrame = time;
/*     */     
/* 373 */     return delta;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJobComplete(int token) {
/* 379 */     this.numJobs.decrementAndGet();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaAnimationHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */