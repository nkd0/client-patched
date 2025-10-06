/*     */ package com.wurmonline.client.renderer.model.collada.util;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColorRGBA;
/*     */ import com.wurmonline.math.Vector2f;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.WeakHashMap;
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
/*     */ public final class BufferUtils
/*     */ {
/*  30 */   private static final Vector2f TEMP_VEC_2 = new Vector2f();
/*  31 */   private static final Vector3f TEMP_VEC_3 = new Vector3f();
/*  32 */   private static final ColorRGBA TEMP_COLOR = new ColorRGBA();
/*     */ 
/*     */   
/*  35 */   private static final Map<Buffer, Object> TRACKING_HASH = Collections.synchronizedMap(new WeakHashMap<>());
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
/*     */   public static void setInBuffer(ColorRGBA color, FloatBuffer buf, int index) {
/*  60 */     buf.position(index * 4);
/*  61 */     buf.put(color.getR());
/*  62 */     buf.put(color.getG());
/*  63 */     buf.put(color.getB());
/*  64 */     buf.put(color.getA());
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
/*     */   public static void populateFromBuffer(ColorRGBA color, FloatBuffer buf, int index) {
/*  79 */     color.setR(buf.get(index * 4));
/*  80 */     color.setG(buf.get(index * 4 + 1));
/*  81 */     color.setB(buf.get(index * 4 + 2));
/*  82 */     color.setA(buf.get(index * 4 + 3));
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
/*     */   public static ColorRGBA[] getColorArray(FloatBuffer buff) {
/*  94 */     buff.rewind();
/*  95 */     ColorRGBA[] colors = new ColorRGBA[buff.limit() >> 2];
/*  96 */     for (int x = 0; x < colors.length; x++) {
/*     */ 
/*     */       
/*  99 */       ColorRGBA c = new ColorRGBA(buff.get(), buff.get(), buff.get(), buff.get());
/* 100 */       colors[x] = c;
/*     */     } 
/* 102 */     return colors;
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
/*     */   public static void copyInternalColor(FloatBuffer buf, int fromPos, int toPos) {
/* 118 */     copyInternal(buf, fromPos * 4, toPos * 4, 4);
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
/*     */   public static boolean equals(ColorRGBA check, FloatBuffer buf, int index) {
/* 134 */     populateFromBuffer(TEMP_COLOR, buf, index);
/* 135 */     return TEMP_COLOR.equals(check);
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
/*     */   public static void setInBuffer(Vector3f vector, FloatBuffer buf, int index) {
/* 152 */     if (buf == null) {
/*     */       return;
/*     */     }
/*     */     
/* 156 */     if (vector == null) {
/*     */       
/* 158 */       buf.put(index * 3, 0.0F);
/* 159 */       buf.put(index * 3 + 1, 0.0F);
/* 160 */       buf.put(index * 3 + 2, 0.0F);
/*     */     }
/*     */     else {
/*     */       
/* 164 */       buf.put(index * 3, vector.x);
/* 165 */       buf.put(index * 3 + 1, vector.y);
/* 166 */       buf.put(index * 3 + 2, vector.z);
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
/*     */   public static void populateFromBuffer(Vector3f vector, FloatBuffer buf, int index) {
/* 182 */     vector.x = buf.get(index * 3);
/* 183 */     vector.y = buf.get(index * 3 + 1);
/* 184 */     vector.z = buf.get(index * 3 + 2);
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
/*     */   public static Vector3f[] getVector3Array(FloatBuffer buff) {
/* 196 */     buff.clear();
/* 197 */     Vector3f[] verts = new Vector3f[buff.limit() / 3];
/* 198 */     for (int x = 0; x < verts.length; x++) {
/*     */       
/* 200 */       Vector3f v = new Vector3f(buff.get(), buff.get(), buff.get());
/* 201 */       verts[x] = v;
/*     */     } 
/* 203 */     return verts;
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
/*     */   public static void copyInternalVector3(FloatBuffer buf, int fromPos, int toPos) {
/* 219 */     copyInternal(buf, fromPos * 3, toPos * 3, 3);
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
/*     */   public static void normalizeVector3(FloatBuffer buf, int index) {
/* 232 */     populateFromBuffer(TEMP_VEC_3, buf, index);
/* 233 */     TEMP_VEC_3.normalizeLocal();
/* 234 */     setInBuffer(TEMP_VEC_3, buf, index);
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
/*     */   public static void addInBuffer(Vector3f toAdd, FloatBuffer buf, int index) {
/* 249 */     populateFromBuffer(TEMP_VEC_3, buf, index);
/* 250 */     TEMP_VEC_3.addLocal(toAdd);
/* 251 */     setInBuffer(TEMP_VEC_3, buf, index);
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
/*     */   public static void multInBuffer(Vector3f toMult, FloatBuffer buf, int index) {
/* 266 */     populateFromBuffer(TEMP_VEC_3, buf, index);
/* 267 */     TEMP_VEC_3.multLocal(toMult);
/* 268 */     setInBuffer(TEMP_VEC_3, buf, index);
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
/*     */   public static boolean equals(Vector3f check, FloatBuffer buf, int index) {
/* 284 */     populateFromBuffer(TEMP_VEC_3, buf, index);
/* 285 */     return TEMP_VEC_3.equals(check);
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
/*     */   public static void setInBuffer(Vector2f vector, FloatBuffer buf, int index) {
/* 302 */     buf.put(index * 2, vector.x);
/* 303 */     buf.put(index * 2 + 1, vector.y);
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
/*     */   public static void populateFromBuffer(Vector2f vector, FloatBuffer buf, int index) {
/* 318 */     vector.x = buf.get(index * 2);
/* 319 */     vector.y = buf.get(index * 2 + 1);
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
/*     */   public static Vector2f[] getVector2Array(FloatBuffer buff) {
/* 331 */     buff.clear();
/* 332 */     Vector2f[] verts = new Vector2f[buff.limit() / 2];
/* 333 */     for (int x = 0; x < verts.length; x++) {
/*     */       
/* 335 */       Vector2f v = new Vector2f(buff.get(), buff.get());
/* 336 */       verts[x] = v;
/*     */     } 
/* 338 */     return verts;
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
/*     */   public static void copyInternalVector2(FloatBuffer buf, int fromPos, int toPos) {
/* 354 */     copyInternal(buf, fromPos * 2, toPos * 2, 2);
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
/*     */   public static void normalizeVector2(FloatBuffer buf, int index) {
/* 367 */     populateFromBuffer(TEMP_VEC_2, buf, index);
/* 368 */     TEMP_VEC_2.normalizeLocal();
/* 369 */     setInBuffer(TEMP_VEC_2, buf, index);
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
/*     */   public static void addInBuffer(Vector2f toAdd, FloatBuffer buf, int index) {
/* 384 */     populateFromBuffer(TEMP_VEC_2, buf, index);
/* 385 */     TEMP_VEC_2.addLocal(toAdd);
/* 386 */     setInBuffer(TEMP_VEC_2, buf, index);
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
/*     */   public static void multInBuffer(Vector2f toMult, FloatBuffer buf, int index) {
/* 401 */     populateFromBuffer(TEMP_VEC_2, buf, index);
/* 402 */     TEMP_VEC_2.multLocal(toMult);
/* 403 */     setInBuffer(TEMP_VEC_2, buf, index);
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
/*     */   public static boolean equals(Vector2f check, FloatBuffer buf, int index) {
/* 419 */     populateFromBuffer(TEMP_VEC_2, buf, index);
/* 420 */     return TEMP_VEC_2.equals(check);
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
/*     */   public static int[] getIntArray(IntBuffer buff) {
/* 434 */     if (buff == null)
/* 435 */       return null; 
/* 436 */     buff.clear();
/* 437 */     int[] inds = new int[buff.limit()];
/* 438 */     for (int x = 0; x < inds.length; x++)
/*     */     {
/* 440 */       inds[x] = buff.get();
/*     */     }
/* 442 */     return inds;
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
/*     */   public static float[] getFloatArray(FloatBuffer buff) {
/* 454 */     if (buff == null)
/* 455 */       return null; 
/* 456 */     buff.clear();
/* 457 */     float[] inds = new float[buff.limit()];
/* 458 */     for (int x = 0; x < inds.length; x++)
/*     */     {
/* 460 */       inds[x] = buff.get();
/*     */     }
/* 462 */     return inds;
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
/*     */   public static void copyInternal(FloatBuffer buf, int fromPos, int toPos, int length) {
/* 481 */     float[] data = new float[length];
/* 482 */     buf.position(fromPos);
/* 483 */     buf.get(data);
/* 484 */     buf.position(toPos);
/* 485 */     buf.put(data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void printCurrentDirectMemory(StringBuilder store) {
/* 492 */     long totalHeld = 0L;
/*     */     
/* 494 */     List<Buffer> bufs = new ArrayList<>(TRACKING_HASH.keySet());
/* 495 */     int fBufs = 0, bBufs = 0, iBufs = 0, sBufs = 0, dBufs = 0;
/* 496 */     int fBufsM = 0, bBufsM = 0, iBufsM = 0, sBufsM = 0, dBufsM = 0;
/* 497 */     for (Buffer b : bufs) {
/*     */       
/* 499 */       if (b instanceof java.nio.ByteBuffer) {
/*     */         
/* 501 */         totalHeld += b.capacity();
/* 502 */         bBufsM += b.capacity();
/* 503 */         bBufs++; continue;
/*     */       } 
/* 505 */       if (b instanceof FloatBuffer) {
/*     */         
/* 507 */         totalHeld += (b.capacity() * 4);
/* 508 */         fBufsM += b.capacity() * 4;
/* 509 */         fBufs++; continue;
/*     */       } 
/* 511 */       if (b instanceof IntBuffer) {
/*     */         
/* 513 */         totalHeld += (b.capacity() * 4);
/* 514 */         iBufsM += b.capacity() * 4;
/* 515 */         iBufs++; continue;
/*     */       } 
/* 517 */       if (b instanceof java.nio.ShortBuffer) {
/*     */         
/* 519 */         totalHeld += (b.capacity() * 2);
/* 520 */         sBufsM += b.capacity() * 2;
/* 521 */         sBufs++; continue;
/*     */       } 
/* 523 */       if (b instanceof java.nio.DoubleBuffer) {
/*     */         
/* 525 */         totalHeld += (b.capacity() * 8);
/* 526 */         dBufsM += b.capacity() * 8;
/* 527 */         dBufs++;
/*     */       } 
/*     */     } 
/* 530 */     boolean printStout = (store == null);
/* 531 */     if (store == null)
/*     */     {
/* 533 */       store = new StringBuilder();
/*     */     }
/* 535 */     store.append("Existing buffers: ").append(bufs.size()).append("\n");
/* 536 */     store.append("(b: ").append(bBufs).append("  f: ").append(fBufs)
/* 537 */       .append("  i: ").append(iBufs).append("  s: ").append(sBufs)
/* 538 */       .append("  d: ").append(dBufs).append(")").append("\n");
/* 539 */     store.append("Total direct memory held: ").append(totalHeld / 1024L).append("kb\n");
/* 540 */     store.append("(b: ").append(bBufsM / 1024).append("kb  f: ").append(fBufsM / 1024)
/* 541 */       .append("kb  i: ").append(iBufsM / 1024).append("kb  s: ").append(sBufsM / 1024)
/* 542 */       .append("kb  d: ").append(dBufsM / 1024).append("kb)").append("\n");
/* 543 */     if (printStout)
/*     */     {
/* 545 */       System.out.println(store.toString());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collad\\util\BufferUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */