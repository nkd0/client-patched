/*     */ package com.wurmonline.client.renderer.model.wom;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.FailedModelData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaPropertiesXml;
/*     */ import com.wurmonline.client.renderer.model.collada.StaticColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ConcurrentLinkedQueue;
/*     */ import java.util.concurrent.LinkedBlockingQueue;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WOMDataLoader
/*     */   implements Runnable
/*     */ {
/*  24 */   private static final Logger logger = Logger.getLogger(WOMDataLoader.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  29 */   private static final int LOADER_THREAD_COUNT = getLoaderThreadCountFromOptions();
/*     */ 
/*     */   
/*  32 */   private final LinkedBlockingQueue<ResourceUrl> toLoadQueue = new LinkedBlockingQueue<>();
/*     */   
/*  34 */   private final ConcurrentLinkedQueue<AbstractModelData> toSynchQueue = new ConcurrentLinkedQueue<>();
/*     */ 
/*     */   
/*  37 */   private static final WOMDataLoader INSTANCE = new WOMDataLoader();
/*     */   
/*     */   private static volatile boolean alive = true;
/*     */   
/*     */   private final List<Thread> threads;
/*     */ 
/*     */   
/*     */   private WOMDataLoader() {
/*  45 */     int threadPriority = Options.convertWurmOptionToThreadPriority(Options.modelLoaderThreadPriority);
/*  46 */     if (logger.isLoggable(Level.CONFIG)) {
/*     */       
/*  48 */       logger.config("Creating " + LOADER_THREAD_COUNT + " WOMDataLoader threads at Priority: " + threadPriority);
/*  49 */       logger.config("Using new Linked Queues for loading and synching the WOM models");
/*     */     } 
/*     */     
/*  52 */     this.threads = new ArrayList<>();
/*     */     
/*  54 */     for (int i = 0; i < LOADER_THREAD_COUNT; i++) {
/*     */       
/*  56 */       Thread thread = new Thread(this, "WOM Model Loader " + i);
/*  57 */       thread.setDaemon(true);
/*  58 */       thread.setPriority(threadPriority);
/*  59 */       this.threads.add(thread);
/*     */     } 
/*     */ 
/*     */     
/*  63 */     System.out.println("Setting up WurmModel Model Loader");
/*     */   }
/*     */ 
/*     */   
/*     */   public static WOMDataLoader getInstance() {
/*  68 */     return INSTANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  76 */     System.out.println("Launching WOM Loader threads");
/*  77 */     for (Thread thread : this.threads)
/*     */     {
/*  79 */       thread.start();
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
/*     */   public final void load(ResourceUrl url) {
/*  93 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/*  95 */       logger.finer("Using " + Thread.currentThread().getName() + " to schedule model to be loaded from URL: " + url);
/*     */     }
/*  97 */     this.toLoadQueue.add(url);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 103 */     while (alive) {
/*     */       ResourceUrl url;
/*     */       
/*     */       FailedModelData failedModelData;
/*     */       
/*     */       try {
/* 109 */         url = this.toLoadQueue.take();
/*     */       }
/* 111 */       catch (InterruptedException e) {
/*     */         continue;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 121 */         AbstractModelData model = loadInternal(url);
/*     */       }
/* 123 */       catch (Exception e) {
/*     */         
/* 125 */         System.out.println("Failed: " + e.getMessage());
/* 126 */         e.printStackTrace();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 132 */         failedModelData = new FailedModelData(url, e);
/*     */       } 
/*     */       
/* 135 */       this.toSynchQueue.add(failedModelData);
/*     */     } 
/* 137 */     System.out.println("WOM Loader exited.");
/*     */   }
/*     */ 
/*     */   
/*     */   public void synch() {
/*     */     AbstractModelData model;
/* 143 */     while ((model = this.toSynchQueue.poll()) != null) {
/*     */       
/* 145 */       model.init();
/* 146 */       ModelResourceLoader.loaded(model);
/*     */     } 
/*     */   }
/*     */   
/*     */   private AbstractModelData loadInternal(ResourceUrl url) throws Exception {
/*     */     StaticColladaModelData staticColladaModelData;
/* 152 */     long startTime = 0L;
/* 153 */     long modelLoadTime = -1L;
/* 154 */     long texLoadTime = -1L;
/*     */     
/* 156 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*     */       
/* 158 */       logger.finer("Using " + Thread.currentThread().getName() + " to load model from URL: " + url);
/* 159 */       startTime = System.nanoTime();
/*     */     } 
/*     */     
/* 162 */     ColladaModel model = WOMLoader.loadeNewModel(url);
/*     */ 
/*     */     
/* 165 */     ColladaPropertiesXml.load(model, url, true);
/*     */     
/* 167 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 169 */       modelLoadTime = System.nanoTime() - startTime;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     if (model.hasAnimation()) {
/*     */       
/* 178 */       ColladaModelData colladaModelData = new ColladaModelData(url, model);
/* 179 */       colladaModelData.preload();
/*     */     }
/* 181 */     else if (!model.customParticleEffectList.isEmpty()) {
/*     */ 
/*     */       
/* 184 */       ColladaModelData colladaModelData = new ColladaModelData(url, model);
/* 185 */       colladaModelData.preload();
/*     */     }
/* 187 */     else if (model.getNotStaticData()) {
/*     */       
/* 189 */       ColladaModelData colladaModelData = new ColladaModelData(url, model);
/* 190 */       colladaModelData.preload();
/*     */     }
/*     */     else {
/*     */       
/* 194 */       staticColladaModelData = new StaticColladaModelData(url, model);
/* 195 */       staticColladaModelData.preload();
/*     */     } 
/*     */     
/* 198 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 200 */       texLoadTime = System.nanoTime() - startTime - modelLoadTime;
/*     */     }
/*     */     
/* 203 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 205 */       logger.info("Using " + Thread.currentThread().getName() + " to load model: " + staticColladaModelData + " from URL: " + staticColladaModelData
/* 206 */           .getUrl() + " took " + (modelLoadTime / 1000.0D) + " us to load model and " + (texLoadTime / 1000.0D) + " us to load textures");
/*     */     }
/*     */ 
/*     */     
/* 210 */     return (AbstractModelData)staticColladaModelData;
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
/*     */   private static int getLoaderThreadCountFromOptions() {
/* 222 */     switch (Options.modelLoaderThreadCount.value())
/*     */     
/*     */     { case 0:
/* 225 */         lModelLoaderThreadCount = 1;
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
/* 243 */         return lModelLoaderThreadCount;case 1: lModelLoaderThreadCount = 2; return lModelLoaderThreadCount;case 2: lModelLoaderThreadCount = 3; return lModelLoaderThreadCount;case 3: lModelLoaderThreadCount = 4; return lModelLoaderThreadCount;case 4: lModelLoaderThreadCount = 8; return lModelLoaderThreadCount; }  int lModelLoaderThreadCount = 1; return lModelLoaderThreadCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/* 248 */     alive = false;
/* 249 */     if (this.threads != null) {
/*     */       
/* 251 */       for (Thread thread : this.threads)
/*     */       {
/* 253 */         thread.interrupt();
/*     */       }
/* 255 */       this.threads.clear();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\wom\WOMDataLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */