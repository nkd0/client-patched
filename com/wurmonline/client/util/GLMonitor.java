/*     */ package com.wurmonline.client.util;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public final class GLMonitor
/*     */ {
/*  33 */   private static final boolean checkEnable = Options.USE_DEV_DEBUG;
/*     */   
/*     */   private static final boolean trackDetails = true;
/*     */   private static final int filter = -1;
/*  37 */   private static final Set<Integer> activeCaps = new HashSet<>();
/*  38 */   private static final Set<Integer> usedCaps = new HashSet<>();
/*  39 */   private static final Set<Integer> cachedCaps = new HashSet<>();
/*  40 */   private static final Set<Integer> changedCaps = new HashSet<>();
/*     */ 
/*     */   
/*  43 */   private static final Set<Integer> globalCaps = new HashSet<>();
/*     */   
/*     */   static {
/*  46 */     globalCaps.add(Integer.valueOf(2832));
/*  47 */     globalCaps.add(Integer.valueOf(2848));
/*  48 */     globalCaps.add(Integer.valueOf(2881));
/*  49 */     globalCaps.add(Integer.valueOf(2884));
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
/*     */   public static void glMonitorEnable(int cap) {
/*  61 */     if (checkEnable) {
/*     */       
/*  63 */       Integer c = Integer.valueOf(cap);
/*  64 */       if (!usedCaps.contains(c)) {
/*     */         
/*  66 */         usedCaps.add(c);
/*  67 */         System.out.println("Notice: Capability " + s(cap) + " enabled for the first time.");
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  73 */       if (-1 == cap);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       if (!activeCaps.contains(c))
/*     */       {
/*  80 */         activeCaps.add(c);
/*     */       }
/*  82 */       changedCaps.add(c);
/*     */     } 
/*     */     
/*  85 */     GL11.glEnable(cap);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMonitorDisable(int cap) {
/*  90 */     if (checkEnable) {
/*     */       
/*  92 */       Integer c = Integer.valueOf(cap);
/*  93 */       if (!usedCaps.contains(c)) {
/*     */         
/*  95 */         System.out.println("Error: Capability " + s(cap) + " has never been enabled.");
/*  96 */         Thread.dumpStack();
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 101 */       if (-1 == cap);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       if (activeCaps.contains(c))
/*     */       {
/* 109 */         activeCaps.remove(c);
/*     */       }
/* 111 */       changedCaps.add(c);
/*     */     } 
/*     */     
/* 114 */     GL11.glDisable(cap);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDumpEnabled() {
/* 119 */     System.out.print("The following caps are active (" + activeCaps.size() + "):");
/* 120 */     for (Integer c : activeCaps)
/*     */     {
/* 122 */       System.out.print(" " + s(c));
/*     */     }
/* 124 */     System.out.println();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void captureLocal(String name) {
/* 129 */     changedCaps.clear();
/* 130 */     cachedCaps.clear();
/* 131 */     cachedCaps.addAll(activeCaps);
/* 132 */     System.out.println("Local capture started: " + name);
/* 133 */     glDumpEnabled();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void releaseLocal() {
/* 138 */     System.out.print("Touched caps:");
/* 139 */     for (Integer c : changedCaps)
/*     */     {
/* 141 */       System.out.print(" " + s(c));
/*     */     }
/* 143 */     System.out.println();
/*     */     
/* 145 */     boolean changed = false;
/*     */     
/* 147 */     System.out.print("Added caps:");
/* 148 */     for (Integer c : activeCaps) {
/*     */       
/* 150 */       if (!cachedCaps.contains(c)) {
/*     */         
/* 152 */         System.out.print(" " + s(c));
/* 153 */         changed = true;
/*     */       } 
/*     */     } 
/* 156 */     System.out.println();
/*     */     
/* 158 */     System.out.print("Removed caps:");
/* 159 */     for (Integer c : cachedCaps) {
/*     */       
/* 161 */       if (!activeCaps.contains(c)) {
/*     */         
/* 163 */         System.out.print(" " + s(c));
/* 164 */         changed = true;
/*     */       } 
/*     */     } 
/* 167 */     System.out.println();
/*     */     
/* 169 */     if (changed)
/*     */     {
/* 171 */       throw GameCrashedException.forFailure("Global capabilities changed!");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static final String s(int cap) {
/* 177 */     return s(Integer.valueOf(cap));
/*     */   }
/*     */ 
/*     */   
/*     */   private static final String s(Integer c) {
/* 182 */     return String.format(globalCaps.contains(c) ? "[%#04x]" : "%#04x", new Object[] { c });
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void glDumpColor() {
/* 187 */     FloatBuffer buf = BufferUtil.newFloatBuffer(4);
/* 188 */     GL11.glGetFloat(2816, buf);
/* 189 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void glDumpLight(int offset) {
/* 194 */     int light = 16384 + offset;
/*     */     
/* 196 */     FloatBuffer buf = BufferUtil.newFloatBuffer(20);
/* 197 */     GL11.glGetLight(light, 4608, buf);
/* 198 */     buf.position(4);
/* 199 */     GL11.glGetLight(light, 4609, buf);
/* 200 */     buf.position(8);
/* 201 */     GL11.glGetLight(light, 4610, buf);
/* 202 */     buf.rewind();
/*     */     
/* 204 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " ambient");
/* 205 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " diffuse");
/* 206 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " specular");
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void glDumpMaterial() {
/* 211 */     FloatBuffer buf = BufferUtil.newFloatBuffer(24);
/* 212 */     GL11.glGetMaterial(1028, 4608, buf);
/* 213 */     buf.position(4);
/* 214 */     GL11.glGetMaterial(1028, 4609, buf);
/* 215 */     buf.position(8);
/* 216 */     GL11.glGetMaterial(1028, 4610, buf);
/* 217 */     buf.position(12);
/* 218 */     GL11.glGetMaterial(1028, 5632, buf);
/* 219 */     buf.position(16);
/* 220 */     GL11.glGetMaterial(1028, 5633, buf);
/* 221 */     buf.rewind();
/*     */ 
/*     */     
/* 224 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " ambient");
/* 225 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " diffuse");
/* 226 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " specular");
/* 227 */     System.out.println(buf.get() + ", " + buf.get() + ", " + buf.get() + ", " + buf.get() + " emission");
/* 228 */     System.out.println(buf.get() + " shininess");
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void glDumpMatrix() {
/* 233 */     FloatBuffer buf = BufferUtil.newFloatBuffer(16);
/* 234 */     float[] arr = new float[16];
/*     */     
/* 236 */     System.out.println();
/* 237 */     GL11.glGetFloat(2982, buf);
/* 238 */     buf.get(arr);
/* 239 */     System.out.println(Arrays.toString(arr));
/*     */     
/* 241 */     buf.clear();
/* 242 */     GL11.glGetFloat(2983, buf);
/* 243 */     buf.get(arr);
/* 244 */     System.out.println(Arrays.toString(arr));
/*     */     
/* 246 */     buf.clear();
/* 247 */     GL11.glGetFloat(2984, buf);
/* 248 */     buf.get(arr);
/* 249 */     System.out.println(Arrays.toString(arr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void glBruteForceDumpEnabled() {
/* 259 */     if (GL11.glIsEnabled(3008)) System.out.println("Enabled: GL_ALPHA_TEST"); 
/* 260 */     if (GL11.glIsEnabled(3456)) System.out.println("Enabled: GL_AUTO_NORMAL"); 
/* 261 */     if (GL11.glIsEnabled(3042)) System.out.println("Enabled: GL_BLEND");
/*     */     
/* 263 */     if (GL11.glIsEnabled(12288)) System.out.println("Enabled: GL_CLIP_PLANE0"); 
/* 264 */     if (GL11.glIsEnabled(12289)) System.out.println("Enabled: GL_CLIP_PLANE1"); 
/* 265 */     if (GL11.glIsEnabled(12290)) System.out.println("Enabled: GL_CLIP_PLANE2"); 
/* 266 */     if (GL11.glIsEnabled(12291)) System.out.println("Enabled: GL_CLIP_PLANE3");
/*     */     
/* 268 */     if (GL11.glIsEnabled(32886)) System.out.println("Enabled: GL_COLOR_ARRAY"); 
/* 269 */     if (GL11.glIsEnabled(3058)) System.out.println("Enabled: GL_COLOR_LOGIC_OP"); 
/* 270 */     if (GL11.glIsEnabled(2903)) System.out.println("Enabled: GL_COLOR_MATERIAL"); 
/* 271 */     if (GL11.glIsEnabled(2884)) System.out.println("Enabled: GL_CULL_FACE"); 
/* 272 */     if (GL11.glIsEnabled(2929)) System.out.println("Enabled: GL_DEPTH_TEST"); 
/* 273 */     if (GL11.glIsEnabled(3024)) System.out.println("Enabled: GL_DITHER"); 
/* 274 */     if (GL11.glIsEnabled(32889)) System.out.println("Enabled: GL_EDGE_FLAG_ARRAY"); 
/* 275 */     if (GL11.glIsEnabled(2912)) System.out.println("Enabled: GL_FOG"); 
/* 276 */     if (GL11.glIsEnabled(32887)) System.out.println("Enabled: GL_INDEX_ARRAY"); 
/* 277 */     if (GL11.glIsEnabled(3057)) System.out.println("Enabled: GL_INDEX_LOGIC_OP");
/*     */     
/* 279 */     if (GL11.glIsEnabled(16384)) System.out.println("Enabled: GL_LIGHT0"); 
/* 280 */     if (GL11.glIsEnabled(16385)) System.out.println("Enabled: GL_LIGHT1"); 
/* 281 */     if (GL11.glIsEnabled(16386)) System.out.println("Enabled: GL_LIGHT2"); 
/* 282 */     if (GL11.glIsEnabled(16387)) System.out.println("Enabled: GL_LIGHT3"); 
/* 283 */     if (GL11.glIsEnabled(16388)) System.out.println("Enabled: GL_LIGHT4"); 
/* 284 */     if (GL11.glIsEnabled(16389)) System.out.println("Enabled: GL_LIGHT5"); 
/* 285 */     if (GL11.glIsEnabled(16390)) System.out.println("Enabled: GL_LIGHT6"); 
/* 286 */     if (GL11.glIsEnabled(16391)) System.out.println("Enabled: GL_LIGHT7");
/*     */     
/* 288 */     if (GL11.glIsEnabled(2896)) System.out.println("Enabled: GL_LIGHTING"); 
/* 289 */     if (GL11.glIsEnabled(2848)) System.out.println("Enabled: GL_LINE_SMOOTH"); 
/* 290 */     if (GL11.glIsEnabled(2852)) System.out.println("Enabled: GL_LINE_STIPPLE"); 
/* 291 */     if (GL11.glIsEnabled(3472)) System.out.println("Enabled: GL_MAP1_COLOR_4"); 
/* 292 */     if (GL11.glIsEnabled(3508)) System.out.println("Enabled: GL_MAP2_TEXTURE_COORD_2"); 
/* 293 */     if (GL11.glIsEnabled(3509)) System.out.println("Enabled: GL_MAP2_TEXTURE_COORD_3"); 
/* 294 */     if (GL11.glIsEnabled(3510)) System.out.println("Enabled: GL_MAP2_TEXTURE_COORD_4"); 
/* 295 */     if (GL11.glIsEnabled(3511)) System.out.println("Enabled: GL_MAP2_VERTEX_3"); 
/* 296 */     if (GL11.glIsEnabled(3512)) System.out.println("Enabled: GL_MAP2_VERTEX_4"); 
/* 297 */     if (GL11.glIsEnabled(32885)) System.out.println("Enabled: GL_NORMAL_ARRAY"); 
/* 298 */     if (GL11.glIsEnabled(2977)) System.out.println("Enabled: GL_NORMALIZE"); 
/* 299 */     if (GL11.glIsEnabled(2832)) System.out.println("Enabled: GL_POINT_SMOOTH"); 
/* 300 */     if (GL11.glIsEnabled(2881)) System.out.println("Enabled: GL_POLYGON_SMOOTH"); 
/* 301 */     if (GL11.glIsEnabled(32823)) System.out.println("Enabled: GL_POLYGON_OFFSET_FILL"); 
/* 302 */     if (GL11.glIsEnabled(10754)) System.out.println("Enabled: GL_POLYGON_OFFSET_LINE"); 
/* 303 */     if (GL11.glIsEnabled(10753)) System.out.println("Enabled: GL_POLYGON_OFFSET_POINT"); 
/* 304 */     if (GL11.glIsEnabled(2882)) System.out.println("Enabled: GL_POLYGON_STIPPLE"); 
/* 305 */     if (GL11.glIsEnabled(3089)) System.out.println("Enabled: GL_SCISSOR_TEST"); 
/* 306 */     if (GL11.glIsEnabled(2960)) System.out.println("Enabled: GL_STENCIL_TEST"); 
/* 307 */     if (GL11.glIsEnabled(3552)) System.out.println("Enabled: GL_TEXTURE_1D"); 
/* 308 */     if (GL11.glIsEnabled(3553)) System.out.println("Enabled: GL_TEXTURE_2D"); 
/* 309 */     if (GL11.glIsEnabled(32888)) System.out.println("Enabled: GL_TEXTURE_COORD_ARRAY"); 
/* 310 */     if (GL11.glIsEnabled(3171)) System.out.println("Enabled: GL_TEXTURE_GEN_Q"); 
/* 311 */     if (GL11.glIsEnabled(3170)) System.out.println("Enabled: GL_TEXTURE_GEN_R"); 
/* 312 */     if (GL11.glIsEnabled(3168)) System.out.println("Enabled: GL_TEXTURE_GEN_S"); 
/* 313 */     if (GL11.glIsEnabled(3169)) System.out.println("Enabled: GL_TEXTURE_GEN_T"); 
/* 314 */     if (GL11.glIsEnabled(32884)) System.out.println("Enabled: GL_VERTEX_ARRAY"); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\GLMonitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */