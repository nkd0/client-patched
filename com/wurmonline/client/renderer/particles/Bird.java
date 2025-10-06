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
/*     */ 
/*     */ public final class Bird
/*     */   extends Particle
/*     */ {
/*     */   private static final String textureName = "img.sprite.bird";
/*     */   private static final Texture texture;
/*  30 */   private static final Random defaultRandom = new Random();
/*     */   
/*     */   private static final VertexBuffer vbo;
/*     */   
/*     */   private static MaterialInstance material;
/*     */   
/*     */   private final IFloat rot;
/*     */   
/*     */   private final IFloat flapRot;
/*     */   
/*     */   private float rotA;
/*     */   private float time;
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private float size;
/*     */   private final Matrix matrix;
/*     */   private final MasterLightManager lightManager;
/*     */   
/*     */   static {
/*  50 */     texture = (Texture)ResourceTextureLoader.getTexture("img.sprite.bird");
/*  51 */     vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, false, false, false, 2, 0, false, true);
/*  52 */     FloatBuffer vertex = vbo.lock();
/*  53 */     vertex.put(new float[] { -1.0F, 0.0F, -1.0F });
/*     */     
/*  55 */     vertex.put(new float[] { 0.0F, 0.0F });
/*  56 */     vertex.put(new float[] { 1.0F, 1.0F, -1.0F });
/*     */     
/*  58 */     vertex.put(new float[] { 1.0F, 0.0F });
/*  59 */     vertex.put(new float[] { 1.0F, 0.0F, 1.0F });
/*     */     
/*  61 */     vertex.put(new float[] { 1.0F, 1.0F });
/*  62 */     vertex.put(new float[] { -1.0F, 1.0F, 1.0F });
/*     */     
/*  64 */     vertex.put(new float[] { 0.0F, 1.0F });
/*  65 */     vbo.unlock();
/*     */     
/*  67 */     if (GLHelper.useDeferredShading()) {
/*  68 */       material = Material.load("material.forward_dirlight").instance();
/*     */     }
/*     */   }
/*     */   
/*     */   public Bird(World world, MasterLightManager lightManager, float x, float y, float z) {
/*  73 */     this(world, lightManager, x, y, z, defaultRandom);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Bird(World world, MasterLightManager lightManager, float x, float y, float z, Random random) {
/*  79 */     super(world, x, y, z, 4000, random, 0.6F);
/*     */     
/*  81 */     this.lightManager = lightManager;
/*     */     
/*  83 */     this.rot = (IFloat)new IRotFloat(random.nextFloat() * 360.0F);
/*  84 */     this.flapRot = new IFloat(0.0F);
/*     */     
/*  86 */     int col = (int)(random.nextFloat() * 4.0F);
/*     */     
/*  88 */     if (col == 0) {
/*     */       
/*  90 */       this.r = 0.8745098F;
/*  91 */       this.g = 0.5882353F;
/*  92 */       this.b = 0.30980393F;
/*     */     }
/*  94 */     else if (col == 1) {
/*     */       
/*  96 */       this.r = 0.30980393F;
/*  97 */       this.g = 0.68235296F;
/*  98 */       this.b = 0.8745098F;
/*     */     }
/* 100 */     else if (col == 2) {
/*     */       
/* 102 */       this.r = 0.85490197F;
/* 103 */       this.g = 0.30980393F;
/* 104 */       this.b = 0.8745098F;
/*     */     }
/* 106 */     else if (col == 3) {
/*     */       
/* 108 */       this.r = 0.21960784F;
/* 109 */       this.g = 0.22352941F;
/* 110 */       this.b = 0.28627452F;
/*     */     } 
/*     */     
/* 113 */     this.size = 1.0F + (random.nextFloat() - random.nextFloat()) * 0.25F;
/* 114 */     this.r = 1.0F;
/* 115 */     this.g = 1.0F;
/* 116 */     this.b = 1.0F;
/*     */     
/* 118 */     this.r += (random.nextFloat() - random.nextFloat()) * 0.02F;
/* 119 */     this.g += (random.nextFloat() - random.nextFloat()) * 0.02F;
/* 120 */     this.b += (random.nextFloat() - random.nextFloat()) * 0.02F;
/*     */     
/* 122 */     this.matrix = Matrix.createIdentity();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 128 */     this.xa += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.01F;
/* 129 */     this.ya += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.01F;
/* 130 */     this.ha += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.04F;
/*     */     
/* 132 */     this.xa = (float)(this.xa - Math.sin((this.rot.getValue() * 0.017453292F)) * 0.3D);
/* 133 */     this.ya = (float)(this.ya - Math.cos((this.rot.getValue() * 0.017453292F)) * 0.3D);
/*     */     
/* 135 */     this.rotA += (getRandom().nextFloat() - getRandom().nextFloat()) * getRandom().nextFloat() * 12.0F / this.size;
/* 136 */     this.rot.setValue(this.rot.getValue() + this.rotA);
/* 137 */     this.rotA *= getInertia();
/*     */     
/* 139 */     this.flapRot.setValue((float)(Math.sin(this.time) * 2.0D));
/* 140 */     this.time += 0.1F / this.size;
/*     */     
/* 142 */     return super.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float frac, Cell cell) {
/* 148 */     float x = getXValue(frac);
/* 149 */     float y = getYValue(frac);
/* 150 */     float h = getHValue(frac);
/*     */     
/* 152 */     float flap = this.flapRot.getValue(frac);
/* 153 */     float s = 2.0F * this.size;
/*     */     
/* 155 */     Color skyDiffuse = this.lightManager.getDiffuseColor();
/* 156 */     Color skyAmbient = this.lightManager.getAmbientColor();
/* 157 */     float directionalBrightness = this.lightManager.getDirectionalBrightness();
/*     */ 
/*     */ 
/*     */     
/* 161 */     this.matrix.fromTranslationRotationAndNonUniformScale(x - this.world
/* 162 */         .getRenderOriginX(), h, y - this.world.getRenderOriginY(), 0.0F, 
/* 163 */         (float)Math.toRadians((this.rot.getValue(frac) - 45.0F)), 0.0F, s, s * flap, s);
/*     */ 
/*     */     
/* 166 */     Primitive p = queue.reservePrimitive();
/* 167 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 168 */     p.type = Primitive.Type.TRIANGLEFAN;
/* 169 */     p.num = 2;
/* 170 */     p.texture[0] = texture;
/* 171 */     p.vertex = vbo;
/* 172 */     p.index = null;
/* 173 */     p.r = this.r * (skyDiffuse.r + skyAmbient.r) * directionalBrightness;
/* 174 */     p.g = this.g * (skyDiffuse.g + skyAmbient.g) * directionalBrightness;
/* 175 */     p.b = this.b * (skyDiffuse.b + skyAmbient.b) * directionalBrightness;
/* 176 */     p.a = 1.0F;
/*     */     
/* 178 */     if (material != null) {
/*     */       
/* 180 */       p.materialInstance = material;
/* 181 */       p.program = material.getProgram();
/* 182 */       p.bindings = material.getProgramBindings();
/*     */     } 
/* 184 */     queue.queue(p, this.matrix);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Bird.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */