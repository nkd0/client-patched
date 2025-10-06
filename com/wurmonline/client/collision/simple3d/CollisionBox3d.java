/*     */ package com.wurmonline.client.collision.simple3d;
/*     */ 
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ public final class CollisionBox3d extends Collideable3d {
/*   7 */   private Vector3f min = new Vector3f();
/*   8 */   private Vector3f max = new Vector3f();
/*   9 */   private Vector3f closestPoint = new Vector3f();
/*  10 */   private Vector3f center = new Vector3f();
/*  11 */   private Vector3f collisionVector = new Vector3f();
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionBox3d(long wurmId, Vector3f aMin, Vector3f aMax) {
/*  16 */     super(wurmId);
/*     */     
/*  18 */     this.min.x = aMin.x;
/*  19 */     this.min.y = aMin.y;
/*  20 */     this.min.z = aMin.z;
/*     */     
/*  22 */     this.max.x = aMax.x;
/*  23 */     this.max.y = aMax.y;
/*  24 */     this.max.z = aMax.z;
/*     */     
/*  26 */     this.center = getBoxCenter(this.min, this.max);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static Vector3f getBoxCenter(Vector3f min, Vector3f max) {
/*  32 */     Vector3f boxCenter = new Vector3f();
/*  33 */     min.x += (max.x - min.x) / 2.0F;
/*  34 */     min.y += (max.y - min.y) / 2.0F;
/*  35 */     min.z += (max.z - min.z) / 2.0F;
/*  36 */     return boxCenter;
/*     */   }
/*     */   
/*     */   private static Vector3f closestPointOnAABB(Vector3f point, CollisionBox3d box) {
/*  40 */     Vector3f closestPoint = new Vector3f();
/*  41 */     closestPoint.x = (point.x < (box.getMin()).x) ? (box.getMin()).x : ((point.x > (box.getMax()).x) ? (box.getMax()).x : point.x);
/*  42 */     closestPoint.y = (point.y < (box.getMin()).y) ? (box.getMin()).y : ((point.y > (box.getMax()).y) ? (box.getMax()).y : point.y);
/*  43 */     closestPoint.z = (point.z < (box.getMin()).z) ? (box.getMin()).z : ((point.z > (box.getMax()).z) ? (box.getMax()).z : point.z);
/*     */     
/*  45 */     return closestPoint;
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
/*     */ 
/*     */   
/*     */   boolean isPtInsideBox(Vector3f vector3f) {
/*  89 */     if (vector3f.x > this.max.x) return false; 
/*  90 */     if (vector3f.y > this.max.y) return false; 
/*  91 */     if (vector3f.z > this.max.z) return false; 
/*  92 */     if (vector3f.x < this.min.x) return false; 
/*  93 */     if (vector3f.y < this.min.y) return false; 
/*  94 */     if (vector3f.z < this.min.z) return false;
/*     */     
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f collide(BoundingSphere3d b, Vector3f oldPos, Vector3f reqPos) {
/*     */     Collideable3d.CollisionResult res;
/* 108 */     Vector3f vDist = new Vector3f();
/* 109 */     vDist.sub((Tuple3f)reqPos, (Tuple3f)oldPos);
/* 110 */     float maxDistance = vDist.length();
/*     */     
/* 112 */     BoundingSphere3d chkSphere = new BoundingSphere3d(-1L, 0.3F);
/*     */     
/* 114 */     float fragment = (float)Math.max(0.001D, (maxDistance / 100.0F));
/*     */     
/* 116 */     Vector3f testPos = new Vector3f();
/* 117 */     testPos.set((Tuple3f)reqPos);
/*     */ 
/*     */     
/* 120 */     if (intersects(b) == Collideable3d.CollisionResult.INSIDE) {
/*     */       
/* 122 */       this.collisionVector.sub((Tuple3f)oldPos, (Tuple3f)reqPos);
/* 123 */       if (this.collisionVector.z != 0.0F)
/*     */       {
/* 125 */         return this.collisionVector;
/*     */       }
/*     */     } 
/*     */     
/* 129 */     boolean found = false;
/*     */     
/* 131 */     float distanceLeft = maxDistance;
/*     */ 
/*     */     
/*     */     do {
/* 135 */       Vector3f normal = new Vector3f();
/* 136 */       normal.set((Tuple3f)vDist);
/* 137 */       normal.normalize();
/* 138 */       normal.scale(fragment);
/*     */       
/* 140 */       testPos.sub((Tuple3f)normal);
/* 141 */       chkSphere.setPos(testPos);
/* 142 */       res = intersects(chkSphere);
/* 143 */       if (res == Collideable3d.CollisionResult.NONE) {
/*     */ 
/*     */ 
/*     */         
/* 147 */         found = true; break;
/*     */       } 
/* 149 */       if (res == Collideable3d.CollisionResult.INSIDE) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 157 */         this.collisionVector.sub((Tuple3f)oldPos, (Tuple3f)reqPos);
/* 158 */         return this.collisionVector;
/* 159 */       }  if (res == Collideable3d.CollisionResult.INTERSECTS);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 167 */       distanceLeft -= fragment;
/*     */     }
/* 169 */     while (distanceLeft > -fragment);
/*     */     
/* 171 */     if (!found) {
/*     */       
/* 173 */       if (res == Collideable3d.CollisionResult.INSIDE) {
/*     */         
/* 175 */         System.out.println("INSIDE/NOTFOUND distanceLeft=" + distanceLeft + " oldPos=" + oldPos + " testPos=" + testPos + " reqPos=" + reqPos + " ");
/*     */         
/* 177 */         return new Vector3f(0.0F, 0.0F, 0.0F);
/* 178 */       }  if (res == Collideable3d.CollisionResult.INTERSECTS)
/*     */       {
/* 180 */         System.out.println("Intersect");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 187 */     Vector3f vec = new Vector3f();
/*     */ 
/*     */     
/* 190 */     this.closestPoint = closestPointOnAABB(testPos, this);
/* 191 */     vec.sub((Tuple3f)this.closestPoint, (Tuple3f)testPos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     Vector3f slide = new Vector3f();
/* 198 */     slide.set((Tuple3f)getSlideVector(vDist, vec));
/* 199 */     this.collisionVector.set((Tuple3f)slide);
/* 200 */     return this.collisionVector;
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
/*     */   private static Vector3f getSlideVector(Vector3f vDist, Vector3f collisionVector) {
/* 218 */     Vector3f slide = new Vector3f();
/*     */     
/* 220 */     float dotp = collisionVector.dot(vDist);
/*     */ 
/*     */     
/* 223 */     if (dotp >= 0.0F)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 228 */       if (dotp > 0.0F);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 238 */     float multiplier = dotp / collisionVector.length() * collisionVector.length();
/*     */ 
/*     */ 
/*     */     
/* 242 */     collisionVector.scale(multiplier);
/* 243 */     slide.set((Tuple3f)vDist);
/* 244 */     slide.sub((Tuple3f)collisionVector);
/*     */     
/* 246 */     return slide;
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
/*     */   public Vector3f getMin() {
/* 283 */     return this.min;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getMax() {
/* 289 */     return this.max;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 295 */     return this.max.x - this.min.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeight() {
/* 300 */     return this.max.z - this.min.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLength() {
/* 305 */     return this.max.y - this.min.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getClosestPoint() {
/* 310 */     return this.closestPoint;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getCenter() {
/* 315 */     return this.center;
/*     */   }
/*     */   
/*     */   public boolean intersectsSphereAABB(BoundingSphere3d s, CollisionBox3d b) {
/* 319 */     Vector3f p = closestPointOnAABB(s.getPos(), b);
/* 320 */     Vector3f retVal = new Vector3f();
/* 321 */     retVal.sub((Tuple3f)p, (Tuple3f)s.getPos());
/* 322 */     return (retVal.dot(retVal) <= s.getRadius() * s.getRadius());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.CollisionResult intersects(BoundingSphere3d p) {
/* 330 */     if (isPtInsideBox(p.getPos()))
/* 331 */       return Collideable3d.CollisionResult.INSIDE; 
/* 332 */     if (intersectsSphereAABB(p, this))
/* 333 */       return Collideable3d.CollisionResult.INTERSECTS; 
/* 334 */     return Collideable3d.CollisionResult.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 340 */     return this.collisionVector;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCollisionVector(Vector3f v) {
/* 346 */     this.collisionVector = v;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getNormal(Vector3f point, CollisionBox3d box) {
/* 351 */     return this.collisionVector;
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
/* 362 */     return Collideable3d.Type.AABB;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\CollisionBox3d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */