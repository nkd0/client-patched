/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.FBO;
/*     */ import com.wurmonline.client.renderer.backend.GBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.backend.UniformBuffer;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.light.LightReference;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.light.SurfaceLightManager;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.renderer.shaders.Uniform;
/*     */ import com.wurmonline.client.renderer.terrain.weather.SkyOcclusion;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeferredRenderer
/*     */ {
/*     */   public static final double DEGS_TO_RADS = 0.017453292519943295D;
/*     */   private GBuffer renderTarget;
/*     */   private FBO fogFbo;
/*     */   private FBO resolveFbo;
/*     */   private Pipeline fogPipeline;
/*     */   private Pipeline resolvePipeline;
/*     */   private Queue fogQueue;
/*     */   private Queue resolveQueue;
/*     */   private Queue resolveQueuePerspective;
/*     */   private FBO depthCache;
/*     */   private MaterialInstance dirLightMaterial;
/*  63 */   private FloatBuffer dirLightInfo = BufferUtil.newFloatBuffer(16);
/*     */   
/*     */   private MaterialInstance pointLightMaterial;
/*  66 */   private List<ProgramBindings> pointLightBindingList = new ArrayList<>();
/*  67 */   private List<ProgramBindings> pointLightBindingUsed = new ArrayList<>();
/*     */   
/*  69 */   private List<FloatBuffer> pointLightInfoList = new ArrayList<>();
/*  70 */   private List<FloatBuffer> pointLightInfoUsed = new ArrayList<>();
/*     */   
/*     */   private MaterialInstance pointLightBatchMaterial;
/*     */   
/*  74 */   private List<FloatBuffer> pointLightBatchInfoList = new ArrayList<>();
/*  75 */   private List<FloatBuffer> pointLightBatchInfoUsed = new ArrayList<>();
/*  76 */   private List<ProgramBindings> pointLightBatchBindingList = new ArrayList<>();
/*  77 */   private List<ProgramBindings> pointLightBatchBindingUsed = new ArrayList<>();
/*     */   
/*     */   private MaterialInstance pointLightInstancedMaterial;
/*     */   
/*  81 */   private List<UniformBuffer> instancedBufferList = new ArrayList<>();
/*  82 */   private List<UniformBuffer> instancedBufferUsed = new ArrayList<>();
/*     */   
/*     */   private Program fogProgram;
/*     */   
/*     */   private ProgramBindings fogBindings;
/*     */   
/*  88 */   private FloatBuffer fogBuffer = BufferUtil.newFloatBuffer(4);
/*     */   
/*  90 */   private FloatBuffer resolutionBuffer = BufferUtil.newFloatBuffer(2);
/*     */   
/*  92 */   private FloatBuffer posBuffer = BufferUtil.newFloatBuffer(4);
/*     */   
/*     */   private World world;
/*     */   
/*     */   private int width;
/*     */   
/*     */   private int height;
/*     */   
/*     */   private Primitive primitiveSphere;
/* 101 */   private Matrix projection = new Matrix();
/*     */ 
/*     */   
/* 104 */   private Matrix invProjView = new Matrix();
/*     */   
/* 106 */   private Matrix skyProjView = new Matrix();
/*     */   
/* 108 */   private Matrix lightMatrix = new Matrix();
/* 109 */   private Matrix mvp = new Matrix();
/*     */   
/*     */   private UniformBuffer activeInstanceBuffer;
/* 112 */   private int lightsInstanced = 0;
/* 113 */   private int maxInstances = GLHelper.getMaxInstances();
/*     */   
/*     */   private FloatBuffer activeBatchBuffer;
/* 116 */   private int lightsBatched = 0;
/* 117 */   private int maxLightsBatched = 16;
/* 118 */   private float batchedLightsSize = 0.0F;
/*     */ 
/*     */   
/*     */   public DeferredRenderer(World world) {
/* 122 */     this.dirLightMaterial = Material.load("material.dirlight").instance();
/* 123 */     ProgramBindings dirLightBindings = this.dirLightMaterial.getProgramBindings(this.dirLightMaterial.getProgram());
/* 124 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex0").getLocation(), 0);
/* 125 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex1").getLocation(), 1);
/* 126 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex2").getLocation(), 2);
/* 127 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex3").getLocation(), 3);
/* 128 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex4").getLocation(), 4);
/* 129 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex5").getLocation(), 5);
/* 130 */     dirLightBindings.bindUniformSampler(this.dirLightMaterial.getProgram().getUniformByName("tex6").getLocation(), 6);
/*     */     
/* 132 */     this.pointLightMaterial = Material.load("material.pointlight").instance();
/* 133 */     this.pointLightBatchMaterial = Material.load("material.pointlight", "#define BATCH_LIGHTS").instance();
/*     */     
/* 135 */     if (GLHelper.useInstancing())
/*     */     {
/* 137 */       this.pointLightInstancedMaterial = Material.load("material.pointlight", "#define USE_INSTANCING").instance();
/*     */     }
/*     */     
/* 140 */     this.fogProgram = Program.load("program.fog");
/*     */     
/* 142 */     this.fogBindings = new ProgramBindings();
/* 143 */     this.fogBindings.bindUniformSampler(this.fogProgram.getUniformByName("tex0").getLocation(), 0);
/* 144 */     this.fogBindings.bindUniformSampler(this.fogProgram.getUniformByName("tex1").getLocation(), 1);
/*     */     
/* 146 */     this.width = WurmClientBase.getGameWindow().getWidth();
/* 147 */     this.height = WurmClientBase.getGameWindow().getHeight();
/*     */     
/* 149 */     this.world = world;
/*     */     
/* 151 */     this.resolutionBuffer = BufferUtil.newFloatBuffer(2);
/* 152 */     this.resolutionBuffer.put(this.width);
/* 153 */     this.resolutionBuffer.put(this.height);
/*     */ 
/*     */     
/* 156 */     int domeSubdivY = 12;
/* 157 */     int domeSubdivX = 12;
/* 158 */     this.primitiveSphere = new Primitive();
/* 159 */     this.primitiveSphere.blendmode = Primitive.BlendMode.ADD;
/* 160 */     this.primitiveSphere.statesort = 1;
/* 161 */     this.primitiveSphere.type = Primitive.Type.TRIANGLESTRIP;
/* 162 */     this.primitiveSphere.num = 310;
/* 163 */     this.primitiveSphere.vertex = VertexBuffer.create(VertexBuffer.Usage.SKY, 312, true, false, false, false, false, 0, 0, true, true);
/* 164 */     this.primitiveSphere.twosided = false;
/* 165 */     FloatBuffer vdata = this.primitiveSphere.vertex.lock();
/* 166 */     for (int y = 0; y < 12; y++) {
/*     */       
/* 168 */       float a1 = (y + 1.0F) / 12.0F;
/* 169 */       float a2 = y / 12.0F;
/*     */       
/* 171 */       float theta1 = (float)((a1 * 180.0F) * 0.017453292519943295D);
/* 172 */       float theta2 = (float)((a2 * 180.0F) * 0.017453292519943295D);
/* 173 */       float stheta1 = (float)Math.sin(theta1);
/* 174 */       float ctheta1 = (float)Math.cos(theta1);
/* 175 */       float stheta2 = (float)Math.sin(theta2);
/* 176 */       float ctheta2 = (float)Math.cos(theta2);
/* 177 */       float distance = 1.0F;
/*     */       
/* 179 */       for (int x = 0; x <= 12; x++) {
/*     */         
/* 181 */         float phi1 = (float)(((x + 0) * 360.0F / 12.0F) * 0.017453292519943295D);
/*     */         
/* 183 */         float x1 = (float)(Math.sin(phi1) * stheta1);
/* 184 */         float y1 = ctheta1;
/* 185 */         float z1 = (float)(Math.cos(phi1) * stheta1);
/*     */         
/* 187 */         float x2 = (float)(Math.sin(phi1) * stheta2);
/* 188 */         float y2 = ctheta2;
/* 189 */         float z2 = (float)(Math.cos(phi1) * stheta2);
/*     */         
/* 191 */         vdata.put(x2 * 1.0F);
/* 192 */         vdata.put(y2 * 1.0F);
/* 193 */         vdata.put(z2 * 1.0F);
/* 194 */         vdata.put(x1 * 1.0F);
/* 195 */         vdata.put(y1 * 1.0F);
/* 196 */         vdata.put(z1 * 1.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 200 */     this.primitiveSphere.vertex.unlock();
/* 201 */     this.primitiveSphere.nolight = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderSphere(Queue queue, float px, float py, float pz, float range) {
/* 206 */     Primitive p = queue.reservePrimitive();
/* 207 */     p.copyFrom(this.primitiveSphere);
/* 208 */     p.nolight = true;
/* 209 */     p.blendmode = Primitive.BlendMode.ADD;
/* 210 */     p.depthwrite = false;
/* 211 */     p.setColor(0.1F, 0.1F, 0.1F, 1.0F);
/* 212 */     Matrix model = new Matrix();
/* 213 */     model.fromTranslationAndNonUniformScale(px - this.world.getRenderOriginX(), py, pz - this.world.getRenderOriginY(), range, range, range);
/* 214 */     queue.queue(p, model);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderSpheres(Queue queue) {
/* 219 */     for (LightReference ref : this.world.getLightManager(0).getLightSources()) {
/*     */       
/* 221 */       if (ref != null) {
/*     */ 
/*     */         
/* 224 */         LightSource source = ref.source;
/* 225 */         Vector4f pos = source.getLightPosition(1.0F);
/* 226 */         int modifier = source.getLightModifier(1.0F);
/* 227 */         Vector4f lightPos = source.getLightPosition(1.0F);
/* 228 */         float size = LightManager.getDeferredSphereRadius(modifier);
/*     */         
/* 230 */         if (queue.getFrustum().sphereInFrustum(lightPos.x, lightPos.z, lightPos.y, size) != 0)
/*     */         {
/*     */           
/* 233 */           renderSphere(queue, pos.x, pos.z, pos.y, size); } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void renderPointLights(Queue queue, Queue queueFlat) {
/* 239 */     this.pointLightBindingList.addAll(this.pointLightBindingUsed);
/* 240 */     this.pointLightBindingUsed.clear();
/*     */     
/* 242 */     this.pointLightInfoList.addAll(this.pointLightInfoUsed);
/* 243 */     this.pointLightInfoUsed.clear();
/*     */     
/* 245 */     this.instancedBufferList.addAll(this.instancedBufferUsed);
/* 246 */     this.instancedBufferUsed.clear();
/*     */     
/* 248 */     this.pointLightBatchBindingList.addAll(this.pointLightBatchBindingUsed);
/* 249 */     this.pointLightBatchBindingUsed.clear();
/*     */     
/* 251 */     this.pointLightBatchInfoList.addAll(this.pointLightBatchInfoUsed);
/* 252 */     this.pointLightBatchInfoUsed.clear();
/*     */     
/* 254 */     for (LightReference ref : this.world.getLightManager(0).getLightSources())
/*     */     {
/* 256 */       tryRenderPointLight(queue, queueFlat, ref);
/*     */     }
/* 258 */     for (LightReference ref : this.world.getLightManager(-1).getLightSources())
/*     */     {
/* 260 */       tryRenderPointLight(queue, queueFlat, ref);
/*     */     }
/*     */     
/* 263 */     if (GLHelper.useInstancing())
/*     */     {
/* 265 */       finalizePointLightInstancing(queue);
/*     */     }
/* 267 */     finalizePointLightBatch(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tryRenderPointLight(Queue queue, Queue queueFlat, LightReference ref) {
/* 272 */     if (ref == null) {
/*     */       return;
/*     */     }
/* 275 */     Vector4f pos = ref.source.getLightPosition(1.0F);
/* 276 */     int modifier = ref.source.getLightModifier(1.0F);
/* 277 */     float size = LightManager.getDeferredSphereRadius(modifier);
/*     */     
/* 279 */     if (Frustum.mainFrustum.sphereInFrustum(pos.x, pos.z, pos.y, size) == 0) {
/*     */       return;
/*     */     }
/* 282 */     float fullDistance = size + 1.0F;
/* 283 */     float dx = this.world.getWorldRenderer().getCameraX() - pos.x;
/* 284 */     float dy = this.world.getWorldRenderer().getCameraY() - pos.z;
/* 285 */     float dz = this.world.getWorldRenderer().getCameraZ() - pos.y;
/*     */     
/* 287 */     if (dx * dx + dy * dy + dz * dz < fullDistance * fullDistance) {
/*     */       
/* 289 */       if (GLHelper.useInstancing()) {
/* 290 */         renderPointLightBatched(queue, ref.source);
/*     */       } else {
/* 292 */         renderPointLightFullscreen(queueFlat, ref.source);
/*     */       }
/*     */     
/*     */     }
/* 296 */     else if (GLHelper.useInstancing()) {
/* 297 */       renderPointLightInstanced(queue, ref.source);
/*     */     } else {
/* 299 */       renderPointLight(queue, ref.source);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderPointLightInstanced(Queue queue, LightSource light) {
/* 305 */     if (this.activeInstanceBuffer == null) {
/*     */       
/* 307 */       if (this.instancedBufferList.size() > 0) {
/*     */         
/* 309 */         this.activeInstanceBuffer = this.instancedBufferList.remove(0);
/*     */       }
/*     */       else {
/*     */         
/* 313 */         this.activeInstanceBuffer = new UniformBuffer(GLHelper.getMaxUBOSize() / 4);
/*     */       } 
/* 315 */       this.instancedBufferUsed.add(this.activeInstanceBuffer);
/* 316 */       this.activeInstanceBuffer.lock();
/* 317 */       this.activeInstanceBuffer.getBuffer().limit(this.activeInstanceBuffer.getBuffer().capacity());
/*     */     } 
/*     */     
/* 320 */     Vector4f pos = light.getLightPosition(1.0F);
/* 321 */     int modifier = light.getLightModifier(1.0F);
/* 322 */     Color color = light.getLightColor(1.0F);
/* 323 */     float size = LightManager.getDeferredSphereRadius(modifier);
/*     */     
/* 325 */     this.lightMatrix.fromTranslationAndNonUniformScale(pos.x - this.world.getRenderOriginX(), pos.z, pos.y - this.world.getRenderOriginY(), size, size, size);
/* 326 */     Matrix.mult(queue.getViewProjectionMatrix(), this.lightMatrix, this.mvp);
/*     */     
/* 328 */     FloatBuffer fb = this.activeInstanceBuffer.getBuffer();
/*     */     
/* 330 */     this.mvp.put(fb);
/*     */     
/* 332 */     fb.put(pos.x - this.world.getRenderOriginX());
/* 333 */     fb.put(pos.z);
/* 334 */     fb.put(pos.y - this.world.getRenderOriginY());
/* 335 */     fb.put(pos.w);
/*     */     
/* 337 */     fb.put(color.r);
/* 338 */     fb.put(color.g);
/* 339 */     fb.put(color.b);
/* 340 */     fb.put(size);
/*     */     
/* 342 */     this.lightsInstanced++;
/* 343 */     if (this.lightsInstanced >= this.maxInstances)
/*     */     {
/* 345 */       finalizePointLightInstancing(queue);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void finalizePointLightInstancing(Queue queue) {
/* 351 */     if (this.activeInstanceBuffer == null) {
/*     */       return;
/*     */     }
/* 354 */     this.activeInstanceBuffer.unlock();
/*     */     
/* 356 */     Primitive p = queue.reservePrimitive();
/* 357 */     p.copyFrom(this.primitiveSphere);
/* 358 */     p.materialInstance = this.pointLightInstancedMaterial;
/* 359 */     p.program = p.materialInstance.getProgram();
/* 360 */     p.bindings = p.materialInstance.getProgramBindings(p.program);
/* 361 */     p.ubo = this.activeInstanceBuffer;
/* 362 */     p.instanceCount = this.lightsInstanced;
/*     */     
/* 364 */     p.texture[0] = this.renderTarget.getDiffuseTexture();
/* 365 */     p.texture[1] = this.renderTarget.getNormalTexture();
/* 366 */     p.texture[2] = this.renderTarget.getDepthTexture();
/* 367 */     p.texture[3] = this.renderTarget.getSSETexture();
/*     */     
/* 369 */     p.blendmode = Primitive.BlendMode.ADD;
/* 370 */     p.depthwrite = false;
/*     */     
/* 372 */     p.bindings.bindUniformFloat(p.program.getUniformByName("resolution"), this.resolutionBuffer);
/* 373 */     p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.posBuffer);
/* 374 */     Uniform puni = p.program.getUniformByName("invProjView");
/* 375 */     ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 376 */     ubf.values = this.invProjView.getBuffer();
/* 377 */     queue.queue(p, null);
/*     */     
/* 379 */     this.activeInstanceBuffer = null;
/* 380 */     this.lightsInstanced = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderPointLightBatched(Queue queue, LightSource light) {
/* 385 */     if (this.activeBatchBuffer == null) {
/*     */       
/* 387 */       if (this.pointLightBatchInfoList.size() > 0) {
/*     */         
/* 389 */         this.activeBatchBuffer = this.pointLightBatchInfoList.remove(0);
/* 390 */         this.activeBatchBuffer.clear();
/*     */       }
/*     */       else {
/*     */         
/* 394 */         this.activeBatchBuffer = BufferUtil.newFloatBuffer(this.maxLightsBatched * 8);
/*     */       } 
/* 396 */       this.pointLightBatchInfoUsed.add(this.activeBatchBuffer);
/*     */     } 
/*     */     
/* 399 */     Vector4f pos = light.getLightPosition(1.0F);
/* 400 */     int modifier = light.getLightModifier(1.0F);
/* 401 */     Color color = light.getLightColor(1.0F);
/* 402 */     float size = LightManager.getDeferredSphereRadius(modifier);
/*     */     
/* 404 */     float dx = this.world.getWorldRenderer().getCameraX() - pos.x;
/* 405 */     float dy = this.world.getWorldRenderer().getCameraY() - pos.z;
/* 406 */     float dz = this.world.getWorldRenderer().getCameraZ() - pos.y;
/* 407 */     this.batchedLightsSize = Math.max(this.batchedLightsSize, 
/* 408 */         (float)Math.sqrt((dx * dx + dy * dy + dz * dz)) + size + 1.0F);
/*     */     
/* 410 */     this.activeBatchBuffer.put(pos.x - this.world.getRenderOriginX());
/* 411 */     this.activeBatchBuffer.put(pos.z);
/* 412 */     this.activeBatchBuffer.put(pos.y - this.world.getRenderOriginY());
/* 413 */     this.activeBatchBuffer.put(pos.w);
/*     */     
/* 415 */     this.activeBatchBuffer.put(color.r);
/* 416 */     this.activeBatchBuffer.put(color.g);
/* 417 */     this.activeBatchBuffer.put(color.b);
/* 418 */     this.activeBatchBuffer.put(size);
/*     */     
/* 420 */     this.lightsBatched++;
/* 421 */     if (this.lightsBatched >= this.maxLightsBatched)
/*     */     {
/* 423 */       finalizePointLightBatch(queue);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void finalizePointLightBatch(Queue queue) {
/* 429 */     if (this.activeBatchBuffer == null || this.lightsBatched == 0) {
/*     */       return;
/*     */     }
/* 432 */     Primitive p = queue.reservePrimitive();
/* 433 */     p.copyFrom(this.primitiveSphere);
/* 434 */     p.materialInstance = this.pointLightBatchMaterial;
/* 435 */     p.program = p.materialInstance.getProgram();
/* 436 */     if (this.pointLightBatchBindingList.size() > 0) {
/*     */       
/* 438 */       p.bindings = this.pointLightBatchBindingList.remove(0);
/*     */     }
/*     */     else {
/*     */       
/* 442 */       p.bindings = new ProgramBindings(p.materialInstance.getProgramBindings(p.program));
/*     */     } 
/* 444 */     this.pointLightBatchBindingUsed.add(p.bindings);
/*     */     
/* 446 */     p.texture[0] = this.renderTarget.getDiffuseTexture();
/* 447 */     p.texture[1] = this.renderTarget.getNormalTexture();
/* 448 */     p.texture[2] = this.renderTarget.getDepthTexture();
/* 449 */     p.texture[3] = this.renderTarget.getSSETexture();
/*     */     
/* 451 */     p.blendmode = Primitive.BlendMode.ADD;
/* 452 */     p.depthtest = Primitive.TestFunc.GREATEREQUAL;
/* 453 */     p.depthwrite = false;
/* 454 */     p.twosided = true;
/*     */     
/* 456 */     p.bindings.bindUniformFloat(p.program.getUniformByName("resolution"), this.resolutionBuffer);
/* 457 */     p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.posBuffer);
/* 458 */     p.bindings.bindUniformFloat(p.program.getUniformByName("lightsInfo"), this.activeBatchBuffer);
/* 459 */     p.bindings.bindUniformInteger(p.program.getUniformByName("numLight").getLocation(), this.lightsBatched);
/* 460 */     Uniform puni = p.program.getUniformByName("invProjView");
/* 461 */     ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 462 */     ubf.values = this.invProjView.getBuffer();
/*     */     
/* 464 */     float size = this.batchedLightsSize;
/* 465 */     this.lightMatrix.fromTranslationAndNonUniformScale(this.world.getPlayerPosX() - this.world.getRenderOriginX(), this.world.getPlayerPosH(), this.world.getPlayerPosY() - this.world.getRenderOriginY(), size, size, size);
/* 466 */     queue.queue(p, this.lightMatrix);
/*     */     
/* 468 */     this.activeBatchBuffer = null;
/* 469 */     this.lightsBatched = 0;
/* 470 */     this.batchedLightsSize = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderPointLight(Queue queue, LightSource light) {
/*     */     FloatBuffer lightBuffer;
/* 476 */     Vector4f pos = light.getLightPosition(1.0F);
/* 477 */     int modifier = light.getLightModifier(1.0F);
/* 478 */     Color color = light.getLightColor(1.0F);
/*     */     
/* 480 */     float size = LightManager.getDeferredSphereRadius(modifier);
/*     */     
/* 482 */     Primitive p = queue.reservePrimitive();
/* 483 */     p.copyFrom(this.primitiveSphere);
/* 484 */     p.nolight = true;
/* 485 */     p.materialInstance = this.pointLightMaterial;
/* 486 */     p.program = p.materialInstance.getProgram();
/*     */     
/* 488 */     if (this.pointLightInfoList.size() > 0) {
/*     */       
/* 490 */       p.bindings = this.pointLightBindingList.remove(0);
/* 491 */       lightBuffer = this.pointLightInfoList.remove(0);
/*     */     }
/*     */     else {
/*     */       
/* 495 */       p.bindings = new ProgramBindings(p.materialInstance.getProgramBindings(p.program));
/* 496 */       p.bindings.bindUniformFloat(p.program.getUniformByName("resolution"), this.resolutionBuffer);
/* 497 */       p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.posBuffer);
/* 498 */       lightBuffer = BufferUtil.newFloatBuffer(8);
/*     */     } 
/* 500 */     this.pointLightBindingUsed.add(p.bindings);
/* 501 */     this.pointLightInfoUsed.add(lightBuffer);
/*     */     
/* 503 */     p.blendmode = Primitive.BlendMode.ADD;
/* 504 */     p.depthwrite = false;
/* 505 */     p.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 506 */     p.alphatest = Primitive.TestFunc.ALWAYS;
/*     */     
/* 508 */     lightBuffer.rewind();
/* 509 */     lightBuffer.put(pos.x - this.world.getRenderOriginX());
/* 510 */     lightBuffer.put(pos.z);
/* 511 */     lightBuffer.put(pos.y - this.world.getRenderOriginY());
/* 512 */     lightBuffer.put(pos.w);
/*     */     
/* 514 */     lightBuffer.put(color.r);
/* 515 */     lightBuffer.put(color.g);
/* 516 */     lightBuffer.put(color.b);
/* 517 */     lightBuffer.put(size);
/*     */     
/* 519 */     p.texture[0] = this.renderTarget.getDiffuseTexture();
/* 520 */     p.texture[1] = this.renderTarget.getNormalTexture();
/* 521 */     p.texture[2] = this.renderTarget.getDepthTexture();
/* 522 */     p.texture[3] = this.renderTarget.getSSETexture();
/*     */     
/* 524 */     p.bindings.bindUniformFloat(p.program.getUniformByName("lightInfo"), lightBuffer);
/* 525 */     Uniform puni = p.program.getUniformByName("invProjView");
/* 526 */     ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 527 */     ubf.values = this.invProjView.getBuffer();
/*     */     
/* 529 */     this.lightMatrix.fromTranslationAndNonUniformScale(pos.x - this.world.getRenderOriginX(), pos.z, pos.y - this.world.getRenderOriginY(), size, size, size);
/*     */     
/* 531 */     queue.queue(p, this.lightMatrix);
/*     */   }
/*     */   
/*     */   public void renderPointLightFullscreen(Queue queue, LightSource light) {
/*     */     FloatBuffer lightBuffer;
/* 536 */     Primitive p = queue.reservePrimitive();
/* 537 */     p.copyFrom(this.primitiveSphere);
/* 538 */     Vector4f pos = light.getLightPosition(1.0F);
/* 539 */     int modifier = light.getLightModifier(1.0F);
/* 540 */     Color color = light.getLightColor(1.0F);
/*     */     
/* 542 */     float size = LightManager.getDeferredSphereRadius(modifier);
/*     */     
/* 544 */     p.nolight = true;
/* 545 */     p.materialInstance = this.pointLightMaterial;
/* 546 */     p.program = p.materialInstance.getProgram();
/*     */ 
/*     */     
/* 549 */     if (this.pointLightBindingList.size() > 0) {
/*     */       
/* 551 */       p.bindings = this.pointLightBindingList.remove(0);
/* 552 */       lightBuffer = this.pointLightInfoList.remove(0);
/*     */     }
/*     */     else {
/*     */       
/* 556 */       p.bindings = new ProgramBindings(p.materialInstance.getProgramBindings(p.program));
/* 557 */       p.bindings.bindUniformFloat(p.program.getUniformByName("resolution"), this.resolutionBuffer);
/* 558 */       p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.posBuffer);
/* 559 */       lightBuffer = BufferUtil.newFloatBuffer(8);
/*     */     } 
/*     */     
/* 562 */     this.pointLightBindingUsed.add(p.bindings);
/* 563 */     this.pointLightInfoUsed.add(lightBuffer);
/*     */     
/* 565 */     p.blendmode = Primitive.BlendMode.ADD;
/* 566 */     p.twosided = false;
/* 567 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 568 */     p.index = null;
/* 569 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 570 */     p.num = 2;
/* 571 */     p.statesort = 0;
/* 572 */     p.depthwrite = false;
/*     */     
/* 574 */     p.materialInstance = this.pointLightMaterial;
/*     */     
/* 576 */     p.depthwrite = false;
/* 577 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 578 */     p.alphatest = Primitive.TestFunc.ALWAYS;
/*     */     
/* 580 */     lightBuffer.rewind();
/* 581 */     lightBuffer.put(pos.x - this.world.getRenderOriginX());
/* 582 */     lightBuffer.put(pos.z);
/* 583 */     lightBuffer.put(pos.y - this.world.getRenderOriginY());
/* 584 */     lightBuffer.put(pos.w);
/*     */     
/* 586 */     lightBuffer.put(color.r);
/* 587 */     lightBuffer.put(color.g);
/* 588 */     lightBuffer.put(color.b);
/* 589 */     lightBuffer.put(size);
/*     */     
/* 591 */     p.texture[0] = this.renderTarget.getDiffuseTexture();
/* 592 */     p.texture[1] = this.renderTarget.getNormalTexture();
/* 593 */     p.texture[2] = this.renderTarget.getDepthTexture();
/* 594 */     p.texture[3] = this.renderTarget.getSSETexture();
/*     */     
/* 596 */     p.bindings.bindUniformFloat(p.program.getUniformByName("lightInfo"), lightBuffer);
/* 597 */     Uniform puni = p.program.getUniformByName("invProjView");
/* 598 */     ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 599 */     ubf.values = this.invProjView.getBuffer();
/* 600 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void performLightingPass() {
/* 605 */     prepareLightingPass();
/*     */     
/* 607 */     this.resolvePipeline.setViewport(0, 0, this.width, this.height);
/* 608 */     this.resolvePipeline.setTarget((Target)this.resolveFbo);
/* 609 */     this.projection.orthoProjection(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
/* 610 */     this.resolveQueue.setProjectionMatrix(this.projection);
/* 611 */     this.resolveQueue.setViewMatrix(null);
/*     */     
/* 613 */     this.fogPipeline.setViewport(0, 0, this.width, this.height);
/* 614 */     this.fogQueue.setProjectionMatrix(this.projection);
/* 615 */     this.fogQueue.setViewMatrix(null);
/*     */     
/* 617 */     this.resolveQueuePerspective.setProjectionMatrix((this.world.getWorldRenderer()).projectionMatrixWorld);
/* 618 */     this.resolveQueuePerspective.setViewMatrix((this.world.getWorldRenderer()).viewMatrixWorldRender);
/* 619 */     this.resolveQueuePerspective.setFrustum(Frustum.mainFrustum);
/*     */     
/* 621 */     Primitive p = this.resolveQueue.reservePrimitive();
/* 622 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 623 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 624 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 625 */     p.num = 2;
/*     */     
/* 627 */     p.texture[0] = this.renderTarget.getDiffuseTexture();
/* 628 */     p.texture[1] = this.renderTarget.getNormalTexture();
/* 629 */     p.texture[2] = this.renderTarget.getDepthTexture();
/* 630 */     p.texture[3] = this.renderTarget.getSSETexture();
/* 631 */     p.texture[4] = this.world.getWorldRenderer().getWorldShadowMap();
/* 632 */     p.texture[5] = BuiltinTexture.getWhite();
/* 633 */     p.texture[6] = SkyOcclusion.getInstance().getTexture();
/*     */     
/* 635 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 636 */     p.depthwrite = false;
/* 637 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     
/* 639 */     p.program = this.dirLightMaterial.getProgram();
/* 640 */     p.bindings = this.dirLightMaterial.getProgramBindings(p.program);
/* 641 */     p.materialInstance = this.dirLightMaterial;
/*     */     
/* 643 */     this.dirLightInfo.rewind();
/* 644 */     ((SurfaceLightManager)this.world.getLightManager(0)).addSunLight(this.dirLightInfo);
/* 645 */     this.dirLightInfo.rewind();
/* 646 */     p.bindings.bindUniformFloat(p.program.getUniformByName("sunLight"), this.dirLightInfo);
/*     */     
/* 648 */     Uniform puni = p.program.getUniformByName("invProjView");
/* 649 */     ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 650 */     ubf.values = this.invProjView.getBuffer();
/*     */     
/* 652 */     puni = p.program.getUniformByName("shadowproj");
/* 653 */     ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 654 */     ubf.values = StateUniformManager.get().getShadowProjectionMatrix();
/*     */     
/* 656 */     puni = p.program.getUniformByName("shadowview");
/* 657 */     ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 658 */     ubf.values = StateUniformManager.get().getShadowViewMatrix();
/*     */     
/* 660 */     p.bindings.bindUniformFloat(p.program.getUniformByName("shadowparams"), StateUniformManager.get().getShadowParams());
/*     */     
/* 662 */     puni = p.program.getUniformByName("skyProjView");
/* 663 */     ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 664 */     ubf.values = this.skyProjView.getBuffer();
/*     */     
/* 666 */     p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.posBuffer);
/*     */     
/* 668 */     this.resolveQueue.queue(p, null);
/*     */     
/* 670 */     renderPointLights(this.resolveQueuePerspective, this.resolveQueue);
/*     */     
/* 672 */     this.resolvePipeline.setTarget((Target)this.resolveFbo);
/* 673 */     this.resolvePipeline.clear(true, false, Color.BLACK, 0.0F);
/* 674 */     this.resolvePipeline.flush();
/*     */     
/* 676 */     this.resolveQueue.clear();
/* 677 */     this.resolveQueuePerspective.clear();
/*     */     
/* 679 */     if (this.depthCache != null) {
/* 680 */       this.resolveFbo.blitTo(this.depthCache);
/*     */     }
/* 682 */     performFog();
/*     */   }
/*     */ 
/*     */   
/*     */   public void performFog() {
/* 687 */     Primitive p = this.fogQueue.reservePrimitive();
/*     */     
/* 689 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 690 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 691 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 692 */     p.num = 2;
/* 693 */     p.nolight = true;
/* 694 */     p.depthwrite = false;
/* 695 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 696 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     
/* 698 */     p.texture[0] = this.resolveFbo.getTexture();
/* 699 */     p.texture[1] = this.renderTarget.getDepthTexture();
/*     */     
/* 701 */     p.program = this.fogProgram;
/* 702 */     p.bindings = this.fogBindings;
/*     */     
/* 704 */     this.fogBuffer.rewind();
/* 705 */     this.world.getLightManager(0).fillFogBuffer(this.fogBuffer);
/*     */     
/* 707 */     this.fogBindings.bindUniformFloat(this.fogProgram.getUniformByName("fog"), this.fogBuffer);
/*     */     
/* 709 */     this.fogBindings.bindUniformFloat(this.fogProgram.getUniformByName("playerpos"), this.posBuffer);
/*     */     
/* 711 */     Uniform puni = this.fogProgram.getUniformByName("invProjView");
/* 712 */     ProgramBindings.UniformBindingFloat ubf = this.fogBindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 713 */     ubf.values = this.invProjView.getBuffer();
/*     */     
/* 715 */     this.fogQueue.queue(p, null);
/*     */     
/* 717 */     this.fogPipeline.clear(true, false, Color.BLACK, 0.0F);
/* 718 */     this.fogPipeline.flush();
/*     */     
/* 720 */     this.fogQueue.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareLightingPass() {
/* 725 */     Matrix.mult(SkyOcclusion.getInstance().getProjection(), SkyOcclusion.getInstance().getView(), this.skyProjView);
/* 726 */     Matrix.mult((this.world.getWorldRenderer()).projectionMatrixWorld, (this.world.getWorldRenderer()).viewMatrixWorldRender, this.invProjView);
/* 727 */     this.invProjView.invert(this.invProjView);
/*     */     
/* 729 */     this.posBuffer.rewind();
/* 730 */     this.posBuffer.put(this.world.getWorldRenderer().getCameraX() - this.world.getRenderOriginX());
/* 731 */     this.posBuffer.put(this.world.getWorldRenderer().getCameraY());
/* 732 */     this.posBuffer.put(this.world.getWorldRenderer().getCameraZ() - this.world.getRenderOriginY());
/*     */     
/* 734 */     StateUniformManager.get().getSunData().rewind();
/* 735 */     ((SurfaceLightManager)this.world.getLightManager(0)).addSunLight(StateUniformManager.get().getSunData());
/* 736 */     ((SurfaceLightManager)this.world.getLightManager(0)).fillFogBuffer(StateUniformManager.get().getSunData());
/* 737 */     StateUniformManager.get().getSunData().rewind();
/* 738 */     StateUniformManager.get().bumpSunState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setSize(int width, int height) {
/* 744 */     if (this.width != width || this.height != height) {
/*     */       
/* 746 */       this.width = width;
/* 747 */       this.height = height;
/* 748 */       sizeChanged();
/* 749 */       return true;
/*     */     } 
/* 751 */     this.width = width;
/* 752 */     this.height = height;
/* 753 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sizeChanged() {
/* 758 */     createRenderTarget();
/*     */     
/* 760 */     this.resolutionBuffer.rewind();
/* 761 */     this.resolutionBuffer.put(this.width);
/* 762 */     this.resolutionBuffer.put(this.height);
/*     */   }
/*     */ 
/*     */   
/*     */   public GBuffer createRenderTarget() {
/* 767 */     if (this.renderTarget != null) {
/*     */       
/* 769 */       this.renderTarget.delete();
/* 770 */       this.resolveFbo.delete();
/* 771 */       this.fogFbo.delete();
/* 772 */       if (this.depthCache != null)
/* 773 */         this.depthCache.delete(); 
/*     */     } 
/* 775 */     this.renderTarget = new GBuffer(this.width, this.height, 0);
/* 776 */     this.renderTarget.init();
/*     */     
/* 778 */     this.resolveFbo = new FBO(this.width, this.height, true, true, false, false, false, 6408, new int[] { 32856 });
/* 779 */     this.resolveFbo.setDepthTexture(this.renderTarget.getDepthTexture());
/* 780 */     this.resolveFbo.init();
/*     */     
/* 782 */     this.fogFbo = new FBO(this.width, this.height, true, true, false, false, false, 6407, new int[] { 32849 });
/* 783 */     this.fogFbo.setDepthTexture(this.renderTarget.getDepthTexture());
/* 784 */     this.fogFbo.init();
/*     */     
/* 786 */     if (this.world.getWorldRenderer().getWaterRenderer() instanceof com.wurmonline.client.renderer.terrain.AdvancedWaterRenderer) {
/*     */       
/* 788 */       this.depthCache = new FBO(this.width, this.height, true, true, false, false, false, 6408, new int[] { 32856 });
/* 789 */       this.depthCache.init();
/*     */     } 
/*     */     
/* 792 */     this.resolvePipeline = new Pipeline((Target)this.resolveFbo);
/* 793 */     this.resolvePipeline.setUseModern(true);
/*     */     
/* 795 */     this.resolvePipeline.timeDebugMergeAndSort = Debugs.RENDER_WORLD_LIGHTING;
/* 796 */     this.resolvePipeline.timeDebugFlush = Debugs.RENDER_WORLD_LIGHTING;
/*     */     
/* 798 */     this.resolveQueue = new Queue(32, true);
/* 799 */     this.resolvePipeline.addQueue(0, this.resolveQueue);
/*     */     
/* 801 */     this.resolveQueuePerspective = new Queue(32, true);
/* 802 */     this.resolvePipeline.addQueue(1, this.resolveQueuePerspective);
/*     */     
/* 804 */     this.fogPipeline = new Pipeline((Target)this.fogFbo);
/* 805 */     this.fogQueue = new Queue(32, true);
/* 806 */     this.fogPipeline.addQueue(0, this.fogQueue);
/*     */     
/* 808 */     return this.renderTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getInvProjView() {
/* 813 */     return this.invProjView;
/*     */   }
/*     */ 
/*     */   
/*     */   public GBuffer getRenderTarget() {
/* 818 */     return this.renderTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   public FBO getPostLightTarget() {
/* 823 */     return this.fogFbo;
/*     */   }
/*     */ 
/*     */   
/*     */   public FBO getCachedTarget() {
/* 828 */     return this.depthCache;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\DeferredRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */