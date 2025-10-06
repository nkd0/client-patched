/*     */ package com.wurmonline.client.job;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.Semaphore;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JobManager
/*     */ {
/*  13 */   private static JobManager instance = null;
/*     */   
/*     */   private final Executor[] executors;
/*  16 */   private final Semaphore semaphore = new Semaphore(1);
/*     */   
/*     */   private class JobItem
/*     */   {
/*     */     final Job job;
/*     */     final Object arg;
/*     */     volatile int token;
/*     */     final JobCompletionCallback callback;
/*     */     
/*     */     public JobItem(Job job, Object arg, int token, JobCompletionCallback callback) {
/*  26 */       this.job = job;
/*  27 */       this.arg = arg;
/*  28 */       this.token = token;
/*  29 */       this.callback = callback;
/*     */     }
/*     */   }
/*     */   
/*  33 */   private Object queueLock = new Object();
/*  34 */   private List<JobItem> queue = new ArrayList<>();
/*  35 */   private AtomicInteger counter = new AtomicInteger();
/*     */ 
/*     */   
/*     */   static {
/*  39 */     int numWorkers = Runtime.getRuntime().availableProcessors();
/*  40 */     if (numWorkers < 3) {
/*  41 */       numWorkers = 2;
/*     */     }
/*  43 */     System.out.println("Starting global job manager with " + numWorkers + " worker threads");
/*     */     
/*  45 */     instance = new JobManager(numWorkers);
/*     */   }
/*     */ 
/*     */   
/*     */   public JobManager(int numWorkers) {
/*  50 */     this.counter.set(1);
/*  51 */     this.executors = new Executor[numWorkers];
/*  52 */     for (int i = 0; i < numWorkers; i++) {
/*  53 */       this.executors[i] = new Executor(this, i);
/*     */     }
/*     */   }
/*     */   
/*     */   public static JobManager getInstance() {
/*  58 */     return instance;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/*  63 */     for (Executor executor : this.executors) {
/*  64 */       executor.shutdown();
/*     */     }
/*  66 */     if (instance == this) {
/*  67 */       instance = null;
/*     */     }
/*     */   }
/*     */   
/*     */   public int getNumWorkers() {
/*  72 */     return this.executors.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void schedule(Job job, Object arg, JobCompletionCallback callback) {
/*  77 */     schedule(nextToken(), job, arg, callback);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void schedule(int token, Job job, Object arg, JobCompletionCallback callback) {
/*  82 */     if (job == null)
/*     */       return; 
/*  84 */     JobItem item = new JobItem(job, arg, token, callback);
/*  85 */     synchronized (this.queueLock) {
/*     */       
/*  87 */       this.queue.add(item);
/*  88 */       tickLocked();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final int schedule(Job[] jobs, Object[] args, int numJobs, int[] tokens, JobCompletionCallback callback) {
/*  94 */     if (numJobs == 0 || numJobs > jobs.length)
/*  95 */       numJobs = jobs.length; 
/*  96 */     int addedJobs = 0;
/*  97 */     JobItem[] jobItems = new JobItem[numJobs];
/*  98 */     for (int i = 0; i < numJobs; i++) {
/*     */       
/* 100 */       if (jobs[i] != null) {
/*     */         
/* 102 */         int token = nextToken();
/* 103 */         jobItems[addedJobs] = new JobItem(jobs[i], args[i], token, callback);
/* 104 */         tokens[addedJobs] = token;
/* 105 */         addedJobs++;
/*     */       } 
/*     */     } 
/* 108 */     if (addedJobs > 0)
/*     */     {
/* 110 */       synchronized (this.queueLock) {
/*     */         
/* 112 */         for (int j = 0; j < addedJobs; j++)
/* 113 */           this.queue.add(jobItems[j]); 
/* 114 */         tickLocked();
/*     */       } 
/*     */     }
/*     */     
/* 118 */     return addedJobs;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void tickLocked() {
/* 123 */     if (this.queue.size() == 0)
/*     */       return; 
/* 125 */     for (Executor executor : this.executors) {
/*     */       
/* 127 */       if (!executor.isBusy()) {
/*     */         
/* 129 */         JobItem item = this.queue.get(0);
/* 130 */         executor.execute(item.job, item.arg, item.token, item.callback);
/* 131 */         this.queue.remove(0);
/*     */         
/* 133 */         if (this.queue.size() == 0) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void tick() {
/* 141 */     synchronized (this.queueLock) {
/*     */       
/* 143 */       tickLocked();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void yield() {
/* 149 */     synchronized (this.queueLock) {
/*     */       
/* 151 */       if (this.queue.size() > 0)
/* 152 */         tickLocked(); 
/*     */     }  try {
/* 154 */       this.semaphore.tryAcquire(1L, TimeUnit.MILLISECONDS);
/* 155 */     } catch (InterruptedException interruptedException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public void notifyComplete(int token) {
/* 160 */     tick();
/* 161 */     this.semaphore.release();
/*     */   }
/*     */ 
/*     */   
/*     */   public final int nextToken() {
/* 166 */     int token = this.counter.addAndGet(1);
/* 167 */     if (token < 0) {
/*     */       
/* 169 */       this.counter.compareAndSet(token, 1);
/* 170 */       return nextToken();
/*     */     } 
/* 172 */     return token;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\job\JobManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */