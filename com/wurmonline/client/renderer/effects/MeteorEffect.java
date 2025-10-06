/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.KeyframeAlphaParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.renderer.particles.ParticleKeyFrame;
/*     */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import java.util.Random;
/*     */ import javax.vecmath.Vector3f;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MeteorEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private final ProjectileCellRenderable model;
/*     */   private float oldXPosition;
/*     */   private float oldYPosition;
/*     */   private float oldHPosition;
/*     */   private final Vector3f targetPosition;
/*     */   private final Random random;
/*  29 */   private float endTimer = 0.0F;
/*     */   private FireEffect fireEffect;
/*     */   private static final float speedMeterSPerSecond = 41.1F;
/*  32 */   private float lightSize = 0.0F;
/*     */   
/*  34 */   private Color lightColor = new Color(1.0F, 0.6F, 0.0F, 1.0F);
/*  35 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*  37 */   private final float[][] textureCoords = new float[][] { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MeteorEffect(World world, float startX, float startY, float startH, float endX, float endY, float endH, int layer, int meteorsLeft, int entityId) {
/*  48 */     super(world);
/*  49 */     this.targetPosition = new Vector3f(endX, endY, world.getNearTerrainBuffer().getInterpolatedHeight(endX, endY));
/*  50 */     this.random = new Random();
/*     */     
/*  52 */     this.lightPosition.x = startX;
/*  53 */     this.lightPosition.y = startY;
/*  54 */     this.lightPosition.z = this.targetPosition.z + 2753.7F;
/*     */     
/*  56 */     this.oldXPosition = this.lightPosition.x;
/*  57 */     this.oldYPosition = this.lightPosition.y;
/*  58 */     this.oldHPosition = this.lightPosition.z;
/*     */     
/*  60 */     this.model = new ProjectileCellRenderable("Meteor", new SecureStrings("model.resource.boulder.glimmersteel.Air"), startX, startH, startY, 0.0F, layer);
/*     */     
/*  62 */     this.model.initialize();
/*  63 */     this.model.setScale(5.0F, 5.0F, 5.0F);
/*  64 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*     */     
/*  66 */     GlobalWarningEffect globalWarningEffect = new GlobalWarningEffect(world, endX, endY, endH, entityId, false, true, true);
/*     */ 
/*     */ 
/*     */     
/*  70 */     if (meteorsLeft != 0) {
/*     */       
/*  72 */       globalWarningEffect.setShowNight(false);
/*  73 */       globalWarningEffect.setShowValrei(false);
/*     */     } 
/*     */     
/*  76 */     world.getWorldRenderer().getEffectRenderer().addEffect(globalWarningEffect);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  82 */     Vector3f metersLeft = new Vector3f(0.0F, 0.0F, 0.0F);
/*  83 */     this.targetPosition.x -= this.lightPosition.x;
/*  84 */     this.targetPosition.y -= this.lightPosition.y;
/*  85 */     this.targetPosition.z -= this.lightPosition.z;
/*  86 */     float metersLeftLength = metersLeft.length();
/*     */     
/*  88 */     if (metersLeftLength > 1.0F) {
/*     */       
/*  90 */       this.lightPosition.z -= 1.7125F;
/*  91 */       this.model.setPosition(this.lightPosition.x, this.lightPosition.y, this.lightPosition.z);
/*     */     }
/*     */     else {
/*     */       
/*  95 */       if (this.endTimer == 0.0F) {
/*     */         
/*  97 */         this.lightSize = 100.0F;
/*  98 */         getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/*  99 */         this.lightPosition.z = this.targetPosition.z;
/* 100 */         addFireHitting();
/*     */         
/* 102 */         int xTile = (int)this.lightPosition.x / 4;
/* 103 */         int yTile = (int)this.lightPosition.y / 4;
/* 104 */         float x = (xTile * 4 + 2);
/* 105 */         float y = (yTile * 4 + 2);
/* 106 */         float h = getWorld().getNearTerrainBuffer().getInterpolatedHeight(x, y);
/*     */         
/* 108 */         if (h >= 0.0F)
/*     */         {
/* 110 */           this.fireEffect = new FireEffect(getWorld(), x, y, h + 0.1F);
/* 111 */           this.fireEffect.setRadius(1.0F);
/* 112 */           this.fireEffect.setLightsHOffset(1.0F);
/* 113 */           getWorld().getWorldRenderer().getEffectRenderer().addEffect(this.fireEffect);
/* 114 */           getWorld().getLightManager(getLayer()).addLight(this.fireEffect);
/*     */         }
/*     */         else
/*     */         {
/* 118 */           if (this.fireEffect != null)
/* 119 */             getWorld().getLightManager(getLayer()).removeLight(this.fireEffect); 
/* 120 */           this.fireEffect = null;
/*     */         }
/*     */       
/* 123 */       } else if (this.endTimer > 0.3F) {
/*     */         
/* 125 */         this.lightSize = 0.0F;
/*     */       }
/* 127 */       else if (this.endTimer > 60.0F) {
/*     */         
/* 129 */         if (this.fireEffect != null) {
/*     */           
/* 131 */           getWorld().getWorldRenderer().getEffectRenderer().removeEffect(this.fireEffect);
/* 132 */           getWorld().getLightManager(getLayer()).removeLight(this.fireEffect);
/*     */         } 
/*     */         
/* 135 */         return false;
/*     */       } 
/* 137 */       this.endTimer += 0.041666668F;
/*     */       
/* 139 */       return true;
/*     */     } 
/*     */     
/* 142 */     addSmoke();
/* 143 */     addFire();
/*     */     
/* 145 */     this.oldXPosition = this.lightPosition.x;
/* 146 */     this.oldYPosition = this.lightPosition.y;
/* 147 */     this.oldHPosition = this.lightPosition.z;
/*     */     
/* 149 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addSmoke() {
/* 155 */     SmokeParticle smokeParticle = new SmokeParticle(getWorld(), this.oldXPosition + (float)(Math.random() - 0.5D) * 0.5F, this.oldYPosition + (float)(Math.random() - 0.5D) * 0.5F, this.oldHPosition + (float)(Math.random() - 0.5D) * 0.1F + 0.5F, 30, this.random, 0);
/*     */     
/* 157 */     smokeParticle.getSize().setValue(5.0F);
/*     */     
/* 159 */     smokeParticle.setTexture("img.sprite.smoke");
/* 160 */     getWorld().getWorldRenderer().addParticle((Particle)smokeParticle);
/*     */   }
/*     */ 
/*     */   
/*     */   private void addFire() {
/* 165 */     int size = 10;
/* 166 */     float newXPositionOffset = (this.lightPosition.x - this.oldXPosition) / 10.0F;
/* 167 */     float newYPositionOffset = (this.lightPosition.y - this.oldYPosition) / 10.0F;
/* 168 */     float newHPositionOffset = (this.lightPosition.z - this.oldHPosition) / 10.0F;
/*     */     
/* 170 */     for (int i = 0; i < 10; i++) {
/*     */       
/* 172 */       float newXPosition = this.oldXPosition + newXPositionOffset * (i + 1);
/* 173 */       float newYPosition = this.oldYPosition + newYPositionOffset * (i + 1);
/* 174 */       float newHPosition = this.oldHPosition + newHPositionOffset * (i + 1);
/*     */       
/* 176 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), newXPosition, newYPosition, newHPosition, 10, new Random(), 1);
/*     */       
/* 178 */       keyframeAlphaParticle.setTexture("img.sprite.smoke");
/*     */       
/* 180 */       int life = this.random.nextInt(10) + 5;
/* 181 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 5.0F, 0.0F, 0.0F, 0.05F));
/* 182 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 1.0F, 5.0F, 0.0F, 0.0F, 0.05F));
/*     */       
/* 184 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addFireHitting() {
/* 190 */     float radius = 0.5F;
/* 191 */     for (int i = 0; i < 20; i++) {
/*     */ 
/*     */ 
/*     */       
/* 195 */       KeyframeAlphaParticle keyframeAlphaParticle = new KeyframeAlphaParticle(getWorld(), this.lightPosition.x + (float)(Math.random() - 0.5D) * 0.5F, this.lightPosition.y + (float)(Math.random() - 0.5D) * 0.5F, getWorld().getNearTerrainBuffer().getInterpolatedHeight(this.lightPosition.x, this.lightPosition.y), 1, this.random, 1);
/*     */ 
/*     */       
/* 198 */       keyframeAlphaParticle.setTexture("img.sprite.fireflame");
/* 199 */       keyframeAlphaParticle.setTexCoord(this.textureCoords[this.random.nextInt(3)]);
/* 200 */       keyframeAlphaParticle.setXFlip(this.random.nextBoolean());
/*     */       
/* 202 */       int life = this.random.nextInt(10) + 5;
/* 203 */       float firespeed = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 204 */       float xParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/* 205 */       float yParticlePosition = (this.random.nextInt(5) * 2 - 4) / 100.0F;
/*     */       
/* 207 */       float rot1 = 0.0F;
/* 208 */       float rot2 = 0.0F;
/*     */       
/* 210 */       if (this.random.nextFloat() > 0.5D) {
/*     */         
/* 212 */         rot1 = 22.5F;
/* 213 */         rot2 = 45.0F;
/*     */       }
/*     */       else {
/*     */         
/* 217 */         rot1 = -22.5F;
/* 218 */         rot2 = -45.0F;
/*     */       } 
/*     */       
/* 221 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(0, 1.0F, 0.6F, 0.0F, 1.0F, 0.6F, xParticlePosition, yParticlePosition, firespeed, 0.0F));
/*     */       
/* 223 */       keyframeAlphaParticle.addKeyFrame(new ParticleKeyFrame(life / 2, 1.0F, 0.3F, 0.0F, 0.3F, 0.6F, 0.0F, 0.0F, firespeed, rot1));
/*     */       
/* 225 */       keyframeAlphaParticle
/* 226 */         .addKeyFrame(new ParticleKeyFrame(life, 1.0F, 0.3F, 0.0F, 0.0F, 0.6F, 0.0F, 0.0F, firespeed, rot2));
/*     */       
/* 228 */       getWorld().getWorldRenderer().addParticle((Particle)keyframeAlphaParticle);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 235 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 241 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 247 */     return this.lightSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 253 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 259 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\MeteorEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */