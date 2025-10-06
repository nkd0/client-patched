/*     */ package com.wurmonline.client.debug;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.PrintStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.PriorityQueue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Debugs
/*     */ {
/*  24 */   public static final TimeDebug CLIENT_TICK = new TimeDebug("Client tick");
/*     */   
/*  26 */   public static final TimeDebug FRAME_TIME = new TimeDebug("Frame Time");
/*     */   
/*  28 */   public static final TimeDebug HANDLE_EVENTS = new TimeDebug("Handle Events");
/*     */   
/*  30 */   public static final TimeDebug HANDLE_SOUND = new TimeDebug("Handle sound");
/*     */   
/*  32 */   public static final TimeDebug PICK_WORLD = new TimeDebug("World Picking");
/*  33 */   public static final TimeDebug PICK_WORLD_QUEUE = new TimeDebug("Queue");
/*  34 */   public static final TimeDebug PICK_WORLD_SYNC = new TimeDebug("Sync");
/*  35 */   public static final TimeDebug PICK_WORLD_MERGEANDSORT = new TimeDebug("Merge And Sort");
/*  36 */   public static final TimeDebug PICK_WORLD_FLUSH = new TimeDebug("Flush");
/*  37 */   public static final TimeDebug PICK_WORLD_ANALYZE = new TimeDebug("Analyze");
/*     */   
/*  39 */   public static final TimeDebug RENDER_PREPARE = new TimeDebug("Render Prepare");
/*     */   
/*  41 */   public static final TimeDebug RENDER_WORLD = new TimeDebug("Render World");
/*  42 */   public static final TimeDebug RENDER_WORLD_PREPARE = new TimeDebug("Prepare");
/*  43 */   public static final TimeDebug RENDER_WORLD_SKY = new TimeDebug("Sky");
/*  44 */   public static final TimeDebug RENDER_WORLD_TERRAIN_TEXTURE = new TimeDebug("Terrain Textures");
/*  45 */   public static final TimeDebug RENDER_WORLD_TERRAIN_TEXTURE_QUEUE = new TimeDebug("Queue");
/*  46 */   public static final TimeDebug RENDER_WORLD_TERRAIN_TEXTURE_FLUSH = new TimeDebug("Flush");
/*  47 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE = new TimeDebug("Reflection Texture");
/*  48 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_SKY = new TimeDebug("Sky");
/*  49 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_TERRAIN = new TimeDebug("Terrain");
/*  50 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_VEGETATION = new TimeDebug("Vegetation");
/*  51 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_OBJECTS = new TimeDebug("Objects");
/*  52 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_STRUCTURES = new TimeDebug("Structures");
/*  53 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_CAVES = new TimeDebug("Caves");
/*  54 */   public static final TimeDebug RENDER_WORLD_REFLECTION_TEXTURE_FLUSH = new TimeDebug("Flush");
/*  55 */   public static final TimeDebug RENDER_WORLD_CAVE = new TimeDebug("Caves");
/*  56 */   public static final TimeDebug RENDER_WORLD_CAVE_OBJECTS = new TimeDebug("Cave Objects");
/*  57 */   public static final TimeDebug RENDER_WORLD_CAVE_OBJECTS_TRANSPARENT = new TimeDebug("Cave Objects Transparent");
/*  58 */   public static final TimeDebug RENDER_WORLD_OBJECTS = new TimeDebug("Objects");
/*  59 */   public static final TimeDebug RENDER_WORLD_OBJECTS_TRANSPARENT = new TimeDebug("Objects Transparent");
/*  60 */   public static final TimeDebug RENDER_WORLD_STRUCTURES = new TimeDebug("Structures");
/*  61 */   public static final TimeDebug RENDER_WORLD_VEGETATION = new TimeDebug("Vegetation");
/*  62 */   public static final TimeDebug RENDER_WORLD_DECORATION = new TimeDebug("Decoration");
/*  63 */   public static final TimeDebug RENDER_WORLD_GRASS = new TimeDebug("Grass");
/*  64 */   public static final TimeDebug RENDER_WORLD_PARTICLES = new TimeDebug("Particles");
/*  65 */   public static final TimeDebug RENDER_WORLD_EFFECTS = new TimeDebug("Effects");
/*  66 */   public static final TimeDebug RENDER_WORLD_TERRAIN = new TimeDebug("Terrain");
/*  67 */   public static final TimeDebug RENDER_WORLD_WATER = new TimeDebug("Water");
/*  68 */   public static final TimeDebug RENDER_WORLD_LIGHTING = new TimeDebug("Deferred lighting");
/*  69 */   public static final TimeDebug RENDER_WORLD_WAIT = new TimeDebug("Wait");
/*  70 */   public static final TimeDebug RENDER_WORLD_MERGEANDSORT = new TimeDebug("Merge And Sort");
/*  71 */   public static final TimeDebug RENDER_WORLD_INSTANCING = new TimeDebug("Instancing");
/*  72 */   public static final TimeDebug RENDER_WORLD_FLUSH = new TimeDebug("Flush");
/*  73 */   public static final TimeDebug RENDER_WORLD_CLEANUP = new TimeDebug("Cleanup");
/*     */   
/*  75 */   public static final TimeDebug RENDER_HUD = new TimeDebug("Render HUD");
/*  76 */   public static final TimeDebug RENDER_HUD_QUEUE = new TimeDebug("Queue");
/*  77 */   public static final TimeDebug RENDER_HUD_WAIT = new TimeDebug("Wait");
/*  78 */   public static final TimeDebug RENDER_HUD_FLUSH = new TimeDebug("Flush");
/*     */   
/*  80 */   public static final TimeDebug RENDER_TIME = new TimeDebug("Render Time");
/*     */   
/*  82 */   public static final TimeDebug RENDERER_TICK = new TimeDebug("Renderer Tick");
/*  83 */   public static final TimeDebug RENDERER_TICK_GRASS = new TimeDebug("Tick Grass");
/*  84 */   public static final TimeDebug RENDERER_TICK_DECORATOR = new TimeDebug("Tick Decorator");
/*     */   
/*  86 */   public static final TimeDebug SERVER_UPDATE_TIME = new TimeDebug("Server Update");
/*     */   
/*  88 */   public static final TimeDebug LOADER_SYNC = new TimeDebug("Loader Threads Sync");
/*     */   
/*  90 */   public static final TimeDebug DISPLAY_UPDATE = new TimeDebug("Display Update");
/*     */   
/*  92 */   public static final TimeDebug SLEEP_TIME = new TimeDebug("Sleep");
/*     */   
/*  94 */   public static final TimeDebug WORLD_TICK = new TimeDebug("World Tick");
/*     */   
/*  96 */   public static final TimeDebug WORLD_TICK_GRASS = new TimeDebug("Grass tick");
/*     */   
/*  98 */   public static final TimeDebug WORLD_TICK_HUD = new TimeDebug("HUD tick");
/*     */   
/* 100 */   public static final TimeDebug WORLD_TICK_PLAYER = new TimeDebug("Player tick");
/*     */   
/* 102 */   public static final TimeDebug WORLD_TICK_CELL = new TimeDebug("Cells tick");
/*     */   
/* 104 */   public static final TimeDebug COUNTER_GROUP = new TimeDebug("Counters");
/*     */   
/* 106 */   public static final CounterDebug TICKS_PROCESSED = new CounterDebug("Ticks counted");
/*     */   
/* 108 */   public static final CounterDebug ANIMATION_COUNT = new CounterDebug("Animated Models");
/* 109 */   public static final CounterDebug PRIMITIVE_COUNT = new CounterDebug("Rendered Primitives");
/* 110 */   public static final CounterDebug PRIMITIVE_COUNT_PLAYER = new CounterDebug(Queue.queueOrderName[5]);
/* 111 */   public static final CounterDebug PRIMITIVE_COUNT_TERRAIN = new CounterDebug(Queue.queueOrderName[10]);
/* 112 */   public static final CounterDebug PRIMITIVE_COUNT_CAVE = new CounterDebug(Queue.queueOrderName[15]);
/* 113 */   public static final CounterDebug PRIMITIVE_COUNT_SKY = new CounterDebug(Queue.queueOrderName[20]);
/* 114 */   public static final CounterDebug PRIMITIVE_COUNT_CAVE_OBJECTS = new CounterDebug(Queue.queueOrderName[25]);
/* 115 */   public static final CounterDebug PRIMITIVE_COUNT_STRUCTURES = new CounterDebug(Queue.queueOrderName[30]);
/* 116 */   public static final CounterDebug PRIMITIVE_COUNT_OBJECTS = new CounterDebug(Queue.queueOrderName[31]);
/* 117 */   public static final CounterDebug PRIMITIVE_COUNT_VEGETATION = new CounterDebug(Queue.queueOrderName[32]);
/* 118 */   public static final CounterDebug PRIMITIVE_COUNT_DECORATION = new CounterDebug(Queue.queueOrderName[33]);
/* 119 */   public static final CounterDebug PRIMITIVE_COUNT_GRASS = new CounterDebug(Queue.queueOrderName[35]);
/* 120 */   public static final CounterDebug PRIMITIVE_COUNT_WATER = new CounterDebug(Queue.queueOrderName[40]);
/* 121 */   public static final CounterDebug PRIMITIVE_COUNT_CAVE_TRANSPARENT = new CounterDebug(Queue.queueOrderName[44]);
/* 122 */   public static final CounterDebug PRIMITIVE_COUNT_TRANSPARENT = new CounterDebug(Queue.queueOrderName[45]);
/* 123 */   public static final CounterDebug PRIMITIVE_COUNT_WEATHER = new CounterDebug(Queue.queueOrderName[55]);
/* 124 */   public static final CounterDebug PRIMITIVE_COUNT_EFFECT = new CounterDebug(Queue.queueOrderName[60]);
/* 125 */   public static final CounterDebug PRIMITIVE_COUNT_PARTICLES = new CounterDebug(Queue.queueOrderName[65]);
/* 126 */   public static final CounterDebug PRIMITIVE_COUNT_PICK = new CounterDebug(Queue.queueOrderName[70]);
/* 127 */   public static final CounterDebug PRIMITIVE_COUNT_POSTPROCESS = new CounterDebug(Queue.queueOrderName[75]);
/* 128 */   public static final CounterDebug PRIMITIVE_COUNT_HUD = new CounterDebug(Queue.queueOrderName[80]);
/* 129 */   public static final CounterDebug TRIANGLE_COUNT = new CounterDebug("Rendered Triangles");
/* 130 */   public static final CounterDebug TRIANGLE_COUNT_PLAYER = new CounterDebug(Queue.queueOrderName[5]);
/* 131 */   public static final CounterDebug TRIANGLE_COUNT_TERRAIN = new CounterDebug(Queue.queueOrderName[10]);
/* 132 */   public static final CounterDebug TRIANGLE_COUNT_CAVE = new CounterDebug(Queue.queueOrderName[15]);
/* 133 */   public static final CounterDebug TRIANGLE_COUNT_SKY = new CounterDebug(Queue.queueOrderName[20]);
/* 134 */   public static final CounterDebug TRIANGLE_COUNT_CAVE_OBJECTS = new CounterDebug(Queue.queueOrderName[25]);
/* 135 */   public static final CounterDebug TRIANGLE_COUNT_STRUCTURES = new CounterDebug(Queue.queueOrderName[30]);
/* 136 */   public static final CounterDebug TRIANGLE_COUNT_OBJECTS = new CounterDebug(Queue.queueOrderName[31]);
/* 137 */   public static final CounterDebug TRIANGLE_COUNT_VEGETATION = new CounterDebug(Queue.queueOrderName[32]);
/* 138 */   public static final CounterDebug TRIANGLE_COUNT_DECORATION = new CounterDebug(Queue.queueOrderName[33]);
/* 139 */   public static final CounterDebug TRIANGLE_COUNT_GRASS = new CounterDebug(Queue.queueOrderName[35]);
/* 140 */   public static final CounterDebug TRIANGLE_COUNT_WATER = new CounterDebug(Queue.queueOrderName[40]);
/* 141 */   public static final CounterDebug TRIANGLE_COUNT_CAVE_TRANSPARENT = new CounterDebug(Queue.queueOrderName[44]);
/* 142 */   public static final CounterDebug TRIANGLE_COUNT_TRANSPARENT = new CounterDebug(Queue.queueOrderName[45]);
/* 143 */   public static final CounterDebug TRIANGLE_COUNT_WEATHER = new CounterDebug(Queue.queueOrderName[55]);
/* 144 */   public static final CounterDebug TRIANGLE_COUNT_EFFECT = new CounterDebug(Queue.queueOrderName[60]);
/* 145 */   public static final CounterDebug TRIANGLE_COUNT_PARTICLES = new CounterDebug(Queue.queueOrderName[65]);
/* 146 */   public static final CounterDebug TRIANGLE_COUNT_PICK = new CounterDebug(Queue.queueOrderName[70]);
/* 147 */   public static final CounterDebug TRIANGLE_COUNT_POSTPROCESS = new CounterDebug(Queue.queueOrderName[75]);
/* 148 */   public static final CounterDebug TRIANGLE_COUNT_HUD = new CounterDebug(Queue.queueOrderName[80]);
/*     */   
/* 150 */   public static final MegaDebug MEMORY_GROUP = new MegaDebug("Memory");
/*     */   
/* 152 */   public static final MegaDebug MEMORY_ALLOCATED = new MegaDebug("Allocated memory");
/*     */   
/* 154 */   public static final MegaDebug MEMORY_FREE = new MegaDebug("Unused memory");
/*     */   
/* 156 */   public static final MegaDebug MEMORY_MAXIMUM = new MegaDebug("Memory limit");
/*     */   
/* 158 */   public static final MegaDebug MEMORY_BUFFER_CURRENT = new MegaDebug("Buffer memory allocated");
/*     */   
/* 160 */   public static final MegaDebug MEMORY_BUFFER_PEAK = new MegaDebug("Buffer memory peak");
/*     */   
/* 162 */   public static final MegaDebug MEMORY_BUFFER_RUNNING = new MegaDebug("Buffer memory running");
/*     */   
/* 164 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT = new MegaDebug("Vertex GPU mem allocated");
/*     */   
/* 166 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_CORE = new MegaDebug("Core");
/* 167 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_DEBUG = new MegaDebug("Debug");
/* 168 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_TERRAIN = new MegaDebug("Terrain");
/* 169 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_CAVE = new MegaDebug("Cave");
/* 170 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_SKY = new MegaDebug("Sky");
/* 171 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_WATER = new MegaDebug("Water");
/* 172 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_VEGETATION = new MegaDebug("Vegetation");
/* 173 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_DECORATION = new MegaDebug("Decoration");
/* 174 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_MODEL = new MegaDebug("Model");
/* 175 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_STRUCTURE = new MegaDebug("Structure");
/* 176 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_EFFECT = new MegaDebug("Effect");
/* 177 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_GUI = new MegaDebug("GUI");
/* 178 */   public static final MegaDebug MEMORY_VBO_GPU_CURRENT_PICK = new MegaDebug("Pick");
/*     */   
/* 180 */   public static final MegaDebug MEMORY_VBO_GPU_PEAK = new MegaDebug("Vertex GPU mem peak");
/*     */   
/* 182 */   public static final MegaDebug MEMORY_VBO_SYS_CURRENT = new MegaDebug("Vertex sys mem allocated");
/*     */   
/* 184 */   public static final MegaDebug MEMORY_VBO_SYS_PEAK = new MegaDebug("Vertex sys mem peak");
/*     */   
/* 186 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED = new MegaDebug("Vertex sys updated");
/* 187 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_CORE = new MegaDebug("Core");
/* 188 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_DEBUG = new MegaDebug("Debug");
/* 189 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_TERRAIN = new MegaDebug("Terrain");
/* 190 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_CAVE = new MegaDebug("Cave");
/* 191 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_SKY = new MegaDebug("Sky");
/* 192 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_WATER = new MegaDebug("Water");
/* 193 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_VEGETATION = new MegaDebug("Vegetation");
/* 194 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_DECORATION = new MegaDebug("Decoration");
/* 195 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_MODEL = new MegaDebug("Model");
/* 196 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_STRUCTURE = new MegaDebug("Structure");
/* 197 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_EFFECT = new MegaDebug("Effect");
/* 198 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_GUI = new MegaDebug("GUI");
/* 199 */   public static final MegaDebug MEMORY_VBO_SYS_MODIFIED_PICK = new MegaDebug("Pick");
/*     */   
/* 201 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED = new MegaDebug("Vertex GPU updated");
/* 202 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_CORE = new MegaDebug("Core");
/* 203 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_DEBUG = new MegaDebug("Debug");
/* 204 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_TERRAIN = new MegaDebug("Terrain");
/* 205 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_CAVE = new MegaDebug("Cave");
/* 206 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_SKY = new MegaDebug("Sky");
/* 207 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_WATER = new MegaDebug("Water");
/* 208 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_VEGETATION = new MegaDebug("Vegetation");
/* 209 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_DECORATION = new MegaDebug("Decoration");
/* 210 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_MODEL = new MegaDebug("Model");
/* 211 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_STRUCTURE = new MegaDebug("Structure");
/* 212 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_EFFECT = new MegaDebug("Effect");
/* 213 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_GUI = new MegaDebug("GUI");
/* 214 */   public static final MegaDebug MEMORY_VBO_GPU_MODIFIED_PICK = new MegaDebug("Pick");
/*     */   
/* 216 */   public static final MegaDebug MEMORY_IBO_GPU_CURRENT = new MegaDebug("Index GPU mem allocated");
/*     */   
/* 218 */   public static final MegaDebug MEMORY_IBO_GPU_PEAK = new MegaDebug("Index GPU mem peak");
/*     */   
/* 220 */   public static final MegaDebug MEMORY_IBO_SYS_CURRENT = new MegaDebug("Index sys mem allocated");
/*     */   
/* 222 */   public static final MegaDebug MEMORY_IBO_SYS_PEAK = new MegaDebug("Index sys mem peak");
/*     */   
/* 224 */   public static final MegaDebug MEMORY_USED = new MegaDebug("Used memory");
/*     */   
/* 226 */   public static final TimeDebug ANIMATION_TIME = new TimeDebug("Animations");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 231 */   private static final List<DInfo> DEBUGS = new ArrayList<>();
/*     */ 
/*     */   
/* 234 */   private static int debugCount = AbstractDebug.getCount();
/*     */ 
/*     */   
/* 237 */   private static final AbstractDebug[] allDebugs = AbstractDebug.getDebugs().<AbstractDebug>toArray(new AbstractDebug[0]);
/*     */ 
/*     */   
/*     */   static {
/* 241 */     DEBUGS.add(FRAME_TIME);
/*     */     
/* 243 */     FRAME_TIME.addChild(SERVER_UPDATE_TIME);
/* 244 */     FRAME_TIME.addChild(HANDLE_EVENTS);
/*     */     
/* 246 */     FRAME_TIME.addChild(CLIENT_TICK);
/* 247 */     FRAME_TIME.addChild(RENDERER_TICK);
/*     */     
/* 249 */     RENDERER_TICK.addChild(RENDERER_TICK_GRASS);
/* 250 */     RENDERER_TICK.addChild(RENDERER_TICK_DECORATOR);
/*     */     
/* 252 */     FRAME_TIME.addChild(WORLD_TICK);
/*     */     
/* 254 */     WORLD_TICK.addChild(WORLD_TICK_CELL);
/* 255 */     WORLD_TICK.addChild(WORLD_TICK_PLAYER);
/* 256 */     WORLD_TICK.addChild(WORLD_TICK_HUD);
/* 257 */     WORLD_TICK.addChild(WORLD_TICK_GRASS);
/*     */ 
/*     */     
/* 260 */     FRAME_TIME.addChild(ANIMATION_TIME);
/* 261 */     FRAME_TIME.addChild(HANDLE_SOUND);
/*     */     
/* 263 */     FRAME_TIME.addChild(RENDER_TIME);
/*     */     
/* 265 */     RENDER_TIME.addChild(RENDER_PREPARE);
/*     */     
/* 267 */     RENDER_PREPARE.addChild(RENDER_WORLD_PREPARE);
/*     */     
/* 269 */     RENDER_TIME.addChild(PICK_WORLD);
/*     */     
/* 271 */     PICK_WORLD.addChild(PICK_WORLD_ANALYZE);
/* 272 */     PICK_WORLD.addChild(PICK_WORLD_QUEUE);
/* 273 */     PICK_WORLD.addChild(PICK_WORLD_SYNC);
/* 274 */     PICK_WORLD.addChild(PICK_WORLD_MERGEANDSORT);
/* 275 */     PICK_WORLD.addChild(PICK_WORLD_FLUSH);
/*     */     
/* 277 */     RENDER_TIME.addChild(RENDER_WORLD);
/*     */     
/* 279 */     RENDER_WORLD.addChild(RENDER_WORLD_SKY);
/* 280 */     RENDER_WORLD.addChild(RENDER_WORLD_CAVE);
/* 281 */     RENDER_WORLD.addChild(RENDER_WORLD_CAVE_OBJECTS);
/* 282 */     RENDER_WORLD.addChild(RENDER_WORLD_CAVE_OBJECTS_TRANSPARENT);
/* 283 */     RENDER_WORLD.addChild(RENDER_WORLD_TERRAIN_TEXTURE);
/*     */     
/* 285 */     RENDER_WORLD_TERRAIN_TEXTURE.addChild(RENDER_WORLD_TERRAIN_TEXTURE_QUEUE);
/* 286 */     RENDER_WORLD_TERRAIN_TEXTURE.addChild(RENDER_WORLD_TERRAIN_TEXTURE_FLUSH);
/*     */     
/* 288 */     RENDER_TIME.addChild(RENDER_WORLD_REFLECTION_TEXTURE);
/*     */     
/* 290 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_SKY);
/* 291 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_TERRAIN);
/* 292 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_VEGETATION);
/* 293 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_OBJECTS);
/* 294 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_STRUCTURES);
/* 295 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_CAVES);
/* 296 */     RENDER_WORLD_REFLECTION_TEXTURE.addChild(RENDER_WORLD_REFLECTION_TEXTURE_FLUSH);
/*     */     
/* 298 */     RENDER_WORLD.addChild(RENDER_WORLD_OBJECTS);
/* 299 */     RENDER_WORLD.addChild(RENDER_WORLD_OBJECTS_TRANSPARENT);
/* 300 */     RENDER_WORLD.addChild(RENDER_WORLD_STRUCTURES);
/* 301 */     RENDER_WORLD.addChild(RENDER_WORLD_VEGETATION);
/* 302 */     RENDER_WORLD.addChild(RENDER_WORLD_DECORATION);
/* 303 */     RENDER_WORLD.addChild(RENDER_WORLD_GRASS);
/* 304 */     RENDER_WORLD.addChild(RENDER_WORLD_PARTICLES);
/* 305 */     RENDER_WORLD.addChild(RENDER_WORLD_EFFECTS);
/* 306 */     RENDER_WORLD.addChild(RENDER_WORLD_TERRAIN);
/* 307 */     RENDER_WORLD.addChild(RENDER_WORLD_WATER);
/* 308 */     RENDER_WORLD.addChild(RENDER_WORLD_LIGHTING);
/* 309 */     RENDER_WORLD.addChild(RENDER_WORLD_WAIT);
/* 310 */     RENDER_WORLD.addChild(RENDER_WORLD_MERGEANDSORT);
/* 311 */     RENDER_WORLD.addChild(RENDER_WORLD_INSTANCING);
/* 312 */     RENDER_WORLD.addChild(RENDER_WORLD_FLUSH);
/* 313 */     RENDER_WORLD.addChild(RENDER_WORLD_CLEANUP);
/*     */     
/* 315 */     RENDER_TIME.addChild(RENDER_HUD);
/*     */     
/* 317 */     RENDER_HUD.addChild(RENDER_HUD_QUEUE);
/* 318 */     RENDER_HUD.addChild(RENDER_HUD_WAIT);
/* 319 */     RENDER_HUD.addChild(RENDER_HUD_FLUSH);
/*     */     
/* 321 */     RENDER_TIME.addChild(DISPLAY_UPDATE);
/*     */ 
/*     */     
/* 324 */     FRAME_TIME.addChild(SLEEP_TIME);
/*     */ 
/*     */     
/* 327 */     DEBUGS.add(COUNTER_GROUP);
/*     */     
/* 329 */     COUNTER_GROUP.addChild(TICKS_PROCESSED);
/* 330 */     COUNTER_GROUP.addChild(ANIMATION_COUNT);
/* 331 */     COUNTER_GROUP.addChild(PRIMITIVE_COUNT);
/*     */     
/* 333 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_PLAYER);
/* 334 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_TERRAIN);
/* 335 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_CAVE);
/* 336 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_SKY);
/* 337 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_CAVE_OBJECTS);
/* 338 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_STRUCTURES);
/* 339 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_OBJECTS);
/* 340 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_VEGETATION);
/* 341 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_DECORATION);
/* 342 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_GRASS);
/* 343 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_WATER);
/* 344 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_CAVE_TRANSPARENT);
/* 345 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_TRANSPARENT);
/* 346 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_WEATHER);
/* 347 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_EFFECT);
/* 348 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_PARTICLES);
/* 349 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_PICK);
/* 350 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_POSTPROCESS);
/* 351 */     PRIMITIVE_COUNT.addChild(PRIMITIVE_COUNT_HUD);
/*     */     
/* 353 */     COUNTER_GROUP.addChild(TRIANGLE_COUNT);
/*     */     
/* 355 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_PLAYER);
/* 356 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_TERRAIN);
/* 357 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_CAVE);
/* 358 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_SKY);
/* 359 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_CAVE_OBJECTS);
/* 360 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_STRUCTURES);
/* 361 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_OBJECTS);
/* 362 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_VEGETATION);
/* 363 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_DECORATION);
/* 364 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_GRASS);
/* 365 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_WATER);
/* 366 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_CAVE_TRANSPARENT);
/* 367 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_TRANSPARENT);
/* 368 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_WEATHER);
/* 369 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_EFFECT);
/* 370 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_PARTICLES);
/* 371 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_PICK);
/* 372 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_POSTPROCESS);
/* 373 */     TRIANGLE_COUNT.addChild(TRIANGLE_COUNT_HUD);
/*     */ 
/*     */ 
/*     */     
/* 377 */     DEBUGS.add(MEMORY_GROUP);
/*     */     
/* 379 */     MEMORY_GROUP.addChild(MEMORY_FREE);
/* 380 */     MEMORY_GROUP.addChild(MEMORY_USED);
/* 381 */     MEMORY_GROUP.addChild(MEMORY_ALLOCATED);
/* 382 */     MEMORY_GROUP.addChild(MEMORY_MAXIMUM);
/*     */ 
/*     */     
/* 385 */     MEMORY_GROUP.addChild(MEMORY_BUFFER_CURRENT);
/* 386 */     MEMORY_GROUP.addChild(MEMORY_BUFFER_PEAK);
/* 387 */     MEMORY_GROUP.addChild(MEMORY_BUFFER_RUNNING);
/*     */     
/* 389 */     if (VertexBuffer.useMemoryStat) {
/*     */       
/* 391 */       MEMORY_GROUP.addChild(MEMORY_VBO_GPU_CURRENT);
/*     */       
/* 393 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_CORE);
/* 394 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_DEBUG);
/* 395 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_TERRAIN);
/* 396 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_CAVE);
/* 397 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_SKY);
/* 398 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_WATER);
/* 399 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_VEGETATION);
/* 400 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_DECORATION);
/* 401 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_MODEL);
/* 402 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_STRUCTURE);
/* 403 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_EFFECT);
/* 404 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_GUI);
/* 405 */       MEMORY_VBO_GPU_CURRENT.addChild(MEMORY_VBO_GPU_CURRENT_PICK);
/*     */ 
/*     */       
/* 408 */       MEMORY_GROUP.addChild(MEMORY_VBO_GPU_PEAK);
/* 409 */       MEMORY_GROUP.addChild(MEMORY_VBO_SYS_CURRENT);
/* 410 */       MEMORY_GROUP.addChild(MEMORY_VBO_SYS_PEAK);
/* 411 */       MEMORY_GROUP.addChild(MEMORY_VBO_SYS_MODIFIED);
/*     */       
/* 413 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_CORE);
/* 414 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_DEBUG);
/* 415 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_TERRAIN);
/* 416 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_CAVE);
/* 417 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_SKY);
/* 418 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_WATER);
/* 419 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_VEGETATION);
/* 420 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_DECORATION);
/* 421 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_MODEL);
/* 422 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_STRUCTURE);
/* 423 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_EFFECT);
/* 424 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_GUI);
/* 425 */       MEMORY_VBO_SYS_MODIFIED.addChild(MEMORY_VBO_SYS_MODIFIED_PICK);
/*     */       
/* 427 */       MEMORY_GROUP.addChild(MEMORY_VBO_GPU_MODIFIED);
/*     */       
/* 429 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_CORE);
/* 430 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_DEBUG);
/* 431 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_TERRAIN);
/* 432 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_CAVE);
/* 433 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_SKY);
/* 434 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_WATER);
/* 435 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_VEGETATION);
/* 436 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_DECORATION);
/* 437 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_MODEL);
/* 438 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_STRUCTURE);
/* 439 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_EFFECT);
/* 440 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_GUI);
/* 441 */       MEMORY_VBO_GPU_MODIFIED.addChild(MEMORY_VBO_GPU_MODIFIED_PICK);
/*     */     } 
/*     */     
/* 444 */     if (IndexBuffer.useMemoryStat) {
/*     */       
/* 446 */       MEMORY_GROUP.addChild(MEMORY_IBO_GPU_CURRENT);
/* 447 */       MEMORY_GROUP.addChild(MEMORY_IBO_GPU_PEAK);
/* 448 */       MEMORY_GROUP.addChild(MEMORY_IBO_SYS_CURRENT);
/* 449 */       MEMORY_GROUP.addChild(MEMORY_IBO_SYS_PEAK);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class AccumulatorToken
/*     */   {
/*     */     final long start;
/*     */ 
/*     */     
/*     */     public AccumulatorToken(long nanoTime) {
/* 460 */       this.start = nanoTime;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class Accumulator
/*     */   {
/*     */     private static int internalAccCount;
/*     */ 
/*     */ 
/*     */     
/* 474 */     final int id = internalAccCount++;
/* 475 */     final Object syncToken = new Object();
/*     */     
/*     */     TimeDebug owner;
/*     */   }
/* 479 */   public static final Accumulator ACC_TICK_WORLD = new Accumulator();
/* 480 */   public static final Accumulator ACC_TICK_RENDERER = new Accumulator();
/* 481 */   public static final Accumulator ACC_TICK_RENDERER_GRASS = new Accumulator();
/* 482 */   public static final Accumulator ACC_TICK_RENDERER_DECORATOR = new Accumulator();
/* 483 */   public static final Accumulator ACC_RENDER_HUD = new Accumulator();
/* 484 */   public static final Accumulator ACC_RENDER_WORLD_TERRAIN_TEXTURE = new Accumulator();
/* 485 */   public static final Accumulator ACC_RENDER_WORLD_TERRAIN_TEXTURE_QUEUE = new Accumulator();
/* 486 */   public static final Accumulator ACC_RENDER_WORLD_TERRAIN_TEXTURE_FLUSH = new Accumulator();
/* 487 */   public static final Accumulator ACC_RENDER_WORLD_REFLECTION_TEXTURE = new Accumulator();
/* 488 */   public static final Accumulator ACC_RENDER_PICK = new Accumulator();
/*     */ 
/*     */   
/* 491 */   private static final long[] cycleSums = new long[debugCount];
/*     */ 
/*     */   
/* 494 */   private static final long[] cycleTimers = new long[debugCount];
/*     */ 
/*     */ 
/*     */   
/*     */   private static int ticksCounted;
/*     */ 
/*     */   
/*     */   private static final int ticksPerUpdate = 8;
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initOptionalDebugs() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public static final List<DInfo> getDebugs() {
/* 510 */     return DEBUGS;
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void dumpDebug(PrintStream ps, List<DInfo> debugs, String indent) {
/* 515 */     PriorityQueue<DInfo> queue = new PriorityQueue<>(debugs);
/*     */     
/* 517 */     while (!queue.isEmpty()) {
/*     */       
/* 519 */       DInfo debug = queue.poll();
/* 520 */       ps.printf("%s%4s  %4s  %4s  %s\n", new Object[] { indent, debug.getCurrent(), debug.getAverage(), debug.getMaximum(), debug
/* 521 */             .getDescription() });
/*     */       
/* 523 */       dumpDebug(ps, debug.getChildren(), indent + "  ");
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void dumpToFile() {
/*     */     PrintStream ps;
/* 529 */     File debugDumpFile = WurmClientBase.getProfileManager().getDebugDumpFile();
/*     */ 
/*     */     
/*     */     try {
/* 533 */       ps = new PrintStream(debugDumpFile);
/*     */     }
/* 535 */     catch (FileNotFoundException e) {
/*     */       
/* 537 */       System.out.println("Could not access debug file for writing: " + e.toString());
/*     */       return;
/*     */     } 
/* 540 */     ps.println("Debug dumped at " + new Date() + " after running " + Stats.playTime.getCurrent());
/* 541 */     ps.println("Wurm version ");
/* 542 */     ps.println("-----");
/* 543 */     dumpDebug(ps, DEBUGS, "");
/*     */     
/* 545 */     ps.close();
/* 546 */     System.out.println("Dumped debug to " + Computer.filterUsername(debugDumpFile.toString()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void startCycle() {
/* 552 */     for (int i = 0; i < debugCount; i++) {
/*     */       
/* 554 */       cycleSums[i] = 0L;
/* 555 */       cycleTimers[i] = 0L;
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
/*     */   public static void endCycle(int ticksProcessed) {
/* 569 */     boolean updateCurrent = false;
/* 570 */     ticksCounted += ticksProcessed;
/* 571 */     if (ticksCounted >= 8) {
/*     */       
/* 573 */       updateCurrent = true;
/* 574 */       ticksCounted %= 8;
/*     */     } 
/*     */     
/* 577 */     for (int i = 0; i < debugCount; i++) {
/*     */       
/* 579 */       allDebugs[i].set(cycleSums[i]);
/* 580 */       if (cycleTimers[i] != 0L)
/*     */       {
/* 582 */         GameCrashedException.warn(allDebugs[i] + " had incomplete timer.");
/*     */       }
/* 584 */       if (updateCurrent)
/*     */       {
/* 586 */         allDebugs[i].updateCurrent();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setDebugValue(AbstractDebug debug, long value) {
/* 593 */     if (!Options.debugsEnabledThisFrame)
/* 594 */       return;  if (cycleSums[debug.id] != 0L) {
/*     */       
/* 596 */       GameCrashedException.warn(debug + " was already set!");
/* 597 */       Thread.dumpStack();
/*     */     } 
/*     */     
/* 600 */     cycleSums[debug.id] = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void beginDebugTimer(TimeDebug debug) {
/* 610 */     if (!Options.debugsEnabledThisFrame)
/* 611 */       return;  if (debug == null)
/* 612 */       return;  if (cycleTimers[debug.id] != 0L) {
/*     */       
/* 614 */       GameCrashedException.warn(debug + " was already set!");
/* 615 */       Thread.dumpStack();
/*     */     } 
/*     */     
/* 618 */     cycleTimers[debug.id] = System.nanoTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void endDebugTimer(TimeDebug debug) {
/* 628 */     if (!Options.debugsEnabledThisFrame)
/* 629 */       return;  if (debug == null)
/* 630 */       return;  if (cycleTimers[debug.id] == 0L) {
/*     */       
/* 632 */       GameCrashedException.warn(debug + " was not set!");
/* 633 */       Thread.dumpStack();
/*     */     } 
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
/* 645 */     cycleSums[debug.id] = cycleSums[debug.id] + System.nanoTime() - cycleTimers[debug.id];
/* 646 */     cycleTimers[debug.id] = 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void bindAccumulator(Accumulator acc, TimeDebug debug) {
/* 655 */     if (!Options.debugsEnabledThisFrame)
/* 656 */       return;  if (acc.owner == debug)
/* 657 */       return;  if (acc.owner != null) {
/*     */       
/* 659 */       GameCrashedException.warn("Accum #" + acc.id + " was already bound to " + acc.owner + " when binding " + debug + "!");
/*     */       
/* 661 */       Thread.dumpStack();
/*     */     } 
/*     */     
/* 664 */     acc.owner = debug;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void freeAccumulator(Accumulator acc, TimeDebug debug) {
/* 673 */     if (!Options.debugsEnabledThisFrame)
/* 674 */       return;  if (acc.owner != debug) {
/*     */       
/* 676 */       GameCrashedException.warn("Accum #" + acc.id + " was bound to " + acc.owner + " and not " + debug + "!");
/* 677 */       Thread.dumpStack();
/*     */     } 
/*     */     
/* 680 */     acc.owner = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void startAccumulator(Accumulator acc) {
/* 689 */     if (!Options.debugsEnabledThisFrame)
/* 690 */       return;  if (acc == null)
/* 691 */       return;  if (acc.owner == null) {
/*     */       
/* 693 */       GameCrashedException.warn("Accum #" + acc.id + " was not bound!");
/* 694 */       Thread.dumpStack();
/*     */       
/*     */       return;
/*     */     } 
/* 698 */     beginDebugTimer(acc.owner);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void stopAccumulator(Accumulator acc) {
/* 707 */     if (!Options.debugsEnabledThisFrame)
/* 708 */       return;  if (acc == null)
/* 709 */       return;  if (acc.owner == null) {
/*     */       
/* 711 */       GameCrashedException.warn("Accum #" + acc.id + " was not bound!");
/* 712 */       Thread.dumpStack();
/*     */       
/*     */       return;
/*     */     } 
/* 716 */     endDebugTimer(acc.owner);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object startAccumulatorThread(Accumulator acc) {
/* 725 */     if (!Options.debugsEnabledThisFrame) return null; 
/* 726 */     if (acc == null) return null; 
/* 727 */     if (acc.owner == null) {
/*     */       
/* 729 */       GameCrashedException.warn("Accum #" + acc.id + " was not bound!");
/* 730 */       Thread.dumpStack();
/* 731 */       return null;
/*     */     } 
/*     */     
/* 734 */     return new AccumulatorToken(System.nanoTime());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void stopAccumulatorThread(Accumulator acc, Object token) {
/* 743 */     if (!Options.debugsEnabledThisFrame)
/* 744 */       return;  if (acc == null)
/* 745 */       return;  if (acc.owner == null) {
/*     */       
/* 747 */       GameCrashedException.warn("Accum #" + acc.id + " was not bound!");
/* 748 */       Thread.dumpStack();
/*     */       
/*     */       return;
/*     */     } 
/* 752 */     AccumulatorToken acctoken = (AccumulatorToken)token;
/* 753 */     long elapsed = System.nanoTime() - acctoken.start;
/*     */     
/* 755 */     synchronized (acc.syncToken) { cycleSums[acc.owner.id] = cycleSums[acc.owner.id] + elapsed; }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\Debugs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */