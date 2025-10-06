/*     */ package com.wurmonline.client.collision.simple3d;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CollisionLine3d
/*     */   extends Collideable3d
/*     */ {
/*     */   private Vector3f normal;
/*     */   private Vector3f angle1;
/*     */   private Vector3f angle2;
/*     */   private float c;
/*     */   private float c1;
/*     */   private Vector3f v0;
/*     */   private Vector3f v1;
/*  25 */   private final Vector3f n = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */   
/*     */   private float length;
/*     */   
/*     */   private BoundingSphere3d sphere0;
/*     */   
/*     */   private BoundingSphere3d sphere1;
/*     */ 
/*     */   
/*     */   public CollisionLine3d(long belongsToWurmId, float x0, float y0, float x1, float y1) {
/*  35 */     super(belongsToWurmId);
/*  36 */     set(x0, y0, x1, y1);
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
/*     */   public void set(float x0, float y0, float x1, float y1) {
/*  48 */     float z0 = 0.0F;
/*  49 */     float z1 = 0.0F;
/*     */     
/*  51 */     this.sphere0 = new BoundingSphere3d(getWurmId(), 0.0F);
/*  52 */     this.sphere1 = new BoundingSphere3d(getWurmId(), 0.0F);
/*  53 */     this.v0 = new Vector3f(x0, y0, 0.0F);
/*  54 */     this.v1 = new Vector3f(x1, y1, 0.0F);
/*     */     
/*  56 */     this.sphere0.setPos(this.v0);
/*  57 */     this.sphere1.setPos(this.v1);
/*     */     
/*  59 */     this.angle1 = new Vector3f(x1 - x0, y1 - y0, 0.0F);
/*  60 */     this.length = this.angle1.length();
/*  61 */     this.angle1.normalize();
/*     */     
/*  63 */     this.angle2 = new Vector3f(x1 - x0, y1 - y0, 0.0F);
/*  64 */     this.angle2.normalize();
/*     */     
/*  66 */     this.normal = new Vector3f(this.angle1.y, -this.angle1.x, this.angle1.z);
/*     */     
/*  68 */     this.c = this.normal.dot(this.v0);
/*  69 */     this.c1 = this.angle1.dot(this.v0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getV0() {
/*  79 */     return this.v0;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getV1() {
/*  84 */     return this.v1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingSphere3d getSphere0() {
/*  91 */     return this.sphere0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingSphere3d getSphere1() {
/*  99 */     return this.sphere1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f collide(BoundingSphere3d b, Vector3f oldPos, Vector3f reqPos) {
/* 108 */     this.n.set(this.normal.x, this.normal.y, this.normal.z);
/* 109 */     float a1 = 0.0F;
/* 110 */     float a2 = b.getMotion().dot(this.n);
/*     */     
/* 112 */     float optimizedP = 0.0F - a2 + (0.0F - a2) * 0.01F;
/* 113 */     this.n.scale(optimizedP);
/*     */     
/* 115 */     b.getMotion().add((Tuple3f)new Vector3f(this.n.x, this.n.y, this.n.z));
/*     */     
/* 117 */     return new Vector3f();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float distanceTo(float ax, float ay) {
/* 127 */     return this.normal.x * ax + this.normal.y * ay - this.c;
/*     */   }
/*     */ 
/*     */   
/*     */   float sideDistanceTo(float x, float y) {
/* 132 */     return this.angle1.x * x + this.angle1.y * y - this.c1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 141 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 143 */       return this.v0.x + ", " + this.v0.y + " - " + this.v1.x + ", " + this.v1.y;
/*     */     }
/* 145 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.CollisionResult intersects(BoundingSphere3d p) {
/* 154 */     float x = (p.getPos()).x;
/* 155 */     float y = (p.getPos()).y;
/*     */     
/* 157 */     float d = this.normal.x * x + this.normal.y * y - this.c;
/* 158 */     float r = p.getRadius();
/* 159 */     if (d > r || d < -r) {
/* 160 */       return Collideable3d.CollisionResult.NONE;
/*     */     }
/* 162 */     float sd = this.angle1.x * x + this.angle1.y * y - this.c1;
/* 163 */     if (sd < 0.0F || sd > this.length) {
/* 164 */       return Collideable3d.CollisionResult.NONE;
/*     */     }
/* 166 */     return Collideable3d.CollisionResult.INTERSECTS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 172 */     return this.normal;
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
/* 183 */     return Collideable3d.Type.Line;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\CollisionLine3d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */