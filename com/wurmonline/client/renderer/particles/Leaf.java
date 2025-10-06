/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.renderer.light.MasterLightManager;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.timing.IRotFloat;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Leaf
/*     */   extends Particle
/*     */ {
/*     */   private ResourceTexture texture;
/*  29 */   private static final Random defaultRandom = new Random();
/*     */ 
/*     */   
/*     */   private final IFloat rot;
/*     */   
/*     */   private float rotA;
/*     */   
/*     */   private float r;
/*     */   
/*     */   private float g;
/*     */   
/*     */   private float b;
/*     */   
/*     */   private float size;
/*     */   
/*     */   private final Matrix matrix;
/*     */   
/*     */   private final MasterLightManager lightManager;
/*     */   
/*  48 */   private static final VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, false, false, false, 2, 0, false, true); static {
/*  49 */     FloatBuffer vertex = vbo.lock();
/*  50 */     vertex.put(new float[] { -1.0F, 0.0F, -1.0F });
/*  51 */     vertex.put(new float[] { 0.0F, 0.0F });
/*  52 */     vertex.put(new float[] { 1.0F, 1.0F, -1.0F });
/*  53 */     vertex.put(new float[] { 1.0F, 0.0F });
/*  54 */     vertex.put(new float[] { 1.0F, 0.0F, 1.0F });
/*  55 */     vertex.put(new float[] { 1.0F, 1.0F });
/*  56 */     vertex.put(new float[] { -1.0F, 1.0F, 1.0F });
/*  57 */     vertex.put(new float[] { 0.0F, 1.0F });
/*  58 */     vbo.unlock();
/*     */     
/*  60 */     if (GLHelper.useDeferredShading())
/*  61 */       material = Material.load("material.forward_dirlight").instance(); 
/*     */   }
/*     */   private static MaterialInstance material;
/*     */   
/*     */   public Leaf(World world, MasterLightManager lightManager, float x, float y, float h, String seasonApp) {
/*  66 */     this(world, lightManager, x, y, h, defaultRandom, seasonApp);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Leaf(World world, MasterLightManager lightManager, float x, float y, float h, Random random, String seasonApp) {
/*  72 */     super(world, x, y, h, 400, random, 0.98F);
/*  73 */     if (this.texture == null) {
/*  74 */       this.texture = ResourceTextureLoader.getTexture("img.texture.leaf" + seasonApp);
/*     */     }
/*  76 */     this.rot = (IFloat)new IRotFloat(getRandom().nextFloat() * 360.0F);
/*     */     
/*  78 */     this.r = 1.0F;
/*  79 */     this.g = 1.0F;
/*  80 */     this.b = 1.0F;
/*     */     
/*  82 */     this.size = 1.0F + (getRandom().nextFloat() - getRandom().nextFloat()) * 0.25F;
/*     */     
/*  84 */     this.r += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/*  85 */     this.g += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/*  86 */     this.b += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/*     */     
/*  88 */     this.lightManager = lightManager;
/*     */     
/*  90 */     this.matrix = Matrix.createIdentity();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  96 */     this.xa += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.002F;
/*  97 */     this.ya += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.002F;
/*  98 */     this.ha += (getRandom().nextFloat() - getRandom().nextFloat() - 0.2F) * 0.006F;
/*     */     
/* 100 */     this.xa = (float)(this.xa - Math.sin((this.rot.getValue() * 0.017453292F)) * 0.002D);
/* 101 */     this.ya = (float)(this.ya - Math.cos((this.rot.getValue() * 0.017453292F)) * 0.002D);
/*     */     
/* 103 */     this.rotA += (getRandom().nextFloat() - getRandom().nextFloat()) * 4.0F / this.size;
/* 104 */     this.rot.setValue(this.rot.getValue() + this.rotA);
/* 105 */     this.rotA *= getInertia();
/*     */ 
/*     */ 
/*     */     
/* 109 */     return super.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float frac, Cell cell) {
/* 115 */     float x = getXValue(frac);
/* 116 */     float y = getYValue(frac);
/* 117 */     float h = getHValue(frac);
/*     */     
/* 119 */     float flap = 1.0F;
/* 120 */     float s = 0.15F * this.size;
/*     */     
/* 122 */     Color skyDiffuse = this.lightManager.getDiffuseColor();
/* 123 */     Color skyAmbient = this.lightManager.getAmbientColor();
/* 124 */     float directionalBrightness = this.lightManager.getDirectionalBrightness();
/*     */     
/* 126 */     this.matrix.fromTranslationRotationAndNonUniformScale(x - this.world
/* 127 */         .getRenderOriginX(), h, y - this.world.getRenderOriginY(), 0.0F, 
/* 128 */         (float)Math.toRadians((this.rot.getValue(frac) - 45.0F)), 0.0F, s, s * 1.0F, s);
/*     */ 
/*     */     
/* 131 */     Primitive p = queue.reservePrimitive();
/* 132 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 133 */     p.type = Primitive.Type.TRIANGLEFAN;
/* 134 */     p.num = 2;
/* 135 */     p.texture[0] = (Texture)this.texture;
/* 136 */     p.vertex = vbo;
/* 137 */     p.depthwrite = false;
/* 138 */     p.index = null;
/* 139 */     p.twosided = true;
/* 140 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 141 */     p.r = this.r * (skyDiffuse.r + skyAmbient.r) * directionalBrightness * 0.6F;
/* 142 */     p.g = this.g * (skyDiffuse.g + skyAmbient.g) * directionalBrightness * 0.6F;
/* 143 */     p.b = this.b * (skyDiffuse.b + skyAmbient.b) * directionalBrightness * 0.6F;
/* 144 */     p.a = 1.0F;
/*     */     
/* 146 */     if (material != null) {
/*     */       
/* 148 */       p.materialInstance = material;
/* 149 */       p.program = material.getProgram();
/* 150 */       p.bindings = material.getProgramBindings();
/*     */     } 
/* 152 */     queue.queue(p, this.matrix);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Leaf.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */