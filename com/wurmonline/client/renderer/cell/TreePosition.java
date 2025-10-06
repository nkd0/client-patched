/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.PlayerPosition;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import com.wurmonline.mesh.FoliageAge;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.mesh.TreeData;
/*     */ import com.wurmonline.shared.util.TerrainUtilities;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class TreePosition
/*     */   implements ModelLoadListener, Comparable<TreePosition>
/*     */ {
/*  41 */   private static final Logger logger = Logger.getLogger(TreePosition.class.getName());
/*     */ 
/*     */   
/*     */   static ResourceTexture treeTexture;
/*     */ 
/*     */   
/*     */   static ResourceTexture bushTexture;
/*     */   
/*     */   private float x;
/*     */   
/*     */   private float h;
/*     */   
/*     */   private float y;
/*     */   
/*     */   private Color color;
/*     */   
/*     */   private int type;
/*     */   
/*     */   private int age;
/*     */   
/*     */   private float xScale;
/*     */   
/*     */   private float yScale;
/*     */   
/*     */   private float hScale;
/*     */   
/*     */   private float dir;
/*     */   
/*     */   private final World world;
/*     */   
/*     */   private final SurfaceCell cell;
/*     */   
/*     */   private final Volume volume;
/*     */   
/*     */   private byte lastData;
/*     */   
/*     */   private boolean isInSouth;
/*     */   
/*     */   private ModelResourceWrapper model;
/*     */   
/*     */   private float texX;
/*     */   
/*     */   private float texY;
/*     */   
/*     */   private float texWidth;
/*     */   
/*     */   private float texHeight;
/*     */   
/*     */   private int tileY;
/*     */   
/*     */   private int tileX;
/*     */   
/*  93 */   private int gridXPos = 0;
/*  94 */   private int gridYPos = 0;
/*     */   
/*  96 */   private float treeImageWidth = 0.0F;
/*  97 */   private float treeImageHeight = 0.0F;
/*  98 */   private float treeBaseRadius = 0.0F;
/*     */ 
/*     */   
/*     */   private Transform renderTransform;
/*     */ 
/*     */   
/*     */   private Vector3f swayAxis;
/*     */ 
/*     */   
/*     */   private Quaternion swayRotate;
/*     */ 
/*     */   
/*     */   private Transform swayTransform;
/*     */ 
/*     */   
/*     */   private Matrix renderModelMatrix;
/*     */   
/*     */   private Matrix renderModelMatrixShadow;
/*     */   
/* 117 */   private static RenderState renderState = new RenderState(); static {
/* 118 */     renderState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/* 119 */     renderState.alphaval = 0.7F;
/* 120 */     renderState.depthwrite = true;
/* 121 */     renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 122 */     if (GLHelper.useDeferredShading()) {
/* 123 */       renderState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     } else {
/* 125 */       renderState.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */     } 
/* 127 */   } private static RenderState renderStateSolid = new RenderState(); static {
/* 128 */     renderStateSolid.alphatest = Primitive.TestFunc.GREATEREQUAL;
/* 129 */     renderStateSolid.alphaval = 0.7F;
/* 130 */     renderStateSolid.depthwrite = true;
/* 131 */     renderStateSolid.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 132 */     renderStateSolid.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */   }
/* 134 */   private static RenderState renderStateSolidAlpha = new RenderState(); static {
/* 135 */     renderStateSolidAlpha.alphatest = Primitive.TestFunc.GREATEREQUAL;
/* 136 */     renderStateSolidAlpha.alphaval = 0.7F;
/* 137 */     renderStateSolidAlpha.depthwrite = true;
/* 138 */     renderStateSolidAlpha.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 139 */     renderStateSolidAlpha.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 145 */   private int distanceVertexOffsetH = 1;
/*     */ 
/*     */   
/*     */   TreePosition(World world, SurfaceCell cell) {
/* 149 */     this.world = world;
/* 150 */     this.cell = cell;
/* 151 */     this.color = new Color();
/* 152 */     this.volume = new Volume();
/*     */   }
/*     */ 
/*     */   
/*     */   boolean init(Random random, int xTile, int yTile, boolean force) {
/* 157 */     Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(xTile, yTile);
/* 158 */     byte data = this.world.getNearTerrainBuffer().getData(xTile, yTile);
/*     */     
/* 160 */     float xNew = xTile;
/* 161 */     float yNew = xTile;
/* 162 */     if (tileType.usesNewData() && TreeData.isCentre(data)) {
/*     */ 
/*     */       
/* 165 */       xNew = (xTile + 0.5F) * 4.0F;
/* 166 */       yNew = (yTile + 0.5F) * 4.0F;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 171 */       xNew = (xTile + TerrainUtilities.getTreePosX(xTile, yTile)) * 4.0F;
/* 172 */       yNew = (yTile + TerrainUtilities.getTreePosY(xTile, yTile)) * 4.0F;
/*     */     } 
/*     */     
/* 175 */     float hNew = this.world.getNearTerrainBuffer().getInterpolatedHeight(xNew, yNew);
/* 176 */     this.tileX = xTile;
/* 177 */     this.tileY = yTile;
/*     */ 
/*     */     
/* 180 */     if (xNew == this.x && hNew == this.h && yNew == this.y && data == this.lastData && !force) return false;
/*     */     
/* 182 */     this.x = xNew;
/* 183 */     this.y = yNew;
/* 184 */     this.h = hNew;
/* 185 */     this.lastData = data;
/*     */ 
/*     */     
/* 188 */     float br = random.nextFloat() * 0.3F + 0.7F;
/* 189 */     this.color.r = br;
/* 190 */     this.color.g = br;
/* 191 */     this.color.b = br;
/*     */ 
/*     */     
/* 194 */     if (tileType.isMycelium()) {
/*     */       
/* 196 */       this.color.r *= 0.6F;
/* 197 */       this.color.g *= 0.5F;
/* 198 */       this.color.b *= 0.4F;
/*     */     } 
/*     */ 
/*     */     
/* 202 */     if (tileType.isEnchanted()) {
/*     */       
/* 204 */       this.color.r = 1.0F;
/* 205 */       this.color.g = 1.0F;
/* 206 */       this.color.b = 1.0F;
/*     */     } 
/*     */     
/* 209 */     this.volume.setEmpty();
/*     */     
/* 211 */     this.age = FoliageAge.getAgeAsByte(data);
/* 212 */     this.gridXPos = tileType.getTexturePosX(data);
/* 213 */     this.gridYPos = tileType.getTexturePosY(data);
/* 214 */     this.treeImageWidth = tileType.getTreeImageWidth(data);
/* 215 */     this.treeImageHeight = tileType.getTreeImageHeight(data);
/* 216 */     this.treeBaseRadius = tileType.getTreeBaseRadius(data);
/* 217 */     if (tileType.isBush()) {
/* 218 */       this.distanceVertexOffsetH = 0;
/*     */     } else {
/* 220 */       this.distanceVertexOffsetH = 1;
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
/* 237 */     int xWidth = 4;
/* 238 */     int yHeight = 4;
/*     */     
/* 240 */     this.texWidth = 0.25F;
/* 241 */     this.texHeight = 0.25F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     int xPos = this.gridXPos;
/* 248 */     int yPos = this.gridYPos;
/*     */     
/* 250 */     this.texX = xPos * this.texWidth;
/* 251 */     this.texY = yPos * this.texHeight;
/*     */ 
/*     */     
/* 254 */     float ageScale = (this.age + 1) / 16.0F;
/* 255 */     float scale = ageScale * 16.0F;
/*     */ 
/*     */     
/* 258 */     if (tileType.isBush())
/*     */     {
/* 260 */       scale *= 0.25F;
/*     */     }
/*     */     
/* 263 */     this.xScale = (random.nextFloat() * 0.2F - 0.1F + 1.0F) * scale;
/* 264 */     this.yScale = (random.nextFloat() * 0.2F - 0.1F + 1.0F) * scale;
/* 265 */     this.hScale = (random.nextFloat() * 0.2F - 0.1F + 1.0F) * scale;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 270 */     if (this.model != null) {
/* 271 */       this.model.removeLoadListener(this);
/*     */     }
/* 273 */     this.model = ModelResourceLoader.getModel(tileType.getModelResourceName(data) + this.world.getSeasonManager().getSeasonAppendix() + (((data & 0x4) > 0) ? ".fruit" : ""));
/* 274 */     this.model.addLoadListener(this);
/*     */ 
/*     */ 
/*     */     
/* 278 */     this.dir = -TerrainUtilities.getTreeRotation(xTile, yTile);
/*     */     
/* 280 */     if (willCollide(tileType.getId(), this.age)) {
/*     */       
/* 282 */       this.world.getCollisionManager().removeTree(this);
/* 283 */       this.world.getCollisionManager().addTree(this);
/*     */     } 
/*     */     
/* 286 */     this.renderTransform = new Transform();
/* 287 */     this.swayTransform = new Transform();
/*     */     
/* 289 */     this.renderModelMatrix = new Matrix();
/* 290 */     this.renderModelMatrixShadow = new Matrix();
/*     */     
/* 292 */     this.swayAxis = new Vector3f();
/* 293 */     this.swayRotate = new Quaternion();
/*     */     
/* 295 */     this.renderTransform.translation.set(this.x - this.world.getRenderOriginX(), this.h, this.y - this.world.getRenderOriginY());
/* 296 */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(this.dir), 0.0F);
/*     */     
/* 298 */     this.renderModelMatrix.fromTransformAndNonUniformScale(this.renderTransform, this.xScale, this.hScale, this.yScale);
/* 299 */     this.renderModelMatrixShadow.fromTransformAndNonUniformScale(this.renderTransform, this.xScale, this.hScale, this.yScale);
/*     */     
/* 301 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void tick() {
/* 306 */     float pow = (this.world.getWeather()).wind.getNode((int)(this.x / 4.0F), (int)(this.y / 4.0F)).getTreePow(this.world.getTickFraction());
/* 307 */     double localAngle = Math.toRadians((this.dir - (this.world.getWeather()).windDir));
/* 308 */     this.swayAxis.set((float)Math.cos(localAngle), 0.0F, (float)Math.sin(localAngle));
/* 309 */     this.swayRotate.fromAxisAngle(this.swayAxis, (float)Math.toRadians((pow * 0.5F)));
/*     */     
/* 311 */     this.swayTransform.translation.set(this.renderTransform.translation);
/* 312 */     this.swayTransform.rotation.set(this.renderTransform.rotation);
/* 313 */     this.swayTransform.rotation.mult(this.swayRotate);
/*     */     
/* 315 */     this.renderModelMatrix.fromTransformAndNonUniformScale(this.swayTransform, this.xScale, this.hScale, this.yScale);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 321 */     this.swayTransform.rotation.set(this.renderTransform.rotation);
/*     */ 
/*     */     
/* 324 */     this.renderModelMatrixShadow.fromTransformAndNonUniformScale(this.swayTransform, this.xScale, this.hScale, this.yScale);
/*     */   }
/*     */ 
/*     */   
/*     */   void renderPretty(Queue queue, Color colorOverride, ModelRenderMode mode, TriangleMesh.LODLevel currentLodLevel) {
/* 329 */     if (!this.model.isLoaded()) {
/*     */       return;
/*     */     }
/* 332 */     Color colorToUse = (colorOverride == null) ? this.color : colorOverride;
/*     */     
/* 334 */     this.model.render(queue, (mode == ModelRenderMode.RENDER_SHADOW) ? this.renderModelMatrixShadow : this.renderModelMatrix, colorToUse, null, null, null, (mode == ModelRenderMode.RENDER_SOLID) ? ((colorToUse.a > 0.99F) ? renderStateSolidAlpha : renderStateSolid) : renderState, (mode == ModelRenderMode.RENDER_SHADOW) ? ModelRenderMode.RENDER_SHADOW_ALPHATEST : mode, 0, 0.0F, currentLodLevel);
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
/*     */   int prepareBillboard(FloatBuffer vdata) {
/* 351 */     float width = this.xScale / this.treeImageWidth;
/*     */     
/* 353 */     float height = this.hScale / this.treeImageHeight;
/*     */     
/* 355 */     float xDelta = this.world.getPlayerPosX() - this.x;
/* 356 */     float yDelta = this.world.getPlayerPosY() - this.y;
/* 357 */     float hypotenuse = (float)Math.sqrt((xDelta * xDelta + yDelta * yDelta));
/*     */ 
/*     */     
/* 360 */     float aSin = yDelta / hypotenuse;
/* 361 */     float aCos = xDelta / hypotenuse;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 368 */     float xa = -aSin * width / 2.0F;
/* 369 */     float ya = aCos * width / 2.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 375 */     float[] ver = { this.x + xa - this.world.getRenderOriginX(), this.h - this.distanceVertexOffsetH, this.y + ya - this.world.getRenderOriginY(), this.x - xa - this.world.getRenderOriginX(), this.h - this.distanceVertexOffsetH, this.y - ya - this.world.getRenderOriginY(), this.x - xa - this.world.getRenderOriginX(), this.h - this.distanceVertexOffsetH + height, this.y - ya - this.world.getRenderOriginY(), this.x + xa - this.world.getRenderOriginX(), this.h - this.distanceVertexOffsetH + height, this.y + ya - this.world.getRenderOriginY() };
/*     */ 
/*     */     
/* 378 */     float[] tex = { this.texX, this.texY + this.texHeight, this.texX + this.texWidth, this.texY + this.texHeight, this.texX + this.texWidth, this.texY, this.texX, this.texY };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 385 */     float[] nor = { 0.0F, 0.8F, 0.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 390 */     float[] col = { this.color.r, this.color.g, this.color.b, 1.0F };
/*     */ 
/*     */ 
/*     */     
/* 394 */     vdata.put(ver, 0, 3);
/* 395 */     vdata.put(nor);
/* 396 */     vdata.put(col);
/* 397 */     vdata.put(tex, 0, 2);
/*     */     
/* 399 */     vdata.put(ver, 3, 3);
/* 400 */     vdata.put(nor);
/* 401 */     vdata.put(col);
/* 402 */     vdata.put(tex, 2, 2);
/*     */     
/* 404 */     vdata.put(ver, 6, 3);
/* 405 */     vdata.put(nor);
/* 406 */     vdata.put(col);
/* 407 */     vdata.put(tex, 4, 2);
/*     */     
/* 409 */     vdata.put(ver, 0, 3);
/* 410 */     vdata.put(nor);
/* 411 */     vdata.put(col);
/* 412 */     vdata.put(tex, 0, 2);
/*     */     
/* 414 */     vdata.put(ver, 6, 3);
/* 415 */     vdata.put(nor);
/* 416 */     vdata.put(col);
/* 417 */     vdata.put(tex, 4, 2);
/*     */     
/* 419 */     vdata.put(ver, 9, 3);
/* 420 */     vdata.put(nor);
/* 421 */     vdata.put(col);
/* 422 */     vdata.put(tex, 6, 2);
/*     */     
/* 424 */     return 6;
/*     */   }
/*     */   
/* 427 */   private static final float SIN_60 = (float)Math.sin(1.0471975511965976D);
/* 428 */   private static final float COS_60 = (float)Math.cos(1.0471975511965976D);
/*     */ 
/*     */   
/*     */   int prepareBillboardCross(FloatBuffer vdata) {
/* 432 */     float width = this.xScale / this.treeImageWidth;
/*     */     
/* 434 */     float height = this.hScale / this.treeImageHeight;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 440 */     float xFlat = 0.0F;
/* 441 */     float yFlat = width / 2.0F;
/* 442 */     float xAngle = SIN_60 * width / 2.0F;
/* 443 */     float yAngle = COS_60 * width / 2.0F;
/*     */     
/* 445 */     float[] ver = { 0.0F, 0.0F, -yFlat, 0.0F, 0.0F, yFlat, 0.0F, height, yFlat, 0.0F, height, -yFlat, -xAngle, 0.0F, yAngle, xAngle, 0.0F, -yAngle, xAngle, height, -yAngle, -xAngle, height, yAngle, -xAngle, 0.0F, -yAngle, xAngle, 0.0F, yAngle, xAngle, height, yAngle, -xAngle, height, -yAngle };
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 450 */     float ox = this.world.getRenderOriginX();
/* 451 */     float oy = this.world.getRenderOriginY();
/* 452 */     for (int i = 0; i < ver.length; i += 3) {
/*     */       
/* 454 */       ver[i + 0] = ver[i + 0] + this.x - ox;
/* 455 */       ver[i + 1] = ver[i + 1] + this.h - 0.05F * height;
/* 456 */       ver[i + 2] = ver[i + 2] + this.y - oy;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 463 */     float[] tex = { this.texX, this.texY + this.texHeight, this.texX + this.texWidth, this.texY + this.texHeight, this.texX + this.texWidth, this.texY, this.texX, this.texY };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 470 */     float[] nor = { 0.0F, 0.8F, 0.0F, 0.0F, 0.8F, 0.0F, 0.0F, 0.8F, 0.0F, 0.0F, 0.8F, 0.0F, 0.0F, 0.8F, 0.0F, 0.0F, 0.8F, 0.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 485 */     float[] col = { this.color.r, this.color.g, this.color.b, 1.0F };
/*     */ 
/*     */ 
/*     */     
/* 489 */     for (int j = 0; j < 6; j++) {
/*     */       
/* 491 */       if (j % 2 == 0) {
/*     */         
/* 493 */         vdata.put(ver, j / 2 * 12 + 0, 3);
/* 494 */         vdata.put(nor, j * 3, 3);
/* 495 */         vdata.put(col);
/* 496 */         vdata.put(tex, 0, 2);
/*     */         
/* 498 */         vdata.put(ver, j / 2 * 12 + 3, 3);
/* 499 */         vdata.put(nor, j * 3, 3);
/* 500 */         vdata.put(col);
/* 501 */         vdata.put(tex, 2, 2);
/*     */         
/* 503 */         vdata.put(ver, j / 2 * 12 + 6, 3);
/* 504 */         vdata.put(nor, j * 3, 3);
/* 505 */         vdata.put(col);
/* 506 */         vdata.put(tex, 4, 2);
/*     */         
/* 508 */         vdata.put(ver, j / 2 * 12 + 0, 3);
/* 509 */         vdata.put(nor, j * 3, 3);
/* 510 */         vdata.put(col);
/* 511 */         vdata.put(tex, 0, 2);
/*     */         
/* 513 */         vdata.put(ver, j / 2 * 12 + 6, 3);
/* 514 */         vdata.put(nor, j * 3, 3);
/* 515 */         vdata.put(col);
/* 516 */         vdata.put(tex, 4, 2);
/*     */         
/* 518 */         vdata.put(ver, j / 2 * 12 + 9, 3);
/* 519 */         vdata.put(nor, j * 3, 3);
/* 520 */         vdata.put(col);
/* 521 */         vdata.put(tex, 6, 2);
/*     */       }
/*     */       else {
/*     */         
/* 525 */         vdata.put(ver, j / 2 * 12 + 0, 3);
/* 526 */         vdata.put(nor, j * 3, 3);
/* 527 */         vdata.put(col);
/* 528 */         vdata.put(tex, 0, 2);
/*     */         
/* 530 */         vdata.put(ver, j / 2 * 12 + 9, 3);
/* 531 */         vdata.put(nor, j * 3, 3);
/* 532 */         vdata.put(col);
/* 533 */         vdata.put(tex, 6, 2);
/*     */         
/* 535 */         vdata.put(ver, j / 2 * 12 + 6, 3);
/* 536 */         vdata.put(nor, j * 3, 3);
/* 537 */         vdata.put(col);
/* 538 */         vdata.put(tex, 4, 2);
/*     */         
/* 540 */         vdata.put(ver, j / 2 * 12 + 0, 3);
/* 541 */         vdata.put(nor, j * 3, 3);
/* 542 */         vdata.put(col);
/* 543 */         vdata.put(tex, 0, 2);
/*     */         
/* 545 */         vdata.put(ver, j / 2 * 12 + 6, 3);
/* 546 */         vdata.put(nor, j * 3, 3);
/* 547 */         vdata.put(col);
/* 548 */         vdata.put(tex, 4, 2);
/*     */         
/* 550 */         vdata.put(ver, j / 2 * 12 + 3, 3);
/* 551 */         vdata.put(nor, j * 3, 3);
/* 552 */         vdata.put(col);
/* 553 */         vdata.put(tex, 2, 2);
/*     */       } 
/*     */     } 
/*     */     
/* 557 */     return 36;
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
/*     */   void renderBillboardShadow() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean willCollide(byte tileType, float age) {
/* 596 */     Tiles.Tile tile = Tiles.getTile(tileType);
/* 597 */     return (tile.isTree() && age > 3.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 604 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 610 */     this.model = loadedModel;
/*     */     
/* 612 */     ModelDataBounds modelDataBounds = loadedModel.getBounds();
/* 613 */     this.volume.set(this.x + ((Volume)modelDataBounds).x0 * this.xScale, this.h + ((Volume)modelDataBounds).h0 * this.hScale, this.y + ((Volume)modelDataBounds).y0 * this.yScale, this.x + ((Volume)modelDataBounds).x1 * this.xScale, this.h + ((Volume)modelDataBounds).h1 * this.hScale, this.y + ((Volume)modelDataBounds).y1 * this.yScale);
/*     */     
/* 615 */     this.cell.treeVolumeChanged();
/*     */     
/* 617 */     byte data = this.world.getNearTerrainBuffer().getData(this.tileX, this.tileY);
/* 618 */     Tiles.Tile tile = this.world.getNearTerrainBuffer().getTileType(this.tileX, this.tileY);
/*     */     
/* 620 */     this.isInSouth = (this.tileY > this.world.getWorldSize() / 2);
/*     */ 
/*     */     
/* 623 */     boolean showFruit = false;
/* 624 */     if (this.age > FoliageAge.YOUNG_FOUR.getAgeId() && this.age < FoliageAge.OVERAGED
/* 625 */       .getAgeId() && 
/* 626 */       tile.isNormal() && TreeData.hasFruit(data)) {
/* 627 */       showFruit = true;
/*     */     }
/* 629 */     if (this.model.getModelData() instanceof AbstractColladaModelData) {
/*     */       
/* 631 */       AbstractColladaModelData model = (AbstractColladaModelData)this.model.getModelData();
/* 632 */       ColladaModel cModel = model.getModel();
/* 633 */       if (cModel != null && cModel.getGeometryArray() != null) {
/*     */         
/* 635 */         ColladaGeometry[] garray = cModel.getGeometryArray();
/* 636 */         for (int i = 0; i < garray.length; i++) {
/*     */           
/* 638 */           TriangleMesh[] tmesh = garray[i].getTriangleMeshArray();
/* 639 */           if (tmesh != null)
/*     */           {
/* 641 */             for (int j = 0; j < tmesh.length; j++) {
/*     */               
/* 643 */               String name = tmesh[j].getName();
/* 644 */               (tmesh[j]).enableRender = true;
/* 645 */               if (name.equals("Fruit1Mesh")) {
/*     */                 
/* 647 */                 (tmesh[j]).enableRender = (showFruit && !this.isInSouth);
/*     */               }
/* 649 */               else if (name.equals("Fruit2Mesh")) {
/*     */                 
/* 651 */                 (tmesh[j]).enableRender = (showFruit && this.isInSouth);
/*     */               }
/* 653 */               else if (name.equals("FruitMesh")) {
/*     */                 
/* 655 */                 (tmesh[j]).enableRender = showFruit;
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   Volume getVolume() {
/* 666 */     return this.volume;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(TreePosition o1) {
/* 675 */     PlayerPosition pos = this.world.getPlayer().getPos();
/* 676 */     float dist = this.volume.getDistance(pos.getX(), pos.getH(), pos.getY()) - o1.volume.getDistance(pos.getX(), pos.getH(), pos.getY());
/* 677 */     if (dist > 0.0F)
/* 678 */       return 1; 
/* 679 */     if (dist == 0.0F) {
/* 680 */       return 0;
/*     */     }
/* 682 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTileX() {
/* 687 */     return this.tileX;
/*     */   }
/*     */   
/*     */   public int getTileY() {
/* 691 */     return this.tileY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBaseRadius() {
/* 696 */     return this.treeBaseRadius;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleX() {
/* 701 */     return this.xScale;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleY() {
/* 706 */     return this.yScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAge() {
/* 716 */     return this.age;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/* 721 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/* 726 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getH() {
/* 731 */     return this.h;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean willCollide() {
/* 736 */     Tiles.Tile tileType = this.world.getNearTerrainBuffer().getTileType(this.tileX, this.tileY);
/* 737 */     return (tileType.isTree() && this.age > 3);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCollideHeight() {
/* 743 */     return this.hScale / this.treeImageHeight * 0.5F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\TreePosition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */