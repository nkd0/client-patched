/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BatchParticleRenderer
/*     */   extends ParticleRenderer
/*     */ {
/*  27 */   protected final List<CustomParticle> customParticles = new ArrayList<>(256);
/*     */ 
/*     */   
/*     */   static final int MAX_VBO_PARTICLES = 1000;
/*     */   
/*  32 */   private final float[] singleTextureCoords = new float[] { 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F };
/*     */   
/*     */   private ArrayList<VertexBuffer> freeVbos;
/*     */   
/*     */   private ArrayList<VertexBuffer> usedVbos;
/*     */   
/*     */   private VertexBuffer currentVbo;
/*     */   
/*  40 */   private int particleCount = 0;
/*     */ 
/*     */   
/*  43 */   private float[] texCoords = new float[8];
/*  44 */   private float[] vert = new float[3];
/*     */   private final MaterialInstance material;
/*     */   long matrixTime;
/*     */   
/*     */   public BatchParticleRenderer(World world)
/*     */   {
/*  50 */     super(world);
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
/* 199 */     this.matrixTime = 0L; this.freeVbos = new ArrayList<>(); this.usedVbos = new ArrayList<>(); if (GLHelper.useDeferredShading()) { this.material = Material.load("material.simple").instance(); } else { this.material = null; }  } public void execute(Object arg) { Queue[] queue = (Queue[])arg; Queue solidQueue = queue[0]; Queue waterQueue = queue[1]; Queue transparentQueue = queue[2]; if (this.world.getPlayerLayer() != -1 && Options.useNonAlphaParticles.value())
/*     */       renderSolidParticles(solidQueue, waterQueue);  if (Options.useAlphaParticles.value())
/*     */       renderAlphaParticles(transparentQueue);  }
/*     */   private VertexBuffer getNextVbo() { if (this.freeVbos.size() > 0) { this.currentVbo = this.freeVbos.remove(0); this.usedVbos.add(this.currentVbo); return this.currentVbo; }  this.currentVbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4000, true, false, false, true, false, 2, 0, true, true); this.usedVbos.add(this.currentVbo); return this.currentVbo; }
/* 203 */   public void renderAlphaParticles(Queue queue) { float alpha = this.world.getTickFraction();
/*     */     
/* 205 */     if (this.sortedParticles.length < this.alphaParticles.size())
/*     */     {
/* 207 */       this.sortedParticles = new AlphaParticle[this.alphaParticles.size() * 2];
/*     */     }
/*     */     
/* 210 */     float xCam = this.world.getPlayerPosX();
/* 211 */     float yCam = this.world.getPlayerPosY();
/* 212 */     float hCam = this.world.getPlayerPosH();
/* 213 */     int visibleAlphaParticles = 0;
/*     */     
/* 215 */     for (int i = 0; i < this.alphaParticles.size(); i++) {
/*     */       
/* 217 */       AlphaParticle keyframeAlphaParticle = this.alphaParticles.get(i);
/* 218 */       if (keyframeAlphaParticle.isVisible(queue.getFrustum(), alpha)) {
/*     */         
/* 220 */         keyframeAlphaParticle.calcDistance(xCam, yCam, hCam, alpha);
/* 221 */         this.sortedParticles[visibleAlphaParticles++] = keyframeAlphaParticle;
/*     */       } 
/*     */     } 
/* 224 */     Arrays.sort((Object[])this.sortedParticles, 0, visibleAlphaParticles);
/*     */     
/* 226 */     this.particleCount = 0;
/* 227 */     resetVbos();
/*     */ 
/*     */     
/* 230 */     VertexBuffer vb = getNextVbo();
/* 231 */     FloatBuffer v = vb.lock();
/*     */     
/* 233 */     AlphaParticle lastParticle = null;
/* 234 */     for (int j = 0; j < visibleAlphaParticles; j++) {
/*     */       
/* 236 */       AlphaParticle particle = this.sortedParticles[j];
/* 237 */       if ((lastParticle != null && (lastParticle.getTexture() != particle.getTexture() || lastParticle.getBlendMode() != particle.getBlendMode())) || this.particleCount >= 1000) {
/*     */ 
/*     */         
/* 240 */         flushBatch(queue, lastParticle);
/*     */         
/* 242 */         vb = getNextVbo();
/* 243 */         v = vb.lock();
/*     */       } 
/* 245 */       lastParticle = particle;
/* 246 */       this.particleCount++;
/* 247 */       batchAlphaParticle(v, particle);
/*     */     } 
/* 249 */     flushBatch(queue, lastParticle);
/*     */     
/* 251 */     vb = getNextVbo();
/* 252 */     v = vb.lock();
/*     */     
/* 254 */     CustomParticle lastCParticle = null;
/* 255 */     for (int k = 0; k < this.customParticles.size(); k++) {
/*     */       
/* 257 */       CustomParticle particle = this.customParticles.get(k);
/* 258 */       if (particle.isAlive() && particle.isVisible()) {
/*     */         
/* 260 */         if ((lastCParticle != null && (lastCParticle.getTexture() != particle.getTexture() || lastCParticle.getBlendMode() != particle.getBlendMode())) || this.particleCount >= 1000) {
/*     */ 
/*     */           
/* 263 */           flushCustomBatch(queue, lastCParticle);
/*     */           
/* 265 */           vb = getNextVbo();
/* 266 */           v = vb.lock();
/*     */         } 
/* 268 */         lastCParticle = particle;
/* 269 */         this.particleCount++;
/* 270 */         batchCustomParticle(v, this.customParticles.get(k));
/*     */       } 
/* 272 */     }  flushCustomBatch(queue, lastCParticle); }
/*     */   private void resetVbos() { this.freeVbos.addAll(this.usedVbos); this.usedVbos.clear(); this.currentVbo = null; }
/*     */   private void flushBatch(Queue queue, AlphaParticle particle) { this.currentVbo.unlock(); if (this.currentVbo == null || particle == null || particle.getTexture() == null)
/*     */       return;  Primitive p = queue.reservePrimitive(); p.vertex = this.currentVbo; p.twosided = true; p.texture[0] = (Texture)particle.getTexture(); p.setColor(Color.WHITE); p.nolight = true; p.program = null; p.index = null; p.depthwrite = false; if (particle.getBlendMode() == 1) { p.blendmode = Primitive.BlendMode.ALPHAADD; p.lightManager = null; p.nofog = true; } else if (particle.getBlendMode() == 2) { p.blendmode = Primitive.BlendMode.INVERT; } else { p.blendmode = Primitive.BlendMode.ALPHABLEND; p.nofog = true; }
/*     */      p.nofog = false; p.type = Primitive.Type.QUADS; p.num = this.particleCount; if (this.material != null) { p.materialInstance = this.material; p.program = p.materialInstance.getProgram(); p.bindings = p.materialInstance.getProgramBindings(); }
/* 277 */      queue.queue(p, Matrix.identityMatrix); this.particleCount = 0; } private void batchAlphaParticle(FloatBuffer v, AlphaParticle particle) { float alpha = this.world.getTickFraction();
/*     */     
/* 279 */     float x = particle.getXValue(alpha) - this.world.getRenderOriginX();
/* 280 */     float y = particle.getHValue(alpha);
/* 281 */     float z = particle.getYValue(alpha) - this.world.getRenderOriginY();
/*     */     
/* 283 */     boolean xFlip = particle.getXFlip();
/*     */     
/* 285 */     float brightness = 1.0F;
/*     */     
/* 287 */     if (particle.getBlendMode() == 0)
/*     */     {
/* 289 */       if (particle.getLayer() >= 0) {
/*     */         
/* 291 */         float dayBr = Math.max(0.2F, 1.0F * this.world.getSky().getDayFactor());
/* 292 */         float cloudBr = Math.max(0.4F, 1.0F - Weather.getInstance().getCloudiness());
/*     */         
/* 294 */         brightness = Math.max(0.2F, dayBr * cloudBr);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 299 */         brightness = 0.2F;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 305 */     float sMod = 1.0F;
/* 306 */     if (particle.hasTexCoords()) {
/*     */       
/* 308 */       this.texCoords = particle.getTexCoord();
/* 309 */       sMod = 1.5F;
/*     */     } else {
/*     */       
/* 312 */       this.texCoords = this.singleTextureCoords;
/* 313 */     }  this.vert[0] = 0.5F; this.vert[1] = 0.5F;
/* 314 */     billboardParticle(particle.getSize().getValue(alpha) / sMod, Frustum.mainFrustum.modelviewMatrix, x, y, z, this.vert);
/*     */ 
/*     */     
/* 317 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/* 318 */     v.put(particle.getR().getValue(alpha) * brightness);
/* 319 */     v.put(particle.getG().getValue(alpha) * brightness);
/* 320 */     v.put(particle.getB().getValue(alpha) * brightness);
/* 321 */     v.put(particle.getA().getValue(alpha));
/* 322 */     v.put(xFlip ? (1.0F - this.texCoords[0]) : this.texCoords[0]); v.put(this.texCoords[1]);
/*     */     
/* 324 */     this.vert[0] = -0.5F; this.vert[1] = 0.5F;
/* 325 */     billboardParticle(particle.getSize().getValue(alpha) / sMod, Frustum.mainFrustum.modelviewMatrix, x, y, z, this.vert);
/*     */ 
/*     */     
/* 328 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/*     */     
/* 330 */     v.put(particle.getR().getValue(alpha) * brightness);
/* 331 */     v.put(particle.getG().getValue(alpha) * brightness);
/* 332 */     v.put(particle.getB().getValue(alpha) * brightness);
/* 333 */     v.put(particle.getA().getValue(alpha));
/* 334 */     v.put(xFlip ? (1.0F - this.texCoords[2]) : this.texCoords[2]); v.put(this.texCoords[3]);
/*     */     
/* 336 */     this.vert[0] = -0.5F; this.vert[1] = -0.5F;
/* 337 */     billboardParticle(particle.getSize().getValue(alpha) / sMod, Frustum.mainFrustum.modelviewMatrix, x, y, z, this.vert);
/*     */ 
/*     */     
/* 340 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/*     */     
/* 342 */     v.put(particle.getR().getValue(alpha) * brightness);
/* 343 */     v.put(particle.getG().getValue(alpha) * brightness);
/* 344 */     v.put(particle.getB().getValue(alpha) * brightness);
/* 345 */     v.put(particle.getA().getValue(alpha));
/* 346 */     v.put(xFlip ? (1.0F - this.texCoords[4]) : this.texCoords[4]); v.put(this.texCoords[5]);
/*     */ 
/*     */     
/* 349 */     this.vert[0] = 0.5F; this.vert[1] = -0.5F;
/* 350 */     billboardParticle(particle.getSize().getValue(alpha) / sMod, Frustum.mainFrustum.modelviewMatrix, x, y, z, this.vert);
/*     */ 
/*     */     
/* 353 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/*     */     
/* 355 */     v.put(particle.getR().getValue(alpha) * brightness);
/* 356 */     v.put(particle.getG().getValue(alpha) * brightness);
/* 357 */     v.put(particle.getB().getValue(alpha) * brightness);
/* 358 */     v.put(particle.getA().getValue(alpha));
/* 359 */     v.put(xFlip ? (1.0F - this.texCoords[6]) : this.texCoords[6]); v.put(this.texCoords[7]); }
/*     */ 
/*     */ 
/*     */   
/*     */   private void batchCustomParticle(FloatBuffer v, CustomParticle particle) {
/* 364 */     float br = particle.getBrightness();
/* 365 */     float r = particle.getR() * br;
/* 366 */     float g = particle.getG() * br;
/* 367 */     float b = particle.getB() * br;
/*     */     
/* 369 */     this.texCoords = particle.getTexCoords();
/*     */     
/* 371 */     Matrix pMat = particle.getMatrix();
/*     */     
/* 373 */     this.vert[0] = 0.5F; this.vert[1] = 0.5F; this.vert[2] = 0.0F;
/*     */     
/* 375 */     transformVert(this.vert, pMat);
/*     */     
/* 377 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/* 378 */     v.put(r);
/* 379 */     v.put(b);
/* 380 */     v.put(g);
/* 381 */     v.put(particle.getA());
/* 382 */     v.put(this.texCoords[0]); v.put(this.texCoords[1]);
/*     */     
/* 384 */     this.vert[0] = -0.5F; this.vert[1] = 0.5F; this.vert[2] = 0.0F;
/* 385 */     transformVert(this.vert, pMat);
/*     */     
/* 387 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/* 388 */     v.put(r);
/* 389 */     v.put(b);
/* 390 */     v.put(g);
/* 391 */     v.put(particle.getA());
/* 392 */     v.put(this.texCoords[2]); v.put(this.texCoords[3]);
/*     */     
/* 394 */     this.vert[0] = -0.5F; this.vert[1] = -0.5F; this.vert[2] = 0.0F;
/* 395 */     transformVert(this.vert, pMat);
/*     */     
/* 397 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/* 398 */     v.put(r);
/* 399 */     v.put(b);
/* 400 */     v.put(g);
/* 401 */     v.put(particle.getA());
/* 402 */     v.put(this.texCoords[4]); v.put(this.texCoords[5]);
/*     */     
/* 404 */     this.vert[0] = 0.5F; this.vert[1] = -0.5F; this.vert[2] = 0.0F;
/* 405 */     transformVert(this.vert, pMat);
/*     */     
/* 407 */     v.put(this.vert[0]); v.put(this.vert[1]); v.put(this.vert[2]);
/* 408 */     v.put(r);
/* 409 */     v.put(b);
/* 410 */     v.put(g);
/* 411 */     v.put(particle.getA());
/* 412 */     v.put(this.texCoords[6]); v.put(this.texCoords[7]); } private void flushCustomBatch(Queue queue, CustomParticle particle) { this.currentVbo.unlock(); if (this.currentVbo == null || particle == null || particle.getTexture() == null)
/*     */       return;  Primitive p = queue.reservePrimitive(); p.vertex = this.currentVbo; p.twosided = true; p.texture[0] = (Texture)particle.getTexture(); p.setColor(Color.WHITE); p.nolight = true; p.program = null; p.index = null; p.depthwrite = false; p.depthtest = Primitive.TestFunc.LESSEQUAL; if (particle.getBlendMode() == 1) { p.blendmode = Primitive.BlendMode.ALPHAADD; p.lightManager = null; p.nofog = true; }
/*     */     else if (particle.getBlendMode() == 2) { p.blendmode = Primitive.BlendMode.INVERT; }
/*     */     else
/*     */     { p.blendmode = Primitive.BlendMode.ALPHABLEND; p.nofog = true; }
/*     */      if (this.material != null) {
/*     */       p.materialInstance = this.material; p.program = p.materialInstance.getProgram(); p.bindings = p.materialInstance.getProgramBindings();
/*     */     }  p.nofog = false; p.type = Primitive.Type.QUADS; p.num = this.particleCount; queue.queue(p, Matrix.identityMatrix); this.particleCount = 0; }
/* 420 */   private void billboardParticle(float size, float[] view, float partX, float partY, float partZ, float[] vert) { float tx = vert[0], ty = vert[1];
/* 421 */     vert[0] = partX + view[0] * tx * size + view[1] * ty * size;
/*     */ 
/*     */     
/* 424 */     vert[1] = partY + view[4] * tx * size + view[5] * ty * size;
/*     */ 
/*     */     
/* 427 */     vert[2] = partZ + view[8] * tx * size + view[9] * ty * size; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void transformVert(float[] vert, Matrix matrix) {
/* 434 */     float tx = vert[0], ty = vert[1], tz = vert[2];
/* 435 */     vert[0] = matrix._m00() * tx + matrix._m10() * ty + matrix._m20() * tz + matrix._m30() * 1.0F - this.world.getRenderOriginX();
/* 436 */     vert[1] = matrix._m01() * tx + matrix._m11() * ty + matrix._m21() * tz + matrix._m31() * 1.0F;
/* 437 */     vert[2] = matrix._m02() * tx + matrix._m12() * ty + matrix._m22() * tz + matrix._m32() * 1.0F - this.world.getRenderOriginY();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addCustomParticle(CustomParticle customParticle) {
/* 442 */     this.customParticles.add(customParticle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeCustomParticle(CustomParticle customParticle) {
/* 447 */     this.customParticles.remove(customParticle);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\BatchParticleRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */