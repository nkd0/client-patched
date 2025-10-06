/*     */ package com.wurmonline.client.collision.simple;
/*     */ 
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BoundingSphere
/*     */   extends Collideable
/*     */ {
/*     */   private static final float NO_COLLISION = 99999.0F;
/*     */   private Vec pos;
/*     */   private final Vec motion;
/*     */   private float radius;
/*     */   private final boolean devCanPass;
/*  18 */   private final Vec n = new Vec(0.0F, 0.0F);
/*     */ 
/*     */   
/*     */   public BoundingSphere(long wurmId, float aRadius) {
/*  22 */     this(wurmId, aRadius, false, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingSphere(long wurmId, float aRadius, int heightOffset) {
/*  27 */     this(wurmId, aRadius, false, heightOffset);
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingSphere(long wurmId, float aRadius, boolean devCanPass) {
/*  32 */     this(wurmId, aRadius, devCanPass, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingSphere(long wurmId, float aRadius, boolean devCanPass, int heightOffset) {
/*  37 */     super(wurmId, heightOffset);
/*  38 */     this.pos = new Vec(0.0F, 0.0F);
/*     */     
/*  40 */     this.motion = new Vec(0.0F, 0.0F);
/*  41 */     this.radius = aRadius;
/*  42 */     this.devCanPass = devCanPass;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInside(BoundingSphere p) {
/*  48 */     if (Math.abs(getHeightOffset() - p.getHeightOffset()) > 15)
/*     */     {
/*  50 */       return false;
/*     */     }
/*  52 */     float xd = p.pos.x - this.pos.x;
/*  53 */     float yd = p.pos.y - this.pos.y;
/*  54 */     float d = xd * xd + yd * yd;
/*  55 */     float rs = this.radius + p.radius;
/*  56 */     return (d < rs * rs);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   float getCollisionTime(BoundingSphere ball, Vec v0, Vec v1) {
/*  62 */     if (Math.abs(getHeightOffset() - ball.getHeightOffset()) > 15)
/*     */     {
/*  64 */       return 99999.0F;
/*     */     }
/*  66 */     float x1 = ball.pos.x - this.pos.x;
/*  67 */     float y1 = ball.pos.y - this.pos.y;
/*  68 */     float xm = ball.motion.x - this.motion.x;
/*  69 */     float ym = ball.motion.y - this.motion.y;
/*     */     
/*  71 */     if (x1 * xm + y1 * ym >= 0.0F) return 99999.0F;
/*     */     
/*  73 */     float r = ball.radius + this.radius;
/*     */     
/*  75 */     float a = xm * xm + ym * ym;
/*  76 */     float b = (xm * x1 + ym * y1) * 2.0F;
/*  77 */     float c = x1 * x1 + y1 * y1 - r * r;
/*     */     
/*  79 */     float xx = b * b - 4.0F * a * c;
/*     */     
/*  81 */     if (xx >= 0.0F) {
/*     */       
/*  83 */       float xsqrt = (float)Math.sqrt(xx);
/*  84 */       float asqrt = a * 2.0F;
/*     */       
/*  86 */       float u0 = (-b - xsqrt) / asqrt;
/*  87 */       float u1 = (-b + xsqrt) / asqrt;
/*  88 */       if (u1 < u0) u0 = u1;
/*     */       
/*  90 */       return u0;
/*     */     } 
/*  92 */     return 999.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void collide(BoundingSphere b) {
/*  98 */     this.n.set(this.pos.x - b.pos.x, this.pos.y - b.pos.y);
/*  99 */     this.n.normalize();
/*     */     
/* 101 */     float a1 = 0.0F;
/* 102 */     float a2 = b.motion.dot(this.n);
/*     */     
/* 104 */     float optimizedP = 0.0F - a2 + (0.0F - a2) * 0.01F;
/* 105 */     this.n.scale(optimizedP);
/*     */     
/* 107 */     b.motion.add(new Vec(this.n.x, this.n.y));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec move(float x0, float y0, float x1, float y1, List<Collideable> walls) {
/* 113 */     float maxxDist = x1 - x0;
/* 114 */     float maxyDist = y1 - y0;
/* 115 */     float maxDist = maxxDist * maxxDist + maxyDist * maxyDist;
/*     */     
/* 117 */     float remainingTime = 1.0F;
/* 118 */     Vec before = new Vec(x0, y0);
/* 119 */     Vec after = new Vec(x1, y1);
/*     */     
/* 121 */     this.pos.set(x0, y0);
/*     */ 
/*     */     
/* 124 */     this.motion.set(x1 - x0, y1 - y0);
/*     */     
/* 126 */     for (int i = 0; i < walls.size(); i++) {
/*     */       
/* 128 */       Collideable wall = walls.get(i);
/* 129 */       wall.setWasStuck(wall.isInside(this));
/*     */     } 
/*     */ 
/*     */     
/* 133 */     while (remainingTime > 0.0F) {
/*     */       
/* 135 */       float shortestTime = remainingTime;
/* 136 */       Collideable collided = null;
/* 137 */       for (int j = 0; j < walls.size(); j++) {
/*     */         
/* 139 */         Collideable wall = walls.get(j);
/* 140 */         if (!wall.wasStuck()) {
/*     */           
/* 142 */           float time = wall.getCollisionTime(this, before, after);
/* 143 */           if (time < shortestTime) {
/*     */             
/* 145 */             shortestTime = time;
/* 146 */             if (wall instanceof CollisionLine);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 155 */             collided = wall;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 160 */       if (shortestTime < 0.0F) shortestTime = 0.0F; 
/* 161 */       float orgShortestTime = shortestTime;
/* 162 */       boolean okPos = false;
/*     */       
/* 164 */       while (!okPos) {
/*     */         
/* 166 */         this.pos.set(this.motion.x, this.motion.y);
/* 167 */         this.pos.scale(shortestTime);
/* 168 */         this.pos.add(before);
/*     */         
/* 170 */         okPos = true;
/*     */         
/* 172 */         float xDist = this.pos.x - x0;
/* 173 */         float yDist = this.pos.y - y0;
/* 174 */         float dist = xDist * xDist + yDist * yDist;
/* 175 */         if (dist > maxDist)
/*     */         {
/* 177 */           okPos = false;
/*     */         }
/*     */ 
/*     */         
/* 181 */         for (int k = 0; k < walls.size() && okPos; k++) {
/*     */           
/* 183 */           Collideable wall = walls.get(k);
/* 184 */           if (!wall.wasStuck())
/*     */           {
/* 186 */             if (wall.isInside(this))
/*     */             {
/* 188 */               okPos = false;
/*     */             }
/*     */           }
/*     */         } 
/*     */         
/* 193 */         if (!okPos) {
/*     */ 
/*     */           
/* 196 */           shortestTime = (float)(shortestTime - 0.01D);
/* 197 */           if (shortestTime < 0.0F) {
/*     */             
/* 199 */             shortestTime = 0.0F;
/* 200 */             okPos = true;
/*     */           } 
/*     */         } 
/*     */       } 
/* 204 */       remainingTime -= orgShortestTime;
/* 205 */       remainingTime = (float)(remainingTime - 0.01D);
/* 206 */       if (collided != null)
/*     */       {
/* 208 */         collided.collide(this);
/*     */       }
/*     */       
/* 211 */       before.set(this.pos.x, this.pos.y);
/* 212 */       after.set(this.pos.x + this.motion.x, this.pos.y + this.motion.y);
/*     */     } 
/* 214 */     return this.pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec getPos() {
/* 222 */     return this.pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setPos(Vec aPos) {
/* 231 */     this.pos = aPos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vec getMotion() {
/* 239 */     return this.motion;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadius() {
/* 247 */     return this.radius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canDevPass() {
/* 255 */     return this.devCanPass;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRadius(float radius) {
/* 260 */     this.radius = radius;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\BoundingSphere.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */