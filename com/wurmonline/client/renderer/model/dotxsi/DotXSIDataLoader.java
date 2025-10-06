/*     */ package com.wurmonline.client.renderer.model.dotxsi;
/*     */ 
/*     */ import com.mojang.joxsi.Scene;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.FailedModelData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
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
/*     */ public final class DotXSIDataLoader
/*     */   implements Runnable
/*     */ {
/*  21 */   private static final Logger logger = Logger.getLogger(DotXSIDataLoader.class.getName());
/*     */   
/*  23 */   private static final int LOADER_THREAD_COUNT = getLoaderThreadCount();
/*     */ 
/*     */   
/*  26 */   private final LinkedBlockingQueue<ResourceUrl> toLoadQueue = new LinkedBlockingQueue<>();
/*     */   
/*  28 */   private final ConcurrentLinkedQueue<AbstractModelData> toSynchQueue = new ConcurrentLinkedQueue<>();
/*     */ 
/*     */   
/*  31 */   private static final DotXSIDataLoader instance = new DotXSIDataLoader();
/*     */   
/*     */   private static volatile boolean alive = true;
/*     */   
/*  35 */   private List<Thread> threads = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private DotXSIDataLoader() {
/*  43 */     int threadPriority = Options.convertWurmOptionToThreadPriority(Options.modelLoaderThreadPriority);
/*  44 */     if (logger.isLoggable(Level.CONFIG)) {
/*     */       
/*  46 */       logger.config("Creating " + LOADER_THREAD_COUNT + " dotXSILoader threads at Priority: " + threadPriority);
/*  47 */       logger.config("Using new Linked Queues for loading and synching the dotXSI models");
/*     */     } 
/*  49 */     this.threads = new ArrayList<>();
/*  50 */     for (int i = 0; i < LOADER_THREAD_COUNT; i++) {
/*     */       
/*  52 */       Thread thread = new Thread(this, "XSI Model Loader " + i);
/*  53 */       thread.setDaemon(true);
/*  54 */       thread.setPriority(threadPriority);
/*  55 */       this.threads.add(thread);
/*     */     } 
/*     */     
/*  58 */     System.out.println("Setting up dotXSI Model Loader");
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
/*     */   private static DotXSIDataLoader getInstance() {
/*  70 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  78 */     System.out.println("Launching dotXSI Model Loader threads");
/*  79 */     for (Thread thread : this.threads)
/*     */     {
/*  81 */       thread.start();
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
/*     */   public void load(ResourceUrl url) {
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
/*     */       try {
/* 111 */         url = this.toLoadQueue.take();
/*     */       }
/* 113 */       catch (InterruptedException e) {
/*     */         continue;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 122 */         AbstractModelData model = loadInternal(url);
/*     */       }
/* 124 */       catch (Exception e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 130 */         failedModelData = new FailedModelData(url, e);
/*     */       } 
/*     */       
/* 133 */       this.toSynchQueue.add(failedModelData);
/*     */     } 
/* 135 */     System.out.println("XSI Model Loader Thread exited.");
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/* 140 */     alive = false;
/* 141 */     if (this.threads != null) {
/*     */       
/* 143 */       for (Thread thread : this.threads)
/*     */       {
/* 145 */         thread.interrupt();
/*     */       }
/* 147 */       this.threads.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void synch(int maxMilliseconds) {
/* 157 */     long startTime = System.nanoTime();
/* 158 */     long endTime = startTime + (maxMilliseconds * 1000 * 1000);
/*     */     AbstractModelData model;
/* 160 */     while ((model = this.toSynchQueue.poll()) != null) {
/*     */       
/* 162 */       model.init();
/* 163 */       ModelResourceLoader.loaded(model);
/*     */       
/* 165 */       if (System.nanoTime() >= endTime) {
/*     */         break;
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
/*     */ 
/*     */   
/*     */   private AbstractModelData loadInternal(ResourceUrl url) throws Exception {
/* 182 */     long startTime = 0L;
/* 183 */     long sceneLoadTime = -1L;
/* 184 */     long texLoadTime = -1L;
/*     */     
/* 186 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER)) {
/*     */       
/* 188 */       logger.finer("Using " + Thread.currentThread().getName() + " to load model from URL: " + url);
/* 189 */       startTime = System.nanoTime();
/*     */     } 
/*     */ 
/*     */     
/* 193 */     Scene scene = Scene.load(url.openStream());
/* 194 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 196 */       sceneLoadTime = System.nanoTime() - startTime;
/*     */     }
/*     */ 
/*     */     
/* 200 */     DotXSIModelData model = new DotXSIModelData(url, scene);
/* 201 */     model.preload();
/* 202 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 204 */       texLoadTime = System.nanoTime() - startTime - sceneLoadTime;
/*     */     }
/*     */     
/* 207 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 209 */       logger.finer("Using " + Thread.currentThread().getName() + " to load model: " + model + " from URL: " + model
/* 210 */           .getUrl() + " took " + ((sceneLoadTime - startTime) / 1000L) + "us to load model and " + ((texLoadTime - sceneLoadTime) / 1000L) + "us to load textures");
/*     */     }
/*     */ 
/*     */     
/* 214 */     return model;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getLoaderThreadCount() {
/* 225 */     return 1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\dotxsi\DotXSIDataLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */