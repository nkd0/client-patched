/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.LWJGLException;
/*     */ import org.lwjgl.input.Cursor;
/*     */ import org.newdawn.slick.util.Log;
/*     */ import org.newdawn.slick.util.ResourceLoader;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CursorLoader
/*     */ {
/*  22 */   private static CursorLoader single = new CursorLoader();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CursorLoader get() {
/*  30 */     return single;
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
/*     */   public Cursor getCursor(String ref, int x, int y) throws IOException, LWJGLException {
/*  50 */     LoadableImageData imageData = null;
/*     */     
/*  52 */     if (ref.endsWith(".tga")) {
/*  53 */       imageData = new TGAImageData();
/*     */     } else {
/*  55 */       imageData = new ImageIOImageData();
/*     */     } 
/*     */     
/*  58 */     ByteBuffer buf = imageData.loadImage(ResourceLoader.getResourceAsStream(ref), true, false, (int[])null);
/*  59 */     for (int i = 0; i < buf.limit(); i += 4) {
/*  60 */       byte red = buf.get(i);
/*  61 */       byte green = buf.get(i + 1);
/*  62 */       byte blue = buf.get(i + 2);
/*  63 */       byte alpha = buf.get(i + 3);
/*     */       
/*  65 */       buf.put(i + 2, red);
/*  66 */       buf.put(i + 1, green);
/*  67 */       buf.put(i, blue);
/*  68 */       buf.put(i + 3, alpha);
/*     */     } 
/*     */     
/*     */     try {
/*  72 */       int yspot = imageData.getHeight() - y - 1;
/*  73 */       if (yspot < 0) {
/*  74 */         yspot = 0;
/*     */       }
/*  76 */       return new Cursor(imageData.getTexWidth(), imageData.getTexHeight(), x, yspot, 1, buf.asIntBuffer(), null);
/*  77 */     } catch (Throwable e) {
/*  78 */       Log.info("Chances are you cursor is too small for this platform");
/*  79 */       throw new LWJGLException(e);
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
/*     */   public Cursor getCursor(ImageData imageData, int x, int y) throws IOException, LWJGLException {
/*  94 */     ByteBuffer buf = imageData.getImageBufferData();
/*  95 */     for (int i = 0; i < buf.limit(); i += 4) {
/*  96 */       byte red = buf.get(i);
/*  97 */       byte green = buf.get(i + 1);
/*  98 */       byte blue = buf.get(i + 2);
/*  99 */       byte alpha = buf.get(i + 3);
/*     */       
/* 101 */       buf.put(i + 2, red);
/* 102 */       buf.put(i + 1, green);
/* 103 */       buf.put(i, blue);
/* 104 */       buf.put(i + 3, alpha);
/*     */     } 
/*     */     
/*     */     try {
/* 108 */       int yspot = imageData.getHeight() - y - 1;
/* 109 */       if (yspot < 0) {
/* 110 */         yspot = 0;
/*     */       }
/* 112 */       return new Cursor(imageData.getTexWidth(), imageData.getTexHeight(), x, yspot, 1, buf.asIntBuffer(), null);
/* 113 */     } catch (Throwable e) {
/* 114 */       Log.info("Chances are you cursor is too small for this platform");
/* 115 */       throw new LWJGLException(e);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public Cursor getAnimatedCursor(String ref, int x, int y, int width, int height, int[] cursorDelays) throws IOException, LWJGLException {
/* 136 */     IntBuffer cursorDelaysBuffer = ByteBuffer.allocateDirect(cursorDelays.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
/* 137 */     for (int i = 0; i < cursorDelays.length; i++) {
/* 138 */       cursorDelaysBuffer.put(cursorDelays[i]);
/*     */     }
/* 140 */     cursorDelaysBuffer.flip();
/*     */     
/* 142 */     LoadableImageData imageData = new TGAImageData();
/* 143 */     ByteBuffer buf = imageData.loadImage(ResourceLoader.getResourceAsStream(ref), false, (int[])null);
/*     */     
/* 145 */     return new Cursor(width, height, x, y, cursorDelays.length, buf.asIntBuffer(), cursorDelaysBuffer);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\CursorLoader.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */