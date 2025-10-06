/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RiftSpawnEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private CustomParticleEffect particleEffect;
/*     */   private final float xPosition;
/*     */   private final float yPosition;
/*     */   private final float hPosition;
/*     */   private final float height;
/*     */   private final float r;
/*     */   private final float g;
/*     */   private final float b;
/*     */   private final Color lightColor;
/*     */   private final Vector4f lightPosition;
/*     */   private final IFloat brightness;
/*     */   private float beamTime;
/*     */   private final VertexBuffer vbo;
/*     */   private final MaterialInstance material;
/*     */   
/*     */   public RiftSpawnEffect(World world, float x, float y, float h) {
/*  44 */     super(world);
/*     */     
/*  46 */     this.xPosition = x;
/*  47 */     this.yPosition = y;
/*  48 */     this.hPosition = h;
/*     */     
/*  50 */     this.height = h + 2000.0F;
/*  51 */     this.beamTime = 0.0F;
/*  52 */     this.r = 1.0F;
/*  53 */     this.g = 0.0F;
/*  54 */     this.b = 0.0F;
/*     */     
/*  56 */     this.brightness = new IFloat(0.0F);
/*  57 */     this.lightColor = new Color(this.r, this.g, this.b, 1.0F);
/*  58 */     this.lightPosition = new Vector4f(x, y, h, 1.0F);
/*     */     
/*  60 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 40, true, false, false, true, false, 2, 2, true, true);
/*     */ 
/*     */     
/*  63 */     initializeParticleEffect();
/*     */     
/*  65 */     if (GLHelper.useDeferredShading()) {
/*  66 */       this.material = Material.load("material.simple").instance();
/*     */     } else {
/*  68 */       this.material = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void initializeParticleEffect() {
/*  73 */     String effectName = "spawneffect";
/*  74 */     CustomParticleEffectInfo effectInfo = CustomParticleEffectXml.getCustomParticleList().get("spawneffect");
/*     */     
/*  76 */     if (effectInfo != null) {
/*     */       
/*  78 */       this.particleEffect = new CustomParticleEffect(this.world, "spawneffect", "");
/*  79 */       effectInfo.getColorChanges().add(new CustomParticleEffectInfo.TimedColorChange(0.01F, this.r, this.g, this.b, effectInfo.getStartA()));
/*  80 */       effectInfo.getColorChanges().add(new CustomParticleEffectInfo.TimedColorChange(effectInfo.getMaxLife() - 0.01F, this.r, this.g, this.b, effectInfo.getEndA()));
/*  81 */       this.particleEffect.setPosition(this.xPosition, this.height, this.yPosition);
/*  82 */       this.particleEffect.initialize(effectInfo.isLocal(), effectInfo.getTextureName(), effectInfo.getAnimateTexture(), effectInfo.getTotalParticles(), effectInfo
/*  83 */           .getTimeToAddparticles(), effectInfo.getEndTime(), effectInfo.getMinNumberOfParticles(), effectInfo
/*  84 */           .getMaxNumberOfParticles(), effectInfo.getxPosition(), effectInfo.getyPosition(), effectInfo.getzPosition(), effectInfo
/*  85 */           .getStartRotation(), effectInfo.getMinStartSize(), effectInfo.getMaxStartSize(), effectInfo.getMinEndSize(), effectInfo
/*  86 */           .getMaxEndSize(), effectInfo.getMinLife(), effectInfo.getMaxLife(), effectInfo.getMinForceX(), effectInfo.getMaxForceX(), effectInfo
/*  87 */           .getMinForceY(), effectInfo.getMaxForceY(), effectInfo.getMinForceZ(), effectInfo.getMaxForceZ(), effectInfo
/*  88 */           .getMinForceRotation(), effectInfo.getMaxForceRotation(), effectInfo.getMinGravityX(), effectInfo.getMaxGravityX(), effectInfo
/*  89 */           .getMinGravityY(), effectInfo.getMaxGravityY(), effectInfo.getMinGravityZ(), effectInfo
/*  90 */           .getMaxGravityZ(), this.r, this.g, this.b, effectInfo
/*     */           
/*  92 */           .getStartA(), this.r, this.g, this.b, effectInfo
/*     */           
/*  94 */           .getEndA(), effectInfo.getBlendMode(), effectInfo
/*  95 */           .isSunLight(), null, 0, 0.0F, effectInfo.getScaleParticleAfterRenderable(), effectInfo.getFullTexture(), effectInfo
/*  96 */           .getColorChanges(), effectInfo.getSizeChanges());
/*     */       
/*  98 */       this.world.getWorldRenderer().getEffectRenderer().addEffect(this.particleEffect);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 105 */     if (this.vbo != null) {
/* 106 */       this.vbo.delete();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float frac) {
/* 112 */     renderBeam(queue, frac, this.xPosition - this.world.getRenderOriginX(), this.yPosition - this.world.getRenderOriginY());
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBeam(Queue queue, float alpha, float endX, float endY) {
/* 117 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/* 119 */     for (int i = 0; i < 7; i++) {
/*     */       
/* 121 */       float s = this.brightness.getValue(alpha) * 2.0F + 1.0F;
/*     */       
/* 123 */       float x = (float)Math.sin(i / 7.0D * Math.PI * 2.0D) * s;
/* 124 */       float y = (float)Math.cos(i / 7.0D * Math.PI * 2.0D) * s;
/*     */       
/* 126 */       float vo = -(i / 7.0F - (this.beamTime + alpha) / 28.0F);
/* 127 */       float uo2 = 0.0F;
/* 128 */       float vo2 = -(i / 7.0F - (this.beamTime + alpha) / 8.0F);
/*     */       
/* 130 */       if (i > 0) {
/*     */         
/* 132 */         vertex.put(endX + x); vertex.put(this.hPosition); vertex.put(endY + y);
/* 133 */         vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 134 */         vertex.put(0.0F); vertex.put(0.0F + vo);
/* 135 */         vertex.put(0.0F); vertex.put(0.0F + vo2);
/*     */       } 
/*     */       
/* 138 */       vertex.put(endX + x); vertex.put(this.hPosition); vertex.put(endY + y);
/* 139 */       vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 140 */       vertex.put(0.0F); vertex.put(0.0F + vo);
/* 141 */       vertex.put(0.0F); vertex.put(0.0F + vo2);
/*     */       
/* 143 */       vertex.put(endX + x); vertex.put(this.height); vertex.put(endY + y);
/* 144 */       vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 145 */       vertex.put(0.0F); vertex.put(50.0F + vo);
/* 146 */       vertex.put(0.0F); vertex.put(700.0F + vo2);
/*     */       
/* 148 */       vertex.put(endX - x); vertex.put(this.hPosition); vertex.put(endY - y);
/* 149 */       vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 150 */       vertex.put(1.0F); vertex.put(0.0F + vo);
/* 151 */       vertex.put(2.0F); vertex.put(0.0F + vo2);
/*     */       
/* 153 */       vertex.put(endX - x); vertex.put(this.height); vertex.put(endY - y);
/* 154 */       vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 155 */       vertex.put(1.0F); vertex.put(50.0F + vo);
/* 156 */       vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       
/* 158 */       if (i < 6) {
/*     */         
/* 160 */         vertex.put(endX - x); vertex.put(this.height); vertex.put(endY - y);
/* 161 */         vertex.put(this.r); vertex.put(this.g); vertex.put(this.b); vertex.put(1.0F);
/* 162 */         vertex.put(1.0F); vertex.put(50.0F + vo);
/* 163 */         vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     this.vbo.unlock();
/*     */     
/* 169 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 171 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 172 */     p.blendmode = Primitive.BlendMode.ADD;
/* 173 */     p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.shape");
/* 174 */     p.texture[1] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.noise");
/* 175 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 176 */     p.texenv[1] = Primitive.TexEnv.MODULATE;
/* 177 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 178 */     p.twosided = true;
/* 179 */     p.nolight = true;
/* 180 */     p.nofog = true;
/* 181 */     p.vertex = this.vbo;
/* 182 */     p.index = null;
/* 183 */     p.num = this.vbo.getNumVertex() - 2;
/*     */     
/* 185 */     if (this.material != null) {
/*     */       
/* 187 */       p.materialInstance = this.material;
/* 188 */       p.program = this.material.getProgram();
/* 189 */       p.bindings = this.material.getProgramBindings();
/*     */     } 
/* 191 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 197 */     this.beamTime++;
/* 198 */     this.brightness.setValue((float)(Math.sin((this.beamTime / 54.4242F)) + Math.sin((this.beamTime / 29.432F)) * 0.5D) + 2.5F);
/*     */     
/* 200 */     float t = this.world.getSecondsPlayed() / 2.0F;
/* 201 */     this.lightPosition.x = this.xPosition + (float)Math.sin(t) * 2.0F;
/* 202 */     this.lightPosition.y = this.yPosition + (float)Math.cos(t) * 2.0F;
/* 203 */     this.lightPosition.z = this.hPosition + (float)Math.sin((this.world.getSecondsPlayed() / 5.0F)) * 5.0F + 5.0F;
/*     */     
/* 205 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removed() {
/* 211 */     if (this.particleEffect != null)
/*     */     {
/* 213 */       this.particleEffect.removeEffectInNextGameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 220 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 226 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 232 */     float s = this.brightness.getValue(alpha) * 2.0F + 1.0F;
/* 233 */     return s * 25.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 239 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 245 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\RiftSpawnEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */