/*     */ package com.wurmonline.client.collision.simple;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CollisionLine
/*     */   extends Collideable
/*     */ {
/*     */   private final Vec normal;
/*     */   private final Vec angle1;
/*     */   private final Vec angle2;
/*     */   private final float c;
/*     */   private final float c1;
/*     */   private final Vec v0;
/*     */   private final Vec v1;
/*  23 */   private final Vec n = new Vec(0.0F, 0.0F);
/*     */   
/*     */   private final float length;
/*     */   
/*     */   private final BoundingSphere sphere0;
/*     */   
/*     */   private final BoundingSphere sphere1;
/*     */ 
/*     */   
/*     */   public CollisionLine(long belongsToWurmId, float x0, float y0, float x1, float y1, int heightOffset) {
/*  33 */     super(belongsToWurmId, heightOffset);
/*     */ 
/*     */     
/*  36 */     this.sphere0 = new BoundingSphere(getWurmId(), 0.01F, getHeightOffset());
/*  37 */     this.sphere1 = new BoundingSphere(getWurmId(), 0.01F, getHeightOffset());
/*  38 */     this.v0 = new Vec(x0, y0);
/*  39 */     this.v1 = new Vec(x1, y1);
/*     */     
/*  41 */     this.sphere0.setPos(this.v0);
/*  42 */     this.sphere1.setPos(this.v1);
/*     */     
/*  44 */     this.angle1 = new Vec(x1 - x0, y1 - y0);
/*  45 */     this.length = this.angle1.length();
/*  46 */     this.angle1.normalize();
/*     */     
/*  48 */     this.angle2 = new Vec(x1 - x0, y1 - y0);
/*  49 */     this.angle2.normalize();
/*     */     
/*  51 */     this.normal = new Vec(this.angle1.y, -this.angle1.x);
/*     */     
/*  53 */     this.c = this.normal.dot(this.v0);
/*  54 */     this.c1 = this.angle1.dot(this.v0);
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
/*     */   public Vec getV0() {
/*  96 */     return this.v0;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec getV1() {
/* 101 */     return this.v1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingSphere getSphere0() {
/* 109 */     return this.sphere0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingSphere getSphere1() {
/* 117 */     return this.sphere1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getCollisionTime(BoundingSphere ball, Vec vbefore, Vec vafter) {
/* 126 */     if (Math.abs(getHeightOffset() - ball.getHeightOffset()) > 15)
/*     */     {
/* 128 */       return 999.0F;
/*     */     }
/* 130 */     float before = this.normal.x * vbefore.x + this.normal.y * vbefore.y - this.c;
/* 131 */     float after = this.normal.x * vafter.x + this.normal.y * vafter.y - this.c;
/*     */     
/* 133 */     if (before > 0.0F) {
/*     */       
/* 135 */       before -= ball.getRadius();
/* 136 */       after -= ball.getRadius();
/* 137 */       if (after > 0.0F) {
/* 138 */         return 999.0F;
/*     */       }
/*     */     } else {
/*     */       
/* 142 */       before += ball.getRadius();
/* 143 */       after += ball.getRadius();
/* 144 */       if (after < 0.0F) {
/* 145 */         return 999.0F;
/*     */       }
/*     */     } 
/* 148 */     float dist = before - after;
/* 149 */     if (dist != 0.0F) {
/*     */       
/* 151 */       dist = before / (before - after);
/*     */     }
/*     */     else {
/*     */       
/* 155 */       dist = 0.5F;
/*     */     } 
/*     */     
/* 158 */     float dx = (vafter.x - vbefore.x) * dist + vbefore.x;
/* 159 */     float dy = (vafter.y - vbefore.y) * dist + vbefore.y;
/*     */     
/* 161 */     float sd = this.angle1.x * dx + this.angle1.y * dy - this.c1;
/*     */     
/* 163 */     if (sd < 0.0F || sd > this.length) {
/* 164 */       return 999.0F;
/*     */     }
/* 166 */     return dist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void collide(BoundingSphere b) {
/* 175 */     this.n.set(this.normal.x, this.normal.y);
/* 176 */     float a1 = 0.0F;
/* 177 */     float a2 = b.getMotion().dot(this.n);
/*     */     
/* 179 */     float optimizedP = 0.0F - a2 + (0.0F - a2) * 0.01F;
/* 180 */     this.n.scale(optimizedP);
/*     */     
/* 182 */     b.getMotion().add(new Vec(this.n.x, this.n.y));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float distanceTo(float ax, float ay) {
/* 193 */     return this.normal.x * ax + this.normal.y * ay - this.c;
/*     */   }
/*     */ 
/*     */   
/*     */   float sideDistanceTo(float x, float y) {
/* 198 */     return this.angle1.x * x + this.angle1.y * y - this.c1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 207 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 209 */       return this.v0.x + ", " + this.v0.y + " - " + this.v1.x + ", " + this.v1.y;
/*     */     }
/* 211 */     return super.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInside(BoundingSphere p) {
/* 220 */     if (Math.abs(getHeightOffset() - p.getHeightOffset()) > 15)
/*     */     {
/* 222 */       return false;
/*     */     }
/* 224 */     float x = (p.getPos()).x;
/* 225 */     float y = (p.getPos()).y;
/*     */     
/* 227 */     float d = this.normal.x * x + this.normal.y * y - this.c;
/* 228 */     float r = p.getRadius();
/* 229 */     if (d > r || d < -r) {
/* 230 */       return false;
/*     */     }
/* 232 */     float sd = this.angle1.x * x + this.angle1.y * y - this.c1;
/* 233 */     if (sd < 0.0F || sd > this.length) {
/* 234 */       return false;
/*     */     }
/* 236 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\CollisionLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */