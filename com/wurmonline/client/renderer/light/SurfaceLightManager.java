/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.terrain.sky.Sky;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SurfaceLightManager
/*     */   extends MasterLightManager
/*     */ {
/*     */   public static final double DEGS_TO_RADS = 0.017453292519943295D;
/*  20 */   private static final float[] diffuse = new float[4];
/*  21 */   private static final float[] specular = new float[4];
/*  22 */   private static final float[] ambient = new float[4];
/*  23 */   private static final float[] position = new float[4];
/*  24 */   private static final Color ambientColor = new Color();
/*  25 */   private static final Color diffuseColor = new Color();
/*     */   
/*  27 */   private static float directionalBrightness = 1.0F;
/*     */   
/*  29 */   private final Vector lightDirection = new Vector();
/*     */ 
/*     */   
/*     */   public SurfaceLightManager(World world) {
/*  33 */     super(world, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getLightDirection() {
/*  40 */     Sky sky = (Weather.getInstance()).sky;
/*  41 */     position[0] = sky.getSunVector().getX();
/*  42 */     position[1] = -sky.getSunVector().getZ();
/*  43 */     position[2] = sky.getSunVector().getY();
/*     */     
/*  45 */     this.lightDirection.set(position[0], -position[1], position[2], position[3]);
/*  46 */     return this.lightDirection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setupDominantLight() {
/*  57 */     Sky sky = (Weather.getInstance()).sky;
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
/*  83 */     sky.getSunlightColor(diffuseColor);
/*     */ 
/*     */     
/*  86 */     float cloudFactor = 1.0F;
/*  87 */     diffuseColor.r *= 1.0F;
/*  88 */     diffuseColor.g *= 1.0F;
/*  89 */     diffuseColor.b *= 1.0F;
/*     */     
/*  91 */     directionalBrightness = Math.min(1.0F, -sky.getSunVector().getZ() + 0.5F);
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
/* 104 */     diffuse[0] = diffuseColor.r;
/* 105 */     diffuse[1] = diffuseColor.g;
/* 106 */     diffuse[2] = diffuseColor.b;
/* 107 */     diffuse[3] = 1.0F;
/*     */     
/* 109 */     specular[0] = diffuseColor.r * 0.8F;
/* 110 */     specular[1] = diffuseColor.g * 0.8F;
/* 111 */     specular[2] = diffuseColor.b * 0.8F;
/* 112 */     specular[3] = 1.0F;
/*     */     
/* 114 */     sky.getAmbientColor(ambientColor);
/*     */     
/* 116 */     ambient[0] = ambientColor.r;
/* 117 */     ambient[1] = ambientColor.g;
/* 118 */     ambient[2] = ambientColor.b;
/* 119 */     ambient[3] = 1.0F;
/*     */     
/* 121 */     position[0] = sky.getSunVector().getX();
/* 122 */     position[1] = -sky.getSunVector().getZ();
/* 123 */     position[2] = sky.getSunVector().getY();
/* 124 */     position[3] = 0.0F;
/*     */     
/* 126 */     this.lightDirection.set(position[0], -position[1], position[2], position[3]);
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
/* 153 */     GL11.glLight(16384, 4608, BufferUtil.wrap(ambient));
/* 154 */     GL11.glLight(16384, 4609, BufferUtil.wrap(diffuse));
/* 155 */     GL11.glLight(16384, 4610, BufferUtil.wrap(specular));
/* 156 */     GL11.glLight(16384, 4611, BufferUtil.wrap(position));
/*     */     
/* 158 */     GL11.glLightf(16384, 4615, 1.0F);
/* 159 */     GL11.glLightf(16384, 4616, 0.0F);
/* 160 */     GL11.glLightf(16384, 4617, 0.0F);
/*     */     
/* 162 */     GL11.glLightModel(2899, Color.BLACK_BUFFER);
/* 163 */     GL11.glLightModeli(33272, 33273);
/*     */     
/* 165 */     GL11.glMaterial(1032, 4608, Color.WHITE_BUFFER);
/* 166 */     GL11.glMaterial(1032, 4609, Color.WHITE_BUFFER);
/* 167 */     GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/* 168 */     GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/* 169 */     GL11.glMaterialf(1032, 5633, 0.0F);
/*     */     
/* 171 */     GL11.glEnable(16384);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addSunLight(FloatBuffer fb) {
/* 177 */     Sky sky = (Weather.getInstance()).sky;
/* 178 */     sky.getSunlightColor(diffuseColor);
/*     */ 
/*     */     
/* 181 */     float cloudFactor = 1.0F;
/* 182 */     diffuseColor.r *= 1.0F;
/* 183 */     diffuseColor.g *= 1.0F;
/* 184 */     diffuseColor.b *= 1.0F;
/*     */     
/* 186 */     directionalBrightness = Math.min(1.0F, -sky.getSunVector().getZ() + 0.5F);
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
/* 199 */     diffuse[0] = diffuseColor.r;
/* 200 */     diffuse[1] = diffuseColor.g;
/* 201 */     diffuse[2] = diffuseColor.b;
/* 202 */     diffuse[3] = 1.0F;
/*     */     
/* 204 */     specular[0] = diffuseColor.r * 0.8F;
/* 205 */     specular[1] = diffuseColor.g * 0.8F;
/* 206 */     specular[2] = diffuseColor.b * 0.8F;
/* 207 */     specular[3] = 1.0F;
/*     */     
/* 209 */     sky.getAmbientColor(ambientColor);
/*     */     
/* 211 */     ambient[0] = ambientColor.r;
/* 212 */     ambient[1] = ambientColor.g;
/* 213 */     ambient[2] = ambientColor.b;
/* 214 */     ambient[3] = 1.0F;
/*     */     
/* 216 */     position[0] = sky.getSunVector().getX();
/* 217 */     position[1] = -sky.getSunVector().getZ();
/* 218 */     position[2] = sky.getSunVector().getY();
/* 219 */     position[3] = 0.0F;
/*     */     
/* 221 */     this.lightDirection.set(position[0], -position[1], position[2], position[3]);
/*     */     
/* 223 */     fb.clear();
/* 224 */     fb.put(position[0]);
/* 225 */     fb.put(position[1]);
/* 226 */     fb.put(position[2]);
/* 227 */     fb.put(position[3]);
/*     */     
/* 229 */     fb.put(diffuse[0]);
/* 230 */     fb.put(diffuse[1]);
/* 231 */     fb.put(diffuse[2]);
/* 232 */     fb.put(diffuse[3]);
/*     */     
/* 234 */     fb.put(ambient[0]);
/* 235 */     fb.put(ambient[1]);
/* 236 */     fb.put(ambient[2]);
/* 237 */     fb.put(ambient[3]);
/*     */     
/* 239 */     MasterLightManager caveManager = this.world.getLightManager(-1);
/* 240 */     Color caveAmbient = caveManager.getAmbientColor();
/* 241 */     float caveLightModifier = 0.5F;
/* 242 */     fb.put(caveAmbient.r * caveLightModifier);
/* 243 */     fb.put(caveAmbient.g * caveLightModifier);
/* 244 */     fb.put(caveAmbient.b * caveLightModifier);
/* 245 */     fb.put(1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addSunLightWater(FloatBuffer fb) {
/* 251 */     Sky sky = (Weather.getInstance()).sky;
/* 252 */     sky.getSunlightColor(diffuseColor);
/*     */ 
/*     */     
/* 255 */     float cloudFactor = 1.0F;
/* 256 */     diffuseColor.r *= 1.0F;
/* 257 */     diffuseColor.g *= 1.0F;
/* 258 */     diffuseColor.b *= 1.0F;
/*     */     
/* 260 */     directionalBrightness = Math.min(1.0F, -sky.getSunVector().getZ() + 0.5F);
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
/* 273 */     diffuse[0] = diffuseColor.r;
/* 274 */     diffuse[1] = diffuseColor.g;
/* 275 */     diffuse[2] = diffuseColor.b;
/* 276 */     diffuse[3] = 1.0F;
/*     */     
/* 278 */     specular[0] = diffuseColor.r * 0.8F;
/* 279 */     specular[1] = diffuseColor.g * 0.8F;
/* 280 */     specular[2] = diffuseColor.b * 0.8F;
/* 281 */     specular[3] = 1.0F;
/*     */     
/* 283 */     sky.getAmbientColor(ambientColor);
/*     */     
/* 285 */     ambient[0] = ambientColor.r;
/* 286 */     ambient[1] = ambientColor.g;
/* 287 */     ambient[2] = ambientColor.b;
/* 288 */     ambient[3] = 1.0F;
/*     */     
/* 290 */     position[0] = sky.getSunVector().getX();
/* 291 */     position[1] = -sky.getSunVector().getZ();
/* 292 */     position[2] = sky.getSunVector().getY();
/* 293 */     position[3] = 0.0F;
/*     */     
/* 295 */     this.lightDirection.set(position[0], -position[1], position[2], position[3]);
/*     */     
/* 297 */     fb.clear();
/* 298 */     fb.put(position[0]);
/* 299 */     fb.put(position[1]);
/* 300 */     fb.put(position[2]);
/* 301 */     fb.put(position[3]);
/*     */     
/* 303 */     fb.put(diffuse[0]);
/* 304 */     fb.put(diffuse[1]);
/* 305 */     fb.put(diffuse[2]);
/* 306 */     fb.put(diffuse[3]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getDiffuseColor() {
/* 312 */     return diffuseColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getAmbientColor() {
/* 318 */     return ambientColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getDirectionalBrightness() {
/* 324 */     return directionalBrightness;
/*     */   }
/*     */   private static float clamp(float val, float min, float max) {
/* 327 */     return Math.max(min, Math.min(max, val));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\SurfaceLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */