/*     */ package com.wurmonline.client.collision.simple3d;
/*     */ 
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ public final class BoundingSphere3d
/*     */   extends Collideable3d {
/*     */   private static final float EPSILON = 1.0E-4F;
/*     */   private Vector3f pos;
/*     */   private Vector3f motion;
/*     */   private final float radius;
/*     */   private final boolean devCanPass;
/*  13 */   private Vector3f n = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */ 
/*     */   
/*     */   public BoundingSphere3d(long wurmId, float aRadius) {
/*  17 */     this(wurmId, aRadius, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingSphere3d(BoundingSphere3d original) {
/*  22 */     super(original.getWurmId());
/*  23 */     this.pos = original.pos;
/*  24 */     this.motion = original.motion;
/*  25 */     this.radius = original.radius;
/*  26 */     this.devCanPass = original.devCanPass;
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingSphere3d(long wurmId, float aRadius, boolean devCanPass) {
/*  31 */     super(wurmId);
/*  32 */     this.pos = new Vector3f(0.0F, 0.0F, 0.0F);
/*  33 */     this.motion = new Vector3f(0.0F, 0.0F, 0.0F);
/*  34 */     this.radius = aRadius;
/*  35 */     this.devCanPass = devCanPass;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f collide(BoundingSphere3d b, Vector3f oldPos, Vector3f reqPos) {
/*  41 */     this.n.set(this.pos.x - b.pos.x, this.pos.y - b.pos.y, this.pos.z - b.pos.z);
/*  42 */     this.n.normalize();
/*     */     
/*  44 */     float a1 = 0.0F;
/*  45 */     float a2 = b.motion.dot(this.n);
/*     */     
/*  47 */     float optimizedP = 0.0F - a2 + (0.0F - a2) * 0.01F;
/*  48 */     this.n.scale(optimizedP);
/*     */     
/*  50 */     b.motion.add((Tuple3f)new Vector3f(this.n.x, this.n.y, this.n.z));
/*     */     
/*  52 */     return new Vector3f();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getPos() {
/*  61 */     return this.pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setPos(Vector3f aPos) {
/*  70 */     this.pos = aPos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f getMotion() {
/*  78 */     return this.motion;
/*     */   }
/*     */ 
/*     */   
/*     */   void setMotion(Vector3f m) {
/*  83 */     this.motion = m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  90 */     return this.radius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canDevPass() {
/*  98 */     return this.devCanPass;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.CollisionResult intersects(BoundingSphere3d p) {
/* 104 */     Vector3f m0 = getMotion();
/* 105 */     Vector3f m1 = p.getMotion();
/* 106 */     int x = TestMovingSphereSphere(this, p, m0, m1);
/* 107 */     if (x == 0) {
/* 108 */       return Collideable3d.CollisionResult.NONE;
/*     */     }
/* 110 */     return Collideable3d.CollisionResult.INTERSECTS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 116 */     return this.n;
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
/*     */   int TestMovingSphereSphere(BoundingSphere3d s0, BoundingSphere3d s1, Vector3f v0, Vector3f v1) {
/* 132 */     Vector3f s = new Vector3f();
/* 133 */     s.sub((Tuple3f)s1.getPos(), (Tuple3f)s0.getPos());
/*     */     
/* 135 */     Vector3f v = new Vector3f();
/* 136 */     v.sub((Tuple3f)v1, (Tuple3f)v0);
/*     */     
/* 138 */     float r = s1.getRadius() + s0.getRadius();
/*     */     
/* 140 */     float c = s.dot(s) - r * r;
/*     */     
/* 142 */     if (c < 0.0F) {
/*     */       
/* 144 */       float f = 0.0F;
/* 145 */       return 1;
/*     */     } 
/*     */     
/* 148 */     float a = v.dot(v);
/* 149 */     if (a < 1.0E-4F) return 0; 
/* 150 */     float b = v.dot(s);
/* 151 */     if (b >= 0.0F) return 0; 
/* 152 */     float d = b * b - a * c;
/* 153 */     if (d < 0.0F) return 0;
/*     */ 
/*     */     
/* 156 */     float t = (float)(-b - Math.sqrt(d)) / a;
/* 157 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.Type getType() {
/* 168 */     return Collideable3d.Type.Sphere;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\BoundingSphere3d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */