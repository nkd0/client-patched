/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.util.Random;
/*     */ 
/*     */ public class FirePillarParticle
/*     */   extends AlphaParticle
/*     */ {
/*  10 */   private float age = 0.0F;
/*  11 */   private float totalAge = 0.0F;
/*  12 */   private float ageSpeed = 0.0F;
/*  13 */   private float size = 0.1F;
/*     */   
/*     */   private final float xspeed;
/*     */   
/*     */   private float hspeed;
/*     */   
/*     */   private float basePositionX;
/*     */   
/*     */   private float basePositionY;
/*     */   
/*     */   private float basePositionH;
/*  24 */   private float time = 1.0F;
/*     */   
/*     */   private float id;
/*     */   
/*     */   private Vector direction;
/*  29 */   public float intensity = 0.0F;
/*     */   
/*     */   private Random random;
/*     */   
/*     */   public FirePillarParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/*  34 */     super(world, x, y, h, life, random, blendMode);
/*     */     
/*  36 */     this.random = random;
/*  37 */     this.xspeed = random.nextFloat();
/*     */     
/*  39 */     this.hspeed = random.nextFloat();
/*     */     
/*  41 */     this.ageSpeed = 0.015F + random.nextFloat() * 0.01F;
/*     */     
/*  43 */     setTexture("img.sprite.fireflame");
/*     */     
/*  45 */     this.size = 1.0F;
/*  46 */     getSize().setValue(this.size);
/*     */ 
/*     */     
/*  49 */     float[][] textureCoords = { { 0.0F, 0.0F, 0.5F, 0.0F, 0.5F, 0.5F, 0.0F, 0.5F }, { 0.5F, 0.0F, 1.0F, 0.0F, 1.0F, 0.5F, 0.5F, 0.5F }, { 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.0F, 0.0F, 1.0F }, { 0.5F, 0.5F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 1.0F } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  56 */     int textureId = random.nextInt(4);
/*  57 */     setTexCoord(textureCoords[textureId]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initialize(float basePositionX, float basePositionY, float basePositionH, float id, float totalAge) {
/*  64 */     this.basePositionX = basePositionX;
/*  65 */     this.basePositionY = basePositionY;
/*  66 */     this.basePositionH = basePositionH;
/*  67 */     this.id = id;
/*  68 */     this.totalAge = totalAge;
/*     */     
/*  70 */     Vector position = new Vector(getXValue(), getHValue(), getYValue());
/*  71 */     Vector basePosition = new Vector(basePositionX, basePositionH, basePositionY);
/*     */     
/*  73 */     this.direction = new Vector();
/*  74 */     this.direction.vector[0] = position.vector[0] - basePosition.vector[0];
/*  75 */     this.direction.vector[1] = position.vector[1] - basePosition.vector[1];
/*  76 */     this.direction.vector[2] = position.vector[2] - basePosition.vector[2];
/*  77 */     this.direction.normalize();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     getR().setValue(1.0F);
/*  83 */     getG().setValue(this.random.nextFloat());
/*  84 */     getB().setValue(0.0F);
/*  85 */     getA().setValue(0.3F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  92 */     float xPosition = getXValue();
/*  93 */     float yPosition = getYValue();
/*  94 */     float hPosition = getHValue();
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
/* 106 */     this.time += 0.001F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     if (this.age > 1.0F && this.hspeed > 0.0F) {
/*     */       
/* 115 */       this.hspeed = -this.hspeed;
/* 116 */       this.hspeed *= 5.0F;
/*     */     } 
/*     */     
/* 119 */     if (this.age > 1.0F && hPosition < this.basePositionH) {
/*     */       
/* 121 */       xPosition += this.direction.vector[0] * this.xspeed * 0.1F;
/* 122 */       yPosition += this.direction.vector[2] * this.xspeed * 0.1F;
/*     */     }
/*     */     else {
/*     */       
/* 126 */       xPosition = this.basePositionX + (float)Math.sin((0.3F * this.id * this.time));
/* 127 */       yPosition = this.basePositionY + (float)Math.cos((0.3F * this.id * this.time));
/* 128 */       hPosition += this.hspeed * 0.1F;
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
/* 141 */     setXValue(xPosition);
/* 142 */     setYValue(yPosition);
/* 143 */     setHValue(hPosition);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 152 */     this.age += this.ageSpeed;
/*     */     
/* 154 */     super.gameTick();
/*     */     
/* 156 */     return (this.age < this.totalAge);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\FirePillarParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */