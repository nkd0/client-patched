/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Primitive
/*     */   extends RenderState
/*     */ {
/*     */   public Type type;
/*     */   public VertexBuffer vertex;
/*     */   public IndexBuffer index;
/*     */   public int offset;
/*     */   public int num;
/*     */   
/*     */   public static interface CustomPrimitive
/*     */   {
/*     */     void preRender(Primitive param1Primitive);
/*     */     
/*     */     void postRender(Primitive param1Primitive);
/*     */   }
/*     */   
/*     */   public enum Type
/*     */   {
/*  66 */     TRIANGLES,
/*     */     
/*  68 */     TRIANGLESTRIP,
/*     */     
/*  70 */     TRIANGLEFAN,
/*     */     
/*  72 */     LINES,
/*     */     
/*  74 */     LINELOOP,
/*     */     
/*  76 */     LINESTRIP,
/*     */     
/*  78 */     POINTS,
/*     */     
/*  80 */     QUADS,
/*     */     
/*  82 */     QUADSTRIP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum BlendMode
/*     */   {
/*  93 */     OPAQUE,
/*     */     
/*  95 */     MODULATE,
/*     */     
/*  97 */     ADD,
/*     */     
/*  99 */     ALPHABLEND,
/*     */     
/* 101 */     ALPHAADD,
/*     */     
/* 103 */     INVERT,
/*     */     
/* 105 */     DSTINVERT,
/*     */     
/* 107 */     SELFMODULATEADD,
/*     */     
/* 109 */     SELFMULTADD;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum TestFunc
/*     */   {
/* 119 */     ALWAYS,
/*     */     
/* 121 */     GREATER,
/*     */     
/* 123 */     GREATEREQUAL,
/*     */     
/* 125 */     EQUAL,
/*     */     
/* 127 */     LESSEQUAL,
/*     */     
/* 129 */     LESS,
/*     */     
/* 131 */     NEVER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum TexEnv
/*     */   {
/* 141 */     REPLACE,
/*     */     
/* 143 */     MODULATE,
/*     */     
/* 145 */     DOT3;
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
/* 159 */   public Texture[] texture = new Texture[8];
/*     */   
/* 161 */   public TexEnv[] texenv = new TexEnv[8];
/*     */   
/* 163 */   public Matrix texturematrix = null;
/*     */   
/*     */   public float r;
/*     */   
/*     */   public float g;
/*     */   
/*     */   public float b;
/*     */   
/*     */   public float a;
/*     */   
/*     */   public Color secondaryColor;
/*     */   
/*     */   public Color materialColor;
/*     */   
/*     */   public Color emissive;
/*     */   
/*     */   public Color specular;
/*     */   
/*     */   public float shininess;
/*     */   
/*     */   public float depthOffset;
/*     */   
/*     */   public Program program;
/*     */   
/*     */   public ProgramBindings bindings;
/*     */   
/*     */   public MaterialInstance multipass;
/*     */   
/*     */   public LightManager lightManager;
/*     */   
/*     */   public int numSecondaryLights;
/*     */   
/*     */   public boolean destroyBuffers;
/*     */   
/*     */   public CustomPrimitive custom;
/*     */   
/*     */   public ScissorControl.ClipRect clipRect;
/*     */   
/*     */   public Query query;
/*     */   public int rarity;
/*     */   public MaterialInstance materialInstance;
/*     */   public MaterialInstance materialInstanceInstanced;
/* 205 */   public int instanceCount = 1;
/*     */ 
/*     */   
/*     */   public UniformBuffer ubo;
/*     */ 
/*     */   
/*     */   public int statesort;
/*     */ 
/*     */   
/*     */   public Matrix model;
/*     */ 
/*     */   
/*     */   public Matrix modelview;
/*     */ 
/*     */   
/*     */   public Matrix mvp;
/*     */   
/*     */   public boolean queued;
/*     */   
/*     */   public static VertexBuffer staticVertexSquare2D;
/*     */   
/*     */   public static VertexBuffer staticVertexSquareVerticalFlip2D;
/*     */   
/*     */   public static VertexBuffer staticVertexSquareCentered2D;
/*     */   
/*     */   protected static VertexBuffer sphereVertexBuffer;
/*     */   
/*     */   protected static IndexBuffer sphereIndexBuffer;
/*     */   
/*     */   protected static VertexBuffer boxVertexBuffer;
/*     */   
/*     */   protected static IndexBuffer boxIndexBuffer;
/*     */   
/* 238 */   private static RenderState defaultState = new RenderState();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initializeResources() {
/* 245 */     staticVertexSquare2D = VertexBuffer.create(VertexBuffer.Usage.CORE, 4, true, false, false, false, false, 4, 0, false, true);
/*     */     
/* 247 */     FloatBuffer vdata = staticVertexSquare2D.lock();
/* 248 */     vdata.put(new float[] { 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 255 */     staticVertexSquare2D.unlock();
/*     */     
/* 257 */     staticVertexSquareVerticalFlip2D = VertexBuffer.create(VertexBuffer.Usage.CORE, 4, true, false, false, false, false, 4, 0, false, true);
/*     */     
/* 259 */     vdata = staticVertexSquareVerticalFlip2D.lock();
/* 260 */     vdata.put(new float[] { 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     staticVertexSquareVerticalFlip2D.unlock();
/*     */     
/* 269 */     staticVertexSquareCentered2D = VertexBuffer.create(VertexBuffer.Usage.CORE, 4, true, false, false, false, false, 4, 0, false, true);
/*     */     
/* 271 */     vdata = staticVertexSquareCentered2D.lock();
/* 272 */     vdata.put(new float[] { -1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, -1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, -1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     staticVertexSquareCentered2D.unlock();
/*     */     
/* 281 */     sphereVertexBuffer = VertexBuffer.create(VertexBuffer.Usage.DEBUG, 12, true, false, false, false, false, 0, 0, false, true);
/* 282 */     FloatBuffer vbuf = sphereVertexBuffer.lock();
/*     */ 
/*     */     
/* 285 */     float t = (float)(1.0D + Math.sqrt(5.0D)) / 2.0F;
/* 286 */     RenderVector v = new RenderVector(1.0F, t, 0.0F);
/* 287 */     v.normalize();
/*     */     
/* 289 */     vbuf.put(new float[] { 
/* 290 */           -v.getX(), v.getY(), 0.0F, v
/* 291 */           .getX(), v.getY(), 0.0F, 
/* 292 */           -v.getX(), -v.getY(), 0.0F, v
/* 293 */           .getX(), -v.getY(), 0.0F, 0.0F, 
/*     */           
/* 295 */           -v.getX(), v.getY(), 0.0F, v
/* 296 */           .getX(), v.getY(), 0.0F, 
/* 297 */           -v.getX(), -v.getY(), 0.0F, v
/* 298 */           .getX(), -v.getY(), v
/*     */           
/* 300 */           .getY(), 0.0F, -v.getX(), v
/* 301 */           .getY(), 0.0F, v.getX(), 
/* 302 */           -v.getY(), 0.0F, -v.getX(), 
/* 303 */           -v.getY(), 0.0F, v.getX() });
/*     */ 
/*     */     
/* 306 */     sphereVertexBuffer.unlock();
/*     */     
/* 308 */     sphereIndexBuffer = IndexBuffer.create(49, false, true);
/* 309 */     IntBuffer ibuf = sphereIndexBuffer.lock();
/* 310 */     ibuf.put(new int[] { 0, 1, 7, 0, 7, 10, 0, 10, 11, 0, 11, 5, 0, 5, 1, 0, 5, 9, 1, 5, 9, 5, 4, 9, 4, 3, 9, 8, 3, 9, 1, 8, 9, 3, 2, 3, 6, 2, 6, 10, 2, 10, 11, 2, 11, 4, 2, 4, 3 });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 334 */     sphereIndexBuffer.unlock();
/*     */     
/* 336 */     boxVertexBuffer = VertexBuffer.create(VertexBuffer.Usage.CORE, 8, true, false, false, false, false, 0, 0, false, true);
/*     */     
/* 338 */     FloatBuffer floatBuffer1 = boxVertexBuffer.lock();
/* 339 */     floatBuffer1.put(new float[] { -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 350 */     boxVertexBuffer.unlock();
/*     */     
/* 352 */     boxIndexBuffer = IndexBuffer.create(24, false, true);
/* 353 */     ibuf = boxIndexBuffer.lock();
/* 354 */     ibuf.put(new int[] { 0, 1, 1, 2, 2, 3, 3, 0, 4, 5, 5, 6, 6, 7, 7, 4, 0, 4, 1, 5, 2, 6, 3, 7 });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 360 */     boxIndexBuffer.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void finalizeResources() {
/* 368 */     staticVertexSquare2D.delete();
/* 369 */     staticVertexSquareVerticalFlip2D.delete();
/* 370 */     staticVertexSquareCentered2D.delete();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Primitive() {
/* 378 */     this.type = Type.TRIANGLES;
/* 379 */     this.vertex = null;
/* 380 */     this.index = null;
/* 381 */     this.offset = 0;
/* 382 */     this.num = 0;
/* 383 */     this.r = this.g = this.b = this.a = 1.0F;
/* 384 */     this.blendmode = BlendMode.OPAQUE;
/* 385 */     this.alphatest = TestFunc.ALWAYS;
/* 386 */     this.alphaval = 0.0F;
/* 387 */     this.texenv[0] = TexEnv.MODULATE;
/* 388 */     this.texenv[1] = TexEnv.MODULATE;
/* 389 */     this.texturematrix = null;
/* 390 */     this.depthwrite = true;
/* 391 */     this.depthtest = TestFunc.LESSEQUAL;
/* 392 */     this.depthOffset = 0.0F;
/* 393 */     this.twosided = false;
/* 394 */     this.statesort = 0;
/* 395 */     this.destroyBuffers = false;
/*     */     
/* 397 */     Backend.primitiveAllocs++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Primitive(Primitive p) {
/* 406 */     copyFrom(p);
/*     */     
/* 408 */     Backend.primitiveAllocs++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setVertex(VertexBuffer vertex) {
/* 417 */     this.vertex = vertex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setIndex(IndexBuffer index) {
/* 426 */     this.index = index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setTexture(int unit, Texture texture) {
/* 436 */     this.texture[unit] = texture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setBlendMode(BlendMode mode) {
/* 445 */     this.blendmode = mode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setType(Type type) {
/* 454 */     this.type = type;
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
/*     */   public final void calcState() {
/* 473 */     int sort = 0;
/* 474 */     if (!this.depthwrite)
/* 475 */       sort |= 0x40000000; 
/* 476 */     if (this.blendmode != BlendMode.OPAQUE)
/* 477 */       sort |= 0x20000000; 
/* 478 */     if (this.program != null)
/* 479 */       sort |= (this.program.getId() & 0x1FF) << 20; 
/* 480 */     if (this.texture[0] != null)
/* 481 */       sort |= (this.texture[0].getId() & 0x3FF) << 10; 
/* 482 */     sort |= (this.num & 0x1FF) << 0;
/*     */     
/* 484 */     this.statesort = sort;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void copyFrom(Primitive p) {
/* 493 */     this.type = p.type;
/* 494 */     this.vertex = p.vertex;
/* 495 */     this.index = p.index;
/* 496 */     this.offset = p.offset;
/* 497 */     this.num = p.num;
/* 498 */     this.blendmode = p.blendmode;
/* 499 */     this.alphatest = p.alphatest;
/* 500 */     this.alphaval = p.alphaval;
/* 501 */     for (int i = 0; i < p.texture.length; i++) {
/*     */       
/* 503 */       this.texture[i] = p.texture[i];
/* 504 */       this.texenv[i] = p.texenv[i];
/*     */     } 
/* 506 */     this.texturematrix = (p.texturematrix != null) ? ((this.texturematrix != null) ? this.texturematrix.set(p.texturematrix) : new Matrix(p.texturematrix)) : null;
/* 507 */     this.depthwrite = p.depthwrite;
/* 508 */     this.depthtest = p.depthtest;
/* 509 */     this.depthOffset = p.depthOffset;
/* 510 */     this.twosided = p.twosided;
/* 511 */     this.r = p.r; this.g = p.g; this.b = p.b; this.a = p.a;
/* 512 */     this.statesort = p.statesort;
/* 513 */     this.emissive = p.emissive;
/* 514 */     this.specular = p.specular;
/* 515 */     this.shininess = p.shininess;
/* 516 */     this.program = p.program;
/* 517 */     this.bindings = p.bindings;
/* 518 */     this.lightManager = p.lightManager;
/* 519 */     this.numSecondaryLights = p.numSecondaryLights;
/* 520 */     this.multipass = p.multipass;
/* 521 */     this.destroyBuffers = false;
/* 522 */     this.custom = p.custom;
/* 523 */     this.clipRect = p.clipRect;
/* 524 */     this.rarity = p.rarity;
/* 525 */     this.materialInstance = p.materialInstance;
/* 526 */     this.materialInstanceInstanced = p.materialInstanceInstanced;
/* 527 */     this.nolight = p.nolight;
/* 528 */     this.instanceCount = p.instanceCount;
/* 529 */     this.ubo = p.ubo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void copyFromExceptBuffers(Primitive p) {
/* 538 */     this.type = p.type;
/* 539 */     this.offset = p.offset;
/* 540 */     this.num = p.num;
/* 541 */     this.blendmode = p.blendmode;
/* 542 */     this.alphatest = p.alphatest;
/* 543 */     this.alphaval = p.alphaval;
/* 544 */     for (int i = 0; i < p.texture.length; i++) {
/*     */       
/* 546 */       this.texture[i] = p.texture[i];
/* 547 */       this.texenv[i] = p.texenv[i];
/*     */     } 
/* 549 */     this.texturematrix = (p.texturematrix != null) ? ((this.texturematrix != null) ? this.texturematrix.set(p.texturematrix) : new Matrix(p.texturematrix)) : null;
/* 550 */     this.depthwrite = p.depthwrite;
/* 551 */     this.depthtest = p.depthtest;
/* 552 */     this.twosided = p.twosided;
/* 553 */     this.r = p.r; this.g = p.g; this.b = p.b; this.a = p.a;
/* 554 */     this.statesort = p.statesort;
/* 555 */     this.emissive = p.emissive;
/* 556 */     this.specular = p.specular;
/* 557 */     this.shininess = p.shininess;
/* 558 */     this.program = p.program;
/* 559 */     this.bindings = p.bindings;
/* 560 */     this.lightManager = p.lightManager;
/* 561 */     this.numSecondaryLights = p.numSecondaryLights;
/* 562 */     this.multipass = p.multipass;
/* 563 */     this.destroyBuffers = false;
/* 564 */     this.custom = p.custom;
/* 565 */     this.clipRect = p.clipRect;
/* 566 */     this.instanceCount = p.instanceCount;
/* 567 */     this.ubo = p.ubo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void copyStateFrom(RenderState state) {
/* 576 */     this.blendmode = state.blendmode;
/* 577 */     this.alphatest = state.alphatest;
/* 578 */     this.alphaval = state.alphaval;
/* 579 */     this.depthwrite = state.depthwrite;
/* 580 */     this.depthtest = state.depthtest;
/* 581 */     this.depthOffset = state.depthOffset;
/* 582 */     this.twosided = state.twosided;
/* 583 */     this.custom = state.customstate;
/* 584 */     this.nolight = state.nolight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setDefaultState() {
/* 592 */     copyStateFrom(defaultState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setColor(Color color) {
/* 601 */     if (color == null) {
/*     */       
/* 603 */       this.r = this.g = this.b = this.a = 1.0F;
/*     */     }
/*     */     else {
/*     */       
/* 607 */       this.r = color.r;
/* 608 */       this.g = color.g;
/* 609 */       this.b = color.b;
/* 610 */       this.a = color.a;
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
/*     */   public final void setColor(float cr, float cg, float cb, float ca) {
/* 623 */     this.r = cr;
/* 624 */     this.g = cg;
/* 625 */     this.b = cb;
/* 626 */     this.a = ca;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clearTextures() {
/* 634 */     for (int i = 0; i < this.texture.length; i++) {
/*     */       
/* 636 */       this.texture[i] = null;
/* 637 */       this.texenv[i] = TexEnv.MODULATE;
/*     */     } 
/* 639 */     this.texturematrix = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void clearProgram() {
/* 647 */     this.program = null;
/* 648 */     this.bindings = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isValid() {
/* 657 */     if (this.clipRect != null && !this.clipRect.isVisible())
/* 658 */       return false; 
/* 659 */     return (this.num > 0 && this.vertex != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Primitive clone() {
/* 669 */     return new Primitive(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Primitive createSquare2D() {
/* 678 */     Primitive p = new Primitive();
/*     */     
/* 680 */     p.type = Type.TRIANGLESTRIP;
/* 681 */     p.num = 2;
/* 682 */     p.vertex = staticVertexSquare2D;
/* 683 */     p.texture[0] = BuiltinTexture.getWhite();
/* 684 */     p.depthtest = TestFunc.ALWAYS;
/* 685 */     p.depthwrite = false;
/*     */     
/* 687 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Primitive createSquareVerticalFlip2D() {
/* 697 */     Primitive p = new Primitive();
/*     */     
/* 699 */     p.type = Type.TRIANGLESTRIP;
/* 700 */     p.num = 2;
/* 701 */     p.vertex = staticVertexSquareVerticalFlip2D;
/* 702 */     p.texture[0] = BuiltinTexture.getWhite();
/* 703 */     p.depthtest = TestFunc.ALWAYS;
/* 704 */     p.depthwrite = false;
/*     */     
/* 706 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Primitive createColoredSquare2D(Color color) {
/* 716 */     Primitive p = new Primitive();
/*     */     
/* 718 */     p.type = Type.TRIANGLESTRIP;
/* 719 */     p.num = 2;
/* 720 */     p.setColor(color);
/* 721 */     p.vertex = staticVertexSquare2D;
/* 722 */     p.texture[0] = BuiltinTexture.getWhite();
/* 723 */     p.depthtest = TestFunc.ALWAYS;
/* 724 */     p.depthwrite = false;
/*     */     
/* 726 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Primitive createColoredSquareVerticalFlip2D(Color color) {
/* 736 */     Primitive p = new Primitive();
/*     */     
/* 738 */     p.type = Type.TRIANGLESTRIP;
/* 739 */     p.num = 2;
/* 740 */     p.setColor(color);
/* 741 */     p.vertex = staticVertexSquareVerticalFlip2D;
/* 742 */     p.texture[0] = BuiltinTexture.getWhite();
/* 743 */     p.depthtest = TestFunc.ALWAYS;
/* 744 */     p.depthwrite = false;
/*     */     
/* 746 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setupLineIcosahedron(Primitive p) {
/* 752 */     p.vertex = sphereVertexBuffer;
/* 753 */     p.index = sphereIndexBuffer;
/* 754 */     p.num = sphereIndexBuffer.getNumIndex() - 1;
/* 755 */     p.type = Type.LINESTRIP;
/* 756 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 757 */     p.nolight = true;
/* 758 */     p.nofog = true;
/* 759 */     p.texture[0] = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setupLineBox(Primitive p) {
/* 765 */     p.vertex = boxVertexBuffer;
/* 766 */     p.index = boxIndexBuffer;
/* 767 */     p.num = boxIndexBuffer.getNumIndex() / 2;
/* 768 */     p.type = Type.LINES;
/* 769 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 770 */     p.nolight = true;
/* 771 */     p.nofog = true;
/* 772 */     p.texture[0] = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Primitive.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */