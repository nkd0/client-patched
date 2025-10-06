/*     */ package com.wurmonline.client.renderer.shadow;public class VarianceShadowMap implements JobCompletionCallback { private FBO fbo; private final FBO[] fboBlurred; private final Vector lightDir; private final Vector lightDirIn; private final Vector cameraPos;
/*     */   private final Vector cameraDir;
/*     */   private final Vector halfwayPoint;
/*     */   private final Vector origin;
/*     */   private final Vector viewX;
/*     */   private final Vector viewY;
/*     */   private final Vector viewZ;
/*     */   private final float maxShadowViewDistance;
/*     */   private final float maxShadowWidth;
/*     */   private final float originDistance;
/*     */   private final float maxShadowCastingDistance;
/*     */   private final Matrix orthoProjection;
/*     */   private final Matrix viewMatrix;
/*     */   private final Matrix viewMatrixWorld;
/*     */   private final Matrix projectionDebug;
/*     */   private final Matrix modelMatrixDebug;
/*     */   private final Matrix projectionBlur;
/*     */   private final Program programBlur;
/*     */   private final ProgramBindings bindingsBlur;
/*     */   private final FloatBuffer targetDimBuffer;
/*     */   private final FloatBuffer blurOffsetBuffer;
/*     */   private final Matrix borderModelMatrix;
/*     */   private final Frustum frustum;
/*     */   private final Matrix viewMatrixRot;
/*     */   private final Matrix viewMatrixTrn;
/*     */   private final Matrix viewMatrixRotWorld;
/*     */   private final Matrix viewMatrixTrnWorld;
/*     */   private final Pipeline pipeline;
/*     */   private final Queue queueTerrain;
/*     */   private final Queue queueStructures;
/*     */   private final Queue queueDebug;
/*     */   private final Pipeline[] pipelineBlur;
/*     */   private final Queue[] queueBlur;
/*     */   private final WorldRender worldRenderer;
/*     */   private final boolean supported;
/*     */   private final AtomicInteger numJobs;
/*     */   
/*  38 */   public enum ShadowMapSize { SMALL,
/*  39 */     MEDIUM,
/*  40 */     LARGE,
/*  41 */     HUGE; }
/*     */   
/*     */   public VarianceShadowMap(WorldRender worldRender) {
/*     */     int fboSize;
/*  45 */     this.fboBlurred = new FBO[2];
/*     */     
/*  47 */     this.lightDir = new Vector();
/*  48 */     this.lightDirIn = new Vector();
/*  49 */     this.cameraPos = new Vector();
/*  50 */     this.cameraDir = new Vector();
/*     */     
/*  52 */     this.halfwayPoint = new Vector();
/*  53 */     this.origin = new Vector();
/*     */     
/*  55 */     this.viewX = new Vector();
/*  56 */     this.viewY = new Vector();
/*  57 */     this.viewZ = new Vector();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     this.orthoProjection = new Matrix();
/*  65 */     this.viewMatrix = new Matrix();
/*  66 */     this.viewMatrixWorld = new Matrix();
/*     */     
/*  68 */     this.projectionDebug = new Matrix();
/*  69 */     this.modelMatrixDebug = new Matrix();
/*     */     
/*  71 */     this.projectionBlur = new Matrix();
/*     */ 
/*     */     
/*  74 */     this.targetDimBuffer = BufferUtil.newFloatBuffer(4);
/*  75 */     this.blurOffsetBuffer = BufferUtil.newFloatBuffer(36);
/*     */     
/*  77 */     this.borderModelMatrix = new Matrix();
/*     */     
/*  79 */     this.frustum = new Frustum(false, false, false);
/*     */     
/*  81 */     this.viewMatrixRot = new Matrix();
/*  82 */     this.viewMatrixTrn = new Matrix();
/*     */     
/*  84 */     this.viewMatrixRotWorld = new Matrix();
/*  85 */     this.viewMatrixTrnWorld = new Matrix();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     this.pipelineBlur = new Pipeline[2];
/*  93 */     this.queueBlur = new Queue[2];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     this.numJobs = new AtomicInteger(0);
/*     */ 
/*     */ 
/*     */     
/* 102 */     this.worldRenderer = worldRender;
/*     */     
/* 104 */     ShadowMapSize size = ShadowMapSize.MEDIUM;
/* 105 */     int optionValue = Options.shadowMapSize.value();
/* 106 */     if (optionValue == 0) {
/* 107 */       size = ShadowMapSize.SMALL;
/* 108 */     } else if (optionValue == 2) {
/* 109 */       size = ShadowMapSize.LARGE;
/* 110 */     } else if (optionValue == 3) {
/* 111 */       size = ShadowMapSize.HUGE;
/*     */     } 
/* 113 */     this.queueStructures = new Queue(2048, true);
/* 114 */     this.queueTerrain = new Queue(1024, true);
/*     */     
/* 116 */     this.queueDebug = new Queue(128, false);
/* 117 */     this.projectionDebug.orthoProjection(0.0F, this.worldRenderer.getWorld().getHud().getWidth(), 0.0F, this.worldRenderer.getWorld().getHud().getHeight(), -1.0F, 1.0F);
/* 118 */     this.queueDebug.setProjectionMatrix(this.projectionDebug);
/* 119 */     this.queueDebug.setViewMatrix(null);
/* 120 */     this.worldRenderer.getPipeline().addQueue(81, this.queueDebug);
/*     */     
/* 122 */     this.queueBlur[0] = new Queue(8, false);
/* 123 */     this.queueBlur[1] = new Queue(8, false);
/*     */     
/* 125 */     this.programBlur = Program.load("program.blur");
/* 126 */     this.bindingsBlur = new ProgramBindings();
/* 127 */     this.bindingsBlur.bindUniformFloat(this.programBlur.getUniformByName("targetDim"), this.targetDimBuffer);
/* 128 */     this.bindingsBlur.bindUniformFloat(this.programBlur.getUniformByName("blurOffset"), this.blurOffsetBuffer);
/*     */ 
/*     */     
/* 131 */     if (size == ShadowMapSize.SMALL) {
/*     */       
/* 133 */       fboSize = 512;
/* 134 */       this.maxShadowViewDistance = 75.0F;
/* 135 */       this.maxShadowWidth = 70.0F;
/* 136 */       this.originDistance = 200.0F;
/* 137 */       this.maxShadowCastingDistance = 240.0F;
/*     */     }
/* 139 */     else if (size == ShadowMapSize.MEDIUM) {
/*     */       
/* 141 */       fboSize = 1024;
/* 142 */       this.maxShadowViewDistance = 75.0F;
/* 143 */       this.maxShadowWidth = 70.0F;
/* 144 */       this.originDistance = 200.0F;
/* 145 */       this.maxShadowCastingDistance = 300.0F;
/*     */     }
/* 147 */     else if (size == ShadowMapSize.LARGE) {
/*     */       
/* 149 */       fboSize = 2048;
/* 150 */       this.maxShadowViewDistance = 120.0F;
/* 151 */       this.maxShadowWidth = 120.0F;
/* 152 */       this.originDistance = 200.0F;
/* 153 */       this.maxShadowCastingDistance = 400.0F;
/*     */     }
/*     */     else {
/*     */       
/* 157 */       fboSize = 4096;
/* 158 */       this.maxShadowViewDistance = 200.0F;
/* 159 */       this.maxShadowWidth = 200.0F;
/* 160 */       this.originDistance = 250.0F;
/* 161 */       this.maxShadowCastingDistance = 500.0F;
/*     */     } 
/*     */     
/* 164 */     if (Options.useFBO.disabled()) {
/*     */       
/* 166 */       Log.warn("Shadow map disabled, FBOs are disabled");
/* 167 */       this.supported = false;
/* 168 */       this.pipeline = null;
/*     */       
/*     */       return;
/*     */     } 
/* 172 */     int baseformat = 33319;
/* 173 */     int format = 33324;
/* 174 */     int[] formats = { 33324, 33327, 34843, 34842, 33328, 34837 };
/* 175 */     for (int iformat = 0; this.fbo == null && iformat < formats.length; iformat++) {
/*     */       
/* 177 */       format = formats[iformat];
/* 178 */       baseformat = 33319;
/* 179 */       this.fbo = new FBO(fboSize, fboSize, true, true, false, false, false, baseformat, new int[] { format });
/* 180 */       if (!this.fbo.init()) {
/*     */         
/* 182 */         this.fbo.delete();
/* 183 */         baseformat = 6407;
/* 184 */         this.fbo = new FBO(fboSize, fboSize, true, true, false, false, false, baseformat, new int[] { format });
/* 185 */         if (!this.fbo.init()) {
/*     */           
/* 187 */           this.fbo.delete();
/* 188 */           this.fbo = null;
/*     */         } 
/*     */       } 
/*     */     } 
/* 192 */     if (this.fbo == null) {
/* 193 */       Log.warn("Shadow map disabled, failed to create main buffer");
/* 194 */       this.supported = false;
/* 195 */       this.pipeline = null;
/*     */       
/*     */       return;
/*     */     } 
/* 199 */     this.fboBlurred[0] = new FBO(fboSize / 2, fboSize / 2, false, true, false, false, false, baseformat, new int[] { format });
/* 200 */     if (!this.fboBlurred[0].init()) {
/*     */       
/* 202 */       Log.warn("Shadow map disabled, failed to create blur buffer 0");
/* 203 */       this.fboBlurred[0].delete();
/* 204 */       this.pipeline = null;
/* 205 */       this.supported = false;
/*     */       
/*     */       return;
/*     */     } 
/* 209 */     this.fboBlurred[1] = new FBO(fboSize / 2, fboSize / 2, false, true, false, false, false, baseformat, new int[] { format });
/* 210 */     if (!this.fboBlurred[1].init()) {
/*     */       
/* 212 */       Log.warn("Shadow map disabled, failed to create blur buffer 1");
/* 213 */       this.fboBlurred[1].delete();
/* 214 */       this.pipeline = null;
/* 215 */       this.supported = false;
/*     */       
/*     */       return;
/*     */     } 
/* 219 */     this.supported = true;
/*     */     
/* 221 */     this.pipeline = new Pipeline((Target)this.fbo);
/* 222 */     if (GLHelper.useDeferredShading())
/*     */     {
/* 224 */       this.pipeline.setUseModern(true);
/*     */     }
/* 226 */     this.pipeline.addQueue(30, this.queueStructures);
/* 227 */     this.pipeline.addQueue(10, this.queueTerrain);
/*     */     
/* 229 */     this.pipelineBlur[0] = new Pipeline((Target)this.fboBlurred[0]);
/* 230 */     this.pipelineBlur[0].addQueue(0, this.queueBlur[0]);
/*     */     
/* 232 */     this.pipelineBlur[1] = new Pipeline((Target)this.fboBlurred[1]);
/* 233 */     this.pipelineBlur[1].addQueue(0, this.queueBlur[1]);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSupported() {
/* 238 */     return this.supported;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setDirectionalLight(float x, float y, float z) {
/* 243 */     float hysteres = 0.001F;
/*     */     
/* 245 */     this.lightDirIn.set(-x, y, -z).normalize();
/*     */ 
/*     */     
/* 248 */     float dot = this.lightDir.dot(this.lightDirIn);
/* 249 */     if (dot > 0.999F)
/*     */       return; 
/* 251 */     this.lightDir.set(this.lightDirIn);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setCameraPosition(float x, float y, float z) {
/* 256 */     this.cameraPos.set(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setCameraViewDirection(float x, float y, float z) {
/* 261 */     if (Math.abs(x) + Math.abs(z) > 0.01F) {
/* 262 */       this.cameraDir.set(x, 0.0F, z).normalize();
/*     */     }
/*     */   }
/*     */   
/*     */   private final void calculateProjection() {
/* 267 */     float halfMaxShadowDistance = this.maxShadowViewDistance * 0.5F;
/* 268 */     float halfMaxShadowWidth = this.maxShadowWidth * 0.5F;
/*     */ 
/*     */ 
/*     */     
/* 272 */     this.halfwayPoint.set(this.cameraDir).scale(halfMaxShadowDistance * 0.65F).add(this.cameraPos);
/*     */ 
/*     */ 
/*     */     
/* 276 */     this.origin.set(this.lightDir).scale(-this.originDistance).add(this.halfwayPoint);
/*     */ 
/*     */     
/* 279 */     this.viewX.set(this.cameraDir);
/* 280 */     this.viewZ.set(this.lightDir).negate();
/* 281 */     this.viewY.set(this.viewZ).cross(this.viewX).normalize();
/* 282 */     this.viewX.set(this.viewY).cross(this.viewZ).normalize();
/*     */     
/* 284 */     this.viewMatrixRot.loadIdentity()
/* 285 */       .setAxisX(this.viewX.x(), this.viewY.x(), this.viewZ.x())
/* 286 */       .setAxisY(this.viewX.y(), this.viewY.y(), this.viewZ.y())
/* 287 */       .setAxisZ(this.viewX.z(), this.viewY.z(), this.viewZ.z());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 293 */     this.viewMatrixTrn.loadIdentity().setTranslation(-this.origin.x(), -this.origin.y(), -this.origin.z());
/* 294 */     this.viewMatrixRot.postMultiply(this.viewMatrixTrn);
/* 295 */     this.viewMatrixRot.getMatrix()[15] = 1.0F;
/*     */     
/* 297 */     this.viewMatrix.set(this.viewMatrixRot.getMatrix());
/*     */     
/* 299 */     this.viewMatrixRotWorld.loadIdentity()
/* 300 */       .setAxisX(this.viewX.x(), this.viewY.x(), this.viewZ.x())
/* 301 */       .setAxisY(this.viewX.y(), this.viewY.y(), this.viewZ.y())
/* 302 */       .setAxisZ(this.viewX.z(), this.viewY.z(), this.viewZ.z());
/* 303 */     this.viewMatrixTrnWorld.loadIdentity().setTranslation(-this.origin.x() - this.worldRenderer.getWorld().getRenderOriginX(), -this.origin.y(), -this.origin.z() - this.worldRenderer.getWorld().getRenderOriginY());
/* 304 */     this.viewMatrixRotWorld.postMultiply(this.viewMatrixTrnWorld);
/* 305 */     this.viewMatrixWorld.set(this.viewMatrixRotWorld.getMatrix());
/*     */ 
/*     */     
/* 308 */     this.orthoProjection.orthoProjection(-halfMaxShadowDistance, halfMaxShadowDistance, halfMaxShadowWidth, -halfMaxShadowWidth, -1.0F, -this.originDistance * 2.0F);
/*     */     
/* 310 */     this.frustum.updateFrustum(this.orthoProjection, this.viewMatrixWorld);
/*     */     
/* 312 */     StateUniformManager.get().setShadowParams(this.origin.x(), this.origin.y(), this.origin.z(), this.maxShadowCastingDistance);
/* 313 */     StateUniformManager.get().setShadowViewMatrix(this.viewMatrix);
/* 314 */     StateUniformManager.get().setShadowProjectionMatrix(this.orthoProjection);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void renderShadowMap() {
/* 319 */     calculateProjection();
/*     */     
/* 321 */     this.queueTerrain.clear();
/* 322 */     this.queueStructures.clear();
/* 323 */     this.queueDebug.clear();
/*     */     
/* 325 */     this.pipeline.setViewport(0, 0, this.fbo.getWidth(), this.fbo.getHeight());
/* 326 */     if (this.lightDir.y() < -0.01F) {
/*     */       
/* 328 */       this.pipeline.clear(true, true, Color.WHITE, 1.0F);
/*     */       
/* 330 */       this.queueTerrain.setProjectionMatrix(this.orthoProjection);
/* 331 */       this.queueTerrain.setViewMatrix(this.viewMatrix);
/* 332 */       this.queueTerrain.setFrustum(this.frustum);
/* 333 */       this.queueTerrain.setPrimaryLightManager(null);
/* 334 */       this.queueTerrain.setNoFog();
/* 335 */       this.numJobs.incrementAndGet();
/* 336 */       JobManager.getInstance().schedule((Job)(this.worldRenderer.getTerrainRenderer()).rendererSoftShadows, this.queueTerrain, this);
/*     */       
/* 338 */       this.queueStructures.setProjectionMatrix(this.orthoProjection);
/* 339 */       this.queueStructures.setViewMatrix(this.viewMatrix);
/* 340 */       this.queueStructures.setFrustum(this.frustum);
/* 341 */       this.queueStructures.setPrimaryLightManager(null);
/* 342 */       this.queueStructures.setNoFog();
/* 343 */       this.numJobs.incrementAndGet();
/* 344 */       JobManager.getInstance().schedule((Job)(this.worldRenderer.getCellRenderer()).rendererSoftShadows, this.queueStructures, this);
/*     */     }
/*     */     else {
/*     */       
/* 348 */       this.pipeline.clear(true, true, Color.WHITE, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void finalizeShadowMap() {
/* 354 */     while (this.numJobs.get() > 0) {
/* 355 */       JobManager.getInstance().yield();
/*     */     }
/* 357 */     this.worldRenderer.renderPlayerShadow(this.queueStructures);
/*     */     
/* 359 */     this.pipeline.flush();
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
/*     */   public void blurShadowMap() {
/* 385 */     this.queueBlur[0].clear();
/* 386 */     this.queueBlur[1].clear();
/*     */     
/* 388 */     this.projectionBlur.orthoProjection(0.0F, 1.0F, 1.0F, 0.0F, -1.0F, 1.0F);
/*     */     
/* 390 */     this.queueBlur[0].setProjectionMatrix(this.projectionBlur);
/* 391 */     this.queueBlur[0].setViewMatrix(null);
/* 392 */     this.queueBlur[1].setProjectionMatrix(this.projectionBlur);
/* 393 */     this.queueBlur[1].setViewMatrix(null);
/*     */     
/* 395 */     this.targetDimBuffer.clear();
/* 396 */     this.targetDimBuffer.put(this.fboBlurred[0].getWidth());
/* 397 */     this.targetDimBuffer.put(this.fboBlurred[0].getHeight());
/* 398 */     this.targetDimBuffer.put(1.0F / this.fboBlurred[0].getWidth());
/* 399 */     this.targetDimBuffer.put(1.0F / this.fboBlurred[0].getHeight());
/*     */ 
/*     */     
/* 402 */     float sum = 0.0F;
/* 403 */     float sizeFactor = 1.0F / this.fboBlurred[0].getWidth();
/* 404 */     this.blurOffsetBuffer.clear();
/*     */     
/* 406 */     for (int i = 0; i < 9; i++) {
/*     */       
/* 408 */       this.blurOffsetBuffer.put((i * 2 - 8) / 2.0F * sizeFactor);
/* 409 */       this.blurOffsetBuffer.put(0.0F);
/*     */ 
/*     */       
/* 412 */       float x = (i - 4.0F) / 4.0F;
/* 413 */       float weight = 0.05F + (-(x * x) + 1.0F) / 4.0F;
/*     */ 
/*     */       
/* 416 */       weight = (float)Math.pow(weight * 4.0D, 10.0D);
/*     */       
/* 418 */       this.blurOffsetBuffer.put(weight);
/* 419 */       if (i != 8) {
/* 420 */         this.blurOffsetBuffer.put(0.0F);
/*     */       }
/* 422 */       sum += weight;
/*     */     } 
/*     */     
/* 425 */     this.blurOffsetBuffer.put(1.0F / sum);
/*     */     
/* 427 */     Primitive p = this.queueBlur[0].reservePrimitive();
/* 428 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 429 */     p.texture[0] = this.fbo.getTexture();
/* 430 */     p.texture[1] = null;
/* 431 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 432 */     p.num = 2;
/* 433 */     p.offset = 0;
/* 434 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 435 */     p.vertex = Primitive.staticVertexSquare2D;
/* 436 */     p.index = null;
/* 437 */     p.texturematrix = null;
/* 438 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 439 */     p.clipRect = null;
/* 440 */     p.twosided = true;
/* 441 */     p.program = this.programBlur;
/* 442 */     p.bindings = this.bindingsBlur;
/*     */     
/* 444 */     this.queueBlur[0].queue(p, null);
/*     */     
/* 446 */     this.pipelineBlur[0].setViewport(0, 0, this.fboBlurred[0].getWidth(), this.fboBlurred[0].getHeight());
/* 447 */     this.pipelineBlur[0].flush();
/*     */ 
/*     */     
/* 450 */     sum = 0.0F;
/* 451 */     sizeFactor = 1.0F / this.fboBlurred[0].getHeight();
/* 452 */     this.blurOffsetBuffer.clear();
/*     */     
/* 454 */     for (int j = 0; j < 9; j++) {
/*     */       
/* 456 */       this.blurOffsetBuffer.put(0.0F);
/* 457 */       this.blurOffsetBuffer.put((j * 2 - 8) / 2.0F * sizeFactor);
/*     */ 
/*     */       
/* 460 */       float x = (j - 4.0F) / 4.0F;
/* 461 */       float weight = 0.05F + (-(x * x) + 1.0F) / 4.0F;
/*     */ 
/*     */       
/* 464 */       weight = (float)Math.pow(weight * 4.0D, 10.0D);
/*     */       
/* 466 */       this.blurOffsetBuffer.put(weight);
/* 467 */       if (j != 8) {
/* 468 */         this.blurOffsetBuffer.put(0.0F);
/*     */       }
/* 470 */       sum += weight;
/*     */     } 
/*     */     
/* 473 */     this.blurOffsetBuffer.put(1.0F / sum);
/*     */     
/* 475 */     p = this.queueBlur[1].reservePrimitive();
/* 476 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 477 */     p.texture[0] = this.fboBlurred[0].getTexture();
/* 478 */     p.texture[1] = null;
/* 479 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 480 */     p.num = 2;
/* 481 */     p.offset = 0;
/* 482 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 483 */     p.vertex = Primitive.staticVertexSquare2D;
/* 484 */     p.index = null;
/* 485 */     p.texturematrix = null;
/* 486 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 487 */     p.clipRect = null;
/* 488 */     p.twosided = true;
/* 489 */     p.program = this.programBlur;
/* 490 */     p.bindings = this.bindingsBlur;
/*     */     
/* 492 */     this.queueBlur[1].queue(p, null);
/*     */ 
/*     */     
/* 495 */     float borderWidth = 8.0F;
/* 496 */     p = this.queueBlur[1].reservePrimitive();
/* 497 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 498 */     p.texture[0] = null;
/* 499 */     p.texture[1] = null;
/* 500 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 501 */     p.num = 2;
/* 502 */     p.offset = 0;
/* 503 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 504 */     p.vertex = Primitive.staticVertexSquare2D;
/* 505 */     p.index = null;
/* 506 */     p.texturematrix = null;
/* 507 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 508 */     p.clipRect = null;
/* 509 */     p.twosided = true;
/* 510 */     p.program = this.programBlur;
/* 511 */     p.bindings = this.bindingsBlur;
/*     */     
/* 513 */     this.borderModelMatrix.identity().scaleAndTranslate2D(0.0F, 0.0F, 8.0F / this.fboBlurred[1].getWidth(), 1.0F);
/* 514 */     this.queueBlur[1].queue(p, this.borderModelMatrix);
/*     */     
/* 516 */     p = this.queueBlur[1].reservePrimitive();
/* 517 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 518 */     p.texture[0] = null;
/* 519 */     p.texture[1] = null;
/* 520 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 521 */     p.num = 2;
/* 522 */     p.offset = 0;
/* 523 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 524 */     p.vertex = Primitive.staticVertexSquare2D;
/* 525 */     p.index = null;
/* 526 */     p.texturematrix = null;
/* 527 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 528 */     p.clipRect = null;
/* 529 */     p.twosided = true;
/* 530 */     p.program = this.programBlur;
/* 531 */     p.bindings = this.bindingsBlur;
/*     */     
/* 533 */     this.borderModelMatrix.identity().scaleAndTranslate2D(1.0F, 0.0F, -8.0F / this.fboBlurred[1].getWidth(), 1.0F);
/* 534 */     this.queueBlur[1].queue(p, this.borderModelMatrix);
/*     */     
/* 536 */     p = this.queueBlur[1].reservePrimitive();
/* 537 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 538 */     p.texture[0] = null;
/* 539 */     p.texture[1] = null;
/* 540 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 541 */     p.num = 2;
/* 542 */     p.offset = 0;
/* 543 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 544 */     p.vertex = Primitive.staticVertexSquare2D;
/* 545 */     p.index = null;
/* 546 */     p.texturematrix = null;
/* 547 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 548 */     p.clipRect = null;
/* 549 */     p.twosided = true;
/* 550 */     p.program = this.programBlur;
/* 551 */     p.bindings = this.bindingsBlur;
/*     */     
/* 553 */     this.borderModelMatrix.identity().scaleAndTranslate2D(0.0F, 0.0F, 1.0F, 8.0F / this.fboBlurred[1].getWidth());
/* 554 */     this.queueBlur[1].queue(p, this.borderModelMatrix);
/*     */     
/* 556 */     p = this.queueBlur[1].reservePrimitive();
/* 557 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 558 */     p.texture[0] = null;
/* 559 */     p.texture[1] = null;
/* 560 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 561 */     p.num = 2;
/* 562 */     p.offset = 0;
/* 563 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 564 */     p.vertex = Primitive.staticVertexSquare2D;
/* 565 */     p.index = null;
/* 566 */     p.texturematrix = null;
/* 567 */     p.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 568 */     p.clipRect = null;
/* 569 */     p.twosided = true;
/* 570 */     p.program = this.programBlur;
/* 571 */     p.bindings = this.bindingsBlur;
/*     */     
/* 573 */     this.borderModelMatrix.identity().scaleAndTranslate2D(0.0F, 1.0F, 1.0F, -8.0F / this.fboBlurred[1].getWidth());
/* 574 */     this.queueBlur[1].queue(p, this.borderModelMatrix);
/*     */     
/* 576 */     this.pipelineBlur[1].setViewport(0, 0, this.fboBlurred[1].getWidth(), this.fboBlurred[1].getHeight());
/* 577 */     this.pipelineBlur[1].flush();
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
/*     */   public final Texture getShadowMap() {
/* 603 */     return this.fboBlurred[1].getTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJobComplete(int token) {
/* 609 */     this.numJobs.decrementAndGet();
/*     */   } }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shadow\VarianceShadowMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */