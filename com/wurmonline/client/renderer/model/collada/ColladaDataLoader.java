/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.FailedModelData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaImporter;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ConcurrentLinkedQueue;
/*     */ import java.util.concurrent.LinkedBlockingQueue;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public final class ColladaDataLoader
/*     */   implements Runnable
/*     */ {
/*  22 */   private static final Logger logger = Logger.getLogger(ColladaDataLoader.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  27 */   private static final int LOADER_THREAD_COUNT = getLoaderThreadCountFromOptions();
/*     */ 
/*     */   
/*  30 */   private final LinkedBlockingQueue<ResourceUrl> toLoadQueue = new LinkedBlockingQueue<>();
/*     */   
/*  32 */   private final ConcurrentLinkedQueue<AbstractModelData> toSynchQueue = new ConcurrentLinkedQueue<>();
/*     */ 
/*     */   
/*  35 */   private static final ColladaDataLoader INSTANCE = new ColladaDataLoader();
/*     */ 
/*     */ 
/*     */   
/*     */   private static volatile boolean alive = true;
/*     */ 
/*     */ 
/*     */   
/*     */   private final List<Thread> threads;
/*     */ 
/*     */ 
/*     */   
/*     */   private ColladaDataLoader() {
/*  48 */     int threadPriority = Options.convertWurmOptionToThreadPriority(Options.modelLoaderThreadPriority);
/*  49 */     if (logger.isLoggable(Level.CONFIG)) {
/*     */       
/*  51 */       logger.config("Creating " + LOADER_THREAD_COUNT + " ColladaLoader threads at Priority: " + threadPriority);
/*  52 */       logger.config("Using new Linked Queues for loading and synching the collada models");
/*     */     } 
/*     */     
/*  55 */     this.threads = new ArrayList<>();
/*     */     
/*  57 */     for (int i = 0; i < LOADER_THREAD_COUNT; i++) {
/*     */       
/*  59 */       Thread thread = new Thread(this, "Collada Model Loader " + i);
/*  60 */       thread.setDaemon(true);
/*  61 */       thread.setPriority(threadPriority);
/*  62 */       this.threads.add(thread);
/*     */     } 
/*     */ 
/*     */     
/*  66 */     System.out.println("Setting up Collada Model Loader");
/*     */   }
/*     */ 
/*     */   
/*     */   public static ColladaDataLoader getInstance() {
/*  71 */     return INSTANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  79 */     System.out.println("Launching Collada Model Loader threads");
/*  80 */     for (Thread thread : this.threads)
/*     */     {
/*  82 */       thread.start();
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
/*  96 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/*  98 */       logger.finer("Using " + Thread.currentThread().getName() + " to schedule model to be loaded from URL: " + url);
/*     */     }
/* 100 */     this.toLoadQueue.add(url);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 106 */     while (alive) {
/*     */       ResourceUrl url;
/*     */       
/*     */       FailedModelData failedModelData;
/*     */       
/*     */       try {
/* 112 */         url = this.toLoadQueue.take();
/*     */       }
/* 114 */       catch (InterruptedException e) {
/*     */         continue;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 124 */         AbstractModelData model = loadInternal(url);
/*     */       }
/* 126 */       catch (Exception e) {
/*     */         
/* 128 */         System.out.println("Failed: " + e.getMessage());
/* 129 */         e.printStackTrace();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 135 */         failedModelData = new FailedModelData(url, e);
/*     */       } 
/*     */       
/* 138 */       this.toSynchQueue.add(failedModelData);
/*     */     } 
/* 140 */     System.out.println("Collada Model Loader exited.");
/*     */   }
/*     */ 
/*     */   
/*     */   public void synch(int maxMilliseconds) {
/* 145 */     long startTime = System.nanoTime();
/* 146 */     long endTime = startTime + (maxMilliseconds * 1000 * 1000);
/*     */     AbstractModelData model;
/* 148 */     while ((model = this.toSynchQueue.poll()) != null) {
/*     */       
/* 150 */       model.init();
/* 151 */       ModelResourceLoader.loaded(model);
/*     */       
/* 153 */       if (System.nanoTime() >= endTime)
/*     */         break; 
/*     */     } 
/*     */   }
/*     */   
/*     */   private AbstractModelData loadInternal(ResourceUrl url) throws Exception {
/*     */     AbstractColladaModelData modelData;
/* 160 */     long startTime = 0L;
/* 161 */     long modelLoadTime = -1L;
/* 162 */     long texLoadTime = -1L;
/*     */     
/* 164 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*     */       
/* 166 */       logger.finer("Using " + Thread.currentThread().getName() + " to load model from URL: " + url);
/* 167 */       startTime = System.nanoTime();
/*     */     } 
/*     */ 
/*     */     
/* 171 */     InputStream inputStream = url.openStream();
/* 172 */     ColladaModel colladaModel = ColladaImporter.loadModel(url.toString(), inputStream);
/*     */ 
/*     */     
/* 175 */     ColladaPropertiesXml.load(colladaModel, url, false);
/*     */     
/* 177 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 179 */       modelLoadTime = System.nanoTime() - startTime;
/*     */     }
/*     */     
/* 182 */     colladaModel.optimize();
/*     */ 
/*     */ 
/*     */     
/* 186 */     if (colladaModel.hasAnimation()) {
/*     */       
/* 188 */       modelData = new ColladaModelData(url, colladaModel);
/* 189 */       modelData.preload();
/*     */     }
/* 191 */     else if (!colladaModel.customParticleEffectList.isEmpty()) {
/*     */ 
/*     */       
/* 194 */       modelData = new ColladaModelData(url, colladaModel);
/* 195 */       modelData.preload();
/*     */     }
/* 197 */     else if (colladaModel.getNotStaticData()) {
/*     */       
/* 199 */       modelData = new ColladaModelData(url, colladaModel);
/* 200 */       modelData.preload();
/*     */     }
/*     */     else {
/*     */       
/* 204 */       modelData = new StaticColladaModelData(url, colladaModel);
/* 205 */       modelData.preload();
/*     */     } 
/*     */     
/* 208 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 210 */       texLoadTime = System.nanoTime() - startTime - modelLoadTime;
/*     */     }
/*     */     
/* 213 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 215 */       logger.info("Using " + Thread.currentThread().getName() + " to load model: " + modelData + " from URL: " + modelData
/* 216 */           .getUrl() + " took " + (modelLoadTime / 1000.0D) + " us to load model and " + (texLoadTime / 1000.0D) + " us to load textures");
/*     */     }
/*     */ 
/*     */     
/* 220 */     return modelData;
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
/* 232 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/* 237 */     alive = false;
/* 238 */     if (this.threads != null) {
/*     */       
/* 240 */       for (Thread thread : this.threads)
/*     */       {
/* 242 */         thread.interrupt();
/*     */       }
/* 244 */       this.threads.clear();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaDataLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */