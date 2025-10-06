/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.particles.IcePillarParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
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
/*     */ 
/*     */ 
/*     */ public class RavineEffect
/*     */   extends Effect
/*     */ {
/*     */   private final float startX;
/*     */   private final float startY;
/*     */   private float currentX;
/*     */   private float currentY;
/*     */   private final int direction;
/*     */   private final float length;
/*     */   private float directionX;
/*     */   private float directionY;
/*     */   private float time;
/*     */   private float speed;
/*     */   private float currentLengthToEnd;
/*     */   private final Random random;
/*     */   public static final byte north = 0;
/*     */   public static final byte northeast = 1;
/*     */   public static final byte east = 2;
/*     */   public static final byte southeast = 3;
/*     */   public static final byte south = 4;
/*     */   public static final byte southwest = 5;
/*     */   public static final byte west = 6;
/*     */   public static final byte northwest = 7;
/*     */   private final GlobalWarningEffect globalWarningEffect;
/*     */   
/*     */   public RavineEffect(World world, float startX, float startY, int direction, float length, int entityId) {
/*  45 */     super(world);
/*  46 */     this.startX = startX;
/*  47 */     this.startY = startY;
/*  48 */     this.direction = direction;
/*  49 */     this.length = length * 4.0F;
/*  50 */     this.time = 0.0F;
/*  51 */     this.currentLengthToEnd = this.length;
/*  52 */     this.speed = 0.3F;
/*     */     
/*  54 */     this.random = new Random();
/*     */     
/*  56 */     this.currentX = this.startX;
/*  57 */     this.currentY = this.startY;
/*     */     
/*  59 */     this.directionX = 0.0F;
/*  60 */     this.directionY = 0.0F;
/*     */     
/*  62 */     checkDirection();
/*     */     
/*  64 */     this
/*  65 */       .globalWarningEffect = new GlobalWarningEffect(world, startX, startY, world.getNearTerrainBuffer().getInterpolatedHeight(startX, startY), entityId, true, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/*  71 */     this.globalWarningEffect.renderBeam(queue, alpha, this.currentX, this.currentY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  77 */     this.globalWarningEffect.gameTick();
/*  78 */     this.time += 0.041666668F;
/*     */     
/*  80 */     if (this.time >= 70.0F)
/*     */     {
/*  82 */       return false;
/*     */     }
/*     */     
/*  85 */     for (int i = 0; i < this.length; i++) {
/*     */       
/*  87 */       if (this.random.nextFloat() <= 0.3F) {
/*     */         
/*  89 */         float x = this.startX + this.directionX * (i * 4);
/*  90 */         float y = this.startY + this.directionY * (i * 4);
/*  91 */         float h = getWorld().getNearTerrainBuffer().getInterpolatedHeight(x, y);
/*  92 */         addParticle(x, y, h);
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     this.currentLengthToEnd += -this.speed;
/*     */     
/*  98 */     if (this.currentLengthToEnd <= 0.0F) {
/*     */       
/* 100 */       this.speed = -0.3F;
/*     */     }
/* 102 */     else if (this.currentLengthToEnd > this.length) {
/*     */       
/* 104 */       this.speed = 0.3F;
/*     */     } 
/*     */     
/* 107 */     this.currentX += this.speed * this.directionX;
/* 108 */     this.currentY += this.speed * this.directionY;
/*     */     
/* 110 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addParticle(float x, float y, float h) {
/* 115 */     IcePillarParticle particle = new IcePillarParticle(getWorld(), x, y, h, 1, this.random, 0, 1.0F);
/* 116 */     particle.setTexture("img.sprite.stone" + this.random.nextInt(3));
/* 117 */     particle.setTexCoord(null);
/* 118 */     particle.setRotation(this.random.nextInt(360));
/*     */     
/* 120 */     getWorld().getWorldRenderer().addParticle((Particle)particle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkDirection() {
/* 125 */     switch (this.direction) {
/*     */       
/*     */       case 0:
/* 128 */         this.directionY = -1.0F;
/*     */         break;
/*     */       case 1:
/* 131 */         this.directionY = -1.0F;
/* 132 */         this.directionX = 1.0F;
/*     */         break;
/*     */       case 2:
/* 135 */         this.directionX = 1.0F;
/*     */         break;
/*     */       case 3:
/* 138 */         this.directionY = 1.0F;
/* 139 */         this.directionX = 1.0F;
/*     */         break;
/*     */       case 4:
/* 142 */         this.directionY = 1.0F;
/*     */         break;
/*     */       case 5:
/* 145 */         this.directionY = 1.0F;
/* 146 */         this.directionX = -1.0F;
/*     */         break;
/*     */       case 6:
/* 149 */         this.directionX = -1.0F;
/*     */         break;
/*     */       case 7:
/* 152 */         this.directionX = -1.0F;
/* 153 */         this.directionY = -1.0F;
/*     */         break;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\RavineEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */