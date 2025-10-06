/*     */ package com.wurmonline.client.job;
/*     */ 
/*     */ import java.util.concurrent.Semaphore;
/*     */ 
/*     */ public class Executor
/*     */   implements Runnable {
/*   7 */   private Job job = null;
/*   8 */   private Object arg = null;
/*   9 */   private volatile int token = 0;
/*  10 */   private volatile int current = 0;
/*  11 */   private JobCompletionCallback callback = null;
/*  12 */   private Thread thread = null;
/*  13 */   private final Semaphore semaphore = new Semaphore(1);
/*     */   
/*     */   private final JobManager manager;
/*     */   private final int slot;
/*     */   
/*     */   public Executor(JobManager m, int s) {
/*  19 */     this.manager = m;
/*  20 */     this.job = null;
/*  21 */     this.slot = s;
/*  22 */     this.semaphore.acquireUninterruptibly();
/*     */     
/*  24 */     this.thread = new Thread(this, "Job executor " + this.slot);
/*  25 */     this.thread.start();
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/*  30 */     this.job = null;
/*  31 */     this.arg = null;
/*     */     
/*  33 */     this.semaphore.release();
/*     */     
/*  35 */     while (this.thread != null && this.thread.isAlive()) {
/*     */ 
/*     */       
/*     */       try {
/*  39 */         Thread.sleep(5L);
/*     */       }
/*  41 */       catch (InterruptedException e) {
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void execute(Job newJob, Object newArg, int newToken, JobCompletionCallback newCallback) {
/*  50 */     this.job = newJob;
/*  51 */     this.arg = newArg;
/*  52 */     this.token = newToken;
/*  53 */     this.callback = newCallback;
/*     */     
/*  55 */     this.semaphore.release();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  61 */     Job currentJob = null;
/*  62 */     Object currentArg = null;
/*  63 */     int currentToken = 0;
/*  64 */     JobCompletionCallback currentCallback = null;
/*     */ 
/*     */     
/*     */     while (true) {
/*  68 */       this.semaphore.acquireUninterruptibly();
/*     */       
/*  70 */       currentJob = this.job;
/*  71 */       currentArg = this.arg;
/*  72 */       currentToken = this.token;
/*  73 */       currentCallback = this.callback;
/*     */       
/*  75 */       this.current = this.token;
/*  76 */       this.job = null;
/*  77 */       this.arg = null;
/*  78 */       this.token = 0;
/*  79 */       this.callback = null;
/*     */       
/*  81 */       if (currentJob == null) {
/*     */         break;
/*     */       }
/*     */ 
/*     */       
/*  86 */       currentJob.execute(currentArg);
/*     */       
/*  88 */       this.current = 0;
/*     */       
/*  90 */       currentCallback.onJobComplete(currentToken);
/*  91 */       this.manager.notifyComplete(currentToken);
/*     */     } 
/*     */     
/*  94 */     System.out.println("Job executor " + this.slot + " terminating");
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isBusy() {
/*  99 */     return (hasPending() || this.current != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasPending() {
/* 104 */     return (this.token != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public final int currentToken() {
/* 109 */     int currentToken = this.current;
/* 110 */     int pendingToken = this.token;
/* 111 */     return (currentToken == 0) ? pendingToken : currentToken;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean executingToken(int query) {
/* 116 */     return (this.current == query || this.token == query);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\job\Executor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */