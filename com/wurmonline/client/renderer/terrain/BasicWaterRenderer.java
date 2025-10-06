/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.WorldRender;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Query;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.timing.IRotFloat;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BasicWaterRenderer
/*     */   extends WaterRenderer
/*     */   implements Job
/*     */ {
/*     */   private static final int WORLD_SIZE = 16384;
/*     */   private final WorldRender worldRenderer;
/*  39 */   private final Random random = new Random();
/*     */   
/*     */   private final IFloat xWaterOffs;
/*     */   
/*     */   private final IFloat yWaterOffs;
/*     */   
/*     */   private final IFloat windForce;
/*     */   
/*     */   private final IRotFloat xWindTertiary;
/*     */   
/*     */   private final IRotFloat yWindTertiary;
/*     */   
/*     */   private float xWindPrimary;
/*     */   
/*     */   private float yWindPrimary;
/*     */   
/*     */   private float xWindSecondary;
/*     */   
/*     */   private float yWindSecondary;
/*     */   
/*     */   private final VertexBuffer vbo;
/*     */   
/*     */   private final VertexBuffer vboNear;
/*     */   private final VertexBuffer vboOverlay;
/*     */   private final VertexBuffer vboPlainFan;
/*     */   private final VertexBuffer vboPlainStrip;
/*     */   private int numSubDivs;
/*     */   private int numVerts;
/*     */   private final WaterTexture texture;
/*     */   private final Texture bumpTexture;
/*     */   private final Texture overlayTexture;
/*     */   private final Matrix textureMatrixOverlay;
/*     */   private final Matrix modelOverlay;
/*     */   private final Color colorOverlay;
/*     */   private final RenderState stateOverlay;
/*     */   private final RenderState stateWater;
/*     */   private final MaterialInstance material;
/*     */   private final FloatBuffer eyeCoordBuf;
/*     */   private final FloatBuffer windDirAndForceBuf;
/*     */   private final Vector3f viewPos;
/*     */   private final Color skyColor;
/*     */   private final Query query;
/*     */   private boolean wasReflectionVisible;
/*     */   private boolean rebuildOverlay;
/*     */   private final Color lastColorOverlay;
/*     */   
/*     */   public BasicWaterRenderer(WorldRender worldRenderer) {
/*  86 */     super(worldRenderer);
/*  87 */     this.worldRenderer = worldRenderer;
/*  88 */     this.texture = new WaterTexture(worldRenderer);
/*  89 */     this.query = new Query();
/*     */     
/*  91 */     this.xWindTertiary = new IRotFloat(0.0F);
/*  92 */     this.yWindTertiary = new IRotFloat(0.0F);
/*  93 */     this.xWaterOffs = new IFloat(0.0F);
/*  94 */     this.yWaterOffs = new IFloat(0.0F);
/*  95 */     this.windForce = new IFloat(0.0F);
/*     */     
/*  97 */     this.skyColor = new Color();
/*  98 */     this.viewPos = new Vector3f();
/*     */ 
/*     */     
/* 101 */     this.numSubDivs = 16;
/* 102 */     this.numVerts = (this.numSubDivs + 1) * (this.numSubDivs + 1) * 6;
/*     */ 
/*     */     
/* 105 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, this.numVerts, true, false, false, false, false, 2, 0, false, true);
/* 106 */     FloatBuffer coords = this.vbo.lock();
/*     */     
/* 108 */     float start = -4096.0F;
/* 109 */     float step = 8192.0F / this.numSubDivs;
/*     */     
/* 111 */     float[] uv = { 0.0F, 12.0F };
/*     */     
/* 113 */     for (int y = 0; y < this.numSubDivs + 1; y++) {
/*     */       
/* 115 */       float y0 = -4096.0F + y * step;
/* 116 */       float y1 = y0 + step;
/*     */       
/* 118 */       for (int x = 0; x < this.numSubDivs + 1; x++) {
/*     */         
/* 120 */         float x0 = -4096.0F + x * step;
/* 121 */         float x1 = x0 + step;
/*     */         
/* 123 */         float[] arrayOfFloat = { x0, 0.0F, y0, uv[x % 2], uv[y % 2], x0, 0.0F, y1, uv[x % 2], uv[(y + 1) % 2], x1, 0.0F, y0, uv[(x + 1) % 2], uv[y % 2], x1, 0.0F, y0, uv[(x + 1) % 2], uv[y % 2], x0, 0.0F, y1, uv[x % 2], uv[(y + 1) % 2], x1, 0.0F, y1, uv[(x + 1) % 2], uv[(y + 1) % 2] };
/*     */ 
/*     */ 
/*     */         
/* 127 */         coords.put(arrayOfFloat);
/*     */       } 
/*     */     } 
/* 130 */     this.vbo.unlock();
/*     */     
/* 132 */     this.vboNear = VertexBuffer.create(VertexBuffer.Usage.WATER, 4, true, false, false, false, false, 0, 0, false, true);
/* 133 */     FloatBuffer coordsNear = this.vboNear.lock();
/*     */     
/* 135 */     float d = 512.0F;
/* 136 */     float[] v = { -512.0F, 0.0F, -512.0F, -512.0F, 0.0F, 512.0F, 512.0F, 0.0F, -512.0F, 512.0F, 0.0F, 512.0F };
/*     */     
/* 138 */     coordsNear.put(v);
/*     */     
/* 140 */     this.vboNear.unlock();
/*     */     
/* 142 */     this.vboOverlay = VertexBuffer.create(VertexBuffer.Usage.WATER, 1980, true, false, true, true, false, 2, 0, true, false);
/* 143 */     this.vboPlainFan = VertexBuffer.create(VertexBuffer.Usage.WATER, 10, true, false, true, true, false, 0, 0, true, false);
/* 144 */     this.vboPlainStrip = VertexBuffer.create(VertexBuffer.Usage.WATER, 18, true, false, true, true, false, 0, 0, true, false);
/*     */     
/* 146 */     Material mat = Material.load("material.water");
/* 147 */     if (mat != null) {
/*     */       
/* 149 */       this.eyeCoordBuf = BufferUtil.newFloatBuffer(4);
/* 150 */       this.windDirAndForceBuf = BufferUtil.newFloatBuffer(4);
/*     */       
/* 152 */       this.material = mat.instance();
/* 153 */       this.material.bindUniformSampler("reflectionTex", 0);
/* 154 */       this.material.bindUniformSampler("normalTex", 1);
/* 155 */       this.material.bindUniformFloat("eyeCoord", this.eyeCoordBuf);
/* 156 */       this.material.bindUniformFloat("windDirAndForce", this.windDirAndForceBuf);
/*     */       
/* 158 */       this.bumpTexture = (Texture)ResourceTextureLoader.getTexture("img.bumpmap.wave");
/*     */     }
/*     */     else {
/*     */       
/* 162 */       this.material = null;
/* 163 */       this.eyeCoordBuf = null;
/* 164 */       this.windDirAndForceBuf = null;
/* 165 */       this.bumpTexture = null;
/*     */     } 
/*     */     
/* 168 */     this.overlayTexture = (Texture)ResourceTextureLoader.getTexture("img.texture.terrain.water");
/* 169 */     this.colorOverlay = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/* 170 */     this.modelOverlay = Matrix.createIdentity();
/* 171 */     this.textureMatrixOverlay = Matrix.createIdentity();
/* 172 */     this.stateOverlay = new RenderState();
/* 173 */     this.stateOverlay.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 174 */     this.stateOverlay.depthwrite = false;
/* 175 */     this.stateOverlay.depthtest = Primitive.TestFunc.LESSEQUAL;
/*     */     
/* 177 */     this.stateWater = new RenderState();
/* 178 */     this.stateWater.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 179 */     this.stateWater.depthwrite = false;
/* 180 */     this.stateWater.depthtest = Primitive.TestFunc.LESSEQUAL;
/*     */     
/* 182 */     this.wasReflectionVisible = false;
/*     */     
/* 184 */     this.rebuildOverlay = true;
/* 185 */     this.lastColorOverlay = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void renderReflectionTexture(int textureSize, Frustum mainFrustum, Frustum reflectionFrustum, Matrix projectionMatrix, Matrix viewMatrix) {
/* 190 */     this.texture.render(textureSize, mainFrustum, reflectionFrustum, projectionMatrix, viewMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void finalizeReflectionTexture(boolean force) {
/* 195 */     this.texture.finalize(force);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void preRender() {
/* 200 */     if (!GLHelper.isOcclusionQueryAvailable()) {
/*     */       
/* 202 */       this.wasReflectionVisible = true;
/*     */       
/*     */       return;
/*     */     } 
/* 206 */     if (this.query.isPending()) {
/*     */       
/* 208 */       int samples = this.query.getResult();
/* 209 */       if (this.query.isPending()) {
/*     */         return;
/*     */       }
/* 212 */       if (samples == -1 || samples > 50) {
/* 213 */         this.wasReflectionVisible = true;
/*     */       } else {
/* 215 */         this.wasReflectionVisible = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 222 */     Queue queue = (Queue)arg;
/*     */     
/* 224 */     Debugs.beginDebugTimer(queue.timeDebug);
/*     */     
/* 226 */     queue.clear();
/*     */     
/* 228 */     render(queue, this.worldRenderer.getWorld().getTickFraction(), this.worldRenderer.isWaterVisible());
/*     */     
/* 230 */     Debugs.endDebugTimer(queue.timeDebug);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isReflectionOccluded() {
/* 235 */     return !this.wasReflectionVisible;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float fraction, boolean waterVisible) {
/* 240 */     if (waterVisible) {
/*     */       
/* 242 */       this.viewPos.x = this.worldRenderer.getCameraX() - this.worldRenderer.getRenderOriginX();
/* 243 */       this.viewPos.y = this.worldRenderer.getCameraY();
/* 244 */       this.viewPos.z = this.worldRenderer.getCameraZ() - this.worldRenderer.getRenderOriginY();
/*     */       
/* 246 */       this.modelOverlay.setTranslation(this.viewPos.x, -0.075F, this.viewPos.z);
/*     */ 
/*     */       
/* 249 */       if (this.worldRenderer.useReflections() && this.material != null && this.wasReflectionVisible) {
/*     */         
/* 251 */         this.eyeCoordBuf.put(this.viewPos.x);
/* 252 */         this.eyeCoordBuf.put(this.viewPos.y);
/* 253 */         this.eyeCoordBuf.put(this.viewPos.z);
/* 254 */         this.eyeCoordBuf.put(1.0F);
/* 255 */         this.eyeCoordBuf.rewind();
/*     */         
/* 257 */         this.windDirAndForceBuf.put(this.xWindTertiary.getValue(fraction));
/* 258 */         this.windDirAndForceBuf.put(this.yWindTertiary.getValue(fraction));
/* 259 */         this.windDirAndForceBuf.put(this.windForce.getValue(fraction));
/* 260 */         this.windDirAndForceBuf.put(1.0F);
/* 261 */         this.windDirAndForceBuf.rewind();
/*     */         
/* 263 */         renderGlslWater(queue);
/*     */       }
/*     */       else {
/*     */         
/* 267 */         renderWater(queue, fraction);
/*     */       } 
/*     */ 
/*     */       
/* 271 */       this.colorOverlay.set(this.worldRenderer.getWorld().getLightManager(0).getDiffuseColor());
/* 272 */       this.colorOverlay.a = this.wasReflectionVisible ? 0.3F : 0.4F;
/*     */       
/* 274 */       if (Math.abs(this.lastColorOverlay.r - this.colorOverlay.r) + Math.abs(this.lastColorOverlay.g - this.colorOverlay.g) + Math.abs(this.lastColorOverlay.b - this.colorOverlay.b) + Math.abs(this.lastColorOverlay.a - this.colorOverlay.a) > 0.01F) {
/* 275 */         this.rebuildOverlay = true;
/*     */       }
/* 277 */       renderWaterOverlay(queue, fraction);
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
/*     */   private void renderGlslWater(Queue queue) {
/* 334 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 336 */     prim.type = Primitive.Type.TRIANGLES;
/* 337 */     prim.index = null;
/* 338 */     prim.vertex = this.vbo;
/* 339 */     prim.num = this.vbo.getNumVertex() / 3;
/* 340 */     prim.offset = 0;
/* 341 */     prim.texture[0] = this.texture.getTexture();
/* 342 */     prim.texture[1] = this.bumpTexture;
/* 343 */     prim.texturematrix = null;
/* 344 */     prim.setColor(null);
/* 345 */     prim.copyStateFrom(this.stateWater);
/* 346 */     prim.statesort = 1;
/* 347 */     prim.program = this.material.getProgram();
/* 348 */     prim.bindings = this.material.getProgramBindings(prim.program);
/* 349 */     prim.lightManager = null;
/* 350 */     if (this.worldRenderer.useReflections() && this.material != null) {
/*     */       
/* 352 */       if (!this.query.isPending()) {
/* 353 */         prim.query = this.query;
/*     */       }
/*     */     } else {
/* 356 */       this.wasReflectionVisible = false;
/*     */     } 
/* 358 */     queue.queue(prim, this.modelOverlay);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderWater(Queue queue, float fraction) {
/* 363 */     float radius = 32.0F;
/*     */ 
/*     */     
/* 366 */     FloatBuffer vfan = this.vboPlainFan.lock();
/* 367 */     vfan.put(0.0F); vfan.put(0.0F); vfan.put(0.0F);
/* 368 */     vfan.put(0.0F); vfan.put(1.0F); vfan.put(0.0F);
/* 369 */     vfan.put(1.0F); vfan.put(1.0F); vfan.put(1.0F); vfan.put(0.0F);
/* 370 */     for (int i = 0; i <= 8; i++) {
/*     */       
/* 372 */       double dir = i / 8.0D * Math.PI * 2.0D;
/* 373 */       if (this.worldRenderer.getWorld().getPlayerLayer() >= 0) {
/* 374 */         this.worldRenderer.getWorld().getSky().getSkyColor(this.skyColor, (float)dir, 1.3962634F, false);
/*     */       } else {
/* 376 */         this.skyColor.set(1.0F, 1.0F, 1.0F, 1.0F);
/*     */       } 
/* 378 */       vfan.put((float)Math.sin(dir) * 32.0F); vfan.put(0.0F); vfan.put((float)Math.cos(dir) * 32.0F);
/* 379 */       vfan.put(0.0F); vfan.put(1.0F); vfan.put(0.0F);
/* 380 */       vfan.put(this.skyColor.r); vfan.put(this.skyColor.g); vfan.put(this.skyColor.b); vfan.put(0.25F);
/*     */     } 
/* 382 */     this.vboPlainFan.unlock();
/*     */     
/* 384 */     Primitive pfan = queue.reservePrimitive();
/* 385 */     pfan.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 386 */     pfan.type = Primitive.Type.TRIANGLEFAN;
/* 387 */     pfan.vertex = this.vboPlainFan;
/* 388 */     pfan.index = null;
/* 389 */     pfan.num = 8;
/* 390 */     pfan.texture[0] = null;
/* 391 */     queue.queue(pfan, this.modelOverlay);
/*     */ 
/*     */     
/* 394 */     FloatBuffer vstrip = this.vboPlainStrip.lock();
/* 395 */     for (int j = 0; j <= 8; j++) {
/*     */ 
/*     */       
/* 398 */       double dir = j / 8.0D * Math.PI * 2.0D;
/* 399 */       if (this.worldRenderer.getWorld().getPlayerLayer() >= 0) {
/* 400 */         this.worldRenderer.getWorld().getSky().getSkyColor(this.skyColor, (float)dir, 1.3962634F, false);
/*     */       } else {
/* 402 */         this.skyColor.set(1.0F, 1.0F, 1.0F, 1.0F);
/*     */       } 
/* 404 */       vstrip.put((float)Math.sin(dir) * 32.0F); vstrip.put(0.0F); vstrip.put((float)Math.cos(dir) * 32.0F);
/* 405 */       vstrip.put(0.0F); vstrip.put(1.0F); vstrip.put(0.0F);
/* 406 */       vstrip.put(this.skyColor.r); vstrip.put(this.skyColor.g); vstrip.put(this.skyColor.b); vstrip.put(0.25F);
/*     */       
/* 408 */       vstrip.put((float)Math.sin(dir) * 512.0F * 16.0F); vstrip.put(0.0F); vstrip.put((float)Math.cos(dir) * 512.0F * 16.0F);
/* 409 */       vstrip.put(0.0F); vstrip.put(1.0F); vstrip.put(0.0F);
/* 410 */       vstrip.put(this.skyColor.r); vstrip.put(this.skyColor.g); vstrip.put(this.skyColor.b); vstrip.put(1.0F);
/*     */     } 
/* 412 */     this.vboPlainStrip.unlock();
/*     */     
/* 414 */     Primitive pstrip = queue.reservePrimitive();
/* 415 */     pstrip.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 416 */     pstrip.type = Primitive.Type.TRIANGLESTRIP;
/* 417 */     pstrip.twosided = true;
/* 418 */     pstrip.vertex = this.vboPlainStrip;
/* 419 */     pstrip.index = null;
/* 420 */     pstrip.num = 16;
/* 421 */     pstrip.texture[0] = null;
/* 422 */     if (this.worldRenderer.useReflections() && this.material != null) {
/*     */       
/* 424 */       if (!this.query.isPending()) {
/* 425 */         pstrip.query = this.query;
/*     */       }
/*     */     } else {
/* 428 */       this.wasReflectionVisible = false;
/* 429 */     }  queue.queue(pstrip, this.modelOverlay);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderWaterOverlay(Queue queue, float fraction) {
/* 434 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 436 */     float s = 0.25F;
/* 437 */     this.textureMatrixOverlay.fromTranslationAndNonUniformScale(this.worldRenderer.getPlayerX() / 4.0F + this.xWaterOffs.getValue(fraction) / 10.0F, this.worldRenderer.getPlayerY() / 4.0F + this.yWaterOffs.getValue(fraction) / 10.0F, 0.0F, 0.25F, 0.25F, 1.0F);
/*     */     
/* 439 */     if (this.rebuildOverlay) {
/* 440 */       FloatBuffer coordsOverlay = this.vboOverlay.lock();
/* 441 */       for (int y = -15; y < 15; y++) {
/*     */         
/* 443 */         float x1 = 0.0F, x2 = 0.0F, y1 = 0.0F, y2 = 0.0F, h1 = 0.0F, h2 = 0.0F;
/* 444 */         float a1 = 0.0F, a2 = 0.0F;
/* 445 */         int yy = y;
/* 446 */         if (yy < 0)
/* 447 */           yy = -yy; 
/* 448 */         int yy2 = y + 1;
/* 449 */         if (yy2 < 0)
/* 450 */           yy2 = -yy2; 
/* 451 */         yy *= yy;
/* 452 */         yy2 *= yy2;
/*     */         
/* 454 */         for (int x = -15; x <= 15; x++) {
/*     */           
/* 456 */           int xx = x;
/* 457 */           if (xx < 0)
/* 458 */             xx = -xx; 
/* 459 */           xx *= xx;
/*     */           
/* 461 */           x1 = (x * xx) / 10.0F;
/* 462 */           y1 = (y * yy) / 10.0F;
/* 463 */           h1 = 0.0F;
/*     */           
/* 465 */           x2 = (x * xx) / 10.0F;
/* 466 */           y2 = ((y + 1) * yy2) / 10.0F;
/* 467 */           h2 = 0.0F;
/*     */           
/* 469 */           a1 = (x * x + y * y) / 225.0F; a1 *= a1; a1 = 1.0F - a1; if (a1 < 0.0F) a1 = 0.0F; 
/* 470 */           a2 = (x * x + (y + 1) * (y + 1)) / 225.0F; a2 *= a2; a2 = 1.0F - a2; if (a2 < 0.0F) a2 = 0.0F;
/*     */           
/* 472 */           if (x == -15 && y > -15) {
/* 473 */             coordsOverlay.put(new float[] { x1, h1, y1, 0.0F, 1.0F, 0.0F, this.colorOverlay.r, this.colorOverlay.g, this.colorOverlay.b, this.colorOverlay.a * a1, x1, y1 });
/*     */           }
/* 475 */           coordsOverlay.put(new float[] { x1, h1, y1, 0.0F, 1.0F, 0.0F, this.colorOverlay.r, this.colorOverlay.g, this.colorOverlay.b, this.colorOverlay.a * a1, x1, y1 });
/* 476 */           coordsOverlay.put(new float[] { x2, h2, y2, 0.0F, 1.0F, 0.0F, this.colorOverlay.r, this.colorOverlay.g, this.colorOverlay.b, this.colorOverlay.a * a2, x2, y2 });
/*     */         } 
/*     */         
/* 479 */         if (y < 14)
/* 480 */           coordsOverlay.put(new float[] { x2, h2, y2, 0.0F, 1.0F, 0.0F, this.colorOverlay.r, this.colorOverlay.g, this.colorOverlay.b, this.colorOverlay.a * a2, x2, y2 }); 
/*     */       } 
/* 482 */       this.vboOverlay.unlock();
/*     */       
/* 484 */       this.lastColorOverlay.set(this.colorOverlay);
/* 485 */       this.rebuildOverlay = false;
/*     */     } 
/*     */     
/* 488 */     prim.type = Primitive.Type.TRIANGLESTRIP;
/* 489 */     prim.vertex = this.vboOverlay;
/* 490 */     prim.index = null;
/* 491 */     prim.num = this.vboOverlay.getNumVertex() - 2;
/* 492 */     prim.offset = 0;
/* 493 */     prim.texenv[0] = Primitive.TexEnv.MODULATE;
/* 494 */     prim.texture[0] = this.overlayTexture;
/* 495 */     prim.texture[1] = null;
/* 496 */     prim.texturematrix = this.textureMatrixOverlay;
/* 497 */     prim.setColor(null);
/* 498 */     prim.copyStateFrom(this.stateOverlay);
/* 499 */     prim.statesort = 2;
/* 500 */     prim.program = null;
/* 501 */     prim.lightManager = null;
/*     */     
/* 503 */     queue.queue(prim, this.modelOverlay);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 509 */     this.xWindTertiary.add(this.xWindSecondary * 0.1F);
/* 510 */     this.yWindTertiary.add(this.yWindSecondary * 0.1F);
/*     */ 
/*     */     
/* 513 */     this.xWindSecondary -= this.xWindPrimary * 0.2F;
/* 514 */     this.yWindSecondary -= this.yWindPrimary * 0.2F;
/*     */     
/* 516 */     this.xWindSecondary *= 0.95F;
/* 517 */     this.yWindSecondary *= 0.95F;
/*     */ 
/*     */     
/* 520 */     float pow = (float)(Math.random() * Math.random() * Math.random() * Math.random() * Math.random()) * 2.0F;
/*     */     
/* 522 */     this.xWindPrimary += ((Weather.getInstance()).xWind + (float)this.random.nextGaussian() * 0.4F) * pow;
/* 523 */     this.yWindPrimary += ((Weather.getInstance()).yWind + (float)this.random.nextGaussian() * 0.4F) * pow;
/*     */     
/* 525 */     this.xWindPrimary *= 0.95F;
/* 526 */     this.yWindPrimary *= 0.95F;
/*     */ 
/*     */     
/* 529 */     this.windForce.setValue((Weather.getInstance()).windForce);
/*     */ 
/*     */     
/* 532 */     this.xWaterOffs.add(-(Weather.getInstance()).xWind * 0.1F);
/* 533 */     this.yWaterOffs.add(-(Weather.getInstance()).yWind * 0.1F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWaterLevel(float x, float y) {
/* 539 */     return 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\BasicWaterRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */