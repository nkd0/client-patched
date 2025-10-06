/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class ParticleProjectileEffect
/*     */   extends Effect
/*     */ {
/*     */   private float xPosition;
/*     */   private float yPosition;
/*     */   private float hPosition;
/*     */   private final float endPosX;
/*     */   private final float endPosY;
/*     */   private final float endPosH;
/*     */   private final Vector3f velocity;
/*     */   private final float hitOffset;
/*     */   private final CellRenderable target;
/*     */   private float speed;
/*     */   private float targetPositionXOffset;
/*     */   private float targetPositionYOffset;
/*     */   private float targetPositionHOffset;
/*     */   private final List<CustomParticleEffect> particleEffectList;
/*     */   private final Vector3f currentTarget;
/*     */   private final Vector3f force;
/*     */   private final Vector3f desired;
/*     */   private final Vector3f targetToProjectilePositionLenght;
/*     */   private final Vector3f oldTargetPosition;
/*     */   
/*     */   public ParticleProjectileEffect(World world, float startX, float startH, float startY, float endPosX, float endPosY, float endPosH, CellRenderable source, CellRenderable target, int layer, float totalTimeInAir, String... customParticleEffectNames) {
/*  59 */     super(world);
/*  60 */     this.xPosition = startX;
/*  61 */     this.yPosition = startY;
/*  62 */     this.hPosition = getHeightOffset(source, startH);
/*  63 */     this.endPosX = endPosX;
/*  64 */     this.endPosY = endPosY;
/*  65 */     this.endPosH = endPosH;
/*  66 */     this.target = target;
/*  67 */     this.speed = 1.0F;
/*  68 */     this.targetPositionXOffset = 0.0F;
/*  69 */     this.targetPositionYOffset = 0.0F;
/*  70 */     this.targetPositionHOffset = 1.3F;
/*     */     
/*  72 */     setLayer(layer);
/*     */     
/*  74 */     this.velocity = new Vector3f();
/*  75 */     this.force = new Vector3f(0.0F, 0.0F, 0.0F);
/*  76 */     this.desired = new Vector3f(0.0F, 0.0F, 0.0F);
/*  77 */     this.currentTarget = new Vector3f(0.0F, 0.0F, 0.0F);
/*  78 */     this.targetToProjectilePositionLenght = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */     
/*  80 */     float length = 0.0F;
/*  81 */     if (target != null && target.getModelWrapper() != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       Vector3f vector = new Vector3f(target.getXPos() - startX, target.getYPos() - startY, target.getHPos() - startH + this.targetPositionHOffset);
/*  87 */       length = vector.length();
/*     */       
/*  89 */       this
/*  90 */         .oldTargetPosition = new Vector3f(target.getXPos() + this.targetPositionXOffset, target.getYPos() + this.targetPositionYOffset, target.getHPos() + this.targetPositionHOffset);
/*     */     }
/*     */     else {
/*     */       
/*  94 */       Vector3f vector = new Vector3f(this.endPosX - startX, this.endPosY - startY, this.endPosH - startH + this.targetPositionHOffset);
/*     */ 
/*     */ 
/*     */       
/*  98 */       length = vector.length();
/*     */       
/* 100 */       this.oldTargetPosition = new Vector3f(this.endPosX, this.endPosY, this.endPosH + this.targetPositionHOffset);
/*     */     } 
/*     */     
/* 103 */     float speedPerMillisecond = length / totalTimeInAir;
/* 104 */     float speedperSecond = speedPerMillisecond * 1000.0F;
/* 105 */     this.speed = speedperSecond / 24.0F;
/*     */ 
/*     */     
/* 108 */     this.hitOffset = this.speed + 0.01F;
/*     */ 
/*     */     
/* 111 */     this.particleEffectList = new ArrayList<>();
/* 112 */     for (int i = 0; i < customParticleEffectNames.length; i++) {
/*     */       
/* 114 */       CustomParticleEffect particleEffect = new CustomParticleEffect(world, customParticleEffectNames[i], "");
/* 115 */       CustomParticleEffectInfo effectInfo = CustomParticleEffectXml.getCustomParticleList().get(customParticleEffectNames[i]);
/*     */       
/* 117 */       if (effectInfo != null) {
/*     */         
/* 119 */         particleEffect.initialize(world, effectInfo, null, layer, 0.0F);
/* 120 */         world.getWorldRenderer().getEffectRenderer().addEffect(particleEffect);
/* 121 */         this.particleEffectList.add(particleEffect);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 129 */     if (this.target != null) {
/*     */       
/* 131 */       this.currentTarget.set(this.target
/* 132 */           .getXPos() + this.targetPositionXOffset, this.target
/* 133 */           .getYPos() + this.targetPositionYOffset, this.target
/* 134 */           .getHPos() + this.targetPositionHOffset);
/*     */       
/* 136 */       this.oldTargetPosition.x = this.currentTarget.x;
/* 137 */       this.oldTargetPosition.y = this.currentTarget.y;
/* 138 */       this.oldTargetPosition.z = this.currentTarget.z;
/*     */     }
/*     */     else {
/*     */       
/* 142 */       this.currentTarget.set(this.endPosX, this.endPosY, this.endPosH + this.targetPositionHOffset);
/* 143 */       this.oldTargetPosition.x = this.currentTarget.x;
/* 144 */       this.oldTargetPosition.y = this.currentTarget.y;
/* 145 */       this.oldTargetPosition.z = this.currentTarget.z;
/*     */     } 
/*     */     
/* 148 */     Vector3f metersLeft = new Vector3f(0.0F, 0.0F, 0.0F);
/* 149 */     this.currentTarget.x -= this.xPosition;
/* 150 */     this.currentTarget.y -= this.yPosition;
/* 151 */     this.currentTarget.z -= this.hPosition;
/* 152 */     float metersLeftLength = metersLeft.length();
/*     */     
/* 154 */     if (metersLeftLength >= this.hitOffset) {
/*     */       
/* 156 */       calculatePosition();
/*     */       
/* 158 */       for (int i = 0; i < this.particleEffectList.size(); i++)
/*     */       {
/* 160 */         ((CustomParticleEffect)this.particleEffectList.get(i)).setPosition(this.xPosition, this.hPosition, this.yPosition);
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 165 */       for (int i = 0; i < this.particleEffectList.size(); i++)
/*     */       {
/* 167 */         ((CustomParticleEffect)this.particleEffectList.get(i)).removeEffectInNextGameTick();
/*     */       }
/*     */       
/* 170 */       return false;
/*     */     } 
/*     */     
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculatePosition() {
/* 178 */     this.currentTarget.x -= this.xPosition;
/* 179 */     this.currentTarget.y -= this.yPosition;
/* 180 */     this.currentTarget.z -= this.hPosition;
/*     */     
/* 182 */     float targetPositionLenght = this.targetToProjectilePositionLenght.length();
/*     */     
/* 184 */     this.desired.x = this.targetToProjectilePositionLenght.x / targetPositionLenght * this.speed;
/* 185 */     this.desired.y = this.targetToProjectilePositionLenght.y / targetPositionLenght * this.speed;
/* 186 */     this.desired.z = this.targetToProjectilePositionLenght.z / targetPositionLenght * this.speed;
/*     */     
/* 188 */     this.desired.x -= this.velocity.x;
/* 189 */     this.desired.y -= this.velocity.y;
/* 190 */     this.desired.z -= this.velocity.z;
/*     */     
/* 192 */     this.velocity.x += this.force.x;
/* 193 */     this.velocity.y += this.force.y;
/* 194 */     this.velocity.z += this.force.z;
/*     */     
/* 196 */     this.xPosition += this.velocity.x;
/* 197 */     this.yPosition += this.velocity.y;
/* 198 */     this.hPosition += this.velocity.z;
/*     */   }
/*     */ 
/*     */   
/*     */   private float getHeightOffset(CellRenderable source, float startHPos) {
/* 203 */     float result = startHPos;
/* 204 */     if (source != null)
/*     */     {
/* 206 */       if (source.getModelWrapper() != null)
/*     */       {
/* 208 */         if (source.getModelWrapper().isLoaded())
/*     */         {
/* 210 */           if (source.getModelWrapper().getModelData().hasNull("shoot")) {
/*     */             
/* 212 */             Vector pos = source.getModelWrapper().getModelData().getNullOffset("shoot", new Vector());
/* 213 */             result = source.getHPos() + pos.vector[1];
/*     */           } 
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 219 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ParticleProjectileEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */