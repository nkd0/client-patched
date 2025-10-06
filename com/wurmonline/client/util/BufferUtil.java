/*     */ package com.wurmonline.client.util;
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.lang.reflect.Method;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import sun.nio.ch.DirectBuffer;
/*     */ 
/*     */ public final class BufferUtil {
/*     */   private static final boolean DEBUG = false;
/*     */   
/*     */   static {
/*  18 */     if (Options.USE_DEV_DEBUG);
/*     */   }
/*     */   public static final boolean DEBUG_MEMORY = true;
/*  21 */   private static Object memoryLock = new Object();
/*  22 */   public static int memoryAllocated = 0;
/*  23 */   public static int memoryPeak = 0;
/*  24 */   public static int memoryRunning = 0;
/*     */ 
/*     */   
/*     */   private static class Cleaner
/*     */   {
/*     */     public static final boolean CLEAN_SUPPORTED;
/*     */     private static final Method directBufferAttachment;
/*     */     private static final Method directBufferViewedBuffer;
/*     */     
/*     */     static {
/*  34 */       Method attachmentMethod = null;
/*  35 */       Method viewedBufferMethod = null;
/*  36 */       boolean cleanSupported = false;
/*     */       try {
/*  38 */         attachmentMethod = Class.forName("sun.nio.ch.DirectBuffer").getMethod("attachment", new Class[0]);
/*  39 */         attachmentMethod.setAccessible(true);
/*  40 */         cleanSupported = true;
/*  41 */       } catch (Exception e) {
/*  42 */         System.out.println("Experimental direct buffer cleaner init failed : attachment : " + e.toString());
/*  43 */         cleanSupported = false;
/*     */       } 
/*  45 */       if (!cleanSupported)
/*  46 */         try { viewedBufferMethod = Class.forName("sun.nio.ch.DirectBuffer").getMethod("viewedBuffer", new Class[0]);
/*  47 */           viewedBufferMethod.setAccessible(true);
/*  48 */           cleanSupported = true; }
/*  49 */         catch (Exception e)
/*  50 */         { System.out.println("Experimental direct buffer cleaner init failed : viewedBuffer : " + e.toString());
/*  51 */           cleanSupported = false; }
/*     */          
/*  53 */       CLEAN_SUPPORTED = cleanSupported;
/*  54 */       directBufferAttachment = attachmentMethod;
/*  55 */       directBufferViewedBuffer = viewedBufferMethod;
/*  56 */       if (CLEAN_SUPPORTED) {
/*  57 */         System.out.println("Experimental direct buffer cleaner init successful");
/*     */       }
/*     */     }
/*     */     
/*     */     public static void clean(Buffer buffer) {
/*  62 */       if (CLEAN_SUPPORTED && buffer.isDirect()) {
/*     */         
/*     */         try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  70 */           DirectBuffer directBuffer = (DirectBuffer)buffer;
/*  71 */           DirectBuffer attachedBuffer = null;
/*  72 */           if (directBufferAttachment != null)
/*  73 */             attachedBuffer = (DirectBuffer)directBufferAttachment.invoke(directBuffer, new Object[0]); 
/*  74 */           if (directBufferViewedBuffer != null)
/*  75 */             attachedBuffer = (DirectBuffer)directBufferViewedBuffer.invoke(directBuffer, new Object[0]); 
/*  76 */           if (attachedBuffer != null && attachedBuffer.cleaner() != null) {
/*     */             
/*  78 */             attachedBuffer.cleaner().clean();
/*     */             
/*     */             return;
/*     */           } 
/*  82 */         } catch (Exception exception) {}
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer newByteBuffer(int numElements) {
/* 101 */     if (DEBUG) {
/*     */       
/* 103 */       System.out.println("Allocating byte buffer, size " + numElements);
/* 104 */       Thread.dumpStack();
/*     */     } 
/*     */     
/*     */     try {
/* 108 */       ByteBuffer buffer = BufferUtils.createByteBuffer(numElements);
/* 109 */       synchronized (memoryLock) { memoryAllocated += numElements; memoryRunning += numElements; if (memoryAllocated > memoryPeak) memoryPeak = memoryAllocated;  }
/* 110 */        return buffer;
/*     */     }
/* 112 */     catch (Exception e) {
/*     */       
/* 114 */       throw GameCrashedException.forFailure("Failed to allocate byte buffer (memory allocated: " + (memoryAllocated / 1048576) + "MiB)");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static FloatBuffer newFloatBuffer(int numElements) {
/* 120 */     if (DEBUG) {
/*     */       
/* 122 */       System.out.println("Allocating float buffer, size " + numElements);
/* 123 */       Thread.dumpStack();
/*     */     } 
/*     */     
/*     */     try {
/* 127 */       FloatBuffer buffer = BufferUtils.createFloatBuffer(numElements);
/* 128 */       synchronized (memoryLock) { memoryAllocated += numElements * 4; memoryRunning += numElements * 4; if (memoryAllocated > memoryPeak) memoryPeak = memoryAllocated;  }
/* 129 */        return buffer;
/*     */     }
/* 131 */     catch (Exception e) {
/*     */       
/* 133 */       throw GameCrashedException.forFailure("Failed to allocate float buffer (memory allocated: " + (memoryAllocated / 1048576) + "MiB)");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static IntBuffer newIntBuffer(int numElements) {
/* 139 */     if (DEBUG) {
/*     */       
/* 141 */       System.out.println("Allocating int buffer, size " + numElements);
/* 142 */       Thread.dumpStack();
/*     */     } 
/*     */     
/*     */     try {
/* 146 */       IntBuffer buffer = BufferUtils.createIntBuffer(numElements);
/* 147 */       synchronized (memoryLock) { memoryAllocated += numElements * 4; memoryRunning += numElements * 4; if (memoryAllocated > memoryPeak) memoryPeak = memoryAllocated;  }
/* 148 */        return buffer;
/*     */     }
/* 150 */     catch (Exception e) {
/*     */       
/* 152 */       throw GameCrashedException.forFailure("Failed to allocate int buffer (memory allocated: " + (memoryAllocated / 1048576) + "MiB)");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ShortBuffer newShortBuffer(int numElements) {
/* 158 */     if (DEBUG) {
/*     */       
/* 160 */       System.out.println("Allocating short buffer, size " + numElements);
/* 161 */       Thread.dumpStack();
/*     */     } 
/*     */     
/*     */     try {
/* 165 */       ShortBuffer buffer = BufferUtils.createShortBuffer(numElements);
/* 166 */       synchronized (memoryLock) { memoryAllocated += numElements * 2; memoryRunning += numElements * 2; if (memoryAllocated > memoryPeak) memoryPeak = memoryAllocated;  }
/* 167 */        return buffer;
/*     */     }
/* 169 */     catch (Exception e) {
/*     */       
/* 171 */       throw GameCrashedException.forFailure("Failed to allocate short buffer (memory allocated: " + (memoryAllocated / 1048576) + "MiB)");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static DoubleBuffer newDoubleBuffer(int numElements) {
/* 177 */     if (DEBUG) {
/*     */       
/* 179 */       System.out.println("Allocating double buffer, size " + numElements);
/* 180 */       Thread.dumpStack();
/*     */     } 
/*     */     
/*     */     try {
/* 184 */       DoubleBuffer buffer = BufferUtils.createDoubleBuffer(numElements);
/* 185 */       synchronized (memoryLock) { memoryAllocated += numElements * 8; memoryRunning += numElements * 8; if (memoryAllocated > memoryPeak) memoryPeak = memoryAllocated;  }
/* 186 */        return buffer;
/*     */     }
/* 188 */     catch (Exception e) {
/*     */       
/* 190 */       throw GameCrashedException.forFailure("Failed to allocate double buffer (memory allocated: " + (memoryAllocated / 1048576) + "MiB)");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deallocate(Buffer buffer) {
/* 199 */     if (!(buffer instanceof DirectBuffer)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 205 */     DirectBuffer outerBuffer = (DirectBuffer)buffer;
/*     */ 
/*     */ 
/*     */     
/* 209 */     int elementSize = 1;
/* 210 */     if (buffer instanceof ShortBuffer) {
/* 211 */       elementSize = 2;
/* 212 */     } else if (buffer instanceof IntBuffer || buffer instanceof FloatBuffer) {
/* 213 */       elementSize = 4;
/* 214 */     } else if (buffer instanceof DoubleBuffer) {
/* 215 */       elementSize = 8;
/* 216 */     }  int estimatedSize = elementSize * buffer.capacity();
/* 217 */     synchronized (memoryLock) { memoryAllocated -= estimatedSize; }
/*     */ 
/*     */     
/* 220 */     if (outerBuffer.cleaner() != null) {
/*     */       
/* 222 */       outerBuffer.cleaner().clean();
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 227 */       Cleaner.clean(buffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getAllocatedMemory() {
/* 233 */     return memoryAllocated;
/*     */   }
/*     */ 
/*     */   
/*     */   public static DoubleBuffer clone(DoubleBuffer buf) {
/* 238 */     if (buf == null)
/* 239 */       return null; 
/* 240 */     buf.rewind();
/*     */     
/* 242 */     DoubleBuffer copy = newDoubleBuffer(buf.limit());
/* 243 */     copy.put(buf);
/* 244 */     copy.rewind();
/* 245 */     buf.rewind();
/*     */     
/* 247 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public static FloatBuffer clone(FloatBuffer buf) {
/* 252 */     if (buf == null)
/* 253 */       return null; 
/* 254 */     buf.rewind();
/*     */     
/* 256 */     FloatBuffer copy = newFloatBuffer(buf.limit());
/* 257 */     copy.put(buf);
/* 258 */     copy.rewind();
/* 259 */     buf.rewind();
/*     */     
/* 261 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public static IntBuffer clone(IntBuffer buf) {
/* 266 */     if (buf == null)
/* 267 */       return null; 
/* 268 */     buf.rewind();
/*     */     
/* 270 */     IntBuffer copy = newIntBuffer(buf.limit());
/* 271 */     copy.put(buf);
/* 272 */     copy.rewind();
/* 273 */     buf.rewind();
/*     */     
/* 275 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer clone(ByteBuffer buf) {
/* 280 */     if (buf == null)
/* 281 */       return null; 
/* 282 */     buf.rewind();
/*     */     
/* 284 */     ByteBuffer copy = newByteBuffer(buf.limit());
/* 285 */     copy.put(buf);
/* 286 */     copy.rewind();
/* 287 */     buf.rewind();
/*     */     
/* 289 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ShortBuffer clone(ShortBuffer buf) {
/* 294 */     if (buf == null)
/* 295 */       return null; 
/* 296 */     buf.rewind();
/*     */     
/* 298 */     ShortBuffer copy = newShortBuffer(buf.limit());
/* 299 */     copy.put(buf);
/* 300 */     copy.rewind();
/* 301 */     buf.rewind();
/*     */     
/* 303 */     return copy;
/*     */   }
/*     */   
/* 306 */   private static final FloatBuffer floatBuffer = newFloatBuffer(16);
/* 307 */   private static final IntBuffer intBuffer = newIntBuffer(16);
/* 308 */   private static final DoubleBuffer doubleBuffer = newDoubleBuffer(16);
/*     */ 
/*     */   
/*     */   public static final FloatBuffer wrap(float v0, float v1, float v2, float v3) {
/* 312 */     floatBuffer.clear();
/* 313 */     floatBuffer.put(v0).put(v1).put(v2).put(v3);
/* 314 */     floatBuffer.flip();
/* 315 */     return floatBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final FloatBuffer wrap(float[] v) {
/* 320 */     if (v.length > floatBuffer.capacity())
/*     */     {
/* 322 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 325 */     floatBuffer.clear();
/* 326 */     floatBuffer.put(v);
/* 327 */     floatBuffer.flip();
/* 328 */     return floatBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final FloatBuffer floatBuffer(int size) {
/* 333 */     if (size > floatBuffer.capacity())
/*     */     {
/* 335 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 338 */     floatBuffer.clear();
/* 339 */     floatBuffer.limit(size);
/* 340 */     return floatBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void unwrap(float[] v) {
/* 345 */     floatBuffer.rewind();
/* 346 */     if (v.length > floatBuffer.remaining())
/*     */     {
/* 348 */       throw GameCrashedException.forFailure("Buffer remaining mismatch");
/*     */     }
/*     */     
/* 351 */     floatBuffer.get(v).rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public static final IntBuffer wrap(int v0, int v1, int v2, int v3) {
/* 356 */     intBuffer.clear();
/* 357 */     intBuffer.put(v0).put(v1).put(v2).put(v3);
/* 358 */     intBuffer.flip();
/* 359 */     return intBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final IntBuffer wrap(int[] v) {
/* 364 */     if (v.length > intBuffer.capacity())
/*     */     {
/* 366 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 369 */     intBuffer.clear();
/* 370 */     intBuffer.put(v);
/* 371 */     intBuffer.flip();
/* 372 */     return intBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final IntBuffer intBuffer(int size) {
/* 377 */     if (size > intBuffer.capacity())
/*     */     {
/* 379 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 382 */     intBuffer.clear();
/* 383 */     intBuffer.limit(size);
/* 384 */     return intBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void unwrap(int[] v) {
/* 389 */     intBuffer.rewind();
/* 390 */     if (v.length > intBuffer.remaining())
/*     */     {
/* 392 */       throw GameCrashedException.forFailure("Buffer remaining mismatch");
/*     */     }
/*     */     
/* 395 */     intBuffer.get(v).rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public static final DoubleBuffer wrap(double v0, double v1, double v2, double v3) {
/* 400 */     doubleBuffer.clear();
/* 401 */     doubleBuffer.put(v0).put(v1).put(v2).put(v3);
/* 402 */     doubleBuffer.flip();
/* 403 */     return doubleBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final DoubleBuffer wrap(double[] v) {
/* 408 */     if (v.length > doubleBuffer.capacity())
/*     */     {
/* 410 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 413 */     doubleBuffer.clear();
/* 414 */     doubleBuffer.put(v);
/* 415 */     doubleBuffer.flip();
/* 416 */     return doubleBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final DoubleBuffer doubleBuffer(int size) {
/* 421 */     if (size > doubleBuffer.capacity())
/*     */     {
/* 423 */       throw GameCrashedException.forFailure("Buffer size mismatch");
/*     */     }
/*     */     
/* 426 */     doubleBuffer.clear();
/* 427 */     doubleBuffer.limit(size);
/* 428 */     return doubleBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void unwrap(double[] v) {
/* 433 */     doubleBuffer.rewind();
/* 434 */     if (v.length > doubleBuffer.remaining())
/*     */     {
/* 436 */       throw GameCrashedException.forFailure("Buffer remaining mismatch");
/*     */     }
/*     */     
/* 439 */     doubleBuffer.get(v).rewind();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\BufferUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */