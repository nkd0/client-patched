/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LightCorona
/*     */ {
/*     */   private final World world;
/*     */   private float x;
/*     */   private float y;
/*     */   private float h;
/*     */   private final float minSize;
/*     */   private final float maxSize;
/*     */   private final float r;
/*     */   private final float g;
/*     */   private final float b;
/*     */   private float a;
/*     */   private final ResourceTexture texture;
/*     */   private final VertexBuffer vbo;
/*     */   private final Matrix modelMatrix;
/*     */   private MaterialInstance material;
/*     */   
/*     */   public LightCorona(World world, float x, float y, float h, float minSize, float maxSize, float r, float g, float b) {
/*  38 */     this.world = world;
/*  39 */     this.x = x;
/*  40 */     this.y = y;
/*  41 */     this.h = h;
/*  42 */     this.minSize = minSize;
/*  43 */     this.maxSize = maxSize;
/*  44 */     this.r = r;
/*  45 */     this.g = g;
/*  46 */     this.b = b;
/*  47 */     this.a = 0.6F;
/*     */     
/*  49 */     this.texture = ResourceTextureLoader.getTexture("img.sprite.corona");
/*     */     
/*  51 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, false, false, false, 2, 0, false, true);
/*  52 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/*  54 */     vertex.put(0.5F); vertex.put(0.5F); vertex.put(0.0F);
/*  55 */     vertex.put(0.0F); vertex.put(0.0F);
/*     */     
/*  57 */     vertex.put(-0.5F); vertex.put(0.5F); vertex.put(0.0F);
/*  58 */     vertex.put(1.0F); vertex.put(0.0F);
/*     */     
/*  60 */     vertex.put(-0.5F); vertex.put(-0.5F); vertex.put(0.0F);
/*  61 */     vertex.put(1.0F); vertex.put(1.0F);
/*     */     
/*  63 */     vertex.put(0.5F); vertex.put(-0.5F); vertex.put(0.0F);
/*  64 */     vertex.put(0.0F); vertex.put(1.0F);
/*  65 */     this.vbo.unlock();
/*     */     
/*  67 */     this.modelMatrix = Matrix.createIdentity();
/*     */     
/*  69 */     if (GLHelper.useDeferredShading()) {
/*  70 */       this.material = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */   
/*     */   public void delete() {
/*  75 */     this.vbo.delete();
/*  76 */     this.modelMatrix.delete();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y, float h) {
/*  81 */     this.x = x;
/*  82 */     this.y = y;
/*  83 */     this.h = h;
/*     */     
/*  85 */     float dist = calcDistance(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world.getPlayerPosH());
/*  86 */     float size = dist / 150.0F;
/*  87 */     size = Math.min(size, this.maxSize);
/*  88 */     size = Math.max(size, this.minSize);
/*     */     
/*  90 */     this.modelMatrix.fromTranslationRotationAndNonUniformScale(x - this.world
/*  91 */         .getRenderOriginX(), h, y - this.world.getRenderOriginY(), 
/*  92 */         -((float)Math.toRadians(this.world.getPlayerRotY())), -((float)Math.toRadians(this.world.getPlayerRotX())), 0.0F, size, size, size);
/*     */ 
/*     */ 
/*     */     
/*  96 */     this.a = (1500.0F - dist) / 1500.0F;
/*  97 */     this.a = Math.min(this.a, 0.8F);
/*  98 */     this.a = Math.max(this.a, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 103 */     Primitive p = queue.reservePrimitive();
/* 104 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 105 */     p.blendmode = Primitive.BlendMode.ALPHAADD;
/* 106 */     p.texture[0] = (Texture)this.texture;
/* 107 */     p.r = this.r;
/* 108 */     p.g = this.g;
/* 109 */     p.b = this.b;
/* 110 */     p.a = this.a;
/* 111 */     p.type = Primitive.Type.QUADS;
/* 112 */     p.num = 1;
/* 113 */     p.vertex = this.vbo;
/* 114 */     p.index = null;
/* 115 */     p.nolight = true;
/* 116 */     p.nofog = true;
/* 117 */     p.program = null;
/*     */     
/* 119 */     if (this.material != null) {
/*     */       
/* 121 */       p.materialInstance = this.material;
/* 122 */       p.program = this.material.getProgram();
/* 123 */       p.bindings = this.material.getProgramBindings();
/*     */     } 
/* 125 */     queue.queue(p, this.modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private float calcDistance(float xCam, float yCam, float hCam) {
/* 130 */     float xd1 = xCam - this.x;
/* 131 */     float yd1 = yCam - this.y;
/* 132 */     float hd1 = hCam - this.h;
/*     */     
/* 134 */     return xd1 * xd1 + yd1 * yd1 + hd1 * hd1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\LightCorona.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */