/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import org.lwjgl.opengl.GL15;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class UniformBuffer
/*     */ {
/*  15 */   private static int LOCK_STATUS_UNLOCKED = 0;
/*     */   
/*  17 */   private static int LOCK_STATUS_INPROGRESS = 1;
/*     */   
/*  19 */   private static int LOCK_STATUS_LOCKED = 2;
/*     */ 
/*     */   
/*  22 */   private final AtomicInteger isLocked = new AtomicInteger(0);
/*     */   
/*  24 */   private int bufferObject = 0;
/*  25 */   private int size = 0;
/*     */   
/*     */   private FloatBuffer systemBuffer;
/*     */   
/*     */   private boolean systemDirty;
/*     */   
/*     */   public UniformBuffer(int size) {
/*  32 */     this.size = size;
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/*  37 */     deleteBuffers();
/*     */   }
/*     */ 
/*     */   
/*     */   private void allocate() {
/*  42 */     if (this.systemBuffer != null) {
/*  43 */       BufferUtil.deallocate(this.systemBuffer);
/*     */     }
/*  45 */     this.systemBuffer = BufferUtil.newFloatBuffer(this.size);
/*     */   }
/*     */ 
/*     */   
/*     */   private void uploadToGPU() {
/*  50 */     this.systemBuffer.flip();
/*  51 */     if (this.bufferObject == 0) {
/*     */       
/*  53 */       this.systemBuffer.limit(this.systemBuffer.capacity());
/*  54 */       this.bufferObject = GL15.glGenBuffers();
/*  55 */       GL15.glBindBuffer(35345, this.bufferObject);
/*  56 */       GL15.glBufferData(35345, this.systemBuffer, 35048);
/*  57 */       GL15.glBindBuffer(35345, 0);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  62 */       GL15.glBindBuffer(35345, this.bufferObject);
/*  63 */       GL15.glBufferSubData(35345, 0L, this.systemBuffer);
/*  64 */       GL15.glBindBuffer(35345, 0);
/*     */     } 
/*     */     
/*  67 */     this.systemDirty = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/*  72 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatBuffer lock() {
/*  82 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_UNLOCKED, LOCK_STATUS_INPROGRESS)) {
/*  83 */       throw GameCrashedException.forFailure("UniformBuffer double locked");
/*     */     }
/*  85 */     if (this.systemBuffer == null)
/*  86 */       allocate(); 
/*  87 */     if (this.systemBuffer == null) {
/*  88 */       throw GameCrashedException.forFailure("UniformBuffer system buffer failed to allocate in lock");
/*     */     }
/*  90 */     this.systemDirty = true;
/*     */     
/*  92 */     this.systemBuffer.clear();
/*     */     
/*  94 */     this.isLocked.set(LOCK_STATUS_LOCKED);
/*  95 */     return this.systemBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unlock() {
/* 104 */     if (!this.isLocked.compareAndSet(LOCK_STATUS_LOCKED, LOCK_STATUS_INPROGRESS)) {
/* 105 */       throw GameCrashedException.forFailure("UniformBuffer unlocked without lock");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     this.isLocked.set(LOCK_STATUS_UNLOCKED);
/*     */   }
/*     */ 
/*     */   
/*     */   public void upload() {
/* 116 */     if (this.systemDirty) {
/* 117 */       uploadToGPU();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void deleteBuffers() {
/* 125 */     if (this.bufferObject != 0)
/* 126 */       GL15.glDeleteBuffers(this.bufferObject); 
/* 127 */     this.bufferObject = 0;
/*     */     
/* 129 */     if (this.systemBuffer != null) {
/* 130 */       BufferUtil.deallocate(this.systemBuffer);
/*     */     }
/* 132 */     this.systemBuffer = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getObject() {
/* 137 */     return this.bufferObject;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\UniformBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */