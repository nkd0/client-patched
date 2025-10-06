/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TorchFlame
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private final CellRenderable model;
/*     */   private float xOffset;
/*     */   private float yOffset;
/*     */   private float hOffset;
/*     */   private float sizeScale;
/*     */   private int modifier;
/*     */   private final Random random;
/*     */   private final RenderVector rotatedOffset;
/*     */   private final float lightSize;
/*     */   private final LightCorona lightCorona;
/*     */   private final boolean haveFlame;
/*     */   private final String nullName;
/*     */   private boolean alive;
/*  36 */   private Color lightColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  37 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*  39 */   private final float[][] textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TorchFlame(World world, CellRenderable model, float xOffset, float yOffset, float hOffset, float r, float g, float b, boolean haveFlame, String nullName) {
/*  49 */     super(world);
/*  50 */     this.model = model;
/*  51 */     this.xOffset = xOffset;
/*  52 */     this.yOffset = yOffset;
/*  53 */     this.hOffset = hOffset;
/*  54 */     this.lightColor.r = r;
/*  55 */     this.lightColor.g = g;
/*  56 */     this.lightColor.b = b;
/*  57 */     this.haveFlame = haveFlame;
/*  58 */     this.nullName = nullName;
/*  59 */     this.random = new Random();
/*  60 */     this.lightSize = 25.0F;
/*  61 */     this.modifier = 0;
/*  62 */     this.alive = true;
/*     */ 
/*     */     
/*  65 */     this.rotatedOffset = new RenderVector(xOffset, yOffset, hOffset);
/*  66 */     this.rotatedOffset.rotateZ(Math.toRadians(model.getRot()));
/*     */     
/*  68 */     boolean isModelLoaded = false;
/*  69 */     if (model.getModelWrapper() != null)
/*     */     {
/*  71 */       if (model.getModelWrapper().isLoaded())
/*     */       {
/*  73 */         isModelLoaded = true;
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  79 */     if (model.getHoverName().toLowerCase().contains("hanging lamp") || model
/*  80 */       .getHoverName().toLowerCase().contains("candle") || model
/*  81 */       .getHoverName().toLowerCase().contains("candelabr") || model
/*  82 */       .getHoverName().toLowerCase().contains("birthday") || model
/*  83 */       .getHoverName().toLowerCase().contains("brass oil lamp")) {
/*     */       
/*  85 */       this.sizeScale = 0.15F;
/*     */     }
/*  87 */     else if (model.getHoverName().toLowerCase().contains("torch lamp")) {
/*     */       
/*  89 */       this.sizeScale = 0.45F;
/*     */     
/*     */     }
/*  92 */     else if (isModelLoaded && model.getModelWrapper().getModelData().hasNull(nullName)) {
/*     */       
/*  94 */       this.sizeScale = (model.getModelWrapper().getModelData().getNullScale(nullName)).vector[0];
/*     */     }
/*     */     else {
/*     */       
/*  98 */       this.sizeScale = 0.45F;
/*     */     } 
/*     */     
/* 101 */     this.lightCorona = new LightCorona(world, this.lightPosition.x, this.lightPosition.y, this.lightPosition.z, 2.2F * this.sizeScale, 4.0F * this.sizeScale, this.lightColor.r, this.lightColor.g, this.lightColor.b);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 107 */     this.lightCorona.delete();
/* 108 */     this.alive = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 114 */     if (this.model.getModelWrapper() != null)
/*     */     {
/* 116 */       if (this.model.getModelWrapper().isLoaded())
/*     */       {
/* 118 */         if (this.model.getModelWrapper().getModelData().hasNull(this.nullName)) {
/*     */           
/* 120 */           Vector pos = this.model.getModelWrapper().getModelData().getNullOffset(this.nullName, new Vector());
/*     */           
/* 122 */           this.xOffset = pos.vector[0];
/* 123 */           this.hOffset = pos.vector[1];
/* 124 */           this.yOffset = pos.vector[2];
/* 125 */           rotateOffset();
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 130 */     this.lightPosition.x = this.model.getXPos() + this.rotatedOffset.getX();
/* 131 */     this.lightPosition.y = this.model.getYPos() + this.rotatedOffset.getY();
/* 132 */     this.lightPosition.z = this.model.getHPos() + this.rotatedOffset.getZ();
/*     */     
/* 134 */     this.lightCorona.setPosition(this.lightPosition.x, this.lightPosition.y, this.lightPosition.z);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     if (Options.enableContributionCulling.value())
/*     */     {
/* 143 */       if (this.model.getModelWrapper() != null)
/*     */       {
/* 145 */         if (this.model.getModelWrapper().isLoaded()) {
/*     */           
/* 147 */           float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 148 */           if (this.model.getApproximateDiameter() / this.model.getLengthFromPlayer() < cutoff)
/*     */           {
/* 150 */             return true;
/*     */           }
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 156 */     if (this.haveFlame)
/*     */     {
/* 158 */       for (int i = 0; i < 2; i++)
/*     */       {
/* 160 */         addParticle();
/*     */       }
/*     */     }
/*     */     
/* 164 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/* 174 */     if (Options.enableContributionCulling.value()) {
/*     */       
/* 176 */       float cutoff = 0.01F + (Options.contributionCullingStatic.high - Options.contributionCullingStatic.value()) / 10000.0F;
/* 177 */       if (this.model.getApproximateDiameter() / this.model.getLengthFromPlayer() < cutoff) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 183 */     this.lightCorona.render(queue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addParticle() {
/* 189 */     KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.lightPosition.x, this.lightPosition.y, this.lightPosition.z, 1, this.random, 1);
/*     */     
/* 191 */     keyframeAlphaParticle.setTexture("img.sprite.fireflame");
/* 192 */     keyframeAlphaParticle.setTexCoord(this.textureCoords[this.random.nextInt(4)]);
/* 193 */     keyframeAlphaParticle.setXFlip(true);
/*     */     
/* 195 */     int life = (int)((this.random.nextInt(50) + 20) * this.sizeScale);
/*     */     
/* 197 */     float rot = 0.0F;
/* 198 */     if (this.random.nextFloat() > 0.5D) {
/*     */       
/* 200 */       rot = (this.random.nextInt(45) + 22);
/*     */     }
/*     */     else {
/*     */       
/* 204 */       rot = -(this.random.nextInt(45) + 22);
/*     */     } 
/*     */     
/* 207 */     keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 0.5F * this.sizeScale, 0.0F, 0.0F, 0.01F, 0.0F));
/* 208 */     keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, 1.0F, 0.3F, 0.0F, 0.3F, 0.6F * this.sizeScale, 0.0F, 0.0F, 0.01F, rot / 2.0F));
/*     */     
/* 210 */     keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 0.0F, 0.0F * this.sizeScale, 0.0F, 0.0F, 0.01F, rot));
/*     */     
/* 212 */     getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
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
/*     */ 
/*     */   
/*     */   private void rotateOffset() {
/* 244 */     this.rotatedOffset.setX(this.xOffset);
/* 245 */     this.rotatedOffset.setY(this.yOffset);
/* 246 */     this.rotatedOffset.setZ(this.hOffset);
/* 247 */     this.rotatedOffset.rotateZ(Math.toRadians(this.model.getRot()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 253 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 259 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 266 */     return this.lightSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 272 */     return this.alive;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 278 */     return this.modifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setModifier(int modifier) {
/* 283 */     this.modifier = modifier;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\TorchFlame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */