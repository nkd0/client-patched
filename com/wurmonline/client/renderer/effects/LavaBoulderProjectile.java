/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import java.util.Random;
/*     */ import javax.vecmath.Vector2f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LavaBoulderProjectile
/*     */   extends Effect
/*     */ {
/*     */   private final ProjectileCellRenderable model;
/*     */   private float xPosition;
/*     */   private float yPosition;
/*     */   private float hPosition;
/*     */   private float oldXPosition;
/*     */   private float oldYPosition;
/*     */   private float oldHPosition;
/*     */   private final Vector3f velocity;
/*     */   private final Vector3f targetPosition;
/*     */   private final float speed;
/*     */   private float hVelocity;
/*     */   private static final float gravity = 0.04F;
/*     */   private final Random random;
/*  33 */   private float endTimer = 0.0F;
/*     */   
/*     */   private FireEffect fireEffect;
/*  36 */   private final float[][] textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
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
/*     */   public LavaBoulderProjectile(World world, SecureStrings modelName, float startX, float startY, float startH, float endX, float endY, float endH, float totalTimeInAir, float rot, int layer) {
/*  48 */     super(world);
/*  49 */     this.targetPosition = new Vector3f(endX * 4.0F + 2.0F, endY * 4.0F + 2.0F, endH);
/*  50 */     this.velocity = new Vector3f();
/*  51 */     Vector3f vector = new Vector3f();
/*  52 */     vector.x = endX * 4.0F + 2.0F - startX;
/*  53 */     vector.y = endY * 4.0F + 2.0F - startY;
/*  54 */     vector.z = endH - startH;
/*     */     
/*  56 */     float length = vector.length();
/*  57 */     float speedPerSecond = length / totalTimeInAir;
/*  58 */     this.speed = speedPerSecond / 24.0F;
/*     */     
/*  60 */     this.hVelocity = totalTimeInAir * 24.0F * 0.02F;
/*  61 */     vector.normalize();
/*  62 */     this.hVelocity += vector.z * this.speed;
/*     */     
/*  64 */     this.xPosition = startX;
/*  65 */     this.yPosition = startY;
/*  66 */     this.hPosition = startH;
/*     */     
/*  68 */     String newModelName = modelName.toString();
/*  69 */     newModelName = newModelName + ".Air";
/*     */     
/*  71 */     this.model = new ProjectileCellRenderable("Boulder", new SecureStrings(newModelName), startX, startH, startY, rot, layer);
/*     */     
/*  73 */     this.model.initialize();
/*  74 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*     */     
/*  76 */     this.random = new Random();
/*  77 */     this.oldXPosition = this.xPosition;
/*  78 */     this.oldYPosition = this.yPosition;
/*  79 */     this.oldHPosition = this.hPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  85 */     Vector2f metersLeft = new Vector2f(0.0F, 0.0F);
/*  86 */     metersLeft.x = this.targetPosition.x - this.xPosition;
/*  87 */     metersLeft.y = this.targetPosition.y - this.yPosition;
/*  88 */     float metersLeftLength = metersLeft.length();
/*     */     
/*  90 */     if (this.hVelocity < 0.0F)
/*     */     {
/*  92 */       if (this.hPosition < this.targetPosition.z) {
/*     */         
/*  94 */         getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/*  95 */         this.hPosition = this.targetPosition.z;
/*  96 */         addFireHitting();
/*  97 */         return false;
/*     */       } 
/*     */     }
/*     */     
/* 101 */     if (metersLeftLength > 1.0F) {
/*     */       
/* 103 */       calculatePosition(this.targetPosition);
/* 104 */       this.model.setPosition(this.xPosition, this.yPosition, this.hPosition);
/*     */     }
/*     */     else {
/*     */       
/* 108 */       if (this.endTimer == 0.0F) {
/*     */         
/* 110 */         getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 111 */         this.hPosition = this.targetPosition.z;
/* 112 */         addFireHitting();
/*     */         
/* 114 */         int xTile = (int)this.xPosition / 4;
/* 115 */         int yTile = (int)this.yPosition / 4;
/* 116 */         float x = (xTile * 4 + 2);
/* 117 */         float y = (yTile * 4 + 2);
/* 118 */         float h = getWorld().getNearTerrainBuffer().getInterpolatedHeight(x, y);
/*     */         
/* 120 */         if (h >= 0.0F)
/*     */         {
/* 122 */           this.fireEffect = new FireEffect(getWorld(), x, y, h + 0.1F);
/* 123 */           this.fireEffect.setRadius(1.0F);
/* 124 */           this.fireEffect.setLightsHOffset(1.0F);
/* 125 */           getWorld().getWorldRenderer().getEffectRenderer().addEffect(this.fireEffect);
/* 126 */           getWorld().getLightManager(getLayer()).addLight(this.fireEffect);
/*     */         }
/*     */         else
/*     */         {
/* 130 */           if (this.fireEffect != null)
/* 131 */             getWorld().getLightManager(getLayer()).removeLight(this.fireEffect); 
/* 132 */           this.fireEffect = null;
/*     */         }
/*     */       
/* 135 */       } else if (this.endTimer > 60.0F) {
/*     */         
/* 137 */         if (this.fireEffect != null) {
/*     */           
/* 139 */           getWorld().getWorldRenderer().getEffectRenderer().removeEffect(this.fireEffect);
/* 140 */           getWorld().getLightManager(getLayer()).removeLight(this.fireEffect);
/*     */         } 
/*     */         
/* 143 */         return false;
/*     */       } 
/* 145 */       this.endTimer += 0.041666668F;
/*     */       
/* 147 */       return true;
/*     */     } 
/*     */     
/* 150 */     addSmoke();
/* 151 */     addFire();
/*     */     
/* 153 */     this.oldXPosition = this.xPosition;
/* 154 */     this.oldYPosition = this.yPosition;
/* 155 */     this.oldHPosition = this.hPosition;
/*     */     
/* 157 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addSmoke() {
/* 163 */     SmokeParticle smokeParticle = new SmokeParticle(getWorld(), this.oldXPosition + (float)(Math.random() - 0.5D) * 0.5F, this.oldYPosition + (float)(Math.random() - 0.5D) * 0.5F, this.oldHPosition + (float)(Math.random() - 0.5D) * 0.1F + 0.5F, 30, this.random, 0);
/*     */ 
/*     */     
/* 166 */     smokeParticle.setTexture("img.sprite.smoke");
/* 167 */     getWorld().getWorldRenderer().addParticle((Particle)smokeParticle);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addFire() {
/* 172 */     int size = 10;
/* 173 */     float newXPositionOffset = (this.xPosition - this.oldXPosition) / 10.0F;
/* 174 */     float newYPositionOffset = (this.yPosition - this.oldYPosition) / 10.0F;
/* 175 */     float newHPositionOffset = (this.hPosition - this.oldHPosition) / 10.0F;
/*     */     
/* 177 */     for (int i = 0; i < 10; i++) {
/*     */       
/* 179 */       float newXPosition = this.oldXPosition + newXPositionOffset * (i + 1);
/* 180 */       float newYPosition = this.oldYPosition + newYPositionOffset * (i + 1);
/* 181 */       float newHPosition = this.oldHPosition + newHPositionOffset * (i + 1);
/* 182 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), newXPosition, newYPosition, newHPosition, 10, new Random(), 1);
/*     */       
/* 184 */       keyframeAlphaParticle.setTexture("img.sprite.smoke");
/*     */       
/* 186 */       int life = this.random.nextInt(10) + 5;
/* 187 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.05F));
/* 188 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.05F));
/*     */       
/* 190 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculatePosition(Vector3f currentTarget) {
/* 196 */     Vector3f force = new Vector3f(0.0F, 0.0F, 0.0F);
/* 197 */     Vector3f desired = new Vector3f(0.0F, 0.0F, 0.0F);
/* 198 */     Vector2f targetToProjectilePositionLenght = new Vector2f(0.0F, 0.0F);
/*     */     
/* 200 */     targetToProjectilePositionLenght.x = currentTarget.x - this.xPosition;
/* 201 */     targetToProjectilePositionLenght.y = currentTarget.y - this.yPosition;
/*     */     
/* 203 */     float targetPositionLenght = targetToProjectilePositionLenght.length();
/*     */     
/* 205 */     desired.x = targetToProjectilePositionLenght.x / targetPositionLenght * this.speed;
/* 206 */     desired.y = targetToProjectilePositionLenght.y / targetPositionLenght * this.speed;
/*     */     
/* 208 */     desired.x -= this.velocity.x;
/* 209 */     desired.y -= this.velocity.y;
/*     */     
/* 211 */     this.velocity.x += force.x;
/* 212 */     this.velocity.y += force.y;
/* 213 */     this.hVelocity -= 0.04F;
/*     */     
/* 215 */     this.xPosition += this.velocity.x;
/* 216 */     this.yPosition += this.velocity.y;
/* 217 */     this.hPosition += this.hVelocity;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addFireHitting() {
/* 222 */     float radius = 0.5F;
/* 223 */     for (int i = 0; i < 20; i++) {
/*     */ 
/*     */ 
/*     */       
/* 227 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.xPosition + (float)(Math.random() - 0.5D) * 0.5F, this.yPosition + (float)(Math.random() - 0.5D) * 0.5F, getWorld().getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition), 1, this.random, 1);
/*     */ 
/*     */       
/* 230 */       keyframeAlphaParticle.setTexture("img.sprite.fireflame");
/* 231 */       keyframeAlphaParticle.setTexCoord(this.textureCoords[this.random.nextInt(3)]);
/* 232 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*     */       
/* 234 */       int life = this.random.nextInt(10) + 5;
/* 235 */       float firespeed = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 236 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 237 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/*     */       
/* 239 */       float rot1 = 0.0F;
/* 240 */       float rot2 = 0.0F;
/*     */       
/* 242 */       if (this.random.nextFloat() > 0.5D) {
/*     */         
/* 244 */         rot1 = 22.5F;
/* 245 */         rot2 = 45.0F;
/*     */       }
/*     */       else {
/*     */         
/* 249 */         rot1 = -22.5F;
/* 250 */         rot2 = -45.0F;
/*     */       } 
/*     */       
/* 253 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 0.6F, xParticlePosition, yParticlePosition, firespeed, 0.0F));
/*     */       
/* 255 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, 1.0F, 0.3F, 0.0F, 0.3F, 0.6F, 0.0F, 0.0F, firespeed, rot1));
/*     */       
/* 257 */       keyframeAlphaParticle
/* 258 */         .addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 0.0F, 0.6F, 0.0F, 0.0F, firespeed, rot2));
/*     */       
/* 260 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\LavaBoulderProjectile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */