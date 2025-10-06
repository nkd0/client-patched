/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IndentationEffect
/*     */   extends Effect
/*     */ {
/*     */   private float timer;
/*     */   private final float xPosition;
/*     */   private final float yPosition;
/*     */   private final float hPosition;
/*     */   private final IFloat brightness;
/*     */   private int time;
/*     */   private final float height;
/*     */   private final Random random;
/*     */   private final float radiusMeters;
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private final int entityId;
/*     */   private boolean holy;
/*     */   private float particleRadius;
/*     */   private float particleSpeed;
/*     */   private float particleR;
/*     */   private float particleG;
/*     */   private float particleB;
/*     */   private String textureName;
/*     */   private int blendOption;
/*     */   private final VertexBuffer vbo;
/*     */   
/*     */   public IndentationEffect(World world, float x, float y, float h, float radius, byte entityId) {
/*  47 */     super(world);
/*  48 */     this.timer = 0.0F;
/*  49 */     this.xPosition = x;
/*  50 */     this.yPosition = y;
/*  51 */     this.hPosition = h - 10.0F;
/*     */     
/*  53 */     this.brightness = new IFloat(0.0F);
/*  54 */     this.time = 0;
/*  55 */     this.height = 5000.0F;
/*  56 */     this.random = new Random();
/*     */     
/*  58 */     this.radiusMeters = radius * 4.0F - 4.0F;
/*  59 */     this.particleRadius = this.radiusMeters;
/*  60 */     this.particleSpeed = -4.7F;
/*     */     
/*  62 */     this.entityId = entityId;
/*     */     
/*  64 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 40, true, false, false, true, false, 2, 2, true, false);
/*     */     
/*  66 */     if (this.entityId == 1) {
/*     */       
/*  68 */       this.r = 0.64640296F;
/*  69 */       this.g = 0.79785436F;
/*  70 */       this.b = 0.29044646F;
/*     */       
/*  72 */       this.particleR = this.r;
/*  73 */       this.particleG = this.g;
/*  74 */       this.particleB = this.b;
/*  75 */       this.textureName = "img.sprite.poisongas";
/*  76 */       this.blendOption = 1;
/*  77 */       this.holy = true;
/*     */     }
/*  79 */     else if (this.entityId == 2) {
/*     */       
/*  81 */       this.r = 1.0F;
/*  82 */       this.g = 0.6F;
/*  83 */       this.b = 0.0F;
/*     */       
/*  85 */       this.particleR = this.r;
/*  86 */       this.particleG = this.g;
/*  87 */       this.particleB = this.b;
/*     */       
/*  89 */       this.textureName = "img.sprite.poisongas";
/*  90 */       this.blendOption = 1;
/*  91 */       this.holy = true;
/*     */     }
/*  93 */     else if (this.entityId == 3) {
/*     */       
/*  95 */       this.r = 0.0F;
/*  96 */       this.g = 0.6F;
/*  97 */       this.b = 1.0F;
/*     */       
/*  99 */       this.particleR = this.r;
/* 100 */       this.particleG = this.g;
/* 101 */       this.particleB = this.b;
/*     */       
/* 103 */       this.textureName = "img.sprite.poisongas";
/* 104 */       this.blendOption = 1;
/* 105 */       this.holy = true;
/*     */     }
/* 107 */     else if (this.entityId == 4) {
/*     */       
/* 109 */       this.r = 0.6F;
/* 110 */       this.g = 0.6F;
/* 111 */       this.b = 0.6F;
/*     */       
/* 113 */       this.particleR = 0.0F;
/* 114 */       this.particleG = 0.0F;
/* 115 */       this.particleB = 0.0F;
/*     */       
/* 117 */       this.textureName = "img.sprite.smoke";
/* 118 */       this.blendOption = 0;
/* 119 */       this.holy = false;
/*     */     }
/*     */     else {
/*     */       
/* 123 */       Random randomColour = new Random(this.entityId);
/* 124 */       this.r = Math.max(randomColour.nextFloat(), 0.1F);
/* 125 */       this.g = Math.max(randomColour.nextFloat(), 0.1F);
/* 126 */       this.b = Math.max(randomColour.nextFloat(), 0.1F);
/*     */       
/* 128 */       this.particleR = this.r;
/* 129 */       this.particleG = this.g;
/* 130 */       this.particleB = this.b;
/*     */       
/* 132 */       this.textureName = "img.sprite.poisongas";
/* 133 */       this.blendOption = 1;
/* 134 */       this.holy = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 141 */     if (this.vbo != null) {
/* 142 */       this.vbo.delete();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/* 148 */     for (int i = 0; i < 11; i++)
/*     */     {
/* 150 */       renderBeam(queue, alpha, this.xPosition + (float)Math.sin((36 * i)) * this.radiusMeters, this.yPosition + (float)Math.cos((36 * i)) * this.radiusMeters);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 157 */     this.particleRadius += this.particleSpeed;
/*     */     
/* 159 */     if (this.particleRadius >= this.radiusMeters) {
/*     */       
/* 161 */       this.particleSpeed = -4.7F;
/*     */     }
/* 163 */     else if (this.particleRadius <= 0.0F) {
/*     */       
/* 165 */       this.particleSpeed = 4.7F;
/*     */     } 
/*     */     
/* 168 */     for (int i = 0; i < 11; i++)
/*     */     {
/* 170 */       addParticles(this.xPosition + (float)Math.sin((36 * i)) * this.particleRadius, this.yPosition + (float)Math.cos((36 * i)) * this.particleRadius);
/*     */     }
/*     */     
/* 173 */     this.time++;
/* 174 */     this.brightness.setValue((float)(Math.sin((this.time / 54.4242F)) + Math.sin((this.time / 29.432F)) * 0.5D) + 2.5F);
/*     */     
/* 176 */     this.timer += 0.041666668F;
/*     */     
/* 178 */     if (this.timer >= 67.5F)
/*     */     {
/* 180 */       return false;
/*     */     }
/*     */     
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addParticles(float x, float y) {
/* 188 */     float h = getWorld().getNearTerrainBuffer().getInterpolatedHeight(x, y);
/*     */     
/* 190 */     for (int i = 0; i < 4; i++) {
/*     */       
/* 192 */       float radius = 0.5F;
/* 193 */       float sizeScale = 2.0F;
/*     */ 
/*     */ 
/*     */       
/* 197 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), x + (float)(Math.random() - 0.5D) * 0.5F, y + (float)(Math.random() - 0.5D) * 0.5F, h - 0.1F, 1, this.random, this.blendOption);
/* 198 */       keyframeAlphaParticle.setTexture(this.textureName);
/* 199 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*     */       
/* 201 */       int life = this.random.nextInt(30) + 20;
/* 202 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 203 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 204 */       float rot = 0.0F;
/*     */       
/* 206 */       if (this.random.nextFloat() > 0.5D) {
/*     */         
/* 208 */         rot = (this.random.nextInt(45) + 22);
/*     */       }
/*     */       else {
/*     */         
/* 212 */         rot = -(this.random.nextInt(45) + 22);
/*     */       } 
/*     */       
/* 215 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, this.particleR, this.particleG, this.particleB, 1.0F, 1.2F, xParticlePosition, yParticlePosition, 0.04F, 0.0F));
/* 216 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, this.particleR, this.particleG, this.particleB, 0.3F, 1.2F, 0.0F, 0.0F, 0.04F, rot / 2.0F));
/* 217 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, this.particleR, this.particleG, this.particleB, 0.0F, 0.6F, -xParticlePosition * 2.0F, -yParticlePosition * 2.0F, 0.04F, rot));
/*     */       
/* 219 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderBeam(Queue queue, float alpha, float endX, float endY) {
/* 225 */     GlobalWarningEffect.renderBeamEffect(queue, alpha, this.vbo, endX - this.world.getRenderOriginX(), endY - this.world.getRenderOriginY(), this.brightness.getValue(alpha), this.time, this.r, this.g, this.b, this.world
/* 226 */         .getPlayerPosX() - this.world.getRenderOriginX(), this.world.getPlayerPosY() - this.world.getRenderOriginY(), this.hPosition, this.height, this.holy);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\IndentationEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */