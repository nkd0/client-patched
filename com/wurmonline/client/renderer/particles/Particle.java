/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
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
/*     */ 
/*     */ public abstract class Particle
/*     */ {
/*     */   private final IFloat x;
/*     */   private final IFloat y;
/*     */   private final IFloat h;
/*     */   protected float xa;
/*     */   protected float ya;
/*     */   protected float ha;
/*     */   private static final float DEFAULT_INERTIA = 0.9F;
/*     */   private final float inertia;
/*     */   private final Random random;
/*     */   private int life;
/*     */   private int lifeTime;
/*     */   protected World world;
/*     */   
/*     */   protected Particle(World world, float x, float y, float h, int life, Random random) {
/*  36 */     this(world, x, y, h, life, random, 0.9F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Particle(World world, float x, float y, float h, int life, Random random, float inertia) {
/*  41 */     this.x = new IFloat(x);
/*  42 */     this.y = new IFloat(y);
/*  43 */     this.h = new IFloat(h);
/*  44 */     this.life = life;
/*  45 */     this.lifeTime = life;
/*  46 */     this.random = random;
/*  47 */     this.inertia = inertia;
/*  48 */     this.world = world;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  68 */     float xPos = this.x.getValue();
/*  69 */     float yPos = this.y.getValue();
/*  70 */     float hPos = this.h.getValue();
/*     */     
/*  72 */     xPos += this.xa;
/*  73 */     yPos += this.ya;
/*  74 */     hPos += this.ha;
/*     */     
/*  76 */     this.xa *= this.inertia;
/*  77 */     this.ya *= this.inertia;
/*  78 */     this.ha *= this.inertia;
/*     */     
/*  80 */     this.x.setValue(xPos);
/*  81 */     this.y.setValue(yPos);
/*  82 */     this.h.setValue(hPos);
/*     */     
/*  84 */     this.life--;
/*     */     
/*  86 */     return (this.life >= 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract void render(Queue paramQueue, float paramFloat, Cell paramCell);
/*     */   
/*     */   public boolean isVisible(Frustum frustum, float frac) {
/*  93 */     return (frustum.sphereInFrustum(this.x.getValue(frac), this.h.getValue(frac), this.y.getValue(frac), 1.0F) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final float getInertia() {
/* 101 */     return this.inertia;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final Random getRandom() {
/* 109 */     return this.random;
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
/*     */   protected final float getXValue(float interpolation) {
/* 122 */     return this.x.getValue(interpolation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final float getXValue() {
/* 132 */     return this.x.getValue();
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
/*     */   protected final void setXValue(float newValue) {
/* 145 */     this.x.setValue(newValue);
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
/*     */   protected final float getYValue(float interpolation) {
/* 158 */     return this.y.getValue(interpolation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final float getYValue() {
/* 168 */     return this.y.getValue();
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
/*     */   protected final void setYValue(float newValue) {
/* 181 */     this.y.setValue(newValue);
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
/*     */   protected final float getHValue(float interpolation) {
/* 194 */     return this.h.getValue(interpolation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final float getHValue() {
/* 204 */     return this.h.getValue();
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
/*     */   protected final void setHValue(float newValue) {
/* 217 */     this.h.setValue(newValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getAge() {
/* 222 */     return 1.0F - this.life / this.lifeTime;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 228 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 230 */       return "[Particle (" + getXValue(1.0F) + "," + getHValue(1.0F) + "," + getYValue(1.0F) + ") (" + this.xa + "," + this.ha + "," + this.ya + ")]";
/*     */     }
/*     */     
/* 233 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\Particle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */