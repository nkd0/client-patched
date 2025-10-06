/*      */ package com.wurmonline.client.renderer.terrain.sky;
/*      */ 
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.job.Job;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.MaterialInstance;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*      */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*      */ import com.wurmonline.client.resources.textures.PreProcessedTextureData;
/*      */ import com.wurmonline.client.resources.textures.RawTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.resources.textures.TextureLoader;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.math.Quaternion;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.util.Random;
/*      */ import org.lwjgl.opengl.GL11;
/*      */ import org.lwjgl.opengl.GL13;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class SkyRenderer
/*      */   implements Job
/*      */ {
/*      */   private static final double DEGS_TO_RADS = 0.017453292519943295D;
/*      */   private static final int seed = 0;
/*      */   private final Random random;
/*      */   private final World world;
/*      */   private final Sky sky;
/*      */   private CloudRenderer cloudRenderer;
/*      */   private final Flames[] flames;
/*   50 */   private float glareRotation = 0.0F;
/*      */   
/*   52 */   private Color skyColor = new Color();
/*   53 */   private Color sunColor = new Color();
/*      */   
/*   55 */   private final int domeSubdivY = 29;
/*   56 */   private final int domeSubdivX = 16;
/*      */   
/*   58 */   private final Transform transform = new Transform();
/*   59 */   private final Transform[] transformPlanet = new Transform[16];
/*   60 */   private final Transform transformSun = new Transform();
/*      */   
/*   62 */   private final Matrix modelMatrixSun = new Matrix();
/*   63 */   private final Matrix modelMatrixSunPick = new Matrix();
/*   64 */   private final Matrix[] modelMatrixPlanet = new Matrix[16];
/*   65 */   private final Matrix[] modelMatrixPlanetPick = new Matrix[16];
/*   66 */   private final Matrix modelMatrixModifier = new Matrix();
/*   67 */   private final Matrix modelMatrixStars = new Matrix();
/*   68 */   private final Matrix modelMatrixRainbow = new Matrix();
/*   69 */   private final Matrix modelMatrixSunHalo = new Matrix();
/*   70 */   private final Matrix renderMatrix = new Matrix();
/*      */   
/*   72 */   private final Vector3f vecTick = new Vector3f();
/*   73 */   private final Vector3f vecSun = new Vector3f();
/*   74 */   private final Vector3f vecSunRes = new Vector3f();
/*   75 */   private final Vector3f vecPlanet = new Vector3f();
/*   76 */   private final Vector3f vecPlanetRes = new Vector3f();
/*   77 */   private final Vector3f vecMoonRender = new Vector3f();
/*   78 */   private final Vector3f vecMoonRenderSec = new Vector3f();
/*      */   
/*   80 */   private final Quaternion rotPlanet = new Quaternion();
/*   81 */   private final Quaternion rotPlanetSec = new Quaternion();
/*   82 */   private final Quaternion rotMoonRender = new Quaternion();
/*      */   
/*      */   private final Primitive primitiveSkydome;
/*      */   
/*      */   private final Primitive primitiveStarFixed;
/*      */   private final Primitive primitiveSun;
/*      */   private final Primitive primitiveSunPick;
/*   89 */   private final Primitive[] primitiveMoonPick = new Primitive[8];
/*   90 */   private final Primitive[] primitiveMoon = new Primitive[8];
/*      */   
/*   92 */   private final PostModulate[] modulateMoon = new PostModulate[8];
/*   93 */   private final RawTexture[] skyTextureMoon = new RawTexture[8];
/*      */ 
/*      */   
/*   96 */   private MaterialInstance materialSimple = null;
/*      */   
/*   98 */   private MaterialInstance materialMoon = null;
/*      */   
/*      */   private class PostModulate
/*      */     implements Primitive.CustomPrimitive
/*      */   {
/*      */     private final RawTexture skyTexture;
/*  104 */     private final FloatBuffer colorBuffer = BufferUtil.newFloatBuffer(4);
/*  105 */     private final Color color = new Color();
/*      */ 
/*      */     
/*      */     PostModulate(RawTexture skyTexture) {
/*  109 */       this.skyTexture = skyTexture;
/*      */     }
/*      */ 
/*      */     
/*      */     void setColor(float r, float g, float b, float a) {
/*  114 */       this.colorBuffer.put(r);
/*  115 */       this.colorBuffer.put(g);
/*  116 */       this.colorBuffer.put(b);
/*  117 */       this.colorBuffer.put(a);
/*  118 */       this.colorBuffer.rewind();
/*  119 */       this.color.set(r, g, b, a);
/*      */     }
/*      */ 
/*      */     
/*      */     public void preRender(Primitive primitive) {
/*  124 */       if (!GLHelper.useDeferredShading()) {
/*      */         
/*  126 */         GL13.glActiveTexture(33986);
/*  127 */         GL11.glEnable(3553);
/*  128 */         GL11.glBindTexture(3553, BuiltinTexture.getWhite().getId());
/*  129 */         GL11.glTexEnv(8960, 8705, this.colorBuffer);
/*  130 */         GL11.glTexEnvf(8960, 8704, 34160.0F);
/*  131 */         GL11.glTexEnvf(8960, 34161, 8448.0F);
/*  132 */         GL11.glTexEnvf(8960, 34162, 8448.0F);
/*  133 */         GL11.glTexEnvf(8960, 34176, 34166.0F);
/*  134 */         GL11.glTexEnvf(8960, 34192, 768.0F);
/*  135 */         GL11.glTexEnvf(8960, 34177, 34168.0F);
/*  136 */         GL11.glTexEnvf(8960, 34193, 768.0F);
/*  137 */         GL13.glActiveTexture(33987);
/*  138 */         GL11.glEnable(3553);
/*  139 */         GL11.glBindTexture(3553, this.skyTexture.getId());
/*  140 */         GL11.glTexEnvf(8960, 8704, 260.0F);
/*  141 */         GL13.glActiveTexture(33984);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public void postRender(Primitive primitive) {
/*  147 */       if (!GLHelper.useDeferredShading()) {
/*      */         
/*  149 */         GL13.glActiveTexture(33986);
/*  150 */         GL11.glBindTexture(3553, 0);
/*  151 */         GL11.glDisable(3553);
/*  152 */         GL11.glTexEnvf(8960, 8704, 8448.0F);
/*  153 */         GL13.glActiveTexture(33987);
/*  154 */         GL11.glBindTexture(3553, 0);
/*  155 */         GL11.glDisable(3553);
/*  156 */         GL11.glTexEnvf(8960, 8704, 8448.0F);
/*  157 */         GL13.glActiveTexture(33984);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public SkyRenderer(World world) {
/*  164 */     this.world = world;
/*  165 */     this.sky = world.getSky();
/*      */     
/*  167 */     this.flames = new Flames[40];
/*  168 */     for (int i = 0; i < this.flames.length; i++)
/*      */     {
/*  170 */       this.flames[i] = new Flames();
/*      */     }
/*      */     
/*  173 */     this.cloudRenderer = new BasicCloudRenderer(world);
/*  174 */     this.random = new Random();
/*      */     
/*  176 */     this.primitiveSkydome = new Primitive();
/*  177 */     this.primitiveStarFixed = new Primitive();
/*      */     
/*  179 */     this.primitiveSun = new Primitive();
/*  180 */     this.primitiveSunPick = new Primitive();
/*      */   }
/*      */ 
/*      */   
/*      */   public void init() {
/*  185 */     if (GLHelper.useDeferredShading()) {
/*      */       
/*  187 */       this.materialSimple = Material.load("material.simple").instance();
/*      */       
/*  189 */       this.materialMoon = Material.load("material.moon").instance();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  194 */     this.primitiveSkydome.blendmode = Primitive.BlendMode.OPAQUE;
/*  195 */     this.primitiveSkydome.statesort = 1;
/*  196 */     this.primitiveSkydome.type = Primitive.Type.TRIANGLESTRIP;
/*  197 */     this.primitiveSkydome.num = 984;
/*  198 */     this.primitiveSkydome.vertex = VertexBuffer.create(VertexBuffer.Usage.SKY, 986, true, false, false, true, false, 0, 0, true, true);
/*  199 */     generateSkydome();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  204 */     float[] stardata = new float[4000];
/*      */     
/*  206 */     Random localRandom = new Random(75332L);
/*  207 */     for (int i = 0; i < 1000; i++) {
/*      */       
/*  209 */       float d = localRandom.nextFloat() * localRandom.nextFloat();
/*  210 */       float x = localRandom.nextFloat() * 10.0F - 5.0F;
/*  211 */       float y = localRandom.nextFloat() * 10.0F - 5.0F;
/*  212 */       float z = localRandom.nextFloat() * 10.0F - 5.0F;
/*      */       
/*  214 */       stardata[0 + i * 4] = x;
/*  215 */       stardata[1 + i * 4] = y;
/*  216 */       stardata[2 + i * 4] = z;
/*  217 */       stardata[3 + i * 4] = d * 0.4F + 0.25F;
/*      */     } 
/*      */     
/*  220 */     this.primitiveStarFixed.blendmode = Primitive.BlendMode.OPAQUE;
/*  221 */     this.primitiveStarFixed.statesort = 2;
/*  222 */     this.primitiveStarFixed.type = Primitive.Type.POINTS;
/*  223 */     this.primitiveStarFixed.num = 1000;
/*  224 */     this.primitiveStarFixed.vertex = VertexBuffer.create(VertexBuffer.Usage.SKY, 1000, true, false, false, true, false, 0, 0, false, true);
/*  225 */     FloatBuffer vfixdata = this.primitiveStarFixed.vertex.lock();
/*  226 */     for (int j = 0; j < 1000; j++) {
/*      */       
/*  228 */       vfixdata.put(stardata[0 + j * 4]);
/*  229 */       vfixdata.put(stardata[1 + j * 4]);
/*  230 */       vfixdata.put(stardata[2 + j * 4]);
/*  231 */       vfixdata.put(stardata[3 + j * 4]);
/*  232 */       vfixdata.put(stardata[3 + j * 4]);
/*  233 */       vfixdata.put(stardata[3 + j * 4]);
/*  234 */       vfixdata.put(1.0F);
/*      */     } 
/*  236 */     this.primitiveStarFixed.vertex.unlock();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  257 */     this.primitiveSun.blendmode = Primitive.BlendMode.ALPHABLEND;
/*  258 */     this.primitiveSun.statesort = 4;
/*  259 */     this.primitiveSun.type = Primitive.Type.TRIANGLESTRIP;
/*  260 */     this.primitiveSun.num = 2;
/*  261 */     this.primitiveSun.vertex = VertexBuffer.create(VertexBuffer.Usage.SKY, 4, true, false, false, false, false, 2, 2, false, true);
/*  262 */     this.primitiveSun.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.sprite.sun");
/*  263 */     FloatBuffer vdata = this.primitiveSun.vertex.lock();
/*  264 */     vdata.put(new float[] { -1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, -1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  270 */     this.primitiveSun.vertex.unlock();
/*      */     
/*  272 */     this.primitiveSunPick.copyFrom(this.primitiveSun);
/*  273 */     this.primitiveSunPick.blendmode = Primitive.BlendMode.OPAQUE;
/*  274 */     this.primitiveSunPick.texture[0] = null;
/*  275 */     this.primitiveSunPick.statesort = 0;
/*  276 */     this.primitiveSunPick.twosided = true;
/*      */ 
/*      */ 
/*      */     
/*  280 */     for (int imoon = 0; imoon < 8; imoon++) {
/*      */       
/*  282 */       this.primitiveMoon[imoon] = this.primitiveSun.clone();
/*  283 */       (this.primitiveMoon[imoon]).statesort = 10 + imoon * 3;
/*  284 */       (this.primitiveMoon[imoon]).alphaval = 0.5F;
/*  285 */       (this.primitiveMoon[imoon]).alphatest = Primitive.TestFunc.GREATER;
/*  286 */       (this.primitiveMoon[imoon]).blendmode = Primitive.BlendMode.ALPHABLEND;
/*  287 */       (this.primitiveMoon[imoon]).texture[0] = (Texture)ResourceTextureLoader.getTexture("img.sprite.planet.normals.moon" + (imoon + 1));
/*  288 */       (this.primitiveMoon[imoon]).texenv[0] = Primitive.TexEnv.DOT3;
/*  289 */       (this.primitiveMoon[imoon]).texture[1] = (Texture)ResourceTextureLoader.getTexture("img.sprite.planet.moon" + (imoon + 1));
/*  290 */       (this.primitiveMoon[imoon]).texenv[1] = Primitive.TexEnv.MODULATE;
/*  291 */       (this.primitiveMoon[imoon]).nolight = true;
/*  292 */       (this.primitiveMoon[imoon]).nofog = false;
/*      */       
/*  294 */       this.primitiveMoonPick[imoon] = this.primitiveSunPick.clone();
/*  295 */       (this.primitiveMoonPick[imoon]).twosided = true;
/*      */       
/*  297 */       PreProcessedTextureData data = new PreProcessedTextureData(new byte[] { -1, -1, -1, -1 }, 1, 1, true);
/*  298 */       this.skyTextureMoon[imoon] = new RawTexture(GL11.glGenTextures(), data);
/*      */       
/*  300 */       TextureLoader.initTexture((Texture)this.skyTextureMoon[imoon], data, TextureLoader.Filter.NEAREST, false, false, false);
/*      */       
/*  302 */       this.modulateMoon[imoon] = new PostModulate(this.skyTextureMoon[imoon]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void execute(Object arg) {
/*  309 */     Queue queue = (Queue)arg;
/*      */     
/*  311 */     Debugs.beginDebugTimer(queue.timeDebug);
/*      */     
/*  313 */     renderSkydome(queue);
/*      */     
/*  315 */     renderSun(queue);
/*      */     
/*  317 */     renderSunHalo(queue);
/*      */     
/*  319 */     renderMoons(queue);
/*      */     
/*  321 */     double sangle = this.sky.getSun().getAngle();
/*  322 */     if (((80.0D < sangle && sangle < 122.0D) || (248.0D < sangle && sangle < 290.0D)) && 
/*  323 */       Weather.getInstance().getTemperature() > 0.0F)
/*      */     {
/*  325 */       renderRainbow(queue);
/*      */     }
/*      */     
/*  328 */     if (this.sky.isDoom())
/*      */     {
/*  330 */       renderBurningSky();
/*      */     }
/*      */     
/*  333 */     renderClouds(queue);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  343 */     Debugs.endDebugTimer(queue.timeDebug);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void generateSkydome() {
/*  348 */     FloatBuffer vdata = this.primitiveSkydome.vertex.lock();
/*  349 */     for (int y = 0; y < 29; y++) {
/*      */       
/*  351 */       float a1 = (y + 1.0F) / 16.0F;
/*  352 */       float a2 = y / 16.0F;
/*      */       
/*  354 */       float theta1 = (float)((a1 * 100.0F) * 0.017453292519943295D);
/*  355 */       float theta2 = (float)((a2 * 100.0F) * 0.017453292519943295D);
/*  356 */       float stheta1 = (float)Math.sin(theta1);
/*  357 */       float ctheta1 = (float)Math.cos(theta1);
/*  358 */       float stheta2 = (float)Math.sin(theta2);
/*  359 */       float ctheta2 = (float)Math.cos(theta2);
/*  360 */       float distance = 5.0F;
/*      */       
/*  362 */       for (int x = 0; x <= 16; x++) {
/*      */         
/*  364 */         float phi1 = (float)(((x + 0) * 360.0F / 16.0F) * 0.017453292519943295D);
/*      */         
/*  366 */         float x1 = (float)(Math.sin(phi1) * stheta1);
/*  367 */         float y1 = ctheta1;
/*  368 */         float z1 = (float)(Math.cos(phi1) * stheta1);
/*      */         
/*  370 */         float x2 = (float)(Math.sin(phi1) * stheta2);
/*  371 */         float y2 = ctheta2;
/*  372 */         float z2 = (float)(Math.cos(phi1) * stheta2);
/*      */         
/*  374 */         this.sky.getSkyColor(this.skyColor, phi1, theta1, true);
/*  375 */         vdata.put(x1 * 5.0F);
/*  376 */         vdata.put(y1 * 5.0F);
/*  377 */         vdata.put(z1 * 5.0F);
/*  378 */         vdata.put(this.skyColor.r);
/*  379 */         vdata.put(this.skyColor.g);
/*  380 */         vdata.put(this.skyColor.b);
/*  381 */         vdata.put(1.0F);
/*      */         
/*  383 */         this.sky.getSkyColor(this.skyColor, phi1, theta2, true);
/*  384 */         vdata.put(x2 * 5.0F);
/*  385 */         vdata.put(y2 * 5.0F);
/*  386 */         vdata.put(z2 * 5.0F);
/*  387 */         vdata.put(this.skyColor.r);
/*  388 */         vdata.put(this.skyColor.g);
/*  389 */         vdata.put(this.skyColor.b);
/*  390 */         vdata.put(1.0F);
/*      */       } 
/*      */     } 
/*  393 */     this.primitiveSkydome.vertex.unlock();
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderSkydome(Queue queue) {
/*  398 */     Primitive primSkydome = queue.reservePrimitive();
/*  399 */     primSkydome.copyFrom(this.primitiveSkydome);
/*      */     
/*  401 */     if (this.materialSimple != null) {
/*      */       
/*  403 */       primSkydome.materialInstance = this.materialSimple;
/*  404 */       primSkydome.program = this.materialSimple.getProgram();
/*  405 */       primSkydome.bindings = this.materialSimple.getProgramBindings();
/*      */     } 
/*  407 */     primSkydome.texture[0] = BuiltinTexture.getWhite();
/*  408 */     queue.queue(primSkydome, null);
/*      */ 
/*      */     
/*  411 */     if (this.sky.getStarColor() > 0.25F) {
/*      */       
/*  413 */       Primitive primStarFixed = queue.reservePrimitive();
/*  414 */       primStarFixed.copyFrom(this.primitiveStarFixed);
/*  415 */       primStarFixed.r = 1.0F;
/*  416 */       primStarFixed.g = 1.0F;
/*  417 */       primStarFixed.b = 1.0F;
/*  418 */       if (this.materialSimple != null) {
/*      */         
/*  420 */         primStarFixed.materialInstance = this.materialSimple;
/*  421 */         primStarFixed.program = this.materialSimple.getProgram();
/*  422 */         primStarFixed.bindings = this.materialSimple.getProgramBindings();
/*      */       } 
/*  424 */       primSkydome.texture[0] = BuiltinTexture.getWhite();
/*  425 */       queue.queue(primStarFixed, this.modelMatrixStars);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(Queue queue) {
/*  497 */     this.sky.getSun().setSkyRenderer(this);
/*      */     
/*  499 */     ColorPicker.pushName(99);
/*  500 */     pickSun(queue);
/*  501 */     ColorPicker.popName();
/*      */     
/*  503 */     for (int moon = 0; moon < this.sky.getMoonCount(); moon++) {
/*      */       
/*  505 */       this.sky.getMoon(moon).setSkyRenderer(this);
/*  506 */       ColorPicker.pushName(moon);
/*  507 */       pickMoon(queue, moon);
/*  508 */       ColorPicker.popName();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderBurningSky() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void renderRainbow(Queue queue) {
/*  559 */     Primitive p = queue.reservePrimitive();
/*  560 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/*  561 */     p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.sprite.rainbow");
/*  562 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/*  563 */     float str = (Weather.getInstance()).rain;
/*  564 */     if (str > 0.25F) str = 0.25F; 
/*  565 */     this.sky.getSunColor(this.sunColor, false);
/*  566 */     p.setColor(this.sunColor.r, this.sunColor.g, this.sunColor.b, str);
/*  567 */     p.vertex = Primitive.staticVertexSquareCentered2D;
/*  568 */     p.type = Primitive.Type.TRIANGLESTRIP;
/*  569 */     p.num = 2;
/*  570 */     p.blendmode = Primitive.BlendMode.ALPHAADD;
/*      */     
/*  572 */     if (this.materialSimple != null) {
/*      */       
/*  574 */       p.materialInstance = this.materialSimple;
/*  575 */       p.program = this.materialSimple.getProgram();
/*  576 */       p.bindings = this.materialSimple.getProgramBindings();
/*      */     } 
/*      */     
/*  579 */     queue.queue(p, this.modelMatrixRainbow);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderSunHalo(Queue queue) {
/*  584 */     Primitive p = queue.reservePrimitive();
/*  585 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/*  586 */     p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.sprite.sunglare");
/*  587 */     p.setColor(1.0F, 1.0F, 1.0F, 0.3F);
/*  588 */     p.vertex = Primitive.staticVertexSquareCentered2D;
/*  589 */     p.type = Primitive.Type.TRIANGLESTRIP;
/*  590 */     p.num = 2;
/*  591 */     if (this.materialSimple != null) {
/*      */       
/*  593 */       p.materialInstance = this.materialSimple;
/*  594 */       p.program = this.materialSimple.getProgram();
/*  595 */       p.bindings = this.materialSimple.getProgramBindings();
/*      */     } 
/*      */     
/*  598 */     queue.queue(p, this.modelMatrixSunHalo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void calculateSunRenderTransform(Planet sun, Transform tform, float distance) {
/*  614 */     tform.translation.set(sun.getVector().getX() * distance, -sun.getVector().getZ() * distance, sun.getVector().getY() * distance);
/*      */ 
/*      */     
/*  617 */     this.vecSun.set(sun.getVector().getX(), -sun.getVector().getZ(), sun.getVector().getY());
/*  618 */     Vector3f.UNIT_Z.cross(this.vecSun, this.vecSunRes);
/*  619 */     this.vecSunRes.normalizeLocal();
/*      */     
/*  621 */     float cosval = Vector3f.UNIT_Z.dot(this.vecSun);
/*  622 */     if (cosval < -0.99F) {
/*      */       
/*  624 */       tform.rotation.fromAngles(3.1415927F, 0.0F, 0.0F);
/*      */     }
/*  626 */     else if (cosval < 0.99F) {
/*      */       
/*  628 */       float angle = (float)Math.acos(cosval);
/*  629 */       tform.rotation.fromAxisAngle(this.vecSunRes, angle);
/*      */     }
/*      */     else {
/*      */       
/*  633 */       tform.rotation.identity();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void calculatePlanetRenderTransform(Planet sun, Planet planet, Transform tform, float distance) {
/*  660 */     this.rotPlanet.identity();
/*  661 */     if (!planet.getDontUpdateAngle()) {
/*      */       
/*  663 */       this.rotPlanet.fromAngles(0.0F, (float)(sun.rotationAngle1 * 0.017453292519943295D), 0.0F);
/*  664 */       this.rotPlanetSec.fromAngles((float)(-sun.angle * 0.017453292519943295D), 0.0F, 0.0F);
/*  665 */       this.rotPlanet.mult(this.rotPlanetSec);
/*      */       
/*  667 */       this.rotPlanetSec.fromAngles(0.0F, (float)(sun.rotationAngle2 * 0.017453292519943295D), 0.0F);
/*  668 */       this.rotPlanet.mult(this.rotPlanetSec);
/*      */     } 
/*      */     
/*  671 */     this.vecPlanet.set(planet.getVector().getX() * distance, -planet.getVector().getZ() * distance, planet.getVector().getY() * distance);
/*  672 */     this.rotPlanet.rotate(this.vecPlanet, tform.translation);
/*      */ 
/*      */     
/*  675 */     this.vecPlanet.set(tform.translation).normalizeLocal();
/*  676 */     Vector3f.UNIT_Z.cross(this.vecPlanet, this.vecPlanetRes);
/*  677 */     this.vecPlanetRes.normalizeLocal();
/*      */     
/*  679 */     float cosval = Vector3f.UNIT_Z.dot(this.vecPlanet);
/*  680 */     if (cosval < -0.99F) {
/*      */       
/*  682 */       tform.rotation.fromAngles(3.1415927F, 0.0F, 0.0F);
/*      */     }
/*  684 */     else if (cosval < 0.99F) {
/*      */       
/*  686 */       float angle = (float)Math.acos(cosval);
/*  687 */       tform.rotation.fromAxisAngle(this.vecPlanetRes, angle);
/*      */     }
/*      */     else {
/*      */       
/*  691 */       tform.rotation.identity();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderSun(Queue queue) {
/*  697 */     Primitive primSun = queue.reservePrimitive();
/*  698 */     primSun.copyFrom(this.primitiveSun);
/*      */     
/*  700 */     if (this.materialSimple != null) {
/*      */       
/*  702 */       primSun.materialInstance = this.materialSimple;
/*  703 */       primSun.program = this.materialSimple.getProgram();
/*  704 */       primSun.bindings = this.materialSimple.getProgramBindings();
/*      */     } 
/*  706 */     queue.queue(primSun, this.modelMatrixSun);
/*      */   }
/*      */ 
/*      */   
/*      */   void pickSun(Queue queue) {
/*  711 */     Primitive primSun = queue.reservePrimitive();
/*  712 */     primSun.copyFrom(this.primitiveSunPick);
/*  713 */     primSun.setColor(ColorPicker.colorCurrent());
/*  714 */     queue.queue(primSun, this.modelMatrixSunPick);
/*      */   }
/*      */ 
/*      */   
/*      */   void pickMoon(Queue queue, int moon) {
/*  719 */     Primitive primMoon = queue.reservePrimitive();
/*  720 */     primMoon.copyFrom(this.primitiveMoonPick[moon]);
/*  721 */     primMoon.setColor(ColorPicker.colorCurrent());
/*  722 */     queue.queue(primMoon, this.modelMatrixPlanetPick[moon]);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderMoons(Queue queue) {
/*  727 */     for (int moon = 0; moon < this.sky.getMoonCount() && moon < 8; moon++) {
/*      */       
/*  729 */       Primitive primMoon = queue.reservePrimitive();
/*  730 */       primMoon.copyFrom(this.primitiveMoon[moon]);
/*      */       
/*  732 */       if (this.materialMoon != null) {
/*      */         
/*  734 */         primMoon.materialInstance = this.materialMoon;
/*  735 */         primMoon.program = this.materialMoon.getProgram();
/*  736 */         primMoon.bindings = this.materialMoon.getProgramBindings();
/*  737 */         primMoon.texture[2] = (Texture)this.skyTextureMoon[moon];
/*  738 */         primMoon.materialColor = (this.modulateMoon[moon]).color;
/*      */       } 
/*  740 */       queue.queue(primMoon, this.modelMatrixPlanet[moon]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderGlare() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void postRender(boolean isReflection) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tick() {
/*  936 */     this.cloudRenderer.tick();
/*      */     
/*  938 */     if (!this.sky.isDoom()) {
/*      */       
/*  940 */       for (int i = 0; i < this.flames.length; i++)
/*      */       {
/*  942 */         this.flames[i].init();
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/*  947 */       for (int i = 0; i < this.flames.length; i++)
/*      */       {
/*  949 */         this.flames[i].tick();
/*      */       }
/*      */     } 
/*      */     
/*  953 */     calculateSunRenderTransform(this.sky.getSun(), this.transformSun, 3.0F);
/*  954 */     this.modelMatrixSun.fromTransformAndScale(this.transformSun, this.sky.getSun().getSize() * 0.3F);
/*      */     
/*  956 */     calculateSunRenderTransform(this.sky.getSun(), this.transform, 10.0F);
/*  957 */     this.modelMatrixSunPick.fromTransformAndScale(this.transform, this.sky.getSun().getSize());
/*      */     
/*  959 */     for (int moon = 0; moon < this.sky.getMoonCount() && moon < 8; moon++) {
/*      */       
/*  961 */       Planet planet = this.sky.getMoon(moon);
/*  962 */       if (this.transformPlanet[moon] == null) {
/*  963 */         this.transformPlanet[moon] = new Transform();
/*      */       }
/*  965 */       float distance = 7.0F;
/*  966 */       calculatePlanetRenderTransform(this.sky.getSun(), planet, this.transformPlanet[moon], distance);
/*  967 */       if (this.modelMatrixPlanet[moon] == null)
/*  968 */         this.modelMatrixPlanet[moon] = new Matrix(); 
/*  969 */       this.modelMatrixPlanet[moon].fromTransformAndScale(this.transformPlanet[moon], planet.getSize() * distance / 10.0F);
/*      */       
/*  971 */       calculatePlanetRenderTransform(this.sky.getSun(), planet, this.transform, 10.0F);
/*  972 */       if (this.modelMatrixPlanetPick[moon] == null)
/*  973 */         this.modelMatrixPlanetPick[moon] = new Matrix(); 
/*  974 */       this.modelMatrixPlanetPick[moon].fromTransformAndScale(this.transform, planet.getSize());
/*      */       
/*  976 */       this.modulateMoon[moon].setColor(planet.getR(), planet.getG(), planet.getB(), 1.0F);
/*      */       
/*  978 */       this.vecTick.set((this.transformPlanet[moon]).translation).normalizeLocal();
/*  979 */       float theta = (float)(1.5707963267948966D - Math.asin(this.vecTick.y));
/*      */       
/*  981 */       Color color = new Color();
/*  982 */       this.sky.getSkyColor(color, 0.0F, theta, true);
/*  983 */       PreProcessedTextureData data = new PreProcessedTextureData(new byte[] { (byte)(int)(color.r * 255.0F), (byte)(int)(color.g * 255.0F), (byte)(int)(color.b * 255.0F), -1 }, 1, 1, true);
/*      */       
/*  985 */       TextureLoader.initTexture((Texture)this.skyTextureMoon[moon], data, TextureLoader.Filter.NEAREST, false, false, false);
/*      */       
/*  987 */       this.vecMoonRender.set((this.transformPlanet[moon]).translation).normalizeLocal();
/*  988 */       this.vecMoonRenderSec.set(this.transformSun.translation).normalizeLocal().multLocal(10.0F);
/*      */       
/*  990 */       float x = this.vecMoonRenderSec.x - this.vecMoonRender.x;
/*  991 */       float y = this.vecMoonRenderSec.y - this.vecMoonRender.y;
/*  992 */       float z = this.vecMoonRenderSec.z - this.vecMoonRender.z;
/*  993 */       this.vecMoonRender.set(x, y, z).normalizeLocal();
/*      */ 
/*      */       
/*  996 */       this.rotMoonRender.set((this.transformPlanet[moon]).rotation);
/*  997 */       this.rotMoonRender.conjugate();
/*  998 */       this.rotMoonRender.rotate(this.vecMoonRender, this.vecMoonRenderSec);
/*      */       
/* 1000 */       this.primitiveMoon[moon].setColor(this.vecMoonRenderSec.x * 0.5F + 0.5F, this.vecMoonRenderSec.y * 0.5F + 0.5F, -this.vecMoonRenderSec.z * 0.5F + 0.5F, 1.0F);
/*      */ 
/*      */ 
/*      */       
/* 1004 */       (this.primitiveMoon[moon]).custom = this.modulateMoon[moon];
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1009 */     float rainbowScale = 20.0F;
/*      */     
/* 1011 */     this.modelMatrixModifier.fromTranslationRotation(0.0F, 0.0F, 0.0F, 3.1415927F, 0.0F, 0.0F);
/* 1012 */     Matrix.mult(this.modelMatrixModifier, this.modelMatrixSun, this.modelMatrixRainbow);
/* 1013 */     this.renderMatrix.scale(20.0F);
/*      */ 
/*      */ 
/*      */     
/* 1017 */     this.modelMatrixStars.fromRotation((float)Math.toRadians((this.sky.getSun()).angle), 0.0F, 0.0F);
/*      */ 
/*      */ 
/*      */     
/* 1021 */     float haloScale = 11.0F;
/*      */     
/* 1023 */     this.modelMatrixModifier.fromTranslationAndNonUniformScale(0.0F, 0.0F, 0.0F, 11.0F, 11.0F, 11.0F);
/* 1024 */     Matrix.mult(this.modelMatrixSun, this.modelMatrixModifier, this.modelMatrixSunHalo);
/*      */   }
/*      */ 
/*      */   
/*      */   public void renderClouds(Queue queue) {
/* 1029 */     this.cloudRenderer.render(queue);
/*      */   }
/*      */ 
/*      */   
/*      */   public PickableUnit getPickedItem(int id) {
/* 1034 */     if (id == 99) {
/* 1035 */       return this.sky.getSun();
/*      */     }
/* 1037 */     return this.sky.getMoon(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CloudRenderer getCloudRenderer() {
/* 1045 */     return this.cloudRenderer;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\SkyRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */