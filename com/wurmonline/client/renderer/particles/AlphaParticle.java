/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AlphaParticle
/*     */   extends Particle
/*     */   implements Comparable<AlphaParticle>
/*     */ {
/*     */   public static final int BLEND_ALPHA = 0;
/*     */   public static final int BLEND_ADDITIVE = 1;
/*     */   public static final int BLEND_INVERT = 2;
/*     */   public static boolean batchRender = false;
/*  27 */   private static long counter = 0L;
/*  28 */   private final long c = counter++;
/*     */   
/*     */   private boolean xFlip = false;
/*     */   
/*     */   private float distance;
/*     */   private final int blendMode;
/*     */   private ResourceTexture texture;
/*  35 */   private final IFloat size = new IFloat();
/*  36 */   private final IFloat r = new IFloat();
/*  37 */   private final IFloat g = new IFloat();
/*  38 */   private final IFloat b = new IFloat();
/*  39 */   private final IFloat a = new IFloat();
/*     */   
/*     */   protected final World world;
/*     */   
/*     */   private Matrix matrix;
/*     */   private VertexBuffer vbo;
/*     */   private boolean hasTexCoord = false;
/*  46 */   private float[] texCoords = new float[8];
/*     */   
/*     */   private static boolean initBuffers = true;
/*     */   
/*     */   private static VertexBuffer vboFan;
/*     */   private static VertexBuffer vboStrip;
/*  52 */   private float rotation = 0.0F;
/*     */   
/*  54 */   private int layer = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public AlphaParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/*  59 */     super(world, x, y, h, life, random);
/*  60 */     this.world = world;
/*  61 */     this.matrix = Matrix.createIdentity();
/*  62 */     this.blendMode = blendMode;
/*     */     
/*  64 */     if (!batchRender) {
/*     */       
/*  66 */       this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, false, false, false, 2, 0, false, true);
/*  67 */       if (initBuffers) {
/*  68 */         buildBuffers();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/*  75 */     if (!batchRender)
/*  76 */       this.vbo.delete(); 
/*  77 */     this.matrix.delete();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void render(Queue queue, float frac, Cell cell) {
/*  86 */     if (batchRender) {
/*     */       return;
/*     */     }
/*  89 */     Primitive p = queue.reservePrimitive();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     p.twosided = true;
/*  95 */     p.depthwrite = false;
/*  96 */     p.depthtest = Primitive.TestFunc.LESSEQUAL;
/*     */     
/*  98 */     p.lightManager = null;
/*  99 */     p.nofog = true;
/* 100 */     p.nolight = true;
/*     */     
/* 102 */     if (this.blendMode == 1) {
/* 103 */       p.blendmode = Primitive.BlendMode.ALPHAADD;
/* 104 */     } else if (this.blendMode == 2) {
/* 105 */       p.blendmode = Primitive.BlendMode.INVERT;
/*     */     } else {
/* 107 */       p.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */     } 
/* 109 */     p.r = getR().getValue(frac);
/* 110 */     p.g = getG().getValue(frac);
/* 111 */     p.b = getB().getValue(frac);
/* 112 */     p.a = getA().getValue(frac);
/* 113 */     p.texture[0] = (Texture)this.texture;
/*     */     
/* 115 */     if (this.hasTexCoord) {
/*     */       
/* 117 */       p.type = Primitive.Type.QUADS;
/* 118 */       p.num = 1;
/* 119 */       p.vertex = this.vbo;
/* 120 */       p.index = null;
/* 121 */       p.program = null;
/* 122 */       queue.queue(p, this.matrix);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 127 */       Primitive pfan = queue.reservePrimitive();
/* 128 */       pfan.copyFromExceptBuffers(p);
/* 129 */       pfan.type = Primitive.Type.TRIANGLEFAN;
/* 130 */       pfan.num = 10;
/* 131 */       pfan.vertex = vboFan;
/* 132 */       pfan.index = null;
/* 133 */       pfan.program = null;
/* 134 */       queue.queue(pfan, this.matrix);
/*     */       
/* 136 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 137 */       p.num = 20;
/* 138 */       p.vertex = vboStrip;
/* 139 */       p.index = null;
/* 140 */       p.program = null;
/* 141 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 148 */     boolean ret = super.gameTick();
/* 149 */     float frac = this.world.getTickFraction();
/* 150 */     float cursize = getSize().getValue(frac) * 0.5F;
/*     */     
/* 152 */     if (!batchRender)
/*     */     {
/* 154 */       this.matrix.fromTranslationRotationAndNonUniformScale(
/* 155 */           getXValue(frac), getHValue(frac), getYValue(frac), 
/* 156 */           -((float)Math.toRadians(this.world.getPlayerRotY())), -((float)Math.toRadians(this.world.getPlayerRotX())), (float)Math.toRadians(this.rotation), this.xFlip ? -cursize : cursize, cursize, cursize);
/*     */     }
/*     */     
/* 159 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   protected final float interp(float src, float dst, float frac) {
/* 164 */     return (dst - src) * frac + src;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getBlendMode() {
/* 169 */     return this.blendMode;
/*     */   }
/*     */ 
/*     */   
/*     */   public final ResourceTexture getTexture() {
/* 174 */     return this.texture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setTexture(String texture) {
/* 180 */     this.texture = ResourceTextureLoader.getNowrapLinearTexture(texture);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void calcDistance(float xCam, float yCam, float hCam, float alpha) {
/* 190 */     float xd1 = xCam - getXValue(alpha);
/* 191 */     float yd1 = yCam - getYValue(alpha);
/* 192 */     float hd1 = hCam - getHValue(alpha);
/*     */     
/* 194 */     this.distance = xd1 * xd1 + yd1 * yd1 + hd1 * hd1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int compareTo(AlphaParticle o) {
/* 200 */     return Float.compare(o.distance, this.distance);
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
/*     */   public final boolean isVisible(Frustum frustum, float alpha) {
/* 215 */     return (frustum.sphereInFrustum(getXValue(alpha), getHValue(alpha), getYValue(alpha), this.size.getValue(alpha)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getR() {
/* 223 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getG() {
/* 231 */     return this.g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getB() {
/* 239 */     return this.b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getA() {
/* 247 */     return this.a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getSize() {
/* 255 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setXFlip(boolean aXFlip) {
/* 264 */     this.xFlip = aXFlip;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean getXFlip() {
/* 269 */     return this.xFlip;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTexCoord(float[] textureCoord) {
/* 274 */     if (textureCoord == null) {
/*     */       
/* 276 */       this.hasTexCoord = false;
/*     */       
/*     */       return;
/*     */     } 
/* 280 */     this.hasTexCoord = true;
/* 281 */     if (batchRender) {
/*     */       
/* 283 */       this.texCoords = textureCoord;
/*     */       
/*     */       return;
/*     */     } 
/* 287 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/* 289 */     vertex.put(0.5F); vertex.put(0.5F); vertex.put(0.0F);
/* 290 */     vertex.put(textureCoord[0]); vertex.put(textureCoord[1]);
/*     */     
/* 292 */     vertex.put(-0.5F); vertex.put(0.5F); vertex.put(0.0F);
/* 293 */     vertex.put(textureCoord[2]); vertex.put(textureCoord[3]);
/*     */     
/* 295 */     vertex.put(-0.5F); vertex.put(-0.5F); vertex.put(0.0F);
/* 296 */     vertex.put(textureCoord[4]); vertex.put(textureCoord[5]);
/*     */     
/* 298 */     vertex.put(0.5F); vertex.put(-0.5F); vertex.put(0.0F);
/* 299 */     vertex.put(textureCoord[6]); vertex.put(textureCoord[7]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 317 */     this.vbo.unlock();
/*     */     
/* 319 */     this.hasTexCoord = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getTexCoord() {
/* 324 */     return this.texCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasTexCoords() {
/* 329 */     return this.hasTexCoord;
/*     */   }
/*     */ 
/*     */   
/*     */   private synchronized void buildBuffers() {
/* 334 */     if (!initBuffers)
/*     */       return; 
/* 336 */     initBuffers = false;
/*     */     
/* 338 */     vboFan = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 12, true, false, true, false, false, 2, 0, false, true);
/* 339 */     vboStrip = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 22, true, false, true, false, false, 2, 0, false, true);
/*     */     
/* 341 */     FloatBuffer vfan = vboFan.lock();
/* 342 */     vfan.put(0.0F); vfan.put(0.0F); vfan.put(0.0F);
/* 343 */     vfan.put(0.0F); vfan.put(0.0F); vfan.put(1.0F);
/* 344 */     vfan.put(0.5F); vfan.put(0.5F);
/*     */     
/* 346 */     for (int dir = 0; dir <= 10; dir++) {
/*     */       
/* 348 */       float x = (float)Math.sin((dir / 10.0F) * Math.PI * 2.0D);
/* 349 */       float y = (float)Math.cos((dir / 10.0F) * Math.PI * 2.0D);
/* 350 */       vfan.put(x * 0.5F); vfan.put(y * 0.5F); vfan.put(0.0F);
/* 351 */       vfan.put(x * 0.72F); vfan.put(y * 0.72F); vfan.put(0.72F);
/* 352 */       vfan.put(0.5F + x / 4.0F); vfan.put(0.5F - y / 4.0F);
/*     */     } 
/* 354 */     vboFan.unlock();
/*     */     
/* 356 */     FloatBuffer vstrip = vboStrip.lock();
/*     */     
/* 358 */     for (int i = 0; i <= 10; i++) {
/*     */       
/* 360 */       float x = (float)Math.sin((i / 10.0F) * Math.PI * 2.0D);
/* 361 */       float y = (float)Math.cos((i / 10.0F) * Math.PI * 2.0D);
/* 362 */       vstrip.put(x * 0.5F); vstrip.put(y * 0.5F); vstrip.put(0.0F);
/* 363 */       vstrip.put(x * 0.72F); vstrip.put(y * 0.72F); vstrip.put(0.72F);
/* 364 */       vstrip.put(0.5F + x / 4.0F); vstrip.put(0.5F - y / 4.0F);
/*     */       
/* 366 */       float nx = x;
/* 367 */       float ny = y;
/* 368 */       x *= 2.0F;
/* 369 */       y *= 2.0F;
/* 370 */       if (x > 1.0F) {
/*     */         
/* 372 */         y /= x;
/* 373 */         x /= x;
/*     */       } 
/* 375 */       if (y > 1.0F) {
/*     */         
/* 377 */         x /= y;
/* 378 */         y /= y;
/*     */       } 
/* 380 */       if (x < -1.0F) {
/*     */         
/* 382 */         y /= -x;
/* 383 */         x /= -x;
/*     */       } 
/* 385 */       if (y < -1.0F) {
/*     */         
/* 387 */         x /= -y;
/* 388 */         y /= -y;
/*     */       } 
/* 390 */       vstrip.put(x); vstrip.put(y); vstrip.put(0.0F);
/* 391 */       vstrip.put(nx); vstrip.put(ny); vstrip.put(0.0F);
/* 392 */       vstrip.put(0.5F + x / 2.0F); vstrip.put(0.5F - y / 2.0F);
/*     */     } 
/* 394 */     vboStrip.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotation() {
/* 399 */     return this.rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotation(float rotation) {
/* 404 */     this.rotation = rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getMatrix() {
/* 409 */     return this.matrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLayer(int layer) {
/* 414 */     this.layer = layer;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLayer() {
/* 419 */     return this.layer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\AlphaParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */