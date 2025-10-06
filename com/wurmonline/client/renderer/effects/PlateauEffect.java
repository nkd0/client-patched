/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import java.util.Random;
/*     */ import javax.vecmath.Vector2f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlateauEffect
/*     */   extends Effect
/*     */ {
/*     */   private final float xPosition;
/*     */   private final float yPosition;
/*     */   private final float hPosition;
/*     */   private final float radius;
/*     */   private final Random random;
/*     */   private float levelTimer;
/*     */   private float durationTimer;
/*     */   private float rotation;
/*     */   private float levels;
/*     */   
/*     */   public PlateauEffect(World world, float x, float y, float h, float radius) {
/*  27 */     super(world);
/*  28 */     this.xPosition = x;
/*  29 */     this.yPosition = y;
/*  30 */     this.hPosition = h;
/*  31 */     this.radius = radius;
/*     */     
/*  33 */     this.random = new Random();
/*  34 */     this.levelTimer = 0.0F;
/*  35 */     this.durationTimer = 0.0F;
/*  36 */     this.rotation = 0.0F;
/*  37 */     this.levels = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  43 */     this.rotation += 0.1F;
/*  44 */     if (this.rotation >= 360.0F)
/*     */     {
/*  46 */       this.rotation = 0.0F;
/*     */     }
/*     */     
/*  49 */     if (this.levels != 10.0F) {
/*     */       
/*  51 */       this.levelTimer += 0.041666668F;
/*  52 */       if (this.levelTimer >= 1.0F) {
/*     */         
/*  54 */         this.levels++;
/*  55 */         this.levelTimer = 0.0F;
/*     */       } 
/*     */     } 
/*     */     
/*  59 */     for (int j = 0; j < 8; j++) {
/*     */       
/*  61 */       for (int i = 1; i < this.levels; i++) {
/*     */         
/*  63 */         float degree = 45.0F;
/*  64 */         float particleRadius = this.radius + (5 * i);
/*  65 */         float particleX = (float)Math.cos(Math.toRadians((45.0F * j)) + this.rotation) * particleRadius;
/*  66 */         float particleY = (float)Math.sin(Math.toRadians((45.0F * j)) + this.rotation) * particleRadius;
/*  67 */         float particleH = (10 * (i - 1));
/*     */         
/*  69 */         float directionX = (float)Math.cos(Math.toRadians((45.0F * (j + 1))) + this.rotation) * particleRadius;
/*  70 */         float directionY = (float)Math.sin(Math.toRadians((45.0F * (j + 1))) + this.rotation) * particleRadius;
/*     */         
/*  72 */         addParticles(particleX, particleY, particleH, directionX, directionY);
/*     */       } 
/*     */     } 
/*     */     
/*  76 */     this.durationTimer += 0.041666668F;
/*  77 */     if (this.durationTimer >= 67.5F)
/*     */     {
/*  79 */       return false;
/*     */     }
/*     */     
/*  82 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addParticles(float x, float y, float h, float directionX, float directionY) {
/*  88 */     Vector2f direction = new Vector2f(directionX, directionY);
/*  89 */     direction.normalize();
/*     */     
/*  91 */     KeyframeAlphaParticle particle = new KeyframeAlphaParticle(getWorld(), this.xPosition + x, this.yPosition + y, this.hPosition + h, 1, this.random, 0);
/*     */     
/*  93 */     particle.setTexture("img.sprite.stone" + this.random.nextInt(3));
/*  94 */     float size = 12.0F;
/*     */     
/*  96 */     float randomColour = Math.max(0.5F, this.random.nextFloat());
/*  97 */     float r = randomColour;
/*  98 */     float g = randomColour;
/*  99 */     float b = randomColour;
/*     */     
/* 101 */     int life = this.random.nextInt(5) + 40;
/* 102 */     float rot = 0.0F;
/* 103 */     if (this.random.nextFloat() > 0.5D) {
/*     */       
/* 105 */       rot = this.random.nextInt(90);
/*     */     }
/*     */     else {
/*     */       
/* 109 */       rot = -this.random.nextInt(90);
/*     */     } 
/*     */     
/* 112 */     particle.addKeyFrame(new ParticleKeyFrame(0, r, g, b, 1.0F, 3.6000001F, direction.x, direction.y, 0.48F, 0.0F));
/* 113 */     particle.addKeyFrame(new ParticleKeyFrame(life / 2, r, g, b, 1.0F, 3.6000001F, 0.0F, 0.0F, 0.48F, rot / 2.0F * 12.0F));
/* 114 */     particle.addKeyFrame(new ParticleKeyFrame(life, r, g, b, 1.0F, 7.2000003F, 0.0F, 0.0F, 0.48F, rot * 12.0F));
/* 115 */     getWorld().getWorldRenderer().addParticle((Particle)particle);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\PlateauEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */