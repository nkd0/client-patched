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
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Fish
/*     */   extends Particle
/*     */ {
/*     */   private static final ResourceTexture texture;
/*  32 */   private static final Random defaultRandom = new Random();
/*     */   
/*     */   private final IFloat rot;
/*     */   
/*     */   private final IFloat flapRot;
/*     */   
/*     */   private float rotA;
/*     */   
/*     */   private float time;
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
/*     */   private final Quaternion quat;
/*     */   
/*     */   private final Transform transform;
/*     */   
/*     */   private final MasterLightManager lightManager;
/*  57 */   private static final VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, true, false, false, 2, 0, false, true); static {
/*  58 */     FloatBuffer vertex = vbo.lock();
/*  59 */     vertex.put(new float[] { -1.0F, -1.0F, 0.0F });
/*  60 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  61 */     vertex.put(new float[] { 0.0F, 0.0F });
/*  62 */     vertex.put(new float[] { 1.0F, -1.0F, 0.0F });
/*  63 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  64 */     vertex.put(new float[] { 1.0F, 0.0F });
/*  65 */     vertex.put(new float[] { 1.0F, 1.0F, 0.0F });
/*  66 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  67 */     vertex.put(new float[] { 1.0F, 1.0F });
/*  68 */     vertex.put(new float[] { -1.0F, 1.0F, 0.0F });
/*  69 */     vertex.put(new float[] { 0.0F, 1.0F, 0.0F });
/*  70 */     vertex.put(new float[] { 0.0F, 1.0F });
/*  71 */     vbo.unlock();
/*     */     
/*  73 */     texture = ResourceTextureLoader.getNowrapLinearTexture("img.sprite.fish");
/*     */     
/*  75 */     if (GLHelper.useDeferredShading())
/*  76 */       material = Material.load("material.gbuffer.static").instance(); 
/*     */   }
/*     */   private static MaterialInstance material;
/*     */   
/*     */   public Fish(World world, MasterLightManager lightManager, float x, float y, float h) {
/*  81 */     this(world, lightManager, x, y, h, defaultRandom);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Fish(World world, MasterLightManager lightManager, float x, float y, float h, Random random) {
/*  87 */     super(world, x, y, h, 400, random, 0.82F);
/*  88 */     this.rot = (IFloat)new IRotFloat(getRandom().nextFloat() * 360.0F);
/*  89 */     this.flapRot = new IFloat(0.0F);
/*     */     
/*  91 */     int col = (int)(getRandom().nextFloat() * 4.0F);
/*     */     
/*  93 */     if (col == 0) {
/*     */       
/*  95 */       this.r = 0.8745098F;
/*  96 */       this.g = 0.5882353F;
/*  97 */       this.b = 0.30980393F;
/*     */     }
/*  99 */     else if (col == 1) {
/*     */       
/* 101 */       this.r = 0.30980393F;
/* 102 */       this.g = 0.68235296F;
/* 103 */       this.b = 0.8745098F;
/*     */     }
/* 105 */     else if (col == 2) {
/*     */       
/* 107 */       this.r = 0.85490197F;
/* 108 */       this.g = 0.30980393F;
/* 109 */       this.b = 0.8745098F;
/*     */     }
/* 111 */     else if (col == 3) {
/*     */       
/* 113 */       this.r = 0.21960784F;
/* 114 */       this.g = 0.22352941F;
/* 115 */       this.b = 0.28627452F;
/*     */     } 
/*     */     
/* 118 */     this.size = 1.0F + (getRandom().nextFloat() - getRandom().nextFloat()) * 0.25F;
/*     */     
/* 120 */     this.r += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/* 121 */     this.g += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/* 122 */     this.b += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.02F;
/*     */     
/* 124 */     this.lightManager = lightManager;
/*     */     
/* 126 */     this.matrix = Matrix.createIdentity();
/* 127 */     this.quat = new Quaternion();
/* 128 */     this.transform = new Transform();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 134 */     this.xa += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.002F;
/* 135 */     this.ya += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.002F;
/* 136 */     this.ha += (getRandom().nextFloat() - getRandom().nextFloat()) * 0.008F;
/*     */     
/* 138 */     this.xa = (float)(this.xa - Math.sin((this.rot.getValue() * 0.017453292F)) * 0.006D);
/* 139 */     this.ya = (float)(this.ya - Math.cos((this.rot.getValue() * 0.017453292F)) * 0.006D);
/*     */     
/* 141 */     this.rotA += (getRandom().nextFloat() - getRandom().nextFloat()) * 8.0F / this.size;
/* 142 */     this.rot.setValue(this.rot.getValue() + this.rotA);
/* 143 */     this.rotA *= getInertia();
/*     */     
/* 145 */     this.flapRot.setValue((float)(Math.sin(this.time) * 2.0D));
/* 146 */     this.time += 0.2F / this.size;
/*     */     
/* 148 */     return super.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float frac, Cell cell) {
/* 154 */     float x = getXValue(frac);
/* 155 */     float y = getYValue(frac);
/* 156 */     float h = getHValue(frac);
/* 157 */     if (h > -0.2F) {
/* 158 */       h = -0.2F;
/*     */     }
/* 160 */     float s = 0.15F * this.size;
/*     */     
/* 162 */     Color skyDiffuse = this.lightManager.getDiffuseColor();
/* 163 */     Color skyAmbient = this.lightManager.getAmbientColor();
/* 164 */     float directionalBrightness = this.lightManager.getDirectionalBrightness();
/*     */     
/* 166 */     this.quat.identity();
/* 167 */     this.transform.identity();
/* 168 */     this.transform.translation.set(x - this.world.getRenderOriginX(), h, y - this.world.getRenderOriginY());
/*     */     
/* 170 */     this.transform.rotation.fromAngles(0.0F, (float)Math.toRadians((this.rot.getValue(frac) - 270.0F)), 0.0F);
/*     */     
/* 172 */     this.quat.fromAngles(0.0F, 0.0F, (float)Math.toRadians(45.0D));
/* 173 */     this.transform.rotation.mult(this.quat);
/* 174 */     this.matrix.fromTransformAndNonUniformScale(this.transform, s, s, s);
/*     */     
/* 176 */     Primitive p = queue.reservePrimitive();
/* 177 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 178 */     p.type = Primitive.Type.TRIANGLEFAN;
/* 179 */     p.num = 2;
/* 180 */     p.texture[0] = (Texture)texture;
/* 181 */     p.vertex = vbo;
/* 182 */     p.depthwrite = true;
/*     */     
/* 184 */     p.nolight = true;
/* 185 */     p.index = null;
/* 186 */     p.twosided = true;
/*     */     
/* 188 */     if (material != null) {
/*     */       
/* 190 */       p.materialInstance = material;
/* 191 */       p.program = material.getProgram();
/* 192 */       p.bindings = material.getProgramBindings();
/* 193 */       p.r = this.r;
/* 194 */       p.g = this.g;
/* 195 */       p.b = this.b;
/* 196 */       p.a = 1.0F;
/*     */     }
/*     */     else {
/*     */       
/* 200 */       p.alphatest = Primitive.TestFunc.GREATER;
/* 201 */       p.r = this.r * (skyDiffuse.r + skyAmbient.r) * directionalBrightness;
/* 202 */       p.g = this.g * (skyDiffuse.g + skyAmbient.g) * directionalBrightness;
/* 203 */       p.b = this.b * (skyDiffuse.b + skyAmbient.b) * directionalBrightness;
/* 204 */       p.a = 1.0F;
/*     */     } 
/* 206 */     queue.queue(p, this.matrix);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Fish.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */