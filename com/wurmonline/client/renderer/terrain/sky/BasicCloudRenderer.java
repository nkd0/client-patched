/*     */ package com.wurmonline.client.renderer.terrain.sky;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class BasicCloudRenderer
/*     */   implements CloudRenderer
/*     */ {
/*  34 */   private static final Logger logger = Logger.getLogger(BasicCloudRenderer.class.getName());
/*     */   
/*     */   private static final float INTERPOLATION_TIME = 0.1F;
/*     */   private static final long MIN_BAKE_DELAY = 100L;
/*     */   private boolean needsSorting = false;
/*  39 */   static final Random random = new Random();
/*     */   private final Sky sky;
/*     */   private final World world;
/*     */   private double xWindO;
/*     */   private double yWindO;
/*     */   final int cloudSize;
/*     */   private final Cloud[][] clouds;
/*  46 */   private final List<Cloud> sortedClouds = new ArrayList<>();
/*  47 */   private Color skyColor = new Color();
/*     */   
/*  49 */   private Primitive[][] primitiveCloud = new Primitive[4][4];
/*  50 */   private float[][][] verticesCloud = new float[4][4][230];
/*     */   
/*     */   private final VertexBuffer combinedVertexBuffer;
/*     */   
/*     */   private int combinedNumVertices;
/*  55 */   private long timeLastBaked = 0L;
/*     */   
/*  57 */   private MaterialInstance materialSimple = null;
/*     */   
/*     */   private final class Cloud
/*     */     implements Comparable<Cloud> {
/*     */     private float x;
/*     */     private float y;
/*     */     private float h;
/*     */     private int xx;
/*     */     private int yy;
/*     */     private float rot;
/*     */     private float cloudAlpha;
/*     */     private float c;
/*     */     private float a;
/*     */     private float xo;
/*     */     private float yo;
/*  72 */     private int oldXOffs = -999999;
/*  73 */     private int oldYOffs = -999999;
/*  74 */     private final Quaternion quat = new Quaternion();
/*  75 */     private final Vector3f vectorAt = new Vector3f();
/*  76 */     private final Vector3f vectorRes = new Vector3f();
/*  77 */     private final Transform tform = new Transform();
/*  78 */     private final Matrix modelMatrix = new Matrix();
/*     */ 
/*     */     
/*     */     Cloud() {
/*  82 */       this.xx = 0;
/*  83 */       this.yy = 0;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void init(int xOffs, int yOffs) {
/*  89 */       this.cloudAlpha = BasicCloudRenderer.random.nextFloat();
/*  90 */       this.xx = BasicCloudRenderer.random.nextInt((this.yy < 2) ? 3 : 4);
/*  91 */       this.yy = BasicCloudRenderer.random.nextInt(4);
/*  92 */       this.rot = BasicCloudRenderer.random.nextFloat() * 360.0F;
/*  93 */       this.c = BasicCloudRenderer.random.nextFloat() * 0.35F + 0.6F;
/*     */       
/*  95 */       this.x = xOffs + BasicCloudRenderer.random.nextFloat();
/*  96 */       this.y = yOffs + BasicCloudRenderer.random.nextFloat();
/*  97 */       this.h = BasicCloudRenderer.random.nextFloat();
/*     */       
/*  99 */       BasicCloudRenderer.this.needsSorting = true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(Cloud o) {
/* 108 */       Cloud cloud = o;
/* 109 */       if (cloud.h < this.h)
/* 110 */         return -1; 
/* 111 */       if (cloud.h > this.h)
/* 112 */         return 1; 
/* 113 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void calculateRenderTransform(float xPos, float yPos, float zPos) {
/* 123 */       this.vectorAt.x = xPos;
/* 124 */       this.vectorAt.y = yPos;
/* 125 */       this.vectorAt.z = zPos;
/* 126 */       this.vectorAt.normalizeLocal();
/*     */ 
/*     */       
/* 129 */       Vector3f.UNIT_Y.cross(this.vectorAt, this.vectorRes);
/* 130 */       this.vectorRes.normalizeLocal();
/*     */       
/* 132 */       float cosval = Vector3f.UNIT_Y.dot(this.vectorAt);
/* 133 */       if (cosval < 0.999F && cosval > -0.999F) {
/*     */         
/* 135 */         float angle = (float)Math.acos(cosval);
/*     */ 
/*     */ 
/*     */         
/* 139 */         this.tform.rotation.identity();
/*     */         
/* 141 */         this.tform.rotation.mult(this.quat.fromAxisAngle(this.vectorRes, angle * 0.25F));
/*     */       } 
/*     */       
/* 144 */       this.tform.translation.set(xPos, yPos, zPos);
/*     */       
/* 146 */       float scale = 800.0F * (Weather.getInstance().getCloudiness() + 0.5F) * 16.0F / BasicCloudRenderer.this.cloudSize;
/* 147 */       this.modelMatrix.fromTransformAndScale(this.tform, scale);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void gameTick() {
/* 153 */       this.a = Weather.getInstance().getCloudiness() - this.cloudAlpha * 0.75F;
/*     */       
/* 155 */       if (this.a <= 0.0F) {
/*     */         
/* 157 */         this.a = 0.0F;
/*     */         
/*     */         return;
/*     */       } 
/* 161 */       this.a *= 4.0F;
/* 162 */       this.a *= this.a;
/*     */       
/* 164 */       if (this.a > 1.0F) {
/* 165 */         this.a = 1.0F;
/*     */       }
/* 167 */       float xPos = (this.x - this.xo) * 800.0F * 16.0F / BasicCloudRenderer.this.cloudSize;
/* 168 */       float zPos = (this.y - this.yo) * 800.0F * 16.0F / BasicCloudRenderer.this.cloudSize;
/* 169 */       float yPos = 400.0F - (float)Math.sqrt((xPos * xPos + zPos * zPos)) * 0.15F + this.h * 800.0F;
/*     */       
/* 171 */       calculateRenderTransform(xPos, yPos, zPos);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void render(Queue queue, Color color) {
/* 177 */       if (this.a <= 0.0F)
/*     */         return; 
/* 179 */       Primitive prim = queue.reservePrimitive();
/* 180 */       prim.copyFrom(BasicCloudRenderer.this.primitiveCloud[this.xx][this.yy]);
/* 181 */       prim.r = this.c * color.r / 0.75F;
/* 182 */       prim.g = this.c * color.g / 0.75F;
/* 183 */       prim.b = this.c * color.b / 0.75F;
/* 184 */       prim.a = this.a;
/*     */       
/* 186 */       queue.queue(prim, this.modelMatrix);
/*     */     }
/*     */ 
/*     */     
/*     */     void renderShadow(Color f3) {
/* 191 */       if (this.a <= 0.0F) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 198 */       float xPos = (this.x - this.xo) * 800.0F;
/* 199 */       float yPos = (this.y - this.yo) * 800.0F;
/*     */ 
/*     */       
/* 202 */       float size = 800.0F * (Weather.getInstance().getCloudiness() + 0.5F);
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
/*     */     void setOffset(int xc, int yc, float xo, float yo) {
/* 222 */       this.xo = xo;
/* 223 */       this.yo = yo;
/* 224 */       if (xc != this.oldXOffs || this.oldYOffs != yc) {
/*     */         
/* 226 */         this.oldXOffs = xc;
/* 227 */         this.oldYOffs = yc;
/* 228 */         init(xc, yc);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   BasicCloudRenderer(World world) {
/* 235 */     int val = Options.skyDetail.value();
/* 236 */     this.cloudSize = 8 << val;
/* 237 */     this.clouds = new Cloud[this.cloudSize][this.cloudSize];
/*     */     
/* 239 */     this.sky = world.getSky();
/* 240 */     this.world = world;
/*     */     
/* 242 */     for (int x = 0; x < this.cloudSize; x++) {
/*     */       
/* 244 */       for (int y = 0; y < this.cloudSize; y++) {
/*     */         
/* 246 */         this.clouds[x][y] = new Cloud();
/* 247 */         this.sortedClouds.add(this.clouds[x][y]);
/*     */       } 
/*     */     } 
/*     */     
/* 251 */     this.combinedVertexBuffer = VertexBuffer.create(VertexBuffer.Usage.SKY, 48 * this.cloudSize * this.cloudSize, true, false, false, true, false, 2, 0, false, true);
/*     */     
/* 253 */     init();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void init() {
/* 259 */     if (GLHelper.useDeferredShading())
/*     */     {
/* 261 */       this.materialSimple = Material.load("material.simple").instance();
/*     */     }
/*     */     
/* 264 */     for (int x = 0; x < 4; x++) {
/*     */       
/* 266 */       for (int y = 0; y < 4; y++) {
/*     */         
/* 268 */         float xx = x / 4.0F;
/* 269 */         float yy = y / 4.0F;
/*     */         
/* 271 */         int i = 0;
/* 272 */         for (int yt = 0; yt < 4; yt++) {
/*     */           
/* 274 */           float y1 = (yt + 0) / 4.0F;
/* 275 */           float y2 = (yt + 1) / 4.0F;
/*     */           
/* 277 */           for (int xt = 0; xt < 5; xt++) {
/*     */             
/* 279 */             float x1 = (xt + 0) / 4.0F;
/* 280 */             if (yt > 0 && yt < 4 && xt == 0) {
/*     */               
/* 282 */               this.verticesCloud[x][y][i++] = x1 * 2.0F - 1.0F;
/* 283 */               this.verticesCloud[x][y][i++] = 0.0F;
/* 284 */               this.verticesCloud[x][y][i++] = y1 * 2.0F - 1.0F;
/* 285 */               this.verticesCloud[x][y][i++] = xx + x1 / 4.0F;
/* 286 */               this.verticesCloud[x][y][i++] = yy + y1 / 4.0F;
/*     */             } 
/* 288 */             this.verticesCloud[x][y][i++] = x1 * 2.0F - 1.0F;
/* 289 */             this.verticesCloud[x][y][i++] = 0.0F;
/* 290 */             this.verticesCloud[x][y][i++] = y1 * 2.0F - 1.0F;
/*     */             
/* 292 */             this.verticesCloud[x][y][i++] = xx + x1 / 4.0F;
/* 293 */             this.verticesCloud[x][y][i++] = yy + y1 / 4.0F;
/* 294 */             this.verticesCloud[x][y][i++] = x1 * 2.0F - 1.0F;
/* 295 */             this.verticesCloud[x][y][i++] = 0.0F;
/* 296 */             this.verticesCloud[x][y][i++] = y2 * 2.0F - 1.0F;
/*     */             
/* 298 */             this.verticesCloud[x][y][i++] = xx + x1 / 4.0F;
/* 299 */             this.verticesCloud[x][y][i++] = yy + y2 / 4.0F;
/* 300 */             if (yt < 3 && xt == 4) {
/*     */               
/* 302 */               this.verticesCloud[x][y][i++] = x1 * 2.0F - 1.0F;
/* 303 */               this.verticesCloud[x][y][i++] = 0.0F;
/* 304 */               this.verticesCloud[x][y][i++] = y2 * 2.0F - 1.0F;
/* 305 */               this.verticesCloud[x][y][i++] = xx + x1 / 4.0F;
/* 306 */               this.verticesCloud[x][y][i++] = yy + y2 / 4.0F;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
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
/*     */   public void tick() {
/* 338 */     if (System.currentTimeMillis() - this.timeLastBaked > 100L) {
/*     */       
/* 340 */       this.xWindO += ((Weather.getInstance()).xWind * 2.0F);
/* 341 */       this.yWindO += ((Weather.getInstance()).yWind * 2.0F);
/*     */       
/* 343 */       float xo = (this.world.getPlayerPosX() - (float)this.xWindO) / 800.0F;
/* 344 */       float yo = (this.world.getPlayerPosY() - (float)this.yWindO) / 800.0F;
/*     */       
/* 346 */       int xx = (int)xo;
/* 347 */       int yy = (int)yo;
/*     */       
/* 349 */       for (int x = 0; x < this.cloudSize; x++) {
/*     */         
/* 351 */         for (int y = 0; y < this.cloudSize; y++) {
/*     */           
/* 353 */           int xc = xx + x - this.cloudSize / 2;
/* 354 */           int yc = yy + y - this.cloudSize / 2;
/* 355 */           this.clouds[xc & this.cloudSize - 1][yc & this.cloudSize - 1].setOffset(xc, yc, xo, yo);
/* 356 */           this.clouds[xc & this.cloudSize - 1][yc & this.cloudSize - 1].gameTick();
/*     */         } 
/*     */       } 
/* 359 */       if (this.needsSorting) {
/*     */         
/* 361 */         Collections.sort(this.sortedClouds);
/* 362 */         this.needsSorting = false;
/*     */       } 
/*     */       
/* 365 */       bakeCombinedMesh(this.skyColor);
/* 366 */       this.timeLastBaked = System.currentTimeMillis();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 376 */     this.sky.getSkyColor(this.skyColor, 0.0F, 3.1415927F, false);
/* 377 */     renderCombined(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderCombined(Queue queue) {
/* 382 */     Primitive p = queue.reservePrimitive();
/* 383 */     p.vertex = this.combinedVertexBuffer;
/* 384 */     p.num = this.combinedNumVertices - 2;
/* 385 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 386 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 387 */     p.alphatest = Primitive.TestFunc.ALWAYS;
/* 388 */     p.alphaval = 0.0F;
/* 389 */     p.setColor(null);
/* 390 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/*     */     
/* 392 */     p.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 393 */     p.depthwrite = false;
/* 394 */     p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.texture.clouds");
/*     */     
/* 396 */     if (this.materialSimple != null) {
/*     */       
/* 398 */       p.materialInstance = this.materialSimple;
/* 399 */       p.program = this.materialSimple.getProgram();
/* 400 */       p.bindings = this.materialSimple.getProgramBindings();
/*     */     } 
/* 402 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bakeCombinedMesh(Color color) {
/* 407 */     float[] pos = new float[3];
/* 408 */     FloatBuffer fb = this.combinedVertexBuffer.lock();
/* 409 */     this.combinedNumVertices = 0;
/*     */     
/* 411 */     for (int i = 0; i < this.sortedClouds.size() - 1; i++) {
/*     */       
/* 413 */       Cloud cloud = this.sortedClouds.get(i);
/*     */       
/* 415 */       if (cloud.a > 0.0F)
/*     */       {
/*     */         
/* 418 */         for (int j = 0; j < 46; j++) {
/*     */           
/* 420 */           pos[0] = this.verticesCloud[cloud.xx][cloud.yy][j * 5];
/* 421 */           pos[1] = this.verticesCloud[cloud.xx][cloud.yy][j * 5 + 1];
/* 422 */           pos[2] = this.verticesCloud[cloud.xx][cloud.yy][j * 5 + 2];
/* 423 */           float tx = this.verticesCloud[cloud.xx][cloud.yy][j * 5 + 3];
/* 424 */           float ty = this.verticesCloud[cloud.xx][cloud.yy][j * 5 + 4];
/*     */           
/* 426 */           transformVert(pos, cloud.modelMatrix);
/* 427 */           fb.put(pos[0]);
/* 428 */           fb.put(pos[1]);
/* 429 */           fb.put(pos[2]);
/* 430 */           fb.put(cloud.c * color.r / 0.75F);
/* 431 */           fb.put(cloud.c * color.g / 0.75F);
/* 432 */           fb.put(cloud.c * color.b / 0.75F);
/* 433 */           fb.put(cloud.a);
/* 434 */           fb.put(tx);
/* 435 */           fb.put(ty);
/* 436 */           this.combinedNumVertices++;
/*     */ 
/*     */           
/* 439 */           if (j == 45 || (i > 0 && j == 0)) {
/*     */             
/* 441 */             fb.put(pos[0]);
/* 442 */             fb.put(pos[1]);
/* 443 */             fb.put(pos[2]);
/* 444 */             fb.put(1.0F);
/* 445 */             fb.put(0.0F);
/* 446 */             fb.put(0.0F);
/* 447 */             fb.put(1.0F);
/* 448 */             fb.put(tx);
/* 449 */             fb.put(ty);
/*     */             
/* 451 */             this.combinedNumVertices++;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 456 */     this.combinedVertexBuffer.unlock();
/*     */   }
/*     */   
/*     */   private void transformVert(float[] vert, Matrix matrix) {
/* 460 */     float tx = vert[0], ty = vert[1], tz = vert[2];
/* 461 */     vert[0] = matrix._m00() * tx + matrix._m10() * ty + matrix._m20() * tz + matrix._m30() * 1.0F;
/* 462 */     vert[1] = matrix._m01() * tx + matrix._m11() * ty + matrix._m21() * tz + matrix._m31() * 1.0F;
/* 463 */     vert[2] = matrix._m02() * tx + matrix._m12() * ty + matrix._m22() * tz + matrix._m32() * 1.0F;
/*     */   }
/*     */   
/*     */   public void renderCloudShadows() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\BasicCloudRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */