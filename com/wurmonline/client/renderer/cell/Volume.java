/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Query;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Volume
/*     */ {
/*     */   public static class OcclusionRender
/*     */     implements Primitive.CustomPrimitive
/*     */   {
/*     */     public void preRender(Primitive primitive) {
/*  43 */       GL11.glColorMask(false, false, false, false);
/*  44 */       GL11.glDepthMask(false);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void postRender(Primitive primitive) {
/*  50 */       GL11.glColorMask(true, true, true, true);
/*  51 */       GL11.glDepthMask(true);
/*     */     }
/*     */   }
/*     */   
/*  55 */   private static final int[] indexArray = new int[] { 0, 1, 1, 2, 2, 3, 3, 0, 4, 5, 5, 6, 6, 7, 7, 4, 0, 7, 1, 6, 2, 5, 3, 4 };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  60 */   private static final float[] vertexArray = new float[] { -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  70 */   private static final float[] vertexArrayQuads = new float[] { -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 111 */   private static final VertexBuffer vertexBuffer = VertexBuffer.create(VertexBuffer.Usage.DEBUG, 8, true, false, false, false, false, 0, 0, false, true); static {
/* 112 */     FloatBuffer vbuf = vertexBuffer.lock();
/* 113 */     vbuf.put(vertexArray);
/* 114 */     vbuf.clear();
/* 115 */     vertexBuffer.unlock();
/*     */   }
/* 117 */   private static final IndexBuffer indexBuffer = IndexBuffer.create(indexArray.length, false, true); static {
/* 118 */     IntBuffer ibo = indexBuffer.lock();
/* 119 */     ibo.put(indexArray);
/* 120 */     ibo.clear();
/* 121 */     indexBuffer.unlock();
/*     */   }
/* 123 */   private static final VertexBuffer quadBuffer = VertexBuffer.create(VertexBuffer.Usage.CORE, 24, true, false, false, false, false, 0, 0, false, true); static {
/* 124 */     FloatBuffer qbuf = quadBuffer.lock();
/* 125 */     qbuf.put(vertexArrayQuads);
/* 126 */     qbuf.clear();
/* 127 */     quadBuffer.unlock();
/*     */   }
/*     */   
/*     */   private static MaterialInstance materialOcclusion;
/* 131 */   private static OcclusionRender occlusionRender = new OcclusionRender();
/* 132 */   private Matrix matrix = null;
/*     */   
/*     */   private boolean dirtyMatrix = false;
/*     */   
/*     */   protected float x0;
/*     */   protected float h0;
/*     */   protected float y0;
/*     */   protected float x1;
/*     */   protected float h1;
/*     */   protected float y1;
/*     */   private boolean empty;
/*     */   private boolean changed;
/*     */   private float radius;
/*     */   
/*     */   public Volume() {
/* 147 */     this.empty = true;
/*     */     
/* 149 */     if (GLHelper.useDeferredShading() && materialOcclusion == null) {
/* 150 */       materialOcclusion = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */   
/*     */   public Volume(float x0, float h0, float y0, float x1, float h1, float y1) {
/* 155 */     this();
/* 156 */     set(x0, h0, y0, x1, h1, y1);
/*     */   }
/*     */ 
/*     */   
/*     */   private void calcRadius() {
/* 161 */     float xd = this.x1 - this.x0;
/* 162 */     float hd = this.h1 - this.h0;
/* 163 */     float yd = this.y1 - this.y0;
/*     */     
/* 165 */     if (xd < 0.0F || hd < 0.0F || yd < 0.0F)
/*     */     {
/* 167 */       GameCrashedException.warn("Inverted volume: " + this);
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
/* 179 */     float side = (xd > yd) ? xd : yd;
/* 180 */     if (hd > side) {
/* 181 */       side = hd;
/*     */     }
/* 183 */     this.radius = side * 1.75F / 2.0F;
/* 184 */     this.dirtyMatrix = true;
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
/*     */   public final void growToFit(float x0, float h0, float y0, float x1, float h1, float y1) {
/* 201 */     if (this.empty) {
/*     */       
/* 203 */       set(x0, h0, y0, x1, h1, y1);
/*     */       
/*     */       return;
/*     */     } 
/* 207 */     if (this.x0 > x0) {
/*     */       
/* 209 */       this.x0 = x0;
/* 210 */       this.changed = true;
/*     */     } 
/* 212 */     if (this.x1 < x1) {
/*     */       
/* 214 */       this.x1 = x1;
/* 215 */       this.changed = true;
/*     */     } 
/* 217 */     if (this.h0 > h0) {
/*     */       
/* 219 */       this.h0 = h0;
/* 220 */       this.changed = true;
/*     */     } 
/* 222 */     if (this.h1 < h1) {
/*     */       
/* 224 */       this.h1 = h1;
/* 225 */       this.changed = true;
/*     */     } 
/* 227 */     if (this.y0 > y0) {
/*     */       
/* 229 */       this.y0 = y0;
/* 230 */       this.changed = true;
/*     */     } 
/* 232 */     if (this.y1 < y1) {
/*     */       
/* 234 */       this.y1 = y1;
/* 235 */       this.changed = true;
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
/*     */   public final void growToFit(float x, float h, float y) {
/* 248 */     growToFit(x, h, y, x, h, y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void growToFit(Volume v) {
/* 257 */     if (v.empty) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 262 */     growToFit(v.x0, v.h0, v.y0, v.x1, v.h1, v.y1);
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
/*     */   public final void set(float x0, float h0, float y0, float x1, float h1, float y1) {
/* 278 */     float diff = Math.abs(this.x0 - x0) + Math.abs(this.h0 - h0) + Math.abs(this.y0 - y0) + Math.abs(this.x1 - x1) + Math.abs(this.h1 - h1) + Math.abs(this.y1 - y1);
/*     */     
/* 280 */     if (this.empty || diff > 0.01F) {
/*     */       
/* 282 */       this.x0 = x0;
/* 283 */       this.h0 = h0;
/* 284 */       this.y0 = y0;
/* 285 */       this.x1 = x1;
/* 286 */       this.h1 = h1;
/* 287 */       this.y1 = y1;
/* 288 */       this.changed = true;
/* 289 */       this.empty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setEmpty() {
/* 298 */     this.empty = true;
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
/*     */   public float getDistance(float x, float h, float y) {
/* 313 */     float xd = 0.0F;
/* 314 */     if (x < this.x0)
/* 315 */       xd = this.x0 - x; 
/* 316 */     if (x > this.x1) {
/* 317 */       xd = x - this.x1;
/*     */     }
/* 319 */     float hd = 0.0F;
/* 320 */     if (h < this.h0)
/* 321 */       hd = this.h0 - h; 
/* 322 */     if (h > this.h1) {
/* 323 */       hd = h - this.h1;
/*     */     }
/* 325 */     float yd = 0.0F;
/* 326 */     if (y < this.y0)
/* 327 */       yd = this.y0 - y; 
/* 328 */     if (y > this.y1) {
/* 329 */       yd = y - this.y1;
/*     */     }
/* 331 */     return (float)Math.sqrt((xd * xd + hd * hd + yd * yd));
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
/*     */   public final boolean isVisible(Frustum frustum) {
/* 343 */     if (this.empty)
/*     */     {
/* 345 */       return false;
/*     */     }
/*     */     
/* 348 */     if (this.changed) {
/*     */       
/* 350 */       calcRadius();
/* 351 */       this.changed = false;
/*     */     } 
/*     */     
/* 354 */     int sphereVisibility = frustum.sphereInFrustum((this.x0 + this.x1) / 2.0F, (this.h0 + this.h1) / 2.0F, (this.y0 + this.y1) / 2.0F, this.radius);
/* 355 */     if (sphereVisibility == 2)
/* 356 */       return true; 
/* 357 */     if (sphereVisibility == 0) {
/* 358 */       return false;
/*     */     }
/* 360 */     return frustum.boxInFrustumQuick(this.x0, this.h0, this.y0, this.x1, this.h1, this.y1);
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getRadius() {
/* 365 */     if (this.changed) {
/*     */       
/* 367 */       calcRadius();
/* 368 */       this.changed = false;
/*     */     } 
/* 370 */     return this.radius;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsPoint(float xPlayer, float hPlayer, float yPlayer) {
/* 375 */     if (xPlayer < this.x0) return false; 
/* 376 */     if (xPlayer > this.x1) return false; 
/* 377 */     if (hPlayer < this.h0) return false; 
/* 378 */     if (hPlayer > this.h1) return false; 
/* 379 */     if (yPlayer < this.y0) return false; 
/* 380 */     if (yPlayer > this.y1) return false; 
/* 381 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsSphere(float x, float h, float y, float radius) {
/* 386 */     float distSquared = 0.0F;
/* 387 */     if (x < this.x0) { distSquared += (x - this.x0) * (x - this.x0); }
/* 388 */     else if (x > this.x1) { distSquared += (x - this.x1) * (x - this.x1); }
/* 389 */      if (h < this.h0) { distSquared += (h - this.h0) * (h - this.h0); }
/* 390 */     else if (h > this.h1) { distSquared += (h - this.h1) * (h - this.h1); }
/* 391 */      if (y < this.y0) { distSquared += (y - this.y0) * (y - this.y0); }
/* 392 */     else if (y > this.y1) { distSquared += (y - this.y1) * (y - this.y1); }
/* 393 */      return (distSquared <= radius * radius);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getSizeX() {
/* 401 */     return this.empty ? 0.0F : (this.x1 - this.x0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getSizeH() {
/* 408 */     return this.empty ? 0.0F : (this.h1 - this.h0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getSizeY() {
/* 415 */     return this.empty ? 0.0F : (this.y1 - this.y0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCenterX() {
/* 423 */     return this.empty ? 0.0F : ((this.x1 + this.x0) / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCenterH() {
/* 430 */     return this.empty ? 0.0F : ((this.h1 + this.h0) / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCenterY() {
/* 437 */     return this.empty ? 0.0F : ((this.y1 + this.y0) / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getBoxTop() {
/* 445 */     return this.h1;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void renderForOcclusion(Queue queue, Query query, World world) {
/* 450 */     if (this.empty) {
/*     */       return;
/*     */     }
/* 453 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 455 */     prim.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 456 */     prim.custom = occlusionRender;
/* 457 */     prim.type = Primitive.Type.QUADS;
/* 458 */     prim.num = 6;
/* 459 */     prim.nolight = true;
/* 460 */     prim.texture[0] = null;
/* 461 */     prim.twosided = true;
/* 462 */     prim.blendmode = Primitive.BlendMode.OPAQUE;
/* 463 */     prim.query = query;
/* 464 */     prim.vertex = quadBuffer;
/*     */     
/* 466 */     if (materialOcclusion != null) {
/*     */       
/* 468 */       prim.materialInstance = materialOcclusion;
/* 469 */       prim.program = materialOcclusion.getProgram();
/* 470 */       prim.bindings = materialOcclusion.getProgramBindings();
/*     */     } 
/* 472 */     queue.queue(prim, getMatrix(world));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void renderAABB(Queue queue, boolean visible, World world) {
/* 480 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 482 */     prim.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 483 */     prim.vertex = vertexBuffer;
/* 484 */     prim.index = indexBuffer;
/* 485 */     prim.type = Primitive.Type.LINES;
/* 486 */     prim.num = 12;
/* 487 */     prim.nolight = true;
/* 488 */     prim.texture[0] = null;
/* 489 */     prim.r = !visible ? 1.0F : 0.0F;
/* 490 */     prim.g = visible ? 1.0F : 0.0F;
/* 491 */     prim.b = 0.0F;
/* 492 */     prim.a = 1.0F;
/*     */     
/* 494 */     queue.queue(prim, getMatrix(world));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void renderAABB(Queue queue, boolean visible, Matrix matrix) {
/* 503 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 505 */     prim.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 506 */     prim.vertex = vertexBuffer;
/* 507 */     prim.index = indexBuffer;
/* 508 */     prim.type = Primitive.Type.LINES;
/* 509 */     prim.num = 12;
/* 510 */     prim.nolight = true;
/* 511 */     prim.texture[0] = null;
/* 512 */     prim.r = !visible ? 1.0F : 0.0F;
/* 513 */     prim.g = visible ? 1.0F : 0.0F;
/* 514 */     prim.b = 0.0F;
/* 515 */     prim.a = 1.0F;
/*     */     
/* 517 */     Matrix model = Matrix.createIdentity();
/* 518 */     model.fromTranslationRotationAndNonUniformScale((this.x0 + this.x1) / 2.0F, (this.h0 + this.h1) / 2.0F, (this.y0 + this.y1) / 2.0F, 0.0F, 0.0F, 0.0F, (this.x1 - this.x0) / 2.0F, (this.h1 - this.h0) / 2.0F, (this.y1 - this.y0) / 2.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 527 */     Matrix result = new Matrix();
/* 528 */     Matrix.mult(matrix, model, result);
/* 529 */     queue.queue(prim, result);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getMatrix(World world) {
/* 534 */     if (this.dirtyMatrix)
/* 535 */       prepareMatrix(world); 
/* 536 */     this.dirtyMatrix = false;
/* 537 */     return this.matrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareMatrix(World world) {
/* 542 */     if (this.matrix == null) {
/* 543 */       this.matrix = new Matrix();
/*     */     } else {
/* 545 */       this.matrix.identity();
/* 546 */     }  this.matrix.fromTranslationRotationAndNonUniformScale((this.x0 + this.x1) / 2.0F - world
/* 547 */         .getRenderOriginX(), (this.h0 + this.h1) / 2.0F, (this.y0 + this.y1) / 2.0F - world
/*     */         
/* 549 */         .getRenderOriginY(), 0.0F, 0.0F, 0.0F, (this.x1 - this.x0) / 2.0F, (this.h1 - this.h0) / 2.0F, (this.y1 - this.y0) / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 559 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 561 */       return "[" + this.x0 + ", " + this.h0 + ", " + this.y0 + " -> " + this.x1 + ", " + this.h1 + ", " + this.y1 + "]";
/*     */     }
/* 563 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX0() {
/* 568 */     return this.x0;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getH0() {
/* 573 */     return this.h0;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY0() {
/* 578 */     return this.y0;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX1() {
/* 583 */     return this.x1;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getH1() {
/* 588 */     return this.h1;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY1() {
/* 593 */     return this.y1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\Volume.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */