/*     */ package com.wurmonline.client.renderer.particlesystem;
/*     */ 
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ 
/*     */ public class ParticleSystemParticle
/*     */ {
/*   7 */   private final IFloat r = new IFloat();
/*   8 */   private final IFloat g = new IFloat();
/*   9 */   private final IFloat b = new IFloat();
/*  10 */   private final IFloat a = new IFloat();
/*  11 */   private final IFloat size = new IFloat();
/*  12 */   private final IFloat rotation = new IFloat();
/*     */   
/*     */   private float x;
/*     */   
/*     */   private float y;
/*     */   
/*     */   private float h;
/*     */   
/*     */   float speedX;
/*     */   float speedY;
/*     */   float speedH;
/*     */   private static final float DEFAULT_INERTIA = 0.9F;
/*     */   private final float inertia;
/*     */   private float age;
/*     */   private float ageSpeed;
/*     */   private float maxAge;
/*     */   private float rotationSpeed;
/*     */   
/*     */   ParticleSystemParticle() {
/*  31 */     setXValue(0.0F);
/*  32 */     setYValue(0.0F);
/*  33 */     setHValue(0.0F);
/*  34 */     getSize().setValue(0.0F);
/*  35 */     getRotation().setValue(0.0F);
/*  36 */     this.inertia = 0.9F;
/*  37 */     setAge(0.0F);
/*  38 */     setAgeSpeed(0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float getInertia() {
/*  46 */     return this.inertia;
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
/*     */   final float getXValue(float interpolation) {
/*  59 */     return this.x;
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
/*     */   final void setXValue(float newValue) {
/*  72 */     this.x = newValue;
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
/*     */   final float getYValue(float interpolation) {
/*  85 */     return this.y;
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
/*     */   final void setYValue(float newValue) {
/*  98 */     this.y = newValue;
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
/*     */   final float getHValue(float interpolation) {
/* 111 */     return this.h;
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
/*     */   final void setHValue(float newValue) {
/* 124 */     this.h = newValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAge() {
/* 129 */     return this.age;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotationSpeed(float rotationSpeed) {
/* 134 */     this.rotationSpeed = rotationSpeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAgeSpeed(float newValue) {
/* 139 */     this.ageSpeed = newValue;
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
/*     */   public void setAge(float newValue) {
/* 151 */     this.age = newValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setMaxAge(float newValue) {
/* 162 */     this.maxAge = newValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final boolean ageParticle() {
/* 172 */     this.age += this.ageSpeed;
/* 173 */     return (this.age < this.maxAge);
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
/*     */   final void setSpeed(float _speedX, float _speedY, float _speedH) {
/* 188 */     this.speedX = _speedX;
/* 189 */     this.speedY = _speedY;
/* 190 */     this.speedH = _speedH;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getXSpeed() {
/* 195 */     return this.speedX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getYSpeed() {
/* 200 */     return this.speedY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHSpeed() {
/* 205 */     return this.speedH;
/*     */   }
/*     */ 
/*     */   
/*     */   public final IFloat getRotation() {
/* 210 */     return this.rotation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getSize() {
/* 218 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IFloat getR() {
/* 226 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getG() {
/* 234 */     return this.g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getB() {
/* 242 */     return this.b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final IFloat getA() {
/* 250 */     return this.a;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotationValue(float rot) {
/* 255 */     this.rotation.setValue(rot);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotationSpeed() {
/* 260 */     return this.rotationSpeed;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleSystemParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */