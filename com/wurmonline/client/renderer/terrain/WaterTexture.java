/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.job.JobCompletionCallback;
/*     */ import com.wurmonline.client.job.JobManager;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.WorldRender;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.backend.WaterTextureQueue;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderer;
/*     */ import com.wurmonline.client.renderer.light.SurfaceLightManager;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ public class WaterTexture
/*     */   implements Job, JobCompletionCallback
/*     */ {
/*     */   private final WorldRender worldRenderer;
/*     */   private Offscreen offscreen;
/*     */   private Offscreen swapOffscreen;
/*     */   private Pipeline pipelineTexture;
/*     */   private final Queue queueTextureSky;
/*     */   private final Queue queueTextureTerrain;
/*     */   private final Queue queueTextureStructures;
/*     */   private final Queue queueTextureVegetation;
/*     */   private final Queue queueTextureCaves;
/*     */   private final Queue queueBlur;
/*     */   private volatile int jobToken;
/*     */   private volatile boolean jobDone;
/*     */   private Program blurProgram;
/*     */   private ProgramBindings blurBindings;
/*     */   private FloatBuffer blurDirection;
/*     */   private FloatBuffer blurResolution;
/*  66 */   private final Matrix viewMatrixNoTranslation = new Matrix();
/*     */ 
/*     */   
/*     */   public WaterTexture(WorldRender worldRenderer) {
/*  70 */     this.worldRenderer = worldRenderer;
/*     */     
/*  72 */     this.offscreen = new Offscreen();
/*  73 */     this.swapOffscreen = new Offscreen();
/*     */     
/*  75 */     this.pipelineTexture = new Pipeline(null);
/*  76 */     if (GLHelper.useDeferredShading()) {
/*     */       
/*  78 */       this.pipelineTexture.setUseModern(true);
/*  79 */       this.pipelineTexture.setIsReflection(true);
/*     */     } 
/*  81 */     this.queueTextureSky = (Queue)new WaterTextureQueue(2048, true, false);
/*  82 */     this.queueTextureTerrain = (Queue)new WaterTextureQueue(512, false, false);
/*     */     
/*  84 */     this.queueTextureStructures = (Queue)new WaterTextureQueue(8192, false, true);
/*  85 */     this.queueTextureVegetation = (Queue)new WaterTextureQueue(2048, false, true);
/*  86 */     this.queueTextureCaves = (Queue)new WaterTextureQueue(2048, false, true);
/*  87 */     this.queueBlur = new Queue(16, false);
/*  88 */     this.jobToken = -1;
/*  89 */     this.jobDone = false;
/*     */     
/*  91 */     if (GLHelper.useDeferredShading()) {
/*     */       
/*  93 */       MaterialInstance blurMaterial = Material.load("material.gaussblur").instance();
/*  94 */       this.blurProgram = blurMaterial.getProgram();
/*  95 */       if (this.blurProgram != null) {
/*     */         
/*  97 */         this.blurDirection = BufferUtils.createFloatBuffer(2);
/*  98 */         this.blurResolution = BufferUtils.createFloatBuffer(2);
/*  99 */         this.blurBindings = blurMaterial.getProgramBindings();
/* 100 */         this.blurBindings.bindUniformFloat(this.blurProgram.getUniformByName("resolution"), this.blurResolution);
/* 101 */         this.blurBindings.bindUniformFloat(this.blurProgram.getUniformByName("direction"), this.blurDirection);
/*     */       } 
/*     */     } 
/* 104 */     this.pipelineTexture.addQueue(20, this.queueTextureSky);
/* 105 */     this.pipelineTexture.addQueue(25, this.queueTextureTerrain);
/*     */     
/* 107 */     this.pipelineTexture.addQueue(31, this.queueTextureStructures);
/* 108 */     this.pipelineTexture.addQueue(32, this.queueTextureVegetation);
/* 109 */     this.pipelineTexture.addQueue(15, this.queueTextureCaves);
/* 110 */     this.pipelineTexture.addQueue(75, this.queueBlur);
/*     */     
/* 112 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_WORLD_REFLECTION_TEXTURE, Debugs.RENDER_WORLD_REFLECTION_TEXTURE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void render(int newTextureSize, Frustum mainFrustum, Frustum reflectionFrustum, Matrix projectionMatrix, Matrix viewMatrix) {
/* 117 */     if (!mainFrustum.surfaceVisible && !reflectionFrustum.surfaceVisible && !mainFrustum.cavesVisible && !reflectionFrustum.cavesVisible) {
/*     */       return;
/*     */     }
/* 120 */     if (this.jobToken != -1) {
/* 121 */       throw GameCrashedException.forCrash("Water reflection texture job mixup, already running job when render called");
/*     */     }
/*     */     
/* 124 */     if (this.offscreen.getWidth() != newTextureSize) {
/*     */       
/* 126 */       this.offscreen.init(newTextureSize, newTextureSize, true, true, true, false, true);
/* 127 */       this.swapOffscreen.init(newTextureSize, newTextureSize, true, true, true, false, true);
/* 128 */       System.out.println("Water reflection offscreen size " + this.offscreen.getWidth() + "x" + this.offscreen.getHeight());
/*     */     } 
/*     */     
/* 131 */     this.queueTextureSky.setProjectionMatrix(projectionMatrix);
/* 132 */     this.viewMatrixNoTranslation.set(viewMatrix).clearTranslation();
/* 133 */     this.queueTextureSky.setViewMatrix(this.viewMatrixNoTranslation);
/* 134 */     this.queueTextureSky.setFrustum(reflectionFrustum);
/*     */     
/* 136 */     this.queueTextureTerrain.setProjectionMatrix(projectionMatrix);
/* 137 */     this.queueTextureTerrain.setViewMatrix(viewMatrix);
/* 138 */     this.queueTextureTerrain.setFrustum(reflectionFrustum);
/*     */     
/* 140 */     this.queueTextureVegetation.setProjectionMatrix(projectionMatrix);
/* 141 */     this.queueTextureVegetation.setViewMatrix(viewMatrix);
/* 142 */     this.queueTextureVegetation.setFrustum(reflectionFrustum);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     this.queueTextureStructures.setProjectionMatrix(projectionMatrix);
/* 149 */     this.queueTextureStructures.setViewMatrix(viewMatrix);
/* 150 */     this.queueTextureStructures.setFrustum(reflectionFrustum);
/*     */     
/* 152 */     this.queueTextureCaves.setProjectionMatrix(projectionMatrix);
/* 153 */     this.queueTextureCaves.setViewMatrix(viewMatrix);
/* 154 */     this.queueTextureCaves.setFrustum(reflectionFrustum);
/*     */     
/* 156 */     this.jobDone = false;
/* 157 */     this.jobToken = JobManager.getInstance().nextToken();
/* 158 */     JobManager.getInstance().schedule(this.jobToken, this, null, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void finalize(boolean force) {
/* 163 */     if (this.jobToken < 0) {
/*     */       return;
/*     */     }
/* 166 */     if (!force && !this.jobDone) {
/*     */       return;
/*     */     }
/* 169 */     while (!this.jobDone) {
/* 170 */       JobManager.getInstance().yield();
/*     */     }
/* 172 */     this.jobToken = -1;
/*     */     
/* 174 */     Debugs.startAccumulator(Debugs.ACC_RENDER_WORLD_REFLECTION_TEXTURE);
/* 175 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_FLUSH);
/*     */     
/* 177 */     if (this.queueTextureSky.getQueueCount() > 0 || this.queueTextureTerrain.getQueueCount() > 0) {
/*     */       
/* 179 */       this.pipelineTexture.clear(false, true, Color.BLACK, 1.0F);
/* 180 */       this.pipelineTexture.setTarget((Target)this.offscreen);
/* 181 */       this.pipelineTexture.setViewport(0, 0, this.offscreen.getWidth(), this.offscreen.getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 187 */       this.worldRenderer.getTerrainRenderer().patchTerrainPrimitiveTextures(this.queueTextureTerrain);
/*     */       
/* 189 */       StateUniformManager.get().getSunData().rewind();
/* 190 */       ((SurfaceLightManager)this.worldRenderer.getWorld().getLightManager(0)).addSunLight(StateUniformManager.get().getSunData());
/* 191 */       ((SurfaceLightManager)this.worldRenderer.getWorld().getLightManager(0)).fillFogBuffer(StateUniformManager.get().getSunData());
/* 192 */       StateUniformManager.get().getSunData().rewind();
/* 193 */       StateUniformManager.get().bumpSunState();
/*     */       
/* 195 */       this.pipelineTexture.flush();
/*     */ 
/*     */       
/* 198 */       this.queueTextureSky.clear();
/* 199 */       this.queueTextureTerrain.clear();
/*     */       
/* 201 */       this.queueTextureStructures.clear();
/* 202 */       this.queueTextureVegetation.clear();
/* 203 */       this.queueTextureCaves.clear();
/* 204 */       this.queueBlur.clear();
/*     */       
/* 206 */       if (this.worldRenderer.useAdvancedWater()) {
/* 207 */         blurTexture();
/*     */       }
/*     */     } 
/* 210 */     this.queueTextureSky.clear();
/* 211 */     this.queueTextureTerrain.clear();
/*     */     
/* 213 */     this.queueTextureStructures.clear();
/* 214 */     this.queueTextureVegetation.clear();
/* 215 */     this.queueTextureCaves.clear();
/* 216 */     this.queueBlur.clear();
/*     */     
/* 218 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_FLUSH);
/* 219 */     Debugs.stopAccumulator(Debugs.ACC_RENDER_WORLD_REFLECTION_TEXTURE);
/*     */   }
/*     */ 
/*     */   
/*     */   private void swapTexture() {
/* 224 */     Offscreen temp = this.offscreen;
/* 225 */     this.offscreen = this.swapOffscreen;
/* 226 */     this.swapOffscreen = temp;
/*     */   }
/* 228 */   public static Texture tt = null;
/*     */   
/*     */   private void blurTexture() {
/* 231 */     tt = this.offscreen.getTexture();
/* 232 */     int blurStrength = 2;
/*     */     
/* 234 */     Matrix projectionBlur = new Matrix();
/* 235 */     projectionBlur.orthoProjection(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
/* 236 */     this.queueBlur.setProjectionMatrix(projectionBlur);
/* 237 */     this.queueBlur.setViewMatrix(new Matrix());
/*     */     
/* 239 */     for (int i = 0; i < blurStrength; i++) {
/*     */       
/* 241 */       swapTexture();
/* 242 */       this.pipelineTexture.clear(true, true, Color.BLACK, 1.0F);
/* 243 */       this.pipelineTexture.setTarget((Target)this.offscreen);
/* 244 */       this.pipelineTexture.setViewport(0, 0, this.swapOffscreen.getWidth(), this.swapOffscreen.getHeight());
/*     */       
/* 246 */       Primitive p = this.queueBlur.reservePrimitive();
/* 247 */       p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 248 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 249 */       p.num = 2;
/*     */       
/* 251 */       p.program = this.blurProgram;
/* 252 */       p.bindings = this.blurBindings;
/* 253 */       p.texture[0] = this.swapOffscreen.getTexture();
/*     */       
/* 255 */       this.blurResolution.clear();
/* 256 */       this.blurResolution.put(this.swapOffscreen.getWidth());
/* 257 */       this.blurResolution.put(this.swapOffscreen.getHeight());
/*     */       
/* 259 */       this.blurDirection.clear();
/* 260 */       this.blurDirection.put(1.0F);
/* 261 */       this.blurDirection.put(0.0F);
/*     */       
/* 263 */       this.queueBlur.queue(p, null);
/* 264 */       this.pipelineTexture.flush();
/*     */       
/* 266 */       this.queueBlur.clear();
/*     */       
/* 268 */       swapTexture();
/*     */       
/* 270 */       this.pipelineTexture.clear(false, true, Color.BLACK, 1.0F);
/* 271 */       this.pipelineTexture.setTarget((Target)this.offscreen);
/* 272 */       this.pipelineTexture.setViewport(0, 0, this.swapOffscreen.getWidth(), this.swapOffscreen.getHeight());
/*     */       
/* 274 */       p = this.queueBlur.reservePrimitive();
/* 275 */       p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 276 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 277 */       p.num = 2;
/* 278 */       p.program = this.blurProgram;
/* 279 */       p.bindings = this.blurBindings;
/* 280 */       p.texture[0] = this.swapOffscreen.getTexture();
/* 281 */       this.blurResolution.clear();
/* 282 */       this.blurResolution.put(this.swapOffscreen.getWidth());
/* 283 */       this.blurResolution.put(this.swapOffscreen.getHeight());
/*     */       
/* 285 */       this.blurDirection.clear();
/* 286 */       this.blurDirection.put(0.0F);
/* 287 */       this.blurDirection.put(1.0F);
/*     */       
/* 289 */       this.queueBlur.queue(p, null);
/* 290 */       this.pipelineTexture.flush();
/* 291 */       this.queueBlur.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 298 */     Debugs.startAccumulator(Debugs.ACC_RENDER_WORLD_REFLECTION_TEXTURE);
/*     */     
/* 300 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_SKY);
/* 301 */     this.queueTextureSky.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/* 302 */     this.worldRenderer.getSkyRenderer().execute(this.queueTextureSky);
/* 303 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_SKY);
/*     */ 
/*     */     
/* 306 */     if (Options.reflections.value() > 1) {
/*     */ 
/*     */       
/* 309 */       boolean cellsOccluded = false;
/* 310 */       boolean renderTrees = (Options.reflections.value() > 2);
/* 311 */       boolean renderObjects = (Options.reflections.value() > 3);
/*     */       
/* 313 */       CellRenderer cellRenderer = this.worldRenderer.getCellRenderer();
/*     */       
/* 315 */       this.queueTextureTerrain.setPrimaryLightManager(this.worldRenderer.getWorld().getLightManager(0));
/* 316 */       this.queueTextureTerrain.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/*     */       
/* 318 */       Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_TERRAIN);
/* 319 */       this.worldRenderer.getTerrainRenderer().execute(this.queueTextureTerrain);
/* 320 */       Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_TERRAIN);
/*     */ 
/*     */       
/* 323 */       this.queueTextureCaves.setPrimaryLightManager(this.worldRenderer.getWorld().getLightManager(0));
/* 324 */       this.queueTextureCaves.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/*     */       
/* 326 */       Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_CAVES);
/* 327 */       this.worldRenderer.getCaveRenderer().execute(this.queueTextureCaves);
/* 328 */       cellRenderer.rendererCave.execute(this.queueTextureCaves);
/* 329 */       cellRenderer.rendererCaveTransparent.execute(this.queueTextureCaves);
/* 330 */       Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_CAVES);
/*     */       
/* 332 */       if (renderTrees || renderObjects) {
/* 333 */         ColladaAnimationHandler.getInstance().finalizeAnimations();
/*     */       }
/* 335 */       if (renderTrees) {
/*     */         
/* 337 */         this.queueTextureVegetation.setPrimaryLightManager(this.worldRenderer.getWorld().getLightManager(0));
/* 338 */         this.queueTextureVegetation.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/*     */         
/* 340 */         Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_VEGETATION);
/* 341 */         cellRenderer.rendererVegetation.execute(this.queueTextureVegetation);
/* 342 */         Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_VEGETATION);
/*     */       } 
/* 344 */       if (renderObjects) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 349 */         this.queueTextureStructures.setPrimaryLightManager(this.worldRenderer.getWorld().getLightManager(0));
/* 350 */         this.queueTextureStructures.setDefaultFog(Weather.getInstance().getFoginess(), Weather.getInstance().getFogColor());
/*     */ 
/*     */         
/* 353 */         Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_STRUCTURES);
/* 354 */         cellRenderer.rendererStructures.execute(this.queueTextureStructures);
/* 355 */         Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_STRUCTURES);
/*     */         
/* 357 */         Debugs.beginDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_OBJECTS);
/* 358 */         cellRenderer.rendererObjects.execute(this.queueTextureStructures);
/* 359 */         Debugs.endDebugTimer(Debugs.RENDER_WORLD_REFLECTION_TEXTURE_QUEUE_OBJECTS);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 365 */     Debugs.stopAccumulator(Debugs.ACC_RENDER_WORLD_REFLECTION_TEXTURE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Texture getTexture() {
/* 370 */     return this.offscreen.getTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJobComplete(int token) {
/* 376 */     if (token == this.jobToken) {
/* 377 */       this.jobDone = true;
/*     */     } else {
/* 379 */       throw GameCrashedException.forFailure("Unknown job in water callback");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\WaterTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */