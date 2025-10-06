/*     */ package com.wurmonline.client.renderer.terrain.decorator;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Volume;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.light.VolumeLightManager;
/*     */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.decorators.TileDecorator;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class DecorationChunk
/*     */ {
/*  31 */   private int xTilePosition = -999;
/*  32 */   private int yTilePosition = -999;
/*     */   
/*     */   private final World world;
/*  35 */   private VertexBuffer vbo = null;
/*     */ 
/*     */   
/*     */   private static final int MAX_SPRITES;
/*     */ 
/*     */   
/*     */   private static boolean useShaders = false;
/*     */ 
/*     */   
/*     */   private static boolean triedShaders = false;
/*     */ 
/*     */   
/*     */   private boolean forceUpdateSprites = false;
/*     */ 
/*     */   
/*  50 */   private int spriteCount = 0;
/*  51 */   private int lastSpriteCount = 0;
/*     */   
/*     */   private final DecoratorSprite[] sprites;
/*     */   private final Volume volume;
/*     */   private final DecorationLeanBuffer spriteLeanBuffer;
/*  56 */   private String textureName = null;
/*  57 */   private Texture texture = null;
/*     */   
/*     */   private MaterialInstance material;
/*     */   
/*     */   private MaterialInstance materialDeferred;
/*     */   
/*     */   private final VolumeLightManager lightManager;
/*     */   
/*     */   private static final RenderState renderState;
/*     */ 
/*     */   
/*     */   static {
/*  69 */     float spr = (Options.tileDecorations.value() + 0.6F) / 4.6F;
/*  70 */     MAX_SPRITES = (int)(spr * spr * 256.0F);
/*     */     
/*  72 */     renderState = new RenderState();
/*  73 */     if (GLHelper.useDeferredShading()) {
/*  74 */       renderState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     } else {
/*  76 */       renderState.blendmode = Primitive.BlendMode.ALPHABLEND;
/*  77 */     }  renderState.alphatest = Primitive.TestFunc.GREATER;
/*  78 */     renderState.alphaval = 0.25F;
/*  79 */     renderState.depthwrite = true;
/*  80 */     renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/*  81 */     renderState.twosided = true;
/*     */   }
/*     */ 
/*     */   
/*     */   DecorationChunk(World theworld) {
/*  86 */     if (!triedShaders) {
/*     */       
/*  88 */       useShaders = !Options.useGLSL.disabled();
/*  89 */       triedShaders = true;
/*     */     } 
/*     */     
/*  92 */     if (useShaders) {
/*     */       
/*  94 */       Material materialSource = Material.load("material.mesh.grass");
/*  95 */       this.material = (materialSource != null) ? materialSource.instance() : null;
/*  96 */       if (this.material == null)
/*  97 */         useShaders = false; 
/*  98 */       if (GLHelper.useDeferredShading()) {
/*     */         
/* 100 */         materialSource = Material.load("material.gbuffer.grass");
/* 101 */         this.materialDeferred = (materialSource != null) ? materialSource.instance() : null;
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     this.sprites = new DecoratorSprite[MAX_SPRITES];
/* 131 */     this.volume = new Volume();
/*     */     
/* 133 */     this.world = theworld;
/* 134 */     this.spriteLeanBuffer = this.world.getGrassLeanBuffer();
/* 135 */     this.spriteCount = 0;
/* 136 */     this.lastSpriteCount = 0;
/*     */     
/* 138 */     this.lightManager = new VolumeLightManager(null, this.world, this.volume, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean useShaders() {
/* 143 */     return useShaders;
/*     */   }
/*     */ 
/*     */   
/*     */   public MaterialInstance getMaterial() {
/* 148 */     return this.material;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateSprites() {
/* 156 */     TileDecorator decorator = TileDecorator.getTileDecorators(this.world, this.xTilePosition, this.yTilePosition);
/*     */     
/* 158 */     TileDecorator tileDecorator = null;
/*     */     
/* 160 */     if (decorator != null)
/*     */     {
/* 162 */       if (decorator.getSpriteTextureName() != null) {
/*     */         
/* 164 */         this.textureName = decorator.getSpriteTextureName();
/* 165 */         this.texture = (Texture)ResourceTextureLoader.getTexture(this.textureName);
/* 166 */         tileDecorator = decorator;
/*     */       } 
/*     */     }
/*     */     
/* 170 */     this.volume.setEmpty();
/* 171 */     this.spriteCount = 0;
/* 172 */     this.lastSpriteCount = 0;
/* 173 */     this.forceUpdateSprites = false;
/*     */     
/* 175 */     if (tileDecorator != null && this.texture != null) {
/*     */       
/* 177 */       this.spriteCount = tileDecorator.addSprites(this.sprites, this.xTilePosition, this.yTilePosition);
/*     */       
/* 179 */       for (int i = 0; i < this.spriteCount; i++) {
/*     */         
/* 181 */         DecoratorSprite sprite = this.sprites[i];
/*     */         
/* 183 */         float x0 = Math.min(sprite.getX0(), sprite.getX1());
/* 184 */         float x1 = Math.max(sprite.getX0(), sprite.getX1());
/*     */         
/* 186 */         float y0 = Math.min(sprite.getY0(), sprite.getY1());
/* 187 */         float y1 = Math.max(sprite.getY0(), sprite.getY1());
/*     */         
/* 189 */         float h0 = Math.min(sprite.getGroundHeight0(), sprite.getGroundHeight1());
/* 190 */         float h1 = Math.max(sprite.getGroundHeight0(), sprite.getGroundHeight1());
/* 191 */         float h = sprite.getSpriteHeight();
/*     */         
/* 193 */         float xd = (x0 + x1) * 0.5F - this.world.getPlayerPosX();
/* 194 */         float yd = (y0 + y1) * 0.5F - this.world.getPlayerPosY();
/* 195 */         float dist = (float)Math.sqrt((xd * xd + yd * yd));
/* 196 */         sprite.setDistance(dist);
/*     */         
/* 198 */         this.volume.growToFit(x0, h0, y0, x1, h1 + h, y1);
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     if (this.lightManager != null) {
/* 203 */       this.lightManager.volumeChanged();
/*     */     }
/* 205 */     int vertexCount = (this.spriteCount > 0) ? (this.spriteCount * 20) : 4;
/*     */     
/* 207 */     Arrays.sort((Object[])this.sprites, 0, this.spriteCount);
/*     */     
/* 209 */     if (this.vbo != null) {
/*     */       
/* 211 */       if (this.vbo.getNumVertex() == vertexCount)
/*     */         return; 
/* 213 */       this.vbo.resize(vertexCount);
/*     */     }
/*     */     else {
/*     */       
/* 217 */       this.vbo = VertexBuffer.create(VertexBuffer.Usage.DECORATION, vertexCount, true, false, true, true, false, 2, 2, true, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void tesselate() {
/* 226 */     if (this.spriteCount == 0) {
/*     */       return;
/*     */     }
/* 229 */     if (useShaders && this.lastSpriteCount == this.spriteCount) {
/*     */       return;
/*     */     }
/* 232 */     FloatBuffer interleavedBuffer = this.vbo.lock();
/* 233 */     interleavedBuffer.rewind();
/*     */     
/* 235 */     boolean hasNormals = this.vbo.hasNormals();
/* 236 */     boolean hasColors = this.vbo.hasColors();
/* 237 */     boolean hasSecondTexture = (this.vbo.getTexCount(1) > 0);
/*     */     
/* 239 */     TerrainLod terrainLod = this.world.getWorldRenderer().getTerrainRenderer().getLodForTile(this.xTilePosition, this.yTilePosition);
/* 240 */     float uScale = (terrainLod != null) ? (4.0F / terrainLod.getSize()) : 1.0F;
/* 241 */     float vScale = (terrainLod != null) ? (4.0F / terrainLod.getSize()) : 1.0F;
/* 242 */     float uOfs = (terrainLod != null) ? (-(terrainLod.getLodStartX()) / terrainLod.getSize()) : 0.0F;
/* 243 */     float vOfs = (terrainLod != null) ? (-(terrainLod.getLodStartY()) / terrainLod.getSize()) : 0.0F;
/*     */     
/* 245 */     for (int i = 0; i < this.spriteCount; i++) {
/*     */       
/* 247 */       DecoratorSprite s = this.sprites[i];
/* 248 */       float x = s.getXCenter();
/* 249 */       float z = s.getYCenter();
/*     */       
/* 251 */       float xLean = useShaders ? 0.0F : (s.getSpriteHeight() * this.spriteLeanBuffer.getXLean(x, z, this.world.getTickFraction()));
/* 252 */       float yLean = useShaders ? 0.0F : (s.getSpriteHeight() * this.spriteLeanBuffer.getYLean(x, z, this.world.getTickFraction()));
/* 253 */       float leanDown = 0.5F / (xLean * xLean + yLean * yLean + 0.5F);
/*     */       
/* 255 */       float r = s.getR();
/* 256 */       float g = s.getG();
/* 257 */       float b = s.getB();
/* 258 */       float a = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 272 */       int subdivision = s.getSubdivision();
/* 273 */       if (subdivision < 1)
/* 274 */         subdivision = 1; 
/* 275 */       if (subdivision > 5) {
/* 276 */         subdivision = 5;
/*     */       }
/* 278 */       for (int iq = 0; iq < subdivision; iq++) {
/*     */         
/* 280 */         float x0 = s.getX0() + (s.getX1() - s.getX0()) * iq / subdivision;
/* 281 */         float y0 = s.getY0() + (s.getY1() - s.getY0()) * iq / subdivision;
/* 282 */         float x1 = s.getX0() + (s.getX1() - s.getX0()) * (iq + 1) / subdivision;
/* 283 */         float y1 = s.getY0() + (s.getY1() - s.getY0()) * (iq + 1) / subdivision;
/*     */         
/* 285 */         float u0 = s.getUTexOffs() + s.getUSize() * iq / subdivision;
/* 286 */         float u1 = s.getUTexOffs() + s.getUSize() * (iq + 1) / subdivision;
/*     */         
/* 288 */         float h0 = (subdivision > 1) ? this.world.getNearTerrainBuffer().getInterpolatedHeight(x0, y0) : s.getGroundHeight0();
/* 289 */         float h1 = (subdivision > 1) ? this.world.getNearTerrainBuffer().getInterpolatedHeight(x1, y1) : s.getGroundHeight1();
/*     */         
/* 291 */         interleavedBuffer.put(x0 - this.world.getRenderOriginX());
/* 292 */         interleavedBuffer.put(h0);
/* 293 */         interleavedBuffer.put(y0 - this.world.getRenderOriginY());
/* 294 */         if (hasNormals) {
/*     */           
/* 296 */           if (subdivision > 1)
/* 297 */             terrainLod.getInnerTerrainBuffer().getNormal(x0, y0, s.getGroundNormal0()); 
/* 298 */           interleavedBuffer.put(s.getGroundNormal0()[0]);
/* 299 */           interleavedBuffer.put(s.getGroundNormal0()[2]);
/* 300 */           interleavedBuffer.put(s.getGroundNormal0()[1]);
/*     */         } 
/* 302 */         if (hasColors) {
/*     */           
/* 304 */           interleavedBuffer.put(r);
/* 305 */           interleavedBuffer.put(g);
/* 306 */           interleavedBuffer.put(b);
/* 307 */           interleavedBuffer.put(a);
/*     */         } 
/* 309 */         if (s.getFlipped()) {
/*     */           
/* 311 */           interleavedBuffer.put(u0);
/* 312 */           interleavedBuffer.put(s.getVTexOffs());
/*     */         }
/*     */         else {
/*     */           
/* 316 */           interleavedBuffer.put(u0);
/* 317 */           interleavedBuffer.put(s.getVTexOffs() + s.getVSize());
/*     */         } 
/* 319 */         if (hasSecondTexture) {
/*     */           
/* 321 */           interleavedBuffer.put(0.0F);
/* 322 */           interleavedBuffer.put(0.0F);
/*     */         } 
/*     */         
/* 325 */         interleavedBuffer.put(x1 - this.world.getRenderOriginX());
/* 326 */         interleavedBuffer.put(h1);
/* 327 */         interleavedBuffer.put(y1 - this.world.getRenderOriginY());
/* 328 */         if (hasNormals) {
/*     */           
/* 330 */           if (subdivision > 1)
/* 331 */             terrainLod.getInnerTerrainBuffer().getNormal(x1, y1, s.getGroundNormal1()); 
/* 332 */           interleavedBuffer.put(s.getGroundNormal1()[0]);
/* 333 */           interleavedBuffer.put(s.getGroundNormal1()[2]);
/* 334 */           interleavedBuffer.put(s.getGroundNormal1()[1]);
/*     */         } 
/* 336 */         if (hasColors) {
/*     */           
/* 338 */           interleavedBuffer.put(r);
/* 339 */           interleavedBuffer.put(g);
/* 340 */           interleavedBuffer.put(b);
/* 341 */           interleavedBuffer.put(a);
/*     */         } 
/* 343 */         if (s.getFlipped()) {
/*     */           
/* 345 */           interleavedBuffer.put(u1);
/* 346 */           interleavedBuffer.put(s.getVTexOffs());
/*     */         }
/*     */         else {
/*     */           
/* 350 */           interleavedBuffer.put(u1);
/* 351 */           interleavedBuffer.put(s.getVTexOffs() + s.getVSize());
/*     */         } 
/* 353 */         if (hasSecondTexture) {
/*     */           
/* 355 */           interleavedBuffer.put(0.0F);
/* 356 */           interleavedBuffer.put(0.0F);
/*     */         } 
/*     */         
/* 359 */         interleavedBuffer.put(x1 - this.world.getRenderOriginX());
/* 360 */         interleavedBuffer.put(h1 + s.getSpriteHeight() * leanDown);
/* 361 */         interleavedBuffer.put(y1 - this.world.getRenderOriginY());
/* 362 */         if (hasNormals) {
/*     */           
/* 364 */           interleavedBuffer.put(s.getGroundNormal1()[0]);
/* 365 */           interleavedBuffer.put(s.getGroundNormal1()[2]);
/* 366 */           interleavedBuffer.put(s.getGroundNormal1()[1]);
/*     */         } 
/* 368 */         if (hasColors) {
/*     */           
/* 370 */           interleavedBuffer.put(r);
/* 371 */           interleavedBuffer.put(g);
/* 372 */           interleavedBuffer.put(b);
/* 373 */           interleavedBuffer.put(a);
/*     */         } 
/* 375 */         if (s.getFlipped()) {
/*     */           
/* 377 */           interleavedBuffer.put(u1);
/* 378 */           interleavedBuffer.put(s.getVTexOffs() + s.getVSize());
/*     */         }
/*     */         else {
/*     */           
/* 382 */           interleavedBuffer.put(u1);
/* 383 */           interleavedBuffer.put(s.getVTexOffs());
/*     */         } 
/* 385 */         if (hasSecondTexture) {
/*     */           
/* 387 */           interleavedBuffer.put(x1 * uScale + uOfs);
/* 388 */           interleavedBuffer.put(1.0F - y1 * vScale + vOfs);
/*     */         } 
/*     */         
/* 391 */         interleavedBuffer.put(x0 - this.world.getRenderOriginX());
/* 392 */         interleavedBuffer.put(h0 + s.getSpriteHeight());
/* 393 */         interleavedBuffer.put(y0 - this.world.getRenderOriginY());
/* 394 */         if (hasNormals) {
/*     */           
/* 396 */           interleavedBuffer.put(s.getGroundNormal0()[0]);
/* 397 */           interleavedBuffer.put(s.getGroundNormal0()[2]);
/* 398 */           interleavedBuffer.put(s.getGroundNormal0()[1]);
/*     */         } 
/* 400 */         if (hasColors) {
/*     */           
/* 402 */           interleavedBuffer.put(r);
/* 403 */           interleavedBuffer.put(g);
/* 404 */           interleavedBuffer.put(b);
/* 405 */           interleavedBuffer.put(a);
/*     */         } 
/* 407 */         if (s.getFlipped()) {
/*     */           
/* 409 */           interleavedBuffer.put(u0);
/* 410 */           interleavedBuffer.put(s.getVTexOffs() + s.getVSize());
/*     */         }
/*     */         else {
/*     */           
/* 414 */           interleavedBuffer.put(u0);
/* 415 */           interleavedBuffer.put(s.getVTexOffs());
/*     */         } 
/* 417 */         if (hasSecondTexture) {
/*     */           
/* 419 */           interleavedBuffer.put(x0 * uScale + uOfs);
/* 420 */           interleavedBuffer.put(1.0F - y0 * vScale + vOfs);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 425 */     this.vbo.unlock();
/*     */     
/* 427 */     this.lastSpriteCount = this.spriteCount;
/*     */   }
/*     */ 
/*     */   
/*     */   void setOffset(int newxOffset, int newyOffset, boolean forceDirty) {
/* 432 */     if (!forceDirty && newxOffset == this.xTilePosition && newyOffset == this.yTilePosition)
/*     */       return; 
/* 434 */     this.xTilePosition = newxOffset;
/* 435 */     this.yTilePosition = newyOffset;
/* 436 */     this.forceUpdateSprites = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void setOffsetAndUpdateSprites(int newxOffset, int newyOffset, boolean forceDirty) {
/* 441 */     if (!this.forceUpdateSprites && !forceDirty && newxOffset == this.xTilePosition && newyOffset == this.yTilePosition)
/*     */       return; 
/* 443 */     this.xTilePosition = newxOffset;
/* 444 */     this.yTilePosition = newyOffset;
/*     */     
/* 446 */     updateSprites();
/*     */   }
/*     */ 
/*     */   
/*     */   void render(Queue queue) {
/* 451 */     if (this.world.getCellRenderer().isHouseFloorAtSurfaceAt(this.xTilePosition, this.yTilePosition)) {
/*     */       return;
/*     */     }
/* 454 */     Frustum frustum = queue.getFrustum();
/*     */     
/* 456 */     if (this.texture != null && this.spriteCount > 0) {
/*     */       
/* 458 */       if (!this.volume.isVisible(frustum)) {
/*     */         return;
/*     */       }
/* 461 */       tesselate();
/*     */       
/* 463 */       TerrainLod lod = this.world.getWorldRenderer().getTerrainRenderer().getLeastDetailedLodForTiles(this.xTilePosition, this.yTilePosition, this.xTilePosition + 1, this.yTilePosition + 1);
/* 464 */       Texture shadowMap = useShaders ? this.world.getWorldRenderer().getWorldShadowMap() : null;
/*     */       
/* 466 */       if (lod == null) {
/*     */         return;
/*     */       }
/* 469 */       Primitive primitive = queue.reservePrimitive();
/*     */       
/* 471 */       primitive.copyStateFrom(renderState);
/*     */       
/* 473 */       primitive.texture[0] = this.texture;
/* 474 */       primitive.texture[1] = shadowMap;
/*     */       
/* 476 */       primitive.texenv[0] = Primitive.TexEnv.MODULATE;
/* 477 */       primitive.texenv[1] = Primitive.TexEnv.MODULATE;
/*     */       
/* 479 */       primitive.texturematrix = null;
/* 480 */       primitive.lightManager = (LightManager)queue.getPrimaryLightManager();
/*     */       
/* 482 */       MaterialInstance usedMaterial = queue.isDeferred() ? this.materialDeferred : this.material;
/* 483 */       if (usedMaterial != null) {
/*     */         
/* 485 */         primitive.program = usedMaterial.getProgram();
/* 486 */         primitive.bindings = usedMaterial.getProgramBindings(primitive.program);
/* 487 */         primitive.materialInstance = usedMaterial;
/* 488 */         if (primitive.lightManager != null)
/*     */         {
/* 490 */           primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 495 */         primitive.program = null;
/* 496 */         primitive.bindings = null;
/*     */         
/* 498 */         if (primitive.lightManager != null)
/*     */         {
/* 500 */           primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*     */         }
/*     */       } 
/*     */       
/* 504 */       primitive.setColor(null);
/* 505 */       primitive.vertex = this.vbo;
/* 506 */       primitive.index = null;
/* 507 */       primitive.type = Primitive.Type.QUADS;
/* 508 */       primitive.num = this.spriteCount * 5;
/* 509 */       primitive.offset = 0;
/*     */ 
/*     */       
/* 512 */       if (GLHelper.useDeferredShading()) {
/* 513 */         primitive.statesort = (int)(this.sprites[this.spriteCount - 1].getDistance() * 1000.0F);
/*     */       } else {
/* 515 */         primitive.statesort = (int)(100000.0F - this.sprites[this.spriteCount - 1].getDistance() * 1000.0F);
/*     */       } 
/* 517 */       if (primitive.statesort < 1) {
/* 518 */         primitive.statesort = 1;
/*     */       }
/* 520 */       queue.queue(primitive, null);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\DecorationChunk.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */