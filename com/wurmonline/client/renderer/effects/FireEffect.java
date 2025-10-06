/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.sound.FixedSoundSource;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FireEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*  36 */   private static Random random = new Random(System.nanoTime());
/*  37 */   private Vector4f position = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*  38 */   private Vector4f positionInterp = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*  39 */   protected Color colorInterp = new Color();
/*     */   private Color overrideColor;
/*     */   private final IFloat color;
/*     */   private final IFloat size;
/*  43 */   private float sizeScale = 1.0F;
/*  44 */   private float radius = 0.5F;
/*  45 */   private float lightsHOffset = 0.0F;
/*  46 */   private float hSmokeOffset = 0.0F;
/*     */ 
/*     */   
/*     */   private int modifier;
/*     */   
/*  51 */   private final float[][] textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final CellRenderable cellRenderable;
/*     */ 
/*     */ 
/*     */   
/*  60 */   private float time = 0.0F;
/*     */ 
/*     */   
/*     */   private static final String SOUND_BASE_MAPPING = "sound.ambient.fire";
/*     */ 
/*     */   
/*     */   private static final float SOUND_LENGTH = 8.0F;
/*     */   
/*     */   private float lastSoundEvent;
/*     */   
/*  70 */   private final Matrix modelMatrix = Matrix.createIdentity();
/*     */ 
/*     */ 
/*     */   
/*     */   public FireEffect(World world, CellRenderable cellRenderable, float x, float y, float h) {
/*  75 */     super(world);
/*  76 */     this.cellRenderable = cellRenderable;
/*  77 */     this.position.x = x;
/*  78 */     this.position.y = y;
/*  79 */     this.position.z = h;
/*  80 */     this.position.w = 1.0F;
/*  81 */     this.color = new IFloat(0.7F);
/*  82 */     this.size = new IFloat(50.0F);
/*  83 */     this.modifier = 0;
/*     */ 
/*     */     
/*  86 */     this.lastSoundEvent = random.nextFloat() * 7.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public FireEffect(World world, float x, float y, float h) {
/*  91 */     super(world);
/*  92 */     this.position.x = x;
/*  93 */     this.position.y = y;
/*  94 */     this.position.z = h;
/*  95 */     this.position.w = 1.0F;
/*  96 */     this.color = new IFloat(0.7F);
/*  97 */     this.size = new IFloat(50.0F);
/*  98 */     this.modifier = 0;
/*  99 */     this.cellRenderable = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public FireEffect(World world, String name, float x, float y, float h) {
/* 104 */     super(world);
/* 105 */     this.position.x = x;
/* 106 */     this.position.y = y;
/* 107 */     this.position.z = h;
/* 108 */     this.position.w = 1.0F;
/* 109 */     this.color = new IFloat(0.7F);
/* 110 */     this.size = new IFloat(50.0F);
/* 111 */     this.modifier = 0;
/* 112 */     this.cellRenderable = null;
/*     */     
/* 114 */     if (name.contains("forge")) {
/*     */       
/* 116 */       this.position.z += 0.8F;
/* 117 */       this.hSmokeOffset = 3.0F;
/*     */     }
/* 119 */     else if (name.contains("oven")) {
/*     */       
/* 121 */       this.position.z += 0.8F;
/* 122 */       this.hSmokeOffset = 3.8F;
/*     */     }
/* 124 */     else if (name.contains("fireplace")) {
/*     */       
/* 126 */       this.position.z += 0.3F;
/* 127 */       this.hSmokeOffset = 2.3F;
/*     */     }
/* 129 */     else if (name.contains("campfire")) {
/*     */       
/* 131 */       if (!Options.useGLSL.disabled()) {
/* 132 */         this.lightsHOffset = 0.75F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDistortion(Queue queue, float alpha) {
/* 144 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 146 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 147 */     p.twosided = true;
/* 148 */     p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.fx.displace");
/* 149 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 150 */     p.num = 2;
/* 151 */     p.vertex = Primitive.staticVertexSquareCentered2D;
/* 152 */     p.index = null;
/* 153 */     queue.queue(p, this.modelMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 164 */     super.gameTick();
/*     */     
/* 166 */     if (this.cellRenderable != null) {
/*     */       
/* 168 */       setX(this.cellRenderable.getXPos());
/* 169 */       setY(this.cellRenderable.getYPos());
/* 170 */       setH(this.cellRenderable.getHPos());
/*     */       
/* 172 */       this.time++;
/* 173 */       if (this.time >= 100.0F)
/*     */       {
/* 175 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 180 */     if (Options.playEmotes.value() && getWorld().getSecondsPlayed() - this.lastSoundEvent > 7.5F) {
/*     */       
/* 182 */       getWorld().getSoundEngine().play("sound.ambient.fire" + (random.nextInt(3) + 1), (SoundSource)new FixedSoundSource(this.position.x, this.position.y, this.position.z), 0.5F, 0.1F, 1.0F, false, false);
/*     */       
/* 184 */       this.lastSoundEvent = getWorld().getSecondsPlayed();
/*     */     } 
/*     */     
/* 187 */     if (!Options.useAlphaParticles.value()) {
/* 188 */       return true;
/*     */     }
/* 190 */     if (random.nextFloat() <= 0.15F) {
/*     */ 
/*     */       
/* 193 */       SmokeParticle smokeParticle = new SmokeParticle(getWorld(), this.position.x + (float)(Math.random() - 0.5D) * this.radius, this.position.y + (float)(Math.random() - 0.5D) * this.radius, this.position.z + this.hSmokeOffset + (float)(Math.random() - 0.5D) * 0.1F + 0.5F, 200, random, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 198 */       if (getLayer() == -1 && 
/* 199 */         getWorld().getCaveBuffer().getTileType((int)this.position.x / 4, (int)this.position.y / 4) != Tiles.Tile.TILE_CAVE_EXIT) {
/*     */         
/* 201 */         float ceiling = getWorld().getCaveBuffer().getInterpolatedCeiling(this.position.x, this.position.y);
/* 202 */         smokeParticle.setChimneyOpeningHeight(ceiling);
/* 203 */         smokeParticle.setMaxH(ceiling);
/* 204 */         smokeParticle.setLayer(-1);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 212 */       smokeParticle.setTexture("img.sprite.smoke.fire");
/* 213 */       getWorld().getWorldRenderer().addParticle((Particle)smokeParticle);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     for (int i = 0; i < 4; i++) {
/*     */ 
/*     */       
/* 235 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.position.x + (float)(Math.random() - 0.5D) * this.radius, this.position.y + (float)(Math.random() - 0.5D) * this.radius, this.position.z - 0.1F, 1, random, 1);
/*     */ 
/*     */       
/* 238 */       keyframeAlphaParticle.setTexture("img.sprite.fireflame");
/* 239 */       keyframeAlphaParticle.setTexCoord(this.textureCoords[random.nextInt(4)]);
/* 240 */       keyframeAlphaParticle.setXFlip(random.nextBoolean());
/*     */       
/* 242 */       int life = (int)((random.nextInt(15) + 5) * this.sizeScale);
/* 243 */       float xParticlePosition = (random.nextInt(5) * 2 - 4) / 100.0F;
/* 244 */       float yParticlePosition = (random.nextInt(5) * 2 - 4) / 100.0F;
/* 245 */       float rot = 0.0F;
/*     */       
/* 247 */       if (random.nextFloat() > 0.5D) {
/*     */         
/* 249 */         rot = (random.nextInt(45) + 22);
/*     */       }
/*     */       else {
/*     */         
/* 253 */         rot = -(random.nextInt(45) + 22);
/*     */       } 
/*     */       
/* 256 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 0.6F * this.sizeScale, xParticlePosition, yParticlePosition, 0.04F, 0.0F));
/*     */       
/* 258 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, 1.0F, 0.3F, 0.0F, 0.3F, 0.6F * this.sizeScale, 0.0F, 0.0F, 0.04F, rot / 2.0F));
/*     */       
/* 260 */       keyframeAlphaParticle
/* 261 */         .addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 0.0F, 0.3F * this.sizeScale, -xParticlePosition * 2.0F, -yParticlePosition * 2.0F, 0.04F, rot));
/*     */ 
/*     */       
/* 264 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */     
/* 267 */     float c = this.color.getValue();
/* 268 */     float s = this.size.getValue();
/*     */     
/* 270 */     c += (float)((Math.random() - 0.5D) * 0.20000000298023224D);
/* 271 */     s += (float)((Math.random() - 0.5D) * 1.0D);
/*     */     
/* 273 */     c = (c * 4.0F + 0.8F) / 5.0F;
/* 274 */     s = (s * 4.0F + 30.0F) / 5.0F;
/* 275 */     if (c < 0.0F)
/* 276 */       c = 0.0F; 
/* 277 */     if (c > 1.0F)
/* 278 */       c = 1.0F; 
/* 279 */     if (s < 0.0F)
/* 280 */       s = 0.0F; 
/* 281 */     if (s > 100.0F) {
/* 282 */       s = 100.0F;
/*     */     }
/* 284 */     this.color.setValue(c);
/* 285 */     this.size.setValue(s);
/*     */     
/* 287 */     this.modelMatrix.fromTranslationRotation(this.position.x - this.world
/* 288 */         .getRenderOriginX(), this.position.z + 1.0F, this.position.y - this.world.getRenderOriginY(), 
/* 289 */         (float)Math.toRadians(-this.world.getPlayerRotY()), 
/* 290 */         (float)Math.toRadians(-this.world.getPlayerRotX()), 
/* 291 */         (float)Math.toRadians((this.world.getSecondsPlayed() * 360.0F)));
/*     */     
/* 293 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLightColor(Color color) {
/* 298 */     this.overrideColor = color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 309 */     if (this.overrideColor != null)
/* 310 */       return this.overrideColor; 
/* 311 */     float c = this.color.getValue(alpha);
/* 312 */     this.colorInterp.r = c;
/* 313 */     this.colorInterp.g = c * 0.9F;
/* 314 */     this.colorInterp.b = c * 0.8F;
/* 315 */     this.colorInterp.a = 1.0F;
/* 316 */     return this.colorInterp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 327 */     return this.size.getValue(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 338 */     this.positionInterp.x = this.position.x;
/* 339 */     this.positionInterp.y = this.position.y;
/* 340 */     this.position.z += this.lightsHOffset;
/* 341 */     this.positionInterp.w = this.position.w;
/* 342 */     return this.positionInterp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final Vector4f getPosition() {
/* 352 */     return this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setX(float aX) {
/* 361 */     this.position.x = aX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setY(float aY) {
/* 370 */     this.position.y = aY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setH(float aH) {
/* 379 */     this.position.z = aH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLightsHOffset(float lightsHOffset) {
/* 384 */     this.lightsHOffset = lightsHOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 395 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final float getSizeScale() {
/* 403 */     return this.sizeScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setSizeScale(float aSizeScale) {
/* 412 */     this.sizeScale = aSizeScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getRadius() {
/* 420 */     return this.radius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setRadius(float aRadius) {
/* 429 */     this.radius = aRadius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final Random getRandom() {
/* 437 */     return random;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final IFloat getSize() {
/* 445 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 451 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 453 */       return "Generic fire at (" + this.position.x + "," + this.position.z + "," + this.position.y + ")";
/*     */     }
/* 455 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 461 */     return this.modifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setModifier(int modifier) {
/* 466 */     this.modifier = modifier;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FireEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */