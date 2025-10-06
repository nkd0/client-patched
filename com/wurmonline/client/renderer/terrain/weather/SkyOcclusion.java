/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.FBO;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.Uniform;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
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
/*     */ public class SkyOcclusion
/*     */ {
/*  35 */   private final int MAP_RESOLUTION = 512;
/*     */   
/*     */   private static SkyOcclusion instance;
/*     */   
/*     */   private World world;
/*     */   
/*     */   private FBO offscreen;
/*     */   
/*     */   private Pipeline pipeline;
/*     */   
/*     */   private Queue queue;
/*     */   private Matrix projection;
/*     */   private Matrix view;
/*     */   private Matrix viewRender;
/*     */   private Frustum frustum;
/*  50 */   private Matrix trans = new Matrix();
/*  51 */   private Matrix rot = new Matrix();
/*     */   
/*     */   private Program caveProgram;
/*     */   
/*     */   private MaterialInstance material;
/*     */   
/*     */   private Program program;
/*     */   
/*     */   private ProgramBindings bindings;
/*     */   
/*     */   private ProgramBindings.UniformBindingFloat projectionBind;
/*     */   
/*     */   private ProgramBindings.UniformBindingFloat viewBind;
/*  64 */   private int lastTileX = 0;
/*  65 */   private int lastTileY = 0;
/*     */   
/*     */   private boolean dirty = false;
/*     */   
/*  69 */   private CustomStructurePrimitive structureCustom = new CustomStructurePrimitive();
/*     */   
/*     */   private static final class CustomStructurePrimitive
/*     */     implements Primitive.CustomPrimitive {
/*     */     private CustomStructurePrimitive() {}
/*     */     
/*     */     public void preRender(Primitive primitive) {
/*  76 */       GL11.glColorMask(false, false, false, false);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void postRender(Primitive primitive) {
/*  82 */       GL11.glColorMask(true, true, true, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean initialize(World world) {
/*  88 */     if (isAvailable()) {
/*     */       
/*  90 */       instance = new SkyOcclusion(world);
/*  91 */       return true;
/*     */     } 
/*  93 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private SkyOcclusion(World world) {
/*  98 */     this.offscreen = new FBO(512, 512, true, true, false, false, false, 6403, new int[] { 33322 });
/*  99 */     this.offscreen.init();
/*     */     
/* 101 */     this.pipeline = new Pipeline((Target)this.offscreen);
/* 102 */     this.queue = new Queue(256, false);
/* 103 */     this.pipeline.addQueue(30, this.queue);
/*     */     
/* 105 */     this.projection = new Matrix();
/* 106 */     this.view = new Matrix();
/* 107 */     this.viewRender = new Matrix();
/*     */     
/* 109 */     this.queue.setProjectionMatrix(this.projection);
/* 110 */     this.queue.setViewMatrix(this.view);
/* 111 */     this.queue.setFrustum(this.frustum);
/*     */     
/* 113 */     this.frustum = new Frustum(false, false, false);
/*     */     
/* 115 */     this.world = world;
/*     */     
/* 117 */     if (GLHelper.useDeferredShading()) {
/*     */       
/* 119 */       this.material = Material.load("material.rain.modern").instance();
/* 120 */       this.program = this.material.getProgram();
/* 121 */       this.bindings = this.material.getProgramBindings();
/*     */     }
/*     */     else {
/*     */       
/* 125 */       this.program = Program.load("program.rain");
/* 126 */       this.bindings = new ProgramBindings();
/*     */     } 
/* 128 */     this.caveProgram = Program.load("program.caveocclusion");
/*     */     
/* 130 */     Uniform projectionUniform = this.program.getUniformByName("rainproj");
/* 131 */     Uniform viewUniform = this.program.getUniformByName("rainview");
/* 132 */     Uniform modelUniform = this.program.getUniformByName("modelMatrix");
/*     */     
/* 134 */     this.projectionBind = this.bindings.bindUniformMatrix(projectionUniform.getLocation(), projectionUniform.getDimension(), projectionUniform.getType());
/* 135 */     this.viewBind = this.bindings.bindUniformMatrix(viewUniform.getLocation(), viewUniform.getDimension(), viewUniform.getType());
/*     */     
/* 137 */     (this.bindings.bindUniformMatrix(modelUniform.getLocation(), modelUniform.getDimension(), modelUniform.getType())).builtin = 6;
/*     */     
/* 139 */     Uniform tex0 = this.program.getUniformByName("tex0");
/* 140 */     Uniform tex1 = this.program.getUniformByName("tex1");
/* 141 */     this.bindings.bindUniformSampler(tex0.getLocation(), 0);
/* 142 */     this.bindings.bindUniformSampler(tex1.getLocation(), 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render() {
/* 147 */     if ((this.world.getWeather()).rain == 0.0F && !GLHelper.useDeferredShading())
/*     */       return; 
/* 149 */     if (this.lastTileX == this.world.getPlayerCurrentTileX() && this.lastTileY == this.world.getPlayerCurrentTileY() && !this.dirty) {
/*     */       return;
/*     */     }
/* 152 */     calculateProjection();
/*     */     
/* 154 */     this.dirty = false;
/* 155 */     this.lastTileX = this.world.getPlayerCurrentTileX();
/* 156 */     this.lastTileY = this.world.getPlayerCurrentTileY();
/*     */     
/* 158 */     this.queue.clear();
/* 159 */     this.pipeline.clear(true, true, Color.WHITE, 1.0F);
/* 160 */     this.pipeline.setViewport(0, 0, this.offscreen.getWidth(), this.offscreen.getHeight());
/*     */     
/* 162 */     this.queue.setProjectionMatrix(this.projection);
/* 163 */     this.queue.setViewMatrix(this.viewRender);
/* 164 */     this.queue.setFrustum(this.frustum);
/*     */     
/* 166 */     this.projectionBind.values = this.projection.getBuffer();
/* 167 */     this.viewBind.values = this.viewRender.getBuffer();
/*     */     
/* 169 */     if (GLHelper.useDeferredShading()) {
/* 170 */       this.world.getWorldRenderer().getCaveRenderer().renderSkyOcclusion(this.queue);
/*     */     }
/* 172 */     for (int x = -1; x <= 1; x++) {
/*     */       
/* 174 */       for (int y = -1; y <= 1; y++) {
/*     */         
/* 176 */         Cell cell = this.world.getCellRenderer().findCell(this.world.getPlayerPosX() + (64 * x), this.world.getPlayerPosY() + (64 * y), 0);
/* 177 */         if (cell instanceof com.wurmonline.client.renderer.cell.SurfaceCell)
/*     */         {
/* 179 */           cell.renderRainOcclusion(this.queue); } 
/*     */       } 
/*     */     } 
/* 182 */     this.pipeline.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateProjection() {
/* 187 */     int HALF_PROJ_SIZE = 300;
/* 188 */     float PROJ_RANGE = 600.0F;
/*     */     
/* 190 */     float pX = (-this.world.getPlayerCurrentTileX() * 4);
/* 191 */     float pY = -this.world.getPlayerPosH() - PROJ_RANGE / 2.0F;
/* 192 */     float pZ = (-this.world.getPlayerCurrentTileY() * 4);
/* 193 */     this.projection.orthoProjection(-HALF_PROJ_SIZE, HALF_PROJ_SIZE, HALF_PROJ_SIZE, -HALF_PROJ_SIZE, 0.0F, PROJ_RANGE);
/* 194 */     this.trans.fromTranslationRotation(pX, pY, pZ, (float)Math.toRadians(0.0D), (float)Math.toRadians(0.0D), (float)Math.toRadians(0.0D));
/* 195 */     this.rot.fromTranslationRotation(0.0F, 0.0F, 0.0F, (float)Math.toRadians(-90.0D), (float)Math.toRadians(0.0D), (float)Math.toRadians(0.0D));
/*     */     
/* 197 */     Matrix.mult(this.rot, this.trans, this.view);
/*     */     
/* 199 */     this.trans.fromTranslationRotation(pX + this.world.getRenderOriginX(), pY, pZ + this.world.getRenderOriginY(), 0.0F, 0.0F, 0.0F);
/*     */     
/* 201 */     Matrix.mult(this.rot, this.trans, this.viewRender);
/*     */     
/* 203 */     this.frustum.updateFrustum(this.projection, this.view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDirty(boolean dirty) {
/* 208 */     this.dirty = dirty;
/*     */   }
/*     */ 
/*     */   
/*     */   public MaterialInstance getMaterial() {
/* 213 */     return this.material;
/*     */   }
/*     */ 
/*     */   
/*     */   public Program getProgram() {
/* 218 */     return this.program;
/*     */   }
/*     */ 
/*     */   
/*     */   public ProgramBindings getBindings() {
/* 223 */     return this.bindings;
/*     */   }
/*     */ 
/*     */   
/*     */   public Program getCaveProgram() {
/* 228 */     return this.caveProgram;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getDepthTexture() {
/* 233 */     return this.offscreen.getDepthTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 238 */     return this.offscreen.getTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public static SkyOcclusion getInstance() {
/* 243 */     return instance;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getProjection() {
/* 248 */     return this.projection;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getView() {
/* 253 */     return this.viewRender;
/*     */   }
/*     */ 
/*     */   
/*     */   public CustomStructurePrimitive getStructureCustom() {
/* 258 */     return this.structureCustom;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isAvailable() {
/* 263 */     return (Options.useGLSL.inCore() && Options.useFBO.inCore());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\SkyOcclusion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */