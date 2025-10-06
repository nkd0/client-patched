/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import org.lwjgl.opengl.ARBBufferObject;
/*     */ import org.lwjgl.opengl.GL15;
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
/*     */ public final class IndexBuffer
/*     */ {
/*  38 */   public static final boolean useMemoryStat = Options.debugsEnabled.value();
/*     */   
/*  40 */   public static final Object memoryStatLock = new Object();
/*     */   
/*  42 */   public static long memoryAllocatedSystem = 0L;
/*     */   
/*  44 */   public static long memoryPeakSystem = 0L;
/*     */   
/*  46 */   public static long memoryAllocatedGPU = 0L;
/*     */   
/*  48 */   public static long memoryPeakGPU = 0L;
/*     */ 
/*     */   
/*  51 */   private static int LOCK_STATUS_UNLOCKED = 0;
/*     */   
/*  53 */   private static int LOCK_STATUS_INPROGRESS = 1;
/*     */   
/*  55 */   private static int LOCK_STATUS_LOCKED = 2;
/*     */ 
/*     */   
/*     */   private int bufferObject;
/*     */   
/*     */   private int numIndex;
/*     */   
/*     */   private final boolean isDynamic;
/*     */   
/*     */   private final boolean allowGPU;
/*     */   
/*     */   private IntBuffer systemBuffer;
/*     */   
/*     */   private int refCount;
/*     */   
/*     */   private boolean systemDirty;
/*     */   
/*  72 */   private long allocatedSystem = 0L;
/*     */   
/*  74 */   private long allocatedGPU = 0L;
/*     */ 
/*     */   
/*  77 */   private final AtomicInteger isLocked = new AtomicInteger(0);
/*     */   
/*  79 */   private static final AtomicInteger lockedBufferCount = new AtomicInteger(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class DeferDeleteBuffer
/*     */   {
/*     */     int buffer;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     long size;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     DeferDeleteBuffer(int buffer, long allocatedGPU) {
/*  99 */       this.buffer = buffer;
/* 100 */       this.size = allocatedGPU;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/* 105 */   private static List<DeferDeleteBuffer> deferredDelete = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static IndexBuffer create(int numIndex, boolean isDynamic, boolean allowGPU) {
/* 116 */     return new IndexBuffer(numIndex, isDynamic, allowGPU);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private IndexBuffer(int numIndex, boolean isDynamic, boolean allowGPU) {
/* 127 */     this.numIndex = numIndex;
/* 128 */     this.isDynamic = isDynamic;
/* 129 */     this.refCount = 1;
/* 130 */     this.allowGPU = useGPU();
/* 131 */     this.systemDirty = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void allocate() {
/* 139 */     long dataSize = (4 * this.numIndex);
/*     */     
/* 141 */     deleteBuffers(true, true);
/*     */     
/* 143 */     this.systemBuffer = BufferUtil.newIntBuffer(this.numIndex);
/* 144 */     this.systemDirty = true;
/* 145 */     if (useMemoryStat) synchronized (memoryStatLock) {
/* 146 */         this.allocatedSystem = dataSize;
/* 147 */         memoryAllocatedSystem += dataSize;
/* 148 */         if (memoryAllocatedSystem > memoryPeakSystem) {
/* 149 */           memoryPeakSystem = memoryAllocatedSystem;
/*     */         }
/*     */       } 
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean canRender() {
/* 159 */     return (this.systemBuffer != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean bind() {
/* 169 */     boolean bound = false;
/*     */     
/* 171 */     if (this.allowGPU && this.systemDirty) {
/* 172 */       uploadToGPU();
/*     */     }
/* 174 */     if (this.bufferObject != 0) {
/*     */       
/* 176 */       if (Options.useVBO.inCore()) {
/* 177 */         GL15.glBindBuffer(34963, this.bufferObject);
/*     */       } else {
/* 179 */         ARBBufferObject.glBindBufferARB(34963, this.bufferObject);
/* 180 */       }  bound = true;
/*     */ 
/*     */     
/*     */     }
/* 184 */     else if (useGPU()) {
/*     */       
/* 186 */       if (Options.useVBO.inCore()) {
/* 187 */         GL15.glBindBuffer(34963, 0);
/*     */       } else {
/* 189 */         ARBBufferObject.glBindBufferARB(34963, 0);
/*     */       } 
/*     */     } 
/*     */     
/* 193 */     return bound;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void unbind() {
/* 203 */     if (!Backend.isGLThread()) {
/*     */       return;
/*     */     }
/* 206 */     if (useGPU())
/*     */     {
/* 208 */       if (Options.useVBO.inCore()) {
/* 209 */         GL15.glBindBuffer(34963, 0);
/*     */       } else {
/* 211 */         ARBBufferObject.glBindBufferARB(34963, 0);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IntBuffer lock() {
/* 222 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_UNLOCKED, LOCK_STATUS_INPROGRESS)) {
/* 223 */       throw GameCrashedException.forFailure("IndexBuffer double locked");
/*     */     }
/* 225 */     lockedBufferCount.incrementAndGet();
/*     */     
/* 227 */     if (this.systemBuffer == null)
/* 228 */       allocate(); 
/* 229 */     if (this.systemBuffer == null) {
/* 230 */       throw GameCrashedException.forFailure("VertexBuffer system buffer failed to allocate in lock");
/*     */     }
/* 232 */     this.systemDirty = true;
/* 233 */     this.systemBuffer.clear();
/*     */     
/* 235 */     this.isLocked.set(LOCK_STATUS_LOCKED);
/* 236 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IntBuffer getSystemBuffer() {
/* 246 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void unlock() {
/* 255 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_LOCKED, LOCK_STATUS_INPROGRESS)) {
/* 256 */       throw GameCrashedException.forFailure("IndexBuffer unlocked without lock");
/*     */     }
/* 258 */     if (this.allowGPU && this.systemDirty) {
/* 259 */       uploadToGPU();
/*     */     }
/* 261 */     this.systemBuffer.clear();
/*     */     
/* 263 */     lockedBufferCount.decrementAndGet();
/* 264 */     this.isLocked.set(LOCK_STATUS_UNLOCKED);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void uploadToGPU() {
/* 272 */     if (!Backend.isGLThread() || this.systemBuffer == null) {
/*     */       return;
/*     */     }
/* 275 */     this.systemDirty = false;
/*     */     
/* 277 */     if (this.bufferObject == 0)
/*     */     {
/* 279 */       if (Options.useVBO.inCore()) {
/* 280 */         this.bufferObject = GL15.glGenBuffers();
/*     */       } else {
/* 282 */         this.bufferObject = ARBBufferObject.glGenBuffersARB();
/*     */       } 
/*     */     }
/* 285 */     if (this.bufferObject != 0) {
/*     */       
/* 287 */       long dataSize = (4 * this.numIndex);
/*     */       
/* 289 */       this.systemBuffer.clear();
/* 290 */       if (Options.useVBO.inCore()) {
/*     */         
/* 292 */         GL15.glBindBuffer(34963, this.bufferObject);
/* 293 */         GL15.glBufferData(34963, this.systemBuffer, this.isDynamic ? 35048 : 35044);
/* 294 */         GL15.glBindBuffer(34963, 0);
/*     */       }
/*     */       else {
/*     */         
/* 298 */         ARBBufferObject.glBindBufferARB(34963, this.bufferObject);
/* 299 */         ARBBufferObject.glBufferDataARB(34963, this.systemBuffer, this.isDynamic ? 35048 : 35044);
/* 300 */         ARBBufferObject.glBindBufferARB(34963, 0);
/*     */       } 
/*     */       
/* 303 */       if (useMemoryStat) synchronized (memoryStatLock) {
/* 304 */           memoryAllocatedGPU += dataSize - this.allocatedGPU;
/* 305 */           this.allocatedGPU = dataSize;
/* 306 */           if (memoryAllocatedGPU > memoryPeakGPU) {
/* 307 */             memoryPeakGPU = memoryAllocatedGPU;
/*     */           }
/*     */         } 
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resize(int num) {
/* 318 */     if (num == this.numIndex) {
/*     */       return;
/*     */     }
/* 321 */     if (this.isLocked.get() != LOCK_STATUS_UNLOCKED) {
/* 322 */       throw GameCrashedException.forFailure("IndexBuffer resized during lock");
/*     */     }
/* 324 */     deleteBuffers(true, true);
/*     */     
/* 326 */     this.numIndex = (num > 0) ? num : 1;
/*     */     
/* 328 */     allocate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumIndex() {
/* 337 */     return this.numIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IndexBuffer reference() {
/* 346 */     this.refCount++;
/* 347 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 355 */     if (--this.refCount > 0)
/*     */       return; 
/* 357 */     deleteBuffers(true, true);
/* 358 */     this.systemDirty = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finalize() throws Throwable {
/* 367 */     deleteBuffers(true, true);
/* 368 */     super.finalize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void deleteBuffers(boolean deleteSystem, boolean deleteGPU) {
/* 379 */     if (deleteGPU && this.bufferObject != 0) {
/*     */       
/* 381 */       if (Backend.isGLThread()) {
/*     */         
/* 383 */         if (Options.useVBO.inCore()) {
/* 384 */           GL15.glDeleteBuffers(this.bufferObject);
/*     */         } else {
/* 386 */           ARBBufferObject.glDeleteBuffersARB(this.bufferObject);
/*     */         } 
/* 388 */         this.bufferObject = 0;
/* 389 */         if (useMemoryStat) synchronized (memoryStatLock) {
/* 390 */             memoryAllocatedGPU -= this.allocatedGPU;
/* 391 */             this.allocatedGPU = 0L;
/*     */           } 
/*     */       
/*     */       } else {
/*     */         
/* 396 */         synchronized (deferredDelete) {
/*     */           
/* 398 */           deferredDelete.add(new DeferDeleteBuffer(this.bufferObject, this.allocatedGPU));
/*     */         } 
/*     */       } 
/* 401 */       this.bufferObject = 0;
/* 402 */       this.allocatedGPU = 0L;
/*     */     } 
/* 404 */     if (deleteSystem && this.systemBuffer != null) {
/*     */       
/* 406 */       BufferUtil.deallocate(this.systemBuffer);
/* 407 */       this.systemBuffer = null;
/* 408 */       if (useMemoryStat) synchronized (memoryStatLock) {
/* 409 */           memoryAllocatedSystem -= this.allocatedSystem;
/* 410 */           this.allocatedSystem = 0L;
/*     */         } 
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deleteDeferred() {
/* 421 */     List<DeferDeleteBuffer> list = null;
/* 422 */     synchronized (deferredDelete) {
/*     */       
/* 424 */       if (deferredDelete.size() > 0) {
/*     */         
/* 426 */         list = new ArrayList<>();
/* 427 */         list.addAll(deferredDelete);
/* 428 */         deferredDelete.clear();
/*     */       } 
/*     */     } 
/* 431 */     if (list == null)
/*     */       return; 
/* 433 */     for (DeferDeleteBuffer buffer : list) {
/*     */       
/* 435 */       if (Options.useVBO.inCore()) {
/* 436 */         GL15.glDeleteBuffers(buffer.buffer);
/*     */       } else {
/* 438 */         ARBBufferObject.glDeleteBuffersARB(buffer.buffer);
/* 439 */       }  if (useMemoryStat) synchronized (memoryStatLock) {
/* 440 */           memoryAllocatedGPU -= buffer.size;
/*     */         } 
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean inGPU() {
/* 451 */     return (this.bufferObject != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean useGPU() {
/* 460 */     return !Options.useVBO.disabled();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\IndexBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */