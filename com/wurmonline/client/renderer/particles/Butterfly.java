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
/*     */ public class Butterfly
/*     */   extends Particle
/*     */ {
/*     */   private static final ResourceTexture texture;
/*  29 */   private static final Random DEFAULT_BUTTERFLY_RANDOM = new Random();
/*     */   
/*     */   private final IFloat rot;
/*     */   
/*     */   private final IFloat flapRot;
/*     */   
/*     */   float rotA;
/*     */   
/*     */   float time;
/*     */   
/*     */   private float r;
/*     */   
/*     */   private float g;
/*     */   
/*     */   private float b;
/*     */   
/*     */   private final float size;
/*     */   
/*     */   private final Matrix matrix;
/*     */   
/*     */   private final MasterLightManager lightManager;
/*  50 */   private static final VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, true, false, false, 2, 0, false, true); static {
/*  51 */     FloatBuffer vertex = vbo.lock();
/*  52 */     vertex.put(new float[] { -1.0F, 0.0F, -1.0F });
/*  53 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  54 */     vertex.put(new float[] { 0.0F, 0.0F });
/*  55 */     vertex.put(new float[] { 1.0F, 1.0F, -1.0F });
/*  56 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  57 */     vertex.put(new float[] { 1.0F, 0.0F });
/*  58 */     vertex.put(new float[] { 1.0F, 0.0F, 1.0F });
/*  59 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  60 */     vertex.put(new float[] { 1.0F, 1.0F });
/*  61 */     vertex.put(new float[] { -1.0F, 1.0F, 1.0F });
/*  62 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  63 */     vertex.put(new float[] { 0.0F, 1.0F });
/*  64 */     vbo.unlock();
/*     */     
/*  66 */     texture = ResourceTextureLoader.getTexture("img.texture.butterfly");
/*     */     
/*  68 */     if (GLHelper.useDeferredShading())
/*  69 */       material = Material.load("material.forward_dirlight").instance(); 
/*     */   }
/*     */   private static MaterialInstance material;
/*     */   
/*     */   public Butterfly(World world, MasterLightManager lightManager, float x, float y, float z) {
/*  74 */     this(world, lightManager, x, y, z, DEFAULT_BUTTERFLY_RANDOM);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Butterfly(World world, MasterLightManager lightManager, float x, float y, float z, Random random) {
/*  80 */     super(world, x, y, z, 400, random, 0.92F);
/*     */     
/*  82 */     this.rot = (IFloat)new IRotFloat(getRandom().nextFloat() * 360.0F);
/*  83 */     this.flapRot = new IFloat(0.0F);
/*     */     
/*  85 */     int col = (int)(getRandom().nextFloat() * 4.0F);
/*     */     
/*  87 */     if (col == 0) {
/*     */       
/*  89 */       this.r = 0.8745098F;
/*  90 */       this.g = 0.5882353F;
/*  91 */       this.b = 0.30980393F;
/*     */     }
/*  93 */     else if (col == 1) {
/*     */       
/*  95 */       this.r = 0.30980393F;
/*  96 */       this.g = 0.68235296F;
/*  97 */       this.b = 0.8745098F;
/*     */     }
/*  99 */     else if (col == 2) {
/*     */       
/* 101 */       this.r = 0.85490197F;
/* 102 */       this.g = 0.30980393F;
/* 103 */       this.b = 0.8745098F;
/*     */     }
/*     */     else {
/*     */       
/* 107 */       this.r = 0.21960784F;
/* 108 */       this.g = 0.22352941F;
/* 109 */       this.b = 0.28627452F;
/*     */     } 
/*     */     
/* 112 */     this.size = 1.0F + (getRandom().nextFloat() - getRandom().nextFloat()) * 0.25F;
/*     */     
/* 114 */     this.r += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/* 115 */     this.g += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/* 116 */     this.b += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/*     */     
/* 118 */     this.lightManager = lightManager;
/* 119 */     this.matrix = Matrix.createIdentity();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 125 */     this.xa += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.001F;
/* 126 */     this.ya += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.001F;
/* 127 */     this.ha += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.004F;
/*     */     
/* 129 */     this.xa = (float)(this.xa - Math.sin((this.rot.getValue() * 0.017453292F)) * 0.003D);
/* 130 */     this.ya = (float)(this.ya - Math.cos((this.rot.getValue() * 0.017453292F)) * 0.003D);
/*     */     
/* 132 */     this.rotA += (getRandom().nextFloat() - getRandom().nextFloat()) * 8.0F / this.size;
/* 133 */     this.rot.setValue(this.rot.getValue() + this.rotA);
/* 134 */     this.rotA *= getInertia();
/*     */     
/* 136 */     this.flapRot.setValue((float)(Math.sin(this.time) * 2.0D));
/* 137 */     this.time += 1.0F / this.size;
/*     */     
/* 139 */     return super.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void render(Queue queue, float frac, Cell cell) {
/* 145 */     float x = getXValue(frac);
/* 146 */     float y = getYValue(frac);
/* 147 */     float h = getHValue(frac);
/*     */     
/* 149 */     float flap = this.flapRot.getValue(frac);
/* 150 */     float s = 0.05F * this.size;
/*     */     
/* 152 */     Color skyDiffuse = this.lightManager.getDiffuseColor();
/* 153 */     Color skyAmbient = this.lightManager.getAmbientColor();
/* 154 */     float directionalBrightness = this.lightManager.getDirectionalBrightness();
/*     */     
/* 156 */     this.matrix.fromTranslationRotationAndNonUniformScale(x - this.world
/* 157 */         .getRenderOriginX(), h, y - this.world.getRenderOriginY(), 0.0F, 
/* 158 */         (float)Math.toRadians((this.rot.getValue(frac) - 45.0F)), 0.0F, s, s * flap, s);
/*     */ 
/*     */     
/* 161 */     Primitive p = queue.reservePrimitive();
/* 162 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 163 */     p.type = Primitive.Type.TRIANGLEFAN;
/* 164 */     p.num = 2;
/* 165 */     p.texture[0] = (Texture)texture;
/* 166 */     p.vertex = vbo;
/* 167 */     p.depthwrite = false;
/*     */     
/* 169 */     p.nolight = true;
/* 170 */     p.index = null;
/* 171 */     p.twosided = true;
/* 172 */     p.r = this.r * (skyDiffuse.r + skyAmbient.r) * directionalBrightness;
/* 173 */     p.g = this.g * (skyDiffuse.g + skyAmbient.g) * directionalBrightness;
/* 174 */     p.b = this.b * (skyDiffuse.b + skyAmbient.b) * directionalBrightness;
/* 175 */     p.a = 1.0F;
/*     */     
/* 177 */     if (material != null) {
/*     */       
/* 179 */       p.materialInstance = material;
/* 180 */       p.program = material.getProgram();
/* 181 */       p.bindings = material.getProgramBindings();
/*     */     } 
/*     */     
/* 184 */     queue.queue(p, this.matrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final Random getDefaultRandom() {
/* 192 */     return DEFAULT_BUTTERFLY_RANDOM;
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
/*     */   final void setFlapRotationValue(float newValue) {
/* 205 */     this.flapRot.setValue(newValue);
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
/*     */   final float getRotationValue(float interpolation) {
/* 218 */     return this.rot.getValue(interpolation);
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
/*     */   final void setRotationValue(float newValue) {
/* 231 */     this.rot.setValue(newValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getSize() {
/* 239 */     return this.size;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Butterfly.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */