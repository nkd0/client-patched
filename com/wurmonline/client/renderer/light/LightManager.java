/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.Shader;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.util.vector.Vector4f;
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
/*     */ public abstract class LightManager
/*     */ {
/*     */   public static final int CAVES = -1;
/*     */   public static final int SURFACE = 0;
/*  30 */   private static int numActiveSecondaryLights = 0;
/*     */   
/*     */   protected final World world;
/*  33 */   protected LightReference dominant = null;
/*  34 */   protected LightReference[] sources = new LightReference[256];
/*  35 */   protected int numSources = 0;
/*  36 */   protected int cacheToken = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  46 */   protected static final FloatBuffer ambient = BufferUtils.createFloatBuffer(4);
/*  47 */   protected static final FloatBuffer diffuse = BufferUtils.createFloatBuffer(4);
/*  48 */   protected static final FloatBuffer specular = BufferUtils.createFloatBuffer(4);
/*  49 */   protected static final FloatBuffer position = BufferUtils.createFloatBuffer(4);
/*     */   static {
/*  51 */     diffuse.put(0, 0.0F);
/*  52 */     diffuse.put(1, 0.0F);
/*  53 */     diffuse.put(2, 0.0F);
/*  54 */     diffuse.put(3, 0.0F);
/*  55 */     diffuse.rewind();
/*     */     
/*  57 */     specular.put(0, 0.0F);
/*  58 */     specular.put(1, 0.0F);
/*  59 */     specular.put(2, 0.0F);
/*  60 */     specular.put(3, 0.0F);
/*  61 */     specular.rewind();
/*     */     
/*  63 */     ambient.put(0, 0.0F);
/*  64 */     ambient.put(1, 0.0F);
/*  65 */     ambient.put(2, 0.0F);
/*  66 */     ambient.put(3, 0.0F);
/*  67 */     ambient.rewind();
/*     */   }
/*     */ 
/*     */   
/*     */   protected LightManager(World world) {
/*  72 */     this.world = world;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  77 */     if (this.numSources > 0)
/*  78 */       this.cacheToken++; 
/*  79 */     this.dominant = null;
/*  80 */     for (int i = 0; i < this.numSources; i++)
/*  81 */       this.sources[i] = null; 
/*  82 */     this.numSources = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getCacheToken() {
/*  87 */     return this.cacheToken;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void addLight(LightReference ref) {
/*  96 */     if (this.numSources >= this.sources.length) {
/*     */       
/*  98 */       LightReference[] newSources = new LightReference[this.sources.length + 32];
/*  99 */       for (int i = 0; i < this.sources.length; i++)
/* 100 */         newSources[i] = this.sources[i]; 
/* 101 */       this.sources = newSources;
/*     */     } 
/*     */     
/* 104 */     this.sources[this.numSources++] = ref;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void removeLight(LightReference source) {
/* 111 */     for (int isrc = 0; isrc < this.numSources; isrc++) {
/*     */       
/* 113 */       if ((this.sources[isrc]).source == source.source) {
/*     */         
/* 115 */         if (isrc < this.numSources - 1)
/*     */         {
/*     */           
/* 118 */           this.sources[isrc] = this.sources[this.numSources - 1];
/*     */         }
/* 120 */         this.sources[--this.numSources] = null;
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void sortLights() {
/* 128 */     for (int end = this.numSources - 1; end > 0; end--) {
/*     */       
/* 130 */       for (int i = 0; i < end; i++) {
/*     */         
/* 132 */         if ((this.sources[i]).currentDistance > (this.sources[i + 1]).currentDistance) {
/*     */           
/* 134 */           LightReference tmp = this.sources[i];
/* 135 */           this.sources[i] = this.sources[i + 1];
/* 136 */           this.sources[i + 1] = tmp;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setupSecondaryLights(int startIndex, int maxCount) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void defaultSetupSecondaryLights(int startLight, int maxLights) {
/* 152 */     int startIndex = (startLight == 0) ? 1 : 0;
/* 153 */     int limitLights = Math.min(startLight + maxLights, getNumSecondaryLights());
/* 154 */     for (int iLight = startLight; iLight < limitLights; iLight++) {
/*     */       
/* 156 */       int lightId = 16384 + startIndex + iLight - startLight;
/* 157 */       LightSource light = getActiveLight(iLight);
/* 158 */       Vector4f lightPos = light.getLightPosition(1.0F);
/* 159 */       Color lightColor = light.getLightColor(1.0F);
/*     */       
/* 161 */       int modifier = light.getLightModifier(1.0F);
/* 162 */       float constAtt = getConstantAttenuation(modifier);
/* 163 */       float linearAtt = getLinearAttenuation(modifier);
/* 164 */       float quadAtt = getQuadraticAttenuation(modifier);
/*     */       
/* 166 */       diffuse.put(0, lightColor.r);
/* 167 */       diffuse.put(1, lightColor.g);
/* 168 */       diffuse.put(2, lightColor.b);
/* 169 */       diffuse.put(3, 1.0F);
/* 170 */       diffuse.rewind();
/*     */       
/* 172 */       specular.put(0, lightColor.r);
/* 173 */       specular.put(1, lightColor.g);
/* 174 */       specular.put(2, lightColor.b);
/* 175 */       specular.put(3, 1.0F);
/* 176 */       specular.rewind();
/*     */       
/* 178 */       position.put(0, lightPos.x - this.world.getRenderOriginX());
/* 179 */       position.put(1, lightPos.z);
/* 180 */       position.put(2, lightPos.y - this.world.getRenderOriginY());
/* 181 */       position.put(3, 1.0F);
/* 182 */       position.rewind();
/*     */       
/* 184 */       GL11.glLight(lightId, 4608, ambient);
/* 185 */       GL11.glLight(lightId, 4609, diffuse);
/* 186 */       GL11.glLight(lightId, 4610, specular);
/* 187 */       GL11.glLight(lightId, 4611, position);
/*     */       
/* 189 */       GL11.glLightf(lightId, 4615, constAtt);
/* 190 */       GL11.glLightf(lightId, 4616, linearAtt);
/* 191 */       GL11.glLightf(lightId, 4617, quadAtt);
/*     */       
/* 193 */       GL11.glEnable(lightId);
/*     */     } 
/*     */     
/* 196 */     disableRemainingSecondaryLights(limitLights - startLight - ((startLight == 0) ? 0 : 1));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void disableAllLights() {
/* 201 */     for (int iLight = 0; iLight < 8; iLight++) {
/*     */       
/* 203 */       int lightId = 16384 + iLight;
/* 204 */       GL11.glLight(lightId, 4609, Color.BLACK_BUFFER);
/* 205 */       GL11.glLight(lightId, 4610, Color.BLACK_BUFFER);
/* 206 */       GL11.glLight(lightId, 4608, Color.BLACK_BUFFER);
/* 207 */       GL11.glDisable(lightId);
/*     */     } 
/* 209 */     numActiveSecondaryLights = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void disableAllSecondaryLights(boolean force) {
/* 214 */     for (int iLight = 0; iLight < (force ? 7 : numActiveSecondaryLights); iLight++) {
/*     */       
/* 216 */       int lightId = 16385 + iLight;
/* 217 */       GL11.glLight(lightId, 4609, Color.BLACK_BUFFER);
/* 218 */       GL11.glLight(lightId, 4610, Color.BLACK_BUFFER);
/* 219 */       GL11.glLight(lightId, 4608, Color.BLACK_BUFFER);
/* 220 */       GL11.glDisable(lightId);
/*     */     } 
/* 222 */     numActiveSecondaryLights = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void disableRemainingSecondaryLights(int activeLights) {
/* 227 */     for (int iLight = activeLights; iLight < numActiveSecondaryLights; iLight++) {
/*     */       
/* 229 */       int lightId = 16385 + iLight;
/* 230 */       GL11.glLight(lightId, 4609, Color.BLACK_BUFFER);
/* 231 */       GL11.glLight(lightId, 4610, Color.BLACK_BUFFER);
/* 232 */       GL11.glLight(lightId, 4608, Color.BLACK_BUFFER);
/* 233 */       GL11.glDisable(lightId);
/*     */     } 
/* 235 */     numActiveSecondaryLights = Math.min(activeLights, 7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSubManager(LightManager manager) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeSubManager(LightManager manager) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender(Frustum frustum) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumSecondaryLights() {
/* 258 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getConstantAttenuation(float modifier) {
/* 266 */     return 0.865969F - 0.00209424F * modifier - 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getLinearAttenuation(float modifier) {
/* 274 */     return 0.0166492F - 5.2356E-5F * modifier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getQuadraticAttenuation(float modifier) {
/* 282 */     return 0.0266492F - 5.2356E-5F * modifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getDeferredSphereRadius(float modifier) {
/* 287 */     return (modifier + 128.0F) * 0.1F;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getLightInfluenceSize(float size, float constAtt, float linAtt, float quadAtt, float factor) {
/* 292 */     if (quadAtt < 1.0E-4F) {
/* 293 */       return (linAtt < 0.001F) ? size : ((1.0F / factor - constAtt) / linAtt);
/*     */     }
/*     */     
/* 296 */     float l = linAtt / quadAtt;
/* 297 */     float c = (constAtt - 1.0F / factor) / quadAtt;
/*     */     
/* 299 */     return 0.5F * (-l + (float)Math.sqrt((l * l - 4.0F * c)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getLightSizeFactor() {
/* 305 */     return 0.15F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderDebug(Queue queue) {
/* 310 */     Matrix model = Matrix.createIdentity();
/*     */     
/* 312 */     for (int i = 0; i < getNumSecondaryLights(); i++) {
/*     */       
/* 314 */       Primitive p = queue.reservePrimitive();
/* 315 */       Primitive.setupLineIcosahedron(p);
/* 316 */       p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */       
/* 318 */       LightSource light = getActiveLight(i);
/* 319 */       float rawsize = light.getLightSize(1.0F);
/* 320 */       int modifier = light.getLightModifier(1.0F);
/*     */       
/* 322 */       float constAtt = getConstantAttenuation(modifier);
/* 323 */       float linearAtt = getLinearAttenuation(modifier);
/* 324 */       float quadAtt = getQuadraticAttenuation(modifier);
/* 325 */       Vector4f lightPos = light.getLightPosition(1.0F);
/* 326 */       float size = getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, getLightSizeFactor());
/*     */       
/* 328 */       model.fromTranslationAndNonUniformScale(lightPos.x - this.world
/* 329 */           .getRenderOriginX(), lightPos.z, lightPos.y - this.world.getRenderOriginY(), size, size, size);
/*     */ 
/*     */       
/* 332 */       queue.queue(p, model);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMaxSecondaryLights(LightManager manager, int alreadyRendered, Program program) {
/* 338 */     int optionalMax = Options.maxDynamicLights.value();
/* 339 */     int primaryLight = (alreadyRendered > 0) ? 0 : 1;
/* 340 */     int shaderMax = Shader.maxLights - primaryLight;
/* 341 */     int limitLights = Options.limitDynamicLights.value() ? Math.min(optionalMax - primaryLight, shaderMax) : shaderMax;
/* 342 */     int minimumLights = (program != null) ? Math.min(limitLights, program.getNumLights() - primaryLight) : limitLights;
/* 343 */     int toRender = (manager != null) ? (manager.getNumSecondaryLights() - alreadyRendered) : 0;
/* 344 */     return Math.min(minimumLights, toRender);
/*     */   }
/*     */   
/*     */   public abstract void addLight(LightSource paramLightSource);
/*     */   
/*     */   public abstract void removeLight(LightSource paramLightSource);
/*     */   
/*     */   protected abstract LightSource getActiveLight(int paramInt);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\LightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */