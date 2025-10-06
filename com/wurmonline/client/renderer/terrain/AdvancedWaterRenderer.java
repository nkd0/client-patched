/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.WorldRender;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Volume;
/*     */ import com.wurmonline.client.renderer.light.SurfaceLightManager;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.renderer.shaders.Uniform;
/*     */ import com.wurmonline.client.renderer.terrain.weather.SkyOcclusion;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AdvancedWaterRenderer
/*     */   extends WaterRenderer
/*     */ {
/*     */   private MaterialInstance waterMaterial;
/*     */   
/*     */   private class WaterLod
/*     */   {
/*     */     private VertexBuffer vbo;
/*  40 */     private int num = 0;
/*     */     
/*  42 */     private Matrix model = new Matrix();
/*  43 */     private Volume volume = new Volume();
/*     */     
/*  45 */     private float x = 0.0F;
/*  46 */     private float y = 0.0F;
/*  47 */     private float rotation = 0.0F;
/*     */     
/*  49 */     private float minX = 0.0F;
/*  50 */     private float minY = 0.0F;
/*  51 */     private float maxX = 0.0F;
/*  52 */     private float maxY = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     WaterLod(WaterLod original) {
/*  61 */       this.vbo = original.vbo;
/*  62 */       this.num = original.num;
/*     */     }
/*     */ 
/*     */     
/*     */     WaterLod() {}
/*     */   }
/*  68 */   private List<WaterLod> lods = new ArrayList<>();
/*     */   
/*  70 */   private final int WAVE_COUNT = 4;
/*  71 */   private final float[][] waveData = new float[4][4];
/*  72 */   private final FloatBuffer waveData0 = BufferUtil.newFloatBuffer(16);
/*  73 */   private final FloatBuffer waveFade = BufferUtil.newFloatBuffer(4);
/*  74 */   private final FloatBuffer fogBuffer = BufferUtil.newFloatBuffer(4);
/*  75 */   private final FloatBuffer playerpos = BufferUtil.newFloatBuffer(4);
/*  76 */   private final FloatBuffer resolution = BufferUtil.newFloatBuffer(4);
/*  77 */   private final FloatBuffer texScale = BufferUtil.newFloatBuffer(4);
/*  78 */   private final FloatBuffer backScale = BufferUtil.newFloatBuffer(4);
/*  79 */   private final FloatBuffer sunBuffer = BufferUtil.newFloatBuffer(8);
/*     */   
/*     */   private float wavesAmplitude;
/*     */   
/*     */   private WaterTexture texture;
/*  84 */   private Matrix reflectionMatrix = new Matrix();
/*     */   
/*  86 */   private final int QUALITY_LOW = 0;
/*  87 */   private final int QUALITY_MEDIUM = 1;
/*     */   
/*     */   private final int waterQuality;
/*     */   Matrix model;
/*     */   
/*     */   public AdvancedWaterRenderer(WorldRender worldRenderer) {
/*  93 */     super(worldRenderer);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     this.model = new Matrix(); this.texture = new WaterTexture(worldRenderer); switch (Options.waterDetail.value()) { case 0:
/*     */         this.waterQuality = 0; break;
/*     */       default:
/*     */         this.waterQuality = 1; break; }
/* 121 */      generateWaterMesh(); this.waterMaterial = Material.load("material.ocean.modern").instance(); this.waveFade.put(200.0F); this.waveFade.put(400.0F); this.waveFade.put(10.0F); this.waveFade.put(300.0F); } private void generateWaterMesh() { for (WaterLod lod : this.lods) {
/*     */       
/* 123 */       if (lod.vbo != null)
/* 124 */         lod.vbo.delete(); 
/*     */     } 
/* 126 */     this.lods.clear();
/*     */     
/* 128 */     int size = 128;
/*     */     
/* 130 */     if (this.waterQuality == 0) {
/* 131 */       size = 0;
/*     */     }
/* 133 */     int width = size;
/* 134 */     int height = size;
/* 135 */     float step = 2.0F;
/*     */     
/* 137 */     float oStep = step * 8.0F;
/*     */     
/* 139 */     WaterLod mainLod = new WaterLod();
/* 140 */     this.lods.add(mainLod);
/*     */ 
/*     */     
/* 143 */     int tris = (width + 1) * height * 2 + height * 2;
/* 144 */     VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, tris, true, false, false, false, false, 0, 0, false, true);
/* 145 */     mainLod.vbo = vbo;
/*     */     
/* 147 */     FloatBuffer fb = vbo.lock();
/* 148 */     for (int y = 0; y < height; y++) {
/*     */       
/* 150 */       for (int x = 0; x <= width; x++) {
/*     */         
/* 152 */         fb.put(x * step);
/* 153 */         fb.put(0.0F);
/* 154 */         fb.put(y * step);
/*     */         
/* 156 */         fb.put(x * step);
/* 157 */         fb.put(0.0F);
/* 158 */         fb.put(y * step + step);
/*     */         
/* 160 */         if (x == width) {
/*     */ 
/*     */           
/* 163 */           fb.put(x * step);
/* 164 */           fb.put(0.0F);
/* 165 */           fb.put(y * step + step);
/*     */           
/* 167 */           fb.put(0.0F);
/* 168 */           fb.put(0.0F);
/* 169 */           fb.put(y * step + step);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 175 */     mainLod.num = tris - 4;
/* 176 */     vbo.unlock();
/*     */     
/* 178 */     float originX = this.worldRenderer.getCameraX() - this.worldRenderer.getRenderOriginX() - (width / 2) * step;
/* 179 */     float originZ = this.worldRenderer.getCameraZ() - this.worldRenderer.getRenderOriginY() - (height / 2) * step;
/* 180 */     float offX = (float)Math.floor((originX / oStep)) * oStep;
/* 181 */     float offZ = (float)Math.floor((originZ / oStep)) * oStep;
/*     */     
/* 183 */     mainLod.minX = 0.0F;
/* 184 */     mainLod.minY = 0.0F;
/* 185 */     mainLod.maxX = size * step;
/* 186 */     mainLod.maxY = size * step;
/*     */     
/* 188 */     step *= 2.0F;
/* 189 */     width /= 2;
/*     */     
/* 191 */     height = 16;
/*     */     
/* 193 */     float totalWidth = width * step;
/* 194 */     float totalOffset = 0.0F;
/* 195 */     if (this.waterQuality > 0) {
/*     */       
/* 197 */       addLod(offX, offZ, 0.0F, width, height, step);
/*     */       
/* 199 */       totalWidth += height * step * 2.0F;
/* 200 */       totalOffset += height * step;
/* 201 */       step *= 2.0F;
/*     */       
/* 203 */       addLod(offX, offZ, totalOffset, (int)(totalWidth / step), height, step);
/*     */       
/* 205 */       totalWidth += height * step * 2.0F;
/* 206 */       totalOffset += height * step;
/* 207 */       step *= 2.0F;
/*     */       
/* 209 */       addLod(offX, offZ, totalOffset, (int)(totalWidth / step), height, step);
/*     */       
/* 211 */       totalWidth += height * step * 2.0F;
/* 212 */       totalOffset += height * step;
/*     */ 
/*     */       
/* 215 */       step *= 8.0F;
/* 216 */       width /= 8;
/*     */     }
/*     */     else {
/*     */       
/* 220 */       step *= 32.0F;
/* 221 */       width /= 8;
/*     */     } 
/* 223 */     addOuterLod(offX, offZ, totalOffset, (int)(totalWidth / step), step); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addLod(float offX, float offZ, float startPos, int width, int height, float step) {
/* 238 */     WaterLod lod1 = new WaterLod();
/*     */     
/* 240 */     VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, width * 4 + 3 + height * width * 2 + height * 2, true, false, false, false, false, 0, 0, false, true);
/* 241 */     lod1.vbo = vbo;
/*     */     
/* 243 */     FloatBuffer fb = vbo.lock();
/*     */     
/* 245 */     for (int x = 0; x < width; x++) {
/*     */       
/* 247 */       fb.put(x * step);
/* 248 */       fb.put(0.0F);
/* 249 */       fb.put(0.0F);
/*     */       
/* 251 */       fb.put(x * step);
/* 252 */       fb.put(0.0F);
/* 253 */       fb.put(step);
/*     */       
/* 255 */       fb.put(x * step + step * 0.5F);
/* 256 */       fb.put(0.0F);
/* 257 */       fb.put(0.0F);
/*     */       
/* 259 */       fb.put(x * step + step);
/* 260 */       fb.put(0.0F);
/* 261 */       fb.put(step);
/*     */       
/* 263 */       if (x == width - 1) {
/*     */         
/* 265 */         fb.put(x * step + step);
/* 266 */         fb.put(0.0F);
/* 267 */         fb.put(0.0F);
/*     */ 
/*     */         
/* 270 */         fb.put(x * step + step);
/* 271 */         fb.put(0.0F);
/* 272 */         fb.put(0.0F);
/*     */ 
/*     */         
/* 275 */         fb.put(0.0F);
/* 276 */         fb.put(0.0F);
/* 277 */         fb.put(0.0F + step);
/*     */       } 
/*     */     } 
/*     */     
/* 281 */     for (int y = 0; y < height - 1; y++) {
/*     */       
/* 283 */       for (int j = 0; j <= width; j++) {
/*     */         
/* 285 */         fb.put(j * step);
/* 286 */         fb.put(0.0F);
/* 287 */         fb.put(y * step + step);
/*     */         
/* 289 */         fb.put(j * step);
/* 290 */         fb.put(0.0F);
/* 291 */         fb.put(y * step + step + step);
/*     */         
/* 293 */         if (j == width) {
/*     */           
/* 295 */           fb.put(j * step);
/* 296 */           fb.put(0.0F);
/* 297 */           fb.put(y * step + step + step);
/*     */           
/* 299 */           fb.put(0.0F);
/* 300 */           fb.put(0.0F);
/* 301 */           fb.put(y * step + step + step);
/*     */         } 
/*     */       } 
/*     */     } 
/* 305 */     lod1.num = fb.position() / 3 - 2;
/* 306 */     vbo.unlock();
/*     */     
/* 308 */     WaterLod lod2 = new WaterLod();
/* 309 */     int tris = (height + 1) * height * 2 + height * 2;
/* 310 */     vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, tris, true, false, false, false, false, 0, 0, false, true);
/* 311 */     lod2.vbo = vbo;
/*     */     
/* 313 */     fb = vbo.lock();
/* 314 */     for (int i = 0; i < height; i++) {
/*     */       
/* 316 */       for (int j = 0; j <= height; j++) {
/*     */         
/* 318 */         fb.put(j * step);
/* 319 */         fb.put(0.0F);
/* 320 */         fb.put(i * step);
/*     */         
/* 322 */         fb.put(j * step);
/* 323 */         fb.put(0.0F);
/* 324 */         fb.put(i * step + step);
/*     */         
/* 326 */         if (j == height) {
/*     */ 
/*     */           
/* 329 */           fb.put(j * step);
/* 330 */           fb.put(0.0F);
/* 331 */           fb.put(i * step + step);
/*     */           
/* 333 */           fb.put(0.0F);
/* 334 */           fb.put(0.0F);
/* 335 */           fb.put(i * step + step);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 340 */     lod2.num = tris - 4;
/* 341 */     vbo.unlock();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 346 */     lod1.x = -startPos;
/* 347 */     lod1.y = width * step - startPos;
/* 348 */     lod1.rotation = 0.0F;
/*     */     
/* 350 */     lod1.minX = -startPos;
/* 351 */     lod1.minY = -startPos + width * step;
/* 352 */     lod1.maxX = -startPos + width * step;
/* 353 */     lod1.maxY = -startPos + width * step + height * step;
/* 354 */     this.lods.add(lod1);
/*     */     
/* 356 */     lod1 = new WaterLod(lod1);
/*     */     
/* 358 */     lod1.x = -startPos;
/* 359 */     lod1.y = -startPos;
/* 360 */     lod1.rotation = -1.5707964F;
/*     */     
/* 362 */     lod1.minX = -startPos - height * step;
/* 363 */     lod1.minY = -startPos;
/* 364 */     lod1.maxX = -startPos;
/* 365 */     lod1.maxY = -startPos + width * step;
/* 366 */     this.lods.add(lod1);
/*     */     
/* 368 */     lod1 = new WaterLod(lod1);
/* 369 */     lod1.x = step * width - startPos;
/* 370 */     lod1.y = step * width - startPos;
/* 371 */     lod1.rotation = 1.5707964F;
/*     */     
/* 373 */     lod1.minX = -startPos + width * step;
/* 374 */     lod1.minY = -startPos;
/* 375 */     lod1.maxX = -startPos + height * step + width * step;
/* 376 */     lod1.maxY = -startPos + width * step;
/* 377 */     this.lods.add(lod1);
/*     */     
/* 379 */     lod1 = new WaterLod(lod1);
/* 380 */     lod1.x = step * width - startPos;
/* 381 */     lod1.y = -startPos;
/* 382 */     lod1.rotation = 3.1415927F;
/*     */     
/* 384 */     lod1.minX = -startPos;
/* 385 */     lod1.minY = -startPos - height * step;
/* 386 */     lod1.maxX = -startPos + width * step;
/* 387 */     lod1.maxY = -startPos;
/* 388 */     this.lods.add(lod1);
/*     */ 
/*     */ 
/*     */     
/* 392 */     lod2.x = -startPos;
/* 393 */     lod2.y = -startPos;
/* 394 */     lod2.rotation = 3.1415927F;
/*     */     
/* 396 */     lod2.minX = -(height * step) - startPos;
/* 397 */     lod2.minY = -startPos - height * step;
/* 398 */     lod2.maxX = -startPos;
/* 399 */     lod2.maxY = -startPos;
/* 400 */     this.lods.add(lod2);
/*     */ 
/*     */     
/* 403 */     lod2 = new WaterLod(lod2);
/* 404 */     lod2.x = step * width + height * step - startPos;
/* 405 */     lod2.y = -startPos;
/* 406 */     lod2.rotation = 3.1415927F;
/*     */     
/* 408 */     lod2.minX = -(height * step) - startPos + step * width + height * step;
/* 409 */     lod2.minY = -startPos - height * step;
/* 410 */     lod2.maxX = step * width + height * step - startPos;
/* 411 */     lod2.maxY = -startPos;
/* 412 */     this.lods.add(lod2);
/*     */     
/* 414 */     lod2 = new WaterLod(lod2);
/* 415 */     lod2.x = -startPos;
/* 416 */     lod2.y = step * width + height * step - startPos;
/* 417 */     lod2.rotation = 3.1415927F;
/*     */     
/* 419 */     lod2.minX = -(height * step) - startPos;
/* 420 */     lod2.minY = -startPos + step * width;
/* 421 */     lod2.maxX = -startPos;
/* 422 */     lod2.maxY = -startPos + step * width + height * step;
/* 423 */     this.lods.add(lod2);
/*     */     
/* 425 */     lod2 = new WaterLod(lod2);
/* 426 */     lod2.x = step * width + height * step - startPos;
/* 427 */     lod2.y = step * width + height * step - startPos;
/* 428 */     lod2.rotation = 3.1415927F;
/*     */     
/* 430 */     lod2.minX = -startPos - height * step + step * width + height * step;
/* 431 */     lod2.minY = -startPos + step * width;
/* 432 */     lod2.maxX = -startPos + step * width + height * step;
/* 433 */     lod2.maxY = -startPos + step * width + height * step;
/* 434 */     this.lods.add(lod2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addOuterLod(float offX, float offZ, float startPos, int width, float step) {
/* 440 */     int height = (int)((8500.0F - startPos) / step);
/* 441 */     WaterLod lod1 = new WaterLod();
/* 442 */     int tris = (width + 1) * height * 2 + width * 2;
/* 443 */     VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, tris, true, false, false, false, false, 0, 0, false, true);
/* 444 */     lod1.vbo = vbo;
/*     */     
/* 446 */     FloatBuffer fb = vbo.lock();
/* 447 */     for (int y = 0; y < height; y++) {
/*     */       
/* 449 */       for (int x = 0; x <= width; x++) {
/*     */         
/* 451 */         fb.put(x * step);
/* 452 */         fb.put(0.0F);
/* 453 */         fb.put(y * step);
/*     */         
/* 455 */         fb.put(x * step);
/* 456 */         fb.put(0.0F);
/* 457 */         fb.put(y * step + step);
/*     */         
/* 459 */         if (x == height) {
/*     */ 
/*     */           
/* 462 */           fb.put(x * step);
/* 463 */           fb.put(0.0F);
/* 464 */           fb.put(y * step + step);
/*     */           
/* 466 */           fb.put(0.0F);
/* 467 */           fb.put(0.0F);
/* 468 */           fb.put(y * step + step);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 473 */     lod1.num = tris - 4;
/* 474 */     vbo.unlock();
/*     */     
/* 476 */     WaterLod lod2 = new WaterLod();
/* 477 */     tris = (height + 1) * height * 2 + height * 2;
/* 478 */     vbo = VertexBuffer.create(VertexBuffer.Usage.WATER, tris, true, false, false, false, false, 0, 0, false, true);
/* 479 */     lod2.vbo = vbo;
/*     */     
/* 481 */     fb = vbo.lock();
/* 482 */     for (int i = 0; i < height; i++) {
/*     */       
/* 484 */       for (int x = 0; x <= height; x++) {
/*     */         
/* 486 */         fb.put(x * step);
/* 487 */         fb.put(0.0F);
/* 488 */         fb.put(i * step);
/*     */         
/* 490 */         fb.put(x * step);
/* 491 */         fb.put(0.0F);
/* 492 */         fb.put(i * step + step);
/*     */         
/* 494 */         if (x == height) {
/*     */ 
/*     */           
/* 497 */           fb.put(x * step);
/* 498 */           fb.put(0.0F);
/* 499 */           fb.put(i * step + step);
/*     */           
/* 501 */           fb.put(0.0F);
/* 502 */           fb.put(0.0F);
/* 503 */           fb.put(i * step + step);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 508 */     lod2.num = tris - 4;
/* 509 */     vbo.unlock();
/*     */ 
/*     */     
/* 512 */     lod1.x = -startPos;
/* 513 */     lod1.y = width * step - startPos;
/* 514 */     lod1.rotation = 0.0F;
/*     */     
/* 516 */     lod1.minX = -startPos;
/* 517 */     lod1.minY = -startPos + width * step;
/* 518 */     lod1.maxX = -startPos + width * step;
/* 519 */     lod1.maxY = -startPos + width * step + height * step;
/*     */     
/* 521 */     lod1.model.fromTranslationRotation(offX - startPos, 0.0F, offZ + width * step - startPos, 0.0F, 0.0F, 0.0F);
/* 522 */     lod1.volume.set(this.worldRenderer.getRenderOriginX() + offX - startPos, -this.wavesAmplitude, offZ + this.worldRenderer.getRenderOriginY() - startPos + width * step, this.worldRenderer
/* 523 */         .getRenderOriginX() + offX - startPos + width * step, this.wavesAmplitude, offZ + this.worldRenderer.getRenderOriginY() - startPos + width * step + height * step);
/*     */     
/* 525 */     this.lods.add(lod1);
/*     */ 
/*     */     
/* 528 */     lod1 = new WaterLod(lod1);
/* 529 */     lod1.x = step * width - startPos;
/* 530 */     lod1.y = -startPos;
/* 531 */     lod1.rotation = 3.1415927F;
/*     */     
/* 533 */     lod1.minX = -startPos;
/* 534 */     lod1.minY = -startPos - height * step;
/* 535 */     lod1.maxX = -startPos + width * step;
/* 536 */     lod1.maxY = -startPos;
/* 537 */     this.lods.add(lod1);
/*     */ 
/*     */     
/* 540 */     lod1 = new WaterLod(lod1);
/* 541 */     lod1.x = -startPos;
/* 542 */     lod1.y = -startPos;
/* 543 */     lod1.rotation = -1.5707964F;
/*     */     
/* 545 */     lod1.minX = -startPos - height * step;
/* 546 */     lod1.minY = -startPos;
/* 547 */     lod1.maxX = -startPos;
/* 548 */     lod1.maxY = -startPos + width * step;
/* 549 */     this.lods.add(lod1);
/*     */ 
/*     */     
/* 552 */     lod1 = new WaterLod(lod1);
/* 553 */     lod1.x = step * width - startPos;
/* 554 */     lod1.y = step * width - startPos;
/* 555 */     lod1.rotation = 1.5707964F;
/*     */     
/* 557 */     lod1.minX = -startPos - height * step;
/* 558 */     lod1.minY = -startPos;
/* 559 */     lod1.maxX = -startPos + height * step + width * step;
/* 560 */     lod1.maxY = -startPos + width * step;
/* 561 */     this.lods.add(lod1);
/*     */ 
/*     */     
/* 564 */     lod2.x = -startPos;
/* 565 */     lod2.y = -startPos;
/* 566 */     lod2.rotation = 3.1415927F;
/*     */     
/* 568 */     lod2.minX = -startPos - height * step;
/* 569 */     lod2.minY = -startPos - height * step;
/* 570 */     lod2.maxX = -startPos;
/* 571 */     lod2.maxY = -startPos;
/* 572 */     this.lods.add(lod2);
/*     */ 
/*     */     
/* 575 */     lod2 = new WaterLod(lod2);
/* 576 */     lod2.x = step * width + height * step - startPos;
/* 577 */     lod2.y = -startPos;
/* 578 */     lod2.rotation = 3.1415927F;
/*     */     
/* 580 */     lod2.minX = -(height * step) - startPos + step * width + height * step;
/* 581 */     lod2.minY = -startPos - height * step;
/* 582 */     lod2.maxX = step * width + height * step - startPos;
/* 583 */     lod2.maxY = -startPos;
/*     */     
/* 585 */     this.lods.add(lod2);
/*     */     
/* 587 */     lod2 = new WaterLod(lod2);
/* 588 */     lod2.x = -startPos;
/* 589 */     lod2.y = step * width + height * step - startPos;
/* 590 */     lod2.rotation = 3.1415927F;
/*     */     
/* 592 */     lod2.minX = -(height * step) - startPos;
/* 593 */     lod2.minY = -startPos + step * width;
/* 594 */     lod2.maxX = -startPos;
/* 595 */     lod2.maxY = -startPos + step * width + height * step;
/*     */     
/* 597 */     this.lods.add(lod2);
/*     */     
/* 599 */     lod2 = new WaterLod(lod2);
/* 600 */     lod2.x = step * width + height * step - startPos;
/* 601 */     lod2.y = step * width + height * step - startPos;
/* 602 */     lod2.rotation = 3.1415927F;
/*     */     
/* 604 */     lod2.minX = -startPos - height * step + step * width + height * step;
/* 605 */     lod2.minY = -startPos + step * width;
/* 606 */     lod2.maxX = -startPos + step * width + height * step;
/* 607 */     lod2.maxY = -startPos + step * width + height * step;
/*     */     
/* 609 */     this.lods.add(lod2);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateVolumes() {
/* 614 */     float step = 2.0F;
/* 615 */     float oStep = step * 4.0F;
/* 616 */     int size = 128;
/* 617 */     int width = size;
/* 618 */     int height = size;
/* 619 */     float originX = this.worldRenderer.getCameraX() - this.worldRenderer.getRenderOriginX() - (width / 2) * step;
/* 620 */     float originZ = this.worldRenderer.getCameraZ() - this.worldRenderer.getRenderOriginY() - (height / 2) * step;
/* 621 */     float offX = (float)Math.floor((originX / oStep)) * oStep;
/* 622 */     float offZ = (float)Math.floor((originZ / oStep)) * oStep;
/*     */     
/* 624 */     for (WaterLod lod : this.lods) {
/*     */       
/* 626 */       lod.model.fromTranslationRotation(offX + lod.x, 0.0F, offZ + lod.y, 0.0F, lod.rotation, 0.0F);
/*     */       
/* 628 */       lod.volume.set(offX + this.worldRenderer.getRenderOriginX() + lod.minX, -this.wavesAmplitude, offZ + this.worldRenderer.getRenderOriginY() + lod.minY, offX + this.worldRenderer
/* 629 */           .getRenderOriginX() + lod.maxX, this.wavesAmplitude, offZ + this.worldRenderer.getRenderOriginY() + lod.maxY);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void fillWaveData() {
/* 635 */     this.waveData0.clear();
/*     */     
/* 637 */     float xWind = (Weather.getInstance()).xWind;
/* 638 */     float yWind = (Weather.getInstance()).yWind;
/* 639 */     if (xWind == 0.0F && yWind == 0.0F) {
/*     */       
/* 641 */       xWind = 0.1F;
/* 642 */       yWind = 0.1F;
/*     */     } 
/* 644 */     float windLength = (float)Math.sqrt((xWind * xWind + yWind * yWind));
/* 645 */     float windForce = Math.abs((Weather.getInstance()).windForce * 2.0F);
/* 646 */     windForce = Math.max(windForce, 0.3F);
/*     */     
/* 648 */     xWind /= windLength;
/* 649 */     yWind /= windLength;
/*     */     
/* 651 */     this.wavesAmplitude = 0.0F;
/*     */     
/* 653 */     float scale0 = 0.9F * windForce;
/* 654 */     float amplitude = 0.06F * windForce;
/* 655 */     this.waveData[0][0] = -xWind * scale0;
/* 656 */     this.waveData[0][1] = -yWind * scale0;
/* 657 */     this.waveData[0][2] = amplitude;
/* 658 */     this.waveData[0][3] = (Weather.getInstance()).windForce * 4.0F;
/* 659 */     this.wavesAmplitude += amplitude;
/*     */     
/* 661 */     float scale1 = 0.4F;
/* 662 */     amplitude = 0.1F;
/* 663 */     this.waveData[1][0] = -0.4F;
/* 664 */     this.waveData[1][1] = 0.4F;
/* 665 */     this.waveData[1][2] = amplitude;
/* 666 */     this.waveData[1][3] = 1.0F;
/* 667 */     this.wavesAmplitude += amplitude;
/*     */     
/* 669 */     float scale2 = 3.0F;
/* 670 */     amplitude = 0.04F;
/* 671 */     this.waveData[2][0] = 0.6F;
/* 672 */     this.waveData[2][1] = 0.6F;
/* 673 */     this.waveData[2][2] = amplitude;
/* 674 */     this.waveData[2][3] = 0.99F;
/* 675 */     this.wavesAmplitude += amplitude;
/*     */     
/* 677 */     float scale3 = 0.4F;
/* 678 */     amplitude = 0.1F * windForce;
/* 679 */     this.waveData[3][0] = xWind * 0.4F;
/* 680 */     this.waveData[3][1] = yWind * 0.4F;
/* 681 */     this.waveData[3][2] = amplitude;
/* 682 */     this.waveData[3][3] = (Weather.getInstance()).windForce * 3.0F;
/* 683 */     this.wavesAmplitude += amplitude;
/*     */     
/* 685 */     for (int i = 0; i < 4; i++)
/*     */     {
/* 687 */       this.waveData0.put(this.waveData[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderWater(Queue queue) {
/* 693 */     fillWaveData();
/*     */     
/* 695 */     updateVolumes();
/*     */     
/* 697 */     for (WaterLod lod : this.lods) {
/*     */       
/* 699 */       if (!lod.volume.isVisible(queue.getFrustum())) {
/*     */         continue;
/*     */       }
/* 702 */       Primitive p = queue.reservePrimitive();
/* 703 */       p.materialInstance = this.waterMaterial;
/* 704 */       p.program = p.materialInstance.getProgram();
/* 705 */       p.bindings = p.materialInstance.getProgramBindings(p.program);
/* 706 */       this.resolution.clear();
/* 707 */       this.resolution.put(this.worldRenderer.getDeferredRenderer().getPostLightTarget().getWidth());
/* 708 */       this.resolution.put(this.worldRenderer.getDeferredRenderer().getPostLightTarget().getHeight());
/* 709 */       this.resolution.put(1.0F);
/* 710 */       this.resolution.put(1.0F);
/* 711 */       p.bindings.bindUniformFloat(p.program.getUniformByName("resolution"), this.resolution);
/*     */       
/* 713 */       this.playerpos.clear();
/* 714 */       this.playerpos.put(this.worldRenderer.getCameraX() - this.worldRenderer.getRenderOriginX());
/* 715 */       this.playerpos.put(this.worldRenderer.getCameraY());
/* 716 */       this.playerpos.put(this.worldRenderer.getCameraZ() - this.worldRenderer.getRenderOriginY());
/* 717 */       this.playerpos.put(1.0F);
/* 718 */       p.bindings.bindUniformFloat(p.program.getUniformByName("playerpos"), this.playerpos);
/*     */       
/* 720 */       float scal = 0.1F;
/* 721 */       this.texScale.clear();
/* 722 */       this.texScale.put(scal);
/* 723 */       this.texScale.put(1.0F);
/* 724 */       this.texScale.put(0.5F);
/* 725 */       this.texScale.put(3.0F);
/* 726 */       p.bindings.bindUniformFloat(p.program.getUniformByName("texScale"), this.texScale);
/*     */       
/* 728 */       this.waveFade.clear();
/* 729 */       if (this.waterQuality == 0) {
/*     */         
/* 731 */         this.waveFade.put(0.0F);
/* 732 */         this.waveFade.put(0.0F);
/*     */       }
/*     */       else {
/*     */         
/* 736 */         this.waveFade.put(50.0F);
/* 737 */         this.waveFade.put(100.0F);
/*     */       } 
/* 739 */       this.waveFade.put(10.0F);
/* 740 */       this.waveFade.put(300.0F);
/*     */       
/* 742 */       float bscal = 0.001F;
/* 743 */       this.backScale.clear();
/* 744 */       this.backScale.put(bscal);
/* 745 */       this.backScale.put(1.0F);
/* 746 */       this.backScale.put(0.5F);
/* 747 */       this.backScale.put(3.0F);
/* 748 */       p.bindings.bindUniformFloat(p.program.getUniformByName("backScale"), this.backScale);
/*     */       
/* 750 */       p.bindings.bindUniformFloat(p.program.getUniformByName("waveFade"), this.waveFade);
/* 751 */       p.bindings.bindUniformFloat(p.program.getUniformByName("waveData0"), this.waveData0);
/*     */       
/* 753 */       this.fogBuffer.rewind();
/* 754 */       this.worldRenderer.getWorld().getLightManager(0).fillFogBuffer(this.fogBuffer);
/* 755 */       p.bindings.bindUniformFloat(p.program.getUniformByName("fog"), this.fogBuffer);
/*     */       
/* 757 */       ((SurfaceLightManager)this.worldRenderer.getWorld().getLightManager(0)).addSunLightWater(this.sunBuffer);
/* 758 */       p.bindings.bindUniformFloat(p.program.getUniformByName("sunLight"), this.sunBuffer);
/*     */       
/* 760 */       Uniform puni = p.program.getUniformByName("invProjView");
/* 761 */       ProgramBindings.UniformBindingFloat ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 762 */       ubf.values = this.worldRenderer.getDeferredRenderer().getInvProjView().getBuffer();
/*     */       
/* 764 */       puni = p.program.getUniformByName("shadowproj");
/* 765 */       ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 766 */       ubf.values = StateUniformManager.get().getShadowProjectionMatrix();
/*     */       
/* 768 */       puni = p.program.getUniformByName("shadowview");
/* 769 */       ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 770 */       ubf.values = StateUniformManager.get().getShadowViewMatrix();
/*     */       
/* 772 */       p.bindings.bindUniformFloat(p.program.getUniformByName("shadowparams"), StateUniformManager.get().getShadowParams());
/*     */       
/* 774 */       puni = p.program.getUniformByName("reflProj");
/* 775 */       ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 776 */       ubf.values = this.reflectionMatrix.getBuffer();
/*     */       
/* 778 */       Matrix skyProjView = new Matrix();
/* 779 */       Matrix.mult(SkyOcclusion.getInstance().getProjection(), SkyOcclusion.getInstance().getView(), skyProjView);
/*     */       
/* 781 */       puni = p.program.getUniformByName("skyProjView");
/* 782 */       ubf = p.bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 783 */       ubf.values = skyProjView.getBuffer();
/*     */       
/* 785 */       p.bindings.bindUniformSampler(p.program.getUniformByName("tex4").getLocation(), 4);
/* 786 */       p.bindings.bindUniformSampler(p.program.getUniformByName("tex5").getLocation(), 5);
/* 787 */       p.bindings.bindUniformSampler(p.program.getUniformByName("tex6").getLocation(), 6);
/* 788 */       p.bindings.bindUniformSampler(p.program.getUniformByName("tex7").getLocation(), 7);
/*     */       
/* 790 */       p.vertex = lod.vbo;
/* 791 */       p.index = null;
/* 792 */       p.twosided = true;
/* 793 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 794 */       p.num = lod.num;
/* 795 */       p.depthtest = Primitive.TestFunc.LESS;
/* 796 */       p.alphaval = 0.12F;
/*     */       
/* 798 */       Color skyColor = new Color();
/* 799 */       this.worldRenderer.getWorld().getSky().getSkyColor(skyColor, 0.0F, 1.3962634F, false);
/* 800 */       float m = 0.7F;
/* 801 */       skyColor.r *= m * 0.8F;
/* 802 */       skyColor.g *= m * 0.9F;
/* 803 */       skyColor.b *= m * 0.9F;
/* 804 */       p.setColor(skyColor);
/* 805 */       p.depthwrite = true;
/*     */       
/* 807 */       p.texture[0] = this.worldRenderer.getDeferredRenderer().getCachedTarget().getTexture();
/* 808 */       p.texture[1] = this.worldRenderer.getDeferredRenderer().getCachedTarget().getDepthTexture();
/* 809 */       p.texture[2] = (Texture)ResourceTextureLoader.getTexture("img.water.normal.near");
/* 810 */       p.texture[3] = (Texture)ResourceTextureLoader.getTexture("img.water.normal.distant");
/* 811 */       p.texture[4] = (Texture)ResourceTextureLoader.getTexture("img.water.foam");
/* 812 */       p.texture[5] = this.worldRenderer.getWorldShadowMap();
/* 813 */       p.texture[6] = this.texture.getTexture();
/* 814 */       p.texture[7] = SkyOcclusion.getInstance().getTexture();
/*     */       
/* 816 */       queue.queue(p, lod.model);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void renderReflectionTexture(int textureSize, Frustum mainFrustum, Frustum reflectionFrustum, Matrix projectionMatrix, Matrix viewMatrix) {
/* 822 */     Matrix.mult(projectionMatrix, viewMatrix, this.reflectionMatrix);
/*     */     
/* 824 */     this.texture.render(textureSize, mainFrustum, reflectionFrustum, projectionMatrix, viewMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void finalizeReflectionTexture(boolean force) {
/* 829 */     this.texture.finalize(force);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 835 */     Queue queue = (Queue)arg;
/*     */     
/* 837 */     renderWater(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getReflectionTextureSize() {
/* 842 */     return 512;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWaterLevel(float x, float y) {
/* 850 */     if (this.waterQuality == 0)
/* 851 */       return 0.0F; 
/* 852 */     float td = StateUniformManager.get().getTime().get(2);
/*     */     
/* 854 */     float terrain = this.worldRenderer.getWorld().getNearTerrainBuffer().getInterpolatedHeight(x, y);
/* 855 */     float terrainFactor = Math.min(Math.max(-terrain / 100.0F, 0.0F), 1.0F);
/*     */     
/* 857 */     x -= this.worldRenderer.getRenderOriginX();
/* 858 */     y -= this.worldRenderer.getRenderOriginY();
/*     */     
/* 860 */     float result = 0.0F;
/* 861 */     for (int i = 0; i < 4; i++) {
/*     */       
/* 863 */       float theta = this.waveData[i][0] * x + this.waveData[i][1] * y;
/* 864 */       float length = (float)Math.sqrt((this.waveData[i][0] * this.waveData[i][0] + this.waveData[i][1] * this.waveData[i][1]));
/*     */       
/* 866 */       result += (float)Math.sin((theta * length + td * this.waveData[i][3])) * this.waveData[i][2];
/*     */     } 
/* 868 */     return result * terrainFactor + 0.2F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\AdvancedWaterRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */