/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RopeEffect
/*     */ {
/*  23 */   private final int ROPE_ELEMENTS = 50;
/*     */   
/*     */   private VertexBuffer vertex;
/*     */   
/*     */   private int elements;
/*     */   
/*     */   private final boolean useLines;
/*  30 */   private final Vector3f start = new Vector3f();
/*  31 */   private final Vector3f end = new Vector3f();
/*     */   
/*     */   private final World world;
/*     */   
/*  35 */   private Color color = new Color(1.0F, 1.0F, 1.0F);
/*     */   
/*     */   private MaterialInstance deferredMaterial;
/*     */ 
/*     */   
/*     */   public RopeEffect(World world, boolean useLines) {
/*  41 */     this.world = world;
/*  42 */     this.useLines = useLines;
/*     */     
/*  44 */     if (useLines)
/*     */     {
/*  46 */       if (GLHelper.useDeferredShading()) {
/*  47 */         this.deferredMaterial = Material.load("material.gbuffer.static").instance();
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStart(float x, float y, float z) {
/*  58 */     this.start.set(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEnd(float x, float y, float z) {
/*  63 */     this.end.set(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/*  68 */     if (!this.useLines) {
/*     */       return;
/*     */     }
/*  71 */     this.elements = 50;
/*  72 */     if (this.vertex == null || this.vertex.getNumVertex() != this.elements) {
/*     */       
/*  74 */       delete();
/*  75 */       this.vertex = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 50, true, false, true, false, false, 2, 0, true, true);
/*     */     } 
/*     */     
/*  78 */     float startX = this.start.x - this.world.getRenderOriginX(), startY = this.start.y, startZ = this.start.z - this.world.getRenderOriginY();
/*  79 */     float endX = this.end.x - this.world.getRenderOriginX(), endY = this.end.y, endZ = this.end.z - this.world.getRenderOriginY();
/*  80 */     float stepX = (endX - startX) / (this.elements - 1), stepY = (endY - startY) / (this.elements - 1), stepZ = (endZ - startZ) / (this.elements - 1);
/*     */     
/*  82 */     FloatBuffer fb = this.vertex.lock();
/*  83 */     for (int i = 0; i < this.elements; i++) {
/*     */       
/*  85 */       float place = i / (this.elements - 1);
/*  86 */       float sag = (float)Math.sin(Math.PI * place);
/*  87 */       sag /= 4.0F;
/*  88 */       fb.put(startX + stepX * i);
/*  89 */       fb.put(startY + stepY * i - sag);
/*  90 */       fb.put(startZ + stepZ * i);
/*  91 */       fb.put(0.0F);
/*  92 */       fb.put(1.0F);
/*  93 */       fb.put(0.0F);
/*     */       
/*  95 */       fb.put(0.0F);
/*  96 */       fb.put(0.0F);
/*     */     } 
/*     */ 
/*     */     
/* 100 */     this.vertex.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 105 */     if (!this.useLines) {
/*     */       return;
/*     */     }
/* 108 */     Primitive p = queue.reservePrimitive();
/* 109 */     p.num = this.elements - 1;
/* 110 */     p.type = Primitive.Type.LINESTRIP;
/* 111 */     if (queue.isDeferred()) {
/*     */       
/* 113 */       p.materialInstance = this.deferredMaterial;
/* 114 */       p.program = p.materialInstance.getProgram();
/* 115 */       p.bindings = p.materialInstance.getProgramBindings(p.program);
/*     */     } 
/* 117 */     p.vertex = this.vertex;
/* 118 */     p.nolight = false;
/* 119 */     p.index = null;
/* 120 */     p.texture[0] = BuiltinTexture.getWhite();
/* 121 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 122 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b) {
/* 127 */     this.color.set(r, g, b, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 132 */     if (this.vertex != null)
/* 133 */       this.vertex.delete(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\RopeEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */