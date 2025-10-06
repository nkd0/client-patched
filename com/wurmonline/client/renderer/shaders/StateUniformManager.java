/*     */ package com.wurmonline.client.renderer.shaders;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ public class StateUniformManager
/*     */ {
/*  12 */   public static final String UNIFORM_NAME_SYSTEM = new String("system");
/*  13 */   public static final String UNIFORM_NAME_TIME = new String("time");
/*  14 */   public static final String UNIFORM_NAME_WIND = new String("wind");
/*  15 */   public static final String UNIFORM_NAME_TEX0 = new String("tex0");
/*  16 */   public static final String UNIFORM_NAME_TEX1 = new String("tex1");
/*  17 */   public static final String UNIFORM_NAME_TEX2 = new String("tex2");
/*  18 */   public static final String UNIFORM_NAME_TEX3 = new String("tex3");
/*  19 */   public static final String UNIFORM_NAME_BONES = new String("bones");
/*  20 */   public static final String UNIFORM_NAME_SHADOWVIEW = new String("shadowview");
/*  21 */   public static final String UNIFORM_NAME_SHADOWPROJ = new String("shadowproj");
/*  22 */   public static final String UNIFORM_NAME_SHADOWPARAMS = new String("shadowparams");
/*  23 */   public static final String UNIFORM_NAME_MODELMATRIX = new String("modelMatrix");
/*  24 */   public static final String UNIFORM_NAME_PLAYERPOS = new String("playerpos");
/*  25 */   public static final String UNIFORM_NAME_NUMLIGHTS = new String("numlights");
/*  26 */   public static final String UNIFORM_NAME_SECONDARYCOLOR = new String("secondarycolor");
/*  27 */   public static final String UNIFORM_NAME_MATERIALCOLOR = new String("materialcolor");
/*  28 */   public static final String UNIFORM_NAME_USENORMALMAP = new String("normalmap");
/*  29 */   public static final String UNIFORM_NAME_MVPMATRIX = new String("mvp");
/*  30 */   public static final String UNIFORM_NAME_COLOR = new String("color");
/*  31 */   public static final String UNIFORM_NAME_SSE = new String("sse");
/*  32 */   public static final String UNIFORM_NAME_RARITY = new String("rarity");
/*  33 */   public static final String UNIFORM_NAME_STIPPLE = new String("stippleMap");
/*  34 */   public static final String UNIFORM_NAME_SUNLIGHT = new String("sunLight");
/*     */   
/*     */   public static final int UNIFORM_BUILTIN_INVALID = 0;
/*     */   
/*     */   public static final int UNIFORM_BUILTIN_SYSTEM = 1;
/*     */   public static final int UNIFORM_BUILTIN_TIME = 2;
/*     */   public static final int UNIFORM_BUILTIN_WIND = 2;
/*     */   public static final int UNIFORM_BUILTIN_SHADOWVIEW = 3;
/*     */   public static final int UNIFORM_BUILTIN_SHADOWPROJ = 4;
/*     */   public static final int UNIFORM_BUILTIN_SHADOWPARAMS = 5;
/*     */   public static final int UNIFORM_BUILTIN_MODELMATRIX = 6;
/*     */   public static final int UNIFORM_BUILTIN_PLAYERPOS = 7;
/*     */   public static final int UNIFORM_BUILTIN_NUMLIGHTS = 8;
/*     */   public static final int UNIFORM_BUILTIN_SECONDARYCOLOR = 9;
/*     */   public static final int UNIFORM_BUILTIN_MATERIALCOLOR = 10;
/*     */   public static final int UNIFORM_BUILTIN_USENORMALMAP = 11;
/*     */   public static final int UNIFORM_BUILTIN_MVPMATRIX = 12;
/*     */   public static final int UNIFORM_BUILTIN_COLOR = 13;
/*     */   public static final int UNIFORM_BUILTIN_SSE = 14;
/*     */   public static final int UNIFORM_BUILTIN_RARITY = 15;
/*     */   public static final int UNIFORM_BUILTIN_STIPPLE = 16;
/*     */   public static final int UNIFORM_BUILTIN_SUNLIGHT = 17;
/*  56 */   private static StateUniformManager singleton = null;
/*     */   
/*  58 */   private final FloatBuffer system = BufferUtil.newFloatBuffer(4);
/*  59 */   private final FloatBuffer time = BufferUtil.newFloatBuffer(4);
/*  60 */   private final FloatBuffer wind = BufferUtil.newFloatBuffer(4);
/*  61 */   private final FloatBuffer shadowview = BufferUtil.newFloatBuffer(16);
/*  62 */   private final FloatBuffer shadowproj = BufferUtil.newFloatBuffer(16);
/*  63 */   private final FloatBuffer shadowparams = BufferUtil.newFloatBuffer(4);
/*  64 */   private Texture shadowmap = null;
/*  65 */   private final FloatBuffer playerpos = BufferUtil.newFloatBuffer(4);
/*  66 */   private final FloatBuffer color = BufferUtil.newFloatBuffer(4);
/*  67 */   private final FloatBuffer secondarycolor = BufferUtil.newFloatBuffer(4);
/*  68 */   private final FloatBuffer materialcolor = BufferUtil.newFloatBuffer(4);
/*  69 */   private final FloatBuffer rarity = BufferUtil.newFloatBuffer(4);
/*  70 */   private final FloatBuffer sse = BufferUtil.newFloatBuffer(4);
/*  71 */   private final FloatBuffer sunData = BufferUtil.newFloatBuffer(20);
/*     */   
/*     */   private FloatBuffer stipplemap;
/*  74 */   private Long sunDataLastUpdate = new Long(0L);
/*     */ 
/*     */   
/*     */   private StateUniformManager() {
/*  78 */     if (singleton != null) {
/*  79 */       throw GameCrashedException.forFailure("Only one StateUniformManager allowed");
/*     */     }
/*     */   }
/*     */   
/*     */   public static final StateUniformManager get() {
/*  84 */     if (singleton == null)
/*  85 */       singleton = new StateUniformManager(); 
/*  86 */     return singleton;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setSystem(float unused0, float unused1, float unused2, float unused3) {
/*  91 */     this.system.rewind();
/*  92 */     this.system.put(unused0);
/*  93 */     this.system.put(unused1);
/*  94 */     this.system.put(unused2);
/*  95 */     this.system.put(unused3);
/*  96 */     this.system.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getSystem() {
/* 101 */     return this.system;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setTime(float second, float secondBounce, float increment, float sinBounce) {
/* 106 */     this.time.rewind();
/* 107 */     this.time.put(second);
/* 108 */     this.time.put(secondBounce);
/* 109 */     this.time.put(increment);
/* 110 */     this.time.put(sinBounce);
/* 111 */     this.time.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getTime() {
/* 116 */     return this.time;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setWind(float x, float y, float z, float force) {
/* 121 */     this.wind.rewind();
/* 122 */     this.wind.put(x);
/* 123 */     this.wind.put(y);
/* 124 */     this.wind.put(z);
/* 125 */     this.wind.put(force + 0.5F);
/* 126 */     this.wind.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getWind() {
/* 131 */     return this.wind;
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getShadowProjectionMatrix() {
/* 136 */     return this.shadowproj;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setShadowProjectionMatrix(Matrix proj) {
/* 141 */     this.shadowproj.clear();
/* 142 */     this.shadowproj.put(proj.getBuffer());
/* 143 */     this.shadowproj.rewind();
/* 144 */     proj.getBuffer().rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getShadowViewMatrix() {
/* 149 */     return this.shadowview;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setShadowViewMatrix(Matrix view) {
/* 154 */     this.shadowview.clear();
/* 155 */     this.shadowview.put(view.getBuffer());
/* 156 */     this.shadowview.rewind();
/* 157 */     view.getBuffer().rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getShadowParams() {
/* 162 */     return this.shadowparams;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setShadowParams(float lightPosX, float lightPosY, float lightPosZ, float maxDistance) {
/* 167 */     this.shadowparams.clear();
/* 168 */     this.shadowparams.put(lightPosX);
/* 169 */     this.shadowparams.put(lightPosY);
/* 170 */     this.shadowparams.put(lightPosZ);
/* 171 */     this.shadowparams.put(1.0F / maxDistance);
/* 172 */     this.shadowparams.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Texture getShadowMap() {
/* 177 */     return this.shadowmap;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setShadowMap(Texture texture) {
/* 182 */     this.shadowmap = texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getPlayerPos() {
/* 187 */     return this.playerpos;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setPlayerPos(float x, float y, float z, float w) {
/* 192 */     this.playerpos.clear();
/* 193 */     this.playerpos.put(x);
/* 194 */     this.playerpos.put(y);
/* 195 */     this.playerpos.put(z);
/* 196 */     this.playerpos.put(w);
/* 197 */     this.playerpos.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getColor() {
/* 202 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setColor(float r, float g, float b, float a) {
/* 207 */     this.color.clear();
/* 208 */     this.color.put(r);
/* 209 */     this.color.put(g);
/* 210 */     this.color.put(b);
/* 211 */     this.color.put(a);
/* 212 */     this.color.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getSecondaryColor() {
/* 217 */     return this.secondarycolor;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setSecondaryColor(float r, float g, float b, float a) {
/* 222 */     this.secondarycolor.clear();
/* 223 */     this.secondarycolor.put(r);
/* 224 */     this.secondarycolor.put(g);
/* 225 */     this.secondarycolor.put(b);
/* 226 */     this.secondarycolor.put(a);
/* 227 */     this.secondarycolor.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getMaterialColor() {
/* 232 */     return this.materialcolor;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setMaterialColor(float r, float g, float b, float a) {
/* 237 */     this.materialcolor.clear();
/* 238 */     this.materialcolor.put(r);
/* 239 */     this.materialcolor.put(g);
/* 240 */     this.materialcolor.put(b);
/* 241 */     this.materialcolor.put(a);
/* 242 */     this.materialcolor.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getRarity() {
/* 247 */     return this.rarity;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setRarity(float r, float g, float b, float a) {
/* 252 */     this.rarity.clear();
/* 253 */     this.rarity.put(r);
/* 254 */     this.rarity.put(g);
/* 255 */     this.rarity.put(b);
/* 256 */     this.rarity.put(a);
/* 257 */     this.rarity.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getSSE() {
/* 262 */     return this.sse;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setSSE(float specular, float shininess, float emissive) {
/* 267 */     this.sse.clear();
/* 268 */     this.sse.put(specular);
/* 269 */     this.sse.put(shininess);
/* 270 */     this.sse.put(emissive);
/* 271 */     this.sse.put(0.0F);
/* 272 */     this.sse.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getStippleMap() {
/* 277 */     if (this.stipplemap == null) {
/*     */       
/* 279 */       this.stipplemap = BufferUtil.newFloatBuffer(16);
/*     */       
/* 281 */       float[] map = { 0.05882353F, 0.5294118F, 0.1764706F, 0.64705884F, 0.7647059F, 0.29411766F, 0.88235295F, 0.4117647F, 0.23529412F, 0.7058824F, 0.11764706F, 0.5882353F, 0.9411765F, 0.47058824F, 0.8235294F, 0.3529412F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 288 */       this.stipplemap.put(map);
/* 289 */       this.stipplemap.rewind();
/*     */     } 
/* 291 */     return this.stipplemap;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setSunDataLastUpdate(long update) {
/* 296 */     this.sunDataLastUpdate = Long.valueOf(update);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Long getSunDataLastUpdate() {
/* 301 */     return this.sunDataLastUpdate;
/*     */   }
/*     */ 
/*     */   
/*     */   public void bumpSunState() {
/* 306 */     Long long_1 = this.sunDataLastUpdate, long_2 = this.sunDataLastUpdate = Long.valueOf(this.sunDataLastUpdate.longValue() + 1L);
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer getSunData() {
/* 311 */     return this.sunData;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\StateUniformManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */