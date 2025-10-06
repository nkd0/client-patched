/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import org.lwjgl.opengl.ARBBufferObject;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL13;
/*     */ import org.lwjgl.opengl.GL15;
/*     */ import org.lwjgl.opengl.GL20;
/*     */ import org.lwjgl.opengl.GL30;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class VertexBuffer
/*     */ {
/*     */   public enum Usage
/*     */   {
/*  52 */     CORE,
/*  53 */     DEBUG,
/*  54 */     TERRAIN,
/*  55 */     CAVE,
/*  56 */     SKY,
/*  57 */     WATER,
/*  58 */     VEGETATION,
/*  59 */     DECORATION,
/*  60 */     MODEL,
/*  61 */     STRUCTURE,
/*  62 */     EFFECT,
/*  63 */     GUI,
/*  64 */     PICK;
/*     */   }
/*     */ 
/*     */   
/*  68 */   private static int LOCK_STATUS_UNLOCKED = 0;
/*     */   
/*  70 */   private static int LOCK_STATUS_INPROGRESS = 1;
/*     */   
/*  72 */   private static int LOCK_STATUS_LOCKED = 2;
/*     */ 
/*     */   
/*  75 */   public static boolean useMemoryStat = Options.debugsEnabled.value();
/*     */   
/*  77 */   public static final Object memoryStatLock = new Object();
/*     */   
/*  79 */   public static long memoryAllocatedSystem = 0L;
/*     */   
/*  81 */   public static long memoryPeakSystem = 0L;
/*     */   
/*  83 */   public static long memoryAllocatedGPU = 0L;
/*     */   
/*  85 */   public static long[] memoryAllocatedGPUUsage = new long[] { 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L };
/*     */   
/*  87 */   public static long memoryPeakGPU = 0L;
/*     */   
/*  89 */   public static AtomicLong memorySysModified = new AtomicLong(0L);
/*     */   
/*  91 */   public static AtomicLong[] memorySysModifiedUsage = new AtomicLong[] { new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  97 */   public static AtomicLong memoryGPUModified = new AtomicLong(0L);
/*     */   
/*  99 */   public static AtomicLong[] memoryGPUModifiedUsage = new AtomicLong[] { new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L), new AtomicLong(0L) };
/*     */ 
/*     */   
/*     */   private final Usage usage;
/*     */ 
/*     */   
/*     */   private int bufferObject;
/*     */ 
/*     */   
/*     */   private int arrayObject;
/*     */ 
/*     */   
/*     */   private final int bufferStride;
/*     */ 
/*     */   
/*     */   private final int numElements;
/*     */   
/*     */   private int numVertex;
/*     */   
/*     */   private final boolean hasCoords;
/*     */   
/*     */   private final boolean hasWeight;
/*     */   
/*     */   private final boolean hasNorm;
/*     */   
/*     */   private final boolean hasColor;
/*     */   
/*     */   private final boolean hasIndex;
/*     */   
/*     */   private final int texCount0;
/*     */   
/*     */   private final int texCount1;
/*     */   
/*     */   private final boolean isDynamic;
/*     */   
/*     */   private final boolean allowGPU;
/*     */   
/*     */   private FloatBuffer systemBuffer;
/*     */   
/*     */   private int refCount;
/*     */   
/*     */   private boolean systemDirty;
/*     */   
/*     */   private boolean boundBufferObject;
/*     */   
/* 144 */   private long allocatedSystem = 0L;
/*     */   
/* 146 */   private long allocatedGPU = 0L;
/*     */   
/* 148 */   private final AtomicInteger isLocked = new AtomicInteger(0);
/*     */   
/* 150 */   private static final AtomicInteger lockedBufferCount = new AtomicInteger(0);
/*     */   
/* 152 */   public static long memoryLimit = 0L;
/*     */ 
/*     */   
/* 155 */   private static boolean[] attributeEnabled = new boolean[7];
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
/*     */     long size;
/*     */ 
/*     */ 
/*     */     
/*     */     VertexBuffer.Usage usage;
/*     */ 
/*     */ 
/*     */     
/*     */     int arrayObject;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     DeferDeleteBuffer(int buffer, long allocatedGPU, VertexBuffer.Usage usage, int arrayObject) {
/* 180 */       this.buffer = buffer;
/* 181 */       this.size = allocatedGPU;
/* 182 */       this.usage = usage;
/* 183 */       this.arrayObject = arrayObject;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/* 188 */   private static List<DeferDeleteBuffer> deferredDelete = new ArrayList<>();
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
/*     */   public static VertexBuffer create(Usage usage, int numVertex, boolean hasCoords, boolean hasWeight, boolean hasNorm, boolean hasColor, boolean hasIndex, int texCoords0, int texCoords1, boolean isDynamic, boolean allowGPU) {
/* 208 */     return new VertexBuffer(usage, numVertex, hasCoords, hasWeight, hasNorm, hasColor, hasIndex, texCoords0, texCoords1, isDynamic, allowGPU);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private VertexBuffer(Usage usage, int numVertex, boolean hasCoords, boolean hasWeight, boolean hasNorm, boolean hasColor, boolean hasIndex, int texCoords0, int texCoords1, boolean isDynamic, boolean allowGPU) {
/* 228 */     this.usage = usage;
/* 229 */     this.numVertex = numVertex;
/* 230 */     this.hasCoords = hasCoords;
/* 231 */     this.hasWeight = hasWeight;
/* 232 */     this.hasNorm = hasNorm;
/* 233 */     this.hasColor = hasColor;
/* 234 */     this.hasIndex = hasIndex;
/* 235 */     this.texCount0 = texCoords0;
/* 236 */     this.texCount1 = texCoords1;
/* 237 */     this.isDynamic = isDynamic;
/*     */     
/* 239 */     this.allowGPU = useGPU();
/* 240 */     this.refCount = 1;
/* 241 */     this.systemDirty = false;
/* 242 */     this.boundBufferObject = false;
/*     */     
/* 244 */     this.numElements = (this.hasCoords ? 3 : 0) + (this.hasWeight ? 4 : 0) + (this.hasNorm ? 3 : 0) + (this.hasColor ? 4 : 0) + (this.hasIndex ? 4 : 0) + this.texCount0 + this.texCount1;
/* 245 */     this.bufferStride = this.numElements * 4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void allocate() {
/* 253 */     long dataSize = (this.bufferStride * this.numVertex);
/*     */     
/* 255 */     deleteBuffers(true, true);
/*     */     
/* 257 */     this.systemBuffer = BufferUtil.newFloatBuffer(this.numElements * this.numVertex);
/* 258 */     this.systemDirty = true;
/* 259 */     if (useMemoryStat) synchronized (memoryStatLock) {
/* 260 */         this.allocatedSystem = dataSize;
/* 261 */         memoryAllocatedSystem += dataSize;
/* 262 */         if (memoryAllocatedSystem > memoryPeakSystem) {
/* 263 */           memoryPeakSystem = memoryAllocatedSystem;
/*     */         }
/*     */       } 
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canRender() {
/* 273 */     return (this.systemBuffer != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean bind(boolean modern) {
/* 283 */     if (this.allowGPU && this.systemDirty) {
/* 284 */       uploadToGPU();
/*     */     }
/* 286 */     if (this.bufferObject != 0) {
/*     */       
/* 288 */       if (modern) {
/*     */         
/* 290 */         if (this.arrayObject == 0) {
/*     */           
/* 292 */           if (Options.useVBO.inCore()) {
/* 293 */             GL15.glBindBuffer(34962, this.bufferObject);
/*     */           } else {
/* 295 */             ARBBufferObject.glBindBufferARB(34962, this.bufferObject);
/* 296 */           }  bindAttribs();
/*     */         } 
/* 298 */         GL30.glBindVertexArray(this.arrayObject);
/* 299 */         return true;
/*     */       } 
/* 301 */       if (Options.useVBO.inCore()) {
/* 302 */         GL15.glBindBuffer(34962, this.bufferObject);
/*     */       } else {
/* 304 */         ARBBufferObject.glBindBufferARB(34962, this.bufferObject);
/* 305 */       }  this.boundBufferObject = true;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 310 */       if (useGPU())
/*     */       {
/* 312 */         if (Options.useVBO.inCore()) {
/* 313 */           GL15.glBindBuffer(34962, 0);
/*     */         } else {
/* 315 */           ARBBufferObject.glBindBufferARB(34962, 0);
/*     */         }  } 
/* 317 */       if (this.systemBuffer == null)
/* 318 */         return false; 
/* 319 */       this.boundBufferObject = false;
/*     */     } 
/*     */     
/* 322 */     int offset = 0;
/* 323 */     if (this.hasCoords) {
/*     */       
/* 325 */       if (this.boundBufferObject) {
/*     */         
/* 327 */         GL11.glVertexPointer(3, 5126, this.bufferStride, 0L);
/* 328 */         offset += 12;
/*     */       }
/*     */       else {
/*     */         
/* 332 */         GL11.glVertexPointer(3, this.bufferStride, this.systemBuffer);
/* 333 */         offset += 3;
/*     */       } 
/* 335 */       if (!attributeEnabled[0])
/*     */       {
/* 337 */         GL11.glEnableClientState(32884);
/* 338 */         attributeEnabled[0] = true;
/*     */       }
/*     */     
/* 341 */     } else if (attributeEnabled[0]) {
/*     */       
/* 343 */       GL11.glDisableClientState(32884);
/* 344 */       attributeEnabled[0] = false;
/*     */     } 
/*     */     
/* 347 */     if (this.hasWeight)
/*     */     {
/* 349 */       if (this.boundBufferObject) {
/*     */         
/* 351 */         GL20.glVertexAttribPointer(1, 4, 5126, false, this.bufferStride, offset);
/* 352 */         if (!attributeEnabled[1]) {
/*     */           
/* 354 */           GL20.glEnableVertexAttribArray(1);
/* 355 */           attributeEnabled[1] = true;
/*     */         } 
/* 357 */         offset += 16;
/*     */       }
/*     */       else {
/*     */         
/* 361 */         offset += 4;
/*     */       } 
/*     */     }
/* 364 */     if ((!this.hasWeight || !this.boundBufferObject) && attributeEnabled[1]) {
/*     */       
/* 366 */       GL20.glDisableVertexAttribArray(1);
/* 367 */       attributeEnabled[1] = false;
/*     */     } 
/*     */     
/* 370 */     if (this.hasNorm) {
/*     */       
/* 372 */       if (this.boundBufferObject) {
/*     */         
/* 374 */         GL11.glNormalPointer(5126, this.bufferStride, offset);
/*     */         
/* 376 */         offset += 12;
/*     */       }
/*     */       else {
/*     */         
/* 380 */         GL11.glNormalPointer(this.bufferStride, (FloatBuffer)this.systemBuffer.position(offset));
/* 381 */         offset += 3;
/*     */       } 
/* 383 */       if (!attributeEnabled[2])
/*     */       {
/* 385 */         GL11.glEnableClientState(32885);
/* 386 */         attributeEnabled[2] = true;
/*     */       }
/*     */     
/* 389 */     } else if (attributeEnabled[2]) {
/*     */       
/* 391 */       GL11.glDisableClientState(32885);
/* 392 */       attributeEnabled[2] = false;
/*     */     } 
/*     */     
/* 395 */     if (this.hasColor) {
/*     */       
/* 397 */       if (this.boundBufferObject) {
/*     */         
/* 399 */         GL11.glColorPointer(4, 5126, this.bufferStride, offset);
/*     */         
/* 401 */         offset += 16;
/*     */       }
/*     */       else {
/*     */         
/* 405 */         GL11.glColorPointer(4, this.bufferStride, (FloatBuffer)this.systemBuffer.position(offset));
/* 406 */         offset += 4;
/*     */       } 
/* 408 */       if (!attributeEnabled[3])
/*     */       {
/* 410 */         GL11.glEnableClientState(32886);
/* 411 */         attributeEnabled[3] = true;
/*     */       }
/*     */     
/* 414 */     } else if (attributeEnabled[3]) {
/*     */       
/* 416 */       GL11.glDisableClientState(32886);
/* 417 */       attributeEnabled[3] = false;
/*     */     } 
/*     */     
/* 420 */     if (this.hasIndex)
/*     */     {
/* 422 */       if (this.boundBufferObject) {
/*     */         
/* 424 */         GL20.glVertexAttribPointer(7, 4, 5126, false, this.bufferStride, offset);
/* 425 */         if (!attributeEnabled[4]) {
/*     */           
/* 427 */           GL20.glEnableVertexAttribArray(7);
/* 428 */           attributeEnabled[4] = true;
/*     */         } 
/* 430 */         offset += 16;
/*     */       }
/*     */       else {
/*     */         
/* 434 */         offset += 4;
/*     */       } 
/*     */     }
/* 437 */     if ((!this.hasIndex || !this.boundBufferObject) && attributeEnabled[4]) {
/*     */       
/* 439 */       GL20.glDisableVertexAttribArray(7);
/* 440 */       attributeEnabled[4] = false;
/*     */     } 
/*     */     
/* 443 */     if (this.texCount0 > 0) {
/*     */ 
/*     */ 
/*     */       
/* 447 */       if (this.boundBufferObject) {
/*     */         
/* 449 */         GL11.glTexCoordPointer(this.texCount0, 5126, this.bufferStride, offset);
/* 450 */         offset += this.texCount0 * 4;
/*     */       }
/*     */       else {
/*     */         
/* 454 */         GL11.glTexCoordPointer(this.texCount0, this.bufferStride, (FloatBuffer)this.systemBuffer.position(offset));
/* 455 */         offset += this.texCount0;
/*     */       } 
/* 457 */       if (!attributeEnabled[5])
/*     */       {
/* 459 */         GL11.glEnableClientState(32888);
/* 460 */         attributeEnabled[5] = true;
/*     */       }
/*     */     
/* 463 */     } else if (attributeEnabled[5]) {
/*     */       
/* 465 */       GL11.glDisableClientState(32888);
/* 466 */       attributeEnabled[5] = false;
/*     */     } 
/*     */     
/* 469 */     if (this.texCount1 > 0) {
/*     */ 
/*     */ 
/*     */       
/* 473 */       GL13.glClientActiveTexture(33985);
/* 474 */       if (this.boundBufferObject) {
/*     */         
/* 476 */         GL11.glTexCoordPointer(this.texCount1, 5126, this.bufferStride, offset);
/* 477 */         offset += this.texCount1 * 4;
/*     */       }
/*     */       else {
/*     */         
/* 481 */         GL11.glTexCoordPointer(this.texCount1, this.bufferStride, (FloatBuffer)this.systemBuffer.position(offset));
/* 482 */         offset += this.texCount1;
/*     */       } 
/* 484 */       if (!attributeEnabled[6]) {
/*     */         
/* 486 */         GL11.glEnableClientState(32888);
/* 487 */         attributeEnabled[6] = true;
/*     */       } 
/* 489 */       GL13.glClientActiveTexture(33984);
/*     */     }
/* 491 */     else if (attributeEnabled[6]) {
/*     */       
/* 493 */       GL13.glClientActiveTexture(33985);
/* 494 */       GL11.glDisableClientState(32888);
/* 495 */       GL13.glClientActiveTexture(33984);
/* 496 */       attributeEnabled[6] = false;
/*     */     } 
/*     */     
/* 499 */     if (!this.boundBufferObject) {
/* 500 */       this.systemBuffer.rewind();
/*     */     }
/* 502 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bindAttribs() {
/* 512 */     this.arrayObject = GL30.glGenVertexArrays();
/* 513 */     GL30.glBindVertexArray(this.arrayObject);
/* 514 */     int offset = 0;
/* 515 */     if (this.hasCoords) {
/*     */       
/* 517 */       GL20.glEnableVertexAttribArray(0);
/* 518 */       GL20.glVertexAttribPointer(0, 3, 5126, false, this.bufferStride, 0L);
/* 519 */       GL11.glVertexPointer(3, 5126, this.bufferStride, 0L);
/* 520 */       offset += 12;
/*     */     } 
/*     */     
/* 523 */     if (this.hasWeight) {
/*     */       
/* 525 */       GL20.glEnableVertexAttribArray(1);
/* 526 */       GL20.glVertexAttribPointer(1, 4, 5126, false, this.bufferStride, offset);
/* 527 */       offset += 16;
/*     */     } 
/*     */     
/* 530 */     if (this.hasNorm) {
/*     */       
/* 532 */       GL20.glEnableVertexAttribArray(2);
/* 533 */       GL20.glVertexAttribPointer(2, 3, 5126, false, this.bufferStride, offset);
/* 534 */       offset += 12;
/*     */     } 
/*     */     
/* 537 */     if (this.hasColor) {
/*     */       
/* 539 */       GL20.glEnableVertexAttribArray(3);
/* 540 */       GL20.glVertexAttribPointer(3, 4, 5126, false, this.bufferStride, offset);
/* 541 */       offset += 16;
/*     */     } 
/*     */     
/* 544 */     if (this.hasIndex) {
/*     */       
/* 546 */       GL20.glEnableVertexAttribArray(7);
/* 547 */       GL20.glVertexAttribPointer(7, 4, 5126, false, this.bufferStride, offset);
/* 548 */       offset += 16;
/*     */     } 
/*     */     
/* 551 */     if (this.texCount0 > 0) {
/*     */       
/* 553 */       GL20.glEnableVertexAttribArray(8);
/* 554 */       GL20.glVertexAttribPointer(8, this.texCount0, 5126, false, this.bufferStride, offset);
/* 555 */       offset += this.texCount0 * 4;
/*     */     } 
/* 557 */     if (this.texCount1 > 0) {
/*     */       
/* 559 */       GL20.glEnableVertexAttribArray(9);
/* 560 */       GL20.glVertexAttribPointer(9, this.texCount1, 5126, false, this.bufferStride, offset);
/* 561 */       offset += this.texCount1 * 4;
/*     */     } 
/*     */     
/* 564 */     GL30.glBindVertexArray(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void unbind() {
/* 573 */     if (!Backend.isGLThread()) {
/*     */       return;
/*     */     }
/* 576 */     if (Options.useVBO.inCore()) {
/* 577 */       GL15.glBindBuffer(34962, 0);
/*     */     } else {
/* 579 */       ARBBufferObject.glBindBufferARB(34962, 0);
/*     */     } 
/* 581 */     GL11.glDisableClientState(32884);
/* 582 */     if (useGPU())
/* 583 */       GL20.glDisableVertexAttribArray(1); 
/* 584 */     GL11.glDisableClientState(32885);
/* 585 */     GL11.glDisableClientState(32886);
/* 586 */     if (useGPU())
/* 587 */       GL20.glDisableVertexAttribArray(7); 
/* 588 */     GL11.glDisableClientState(32888);
/* 589 */     GL13.glClientActiveTexture(33985);
/* 590 */     GL11.glDisableClientState(32888);
/* 591 */     GL13.glClientActiveTexture(33984);
/*     */     
/* 593 */     for (int i = 0; i < attributeEnabled.length; i++) {
/* 594 */       attributeEnabled[i] = false;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatBuffer lock() {
/* 604 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_UNLOCKED, LOCK_STATUS_INPROGRESS)) {
/* 605 */       throw GameCrashedException.forFailure("VertexBuffer double locked");
/*     */     }
/* 607 */     lockedBufferCount.incrementAndGet();
/*     */     
/* 609 */     if (this.systemBuffer == null)
/* 610 */       allocate(); 
/* 611 */     if (this.systemBuffer == null) {
/* 612 */       throw GameCrashedException.forFailure("VertexBuffer system buffer failed to allocate in lock");
/*     */     }
/* 614 */     this.systemDirty = true;
/*     */     
/* 616 */     this.isLocked.set(LOCK_STATUS_LOCKED);
/* 617 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final FloatBuffer getSystemBuffer() {
/* 627 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unlock() {
/* 636 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_LOCKED, LOCK_STATUS_INPROGRESS)) {
/* 637 */       throw GameCrashedException.forFailure("VertexBuffer unlocked without lock");
/*     */     }
/* 639 */     if (this.allowGPU && this.systemDirty) {
/* 640 */       uploadToGPU();
/*     */     }
/* 642 */     this.systemBuffer.rewind();
/* 643 */     if (useMemoryStat) {
/*     */       
/* 645 */       memorySysModified.addAndGet(this.systemBuffer.capacity());
/* 646 */       memorySysModifiedUsage[this.usage.ordinal()].addAndGet(this.systemBuffer.capacity());
/*     */     } 
/*     */     
/* 649 */     lockedBufferCount.decrementAndGet();
/* 650 */     this.isLocked.set(LOCK_STATUS_UNLOCKED);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void uploadToGPU() {
/* 658 */     if (!Backend.isGLThread() || this.systemBuffer == null) {
/*     */       return;
/*     */     }
/* 661 */     this.systemDirty = false;
/*     */     
/* 663 */     if (this.bufferObject == 0)
/*     */     {
/* 665 */       if (Options.useVBO.inCore()) {
/* 666 */         this.bufferObject = GL15.glGenBuffers();
/*     */       } else {
/* 668 */         this.bufferObject = ARBBufferObject.glGenBuffersARB();
/*     */       } 
/*     */     }
/* 671 */     if (this.bufferObject != 0) {
/*     */       
/* 673 */       long dataSize = (this.bufferStride * this.numVertex);
/*     */       
/* 675 */       this.systemBuffer.rewind();
/* 676 */       if (Options.useVBO.inCore()) {
/*     */         
/* 678 */         GL15.glBindBuffer(34962, this.bufferObject);
/* 679 */         GL15.glBufferData(34962, this.systemBuffer, this.isDynamic ? 35048 : 35044);
/* 680 */         GL15.glBindBuffer(34962, 0);
/*     */       }
/*     */       else {
/*     */         
/* 684 */         ARBBufferObject.glBindBufferARB(34962, this.bufferObject);
/* 685 */         ARBBufferObject.glBufferDataARB(34962, this.systemBuffer, this.isDynamic ? 35048 : 35044);
/* 686 */         ARBBufferObject.glBindBufferARB(34962, 0);
/*     */       } 
/*     */       
/* 689 */       if (useMemoryStat) synchronized (memoryStatLock) {
/* 690 */           if (dataSize != this.allocatedGPU) {
/* 691 */             memoryAllocatedGPU += dataSize - this.allocatedGPU;
/* 692 */             memoryAllocatedGPUUsage[this.usage.ordinal()] = memoryAllocatedGPUUsage[this.usage.ordinal()] + dataSize - this.allocatedGPU;
/* 693 */             if (memoryAllocatedGPU > memoryPeakGPU)
/* 694 */               memoryPeakGPU = memoryAllocatedGPU; 
/* 695 */             this.allocatedGPU = dataSize;
/*     */           } 
/* 697 */           memoryGPUModified.addAndGet(dataSize);
/* 698 */           memoryGPUModifiedUsage[this.usage.ordinal()].addAndGet(dataSize);
/*     */         } 
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resize(int num) {
/* 709 */     if (num == this.numVertex) {
/*     */       return;
/*     */     }
/* 712 */     if (this.isLocked.get() != LOCK_STATUS_UNLOCKED) {
/* 713 */       throw GameCrashedException.forFailure("VertexBuffer resized during lock");
/*     */     }
/* 715 */     deleteBuffers(true, true);
/*     */     
/* 717 */     this.numVertex = (num > 0) ? num : 1;
/*     */     
/* 719 */     allocate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumVertex() {
/* 728 */     return this.numVertex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumComponents() {
/* 738 */     return this.numElements;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasCoords() {
/* 747 */     return this.hasCoords;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasWeights() {
/* 756 */     return this.hasWeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasNormals() {
/* 765 */     return this.hasNorm;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasColors() {
/* 774 */     return this.hasColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean hasIndex() {
/* 783 */     return this.hasIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getTexCount(int layer) {
/* 793 */     if (layer == 0)
/* 794 */       return this.texCount0; 
/* 795 */     if (layer == 1)
/* 796 */       return this.texCount1; 
/* 797 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final VertexBuffer reference() {
/* 806 */     this.refCount++;
/* 807 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 815 */     if (--this.refCount > 0)
/*     */       return; 
/* 817 */     deleteBuffers(true, true);
/* 818 */     this.systemDirty = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finalize() throws Throwable {
/* 827 */     deleteBuffers(true, true);
/* 828 */     super.finalize();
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
/* 839 */     if (deleteGPU && this.bufferObject != 0) {
/*     */       
/* 841 */       if (Backend.isGLThread()) {
/*     */         
/* 843 */         if (Options.useVBO.inCore()) {
/* 844 */           GL15.glDeleteBuffers(this.bufferObject);
/*     */         } else {
/* 846 */           ARBBufferObject.glDeleteBuffersARB(this.bufferObject);
/* 847 */         }  if (this.arrayObject != 0) {
/* 848 */           GL30.glDeleteVertexArrays(this.arrayObject);
/*     */         }
/* 850 */         this.bufferObject = 0;
/* 851 */         this.arrayObject = 0;
/* 852 */         if (useMemoryStat) synchronized (memoryStatLock) {
/* 853 */             memoryAllocatedGPU -= this.allocatedGPU;
/* 854 */             memoryAllocatedGPUUsage[this.usage.ordinal()] = memoryAllocatedGPUUsage[this.usage.ordinal()] - this.allocatedGPU;
/* 855 */             this.allocatedGPU = 0L;
/*     */           } 
/*     */       
/*     */       } else {
/*     */         
/* 860 */         synchronized (deferredDelete) {
/*     */           
/* 862 */           deferredDelete.add(new DeferDeleteBuffer(this.bufferObject, this.allocatedGPU, this.usage, this.arrayObject));
/*     */         } 
/*     */       } 
/* 865 */       this.bufferObject = 0;
/* 866 */       this.allocatedGPU = 0L;
/*     */     } 
/* 868 */     if (deleteSystem && this.systemBuffer != null) {
/*     */       
/* 870 */       BufferUtil.deallocate(this.systemBuffer);
/* 871 */       this.systemBuffer = null;
/* 872 */       if (useMemoryStat) synchronized (memoryStatLock) {
/* 873 */           memoryAllocatedSystem -= this.allocatedSystem;
/* 874 */           this.allocatedSystem = 0L;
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
/* 885 */     List<DeferDeleteBuffer> list = null;
/* 886 */     synchronized (deferredDelete) {
/*     */       
/* 888 */       if (deferredDelete.size() > 0) {
/*     */         
/* 890 */         list = new ArrayList<>();
/* 891 */         list.addAll(deferredDelete);
/* 892 */         deferredDelete.clear();
/*     */       } 
/*     */     } 
/* 895 */     if (list == null)
/*     */       return; 
/* 897 */     for (DeferDeleteBuffer buffer : list) {
/*     */       
/* 899 */       if (Options.useVBO.inCore()) {
/* 900 */         GL15.glDeleteBuffers(buffer.buffer);
/*     */       } else {
/* 902 */         ARBBufferObject.glDeleteBuffersARB(buffer.buffer);
/*     */       } 
/* 904 */       if (buffer.arrayObject != 0) {
/* 905 */         GL30.glDeleteVertexArrays(buffer.arrayObject);
/*     */       }
/* 907 */       if (useMemoryStat) synchronized (memoryStatLock) {
/* 908 */           memoryAllocatedGPU -= buffer.size;
/* 909 */           memoryAllocatedGPUUsage[buffer.usage.ordinal()] = memoryAllocatedGPUUsage[buffer.usage.ordinal()] - buffer.size;
/*     */         } 
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean useGPU() {
/* 920 */     return !Options.useVBO.disabled();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void resetRunningCounters() {
/* 928 */     useMemoryStat = Options.debugsEnabled.value();
/* 929 */     memorySysModified.set(0L);
/* 930 */     memoryGPUModified.set(0L);
/* 931 */     for (int i = 0; i < memorySysModifiedUsage.length; i++) {
/*     */       
/* 933 */       memorySysModifiedUsage[i].set(0L);
/* 934 */       memoryGPUModifiedUsage[i].set(0L);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\VertexBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */