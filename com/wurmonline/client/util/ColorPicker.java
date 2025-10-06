/*     */ package com.wurmonline.client.util;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ColorPicker
/*     */ {
/*     */   public static final int MATRIX_SIZE = 4;
/*  26 */   private static IntBuffer selectBuffer = BufferUtil.newIntBuffer(4096);
/*     */ 
/*     */   
/*  29 */   private static List<int[]> colorPickingObjects = (List)new ArrayList<>();
/*  30 */   private static int[] colorNameStack = new int[6];
/*     */   
/*     */   private static byte expectedNameParts;
/*     */   
/*     */   private static byte currentIndex;
/*     */   private static Offscreen fbo;
/*     */   private static Pipeline pipeline;
/*     */   private static Queue queue;
/*     */   private static Color colorCurrent;
/*  39 */   private static final Map<Integer, Integer> colorCandidates = new HashMap<>();
/*  40 */   private static final List<String> colorErrors = new ArrayList<>();
/*     */   
/*     */   private static final int SAMPLES = 16;
/*  43 */   private static final ByteBuffer readPixels = BufferUtil.newByteBuffer(48);
/*     */ 
/*     */   
/*     */   public static void init() {
/*  47 */     fbo = new Offscreen();
/*  48 */     fbo.init(4, 4, true, true, false, false, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  53 */     pipeline = new Pipeline((Target)fbo);
/*     */     
/*  55 */     pipeline.timeDebugMergeAndSort = Debugs.PICK_WORLD_MERGEANDSORT;
/*  56 */     pipeline.timeDebugFlush = Debugs.PICK_WORLD_FLUSH;
/*     */     
/*  58 */     queue = new Queue(2048, false);
/*  59 */     queue.timeDebug = Debugs.PICK_WORLD_QUEUE;
/*  60 */     pipeline.addQueue(31, queue);
/*     */     
/*  62 */     colorCurrent = new Color();
/*     */     
/*  64 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_PICK, Debugs.PICK_WORLD);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushName(int name) {
/*  69 */     colorPushName(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void popName() {
/*  74 */     colorPopName();
/*     */   }
/*     */ 
/*     */   
/*     */   public static IntBuffer getSelectBuffer() {
/*  79 */     return selectBuffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Pipeline getPipeline() {
/*  84 */     return pipeline;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Queue getQueue() {
/*  89 */     return queue;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void colorBegin() {
/*  94 */     colorCurrent.set(0.0F, 0.0F, 0.0F, 1.0F);
/*  95 */     colorPickingObjects.clear();
/*  96 */     currentIndex = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void colorEnd() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public static int colorAnalyze() {
/* 107 */     readPixels.clear();
/*     */     
/* 109 */     fbo.activate();
/* 110 */     fbo.readPixels(0, 0, 4, 4, readPixels);
/* 111 */     fbo.deactivate();
/*     */ 
/*     */     
/* 114 */     colorCandidates.clear();
/* 115 */     colorErrors.clear();
/*     */ 
/*     */     
/* 118 */     byte[] colorBytes = new byte[3];
/* 119 */     for (int i = 0; i < 16; i++) {
/*     */       
/* 121 */       readPixels.get(colorBytes);
/* 122 */       int cr = colorBytes[0];
/* 123 */       if (cr < 0)
/* 124 */         cr = 256 + cr; 
/* 125 */       int cg = colorBytes[1];
/* 126 */       if (cg < 0)
/* 127 */         cg = 256 + cg; 
/* 128 */       int cb = colorBytes[2];
/* 129 */       if (cb < 0)
/* 130 */         cb = 256 + cb; 
/* 131 */       int j = cr + (cg << 8 & 0xFF00) + (cb << 16 & 0xFF0000);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 136 */       if (j != 0 && j != 16777215)
/*     */       {
/*     */ 
/*     */         
/* 140 */         if (j > colorPickingObjects.size()) {
/*     */ 
/*     */           
/* 143 */           colorErrors.add("WARNING: Invalid pick 0x" + Integer.toHexString(j) + " (size " + colorPickingObjects.size() + ")");
/*     */         }
/*     */         else {
/*     */           
/* 147 */           Integer key = Integer.valueOf(j);
/* 148 */           Integer oldValue = colorCandidates.get(key);
/* 149 */           int newValue = (oldValue != null) ? (oldValue.intValue() + 1) : 1;
/* 150 */           colorCandidates.put(key, Integer.valueOf(newValue));
/*     */         } 
/*     */       }
/*     */     } 
/* 154 */     if (!colorErrors.isEmpty()) {
/*     */       
/* 156 */       System.out.println("There were errors:");
/* 157 */       for (String error : colorErrors)
/*     */       {
/* 159 */         System.out.println(error);
/*     */       }
/*     */     } 
/*     */     
/* 163 */     int id = 0;
/* 164 */     int idCount = 0;
/*     */     
/* 166 */     for (Map.Entry<Integer, Integer> entry : colorCandidates.entrySet()) {
/*     */       
/* 168 */       int count = ((Integer)entry.getValue()).intValue();
/* 169 */       if (idCount < count) {
/*     */         
/* 171 */         id = ((Integer)entry.getKey()).intValue();
/* 172 */         idCount = count;
/*     */       } 
/*     */     } 
/*     */     
/* 176 */     if (id == 0)
/*     */     {
/* 178 */       return 0;
/*     */     }
/*     */ 
/*     */     
/* 182 */     int[] pickedStack = colorPickingObjects.get(id - 1);
/* 183 */     selectBuffer.clear();
/*     */     
/* 185 */     selectBuffer.put(pickedStack.length);
/* 186 */     selectBuffer.put(0);
/* 187 */     selectBuffer.put(0);
/* 188 */     selectBuffer.put(pickedStack);
/*     */     
/* 190 */     selectBuffer.rewind();
/*     */     
/* 192 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void colorPushName(int name) {
/* 198 */     if (currentIndex == 0)
/*     */     {
/* 200 */       switch (name) {
/*     */ 
/*     */         
/*     */         case 0:
/* 204 */           expectedNameParts = 6;
/*     */           break;
/*     */         
/*     */         case 1:
/* 208 */           expectedNameParts = 4;
/*     */           break;
/*     */         
/*     */         case 2:
/* 212 */           expectedNameParts = 4;
/*     */           break;
/*     */         
/*     */         case 3:
/* 216 */           expectedNameParts = 2;
/*     */           break;
/*     */         
/*     */         case 4:
/* 220 */           expectedNameParts = 1;
/*     */           break;
/*     */         
/*     */         case 5:
/* 224 */           expectedNameParts = 2;
/*     */           break;
/*     */         default:
/* 227 */           Thread.dumpStack();
/* 228 */           throw GameCrashedException.forFailure("Invalid pick type " + name);
/*     */       } 
/*     */     
/*     */     }
/* 232 */     colorNameStack[currentIndex] = name;
/* 233 */     currentIndex = (byte)(currentIndex + 1);
/*     */     
/* 235 */     if (currentIndex == expectedNameParts) {
/*     */       
/* 237 */       int[] storedCopy = new int[currentIndex];
/* 238 */       System.arraycopy(colorNameStack, 0, storedCopy, 0, currentIndex);
/* 239 */       colorPickingObjects.add(storedCopy);
/*     */       
/* 241 */       int count = colorPickingObjects.size() * 1;
/*     */       
/* 243 */       int r = count & 0xFF;
/* 244 */       int g = count >> 8 & 0xFF;
/* 245 */       int b = count >> 16 & 0xFF;
/*     */       
/* 247 */       colorCurrent.set(r / 255.0F, g / 255.0F, b / 255.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void colorPopName() {
/* 253 */     currentIndex = (byte)(currentIndex - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color colorCurrent() {
/* 259 */     return colorCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\ColorPicker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */